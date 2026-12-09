"""Name the nested Minecraft classes that still carry an intermediary id.

The decompiler kept the outer class name and left the nested part as its id, so the tree holds
`MultiBufferSource.class_4598` and imports such as
`import com.mojang.blaze3d.platform.InputConstants.class_306;`.

The class is resolved with the jar's own tiny map, which lists a nested class as
`net/minecraft/class_4597$class_4598 -> net/minecraft/client/renderer/MultiBufferSource$BufferSource`.

Matching is by the class path the descriptor gives, never by line number and never by guessing: the
name in front of the id must equal the parent class of the mapped name, so `MultiBufferSource` only
takes the name of `MultiBufferSource$...` and a look-alike id cannot take a wrong name.

Usage: fix_nested_class_ids.py [--apply]
"""
import os
import re
import sys

SRC = 'zkm-out/src'
TINY = 'rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny'
USE = re.compile(r'\b([A-Z][\w$]*)\.(class_\d+)\b')


def load_nested():
    """nested id -> (parent simple name, own simple name)."""
    out = {}
    with open(TINY, encoding='utf-8') as f:
        for line in f:
            p = [x for x in line.rstrip('\n').split('\t') if x]
            if len(p) >= 3 and p[0] == 'c' and '$' in p[1] and '$' in p[2]:
                parts = p[2].split('$')
                out[p[1].split('$')[-1]] = (parts[-2].split('/')[-1], parts[-1])
    return out


def main():
    apply = '--apply' in sys.argv
    nested = load_nested()
    print('nested classes in the map:', len(nested))

    landed = unmatched = 0
    files = {}
    for root, _, names in os.walk(SRC):
        for n in names:
            if not n.endswith('.java'):
                continue
            p = os.path.join(root, n)
            text = open(p, encoding='utf-8', errors='surrogateescape').read()
            if not USE.search(text):
                continue

            def sub(m):
                nonlocal landed, unmatched
                parent, cid = m.group(1), m.group(2)
                hit = nested.get(cid)
                if not hit or hit[0] != parent:
                    unmatched += 1
                    return m.group(0)
                landed += 1
                return f'{parent}.{hit[1]}'

            new = USE.sub(sub, text)
            if new != text:
                files[p] = new

    print(f'names written: {landed}, ids left as they were: {unmatched}, files changed: {len(files)}')
    if apply:
        for p, text in files.items():
            with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write(text)
        print('applied')
    else:
        print('dry run')


main()
