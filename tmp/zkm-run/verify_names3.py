"""Third pass: find body-tier names that the class content contradicts."""
import re, os

DECL = re.compile(r'(?m)^\s*(?:public\s+|final\s+|abstract\s+|static\s+|sealed\s+|non-sealed\s+|strictfp\s+)*'
                  r'(class|interface|enum|record)\s+([\w$]+)([^\{]*)\{')
FIELD = re.compile(r'(?m)^\s*(?:public|protected|private)\s+(?:static\s+|final\s+|volatile\s+|transient\s+)*'
                   r'([\w$.<>\[\], ?]+)\s+([\w$]+)\s*[;=]')
PRIM = {'', 'long', 'boolean', 'int', 'double', 'float', 'byte', 'short', 'char', 'String', 'Object', 'void'}


def info(p):
    t = open(p, encoding='utf-8', errors='surrogateescape').read()
    m = DECL.search(t)
    if not m:
        return None, set(), set(), 'stub' if '$VF: Couldn' in t else 'nodecl'
    sup = {n.strip().split('<')[0].rsplit('.', 1)[-1]
           for n in re.findall(r'(?:extends|implements)\s+([A-Za-z_$][\w$.]*)', m.group(3))}
    fts = {re.sub(r'\s+', '', a) for a, b in FIELD.findall(t)} - PRIM
    return m.group(1), sup, fts, 'decl'


def old_file(new, pkg):
    want = '/' + pkg.replace('.', '/') + '/' + new + '.java'
    found = []
    for dp, _, fns in os.walk('src/main/java'):
        if new + '.java' in fns:
            c = os.path.join(dp, new + '.java').replace('\\', '/')
            if c.endswith(want):
                return c
            found.append(c)
    return found[0] if found else None


rows = [l.rstrip('\n').split('\t') for l in open('zkm-out/class-renames-final.tsv', encoding='utf-8')][1:]
suspects, stubs, agree = [], [], 0
for old, new, how in rows:
    if how != 'body':
        continue
    pkg = old.rsplit('.', 1)[0]
    nf = 'zkm-out/src/' + pkg.replace('.', '/') + '/' + new + '.java'
    if not os.path.exists(nf):
        continue
    nk, ns, nft, state = info(nf)
    if state != 'decl':
        stubs.append((new, state, nf))
        continue
    of = old_file(new, pkg)
    if of is None:
        continue
    ok, os_, oft, ostate = info(of)
    why = []
    if ok and nk != ok:
        why.append(f'kind {nk}!={ok}')
    if ns and os_ and not (ns & os_):
        why.append('super: %s vs %s' % (','.join(sorted(ns))[:40], ','.join(sorted(os_))[:40]))
    if len(nft) >= 3 and len(oft) >= 3 and not (nft & oft):
        why.append(f'fields {len(nft)}/{len(oft)} disjoint')
    if why:
        suspects.append((new, why, nf, of))
    else:
        agree += 1

print(f'body-tier: agree on content {agree}  suspects {len(suspects)}  decompile stubs {len(stubs)}')
print('\nstubs (no code to check):')
for s in stubs:
    print('  ', s[0], s[1], s[2])
print('\nsuspects:')
for s in suspects:
    print('  ', s[0], '|', '; '.join(s[1]))

# a suspect name carries no information we can trust: replace it with the
# deterministic placeholder that build_names.py uses for unmapped classes
reason_of = {}
for s in suspects:
    reason_of.setdefault(s[0], '; '.join(s[1]))

demoted = {}
for old, new, how in rows:
    if how != 'body' or new not in reason_of or old in demoted:
        continue
    hx = ''.join(f'{ord(c):04X}' for c in old.rsplit('.', 1)[-1])[:16]
    demoted[old] = ('C_' + hx, reason_of[new])

with open('zkm-out/name-demotions.tsv', 'w', encoding='utf-8', newline='\n') as f:
    f.write('oldFull\tplaceholder\treason\n')
    for old, (ph, why) in sorted(demoted.items()):
        f.write(f'{old}\t{ph}\t{why}\n')
print(f'\nwrote zkm-out/name-demotions.tsv with {len(demoted)} demotions')
