"""Per-class plaintext pools from the hook log, compared against each class's marker count.

Call order cannot identify a marker once a loop repeats a call (one accessor fired 1.5M times), but
the set of strings a class decrypts is still real evidence. Where a class's distinct plaintexts
number exactly its markers, the pool is a complete set for that class.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def pools() -> dict[str, list[tuple[str, set[str]]]]:
    out: dict[str, dict[str, set[str]]] = defaultdict(lambda: defaultdict(set))
    logs = sorted((ROOT / "tmp").glob("hook-launch*.log"), key=lambda p: p.stat().st_mtime)
    if not logs:
        raise SystemExit("no hook log")
    print(f"reading: {logs[-1].name}")
    with logs[-1].open("r", encoding="utf-8", errors="replace") as fh:
        for line in fh:
            at = line.find("RHH|")
            if at < 0:
                continue
            c = line[at:].rstrip("\n").split("|", 4)
            if len(c) < 5:
                continue
            out[c[1]][c[2]].add(c[4])
    return {k: list(v.items()) for k, v in out.items()}


def pairs() -> dict[str, str]:
    out = {}
    for name in ("pool-match.tsv", "body-match.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 2:
                out.setdefault(c[0], c[1])
    return out


def marker_counts() -> dict[str, int]:
    counts: dict[str, int] = defaultdict(int)
    src = ROOT / "src" / "main" / "java"
    for p in src.rglob("*.java"):
        text = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        rel = str(p.relative_to(src).with_suffix("")).replace("\\", "/").replace("/", ".")
        counts[rel] = len(re.findall(r"<enc:[0-9a-fA-F]+>", text))
    return counts


def main() -> None:
    pool = pools()
    pair = pairs()
    marks = marker_counts()

    print(f"classes with hooked output: {len(pool)}")
    values = sum(len(v) for methods in pool.values() for _, v in methods)
    print(f"distinct plaintexts: {values}")

    complete = []
    partial = []
    for dist, count in marks.items():
        orig = pair.get(dist, dist)
        if orig not in pool:
            continue
        flat = {t for _, s in pool[orig] for t in s if len(t) >= 2}
        if len(flat) >= count:
            complete.append((dist, count, len(flat)))
        else:
            partial.append((dist, count, len(flat)))

    print(f"marker classes with hooked output: {len(complete) + len(partial)}")
    print(f"  pool covers every marker: {len(complete)}")
    print(f"  pool smaller than markers: {len(partial)}")
    print(f"markers covered by complete pools: {sum(c for _, c, _ in complete)}")

    out = ROOT / "tmp" / "hook-pool.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("class\tmethod\tplaintext\n")
        for cls, methods in sorted(pool.items()):
            for method, vals in sorted(methods):
                for v in sorted(vals):
                    fh.write(f"{cls}\t{method}\t{v}\n")
    print(f"written: {out.relative_to(ROOT)}")

    print("\nsample pools:")
    for dist, count, got in complete[:6]:
        orig = pair.get(dist, dist)
        texts = sorted({t for _, s in pool[orig] for t in s}, key=len)[:3]
        print(f"  {dist.split('.')[-1][:22]:22s} markers={count:2d} pool={got:2d}  {texts}")


if __name__ == "__main__":
    main()
