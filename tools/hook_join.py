"""Join the hooked accessor results to markers by (class, method, call order).

Hook output: RHH|<class>|<method>|<argLen>|<plaintext>
Marker rows: distClass, distMethod, origClass, origMethod, ordinal, marker

A marker takes the plaintext of the call at the same ordinal in the same method. Repeated calls
(loops) shift ordinals, so only agreement in count is trusted, and text quality is reported so the
result can be judged rather than assumed.
"""
from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def hook_calls() -> dict[tuple[str, str], list[str]]:
    calls: dict[tuple[str, str], list[str]] = defaultdict(list)
    logs = sorted((ROOT / "tmp").glob("hook-launch*.log"), key=lambda p: p.stat().st_mtime)
    if not logs:
        raise SystemExit("no hook log")
    print(f"reading: {logs[-1].name}")
    with logs[-1].open("r", encoding="utf-8", errors="replace") as fh:
        for line in fh:
            # the game prefixes every stdout write, so find the marker anywhere in the line
            at = line.find("RHH|")
            if at < 0:
                continue
            c = line[at:].rstrip("\n").split("|", 4)
            if len(c) < 5:
                continue
            calls[(c[1], c[2])].append(c[4])
    return calls


def main() -> None:
    calls = hook_calls()
    rows = (ROOT / "tmp" / "hook-pairs.tsv").read_text(encoding="utf-8").splitlines()[1:]
    print(f"hook call sites: {len(calls)}  calls: {sum(len(v) for v in calls.values())}")
    print("top classes by calls:")
    for k, v in sorted(calls.items(), key=lambda kv: -len(kv[1]))[:5]:
        print(f"  {len(v):5d}  {k[0].split('.')[-1]}.{k[1]}")

    out = []
    missing = 0
    for line in rows:
        c = line.split("\t")
        if len(c) < 6:
            continue
        dist, dmethod, ocls, omethod, ordinal, marker = c
        got = calls.get((ocls, omethod), [])
        idx = int(ordinal)
        if idx >= len(got):
            missing += 1
            continue
        out.append((dist, marker, got[idx]))

    good = [r for r in out if re.search(r"[A-Za-z]{2,}", r[2] or "") and len(r[2]) >= 2]
    print(f"rows: {len(rows)}  joined: {len(out)}  text-like: {len(good)}  unjoined: {missing}")

    path = ROOT / "tmp" / "hook-markers.tsv"
    with path.open("w", encoding="utf-8") as fh:
        fh.write("class\tmarker\tplaintext\n")
        for r in out:
            fh.write("\t".join(r) + "\n")
    print(f"written: {path.relative_to(ROOT)}")
    for r in good[:20]:
        print(f"  {r[0].split('.')[-1][:26]:26s} {r[1]:16s} {r[2][:48]!r}")


if __name__ == "__main__":
    main()
