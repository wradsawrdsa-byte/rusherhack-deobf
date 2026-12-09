"""Give each placeholder a name that says what it is.

The placeholders have no recoverable real names, but the tree does show where each one
lives: a field declared in a class body, a method declared in a class body, or a local
declared inside a method. That is enough to replace C_xxxx with field_xxxx, method_xxxx
or local_xxxx. Names that are never declared in the tree (references to members of classes
Vineflower never wrote) are marked member_xxxx.

Usage: describe_placeholders.py [--apply]
"""
import os, re, sys, collections, json

SRC = 'zkm-out/src'
IDMAP = 'zkm-out/identifier-renames.tsv'
MODS = r'(?:public|private|protected|static|final|abstract|synchronized|native|volatile|transient|default|strictfp)'
TYPE = r'[\w$.<>\[\], ?]+?'


def lex(text):
    """[(start, end, token, depth)] for identifiers in code, with brace depth."""
    out = []
    i, n, state, depth = 0, len(text), 0, 0
    while i < n:
        c = text[i]
        if state == 0:
            if c == '"':
                if text.startswith('"""', i):
                    state = 5; i += 3; continue
                state = 1; i += 1; continue
            if c == "'":
                state = 2; i += 1; continue
            if c == '/' and i + 1 < n and text[i + 1] == '/':
                state = 3; i += 2; continue
            if c == '/' and i + 1 < n and text[i + 1] == '*':
                state = 4; i += 2; continue
            if c == '{':
                depth += 1; i += 1; continue
            if c == '}':
                depth -= 1; i += 1; continue
            if c.isalpha() or c in '_$' or ord(c) > 127:
                j = i + 1
                while j < n and (text[j].isalnum() or text[j] in '_$' or ord(text[j]) > 127):
                    j += 1
                out.append((i, j, text[i:j], depth))
                i = j; continue
            i += 1; continue
        if state in (1, 2, 5):
            if c == '\\':
                i += 2; continue
            if state == 5 and text.startswith('"""', i):
                state = 0; i += 3; continue
            if state == 1 and c == '"':
                state = 0
            if state == 2 and c == "'":
                state = 0
            i += 1; continue
        if state == 3:
            if c == '\n':
                state = 0
            i += 1; continue
        if state == 4:
            if c == '*' and i + 1 < n and text[i + 1] == '/':
                state = 0; i += 2; continue
            i += 1; continue
    return out


def classify(text, toks, name):
    """field / method / local / member for one placeholder name in one file.

    A declaration is a place where the name comes right after a type. A cast, a call
    on an object, a constructor call and a return all put something else before it.
    """
    kinds = []
    for (s, e, tok, depth) in toks:
        if tok != name:
            continue
        line_start = text.rfind('\n', 0, s) + 1
        line_end = text.find('\n', e)
        if line_end == -1:
            line_end = len(text)
        pre = text[line_start:s]           # text before the name on its own line
        rest = text[e:].lstrip()           # first character after the name
        head = pre.strip()
        if not head or head.endswith(('.', 'new', '->', '?', ':')):
            continue
        if not re.search(r'[\w$>\]]$', head):   # a type must come right before it
            continue
        if depth == 1:
            if rest[:1] in (';', '='):
                kinds.append('field')
            elif rest[:1] == '(':
                kinds.append('method')
        elif depth >= 2:
            if rest[:1] in (';', '=', ',', ')', ':'):
                kinds.append('local')
            elif rest[:1] == '(' and re.search(r'[\w$>\]]\s+[\w$>\.\[\]]+$', head):
                kinds.append('method')
    if 'field' in kinds:
        return 'field'
    if 'method' in kinds:
        return 'method'
    if 'local' in kinds:
        return 'local'
    return 'member' if kinds else None


def main():
    apply = '--apply' in sys.argv
    # take the placeholders from the tree itself: the records left by the earlier
    # passes do not list every name, but a C_<hex> identifier is unambiguous
    placeholders = set()
    pat = re.compile(r'^C_[0-9A-F]{4,16}$')
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if not f.endswith('.java'):
                continue
            text = open(os.path.join(dp, f), encoding='utf-8', errors='surrogateescape').read()
            if 'C_' not in text:
                continue
            placeholders.update(tok for (_, _, tok, _) in lex(text) if pat.match(tok))

    # a name that the class map already uses is a class, not a member: never touch it
    class_names = set()
    for ln in open('zkm-out/class-renames-final.tsv', encoding='utf-8'):
        p = ln.rstrip('\n').split('\t')
        if len(p) >= 3 and p[0] != 'oldFull':
            class_names.add(p[1])
    shadowed = placeholders & class_names
    placeholders -= shadowed
    if shadowed:
        print(f'kept aside {len(shadowed)} names that are also class names')

    found = collections.defaultdict(collections.Counter)
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if not f.endswith('.java'):
                continue
            text = open(os.path.join(dp, f), encoding='utf-8', errors='surrogateescape').read()
            if 'C_' not in text:
                continue
            toks = lex(text)
            seen = {tok for (_, _, tok, _) in toks if tok in placeholders}
            for name in seen:
                k = classify(text, toks, name)
                # only a declaration decides the kind: a file that merely uses the name
                # must not outvote the one file that declares it
                if k and k != 'member':
                    found[name][k] += 1

    kinds = {}
    for name in sorted(placeholders):
        # the same placeholder string can be a field in one class and a method in
        # another (ZKM reused names per class), so only one kind of declaration
        # allows a kind prefix; anything else stays a plain member
        decl = set(found[name])
        kinds[name] = decl.pop() if len(decl) == 1 else 'member'
    counter = collections.Counter(kinds.values())
    print(f'placeholders: {len(placeholders)}  classified: {len(kinds)}  {dict(counter)}')
    print('unclassified:', len(placeholders) - len(kinds))

    rename = {}
    for name, kind in kinds.items():
        hexpart = name[2:]                    # C_01F8 -> 01F8
        rename[name] = f'{kind}_{hexpart}'
    print('example:', list(rename.items())[:6])

    if apply:
        n_hits = n_files = 0
        for dp, _, fns in os.walk(SRC):
            for f in fns:
                if not f.endswith('.java'):
                    continue
                p = os.path.join(dp, f)
                text = open(p, encoding='utf-8', errors='surrogateescape').read()
                if 'C_' not in text:
                    continue
                toks = lex(text)
                parts, last, hits = [], 0, 0
                for (s, e, tok, _) in toks:
                    if tok in rename:
                        parts.append(text[last:s]); parts.append(rename[tok])
                        last = e; hits += 1
                if hits:
                    parts.append(text[last:])
                    with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as fh:
                        fh.write(''.join(parts))
                    n_files += 1; n_hits += hits
        with open('zkm-out/placeholder-kinds.tsv', 'w', encoding='utf-8', newline='\n') as fh:
            fh.write('placeholder\tkind\tnewName\n')
            for name in sorted(rename):
                fh.write(f'{name}\t{kinds[name]}\t{rename[name]}\n')
        print(f'renamed {n_hits} occurrences in {n_files} files')


main()
