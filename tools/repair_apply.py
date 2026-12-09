"""Finish the substitution: drop the accessor wrapper, and undo sites where the value was wrong.

The first pass inserted plaintexts inside `field201("<enc:ID>")`, which would decrypt them twice.
This pass rewrites `callee("plaintext")` to `"plaintext"` for values the hook recovered, and where
the plaintext merely repeats a literal already on the line (the decompiler had resolved the name and
the ordinal pairing drifted), it restores the original marker instead of guessing.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
TABLE = ROOT / "tmp" / "marker-decoded.tsv"

CALL = re.compile(r'([A-Za-z_$][\w$.]*)\s*\(\s*"((?:[^"\\]|\\.)*)"\s*\)')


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
    rows = []
    for line in TABLE.read_text(encoding="utf-8").splitlines():
        if not line.strip():
            continue
        parts = line.split("\t")
        if len(parts) >= 3:
            rows.append((parts[0], parts[1], parts[2]))

    by_plain: dict[str, list[tuple[str, str]]] = {}
    for cls, marker, text in rows:
        if text and text != "null":
            by_plain.setdefault(text, []).append((cls, marker))

    unwrapped = 0
    restored = 0
    files = 0
    for path in sorted(SRC.rglob("*.java")):
        text = path.read_text(encoding="utf-8", errors="replace")
        if ".field" not in text and "(" not in text:
            continue
        stem = path.stem
        out_lines = []
        changed = False
        for line in text.splitlines(keepends=True):
            matches = list(CALL.finditer(line))
            for m in reversed(matches):
                arg = m.group(2)
                if arg not in by_plain:
                    continue
                outside = line[:m.start()] + line[m.end():]
                dup = f'"{arg}"' in outside
                if dup:
                    cands = [mk for cls, mk in by_plain[arg]
                             if cls.split(".")[-1] == stem] or [mk for _, mk in by_plain[arg]]
                    replacement = f'{m.group(1)}("<enc:{cands[0]}>")'
                    restored += 1
                else:
                    replacement = f'"{java_escape(arg)}"'
                    unwrapped += 1
                line = line[:m.start()] + replacement + line[m.end():]
                changed = True
            out_lines.append(line)
        if changed:
            files += 1
            path.write_text("".join(out_lines), encoding="utf-8")

    remaining = sum(len(re.findall(r"<enc:", p.read_text(encoding="utf-8", errors="replace")))
                    for p in SRC.rglob("*.java"))
    print(f"accessor wrappers removed: {unwrapped}")
    print(f"sites restored to markers: {restored}")
    print(f"files changed: {files}")
    print(f"markers left: {remaining}")
    print(f"plaintext literals now standing alone: {sum(1 for _ in by_plain)}")


if __name__ == "__main__":
    main()
