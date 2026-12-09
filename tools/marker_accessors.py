"""Extract marker -> (accessor class, accessor method) from the Vineflower tree.

VF keeps the pool call's receiver and method name, e.g.

    String var18 = C_1DE792.\u01e4("<enc:5091456c>");

so every marker names the class and method that resolves it at runtime.
"""
from __future__ import annotations

import re
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
VF = ROOT / "tmp" / "vf" / "all"
CALL = re.compile(r"([\w$]+)\s*\.\s*([^\s.(]+)\s*\(\s*\"(<enc:[0-9a-fA-F]+>)\"\s*\)")


def class_map() -> dict[str, str]:
    out: dict[str, str] = {}
    for name in ("_classmap.tsv", "renames.tsv"):
        f = ROOT / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            p = line.split("\t")
            if len(p) >= 2:
                out.setdefault(p[0], p[1])
    return out


def main() -> None:
    maps = class_map()
    rows: list[tuple[str, str, str, str]] = []
    accessors: Counter = Counter()
    unresolved = 0

    for path in sorted(VF.rglob("*.java")):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        for m in CALL.finditer(text):
            cls, method, marker = m.group(1), m.group(2), m.group(3)
            fqn = maps.get(cls, cls)
            if fqn == cls:
                unresolved += 1
            accessors[f"{fqn}.{method}"] += 1
            rows.append((fqn, method, marker, str(path.relative_to(VF))))

    print(f"marker calls with a named accessor: {len(rows)}")
    print(f"distinct accessors: {len(accessors)}")
    print(f"calls whose class is not in the rename map: {unresolved}")
    print("\ntop accessors:")
    for acc, n in accessors.most_common(10):
        print(f"  {n:4d}  {acc}")

    out = ROOT / "tmp" / "marker-accessors.tsv"
    out.write_text(
        "class\tmethod\tmarker\tfile\n" + "\n".join("\t".join(r) for r in rows) + "\n",
        encoding="utf-8",
    )
    print(f"\nwritten: {out.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
