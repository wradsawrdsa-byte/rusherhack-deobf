import re
from pathlib import Path
def invert(line):
    i = line.find("= (")
    if i == -1: return line
    start = i + 2
    depth = 0; j = start
    while j < len(line):
        if line[j] == "(": depth += 1
        elif line[j] == ")":
            depth -= 1
            if depth == 0: break
        j += 1
    if j >= len(line): return line
    rest = line[j+1:]
    if not re.match(r"^\s*\?\s*1\s*:\s*0\s*;", rest): return line
    inner = line[start+1:j]
    return line[:i] + "= " + inner + ";" + ("\r\n" if line.endswith("\r\n") else "\n")
n = 0; files = 0
for p in Path("src").rglob("*.java"):
    t = p.read_text(encoding="utf-8", errors="replace")
    if "? 1 : 0;" not in t: continue
    out = []
    hit = False
    for ln in t.splitlines(keepends=True):
        new = invert(ln)
        if new != ln: hit = True; n += 1
        out.append(new)
    if hit:
        p.write_text("".join(out), encoding="utf-8"); files += 1
print("inverted:", n, "files:", files)
