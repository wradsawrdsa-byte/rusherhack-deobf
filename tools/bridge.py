"""Bridge the dist jar's markers to the original jar's sites.

Markers exist only in the dist jar, where identifiers are renamed; the plaintexts only exist for
the original jar's decryptor sites. This matches a dist class to its original by structural
signature (method/field descriptors, no names), then matches methods by descriptor, and finally
pairs a method's markers with that method's sites in order.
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


def desc_of(method_field: str) -> str:
    """'a(Ljava/lang/String;)V#3' -> '(Ljava/lang/String;)V'"""
    s = method_field.split("#")[0]
    i = s.find("(")
    return s[i:] if i >= 0 else s


def load_sigs(path: Path) -> dict[str, str]:
    out = {}
    if not path.exists():
        return out
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) >= 2 and c[0]:
            out[c[0]] = c[1]
    return out


def load_dist(path: Path) -> dict[tuple[str, str], dict[str, list]]:
    out: dict[tuple[str, str], dict[str, list]] = defaultdict(lambda: {"M": [], "S": []})
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 7:
            continue
        key = (c[0], desc_of(c[1]))
        if c[3] == "SITE":
            out[key]["S"].append((int(c[4]), int(c[5])))
        else:
            out[key]["M"].append(c[6])
    return out


def load_orig_sites(path: Path) -> dict[tuple[str, str], list[int]]:
    """(class, descriptor) -> [n] in bytecode order"""
    out: dict[tuple[str, str], list[tuple[int, int]]] = defaultdict(list)
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        c = line.split("\t")
        if len(c) < 7:
            continue
        try:
            out[(c[0], desc_of(c[6]))].append((int(c[2]), int(c[1])))
        except ValueError:
            continue
    return {k: [n for _ord, n in sorted(v)] for k, v in out.items()}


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
    dist_sig = load_sigs(ROOT / "tmp" / "sig-dist.tsv")
    orig_sig = load_sigs(ROOT / "tmp" / "sig-orig.tsv")
    dist = load_dist(ROOT / "tmp" / "enc-sites.tsv")
    orig = load_orig_sites(ROOT / "tmp" / "c-sites.tsv")
    live = load_live(ROOT / "tmp" / "live_exact2.tsv")

    by_sig: dict[str, list[str]] = defaultdict(list)
    for cls, sig in orig_sig.items():
        by_sig[sig].append(cls)

    matched = {}
    ambiguous = 0
    for cls, sig in dist_sig.items():
        cands = by_sig.get(sig, [])
        if len(cands) == 1:
            matched[cls] = cands[0]
        elif len(cands) > 1:
            ambiguous += 1

    print(f"dist classes {len(dist_sig)}  original classes {len(orig_sig)}")
    print(f"matched 1:1 {len(matched)}   ambiguous {ambiguous}")

    tally = defaultdict(int)
    accepted = []
    samples = defaultdict(list)

    for (dcls, mdesc), payload in dist.items():
        marks = payload["M"]
        if not marks:
            continue
        ocls = matched.get(dcls)
        if ocls is None:
            tally["class-unmatched"] += len(marks)
            continue
        sites = payload["S"] or [(n, 0) for n in orig.get((ocls, mdesc), [])]
        if len(sites) != len(marks):
            tally["count-mismatch"] += len(marks)
            continue
        for mark, (n, _k) in zip(marks, sites):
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

    print("\n--- bridge ---")
    for k in ("accepted", "gated-out", "no-live", "count-mismatch", "class-unmatched"):
        print(f"  {k:16s} {tally[k]}")

    print("\nsamples:")
    for cls in list(samples)[:8]:
        print(f"  {cls.split('.')[-1]}")
        for s in samples[cls]:
            print(f"     {s}")

    out = ROOT / "tmp" / "bridge.tsv"
    out.write_text(
        "distClass\tmarker\torigClass\tn\tplaintext\n"
        + "\n".join("\t".join(map(str, r)) for r in accepted) + "\n",
        encoding="utf-8",
    )
    print(f"\nwritten: {out.relative_to(ROOT)} rows={len(accepted)}")


if __name__ == "__main__":
    main()
