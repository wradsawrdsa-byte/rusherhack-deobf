#!/usr/bin/env python3
"""Build zkm-out/class-renames.tsv: unicode class name -> readable legal name.

  tmp/sig-orig.tsv   cracked jar: full class name -> structural signature
  tmp/sig-dist.tsv   dist jar:    full class name -> structural signature
  renames.tsv        dist class simple name -> readable simple name

Join, strongest first; each step only takes classes still unmapped:
  1. exact (hash, fields, methods), unique on both sides
  2. same, but falling back to a unique hash with equal field/method counts
  3. deterministic `C_<hex>` from the code points
"""
import collections, os, unicodedata

os.chdir(os.path.dirname(os.path.abspath(__file__)) + '/../..')


def load(p):
    rows = []
    for ln in open(p, encoding='utf-8', errors='replace'):
        parts = ln.rstrip('\r\n').split('\t')
        if len(parts) >= 4 and parts[0]:
            rows.append(parts[:4])
    return rows


def simple(full):
    return full.rsplit('.', 1)[-1]


def ok_ident(s):
    if not s:
        return False
    if not (unicodedata.category(s[0]).startswith('L') or s[0] in '_$'):
        return False
    return all(unicodedata.category(c).startswith(('L', 'N', 'M')) or c in '_$' for c in s[1:])


orig = load('tmp/sig-orig.tsv')
dist = load('tmp/sig-dist.tsv')
ren = {}
for ln in open('renames.tsv', encoding='utf-8', errors='replace'):
    a, _, b = ln.rstrip('\r\n').partition('\t')
    if a and b:
        ren[a.strip()] = b.strip()


def readable(full):
    pkg, _, s = full.rpartition('.')
    new = ren.get(s, s)
    return f"{pkg}.{new}" if pkg else new


key3, key1 = collections.defaultdict(list), collections.defaultdict(list)
for r in dist:
    key3[(r[1], r[2], r[3])].append(r[0])
    key1[r[1]].append(r[0])

targets = [r for r in orig if not all(ord(c) < 128 for c in r[0])]
mapped, prov = {}, {}

for r in targets:                                     # 1: exact, unique
    c = key3.get((r[1], r[2], r[3]), [])
    if len(c) == 1:
        n = readable(c[0])
        if all(ord(x) < 128 for x in n) and ok_ident(simple(n)):
            mapped[r[0]], prov[r[0]] = n, 'exact'

for r in targets:                                     # 2: unique hash
    if r[0] in mapped:
        continue
    c = key1.get(r[1], [])
    if len(c) == 1:
        n = readable(c[0])
        if all(ord(x) < 128 for x in n) and ok_ident(simple(n)):
            mapped[r[0]], prov[r[0]] = n, 'hash'

for r in targets:                                     # 3: fallback
    if r[0] in mapped:
        continue
    pkg, _, s = r[0].rpartition('.')
    hx = ''.join(f'{ord(c):04X}' for c in s)[:16]
    mapped[r[0]] = f"{pkg}.C_{hx}" if pkg else f"C_{hx}"
    prov[r[0]] = 'fallback'

# break any simple-name collision inside a package
used = collections.defaultdict(set)
final = {}
for old in sorted(mapped):
    full = mapped[old]
    pkg = full.rpartition('.')[0]
    s = simple(full)
    base, n = s, 1
    while s in used[pkg]:
        n += 1
        s = f"{base}_{n}"
    used[pkg].add(s)
    final[old] = f"{pkg}.{s}" if pkg else s

with open('zkm-out/class-renames.tsv', 'w', encoding='utf-8', newline='\n') as f:
    f.write("oldFull\tnewFull\thow\n")
    for old in sorted(final):
        f.write(f"{old}\t{final[old]}\t{prov[old]}\n")

c = collections.Counter(prov.values())
print("targets:", len(targets), dict(c))
print("distinct new simple names:", len({simple(v) for v in final.values()}))
for old in list(sorted(final))[:5]:
    print(f"  {old}  ->  {final[old]}   [{prov[old]}]")
