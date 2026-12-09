import re
from pathlib import Path
DECL = re.compile(
    r"(?m)^[ \t]*(?:public |protected |private )?static <T> T (?P<n>\w+)\(Object\.\.\. args\) \{(?P<one> return null; \})?\n"
    r"(?:(?P<ml>[ \t]*return null;\n[ \t]*\}\n))?"
)
files = 0; removed = 0
for p in sorted(Path("src").rglob("*.java")):
    t = p.read_text(encoding="utf-8", errors="replace")
    seen = set(); spans = []
    for m in DECL.finditer(t):
        n = m.group("n")
        if n in seen:
            spans.append((m.start(), m.end()))
        else:
            seen.add(n)
    if spans:
        for s, e in reversed(spans):
            t = t[:s] + t[e:]
        p.write_text(t, encoding="utf-8"); files += 1; removed += len(spans)
print("duplicate overloads removed:", removed, "files:", files)
