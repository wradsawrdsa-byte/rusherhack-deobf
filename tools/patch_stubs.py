#!/usr/bin/env python3
"""Replace CFR's stubbed method bodies with real ones from a Vineflower pass.

CFR printed 576 bodies as "unstructured pseudo-code" and the tree marks them:

    // [decompilation] body replaced: obfuscated control flow
    private void readPipe(IPCClient instance) {

    }

Vineflower decomposes many of those same methods correctly. This script matches each stubbed
method to its Vineflower counterpart by class, method name and normalised parameter types, and
swaps in the real body ONLY when Vineflower produced one. A body that carries Vineflower's own
"Couldn't be decompiled" notice is left alone.

Two mapping problems are handled explicitly:
  * the deobf jar keeps pre-rename class names (org.rusherhack.client.impl.T) while the source
    tree uses readable ones (AutoCrystal), so Vineflower output is looked up through
    tools/decrypt/class-map-derived.tsv;
  * a marker can sit inside a static/instance initialiser, where the dropped body belongs to a
    lambda or anonymous class. Those are reported as "in-initializer" and never retargeted at
    the next ordinary method.

    python tools/patch_stubs.py               # dry run, report only
    python tools/patch_stubs.py --apply       # rewrite the tree (backup first)
"""
import argparse
import os
import re
import shutil
import sys

SRC = os.path.join("src", "main", "java")
VF = os.path.join("tmp", "vf", "all")
MARKER = "body replaced: obfuscated control flow"
BAK = os.path.join("tmp", "bak", "src-before-stubpatch")
CLASS_MAP = os.path.join("tools", "decrypt", "class-map-derived.tsv")

NAME_RE = re.compile(r"(?<![\w$.])([A-Za-z_$][\w$]*)\s*\(")
NON_METHOD = {"if", "for", "while", "switch", "catch", "synchronized", "try", "else", "do",
              "return", "new", "class", "interface", "enum", "record", "assert", "throw"}


def split_params(text):
    out, depth, cur = [], 0, []
    for ch in text:
        if ch in "<([":
            depth += 1
        elif ch in ">)]":
            depth -= 1
        if ch == "," and depth == 0:
            out.append("".join(cur))
            cur = []
        else:
            cur.append(ch)
    if "".join(cur).strip():
        out.append("".join(cur))
    return out


def norm_type(param):
    p = param.strip()
    if not p:
        return ""
    p = re.sub(r"@\w+(\([^)]*\))?", "", p)
    p = re.sub(r"\bfinal\b", "", p)
    p = re.sub(r"\s+", " ", p).strip()
    p = re.sub(r"\s+[\w$]+\s*(\[\])?$", r"\1", p)      # drop the parameter name
    return p.replace(" ", "")


def normalize(params_text):
    return tuple(norm_type(p) for p in split_params(params_text))


def parse_signature(seg):
    """seg is the text just before a method body's '{'. Return (name, params) or None."""
    end = seg.rfind(")")
    if end < 0:
        return None
    depth, start, i = 0, None, end
    while i >= 0:
        if seg[i] == ")":
            depth += 1
        elif seg[i] == "(":
            depth -= 1
            if depth == 0:
                start = i
                break
        i -= 1
    if start is None:
        return None
    m = NAME_RE.search(seg[:start + 1])
    if not m:
        return None
    name = m.group(1)
    if name in NON_METHOD:
        return None
    return name, seg[start + 1:end]


def segment_before(text, brace_idx, max_lines=14, max_chars=1600):
    start = max(0, brace_idx - max_chars)
    seg = text[start:brace_idx]
    lines = seg.split("\n")
    if len(lines) > max_lines:
        seg = "\n".join(lines[-max_lines:])
    depth, cut = 0, 0
    for i, ch in enumerate(seg):
        if ch in "([":
            depth += 1
        elif ch in ")]":
            depth -= 1
        elif ch in ";{}" and depth <= 0:
            cut = i + 1
    return seg[cut:]


def match_brace(text, open_idx):
    depth, i, n = 0, open_idx, len(text)
    while i < n:
        ch = text[i]
        if ch == '"':
            if text.startswith('"""', i):
                j = text.find('"""', i + 3)
                i = n if j < 0 else j + 3
                continue
            i += 1
            while i < n:
                if text[i] == "\\":
                    i += 2
                    continue
                if text[i] == '"':
                    break
                i += 1
            i += 1
            continue
        if ch == "'":
            i += 1
            while i < n:
                if text[i] == "\\":
                    i += 2
                    continue
                if text[i] == "'":
                    break
                i += 1
            i += 1
            continue
        if text.startswith("//", i):
            j = text.find("\n", i)
            i = n if j < 0 else j
            continue
        if text.startswith("/*", i):
            j = text.find("*/", i)
            i = n if j < 0 else j + 2
            continue
        if ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
            if depth == 0:
                return i
        i += 1
    return -1


def method_bodies(text):
    """Map (name, params) -> list of (open, close) for every method body in text."""
    found = {}
    for m in re.finditer(r"\{\s*\n", text):
        brace = m.start()
        line_start = text.rfind("\n", 0, brace) + 1
        if "->" in text[line_start:brace]:
            continue
        parsed = parse_signature(segment_before(text, brace))
        if not parsed:
            continue
        close = match_brace(text, brace)
        if close < 0:
            continue
        found.setdefault((parsed[0], normalize(parsed[1])), []).append((brace, close))
    return found


def dedent(lines):
    while lines and not lines[0].strip():
        lines.pop(0)
    while lines and not lines[-1].strip():
        lines.pop()
    indents = [len(l) - len(l.lstrip()) for l in lines if l.strip()]
    cut = min(indents) if indents else 0
    return [l[cut:] if len(l) >= cut else l for l in lines]


def load_class_map():
    """source simple name -> pre-rename jar simple name(s)."""
    m = {}
    if not os.path.exists(CLASS_MAP):
        return m
    for line in open(CLASS_MAP, encoding="utf-8", errors="replace"):
        p = line.rstrip("\n").split("\t")
        if len(p) < 2:
            continue
        jar, src = p[0].strip(), p[1].strip()
        if not jar or not src or src == "-":
            continue
        m.setdefault(src, []).append(jar.rsplit(".", 1)[-1])
    return m


CLASSMAP = None


def vf_path_for(rel):
    global CLASSMAP
    d, f = os.path.split(rel)
    stem = f[:-5]
    base = os.path.join(VF, d)
    if not os.path.isdir(base):
        return os.path.join(VF, rel)
    names = [n for n in os.listdir(base) if n.endswith(".java")]

    def pick_for(name):
        if name + ".java" in names:
            return name + ".java"
        pref = [n for n in names if n.startswith(name + "_")]
        hexed = [n for n in pref if len(n) == len(name) + 12]
        got = hexed or pref
        return got[0] if len(got) == 1 else None

    got = pick_for(stem)
    if got:
        return os.path.join(base, got)
    if CLASSMAP is None:
        CLASSMAP = load_class_map()
    for jar_simple in CLASSMAP.get(stem, []):
        got = pick_for(jar_simple)
        if got:
            return os.path.join(base, got)
    return os.path.join(VF, rel)


def find_stub_headers(src):
    """Yield (reason, marker_start, marker_end, brace_idx, parsed) per marker."""
    out = []
    for hit in re.finditer(re.escape(MARKER), src):
        line_start = src.rfind("\n", 0, hit.start()) + 1
        line_end = src.find("\n", hit.end())
        if line_end < 0:
            continue
        pos = line_end + 1
        parsed = brace = None
        in_init = False
        for _ in range(10):
            nxt = src.find("\n", pos)
            if nxt < 0:
                break
            line = src[pos:nxt]
            stripped = line.strip()
            if stripped.startswith("static {") or stripped == "{" or stripped.startswith("static{"):
                in_init = True
            if line.rstrip().endswith("{") and not in_init and "->" not in line:
                b = src.find("{", pos)
                p = parse_signature(segment_before(src, b))
                if p is not None:
                    parsed, brace = p, b
                    break
            pos = nxt + 1
        if parsed is None:
            out.append(("in-initializer" if in_init else "no-header",
                        line_start, line_end, None, None))
            continue
        out.append((None, line_start, line_end, brace, parsed))
    return out


def patch_file(path, vf_path, apply, verbose=False):
    src = open(path, encoding="utf-8", errors="replace").read()
    if MARKER not in src:
        return [], 0
    vf = open(vf_path, encoding="utf-8", errors="replace").read() if os.path.exists(vf_path) else None
    vf_bodies = method_bodies(vf) if vf else {}

    edits, skipped = [], []
    for reason, line_start, line_end, brace, parsed in find_stub_headers(src):
        if reason:
            skipped.append((reason, path, ""))
            continue
        name, params = parsed
        key = (name, normalize(params))
        cands = vf_bodies.get(key, [])
        if not cands:
            skipped.append(("no-vf", path, name))
            if verbose:
                print("   NO-VF %s %s%s" % (os.path.basename(path), name, normalize(params)))
            continue
        if len(cands) > 1:
            skipped.append(("ambiguous", path, name))
            continue
        vf_open, vf_close = cands[0]
        body = vf[vf_open + 1:vf_close]
        if "Couldn't be decompiled" in body or "$VF:" in body:
            skipped.append(("vf-failed", path, name))
            continue
        if not body.strip():
            skipped.append(("vf-empty", path, name))
            continue
        close = match_brace(src, brace)
        if close < 0:
            skipped.append(("no-body", path, name))
            continue
        line_start_idx = src.rfind("\n", 0, brace) + 1
        indent = len(src[line_start_idx:brace]) - len(src[line_start_idx:brace].lstrip())
        lines = dedent(body.split("\n"))
        new_body = "\n" + "\n".join((" " * (indent + 4) + l) if l.strip() else "" for l in lines) + "\n" + " " * indent
        edits.append((line_start, line_end, brace, close, new_body))

    if not apply or not edits:
        return skipped, len(edits)

    for line_start, line_end, brace, close, new_body in sorted(edits, reverse=True):
        src = src[:brace + 1] + new_body + src[close:]
        src = src[:line_start] + src[line_end + 1:]        # drop the marker line

    open(path, "w", encoding="utf-8", newline="").write(src)
    return skipped, len(edits)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--apply", action="store_true")
    ap.add_argument("--verbose", action="store_true")
    ap.add_argument("--file", help="only this source file (suffix match)")
    args = ap.parse_args()

    if not os.path.isdir(VF):
        sys.exit("no Vineflower output at " + VF)
    if args.apply and not os.path.isdir(BAK):
        shutil.copytree(SRC, BAK)
        print("backup:", BAK)

    total, files, skipped_all = 0, 0, []
    for root, _, fs in os.walk(SRC):
        for f in sorted(fs):
            if not f.endswith(".java"):
                continue
            path = os.path.join(root, f)
            if args.file and not path.replace(os.sep, "/").endswith(args.file):
                continue
            txt = open(path, encoding="utf-8", errors="replace").read()
            if MARKER not in txt:
                continue
            rel = os.path.relpath(path, SRC)
            skipped, n = patch_file(path, vf_path_for(rel), args.apply, args.verbose)
            skipped_all.extend(skipped)
            if n:
                files += 1
                total += n

    reasons = {}
    for why, _p, _n in skipped_all:
        reasons[why] = reasons.get(why, 0) + 1
    print(("applied" if args.apply else "would replace"), total, "bodies in", files, "files")
    for why, n in sorted(reasons.items(), key=lambda kv: -kv[1]):
        print("  left alone: %-14s %d" % (why, n))
    return 0


if __name__ == "__main__":
    sys.exit(main())
