import re, collections
from pathlib import Path
lines = Path("tmp/javac-10.log").read_text(encoding="utf-8", errors="replace").splitlines()
per = collections.Counter(); kinds = collections.Counter()
samples = collections.defaultdict(list)
cur = None
for i, ln in enumerate(lines):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: (.*)$", ln)
    if m:
        cur = (m.group(1), int(m.group(2)))
        per[m.group(1)] += 1
        kinds[m.group(3)[:40]] += 1
        samples[m.group(3)[:40]].append(cur)
print("== per file top 12 ==")
for f, c in per.most_common(12):
    print(f"{c:6d}  {f.split(chr(92))[-1]}")
print("== kinds ==")
for k, c in kinds.most_common(8):
    print(f"{c:6d}  {k}")
for k in list(kinds)[:0]:
    pass
