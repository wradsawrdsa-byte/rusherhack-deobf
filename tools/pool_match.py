"""Match dist classes to original classes by shared literals.

Each literal a class uses votes for the original class that uses it too. The winner is accepted
only when it holds a large share of the dist class's own tokens and beats the runner-up clearly,
which keeps generic literals ("", "true", numbers like 1) from deciding anything.
"""
from __future__ import annotations

from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def load(path: Path) -> dict[str, set[str]]:
    out: dict[str, set[str]] = defaultdict(set)
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 2 and c[0]:
            out[c[0]].add("\t".join(c[1:]))
    return out


def main() -> None:
    dist = load(ROOT / "tmp" / "pool-dist.tsv")
    orig = load(ROOT / "tmp" / "pool-orig.tsv")
    print(f"dist classes {len(dist)}  original classes {len(orig)}")

    index: dict[str, list[str]] = defaultdict(list)
    for cls, toks in orig.items():
        for t in toks:
            index[t].append(cls)
    # a token shared by many classes carries little weight
    common = {t for t, cs in index.items() if len(cs) > 6}

    exact = {}
    matched = {}
    for cls, toks in dist.items():
        useful = [t for t in toks if t not in common]
        if len(useful) < 3:
            continue
        votes = Counter()
        for t in useful:
            for o in index.get(t, ()):
                votes[o] += 1
        if not votes:
            continue
        ranked = votes.most_common(2)
        best, best_votes = ranked[0]
        second = ranked[1][1] if len(ranked) > 1 else 0
        share = best_votes / len(useful)
        if share >= 0.9 and best_votes >= 3:
            exact[cls] = best
        elif share >= 0.5 and best_votes >= 4 and best_votes >= 2 * second:
            matched[cls] = (best, share)

    print(f"literal-set matches (>=0.90): {len(exact)}")
    print(f"literal-vote matches (>=0.50): {len(matched)}")
    print(f"total: {len(exact) + len(matched)} of {len(dist)}")

    out = ROOT / "tmp" / "pool-match.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("distClass\torigClass\tkind\tscore\n")
        for cls, o in exact.items():
            fh.write(f"{cls}\t{o}\texact\t1.000\n")
        for cls, (o, s) in matched.items():
            fh.write(f"{cls}\t{o}\tfuzzy\t{s:.3f}\n")
    print(f"written: {out.relative_to(ROOT)}")

    print("\nsample:")
    for cls, (o, s) in list(matched.items())[:8]:
        print(f"  {cls.split('.')[-1][:20]:20s} -> {o.split('.')[-1][:20]:20s} {s:.2f}")


if __name__ == "__main__":
    main()
