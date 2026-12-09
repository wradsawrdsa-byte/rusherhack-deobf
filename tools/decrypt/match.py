"""Measure (and optionally apply) resolved ZKM plaintexts to the source tree.

Every phantom site in the decompiled tree has the shape

    Configuration.a("e", (int)4200, (long)(0x61311E89B79022F8L ^ l))

where the string is the synthetic helper name and the pair (n, K) identifies the decryptor call
inside the original class. ZkmResolve emits one row per such call; this script maps rows onto the
tree by (class, n, K) and, with --apply, replaces the whole call with the resolved literal.

Only plaintexts that survive look_sane() are applied: the offline seed of a licence-gated class can
be wrong, and a wrong seed decrypts to control-character noise. Anything unresolved is left as the
original call so the tree never gets a fabricated literal.
"""
import os, re, sys, collections

ROOT = 'src/main/java'
TSV = sys.argv[1] if len(sys.argv) > 1 else 'tmp/zkm-orig.tsv'
APPLY = '--apply' in sys.argv
MIN_RATIO = 0.9          # share of printable characters a resolved string must have
CODE_ALPHABET = set("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 _.:%/-+()<>[]{}"
                   "#@$!?,'\"*&^~|;=`\\")

# jar class -> (n, K) -> (kind, value)
values = {}
for line in open(TSV, encoding='utf-8'):
    parts = line.rstrip('\n').split('\t')
    if len(parts) < 8:
        continue
    cls, method, desc, ordinal, n, k, kind, value = parts
    values.setdefault(cls, {})[(int(n), int(k))] = (kind, value)

# class-map.tsv is source path <TAB> jar class <TAB> overlap <TAB> total, written by map_classes.py
class_map = {}
try:
    for line in open('tools/decrypt/class-map.tsv', encoding='utf-8'):
        parts = line.rstrip('\n').split('\t')
        if len(parts) >= 2:
            class_map[parts[0]] = parts[1]
except FileNotFoundError:
    pass

SITE = re.compile(
    r'([\w$.]+)\s*\(\s*"(?:[^"\\]|\\.)*"\s*,\s*\(int\)(-?\d+)\s*,\s*\(long\)\(0x([0-9A-Fa-f]+)L \^ l\)\s*\)')


def signed64(x):
    x &= (1 << 64) - 1
    return x - (1 << 64) if x >= (1 << 63) else x


def look_sane(kind, value):
    """Reject the noise a wrong seed produces, without dropping real one-word literals.

    A correct decryption yields something the client actually uses: a sentence fragment, an ALL_CAPS
    key, a format string or a short path. A wrong seed yields uniformly mixed case with symbols and
    no word runs, so the score below separates the two without depending on the class.
    """
    if kind == 'I':
        return True
    if value == '':
        return True
    if any(ord(c) < 32 and c not in '\t' for c in value):
        return False
    printable = sum(1 for c in value if 32 <= ord(c) < 127 or ord(c) >= 160)
    if printable / len(value) < MIN_RATIO:
        return False
    score = 0
    if ' ' in value:
        score += 3
    if re.search(r'[a-z]{3}', value):
        score += 2
    if re.search(r'[A-Z]{3}', value):
        score += 2
    if all(c in CODE_ALPHABET or ord(c) >= 160 for c in value):
        score += 1
    if len(value) <= 24:
        score += 1
    return score >= 3


def java_literal(kind, value):
    if kind == 'I':
        return value
    out = ['"']
    for ch in value:
        if ch == '\\':
            out.append('\\\\')
        elif ch == '"':
            out.append('\\"')
        elif ch == '\n':
            out.append('\\n')
        elif ch == '\r':
            out.append('\\r')
        elif ch == '\t':
            out.append('\\t')
        elif 32 <= ord(ch) < 127:
            out.append(ch)
        else:
            out.append('\\u%04X' % ord(ch))
    out.append('"')
    return ''.join(out)


stats = collections.Counter()
unmatched_classes = collections.Counter()
per_class = collections.defaultdict(lambda: [0, 0])
changed = []

for d, _, fs in os.walk(ROOT):
    for f in fs:
        if not f.endswith('.java'):
            continue
        path = os.path.join(d, f)
        rel_path = os.path.relpath(path, ROOT).replace(os.sep, '/')
        rel = rel_path[:-5].replace('/', '.')
        jar_simple = class_map.get(rel_path, rel)
        table = values.get(jar_simple) or {}
        src = open(path, encoding='utf-8', errors='surrogateescape').read()
        hits = list(SITE.finditer(src))
        if not hits:
            continue
        stats['sites'] += len(hits)
        if not table:
            stats['no_class_rows'] += len(hits)
            unmatched_classes[jar_simple] += len(hits)
            continue

        def standalone(src, m):
            """True when the call is a discarded expression statement. A bare literal is not a
            statement in Java, so those sites are removed and leave an empty statement."""
            if src[m.end():m.end() + 1] != ';':
                return False
            i = m.start() - 1
            while i >= 0 and src[i] in ' \t\r\n':
                i -= 1
            return i < 0 or src[i] in ';{}:'

        def replace(m, table=table, jar=jar_simple, src=src):
            n, k = int(m.group(2)), signed64(int(m.group(3), 16))
            row = table.get((n, k))
            if row is None:
                stats['K_mismatch'] += 1
                unmatched_classes[jar] += 1
                return m.group(0)
            kind, value = row
            if not look_sane(kind, value):
                stats['insane'] += 1
                per_class[jar][1] += 1
                return m.group(0)
            if standalone(src, m):
                stats['dropped_statement'] += 1
                per_class[jar][0] += 1
                return ''
            stats['applied'] += 1
            per_class[jar][0] += 1
            return java_literal(kind, value)

        patched = SITE.sub(replace, src)
        if patched != src:
            changed.append(path)
            if APPLY:
                open(path, 'w', encoding='utf-8', errors='surrogateescape').write(patched)

print(dict(stats))
print('classes with rows:', len(values))
print('mapped classes:', len(class_map))
print('classes touched:', len(changed))
print('sane/insane per jar class (top):',
      sorted(((v[0], v[1], k) for k, v in per_class.items()), reverse=True)[:8])
print('top unapplied classes:', unmatched_classes.most_common(8))
if APPLY:
    print('files rewritten:', len(changed))
