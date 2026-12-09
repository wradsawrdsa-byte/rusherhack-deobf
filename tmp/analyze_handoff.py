import re, collections
from pathlib import Path
log = Path("tmp/javac-32.log").read_text(encoding="utf-8", errors="replace").splitlines()
want = ["Method kann nicht in Class<?>[]", "Class<?>[] kann nicht in Method", "String kann nicht in Method"]
seen = {w: 0 for w in want}
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: (.*)$", ln)
    if not m: continue
    msg = m.group(2)
    for w in want:
        if msg.startswith(w) and seen[w] < 2:
            f, n = m.group(1), int(m.group(2))
            src = Path(f).read_text(encoding="utf-8", errors="replace").splitlines()[n-1].strip()
            print(f"[{w}] {f.split(chr(92))[-1]}:{n}\n    {src[:130]}")
            seen[w] += 1
