import re, sys
from pathlib import Path
REMOVE = "--remove" in sys.argv
MARK = "// zkm-missing-method"
log = Path("tmp/javac-24.log").read_text(encoding="utf-8", errors="replace").splitlines()
want = {}
for i, ln in enumerate(log):
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Symbol nicht gefunden", ln)
    if not m:
        continue
    detail = log[i+1] if i + 1 < len(log) else ""
    d = re.search(r"Symbol:\s*(?:Methode|method)\s+(\w+)\s*\(", detail)
    if not d:
        continue
    want.setdefault(m.group(1), set()).add(d.group(1))
print("files with unresolved methods:", len(want), "names:", sum(len(v) for v in want.values()))
if REMOVE:
    n = 0
    for p in Path("src").rglob("*.java"):
        t = p.read_text(encoding="utf-8", errors="replace")
        if MARK in t:
            out = [l for l in t.splitlines(keepends=True) if MARK not in l
                   and not re.match(r"^\s*static <T> T \w+\(Object\.\.\. args\) \{ return null; \}", l)]
            p.write_text("".join(out), encoding="utf-8"); n += 1
    print("cleaned files:", n); raise SystemExit
added = 0; files = 0
for f, names in want.items():
    p = Path(f)
    text = p.read_text(encoding="utf-8", errors="replace")
    lines = text.splitlines(keepends=True)
    end = max(i for i, l in enumerate(lines) if l.strip() == "}")
    block = []
    for n in sorted(names):
        if not re.match(r"^[A-Za-z_$][\w$]*$", n):
            continue
        if re.search(r"\b" + re.escape(n) + r"\s*\(\s*Object\.\.\.", text):
            continue
        block.append(f"    static <T> T {n}(Object... args) {{ return null; }}\n")
    if not block:
        continue
    lines[end:end] = [f"    {MARK}\n"] + block
    p.write_text("".join(lines), encoding="utf-8")
    added += len(block); files += 1
print("methods added:", added, "files:", files)
