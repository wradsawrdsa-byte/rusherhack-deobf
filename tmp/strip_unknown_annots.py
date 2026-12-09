import re
from pathlib import Path
log = Path("tmp/javac-9.log").read_text(encoding="utf-8", errors="replace").splitlines()
missing, sites = set(), {}
for line in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Package (\S+) ist nicht vorhanden", line)
    if m:
        missing.add(m.group(3))
        sites.setdefault(m.group(1), set()).add(int(m.group(2)))
print("missing packages:", len(missing))
print(sorted(missing)[:8])
files = 0
for f, nums in sites.items():
    p = Path(f)
    text = p.read_text(encoding="utf-8", errors="replace")
    out = []
    for ln in text.splitlines(keepends=True):
        s = ln.strip()
        if s.startswith("import ") and "@" not in s:
            pkg = s[len("import "):].rstrip(";\r\n").strip()
            if any(pkg.replace(".", "/") or True for _ in [0]) and any(pkg == mp or pkg.startswith(mp + ".") for mp in missing):
                continue
        out.append(ln)
    new = "".join(out)
    for mp in missing:
        simple = mp.rsplit(".", 1)[-1]
        new = re.sub(r"@" + re.escape(mp) + r"(\([^)]*\))?", "", new)
        new = re.sub(r"@" + re.escape(simple) + r"(\([^)]*\))?", "", new)
    p.write_text(new, encoding="utf-8")
    files += 1
print("files cleaned:", files)
