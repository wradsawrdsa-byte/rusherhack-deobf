import re
from pathlib import Path
log = Path("tmp/javac-14.log").read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: (?:erwartet|Keine Anweisung|Unerwarteter Typ|.*erwartet)", ln)
    if m:
        sites.setdefault(m.group(1), set()).add(int(m.group(2)))
pat = re.compile(r"([\w\)\]]+) \(([^()]*)\) != 0")
total = 0
for f, nums in sites.items():
    p = Path(f)
    lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    for n in sorted(nums):
        if n - 1 >= len(lines):
            continue
        before = lines[n-1]
        new, k = pat.subn(r"(\1 \2) != 0", before)
        if k:
            lines[n-1] = new
            total += k
            print("  ", f.split(chr(92))[-1], n)
            print("   before:", before.strip()[:110])
            print("   after :", new.strip()[:110])
    p.write_text("".join(lines), encoding="utf-8")
print("fixed lines:", total, "in files:", len(sites))
