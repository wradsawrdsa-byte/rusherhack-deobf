"""Find identifier-position `\\uXXXX` escapes (skipping strings, chars and comments)."""

import collections
import os
import re
import sys

ROOT = 'src/main/java'
ESCAPE = re.compile(r'\\u([0-9a-fA-F]{4})')


def scan(text):
    """Yield (escape_text, next_char) for every escape outside a literal/comment."""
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
                out.append((m.group(0), nxt))
                i = m.end()
                continue
        i += 1
    return out


def main():
    kinds = {}
    counts = collections.Counter()
    for dirpath, _, names in os.walk(ROOT):
        for name in names:
            if not name.endswith('.java'):
                continue
            path = os.path.join(dirpath, name)
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            for esc, nxt in scan(text):
                counts[esc] += 1
                if nxt == '(':
                    kinds[esc] = 'method'
                elif esc not in kinds:
                    kinds[esc] = 'field'
    print('distinct identifier escapes:', len(counts))
    print('methods:', sum(1 for v in kinds.values() if v == 'method'),
          'fields:', sum(1 for v in kinds.values() if v == 'field'))
    print('total occurrences:', sum(counts.values()))
    for esc, c in counts.most_common(8):
        print(' ', esc, c, kinds[esc])


if __name__ == '__main__':
    main()
