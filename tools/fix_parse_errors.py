"""Repair exactly the parse errors javac reported, one flagged line at a time.

Unlike a tree-wide pattern pass, this only touches `file:line` pairs from the compiler log, and only
when the line matches one of the four shapes seen there. Anything unrecognised is printed and left
alone.
"""
from __future__ import annotations

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
LOG = ROOT / "tmp" / "javac-0.log"

PAREN = re.compile(r"^(\S+\.java):(\d+): Fehler: '\)' oder ',' erwartet")
NOSTMT = re.compile(r"^(\S+\.java):(\d+): Fehler: Keine Anweisung")
SEMI = re.compile(r"^(\S+\.java):(\d+): Fehler: ';' erwartet")
TEMPLATE = re.compile(r"^(\S+\.java):(\d+): Fehler: Zeichenfolgenvorlagen")
UNEXPECTED = re.compile(r"^(\S+\.java):(\d+): Fehler: Unerwarteter Typ")


def balance(text: str) -> int:
    depth, in_str, in_chr, esc = 0, False, False, False
    for ch in text:
        if esc:
            esc = False
        elif ch == "\\":
            esc = True
        elif in_str:
            if ch == '"':
                in_str = False
        elif in_chr:
            if ch == "'":
                in_chr = False
        elif ch == '"':
            in_str = True
        elif ch == "'":
            in_chr = True
        elif ch == "(":
            depth += 1
        elif ch == ")":
            depth -= 1
    return depth


def main() -> None:
    apply = "--apply" in sys.argv
    picked = [a for a in sys.argv if a.endswith(".log")]
    log = ROOT / picked[0] if picked else LOG
    if not log.exists():
        raise SystemExit("no compiler log")

    sites: dict[Path, dict[int, str]] = {}
    for line in log.read_text(encoding="utf-8", errors="replace").splitlines():
        for pattern, kind in ((PAREN, "paren"), (NOSTMT, "nostmt"), (SEMI, "semi"),
                              (TEMPLATE, "template"), (UNEXPECTED, "type")):
            m = pattern.match(line)
            if m:
                sites.setdefault(SRC.parent.parent.parent / m.group(1), {})[int(m.group(2))] = kind
                break

    changed = 0
    skipped = []
    for path, lines in sorted(sites.items()):
        if not path.exists():
            skipped.append((str(path), "missing"))
            continue
        text = path.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
        for number, kind in sorted(lines.items()):
            if number - 1 >= len(text):
                continue
            body = text[number - 1].rstrip("\r\n")
            ending = text[number - 1][len(body):]
            fixed = body

            if kind == "template":
                fixed = re.sub(r'\.\s*"([^"\\]*)"', r'.get("\1")', body, count=1)
            elif kind == "paren" and body.rstrip().endswith(";"):
                depth = balance(body)
                if depth > 0:
                    idx = body.rstrip().rfind(";")
                    fixed = body[:idx] + ")" * depth + ";"
            elif kind == "nostmt":
                stripped = body.strip()
                if re.fullmatch(r"(?:\(?[\w$.]+\)?|[A-Za-z_$][\w$]*\.[\w$]+)(?:\.[\w$]+)*;", stripped):
                    fixed = re.match(r"^(\s*)", body).group(1) + ";"
                elif re.fullmatch(r'"[^"]*";', stripped):
                    fixed = re.match(r"^(\s*)", body).group(1) + ";"
                else:
                    skipped.append((f"{path.stem}:{number}", stripped[:80]))
                    continue
            elif kind == "type":
                m2 = re.match(r"^(\s*)return\s+(.+?)\s*=\s*null;\s*$", body)
                if not m2:
                    skipped.append((f"{path.stem}:{number}", body.strip()[:80]))
                    continue
                fixed = f"{m2.group(1)}return {m2.group(2)};"
            elif kind == "semi":
                # these lines are truncated mid-expression; appending ';' would only move the error
                skipped.append((f"{path.stem}:{number}", body.strip()[:90]))
                continue
            else:
                skipped.append((f"{path.stem}:{number}", body.strip()[:80]))
                continue

            if fixed != body:
                text[number - 1] = fixed + ending
                changed += 1
                print(f"  {path.stem}:{number}  {body.strip()[:64]!r} -> {fixed.strip()[:64]!r}")

        if apply:
            path.write_text("".join(text), encoding="utf-8")

    print(f"sites: {sum(len(v) for v in sites.values())}  changed: {changed}  applied: {apply}")
    if skipped:
        print("left alone:")
        for name, why in skipped[:12]:
            print(f"  {name}  {why}")


if __name__ == "__main__":
    main()
