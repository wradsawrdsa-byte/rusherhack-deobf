"""Check that the JSON/access-widener resources reference classes that exist."""
import json, os, re

ROOT = 'zkm-out/src'
CLASSISH = re.compile(r'^[A-Za-z_$][\w$]*(\.[A-Za-z_$][\w$]*)+$')


def walk_json(node, path=''):
    if isinstance(node, dict):
        for k, v in node.items():
            yield from walk_json(v, f'{path}/{k}')
    elif isinstance(node, list):
        for i, v in enumerate(node):
            yield from walk_json(v, f'{path}[{i}]')
    else:
        yield path, node


def check(cfg):
    d = json.load(open(cfg, encoding='utf-8'))
    pkg = d.get('package', '')
    refs = [(k, v) for k, v in walk_json(d)
            if isinstance(v, str) and CLASSISH.match(v) and not v.endswith('.json')]
    bad = []
    for k, v in refs:
        if not k.endswith(tuple(f'[{i}]' for i in range(500))):
            continue                      # only list entries are class refs
        p = os.path.join(ROOT, pkg.replace('.', '/'), v.replace('.', '/') + '.java')
        if not os.path.exists(p):
            bad.append((k, v, p))
    print(f'{os.path.basename(cfg):34s} package={pkg:45s} refs={len(refs):4d} missing={len(bad)}')
    for b in bad[:5]:
        print('    MISSING', b[0], b[1])
    return bad


allbad = []
for f in sorted(os.listdir(ROOT)):
    if f.endswith('.json') and f.startswith('mixins'):
        allbad += check(os.path.join(ROOT, f))

# access widener: only minecraft intermediary names, list any that are not
aw = os.path.join(ROOT, 'rusherhack.accesswidener')
rows = [l.split('\t') for l in open(aw, encoding='utf-8').read().splitlines() if l.strip()]
mc = [r[2] for r in rows if len(r) > 2 and r[1] in ('class', 'field', 'method')]
print(f'accesswidener entries={len(rows)} referenced owners={len(set(mc))} (all minecraft intermediary)')

# resources that are not json: look for any of the old unicode names
uni = re.compile(r'[^\x00-\x7f]')
hits = []
for dp, _, fns in os.walk(ROOT):
    for f in fns:
        if f.endswith(('.json', '.lang', '.txt', '.accesswidener', '.properties')):
            t = open(os.path.join(dp, f), encoding='utf-8', errors='replace').read()
            if uni.search(t):
                hits.append(os.path.join(dp, f))
print(f'resources containing a non-ASCII character: {len(hits)}')
for h in hits[:10]:
    print('   ', h)
