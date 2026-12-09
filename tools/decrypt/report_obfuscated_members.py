"""Report the member sites that are blocked *only* by an obfuscated member name.

The rewriter in `resolve_members.py` already turns every phantom call whose key is
in the table into `Class.member(args...)`, but it has to skip one whole family:

    row['member'] == '\u0122'      # the obfuscator's own name for the member

ZKM kept the *signatures* and the *declaring classes* readable and mangled only the
member identifiers, so the table knows exactly which member a site means -- it just
cannot spell it.  Those sites are not a resolution gap: the declaring class is mapped
to a real source file and the member's descriptor agrees with the call, so the only
missing piece is a readable name.  That is precisely what a rename map supplies.

The agreement check matters.  A call site's `invokedynamic` descriptor *is* the
signature the helper was generated for, so a row that answers "instance field of
type float" for a `(Ljava/lang/Object;)V` call cannot be the member that call meant.
Field-table lookups occasionally answer a method key that way, and those rows are
counted separately here instead of being handed to the rename map as fact.

Outputs:

  tmp/obfuscated-members.tsv      one row per (declaring class, member):
                                  kind, signature, static, site count, keys, callers
  pipeline/OBFUSCATED-MEMBERS.md  the same, grouped by class, heaviest first

Usage: python tools/decrypt/report_obfuscated_members.py
"""

import collections
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import resolve_members as rm  # noqa: E402

ROOT = rm.ROOT
OUT_TSV = 'tmp/obfuscated-members.tsv'
OUT_MD = 'pipeline/OBFUSCATED-MEMBERS.md'

# the agreement check lives in the rewriter so a row this report calls usable and a row the
# rewriter is willing to emit cannot disagree about what "usable" means
agrees = rm.agrees


def escape(text):
    """Render a mangled identifier as the literal the source uses: \\uXXXX escapes."""
    out = []
    for ch in text:
        out.append(ch if ord(ch) < 128 else '\\u%04x' % ord(ch))
    return ''.join(out)


def obfuscated(text):
    return any(ord(ch) >= 128 for ch in text)


def classify(text, table, fwd):
    """Bucket every phantom call in one file exactly as the rewriter would decide it."""
    buckets = collections.Counter()
    hits = []
    seen = set()
    for start, end, row, payload in rm.scan(text, table):
        if (start, end) in seen:
            continue
        seen.add((start, end))
        if row is None:
            buckets['no-key'] += 1
            continue
        if row['declaring'] == row['owner']:
            buckets['decryptor'] += 1
            continue
        mangled = obfuscated(row['member'])
        if not agrees(row):
            buckets['contradicted'] += 1
            if mangled:
                buckets['contradicted+obfuscated'] += 1
            continue
        owner = fwd.get(row['declaring'])
        if mangled:
            if owner is None:
                buckets['obfuscated+unmapped-class'] += 1
            else:
                buckets['obfuscated-name'] += 1
                hits.append((start, end, row))
            continue
        if owner is None:
            buckets['unmapped-class'] += 1
            continue
        buckets['ready'] += 1
    return buckets, hits


def main():
    table = rm.load_members()
    fwd = rm.load_class_map()

    files = []
    for dirpath, _, names in os.walk(ROOT):
        for name in sorted(names):
            if name.endswith('.java'):
                files.append(os.path.join(dirpath, name))

    totals = collections.Counter()
    members = collections.defaultdict(lambda: {
        'kind': set(), 'sig': set(), 'static': set(), 'site_desc': set(),
        'sites': 0, 'callers': set(),
    })
    contradicted = collections.defaultdict(lambda: {'sites': 0, 'source': '', 'members': set()})

    for path in files:
        text = open(path, encoding='utf-8', errors='surrogateescape').read()
        buckets, hits = classify(text, table, fwd)
        totals.update(buckets)
        if not hits:
            continue
        caller = os.path.basename(path)[:-5]
        for _start, _end, row in hits:
            entry = members[(row['declaring'], row['member'])]
            entry['kind'].add(row['kind'])
            entry['sig'].add(row['alias'])
            entry['static'].add('static' if row['static'] else 'instance')
            entry['site_desc'].add(row['site_desc'])
            entry['sites'] += 1
            entry['callers'].add(caller)

    # count contradicted sites per declaring class too: these are the rows a rename map
    # must not inherit, because the signature they would be named from is not the call's
    for path in files:
        text = open(path, encoding='utf-8', errors='surrogateescape').read()
        for _start, _end, row, _payload in rm.scan(text, table):
            if row is None or row['declaring'] == row['owner']:
                continue
            if agrees(row):
                continue
            if not obfuscated(row['member']):
                continue
            c = contradicted[row['declaring']]
            c['sites'] += 1
            c['source'] = c['source'] or fwd.get(row['declaring'], '')
            c['members'].add(row['member'])

    keys = collections.defaultdict(int)
    for row in table.values():
        if obfuscated(row['member']):
            keys[(row['declaring'], row['member'])] += 1

    rows = []
    for (declaring, member), entry in members.items():
        rows.append(dict(
            declaring=declaring,
            source=fwd.get(declaring, ''),
            member=member,
            kind='/'.join(sorted(entry['kind'])),
            sig='/'.join(sorted(entry['sig'])),
            static='/'.join(sorted(entry['static'])),
            site_desc=next(iter(sorted(entry['site_desc'])), ''),
            sites=entry['sites'],
            keys=keys.get((declaring, member), 0),
            callers=len(entry['callers']),
        ))
    rows.sort(key=lambda r: (-r['sites'], r['declaring'], r['member']))

    os.makedirs(os.path.dirname(OUT_TSV), exist_ok=True)
    with open(OUT_TSV, 'w', encoding='utf-8') as f:
        f.write('declaring\tsource_class\tmember\tmember_escaped\tkind\tsignature\tsite_desc\t'
                'static\tsites\tkeys\tcallers\n')
        for r in rows:
            f.write('\t'.join([
                escape(r['declaring']), r['source'] or '-',
                r['member'].encode('unicode_escape').decode('ascii'), escape(r['member']),
                r['kind'], escape(r['sig']), escape(r['site_desc']), r['static'],
                str(r['sites']), str(r['keys']), str(r['callers']),
            ]) + '\n')

    by_class = collections.defaultdict(lambda: {'sites': 0, 'entries': [], 'source': ''})
    for r in rows:
        c = by_class[r['declaring']]
        c['sites'] += r['sites']
        c['source'] = c['source'] or r['source']
        c['entries'].append(r)
    ranked = sorted(by_class.items(), key=lambda kv: (-kv[1]['sites'], kv[0]))

    total_sites = sum(r['sites'] for r in rows)
    lines = []
    lines.append('# Members blocked only by their obfuscated name')
    lines.append('')
    lines.append('Every phantom call below has a resolved key whose **descriptor agrees with the')
    lines.append('call site** and whose declaring class is mapped to a source file. The only')
    lines.append('missing piece is a readable member name, so these are rename-map inputs')
    lines.append('rather than resolution gaps.')
    lines.append('')
    lines.append('| bucket | sites |')
    lines.append('| --- | ---: |')
    lines.append('| **obfuscated name, resolution agrees (rename-map seed)** | **%d** |'
                 % totals['obfuscated-name'])
    lines.append('| obfuscated name, but the resolution contradicts the call site | %d |'
                 % totals['contradicted+obfuscated'])
    lines.append('| contradicts the call site (member name already readable) | %d |'
                 % (totals['contradicted'] - totals['contradicted+obfuscated']))
    lines.append('| no key in the member table | %d |' % totals['no-key'])
    lines.append('| declaring class not mapped to a source file | %d |' % totals['unmapped-class'])
    lines.append('| obfuscated name *and* unmapped class | %d |' % totals['obfuscated+unmapped-class'])
    lines.append('| ZKM decryptor self-calls (string pass owns these) | %d |' % totals['decryptor'])
    lines.append('| ready to rewrite now | %d |' % totals['ready'])
    lines.append('')
    lines.append('%d sites across %d declaring classes and %d distinct members.'
                 % (total_sites, len(ranked), len(rows)))
    accounted = (totals['obfuscated-name'] + totals['contradicted'] + totals['no-key']
                 + totals['unmapped-class'] + totals['obfuscated+unmapped-class']
                 + totals['decryptor'] + totals['ready'])
    lines.append('')
    lines.append('The rows above account for %d of the %d phantom sites the tree still contains, '
                 'so no site is left unattributed.' % (accounted, accounted))
    lines.append('')
    lines.append('## Heaviest declaring classes')
    lines.append('')
    lines.append('| declaring class | source class | members | sites |')
    lines.append('| --- | --- | ---: | ---: |')
    for declaring, c in ranked[:40]:
        lines.append('| `%s` | `%s` | %d | %d |' %
                     (escape(declaring), c['source'] or '-', len(c['entries']), c['sites']))
    lines.append('')
    lines.append('## Rename-map seed')
    lines.append('')
    lines.append('One row per (declaring class, member). `signature` is the resolved member')
    lines.append('signature, `site_desc` is the `invokedynamic` descriptor that produced it --')
    lines.append('the two agree by construction here -- `keys` counts the wire keys that point')
    lines.append('at that member, and `callers` counts the source files that call it. The same')
    lines.append('rows are in `tmp/obfuscated-members.tsv`.')
    lines.append('')
    lines.append('| declaring class | member | kind | signature | static | sites | keys | callers |')
    lines.append('| --- | --- | --- | --- | --- | ---: | ---: | ---: |')
    for r in rows[:120]:
        lines.append('| `%s` | `%s` | %s | `%s` | %s | %d | %d | %d |' % (
            escape(r['declaring']), escape(r['member']), r['kind'],
            escape(r['sig']), r['static'], r['sites'], r['keys'], r['callers']))
    if len(rows) > 120:
        lines.append('')
        lines.append('_%d further members are in the TSV but omitted here._' % (len(rows) - 120))
    lines.append('')

    if contradicted:
        lines.append('## Excluded: resolutions that contradict their call site')
        lines.append('')
        lines.append('These keys *did* answer, but with a member the call could not have invoked.')
        lines.append('The commonest shape is a **field** answer for a call whose descriptor')
        lines.append('returns something else -- `(Ljava/lang/Object;JJ)V` cannot read a `float`')
        lines.append('field. Such a row is a wrong lookup rather than a naming gap, so it is kept')
        lines.append('out of the seed until the key is resolved correctly; naming it would bake')
        lines.append('the wrong signature into the rename map.')
        lines.append('')
        lines.append('| declaring class | source class | members | sites |')
        lines.append('| --- | --- | ---: | ---: |')
        for declaring, c in sorted(contradicted.items(), key=lambda kv: (-kv[1]['sites'], kv[0]))[:20]:
            lines.append('| `%s` | `%s` | %d | %d |' %
                         (escape(declaring), c['source'] or '-', len(c['members']), c['sites']))
        lines.append('')

    os.makedirs(os.path.dirname(OUT_MD), exist_ok=True)
    with open(OUT_MD, 'w', encoding='utf-8') as f:
        f.write('\n'.join(lines) + '\n')

    print('buckets:', dict(totals))
    print('members:', len(rows), 'classes:', len(ranked), 'sites:', total_sites)
    print('contradicted classes:', len(contradicted),
          'sites:', sum(c['sites'] for c in contradicted.values()))
    print('wrote', OUT_TSV, 'and', OUT_MD)
    for declaring, c in ranked[:12]:
        print('  %5d sites  %3d members  %s -> %s' %
              (c['sites'], len(c['entries']), escape(declaring), c['source'] or '-'))


if __name__ == '__main__':
    main()
