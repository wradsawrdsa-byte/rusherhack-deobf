"""Bridge v2: wider class matching and class-level pairing.

v1 matched on method+field descriptors and paired strictly inside one method. Two relaxations:

* signature on method descriptors only -- a renamed jar can differ in field layout while keeping
  its code shape;
* when a class's markers and sites do not line up method by method, pair the whole class in
  class-file order instead, which is still order-preserving evidence.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PRINTABLE = re.compile(r"^[\x20-\x7e]+$")
WORDS = re.compile(r"^[A-Za-z][A-Za-z0-9'(),.:;%\-]*(?: [A-Za-z0-9'(),.:;%\-]+){1,}$")
KEYLIKE = re.compile(r"^[a-z][a-z0-9_.]{3,}$")
CAPS = re.compile(r"^[A-Z][A-Z0-9_]{2,}$")


def gate(text: str) -> bool:
    if not text or len(text) < 2 or len(text) > 200 or not PRINTABLE.match(text):
        return False
    if sum(c.isalpha() for c in text) < 0.4 * len(text):
        return False
    return bool(WORDS.match(text) or KEYLIKE.match(text) or CAPS.match(text))


def desc_of(mf: str) -> str:
    s = mf.split("#")[0]
    i = s.find("(")
    return s[i:] if i >= 0 else s


def load_sigs(path: Path) -> dict[str, tuple[str, str]]:
    """class -> (full signature, method-only signature)"""
    full, methods = {}, {}
    if not path.exists():
        return {}
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 4:
            full[c[0]] = c[1]
    return full


def load_sig_methods(path: Path) -> dict[str, str]:
    """class -> md5 of sorted method descriptors, recomputed from the class's own rows"""
    out = {}
    if not path.exists():
        return out
    import hashlib
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 4:
            out[c[0]] = hashlib.md5(f"{c[2]}:{c[3]}".encode()).hexdigest()[:12]
    return out


def load_dist(path: Path):
    per_class = defaultdict(lambda: {"M": [], "S": []})
    per_method = defaultdict(lambda: {"M": [], "S": []})
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 7:
            continue
        if c[3] == "SITE":
            item = (int(c[4]), int(c[5]))
            per_class[c[0]]["S"].append(item)
            per_method[(c[0], desc_of(c[1]))]["S"].append(item)
        else:
            per_class[c[0]]["M"].append(c[6])
            per_method[(c[0], desc_of(c[1]))]["M"].append(c[6])
    return per_class, per_method


def load_orig(path: Path):
    per_class = defaultdict(list)
    per_method = defaultdict(list)
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 7:
            continue
        try:
            n = int(c[1])
        except ValueError:
            continue
        per_class[c[0]].append(n)
        per_method[(c[0], desc_of(c[6]))].append(n)
    return per_class, per_method


def load_live(path: Path) -> dict[tuple[str, int], str]:
    out = {}
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("H\t"):
            continue
        c = line.split("\t")
        if len(c) >= 8:
            try:
                out[(c[1], int(c[2]))] = "\t".join(c[7:])
            except ValueError:
                continue
    return out


def main() -> None:
    dist_full = load_sigs(ROOT / "tmp" / "sig-dist.tsv")
    orig_full = load_sigs(ROOT / "tmp" / "sig-orig.tsv")
    dist_m = load_sig_methods(ROOT / "tmp" / "sig-dist.tsv")
    orig_m = load_sig_methods(ROOT / "tmp" / "sig-orig.tsv")
    dist_cls, dist_mth = load_dist(ROOT / "tmp" / "enc-sites.tsv")
    orig_cls, orig_mth = load_orig(ROOT / "tmp" / "c-sites.tsv")
    live = load_live(ROOT / "tmp" / "live_exact2.tsv")

    matched: dict[str, str] = {}
    for table_d, table_o, tag in ((dist_full, orig_full, "full"), (dist_m, orig_m, "methods")):
        idx = defaultdict(list)
        for cls, sig in table_o.items():
            idx[sig].append(cls)
        for cls, sig in table_d.items():
            if cls in matched:
                continue
            cands = idx.get(sig, [])
            if len(cands) == 1:
                matched[cls] = cands[0]
        print(f"after {tag} signature: matched {len(matched)}")

    tally = defaultdict(int)
    accepted = []
    samples = defaultdict(list)

    for dcls, payload in dist_cls.items():
        marks = payload["M"]
        if not marks:
            continue
        ocls = matched.get(dcls)
        if ocls is None:
            tally["class-unmatched"] += len(marks)
            continue

        # prefer per-method pairing, then whole-class order
        pairs = []
        found = False
        for (cls, mdesc), mp in dist_mth.items():
            if cls != dcls or not mp["M"]:
                continue
            sites = mp["S"] or [(n, 0) for n in orig_mth.get((ocls, mdesc), [])]
            if len(sites) == len(mp["M"]):
                pairs.extend(zip(mp["M"], sites))
                found = True
        if not found:
            sites = payload["S"] or [(n, 0) for n in orig_cls.get(ocls, [])]
            if len(sites) != len(marks):
                tally["count-mismatch"] += len(marks)
                continue
            pairs = list(zip(marks, sites))

        for mark, (n, _k) in pairs:
            text = live.get((ocls, n))
            if text is None:
                tally["no-live"] += 1
                continue
            if not gate(text):
                tally["gated-out"] += 1
                continue
            tally["accepted"] += 1
            accepted.append((dcls, mark, ocls, n, text))
            if len(samples[dcls]) < 4:
                samples[dcls].append(f"{mark} -> {text[:60]!r}")

    print("\n--- bridge v2 ---")
    for k in ("accepted", "gated-out", "no-live", "count-mismatch", "class-unmatched"):
        print(f"  {k:16s} {tally[k]}")

    print("\nsamples:")
    for cls in list(samples)[:10]:
        print(f"  {cls.split('.')[-1]}")
        for s in samples[cls]:
            print(f"     {s}")

    out = ROOT / "tmp" / "bridge2.tsv"
    out.write_text(
        "distClass\tmarker\torigClass\tn\tplaintext\n"
        + "\n".join("\t".join(map(str, r)) for r in accepted) + "\n",
        encoding="utf-8",
    )
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(accepted)}")


if __name__ == "__main__":
    main()
