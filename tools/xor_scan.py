"""Decode the ZKM accessor's single-byte XOR offline and match markers to the result.

The accessor is `out[i] = in[i] ^ K` with one constant K per method, so a ciphertext's K can be
recovered from any one of its characters: guess that character as a plausible plaintext byte, form
K, and keep the whole string if it reads as text. No class loading, no game, no seed.
"""
from __future__ import annotations

import re
import string
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
ALPHABET = string.ascii_letters + string.digits + " .,:;_-/()[]'%+*<>!?#&=\"\\"
REAL = re.compile(r"^[A-Za-z0-9 .,:;'()_\-/\[\]%+*<>!?#&=\"\\]{3,}$")


def unescape(raw: str) -> str:
    return re.sub(r"\\u([0-9a-fA-F]{4})", lambda m: chr(int(m.group(1), 16)), raw)


def looks_real(t: str) -> bool:
    if not REAL.match(t):
        return False
    letters = sum(c.isalpha() for c in t)
    if letters < len(t) * 0.45:
        return False
    if not re.search(r"[A-Za-z]{2,}", t):
        return False
    return t.count("/") * 2 < len(t)


def decode(s: str) -> set[str]:
    out = set()
    for ch in s[:6]:
        for p in ALPHABET:
            k = ord(ch) ^ ord(p)
            if k == 0:
                continue
            t = "".join(chr(ord(c) ^ k) for c in s)
            if looks_real(t):
                out.add(t)
    return out


def pairs() -> dict[str, str]:
    out = {}
    for name in ("pool-match.tsv", "body-match.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 2:
                out.setdefault(c[0], c[1])
    return out


def main() -> None:
    src = ROOT / "tmp" / "consts-orig.tsv"
    if not src.exists():
        raise SystemExit("run DumpConsts first")
    decoded: dict[str, dict[int, set[str]]] = defaultdict(lambda: defaultdict(set))
    scanned = 0
    for line in src.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 3:
            continue
        s = unescape(c[2])
        scanned += 1
        for t in decode(s):
            decoded[c[0]][len(t)].add(t)

    total = sum(len(v) for d in decoded.values() for v in d.values())
    print(f"constants scanned : {scanned}")
    print(f"readable decodes  : {total} across {len(decoded)} classes")

    pair = pairs()
    markers = defaultdict(list)
    for p in sorted((ROOT / "src" / "main" / "java").rglob("*.java")):
        t = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in t:
            continue
        rel = str(p.relative_to(ROOT / "src" / "main" / "java").with_suffix("")).replace("\\", "/")
        dist = rel.replace("/", ".")
        for m in re.finditer(r"<enc:([0-9a-fA-F]+)>", t):
            markers[dist].append(m.group(0))

    assigned = []
    ambiguous = 0
    missing = 0
    for dist, marks in markers.items():
        orig = pair.get(dist, dist)
        pool = decoded.get(orig, {})
        for mk in marks:
            cands = pool.get(len(mk), set())
            if len(cands) == 1:
                assigned.append((dist, mk, next(iter(cands))))
            elif len(cands) > 1:
                ambiguous += 1
            else:
                missing += 1

    print(f"\nmarkers           : {sum(len(v) for v in markers.values())}")
    print(f"  uniquely decoded: {len(assigned)}")
    print(f"  ambiguous       : {ambiguous}")
    print(f"  no candidate    : {missing}")
    print("\nsamples:")
    for dist, mk, text in assigned[:20]:
        print(f"  {dist.split('.')[-1][:26]:26s} {mk:16s} -> {text!r}")

    out = ROOT / "tmp" / "xor-decoded.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("distClass\tmarker\tplaintext\n")
        for r in assigned:
            fh.write("\t".join(r) + "\n")
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(assigned)}")


if __name__ == "__main__":
    main()
