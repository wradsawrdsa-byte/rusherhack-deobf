"""How much of the marker set the hook has actually observed."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def main() -> None:
    logs = sorted((ROOT / "tmp").glob("hook-launch*.log"), key=lambda p: p.stat().st_mtime)
    if not logs:
        raise SystemExit("no hook log")
    log = logs[-1]
    seen: set[str] = set()
    calls = 0
    with log.open("r", encoding="utf-8", errors="replace") as fh:
        for line in fh:
            at = line.find("RHH|")
            if at < 0:
                continue
            c = line[at:].split("|", 2)
            if len(c) >= 3:
                seen.add(c[1])
                calls += 1

    pair: dict[str, str] = {}
    for name in ("pool-match.tsv", "body-match.tsv"):
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
            c = line.split("\t")
            if len(c) >= 2:
                pair.setdefault(c[0], c[1])

    markers: dict[str, int] = {}
    src = ROOT / "src" / "main" / "java"
    for p in src.rglob("*.java"):
        text = p.read_text(encoding="utf-8", errors="replace")
        if "<enc:" not in text:
            continue
        rel = str(p.relative_to(src).with_suffix("")).replace("\\", "/").replace("/", ".")
        markers[rel] = len(re.findall(r"<enc:[0-9a-fA-F]+>", text))

    hit = [d for d in markers if pair.get(d, d) in seen]
    print(f"log: {log.name}  calls={calls}  classes seen={len(seen)}")
    print(f"marker classes={len(markers)}  seen by hook={len(hit)}  markers in them={sum(markers[d] for d in hit)}")
    for d in sorted(hit, key=lambda x: -markers[x])[:10]:
        print(f"  {d.split('.')[-1][:26]:26s} {markers[d]:3d}")
    missing = sorted((d for d in markers if d not in hit), key=lambda x: -markers[x])[:6]
    print("largest unseen marker classes:")
    for d in missing:
        print(f"  {d.split('.')[-1][:26]:26s} {markers[d]:3d}")


if __name__ == "__main__":
    main()
