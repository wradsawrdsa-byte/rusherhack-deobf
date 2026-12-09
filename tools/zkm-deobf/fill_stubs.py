"""Replace the comment-only Vineflower stubs with real bodies from CFR.

98 classes made Vineflower throw (`VarDefinitionHelper` NPE), so it wrote a file that
holds nothing but the stack trace. CFR 0.152 decompiles the same class from step2.jar
without trouble, so for each stub we take CFR's body, fix the names (class declaration,
constructor, obfuscated references) and put it in place of the stub.

Usage: fill_stubs.py [--apply]
"""
import os, re, sys, collections

SRC = 'zkm-out/src'
CFR = 'tmp/cfr-all'
MAP = 'zkm-out/class-renames-final.tsv'
DEMOT = 'zkm-out/name-demotions.tsv'
UNESC = re.compile(r'\\u([0-9a-fA-F]{4})')
STUB = 'VF: Couldn'


def read(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def unescape(t):
    return UNESC.sub(lambda m: chr(int(m.group(1), 16)), t)


def main():
    apply = '--apply' in sys.argv

    # (package, current simple name) -> name the class had in the jar
    oldname = {}
    for ln in open(MAP, encoding='utf-8'):
        p = ln.rstrip('\n').split('\t')
        if len(p) >= 3 and p[0] != 'oldFull':
            oldname[(p[0].rsplit('.', 1)[0], p[1])] = p[0].rsplit('.', 1)[-1]
    for ln in open(DEMOT, encoding='utf-8'):
        p = ln.rstrip('\n').split('\t')
        if len(p) >= 2 and p[0] != 'oldFull':
            oldname[(p[0].rsplit('.', 1)[0], p[1])] = p[0].rsplit('.', 1)[-1]

    # simple name in the jar -> current name in the tree (for references).
    # CFR capitalises the first letter of a class name, so both spellings are kept.
    cls_map = collections.defaultdict(set)
    for (pkg, new), old in oldname.items():
        cls_map[old].add(new)
        cls_map[old[:1].upper() + old[1:]].add(new)

    def find_cfr(path_dir, old):
        for v in (old, old[:1].upper() + old[1:]):
            p = os.path.join(CFR, path_dir, v + '.java')
            if os.path.exists(p):
                return p
        return None

    stubs = []
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if f.endswith('.java'):
                p = os.path.join(dp, f)
                if STUB in read(p):
                    stubs.append(p)
    print(f'stubs: {len(stubs)}')

    done, failed = [], []
    for p in stubs:
        pkg = os.path.relpath(os.path.dirname(p), SRC).replace(os.sep, '.').replace('/', '.')
        new = os.path.basename(p)[:-5]
        old = oldname.get((pkg, new), new)
        src = find_cfr(pkg.replace('.', '/'), old)
        if not src:
            failed.append((p, 'no CFR file for ' + old))
            continue
        text = unescape(read(src))
        # the class keeps the name the tree gave it, and so does its constructor.
        # Take the name from the declaration: CFR may have capitalised it.
        m = re.search(r'\b(?:class|interface|enum)\s+([\w$]+)', text)
        declared = m.group(1) if m else old
        text = re.sub(r'(?<![\w$])' + re.escape(declared) + r'(?![\w$])', new, text)
        # other obfuscated class references get the name the tree uses
        for o, news in cls_map.items():
            if len(news) == 1 and o != old:
                text = re.sub(r'(?<![\w$])' + re.escape(o) + r'(?![\w$])', next(iter(news)), text)
        if f'class {new}' not in text and f'interface {new}' not in text and f'enum {new}' not in text:
            failed.append((p, 'no declaration after rename'))
            continue
        done.append((p, text, len(text.splitlines())))
        if apply:
            with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write(text)

    print(f'replaced: {len(done)}  failed: {len(failed)}  '
          f'lines restored: {sum(d[2] for d in done)}')
    for p, why in failed:
        print('  FAIL', os.path.relpath(p, SRC), '|', why)
    if apply:
        with open('zkm-out/stubs-refilled.tsv', 'w', encoding='utf-8', newline='\n') as f:
            f.write('file\tlines\n')
            for p, _, n in done:
                f.write(f'{os.path.relpath(p, SRC)}\t{n}\n')
        print('wrote zkm-out/stubs-refilled.tsv')


main()
