"""Test whether a marker id is a hash of the plaintext it replaces.

Marker ids are eight hex characters, i.e. 32 bits, and the decoded table now holds 91 verified
(marker, plaintext) pairs. If any common 32-bit hash of the plaintext equals the id, then every
runtime string maps to a marker directly and no class or method alignment is ever needed again.
"""
from __future__ import annotations

import hashlib
import re
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def murmur3_32(data: bytes, seed: int = 0) -> int:
    c1, c2 = 0xCC9E2D51, 0x1B873593
    h = seed
    length = len(data)
    rounded = length & ~3
    for i in range(0, rounded, 4):
        k = int.from_bytes(data[i:i + 4], "little")
        k = (k * c1) & 0xFFFFFFFF
        k = ((k << 15) | (k >> 17)) & 0xFFFFFFFF
        k = (k * c2) & 0xFFFFFFFF
        h ^= k
        h = ((h << 13) | (h >> 19)) & 0xFFFFFFFF
        h = (h * 5 + 0xE6546B64) & 0xFFFFFFFF
    tail = data[rounded:]
    if tail:
        k = int.from_bytes(tail + b"\x00" * (4 - len(tail)), "little")
        k = (k * c1) & 0xFFFFFFFF
        k = ((k << 15) | (k >> 17)) & 0xFFFFFFFF
        k = (k * c2) & 0xFFFFFFFF
        h ^= k
    h ^= length
    h ^= h >> 16
    h = (h * 0x85EBCA6B) & 0xFFFFFFFF
    h ^= h >> 13
    h = (h * 0xC2B2AE35) & 0xFFFFFFFF
    h ^= h >> 16
    return h


def fnv1a_32(data: bytes) -> int:
    h = 0x811C9DC5
    for byte in data:
        h ^= byte
        h = (h * 0x01000193) & 0xFFFFFFFF
    return h


def java_hash(text: str) -> int:
    h = 0
    for ch in text:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


def candidates(text: str) -> dict[str, int]:
    raw = text.encode("utf-8")
    digest_md5 = hashlib.md5(raw).digest()
    digest_sha1 = hashlib.sha1(raw).digest()
    digest_sha256 = hashlib.sha256(raw).digest()
    out = {
        "crc32": zlib.crc32(raw) & 0xFFFFFFFF,
        "adler32": zlib.adler32(raw) & 0xFFFFFFFF,
        "fnv1a": fnv1a_32(raw),
        "murmur3": murmur3_32(raw),
        "java": java_hash(text),
        "md5[:4]": int.from_bytes(digest_md5[:4], "big"),
        "md5[:4]le": int.from_bytes(digest_md5[:4], "little"),
        "sha1[:4]": int.from_bytes(digest_sha1[:4], "big"),
        "sha1[:4]le": int.from_bytes(digest_sha1[:4], "little"),
        "sha256[:4]": int.from_bytes(digest_sha256[:4], "big"),
        "md5[-4:]": int.from_bytes(digest_md5[-4:], "big"),
    }
    return out


def main() -> None:
    pairs = []
    bad = 0
    for line in (ROOT / "tmp" / "marker-decoded.tsv").read_text(encoding="utf-8").splitlines():
        parts = line.split("\t")
        if len(parts) < 3 or not parts[2] or parts[2] == "null":
            continue
        if not re.fullmatch(r"<enc:[0-9a-fA-F]+>", parts[1]):
            bad += 1
            continue
        pairs.append((parts[1], parts[2]))
    print(f"known pairs: {len(pairs)}  malformed rows skipped: {bad}")

    families: dict[str, int] = {}
    for marker, text in pairs:
        target = int(marker[len("<enc:"):-1], 16)
        for name, value in candidates(text).items():
            if value == target:
                families[name] = families.get(name, 0) + 1

    if not families:
        print("no hash family matched any pair")
        for marker, text in pairs[:4]:
            print(f"  {marker} {text!r} crc32={zlib.crc32(text.encode()):08x} "
                  f"fnv1a={fnv1a_32(text.encode()):08x} java={java_hash(text):08x}")
        return
    for name, hits in sorted(families.items(), key=lambda kv: -kv[1]):
        print(f"  {name}: {hits}/{len(pairs)}")


if __name__ == "__main__":
    main()
