package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_E8093B extends ShortListHudElement {
   private final BooleanSetting ԉ;
   private final EnumSetting<Enum_F9AD51> Ǻ;
   private final BooleanSetting я;
   private final BooleanSetting ɯ;
   public static C_E8093B Ǵ;
   private final DecimalFormat ƫ;
   private final DecimalFormat Ȱ;
   private final DecimalFormat Ƽ;
   private final DecimalFormat Ӛ;
   private final BooleanSetting Š;
   private final ColorSetting Ӈ;
   private final BooleanSetting ӆ;
   private static final long e = C_D10D50.a(-5897814252140383659L, -5390356896725204077L, MethodHandles.lookup().lookupClass()).a(253838989245314L);
   private static final String[] g;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] u;
   private static final Map v;
   private static final Object[] w = new Object[106];
   private static final String[] J = new String[106];

   @Override
   public class_2561[] getComponents() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E8093B.e J
      // 003: ldc2_w 130014155931197
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -6807125767255445493
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w -6806382214299534688
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 01d: aload 5
      // 01f: ldc2_w -6803127735322491249
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: getfield org/rusherhack/client/impl/C_E8093B.Ӈ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 028: ldc2_w -6803020318131177914
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 031: ldc2_w -6806040658096934563
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 03a: astore 4
      // 03c: astore 3
      // 03d: aload 5
      // 03f: ldc2_w -6805347321917636943
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: getfield org/rusherhack/client/impl/C_E8093B.Š Lorg/rusherhack/core/setting/BooleanSetting;
      // 048: ldc2_w -6802946287014395696
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 051: checkcast java/lang/Boolean
      // 054: ldc2_w -6803464808371140193
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05d: aload 3
      // 05e: ifnonnull 104
      // 061: ifeq 0e4
      // 064: goto 074
      // 067: ldc2_w -6808531365027710701
      // 06a: lload 1
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: aload 5
      // 076: aload 3
      // 077: ifnonnull 0d8
      // 07a: goto 08a
      // 07d: ldc2_w -6808531365027710701
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: ldc2_w -6805151586117413340
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: getfield org/rusherhack/client/impl/C_E8093B.я Lorg/rusherhack/core/setting/BooleanSetting;
      // 093: ldc2_w -6802946287014395696
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09c: checkcast java/lang/Boolean
      // 09f: ldc2_w -6803464808371140193
      // 0a2: lload 1
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a8: ifeq 0d6
      // 0ab: goto 0bb
      // 0ae: ldc2_w -6808531365027710701
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 5
      // 0bd: ldc2_w -6805624837287678318
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getfield org/rusherhack/client/impl/C_E8093B.ƫ Ljava/text/DecimalFormat;
      // 0c6: goto 12c
      // 0c9: ldc2_w -6808531365027710701
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: aload 5
      // 0d8: ldc2_w -6803045461700241147
      // 0db: lload 1
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getfield org/rusherhack/client/impl/C_E8093B.Ӛ Ljava/text/DecimalFormat;
      // 0e1: goto 12c
      // 0e4: aload 5
      // 0e6: ldc2_w -6805151586117413340
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getfield org/rusherhack/client/impl/C_E8093B.я Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ef: ldc2_w -6802946287014395696
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f8: checkcast java/lang/Boolean
      // 0fb: ldc2_w -6803464808371140193
      // 0fe: lload 1
      // 0ff: pop2
      // 100: pop2
      // 101: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 104: aload 5
      // 106: swap
      // 107: ifeq 123
      // 10a: ldc2_w -6809028307295298919
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: getfield org/rusherhack/client/impl/C_E8093B.Ȱ Ljava/text/DecimalFormat;
      // 113: goto 12c
      // 116: ldc2_w -6808531365027710701
      // 119: lload 1
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: ldc2_w -6805536536603377108
      // 126: lload 1
      // 127: pop2
      // 128: pop2
      // 129: getfield org/rusherhack/client/impl/C_E8093B.Ƽ Ljava/text/DecimalFormat;
      // 12c: astore 0
      // 12d: ldc2_w -6809143223227516474
      // 130: lload 1
      // 131: pop2
      // 132: pop2
      // 133: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 136: astore 6
      // 138: ldc2_w -6809143223227516474
      // 13b: lload 1
      // 13c: pop2
      // 13d: pop2
      // 13e: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 141: astore 7
      // 143: ldc2_w -6809143223227516474
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 14c: astore 8
      // 14e: ldc2_w -6809143223227516474
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 157: astore 9
      // 159: ldc2_w -6809143223227516474
      // 15c: lload 1
      // 15d: pop2
      // 15e: pop2
      // 15f: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 162: astore 10
      // 164: ldc2_w -6809143223227516474
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 16d: astore 11
      // 16f: aload 5
      // 171: ldc2_w -6803589544661759004
      // 174: lload 1
      // 175: pop2
      // 176: pop2
      // 177: getfield org/rusherhack/client/impl/C_E8093B.ӆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 17a: ldc2_w -6802946287014395696
      // 17d: lload 1
      // 17e: pop2
      // 17f: pop2
      // 180: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 183: checkcast java/lang/Boolean
      // 186: ldc2_w -6803464808371140193
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 18f: aload 3
      // 190: ifnonnull 1d6
      // 193: ifeq 323
      // 196: goto 1a6
      // 199: ldc2_w -6808531365027710701
      // 19c: lload 1
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast net/minecraft/class_151
      // 1a2: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a5: athrow
      // 1a6: aload 5
      // 1a8: ldc2_w -6805833130353605349
      // 1ab: lload 1
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: getfield org/rusherhack/client/impl/C_E8093B.ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b1: ldc2_w -6802946287014395696
      // 1b4: lload 1
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ba: checkcast java/lang/Boolean
      // 1bd: ldc2_w -6803464808371140193
      // 1c0: lload 1
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c6: goto 1d6
      // 1c9: ldc2_w -6808531365027710701
      // 1cc: lload 1
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: checkcast net/minecraft/class_151
      // 1d2: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d5: athrow
      // 1d6: dup
      // 1d7: istore 12
      // 1d9: ifeq 201
      // 1dc: sipush 25699
      // 1df: ldc2_w 1062755446299247747
      // 1e2: lload 1
      // 1e3: lxor
      // 1e4: pop2
      // 1e5: pop
      // 1e6: ldc ">PF"
      // 1e8: ldc2_w -6807059693306009569
      // 1eb: lload 1
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: checkcast java/lang/String
      // 1f1: goto 219
      // 1f4: ldc2_w -6808531365027710701
      // 1f7: lload 1
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast net/minecraft/class_151
      // 1fd: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 200: athrow
      // 201: sipush 32376
      // 204: ldc2_w 8850527248144653956
      // 207: lload 1
      // 208: lxor
      // 209: pop2
      // 20a: pop
      // 20b: ldc "<enc:196d7c9e>"
      // 20d: ldc2_w -6802719451504463568
      // 210: lload 1
      // 211: pop2
      // 212: pop2
      // 213: checkcast java/lang/String
      // 216: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 219: ldc2_w -6804963160377839174
      // 21c: lload 1
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast java/lang/String
      // 222: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 225: aload 4
      // 227: ldc2_w -6805114867413325796
      // 22a: lload 1
      // 22b: pop2
      // 22c: pop2
      // 22d: checkcast net/minecraft/class_2583
      // 230: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 233: astore 6
      // 235: iload 12
      // 237: ifeq 25f
      // 23a: sipush 31745
      // 23d: ldc2_w 7412910187774270698
      // 240: lload 1
      // 241: lxor
      // 242: pop2
      // 243: pop
      // 244: ldc "?PF"
      // 246: ldc2_w -6807059693306009569
      // 249: lload 1
      // 24a: pop2
      // 24b: pop2
      // 24c: checkcast java/lang/String
      // 24f: goto 277
      // 252: ldc2_w -6808531365027710701
      // 255: lload 1
      // 256: pop2
      // 257: pop2
      // 258: checkcast net/minecraft/class_151
      // 25b: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25e: athrow
      // 25f: sipush 31135
      // 262: ldc2_w 2314358476080634227
      // 265: lload 1
      // 266: lxor
      // 267: pop2
      // 268: pop
      // 269: ldc "<enc:31e5f3f0>"
      // 26b: ldc2_w -6802719451504463568
      // 26e: lload 1
      // 26f: pop2
      // 270: pop2
      // 271: checkcast java/lang/String
      // 274: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 277: ldc2_w -6804963160377839174
      // 27a: lload 1
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast java/lang/String
      // 280: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 283: aload 4
      // 285: ldc2_w -6805114867413325796
      // 288: lload 1
      // 289: pop2
      // 28a: pop2
      // 28b: checkcast net/minecraft/class_2583
      // 28e: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 291: astore 7
      // 293: iload 12
      // 295: ifeq 2bd
      // 298: sipush 15746
      // 29b: ldc2_w 7121527217752579449
      // 29e: lload 1
      // 29f: lxor
      // 2a0: pop2
      // 2a1: pop
      // 2a2: ldc "<PF"
      // 2a4: ldc2_w -6807059693306009569
      // 2a7: lload 1
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast java/lang/String
      // 2ad: goto 2d5
      // 2b0: ldc2_w -6808531365027710701
      // 2b3: lload 1
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: checkcast net/minecraft/class_151
      // 2b9: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bc: athrow
      // 2bd: sipush 23065
      // 2c0: ldc2_w 7743560538047544052
      // 2c3: lload 1
      // 2c4: lxor
      // 2c5: pop2
      // 2c6: pop
      // 2c7: ldc "<enc:47c62b8e>"
      // 2c9: ldc2_w -6802719451504463568
      // 2cc: lload 1
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: checkcast java/lang/String
      // 2d2: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 2d5: ldc2_w -6804963160377839174
      // 2d8: lload 1
      // 2d9: pop2
      // 2da: pop2
      // 2db: checkcast java/lang/String
      // 2de: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2e1: aload 4
      // 2e3: ldc2_w -6805114867413325796
      // 2e6: lload 1
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: checkcast net/minecraft/class_2583
      // 2ec: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 2ef: astore 8
      // 2f1: aload 9
      // 2f3: aload 6
      // 2f5: ldc2_w -6806590195431222282
      // 2f8: lload 1
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast net/minecraft/class_2561
      // 2fe: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 301: aload 10
      // 303: aload 7
      // 305: ldc2_w -6806590195431222282
      // 308: lload 1
      // 309: pop2
      // 30a: pop2
      // 30b: checkcast net/minecraft/class_2561
      // 30e: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 311: aload 11
      // 313: aload 8
      // 315: ldc2_w -6806590195431222282
      // 318: lload 1
      // 319: pop2
      // 31a: pop2
      // 31b: checkcast net/minecraft/class_2561
      // 31e: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 321: pop
      // 322: pop2
      // 323: ldc2_w -6808744205991740731
      // 326: lload 1
      // 327: pop2
      // 328: pop2
      // 329: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 32c: ldc2_w -6805740024327236470
      // 32f: lload 1
      // 330: pop2
      // 331: pop2
      // 332: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 335: ldc2_w -6803652551201126053
      // 338: lload 1
      // 339: pop2
      // 33a: pop2
      // 33b: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 33e: dstore 12
      // 340: ldc2_w -6808744205991740731
      // 343: lload 1
      // 344: pop2
      // 345: pop2
      // 346: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 349: ldc2_w -6805740024327236470
      // 34c: lload 1
      // 34d: pop2
      // 34e: pop2
      // 34f: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 352: ldc2_w -6808336656105051605
      // 355: lload 1
      // 356: pop2
      // 357: pop2
      // 358: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 35b: dstore 14
      // 35d: ldc2_w -6808744205991740731
      // 360: lload 1
      // 361: pop2
      // 362: pop2
      // 363: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 366: ldc2_w -6805740024327236470
      // 369: lload 1
      // 36a: pop2
      // 36b: pop2
      // 36c: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 36f: ldc2_w -6806875871205605942
      // 372: lload 1
      // 373: pop2
      // 374: pop2
      // 375: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 378: dstore 16
      // 37a: aload 0
      // 37b: dup
      // 37c: dup2
      // 37d: dload 12
      // 37f: ldc2_w -6806720931237306776
      // 382: lload 1
      // 383: pop2
      // 384: pop2
      // 385: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 388: astore 18
      // 38a: dload 14
      // 38c: ldc2_w -6806720931237306776
      // 38f: lload 1
      // 390: pop2
      // 391: pop2
      // 392: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 395: astore 14
      // 397: dload 16
      // 399: ldc2_w -6806720931237306776
      // 39c: lload 1
      // 39d: pop2
      // 39e: pop2
      // 39f: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 3a2: astore 15
      // 3a4: aload 9
      // 3a6: aload 18
      // 3a8: ldc2_w -6804805975701180850
      // 3ab: lload 1
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: checkcast java/lang/String
      // 3b1: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 3b4: aload 10
      // 3b6: aload 14
      // 3b8: ldc2_w -6804805975701180850
      // 3bb: lload 1
      // 3bc: pop2
      // 3bd: pop2
      // 3be: checkcast java/lang/String
      // 3c1: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 3c4: aload 11
      // 3c6: aload 15
      // 3c8: ldc2_w -6804805975701180850
      // 3cb: lload 1
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: checkcast java/lang/String
      // 3d1: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 3d4: ldc2_w -6805985275643902270
      // 3d7: lload 1
      // 3d8: pop2
      // 3d9: pop2
      // 3da: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 3dd: astore 18
      // 3df: pop
      // 3e0: pop2
      // 3e1: aload 18
      // 3e3: ldc2_w -6808456908270043336
      // 3e6: lload 1
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isNether ()Z
      // 3ec: ifeq 405
      // 3ef: dload 12
      // 3f1: ldc2_w 8.0
      // 3f4: dmul
      // 3f5: goto 40b
      // 3f8: ldc2_w -6808531365027710701
      // 3fb: lload 1
      // 3fc: pop2
      // 3fd: pop2
      // 3fe: checkcast net/minecraft/class_151
      // 401: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 404: athrow
      // 405: dload 12
      // 407: ldc2_w 8.0
      // 40a: ddiv
      // 40b: ldc2_w -6806720931237306776
      // 40e: lload 1
      // 40f: pop2
      // 410: pop2
      // 411: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 414: astore 19
      // 416: aload 0
      // 417: aload 18
      // 419: ldc2_w -6808456908270043336
      // 41c: lload 1
      // 41d: pop2
      // 41e: pop2
      // 41f: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isNether ()Z
      // 422: ifeq 43b
      // 425: dload 16
      // 427: ldc2_w 8.0
      // 42a: dmul
      // 42b: goto 441
      // 42e: ldc2_w -6808531365027710701
      // 431: lload 1
      // 432: pop2
      // 433: pop2
      // 434: checkcast net/minecraft/class_151
      // 437: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43a: athrow
      // 43b: dload 16
      // 43d: ldc2_w 8.0
      // 440: ddiv
      // 441: ldc2_w -6806720931237306776
      // 444: lload 1
      // 445: pop2
      // 446: pop2
      // 447: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 44a: astore 0
      // 44b: ldc2_w -6809143223227516474
      // 44e: lload 1
      // 44f: pop2
      // 450: pop2
      // 451: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 454: aload 6
      // 456: ldc2_w -6806590195431222282
      // 459: lload 1
      // 45a: pop2
      // 45b: pop2
      // 45c: checkcast net/minecraft/class_2561
      // 45f: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 462: aload 19
      // 464: ldc2_w -6804805975701180850
      // 467: lload 1
      // 468: pop2
      // 469: pop2
      // 46a: checkcast java/lang/String
      // 46d: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 470: ldc2_w -6802822734232232686
      // 473: lload 1
      // 474: pop2
      // 475: pop2
      // 476: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.COMMA_SEPARATOR_COMPONENT Lnet/minecraft/class_2561;
      // 479: ldc2_w -6806590195431222282
      // 47c: lload 1
      // 47d: pop2
      // 47e: pop2
      // 47f: checkcast net/minecraft/class_2561
      // 482: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 485: astore 6
      // 487: aload 5
      // 489: ldc2_w -6807001310386797161
      // 48c: lload 1
      // 48d: pop2
      // 48e: pop2
      // 48f: getfield org/rusherhack/client/impl/C_E8093B.ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 492: ldc2_w -6802946287014395696
      // 495: lload 1
      // 496: pop2
      // 497: pop2
      // 498: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 49b: checkcast java/lang/Boolean
      // 49e: ldc2_w -6803464808371140193
      // 4a1: lload 1
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4a7: aload 3
      // 4a8: ifnonnull 52b
      // 4ab: ifeq 502
      // 4ae: goto 4be
      // 4b1: ldc2_w -6808531365027710701
      // 4b4: lload 1
      // 4b5: pop2
      // 4b6: pop2
      // 4b7: checkcast net/minecraft/class_151
      // 4ba: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4bd: athrow
      // 4be: aload 6
      // 4c0: aload 7
      // 4c2: ldc2_w -6806590195431222282
      // 4c5: lload 1
      // 4c6: pop2
      // 4c7: pop2
      // 4c8: checkcast net/minecraft/class_2561
      // 4cb: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 4ce: aload 14
      // 4d0: ldc2_w -6804805975701180850
      // 4d3: lload 1
      // 4d4: pop2
      // 4d5: pop2
      // 4d6: checkcast java/lang/String
      // 4d9: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 4dc: ldc2_w -6802822734232232686
      // 4df: lload 1
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.COMMA_SEPARATOR_COMPONENT Lnet/minecraft/class_2561;
      // 4e5: ldc2_w -6806590195431222282
      // 4e8: lload 1
      // 4e9: pop2
      // 4ea: pop2
      // 4eb: checkcast net/minecraft/class_2561
      // 4ee: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 4f1: pop
      // 4f2: goto 502
      // 4f5: ldc2_w -6808531365027710701
      // 4f8: lload 1
      // 4f9: pop2
      // 4fa: pop2
      // 4fb: checkcast net/minecraft/class_151
      // 4fe: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 501: athrow
      // 502: aload 6
      // 504: aload 8
      // 506: ldc2_w -6806590195431222282
      // 509: lload 1
      // 50a: pop2
      // 50b: pop2
      // 50c: checkcast net/minecraft/class_2561
      // 50f: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 512: aload 0
      // 513: ldc2_w -6804805975701180850
      // 516: lload 1
      // 517: pop2
      // 518: pop2
      // 519: checkcast java/lang/String
      // 51c: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 51f: pop
      // 520: aload 18
      // 522: ldc2_w -6806663558233028930
      // 525: lload 1
      // 526: pop2
      // 527: pop2
      // 528: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isEnd ()Z
      // 52b: aload 3
      // 52c: ifnonnull 559
      // 52f: ifne 558
      // 532: goto 542
      // 535: ldc2_w -6808531365027710701
      // 538: lload 1
      // 539: pop2
      // 53a: pop2
      // 53b: checkcast net/minecraft/class_151
      // 53e: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 541: athrow
      // 542: bipush 3
      // 543: bipush 1
      // 544: ishr
      // 545: dup
      // 546: dup
      // 547: pop2
      // 548: goto 55c
      // 54b: ldc2_w -6808531365027710701
      // 54e: lload 1
      // 54f: pop2
      // 550: pop2
      // 551: checkcast net/minecraft/class_151
      // 554: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 557: athrow
      // 558: bipush 0
      // 559: bipush 1
      // 55a: dup
      // 55b: pop2
      // 55c: istore 7
      // 55e: aload 5
      // 560: ldc2_w -6806326565414983909
      // 563: lload 1
      // 564: pop2
      // 565: pop2
      // 566: getfield org/rusherhack/client/impl/C_E8093B.Ǻ Lorg/rusherhack/core/setting/EnumSetting;
      // 569: ldc2_w -6802946287014395696
      // 56c: lload 1
      // 56d: pop2
      // 56e: pop2
      // 56f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 572: checkcast org/rusherhack/client/impl/Enum_F9AD51
      // 575: ldc2_w -6803213823910724812
      // 578: lload 1
      // 579: pop2
      // 57a: pop2
      // 57b: getstatic org/rusherhack/client/impl/Enum_F9AD51.SEPARATED Lorg/rusherhack/client/impl/Enum_F9AD51;
      // 57e: ldc2_w -6806150404135620538
      // 581: lload 1
      // 582: pop2
      // 583: pop2
      // 584: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 587: aload 3
      // 588: ifnonnull 5a0
      // 58b: ifeq 6df
      // 58e: goto 59e
      // 591: ldc2_w -6808531365027710701
      // 594: lload 1
      // 595: pop2
      // 596: pop2
      // 597: checkcast net/minecraft/class_151
      // 59a: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59d: athrow
      // 59e: iload 7
      // 5a0: aload 3
      // 5a1: ifnonnull 685
      // 5a4: ifeq 6df
      // 5a7: goto 5b7
      // 5aa: ldc2_w -6808531365027710701
      // 5ad: lload 1
      // 5ae: pop2
      // 5af: pop2
      // 5b0: checkcast net/minecraft/class_151
      // 5b3: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b6: athrow
      // 5b7: aload 9
      // 5b9: sipush 10104
      // 5bc: ldc2_w 4160925866528835470
      // 5bf: lload 1
      // 5c0: lxor
      // 5c1: pop2
      // 5c2: pop
      // 5c3: ldc_w " (%s)"
      // 5c6: ldc2_w -6807059693306009569
      // 5c9: lload 1
      // 5ca: pop2
      // 5cb: pop2
      // 5cc: checkcast java/lang/String
      // 5cf: bipush 3
      // 5d0: bipush 5
      // 5d1: iand
      // 5d2: dup
      // 5d3: dup
      // 5d4: pop2
      // 5d5: anewarray 306
      // 5d8: bipush 1
      // 5d9: dup
      // 5da: pop2
      // 5db: dup
      // 5dc: bipush 3
      // 5dd: bipush 4
      // 5de: iand
      // 5df: bipush 1
      // 5e0: dup
      // 5e1: pop2
      // 5e2: aload 19
      // 5e4: aastore
      // 5e5: ldc2_w -6806454473040889708
      // 5e8: lload 1
      // 5e9: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8093B.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: ldc2_w -6804805975701180850
      // 5f1: lload 1
      // 5f2: pop2
      // 5f3: pop2
      // 5f4: checkcast java/lang/String
      // 5f7: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 5fa: pop
      // 5fb: aload 11
      // 5fd: sipush 20755
      // 600: ldc2_w 6411368216823984608
      // 603: lload 1
      // 604: lxor
      // 605: pop2
      // 606: pop
      // 607: ldc_w "<enc:4faaf13a>"
      // 60a: ldc2_w -6802719451504463568
      // 60d: lload 1
      // 60e: pop2
      // 60f: pop2
      // 610: checkcast java/lang/String
      // 613: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 616: bipush 3
      // 617: bipush 1
      // 618: ishr
      // 619: dup
      // 61a: dup
      // 61b: pop2
      // 61c: anewarray 306
      // 61f: bipush 1
      // 620: dup
      // 621: pop2
      // 622: dup
      // 623: bipush 5
      // 624: bipush 3
      // 625: ishr
      // 626: bipush 1
      // 627: dup
      // 628: pop2
      // 629: aload 0
      // 62a: aastore
      // 62b: ldc2_w -6806454473040889708
      // 62e: lload 1
      // 62f: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8093B.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: ldc2_w -6804805975701180850
      // 637: lload 1
      // 638: pop2
      // 639: pop2
      // 63a: checkcast java/lang/String
      // 63d: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 640: aload 3
      // 641: ifnonnull 6de
      // 644: goto 654
      // 647: ldc2_w -6808531365027710701
      // 64a: lload 1
      // 64b: pop2
      // 64c: pop2
      // 64d: checkcast net/minecraft/class_151
      // 650: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 653: athrow
      // 654: pop
      // 655: aload 5
      // 657: ldc2_w -6807001310386797161
      // 65a: lload 1
      // 65b: pop2
      // 65c: pop2
      // 65d: getfield org/rusherhack/client/impl/C_E8093B.ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 660: ldc2_w -6802946287014395696
      // 663: lload 1
      // 664: pop2
      // 665: pop2
      // 666: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 669: checkcast java/lang/Boolean
      // 66c: ldc2_w -6803464808371140193
      // 66f: lload 1
      // 670: pop2
      // 671: pop2
      // 672: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 675: goto 685
      // 678: ldc2_w -6808531365027710701
      // 67b: lload 1
      // 67c: pop2
      // 67d: pop2
      // 67e: checkcast net/minecraft/class_151
      // 681: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 684: athrow
      // 685: ifeq 6df
      // 688: aload 10
      // 68a: sipush 17192
      // 68d: ldc2_w 5623642239281292240
      // 690: lload 1
      // 691: lxor
      // 692: pop2
      // 693: pop
      // 694: ldc_w " (%s)"
      // 697: ldc2_w -6807059693306009569
      // 69a: lload 1
      // 69b: pop2
      // 69c: pop2
      // 69d: checkcast java/lang/String
      // 6a0: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 6a3: bipush 4
      // 6a4: bipush 5
      // 6a5: ixor
      // 6a6: dup
      // 6a7: dup
      // 6a8: pop2
      // 6a9: anewarray 306
      // 6ac: bipush 1
      // 6ad: dup
      // 6ae: pop2
      // 6af: dup
      // 6b0: bipush 3
      // 6b1: bipush 4
      // 6b2: iand
      // 6b3: bipush 1
      // 6b4: dup
      // 6b5: pop2
      // 6b6: aload 14
      // 6b8: aastore
      // 6b9: ldc2_w -6806454473040889708
      // 6bc: lload 1
      // 6bd: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8093B.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c2: ldc2_w -6804805975701180850
      // 6c5: lload 1
      // 6c6: pop2
      // 6c7: pop2
      // 6c8: checkcast java/lang/String
      // 6cb: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 6ce: goto 6de
      // 6d1: ldc2_w -6808531365027710701
      // 6d4: lload 1
      // 6d5: pop2
      // 6d6: pop2
      // 6d7: checkcast net/minecraft/class_151
      // 6da: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6dd: athrow
      // 6de: pop
      // 6df: new java/util/ArrayList
      // 6e2: dup
      // 6e3: invokespecial java/util/ArrayList.<init> ()V
      // 6e6: astore 0
      // 6e7: aload 5
      // 6e9: ldc2_w -6806326565414983909
      // 6ec: lload 1
      // 6ed: pop2
      // 6ee: pop2
      // 6ef: getfield org/rusherhack/client/impl/C_E8093B.Ǻ Lorg/rusherhack/core/setting/EnumSetting;
      // 6f2: ldc2_w -6802946287014395696
      // 6f5: lload 1
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6fb: checkcast org/rusherhack/client/impl/Enum_F9AD51
      // 6fe: ldc2_w -6806522576404172715
      // 701: lload 1
      // 702: pop2
      // 703: pop2
      // 704: invokevirtual java/lang/Enum.ordinal ()I
      // 707: aload 3
      // 708: ifnonnull 99a
      // 70b: lookupswitch 643 2 2 472 3 38
      // 724: ldc2_w -6808531365027710701
      // 727: lload 1
      // 728: pop2
      // 729: pop2
      // 72a: checkcast net/minecraft/class_151
      // 72d: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 730: athrow
      // 731: ldc2_w -6809143223227516474
      // 734: lload 1
      // 735: pop2
      // 736: pop2
      // 737: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 73a: sipush 26315
      // 73d: ldc2_w 1911324302827701814
      // 740: lload 1
      // 741: lxor
      // 742: pop2
      // 743: pop
      // 744: ldc_w "<enc:27a22ab0>"
      // 747: ldc2_w -6802719451504463568
      // 74a: lload 1
      // 74b: pop2
      // 74c: pop2
      // 74d: checkcast java/lang/String
      // 750: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 753: ldc2_w -6804963160377839174
      // 756: lload 1
      // 757: pop2
      // 758: pop2
      // 759: checkcast java/lang/String
      // 75c: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 75f: aload 4
      // 761: ldc2_w -6805114867413325796
      // 764: lload 1
      // 765: pop2
      // 766: pop2
      // 767: checkcast net/minecraft/class_2583
      // 76a: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 76d: ldc2_w -6806590195431222282
      // 770: lload 1
      // 771: pop2
      // 772: pop2
      // 773: checkcast net/minecraft/class_2561
      // 776: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 779: aload 9
      // 77b: ldc2_w -6806590195431222282
      // 77e: lload 1
      // 77f: pop2
      // 780: pop2
      // 781: checkcast net/minecraft/class_2561
      // 784: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 787: sipush 13201
      // 78a: ldc2_w 822642606525223801
      // 78d: lload 1
      // 78e: lxor
      // 78f: pop2
      // 790: pop
      // 791: ldc_w "FF"
      // 794: ldc2_w -6807059693306009569
      // 797: lload 1
      // 798: pop2
      // 799: pop2
      // 79a: checkcast java/lang/String
      // 79d: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 7a0: ldc2_w -6804963160377839174
      // 7a3: lload 1
      // 7a4: pop2
      // 7a5: pop2
      // 7a6: checkcast java/lang/String
      // 7a9: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 7ac: ldc2_w -6806590195431222282
      // 7af: lload 1
      // 7b0: pop2
      // 7b1: pop2
      // 7b2: checkcast net/minecraft/class_2561
      // 7b5: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 7b8: aload 10
      // 7ba: ldc2_w -6806590195431222282
      // 7bd: lload 1
      // 7be: pop2
      // 7bf: pop2
      // 7c0: checkcast net/minecraft/class_2561
      // 7c3: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 7c6: sipush 18916
      // 7c9: ldc2_w 6033963444582377744
      // 7cc: lload 1
      // 7cd: lxor
      // 7ce: pop2
      // 7cf: pop
      // 7d0: ldc_w "<enc:155d00b5>"
      // 7d3: ldc2_w -6802719451504463568
      // 7d6: lload 1
      // 7d7: pop2
      // 7d8: pop2
      // 7d9: checkcast java/lang/String
      // 7dc: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 7df: ldc2_w -6804963160377839174
      // 7e2: lload 1
      // 7e3: pop2
      // 7e4: pop2
      // 7e5: checkcast java/lang/String
      // 7e8: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 7eb: ldc2_w -6806590195431222282
      // 7ee: lload 1
      // 7ef: pop2
      // 7f0: pop2
      // 7f1: checkcast net/minecraft/class_2561
      // 7f4: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 7f7: aload 11
      // 7f9: ldc2_w -6806590195431222282
      // 7fc: lload 1
      // 7fd: pop2
      // 7fe: pop2
      // 7ff: checkcast net/minecraft/class_2561
      // 802: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 805: astore 8
      // 807: iload 7
      // 809: aload 0
      // 80a: aload 8
      // 80c: ldc2_w -6804420230456232613
      // 80f: lload 1
      // 810: pop2
      // 811: pop2
      // 812: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 815: pop
      // 816: aload 3
      // 817: ifnonnull 848
      // 81a: ifeq 9b4
      // 81d: goto 82d
      // 820: ldc2_w -6808531365027710701
      // 823: lload 1
      // 824: pop2
      // 825: pop2
      // 826: checkcast net/minecraft/class_151
      // 829: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82c: athrow
      // 82d: aload 18
      // 82f: ldc2_w -6805377158153531088
      // 832: lload 1
      // 833: pop2
      // 834: pop2
      // 835: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isOverworld ()Z
      // 838: goto 848
      // 83b: ldc2_w -6808531365027710701
      // 83e: lload 1
      // 83f: pop2
      // 840: pop2
      // 841: checkcast net/minecraft/class_151
      // 844: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 847: athrow
      // 848: ifeq 874
      // 84b: sipush 22702
      // 84e: ldc2_w 2601341988321392719
      // 851: lload 1
      // 852: lxor
      // 853: pop2
      // 854: pop
      // 855: ldc_w "Nether: "
      // 858: ldc2_w -6807059693306009569
      // 85b: lload 1
      // 85c: pop2
      // 85d: pop2
      // 85e: checkcast java/lang/String
      // 861: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 864: goto 88d
      // 867: ldc2_w -6808531365027710701
      // 86a: lload 1
      // 86b: pop2
      // 86c: pop2
      // 86d: checkcast net/minecraft/class_151
      // 870: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 873: athrow
      // 874: sipush 20003
      // 877: ldc2_w 1474999481289764545
      // 87a: lload 1
      // 87b: lxor
      // 87c: pop2
      // 87d: pop
      // 87e: ldc_w "<enc:2b84d474>"
      // 881: ldc2_w -6802719451504463568
      // 884: lload 1
      // 885: pop2
      // 886: pop2
      // 887: checkcast java/lang/String
      // 88a: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 88d: astore 8
      // 88f: ldc2_w -6809143223227516474
      // 892: lload 1
      // 893: pop2
      // 894: pop2
      // 895: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 898: aload 8
      // 89a: ldc2_w -6804963160377839174
      // 89d: lload 1
      // 89e: pop2
      // 89f: pop2
      // 8a0: checkcast java/lang/String
      // 8a3: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 8a6: aload 4
      // 8a8: ldc2_w -6805114867413325796
      // 8ab: lload 1
      // 8ac: pop2
      // 8ad: pop2
      // 8ae: checkcast net/minecraft/class_2583
      // 8b1: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 8b4: ldc2_w -6806590195431222282
      // 8b7: lload 1
      // 8b8: pop2
      // 8b9: pop2
      // 8ba: checkcast net/minecraft/class_2561
      // 8bd: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 8c0: aload 6
      // 8c2: ldc2_w -6806590195431222282
      // 8c5: lload 1
      // 8c6: pop2
      // 8c7: pop2
      // 8c8: checkcast net/minecraft/class_2561
      // 8cb: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 8ce: astore 4
      // 8d0: aload 0
      // 8d1: aload 4
      // 8d3: ldc2_w -6804420230456232613
      // 8d6: lload 1
      // 8d7: pop2
      // 8d8: pop2
      // 8d9: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 8dc: pop
      // 8dd: goto 9b4
      // 8e0: goto 8e4
      // 8e3: aload 0
      // 8e4: bipush 0
      // 8e5: ifne 8e0
      // 8e8: aload 9
      // 8ea: ldc2_w -6804420230456232613
      // 8ed: lload 1
      // 8ee: pop2
      // 8ef: pop2
      // 8f0: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 8f3: aload 0
      // 8f4: aload 10
      // 8f6: ldc2_w -6804420230456232613
      // 8f9: lload 1
      // 8fa: pop2
      // 8fb: pop2
      // 8fc: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 8ff: aload 0
      // 900: aload 11
      // 902: ldc2_w -6804420230456232613
      // 905: lload 1
      // 906: pop2
      // 907: pop2
      // 908: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 90b: pop
      // 90c: pop2
      // 90d: iload 7
      // 90f: ifeq 9b4
      // 912: goto 922
      // 915: ldc2_w -6808531365027710701
      // 918: lload 1
      // 919: pop2
      // 91a: pop2
      // 91b: checkcast net/minecraft/class_151
      // 91e: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 921: athrow
      // 922: aload 0
      // 923: dup
      // 924: ldc_w "="
      // 927: ldc2_w -6807059693306009569
      // 92a: lload 1
      // 92b: pop2
      // 92c: pop2
      // 92d: checkcast java/lang/String
      // 930: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 933: ldc2_w -6804963160377839174
      // 936: lload 1
      // 937: pop2
      // 938: pop2
      // 939: checkcast java/lang/String
      // 93c: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 93f: aload 6
      // 941: ldc2_w -6806590195431222282
      // 944: lload 1
      // 945: pop2
      // 946: pop2
      // 947: checkcast net/minecraft/class_2561
      // 94a: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 94d: ldc_w "h"
      // 950: ldc2_w -6802719451504463568
      // 953: lload 1
      // 954: pop2
      // 955: pop2
      // 956: checkcast java/lang/String
      // 959: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 95c: ldc2_w -6804963160377839174
      // 95f: lload 1
      // 960: pop2
      // 961: pop2
      // 962: checkcast java/lang/String
      // 965: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 968: ldc2_w -6806590195431222282
      // 96b: lload 1
      // 96c: pop2
      // 96d: pop2
      // 96e: checkcast net/minecraft/class_2561
      // 971: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 974: ldc2_w -6804420230456232613
      // 977: lload 1
      // 978: pop2
      // 979: pop2
      // 97a: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 97d: pop
      // 97e: goto 9b5
      // 981: ldc2_w -6808531365027710701
      // 984: lload 1
      // 985: pop2
      // 986: pop2
      // 987: checkcast net/minecraft/class_151
      // 98a: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 98d: athrow
      // 98e: aload 0
      // 98f: aload 9
      // 991: ldc2_w -6804420230456232613
      // 994: lload 1
      // 995: pop2
      // 996: pop2
      // 997: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 99a: aload 0
      // 99b: aload 10
      // 99d: ldc2_w -6804420230456232613
      // 9a0: lload 1
      // 9a1: pop2
      // 9a2: pop2
      // 9a3: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 9a6: aload 0
      // 9a7: aload 11
      // 9a9: ldc2_w -6804420230456232613
      // 9ac: lload 1
      // 9ad: pop2
      // 9ae: pop2
      // 9af: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 9b2: pop
      // 9b3: pop2
      // 9b4: aload 0
      // 9b5: bipush 0
      // 9b6: bipush 1
      // 9b7: dup
      // 9b8: pop2
      // 9b9: anewarray 137
      // 9bc: bipush 1
      // 9bd: dup
      // 9be: pop2
      // 9bf: ldc2_w -6805051723689283993
      // 9c2: lload 1
      // 9c3: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E8093B.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c8: checkcast [Lnet/minecraft/class_2561;
      // 9cb: areturn
   }

   public String Ƚ() {
      long var1 = e ^ 98528234503131L;
      long var10000 = 2625058228872558061L;
      Setting[] var11 = C_7A0C66.ʊ();
      short var10003 = 614;
      long var10004 = 8140909721202763637L ^ var1;
      var10004 = 2625133373716377081L;
      StringJoiner var4 = new StringJoiner(PlayerReference.$("FF"));
      long var10002 = 2626578378210154757L;
      class_2561[] var7;
      int var6 = (var7 = this.getComponents()).length;
      Setting[] var3 = var11;
      int var12 = 3 & 4;
      boolean var17 = true;
      int var10 = var12;

      while (true) {
         if (var12 >= var6) {
            var13 = var4;
            break;
         }

         class_2561 var8 = var7[var10];

         try {
            var10++;
            var10002 = 2625452152389231405L;
            String var14 = var8.getString();
            var10002 = 2626205319320737019L;
            var14 = ChatUtils.stripFormatting(var14);
            var10002 = 2622494908734212220L;
            var13 = var4.add(var14);
            if (var3 != null) {
               break;
            }

            var12 = var10;
         } catch (class_151 var9) {
            long var10001 = 2622523698943655157L;
            throw a(var9);
         }
      }

      long var16 = 2627535587007596951L;
      return var13.toString();
   }

   public C_E8093B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E8093B.e J
      // 003: ldc2_w 7936453789955
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: dup
      // 00a: dup2
      // 00b: dup2
      // 00c: sipush 13920
      // 00f: ldc2_w 5197309324745974192
      // 012: lload 1
      // 013: lxor
      // 014: pop2
      // 015: pop
      // 016: ldc_w "Position"
      // 019: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 01c: invokespecial org/rusherhack/client/api/feature/hud/ShortListHudElement.<init> (Ljava/lang/String;)V
      // 01f: new java/text/DecimalFormat
      // 022: aload 0
      // 023: dup_x2
      // 024: dup
      // 025: pop2
      // 026: dup
      // 027: sipush 1429
      // 02a: ldc2_w 6129589077674824260
      // 02d: lload 1
      // 02e: lxor
      // 02f: pop2
      // 030: pop
      // 031: ldc_w "ZHZV"
      // 034: ldc2_w -7586869587337306335
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: checkcast java/lang/String
      // 03d: invokespecial java/text/DecimalFormat.<init> (Ljava/lang/String;)V
      // 040: putfield org/rusherhack/client/impl/C_E8093B.Ӛ Ljava/text/DecimalFormat;
      // 043: new java/text/DecimalFormat
      // 046: aload 0
      // 047: dup
      // 048: pop2
      // 049: dup
      // 04a: sipush 16188
      // 04d: ldc2_w 5963907440985975029
      // 050: lload 1
      // 051: lxor
      // 052: pop2
      // 053: pop
      // 054: ldc_w "<enc:60607fab>"
      // 057: ldc2_w -7590373265110366706
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast java/lang/String
      // 060: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 063: invokespecial java/text/DecimalFormat.<init> (Ljava/lang/String;)V
      // 066: putfield org/rusherhack/client/impl/C_E8093B.ƫ Ljava/text/DecimalFormat;
      // 069: new java/text/DecimalFormat
      // 06c: aload 0
      // 06d: dup
      // 06e: pop2
      // 06f: dup
      // 070: ldc_w "E"
      // 073: ldc2_w -7586869587337306335
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/String
      // 07c: invokespecial java/text/DecimalFormat.<init> (Ljava/lang/String;)V
      // 07f: putfield org/rusherhack/client/impl/C_E8093B.Ƽ Ljava/text/DecimalFormat;
      // 082: new java/text/DecimalFormat
      // 085: aload 0
      // 086: dup
      // 087: pop2
      // 088: dup
      // 089: sipush 14589
      // 08c: ldc2_w 3152988209100042045
      // 08f: lload 1
      // 090: lxor
      // 091: pop2
      // 092: pop
      // 093: ldc_w "<enc:5d3b2d9a>"
      // 096: ldc2_w -7590373265110366706
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast java/lang/String
      // 09f: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 0a2: invokespecial java/text/DecimalFormat.<init> (Ljava/lang/String;)V
      // 0a5: putfield org/rusherhack/client/impl/C_E8093B.Ȱ Ljava/text/DecimalFormat;
      // 0a8: new org/rusherhack/core/setting/EnumSetting
      // 0ab: aload 0
      // 0ac: dup
      // 0ad: pop2
      // 0ae: dup
      // 0af: sipush 1611
      // 0b2: ldc2_w 2738369175767191967
      // 0b5: lload 1
      // 0b6: lxor
      // 0b7: pop2
      // 0b8: pop
      // 0b9: ldc_w "Interdimensional"
      // 0bc: ldc2_w -7586869587337306335
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/String
      // 0c5: ldc2_w -7590729095427650550
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic org/rusherhack/client/impl/Enum_F9AD51.SEPARATED Lorg/rusherhack/client/impl/Enum_F9AD51;
      // 0ce: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 0d1: putfield org/rusherhack/client/impl/C_E8093B.Ǻ Lorg/rusherhack/core/setting/EnumSetting;
      // 0d4: new org/rusherhack/core/setting/BooleanSetting
      // 0d7: aload 0
      // 0d8: dup
      // 0d9: pop2
      // 0da: dup
      // 0db: sipush 11936
      // 0de: ldc2_w 1463688002731981166
      // 0e1: lload 1
      // 0e2: lxor
      // 0e3: pop2
      // 0e4: pop
      // 0e5: ldc_w "|6A=G<\\5P6F1Z6T4l"
      // 0e8: ldc2_w -7590373265110366706
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/String
      // 0f1: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 0f4: bipush 3
      // 0f5: bipush 2
      // 0f6: ishr
      // 0f7: bipush 1
      // 0f8: dup
      // 0f9: pop2
      // 0fa: ldc2_w -7587116733430206968
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 103: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 106: aload 0
      // 107: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/C_E8093B;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/C_E8093B.lambda$new$0 ()Z, ()Z ]
      // 10c: ldc2_w -7588446554107852548
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/util/function/BooleanSupplier
      // 115: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 118: putfield org/rusherhack/client/impl/C_E8093B.ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 11b: new org/rusherhack/core/setting/BooleanSetting
      // 11e: aload 0
      // 11f: dup_x1
      // 120: dup_x1
      // 121: dup
      // 122: pop2
      // 123: dup
      // 124: sipush 19394
      // 127: ldc2_w 4459510063744015365
      // 12a: lload 1
      // 12b: lxor
      // 12c: pop2
      // 12d: pop
      // 12e: ldc_w "Label"
      // 131: ldc2_w -7586869587337306335
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/String
      // 13a: bipush 4
      // 13b: bipush 5
      // 13c: ixor
      // 13d: dup
      // 13e: dup
      // 13f: pop2
      // 140: ldc2_w -7587116733430206968
      // 143: lload 1
      // 144: pop2
      // 145: pop2
      // 146: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 149: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 14c: putfield org/rusherhack/client/impl/C_E8093B.ӆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 14f: new org/rusherhack/core/setting/BooleanSetting
      // 152: aload 0
      // 153: dup_x2
      // 154: dup
      // 155: pop2
      // 156: dup
      // 157: sipush 12088
      // 15a: ldc2_w 43894934249257209
      // 15d: lload 1
      // 15e: lxor
      // 15f: pop2
      // 160: pop
      // 161: ldc_w "v7Y7["
      // 164: ldc2_w -7590373265110366706
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: checkcast java/lang/String
      // 16d: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 170: bipush 5
      // 171: bipush 2
      // 172: ishr
      // 173: dup
      // 174: dup
      // 175: pop2
      // 176: ldc2_w -7587116733430206968
      // 179: lload 1
      // 17a: pop2
      // 17b: pop2
      // 17c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 17f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 182: putfield org/rusherhack/client/impl/C_E8093B.ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 185: new org/rusherhack/client/impl/C_1665A6
      // 188: aload 0
      // 189: dup
      // 18a: pop2
      // 18b: dup
      // 18c: aload 0
      // 18d: sipush 23524
      // 190: ldc2_w 3365458961608297512
      // 193: lload 1
      // 194: lxor
      // 195: pop2
      // 196: pop
      // 197: ldc_w "Color"
      // 19a: ldc2_w -7586869587337306335
      // 19d: lload 1
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast java/lang/String
      // 1a3: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a6: new java/awt/Color
      // 1a9: dup
      // 1aa: bipush 3
      // 1ab: bipush 4
      // 1ac: iand
      // 1ad: bipush 1
      // 1ae: dup
      // 1af: pop2
      // 1b0: sipush 21341
      // 1b3: ldc2_w 724523853970225324
      // 1b6: lload 1
      // 1b7: lxor
      // 1b8: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_E8093B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: bipush 1
      // 1be: dup
      // 1bf: pop2
      // 1c0: sipush 28762
      // 1c3: ldc2_w 7565534084556135338
      // 1c6: lload 1
      // 1c7: lxor
      // 1c8: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_E8093B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: bipush 1
      // 1ce: dup
      // 1cf: pop2
      // 1d0: invokespecial java/awt/Color.<init> (III)V
      // 1d3: invokespecial org/rusherhack/client/impl/C_1665A6.<init> (Lorg/rusherhack/client/impl/C_E8093B;Ljava/lang/String;Ljava/awt/Color;)V
      // 1d6: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/C_E8093B.lambda$new$1 ()Z, ()Z ]
      // 1db: ldc2_w -7586725405240961243
      // 1de: lload 1
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast java/util/function/BooleanSupplier
      // 1e4: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1e7: bipush 3
      // 1e8: bipush 4
      // 1e9: iand
      // 1ea: bipush 1
      // 1eb: dup
      // 1ec: pop2
      // 1ed: ldc2_w -7590484290363573224
      // 1f0: lload 1
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setAlphaAllowed (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1f6: putfield org/rusherhack/client/impl/C_E8093B.Ӈ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1f9: ldc2_w -7586794992182327499
      // 1fc: lload 1
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 202: aload 0
      // 203: dup
      // 204: bipush 3
      // 205: bipush 1
      // 206: ishr
      // 207: aload 0
      // 208: dup_x2
      // 209: sipush 32367
      // 20c: ldc2_w 4011452570411100587
      // 20f: lload 1
      // 210: lxor
      // 211: pop2
      // 212: pop
      // 213: ldc_w "The player's current coordinates"
      // 216: aload 0
      // 217: dup
      // 218: dup_x2
      // 219: new org/rusherhack/core/setting/BooleanSetting
      // 21c: aload 0
      // 21d: dup
      // 21e: pop2
      // 21f: dup
      // 220: sipush 29482
      // 223: ldc2_w 8766366831443043581
      // 226: lload 1
      // 227: lxor
      // 228: pop2
      // 229: pop
      // 22a: ldc_w "v7X5T"
      // 22d: ldc2_w -7590373265110366706
      // 230: lload 1
      // 231: pop2
      // 232: pop2
      // 233: checkcast java/lang/String
      // 236: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 239: bipush 5
      // 23a: bipush 3
      // 23b: ishr
      // 23c: bipush 1
      // 23d: dup
      // 23e: pop2
      // 23f: ldc2_w -7587116733430206968
      // 242: lload 1
      // 243: pop2
      // 244: pop2
      // 245: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 248: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 24b: putfield org/rusherhack/client/impl/C_E8093B.я Lorg/rusherhack/core/setting/BooleanSetting;
      // 24e: new org/rusherhack/core/setting/BooleanSetting
      // 251: aload 0
      // 252: dup
      // 253: pop2
      // 254: dup
      // 255: sipush 29577
      // 258: ldc2_w 859914144995370054
      // 25b: lload 1
      // 25c: lxor
      // 25d: pop2
      // 25e: pop
      // 25f: ldc_w "Decimals"
      // 262: ldc2_w -7586869587337306335
      // 265: lload 1
      // 266: pop2
      // 267: pop2
      // 268: checkcast java/lang/String
      // 26b: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 26e: bipush 4
      // 26f: bipush 5
      // 270: ixor
      // 271: dup
      // 272: dup
      // 273: pop2
      // 274: ldc2_w -7587116733430206968
      // 277: lload 1
      // 278: pop2
      // 279: pop2
      // 27a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 280: putfield org/rusherhack/client/impl/C_E8093B.Š Lorg/rusherhack/core/setting/BooleanSetting;
      // 283: ldc2_w -7590373265110366706
      // 286: lload 1
      // 287: pop2
      // 288: pop2
      // 289: checkcast java/lang/String
      // 28c: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 28f: ldc2_w -7584881162764063031
      // 292: lload 1
      // 293: pop2
      // 294: pop2
      // 295: checkcast java/lang/String
      // 298: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setDescription (Ljava/lang/String;)V
      // 29b: ldc2_w -7587665744888680043
      // 29e: lload 1
      // 29f: pop2
      // 2a0: pop2
      // 2a1: putstatic org/rusherhack/client/impl/C_E8093B.Ǵ Lorg/rusherhack/client/impl/C_E8093B;
      // 2a4: bipush 1
      // 2a5: dup
      // 2a6: pop2
      // 2a7: ldc2_w -7587781372207870076
      // 2aa: lload 1
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setToggled (Z)V
      // 2b0: ldc2_w -7586971373934353169
      // 2b3: lload 1
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: getstatic org/rusherhack/client/api/feature/hud/HudElement$SnapPoint.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 2b9: ldc2_w -7584962950814767640
      // 2bc: lload 1
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast org/rusherhack/client/api/feature/hud/HudElement$SnapPoint
      // 2c2: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setSnapPoint (Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;)V
      // 2c5: ldc2_w -7590049353267807014
      // 2c8: lload 1
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: getfield org/rusherhack/client/impl/C_E8093B.ӆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2ce: bipush 2
      // 2cf: bipush 1
      // 2d0: dup
      // 2d1: pop2
      // 2d2: anewarray 91
      // 2d5: bipush 1
      // 2d6: dup
      // 2d7: pop2
      // 2d8: dup
      // 2d9: bipush 3
      // 2da: bipush 3
      // 2db: ixor
      // 2dc: bipush 1
      // 2dd: dup
      // 2de: pop2
      // 2df: aload 0
      // 2e0: ldc2_w -7587822260255821275
      // 2e3: lload 1
      // 2e4: pop2
      // 2e5: pop2
      // 2e6: getfield org/rusherhack/client/impl/C_E8093B.ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2e9: aastore
      // 2ea: dup
      // 2eb: bipush 3
      // 2ec: bipush 5
      // 2ed: iand
      // 2ee: dup
      // 2ef: dup
      // 2f0: pop2
      // 2f1: aload 0
      // 2f2: ldc2_w -7590783816807419471
      // 2f5: lload 1
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: getfield org/rusherhack/client/impl/C_E8093B.Ӈ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 2fb: aastore
      // 2fc: ldc2_w -7588998795569161155
      // 2ff: lload 1
      // 300: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E8093B.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: aload 0
      // 306: bipush 5
      // 307: bipush 1
      // 308: dup
      // 309: pop2
      // 30a: anewarray 91
      // 30d: bipush 1
      // 30e: dup
      // 30f: pop2
      // 310: dup
      // 311: bipush 3
      // 312: bipush 3
      // 313: ixor
      // 314: bipush 1
      // 315: dup
      // 316: pop2
      // 317: aload 0
      // 318: ldc2_w -7587049127243640795
      // 31b: lload 1
      // 31c: pop2
      // 31d: pop2
      // 31e: getfield org/rusherhack/client/impl/C_E8093B.Ǻ Lorg/rusherhack/core/setting/EnumSetting;
      // 321: aastore
      // 322: dup
      // 323: bipush 3
      // 324: bipush 1
      // 325: ishr
      // 326: dup
      // 327: dup
      // 328: pop2
      // 329: aload 0
      // 32a: ldc2_w -7586633156211445079
      // 32d: lload 1
      // 32e: pop2
      // 32f: pop2
      // 330: getfield org/rusherhack/client/impl/C_E8093B.ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 333: aastore
      // 334: dup
      // 335: bipush 2
      // 336: bipush 1
      // 337: dup
      // 338: pop2
      // 339: aload 0
      // 33a: ldc2_w -7590049353267807014
      // 33d: lload 1
      // 33e: pop2
      // 33f: pop2
      // 340: getfield org/rusherhack/client/impl/C_E8093B.ӆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 343: aastore
      // 344: dup
      // 345: bipush 3
      // 346: bipush 1
      // 347: dup
      // 348: pop2
      // 349: aload 0
      // 34a: ldc2_w -7588196242952347366
      // 34d: lload 1
      // 34e: pop2
      // 34f: pop2
      // 350: getfield org/rusherhack/client/impl/C_E8093B.я Lorg/rusherhack/core/setting/BooleanSetting;
      // 353: aastore
      // 354: dup
      // 355: bipush 4
      // 356: bipush 1
      // 357: dup
      // 358: pop2
      // 359: aload 0
      // 35a: ldc2_w -7588286499323950705
      // 35d: lload 1
      // 35e: pop2
      // 35f: pop2
      // 360: getfield org/rusherhack/client/impl/C_E8093B.Š Lorg/rusherhack/core/setting/BooleanSetting;
      // 363: aastore
      // 364: ldc2_w -7589831730288161731
      // 367: lload 1
      // 368: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E8093B.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: astore 3
      // 36e: aload 3
      // 36f: ifnull 3a9
      // 372: ldc2_w -7590203213825268420
      // 375: lload 1
      // 376: pop2
      // 377: pop2
      // 378: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 37b: ifeq 39f
      // 37e: goto 38e
      // 381: ldc2_w -7584820695637635539
      // 384: lload 1
      // 385: pop2
      // 386: pop2
      // 387: checkcast net/minecraft/class_151
      // 38a: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38d: athrow
      // 38e: bipush 0
      // 38f: goto 3a0
      // 392: ldc2_w -7584820695637635539
      // 395: lload 1
      // 396: pop2
      // 397: pop2
      // 398: checkcast net/minecraft/class_151
      // 39b: invokestatic org/rusherhack/client/impl/C_E8093B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39e: athrow
      // 39f: bipush 1
      // 3a0: ldc2_w -7589755908142249308
      // 3a3: lload 1
      // 3a4: pop2
      // 3a5: pop2
      // 3a6: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 3a9: return
   }

   static {
      l();
      long var11 = e ^ 13796946860920L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[27];
      int var18 = 0;
      String var17 = "Î>ÝØx<\u0010]V`Æþ\u0087(\u0019)\u0010z¡]à\u0092}¼\u0093[ín)¯\u0013\u008d5H\u00888è&}»Cj6\u008bG?· 22 \u0019írÙ\u0001À%:\u0084\u001f6E·\u0007|Û\u0098Ð\u008b\u0092\u001aÇì¬^\u0097ê>äÍîzOÉñEÔV \\Q{íh\u008dï\u0003Ø=ãMî\u008cÃH\u0010x\u0005î\u0089È&FC\u0001\u0017\u000e\u008c\u009dP¥ß\u0010¥\u008aý©Ë8\u0085\u0003\u001dTÔÊMj_g\u0010¤ç\u000b\u0095\u0099&kÓ¶Mh|í\u0082kÈ ®%À\u0013¢½6ý\u0017 x\u0091u©®û¨ht\bT\u0088ø\u0098nYû<É¡ú?\u0010\u008e¿ì-è´ç×Ä©E\u0016\u008f\u0099\u00900(î>b\u0018ô²\u0000g¸\u0005N\u0015\u0014É\u001a\u0093Ï¯ùx\u0086\u00ad?B\u0080s¶à\u0098@ºÜk\nu¢´Ï8A \u009d\u0005\u0091À=\u001c\u0018Ú}ÍÐöt\u008eÝÍ3µ®ø\bú\u007f\u0019eË<eºX¶\u0013\u0010\u0099\u0019²¡ò»d\"víª%oÆ~\u0007\u0010¿\u0010¦×7°R&Æ\u0087À5ñ\u008eÅÓ\u0010}\u0013®\bsÀ6¨Ö\u0002\u0082§VéÇ³\u0010\u001f*\u0082\u008fAý\u00ad\u009ftE¼ß¹Ôà\u009c\u0010ý]\u0005ªì&õdÐJê3\u0005§Äæ <uìLÎ\u0091óS'@²Qì\u0084lq-¢\u001bì\u0092:\u001eÓ\u0015f\u0012¿ÍEë/\u0010ýÎ\u0003Bí\u0099\u0092¨§yIkKN\t9\u0010\u0015§\u0094;ÛÎx#%«èFço\u0083m(umú½\u001ca*Þ\u008aP¹\u0090Yb*\u0093éé/ ¢\u0098½(\u001e&¯_\u008eÑ´Ó\u0012Ð\u009e\u001eâ:\u0092ñ\u0010\u0012\u0019Ó\u0019\u0081\u008a$&ó¯¨zwÆ<i\u0010þ¾j«\u0001\u0013A\u0001\u000eº\u001c R\u001f\u001cö\u0010\"QÇXó\u009a1\f\u000bØFÌ\u001aõ\u000fI öÞ\u008a\u0090º®|¼ìÙEIï§\fÆ0OQñá×6×\u0088r¾>½Î®1\u0010\u0005ª\f%¢ð\u0097n;\u008båQr¦Ì\u0087\u0010N»ÇÇ&d@ë¾nÃ\u009d\tkk\u000b";
      int var19 = "Î>ÝØx<\u0010]V`Æþ\u0087(\u0019)\u0010z¡]à\u0092}¼\u0093[ín)¯\u0013\u008d5H\u00888è&}»Cj6\u008bG?· 22 \u0019írÙ\u0001À%:\u0084\u001f6E·\u0007|Û\u0098Ð\u008b\u0092\u001aÇì¬^\u0097ê>äÍîzOÉñEÔV \\Q{íh\u008dï\u0003Ø=ãMî\u008cÃH\u0010x\u0005î\u0089È&FC\u0001\u0017\u000e\u008c\u009dP¥ß\u0010¥\u008aý©Ë8\u0085\u0003\u001dTÔÊMj_g\u0010¤ç\u000b\u0095\u0099&kÓ¶Mh|í\u0082kÈ ®%À\u0013¢½6ý\u0017 x\u0091u©®û¨ht\bT\u0088ø\u0098nYû<É¡ú?\u0010\u008e¿ì-è´ç×Ä©E\u0016\u008f\u0099\u00900(î>b\u0018ô²\u0000g¸\u0005N\u0015\u0014É\u001a\u0093Ï¯ùx\u0086\u00ad?B\u0080s¶à\u0098@ºÜk\nu¢´Ï8A \u009d\u0005\u0091À=\u001c\u0018Ú}ÍÐöt\u008eÝÍ3µ®ø\bú\u007f\u0019eË<eºX¶\u0013\u0010\u0099\u0019²¡ò»d\"víª%oÆ~\u0007\u0010¿\u0010¦×7°R&Æ\u0087À5ñ\u008eÅÓ\u0010}\u0013®\bsÀ6¨Ö\u0002\u0082§VéÇ³\u0010\u001f*\u0082\u008fAý\u00ad\u009ftE¼ß¹Ôà\u009c\u0010ý]\u0005ªì&õdÐJê3\u0005§Äæ <uìLÎ\u0091óS'@²Qì\u0084lq-¢\u001bì\u0092:\u001eÓ\u0015f\u0012¿ÍEë/\u0010ýÎ\u0003Bí\u0099\u0092¨§yIkKN\t9\u0010\u0015§\u0094;ÛÎx#%«èFço\u0083m(umú½\u001ca*Þ\u008aP¹\u0090Yb*\u0093éé/ ¢\u0098½(\u001e&¯_\u008eÑ´Ó\u0012Ð\u009e\u001eâ:\u0092ñ\u0010\u0012\u0019Ó\u0019\u0081\u008a$&ó¯¨zwÆ<i\u0010þ¾j«\u0001\u0013A\u0001\u000eº\u001c R\u001f\u001cö\u0010\"QÇXó\u009a1\f\u000bØFÌ\u001aõ\u000fI öÞ\u008a\u0090º®|¼ìÙEIï§\fÆ0OQñá×6×\u0088r¾>½Î®1\u0010\u0005ª\f%¢ð\u0097n;\u008båQr¦Ì\u0087\u0010N»ÇÇ&d@ë¾nÃ\u009d\tkk\u000b"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = e(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     g = var20;
                     o = new String[27];
                     v = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\nù{\u008c«q\u000e*\u000f+OÁìG\u001c\u0082";
                     int var5 = "\nù{\u008c«q\u000e*\u000f+OÁìG\u001c\u0082".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     q = var6;
                     u = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "5t\u007fÛü¤m\u009afAúÛ\u008dµ\u0093Æv\u0099\u000e¬\u008e1®\u0088 êI\u0013\u0092ÇJ¥Em\u0007\u0016J}äÎ6\u009f\u009b\u0018½©\u0011ÒK¿[\u0086\u001d*#ú\u0014";
                  var19 = "5t\u007fÛü¤m\u009afAúÛ\u008dµ\u0093Æv\u0099\u000e¬\u008e1®\u0088 êI\u0013\u0092ÇJ¥Em\u0007\u0016J}äÎ6\u009f\u009b\u0018½©\u0011ÒK¿[\u0086\u001d*#ú\u0014"
                     .length();
                  var16 = 24;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 355;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E8093B", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E8093B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32084;
      if (u[var3] == null) {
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
         long var5 = q[var3];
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
         Object[] var9 = (Object[])v.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E8093B", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         u[var3] = var15;
      }

      return u[var3];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E8093B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (J[var4] != null) {
         return var4;
      } else {
         Object var5 = w[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 26;
               case 2 -> 47;
               case 3 -> 12;
               case 4 -> 62;
               case 5 -> 28;
               case 6 -> 30;
               case 7 -> 22;
               case 8 -> 36;
               case 9 -> 20;
               case 10 -> 44;
               case 11 -> 4;
               case 12 -> 3;
               case 13 -> 31;
               case 14 -> 56;
               case 15 -> 15;
               case 16 -> 7;
               case 17 -> 11;
               case 18 -> 57;
               case 19 -> 17;
               case 20 -> 24;
               case 21 -> 39;
               case 22 -> 45;
               case 23 -> 49;
               case 24 -> 2;
               case 25 -> 41;
               case 26 -> 8;
               case 27 -> 33;
               case 28 -> 46;
               case 29 -> 9;
               case 30 -> 27;
               case 31 -> 1;
               case 32 -> 23;
               case 33 -> 59;
               case 34 -> 63;
               case 35 -> 53;
               case 36 -> 34;
               case 37 -> 25;
               case 38 -> 10;
               case 39 -> 42;
               case 40 -> 40;
               case 41 -> 6;
               case 42 -> 35;
               case 43 -> 43;
               case 44 -> 13;
               case 45 -> 50;
               case 46 -> 38;
               case 47 -> 61;
               case 48 -> 55;
               case 49 -> 48;
               case 50 -> 51;
               case 51 -> 14;
               case 52 -> 21;
               case 53 -> 52;
               case 54 -> 18;
               case 55 -> 32;
               case 56 -> 37;
               case 57 -> 19;
               case 58 -> 16;
               case 59 -> 54;
               case 60 -> 29;
               case 61 -> 60;
               case 62 -> 5;
               default -> 0;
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

            J[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      w[0] = "\bt\u001ap\r\u0004\u0014n\u0018,\u0017\u0010\u0004mS=\u0010\u0003\u0002(\u000e;\u000b\u0005\u000eh\u001ap,\u0014\u0013r\u00140\u0018";
      w[1] = "[\u0005A\u0014e*P\nP[\u0004$[\u0001T\u0001";
      w[2] = "\u0001,\u001aE&y\u001d6\u0018\u0019<m\r5S\b8e\u000b0\tE=a\u001e2SǦ";
      w[3] = "~\u0001q\u0006\\2b\u001bsZF&r\u00188KA5t]eMZ3x\u001dq\u0006k)d\u001eEMZ3x\u001dq";
      w[4] = "Yx!f[@Yx6:WOC36$WZDBd}\u0007";
      w[5] = "\u001f!~=*)\u0003;|a0=\u001387p45\u0015=m=11\u0000?7Ԑ";
      w[6] = boolean.class;
      J[6] = "java/lang/Boolean";
      w[7] = "\r\u0017OZ\u007fL\u0011\rM\u0006eX\u0001\u000e\u0006\u0017aP\u0007\u000b\\ZdT\u0012\t\u0006ё";
      w[8] = "6g\u000fx\u0014~\u001f^\u0013b\u0016\"\u0005J\u0003a]3\u0002Y\u0005$\u00005\u0019_\td\u0014~>N\u0014~\u001a>\n\u0010";
      w[9] = "+z@G8j\u0002C\\]:6\u0018WL^q'\u001fDJ\u001b,!\u0004BF[8j#S[A6*\u0017\r";
      w[10] = void.class;
      J[10] = "java/lang/Void";
      w[11] = "#j&6\u0000Q?p$j\u001aE/so{\u001dV)62}\u0006P%v&60K#t$y\u001cw)l5q\u001cC";
      w[12] = "f0~9gwz*|e}cj)7tykl,m9tr`ljrav`,~9Vme-kDpv}+wp";
      w[13] = "|B6W#W`X4\u000b9Cp[\u007f\u001a=Kv^%W8Oc\\\u007f\u000b4LwU#Wհ";
      w[14] = "B,rCM>I#c\f0&Z$jE";
      w[15] = "3\u0003(\u0002zi-\u000b2M2i7\u0001*\n;rw 1\f8y8\f\r\u0016$l5\u000b;\u0011";
      w[16] = "\u001c\f]\u0003{6\u0000\u0016__a\"\u0010\u0015\u0014Nf1\u0016P\\Hh7\u0006\f_\u0003@\u0005\u0016\u001fNX{&0\u0011TK`$\u0006\f[Oe&";
      w[17] = "KGvU(%b~jO*yxjzLah\u007fy|\t<nd\u007fpI(%CnmS&ew0";
      w[18] = "6\tI!O\u0013*\u0013K}U\u0007:\u0010\u0000lQ\u000f<\u0015Z!\\\u00160UHj\\\u0012,\tK!U\u0013=UfzY#5\u001eCjS\u0012";
      w[19] = "MH\u0014{r%FG\u00054\u001e&HE\u0007{2";
      w[20] = "\u0012\u0002\u001dF3g\u000e\u0018\u001f\u001a)s\u001e\u001bT\u000b-{\u0018\u001e\u000eF b\u0014^\u001c\r f\b\u0002\u001fF)g\u0019^2\u001d%W\u0011\u0015\u0017\r/fY#\u0014\t1B\u0012\u0019\u0014\u001c";
      w[21] = "\u0015p\u0007 \u0010\u0003\tj\u0005|\n\u0017\u0019iNm\u000e\u001f\u001fl\u0014 \u0003\u0006\u0013,\u0006k\u0003\u0002\u000fp\u0005 \u0001\u0019\u0017o\u0001`\u0006X\u001bp\u0007 2\u001a\u001b{\u0005|0\u0013\u001cg\u0012k\f\u0015\u001f";
      w[22] = ")B|H8t5X~\u0014\"`%[5\u0005&h#^oH+q/\u001eI\u00139i#BS\u0007)j\u0007`R";
      w[23] = "d\"\u000bb\u0014\u000ex8\t>\u000e\u001ah;B/\n\u0012n>\u0018b\u0007\u000bb~\u001f5\u0015\u000fn=B\u0005.\u000eo\u001d\r\"\u0007\u001cn\"";
      w[24] = "6=rR@U(5h\u001d=T.5jT$O52aA";
      w[25] = "\u0011`5L[\u0006'E5LLZ+J/\u0007LD+_(v\u001d\u001d|\u001d`";
      w[26] = "\u0010;\raDQ\f!\u000f=^E\u001c\"D,ZM\u001a'\u001eaWT\u0016g\u001f;_H\fg)'WP*=\u0003#E";
      w[27] = "PA\b\u0005<z[N\u0019JQ~[R-\u0001cc_N\u001d\u0001";
      w[28] = "u\u0017M\u001f\bEu\u0017ZC\u0004Jo\\Z]\u0004_h-\u000b\u0004S\u001d";
      w[29] = ";\u0011V|yJ%\u0019L3\u0016M#\u0011YQ>L%";
      w[30] = "Xbz|\u0016.Xbm \u001a!B)m>\u001a4EX;`Nw";
      w[31] = "\tz1\u0005s9\u0015`3Yi-\u0005cxHm%\u0003f\"\u0005`<\u000f&0N`8\u0013z3\u0005i9\u0002&\u0005Cn>\u0012D?Xu\u0004\u0013l\u0013Gd!\u0003f\"";
      w[32] = "\u000f:l]\u000fO\u0000#n\u0012e^\u00062w]M}\n)w]U";
      w[33] = int.class;
      J[33] = "java/lang/Integer";
      w[34] = "O!\u00130\t#O!\u0004l\u0005,Uj\u0004r\u00059R\u001bU+\\y";
      w[35] = "~\\FBt\u0013\u000b|MMe\\jrFFa\u0006\u001e";
      w[36] = "5\u001e+JN0@> E_\u007f!0+N[%U";
      w[37] = "l\\_AExpF]\u001d_l`E\u0016\f[df@LAV}j\u0000M\u001b^ap\u0000W\r]h`ZKAsdnKV\u001c^bm";
      w[38] = "\u0002 \u001cOk{\u0002 \u000b\u0013gt\u0018k\u000b\rga\u001f\u001a[P6";
      w[39] = "C2\u0015E\u000e*C2\u0002\u0019\u0002%Yy\u0002\u0007\u00020^\bPYZt";
      w[40] = double.class;
      J[40] = "java/lang/Double";
      w[41] = "\u007f\nv\u000f]3\n*}\u0000L|k$v\u000bH&\u001f";
      w[42] = "\u001eqiIo\t\u0002kk\u0015u\u001d\u0012h \u0004q\u0015\u0014mzI|\f\u0018-I\u000br\u001e\u0010o}";
      w[43] = "d\u0005Im\rdkGR!}mk\u0010(e@4d\u0011M?C?=|\u00143\u0017e}\u0006B`Gy\u0007";
      w[44] = "e,s\u0010\u0012Gjw3z\u001a\u001ab\u0013\u007f\u0010(\u001br4c\u001c\u001c\r\u000e\"rF\u001d\u000612e\u0019\u0018v1pd\u0000\n\bg,hEs";
      w[45] = "\u0016RR|n\u0002\u000ePFw\fW\u0018\\Wp`eO\u001f\t&72\u001cJEhrVEXP'\fQ\u0007E\\u<I\u0005QW\u0017";
      w[46] = "p\u001c\u0016\u0005Y:eP\u0019\n\"hsQ)\u0014NBwK\u0000\u0006O}\u001eB\u0007\u000f\u001dfz\u001c\u0003YR\u0007";
      w[47] = "\u000bm\u00167+6\u0004gC5E(\u0003DV$$2\u000b\u001fC47+\u001a{\u001a&\"dd";
      w[48] = "{,[\u0003O\u0016tw\u001biAJl\u0016C\rSJ\u0010q\u0017YMJu+\u0014R\u0014'";
      w[49] = "(\u0003\n\u001eAjvSMI,\u007fu\u0014~\u0015Tdq!S\u0015K{u\u00047MCny\u0012M\u001b\u0010>eh\u0007\u001a\u0011ku\u0006YJV<\u0018";
      w[50] = "\t\u007fe\u0014U7\b=x\u00196\r*BL7a\u001d _@$\u007f\u001a*]^5q\u00035@O3p\u001amd3\u0014Y+\rwf\u0013\r";
      w[51] = "p?k5\n`%c>9tǢAjk%\u000bp%3y0D\u000e(is(\njq{fgt";
      w[52] = "E}U\u001d\u007fdOzS\u0012\u0019X3[&,P_3OoMg9\u0015e\bG`?\u001a";
      w[53] = "\u0003I\u000eAJ\u0016_T\u0001\u0013%Ҵ:\u0007\u000e\u0015J\u0016TY^R\u001d";
      w[54] = "iq0\u001d,\u001d5l?OCҢPj\"\u0015>\u001e!c0\t2";
      w[55] = "=\bml\u007f.cX*;\u0012/`\u001f\u000ejv=`9\u001fI\u0012&3\u0005k2j=s_6\u0003";
      w[56] = "v L:9Ch4\u0005xI\u0017}-\u0019g \u001bD#\u0019w$}&%\u0017k3\u0007pvGwI";
      w[57] = "9C\u0015844e^\u001aj[6mA56>!g[\u00137'\"\u0000]\u001b<;$9S\u0002!+Y";
      w[58] = "nT\u001c[ova\u000f\\1ǪG9_\u0007Pt=o\fWL\u000ex=V\u0017Hp.aZR1";
      w[59] = "\u0016MURrNM\u0019QU\u0010\t\u0011\u0013^Ll\u001e\u0006'RKl\u0012\u001a\u0013D7z\u0003@\u0012O\bj\u0014\u001f\u0017?\b(\u0015\u0006\u0005A^t\u0019C|";
      w[60] = "n\u000fs\t\u0004>w\fa\u0011:$s\u001ap\u000bt8u\u0005x\u000fF>i\u000f\u0011\u001aP-p\u001euCB8?`x\u0019H q\u0004!\u000b]o\u000f";
      w[61] = "GxPu_QH#\u0010\u001fԿ`\u0010sK~D\u001aF \u001bb>";
      w[62] = "%P\u0019_Mp\"CK@'s2ND_KAe\t\u001f\u0001\u0018\u0016%K\u001c\tWp/J@['";
      w[63] = "\u0011q+sF)Ml$!)Ҋ(?yyM/\u0018u8}\u0016";
      w[64] = "\nqE\u0013('VlJAGƸ35C\u0011-0\u000bo\u0015\u00165";
      w[65] = "f-Nd20x9\u0007&Bpc#\u00029\u0005`\n{\u0010>#tp-Cn?\u000ef-Nd20x9\u0007&B";
      w[66] = "PBV!x?ZEP.\u001e5\u0012A\u0005.eXR\u0001\\)s=\b\u0002Wp\u001ed\u0004V\r0d2W\u0006\u0011J";
      w[67] = "yOzZ\"Yl\u001f-\u001aZzSrKl\u001fgPcYwZ]uCfS3H%\u0014&";
      w[68] = "'5\u0001\f*q?7\u0015\u0007H$);\u0004\u0000$\u0016}\u007fTZrA'}\u000e\b%!4(\t\\H\"6\"\u000f\u0005x:46\u0004g";
      w[69] = "<8\u0010d\u001cr6?\u0016kzr}*Ki\u0013q\u0007 \u0014iA$\u007f;T3\u001c\u0015";
      w[70] = "\u0004<E\n~\t].PE\u0000\u0003\n,R\u001c|m\u0004<E\n~\t].PE\u0000\u0016\u000b;P\u0012i\u000f\u0007i[ui\u0007\u001f)I\u00110\u0015\nf7";
      w[71] = "Y\\\u0000qb\u007f\u0007\u0004\u001d\u007f\u001e}_\f\bpI)\u0002ZR$\u001et\u0003\r\u0001`r*[\u0010\u000f";
      w[72] = "\u0012V&]@U\u0015EtB*V\u0005H{]FdR\u000f \u0000\u00133\u0012M#\u000bZU\u0018L\u007fY*";
      w[73] = "\u0004Y\u0004\u0007\u0002A\u0017\f\u0003SoN\n\u001f5\u0014\u0015@\u0001\fn\u0001\u0005S\u0018\u001d\nX\u0017FWc";
      w[74] = "\\\u001a2e:)U\b.iT6^\u00196q(XC\u001ak)$>I\u001b7{T1S\u0011,f0hA\u0004c\u0018";
      w[75] = "Y5:\u0000WiL6j]&lZ\u0004<\f&1N#;\u001a\\g\u001ds'`";
      w[76] = "\u0010S-]RmBE&\bc˒-Pg\u0004\r \u0012@p[\bP";
      w[77] = "\"\f\u0013t2\u0011*\u0014\rt\u0002_O\u0003\u001a9}\r+Z\b,2s&\u0000\u00024|\u0017\u007f\u0012\u0017{\u0002";
      w[78] = "93S\u0017z\u0004e.\\E\u0015Ȏ\u0000}\u0001\u001dq\u000207@\u0019*";
      w[79] = "\ne\u00121\u001b\u001dT5Ufv\bWrq?\r\u0012PoK?\n\u0002:gTc\n\u0011\u00064\u0014a\u0012s\ne\u00121\u001b\u001dT5Ufv";
      w[80] = "n\u000f?n\u0007U2\u00120<hѿWAmd\fSg\u000b,`W";
      w[81] = "S \u0016>{=K\"\u00025\u0019h].\u00132uZ\nmMd'\rWo\u001f8ea\t7\u00026\u0019nB7\u00187)v@#\u0013U";
      w[82] = "\u0015^tem\u001a\u001a\u001co)\u001d\u0006\u0011no.t\u000bv\\s9z\u001d\u001fE\u007fkqz\rAx3z\u0013\u0014M*8\u001d";
      w[83] = "\u0002_o\u0011uy\u0011\nhE\u0018|\f\u0019e\u0019tN]^9A \u0019\b\u000fw\u0001f}Q\u001dbN\u0018z\u0013\u0000n\u001c(b\u0011\u0014e~";
      w[84] = "=A\u001amE{w\u0000\u001e6.0`\u0004'hU*g\u0019\u001dhR:\r\u0011\u00024R)1BB6JK=A\u001amE{w\u0000\u001e6.";
      w[85] = "*=\n.J\u0011?>Zs;\u0014)\u0006\u0014#A\n5;\u000e\";I=+\u000b4A\u001fn{\u0017N";
      w[86] = "I\u0018n+n\u0010\u0015\u0005ay\u0001ĕpV<!e\u0016@\u001c}%>";
      w[87] = "\bv0<MNVrfs,K\u001cD6nIG,\u007f2dVq\u0016~=n@*[w<bVP\r$l~,";
      w[88] = "E\t\n\u001a.\bC\u001e\u000e_^\u0010Q\t\u0003\u00052\"\u0005H]Z^\u000f^H\u0004\b8\bM\u001a\u001bb";
      w[89] = "i0\u0019\u0000 L5-\u0016ROǝPw\f\u0002&N=+\u0011\rt";
      w[90] = "?V+h\u001b\u0002cK$:tǌ\u0006M9`\t\u0001wD+|\u0005";
      w[91] = "4y\r7Ewhd\u0002e*Ʈ\rb\u001f?Wt|k\r#[";
      w[92] = "1\u001c\u000fkqNoD\u0012e\rG;]\u0003aaum\u001fZ=<\"0\u001f\u0005=<Z+__`\rEkM\u000eza\u001b3P\u0000\u0006";
      w[93] = "\r\f\u0007XlL\u0018\u000fW\u0005\u001dG\u0018\f#_tD\u0018\u001cg@aH\u0015\u0001\u0003Ub\u0018Hp";
      w[94] = "qe%\u000fo\u000bb=wX\u0004\bwx\u0012\u000ek\u001c~i\"i8\u001cpe4\u0013nO yNV<\u0015`}0\u0000`\u0019%\u0004";
      w[95] = "|k\u0000\u0007S\u000e v\u000fU<բE%R\rX\buo\u0013\t\u0003";
      w[96] = "#^DcE\u001c\u007fCK1*\u0018\u001a\u001b\u001el\u001aHfOR0\u0017q!\u0011I:\u0013\ru]\u00157*";
      w[97] = "{JZ $3h\u0012\bwO0}W}+4 jJI:.,v+X,=4nO\u0001>({\u0010\u0014\t 52nBU,pK";
      w[98] = "ai~t_`tj.).ebSshNic\u0015\"{Decot(\u0014y\u0019";
      w[99] = "<\u001enB\u0003\u0014;\r<]i\u0017+\u00003B\u0005%|Gh\u001cYr<\u0005k\u0014\u0019\u00146\u00047Fi";
      w[100] = "8\u0012**|K2\u0015,%\u001akM\"\u0010zd\u0016h\nwpc\u0010g";
      w[101] = "0\u0003:E-/u\nyB\u0013.'e=Zz3<\u0018;M~v";
      w[102] = ";\n|NJ`(R.\u0019!c=\u0017LNH`\b\fvN]\u0018=\nzYYq(Z-\u0019!'h\rmQ_q4\u0001((";
      w[103] = "P\u0015xkB'_\u001f-i,,S\u000bD`\u0010*\u000e\n5\u007fV;Cg+p\u0010,Q\u0005$zE.?";
      w[104] = "\u001fqO\u0010\u0017w\f$HDzr\u00117E\u0018\u0016@@p\u0019@A\u0017\u001f9@\u0014\u0018'\u0007;T\u001fz";
      w[105] = "6SQ0<\u0002jN^bSɗ\u000fHC8.\u0001~AQ$\"";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(J[var4]);
            w[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = J[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               w[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     w[var4] = var13;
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
               var12 = T(116336839584206L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = J[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               w[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(116336839584206L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     w[var4] = var19;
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
               var23 = T(116336839584206L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 'v' && var8 != 162 && var8 != 197) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 240) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite q(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E8093B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
