"""Map each source class to the jar class whose decryptor sites it carries.

The tree's class and file names were renamed after decompilation, and the rename tables that lived
in pipeline/ are gone. The site pairs themselves were not renamed, so the identity of a class can be
recovered from the (n, K) pairs its phantom calls contain: the jar class whose site set contains
them is the class the file came from.

Writes tools/decrypt/class-map.tsv  (source relative path <TAB> jar binary name <TAB> overlap)
"""
import os, re, sys, collections

ROOT = 'src/main/java'
TSV = sys.argv[1] if len(sys.argv) > 1 else 'tmp/zkm-orig.tsv'
OUT = 'tools/decrypt/class-map.tsv'

SITE = re.compile(
    r'(?:[\w$.]+)\s*\(\s*"(?:[^"\\]|\\.)*"\s*,\s*\(int\)(-?\d+)\s*,\s*\(long\)\(0x([0-9A-Fa-f]+)L \^ l\)\s*\)')


def signed64(x):
    x &= (1 << 64) - 1
    return x - (1 << 64) if x >= (1 << 63) else x


jar_sites = collections.defaultdict(set)
for line in open(TSV, encoding='utf-8'):
    p = line.rstrip('\n').split('\t')
    if len(p) < 8:
        continue
    jar_sites[p[0]].add((int(p[4]), int(p[5])))

jar_index = collections.defaultdict(set)          # (n, K) -> jar classes
for cls, sites in jar_sites.items():
    for site in sites:
        jar_index[site].add(cls)

rows = []
exact = ambiguous = none = 0
for d, _, fs in os.walk(ROOT):
    for f in fs:
        if not f.endswith('.java'):
            continue
        path = os.path.join(d, f)
        rel = os.path.relpath(path, ROOT).replace(os.sep, '/')
        src = open(path, encoding='utf-8', errors='surrogateescape').read()
        sites = {(int(m.group(1)), signed64(int(m.group(2), 16))) for m in SITE.finditer(src)}
        if not sites:
            continue
        votes = collections.Counter()
        for site in sites:
            for cls in jar_index.get(site, ()):
                votes[cls] += 1
        if not votes:
            none += 1
            continue
        best = votes.most_common(2)
        cls, overlap = best[0]
        if len(best) > 1 and best[1][1] == overlap:
            ambiguous += 1
        else:
            exact += 1
        rows.append((rel, cls, overlap, len(sites)))

with open(OUT, 'w', encoding='utf-8') as out:
    for rel, cls, overlap, total in rows:
        out.write('%s\t%s\t%d\t%d\n' % (rel, cls, overlap, total))

print('files with sites:', len(rows) + none)
print('mapped:', exact, 'ambiguous:', ambiguous, 'no jar class:', none)
print('full-overlap files:', sum(1 for r in rows if r[2] == r[3]))
print('partial-overlap examples:',
      [(r[0].split('/')[-1], r[2], r[3]) for r in rows if r[2] != r[3]][:6])
