"""Join hook output to markers, tolerating both hook line formats.

Old: RHH|callerClass|callerMethod|argLen|text
New: RHH|callerClass|callerMethod|argLen|arg|text

Pairs come from tmp/hook-pairs.tsv (distClass, distMethod, origClass, origMethod, ordinal, marker);
the ordinal is counted per (class, method) in first-seen order, matching how the accessor call sites
appear in the class file.
"""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def load_pairs() -> dict[tuple[str, str, int], str]:
    pairs: dict[tuple[str, str, int], str] = {}
    f = ROOT / "tmp" / "hook-pairs.tsv"
    if not f.exists():
        return pairs
    for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
        parts = line.split("\t")
        if len(parts) < 6:
            continue
        cls, method, _, _, ordinal, marker = parts[:6]
        method = method.split("(")[0]  # the table carries descriptors, the hook logs bare names
        try:
            pairs[(cls, method, int(ordinal))] = marker
        except ValueError:
            continue
    return pairs


def newest_log() -> Path | None:
    logs = sorted((ROOT / "tmp").glob("hook-launch*.log"), key=lambda p: p.stat().st_mtime)
    return logs[-1] if logs else None


def main() -> None:
    pairs = load_pairs()
    log = newest_log()
    if log is None:
        raise SystemExit("no hook log found")
    print(f"reading: {log.name}  pairs: {len(pairs)}")

    seen: dict[tuple[str, str], set[str]] = {}
    joined: dict[str, str] = {}
    stats = {"lines": 0, "old_format": 0, "new_format": 0}

    with log.open("r", encoding="utf-8", errors="replace") as fh:
        for line in fh:
            i = line.find("RHH|")
            if i < 0:
                continue
            parts = line[i + 4:].rstrip("\r\n").split("|")
            if len(parts) >= 5 and parts[2].isdigit() and len(parts[3]) == int(parts[2]):
                # new: class|method|argLen|arg|text  (argLen proves the arg column)
                cls, method, text = parts[0], parts[1], "|".join(parts[4:])
                stats["new_format"] += 1
            elif len(parts) >= 4:
                cls, method, text = parts[0], parts[1], "|".join(parts[3:])
                stats["old_format"] += 1
            else:
                continue
            stats["lines"] += 1
            if not text or text == "null":
                continue
            key = (cls, method)
            bucket = seen.setdefault(key, set())
            if text in bucket:
                continue  # the same call site firing repeatedly is not a new ordinal
            ordinal = len(bucket)
            bucket.add(text)
            marker = pairs.get((cls, method, ordinal))
            if marker and marker not in joined:
                joined[marker] = text

    print(f"lines: {stats['lines']} (old={stats['old_format']} new={stats['new_format']})")
    print(f"joined markers: {len(joined)}")

    out = ROOT / "tmp" / "hook-markers.tsv"
    with out.open("w", encoding="utf-8") as fh:
        for marker, text in sorted(joined.items()):
            fh.write(f"unknown\t{marker}\t{text}\n")
    print(f"written: {out}")


if __name__ == "__main__":
    main()
