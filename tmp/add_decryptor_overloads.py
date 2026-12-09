import re, sys
from pathlib import Path
REMOVE = "--remove" in sys.argv
MARK = "// zkm-decryptor-overload"
added = 0; files = 0
for p in sorted(Path("src").rglob("*.java")):
    text = p.read_text(encoding="utf-8", errors="replace")
    if REMOVE:
        if MARK in text:
            keep = [l for l in text.splitlines(keepends=True) if MARK not in l and "static <T> T" not in l or not l.strip().startswith("static <T> T")]
            out = [l for l in text.splitlines(keepends=True) if MARK not in l]
            out = [l for l in out if not re.match(r"^\s*(public |protected |private )?static <T> T \w+\(Object\.\.\. args\) \{", l)]
            p.write_text("".join(out), encoding="utf-8"); files += 1
        continue
    names = set()
    for m in re.finditer(r"static\s+[\w$.<>\[\], ?]+\s+(\w+)\s*\([^)]*MethodHandles\.Lookup", text):
        names.add(m.group(1))
    if not names:
        continue
    lines = text.splitlines(keepends=True)
    end = max(i for i, l in enumerate(lines) if l.strip() == "}")
    block = [f"    {MARK}\n"]
    for n in sorted(names):
        if re.search(r"\b" + re.escape(n) + r"\s*\(\s*Object\.\.\.", text):
            continue
        block.append(f"    static <T> T {n}(Object... args) {{ return null; }}\n")
    if len(block) == 1:
        continue
    lines[end:end] = block
    p.write_text("".join(lines), encoding="utf-8")
    added += len(block) - 1; files += 1
print(("removed in" if REMOVE else "overloads added:"), files if REMOVE else added, "files:", files)
