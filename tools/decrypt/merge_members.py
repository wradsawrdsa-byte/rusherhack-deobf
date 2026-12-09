"""Merge a new member table into the established one, trusting the old rows unless they lie.

The first-generation table was produced by classes that really initialised, so its rows are
ground truth -- except where a row contradicts the call site that produced it.  The field table
and the method table share one key space, so a method's key can come back as an unrelated field;
those rows were accepted by the old arity-only check and are now recognisable, because the call
site's descriptor (minus the two trailing key longs) is the member's own signature.

Merging therefore keeps the old row when both tables agree with the call site, keeps it when the
new table has nothing better to offer, and replaces it only when the old row *contradicts* its own
site and the new one explains it.  A key that resolves two different ways inside one table is
settled by preferring the row that agrees with the site; if none does, the last row wins so the
choice is deterministic.

Usage: python tools/decrypt/merge_members.py old.tsv new.tsv out.tsv
"""

import collections
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import resolve_members as rm  # noqa: E402


def as_row(p):
    return dict(kind=p[6], alias=p[9], static=p[10] == '1', site_desc=p[5])


def load(path):
    """key -> list of rows, in file order."""
    rows = collections.defaultdict(list)
    for line in open(path, encoding='utf-8'):
        p = line.rstrip('\n').split('\t')
        if len(p) < 13:
            continue
        try:
            key = int(p[11])
        except ValueError:
            continue
        rows[key].append(p)
    return rows


def pick(candidates):
    """The row that best explains its call site: an agreeing row, else the last one seen."""
    for row in reversed(candidates):
        if rm.agrees(as_row(row)):
            return row
    return candidates[-1]


def main():
    old_path, new_path, out_path = sys.argv[1:4]
    old = load(old_path)
    new = load(new_path)

    merged = {}
    kept = repaired = added = dropped = 0
    for key, candidates in old.items():
        mine = pick(candidates)
        other = pick(new[key]) if key in new else None
        if other is not None and not rm.agrees(as_row(mine)) and rm.agrees(as_row(other)):
            merged[key] = other
            repaired += 1
        else:
            merged[key] = mine
            kept += 1
    for key, candidates in new.items():
        if key in merged:
            continue
        other = pick(candidates)
        if not rm.agrees(as_row(other)):
            # a key this table cannot explain is not worth importing: the rewriter would
            # reject it anyway, and it would look like knowledge we do not have
            dropped += 1
            continue
        merged[key] = other
        added += 1

    with open(out_path, 'w', encoding='utf-8') as f:
        for key in sorted(merged):
            f.write('\t'.join(merged[key]) + '\n')

    print('old keys', len(old), 'new keys', len(new))
    print('kept from old', kept, 'repaired', repaired, 'added', added,
          'dropped (no agreeing row)', dropped)
    print('total', len(merged))


if __name__ == '__main__':
    main()
