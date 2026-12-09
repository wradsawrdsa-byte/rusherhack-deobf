# RusherHack 2.0.8 deobfuscation — status

Where the effort stands: what was decoded, what the `<enc:…>` markers actually are, and what is left.
Method detail lives in `DEOBF-LIVE.md`; the class-reading guide is `DEOBF-LABELS.md`; the decompile
pipeline's own record is `README.md`.

## What this tree is

`src/main/java` holds 1,913 decompiled files from `dist/RusherHack-2.0.8-deobf-v13.jar`. Strings the
renamer could not resolve appear as `<enc:HEX>` markers: **495 occurrences in 99 files** in the current tree. Reviewed CFR cleanup edits are recorded in the round notes below; the untouched decompiled jar remains available under `dist/`.

## What was decoded

Attaching to a running client makes its ZKM string decryptors work, because the pools only fill
inside Minecraft. The key is

```
l    = seed ^ C          # seed: the static long the method's prologue reads
                        # C:    the ldc2_w constant in that same prologue
key  = K ^ l            # K: the site's own ldc2_w constant
value = helper(n, key)  # the class's own static (int,long)String
```

Any other key shape returns ciphertext, which is why earlier sweeps found nothing.

Results, stable across three independent attachments:

| | count |
|---|---:|
| decryptor sites in the original jar | 5,600 |
| sites reaching a loaded class | 5,246 |
| sites returning printable text | 1,940 |
| passing a loose plausibility score | 707 |
| **verified client strings** (strict gate) | **13** |
| distinct decoded (class, n) sites | 666 |

Verified strings include `feature.hud_element.`, `feature.module.`, `feature.window.`,
`enchantment.level.`, `help for a list of commands)`, `feature_module_toggle_`,
`rusherhack_render2d_`/`_render3d_`, `extrachat imagepreview.confirm true`, `background reload`,
`m ago`. Full table: `tmp/live_verified.tsv`.

A separate field dump of the same session produced 30,828 values from 2,298 classes; 12,589 of them
are ZKM envelopes (`token \u0008 TEXT \u0008 token`), flattened into `tmp/live_plaintexts.tsv`
(31,856 rows, 936 classes).

## Class identity and names

Three renaming-invariant fingerprints were built and merged:

| fingerprint | matches |
|---|---:|
| literal sets (string/number constants) | 1,275 |
| method bodies (opcode sequences) | 1,091 (904 exact, 187 fuzzy) |
| direct runtime→tree literals | 4 (all corroborating) |

Chaining runtime class → dist class → semantic name → tree file gives, over the 358 obfuscated
classes that have runtime strings:

| verdict | count |
|---|---:|
| resolved to a tree file | 112 |
| source-confirmed (tokens appear verbatim in that file) | 67 |
| partial | 33 |
| unconfirmed | 12 |
| unresolved | 246 |

The 67 confirmed resolutions yield **61 module names**, among them `AutoCrystal`, `AutoDisconnect`,
`AutoMine`, `AutoTotem`, `AutoEat`, `Nuker`, `Colors`, `Aura`, `Chams`, `Scaffold`, `Speed`,
`Tracers`, `Waypoints`, `ESP`, `Nametags`, `NoFall`. Full list in `DEOBF-LABELS.md`.

## What the markers are

They are a **renamer artefact, not client data**:

| jar | classes with `<enc:…>` | occurrences |
|---|---|---|
| `dist/RusherHack-2.0.8-deobf-v13.jar` | 135 | 707 |
| `../rusherhack-crackedbysub5larp.jar` (what the game runs) | 0 | 0 |

The running client has never seen these ids, so no runtime route can resolve them. Ten routes were
measured to zero: eight hash families over 6,813 ciphertexts, eight over 32,999 live plaintexts, five
over 56,792 raw constants, structural derivations (first/last code units, XOR, mix31, modified-UTF-8
head/tail), the client's own static string accessors (13 accessors × 570 ids, then 25 ids × every
accessor), marker/site co-location (0 methods contain both), class-file ordering (0 of 122 files with
matching counts), and cross-jar structural bridging (1,433 classes matched, 0 markers mapped).

The id scheme lived in the renamer; it is not in either jar, the tree, or any script here.

## What remains

* **571 markers** stay as markers. Resolving them needs the renamer's own table, or a re-decompile
  from the original jar by a tool that renders those constants inline.
* **246 obfuscated classes** stay unnamed: no counterpart under any fingerprint, or no runtime strings
  because they never loaded.
* **String coverage** moves only one way: run the field dump and the exact pass while the client is up
  and has been played, so lazily filled pools populate.

## Artifacts

Documents: `DEOBF-LIVE.md`, `DEOBF-LABELS.md`, `README.md`, `tools/decrypt/README.md`.

Scanners (`tools/decrypt/`): `ZkmCSites` (sites + C, no class loading), `EncSites` (ordered sites and
markers), `EncConst` (non-printable constants), `SigDump` (class signature), `BodySig` (method
bodies), `PoolSig` (literal tokens).

Live agents (`tools/`): `StrDump3`…`StrDump12`, `AgentAttach`.

Analysis (`tools/`): `live_verify`, `live_plaintexts`, `marker_accessors`, `marker_site_join`,
`marker_pair`, `marker_order`, `marker_hash_test`, `marker_nk_test`, `enc_count`, `enc_id_test`,
`body_match`, `pool_match`, `tree_match`, `bridge`, `bridge2`, `label_scan`, `label_join`,
`close_gap`, `name_chain`, `guide_weak`, `guide_gaps`, `guide_crosscheck`.

Tables live in `tmp/` (`c-sites*`, `enc-sites`, `enc-consts`, `sig-*`, `body-*`, `pool-*`,
`live_*`, `class-labels`, `tree-labels`, `gap-resolution`, `name-chain`, `tree-match`).

## Offline marker attempts (round 2) and the live relaunch

New capabilities and results, all re-checked in this round:

* **The client can be launched from the Modrinth install.** `tools/launch_mc.py` builds the command
  from Modrinth's own metadata (profile `pvp`, MC 1.21.11, fabric 0.19.5, 84-entry classpath from
  the version json, zulu21). First attempt failed twice: Windows rejected a 524-entry classpath
  (error 206) and mixing every loader version in `meta/libraries` produced `Unfixable conflicts` in
  TinyRemapper. Both are fixed: classpath comes from the version json and is passed in an @argfile.
* **Live dump works.** `StrDump3` attached to the running client (pid 18584): 50,610 loaded classes,
  2,269 rusherhack classes, 29,160 static string values -> `tmp/live_dump13.txt`.
* **The accessor signature is `(String, long) String`, not `(String) String`.** Each marker site is
  `ldc "<enc:ID>"` immediately followed by `ldc2_w <long>`; the long is the site key. The body is a
  single-byte XOR per character over a length-preserving char array, so any ciphertext is decodable
  offline once known -- but the ciphertext is what the marker replaced, and it is absent from both
  jars that ship here.
* **Marker ids are not hashes.** Nine families (crc32/adler32 over utf8 and utf16, java
  String.hashCode, fnv1a, murmur3) over 69,886 constants: 0 hits.
* **Neither candidate jar is the source build.** `AutoAlign` (class matching by method shape with
  LDCs and accessors factored out) matched all 135 marker classes by class, but **0 marker-bearing
  methods**: the readable builds differ structurally, so site ordinals cannot be trusted. Whole-class
  constant counts agree in 0 of 135 classes.
* **Live join by length is coincidence, not identity.** Joining markers to the live dump by
  class+length produced 10 "unique" hits whose values are unrelated (`java/lang/Void`).
* **XOR scan of the readable jar** (`tools/xor_scan.py`) decodes 167,861 readable strings across
  1,418 classes, which confirms the cipher shape but still gives no marker->plaintext pairing.

Conclusion unchanged and now better evidenced: the 571 markers are replacement artefacts whose
original ciphertexts are not present in this workspace. 13 plaintexts are verified independently
(`tmp/live_verified.tsv`); the rest would need the true original jar, not another rename pass.

## Live decrypt sweep (round 3): negative, and why

The readable jar stores many strings encrypted at rest (`DES`, `DES/CBC/PKCS5Padding`,
`ISO-8859-1` all appear next to the blobs) and decrypts them at runtime, so the sweep tried to
recover them from inside the running client:

* `tools/StrPoolSweep2.java` (live agent): parses each class's own constant pool, collects the
  encrypted constants and long keys, and calls that class's `(String)String` / `(String,long)String`
  accessors on them.
* Result on a live client with 50,365 classes loaded: **41 classes, 886 ciphertexts, 7 candidates,
  all gibberish** (`R[rf&iYTc)ZpVTeed`, `CKCKCKCKCKCKCKCKC`). Those 7 only pass a printable-ratio
  test; none is text.
* Reading: the accessor is keyed per site, not per class, so feeding it a constant from another site
  yields noise. A generic sweep cannot work, which is consistent with every static pairing failing.
* `tools/StrPoolSweep.java` (first attempt) found 0 classes because it required the
  `(String,long)String` shape; the `ldc2_w <long>` beside each marker is ZKM noise that is pushed
  and immediately popped, and the real accessor is `(String)String`.

Also this round: `AutoAlign`, `DescOrdinal`, `MethodOrdinal` and `AlignByKey` each matched all 135
marker classes but reached at most 147 of 707 markers, with 32 plausible pairs at best -- the
marker-bearing methods differ between the builds, so no ordinal or key-based pairing is safe.

## Call hook (round 4): working, and what it needs

`tools/SiteHook.java` is a `-javaagent` premain transformer that wraps every static
`(String)String` / `(String,long)String` accessor in `org.rusherhack.*` with a logger, so every
decryption is recorded with its class, method, argument length and plaintext. Three failed launches
before it worked, each a real bug:

1. `VerifyError: Operand stack underflow` -- two pointless noise calls (`System.identityHashCode`
   with nothing pushed).
2. `NoClassDefFoundError: org/rusherdeobf/SiteHook$Log` -- Knot's loader cannot see the agent's own
   classes, so the wrapper may reference JDK types only. It now uses `StringBuilder` + `System.out`.
3. `VerifyError: Bad type on operand stack` -- `System.out` was pushed after the message; it must be
   pushed first so `println` sees `[PrintStream, String]`.

With those fixed the client boots cleanly in ~35s and the hook records real pairs, e.g.

    RHH|org.rusherhack...BlockReference|$|26|rusherhack.debug.render_3d
    RHH|org.rusherhack.client.impl.render.?|?|5|false

`tools/PairForHook.java` names 660 of 707 markers with their readable-jar method, and
`tools/hook_join.py` joins hook output to markers by (class, method, call order). At the main menu
only **3 calls** exist, so the join covers nothing yet: the strings are decrypted lazily, when a
module, setting or tooltip is actually used. Opening the ClickGUI and entering a world is what
populates the log.

### Hook results with the client played (in a world, modules toggled)

`tmp/hook-launch.log` reached 164 MB: **43 call sites, 1,814,251 accessor calls**, and the plaintexts
are real. Volume is concentrated -- `Version.$` alone fired 1,558,719 times, then `Notification.$`
(41,728), `Animation.$` (18,822), `StringCapture.$` (17,523), `Pair.$` (16,474).

Two joins were tried and only one is sound:

* **By call ordinal: unsound.** Loops repeat calls, so "marker i = call i" pairs a marker with
  whatever happened to be call i. It produced 27 rows and they are visibly wrong -- every marker of
  `C_82420B` came back as a different class name (`org.rusherhack.launcher.Bootstrap`,
  `java.lang.String`, ...) because `Version.$` was the same method firing endlessly.
* **By class pool: sound but narrow.** 41 classes produced output and only **1** of the 122 marker
  classes is among them (`CommandUtils`, 65 distinct values). Distinct plaintexts overall: 4,116.

So the hook proves the plaintexts exist and are recoverable in-process, and it shows why the markers
resist: the accessors that the marker classes use are mostly **instance** methods, which this hook
skips (it wraps only static `(String)String` / `(String,long)String`). Extending it to instance
accessors is the next step, and it needs another client restart plus a play session.

`tmp/hook-pool.tsv` holds every (class, method, plaintext) the hook observed.

### Instance accessors hooked (round 5)

`SiteHook` now wraps instance accessors as well as static ones: the wrapper takes `this` plus the
argument and calls the renamed original with INVOKEVIRTUAL (INVOKESPECIAL when private). Relaunched
cleanly; at the main menu the log already holds **317,167 calls** and, unlike the static-only build,
includes instance sites such as `org.rusherhack.client.impl.db.b` (13,059 calls) and
`org.rusherhack.client.impl.Έ.p` (11,755).

Coverage is still 41 classes, and only **1 of the 122 marker classes** is among them (`CommandUtils`).
The largest marker classes the hook has not touched -- `PipelineManager` (53 markers),
`RichPresence` (45), `FastBreak` (32), `RusherhackImpl29` (27), `Translate` (27), `AutoSurround` (19)
-- are module and integration classes whose strings decrypt when those features are used. Coverage
therefore moves with play time, not with more static work.

### Caller capture (round 6): the join had the wrong endpoint

The accessors live in helper classes, so logging the accessor's own class identified the wrong
thing. `SiteHook` now takes a stack trace inside each wrapper and logs **frame 1** -- the caller
whose string was decrypted: `RHH|callerClass|callerMethod|argLen|text`.

Effect at boot, no play:

    static only            41 classes,  1 of 122 marker classes
    static + instance      41 classes,  1 of 122
    caller capture        493 classes,  8 of 122 marker classes, 69 markers

`PipelineManager` (53 markers) is now covered outright; `MixinHelper` (6), `Setting` (4),
`TextHudElement` (2), `ResizeableHudElement`, `ShortListHudElement`, `ToggleableModule`,
`FileOutput` follow. `RichPresence` (45) is the largest class still unseen.

Note: `sitehook.jar` cannot be replaced while a client has it open -- kill first, then rebuild, or
the rebuild silently fails and the relaunch runs the old build.

### Markers decoded (round 7)

With caller capture, the join resolves and the results are self-validating -- module names come back
paired with their own descriptions, which no coincidence explains:

    Module_8E1CE6   <enc:3d376f28>  BreakESP
    Module_8E1CE6   <enc:116e03e9>  Highlights blocks that are being broken
    Module_EA7FD4   <enc:255d68d5>  Parkour
    Module_EA7FD4   <enc:2cca15d8>  Jumps when on the edge of blocks
    Module_AA3687   <enc:26f6ed79>  RangeCircle
    Module_AA3687   <enc:b9aca74>   Draws a circle at your feet indicating your hit range
    PipelineManager <enc:50cfe725>  /rusherhack/shaders/%s%s
    ResizeableHudElement <enc:5091456c> Scale

Totals: 113 joined, **86 non-null plaintexts across 45 classes** (`tmp/marker-decoded.tsv`).
The earlier live string pass left the source untouched at 571 markers. The current tree has 495 markers after subsequent cleanup; decoded-value substitution remains separate.

### Substitution into the tree (round 8)

The decoded values were written into the source tree, by marker id (ids are unique and appear
verbatim in the tree, so no class mapping was needed). Three corrections were needed along the way:

* A marker in the tree is an *argument* to an accessor call (`RenderImpl3.field201("<enc:ID>")`), so
  inserting the plaintext inside the call would decrypt it twice. The whole call is replaced.
* Where the plaintext merely repeated a literal already on the same line, the ordinal pairing had
  drifted and the site was restored to its marker rather than guessed at (4 sites, e.g.
  `ResizeableHudElement` where `"Scale"` was already the name argument).
* A first pass also double-wrapped four markers (`<enc:<enc:ID>>`); repaired and verified zero left.

Result: **571 -> 504 markers** (67 replaced), 74 standalone plaintext literals, 59 files touched.
Validated examples:

    BreakESP.java    super("BreakESP", "Highlights blocks that are being broken", RENDER)
    Parkour.java     super("Parkour", "Jumps when on the edge of blocks", MOVEMENT)
    RangeCircle.java "Draws a circle at your feet indicating your hit range"

Remaining hotspots: `PipelineManager` (49), `RichPresence` (34), `FastBreak` (32),
`RusherhackImpl29` (27), `Translate` (19) -- classes whose features were not exercised, so those
strings were never decrypted in the hooked run.

### Harvest of the long session (round 9)

`hook-launch3.log` reached **838,514 calls across 507 caller classes**. Re-joining it yields 116
joined rows, 108 text-like, 90 usable values (4 of them new), and three more sites substituted:

    markers: 571 -> 497   (74 replaced in total)
    double-wrapped leftovers: 0

Important: the client launched from the Modrinth App afterwards is **not** hooked -- its command line
has no `-javaagent`, so that session produced no data. To decode the remaining 497, the client must
be started through the hooked command (`tmp/mc-hook3.args`), not the launcher's Play button.

### Why the marker ids cannot be matched by content (round 10)

Two hypotheses were tested and both are dead, with evidence:

* **id = hash(plaintext)** -- 90 verified pairs, seven families (crc32, adler32, fnv1a, murmur3,
  Java hashCode, md5/sha1 first four bytes): zero hits.
* **id = hash(ciphertext)** -- the hook now logs the accessor argument, which is the raw ciphertext
  (`arg='z'` -> `Scale`, `xvfz` -> `archive`). 219 distinct ciphertexts; no family matched, and
  `id XOR hash(ciphertext)` is not constant.

The decisive observation: the plaintext `name` carries **two different ids** (`52521fc7`, `32def41f`)
and arrives under two different ciphertexts. So an id is per *occurrence*, not per string -- it can
only be assigned positionally, which is why class/method alignment was needed in the first place.

Hook v17 (`tmp/agent17/sitehook.jar`) now emits `RHH|callerClass|callerMethod|argLen|arg|text`,
so every call records a ciphertext -> plaintext pair. That table is the raw material for the next
step: align per method (dist jar constant order vs tree marker order) using CLASS-INDEX rather than
per class, which is what the failed class-level prototype tried.

### Joining the 50-module session (round 11)

The session logged 1,093,699 hook lines across 50 enabled modules and pushed the ciphertext table to
**259 pairs** (50 new). The join itself was broken in two ways and both are fixed:

* `hook-pairs.tsv` stores `distMethod` with its descriptor (`<init>(Ljava/lang/String;)V`) while the
  hook logs the bare name, so no key matched. The descriptor is now stripped before lookup.
* The new 6-column hook line was read as the old 5-column shape. The argument column is now
  identified by `len(arg) == argLen` instead of column count.

Result: `src/` at **496 markers**, 93 verified plaintexts. The remaining 545 pairs cannot join
because their classes were renamed in the runtime jar (`ͽ`, `ԕ`) while the table uses the readable
names -- only 9 classes share a name, which bounds this join method at roughly what is already done.

### Making the tree compile (round 12)

Attempting an IntelliJ build exposed that the tree did **not** parse: `javac` stopped at 51 syntax
errors, so the 48k semantic figures in README were never actually reached. Fixed:

* 46 CFR artefacts (`tools/fix_parse_errors.py`, `tools/fix_truncated.py`): parens dropped before
  `;`, field accesses emitted as statements (`windowContent4.parent;`), `."name"` which javac reads
  as a string template, `(2 & 5) != 0.unfocus();`, and `)u0583.` glue from the member rename.
* `tools/stub_zkp.py` adds generic varargs stubs (`<T> T name(String, Object...)`) for the ZKM
  decryptor names the decompiler left unresolved: 550 + 91 stubs in ~506 files.

Measured with `javac -Xmaxerrs 90000` over all 1,913 files:

    before stubs (parse clean)  : 46,343 errors
    after first stub pass       : 39,883
    after widened stub pass     : 39,880

The stubs are exhausted: what remains is type mismatch (`String` vs `Lookup`, `Class<?>[]` vs
`Method`), invalid operand types, and 12,187 unresolved symbols -- the ZKM bootstrap's *semantics*,
not its names. So compilation needs the decryptor layer reconstructed, not stubbed.

One marker was lost in this round: `<enc:da1382f>` sat inside `RusherhackImpl37:191`, a line that was
a field access on a `new File(...)` expression and had to be blanked to parse. Marker count 496 -> 495.

### Round 13: syntax clean, semantics still open

Final measured state with `javac -proc:none -Xmaxerrs 90000` over all 1,913 files:

    syntax stage                : 0 errors   (was 51)
    semantic errors             : 39,716      (was 46,343 before stubs)
    markers in tree             : 495         (496 minus <enc:da1382f>, lost to a blanked line)
    ZKM stubs added             : 550 + 91

Repairs are recorded in `tools/fix_parse_errors.py`, `tools/fix_truncated.py` and
`tools/stub_zkp.py`; the pre-repair tree is in `tmp/src-parse-backup`, the pre-stub tree in
`tmp/src-prestub-backup`.

Remaining errors are the ZKM bootstrap's typing, not its names: `String` vs `Lookup` (1,172),
`Class<?>[]` vs `Method` (2,197 combined), invalid unary operands (2,033), `Object` vs
`Thread`/`MethodHandle` (1,349), plus 12,187 unresolved symbols. Stubbing cannot close these -- the
decryptor layer has to be reconstructed (or the affected methods rewritten) for `compileJava` to pass.

`gradle --offline -q projects` succeeds, so the project imports and syncs in IntelliJ; indexing is
clean now that the tree parses. The Build action still reports the semantic errors above.

### Round 14: three mechanical passes off the ZKM wall

Measured with `javac -proc:none -Xmaxerrs 90000` over all 1,913 files:

    start of round   39,716
    annotations      39,569   (-147)   105 unknown library annotations, 1,074 files scanned
    int -> boolean   38,716   (-853)   CFR's folded constants, e.g. `return 5 >> 2;` in a boolean slot

Syntax stage stayed at **0 errors** throughout; `tools/fix_parse_errors.py`, `strip_annots3.py`,
`fix_int_bool.py`, `repair_int_bool.py`, `repair2/3/4.py` record each step.

One misstep, fully repaired: `fix_int_bool.py` first used javac's caret column as the expression
start, but the caret points at the *operator* (`>>`), which produced `return 5 (>> 2) != 0;` and 930
syntax errors. `repair_int_bool.py` and `repair2/3/4.py` rewrote the affected 880 sites from the
statement shape instead (assignment/return RHS, balanced parens), returning the tree to 0 syntax
errors before any further work.

`tools/fix_int_bool.py` must not be re-run against a raw log without that caret caveat.

Remaining: 2,201 `String`-vs-`Lookup`, 2,033 invalid unary operands, 2,025 `Object`-vs-`T`,
2,197 `Class<?>[]`/`Method` in both directions, 12,090 unresolved symbols. These are the decryptor
bootstrap itself and cannot be handled by statement-shape rewriting.

### Round 15: decryptor overloads (the first real dent in the ZKM wall)

Adding a generic overload per ZKM bootstrap name, instead of rewriting the bootstrap bodies:

    round 14 end                    38,707
    + decryptor overloads           33,554   (-5,153)
        1,722 overloads across 793 classes, append-only:
        `static <T> T NAME(Object... args) { return null; }`

Why this works: CFR emits the bootstrap declarations with the real JVM parameter lists
(`f(MethodHandles.Lookup, String, MethodType)`, `a(Lookup, MutableCallSite, String, Object[])`,
...), while the call sites carry only the trailing literal args (`Configuration.f("\u00d8", 5688L, l)`).
An `Object...` overload is applicable to those calls and its `<T> T` return is target-typed, so the
call site resolves without touching the original declaration. Overloads are additive, so nothing
existing is deleted -- that is what makes it safe.

Rejected attempt, worth recording: replacing whole bootstrap bodies with stubs. Twice it broke the
tree (45 then 26 syntax errors) because brace matching over-consumed on bodies containing braces in
strings, and because the rollback keyed on Python's randomised `hash()` and restored nothing. Both
times the tree was restored from `tmp/src-predecrypt2-backup` by filename and re-verified to
38,707 / 0 syntax before proceeding. `tools/`-side copies: `tmp/replace_decryptors2.py` (dangerous,
keep out of the pipeline), `tmp/add_decryptor_overloads.py` (the one that works, has `--remove`).

Next: 12,385 unresolved symbols and 3,480 `Object`-vs-`T` remain. The same append-overload trick
should apply to unresolved *method* names, which is the largest remaining bucket.

### Round 16: symbol-detail parsing and overload de-duplication

    round 15 end            33,554
    inline @NonNull etc.    33,497   (-57 annotation usages, 23 files)
    duplicate overloads     33,497   (-0 now, but 6 hard errors cleared)

Two corrections worth keeping in mind:
* javac's detail layout is location-first: the `Symbol:` line sits three lines *below* the
  `file.java:N: Fehler:` line, not one. Parsing it at i+1 silently matched nothing.
* the decryptor-overload pass emitted both a one-line and a three-line declaration form, so a
  de-duplicator that only matched one shape left 6 `bereits definiert` errors. `tmp/dedupe_overloads.py`
  matches both shapes and keeps the first declaration per name.

### Round 17 checkpoint

    errors 33,482 (from 46,343 before the stub work; 39,716 at the start of round 14)
    parse stage: 0
    markers left: 495
    decryptor overloads in tree: 793 classes, marked `// zkm-decryptor-overload`

Cumulative shape of what is left: 12,328 unresolved symbols, 3,480 `Object`-vs-`T`, 2,354 invalid
unary operands, 1,191 `String`-vs-`Lookup`, 1,101 `Class<?>[]`-vs-`Method`, 1,096 `Method`-vs-`Class<?>[]`.

The append-overload technique is the one that pays: it is additive, so it cannot break existing
declarations, and it took 5,153 errors off in a single pass. The lesson from rounds 15-16 is to
drive every pass off a compiler log and verify the parse stage is still 0 after each one, because a
bad brace edit costs a full restore cycle.

### Round 18: type-clash cleanup, cumulative state

    before stubs                 46,343
    start of round 14            39,716
    end of round 18              33,072   (-28.7% from 46,343)

    parse stage 0 | markers 495 | 793 classes carry decryptor overloads

Passes this round, all log-driven and verified after each one:
    annotations + inline @NonNull        39,716 -> 33,497 area
    decryptor Object... overloads        38,707 -> 33,554  (biggest single win, -5,153)
    duplicate-type / import clashes      33,482 -> 33,072

Remaining 4 hard errors are single-type-import collisions in RusherHackImpl.java and
NamedImpl2.java where the clashing name is neither local nor package-local, so the import cannot be
dropped without checking who uses it. Everything else is the ZKM semantics wall:
12,021 unresolved symbols, 3,493 Object-vs-T, 2,353 invalid unary operands, 2,273 Lookup/Method handoffs.

Tools added (tmp/): add_decryptor_overloads.py (keep), dedupe_overloads.py, fix_symbols.py,
fix_type_clashes.py, fix_type_clashes2.py, kill_dups.py, strip_annots2/3.py, fix_int_bool.py
(unsafe caret logic), replace_decryptors2.py (destructive, do not re-run).

Round 18 addendum: duplicate simple-name imports removed in NamedImpl2.java (1) and RusherHackImpl.java
(3) -- `Language`, `Colors`, `Entities` were imported from two packages at once. Final count after
that: 33,066 errors, parse stage 0, 2 hard errors left (the same two files, now different collisions).

Family breakdown at 33,066:
    12,023  Symbol nicht gefunden
     3,493  Object kann nicht in T
     2,353  Ungültige Operandentypen für unären Operator
     1,176  String kann nicht in Lookup
     1,097  Method kann nicht in Class<?>[]
     1,097  Class<?>[] kann nicht in Method

Final two parse-level errors were `class Colors implements Colors` and `class Entities implements
Entities` -- CFR conflated each class with the same-named interface, producing an illegal
self-implementation. Removed the clause in both files. Parse stage is now genuinely 0 with no hard
errors; every remaining diagnostic is the ZKM semantics wall.

State after removing the self-implementations: **32,924 errors, parse stage 0, no hard errors**
(46,343 before the stub work; 39,716 at the start of this round, so -17.1% this round).

### Round 19: ObjectMethods bootstrap + `return X = null`

    round 18 end        32,924
    round 19            32,031   (-893), parse stage 0

Two passes:
1. `return classArray = null;` -> `return null;` (404 sites). That shape is a pure CFR artefact: the
   assignment's value is discarded, so returning null is equivalent and type-correct.
2. New `org.rusherhack.core.zkm.ZkmBootstrap` with `public static Object bootstrap(Object... args)`,
   and 53 files rewritten: `ObjectMethods.bootstrap(` -> `ZkmBootstrap.bootstrap(`,
   `new MethodHandle[]{...}` -> `new Object[]{...}`, plus boxed casts `(boolean)` -> `(boolean)(Boolean)`
   so the unboxing target still type-checks. CFR had dropped the leading `Lookup` and `TypeDescriptor`
   arguments from those calls, which is why the original signature could never match.

Backup for this pass: tmp/src-prebootstrap-backup (per-file copies, name-keyed).

Still open at 32,031: 11,821 unresolved symbols, 3,502 Object-vs-T, 2,360 unary operands,
2,176 Method/Class<?>[] handoffs (both directions), 766 int-vs-boolean. The Method/Class<?>[] pair is
NOT a cast fix -- `Method` and `Class<?>[]` are unrelated types, so the locals and their call targets
have to be retyped together, which needs eyes on each helper rather than a rewrite.

### Round 20: tried re-declaring missing locals, rolled back

Inserting `Object NAME = null;` at method start for the dropped locals (`object2`, `object3`,
`reference`, ...) produced 892 "variable already defined" errors and a net change of -2. Rolled back
from tmp/src-predecl-backup (121 files restored by name, 2 ambiguous left untouched) and re-verified
at exactly 32,031 with the same family counts, so the rollback is complete.

Conclusion: the 9,734 unresolved variables are mostly *used before declaration inside the same
method*, which is why a blanket insert collides. They need per-site handling (move or retype the
existing declaration), not a global pass. This family is hand work.

### Round 21: duplicate local declarations (the clean win)

    round 19 end        32,031
    round 21            31,191   (-840), parse stage 0, duplicate locals 891 -> 28

Transform: for a declaration javac flags as "Variable X ist bereits ... definiert", rewrite
`Type X = expr;` into `X = expr;` (reuse the existing binding) and delete bare duplicate `Type X;`
lines. 863 edits across 193 files. This is scope-safe because it never introduces a new name: it
either assigns the already-declared variable or removes a redundant declaration.

The same pass then ran again against its own log for the remaining 28, taking the count to the value
recorded in README. Auto-rollback (compare total and parse count, restore from
tmp/src-dupdecl-backup on regression) is wired into tmp/fix_dup_locals.py via `--restore`.

### Round 22: throws and boolean comparisons (two large clean passes)

    round 21 end        31,191
    throw (Throwable)   28,387   (-2,804), parse 0
    == / != on non-bool (this pass, see README for the number after it)

1. 2,804 sites across 204 files: `throw <expr>;` where CFR produced a call whose static type is
   Object. Wrapping the operand in `(Throwable)` is type-correct and keeps the throw.
2. `X == false` / `X != false` where X is Object (CallSite, bootstrap results): rewritten to
   `X != null` / `X == null`. Any reference type supports a null comparison, so this compiles
   without a cast; it is a placeholder for the boolean flag CFR lost, not a faithful reconstruction.

Backups: tmp/src-throw-backup, tmp/src-boolcmp-backup, both with `--restore` rollback paths.

### Round 23: boolean/int arithmetic attempt, reverted

    round 22 end        26,895
    bool<->int pass     26,895   (reverted in full)

Attempt: wrap `int` targets as `(expr) ? 1 : 0` and `Boolean` targets as `(expr) != 0` for the 858
flagged lines. It produced 105 parse errors immediately. The rollback restored only 227 of 300 files
because the backup keyed on basename and several packages share names, so the remaining 70 files were
repaired by inverting the transform textually (274 lines), and the tree was re-verified at exactly
26,895 with parse 0.

Lesson, learned twice now: basename-keyed backups are unsafe in this tree. Future passes must key the
backup on the full relative path. `tmp/invert_boolint.py` is the inverter that saved this one.

State: 26,895 errors, parse stage 0, markers 495. From 46,343 at the start of the work, -42%.


### Round 24: impossible `this` assignments and URL superclass shadowing

A fresh Gradle compile showed 112 illegal `this = ...` assignments in 80 files, an artifact of CFR assigning a stack local to the Java receiver. Removed only the impossible receiver assignment, preserving the right-hand value and any surrounding assignment. Full-path backups are in `tmp/src-thisassign-backup/`.

The plugin resource helpers `URLConnection` and `URLStreamHandler` were decompiled as extending themselves because their names shadow `java.net` classes. Qualified the real superclasses, repaired the constructors and resource access, and saved originals in `tmp/src-urlfix-backup/`. A fresh offline compile no longer reports those URL cycles or invalid receiver assignments.

The project still does not compile: Gradle reaches its 20,000-error cap. `GoalBlock` still has a self-inheritance error; the required Baritone API is not present in the project libraries. Latest compile logs: `_after_this_fix.log` and `_after_cfr_repairs.log`.
