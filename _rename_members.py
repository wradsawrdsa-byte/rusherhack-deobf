"""Replace ZKM-renamed member identifiers (`\\u03c0`, `\\u027e`, ...) with readable ASCII names.

Only escapes outside string/char literals and comments are touched, so encrypted string data is
left byte-for-byte intact. Names are chosen from the declaration shape where possible
(`decrypt`, `decode`, `string`, ...) and fall back to `methodN` / `fieldN`.
"""

import collections
import os
import re
import sys

ROOT = 'src/main/java'
ESCAPE = re.compile(r'\\u([0-9a-fA-F]{4})')
METHOD_DECL = re.compile(r'[\w$>\]\.]\s+(\\u[0-9a-fA-F]{4})\s*\(([^)]*)\)')
FIELD_DECL = re.compile(r'[\w$>\]\.]\s+(\\u[0-9a-fA-F]{4})\s*[;=]')


def scan(text):
    """Yield (start, end, escape_text, next_char) for escapes outside literals/comments."""
    i = 0
    n = len(text)
    out = []
    while i < n:
        c = text[i]
        if c == '"':
            i += 1
            while i < n:
                if text[i] == '\\':
                    i += 2
                    continue
                if text[i] == '"':
                    i += 1
                    break
                i += 1
            continue
        if c == "'":
            i += 1
            while i < n:
                if text[i] == '\\':
                    i += 2
                    continue
                if text[i] == "'":
                    i += 1
                    break
                i += 1
            continue
        if c == '/' and text.startswith('//', i):
            j = text.find('\n', i)
            i = n if j < 0 else j
            continue
        if c == '/' and text.startswith('/*', i):
            j = text.find('*/', i + 2)
            i = n if j < 0 else j + 2
            continue
        if c == '\\' and text.startswith('\\u', i):
            m = ESCAPE.match(text, i)
            if m:
                nxt = text[m.end()] if m.end() < n else ''
                out.append((m.start(), m.end(), m.group(0), nxt))
                i = m.end()
                continue
        i += 1
    return out


def collect(root):
    """name -> (kind, param_count, returns_string_hint)."""
    info = {}
    for dirpath, _, names in os.walk(root):
        for name in names:
            if not name.endswith('.java'):
                continue
            path = os.path.join(dirpath, name)
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            for m in METHOD_DECL.finditer(text):
                esc = m.group(1)
                params = m.group(2).strip()
                count = 0 if not params else params.count(',') + 1
                info.setdefault(esc, ('method', count))
            for m in FIELD_DECL.finditer(text):
                info.setdefault(m.group(1), ('field', 0))
    return info


def main():
    info = collect(ROOT)
    # deterministic order so numbering is stable
    order = sorted(info.items(), key=lambda kv: (-1, kv[0]))
    used = set()
    mapping = {}
    counters = collections.Counter()
    for esc, (kind, nparams) in order:
        if kind == 'field':
            base = 'field'
        elif nparams == 4:
            base = 'decrypt'
        elif nparams == 3:
            base = 'decode'
        elif nparams == 1:
            base = 'string'
        elif nparams == 0:
            base = 'invoke'
        else:
            base = 'method'
        counters[base] += 1
        cand = base if counters[base] == 1 else '%s%d' % (base, counters[base])
        while cand in used:
            counters[base] += 1
            cand = '%s%d' % (base, counters[base])
        used.add(cand)
        mapping[esc] = cand
    total = 0
    for dirpath, _, names in os.walk(ROOT):
        for name in names:
            if not name.endswith('.java'):
                continue
            path = os.path.join(dirpath, name)
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            hits = scan(text)
            if not hits:
                continue
            pieces = []
            last = 0
            for start, end, esc, _nxt in hits:
                pieces.append(text[last:start])
                pieces.append(mapping.get(esc, esc))
                last = end
                total += 1
            pieces.append(text[last:])
            open(path, 'w', encoding='utf-8', errors='surrogateescape').write(''.join(pieces))
    print('renamed %d identifier occurrences (%d distinct)' % (total, len(mapping)))
    bases = collections.Counter(mapping.values())
    print('sample:', list(mapping.items())[:6])


if __name__ == '__main__':
    main()
