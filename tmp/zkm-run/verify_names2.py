"""Second, decryption-independent check of body-tier names.

String literals are useless here: the old CFR tree keeps the deobfuscated strings as
raw data arrays, while the new tree inlines them. What does survive both pipelines is
the *set of types the class touches* — its imports, its supertype and its field types.
The body-hash bridge never looked at any of that, so this is an independent signal.

Reports, per body-tier rename: new file, declared kind and supertypes, and the overlap
between the new file's imports and the old namesake's imports.
"""
import os, re, collections, json

NEW, OLD = 'zkm-out/src', 'src/main/java'
FINAL = 'zkm-out/class-renames-final.tsv'
IMP = re.compile(r'(?m)^\s*import\s+(?:static\s+)?([\w.$]+)\s*;')
HEADER = re.compile(r'(?m)^\s*(class|interface|enum|record)\s+([\w$]+)([^{;]*)\{')


def read(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def imports(text):
    out = set()
    for f in IMP.findall(text):
        s = f.rsplit('.', 1)[-1]
        if s.startswith('class_') or s.startswith('C_') or len(s) < 2:
            continue
        out.add(s)
    return out


def header(text):
    m = HEADER.search(text)
    if not m:
        return '?', ''
    kind, _, rest = m.group(1), m.group(2), m.group(3)
    sups = re.findall(r'(?:extends|implements)\s+([\w$<>,.\s]+?)(?=\s+implements|\s*$)', rest)
    names = [n.strip().split('<')[0].rsplit('.', 1)[-1] for s in sups for n in s.split(',')]
    return kind, ','.join(n for n in names if n)


def main():
    ren = [l.rstrip('\n').split('\t') for l in open(FINAL, encoding='utf-8')][1:]
    old = collections.defaultdict(list)
    for dp, _, fns in os.walk(OLD):
        for f in fns:
            if f.endswith('.java'):
                old[f[:-5]].append(os.path.join(dp, f))

    rows = []
    for old_full, new, how in ren:
        if how != 'body':
            continue
        pkg = old_full.rsplit('.', 1)[0]
        nf = os.path.join(NEW, pkg.replace('.', '/'), new + '.java')
        if not os.path.exists(nf):
            continue
        same = [c for c in old.get(new, []) if c.replace('\\', '/').endswith('/' + pkg.replace('.', '/') + '/' + new + '.java')]
        pick = (same or old.get(new) or [None])[0]
        nt = read(nf)
        nk, ns = header(nt)
        ni = imports(nt)
        if pick is None:
            rows.append((new, nk, ns, '', '', 0, 0, -1.0, ''))
            continue
        ot = read(pick)
        ok, os_ = header(ot)
        oi = imports(ot)
        common = ni & oi
        ratio = len(common) / len(ni | oi) if (ni | oi) else -1.0
        rows.append((new, nk, ns, ok, os_, len(ni), len(oi), round(ratio, 3), pick))

    known = [r for r in rows if r[7] >= 0]
    weak = sorted([r for r in known if r[7] < 0.34], key=lambda r: r[7])
    print(f'body-tier rows: {len(rows)}  with a namesake to compare: {len(known)}')
    print(f'name has no namesake in the old tree: {len(rows) - len(known)}')
    print(f'import overlap < 0.34: {len(weak)}')
    for r in weak[:25]:
        print(f'  {r[0]:24s} new[{r[1]} extends {r[2]}] old[{r[3]} extends {r[4]}] imports {r[5]}/{r[6]} ovl={r[7]:.2f}')
    strong = sorted(known, key=lambda r: -r[7])[:10]
    print('\nstrongest agreements (sanity):')
    for r in strong:
        print(f'  {r[0]:24s} new[{r[1]} extends {r[2]}] old[{r[3]} extends {r[4]}] imports {r[5]}/{r[6]} ovl={r[7]:.2f}')

    with open('tmp/name-verify2.tsv', 'w', encoding='utf-8', newline='\n') as f:
        f.write('new\tkindNew\tsupNew\tkindOld\tsupOld\timpNew\timpOld\toverlap\toldFile\n')
        for r in sorted(rows, key=lambda r: (r[7] < 0, r[7])):
            f.write('\t'.join(map(str, r)) + '\n')
    print('\nwrote tmp/name-verify2.tsv')


main()
