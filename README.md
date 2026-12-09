# RusherHack 2.0.8 — deobfuscated source (Minecraft 1.21.11)

Readable reconstruction of the Zelix KlassMaster–protected RusherHack 2.0.8 jar, for reading and
AI work. Class names and most members are real (`Aura`, `Scaffold`, `Velocity`, `Module#isEnabled`
instead of `a("Ö", …)`), and the ZKM string layer is inlined wherever the client's own decryptors
could be executed offline. **1,913 `.java` files.**

## Layout

| Path | Contents |
|---|---|
| `src/main/java` | The whole decompiled tree (1,913 files). |
| `libs/client-intermediary.jar` | Minecraft 1.21.11 client with intermediary names — the types the source links against. |
| `libs/rusher-aliases.jar` | Skeleton classes under the pre-rename names that ZKM still references. |
| `libs/mc/*.jar` | Minecraft's own libraries (Mixin, MixinExtras, annotations, Brigadier, JOML, Guava, …). |
| `dist/RusherHack-2.0.8-deobf-v13.jar` | The bytecode this source was decompiled from. This is the runnable artifact. |

The folder also carries the working material behind that reconstruction: `tools/` (the ZKM string resolvers, the live-JVM probes and the analysis scripts), `tmp/` (their intermediate tables -- decryptor site maps, class matches, live string dumps) and three documents -- `STATUS.md` (what was decoded and what is left), `DEOBF-LIVE.md` (the live decryption method) and `DEOBF-LABELS.md` (reading obfuscated classes from runtime evidence). The analysis tools read the source; reviewed cleanup edits are documented in `STATUS.md` and backed up under `tmp/`.

## Opening it in IntelliJ IDEA

1. **File → Open** and pick this folder (or `build.gradle`).
2. Choose **Open as Project**, Gradle JVM **21**.
3. Let Gradle sync. Every dependency is already in `libs/` and toolchain auto-download is disabled
   in `gradle.properties`, so the sync needs no network (use `gradle --offline …` on the CLI).

Navigation, go-to-definition and structure views all work. Compilation does **not** (see below).

## Build status

The tree **parses cleanly**: `javac`'s parse stage finishes with zero errors across all 1,913
files, so everything left is name/type resolution rather than grammar. Getting there needed 46
CFR artefacts repaired (`tools/fix_parse_errors.py`, `tools/fix_truncated.py`): dropped closing
parens, field accesses emitted as statements, `."name"` (which javac reads as a string template),
a rename that glued `)u0583.` together, `return false = null;`, and 51 lambdas whose boolean CFR
rendered as an int (`5 >> 2`, hence `!= 0`). The syntax stage is now **clean: 0 errors**.
The current Gradle compile still fails at its configured **20,000-error diagnostic cap**. An earlier uncapped
`javac` run reported 26,895 errors, mostly from ZKM call-site typing and CFR control-flow/type artifacts.
This round removed 112 invalid `this = ...` pseudo-assignments across 80 files and repaired two plugin URL
helpers whose decompiled superclass names shadowed `java.net` classes. Those focused diagnostics no longer
appear; the full compile still has many unrelated blockers.

The prior uncapped error breakdown was:

| Errors | Cause |
|---|---|
| 15,245 | `incompatible types` — descriptors rendered as calls (`String cannot be converted to Lookup`, `Method` ↔ `Class<?>[]`) |
| 10,898 | `cannot find symbol` — members hidden behind ZKM lookups |
| 8,175 | `no suitable method found for b(String,Object,long,long)` / `c(…)` |
| 7,800 | `cannot be applied to given types` |
| 1,867 | `cannot assign a value to final variable ?` (fields ZKM wrote reflectively) |
| 1,613 | `bad operand types` |
| 902 | `already defined` — CFR re-declares the same local in sibling `blockN:` scopes |
| 199 | `cannot assign a value to static final variable` |

(Historical counts; the current Gradle task is capped at 20,000 diagnostics in `build.gradle`.)

A clean `compileJava` needs more ZKM call-site descriptor reconstruction and correction of many CFR\ntype/control-flow artifacts; stubbing every affected method would gut the tree. The project stays a reading/indexing project,
and `dist/RusherHack-2.0.8-deobf-v13.jar` remains the runnable artefact.

## Naming

Every class file has a readable name: the 745 hex-named types (`C_0A1B2C`, `Class_5D8C20`,
`Module_69A968`, …) were renamed from structure (nest host, supertype, module and command
strings) and the `\uXXXX` member identifiers were folded into plain ASCII. The map from obfuscated
to final names is in `renames.tsv`.

Two decompiler artefact names are also gone: CFR's synthetic indy factory `cfr_ldc_N()` is now
`zkmHandleN()` (1,746 declarations), its discarded locals `cfr_ignored_N` are `unusedN`
(4,214 occurrences) and the `cfr_temp_N` scratch locals are `tmpN` (108). All three are
file-local, so the renaming is error-neutral.

What still reads as obfuscated, and why:

* `fieldNNN` / `stringNNN` / `methodNNN` — the obfuscator's own naming scheme. The real names are
  gone; only the kind and an index survive, and the bodies resolve through ZKM lookups, so no
  structural signal is left to derive a better name from.
* `*Impl`, `*ImplN` (245 files) — synthetic holders of ZKM cipher tables. They declare no
  supertype and hold only arrays plus the decode helpers, so there is nothing to name them after.
* The `x(String,Object,long,long)` / `c(String,int,long)` calls — CFR renders indy sites as calls to
  methods that do not exist in the class. Their keys are derived at runtime from a `long` that is
  only known once the class loads, so they cannot be turned into literals by reading the source.

### Decompilation repairs applied to the tree

* **576 method bodies** CFR printed as unstructured pseudo-code are stubs, each marked
  `// [decompilation] body replaced: obfuscated control flow` and throwing
  `UnsupportedOperationException` where a value is required.
* **842 pseudo-code lines** rewritten: `** continue;` → `continue;`, `** case 0:` → `case 0:`,
  dangling `if (x) ** GOTO lbl` → `if (x) {}`, `lbl-1000:` → `lbl1000:`, lost-name calls dropped,
  jsvg's `{'x'}` array arguments turned into `new char[]{'x'}`.
* **17 interfaces** lost the static initialiser CFR emitted for them.
* **439** `return;` / `continue;` statements that CFR left in `<clinit>` bodies became `break;`
  (an initialiser cannot return), and the malformed `static { … }` blocks underneath them parsed
  again.
* **8,645** statement-final keyword corruptions reverted (`return null_;` → `return null;`,
  `continue_;` → `continue;`).
* **410** `super(...)` calls CFR printed after other statements were hoisted to the top of their
  constructor; **178** enum classes dropped the illegal `extends java.lang.Enum<…>` and **53**
  record classes the illegal `extends Record` (both carry a marker comment).
* Smaller structural fixes: 2 orphaned `switch` bodies (selector lost, marker added), 11
  `break blockN = null;` labels, 4 bare `while (true)` bodies, 4 enum constant lists, 1 `void` type
  argument, and the malformed JVM descriptors inside `LambdaMetafactory.metafactory(...)`.

Known remaining artefacts, all name-resolution level: the `blockN:` scoping (`already defined`),
`CallSite` invocations rendered as array accesses, and the ZKM decryptor call sites above.

## Where to look

| Package | Files | Contents |
|---|---|---|
| `org/rusherhack/client/impl` | 824 | The cheat modules under their real names (`Aura`, `Scaffold`, `Velocity`, `Speed`, `Flight`, `AutoCrystal`, …), settings, windows, render, commands. |
| `org/rusherhack/mixin` | 117 | Fabric mixins into Minecraft. |
| `org/rusherhack/core` | 108 | Events, config, bind, math, utilities. |
| `org/rusherhack/client/api` | 297 | Public API: `ToggleableModule`, settings, `RusherHackAPI`. |
| `com/github`, `com/jagrosh`, `org/newsclub` | 518 | Libraries bundled into the jar (JSVG, flatlaf, Discord IPC, junixsocket). |

Useful greps when reading a class that looks wrong:

```bash
grep -rn '\[decompilation\]' src/main/java     # stubbed bodies and every structural repair
grep -rn '<enc:' src/main/java                  # 122 files with undecoded ZKM strings
grep -rn '\*\*' src/main/java                   # 112 pseudo-code lines left in 95 files
```

To reproduce the numbers above without an IDE:

```bash
CP="libs/client-intermediary.jar;libs/rusher-aliases.jar"
for j in libs/mc/*.jar; do CP="$CP;$j"; done   # ':' instead of ';' on Linux/macOS
find src -name '*.java' > sources.txt

# grammar only: exits 0, no errors
javac -proc:none -XDshould-stop.ifError=PARSE -XDshould-stop.ifNoError=PARSE \
      -d /tmp/out -cp "$CP" @sources.txt

# full tree: 48,509 resolution errors
javac -proc:none -nowarn -Xmaxerrs 90000 -d /tmp/out -cp "$CP" @sources.txt
```

## Provenance

Everything was produced locally from the jar: no game launch, no network, no credentials. The
source is a faithful decompilation — where it reads oddly, the bytecode in `dist/` is the ground
truth.
