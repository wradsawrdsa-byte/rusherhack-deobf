"""Fill stub files from a Vineflower run that had the full library classpath.

Those 20 classes made Vineflower throw without a classpath. With all 112 jars on `-e` it
writes bodies instead. One came out as clean Java, three need a small repair, the rest are
still broken. This script handles the four that are worth taking:

* renames the class and its constructor to the tree name, and maps obfuscated references
* turns the leftover `varN.<init>(...)` call into `super(...)` when `varN` is `this`
* parses each result before it writes, and writes nothing that does not parse

Usage: fill_vf_stubs.py [--apply]
"""
import os, re, subprocess, sys, collections

SRC = 'zkm-out/src'
VF = 'tmp/vf20'
MAP = 'zkm-out/class-renames-final.tsv'
DEMOT = 'zkm-out/name-demotions.tsv'
IDMAP = 'zkm-out/identifier-renames.tsv'
KINDS = 'zkm-out/placeholder-kinds.tsv'
JAVAC = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.13.10002-hotspot/bin/javac'
CP = 'libs/client-intermediary.jar;libs/rusher-aliases.jar'

JOBS = [
    ('org/rusherhack/client/impl/ù.java', 'org/rusherhack/client/impl/Module_AF9E7C.java'),
    ('org/rusherhack/client/impl/º.java', 'org/rusherhack/client/impl/Rusherhack$130.java'),
    ('org/rusherhack/client/impl/Ÿ.java', 'org/rusherhack/client/impl/URLClassLoaderImpl.java'),
    ('org/rusherhack/client/api/ui/hud/HudHandlerBase.java',
     'org/rusherhack/client/api/ui/hud/HudHandlerBase.java'),
]


def read(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def word(name):
    return r'(?<![\w$])' + re.escape(name) + r'(?![\w$])'


def parse_errors(path):
    r = subprocess.run([JAVAC, '-J-Dfile.encoding=UTF-8', '-proc:none', '-nowarn',
                        '-XDshould-stop.ifError=PARSE', '-XDshould-stop.ifNoError=PARSE',
                        '-d', 'tmp/parsevfsingle', '-cp', CP, path],
                       capture_output=True, text=True, encoding='utf-8', errors='replace')
    return r.stdout.count('Fehler') + r.stderr.count('Fehler'), r.stdout + r.stderr


def main():
    apply = '--apply' in sys.argv

    # (package, current simple name) -> simple name in the jar
    oldname = {}
    for ln in open(MAP, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 3:
            oldname[(p[0].rsplit('.', 1)[0], p[1])] = p[0].rsplit('.', 1)[-1]
    for ln in open(DEMOT, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 2:
            oldname[(p[0].rsplit('.', 1)[0], p[1])] = p[0].rsplit('.', 1)[-1]

    # jar name -> tree name, both spellings (CFR capitalised the first letter)
    cls_map = collections.defaultdict(set)
    for (pkg, new), old in oldname.items():
        cls_map[old].add(new)
        cls_map[old[:1].upper() + old[1:]].add(new)

    idmap = [ln.split('\t') for ln in open(IDMAP, encoding='utf-8').read().splitlines()[1:]]
    kinds = {}
    for ln in open(KINDS, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 3:
            kinds[p[0]] = p[2]

    for vf_rel, tree_rel in JOBS:
        vf_path = os.path.join(VF, vf_rel)
        tree_path = os.path.join(SRC, tree_rel)
        text = read(vf_path)
        pkg, _, new = tree_rel[:-5].rpartition('/')
        pkg_dots = pkg.replace('/', '.')
        old = oldname.get((pkg_dots, new), new)

        m = re.search(r'\b(?:class|interface|enum)\s+([\w$]+)', text)
        declared = m.group(1) if m else old
        text = re.sub(word(declared), new, text)
        for o, news in cls_map.items():
            if len(news) == 1 and o != declared:
                text = re.sub(word(o), next(iter(news)), text)
        for row in idmap:
            if len(row) >= 2 and row[2] == 'placeholder':
                text = re.sub(word(row[0]), row[1], text)
        for old_c, new_c in kinds.items():
            if old_c in text:
                text = re.sub(word(old_c), new_c, text)

        # `varN.<init>(...)` where varN is `this`: it is the superclass call
        n_fix = 0
        for var in set(re.findall(r'(\w+)\./\* \$VF: Unable to resugar constructor \*/<init>\(', text)):
            if not re.search(r'\b' + re.escape(var) + r'\s*=\s*this\s*;', text):
                continue
            pattern = re.escape(var) + r'\./\* \$VF: Unable to resugar constructor \*/<init>\((.*)\);'
            text, k = re.subn(pattern, r'super(\1);', text)
            n_fix += k

        out = os.path.join('tmp/vf-fixed', tree_rel)
        os.makedirs(os.path.dirname(out), exist_ok=True)
        open(out, 'w', encoding='utf-8', errors='surrogateescape', newline='').write(text)
        errs, log = parse_errors(out)
        status = 'clean' if errs == 0 else f'{errs} errors'
        print(f'{tree_rel}: {status}  (super fixes: {n_fix}, lines: {len(text.splitlines())})')
        if errs:
            print('\n'.join(log.splitlines()[:4]))
            continue
        if apply:
            with open(tree_path, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write(text)
            print('  written')
    if apply:
        with open('zkm-out/stubs-vf-filled.tsv', 'w', encoding='utf-8', newline='\n') as f:
            f.write('file\tsource\n')
            for vf_rel, tree_rel in JOBS:
                f.write(f'{tree_rel}\t{VF}/{vf_rel}\n')


main()
