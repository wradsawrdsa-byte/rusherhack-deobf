"""Run the runtime-name chain over every obfuscated runtime class.

    runtime class -> dist class (shared bodies / literals) -> tree file (class-map, names, renames)

A resolution is CONFIRMED when two or more of the class's own distinctive runtime tokens appear
literally in the tree file. Confirmed resolutions whose tree class is a plain identifier under
`client/impl` are module candidates, which is how Nuker, AutoMine, Colors and AutoDisconnect were
recovered from the twelve guide entries.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
DOC = ROOT / "DEOBF-LABELS.md"
MARKER = "## Module names recovered by the chain"
GENERIC = {"INSTANCE", "DEFAULT", "STATIC", "NONE", "TRUE", "FALSE", "MODE", "TYPE", "ACTIVE",
           "PLAYER", "DOUBLE", "RENDER", "CUSTOM"}
NON_MODULE = re.compile(
    r"(Impl|Manager|Event|Setting|Util|Helper|Hook|Handler|Component|Window|Screen|Element|"
    r"Data|Info|Renderer|Cache|Map|Command|Packet|Mode|State|Type|Entry|Pair|Builder)$")


def read_tsv(path: Path, key: int, val: int) -> dict[str, str]:
    out = {}
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) > max(key, val):
            out.setdefault(c[key], c[val])
    return out


def tree_map() -> dict[str, str]:
    out = read_tsv(ROOT / "tools" / "decrypt" / "class-map.tsv", 1, 0)
    nf = ROOT / "names.tsv"
    if nf.exists():
        for line in nf.read_text(encoding="utf-8", errors="replace").splitlines():
            c = line.split("\t")
            if len(c) >= 3:
                rel = c[0].replace("\\", "/")
                i = rel.find("src/main/java/")
                rel = rel[i + len("src/main/java/"):] if i >= 0 else rel
                out.setdefault(c[2], rel)
    return out


def matches() -> dict[str, str]:
    exact, fuzzy = {}, {}
    for name in ("body-match.tsv", "pool-match.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 3:
                (exact if c[2] == "exact" else fuzzy).setdefault(c[1], c[0])
    out = dict(fuzzy)
    out.update(exact)
    return out


def renames() -> dict[str, str]:
    out = read_tsv(ROOT / "renames.tsv", 0, 1)
    out.update({k: v for k, v in read_tsv(ROOT / "_classmap.tsv", 0, 1).items() if k not in out})
    return out


def tree_direct() -> dict[str, str]:
    """runtime class -> tree file, from the direct literal matcher"""
    out: dict[str, str] = {}
    f = ROOT / "tmp" / "tree-match.tsv"
    if f.exists():
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 2:
                out.setdefault(c[0], c[1])
    return out


def labels() -> dict[str, list[str]]:
    out = {}
    f = ROOT / "tmp" / "class-labels.tsv"
    for line in f.read_text(encoding="utf-8").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 3:
            out[c[0]] = [s.strip() for s in c[2].split("|") if s.strip()]
    return out


def obfuscated(name: str) -> bool:
    return not all(re.fullmatch(r"[A-Za-z][A-Za-z0-9_$]*", p) for p in re.split(r"[.$]", name))


def main() -> None:
    tmap = tree_map()
    match = matches()
    rename = renames()
    labs = labels()

    rows = []
    for runtime, tokens in labs.items():
        if not obfuscated(runtime):
            continue
        useful = [t for t in tokens if t not in GENERIC]
        dist = match.get(runtime)
        path_rel = tmap.get(runtime) or (tmap.get(dist) if dist else None)
        how = "direct" if path_rel and tmap.get(runtime) else ("via-dist" if path_rel else None)

        if path_rel is None and dist:
            semantic = rename.get(dist.split(".")[-1])
            if semantic:
                pkg = runtime.rsplit(".", 1)[0].replace(".", "/")
                cand = f"{pkg}/{semantic.split('$')[0]}.java"
                if (SRC / cand).exists():
                    path_rel, how = cand, "via-rename"

        if path_rel is None or not (SRC / path_rel).exists():
            direct = tree_direct().get(runtime)
            if direct and (SRC / direct).exists():
                path_rel, how = direct, "direct-literals"

        if path_rel is None or not (SRC / path_rel).exists():
            rows.append((runtime, "-", "unresolved", "", ""))
            continue

        path = SRC / path_rel
        text = path.read_text(encoding="utf-8", errors="replace")
        found = [t for t in useful if re.search(rf"\b{re.escape(t)}\b", text)]
        verdict = "CONFIRMED" if len(found) >= 2 else ("PARTIAL" if found else "UNCONFIRMED")
        rows.append((runtime, path_rel, verdict, how, ", ".join(found[:3])))

    total = len(rows)
    resolved = sum(1 for r in rows if r[2] != "unresolved")
    confirmed = sum(1 for r in rows if r[2] == "CONFIRMED")
    print(f"obfuscated classes with runtime strings: {total}")
    print(f"resolved to a tree file               : {resolved}")
    print(f"  source-confirmed                    : {confirmed}")

    modules = sorted({
        p.split("/")[-1][:-5] for _r, p, v, _h, _t in rows
        if v == "CONFIRMED" and p.startswith("org/rusherhack/client/impl/")
        and p.count("/") == 4 and re.fullmatch(r"[A-Z][A-Za-z0-9]*", p.split("/")[-1][:-5])
        and not NON_MODULE.search(p.split("/")[-1][:-5])
    })
    print(f"\nmodule candidates recovered: {len(modules)}")
    for i in range(0, len(modules), 6):
        print("  " + ", ".join(modules[i:i + 6]))

    out = ROOT / "tmp" / "name-chain.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("runtimeClass\ttreeFile\tverdict\thow\ttokens\n")
        for r in rows:
            fh.write("\t".join(r) + "\n")
    print(f"\nwritten: {out.relative_to(ROOT)}")

    text = DOC.read_text(encoding="utf-8")
    body = [
        "",
        MARKER,
        "",
        f"Applying the chain to every obfuscated runtime class with strings: {total} classes,",
        f"{resolved} resolved to a tree file, {confirmed} confirmed by literals in the source.",
        f"Confirmed resolutions under `client/impl` gave {len(modules)} module candidates:",
        "",
        "```",
    ]
    for i in range(0, len(modules), 8):
        body.append(", ".join(modules[i:i + 8]))
    body += ["```", "",
             "A confirmed entry means the class's own runtime tokens appear verbatim in that source file,",
             "so the pairing of runtime class to tree file is verified -- the module *name* is the tree",
             "file's own name, not an inference. Classes whose tokens the source shows only as markers stay",
             "UNCONFIRMED and are not listed as modules.", ""]

    if MARKER in text:
        text = text.split(MARKER)[0].rstrip() + "\n" + "\n".join(body)
    else:
        text = text.rstrip() + "\n" + "\n".join(body)
    DOC.write_text(text, encoding="utf-8")


if __name__ == "__main__":
    main()
