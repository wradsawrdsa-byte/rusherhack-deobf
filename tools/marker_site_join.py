"""Pair each marker with its site, then resolve that site's live plaintext.

Three steps, each checkable:

1. pair, inside a method, the SITE rows and MARK rows in order;
2. fingerprint the dist class to a runtime class by its set of (n, K) coordinates -- the same
   sites exist in both jars, so the set identifies the class even after renaming;
3. look the site up in the live exact-key results.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PRINTABLE = re.compile(r"^[\x20-\x7e]+$")
WORDS = re.compile(r"^[A-Za-z][A-Za-z0-9'(),.:;%\-]*(?: [A-Za-z0-9'(),.:;%\-]+){1,}$")
KEYLIKE = re.compile(r"^[a-z][a-z0-9_.]{3,}$")
CAPS = re.compile(r"^[A-Z][A-Z0-9_]{2,}$")


def gate(text: str) -> bool:
    if not text or len(text) < 2 or len(text) > 200 or not PRINTABLE.match(text):
        return False
    letters = sum(c.isalpha() for c in text)
    if letters < 0.4 * len(text):
        return False
    return bool(WORDS.match(text) or KEYLIKE.match(text) or CAPS.match(text))


def load_sites(path: Path) -> dict[str, list[tuple[int, int]]]:
    """class -> site coordinates in class-file order"""
    out: dict[str, list[tuple[int, int]]] = defaultdict(list)
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 6:
            try:
                out[c[0]].append((int(c[1]), int(c[2])))
            except ValueError:
                continue
    return out


def load_live(path: Path) -> dict[tuple[str, int], str]:
    out: dict[tuple[str, int], str] = {}
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("H\t"):
            continue
        c = line.split("\t")
        if len(c) >= 8:
            try:
                out[(c[1], int(c[2]))] = "\t".join(c[7:])
            except ValueError:
                continue
    return out


def main() -> None:
    dist_rows = defaultdict(list)
    f = ROOT / "tmp" / "enc-sites.tsv"
    if not f.exists():
        raise SystemExit("run EncSites first")
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 7:
            dist_rows[(c[0], c[1])].append(c)

    runtime_sites = load_sites(ROOT / "tmp" / "c-sites.tsv")   # original jar
    live = load_live(ROOT / "tmp" / "live_exact2.tsv")

    # fingerprint: sorted (n, K) tuple -> runtime class
    prints: dict[tuple, str] = {}
    for cls, coords in runtime_sites.items():
        key = tuple(sorted(coords))
        if len(key) >= 2:
            prints.setdefault(key, cls)

    dist_classes = sorted({k[0] for k in dist_rows})
    matched_class = {}
    for cls in dist_classes:
        coords = tuple(sorted((int(c[4]), int(c[5])) for rr in dist_rows.values() for c in rr
                              if c[0] == cls and c[3] == "SITE"))
        if coords and coords in prints:
            matched_class[cls] = prints[coords]

    print(f"dist classes with markers : {len(dist_classes)}")
    print(f"fingerprints available    : {len(prints)}")
    print(f"dist classes fingerprinted: {len(matched_class)}")

    tally = defaultdict(int)
    accepted: list[tuple[str, str, str, int, str]] = []
    samples: dict[str, list[str]] = defaultdict(list)

    for (cls, method), rows in dist_rows.items():
        sites = [r for r in rows if r[3] == "SITE"]
        marks = [r for r in rows if r[3] == "MARK"]
        if not marks:
            continue
        if len(sites) != len(marks):
            tally["method-count-mismatch"] += len(marks)
            continue
        target = matched_class.get(cls)
        if target is None:
            tally["class-unmatched"] += len(marks)
            continue
        for site, mark in zip(sites, marks):
            n = int(site[4])
            text = live.get((target, n))
            if text is None:
                tally["no-live"] += 1
                continue
            if not gate(text):
                tally["gated-out"] += 1
                continue
            tally["accepted"] += 1
            accepted.append((cls, mark[6], target, n, text))
            if len(samples[cls]) < 5:
                samples[cls].append(f"{mark[6]} -> {text[:64]!r}")

    print("\n--- pairing ---")
    for k in ("accepted", "gated-out", "no-live", "class-unmatched", "method-count-mismatch"):
        print(f"  {k:22s} {tally[k]}")
    print(f"  classes accepted       : {len({r[0] for r in accepted})}")

    print("\nsamples:")
    for cls in list(samples)[:8]:
        print(f"  {cls.split('.')[-1]}")
        for s in samples[cls]:
            print(f"     {s}")

    out = ROOT / "tmp" / "marker-site-pairs.tsv"
    out.write_text(
        "distClass\tmarker\truntimeClass\tn\tplaintext\n"
        + "\n".join("\t".join(map(str, r)) for r in accepted) + "\n",
        encoding="utf-8",
    )
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(accepted)}")


if __name__ == "__main__":
    main()
