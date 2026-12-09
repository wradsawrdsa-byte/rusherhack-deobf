"""Pair markers with decryptor sites by class-file order, not by method name.

zkm-orig.tsv is written class by class and, inside a class, method by method in class-file order
with sites in bytecode order -- so a class's row order *is* its site order. Markers appear in the
source in the same site order, which lets a file be paired by position even when the obfuscated
method names no longer match.

Nothing is written: this measures how many markers land on a strongly decoded plaintext.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")
STRONG = re.compile(r"^[A-Za-z][A-Za-z0-9 _.:%/\-+()<>\[\]{}#@$!?,'\"*&^~|;=`\\]*$")


def class_maps() -> dict[str, str]:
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


def sites_by_class() -> dict[str, list[tuple[int, int]]]:
    """class -> [(n, ordinal)] in class-file order (fresh zkm run preferred)"""
    out: dict[str, list[tuple[int, int]]] = defaultdict(list)
    for name in ("zkm-fresh.tsv", "zkm-orig.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            c = line.split("\t")
            if len(c) >= 8 and c[6] == "S":
                try:
                    out[c[0]].append((int(c[4]), int(c[3])))
                except ValueError:
                    continue
        if out:
            return out
    return out


def live_values() -> dict[tuple[str, int], tuple[int, str]]:
    out: dict[tuple[str, int], tuple[int, str]] = {}
    f = ROOT / "tmp" / "live_exact2.tsv"
    if not f.exists():
        return out
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("H\t"):
            continue
        c = line.split("\t")
        if len(c) >= 8:
            try:
                out[(c[1], int(c[2]))] = (int(c[6]), c[7])
            except ValueError:
                continue
    return out


def main() -> None:
    maps = class_maps()
    sites = sites_by_class()
    live = live_values()
    print(f"classes with string sites: {len(sites)}  live decoded: {len(live)}")

    files = [p for p in sorted(SRC.rglob("*.java")) if "<enc:" in p.read_text(encoding="utf-8", errors="replace")]
    print(f"marker files: {len(files)}")

    exact_files = 0
    paired = 0
    strong = 0
    weak = 0
    no_class = 0
    rows_out: list[tuple[str, str, str, str, str]] = []
    samples: dict[str, list[str]] = defaultdict(list)

    for path in files:
        rel = str(path.relative_to(SRC).with_suffix("")).replace("\\", "/")
        jar = maps.get(rel, rel.replace("/", "."))
        marks = MARK.findall(path.read_text(encoding="utf-8", errors="replace"))
        cls_sites = sites.get(jar)
        if not cls_sites:
            no_class += 1
            continue
        if len(cls_sites) != len(marks):
            continue
        exact_files += 1
        for token, (n, _ord) in zip(marks, cls_sites):
            paired += 1
            hit = live.get((jar, n))
            if hit is None:
                continue
            score, text = hit
            if STRONG.match(text) and len(text) >= 2:
                strong += 1
                rows_out.append((rel, token, jar, str(n), text))
                if len(samples[rel]) < 5:
                    samples[rel].append(f"{token} -> {text[:64]!r}")
            else:
                weak += 1

    print(f"\nfiles with equal marker/site counts: {exact_files}")
    print(f"files whose class is unknown       : {no_class}")
    print(f"markers paired                     : {paired}")
    print(f"  strong plaintext                 : {strong}")
    print(f"  noise                            : {weak}")

    print("\nsamples:")
    for rel in list(samples)[:8]:
        print(f"  {rel}")
        for s in samples[rel]:
            print(f"     {s}")

    out = ROOT / "tmp" / "marker-order.tsv"
    out.write_text(
        "file\tmarker\tclass\tn\tplaintext\n"
        + "\n".join("\t".join(r) for r in rows_out)
        + "\n",
        encoding="utf-8",
    )
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(rows_out)}")


if __name__ == "__main__":
    main()
