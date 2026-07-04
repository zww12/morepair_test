import os
import sys
import re
from pathlib import Path
from transformers import pipeline, AutoModelForCausalLM, AutoTokenizer
import torch

# -------------------- 增强的代码提取函数 --------------------
def extract_first_java_code(s: str) -> str:
    """从文本中提取第一个 Java 代码块，支持多种格式"""
    # 1. 标准格式：```java ... ```
    match = re.search(r'```java(.*?)```', s, re.DOTALL)
    if match:
        return match.group(1).strip()
    # 2. 无语言标记的三个反引号：``` ... ```
    match = re.search(r'```(.*?)```', s, re.DOTALL)
    if match:
        return match.group(1).strip()
    # 3. 尝试提取从 'public class' 或 'import' 开始的连续代码行（启发式）
    lines = s.split('\n')
    code_lines = []
    in_code = False
    for line in lines:
        stripped = line.strip()
        # 代码开始的特征关键字
        if not in_code and (stripped.startswith('public class') or 
                            stripped.startswith('import ') or 
                            stripped.startswith('package ') or
                            stripped.startswith('class ') or
                            stripped.startswith('interface ') or
                            stripped.startswith('enum ')):
            in_code = True
        if in_code:
            code_lines.append(line)
            # 简单结束条件：遇到空行后若下一行也是空行或非代码特征，可停止（可选）
            # 这里不做强制截断，保留全部
    if code_lines:
        return '\n'.join(code_lines).strip()
    return ""

# -------------------- 模型路径判断 --------------------
BOF = '[INST]'
EOF = '[/INST]'

if len(sys.argv) < 2:
    print("Usage: python inference_java.py <model_tag>", flush=True)
    sys.exit(1)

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
    model_path = f'./models/{model_tag}/codellama_merged'

# -------------------- 加载模型 --------------------
print(f'Loading model from {model_path} ...', flush=True)
tokenizer = AutoTokenizer.from_pretrained(model_path)
model = AutoModelForCausalLM.from_pretrained(
    model_path,
    device_map="cuda:0",
    torch_dtype=torch.float16
)
pipe = pipeline("text-generation", model=model, tokenizer=tokenizer)
print('Model loaded successfully.', flush=True)

# -------------------- 修复函数 --------------------
def cal(code, filename):
    prompt = (f"{BOF} This is an incorrect code({filename}):\n```java\n{code}\n```\n"
              f"You are a software engineer. Can you repair the incorrect code?\n{EOF}\n```java\n")
    print(prompt, flush=True)
    
    cnt = len(tokenizer.tokenize(prompt))
    max_d = 500 - cnt          # 初始额外生成长度
    max_attempts = 5           # 最多尝试次数，避免无限循环
    
    for attempt in range(max_attempts):
        print(f"\n--- Attempt {attempt+1}/{max_attempts} ---", flush=True)
        # 生成补丁
        output = pipe(prompt, 
                      min_length=cnt+64, 
                      max_length=cnt+max_d,
                      temperature=1.0, 
                      do_sample=True)
        full_text = output[0]['generated_text']
        print("Generated full text:", flush=True)
        print(full_text, flush=True)
        
        # 提取 [/INST] 之后的部分（如果存在）
        if EOF in full_text:
            after_inst = full_text.split(EOF)[-1]
        else:
            after_inst = full_text
        
        ret = extract_first_java_code(after_inst)
        print(f"Extracted code: {ret[:200]}..." if len(ret) > 200 else f"Extracted code: {ret}", flush=True)
        
        if ret.strip():
            return [full_text, ret]
        
        # 未提取到代码，增大生成长度再试
        max_d = min(3000 - cnt, max_d + 500)
        print(f"No valid code found, increasing max_d to {max_d}", flush=True)
    
    print(f"Failed to extract code after {max_attempts} attempts.", flush=True)
    return [full_text, ""]   # 返回空补丁

# -------------------- 批量修复 --------------------
base_dir = 'evalrepair-java/origin/'
fix_dir = f'evalrepair-java-res/{model_tag}/fixed'

# 确保输出目录存在
os.makedirs(fix_dir + '0', exist_ok=True)
os.makedirs(fix_dir + '1', exist_ok=True)
os.makedirs(fix_dir + '2', exist_ok=True)

for file_path in sorted(Path(base_dir).rglob('*.java'), reverse=True):
    full_path = str(file_path)
    print(f"\nProcessing: {full_path}", flush=True)
    
    with open(full_path, 'r', encoding='utf-8') as f:
        content = f.read()
    print("Original code:\n", content[:300], "...", flush=True)
    
    for e in range(3):
        file_name = os.path.basename(full_path)
        round_dir = fix_dir + str(e)
        fix_name = os.path.join(round_dir, file_name)
        
        if os.path.exists(fix_name):
            print(f'Skip {fix_name}, already exists', flush=True)
            continue
        
        os.makedirs(round_dir, exist_ok=True)
        print(f"Generating candidate {e+1}: {fix_name}", flush=True)
        
        full, res = cal(content, file_name)
        if full is None:
            continue
        
        with open(fix_name, 'w', encoding='utf-8') as f:
            print(res, file=f)
        with open(fix_name + '.log', 'w', encoding='utf-8') as f:
            print(full, file=f)
        print(f"Saved patch to {fix_name}", flush=True)

print("\nAll done.", flush=True)