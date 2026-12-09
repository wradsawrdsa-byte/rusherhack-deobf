#!/usr/bin/env python3
"""Third repair pass: the shapes that actually break javac's parse stage.

  A  ObjectMethods.bootstrap<"equals",C,"a;b",C::a,C::b>(x,y)  -> Objects.equals chain
  B  `new X;`                                                  -> `new X();`
  C  `<expr>.this(args);`                                      -> comment marker
  D  `(<bytechar>)`                                            -> `(Object)`
  E  `record X(...)` that declares instance fields             -> `final class X`
  F  interface field with no initialiser                       -> `= null` / `= 0` / `= false`
  G  `static { ... }` inside an interface                       -> commented out

C and G leave a marker line; nothing is deleted without a trace.
"""
import os, re, sys

SRC = sys.argv[1]
DRY = "--dry-run" in sys.argv
st = dict(A=0, B=0, C=0, D=0, E=0, F=0, G=0, refused=0)

BOOT = re.compile(r'ObjectMethods\.bootstrap<(?:"equals"\s*,\s*)'
                  r'(?P<cls>[\w$.]+)\s*,\s*"(?P<comps>[^"]*)"[^>]*>\s*'
                  r'\((?P<args>[^()]*)\)\s*;')
NEW_BARE = re.compile(r'\bnew\s+(?P<ty>[\w$.]+)\s*;')
BYTECHAR = re.compile(r'<bytechar>')
PRIMS = {'int': '0', 'long': '0L', 'short': '(short)0', 'byte': '(byte)0', 'char': "'\\0'",
         'float': '0.0F', 'double': '0.0', 'boolean': 'false'}
KEYWORDS = {'return', 'throw', 'import', 'package', 'case', 'break', 'continue', 'else',
            'yield', 'assert', 'do', 'if', 'for', 'while', 'new', 'this', 'super', 'goto'}


def match(t, i, o='(', c=')'):
    d, n = 0, len(t)
    while i < n:
        ch = t[i]
        if ch in '"\'':
            q = ch; i += 1
            while i < n:
                if t[i] == '\\':
                    i += 2; continue
                if t[i] == q:
                    break
                i += 1
        elif ch == o:
            d += 1
        elif ch == c:
            d -= 1
            if d == 0:
                return i + 1
        i += 1
    return -1


def fix_boot(text):
    out, pos = [], 0
    while True:
        m = BOOT.search(text, pos)
        if not m:
            out.append(text[pos:])
            break
        comps = [c.strip() for c in m.group('comps').split(';') if c.strip()]
        args = [a.strip() for a in m.group('args').split(',')]
        other, cls = (args[1] if len(args) > 1 else 'null'), m.group('cls')
        conds = ''.join(f' && java.util.Objects.equals(this.{c}, (({cls}){other}).{c})' for c in comps)
        out.append(text[pos:m.start()])
        out.append(f'{other} == this || ({other} instanceof {cls}{conds});')
        pos = m.end()
        st['A'] += 1
    return ''.join(out)


def fix_interface(body):
    # G: static initialiser blocks
    pos = 0
    while True:
        g = re.search(r'(?m)^([ \t]*)static\s*\{', body[pos:])
        if not g:
            break
        gs = pos + g.start()
        ob = pos + g.end() - 1
        oe = match(body, ob, '{', '}')
        if oe < 0:
            break
        block = body[gs:oe]
        commented = '\n'.join(g.group(1) + '// ' + ln.strip() for ln in block.split('\n'))
        body = body[:gs] + g.group(1) + '// [decompilation] interface initialiser, commented out:\n' \
            + commented + body[oe:]
        pos = gs + 1
        st['G'] += 1

    # F: field declaration with no initialiser
    def f_fix(mm):
        ty = mm.group('ty').strip()
        if ty.split()[-1] in KEYWORDS:
            return mm.group(0)
        st['F'] += 1
        return f"{mm.group('pre')}{ty} {mm.group('name')} = {PRIMS.get(ty, 'null')};"

    body = re.sub(r'(?m)^(?P<pre>[ \t]*(?:(?:public|static|final)\s+)*)'
                  r'(?P<ty>(?:[\w$.]+(?:<[^;{}()]*>)?(?:\[\])*))\s+'
                  r'(?P<name>[\w$]+)\s*;',
                  f_fix, body)
    return body


for root, _, files in os.walk(SRC):
    for fn in files:
        if not fn.endswith('.java'):
            continue
        p = os.path.join(root, fn)
        with open(p, encoding='utf-8', errors='surrogateescape') as f:
            text = f.read()
        orig, before = text, len(text)
        is_iface = re.search(r'(?m)^\s*(?:public\s+)?(?:abstract\s+)?interface\s+[\w$]+', text)

        text = fix_boot(text)

        text, n = NEW_BARE.subn(lambda m: f"new {m.group('ty')}();", text); st['B'] += n
        text, n = BYTECHAR.subn('Object', text); st['D'] += n

        lines = text.split('\n')
        for i, line in enumerate(lines):
            s = line.strip()
            if '.this(' not in s or s.startswith(('return', 'if', 'else', 'for', 'while')):
                continue
            ind = re.match(r'[ \t]*', line).group(0)
            lines[i] = f"{ind}// [decompilation] dropped constructor call: {s}"
            st['C'] += 1
        text = '\n'.join(lines)

        # E: a record cannot hold instance fields
        for m in list(re.finditer(r'(?m)^(?P<pre>\s*(?:public\s+|private\s+|protected\s+|static\s+)*)'
                                  r'record\s+(?P<name>[\w$]+)(?P<tp>\s*<[^>]*>)?\s*\(', text)):
            close = match(text, m.end() - 1)
            if close < 0:
                continue
            brace = text.find('{', close)
            if brace < 0:
                continue
            endbody = match(text, brace, '{', '}')
            body = text[brace:endbody if endbody > 0 else len(text)]
            if re.search(r'(?m)^\s*(?:public|private|protected)\s+(?!static)(?:final\s+)?'
                         r'[\w$.<>\[\], ?]+\s+[\w$]+\s*[;=]', body):
                text = (text[:m.start()] + f"{m.group('pre')}final class {m.group('name')}"
                        + (m.group('tp') or '') + text[close:])
                st['E'] += 1

        if is_iface:
            for m in list(re.finditer(r'(?m)^(\s*(?:public\s+|abstract\s+)?interface\s+[\w$]+[^{]*)\{', text)):
                ob = m.end() - 1
                oe = match(text, ob, '{', '}')
                if oe < 0:
                    continue
                text = text[:ob + 1] + fix_interface(text[ob + 1:oe]) + text[oe:]

        if text != orig:
            if len(text) < before * 0.85:
                st['refused'] += 1
                print(f"REFUSE {p}: {before}->{len(text)}")
                continue
            if not DRY:
                with open(p, 'w', encoding='utf-8', errors='surrogateescape') as f:
                    f.write(text)

print(st)
