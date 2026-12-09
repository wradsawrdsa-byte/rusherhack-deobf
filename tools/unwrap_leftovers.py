"""Unwrap the accessor calls that still hold a decoded plaintext.

A site is only rewritten when the callee looks like the client's own decryptor (`fieldNNN`, or
`X.fieldNNN`), so ordinary method calls with the same string are left untouched.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"

CALL = re.compile(r'((?:[A-Za-z_$][\w$]*\.)*field\d+)\s*\(\s*"((?:[^"\\]|\\.)*)"\s*\)')


def main() -> None:
    plain: set[str] = set()
    for line in (ROOT / "tmp" / "marker-decoded.tsv").read_text(encoding="utf-8").splitlines():
        parts = line.split("\t")
        if len(parts) >= 3 and parts[2] and parts[2] != "null":
            plain.add(parts[2])

    changed = 0
    files = 0
    for path in sorted(SRC.rglob("*.java")):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "field" not in text:
            continue
        out = []
        touched = False
        for line in text.splitlines(keepends=True):
            for m in reversed(list(CALL.finditer(line))):
                if m.group(2) not in plain:
                    continue
                line = line[:m.start()] + f'"{m.group(2)}"' + line[m.end():]
                changed += 1
                touched = True
            out.append(line)
        if touched:
            files += 1
            path.write_text("".join(out), encoding="utf-8")

    remaining = sum(len(re.findall(r"<enc:", p.read_text(encoding="utf-8", errors="replace")))
                    for p in SRC.rglob("*.java"))
    still = 0
    for path in SRC.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        for m in CALL.finditer(text):
            if m.group(2) in plain:
                still += 1
    print(f"unwrapped: {changed} in {files} files")
    print(f"still wrapped: {still}")
    print(f"markers remaining: {remaining}")


if __name__ == "__main__":
    main()
