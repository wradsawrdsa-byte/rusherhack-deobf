"""Give every hash-named class a readable, stable name.

Nothing here claims to be the original source name; each name is derived from a fact in the
bytecode or its surroundings:

  1. a module's own name (`super("Speed", ...)` inside a ToggleableModule)
  2. a command's own name (`super("help", ...)` inside a Command)
  3. a nested class's readable supertype, numbered   -> `BooleanSetting$3`
  4. a top-level class's supertype                   -> `TextHudElementImpl`
  5. its first readable interface, minus the `I`     -> `CommandDispatcherImpl`
  6. otherwise the package it lives in               -> `WindowImpl`
"""

import collections
import os
import re

ROOT = 'src/main/java'
HASHISH = re.compile(r'^(?:[A-Za-z][A-Za-z0-9]*_)*[0-9A-F]{6}$')
DECL = re.compile(r'^(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+)*(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)', re.M)
GENERIC = {'impl', 'api', 'client', 'core', 'rh', 'misc', 'util', 'utils', 'java'}


def readable(t):
    s = t.split('.')[-1].split('<')[0]
    return bool(s) and not HASHISH.match(s) and not s.startswith('class_') and s not in ('Object', 'Enum', 'Record')


def package_role(fqn):
    parts = fqn.split('.')[:-1]
    for part in reversed(parts):
        if part.lower() in GENERIC:
            continue
        return part[:1].upper() + part[1:]
    return 'Class'


def load_rows():
    rows = []
    known = set()
    for line in open('names.tsv', encoding='utf-8'):
        p = line.rstrip('\n').split('\t')
        if len(p) < 8:
            continue
        row = dict(path=p[0], simple=p[1], fqn=p[2], kind=p[3] or 'class',
                   sup=p[4].split('<')[0], impl=p[5].strip(', '), supers=p[6], nest=p[7])
        rows.append(row)
        known.add(row['simple'])
    for dirpath, _, names in os.walk(ROOT):
        for name in names:
            simple = name[:-5]
            if not name.endswith('.java') or simple in known or not HASHISH.match(simple):
                continue
            path = os.path.join(dirpath, name)
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            m = DECL.search(text)
            pkg = os.path.dirname(os.path.relpath(path, ROOT)).replace(os.sep, '.')
            sup = re.search(r'^\s*extends\s+([\w.$]+)', text, re.M)
            impl = re.search(r'^\s*implements\s+([\w.$]+)', text, re.M)
            sc = re.search(r'\bsuper\("([^"]{2,60})"', text)
            rows.append(dict(path=path, simple=simple, fqn=pkg + '.' + simple,
                             kind=m.group(1) if m else 'class', sup=sup.group(1) if sup else '',
                             impl=impl.group(1) if impl else '', supers=sc.group(1) if sc else '',
                             nest=''))
    return rows


def base_for(r, nested):
    sup = r['sup'].strip()
    name = (r['supers'] or '').strip()
    if name and ('Module' in sup or sup.endswith('Command')):
        clean = re.sub(r'[^A-Za-z0-9_$]', '', name)
        if clean:
            if sup.endswith('Command') and not clean.endswith('Command'):
                clean += 'Command'
            if nested:
                return clean
            return clean
    role = package_role(r['fqn'])
    if nested:
        return (sup.split('.')[-1] if readable(sup) else role)
    if r['kind'] == 'interface':
        return 'I' + (sup.split('.')[-1] if readable(sup) else role)
    if r['kind'] == 'enum':
        return role + 'Mode'
    if readable(sup):
        return sup.split('.')[-1] + 'Impl'
    for iface in [x.strip() for x in r['impl'].split(',') if x.strip()]:
        if readable(iface):
            s = iface.split('.')[-1]
            if s.startswith('I') and len(s) > 1 and s[1].isupper():
                s = s[1:]
            return s + 'Impl'
    return role + 'Impl'


def existing_names(rows):
    """Every simple class name already in the tree that is not being renamed."""
    renaming = {r['simple'] for r in rows}
    names = set()
    for dirpath, _, files in os.walk(ROOT):
        for name in files:
            if name.endswith('.java'):
                simple = name[:-5]
                if simple not in renaming:
                    names.add(simple)
    return names


def main():
    rows = load_rows()
    new = {}
    counters = collections.Counter()
    taken = existing_names(rows)

    def claim(base, sep=''):
        counters[base] += 1
        cand = base if counters[base] == 1 else '%s%s%d' % (base, sep, counters[base])
        while cand in taken:
            counters[base] += 1
            cand = '%s%s%d' % (base, sep, counters[base])
        taken.add(cand)
        return cand

    def unique_dir_target(row, name):
        target = os.path.join(os.path.dirname(row['path']), name + '.java')
        return target

    for r in sorted((r for r in rows if not r['nest']), key=lambda r: r['simple']):
        new[r['simple']] = claim(base_for(r, False))
    for r in sorted((r for r in rows if r['nest']), key=lambda r: r['simple']):
        new[r['simple']] = claim(base_for(r, True), sep='$')

    old_names = sorted(new, key=len, reverse=True)
    pattern = re.compile(r'(?<![\w$])(?:' + '|'.join(re.escape(o) for o in old_names) + r')(?![\w$])')

    renamed = 0
    for r in rows:
        target = unique_dir_target(r, new[r['simple']])
        if r['path'] != target:
            assert not os.path.exists(target), 'refusing to overwrite %s' % target
            os.rename(r['path'], target)
            renamed += 1

    touched = 0
    for dirpath, _, names in os.walk(ROOT):
        for name in names:
            if not name.endswith('.java'):
                continue
            path = os.path.join(dirpath, name)
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            replaced, n = pattern.subn(lambda m: new[m.group(0)], text)
            if n:
                open(path, 'w', encoding='utf-8', errors='surrogateescape').write(replaced)
                touched += 1
    print('files renamed: %d, files rewritten: %d, names: %d' % (renamed, touched, len(new)))
    with open('_classmap.tsv', 'w', encoding='utf-8') as f:
        for k, v in sorted(new.items()):
            f.write('%s\t%s\n' % (k, v))
    for k, v in list(sorted(new.items()))[:14]:
        print('  %-24s -> %s' % (k, v))


if __name__ == '__main__':
    main()
