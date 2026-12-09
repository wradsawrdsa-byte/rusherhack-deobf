"""Rebuild tmp/members.tsv from a fresh resolver run.

The table the rewriter reads had drifted: it is a merge of several earlier runs, and a key that
only an old run produced keeps its old row forever -- including the rows that answer a call site
with a member whose descriptor the site cannot be.  This rebuild keeps the fresh resolver's row
for every key it produced and only carries an old row over when that row still explains its own
call site, so a contradicting key is dropped instead of being rewritten as an unrelated member.

    python tools/decrypt/rebuild_members.py tmp/members7.tsv [--apply]

Without --apply it only reports what would change.
"""

import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import resolve_members as rm  # noqa: E402

ESTABLISHED = 'tmp/members-before-tighten.tsv'
TARGET = 'tmp/members.tsv'
FIELDS = ('kind', 'declaring', 'member', 'alias', 'static')


def load(path):
    table = {}
    for line in open(path, encoding='utf-8'):
        p = line.rstrip('\n').split('\t')
        if len(p) < 13:
            continue
        try:
            key = int(p[11])
        except ValueError:
            continue
        row = dict(owner=p[0], kind=p[6], declaring=p[7], member=p[8], alias=p[9],
                   static=p[10] == '1', site_desc=p[5])
        row['line'] = line if line.endswith('\n') else line + '\n'
        row['key'] = key
        table.setdefault(key, row)
    return table


def same_member(row, old):
    return all(row[f] == old[f] for f in FIELDS)


def main():
    fresh_path = sys.argv[1] if len(sys.argv) > 1 else 'tmp/members7.tsv'
    apply = '--apply' in sys.argv
    fresh = load(fresh_path)
    old = load(ESTABLISHED)

    kept_old = dropped = refreshed = 0
    changed = []
    for key, row in old.items():
        new = fresh.get(key)
        fresh_ok = new is not None and rm.agrees(new)
        old_ok = rm.agrees(row)
        if new is not None and fresh_ok:
            if same_member(new, row):
                kept_old += 1
            else:
                refreshed += 1
                if len(changed) < 12:
                    changed.append((key, row, new))
        elif old_ok:
            # the fresh run could not explain this call site; the established row still can
            kept_old += 1
        else:
            dropped += 1
            if len(changed) < 12:
                changed.append((key, row, new if fresh_ok else None))

    print('established keys:', len(old), 'fresh keys:', len(fresh))
    print('kept from established:', kept_old, 'replaced by fresh row:', refreshed,
          'dropped (contradicts its own call site):', dropped)
    for key, row, new in changed:
        before = row['kind'] + ':' + row['declaring'] + '.' + row['member']
        after = 'dropped' if new is None else new['kind'] + ':' + new['declaring'] + '.' + new['member']
        print('  %d  %s -> %s   site=%s' % (key, before, after, row['site_desc']))

    if not apply:
        print('(dry run; pass --apply to write %s)' % TARGET)
        return

    out = []
    written = set()
    for key, row in old.items():
        new = fresh.get(key)
        if new is not None and rm.agrees(new):
            out.append(new['line'])
            written.add(key)
        elif rm.agrees(row):
            out.append(row['line'])
            written.add(key)
    for key, row in fresh.items():
        if key not in written and rm.agrees(row):
            out.append(row['line'])
    with open(TARGET, 'w', encoding='utf-8', newline='') as f:
        f.writelines(out)
    print('wrote', TARGET, 'rows:', len(out))


if __name__ == '__main__':
    main()
