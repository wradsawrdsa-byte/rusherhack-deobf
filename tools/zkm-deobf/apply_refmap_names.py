"""Write the member names that mixins.rusherhack.refmap.json holds into the tree.

The refmap is `{className: {name: descriptor}}`. A descriptor is a Minecraft intermediary member
reference, `field_12345:Lnet/minecraft/class_241;` or `method_12345(Lnet/minecraft/class_2596;)V`.

Two kinds of key appear:
  * a plain name (`channel`, `doSendPacket`) - the Minecraft member name the accessor targets;
  * a full descriptor (`Lnet/minecraft/client/Minecraft;screen:L...;`) - a Minecraft member that a
    shadow or an overwrite uses.

Matching is by descriptor, never by line number:
  1. translate the intermediary descriptor to Minecraft names with the jar's own tiny mapping
     (rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny);
  2. parse the declarations of the tree file that has the same path as the refmap class;
  3. compare kind, parameter types and return type with simple class names, ignoring generics.

A name is written only when the descriptor matches exactly one declaration and the class file names
the key in an @Accessor or @Invoker annotation, so a look-alike signature cannot take a wrong name.

Usage: apply_refmap_names.py [--apply]
"""
import json
import os
import re
import sys
import zipfile

SRC = 'zkm-out/src'
JAR = '../rusherhack-crackedbysub5larp.jar'
TINY = 'rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny'

PRIM = {'V': 'void', 'Z': 'boolean', 'B': 'byte', 'C': 'char', 'S': 'short', 'I': 'int',
        'J': 'long', 'F': 'float', 'D': 'double'}


def load_tiny():
    """Map intermediary class and member ids to Minecraft names."""
    classes, members = {}, {}
    with open(TINY, encoding='utf-8') as f:
        for line in f:
            p = line.rstrip('\n').split('\t')
            if p[0] == 'c' and len(p) >= 3:
                classes[p[1]] = p[2]
            elif p[0] == '' and len(p) >= 5 and p[1] in ('m', 'f'):
                members[(p[1], p[3])] = p[4]
    return classes, members


def split_desc(desc):
    """`(Lnet/minecraft/class_2596;I)V` -> (['net/minecraft/class_2596', 'int'], 'void')."""
    params, ret = [], 'void'
    m = re.match(r'^\((.*)\)(.+)$', desc)
    if not m:
        return None, None
    body, ret_s = m.group(1), m.group(2)
    i = 0
    while i < len(body):
        arr = 0
        while i < len(body) and body[i] == '[':
            arr += 1
            i += 1
        if i >= len(body):
            break
        if body[i] == 'L':
            j = body.index(';', i)
            params.append(body[i + 1:j] + '[]' * arr)
            i = j + 1
        else:
            params.append(PRIM.get(body[i], body[i]) + '[]' * arr)
            i += 1
    if ret_s.startswith('L'):
        ret = ret_s[1:-1]
    else:
        ret = PRIM.get(ret_s, ret_s)
    return params, ret


def simple(t, classes):
    """Java type text -> simple name, with the intermediary class translated."""
    t = re.sub(r'@[\w.]+(\([^)]*\))?\s*', '', t).strip()
    t = re.sub(r'<.*>', '', t)
    arr = '[]' * t.count('[]')
    t = t.replace('[]', '').strip()
    if t.startswith('L') and t.endswith(';'):
        t = t[1:-1]
    t = t.replace('.', '/')
    t = classes.get(t, t)
    return t.split('.')[-1] if '.' in t else t.split('/')[-1] + arr


FIELDS = re.compile(r'^[ \t]*(?:(?:public|protected|private|static|final|transient|volatile)\s+)*'
                    r'([\w.$\[\]<>, ?]+?)\s+([A-Za-z_$][\w$]*)\s*(?:=[^;]*)?;\s*$')
METHODS = re.compile(r'^[ \t]*(?:(?:public|protected|private|static|final|abstract|default|'
                     r'synchronized|native)\s+)*(?:<[^>]+>\s*)?([\w.$\[\]<>, ?]+?)\s+'
                     r'([A-Za-z_$][\w$]*)\s*\(([^)]*)\)')


def declarations(text):
    out = []
    for line in text.split('\n'):
        s = line.strip()
        if not s or s.startswith(('//', '*', '/*', '@', 'return', 'new ', 'import', 'package')):
            continue
        m = METHODS.match(line)
        if m:
            ret, name, args = m.group(1), m.group(2), m.group(3)
            if name in ('if', 'for', 'while', 'switch', 'catch'):
                continue
            depth, cur, parts = 0, '', []
            for ch in args:
                if ch == '<':
                    depth += 1
                elif ch == '>':
                    depth -= 1
                if ch == ',' and depth == 0:
                    parts.append(cur)
                    cur = ''
                else:
                    cur += ch
            if cur.strip():
                parts.append(cur)
            types = []
            for p in parts:
                p = p.strip()
                if not p:
                    continue
                bits = p.rsplit(' ', 1)
                types.append(bits[0] if len(bits) == 2 else p)
            out.append(('m', name, types, ret))
            continue
        m = FIELDS.match(line)
        if m:
            out.append(('f', m.group(2), [], m.group(1)))
    return out


def main():
    apply = '--apply' in sys.argv
    z = zipfile.ZipFile(JAR)
    refmap = json.loads(z.read('mixins.rusherhack.refmap.json'))['mappings']
    classes, members = load_tiny()

    stats = {'written': 0, 'already': 0, 'no_descriptor_match': 0, 'not_a_member_name': 0,
             'ambiguous': 0, 'no_file': 0, 'mc_name': 0, 'annotated': 0}
    # every name the refmap can hold is a Minecraft member name; a key that equals one is a
    # reference to Minecraft code, never the name of a member of this mod
    mc_names = set(members.values())
    details, written = [], []

    for cls, entries in refmap.items():
        path = f'{SRC}/{cls}.java'
        if not os.path.exists(path):
            stats['no_file'] += len(entries)
            continue
        text = open(path, encoding='utf-8', errors='surrogateescape').read()
        decls = declarations(text)
        for key, desc in entries.items():
            if key.startswith('L') or '(' in key or key.endswith(';'):
                stats['not_a_member_name'] += 1
                continue
            if key in mc_names:
                stats['mc_name'] += 1
                if f'"{key}"' in text:
                    stats['annotated'] += 1
                continue

            # what does the descriptor ask for?
            if desc.startswith(('field_', 'method_')) and ':' in desc and '(' not in desc:
                kind, rest = 'f', desc.split(':', 1)[1]
                want = ([], simple(rest, classes))
            elif '(' in desc:
                kind = 'm'
                params, ret = split_desc(desc[desc.index('('):])
                want = ([simple(p, classes) for p in params], simple(ret, classes))
            else:
                stats['not_a_member_name'] += 1
                continue

            cand = []
            for d in decls:
                if d[0] != kind:
                    continue
                if [simple(t, classes) for t in d[2]] == want[0] and simple(d[3], classes) == want[1]:
                    cand.append(d)
            if not cand:
                stats['no_descriptor_match'] += 1
                continue
            if any(c[1] == key for c in cand):
                stats['already'] += 1
                continue
            if len({c[1] for c in cand}) > 1 or f'("{key}")' not in text:
                stats['ambiguous'] += 1
                details.append((cls, key, desc, [c[1] for c in cand]))
                continue
            old = cand[0][1]
            written.append((cls, old, key))

    print(f'refmap classes: {len(refmap)}, entries: {sum(len(v) for v in refmap.values())}')
    print('not a member name (Minecraft member descriptor):', stats['not_a_member_name'])
    print('key is a Minecraft member name (of which', stats['annotated'],
          'are already written in an annotation of that class):', stats['mc_name'])
    print('name already in place:', stats['already'])
    print('no declaration with that descriptor:', stats['no_descriptor_match'])
    print('ambiguous or not annotated with the key:', stats['ambiguous'])
    print('class file missing:', stats['no_file'])
    print('names to write:', len(written))
    for d in details[:10]:
        print('   ambiguous:', d[0].split('/')[-1], d[1], '->', d[3])

    if apply and written:
        for cls, old, new in written:
            p = f'{SRC}/{cls}.java'
            t = open(p, encoding='utf-8', errors='surrogateescape').read()
            t = re.sub(r'\b' + re.escape(old) + r'\b', new, t)
            with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write(t)
            print(f'  wrote {cls.split("/")[-1]}: {old} -> {new}')
    print('applied' if apply else 'dry run')


main()
