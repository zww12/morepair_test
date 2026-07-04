import os
import sys
import re
from pathlib import Path
from transformers import pipeline, AutoModelForCausalLM, AutoTokenizer
import torch

def extract_first_java_code(s: str) -> str:
    """提取第一个Java代码块"""
    matches = re.findall(r'```java(.*?)```', s, re.DOTALL)
    return matches[0].strip() if matches else ""

BOF = '[INST]'
EOF = '[/INST]'

# 模型选择（增加参数保护）
if len(sys.argv) < 2:
    # 若无参数，默认使用合并后的模型
    model_path = "./models/output/morepair_7b/codellama_merged"
    model_tag = "morepair"  # 用于输出目录
    print("未指定模型参数，使用默认模型: morepair", flush=True)
else:
    model_tag = sys.argv[1]
    if model_tag == 'codellama13b-baseline':
        model_path = 'CodeLlama-13B-Instruct-GPTQ'
    elif model_tag == 'codellama7b-baseline':
        model_path = 'CodeLlama-7B-Instruct-GPTQ'
    elif model_tag == 'starchat-baseline':
        model_path = 'starchat-alpha'
    elif model_tag == 'mistral-baseline':
        model_path = 'Mistral-7B-Instruct-v0.1'
    else:
        # model_path = "./models/output/morepair_7b/codellama_merged"
        model_path = "./models/output/morepair_7b_tessy/codellama_merged"

# 加载模型与Tokenizer
tokenizer = AutoTokenizer.from_pretrained(model_path)
model = AutoModelForCausalLM.from_pretrained(
    model_path, device_map="cuda:0", torch_dtype=torch.float16
)
pipe = pipeline("text-generation", model=model, tokenizer=tokenizer)
print('load model success ..', flush=True)

# 获取模型最大长度（用于防止超出上下文）
MODEL_MAX_LENGTH = getattr(tokenizer, 'model_max_length', 4096)

def cal(code, filename):
    """
    双代理修复：生成补丁 → 验证补丁 → 最多3次尝试
    双代理机制：一个代理负责生成修复代码，另一个代理负责验证修复结果
    最多尝试3次修复，每次失败后增加生成长度
    """
    # 初始化变量，避免未绑定错误
    initial_patch = ""  # 存储生成的补丁代码
    full_text = ""      # 存储完整的生成文本

    # 构建基础提示词，包含原始代码和修复要求
    base_prompt = (
        f"{BOF} This is an incorrect code({filename}):\n"
        f"```java\n{code}\n```\n"
        "You are a software engineer. Can you repair the incorrect code?\n"
        f"{EOF}\n```java\n"
    )
    # 计算基础提示词的token数量
    cnt = len(tokenizer.tokenize(base_prompt))
    # 计算最大允许的额外token数，确保不超过模型限制
    max_d = max(0, 500 - cnt)  # 确保非负

    # 最多尝试3次修复
    for _ in range(3):
        # 生成补丁
        min_len = cnt + 64  # 设置最小生成长度
        max_len = min(cnt + max_d, MODEL_MAX_LENGTH)  # 设置最大生成长度
        # 使用模型生成修复代码
        output = pipe(
            base_prompt,
            min_length=min_len,
            max_length=max_len,
            temperature=1.0,
            do_sample=True
        )
        full_text = output[0]['generated_text']
        # 提取生成部分中的Java代码
        after_inst = full_text.split(EOF)[-1] if EOF in full_text else full_text
        initial_patch = extract_first_java_code(after_inst)

        # 如果生成的代码为空，增加生成长度并继续下一次尝试
        if not initial_patch.strip():
            max_d = min(3000 - cnt, max_d + 500)
            continue

        # 验证代理：验证生成的修复代码是否正确
        validate_prompt = (
            f"{BOF}Check if the Java repair is correct. "
            "Output ONLY 'CORRECT' or 'INCORRECT'.\n"
            "Buggy code:\n"
            f"```java\n{code}\n```\n"
            "Repaired code:\n"
            f"```java\n{initial_patch}\n```\n{EOF}"
        )
        # 使用验证模型检查修复结果
        val_output = pipe(
            validate_prompt,
            max_new_tokens=10,
            temperature=0.0,
            do_sample=False
        )
        val_text = val_output[0]['generated_text']
        # 取最后一部分并严格判断 CORRECT
        last_part = val_text.split(EOF)[-1].strip()
        # 避免误判：必须包含 CORRECT 且不含 INCORRECT
        if "CORRECT" in last_part and "INCORRECT" not in last_part:
            print(f'code: {initial_patch}', flush=True)
            return [full_text, initial_patch]

        # 未通过验证，增加生成长度
        max_d = min(3000 - cnt, max_d + 500)

    # 兜底：返回最后一次生成结果（可能为空）
    print(f'code: {initial_patch}', flush=True)
    return [full_text, initial_patch]

# 路径配置
base_dir = 'evalrepair-java/origin/'
fix_dir = os.path.join('evalrepair-java-res', model_tag, 'fixed')

# 检查源代码目录是否存在
if not os.path.exists(base_dir):
    raise FileNotFoundError(f"源代码目录不存在: {base_dir}")

# 批量修复
for file_path in sorted(Path(base_dir).rglob('*.java'), reverse=True):
    full_path = str(file_path)
    print(full_path, flush=True)

    with open(full_path, 'r', encoding='utf-8') as file:
        content = file.read()

    file_name = os.path.basename(full_path)

    # 生成3个不同版本的修复（不同子目录）
    for e in range(3):
        round_dir = os.path.join(fix_dir + str(e))  # 例如 fixed0, fixed1, fixed2
        fix_name = os.path.join(round_dir, file_name)

        if os.path.exists(fix_name):
            print(f'Skip {fix_name}, already exists', flush=True)
            continue

        os.makedirs(round_dir, exist_ok=True)
        print(fix_name, flush=True)

        full, res = cal(content, file_name)

        with open(fix_name, 'w', encoding='utf-8') as file:
            print(res, file=file)
        with open(fix_name + '.log', 'w', encoding='utf-8') as file:
            print(full, file=file)