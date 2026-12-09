"""Check body-hash class names against the readable old CFR tree.

For every rename that came from the body-hash bridge, find the class with that
name in rusherdeobf/src/main/java (the CFR decompile of the dist jar, which has
readable names) and compare what the two classes contain:
  * kind (class / interface / enum / record)
  * string literals (independent of the opcode hashes the bridge used)
  * method-parameter shapes, as a cheap structural fingerprint

A body-tier name that disagrees with its namesake is wrong: demote it.
"""
import os, re, sys, collections

OLD = 'src/main/java'                 # CFR tree of the dist jar: readable names
NEW = 'zkm-out/src'                   # renamed tree
FINAL = 'zkm-out/class-renames-final.tsv'

STR = re.compile(r'"((?:[^"\\\n]|\\.){2,})"')
DECL = re.compile(r'(?m)^\s*(?:public\s+|final\s+|abstract\s+|static\s+|sealed\s+|non-sealed\s+)*'
                  r'(class|interface|enum|record)\s+([\w$]+)')
# a method/constructor declaration: name(param list) followed by { or throws
METHOD = re.compile(r'(?m)^\s*(?:@\w+\s*)?(?:public\s+|protected\s+|private\s+|static\s+|final\s+|'
                    r'abstract\s+|synchronized\s+|native\s+|default\s+|strictfp\s+)*'
                    r'[\w$.<>\[\], ?]+\s+(\w+)\s*\(([^)]*)\)\s*(?:throws [\w$., ]+)?\{?')
CTOR = re.compile(r'(?m)^\s*(?:public\s+|protected\s+|private\s+)([\w$]+)\s*\(([^)]*)\)\s*\{')


def read(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def kind_of(text):
    m = DECL.search(text)
    return m.group(1) if m else '?'


def strings_of(text):
    return {m.group(1) for m in STR.finditer(text) if not m.group(1).startswith(('Ljava', '(', '['))}


def params_of(text):
    """multiset of 'name/arity' shapes, the part of a signature a rename cannot change"""
    out = collections.Counter()
    for rx in (METHOD, CTOR):
        for m in rx.finditer(text):
            name, params = m.group(1), m.group(2).strip()
            arity = 0 if not params else params.count(',') + 1
            out[(name, arity)] += 1
    return out


def shapes_by_arity(text):
    return collections.Counter(a for (_, a) in params_of(text))


def main():
    ren = [l.rstrip('\n').split('\t') for l in open(FINAL, encoding='utf-8')][1:]
    body = [r for r in ren if r[2] == 'body']

    # index the old tree by simple name
    old = collections.defaultdict(list)
    for dp, _, fns in os.walk(OLD):
        for f in fns:
            if f.endswith('.java'):
                old[f[:-5]].append(os.path.join(dp, f))

    rows, miss = [], []
    for old_full, new, how in body:
        pkg = old_full.rsplit('.', 1)[0]
        cands = old.get(new, [])
        # prefer the namesake in the same package
        same = [c for c in cands if c.replace('\\', '/').endswith('/' + pkg.replace('.', '/') + '/' + new + '.java')]
        pick = (same or cands)[0] if (same or cands) else None
        newfile = os.path.join(NEW, pkg.replace('.', '/'), new + '.java')
        if not os.path.exists(newfile) or pick is None:
            miss.append((old_full, new, newfile if not os.path.exists(newfile) else pick))
            continue
        nt, ot = read(newfile), read(pick)
        ns, os_ = strings_of(nt), strings_of(ot)
        common = ns & os_
        ratio = (len(common) / len(ns | os_)) if (ns | os_) else -1.0
        rows.append((old_full, new, kind_of(nt), kind_of(ot), len(ns), len(os_), len(common),
                     round(ratio, 3), pick, shapes_by_arity(nt) == shapes_by_arity(ot)))

    print(f'body-tier renames: {len(body)}  compared: {len(rows)}  no namesake/file: {len(miss)}')
    if miss:
        print('  unmatched:')
        for m in miss[:10]:
            print('   ', m[0], '->', m[1], m[2])

    kindbad = [r for r in rows if r[2] != r[3]]
    print(f'kind disagreement: {len(kindbad)}')
    for r in kindbad[:15]:
        print(f'    {r[1]:24s} new={r[2]:9s} old={r[3]:9s} {r[0]}')

    # names whose literal sets barely touch are the suspects
    weak = [r for r in rows if r[7] >= 0 and r[7] < 0.5 and min(r[4], r[5]) >= 3]
    weak.sort(key=lambda r: r[7])
    print(f'\nweak literal overlap (<0.5, both sides have >=3 strings): {len(weak)}')
    for r in weak[:40]:
        print(f'    {r[1]:24s} new={r[4]:3d} old={r[5]:3d} common={r[6]:3d} ratio={r[7]:.2f}  {r[0]}')

    empty = [r for r in rows if r[4] == 0]
    print(f'\nno string literals on the new side (cannot judge by literals): {len(empty)}')

    with open('tmp/name-verify.tsv', 'w', encoding='utf-8', newline='\n') as f:
        f.write('oldFull\tnewSimplement\tkindNew\tkindOld\tstrNew\tstrOld\tstrCommon\tratio\toldFile\tsameArityShape\n'
                .replace('newSimplement', 'newSimple'))
        for r in sorted(rows):
            f.write('\t'.join(map(str, r)) + '\n')
    print('\nwrote tmp/name-verify.tsv')


main()
