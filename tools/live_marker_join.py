"""Join <enc:ID> markers to plaintexts observed in the live client.

The live dump records every static string of every loaded rusherhack class. For a class that holds
markers, the plaintexts are whatever that class (or its readable counterpart) actually holds, so a
marker resolves when exactly one dumped value has its length.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"


def dump_values(path: Path) -> dict[str, dict[int, set[str]]]:
    out: dict[str, dict[int, set[str]]] = defaultdict(lambda: defaultdict(set))
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if line.startswith("#") or not line:
            continue
        c = line.split("\t")
        if len(c) < 4:
            continue
        value = c[3]
        if value.startswith("\\u"):
            try:
                value = re.sub(r"\\u([0-9a-fA-F]{4})", lambda m: chr(int(m.group(1), 16)), value)
            except Exception:
                pass
        out[c[0]][len(value)].add(value)
    return out


def main() -> None:
    newest = sorted((ROOT / "tmp").glob("live_dump*.txt"), key=lambda p: p.stat().st_mtime)
    if not newest:
        raise SystemExit("no live dump")
    path = newest[-1]
    values = dump_values(path)
    total = sum(len(v) for d in values.values() for v in d.values())
    print(f"dump: {path.name}  classes={len(values)}  values={total}")

    markers = defaultdict(list)
    for p in SRC.rglob("*.java"):
        text = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        rel = str(p.relative_to(SRC).with_suffix("")).replace("\\", "/").replace("/", ".")
        for m in re.finditer(r"<enc:([0-9a-fA-F]+)>", text):
            markers[rel].append(m.group(0))

    assigned = 0
    ambiguous = 0
    missing = 0
    rows = []
    for cls, marks in markers.items():
        pool = values.get(cls, {})
        for mk in marks:
            cands = pool.get(len(mk), set())
            if len(cands) == 1:
                assigned += 1
                rows.append((cls, mk, next(iter(cands))))
            elif cands:
                ambiguous += 1
            else:
                missing += 1

    print(f"markers={sum(len(v) for v in markers.values())} classes={len(markers)}")
    print(f"  unique={assigned} ambiguous={ambiguous} none={missing}")
    out = ROOT / "tmp" / "live-marker-map.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("class\tmarker\tplaintext\n")
        for r in rows:
            fh.write("\t".join(r) + "\n")
    print(f"written: {out.relative_to(ROOT)}")
    for cls, mk, text in rows[:15]:
        print(f"  {cls.split('.')[-1][:24]:24s} {mk:16s} {text[:44]!r}")


if __name__ == "__main__":
    main()
