import re, sys
from pathlib import Path
log = Path(sys.argv[1]).read_text(encoding="utf-8", errors="replace").splitlines()
sites = {}
for ln in log:
    m = re.match(r"^(\S+\.java):(\d+): Fehler: Symbol nicht gefunden", ln)
    if m:
        sites.setdefault(m.group(1), set()).add(int(m.group(2)))
removed = 0; touched = 0
for f, nums in sites.items():
    p = Path(f)
    lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    for n in sorted(nums, reverse=True):
        body = lines[n-1]
        st = body.strip()
        if not st.startswith("@"):
            continue
        depth = body.count("(") - body.count(")")
        start = body.index("@")
        end = n
        while depth > 0 and end < len(lines):
            depth += lines[end].count("(") - lines[end].count(")")
            end += 1
        if depth > 0:
            continue
        if end == n:
            head, tail = body[:start], body[start:]
            close = tail.rfind(")")
            rest = tail[close+1:] if close != -1 else ""
            lines[n-1] = (head + rest.lstrip()).rstrip() + "\n"
        else:
            head = body[:start]
            last = lines[end-1]
            close = last.rfind(")")
            rest = last[close+1:] if close != -1 else ""
            lines[n-1] = (head + rest.lstrip()).rstrip() + "\n"
            for k in range(n, end-1):
                lines[k] = ""
        removed += 1
    p.write_text("".join(lines), encoding="utf-8"); touched += 1
print("annotations removed:", removed, "files:", touched)
