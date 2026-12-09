# ZKM string-decryptor resolution

The decompiled tree still carries phantom calls of the form

```java
Configuration.a("e", (int)4200, (long)(0x61311E89B79022F8L ^ l))
```

`a` is a synthetic helper the rewrite pass created for RusherHack's ZKM `invokedynamic` decryptor.
The string `"e"` is only a placeholder; the plaintext is whatever the original class decrypts for the
pair `(n, K)` — `n` is the `(int)` argument, `K` is the `0x…` literal, and `l` is `seed ^ C`, where
`seed` is the class's static seed field and `C` the per-method XOR constant from the method prologue.

The three scripts here recover those plaintexts and rewrite the source.

## Pipeline

```bash
# 1. run every class's own decryptor against the original (still encrypted) jar
CP="libs/client-intermediary.jar;libs/rusher-aliases.jar"; for j in libs/mc/*.jar; do CP="$CP;$j"; done
EXP="--add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED \
     --add-exports java.base/jdk.internal.org.objectweb.asm.tree=ALL-UNNAMED"
javac $EXP -d tools/decrypt/classes tools/decrypt/ZkmResolve.java
java -Xmx3g $EXP -cp tools/decrypt/classes ZkmResolve \
     ../rusherhack-crackedbysub5larp.jar tmp/zkm-orig.tsv "$CP"

# 2. map each source file to the jar class it came from (names were renamed, sites were not)
python tools/decrypt/map_classes.py tmp/zkm-orig.tsv    # writes tools/decrypt/class-map.tsv

# 3. report, or --apply to rewrite the tree
python tools/decrypt/match.py tmp/zkm-orig.tsv
python tools/decrypt/match.py tmp/zkm-orig.tsv --apply
```

`ZkmResolve` output is one row per decryptor site:
`class, method, desc, ordinal, n, K, kind, plaintext`.

## How the resolver works

* Sites are recognised by the stack shape `sipush n; ldc2_w K; lload l; lxor; invokedynamic (IJ)X`.
* The seed is read from the exact field the method's own prologue does `getstatic` on (classes hold
  several), falling back to the constant its `<clinit>` writes when the class cannot initialise
  offline.
* The class is then initialised for real and its own static `(int,long)String` / `(int,long)int`
  helper is invoked, so the plaintext comes from the client's code rather than a reimplementation.
* The per-index plaintext cache the helper keeps is emptied before each call, so two sites whose
  keys collide on an index cannot see each other's result.

## Current result on this tree

| | count |
|---|---|
| decryptor sites found in the original jar | 7,199 |
| resolved by the class's own helper | 6,813 |
| phantom string calls in the source tree | 1,561 |
| rewritten to literals | 1,217 |
| discarded statement sites | 6 |
| left untouched | 338 |

The untouched sites are calls whose resolved text failed the plausibility gate in `match.py`
(mixed-case noise from a class whose seed is licence-gated and therefore wrong offline), calls whose
`(n, K)` no longer matches any row, or classes that produced no rows at all. Leaving them as calls is
deliberate: a fabricated literal in a working module is worse than an unresolved one.

# Member resolution

Member-resolution phantom calls (`Class.b("f", (Object)…, (long)…, (long)l)`) are a separate pass:

```bash
python tools/decrypt/resolve_members.py --report    # coverage, no writes
python tools/decrypt/resolve_members.py --show 20   # sample before/after lines
python tools/decrypt/resolve_members.py --apply     # rewrite (idempotent, re-run to converge)
```

`tmp/members.tsv` holds the key table produced by the jar-side resolver:
`owner, method, desc, ordinal, helper, helperDesc, kind, declaring, member, alias, static, key, classId`.
The second-to-last `long` of every phantom call is a **site key** that is globally unique — 44,251
distinct keys, no key with two different resolutions — so the key alone selects the row; the trailing
`(long)l` is the per-method XOR constant and is not needed.

### The field/method tables share a key space

Both helpers (`E(k,l) -> Field`, `F(k,l) -> Method`) answer out of the same masked index, so a key
can come back as a field that merely shares the space with the method the site actually called.
The call site is the only thing that can tell them apart, and it carries enough: `fits` derives the
original invocation from `indy.desc` (`stripKeys` drops the trailing `JJ` and the helper's own
`Object` widening) and requires the member's arity, static-ness, parameter types and result type to
agree. A candidate that fails is skipped and the next table is tried, which is how a method key that
the field table claimed first still ends up named as the method.

The table itself had drifted the same way: it is a merge of several runs, and a key that only an
older run produced kept its row forever, including rows whose descriptor the call site cannot be.
`rebuild_members.py` re-derives it from a fresh resolver run — the fresh row wins when it agrees with
the site, an established row is kept only while it still explains its site, and anything that cannot
be is dropped rather than rewritten:

```bash
python tools/decrypt/rebuild_members.py tmp/members7.tsv           # dry run, lists the changes
python tools/decrypt/rebuild_members.py tmp/members7.tsv --apply   # writes tmp/members.tsv
```

Current pass over the tree: 50,194 established keys, 621 replaced by a fresh answer, 2,664 dropped
as contradicting their own call site, 47,530 rows written. `resolve_members.py --report` then finds
**0** resolutions that contradict the call site (was 502), at 9,524 keys resolved and 2,383 unknown —
the sites that used to be rewritten to an unrelated member now stay phantom instead, which is the
honest answer until the receiver's real type is recovered.

### The site index

A rewrite is one-way for the *text*, but not for identity: `--apply` also records every site it
writes in `tmp/site-index.tsv`, keyed by the site key the phantom call carried.

```
# file	offset	key	kind	declaring	member	written
src/main/java/org/rusherhack/client/impl/ExtraTooltips.java	97923	435385659816578017	M	org.rusherhack.client.ț	close	c_5A7934.close()
```

`offset` is a character offset into the file *as the apply left it*, and `written` is the exact text
that was put there — a repair pass reads the row, seeks the file and compares the two before touching
anything. The comparison is what makes the row safe to trust; an offset on its own goes stale as soon
as the file is edited by hand, and a row that fails it is dropped rather than used.

Rows are grouped by file and **replaced** whenever `--apply` rewrites that file, because an apply
rewrites each file whole. Re-applying therefore updates offsets in place instead of accumulating
stale twins. The index is not keyed by key alone: one key can name several sites in the same file
(15 sites here map to 13 keys), so finding a key's sites means scanning the rows for it.

This is what the earlier attribution passes lacked. With a row, a site is identified by its key rather
than by matching surrounding text, so the two strategies that failed there — line skeletons and
literal chaining — are not needed. Without a row (the 15 sites of the last apply predate the index)
nothing is inferred: the tree is at a fixed point, so `tmp/site-index.tsv` stays header-only until
sites are reverted and re-applied, at which point it fills with that pass's rewrites.

### Checking rewrites an earlier table already made

A rewrite is one-way for the text, but not for identity: `tmp/site-index.tsv` records which call each
apply wrote and exactly where, and `tmp/bak/src-before-members.tar.gz` predates the member pass, so it
still holds the phantom text for every site that pass converted. `revert_rewrites.py` puts the phantom
back **by key**: the row's `written` string must still sit at the row's offset (otherwise the row is
stale and is pruned), and the snapshot must hold a phantom carrying that same key — the key is the
second-to-last `long` of the call, so the text is looked up, not guessed. A normal `--apply` then
re-resolves the site against the current table:

```bash
python tools/decrypt/revert_rewrites.py            # dry run, attributed by key
python tools/decrypt/revert_rewrites.py --apply    # restore phantom text
python tools/decrypt/resolve_members.py --apply    # re-resolve with the rebuilt table
```

When one key names several sites in the same file, the candidates are narrowed by predicting each
one's rewrite and keeping the one that equals the row's `written`; if that still leaves two, the site
stays as it is. Two more guards: the *rebuilt* row must be one the rewriter will accept (readable
member name, target mapped, member declared there, signature agreeing) — restoring a phantom the
rewriter then refuses leaves the file worse than the call that is there — and a phantom that would
land inside another phantom is dropped, because `scan` consumes the outer call and never sees it. The
index is rewritten along with the files: reverted rows are dropped and the rest move by the length
deltas, so it keeps describing what is on disk.

Verified as a round trip on the pre-apply snapshot: 15 sites in 8 files restored (3 of them only after
the expression tie-break), the tree byte-identical to the snapshot afterwards, and a re-apply
reproducing the applied tree byte-for-byte with the index back at its 15 rows.

Sites that predate the index have no key to be found by. `--text` is the old fallback for those: it
recomputes the expression each old row would have produced, finds that exact text in the current file
and pairs by position, then by line skeleton. It restores only 8 of those same 15 — the other 7 are
exactly the ambiguous ones — which is why it has to be asked for now instead of running by default.

Before the index existed, that text pass over this tree attributed 1,579 applied sites across 340 files
— 135 by position, 57 by their surroundings, none left ambiguous — 1,578 of which re-resolve to
identical text, so the earlier applies were right wherever the table still answers. One site changed:
`NoSlow.e(...).t(...)` is `NoSlow.e(...).addSubSettings(...)`. Left alone: 36 sites whose rebuilt row the
rewriter would refuse, 226 with no matching call, 864 snapshot phantoms that are already truncated, 61
keys the rebuilt table dropped, and 8,228 sites still phantom on both sides.

One detail that cost a run: `rm.scan` reports the index *of* the closing paren, not one past it. Using
it as a half-open span left the `)` outside every placeholder, so no line skeleton could ever match its
counterpart — the anchor pass simply attributed nothing.

### The 226 that cannot be attributed safely

When a phantom's key is gone from the file and none of the text its row would have produced is there
either, the apply that ran wrote something else (an older table, a different class map, or the code was
edited after). Two ways of finding those sites by their surroundings were tried and both are out of
the tool now, because each names the wrong member with full confidence:

* **line skeleton** — a line that consists of a call and a semicolon reduces to `\x00;`, which many
  unrelated sites and pieces of untouched code share;
* **literal chaining** — take the literal code around the site, require the pieces to appear in order,
  and treat the gap between the two that bracket the call as the call. The gap can hold several calls,
  so the text lifted is often a neighbour: it rewrote `InventoryUtils.swapSlots(x, true)` into
  `x.setCancelled(true)`, a field read `module.snapPoint` into a static call taking the module, and
  turned `insertText(bl)` into `subscribe(bl)`.

Both produced trees with sites the rewriter then refuses (76 files, 79 phantoms that were not there
before), so the pass was rolled back to the pre-attribution snapshot and the code removed rather than
left behind as a trap. Those 226 stay as the apply left them: a working call whose member may be wrong
is still closer than a placeholder, and nothing here can prove which it is.

### Building the table (`MemberResolve2`)

```bash
EXP="--add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED \
     --add-exports java.base/jdk.internal.org.objectweb.asm.tree=ALL-UNNAMED"
javac $EXP -d tools/decrypt/classes tools/decrypt/MemberResolve2.java
java -Dlibs="$CP" -cp tools/decrypt/classes MemberResolve2 ../rusherhack-crackedbysub5larp.jar tmp/members2.tsv
```

The resolver runs in three phases, and the split is not cosmetic:

* **A** — one class at a time, in the same order and with the same initialisation as the original
  pass, using the class's own `(long,long) -> Field/Method` helper. This reproduces the original
  80,482 rows exactly; running the donor probes inside this loop instead costs ~950 rows because the
  per-class resolver keeps state and a foreign call perturbs the lookups that follow it.
* **B** — classes that carry no helper of their own at all.
* **C** — sites phase A missed, retried through the donor pool after A has finished. About half of
  those raw hits are collisions with an unrelated entry, so every hit is checked against the call
  site's own argument list (`indy.desc` arity vs the member's parameters, field vs instance) before
  it is kept: 9,748 retries, 3,472 kept, 2,528 rejected.

### Seeds: replaying the `<clinit>` prologue

A site is only resolvable if `l = seed ^ c` can be formed, and the seed is written at the very top of
the class's initialiser:

```java
static {
    a = yd.a(k1, k2, Lookup.lookupClass()).a(k3);   // seed prologue
    h = new Object[650]; i = new String[650];
    b();                                             // table filler
    ...Minecraft registry bootstrap, dies offline...
}
```

Two things matter here and both are implemented in `MemberResolve2`:

* **prologue replay** — the seed expression is re-executed on its own
  (`factory(k1, k2, <class>).a(k3)`) in a loader of its own, because the main loader has already
  marked the class erroneous. This took unreadable seeds from **7,463 sites to 29**; it reproduces
  `org.rusherhack.client.B`'s real seed (88994541047033) exactly, which is how it was validated.
* **patched initialiser** — when a class has resolvers but its initialiser dies before filling their
  tables, a copy is loaded whose `<clinit>` is cut right after the filler call. 17 classes load this
  way and resolve 4,576 sites that were previously unreachable.

New rows are merged with `merge_members.py`, which keeps the established row for any key that both
tables answer and drops a new key that resolves two different ways — 5,180 keys added, 55 dropped as
ambiguous, no established row ever overwritten.

### Classes with no usable table

`Phase B` used to resolve nothing, and the reason was not that those classes lack a table — it was
that truncating an initialiser without repairing it produces an invalid class file. Deleting the
instructions is only half the change: the verifier reads the exception table as `(start, end,
handler)` label triples, so every range that reached into the deleted code has to be clamped to the
new tail or dropped, and the stack map has to be recomputed for the surviving prefix. With that
done, each filler call is tried as a cut point from the last to the first, so a class whose trailing
filler is followed by more startup work still gets its longest survivable prefix. 21 classes load
this way, and phase B fell from 1,670 sites to 406.

A member key is only meaningful inside the table that produced it: borrowing a foreign table answers
with whatever member happens to share the key space (370 such hits were rejected). The call site's own
signature is the guard — strip the two trailing `long` parameters from the `invokedynamic` descriptor
and the result must equal the resolved member's exact JVM descriptor, not merely its arity.

`Phase D` is the last resort for classes that cannot be loaded at all because an optional dependency
is absent: three of them implement Baritone interfaces. The JVM resolves supertypes eagerly, so the
whole class is unloadable and its table never exists. Inventing an empty stand-in for each absent
type gets the initialiser running, and the cut stops before any of it is called. 29 sites, 15 resolved.

Result: 95,711 member sites scanned (1,593 `invokedynamic` sites are lambdas or string concat, not
members), 87,223 resolved by the resolver, merged into **48,943 keys** against 43,763 for the
first-generation pass.

The pass then

* derives its own class map from the keys (`class-map-derived.tsv`: the file a resolved site lives in
  *is* the class the table names, so every run rebuilds and extends the map — 685 entries with no
  ambiguity on this tree), with the hand-checked `class-map.tsv` taking priority;
* drops the ZKM tag string and the two key arguments, then emits `Owner.member(args…)` for statics
  and `receiver.member(args…)` for instance members;
* skips calls whose resolution lands back inside the calling class — those are the ZKM decryptor
  itself and belong to the string pass above;
* refuses a rewrite unless the member name is ASCII **and** the member is actually declared in the
  mapped class, so nothing is invented;
* removes the selector casts (`(Object)x`, `(int)n`) the obfuscator used to pick a helper overload,
  keeping any cast that still narrows or matches the declared parameter type.

Current result on this tree (three convergent passes):

| | count |
|---|---|
| phantom calls carrying key arguments | ~15,600 |
| rewritten to real members | 1,947 |
| still unresolved: key missing from the table | 2,496 |
| still unresolved: decryptor self-call (string pass) | 4,696 |
| still unresolved: member name still obfuscated | 921 (674 usable + 247 unmapped class) |
| still unresolved: target class not in the class map | 3,336 (331 classes) |
| still unresolved: resolution contradicts the call site | 621 |
| still unresolved: member not declared in the target | 12 |

What is left is structural, not cosmetic. 406 jar sites sit in classes that still cannot be loaded:
four need Minecraft's client classes initialised (impossible outside the game) and three reference
further absent types. 505 sites have a key slot the prologue never writes. 8,035 sites name a member
the table has no entry for even after the donor pass. The obfuscated member names need the same
treatment the *classes* got: a rename map keyed off the original jar's declarations.

### Obfuscated member names: the rename-map seed

```bash
python tools/decrypt/report_obfuscated_members.py   # writes tmp/obfuscated-members.tsv
                                                    #   and pipeline/OBFUSCATED-MEMBERS.md
```

ZKM kept signatures and declaring classes readable and mangled only the member identifiers, so a
key can name the member precisely and still not spell it. The report groups those sites by declaring
class, with the resolved signature and the call-site descriptor, which is what a rename map needs.

It only lists rows whose descriptor **agrees with the call site**: the `invokedynamic` descriptor
after stripping the two trailing `long` keys is the member's own signature, so a field answer for a
`(Ljava/lang/Object;JJ)V` call cannot be that call's target. That check matters — the field table
sometimes answers a *method* key, and the resolver's `fits()` compares only the argument count plus
field/instance, so the rewrite path has to reject it. On this tree:

| bucket | sites |
|---|---:|
| obfuscated name, descriptor agrees — the rename-map seed | 674 |
| obfuscated name, resolution contradicts the call site | 477 |
| contradicts the call site, name already readable | 144 |

The 621 contradicted sites are wrong lookups, not naming gaps. `resolve_members.py` rejects them
with the same `agrees()` test before the name, class and declaration guards, and reports the count
as `resolution contradicts the call site`; the report above imports that function rather than
keeping a copy.

Today that gate changes nothing visible — the filtered sites were already falling to the
obfuscated-name, unmapped-class or not-declared guards, and the tree still rewrites one site. Its
value is that 459 of them (447 with mangled names) sit on classes that *are* mapped, so a rename
map would make those 459 eligible and rewrite each call to the wrong member.
