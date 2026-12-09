"""Build the durable plaintext table from the live JVM dumps.

Live pool values are envelopes  token \\u0008 PLAINTEXT \\u0008 token  (ZKM table format), so the
useful text is the middle segment. This flattens every dump variant into one TSV:

    class <TAB> field <TAB> index <TAB> plaintext
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
TOKEN = re.compile(r"^[a-z0-9]{8,14}$")
OUT = ROOT / "tmp" / "live_plaintexts.tsv"

DUMP_FILES = ["live_dump.tsv", "live_force.tsv"]


def main() -> None:
    seen: set[tuple[str, str, str, str]] = set()
    rows: list[tuple[str, str, str, str]] = []
    envelope = 0
    total = 0

    for name in DUMP_FILES:
        f = ROOT / "tmp" / name
        if not f.exists():
            continue
        for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
            if line.startswith("#"):
                continue
            parts = line.split("\t")
            if parts[0] == "V":
                parts = parts[1:]
            if len(parts) < 4:
                continue
            cls, field, idx = parts[0], parts[1], parts[2]
            val = "\t".join(parts[3:])
            total += 1
            segs = val.split("\\u0008")
            if len(segs) > 1:
                envelope += 1
            for seg in segs:
                if not seg or TOKEN.match(seg) or len(seg) < 2:
                    continue
                if re.fullmatch(r"[\[\]L;/$]+", seg):
                    continue
                key = (cls, field, idx, seg)
                if key in seen:
                    continue
                seen.add(key)
                rows.append(key)

    rows.sort()
    OUT.write_text(
        "class\tfield\tindex\tplaintext\n"
        + "\n".join("\t".join(r) for r in rows)
        + "\n",
        encoding="utf-8",
    )

    classes = {r[0] for r in rows}
    english = [r[3] for r in rows if re.match(r"^[A-Za-z][A-Za-z0-9 ,.'%()/+:_-]{3,}$", r[3])]
    multiword = [r[3] for r in rows if len(r[3].split()) >= 2]
    print(f"dump rows read      : {total}")
    print(f"envelope values     : {envelope}")
    print(f"plaintext rows      : {len(rows)}")
    print(f"distinct classes    : {len(classes)}")
    print(f"english-looking     : {len(english)}")
    print(f"multi-word          : {len(multiword)}")
    print(f"written             : {OUT.relative_to(ROOT)}")
    print("\nsample multi-word:")
    for s in multiword[:12]:
        print("   " + s[:90])


if __name__ == "__main__":
    main()
