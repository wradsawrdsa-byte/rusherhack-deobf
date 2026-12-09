import collections
exec(open('tools/zkm-deobf/recover_members.py').read().split('def main()')[0])

new2old = {}
for ln in open(MAP, encoding='utf-8'):
    p = ln.rstrip('\n').split('\t')
    if len(p) >= 3 and p[0] != 'oldFull':
        new2old[p[1]] = p[0].rsplit('.', 1)[-1]

for name, pkg in [('ListHudElementImpl4', 'org.rusherhack.client.impl'),
                  ('BindManagerBaseImpl', 'org.rusherhack.client.impl')]:
    npath = f'{NEW}/{pkg.replace(".", "/")}/{name}.java'
    opath = f'{OLD}/{pkg.replace(".", "/")}/{name}.java'
    nm = members(read(npath))
    om = members(read(opath))
    print('=' * 20, name, 'new members:', len(nm), 'old members:', len(om))
    print(' new fields:', [(k, n) for kk, k, n in nm if kk == 'f'][:8])
    print(' old fields:', [(k, n) for kk, k, n in om if kk == 'f'][:8])
    print(' new methods:', [(k, n) for kk, k, n in nm if kk == 'm'][:6])
    print(' old methods:', [(k, n) for kk, k, n in om if kk == 'm'][:6])
    ng = collections.defaultdict(list)
    for kk, k, n in nm:
        if kk == 'f':
            ng[('f', new2old.get(k, k))].append(n)
        else:
            ng[('m', (new2old.get(k[0], k[0]), tuple(new2old.get(x, x) for x in k[1])))].append(n)
    og = collections.defaultdict(list)
    for kk, k, n in om:
        og[k].append(n)
    same = sets = 0
    for k, v in ng.items():
        o = og.get(k, [])
        if o and len(o) == len(v):
            same += 1
        if o:
            sets += 1
    print(' groups with same size:', same, ' of new groups', len(ng), '| keys present in both:', sets)
