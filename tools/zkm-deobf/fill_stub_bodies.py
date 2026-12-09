"""Fill the stub method bodies from a donor decompile, and touch nothing else in the file.

Each stub is one method whose body is Vineflower's crash comment. The donor is a decompile of the
same class (Vineflower or CFR over the frame-fixed jar, then over the old jar), matched by the
method's original ZKM name. Only the text between the method's braces is replaced; the signature,
its annotations and every other member stay as the tree has them.

A body is taken only if the file parses with it. Otherwise the file is left alone.

Usage: fill_stub_bodies.py [--apply]
"""
import os, re, subprocess, sys, collections

SRC = 'zkm-out/src'
MAP = 'zkm-out/class-renames-final.tsv'
DEMOT = 'zkm-out/name-demotions.tsv'
IDMAP = 'zkm-out/identifier-renames.tsv'
KINDS = 'zkm-out/placeholder-kinds.tsv'
JAVAC = 'C:/Program Files/Eclipse Adoptium/jdk-21.0.13.10002-hotspot/bin/javac'
CP = 'libs/client-intermediary.jar;libs/rusher-aliases.jar'
MARK = "// $VF: Couldn't be decompiled"
DONORS = ['tmp/vf20b', 'tmp/cfr20b', 'tmp/vf20', 'tmp/cfr-all']


def read(p):
    return open(p, encoding='utf-8', errors='surrogateescape').read()


def word(name):
    return r'(?<![\w$])' + re.escape(name) + r'(?![\w$])'


def code_mask(text):
    """True for each character that is code (not comment, string or char literal)."""
    mask = bytearray(len(text))
    i, n, state = 0, len(text), 0
    while i < n:
        c = text[i]
        if state == 0:
            if c == '"' or c == "'":
                state = 1 if c == '"' else 2
            elif c == '/' and i + 1 < n and text[i + 1] == '/':
                state = 3
            elif c == '/' and i + 1 < n and text[i + 1] == '*':
                state = 4
            else:
                mask[i] = 1
            i += 1
            continue
        if state in (1, 2):
            if c == '\\':
                i += 2
                continue
            if (state == 1 and c == '"') or (state == 2 and c == "'"):
                state = 0
            i += 1
            continue
        if state == 3:
            if c == '\n':
                state = 0
            i += 1
            continue
        if state == 4:
            if c == '*' and i + 1 < n and text[i + 1] == '/':
                state = 0
                i += 2
                continue
            i += 1
            continue
    return mask


def matching_close(text, open_at):
    mask = code_mask(text)
    depth = 0
    for i in range(open_at, len(text)):
        if not mask[i]:
            continue
        if text[i] == '{':
            depth += 1
        elif text[i] == '}':
            depth -= 1
            if depth == 0:
                return i
    return -1


def method_open(text, marker_at):
    """Position of the '{' that opens the method body holding the marker."""
    head = text[:marker_at]
    last = head.rfind('{')
    return last


def parse_errors(path):
    r = subprocess.run([JAVAC, '-J-Dfile.encoding=UTF-8', '-proc:none', '-nowarn',
                        '-XDshould-stop.ifError=PARSE', '-XDshould-stop.ifNoError=PARSE',
                        '-d', 'tmp/parsebodies', '-cp', CP, path],
                       capture_output=True, text=True, encoding='utf-8', errors='replace')
    return r.stdout.count('Fehler') + r.stderr.count('Fehler')


def main():
    apply = '--apply' in sys.argv
    os.makedirs('tmp/parsebodies', exist_ok=True)

    oldname = {}
    for ln in open(MAP, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 3:
            oldname[(p[0].rsplit('.', 1)[0], p[1])] = p[0].rsplit('.', 1)[-1]
    for ln in open(DEMOT, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 2:
            oldname[(p[0].rsplit('.', 1)[0], p[1])] = p[0].rsplit('.', 1)[-1]

    cls_map = collections.defaultdict(set)
    for (pkg, new), old in oldname.items():
        cls_map[old].add(new)
        cls_map[old[:1].upper() + old[1:]].add(new)
    kinds = {}
    for ln in open(KINDS, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 3:
            kinds[p[0]] = p[2]
    renames = []
    for ln in open(IDMAP, encoding='utf-8').read().splitlines()[1:]:
        p = ln.split('\t')
        if len(p) >= 3 and p[2] == 'placeholder':
            renames.append((p[0], kinds.get(p[1], p[1])))

    def to_tree(text):
        for o, news in cls_map.items():
            if len(news) == 1:
                text = re.sub(word(o), next(iter(news)), text)
        for uni, new in renames:
            text = re.sub(word(uni), new, text)
        return text

    stubs = []
    for dp, _, fns in os.walk(SRC):
        for f in fns:
            if f.endswith('.java'):
                p = os.path.join(dp, f)
                if MARK in read(p):
                    stubs.append(p)
    print(f'files with stubs: {len(stubs)}')

    filled = skipped = 0
    report = []
    for p in sorted(stubs):
        rel = os.path.relpath(p, SRC).replace(os.sep, '/')
        pkg, _, new = rel[:-5].rpartition('/')
        old = oldname.get((pkg.replace('/', '.'), new), new)
        text = read(p)
        if MARK not in text:
            continue
        name_uni = None
        # the tree holds the original name: turn every placeholder back into its ZKM name
        reverse = {tree_name: uni for uni, tree_name in renames}

        donors = []
        for d in DONORS:
            for cand in (old, old[:1].upper() + old[1:]):
                q = os.path.join(d, pkg, cand + '.java')
                if os.path.exists(q):
                    donors.append(q)
        if not donors:
            report.append((rel, 'no donor'))
            skipped += 1
            continue

        changed = False
        for _ in range(40):                      # one pass per stub in this file
            idx = text.find(MARK)
            if idx == -1:
                break
            open_at = method_open(text, idx)
            if open_at == -1:
                break
            close_at = matching_close(text, open_at)
            if close_at == -1 or close_at < idx:
                break
            # the method name is the identifier just before its '(' on the header line
            line_start = text.rfind('\n', 0, open_at) + 1
            header = text[line_start:open_at]
            m = re.search(r'([\w$]+)\s*\(', header)
            if not m:
                header_before = text[text.rfind('\n', 0, line_start - 1) + 1:line_start]
                m = re.search(r'([\w$]+)\s*\(', header_before)
            if not m:
                report.append((rel, 'could not read the method name'))
                break
            tree_name = m.group(1)
            body = None
            for dpath in donors:
                donor = read(dpath)
                uni = reverse.get(tree_name)
                names = [uni] if uni else []
                names.append(tree_name)
                found = None
                for nm in names:
                    if nm is None:
                        continue
                    mm = re.search(r'(?<![\w$])' + re.escape(nm) + r'\s*\(', donor)
                    if not mm:
                        continue
                    dopen = donor.rfind('{', 0, mm.start())
                    # the '{' must be the method's own: after the parameter list
                    dopen = donor.find('{', mm.end())
                    if dopen == -1:
                        continue
                    dclose = matching_close(donor, dopen)
                    if dclose == -1:
                        continue
                    cand = donor[dopen + 1:dclose]
                    # a donor that also failed is no better than the stub it would replace
                    if not cand.strip() or 'VF:' in cand or 'failed to decompile' in cand \
                            or 'Decompilation failed' in cand or 'Please report this' in cand:
                        continue
                    found = cand
                    break
                if found:
                    body = to_tree(found)
                    break
            if body is None:
                report.append((rel, f'no clean donor body for {tree_name}'))
                # stop here for this file: leave the remaining stubs as they are
                break
            text = text[:open_at + 1] + body + text[close_at:]
            changed = True
            filled += 1

        if changed:
            out = os.path.join('tmp/bodies', rel)
            os.makedirs(os.path.dirname(out), exist_ok=True)
            open(out, 'w', encoding='utf-8', errors='surrogateescape', newline='').write(text)
            errs = parse_errors(out)
            if errs:
                report.append((rel, f'kept as it was: {errs} parse errors with the donor bodies'))
                continue
            if apply:
                with open(p, 'w', encoding='utf-8', errors='surrogateescape', newline='') as f:
                    f.write(text)
            print(f'{rel}: bodies replaced, parses clean')

    print(f'bodies taken: {filled}, files skipped: {skipped}')
    for rel, why in report:
        print('  ', rel, '|', why)


main()
