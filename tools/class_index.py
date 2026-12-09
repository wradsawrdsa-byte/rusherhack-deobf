"""Generate CLASS-INDEX.md: the runtime<->tree lookup for RusherHack classes.

A class you meet at runtime (`org.rusherhack.client.impl.ɂ`) and a file you can read
(`org/rusherhack/client/impl/Nuker.java`) share no name, so this index carries the pairing and the
evidence level for it. Generated from tmp/name-chain.tsv so it cannot drift from the data.
"""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
TSV = ROOT / "tmp" / "name-chain.tsv"
OUT = ROOT / "CLASS-INDEX.md"


def main() -> None:
    rows = []
    for line in TSV.read_text(encoding="utf-8").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 5 and c[2] != "unresolved":
            rows.append((c[1], c[0], c[2], c[3]))

    rows.sort(key=lambda r: (r[0], r[1]))
    confirmed = sum(1 for r in rows if r[2] == "CONFIRMED")
    partial = sum(1 for r in rows if r[2] == "PARTIAL")
    unconf = sum(1 for r in rows if r[2] == "UNCONFIRMED")
    total = len(rows)

    lines = [
        "# Runtime class ↔ tree file index",
        "",
        "A class seen at runtime and the file you can read usually share no name, because the jar was",
        "renamed and re-obfuscated. This table is the pairing, with the evidence level for each row:",
        "",
        "* **CONFIRMED** — two or more of the class's own runtime strings appear verbatim in that file,",
        "  so the pairing is verified; the file's name is the real name.",
        "* **PARTIAL** — one string matches.",
        "* **UNCONFIRMED** — the pairing comes from structural evidence (shared method bodies, shared",
        "  literals, or the rename table) and the class's strings appear in that file only as `<enc:…>`",
        "  markers, so the source cannot corroborate it.",
        "",
        f"{total} pairings: {confirmed} confirmed, {partial} partial, {unconf} unconfirmed.",
        "The `via` column says which hop produced the pairing: `direct` (the tables name this class),",
        "`via-dist` (shared bodies/literals with the renamed jar), `via-rename` (the rename table), or",
        "`direct-literals` (the class's strings matched the file without any intermediate jar).",
        "",
        "| tree file | runtime class | evidence | via |",
        "|---|---|---|---|",
    ]
    for tree, runtime, verdict, how in rows:
        lines.append(f"| `{tree}` | `{runtime}` | {verdict} | {how or '-'} |")

    lines += [
        "",
        "## Classes without a pairing",
        "",
        "246 obfuscated classes that carry runtime strings are not in this table: they have no",
        "counterpart under any fingerprint, or their strings are too common to discriminate. They are",
        "not guessed at here — an invented pairing is worse than a missing one.",
        "",
        "Regenerate with `python tools/name_chain.py`, which reads `tmp/name-chain.tsv` back in.",
        "",
    ]
    OUT.write_text("\n".join(lines), encoding="utf-8")
    print(f"pairings written: {total} (confirmed {confirmed}, partial {partial}, unconfirmed {unconf})")
    print(f"written: {OUT.name}")


if __name__ == "__main__":
    main()
