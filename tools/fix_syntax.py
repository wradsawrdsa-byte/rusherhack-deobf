"""Repair the CFR artifacts that stop the tree from parsing.

Five shapes, all mechanical, all reported by javac's parse stage:

1. `X.c("s", (Object)o, (long)1, (long)l;`      -- a closing paren was dropped before `;`
2. `windowContent4.parent;`                     -- a field access emitted as a statement
3. `jsonElement.getAsJsonObject()."name";`      -- a call whose method name CFR could not resolve;
                                                   javac reads `."` as a string template
4. `(callSite3 + (3 & 5)).colorMode;`           -- same as 2, expression form
5. `(2 & 5) != 0.unfocus();`                    -- mangled branch

Shapes 2, 4 and 5 become an empty statement (they are no-op remnants of a dropped assignment), and 3
becomes `get("name")`, which is what the Gson call around it requires. Every changed line is
recorded so the repair is auditable.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
LOG = ROOT / "tmp" / "syntax-repairs.log"

FIELD_STMT = re.compile(r"^(\s*)(?:[A-Za-z_$][\w$]*|\"[^\"]*\")[^;{}]*\.[A-Za-z_$][\w$]*;\s*$")
MEMBER_STMT = re.compile(r"^(\s*)\([^;{}]*\)\.[A-Za-z_$][\w$]*;\s*$")
MANGLE = re.compile(r"^(\s*)\(\d+ & \d+\) != 0\.[A-Za-z_$][\w$]*\(\);\s*$")
DOT_STRING = re.compile(r"\.\s*\"([^\"\\]*)\"")


def paren_balance(text: str) -> int:
    """( minus ), ignoring string and char literals"""
    depth = 0
    in_str = False
    in_chr = False
    escaped = False
    for ch in text:
        if escaped:
            escaped = False
        elif ch == "\\":
            escaped = True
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
    repairs = []
    for path in sorted(SRC.rglob("*.java")):
        lines = path.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
        changed = False
        out = []
        for i, line in enumerate(lines, 1):
            body = line.rstrip("\r\n")
            ending = line[len(body):]
            fixed = body

            if MANGLE.match(fixed):
                fixed = re.match(r"^(\s*)", fixed).group(1) + ";"
                repairs.append((path.stem, i, "mangled branch -> empty statement"))
            elif FIELD_STMT.match(fixed) or MEMBER_STMT.match(fixed):
                if not re.search(r"\b(return|break|continue|throw|if|for|while|new)\b", fixed):
                    fixed = re.match(r"^(\s*)", fixed).group(1) + ";"
                    repairs.append((path.stem, i, "statement-only access -> empty statement"))

            if DOT_STRING.search(fixed) and not re.search(r'\.\s*"[^"]*"\s*[+,)]', fixed):
                before = fixed
                fixed = DOT_STRING.sub(lambda m: f'.get("{m.group(1)}")', fixed, count=1)
                if fixed != before:
                    repairs.append((path.stem, i, "unresolved member -> .get(name)"))

            stripped = fixed.rstrip()
            if stripped.endswith(";") and not stripped.endswith(");") is False:
                pass
            if fixed.rstrip().endswith(";"):
                depth = paren_balance(fixed)
                if depth > 0:
                    idx = fixed.rstrip().rfind(";")
                    fixed = fixed[:idx] + ")" * depth + ";"
                    repairs.append((path.stem, i, f"added {depth} closing paren(s)"))

            if fixed != body:
                changed = True
            out.append(fixed + ending)

        if changed:
            path.write_text("".join(out), encoding="utf-8")

    LOG.parent.mkdir(exist_ok=True)
    with LOG.open("w", encoding="utf-8") as fh:
        for name, line, what in repairs:
            fh.write(f"{name}:{line}\t{what}\n")
    print(f"files repaired: {len({r[0] for r in repairs})}  lines: {len(repairs)}")
    for name, line, what in repairs[:12]:
        print(f"  {name}:{line}  {what}")


if __name__ == "__main__":
    main()
