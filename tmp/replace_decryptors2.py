import re, sys, shutil
from pathlib import Path
APPLY = "--apply" in sys.argv
RESTORE = "--restore" in sys.argv
BACKUP = Path("tmp/src-predecrypt2-backup")
MODS = ("public", "protected", "private", "static", "final", "synchronized")
def strip_lits(s):
    s = re.sub(r"\.", "", s)
    s = re.sub(r'"[^"]*"', '""', s)
    s = re.sub(r"'[^']*'", "''", s)
    return re.sub(r"//.*$", "", s)
def braces(s):
    s = strip_lits(s)
    return s.count("{") - s.count("}")
def mods_of(header):
    toks = strip_lits(header).replace("{", " ").split()
    return " ".join(t for t in toks if t in MODS) or "private static"
def process(p):
    lines = p.read_text(encoding="utf-8", errors="replace").splitlines(keepends=True)
    base = sum(braces(l) for l in lines)
    i = 0; ranges = []
    while i < len(lines):
        if "MethodHandles.Lookup" in lines[i] and "(" in strip_lits(lines[i]):
            start = i; j = i
            while "{" not in strip_lits(lines[j]) and j + 1 < len(lines) and j - start < 6:
                j += 1
            if "{" not in strip_lits(lines[j]):
                i += 1; continue
            header = "".join(lines[start:j+1])
            m = re.search(r"(\w+)\s*\(", strip_lits(header))
            if not m:
                i += 1; continue
            name = m.group(1)
            depth = 0; k = j; seen = False
            while k < len(lines):
                depth += braces(lines[k])
                if "{" in strip_lits(lines[k]): seen = True
                if seen and depth <= 0: break
                k += 1
            if k >= len(lines) or depth != 0:
                i += 1; continue
            ranges.append((start, k, name, mods_of(header)))
            i = k + 1
        else:
            i += 1
    if not ranges:
        return 0, base
    keep = {}
    for r in ranges:
        keep.setdefault(r[2], r)
    drop = set()
    for r in ranges:
        if keep[r[2]][0] != r[0]:
            drop.update(range(r[0], r[1] + 1))
    out = []; idx = 0
    while idx < len(lines):
        if idx in drop:
            idx += 1; continue
        hit = [r for r in keep.values() if r[0] == idx]
        if hit:
            s, e, name, mods = hit[0]
            indent = re.match(r"\s*", lines[s]).group(0)
            out.append(f"{indent}{mods} <T> T {name}(Object... args) {{\n{indent}    return null;\n{indent}}}\n")
            idx = e + 1; continue
        out.append(lines[idx]); idx += 1
    text = "".join(out)
    if sum(braces(l) for l in text.splitlines(keepends=True)) != base:
        return -1, base
    if APPLY:
        BACKUP.mkdir(parents=True, exist_ok=True)
        shutil.copy2(p, BACKUP / (p.name.replace(".java", "") + f"__{abs(hash(str(p)))}.java"))
        p.write_text(text, encoding="utf-8", errors="replace")
    return len(keep), base
total = 0; files = 0; bad = 0
if RESTORE:
    mapd = {}
    for p in Path("src").rglob("*.java"):
        mapd[str(abs(hash(str(p))))] = p
    n = 0
    for b in BACKUP.glob("*.java"):
        key = b.stem.split("__")[-1]
        tgt = mapd.get(key)
        if tgt:
            shutil.copy2(b, tgt); n += 1
    print("restored:", n)
else:
    for p in sorted(Path("src").rglob("*.java")):
        k, base = process(p)
        if k == -1:
            bad += 1; continue
        if k:
            files += 1; total += k
    print("classes:", files, "names stubbed:", total, "skipped-unbalanced:", bad, "apply:", APPLY)
