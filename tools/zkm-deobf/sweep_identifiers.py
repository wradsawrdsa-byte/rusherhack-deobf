"""Remove the last non-ASCII identifiers from the decompiled tree.

ZKM obfuscated member names (fields, methods, locals) with the same Unicode scheme it
used for classes, so after the class rename the bodies still hold names like `EnumSetting<Ǹ>`
or `this.ȫ`. None of them is declared in the tree any more, so they cannot be resolved from
an import or a package; they are either references to a class that Vineflower never emitted
or member names that have no evidence at all.

Rule, the same one the class pass used:
  * a name that is also a class name in class-renames-final.tsv, and maps to a single new
    name, becomes that class name;
  * every other name becomes the deterministic placeholder C_<hex> of its code points.

The pass is lexer-aware: identifiers inside string literals, char literals, text blocks and
comments are data, not names, and are left alone.
"""
import os, re, collections, sys

SRC = 'zkm-out/src'
MAP = 'zkm-out/class-renames-final.tsv'
OUT = 'zkm-out/identifier-renames.tsv'
NA = re.compile(r'[^\x00-\x7f]')

S_CODE, S_LINE, S_BLOCK, S_STR, S_CHR, S_TEXT = 0, 1, 2, 3, 4, 5


def tokens(t, mapping=None):
    """Yield (start, end, token) for identifiers in code, skipping literals and comments."""
    i, n, state = 0, len(t), S_CODE
    out = []
    while i < n:
        c = t[i]
        if state == S_CODE:
            if c == '"':
                if t.startswith('"""', i):
                    state = S_TEXT; i += 3; continue
                state = S_STR; i += 1; continue
            if c == "'":
                state = S_CHR; i += 1; continue
            if c == '/' and i + 1 < n and t[i + 1] == '/':
                state = S_LINE; i += 2; continue
            if c == '/' and i + 1 < n and t[i + 1] == '*':
                state = S_BLOCK; i += 2; continue
            if c.isalpha() or c in '_$' or ord(c) > 127:
                j = i + 1
                while j < n and (t[j].isalnum() or t[j] in '_$' or ord(t[j]) > 127):
                    j += 1
                out.append((i, j, t[i:j]))
                i = j
                continue
            i += 1
            continue
        if state == S_STR or state == S_CHR or state == S_TEXT:
            if c == '\\':
                i += 2; continue
            if state == S_TEXT and t.startswith('"""', i):
                state = S_CODE; i += 3; continue
            if state == S_STR and c == '"':
                state = S_CODE
            if state == S_CHR and c == "'":
                state = S_CODE
            i += 1; continue
        if state == S_LINE:
            if c == '\n':
                state = S_CODE
            i += 1; continue
        if state == S_BLOCK:
            if c == '*' and i + 1 < n and t[i + 1] == '/':
                state = S_CODE; i += 2; continue
            i += 1; continue
    return out


def placeholder(name):
    return 'C_' + ''.join(f'{ord(c):04X}' for c in name)[:16]


def main():
    classes = collections.defaultdict(set)
    for ln in open(MAP, encoding='utf-8'):
        p = ln.rstrip('\n').split('\t')
        if len(p) >= 3 and p[0] != 'oldFull':
            classes[p[0].rsplit('.', 1)[-1]].add(p[1])
    classname = {k: next(iter(v)) for k, v in classes.items() if len(v) == 1}

    files = []
    counts = collections.Counter()
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if f.endswith('.java'):
                p = os.path.join(dp, f)
                t = open(p, encoding='utf-8', errors='surrogateescape').read()
                toks = [tok for (_, _, tok) in tokens(t) if NA.search(tok)]
                if toks:
                    files.append((p, t))
                    counts.update(toks)

    print(f'files with non-ASCII identifiers: {len(files)}  '
          f'distinct names: {len(counts)}  occurrences: {sum(counts.values())}')

    mapping, origin = {}, {}
    for name in counts:
        if name in classname:
            mapping[name], origin[name] = classname[name], 'class'
        else:
            mapping[name], origin[name] = placeholder(name), 'placeholder'
    rewrites = 0
    collisions = []
    written = 0
    for path, text in files:
        parts, last, hits = [], 0, 0
        toks = tokens(text)
        used = {tok for (_, _, tok) in toks if tok in mapping}
        existing = {tok for (_, _, tok) in toks
                    if tok not in mapping and all(ord(c) < 128 for c in tok)}
        local = {}                     # only the names this file actually uses
        for name in used:
            target = mapping[name]
            if target in existing:     # would shadow an unrelated identifier here
                collisions.append((path, name, target))
                target = target[:60] + '_x'
            local[name] = target
        for (s, e, tok) in toks:
            if tok in local:
                parts.append(text[last:s]); parts.append(local[tok])
                last = e; hits += 1
        parts.append(text[last:])
        new = ''.join(parts)
        if hits:
            with open(path, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write(new)
            rewrites += hits
            written += 1

    print(f'identifiers rewritten: {rewrites}  in files: {written}  '
          f'class-name targets: {sum(1 for n in counts if origin[n] == "class")}  '
          f'placeholders: {sum(1 for n in counts if origin[n] == "placeholder")}')
    print(f'names that would have collided with an existing identifier: {len(collisions)}')

    with open(OUT, 'w', encoding='utf-8', newline='\n') as f:
        f.write('unicode\tnewName\torigin\toccurrences\n')
        for name, cnt in counts.most_common():
            f.write(f'{name}\t{mapping[name]}\t{origin[name]}\t{cnt}\n')

    # verify
    left = 0
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if f.endswith('.java'):
                t = open(os.path.join(dp, f), encoding='utf-8', errors='surrogateescape').read()
                left += sum(1 for (_, _, tok) in tokens(t) if NA.search(tok))
    print(f'non-ASCII identifiers left in code: {left}')


if '--check' in sys.argv:                 # read-only recount of what is left
    left, where = 0, []
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if f.endswith('.java'):
                t = open(os.path.join(dp, f), encoding='utf-8', errors='surrogateescape').read()
                n = sum(1 for (_, _, tok) in tokens(t) if NA.search(tok))
                left += n
                if n:
                    where.append((os.path.join(dp, f), n))
    print(f'files with a non-ASCII identifier: {len(where)}  occurrences: {left}')
else:
    main()
