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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_5F6448 extends ToggleableModule {
   private final Timer ȫ;
   private class_2338 Į;
   private final NumberSetting<Integer> Å;
   private final NumberSetting<Integer> ϼ;
   private final BooleanSetting Ծ;
   private final NumberSetting<Float> Η;
   private List<class_2338> ϑ;
   private final BooleanSetting բ;
   private final NumberSetting<Integer> Ҩ;
   private final BooleanSetting ӝ;
   private final NumberSetting<Integer> ȴ;
   private EnumSetting<Enum_202A75> c;
   private class_2338 ʭ;
   private final BooleanSetting À;
   private final Timer ĸ;
   private class_2338 Α;
   private static final long a = C_D10D50.a(6064543074863191502L, 7030458023520789990L, MethodHandles.lookup().lookupClass()).a(219777593047640L);
   private static final String[] b;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[192];
   private static final String[] l = new String[192];

   private List<class_2338> Х() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 003: ldc2_w 84301548272074
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: new java/util/ArrayList
      // 00e: dup
      // 00f: invokespecial java/util/ArrayList.<init> ()V
      // 012: astore 12
      // 014: sipush 23843
      // 017: ldc2_w 6533988897963966908
      // 01a: lload 1
      // 01b: lxor
      // 01c: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: bipush 1
      // 022: dup
      // 023: pop2
      // 024: aload 4
      // 026: ldc2_w -9069802864764847788
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: getfield org/rusherhack/client/impl/Module_5F6448.Å Lorg/rusherhack/core/setting/NumberSetting;
      // 02f: ldc2_w -9074320353283548400
      // 032: lload 1
      // 033: pop2
      // 034: pop2
      // 035: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 038: checkcast java/lang/Integer
      // 03b: ldc2_w -9071519112430939482
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual java/lang/Integer.intValue ()I
      // 044: idiv
      // 045: istore 5
      // 047: ldc2_w -9070824304757502562
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 050: ldc2_w -9071719244618530809
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 059: ldc2_w -9070370047144719676
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 062: iload 5
      // 064: i2f
      // 065: fdiv
      // 066: ldc2_w -9066195160095056402
      // 069: lload 1
      // 06a: pop2
      // 06b: pop2
      // 06c: invokestatic java/lang/Math.round (F)I
      // 06f: iload 5
      // 071: imul
      // 072: i2f
      // 073: fstore 5
      // 075: ldc2_w -9065887793362166785
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 07e: ldc2_w -9070824304757502562
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 087: ldc2_w -9071719244618530809
      // 08a: lload 1
      // 08b: pop2
      // 08c: pop2
      // 08d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 090: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 093: fconst_0
      // 094: fload 5
      // 096: ldc2_w -9071356526775767920
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.invokeCalculateViewVector (FF)Lnet/minecraft/class_243; 3
      // 0a1: aload 4
      // 0a3: ldc2_w -9066368030463992139
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getfield org/rusherhack/client/impl/Module_5F6448.Η Lorg/rusherhack/core/setting/NumberSetting;
      // 0ac: ldc2_w -9074320353283548400
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b5: checkcast java/lang/Float
      // 0b8: ldc2_w -9071843645472074211
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual java/lang/Float.floatValue ()F
      // 0c1: f2d
      // 0c2: ldc2_w -9073541861103739937
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 0cb: astore 13
      // 0cd: aload 4
      // 0cf: ldc2_w -9067013365933722762
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield org/rusherhack/client/impl/Module_5F6448.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 0d8: ldc2_w -9074320353283548400
      // 0db: lload 1
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e1: checkcast java/lang/Integer
      // 0e4: ldc2_w -9071519112430939482
      // 0e7: lload 1
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual java/lang/Integer.intValue ()I
      // 0ed: ldc2_w -9070739826340579589
      // 0f0: lload 1
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokestatic org/rusherhack/client/impl/Module_5F6448.ȗ (I)[I
      // 0f6: astore 7
      // 0f8: astore 3
      // 0f9: ldc2_w -9070824304757502562
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 102: ldc2_w -9071719244618530809
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 10b: ldc2_w -9074505546254676283
      // 10e: lload 1
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 114: astore 8
      // 116: ldc2_w -9070824304757502562
      // 119: lload 1
      // 11a: pop2
      // 11b: pop2
      // 11c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11f: ldc2_w -9071719244618530809
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 128: ldc2_w -9070561139640202117
      // 12b: lload 1
      // 12c: pop2
      // 12d: pop2
      // 12e: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 131: ldc2_w -9070824304757502562
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13a: ldc2_w -9071719244618530809
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 143: ldc2_w -9070561139640202117
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 14c: ldc2_w -9072744988081146125
      // 14f: lload 1
      // 150: pop2
      // 151: pop2
      // 152: invokestatic java/lang/Math.floor (D)D
      // 155: dsub
      // 156: ldc2_w -9071788621850624233
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: invokestatic java/lang/Math.abs (D)D
      // 15f: ldc2_w 0.2
      // 162: dcmpl
      // 163: aload 3
      // 164: ifnull 191
      // 167: ifle 187
      // 16a: goto 17a
      // 16d: ldc2_w -9066497292993848764
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: aload 8
      // 17c: ldc2_w -9067230543623638314
      // 17f: lload 1
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 185: astore 8
      // 187: aload 7
      // 189: bipush 5
      // 18a: bipush 3
      // 18b: ishr
      // 18c: bipush 1
      // 18d: dup
      // 18e: pop2
      // 18f: iaload
      // 190: ineg
      // 191: dup
      // 192: istore 9
      // 194: aload 7
      // 196: bipush 3
      // 197: bipush 5
      // 198: iand
      // 199: dup
      // 19a: dup
      // 19b: pop2
      // 19c: iaload
      // 19d: if_icmpgt 430
      // 1a0: bipush 3
      // 1a1: bipush 3
      // 1a2: ixor
      // 1a3: bipush 1
      // 1a4: dup
      // 1a5: pop2
      // 1a6: dup
      // 1a7: istore 10
      // 1a9: aload 4
      // 1ab: ldc2_w -9070164424387733607
      // 1ae: lload 1
      // 1af: pop2
      // 1b0: pop2
      // 1b1: getfield org/rusherhack/client/impl/Module_5F6448.ȴ Lorg/rusherhack/core/setting/NumberSetting;
      // 1b4: ldc2_w -9074320353283548400
      // 1b7: lload 1
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1bd: checkcast java/lang/Integer
      // 1c0: ldc2_w -9071519112430939482
      // 1c3: lload 1
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: invokevirtual java/lang/Integer.intValue ()I
      // 1c9: if_icmpge 428
      // 1cc: aload 7
      // 1ce: bipush 5
      // 1cf: bipush 3
      // 1d0: ishr
      // 1d1: bipush 1
      // 1d2: dup
      // 1d3: pop2
      // 1d4: iaload
      // 1d5: ineg
      // 1d6: dup
      // 1d7: aload 3
      // 1d8: ifnull 19d
      // 1db: goto 1eb
      // 1de: ldc2_w -9066497292993848764
      // 1e1: lload 1
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: istore 11
      // 1ed: aload 7
      // 1ef: bipush 5
      // 1f0: bipush 2
      // 1f1: ishr
      // 1f2: dup
      // 1f3: dup
      // 1f4: pop2
      // 1f5: iaload
      // 1f6: if_icmpgt 420
      // 1f9: aload 3
      // 1fa: ifnull 423
      // 1fd: goto 20d
      // 200: ldc2_w -9066497292993848764
      // 203: lload 1
      // 204: pop2
      // 205: pop2
      // 206: checkcast net/minecraft/class_151
      // 209: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20c: athrow
      // 20d: fconst_1
      // 20e: dup
      // 20f: fstore 0
      // 210: aload 4
      // 212: ldc2_w -9066368030463992139
      // 215: lload 1
      // 216: pop2
      // 217: pop2
      // 218: getfield org/rusherhack/client/impl/Module_5F6448.Η Lorg/rusherhack/core/setting/NumberSetting;
      // 21b: ldc2_w -9074320353283548400
      // 21e: lload 1
      // 21f: pop2
      // 220: pop2
      // 221: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 224: checkcast java/lang/Float
      // 227: ldc2_w -9071843645472074211
      // 22a: lload 1
      // 22b: pop2
      // 22c: pop2
      // 22d: invokevirtual java/lang/Float.floatValue ()F
      // 230: fcmpg
      // 231: ifgt 2df
      // 234: fload 5
      // 236: fload 0
      // 237: ldc2_w -9068252243125084108
      // 23a: lload 1
      // 23b: pop2
      // 23c: pop2
      // 23d: invokestatic org/rusherhack/client/C_B160FD.Ƀ (FF)Lnet/minecraft/class_243;
      // 240: astore 6
      // 242: aload 8
      // 244: aload 6
      // 246: ldc2_w -9072620228484159528
      // 249: lload 1
      // 24a: pop2
      // 24b: pop2
      // 24c: getfield net/minecraft/class_243.field_1352 D
      // 24f: d2i
      // 250: iload 9
      // 252: iadd
      // 253: aload 6
      // 255: ldc2_w -9069832508479457588
      // 258: lload 1
      // 259: pop2
      // 25a: pop2
      // 25b: getfield net/minecraft/class_243.field_1351 D
      // 25e: d2i
      // 25f: iload 10
      // 261: iadd
      // 262: aload 6
      // 264: ldc2_w -9067932659990294566
      // 267: lload 1
      // 268: pop2
      // 269: pop2
      // 26a: getfield net/minecraft/class_243.field_1350 D
      // 26d: d2i
      // 26e: iload 11
      // 270: iadd
      // 271: ldc2_w -9066301346866091441
      // 274: lload 1
      // 275: pop2
      // 276: pop2
      // 277: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 27a: astore 14
      // 27c: aload 4
      // 27e: aload 14
      // 280: ldc2_w -9066042853750236878
      // 283: lload 1
      // 284: pop2
      // 285: pop2
      // 286: checkcast net/minecraft/class_2338
      // 289: invokevirtual org/rusherhack/client/impl/Module_5F6448.ɥ (Lnet/minecraft/class_2338;)Z
      // 28c: aload 3
      // 28d: ifnull 2ff
      // 290: aload 3
      // 291: ifnull 2d6
      // 294: goto 2a4
      // 297: ldc2_w -9066497292993848764
      // 29a: lload 1
      // 29b: pop2
      // 29c: pop2
      // 29d: checkcast net/minecraft/class_151
      // 2a0: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a3: athrow
      // 2a4: ifeq 2d7
      // 2a7: goto 2b7
      // 2aa: ldc2_w -9066497292993848764
      // 2ad: lload 1
      // 2ae: pop2
      // 2af: pop2
      // 2b0: checkcast net/minecraft/class_151
      // 2b3: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b6: athrow
      // 2b7: aload 12
      // 2b9: aload 14
      // 2bb: ldc2_w -9066604247742081836
      // 2be: lload 1
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2c6: goto 2d6
      // 2c9: ldc2_w -9066497292993848764
      // 2cc: lload 1
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: checkcast net/minecraft/class_151
      // 2d2: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d5: athrow
      // 2d6: pop
      // 2d7: fload 0
      // 2d8: fconst_1
      // 2d9: fadd
      // 2da: dup
      // 2db: fstore 0
      // 2dc: goto 210
      // 2df: aload 4
      // 2e1: ldc2_w -9069802864764847788
      // 2e4: lload 1
      // 2e5: pop2
      // 2e6: pop2
      // 2e7: getfield org/rusherhack/client/impl/Module_5F6448.Å Lorg/rusherhack/core/setting/NumberSetting;
      // 2ea: ldc2_w -9074320353283548400
      // 2ed: lload 1
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f3: checkcast java/lang/Integer
      // 2f6: ldc2_w -9071519112430939482
      // 2f9: lload 1
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: invokevirtual java/lang/Integer.intValue ()I
      // 2ff: aload 3
      // 300: ifnull 41d
      // 303: bipush 4
      // 304: bipush 1
      // 305: dup
      // 306: pop2
      // 307: if_icmple 418
      // 30a: goto 31a
      // 30d: ldc2_w -9066497292993848764
      // 310: lload 1
      // 311: pop2
      // 312: pop2
      // 313: checkcast net/minecraft/class_151
      // 316: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 319: athrow
      // 31a: ldc2_w -9070824304757502562
      // 31d: lload 1
      // 31e: pop2
      // 31f: pop2
      // 320: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 323: ldc2_w -9071719244618530809
      // 326: lload 1
      // 327: pop2
      // 328: pop2
      // 329: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 32c: ldc2_w -9072668486823279726
      // 32f: lload 1
      // 330: pop2
      // 331: pop2
      // 332: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 335: iload 9
      // 337: i2d
      // 338: iload 10
      // 33a: i2d
      // 33b: iload 11
      // 33d: i2d
      // 33e: ldc2_w -9070187201753249830
      // 341: lload 1
      // 342: pop2
      // 343: pop2
      // 344: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 347: dup
      // 348: astore 0
      // 349: aload 13
      // 34b: ldc2_w -9073183323730330956
      // 34e: lload 1
      // 34f: pop2
      // 350: pop2
      // 351: checkcast net/minecraft/class_243
      // 354: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 357: astore 6
      // 359: aload 3
      // 35a: ifnull 41b
      // 35d: new net/minecraft/class_3959
      // 360: dup
      // 361: aload 0
      // 362: aload 6
      // 364: ldc2_w -9070653184386906415
      // 367: lload 1
      // 368: pop2
      // 369: pop2
      // 36a: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 36d: ldc2_w -9068650782452162495
      // 370: lload 1
      // 371: pop2
      // 372: pop2
      // 373: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 376: ldc2_w -9070824304757502562
      // 379: lload 1
      // 37a: pop2
      // 37b: pop2
      // 37c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 37f: ldc2_w -9071719244618530809
      // 382: lload 1
      // 383: pop2
      // 384: pop2
      // 385: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 388: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 38b: dup
      // 38c: astore 14
      // 38e: ldc2_w -9068968579386203248
      // 391: lload 1
      // 392: pop2
      // 393: pop2
      // 394: checkcast net/minecraft/class_3959
      // 397: invokestatic org/rusherhack/client/C_A5B9D1.ζ (Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;
      // 39a: dup
      // 39b: astore 0
      // 39c: ldc2_w -9069181697588282652
      // 39f: lload 1
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 3a5: ldc2_w -9073566120515073887
      // 3a8: lload 1
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 3ae: if_acmpne 418
      // 3b1: aload 4
      // 3b3: aload 0
      // 3b4: ldc2_w -9071118837387334601
      // 3b7: lload 1
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 3bd: ldc2_w -9066042853750236878
      // 3c0: lload 1
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: checkcast net/minecraft/class_2338
      // 3c6: invokevirtual org/rusherhack/client/impl/Module_5F6448.ɥ (Lnet/minecraft/class_2338;)Z
      // 3c9: aload 3
      // 3ca: ifnull 41d
      // 3cd: goto 3dd
      // 3d0: ldc2_w -9066497292993848764
      // 3d3: lload 1
      // 3d4: pop2
      // 3d5: pop2
      // 3d6: checkcast net/minecraft/class_151
      // 3d9: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3dc: athrow
      // 3dd: ifeq 418
      // 3e0: goto 3f0
      // 3e3: ldc2_w -9066497292993848764
      // 3e6: lload 1
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: checkcast net/minecraft/class_151
      // 3ec: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ef: athrow
      // 3f0: aload 12
      // 3f2: aload 0
      // 3f3: ldc2_w -9071118837387334601
      // 3f6: lload 1
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 3fc: ldc2_w -9066604247742081836
      // 3ff: lload 1
      // 400: pop2
      // 401: pop2
      // 402: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 407: pop
      // 408: goto 418
      // 40b: ldc2_w -9066497292993848764
      // 40e: lload 1
      // 40f: pop2
      // 410: pop2
      // 411: checkcast net/minecraft/class_151
      // 414: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 417: athrow
      // 418: iinc 11 1
      // 41b: iload 11
      // 41d: goto 1ed
      // 420: iinc 10 1
      // 423: iload 10
      // 425: goto 1a9
      // 428: iinc 9 1
      // 42b: iload 9
      // 42d: goto 194
      // 430: aload 12
      // 432: ldc2_w -9073424623644174098
      // 435: lload 1
      // 436: pop2
      // 437: pop2
      // 438: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 43d: ldc2_w -9072975528322822027
      // 440: lload 1
      // 441: pop2
      // 442: pop2
      // 443: invokeinterface java/util/stream/Stream.distinct ()Ljava/util/stream/Stream; 1
      // 448: ldc2_w -9069750320930408519
      // 44b: lload 1
      // 44c: pop2
      // 44d: pop2
      // 44e: invokestatic java/util/stream/Collectors.toList ()Ljava/util/stream/Collector;
      // 451: ldc2_w -9066781453503958431
      // 454: lload 1
      // 455: pop2
      // 456: pop2
      // 457: checkcast java/util/stream/Collector
      // 45a: invokeinterface java/util/stream/Stream.collect (Ljava/util/stream/Collector;)Ljava/lang/Object; 2
      // 45f: checkcast java/util/List
      // 462: areturn
   }

   private boolean ɥ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 003: ldc2_w 113464002192919
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7065491888588717022
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -7079413694912916925
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -7076300267705194265
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 028: aload 1
      // 029: ldc2_w -7064868237719747975
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: checkcast net/minecraft/class_2338
      // 032: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 035: dup
      // 036: astore 0
      // 037: dup
      // 038: ldc2_w -7064159568751935300
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 041: astore 6
      // 043: ldc2_w -7065990126862823213
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual net/minecraft/class_4970$class_4971.method_26215 ()Z
      // 04c: aload 4
      // 04e: ifnull 0f9
      // 051: ifne 0e5
      // 054: goto 064
      // 057: ldc2_w -7066008016166681191
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: aload 6
      // 066: instanceof net/minecraft/class_2404
      // 069: aload 4
      // 06b: ifnull 0f9
      // 06e: goto 07e
      // 071: ldc2_w -7066008016166681191
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: ifne 0e5
      // 081: goto 091
      // 084: ldc2_w -7066008016166681191
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_151
      // 08d: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 090: athrow
      // 091: aload 0
      // 092: ldc2_w -7079413694912916925
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09b: ldc2_w -7076300267705194265
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0a4: aload 1
      // 0a5: ldc2_w -7075165653473339318
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast net/minecraft/class_2338
      // 0ae: checkcast net/minecraft/class_1922
      // 0b1: invokevirtual net/minecraft/class_4970$class_4971.method_26218 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 0b4: ldc2_w -7063598290800980229
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 0bd: aload 4
      // 0bf: ifnull 121
      // 0c2: goto 0d2
      // 0c5: ldc2_w -7066008016166681191
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: ifeq 0fa
      // 0d5: goto 0e5
      // 0d8: ldc2_w -7066008016166681191
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: bipush 0
      // 0e6: bipush 1
      // 0e7: dup
      // 0e8: pop2
      // 0e9: goto 0f9
      // 0ec: ldc2_w -7066008016166681191
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast net/minecraft/class_151
      // 0f5: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f8: athrow
      // 0f9: ireturn
      // 0fa: aload 0
      // 0fb: ldc2_w -7079413694912916925
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 104: ldc2_w -7076300267705194265
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 10d: aload 1
      // 10e: ldc2_w -7063854228855396024
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_2338
      // 117: checkcast net/minecraft/class_1922
      // 11a: invokevirtual net/minecraft/class_4970$class_4971.method_26214 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)F
      // 11d: ldc_w -1.0
      // 120: fcmpl
      // 121: aload 4
      // 123: ifnull 151
      // 126: ifle 14d
      // 129: goto 139
      // 12c: ldc2_w -7066008016166681191
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: bipush 5
      // 13a: bipush 2
      // 13b: ishr
      // 13c: dup
      // 13d: dup
      // 13e: pop2
      // 13f: ireturn
      // 140: ldc2_w -7066008016166681191
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: bipush 0
      // 14e: bipush 1
      // 14f: dup
      // 150: pop2
      // 151: ireturn
   }

   public static int[] ȗ(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 03: ldc2_w 91418098940525
      // 06: lxor
      // 07: lstore 1
      // 08: iload 0
      // 09: istore 4
      // 0b: ldc2_w 110444408962259032
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 14: iload 4
      // 16: bipush 2
      // 17: bipush 1
      // 18: dup
      // 19: pop2
      // 1a: idiv
      // 1b: istore 0
      // 1c: astore 3
      // 1d: iload 4
      // 1f: bipush 2
      // 20: bipush 1
      // 21: dup
      // 22: pop2
      // 23: irem
      // 24: aload 3
      // 25: ifnull 52
      // 28: ifne 51
      // 2b: goto 3b
      // 2e: ldc2_w 110983812544535011
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: bipush 3
      // 3c: bipush 5
      // 3d: iand
      // 3e: dup
      // 3f: dup
      // 40: pop2
      // 41: goto 55
      // 44: ldc2_w 110983812544535011
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: bipush 0
      // 52: bipush 1
      // 53: dup
      // 54: pop2
      // 55: istore 5
      // 57: bipush 2
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: newarray 10
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: dup
      // 61: bipush 3
      // 62: bipush 2
      // 63: ishr
      // 64: bipush 1
      // 65: dup
      // 66: pop2
      // 67: iload 0
      // 68: iload 5
      // 6a: aload 3
      // 6b: ifnull 98
      // 6e: ifeq 97
      // 71: goto 81
      // 74: ldc2_w 110983812544535011
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: bipush 4
      // 82: bipush 5
      // 83: ixor
      // 84: dup
      // 85: dup
      // 86: pop2
      // 87: goto 9b
      // 8a: ldc2_w 110983812544535011
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast net/minecraft/class_151
      // 93: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 96: athrow
      // 97: bipush 0
      // 98: bipush 1
      // 99: dup
      // 9a: pop2
      // 9b: isub
      // 9c: iastore
      // 9d: dup
      // 9e: bipush 3
      // 9f: bipush 5
      // a0: iand
      // a1: dup
      // a2: dup
      // a3: pop2
      // a4: iload 0
      // a5: iastore
      // a6: areturn
   }

   public Module_5F6448() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 003: ldc2_w 70934634521527
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 6364275933511074178
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: aload 0
      // 012: dup
      // 013: dup2
      // 014: dup2
      // 015: dup2
      // 016: dup2
      // 017: dup2
      // 018: sipush 15350
      // 01b: ldc2_w 8412607458234868841
      // 01e: lload 1
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc_w "AutoTunnel"
      // 025: sipush 19779
      // 028: ldc2_w 393112582262837969
      // 02b: lload 1
      // 02c: lxor
      // 02d: pop2
      // 02e: pop
      // 02f: ldc_w "Automatically tunnels through blocks"
      // 032: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 035: ldc2_w 6368733009078811697
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.WORLD Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 03e: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 041: new org/rusherhack/core/setting/EnumSetting
      // 044: aload 0
      // 045: dup_x2
      // 046: dup
      // 047: pop2
      // 048: dup
      // 049: sipush 11078
      // 04c: ldc2_w 4991439063669388499
      // 04f: lload 1
      // 050: lxor
      // 051: pop2
      // 052: pop
      // 053: ldc_w "Mode"
      // 056: ldc2_w 6372513794487772369
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/String
      // 05f: ldc2_w 6366382383854967759
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: getstatic org/rusherhack/client/impl/Enum_202A75.NORMAL Lorg/rusherhack/client/impl/Enum_202A75;
      // 068: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 06b: ldc2_w 6370890938646369573
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: putfield org/rusherhack/client/impl/Module_5F6448.c Lorg/rusherhack/core/setting/EnumSetting;
      // 074: new org/rusherhack/core/setting/NumberSetting
      // 077: aload 0
      // 078: dup
      // 079: pop2
      // 07a: dup
      // 07b: sipush 23569
      // 07e: ldc2_w 6914082387055330183
      // 081: lload 1
      // 082: lxor
      // 083: pop2
      // 084: pop
      // 085: ldc_w "WCvAwR"
      // 088: ldc2_w 6369375941094444598
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/String
      // 091: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 094: bipush 2
      // 095: bipush 1
      // 096: dup
      // 097: pop2
      // 098: ldc2_w 6371537130052270615
      // 09b: lload 1
      // 09c: pop2
      // 09d: pop2
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 2
      // 0a2: bipush 3
      // 0a3: ixor
      // 0a4: dup
      // 0a5: dup
      // 0a6: pop2
      // 0a7: ldc2_w 6371537130052270615
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b0: bipush 5
      // 0b1: bipush 1
      // 0b2: dup
      // 0b3: pop2
      // 0b4: ldc2_w 6371537130052270615
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bd: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0c0: putfield org/rusherhack/client/impl/Module_5F6448.ȴ Lorg/rusherhack/core/setting/NumberSetting;
      // 0c3: new org/rusherhack/core/setting/NumberSetting
      // 0c6: aload 0
      // 0c7: dup
      // 0c8: pop2
      // 0c9: dup
      // 0ca: sipush 4042
      // 0cd: ldc2_w 8281303509718700122
      // 0d0: lload 1
      // 0d1: lxor
      // 0d2: pop2
      // 0d3: pop
      // 0d4: ldc_w "Width"
      // 0d7: ldc2_w 6372513794487772369
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast java/lang/String
      // 0e0: bipush 3
      // 0e1: bipush 1
      // 0e2: ishr
      // 0e3: dup
      // 0e4: dup
      // 0e5: pop2
      // 0e6: ldc2_w 6371537130052270615
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ef: bipush 4
      // 0f0: bipush 5
      // 0f1: ixor
      // 0f2: dup
      // 0f3: dup
      // 0f4: pop2
      // 0f5: ldc2_w 6371537130052270615
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 5
      // 0ff: bipush 1
      // 100: dup
      // 101: pop2
      // 102: ldc2_w 6371537130052270615
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 10e: putfield org/rusherhack/client/impl/Module_5F6448.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 111: new org/rusherhack/core/setting/NumberSetting
      // 114: aload 0
      // 115: dup
      // 116: pop2
      // 117: dup
      // 118: sipush 31271
      // 11b: ldc2_w 774041185299490230
      // 11e: lload 1
      // 11f: lxor
      // 120: pop2
      // 121: pop
      // 122: ldc_w "^HxJzU"
      // 125: ldc2_w 6369375941094444598
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast java/lang/String
      // 12e: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 131: bipush 4
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: ldc2_w 6371537130052270615
      // 138: lload 1
      // 139: pop2
      // 13a: pop2
      // 13b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13e: bipush 4
      // 13f: bipush 1
      // 140: dup
      // 141: pop2
      // 142: ldc2_w 6371537130052270615
      // 145: lload 1
      // 146: pop2
      // 147: pop2
      // 148: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14b: sipush 25832
      // 14e: ldc2_w 2744113411572228616
      // 151: lload 1
      // 152: lxor
      // 153: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: bipush 1
      // 159: dup
      // 15a: pop2
      // 15b: ldc2_w 6371537130052270615
      // 15e: lload 1
      // 15f: pop2
      // 160: pop2
      // 161: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 164: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 167: putfield org/rusherhack/client/impl/Module_5F6448.Å Lorg/rusherhack/core/setting/NumberSetting;
      // 16a: new org/rusherhack/core/setting/NumberSetting
      // 16d: aload 0
      // 16e: dup
      // 16f: pop2
      // 170: dup
      // 171: sipush 20532
      // 174: ldc2_w 1192144043236380586
      // 177: lload 1
      // 178: lxor
      // 179: pop2
      // 17a: pop
      // 17b: ldc_w "Range"
      // 17e: ldc2_w 6372513794487772369
      // 181: lload 1
      // 182: pop2
      // 183: pop2
      // 184: checkcast java/lang/String
      // 187: ldc_w 4.5
      // 18a: ldc2_w 6364580053021854298
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 193: fconst_1
      // 194: ldc2_w 6364580053021854298
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19d: ldc_w 4.5
      // 1a0: ldc2_w 6364580053021854298
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a9: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1ac: putfield org/rusherhack/client/impl/Module_5F6448.Η Lorg/rusherhack/core/setting/NumberSetting;
      // 1af: new org/rusherhack/core/setting/NumberSetting
      // 1b2: aload 0
      // 1b3: dup
      // 1b4: pop2
      // 1b5: dup
      // 1b6: sipush 29087
      // 1b9: ldc2_w 8728798098465287692
      // 1bc: lload 1
      // 1bd: lxor
      // 1be: pop2
      // 1bf: pop
      // 1c0: ldc_w "bzJ~_"
      // 1c3: ldc2_w 6369375941094444598
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast java/lang/String
      // 1cc: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 1cf: bipush 3
      // 1d0: bipush 1
      // 1d1: ishr
      // 1d2: dup
      // 1d3: dup
      // 1d4: pop2
      // 1d5: ldc2_w 6371537130052270615
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1de: bipush 2
      // 1df: bipush 5
      // 1e0: iand
      // 1e1: bipush 1
      // 1e2: dup
      // 1e3: pop2
      // 1e4: ldc2_w 6371537130052270615
      // 1e7: lload 1
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ed: sipush 12099
      // 1f0: ldc2_w 6724668164931266982
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: bipush 1
      // 1fb: dup
      // 1fc: pop2
      // 1fd: ldc2_w 6371537130052270615
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 206: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 209: putfield org/rusherhack/client/impl/Module_5F6448.ϼ Lorg/rusherhack/core/setting/NumberSetting;
      // 20c: new org/rusherhack/core/setting/BooleanSetting
      // 20f: aload 0
      // 210: dup
      // 211: pop2
      // 212: dup
      // 213: sipush 14772
      // 216: ldc2_w 7828894043588208168
      // 219: lload 1
      // 21a: lxor
      // 21b: pop2
      // 21c: pop
      // 21d: ldc_w "WhileMoving"
      // 220: ldc2_w 6372513794487772369
      // 223: lload 1
      // 224: pop2
      // 225: pop2
      // 226: checkcast java/lang/String
      // 229: bipush 2
      // 22a: bipush 3
      // 22b: ixor
      // 22c: dup
      // 22d: dup
      // 22e: pop2
      // 22f: ldc2_w 6366497162941722638
      // 232: lload 1
      // 233: pop2
      // 234: pop2
      // 235: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 238: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 23b: putfield org/rusherhack/client/impl/Module_5F6448.բ Lorg/rusherhack/core/setting/BooleanSetting;
      // 23e: new org/rusherhack/core/setting/BooleanSetting
      // 241: aload 0
      // 242: dup
      // 243: pop2
      // 244: dup
      // 245: sipush 25471
      // 248: ldc2_w 1923284674922282219
      // 24b: lload 1
      // 24c: lxor
      // 24d: pop2
      // 24e: pop
      // 24f: ldc_w "MIkGkC"
      // 252: ldc2_w 6369375941094444598
      // 255: lload 1
      // 256: pop2
      // 257: pop2
      // 258: checkcast java/lang/String
      // 25b: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 25e: bipush 3
      // 25f: bipush 5
      // 260: iand
      // 261: dup
      // 262: dup
      // 263: pop2
      // 264: ldc2_w 6366497162941722638
      // 267: lload 1
      // 268: pop2
      // 269: pop2
      // 26a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 26d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 270: putfield org/rusherhack/client/impl/Module_5F6448.Ծ Lorg/rusherhack/core/setting/BooleanSetting;
      // 273: new org/rusherhack/core/setting/BooleanSetting
      // 276: aload 0
      // 277: dup
      // 278: pop2
      // 279: dup
      // 27a: sipush 32488
      // 27d: ldc2_w 893948606549778815
      // 280: lload 1
      // 281: lxor
      // 282: pop2
      // 283: pop
      // 284: ldc_w "Render"
      // 287: ldc2_w 6372513794487772369
      // 28a: lload 1
      // 28b: pop2
      // 28c: pop2
      // 28d: checkcast java/lang/String
      // 290: bipush 5
      // 291: bipush 2
      // 292: ishr
      // 293: dup
      // 294: dup
      // 295: pop2
      // 296: ldc2_w 6366497162941722638
      // 299: lload 1
      // 29a: pop2
      // 29b: pop2
      // 29c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 29f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2a2: putfield org/rusherhack/client/impl/Module_5F6448.ӝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2a5: new org/rusherhack/core/setting/BooleanSetting
      // 2a8: aload 0
      // 2a9: dup
      // 2aa: pop2
      // 2ab: dup
      // 2ac: sipush 12310
      // 2af: ldc2_w 72135903018168203
      // 2b2: lload 1
      // 2b3: lxor
      // 2b4: pop2
      // 2b5: pop
      // 2b6: ldc_w "^SkIHGsM"
      // 2b9: ldc2_w 6369375941094444598
      // 2bc: lload 1
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast java/lang/String
      // 2c2: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 2c5: bipush 3
      // 2c6: bipush 2
      // 2c7: ishr
      // 2c8: bipush 1
      // 2c9: dup
      // 2ca: pop2
      // 2cb: ldc2_w 6366497162941722638
      // 2ce: lload 1
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2d4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2d7: putfield org/rusherhack/client/impl/Module_5F6448.À Lorg/rusherhack/core/setting/BooleanSetting;
      // 2da: new org/rusherhack/core/utils/Timer
      // 2dd: aload 0
      // 2de: dup
      // 2df: pop2
      // 2e0: dup
      // 2e1: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 2e4: putfield org/rusherhack/client/impl/Module_5F6448.ȫ Lorg/rusherhack/core/utils/Timer;
      // 2e7: new org/rusherhack/core/utils/Timer
      // 2ea: aload 0
      // 2eb: dup
      // 2ec: pop2
      // 2ed: dup
      // 2ee: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 2f1: putfield org/rusherhack/client/impl/Module_5F6448.ĸ Lorg/rusherhack/core/utils/Timer;
      // 2f4: astore 3
      // 2f5: aload 3
      // 2f6: ifnull 409
      // 2f9: ldc2_w 6368490163276506324
      // 2fc: lload 1
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: getstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 302: ifeq 34d
      // 305: goto 315
      // 308: ldc2_w 6363683681930330169
      // 30b: lload 1
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast net/minecraft/class_151
      // 311: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 314: athrow
      // 315: aload 0
      // 316: bipush 5
      // 317: bipush 2
      // 318: ishr
      // 319: dup
      // 31a: dup
      // 31b: pop2
      // 31c: anewarray 81
      // 31f: bipush 1
      // 320: dup
      // 321: pop2
      // 322: dup
      // 323: bipush 3
      // 324: bipush 4
      // 325: iand
      // 326: bipush 1
      // 327: dup
      // 328: pop2
      // 329: aload 0
      // 32a: ldc2_w 6370890938646369573
      // 32d: lload 1
      // 32e: pop2
      // 32f: pop2
      // 330: getfield org/rusherhack/client/impl/Module_5F6448.c Lorg/rusherhack/core/setting/EnumSetting;
      // 333: aastore
      // 334: ldc2_w 6365315127924350343
      // 337: lload 1
      // 338: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: goto 34d
      // 340: ldc2_w 6363683681930330169
      // 343: lload 1
      // 344: pop2
      // 345: pop2
      // 346: checkcast net/minecraft/class_151
      // 349: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34c: athrow
      // 34d: aload 0
      // 34e: sipush 16245
      // 351: ldc2_w 1734208656757799316
      // 354: lload 1
      // 355: lxor
      // 356: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: bipush 1
      // 35c: dup
      // 35d: pop2
      // 35e: anewarray 81
      // 361: bipush 1
      // 362: dup
      // 363: pop2
      // 364: dup
      // 365: bipush 3
      // 366: bipush 4
      // 367: iand
      // 368: bipush 1
      // 369: dup
      // 36a: pop2
      // 36b: aload 0
      // 36c: ldc2_w 6367317651934154212
      // 36f: lload 1
      // 370: pop2
      // 371: pop2
      // 372: getfield org/rusherhack/client/impl/Module_5F6448.ȴ Lorg/rusherhack/core/setting/NumberSetting;
      // 375: aastore
      // 376: dup
      // 377: bipush 5
      // 378: bipush 2
      // 379: ishr
      // 37a: dup
      // 37b: dup
      // 37c: pop2
      // 37d: aload 0
      // 37e: ldc2_w 6365401884054448395
      // 381: lload 1
      // 382: pop2
      // 383: pop2
      // 384: getfield org/rusherhack/client/impl/Module_5F6448.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 387: aastore
      // 388: dup
      // 389: bipush 2
      // 38a: bipush 1
      // 38b: dup
      // 38c: pop2
      // 38d: aload 0
      // 38e: ldc2_w 6363804423039976648
      // 391: lload 1
      // 392: pop2
      // 393: pop2
      // 394: getfield org/rusherhack/client/impl/Module_5F6448.Η Lorg/rusherhack/core/setting/NumberSetting;
      // 397: aastore
      // 398: dup
      // 399: bipush 3
      // 39a: bipush 1
      // 39b: dup
      // 39c: pop2
      // 39d: aload 0
      // 39e: ldc2_w 6364313823210604633
      // 3a1: lload 1
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: getfield org/rusherhack/client/impl/Module_5F6448.ϼ Lorg/rusherhack/core/setting/NumberSetting;
      // 3a7: aastore
      // 3a8: dup
      // 3a9: bipush 4
      // 3aa: bipush 1
      // 3ab: dup
      // 3ac: pop2
      // 3ad: aload 0
      // 3ae: ldc2_w 6365065169056558284
      // 3b1: lload 1
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: getfield org/rusherhack/client/impl/Module_5F6448.բ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3b7: aastore
      // 3b8: dup
      // 3b9: bipush 5
      // 3ba: bipush 1
      // 3bb: dup
      // 3bc: pop2
      // 3bd: aload 0
      // 3be: ldc2_w 6368924167721578164
      // 3c1: lload 1
      // 3c2: pop2
      // 3c3: pop2
      // 3c4: getfield org/rusherhack/client/impl/Module_5F6448.Ծ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3c7: aastore
      // 3c8: dup
      // 3c9: sipush 22122
      // 3cc: ldc2_w 3812303504380416140
      // 3cf: lload 1
      // 3d0: lxor
      // 3d1: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: bipush 1
      // 3d7: dup
      // 3d8: pop2
      // 3d9: aload 0
      // 3da: ldc2_w 6365955433911578082
      // 3dd: lload 1
      // 3de: pop2
      // 3df: pop2
      // 3e0: getfield org/rusherhack/client/impl/Module_5F6448.ӝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3e3: aastore
      // 3e4: dup
      // 3e5: sipush 15608
      // 3e8: ldc2_w 7949063175684340255
      // 3eb: lload 1
      // 3ec: lxor
      // 3ed: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: bipush 1
      // 3f3: dup
      // 3f4: pop2
      // 3f5: aload 0
      // 3f6: ldc2_w 6368571040806945070
      // 3f9: lload 1
      // 3fa: pop2
      // 3fb: pop2
      // 3fc: getfield org/rusherhack/client/impl/Module_5F6448.À Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ff: aastore
      // 400: ldc2_w 6365315127924350343
      // 403: lload 1
      // 404: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 12917151497634L;

      try {
         long var5 = -4144234483932132560L;
         var5 = -4145054782182088840L;
         Enum_202A75 var10000 = this.c.getValue();
         var5 = -4145734237367184045L;
         long var10002 = -4146705360957221674L;
         if (var10000.equals(Enum_202A75.BARITONE)) {
            long var4 = -4146795529722259824L;
            C_2DEEA5.ϕ();
         }
      } catch (class_151 var3) {
         long var10001 = -4159897051621958100L;
         throw a(var3);
      }
   }

   @Subscribe
   private void ӯ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 003: ldc2_w 100925749448079
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -690624742608179270
      // 00b: lload 2
      // 00c: invokedynamic ý (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: aload 4
      // 01a: ifnull 05a
      // 01d: ldc2_w -693429047740021798
      // 020: lload 2
      // 021: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -696757400160915627
      // 029: lload 2
      // 02a: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: checkcast java/lang/Boolean
      // 032: ldc2_w -691950786962559752
      // 035: lload 2
      // 036: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 0f9
      // 03e: goto 04b
      // 041: ldc2_w -691227917901304319
      // 044: lload 2
      // 045: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 6
      // 04d: goto 05a
      // 050: ldc2_w -691227917901304319
      // 053: lload 2
      // 054: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: ldc2_w -694198507350627531
      // 05d: lload 2
      // 05e: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 4
      // 065: ifnull 090
      // 068: ifnull 0f9
      // 06b: goto 078
      // 06e: ldc2_w -691227917901304319
      // 071: lload 2
      // 072: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 6
      // 07a: ldc2_w -694198507350627531
      // 07d: lload 2
      // 07e: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: goto 090
      // 086: ldc2_w -691227917901304319
      // 089: lload 2
      // 08a: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: ldc2_w -694111694627350450
      // 093: lload 2
      // 094: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 4
      // 09b: ifnull 0f6
      // 09e: ifne 0f9
      // 0a1: goto 0ae
      // 0a4: ldc2_w -691227917901304319
      // 0a7: lload 2
      // 0a8: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 6
      // 0b0: aload 4
      // 0b2: ifnull 140
      // 0b5: goto 0c2
      // 0b8: ldc2_w -691227917901304319
      // 0bb: lload 2
      // 0bc: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: ldc2_w -697520535566468323
      // 0c5: lload 2
      // 0c6: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w -696757400160915627
      // 0ce: lload 2
      // 0cf: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: checkcast org/rusherhack/client/impl/Enum_202A75
      // 0d7: ldc2_w -695185090127993474
      // 0da: lload 2
      // 0db: invokedynamic Ä (JJ)Lorg/rusherhack/client/impl/Enum_202A75; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w -693940250348100357
      // 0e3: lload 2
      // 0e4: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: goto 0f6
      // 0ec: ldc2_w -691227917901304319
      // 0ef: lload 2
      // 0f0: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: ifeq 0fa
      // 0f9: return
      // 0fa: aload 1
      // 0fb: dup
      // 0fc: dup_x1
      // 0fd: ldc2_w -692508384599324360
      // 100: lload 2
      // 101: invokedynamic W (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w -689925657117808084
      // 109: lload 2
      // 10a: invokedynamic W (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w -697255412734388827
      // 112: lload 2
      // 113: invokedynamic W (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aload 1
      // 119: ldc2_w -692508384599324360
      // 11c: lload 2
      // 11d: invokedynamic W (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w -690999495123540281
      // 125: lload 2
      // 126: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w -697255412734388827
      // 12e: lload 2
      // 12f: invokedynamic W (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: fconst_2
      // 135: ldc2_w -695779743944062880
      // 138: lload 2
      // 139: invokedynamic W (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 6
      // 140: ldc2_w -694198507350627531
      // 143: lload 2
      // 144: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w -697016367808069753
      // 14c: lload 2
      // 14d: invokedynamic W (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: dup
      // 153: astore 5
      // 155: ldc2_w -689463982829392557
      // 158: lload 2
      // 159: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ifeq 242
      // 161: aload 5
      // 163: ldc2_w -689093165753135185
      // 166: lload 2
      // 167: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: checkcast net/minecraft/class_2338
      // 16f: astore 0
      // 170: aload 4
      // 172: ifnull 268
      // 175: ldc2_w -695557396070368805
      // 178: lload 2
      // 179: invokedynamic Ä (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w -696981939024542849
      // 181: lload 2
      // 182: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 0
      // 188: ldc2_w -695988303636927283
      // 18b: lload 2
      // 18c: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: aload 4
      // 193: ifnull 1d7
      // 196: goto 1a3
      // 199: ldc2_w -691227917901304319
      // 19c: lload 2
      // 19d: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: ifeq 1c2
      // 1a6: goto 1b3
      // 1a9: ldc2_w -691227917901304319
      // 1ac: lload 2
      // 1ad: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: aload 5
      // 1b5: goto 155
      // 1b8: ldc2_w -691227917901304319
      // 1bb: lload 2
      // 1bc: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: aload 0
      // 1c3: aload 6
      // 1c5: ldc2_w -696692957730172680
      // 1c8: lload 2
      // 1c9: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ldc2_w -696834041584857815
      // 1d1: lload 2
      // 1d2: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ifeq 1f0
      // 1da: ldc2_w -689731885957654423
      // 1dd: lload 2
      // 1de: invokedynamic Ä (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: goto 1f9
      // 1e6: ldc2_w -691227917901304319
      // 1e9: lload 2
      // 1ea: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: ldc2_w -696629792498704026
      // 1f3: lload 2
      // 1f4: invokedynamic Ä (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: sipush 6156
      // 1fc: ldc2_w 7607479652842549456
      // 1ff: lload 2
      // 200: lxor
      // 201: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_5F6448.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: bipush 1
      // 207: dup
      // 208: pop2
      // 209: ldc2_w -696188902502099101
      // 20c: lload 2
      // 20d: invokedynamic ý (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w -694421149548073084
      // 215: lload 2
      // 216: invokedynamic W (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: istore 7
      // 21d: aload 5
      // 21f: aload 1
      // 220: ldc2_w -697255412734388827
      // 223: lload 2
      // 224: invokedynamic W (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: aload 0
      // 22a: bipush 1
      // 22b: dup
      // 22c: pop2
      // 22d: bipush 3
      // 22e: bipush 1
      // 22f: ishr
      // 230: dup
      // 231: dup_x1
      // 232: dup
      // 233: pop2
      // 234: iload 7
      // 236: ldc2_w -689614349445079176
      // 239: lload 2
      // 23a: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;ZZIJJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: goto 155
      // 242: aload 1
      // 243: dup
      // 244: ldc2_w -697255412734388827
      // 247: lload 2
      // 248: invokedynamic W (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w -696482066988458790
      // 250: lload 2
      // 251: invokedynamic W (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: ldc2_w -692508384599324360
      // 259: lload 2
      // 25a: invokedynamic W (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ldc2_w -696034750943161469
      // 262: lload 2
      // 263: invokedynamic W (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: return
   }

   @Subscribe
   private void u(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 03: ldc2_w 49933863120311
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6220067931752222594
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6224494167590850350
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_5F6448.À Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 6227607981296783213
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 6223346642097458368
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 86
      // 3b: ifeq 89
      // 3e: goto 4e
      // 41: ldc2_w 6219529902022282809
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: ldc2_w 6226682112273586981
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_5F6448.c Lorg/rusherhack/core/setting/EnumSetting;
      // 58: ldc2_w 6227607981296783213
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 61: checkcast org/rusherhack/client/impl/Enum_202A75
      // 64: ldc2_w 6224610721239942470
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: getstatic org/rusherhack/client/impl/Enum_202A75.BARITONE Lorg/rusherhack/client/impl/Enum_202A75;
      // 6d: ldc2_w 6225900635938243779
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 76: goto 86
      // 79: ldc2_w 6219529902022282809
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: ifeq 8a
      // 89: return
      // 8a: aload 0
      // 8b: ldc2_w 6226060391710567639
      // 8e: lload 2
      // 8f: pop2
      // 90: pop2
      // 91: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 94: bipush 2
      // 95: bipush 3
      // 96: ixor
      // 97: dup
      // 98: dup
      // 99: pop2
      // 9a: ldc2_w 6225499014893042425
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // a3: pop
      // a4: return
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 39666105120899L;

      try {
         long var5 = -4369169911169282543L;
         var5 = -4370495979868939687L;
         Enum_202A75 var10000 = this.c.getValue();
         var5 = -4371223916779220878L;
         long var10002 = -4372187246417358345L;
         if (var10000.equals(Enum_202A75.BARITONE)) {
            long var4 = -4370162856798547993L;
            C_2DEEA5.ɇ();
         }
      } catch (class_151 var3) {
         long var10001 = -4367299737582052595L;
         throw a(var3);
      }
   }

   @Subscribe
   private void Ŷ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5F6448.a J
      // 003: ldc2_w 22092341462047
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9221726798006838826
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 9205822842952659597
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_5F6448.c Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w 9206713384795580101
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_202A75
      // 02d: ldc2_w 9208307651071339758
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Enum_202A75.BARITONE Lorg/rusherhack/client/impl/Enum_202A75;
      // 036: ldc2_w 9209560906076024171
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 03f: aload 4
      // 041: ifnull 0be
      // 044: ifeq 0ac
      // 047: goto 057
      // 04a: ldc2_w 9221133446950381457
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: aload 1
      // 058: ldc2_w 9220299173378075212
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield org/rusherhack/client/impl/Module_5F6448.ȴ Lorg/rusherhack/core/setting/NumberSetting;
      // 061: ldc2_w 9206713384795580101
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06a: checkcast java/lang/Integer
      // 06d: ldc2_w 9209339872423178099
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual java/lang/Integer.intValue ()I
      // 076: aload 1
      // 077: ldc2_w 9222852920267099811
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield org/rusherhack/client/impl/Module_5F6448.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 080: ldc2_w 9206713384795580101
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 089: checkcast java/lang/Integer
      // 08c: ldc2_w 9209339872423178099
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual java/lang/Integer.intValue ()I
      // 095: ldc2_w 9205538384645912357
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokestatic org/rusherhack/client/impl/C_2DEEA5.ȇ (II)V
      // 09e: return
      // 09f: ldc2_w 9221133446950381457
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: ldc2_w 9221815280898478146
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getstatic org/rusherhack/client/impl/Module_9EA2A6.č Lorg/rusherhack/client/impl/Module_9EA2A6;
      // 0b5: ldc2_w 9209199418638428777
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Փ ()Z
      // 0be: aload 4
      // 0c0: ifnull 0f8
      // 0c3: ifne 110
      // 0c6: goto 0d6
      // 0c9: ldc2_w 9221133446950381457
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: ldc2_w 9205384071484410451
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/impl/Module_9862F5.ʠ Lorg/rusherhack/client/impl/Module_9862F5;
      // 0df: ldc2_w 9219152555004341027
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/impl/Module_9862F5.ʎ ()Z
      // 0e8: goto 0f8
      // 0eb: ldc2_w 9221133446950381457
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: aload 4
      // 0fa: ifnull 179
      // 0fd: ifeq 15a
      // 100: goto 110
      // 103: ldc2_w 9221133446950381457
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_151
      // 10c: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10f: athrow
      // 110: ldc2_w 9207800644114575435
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 119: ldc2_w 9206304352140042486
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 122: ldc2_w 9207235116226880938
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual net/minecraft/class_636.method_2925 ()V
      // 12b: aload 1
      // 12c: dup
      // 12d: dup_x1
      // 12e: aconst_null
      // 12f: dup_x1
      // 130: ldc2_w 9206649218320669032
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: putfield org/rusherhack/client/impl/Module_5F6448.Α Lnet/minecraft/class_2338;
      // 139: dup_x1
      // 13a: ldc2_w 9206798572110415411
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: putfield org/rusherhack/client/impl/Module_5F6448.ʭ Lnet/minecraft/class_2338;
      // 143: ldc2_w 9220454324268859145
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: putfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 14c: return
      // 14d: ldc2_w 9221133446950381457
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: aload 1
      // 15b: ldc2_w 9222551355347487588
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: getfield org/rusherhack/client/impl/Module_5F6448.բ Lorg/rusherhack/core/setting/BooleanSetting;
      // 164: ldc2_w 9206713384795580101
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16d: checkcast java/lang/Boolean
      // 170: ldc2_w 9220554751854306664
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 179: aload 4
      // 17b: ifnull 227
      // 17e: ifeq 1cc
      // 181: goto 191
      // 184: ldc2_w 9221133446950381457
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: checkcast net/minecraft/class_151
      // 18d: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 190: athrow
      // 191: ldc2_w 9207158070398040328
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 19a: ldc2_w 9219013335860344013
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 1a3: aload 4
      // 1a5: ifnull 227
      // 1a8: goto 1b8
      // 1ab: ldc2_w 9221133446950381457
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: checkcast net/minecraft/class_151
      // 1b4: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b7: athrow
      // 1b8: ifne 1cc
      // 1bb: goto 1cb
      // 1be: ldc2_w 9221133446950381457
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast net/minecraft/class_151
      // 1c7: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ca: athrow
      // 1cb: return
      // 1cc: aload 1
      // 1cd: dup
      // 1ce: dup_x1
      // 1cf: ldc2_w 9221670341578293011
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokevirtual org/rusherhack/client/impl/Module_5F6448.Х ()Ljava/util/List;
      // 1d8: ldc2_w 9209291690556908197
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: putfield org/rusherhack/client/impl/Module_5F6448.ϑ Ljava/util/List;
      // 1e1: aload 4
      // 1e3: ifnull 2d1
      // 1e6: ldc2_w 9222346411012898872
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getfield org/rusherhack/client/impl/Module_5F6448.ȫ Lorg/rusherhack/core/utils/Timer;
      // 1ef: aload 1
      // 1f0: ldc2_w 9221895563866845169
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: getfield org/rusherhack/client/impl/Module_5F6448.ϼ Lorg/rusherhack/core/setting/NumberSetting;
      // 1f9: ldc2_w 9206713384795580101
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 202: checkcast java/lang/Integer
      // 205: ldc2_w 9209339872423178099
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: invokevirtual java/lang/Integer.intValue ()I
      // 20e: ldc2_w 9219773310377867994
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 217: goto 227
      // 21a: ldc2_w 9221133446950381457
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: checkcast net/minecraft/class_151
      // 223: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 226: athrow
      // 227: ifeq 2d0
      // 22a: aload 1
      // 22b: dup
      // 22c: aconst_null
      // 22d: ldc2_w 9220454324268859145
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: putfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 236: ldc2_w 9209291690556908197
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: getfield org/rusherhack/client/impl/Module_5F6448.ϑ Ljava/util/List;
      // 23f: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/C_A5B9D1.Μ (Lnet/minecraft/class_2338;)F, (Lnet/minecraft/class_2338;)Ljava/lang/Float; ]
      // 244: ldc2_w 9207642970612445642
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: checkcast java/util/function/Function
      // 24d: invokestatic java/util/Comparator.comparing (Ljava/util/function/Function;)Ljava/util/Comparator;
      // 250: ldc2_w 9207884039857074344
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: checkcast java/util/Comparator
      // 259: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 25e: aload 1
      // 25f: ldc2_w 9209291690556908197
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: getfield org/rusherhack/client/impl/Module_5F6448.ϑ Ljava/util/List;
      // 268: ldc2_w 9206479772361766423
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 273: astore 0
      // 274: aload 0
      // 275: ldc2_w 9223028938884555971
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 280: ifeq 2b9
      // 283: aload 0
      // 284: ldc2_w 9223256278686041663
      // 287: lload 2
      // 288: pop2
      // 289: pop2
      // 28a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 28f: checkcast net/minecraft/class_2338
      // 292: dup
      // 293: astore 5
      // 295: ldc2_w 9221836280983510136
      // 298: lload 2
      // 299: pop2
      // 29a: pop2
      // 29b: checkcast net/minecraft/class_2338
      // 29e: invokestatic org/rusherhack/client/C_A5B9D1.Ǩ (Lnet/minecraft/class_2338;)Z
      // 2a1: ifne 274
      // 2a4: aload 1
      // 2a5: dup
      // 2a6: aload 5
      // 2a8: ldc2_w 9220454324268859145
      // 2ab: lload 2
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: putfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 2b1: aload 4
      // 2b3: ifnull 28f
      // 2b6: goto 2ba
      // 2b9: aload 1
      // 2ba: ldc2_w 9222346411012898872
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: getfield org/rusherhack/client/impl/Module_5F6448.ȫ Lorg/rusherhack/core/utils/Timer;
      // 2c3: ldc2_w 9222274182137109113
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 2cc: aload 1
      // 2cd: goto 35f
      // 2d0: aload 1
      // 2d1: aload 4
      // 2d3: ifnull 303
      // 2d6: ldc2_w 9206798572110415411
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: getfield org/rusherhack/client/impl/Module_5F6448.ʭ Lnet/minecraft/class_2338;
      // 2df: ifnull 35e
      // 2e2: goto 2f2
      // 2e5: ldc2_w 9221133446950381457
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: checkcast net/minecraft/class_151
      // 2ee: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f1: athrow
      // 2f2: aload 1
      // 2f3: goto 303
      // 2f6: ldc2_w 9221133446950381457
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: checkcast net/minecraft/class_151
      // 2ff: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 302: athrow
      // 303: dup
      // 304: aload 4
      // 306: ifnull 34c
      // 309: ldc2_w 9209291690556908197
      // 30c: lload 2
      // 30d: pop2
      // 30e: pop2
      // 30f: getfield org/rusherhack/client/impl/Module_5F6448.ϑ Ljava/util/List;
      // 312: swap
      // 313: ldc2_w 9206798572110415411
      // 316: lload 2
      // 317: pop2
      // 318: pop2
      // 319: getfield org/rusherhack/client/impl/Module_5F6448.ʭ Lnet/minecraft/class_2338;
      // 31c: ldc2_w 9219589369365992673
      // 31f: lload 2
      // 320: pop2
      // 321: pop2
      // 322: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 327: ifeq 35e
      // 32a: goto 33a
      // 32d: ldc2_w 9221133446950381457
      // 330: lload 2
      // 331: pop2
      // 332: pop2
      // 333: checkcast net/minecraft/class_151
      // 336: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 339: athrow
      // 33a: aload 1
      // 33b: dup
      // 33c: goto 34c
      // 33f: ldc2_w 9221133446950381457
      // 342: lload 2
      // 343: pop2
      // 344: pop2
      // 345: checkcast net/minecraft/class_151
      // 348: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34b: athrow
      // 34c: ldc2_w 9206798572110415411
      // 34f: lload 2
      // 350: pop2
      // 351: pop2
      // 352: getfield org/rusherhack/client/impl/Module_5F6448.ʭ Lnet/minecraft/class_2338;
      // 355: ldc2_w 9220454324268859145
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: putfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 35e: aload 1
      // 35f: aload 1
      // 360: ldc2_w 9220454324268859145
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 369: ldc2_w 9206649218320669032
      // 36c: lload 2
      // 36d: pop2
      // 36e: pop2
      // 36f: putfield org/rusherhack/client/impl/Module_5F6448.Α Lnet/minecraft/class_2338;
      // 372: aload 1
      // 373: aload 4
      // 375: ifnull 40d
      // 378: ldc2_w 9220454324268859145
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 381: ifnull 3e1
      // 384: goto 394
      // 387: ldc2_w 9221133446950381457
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: checkcast net/minecraft/class_151
      // 390: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 393: athrow
      // 394: ldc2_w 9207800644114575435
      // 397: lload 2
      // 398: pop2
      // 399: pop2
      // 39a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 39d: ldc2_w 9206374978001292015
      // 3a0: lload 2
      // 3a1: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: aload 1
      // 3a7: ldc2_w 9220454324268859145
      // 3aa: lload 2
      // 3ab: pop2
      // 3ac: pop2
      // 3ad: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 3b0: ldc2_w 9207351663159895389
      // 3b3: lload 2
      // 3b4: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: aload 4
      // 3bb: ifnull 437
      // 3be: goto 3ce
      // 3c1: ldc2_w 9221133446950381457
      // 3c4: lload 2
      // 3c5: pop2
      // 3c6: pop2
      // 3c7: checkcast net/minecraft/class_151
      // 3ca: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3cd: athrow
      // 3ce: ifeq 418
      // 3d1: goto 3e1
      // 3d4: ldc2_w 9221133446950381457
      // 3d7: lload 2
      // 3d8: pop2
      // 3d9: pop2
      // 3da: checkcast net/minecraft/class_151
      // 3dd: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e0: athrow
      // 3e1: ldc2_w 9207800644114575435
      // 3e4: lload 2
      // 3e5: pop2
      // 3e6: pop2
      // 3e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ea: ldc2_w 9206304352140042486
      // 3ed: lload 2
      // 3ee: pop2
      // 3ef: pop2
      // 3f0: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 3f3: ldc2_w 9207235116226880938
      // 3f6: lload 2
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: invokevirtual net/minecraft/class_636.method_2925 ()V
      // 3fc: aload 1
      // 3fd: goto 40d
      // 400: ldc2_w 9221133446950381457
      // 403: lload 2
      // 404: pop2
      // 405: pop2
      // 406: checkcast net/minecraft/class_151
      // 409: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40c: athrow
      // 40d: aconst_null
      // 40e: ldc2_w 9220454324268859145
      // 411: lload 2
      // 412: pop2
      // 413: pop2
      // 414: putfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 417: return
      // 418: ldc2_w 9208844447709638151
      // 41b: lload 2
      // 41c: pop2
      // 41d: pop2
      // 41e: getstatic org/rusherhack/client/impl/Module_69A968.ǵ Lorg/rusherhack/client/impl/Module_69A968;
      // 421: aload 1
      // 422: ldc2_w 9220454324268859145
      // 425: lload 2
      // 426: pop2
      // 427: pop2
      // 428: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 42b: ldc2_w 9219900272002800675
      // 42e: lload 2
      // 42f: pop2
      // 430: pop2
      // 431: checkcast net/minecraft/class_2338
      // 434: invokevirtual org/rusherhack/client/impl/Module_69A968.Ө (Lnet/minecraft/class_2338;)Z
      // 437: aload 4
      // 439: ifnull 46f
      // 43c: ifeq 450
      // 43f: goto 44f
      // 442: ldc2_w 9221133446950381457
      // 445: lload 2
      // 446: pop2
      // 447: pop2
      // 448: checkcast net/minecraft/class_151
      // 44b: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44e: athrow
      // 44f: return
      // 450: aload 1
      // 451: ldc2_w 9208350910003726620
      // 454: lload 2
      // 455: pop2
      // 456: pop2
      // 457: getfield org/rusherhack/client/impl/Module_5F6448.Ծ Lorg/rusherhack/core/setting/BooleanSetting;
      // 45a: ldc2_w 9206713384795580101
      // 45d: lload 2
      // 45e: pop2
      // 45f: pop2
      // 460: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 463: checkcast java/lang/Boolean
      // 466: ldc2_w 9220554751854306664
      // 469: lload 2
      // 46a: pop2
      // 46b: pop2
      // 46c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 46f: ifeq 4a3
      // 472: ldc2_w 9223019518392080919
      // 475: lload 2
      // 476: pop2
      // 477: pop2
      // 478: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 47b: aload 1
      // 47c: ldc2_w 9220454324268859145
      // 47f: lload 2
      // 480: pop2
      // 481: pop2
      // 482: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 485: ldc2_w 9205488587371937715
      // 488: lload 2
      // 489: pop2
      // 48a: pop2
      // 48b: checkcast net/minecraft/class_2338
      // 48e: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;)V 2
      // 493: goto 4a3
      // 496: ldc2_w 9221133446950381457
      // 499: lload 2
      // 49a: pop2
      // 49b: pop2
      // 49c: checkcast net/minecraft/class_151
      // 49f: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a2: athrow
      // 4a3: ldc2_w 9223019518392080919
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 4ac: aload 1
      // 4ad: ldc2_w 9220454324268859145
      // 4b0: lload 2
      // 4b1: pop2
      // 4b2: pop2
      // 4b3: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 4b6: ldc2_w 9219851105857899311
      // 4b9: lload 2
      // 4ba: pop2
      // 4bb: pop2
      // 4bc: checkcast net/minecraft/class_2338
      // 4bf: invokeinterface org/rusherhack/client/api/system/IRotationManager.getLookRaycast (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965; 2
      // 4c4: dup
      // 4c5: astore 0
      // 4c6: ldc2_w 9220719979680909105
      // 4c9: lload 2
      // 4ca: pop2
      // 4cb: pop2
      // 4cc: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 4cf: aload 4
      // 4d1: ifnull 513
      // 4d4: ldc2_w 9209053787282254769
      // 4d7: lload 2
      // 4d8: pop2
      // 4d9: pop2
      // 4da: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 4dd: if_acmpne 58b
      // 4e0: goto 4f0
      // 4e3: ldc2_w 9221133446950381457
      // 4e6: lload 2
      // 4e7: pop2
      // 4e8: pop2
      // 4e9: checkcast net/minecraft/class_151
      // 4ec: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4ef: athrow
      // 4f0: aload 1
      // 4f1: ldc2_w 9208350910003726620
      // 4f4: lload 2
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: getfield org/rusherhack/client/impl/Module_5F6448.Ծ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4fa: ldc2_w 9206713384795580101
      // 4fd: lload 2
      // 4fe: pop2
      // 4ff: pop2
      // 500: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 503: goto 513
      // 506: ldc2_w 9221133446950381457
      // 509: lload 2
      // 50a: pop2
      // 50b: pop2
      // 50c: checkcast net/minecraft/class_151
      // 50f: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 512: athrow
      // 513: checkcast java/lang/Boolean
      // 516: ldc2_w 9220554751854306664
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 51f: ifeq 530
      // 522: return
      // 523: ldc2_w 9221133446950381457
      // 526: lload 2
      // 527: pop2
      // 528: pop2
      // 529: checkcast net/minecraft/class_151
      // 52c: invokestatic org/rusherhack/client/impl/Module_5F6448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52f: athrow
      // 530: ldc2_w 9207800644114575435
      // 533: lload 2
      // 534: pop2
      // 535: pop2
      // 536: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 539: ldc2_w 9209755500299484626
      // 53c: lload 2
      // 53d: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 542: ldc2_w 9220804593492837709
      // 545: lload 2
      // 546: invokedynamic W (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: ldc2_w 9223111305224302559
      // 54e: lload 2
      // 54f: pop2
      // 550: pop2
      // 551: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 554: astore 5
      // 556: new net/minecraft/class_3965
      // 559: dup
      // 55a: aload 1
      // 55b: ldc2_w 9220454324268859145
      // 55e: lload 2
      // 55f: pop2
      // 560: pop2
      // 561: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 564: aload 5
      // 566: ldc2_w 9208792092542314431
      // 569: lload 2
      // 56a: pop2
      // 56b: pop2
      // 56c: checkcast net/minecraft/class_2350
      // 56f: checkcast net/minecraft/class_2338
      // 572: invokestatic org/rusherhack/client/C_A5B9D1.ҿ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lnet/minecraft/class_243;
      // 575: aload 5
      // 577: aload 1
      // 578: ldc2_w 9220454324268859145
      // 57b: lload 2
      // 57c: pop2
      // 57d: pop2
      // 57e: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 581: bipush 3
      // 582: bipush 4
      // 583: iand
      // 584: bipush 1
      // 585: dup
      // 586: pop2
      // 587: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 58a: astore 0
      // 58b: ldc2_w 9207800644114575435
      // 58e: lload 2
      // 58f: pop2
      // 590: pop2
      // 591: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 594: ldc2_w 9206304352140042486
      // 597: lload 2
      // 598: pop2
      // 599: pop2
      // 59a: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 59d: aload 1
      // 59e: ldc2_w 9220454324268859145
      // 5a1: lload 2
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 5a7: aload 0
      // 5a8: ldc2_w 9221251618061002156
      // 5ab: lload 2
      // 5ac: pop2
      // 5ad: pop2
      // 5ae: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 5b1: ldc2_w 9208525398639931225
      // 5b4: lload 2
      // 5b5: pop2
      // 5b6: pop2
      // 5b7: checkcast net/minecraft/class_2350
      // 5ba: checkcast net/minecraft/class_2338
      // 5bd: invokevirtual net/minecraft/class_636.method_2902 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 5c0: ldc2_w 9207800644114575435
      // 5c3: lload 2
      // 5c4: pop2
      // 5c5: pop2
      // 5c6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5c9: ldc2_w 9209755500299484626
      // 5cc: lload 2
      // 5cd: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d2: ldc2_w 9219707710194736870
      // 5d5: lload 2
      // 5d6: pop2
      // 5d7: pop2
      // 5d8: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 5db: ldc2_w 9220128844943859998
      // 5de: lload 2
      // 5df: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_5F6448.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e4: aconst_null
      // 5e5: aload 1
      // 5e6: dup
      // 5e7: dup_x2
      // 5e8: ldc2_w 9220454324268859145
      // 5eb: lload 2
      // 5ec: pop2
      // 5ed: pop2
      // 5ee: getfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 5f1: ldc2_w 9206798572110415411
      // 5f4: lload 2
      // 5f5: pop2
      // 5f6: pop2
      // 5f7: putfield org/rusherhack/client/impl/Module_5F6448.ʭ Lnet/minecraft/class_2338;
      // 5fa: ldc2_w 9220454324268859145
      // 5fd: lload 2
      // 5fe: pop2
      // 5ff: pop2
      // 600: putfield org/rusherhack/client/impl/Module_5F6448.Į Lnet/minecraft/class_2338;
      // 603: pop
      // 604: return
   }

   static {
      b();
      long var11 = a ^ 131395898673682L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[12];
      int var18 = 0;
      String var17 = "?yè`\u0004¼ÓxI;¥+j\u000fHx\u0010wÂÃL\u008aT\u0090À\u007f\u00901`\t\u0086þT\u0010k¾Æ\u0081\u007fþgzrè\u00035d¾\u0087l\u0010\u0018¬\u0099µù[ YV!!\u009a\bTÐã@xaÞÄ>!*õñ)ðf×\u000bEGR\u0002±rÚäQ·fmpî\u0006þ\u0004\u001aTõÅÝ¨\u008e;\b\u0093ê\u000bï²\u008d\\\u0081¨¤\u001bq\u0017\u009c¥Î\u001b2\u0002Ú&.\u0013=\u0010\u0093R\u0084IþÝ¨\u009b\t©\u0086ÎI¡Þ\u001e\u0010$\u0082[±\u0097C<+åÈÚ½\u0084©\nï\u00103\u008b¶ò\u0000f½à\u0007Åñ\u0010Hßo@\u0010\u009esj/1´Ì3¸z\u0002!\u0011±ÄØ W±\u008aEp¼E'e)\u0097B\u0099Â&\u0083[\u007f\u000e\bÜÅ\u0088®Â\u009a¢÷ó\u008d\u008að";
      int var19 = "?yè`\u0004¼ÓxI;¥+j\u000fHx\u0010wÂÃL\u008aT\u0090À\u007f\u00901`\t\u0086þT\u0010k¾Æ\u0081\u007fþgzrè\u00035d¾\u0087l\u0010\u0018¬\u0099µù[ YV!!\u009a\bTÐã@xaÞÄ>!*õñ)ðf×\u000bEGR\u0002±rÚäQ·fmpî\u0006þ\u0004\u001aTõÅÝ¨\u008e;\b\u0093ê\u000bï²\u008d\\\u0081¨¤\u001bq\u0017\u009c¥Î\u001b2\u0002Ú&.\u0013=\u0010\u0093R\u0084IþÝ¨\u009b\t©\u0086ÎI¡Þ\u001e\u0010$\u0082[±\u0097C<+åÈÚ½\u0084©\nï\u00103\u008b¶ò\u0000f½à\u0007Åñ\u0010Hßo@\u0010\u009esj/1´Ì3¸z\u0002!\u0011±ÄØ W±\u008aEp¼E'e)\u0097B\u0099Â&\u0083[\u007f\u000e\bÜÅ\u0088®Â\u009a¢÷ó\u008d\u008að"
         .length();
      char var16 = 16;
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
                     e = new String[12];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "ö\u009emï¨\u0085\f®Ï%îÂp\ngÚõ\u00884ó\u0097\u0086\u0084ª\u0096ºöÑ\u0019\u009bë\u009c³\u0018\u0007Ù,RJ\u001a";
                     int var5 = "ö\u009emï¨\u0085\f®Ï%îÂp\ngÚõ\u00884ó\u0097\u0086\u0084ª\u0096ºöÑ\u0019\u009bë\u009c³\u0018\u0007Ù,RJ\u001a".length();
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
                                    g = var6;
                                    i = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ó(Gd-²? §f»(\u008c,Ü@";
                                 var5 = "Ó(Gd-²? §f»(\u008c,Ü@".length();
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

                  var17 = "ýÈ\u0081)0a7\u0010\"\u009eßßb=èÝ-ö\u000f÷\u0000é5\u0017ã\u0081\u0086(\u0013-\u001c\u0004 µKøÆ½G¸>÷Êm\u0090ò6d\"F·¯¤É¹ï\u0012ÀÆ\u0080KEûz/";
                  var19 = "ýÈ\u0081)0a7\u0010\"\u009eßßb=èÝ-ö\u000f÷\u0000é5\u0017ã\u0081\u0086(\u0013-\u001c\u0004 µKøÆ½G¸>÷Êm\u0090ò6d\"F·¯¤É¹ï\u0012ÀÆ\u0080KEûz/"
                     .length();
                  var16 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18393;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_5F6448", var10);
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
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_5F6448" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24235;
      if (i[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_5F6448", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_5F6448" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 12;
               case 2 -> 1;
               case 3 -> 13;
               case 4 -> 22;
               case 5 -> 50;
               case 6 -> 4;
               case 7 -> 7;
               case 8 -> 8;
               case 9 -> 47;
               case 10 -> 46;
               case 11 -> 56;
               case 12 -> 18;
               case 13 -> 19;
               case 14 -> 0;
               case 15 -> 5;
               case 16 -> 43;
               case 17 -> 58;
               case 18 -> 10;
               case 19 -> 52;
               case 20 -> 27;
               case 21 -> 55;
               case 22 -> 2;
               case 23 -> 25;
               case 24 -> 49;
               case 25 -> 61;
               case 26 -> 62;
               case 27 -> 3;
               case 28 -> 21;
               case 29 -> 26;
               case 30 -> 48;
               case 31 -> 34;
               case 32 -> 31;
               case 33 -> 16;
               case 34 -> 39;
               case 35 -> 51;
               case 36 -> 33;
               case 37 -> 59;
               case 38 -> 6;
               case 39 -> 57;
               case 40 -> 63;
               case 41 -> 20;
               case 42 -> 14;
               case 43 -> 30;
               case 44 -> 35;
               case 45 -> 54;
               case 46 -> 44;
               case 47 -> 9;
               case 48 -> 28;
               case 49 -> 23;
               case 50 -> 42;
               case 51 -> 29;
               case 52 -> 32;
               case 53 -> 15;
               case 54 -> 11;
               case 55 -> 53;
               case 56 -> 60;
               case 57 -> 38;
               case 58 -> 36;
               case 59 -> 37;
               case 60 -> 17;
               case 61 -> 41;
               case 62 -> 45;
               default -> 40;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "zAn&\u000f\u0003f[lz\u0015\u0017vX'k\u0012\u0004p\u001dzm\t\u0002|]n&.\u0013aG`f\u001a";
      k[1] = "2sN\r\u001bc9|_Bzm2w[\u0018";
      k[2] = "SG0m|4O]21f _^y b(Y[#mg,LYyЮ";
      k[3] = "<\u000f\u0004\u001aX\b<\u000f\u0013FT\u0007&D\u0013XT\u0012!5A\u0001\u0004";
      k[4] = "\nC\u0004_x0\u0016Y\u0006\u0003b$\u0006ZM\u0012e7\u0000\u001f\u0010\u0014~1\f_\u0004_O+\u0010\\0\u0014~1\f_\u0004";
      k[5] = "a\u001e)gB\u0004}\u0004+;X\u0010m\u0007`*\\\u0018k\u0002:gY\u001c~\u0000`¤";
      k[6] = "(O\u0016\u001a\u001e\u00014U\u0014F\u0004\u0015$V_W\u0000\u001d\"S\u0005\u001a\u0005\u00197Q_į";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = boolean.class;
      l[8] = "java/lang/Boolean";
      k[9] = "gk#d\u001fkld2+wkbk!";
      k[10] = float.class;
      l[10] = "java/lang/Float";
      k[11] = "(ZaaKO4@c=Q[$C(,US\"FraPW7D(ǟ";
      k[12] = "\u0014\\7\u0010\"ka|<\u001f3$\u001cd/\u0018:mt";
      k[13] = "4\u001c]K\u0017r?\u0013L\u0004pp*\u0018LOK";
      k[14] = int.class;
      l[14] = "java/lang/Integer";
      k[15] = "/\u001a}r&\n3\u0000\u007f.<\u001e#\u00034?;\r%Fi9 \u000b)\u0006}r\u001a\n-\n\u007f.\u0007\u001a4\u001cs23";
      k[16] = "+BKD?c MZ\u000bS`.OXD\u007f";
      k[17] = "tK)v!\u0017hQ+*;\u0003xR`;?\u000b~W:v:\u000fkU`ϱ";
      k[18] = "P\u0010^\rCq[\u001fOB>iH\u0018F\u000b";
      k[19] = "\u001fG=q\nb\u0003]?-\u0010v\u0013^t<\u0014~\u0015[.q\u0019g\u0019\u001b<:\u0019c\u0005G?q\u0015x\u0014@6:VZ\u001fQ/3\u001dT\u0011A?8\u0017e\t";
      k[20] = ". E#l?2:G\u007fv+\"9\fnq8$|Qhj>(<E#\\%.>Glp\u0019$&Vdp-";
      k[21] = "(,\u001d\u0019St46\u001fEI`$5TTMh\"0\u000e\u0019Ѿ";
      k[22] = "E[\u0001\u000e}9YA\u0003Rg-IBHC`>O\u0007\u0013Tf Y\u00075T}%DN3Tf Y";
      k[23] = "a\u0014\u0005\u001000}\u000e\u0007L*$m\rL].,k\b\u0016\u0010#5gH\u0004[#1{\u0014\u0007\u0010/*j\u0013\u000e[l\ba\u0002\u0017R'";
      k[24] = ")= \u0001#l\u0000\u0004<\u001b!0\u001a\u0010,\u0018j!\u001d\u0003*]7'\u0006\u0005&\u001d#l!\u0014;\u0007-,\u0015J";
      k[25] = "Q\u00163>\u000eEQ\u0016$b\u0002JK]$|\u0002_L,q#[";
      k[26] = ")X]<\u001ej)XJ`\u0012e3\u0013J~\u0012p4b\u001b!@;";
      k[27] = "E2O\u0015{>E2XIw1_yXWw$X\b\t\r.g";
      k[28] = "KCfwp#KCq+|,Q\bq5|9Vy k)r";
      k[29] = "\u00103\u0003\u0018).\u00103\u0014D%!\nx\u0014Z%4\r\tD\u0007t";
      k[30] = "{\f.l!y{\f90-vaG9.-cf6k{~\"";
      k[31] = ";\u0011uN6a;\u0011b\u0012:n!Zb\f:{&+3Vn";
      k[32] = "w%}=WJk?\u007faM^{<4pIV}9n=DOqy]\u007fJ]y;i";
      k[33] = "/\u001c\u0013^K\u000b/\u001c\u0004\u0002G\u00045W\u0004\u001cG\u00112&PD\u0010";
      k[34] = ".KBV\u0003w.KU\n\u000fx4\u0000U\u0014\u000fm3q\u0005A['dMZ\u0019\u001dm\u001f\u001c\u0002J";
      k[35] = "uD\u001358{uD\u0004i4to\u000f\u0004w4ah~T\"c'";
      k[36] = "3-3>;Q3-$b7^)f$|7K.\u0017u#o\u001c>$&c%go|w";
      k[37] = "aDxM\u0015zjKi\u0002vw\u007fM";
      k[38] = double.class;
      l[38] = "java/lang/Double";
      k[39] = ".#\u0003E\u0001Y0+\u0019\n\\X6'\u0014I\u0001\u007f00\u0010EB";
      k[40] = "+SA]K<+SV\u0001G31\u0018V\u001fG&6i\u0007G\u0015";
      k[41] = "DXYn73ZPC!j2\\\\Nb7\u0005AUCjz2AK\\";
      k[42] = "+\u0004KvQq5\fQ9\fp3\u0000\\zQG.\tQr\u001cp.\u0017";
      k[43] = "bX6,e\u0014|P,c\u0007\b{M";
      k[44] = "\u0013\u001d";
      k[45] = "\nK\u0005do\u001d\u0016Q\u00078u\t\u0006RL)q\u0001\u0000W\u0016d_";
      k[46] = "|q\u0003K\u0004>|q\u0014\u0017\b1f:\u0014\t\b$aKD\\\\n6w\u001b\u0004\u001a$M'NSY";
      k[47] = "2\u0012O3\u0019\u000b.\bMo\u0003\u001f>\u000b\u0006~\u0007\u00178\u000e\\3\n\u000e4NI~\b\u001b.\u0013Go\u0018P8\u000e\\t\u001f\u0007s)et\u0013\u00173%Fi\u0002\n$";
      k[48] = ">%\u000f\u00006]\"?\r\\,I2<FM(A49\u001c\u0000Ђ";
      k[49] = "{63<'-{6$`+\"a}$~+7f\ft+\u007f}";
      k[50] = ")=1?\u0019%5'3c\u00031%$xr\u00079#!\"?\n /a#e\u0002<5a9s\u00015%;%?;<'63c\">6:\"5)%/#2t\u0019";
      k[51] = "/D,:Wc3^.fMw#]ewI\u007f%X?:Df)\u0018.b@x4EewI\u007f%X?:Lx0C?:``%X?]Kf5B\u001f}F}";
      k[52] = "zo\u001f}\f|zo\b!\u0000s`$\b?\u0000fgUY`T%";
      k[53] = ".\u0019}^QQ.\u0019j\u0002]^4Rj\u001c]K3#?C\n";
      k[54] = "\u0017\u0017pRNY\t\u001fj\u001d)X\u0018\u0004gG\u000f^";
      k[55] = "e\u0006'tz\u0010e\u00060(v\u001f\u007fM06v\nx<bh!A";
      k[56] = "UO\u0019E!\u001bIU\u001b\u0019;\u000fYVP\b<\u001c_\u0013\u000b\u001f:\u0002I\u0013*\u0002>\u000bH";
      k[57] = "\b5\u0004%/o\u0014/\u0006y5{\u0004,Mh1s\u0002)\u0017%<j\u000ei\u0010r.n\u0002*MB\u000fu\u0013&\u0017b2t*&\rj:\u007f\u0015";
      k[58] = "\u001b\u0000\u0016hvW\u0007\u001a\u00144lC\u0017\u0019_%hK\u0011\u001c\u0005hmO\u0004\u001e_ǫ";
      k[59] = "5c\u0012\u0014\\\u001e)y\u0010HF\n9z[YB\u0002?\u007f\u0001\u0014O\u001b3?\u0000NG\u0007)?\u001aXD\u000e9e\u0006\u0014~\u0007;h\u0010Hg\u0005*d\u0001";
      k[60] = ",\u0014]r\u0004V0\u000e_.\u001eB \r\u0014?\u001aJ&\bNr\u0017S*Hh)\u0005K&\u0014r=\u0015H\u00026s";
      k[61] = "\\H\\<d\u0012@R^`~\u0006PQ\u0015qz\u000eVTO<\u007f\nCV\u0015Ȋ";
      k[62] = "\u001bXwb\u000e(\u0007Bu>\u0014<\u0017A>/\u00104\u0011Ddb\u001d-\u001d\u0004e8\u00151\u0007\u0004@ \u001d$\u0011XE8\u00151\u0007";
      k[63] = "c@H\u0013\u0014\b}HR\\y\u0012dQ_\u0000[\tfS";
      k[64] = "S?KQt\u0016M7Q\u001e<\u0016W=IY5\r\u0017\u0018H^9\u0017P1S";
      k[65] = "&.\u0006o}\u0005;;^M<\b#=";
      k[66] = "n\u0010ha\u001fnr\nj=\u0005zb\t!,\u0001rd\f{a\fkhL}*\u0003\u007fd\u0010!\u0006?~o\u0006j=\bi2&";
      k[67] = "~~\u001fp\u00115bd\u001d,\u000b!rgV=\u000f)tb\fp\u00020x\"\u001d(\u0006.e\u007fV,\u0006.ui\np&6tb\f\f\u0006.ui\nm'";
      k[68] = "v\"|V\u0012\u0006v\"k\n\u001e\tlik\u0014\u001e\u001ck\u0018<MGX";
      k[69] = "\u00184Ie!*\u0004.K9;>\u0014-\u0000(<-\u0012h[?:3\u0004hm$?0\u0005\u0013Z\"?,";
      k[70] = "Uy \u001f:[Wd.\u001bBB_}-B.p\u000b>r\u0015y'Jjp\\\"BXn(KB";
      k[71] = "8/&>8\u001a4,/f@\u00100,)8,\"`orb@Le<7#.\u0018!?7f@";
      k[72] = "\u001aX\u0007cf}C\u0002Qs\u0016Ȫ#PEmqq\u001cKBw-";
      k[73] = "\u0013{\u0011\u00145M\u0013z\r\u001cSU\u0004v\u0003\u0001?gP2X_SI\u0015m\u0000XlR\u00044Sf*L\u000ei]Y1]W:c\u001f/W\n4\\\u0004>\u000eY\n\u0019\u0017!B\u000fw\u0019\u0016=Ji";
      k[74] = "\u001990\u007f-!@cfo]Ŭ 9eo<+@*tp:";
      k[75] = "a\bha}\u001f5\\l3\u0007\u000bl_u=n\u0007UQu-ja6Hs?`^4F+k\u0007";
      k[76] = "\u0016DV\u001e\u0007\u000b\u0016EJ\u0016a\u0018\rX@\u00006OW\b\u001dl\u0018\n\u000bV\u001aS\u0003\u001bR\u0005";
      k[77] = "I\u0013\u001c]|/E\u0010\u0015\u0005\u0004%A\u0010\u0013[h\u0017\u0012UK\u0000\u0004y\u0016\u0015\u001eEe/EV\u001aA\u0004}C\u0015\u0014\u0001y?]R\u0013<";
      k[78] = "O\u007f(93BP\u007f+;S\u000fS]0y/sH'o~7\u001d\u000bdoyS";
      k[79] = "\u0005dbQ\u001f4\\>4Ao\u0092<l _\b8\u0003w'ET";
      k[80] = "9\u0005X\t`nj\u0005\t\u0001a\r|_SR!UiEC\\6\r1DAA&cnZW\tZ0p\\WVe2~\u0004\u00031";
      k[81] = "Z\b&\u0005J:\u001eC{\u000b\u0018\u0003\f^?(Cd\u0000i*\u001dOj\u0018OC\rNl\u0002R#\u001e_s\u00043$\u0014I9\u001bO&\tG=c";
      k[82] = "\u0016\u00079}\u0011\u0011K[ct,Ӊ&W6qMHFD'nK)\u001bF>qK\u0016\u0019Hf%,";
      k[83] = "`\u000f|I{cgT(\u00192\u001b6\b83#g#\u00044-6r2\u0006DO u6\u001c4\u001a+#5\u0014D";
      k[84] = "==\u0011e>Kii\u00157DK>i\u00159\u0003[W0\u00186+Rh2\u0016n\u007f5==\u0011e>Kii\u00157D";
      k[85] = "lb;Gu`ka&VJɇ\u0012!$\u000bt1{u0Pt\f-qw\tweye,\tJvcl9Q7vbp17";
      k[86] = "[yr\b(~X9n\u0007\u0013(@ov\u0007r%\\\t3Ro\u007fEkz\u0013cr'4z\f|$\u00186tT(C";
      k[87] = "\b<xMw,^o;IsM_glDb\u001a\f69\u0010\u000et\u000b\u007flYo\"X<h]";
      k[88] = "~\u0000\u000f>Hy=C\u000bwNHˁ<UuO' \u0003W{\u0017sG";
      k[89] = "\nuK\u0017\u0001o_~\u001eGa:\u0003oA\u0011\r\bW*\u0018Nab\u001eqN\u0011^`\u0010)\u001av";
      k[90] = "\u001ezZ\u0014- Jc\u000eH@\u000fbB\":\u0004I\u001ezZ\u0014- Jc\u000eH";
      k[91] = "w\r]AE6m\r\u0013[.γ\u0007\u0013\u0013\u001a\u0014kiR\u0018XP\r`\u001b\f\u0019Vqb\u0006\u0002\u001d.";
      k[92] = "\u001aYsfD\u001dC\u0003%v4ң#U%(RM\u0013EsbL";
      k[93] = "m;\u001c+_K5}\u001f7=\u001eb|C\"Q,5>\u0019|\u0001{kmS+W\u0000lp\u001au=\u001aeoB$]\ttpDE\u0002\u00143>\u001e,V\u0000h>#";
      k[94] = "Q\u000f\u0002z|\u0015\u0019Y\nyx,\b[HB\u007fV\t@TddE\fsUzePh\u000fC`wKW\rM8#,";
      k[95] = "F\u0001s\"*v\u0011K(t\u0017(A\u001d+t@\u007f\u001bL\u007f\u0018q7\u001cJr(&}G\u001c";
      k[96] = "r&fhkQ&beh.?.svvpS\u001c'2/*\u0004K'2ziC%svyi\u0006K";
      k[97] = "(\u00079y`\u001bpA:e\u0002N'@fpn|p\u0002</>+)\u0006ls`\u001a%Qo(\u0002";
      k[98] = "'NBLtQ`\u000e]Jq-x\u001aKRH\u0014\"\u000b\u0007L*]c\u0007\n.";
      k[99] = "o|]b]_|mBd<ZcjRdPh7.\n3\u0000?o|]b]_|mBd<";
      k[100] = "ne@\u0002%\\7?\u0016\u0012UҗWm\u0002\f2Phv\u0005\u0016n";
      k[101] = "$Y*\u0013%}z\u000f>\u0001Ex&\f4\u000b9o188\f9c-\f.p*y9\t*K%z\"\u001cUM*{,^(\u000f4<+c";
      k[102] = "ny\b\u001cY9n!WP]T8*OwX(>;RJY\u0011>!ZBR.W~\bHV:n:C\u0015XhW";
      k[103] = "\u001decp5\u001bZ%|v0gD5aTd\u0017X\\'bk\bCc%l3\\$";
      k[104] = ".(Uf$\u0015wr\u0003vTԔ\u0017$\u0003(2E'4Ub,";
      k[105] = "C\u0005hr\u0005MC\u0004tzc^X\u0019~l4\t\u0002I\"\u0000\u001aL^\u0017$?\u0001]\u0007D";
      k[106] = "K=Kw+m\u0015o\u001dcp\t\u001e.Ns\u0006n\u0002TFf#h\u00134Uw<nriWn#nMkY6w\tO$Ec+6M*\u001d7L8\b-Wp\"g\u0016;\u001f\fqf\u000b3\u001aq3xL4'";
      k[107] = "iUTHwil\u0015AD$\n\n)v(q;>\u0004\u0005Kt{+\bV";
      k[108] = "&\nA2\u0001mu\n\u0010:\u0000\u000ee\\ZgG\u000e\"^Xm\u0006s`@\u001fj;";
      k[109] = "\u007fQe\b,W&\u000b3\u0018\\ȟF\ta\u0017d\u0006%ZaFl\u0007";
      k[110] = "xE\"\td@-Nt\nl0$B0\u0006z\\\u0016\u0015vW%\u000bA\u0012#\u001fz\r<P=X}0";
      k[111] = "/M]P`n\u007f_J\u0004\u000b7\"QZ\bg\u0005\u007f\u0016\u0000W\u000b3%B[\u000ek 4]]oiipCX_1/s_:";
      k[112] = ";\b!BiD=\u0010`\u000b\u0018_%\u001c:W\u0018\u001a-]b\u0006qN9\u0006b;)_;\u0011 UvA-Y\\";
      k[113] = "u{xs\u007f+fjgu\u001e.ymwur\u001c-)/,/K%knbb%zux*\u001eznhgnp%p~/\u0012/1mak|p/{)\u0017st$upw`e;s\u0011";
      k[114] = "\u0017W;zk>N\rmj\u001bȸ.Wnjz4ND\u007fu|U\u0013Ffj|j\u0011H>>\u001b";
      k[115] = "{_D\u001dN\u0011x\rIUr\u001d,RI@5\rE\t[\u0011L^,]OJLc{_D\u001dN\u0011x\rIUr";
      k[116] = "]tHN\u001bx\u0000(\u0012G&˸muO\u0011V#\r<\\UA@";
      k[117] = "[rXOD\u0019\u000e1SJ\u001b|ŧL\n\u001eM\u0013\u0000)_]F\u0016_";
      k[118] = "/\u0007.'EM5\u0007`=.Ɩ_\bx*O\u0017?\u001bi5Ivb\u0019p*II`\u0017(~.";
      k[119] = "\u0001L\u0005cmhX\u0016Ss\u001dϷ8DGmzd\u0007_@w&";
      k[120] = "Y;f\":W\u001b<o~B^D8:.)I# `}>QMc#}95\u001a`\"\u007f WS!.rB";
      k[121] = "l[@A\b\u001a2\t\u0016US~?_C[\t~lXBU\u0016\u000e9S\u0014V\u001e~h]U]R\u0003*C\u0012Zo";
      k[122] = "0\u0002M)9v3BQ&\u0002\" \u001e5v>7p\u0010W?\u007f;}r\b?`$+M\n18pL";
      k[123] = "AP{\f$,\u0018\n-\u001cTѪxM4\u000b2|ENt\u0017=G";
      k[124] = "\\,GI\u0006'\u0005v\u0011Yv%ew\u001dLI<\u0005}\t\f\u001fL_(\u0002\t\u0006,U<B_v";
      k[125] = "\u0002b'\u001aA<\u0000\u007f)\u001e9%\bf*GU\u0017\\%u\u0010\u0001@\\\"&^E.\bf%^\u0000@";
      k[126] = "+%coj\u0003r\u007f5\u007f\u001aϷ\u0012-!a}\u000f-6&{!";
      k[127] = "\u001am\u001e\u0004\u001e.B+\u001d\u0018|{\u0015*A\r\u0010IBh\u001bSA\u001eE&C\u0005\u001b!G(\u001bQ|";
      k[128] = "Iw$\u0004K\u0019\u0019e3P @Dk#\\Lr\u0013-x\u0007\u001f%H},ZAE[l3\\ \u0018Yu,\\\u001f\u001aW-x;";
      k[129] = "\u0018{C#\u007fOMp\u0015 w?D|Q,aSv+\u0017}>\u000e!,B5a\u0002\\n\\rf?";
      k[130] = "\u0012t\u000308TJ2\u0000,Z\u0001\u001d3\\963Jq\u0006gjd\u0014\"L00\u001f\u0013?\u0005nZ\u0005\u001a ]?:\u0016\u000b?[^>\u0002\u001a.\\nk\tO~<";
      k[131] = ")*5r8\u0015z(3{DUG9un.\u001cw5pw*y+o*a!I'j3eD";
      k[132] = "*as/kmgyt-\u0011ɛ\u0016!$$v)kc:cq\u0014";
      k[133] = "?xa)_9z}m\"\u001eEi*,\u001a\u0005={;Pb^t~#i*\b|}'P";
      k[134] = "z8=~(B&f:?#\"&m=$~N\u0014:p~$\"~o8#$_<q\u007f$\u0019";
      k[135] = "^9W\",\u0013[3]?ic\u001b(Q8j\u001b\u000e(U8z\u0012gk\t0q\\\u0004nI%}\u000fgcB'a\u001f\t<\\1)c^cV>.\u0000[#C2}c";
      k[136] = "r`\u001f\"\u001f++:I2o˥K`J2\u000e!+s[-\b";
      k[137] = "O7\nUC<Jw\u001fY\u0010_=W-s|fGh\u0004\n\u001fc\u0007}\bY";
      k[138] = "\u000f3+P*_\u00030\"\bRU\u00070$V>gPpy\bo0\u000b&+P3P\u001874VR";
      k[139] = "\u001e\u001a1iW|@Hg}\f\u0018J\u00151\u0012\rw^\u0014`oOi\u0019\u0013]";
      k[140] = "Z\u0016\u001c\b\u00009I\u0007\u0003\u000ea4B\u0001\u001a\r\u001aY\u0002@\u000fU\u0003;K\u0001\u0003XadK\u001e\u001c\u000e^fEFHi";
      k[141] = "i\u001fc\u001d\u001b :FuH'51DlA`%X\u0011kUW76NuC\u001fKi\u001fc\u001d\u001b :FuH'";
      k[142] = "&a*\u007fb?\u007f;|o\u0012ύ\u001fa\u007fos5\u007frnpu";
      k[143] = "w:0.~\u0013d}uOo\u001d`\u0018&+}\u001d\u001c\u007fs3<\u0012~62?1p";
      k[144] = "\u000eu@[~[LrI\u0007\u0006U\u0015i\u0004[`R\b\u0012\u0002]>X\fp@Z7\u0004t";
      k[145] = "nM\u000027e<\u0013\u0003=\f1l\u001d\u0000![f2N]M5gqJU-i9v\u000b^";
      k[146] = "LUG\u0005iJ\u001e\u000bD\nR\u001eN\u0005G\u0016\u0005I\u0011X\u001cz2\u0010HWHFb\u0002_\u0003";
      k[147] = "\u0013!\u0010=^\u007f\u0010a\f2e#\u0013<\u00122\u0019%\u0015QQb\u001c S-\u0016\"\u0003&VQ";
      k[148] = "1oSG%\u0015=lZ\u001f]\u001f9l\\A1-k+\u0005\u0016lz.aNT;\u0007.`R\\]";
      k[149] = "V5\u000b.AyP-Jg0vK;\u0011-0aS;\u0015i\u000fzBbFWIdH?HhRu\u0011lv";
      k[150] = "\u0014~CM-o\u0013%\u0017\u001dd\u0017By\u0007(qqAy\u0001\u001ff\u0017\u0014}\u0017\t{sJ/A\u001d \u0017";
      k[151] = "%\u001e\u0011\"E?%\u001f\r*#,>\u0002\u0007<t{dRYPZ>8\f]oA/a_";
      k[152] = "Q\u0004\t0H\u0015Q\u0005\u00158.\rF\t\u001b%B?\u0012MA{.\u0011W\u0012\u0018|\u0011\nFKKBT\u0019Y\u0007\u001d?T\u0018E\u000f{";
      k[153] = "\u00135h-\u0013\u0014\u000110:s\u001f\n318$HPeoT\u000b\u001aV'51\u0019\u001e\u000e0";
      k[154] = "B#iIi\u0002\u001by?Y\u0019\u0002{yiRc\u0015C!kX&";
      k[155] = "# l/;\u001a `p \u0000\\#*y e'%7,(xEg0%t\u0000";
      k[156] = "7f4\u001e>%t%0W8\u0014ʦZj\u0019</kk)Z8fm";
      k[157] = "H\f\u0004<\u001b`\fGY2IY\fO\r<\t4+P\u001d<\t8\u0016Qa4\u001f6\u0010V\u0001'\u000e)\u00167\\:\f>LJ\u001e$K9q";
      k[158] = ">\u0005\fwzHs\u001d\u000bu\u0000Ⱦ\u0002IN|pMl\u0016Pj813\u0002Mu|_l\u001c[=\u0000\fm\u0001S8}NsFT\u0005";
      k[159] = " <0,?\u0013 =,$Y\u000b71\"959cu{oY\u0014+?08$\u0014*#8^#\u001f(?$##\u001e47B";
      k[160] = "8or\"B\u0007;=\u007fj~\u001bbakn \u001cb{o\u0012A\u001a:8?{\u0015\u000ea8\u0002";
      k[161] = "^lI\u0012\u0004|WbJ\u0016ciA\u007fj\u0017\u001b{P\u0003Y\u0018\u000eaC:\u0015N\u000ee,";
      k[162] = ">8]\tG\u0017lf^\u0006|C<h]\u001a+\u0014b?\u0005v\u0019R2dA\u0019\u0015Q;<";
      k[163] = ")\u0004dO)\u0012/\u001c%\u0006X\u001a:\u0016\u0019O$\u00143S&T5M`m`J?\u0010nR{[fCP";
      k[164] = "\u0019P\u0006\u0004(lJ\t\u0010Q\u0014fN\u0013*\\pzEoEOmwT\u0001\u001aQ{?(";
      k[165] = "_*\"3r+\\j><IwX\u0017?-5g#g*7&q\u001ce$or\u0016";
      k[166] = "5YRoi5xAUm\u0013Α\t\u0019\u0005dtqt[\u001b#sL";
      k[167] = "(F,L\u0019\u0002|_x\u0010t\u0006jYxO\u000fk*\u0018m\u0017\u0016\tcYa\u001atVcF~LKTm\u001e*+";
      k[168] = "[%+~@;I!si 0B#rkwg\u0018u-\u0007X5\u001e7vbJ1F ";
      k[169] = "\u000b\u000f\u0017=(\u001dGY\u00179GJ\u001e\u001c\u00053=Hy[\n8(CFY\u0004`|$\u000b\u000f\u0017=(\u001dGY\u00179G";
      k[170] = "e0d\u0018Hh0so\u001d\u0017\rԇ\u000e2\u0007Hb;10\t\u00106\\";
      k[171] = "U\u001eJi\u0006e\fD\u001cyvϗl\u0003\u0005n\u00105Q\u0000Er\u001f";
      k[172] = "FgT\u0001a\u0019\\g\u001a\u001b\nҕ6h\u0002\fkCV{\u0013\u0013m\"\u000f1\u0004\u001dvL[u\u0007\u001d3\"Lx\u001a\u0011l_Ly\u0006\u0019\n";
      k[173] = "pe,8F\u0000-9v1{ǅ@dx>\u0018\u0005x9$d\u0011";
      k[174] = "6r/\u001e\u001d\u000132:\u0012Nb`.=$m(\u000fr;\u0007R\u001ea-%\u0011\u001ab";
      k[175] = "`-=0\u001d%pw*`\u007f\u0011\u000b|hk\u0015);pmr\u0011Lg*7d\u001a|k/.`\u007f";
      k[176] = "\u00042J})R]h\u001cmYȦ=b\u000f{)ES=\u0011ma9@#M:>C\r2I~Y";
      k[177] = "\r\u0005Wh&TQ[P)-4QPW2pXc\u0007\u001aj-4UWD3vTFF[5\u0017\r\fQU.yYHRUk\u0017\tD_D5(\u000bJ\u0007\u0010R";
      k[178] = "gU+1xRkV\"i\u0000XoV$7lj8\u0011\u007fi0={V#3>\u0002`Gz`\u0000";
      k[179] = "\u0001R<e\u0006%\u001bVzva%\u001e@`c6r@\u00109>a5\u0000\u0015nh\u000f/\u0004S}";
      k[180] = "`\"=o\u0005C`p+}4%K\u0017\u0002H4\u0016c6-5\r\u00161 ?";
      k[181] = "}\r]|\u00109)\u0014\t }\u001a\u000f5!G:\u0016\u000bo[y@7+\u0006\u000f`\u0014k";
      k[182] = "\u0019\u0005Q\u001d9,@_\u0007\rIձ \t\u0007S/|\u0010\u0019Q\u00191";
      k[183] = "J\"!e\u00011F!(=y;B!.c\u0015\t\u0014cr9E^\u00102r:D7D&):y";
      k[184] = "a\u001dv\u0017\u0006*h\u00127\nyƠ\f]<\u001a\u0016|3_2BB";
      k[185] = "q92d)ih.*wJnh5$m'Dg/(s.fr&\u001do'pP&(r-u\u000et,2t2g 8it\u000f1$\u007f0wfe0$0Ju\u007f91h7u~%9\u000e";
      k[186] = "vj0C>\u0003tw>GF\u001a|n=\u001e*((-bFy\u007fpx2\u0018'\u001fci-\u001eF";
      k[187] = " ^tX}Wy\u0004\"H\rô\u0019R\"\u0016k\u0007)Bt\\u";
      k[188] = "u\u0017V;aB1\u001c\u001e&))'@\u000b9qS-A\u0001A!\u0019!\\\u0010=\u007fS-_\u0004A!\u0019t]\u0017*e\u0012<@_A";
      k[189] = "\u0001k\u0005A'\u000f_9SU|kCo\u0015~!\rU]\bV<\u000b8=\u0006\u0006~VQi\u0012]~k\u0005m\u0010]}\u0016GsWZ@";
      k[190] = "\u0000VX.\u0001\u0017\u0017\b\u001b{a\u001b\u000ef\u0004y\u0005\u0001^\\V'\u0006\u000e";
      k[191] = "\u0018\u0002L:Q&\u001bBP5j`\u0003\bH\\S+\\\bM7\u0017 \u0014\u0015\u0005\\Wt\u001d\u0015\t!\u0015jZ\u00124";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(115126846536141L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(115126846536141L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(115126846536141L, 0L);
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
         if (var8 != 'H' && var8 != 'd' && var8 != 196 && var8 != 220) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 253) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_5F6448" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
