"""Pair <enc:HEX> markers with dist-jar decryptor sites, by class and class-file order.

The dist jar is the artefact the tree was decompiled from, so a file's FQN is the class name, the
site count is the marker count's counterpart, and the runtime uses the same names. A marker is
paired with the i-th string site of its class; a pair is accepted only if the live plaintext is a
real message (words, a translation key, or an ALL_CAPS token), never noise.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")

PRINTABLE = re.compile(r"^[\x20-\x7e]+$")
WORDS = re.compile(r"^[A-Za-z][A-Za-z0-9'(),.:;%\-]*(?: [A-Za-z0-9'(),.:;%\-]+){1,}$")
KEYLIKE = re.compile(r"^[a-z][a-z0-9_.]{2,}$")
CAPS = re.compile(r"^[A-Z][A-Z0-9_]{2,}$")


def gate(text: str) -> bool:
    if not text or len(text) < 2 or len(text) > 200:
        return False
    if not PRINTABLE.match(text):
        return False
    # reject the mixed-case symbol soup a wrong key produces
    letters = sum(c.isalpha() for c in text)
    if letters < 0.35 * len(text):
        return False
    return bool(WORDS.match(text) or KEYLIKE.match(text) or CAPS.match(text))


def load_sites(path: Path) -> dict[str, list[tuple[int, str]]]:
    out: dict[str, list[tuple[int, str]]] = defaultdict(list)
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 7:
            try:
                out[c[0]].append((int(c[1]), c[6]))
            except ValueError:
                continue
    return out


def load_live(path: Path) -> dict[tuple[str, int], tuple[int, str]]:
    out: dict[tuple[str, int], tuple[int, str]] = {}
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("H\t"):
            continue
        c = line.split("\t")
        if len(c) >= 8:
            try:
                out[(c[1], int(c[2]))] = (int(c[6]), "\t".join(c[7:]))
            except ValueError:
                continue
    return out


def class_map() -> dict[str, str]:
    out: dict[str, str] = {}
    for name in ("class-map.tsv", "class-map-derived.tsv"):
        f = ROOT / "tools" / "decrypt" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            p = line.split("\t")
            if len(p) >= 2:
                out.setdefault(p[0].replace("src/main/java/", "").replace(".java", ""), p[1])
    return out


def main() -> None:
    sites = load_sites(ROOT / "tmp" / "c-sites-dist.tsv")
    live = load_live(ROOT / "tmp" / "live_exact_dist.tsv")
    maps = class_map()
    print(f"dist classes with sites: {len(sites)}  live decoded sites: {len(live)}")

    files = [p for p in sorted(SRC.rglob("*.java"))
             if "<enc:" in p.read_text(encoding="utf-8", errors="replace")]
    print(f"marker files: {len(files)}")

    tally = defaultdict(int)
    rows: list[tuple[str, int, str, str, int, str]] = []
    samples: dict[str, list[str]] = defaultdict(list)

    for path in files:
        rel = str(path.relative_to(SRC).with_suffix("")).replace("\\", "/")
        fqn = maps.get(rel, rel.replace("/", "."))
        cls_sites = sites.get(fqn)
        text = path.read_text(encoding="utf-8", errors="replace")
        marks = [(i, m.group(1).lower()) for i, line in enumerate(text.splitlines(), 1)
                 for m in MARK.finditer(line)]
        if not cls_sites:
            tally["no-class-sites"] += len(marks)
            continue
        if len(cls_sites) != len(marks):
            tally["count-mismatch"] += len(marks)
            samples.setdefault("_mismatch", []).append(
                f"{rel.split('/')[-1]}: markers={len(marks)} sites={len(cls_sites)}")
            continue
        for (lineno, hexid), (n, _site) in zip(marks, cls_sites):
            hit = live.get((fqn, n))
            if hit is None:
                tally["no-live"] += 1
                continue
            _score, plain = hit
            if not gate(plain):
                tally["gated-out"] += 1
                continue
            tally["accepted"] += 1
            rows.append((rel, lineno, hexid, fqn, n, plain))
            if len(samples[rel]) < 6:
                samples[rel].append(f"L{lineno} {hexid} -> {plain[:70]!r}")

    print("\n--- marker pairing ---")
    for k in ("accepted", "gated-out", "no-live", "count-mismatch", "no-class-sites"):
        print(f"  {k:15s} {tally[k]}")
    print(f"  files accepted : {len({r[0] for r in rows})}")

    if samples.get("_mismatch"):
        print("\ncount mismatches (first 8):")
        for s in samples["_mismatch"][:8]:
            print("   " + s)

    print("\naccepted samples:")
    for rel in [r for r in samples if r != "_mismatch"][:6]:
        print(f"  {rel}")
        for s in samples[rel]:
            print("     " + s)

    out = ROOT / "tmp" / "marker-pairs.tsv"
    out.write_text(
        "file\tline\tmarker\tclass\tn\tplaintext\n"
        + "\n".join("\t".join(map(str, r)) for r in rows) + "\n",
        encoding="utf-8",
    )
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(rows)}")


if __name__ == "__main__":
    main()
