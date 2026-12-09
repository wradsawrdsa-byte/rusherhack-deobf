"""Accumulate every (ciphertext, plaintext) pair the hook has observed into one table.

The hook now logs the accessor argument, so each call yields a ciphertext -> plaintext pair. They
are keyed by ciphertext: one ciphertext can decrypt to one string, while the same string may appear
under several ciphertexts (ids are per occurrence), so ciphertext is the stable key.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "tmp" / "runtime-pairs.tsv"


def main() -> None:
    known: dict[str, str] = {}
    if OUT.exists():
        for line in OUT.read_text(encoding="utf-8", errors="replace").splitlines():
            parts = line.split("\t")
            if len(parts) >= 2:
                known[parts[0]] = parts[1]

    logs = sorted((ROOT / "tmp").glob("hook-launch*.log"))
    add = 0
    for log in logs:
        with log.open("r", encoding="utf-8", errors="replace") as fh:
            for line in fh:
                i = line.find("RHH|")
                if i < 0:
                    continue
                parts = line[i + 4:].rstrip("\r\n").split("|")
                if len(parts) < 6:
                    continue
                arg, text = parts[4], "|".join(parts[5:])
                if not arg or not text or text == "null":
                    continue
                if arg not in known:
                    known[arg] = text
                    add += 1

    OUT.parent.mkdir(exist_ok=True)
    with OUT.open("w", encoding="utf-8") as fh:
        for arg, text in sorted(known.items()):
            fh.write(f"{arg}\t{text}\n")
    print(f"logs read: {len(logs)}  pairs stored: {len(known)}  new: {add}")

    marker_ids = set()
    for path in (ROOT / "src" / "main" / "java").rglob("*.java"):
        marker_ids.update(re.findall(r"<enc:([0-9a-fA-F]+)>",
                                     path.read_text(encoding="utf-8", errors="replace")))
    print(f"markers still in tree: {len(marker_ids)}")


if __name__ == "__main__":
    main()
