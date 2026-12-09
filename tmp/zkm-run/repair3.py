#!/usr/bin/env python3
"""Log-driven repair: fix exactly the lines javac rejected, nothing else.

  'Keine Anweisung'            -> prefix the bare expression with `Object _unused = `
  "'(' oder '[' erwartet"      -> `(new X)` -> `(new X())`

usage: repair3.py <parse.log> <srcRoot> [--dry-run]
"""
import re, sys, collections

log, root = sys.argv[1], sys.argv[2]
DRY = '--dry-run' in sys.argv

txt = open(log, 'rb').read().decode('utf-8', 'replace')
errs = collections.defaultdict(list)
for m in re.finditer(r'(?m)^(zkm-out[\\/][^:]+\.java):(\d+): (?:Fehler|error): (.*)$', txt):
    errs[m.group(1)].append((int(m.group(2)), m.group(3).strip()))

fixed = collections.Counter()
for path, items in errs.items():
    real = path.replace('\\\\', '/').replace('\\', '/')
    if not real.startswith(root.rstrip('/')):
        real = root.rstrip('/') + '/' + real.split(f"{root.rstrip('/')}/", 1)[-1]
    try:
        with open(real, encoding='utf-8', errors='surrogateescape') as f:
            lines = f.read().split('\n')
    except OSError as e:
        print("skip", real, e)
        continue
    changed = False
    for lineno, msg in sorted(items, reverse=True):
        i = lineno - 1
        if not (0 <= i < len(lines)):
            continue
        line = lines[i]
        if msg == 'Keine Anweisung':
            if line.strip().startswith('Object _unused'):
                continue
            ind = re.match(r'[ \t]*', line).group(0)
            lines[i] = f"{ind}Object _unused = {line.strip()}"
            fixed['bare_expr'] += 1
            changed = True
        elif "'(' oder '[' erwartet" in msg or 'erwartet' in msg:
            new = re.sub(r'\(new\s+([\w$.]+)\)', r'(new \1())', line)
            if new != line:
                lines[i] = new
                fixed['paren_new'] += 1
                changed = True
    if changed and not DRY:
        with open(real, 'w', encoding='utf-8', errors='surrogateescape') as f:
            f.write('\n'.join(lines))

print(dict(fixed))
