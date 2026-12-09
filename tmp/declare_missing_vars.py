import re, shutil
from pathlib import Path
log = Path("tmp/javac-33.log").read_text(encoding="utf-8", errors="replace").splitlines()
NAMES = re.compile(r"^(object\d+|reference)$")
sites = {}
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Symbol nicht gefunden", ln)
    if not m: continue
    nm = None
    for k in range(i + 1, min(i + 6, len(log))):
        s = re.search(r"Symbol:\s*Variable\s+(\w+)", log[k])
        if s: nm = s.group(1); break
    if nm and NAMES.match(nm):
        sites.setdefault(m.group(1), {}).setdefault(nm, int(m.group(2)))
print("files:", len(sites), "names:", sum(len(v) for v in sites.values()))
back = Path("tmp/src-predecl-backup")
DECL_OF = lambda n: re.compile(r"(?:^|[;{}(])\s*(?:final\s+)?[A-Za-z_][\w<>\[\].]*\s+" + re.escape(n) + r"\s*[=;),]")
def strip_lits(s):
    s = re.sub(r'"[^"]*"', '""', s)
    return re.sub(r"//.*$", "", s)
def braces(s):
    s = strip_lits(s); return s.count("{") - s.count("}")
METHOD_START = re.compile(r"^\s{4,}(?:(?:public|protected|private|static|final|synchronized|abstract|native)\s+)+[\w<>\[\]., ?]+\s+\w+\s*\([^;]*$|^\s{4,}(?:(?:public|protected|private|static|final|synchronized|abstract|native)\s+)+[\w<>\[\]., ?]+\s+\w+\s*\([^;]*\{\s*$")
changed = 0; inserted = 0
for f, names in sites.items():
    p = Path(f); lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    base = sum(braces(l) for l in lines)
    edits = []
    for name, errline in names.items():
        start = None
        for k in range(min(errline - 1, len(lines) - 1), max(-1, errline - 60), -1):
            if METHOD_START.match(lines[k]):
                start = k; break
        if start is None: continue
        depth = 0; end = start; seen = False
        while end < len(lines):
            depth += braces(lines[end])
            if "{" in strip_lits(lines[end]): seen = True
            if seen and depth <= 0: break
            end += 1
        body = "".join(lines[start:end + 1])
        if DECL_OF(name).search(body): continue
        # find the line with the opening brace of the method
        ob = start
        while ob <= end and "{" not in strip_lits(lines[ob]): ob += 1
        if ob > end: continue
        indent = re.match(r"\s*", lines[ob + 1] if ob + 1 < len(lines) else lines[ob]).group(0)
        edits.append((ob, f"{indent}Object {name} = null;\n"))
    if not edits:
        continue
    for pos, text in sorted(edits, reverse=True):
        lines.insert(pos + 1, text); inserted += 1
    if sum(braces(l) for l in lines) != base:
        continue
    shutil.copy2(p, back / p.name)
    p.write_text("".join(lines), encoding="utf-8"); changed += 1
print("inserted decls:", inserted, "files:", changed)
