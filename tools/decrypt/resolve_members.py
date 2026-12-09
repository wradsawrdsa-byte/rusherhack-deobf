"""Rebuild the member-resolution pass.

Every phantom call the obfuscator left behind looks like this in the CFR output:

    Helper.b((Object)a, (Object)b, (long)-4286027066423256621L, (long)l)

The leading string literal is the ZKM name/cipher tag, the middle arguments are the *real*
arguments of the call, and the trailing two longs are site keys that identify which member
is meant.  `tmp/members.tsv` already resolved every key to a concrete
(class, member, kind, static) triple and the key is globally unique, so the rewrite is:

  1. find calls whose last two arguments are `(long)` keys,
  2. look the first key up in the table,
  3. reject the row unless its descriptor agrees with the call site (`agrees`),
  4. drop the tag string and the two keys,
  5. emit `Class.member(args...)` for statics and `receiver.member(args...)` for instances.

Step 3 is not paranoia: the field table answers keys from the same number space as the
method table, so a method's key often comes back as an unrelated field.  Arity alone does
not catch it -- `(Ljava/lang/Object;JJ)V` fits an instance field read by count -- but the
descriptor's return type never lies.

The original -> current class map is derived from the keys themselves: the file a resolved
site lives in *is* the class the table names, so every rewrite pass also rebuilds the map
and the two converge.  `tools/decrypt/class-map.tsv` (hand-checked entries) takes priority.

Every rewrite that is applied is also written to `tmp/site-index.tsv`, one row per
(file, key) pair with the offset the call was written at.  Deciding which key a piece of
text used to be cannot be recovered from the text afterwards -- an apply that wrote a
phantom from an older table leaves nothing to match on -- but it *can* be recovered from
the index, so a repair pass can locate a site by key and never has to guess.

Usage:
    python tools/decrypt/resolve_members.py --report
    python tools/decrypt/resolve_members.py --show 20
    python tools/decrypt/resolve_members.py --apply
"""

import argparse
import collections
import os
import re

ROOT = 'src/main/java'
MEMBERS = 'tmp/members.tsv'
CLASS_MAP = 'tools/decrypt/class-map.tsv'
DERIVED = 'tools/decrypt/class-map-derived.tsv'
SITE_INDEX = 'tmp/site-index.tsv'
INDEX_COLUMNS = ('# file', 'offset', 'key', 'kind', 'declaring', 'member', 'written')

BS = chr(92)
TAG = re.compile(BS + BS + 'u[0-9a-fA-F]{4}')
CALL = re.compile(r'((?:[\w$]+\.)*[\w$]+)\s*\.\s*([\w$]+)\s*\(')
LONG_LIT = re.compile(r'^\(\s*long\s*\)\s*(-?\d+)\s*L?$')
LONG_ANY = re.compile(r'^\(\s*long\s*\)')
CAST = re.compile(r'^\(\s*[\w$.\[\]]+\s*\)\s*')
SIG = re.compile(r'^([\w$.\[\]]+)\((.*)\)$')


def parse_args(text, i):
    """Split the argument list starting at text[i] == '('; return (args, closing_index)."""
    depth = 0
    start = i + 1
    args = []
    j = i
    n = len(text)
    while j < n:
        c = text[j]
        if c == '"':
            j += 1
            while j < n:
                if text[j] == BS:
                    j += 2
                    continue
                if text[j] == '"':
                    break
                j += 1
        elif c == "'":
            j += 1
            while j < n:
                if text[j] == BS:
                    j += 2
                    continue
                if text[j] == "'":
                    break
                j += 1
        elif c == '{' or c == '}':
            # a phantom call never carries a brace, and a truncated one is followed by the end of
            # its method -- letting `}` close the argument list is what eats the body's brace
            return None, i
        elif c in '([':
            depth += 1
        elif c in ')]':
            depth -= 1
            if depth == 0:
                last = text[start:j].strip()
                if last or args:
                    args.append(last)
                return args, j
        elif c == ',' and depth == 1:
            args.append(text[start:j].strip())
            start = j + 1
        j += 1
    return None, i


def strip_cast(arg):
    m = CAST.match(arg)
    return arg[m.end():] if m else arg


def is_tag(arg):
    """A leading ZKM tag: a short string literal, or one that is only escapes."""
    if not arg.startswith('"'):
        return False
    body = arg[1:-1] if arg.endswith('"') else arg[1:]
    if not body:
        return True
    return TAG.sub('', body) == '' or len(body) <= 2


def load_members():
    table = {}
    for line in open(MEMBERS, encoding='utf-8'):
        p = line.rstrip('\n').split('\t')
        if len(p) < 12:
            continue
        try:
            key = int(p[11])
        except ValueError:
            continue
        table[key] = dict(key=key, owner=p[0], kind=p[6], declaring=p[7], member=p[8],
                          alias=p[9], static=p[10] == '1', site_desc=p[5])
    return table


def load_class_map():
    fwd = {}
    if os.path.exists(CLASS_MAP):
        for line in open(CLASS_MAP, encoding='utf-8'):
            p = line.rstrip('\n').split('\t')
            if len(p) < 2:
                continue
            cur = p[0][:-5].replace('/', '.') if p[0].endswith('.java') else p[0]
            fwd[p[1]] = cur.split('.')[-1]
    if os.path.exists(DERIVED):
        for line in open(DERIVED, encoding='utf-8'):
            p = line.rstrip('\n').split('\t')
            if len(p) < 2:
                continue
            fwd.setdefault(p[0], p[1])
    return fwd


def param_types(alias):
    """['java.lang.String', 'java.lang.Object[]'] for `name(a,b)`, or None."""
    m = SIG.match(alias)
    if not m:
        return None
    inner = m.group(2).strip()
    if not inner:
        return []
    depth = 0
    parts = []
    cur = []
    for ch in inner:
        if ch in '<([':
            depth += 1
        elif ch in '>)]':
            depth -= 1
        if ch == ',' and depth == 0:
            parts.append(''.join(cur).strip())
            cur = []
            continue
        cur.append(ch)
    parts.append(''.join(cur).strip())
    return parts


def param_count(alias):
    types = param_types(alias)
    return None if types is None else len(types)


PRIMITIVES = ('boolean', 'byte', 'char', 'short', 'int', 'long', 'float', 'double')
PRIMITIVE_DESC = {'void': 'V', 'boolean': 'Z', 'byte': 'B', 'char': 'C', 'short': 'S',
                  'int': 'I', 'long': 'J', 'float': 'F', 'double': 'D'}

# the table's signature column is `ret(p1,p2)`, not a JVM descriptor, and its types are the
# Java names reflection reports (`[Lx.Y;`, `int[]`), so both have to be translated back
SIG_LENIENT = re.compile(r'^(.+)\((.*)\)$')


def desc_of(name):
    """JVM descriptor of a Java type name as `Class.getName()` spells it."""
    name = name.strip()
    if name in PRIMITIVE_DESC:
        return PRIMITIVE_DESC[name]
    if name.startswith('['):
        depth = 0
        while name[depth] == '[':
            depth += 1
        rest = name[depth:]
        if rest.endswith(';'):
            return '[' * depth + rest.replace('.', '/')
        return '[' * depth + desc_of(rest)
    if name.endswith('[]'):
        return '[' + desc_of(name[:-2])
    return 'L' + name.replace('.', '/') + ';'


def jvm_parts(desc):
    """(parameter descriptors, return descriptor) of a method descriptor."""
    close = desc.index(')')
    params = []
    i = 1
    while i < close:
        c = desc[i]
        if c == '[':
            j = i
            while desc[j] == '[':
                j += 1
            if desc[j] == 'L':
                semi = desc.index(';', j)
                params.append(desc[i:semi + 1])
                i = semi + 1
            else:
                params.append(desc[i:j + 1])
                i = j + 1
        elif c == 'L':
            semi = desc.index(';', i)
            params.append(desc[i:semi + 1])
            i = semi + 1
        else:
            params.append(c)
            i += 1
    return params, desc[close + 1:]


BOXED = {'Z': 'java.lang.Boolean', 'B': 'java.lang.Byte', 'C': 'java.lang.Character',
         'S': 'java.lang.Short', 'I': 'java.lang.Integer', 'J': 'java.lang.Long',
         'F': 'java.lang.Float', 'D': 'java.lang.Double'}

# what a boxed primitive is assignable to; enough to admit `setValue(Integer)` on a site
# that passes an `int`, and to refuse `Predicate` on the same site
BOX_TARGETS = ('java.lang.Object', 'java.lang.Number', 'java.lang.Comparable',
               'java.io.Serializable', 'java.lang.constant.Constable')


def param_ok(site_param, member_param):
    """Can the argument the call site pushes be the parameter the member declares?

    Reference-to-reference is always fine: the helper casts.  A *primitive* argument is
    the useful case -- it reaches the member either as the same primitive or boxed into
    its wrapper (or a supertype of it), and never as something like `Predicate`.
    """
    if len(site_param) != 1:
        return True                      # reference argument, the helper casts it
    if site_param == member_param:
        return True
    if member_param.startswith('L') and member_param.endswith(';'):
        boxed = BOXED[site_param]
        target = member_param[1:-1].replace('/', '.')
        return target == boxed or (boxed != 'java.lang.Character'
                                   and target in BOX_TARGETS)
    return False


def agrees(row, site_desc=None):
    """Does the call site's descriptor match the member the table answered with?

    The call's `invokedynamic` descriptor minus the two trailing key `long`s *is* the
    member's signature: receiver (when non-static) plus declared parameters, and the
    member's type -- or its return type -- as the result.  A field answer for a call
    that returns `V`, or a method of a different arity, is a lookup that landed on the
    wrong entry (the field table will answer a method's key with a member that merely
    shares the key space), so it must not be rewritten.

    Parameter types are checked as far as they can be: the helper's own argument types
    are what the call site pushed, so a primitive argument pins the member's parameter to
    that primitive, its wrapper, or a supertype of the wrapper.
    """
    site_desc = site_desc if site_desc is not None else row.get('site_desc', '')
    if not site_desc or '(' not in site_desc:
        return True                      # nothing to check against
    try:
        params, ret = jvm_parts(site_desc)
    except (ValueError, IndexError):
        return True
    if len(params) < 2 or params[-1] != 'J' or params[-2] != 'J':
        return True                      # not the phantom-call shape
    reals = params[:-2]
    if row['kind'] == 'F':
        return ret == desc_of(row['alias']) and len(reals) == (0 if row['static'] else 1)
    m = SIG_LENIENT.match(row['alias'])
    if not m:
        return True                      # unparseable signature, keep the row
    inner = m.group(2).strip()
    declared = [] if not inner else [p.strip() for p in inner.split(',')]
    if len(reals) != len(declared) + (0 if row['static'] else 1):
        return False
    if ret != desc_of(m.group(1)):
        return False
    args = reals if row['static'] else reals[1:]
    return all(param_ok(site_t, desc_of(decl)) for site_t, decl in zip(args, declared))


def strip_selector_casts(reals, types):
    """Drop the ZKM selector casts that no longer select anything.

    The obfuscator wrote `(Object)x` / `(int)y` purely to pick a helper overload; once the
    call names a real member those casts are noise, but a *meaningful* cast (double->int,
    an explicit narrowing) has to survive, so only casts onto Java's own reference root and
    casts that match the declared parameter type are removed.
    """
    out = []
    for i, arg in enumerate(reals):
        typ = types[i] if types and i < len(types) else None
        m = CAST.match(arg)
        if m:
            cast = m.group(0).strip()[1:-1].strip()
            keep = True
            if cast == 'Object' and typ not in (None, 'Object', 'java.lang.Object'):
                keep = False
            elif typ and cast == typ:
                keep = False
            elif typ and cast == typ.split('.')[-1]:
                keep = False
            elif typ in PRIMITIVES and cast in PRIMITIVES and cast == typ:
                keep = False
            if not keep:
                arg = arg[m.end():].strip()
        out.append(arg)
    return out


def declared_class(path):
    """The name the source refers to this file's class by: its base name, `$` intact."""
    return os.path.basename(path)[:-5]


FIELD_DECL = re.compile(
    r'^[ \t]*(?:(?:public|private|protected|static|final|volatile|transient|abstract|'
    r'synchronized|native|default|strictfp)\s+)*[\w$.<>\[\], ?]+[ \t]+'
    r'([A-Za-z_$][\w$]*)\s*(?:[=;(])', re.M)


def build_decl_index(files):
    """current class simple name -> member names declared in its source file."""
    index = {}
    for path in files:
        text = open(path, encoding='utf-8', errors='surrogateescape').read()
        if '\nclass ' not in text and '\npublic ' not in text and len(text) < 40:
            pass
        index[declared_class(path)] = set(FIELD_DECL.findall(text))
    return index


def scan(text, table):
    """Yield (start, end, row, real_args) for every phantom call we can resolve."""
    pos = 0
    for m in CALL.finditer(text):
        if m.start() < pos:
            continue
        args, end = parse_args(text, m.end() - 1)
        if not args or len(args) < 3:
            continue
        if '\n' in text[m.start():end + 1] or '\r' in text[m.start():end + 1]:
            # keep to one line: a call broken across lines is either already truncated by an
            # earlier pass or wrapped by hand, and replacing it would join the lines
            continue
        km = LONG_LIT.match(args[-2].strip())
        if not km or not LONG_ANY.match(args[-1].strip()):
            continue
        try:
            key = int(km.group(1))
        except ValueError:
            continue
        row = table.get(key)
        if row is None:
            yield m.start(), end, None, key
            continue
        pos = end + 1
        reals = args[:]
        if reals and is_tag(reals[0]):
            reals = reals[1:]
        reals = reals[:-2]
        yield m.start(), end, row, reals


def load_site_index():
    """file -> rows, so re-applying a file replaces its old offsets instead of adding twins.

    Grouped by file rather than by key: one key can name several sites in the same file,
    and an apply rewrites each file whole, so the rows for that file are always complete
    and always describe the bytes that are on disk now.
    """
    files = {}
    if not os.path.exists(SITE_INDEX):
        return files
    for line in open(SITE_INDEX, encoding='utf-8'):
        if line.startswith('#') or not line.strip():
            continue
        p = line.rstrip('\n').split('\t')
        if len(p) < len(INDEX_COLUMNS):
            continue
        files.setdefault(p[0], []).append(p)
    return files


def save_site_index(files):
    os.makedirs(os.path.dirname(SITE_INDEX) or '.', exist_ok=True)
    with open(SITE_INDEX, 'w', encoding='utf-8') as f:
        f.write('\t'.join(INDEX_COLUMNS) + '\n')
        for path in sorted(files):
            for row in sorted(files[path], key=lambda p: int(p[1])):
                f.write('\t'.join(row) + '\n')


def rewrite_file(text, table, fwd, decl, stats, sites=None):
    """Rewrite the resolvable phantom calls in `text`.

    When `sites` is a list, every applied rewrite is appended to it as
    (offset, row, expr): `offset` is the character offset the call was written at,
    counted in the file this function returns.  That is what makes a later repair
    pass able to find a site by key instead of by guessing at its neighbours.
    """
    out = []
    pos = 0
    changed = 0
    written = 0
    for start, end, row, payload in scan(text, table):
        if row is None:
            stats['unknown_key'] += 1
            continue
        stats['key_resolved'] += 1
        if row['declaring'] == row['owner']:
            # a call that resolves inside its own class is the ZKM decryptor itself,
            # not a member reference -- leave those for the string pass
            stats['decryptor'] += 1
            continue
        if not agrees(row):
            # the key answered, but with a member this call could not have invoked: the
            # field table shares its key space with the method table and hands back
            # whatever entry the number lands on.  Rewriting would name the wrong member.
            stats['site_mismatch'] += 1
            continue
        reals = payload
        member = row['member']
        if not all(ord(c) < 128 for c in member):
            stats['no_member_map'] += 1
            continue
        owner = fwd.get(row['declaring'])
        if owner is None:
            stats['unmapped_class'][row['declaring']] += 1
            continue
        if member not in decl.get(owner, ()):
            stats['not_declared'][row['declaring'] + '.' + member] += 1
            continue
        types = param_types(row['alias']) or []
        if row['kind'] == 'M':
            if row['static']:
                call_args = strip_selector_casts(reals, types)
                expr = '%s.%s(%s)' % (owner, row['member'], ', '.join(call_args))
            else:
                call_args = strip_selector_casts(reals[1:], types)
                expr = '%s.%s(%s)' % (strip_cast(reals[0]), row['member'],
                                      ', '.join(call_args))
        else:
            if row['static']:
                expr = '%s.%s' % (owner, row['member'])
            else:
                expr = '%s.%s' % (strip_cast(reals[0]), row['member'])
        out.append(text[pos:start])
        written += start - pos
        out.append(expr)
        if sites is not None:
            sites.append((written, row, expr))
        written += len(expr)
        pos = end + 1
        changed += 1
    if not changed:
        return text, 0
    out.append(text[pos:])
    return ''.join(out), changed


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--apply', action='store_true')
    ap.add_argument('--report', action='store_true')
    ap.add_argument('--show', type=int, default=0)
    ap.add_argument('--derive', action='store_true', default=True)
    args = ap.parse_args()

    table = load_members()
    fwd = load_class_map()

    files = []
    for dirpath, _, names in os.walk(ROOT):
        for name in sorted(names):
            if name.endswith('.java'):
                files.append(os.path.join(dirpath, name))

    if args.derive:
        votes = collections.defaultdict(collections.Counter)
        for path in files:
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            cur = declared_class(path)
            for _start, _end, row, _payload in scan(text, table):
                if row is not None:
                    votes[row['owner']][cur] += 1
        # keep what earlier runs learned: rewriting consumes the sites that prove an entry,
        # so the map has to accumulate rather than be rebuilt from scratch
        derived = {}
        if os.path.exists(DERIVED):
            for line in open(DERIVED, encoding='utf-8'):
                p = line.rstrip('\n').split('\t')
                if len(p) == 2:
                    derived[p[0]] = p[1]
        for orig, counter in votes.items():
            name, _count = counter.most_common(1)[0]
            if len(counter) == 1:
                derived[orig] = name
        with open(DERIVED, 'w', encoding='utf-8') as f:
            for orig in sorted(derived):
                f.write('%s\t%s\n' % (orig, derived[orig]))
        for orig, name in derived.items():
            fwd.setdefault(orig, name)
        print('derived class entries:', len(derived), 'ambiguous:',
              sum(1 for c in votes.values() if len(c) > 1))

    stats = dict(key_resolved=0, unknown_key=0, site_mismatch=0, no_member_map=0,
                 decryptor=0, index_mismatch=0,
                 unmapped_class=collections.Counter(),
                 not_declared=collections.Counter())
    decl = build_decl_index(files)
    index = load_site_index() if args.apply else {}
    total = 0
    changed_files = 0
    shown = 0
    for path in files:
        text = open(path, encoding='utf-8', errors='surrogateescape').read()
        sites = []
        new, changed = rewrite_file(text, table, fwd, decl, stats, sites)
        if changed:
            total += changed
            changed_files += 1
            if args.show and shown < args.show:
                # print the first few rewritten lines for inspection
                import difflib
                for line in difflib.unified_diff(
                        text.splitlines(), new.splitlines(), lineterm='', n=0):
                    if line.startswith(('+', '-')) and not line.startswith(('+++', '---')):
                        print(line[:200])
                        shown += 1
                        if shown >= args.show:
                            break
            if args.apply:
                open(path, 'w', encoding='utf-8',
                     errors='surrogateescape').write(new)
                rel = path.replace(os.sep, '/')
                index[rel] = []
                for offset, row, expr in sites:
                    if new[offset:offset + len(expr)] != expr:
                        # the offset math and the emitted text disagree -- recording it would
                        # point a later pass at the wrong call, so leave the row out
                        stats['index_mismatch'] += 1
                        continue
                    index[rel].append([
                        rel, str(offset), str(row['key']), row['kind'], row['declaring'],
                        row['member'], expr.replace('\t', ' ')])

    if args.apply:
        save_site_index(index)

    print('files scanned:', len(files))
    print('keys resolved:', stats['key_resolved'])
    print('keys unknown:', stats['unknown_key'])
    print('resolution contradicts the call site:', stats['site_mismatch'])
    print('decryptor self-calls left for the string pass:', stats['decryptor'])
    print('member name not resolvable (obfuscated):', stats['no_member_map'])
    print('unmapped declaring classes:', len(stats['unmapped_class']),
          stats['unmapped_class'].most_common(6))
    print('member not declared in target:', len(stats['not_declared']),
          stats['not_declared'].most_common(4))
    print('rewritten sites:', total, 'in', changed_files, 'files')
    if args.apply:
        print('site index rows:', sum(len(v) for v in index.values()),
              'in', len(index), 'files ->', SITE_INDEX)
        if stats['index_mismatch']:
            print('sites left out of the index (offset did not match):',
                  stats['index_mismatch'])
    print('class map entries:', len(fwd))


if __name__ == '__main__':
    main()
