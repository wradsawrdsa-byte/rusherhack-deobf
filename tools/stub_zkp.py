"""Plan the ZKM decryptor stubs the decompiled tree is missing.

CFR rendered every ZKM `invokedynamic` site as a call to a method that exists only at run time, e.g.
`RichPresence.e("Z", (Object)x, (long)1L, (long)l)`, so javac reports (in this JDK's German locale):

    Fehler: Methode für e(String,Object,long,long) nicht geeignet
    Fehler: Symbol nicht gefunden   /   Symbol: Methode e(...)

This script reads the compiler log, groups the unresolved names per file, and reports how many
single generic varargs stubs per file would be needed:

    private static <T> T NAME(String descriptor, Object... args) { return null; }

Nothing is written without --apply.
"""
from __future__ import annotations

import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "main" / "java"

AT = re.compile(r"^(?P<file>\S+\.java):(?P<line>\d+): Fehler: ")
NO_METHOD = re.compile(r"Fehler: Methode f.r (?P<name>[A-Za-z_$][\w$]*)\(")
METHOD_SYM = re.compile(r"Symbol: Methode (?P<name>[A-Za-z_$][\w$]*)\(")


def main() -> None:
    apply = "--apply" in sys.argv
    log = ROOT / "tmp" / "javac-2.log"
    if not log.exists():
        raise SystemExit("no javac-2.log")

    wanted: dict[str, set[str]] = {}
    current = None
    for line in log.read_text(encoding="utf-8", errors="replace").splitlines():
        m = AT.match(line)
        if m:
            current = m.group("file")
            direct = NO_METHOD.search(line)
            if direct:
                wanted.setdefault(current, set()).add(direct.group("name"))
            continue
        sym = METHOD_SYM.search(line)
        if sym and current:
            wanted.setdefault(current, set()).add(sym.group("name"))

    total = sum(len(v) for v in wanted.values())
    print(f"files with unresolved methods: {len(wanted)}  (file,name) pairs: {total}")

    common = {}
    for names in wanted.values():
        for name in names:
            common[name] = common.get(name, 0) + 1
    print("most common names:", sorted(common.items(), key=lambda kv: -kv[1])[:8])

    added = 0
    fixable = 0
    for rel, names in wanted.items():
        path = ROOT / rel
        if not path.exists():
            continue
        text = path.read_text(encoding="utf-8", errors="replace")
        stubs = []
        for name in sorted(names):
            # ZKM decryptors are one to three letters (`a`, `b`, `c`, `e`, `h`, `U`, `Z`). Longer
            # names such as `next`/`hasNext` are ordinary calls a stub cannot fix, and a stub added
            # for them would only hide the real error.
            if len(name) > 3 and not re.search(rf"\b{re.escape(name)}\s*\(\s*\"", text):
                continue
            if len(name) > 3:
                continue
            fixable += 1
            if re.search(rf"\b{re.escape(name)}\s*\(String[^)]*Object\.\.\.", text):
                continue
            stubs.append((name, f"    private static <T> T {name}(String descriptor, Object... args) {{\n"
                                f"        return null;\n    }}\n"))
        if not stubs or not apply:
            added += len(stubs)
            continue
        idx = text.rstrip().rfind("}")
        text = text[:idx] + "".join(s for _, s in stubs) + text[idx:]
        path.write_text(text, encoding="utf-8")
        added += len(stubs)

    print(f"stubs needed: {fixable}  generated: {added}  applied: {apply}")


if __name__ == "__main__":
    main()
