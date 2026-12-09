"""Last pass: apply decoded markers that are still present where the plaintext is not already there.

Sites where the plaintext already appears on the line stay as markers, because that is the signature
of a mis-paired ordinal (the decompiler had already resolved that string).
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"


def java_escape(s: str) -> str:
    return (s.replace("\\", "\\\\").replace('"', '\\"')
            .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t"))


def main() -> None:
    rows = []
    for line in (ROOT / "tmp" / "marker-decoded.tsv").read_text(encoding="utf-8").splitlines():
        parts = line.split("\t")
        if len(parts) >= 3 and parts[2] and parts[2] != "null":
            rows.append((parts[1], parts[2]))

    applied = 0
    kept = 0
    files = 0
    for path in sorted(SRC.rglob("*.java")):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        original = text
        for marker, plain in rows:
            tag = '"' + marker + '"'
            if tag not in text:
                continue
            literal = '"' + java_escape(plain) + '"'
            wrapped = re.compile(r'[A-Za-z_$][\w$.]*\(\s*' + re.escape(tag) + r'\s*\)')
            for m in list(wrapped.finditer(text)):
                line_start = text.rfind("\n", 0, m.start()) + 1
                line_end = text.find("\n", m.end())
                line = text[line_start:line_end if line_end != -1 else len(text)]
                if len(plain) > 2 and literal in line:
                    kept += 1
                    continue
                text = text[:m.start()] + literal + text[m.end():]
                applied += 1
            for m in list(re.finditer(re.escape(tag), text)):
                text = text[:m.start()] + literal + text[m.end():]
                applied += 1
        if text != original:
            files += 1
            path.write_text(text, encoding="utf-8")

    remaining = sum(len(re.findall(r"<enc:", p.read_text(encoding="utf-8", errors="replace")))
                    for p in SRC.rglob("*.java"))
    print(f"applied now: {applied} in {files} files")
    print(f"kept as markers (plaintext already on the line): {kept}")
    print(f"markers remaining: {remaining}")


if __name__ == "__main__":
    main()
