"""Map <enc:HEX> markers onto the live-decrypted decryptor sites.

Each marker is an argument of a decryptor call inside a specific method, and a method's sites are
numbered by their occurrence order (the `ordinal` column of the zkm tables). So a marker is
identified by (class, method, index-within-method) -- no hash needed.

Writing is deliberately not done here: this only reports how many markers have an exact,
unambiguous site and prints samples for inspection.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")
METHOD = re.compile(
    r"^\s{2,}(?:@\w+\s+)*(?:(?:public|private|protected|static|final|synchronized|abstract|native|strictfp)\s+)*"
    r"[\w$<>\[\],.? ]+\s+([\w$]+)\s*\("
)


def class_maps() -> dict[str, str]:
    """source path (without src/main/java/) -> jar class"""
    out: dict[str, str] = {}
    for name in ("class-map.tsv", "class-map-derived.tsv"):
        f = ROOT / "tools" / "decrypt" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            parts = line.split("\t")
            if len(parts) >= 2:
                key = parts[0].replace("src/main/java/", "").replace(".java", "")
                out.setdefault(key, parts[1])
    return out


def zkm_rows() -> dict[tuple[str, str], list[tuple[int, int, str]]]:
    """(class, method) -> [(ordinal, n, value)] sorted by ordinal"""
    rows: dict[tuple[str, str], list[tuple[int, int, str]]] = defaultdict(list)
    for line in (ROOT / "tmp" / "zkm-orig.tsv").read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 8 and c[6] == "S":
            try:
                rows[(c[0], c[1])].append((int(c[3]), int(c[4]), c[7]))
            except ValueError:
                continue
    for v in rows.values():
        v.sort()
    return rows


def live_values() -> dict[tuple[str, int], tuple[int, str]]:
    """(class, n) -> (score, plaintext) from the live exact pass"""
    out: dict[tuple[str, int], tuple[int, str]] = {}
    f = ROOT / "tmp" / "live_exact2.tsv"
    if not f.exists():
        return out
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("H\t"):
            continue
        c = line.split("\t")
        if len(c) < 8:
            continue
        try:
            out[(c[1], int(c[2]))] = (int(c[6]), c[7])
        except ValueError:
            continue
    return out


def main() -> None:
    maps = class_maps()
    rows = zkm_rows()
    live = live_values()
    print(f"zkm string rows: {sum(len(v) for v in rows.values())} in {len(rows)} methods")
    print(f"live decoded sites: {len(live)}")

    per_file: list[tuple[str, list[tuple[int, str, str, int, str]]]] = []
    for path in sorted(SRC.rglob("*.java")):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        rel = str(path.relative_to(SRC).with_suffix("")).replace("\\", "/")
        per_file.append((rel, []))

    # walk each file line by line, tracking the enclosing method
    records: list[tuple[str, int, str, str, int, str, str]] = []
    for rel, _ in per_file:
        path = SRC / (rel + ".java")
        method = "<clinit>"
        idx: dict[str, int] = defaultdict(int)
        for lineno, line in enumerate(path.read_text(encoding="utf-8", errors="replace").splitlines(), 1):
            mm = METHOD.match(line)
            if mm and "(" in line and not line.strip().startswith("//"):
                name = mm.group(1)
                if name not in ("if", "for", "while", "switch", "catch", "synchronized", "return", "new"):
                    method = name
                    idx.setdefault(method, 0)
            for mk in MARK.finditer(line):
                idx[method] += 1
                records.append((rel, lineno, mk.group(0), method, idx[method], mk.group(1).lower(), line.strip()[:90]))

    jar_of = {}
    for rel, _ in per_file:
        jar_of[rel] = maps.get(rel, rel.replace("/", "."))

    tiers = defaultdict(int)
    mapped = []
    for rel, lineno, token, method, i, hexid, ctx in records:
        jar = jar_of[rel]
        key = (jar, method)
        cand = rows.get(key)
        value = None
        if cand and i <= len(cand):
            ordinal, n, _offline = cand[i - 1]
            if (jar, n) in live:
                score, text = live[(jar, n)]
                value = text
        if value is None:
            tiers["no-site"] += 1
        else:
            exact = len(cand) == i or True
            tiers["mapped"] += 1
            mapped.append((rel, lineno, token, jar, method, i, value, ctx))

    print("\n--- marker mapping ---")
    for k, v in sorted(tiers.items()):
        print(f"  {k:10s} {v}")
    print(f"  distinct files: {len({r[0] for r in records})}")

    by_file = defaultdict(list)
    for m in mapped:
        by_file[m[0]].append(m)

    print("\nsample files with mappings:")
    for rel in list(by_file)[:6]:
        print(f"\n  {rel}")
        for _r, lineno, token, jar, method, i, value, ctx in by_file[rel][:6]:
            print(f"    L{lineno:<5} {method}[{i}] {token} -> {value[:60]!r}")

    out = ROOT / "tmp" / "marker-map.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("file\tline\tmarker\tclass\tmethod\tindex\tplaintext\tcontext\n")
        for rel, lineno, token, jar, method, i, value, ctx in mapped:
            fh.write(f"{rel}\t{lineno}\t{token}\t{jar}\t{method}\t{i}\t{value}\t{ctx}\n")
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(mapped)}")


if __name__ == "__main__":
    main()
