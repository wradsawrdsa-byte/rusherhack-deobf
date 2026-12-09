"""Match <enc:HEX> ids against every ciphertext in the original jar.

The offline XOR scan gave 167k readable plaintexts, which means the original jar's constants are
recoverable as (ciphertext, plaintext) pairs. If a marker id is a hash of its ciphertext, one of the
standard families will hit; this tries them all in one pass.
"""
from __future__ import annotations

import re
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
UNESC = re.compile(r"\\u([0-9a-fA-F]{4})")
ALPHABET = ("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
            " .,:;_-/()[]'%+*<>!?#&=\"\\")


def unescape(raw: str) -> str:
    return UNESC.sub(lambda m: chr(int(m.group(1), 16)), raw)


def java_hash(s: str) -> int:
    h = 0
    for ch in s:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


def fnv1a(data: bytes) -> int:
    h = 0x811C9DC5
    for b in data:
        h ^= b
        h = (h * 0x01000193) & 0xFFFFFFFF
    return h


def murmur3(data: bytes, seed: int = 0) -> int:
    c1, c2 = 0xCC9E2D51, 0x1B873593
    h = seed
    n = len(data) & ~3
    for i in range(0, n, 4):
        k = int.from_bytes(data[i:i + 4], "little")
        k = (k * c1) & 0xFFFFFFFF
        k = ((k << 15) | (k >> 17)) & 0xFFFFFFFF
        k = (k * c2) & 0xFFFFFFFF
        h ^= k
        h = ((h << 13) | (h >> 19)) & 0xFFFFFFFF
        h = (h * 5 + 0xE6546B64) & 0xFFFFFFFF
    tail = data[n:]
    if tail:
        k = int.from_bytes(tail + b"\x00" * (4 - len(tail)), "little")
        k = (k * c1) & 0xFFFFFFFF
        k = ((k << 15) | (k >> 17)) & 0xFFFFFFFF
        k = (k * c2) & 0xFFFFFFFF
        h ^= k
    h ^= len(data)
    h ^= h >> 16
    h = (h * 0x85EBCA6B) & 0xFFFFFFFF
    h ^= h >> 13
    h = (h * 0xC2B2AE35) & 0xFFFFFFFF
    h ^= h >> 16
    return h


def looks_real(t: str) -> bool:
    if not (3 <= len(t) <= 200):
        return False
    if any(not (0x20 <= ord(c) <= 0x7E) for c in t):
        return False
    letters = sum(c.isalpha() for c in t)
    return letters >= len(t) * 0.45 and re.search(r"[A-Za-z]{2,}", t) is not None


def decode(s: str) -> list[str]:
    out = []
    for ch in s[:6]:
        for p in ALPHABET:
            k = ord(ch) ^ ord(p)
            if k == 0:
                continue
            t = "".join(chr(ord(c) ^ k) for c in s)
            if looks_real(t):
                out.append(t)
    return out


def main() -> None:
    ids = set()
    for p in (ROOT / "src" / "main" / "java").rglob("*.java"):
        ids.update(m.group(1).lower() for m in re.finditer(r"<enc:([0-9a-fA-F]+)>",
                                                          p.read_text(encoding="utf-8", errors="replace")))
    print(f"marker ids: {len(ids)}")

    algos = {
        "crc32_utf8": lambda s: zlib.crc32(s.encode("utf-8")) & 0xFFFFFFFF,
        "crc32_utf16": lambda s: zlib.crc32(s.encode("utf-16-le")) & 0xFFFFFFFF,
        "adler_utf8": lambda s: zlib.adler32(s.encode("utf-8")) & 0xFFFFFFFF,
        "adler_utf16": lambda s: zlib.adler32(s.encode("utf-16-le")) & 0xFFFFFFFF,
        "java": java_hash,
        "fnv_utf8": lambda s: fnv1a(s.encode("utf-8")),
        "fnv_utf16": lambda s: fnv1a(s.encode("utf-16-le")),
        "mm3_utf8": lambda s: murmur3(s.encode("utf-8")),
        "mm3_utf16": lambda s: murmur3(s.encode("utf-16-le")),
    }
    index: dict[str, dict[int, tuple]] = {k: {} for k in algos}
    rows = 0
    for line in (ROOT / "tmp" / "consts-orig.tsv").read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 3:
            continue
        s = unescape(c[2])
        rows += 1
        plain = decode(s)
        rec = (c[0], s, plain[0] if plain else "")
        for name, fn in algos.items():
            index[name].setdefault(fn(s) & 0xFFFFFFFF, rec)
    print(f"constants indexed: {rows}")

    hits = 0
    for name, table in index.items():
        for i in ids:
            rec = table.get(int(i, 16))
            if rec is not None:
                hits += 1
                print(f"HIT {name} {i} {rec[0].split('.')[-1][:22]:22s} "
                      f"ct={len(rec[1]):3d} pt={rec[2][:40]!r}")
    print(f"total hits: {hits}")


if __name__ == "__main__":
    main()
