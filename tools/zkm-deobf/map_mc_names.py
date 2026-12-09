"""Replace Minecraft intermediary names (class_1297, field_1724, method_18798) with Mojmap names.

The jar ships its own intermediary -> Mojmap mapping at
`rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny`, so the tree can use the names the
game's own developers use (`Entity`, `player`, `getName`) instead of the numbered placeholders.

Rules:
  * a whole class path `net.minecraft.class_1297` becomes the mapped path;
  * a bare `class_1297` becomes the mapped simple name, but only when that simple name is unique;
  * `field_`/`method_` ids are renamed only when the id has exactly one Mojmap target;
  * ids that are one of the tree's own placeholders are never touched;
  * string and char literals are left as they are.

Usage: map_mc_names.py [--apply]
"""
import os, re, sys, collections

SRC = 'zkm-out/src'
TINY = 'rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny'
KINDS = 'zkm-out/placeholder-kinds.tsv'


def lex(text):
    """[(start, end, token)] for identifiers in code."""
    out = []
    i, n, state = 0, len(text), 0
    while i < n:
        c = text[i]
        if state == 0:
            if c == '"':
                if text.startswith('"""', i):
                    state, i = 5, i + 3
                    continue
                state, i = 1, i + 1
                continue
            if c == "'":
                state, i = 2, i + 1
                continue
            if c == '/' and i + 1 < n and text[i + 1] == '/':
                state, i = 3, i + 2
                continue
            if c == '/' and i + 1 < n and text[i + 1] == '*':
                state, i = 4, i + 2
                continue
            if c.isalpha() or c in '_$' or ord(c) > 127:
                j = i + 1
                while j < n and (text[j].isalnum() or text[j] in '_$' or ord(text[j]) > 127):
                    j += 1
                out.append((i, j, text[i:j]))
                i = j
                continue
            i += 1
            continue
        if state in (1, 2, 5):
            if c == '\\':
                i += 2
                continue
            if state == 5 and text.startswith('"""', i):
                state, i = 0, i + 3
                continue
            if state == 1 and c == '"':
                state = 0
            if state == 2 and c == "'":
                state = 0
            i += 1
            continue
        if state == 3:
            if c == '\n':
                state = 0
            i += 1
            continue
        if state == 4:
            if c == '*' and i + 1 < n and text[i + 1] == '/':
                state, i = 0, i + 2
                continue
            i += 1
            continue
    return out


def main():
    apply = '--apply' in sys.argv

    classes = {}
    fields = collections.defaultdict(set)
    methods = collections.defaultdict(set)
    with open(TINY, encoding='utf-8') as fh:
        for ln in fh:
            if ln.startswith('c\t'):
                p = ln.rstrip('\n').split('\t')
                if len(p) >= 3 and p[1].startswith('net/minecraft/'):
                    classes[p[1]] = p[2]
            elif ln.startswith('\t'):
                p = ln.rstrip('\n').split('\t')
                if len(p) >= 5 and p[1] in ('f', 'm') and p[3]:
                    (fields if p[1] == 'f' else methods)[p[3]].add(p[4])

    ours = set()
    if os.path.exists(KINDS):
        for ln in open(KINDS, encoding='utf-8').read().splitlines()[1:]:
            p = ln.split('\t')
            if len(p) >= 3:
                ours.add(p[2])

    # simple name for a class: unique over the whole mapping, else skip
    simple_count = collections.Counter(v.rsplit('/', 1)[-1] for v in classes.values())
    class_full = {k.replace('/', '.'): v.replace('/', '.') for k, v in classes.items()}
    id_renames = {}
    for id_, targets in list(fields.items()) + list(methods.items()):
        if len(targets) == 1:
            id_renames[id_] = next(iter(targets))
    for id_ in ours:
        id_renames.pop(id_, None)

    print(f'mapping: {len(classes)} classes, {len(fields)} field ids, {len(methods)} method ids')
    print(f'usable: {len(class_full)} full class paths, '
          f'{sum(1 for k, v in classes.items() if simple_count[v.rsplit("/", 1)[-1]] == 1)} unique simple names, '
          f'{len(id_renames)} member ids')

    # original simple class id -> new simple name (only unique ones)
    class_simple = {}
    for k, v in classes.items():
        simple = v.rsplit('/', 1)[-1]
        if simple_count[simple] == 1:
            class_simple[k.rsplit('/', 1)[-1]] = simple

    hits = collections.Counter()
    files = 0
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if not f.endswith('.java'):
                continue
            p = os.path.join(dp, f)
            text = open(p, encoding='utf-8', errors='surrogateescape').read()
            if 'class_' not in text and 'field_' not in text and 'method_' not in text:
                continue
            # whole paths first: net.minecraft.class_1297 -> the mapped dotted path
            def repl_path(m):
                hits['class-path'] += 1
                n[0] += 1
                return class_full[m.group(0)]
            n = [0]
            text = re.sub(r'(?<![\w$.])net\.minecraft\.class_\d+(?![\w$])', repl_path, text)
            toks = lex(text)
            parts, last = [], 0
            i = 0
            while i < len(toks):
                s, e, tok = toks[i]
                new = None
                # a bare class id only: after a dot it is the tail of a qualified name, and
                # only the whole net.minecraft.class_N path may change there
                if tok in class_simple and not text[s - 1:s] == '.':
                    new = class_simple[tok]
                    hits['class'] += 1
                elif tok in id_renames:
                    new = id_renames[tok]
                    hits['member'] += 1
                if new:
                    parts.append(text[last:s])
                    parts.append(new.replace('/', '.'))
                    last = e
                    n[0] += 1
                i += 1
            n = n[0]
            if n:
                parts.append(text[last:])
                files += 1
                if apply:
                    with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as fh:
                        fh.write(''.join(parts))
    print(f'renamed: {sum(hits.values())} identifiers in {files} files  {dict(hits)}')


main()
