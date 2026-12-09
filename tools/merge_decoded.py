"""Merge newly joined plaintexts into tmp/marker-decoded.tsv.

Keeps the first value seen for a marker, drops nulls and empty strings, and reports how many markers
are new so the substitution step knows whether anything changed.
"""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
TABLE = ROOT / "tmp" / "marker-decoded.tsv"
JOIN = ROOT / "tmp" / "hook-markers.tsv"


def main() -> None:
    known: dict[str, str] = {}
    if TABLE.exists():
        for line in TABLE.read_text(encoding="utf-8").splitlines():
            if not line.strip():
                continue
            parts = line.split("\t")
            if len(parts) >= 3:
                known[parts[1]] = parts[2]

    new = 0
    if JOIN.exists():
        for line in JOIN.read_text(encoding="utf-8").splitlines():
            parts = line.split("\t")
            if len(parts) < 3:
                continue
            _, marker, text = parts[0], parts[1], parts[2]
            if not text or text == "null" or len(text) < 2:
                continue
            if marker not in known:
                known[marker] = text
                new += 1

    TABLE.parent.mkdir(parents=True, exist_ok=True)
    with TABLE.open("w", encoding="utf-8") as fh:
        for marker, text in sorted(known.items()):
            fh.write(f"unknown\t{marker}\t{text}\n")
    print(f"decoded markers total: {len(known)}  new this pass: {new}")


if __name__ == "__main__":
    main()
