#!/usr/bin/env python3
"""Second naming signal: match classes by their string constants.

step2.jar is the cracked jar after the ZKM rewrite, so its string constants are plaintext.
dist/RusherHack-2.0.8-deobf-v13.jar is a different build of the same client, so the two share
literals even where the bytecode has drifted. Mutual-best Jaccard matching, then readable names
come from renames.tsv.

Writes tmp/string-bridge.tsv: unicodeFull \t distFull \t score \t literals
"""
import io, os, sys, zipfile, collections

os.chdir(os.path.dirname(os.path.abspath(__file__)) + '/../..')

CP_TRACK = 0


def utf8_constants(data):
    """Return the class's CONSTANT_String values (tag 8 -> Utf8)."""
    if data[:4] != b'\xca\xfe\xba\xbe':
        return set()
    cp = {}
    strings = set()
    count = int.from_bytes(data[8:10], 'big')
    i = 1
    p = 10
    while i < count:
        tag = data[p]
        p += 1
        if tag == 1:
            ln = int.from_bytes(data[p:p + 2], 'big')
            p += 2
            cp[i] = data[p:p + ln].decode('utf-8', 'replace')
            p += ln
        elif tag in (3, 4):
            p += 4
        elif tag in (5, 6):
            p += 8
            i += 1
        elif tag in (7, 8, 16, 19, 20):
            if tag == 8:
                idx = int.from_bytes(data[p:p + 2], 'big')
                strings.add(idx)
            p += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            p += 4
        elif tag == 15:
            p += 3
        else:
            return set()
        i += 1
    out = set()
    for idx in strings:
        s = cp.get(idx)
        if s and 4 <= len(s) <= 120 and all(32 <= ord(c) < 127 for c in s):
            out.add(s)
    return out


def jar_literals(path, keep=None):
    out = {}
    with zipfile.ZipFile(path) as z:
        for n in z.namelist():
            if not n.endswith('.class') or n.startswith('META-INF'):
                continue
            full = n[:-6].replace('/', '.')
            if keep is not None and not keep(full):
                continue
            try:
                set_ = utf8_constants(z.read(n))
            except Exception:
                continue
            if set_:
                out[full] = set_
    return out


uni = jar_literals('zkm-out/step2.jar', keep=lambda f: not all(ord(c) < 128 for c in f.rsplit('.', 1)[-1]))
dis = jar_literals('dist/RusherHack-2.0.8-deobf-v13.jar')
print("unicode classes with literals:", len(uni), " dist classes with literals:", len(dis))

# inverted index literal -> dist classes
inv = collections.defaultdict(set)
for cls, lits in dis.items():
    for l in lits:
        inv[l].add(cls)

rows = []
for cls, lits in uni.items():
    hits = collections.Counter()
    for l in lits:
        for c in inv.get(l, ()):
            hits[c] += 1
    if not hits:
        continue
    best = max(hits.values())
    cands = [c for c, n in hits.items() if n == best]
    if len(cands) != 1:
        continue
    c = cands[0]
    score = best / len(lits)
    rows.append((cls, c, score, best, len(lits)))

# keep mutual-best only
by_dist = collections.defaultdict(list)
for cls, c, score, best, nl in rows:
    by_dist[c].append((best, cls))
final = []
for cls, c, score, best, nl in rows:
    tops = by_dist[c]
    mx = max(t for t, _ in tops)
    winners = [x for t, x in tops if t == mx]
    if len(winners) == 1 and winners[0] == cls and best >= 2:
        final.append((cls, c, score, best))

with open('tmp/string-bridge.tsv', 'w', encoding='utf-8', newline='\n') as f:
    f.write("unicodeFull\tdistFull\tscore\tliterals\n")
    for cls, c, score, best in sorted(final, key=lambda r: -r[2]):
        f.write(f"{cls}\t{c}\t{score:.2f}\t{best}\n")

print("mutual-best string matches:", len(final))
for r in sorted(final, key=lambda r: -r[2])[:5]:
    print(f"  {r[0]} -> {r[1]}  score={r[2]:.2f} lits={r[3]}")
