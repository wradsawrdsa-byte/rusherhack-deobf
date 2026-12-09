import re
from pathlib import Path
log = Path("tmp/javac-16.log").read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: ", ln)
    if m and ("erwartet" in ln or "Keine Anweisung" in ln):
        sites.setdefault(m.group(1), set()).add(int(m.group(2)))
fixed = 0
for f, nums in sites.items():
    p = Path(f); lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    for n in sorted(nums, reverse=True):
        if n - 1 >= len(lines): continue
        st = lines[n-1].rstrip("\r\n")
        if "!= 0;" not in st: continue
        st = st.replace("(()", "()")
        opens, closes = st.count("("), st.count(")")
        while opens > closes:
            st = st.replace(" != 0;", ") != 0;", 1); closes += 1
        while closes > opens and st.rstrip().endswith(") != 0;"):
            st = st.replace(")) != 0;", ") != 0;", 1); closes -= 1
            break
        lines[n-1] = st + "\n"; fixed += 1
    p.write_text("".join(lines), encoding="utf-8")
print("balanced lines:", fixed)
