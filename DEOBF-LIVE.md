# Live decryption of RusherHack's ZKM strings

What was learned by attaching to a running client, what it recovered, and which routes are closed.
Written so none of it has to be re-derived.

## The one thing that matters

Offline the string pass fails for licence-gated classes because the class never fills its pool
outside Minecraft, and because the per-method XOR constant cannot always be recovered statically.
Inside a **running** client both problems disappear. The key is

```
l    = seed ^ C            # seed: the static long field the method's prologue reads
                          # C:    the ldc2_w constant in that same prologue
key  = K ^ l               # K: the site's ldc2_w constant
value = helper(n, key)    # the class's own static (int,long)String
```

Calling the class's own helper with that key returns the plaintext. Using any other key shape
(`K`, `seed ^ K`, `0`) returns ciphertext or partial noise — the pool is *not* key-independent,
which is why sweeps over `n` alone find nothing.

## Reproducing

```bash
JAVA="C:/Program Files/Eclipse Adoptium/jdk-21.0.12.8-hotspot/bin/java.exe"
EXP="--add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED \
     --add-exports java.base/jdk.internal.org.objectweb.asm.tree=ALL-UNNAMED"

# 1. every site with its C, straight from bytecode (no class loading, works for gated classes)
$JAVA $EXP -cp tools/decrypt/classes ZkmCSites ../rusherhack-crackedbysub5larp.jar tmp/c-sites.tsv

# 2. find the live game and attach
PID=$(powershell -NoProfile -Command "Get-CimInstance Win32_Process | Where-Object { \$_.Name -match '^(java|javaw).exe\$' -and \$_.CommandLine -match 'KnotClient' } | Select-Object -First 1 -ExpandProperty ProcessId")
$JAVA -cp tmp/agent/classes AgentAttach $PID <agent.jar> "list=<abs path to c-sites.tsv>;out=<abs path>"

# 3. keep only the unmistakable strings
python tools/live_verify.py
```

Agent classes must get a **new class name per build**: `loadAgent` defines the agent class in the
system loader, so a rebuilt agent under the same name is silently ignored (hence `StrDump3`…`StrDump10`).
A previously loaded agent jar also stays file-locked, so build each version under a new filename.

## What the live pass recovered

5,600 sites across the original jar; 5,246 reached a loaded class; 1,940 returned printable output;
707 passed a loose plausibility score. A strict gate (`tools/live_verify.py`) keeps the ones that
are unmistakable — **13 rows, 11 distinct strings** in `tmp/live_verified.tsv`:

```
HudElement                 feature.hud_element.
Module                     feature.module.
Window                     feature.window.
StringCommandDispatcher    help for a list of commands)
Л                          enchantment.level.
ǵ                          background reload
Ƥ                          extrachat imagepreview.confirm true
Ƈ / Ћ                      feature_module_toggle_
MixinHelper                rusherhack_render3d_ / rusherhack_render2d_
Ҙ                          m ago
```

Separately, a full field dump of the running client (`StrDump3`, `mode=dump`) produced 30,828
values from 2,298 classes, of which 12,589 are ZKM envelopes shaped `token \u0008 TEXT \u0008 token`.
Flattened to `tmp/live_plaintexts.tsv`: 31,856 rows, 936 classes. Those tables *are* plaintext at
runtime, but they hold class descriptors and UI component names, not settings strings.

## Why the 571 `<enc:…>` markers cannot be resolved

The markers are a **renamer artefact**, not client data:

| jar | classes with `<enc:…>` | occurrences |
|---|---|---|
| `dist/RusherHack-2.0.8-deobf-v13.jar` | 135 | 707 |
| `../rusherhack-crackedbysub5larp.jar` (what the game runs) | 0 | 0 |

The running client has never seen these ids, so no runtime route can answer for them. Everything
below was measured, not assumed:

| route | measurement | result |
|---|---|---|
| id = hash of ciphertext | 8 hash families × 6,813 rows | 0 |
| id = hash of live plaintext | 8 families × 32,999 values | 0 |
| id = hash of raw constant | 5 families × 56,792 constants | 0 |
| id = structural derivation | first/last code units, XOR, mix31, modified-UTF-8 head/tail | 0 |
| id resolved by the client | 13 static string accessors × 570 ids; then 25 sampled ids × every accessor | 0 readable |
| markers are decryptor sites | 0 methods contain both; 230 marker-only, 136 site-only | no |
| markers are ciphertext constants | counts diverge (1 marker vs 48 constants etc.) | no |
| pairing by class-file order | 0 of 122 files have matching counts | no |
| cross-jar structural bridge | 1,433 classes matched by descriptor signature | 0 markers mapped |
| marker ↔ site counts per class | 135 classes / 707 markers vs 434 / 5,600 sites; 16 shared, 0 agreeing | no |

The id scheme lived in the renamer; it is not in either jar, the tree, or any script here.

## Files

- `tools/decrypt/ZkmCSites.java` — sites + `C`, static, no class loading
- `tools/decrypt/EncSites.java` — ordered sites and marker literals per method
- `tools/decrypt/EncConst.java` — non-printable string constants per class
- `tools/decrypt/SigDump.java` — renaming-invariant class signature
- `tools/StrDump3…10.java` — field dump, force-load, accessor sweeps, exact-key replay
- `tools/AgentAttach.java` — attach helper
- `tools/{live_verify,live_plaintexts,bridge,bridge2,marker_accessors,marker_site_join,marker_pair,marker_order,enc_count,enc_id_test,marker_hash_test,marker_nk_test}.py`
- `tmp/{c-sites,c-sites-dist,enc-sites,enc-consts,sig-dist,sig-orig,live_exact,live_exact2,live_exact_dist,live_decoded,live_verified,live_plaintexts}.tsv`

The source tree was never modified: 571 markers, zero rewrites.
