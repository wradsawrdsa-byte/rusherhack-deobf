import re
from pathlib import Path
pat = re.compile(r"private static <T> T (\w+)\((?:String \w+)?\s*,?\s*Object\.\.\. \w+\)")
found = set()
for p in Path("src").rglob("*.java"):
    text = p.read_text(encoding="utf-8", errors="replace")
    new, k = pat.subn(lambda m: f"private static <T> T {m.group(1)}(Object... args)", text)
    if k:
        p.write_text(new, encoding="utf-8")
        found.add(str(p))
print("files with stubs rewritten:", len(found))
# count remaining typed stubs
left = 0
for p in Path("src").rglob("*.java"):
    t = p.read_text(encoding="utf-8", errors="replace")
    left += len(re.findall(r"private static <T> T \w+\((?!Object\.\.\.)", t))
print("stubs still typed:", left)
