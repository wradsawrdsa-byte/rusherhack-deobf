"""Structural id tests: is <enc:HEX> taken from the constant's own bytes?

Hashes were already ruled out (8 families over ciphertexts, live plaintexts and raw constants).
This battery covers the schemes that do not hash: the first/last UTF-16 code units, their XOR or
31-step combination, and the ZKM-style pair (value, index) folded to 32 bits. Also hashes over the
class file's *modified UTF-8* encoding, which differs from a plain UTF-8 encode.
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


def unescape(raw: str) -> str:
    s = re.sub(r"\\u([0-9a-fA-F]{4})", lambda m: chr(int(m.group(1), 16)), raw)
    return s.replace("\\t", "\t")


def mod_utf8(s: str) -> bytes:
    out = bytearray()
    for ch in s:
        c = ord(ch)
        if c == 0:
            out += b"\xc0\x80"
        elif c < 0x80:
            out.append(c)
        elif c < 0x800:
            out += bytes([0xC0 | (c >> 6), 0x80 | (c & 0x3F)])
        elif c < 0x10000:
            out += bytes([0xE0 | (c >> 12), 0x80 | ((c >> 6) & 0x3F), 0x80 | (c & 0x3F)])
        else:
            c -= 0x10000
            hi, lo = 0xD800 | (c >> 10), 0xDC00 | (c & 0x3FF)
            for u in (hi, lo):
                out += bytes([0xE0 | (u >> 12), 0x80 | ((u >> 6) & 0x3F), 0x80 | (u & 0x3F)])
    return bytes(out)


def java_hash(s: str) -> int:
    h = 0
    for ch in s:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


def structural(s: str) -> dict[str, str]:
    u = [ord(c) for c in s]
    out = {}
    if len(u) >= 2:
        out["first2"] = "%04x%04x" % (u[0], u[1])
        out["last2"] = "%04x%04x" % (u[-2], u[-1])
        out["xor12"] = "%08x" % ((u[0] << 16) ^ (u[1] & 0xFFFF))
        out["mix31"] = "%08x" % (((u[0] * 31) + u[1]) & 0xFFFFFFFF)
    elif len(u) == 1:
        out["first2"] = "%08x" % u[0]
    out["lenhash"] = "%08x" % ((len(s) << 24) ^ java_hash(s))
    b = mod_utf8(s)
    if len(b) >= 4:
        out["mutf8head"] = b[:4].hex()
        out["mutf8tail"] = b[-4:].hex()
    out["mutf8crc"] = "%08x" % (zlib.crc32(b) & 0xFFFFFFFF)
    out["mutf8java"] = "%08x" % java_hash(s)
    out["mutf8md5"] = hashlib.md5(b).hexdigest()[:8]
    return out


def main() -> None:
    ids = set()
    for p in sorted(SRC.rglob("*.java")):
        t = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" in t:
            ids.update(m.group(1).lower() for m in MARK.finditer(t))
    print(f"marker ids: {len(ids)}")

    consts = []
    f = ROOT / "tmp" / "enc-consts.tsv"
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 3:
            consts.append((c[0], "\t".join(c[2:])))
    print(f"constants: {len(consts)}")

    hits: dict[str, int] = defaultdict(int)
    examples: dict[str, str] = {}
    for cls, raw in consts:
        s = unescape(raw)
        for name, value in structural(s).items():
            if value in ids:
                hits[name] += 1
                examples.setdefault(name, f"{value} <- {cls.split('.')[-1]}:{raw[:44]}")

    if not hits:
        print("\nno structural scheme reproduces a marker id")
    for name in sorted(hits, key=lambda k: -hits[k]):
        print(f"  {name:12s} {hits[name]:4d}  {examples[name]}")


if __name__ == "__main__":
    main()
