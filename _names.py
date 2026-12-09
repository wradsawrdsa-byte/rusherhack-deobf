"""Collect rename data for every hash-named class: kind, superclass, interfaces, module name.

Writes names.tsv: path, current simple name, fqn, kind, super, interfaces, superString, nestHost
"""

import os
import re
import subprocess
import sys

ROOT = 'src/main/java'
JAR = 'dist/RusherHack-2.0.8-deobf-v13.jar'
HASH = re.compile(r'^(?:[A-Za-z][A-Za-z0-9]*_)?(?:[A-Za-z][A-Za-z0-9]*_)?[0-9A-F]{6}$')
DECL = re.compile(r'^(?:public\s+|final\s+|abstract\s+|sealed\s+|non-sealed\s+)*(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)', re.M)
SUPER = re.compile(r'^\s*extends\s+([\w.$]+)', re.M)
IMPL = re.compile(r'^\s*implements\s+([\w.$,\s]+)', re.M)
SUPER_CALL = re.compile(r'\bsuper\("([^"]{2,60})"')


def main():
    rows = []
    for dirpath, _, names in os.walk(ROOT):
        for name in names:
            if not name.endswith('.java'):
                continue
            simple = name[:-5]
            if not HASH.match(simple):
                continue
            path = os.path.join(dirpath, name)
            text = open(path, encoding='utf-8', errors='surrogateescape').read()
            head = text
            m = DECL.search(head)
            kind = m.group(1) if m else '?'
            sup = SUPER.search(head)
            impl = IMPL.search(head)
            sc = SUPER_CALL.search(text[:8000])
            pkg = os.path.dirname(os.path.relpath(path, ROOT)).replace(os.sep, '.')
            rows.append([path, simple, pkg + '.' + simple, kind,
                         sup.group(1) if sup else '', impl.group(1).replace(' ', '') if impl else '',
                         sc.group(1) if sc else '', ''])
    names = [r[2] for r in rows]
    for i in range(0, len(names), 60):
        chunk = names[i:i + 60]
        out = subprocess.run(['javap', '-v', '-p', '-classpath', JAR] + chunk,
                             capture_output=True, text=True, errors='replace').stdout
        current = None
        for line in out.splitlines():
            m = re.match(r'^(?:public |final |abstract )*(?:class|interface|enum|record) ([\w.$]+)', line)
            if m:
                current = m.group(1)
                continue
            if line.startswith('NestHost:') and current:
                host = line.split()[-1].replace('/', '.')
                for r in rows:
                    if r[2] == current.replace('.', '.', 1) or r[2].endswith(current):
                        r[7] = host
    with open('names.tsv', 'w', encoding='utf-8') as f:
        for r in rows:
            f.write('\t'.join(r) + '\n')
    print('rows:', len(rows), 'with nest host:', sum(1 for r in rows if r[7]),
          'with module name:', sum(1 for r in rows if r[6]))


if __name__ == '__main__':
    main()
