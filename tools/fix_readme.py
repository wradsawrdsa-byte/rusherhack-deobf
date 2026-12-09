"""Correct the README's claim that all tooling was removed.

The folder still carries the ZKM resolvers and the analysis material, and several documented
commands reference `tools/...` by that path, so the sentence is corrected rather than the tree
relocated. Idempotent: re-running it finds the corrected text and changes nothing.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
README = ROOT / "README.md"

OLD = re.compile(
    r"The reverse-engineering tooling, probe classes, logs and intermediate trees were removed;\s*"
    r"this\s*folder is only the readable source plus what it needs to resolve types\.",
    re.S,
)

NEW = (
    "The folder also carries the working material behind that reconstruction: `tools/` (the ZKM "
    "string resolvers, the live-JVM probes and the analysis scripts), `tmp/` (their intermediate "
    "tables -- decryptor site maps, class matches, live string dumps) and three documents -- "
    "`STATUS.md` (what was decoded and what is left), `DEOBF-LIVE.md` (the live decryption method) "
    "and `DEOBF-LABELS.md` (reading obfuscated classes from runtime evidence). `src/` itself is "
    "untouched by any of it; the tooling only reads it."
)


def main() -> None:
    text = README.read_text(encoding="utf-8", errors="replace")
    if NEW in text:
        print("already corrected")
        return
    new_text, n = OLD.subn(NEW, text)
    if n == 0:
        print("target sentence not found -- README left unchanged")
        return
    README.write_text(new_text, encoding="utf-8")
    print(f"replaced {n} sentence(s)")


if __name__ == "__main__":
    main()
