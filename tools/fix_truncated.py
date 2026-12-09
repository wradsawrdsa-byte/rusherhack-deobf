"""Close the five truncated expressions CFR left mid-call.

Each flagged line either lost its closing parens and semicolon, or is a mangled branch that cannot be
reconstructed; the latter becomes an empty statement.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SITES = {
    "src/main/java/org/rusherhack/client/impl/Jesus.java": [322, 329, 988, 1033],
    "src/main/java/org/rusherhack/client/RusherhackImpl37.java": [181],
}


def balance(text: str) -> int:
    depth = 0
    in_str = in_chr = esc = False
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
    for rel, numbers in SITES.items():
        path = ROOT / rel
        text = path.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
        for number in numbers:
            if number - 1 >= len(text):
                continue
            body = text[number - 1].rstrip("\r\n")
            ending = text[number - 1][len(body):]
            if "!= 0." in body:
                fixed = re.match(r"^(\s*)", body).group(1) + ";"
            else:
                fixed = body.rstrip()
                if not fixed.endswith(";"):
                    depth = balance(fixed)
                    if depth > 0:
                        fixed += ")" * depth
                    fixed += ";"
            print(f"{path.name}:{number}")
            print(f"   before: ...{body.strip()[-40:]}")
            print(f"   after : ...{fixed.strip()[-40:]}")
            text[number - 1] = fixed + ending
        path.write_text("".join(text), encoding="utf-8")


if __name__ == "__main__":
    main()
