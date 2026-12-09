"""Keep only the strings the live pass decoded unmistakably.

live_exact2.tsv scores candidates loosely, so some noise survives. This applies a strict gate --
printable, mostly letters, and shaped like a message, a translation key or a CAPS token -- and
writes the survivors as a permanent reference table.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PRINTABLE = re.compile(r"^[\x20-\x7e]+$")
MESSAGE = re.compile(r"^[A-Za-z][A-Za-z0-9'(),.:;%/\-]*(?: [A-Za-z0-9'(),.:;%/\-]+)+$")
KEY = re.compile(r"^[a-z][a-z0-9]*(?:[._][a-z0-9]+)*[._]$")
CAPS = re.compile(r"^[A-Z][A-Z0-9_]{2,}$")


def keep(text: str) -> bool:
    if not text or not PRINTABLE.match(text) or len(text) < 3 or len(text) > 200:
        return False
    letters = sum(c.isalpha() for c in text)
    if letters < 0.55 * len(text):
        return False
    # a wrong key yields mixed case with no word runs; a real string has one
    if not re.search(r"[A-Za-z]{2,}", text):
        return False
    # a bare lowercase token (czdkyqwl) is indistinguishable from a decrypted random id, so a
    # key must carry a separator; messages and CAPS tokens stand on their own shape
    keylike = KEY.match(text) or re.match(r"^[a-z][a-z0-9]*(?:[._][a-z0-9]+)+$", text)
    return bool(MESSAGE.match(text) or keylike or (CAPS.match(text) and len(text) >= 3))


def main() -> None:
    src = ROOT / "tmp" / "live_exact2.tsv"
    rows = []
    seen = set()
    for line in src.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("H\t"):
            continue
        c = line.split("\t")
        if len(c) < 8:
            continue
        text = "\t".join(c[7:])
        if not keep(text):
            continue
        key = (c[1], text)
        if key in seen:
            continue
        seen.add(key)
        rows.append((c[1], c[2], text))

    rows.sort(key=lambda r: (r[0], int(r[1])))
    out = ROOT / "tmp" / "live_verified.tsv"
    out.write_text("class\tn\tplaintext\n" + "\n".join("\t".join(r) for r in rows) + "\n",
                   encoding="utf-8")

    print(f"input rows      : {sum(1 for l in src.read_text(encoding='utf-8', errors='replace').splitlines() if l.startswith('H'))}")
    print(f"verified rows   : {len(rows)}")
    print(f"distinct strings: {len({r[2] for r in rows})}")
    print(f"classes         : {len({r[0] for r in rows})}")
    print()
    for cls, n, text in rows[:40]:
        print(f"  {cls.split('.')[-1][:34]:34s} {n:>6s}  {text[:64]}")


if __name__ == "__main__":
    main()
