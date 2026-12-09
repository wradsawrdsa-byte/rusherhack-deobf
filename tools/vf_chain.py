#!/usr/bin/env python3
"""Recover CFR's stubbed bodies from a Vineflower pass, via the project's rename table.

`renames.tsv` maps the deobf jar's file names to the semantic names the source tree uses:

    BooleanSetting_5D8C20<TAB>BooleanSetting$2

so the chain from a source file to its Vineflower output is one lookup. This script reports
coverage and, with --apply, rewrites matched bodies, backs the tree up first and parse-checks
every file it touched, rolling back if the tree stops parsing.

    python tools/vf_chain.py            # report
    python tools/vf_chain.py --apply    # rewrite + verify
"""
import argparse
import importlib.util
import os
import shutil
import subprocess
import sys
import tempfile

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(HERE)
spec = importlib.util.spec_from_file_location("ps", os.path.join(HERE, "patch_stubs.py"))
ps = importlib.util.module_from_spec(spec)
spec.loader.exec_module(ps)

TAB = chr(9)
SRC_ABS = os.path.join(ROOT, ps.SRC)
JAVAC = r"C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\bin\javac.exe"


def load_rows(name):
    path = os.path.join(ROOT, name)
    if not os.path.exists(path):
        return [], []
    lines = open(path, encoding="utf-8", errors="replace").read().splitlines()
    return lines[:2], [l.split(TAB) for l in lines if l.strip()]


def build_maps():
    """semantic simple name -> jar file name, and the reverse."""
    sem_to_jar, jar_to_sem = {}, {}
    for name in ("renames.tsv", "_classmap.tsv"):
        head, rows = load_rows(name)
        print("%-22s %4d rows | %s" % (name, len(rows), (head[0][:90] if head else "-")))
        for row in rows:
            if len(row) < 2:
                continue
            jar, sem = row[0].strip(), row[1].strip()
            if not jar or not sem:
                continue
            sem_to_jar.setdefault(sem, jar)
            jar_to_sem.setdefault(jar, sem)
    return sem_to_jar, jar_to_sem


def vf_index():
    idx = {}
    for root, _, fs in os.walk(os.path.join(ROOT, ps.VF)):
        rel = os.path.relpath(root, os.path.join(ROOT, ps.VF))
        for f in fs:
            if f.endswith(".java"):
                idx.setdefault(rel, set()).add(f)
    return idx


def resolve(rel, sem_to_jar, idx):
    d, f = os.path.split(rel)
    stem = f[:-5]
    names = idx.get(d, set())
    cands = []
    if stem in sem_to_jar:
        cands.append(sem_to_jar[stem])
    cands.append(stem)
    if "$" in stem:
        base = stem.split("$")[0]
        if base in sem_to_jar:
            cands.append(sem_to_jar[base] + stem[len(base):])
    for c in cands:
        if c + ".java" in names:
            return os.path.join(ROOT, ps.VF, d, c + ".java")
    return None


def iter_stub_files():
    for root, _, fs in os.walk(SRC_ABS):
        for f in sorted(fs):
            if not f.endswith(".java"):
                continue
            p = os.path.join(root, f)
            t = open(p, encoding="utf-8", errors="replace").read()
            if ps.MARKER in t:
                yield p, t


def parse_check(changed, backup):
    if not changed:
        print("no files changed")
        return True
    argfile = os.path.join(ROOT, "tmp", "changed.txt")
    open(argfile, "w", encoding="utf-8").write(chr(10).join(changed) + chr(10))
    cp = ["libs/client-intermediary.jar", "libs/rusher-aliases.jar"]
    mc = os.path.join(ROOT, "libs", "mc")
    cp += [os.path.join("libs", "mc", n) for n in sorted(os.listdir(mc)) if n.endswith(".jar")]
    out = tempfile.mkdtemp(prefix="parse_", dir=os.path.join(ROOT, "tmp"))
    r = subprocess.run([JAVAC, "-proc:none", "-nowarn",
                        "-XDshould-stop.ifError=PARSE", "-XDshould-stop.ifNoError=PARSE",
                        "-d", out, "-cp", ";".join(cp), "@" + argfile],
                       capture_output=True, text=True)
    print("parse check exit:", r.returncode)
    if r.returncode == 0:
        return True
    lines = (r.stdout or "").splitlines() + (r.stderr or "").splitlines()
    for line in lines[:14]:
        print("   ", line[:170])
    print("rolling back", len(changed), "files")
    for p in changed:
        q = os.path.join(backup, os.path.relpath(p, SRC_ABS))
        shutil.copyfile(q, p)
    return False


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--apply", action="store_true")
    args = ap.parse_args()

    sem_to_jar, _jar_to_sem = build_maps()
    print("semantic->jar entries:", len(sem_to_jar))
    idx = vf_index()
    print("vineflower files:", sum(len(v) for v in idx.values()))

    files = resolved = 0
    reasons = {}
    todo = []
    for path, txt in iter_stub_files():
        files += 1
        rel = os.path.relpath(path, SRC_ABS)
        vp = resolve(rel, sem_to_jar, idx)
        if not vp:
            reasons["unmapped-class"] = reasons.get("unmapped-class", 0) + 1
            continue
        resolved += 1
        vf = open(vp, encoding="utf-8", errors="replace").read()
        bodies = ps.method_bodies(vf)
        for reason, ls, le, brace, parsed in ps.find_stub_headers(txt):
            if reason:
                reasons[reason] = reasons.get(reason, 0) + 1
                continue
            key = (parsed[0], ps.normalize(parsed[1]))
            cands = bodies.get(key, [])
            if not cands:
                reasons["no-vf"] = reasons.get("no-vf", 0) + 1
                continue
            if len(cands) > 1:
                reasons["ambiguous"] = reasons.get("ambiguous", 0) + 1
                continue
            body = vf[cands[0][0] + 1:cands[0][1]]
            if "Couldn't be decompiled" in body or not body.strip():
                reasons["vf-failed"] = reasons.get("vf-failed", 0) + 1
                continue
            todo.append((path, vp, key))

    print("files with stubs:", files, "| resolved:", resolved, "| bodies matchable:", len(todo))
    for k, v in sorted(reasons.items(), key=lambda kv: -kv[1]):
        print("   %-16s %d" % (k, v))

    if not args.apply:
        print("(dry run; pass --apply to write)")
        return 0
    if not todo:
        print("nothing to apply")
        return 0

    backup = os.path.join(ROOT, ps.BAK)
    if not os.path.isdir(backup):
        shutil.copytree(SRC_ABS, backup)
        print("backup:", backup)

    applied = 0
    done_dirs = set()
    for path, _vp in sorted({(p, v) for p, v, _k in todo}):
        rel = os.path.relpath(path, SRC_ABS)
        vp = resolve(rel, sem_to_jar, idx)
        if not vp:
            continue
        _sk, n = ps.patch_file(path, vp, True)
        if n:
            applied += n
    print("applied:", applied)

    changed = []
    for root, _, fs in os.walk(SRC_ABS):
        for f in fs:
            if not f.endswith(".java"):
                continue
            p = os.path.join(root, f)
            q = os.path.join(backup, os.path.relpath(p, SRC_ABS))
            if not os.path.exists(q) or open(p, "rb").read() != open(q, "rb").read():
                changed.append(p)
    print("changed files:", len(changed))
    parse_check(changed, backup)
    return 0


if __name__ == "__main__":
    sys.exit(main())
