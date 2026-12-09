"""Resolve each nest host's *current* class name by looking at who instantiates its nested classes."""

import os
import re

ROOT = 'src/main/java'
HASHISH = re.compile(r'^(?:[A-Za-z][A-Za-z0-9]*_)*[0-9A-F]{6}$')
DECL = re.compile(r'^(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+)*(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)', re.M)


def main():
    rows = []
    for line in open('names.tsv', encoding='utf-8'):
        p = line.rstrip('\n').split('\t')
        if len(p) < 8:
            continue
        rows.append(dict(path=p[0], simple=p[1], fqn=p[2], kind=p[3], sup=p[4].split('<')[0],
                         impl=p[5].strip(', '), supers=p[6], nest=p[7].split('.')[-1] if p[7] else ''))
    have = {r['simple'] for r in rows}
    missing = []
    for dp, _, ns in os.walk(ROOT):
        for n in ns:
            if n.endswith('.java') and HASHISH.match(n[:-5]) and n[:-5] not in have:
                missing.append(os.path.join(dp, n))
    print('rows:', len(rows), 'missing hash files:', len(missing))

    # who references each nested class?
    texts = {}
    for dp, _, ns in os.walk(ROOT):
        for n in ns:
            if n.endswith('.java'):
                p = os.path.join(dp, n)
                texts[p] = open(p, encoding='utf-8', errors='surrogateescape').read()

    nested = [r for r in rows if r['nest']]
    resolved = 0
    unknown = {}
    for r in nested:
        pat = re.compile(r'(?<![\w$])' + re.escape(r['simple']) + r'(?![\w$])')
        cands = [p for p, t in texts.items()
                 if p != r['path'] and not HASHISH.match(os.path.basename(p)[:-5]) and pat.search(t)]
        if cands:
            resolved += 1
        else:
            unknown[r['nest']] = unknown.get(r['nest'], 0) + 1
    print('nested rows:', len(nested), 'host resolved via references:', resolved)
    print('unresolved hosts:', len(unknown), list(unknown.items())[:6])
    for p in missing[:6]:
        m = DECL.search(open(p, encoding='utf-8', errors='surrogateescape').read())
        print('missing:', os.path.basename(p), m.group(1) if m else '?')


if __name__ == '__main__':
    main()
