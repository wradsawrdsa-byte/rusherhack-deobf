"""Rewrite the phantom member calls in the source tree into the members they resolve to.

A phantom call looks like

    Rusherhack$94.b("W", (Object)receiver, (long)333160957246118853L, (long)l)

where the placeholder name and the trailing `(long)K, (long)l` identify the call site. MemberResolve
writes one row per site of the original class with the real member it resolves to, so the call can
be replaced by a direct field read, field assignment or method call.

Usage:
    python tools/decrypt/match_members.py tmp/members.tsv            # report
    python tools/decrypt/match_members.py tmp/members.tsv --apply    # rewrite
"""
import os, re, sys, collections

ROOT = 'src/main/java'
TSV = sys.argv[1] if len(sys.argv) > 1 else 'tmp/members.tsv'
APPLY = '--apply' in sys.argv

TAIL = re.compile(r'\(long\)(-?\d+)L\s*,\s*\(long\)l\w*\s*\)')
ASCII_NAME = re.compile(r'^[A-Za-z_$][\w$]*$')

rows = {}
duplicates = collections.Counter()
for line in open(TSV, encoding='utf-8'):
    p = line.rstrip('\n').split('\t')
    if len(p) < 13:
        continue
    cls, method, desc, ordinal, iname, idesc, kind, owner, member, mtype, is_static, k = p[:12]
    key = (cls, int(k))
    if key in rows and rows[key][:3] != (kind, owner, member):
        duplicates[key] += 1
        rows[key] = None
        continue
    rows.setdefault(key, (kind, owner, member, mtype, is_static == '1', idesc))

class_map = {}          # source path -> jar class
for line in open('tools/decrypt/class-map.tsv', encoding='utf-8'):
    p = line.rstrip('\n').split('\t')
    if len(p) >= 2:
        class_map[p[0]] = p[1]

def source_name(jar_class, rel_path):
    """The name the source tree uses for a jar class: its file path, dotted."""
    pkg = os.path.dirname(rel_path).replace('/', '.')
    simple = os.path.basename(rel_path)[:-5]
    return (pkg + '.' + simple) if pkg else simple

def find_call_start(src, pos):
    """Walk back from the '(long)K' of a site to the start of `Class.name(...)`."""
    i = pos - 1
    while i >= 0 and src[i] in ' \t\r\n':
        i -= 1
    if i < 0 or src[i] != ',':
        return None
    depth = 0
    i -= 1
    while i >= 0:
        c = src[i]
        if c in ')]':
            depth += 1
        elif c in '([':
            if depth == 0:
                break
            depth -= 1
        elif c == '"':
            # step over a string literal backwards
            i -= 1
            while i >= 0 and src[i] != '"':
                if src[i] == '\\':
                    i -= 1
                i -= 1
        i -= 1
    if i < 0:
        return None
    # src[i] == '(' ; before it must be the method name
    j = i - 1
    while j >= 0 and (src[j].isalnum() or src[j] in '_$.\\'):
        j -= 1
    if j == i - 1:
        return None
    return j + 1

def split_args(text):
    """Split a call's argument list on top-level commas."""
    out, depth, cur = [], 0, []
    i = 0
    while i < len(text):
        c = text[i]
        if c == '"':
            cur.append(c)
            i += 1
            while i < len(text):
                cur.append(text[i])
                if text[i] == '\\':
                    i += 1
                    if i < len(text):
                        cur.append(text[i])
                elif text[i] == '"':
                    i += 1
                    break
                i += 1
            continue
        if c in '([':
            depth += 1
        elif c in ')]':
            depth -= 1
        if c == ',' and depth == 0:
            out.append(''.join(cur).strip())
            cur = []
            i += 1
            continue
        cur.append(c)
        i += 1
    if cur:
        out.append(''.join(cur).strip())
    return out

stats = collections.Counter()
changed = []
skip_reasons = collections.Counter()

for d, _, fs in os.walk(ROOT):
    for f in fs:
        if not f.endswith('.java'):
            continue
        path = os.path.join(d, f)
        rel = os.path.relpath(path, ROOT).replace(os.sep, '/')
        jar = class_map.get(rel)
        if not jar:
            continue
        src = open(path, encoding='utf-8', errors='surrogateescape').read()
        hits = list(TAIL.finditer(src))
        if not hits:
            continue
        stats['sites'] += len(hits)
        pieces, last = [], 0
        for m in hits:
            start = find_call_start(src, m.start())
            if start is None:
                skip_reasons['no-call-start'] += 1
                continue
            call = src[start:m.end()]
            head_end = call.index('(')
            callee = call[:head_end]
            args = split_args(call[head_end + 1:call.rindex(')')])
            if len(args) < 3:
                skip_reasons['odd-args'] += 1
                continue
            row = rows.get((jar, int(m.group(1))))
            if row is None:
                skip_reasons['no-row' if (jar, int(m.group(1))) not in rows else 'ambiguous'] += 1
                continue
            kind, owner, member, mtype, is_static, idesc = row
            if not ASCII_NAME.match(member):
                skip_reasons['renamed-member'] += 1
                continue
            own_rel = class_map.get(owner)
            if own_rel:
                owner_src = source_name(owner, own_rel)
            else:
                owner_src = owner
            site_args = args[1:-2]           # drop the placeholder and the two longs
            if not is_static:
                if not site_args:
                    skip_reasons['no-receiver'] += 1
                    continue
                recv = site_args[0]
                rest = site_args[1:]
                access = '((%s)(%s))' % (owner_src, recv)
            else:
                rest = site_args
                access = owner_src
            if kind == 'F':
                if is_static or len(rest) == 0:
                    # read
                    replacement = '%s.%s' % (access, member)
                elif len(rest) == 1:
                    skip_reasons['field-setter'] += 1
                    continue
                else:
                    skip_reasons['field-odd'] += 1
                    continue
            else:
                replacement = '%s.%s(%s)' % (access, member, ', '.join(rest))
            if APPLY:
                pieces.append(src[last:start])
                pieces.append(replacement)
                last = m.end()
            stats['rewritten'] += 1
        if APPLY and pieces:
            pieces.append(src[last:])
            patched = ''.join(pieces)
            if patched != src:
                open(path, 'w', encoding='utf-8', errors='surrogateescape').write(patched)
                changed.append(rel)

print(dict(stats))
print('skips:', dict(skip_reasons))
print('files touched:', len(changed) if APPLY else '-')
