"""Check each reading in DEOBF-LABELS.md against the decompiled code.

A runtime label is evidence about a class; the class's own source is evidence about itself. Where a
label token also appears literally in the source, the two agree. This records that agreement instead
of leaving the readings as unverified inference:

  CONFIRMED    two or more distinctive label tokens occur in the source
  PARTIAL      one does
  UNCONFIRMED  none does -- the reading rests on the runtime table alone
  NO SOURCE    the class has no file in the tree
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
DOC = ROOT / "DEOBF-LABELS.md"
LABELS = ROOT / "tmp" / "class-labels.tsv"
MARKER = "## Cross-check against the decompiled code"

GENERIC = {"INSTANCE", "DEFAULT", "STATIC", "NONE", "TRUE", "FALSE", "MODE", "TYPE", "ACTIVE"}


def load_labels() -> dict[str, list[str]]:
    out = {}
    for line in LABELS.read_text(encoding="utf-8").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 3:
            out[c[0]] = [s.strip() for s in c[2].split("|") if s.strip()]
    return out


def strong_entries(text: str) -> list[str]:
    """class names from the strong table (between the first table and the next heading)"""
    out = []
    for line in text.splitlines():
        m = re.match(r"^\| `([^`]+)` \|", line)
        if m and "<enc" not in m.group(1):
            out.append(m.group(1))
    return out


def code_facts(path: Path, tokens: list[str]) -> tuple[str, list[str]]:
    text = path.read_text(encoding="utf-8", errors="replace")
    found = [t for t in tokens if t not in GENERIC and re.search(rf"\b{re.escape(t)}\b", text)]
    kind = "enum" if re.search(r"\benum\s+\w+", text) else (
        "interface" if re.search(r"\binterface\s+\w+", text) else "class")
    return kind, found


def main() -> None:
    text = DOC.read_text(encoding="utf-8")
    classes = strong_entries(text)
    labels = load_labels()

    rows = []
    for cls in classes:
        rel = cls.replace(".", "/") + ".java"
        path = SRC / rel
        if not path.exists():
            rows.append((cls, "NO SOURCE", "", ""))
            continue
        tokens = labels.get(cls, [])
        kind, found = code_facts(path, tokens)
        if len(found) >= 2:
            verdict = "CONFIRMED"
        elif len(found) == 1:
            verdict = "PARTIAL"
        else:
            verdict = "UNCONFIRMED"
        rows.append((cls, verdict, kind, ", ".join(found[:4])))

    counts = {}
    for _c, v, _k, _f in rows:
        counts[v] = counts.get(v, 0) + 1
    print(f"entries checked: {len(rows)}")
    for v in ("CONFIRMED", "PARTIAL", "UNCONFIRMED", "NO SOURCE"):
        print(f"  {v:12s} {counts.get(v, 0)}")
    print()
    for cls, v, kind, found in rows:
        print(f"  {v:12s} {cls[-42:]:42s} {kind:9s} {found[:46]}")

    body = [
        "",
        MARKER,
        "",
        "Each reading above is checked against its own source file: a verdict of CONFIRMED means two",
        "or more distinctive label tokens also occur literally in the decompiled code, PARTIAL means",
        "one does, UNCONFIRMED means the reading rests on the runtime table alone.",
        "",
        "| class | verdict | declaration | tokens found in source |",
        "|---|---|---|---|",
    ]
    for cls, v, kind, found in rows:
        body.append(f"| `{cls}` | {v} | {kind or '-'} | {found or '-'} |")
    body.append("")
    body.append(f"Counts: {', '.join(f'{k} {counts.get(k, 0)}' for k in ('CONFIRMED', 'PARTIAL', 'UNCONFIRMED', 'NO SOURCE'))}.")
    body.append("")

    if MARKER in text:
        text = text.split(MARKER)[0].rstrip() + "\n" + "\n".join(body)
    else:
        text = text.rstrip() + "\n" + "\n".join(body)
    DOC.write_text(text, encoding="utf-8")
    print(f"\nappended to {DOC.name}")


if __name__ == "__main__":
    main()
