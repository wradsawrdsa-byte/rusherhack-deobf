"""Match the 48 hash-named jsvg classes against upstream jsvg by member names."""

import os
import re
import subprocess
import sys

ROOT = 'src/main/java'

METHOD = re.compile(r'^\s+(?:public|private|protected|static|final|abstract|synchronized|native|default|\s)*[\w.$<>\[\], ?]+\s+([A-Za-z_$][\w$]*)\s*\(', re.M)
FIELD = re.compile(r'^\s+(?:public|private|protected|static|final|transient|volatile|\s)*[\w.$<>\[\], ?]+\s+([A-Za-z_$][\w$]*)\s*[;=]', re.M)
DECL = re.compile(r'^(?:public\s+|final\s+|abstract\s+)*(class|interface|enum|record)\s+([A-Za-z_$][\w$]*)', re.M)


def members_of(path):
    text = open(path, encoding='utf-8', errors='surrogateescape').read()
    names = set(METHOD.findall(text)) | set(FIELD.findall(text))
    names = {n for n in names if n not in ('if', 'for', 'while', 'switch', 'return', 'new', 'catch')}
    return names


def upstream_classes(jar):
    out = subprocess.run(['jar', 'tf', jar], capture_output=True, text=True).stdout
    return [l[:-6].replace('/', '.') for l in out.split() if l.endswith('.class') and '$' not in l]


def upstream_members(jar, classes):
    members = {}
    for i in range(0, len(classes), 60):
        chunk = classes[i:i + 60]
        out = subprocess.run(['javap', '-p', '-classpath', jar] + chunk,
                             capture_output=True, text=True, errors='replace').stdout
        current = None
        for line in out.splitlines():
            m = re.match(r'^(?:public |protected |private )?(?:final |abstract |static )*(?:class|interface|enum) ([\w.$]+)', line)
            if m:
                current = m.group(1)
                members[current] = set()
                continue
            if current is None:
                continue
            t = line.strip().rstrip(';')
            mm = re.search(r'([A-Za-z_$][\w$]*)\s*\(', t)
            if mm and '{' not in t:
                members[current].add(mm.group(1))
                continue
            fm = re.search(r'([A-Za-z_$][\w$]*)\s*$', t)
            if fm:
                members[current].add(fm.group(1))
    return members


def main():
    jar = sys.argv[1]
    rows = [l.rstrip('\n').split('\t') for l in open('_classmap.tsv', encoding='utf-8')]
    targets = [r for r in rows if r[0].startswith('C_')]
    present = {}
    for dirpath, _, names in os.walk(os.path.join(ROOT, 'com', 'github', 'weisj')):
        for n in names:
            if n.endswith('.java'):
                present[n[:-5]] = os.path.join(dirpath, n)
    selected = []
    for old, new in targets:
        if new in present:
            selected.append((old, new, present[new]))
    print('jsvg targets found in tree:', len(selected))
    up = upstream_members(jar, upstream_classes(jar))
    results = []
    for old, new, path in selected:
        mine = members_of(path)
        best = []
        for cls, mem in up.items():
            if not mem or not mine:
                continue
            inter = len(mine & mem)
            if inter < 3:
                continue
            score = inter / len(mine | mem)
            best.append((score, inter, cls))
        best.sort(reverse=True)
        results.append((old, new, best[:2]))
    for old, new, best in results:
        top = ', '.join('%s %.2f(%d)' % (b[2], b[0], b[1]) for b in best)
        print('%-10s %-32s %s' % (old, new, top))


if __name__ == '__main__':
    main()
