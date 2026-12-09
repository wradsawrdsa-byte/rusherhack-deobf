"""Fix every duplicate declaration that the compiler reports for this tree.

`javac` over the whole tree is the check: it reports "is already defined" for each real clash and
accepts a field next to a getter of the same name. Before the Minecraft rename the tree had 16 such
errors, after it 14; this script removes the rest.

The fixes, all of them:
  * two fields that the class map labelled the same way, in Module_A8CD24 and Module_4E234A;
  * two methods with one name and one parameter list, in C_0207 (setVisibility, onChange);
  * the class in URLConnection.java, which also imported a class of that name;
  * seven locals that are declared twice in one scope (Java forbids a nested block from reusing a
    local name), in Module_A8CD24, Module_8A8ADC, Module_2B0DD0, InventoryUtils and
    DefaultInterpolator.

The later declaration of a pair gets a `_2` suffix, or `_3` when a third one follows. Each edit is
one line, found by line number and by an anchor pattern, so a moved line is still found. A line
that already holds the new name counts as done, so running the script twice changes nothing.

Line numbers count `\\n` only: some files hold stray `\\r` characters inside literals, and
`str.splitlines` would split there too and shift every number after it.

Usage: fix_clashes.py [--apply]
"""
import re
import sys

SRC = 'zkm-out/src'

# file, line, old name, new name, anchor for the line before the fix
EDITS = [
    # two fields with one name
    ('org/rusherhack/client/impl/Module_A8CD24.java', 54, 'Rusherhack$154', 'Rusherhack$154_2',
     r'private final BooleanSetting Rusherhack\$154;'),
    ('org/rusherhack/client/impl/Module_4E234A.java', 59, 'ArgImpl5', 'ArgImpl5_2',
     r'private final NumberSetting<Double> ArgImpl5;'),
    # two methods with one name and one parameter list
    ('org/rusherhack/client/impl/C_0207.java', 972, 'setVisibility', 'setVisibility_2',
     r'public Setting setVisibility\(BooleanSupplier var1\)'),
    ('org/rusherhack/client/impl/C_0207.java', 1185, 'onChange', 'onChange_2',
     r'public NullSetting onChange\(Runnable var1\)'),
    # locals declared twice in one scope
    ('org/rusherhack/client/impl/Module_A8CD24.java', 223, 'local_02290032', 'local_02290032_2',
     r'Module_A8CD24 local_02290032 = object2;'),
    ('org/rusherhack/client/impl/Module_8A8ADC.java', 154, 'local_02070032', 'local_02070032_2',
     r'C_0207 local_02070032 = local_02070032;'),
    ('org/rusherhack/client/impl/Module_2B0DD0.java', 160, 'bl', 'bl_2',
     r'Boolean bl = \(Boolean\)Setting\.getValue\(\);'),
    ('org/rusherhack/client/api/utils/InventoryUtils.java', 323, 'bl3', 'bl3_2',
     r'boolean bl3 = 4 \^ 5;'),
    ('org/rusherhack/client/api/utils/InventoryUtils.java', 326, 'bl3', 'bl3_3',
     r'boolean bl3 = false;'),
    ('org/rusherhack/client/api/utils/InventoryUtils.java', 362, 'bl3', 'bl3_2',
     r'boolean bl3 = 3 >> 1;'),
    ('org/rusherhack/client/api/utils/InventoryUtils.java', 365, 'bl3', 'bl3_3',
     r'boolean bl3 = false;'),
    ('com/github/weisj/jsvg/rh/animation/interpolation/DefaultInterpolator.java', 150,
     'initialColor', 'initialColor_2', r'RGBColor initialColor = extractColor\(initial\);'),
    ('com/github/weisj/jsvg/rh/animation/interpolation/DefaultInterpolator.java', 161,
     'initialColor', 'initialColor_3', r'RGBColor initialColor = extractColor\(initial\);'),
]


def read_text(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def fix_url_connection(apply):
    """The class keeps its name; the imported superclass is spelled in full instead."""
    p = f'{SRC}/org/rusherhack/client/impl/URLConnection.java'
    text = read_text(p)
    if 'import java.net.URLConnection;' not in text:
        return 'already in place'
    text = text.replace('import java.net.URLConnection;\n', '')
    text = text.replace('class URLConnection extends URLConnection',
                        'class URLConnection extends java.net.URLConnection')
    if apply:
        with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
            f.write(text)
    return 'import dropped, superclass spelled in full'


def main():
    apply = '--apply' in sys.argv
    done = already = skipped = 0
    for rel, no, old, new, anchor in EDITS:
        p = f'{SRC}/{rel}'
        lines = read_text(p).split('\n')
        line = lines[no - 1] if 0 < no <= len(lines) else ''

        # only the declared part of the line counts: `Name_2 = Name` is already done
        declared = line.split('=')[0]
        if re.search(r'\b' + re.escape(new) + r'\b', declared) \
                and not re.search(r'\b' + re.escape(old) + r'\b', declared):
            print(f'  ok   {rel}:{no}: already {new}')
            already += 1
            continue
        if old not in line or not re.search(anchor, line):
            hits = [i for i, l in enumerate(lines) if re.search(anchor, l)]
            if not hits:
                print(f'  SKIP {rel}:{no}: no line matches {anchor}')
                skipped += 1
                continue
            no = hits[0] + 1
            line = lines[no - 1]
        lines[no - 1] = line.replace(old, new, 1)
        print(f'  fix  {rel}:{no}: {old} -> {new}')
        done += 1
        if apply:
            with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                f.write('\n'.join(lines))
    print('URLConnection.java:', fix_url_connection(apply))
    print(f'fixed: {done}, already in place: {already}, skipped: {skipped}, '
          + ('applied' if apply else 'dry run'))


main()
