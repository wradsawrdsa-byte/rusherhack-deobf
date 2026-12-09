import re
from pathlib import Path
log = Path("tmp/javac-27.log").read_text(encoding="utf-8", errors="replace").splitlines()
targets = {}
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: .*bereits definiert", ln)
    if not m:
        continue
    name = None
    for k in range(i, min(i + 8, len(log))):
        s = re.search(r"Methode\s+(\w+)\s*\(", log[k])
        if s:
            name = s.group(1); break
    if name:
        targets.setdefault(m.group(1), set()).add(name)
print("files:", len(targets), "names:", {k.split(chr(92))[-1]: sorted(v) for k, v in targets.items()})
for f, names in targets.items():
    p = Path(f); lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    out = []; i = 0
    while i < len(lines):
        s = lines[i].strip()
        hit = re.match(r"(?:public |protected |private )?static <T> T (\w+)\(Object\.\.\. args\)", s)
        if hit and hit.group(1) in names:
            if s.endswith("}"):
                i += 1; continue
            while i < len(lines) and lines[i].strip() != "}":
                i += 1
            i += 1
            continue
        out.append(lines[i]); i += 1
    p.write_text("".join(out), encoding="utf-8")
print("done")
