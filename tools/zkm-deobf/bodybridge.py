#!/usr/bin/env python3
"""Class bridge from method bodies: an exact opcode-sequence hash per method is a strong
identity signal, so count shared body hashes per class pair and keep mutually-best unique ones.

in : tmp/body-orig.tsv, tmp/body-dist.tsv   (class -> body hash per line)
out: tmp/body-bridge.tsv                    unicodeFull, distFull, shared, coverage
"""
import collections, os

os.chdir(os.path.dirname(os.path.abspath(__file__)) + '/../..')


def load(p):
    d = collections.defaultdict(set)
    for ln in open(p, encoding='utf-8', errors='replace'):
        parts = ln.rstrip('\r\n').split('\t')
        if len(parts) >= 2 and parts[0]:
            d[parts[0]].add(parts[1])
    return d


orig = load('tmp/body-orig.tsv')
dist = load('tmp/body-dist.tsv')
print("orig classes:", len(orig), "dist classes:", len(dist))

inv = collections.defaultdict(set)
for cls, hs in dist.items():
    for h in hs:
        inv[h].add(cls)

pairs = collections.defaultdict(int)
for cls, hs in orig.items():
    if all(ord(c) < 128 for c in cls.rsplit('.', 1)[-1]):
        continue
    hits = collections.Counter()
    for h in hs:
        for c in inv.get(h, ()):
            hits[c] += 1
    for c, n in hits.items():
        pairs[(cls, c)] = n

best_for_orig = collections.defaultdict(list)
for (o, d), n in pairs.items():
    best_for_orig[o].append((n, d))
best_for_dist = collections.defaultdict(list)
for (o, d), n in pairs.items():
    best_for_dist[d].append((n, o))

out = []
for (o, d), n in pairs.items():
    if n < 1:
        continue
    om = max(best_for_orig[o])
    dm = max(best_for_dist[d])
    if om == (n, d) and dm == (n, o):
        cov = n / max(1, len(orig[o]))
        out.append((o, d, n, cov))

with open('tmp/body-bridge.tsv', 'w', encoding='utf-8', newline='\n') as f:
    f.write("unicodeFull\tdistFull\tshared\tcoverage\n")
    for o, d, n, cov in sorted(out, key=lambda r: (-r[3], -r[2])):
        f.write(f"{o}\t{d}\t{n}\t{cov:.2f}\n")

print("mutual-best body pairs:", len(out))
for r in sorted(out, key=lambda r: (-r[3], -r[2]))[:6]:
    print(f"  {r[0]} -> {r[1]}  shared={r[2]} cov={r[3]:.2f}")
