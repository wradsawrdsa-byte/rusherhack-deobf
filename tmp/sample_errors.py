import re
from pathlib import Path
log = Path("tmp/javac-17.log").read_text(encoding="utf-8", errors="replace").splitlines()
def show(kind, limit=3, ctx=2):
    print("="*20, kind, "="*20)
    shown = 0
    for i, ln in enumerate(log):
        m = re.match(r"^(\S+\.java):(\d+): Fehler: (.*)$", ln)
        if not m or kind not in m.group(3):
            continue
        f, n = m.group(1), int(m.group(2))
        try:
            lines = Path(f).read_text(encoding="utf-8", errors="replace").splitlines()
        except Exception:
            continue
        print(f"-- {f.split(chr(92))[-1]}:{n}  [{m.group(3)[:60]}]")
        detail = [log[i+1].strip() for _ in range(1)]
        if i+1 < len(log) and "Symbol:" in log[i+1]:
            print("   detail:", log[i+1].strip()[:100])
        for k in range(max(0, n-1-ctx), min(len(lines), n+ctx)):
            print(f"   {k+1:5d}| {lines[k].strip()[:120]}")
        shown += 1
        if shown >= limit:
            break
show("String kann nicht in Lookup")
show("ungültige Operandentypen")
show("Class<?>[] kann nicht in Method")
