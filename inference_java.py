import os
import sys
import re
from pathlib import Path
from transformers import pipeline
from transformers import AutoModelForCausalLM, AutoTokenizer, AutoTokenizer
import torch
def extract_first_java_code(s: str) -> str:
    matches = re.findall(r'```java(.*?)```', s, re.DOTALL)
    return matches[0].strip() if matches else ""

# def extract_first_java_code(s: str) -> str:
#     """从文本中提取第一个 Java 代码块，支持多种格式"""
#     # 1. 标准格式：```java ... ```
#     match = re.search(r'```java(.*?)```', s, re.DOTALL)
#     if match:
#         return match.group(1).strip()
#     # 2. 无语言标记的三个反引号：``` ... ```
#     match = re.search(r'```(.*?)```', s, re.DOTALL)
#     if match:
#         return match.group(1).strip()
#     # 3. 尝试提取从 'public class' 或 'import' 开始的连续代码行（启发式）
#     lines = s.split('\n')
#     code_lines = []
#     in_code = False
#     for line in lines:
#         stripped = line.strip()
#         # 代码开始的特征关键字
#         if not in_code and (stripped.startswith('public class') or 
#                             stripped.startswith('import ') or 
#                             stripped.startswith('package ') or
#                             stripped.startswith('class ') or
#                             stripped.startswith('interface ') or
#                             stripped.startswith('enum ')):
#             in_code = True
#         if in_code:
#             code_lines.append(line)
#             # 简单结束条件：遇到空行后若下一行也是空行或非代码特征，可停止（可选）
#             # 这里不做强制截断，保留全部
#     if code_lines:
#         return '\n'.join(code_lines).strip()
#     return ""
BOF = '[INST]'
EOF = '[/INST]'

# if sys.argv[1].startswith('codellama') or sys.argv[1].startswith('mistral'):
#     BOF = '[INST]'
#     EOF = '[/INST]'
# elif sys.argv[1].startswith('starchat'):
#     BOF = '<|system|>\n<|end|>\n<|user|>'
#     EOF = '<|end|>\n<|assistant|>'
# else:
#     print('parameter error ...', flush=True)
#     sys.exit(0)

if sys.argv[1] == 'codellama13b-baseline':
    model_path = 'CodeLlama-13B-Instruct-GPTQ'
elif sys.argv[1] == 'codellama7b-baseline':
    model_path = 'CodeLlama-7B-Instruct-GPTQ'
elif sys.argv[1] == 'starchat-baseline':
    model_path = 'starchat-alpha'
elif sys.argv[1] == 'mistral-baseline':
    model_path = 'Mistral-7B-Instruct-v0.1'
else:
    # model_path = './models/' + sys.argv[1] + '/codellama_merged'
    model_path ="./models/morepair_7b_dft/codellama_merged"

tokenizer = AutoTokenizer.from_pretrained(model_path)
# model = AutoModelForCausalLM.from_pretrained(model_path, device_map="cuda:0", load_in_8bit=True)
model = AutoModelForCausalLM.from_pretrained(model_path, device_map="cuda:0", torch_dtype=torch.float16)
pipe = pipeline("text-generation", model=model, tokenizer=tokenizer)

print('load model success ..', flush=True)

def cal(code, filename):
    prompt = BOF + " This is an incorrect code(" + filename + "):\n```java\n" + code + "\n```\nYou are a software engineer. Can you repair the incorrect code?\n" + EOF + "\n```java\n"
    print(prompt, flush=True)
    cnt = len(tokenizer.tokenize(prompt))
    max_d = 500 - cnt
    while True:
        output = pipe(prompt, min_length=cnt+64, max_length=cnt+max_d, temperature=1.0, do_sample=True)
        full_text = output[0]['generated_text']
        print(full_text)
        ret = extract_first_java_code(full_text.split('[/INST]')[1])
        print('code:', ret, flush=True)
        if ret.strip() != '':
            break
        max_d = min(3000 - cnt, max_d + 500)
    return [full_text, ret]

base_dir = 'evalrepair-java/origin/'
fix_dir = 'evalrepair-java-res/' + sys.argv[1] + '/fixed'

cnt = 0

for file_path in sorted(Path(base_dir).rglob('*.java'), reverse=True):
    full_path = str(file_path)
    print(full_path, flush=True)

    with open(full_path, 'r') as file:
        content = file.read()

    print(content)

    for e in range(3):
        file_name = os.path.basename(full_path)
        fix_name = os.path.join(fix_dir + str(e) + '/', file_name)
        # 跳过已存在的文件
        if os.path.exists(fix_name):
            print(f'Skip {fix_name}, already exists', flush=True)
            continue
        # 增加
        os.makedirs(os.path.dirname(fix_name), exist_ok=True)
        print(fix_name, flush=True)
        full, res = cal(content, file_name)
        if full == None:
            continue
        with open(fix_name, 'w') as file:
            print(res, file=file)
        with open(fix_name + '.log', 'w') as file:
            print(full, file=file)