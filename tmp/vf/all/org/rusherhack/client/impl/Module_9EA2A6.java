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
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_9334;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_7F95E1;
import org.rusherhack.client.impl.events.game.C_F85F1A;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_9EA2A6 extends ToggleableModule {
   private final NumberSetting<Integer> Բ;
   private final NumberSetting<Integer> ζ;
   private final BooleanSetting ȑ;
   private final BooleanSetting Ʒ;
   private final BooleanSetting Ֆ;
   private final BooleanSetting Ռ;
   public static Module_9EA2A6 č;
   private int Ҍ;
   private final BooleanSetting Ӿ;
   private class_1268 ī;
   private final BooleanSetting շ;
   public boolean Ն;
   private final BooleanSetting ր;
   private final BooleanSetting Μ;
   private final BooleanSetting զ;
   private final BooleanSetting Ү;
   private final EnumSetting<Enum_630B36> Ҳ;
   private int Ƕ;
   private static int Q;
   private static final long a = C_D10D50.a(587477835925064419L, 9072143441564099579L, MethodHandles.lookup().lookupClass()).a(155700277052475L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[216];
   private static final String[] k = new String[216];

   private boolean Ϻ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 24643902756811
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -4333439351656408062
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 014: aload 1
      // 015: ldc2_w -4333355613031618832
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 01e: astore 0
      // 01f: istore 4
      // 021: aload 5
      // 023: ldc2_w -4334620324134582606
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/client/impl/Module_9EA2A6.Ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 02c: ldc2_w -4338100492388316268
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 035: checkcast java/lang/Boolean
      // 038: ldc2_w -4324744315872361098
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 041: iload 4
      // 043: ifeq 120
      // 046: ifeq 108
      // 049: goto 059
      // 04c: ldc2_w -4339034131048331348
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: aload 0
      // 05a: ldc2_w -4338718053270935376
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getstatic net/minecraft/class_1802.field_8103 Lnet/minecraft/class_1792;
      // 063: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 066: iload 4
      // 068: ifeq 120
      // 06b: goto 07b
      // 06e: ldc2_w -4339034131048331348
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: ifeq 108
      // 07e: goto 08e
      // 081: ldc2_w -4339034131048331348
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: ldc2_w -4334523299207515235
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 097: ldc2_w -4340374024725767929
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a0: ldc2_w -4333006185314442289
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual net/minecraft/class_1309.method_6026 ()Ljava/util/Collection;
      // 0a9: ldc2_w -4333289070676107007
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 0b4: astore 6
      // 0b6: aload 6
      // 0b8: ldc2_w -4327230240303706979
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c3: ifeq 108
      // 0c6: aload 6
      // 0c8: ldc2_w -4327680421558587801
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d3: checkcast net/minecraft/class_1293
      // 0d6: dup
      // 0d7: astore 7
      // 0d9: ldc2_w -4337645675509501386
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual net/minecraft/class_1293.method_5579 ()Lnet/minecraft/class_6880;
      // 0e2: ldc2_w -4340522032319048237
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 0ed: checkcast net/minecraft/class_1291
      // 0f0: ldc2_w -4326306685246489045
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokevirtual net/minecraft/class_1291.method_5573 ()Z
      // 0f9: ifne 0b6
      // 0fc: bipush 3
      // 0fd: bipush 5
      // 0fe: iand
      // 0ff: dup
      // 100: dup
      // 101: pop2
      // 102: iload 4
      // 104: ifeq 0f9
      // 107: ireturn
      // 108: aload 1
      // 109: ldc2_w -4340112321418092700
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: getstatic net/minecraft/class_9334.field_53964 Lnet/minecraft/class_9331;
      // 112: ldc2_w -4326792684906675722
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_9331
      // 11b: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 120: iload 4
      // 122: ifeq 1f3
      // 125: ifeq 1df
      // 128: goto 138
      // 12b: ldc2_w -4339034131048331348
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: checkcast net/minecraft/class_151
      // 134: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 137: athrow
      // 138: aload 1
      // 139: ldc2_w -4327816997320215108
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic net/minecraft/class_9334.field_50075 Lnet/minecraft/class_9331;
      // 142: ldc2_w -4326792684906675722
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_9331
      // 14b: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 150: iload 4
      // 152: ifeq 1f3
      // 155: goto 165
      // 158: ldc2_w -4339034131048331348
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: ifeq 1df
      // 168: goto 178
      // 16b: ldc2_w -4339034131048331348
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: checkcast net/minecraft/class_151
      // 174: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 177: athrow
      // 178: ldc2_w -4334523299207515235
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 181: ldc2_w -4340374024725767929
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 18a: aload 1
      // 18b: ldc2_w -4327816997320215108
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getstatic net/minecraft/class_9334.field_50075 Lnet/minecraft/class_9331;
      // 194: ldc2_w -4338201297358265953
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_9331
      // 19d: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 1a2: checkcast net/minecraft/class_4174
      // 1a5: ldc2_w -4334670557395029853
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: invokevirtual net/minecraft/class_4174.comp_2493 ()Z
      // 1ae: ldc2_w -4339759354705726966
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: invokevirtual net/minecraft/class_1657.method_7332 (Z)Z
      // 1b7: iload 4
      // 1b9: ifeq 214
      // 1bc: goto 1cc
      // 1bf: ldc2_w -4339034131048331348
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast net/minecraft/class_151
      // 1c8: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cb: athrow
      // 1cc: ifne 1f4
      // 1cf: goto 1df
      // 1d2: ldc2_w -4339034131048331348
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast net/minecraft/class_151
      // 1db: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1de: athrow
      // 1df: bipush 0
      // 1e0: bipush 1
      // 1e1: dup
      // 1e2: pop2
      // 1e3: goto 1f3
      // 1e6: ldc2_w -4339034131048331348
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: checkcast net/minecraft/class_151
      // 1ef: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f2: athrow
      // 1f3: ireturn
      // 1f4: aload 5
      // 1f6: iload 4
      // 1f8: ifeq 2bc
      // 1fb: ldc2_w -4324668563558606861
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 204: goto 214
      // 207: ldc2_w -4339034131048331348
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: ifeq 2a8
      // 217: aload 5
      // 219: ldc2_w -4324009899735632446
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getfield org/rusherhack/client/impl/Module_9EA2A6.ր Lorg/rusherhack/core/setting/BooleanSetting;
      // 222: ldc2_w -4338100492388316268
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22b: checkcast java/lang/Boolean
      // 22e: iload 4
      // 230: ifeq 2bc
      // 233: goto 243
      // 236: ldc2_w -4339034131048331348
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: checkcast net/minecraft/class_151
      // 23f: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 242: athrow
      // 243: ldc2_w -4324744315872361098
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 24c: ifeq 2a8
      // 24f: goto 25f
      // 252: ldc2_w -4339034131048331348
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: checkcast net/minecraft/class_151
      // 25b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25e: athrow
      // 25f: aload 5
      // 261: ldc2_w -4325608338054726631
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: getfield org/rusherhack/client/impl/Module_9EA2A6.ζ Lorg/rusherhack/core/setting/NumberSetting;
      // 26a: ldc2_w -4338100492388316268
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 273: checkcast java/lang/Integer
      // 276: ldc2_w -4340785498783534463
      // 279: lload 2
      // 27a: pop2
      // 27b: pop2
      // 27c: invokevirtual java/lang/Integer.intValue ()I
      // 27f: sipush 10707
      // 282: ldc2_w 894924256996004181
      // 285: lload 2
      // 286: lxor
      // 287: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: bipush 1
      // 28d: dup
      // 28e: pop2
      // 28f: ldc2_w -4326849698096611952
      // 292: lload 2
      // 293: pop2
      // 294: pop2
      // 295: invokestatic java/lang/Math.max (II)I
      // 298: goto 2c8
      // 29b: ldc2_w -4339034131048331348
      // 29e: lload 2
      // 29f: pop2
      // 2a0: pop2
      // 2a1: checkcast net/minecraft/class_151
      // 2a4: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a7: athrow
      // 2a8: aload 5
      // 2aa: ldc2_w -4325608338054726631
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: getfield org/rusherhack/client/impl/Module_9EA2A6.ζ Lorg/rusherhack/core/setting/NumberSetting;
      // 2b3: ldc2_w -4338100492388316268
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2bc: checkcast java/lang/Integer
      // 2bf: ldc2_w -4340785498783534463
      // 2c2: lload 2
      // 2c3: pop2
      // 2c4: pop2
      // 2c5: invokevirtual java/lang/Integer.intValue ()I
      // 2c8: istore 6
      // 2ca: aload 5
      // 2cc: ldc2_w -4324668563558606861
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 2d5: iload 4
      // 2d7: ifeq 375
      // 2da: ifeq 355
      // 2dd: goto 2ed
      // 2e0: ldc2_w -4339034131048331348
      // 2e3: lload 2
      // 2e4: pop2
      // 2e5: pop2
      // 2e6: checkcast net/minecraft/class_151
      // 2e9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ec: athrow
      // 2ed: aload 5
      // 2ef: ldc2_w -4324009899735632446
      // 2f2: lload 2
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: getfield org/rusherhack/client/impl/Module_9EA2A6.ր Lorg/rusherhack/core/setting/BooleanSetting;
      // 2f8: ldc2_w -4338100492388316268
      // 2fb: lload 2
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 301: checkcast java/lang/Boolean
      // 304: ldc2_w -4324744315872361098
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 30d: iload 4
      // 30f: ifeq 375
      // 312: goto 322
      // 315: ldc2_w -4339034131048331348
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: checkcast net/minecraft/class_151
      // 31e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 321: athrow
      // 322: ifeq 355
      // 325: goto 335
      // 328: ldc2_w -4339034131048331348
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: checkcast net/minecraft/class_151
      // 331: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 334: athrow
      // 335: sipush 10707
      // 338: ldc2_w 894924256996004181
      // 33b: lload 2
      // 33c: lxor
      // 33d: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: bipush 1
      // 343: dup
      // 344: pop2
      // 345: goto 38e
      // 348: ldc2_w -4339034131048331348
      // 34b: lload 2
      // 34c: pop2
      // 34d: pop2
      // 34e: checkcast net/minecraft/class_151
      // 351: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 354: athrow
      // 355: aload 5
      // 357: ldc2_w -4324811628963104662
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: getfield org/rusherhack/client/impl/Module_9EA2A6.Բ Lorg/rusherhack/core/setting/NumberSetting;
      // 360: ldc2_w -4338100492388316268
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 369: checkcast java/lang/Integer
      // 36c: ldc2_w -4340785498783534463
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: invokevirtual java/lang/Integer.intValue ()I
      // 375: sipush 10707
      // 378: ldc2_w 894924256996004181
      // 37b: lload 2
      // 37c: lxor
      // 37d: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: bipush 1
      // 383: dup
      // 384: pop2
      // 385: ldc2_w -4326533444897655390
      // 388: lload 2
      // 389: pop2
      // 38a: pop2
      // 38b: invokestatic java/lang/Math.min (II)I
      // 38e: istore 7
      // 390: aload 0
      // 391: ldc2_w -4327137730277198932
      // 394: lload 2
      // 395: pop2
      // 396: pop2
      // 397: getstatic net/minecraft/class_1802.field_8463 Lnet/minecraft/class_1792;
      // 39a: iload 4
      // 39c: ifeq 413
      // 39f: if_acmpeq 3e4
      // 3a2: goto 3b2
      // 3a5: ldc2_w -4339034131048331348
      // 3a8: lload 2
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: checkcast net/minecraft/class_151
      // 3ae: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b1: athrow
      // 3b2: aload 0
      // 3b3: iload 4
      // 3b5: ifeq 6db
      // 3b8: goto 3c8
      // 3bb: ldc2_w -4339034131048331348
      // 3be: lload 2
      // 3bf: pop2
      // 3c0: pop2
      // 3c1: checkcast net/minecraft/class_151
      // 3c4: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c7: athrow
      // 3c8: ldc2_w -4325841960496689156
      // 3cb: lload 2
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: getstatic net/minecraft/class_1802.field_8367 Lnet/minecraft/class_1792;
      // 3d1: if_acmpne 6c7
      // 3d4: goto 3e4
      // 3d7: ldc2_w -4339034131048331348
      // 3da: lload 2
      // 3db: pop2
      // 3dc: pop2
      // 3dd: checkcast net/minecraft/class_151
      // 3e0: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e3: athrow
      // 3e4: aload 0
      // 3e5: iload 4
      // 3e7: ifeq 560
      // 3ea: goto 3fa
      // 3ed: ldc2_w -4339034131048331348
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: checkcast net/minecraft/class_151
      // 3f6: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f9: athrow
      // 3fa: ldc2_w -4325841960496689156
      // 3fd: lload 2
      // 3fe: pop2
      // 3ff: pop2
      // 400: getstatic net/minecraft/class_1802.field_8367 Lnet/minecraft/class_1792;
      // 403: goto 413
      // 406: ldc2_w -4339034131048331348
      // 409: lload 2
      // 40a: pop2
      // 40b: pop2
      // 40c: checkcast net/minecraft/class_151
      // 40f: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 412: athrow
      // 413: if_acmpne 54c
      // 416: aload 5
      // 418: ldc2_w -4341293580444690675
      // 41b: lload 2
      // 41c: pop2
      // 41d: pop2
      // 41e: getfield org/rusherhack/client/impl/Module_9EA2A6.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 421: ldc2_w -4338100492388316268
      // 424: lload 2
      // 425: pop2
      // 426: pop2
      // 427: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 42a: checkcast java/lang/Boolean
      // 42d: iload 4
      // 42f: ifeq 560
      // 432: goto 442
      // 435: ldc2_w -4339034131048331348
      // 438: lload 2
      // 439: pop2
      // 43a: pop2
      // 43b: checkcast net/minecraft/class_151
      // 43e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 441: athrow
      // 442: ldc2_w -4324744315872361098
      // 445: lload 2
      // 446: pop2
      // 447: pop2
      // 448: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 44b: ifeq 54c
      // 44e: goto 45e
      // 451: ldc2_w -4339034131048331348
      // 454: lload 2
      // 455: pop2
      // 456: pop2
      // 457: checkcast net/minecraft/class_151
      // 45a: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45d: athrow
      // 45e: aload 5
      // 460: ldc2_w -4326580663544516843
      // 463: lload 2
      // 464: pop2
      // 465: pop2
      // 466: getfield org/rusherhack/client/impl/Module_9EA2A6.շ Lorg/rusherhack/core/setting/BooleanSetting;
      // 469: ldc2_w -4338100492388316268
      // 46c: lload 2
      // 46d: pop2
      // 46e: pop2
      // 46f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 472: checkcast java/lang/Boolean
      // 475: iload 4
      // 477: ifeq 560
      // 47a: goto 48a
      // 47d: ldc2_w -4339034131048331348
      // 480: lload 2
      // 481: pop2
      // 482: pop2
      // 483: checkcast net/minecraft/class_151
      // 486: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 489: athrow
      // 48a: ldc2_w -4324744315872361098
      // 48d: lload 2
      // 48e: pop2
      // 48f: pop2
      // 490: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 493: ifeq 54c
      // 496: goto 4a6
      // 499: ldc2_w -4339034131048331348
      // 49c: lload 2
      // 49d: pop2
      // 49e: pop2
      // 49f: checkcast net/minecraft/class_151
      // 4a2: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a5: athrow
      // 4a6: ldc2_w -4334523299207515235
      // 4a9: lload 2
      // 4aa: pop2
      // 4ab: pop2
      // 4ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4af: ldc2_w -4340374024725767929
      // 4b2: lload 2
      // 4b3: pop2
      // 4b4: pop2
      // 4b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4b8: iload 4
      // 4ba: ifeq 560
      // 4bd: goto 4cd
      // 4c0: ldc2_w -4339034131048331348
      // 4c3: lload 2
      // 4c4: pop2
      // 4c5: pop2
      // 4c6: checkcast net/minecraft/class_151
      // 4c9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4cc: athrow
      // 4cd: ldc2_w -4332953766331981467
      // 4d0: lload 2
      // 4d1: pop2
      // 4d2: pop2
      // 4d3: invokevirtual net/minecraft/class_1297.method_5809 ()Z
      // 4d6: ifeq 54c
      // 4d9: goto 4e9
      // 4dc: ldc2_w -4339034131048331348
      // 4df: lload 2
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast net/minecraft/class_151
      // 4e5: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e8: athrow
      // 4e9: ldc2_w -4334523299207515235
      // 4ec: lload 2
      // 4ed: pop2
      // 4ee: pop2
      // 4ef: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4f2: ldc2_w -4340374024725767929
      // 4f5: lload 2
      // 4f6: pop2
      // 4f7: pop2
      // 4f8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4fb: iload 4
      // 4fd: ifeq 560
      // 500: goto 510
      // 503: ldc2_w -4339034131048331348
      // 506: lload 2
      // 507: pop2
      // 508: pop2
      // 509: checkcast net/minecraft/class_151
      // 50c: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50f: athrow
      // 510: ldc2_w -4332796031186584062
      // 513: lload 2
      // 514: pop2
      // 515: pop2
      // 516: getstatic net/minecraft/class_1294.field_5918 Lnet/minecraft/class_6880;
      // 519: ldc2_w -4326041882641843974
      // 51c: lload 2
      // 51d: pop2
      // 51e: pop2
      // 51f: checkcast net/minecraft/class_6880
      // 522: invokevirtual net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 525: ifne 54c
      // 528: goto 538
      // 52b: ldc2_w -4339034131048331348
      // 52e: lload 2
      // 52f: pop2
      // 530: pop2
      // 531: checkcast net/minecraft/class_151
      // 534: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 537: athrow
      // 538: bipush 3
      // 539: bipush 5
      // 53a: iand
      // 53b: dup
      // 53c: dup
      // 53d: pop2
      // 53e: ireturn
      // 53f: ldc2_w -4339034131048331348
      // 542: lload 2
      // 543: pop2
      // 544: pop2
      // 545: checkcast net/minecraft/class_151
      // 548: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54b: athrow
      // 54c: aload 5
      // 54e: ldc2_w -4337723709172911391
      // 551: lload 2
      // 552: pop2
      // 553: pop2
      // 554: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 557: ldc2_w -4338100492388316268
      // 55a: lload 2
      // 55b: pop2
      // 55c: pop2
      // 55d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 560: ldc2_w -4338043376135687004
      // 563: lload 2
      // 564: pop2
      // 565: pop2
      // 566: getstatic org/rusherhack/client/impl/Enum_630B36.HEALTH Lorg/rusherhack/client/impl/Enum_630B36;
      // 569: iload 4
      // 56b: ifeq 648
      // 56e: if_acmpeq 62b
      // 571: goto 581
      // 574: ldc2_w -4339034131048331348
      // 577: lload 2
      // 578: pop2
      // 579: pop2
      // 57a: checkcast net/minecraft/class_151
      // 57d: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 580: athrow
      // 581: aload 5
      // 583: ldc2_w -4341293580444690675
      // 586: lload 2
      // 587: pop2
      // 588: pop2
      // 589: getfield org/rusherhack/client/impl/Module_9EA2A6.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 58c: ldc2_w -4338100492388316268
      // 58f: lload 2
      // 590: pop2
      // 591: pop2
      // 592: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 595: checkcast java/lang/Boolean
      // 598: iload 4
      // 59a: ifeq 63f
      // 59d: goto 5ad
      // 5a0: ldc2_w -4339034131048331348
      // 5a3: lload 2
      // 5a4: pop2
      // 5a5: pop2
      // 5a6: checkcast net/minecraft/class_151
      // 5a9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5ac: athrow
      // 5ad: ldc2_w -4324744315872361098
      // 5b0: lload 2
      // 5b1: pop2
      // 5b2: pop2
      // 5b3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5b6: ifeq 62b
      // 5b9: goto 5c9
      // 5bc: ldc2_w -4339034131048331348
      // 5bf: lload 2
      // 5c0: pop2
      // 5c1: pop2
      // 5c2: checkcast net/minecraft/class_151
      // 5c5: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c8: athrow
      // 5c9: ldc2_w -4334523299207515235
      // 5cc: lload 2
      // 5cd: pop2
      // 5ce: pop2
      // 5cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5d2: ldc2_w -4340374024725767929
      // 5d5: lload 2
      // 5d6: pop2
      // 5d7: pop2
      // 5d8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5db: ldc2_w -4327365347294004314
      // 5de: lload 2
      // 5df: pop2
      // 5e0: pop2
      // 5e1: invokevirtual net/minecraft/class_1657.method_7344 ()Lnet/minecraft/class_1702;
      // 5e4: iload 4
      // 5e6: ifeq 63f
      // 5e9: goto 5f9
      // 5ec: ldc2_w -4339034131048331348
      // 5ef: lload 2
      // 5f0: pop2
      // 5f1: pop2
      // 5f2: checkcast net/minecraft/class_151
      // 5f5: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f8: athrow
      // 5f9: ldc2_w -4339292160532453812
      // 5fc: lload 2
      // 5fd: pop2
      // 5fe: pop2
      // 5ff: invokevirtual net/minecraft/class_1702.method_7586 ()I
      // 602: iload 7
      // 604: if_icmpgt 62b
      // 607: goto 617
      // 60a: ldc2_w -4339034131048331348
      // 60d: lload 2
      // 60e: pop2
      // 60f: pop2
      // 610: checkcast net/minecraft/class_151
      // 613: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 616: athrow
      // 617: bipush 3
      // 618: bipush 1
      // 619: ishr
      // 61a: dup
      // 61b: dup
      // 61c: pop2
      // 61d: ireturn
      // 61e: ldc2_w -4339034131048331348
      // 621: lload 2
      // 622: pop2
      // 623: pop2
      // 624: checkcast net/minecraft/class_151
      // 627: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62a: athrow
      // 62b: aload 5
      // 62d: ldc2_w -4337723709172911391
      // 630: lload 2
      // 631: pop2
      // 632: pop2
      // 633: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 636: ldc2_w -4338100492388316268
      // 639: lload 2
      // 63a: pop2
      // 63b: pop2
      // 63c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 63f: ldc2_w -4337590880152092269
      // 642: lload 2
      // 643: pop2
      // 644: pop2
      // 645: getstatic org/rusherhack/client/impl/Enum_630B36.HUNGER Lorg/rusherhack/client/impl/Enum_630B36;
      // 648: if_acmpeq 6c2
      // 64b: ldc2_w -4334523299207515235
      // 64e: lload 2
      // 64f: pop2
      // 650: pop2
      // 651: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 654: ldc2_w -4340374024725767929
      // 657: lload 2
      // 658: pop2
      // 659: pop2
      // 65a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 65d: ldc2_w -4326695509698131113
      // 660: lload 2
      // 661: pop2
      // 662: pop2
      // 663: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 666: ldc2_w -4334523299207515235
      // 669: lload 2
      // 66a: pop2
      // 66b: pop2
      // 66c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 66f: ldc2_w -4340374024725767929
      // 672: lload 2
      // 673: pop2
      // 674: pop2
      // 675: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 678: ldc2_w -4337786183269564489
      // 67b: lload 2
      // 67c: pop2
      // 67d: pop2
      // 67e: invokevirtual net/minecraft/class_1657.method_6067 ()F
      // 681: fadd
      // 682: iload 6
      // 684: i2f
      // 685: fcmpg
      // 686: iload 4
      // 688: ifeq 6c6
      // 68b: goto 69b
      // 68e: ldc2_w -4339034131048331348
      // 691: lload 2
      // 692: pop2
      // 693: pop2
      // 694: checkcast net/minecraft/class_151
      // 697: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69a: athrow
      // 69b: ifgt 6c2
      // 69e: goto 6ae
      // 6a1: ldc2_w -4339034131048331348
      // 6a4: lload 2
      // 6a5: pop2
      // 6a6: pop2
      // 6a7: checkcast net/minecraft/class_151
      // 6aa: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6ad: athrow
      // 6ae: bipush 3
      // 6af: bipush 1
      // 6b0: ishr
      // 6b1: dup
      // 6b2: dup
      // 6b3: pop2
      // 6b4: ireturn
      // 6b5: ldc2_w -4339034131048331348
      // 6b8: lload 2
      // 6b9: pop2
      // 6ba: pop2
      // 6bb: checkcast net/minecraft/class_151
      // 6be: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c1: athrow
      // 6c2: bipush 0
      // 6c3: bipush 1
      // 6c4: dup
      // 6c5: pop2
      // 6c6: ireturn
      // 6c7: aload 5
      // 6c9: ldc2_w -4337723709172911391
      // 6cc: lload 2
      // 6cd: pop2
      // 6ce: pop2
      // 6cf: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 6d2: ldc2_w -4338100492388316268
      // 6d5: lload 2
      // 6d6: pop2
      // 6d7: pop2
      // 6d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6db: ldc2_w -4338043376135687004
      // 6de: lload 2
      // 6df: pop2
      // 6e0: pop2
      // 6e1: getstatic org/rusherhack/client/impl/Enum_630B36.HEALTH Lorg/rusherhack/client/impl/Enum_630B36;
      // 6e4: if_acmpne 6fb
      // 6e7: bipush 3
      // 6e8: bipush 2
      // 6e9: ishr
      // 6ea: bipush 1
      // 6eb: dup
      // 6ec: pop2
      // 6ed: ireturn
      // 6ee: ldc2_w -4339034131048331348
      // 6f1: lload 2
      // 6f2: pop2
      // 6f3: pop2
      // 6f4: checkcast net/minecraft/class_151
      // 6f7: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6fa: athrow
      // 6fb: ldc2_w -4334523299207515235
      // 6fe: lload 2
      // 6ff: pop2
      // 700: pop2
      // 701: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 704: ldc2_w -4340374024725767929
      // 707: lload 2
      // 708: pop2
      // 709: pop2
      // 70a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 70d: ldc2_w -4327365347294004314
      // 710: lload 2
      // 711: pop2
      // 712: pop2
      // 713: invokevirtual net/minecraft/class_1657.method_7344 ()Lnet/minecraft/class_1702;
      // 716: ldc2_w -4339292160532453812
      // 719: lload 2
      // 71a: pop2
      // 71b: pop2
      // 71c: invokevirtual net/minecraft/class_1702.method_7586 ()I
      // 71f: iload 4
      // 721: ifeq 75a
      // 724: iload 7
      // 726: if_icmple 74d
      // 729: goto 739
      // 72c: ldc2_w -4339034131048331348
      // 72f: lload 2
      // 730: pop2
      // 731: pop2
      // 732: checkcast net/minecraft/class_151
      // 735: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 738: athrow
      // 739: bipush 2
      // 73a: bipush 5
      // 73b: iand
      // 73c: bipush 1
      // 73d: dup
      // 73e: pop2
      // 73f: ireturn
      // 740: ldc2_w -4339034131048331348
      // 743: lload 2
      // 744: pop2
      // 745: pop2
      // 746: checkcast net/minecraft/class_151
      // 749: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74c: athrow
      // 74d: aload 0
      // 74e: ldc2_w -4332598907843805414
      // 751: lload 2
      // 752: pop2
      // 753: pop2
      // 754: getstatic net/minecraft/class_1802.field_8233 Lnet/minecraft/class_1792;
      // 757: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 75a: iload 4
      // 75c: ifeq 803
      // 75f: ifeq 7ce
      // 762: goto 772
      // 765: ldc2_w -4339034131048331348
      // 768: lload 2
      // 769: pop2
      // 76a: pop2
      // 76b: checkcast net/minecraft/class_151
      // 76e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 771: athrow
      // 772: aload 5
      // 774: ldc2_w -4338360523858854760
      // 777: lload 2
      // 778: pop2
      // 779: pop2
      // 77a: getfield org/rusherhack/client/impl/Module_9EA2A6.Ʒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 77d: ldc2_w -4338100492388316268
      // 780: lload 2
      // 781: pop2
      // 782: pop2
      // 783: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 786: checkcast java/lang/Boolean
      // 789: ldc2_w -4324744315872361098
      // 78c: lload 2
      // 78d: pop2
      // 78e: pop2
      // 78f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 792: iload 4
      // 794: ifeq 803
      // 797: goto 7a7
      // 79a: ldc2_w -4339034131048331348
      // 79d: lload 2
      // 79e: pop2
      // 79f: pop2
      // 7a0: checkcast net/minecraft/class_151
      // 7a3: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a6: athrow
      // 7a7: ifne 7ce
      // 7aa: goto 7ba
      // 7ad: ldc2_w -4339034131048331348
      // 7b0: lload 2
      // 7b1: pop2
      // 7b2: pop2
      // 7b3: checkcast net/minecraft/class_151
      // 7b6: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b9: athrow
      // 7ba: bipush 3
      // 7bb: bipush 3
      // 7bc: ixor
      // 7bd: bipush 1
      // 7be: dup
      // 7bf: pop2
      // 7c0: ireturn
      // 7c1: ldc2_w -4339034131048331348
      // 7c4: lload 2
      // 7c5: pop2
      // 7c6: pop2
      // 7c7: checkcast net/minecraft/class_151
      // 7ca: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7cd: athrow
      // 7ce: aload 5
      // 7d0: ldc2_w -4325672607411014380
      // 7d3: lload 2
      // 7d4: pop2
      // 7d5: pop2
      // 7d6: getfield org/rusherhack/client/impl/Module_9EA2A6.զ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7d9: ldc2_w -4338100492388316268
      // 7dc: lload 2
      // 7dd: pop2
      // 7de: pop2
      // 7df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7e2: checkcast java/lang/Boolean
      // 7e5: iload 4
      // 7e7: ifeq 832
      // 7ea: ldc2_w -4324744315872361098
      // 7ed: lload 2
      // 7ee: pop2
      // 7ef: pop2
      // 7f0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7f3: goto 803
      // 7f6: ldc2_w -4339034131048331348
      // 7f9: lload 2
      // 7fa: pop2
      // 7fb: pop2
      // 7fc: checkcast net/minecraft/class_151
      // 7ff: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 802: athrow
      // 803: ifeq 81a
      // 806: bipush 5
      // 807: bipush 2
      // 808: ishr
      // 809: dup
      // 80a: dup
      // 80b: pop2
      // 80c: ireturn
      // 80d: ldc2_w -4339034131048331348
      // 810: lload 2
      // 811: pop2
      // 812: pop2
      // 813: checkcast net/minecraft/class_151
      // 816: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 819: athrow
      // 81a: aload 1
      // 81b: ldc2_w -4340112321418092700
      // 81e: lload 2
      // 81f: pop2
      // 820: pop2
      // 821: getstatic net/minecraft/class_9334.field_53964 Lnet/minecraft/class_9331;
      // 824: ldc2_w -4338201297358265953
      // 827: lload 2
      // 828: pop2
      // 829: pop2
      // 82a: checkcast net/minecraft/class_9331
      // 82d: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 832: checkcast net/minecraft/class_10124
      // 835: ldc2_w -4339172067821280007
      // 838: lload 2
      // 839: pop2
      // 83a: pop2
      // 83b: invokevirtual net/minecraft/class_10124.comp_3089 ()Ljava/util/List;
      // 83e: ldc2_w -4338390544792654051
      // 841: lload 2
      // 842: pop2
      // 843: pop2
      // 844: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 849: astore 1
      // 84a: aload 1
      // 84b: ldc2_w -4327230240303706979
      // 84e: lload 2
      // 84f: pop2
      // 850: pop2
      // 851: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 856: ifeq 8f0
      // 859: aload 1
      // 85a: ldc2_w -4327680421558587801
      // 85d: lload 2
      // 85e: pop2
      // 85f: pop2
      // 860: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 865: checkcast net/minecraft/class_10134
      // 868: dup
      // 869: astore 0
      // 86a: iload 4
      // 86c: ifeq 886
      // 86f: instanceof net/minecraft/class_10132
      // 872: ifeq 84a
      // 875: goto 885
      // 878: ldc2_w -4339034131048331348
      // 87b: lload 2
      // 87c: pop2
      // 87d: pop2
      // 87e: checkcast net/minecraft/class_151
      // 881: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 884: athrow
      // 885: aload 0
      // 886: checkcast net/minecraft/class_10132
      // 889: ldc2_w -4334459974554489951
      // 88c: lload 2
      // 88d: pop2
      // 88e: pop2
      // 88f: invokevirtual net/minecraft/class_10132.comp_3094 ()Ljava/util/List;
      // 892: ldc2_w -4338390544792654051
      // 895: lload 2
      // 896: pop2
      // 897: pop2
      // 898: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 89d: astore 0
      // 89e: aload 0
      // 89f: ldc2_w -4327230240303706979
      // 8a2: lload 2
      // 8a3: pop2
      // 8a4: pop2
      // 8a5: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 8aa: ifeq 84a
      // 8ad: aload 0
      // 8ae: ldc2_w -4327680421558587801
      // 8b1: lload 2
      // 8b2: pop2
      // 8b3: pop2
      // 8b4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8b9: checkcast net/minecraft/class_1293
      // 8bc: ldc2_w -4337645675509501386
      // 8bf: lload 2
      // 8c0: pop2
      // 8c1: pop2
      // 8c2: invokevirtual net/minecraft/class_1293.method_5579 ()Lnet/minecraft/class_6880;
      // 8c5: ldc2_w -4340522032319048237
      // 8c8: lload 2
      // 8c9: pop2
      // 8ca: pop2
      // 8cb: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 8d0: checkcast net/minecraft/class_1291
      // 8d3: ldc2_w -4326306685246489045
      // 8d6: lload 2
      // 8d7: pop2
      // 8d8: pop2
      // 8d9: invokevirtual net/minecraft/class_1291.method_5573 ()Z
      // 8dc: iload 4
      // 8de: ifeq 856
      // 8e1: ifne 89e
      // 8e4: bipush 3
      // 8e5: bipush 2
      // 8e6: ishr
      // 8e7: bipush 1
      // 8e8: dup
      // 8e9: pop2
      // 8ea: iload 4
      // 8ec: ifeq 8e1
      // 8ef: ireturn
      // 8f0: bipush 1
      // 8f1: dup
      // 8f2: dup
      // 8f3: pop2
      // 8f4: ireturn
   }

   private boolean Ɖ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 59386701921147
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5806081426633363278
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -5802590196491753138
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_9EA2A6.Ֆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -5801805114613487836
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -5815471344923596346
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifeq 17f
      // 03b: ifeq 16b
      // 03e: goto 04e
      // 041: ldc2_w -5802739579517277412
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w -5805742233765695440
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 058: ifnull 16b
      // 05b: goto 06b
      // 05e: ldc2_w -5802739579517277412
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 0
      // 06c: ldc2_w -5801089488167904765
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 075: iload 4
      // 077: ifeq 17f
      // 07a: goto 08a
      // 07d: ldc2_w -5802739579517277412
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: ifne 16b
      // 08d: goto 09d
      // 090: ldc2_w -5802739579517277412
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: ldc2_w -5807235122834923731
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a6: ldc2_w -5804079196712520265
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0af: ldc2_w -5805791377789615109
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 0b8: iload 4
      // 0ba: ifeq 17f
      // 0bd: goto 0cd
      // 0c0: ldc2_w -5802739579517277412
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ifeq 16b
      // 0d0: goto 0e0
      // 0d3: ldc2_w -5802739579517277412
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: ldc2_w -5807235122834923731
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e9: ldc2_w -5804079196712520265
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f2: checkcast org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer
      // 0f5: ldc2_w -5818193059860481696
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer.getUsingItemHand ()Lnet/minecraft/class_1268; 1
      // 100: aload 1
      // 101: ldc2_w -5805742233765695440
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: getfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 10a: if_acmpne 16b
      // 10d: goto 11d
      // 110: ldc2_w -5802739579517277412
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast net/minecraft/class_151
      // 119: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11c: athrow
      // 11d: aload 0
      // 11e: ldc2_w -5805997067384239552
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 127: ldc2_w -5807235122834923731
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 130: ldc2_w -5804079196712520265
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 139: aload 1
      // 13a: ldc2_w -5805742233765695440
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: getfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 143: ldc2_w -5804092303778618570
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: checkcast net/minecraft/class_1268
      // 14c: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 14f: ldc2_w -5805997067384239552
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 158: if_acmpeq 180
      // 15b: goto 16b
      // 15e: ldc2_w -5802739579517277412
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: checkcast net/minecraft/class_151
      // 167: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16a: athrow
      // 16b: bipush 0
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: goto 17f
      // 172: ldc2_w -5802739579517277412
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast net/minecraft/class_151
      // 17b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17e: athrow
      // 17f: ireturn
      // 180: aload 1
      // 181: aload 0
      // 182: ldc2_w -5805301640472668705
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_1799
      // 18b: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.ˣ (Lnet/minecraft/class_1799;)Z
      // 18e: ireturn
   }

   @Subscribe
   private void կ(C_7F95E1 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 66484058031350
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8006927618695082177
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -8014548317630233394
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 021: ifne 032
      // 024: return
      // 025: ldc2_w -8001333667099454319
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: ldc2_w -8005847523737689952
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03b: ldc2_w -7998728511481509318
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 044: ldc2_w -7999540210503578997
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 04d: dup
      // 04e: astore 0
      // 04f: ldc2_w -8001935924938938994
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 058: iload 4
      // 05a: ifeq 08f
      // 05d: ifne 0fc
      // 060: goto 070
      // 063: ldc2_w -8001333667099454319
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 5
      // 072: aload 0
      // 073: ldc2_w -8007286438688924819
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_1799
      // 07c: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ϻ (Lnet/minecraft/class_1799;)Z
      // 07f: goto 08f
      // 082: ldc2_w -8001333667099454319
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: iload 4
      // 091: ifeq 0db
      // 094: ifne 0de
      // 097: goto 0a7
      // 09a: ldc2_w -8001333667099454319
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: aload 5
      // 0a9: iload 4
      // 0ab: ifeq 0fe
      // 0ae: goto 0be
      // 0b1: ldc2_w -8001333667099454319
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_151
      // 0ba: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: ldc2_w -7999443198005004092
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_1799
      // 0c8: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ɖ (Lnet/minecraft/class_1799;)Z
      // 0cb: goto 0db
      // 0ce: ldc2_w -8001333667099454319
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: ifeq 0fc
      // 0de: aload 1
      // 0df: bipush 4
      // 0e0: bipush 5
      // 0e1: ixor
      // 0e2: dup
      // 0e3: dup
      // 0e4: pop2
      // 0e5: ldc2_w -8000311621688701993
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0ee: return
      // 0ef: ldc2_w -8001333667099454319
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: aload 5
      // 0fe: ldc2_w -8000006810319644878
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 107: return
   }

   @Subscribe
   private void Ƚ(EventBaritoneControl param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 03: ldc2_w 66375143360158
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7881529593062427474
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -7886782759142350160
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/џ.Ƴ Z
      // 20: iload 4
      // 22: ifne 67
      // 25: ifeq bc
      // 28: goto 38
      // 2b: ldc2_w -7881988442662906119
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast net/minecraft/class_151
      // 34: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37: athrow
      // 38: aload 1
      // 39: ldc2_w -7884143474572477156
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getfield org/rusherhack/client/impl/Module_9EA2A6.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 42: ldc2_w -7881630704910918975
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4b: checkcast java/lang/Boolean
      // 4e: ldc2_w -7877286393560460253
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 57: goto 67
      // 5a: ldc2_w -7881988442662906119
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: iload 4
      // 69: ifne 99
      // 6c: ifeq bc
      // 6f: goto 7f
      // 72: ldc2_w -7881988442662906119
      // 75: lload 2
      // 76: pop2
      // 77: pop2
      // 78: checkcast net/minecraft/class_151
      // 7b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e: athrow
      // 7f: aload 1
      // 80: ldc2_w -7887762268627577690
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Փ ()Z
      // 89: goto 99
      // 8c: ldc2_w -7881988442662906119
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: checkcast net/minecraft/class_151
      // 95: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 98: athrow
      // 99: ifeq bc
      // 9c: aload 0
      // 9d: bipush 2
      // 9e: bipush 3
      // 9f: ixor
      // a0: dup
      // a1: dup
      // a2: pop2
      // a3: ldc2_w -7885469941050193473
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // ac: goto bc
      // af: ldc2_w -7881988442662906119
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: checkcast net/minecraft/class_151
      // b8: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bb: athrow
      // bc: return
   }

   private boolean ˣ(class_1799 var1) {
      long var2 = a ^ 2594330069581L;
      long var10001 = 6792209868395283170L;
      long var10002 = 6805555656392678512L;
      return var1.method_57826(class_9334.field_53964);
   }

   private int ԛ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 72899974935991
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 2429217579781539719
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 014: aload 4
      // 016: invokedynamic test (Lorg/rusherhack/client/impl/Module_9EA2A6;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_9EA2A6.Ϻ (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 01b: astore 0
      // 01c: istore 3
      // 01d: aload 4
      // 01f: invokedynamic compare (Lorg/rusherhack/client/impl/Module_9EA2A6;)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, org/rusherhack/client/impl/Module_9EA2A6.lambda$findFoodSlot$5 (Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)I, (Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)I ]
      // 024: astore 7
      // 026: aload 0
      // 027: ldc2_w 2424337526892859873
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: ldc2_w 2431856897061469051
      // 033: lload 1
      // 034: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 2415288317204248290
      // 03c: lload 1
      // 03d: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ldc2_w 2430831498166211761
      // 045: lload 1
      // 046: pop2
      // 047: pop2
      // 048: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 04d: iload 3
      // 04e: ifne 0a9
      // 051: ifeq 082
      // 054: goto 064
      // 057: ldc2_w 2428833653721949648
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Ș.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: sipush 20465
      // 067: ldc2_w 3164340839175525634
      // 06a: lload 1
      // 06b: lxor
      // 06c: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: bipush 1
      // 072: dup
      // 073: pop2
      // 074: ireturn
      // 075: ldc2_w 2428833653721949648
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/Ș.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 0
      // 083: ldc2_w 2424337526892859873
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08c: ldc2_w 2431856897061469051
      // 08f: lload 1
      // 090: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w 2424463586102195843
      // 098: lload 1
      // 099: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w 2430831498166211761
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 0a9: iload 3
      // 0aa: ifne 0ea
      // 0ad: ifeq 0eb
      // 0b0: goto 0c0
      // 0b3: ldc2_w 2428833653721949648
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/Ș.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: ldc2_w 2428327650389348664
      // 0c3: lload 1
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 0c9: sipush 31775
      // 0cc: ldc2_w 4047802604414215919
      // 0cf: lload 1
      // 0d0: lxor
      // 0d1: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: bipush 1
      // 0d7: dup
      // 0d8: pop2
      // 0d9: iadd
      // 0da: goto 0ea
      // 0dd: ldc2_w 2428833653721949648
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/Ș.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: ireturn
      // 0eb: new java/util/concurrent/atomic/AtomicReference
      // 0ee: dup
      // 0ef: invokespecial java/util/concurrent/atomic/AtomicReference.<init> ()V
      // 0f2: astore 6
      // 0f4: new java/util/concurrent/atomic/AtomicInteger
      // 0f7: dup
      // 0f8: bipush -1
      // 0f9: bipush 1
      // 0fa: dup
      // 0fb: pop2
      // 0fc: invokespecial java/util/concurrent/atomic/AtomicInteger.<init> (I)V
      // 0ff: astore 5
      // 101: aload 0
      // 102: aload 5
      // 104: aload 7
      // 106: aload 6
      // 108: invokedynamic apply (Ljava/util/function/Predicate;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/Comparator;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/Module_9EA2A6.lambda$findFoodSlot$6 (Ljava/util/function/Predicate;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/Comparator;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean;, (Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean; ]
      // 10d: aload 4
      // 10f: ldc2_w 2429127597138940380
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: getfield org/rusherhack/client/impl/Ș.Ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 118: ldc2_w 2429600407131171304
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 121: checkcast java/lang/Boolean
      // 124: ldc2_w 2415969895444653834
      // 127: lload 1
      // 128: pop2
      // 129: pop2
      // 12a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12d: bipush 3
      // 12e: bipush 2
      // 12f: ishr
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: bipush 1
      // 134: dup
      // 135: pop2
      // 136: bipush 3
      // 137: bipush 1
      // 138: ishr
      // 139: dup
      // 13a: dup_x1
      // 13b: dup
      // 13c: pop2
      // 13d: ldc2_w 2429922823615426105
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: checkcast java/util/function/BiFunction
      // 146: invokestatic org/rusherhack/client/api/utils/InventoryUtils.loopInventory (Ljava/util/function/BiFunction;ZZZZ)V
      // 149: aload 5
      // 14b: ldc2_w 2431325976036859292
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
      // 154: ireturn
   }

   private void ʯ(int param1, class_1268 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 61167349018949
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2689394545172413068
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: iload 5
      // 019: ifeq 1c1
      // 01c: aload 0
      // 01d: ldc2_w 2700251132287524297
      // 020: lload 3
      // 021: pop2
      // 022: pop2
      // 023: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 026: if_acmpne 1a8
      // 029: goto 039
      // 02c: ldc2_w 2685982361591243042
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 2
      // 03a: ldc2_w 2684920993350935396
      // 03d: lload 3
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 043: iload 5
      // 045: ifeq 09c
      // 048: goto 058
      // 04b: ldc2_w 2685982361591243042
      // 04e: lload 3
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: bipush -1
      // 059: bipush 1
      // 05a: dup
      // 05b: pop2
      // 05c: if_icmpne 092
      // 05f: goto 06f
      // 062: ldc2_w 2685982361591243042
      // 065: lload 3
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: aload 2
      // 070: ldc2_w 2684517894061512138
      // 073: lload 3
      // 074: pop2
      // 075: pop2
      // 076: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 079: ldc2_w 2684920993350935396
      // 07c: lload 3
      // 07d: pop2
      // 07e: pop2
      // 07f: putfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 082: goto 092
      // 085: ldc2_w 2685982361591243042
      // 088: lload 3
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: iload 1
      // 093: ldc2_w 2697802620771994261
      // 096: lload 3
      // 097: pop2
      // 098: pop2
      // 099: invokestatic net/minecraft/class_1723.method_36211 (I)Z
      // 09c: iload 5
      // 09e: ifeq 0e1
      // 0a1: ifeq 0e0
      // 0a4: goto 0b4
      // 0a7: ldc2_w 2685982361591243042
      // 0aa: lload 3
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: iload 1
      // 0b5: sipush 24848
      // 0b8: ldc2_w 1612051562097950480
      // 0bb: lload 3
      // 0bc: lxor
      // 0bd: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: bipush 1
      // 0c3: dup
      // 0c4: pop2
      // 0c5: irem
      // 0c6: ldc2_w 2699591762325510251
      // 0c9: lload 3
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 0cf: aload 2
      // 0d0: goto 1c2
      // 0d3: ldc2_w 2685982361591243042
      // 0d6: lload 3
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: iload 1
      // 0e1: istore 6
      // 0e3: ldc2_w 2690495943015994643
      // 0e6: lload 3
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ec: ldc2_w 2688021269796798345
      // 0ef: lload 3
      // 0f0: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w 2687695333706927435
      // 0f8: lload 3
      // 0f9: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: iload 5
      // 100: ifeq 157
      // 103: ifeq 145
      // 106: goto 116
      // 109: ldc2_w 2685982361591243042
      // 10c: lload 3
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: iinc 6 -9
      // 119: iload 6
      // 11b: ldc2_w 2690495943015994643
      // 11e: lload 3
      // 11f: pop2
      // 120: pop2
      // 121: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 124: ldc2_w 2688021269796798345
      // 127: lload 3
      // 128: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w 2697769439009221504
      // 130: lload 3
      // 131: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 2686078967460816359
      // 139: lload 3
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_1703
      // 13f: invokestatic org/rusherhack/client/api/utils/ContainerUtils.getMenuSize (Lnet/minecraft/class_1703;)I
      // 142: iadd
      // 143: istore 6
      // 145: ldc2_w 2701711045447570425
      // 148: lload 3
      // 149: invokedynamic Ë (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w 2701331199765670765
      // 151: lload 3
      // 152: invokedynamic á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: dup
      // 158: istore 7
      // 15a: bipush -1
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: iload 5
      // 160: ifeq 190
      // 163: if_icmpne 18c
      // 166: goto 176
      // 169: ldc2_w 2685982361591243042
      // 16c: lload 3
      // 16d: pop2
      // 16e: pop2
      // 16f: checkcast net/minecraft/class_151
      // 172: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 175: athrow
      // 176: ldc2_w 2684517894061512138
      // 179: lload 3
      // 17a: pop2
      // 17b: pop2
      // 17c: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 17f: istore 7
      // 181: aload 2
      // 182: iload 1
      // 183: ldc2_w 2701610238986943844
      // 186: lload 3
      // 187: pop2
      // 188: pop2
      // 189: putfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 18c: iload 6
      // 18e: iload 7
      // 190: ldc2_w 2697875134052393813
      // 193: lload 3
      // 194: pop2
      // 195: pop2
      // 196: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 199: iload 7
      // 19b: ldc2_w 2699591762325510251
      // 19e: lload 3
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 1a4: aload 2
      // 1a5: goto 1c2
      // 1a8: aload 2
      // 1a9: dup
      // 1aa: bipush -1
      // 1ab: bipush 1
      // 1ac: dup
      // 1ad: pop2
      // 1ae: dup_x1
      // 1af: ldc2_w 2701610238986943844
      // 1b2: lload 3
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: putfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 1b8: ldc2_w 2684920993350935396
      // 1bb: lload 3
      // 1bc: pop2
      // 1bd: pop2
      // 1be: putfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 1c1: aload 2
      // 1c2: ldc2_w 2690495943015994643
      // 1c5: lload 3
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cb: ldc2_w 2688021269796798345
      // 1ce: lload 3
      // 1cf: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 0
      // 1d5: ldc2_w 2688008442172139784
      // 1d8: lload 3
      // 1d9: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ldc2_w 2689612968648339166
      // 1e1: lload 3
      // 1e2: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: iload 5
      // 1e9: ifeq 2df
      // 1ec: ifne 261
      // 1ef: goto 1ff
      // 1f2: ldc2_w 2685982361591243042
      // 1f5: lload 3
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast net/minecraft/class_151
      // 1fb: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fe: athrow
      // 1ff: aload 2
      // 200: iload 5
      // 202: ifeq 257
      // 205: goto 215
      // 208: ldc2_w 2685982361591243042
      // 20b: lload 3
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast net/minecraft/class_151
      // 211: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 214: athrow
      // 215: ldc2_w 2686132569516827504
      // 218: lload 3
      // 219: pop2
      // 21a: pop2
      // 21b: getfield org/rusherhack/client/impl/Module_9EA2A6.Ֆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21e: ldc2_w 2685791752261119258
      // 221: lload 3
      // 222: pop2
      // 223: pop2
      // 224: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 227: checkcast java/lang/Boolean
      // 22a: ldc2_w 2699145178421404664
      // 22d: lload 3
      // 22e: pop2
      // 22f: pop2
      // 230: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 233: ifne 260
      // 236: goto 246
      // 239: ldc2_w 2685982361591243042
      // 23c: lload 3
      // 23d: pop2
      // 23e: pop2
      // 23f: checkcast net/minecraft/class_151
      // 242: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 245: athrow
      // 246: aload 2
      // 247: goto 257
      // 24a: ldc2_w 2685982361591243042
      // 24d: lload 3
      // 24e: pop2
      // 24f: pop2
      // 250: checkcast net/minecraft/class_151
      // 253: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 256: athrow
      // 257: ldc2_w 2686766507241022081
      // 25a: lload 3
      // 25b: pop2
      // 25c: pop2
      // 25d: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 260: return
      // 261: ldc2_w 2690495943015994643
      // 264: lload 3
      // 265: pop2
      // 266: pop2
      // 267: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26a: ldc2_w 2684619321433501917
      // 26d: lload 3
      // 26e: pop2
      // 26f: pop2
      // 270: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 273: ldc2_w 2690725130903884197
      // 276: lload 3
      // 277: pop2
      // 278: pop2
      // 279: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 27c: bipush 3
      // 27d: bipush 4
      // 27e: iand
      // 27f: bipush 1
      // 280: dup
      // 281: pop2
      // 282: ldc2_w 2686200691740855706
      // 285: lload 3
      // 286: pop2
      // 287: pop2
      // 288: invokevirtual net/minecraft/class_304.method_23481 (Z)V
      // 28b: aload 0
      // 28c: aload 2
      // 28d: dup_x1
      // 28e: bipush 5
      // 28f: bipush 2
      // 290: ishr
      // 291: dup
      // 292: dup
      // 293: pop2
      // 294: ldc2_w 2699223061274014077
      // 297: lload 3
      // 298: pop2
      // 299: pop2
      // 29a: putfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 29d: ldc2_w 2689737015090493966
      // 2a0: lload 3
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: putfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 2a6: ldc2_w 2690495943015994643
      // 2a9: lload 3
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2af: iload 5
      // 2b1: ifeq 344
      // 2b4: ldc2_w 2688021269796798345
      // 2b7: lload 3
      // 2b8: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w 2686651551439568696
      // 2c0: lload 3
      // 2c1: invokedynamic î (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: ldc2_w 2684253655013937213
      // 2c9: lload 3
      // 2ca: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: goto 2df
      // 2d2: ldc2_w 2685982361591243042
      // 2d5: lload 3
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: checkcast net/minecraft/class_151
      // 2db: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2de: athrow
      // 2df: ifne 32b
      // 2e2: ldc2_w 2690495943015994643
      // 2e5: lload 3
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2eb: iload 5
      // 2ed: ifeq 344
      // 2f0: goto 300
      // 2f3: ldc2_w 2685982361591243042
      // 2f6: lload 3
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: checkcast net/minecraft/class_151
      // 2fc: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ff: athrow
      // 300: ldc2_w 2688021269796798345
      // 303: lload 3
      // 304: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: checkcast org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer
      // 30c: ldc2_w 2702056002781901662
      // 30f: lload 3
      // 310: pop2
      // 311: pop2
      // 312: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer.getUsingItemHand ()Lnet/minecraft/class_1268; 1
      // 317: aload 0
      // 318: if_acmpeq 424
      // 31b: goto 32b
      // 31e: ldc2_w 2685982361591243042
      // 321: lload 3
      // 322: pop2
      // 323: pop2
      // 324: checkcast net/minecraft/class_151
      // 327: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32a: athrow
      // 32b: ldc2_w 2690495943015994643
      // 32e: lload 3
      // 32f: pop2
      // 330: pop2
      // 331: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 334: goto 344
      // 337: ldc2_w 2685982361591243042
      // 33a: lload 3
      // 33b: pop2
      // 33c: pop2
      // 33d: checkcast net/minecraft/class_151
      // 340: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 343: athrow
      // 344: ldc2_w 2685347402826394933
      // 347: lload 3
      // 348: pop2
      // 349: pop2
      // 34a: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 34d: ldc2_w 2690495943015994643
      // 350: lload 3
      // 351: pop2
      // 352: pop2
      // 353: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 356: ldc2_w 2688021269796798345
      // 359: lload 3
      // 35a: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: aload 0
      // 360: ldc2_w 2685422984216398904
      // 363: lload 3
      // 364: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: dup
      // 36a: astore 6
      // 36c: iload 5
      // 36e: ifeq 399
      // 371: instanceof net/minecraft/class_1269$class_9860
      // 374: ifeq 408
      // 377: goto 387
      // 37a: ldc2_w 2685982361591243042
      // 37d: lload 3
      // 37e: pop2
      // 37f: pop2
      // 380: checkcast net/minecraft/class_151
      // 383: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 386: athrow
      // 387: aload 6
      // 389: goto 399
      // 38c: ldc2_w 2685982361591243042
      // 38f: lload 3
      // 390: pop2
      // 391: pop2
      // 392: checkcast net/minecraft/class_151
      // 395: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 398: athrow
      // 399: checkcast net/minecraft/class_1269$class_9860
      // 39c: dup
      // 39d: astore 7
      // 39f: ldc2_w 2698808279960689215
      // 3a2: lload 3
      // 3a3: pop2
      // 3a4: pop2
      // 3a5: invokevirtual net/minecraft/class_1269$class_9860.comp_2909 ()Lnet/minecraft/class_1269$class_9861;
      // 3a8: ldc2_w 2700318884150566860
      // 3ab: lload 3
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: getstatic net/minecraft/class_1269$class_9861.field_52427 Lnet/minecraft/class_1269$class_9861;
      // 3b1: if_acmpne 3e0
      // 3b4: ldc2_w 2690495943015994643
      // 3b7: lload 3
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3bd: ldc2_w 2688021269796798345
      // 3c0: lload 3
      // 3c1: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: aload 0
      // 3c7: ldc2_w 2698926702738084364
      // 3ca: lload 3
      // 3cb: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: goto 3e0
      // 3d3: ldc2_w 2685982361591243042
      // 3d6: lload 3
      // 3d7: pop2
      // 3d8: pop2
      // 3d9: checkcast net/minecraft/class_151
      // 3dc: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3df: athrow
      // 3e0: ldc2_w 2690495943015994643
      // 3e3: lload 3
      // 3e4: pop2
      // 3e5: pop2
      // 3e6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e9: ldc2_w 2688105289807561455
      // 3ec: lload 3
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: getfield net/minecraft/class_310.field_1773 Lnet/minecraft/class_757;
      // 3f2: ldc2_w 2699704406884260454
      // 3f5: lload 3
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: getfield net/minecraft/class_757.field_4012 Lnet/minecraft/class_759;
      // 3fb: aload 0
      // 3fc: ldc2_w 2684403075794088681
      // 3ff: lload 3
      // 400: pop2
      // 401: pop2
      // 402: checkcast net/minecraft/class_1268
      // 405: invokevirtual net/minecraft/class_759.method_3215 (Lnet/minecraft/class_1268;)V
      // 408: ldc2_w 2690495943015994643
      // 40b: lload 3
      // 40c: pop2
      // 40d: pop2
      // 40e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 411: ldc2_w 2688021269796798345
      // 414: lload 3
      // 415: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: aload 0
      // 41b: ldc2_w 2698912598898107673
      // 41e: lload 3
      // 41f: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: return
   }

   @Subscribe(
      priority = -50
   )
   private void ʷ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 30047494778042
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5135500392815141238
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: iload 4
      // 019: ifne 0be
      // 01c: ldc2_w -5138384883537360698
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/impl/Module_9862F5.ʠ Lorg/rusherhack/client/impl/Module_9862F5;
      // 025: ldc2_w -5150193448205475006
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual org/rusherhack/client/impl/Module_9862F5.ʎ ()Z
      // 02e: ifne 08b
      // 031: goto 041
      // 034: ldc2_w -5135886672486925091
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w -5137352593906711261
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/impl/Module_5F62B0.ȭ Lorg/rusherhack/client/impl/Module_5F62B0;
      // 04a: ldc2_w -5149660126398470809
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: invokevirtual org/rusherhack/client/impl/Module_5F62B0.Ͽ ()Z
      // 053: ifne 08b
      // 056: goto 066
      // 059: ldc2_w -5135886672486925091
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: ldc2_w -5138922176665801807
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: getstatic org/rusherhack/client/impl/Module_03EAC8.ϫ Lorg/rusherhack/client/impl/Module_03EAC8;
      // 06f: ldc2_w -5151413811125399871
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual org/rusherhack/client/impl/Module_03EAC8.ϓ ()Lnet/minecraft/class_1297;
      // 078: ifnull 0bf
      // 07b: goto 08b
      // 07e: ldc2_w -5135886672486925091
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: aload 1
      // 08c: dup
      // 08d: bipush -1
      // 08e: bipush 1
      // 08f: dup
      // 090: pop2
      // 091: dup_x1
      // 092: ldc2_w -5151800487581622117
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: putfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 09b: ldc2_w -5134686757354766693
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: putfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 0a4: aload 1
      // 0a5: ldc2_w -5136809381465669762
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 0ae: goto 0be
      // 0b1: ldc2_w -5135886672486925091
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_151
      // 0ba: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bd: athrow
      // 0be: return
      // 0bf: ldc2_w -5140398019672962836
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c8: ldc2_w -5135394614930263862
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 0d1: ldc2_w -5134440649518916624
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 0da: ldc2_w -5134625516265932020
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: getstatic net/minecraft/class_1934.field_9215 Lnet/minecraft/class_1934;
      // 0e3: if_acmpeq 0f4
      // 0e6: return
      // 0e7: ldc2_w -5135886672486925091
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: aload 1
      // 0f5: ldc2_w -5149094450406151038
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 0fe: iload 4
      // 100: ifne 234
      // 103: ifeq 22a
      // 106: goto 116
      // 109: ldc2_w -5135886672486925091
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: aload 1
      // 117: iload 4
      // 119: ifne 159
      // 11c: goto 12c
      // 11f: ldc2_w -5135886672486925091
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: ldc2_w -5139467670924777487
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: getfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 135: ifnonnull 163
      // 138: goto 148
      // 13b: ldc2_w -5135886672486925091
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: aload 1
      // 149: goto 159
      // 14c: ldc2_w -5135886672486925091
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: ldc2_w -5136809381465669762
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 162: return
      // 163: ldc2_w -5140398019672962836
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16c: ldc2_w -5137787041182768522
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 175: aload 1
      // 176: ldc2_w -5139467670924777487
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: getfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 17f: ldc2_w -5137879719496682249
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: checkcast net/minecraft/class_1268
      // 188: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 18b: astore 0
      // 18c: aload 1
      // 18d: iload 4
      // 18f: ifne 202
      // 192: aload 0
      // 193: ldc2_w -5139662375484525791
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: checkcast net/minecraft/class_1799
      // 19c: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ϻ (Lnet/minecraft/class_1799;)Z
      // 19f: ifne 201
      // 1a2: goto 1b2
      // 1a5: ldc2_w -5135886672486925091
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: aload 1
      // 1b3: iload 4
      // 1b5: ifne 1f7
      // 1b8: goto 1c8
      // 1bb: ldc2_w -5135886672486925091
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: checkcast net/minecraft/class_151
      // 1c4: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c7: athrow
      // 1c8: aload 0
      // 1c9: ldc2_w -5138497295992090488
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: checkcast net/minecraft/class_1799
      // 1d2: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ɖ (Lnet/minecraft/class_1799;)Z
      // 1d5: ifeq 1f6
      // 1d8: goto 1e8
      // 1db: ldc2_w -5135886672486925091
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast net/minecraft/class_151
      // 1e4: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e7: athrow
      // 1e8: return
      // 1e9: ldc2_w -5135886672486925091
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: checkcast net/minecraft/class_151
      // 1f2: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f5: athrow
      // 1f6: aload 1
      // 1f7: ldc2_w -5136809381465669762
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 200: return
      // 201: aload 1
      // 202: ldc2_w -5134527714146138059
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 20b: ldc2_w -5137979040638109092
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: invokestatic org/rusherhack/client/api/utils/InventoryUtils.hotbarToInvSlot (I)I
      // 214: aload 1
      // 215: ldc2_w -5139467670924777487
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: getfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 21e: ldc2_w -5140615672705694544
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: checkcast net/minecraft/class_1268
      // 227: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.ʯ (ILnet/minecraft/class_1268;)V
      // 22a: aload 1
      // 22b: ldc2_w -5151420626760091520
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.ԛ ()I
      // 234: dup
      // 235: istore 0
      // 236: iload 4
      // 238: ifne 2c6
      // 23b: bipush -1
      // 23c: bipush 1
      // 23d: dup
      // 23e: pop2
      // 23f: if_icmpeq 2a7
      // 242: goto 252
      // 245: ldc2_w -5135886672486925091
      // 248: lload 2
      // 249: pop2
      // 24a: pop2
      // 24b: checkcast net/minecraft/class_151
      // 24e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 251: athrow
      // 252: aload 1
      // 253: iload 0
      // 254: dup
      // 255: sipush 13800
      // 258: ldc2_w 8556146640154916377
      // 25b: lload 2
      // 25c: lxor
      // 25d: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: bipush 1
      // 263: dup
      // 264: pop2
      // 265: if_icmpge 291
      // 268: goto 278
      // 26b: ldc2_w -5135886672486925091
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: checkcast net/minecraft/class_151
      // 274: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 277: athrow
      // 278: ldc2_w -5150406122422370250
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 281: goto 29a
      // 284: ldc2_w -5135886672486925091
      // 287: lload 2
      // 288: pop2
      // 289: pop2
      // 28a: checkcast net/minecraft/class_151
      // 28d: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 290: athrow
      // 291: ldc2_w -5136525957915307200
      // 294: lload 2
      // 295: pop2
      // 296: pop2
      // 297: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 29a: ldc2_w -5140615672705694544
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: checkcast net/minecraft/class_1268
      // 2a3: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.ʯ (ILnet/minecraft/class_1268;)V
      // 2a6: return
      // 2a7: aload 1
      // 2a8: iload 4
      // 2aa: ifne 2ca
      // 2ad: ldc2_w -5149094450406151038
      // 2b0: lload 2
      // 2b1: pop2
      // 2b2: pop2
      // 2b3: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 2b6: goto 2c6
      // 2b9: ldc2_w -5135886672486925091
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast net/minecraft/class_151
      // 2c2: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c5: athrow
      // 2c6: ifeq 2d3
      // 2c9: aload 1
      // 2ca: ldc2_w -5136809381465669762
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 2d3: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 65910648484942L;
      long var10001 = 2326217917775909220L;
      var10001 = 2338733200492538383L;
      return this.Ҳ.getDisplayValue();
   }

   @Subscribe(
      stage = Stage.POST
   )
   private void Ȗ(C_F85F1A param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 25427883387847
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -13362814773682162
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -15438096929114669
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/events/game/C_F85F1A.ϩ ()Lnet/minecraft/class_1309;
      // 021: ldc2_w -12192141229830255
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02a: ldc2_w -13539817173916405
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 033: ldc2_w -17415591172692475
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 03c: iload 4
      // 03e: ifeq 06e
      // 041: ifeq 071
      // 044: goto 054
      // 047: ldc2_w -16705722671383648
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: aload 1
      // 055: ldc2_w -2338027838936065
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 05e: goto 06e
      // 061: ldc2_w -16705722671383648
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: ifne 072
      // 071: return
      // 072: aload 0
      // 073: dup
      // 074: ldc2_w -3408389262388020
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: invokevirtual org/rusherhack/client/impl/events/game/C_F85F1A.L ()Lnet/minecraft/class_1799;
      // 07d: astore 0
      // 07e: ldc2_w -3408389262388020
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual org/rusherhack/client/impl/events/game/C_F85F1A.L ()Lnet/minecraft/class_1799;
      // 087: ldc2_w -13276264288019716
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 090: astore 5
      // 092: aload 1
      // 093: aload 0
      // 094: ldc2_w -12580847847537309
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_1799
      // 09d: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.ˣ (Lnet/minecraft/class_1799;)Z
      // 0a0: iload 4
      // 0a2: ifeq 0ed
      // 0a5: ifne 0b9
      // 0a8: goto 0b8
      // 0ab: ldc2_w -16705722671383648
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: return
      // 0b9: aload 1
      // 0ba: iload 4
      // 0bc: ifeq 2fa
      // 0bf: ldc2_w -3933303801837106
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getfield org/rusherhack/client/impl/Module_9EA2A6.ր Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c8: ldc2_w -15769334683371624
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d1: checkcast java/lang/Boolean
      // 0d4: ldc2_w -2415914994828934
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0dd: goto 0ed
      // 0e0: ldc2_w -16705722671383648
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: ifeq 2f9
      // 0f0: aload 1
      // 0f1: ldc2_w -17647103844004115
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 0fa: ldc2_w -15769334683371624
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 103: ldc2_w -17511531668652641
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: getstatic org/rusherhack/client/impl/Enum_630B36.HUNGER Lorg/rusherhack/client/impl/Enum_630B36;
      // 10c: if_acmpeq 184
      // 10f: goto 11f
      // 112: ldc2_w -16705722671383648
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: aload 5
      // 121: ldc2_w -305249025388640
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: getstatic net/minecraft/class_1802.field_8463 Lnet/minecraft/class_1792;
      // 12a: iload 4
      // 12c: ifeq 16d
      // 12f: goto 13f
      // 132: ldc2_w -16705722671383648
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: checkcast net/minecraft/class_151
      // 13b: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13e: athrow
      // 13f: if_acmpeq 170
      // 142: goto 152
      // 145: ldc2_w -16705722671383648
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: checkcast net/minecraft/class_151
      // 14e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 151: athrow
      // 152: aload 5
      // 154: ldc2_w -1261215955766288
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getstatic net/minecraft/class_1802.field_8367 Lnet/minecraft/class_1792;
      // 15d: goto 16d
      // 160: ldc2_w -16705722671383648
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: if_acmpne 184
      // 170: bipush 1
      // 171: dup
      // 172: dup
      // 173: pop2
      // 174: goto 188
      // 177: ldc2_w -16705722671383648
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: bipush 0
      // 185: bipush 1
      // 186: dup
      // 187: pop2
      // 188: istore 0
      // 189: aload 1
      // 18a: ldc2_w -17647103844004115
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 193: ldc2_w -15769334683371624
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19c: ldc2_w -17964090721367896
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: getstatic org/rusherhack/client/impl/Enum_630B36.HEALTH Lorg/rusherhack/client/impl/Enum_630B36;
      // 1a5: if_acmpeq 1be
      // 1a8: bipush 3
      // 1a9: bipush 5
      // 1aa: iand
      // 1ab: dup
      // 1ac: dup
      // 1ad: pop2
      // 1ae: goto 1c2
      // 1b1: ldc2_w -16705722671383648
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast net/minecraft/class_151
      // 1ba: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bd: athrow
      // 1be: bipush 0
      // 1bf: bipush 1
      // 1c0: dup
      // 1c1: pop2
      // 1c2: istore 5
      // 1c4: ldc2_w -12192141229830255
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cd: ldc2_w -13539817173916405
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d6: ldc2_w -2115382293858469
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 1df: ldc_w 20.0
      // 1e2: fcmpl
      // 1e3: iload 4
      // 1e5: ifeq 212
      // 1e8: iflt 211
      // 1eb: goto 1fb
      // 1ee: ldc2_w -16705722671383648
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast net/minecraft/class_151
      // 1f7: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fa: athrow
      // 1fb: bipush 5
      // 1fc: bipush 2
      // 1fd: ishr
      // 1fe: dup
      // 1ff: dup
      // 200: pop2
      // 201: goto 215
      // 204: ldc2_w -16705722671383648
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: checkcast net/minecraft/class_151
      // 20d: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 210: athrow
      // 211: bipush 0
      // 212: bipush 1
      // 213: dup
      // 214: pop2
      // 215: istore 6
      // 217: ldc2_w -12192141229830255
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 220: ldc2_w -13539817173916405
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 229: ldc2_w -530594256549974
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: invokevirtual net/minecraft/class_1657.method_7344 ()Lnet/minecraft/class_1702;
      // 232: ldc2_w -14709760574727616
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: invokevirtual net/minecraft/class_1702.method_7586 ()I
      // 23b: sipush 3255
      // 23e: ldc2_w 2582866699441965106
      // 241: lload 2
      // 242: lxor
      // 243: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: bipush 1
      // 249: dup
      // 24a: pop2
      // 24b: iload 4
      // 24d: ifeq 27b
      // 250: if_icmplt 279
      // 253: goto 263
      // 256: ldc2_w -16705722671383648
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: checkcast net/minecraft/class_151
      // 25f: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 262: athrow
      // 263: bipush 4
      // 264: bipush 5
      // 265: ixor
      // 266: dup
      // 267: dup
      // 268: pop2
      // 269: goto 27d
      // 26c: ldc2_w -16705722671383648
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: checkcast net/minecraft/class_151
      // 275: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 278: athrow
      // 279: bipush 0
      // 27a: bipush 1
      // 27b: dup
      // 27c: pop2
      // 27d: istore 7
      // 27f: iload 0
      // 280: iload 4
      // 282: ifeq 2c4
      // 285: ifeq 2c2
      // 288: goto 298
      // 28b: ldc2_w -16705722671383648
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: checkcast net/minecraft/class_151
      // 294: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 297: athrow
      // 298: iload 6
      // 29a: iload 4
      // 29c: ifeq 2c4
      // 29f: goto 2af
      // 2a2: ldc2_w -16705722671383648
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: checkcast net/minecraft/class_151
      // 2ab: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ae: athrow
      // 2af: ifeq 303
      // 2b2: goto 2c2
      // 2b5: ldc2_w -16705722671383648
      // 2b8: lload 2
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: checkcast net/minecraft/class_151
      // 2be: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c1: athrow
      // 2c2: iload 5
      // 2c4: iload 4
      // 2c6: ifeq 2de
      // 2c9: ifeq 2e1
      // 2cc: goto 2dc
      // 2cf: ldc2_w -16705722671383648
      // 2d2: lload 2
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: checkcast net/minecraft/class_151
      // 2d8: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2db: athrow
      // 2dc: iload 7
      // 2de: ifeq 303
      // 2e1: aload 1
      // 2e2: ldc2_w -14795685670127613
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 2eb: return
      // 2ec: ldc2_w -16705722671383648
      // 2ef: lload 2
      // 2f0: pop2
      // 2f1: pop2
      // 2f2: checkcast net/minecraft/class_151
      // 2f5: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f8: athrow
      // 2f9: aload 1
      // 2fa: ldc2_w -14795685670127613
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Ŕ ()V
      // 303: return
   }

   private float Ñ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 03: ldc2_w 71260982312651
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7700259780019533058
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 7705896424785583292
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic net/minecraft/class_9334.field_50075 Lnet/minecraft/class_9331;
      // 21: ldc2_w 7695466772107544735
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: checkcast net/minecraft/class_9331
      // 2a: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 2f: checkcast net/minecraft/class_4174
      // 32: dup
      // 33: astore 0
      // 34: iload 4
      // 36: ifeq 5e
      // 39: ifnonnull 5d
      // 3c: goto 4c
      // 3f: ldc2_w 7694665856332672684
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: ldc_w -1.0
      // 4f: freturn
      // 50: ldc2_w 7694665856332672684
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: aload 0
      // 5e: ldc2_w 7700082352961666499
      // 61: lload 2
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual net/minecraft/class_4174.comp_2491 ()I
      // 67: i2f
      // 68: aload 0
      // 69: ldc2_w 7693699434144267338
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokevirtual net/minecraft/class_4174.comp_2492 ()F
      // 72: fmul
      // 73: freturn
   }

   public boolean Փ() {
      long var1 = a ^ 139659429441406L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      long var10002 = 8895319477993946881L;
      return this.ȫ((boolean)var10001);
   }

   private void Ŕ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 115211010603614
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7953209613070043246
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: iload 3
      // 016: ifne 29d
      // 019: ldc2_w 7948238333800963592
      // 01c: lload 1
      // 01d: pop2
      // 01e: pop2
      // 01f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 022: ldc2_w 7950712012553516178
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02b: ifnull 280
      // 02e: goto 03e
      // 031: ldc2_w 7952752017583909433
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w 7948238333800963592
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: ldc2_w 7950712012553516178
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 050: ldc2_w 7949900287757448227
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 059: dup
      // 05a: astore 0
      // 05b: ldc2_w 7952016719930071846
      // 05e: lload 1
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 064: iload 3
      // 065: ifne 0e1
      // 068: ifne 0e0
      // 06b: goto 07b
      // 06e: ldc2_w 7952752017583909433
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: ldc2_w 7948238333800963592
      // 07e: lload 1
      // 07f: pop2
      // 080: pop2
      // 081: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 084: ldc2_w 7950712012553516178
      // 087: lload 1
      // 088: pop2
      // 089: pop2
      // 08a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 08d: aload 0
      // 08e: ldc2_w 7947070647740631909
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 097: ldc2_w 7950895305178070071
      // 09a: lload 1
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_1792
      // 0a0: invokevirtual net/minecraft/class_1309.method_24518 (Lnet/minecraft/class_1792;)Z
      // 0a3: iload 3
      // 0a4: ifne 0e1
      // 0a7: goto 0b7
      // 0aa: ldc2_w 7952752017583909433
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: ifeq 0e0
      // 0ba: goto 0ca
      // 0bd: ldc2_w 7952752017583909433
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: bipush 3
      // 0cb: bipush 5
      // 0cc: iand
      // 0cd: dup
      // 0ce: dup
      // 0cf: pop2
      // 0d0: goto 0e4
      // 0d3: ldc2_w 7952752017583909433
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: bipush 0
      // 0e1: bipush 1
      // 0e2: dup
      // 0e3: pop2
      // 0e4: istore 5
      // 0e6: iload 5
      // 0e8: iload 3
      // 0e9: ifne 15e
      // 0ec: ifeq 12a
      // 0ef: goto 0ff
      // 0f2: ldc2_w 7952752017583909433
      // 0f5: lload 1
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast net/minecraft/class_151
      // 0fb: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fe: athrow
      // 0ff: ldc2_w 7948238333800963592
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 108: ldc2_w 7950712012553516178
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 111: ldc2_w 7947702855056788403
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual net/minecraft/class_1309.method_6075 ()V
      // 11a: goto 12a
      // 11d: ldc2_w 7952752017583909433
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: aload 4
      // 12c: iload 3
      // 12d: ifne 282
      // 130: ldc2_w 7954430988463788335
      // 133: lload 1
      // 134: pop2
      // 135: pop2
      // 136: getfield org/rusherhack/client/impl/Module_9EA2A6.Ӿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 139: ldc2_w 7952941564432672257
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 142: checkcast java/lang/Boolean
      // 145: ldc2_w 7957321042941470947
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14e: goto 15e
      // 151: ldc2_w 7952752017583909433
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: checkcast net/minecraft/class_151
      // 15a: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15d: athrow
      // 15e: ifeq 280
      // 161: aload 4
      // 163: iload 3
      // 164: ifne 282
      // 167: goto 177
      // 16a: ldc2_w 7952752017583909433
      // 16d: lload 1
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast net/minecraft/class_151
      // 173: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 176: athrow
      // 177: ldc2_w 7951560348793546879
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: getfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 180: bipush -1
      // 181: bipush 1
      // 182: dup
      // 183: pop2
      // 184: if_icmpeq 280
      // 187: goto 197
      // 18a: ldc2_w 7952752017583909433
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast net/minecraft/class_151
      // 193: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 196: athrow
      // 197: aload 4
      // 199: iload 3
      // 19a: ifne 254
      // 19d: goto 1ad
      // 1a0: ldc2_w 7952752017583909433
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: ldc2_w 7954855970836821631
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 1b6: bipush -1
      // 1b7: bipush 1
      // 1b8: dup
      // 1b9: pop2
      // 1ba: if_icmpeq 252
      // 1bd: goto 1cd
      // 1c0: ldc2_w 7952752017583909433
      // 1c3: lload 1
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: aload 4
      // 1cf: ldc2_w 7954855970836821631
      // 1d2: lload 1
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 1d8: istore 0
      // 1d9: ldc2_w 7948238333800963592
      // 1dc: lload 1
      // 1dd: pop2
      // 1de: pop2
      // 1df: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e2: ldc2_w 7950712012553516178
      // 1e5: lload 1
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1eb: ldc2_w 7951038911501026896
      // 1ee: lload 1
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: invokevirtual net/minecraft/class_1657.method_45015 ()Z
      // 1f4: iload 3
      // 1f5: ifne 239
      // 1f8: ifeq 238
      // 1fb: goto 20b
      // 1fe: ldc2_w 7952752017583909433
      // 201: lload 1
      // 202: pop2
      // 203: pop2
      // 204: checkcast net/minecraft/class_151
      // 207: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20a: athrow
      // 20b: iinc 0 -9
      // 20e: iload 0
      // 20f: ldc2_w 7948238333800963592
      // 212: lload 1
      // 213: pop2
      // 214: pop2
      // 215: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 218: ldc2_w 7950712012553516178
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 221: ldc2_w 7956515202907562139
      // 224: lload 1
      // 225: pop2
      // 226: pop2
      // 227: getfield net/minecraft/class_1657.field_7512 Lnet/minecraft/class_1703;
      // 22a: ldc2_w 7952655453037932284
      // 22d: lload 1
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast net/minecraft/class_1703
      // 233: invokestatic org/rusherhack/client/api/utils/ContainerUtils.getMenuSize (Lnet/minecraft/class_1703;)I
      // 236: iadd
      // 237: istore 0
      // 238: iload 0
      // 239: aload 4
      // 23b: ldc2_w 7951560348793546879
      // 23e: lload 1
      // 23f: pop2
      // 240: pop2
      // 241: getfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 244: ldc2_w 7956620614315092046
      // 247: lload 1
      // 248: pop2
      // 249: pop2
      // 24a: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 24d: aload 4
      // 24f: goto 267
      // 252: aload 4
      // 254: dup
      // 255: ldc2_w 7951560348793546879
      // 258: lload 1
      // 259: pop2
      // 25a: pop2
      // 25b: getfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 25e: ldc2_w 7957226186079982448
      // 261: lload 1
      // 262: pop2
      // 263: pop2
      // 264: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 267: aload 4
      // 269: bipush -1
      // 26a: bipush 1
      // 26b: dup
      // 26c: pop2
      // 26d: dup_x1
      // 26e: ldc2_w 7954855970836821631
      // 271: lload 1
      // 272: pop2
      // 273: pop2
      // 274: putfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 277: ldc2_w 7951560348793546879
      // 27a: lload 1
      // 27b: pop2
      // 27c: pop2
      // 27d: putfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 280: aload 4
      // 282: aconst_null
      // 283: aload 4
      // 285: bipush 5
      // 286: bipush 3
      // 287: ishr
      // 288: bipush 1
      // 289: dup
      // 28a: pop2
      // 28b: ldc2_w 7957524622466349670
      // 28e: lload 1
      // 28f: pop2
      // 290: pop2
      // 291: putfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 294: ldc2_w 7946745550583394581
      // 297: lload 1
      // 298: pop2
      // 299: pop2
      // 29a: putfield org/rusherhack/client/impl/Module_9EA2A6.ī Lnet/minecraft/class_1268;
      // 29d: return
   }

   public boolean ȫ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 15246905035354
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2424309803543906198
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -2423076113960246065
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 021: iload 4
      // 023: ifne 06c
      // 026: ifeq 06b
      // 029: goto 039
      // 02c: ldc2_w -2424699364567180739
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w -2419933356922746270
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/Module_9EA2A6.Ն Z
      // 043: iload 4
      // 045: ifne 12b
      // 048: goto 058
      // 04b: ldc2_w -2424699364567180739
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: ifne 117
      // 05b: goto 06b
      // 05e: ldc2_w -2424699364567180739
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: iload 0
      // 06c: iload 4
      // 06e: ifne 130
      // 071: ifne 12c
      // 074: goto 084
      // 077: ldc2_w -2424699364567180739
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: ldc2_w -2429210745844601332
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08d: ldc2_w -2426596434730466154
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 096: ldc2_w -2428402965735968038
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 09f: iload 4
      // 0a1: ifne 130
      // 0a4: goto 0b4
      // 0a7: ldc2_w -2424699364567180739
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: ifeq 12c
      // 0b7: goto 0c7
      // 0ba: ldc2_w -2424699364567180739
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 1
      // 0c8: ldc2_w -2429210745844601332
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d1: ldc2_w -2426596434730466154
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0da: ldc2_w -2425226720403962841
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 0e3: ldc2_w -2427907265962171138
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_1799
      // 0ec: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.ˣ (Lnet/minecraft/class_1799;)Z
      // 0ef: iload 4
      // 0f1: ifne 130
      // 0f4: goto 104
      // 0f7: ldc2_w -2424699364567180739
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: ifeq 12c
      // 107: goto 117
      // 10a: ldc2_w -2424699364567180739
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: bipush 1
      // 118: dup
      // 119: dup
      // 11a: pop2
      // 11b: goto 12b
      // 11e: ldc2_w -2424699364567180739
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: ireturn
      // 12c: bipush 0
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: ireturn
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 57049767728989L;
      int var10006 = 3 ^ 3;
      boolean var10008 = true;
      long var10007 = -4364668284600559771L;
      this.Ն = (boolean)var10006;
      long var10005 = -4374163111883580394L;
      this.ī = null;
      boolean var10004 = true;
      long var3 = -4366793504758686852L;
      this.Ҍ = -1;
      long var10002 = -4369963711619398276L;
      this.Ƕ = -1;
   }

   public Module_9EA2A6() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9EA2A6.a J
      // 003: ldc2_w 67618544177756
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5065332185004611989
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: aload 0
      // 012: dup
      // 013: sipush 5171
      // 016: ldc2_w 6101127789520803024
      // 019: lload 1
      // 01a: lxor
      // 01b: pop2
      // 01c: pop
      // 01d: ldc_w "AutoEat"
      // 020: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 023: sipush 2625
      // 026: ldc2_w 7335595129426201254
      // 029: lload 1
      // 02a: lxor
      // 02b: pop2
      // 02c: pop
      // 02d: ldc_w "Automatically eat when you are hungry"
      // 030: ldc2_w 5071759656357777479
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.PLAYER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 039: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 03c: new org/rusherhack/core/setting/EnumSetting
      // 03f: aload 0
      // 040: dup_x2
      // 041: dup
      // 042: pop2
      // 043: dup
      // 044: sipush 1967
      // 047: ldc2_w 3397027712602654549
      // 04a: lload 1
      // 04b: lxor
      // 04c: pop2
      // 04d: pop
      // 04e: ldc_w "<enc:787031a>"
      // 051: ldc2_w 5075221214767237670
      // 054: lload 1
      // 055: pop2
      // 056: pop2
      // 057: checkcast java/lang/String
      // 05a: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 05d: ldc2_w 5069613941304329220
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: getstatic org/rusherhack/client/impl/Enum_630B36.HUNGER Lorg/rusherhack/client/impl/Enum_630B36;
      // 066: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 069: putfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 06c: new org/rusherhack/core/setting/NumberSetting
      // 06f: aload 0
      // 070: dup
      // 071: pop2
      // 072: dup
      // 073: sipush 18201
      // 076: ldc2_w 5121151524017309664
      // 079: lload 1
      // 07a: lxor
      // 07b: pop2
      // 07c: pop
      // 07d: ldc_w "Lrj`au"
      // 080: ldc2_w 5072837208616097982
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: checkcast java/lang/String
      // 089: sipush 25448
      // 08c: ldc2_w 1423110249652477557
      // 08f: lload 1
      // 090: lxor
      // 091: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: ldc2_w 5070040681405881603
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a2: bipush 3
      // 0a3: bipush 3
      // 0a4: ixor
      // 0a5: bipush 1
      // 0a6: dup
      // 0a7: pop2
      // 0a8: ldc2_w 5070040681405881603
      // 0ab: lload 1
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b1: sipush 7404
      // 0b4: ldc2_w 8580200836588642815
      // 0b7: lload 1
      // 0b8: lxor
      // 0b9: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: bipush 1
      // 0bf: dup
      // 0c0: pop2
      // 0c1: ldc2_w 5070040681405881603
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ca: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0cd: ldc2_w 5068271883570874171
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/core/setting/NumberSetting.clampMax ()Lorg/rusherhack/core/setting/NumberSetting;
      // 0d6: aload 0
      // 0d7: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_9EA2A6;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_9EA2A6.lambda$new$0 ()Z, ()Z ]
      // 0dc: ldc2_w 5071394829498252627
      // 0df: lload 1
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast java/util/function/BooleanSupplier
      // 0e5: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 0e8: putfield org/rusherhack/client/impl/Module_9EA2A6.Բ Lorg/rusherhack/core/setting/NumberSetting;
      // 0eb: istore 3
      // 0ec: new org/rusherhack/core/setting/NumberSetting
      // 0ef: aload 0
      // 0f0: dup
      // 0f1: pop2
      // 0f2: dup
      // 0f3: sipush 10805
      // 0f6: ldc2_w 2723639184315050712
      // 0f9: lload 1
      // 0fa: lxor
      // 0fb: pop2
      // 0fc: pop
      // 0fd: ldc_w "<enc:1f0bf0d0>"
      // 100: ldc2_w 5075221214767237670
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: checkcast java/lang/String
      // 109: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 10c: sipush 24598
      // 10f: ldc2_w 650527780526972163
      // 112: lload 1
      // 113: lxor
      // 114: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: bipush 1
      // 11a: dup
      // 11b: pop2
      // 11c: ldc2_w 5070040681405881603
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 3
      // 126: bipush 4
      // 127: iand
      // 128: bipush 1
      // 129: dup
      // 12a: pop2
      // 12b: ldc2_w 5070040681405881603
      // 12e: lload 1
      // 12f: pop2
      // 130: pop2
      // 131: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 134: sipush 32471
      // 137: ldc2_w 566227552619250627
      // 13a: lload 1
      // 13b: lxor
      // 13c: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: bipush 1
      // 142: dup
      // 143: pop2
      // 144: ldc2_w 5070040681405881603
      // 147: lload 1
      // 148: pop2
      // 149: pop2
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 150: aload 0
      // 151: dup_x1
      // 152: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_9EA2A6;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_9EA2A6.lambda$new$1 ()Z, ()Z ]
      // 157: ldc2_w 5071394829498252627
      // 15a: lload 1
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast java/util/function/BooleanSupplier
      // 160: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 163: putfield org/rusherhack/client/impl/Module_9EA2A6.ζ Lorg/rusherhack/core/setting/NumberSetting;
      // 166: aload 0
      // 167: dup
      // 168: dup2
      // 169: dup2
      // 16a: new org/rusherhack/core/setting/BooleanSetting
      // 16d: aload 0
      // 16e: dup_x1
      // 16f: dup
      // 170: pop2
      // 171: dup
      // 172: sipush 24584
      // 175: ldc2_w 8741259387579212004
      // 178: lload 1
      // 179: lxor
      // 17a: pop2
      // 17b: pop
      // 17c: ldc_w "RjsmkBrhk"
      // 17f: ldc2_w 5072837208616097982
      // 182: lload 1
      // 183: pop2
      // 184: pop2
      // 185: checkcast java/lang/String
      // 188: sipush 31890
      // 18b: ldc2_w 2631817126900743287
      // 18e: lload 1
      // 18f: lxor
      // 190: pop2
      // 191: pop
      // 192: ldc_w "<enc:1c0d92e5>"
      // 195: ldc2_w 5075221214767237670
      // 198: lload 1
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast java/lang/String
      // 19e: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 1a1: bipush 3
      // 1a2: bipush 2
      // 1a3: ishr
      // 1a4: bipush 1
      // 1a5: dup
      // 1a6: pop2
      // 1a7: ldc2_w 5072075348686316744
      // 1aa: lload 1
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1b3: putfield org/rusherhack/client/impl/Module_9EA2A6.ր Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b6: new org/rusherhack/core/setting/BooleanSetting
      // 1b9: aload 0
      // 1ba: dup_x2
      // 1bb: dup
      // 1bc: pop2
      // 1bd: dup
      // 1be: sipush 4828
      // 1c1: ldc2_w 1152855692748837432
      // 1c4: lload 1
      // 1c5: lxor
      // 1c6: pop2
      // 1c7: pop
      // 1c8: ldc_w "Vbprvi"
      // 1cb: ldc2_w 5072837208616097982
      // 1ce: lload 1
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: checkcast java/lang/String
      // 1d4: sipush 4551
      // 1d7: ldc2_w 8521875766211563816
      // 1da: lload 1
      // 1db: lxor
      // 1dc: pop2
      // 1dd: pop
      // 1de: ldc_w "<enc:4c499190>"
      // 1e1: ldc2_w 5075221214767237670
      // 1e4: lload 1
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast java/lang/String
      // 1ea: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 1ed: bipush 4
      // 1ee: bipush 5
      // 1ef: ixor
      // 1f0: dup
      // 1f1: dup
      // 1f2: pop2
      // 1f3: ldc2_w 5072075348686316744
      // 1f6: lload 1
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1fc: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1ff: putfield org/rusherhack/client/impl/Module_9EA2A6.Ӿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 202: new org/rusherhack/core/setting/BooleanSetting
      // 205: aload 0
      // 206: dup
      // 207: pop2
      // 208: dup
      // 209: sipush 3596
      // 20c: ldc2_w 2381151071406542573
      // 20f: lload 1
      // 210: lxor
      // 211: pop2
      // 212: pop
      // 213: ldc_w "Njqaiphv~"
      // 216: ldc2_w 5072837208616097982
      // 219: lload 1
      // 21a: pop2
      // 21b: pop2
      // 21c: checkcast java/lang/String
      // 21f: bipush 5
      // 220: bipush 3
      // 221: ishr
      // 222: bipush 1
      // 223: dup
      // 224: pop2
      // 225: ldc2_w 5072075348686316744
      // 228: lload 1
      // 229: pop2
      // 22a: pop2
      // 22b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 22e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 231: putfield org/rusherhack/client/impl/Module_9EA2A6.Ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 234: new org/rusherhack/core/setting/BooleanSetting
      // 237: aload 0
      // 238: dup
      // 239: pop2
      // 23a: dup
      // 23b: sipush 21486
      // 23e: ldc2_w 6155770488200336144
      // 241: lload 1
      // 242: lxor
      // 243: pop2
      // 244: pop
      // 245: ldc_w "<enc:73e9d4d0>"
      // 248: ldc2_w 5075221214767237670
      // 24b: lload 1
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast java/lang/String
      // 251: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 254: sipush 9812
      // 257: ldc2_w 1626121711659116221
      // 25a: lload 1
      // 25b: lxor
      // 25c: pop2
      // 25d: pop
      // 25e: ldc_w "Plbj'ghjtqjmic'bhkc('eksf}t$amimtl'afpnj`$brbj'ma$~kr$ik'hhj`au$iab`'ph"
      // 261: ldc2_w 5072837208616097982
      // 264: lload 1
      // 265: pop2
      // 266: pop2
      // 267: checkcast java/lang/String
      // 26a: bipush 3
      // 26b: bipush 4
      // 26c: iand
      // 26d: bipush 1
      // 26e: dup
      // 26f: pop2
      // 270: ldc2_w 5072075348686316744
      // 273: lload 1
      // 274: pop2
      // 275: pop2
      // 276: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 279: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 27c: putfield org/rusherhack/client/impl/Module_9EA2A6.Ֆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 27f: new org/rusherhack/core/setting/BooleanSetting
      // 282: aload 0
      // 283: dup
      // 284: pop2
      // 285: dup
      // 286: sipush 1648
      // 289: ldc2_w 5516377113653135006
      // 28c: lload 1
      // 28d: lxor
      // 28e: pop2
      // 28f: pop
      // 290: ldc_w "<enc:3324270d>"
      // 293: ldc2_w 5075221214767237670
      // 296: lload 1
      // 297: pop2
      // 298: pop2
      // 299: checkcast java/lang/String
      // 29c: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 29f: bipush 3
      // 2a0: bipush 2
      // 2a1: ishr
      // 2a2: bipush 1
      // 2a3: dup
      // 2a4: pop2
      // 2a5: ldc2_w 5072075348686316744
      // 2a8: lload 1
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2ae: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2b1: putfield org/rusherhack/client/impl/Module_9EA2A6.Ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2b4: new org/rusherhack/core/setting/BooleanSetting
      // 2b7: aload 0
      // 2b8: dup
      // 2b9: pop2
      // 2ba: dup
      // 2bb: sipush 26280
      // 2be: ldc2_w 2777953281166321230
      // 2c1: lload 1
      // 2c2: lxor
      // 2c3: pop2
      // 2c4: pop
      // 2c5: ldc_w "ChhcaiEwtkat"
      // 2c8: ldc2_w 5072837208616097982
      // 2cb: lload 1
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: checkcast java/lang/String
      // 2d1: sipush 25092
      // 2d4: ldc2_w 643603813970256622
      // 2d7: lload 1
      // 2d8: lxor
      // 2d9: pop2
      // 2da: pop
      // 2db: ldc_w "<enc:434e0136>"
      // 2de: ldc2_w 5075221214767237670
      // 2e1: lload 1
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: checkcast java/lang/String
      // 2e7: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 2ea: bipush 3
      // 2eb: bipush 2
      // 2ec: ishr
      // 2ed: bipush 1
      // 2ee: dup
      // 2ef: pop2
      // 2f0: ldc2_w 5072075348686316744
      // 2f3: lload 1
      // 2f4: pop2
      // 2f5: pop2
      // 2f6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2f9: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2fc: putfield org/rusherhack/client/impl/Module_9EA2A6.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2ff: new org/rusherhack/core/setting/BooleanSetting
      // 302: aload 0
      // 303: dup
      // 304: pop2
      // 305: dup
      // 306: sipush 6604
      // 309: ldc2_w 5788545366032439598
      // 30c: lload 1
      // 30d: lxor
      // 30e: pop2
      // 30f: pop
      // 310: ldc_w "Equjnj`"
      // 313: ldc2_w 5072837208616097982
      // 316: lload 1
      // 317: pop2
      // 318: pop2
      // 319: checkcast java/lang/String
      // 31c: sipush 19258
      // 31f: ldc2_w 2672088749164301266
      // 322: lload 1
      // 323: lxor
      // 324: pop2
      // 325: pop
      // 326: ldc_w "<enc:438bcdde>"
      // 329: ldc2_w 5075221214767237670
      // 32c: lload 1
      // 32d: pop2
      // 32e: pop2
      // 32f: checkcast java/lang/String
      // 332: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 335: bipush 2
      // 336: bipush 5
      // 337: iand
      // 338: bipush 1
      // 339: dup
      // 33a: pop2
      // 33b: ldc2_w 5072075348686316744
      // 33e: lload 1
      // 33f: pop2
      // 340: pop2
      // 341: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 344: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 347: putfield org/rusherhack/client/impl/Module_9EA2A6.շ Lorg/rusherhack/core/setting/BooleanSetting;
      // 34a: new org/rusherhack/core/setting/BooleanSetting
      // 34d: aload 0
      // 34e: dup
      // 34f: pop2
      // 350: dup
      // 351: sipush 2358
      // 354: ldc2_w 512269682048289229
      // 357: lload 1
      // 358: lxor
      // 359: pop2
      // 35a: pop
      // 35b: ldc_w "Gokuqt"
      // 35e: ldc2_w 5072837208616097982
      // 361: lload 1
      // 362: pop2
      // 363: pop2
      // 364: checkcast java/lang/String
      // 367: bipush 3
      // 368: bipush 2
      // 369: ishr
      // 36a: bipush 1
      // 36b: dup
      // 36c: pop2
      // 36d: ldc2_w 5072075348686316744
      // 370: lload 1
      // 371: pop2
      // 372: pop2
      // 373: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 376: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 379: aload 0
      // 37a: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_9EA2A6;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_9EA2A6.lambda$new$2 ()Z, ()Z ]
      // 37f: ldc2_w 5068237167139467029
      // 382: lload 1
      // 383: pop2
      // 384: pop2
      // 385: checkcast java/util/function/BooleanSupplier
      // 388: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 38b: putfield org/rusherhack/client/impl/Module_9EA2A6.Ʒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 38e: new org/rusherhack/core/setting/BooleanSetting
      // 391: aload 0
      // 392: dup
      // 393: pop2
      // 394: dup
      // 395: sipush 16598
      // 398: ldc2_w 8603952146846023734
      // 39b: lload 1
      // 39c: lxor
      // 39d: pop2
      // 39e: pop
      // 39f: ldc_w "<enc:7ef9ce2b>"
      // 3a2: ldc2_w 5075221214767237670
      // 3a5: lload 1
      // 3a6: pop2
      // 3a7: pop2
      // 3a8: checkcast java/lang/String
      // 3ab: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 3ae: bipush 3
      // 3af: bipush 4
      // 3b0: iand
      // 3b1: bipush 1
      // 3b2: dup
      // 3b3: pop2
      // 3b4: ldc2_w 5072075348686316744
      // 3b7: lload 1
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3bd: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 3c0: aload 0
      // 3c1: dup_x1
      // 3c2: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_9EA2A6;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_9EA2A6.lambda$new$3 ()Z, ()Z ]
      // 3c7: ldc2_w 5068237167139467029
      // 3ca: lload 1
      // 3cb: pop2
      // 3cc: pop2
      // 3cd: checkcast java/util/function/BooleanSupplier
      // 3d0: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d3: putfield org/rusherhack/client/impl/Module_9EA2A6.զ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d6: bipush -1
      // 3d7: aload 0
      // 3d8: dup_x1
      // 3d9: dup_x2
      // 3da: bipush -1
      // 3db: new org/rusherhack/core/setting/BooleanSetting
      // 3de: aload 0
      // 3df: dup_x1
      // 3e0: dup
      // 3e1: pop2
      // 3e2: dup
      // 3e3: sipush 20777
      // 3e6: ldc2_w 1590543218591142353
      // 3e9: lload 1
      // 3ea: lxor
      // 3eb: pop2
      // 3ec: pop
      // 3ed: ldc_w "WerwbFfvnphjb"
      // 3f0: ldc2_w 5072837208616097982
      // 3f3: lload 1
      // 3f4: pop2
      // 3f5: pop2
      // 3f6: checkcast java/lang/String
      // 3f9: bipush 3
      // 3fa: bipush 5
      // 3fb: iand
      // 3fc: dup
      // 3fd: dup
      // 3fe: pop2
      // 3ff: ldc2_w 5072075348686316744
      // 402: lload 1
      // 403: pop2
      // 404: pop2
      // 405: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 408: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 40b: putfield org/rusherhack/client/impl/Module_9EA2A6.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 40e: bipush 1
      // 40f: dup
      // 410: pop2
      // 411: ldc2_w 5069869783851827325
      // 414: lload 1
      // 415: pop2
      // 416: pop2
      // 417: putfield org/rusherhack/client/impl/Module_9EA2A6.Ƕ I
      // 41a: bipush 1
      // 41b: dup
      // 41c: pop2
      // 41d: ldc2_w 5073031119445532285
      // 420: lload 1
      // 421: pop2
      // 422: pop2
      // 423: putfield org/rusherhack/client/impl/Module_9EA2A6.Ҍ I
      // 426: ldc2_w 5069778758563372118
      // 429: lload 1
      // 42a: pop2
      // 42b: pop2
      // 42c: putstatic org/rusherhack/client/impl/Module_9EA2A6.č Lorg/rusherhack/client/impl/Module_9EA2A6;
      // 42f: ldc2_w 5071424735575671001
      // 432: lload 1
      // 433: pop2
      // 434: pop2
      // 435: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 438: ldc2_w 5066550393502771347
      // 43b: lload 1
      // 43c: invokedynamic î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_95D639; bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: sipush 22759
      // 444: ldc2_w 3442188607104555020
      // 447: lload 1
      // 448: lxor
      // 449: pop2
      // 44a: pop
      // 44b: ldc_w "<enc:6cf782b6>"
      // 44e: ldc2_w 5075221214767237670
      // 451: lload 1
      // 452: pop2
      // 453: pop2
      // 454: checkcast java/lang/String
      // 457: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 45a: aload 0
      // 45b: dup_x1
      // 45c: invokedynamic getValue (Lorg/rusherhack/client/impl/Module_9EA2A6;)Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/Module_9EA2A6.lambda$new$4 ()Ljava/lang/Object;, ()Ljava/lang/Object; ]
      // 461: ldc2_w 5064315856222911353
      // 464: lload 1
      // 465: pop2
      // 466: pop2
      // 467: checkcast org/rusherhack/client/api/system/IFieldRegistry$Accessor
      // 46a: checkcast java/lang/String
      // 46d: invokevirtual org/rusherhack/client/impl/C_95D639.registerField (Ljava/lang/Object;Ljava/lang/String;Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor;)V
      // 470: aload 0
      // 471: ldc2_w 5068673198107038362
      // 474: lload 1
      // 475: pop2
      // 476: pop2
      // 477: getfield org/rusherhack/client/impl/Module_9EA2A6.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 47a: bipush 4
      // 47b: bipush 5
      // 47c: ixor
      // 47d: dup
      // 47e: dup
      // 47f: pop2
      // 480: anewarray 80
      // 483: bipush 1
      // 484: dup
      // 485: pop2
      // 486: dup
      // 487: bipush 3
      // 488: bipush 4
      // 489: iand
      // 48a: bipush 1
      // 48b: dup
      // 48c: pop2
      // 48d: aload 0
      // 48e: ldc2_w 5072125037709191810
      // 491: lload 1
      // 492: pop2
      // 493: pop2
      // 494: getfield org/rusherhack/client/impl/Module_9EA2A6.շ Lorg/rusherhack/core/setting/BooleanSetting;
      // 497: aastore
      // 498: ldc2_w 5075022377643656880
      // 49b: lload 1
      // 49c: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: aload 0
      // 4a2: sipush 26232
      // 4a5: ldc2_w 4151364690589342570
      // 4a8: lload 1
      // 4a9: lxor
      // 4aa: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: bipush 1
      // 4b0: dup
      // 4b1: pop2
      // 4b2: anewarray 80
      // 4b5: bipush 1
      // 4b6: dup
      // 4b7: pop2
      // 4b8: dup
      // 4b9: bipush 3
      // 4ba: bipush 4
      // 4bb: iand
      // 4bc: bipush 1
      // 4bd: dup
      // 4be: pop2
      // 4bf: aload 0
      // 4c0: ldc2_w 5069474637074331510
      // 4c3: lload 1
      // 4c4: pop2
      // 4c5: pop2
      // 4c6: getfield org/rusherhack/client/impl/Module_9EA2A6.Ҳ Lorg/rusherhack/core/setting/EnumSetting;
      // 4c9: aastore
      // 4ca: dup
      // 4cb: bipush 3
      // 4cc: bipush 1
      // 4cd: ishr
      // 4ce: dup
      // 4cf: dup
      // 4d0: pop2
      // 4d1: aload 0
      // 4d2: ldc2_w 5074437111322738173
      // 4d5: lload 1
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: getfield org/rusherhack/client/impl/Module_9EA2A6.Բ Lorg/rusherhack/core/setting/NumberSetting;
      // 4db: aastore
      // 4dc: dup
      // 4dd: bipush 2
      // 4de: bipush 1
      // 4df: dup
      // 4e0: pop2
      // 4e1: aload 0
      // 4e2: ldc2_w 5075399773299161486
      // 4e5: lload 1
      // 4e6: pop2
      // 4e7: pop2
      // 4e8: getfield org/rusherhack/client/impl/Module_9EA2A6.ζ Lorg/rusherhack/core/setting/NumberSetting;
      // 4eb: aastore
      // 4ec: dup
      // 4ed: bipush 3
      // 4ee: bipush 1
      // 4ef: dup
      // 4f0: pop2
      // 4f1: aload 0
      // 4f2: ldc2_w 5073635871234961493
      // 4f5: lload 1
      // 4f6: pop2
      // 4f7: pop2
      // 4f8: getfield org/rusherhack/client/impl/Module_9EA2A6.ր Lorg/rusherhack/core/setting/BooleanSetting;
      // 4fb: aastore
      // 4fc: dup
      // 4fd: bipush 4
      // 4fe: bipush 1
      // 4ff: dup
      // 500: pop2
      // 501: aload 0
      // 502: ldc2_w 5071481311310149933
      // 505: lload 1
      // 506: pop2
      // 507: pop2
      // 508: getfield org/rusherhack/client/impl/Module_9EA2A6.Ӿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 50b: aastore
      // 50c: dup
      // 50d: bipush 5
      // 50e: bipush 1
      // 50f: dup
      // 510: pop2
      // 511: aload 0
      // 512: ldc2_w 5070632750495757879
      // 515: lload 1
      // 516: pop2
      // 517: pop2
      // 518: getfield org/rusherhack/client/impl/Module_9EA2A6.Ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 51b: aastore
      // 51c: dup
      // 51d: sipush 19158
      // 520: ldc2_w 5528767245772191689
      // 523: lload 1
      // 524: lxor
      // 525: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: bipush 1
      // 52b: dup
      // 52c: pop2
      // 52d: aload 0
      // 52e: ldc2_w 5070496316719235177
      // 531: lload 1
      // 532: pop2
      // 533: pop2
      // 534: getfield org/rusherhack/client/impl/Module_9EA2A6.Ֆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 537: aastore
      // 538: dup
      // 539: sipush 31578
      // 53c: ldc2_w 5844241626187286080
      // 53f: lload 1
      // 540: lxor
      // 541: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: bipush 1
      // 547: dup
      // 548: pop2
      // 549: aload 0
      // 54a: ldc2_w 5066407544606065445
      // 54d: lload 1
      // 54e: pop2
      // 54f: pop2
      // 550: getfield org/rusherhack/client/impl/Module_9EA2A6.Ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 553: aastore
      // 554: dup
      // 555: sipush 28348
      // 558: ldc2_w 6830932768803607468
      // 55b: lload 1
      // 55c: lxor
      // 55d: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: bipush 1
      // 563: dup
      // 564: pop2
      // 565: aload 0
      // 566: ldc2_w 5068673198107038362
      // 569: lload 1
      // 56a: pop2
      // 56b: pop2
      // 56c: getfield org/rusherhack/client/impl/Module_9EA2A6.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 56f: aastore
      // 570: dup
      // 571: sipush 16223
      // 574: ldc2_w 5605686932686733897
      // 577: lload 1
      // 578: lxor
      // 579: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57e: bipush 1
      // 57f: dup
      // 580: pop2
      // 581: aload 0
      // 582: ldc2_w 5069970164209891599
      // 585: lload 1
      // 586: pop2
      // 587: pop2
      // 588: getfield org/rusherhack/client/impl/Module_9EA2A6.Ʒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 58b: aastore
      // 58c: dup
      // 58d: sipush 26588
      // 590: ldc2_w 4561693858891094720
      // 593: lload 1
      // 594: lxor
      // 595: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/Module_9EA2A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: bipush 1
      // 59b: dup
      // 59c: pop2
      // 59d: aload 0
      // 59e: ldc2_w 5075333273790410883
      // 5a1: lload 1
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: getfield org/rusherhack/client/impl/Module_9EA2A6.զ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5a7: aastore
      // 5a8: iload 3
      // 5a9: ifeq 600
      // 5ac: ldc2_w 5072595208288698870
      // 5af: lload 1
      // 5b0: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: ldc2_w 5066133949646698098
      // 5b8: lload 1
      // 5b9: pop2
      // 5ba: pop2
      // 5bb: getstatic org/rusherhack/client/џ.Ƴ Z
      // 5be: ifeq 609
      // 5c1: goto 5d1
      // 5c4: ldc2_w 5070926067083903547
      // 5c7: lload 1
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: checkcast net/minecraft/class_151
      // 5cd: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d0: athrow
      // 5d1: aload 0
      // 5d2: bipush 4
      // 5d3: bipush 5
      // 5d4: ixor
      // 5d5: dup
      // 5d6: dup
      // 5d7: pop2
      // 5d8: anewarray 80
      // 5db: bipush 1
      // 5dc: dup
      // 5dd: pop2
      // 5de: dup
      // 5df: bipush 3
      // 5e0: bipush 3
      // 5e1: ixor
      // 5e2: bipush 1
      // 5e3: dup
      // 5e4: pop2
      // 5e5: aload 0
      // 5e6: ldc2_w 5068771048044718558
      // 5e9: lload 1
      // 5ea: pop2
      // 5eb: pop2
      // 5ec: getfield org/rusherhack/client/impl/Module_9EA2A6.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5ef: aastore
      // 5f0: goto 600
      // 5f3: ldc2_w 5070926067083903547
      // 5f6: lload 1
      // 5f7: pop2
      // 5f8: pop2
      // 5f9: checkcast net/minecraft/class_151
      // 5fc: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5ff: athrow
      // 600: ldc2_w 5072595208288698870
      // 603: lload 1
      // 604: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9EA2A6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: iload 3
      // 60a: ifne 644
      // 60d: ldc2_w 5067027345715490249
      // 610: lload 1
      // 611: pop2
      // 612: pop2
      // 613: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 616: ifeq 63a
      // 619: goto 629
      // 61c: ldc2_w 5070926067083903547
      // 61f: lload 1
      // 620: pop2
      // 621: pop2
      // 622: checkcast net/minecraft/class_151
      // 625: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 628: athrow
      // 629: bipush 0
      // 62a: goto 63b
      // 62d: ldc2_w 5070926067083903547
      // 630: lload 1
      // 631: pop2
      // 632: pop2
      // 633: checkcast net/minecraft/class_151
      // 636: invokestatic org/rusherhack/client/impl/Module_9EA2A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 639: athrow
      // 63a: bipush 1
      // 63b: ldc2_w 5067291506520167076
      // 63e: lload 1
      // 63f: pop2
      // 640: pop2
      // 641: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 644: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 31121618293372L;
      long var10001 = -4147705268977253960L;
      this.Ŕ();
   }

   public static void ѫ(int var0) {
      Q = var0;
   }

   public static int Ō() {
      return Q;
   }

   public static int ς() {
      int var0 = Ō();

      try {
         return var0 == 0 ? 107 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var20 = a ^ 4603809736100L;
      b();
      long var10001 = -5646475697660898122L;
      ѫ(0);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[21];
      int var16 = 0;
      String var15 = "3Õ½\u0013\u0081\nÍ\u008b\u008cM\u0090¤\u000eÈzºµà²\u0095tà#ËÚ®R.¹\u0093@Í\u0095\u0092Øp\u0095ÚHt?tcü.Y<ò\u0015ºÁ\u009fP\n_[\f]\u0090.)Â¤\u007fô,Ð\u0083t]Å8 m\u008b\u0089\u0081³ÊÆF¯\u0080µeã\u0080èÚ1Ïaúü3É9çÈïz^-o_P¸úðÝäo\u001e³Ùê\u001f\u0099yÙ\u009dÏ:s\u009fq\u0087ôG(WÀ÷\u0091þ¿ðáá\u000e6ùkUÝÅ®êýÀòLv²\u0088ëýú.\u0006Î°\u0099ßmoé°¯@S\u009e0Âj\u0084á;\u0086ä\u009cÆÖ¢GópÛ;¬3aÝðD\u0014á\u0087[4á¡£ãè\u008d \u008cAX0.Jò\u0087»½Ý\nçVÅþíä;}»h ©ËïÔ\u0094\u000eHå\r[oáªL\u009aò×\u0090\u007fø\u0007Ì;Ë«\u0092«Ð\u008dÃÏ·\u00910\n\r@\u0095ò\u0087ÍJÔ¬2\u0015\u0010V\u00adr\u0014\u008b?t\u008eG\f#l\t\u0086-;£\u0005Ük>S\u0010nà@½v¢ÆevÜM 'ô\u001f¬8\u001eb^Á\u009a¼ú^´\u008bÂº@y\u0011å\u009c{ð\u0094ð:\u0015^»J`/ò`\u007f\u0090ÐW$¸$*\u001dm\"\u0013\u009be\u0087\u0096\u001b\u000eÓäÀÍÎ¹uD ÏW±Æö\bXxa¶Ql&XÌB\u009fÝÆg`~\u0086\u009b\u0001e^s\u000e\u000fèu\u0010j\u009d\u009c}\u0014é\u0099{èÔÀ'5àwÍ\u0010\u0011à¨®\u001f%ÂÑ\u0099¤\u00adM\u0018\u0007¶G\u0010Î\u0015>Þ\u000f|Ú#{»\u008aÁL¼\u001d\u0004  \u001eò\u001e\u0018Ñ\u0004=\tÎÛÛý\u0083\u009e\u001f\u0081\u001a17¾\u0018\u0099\u001d'Ô={sò«> \u0001tÊ,ON!d9M×¤z$\u0002\u000b¤\u0013[\r\tÙÑ\u0097VQ\u0007\r7\u0086\"\u000f q\u009d\u008a÷\u000f=öíÉ\u000fÍ¿Äû\u00147è\u00935\u007fÕ\u0011½«¢\rDz\u009abÌ\u008d@Ëµb7\u0006y\u0001E\u0085\u007fð_|´(Ù\u009b#Aèx®\ng{µ4V`\u009bI&\u009f\u0014\u0097ÒÀEÚ\u000bv\u0012B©ä»\\1¥tY®\u00805Ræ2\r´ï\u009ee\u0096,\u0010[\u0004¿ÎîË6N\u0011s¿\u0082O\u009eOâXd\\¤\f\u009f\u0081³v\u0097Ð¿\u008e²<KQéÔ|kevy\u000b®g\u0094\u0004\u0006%|«\u0018\u0017\u001f¦Hû\u001f¤:ÿ\u008c\u000f\r=çy³M\u0010´â#Wôï©4å×pä5+ø\u008a\u008d#eÙhÚ\u0086?´SÉ(\u001f\u0006Ël_áÊJc\u0010ß\"g\u000f\u001fb\u001fÀ R;a¸ôO±\u0010\u0011WxG\u0003\u001e\u009b\u009e\u0097ï\u0097È\u008dü\u009aJ\u0018sRï2Á\u000fçÉéÈ.\u008b\"î\u0000¹\"uÁ\u0012¦fí\u009b";
      int var17 = "3Õ½\u0013\u0081\nÍ\u008b\u008cM\u0090¤\u000eÈzºµà²\u0095tà#ËÚ®R.¹\u0093@Í\u0095\u0092Øp\u0095ÚHt?tcü.Y<ò\u0015ºÁ\u009fP\n_[\f]\u0090.)Â¤\u007fô,Ð\u0083t]Å8 m\u008b\u0089\u0081³ÊÆF¯\u0080µeã\u0080èÚ1Ïaúü3É9çÈïz^-o_P¸úðÝäo\u001e³Ùê\u001f\u0099yÙ\u009dÏ:s\u009fq\u0087ôG(WÀ÷\u0091þ¿ðáá\u000e6ùkUÝÅ®êýÀòLv²\u0088ëýú.\u0006Î°\u0099ßmoé°¯@S\u009e0Âj\u0084á;\u0086ä\u009cÆÖ¢GópÛ;¬3aÝðD\u0014á\u0087[4á¡£ãè\u008d \u008cAX0.Jò\u0087»½Ý\nçVÅþíä;}»h ©ËïÔ\u0094\u000eHå\r[oáªL\u009aò×\u0090\u007fø\u0007Ì;Ë«\u0092«Ð\u008dÃÏ·\u00910\n\r@\u0095ò\u0087ÍJÔ¬2\u0015\u0010V\u00adr\u0014\u008b?t\u008eG\f#l\t\u0086-;£\u0005Ük>S\u0010nà@½v¢ÆevÜM 'ô\u001f¬8\u001eb^Á\u009a¼ú^´\u008bÂº@y\u0011å\u009c{ð\u0094ð:\u0015^»J`/ò`\u007f\u0090ÐW$¸$*\u001dm\"\u0013\u009be\u0087\u0096\u001b\u000eÓäÀÍÎ¹uD ÏW±Æö\bXxa¶Ql&XÌB\u009fÝÆg`~\u0086\u009b\u0001e^s\u000e\u000fèu\u0010j\u009d\u009c}\u0014é\u0099{èÔÀ'5àwÍ\u0010\u0011à¨®\u001f%ÂÑ\u0099¤\u00adM\u0018\u0007¶G\u0010Î\u0015>Þ\u000f|Ú#{»\u008aÁL¼\u001d\u0004  \u001eò\u001e\u0018Ñ\u0004=\tÎÛÛý\u0083\u009e\u001f\u0081\u001a17¾\u0018\u0099\u001d'Ô={sò«> \u0001tÊ,ON!d9M×¤z$\u0002\u000b¤\u0013[\r\tÙÑ\u0097VQ\u0007\r7\u0086\"\u000f q\u009d\u008a÷\u000f=öíÉ\u000fÍ¿Äû\u00147è\u00935\u007fÕ\u0011½«¢\rDz\u009abÌ\u008d@Ëµb7\u0006y\u0001E\u0085\u007fð_|´(Ù\u009b#Aèx®\ng{µ4V`\u009bI&\u009f\u0014\u0097ÒÀEÚ\u000bv\u0012B©ä»\\1¥tY®\u00805Ræ2\r´ï\u009ee\u0096,\u0010[\u0004¿ÎîË6N\u0011s¿\u0082O\u009eOâXd\\¤\f\u009f\u0081³v\u0097Ð¿\u008e²<KQéÔ|kevy\u000b®g\u0094\u0004\u0006%|«\u0018\u0017\u001f¦Hû\u001f¤:ÿ\u008c\u000f\r=çy³M\u0010´â#Wôï©4å×pä5+ø\u008a\u008d#eÙhÚ\u0086?´SÉ(\u001f\u0006Ël_áÊJc\u0010ß\"g\u000f\u001fb\u001fÀ R;a¸ôO±\u0010\u0011WxG\u0003\u001e\u009b\u009e\u0097ï\u0097È\u008dü\u009aJ\u0018sRï2Á\u000fçÉéÈ.\u008b\"î\u0000¹\"uÁ\u0012¦fí\u009b"
         .length();
      char var14 = 'H';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         byte var29 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var29) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[21];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[16];
                     int var3 = 0;
                     String var4 = "[°É\u0089Îb¸\u0096¾\u0010:]#\u0087\u0010/\u0015ÈÑ_\u009ftîÕz_½AÓãþs©§H2\bòR\u00874¬~\u0098m\u0086=hPæ§ôÃ|\u0001\u009b\u0003Ûßz\u001a\u0019¡\u0015QV\u0095_À\u0082GÁ¹e\u0086\u0099f\u0014\u001f\u0097üïÙP>íÐû\u0087Ï\u0080\b*©\u0002T)\u001df´«hS\u00897\u009bÛì\"gôá";
                     int var5 = "[°É\u0089Îb¸\u0096¾\u0010:]#\u0087\u0010/\u0015ÈÑ_\u009ftîÕz_½AÓãþs©§H2\bòR\u00874¬~\u0098m\u0086=hPæ§ôÃ|\u0001\u009b\u0003Ûßz\u001a\u0019¡\u0015QV\u0095_À\u0082GÁ¹e\u0086\u0099f\u0014\u001f\u0097üïÙP>íÐû\u0087Ï\u0080\b*©\u0002T)\u001df´«hS\u00897\u009bÛì\"gôá"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        byte var33 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        int var34 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var34] = var46;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[16];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var34] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "/RxÆÉ\u008e5ç\u001fËÓ\u0090\u00151\u0004\u0098";
                                 var5 = "/RxÆÉ\u008e5ç\u001fËÓ\u0090\u00151\u0004\u0098".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var34 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "ð?ã&Eæ\u001cmÂ2\u009a}C¬/r\u0010\u008b9è\u0094H|ÙÊ){À\u0099³Pbc";
                  var17 = "ð?ã&Eæ\u001cmÂ2\u009a}C¬/r\u0010\u008b9è\u0094H|ÙÊ){À\u0099³Pbc".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var29 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1680;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_9EA2A6", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9EA2A6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31589;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_9EA2A6", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9EA2A6" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 28;
               case 1 -> 42;
               case 2 -> 62;
               case 3 -> 55;
               case 4 -> 51;
               case 5 -> 11;
               case 6 -> 13;
               case 7 -> 25;
               case 8 -> 2;
               case 9 -> 58;
               case 10 -> 18;
               case 11 -> 17;
               case 12 -> 1;
               case 13 -> 38;
               case 14 -> 35;
               case 15 -> 54;
               case 16 -> 7;
               case 17 -> 0;
               case 18 -> 24;
               case 19 -> 9;
               case 20 -> 3;
               case 21 -> 8;
               case 22 -> 19;
               case 23 -> 23;
               case 24 -> 33;
               case 25 -> 32;
               case 26 -> 41;
               case 27 -> 36;
               case 28 -> 16;
               case 29 -> 6;
               case 30 -> 30;
               case 31 -> 14;
               case 32 -> 48;
               case 33 -> 22;
               case 34 -> 57;
               case 35 -> 52;
               case 36 -> 31;
               case 37 -> 56;
               case 38 -> 50;
               case 39 -> 27;
               case 40 -> 10;
               case 41 -> 26;
               case 42 -> 63;
               case 43 -> 49;
               case 44 -> 46;
               case 45 -> 12;
               case 46 -> 39;
               case 47 -> 37;
               case 48 -> 15;
               case 49 -> 60;
               case 50 -> 21;
               case 51 -> 20;
               case 52 -> 29;
               case 53 -> 53;
               case 54 -> 47;
               case 55 -> 4;
               case 56 -> 5;
               case 57 -> 45;
               case 58 -> 61;
               case 59 -> 44;
               case 60 -> 40;
               case 61 -> 34;
               case 62 -> 59;
               default -> 43;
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
      j[0] = "\u0018j\u0004wf\u001d\u0004p\u0006+|\t\u0014sM:x\u0001\u0012v\u0017w}\u0005\u0007tMɁ";
      j[1] = "\u00130%\u0014'\u0010\u001302H+\u001f\t{2V+\n\u000e\n`\u000f{";
      j[2] = "~_m\tP[bEoUJOrF$DNGtC~\tKCaA$ɿ";
      j[3] = "SC/q4MOY--.Y_Zf<)JY\u001f;:2LU_/q\u0015]HE!1!";
      j[4] = "\u001e\u000f-:H9\u0015\u0000<u)7\u001e\u000b8/";
      j[5] = "{~Q\u0000asgdS\\{gwg\u0018M|tq\"EKgr}bQ\u0000VhaaeKgr}bQ";
      j[6] = "\u001e\u0005D\u0011\tN\u0002\u001fFM\u0013Z\u0012\u001c\r\\\u0017R\u0014\u0019W\u0011\u0012V\u0001\u001b\rZ\r^\u001f\u0003P\u0011\u001cZ\u001c\u0012\rŜ";
      j[7] = "sR;I\u0018usR,\u0015\u0014zi\u0019,\u000b\u0014onh~PL%";
      j[8] = void.class;
      k[8] = "java/lang/Void";
      j[9] = "[R~1[\u0003[RimW\fA\u0019isW\u0019Fh;(\u0006X";
      j[10] = int.class;
      k[10] = "java/lang/Integer";
      j[11] = "{tR\u00195mgnPE/ywm\u001bT(jq(FR3l}hR\u0019\u0005w{jPV)KqrA^)\u007f";
      j[12] = boolean.class;
      k[12] = "java/lang/Boolean";
      j[13] = "\u0015)y}|0\u0015)n!p?\u000fbn?p*\b\u0013:g'";
      j[14] = float.class;
      k[14] = "java/lang/Float";
      j[15] = "\u0012}}9 ^\u0012}je,Q\b6j{,D\u000fG:&}";
      j[16] = "X=or4AX=x.8NBvx08[E\u0007*oi\u0011";
      j[17] = "\u001d/SHC5\u0016 B\u0007/6\u0018\"@H\u0003";
      j[18] = "O27\bMCO2 TALUy JAYR\br\u001e\u0010\u0018";
      j[19] = "~>\u0006\u0015 y~>\u0011I,vdu\u0011W,cc\u0004C\ft\"";
      j[20] = "\"i]`~\u0016>s_<d\u0002.p\u0014-`\n(uN`m\u0013$5}\"c\u0001,wI";
      j[21] = "\u0006+\u00167\u0004!\r$\u0007xy9\u001e#\u000e1";
      j[22] = "\u007f3NQ\u0012\u000bt<_\u001ez\u000bz3L";
      j[23] = "*\f\u000e~h9*\f\u0019\"d60G\u0019<d#76Kg5c";
      j[24] = "V>p\u0005\u00152V>gY\u0019=LugG\u0019(K\u00045\u001cJh";
      j[25] = "`\rz \u0016h|\u0017x|\f|l\u00143m\btj\u0011i \u0005mfQhz\rq|QT`\u0012xa\u000br|\u001dH{\u0016q}";
      j[26] = "\u0000B};\u0011k\u001cX\u007fg\u000b\u007f\f[4v\u000fw\n^n;\u0002n\u0006\u001eoa\nr\u001c\u001eYz\rj\u000eYtp\u0011K\u001bYvf";
      j[27] = "2 C\u0013a&2 TOm)(kTQm</\u001a\u0006\u000f:w";
      j[28] = ">%\u001b=\u0012\u0017\"?\u0019a\b\u00032<Rp\f\u000b49\b=\u0001\u00128y\u001dp\u0003\u0007\"$\u0013a\u0013L49\bz\u0014\u001b\u007f\u001e1z\u0018\u000b?\u001b\u0013p\u0001\u000e\u0001;\u001dj\u0005\u0010";
      j[29] = "\u001eT9\u00130#\u001eT.O<,\u0004\u001f.Q<9\u0003nz\bj";
      j[30] = "(`\u001dfXG(`\n:TH2+\n$T]5Z^}\f";
      j[31] = "2lEr\u0007Q2lR.\u000b^('R0\u000bK/V\u0007o\\";
      j[32] = "p\u000bn9\n\u0013p\u000bye\u0006\u001cj@y{\u0006\tm1+!RM";
      j[33] = ",r\u00117P ,r\u0006k\\/69\u0006u\\:1HT+\u000bp";
      j[34] = "\r()\u0013ae\r(>Omj\u0017c>Qm\u007f\u0010\u0012l\u000f:5G.1\\\u007f\u007f<te\u000b<";
      j[35] = "-q\u000fY\bN-q\u0018\u0005\u0004A7:\u0018\u001b\u0004T0KJES\u001egw\u0017\u0016\u0016T\u001c-CAT";
      j[36] = "50umt\u000350b1x\f/{b/x\u0019(\n2r,";
      j[37] = "\u000bi\u0015\u0005R\u001d\u000bi\u0002Y^\u0012\u0011\"\u0002G^\u0007\u0016SR\u001b\u000b";
      j[38] = "X\t\f\u000fN\u0018F\u0001\u0016@\u0003\u0002\\\u000b\u000f\u001c\u0012\b\\\u001cT\u000f\u0014\u0002_\u0001\u0019@!\u0019]\u0005\u0013\r)\u0003F\r\u001d\u000b\u0012";
      j[39] = "YNJA*zRA[\u000eMxGJ[Ev";
      j[40] = "\u0015&M$CN\u000b.Wk\u000eT\u0011$N7\u001f^\u00113\u0015$\u0019T\u0012.Xk,O\u0010*R&?^\u0019\"I \u0003X\u001a";
      j[41] = "+\u0013.tbn5\u001b4;*n/\u0011,|#uo\"*p(r\"\u0013,p";
      j[42] = "S\\9<;\u0018MT#sV\u0002TM./t\u0019VO";
      j[43] = "2[\n7~t.A\bkd`>BCz`h8G\u00197el-ECȫ";
      j[44] = "/Q\u0016?C#3K\u0014cY7#H_r]?%M\u0005?X;0O_ǡ";
      j[45] = "%Y\u0014\u0007nT%Y\u0003[b[?\u0012\u0003EbN8cQ\u001b:\n";
      j[46] = "v\\hGU\u0012v\\\u007f\u001bY\u001dl\u0017\u007f\u0005Y\bkf-P\u000bO";
      j[47] = "R\u000f1Vt\u0003N\u00153\nn\u0017^\u0016x\u001bj\u001fX\u0013\"Vo\u001bM\u0011xǕ";
      j[48] = "\u001aimfA>\u0004aw)\t>\u001ekon\u0000%^JrA\u001a%\u0013|rh\u0001";
      j[49] = "\u000bpydRs\u000bpn8^|\u0011;n&^i\u0016J4y\f+";
      j[50] = "\u0002\u0016@\r\"\u0002\u0002\u0016WQ.\r\u0018]WO.\u0018\u001f,\r\u0010|_";
      j[51] = "@3re\bj@3e9\u0004eZxe'\u0004p]\t2zR7";
      j[52] = "t:QA\u00018h S\u001d\u001b,x#\u0018\f\u001f$~&BA\u0012=rfP\n\u00129n:SA\u001e\"\u007f=Z\n]\u0019t/Q\u0003\u0016,y$S\"\u001c)n$S";
      j[53] = ",x\tr\u000e\u00190b\u000b.\u0014\r a@?\u0013\u001e&$\u000b*\u0019\u00027$\u001a%\f\tmO\u00189\u0012\u0018\u0000k\u0000?\u0019\u0000/k\f0\u0019";
      j[54] = "A[wj'khbkp%7rv{sn&ue}63 ncqv'kIrll)+},";
      j[55] = "7\u000b\u0012yP4+\u0011\u0010%J ;\u0012[4N(=\u0017\u0001yK,(\u0015[ϟ";
      j[56] = "Z)(uOyF3*)UmV0a8R~Pu<>Ix\\5(usyX9*)niA/&5Z";
      j[57] = "\u001aRX:cd\u0004ZBu+d\u001ePZ2\"\u007f^qA4!t\u0011]}.=a\u001cZK)";
      j[58] = "\u0010:z\u001c+F\f x@1R\u001c#3Q5Z\u001a&i\u001c8C\u0016f{W8G\n:x\u001c4\\\u001b=qWw~\u0010,h^<";
      j[59] = "eo-fN\u007fLV1|L#VB!\u007f\u00072QQ':Z4JW+zN\u007fmF6`@?Y\u0018";
      j[60] = "?[H\u000e?\u0005#AJR%\u00113B\u0001C!\u00195G[\u000eВ";
      j[61] = "T\";%PqH89yJeX;rhNm^>(%KiK<rƣ";
      j[62] = "Kmp49GWwrh#SGt9y'[Aqc4*BM1q\u007f*FQmr4&]@j{\u007fe\u007fK{bv.qEkr}$@]";
      j[63] = "\u007fntPjqctv\fpesw=\u001dtmurgPyty2`\u0007kpuq=7^mupw,}cyog\fa Q\u007fp\u001bkw\u007fn";
      j[64] = ">\u0005x0\f\u0003\"\u001fzl\u0016\u00172\u001c1}\u0012\u001f4\u0019k0\u001f\u00068Ym{\u0010\u00124\u00051Z\f\u0017&:pz\u001b";
      j[65] = "\u0019T\t\u0018\u0005T\u0007\\\u0013WgH\u0000A";
      j[66] = "F\u0019K[b~X\u0011Q\u0014\u0005\u007fI\n\\N#y";
      j[67] = "o\rn.?dd\u0002\u007fa\\iq\u0004";
      j[68] = "e9\u001bLL8e9\f\u0010@7\u007fr\f\u000e@\"x\u0003^P\u0018`";
      j[69] = "\u001c\tX@o-\u001c\tO\u001cc\"\u0006BO\u0002c7\u00013\u001aV:t";
      j[70] = "Ki-\u0014JNUa7['TMd>\u0016\u0010RNf";
      j[71] = "_b\u001d2=\u000b_b\nn1\u0004E)\np1\u0011BXX.iQ";
      j[72] = "74\u0000:x?74\u0017ft0-\u007f\u0017xt%*\u000eE&,b";
      j[73] = "\n-\t%@L\n-\u001eyLC\u0010f\u001egLV\u0017\u0017L;\u001c\u0017P";
      j[74] = "T?*\u001e'\u0014T?=B+\u001bNt=\\+\u000eI\u0005o\u0000{N\b";
      j[75] = "|h<\u0006~I=n'\u000f\u0011<@<x\u0005n\u0012!m&\u0007ux";
      j[76] = "%t8a\u0017\u0017sc!\u0001֮y#b4:W\u0019v=89";
      j[77] = "f=\u000enwy)2\bq\r-6a\u0011~Z|j5O\u0012bs8o\u000emg1(b";
      j[78] = "\u0015\u0003X\u001eD\\FA_G(Z\u0017\rE@DhAO\u001f\u001e\u0011?E\u0015\u0015\u0019YB\u0006\u0016GX(\u000f\n\u0014\u001dZKU\u001f\tX'";
      j[79] = "^*N\u000e<\u001f\u000e>]\u0012G\nA1\\+#\u0016B#$O#A\u0000)Y\f \u0013AX\u001b\u0014wOO%X\u0017%\u000e>eX\u001e&\u000fOcJ\u0010|q";
      j[80] = "\u000e`u\u0016.sQv2\u0014CuXg\u0016\u0005)GYw1\u0019%sO\u000btE(fO6-\u0004 d]\u000bp\u0004-}Jzv\u0016#'4";
      j[81] = "H\u001b\u001b\u0002'jJ\u0019\u0007\u0000]:J\u0015\u0005\r\nh\u0013A[a>+YI\u001c\b#(\u0016\n";
      j[82] = "Kxx7#9\u0006:#w\u001cΫ6v8,$!U,-1a\\";
      j[83] = "iD\u0005\u00003qa\u0002\r\u0001:\u0017(~X\u000e++?GL\u0019o{P\u0013P\u0013oxi\u0007GW?\u0017";
      j[84] = "\u0019P\u0001i\u0003 OG\u0018\t՜N\u001fF\r2C.J\u0019\u00011";
      j[85] = "SsWIN\n\u0005dN)ρdS8UJAZ\u0007bDI\u001e";
      j[86] = "'U/C\u0007\bhZ)\\}W{\u00184X\u0011e(\\k\u000e}\u000f)\u0004+U\u001c^w\u00060?";
      j[87] = "oMD,\u0015\u0012?YW0n\u0007bCn5\u0012\u0016fEu6\t\u0000\u000f\u0000JbP\rrCI0\u0011|2C@3\u0010\r4QNin";
      j[88] = "F\u0005\u0006jLc\u0010\u0012\u001f\nՇ\rFN\u0004iC3\u0012\u0014\u0015j\u001c";
      j[89] = "S$y\u0004[\u001e\\(/\u0012e\u0019_.!\u0015\f\u0015f !\u0005\bs\b9 @\u0018\u0010R,=\u0005e";
      j[90] = "!\r*\u0011:\u001fw\u001a3qՅq(\f3Iv\u0012r\u0019.\f";
      j[91] = "\\qmmb[Nu|e]_Uh{~'Y2<\u007fo9USk:r?4\u0003q{s<UT4fu]\u000bV==f HUo|\u0017";
      j[92] = "$!\u0000,:T%<FvSZ%4\u0007@i\u0000z`\u007fp2X-*\u0007t#\u000b~Q";
      j[93] = "\u0017aJp\u001fUXnLoe\nK,Qk\t8\u0018h\b=e\r\u001f3_3\u0005_@!K\fX\u0013H1O}^\u0001Fk1";
      j[94] = "\fO{\u0017O\fC@}\b5SP\u0002`\fYa\u0003G8W5T\u0004\u001dnTU\u0006[\u000fzk\bJS\u001f~\u001a\u000eX]E\u0000";
      j[95] = "\u0018\n\u0000\\DU\u001d\u0005\\\u0015)T\u000e\u001f`_WN\\\u000f\u000b\u0015\u0011U\\c]\u0019GN\u001d\u0012[\u000bI\u0014c";
      j[96] = ",l8d;\\ne>j;>pd:\u001adZ%;-g'Ywz\\%?\u000e+t!f<\\j\u0005c~k\u0000dx }9A\u0015";
      j[97] = "4 \u001c\u00176\u00041/@^[\u0011\"5|\u0014%\u001fp%\u0017^c\u0004pI";
      j[98] = "2\u00101ChVjTkJ{+Sk\u001ayWq\u000b\u0016lJqYvN(\u0010xJ";
      j[99] = "e)`A=Zlx`^n!9.eB1M\u000b~$\u001dm!l3|\u001a+B6&a_V";
      j[100] = "*3LV\u0010`{mNMzdzpLN\u0016V*3\u001c\u0013D\u0001fm@I\u00170~q\u0016\u0013z1gi\u0014T\u0019krtQ)";
      j[101] = "LEgzs\u0018\u0003Jae\tG\u0010\b|aeuCL'<\t\u0013\u0001\fxghDD\u0011~\u0006";
      j[102] = "\u0000X\u0002\t\u0019y\u000fTT\u001f'j\u0002QC\u0018`zk\u0005N\u0010\u001fi\b_[\rZ\u0014\u0000X\u0002\t\u0019y\u000fTT\u001f'";
      j[103] = "k}~w%]=jg\u0017ի3mkr,eS84~/";
      j[104] = "c$\u00173Qw1{\u0005'ny`p\u001019*1%D]\f.bsK=^qpg";
      j[105] = "aUC_\u0011leD\u0010\fjzgYN\\=)<\b\u0010\u000fjsg]EK\u0012wv\u000e\u0016";
      j[106] = "\u0002b*98?\u0002k&1W>\bt(l\u0000`R's\u0000;3\u0011s<eh0\u0000$";
      j[107] = "uX\u001a\u001f1Yn\u0018Z\u001f\nʧ\u0005R\u0011D2\\f\b\u0004Yw!";
      j[108] = "YvK\u0014u@\r,Z\u0017*~\u001b!I)*\u0005\u0001&T\u0013*\u0002\u0011L\fL4F\u001as\u0005\u000bv\u0002\fL\fM5\u001d^rX\u0017$\u001e\u0001L";
      j[109] = "ZK\u0018X4~\u001eK\u0000Z~\u0015ΫvP\u001e~nX\u001d\u0014\u001efl\u0012";
      j[110] = "g:,\u0006M+1-5fҊEa, ]\r%4s,^";
      j[111] = "|B\"~\u0015:3M$aoe \u000f9e\u0003WsKd3o9&\u0019$yWd&\teao0=\u0016a\u007f\fj(\u000b$\u0002";
      j[112] = "]h\u001dG\u0019fMl\u0002\u0015fvFn\u001d\u0017\u001cp!1\u001b\u001fYqJ{]\u0004Y\u001d\u001bu\u0004A\nvQ3\u001fAf\"E;[\u000f\u001baFi\u001a~";
      j[113] = "?|\f\u0001\u001d\u00059*\u001fBL<*L\r\u001d]\u0000iu\u0019\n\u0019P\u0006!\u0005\u0000\u0019S?5\u0012DI<";
      j[114] = "\u001b\u0012vQ\u000f~D[x\u0003pn\u0015WL\u0014\u0011g\u0017jm\u0002\u0015A\u0011M}o\u00128\u001bE.\u000f@g\tQ\u0011";
      j[115] = "Kevf#[Nbe'QK\u001dgVx*\\\u0014rkG8@\rv\u001at4\\Lt#`#\u0018\u001c\u001b";
      j[116] = ">dq\u0015\u0017chshuҢ\r8q=KWp{ro\n";
      j[117] = "0c~22e0jr:]d:u|g\n:b&\"\u000b1i#rhnbj2%";
      j[118] = "(H\u001dZ@\u007f0C\u0002A0{8B\u0003Ug(a\u0017X\u00040d8C\u0007T\u0001|$\u0015]";
      j[119] = "EzZ(\u0004S\u0019uJ?Cj\u001a&Q2;P\u0002*\u001e\"P\u001aD1\u001eN";
      j[120] = "0Q\f!ij`E\u001f=\u0012j1E\n\u001eni5c\u0001#xm*#\n<jn FY?{9P\u001c\u0002o,u-_\u0001=m\u0004";
      j[121] = "\u0001w;\u001c[\u0018W`\"|չv\u0007bwB\u001b\u000bDa%\u0003j";
      j[122] = "!4e@\u0004F`z0\u00144Ͼ\\;f\u0014JBf!!\u0012_%";
      j[123] = "S\u007f/398\u0011v)=9Z\u000f\u007f;Mf>Z(:0%=\biKr=jTg61>8\u0015\u0016t)id\u001bk7*;%j";
      j[124] = "N|BFO*\u0001sDY5u\u00121Y]YG@v\u0005\u00065.\u0003-W\u0000LvO1B:";
      j[125] = "Z$%\"\u0001\r\u0001dh9I}\u0019uz!\u000b\u0001\u000ebN-\f\u0001\u0002~z;pD^so;M\u001d\u001f{m)p@\u001fvt>\u0001F\rx.@";
      j[126] = "-\u0000fu[\u000fq\u000fvb\u001c6tXfU\tFh1-c\u0001\u000eiRwv\u001cK\u0014";
      j[127] = "}\u0004\u0015?Ts}\r\u00197;rw\u0012\u0017jl,*AH\u0006W\u007fn\u0015\u0003c\u0004|\u007fB";
      j[128] = "j7?4\u0019\u007f%89+c 6z$/\u000f\u0012e>zwct'~ )\u0002#bc&H";
      j[129] = "\u000e\u000b\u00173bcX\u001c\u000eSө\r\f\u0004\u0007,!r\t\u0003\u0014m";
      j[130] = "\u0006UI(YOTZ\\`G!ZTZq^Mh\u0004\u001b.\b!\u0006RLlB\u0019[R\\-Z!";
      j[131] = "A3\u0012 .r\t6\u0011t@\n%\b2\b\u001aJA3\u0012 .r\t6\u0011t";
      j[132] = "\fN%\u0010\nwDK&Dd\u000fxz\u000e)$O\fN%\u0010\nwDK&D";
      j[133] = "\u000b*]@$s]=D Đ\u001d\u000b*]@$s]=D";
      j[134] = "\f\u0011\u0011\u0000 eZ\u0006\b`Ѳ\u000b\n\u0004]^`vI\u0007\u000f\u001f\u00116I\u000e\f\u001e`0[\u0000V`";
      j[135] = "?/\u0010kY=i8\t\u000bƖS9:\\5\u0019.z9\u000et";
      j[136] = "\u0011xyt+g\u0007q{rE0\u000f~'w\u0012oT*~\u001b:5T|-\",<Vz";
      j[137] = "((p9 }x<c%[|%&A*?~#&w+\u001bt40s=\u0000w/&\u001ax?#v+g;<q7Z";
      j[138] = "'$\u001ds\u001372'H$sh/.@r$?pr\u001c\u001e\u0014t \"\\\u007f\u0002cr&";
      j[139] = "}T\u007f6\u0005!&Q,m:5u\u0013slV\u0007\"^)3:/sU|e\u00039zWz\u000b";
      j[140] = "a6\"LRgj?;X*6r!,ZQ[1\"$\u0001F0{d?\u0001*k{9}CI1n$8>";
      j[141] = "z?cg\u0003<+aa|i8*|c\u007f\u0005\nx1= im7e;e\n7\"x~\u0018";
      j[142] = "r3\u001b\u001d\f\u00031zKK\ts*pv\u0011Z\u001c/fFv\u0005\u0003.3W\u0015_\u00163v*";
      j[143] = "KfNM\u0006/Ve\u0001\u000e{#Ee\\\u001b\u0017\u0011\u0013#\u0005A{$\u0011zRC\u001bvNhF|F:FxB\r@(H\"<";
      j[144] = "J8rw3w\u001c/k\u0017՜\u0019L.~,sy\u0019qr/";
      j[145] = "m#\u001boEhd7\u001dh85x%\u00183T\u0007/bDd\u0001P%)\u001dlE3\u007f<\u0000)8mi7\u0019*Ik{9CT";
      j[146] = "Tqc@\u007fU\u0002fz Ө;Rgo\u001b?[\u00078c\u0018";
      j[147] = "=\u0003Ik&/=\nEcI.7\u0015K>\u001epo@\u0014R%#.\u0012_7v ?E";
      j[148] = "fFrX`+d\u0012e\u0002|R4LoAKig\u001b;9%c8Ro_'b/Tt9";
      j[149] = "I#`AdF\u001f4y!\u008c(Mm|^?I\u001c3~EU\u0019\f*x@4NI7~!";
      j[150] = "0-NZpdf:W:(\n0m\u0003\u0005pib P\u0001A38m\r\u000b\"au>\t:";
      j[151] = "tQ#\u001b#o-DtIQ;x@\u0001\u00147)N]6\u0014Q;%S'\u0002.>gC*yn0%\u00025\u0004-3wCD";
      j[152] = "!E\u00031[?wR\u001aQǕQ'S\u000fj\u001b1r\f\u0003i";
      j[153] = "Snzb\u001d\u0011\u0017lp)'\u0004@6|\u007f`\u0014)me\"\u0019\u000bT.fpXzSnzb\u001d\u0011\u0017lp)'";
      j[154] = "&\u0007\u0014(G:wY\u00163->vD\u00140A\f&\bJf\u0011[jY\u00187@jrENm-aeYK;F+#BKW";
      j[155] = "(QbN\u000b0wG%Lf0\u007fF\u0004I\u0002\"\u007f:`^\u0007`~Q*\u0018\u001c`\u0012";
      j[156] = "M\u0000C'7>\u001b\u0017ZGłPK\u0015\u000fyw-\b\u0016]8\u0006";
      j[157] = "f'@\"\u000f\u0014s$\u0015uoKn-\u001d#8\u001c0~@O\n\u001ec}F>Q\u001b0&";
      j[158] = "c!4F\u000f88$g\u001d0,kf8\u001c\\\u001e<+aJ0,jtf\tI*eha{Rpetg\u001b\u0000/w`X\u001d]4bh;F\t(?\u001a";
      j[159] = "=CrZC+?Be\\XMe\u000exYO1c\b\u0015\u001a\u00176bM,F\u0018&u\n\u0015";
      j[160] = "e~/\u001ae\u0019$x4\u0013\nωY}>\u001exPev7\u0007l(";
      j[161] = "W%7\u0003BT\u001aglC}Ȕ*f9M\u0003\u000eO+{\u0016C";
      j[162] = "Lo\u000eAv/\u0013yIC\u001bƤv4FJ#=\u0015nSWf@KxXNe1MjV\u0014\u001b";
      j[163] = "\b\u0001\u0007{\u0004I\u001e\u0006\u001a9v\u001b\u001d\u001a\u0000\u0010LLKExv\n\b\u001e\u001e\u0019!O\u0015\u0018\u007f";
      j[164] = "D\\JaL$\u0017X\u00115\u0015A\u0006\b\\\u0014\u0019'\u0016\bD;\u001d-}UP:H<\u001e\u000fE'\rA@\u0019N>\u000e0F\u000b@dp";
      j[165] = "uu\u0019+-ggsZ\"\u0011gaoavu,2b\u001c5v~s\u0013\\5\u007f}rbZ'q'\f";
      j[166] = "6.Yi\u0015\tf:Jun\u00031;KV\b\u0019;:Op\u0014\u0016V,OjV\u0007f=\tj\u0016gf,V/\u0013\u0004<9KjnW&9\u000bj\r\r3$N\u0017^\u00173dNt\u0004\u0002.!3'\u001e\u0002n!P}\u000b\u001f+\\\u000ek\u0000\u0006(-\by\u000e\\V";
      j[167] = "\t4\u0017\bMg\u0011?\b\u0013=c\u0019>\t\u0007j0CbSW=|\u0019?\r\u0006\fd\u0005iW";
      j[168] = "\u0010rr\u0000\u0010LTrj\u0002Z'ƵO:EBKF2{\n\u001aNKO";
      j[169] = "{Y\u0004\u0019W'-N\u001dyĺI\u007fT\u0016\u0018\u00188yF\u0018Bf";
      j[170] = ">G\u0005*/\u0002f\u000b\u0019?\u0015\u001emG\u0005#y,?\u0006Uz\u0015Dd\u000b[5h\u0007gY\u001aD";
      j[171] = "\b`R`:2^wK\u0000Ȩ\\\u0001aK8v?[tV}\u000blAt\u0016}h6TiS\u0000";
      j[172] = "\u0005gg\"8|Jha=B#Y*|9.\u0011\u000bm'dBvD3$#!,Q.a^r6Qna=(#L+\u001c";
      j[173] = "\u00187\u001b>\u0000TJh\t*?Z\u001bc\u001c<h\tJ7@P]\r\u0019`G0\u000fR\u000bt";
      j[174] = "V\u001ccXz\u001c\t\n$Z\u0017ΨlG+S/\u000e\u000f\u001d>Njs";
      j[175] = "^!mQmt\u0011.kN\u0017+\u0002lvJ{\u0019Q(-\u0015\u0017sPpiGv\"\u000err-";
      j[176] = "oN4\u001fi(;\u0014%\u001c6\u0016=\u0010#\u0019/S?\u0004JEmh5Jt\u00117y6\u0015J";
      j[177] = "b=Za\u0016\u00154*C\u0001Ʀ{fsF~M\u001a7-De'K+)\u001e|D\u0011>4[\u0001";
      j[178] = "A%C_t&S#\u0000VH2U?;\u0002,m\u00062FA/?GC";
      j[179] = "O\rEzx5TM\u0005zC˥?G\u0004?}vG\\D\u007f}";
      j[180] = "\u0010&\u0004\u007fqo\u0005%Q(\u00110\u0018,Y~FgF~\u0006\u0012r=\u0003\"G,p?\u001f ";
      j[181] = "j|_}\u0010!\u007fgFqjl|cY\u001cPnp'Iw\u001a(k'%,\u001au)eFv\u000fhl\u0018";
      j[182] = "AV5\nAI\u0017A,jɩ'G@9Q\u0001G\u0012\u001f5R";
      j[183] = "\u0003@YEisUW@%ό\u001d\u0005VU\u001e)}P\tY\u001d";
      j[184] = "U\f\u0018(\u0011{\u0005\u0018\u000b4juR\u0002\u0018?\u0010IR?\u0014(1qR\u0002ri\u000e%\u000b\u000f\u000f*\rwJ~M2Z+D\u0003\u000e1\bj5";
      j[185] = "T\u00032HZ\u000b\t\u0003\"\tB3\u0006\u000f=Mv\bQYX\u000f_RR\u00043E\u0019IRh";
      j[186] = ";(\u0019\u0003\u0012\u0001t'\u001f\u001ch^ge\u0002\u0018\u0004l7(SOhY3z\f@\b\u000blh\u0018\u007fU\u0004jf\b\u001e\u0004Zh}b";
      j[187] = "\u00168\u0004\u0018\u0010\u0014\u0003;QOpK\u001e2Y\u0019'\u001c@e\u0001uA\u0014\u0004#GO\u000e\u001b\u0002<";
      j[188] = "d` \"Q|+o&=+#8-;9G\u0011omfg\u001bF92#4[#j12c+v%4c#H,0)&^";
      j[189] = ")\u001bI2s(m\u0019CyI\"5[l+->>'\r&y}\"ZN%+<S";
      j[190] = "m^tTPH\"QrK*\u00171\u0013oOF%`R7\u0011\u0017rl\u001fj\u0010W\u00116\nwU*";
      j[191] = "_O\"\u001bZ(\n\u0010.\u0018+3\rT\fAP)\nI6AW9`\u0011i_\u00132_\u0018.\u001dW$`\u00175P\u00109\u0000Bj\\\u0013H";
      j[192] = "\u0017\u0007X=Z7E\u0014\u001bo\u0019[O\u0010K~M'I\u0016&=\u0015 HS\u001fa\u001a0_\u0014&";
      j[193] = "H(fV)P\u001e?\u007f6Ϫ>LfzIr_\u001d8xR\u0018\u000e\u0001<\"K{T\u0014!g6";
      j[194] = "\u001aXz\u000e[DUW|\u0011!\u001bF\u0015a\u0015M)\u0015P8O!N[\f9\u000fB\u0014N\u0011|r";
      j[195] = "Lt\u0004p/#\u001ac\u001d\u0010ĽM\u0017<\u001b~!-Ec\tj";
      j[196] = "& \tRBkp7\u00102Ԩ\u0005/!\u0010\n\u000efu4\rOs";
      j[197] = "*:[z\u007f4<=F8\rf?!\\\u001171i}$yi=f5Y:jo'D";
      j[198] = "-]\u0006.?P{J\u001fNτ>+HJp\u007fChK\u00181\u000e";
      j[199] = "J#,\u0017y\u0007\u001b}.\f\u0013\u0003\u001a`,\u000f\u007f1H-tY\u0013\n\u0014d&\u0018vY\u0017uqh";
      j[200] = "-\u0019DZ3(lV\u001c_>UnJBW')y]cW11x'\u0017H=jxL]\u000e&j\u0014JHN`:-^_\n0U-\u0017\u0016D3$kJ@HaU)[CW\"$/IM\r\\";
      j[201] = "\u0006A\u000f\u0000W\u001dPV\u0016`ʍs\u0002\u000f\u0013\u001f\f\u0012SQ\u0011\u0004fCOUK\u001d\u0005\u0019ZH\u000e`";
      j[202] = "\u0013`\u0019('Y\u0013i\u0015 HX\u0019v\u001b}\u001f\u0006B D\u0011$U\u0000q\u000ftwV\u0011&";
      j[203] = "A}c\u0012\u0019C\u000036F)σ<q.\u0015\u0012\u0010_0`@F";
      j[204] = "B[1VU;\rT7I/d\u001e\u0016*MCVMRp\u0014/8\u0018\u0014sTCj\u000bW!\u0017/";
      j[205] = ",\u001fK\u0015NMc\u0010M\n4\u0012pRP\u000eX  \u001e\bX4GmK\b\u0014W\u001dxVMi";
      j[206] = "%\\N\u0015k+jSH\n\u0011ty\u0011U\u000e}F*U\nT\u0011,h\u0003T\u0017`*z\r\u000ei";
      j[207] = "\u001d'\u0000[C\u0018U/\u0000[\u0005cJ+\u0003E\u00134\u0019{W\u0011\u007fZO \u0013ZG\u0007O0RB";
      j[208] = "4zk$z^{um;\u0000\u0001h7p?l3;s,g\u0000Y:+o2a\bd)tX";
      j[209] = "yPI\u0006\u0010ToG\u001b\u0002h[\u007fOC\u000b?\f/\u001a\u001bg\u0010O}\u0019Z_\u0019[{\u001e";
      j[210] = "X8eCe\u001d\u001c8}A/vǚ\u0005$H;N\u001cf~]&\u000b";
      j[211] = "-hS_MN{\u007fJ?˛ +}\u001f\u0001\r]h~M@|B-zA\u0000\u001c\u0010rhU?A\\zxQNGNt\"/";
      j[212] = "\t\fd:V%\u001f\u000byx$w\u001c\u0017cQ\u001e JI\u001b6TyC\u000fxlAd\u0006r";
      j[213] = "2A\u0014xN*dV\r\u0018ԻD4W\u0018#\u000e$a\b\u0014 ";
      j[214] = "\u0001/b,d\u0003\u0000.r\"^\u000b\u0007Nb5g\u0003\f\u007fw62T";
      j[215] = "\u0011\u007f{\u001c%xC/$_$\u0007Cvy\u001bL<\u0010  c\"6Ohy\u0005 7Xnbc";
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
               var12 = D(292000920654355L, 0L);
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
               var23 = D(292000920654355L, 0L);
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
               var23 = D(292000920654355L, 0L);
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
         if (var8 != 193 && var8 != 'P' && var8 != 203 && var8 != 197) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 225) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9EA2A6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
