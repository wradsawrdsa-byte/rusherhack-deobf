"""Prototype a class-level join that does not depend on matching class or method names.

The runtime jar renamed classes (`org.rusherhack.client.impl.ͽ`) while the marker table and the tree
use readable names, so name-based joining stalls at 9 overlapping classes. CLASS-INDEX.md already
pairs runtime classes with tree files, so this script aligns a class's runtime string sequence with
the marker sequence in its file and reports only the pairings whose counts agree exactly.

Nothing is written into src; candidates go to tmp/heuristic-join.tsv with a plausibility score.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
LOG = ROOT / "tmp" / "hook-launch4.log"
INDEX = ROOT / "CLASS-INDEX.md"


def runtime_to_tree() -> dict[str, str]:
    """runtime class -> tree path, from the markdown index"""
    out: dict[str, str] = {}
    if not INDEX.exists():
        return out
    for line in INDEX.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("|"):
            continue
        cells = [c.strip().strip("`") for c in line.strip().strip("|").split("|")]
        java = [c for c in cells if c.endswith(".java")]
        dotted = [c for c in cells if re.fullmatch(r"[\w.$]+", c) and "." in c]
        if java and dotted:
            out[dotted[0]] = java[0]
    return out


def runtime_sequences() -> dict[str, list[str]]:
    """runtime class -> its strings in first-seen order, deduplicated by (method, text)"""
    seq: dict[str, list[str]] = {}
    seen: dict[str, set[tuple[str, str]]] = {}
    with LOG.open("r", encoding="utf-8", errors="replace") as fh:
        for line in fh:
            i = line.find("RHH|")
            if i < 0:
                continue
            parts = line[i + 4:].rstrip("\r\n").split("|")
            if len(parts) < 4:
                continue
            cls, method, text = parts[0], parts[1], "|".join(parts[3:])
            if not text or text == "null" or len(text) < 2:
                continue
            key = (method, text)
            bucket = seen.setdefault(cls, set())
            if key in bucket:
                continue
            bucket.add(key)
            seq.setdefault(cls, []).append(text)
    return seq


def main() -> None:
    mapping = runtime_to_tree()
    print(f"index pairings: {len(mapping)}")
    seqs = runtime_sequences()
    print(f"runtime classes with strings: {len(seqs)}")

    rows = []
    for cls, texts in seqs.items():
        path = mapping.get(cls)
        if not path:
            continue
        f = SRC / path
        if not f.exists():
            continue
        body = f.read_text(encoding="utf-8", errors="replace")
        markers = re.findall(r"<enc:[0-9a-fA-F]+>", body)
        if not markers or len(markers) != len(texts):
            continue
        dupes = sum(1 for t in texts if f'"{t}"' in body)
        rows.append((path, len(markers), dupes, list(zip(markers, texts))))

    rows.sort(key=lambda r: (-r[1], r[2]))
    print(f"classes with exact count match: {len(rows)}  markers covered: {sum(r[1] for r in rows)}")
    for path, n, dupes, _ in rows[:10]:
        print(f"  {path.split('/')[-1][:32]:32s} markers={n:3d} already-literal={dupes}")

    out = ROOT / "tmp" / "heuristic-join.tsv"
    with out.open("w", encoding="utf-8") as fh:
        for path, _, _, pairs in rows:
            for marker, text in pairs:
                fh.write(f"{path}\t{marker}\t{text}\n")
    print(f"written: {out}")


if __name__ == "__main__":
    main()
