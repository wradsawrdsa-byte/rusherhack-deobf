"""Match the renamed jar's classes to the original jar's by shared method bodies.

Each method contributes an opcode-sequence hash. A class is described by the *set* of those hashes,
which renaming cannot disturb. Exact set equality is tried first; failing that, the best Jaccard
overlap is accepted when it is high and unambiguous.
"""
from __future__ import annotations

from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def load(path: Path) -> dict[str, set[str]]:
    out: dict[str, set[str]] = defaultdict(set)
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 2 and c[0]:
            out[c[0]].add(c[1])
    return out


def jaccard(a: set[str], b: set[str]) -> float:
    if not a or not b:
        return 0.0
    inter = len(a & b)
    return inter / (len(a) + len(b) - inter)


def main() -> None:
    dist = load(ROOT / "tmp" / "body-dist.tsv")
    orig = load(ROOT / "tmp" / "body-orig.tsv")
    print(f"dist classes {len(dist)}  original classes {len(orig)}")

    by_set: dict[frozenset, list[str]] = defaultdict(list)
    for cls, hashes in orig.items():
        by_set[frozenset(hashes)].append(cls)

    exact = {}
    for cls, hashes in dist.items():
        cands = by_set.get(frozenset(hashes), [])
        if len(cands) == 1:
            exact[cls] = cands[0]
    print(f"exact body-set matches: {len(exact)}")

    # overlap pass for the rest
    orig_items = list(orig.items())
    fuzzy = {}
    for cls, hashes in dist.items():
        if cls in exact:
            continue
        best, best_score, second = None, 0.0, 0.0
        for ocls, ohashes in orig_items:
            s = jaccard(hashes, ohashes)
            if s > best_score:
                best, best_score, second = ocls, s, best_score
            elif s > second:
                second = s
        if best is not None and best_score >= 0.8 and best_score - second >= 0.15:
            fuzzy[cls] = (best, best_score)

    print(f"fuzzy matches (>=0.80, unambiguous): {len(fuzzy)}")
    total = len(exact) + len(fuzzy)
    print(f"total matched: {total} of {len(dist)}")

    out = ROOT / "tmp" / "body-match.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("distClass\torigClass\tkind\tscore\n")
        for cls, o in exact.items():
            fh.write(f"{cls}\t{o}\texact\t1.000\n")
        for cls, (o, s) in fuzzy.items():
            fh.write(f"{cls}\t{o}\tfuzzy\t{s:.3f}\n")
    print(f"\nwritten: {out.relative_to(ROOT)}")

    print("\nsample fuzzy:")
    for cls, (o, s) in list(fuzzy.items())[:8]:
        print(f"  {cls.split('.')[-1][:22]:22s} -> {o.split('.')[-1][:22]:22s} {s:.2f}")


if __name__ == "__main__":
    main()
