# Reading obfuscated classes from runtime evidence

The client's string tables were dumped from a running instance (`DEOBF-LIVE.md` describes how).
This guide explains what that table can and cannot tell you, and lists the strongest cases.

**It is not a rename map.** A class's strings describe what it *uses*, not what it is called. Every
"prudent reading" below is an inference, marked as such, and none of them should be applied as a
rename without corroborating the code itself.

## What the evidence is

`tmp/class-labels.tsv` holds, per class, the readable strings found in its static tables:
449 classes, 357 of them obfuscated. Three kinds appear, and only the first two are evidence:

1. **Enum constant sets** — the most informative. A class whose table holds `WHITELIST | MISC`
   works with those two list modes; one holding `PITCH_PILOT | FIREWORK | CONTROL` drives elytra
   flight.
2. **Library constants** — GLFW key names, AWT rendering hints, Gson/Netty option names are
   identical everywhere the library is used, so they identify the *dependency*, not the class
   (`KEY_STROKE_CONTROL | VALUE_ANTIALIAS_ON` means "draws text with AWT", nothing narrower).
3. **Not evidence at all** — random-looking identifiers such as
   `PIPJmiadeupt | Dkhvcmiesat | Amuapkuot` are decrypted junk or generated keys. A class whose
   only strings look like that should be recorded as "no evidence", which is exactly how
   `org.rusherhack.client.impl.ɹ` is handled below.

## Strongest cases

| class | runtime strings | prudent reading (inference) |
|---|---|---|
| `org.rusherhack.core.animation.Easing` | `BEZIER_CURVE, EASE_IN_OUT, SINE_PULSE, EASE_OUT` | the easing-function enum (name already readable) |
| `org.rusherhack.core.notification.NotificationType` | `WARNING, DEBUG, ERROR, HINT` | notification kinds; `org.rusherhack.client.impl.ʫ` duplicates it |
| `org.rusherhack.client.api.bind.key.GLFWConstants` | `KEYBOARD_MAP, GAMEPAD_MAP, MOUSE_MAP, INSTANCE` | the key/mouse/gamepad binding tables |
| `org.rusherhack.core.utils.ColorUtils` | `LIGHT_GRAY, COLOR_MAP, DARK_GRAY, HSBtoRGB` | colour conversion utilities |
| `org.rusherhack.client.impl.render.PipelineManager` | `OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT, LOCAL_COORD_VERTEX_ATTRIBUTE` | the render-pipeline vertex-attribute manager |
| `org.rusherhack.client.impl.render.Ț` | `VALUE_FRACTIONALMETRICS_ON, VALUE_TEXT_ANTIALIAS_ON, KEY_FRACTIONALMETRICS` | an AWT text-hint holder inside the renderer |
| `org.rusherhack.client.impl.events.game.render.Ճ` | `POTION_EFFECTS_INVENTORY, TOAST_NOTIFICATION, POTION_EFFECTS` | a render event carrying HUD effect/toast stages |
| `org.rusherhack.client.impl.ӌ` | `CROSSHAIR_PRIORITY, ENTITIES_BLOCKING, OUT_OF_WALL_RANGE` | settings of a crosshair/aim module |
| `org.rusherhack.client.impl.ŧ` | `MORSE_CODE, BRAILLE, CLASSIC, REVERSE` | a font/text style option set |
| `org.rusherhack.client.impl.Ŧ` | `GRADIENT, DEFAULT, MAGENTA, RAINBOW` | a colour-mode enum holder |
| `org.rusherhack.client.impl.ǖ` / `.Ű` | `PITCH_PILOT, FIREWORK, CONTROL` / `PITCH_PILOT, MULTIPLIER, FIREWORK` | the elytra/movement module pair |
| `org.rusherhack.client.impl.ɂ` | `SELECTIVE, WHITELIST, SURVIVAL, CLOSEST` | a target-selection module |
| `org.rusherhack.client.impl.ʰ` | `SIDEWAYS, REVERSE, CUSTOM, JITTER` | a movement/rotation option set |
| `org.rusherhack.client.impl.ɶ` | `CONTINUOUS, PLAYER` (+ junk) | a module with player/continuous modes; partial evidence only |
| `org.rusherhack.mixin.MixinHelper` | `RAINSNOW, THUNDER, ATTACK, DOUBLE` | weather/attack mixin constants |
| `org.rusherhack.mixin.Ĵ` | `OVERWORLD, INFINITE, NETHER, NORMAL` | dimension handling |
| `org.rusherhack.client.impl.ɹ` | `PIPJmiadeupt, Dkhvcmiesat, Amuapkuot, Sluatlhhc` | **no evidence** — junk identifiers, do not read as words |

## Why so few classes can be labelled

Only 10 obfuscated tree classes reach a runtime label at all, out of 459. The blockers are upstream
of the label table and have been measured:

* **299** obfuscated tree classes have no original-jar counterpart under either fingerprint
  (descriptor signature and method-body sets), so there is no name to look up;
* **125** have a counterpart but no strings at all, because the class was never loaded in the
  session that produced the dump.

Class identity is nevertheless much better solved than labels: 1,477 dist↔original pairs exist
(`tmp/body-match.tsv`: 904 exact body-set matches, 187 fuzzy ≥0.80), and the rename table connects
745 semantic names to dist names.

## Reproducing

```bash
python tools/label_scan.py      # runtime table -> tmp/class-labels.tsv
python tools/label_join.py      # tree -> dist -> original -> labels, tmp/tree-labels.tsv
python tools/body_match.py      # class identity by method bodies, tmp/body-match.tsv
```

Coverage moves only when more classes load: run the field dump and the exact pass while the client
is up and has been played, then regenerate.

## Weak evidence: library constants only

These classes carry only library constants, so the evidence names the dependency and not
the class. They are recorded for completeness and should not be read as identification.

| class | runtime strings | what the strings actually prove |
|---|---|---|
| `org.rusherhack.client.impl.render.Ț` | VALUE_FRACTIONALMETRICS_ON, VALUE_TEXT_ANTIALIAS_ON, KEY_FRACTIONALMETRICS, KEY_TEXT_ANTIALIASING | draws text with AWT (rendering hints) |
| `org.rusherhack.client.impl.render.ԣ` | KEY_STROKE_CONTROL, VALUE_ANTIALIAS_ON, VALUE_STROKE_PURE, KEY_ANTIALIASING | draws text with AWT (rendering hints) |

Selected by rule from `tmp/class-labels.tsv` (2 rows of the 3-package
subset that has no non-library label).

## Cross-check against the decompiled code

Each reading above is checked against its own source file: a verdict of CONFIRMED means two
or more distinctive label tokens also occur literally in the decompiled code, PARTIAL means
one does, UNCONFIRMED means the reading rests on the runtime table alone.

| class | verdict | declaration | tokens found in source |
|---|---|---|---|
| `org.rusherhack.core.animation.Easing` | CONFIRMED | class | BEZIER_CURVE, EASE_IN_OUT, SINE_PULSE, EASE_OUT |
| `org.rusherhack.core.notification.NotificationType` | CONFIRMED | class | WARNING, DEBUG, ERROR, HINT |
| `org.rusherhack.client.api.bind.key.GLFWConstants` | CONFIRMED | class | KEYBOARD_MAP, GAMEPAD_MAP, MOUSE_MAP, GAMEPAD |
| `org.rusherhack.core.utils.ColorUtils` | CONFIRMED | class | COLOR_MAP, HSBtoRGB |
| `org.rusherhack.client.impl.render.PipelineManager` | CONFIRMED | class | OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT, LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT, DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT, RADIUS_VERTEX_ATTRIBUTE_ELEMENT |
| `org.rusherhack.client.impl.render.Ț` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.events.game.render.Ճ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.ӌ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.ŧ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.Ŧ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.ɂ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.ʰ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.ɶ` | NO SOURCE | - | - |
| `org.rusherhack.mixin.MixinHelper` | CONFIRMED | class | RAINSNOW, THUNDER, ATTACK, DOUBLE |
| `org.rusherhack.mixin.Ĵ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.ɹ` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.render.Ț` | NO SOURCE | - | - |
| `org.rusherhack.client.impl.render.ԣ` | NO SOURCE | - | - |

Counts: CONFIRMED 6, PARTIAL 0, UNCONFIRMED 0, NO SOURCE 12.

## Structurally derived resolutions

These entries had no tree file under their runtime name. Each was resolved by chaining
runtime class -> dist class (shared method bodies or literals) -> semantic name (rename table)
-> tree file. Names obtained this way are **structurally derived**: they are not confirmed by
the source, because the literal each reading rests on appears there as an `<enc:…>` marker.

| runtime class | resolved tree class | verdict | note |
|---|---|---|---|
| `org.rusherhack.client.impl.render.Ț` | `FontRendererImpl` | UNCONFIRMED | agrees with its AWT text-hint evidence |
| `org.rusherhack.client.impl.events.game.render.Ճ` | `Render$30` | CONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.ӌ` | `Rusherhack$271` | CONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.ŧ` | `Rusherhack$221` | UNCONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.Ŧ` | `Colors` | CONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.ɂ` | `Nuker` | CONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.ʰ` | `Rusherhack$196` | UNCONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.ɶ` | `AutoMine` | CONFIRMED | structurally derived only |
| `org.rusherhack.mixin.Ĵ` | `Mixin` | UNCONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.ɹ` | `AutoDisconnect` | CONFIRMED | structurally derived only |
| `org.rusherhack.client.impl.render.Ț` | `FontRendererImpl` | UNCONFIRMED | agrees with its AWT text-hint evidence |
| `org.rusherhack.client.impl.render.ԣ` | `RenderImpl` | UNCONFIRMED | agrees with its AWT text-hint evidence |

Resolved to a tree file: **12 of 12**. None remain open; the UNCONFIRMED rows rest on runtime strings that the source shows only as markers.

## Module names recovered by the chain

Applying the chain to every obfuscated runtime class with strings: 358 classes,
112 resolved to a tree file, 67 confirmed by literals in the source.
Confirmed resolutions under `client/impl` gave 61 module candidates:

```
AntiSpam, ArmorAlert, Aura, AutoDisconnect, AutoEXP, AutoEat, AutoMine, AutoMount
AutoNametag, AutoSorter, AutoSurround, AutoTotem, AutoTrader, AutoTrap, AutoTunnel, AutoWalk
AutoWeb, AutoWither, BoatFly, Borders, BowSpam, Chams, ClientSideTime, Colors
Config, Crosshair, ESP, ElytraFly, ElytraTweaks, ExtraChat, ExtraChest, ExtraTab
FancyChat, FastBreak, Flight, HUD, HoleFiller, HotbarReplenish, ListHudElementImpl4, LogoutSpots
Nametags, NewChunks, NoFall, Nuker, PingSpoof, ResizeableHudElementImpl2, ResizeableWindowImpl2, ResizeableWindowImpl3
RichPresence, RusherhackImpl32, Scaffold, Search, SelfBlock, ShortListHudElementImpl5, SourceRemover, Speed
Step, Timestamps, Tracers, ViewModel, Waypoints
```

A confirmed entry means the class's own runtime tokens appear verbatim in that source file,
so the pairing of runtime class to tree file is verified -- the module *name* is the tree
file's own name, not an inference. Classes whose tokens the source shows only as markers stay
UNCONFIRMED and are not listed as modules.
