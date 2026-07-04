import os
import sys
import re
from pathlib import Path
import torch
from transformers import pipeline, AutoModelForCausalLM, AutoTokenizer
from peft import PeftModel

def extract_first_java_code(s: str) -> str:
    matches = re.findall(r'```java(.*?)```', s, re.DOTALL)
    return matches[0].strip() if matches else ""

BOF = '[INST]'
EOF = '[/INST]'

# ------------------ 参数配置 ------------------
BASE_MODEL_NAME = "./models/CodeLlama-7b-Instruct-hf"   # 基座模型路径
model_key = sys.argv[1]
LORA_PATH = "./models/output/morepair_7b_tessy/final_checkpoint"   # LoRA 适配器路径

# 1. 加载基座模型（与训练脚本合并部分完全一致：float16，无量化，device_map="auto"）
base_model = AutoModelForCausalLM.from_pretrained(
    BASE_MODEL_NAME,
    return_dict=True,
    low_cpu_mem_usage=True,
    torch_dtype=torch.float16,
    device_map="auto",
)

# 2. 加载 LoRA 适配器并合并（不保存）
model = PeftModel.from_pretrained(base_model, LORA_PATH)
model = model.merge_and_unload()          # 合并 LoRA 权重到基座模型
print("Model merged successfully (not saved to disk).")

# 3. 加载 tokenizer
tokenizer = AutoTokenizer.from_pretrained(BASE_MODEL_NAME)
tokenizer.pad_token = tokenizer.eos_token
tokenizer.padding_side = "right"

# 4. 创建生成 pipeline
pipe = pipeline("text-generation", model=model, tokenizer=tokenizer)

print('Load model success ..', flush=True)

# ------------------ 以下原有代码不变 ------------------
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
        if os.path.exists(fix_name):
            print(f'Skip {fix_name}, already exists', flush=True)
            continue
        os.makedirs(os.path.dirname(fix_name), exist_ok=True)
        print(fix_name, flush=True)
        full, res = cal(content, file_name)
        if full == None:
            continue
        with open(fix_name, 'w') as file:
            print(res, file=file)
        with open(fix_name + '.log', 'w') as file:
            print(full, file=file)