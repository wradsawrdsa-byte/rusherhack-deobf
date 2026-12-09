import re, sys
from pathlib import Path
LOG = Path(sys.argv[1])
DRY = "--apply" not in sys.argv
lines = LOG.read_text(encoding="utf-8", errors="replace").splitlines()
sites = []
i = 0
pat = re.compile(r"^(\S+\.java):(\d+): Fehler: Inkompatible Typen: int kann nicht in boolean")
while i < len(lines):
    m = pat.match(lines[i])
    if m and i + 2 < len(lines):
        col = lines[i+2].find("^")
        sites.append((m.group(1), int(m.group(2)), col))
        i += 3
        continue
    i += 1
print("sites:", len(sites))
by_file = {}
for f, n, col in sites:
    by_file.setdefault(f, []).append((n, col))
applied = 0; skipped = 0
for f, entries in by_file.items():
    p = Path(f)
    flines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    for n, col in sorted(entries, reverse=True):
        if n - 1 >= len(flines):
            skipped += 1; continue
        line = flines[n-1]
        start = col
        if start >= len(line) or start < 0:
            start = line.find("=") + 1
            if start <= 0:
                skipped += 1; continue
        depth = 0; j = start
        while j < len(line):
            ch = line[j]
            if ch == "(": depth += 1
            elif ch == ")":
                if depth == 0: break
                depth -= 1
            elif depth == 0 and ch in ";,": break
            j += 1
        expr = line[start:j].strip()
        if not expr or expr in ("true", "false") or expr.startswith("(") and False:
            skipped += 1; continue
        if applied < 6:
            print("  before:", line.strip()[:100])
            print("  expr  :", expr[:60])
        new = line[:start] + f"({expr}) != 0" + line[j:]
        flines[n-1] = new
        if applied < 6:
            print("  after :", new.strip()[:100])
        applied += 1
    if not DRY:
        p.write_text("".join(flines), encoding="utf-8")
print("applied:", applied, "skipped:", skipped, "dry:", DRY)
