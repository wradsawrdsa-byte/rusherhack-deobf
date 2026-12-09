import re, collections
from pathlib import Path
log = Path("tmp/javac-38.log").read_text(encoding="utf-8", errors="replace").splitlines()
shapes = collections.Counter(); samples = collections.defaultdict(list)
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: (.*kann nicht in T konvertiert werden)", ln)
    if not m: continue
    f, n = m.group(1), int(m.group(2))
    try: src = Path(f).read_text(encoding="utf-8", errors="replace").splitlines()[n-1]
    except Exception: continue
    s = src.strip()
    if s.startswith("return "): k = "return"
    elif re.match(r"^[\w.\[\]]+\s*=\s*", s): k = "assign"
    elif "(" in s: k = "arg/cast"
    else: k = "other"
    shapes[k] += 1
    if len(samples[k]) < 5: samples[k].append((Path(f).name, n, s[:110]))
for k, c in shapes.most_common():
    print(f"{c:6d}  {k}")
    for f, n, s in samples[k]:
        print(f"        {f}:{n}  {s}")
