"""Make a file name match the name of the class it declares, when they differ only by case.

Some ZKM class names are a single lower-case letter (`f`, `k`, `q`). The class map wrote those
into capitalised file names, so `F.java` holds `enum f`. The declaration is the truth here; this
pass renames the file, and changes no code.

Usage: fix_file_names.py [--apply]
"""
import os, sys

SRC = 'zkm-out/src'


def top_level_name(text):
    """Name of the first class, interface, enum or record declared at brace depth 0."""
    depth, i, n = 0, 0, len(text)
    while i < n:
        c = text[i]
        if c == '"' or c == "'":
            q = c
            i += 1
            while i < n:
                if text[i] == '\\':
                    i += 2
                    continue
                if text[i] == q:
                    break
                i += 1
            i += 1
            continue
        if c == '/' and i + 1 < n and text[i + 1] == '/':
            j = text.find('\n', i)
            i = n if j == -1 else j
            continue
        if c == '/' and i + 1 < n and text[i + 1] == '*':
            j = text.find('*/', i + 2)
            i = n if j == -1 else j + 2
            continue
        if c == '{':
            depth += 1
        elif c == '}':
            depth -= 1
        elif depth == 0 and (c.isalpha() or c == '_'):
            j = i
            while j < n and (text[j].isalnum() or text[j] in '_$'):
                j += 1
            word = text[i:j]
            if word in ('class', 'interface', 'enum', 'record'):
                k = j
                while k < n and text[k].isspace():
                    k += 1
                m = k
                while m < n and (text[m].isalnum() or text[m] in '_$'):
                    m += 1
                return text[k:m]
            i = j
            continue
        i += 1
    return None


def main():
    apply = '--apply' in sys.argv
    pairs = []
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if not f.endswith('.java'):
                continue
            p = os.path.join(dp, f)
            stem = f[:-5]
            decl = top_level_name(open(p, encoding='utf-8', errors='surrogateescape').read())
            if not decl or decl == stem or decl.lower() != stem.lower():
                continue
            target = os.path.join(dp, decl + '.java')
            # Windows is case-insensitive: compare against a real directory listing
            if decl + '.java' in os.listdir(dp):
                print('skip, a file with that exact name exists:', target)
                continue
            pairs.append((p, target))
    print(f'files to rename: {len(pairs)}')
    for a, b in pairs:
        print('  ', os.path.relpath(a, SRC), '->', os.path.basename(b))
        if apply:
            tmp = a + '.tmp'
            os.rename(a, tmp)
            os.rename(tmp, b)


main()
