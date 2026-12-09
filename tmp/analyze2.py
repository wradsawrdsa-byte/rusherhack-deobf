import re, collections
from pathlib import Path
log = Path("tmp/javac-32.log").read_text(encoding="utf-8", errors="replace").splitlines()
def hist(key, tail_re, limit=4):
    hist = collections.Counter(); samples = collections.defaultdict(list)
    for i, ln in enumerate(log):
        m = re.match(r"^(\S+\.java):(\d+): Fehler: (.*)$", ln)
        if not m or key not in m.group(3): continue
        t = re.search(tail_re, m.group(3))
        k = t.group(1) if t else "?"
        hist[k] += 1
        if len(samples[k]) < limit:
            f, n = m.group(1), int(m.group(2))
            try: src = Path(f).read_text(encoding="utf-8", errors="replace").splitlines()[n-1].strip()
            except Exception: src = "?"
            samples[k].append((f.split(chr(92))[-1], n, src[:115]))
    print("="*12, key, "="*12)
    for k, c in hist.most_common(6):
        print(f"{c:6d}  {k}")
        for f, n, s in samples[k]:
            print(f"        {f}:{n}  {s}")
hist("Operandentypen", r'Operator (.*)$')
hist("kann nicht in Method", r'Inkompatible Typen: (.*)$')
hist("kann nicht in Class", r'Inkompatible Typen: (.*)$')
hist("kann nicht in Lookup", r'Inkompatible Typen: (.*)$')
hist("kann nicht in T ", r'Inkompatible Typen: (.*)$')
