import re, sys
from pathlib import Path
log = Path(sys.argv[1]).read_text(encoding="utf-8", errors="replace").splitlines()
missing, files = set(), {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Package (\S+) ist nicht vorhanden", ln)
    if m:
        missing.add(m.group(3)); files.setdefault(m.group(1), True)
print("missing packages:", len(sorted(missing)))
cleaned = 0; removed = 0
for f in files:
    p = Path(f)
    text = p.read_text(encoding="utf-8", errors="replace")
    names = []
    keep = []
    for ln in text.splitlines(keepends=True):
        s = ln.strip()
        if s.startswith("import "):
            target = s[len("import "):].rstrip(";\r\n").strip()
            pkg = target.rsplit(".", 1)[0]
            if any(pkg == mp or pkg.startswith(mp + ".") for mp in missing):
                names.append(target.rsplit(".", 1)[-1]); removed += 1
                continue
        keep.append(ln)
    new = "".join(keep)
    for n in names:
        new, k = re.subn(r"@" + re.escape(n) + r"\b(\s*\((?:[^()]|\([^()]*\))*\))?", "", new)
        removed += k
    p.write_text(new, encoding="utf-8"); cleaned += 1
print("files:", cleaned, "removed:", removed)
