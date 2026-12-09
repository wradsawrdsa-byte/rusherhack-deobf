#!/usr/bin/env python3
"""Repair Vineflower '$VF: Unable to resugar constructor' artifacts + lost record components.

v3 keeps the `X v = this;` bindings (so later `v.field` uses still resolve) and writes
`super();` / `this(args);` where the call stood. Placement of `this(...)` is then a
*semantic* javac error at worst, never a parse error, and the original call is recorded.
"""
import os, re, sys

SRC = sys.argv[1]
DRY = "--dry-run" in sys.argv
MARK = "/* $VF: Unable to resugar constructor */"

CTOR = re.compile(re.escape(MARK) + r'<init>\s*\(')
stats = dict(this=0, super_=0, dedup=0, records=0, refused=0)


def match_paren(t, o):
    d, i, n = 0, o, len(t)
    while i < n:
        c = t[i]
        if c in '"\'':
            q = c
            i += 1
            while i < n:
                if t[i] == '\\':
                    i += 2
                    continue
                if t[i] == q:
                    break
                i += 1
        elif c == '(':
            d += 1
        elif c == ')':
            d -= 1
            if d == 0:
                return i + 1
        i += 1
    return -1


def split_args(s):
    out, depth, cur, i = [], 0, [], 0
    while i < len(s):
        c = s[i]
        if c in '"\'':
            q = c
            cur.append(c); i += 1
            while i < len(s):
                cur.append(s[i])
                if s[i] == '\\':
                    i += 1
                    if i < len(s):
                        cur.append(s[i])
                elif s[i] == q:
                    break
                i += 1
        elif c in '([{':
            depth += 1; cur.append(c)
        elif c in ')]}':
            depth -= 1; cur.append(c)
        elif c == ',' and depth == 0:
            out.append(''.join(cur)); cur = []
        else:
            cur.append(c)
        i += 1
    tail = ''.join(cur).strip()
    if tail:
        out.append(tail)
    return [a.strip() for a in out]


def stmt_start(t, pos):
    """Start of the line holding pos, if that line starts a statement."""
    ls = t.rfind('\n', 0, pos) + 1
    if t[ls:pos].strip() == '' or re.match(r'[ \t]*[\w$.\[]', t[ls:]):
        return ls
    return pos


for root, _, files in os.walk(SRC):
    for fn in files:
        if not fn.endswith('.java'):
            continue
        p = os.path.join(root, fn)
        with open(p, encoding='utf-8', errors='surrogateescape') as f:
            text = f.read()
        orig, before = text, len(text)

        while True:
            m = CTOR.search(text)
            if not m:
                break
            end = match_paren(text, text.index('(', m.end() - 1))
            semi = text.find(';', end) if end > 0 else -1
            if end < 0 or semi < 0:
                break
            s0 = stmt_start(text, m.start())
            indent = re.match(r'[ \t]*', text[s0:]).group(0)
            args = split_args(text[text.index('(', m.end() - 1) + 1:end - 1])
            tail = text[semi + 1:]
            head = text[:s0]
            if args:
                repl = f"{indent}this({', '.join(args)});"
                stats['this'] += 1
            else:
                repl = f"{indent}super();"
                stats['super_'] += 1
            text = head + repl + tail

        # stray ';;'
        text, n = re.subn(r';\s*;(?!\s*;)', ';\n', text)
        stats['dedup'] += n

        # records whose component list was lost: 'record X()' with instance fields -> class
        for mm in list(re.finditer(r'\brecord\s+([\w$]+)\s*\(\s*\)', text)):
            name = mm.group(1)
            body = text[mm.end():]
            if re.search(r'^\s*(?:private|public|protected)\s+(?:final\s+)?[\w$.<>\[\]]+\s+\w+\s*[;=]',
                         body[:4000], re.M) and not re.match(r'\s*\{\s*\}', body):
                text = text[:mm.start()] + f'final class {name}()'.replace('()', '') + text[mm.end():]
                stats['records'] += 1

        if text != orig:
            if len(text) < before * 0.85:
                stats['refused'] += 1
                print(f"REFUSE {p}: {before}->{len(text)}")
                continue
            if not DRY:
                with open(p, 'w', encoding='utf-8', errors='surrogateescape') as f:
                    f.write(text)

print(stats)
