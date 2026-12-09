#!/usr/bin/env python3
"""Give the non-ASCII classes in zkm-out/src readable legal names and rewrite every reference.

Name sources, strongest first:
  signature bridge (build_names.py)   exact structural match against the dist jar
  string bridge   (tmp/string-bridge.tsv)   mutual-best match on decrypted string literals
  fallback        `C_<hex>` from the code points

Applies to: file names, class/record/interface declarations, constructor names, every qualified
and unqualified reference, and import statements. `--dry-run` reports without writing.
"""
import collections, os, re, sys, unicodedata

os.chdir(os.path.dirname(os.path.abspath(__file__)) + '/../..')
DRY = '--dry-run' in sys.argv
SRC = 'zkm-out/src'

WORD = lambda s: re.compile(r'(?<![\w$])' + re.escape(s) + r'(?![\w$])')


def simple(f):
    return f.rsplit('.', 1)[-1]


def is_ascii(s):
    return all(ord(c) < 128 for c in s)


def ok_ident(s):
    return bool(s) and (unicodedata.category(s[0]).startswith('L') or s[0] in '_$') and \
        all(unicodedata.category(c).startswith(('L', 'N', 'M')) or c in '_$' for c in s[1:])


ren = {}
for ln in open('renames.tsv', encoding='utf-8', errors='replace'):
    a, _, b = ln.rstrip('\r\n').partition('\t')
    if a and b:
        ren[a.strip()] = b.strip()

# classes actually present in the tree, with package
DECL = re.compile(r'(?m)^\s*(?:public\s+|final\s+|abstract\s+|static\s+|sealed\s+|non-sealed\s+)*'
                  r'(?:class|interface|enum|record)\s+([\w$]+)')

present = {}       # (pkg, file stem) -> path
files = []         # (pkg, declaredName, path)
for dp, _, fns in os.walk(SRC):
    rel = os.path.relpath(dp, SRC).replace('\\', '/').replace('/', '.')
    pkg = '' if rel in ('.', '') else rel
    for f in fns:
        if not f.endswith('.java'):
            continue
        path = os.path.join(dp, f)
        present[(pkg, f[:-5])] = path
        head = open(path, encoding='utf-8', errors='surrogateescape').read(6000)
        m = DECL.search(head)
        files.append((pkg, m.group(1) if m else f[:-5], path))

# a class is a rename target when the name it *declares* is non-ASCII
# (Vineflower sometimes named the file after the enclosing class, so stems lie)
targets = {}
for pkg, decl, path in files:
    if not is_ascii(decl):
        targets[(pkg, decl)] = path
print(f"non-ascii class declarations in the tree: {len(targets)}")

final, prov = {}, {}

# 0. names the class content contradicted (see verify_names3.py) keep no name at all: a
# deterministic placeholder beats a wrong readable name
DEMOTED = {}
if os.path.exists('zkm-out/name-demotions.tsv'):
    for ln in open('zkm-out/name-demotions.tsv', encoding='utf-8'):
        p = ln.rstrip('\r\n').split('\t')
        if len(p) >= 2 and p[0] != 'oldFull':
            DEMOTED[p[0]] = p[1]

# 1. signature bridge
for ln in open('zkm-out/class-renames.tsv', encoding='utf-8', errors='replace'):
    p = ln.rstrip('\r\n').split('\t')
    if len(p) < 3 or p[0] == 'oldFull':
        continue
    old_full, new_full, tier = p[0], p[1], p[2]
    key = (old_full.rpartition('.')[0], simple(old_full))
    if key in targets and tier in ('exact', 'hash') and is_ascii(simple(new_full)):
        final[key], prov[key] = simple(new_full), 'sig'

# 2. method-body bridge (exact opcode-sequence hashes), coverage >= 0.5
if os.path.exists('tmp/body-bridge.tsv'):
    for ln in open('tmp/body-bridge.tsv', encoding='utf-8', errors='replace'):
        p = ln.rstrip('\r\n').split('\t')
        if len(p) < 4 or p[0] == 'unicodeFull':
            continue
        try:
            if float(p[3]) < 0.5 or int(p[2]) < 2:
                continue
        except ValueError:
            continue
        pkg, _, s = p[0].rpartition('.')
        key = (pkg, s)
        if key in targets and key not in final:
            new = ren.get(simple(p[1]), simple(p[1]))
            if is_ascii(new) and ok_ident(new):
                final[key], prov[key] = new, 'body'

# 3. the project's own runtime->tree chain (CONFIRMED / PARTIAL only)
if os.path.exists('tmp/name-chain.tsv'):
    for ln in open('tmp/name-chain.tsv', encoding='utf-8', errors='replace'):
        p = ln.rstrip('\r\n').split('\t')
        if len(p) < 3 or p[0] == 'runtimeClass' or p[1] in ('-', ''):
            continue
        if p[2] not in ('CONFIRMED', 'PARTIAL'):
            continue
        pkg, _, s = p[0].rpartition('.')
        key = (pkg, s)
        if key in targets and key not in final:
            new = os.path.basename(p[1])[:-5]
            if is_ascii(new) and ok_ident(new):
                final[key], prov[key] = new, 'chain'

# 3. string bridge
if os.path.exists('tmp/string-bridge.tsv'):
    for ln in open('tmp/string-bridge.tsv', encoding='utf-8', errors='replace'):
        p = ln.rstrip('\r\n').split('\t')
        if len(p) < 4 or p[0] == 'unicodeFull':
            continue
        old_full, dist_full = p[0], p[1]
        key = (old_full.rpartition('.')[0], simple(old_full))
        if key in targets and key not in final:
            new = ren.get(simple(dist_full), simple(dist_full))
            if is_ascii(new) and ok_ident(new):
                final[key], prov[key] = new, 'str'

# 3. fallback
for key in targets:
    if key not in final:
        hx = ''.join(f'{ord(c):04X}' for c in key[1])[:16]
        final[key], prov[key] = f"C_{hx}", 'fallback'

# 4. demotions last: a name the class content contradicted is replaced by a placeholder
for old_full, ph in DEMOTED.items():
    key = (old_full.rpartition('.')[0], simple(old_full))
    if key in targets:
        final[key], prov[key] = ph, 'demoted'

# resolve collisions with each other and with classes already in the package
used = collections.defaultdict(set)
for pkg, decl, _ in files:
    if is_ascii(decl):
        used[pkg].add(decl)
resolved = {}
for key in sorted(final):
    pkg = key[0]
    s, base, n = final[key], final[key], 1
    while s in used[pkg]:
        n += 1
        s = f"{base}_{n}"
    used[pkg].add(s)
    resolved[key] = s

c = collections.Counter(prov.values())
print("names from signatures:", c['sig'], " from bodies:", c['body'],
      " from name-chain:", c['chain'],
      " from string bridge:", c['str'], " placeholders:", c['fallback'],
      " demoted:", c['demoted'])

# per-package maps
pkg_map = collections.defaultdict(dict)
for key, new in resolved.items():
    pkg_map[key[0]][key[1]] = new
# qualified names, usable from any package
qmap = {f"{k[0]}.{k[1]}": f"{k[0]}.{v}" for k, v in resolved.items()}
qpat = re.compile(r'(?<![\w$])(?:' + '|'.join(re.escape(k) for k in sorted(qmap, key=len, reverse=True))
                  + r')(?![\w$])') if qmap else None
qsimple = {k[1]: v for k, v in resolved.items()}
# globally unique simple names may be rewritten unqualified anywhere
occ = collections.Counter(k[1] for k in resolved)
glob = {k[1]: v for k, v in resolved.items() if occ[k[1]] == 1}
IMPORT = re.compile(r'(?m)^\s*import\s+(?:static\s+)?([\w.$]+)\s*;')

# one compiled pattern per package: local mapping wins over the global one
plan = {}
for pkg in {k[0] for k in resolved}:
    m = dict(glob)
    m.update(pkg_map.get(pkg, {}))
    if not m:
        continue
    pat = re.compile(r'(?<![\w$])(?:' + '|'.join(re.escape(k) for k in sorted(m, key=len, reverse=True))
                     + r')(?![\w$])')
    plan[pkg] = (pat, m)
print("packages with a rename plan:", len(plan), flush=True)

renamed_files = 0
rewritten = 0
# every file may reference a renamed class, so walk the whole tree
seen_paths = set()
for pkg, decl, path in files:
    with open(path, encoding='utf-8', errors='surrogateescape') as f:
        text = f.read()
    orig = text
    if qpat is not None:
        text = qpat.sub(lambda mo: qmap[mo.group(0)], text)
    m = {}                      # per-file map: globals, then own package, then imports
    m.update(glob)
    m.update(pkg_map.get(pkg, {}))
    for full in IMPORT.findall(orig):
        pkg2, _, s = full.rpartition('.')
        if (pkg2, s) in resolved:
            m[s] = resolved[(pkg2, s)]        # the import names the exact class
    if m:
        pat = re.compile(r'(?<![\w$])(?:' + '|'.join(re.escape(k) for k in sorted(m, key=len, reverse=True))
                         + r')(?![\w$])')
        text = pat.sub(lambda mo: m[mo.group(0)], text)
    newpath = path
    if (pkg, decl) in resolved:
        cand = os.path.join(os.path.dirname(path), resolved[(pkg, decl)] + '.java')
        if cand not in seen_paths and (cand == path or not os.path.exists(cand)):
            newpath = cand
    seen_paths.add(newpath)
    if text != orig:
        rewritten += 1
    if newpath != path:
        renamed_files += 1
    if not DRY:
        if text != orig:
            with open(path, 'w', encoding='utf-8', errors='surrogateescape') as f:
                f.write(text)
        if newpath != path:
            os.replace(path, newpath)

with open('zkm-out/class-renames-final.tsv', 'w', encoding='utf-8', newline='\n') as f:
    f.write("oldFull\tnewSimple\thow\n")
    for key in sorted(resolved):
        f.write(f"{key[0]}.{key[1]}\t{resolved[key]}\t{prov[key]}\n")

print(f"files renamed: {renamed_files}   files rewritten: {rewritten}")
