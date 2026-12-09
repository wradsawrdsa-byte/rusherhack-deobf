# Members blocked only by their obfuscated name

Every phantom call below has a resolved key whose **descriptor agrees with the
call site** and whose declaring class is mapped to a source file. The only
missing piece is a readable member name, so these are rename-map inputs
rather than resolution gaps.

| bucket | sites |
| --- | ---: |
| **obfuscated name, resolution agrees (rename-map seed)** | **674** |
| obfuscated name, but the resolution contradicts the call site | 477 |
| contradicts the call site (member name already readable) | 144 |
| no key in the member table | 2496 |
| declaring class not mapped to a source file | 3336 |
| obfuscated name *and* unmapped class | 247 |
| ZKM decryptor self-calls (string pass owns these) | 4869 |
| ready to rewrite now | 29 |

674 sites across 103 declaring classes and 219 distinct members.

The rows above account for 12272 of the 12272 phantom sites the tree still contains, so no site is left unattributed.

## Heaviest declaring classes

| declaring class | source class | members | sites |
| --- | --- | ---: | ---: |
| `org.rusherhack.client.\u045f` | `RusherhackImpl49` | 17 | 110 |
| `org.rusherhack.core.setting.Setting` | `Setting` | 3 | 69 |
| `org.rusherhack.client.impl.\u037c` | `RusherhackImpl33` | 3 | 29 |
| `org.rusherhack.client.\u0446` | `GlobalsImpl11` | 6 | 23 |
| `org.rusherhack.client.impl.render.\u026d` | `RenderImpl7` | 5 | 20 |
| `org.rusherhack.client.impl.\u025c` | `JsonConfigurationImpl2` | 1 | 20 |
| `org.rusherhack.client.impl.\u0280` | `JsonConfigurationImpl` | 1 | 20 |
| `org.rusherhack.client.impl.\u00c1` | `RusherhackImpl26` | 1 | 19 |
| `org.rusherhack.client.impl.\u0190` | `FastBreak` | 1 | 18 |
| `org.rusherhack.client.impl.\u0388` | `RusherhackImpl31` | 13 | 16 |
| `org.rusherhack.client.impl.\u03d3` | `ResizeableWindowImpl3` | 5 | 16 |
| `org.rusherhack.client.impl.\u017c` | `RusherhackImpl25` | 2 | 14 |
| `org.rusherhack.client.\u021b` | `AutoCloseableImpl` | 8 | 14 |
| `org.rusherhack.client.impl.render.\u039f` | `Render$20` | 3 | 13 |
| `org.rusherhack.client.impl.render.\u0119` | `RenderImpl4` | 1 | 12 |
| `org.rusherhack.client.impl.\u0259` | `Rusherhack$6` | 2 | 12 |
| `org.rusherhack.client.impl.\u0425` | `ResizeableHudElementImpl3` | 2 | 11 |
| `org.rusherhack.client.impl.render.\u021a` | `FontRendererImpl` | 3 | 10 |
| `org.rusherhack.client.\u03c4` | `RusherhackImpl15` | 2 | 10 |
| `org.rusherhack.client.impl.\u0281` | `FeatureManagerImpl` | 3 | 9 |
| `org.rusherhack.client.impl.\u03ca` | `Rusherhack$131` | 4 | 9 |
| `org.rusherhack.client.impl.\u0400` | `AutoSorter` | 1 | 9 |
| `org.rusherhack.client.impl.\u015d` | `PanelItemBaseImpl` | 3 | 8 |
| `org.rusherhack.client.impl.\u0170` | `ElytraFly` | 3 | 8 |
| `org.rusherhack.client.impl.render.\u0521` | `RenderImpl3` | 2 | 7 |
| `org.rusherhack.client.impl.\u0370` | `Search` | 2 | 7 |
| `org.rusherhack.client.impl.\u04ed` | `ExtraTooltips` | 2 | 7 |
| `org.rusherhack.client.api.utils.ItemUtils` | `ItemUtils` | 1 | 6 |
| `org.rusherhack.client.impl.\u00f0` | `PanelBaseImpl` | 4 | 6 |
| `org.rusherhack.client.impl.\u010e` | `ListHudElementImpl4` | 2 | 5 |
| `org.rusherhack.client.impl.\u04f8` | `CommandManagerImpl` | 3 | 5 |
| `org.rusherhack.client.impl.\u0548` | `WindowHandlerBaseImpl` | 3 | 5 |
| `org.rusherhack.client.api.ui.ElementHandlerBase` | `ElementHandlerBase` | 2 | 4 |
| `org.rusherhack.client.impl.\u0166` | `Colors` | 4 | 4 |
| `org.rusherhack.client.impl.\u04f2` | `ScaledElementBaseImpl` | 4 | 4 |
| `org.rusherhack.client.\u03b3` | `GlobalsImpl6` | 2 | 4 |
| `org.rusherhack.client.api.ui.window.view.WindowView` | `WindowView` | 2 | 3 |
| `org.rusherhack.client.impl.a` | `BowAimbot` | 2 | 3 |
| `org.rusherhack.client.impl.k` | `RusherhackImpl52` | 3 | 3 |
| `org.rusherhack.client.impl.\u0100` | `BindManagerBaseImpl` | 2 | 3 |

## Rename-map seed

One row per (declaring class, member). `signature` is the resolved member
signature, `site_desc` is the `invokedynamic` descriptor that produced it --
the two agree by construction here -- `keys` counts the wire keys that point
at that member, and `callers` counts the source files that call it. The same
rows are in `tmp/obfuscated-members.tsv`.

| declaring class | member | kind | signature | static | sites | keys | callers |
| --- | --- | --- | --- | --- | ---: | ---: | ---: |
| `org.rusherhack.client.\u045f` | `\u0524` | F | `org.rusherhack.core.logging.Logger` | static | 26 | 63 | 16 |
| `org.rusherhack.core.setting.Setting` | `\u01ec` | M | `void(boolean)` | static | 25 | 128 | 25 |
| `org.rusherhack.core.setting.Setting` | `\u03d3` | M | `boolean()` | static | 25 | 126 | 23 |
| `org.rusherhack.client.impl.\u025c` | `\u0401` | M | `boolean(org.rusherhack.core.interfaces.IReferenceable)` | instance | 20 | 11 | 9 |
| `org.rusherhack.client.impl.\u0280` | `\u0256` | M | `java.util.List()` | instance | 20 | 44 | 9 |
| `org.rusherhack.client.impl.\u00c1` | `\u04fe` | M | `java.lang.String(java.lang.String)` | static | 19 | 66 | 7 |
| `org.rusherhack.core.setting.Setting` | `\u0509` | M | `boolean()` | static | 19 | 120 | 17 |
| `org.rusherhack.client.impl.\u0190` | `\u02b0` | M | `[Ljava.lang.String;()` | static | 18 | 125 | 6 |
| `org.rusherhack.client.\u045f` | `\u054e` | F | `org.rusherhack.core.event.EventBus` | static | 18 | 137 | 10 |
| `org.rusherhack.client.\u045f` | `\u0194` | M | `org.rusherhack.client.impl.\u01a8()` | instance | 17 | 17 | 12 |
| `org.rusherhack.client.impl.\u037c` | `\u01d8` | M | `int()` | static | 16 | 82 | 4 |
| `org.rusherhack.client.\u045f` | `\u0537` | M | `org.rusherhack.client.impl.\u04a0()` | instance | 14 | 75 | 11 |
| `org.rusherhack.client.impl.\u017c` | `\u0121` | M | `java.lang.String(java.lang.String)` | static | 13 | 67 | 5 |
| `org.rusherhack.client.impl.render.\u0119` | `\u04ed` | M | `java.lang.String(java.lang.String)` | static | 12 | 66 | 4 |
| `org.rusherhack.client.impl.\u037c` | `\u04c5` | M | `int()` | static | 12 | 87 | 7 |
| `org.rusherhack.client.impl.render.\u039f` | `\u021c` | M | `[Ljava.lang.String;()` | static | 11 | 14 | 2 |
| `org.rusherhack.client.impl.\u0259` | `\u028b` | M | `[Lorg.rusherhack.core.setting.Setting;()` | static | 11 | 75 | 7 |
| `org.rusherhack.client.impl.\u0425` | `\u028a` | M | `[Lorg.rusherhack.core.setting.Setting;()` | static | 10 | 48 | 10 |
| `org.rusherhack.client.\u0446` | `\u054e` | M | `int()` | static | 10 | 38 | 3 |
| `org.rusherhack.client.impl.\u0400` | `\u01d1` | M | `java.lang.String()` | static | 9 | 26 | 1 |
| `org.rusherhack.client.\u03c4` | `\u02e4` | M | `java.lang.String(java.lang.String)` | static | 9 | 54 | 7 |
| `org.rusherhack.client.\u0446` | `\u0132` | M | `int()` | static | 9 | 21 | 3 |
| `org.rusherhack.client.impl.render.\u021a` | `\u046d` | M | `[Ljava.lang.String;()` | static | 8 | 45 | 3 |
| `org.rusherhack.client.impl.render.\u026d` | `\u022d` | M | `java.lang.String(java.lang.String)` | static | 8 | 39 | 3 |
| `org.rusherhack.client.api.utils.ItemUtils` | `\u04af` | M | `java.lang.String()` | static | 6 | 55 | 2 |
| `org.rusherhack.client.impl.render.\u0521` | `\u01e4` | M | `java.lang.String(java.lang.String)` | static | 6 | 54 | 3 |
| `org.rusherhack.client.impl.\u0281` | `\u01f6` | M | `void(java.lang.String,boolean)` | instance | 6 | 6 | 4 |
| `org.rusherhack.client.impl.\u0370` | `\u0547` | M | `java.lang.String()` | static | 6 | 150 | 3 |
| `org.rusherhack.client.impl.\u04ed` | `\u016a` | F | `boolean` | instance | 6 | 5 | 2 |
| `org.rusherhack.client.impl.\u015d` | `\u00fc` | M | `double()` | instance | 5 | 10 | 3 |
| `org.rusherhack.client.impl.\u0170` | `\u00c3` | M | `[Lorg.rusherhack.core.setting.Setting;()` | static | 5 | 157 | 1 |
| `org.rusherhack.client.impl.\u03ca` | `\u0542` | M | `[Ljava.lang.String;()` | static | 5 | 6 | 3 |
| `org.rusherhack.client.impl.\u03d3` | `\u01dd` | M | `org.rusherhack.client.api.ui.window.view.RichTextView()` | instance | 5 | 6 | 2 |
| `org.rusherhack.client.impl.\u03d3` | `\u03a3` | M | `boolean()` | static | 5 | 20 | 5 |
| `org.rusherhack.client.\u045f` | `\u0234` | M | `org.rusherhack.client.\u0139()` | instance | 5 | 12 | 3 |
| `org.rusherhack.client.\u045f` | `\u04e1` | M | `org.rusherhack.client.impl.\u0100()` | instance | 5 | 23 | 5 |
| `org.rusherhack.client.\u045f` | `\u0556` | M | `org.rusherhack.client.impl.\u02ab()` | instance | 5 | 7 | 4 |
| `org.rusherhack.client.impl.\u03d3` | `\u01b9` | F | `org.rusherhack.client.impl.\u03d3` | static | 4 | 9 | 1 |
| `org.rusherhack.client.\u045f` | `\u01b3` | F | `boolean` | static | 4 | 16 | 1 |
| `org.rusherhack.client.api.ui.ElementHandlerBase` | `\u00c8` | M | `[Ljava.lang.String;()` | static | 3 | 6 | 2 |
| `org.rusherhack.client.impl.render.\u026d` | `\u017b` | M | `void()` | instance | 3 | 8 | 3 |
| `org.rusherhack.client.impl.render.\u026d` | `\u02ad` | M | `void(float,float,float,float)` | instance | 3 | 8 | 3 |
| `org.rusherhack.client.impl.render.\u026d` | `\u04d1` | M | `void()` | instance | 3 | 7 | 3 |
| `org.rusherhack.client.impl.render.\u026d` | `\u0534` | M | `void(int)` | instance | 3 | 7 | 3 |
| `org.rusherhack.client.impl.\u00f0` | `\u025d` | M | `[Ljava.lang.String;()` | static | 3 | 33 | 1 |
| `org.rusherhack.client.impl.\u010e` | `\u051e` | M | `boolean()` | static | 3 | 19 | 2 |
| `org.rusherhack.client.impl.\u023f` | `\u0463` | F | `org.rusherhack.client.impl.\u023f` | static | 3 | 31 | 2 |
| `org.rusherhack.client.impl.\u0388` | `\u017d` | M | `java.lang.String()` | instance | 3 | 5 | 1 |
| `org.rusherhack.client.impl.\u0444` | `\u0228` | M | `void([Lorg.rusherhack.core.setting.Setting;)` | instance | 3 | 3 | 3 |
| `org.rusherhack.client.impl.\u04f8` | `\u01b4` | M | `org.rusherhack.client.api.events.internal.EventCommand(java.lang.String,boolean)` | instance | 3 | 3 | 3 |
| `org.rusherhack.client.\u021b` | `\u0455` | F | `net.minecraft.class_1043` | instance | 3 | 6 | 1 |
| `org.rusherhack.client.\u045f` | `\u0119` | M | `org.rusherhack.client.impl.\u01f1()` | instance | 3 | 15 | 1 |
| `org.rusherhack.client.\u045f` | `\u0410` | M | `org.rusherhack.client.impl.\u0154()` | instance | 3 | 8 | 2 |
| `org.rusherhack.client.\u045f` | `\u04d6` | M | `org.rusherhack.client.impl.\u01bc()` | instance | 3 | 21 | 3 |
| `org.rusherhack.client.api.feature.hud.ListHudElement` | `\u051d` | F | `double` | instance | 2 | 6 | 1 |
| `org.rusherhack.client.api.ui.window.view.WindowView` | `\u0164` | M | `boolean()` | static | 2 | 11 | 2 |
| `org.rusherhack.client.impl.a` | `\u0168` | F | `org.rusherhack.client.impl.a` | static | 2 | 3 | 1 |
| `org.rusherhack.client.impl.\u0100` | `\u0456` | M | `[Lorg.rusherhack.core.setting.Setting;()` | static | 2 | 7 | 2 |
| `org.rusherhack.client.impl.\u010e` | `\u0218` | M | `boolean()` | static | 2 | 12 | 2 |
| `org.rusherhack.client.impl.\u015d` | `\u01ae` | M | `double()` | instance | 2 | 8 | 2 |
| `org.rusherhack.client.impl.\u0170` | `\u01a9` | F | `int` | instance | 2 | 13 | 2 |
| `org.rusherhack.client.impl.\u017f` | `\u0547` | M | `void(net.minecraft.class_2248,int)` | instance | 2 | 2 | 2 |
| `org.rusherhack.client.impl.\u01ad` | `\u028e` | M | `boolean()` | instance | 2 | 15 | 2 |
| `org.rusherhack.client.impl.\u01fa` | `\u026b` | M | `void(net.minecraft.class_332,double,double)` | instance | 2 | 2 | 2 |
| `org.rusherhack.client.impl.\u0263` | `\u0159` | F | `net.minecraft.class_2960` | static | 2 | 4 | 2 |
| `org.rusherhack.client.impl.\u0281` | `\u024e` | M | `org.rusherhack.core.feature.IFeature(java.lang.Class)` | instance | 2 | 4 | 2 |
| `org.rusherhack.client.impl.\u0388` | `\u0123` | M | `java.lang.String()` | instance | 2 | 2 | 1 |
| `org.rusherhack.client.impl.\u03ca` | `\u025a` | F | `net.minecraft.class_2248` | instance | 2 | 4 | 1 |
| `org.rusherhack.client.impl.\u03ce` | `\u0125` | M | `[Ljava.lang.String;()` | static | 2 | 8 | 1 |
| `org.rusherhack.client.impl.\u0432` | `\u0532` | M | `java.lang.String(net.minecraft.class_2596,boolean)` | static | 2 | 3 | 1 |
| `org.rusherhack.client.impl.\u04de` | `\u03f7` | M | `[Ljava.lang.String;()` | static | 2 | 40 | 2 |
| `org.rusherhack.client.impl.\u0548` | `\u00df` | F | `org.rusherhack.client.api.ui.window.view.ListView$Column` | instance | 2 | 4 | 1 |
| `org.rusherhack.client.impl.\u0548` | `\u03e3` | F | `java.util.List` | instance | 2 | 5 | 1 |
| `org.rusherhack.client.impl.\u0582` | `\u0477` | F | `net.minecraft.class_243` | instance | 2 | 4 | 1 |
| `org.rusherhack.client.\u021b` | `\u0438` | M | `net.minecraft.class_2960()` | instance | 2 | 4 | 2 |
| `org.rusherhack.client.\u021b` | `\u04dd` | M | `int()` | instance | 2 | 2 | 1 |
| `org.rusherhack.client.\u021b` | `\u0500` | M | `int()` | instance | 2 | 2 | 1 |
| `org.rusherhack.client.\u021b` | `\u0511` | M | `net.minecraft.class_1043()` | instance | 2 | 4 | 1 |
| `org.rusherhack.client.\u03b3` | `\u0109` | M | `boolean(net.minecraft.class_2338)` | static | 2 | 5 | 1 |
| `org.rusherhack.client.\u03b3` | `\u0492` | M | `boolean(net.minecraft.class_2338)` | static | 2 | 4 | 2 |
| `org.rusherhack.client.\u045f` | `\u02ac` | M | `org.rusherhack.client.impl.\u00fb()` | instance | 2 | 34 | 1 |
| `org.rusherhack.client.api.config.JsonConfiguration` | `\u027a` | M | `int()` | static | 1 | 1 | 1 |
| `org.rusherhack.client.api.config.JsonConfiguration` | `\u0473` | M | `int()` | static | 1 | 1 | 1 |
| `org.rusherhack.client.api.events.client.input.EventMouse` | `\u0171` | M | `void([I)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.events.render.EventRender` | `\u047f` | M | `void([I)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.events.world.EventEntity` | `\u0186` | M | `void([I)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.feature.hud.HudElement` | `\u024f` | M | `void([I)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.feature.hud.HudElement` | `\u039b` | F | `double` | instance | 1 | 16 | 1 |
| `org.rusherhack.client.api.feature.module.Module` | `\u03e6` | M | `[Lorg.rusherhack.core.setting.Setting;()` | static | 1 | 13 | 1 |
| `org.rusherhack.client.api.feature.window.Window` | `\u01cd` | M | `void([Lorg.rusherhack.core.setting.Setting;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.setting.ColorSetting` | `\u029a` | M | `java.lang.String()` | static | 1 | 21 | 1 |
| `org.rusherhack.client.api.ui.ElementHandlerBase` | `\u0545` | M | `void([Ljava.lang.String;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.ui.theme.ThemeBase` | `\u03dd` | M | `[Lorg.rusherhack.core.setting.Setting;()` | static | 1 | 5 | 1 |
| `org.rusherhack.client.api.ui.window.content.WindowContent` | `\u03bf` | M | `void([I)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.ui.window.content.component.TextComponent` | `\u04db` | M | `void([I)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.api.ui.window.view.WindowView` | `\u027d` | M | `boolean()` | static | 1 | 11 | 1 |
| `org.rusherhack.client.impl.A` | `\u014b` | M | `boolean(net.minecraft.class_2338)` | static | 1 | 6 | 1 |
| `org.rusherhack.client.impl.A` | `\u04d1` | M | `boolean(net.minecraft.class_2338)` | static | 1 | 4 | 1 |
| `org.rusherhack.client.impl.T` | `\u01d7` | F | `java.util.List` | instance | 1 | 9 | 1 |
| `org.rusherhack.client.impl.Z` | `\u050f` | M | `int(double,double)` | instance | 1 | 5 | 1 |
| `org.rusherhack.client.impl.a` | `\u01d8` | M | `boolean()` | instance | 1 | 1 | 1 |
| `org.rusherhack.client.impl.events.game.\u00ec` | `\u0262` | M | `void([Lorg.rusherhack.core.setting.Setting;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.impl.events.game.\u013e` | `\u03e7` | M | `void([Lorg.rusherhack.core.setting.Setting;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.impl.k` | `\u00d2` | M | `void(org.rusherhack.client.impl.\u047c)` | instance | 1 | 2 | 1 |
| `org.rusherhack.client.impl.k` | `\u0129` | M | `void(boolean)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.impl.k` | `\u0400` | M | `boolean()` | static | 1 | 7 | 1 |
| `org.rusherhack.client.impl.l` | `\u01e6` | F | `int` | instance | 1 | 3 | 1 |
| `org.rusherhack.client.impl.render.\u021a` | `\u022c` | M | `void([Ljava.lang.String;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.impl.render.\u021a` | `\u0243` | M | `void(org.rusherhack.client.impl.render.\u0113,int)` | instance | 1 | 1 | 1 |
| `org.rusherhack.client.impl.render.\u039f` | `\u01ec` | M | `void([Ljava.lang.String;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.impl.render.\u039f` | `\u0231` | F | `java.lang.String` | instance | 1 | 5 | 1 |
| `org.rusherhack.client.impl.render.\u046a` | `\u04d4` | M | `void(int)` | instance | 1 | 1 | 1 |
| `org.rusherhack.client.impl.render.\u046a` | `\u04f2` | F | `int` | instance | 1 | 12 | 1 |
| `org.rusherhack.client.impl.render.\u0521` | `\u00d3` | M | `void([Ljava.lang.String;)` | static | 1 | 2 | 1 |
| `org.rusherhack.client.impl.\u00b5` | `\u015f` | F | `int` | instance | 1 | 11 | 1 |
| `org.rusherhack.client.impl.\u00f0` | `\u015a` | M | `int()` | instance | 1 | 1 | 1 |
| `org.rusherhack.client.impl.\u00f0` | `\u01bf` | M | `org.rusherhack.client.impl.\u015d()` | instance | 1 | 1 | 1 |
| `org.rusherhack.client.impl.\u00f0` | `\u04c3` | M | `boolean()` | instance | 1 | 1 | 1 |
| `org.rusherhack.client.impl.\u00fa` | `\u04d1` | F | `org.rusherhack.core.setting.NumberSetting` | static | 1 | 3 | 1 |
| `org.rusherhack.client.impl.\u0100` | `\u0209` | M | `void([Lorg.rusherhack.core.setting.Setting;)` | static | 1 | 2 | 1 |

_99 further members are in the TSV but omitted here._

## Excluded: resolutions that contradict their call site

These keys *did* answer, but with a member the call could not have invoked.
The commonest shape is a **field** answer for a call whose descriptor
returns something else -- `(Ljava/lang/Object;JJ)V` cannot read a `float`
field. Such a row is a wrong lookup rather than a naming gap, so it is kept
out of the seed until the key is resolved correctly; naming it would bake
the wrong signature into the rename map.

| declaring class | source class | members | sites |
| --- | --- | ---: | ---: |
| `org.rusherhack.client.impl.T` | `AutoCrystal` | 27 | 115 |
| `org.rusherhack.client.impl.\u0170` | `ElytraFly` | 9 | 30 |
| `org.rusherhack.client.api.feature.hud.HudElement` | `HudElement` | 5 | 29 |
| `org.rusherhack.client.impl.A` | `HoleESP` | 13 | 28 |
| `org.rusherhack.client.impl.J` | `InventoryCleaner` | 4 | 28 |
| `org.rusherhack.client.api.feature.window.Window` | `Window` | 5 | 24 |
| `org.rusherhack.client.impl.j` | `Velocity` | 9 | 24 |
| `org.rusherhack.client.impl.render.\u021a` | `FontRendererImpl` | 6 | 13 |
| `org.rusherhack.client.api.events.player.EventPlayerUpdate` | `-` | 3 | 11 |
| `org.rusherhack.client.api.feature.hud.ListHudElement` | `ListHudElement` | 5 | 11 |
| `org.rusherhack.client.\u021b` | `AutoCloseableImpl` | 4 | 10 |
| `org.rusherhack.client.impl.\u01d1` | `ESP` | 7 | 9 |
| `org.rusherhack.client.impl.q` | `-` | 1 | 8 |
| `org.rusherhack.client.impl.\u0190` | `FastBreak` | 3 | 8 |
| `org.rusherhack.client.api.feature.hud.TextHudElement` | `TextHudElement` | 2 | 7 |
| `org.rusherhack.client.api.feature.window.ResizeableWindow` | `ResizeableWindow` | 1 | 7 |
| `org.rusherhack.client.impl.render.\u012e` | `GlobalsImpl13` | 3 | 7 |
| `org.rusherhack.client.impl.\u016a` | `AutoEXP` | 2 | 7 |
| `org.rusherhack.client.impl.X` | `MainMenu` | 3 | 6 |
| `org.rusherhack.client.impl.render.\u026d` | `RenderImpl7` | 1 | 6 |

