import re
from pathlib import Path
log = Path("tmp/javac-18.log").read_text(encoding="utf-8", errors="replace").splitlines()
def show(kind, limit=3, ctx=2):
    print("="*18, kind, "="*18)
    shown = 0
    for i, ln in enumerate(log):
        m = re.match(r"^(\S+\.java):(\d+): Fehler: (.*)$", ln)
        if not m or kind.lower() not in m.group(3).lower():
            continue
        f, n = m.group(1), int(m.group(2))
        try:
            lines = Path(f).read_text(encoding="utf-8", errors="replace").splitlines()
        except Exception:
            continue
        print(f"-- {f.split(chr(92))[-1]}:{n} [{m.group(3)[:70]}]")
        for k in range(max(0, n-1-ctx), min(len(lines), n+ctx)):
            print(f"   {k+1:5d}| {lines[k].strip()[:118]}")
        shown += 1
        if shown >= limit: break
show("Operandentypen")
show("Object kann nicht in T")
