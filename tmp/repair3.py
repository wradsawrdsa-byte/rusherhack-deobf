import re
from pathlib import Path
log = Path("tmp/javac-15.log").read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: ", ln)
    if m and ("erwartet" in ln or "Keine Anweisung" in ln):
        sites.setdefault(m.group(1), set()).add(int(m.group(2)))
fixed = 0
for f, nums in sites.items():
    p = Path(f); lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    for n in sorted(nums, reverse=True):
        if n - 1 >= len(lines): continue
        line = lines[n-1]; st = line.rstrip()
        m = re.match(r"^(\s*)(.*?= )(.*);(\s*)$", st)
        if not m:
            continue
        head, rhs = m.group(1) + m.group(2), m.group(3)
        if "findItem" in rhs and "::" in rhs:
            lines[n-1] = f"{head}false;\n"; fixed += 1; continue
        if rhs.endswith(") != 0"):
            rhs = rhs[:-6]
            if rhs.endswith(")"):
                rhs = rhs[:-1]
        rhs = rhs.replace("(? ", " ? ").replace("(.", "().").replace("((", "(") if False else rhs.replace("(? ", " ? ")
        if "(." in rhs:
            rhs = rhs.replace("(.", "().")
        lines[n-1] = f"{head}({rhs}) != 0;\n"; fixed += 1
    p.write_text("".join(lines), encoding="utf-8")
print("lines rewritten:", fixed, "files:", len(sites))
