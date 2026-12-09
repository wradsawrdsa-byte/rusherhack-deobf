import re, sys, shutil
from pathlib import Path
APPLY = "--apply" in sys.argv
RESTORE = "--restore" in sys.argv
back = Path("tmp/src-boolint-backup")
if RESTORE:
    byname = {}
    for p in Path("src").rglob("*.java"):
        byname.setdefault(p.name, []).append(p)
    n = 0
    for b in back.glob("*.java"):
        t = byname.get(b.name, [])
        if len(t) == 1: shutil.copy2(b, t[0]); n += 1
    print("restored:", n); raise SystemExit
log = Path("tmp/javac-40.log").read_text(encoding="utf-8", errors="replace").splitlines()
to_int, to_bool = {}, {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: boolean kann nicht in int", ln)
    if m: to_int.setdefault(m.group(1), set()).add(int(m.group(2))); continue
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: int kann nicht in (?:Boolean|boolean)", ln)
    if m: to_bool.setdefault(m.group(1), set()).add(int(m.group(2)))
print("to int:", sum(len(v) for v in to_int.values()), "to Boolean:", sum(len(v) for v in to_bool.values()))
edits = 0; changed = 0
for mapping, wrap in ((to_int, lambda e: f"({e}) ? 1 : 0"), (to_bool, lambda e: f"({e}) != 0")):
    for f, nums in mapping.items():
        p = Path(f); lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
        mod = False
        for n in sorted(nums, reverse=True):
            if n - 1 >= len(lines): continue
            line = lines[n-1].rstrip("\r\n")
            m = re.match(r"^(\s*)(.*?=\s*)(.+);$", line)
            if not m: continue
            rhs = m.group(3).strip()
            if rhs.endswith("? 1 : 0") or rhs.endswith("!= 0"): continue
            lines[n-1] = f"{m.group(1)}{m.group(2)}{wrap(rhs)};\n"
            edits += 1; mod = True
        if mod:
            changed += 1
            if APPLY:
                shutil.copy2(p, back / p.name); p.write_text("".join(lines), encoding="utf-8")
print("edits:", edits, "files:", changed, "apply:", APPLY)
