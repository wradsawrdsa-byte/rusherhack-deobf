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
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.C_FE5CEA;
import org.rusherhack.client.impl.events.game.render.C_3B33FE;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_8EDE0D extends ToggleableModule {
   private final BooleanSetting Ă;
   private final ListSetting<class_1792> Ȍ;
   private final BooleanSetting Ո;
   private final EnumSetting<Enum_68C769> ϫ;
   private final NumberSetting<Integer> շ;
   private final EnumSetting<Enum_68C769> ǿ;
   private Enum_B10162 ͷ;
   private final ListSetting<class_1792> ɻ;
   private final ListSetting<class_1792> Ȉ;
   private final BooleanSetting Ύ;
   private final EnumSetting<Enum_B10162> Æ;
   private final C_D3C10E ê;
   private final NumberSetting<Integer> ζ;
   private final EnumSetting<Enum_68C769> ћ;
   private class_4185 х;
   private final C_D00430 Ŏ;
   private final BooleanSetting Ɯ;
   private final C_A6B25B ԣ;
   private final ListSetting<class_1792> ŗ;
   private final BooleanSetting И;
   private class_4185 կ;
   private final NumberSetting<Integer> Ӹ;
   private final ListSetting<class_1792> L;
   private class_342 ƞ;
   private final ListSetting<class_1792> ǆ;
   private final ColorSetting Ģ;
   private final ColorSetting Ī;
   private final BooleanSetting Ѡ;
   private static final long a = C_D10D50.a(6404075438534447974L, -2914461547057124385L, MethodHandles.lookup().lookupClass()).a(193982432932425L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[183];
   private static final String[] k = new String[183];

   private boolean Ҳ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 003: ldc2_w 30608647455303
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: aload 0
      // 00d: ldc2_w -5130634379964246116
      // 010: lload 2
      // 011: pop2
      // 012: pop2
      // 013: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 016: ldc2_w -5131272650586156789
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: checkcast net/minecraft/class_1792
      // 01f: invokestatic net/minecraft/class_2248.method_9503 (Lnet/minecraft/class_1792;)Lnet/minecraft/class_2248;
      // 022: instanceof net/minecraft/class_2480
      // 025: istore 5
      // 027: aload 1
      // 028: ldc2_w -5129933708984867824
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 031: ldc2_w -5118200693812799698
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 03a: ldc2_w -5120546292283541476
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 043: ldc "\u000e"
      // 045: ldc2_w -5119355260604070246
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast java/lang/String
      // 04e: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 051: ldc2_w -5117990619955775801
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast java/lang/String
      // 05a: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 05d: astore 12
      // 05f: aload 0
      // 060: ldc2_w -5117011724609980548
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual net/minecraft/class_1799.method_7954 ()Lnet/minecraft/class_2561;
      // 069: ldc2_w -5133724864181990381
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 074: ldc2_w -5120546292283541476
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 07d: astore 7
      // 07f: ldc2_w -5116373275474680617
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 088: bipush 2
      // 089: bipush 5
      // 08a: iand
      // 08b: bipush 1
      // 08c: dup
      // 08d: pop2
      // 08e: istore 8
      // 090: istore 4
      // 092: aload 12
      // 094: dup
      // 095: astore 9
      // 097: arraylength
      // 098: istore 10
      // 09a: bipush 2
      // 09b: bipush 5
      // 09c: iand
      // 09d: bipush 1
      // 09e: dup
      // 09f: pop2
      // 0a0: dup
      // 0a1: istore 11
      // 0a3: iload 10
      // 0a5: if_icmpge 159
      // 0a8: aload 9
      // 0aa: iload 11
      // 0ac: aaload
      // 0ad: astore 6
      // 0af: aload 7
      // 0b1: ldc2_w -5120546292283541476
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0ba: aload 6
      // 0bc: ldc2_w -5131023456821146240
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/CharSequence
      // 0c5: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0c8: iload 4
      // 0ca: ifne 15b
      // 0cd: iload 4
      // 0cf: ifne 14e
      // 0d2: goto 0e2
      // 0d5: ldc2_w -5119290418610127998
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: ifne 147
      // 0e5: goto 0f5
      // 0e8: ldc2_w -5119290418610127998
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: ldc2_w -5130634379964246116
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 0ff: ldc2_w -5117275508944660038
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual net/minecraft/class_1792.method_7876 ()Ljava/lang/String;
      // 108: ldc2_w -5120546292283541476
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 111: aload 6
      // 113: ldc2_w -5131023456821146240
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: checkcast java/lang/CharSequence
      // 11c: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 11f: iload 4
      // 121: ifne 156
      // 124: goto 134
      // 127: ldc2_w -5119290418610127998
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast net/minecraft/class_151
      // 130: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 133: athrow
      // 134: ifeq 151
      // 137: goto 147
      // 13a: ldc2_w -5119290418610127998
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: bipush 1
      // 148: dup
      // 149: dup
      // 14a: pop2
      // 14b: dup
      // 14c: istore 8
      // 14e: goto 15b
      // 151: iinc 11 1
      // 154: iload 11
      // 156: goto 0a3
      // 159: iload 8
      // 15b: ifne 2b0
      // 15e: iload 5
      // 160: iload 4
      // 162: ifne 2b2
      // 165: goto 175
      // 168: ldc2_w -5119290418610127998
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: ifeq 2b0
      // 178: goto 188
      // 17b: ldc2_w -5119290418610127998
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: aload 0
      // 189: ldc2_w -5133945489357117710
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_1799
      // 192: invokestatic org/rusherhack/client/api/utils/ItemUtils.getContainerItemsFromStack (Lnet/minecraft/class_1799;)Ljava/util/List;
      // 195: ldc2_w -5132885894175140018
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a0: astore 9
      // 1a2: aload 9
      // 1a4: ldc2_w -5116883823734424947
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1af: ifeq 2b0
      // 1b2: aload 9
      // 1b4: ldc2_w -5116308464374874576
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1bf: checkcast net/minecraft/class_1799
      // 1c2: dup
      // 1c3: astore 10
      // 1c5: ldc2_w -5117011724609980548
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokevirtual net/minecraft/class_1799.method_7954 ()Lnet/minecraft/class_2561;
      // 1ce: ldc2_w -5133724864181990381
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1d9: ldc2_w -5120546292283541476
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 1e2: astore 11
      // 1e4: aload 12
      // 1e6: dup
      // 1e7: astore 6
      // 1e9: arraylength
      // 1ea: istore 0
      // 1eb: bipush 5
      // 1ec: bipush 3
      // 1ed: ishr
      // 1ee: bipush 1
      // 1ef: dup
      // 1f0: pop2
      // 1f1: iload 4
      // 1f3: ifne 2b2
      // 1f6: dup
      // 1f7: istore 5
      // 1f9: iload 0
      // 1fa: if_icmpge 1a2
      // 1fd: aload 6
      // 1ff: iload 5
      // 201: aaload
      // 202: astore 7
      // 204: aload 11
      // 206: ldc2_w -5120546292283541476
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 20f: aload 7
      // 211: ldc2_w -5131023456821146240
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: checkcast java/lang/CharSequence
      // 21a: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 21d: iload 4
      // 21f: ifne 1af
      // 222: iload 4
      // 224: ifne 2a1
      // 227: ifne 28d
      // 22a: goto 23a
      // 22d: ldc2_w -5119290418610127998
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: checkcast net/minecraft/class_151
      // 236: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 239: athrow
      // 23a: aload 10
      // 23c: ldc2_w -5130634379964246116
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 245: ldc2_w -5117275508944660038
      // 248: lload 2
      // 249: pop2
      // 24a: pop2
      // 24b: invokevirtual net/minecraft/class_1792.method_7876 ()Ljava/lang/String;
      // 24e: ldc2_w -5120546292283541476
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 257: aload 7
      // 259: ldc2_w -5131023456821146240
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: checkcast java/lang/CharSequence
      // 262: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 265: iload 4
      // 267: ifne 2ad
      // 26a: goto 27a
      // 26d: ldc2_w -5119290418610127998
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: checkcast net/minecraft/class_151
      // 276: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 279: athrow
      // 27a: ifeq 2a8
      // 27d: goto 28d
      // 280: ldc2_w -5119290418610127998
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: checkcast net/minecraft/class_151
      // 289: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28c: athrow
      // 28d: bipush 1
      // 28e: dup
      // 28f: dup
      // 290: pop2
      // 291: goto 2a1
      // 294: ldc2_w -5119290418610127998
      // 297: lload 2
      // 298: pop2
      // 299: pop2
      // 29a: checkcast net/minecraft/class_151
      // 29d: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a0: athrow
      // 2a1: istore 8
      // 2a3: iload 4
      // 2a5: ifeq 1a2
      // 2a8: iinc 5 1
      // 2ab: iload 5
      // 2ad: goto 1f9
      // 2b0: iload 8
      // 2b2: ireturn
   }

   private boolean ψ(class_437 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 003: ldc2_w 115402979664710
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6485058938907870678
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: iload 4
      // 01a: ifne 031
      // 01d: ifnull 0a4
      // 020: goto 030
      // 023: ldc2_w 6482319644462570115
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: aload 0
      // 031: instanceof net/minecraft/class_518
      // 034: iload 4
      // 036: ifne 0b8
      // 039: ifne 0a4
      // 03c: goto 04c
      // 03f: ldc2_w 6482319644462570115
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 0
      // 04d: instanceof net/minecraft/class_481
      // 050: iload 4
      // 052: ifne 0b8
      // 055: goto 065
      // 058: ldc2_w 6482319644462570115
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: ifne 0a4
      // 068: goto 078
      // 06b: ldc2_w 6482319644462570115
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: aload 0
      // 079: instanceof net/minecraft/class_491
      // 07c: iload 4
      // 07e: ifne 0bd
      // 081: goto 091
      // 084: ldc2_w 6482319644462570115
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_151
      // 08d: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 090: athrow
      // 091: ifeq 0b9
      // 094: goto 0a4
      // 097: ldc2_w 6482319644462570115
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: bipush 0
      // 0a5: bipush 1
      // 0a6: dup
      // 0a7: pop2
      // 0a8: goto 0b8
      // 0ab: ldc2_w 6482319644462570115
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: ireturn
      // 0b9: aload 0
      // 0ba: instanceof net/minecraft/class_479
      // 0bd: iload 4
      // 0bf: ifne 0ed
      // 0c2: ifeq 0e9
      // 0c5: goto 0d5
      // 0c8: ldc2_w 6482319644462570115
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: bipush 5
      // 0d6: bipush 3
      // 0d7: ishr
      // 0d8: bipush 1
      // 0d9: dup
      // 0da: pop2
      // 0db: ireturn
      // 0dc: ldc2_w 6482319644462570115
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast net/minecraft/class_151
      // 0e5: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: instanceof net/minecraft/class_471
      // 0ed: iload 4
      // 0ef: ifne 11d
      // 0f2: ifeq 119
      // 0f5: goto 105
      // 0f8: ldc2_w 6482319644462570115
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: bipush 2
      // 106: bipush 5
      // 107: iand
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: ireturn
      // 10c: ldc2_w 6482319644462570115
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: aload 0
      // 11a: instanceof net/minecraft/class_465
      // 11d: ireturn
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Ν(C_3B33FE param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 003: ldc2_w 50114236187433
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5070221860020368233
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -5067443723325769442
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/impl/events/game/render/C_3B33FE.Ĺ ()Lnet/minecraft/class_1735;
      // 020: dup
      // 021: astore 0
      // 022: ldc2_w -5075148457127618296
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual net/minecraft/class_1735.method_7681 ()Z
      // 02b: ifne 03c
      // 02e: return
      // 02f: ldc2_w -5072576836037330196
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: aload 1
      // 03d: ldc2_w -5068273072894232703
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/impl/events/game/render/C_3B33FE.φ ()Lnet/minecraft/class_332;
      // 046: astore 1
      // 047: aload 0
      // 048: ldc2_w -5067943228998155124
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 051: dup
      // 052: astore 6
      // 054: ldc2_w -5070378679605717262
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 05d: ldc2_w -5069864657732071323
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_1792
      // 066: invokestatic net/minecraft/class_2248.method_9503 (Lnet/minecraft/class_1792;)Lnet/minecraft/class_2248;
      // 069: instanceof net/minecraft/class_2480
      // 06c: istore 7
      // 06e: aload 5
      // 070: ldc2_w -5072713565082056954
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 079: ldc2_w -5068722037701271219
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 082: checkcast java/lang/Boolean
      // 085: ldc2_w -5072289460520313552
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08e: iload 4
      // 090: ifeq 22a
      // 093: ifeq 20a
      // 096: goto 0a6
      // 099: ldc2_w -5072576836037330196
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: aload 5
      // 0a8: ldc2_w -5070800043064711810
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 0b1: iload 4
      // 0b3: ifeq 21e
      // 0b6: goto 0c6
      // 0b9: ldc2_w -5072576836037330196
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: ifnull 20a
      // 0c9: goto 0d9
      // 0cc: ldc2_w -5072576836037330196
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: checkcast net/minecraft/class_151
      // 0d5: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d8: athrow
      // 0d9: ldc2_w -5069497782991836250
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e2: ldc2_w -5070549544623946758
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0eb: instanceof net/minecraft/class_465
      // 0ee: iload 4
      // 0f0: ifeq 22a
      // 0f3: goto 103
      // 0f6: ldc2_w -5072576836037330196
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: ifeq 20a
      // 106: goto 116
      // 109: ldc2_w -5072576836037330196
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: aload 5
      // 118: ldc2_w -5070800043064711810
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 121: ldc2_w -5073786752677620160
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 12a: ldc2_w -5071147213873013799
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: invokevirtual java/lang/String.isBlank ()Z
      // 133: iload 4
      // 135: ifeq 22a
      // 138: goto 148
      // 13b: ldc2_w -5072576836037330196
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: ifne 20a
      // 14b: goto 15b
      // 14e: ldc2_w -5072576836037330196
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: aload 5
      // 15d: aload 6
      // 15f: ldc2_w -5073672505997584817
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_1799
      // 168: invokevirtual org/rusherhack/client/impl/Module_8EDE0D.Ҳ (Lnet/minecraft/class_1799;)Z
      // 16b: iload 4
      // 16d: ifeq 22a
      // 170: goto 180
      // 173: ldc2_w -5072576836037330196
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: checkcast net/minecraft/class_151
      // 17c: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17f: athrow
      // 180: ifeq 20a
      // 183: goto 193
      // 186: ldc2_w -5072576836037330196
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 1
      // 194: aload 0
      // 195: dup
      // 196: ldc2_w -5067249647726453427
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: getfield net/minecraft/class_1735.field_7873 I
      // 19f: swap
      // 1a0: ldc2_w -5074361744474646978
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getfield net/minecraft/class_1735.field_7872 I
      // 1a9: aload 0
      // 1aa: ldc2_w -5067249647726453427
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: getfield net/minecraft/class_1735.field_7873 I
      // 1b3: sipush 4888
      // 1b6: ldc2_w 8223761822082347375
      // 1b9: lload 2
      // 1ba: lxor
      // 1bb: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: bipush 1
      // 1c1: dup
      // 1c2: pop2
      // 1c3: iadd
      // 1c4: aload 0
      // 1c5: ldc2_w -5074361744474646978
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getfield net/minecraft/class_1735.field_7872 I
      // 1ce: sipush 3293
      // 1d1: ldc2_w 8951355955221049009
      // 1d4: lload 2
      // 1d5: lxor
      // 1d6: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: bipush 1
      // 1dc: dup
      // 1dd: pop2
      // 1de: iadd
      // 1df: aload 5
      // 1e1: ldc2_w -5074020686052975138
      // 1e4: lload 2
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: getfield org/rusherhack/client/impl/Module_8EDE0D.Ģ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1ea: ldc2_w -5072445758269050112
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1f3: ldc2_w -5074958647545435040
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: invokevirtual net/minecraft/class_332.method_25294 (IIIII)V
      // 1fc: return
      // 1fd: ldc2_w -5072576836037330196
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_151
      // 206: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 209: athrow
      // 20a: aload 5
      // 20c: ldc2_w -5071807765835740079
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: getfield org/rusherhack/client/impl/Module_8EDE0D.Ո Lorg/rusherhack/core/setting/BooleanSetting;
      // 215: ldc2_w -5068722037701271219
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 21e: checkcast java/lang/Boolean
      // 221: ldc2_w -5072289460520313552
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 22a: iload 4
      // 22c: ifeq 244
      // 22f: ifeq 2c0
      // 232: goto 242
      // 235: ldc2_w -5072576836037330196
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast net/minecraft/class_151
      // 23e: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 241: athrow
      // 242: iload 7
      // 244: ifeq 2c0
      // 247: aload 1
      // 248: aload 0
      // 249: dup
      // 24a: ldc2_w -5067249647726453427
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: getfield net/minecraft/class_1735.field_7873 I
      // 253: swap
      // 254: ldc2_w -5074361744474646978
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: getfield net/minecraft/class_1735.field_7872 I
      // 25d: aload 0
      // 25e: ldc2_w -5067249647726453427
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: getfield net/minecraft/class_1735.field_7873 I
      // 267: sipush 3293
      // 26a: ldc2_w 8951355955221049009
      // 26d: lload 2
      // 26e: lxor
      // 26f: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: bipush 1
      // 275: dup
      // 276: pop2
      // 277: iadd
      // 278: aload 0
      // 279: ldc2_w -5074361744474646978
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: getfield net/minecraft/class_1735.field_7872 I
      // 282: sipush 3293
      // 285: ldc2_w 8951355955221049009
      // 288: lload 2
      // 289: lxor
      // 28a: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: bipush 1
      // 290: dup
      // 291: pop2
      // 292: iadd
      // 293: aload 5
      // 295: ldc2_w -5070188380492482888
      // 298: lload 2
      // 299: pop2
      // 29a: pop2
      // 29b: getfield org/rusherhack/client/impl/Module_8EDE0D.Ī Lorg/rusherhack/client/api/setting/ColorSetting;
      // 29e: ldc2_w -5072445758269050112
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 2a7: ldc2_w -5074958647545435040
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokevirtual net/minecraft/class_332.method_25294 (IIIII)V
      // 2b0: goto 2c0
      // 2b3: ldc2_w -5072576836037330196
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: checkcast net/minecraft/class_151
      // 2bc: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bf: athrow
      // 2c0: return
   }

   public Module_8EDE0D() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 003: ldc2_w 38064419180754
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: aload 4
      // 00d: dup
      // 00e: dup_x1
      // 00f: dup2
      // 010: dup2
      // 011: sipush 26339
      // 014: ldc2_w 746326180193058485
      // 017: lload 1
      // 018: lxor
      // 019: pop2
      // 01a: pop
      // 01b: ldc_w "ExtraChest"
      // 01e: sipush 29880
      // 021: ldc2_w 3130882514645069040
      // 024: lload 1
      // 025: lxor
      // 026: pop2
      // 027: pop
      // 028: ldc_w "Automatically steal/fill items from containers"
      // 02b: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 02e: ldc2_w -6173370127486046229
      // 031: lload 1
      // 032: pop2
      // 033: pop2
      // 034: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MISC Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 037: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 03a: new org/rusherhack/core/setting/BooleanSetting
      // 03d: aload 4
      // 03f: dup_x2
      // 040: dup
      // 041: pop2
      // 042: dup
      // 043: sipush 31012
      // 046: ldc2_w 7570070454297338232
      // 049: lload 1
      // 04a: lxor
      // 04b: pop2
      // 04c: pop
      // 04d: ldc_w "Buttons"
      // 050: ldc2_w -6167746481317920625
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: checkcast java/lang/String
      // 059: pop
      // 05a: ldc_w "Buttons"
      // 05d: sipush 9928
      // 060: ldc2_w 8571666182444187265
      // 063: lload 1
      // 064: lxor
      // 065: pop2
      // 066: pop
      // 067: ldc_w "<enc:688d3e2a>"
      // 06a: ldc2_w -6169547984803802097
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast java/lang/String
      // 073: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 076: bipush 2
      // 077: bipush 3
      // 078: ixor
      // 079: dup
      // 07a: dup
      // 07b: pop2
      // 07c: ldc2_w -6167977737825760842
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 085: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 088: putfield org/rusherhack/client/impl/Module_8EDE0D.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 08b: new org/rusherhack/core/setting/BooleanSetting
      // 08e: aload 4
      // 090: dup
      // 091: pop2
      // 092: dup
      // 093: sipush 24280
      // 096: ldc2_w 262704114515707548
      // 099: lload 1
      // 09a: lxor
      // 09b: pop2
      // 09c: pop
      // 09d: ldc_w "UseConfigs"
      // 0a0: ldc2_w -6167746481317920625
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast java/lang/String
      // 0a9: pop
      // 0aa: ldc_w "UseConfigs"
      // 0ad: sipush 31023
      // 0b0: ldc2_w 6891504994343199102
      // 0b3: lload 1
      // 0b4: lxor
      // 0b5: pop2
      // 0b6: pop
      // 0b7: ldc_w "<enc:6845895c>"
      // 0ba: ldc2_w -6169547984803802097
      // 0bd: lload 1
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast java/lang/String
      // 0c3: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 0c6: bipush 5
      // 0c7: bipush 3
      // 0c8: ishr
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: ldc2_w -6167977737825760842
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0d8: putfield org/rusherhack/client/impl/Module_8EDE0D.Ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0db: new org/rusherhack/core/setting/EnumSetting
      // 0de: aload 4
      // 0e0: dup
      // 0e1: pop2
      // 0e2: dup
      // 0e3: sipush 2798
      // 0e6: ldc2_w 6303841749631783586
      // 0e9: lload 1
      // 0ea: lxor
      // 0eb: pop2
      // 0ec: pop
      // 0ed: ldc_w "|-U'"
      // 0f0: ldc2_w -6167746481317920625
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast java/lang/String
      // 0f9: pop
      // 0fa: ldc_w "Mode"
      // 0fd: ldc2_w -6170442919213031112
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: getstatic org/rusherhack/client/impl/Enum_B10162.OFF Lorg/rusherhack/client/impl/Enum_B10162;
      // 106: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 109: putfield org/rusherhack/client/impl/Module_8EDE0D.Æ Lorg/rusherhack/core/setting/EnumSetting;
      // 10c: new org/rusherhack/core/setting/EnumSetting
      // 10f: aload 4
      // 111: dup
      // 112: pop2
      // 113: dup
      // 114: sipush 11516
      // 117: ldc2_w 8860564332277429436
      // 11a: lload 1
      // 11b: lxor
      // 11c: pop2
      // 11d: pop
      // 11e: ldc_w "<enc:70a8c0b9>"
      // 121: ldc2_w -6169547984803802097
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/String
      // 12a: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 12d: ldc2_w -6171522159849153845
      // 130: lload 1
      // 131: pop2
      // 132: pop2
      // 133: getstatic org/rusherhack/client/impl/Enum_68C769.ALL Lorg/rusherhack/client/impl/Enum_68C769;
      // 136: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 139: putfield org/rusherhack/client/impl/Module_8EDE0D.ϫ Lorg/rusherhack/core/setting/EnumSetting;
      // 13c: new org/rusherhack/core/setting/EnumSetting
      // 13f: aload 4
      // 141: dup
      // 142: pop2
      // 143: dup
      // 144: sipush 2213
      // 147: ldc2_w 6877230617755537646
      // 14a: lload 1
      // 14b: lxor
      // 14c: pop2
      // 14d: pop
      // 14e: ldc_w "w+].|-U'"
      // 151: ldc2_w -6167746481317920625
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: checkcast java/lang/String
      // 15a: pop
      // 15b: ldc_w "FillMode"
      // 15e: ldc2_w -6170371282566991774
      // 161: lload 1
      // 162: pop2
      // 163: pop2
      // 164: getstatic org/rusherhack/client/impl/Enum_68C769.WHITELIST Lorg/rusherhack/client/impl/Enum_68C769;
      // 167: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 16a: putfield org/rusherhack/client/impl/Module_8EDE0D.ǿ Lorg/rusherhack/core/setting/EnumSetting;
      // 16d: new org/rusherhack/core/setting/EnumSetting
      // 170: aload 4
      // 172: dup
      // 173: pop2
      // 174: dup
      // 175: sipush 31114
      // 178: ldc2_w 6118987088421724617
      // 17b: lload 1
      // 17c: lxor
      // 17d: pop2
      // 17e: pop
      // 17f: ldc_w "<enc:7155dce8>"
      // 182: ldc2_w -6169547984803802097
      // 185: lload 1
      // 186: pop2
      // 187: pop2
      // 188: checkcast java/lang/String
      // 18b: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 18e: ldc2_w -6171522159849153845
      // 191: lload 1
      // 192: pop2
      // 193: pop2
      // 194: getstatic org/rusherhack/client/impl/Enum_68C769.ALL Lorg/rusherhack/client/impl/Enum_68C769;
      // 197: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 19a: putfield org/rusherhack/client/impl/Module_8EDE0D.ћ Lorg/rusherhack/core/setting/EnumSetting;
      // 19d: new org/rusherhack/client/api/setting/ItemListSetting
      // 1a0: aload 4
      // 1a2: dup
      // 1a3: pop2
      // 1a4: dup
      // 1a5: sipush 27600
      // 1a8: ldc2_w 2031715613092721565
      // 1ab: lload 1
      // 1ac: lxor
      // 1ad: pop2
      // 1ae: pop
      // 1af: ldc_w "Steal Whitelist"
      // 1b2: ldc2_w -6167746481317920625
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast java/lang/String
      // 1bb: pop
      // 1bc: ldc_w "Steal Whitelist"
      // 1bf: bipush 2
      // 1c0: bipush 5
      // 1c1: iand
      // 1c2: bipush 1
      // 1c3: dup
      // 1c4: pop2
      // 1c5: anewarray 124
      // 1c8: bipush 1
      // 1c9: dup
      // 1ca: pop2
      // 1cb: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 1ce: aload 4
      // 1d0: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$0 ()Z, ()Z ]
      // 1d5: ldc2_w -6173140267012325044
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast java/util/function/BooleanSupplier
      // 1de: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 1e1: putfield org/rusherhack/client/impl/Module_8EDE0D.ǆ Lorg/rusherhack/core/setting/ListSetting;
      // 1e4: new org/rusherhack/client/api/setting/ItemListSetting
      // 1e7: aload 4
      // 1e9: dup_x1
      // 1ea: dup
      // 1eb: pop2
      // 1ec: dup
      // 1ed: sipush 18104
      // 1f0: ldc2_w 7703099517582319359
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: pop2
      // 1f6: pop
      // 1f7: ldc_w "f,P9Yxw4T;^4\\+A"
      // 1fa: ldc2_w -6169547984803802097
      // 1fd: lload 1
      // 1fe: pop2
      // 1ff: pop2
      // 200: checkcast java/lang/String
      // 203: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 206: bipush 2
      // 207: bipush 5
      // 208: iand
      // 209: bipush 1
      // 20a: dup
      // 20b: pop2
      // 20c: anewarray 124
      // 20f: bipush 1
      // 210: dup
      // 211: pop2
      // 212: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 215: aload 4
      // 217: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$1 ()Z, ()Z ]
      // 21c: ldc2_w -6173140267012325044
      // 21f: lload 1
      // 220: pop2
      // 221: pop2
      // 222: checkcast java/util/function/BooleanSupplier
      // 225: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 228: putfield org/rusherhack/client/impl/Module_8EDE0D.Ȉ Lorg/rusherhack/core/setting/ListSetting;
      // 22b: new org/rusherhack/client/api/setting/ItemListSetting
      // 22e: aload 4
      // 230: dup_x1
      // 231: dup
      // 232: pop2
      // 233: dup
      // 234: sipush 7997
      // 237: ldc2_w 1019335289316231032
      // 23a: lload 1
      // 23b: lxor
      // 23c: pop2
      // 23d: pop
      // 23e: ldc_w "Fill Whitelist"
      // 241: ldc2_w -6167746481317920625
      // 244: lload 1
      // 245: pop2
      // 246: pop2
      // 247: checkcast java/lang/String
      // 24a: pop
      // 24b: ldc_w "Fill Whitelist"
      // 24e: bipush 5
      // 24f: bipush 3
      // 250: ishr
      // 251: bipush 1
      // 252: dup
      // 253: pop2
      // 254: anewarray 124
      // 257: bipush 1
      // 258: dup
      // 259: pop2
      // 25a: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 25d: aload 4
      // 25f: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$2 ()Z, ()Z ]
      // 264: ldc2_w -6173140267012325044
      // 267: lload 1
      // 268: pop2
      // 269: pop2
      // 26a: checkcast java/util/function/BooleanSupplier
      // 26d: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 270: putfield org/rusherhack/client/impl/Module_8EDE0D.L Lorg/rusherhack/core/setting/ListSetting;
      // 273: ldc2_w -6171625706254966932
      // 276: lload 1
      // 277: pop2
      // 278: pop2
      // 279: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 27c: new org/rusherhack/client/api/setting/ItemListSetting
      // 27f: aload 4
      // 281: dup_x1
      // 282: dup
      // 283: pop2
      // 284: dup
      // 285: sipush 11040
      // 288: ldc2_w 4843614020949865282
      // 28b: lload 1
      // 28c: lxor
      // 28d: pop2
      // 28e: pop
      // 28f: ldc_w "extrachest"
      // 292: ldc2_w -6169547984803802097
      // 295: lload 1
      // 296: pop2
      // 297: pop2
      // 298: checkcast java/lang/String
      // 29b: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 29e: bipush 3
      // 29f: bipush 4
      // 2a0: iand
      // 2a1: bipush 1
      // 2a2: dup
      // 2a3: pop2
      // 2a4: anewarray 124
      // 2a7: bipush 1
      // 2a8: dup
      // 2a9: pop2
      // 2aa: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 2ad: aload 4
      // 2af: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$3 ()Z, ()Z ]
      // 2b4: ldc2_w -6173140267012325044
      // 2b7: lload 1
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: checkcast java/util/function/BooleanSupplier
      // 2bd: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 2c0: putfield org/rusherhack/client/impl/Module_8EDE0D.Ȍ Lorg/rusherhack/core/setting/ListSetting;
      // 2c3: new org/rusherhack/client/api/setting/ItemListSetting
      // 2c6: aload 4
      // 2c8: dup_x1
      // 2c9: dup
      // 2ca: pop2
      // 2cb: dup
      // 2cc: sipush 139
      // 2cf: ldc2_w 3038535937350097135
      // 2d2: lload 1
      // 2d3: lxor
      // 2d4: pop2
      // 2d5: pop
      // 2d6: ldc_w "Drop Whitelist"
      // 2d9: ldc2_w -6167746481317920625
      // 2dc: lload 1
      // 2dd: pop2
      // 2de: pop2
      // 2df: checkcast java/lang/String
      // 2e2: pop
      // 2e3: ldc_w "Drop Whitelist"
      // 2e6: bipush 3
      // 2e7: bipush 2
      // 2e8: ishr
      // 2e9: bipush 1
      // 2ea: dup
      // 2eb: pop2
      // 2ec: anewarray 124
      // 2ef: bipush 1
      // 2f0: dup
      // 2f1: pop2
      // 2f2: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 2f5: aload 4
      // 2f7: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$4 ()Z, ()Z ]
      // 2fc: ldc2_w -6173140267012325044
      // 2ff: lload 1
      // 300: pop2
      // 301: pop2
      // 302: checkcast java/util/function/BooleanSupplier
      // 305: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 308: putfield org/rusherhack/client/impl/Module_8EDE0D.ɻ Lorg/rusherhack/core/setting/ListSetting;
      // 30b: new org/rusherhack/client/api/setting/ItemListSetting
      // 30e: aload 4
      // 310: dup_x1
      // 311: dup
      // 312: pop2
      // 313: dup
      // 314: sipush 19299
      // 317: ldc2_w 1112862781968913185
      // 31a: lload 1
      // 31b: lxor
      // 31c: pop2
      // 31d: pop
      // 31e: ldc_w "<enc:1313d0b3>"
      // 321: ldc2_w -6169547984803802097
      // 324: lload 1
      // 325: pop2
      // 326: pop2
      // 327: checkcast java/lang/String
      // 32a: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 32d: bipush 3
      // 32e: bipush 3
      // 32f: ixor
      // 330: bipush 1
      // 331: dup
      // 332: pop2
      // 333: anewarray 124
      // 336: bipush 1
      // 337: dup
      // 338: pop2
      // 339: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 33c: aload 4
      // 33e: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$5 ()Z, ()Z ]
      // 343: ldc2_w -6173140267012325044
      // 346: lload 1
      // 347: pop2
      // 348: pop2
      // 349: checkcast java/util/function/BooleanSupplier
      // 34c: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 34f: putfield org/rusherhack/client/impl/Module_8EDE0D.ŗ Lorg/rusherhack/core/setting/ListSetting;
      // 352: istore 3
      // 353: new org/rusherhack/core/setting/NumberSetting
      // 356: aload 4
      // 358: dup
      // 359: pop2
      // 35a: dup
      // 35b: sipush 27686
      // 35e: ldc2_w 4781320932887278695
      // 361: lload 1
      // 362: lxor
      // 363: pop2
      // 364: pop
      // 365: ldc_w "StealDelay"
      // 368: ldc2_w -6167746481317920625
      // 36b: lload 1
      // 36c: pop2
      // 36d: pop2
      // 36e: checkcast java/lang/String
      // 371: pop
      // 372: ldc_w "StealDelay"
      // 375: bipush 4
      // 376: bipush 5
      // 377: ixor
      // 378: dup
      // 379: dup
      // 37a: pop2
      // 37b: ldc2_w -6166332079271315500
      // 37e: lload 1
      // 37f: pop2
      // 380: pop2
      // 381: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 384: bipush 2
      // 385: bipush 5
      // 386: iand
      // 387: bipush 1
      // 388: dup
      // 389: pop2
      // 38a: ldc2_w -6166332079271315500
      // 38d: lload 1
      // 38e: pop2
      // 38f: pop2
      // 390: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 393: sipush 25194
      // 396: ldc2_w 3113473009224733695
      // 399: lload 1
      // 39a: lxor
      // 39b: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: bipush 1
      // 3a1: dup
      // 3a2: pop2
      // 3a3: ldc2_w -6166332079271315500
      // 3a6: lload 1
      // 3a7: pop2
      // 3a8: pop2
      // 3a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ac: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 3af: aload 4
      // 3b1: dup_x1
      // 3b2: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$6 ()Z, ()Z ]
      // 3b7: ldc2_w -6168779689540297445
      // 3ba: lload 1
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: checkcast java/util/function/BooleanSupplier
      // 3c0: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 3c3: putfield org/rusherhack/client/impl/Module_8EDE0D.ζ Lorg/rusherhack/core/setting/NumberSetting;
      // 3c6: new org/rusherhack/core/setting/NumberSetting
      // 3c9: aload 4
      // 3cb: dup
      // 3cc: pop2
      // 3cd: dup
      // 3ce: sipush 6826
      // 3d1: ldc2_w 4622675950728168164
      // 3d4: lload 1
      // 3d5: lxor
      // 3d6: pop2
      // 3d7: pop
      // 3d8: ldc_w "s1Y4q=Y9L"
      // 3db: ldc2_w -6169547984803802097
      // 3de: lload 1
      // 3df: pop2
      // 3e0: pop2
      // 3e1: checkcast java/lang/String
      // 3e4: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 3e7: bipush 3
      // 3e8: bipush 1
      // 3e9: ishr
      // 3ea: dup
      // 3eb: dup
      // 3ec: pop2
      // 3ed: ldc2_w -6166332079271315500
      // 3f0: lload 1
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f6: bipush 2
      // 3f7: bipush 5
      // 3f8: iand
      // 3f9: bipush 1
      // 3fa: dup
      // 3fb: pop2
      // 3fc: ldc2_w -6166332079271315500
      // 3ff: lload 1
      // 400: pop2
      // 401: pop2
      // 402: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 405: sipush 6982
      // 408: ldc2_w 7200097435103242962
      // 40b: lload 1
      // 40c: lxor
      // 40d: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: bipush 1
      // 413: dup
      // 414: pop2
      // 415: ldc2_w -6166332079271315500
      // 418: lload 1
      // 419: pop2
      // 41a: pop2
      // 41b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 41e: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 421: aload 4
      // 423: dup_x1
      // 424: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$7 ()Z, ()Z ]
      // 429: ldc2_w -6168779689540297445
      // 42c: lload 1
      // 42d: pop2
      // 42e: pop2
      // 42f: checkcast java/util/function/BooleanSupplier
      // 432: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 435: putfield org/rusherhack/client/impl/Module_8EDE0D.շ Lorg/rusherhack/core/setting/NumberSetting;
      // 438: new org/rusherhack/core/setting/NumberSetting
      // 43b: aload 4
      // 43d: dup
      // 43e: pop2
      // 43f: dup
      // 440: sipush 6477
      // 443: ldc2_w 7925189849961185567
      // 446: lload 1
      // 447: lxor
      // 448: pop2
      // 449: pop
      // 44a: ldc_w "DropDelay"
      // 44d: ldc2_w -6167746481317920625
      // 450: lload 1
      // 451: pop2
      // 452: pop2
      // 453: checkcast java/lang/String
      // 456: pop
      // 457: ldc_w "DropDelay"
      // 45a: bipush 3
      // 45b: bipush 1
      // 45c: ishr
      // 45d: dup
      // 45e: dup
      // 45f: pop2
      // 460: ldc2_w -6166332079271315500
      // 463: lload 1
      // 464: pop2
      // 465: pop2
      // 466: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 469: bipush 2
      // 46a: bipush 5
      // 46b: iand
      // 46c: bipush 1
      // 46d: dup
      // 46e: pop2
      // 46f: ldc2_w -6166332079271315500
      // 472: lload 1
      // 473: pop2
      // 474: pop2
      // 475: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 478: sipush 6982
      // 47b: ldc2_w 7200097435103242962
      // 47e: lload 1
      // 47f: lxor
      // 480: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 485: bipush 1
      // 486: dup
      // 487: pop2
      // 488: ldc2_w -6166332079271315500
      // 48b: lload 1
      // 48c: pop2
      // 48d: pop2
      // 48e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 491: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 494: aload 4
      // 496: dup_x1
      // 497: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8EDE0D;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8EDE0D.lambda$new$8 ()Z, ()Z ]
      // 49c: ldc2_w -6168779689540297445
      // 49f: lload 1
      // 4a0: pop2
      // 4a1: pop2
      // 4a2: checkcast java/util/function/BooleanSupplier
      // 4a5: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 4a8: putfield org/rusherhack/client/impl/Module_8EDE0D.Ӹ Lorg/rusherhack/core/setting/NumberSetting;
      // 4ab: aload 4
      // 4ad: dup
      // 4ae: aconst_null
      // 4af: aload 4
      // 4b1: dup_x2
      // 4b2: aconst_null
      // 4b3: dup
      // 4b4: aload 4
      // 4b6: dup
      // 4b7: dup_x2
      // 4b8: aload 4
      // 4ba: dup
      // 4bb: dup_x1
      // 4bc: dup2
      // 4bd: new org/rusherhack/core/setting/BooleanSetting
      // 4c0: aload 4
      // 4c2: dup_x1
      // 4c3: dup
      // 4c4: pop2
      // 4c5: dup
      // 4c6: sipush 2506
      // 4c9: ldc2_w 367033854728884633
      // 4cc: lload 1
      // 4cd: lxor
      // 4ce: pop2
      // 4cf: pop
      // 4d0: ldc_w "<enc:2d752f29>"
      // 4d3: ldc2_w -6169547984803802097
      // 4d6: lload 1
      // 4d7: pop2
      // 4d8: pop2
      // 4d9: checkcast java/lang/String
      // 4dc: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 4df: sipush 9189
      // 4e2: ldc2_w 2096210952547171253
      // 4e5: lload 1
      // 4e6: lxor
      // 4e7: pop2
      // 4e8: pop
      // 4e9: ldc_w "Adds a search bar to highlight specific items"
      // 4ec: ldc2_w -6167746481317920625
      // 4ef: lload 1
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: checkcast java/lang/String
      // 4f5: pop
      // 4f6: ldc_w "Adds a search bar to highlight specific items"
      // 4f9: bipush 3
      // 4fa: bipush 5
      // 4fb: iand
      // 4fc: dup
      // 4fd: dup
      // 4fe: pop2
      // 4ff: ldc2_w -6167977737825760842
      // 502: lload 1
      // 503: pop2
      // 504: pop2
      // 505: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 508: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 50b: putfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 50e: new org/rusherhack/core/setting/BooleanSetting
      // 511: aload 4
      // 513: dup_x2
      // 514: dup
      // 515: pop2
      // 516: dup
      // 517: sipush 7829
      // 51a: ldc2_w 5845003036545664758
      // 51d: lload 1
      // 51e: lxor
      // 51f: pop2
      // 520: pop
      // 521: ldc_w "<enc:d5aea9a>"
      // 524: ldc2_w -6169547984803802097
      // 527: lload 1
      // 528: pop2
      // 529: pop2
      // 52a: checkcast java/lang/String
      // 52d: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 530: sipush 9760
      // 533: ldc2_w 8260766386400525889
      // 536: lload 1
      // 537: lxor
      // 538: pop2
      // 539: pop
      // 53a: ldc_w "Saves the text in the search prompt"
      // 53d: ldc2_w -6167746481317920625
      // 540: lload 1
      // 541: pop2
      // 542: pop2
      // 543: checkcast java/lang/String
      // 546: pop
      // 547: ldc_w "Saves the text in the search prompt"
      // 54a: bipush 2
      // 54b: bipush 3
      // 54c: ixor
      // 54d: dup
      // 54e: dup
      // 54f: pop2
      // 550: ldc2_w -6167977737825760842
      // 553: lload 1
      // 554: pop2
      // 555: pop2
      // 556: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 559: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 55c: putfield org/rusherhack/client/impl/Module_8EDE0D.И Lorg/rusherhack/core/setting/BooleanSetting;
      // 55f: new org/rusherhack/core/setting/BooleanSetting
      // 562: aload 4
      // 564: dup
      // 565: pop2
      // 566: dup
      // 567: sipush 17903
      // 56a: ldc2_w 8601896030090042802
      // 56d: lload 1
      // 56e: lxor
      // 56f: pop2
      // 570: pop
      // 571: ldc_w "<enc:6980c50b>"
      // 574: ldc2_w -6169547984803802097
      // 577: lload 1
      // 578: pop2
      // 579: pop2
      // 57a: checkcast java/lang/String
      // 57d: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 580: sipush 2255
      // 583: ldc2_w 4638752427081814191
      // 586: lload 1
      // 587: lxor
      // 588: pop2
      // 589: pop
      // 58a: ldc_w "Filter the items for the steal and fill buttons"
      // 58d: ldc2_w -6167746481317920625
      // 590: lload 1
      // 591: pop2
      // 592: pop2
      // 593: checkcast java/lang/String
      // 596: pop
      // 597: ldc_w "Filter the items for the steal and fill buttons"
      // 59a: bipush 2
      // 59b: bipush 5
      // 59c: iand
      // 59d: bipush 1
      // 59e: dup
      // 59f: pop2
      // 5a0: ldc2_w -6167977737825760842
      // 5a3: lload 1
      // 5a4: pop2
      // 5a5: pop2
      // 5a6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5a9: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 5ac: putfield org/rusherhack/client/impl/Module_8EDE0D.Ύ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5af: new org/rusherhack/client/api/setting/ColorSetting
      // 5b2: aload 4
      // 5b4: dup
      // 5b5: pop2
      // 5b6: dup
      // 5b7: sipush 20337
      // 5ba: ldc2_w 5794006110531000086
      // 5bd: lload 1
      // 5be: lxor
      // 5bf: pop2
      // 5c0: pop
      // 5c1: ldc_w "v7Y7G"
      // 5c4: ldc2_w -6169547984803802097
      // 5c7: lload 1
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: checkcast java/lang/String
      // 5cd: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 5d0: ldc2_w -6166425215489371182
      // 5d3: lload 1
      // 5d4: pop2
      // 5d5: pop2
      // 5d6: getstatic java/awt/Color.CYAN Ljava/awt/Color;
      // 5d9: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 5dc: putfield org/rusherhack/client/impl/Module_8EDE0D.Ģ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 5df: new org/rusherhack/core/setting/BooleanSetting
      // 5e2: aload 4
      // 5e4: dup
      // 5e5: pop2
      // 5e6: dup
      // 5e7: sipush 7730
      // 5ea: ldc2_w 2987223461286364797
      // 5ed: lload 1
      // 5ee: lxor
      // 5ef: pop2
      // 5f0: pop
      // 5f1: ldc_w "ShulkerHighlight"
      // 5f4: ldc2_w -6167746481317920625
      // 5f7: lload 1
      // 5f8: pop2
      // 5f9: pop2
      // 5fa: checkcast java/lang/String
      // 5fd: pop
      // 5fe: ldc_w "ShulkerHighlight"
      // 601: bipush 3
      // 602: bipush 3
      // 603: ixor
      // 604: bipush 1
      // 605: dup
      // 606: pop2
      // 607: ldc2_w -6167977737825760842
      // 60a: lload 1
      // 60b: pop2
      // 60c: pop2
      // 60d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 610: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 613: putfield org/rusherhack/client/impl/Module_8EDE0D.Ո Lorg/rusherhack/core/setting/BooleanSetting;
      // 616: new org/rusherhack/client/api/setting/ColorSetting
      // 619: aload 4
      // 61b: dup
      // 61c: pop2
      // 61d: dup
      // 61e: sipush 7638
      // 621: ldc2_w 6607714360184063362
      // 624: lload 1
      // 625: lxor
      // 626: pop2
      // 627: pop
      // 628: ldc_w "v7Y7G"
      // 62b: ldc2_w -6169547984803802097
      // 62e: lload 1
      // 62f: pop2
      // 630: pop2
      // 631: checkcast java/lang/String
      // 634: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 637: ldc2_w -6167420291064354697
      // 63a: lload 1
      // 63b: pop2
      // 63c: pop2
      // 63d: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 640: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 643: putfield org/rusherhack/client/impl/Module_8EDE0D.Ī Lorg/rusherhack/client/api/setting/ColorSetting;
      // 646: new org/rusherhack/client/impl/C_D3C10E
      // 649: aload 4
      // 64b: dup
      // 64c: pop2
      // 64d: dup
      // 64e: aload 4
      // 650: invokespecial org/rusherhack/client/impl/C_D3C10E.<init> (Lorg/rusherhack/client/impl/Module_8EDE0D;)V
      // 653: putfield org/rusherhack/client/impl/Module_8EDE0D.ê Lorg/rusherhack/client/impl/C_D3C10E;
      // 656: new org/rusherhack/client/impl/C_D00430
      // 659: aload 4
      // 65b: dup
      // 65c: pop2
      // 65d: dup
      // 65e: aload 4
      // 660: invokespecial org/rusherhack/client/impl/C_D00430.<init> (Lorg/rusherhack/client/impl/Module_8EDE0D;)V
      // 663: putfield org/rusherhack/client/impl/Module_8EDE0D.Ŏ Lorg/rusherhack/client/impl/C_D00430;
      // 666: new org/rusherhack/client/impl/C_A6B25B
      // 669: aload 4
      // 66b: dup
      // 66c: pop2
      // 66d: dup
      // 66e: aload 4
      // 670: invokespecial org/rusherhack/client/impl/C_A6B25B.<init> (Lorg/rusherhack/client/impl/Module_8EDE0D;)V
      // 673: putfield org/rusherhack/client/impl/Module_8EDE0D.ԣ Lorg/rusherhack/client/impl/C_A6B25B;
      // 676: ldc2_w -6172300142947710211
      // 679: lload 1
      // 67a: pop2
      // 67b: pop2
      // 67c: putfield org/rusherhack/client/impl/Module_8EDE0D.կ Lnet/minecraft/class_4185;
      // 67f: ldc2_w -6166031101617740826
      // 682: lload 1
      // 683: pop2
      // 684: pop2
      // 685: putfield org/rusherhack/client/impl/Module_8EDE0D.х Lnet/minecraft/class_4185;
      // 688: ldc2_w -6171082469546674555
      // 68b: lload 1
      // 68c: pop2
      // 68d: pop2
      // 68e: putfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 691: ldc2_w -6170442919213031112
      // 694: lload 1
      // 695: pop2
      // 696: pop2
      // 697: getstatic org/rusherhack/client/impl/Enum_B10162.OFF Lorg/rusherhack/client/impl/Enum_B10162;
      // 69a: ldc2_w -6171173020254009115
      // 69d: lload 1
      // 69e: pop2
      // 69f: pop2
      // 6a0: putfield org/rusherhack/client/impl/Module_8EDE0D.ͷ Lorg/rusherhack/client/impl/Enum_B10162;
      // 6a3: ldc2_w -6169419364817968535
      // 6a6: lload 1
      // 6a7: pop2
      // 6a8: pop2
      // 6a9: getfield org/rusherhack/client/impl/Module_8EDE0D.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 6ac: bipush 4
      // 6ad: bipush 5
      // 6ae: ixor
      // 6af: dup
      // 6b0: dup
      // 6b1: pop2
      // 6b2: anewarray 89
      // 6b5: bipush 1
      // 6b6: dup
      // 6b7: pop2
      // 6b8: dup
      // 6b9: bipush 3
      // 6ba: bipush 2
      // 6bb: ishr
      // 6bc: bipush 1
      // 6bd: dup
      // 6be: pop2
      // 6bf: aload 4
      // 6c1: ldc2_w -6166765208831734068
      // 6c4: lload 1
      // 6c5: pop2
      // 6c6: pop2
      // 6c7: getfield org/rusherhack/client/impl/Module_8EDE0D.Ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6ca: aastore
      // 6cb: ldc2_w -6169256452744289844
      // 6ce: lload 1
      // 6cf: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d4: aload 4
      // 6d6: ldc2_w -6169624823985433347
      // 6d9: lload 1
      // 6da: pop2
      // 6db: pop2
      // 6dc: getfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6df: bipush 3
      // 6e0: bipush 1
      // 6e1: dup
      // 6e2: pop2
      // 6e3: anewarray 89
      // 6e6: bipush 1
      // 6e7: dup
      // 6e8: pop2
      // 6e9: dup
      // 6ea: bipush 5
      // 6eb: bipush 3
      // 6ec: ishr
      // 6ed: bipush 1
      // 6ee: dup
      // 6ef: pop2
      // 6f0: aload 4
      // 6f2: ldc2_w -6168090398467561736
      // 6f5: lload 1
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: getfield org/rusherhack/client/impl/Module_8EDE0D.И Lorg/rusherhack/core/setting/BooleanSetting;
      // 6fb: aastore
      // 6fc: dup
      // 6fd: bipush 5
      // 6fe: bipush 2
      // 6ff: ishr
      // 700: dup
      // 701: dup
      // 702: pop2
      // 703: aload 4
      // 705: ldc2_w -6172049984663998306
      // 708: lload 1
      // 709: pop2
      // 70a: pop2
      // 70b: getfield org/rusherhack/client/impl/Module_8EDE0D.Ύ Lorg/rusherhack/core/setting/BooleanSetting;
      // 70e: aastore
      // 70f: dup
      // 710: bipush 2
      // 711: bipush 1
      // 712: dup
      // 713: pop2
      // 714: aload 4
      // 716: ldc2_w -6165856581532250587
      // 719: lload 1
      // 71a: pop2
      // 71b: pop2
      // 71c: getfield org/rusherhack/client/impl/Module_8EDE0D.Ģ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 71f: aastore
      // 720: ldc2_w -6169256452744289844
      // 723: lload 1
      // 724: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 729: aload 4
      // 72b: ldc2_w -6168138461626032214
      // 72e: lload 1
      // 72f: pop2
      // 730: pop2
      // 731: getfield org/rusherhack/client/impl/Module_8EDE0D.Ո Lorg/rusherhack/core/setting/BooleanSetting;
      // 734: bipush 3
      // 735: bipush 5
      // 736: iand
      // 737: dup
      // 738: dup
      // 739: pop2
      // 73a: anewarray 89
      // 73d: bipush 1
      // 73e: dup
      // 73f: pop2
      // 740: dup
      // 741: bipush 2
      // 742: bipush 5
      // 743: iand
      // 744: bipush 1
      // 745: dup
      // 746: pop2
      // 747: aload 4
      // 749: ldc2_w -6172150796315089597
      // 74c: lload 1
      // 74d: pop2
      // 74e: pop2
      // 74f: getfield org/rusherhack/client/impl/Module_8EDE0D.Ī Lorg/rusherhack/client/api/setting/ColorSetting;
      // 752: aastore
      // 753: ldc2_w -6169256452744289844
      // 756: lload 1
      // 757: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75c: aload 4
      // 75e: sipush 3293
      // 761: ldc2_w 8951350498180939082
      // 764: lload 1
      // 765: lxor
      // 766: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76b: bipush 1
      // 76c: dup
      // 76d: pop2
      // 76e: anewarray 89
      // 771: bipush 1
      // 772: dup
      // 773: pop2
      // 774: dup
      // 775: bipush 3
      // 776: bipush 2
      // 777: ishr
      // 778: bipush 1
      // 779: dup
      // 77a: pop2
      // 77b: aload 4
      // 77d: ldc2_w -6169419364817968535
      // 780: lload 1
      // 781: pop2
      // 782: pop2
      // 783: getfield org/rusherhack/client/impl/Module_8EDE0D.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 786: aastore
      // 787: dup
      // 788: bipush 5
      // 789: bipush 2
      // 78a: ishr
      // 78b: dup
      // 78c: dup
      // 78d: pop2
      // 78e: aload 4
      // 790: ldc2_w -6166693703929141053
      // 793: lload 1
      // 794: pop2
      // 795: pop2
      // 796: getfield org/rusherhack/client/impl/Module_8EDE0D.Æ Lorg/rusherhack/core/setting/EnumSetting;
      // 799: aastore
      // 79a: dup
      // 79b: bipush 2
      // 79c: bipush 1
      // 79d: dup
      // 79e: pop2
      // 79f: aload 4
      // 7a1: ldc2_w -6168341867440839116
      // 7a4: lload 1
      // 7a5: pop2
      // 7a6: pop2
      // 7a7: getfield org/rusherhack/client/impl/Module_8EDE0D.ϫ Lorg/rusherhack/core/setting/EnumSetting;
      // 7aa: aastore
      // 7ab: dup
      // 7ac: bipush 3
      // 7ad: bipush 1
      // 7ae: dup
      // 7af: pop2
      // 7b0: aload 4
      // 7b2: ldc2_w -6173035771566377401
      // 7b5: lload 1
      // 7b6: pop2
      // 7b7: pop2
      // 7b8: getfield org/rusherhack/client/impl/Module_8EDE0D.ǿ Lorg/rusherhack/core/setting/EnumSetting;
      // 7bb: aastore
      // 7bc: dup
      // 7bd: bipush 4
      // 7be: bipush 1
      // 7bf: dup
      // 7c0: pop2
      // 7c1: aload 4
      // 7c3: ldc2_w -6173287355139007768
      // 7c6: lload 1
      // 7c7: pop2
      // 7c8: pop2
      // 7c9: getfield org/rusherhack/client/impl/Module_8EDE0D.ћ Lorg/rusherhack/core/setting/EnumSetting;
      // 7cc: aastore
      // 7cd: dup
      // 7ce: bipush 5
      // 7cf: bipush 1
      // 7d0: dup
      // 7d1: pop2
      // 7d2: aload 4
      // 7d4: ldc2_w -6172400283528075817
      // 7d7: lload 1
      // 7d8: pop2
      // 7d9: pop2
      // 7da: getfield org/rusherhack/client/impl/Module_8EDE0D.ǆ Lorg/rusherhack/core/setting/ListSetting;
      // 7dd: aastore
      // 7de: dup
      // 7df: sipush 19112
      // 7e2: ldc2_w 1168322743710579489
      // 7e5: lload 1
      // 7e6: lxor
      // 7e7: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ec: bipush 1
      // 7ed: dup
      // 7ee: pop2
      // 7ef: aload 4
      // 7f1: ldc2_w -6167783952816017767
      // 7f4: lload 1
      // 7f5: pop2
      // 7f6: pop2
      // 7f7: getfield org/rusherhack/client/impl/Module_8EDE0D.Ȉ Lorg/rusherhack/core/setting/ListSetting;
      // 7fa: aastore
      // 7fb: dup
      // 7fc: sipush 5697
      // 7ff: ldc2_w 6423937059573573579
      // 802: lload 1
      // 803: lxor
      // 804: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 809: bipush 1
      // 80a: dup
      // 80b: pop2
      // 80c: aload 4
      // 80e: ldc2_w -6166226882380369984
      // 811: lload 1
      // 812: pop2
      // 813: pop2
      // 814: getfield org/rusherhack/client/impl/Module_8EDE0D.L Lorg/rusherhack/core/setting/ListSetting;
      // 817: aastore
      // 818: dup
      // 819: sipush 3029
      // 81c: ldc2_w 5430159918296349264
      // 81f: lload 1
      // 820: lxor
      // 821: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 826: bipush 1
      // 827: dup
      // 828: pop2
      // 829: aload 4
      // 82b: ldc2_w -6168182793019363142
      // 82e: lload 1
      // 82f: pop2
      // 830: pop2
      // 831: getfield org/rusherhack/client/impl/Module_8EDE0D.Ȍ Lorg/rusherhack/core/setting/ListSetting;
      // 834: aastore
      // 835: dup
      // 836: sipush 1007
      // 839: ldc2_w 5208940831993344616
      // 83c: lload 1
      // 83d: lxor
      // 83e: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 843: bipush 1
      // 844: dup
      // 845: pop2
      // 846: aload 4
      // 848: ldc2_w -6172021881510359394
      // 84b: lload 1
      // 84c: pop2
      // 84d: pop2
      // 84e: getfield org/rusherhack/client/impl/Module_8EDE0D.ɻ Lorg/rusherhack/core/setting/ListSetting;
      // 851: aastore
      // 852: dup
      // 853: sipush 5478
      // 856: ldc2_w 6302404865283892462
      // 859: lload 1
      // 85a: lxor
      // 85b: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 860: bipush 1
      // 861: dup
      // 862: pop2
      // 863: aload 4
      // 865: ldc2_w -6168558712686978512
      // 868: lload 1
      // 869: pop2
      // 86a: pop2
      // 86b: getfield org/rusherhack/client/impl/Module_8EDE0D.ŗ Lorg/rusherhack/core/setting/ListSetting;
      // 86e: aastore
      // 86f: dup
      // 870: sipush 623
      // 873: ldc2_w 4535285838529475567
      // 876: lload 1
      // 877: lxor
      // 878: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87d: bipush 1
      // 87e: dup
      // 87f: pop2
      // 880: aload 4
      // 882: ldc2_w -6174227858852707858
      // 885: lload 1
      // 886: pop2
      // 887: pop2
      // 888: getfield org/rusherhack/client/impl/Module_8EDE0D.ζ Lorg/rusherhack/core/setting/NumberSetting;
      // 88b: aastore
      // 88c: dup
      // 88d: sipush 24487
      // 890: ldc2_w 4023580614878785073
      // 893: lload 1
      // 894: lxor
      // 895: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89a: bipush 1
      // 89b: dup
      // 89c: pop2
      // 89d: aload 4
      // 89f: ldc2_w -6165463381073088942
      // 8a2: lload 1
      // 8a3: pop2
      // 8a4: pop2
      // 8a5: getfield org/rusherhack/client/impl/Module_8EDE0D.շ Lorg/rusherhack/core/setting/NumberSetting;
      // 8a8: aastore
      // 8a9: dup
      // 8aa: sipush 28295
      // 8ad: ldc2_w 7886090031315836681
      // 8b0: lload 1
      // 8b1: lxor
      // 8b2: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b7: bipush 1
      // 8b8: dup
      // 8b9: pop2
      // 8ba: aload 4
      // 8bc: ldc2_w -6169844093963574661
      // 8bf: lload 1
      // 8c0: pop2
      // 8c1: pop2
      // 8c2: getfield org/rusherhack/client/impl/Module_8EDE0D.Ӹ Lorg/rusherhack/core/setting/NumberSetting;
      // 8c5: aastore
      // 8c6: dup
      // 8c7: sipush 16761
      // 8ca: ldc2_w 1787415760267342072
      // 8cd: lload 1
      // 8ce: lxor
      // 8cf: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d4: bipush 1
      // 8d5: dup
      // 8d6: pop2
      // 8d7: aload 4
      // 8d9: ldc2_w -6169624823985433347
      // 8dc: lload 1
      // 8dd: pop2
      // 8de: pop2
      // 8df: getfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 8e2: aastore
      // 8e3: dup
      // 8e4: sipush 31734
      // 8e7: ldc2_w 5481842600541735541
      // 8ea: lload 1
      // 8eb: lxor
      // 8ec: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f1: bipush 1
      // 8f2: dup
      // 8f3: pop2
      // 8f4: aload 4
      // 8f6: ldc2_w -6168138461626032214
      // 8f9: lload 1
      // 8fa: pop2
      // 8fb: pop2
      // 8fc: getfield org/rusherhack/client/impl/Module_8EDE0D.Ո Lorg/rusherhack/core/setting/BooleanSetting;
      // 8ff: aastore
      // 900: ldc2_w -6167178014103046072
      // 903: lload 1
      // 904: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 909: ldc2_w -6172345153855227806
      // 90c: lload 1
      // 90d: pop2
      // 90e: pop2
      // 90f: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // 912: aload 4
      // 914: ldc2_w -6171437898300571907
      // 917: lload 1
      // 918: pop2
      // 919: pop2
      // 91a: getfield org/rusherhack/client/impl/Module_8EDE0D.ê Lorg/rusherhack/client/impl/C_D3C10E;
      // 91d: ldc2_w -6166365121247269445
      // 920: lload 1
      // 921: pop2
      // 922: pop2
      // 923: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 926: ldc2_w -6172345153855227806
      // 929: lload 1
      // 92a: pop2
      // 92b: pop2
      // 92c: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // 92f: aload 4
      // 931: ldc2_w -6173802508475708573
      // 934: lload 1
      // 935: pop2
      // 936: pop2
      // 937: getfield org/rusherhack/client/impl/Module_8EDE0D.Ŏ Lorg/rusherhack/client/impl/C_D00430;
      // 93a: ldc2_w -6166365121247269445
      // 93d: lload 1
      // 93e: pop2
      // 93f: pop2
      // 940: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 943: ldc2_w -6172345153855227806
      // 946: lload 1
      // 947: pop2
      // 948: pop2
      // 949: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // 94c: aload 4
      // 94e: ldc2_w -6167578542502096909
      // 951: lload 1
      // 952: pop2
      // 953: pop2
      // 954: getfield org/rusherhack/client/impl/Module_8EDE0D.ԣ Lorg/rusherhack/client/impl/C_A6B25B;
      // 957: ldc2_w -6166365121247269445
      // 95a: lload 1
      // 95b: pop2
      // 95c: pop2
      // 95d: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 960: new org/rusherhack/client/impl/C_238D57
      // 963: dup
      // 964: sipush 566
      // 967: ldc2_w 1103840331931114083
      // 96a: lload 1
      // 96b: lxor
      // 96c: pop2
      // 96d: pop
      // 96e: ldc_w "T:E0P!Y'B6"
      // 971: ldc2_w -6167746481317920625
      // 974: lload 1
      // 975: pop2
      // 976: pop2
      // 977: checkcast java/lang/String
      // 97a: pop
      // 97b: ldc_w "extrachest"
      // 97e: sipush 5417
      // 981: ldc2_w 5176845971216420209
      // 984: lload 1
      // 985: lxor
      // 986: pop2
      // 987: pop
      // 988: ldc_w "<enc:4cf1ba4e>"
      // 98b: ldc2_w -6169547984803802097
      // 98e: lload 1
      // 98f: pop2
      // 990: pop2
      // 991: checkcast java/lang/String
      // 994: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 997: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 99a: astore 10
      // 99c: new org/rusherhack/client/impl/C_238D57
      // 99f: dup
      // 9a0: sipush 11040
      // 9a3: ldc2_w 4747447816114598782
      // 9a6: lload 1
      // 9a7: lxor
      // 9a8: pop2
      // 9a9: pop
      // 9aa: ldc_w "T:E0P!Y'B6"
      // 9ad: ldc2_w -6167746481317920625
      // 9b0: lload 1
      // 9b1: pop2
      // 9b2: pop2
      // 9b3: checkcast java/lang/String
      // 9b6: pop
      // 9b7: ldc_w "extrachest"
      // 9ba: sipush 31266
      // 9bd: ldc2_w 8606397605926347332
      // 9c0: lload 1
      // 9c1: lxor
      // 9c2: pop2
      // 9c3: pop
      // 9c4: ldc_w "<enc:23368646>"
      // 9c7: ldc2_w -6169547984803802097
      // 9ca: lload 1
      // 9cb: pop2
      // 9cc: pop2
      // 9cd: checkcast java/lang/String
      // 9d0: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 9d3: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 9d6: astore 11
      // 9d8: new org/rusherhack/client/impl/C_238D57
      // 9db: dup
      // 9dc: sipush 11040
      // 9df: ldc2_w 4747447816114598782
      // 9e2: lload 1
      // 9e3: lxor
      // 9e4: pop2
      // 9e5: pop
      // 9e6: ldc_w "T:E0P!Y'B6"
      // 9e9: ldc2_w -6167746481317920625
      // 9ec: lload 1
      // 9ed: pop2
      // 9ee: pop2
      // 9ef: checkcast java/lang/String
      // 9f2: pop
      // 9f3: ldc_w "extrachest"
      // 9f6: sipush 18784
      // 9f9: ldc2_w 8599739245273780535
      // 9fc: lload 1
      // 9fd: lxor
      // 9fe: pop2
      // 9ff: pop
      // a00: ldc_w "<enc:4dc80b7a>"
      // a03: ldc2_w -6169547984803802097
      // a06: lload 1
      // a07: pop2
      // a08: pop2
      // a09: checkcast java/lang/String
      // a0c: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // a0f: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // a12: astore 6
      // a14: new org/rusherhack/client/impl/C_238D57
      // a17: dup
      // a18: sipush 11040
      // a1b: ldc2_w 4747447816114598782
      // a1e: lload 1
      // a1f: lxor
      // a20: pop2
      // a21: pop
      // a22: ldc_w "T:E0P!Y'B6"
      // a25: ldc2_w -6167746481317920625
      // a28: lload 1
      // a29: pop2
      // a2a: pop2
      // a2b: checkcast java/lang/String
      // a2e: pop
      // a2f: ldc_w "extrachest"
      // a32: sipush 26803
      // a35: ldc2_w 4414791469635317992
      // a38: lload 1
      // a39: lxor
      // a3a: pop2
      // a3b: pop
      // a3c: ldc_w "<enc:5882ff51>"
      // a3f: ldc2_w -6169547984803802097
      // a42: lload 1
      // a43: pop2
      // a44: pop2
      // a45: checkcast java/lang/String
      // a48: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // a4b: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // a4e: astore 7
      // a50: new org/rusherhack/client/impl/C_238D57
      // a53: dup
      // a54: sipush 11040
      // a57: ldc2_w 4747447816114598782
      // a5a: lload 1
      // a5b: lxor
      // a5c: pop2
      // a5d: pop
      // a5e: ldc_w "T:E0P!Y'B6"
      // a61: ldc2_w -6167746481317920625
      // a64: lload 1
      // a65: pop2
      // a66: pop2
      // a67: checkcast java/lang/String
      // a6a: pop
      // a6b: ldc_w "extrachest"
      // a6e: sipush 13564
      // a71: ldc2_w 5490071371695451299
      // a74: lload 1
      // a75: lxor
      // a76: pop2
      // a77: pop
      // a78: ldc_w "<enc:19601dc5>"
      // a7b: ldc2_w -6169547984803802097
      // a7e: lload 1
      // a7f: pop2
      // a80: pop2
      // a81: checkcast java/lang/String
      // a84: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // a87: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // a8a: astore 8
      // a8c: new org/rusherhack/client/impl/C_238D57
      // a8f: dup
      // a90: sipush 11040
      // a93: ldc2_w 4747447816114598782
      // a96: lload 1
      // a97: lxor
      // a98: pop2
      // a99: pop
      // a9a: ldc_w "T:E0P!Y'B6"
      // a9d: ldc2_w -6167746481317920625
      // aa0: lload 1
      // aa1: pop2
      // aa2: pop2
      // aa3: checkcast java/lang/String
      // aa6: pop
      // aa7: ldc_w "extrachest"
      // aaa: sipush 27916
      // aad: ldc2_w 3338252559161570630
      // ab0: lload 1
      // ab1: lxor
      // ab2: pop2
      // ab3: pop
      // ab4: ldc_w "<enc:ef3bc19>"
      // ab7: ldc2_w -6169547984803802097
      // aba: lload 1
      // abb: pop2
      // abc: pop2
      // abd: checkcast java/lang/String
      // ac0: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // ac3: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // ac6: astore 9
      // ac8: aload 10
      // aca: ldc2_w -6171739360851801054
      // acd: lload 1
      // ace: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad3: ldc2_w -6172637304466512261
      // ad6: lload 1
      // ad7: pop2
      // ad8: pop2
      // ad9: invokevirtual java/io/File.exists ()Z
      // adc: iload 3
      // add: ifeq bae
      // ae0: ifeq b9a
      // ae3: goto af3
      // ae6: ldc2_w -6169481561725032169
      // ae9: lload 1
      // aea: pop2
      // aeb: pop2
      // aec: checkcast net/minecraft/class_151
      // aef: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // af2: athrow
      // af3: aload 10
      // af5: dup
      // af6: dup_x1
      // af7: ldc2_w -6174128251574929764
      // afa: lload 1
      // afb: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b00: ldc2_w -6171930420666896823
      // b03: lload 1
      // b04: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b09: ldc2_w -6174036854309665317
      // b0c: lload 1
      // b0d: pop2
      // b0e: pop2
      // b0f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // b14: dup
      // b15: astore 0
      // b16: ldc2_w -6167657639842027496
      // b19: lload 1
      // b1a: pop2
      // b1b: pop2
      // b1c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // b21: ifeq b6a
      // b24: aload 0
      // b25: ldc2_w -6167114784811750235
      // b28: lload 1
      // b29: pop2
      // b2a: pop2
      // b2b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // b30: checkcast org/rusherhack/client/impl/C_F7B658
      // b33: astore 5
      // b35: aload 0
      // b36: aload 4
      // b38: ldc2_w -6166226882380369984
      // b3b: lload 1
      // b3c: pop2
      // b3d: pop2
      // b3e: getfield org/rusherhack/client/impl/Module_8EDE0D.L Lorg/rusherhack/core/setting/ListSetting;
      // b41: aload 5
      // b43: ldc2_w -6167277871721564115
      // b46: lload 1
      // b47: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4c: ldc2_w -6165575852949721953
      // b4f: lload 1
      // b50: pop2
      // b51: pop2
      // b52: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // b55: pop
      // b56: iload 3
      // b57: ifeq f3e
      // b5a: goto b16
      // b5d: ldc2_w -6169481561725032169
      // b60: lload 1
      // b61: pop2
      // b62: pop2
      // b63: checkcast net/minecraft/class_151
      // b66: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b69: athrow
      // b6a: ldc2_w -6168722760448969728
      // b6d: lload 1
      // b6e: pop2
      // b6f: pop2
      // b70: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // b73: ldc2_w -6166957733119851007
      // b76: lload 1
      // b77: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7c: ldc2_w -6173521552104354404
      // b7f: lload 1
      // b80: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b85: aload 4
      // b87: ldc2_w -6166226882380369984
      // b8a: lload 1
      // b8b: pop2
      // b8c: pop2
      // b8d: getfield org/rusherhack/client/impl/Module_8EDE0D.L Lorg/rusherhack/core/setting/ListSetting;
      // b90: ldc2_w -6165506021516257091
      // b93: lload 1
      // b94: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b99: pop
      // b9a: aload 11
      // b9c: ldc2_w -6171739360851801054
      // b9f: lload 1
      // ba0: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba5: ldc2_w -6172637304466512261
      // ba8: lload 1
      // ba9: pop2
      // baa: pop2
      // bab: invokevirtual java/io/File.exists ()Z
      // bae: iload 3
      // baf: ifeq c80
      // bb2: ifeq c6c
      // bb5: goto bc5
      // bb8: ldc2_w -6169481561725032169
      // bbb: lload 1
      // bbc: pop2
      // bbd: pop2
      // bbe: checkcast net/minecraft/class_151
      // bc1: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc4: athrow
      // bc5: aload 11
      // bc7: dup
      // bc8: dup_x1
      // bc9: ldc2_w -6174128251574929764
      // bcc: lload 1
      // bcd: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd2: ldc2_w -6171930420666896823
      // bd5: lload 1
      // bd6: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdb: ldc2_w -6174036854309665317
      // bde: lload 1
      // bdf: pop2
      // be0: pop2
      // be1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // be6: dup
      // be7: astore 0
      // be8: ldc2_w -6167657639842027496
      // beb: lload 1
      // bec: pop2
      // bed: pop2
      // bee: invokeinterface java/util/Iterator.hasNext ()Z 1
      // bf3: ifeq c3c
      // bf6: aload 0
      // bf7: ldc2_w -6167114784811750235
      // bfa: lload 1
      // bfb: pop2
      // bfc: pop2
      // bfd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // c02: checkcast org/rusherhack/client/impl/C_F7B658
      // c05: astore 5
      // c07: aload 0
      // c08: aload 4
      // c0a: ldc2_w -6168182793019363142
      // c0d: lload 1
      // c0e: pop2
      // c0f: pop2
      // c10: getfield org/rusherhack/client/impl/Module_8EDE0D.Ȍ Lorg/rusherhack/core/setting/ListSetting;
      // c13: aload 5
      // c15: ldc2_w -6167277871721564115
      // c18: lload 1
      // c19: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1e: ldc2_w -6165575852949721953
      // c21: lload 1
      // c22: pop2
      // c23: pop2
      // c24: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // c27: pop
      // c28: iload 3
      // c29: ifeq f3e
      // c2c: goto be8
      // c2f: ldc2_w -6169481561725032169
      // c32: lload 1
      // c33: pop2
      // c34: pop2
      // c35: checkcast net/minecraft/class_151
      // c38: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c3b: athrow
      // c3c: ldc2_w -6168722760448969728
      // c3f: lload 1
      // c40: pop2
      // c41: pop2
      // c42: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // c45: ldc2_w -6166957733119851007
      // c48: lload 1
      // c49: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4e: ldc2_w -6173521552104354404
      // c51: lload 1
      // c52: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c57: aload 4
      // c59: ldc2_w -6168182793019363142
      // c5c: lload 1
      // c5d: pop2
      // c5e: pop2
      // c5f: getfield org/rusherhack/client/impl/Module_8EDE0D.Ȍ Lorg/rusherhack/core/setting/ListSetting;
      // c62: ldc2_w -6165506021516257091
      // c65: lload 1
      // c66: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6b: pop
      // c6c: aload 6
      // c6e: ldc2_w -6171739360851801054
      // c71: lload 1
      // c72: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c77: ldc2_w -6172637304466512261
      // c7a: lload 1
      // c7b: pop2
      // c7c: pop2
      // c7d: invokevirtual java/io/File.exists ()Z
      // c80: iload 3
      // c81: ifeq d52
      // c84: ifeq d3e
      // c87: goto c97
      // c8a: ldc2_w -6169481561725032169
      // c8d: lload 1
      // c8e: pop2
      // c8f: pop2
      // c90: checkcast net/minecraft/class_151
      // c93: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c96: athrow
      // c97: aload 6
      // c99: dup
      // c9a: dup_x1
      // c9b: ldc2_w -6174128251574929764
      // c9e: lload 1
      // c9f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca4: ldc2_w -6171930420666896823
      // ca7: lload 1
      // ca8: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cad: ldc2_w -6174036854309665317
      // cb0: lload 1
      // cb1: pop2
      // cb2: pop2
      // cb3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // cb8: dup
      // cb9: astore 0
      // cba: ldc2_w -6167657639842027496
      // cbd: lload 1
      // cbe: pop2
      // cbf: pop2
      // cc0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // cc5: ifeq d0e
      // cc8: aload 0
      // cc9: ldc2_w -6167114784811750235
      // ccc: lload 1
      // ccd: pop2
      // cce: pop2
      // ccf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // cd4: checkcast org/rusherhack/client/impl/C_F7B658
      // cd7: astore 5
      // cd9: aload 0
      // cda: aload 4
      // cdc: ldc2_w -6172400283528075817
      // cdf: lload 1
      // ce0: pop2
      // ce1: pop2
      // ce2: getfield org/rusherhack/client/impl/Module_8EDE0D.ǆ Lorg/rusherhack/core/setting/ListSetting;
      // ce5: aload 5
      // ce7: ldc2_w -6167277871721564115
      // cea: lload 1
      // ceb: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf0: ldc2_w -6165575852949721953
      // cf3: lload 1
      // cf4: pop2
      // cf5: pop2
      // cf6: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // cf9: pop
      // cfa: iload 3
      // cfb: ifeq f3e
      // cfe: goto cba
      // d01: ldc2_w -6169481561725032169
      // d04: lload 1
      // d05: pop2
      // d06: pop2
      // d07: checkcast net/minecraft/class_151
      // d0a: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0d: athrow
      // d0e: ldc2_w -6168722760448969728
      // d11: lload 1
      // d12: pop2
      // d13: pop2
      // d14: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // d17: ldc2_w -6166957733119851007
      // d1a: lload 1
      // d1b: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d20: ldc2_w -6173521552104354404
      // d23: lload 1
      // d24: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d29: aload 4
      // d2b: ldc2_w -6172400283528075817
      // d2e: lload 1
      // d2f: pop2
      // d30: pop2
      // d31: getfield org/rusherhack/client/impl/Module_8EDE0D.ǆ Lorg/rusherhack/core/setting/ListSetting;
      // d34: ldc2_w -6165506021516257091
      // d37: lload 1
      // d38: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3d: pop
      // d3e: aload 7
      // d40: ldc2_w -6171739360851801054
      // d43: lload 1
      // d44: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d49: ldc2_w -6172637304466512261
      // d4c: lload 1
      // d4d: pop2
      // d4e: pop2
      // d4f: invokevirtual java/io/File.exists ()Z
      // d52: iload 3
      // d53: ifeq e24
      // d56: ifeq e10
      // d59: goto d69
      // d5c: ldc2_w -6169481561725032169
      // d5f: lload 1
      // d60: pop2
      // d61: pop2
      // d62: checkcast net/minecraft/class_151
      // d65: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d68: athrow
      // d69: aload 7
      // d6b: dup
      // d6c: dup_x1
      // d6d: ldc2_w -6174128251574929764
      // d70: lload 1
      // d71: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d76: ldc2_w -6171930420666896823
      // d79: lload 1
      // d7a: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7f: ldc2_w -6174036854309665317
      // d82: lload 1
      // d83: pop2
      // d84: pop2
      // d85: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // d8a: dup
      // d8b: astore 0
      // d8c: ldc2_w -6167657639842027496
      // d8f: lload 1
      // d90: pop2
      // d91: pop2
      // d92: invokeinterface java/util/Iterator.hasNext ()Z 1
      // d97: ifeq de0
      // d9a: aload 0
      // d9b: ldc2_w -6167114784811750235
      // d9e: lload 1
      // d9f: pop2
      // da0: pop2
      // da1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // da6: checkcast org/rusherhack/client/impl/C_F7B658
      // da9: astore 5
      // dab: aload 0
      // dac: aload 4
      // dae: ldc2_w -6167783952816017767
      // db1: lload 1
      // db2: pop2
      // db3: pop2
      // db4: getfield org/rusherhack/client/impl/Module_8EDE0D.Ȉ Lorg/rusherhack/core/setting/ListSetting;
      // db7: aload 5
      // db9: ldc2_w -6167277871721564115
      // dbc: lload 1
      // dbd: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc2: ldc2_w -6165575852949721953
      // dc5: lload 1
      // dc6: pop2
      // dc7: pop2
      // dc8: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // dcb: pop
      // dcc: iload 3
      // dcd: ifeq f3e
      // dd0: goto d8c
      // dd3: ldc2_w -6169481561725032169
      // dd6: lload 1
      // dd7: pop2
      // dd8: pop2
      // dd9: checkcast net/minecraft/class_151
      // ddc: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ddf: athrow
      // de0: ldc2_w -6168722760448969728
      // de3: lload 1
      // de4: pop2
      // de5: pop2
      // de6: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // de9: ldc2_w -6166957733119851007
      // dec: lload 1
      // ded: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df2: ldc2_w -6173521552104354404
      // df5: lload 1
      // df6: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dfb: aload 4
      // dfd: ldc2_w -6167783952816017767
      // e00: lload 1
      // e01: pop2
      // e02: pop2
      // e03: getfield org/rusherhack/client/impl/Module_8EDE0D.Ȉ Lorg/rusherhack/core/setting/ListSetting;
      // e06: ldc2_w -6165506021516257091
      // e09: lload 1
      // e0a: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0f: pop
      // e10: aload 8
      // e12: ldc2_w -6171739360851801054
      // e15: lload 1
      // e16: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1b: ldc2_w -6172637304466512261
      // e1e: lload 1
      // e1f: pop2
      // e20: pop2
      // e21: invokevirtual java/io/File.exists ()Z
      // e24: iload 3
      // e25: ifeq f0a
      // e28: ifeq ee2
      // e2b: goto e3b
      // e2e: ldc2_w -6169481561725032169
      // e31: lload 1
      // e32: pop2
      // e33: pop2
      // e34: checkcast net/minecraft/class_151
      // e37: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e3a: athrow
      // e3b: aload 8
      // e3d: dup
      // e3e: dup_x1
      // e3f: ldc2_w -6174128251574929764
      // e42: lload 1
      // e43: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e48: ldc2_w -6171930420666896823
      // e4b: lload 1
      // e4c: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e51: ldc2_w -6174036854309665317
      // e54: lload 1
      // e55: pop2
      // e56: pop2
      // e57: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // e5c: dup
      // e5d: astore 0
      // e5e: ldc2_w -6167657639842027496
      // e61: lload 1
      // e62: pop2
      // e63: pop2
      // e64: invokeinterface java/util/Iterator.hasNext ()Z 1
      // e69: ifeq eb2
      // e6c: aload 0
      // e6d: ldc2_w -6167114784811750235
      // e70: lload 1
      // e71: pop2
      // e72: pop2
      // e73: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // e78: checkcast org/rusherhack/client/impl/C_F7B658
      // e7b: astore 5
      // e7d: aload 0
      // e7e: aload 4
      // e80: ldc2_w -6172021881510359394
      // e83: lload 1
      // e84: pop2
      // e85: pop2
      // e86: getfield org/rusherhack/client/impl/Module_8EDE0D.ɻ Lorg/rusherhack/core/setting/ListSetting;
      // e89: aload 5
      // e8b: ldc2_w -6167277871721564115
      // e8e: lload 1
      // e8f: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e94: ldc2_w -6165575852949721953
      // e97: lload 1
      // e98: pop2
      // e99: pop2
      // e9a: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // e9d: pop
      // e9e: iload 3
      // e9f: ifeq f3e
      // ea2: goto e5e
      // ea5: ldc2_w -6169481561725032169
      // ea8: lload 1
      // ea9: pop2
      // eaa: pop2
      // eab: checkcast net/minecraft/class_151
      // eae: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // eb1: athrow
      // eb2: ldc2_w -6168722760448969728
      // eb5: lload 1
      // eb6: pop2
      // eb7: pop2
      // eb8: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // ebb: ldc2_w -6166957733119851007
      // ebe: lload 1
      // ebf: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec4: ldc2_w -6173521552104354404
      // ec7: lload 1
      // ec8: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ecd: aload 4
      // ecf: ldc2_w -6172021881510359394
      // ed2: lload 1
      // ed3: pop2
      // ed4: pop2
      // ed5: getfield org/rusherhack/client/impl/Module_8EDE0D.ɻ Lorg/rusherhack/core/setting/ListSetting;
      // ed8: ldc2_w -6165506021516257091
      // edb: lload 1
      // edc: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee1: pop
      // ee2: aload 9
      // ee4: iload 3
      // ee5: ifeq f2a
      // ee8: ldc2_w -6171739360851801054
      // eeb: lload 1
      // eec: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef1: ldc2_w -6172637304466512261
      // ef4: lload 1
      // ef5: pop2
      // ef6: pop2
      // ef7: invokevirtual java/io/File.exists ()Z
      // efa: goto f0a
      // efd: ldc2_w -6169481561725032169
      // f00: lload 1
      // f01: pop2
      // f02: pop2
      // f03: checkcast net/minecraft/class_151
      // f06: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f09: athrow
      // f0a: ifeq fc4
      // f0d: aload 9
      // f0f: dup
      // f10: dup_x1
      // f11: ldc2_w -6174128251574929764
      // f14: lload 1
      // f15: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f1a: goto f2a
      // f1d: ldc2_w -6169481561725032169
      // f20: lload 1
      // f21: pop2
      // f22: pop2
      // f23: checkcast net/minecraft/class_151
      // f26: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f29: athrow
      // f2a: ldc2_w -6171930420666896823
      // f2d: lload 1
      // f2e: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f33: ldc2_w -6174036854309665317
      // f36: lload 1
      // f37: pop2
      // f38: pop2
      // f39: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // f3e: dup
      // f3f: astore 0
      // f40: ldc2_w -6167657639842027496
      // f43: lload 1
      // f44: pop2
      // f45: pop2
      // f46: invokeinterface java/util/Iterator.hasNext ()Z 1
      // f4b: ifeq f94
      // f4e: aload 0
      // f4f: ldc2_w -6167114784811750235
      // f52: lload 1
      // f53: pop2
      // f54: pop2
      // f55: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // f5a: checkcast org/rusherhack/client/impl/C_F7B658
      // f5d: astore 5
      // f5f: iload 3
      // f60: ifeq fc4
      // f63: aload 0
      // f64: aload 4
      // f66: ldc2_w -6168558712686978512
      // f69: lload 1
      // f6a: pop2
      // f6b: pop2
      // f6c: getfield org/rusherhack/client/impl/Module_8EDE0D.ŗ Lorg/rusherhack/core/setting/ListSetting;
      // f6f: aload 5
      // f71: ldc2_w -6167277871721564115
      // f74: lload 1
      // f75: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7a: ldc2_w -6165575852949721953
      // f7d: lload 1
      // f7e: pop2
      // f7f: pop2
      // f80: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // f83: pop
      // f84: goto f40
      // f87: ldc2_w -6169481561725032169
      // f8a: lload 1
      // f8b: pop2
      // f8c: pop2
      // f8d: checkcast net/minecraft/class_151
      // f90: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f93: athrow
      // f94: ldc2_w -6168722760448969728
      // f97: lload 1
      // f98: pop2
      // f99: pop2
      // f9a: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // f9d: ldc2_w -6166957733119851007
      // fa0: lload 1
      // fa1: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fa6: ldc2_w -6173521552104354404
      // fa9: lload 1
      // faa: invokedynamic ß (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // faf: aload 4
      // fb1: ldc2_w -6168558712686978512
      // fb4: lload 1
      // fb5: pop2
      // fb6: pop2
      // fb7: getfield org/rusherhack/client/impl/Module_8EDE0D.ŗ Lorg/rusherhack/core/setting/ListSetting;
      // fba: ldc2_w -6165506021516257091
      // fbd: lload 1
      // fbe: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8EDE0D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fc3: pop
      // fc4: iload 3
      // fc5: ifne fff
      // fc8: ldc2_w -6172681873178288826
      // fcb: lload 1
      // fcc: pop2
      // fcd: pop2
      // fce: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // fd1: ifeq ff5
      // fd4: goto fe4
      // fd7: ldc2_w -6169481561725032169
      // fda: lload 1
      // fdb: pop2
      // fdc: pop2
      // fdd: checkcast net/minecraft/class_151
      // fe0: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // fe3: athrow
      // fe4: bipush 0
      // fe5: goto ff6
      // fe8: ldc2_w -6169481561725032169
      // feb: lload 1
      // fec: pop2
      // fed: pop2
      // fee: checkcast net/minecraft/class_151
      // ff1: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ff4: athrow
      // ff5: bipush 1
      // ff6: ldc2_w -6174329735399340716
      // ff9: lload 1
      // ffa: pop2
      // ffb: pop2
      // ffc: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // fff: return
   }

   @Subscribe
   private void Ϗ(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 003: ldc2_w 85001561427805
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8491137760138100963
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w 8489820188420925394
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w 8490880513111429006
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 028: dup
      // 029: astore 0
      // 02a: instanceof net/minecraft/class_465
      // 02d: iload 4
      // 02f: ifeq 064
      // 032: ifeq 06d
      // 035: goto 045
      // 038: ldc2_w 8498001008675157656
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: aload 0
      // 046: checkcast net/minecraft/class_465
      // 049: pop
      // 04a: aload 1
      // 04b: ldc2_w 8494932910922568379
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 054: goto 064
      // 057: ldc2_w 8498001008675157656
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: bipush 2
      // 065: bipush 3
      // 066: ixor
      // 067: dup
      // 068: dup
      // 069: pop2
      // 06a: if_icmpeq 07b
      // 06d: return
      // 06e: ldc2_w 8498001008675157656
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: aload 5
      // 07d: iload 4
      // 07f: ifeq 106
      // 082: ldc2_w 8490559498240878858
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 08b: ifnull 104
      // 08e: goto 09e
      // 091: ldc2_w 8498001008675157656
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: aload 5
      // 0a0: iload 4
      // 0a2: ifeq 106
      // 0a5: goto 0b5
      // 0a8: ldc2_w 8498001008675157656
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: ldc2_w 8490559498240878858
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 0be: ldc2_w 8492000391459292735
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokevirtual net/minecraft/class_339.method_49606 ()Z
      // 0c7: ifne 104
      // 0ca: goto 0da
      // 0cd: ldc2_w 8498001008675157656
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: aload 5
      // 0dc: ldc2_w 8490559498240878858
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 0e5: bipush 5
      // 0e6: bipush 3
      // 0e7: ishr
      // 0e8: bipush 1
      // 0e9: dup
      // 0ea: pop2
      // 0eb: ldc2_w 8493427384893575568
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual net/minecraft/class_342.method_25365 (Z)V
      // 0f4: goto 104
      // 0f7: ldc2_w 8498001008675157656
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 5
      // 106: ldc2_w 8494550522527792233
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: getfield org/rusherhack/client/impl/Module_8EDE0D.х Lnet/minecraft/class_4185;
      // 10f: iload 4
      // 111: ifeq 198
      // 114: ifnull 18d
      // 117: goto 127
      // 11a: ldc2_w 8498001008675157656
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: aload 5
      // 129: ldc2_w 8494550522527792233
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: getfield org/rusherhack/client/impl/Module_8EDE0D.х Lnet/minecraft/class_4185;
      // 132: iload 4
      // 134: ifeq 198
      // 137: goto 147
      // 13a: ldc2_w 8498001008675157656
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: ldc2_w 8492991957330192371
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual net/minecraft/class_339.method_49606 ()Z
      // 150: ifne 18d
      // 153: goto 163
      // 156: ldc2_w 8498001008675157656
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast net/minecraft/class_151
      // 15f: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 162: athrow
      // 163: aload 5
      // 165: ldc2_w 8494550522527792233
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: getfield org/rusherhack/client/impl/Module_8EDE0D.х Lnet/minecraft/class_4185;
      // 16e: bipush 2
      // 16f: bipush 5
      // 170: iand
      // 171: bipush 1
      // 172: dup
      // 173: pop2
      // 174: ldc2_w 8496608114564397960
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: invokevirtual net/minecraft/class_339.method_25365 (Z)V
      // 17d: goto 18d
      // 180: ldc2_w 8498001008675157656
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: checkcast net/minecraft/class_151
      // 189: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18c: athrow
      // 18d: aload 5
      // 18f: ldc2_w 8491812424195937650
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: getfield org/rusherhack/client/impl/Module_8EDE0D.կ Lnet/minecraft/class_4185;
      // 198: iload 4
      // 19a: ifeq 1cb
      // 19d: ifnull 216
      // 1a0: goto 1b0
      // 1a3: ldc2_w 8498001008675157656
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast net/minecraft/class_151
      // 1ac: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1af: athrow
      // 1b0: aload 5
      // 1b2: ldc2_w 8491812424195937650
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getfield org/rusherhack/client/impl/Module_8EDE0D.կ Lnet/minecraft/class_4185;
      // 1bb: goto 1cb
      // 1be: ldc2_w 8498001008675157656
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast net/minecraft/class_151
      // 1c7: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ca: athrow
      // 1cb: iload 4
      // 1cd: ifeq 207
      // 1d0: ldc2_w 8492991957330192371
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokevirtual net/minecraft/class_339.method_49606 ()Z
      // 1d9: ifne 216
      // 1dc: goto 1ec
      // 1df: ldc2_w 8498001008675157656
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast net/minecraft/class_151
      // 1e8: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1eb: athrow
      // 1ec: aload 5
      // 1ee: ldc2_w 8491812424195937650
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: getfield org/rusherhack/client/impl/Module_8EDE0D.կ Lnet/minecraft/class_4185;
      // 1f7: goto 207
      // 1fa: ldc2_w 8498001008675157656
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: checkcast net/minecraft/class_151
      // 203: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 206: athrow
      // 207: bipush 3
      // 208: bipush 4
      // 209: iand
      // 20a: bipush 1
      // 20b: dup
      // 20c: pop2
      // 20d: ldc2_w 8496608114564397960
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: invokevirtual net/minecraft/class_339.method_25365 (Z)V
      // 216: return
   }

   @Subscribe
   private void ԁ(EventScreen$BuildButtons param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 003: ldc2_w 57281143851256
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -990279187129176472
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -975754041655124094
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen.getScreen ()Lnet/minecraft/class_437;
      // 021: dup
      // 022: astore 5
      // 024: iload 4
      // 026: ifne 051
      // 029: instanceof net/minecraft/class_465
      // 02c: ifeq 059
      // 02f: goto 03f
      // 032: ldc2_w -987537695807180483
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w -987537695807180483
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_465
      // 054: dup
      // 055: astore 0
      // 056: goto 05a
      // 059: return
      // 05a: instanceof net/minecraft/class_481
      // 05d: ifeq 06e
      // 060: return
      // 061: ldc2_w -987537695807180483
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: aload 0
      // 06f: checkcast org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen
      // 072: astore 5
      // 074: aload 1
      // 075: ldc2_w -987695214405694249
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07e: ldc2_w -974658072643671396
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 087: checkcast java/lang/Boolean
      // 08a: ldc2_w -987834158917167391
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 093: iload 4
      // 095: ifne 265
      // 098: ifeq 246
      // 09b: goto 0ab
      // 09e: ldc2_w -987537695807180483
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: aload 1
      // 0ac: ldc2_w -976718483572920657
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 0b5: iload 4
      // 0b7: ifne 0f7
      // 0ba: goto 0ca
      // 0bd: ldc2_w -987537695807180483
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: ifnull 103
      // 0cd: goto 0dd
      // 0d0: ldc2_w -987537695807180483
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: aload 1
      // 0de: ldc2_w -976718483572920657
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 0e7: goto 0f7
      // 0ea: ldc2_w -987537695807180483
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast net/minecraft/class_151
      // 0f3: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f6: athrow
      // 0f7: ldc2_w -988733252358038127
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 100: goto 106
      // 103: ldc_w ""
      // 106: astore 7
      // 108: aload 5
      // 10a: ldc2_w -986292849844423855
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageWidth ()I 1
      // 115: istore 6
      // 117: bipush 3
      // 118: bipush 2
      // 119: ishr
      // 11a: bipush 1
      // 11b: dup
      // 11c: pop2
      // 11d: istore 8
      // 11f: new net/minecraft/class_342
      // 122: aload 1
      // 123: dup_x1
      // 124: dup_x2
      // 125: dup
      // 126: pop2
      // 127: dup
      // 128: ldc2_w -975980204681830281
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 131: ldc2_w -990044599748271984
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getfield net/minecraft/class_310.field_1772 Lnet/minecraft/class_327;
      // 13a: aload 0
      // 13b: ldc2_w -988263120801969554
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: getfield net/minecraft/class_437.field_22789 I
      // 144: bipush 2
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: idiv
      // 149: iload 6
      // 14b: bipush 2
      // 14c: bipush 1
      // 14d: dup
      // 14e: pop2
      // 14f: idiv
      // 150: isub
      // 151: aload 0
      // 152: ldc2_w -974594594852763772
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: getfield net/minecraft/class_437.field_22790 I
      // 15b: bipush 2
      // 15c: bipush 1
      // 15d: dup
      // 15e: pop2
      // 15f: idiv
      // 160: aload 5
      // 162: ldc2_w -977257169441333664
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageHeight ()I 1
      // 16d: bipush 2
      // 16e: bipush 1
      // 16f: dup
      // 170: pop2
      // 171: idiv
      // 172: isub
      // 173: sipush 12562
      // 176: ldc2_w 4030208346751129781
      // 179: lload 2
      // 17a: lxor
      // 17b: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: bipush 1
      // 181: dup
      // 182: pop2
      // 183: isub
      // 184: iload 8
      // 186: iadd
      // 187: iload 6
      // 189: sipush 15339
      // 18c: ldc2_w 5425148334220464722
      // 18f: lload 2
      // 190: lxor
      // 191: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: bipush 1
      // 197: dup
      // 198: pop2
      // 199: sipush 4711
      // 19c: ldc2_w 3620262668580524555
      // 19f: lload 2
      // 1a0: lxor
      // 1a1: pop2
      // 1a2: pop
      // 1a3: ldc_w "b'P0R*"
      // 1a6: ldc2_w -986897694755317595
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast java/lang/String
      // 1af: pop
      // 1b0: ldc_w "Search"
      // 1b3: ldc2_w -990530863150990447
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast java/lang/String
      // 1bc: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1bf: invokespecial net/minecraft/class_342.<init> (Lnet/minecraft/class_327;IIIILnet/minecraft/class_2561;)V
      // 1c2: ldc2_w -976718483572920657
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: putfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 1cb: iload 4
      // 1cd: ifne 212
      // 1d0: ldc2_w -987241662776099118
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getfield org/rusherhack/client/impl/Module_8EDE0D.И Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d9: ldc2_w -974658072643671396
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e2: checkcast java/lang/Boolean
      // 1e5: ldc2_w -987834158917167391
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ee: ifeq 229
      // 1f1: goto 201
      // 1f4: ldc2_w -987537695807180483
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast net/minecraft/class_151
      // 1fd: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 200: athrow
      // 201: aload 1
      // 202: goto 212
      // 205: ldc2_w -987537695807180483
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: ldc2_w -976718483572920657
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 21b: aload 7
      // 21d: ldc2_w -976902357183162472
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: checkcast java/lang/String
      // 226: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 229: aload 0
      // 22a: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 22d: aload 1
      // 22e: ldc2_w -976718483572920657
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 237: ldc2_w -972977346715154572
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: checkcast net/minecraft/class_364
      // 240: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 245: pop
      // 246: aload 1
      // 247: ldc2_w -987476615324779965
      // 24a: lload 2
      // 24b: pop2
      // 24c: pop2
      // 24d: getfield org/rusherhack/client/impl/Module_8EDE0D.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 250: ldc2_w -974658072643671396
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 259: checkcast java/lang/Boolean
      // 25c: ldc2_w -987834158917167391
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 265: iload 4
      // 267: ifne 29b
      // 26a: ifeq 50b
      // 26d: goto 27d
      // 270: ldc2_w -987537695807180483
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: checkcast net/minecraft/class_151
      // 279: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27c: athrow
      // 27d: aload 1
      // 27e: aload 0
      // 27f: ldc2_w -976370150531757362
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: checkcast net/minecraft/class_437
      // 288: invokevirtual org/rusherhack/client/impl/Module_8EDE0D.ψ (Lnet/minecraft/class_437;)Z
      // 28b: goto 29b
      // 28e: ldc2_w -987537695807180483
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: checkcast net/minecraft/class_151
      // 297: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29a: athrow
      // 29b: ifeq 50b
      // 29e: sipush 28880
      // 2a1: ldc2_w 5023351521970811040
      // 2a4: lload 2
      // 2a5: lxor
      // 2a6: pop2
      // 2a7: pop
      // 2a8: ldc_w "f,P9Y"
      // 2ab: ldc2_w -987613994491671515
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: checkcast java/lang/String
      // 2b4: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 2b7: ldc2_w -990530863150990447
      // 2ba: lload 2
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: checkcast java/lang/String
      // 2c0: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2c3: aload 1
      // 2c4: dup_x1
      // 2c5: invokedynamic onPress (Lorg/rusherhack/client/impl/Module_8EDE0D;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, org/rusherhack/client/impl/Module_8EDE0D.lambda$onScreenInit$9 (Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 2ca: ldc2_w -988343600360689391
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: checkcast net/minecraft/class_4185$class_4241
      // 2d3: checkcast net/minecraft/class_2561
      // 2d6: invokestatic net/minecraft/class_4185.method_46430 (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 2d9: sipush 25875
      // 2dc: ldc2_w 5120728961575161023
      // 2df: lload 2
      // 2e0: lxor
      // 2e1: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: bipush 2
      // 2e7: bipush 3
      // 2e8: ixor
      // 2e9: dup
      // 2ea: ldc2_w -975980204681830281
      // 2ed: lload 2
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f3: ldc2_w -990044599748271984
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: getfield net/minecraft/class_310.field_1772 Lnet/minecraft/class_327;
      // 2fc: ldc2_w -976937608199438140
      // 2ff: lload 2
      // 300: pop2
      // 301: pop2
      // 302: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 305: pop
      // 306: pop2
      // 307: sipush 12386
      // 30a: ldc2_w 6343319356233243079
      // 30d: lload 2
      // 30e: lxor
      // 30f: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: bipush 1
      // 315: dup
      // 316: pop2
      // 317: sipush 10448
      // 31a: ldc2_w 4763634155510579582
      // 31d: lload 2
      // 31e: lxor
      // 31f: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: bipush 1
      // 325: dup
      // 326: pop2
      // 327: iadd
      // 328: ldc2_w -972795545088702844
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: invokevirtual net/minecraft/class_4185$class_7840.method_46437 (II)Lnet/minecraft/class_4185$class_7840;
      // 331: aload 0
      // 332: ldc2_w -988263120801969554
      // 335: lload 2
      // 336: pop2
      // 337: pop2
      // 338: getfield net/minecraft/class_437.field_22789 I
      // 33b: bipush 2
      // 33c: bipush 1
      // 33d: dup
      // 33e: pop2
      // 33f: idiv
      // 340: aload 5
      // 342: ldc2_w -986292849844423855
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageWidth ()I 1
      // 34d: bipush 2
      // 34e: bipush 1
      // 34f: dup
      // 350: pop2
      // 351: idiv
      // 352: iadd
      // 353: aload 0
      // 354: ldc2_w -974594594852763772
      // 357: lload 2
      // 358: pop2
      // 359: pop2
      // 35a: getfield net/minecraft/class_437.field_22790 I
      // 35d: bipush 2
      // 35e: bipush 1
      // 35f: dup
      // 360: pop2
      // 361: idiv
      // 362: aload 5
      // 364: ldc2_w -977257169441333664
      // 367: lload 2
      // 368: pop2
      // 369: pop2
      // 36a: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageHeight ()I 1
      // 36f: bipush 2
      // 370: bipush 1
      // 371: dup
      // 372: pop2
      // 373: idiv
      // 374: isub
      // 375: ldc2_w -987737416095831457
      // 378: lload 2
      // 379: pop2
      // 37a: pop2
      // 37b: invokevirtual net/minecraft/class_4185$class_7840.method_46433 (II)Lnet/minecraft/class_4185$class_7840;
      // 37e: ldc2_w -973986355756999048
      // 381: lload 2
      // 382: pop2
      // 383: pop2
      // 384: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 387: ldc2_w -973477639000550697
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: putfield org/rusherhack/client/impl/Module_8EDE0D.կ Lnet/minecraft/class_4185;
      // 390: sipush 30897
      // 393: ldc2_w 3421093576176072898
      // 396: lload 2
      // 397: lxor
      // 398: pop2
      // 399: pop
      // 39a: ldc_w "<enc:4c5afa2d>"
      // 39d: ldc2_w -986897694755317595
      // 3a0: lload 2
      // 3a1: pop2
      // 3a2: pop2
      // 3a3: checkcast java/lang/String
      // 3a6: pop
      // 3a7: ldc_w "\r'_!\u000bvRwP$PpU|"
      // 3aa: ldc2_w -990530863150990447
      // 3ad: lload 2
      // 3ae: pop2
      // 3af: pop2
      // 3b0: checkcast java/lang/String
      // 3b3: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 3b6: aload 1
      // 3b7: dup_x1
      // 3b8: invokedynamic onPress (Lorg/rusherhack/client/impl/Module_8EDE0D;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, org/rusherhack/client/impl/Module_8EDE0D.lambda$onScreenInit$10 (Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 3bd: ldc2_w -988343600360689391
      // 3c0: lload 2
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: checkcast net/minecraft/class_4185$class_4241
      // 3c6: checkcast net/minecraft/class_2561
      // 3c9: invokestatic net/minecraft/class_4185.method_46430 (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 3cc: sipush 6176
      // 3cf: ldc2_w 9007251637300785537
      // 3d2: lload 2
      // 3d3: lxor
      // 3d4: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: bipush 3
      // 3da: bipush 5
      // 3db: iand
      // 3dc: dup
      // 3dd: ldc2_w -975980204681830281
      // 3e0: lload 2
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e6: ldc2_w -990044599748271984
      // 3e9: lload 2
      // 3ea: pop2
      // 3eb: pop2
      // 3ec: getfield net/minecraft/class_310.field_1772 Lnet/minecraft/class_327;
      // 3ef: ldc2_w -976937608199438140
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 3f8: pop
      // 3f9: pop2
      // 3fa: sipush 1007
      // 3fd: ldc2_w 5208965546475383362
      // 400: lload 2
      // 401: lxor
      // 402: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: bipush 1
      // 408: dup
      // 409: pop2
      // 40a: sipush 19112
      // 40d: ldc2_w 1168299129142813451
      // 410: lload 2
      // 411: lxor
      // 412: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: bipush 1
      // 418: dup
      // 419: pop2
      // 41a: iadd
      // 41b: ldc2_w -972795545088702844
      // 41e: lload 2
      // 41f: pop2
      // 420: pop2
      // 421: invokevirtual net/minecraft/class_4185$class_7840.method_46437 (II)Lnet/minecraft/class_4185$class_7840;
      // 424: aload 0
      // 425: ldc2_w -988263120801969554
      // 428: lload 2
      // 429: pop2
      // 42a: pop2
      // 42b: getfield net/minecraft/class_437.field_22789 I
      // 42e: bipush 2
      // 42f: bipush 1
      // 430: dup
      // 431: pop2
      // 432: idiv
      // 433: aload 5
      // 435: ldc2_w -986292849844423855
      // 438: lload 2
      // 439: pop2
      // 43a: pop2
      // 43b: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageWidth ()I 1
      // 440: bipush 2
      // 441: bipush 1
      // 442: dup
      // 443: pop2
      // 444: idiv
      // 445: iadd
      // 446: aload 0
      // 447: ldc2_w -974594594852763772
      // 44a: lload 2
      // 44b: pop2
      // 44c: pop2
      // 44d: getfield net/minecraft/class_437.field_22790 I
      // 450: bipush 2
      // 451: bipush 1
      // 452: dup
      // 453: pop2
      // 454: idiv
      // 455: aload 5
      // 457: ldc2_w -977257169441333664
      // 45a: lload 2
      // 45b: pop2
      // 45c: pop2
      // 45d: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageHeight ()I 1
      // 462: bipush 2
      // 463: bipush 1
      // 464: dup
      // 465: pop2
      // 466: idiv
      // 467: isub
      // 468: ldc2_w -975980204681830281
      // 46b: lload 2
      // 46c: pop2
      // 46d: pop2
      // 46e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 471: ldc2_w -990044599748271984
      // 474: lload 2
      // 475: pop2
      // 476: pop2
      // 477: getfield net/minecraft/class_310.field_1772 Lnet/minecraft/class_327;
      // 47a: ldc2_w -976937608199438140
      // 47d: lload 2
      // 47e: pop2
      // 47f: pop2
      // 480: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 483: pop
      // 484: sipush 1007
      // 487: ldc2_w 5208965546475383362
      // 48a: lload 2
      // 48b: lxor
      // 48c: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: bipush 1
      // 492: dup
      // 493: pop2
      // 494: iadd
      // 495: sipush 24721
      // 498: ldc2_w 4799362193340696889
      // 49b: lload 2
      // 49c: lxor
      // 49d: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EDE0D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: bipush 1
      // 4a3: dup
      // 4a4: pop2
      // 4a5: iadd
      // 4a6: ldc2_w -987737416095831457
      // 4a9: lload 2
      // 4aa: pop2
      // 4ab: pop2
      // 4ac: invokevirtual net/minecraft/class_4185$class_7840.method_46433 (II)Lnet/minecraft/class_4185$class_7840;
      // 4af: ldc2_w -973986355756999048
      // 4b2: lload 2
      // 4b3: pop2
      // 4b4: pop2
      // 4b5: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 4b8: ldc2_w -988595198814307380
      // 4bb: lload 2
      // 4bc: pop2
      // 4bd: pop2
      // 4be: putfield org/rusherhack/client/impl/Module_8EDE0D.х Lnet/minecraft/class_4185;
      // 4c1: aload 0
      // 4c2: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 4c5: aload 1
      // 4c6: ldc2_w -973477639000550697
      // 4c9: lload 2
      // 4ca: pop2
      // 4cb: pop2
      // 4cc: getfield org/rusherhack/client/impl/Module_8EDE0D.կ Lnet/minecraft/class_4185;
      // 4cf: ldc2_w -972977346715154572
      // 4d2: lload 2
      // 4d3: pop2
      // 4d4: pop2
      // 4d5: checkcast net/minecraft/class_364
      // 4d8: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 4dd: pop
      // 4de: aload 0
      // 4df: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 4e2: aload 1
      // 4e3: ldc2_w -988595198814307380
      // 4e6: lload 2
      // 4e7: pop2
      // 4e8: pop2
      // 4e9: getfield org/rusherhack/client/impl/Module_8EDE0D.х Lnet/minecraft/class_4185;
      // 4ec: ldc2_w -972977346715154572
      // 4ef: lload 2
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: checkcast net/minecraft/class_364
      // 4f5: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 4fa: pop
      // 4fb: goto 50b
      // 4fe: ldc2_w -987537695807180483
      // 501: lload 2
      // 502: pop2
      // 503: pop2
      // 504: checkcast net/minecraft/class_151
      // 507: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50a: athrow
      // 50b: return
   }

   @Subscribe
   private void ą(C_FE5CEA param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8EDE0D.a J
      // 03: ldc2_w 139678403125175
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7294888606285828105
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: ldc2_w 7294657381651380024
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w 7295717668022984548
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 28: dup
      // 29: astore 0
      // 2a: instanceof net/minecraft/class_465
      // 2d: iload 4
      // 2f: ifeq 8f
      // 32: ifeq 92
      // 35: goto 45
      // 38: ldc2_w 7279159102108362354
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: checkcast net/minecraft/class_465
      // 49: pop
      // 4a: aload 5
      // 4c: iload 4
      // 4e: ifeq 95
      // 51: goto 61
      // 54: ldc2_w 7279159102108362354
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: ldc2_w 7279025905922235288
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: getfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6a: ldc2_w 7293046007996743123
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 73: checkcast java/lang/Boolean
      // 76: ldc2_w 7279445380240785838
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7f: goto 8f
      // 82: ldc2_w 7279159102108362354
      // 85: lload 2
      // 86: pop2
      // 87: pop2
      // 88: checkcast net/minecraft/class_151
      // 8b: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8e: athrow
      // 8f: ifne 93
      // 92: return
      // 93: aload 5
      // 95: ldc2_w 7295467077529336288
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 9e: iload 4
      // a0: ifeq d1
      // a3: ifnull fd
      // a6: goto b6
      // a9: ldc2_w 7279159102108362354
      // ac: lload 2
      // ad: pop2
      // ae: pop2
      // af: checkcast net/minecraft/class_151
      // b2: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b5: athrow
      // b6: aload 5
      // b8: ldc2_w 7295467077529336288
      // bb: lload 2
      // bc: pop2
      // bd: pop2
      // be: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // c1: goto d1
      // c4: ldc2_w 7279159102108362354
      // c7: lload 2
      // c8: pop2
      // c9: pop2
      // ca: checkcast net/minecraft/class_151
      // cd: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0: athrow
      // d1: ldc2_w 7281001196775158563
      // d4: lload 2
      // d5: pop2
      // d6: pop2
      // d7: invokevirtual net/minecraft/class_339.method_25370 ()Z
      // da: ifeq fd
      // dd: aload 1
      // de: bipush 3
      // df: bipush 5
      // e0: iand
      // e1: dup
      // e2: dup
      // e3: pop2
      // e4: ldc2_w 7292940717997487405
      // e7: lload 2
      // e8: pop2
      // e9: pop2
      // ea: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // ed: goto fd
      // f0: ldc2_w 7279159102108362354
      // f3: lload 2
      // f4: pop2
      // f5: pop2
      // f6: checkcast net/minecraft/class_151
      // f9: invokestatic org/rusherhack/client/impl/Module_8EDE0D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // fc: athrow
      // fd: return
   }

   static {
      b();
      long var11 = a ^ 17380239710493L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[39];
      int var18 = 0;
      String var17 = "Cw\u0086\u0015ó+\u009a\u0081ð\u0085'e\u0006.5wW\rõµRA÷oÑ´Þ±\u0001ìÆ¡ ¨<oÝ\u008fW\u0092ëò\u0005µ\u0011\u0012\u001e\r\u0091OP{¾DÏ4\u0013Ñ0\u0006h+üs¥ @ît\u0005\u00955²¿/õê\u0092Ö\fNð½\u008aRnïý 7\u0000\u008d\u0001t\u009b\u0011uû DÄ®\u0098\u0018Õj \u0003\u001dðü\u0007ó\u0098¤^@L(CÅ\u0094¨ÆþàÀ\\Y\u000f!\u0010Ù»\u0098²\u0002|ò5\u001f5q»½Z\b¦\u0018×Y\u0016y\u0017\u0082:\u0007\u0095ë\u001d&km\u009eJ\u008a\u0017\u0004-ºËIh\u0018\u0018ÑB\u008dÓì½; ÌèùGM»»¢vlÿ5Ù)Â x\u008d$-í\u009d\u0007Æ¬4ZÞ¾\u008f+×\bøC\u0005¦#N\t£¢Y¢½\u0099\u009eþ\u0018uà>Ï°´\u00932U¶W(¬)È4ü)sP5\u009b-F ¼\u0086¶MõªøLÆty\u0011éÖ\u0094\u009cÏq³E\u009d\\\f¯Qó¦KcNÈìH¦\u0006\u0089Ð\u0093\u000f\u0018\u0085\u00ad\u009fz\u0081Æ¿ç\u0085(\u000f\u001a\t¿»\u008bâWéÚ§á4CXÍ´ÈG#èÝa\u001c+û\u0013ûu\u0010´\u001c}\u007f¹\u001f\u0007ÅêÝÔÙ\u0087;\u008a¤²´ÉK\u008ad\u000e^\u0012HZ¦Çé\u0006þT\u0016\u0006\u0014\u001b\u00859üöxÏ*È+úP\u0019s»¼P\u0006Ê\u0018®n\u0011©Þ\u0082ø;-9Ó±\u001d»>ún\u0006\u00016ÂÄ\u001d\u0006¹óëº6Ì¤¾,{L~ë\n=þÀ¼\u0018ib\u0095ÚQÑî\tÞS4Ix¥Ír¢<I\u0085½\u008dS°(aoÇ\u009b\u009d8ÂàB\nWÈ³Rmú5j\u0092çnê.ñ ]ÃuD02§ÃJ\u008eDUË\u0089Ø\u0010\u000e>\u000fZ^#ÿ)3\u001d;ÐlñBÊ\u0018\u0095«\u009eôÆ\u009f¦ë÷^\u001aé\u0097HâZ½à ¿\u0016\u0091\u0081£ )\u0084ä\u0007\u0092:\u008eO\u008eZ÷\u0002\u008b\u009c \u0090FZ)\u00ad÷\u009d®¿,Ö)mËâK\u008f\u0010Æ8\f\u0080X\u0096 ¬4×t\u001aá£ñ)Hâ\u009eqXÕôÚö\f\u0002\u0091:¬7X9\u008e\u0004\u0098¨o0ÖB\u000e\u000bxæPpÏÌ¾fo\u0088×\u0003\u0087\u0096M\u008e7ªÜ^7¤¤Ô\u00ad\b\u0013UÞÎÔ\u000eÝ*6ý³\u0091;z(üÃ«ä«h\u0088¾òÐ.~µ×Í¾¾gHÓÅöñ=Ä1©\u0098ÀÇ\u0006ýØ\u0099a\u0080óEþÄ<Þ´^(\u0096\u0017\u009d\u008f!¦ªªá£B\u0094.|¢rX^½½p6\b·ä3Æ\u001c\u000eî(¬§\u000eYJÌN!zz~>\u0083Ë\\v©Ò'¤\u009e\u0000\u0016èrm¥³\u0012\u0017¯\u0082\u001b\u001e Çx\u008b\u008cs\u009a>ÜXèöàG ×íE°qÇ\u0089\u0004a'4NRÖµH#n C»\u008d×Ú\u0086=\u0006R\u00913N\u0091*A$\u0005XHþwµ³ÑDm\u0014U²õpf\u0010´ÅÂ(/\u0081\u0004»ªÊg$0\u0015\u0000Ã v\u0006xï äÎ\u008alñ\u0002[÷s\u0095ªß6;õËp\u0092'§\u0080\u0000æ½m \u008a\u0010\u009c~X \u0010\u0092 è\u00ad n\u0007Z´Ôú\u0018µ\u008c\u001e§ø2##2Þ12µIÊöíúÀu\u0007ÅØk\u00189M©¼\u0010H K\u001b¦á\u00818\u008fy3Ü\u001dÊº\u0096\u0013n;\u0010Ã8!\u008b/ù\u0015Ø\u0005\u00adä\"¥Cô\u0013 zª*è=\u0089\u000bR½©\u0097ßQí¿\u0088Í!Â,\u0007¦¯\u0003\t\u0096iÔG®â. !H\u0087°\u0012{ßmnØà\u0082\u009c\u0087\u001d¯Êj}ç=|Ä\u0018?Á¦é{ð\u0088Ä\u0018vÙc\u0084ÚÎìN\u007fï/%¤L*c\u001a$EÉZØÿè\u0010\u008c\u0081È\u0006Ó\u000f¢\u001aòÇß\u0013Ä/\u0011À e\u009e!\u008b}o¹ðxVÃdÄMÖ8M\u008fï\u009bâU¸Þ\"\u001b\u0082\t1ùÉ\u0006\u0010\u009cÁ@èÿ\u0001\u008aC¡t\u0003Å\u0080\u0001r\u0010P\r6£¡\u0099Ädó1r±ÑçÇ\ro\u0091ÂR \u0082¸\u00128E\u000f\u0010.Hã]h\u0000ü\u009d\u008aº3qä\u0015\u009dö]¶\u001e#ØøP\u0094W|i¬ó¤³éËp\u000eÍb\u0092ÚGÃq\u0085\u0001ã^#\u0014RT\u00ad\u001b/@R%t2@n\u008b,ª¹rß«x\u0083\u0098k\u0086¦´\u0003lM\u0006¦\u0015*à<ÿ\u0017¬>\u0003;\u0019\u009a¸ê\u0003äg\u0093#S+óùYÁ| yï#l\u0006ããUß©\u00adc U\u001cÐ\u0097¢º[±5GHÿçoÀ*üúq@êÜ/\u0090\u0086à?\u0092\u0090PpÃ";
      int var19 = "Cw\u0086\u0015ó+\u009a\u0081ð\u0085'e\u0006.5wW\rõµRA÷oÑ´Þ±\u0001ìÆ¡ ¨<oÝ\u008fW\u0092ëò\u0005µ\u0011\u0012\u001e\r\u0091OP{¾DÏ4\u0013Ñ0\u0006h+üs¥ @ît\u0005\u00955²¿/õê\u0092Ö\fNð½\u008aRnïý 7\u0000\u008d\u0001t\u009b\u0011uû DÄ®\u0098\u0018Õj \u0003\u001dðü\u0007ó\u0098¤^@L(CÅ\u0094¨ÆþàÀ\\Y\u000f!\u0010Ù»\u0098²\u0002|ò5\u001f5q»½Z\b¦\u0018×Y\u0016y\u0017\u0082:\u0007\u0095ë\u001d&km\u009eJ\u008a\u0017\u0004-ºËIh\u0018\u0018ÑB\u008dÓì½; ÌèùGM»»¢vlÿ5Ù)Â x\u008d$-í\u009d\u0007Æ¬4ZÞ¾\u008f+×\bøC\u0005¦#N\t£¢Y¢½\u0099\u009eþ\u0018uà>Ï°´\u00932U¶W(¬)È4ü)sP5\u009b-F ¼\u0086¶MõªøLÆty\u0011éÖ\u0094\u009cÏq³E\u009d\\\f¯Qó¦KcNÈìH¦\u0006\u0089Ð\u0093\u000f\u0018\u0085\u00ad\u009fz\u0081Æ¿ç\u0085(\u000f\u001a\t¿»\u008bâWéÚ§á4CXÍ´ÈG#èÝa\u001c+û\u0013ûu\u0010´\u001c}\u007f¹\u001f\u0007ÅêÝÔÙ\u0087;\u008a¤²´ÉK\u008ad\u000e^\u0012HZ¦Çé\u0006þT\u0016\u0006\u0014\u001b\u00859üöxÏ*È+úP\u0019s»¼P\u0006Ê\u0018®n\u0011©Þ\u0082ø;-9Ó±\u001d»>ún\u0006\u00016ÂÄ\u001d\u0006¹óëº6Ì¤¾,{L~ë\n=þÀ¼\u0018ib\u0095ÚQÑî\tÞS4Ix¥Ír¢<I\u0085½\u008dS°(aoÇ\u009b\u009d8ÂàB\nWÈ³Rmú5j\u0092çnê.ñ ]ÃuD02§ÃJ\u008eDUË\u0089Ø\u0010\u000e>\u000fZ^#ÿ)3\u001d;ÐlñBÊ\u0018\u0095«\u009eôÆ\u009f¦ë÷^\u001aé\u0097HâZ½à ¿\u0016\u0091\u0081£ )\u0084ä\u0007\u0092:\u008eO\u008eZ÷\u0002\u008b\u009c \u0090FZ)\u00ad÷\u009d®¿,Ö)mËâK\u008f\u0010Æ8\f\u0080X\u0096 ¬4×t\u001aá£ñ)Hâ\u009eqXÕôÚö\f\u0002\u0091:¬7X9\u008e\u0004\u0098¨o0ÖB\u000e\u000bxæPpÏÌ¾fo\u0088×\u0003\u0087\u0096M\u008e7ªÜ^7¤¤Ô\u00ad\b\u0013UÞÎÔ\u000eÝ*6ý³\u0091;z(üÃ«ä«h\u0088¾òÐ.~µ×Í¾¾gHÓÅöñ=Ä1©\u0098ÀÇ\u0006ýØ\u0099a\u0080óEþÄ<Þ´^(\u0096\u0017\u009d\u008f!¦ªªá£B\u0094.|¢rX^½½p6\b·ä3Æ\u001c\u000eî(¬§\u000eYJÌN!zz~>\u0083Ë\\v©Ò'¤\u009e\u0000\u0016èrm¥³\u0012\u0017¯\u0082\u001b\u001e Çx\u008b\u008cs\u009a>ÜXèöàG ×íE°qÇ\u0089\u0004a'4NRÖµH#n C»\u008d×Ú\u0086=\u0006R\u00913N\u0091*A$\u0005XHþwµ³ÑDm\u0014U²õpf\u0010´ÅÂ(/\u0081\u0004»ªÊg$0\u0015\u0000Ã v\u0006xï äÎ\u008alñ\u0002[÷s\u0095ªß6;õËp\u0092'§\u0080\u0000æ½m \u008a\u0010\u009c~X \u0010\u0092 è\u00ad n\u0007Z´Ôú\u0018µ\u008c\u001e§ø2##2Þ12µIÊöíúÀu\u0007ÅØk\u00189M©¼\u0010H K\u001b¦á\u00818\u008fy3Ü\u001dÊº\u0096\u0013n;\u0010Ã8!\u008b/ù\u0015Ø\u0005\u00adä\"¥Cô\u0013 zª*è=\u0089\u000bR½©\u0097ßQí¿\u0088Í!Â,\u0007¦¯\u0003\t\u0096iÔG®â. !H\u0087°\u0012{ßmnØà\u0082\u009c\u0087\u001d¯Êj}ç=|Ä\u0018?Á¦é{ð\u0088Ä\u0018vÙc\u0084ÚÎìN\u007fï/%¤L*c\u001a$EÉZØÿè\u0010\u008c\u0081È\u0006Ó\u000f¢\u001aòÇß\u0013Ä/\u0011À e\u009e!\u008b}o¹ðxVÃdÄMÖ8M\u008fï\u009bâU¸Þ\"\u001b\u0082\t1ùÉ\u0006\u0010\u009cÁ@èÿ\u0001\u008aC¡t\u0003Å\u0080\u0001r\u0010P\r6£¡\u0099Ädó1r±ÑçÇ\ro\u0091ÂR \u0082¸\u00128E\u000f\u0010.Hã]h\u0000ü\u009d\u008aº3qä\u0015\u009dö]¶\u001e#ØøP\u0094W|i¬ó¤³éËp\u000eÍb\u0092ÚGÃq\u0085\u0001ã^#\u0014RT\u00ad\u001b/@R%t2@n\u008b,ª¹rß«x\u0083\u0098k\u0086¦´\u0003lM\u0006¦\u0015*à<ÿ\u0017¬>\u0003;\u0019\u009a¸ê\u0003äg\u0093#S+óùYÁ| yï#l\u0006ããUß©\u00adc U\u001cÐ\u0097¢º[±5GHÿçoÀ*üúq@êÜ/\u0090\u0086à?\u0092\u0090PpÃ"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[39];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[21];
                     int var3 = 0;
                     String var4 = "\u0005ÐëQh]-\u0001á+lbÜ\u000f®O\u001dDø\u001e3\rÔE\u0096Ùª\u00969&³¾Éß\u0081G\u009f\u0096*Á³@\u009fDGKEÍ[\u009eëÉM#\u000e\u001f1é\u009bÂNü\u008d¼ßtäiYÊJH\u008a©F¸pxÎ×ê\u0014\u008fL6×\u0094.%X à¶ok\u0091\u001e\u0083\u008e\u009f®´~µÁ´FBÒ¤Q$\":d\u0098+å\u0081\u0005óJ±\"PÌ\u001añ[w#iÌ\u0015 ý\u0007¿|´EYÉ<ipnÓðr8÷";
                     int var5 = "\u0005ÐëQh]-\u0001á+lbÜ\u000f®O\u001dDø\u001e3\rÔE\u0096Ùª\u00969&³¾Éß\u0081G\u009f\u0096*Á³@\u009fDGKEÍ[\u009eëÉM#\u000e\u001f1é\u009bÂNü\u008d¼ßtäiYÊJH\u008a©F¸pxÎ×ê\u0014\u008fL6×\u0094.%X à¶ok\u0091\u001e\u0083\u008e\u009f®´~µÁ´FBÒ¤Q$\":d\u0098+å\u0081\u0005óJ±\"PÌ\u001añ[w#iÌ\u0015 ý\u0007¿|´EYÉ<ipnÓðr8÷"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)((int)(var8 >>> 56)),
                                 (byte)((int)(var8 >>> 48)),
                                 (byte)((int)(var8 >>> 40)),
                                 (byte)((int)(var8 >>> 32)),
                                 (byte)((int)(var8 >>> 24)),
                                 (byte)((int)(var8 >>> 16)),
                                 (byte)((int)(var8 >>> 8)),
                                 (byte)((int)var8)
                              }
                           );
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[21];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ö±\u00964¸ÔH\u0090@\u0016Ñ\u0089\u0083Nöl";
                                 var5 = "Ö±\u00964¸ÔH\u0090@\u0016Ñ\u0089\u0083Nöl".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0010s\u0095\u0091ë^\u0004ý\u0094QC$Íe\u009a3\u0018;D!sÞ {hZ\u0003\u0017!,\u0090\u001cùF\u009f\u0013*_\u00988\u009e";
                  var19 = "\u0010s\u0095\u0091ë^\u0004ý\u0094QC$Íe\u009a3\u0018;D!sÞ {hZ\u0003\u0017!,\u0090\u001cùF\u009f\u0013*_\u00988\u009e".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29233;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8EDE0D", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8EDE0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7156;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_8EDE0D", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_8EDE0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 34;
               case 2 -> 31;
               case 3 -> 33;
               case 4 -> 36;
               case 5 -> 55;
               case 6 -> 44;
               case 7 -> 49;
               case 8 -> 28;
               case 9 -> 1;
               case 10 -> 17;
               case 11 -> 16;
               case 12 -> 24;
               case 13 -> 20;
               case 14 -> 63;
               case 15 -> 7;
               case 16 -> 8;
               case 17 -> 23;
               case 18 -> 10;
               case 19 -> 39;
               case 20 -> 62;
               case 21 -> 38;
               case 22 -> 29;
               case 23 -> 53;
               case 24 -> 46;
               case 25 -> 41;
               case 26 -> 52;
               case 27 -> 61;
               case 28 -> 40;
               case 29 -> 58;
               case 30 -> 56;
               case 31 -> 6;
               case 32 -> 11;
               case 33 -> 47;
               case 34 -> 0;
               case 35 -> 2;
               case 36 -> 59;
               case 37 -> 51;
               case 38 -> 30;
               case 39 -> 4;
               case 40 -> 37;
               case 41 -> 57;
               case 42 -> 12;
               case 43 -> 21;
               case 44 -> 15;
               case 45 -> 42;
               case 46 -> 22;
               case 47 -> 60;
               case 48 -> 5;
               case 49 -> 35;
               case 50 -> 54;
               case 51 -> 32;
               case 52 -> 19;
               case 53 -> 14;
               case 54 -> 9;
               case 55 -> 45;
               case 56 -> 43;
               case 57 -> 13;
               case 58 -> 50;
               case 59 -> 26;
               case 60 -> 3;
               case 61 -> 18;
               case 62 -> 27;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "\u0014<*>1Q\b&(b+E\u0018%cs/M\u001e 9>*I\u000b\"cґ";
      j[1] = "I\u000ey%L*I\u000eny@%SEng@0T49:\u0019v";
      j[2] = "K6y}L9W,{!V-G/00R%A*j}_<Mj{%[\"P700R%A*j}W\"T1j}{:A*j\u001eQ9W!:\u0018[5";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = "ke'\u0007|\u0013w\u007f%[f\u0007g|nJb\u000fay4\u0007g\u000bt{n͕";
      j[5] = "VG\u0011h\u001fPVG\u00064\u0013_L\f\u0006*\u0013JK}TsC";
      j[6] = "i:>HI\u001ai:)\u0014E\u0015sq)\nE\u0000t\u0000yR\u0016";
      j[7] = boolean.class;
      k[7] = "java/lang/Boolean";
      j[8] = void.class;
      k[8] = "java/lang/Void";
      j[9] = "/\u007f#\u0012\u0010@/\u007f4N\u001cO544P\u001cZ2Ed\rM";
      j[10] = "W\u0007\u007f5W3W\u0007hi[<MLhw[)J=?(\r";
      j[11] = "\u001d\u0013C?UV\u0001\tAcOB\u0011\n\nrKJ\u0017\u000fP?FS\u001bOc}HA\u0013\rW";
      j[12] = ";M}L,\u0010'W\u007f\u00106\u00047T4\u00011\u00171\u0011i\u0007*\u0011=Q}L\r\u0000 Ks\f9";
      j[13] = "$V9iV\u001b/Y(&7\u0015$R,|";
      j[14] = "Xb\u001bs]cDx\u0019/GwT{R>@dR>\u000f8[b^~\u001bsjxB}/8[b^~\u001b";
      j[15] = " tVXkf<nT\u0004qr,m\u001f\u0015uz*hEXp~?j\u001fɚ";
      j[16] = "}f'$\u000fHa|%x\u0015\\q\u007fni\u0011Twz4$\u0014PbxnÚ";
      j[17] = "4IiY^\u0012*As\u0016?\u00054M|L\u0003";
      j[18] = "Y&O&NnR)^i3vA.W ";
      j[19] = "Lu'\u0012NzLu0NBuV>0PB`QOa\t\u0015\"";
      j[20] = "_\u007f$/f<_\u007f3sj3E43mj&BEd03`\u0015y<`x&n.b5:";
      j[21] = "5oBW225oU\u000b>=/$U\u0015>((U\u0002Hgn\u007fiZ\u0018,(\u0004=\u000eMo";
      j[22] = ",T qc\u000e,T7-o\u00016\u001f73o\u00141n`i;";
      j[23] = "\f;9i\u007fK\u0010!;5e_\u0000\"p$bL\u0006g-\"yJ\n'9iOQ\f%;&cm\u0006=*.cY";
      j[24] = "fv\u000b<\u0014Azl\t`\u000eUjoBq\n]lj\u0018<\u000fYyhB`\u0003Zma\u001e<Շ";
      j[25] = "g63,&\u0003g6$p*\f}}$n*\u0019z\fr0~Z";
      j[26] = "\u007fJoz6$cPm&,0sS&7(8uV|z%!y\u0016i7'4cKg&7\u007fwMaz\r\u001cy@a:\u00053cLz5'%SWf %8~]z\u0007'#u]f";
      j[27] = ",6nMj<'9\u007f\u0002\u0006?);}M*";
      j[28] = "\n2jA\u001a_\n2}\u001d\u0016P\u0010y}\u0003\u0016E\u0017\b-]@";
      j[29] = "\u0005\u0012e\u0010RB\u0019\bgLHV\t\u000b,]L^\u000f\u000ev\u0010AG\u0003Nd[AC\u001f\u0012g\u0010CX\u0007\rcPD\u0019\u000b\u0012e\u0010eY\t\bcPTe\u000f\u0006gLEY\t\u0005";
      j[30] = "\u001cl\u00130#\u001a\u0000v\u0011l9\u000e\u0010uZ}=\u0006\u0016p\u000000\u001f\u001a0\u0011h4\u0001\u0007mZ}=\u0006\u0016p\u00000\"\f\u0001{\u0011p\u007f*\u0005{\u001aj\u0002\f\u0001{\u0011p";
      j[31] = "#`u \u0017{?zw|\ro/y<m\tg)|f \u0004~%<sm\u0006k?a}|\u0016 +g{ ,C%j{`6m>ww`";
      j[32] = "\u0015ohT=\u0001\u0015o\u007f\b1\u000e\u000f$\u007f\u00161\u001b\bU/Ld";
      j[33] = "$D\"^\rYQd)Q\u001c\u0016,|:V\u0015_D";
      j[34] = "oP5A!GqX/\u000eFF`C\"T`@";
      j[35] = "\u0001Y\u0018\u0005>\t\u0001Y\u000fY2\u0006\u001b\u0012\u000fG2\u0013\u001cc^\u0019gX";
      j[36] = ")K\u0019n/L)K\u000e2#C3\u0000\u000e,#V4q\\w{\u0017";
      j[37] = "Ac1`\\\u001b_k+/>\u0007Xv";
      j[38] = "\r\u0002x\u0004lx\u0011\u0018zXvl\u0001\u001b1Ird\u0007\u001ek\u0004\u007f}\u000b^j^wa\u0011^V^{`7\u0004vFm";
      j[39] = "b\u0014\u0011itqb\u0014\u00065x~x_\u0006+xk\u007f.Tp !";
      j[40] = "*E$\t'5!J5FJ1!V\u0001\rx,%J1\r";
      j[41] = "\u0012\u0019\r\u0017\u0019\u001d\u000e\u0003\u000fK\u0003\t\u001e\u0000DZ\u0004\u001a\u0018E\u000fO\u000e\u0006\tE\u001e@\u001b\rS.\u001c\\\u0005\u001c>\n\u0004Z\u000e\u0004\u0011\n\bU\u000e";
      j[42] = "rZRh9;n@P4#/~C\u001b%''xFAh\"#mD\u001b#=+s\\Fh,/pM\u001b4. yMGh՛";
      j[43] = "\u0015nr_Hr\u0015ne\u0003D}\u000f%e\u001dDh\bT7F\u0016.";
      j[44] = "{!*3\u000bhg;(o\u0011|w8c~\u0015tq=93\u0018m}}>x\ri}=*3:rx<?N\u001ci`:#z";
      j[45] = "?$&3 \u000f?$1o,\u0000%o1q,\u0015\"\u001ea.\u007f";
      j[46] = "\u0004\r~\u0007}(\u0019\u0018&%<%\u0001\u001e";
      j[47] = "zd),v\u0004S]56tXII%5?INZ#pbOU\\/0v\u0004rM2*xDF\u0013";
      j[48] = ":d;OT\u001a&~9\u0013N\u000e6}r\u0002I\u001d089\u0017C\u0001!8\u0019\u0017C\u0001!T)\u0012";
      j[49] = "ie\fI\rtbj\u001d\u0006jvwa\u001dMQ";
      j[50] = "8,\u0002z69$6\u0000&,-45K7(%20\u0011z-!'2K¯";
      j[51] = "\u0003\u001a\"pE]\u001f\u0000 ,_I\u000f\u0003k=[A\t\u00061p^E\u001c\u0004kȂ";
      j[52] = "'\u0007BvN^;\u001d@*TJ+\u001e\u000b;PB-\u001bQv][![C=]_=\u0007@vQD,\u0000I=\u0012f'\u0011P4Yh)\u0001@?SY1";
      j[53] = "15\u0005 2\u0007-/\u0007|(\u0013=,Lm,\u001b;)\u0016 )\u001f.+Lǳ";
      j[54] = "'zj\u001dgU;`hA}A+c#PzR-&~VaT!fj\u001d[U%jhAFE<|d]r";
      j[55] = "/x}Gb!3b\u007f\u001bx5#a4\n|=%dnGq$)$y\u0006~2)m4#c;.Iu\u0007v='\u007fh\bd=/d";
      j[56] = "r}M\u0001a\u0019ngO]{\r~d\u0004L|\u001ex!YJa\u0005|cCUvBT\\O]z\rqfPNq\u0000x";
      j[57] = "7eA~AK+\u007fC\"[_;|\b3\\L=9U5GJ1yA~\u007fW+cu5GJ1yA";
      j[58] = ")\r\u0007\nxC5\u0017\u0005VbW%\u0014NGf_#\u0011\u0014\nѕ";
      j[59] = ")H?\u0006B\",\u0007\u000f\u000e\u0000.";
      j[60] = "ex2\tF>{p(F\u000e>az0\u0001\u0007%![+\u0007\u0004.nw\u0017\u001d\u0018;cp!\u001a";
      j[61] = "D^*2u\u0000XD(no\u0014HGc\u007fk\u001cNB92n\u0018[@cƂ";
      j[62] = "uFpl\u001a\u001bi\\r0\u0000\u000fy_9!\u0004\u0007\u007fZcl\t\u001es\u001aq'\t\u001aoFrl\u0005\u0001~A{'F#uPb.\r";
      j[63] = "\u0010Q\u0014@$F9h\bZ&\u001a#|\u0018Ym\u000b$o\u001e\u001c0\r?i\u0012\\$F\u0018x\u000fF*\u0006,&";
      j[64] = "\u00064T\u0005\u0012\u007f\u001a.VY\bk\n-\u001dH\fc\f(G\u0005\tg\u0019*\u001dŘ";
      j[65] = "\u0002n\u001e7\u000e\u000f\u001et\u001ck\u0014\u001b\u000ewWz\u0010\u0013\br\r7\u0015\u0017\u001dpWö";
      j[66] = "G\u0014G)Me[\u000eEuWqK\r\u000edPbMHIiKuZ\u0000AdZc\u0006/rbYuZ\u0003NdZqJ\nE";
      j[67] = "\u0004~+#W?\u0018d)\u007fM+\bgbnI#\u000eb8#D:\u0002\"/bK,\u0002kbNJ$\re+xW+\u001fe#c";
      j[68] = "udv\u0019{:i~tEa.y}?Te&\u007fxe\u0019`\"jz?ʷ";
      j[69] = "]@_\t\u0014}RTW\u0001jk\u0001Gb\r\u0000Y\u0000WE\u0011\fm\u0016+\u0000@PaUBE\u0014\u0004\u007f\u0001+\u0004\u0017P=\u0011\u0015@\u0014\u0003km";
      j[70] = ".#\u0014l5!+a\u0002m\n)z`\u001eaf\u001b+\"B=2L{g\u001f<j>.b\fg\n!'u\u0015|77e~\u001a\u0006g1g|\u001f\u007f5-'s~";
      j[71] = "\u001d\u0006p~R\\\u001aYsyjO\u0012\u000etn=\u001bI\\ 3j\u001bN\u0002w9\u000f\u001d\u0019\n+";
      j[72] = "\u000f#\fH\u0015M[<\u001apЍv\u000f3\u001d\u001f\u000bF]|\u001b\b";
      j[73] = "|)@W44wp\u0015\u001a[Ʒ\u001c+\tQk9\u007f|A\r7[w9IX98 q\u0015\u0004[";
      j[74] = ";5nC\u0019\fo*x{\u00007n,e\u0007RV0*k\u0016i\f.&h@\bR((y{";
      j[75] = "\f\u0016!+&[X\t7\u0013Ŝ`\f\u00060|8P^I6k";
      j[76] = "Y\u001b8+>{H\u0005-q^.I\u0000\t|:<I&\u0018_^{\u0019\u001d0.;}N\u0015l\u0015";
      j[77] = "w>oA.}#!yyҮF f/\u0014o!p`z\b=";
      j[78] = "Hv4\u000b\fWTz&B<ANc+\u0016UMwm+\u0006Q+\u0015tu\u001eB\u0016\u0015b-\u000b<";
      j[79] = "F\u0017N\u001ew\u0005\u0014\u000b\u000e\u0011\u0016\u0019F\u0016^\u0019z+\u0017T\u0002E-|\u0011W_\u0019-\u0019\u0017\u0000WE\u0016F\u0016\u000bYEs@A\u0003\u0005~{\u0001[\n_\u0007)\u001d\u001b\u0005>";
      j[80] = "\u0003R'T\u0011\u0006\r\u0004 J!r-+\u0001xey2>JQ\u0011U\u0006Rt_GR\u0018";
      j[81] = "_xD\u000b\u0006\u001c\u000fr\u0019\u001em\u001dOe\u0016\u0013\u0016p\u0007{\u0019K\u0004@Wx\u001e\u000fmLF\"\u001a\tPLPz\u000fw";
      j[82] = "\u0005\u001aQ_\u0013\u007fQ\u0005GgɣDRCP\u0019]x\t\u0002VZ\u001d";
      j[83] = "ZA-a\t\u0004W\u001d:f2E9H>=\u0002\u000bZ\u001fva^iRZ~4P\n\u0005\u0012\"h2";
      j[84] = ".b\u001b.l\u001bz}\r\u0016Ș y;\u001ah\"\u001c\"z\u001c+b";
      j[85] = ",g\b\u0015:\u0003xx\u001e-Ԋ8,w\u0019B$\b~8\u001fU";
      j[86] = "=t2^rOik$fВt=d#\tlDo+%\u001e";
      j[87] = "j\u0013\u0017\u0013){v\u001f\u0005Z\u0019yb\u0005\u0011\u000e^i\u000b]\u001cY|y6]\n\u0001i\u0007j\u0013\u0017\u0013){v\u001f\u0005Z\u0019";
      j[88] = "Wd\u0007p\u001a\u0002\u0000,[,x\u001d[YY?\u0015\u001bwtE-x\nE$\u000e\"\u001b]\rxR@";
      j[89] = "/'\u0014BiS*e\u0002CV[{d\u001eO:i,%E\u0016k>*hDM(\u0003*~\u001cXV\u0003q\"AThGrq\u0017(";
      j[90] = "~V'\u001dlp*I1%ϿK!OeCzzqNb]";
      j[91] = "\u0013r\b\tBI\u0019\u007fX\u0014|\u001d\u001fg&\u0003\u0015\u001d\u001fD\u0006\n\u0000\u0012r!Z\u0007\u001bI\u0017'\r\u000fGr";
      j[92] = "t,1ng7$*dr5P6{w]7+,|jg7,<\u00162=m,u&j<9:+\u001629l=|qb?9!.\u0016";
      j[93] = "\u0017Eu!$~BAp0 CϦy,w|)\u0016Dysy8\u0012";
      j[94] = "eO7R*&2\u0007k\u000eH$u|j\u000b.&\u000e\n~X-;3\nh\u00008E";
      j[95] = "JP}\u0000/\t\u001eOk8Ā2\u001d\t|Fa\u000eFHz\u0005!";
      j[96] = "V}K/_.\u0002b]\u0017ƻ\u0015VmZxA%\u0004\"\\o";
      j[97] = "\bqkzBRB;ug?W_7LoCYU-\u0005>\u0002YUp`8UQ\tK";
      j[98] = "{ptE\u0017)/ob}©\u0012$i6\u001b\u0001#th1\u0005";
      j[99] = "=\n\u007f9gnk\u001ai>\u0000Ǚ\u0006[)eg2c]~m;\t";
      j[100] = "3\u0000oc?`%KquFy8\u0002m\u001cw|3Nx,'\u007f4\n\u0011";
      j[101] = "b\rv^D_c\u001e+\u0007\"\u0004r\u001ev_N6 \\&\u0001\"]oXsF\u001f]y\u0000f8";
      j[102] = "\u001a2\t`|SO6\fqxnʇ\u000e\u001bc/\u0001Y~\u0006`4\u0003#";
      j[103] = "0\u0001\u0003\u0001f9e\u0004\u0010Z\u0006.1\u0006\u0002\\j\u001c`A^\u0004>K7\u0003[\u000bd(`K\u0007W\u0006+%J\u001bVy&1\u0003\b;";
      j[104] = "_izgq&\u001df}d\u0012:L|b;~\b\u001b=8m._\u001b=c;):\u001djkg\u0012e\u001caegwcKi9\\(b@g99.5H;\u0002f/>F;g`x6\u001a\u00008as8\u001ae>6{d!=ef-#\u001fyf5{_";
      j[105] = "U{D4\u0017S\u0015|^l\u00070ȳEXb\u000f^\u0007{G8\u000eLl";
      j[106] = "\u000f/\u007f\tj3\u0017!sI\u0001i\u0018?nTm[Jr3\u000f\u0001`\u000e\"4Ss5\u000b1o3";
      j[107] = "\u0018.-{\u0011OAn~sL0[|{kRLLkOgUL@w{q)\t\u0011+w2@LE\u007fif)\rF++v\u0017IEx}\n";
      j[108] = "{\u007f\b2\u0005,m4\u0016$|3tv0 \f/\u001d1\u0006w\u0019- 1\u0010/\fS";
      j[109] = "K\u0011kaea\u001f\u000e}YԾZ\u001cBtb.+[\u0010r5j";
      j[110] = "74PLB#3qB\u0011-/h\"T@zx6p\n,O9m&ZBB.w%";
      j[111] = "1\u0007s#D\u00065\u0013dby#\u0003%\u0002\"\u0017\b0T}&\u0003\u001fq";
      j[112] = "\u000f(p(.!\u000e;-qHq\u0013*t\"\u001f Bx*Nr\"\u0013 ++tu\u001b|";
      j[113] = "0:K\u001e3Pk{M]sl`m\\`<\u000fo=YPl\fhy0\\}Vl\u007f\r\\k\u000ey\u0001";
      j[114] = "UU\u00043nt@B\u0016sRт'\tJ0l,]\u000f\u00062+!'\f\u000bx75\u001a\f\u001d \"K";
      j[115] = " \\\u0017W\u0003'tC\u0001oԌ\u001cw\u0004W\u0002B{'\u0002\u0002\u001e\u0010";
      j[116] = "6\u00177JnU5\u0018g\u0015\u0010Lg\u00057\u0012|~0DlJ()6\tm\u0010n\u00146\u001f5\u0005\u0010";
      j[117] = "9\u001e\r\u001a8}m\u0001\u001b\"ŢF*\u001b\u0018\u001c(|;\u0005\rF";
      j[118] = "\u001eO\u0000<\u0005\"NE])n\u0015+br\u0004n'\u0017\u0014G+\u0002w\u001dIR";
      j[119] = "\u0006\u00113:o\u0010\u0019K2(\u0004K\u0013]*3hyA\u0011uj\u0004E\u0007\u0018z6g\u0012OD&T";
      j[120] = "\f-=M\u001f<X2+u+\u0007[t<\u000bQ;\u00005:H\u0011";
      j[121] = "ME7\u0016/6NJgIQ/\u001cW7N=\u001dH\u001bg\u0013Q!\b\u0012gK2v@N;)";
      j[122] = "%\u0016NgH+q\tX_҂\u00101\u0018EeS/)\u0016I%8,;NQ!\u0005,-\u0016D_";
      j[123] = "{A\u001c\b\u0010Y/^\n0Эb,\u001c\fZ_\u000f)^\u001a[";
      j[124] = "1}R'\u007fqf5\u000e{\u001di\"`\nk\u001dy#=[u~.ka\u0007\u0017xlj:Rjds48k";
      j[125] = "dB\\Gy\r`VK\u0006D9Jek9;\u001cjR\u0010F?\b}\u0013";
      j[126] = "c\u0015dOm;q\u0011a_\\~n\u0019\"N&dy\u001eY\u0014?c/\u001aiD<dksdBf:oM A5l\u0013";
      j[127] = "tm\u0002\u007fTI5cEw0Rlm\u0006\u007fwB\u00053FsW\u0017`5\u0011{\u000b,tm\u0002\u007fTI5cEw0";
      j[128] = "':@O_5:9[M%ɥU!N_Tyj4YM\u0014E";
      j[129] = "\u0002\u0012Ii]H\r\u0006Aa#X_\u0005qyGJ_y\u001esE\u000b[INpBO2";
      j[130] = "9n6j\u0002Q>15m:B6f2zm\u0016m4g.:\u0016jj1-_\u0010=bm";
      j[131] = "\u0002]\u001dtnt\u000b[\u0017-~\u001d~$vZ\u0000$\u0003UH\u007fi-\u0005_\u0011o";
      j[132] = "J\r^;X]\u001e\u0012H\u0003Ůf\u001dV\u0014xYV\u0019\u000e\\;A";
      j[133] = "\u0004\u001b\t )l\u0001Y\u001f!\u0016dPX\u0003-zV\u0001\u0015]r(\u0001\u0001TY/h<\u0001B\u0001:\u0016";
      j[134] = "w$kV\u007f-'.6C\u0014\u000f_\u0000\u0014*}!%8;F-+x-";
      j[135] = "H\u001cLTeC\u000f\u001bW\u001b\u0006ν4\u0003]\\=\u0010MAR[>s";
      j[136] = "\u0007{\ttJ/@y\u0012oYWD,\u0001f!n\u0005x\u000f0Hn\u0000(\u0013h!jY{Wv\u001f.Z(\u0001\n";
      j[137] = "TP\u0001HBS\\\u0016\u001fX)\u0003PD\u001cNU\u0005V)\u0000UW\u001dUV\u0016\u001eI\u000b,";
      j[138] = "-g+\"Sr\u007f{k-2n-f;%^\\|$gy\u000b\u000by%1(\rf|g')2";
      j[139] = "93T!k5:<\u0004~\u0015,h!Tyy\u001e?`\u000f (I9-\u000e{kt9;Vn\u0015tbg\u000bb+0a4]\u001e";
      j[140] = "~GE-Us\u007fT\u0018t3(nTE,_\u001a<\u0016\u001at37oY\u001f \f/aU_K";
      j[141] = "\rJ\u0007xC\t\u0002^\u000fp=ƒ=\u001d\u0011;X\b\u0000\u001d\u0007cMv\u0000F[>AHDE\bh=";
      j[142] = "\u001aN\"MP]NQ4uΞfM\u0016b\u0018\u0011\u0001\u001d\u00107\u0004C";
      j[143] = "h\u0007m\u0006\u00019|\u0012u\u0002{}~\u000b[\f\u001dm~\u0013t\b\u0017\u0006/\u0007*\u0000\u0005;/\u0011r\u0015{;tM/\u0019E\u007fw\u001eye";
      j[144] = "1kD\\~8etRdǀ\u0003f2E\u001a0?=sCYp";
      j[145] = "&*uAN^s.pPJcՙ\u0016eMK\t.(wIN\u0019";
      j[146] = "\u0018Zj&TJLE|\u001eՃqO\u0007zt\u001b\u001cJElu";
      j[147] = "{?A&\u001f1<8Zi|İ\u0007#V6\u001ag9\"EkC\u0001";
      j[148] = "d7e\u0014#kk#m\u001c]ϏT`sW8ji`e\u000f-\u0014";
      j[149] = "\u0018TZ<O\u001fG\u0013K \u000bcL\u0019P?\u000f\u0018!UA~\u0016\u001d\u001cUW&\u0003c";
      j[150] = "wBgpq-vQ:)\u0017}k@cz@,:\u0012<\u0016-.kJ<s+yc\u0016";
      j[151] = "F|2\b\u00124EsbWl-\u0017n2P\u0000\u001fF#l\u000fRHFbhR\u0012uFt0Gl";
      j[152] = "yUToS])_\tz8}Jr7\u0013QQ+I\u0004\u007f\u0001[v\\";
      j[153] = "\u007f\u000f<@ql}\u0001j^Im}\u0010k[$Ew\u0002VU/`v\u0014eR-aD\u000f`W$p\u001b\u000bhH/k`\u001f7\tt\f~\n|^.wjU=\u0005I";
      j[154] = "\u0002^yQLh\u0003^%A2u\u0016M\fVTf\u0012P!\\H[\u0007\\\"J|`\u001cT\u001cM[q\u00181=]C \u0010\u000e%SO`{I>V]qJAxHM\u001a";
      j[155] = "go9\u000f\r)5sy\u0000l5gn)\b\u0000\u00076,uTSP0/(\bW56x Tlj7s.T\tl`{ro\u0001-zr(\u0016S1:}I";
      j[156] = "(\nn\u001e(9|\u0015x&Ћ\u0002w\u0013,@>3'\u0012+^";
      j[157] = "\u0007`tm$\"Reg6D?\u0006gN+>1\rt\u0015<=i[yvku5\u0007\u001b";
      j[158] = "Zyw3\u0007.\u00018qpG\u0012\u0018/p\u0013Xi\u0002(m)Xn\u0012B5s\u0002n[rmrVx\u0005B5vBl]~n7D/\u001dB";
      j[159] = "Jlf/K\u001c\u001esp\u0017ǌ'\u0015u$q]\u0016Et#o";
      j[160] = "!?\"wX\u0010,3x7&\u0014'-;g\\\u0003\f3 @[\n.Twe@R#d'fG\u0016Je%`\u001a\u0007z5&g^n";
      j[161] = "u8ERgsv7\u0015\r\u0019j$*E\nuXpf\u0018W\u0019d0o\u0015\u000fz3x3Im$hsiYS`k ?%";
      j[162] = "\u000f\u0017DAH2[\bRy͇\t\b\u0015\u0005\u0005SeX\u001fX\u0010";
      j[163] = "\tE\f\u0019^P]Z\u001a!Ƹk[I\u0016\u001eP\u0017XFFA";
      j[164] = "g\u000f\u0016./Im\u0002F3\u0011\u001dk\u001a8$x\u001dk&\u0014 ~\u0012zfC|p\u0015=\u0003E+xI\u0006";
      j[165] = "=r\u000bN\u000b<3$\fP;K\u0013\u0006fK\u000bo8rXE]h&";
      j[166] = "sx\u00042]9'g\u0012\nÏ\u0002$*\u0002j\u0010p&`@jK";
      j[167] = "b~|u#(f;n(L$=hxy\u001bsc8!\u0015s$>b,vp*-c";
      j[168] = "&>ee5@r!s]΅{w2}:u\u0018t<n;EG8fz#xG.>o]";
      j[169] = "_\r\u0015\u0002C\u000bG\u0003\u0019B(QH\u001d\u0004_Dc\u001aP\\\t(L\u0015\u0018\nS\u0016SO\u0019\u00188";
      j[170] = "a\\Yi6r:ECp&M7XX_))55\u001d,#5dIBk2) 5";
      j[171] = "qK\u0007)\nu'[\u0011.mӟJ\u001aQu\n)/\u001c\u0006}V\u0012";
      j[172] = "rw\u0013ge\u001c&h\u0005_ķ'ar\u0006au\u001dpl\u0013;";
      j[173] = "\u001d\u007f2\u001cUVI`$$Σm\u001do#KK]O %\\";
      j[174] = "\u0017\u001f\u0002\u0012ERC\u0000\u0014*Ɇi@F\u0003T\u000bU\u001b\u0007\u0005\u0017K";
      j[175] = "_'9|7>[vex1\u0005ȸM'e4j\r|/#*zf";
      j[176] = "Up\u0017t^:Bt\r?:!_s\fhV\u0013\u00032T4:<\u0002v\u0002d\u0004#Xw\u0010\u000f];It\bqJ?S?l";
      j[177] = "\f7rv8g\u000e$oo[4\u00024Ub!6\u0002.\u000e659\bxm5;*\tH";
      j[178] = "\u007f|\\H\\9q*[Vljl1XC\u0017\u0007$/W\u001b\u00057t,P_l;evTYQ;s.A'";
      j[179] = "@%9}\r\b\u0017me!o\u0000L:|$\u000e\rP\\{|\rPZ<bs\fR+`pw\n\u0015\u0016`f/\u001fk";
      j[180] = ")-\u0018a<py'EtW[\u000e\u0003#t7'<&O$=z)";
      j[181] = "xnt9\u00121v8s'\"PR\u001fE\u001bfNI\u0002\u0019<\u0012b}n'2Dec";
      j[182] = ":`\u0006\u0013mzpd\u0000V\u001dra[_\u0010}we9[Uo*";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(972273510029617L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(972273510029617L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(972273510029617L, 0L);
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
         if (var8 != 'R' && var8 != 'W' && var8 != 220 && var8 != 'L') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_8EDE0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
