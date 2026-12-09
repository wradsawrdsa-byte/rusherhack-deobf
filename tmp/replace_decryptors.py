import re, sys, shutil
from pathlib import Path
APPLY = "--apply" in sys.argv
BACKUP = Path("tmp/src-predecrypt-backup")
MODS = ("public", "protected", "private", "static", "final", "synchronized")
def mods_of(header):
    toks = header.replace("{", " ").split()
    return " ".join(t for t in toks if t in MODS) or "private static"
def process(p):
    lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    i = 0; ranges = []
    while i < len(lines):
        if "MethodHandles.Lookup" in lines[i] and "(" in lines[i]:
            start = i
            j = i
            while "{" not in lines[j] and j + 1 < len(lines) and j - start < 6:
                j += 1
            header = "".join(lines[start:j+1])
            m = re.search(r"(\w+)\s*\(", header)
            if not m:
                i += 1; continue
            name = m.group(1)
            depth = 0; k = j; seen = False
            while k < len(lines):
                depth += lines[k].count("{") - lines[k].count("}")
                if "{" in lines[k]: seen = True
                if seen and depth <= 0:
                    break
                k += 1
            ranges.append((start, k, name, mods_of(header)))
            i = k + 1
        else:
            i += 1
    if not ranges:
        return 0
    keep = {}
    for start, end, name, mods in ranges:
        keep.setdefault(name, (start, end, name, mods))
    out = []; idx = 0; removed = 0
    drop = {}
    for start, end, name, mods in ranges:
        if keep[name][0] != start:
            for k in range(start, end + 1):
                drop[k] = True
    while idx < len(lines):
        if idx in drop:
            idx += 1; removed += 1; continue
        hit = [r for r in keep.values() if r[0] == idx]
        if hit:
            s, e, name, mods = hit[0]
            indent = re.match(r"\s*", lines[s]).group(0)
            out.append(f"{indent}{mods} <T> T {name}(Object... args) {{\n{indent}    return null;\n{indent}}}\n")
            removed += (e - s)
            idx = e + 1; continue
        out.append(lines[idx]); idx += 1
    if APPLY:
        BACKUP.mkdir(parents=True, exist_ok=True)
        tgt = BACKUP / p.name
        if not tgt.exists():
            shutil.copy2(p, tgt)
        p.write_text("".join(out), encoding="utf-8", errors="replace")
    return len(keep)
total = 0; files = 0
for p in sorted(Path("src").rglob("*.java")):
    n = process(p)
    if n:
        files += 1; total += n
print("classes with decryptor decls:", files, "distinct names stubbed:", total, "apply:", APPLY)
