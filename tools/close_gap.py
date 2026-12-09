"""Resolve the guide's no-source entries: runtime name -> tree file.

The chain that survives renaming:

    runtime class (original jar)          org.rusherhack.client.impl.Ț
      -> dist class, by shared method bodies      C_1DE792   (tmp/body-match.tsv, inverted)
      -> semantic name, by the rename table       RenderImpl3 (renames.tsv)
      -> tree file                                org/rusherhack/client/impl/.../RenderImpl3.java

Each hop is a table lookup or a measured match, and the result is verified by the file existing.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
DOC = ROOT / "DEOBF-LABELS.md"
GENERIC = {"INSTANCE", "DEFAULT", "STATIC", "NONE", "TRUE", "FALSE", "MODE", "TYPE", "ACTIVE"}


def renames() -> dict[str, str]:
    out = {}
    for name in ("renames.tsv", "_classmap.tsv"):
        f = ROOT / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            c = line.split("\t")
            if len(c) >= 2:
                out.setdefault(c[0], c[1])
    return out


def body_matches() -> dict[str, str]:
    """original class -> dist class (prefer exact body sets)"""
    exact: dict[str, str] = {}
    fuzzy: dict[str, str] = {}
    for name in ("body-match.tsv", "pool-match.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 3:
                (exact if c[2] == "exact" else fuzzy).setdefault(c[1], c[0])
    merged = dict(fuzzy)
    merged.update(exact)
    return merged


def tree_map() -> dict[str, str]:
    """class name -> source path, from the tables the decompile pass already wrote"""
    out: dict[str, str] = {}
    f = ROOT / "tools" / "decrypt" / "class-map.tsv"
    if f.exists():
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            c = line.split("\t")
            if len(c) >= 2:
                out.setdefault(c[1], c[0])
    nf = ROOT / "names.tsv"
    if nf.exists():
        for line in nf.read_text(encoding="utf-8", errors="replace").splitlines():
            c = line.split("\t")
            if len(c) >= 3:
                rel = c[0].replace("\\", "/")
                rel = rel[rel.find("src/main/java/") + len("src/main/java/"):] if "src/main/java/" in rel else rel
                out.setdefault(c[2], rel)
    return out


def labels() -> dict[str, list[str]]:
    out = {}
    f = ROOT / "tmp" / "class-labels.tsv"
    for line in f.read_text(encoding="utf-8").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 3:
            out[c[0]] = [s.strip() for s in c[2].split("|") if s.strip()]
    return out


def no_source_entries() -> list[str]:
    out = []
    section = DOC.read_text(encoding="utf-8").split("## Cross-check against the decompiled code")[-1]
    for line in section.splitlines():
        m = re.match(r"^\| `([^`]+)` \| NO SOURCE", line)
        if m:
            out.append(m.group(1))
    return out


def main() -> None:
    rename = renames()
    orig2dist = body_matches()
    labs = labels()
    entries = no_source_entries()
    print(f"no-source entries: {len(entries)}")

    rows = []
    for cls in entries:
        dist = orig2dist.get(cls)
        stage = "orig"
        if dist is None:
            rows.append((cls, "-", "-", "-", "no body match"))
            continue
        # direct tables first: they name the tree file without going through the rename map
        direct = tree_map().get(cls) or tree_map().get(dist)
        if direct is not None:
            dpath = SRC / direct
            if dpath.exists():
                text = dpath.read_text(encoding="utf-8", errors="replace")
                tokens = [t for t in labs.get(cls, []) if t not in GENERIC]
                found = [t for t in tokens if re.search(rf"\b{re.escape(t)}\b", text)]
                verdict = ("CONFIRMED" if len(found) >= 2 else
                           "PARTIAL" if found else "UNCONFIRMED")
                rows.append((cls, dist, dpath.stem, direct, f"{verdict} [{', '.join(found[:3])}]"))
                continue

        simple = dist.split(".")[-1]
        semantic = rename.get(simple)
        if semantic is None:
            rows.append((cls, dist, "-", "-", "not in rename table"))
            continue
        pkg = cls.rsplit(".", 1)[0]
        path = SRC / (pkg.replace(".", "/")) / (semantic.split("$")[0] + ".java")
        if not path.exists():
            rows.append((cls, dist, semantic, "-", "no tree file"))
            continue
        text = path.read_text(encoding="utf-8", errors="replace")
        tokens = [t for t in labs.get(cls, []) if t not in GENERIC]
        found = [t for t in tokens if re.search(rf"\b{re.escape(t)}\b", text)]
        verdict = "CONFIRMED" if len(found) >= 2 else ("PARTIAL" if found else "UNCONFIRMED")
        rows.append((cls, dist, semantic, str(path.relative_to(SRC)).replace("\\", "/"),
                     f"{verdict} [{', '.join(found[:3])}]"))

    print()
    for cls, dist, semantic, path, verdict in rows:
        print(f"  {cls[-38:]:38s} -> {str(semantic)[:22]:22s} {verdict[:52]}")

    resolved = sum(1 for r in rows if r[4].startswith(("CONFIRMED", "PARTIAL", "UNCONFIRMED")))
    print(f"\nresolved to a tree file: {resolved}/{len(rows)}")

    out = ROOT / "tmp" / "gap-resolution.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("runtimeClass\tdistClass\tsemanticName\ttreeFile\tverdict\n")
        for r in rows:
            fh.write("\t".join(r) + "\n")
    print(f"written: {out.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
