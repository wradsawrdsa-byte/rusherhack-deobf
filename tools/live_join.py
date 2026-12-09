"""Join the live JVM string dump to the <enc:...> markers in the decompiled tree.

Live values look like  token \\u0008PlAiNtExT\\u0008token  (ZKM pool envelope), so the
plaintext segments are extracted and every plausible id-hash is tested against the marker hex.
"""
from __future__ import annotations

import hashlib
import re
import struct
import zlib
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DUMP = ROOT / "tmp" / "live_dump.tsv"
SRC = ROOT / "src" / "main" / "java"

TOKEN = re.compile(r"^[a-z0-9]{8,14}$")
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")


def java_hash(s: str) -> int:
    h = 0
    for ch in s:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


HYP = {
    "java-hash": lambda p: "%08x" % java_hash(p),
    "crc32": lambda p: "%08x" % (zlib.crc32(p.encode()) & 0xFFFFFFFF),
    "md5-4be": lambda p: struct.unpack(">I", hashlib.md5(p.encode()).digest()[:4])[0].to_bytes(4, "big").hex(),
    "md5-4le": lambda p: struct.unpack("<I", hashlib.md5(p.encode()).digest()[:4])[0].to_bytes(4, "big").hex(),
    "sha1-4be": lambda p: hashlib.sha1(p.encode()).digest()[:4].hex(),
    "md5-tail": lambda p: hashlib.md5(p.encode()).hexdigest()[-8:],
    "hex-of-crc32-dec": lambda p: format(zlib.crc32(p.encode()) & 0xFFFFFFFF, "x"),
}


def load_dump() -> dict[str, list[str]]:
    per: dict[str, list[str]] = defaultdict(list)
    if not DUMP.exists():
        raise SystemExit(f"missing {DUMP}")
    for line in DUMP.read_text(encoding="utf-8", errors="replace").splitlines():
        if line.startswith("#"):
            continue
        f = line.split("\t")
        if len(f) < 4:
            continue
        cls, _field, _idx, val = f[0], f[1], f[2], "\t".join(f[3:])
        segs = [s for s in val.split("\\u0008") if s]
        for s in segs:
            if TOKEN.match(s) or len(s) < 2:
                continue
            if re.fullmatch(r"[\[\]L;/$]+", s):
                continue
            per[cls].append(s)
    return per


def class_of(path: Path) -> str:
    rel = path.relative_to(SRC).with_suffix("")
    return ".".join(rel.parts)


def main() -> None:
    per = load_dump()
    total_vals = sum(len(v) for v in per.values())
    print(f"classes with plaintext: {len(per)}  plaintext segments: {total_vals}")

    markers: list[tuple[str, str, int, str]] = []
    files = sorted(SRC.rglob("*.java"))
    for p in files:
        text = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        cls = class_of(p)
        for i, line in enumerate(text.splitlines(), 1):
            for m in MARK.finditer(line):
                markers.append((cls, m.group(1).lower(), i, line.strip()[:110]))
    print(f"markers: {len(markers)} in {len({m[0] for m in markers})} classes")

    hits = Counter()
    examples: dict[str, list[str]] = defaultdict(list)
    for cls, hexid, lineno, line in markers:
        cands = per.get(cls)
        if not cands:
            continue
        for name, fn in HYP.items():
            for p in cands:
                if fn(p) == hexid:
                    hits[name] += 1
                    if len(examples[name]) < 6:
                        examples[name].append(f"{cls.split('.')[-1]}:{lineno} {hexid} -> {p!r}")
                    break

    print("\n--- hypothesis match counts ---")
    for name in HYP:
        print(f"{name:18s} {hits[name]:4d}")
    for name, ex in examples.items():
        print(f"\n{name}:")
        for e in ex:
            print("   " + e)

    cls_with_markers = {m[0] for m in markers}
    have = [c for c in cls_with_markers if c in per]
    print(f"\nmarker classes present in dump: {len(have)}/{len(cls_with_markers)}")


if __name__ == "__main__":
    main()
