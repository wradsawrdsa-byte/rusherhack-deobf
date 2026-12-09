"""Final verification of the substitution: what landed, what was refused, what remains."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"


def main() -> None:
    rows = []
    for line in (ROOT / "tmp" / "marker-decoded.tsv").read_text(encoding="utf-8").splitlines():
        if not line.strip():
            continue
        parts = line.split("\t")
        if len(parts) >= 3 and parts[2] and parts[2] != "null":
            rows.append((parts[1], parts[2]))

    texts = {p.read_text(encoding="utf-8", errors="replace"): p for p in []}
    corpus = "\n".join(p.read_text(encoding="utf-8", errors="replace") for p in SRC.rglob("*.java"))

    applied = [m for m, plain in rows if f'"{plain}' in corpus and m not in corpus]
    refused = [m for m, plain in rows if m in corpus]
    wrapped = re.findall(r'[A-Za-z_$][\w$.]*\(\s*"([^"]{3,})"\s*\)', corpus)
    suspicious = [w for w in wrapped if any(w == plain for _, plain in rows)]

    print(f"decoded values: {len(rows)}")
    print(f"applied (bare literal, marker gone): {len(applied)}")
    print(f"refused (marker kept): {len(refused)}")
    print(f"accessor still wrapping a decoded value: {len(suspicious)}")
    print(f"markers remaining in tree: {len(re.findall(r'<enc:', corpus))}")

    for path in SRC.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "shaders/%s%s" in text:
            line = next(l for l in text.splitlines() if "shaders/%s%s" in l)
            print(f"  shader path in {path.name}: {line.strip()[:96]}")


if __name__ == "__main__":
    main()
