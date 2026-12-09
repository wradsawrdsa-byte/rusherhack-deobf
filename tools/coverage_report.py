"""How much of the marker set is decoded, by class and overall."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"


def main() -> None:
    totals: dict[str, int] = {}
    for p in SRC.rglob("*.java"):
        text = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        rel = str(p.relative_to(SRC).with_suffix("")).replace("\\", "/").replace("/", ".")
        totals[rel] = len(re.findall(r"<enc:[0-9a-fA-F]+>", text))

    done: dict[str, int] = {}
    table = ROOT / "tmp" / "marker-decoded.tsv"
    if table.exists():
        for line in table.read_text(encoding="utf-8").splitlines():
            if not line.strip():
                continue
            cls = line.split("\t")[0]
            done[cls] = done.get(cls, 0) + 1

    total_markers = sum(totals.values())
    print(f"markers in tree : {total_markers} across {len(totals)} classes")
    print(f"decoded         : {sum(done.values())} across {len(done)} classes")

    known = {d: n for d, n in done.items() if d in totals}
    unknown = len(done) - len(known)
    full = [(d, totals[d]) for d, n in known.items() if n >= totals[d]]
    print(f"classes fully decoded: {len(full)} ({sum(n for _, n in full)} markers)")
    print(f"classes partially    : {len(known) - len(full)}")
    print(f"decoded names not a source file: {unknown}")
    print("\nlargest fully decoded:")
    for d, n in sorted(full, key=lambda x: -x[1])[:10]:
        print(f"  {d.split('.')[-1][:28]:28s} {n:3d}")

    left = sorted(((d, n - done.get(d, 0)) for d, n in totals.items() if done.get(d, 0) < n),
                  key=lambda x: -x[1])[:8]
    print("\nlargest still undecoded:")
    for d, n in left:
        print(f"  {d.split('.')[-1][:28]:28s} {n:3d}")


if __name__ == "__main__":
    main()
