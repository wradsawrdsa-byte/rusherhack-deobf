# ZKM deobfuscation with `deobf-tools` (round 25)

The static ZKM pass that `STATUS.md` said was missing. Every `<enc:…>` marker is gone, because
this round never decompiled the renamed jar at all: it deobfuscated **the jar the game runs**
(`../rusherhack-crackedbysub5larp.jar`) with `deobf-tools`, then decompiled *that*.

Nothing under `src/main/java` was modified. The new tree is `zkm-out/src/`.

## Pipeline

Tools: `deobf-tools-main/bin/{zkm-deobf,deobf-vineflower}.jar` (JDK 21), scripts copied to
`tools/zkm-deobf/`.

```bash
# 1+2  ZKM strings, numbers, indy sites, fake catches, opaque predicates, lambda handles
bash tools/zkm-deobf/run1.sh
#   java -jar zkm-deobf.jar rewrite ../rusherhack-crackedbysub5larp.jar \
#        zkm-out/step1.jar zkm-out/strings.txt zkm-out/report.txt - - libs/client-intermediary.jar -
#   java -jar zkm-deobf.jar lambdas zkm-out/step1.jar zkm-out/step2.jar

# 3    decompile the cleaned jar with the -dbf=1 Vineflower fork
bash tools/zkm-deobf/run2.sh

# 4    repair the fork's known output artefacts
py -3 tools/zkm-deobf/resugar.py zkm-out/src   # constructor resugar + lost record components
py -3 tools/zkm-deobf/residue.py zkm-out/src   # <unrepresentable>, bare `new`, `?` members
```

## Results

`zkm-out/report.txt` (57 s, single pass, no live client, no game launch):

| | resolved |
|---|---:|
| strings | 5,653 / 5,653 |
| numbers | 1,708 / 1,708 |
| indy call sites | 95,682 / 95,682 |
| unresolved of any kind | **0** |

Cleaned along the way: 18,283 fake catches and 131 fake helpers, 179 opaque predicates
(832 jumps folded), 702 DES class initialisers (640 inlined directly), 1,102 LocalIndy sites,
920 ZKM key fields, 15,140 ZKM helper methods, 7,538 dead prologue stores, 59 fake catches and
207 no-pad blocks in the second pass. `step1.jar` is 7.3 MB against the 16.6 MB input.

Tree: **1,696 `.java` files**, 0 ZKM decryptor call sites, 0 `cfr_ldc_N`/`zkmHandleN` artefacts.

## Against the old tree

| | `src/main/java` (CFR on the renamed jar) | `zkm-out/src` (Vineflower on the deobf jar) |
|---|---:|---:|
| files | 1,914 | 1,696 |
| `<enc:…>` markers | 495 in 99 files | **0** |
| decryptor call sites | 793 classes of stubs/overloads | **0** |
| `[decompilation]` stubbed bodies | 576 | 0 |
| javac syntax errors | 0 (after 46 CFR repairs) | **0** |
| javac semantic errors | 26,895 (capped compile) | not measured |

All 13 strings `STATUS.md` had verified from a live client are present verbatim in the new tree,
and now in thousands of places instead of 13: `feature.module.` ×4,315, `feature.hud_element.` ×443,
`feature.window.` ×73, plus `BreakESP`, `Parkour`, `RangeCircle` with their real descriptions.

## Parse stage: clean

`javac -XDshould-stop.ifError=PARSE -XDshould-stop.ifNoError=PARSE` over all 1,696 files exits 0 with
**0 syntax errors** (it was 1,851 on the raw decompile). Nothing here was obfuscation residue; every
one was a Vineflower output shape, and each repair is mechanical and reversible
(`tools/zkm-deobf/{resugar,residue,repair2,repair3}.py`, `zkm-out/src-raw` holds the untouched pass):

| shape | sites | repair |
|---|---:|---|
| `recv.<init>(args)` — unresugared constructor | 888 | `this(args)` / `super()` in place |
| `ObjectMethods.bootstrap<"equals",C,"a;b",C::a,C::b>(x,y)` | 46 | real `equals`: `x instanceof C && Objects.equals(this.a, ((C)x).a) && …` |
| `new X;` — allocation split from its `<init>` | 81 | `new X();` |
| `(<bytechar>)` — unprintable cast type | 28 | `(Object)` (element is stored into an `Object[]`) |
| interface field with no initialiser | 33 | `= null` / `= 0` / `= false` |
| `<expr>.this(args)` — mangled constructor call | 6 | commented, with the call recorded |
| `record X()` that declares instance fields | 49 | `final class X` |
| bare expression as a statement | 7 | `Object _unused = …` |
| `static { … }` inside an interface | 1 | commented out, body preserved |
| `(new X)` | 1 | `(new X())` |
| `<unknown>` / `<unrepresentable>` types | 9 | `Object` |

An earlier report of this work blamed "three files whose own class name is unprintable". That was a
display artifact, not the tree: the console could not encode the 619 non-ASCII class names and
collapsed many of them to `?` in the javac log, which also merged their error counts. Read with
`-J-Dstdout.encoding=UTF-8` the errors were spread over 40 files and had nothing to do with names —
so `renames.tsv` was not needed for this pass.

## Class names

The 619 classes that carried ZKM Unicode names now have readable ASCII names, and every reference to
them was rewritten (`tools/zkm-deobf/{build_names,bodybridge,stringbridge,apply_names}.py`).
`zkm-out/class-renames-final.tsv` records each one with the evidence it came from:

| evidence | classes |
|---|---:|
| exact structural signature vs the dist jar, then `renames.tsv` | 215 |
| mutual-best match on exact method-body hashes, coverage ≥ 0.5 | 268 |
| the project's own runtime→tree chain (`name-chain.tsv`, CONFIRMED/PARTIAL) | 1 |
| no evidence — deterministic `C_<hex>` from the code points | 16 |
| body-hash name that the class content contradicted — demoted to `C_<hex>` | 119 |

The body-hash tier is the weak one: an opcode-sequence hash matches any class that shares
enough methods, and small classes (getters, tiny anonymous classes) match large ones on a few
methods alone. Every body-tier name was therefore re-checked against the class it names
(`tmp/zkm-run/verify_names3.py`): its kind (class / interface / enum / record), its supertypes
and its field types are compared with the same-named class in the old CFR tree, none of which
the bridge ever looked at. 195 agreed and kept their name; 119 disagreed and were demoted
(`zkm-out/name-demotions.tsv` carries the reason for each). The clearest case: the tree class
named `Rusherhack$298` is an `enum` of projectile types (`THROWN_ITEM`, `OTHER`,
`FISHING_HOOK`), while the old tree's `Rusherhack$298` is a ZKM `invokedynamic` bootstrap
class — the `$NNN` numbering differs between the two builds, so those names never meant
anything. Five more body-tier names sit on files Vineflower could not decompile (comment-only
stubs), so nothing there could be checked either way.

The body-hash bridge is what carries this: an exact opcode-sequence hash per method is a strong
identity signal, and `tmp/body-orig.tsv`/`body-dist.tsv` already held them, so 798 class pairs matched
with full coverage (the earlier signature-only attempt reached 263, hence the `renames.tsv` alone was
not enough). Names are the dist jar's convention — `GlobalsImpl`, `LoggerImpl`, `Rusherhack$105`.

Applied to: file names (0 non-ASCII class files remain), declarations, constructor names, qualified
references, unqualified references resolved through each file's own package or imports, and import
statements. The rename keys on the **declared** name, not the file stem — 211 files were named after
their enclosing class (`AbstractCommand$2.java` declaring `ǚ`), so a stem-driven pass would have
missed them.

Member names needed a second pass. ZKM gave fields, methods and locals the same Unicode scheme as
classes, so after the class rename the bodies still held names like `EnumSetting<Ǹ>` or
`this.ȫ` — 478 distinct names in 8,729 places across 717 files, none of them declared anywhere
in the tree. `tools/zkm-deobf/sweep_identifiers.py` walks each file with a small Java lexer, so
it changes identifiers only in code and leaves string literals, char literals, text blocks and
comments alone, and applies the same rule as the class pass: a name that is also a class name
in `class-renames-final.tsv` becomes that class name, everything else becomes `C_<hex>` from its
code points. Result: 0 non-ASCII identifiers left in code, and the mapping is in
`zkm-out/identifier-renames.tsv`. The literals keep their original bytes, encrypted `\u00XX`
escapes included. A first scan that ignored the lexer reported 18,150 hits; about half of those
were characters inside string literals, which must not change.

### The 98 stubs

Vineflower wrote 98 files that hold only its stack trace (`VarDefinitionHelper` NPE). CFR 0.152
decompiles the same classes from `step2.jar` without a crash, so `tools/zkm-deobf/fill_stubs.py`
takes CFR's body, renames the class and constructor to the tree's name, maps the obfuscated
references and puts it in place of the stub. Result: **78 of 98 now have real bodies** (29,082
lines). Two details cost time and are worth keeping: CFR capitalises the first letter of a class
name (`đ` → `Đ`), so the name must be taken from the declaration, not from the file name; and its
`\uXXXX` escaping uses the upper-case code point, so run it with `--hideutf false`.

Twenty classes still had no usable body at that point. CFR's output for them is not valid Java — it prints things like
`((File)((Object)Path.resolve(x)))(Path.toFile(), y)` because the bytecode of those classes was
already broken by the ZKM rewrite (670 classes fail ASM `BasicVerifier`). Four more option sets were
tried afterwards on `JsonConfiguration` and none helped: `--recover false` (21 parse errors),
`--recovertypeclash false --recovertypehints false` (21), `--decodestringswitch false
--sugarboxing false` (31), and all four together (31). The bytecode from before the lambda pass gives
the same junk: CFR on `step1.jar` prints the same broken line. Vineflower fails on the same 98 with
every option set tried (`--ignore-invalid-bytecode`, `--dump-bytecode-on-error false`, `-dgs=false`).
The twenty are listed in `zkm-out/stub-bad.txt`.

### The full library classpath: the crash goes, the result is not better

Those 20 files are not empty stubs. Each one holds a real class body from the earlier CFR pass, and
only some method bodies are still the crash comment: **31 method bodies across the 20 files**, none
of the files a whole class.

Run Vineflower with every jar from `libs/mc` plus `libs/*.jar` as `-e` (112 jars, one flag each) and
the `VarDefinitionHelper` NPE is gone: all 20 decompile, with 0 to 49 parse errors each. One came
out clean, three had a single bad line, and `MixinHelper` had 49.

That output is worse than what the tree already holds, so it was not kept
(`tools/zkm-deobf/fill_vf_stubs.py` holds the check and the parse gate). The single bad line is
`varN./* $VF: Unable to resugar constructor */<init>(...)` with the receiver `this`. Rewriting it to
`super(...)` parses, but the tree's own line is `this(...)`, a delegating constructor call, so the
rewrite would change what the code does. The Vineflower files also drop `@Override` annotations and
fall back to placeholders for class references the tree already names (`RusherhackImpl49` became
`C_045F`). The tree was left as it was.

### The frame recompute, the full classpath and the other passes

`rewrite` takes an optional `libs.jar` so ASM can resolve superclasses while it recomputes frames.
Re-running it with every library jar on the path (169 MB, 39,925 classes) gives the same numbers as
before: 670 classes fail `BasicVerifier`, `fallbackMaxs=570`. The frames are damaged by the
rewrite's own edits, not by a missing classpath.

`tools/zkm-deobf/framefix/FrameFixer.java` recomputes every frame from the instructions, with a
hierarchy of 41,741 classes: all 2,140 classes rewrite, 0 failures (`zkm-out2/step3.jar`). The
decompiled result does not change: 1,850 parse errors against 1,851 before, and 98 stub files either
way. Vineflower runs its own dataflow pass and never reads the stack map frames, so a frame fix
cannot help it. CFR gets 4 of the 20 stub classes to parse cleanly from `step3.jar`, but its output
lacks what the tree already has (`@Override`, generic signatures), so the tree keeps its bodies.

The rest of the toolkit does not apply here. `xor-strings` and `xor-nums` are for ZKM 7-key XOR
tables; this jar uses DES. `changelog` needs a ZKM `changeLogFileOut` file and the jar holds none, so
the member names stay unrecoverable. `flow-clean fold-opaque` has nothing left to fold (the rewrite
reports 0 opaque jumps). `island-clean` writes its report but refuses the jar:
`refusing partial constant-island archive: class rollbacks=34`.

### Filling the stub bodies one by one

The frame-fixed jar is still useful for parts of a class, and that is what
`tools/zkm-deobf/fill_stub_bodies.py` does: it swaps only the text between a stub method's braces,
and keeps the signature, the annotations and every other member of that file. The donor method is
found by its original ZKM name (through the identifier and kind maps) in this order: Vineflower over
the frame-fixed jar, CFR over that jar, Vineflower over the old jar, CFR over the old jar. A donor
body is rejected when it is itself a failure block (`$VF: Couldn't be decompiled`, `This method has
failed to decompile`, `IllegalStateException("Decompilation failed")`), and the file must parse with
the new body or the change is dropped.

Result: **11 of the 31 bodies are now real code** in 5 files (HudElement 6, HudHandlerBase 1,
ListHudElement$ListItem$2 2, Rusherhack$118 1, TextHudElementImpl2 1). 20 bodies in 15 files stay as
comments. Two other Vineflower flag sets (`-rsy=1`, `--decompile-generics=false -din=0`) give the
same 23 failing bodies, so they add nothing.

### Member names: no readable source exists

The 477 placeholders cannot be given readable names, and the check is worth recording. The only
per-member source in the project is the old CFR tree, and its member names are not real ones:
the dist jar is obfuscated at member level too, so CFR invented `field128`, `invoke96`, `string21`,
`method47` for it and kept single letters (`e`, `k`, `n`) where the jar had them.
`renames.tsv` and `tmp/name-chain.tsv` hold class names only. Matching members by shape (type for
fields, return-and-parameter types for methods) pairs 14 members in 14 classes, and all 14 are
synthetic (`values` in 11 enums, `decrypt`/`decrypt3`/`decrypt8`/`invoke`) — renaming eleven
different members to `values` would collide with each enum's own `values()` method, so that result
was reverted. Most classes cannot be paired at all: the placeholders sit in the 119 demoted
classes, which have no namesake in the old tree. So each placeholder got a name that says what it is
instead — see the next section.

### What each placeholder is

`tools/zkm-deobf/describe_placeholders.py` reads every `C_<hex>` identifier straight from the tree,
not from the rename record: the record lists only part of them, and the tree holds **1,027 member
placeholders**, not 477 (the CFR bodies of the refilled stubs added the rest). 133 more `C_<hex>`
names are class names from the demotion pass, and they are left alone.

For each of the 1,027 the script looks at the one place that decides the kind, the declaration:

* `field` — a type, then the name, then `;` or `=`, at class-body depth.
* `method` — a type, then the name, then `(`, at class-body depth.
* `local` — the same shape (`;`, `=`, `,`, `)` or `:`) inside a method body.
* `member` — no clean declaration in the tree, or both kinds.

A file that only uses a name never votes. Result: **83 field, 47 method, 514 local, 383 member**,
written as `field_<hex>` and so on, 9,019 occurrences in 721 files. The map is
`zkm-out/placeholder-kinds.tsv`.

383 names stay `member_` for a real reason: ZKM reused a member name across classes, so one string
can be a field in one class and a method in another. `C_022B` is `public int` in `AutoCloseableImpl`
and `public boolean C_022B(boolean)` in `AutoEat`; `C_04DD` is a method in `AutoCloseableImpl` and a
`BooleanSetting` field in `Module_5F6448`. One string cannot carry two kind prefixes.

After the pass no member placeholder is left: the 133 remaining `C_<hex>` identifiers are all class
names from `class-renames-final.tsv`, and the tree still parses with 0 errors.

### Duplicate names after the rename

The compiler is the authority here, not a hand-written scan (one was written and removed: it counted locals and annotations as members and reported thousands of false clashes). `javac` over the whole tree reports
"is already defined" for every real clash, and it ignores a field and its getter, which a simple
text scan cannot. Before the Minecraft mapping the tree had **16** such errors, after it **14**, so
the mapping created none and removed two.

`tools/zkm-deobf/fix_clashes.py` holds every fix, is safe to run again (each edit checks for its own result), and fixes the rest. The later declaration of each pair gets a `_2`
suffix (or `_3` where a third one follows), and nothing else on the line changes:

* two fields that the class map labelled the same way (`Rusherhack$154`, `ArgImpl5`);
* two methods with one name and one parameter list in `C_0207` (`setVisibility`, `onChange`);
* `URLConnection.java`, which imported `java.net.URLConnection` and also declared a class of that
  name: the import is gone and the superclass is spelled `java.net.URLConnection`;
* nine locals that shadowed another local of the same name, which Java forbids in a nested block.

The whole tree now compiles with **0 duplicate-name errors** and 39,431 semantic errors (39,443
before), and it parses with 0 errors.

### Minecraft names from the jar's own mapping

The jar carries its own mapping table, `rusherhack/cache/mappings/1.21.11/intermediary2mojmap.tiny`
(144,967 lines, 10,234 classes). `tools/zkm-deobf/map_mc_names.py` applies it to the tree:

* a whole path `net.minecraft.class_1297` becomes `net.minecraft.world.entity.Entity`;
* a bare `class_1297` becomes `Entity`, but only when that simple name is unique in the mapping;
* `field_1724` / `method_18798` become `player` / `getName`, but only when the id has exactly one
  Mojmap target;
* the tree's own placeholders are never touched, and string literals stay as they are.

Result: **27,608 identifiers renamed in 802 files** — 3,287 full paths, 10,634 bare class ids and
13,687 member ids. Ids that the mapping does not hold stay as they are: 2,269 class, 467 field and
499 method references, which is the rest of the numbered names in the tree. The tree still parses
with 0 errors.

The resources that name classes were checked too, and needed no change:
`fabric.mod.json`, the three `mixins.*.json` configs (190 class entries in total) and
`rusherhack.accesswidener` all resolve against the tree, and no resource file contains a
non-ASCII character, so nothing there pointed at a ZKM name.

Two things did not change, and neither is a miss:

* 9 files still import 18 Unicode class names that are declared nowhere in the tree (e.g.
  `org.rusherhack.client.impl.Á`) — those classes were never decompiled, so there is nothing to map
  them to.
* 11 files declared a name that differed from the file name only by case (`F.java` held `enum f`).
  `tools/zkm-deobf/fix_file_names.py` renames the file, never the code, so `F.java` is now `f.java`
  and the same for `G`, `K`, `L`, `M`, `Q`, `T`, `V`, `W`, `Y`, `Z`. Four files still declare a
  different name (`A.java` holds `keyCodec`, `b.java` holds `elementCodec`, `P.java` holds
  `gatherChunkSourceStats`, `GlobalsImpl11.java` holds `member_0446`). Those names come from the
  body-tier class naming, and no other file imports them, so they are left as they are.

Record *components* could not be renamed because there are none left: Vineflower dropped every record
component list (0 records in the tree declare components), so those records appear as `record X()` with
their fields in the body.

## What is left

The tree parses; it does not compile. A full `javac` over the tree with the bundled `libs/mc/*` on the
classpath reports **32,301 semantic errors** (`zkm-out/logs/typecheck-renamed.log`) — the same order as
the old tree's 26,895, and now with the strings actually present (the count rose slightly after the
rename because more references resolve, so more bodies reach the type checker). What remains is semantic, and it comes from the 670 classes
`zkm-out/report.txt` lists as failing ASM's `BasicVerifier` frame check after rewriting (the tool
recomputed max stack/locals for them, `fallbackMaxs=570`). A few decompile visibly scrambled —
`JsonConfiguration`, `TextConfiguration`, `Setting` — which is where the `dropped constructor call`
markers and some odd receivers come from.

## Files

- `zkm-out/step1.jar` — rewritten jar (strings/numbers/indy/branches)
- `zkm-out/step2.jar` — plus restored lambda handles; this is what was decompiled
- `zkm-out/src/` — the readable tree, 1,696 files (20 stub method bodies left)
- `zkm-out/src-raw/` — the untouched decompile, before the two repair passes
- `zkm-out/strings.txt`, `report.txt`, `report.txt.cfd.tsv` — string table and pass reports
- `tools/zkm-deobf/` — the repair, rename, sweep, stub, member and placeholder scripts
- `zkm-out/logs/` — rewrite, lambda, decompile and javac logs
