import re, collections
from pathlib import Path
log = Path("tmp/javac-32.log").read_text(encoding="utf-8", errors="replace").splitlines()
ops = collections.Counter(); samples = collections.defaultdict(list)
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Ungültige Operandentypen für unären Operator (.*)$", ln)
    if not m: continue
    ops[m.group(3)] += 1
    if len(samples[m.group(3)]) < 3:
        f, n = m.group(1), int(m.group(2))
        try:
            src = Path(f).read_text(encoding="utf-8", errors="replace").splitlines()[n-1].strip()
        except Exception:
            src = "?"
        samples[m.group(3)].append((f.split(chr(92))[-1], n, src[:110]))
print("== unary operator histogram ==")
for op, c in ops.most_common(10):
    print(f"{c:6d}  {op}")
    for f, n, s in samples[op]:
        print(f"        {f}:{n}  {s}")
