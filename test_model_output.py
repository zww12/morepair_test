import torch
from transformers import AutoModelForCausalLM, AutoTokenizer

model_path = "./models/morepair_7b_dft/codellama_merged"
tokenizer = AutoTokenizer.from_pretrained(model_path)
model = AutoModelForCausalLM.from_pretrained(model_path, device_map="cuda:0", torch_dtype=torch.float16)
model.eval()

BOF = '[INST]'
EOF = '[/INST]'
buggy_code = "public class Test { public static void main(String[] args) { System.out.println(1); } }"
filename = "Test.java"

prompt = (f"{BOF} This is an incorrect code({filename}):\n```java\n{buggy_code}\n```\n"
          f"You are a software engineer. Can you repair the incorrect code?\n{EOF}\n```java\n")

inputs = tokenizer(prompt, return_tensors="pt").to("cuda")
output_ids = model.generate(
    **inputs,
    max_new_tokens=512,
    temperature=1.0,
    do_sample=True,
    pad_token_id=tokenizer.eos_token_id
)
full_text = tokenizer.decode(output_ids[0], skip_special_tokens=True)
print("=== GENERATED TEXT ===\n")
print(full_text)
print("\n=== END ===\n")