import os
import torch
from datasets import load_dataset
from transformers import Trainer
from transformers import (
    AutoModelForCausalLM,
    AutoTokenizer,
    BitsAndBytesConfig,
    TrainingArguments,
)
from peft import LoraConfig, get_peft_model, prepare_model_for_kbit_training, PeftModel
from trl import SFTTrainer
import sys
import torch.nn as nn

max_len = 2048

model_name = sys.argv[1]
full_dataset = load_dataset("json", data_files=sys.argv[2], split="train")
output_dir = 'models/' + sys.argv[3]  # 输出路径改成 stdft_7b 即可

# 4bit量化配置（和MORepair完全一样）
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

# 分词器配置（不变）
tokenizer = AutoTokenizer.from_pretrained(model_name)
tokenizer.pad_token = tokenizer.eos_token
eos_token_id = tokenizer.eos_token_id
tokenizer.padding_side = "right"

# ===================== 【核心修改】单任务DataCollator，仅提取代码修复部分 =====================
from transformers import DataCollatorForLanguageModeling

class SingleTaskDataCollator(DataCollatorForLanguageModeling):
    """
    标准单目标微调的数据处理器
    仅提取代码修复任务部分：[prefix] + [prediction]
    忽略修复逻辑解释部分，确保与MORepair形成公平对比
    """
    def __call__(self, features, return_tensors=None):
        processed_features = []
        
        for feature in features:
            input_ids = feature['input_ids']
            attention_mask = feature['attention_mask']
            
            # 找到EOS token的位置（数据格式：[prefix] <eos> [prediction] <eos> [explanation]）
            split_indices = [i for i, x in enumerate(input_ids) if x == eos_token_id]
            
            # 确保至少有1个分割点
            if len(split_indices) < 1:
                print('data illegal, not enough split points!')
                sys.exit(0)
            
            # 仅提取预测部分：[prefix] + [prediction]
            if len(split_indices) >= 2:
                # 有预测和解释两部分，只取预测部分（第一个和第二个EOS之间）
                processed_features.append({
                    'input_ids': (input_ids[:split_indices[0]] + input_ids[split_indices[0]+1:split_indices[1]])[:max_len-1] + [2],
                    'attention_mask': (attention_mask[:split_indices[0]] + attention_mask[split_indices[0]+1:split_indices[1]])[:max_len-1] + [1]
                })
            else:
                # 只有预测部分
                processed_features.append({
                    'input_ids': (input_ids[:split_indices[0]] + input_ids[split_indices[0]+1:])[:max_len-1] + [2],
                    'attention_mask': (attention_mask[:split_indices[0]] + attention_mask[split_indices[0]+1:])[:max_len-1] + [1]
                })
        
        # 使用父类方法处理
        processed_features = super().__call__(processed_features, return_tensors)
        return processed_features

# ===================== 【核心修改2】使用原生SFTTrainer，无自定义Loss =====================

# QLoRA配置（和MORepair完全一样，一字不改）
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
            if 'lm_head' in name:
                continue
            if 'output_layer' in name:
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

# 训练参数（和MORepair完全一样）
training_args = TrainingArguments(
    per_device_train_batch_size=1,
    gradient_accumulation_steps=1,
    gradient_checkpointing =True,
    max_grad_norm= 0.3,
    num_train_epochs=3,
    learning_rate=2e-4,
    bf16=True,
    save_total_limit=3,
    logging_steps=100,
    output_dir=output_dir,
    optim="paged_adamw_32bit",
    lr_scheduler_type="constant",
    warmup_ratio=0.05,
    remove_unused_columns = False,
    neftune_noise_alpha=5,
)

# ===================== 【核心修改3】使用原生SFTTrainer，无自定义Loss =====================
data_collator = SingleTaskDataCollator(tokenizer=tokenizer, mlm=False)

trainer = SFTTrainer(
    model=base_model,
    train_dataset=full_dataset,
    max_seq_length=max_len,
    data_collator=data_collator,
    tokenizer=tokenizer,
    dataset_text_field='text',
    args=training_args,
)

# 训练（不变）
# trainer.train()
# start training

def _safe_load_rng_state(self, checkpoint):
    rng_file = os.path.join(checkpoint, "rng_state.pth")
    if not os.path.exists(rng_file):
        return
    # 关键点：手动指定 weights_only=False
    checkpoint_rng_state = torch.load(rng_file, map_location="cpu", weights_only=False)
    # ... (后续的恢复随机数状态逻辑与原来相同)

# 将 Trainer 类的原有方法替换掉
Trainer._load_rng_state = _safe_load_rng_state
trainer.train(resume_from_checkpoint="models/output/stdft_7b/checkpoint-4500")
trainer.save_model(output_dir)

# 保存&合并模型（不变）
final_checkpoint_dir = os.path.join(output_dir, "final_checkpoint")
codellama_merged_dir = os.path.join(output_dir, 'codellama_merged')
os.makedirs(final_checkpoint_dir, exist_ok=True)
os.makedirs(codellama_merged_dir, exist_ok=True)
trainer.model.save_pretrained(final_checkpoint_dir)

print('training process finished ...')

# 释放显存
del trainer
del base_model
import gc
torch.cuda.empty_cache()
gc.collect()
gc.collect()

# 合并LoRA权重（不变）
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
print('merge model success ...')

# 保存分词器（不变）
tokenizer.save_pretrained(codellama_merged_dir)