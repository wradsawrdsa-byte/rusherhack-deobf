import collections
exec(open('tools/zkm-deobf/recover_members.py').read().split('def main()')[0])

new2old = {}
for ln in open(MAP, encoding='utf-8'):
    p = ln.rstrip('\n').split('\t')
    if len(p) >= 3 and p[0] != 'oldFull':
        new2old[p[1]] = p[0].rsplit('.', 1)[-1]

pkg = 'org.rusherhack.client.impl'
for name in ['ListHudElementImpl4', 'BindManagerBaseImpl', 'GlobalsImpl']:
    npath = f'{NEW}/{pkg.replace(".", "/")}/{name}.java'
    opath = f'{OLD}/{pkg.replace(".", "/")}/{name}.java'
    if not (npath and __import__('os').path.exists(npath)):
        npath = f'{NEW}/org/rusherhack/client/{name}.java'
        opath = f'{OLD}/org/rusherhack/client/{name}.java'
    nm = members(read(npath))
    om = members(read(opath))
    nk = set()
    for kind, key, _ in nm:
        nk.add(('f', new2old.get(key, key)) if kind == 'f'
               else ('m', (new2old.get(key[0], key[0]), tuple(new2old.get(x, x) for x in key[1]))))
    ok = {key for kind, key, _ in om}
    print('=' * 12, name, '| new keys:', len(nk), 'old keys:', len(ok), 'shared:', len(nk & ok))
    print('  new sample:', list(nk)[:4])
    print('  old sample:', list(ok)[:4])
