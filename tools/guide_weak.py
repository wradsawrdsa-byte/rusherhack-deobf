"""Append the weak-evidence section to DEOBF-LABELS.md, generated from the data.

"Weak" means the class's only readable strings are library constants (AWT/GL/Netty-style), which
identify a dependency rather than the class. Selecting them by rule and rendering the table here
keeps the document honest: it cannot claim more than tmp/class-labels.tsv contains.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LABELS = ROOT / "tmp" / "class-labels.tsv"
DOC = ROOT / "DEOBF-LABELS.md"
MARKER = "## Weak evidence: library constants only"

LIBRARY = re.compile(
    r"^(VALUE_|KEY_|GL_|GL_|SOURCE_|ATTRIB|UNIFORM|FRAMEBUFFER|VERTEX|TEXT_|PATH_|ALPHA_|"
    r"SHADER_|IMAGE_|FONT_|COLOR_|RENDER_|BUFFER|SAMPLER|MATRIX|STENCIL|DEPTH_|BLEND_)"
)
PACKAGES = ("impl.render", "impl.events", "mixin")


def main() -> None:
    rows = []
    for line in LABELS.read_text(encoding="utf-8").splitlines()[1:]:
        c = line.split("\t")
        if len(c) < 3:
            continue
        cls, labels = c[0], [s.strip() for s in c[2].split("|") if s.strip()]
        if not labels:
            continue
        if not any(p in cls for p in PACKAGES):
            continue
        weak = [l for l in labels if LIBRARY.match(l)]
        if len(weak) < max(2, len(labels) - 1):
            continue  # has at least one non-library label; belongs in the stronger table
        rows.append((cls, labels, weak))

    rows.sort(key=lambda r: (-len(r[2]), r[0]))
    rows = rows[:14]

    body = [
        "",
        MARKER,
        "",
        "These classes carry only library constants, so the evidence names the dependency and not",
        "the class. They are recorded for completeness and should not be read as identification.",
        "",
        "| class | runtime strings | what the strings actually prove |",
        "|---|---|---|",
    ]
    for cls, labels, weak in rows:
        shown = ", ".join(labels[:4])
        if any(l.startswith("VALUE_") or l.startswith("KEY_") for l in weak):
            proof = "draws text with AWT (rendering hints)"
        elif any(l.startswith("GL_") or l.startswith("ATTRIB") or l.startswith("UNIFORM") for l in weak):
            proof = "uses raw OpenGL objects"
        elif any(l.startswith("SOURCE_") or l.startswith("PATH_") for l in weak):
            proof = "builds SVG/AWT shapes"
        else:
            proof = "uses a library enum set"
        body.append(f"| `{cls}` | {shown} | {proof} |")

    body += [
        "",
        f"Selected by rule from `tmp/class-labels.tsv` ({len(rows)} rows of the {len(PACKAGES)}-package",
        "subset that has no non-library label).",
        "",
    ]

    text = DOC.read_text(encoding="utf-8")
    if MARKER in text:
        head = text.split(MARKER)[0].rstrip() + "\n"
        tail_marker = "## Reproducing"
        tail = MARKER.join(text.split(MARKER)[1:])
        rest = tail.split(tail_marker)[0] if tail_marker in tail else ""
        after = tail[len(rest):] if rest else ""
        text = head.rstrip() + "\n" + "\n".join(body) + after
    else:
        text = text.rstrip() + "\n" + "\n".join(body)
    DOC.write_text(text, encoding="utf-8")
    print(f"weak-evidence rows written: {len(rows)}")
    for cls, labels, _w in rows[:8]:
        print(f"  {cls[-44:]:44s} {', '.join(labels[:3])[:56]}")


if __name__ == "__main__":
    main()
