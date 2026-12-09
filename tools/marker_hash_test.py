"""Is <enc:HEX> a hash of the ciphertext (zkm-orig rows) or of a live plaintext?

Global test, name-independent: build the 571 marker ids, then hash every ciphertext from
tmp/zkm-orig.tsv and every live plaintext segment and count exact matches.
"""
from __future__ import annotations

import hashlib
import re
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
TOKEN = re.compile(r"^[a-z0-9]{8,14}$")
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")


def java_hash(s: str) -> int:
    h = 0
    for ch in s:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


def fnv1a(s: str) -> int:
    h = 0x811C9DC5
    for b in s.encode("utf-8", "replace"):
        h ^= b
        h = (h * 0x01000193) & 0xFFFFFFFF
    return h


HYP = {
    "java-hash": lambda p: "%08x" % java_hash(p),
    "crc32": lambda p: "%08x" % (zlib.crc32(p.encode("utf-8", "replace")) & 0xFFFFFFFF),
    "adler32": lambda p: "%08x" % (zlib.adler32(p.encode("utf-8", "replace")) & 0xFFFFFFFF),
    "fnv1a": lambda p: "%08x" % fnv1a(p),
    "md5-head": lambda p: hashlib.md5(p.encode("utf-8", "replace")).hexdigest()[:8],
    "md5-tail": lambda p: hashlib.md5(p.encode("utf-8", "replace")).hexdigest()[-8:],
    "sha1-head": lambda p: hashlib.sha1(p.encode("utf-8", "replace")).hexdigest()[:8],
    "sha256-head": lambda p: hashlib.sha256(p.encode("utf-8", "replace")).hexdigest()[:8],
}


def markers() -> dict[str, list[str]]:
    ids: dict[str, list[str]] = {}
    for p in sorted(SRC.rglob("*.java")):
        t = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in t:
            continue
        for i, line in enumerate(t.splitlines(), 1):
            for m in MARK.finditer(line):
                ids.setdefault(m.group(1).lower(), []).append(f"{p.name}:{i}")
    return ids


def zkm_ciphertexts() -> list[tuple[str, str]]:
    out = []
    f = ROOT / "tmp" / "zkm-orig.tsv"
    if not f.exists():
        return out
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 8:
            out.append((c[7], f"{c[0]}::{c[1]}{c[2]}#{c[3]}"))
    return out


def live_plaintexts() -> list[tuple[str, str]]:
    out = []
    for name in ("live_dump.tsv", "live_force.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            if line.startswith("#"):
                continue
            c = line.split("\t")
            if len(c) < 4:
                continue
            val = "\t".join(c[-1:]) if len(c) == 4 else "\t".join(c[4:])
            for seg in val.split("\\u0008"):
                if seg and not TOKEN.match(seg) and len(seg) >= 2:
                    out.append((seg, f"{c[0]}.{c[1]}[{c[2]}]"))
    return out


def report(label: str, ids: dict[str, list[str]], pool: list[tuple[str, str]]) -> None:
    print(f"--- {label}: pool={len(pool)} ---")
    for name, fn in HYP.items():
        hit = 0
        ex = []
        for text, where in pool:
            h = fn(text)
            if h in ids:
                hit += 1
                if len(ex) < 4:
                    ex.append(f"{h} <- {where} {text[:50]!r}")
        print(f"  {name:12s} {hit:4d}")
        for e in ex:
            print(f"      {e}")


def main() -> None:
    ids = markers()
    print(f"distinct marker ids: {len(ids)}  occurrences: {sum(len(v) for v in ids.values())}")
    report("ciphertext", ids, zkm_ciphertexts())
    report("live plaintext", ids, live_plaintexts())


if __name__ == "__main__":
    main()
