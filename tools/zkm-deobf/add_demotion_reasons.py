"""Fill the reason column of name-demotions.tsv from the verification log.

Old unicode name -> body-bridge target -> the readable name that was applied
(renames.tsv) -> the reason verify_names3.py recorded for that readable name.
"""
import re, os

rows = [l.rstrip('\n').split('\t') for l in open('zkm-out/name-demotions.tsv', encoding='utf-8')][1:]
bridge = {}
for ln in open('tmp/body-bridge.tsv', encoding='utf-8'):
    p = ln.rstrip('\n').split('\t')
    if len(p) >= 4 and p[0] != 'unicodeFull':
        bridge[p[0]] = p[1]

ren = {}
for ln in open('renames.tsv', encoding='utf-8', errors='replace'):
    p = ln.rstrip('\n').split('\t')
    if len(p) >= 2:
        ren[p[0]] = p[1]

why = {}
log = open('zkm-out/logs/name-verify3.log', encoding='utf-8', errors='replace').read()
for m in re.finditer(r'^   (\S+) \| (.+)$', log, re.M):
    why.setdefault(m.group(1), m.group(2))

out, missing = [], []
for r0 in rows:
    old, ph = r0[0], r0[1]
    dist = bridge.get(old, '')
    name = ren.get(dist.rsplit('.', 1)[-1], dist.rsplit('.', 1)[-1])
    r = why.get(name, '')
    if not r:
        missing.append((old, name))
    out.append((old, ph, r, name))

with open('zkm-out/name-demotions.tsv', 'w', encoding='utf-8', newline='\n') as f:
    f.write('oldFull\tplaceholder\treason\tdroppedName\n')
    for old, ph, r, name in out:
        f.write(f'{old}\t{ph}\t{r}\t{name}\n')
print(f'rows: {len(out)}  with a reason: {sum(1 for r in out if r[2])}')
for m in missing[:5]:
    print('  no reason matched:', m)
