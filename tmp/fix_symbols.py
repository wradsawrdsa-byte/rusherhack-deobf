import re
from pathlib import Path
log = Path("tmp/javac-25.log").read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Symbol nicht gefunden", ln)
    if not m: continue
    sym = ""
    for k in range(i + 1, min(i + 6, len(log))):
        s = re.search(r"Symbol:\s*Klasse\s+(\w+)", log[k])
        if s: sym = s.group(1); break
    if sym and i + 1 < len(log) and ("@" + sym) in log[i+1]:
        sites.setdefault(m.group(1), set()).add(sym)
removed = 0
for f, names in sites.items():
    p = Path(f); t = p.read_text(encoding="utf-8", errors="replace")
    for n in names:
        t, k = re.subn(r"@" + re.escape(n) + r"\b(\s*\((?:[^()]|\([^()]*\))*\))?", "", t)
        removed += k
    p.write_text(t, encoding="utf-8")
print("annotation usages removed:", removed, "files:", len(sites))
# dedupe identical overloads per file
ONE = re.compile(r"(?m)^[ \t]*(?:public |protected |private )?static <T> T (\w+)\(Object\.\.\. args\) \{ return null; \}\n")
for p in sorted(Path("src").rglob("*.java")):
    t = p.read_text(encoding="utf-8", errors="replace")
    seen = set(); spans = []
    for m in ONE.finditer(t):
        n = m.group(1)
        if n in seen: spans.append((m.start(), m.end()))
        else: seen.add(n)
    if spans:
        for s, e in reversed(spans): t = t[:s] + t[e:]
        p.write_text(t, encoding="utf-8")
print("dedupe done")
