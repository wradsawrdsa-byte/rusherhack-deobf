"""Derive class labels from the runtime string tables.

The live dump holds the client's own strings per class. Obfuscated classes usually carry one or two
readable names inside those tables (a module name, a title, a translation key), which is evidence
about what the class is -- as opposed to a guess from the decompiled shape.

Writes tmp/class-labels.tsv and prints coverage. Nothing in src/ is touched.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"

TITLE = re.compile(r"^[A-Z][A-Za-z0-9]*(?: [A-Z][A-Za-z0-9]*){0,3}$")
KEY = re.compile(r"^feature\.[a-z0-9_.]+$")
CAPS = re.compile(r"^[A-Z][A-Z0-9_]{2,}$")
JUNK = re.compile(r"^(?:true|false|null|java|void|int|long|double|float|byte|char|short|boolean)$")


def readable(name: str) -> bool:
    return bool(re.fullmatch(r"[A-Za-z][A-Za-z0-9_$]*", name))


def main() -> None:
    per_class: dict[str, set[str]] = defaultdict(set)
    src = ROOT / "tmp" / "live_plaintexts.tsv"
    for line in src.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
        c = line.split("\t")
        if len(c) < 4:
            continue
        text = "\t".join(c[3:])
        if JUNK.match(text) or "/" in text or "." in text and not KEY.match(text):
            pass
        per_class[c[0]].add(text)

    labels: dict[str, list[str]] = {}
    for cls, values in per_class.items():
        keep = []
        for v in values:
            if len(v) < 3 or len(v) > 60:
                continue
            if TITLE.match(v) or KEY.match(v) or CAPS.match(v):
                keep.append(v)
        if keep:
            # prefer longer, more specific strings, then alphabetical for stability
            labels[cls] = sorted(set(keep), key=lambda s: (-len(s), s))[:8]

    obf = [c for c in per_class if not all(readable(p) for p in c.split("."))]
    obf_with = [c for c in obf if c in labels]
    print(f"classes in runtime table : {len(per_class)}")
    print(f"obfuscated (non-ASCII)   : {len(obf)}")
    print(f"with at least one label  : {len(labels)}")
    print(f"  ...of which obfuscated : {len(obf_with)}")

    tree_files = list(SRC.rglob("*.java"))
    tree_obf = [p for p in tree_files if not all(readable(x) for x in p.stem.split("$"))]
    tree_obf_classes = {str(p.relative_to(SRC).with_suffix("")).replace("\\", "/").replace("/", ".") for p in tree_obf}
    covered = [c for c in labels if c in tree_obf_classes]
    print(f"\ntree files               : {len(tree_files)}")
    print(f"tree obfuscated classes  : {len(tree_obf_classes)}")
    print(f"  labels available       : {len(covered)}")

    out = ROOT / "tmp" / "class-labels.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("class\tlabelCount\tlabels\n")
        for cls in sorted(labels):
            fh.write(f"{cls}\t{len(labels[cls])}\t{' | '.join(labels[cls])}\n")
    print(f"\nwritten: {out.relative_to(ROOT)}")

    print("\nsamples (obfuscated classes):")
    shown = 0
    for cls in sorted(obf_with):
        print(f"  {cls[:56]:56s} {' | '.join(labels[cls][:3])[:70]}")
        shown += 1
        if shown >= 12:
            break


if __name__ == "__main__":
    main()
