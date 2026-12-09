"""Record the structuancy resolutions of the guide's no-source entries.

Reads tmp/gap-resolution.tsv and writes a section into DEOBF-LABELS.md. The wording keeps the
distinction the data forces: a resolved name is *structurally derived* (body/literal match plus the
rename table), and it can never be source-confirmed when the literal it rests on is an <enc:> marker.
"""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DOC = ROOT / "DEOBF-LABELS.md"
TSV = ROOT / "tmp" / "gap-resolution.tsv"
MARKER = "## Structurally derived resolutions"

AGREE = {
    "FontRendererImpl": "agrees with its AWT text-hint evidence",
    "RenderImpl": "agrees with its AWT text-hint evidence",
}


def main() -> None:
    rows = []
    for line in TSV.read_text(encoding="utf-8", errors="replace").splitlines()[1:]:
        c = line.split("\t")
        if len(c) >= 5:
            rows.append(c[:5])

    body = [
        "",
        MARKER,
        "",
        "These entries had no tree file under their runtime name. Each was resolved by chaining",
        "runtime class -> dist class (shared method bodies or literals) -> semantic name (rename table)",
        "-> tree file. Names obtained this way are **structurally derived**: they are not confirmed by",
        "the source, because the literal each reading rests on appears there as an `<enc:…>` marker.",
        "",
        "| runtime class | resolved tree class | verdict | note |",
        "|---|---|---|---|",
    ]
    resolved = 0
    for runtime, _dist, semantic, _path, verdict in rows:
        if verdict.startswith(("CONFIRMED", "PARTIAL", "UNCONFIRMED")) and semantic not in ("-",):
            resolved += 1
            note = AGREE.get(semantic, "structurally derived only")
            shown = semantic
        elif verdict.startswith("no tree file"):
            note = "chained, but no file under that semantic name"
            shown = semantic
        elif "rename table" in verdict:
            note = "no semantic name for it; identity stays open"
            shown = "(unresolved)"
        else:
            note = "unresolved"
            shown = "(unresolved)"
        body.append(f"| `{runtime}` | `{shown}` | {verdict.split(' [')[0]} | {note} |")

    if resolved == len(rows):
        closing = (f"Resolved to a tree file: **{resolved} of {len(rows)}**. None remain open; the "
                   "UNCONFIRMED rows rest on runtime strings that the source shows only as markers.")
    else:
        closing = (f"Resolved to a tree file: **{resolved} of {len(rows)}**. The rest keep their original "
                   "verdict of 'runtime evidence only', which is the honest state.")
    body += ["", closing, ""]

    text = DOC.read_text(encoding="utf-8")
    if MARKER in text:
        text = text.split(MARKER)[0].rstrip() + "\n" + "\n".join(body)
    else:
        text = text.rstrip() + "\n" + "\n".join(body)
    DOC.write_text(text, encoding="utf-8")
    print(f"rows recorded: {len(rows)}  resolved: {resolved}")


if __name__ == "__main__":
    main()
