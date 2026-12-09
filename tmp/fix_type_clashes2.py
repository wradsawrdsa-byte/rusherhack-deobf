import re
from pathlib import Path
log = Path("tmp/javac-29.log").read_text(encoding="utf-8", errors="replace").splitlines()
files = set()
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: .*(?:bereits definiert|bereits ein Typ)", ln)
    if m: files.add(m.group(1))
print("files:", [f.split(chr(92))[-1] for f in sorted(files)])
DECL = re.compile(r"(?m)^[ \t]*(?:@\w+(?:\([^)]*\))?\s*)*(?:public |final |abstract |sealed |non-sealed )*(class|interface|enum|record)\s+(\w+)")
for f in sorted(files):
    p = Path(f); text = p.read_text(encoding="utf-8", errors="replace")
    pkg = p.parent
    pkg_types = set()
    for sib in pkg.glob("*.java"):
        if sib == p: continue
        for m in DECL.finditer(sib.read_text(encoding="utf-8", errors="replace")):
            pkg_types.add(m.group(2))
    local = {m.group(2) for m in DECL.finditer(text)}
    changed = []
    for m in list(re.finditer(r"(?m)^[ \t]*import\s+([\w.]+)\s*;\n", text)):
        simple = m.group(1).rsplit(".", 1)[-1]
        if simple in local or simple in pkg_types:
            text = text.replace(m.group(0), "", 1); changed.append(simple)
    if changed:
        p.write_text(text, encoding="utf-8")
        print("  ", p.name, "dropped imports:", changed)
print("done")
