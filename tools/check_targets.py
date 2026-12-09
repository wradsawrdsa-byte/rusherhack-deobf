"""Do the resolved targets already carry readable names?

If every confirmed row points at a file whose stem is already an ordinary identifier, then the
recovered "module names" are the tree's own filenames and there is nothing to rename -- the value is
the runtime-to-tree mapping, not a rename.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"
READABLE = re.compile(r"^[A-Za-z][A-Za-z0-9_]*(\$[A-Za-z0-9_]+)?$")


def main() -> None:
    rows = [l.split("\t") for l in
            (ROOT / "tmp" / "name-chain.tsv").read_text(encoding="utf-8").splitlines()[1:] if l.strip()]
    resolved = [r for r in rows if len(r) > 2 and r[2] != "unresolved"]
    exist = sum(1 for r in resolved if (SRC / r[1]).exists())
    readable = [r for r in resolved if READABLE.match(Path(r[1]).stem)]
    obf = [r for r in resolved if not READABLE.match(Path(r[1]).stem)]

    print(f"resolved rows             : {len(resolved)}")
    print(f"target files exist        : {exist}")
    print(f"targets already readable  : {len(readable)}")
    print(f"targets still obfuscated  : {len(obf)}")

    if obf:
        print("\nsample targets still obfuscated:")
        for r in obf[:8]:
            print(f"   {r[0][-26:]:26s} -> {r[1]}")

    print("\nspot check of recovered module files:")
    for m in ("Nuker", "AutoMine", "Colors", "AutoDisconnect", "AutoCrystal", "Aura", "Scaffold", "ESP"):
        p = SRC / "org/rusherhack/client/impl" / f"{m}.java"
        print(f"  {m:16s} {'exists' if p.exists() else 'MISSING'}")


if __name__ == "__main__":
    main()
