"""How many markers in the source tree now have a plaintext, joined through the class map.

Decoded rows are keyed by the jar's class name; the tree is keyed by file path. class-map.tsv (tree
path -> class name) bridges them, and a marker id is unique, so a decoded id can be substituted in
the file whose class it belongs to.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"


def class_map() -> dict[str, str]:
    """class name -> tree path"""
    out: dict[str, str] = {}
    for name in ("class-map.tsv", "names.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            c = line.split("\t")
            if len(c) < 2:
                continue
            for part in c:
                if part.endswith(".java") or "/" in part:
                    path = part
                    break
            else:
                continue
            for part in c:
                if "." in part and not part.endswith(".java") and "/" not in part:
                    out.setdefault(part, path)
                    break
    return out


def main() -> None:
    cmap = class_map()
    print(f"class-map entries: {len(cmap)}")

    decoded: dict[str, str] = {}
    table = ROOT / "tmp" / "marker-decoded.tsv"
    for line in table.read_text(encoding="utf-8").splitlines():
        if not line.strip():
            continue
        cls, marker, text = line.split("\t")[:3]
        decoded[marker] = text

    print(f"decoded markers: {len(decoded)}")

    per_file: dict[str, list[tuple[str, str]]] = {}
    unmatched = 0
    for cls, marker, text in (l.split("\t")[:3] for l in table.read_text(encoding="utf-8").splitlines() if l.strip()):
        path = cmap.get(cls)
        if path is None:
            unmatched += 1
            continue
        per_file.setdefault(path, []).append((marker, text))

    print(f"rows without a tree file: {unmatched}")
    print(f"tree files with decoded markers: {len(per_file)}")

    total_in_files = 0
    resolved_in_files = 0
    for path, rows in per_file.items():
        f = SRC / path
        if not f.exists():
            continue
        text = f.read_text(encoding="utf-8", errors="replace")
        total_in_files += len(re.findall(r"<enc:[0-9a-fA-F]+>", text))
        resolved_in_files += sum(1 for m, _ in rows if m in text)
    print(f"markers in those files: {total_in_files}  present decoded: {resolved_in_files}")

    print("\nexamples:")
    for path, rows in list(per_file.items())[:6]:
        for marker, text in rows[:2]:
            print(f"  {path.split('/')[-1][:28]:28s} {marker:16s} {text[:40]!r}")


if __name__ == "__main__":
    main()
