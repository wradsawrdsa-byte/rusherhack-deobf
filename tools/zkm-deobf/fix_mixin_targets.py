"""Name the real Minecraft class in the 8 `@Mixin(class_XXXX.class)` annotations.

The build left some annotations with an intermediary id instead of the Minecraft name, and next to
some of them a broken import of the form `import net.minecraft.client.DeltaTracker.class_9781;`.

The class is resolved with the jar's own tiny map. The map lists a nested class as
`net/minecraft/class_9779$class_9781 -> net/minecraft/client/DeltaTracker$Timer`, so the id after
the `$` resolves to the nested class. Each file then gets a correct import of the real class and a
short name in the annotation. The broken import line is removed.

Usage: fix_mixin_targets.py [--apply]
"""
import os
import re
import sys

SRC = 'zkm-out/src'
TINY = 'rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny'
# The tiny map has no class line for these two top-level classes; each mixin file already imports
# the real class, and the refmap names the same target (`pendingConnection` for class_2535).
EXTRA = {'class_2535': 'net.minecraft.network.Connection',
         'class_640': 'net.minecraft.client.multiplayer.PlayerInfo'}
MIXIN = re.compile(r'@Mixin\(class_(\d+)\.class\)')
BAD_IMPORT = re.compile(r'^import [\w.]+\.class_\d+;\n', re.M)


def load_classes():
    """intermediary simple id -> mojmap name with `.` for nested classes."""
    out = {}
    with open(TINY, encoding='utf-8') as f:
        for line in f:
            p = [x for x in line.rstrip('\n').split('\t') if x]
            if len(p) >= 3 and p[0] == 'c':
                out[p[1].split('$')[-1]] = p[2].replace('$', '.')
    return out


def main():
    apply = '--apply' in sys.argv
    classes = load_classes()
    files = []
    for root, _, names in os.walk(SRC):
        for n in names:
            if n.endswith('.java'):
                p = os.path.join(root, n)
                if MIXIN.search(open(p, encoding='utf-8', errors='surrogateescape').read()):
                    files.append(p)

    done = 0
    for p in sorted(files):
        text = open(p, encoding='utf-8', errors='surrogateescape').read()
        ids = MIXIN.findall(text)
        rel = p.replace('\\', '/').replace(SRC + '/', '')
        for cid in ids:
            inter = 'class_' + cid
            fqn = classes.get(inter) or EXTRA.get(inter)
            if not fqn:
                print(f'  SKIP {rel}: no name for {inter}')
                continue
            simple = fqn.split('.')[-1]
            outer = fqn.rsplit('.', 1)[0]
            nested = f'${simple}' in text or re.search(r'\b' + inter + r'\b.*\$', text)
            # broken import of this id, if the decompiler wrote one
            bad = re.search(r'^import ([\w.]+)\.' + inter + r';\n', text, re.M)
            if bad:
                text = BAD_IMPORT.sub('', text, count=1)
            else:
                outer = ''
            need = f'import {outer}.{simple};' if outer else f'import {fqn};'
            if need not in text:
                text = re.sub(r'(\nimport [^\n]+;\n)(?!.*\nimport )', r'\1' + need + '\n', text, count=1) \
                    if 'import ' in text else text.replace('\n\n', f'\n\n{need}\n\n', 1)
            text = MIXIN.sub('@Mixin(%s.class)' % simple, text, count=1)
            print(f'  fix  {rel}: @Mixin({inter}.class) -> @Mixin({simple}.class)   [{need}]')
            done += 1
        if apply and ids:
            with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write(text)
    print(f'files: {len(files)}, annotations fixed: {done}, ' + ('applied' if apply else 'dry run'))


main()
