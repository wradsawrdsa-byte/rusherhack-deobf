"""Recover readable member names for the placeholder identifiers.

The placeholders (C_xxxx) stand for members that ZKM renamed. The old CFR tree
(src/main/java) decompiles the same build with readable member names, so for each
class that exists in both trees the members can be paired by shape:

  field   -> its type, in declaration order
  method  -> (return type, parameter types), in declaration order

Type names are canonicalised through the class map first (a class called
ListHudElementImpl4 here is called the same there), because the two trees spell
obfuscated class references differently. A group is only paired when both sides
have the same number of members; anything else is left as it is, since a wrong
name is worse than a placeholder.

Run with --apply to write the changes; without it, only report.
"""
import os, re, sys, collections

NEW, OLD = 'zkm-out/src', 'src/main/java'
MAP = 'zkm-out/class-renames-final.tsv'
DEMOT = 'zkm-out/name-demotions.tsv'

FIELD = re.compile(r'^\s*(?:public|protected|private)\s+(?:static\s+|final\s+|volatile\s+|transient\s+)*'
                   r'([\w$.<>\[\], ?]+?)\s+([\w$]+)\s*[;=]')
METHOD = re.compile(r'^\s*(?:public|protected|private)\s+(?:static\s+|final\s+|abstract\s+|synchronized\s+|'
                    r'native\s+|default\s+)*([\w$.<>\[\], ?]+?)\s+([\w$]+)\s*\(([^)]*)\)')
KEEP_AS_TYPE = {'public', 'private', 'protected', 'static', 'final', 'return', 'new', 'this', 'class', 'if', 'for',
                'while', 'switch', 'else', 'try', 'catch', 'throw', 'synchronized', 'case', 'do'}


def read(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def simple(t):
    t = t.strip()
    return t.rsplit('.', 1)[-1].split('<')[0].strip()


def split_params(p):
    out, depth, cur = [], 0, ''
    for ch in p:
        if ch in '<([':
            depth += 1
        elif ch in '>)]':
            depth -= 1
        if ch == ',' and depth == 0:
            out.append(cur); cur = ''
        else:
            cur += ch
    if cur.strip():
        out.append(cur)
    return out


def members(text):
    """[(kind, key, name)] for fields and methods, in source order."""
    out = []
    for line in text.splitlines():
        m = FIELD.match(line)
        if m and m.group(2) not in KEEP_AS_TYPE and '(' not in line.split(';')[0]:
            out.append(('f', simple(m.group(1)), m.group(2)))
            continue
        m = METHOD.match(line)
        if m and m.group(2) not in KEEP_AS_TYPE:
            # a parameter is "Type name"; the type is the part before the name
            params = tuple(simple(x.strip().split()[0]) for x in split_params(m.group(3)) if x.strip())
            out.append(('m', (simple(m.group(1)), params), m.group(2)))
    return out


def main():
    apply = '--apply' in sys.argv

    # new simple name -> old simple name (the class map and the demotions both know it)
    new2old = {}
    for ln in open(MAP, encoding='utf-8'):
        p = ln.rstrip('\n').split('\t')
        if len(p) >= 3 and p[0] != 'oldFull':
            new2old[p[1]] = p[0].rsplit('.', 1)[-1]
    for ln in open(DEMOT, encoding='utf-8'):
        p = ln.rstrip('\n').split('\t')
        if len(p) >= 2 and p[0] != 'oldFull':
            new2old.setdefault(p[1], p[0].rsplit('.', 1)[-1])

    old_index = collections.defaultdict(list)
    for dp, _, fns in os.walk(OLD):
        for f in fns:
            if f.endswith('.java'):
                old_index[f[:-5]].append(os.path.join(dp, f))

    votes = collections.defaultdict(collections.Counter)
    stats = collections.Counter()
    per_class = []

    for dp, _, fns in os.walk(NEW):
        for f in fns:
            if not f.endswith('.java'):
                continue
            npath = os.path.join(dp, f)
            ntext = read(npath)
            if 'C_' not in ntext:
                continue
            pkg = os.path.relpath(dp, NEW).replace(os.sep, '.').replace('/', '.')
            simple_new = f[:-5]
            old_simple = new2old.get(simple_new, simple_new)
            cands = [p for p in old_index.get(old_simple, [])
                     if p.replace('\\', '/').endswith('/' + pkg.replace('.', '/') + '/' + old_simple + '.java')]
            if not cands:
                cands = old_index.get(old_simple, [])
            if not cands:
                stats['no-counterpart'] += 1
                continue
            otext = read(cands[0])
            nm, om = members(ntext), members(otext)
            # canonicalise the new side's class references
            def canon(kind, key):
                if kind == 'f':
                    return ('f', new2old.get(key, key))
                ret, params = key
                return ('m', (new2old.get(ret, ret), tuple(new2old.get(x, x) for x in params)))
            ngroups = collections.defaultdict(list)
            for kind, key, name in nm:
                ngroups[canon(kind, key)].append(name)
            ogroups = collections.defaultdict(list)
            for kind, key, name in om:
                ogroups[(kind, key)].append(name)     # same tagging as canon()
            touched = 0
            for key, names in ngroups.items():
                olds = ogroups.get(key, [])
                if not olds:
                    stats['shape-not-in-old'] += 1
                    continue
                # the old tree carries extra synthetic members, so group sizes rarely agree.
                # A shape that occurs exactly once on each side is safe to pair regardless.
                if len(names) != 1 or len(olds) != 1:
                    stats['shape-ambiguous'] += 1
                    continue
                if True:
                    nn, oo = names[0], olds[0]
                    if not nn.startswith('C_'):
                        continue
                    if not re.fullmatch(r'[A-Za-z_$][\w$]*', oo):
                        stats['bad-old-name'] += 1
                        continue
                    # CFR invents names for members the jar did not name (field128, string21,
                    # invoke96, ...). Those carry no information, so they do not count as readable.
                    if re.fullmatch(r'(field|invoke|method|string|var|class_\d+|arg)\d+', oo) or len(oo) < 2:
                        stats['synthetic-or-short'] += 1
                        continue
                    votes[nn][oo] += 1
                    touched += 1
            if touched:
                per_class.append((npath, old_simple, touched))

    resolved, ambiguous, placeholder_only = {}, [], []
    for ph, counter in votes.items():
        (name, cnt), = counter.most_common(1)
        if len(counter) > 1 and counter.most_common(2)[0][1] == counter.most_common(2)[1][1]:
            ambiguous.append((ph, dict(counter)))
        else:
            resolved[ph] = name
    print(f'classes paired: {len(per_class)}   members voted: {sum(stats.values()) and None or ""}')
    print(f'placeholder names with a name: {len(resolved)}   ambiguous: {len(ambiguous)}')
    print('match notes:', dict(stats))
    for a in ambiguous[:10]:
        print('  ambiguous', a[0], a[1])

    if resolved and apply:
        import json
        with open('zkm-out/member-renames.json', 'w', encoding='utf-8') as f:
            json.dump(resolved, f, ensure_ascii=False, indent=1)
        # rewrite every occurrence; the placeholders are unique per member
        pattern = re.compile(r'(?<![\w$])(?:' + '|'.join(re.escape(k) for k in
                              sorted(resolved, key=len, reverse=True)) + r')(?![\w$])')
        n_files = n_hits = 0
        for dp, _, fns in os.walk(NEW):
            for f in fns:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(dp, f)
                t = read(p)
                new_t, hits = pattern.subn(lambda m: resolved[m.group(0)], t)
                if hits:
                    with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as fh:
                        fh.write(new_t)
                    n_files += 1
                    n_hits += hits
        print(f'renamed {n_hits} occurrences in {n_files} files')


main()
