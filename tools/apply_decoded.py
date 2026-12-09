"""Replace <enc:ID> markers with the plaintexts the hook recovered.

Two rules learned from the first attempt:

1. In the tree a marker is an *argument* to an accessor call, e.g. `field201("<enc:ID>")`. Inserting
   the plaintext inside the call would decrypt it twice, so the whole call is replaced by the
   literal.
2. If the plaintext already appears as a literal on the same line, the call returns a value the
   decompiler had already resolved and the ordinal pairing drifted; that site is left alone and
   reported rather than guessed at.

Each changed file is copied to tmp/src-backup/ first.
"""
from __future__ import annotations

import re
import shutil
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
BACKUP = ROOT / "tmp" / "src-backup"


def java_escape(s: str) -> str:
    out = []
    for ch in s:
        if ch == "\\":
            out.append("\\\\")
        elif ch == '"':
            out.append('\\"')
        elif ch == "\n":
            out.append("\\n")
        elif ch == "\r":
            out.append("\\r")
        elif ch == "\t":
            out.append("\\t")
        elif 0x20 <= ord(ch) < 0x7F:
            out.append(ch)
        else:
            out.append(f"\\u{ord(ch):04x}")
    return "".join(out)


def main() -> None:
    mapping: dict[str, str] = {}
    for line in (ROOT / "tmp" / "marker-decoded.tsv").read_text(encoding="utf-8").splitlines():
        if not line.strip():
            continue
        parts = line.split("\t")
        if len(parts) >= 3 and parts[2] and parts[2] != "null":
            mapping[parts[1]] = parts[2]
    print(f"decoded markers available: {len(mapping)}")

    applied = 0
    skipped_dupe = 0
    skipped_none = 0
    touched = 0
    rejected: list[tuple[str, str, str]] = []

    for path in sorted(SRC.rglob("*.java")):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        original = text
        for marker, plain in mapping.items():
            if marker not in text:
                continue
            literal = '"' + java_escape(plain) + '"'
            # a call whose only argument is the marker: field201("<enc:ID>")
            pattern = re.compile(r'[A-Za-z_$][\w$.]*\(\s*' + re.escape('"' + marker + '"') + r'\s*\)')
            for m in list(pattern.finditer(text)):
                line_start = text.rfind("\n", 0, m.start()) + 1
                line_end = text.find("\n", m.end())
                line = text[line_start:line_end if line_end != -1 else len(text)]
                if len(plain) > 2 and literal in line and literal not in m.group(0):
                    skipped_dupe += 1
                    rejected.append((path.name, marker, plain))
                    continue
                text = text[:m.start()] + literal + text[m.end():]
                applied += 1
            # a bare marker with no wrapping call
            for m in list(re.finditer(re.escape('"' + marker + '"'), text)):
                text = text[:m.start()] + literal + text[m.end():]
                applied += 1
            if marker in text:
                skipped_none += text.count(marker)
        if text != original:
            touched += 1
            rel = path.relative_to(SRC)
            dest = BACKUP / rel
            dest.parent.mkdir(parents=True, exist_ok=True)
            shutil.copy2(path, dest)
            path.write_text(text, encoding="utf-8")

    remaining = sum(len(re.findall(r"<enc:", p.read_text(encoding="utf-8", errors="replace")))
                    for p in SRC.rglob("*.java"))
    print(f"applied: {applied}")
    print(f"skipped (plaintext already on the line): {skipped_dupe}")
    print(f"files changed: {touched}")
    print(f"markers left: {remaining}")
    if rejected:
        print("rejected sites (likely mis-paired):")
        for name, marker, plain in rejected[:10]:
            print(f"  {name:30s} {marker:16s} {plain!r}")


if __name__ == "__main__":
    main()
