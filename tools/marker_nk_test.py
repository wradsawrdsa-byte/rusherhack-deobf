"""Is <enc:HEX> a hash of the site coordinates (n, K)?

If it is, marker -> zkm row becomes exact and the plaintext follows from the live sweep.
Tests several textual forms of (class, n, K) under eight hashes.
"""
from __future__ import annotations

import hashlib
import re
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
MARK = re.compile(r"<enc:([0-9a-fA-F]+)>")


def java_hash(s: str) -> int:
    h = 0
    for ch in s:
        h = (31 * h + ord(ch)) & 0xFFFFFFFF
    return h


HYP = {
    "java": lambda s: "%08x" % java_hash(s),
    "crc32": lambda s: "%08x" % (zlib.crc32(s.encode()) & 0xFFFFFFFF),
    "md5": lambda s: hashlib.md5(s.encode()).hexdigest()[:8],
    "sha1": lambda s: hashlib.sha1(s.encode()).hexdigest()[:8],
}

FORMS = {
    "n,K": lambda c, n, k: f"{n},{k}",
    "n:K": lambda c, n, k: f"{n}:{k}",
    "K": lambda c, n, k: f"{k}",
    "class:n:K": lambda c, n, k: f"{c}:{n}:{k}",
    "class,n,K": lambda c, n, k: f"{c},{n},{k}",
    "class#n#K": lambda c, n, k: f"{c}#{n}#{k}",
    "Kn": lambda c, n, k: f"{k}{n}",
    "nK": lambda c, n, k: f"{n}{k}",
    "Khex,n": lambda c, n, k: f"{k:x},{n}",
}


def main() -> None:
    ids = set()
    for p in sorted(SRC.rglob("*.java")):
        t = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" in t:
            ids.update(m.group(1).lower() for m in MARK.finditer(t))
    print(f"marker ids: {len(ids)}")

    rows = []
    for line in (ROOT / "tmp" / "zkm-orig.tsv").read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 6:
            rows.append((c[0], int(c[4]), int(c[5])))
    print(f"zkm rows: {len(rows)}")

    best = []
    for form_name, form in FORMS.items():
        for hyp_name, hyp in HYP.items():
            hit = 0
            example = None
            for cls, n, k in rows:
                s = form(cls, n, k)
                if hyp(s) in ids:
                    hit += 1
                    if example is None:
                        example = f"{hyp(s)} <- {form_name}({cls[:26]}, {n}, {k})"
            if hit:
                best.append((hit, form_name, hyp_name, example))
    best.sort(reverse=True)
    if not best:
        print("\nno (n, K) hash form matches any marker id")
    for hit, form_name, hyp_name, example in best[:12]:
        print(f"  {hit:4d}  {form_name:12s} {hyp_name:6s} {example}")

    print("\nsanity: rows whose plaintext looks readable")
    sane = 0
    for line in (ROOT / "tmp" / "zkm-orig.tsv").read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 8 or c[6] != "S":
            continue
        v = c[7]
        if v and re.fullmatch(r"[A-Za-z0-9 _.:%/\-+()<>\[\]{}#@$!?,'\"*&^~|;=`\\]+", v):
            sane += 1
    print(f"  readable rows: {sane}")


if __name__ == "__main__":
    main()
