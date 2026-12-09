"""Map <enc:ID> markers to the plaintexts the hooked accessors returned.

The hook logs (class, method, argument length, plaintext) for every accessor call from boot. A
marker in the same class and method, at the same position in call order, takes the plaintext the
hook recorded there. Only classes whose call count matches their marker count are trusted.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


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


def hook_calls(path: Path) -> dict[str, list[tuple[str, int, str]]]:
    out: dict[str, list[tuple[str, int, str]]] = defaultdict(list)
    for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
        if not line.startswith("RHH|"):
            continue
        c = line.split("|", 4)
        if len(c) < 5:
            continue
        try:
            arglen = int(c[3])
        except ValueError:
            arglen = -1
        out[c[1]].append((c[2], arglen, c[4]))
    return out


def markers() -> dict[str, list[str]]:
    out: dict[str, list[str]] = defaultdict(list)
    src = ROOT / "src" / "main" / "java"
    for p in src.rglob("*.java"):
        text = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        rel = str(p.relative_to(src).with_suffix("")).replace("\\", "/").replace("/", ".")
        out[rel] = re.findall(r"<enc:[0-9a-fA-F]+>", text)
    return out


def main() -> None:
    logs = sorted((ROOT / "tmp").glob("site-hook*.log"), key=lambda p: p.stat().st_mtime)
    if not logs:
        raise SystemExit("no hook log")
    log = logs[-1]
    calls = hook_calls(log)
    marks = markers()
    pair = pairs()

    total_calls = sum(len(v) for v in calls.values())
    print(f"log: {log.name}  classes={len(calls)}  calls={total_calls}")

    rows = []
    matched_classes = 0
    ambiguous = 0
    for dist, mk in marks.items():
        orig = pair.get(dist, dist)
        cand = calls.get(orig, [])
        if not cand:
            continue
        if len(cand) != len(mk):
            ambiguous += 1
            continue
        matched_classes += 1
        for marker, (method, arglen, text) in zip(mk, cand):
            rows.append((dist, method, marker, arglen, text))

    print(f"marker classes={len(marks)}  count-matched={matched_classes}  skipped={ambiguous}")
    print(f"markers mapped={len(rows)}")
    out = ROOT / "tmp" / "hook-map.tsv"
    with out.open("w", encoding="utf-8") as fh:
        fh.write("class\tmethod\tmarker\targLen\tplaintext\n")
        for r in rows:
            fh.write("\t".join(str(x) for x in r) + "\n")
    print(f"written: {out.relative_to(ROOT)}")
    for r in rows[:15]:
        print(f"  {r[0].split('.')[-1][:24]:24s} {r[2]:16s} {str(r[3]):>4s} {r[4][:44]!r}")


if __name__ == "__main__":
    main()
