import re, sys, shutil
from pathlib import Path
APPLY = "--apply" in sys.argv
RESTORE = "--restore" in sys.argv
back = Path("tmp/src-throw-backup")
if RESTORE:
    byname = {}
    for p in Path("src").rglob("*.java"):
        byname.setdefault(p.name, []).append(p)
    n = 0
    for b in back.glob("*.java"):
        t = byname.get(b.name, [])
        if len(t) == 1:
            shutil.copy2(b, t[0]); n += 1
    print("restored:", n); raise SystemExit
log = Path("tmp/javac-38.log").read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: Object kann nicht in Throwable", ln)
    if m: sites.setdefault(m.group(1), set()).add(int(m.group(2)))
print("files:", len(sites), "sites:", sum(len(v) for v in sites.values()))
shown = 0; edits = 0; changed = 0
for f, nums in sites.items():
    p = Path(f); lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    mod = False
    for n in sorted(nums, reverse=True):
        if n - 1 >= len(lines): continue
        line = lines[n-1]
        if shown < 4:
            print(f"  {p.name}:{n} | {line.strip()[:110]}"); shown += 1
        m = re.match(r"^(\s*)throw\s+(?!\(Throwable\))(.+);\s*$", line.rstrip())
        if not m: continue
        lines[n-1] = f"{m.group(1)}throw (Throwable){m.group(2)};\n"
        edits += 1; mod = True
    if mod:
        changed += 1
        if APPLY:
            shutil.copy2(p, back / p.name)
            p.write_text("".join(lines), encoding="utf-8")
print("throw casts:", edits, "files:", changed, "apply:", APPLY)
