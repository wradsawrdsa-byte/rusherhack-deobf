import re
from pathlib import Path
log = Path("tmp/javac-28.log").read_text(encoding="utf-8", errors="replace").splitlines()
files = set()
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: .*(?:bereits definiert|bereits ein Typ)", ln)
    if m:
        files.add(m.group(1))
print("files:", [f.split(chr(92))[-1] for f in files])
DECL = re.compile(r"(?m)^[ \t]*(?:public |final |abstract |sealed |non-sealed )*(class|interface|enum|record)\s+(\w+)")
for f in sorted(files):
    p = Path(f)
    text = p.read_text(encoding="utf-8", errors="replace")
    names = [m.group(2) for m in DECL.finditer(text)]
    dupes = {n for n in names if names.count(n) > 1}
    changed = False
    for n in dupes:
        first = last = None
        for m in DECL.finditer(text):
            if m.group(2) != n: continue
            if first is None: first = m.start()
            last = m.start()
        if first is None or last is None or first == last: continue
        head = text[:last]
        depth = 0; i = last; seen = False
        while i < len(text):
            ch = text[i]
            if ch == "{": depth += 1; seen = True
            elif ch == "}":
                depth -= 1
                if seen and depth == 0: break
            elif ch == '"':
                i += 1
                while i < len(text) and text[i] != '"':
                    i += 2 if text[i] == "\\" else 1
            i += 1
        text = text[:last] + text[i+1:]
        changed = True
        print("  dropped duplicate type", n, "in", p.name)
    local = set(names) if names else set()
    for m in list(re.finditer(r"(?m)^[ \t]*import\s+([\w.]+)\s*;", text)):
        simple = m.group(1).rsplit(".", 1)[-1]
        if simple in local:
            text = text.replace(m.group(0) + "\n", "", 1)
            changed = True
            print("  dropped conflicting import", simple, "in", p.name)
    if changed:
        p.write_text(text, encoding="utf-8")
print("done")
