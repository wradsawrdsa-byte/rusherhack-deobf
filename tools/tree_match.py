"""Match runtime classes straight to tree files, without the dist hop.

The tree's own string literals are evidence about which class it is: a module's file still contains
most of its real strings, and the ones the renamer replaced show up as <enc:...> markers and are
skipped. So the runtime class's distinctive tokens vote directly for the tree files that contain
them, and the winner is accepted only on a clear majority.

Writes tmp/tree-match.tsv for tools/name_chain.py to consult.
"""
from __future__ import annotations

import re
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
LIT = re.compile(r'"((?:[^"\\]|\\.){2,60})"')
GENERIC = {"INSTANCE", "DEFAULT", "STATIC", "NONE", "TRUE", "FALSE", "MODE", "TYPE", "ACTIVE",
           "PLAYER", "DOUBLE", "RENDER", "CUSTOM", "true", "false", "null"}


def unescape(s: str) -> str:
    return (s.replace("\\n", "\n").replace("\\t", "\t").replace('\\"', '"').replace("\\\\", "\\"))


def tree_literals() -> dict[str, set[str]]:
    out: dict[str, set[str]] = {}
    for path in SRC.rglob("*.java"):
        text = path.read_text(encoding="utf-8", errors="replace")
        tokens = set()
        for m in LIT.finditer(text):
            lit = unescape(m.group(1))
            if lit.startswith("<enc:") or len(lit) < 3:
                continue
            if "/" in lit or ";" in lit or "\\u" in lit:
                continue
            tokens.add(lit)
        if tokens:
            rel = str(path.relative_to(SRC)).replace("\\", "/")
            out[rel] = tokens
    return out


def runtime_tokens() -> dict[str, list[str]]:
    out: dict[str, list[str]] = {}
    f = ROOT / "tmp" / "class-labels.tsv"
    for line in f.read_text(encoding="utf-8").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 3:
            toks = [s.strip() for s in c[2].split("|") if s.strip() and s.strip() not in GENERIC]
            if toks:
                out[c[0]] = toks
    return out


def main() -> None:
    tree = tree_literals()
    runtime = runtime_tokens()
    print(f"tree files with literals: {len(tree)}   runtime classes with tokens: {len(runtime)}")

    index: dict[str, list[str]] = defaultdict(list)
    for rel, toks in tree.items():
        for t in toks:
            index[t].append(rel)
    rare = {t: rels for t, rels in index.items() if len(rels) <= 8}

    rows = []
    for cls, toks in runtime.items():
        usable = [t for t in toks if t in rare]
        if len(usable) < 3:
            continue
        votes = Counter()
        for t in usable:
            for rel in rare[t]:
                votes[rel] += 1
        if not votes:
            continue
        ranked = votes.most_common(2)
        best, n_best = ranked[0]
        second = ranked[1][1] if len(ranked) > 1 else 0
        share = n_best / len(usable)
        if n_best >= 3 and share >= 0.25 and n_best >= 2 * second:
            rows.append((cls, best, str(n_best), f"{share:.2f}", ",".join(usable[:5])))

    print(f"direct tree matches: {len(rows)}")
    out = ROOT / "tmp" / "tree-match.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("runtimeClass\ttreeFile\tvotes\tshare\ttokens\n")
        for r in sorted(rows):
            fh.write("\t".join(r) + "\n")
    print(f"written: {out.relative_to(ROOT)}")
    for r in sorted(rows)[:10]:
        print(f"  {r[0][-26:]:26s} -> {r[1].split('/')[-1][:34]:34s} votes={r[2]} share={r[3]}")


if __name__ == "__main__":
    main()
