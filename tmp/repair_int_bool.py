import re
from pathlib import Path
lines = Path("tmp/javac-12.log").read_text(encoding="utf-8", errors="replace").splitlines()
files = set()
for ln in lines:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: int kann nicht in boolean", ln)
    if m:
        files.add(m.group(1))
pat = re.compile(r"([\w\)\]]+)\s+\((>>|<<|>>>|[&|^+\-*/%]) ([^()]*)\) != 0")
total = 0
for f in files:
    p = Path(f)
    text = p.read_text(encoding="utf-8", errors="replace")
    new, k = pat.subn(r"(\1 \2 \3) != 0", text)
    if k:
        p.write_text(new, encoding="utf-8")
        total += k
print("repaired sites:", total)
