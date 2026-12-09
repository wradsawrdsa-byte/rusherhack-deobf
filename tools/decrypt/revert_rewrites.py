"""Put phantom calls back where an earlier apply replaced them, and re-resolve.

Attribution comes from `tmp/site-index.tsv`: every `resolve_members.py --apply` records the file,
offset and site key of each call it writes, so a site is identified by its key instead of by
matching text.  The row's `written` string is compared with the bytes at that offset first -- an
offset on its own goes stale as soon as the file is edited -- and only a matching row is used.

The phantom text itself comes from the snapshot (`tmp/bak/old`), which predates the member pass.
The key is still in it: the second-to-last `long` of every phantom call *is* the key, so the text
is looked up by key too, not by resemblance.  A key that appears at more than one site in the file
is narrowed by predicting each candidate's rewrite and keeping the one that equals the index row's
`written`; if that does not single one out, the site is left alone.

A site is only restored when the *rebuilt* row will be accepted by the rewriter (readable member
name, mapped target, member declared there, signature agreeing): restoring a phantom the rewriter
then refuses leaves the file worse than the call that is there now.  The index is rewritten along
with the files -- reverted rows are dropped, the rest move by the length deltas -- so it keeps
describing what is actually on disk.

    python tools/decrypt/revert_rewrites.py            # dry run, key attribution
    python tools/decrypt/revert_rewrites.py --apply    # restore phantoms
    python tools/decrypt/revert_rewrites.py --text [--apply]
        # fallback for sites that predate the index: pair by position, then by line skeleton.
        # Kept because it is the only thing that can touch those, but it guesses where the
        # index knows: several sites can produce identical text, so a pairing can be wrong.
"""

import collections
import os
import re
import sys
import zipfile

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
os.chdir(ROOT)
sys.path.insert(0, os.path.join(ROOT, 'tools/decrypt'))
import resolve_members as rm  # noqa: E402

OLD = 'tmp/bak/old/src/main/java'
NEW = 'src/main/java'
OLD_TABLE = 'tmp/members-pre-rebuild.tsv'
INDEX = 'tmp/site-index.tsv'
WORD = re.compile(r'[\w$]')


def load_table(path):
    table = {}
    for line in open(path, encoding='utf-8'):
        p = line.rstrip('\n').split('\t')
        if len(p) < 13:
            continue
        try:
            key = int(p[11])
        except ValueError:
            continue
        table.setdefault(key, dict(owner=p[0], kind=p[6], declaring=p[7], member=p[8],
                                   alias=p[9], static=p[10] == '1', site_desc=p[5]))
    return table


def expression(row, reals, fwd):
    owner = fwd.get(row['declaring'])
    if owner is None:
        return None
    if not all(ord(c) < 128 for c in row['member']):
        return None
    types = rm.param_types(row['alias']) or []
    if row['kind'] == 'M':
        if row['static']:
            args = rm.strip_selector_casts(reals, types)
            return '%s.%s(%s)' % (owner, row['member'], ', '.join(args))
        args = rm.strip_selector_casts(reals[1:], types)
        return '%s.%s(%s)' % (rm.strip_cast(reals[0]), row['member'], ', '.join(args))
    if row['static']:
        return '%s.%s' % (owner, row['member'])
    return '%s.%s' % (rm.strip_cast(reals[0]), row['member'])





def line_bounds(text, pos):
    start = text.rfind('\n', 0, pos) + 1
    end = text.find('\n', pos)
    return start, len(text) if end < 0 else end


def skeleton(text, start, end, spans):
    """The line with every rewritten call in it collapsed to a placeholder."""
    out = []
    cursor = start
    for s, e in spans:
        if s < start or e > end or s < cursor:
            continue
        out.append(text[cursor:s])
        out.append('\x00')
        cursor = e
    out.append(text[cursor:end])
    return re.sub(r'[ \t\r\n]+', ' ', ''.join(out)).strip()


def valid_at(text, pos, expr):
    """A field expression must not be the prefix of a longer identifier."""
    end = pos + len(expr)
    if end < len(text) and WORD.match(expr[-1]) and WORD.match(text[end]):
        return False
    if pos > 0 and WORD.match(expr[0]) and WORD.match(text[pos - 1]):
        return False
    return True


def occurrences(text, expr, dead):
    found = []
    at = text.find(expr)
    while at != -1:
        if valid_at(text, at, expr) and not any(s <= at and at + len(expr) <= e for s, e in dead):
            found.append(at)
        at = text.find(expr, at + len(expr))
    return found


def legacy_pass(do_apply):
    old_table = load_table(OLD_TABLE)
    rebuilt = load_table('tmp/members.tsv')
    key_of = {id(row): key for key, row in old_table.items()}
    fwd = rm.load_class_map()
    decl = rm.build_decl_index(
        [os.path.join(dirpath, name)
         for dirpath, _, names in os.walk(NEW) for name in names if name.endswith('.java')])

    files = []
    for dirpath, _, names in os.walk(OLD):
        for name in names:
            if not name.endswith('.java'):
                continue
            rel = os.path.relpath(os.path.join(dirpath, name), OLD).replace(os.sep, '/')
            if os.path.exists(os.path.join(NEW, rel)):
                files.append(rel)

    stats = collections.Counter()
    touched_files = 0
    samples = 0
    for rel in files:
        old_text = open(os.path.join(OLD, rel), encoding='utf-8',
                        errors='surrogateescape').read()
        cur_path = os.path.join(NEW, rel)
        text = open(cur_path, encoding='utf-8', errors='surrogateescape').read()
        if old_text == text:
            continue

        # rm.scan reports the index *of* the closing paren, so spans are inclusive there
        old_spans = [(s, e + 1) for s, e, _row, _p in rm.scan(old_text, old_table)]
        live = [(s, e + 1) for s, e, _row, _p in rm.scan(text, rebuilt)]

        sites = []          # (start, end, expr, phantom) in file order
        for start, end, row, reals in rm.scan(old_text, old_table):
            if row is None:
                stats['unparseable'] += 1
                continue
            key = key_of.get(id(row))
            if key is None:
                stats['unknown-row'] += 1
                continue
            if re.search(r'\(long\)\s*%dL?' % key, text):
                # still a phantom here, so nothing was applied: leave every matching expression be
                stats['still-phantom'] += 1
                continue
            new_row = rebuilt.get(key)
            if new_row is None:
                stats['key-dropped'] += 1
                continue
            target = fwd.get(new_row['declaring'])
            if (not rm.agrees(new_row)
                    or any(ord(c) >= 128 for c in new_row['member'])
                    or target is None
                    or new_row['member'] not in decl.get(target, ())):
                stats['not-applicable'] += 1
                continue
            expr = expression(row, reals, fwd)
            if not expr:
                stats['no-expression'] += 1
                continue
            sites.append((start, end, expr, old_text[start:end + 1]))

        if not sites:
            continue

        by_expr = collections.OrderedDict()
        for site in sites:
            by_expr.setdefault(site[2], []).append(site)

        occ = {expr: occurrences(text, expr, live) for expr in by_expr}

        # every applied call is a candidate placeholder when building the current skeletons
        cur_spans = sorted(live + [(p, p + len(e)) for e, ps in occ.items() for p in ps])
        swaps = []
        pending = []
        orphan = []          # (site, expr) whose predicted text appears nowhere: the apply that ran
                            # wrote something else, so only the surroundings can find them
        for expr, group in by_expr.items():
            found = occ[expr]
            if len(found) == len(group):
                if len(group) > 1:
                    stats['paired-by-position'] += len(group)
                for pos, site in zip(found, group):
                    swaps.append((pos, pos + len(expr), site[3]))
            elif not found:
                orphan.extend((site, expr) for site in group)
            else:
                pending.extend((expr, grp) for grp in [group])

        # ---- neighbour anchoring: same call text, different surroundings ----
        cur_by_skel = collections.defaultdict(list)
        for expr, ps in occ.items():
            for p in ps:
                ls, le = line_bounds(text, p)
                cur_by_skel[skeleton(text, ls, le, cur_spans)].append((p, expr))

        for expr, group in pending:
            old_by_skel = collections.OrderedDict()
            for site in group:
                ls, le = line_bounds(old_text, site[0])
                old_by_skel.setdefault(skeleton(old_text, ls, le, old_spans), []).append(site)
            for skel, gsite in old_by_skel.items():
                cands = [(p, e) for p, e in cur_by_skel.get(skel, []) if e == expr]
                if len(cands) == len(gsite):
                    stats['paired-by-neighbour'] += len(gsite)
                    for (pos, e), site in zip(cands, gsite):
                        swaps.append((pos, pos + len(e), site[3]))
                else:
                    stats['ambiguous'] += len(gsite)

        # ---- sites whose call text is unknown are NOT attributed ----
        # Two attempts at finding them by their surroundings were tried and reverted, because both
        # pick the wrong slot and produce a confidently wrong member:
        #
        #   * line skeleton -- a line that is only a call reduces to `\x00;`, so unrelated sites and
        #     untouched code share it;
        #   * literal chaining of the code around the site -- the gap between two anchors can hold
        #     several calls, so the text taken as "the call" may be a neighbouring one.  Rewriting
        #     with it turned `swapSlots(x, true)` into `x.setCancelled(true)` and a field read
        #     `module.snapPoint` into a static call taking the module.
        #
        # They are counted and left as they are: leaving a call alone is recoverable, naming the
        # wrong member is not.
        if orphan:
            stats['unlocatable'] += len(orphan)

        if not swaps:
            continue
        swaps.sort()
        swaps = [s for i, s in enumerate(swaps) if i == 0 or s[0] >= swaps[i - 1][1]]

        def assemble(keep):
            out, placed, cursor, offset = [], [], 0, 0
            for idx, (a, b, phantom) in enumerate(swaps):
                if idx not in keep or a < cursor:
                    continue
                out.append(text[cursor:a])
                offset += a - cursor
                placed.append((idx, offset, len(phantom)))
                out.append(phantom)
                offset += len(phantom)
                cursor = b
            out.append(text[cursor:])
            return ''.join(out), placed

        # A restored phantom nested inside another phantom is never seen by the rewriter: `scan`
        # consumes the outer call first and skips anything starting inside it.  Drop those, then
        # re-check until every kept phantom is somewhere the scanner reports it.
        keep = set(range(len(swaps)))
        while True:
            result, placed = assemble(keep)
            seen = {(s, e) for s, e, _r, _p in rm.scan(result, rebuilt)}
            shadowed = {idx for idx, pos, ln in placed if (pos, pos + ln - 1) not in seen}
            if not shadowed:
                break
            stats['shadowed'] += len(shadowed)
            keep -= shadowed
        ok = len(keep)
        stats['restored'] += ok
        touched_files += 1
        if samples < 3:
            print('  %s: %d sites' % (rel, ok))
            samples += 1
        if do_apply:
            with open(cur_path, 'w', encoding='utf-8',
                      errors='surrogateescape') as f:
                f.write(result)

    print('sites restored:', stats['restored'], 'in', touched_files, 'files')
    print('  paired by position:', stats['paired-by-position'],
          ' paired by neighbour:', stats['paired-by-neighbour'],
          ' anchored by line:', stats['anchored-by-line'])
    print('left alone: ambiguous=%d still-phantom=%d unlocatable=%d unparseable=%d '
          'key-dropped=%d not-re-applicable=%d unknown-row=%d shadowed=%d'
          % (stats['ambiguous'], stats['still-phantom'], stats['unlocatable'],
             stats['unparseable'], stats['key-dropped'], stats['not-applicable'],
             stats['unknown-row'], stats['shadowed']))
    print('(dry run)' if not do_apply else '(written; previous state in tmp/src-before-revert.zip)')


def snapshot():
    """Save the tree before a write, so the revert can itself be undone."""
    with zipfile.ZipFile('tmp/src-before-revert.zip', 'w', zipfile.ZIP_DEFLATED,
                         compresslevel=6) as z:
        for dirpath, _, names in os.walk(NEW):
            for name in names:
                p = os.path.join(dirpath, name)
                z.write(p, p.replace(os.sep, '/'))


def load_index():
    rows = []
    if not os.path.exists(INDEX):
        return rows
    for line in open(INDEX, encoding='utf-8'):
        if line.startswith('#') or not line.strip():
            continue
        p = line.rstrip('\n').split('\t')
        if len(p) != 7:
            continue
        try:
            rows.append(dict(file=p[0], offset=int(p[1]), key=int(p[2]), kind=p[3],
                             declaring=p[4], member=p[5], written=p[6]))
        except ValueError:
            continue
    return rows


def save_index(rows):
    os.makedirs(os.path.dirname(INDEX) or '.', exist_ok=True)
    with open(INDEX, 'w', encoding='utf-8') as f:
        f.write('# file\toffset\tkey\tkind\tdeclaring\tmember\twritten\n')
        for r in sorted(rows, key=lambda r: (r['file'], r['offset'])):
            f.write('\t'.join([r['file'], str(r['offset']), str(r['key']), r['kind'],
                               r['declaring'], r['member'], r['written']]) + '\n')


def index_pass(do_apply):
    """Restore phantoms by key: the index says which call was written and exactly where."""
    rows = load_index()
    print('site index:', len(rows), 'rows in', len({r['file'] for r in rows}), 'files')
    if not rows:
        print('nothing to attribute by key -- the index fills up when resolve_members.py'
              ' --apply rewrites a site; use --text for sites that predate it')
        return

    rebuilt = rm.load_members()
    fwd = rm.load_class_map()
    decl = rm.build_decl_index(
        [os.path.join(dirpath, name) for dirpath, _, names in os.walk(NEW)
         for name in names if name.endswith('.java')])

    stats = collections.Counter()
    by_file = collections.OrderedDict()
    for r in rows:
        by_file.setdefault(r['file'], []).append(r)

    touched = 0
    kept = []
    for rel, group in by_file.items():
        cur_path = os.path.join(rel)
        if not os.path.exists(cur_path):
            stats['missing-file'] += len(group)
            continue
        text = open(cur_path, encoding='utf-8', errors='surrogateescape').read()
        old_path = os.path.join(OLD, rel[len('src/main/java/'):])
        old_text = ''
        if os.path.exists(old_path):
            old_text = open(old_path, encoding='utf-8', errors='surrogateescape').read()

        # phantom spans in the snapshot, filed under the key they carry
        phantoms = collections.defaultdict(list)
        if old_text:
            for s, e, row, reals in rm.scan(old_text, rebuilt):
                if row is not None:
                    phantoms[row['key']].append((s, e + 1, reals))

        swaps = []
        for r in group:
            off, written = r['offset'], r['written']
            if text[off:off + len(written)] != written:
                # the call this row describes is no longer at that offset
                stats['stale-offset'] += 1
                continue
            row = rebuilt.get(r['key'])
            if row is None:
                stats['key-dropped'] += 1
                continue
            target = fwd.get(row['declaring'])
            if (not rm.agrees(row) or any(ord(c) >= 128 for c in row['member'])
                    or target is None or row['member'] not in decl.get(target, ())):
                stats['not-re-applicable'] += 1
                continue
            cands = phantoms.get(r['key'], [])
            picked = cands[0] if len(cands) == 1 else None
            if picked is None and cands:
                exact = [c for c in cands if expression(row, c[2], fwd) == written]
                if len(exact) == 1:
                    picked = exact[0]
                    stats['picked-by-expression'] += 1
            if picked is None:
                stats['ambiguous-phantom' if cands else 'no-phantom-source'] += 1
                continue
            s, e, _reals = picked
            swaps.append((off, off + len(written), old_text[s:e], r))

        if not swaps:
            for r in group:
                if text[r['offset']:r['offset'] + len(r['written'])] == r['written']:
                    kept.append(r)
                else:
                    stats['index-pruned'] += 1
            continue

        swaps.sort(key=lambda s: s[0])
        swaps = [s for i, s in enumerate(swaps) if i == 0 or s[0] >= swaps[i - 1][1]]

        def assemble(keep_idx):
            out, placed, cursor, offset = [], [], 0, 0
            for idx, (a, b, phantom, _r) in enumerate(swaps):
                if idx not in keep_idx or a < cursor:
                    continue
                out.append(text[cursor:a])
                offset += a - cursor
                placed.append((idx, offset, len(phantom)))
                out.append(phantom)
                offset += len(phantom)
                cursor = b
            out.append(text[cursor:])
            return ''.join(out), placed

        # a phantom restored inside another phantom is never seen by the rewriter
        keep_idx = set(range(len(swaps)))
        while True:
            result, placed = assemble(keep_idx)
            seen = {(s, e) for s, e, _r, _p in rm.scan(result, rebuilt)}
            shadowed = {idx for idx, pos, ln in placed if (pos, pos + ln - 1) not in seen}
            if not shadowed:
                break
            stats['shadowed'] += len(shadowed)
            keep_idx -= shadowed

        restored = [swaps[i] for i in sorted(keep_idx)]
        stats['restored'] += len(restored)
        touched += 1 if restored else 0

        # the index follows the file: reverted rows go, the rest move by the length deltas
        def shift(o):
            d = 0
            for a, b, phantom, _r in restored:
                if b <= o:
                    d += len(phantom) - (b - a)
            return o + d

        reverted = {id(r) for _a, _b, _p, r in restored}
        for r in group:
            if id(r) in reverted:
                continue
            off = shift(r['offset'])
            if result[off:off + len(r['written'])] == r['written']:
                r['offset'] = off
                kept.append(r)
            else:
                stats['index-pruned'] += 1

        if do_apply and restored:
            # default newline translation, like resolve_members.py: the tree is CRLF and a bare
            # `newline=''` here rewrote every line of every touched file to LF
            with open(cur_path, 'w', encoding='utf-8',
                      errors='surrogateescape') as f:
                f.write(result)

    print('sites restored:', stats['restored'], 'in', touched, 'files')
    print('  phantom chosen by predicted text:', stats['picked-by-expression'])
    print('left alone: stale-offset=%d no-phantom-source=%d ambiguous-phantom=%d '
          'key-dropped=%d not-re-applicable=%d shadowed=%d missing-file=%d'
          % (stats['stale-offset'], stats['no-phantom-source'], stats['ambiguous-phantom'],
             stats['key-dropped'], stats['not-re-applicable'], stats['shadowed'],
             stats['missing-file']))
    if do_apply:
        save_index(kept)
        print('index rows kept:', len(kept), 'pruned:', stats['index-pruned'])
        print('(written; previous state in tmp/src-before-revert.zip)')
    else:
        print('(dry run)')


def main():
    do_apply = '--apply' in sys.argv
    if do_apply:
        snapshot()
    if '--text' in sys.argv:
        legacy_pass(do_apply)
    else:
        index_pass(do_apply)


if __name__ == '__main__':
    main()
