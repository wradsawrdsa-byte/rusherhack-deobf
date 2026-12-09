#!/usr/bin/env python3
"""Second repair pass over the deobf-tools Vineflower tree.

1. `<unrepresentable>`  -> `Object`               (types from jars not on the classpath)
2. `= new X;`           -> `= new X();`           (allocation whose <init> was split off)
3. `recv.<init>(args);` -> comment marker          (unresugared ctor call, recorded verbatim)
4. `?` member names     -> `_q`                    (identifier Vineflower cannot print)

The recorded comment never contains the search marker, so a pass cannot re-match itself.
"""
import os, re, sys

SRC = sys.argv[1]
DRY = "--dry-run" in sys.argv
MARK = "/* $VF: Unable to resugar constructor */"

stats = dict(unrep=0, bare_new=0, ctor=0, qname=0, files=0)

UNREP = re.compile(r'<unrepresentable>')
BARE_NEW = re.compile(r'(=\s*new\s+[\w$.]+)\s*;')
CTOR = re.compile(re.escape(MARK) + r'<init>\s*\(')

# '?' where a name belongs: after '.' or '::', or alone in a declaration/parameter slot
Q_AFTER_DOT = re.compile(r'(?<=\.)\?|(?<=::)\?')
Q_DECL = re.compile(r'(?<=[\s(\[,])\?(?=[;,)=])')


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


def stmt_start(t, pos):
    """Start of the statement containing pos: after the previous ; { } or newline."""
    i = pos - 1
    while i >= 0:
        c = t[i]
        if c in ';{}':
            return i + 1
        if c == '\n':
            # keep going only if the previous line was blank-ish
            j = i - 1
            while j >= 0 and t[j] in ' \t\r':
                j -= 1
            if j >= 0 and t[j] in ';{}':
                return i + 1
            i = j
            continue
        i -= 1
    return 0


for root, _, files in os.walk(SRC):
    for fn in files:
        if not fn.endswith('.java'):
            continue
        p = os.path.join(root, fn)
        with open(p, encoding='utf-8', errors='surrogateescape') as f:
            text = f.read()
        orig = text
        before_len = len(text)

        text = UNREP.sub('Object', text)
        stats['unrep'] += orig.count('<unrepresentable>')

        # 3. unresugared ctor calls -> comment marker (never twice in one file)
        while True:
            m = CTOR.search(text)
            if not m:
                break
            end = match_paren(text, text.index('(', m.end() - 1))
            if end < 0:
                break
            semi = text.find(';', end)
            if semi < 0:
                break
            s0 = stmt_start(text, m.start())
            indent = re.match(r'[ \t]*', text[s0:]).group(0)
            recv_start = max(s0, m.start() - 80)
            call = re.sub(re.escape(MARK), '', text[recv_start:semi]).strip()
            repl = f"{indent}// [decompilation] unresugared constructor call: {call}"
            text = text[:s0] + repl + text[semi + 1:]
            stats['ctor'] += 1

        text, n = BARE_NEW.subn(r'\1();', text)
        stats['bare_new'] += n

        for rx in (Q_AFTER_DOT, Q_DECL):
            text = rx.sub('_q', text)

        if text != orig:
            stats['files'] += 1
            if len(text) < before_len * 0.85:
                print(f"REFUSE (shrank {before_len}->{len(text)}): {p}")
                continue
            if not DRY:
                with open(p, 'w', encoding='utf-8', errors='surrogateescape') as f:
                    f.write(text)

print(stats)
