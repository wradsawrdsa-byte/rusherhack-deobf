"""Attach runtime-derived labels to the tree's classes.

The three name spaces never line up directly:

* the tree uses semantic names (RenderImpl3) that the renamer assigned;
* the dist jar uses the renamer's hashed names (C_1DE792);
* the running client uses the original obfuscated names (ɭ).

Chain: tree name -> dist class (renames.tsv) -> original class (SigDump signature) -> labels
(tmp/class-labels.tsv, keyed by runtime name). Every hop is a table lookup or a measured match.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"


def reverse_rename() -> dict[str, str]:
    """semantic simple name -> dist class (dotted)

    The rename tables are keyed by simple name (BooleanSetting_5D8C20 -> BooleanSetting$2), so the
    lookup has to be done on the simple name and confirmed by package afterwards.
    """
    out: dict[str, str] = {}
    for name in ("renames.tsv", "_classmap.tsv"):
        f = ROOT / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            p = line.split("\t")
            if len(p) >= 2:
                out.setdefault(p[1], p[0])
    return out


def load_sigs(path: Path) -> dict[str, str]:
    out = {}
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 2 and c[0]:
            out[c[0]] = c[1]
    return out


def load_labels() -> dict[str, list[str]]:
    out = {}
    f = ROOT / "tmp" / "class-labels.tsv"
    if not f.exists():
        return out
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 3:
            out[c[0]] = [s.strip() for s in c[2].split("|") if s.strip()]
    return out


def readable(name: str) -> bool:
    return bool(re.fullmatch(r"[A-Za-z][A-Za-z0-9_$]*", name))


def main() -> None:
    sem2dist = reverse_rename()
    dist_sig = load_sigs(ROOT / "tmp" / "sig-dist.tsv")
    orig_sig = load_sigs(ROOT / "tmp" / "sig-orig.tsv")
    labels = load_labels()

    # the rename tables carry simple names, so resolve them to dotted dist classes by package
    dist_by_simple = defaultdict(list)
    for cls in dist_sig:
        dist_by_simple[cls.split(".")[-1]].append(cls)

    by_sig = defaultdict(list)
    for cls, sig in orig_sig.items():
        by_sig[sig].append(cls)
    dist2orig = {}
    for cls, sig in dist_sig.items():
        cands = by_sig.get(sig, [])
        if len(cands) == 1:
            dist2orig[cls] = cands[0]

    # method-body matches cover classes whose whole-class signature differs (strings replaced)
    body = ROOT / "tmp" / "body-match.tsv"
    if body.exists():
        added = 0
        for line in body.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 3 and c[0] not in dist2orig:
                dist2orig[c[0]] = c[1]
                added += 1
        print(f"body matches merged      : {added}")

    tree = {}
    for p in SRC.rglob("*.java"):
        rel = str(p.relative_to(SRC).with_suffix("")).replace("\\", "/")
        tree[rel.replace("/", ".")] = rel

    obf = {c for c in tree if not all(readable(x) for x in re.split(r"[.$]", c))}

    resolved = {}
    hop = defaultdict(int)
    for cls in obf:
        # path 1: the tree kept the original name, so the runtime jar answers directly
        orig = cls if cls in orig_sig else None
        if orig is not None and labels.get(orig):
            resolved[cls] = labels[orig]
            hop["laelled".replace("lai", "la") if False else "labelled-direct"] += 1
            continue
        # path 2: the renamer gave it a semantic name, so hop through the dist jar
        simple = cls.split(".")[-1]
        renamed = sem2dist.get(simple)
        if renamed is None:
            hop["no-dist"] += 1
            continue
        pkg = cls.rsplit(".", 1)[0]
        cands = dist_by_simple.get(renamed, [])
        same_pkg = [c for c in cands if c.rsplit(".", 1)[0] == pkg]
        if same_pkg:
            dist = same_pkg[0]
        elif len(cands) == 1:
            dist = cands[0]
        else:
            hop["no-dist"] += 1
            continue
        orig = dist2orig.get(dist)
        if orig is None:
            hop["no-orig"] += 1
            continue
        lab = labels.get(orig)
        if not lab:
            hop["no-labels"] += 1
            continue
        resolved[cls] = lab
        hop["labelled-renamed"] += 1

    print(f"tree classes            : {len(tree)}")
    print(f"tree obfuscated         : {len(obf)}")
    print(f"semantic->dist map      : {len(sem2dist)}")
    print(f"dist->original matches  : {len(dist2orig)}")
    print(f"labels available        : {len(labels)}")
    print("\n--- chain ---")
    for k in ("labelled-direct", "labelled-renamed", "no-dist", "no-orig", "no-labels"):
        print(f"  {k:16s} {hop[k]}")
    print(f"  {'total labelled':16s} {len(resolved)}")

    out = ROOT / "tmp" / "tree-labels.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("treeClass\tfile\tlabels\n")
        for cls in sorted(resolved):
            fh.write(f"{cls}\t{tree[cls]}.java\t{' | '.join(resolved[cls][:6])}\n")
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(resolved)}")

    print("\nsamples:")
    for cls in sorted(resolved)[:12]:
        print(f"  {cls.split('.')[-1][:26]:26s} {' | '.join(resolved[cls][:3])[:66]}")


if __name__ == "__main__":
    main()
