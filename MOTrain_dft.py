import os
import sys
import torch
import torch.nn.functional as F
from datasets import load_dataset
from transformers import (
    AutoModelForCausalLM,
    AutoTokenizer,
    BitsAndBytesConfig,
    TrainingArguments,
    DataCollatorForLanguageModeling,
)
from typing import Any, Dict, List, Optional, Tuple, Union
from peft import LoraConfig, get_peft_model, prepare_model_for_kbit_training, PeftModel
from trl import SFTTrainer
import torch.nn as nn

# -------------------- 配置 --------------------
max_len = 2048

model_name = sys.argv[1]                # 预训练模型路径或名称
dataset_path = sys.argv[2]              # JSON 格式训练数据
output_subdir = sys.argv[3]             # 输出目录（在 models/ 下）
weight_beta = float(sys.argv[4])        # 解释任务 loss 的权重系数
use_dft = True if len(sys.argv) < 6 else sys.argv[5].lower() == 'true'
dft_mix = float(sys.argv[6]) if len(sys.argv) > 6 else 1.0  # DFT 混合比例 (0~1)

output_dir = os.path.join('models', output_subdir)

# -------------------- 加载模型（4bit QLoRA） --------------------
bnb_config = BitsAndBytesConfig(
    load_in_4bit=True,
    bnb_4bit_quant_type="nf4",
    bnb_4bit_compute_dtype=torch.bfloat16,
    bnb_4bit_use_double_quant=True,
)
base_model = AutoModelForCausalLM.from_pretrained(
    model_name,
    torch_dtype=torch.bfloat16,
    quantization_config=bnb_config
)
base_model.config.use_cache = False
base_model = prepare_model_for_kbit_training(base_model)

# -------------------- 加载 tokenizer --------------------
tokenizer = AutoTokenizer.from_pretrained(model_name)
tokenizer.pad_token = tokenizer.eos_token
eos_token_id = tokenizer.eos_token_id
tokenizer.padding_side = "right"

full_dataset = load_dataset("json", data_files=dataset_path, split="train")

# -------------------- 多任务数据整理器 --------------------
class TaskPrefixDataCollator(DataCollatorForLanguageModeling):
    def __call__(self, features, return_tensors=None):
        pred_features, expl_features = [], []
        for feature in features:
            input_ids = feature['input_ids']
            attention_mask = feature['attention_mask']
            # 寻找 eos_token 作为分隔点
            split_indices = [i for i, x in enumerate(input_ids) if x == eos_token_id]
            if len(split_indices) < 2:
                print('数据格式错误：找不到足够的分隔符！')
                sys.exit(0)
            # pred 部分：到第一个 eos 之后，第二个 eos 之前
            pred_ids = input_ids[:split_indices[0]] + input_ids[split_indices[0]+1:split_indices[1]]
            pred_mask = attention_mask[:split_indices[0]] + attention_mask[split_indices[0]+1:split_indices[1]]
            # expl 部分：第二个 eos 之后的所有内容
            expl_ids = input_ids[:split_indices[0]] + input_ids[split_indices[1]+1:]
            expl_mask = attention_mask[:split_indices[0]] + attention_mask[split_indices[1]+1:]

            # 截断至 max_len-1，并添加 eos 结尾
            pred_features.append({
                'input_ids': pred_ids[:max_len-1] + [eos_token_id],
                'attention_mask': pred_mask[:max_len-1] + [1]
            })
            expl_features.append({
                'input_ids': expl_ids[:max_len-1] + [eos_token_id],
                'attention_mask': expl_mask[:max_len-1] + [1]
            })

        pred_features = super().__call__(pred_features, return_tensors)
        expl_features = super().__call__(expl_features, return_tensors)
        return {'pred': pred_features, 'expl': expl_features}

# -------------------- 支持 DFT 的 Trainer --------------------
class TaskPrefixTrainer(SFTTrainer):
    def __init__(self, *args, use_dft=True, dft_mix=1.0, **kwargs):
        super().__init__(*args, **kwargs)
        self.weight_beta = weight_beta
        self.use_dft = use_dft
        self.dft_mix = dft_mix

    def dft_loss(self, logits, labels):
        """
        稳定的 token-level DFT 损失: -sg(p) * log(p)
        正确处理 ignore_index=-100 的标签，避免索引越界
        """
        # 1. 移位
        shift_logits = logits[..., :-1, :].contiguous()
        shift_labels = labels[..., 1:].contiguous()

        # 2. 过滤掉 ignore_index = -100 的位置
        mask = (shift_labels != -100)
        if not mask.any():
            # 如果全是填充区域，返回 0（带梯度图，不阻断反向传播）
            return torch.tensor(0.0, device=logits.device, requires_grad=True)

        # 3. 只选取有效位置的标签和对应的 logits
        active_labels = shift_labels[mask]                     # [N]
        active_logits = shift_logits[mask]                     # [N, vocab_size]

        # 4. 计算每个有效 token 的 CE loss (reduction='none')
        ce_loss_fct = nn.CrossEntropyLoss(reduction='none')
        ce_per_token = ce_loss_fct(active_logits, active_labels)   # [N]

        # 5. 获取每个有效 token 的概率
        probs = F.softmax(active_logits, dim=-1)                   # [N, vocab_size]
        target_probs = probs.gather(1, active_labels.unsqueeze(1)).squeeze(1)  # [N]

        # 6. 停止梯度，数值裁剪
        target_probs = target_probs.detach()
        target_probs = torch.clamp(target_probs, min=1e-8, max=1.0)   # [N]

        # 7. 加权平均
        loss = (ce_per_token * target_probs).mean()
        return loss

    def compute_loss(self, model, inputs, return_outputs=False):
        pred_outputs = model(**inputs['pred'])
        expl_outputs = model(**inputs['expl'])

        if self.use_dft:
            # 计算 DFT 损失
            pred_dft = self.dft_loss(pred_outputs.logits, inputs['pred']['labels'])
            expl_dft = self.dft_loss(expl_outputs.logits, inputs['expl']['labels'])
            # 计算标准 CE 损失（模型自身返回的 loss）
            pred_ce = pred_outputs.loss
            expl_ce = expl_outputs.loss
            # 混合损失
            pred_loss = self.dft_mix * pred_dft + (1 - self.dft_mix) * pred_ce
            expl_loss = self.dft_mix * expl_dft + (1 - self.dft_mix) * expl_ce
        else:
            pred_loss = pred_outputs.loss
            expl_loss = expl_outputs.loss

        total_loss = pred_loss
        if self.weight_beta != 0:
            total_loss += self.weight_beta * expl_loss
        total_loss /= (1 + self.weight_beta)

        # 日志输出（可选，可注释）
        if self.state.global_step % self.args.logging_steps == 0:
            print(f"Step {self.state.global_step}: pred_loss={pred_loss:.4f}, expl_loss={expl_loss:.4f}, total={total_loss:.4f}")

        return (total_loss, {'pred': pred_outputs, 'expl': expl_outputs}) if return_outputs else total_loss

    def prediction_step(self, model, inputs, prediction_loss_only, ignore_keys=None):
        pred_outputs = super().prediction_step(model, inputs['pred'], prediction_loss_only=False, ignore_keys=ignore_keys)
        expl_outputs = super().prediction_step(model, inputs['expl'], prediction_loss_only=False, ignore_keys=ignore_keys)
        if prediction_loss_only:
            loss = (pred_outputs[0] + self.weight_beta * expl_outputs[0]) / (1 + self.weight_beta)
            return loss, None, None
        else:
            loss = (pred_outputs[0] + self.weight_beta * expl_outputs[0]) / (1 + self.weight_beta)
            return loss, [pred_outputs[1], expl_outputs[1]], [pred_outputs[2], expl_outputs[2]]

# -------------------- LoRA 配置 --------------------
def find_all_linear_names(peft_model, int4=False, int8=False):
    cls = torch.nn.Linear
    if int4 or int8:
        import bitsandbytes as bnb
        if int4:
            cls = bnb.nn.Linear4bit
        elif int8:
            cls = bnb.nn.Linear8bitLt
    lora_module_names = set()
    for name, module in peft_model.named_modules():
        if isinstance(module, cls):
            if 'lm_head' in name or 'output_layer' in name:
                continue
            names = name.split('.')
            lora_module_names.add(names[0] if len(names) == 1 else names[-1])
    return sorted(lora_module_names)

peft_config = LoraConfig(
    r=32,
    lora_alpha=16,
    target_modules=find_all_linear_names(base_model, int4=True),
    lora_dropout=0.05,
    bias="none",
    task_type="CAUSAL_LM",
)
base_model = get_peft_model(base_model, peft_config)

# -------------------- 训练参数（DFT 论文推荐） --------------------
training_args = TrainingArguments(
    per_device_train_batch_size=1,
    gradient_accumulation_steps=1,
    gradient_checkpointing=True,
    prediction_loss_only=False,
    max_grad_norm=0.3,
    num_train_epochs=3,
    learning_rate=5e-5,                # DFT 推荐学习率
    bf16=True,
    save_total_limit=2,
    logging_steps=50,
    output_dir=output_dir,
    optim="paged_adamw_32bit",
    lr_scheduler_type="cosine",        # 余弦退火
    warmup_ratio=0.1,                  # 10% 预热
    remove_unused_columns=False,
    neftune_noise_alpha=5,
)

data_collator = TaskPrefixDataCollator(tokenizer=tokenizer, mlm=False)

trainer = TaskPrefixTrainer(
    model=base_model,
    train_dataset=full_dataset,
    max_seq_length=1048576,
    data_collator=data_collator,
    tokenizer=tokenizer,
    dataset_text_field='text',
    args=training_args,
    use_dft=use_dft,
    dft_mix=dft_mix,
)

# -------------------- 训练 --------------------
trainer.train()
trainer.save_model(output_dir)

# -------------------- 保存最终 checkpoint 和合并模型 --------------------
final_checkpoint_dir = os.path.join(output_dir, "final_checkpoint")
codellama_merged_dir = os.path.join(output_dir, 'codellama_merged')
os.makedirs(final_checkpoint_dir, exist_ok=True)
os.makedirs(codellama_merged_dir, exist_ok=True)
trainer.model.save_pretrained(final_checkpoint_dir)

print('训练完成，开始合并 LoRA 权重...')

del trainer
del base_model
del data_collator
del full_dataset
torch.cuda.empty_cache()
import gc
gc.collect()

base_model = AutoModelForCausalLM.from_pretrained(
    model_name,
    return_dict=True,
    low_cpu_mem_usage=True,
    torch_dtype=torch.float16,
    device_map="auto",
)
model = PeftModel.from_pretrained(base_model, output_dir)
model = model.merge_and_unload()
model.save_pretrained(codellama_merged_dir, safe_serialization=True)

tokenizer = AutoTokenizer.from_pretrained(model_name, trust_remote_code=True)
tokenizer.pad_token = tokenizer.eos_token
tokenizer.padding_side = "right"
tokenizer.save_pretrained(codellama_merged_dir)

print(f'最终模型已保存在：{codellama_merged_dir}')