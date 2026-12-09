import re, sys, shutil
from pathlib import Path
APPLY = "--apply" in sys.argv
RESTORE = "--restore" in sys.argv
back = Path("tmp/src-dupdecl-backup")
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
log = Path(__import__("sys").argv[2] if len([a for a in __import__("sys").argv if a.endswith(".log")]) else "tmp/javac-35.log").read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Variable (\w+) ist bereits", ln)
    if m:
        sites.setdefault(m.group(1), []).append((int(m.group(2)), m.group(3)))
edits = 0; changed = 0
for f, entries in sites.items():
    p = Path(f)
    lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    mod = False
    for n, name in sorted(entries, reverse=True):
        if n - 1 >= len(lines): continue
        line = lines[n-1]
        decl = re.match(r"^(\s*)(?:final\s+)?[\w<>\[\]., ?]+\s+" + re.escape(name) + r"\s*(=)\s*(.*)$", line)
        if decl:
            lines[n-1] = f"{decl.group(1)}{name} {decl.group(2)} {decl.group(3)}"
            edits += 1; mod = True; continue
        bare = re.match(r"^(\s*)(?:final\s+)?[\w<>\[\]., ?]+\s+" + re.escape(name) + r"\s*;\s*$", line)
        if bare:
            lines[n-1] = ""
            edits += 1; mod = True
    if mod:
        changed += 1
        if APPLY:
            shutil.copy2(p, back / p.name)
            p.write_text("".join(lines), encoding="utf-8")
print("edits:", edits, "files:", changed, "apply:", APPLY)
