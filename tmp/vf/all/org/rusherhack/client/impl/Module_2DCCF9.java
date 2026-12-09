package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_2DCCF9 extends ToggleableModule {
   private boolean Ϊ;
   private final BooleanSetting ƥ;
   private final BooleanSetting ϼ;
   private final BooleanSetting Œ;
   private static final long a = C_D10D50.a(9214705280635403278L, 6843710301575485872L, MethodHandles.lookup().lookupClass()).a(186343795958769L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[71];
   private static final String[] g = new String[71];

   @Subscribe
   private void B(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_2DCCF9.a J
      // 003: ldc2_w 26890371621196
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7008300694721995713
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -7008591271737619730
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 6
      // 023: iload 4
      // 025: ifne 050
      // 028: instanceof net/minecraft/class_2848
      // 02b: ifeq 13b
      // 02e: goto 03e
      // 031: ldc2_w -7009003380438382535
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: aload 6
      // 040: goto 050
      // 043: ldc2_w -7009003380438382535
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: checkcast net/minecraft/class_151
      // 04c: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04f: athrow
      // 050: checkcast net/minecraft/class_2848
      // 053: astore 0
      // 054: aload 5
      // 056: ldc2_w -7009119197432239949
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield org/rusherhack/client/impl/Module_2DCCF9.ϼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 05f: ldc2_w -7008022197239070446
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 068: checkcast java/lang/Boolean
      // 06b: ldc2_w -7008499752325447045
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 074: iload 4
      // 076: ifne 0b7
      // 079: ifeq 13b
      // 07c: goto 08c
      // 07f: ldc2_w -7009003380438382535
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: ldc2_w -7014806812652001816
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 095: ldc2_w -7007892568092931438
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09e: ldc2_w -7008071766765471883
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual net/minecraft/class_1297.method_5799 ()Z
      // 0a7: goto 0b7
      // 0aa: ldc2_w -7009003380438382535
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: ifne 13b
      // 0ba: aload 0
      // 0bb: ldc2_w -7007673743803837573
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual net/minecraft/class_2848.method_12365 ()Lnet/minecraft/class_2848$class_2849;
      // 0c4: ldc2_w -7014649032232063283
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: getstatic net/minecraft/class_2848$class_2849.field_12981 Lnet/minecraft/class_2848$class_2849;
      // 0cd: iload 4
      // 0cf: ifne 118
      // 0d2: goto 0e2
      // 0d5: ldc2_w -7009003380438382535
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: if_acmpeq 11b
      // 0e5: goto 0f5
      // 0e8: ldc2_w -7009003380438382535
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: ldc2_w -7007673743803837573
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual net/minecraft/class_2848.method_12365 ()Lnet/minecraft/class_2848$class_2849;
      // 0ff: ldc2_w -7008415595572092624
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getstatic net/minecraft/class_2848$class_2849.field_12985 Lnet/minecraft/class_2848$class_2849;
      // 108: goto 118
      // 10b: ldc2_w -7009003380438382535
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_151
      // 114: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 117: athrow
      // 118: if_acmpne 13b
      // 11b: aload 1
      // 11c: bipush 3
      // 11d: bipush 5
      // 11e: iand
      // 11f: dup
      // 120: dup
      // 121: pop2
      // 122: ldc2_w -7008737524844454879
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 12b: goto 13b
      // 12e: ldc2_w -7009003380438382535
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: checkcast net/minecraft/class_151
      // 137: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13a: athrow
      // 13b: return
   }

   @Subscribe
   private void ě(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_2DCCF9.a J
      // 003: ldc2_w 115484905689306
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3399997683352257700
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 3399756671485696711
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_2DCCF9.ƥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 3398231509298638980
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 3398739868030940141
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifeq 06f
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w 3399502980351719855
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: return
      // 04f: aload 5
      // 051: ldc2_w 3400298668900949107
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: getfield org/rusherhack/client/impl/Module_2DCCF9.Œ Lorg/rusherhack/core/setting/BooleanSetting;
      // 05a: ldc2_w 3398231509298638980
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 063: checkcast java/lang/Boolean
      // 066: ldc2_w 3398739868030940141
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06f: iload 4
      // 071: ifeq 110
      // 074: ifeq 0ec
      // 077: goto 087
      // 07a: ldc2_w 3399502980351719855
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: ldc2_w 3400243154403234942
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 090: ldc2_w 3398115084096191236
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 099: ldc2_w 3398622863597763369
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 0a2: ldc2_w 3399290516598515016
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_1304
      // 0ab: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 0ae: ldc2_w 3399836506416113070
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getstatic net/minecraft/class_1802.field_8833 Lnet/minecraft/class_1792;
      // 0b7: ldc2_w 3398810309307151057
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_1792
      // 0c0: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 0c3: iload 4
      // 0c5: ifeq 110
      // 0c8: goto 0d8
      // 0cb: ldc2_w 3399502980351719855
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: ifeq 0ec
      // 0db: goto 0eb
      // 0de: ldc2_w 3399502980351719855
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: return
      // 0ec: ldc2_w 3400243154403234942
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f5: ldc2_w 3400586467382316272
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0fe: ldc2_w 3400670982709103810
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: getfield net/minecraft/class_315.field_1886 Lnet/minecraft/class_304;
      // 107: ldc2_w 3400083365558511648
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 110: iload 4
      // 112: ifeq 1c2
      // 115: ifeq 1b8
      // 118: goto 128
      // 11b: ldc2_w 3399502980351719855
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: ldc2_w 3400243154403234942
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 131: ldc2_w 3399130564426600429
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 13a: iload 4
      // 13c: ifeq 184
      // 13f: goto 14f
      // 142: ldc2_w 3399502980351719855
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: ifnull 1b8
      // 152: goto 162
      // 155: ldc2_w 3399502980351719855
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: ldc2_w 3400243154403234942
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16b: ldc2_w 3399130564426600429
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 174: goto 184
      // 177: ldc2_w 3399502980351719855
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: ldc2_w 3400053680983817802
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 18d: ldc2_w 3400164273528781736
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 196: ldc2_w 3399916371096689659
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 19f: iload 4
      // 1a1: ifeq 1c2
      // 1a4: ifeq 1b8
      // 1a7: goto 1b7
      // 1aa: ldc2_w 3399502980351719855
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: checkcast net/minecraft/class_151
      // 1b3: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b6: athrow
      // 1b7: return
      // 1b8: aload 1
      // 1b9: ldc2_w 3398971449589030511
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.isOnGround ()Z
      // 1c2: istore 0
      // 1c3: aload 5
      // 1c5: iload 4
      // 1c7: ifeq 251
      // 1ca: ldc2_w 3400554921694614174
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/Module_2DCCF9.Ϊ Z
      // 1d3: ifeq 24f
      // 1d6: goto 1e6
      // 1d9: ldc2_w 3399502980351719855
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: checkcast net/minecraft/class_151
      // 1e2: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e5: athrow
      // 1e6: iload 0
      // 1e7: iload 4
      // 1e9: ifeq 22c
      // 1ec: goto 1fc
      // 1ef: ldc2_w 3399502980351719855
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: checkcast net/minecraft/class_151
      // 1f8: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fb: athrow
      // 1fc: ifeq 24f
      // 1ff: goto 20f
      // 202: ldc2_w 3399502980351719855
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: checkcast net/minecraft/class_151
      // 20b: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20e: athrow
      // 20f: ldc2_w 3399633514174156883
      // 212: lload 2
      // 213: pop2
      // 214: pop2
      // 215: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 218: ldc_w 3.0
      // 21b: fcmpg
      // 21c: goto 22c
      // 21f: ldc2_w 3399502980351719855
      // 222: lload 2
      // 223: pop2
      // 224: pop2
      // 225: checkcast net/minecraft/class_151
      // 228: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22b: athrow
      // 22c: ifge 24f
      // 22f: aload 1
      // 230: bipush 3
      // 231: bipush 3
      // 232: ixor
      // 233: bipush 1
      // 234: dup
      // 235: pop2
      // 236: ldc2_w 3400724630371672892
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setOnGround (Z)V
      // 23f: goto 24f
      // 242: ldc2_w 3399502980351719855
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: checkcast net/minecraft/class_151
      // 24b: invokestatic org/rusherhack/client/impl/Module_2DCCF9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24e: athrow
      // 24f: aload 5
      // 251: iload 0
      // 252: ldc2_w 3400554921694614174
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: putfield org/rusherhack/client/impl/Module_2DCCF9.Ϊ Z
      // 25b: return
   }

   public Module_2DCCF9() {
      long var1 = a ^ 69175221483803L;
      int var10003 = 5 >> 3;
      short var10007 = 8318;
      long var10008 = 5892866810029067447L ^ var1;
      short var14 = 1313;
      long var10009 = 252485586762263019L ^ var1;
      String var15 = C_1F2043.ӭ("Reduces hunger loss");
      var10009 = 498347111095969364L;
      super("AntiHunger", var15, ModuleCategory.MISC);
      short var22 = 17907;
      long var10010 = 7648113575118645563L ^ var1;
      var10010 = 499125137842018199L;
      int var28 = 3 >> 2;
      boolean var10012 = true;
      long var10011 = 499733354887689271L;
      this.Œ = new BooleanSetting("ElytraCheck", Boolean.valueOf((boolean)var28));
      short var16 = 20193;
      var10009 = 3850778699407696431L ^ var1;
      var10009 = 497981709229341279L;
      String var17 = C_1F2043.ӭ("<enc:7fa9b7f4>");
      int var25 = 4 ^ 5;
      int var31 = 4 ^ 5;
      var10010 = 499733354887689271L;
      this.ƥ = new BooleanSetting(var17, Boolean.valueOf((boolean)var25));
      var10007 = 16695;
      var10008 = 9158925862195736060L ^ var1;
      var10008 = 499125137842018199L;
      int var20 = 5 >> 2;
      int var30 = 5 >> 2;
      var10009 = 499733354887689271L;
      this.ϼ = new BooleanSetting("Sprint", Boolean.valueOf((boolean)var20));
      int var10005 = 1;
      long var10004 = 500010941142235999L;
      this.Ϊ = (boolean)var10003;
      int var3 = 1;
      Setting[] var10001 = new Setting[3];
      var3 = (boolean)1;
      var3 = 5 >> 3;
      var10005 = (boolean)1;
      long var8 = 500214559094879666L;
      var10001[var3] = this.Œ;
      var3 = 3 & 5;
      var10005 = 3 & 5;
      long var10 = 499630506433606406L;
      var10001[var3] = this.ƥ;
      boolean var11 = true;
      long var12 = 499263659388874980L;
      var10001[2] = this.ϼ;
      d<"w">(this, var10001, 498895792150889091L, var1);
   }

   static {
      b();
      long var0 = a ^ 54445389142692L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "ßê1\u0005¿Õ^1\u00939QÒvµg\u0096U¢\u001e\u0095ºfQ\u0087Pá|.hËÖ\u0084\u009aÓ\u0010éDª\n\u00ad\u0010CïK¹Õ\u0084îS¤#ñN*ÄÊß |!P\u001bË\u001dcÝz\u001f\u007f,¤c¡¥vÒ$Å\b+6\">\u000f\u001b>\u0086!¥\u0089";
      int var8 = "ßê1\u0005¿Õ^1\u00939QÒvµg\u0096U¢\u001e\u0095ºfQ\u0087Pá|.hËÖ\u0084\u009aÓ\u0010éDª\n\u00ad\u0010CïK¹Õ\u0084îS¤#ñN*ÄÊß |!P\u001bË\u001dcÝz\u001f\u007f,¤c¡¥vÒ$Å\b+6\">\u000f\u001b>\u0086!¥\u0089"
         .length();
      char var5 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[5];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "aR\u007f\u001aÀÿ\u008c%â\u0011¡5Iè\u0001Ì\fä©\u001aÚA¨Ä\u0010}aî -ò±Îâ\u001ei\u008a<\u0002Ï=";
                  var8 = "aR\u007f\u001aÀÿ\u008c%â\u0011¡5Iè\u0001Ì\fä©\u001aÚA¨Ä\u0010}aî -ò±Îâ\u001ei\u008a<\u0002Ï=".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27178;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_2DCCF9", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_2DCCF9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 30;
               case 1 -> 4;
               case 2 -> 62;
               case 3 -> 20;
               case 4 -> 60;
               case 5 -> 53;
               case 6 -> 25;
               case 7 -> 31;
               case 8 -> 14;
               case 9 -> 42;
               case 10 -> 35;
               case 11 -> 43;
               case 12 -> 37;
               case 13 -> 56;
               case 14 -> 55;
               case 15 -> 6;
               case 16 -> 7;
               case 17 -> 1;
               case 18 -> 24;
               case 19 -> 63;
               case 20 -> 51;
               case 21 -> 15;
               case 22 -> 22;
               case 23 -> 26;
               case 24 -> 9;
               case 25 -> 12;
               case 26 -> 11;
               case 27 -> 19;
               case 28 -> 38;
               case 29 -> 54;
               case 30 -> 34;
               case 31 -> 18;
               case 32 -> 3;
               case 33 -> 45;
               case 34 -> 28;
               case 35 -> 2;
               case 36 -> 47;
               case 37 -> 46;
               case 38 -> 23;
               case 39 -> 41;
               case 40 -> 58;
               case 41 -> 52;
               case 42 -> 39;
               case 43 -> 17;
               case 44 -> 5;
               case 45 -> 27;
               case 46 -> 8;
               case 47 -> 0;
               case 48 -> 50;
               case 49 -> 36;
               case 50 -> 21;
               case 51 -> 33;
               case 52 -> 10;
               case 53 -> 44;
               case 54 -> 61;
               case 55 -> 29;
               case 56 -> 40;
               case 57 -> 16;
               case 58 -> 32;
               case 59 -> 49;
               case 60 -> 57;
               case 61 -> 59;
               case 62 -> 13;
               default -> 48;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "+GoRNJ+Gx\u000eBE1\fx\u0010BP6},H\u0015";
      f[1] = "]XHX{k]X_\u0004wdG\u0013_\u001awq@b\rE&6";
      f[2] = "8zB\u0018!w8zUD-x\"1UZ-m%@\u0007\u0001u'";
      f[3] = "k!?I\b?w;=\u0015\u0012+g8v\u0004\u0016#a=,I\u0013't?v̛";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "('(MW)('?\u0011[&2l?\u000f[35\u001dnP\u0003";
      f[6] = "B;-\u00145HB;:H9GXp:V9R_\u0001k\ta\u0005O28I+~\u001eji";
      f[7] = "x\u0011I\u0011M\u0013x\u0011^MA\u001cbZ^SA\te+\u000e\u000f\u0014";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "8QLBD\u00068Q[\u001eH\t\"\u001a[\u0000H\u001c%k\u000b]\u0019";
      f[10] = "Qv04J\"Ml2hP6]oyyW%[*$\u007fL#Wj04k2Jp>t_";
      f[11] = ")\u0016j#Hf\"\u0019{l)h)\u0012\u007f6";
      f[12] = "\u0003os\u0014\u0011\f\u001fuqH\u000b\u0018\u000fv:Y\u000f\u0010\ts`\u0014\n\u0014\u001cq:Ɇ";
      f[13] = "n9aK\u001b\br#c\u0017\u0001\u001cb (\u0006\u0006\u000fdeu\u0000\u001d\th%aK+\u0012n'c\u0004\u0007.d?r\f\u0007\u001a";
      f[14] = "?W\u0000\u0004f\u001f?W\u0017Xj\u0010%\u001c\u0017Fj\u0005\"mE\u0012;D";
      f[15] = "\u0001R\u0003k_A\u0001R\u00147SN\u001b\u0019\u0014)S[\u001chFr\u000b\u001a";
      f[16] = "\u00196,<a)\u0005,.`{=\u0015/eq\u007f5\u0013*?<r,\u001fj.dv2\u00027eb\u007f=\u000f!9<V*\u0013*?B\u007f=\u000f!9Gc8\u00170.";
      f[17] = "`Ad;\f\u0003`Asg\u0000\fz\nsy\u0000\u0019}{#$T";
      f[18] = "'v\u000e]~~,y\u001f\u0012\u0012}\"{\u001d]>";
      f[19] = ";$\u000bL6S;$\u001c\u0010:\\!o\u001c\u000e:I&\u001eNWj";
      f[20] = void.class;
      g[20] = "java/lang/Void";
      f[21] = "PF.6%tL\\,j?`\\_g{;hZZ=66qV\u001a<l>mL\u001a\u0019t6xZF\u001cl>mL";
      f[22] = float.class;
      g[22] = "java/lang/Float";
      f[23] = "V?X6\f*J%Zj\u0016>Z&\u0011{\u00126\\#K6\u001f/Pcxt\u0011=X!L";
      f[24] = "\u001do_wkB\u0001u]+qV\u0011v\u0016:u^\u0017sLwpZ\u0002q\u0016+|Y\u0016xJwĀ";
      f[25] = ";\u001cxJ~g0\u0013i\u0005\u0003\u007f#\u0014`L";
      f[26] = ">8\u0015jQ#\"\"\u00176K72!\\'O?4$\u0006jB&8d\u0014!B\"$8\u0017jN95?\u001e!\r\u001b>.\u0007(F\u00150>\u0017#L$(";
      f[27] = "hh2\u0007\u0000Gtr0[\u001aSdq{J\u001e[bt!\u0007\u0013Bn43L\u0013Frh0\u0007\u001f]co9L\\\u007fh~ E\u0017";
      f[28] = "e85M\brL\u0001)W\n.V\u00159TA?Q\u0006?\u0011\u001c9J\u00003Q\brm\u0011.K\u00062YO";
      f[29] = "\u000f\u0004nn\u0002k\u0013\u001el2\u0018\u007f\u0003\u001d'#\u001fl\u0005Xj/\u001ds\u0001\u0018mn\u0000l\u000f\u0015l3\u0003w\u000e\u0011'\u0003\u001fs\r\u0017g$ l\u000f\u0015l3\u0003w\u000e\u0011Z)\u001eu";
      f[30] = "$oF@B5$oQ\u001cN:>$Q\u0002N/9U\u0000V\u001bd";
      f[31] = "\u0015\u0018.\\\u0011b\u0015\u00189\u0000\u001dm\u000fS9\u001e\u001dx\b\"hJH3_\u001e6\u0013\u000fx$ObFE";
      f[32] = "\u001c\u001dQ/cf\u0000\u0007Ssyr\u0010\u0004\u0018b}z\u0016\u0001B/pc\u001aASwt}\u0007\u001c\u0018otg\u0004\u0000Dj?V\u0005\nXuAr\u0010\u0004Su";
      f[33] = "VK\\nalVKK2mcL\u0000K,mvKq\u001au53";
      f[34] = "d#l1^Cx9nmDWh:%|CDn\u007fniIX\u007f\u007f\u007ff\\S%\u0014}zBBH0e|IZg0isI";
      f[35] = "\u000bNj;\u001ah\u0014\n&!bv\u0005N:,\u000eDQ\bau_\u0013\fQ9%\tp\u0005Lc b";
      f[36] = "T8M6Z@\u0005>\u0006WXAG&\u0010;j\u0011\u0004wFW\u0003\u0016U|I%[FE4w";
      f[37] = "\u001f{4AQM\u0011s<Fkӄpc1KS_\u0014<-\u0016Q!\u0010`1\u0010\u0015EO|l\u0012k";
      f[38] = "\nt?[\u0015\u001dIk7T|\u0017Ub#H+@\u000b5{$\u0013\u0007\u000en HB\u0001E";
      f[39] = "\u001d\u0002\u00103\u0006l[F\u0019|=|OCvdYnO?\u0017t^qS\u0002Fd\u0004i\"";
      f[40] = "Ss\f\u0002d\u0001M T\b\u000b;sDz8j\u0012\u000f%^GtAW/";
      f[41] = "Z\u001dy\u0004\u0004\u0004S\u0000#\u0001o\t_\u0013~\u00068^\u0004O*Wo\u0003]\u001dt\u0001\f\n@Gq";
      f[42] = "2\u001ap\u0004iy)\u0015'\u0006U #7x%/&%\u0016rjk{6J \u00183+&\u0002\u001e";
      f[43] = "fEia\u0014\u0006-\u001c}nsƦ\\\u0018-3\r\u001d?\\i'\u001fv";
      f[44] = "s\u001b<pkZq\u000b\"p\rQ{\n\u0004rf]{\n\\}4\u000fg\u000fb&tOmv";
      f[45] = "E-Q\u0004E9\r'\r^z4\u001dz\b\t-dE(PeC`AvS\u0006\u000bj\u001d,";
      f[46] = "36/^&B(0qR\u0018A?/rZqM\u0006!rJu+frx\r&Y>\"hE\u0018";
      f[47] = "o!28\u007f7.?|v\u0016>;>l z\fm{1x*[?<t-,!j=v+\u0016el,6yd=<<~G";
      f[48] = "k\u0012R1\u001f9{\u0014J9g8g\u0007P'\u001b/p3\\ \u001b#l\u0007J\\\u0004{m\u0003A-\t<e\u001a11_sh\u0013^=\\/eh";
      f[49] = "\u0014p\u000f2s\tH|\n}\u0016\u001e$}Q<v\u0019Zk\t&)wHvJ x\t^.P\u007f\u0016";
      f[50] = "C9\u001b$c\u0016\u001a8\u0004\"Y\u0011H>4w?\u0001H&\u001bs5j\u001bx\u0011$g\u0018C(\u0001lY\u0007\u001ds\u001de6\u000b\u001e/\u0010\u001e";
      f[51] = "\nz,R8#\u000bet\u000fU6\n\u007f[V1=+bnC<?\fn\u0015Q?\"\u0003m~\u0005?h\u0016\u0003";
      f[52] = "r_\u00181BB1@\u0010>+H-I\u0004\"|\u001fs\u001a]N\u0010B#J] K\u001dwV";
      f[53] = "\u001fBssr,DCyn\u0002{|\u001eui:)\u0018Ai48W\u001c\u001du2|3C\u0001(0\u0002";
      f[54] = "\u0002?y\"\t_S92C\u000b^\u0011!$/9\rTxsCW\tP | \u001f\u0003\fzCz\r\r\u0012(/;\u0013C\\A";
      f[55] = "\u0000Q/_:\u0019\\]*\u0010_Γ0\u0001vJe\u0006\fT(\u0016c";
      f[56] = "v=\u001b\u001cM(=d\u000f\u0013*ҕL`_NT3/$\u001bZFX";
      f[57] = "w<5`?5,ca|\u0002>!$:in\fuge>9[ph06i*.;+0\u0002";
      f[58] = "=\"\u007f.5tz|f\u007fR m?b&>\u00129\u007f9}R{:-8\u007f #j=pA";
      f[59] = "\f\u0014vk\u001b!RGmmp>QIx?'i\u000b\u001f&SL`Z\u001cw\"\u00123A\u001a";
      f[60] = "'@[JpY<F\u0005FNN%Z\u001fN\t^L\u0000XMt\u000e>X\b]<0'@[JpY<F\u0005FN";
      f[61] = "F\u000ez\u00154\"\u001a\u0002\u007fZQǱv^#\u0000k=J\u000b}\\m";
      f[62] = "\u001e:<9\u001e\u0004\fob<`\u0004\u0016ii,7ZG?6@\t\u0014\u000fn7:\\\u0015\rh";
      f[63] = "#\u001f\u0003>+@}L\u00188@\\fR\u0000b;1 V\nd1\fqFP|@\u000f%AS82WuQ\u001b\u0006";
      f[64] = ",FsKRupJv\u00047Ω\u001c\u0019pW\r5nA GE";
      f[65] = "`v'#UR#i/,<X?`;0k\u000f`<g\\W\u000ea5?lFY<a";
      f[66] = "atMw/[p#\u0010#O\u0005k!\u0016#\u0018R:|LOr\nw#\u0015~5Tnr";
      f[67] = "\u0011\u0002~\u007fS\\\n\r)}o\u001f\u0016\u0014Ww \u001e\u001c\u0015v}oZA\u0006*/\u001d\u0002\u0011\u0016b\u0011\u0002\\J\nk~\u000e_\u0016\u0007\u0010";
      f[68] = "N;\u0019#WDZa\u001a%6JJ\u000bG%NPHo\u0004:F_";
      f[69] = "\u00131\\/61O=Y`Sĕ#a\u0005:i.\u001f4[fo";
      f[70] = "1bo\u0004O-8\u007f5\u0001$ 4lh\u0006swo0<S$*6bb\u0001G#+8g";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = D(785879261379999L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(785879261379999L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(785879261379999L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 'x' && var8 != 205 && var8 != 'R') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_2DCCF9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
