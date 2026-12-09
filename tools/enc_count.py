"""Do the markers stand in for non-printable String constants?

Counts non-printable constants per class against markers per file, and hashes the raw constants
under several schemes to see whether <enc:HEX> is derived from one.
"""
from __future__ import annotations

import hashlib
import re
import zlib
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")


def java_hash(s: str) -> int:
    h = 0
    for ch in s:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


def unescape(raw: str) -> str:
    s = re.sub(r"\\u([0-9a-fA-F]{4})", lambda m: chr(int(m.group(1), 16)), raw)
    return s.replace("\\t", "\t")


HYP = {
    "java-utf16": lambda b: "%08x" % java_hash(b.decode("utf-16-be", "replace")),
    "java-latin1": lambda b: "%08x" % java_hash(b.decode("latin-1")),
    "crc32": lambda b: "%08x" % (zlib.crc32(b) & 0xFFFFFFFF),
    "md5": lambda b: hashlib.md5(b).hexdigest()[:8],
    "sha1": lambda b: hashlib.sha1(b).hexdigest()[:8],
}


def main() -> None:
    markers = defaultdict(list)
    for p in sorted(SRC.rglob("*.java")):
        t = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" in t:
            rel = str(p.relative_to(SRC).with_suffix("")).replace("\\", "/")
            markers[rel] = [m.group(1).lower() for m in MARK.finditer(t)]

    consts = defaultdict(list)
    f = ROOT / "tmp" / "enc-consts.tsv"
    if not f.exists():
        raise SystemExit("run EncConst first")
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 3:
            consts[c[0]].append("\t".join(c[2:]))

    print(f"classes with non-printable constants: {len(consts)}")
    print(f"total non-printable constants: {sum(len(v) for v in consts.values())}")
    print(f"marker files: {len(markers)}  markers: {sum(len(v) for v in markers.values())}")

    exact = 0
    for rel, ids in markers.items():
        cls = rel.replace("/", ".")
        if cls in consts and len(consts[cls]) == len(ids):
            exact += 1
    print(f"files whose constant count equals the marker count: {exact}")

    print("\nclosest ratios (markers vs constants):")
    pairs = []
    for rel, ids in markers.items():
        cls = rel.replace("/", ".")
        if cls in consts:
            pairs.append((abs(len(consts[cls]) - len(ids)), rel, len(ids), len(consts[cls])))
    pairs.sort()
    for d, rel, m, c in pairs[:10]:
        print(f"  {rel.split('/')[-1]:32s} markers={m:3d} consts={c:3d}")

    idset = {i for ids in markers.values() for i in ids}
    print(f"\ndistinct marker ids: {len(idset)}")
    for name, fn in HYP.items():
        hit = 0
        ex = None
        for cls, vals in consts.items():
            for raw in vals:
                s = unescape(raw)
                for enc in (s.encode("utf-16-be", "surrogatepass"), s.encode("latin-1", "replace")):
                    h = fn(enc)
                    if h in idset:
                        hit += 1
                        if ex is None:
                            ex = f"{h} <- {cls.split('.')[-1]}:{raw[:40]}"
                        break
        print(f"  {name:12s} {hit:4d}  {ex or ''}")


if __name__ == "__main__":
    main()
