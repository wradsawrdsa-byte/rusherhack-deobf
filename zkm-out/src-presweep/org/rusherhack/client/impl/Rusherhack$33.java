package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_746;

public final class Rusherhack$33 {
   private long Module_14C56F;
   private int Ŧ;
   private float ü;
   private int C_04D1;
   private int C_0439;
   private float ƛ;
   private boolean C_03BB;
   private static final Map d = new HashMap(13);

   public void Ǣ(class_746 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 5
      // 003: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 006: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 009: astore 0
      // 00a: astore 4
      // 00c: aload 1
      // 00d: dup
      // 00e: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 011: dup
      // 012: astore 6
      // 014: checkcast net/minecraft/class_243
      // 017: getfield net/minecraft/class_243.field_1352 D
      // 01a: aload 6
      // 01c: checkcast net/minecraft/class_243
      // 01f: getfield net/minecraft/class_243.field_1352 D
      // 022: dmul
      // 023: aload 6
      // 025: checkcast net/minecraft/class_243
      // 028: getfield net/minecraft/class_243.field_1350 D
      // 02b: aload 6
      // 02d: checkcast net/minecraft/class_243
      // 030: getfield net/minecraft/class_243.field_1350 D
      // 033: dmul
      // 034: dadd
      // 035: invokestatic java/lang/Math.sqrt (D)D
      // 038: dstore 7
      // 03a: invokestatic net/minecraft/class_746.method_36454 ()F
      // 03d: f2d
      // 03e: invokestatic java/lang/Math.toRadians (D)D
      // 041: d2f
      // 042: fstore 9
      // 044: ldc2_w -4.1
      // 047: ldc2_w 2.0
      // 04a: aload 5
      // 04c: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 04f: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 052: checkcast org/rusherhack/client/impl/Ű
      // 055: getfield org/rusherhack/client/impl/Ű.C_01EA Lorg/rusherhack/core/setting/NumberSetting;
      // 058: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast java/lang/Double
      // 05e: invokestatic java/lang/Double.doubleValue ()D
      // 061: ldc2_w 20.0
      // 064: ddiv
      // 065: ldc2_w 3.6
      // 068: ddiv
      // 069: dsub
      // 06a: ldc2_w 2.5
      // 06d: dmul
      // 06e: dsub
      // 06f: d2f
      // 070: fstore 10
      // 072: aload 5
      // 074: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 077: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 07a: checkcast org/rusherhack/client/impl/Ű
      // 07d: getfield org/rusherhack/client/impl/Ű.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 080: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 083: checkcast java/lang/Boolean
      // 086: invokestatic java/lang/Boolean.booleanValue ()Z
      // 089: aload 4
      // 08b: ifnull 0de
      // 08e: ifeq 0dd
      // 091: goto 09b
      // 094: checkcast net/minecraft/class_151
      // 097: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09a: athrow
      // 09b: invokestatic java/lang/System.currentTimeMillis ()J
      // 09e: aload 5
      // 0a0: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 0a3: getfield org/rusherhack/client/impl/Rusherhack$33.Module_14C56F J
      // 0a6: lsub
      // 0a7: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 0aa: ldc2_w 3
      // 0ad: invokestatic java/util/concurrent/TimeUnit.toMillis (J)J
      // 0b0: lcmp
      // 0b1: aload 4
      // 0b3: ifnull 0de
      // 0b6: goto 0c0
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: ifgt 0dd
      // 0c3: goto 0cd
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: bipush 3
      // 0ce: bipush 1
      // 0cf: ishr
      // 0d0: dup
      // 0d1: dup
      // 0d2: pop2
      // 0d3: goto 0e1
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: bipush 0
      // 0de: bipush 1
      // 0df: dup
      // 0e0: pop2
      // 0e1: istore 11
      // 0e3: aload 5
      // 0e5: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 0e8: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 0eb: checkcast org/rusherhack/client/impl/Ű
      // 0ee: getfield org/rusherhack/client/impl/Ű.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f4: checkcast java/lang/Boolean
      // 0f7: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0fa: aload 4
      // 0fc: ifnull 154
      // 0ff: ifne 153
      // 102: goto 10c
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: aload 5
      // 10e: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 111: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 114: checkcast org/rusherhack/client/impl/Ű
      // 117: getfield org/rusherhack/client/impl/Ű.Module_1ECB3E Lorg/rusherhack/core/utils/Timer;
      // 11a: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 11d: ldc2_w 5
      // 120: invokestatic java/util/concurrent/TimeUnit.toMillis (J)J
      // 123: l2d
      // 124: invokestatic org/rusherhack/core/utils/Timer.passed (D)Z
      // 127: aload 4
      // 129: ifnull 154
      // 12c: goto 136
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: ifne 153
      // 139: goto 143
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: bipush 3
      // 144: bipush 5
      // 145: iand
      // 146: dup
      // 147: dup
      // 148: pop2
      // 149: goto 157
      // 14c: checkcast net/minecraft/class_151
      // 14f: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 152: athrow
      // 153: bipush 0
      // 154: bipush 1
      // 155: dup
      // 156: pop2
      // 157: istore 12
      // 159: dload 7
      // 15b: ldc2_w 20.0
      // 15e: dmul
      // 15f: ldc2_w 3.6
      // 162: dmul
      // 163: aload 5
      // 165: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 168: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 16b: checkcast org/rusherhack/client/impl/Ű
      // 16e: getfield org/rusherhack/client/impl/Ű.Module_653C6C Lorg/rusherhack/core/setting/NumberSetting;
      // 171: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 174: checkcast java/lang/Float
      // 177: invokestatic java/lang/Float.floatValue ()F
      // 17a: f2d
      // 17b: dcmpl
      // 17c: aload 4
      // 17e: ifnull 1cd
      // 181: ifge 1bf
      // 184: goto 18e
      // 187: checkcast net/minecraft/class_151
      // 18a: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18d: athrow
      // 18e: aload 5
      // 190: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 193: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 196: bipush 3
      // 197: bipush 3
      // 198: ixor
      // 199: bipush 1
      // 19a: dup
      // 19b: pop2
      // 19c: invokestatic org/rusherhack/client/impl/Ű.Љ (Z)D
      // 19f: ldc2_w 4.0
      // 1a2: dcmpg
      // 1a3: aload 4
      // 1a5: ifnull 1d1
      // 1a8: goto 1b2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: ifge 1d0
      // 1b5: goto 1bf
      // 1b8: checkcast net/minecraft/class_151
      // 1bb: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1be: athrow
      // 1bf: bipush 1
      // 1c0: dup
      // 1c1: dup
      // 1c2: pop2
      // 1c3: goto 1cd
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: goto 1d4
      // 1d0: bipush 0
      // 1d1: bipush 1
      // 1d2: dup
      // 1d3: pop2
      // 1d4: istore 13
      // 1d6: aload 1
      // 1d7: invokestatic net/minecraft/class_746.method_23318 ()D
      // 1da: aload 5
      // 1dc: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 1df: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 1e2: checkcast org/rusherhack/client/impl/Ű
      // 1e5: getfield org/rusherhack/client/impl/Ű.ԙ Lorg/rusherhack/core/setting/NumberSetting;
      // 1e8: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1eb: checkcast java/lang/Integer
      // 1ee: invokestatic java/lang/Integer.intValue ()I
      // 1f1: i2d
      // 1f2: dcmpg
      // 1f3: aload 4
      // 1f5: ifnull 2c3
      // 1f8: ifgt 2a6
      // 1fb: goto 205
      // 1fe: checkcast net/minecraft/class_151
      // 201: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 204: athrow
      // 205: iload 13
      // 207: aload 4
      // 209: ifnull 2c3
      // 20c: goto 216
      // 20f: checkcast net/minecraft/class_151
      // 212: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 215: athrow
      // 216: ifeq 2a6
      // 219: goto 223
      // 21c: checkcast net/minecraft/class_151
      // 21f: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 222: athrow
      // 223: iload 12
      // 225: aload 4
      // 227: ifnull 2c3
      // 22a: goto 234
      // 22d: checkcast net/minecraft/class_151
      // 230: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 233: athrow
      // 234: ifne 2a6
      // 237: goto 241
      // 23a: checkcast net/minecraft/class_151
      // 23d: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 240: athrow
      // 241: aload 5
      // 243: dup
      // 244: dup_x1
      // 245: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 248: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 24b: ldc "*\"/.&g)4+\"&#"
      // 24d: checkcast java/lang/String
      // 250: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 253: checkcast java/lang/String
      // 256: invokestatic org/rusherhack/client/impl/Ű.C_01DA (Ljava/lang/String;)V
      // 259: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 25c: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 25f: checkcast org/rusherhack/client/impl/Ű
      // 262: getfield org/rusherhack/client/impl/Ű.C_0217 Lorg/rusherhack/core/setting/NumberSetting;
      // 265: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 268: checkcast java/lang/Float
      // 26b: invokestatic java/lang/Float.floatValue ()F
      // 26e: fstore 20
      // 270: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 273: fload 20
      // 275: putfield org/rusherhack/client/impl/Rusherhack$33.ƛ F
      // 278: bipush 2
      // 279: bipush 5
      // 27a: iand
      // 27b: aload 5
      // 27d: dup_x1
      // 27e: dup_x2
      // 27f: bipush 5
      // 280: bipush 3
      // 281: ishr
      // 282: bipush 1
      // 283: dup
      // 284: pop2
      // 285: istore 21
      // 287: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 28a: iload 21
      // 28c: putfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 28f: bipush 1
      // 290: dup
      // 291: pop2
      // 292: istore 22
      // 294: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 297: iload 22
      // 299: putfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 29c: goto 370
      // 29f: checkcast net/minecraft/class_151
      // 2a2: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a5: athrow
      // 2a6: aload 1
      // 2a7: invokestatic net/minecraft/class_746.method_23318 ()D
      // 2aa: aload 5
      // 2ac: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 2af: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 2b2: checkcast org/rusherhack/client/impl/Ű
      // 2b5: getfield org/rusherhack/client/impl/Ű.ω Lorg/rusherhack/core/setting/NumberSetting;
      // 2b8: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2bb: checkcast java/lang/Integer
      // 2be: invokestatic java/lang/Integer.intValue ()I
      // 2c1: i2d
      // 2c2: dcmpl
      // 2c3: aload 4
      // 2c5: ifnull 2d7
      // 2c8: iflt 36e
      // 2cb: goto 2d5
      // 2ce: checkcast net/minecraft/class_151
      // 2d1: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d4: athrow
      // 2d5: iload 12
      // 2d7: ifne 36e
      // 2da: aload 6
      // 2dc: aload 5
      // 2de: dup_x1
      // 2df: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 2e2: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 2e5: ldc "K~^?_?TzG|NzB"
      // 2e7: checkcast java/lang/String
      // 2ea: invokestatic org/rusherhack/client/impl/RusherhackImpl38.U (Ljava/lang/String;)Ljava/lang/String;
      // 2ed: checkcast java/lang/String
      // 2f0: invokestatic org/rusherhack/client/impl/Ű.C_01DA (Ljava/lang/String;)V
      // 2f3: checkcast net/minecraft/class_243
      // 2f6: getfield net/minecraft/class_243.field_1351 D
      // 2f9: dconst_1
      // 2fa: dcmpl
      // 2fb: ifle 314
      // 2fe: goto 308
      // 301: checkcast net/minecraft/class_151
      // 304: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 307: athrow
      // 308: ldc 40.0
      // 30a: goto 316
      // 30d: checkcast net/minecraft/class_151
      // 310: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 313: athrow
      // 314: fload 10
      // 316: fstore 23
      // 318: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 31b: fload 23
      // 31d: putfield org/rusherhack/client/impl/Rusherhack$33.ƛ F
      // 320: aload 5
      // 322: aload 6
      // 324: checkcast net/minecraft/class_243
      // 327: getfield net/minecraft/class_243.field_1351 D
      // 32a: dconst_1
      // 32b: dcmpl
      // 32c: aload 4
      // 32e: ifnull 34f
      // 331: ifle 34e
      // 334: goto 33e
      // 337: checkcast net/minecraft/class_151
      // 33a: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33d: athrow
      // 33e: bipush 5
      // 33f: bipush 2
      // 340: ishr
      // 341: dup
      // 342: dup
      // 343: pop2
      // 344: goto 352
      // 347: checkcast net/minecraft/class_151
      // 34a: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34d: athrow
      // 34e: bipush 0
      // 34f: bipush 1
      // 350: dup
      // 351: pop2
      // 352: istore 24
      // 354: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 357: iload 24
      // 359: putfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 35c: aload 5
      // 35e: bipush 3
      // 35f: bipush 2
      // 360: ishr
      // 361: bipush 1
      // 362: dup
      // 363: pop2
      // 364: istore 25
      // 366: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 369: iload 25
      // 36b: putfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 36e: aload 5
      // 370: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 373: getfield org/rusherhack/client/impl/Rusherhack$33.ƛ F
      // 376: fload 10
      // 378: fcmpl
      // 379: aload 4
      // 37b: ifnull 427
      // 37e: iflt 426
      // 381: goto 38b
      // 384: checkcast net/minecraft/class_151
      // 387: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38a: athrow
      // 38b: iload 13
      // 38d: aload 4
      // 38f: ifnull 427
      // 392: goto 39c
      // 395: checkcast net/minecraft/class_151
      // 398: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39b: athrow
      // 39c: ifne 426
      // 39f: goto 3a9
      // 3a2: checkcast net/minecraft/class_151
      // 3a5: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a8: athrow
      // 3a9: aload 5
      // 3ab: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 3ae: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 3b1: checkcast org/rusherhack/client/impl/Ű
      // 3b4: getfield org/rusherhack/client/impl/Ű.ŕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3b7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ba: checkcast java/lang/Boolean
      // 3bd: invokestatic java/lang/Boolean.booleanValue ()Z
      // 3c0: aload 4
      // 3c2: ifnull 423
      // 3c5: goto 3cf
      // 3c8: checkcast net/minecraft/class_151
      // 3cb: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ce: athrow
      // 3cf: ifeq 415
      // 3d2: goto 3dc
      // 3d5: checkcast net/minecraft/class_151
      // 3d8: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3db: athrow
      // 3dc: aload 1
      // 3dd: invokestatic net/minecraft/class_746.method_23318 ()D
      // 3e0: aload 5
      // 3e2: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 3e5: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 3e8: checkcast org/rusherhack/client/impl/Ű
      // 3eb: getfield org/rusherhack/client/impl/Ű.ԙ Lorg/rusherhack/core/setting/NumberSetting;
      // 3ee: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3f1: checkcast java/lang/Integer
      // 3f4: invokestatic java/lang/Integer.intValue ()I
      // 3f7: i2d
      // 3f8: dcmpg
      // 3f9: aload 4
      // 3fb: ifnull 427
      // 3fe: goto 408
      // 401: checkcast net/minecraft/class_151
      // 404: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 407: athrow
      // 408: ifgt 426
      // 40b: goto 415
      // 40e: checkcast net/minecraft/class_151
      // 411: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 414: athrow
      // 415: bipush 1
      // 416: dup
      // 417: dup
      // 418: pop2
      // 419: goto 423
      // 41c: checkcast net/minecraft/class_151
      // 41f: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 422: athrow
      // 423: goto 42a
      // 426: bipush 0
      // 427: bipush 1
      // 428: dup
      // 429: pop2
      // 42a: istore 10
      // 42c: aload 5
      // 42e: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 431: getfield org/rusherhack/client/impl/Rusherhack$33.ƛ F
      // 434: ldc -40.0
      // 436: fcmpl
      // 437: ifne 43a
      // 43a: aload 5
      // 43c: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 43f: getfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 442: aload 4
      // 444: ifnull 59d
      // 447: ifne 595
      // 44a: goto 454
      // 44d: checkcast net/minecraft/class_151
      // 450: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 453: athrow
      // 454: dload 7
      // 456: aload 5
      // 458: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 45b: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 45e: checkcast org/rusherhack/client/impl/Ű
      // 461: getfield org/rusherhack/client/impl/Ű.ListHudElement$ListItem$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 464: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 467: checkcast java/lang/Boolean
      // 46a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 46d: ifeq 487
      // 470: goto 47a
      // 473: checkcast net/minecraft/class_151
      // 476: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 479: athrow
      // 47a: ldc2_w 0.8
      // 47d: goto 48a
      // 480: checkcast net/minecraft/class_151
      // 483: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 486: athrow
      // 487: ldc2_w 0.3
      // 48a: dcmpg
      // 48b: aload 4
      // 48d: ifnull 49f
      // 490: ifle 4b1
      // 493: goto 49d
      // 496: checkcast net/minecraft/class_151
      // 499: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49c: athrow
      // 49d: iload 10
      // 49f: aload 4
      // 4a1: ifnull 59d
      // 4a4: ifeq 595
      // 4a7: goto 4b1
      // 4aa: checkcast net/minecraft/class_151
      // 4ad: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b0: athrow
      // 4b1: aload 6
      // 4b3: checkcast net/minecraft/class_243
      // 4b6: getfield net/minecraft/class_243.field_1351 D
      // 4b9: aload 5
      // 4bb: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 4be: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 4c1: checkcast org/rusherhack/client/impl/Ű
      // 4c4: getfield org/rusherhack/client/impl/Ű.ListHudElement$ListItem$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 4c7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4ca: checkcast java/lang/Boolean
      // 4cd: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4d0: ifeq 4ea
      // 4d3: goto 4dd
      // 4d6: checkcast net/minecraft/class_151
      // 4d9: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4dc: athrow
      // 4dd: ldc2_w 1.1
      // 4e0: goto 4ed
      // 4e3: checkcast net/minecraft/class_151
      // 4e6: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e9: athrow
      // 4ea: ldc2_w 0.1
      // 4ed: dcmpg
      // 4ee: aload 4
      // 4f0: ifnull 59d
      // 4f3: ifgt 595
      // 4f6: goto 500
      // 4f9: checkcast net/minecraft/class_151
      // 4fc: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4ff: athrow
      // 500: iload 12
      // 502: aload 4
      // 504: ifnull 59d
      // 507: goto 511
      // 50a: checkcast net/minecraft/class_151
      // 50d: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 510: athrow
      // 511: ifne 595
      // 514: goto 51e
      // 517: checkcast net/minecraft/class_151
      // 51a: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51d: athrow
      // 51e: iload 11
      // 520: aload 5
      // 522: dup_x1
      // 523: bipush 3
      // 524: bipush 1
      // 525: ishr
      // 526: aload 5
      // 528: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 52b: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 52e: ldc "4<&:3h ).&.& "
      // 530: checkcast java/lang/String
      // 533: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 536: checkcast java/lang/String
      // 539: invokestatic org/rusherhack/client/impl/Ű.C_01DA (Ljava/lang/String;)V
      // 53c: bipush 1
      // 53d: dup
      // 53e: pop2
      // 53f: istore 26
      // 541: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 544: iload 26
      // 546: putfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 549: ifeq 562
      // 54c: goto 556
      // 54f: checkcast net/minecraft/class_151
      // 552: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 555: athrow
      // 556: ldc 20.0
      // 558: goto 579
      // 55b: checkcast net/minecraft/class_151
      // 55e: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 561: athrow
      // 562: aload 5
      // 564: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 567: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 56a: checkcast org/rusherhack/client/impl/Ű
      // 56d: getfield org/rusherhack/client/impl/Ű.TextHudElementImpl14 Lorg/rusherhack/core/setting/NumberSetting;
      // 570: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 573: checkcast java/lang/Float
      // 576: invokestatic java/lang/Float.floatValue ()F
      // 579: fstore 27
      // 57b: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 57e: fload 27
      // 580: putfield org/rusherhack/client/impl/Rusherhack$33.ƛ F
      // 583: aload 5
      // 585: bipush 5
      // 586: bipush 3
      // 587: ishr
      // 588: bipush 1
      // 589: dup
      // 58a: pop2
      // 58b: istore 28
      // 58d: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 590: iload 28
      // 592: putfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 595: aload 5
      // 597: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 59a: getfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 59d: aload 5
      // 59f: swap
      // 5a0: aload 4
      // 5a2: ifnull 604
      // 5a5: ifeq 5ec
      // 5a8: goto 5b2
      // 5ab: checkcast net/minecraft/class_151
      // 5ae: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b1: athrow
      // 5b2: dup
      // 5b3: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 5b6: getfield org/rusherhack/client/impl/Rusherhack$33.C_0439 I
      // 5b9: bipush 2
      // 5ba: bipush 3
      // 5bb: ixor
      // 5bc: dup
      // 5bd: dup
      // 5be: pop2
      // 5bf: iadd
      // 5c0: istore 29
      // 5c2: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 5c5: iload 29
      // 5c7: putfield org/rusherhack/client/impl/Rusherhack$33.C_0439 I
      // 5ca: aload 5
      // 5cc: dup
      // 5cd: bipush 3
      // 5ce: bipush 3
      // 5cf: ixor
      // 5d0: bipush 1
      // 5d1: dup
      // 5d2: pop2
      // 5d3: istore 30
      // 5d5: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 5d8: iload 30
      // 5da: putfield org/rusherhack/client/impl/Rusherhack$33.Ŧ I
      // 5dd: aload 4
      // 5df: ifnonnull 621
      // 5e2: goto 5ec
      // 5e5: checkcast net/minecraft/class_151
      // 5e8: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5eb: athrow
      // 5ec: dup
      // 5ed: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 5f0: getfield org/rusherhack/client/impl/Rusherhack$33.Ŧ I
      // 5f3: bipush 4
      // 5f4: bipush 5
      // 5f5: ixor
      // 5f6: dup
      // 5f7: dup
      // 5f8: pop2
      // 5f9: iadd
      // 5fa: goto 604
      // 5fd: checkcast net/minecraft/class_151
      // 600: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 603: athrow
      // 604: istore 31
      // 606: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 609: iload 31
      // 60b: putfield org/rusherhack/client/impl/Rusherhack$33.Ŧ I
      // 60e: aload 5
      // 610: dup
      // 611: bipush 5
      // 612: bipush 3
      // 613: ishr
      // 614: bipush 1
      // 615: dup
      // 616: pop2
      // 617: istore 32
      // 619: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 61c: iload 32
      // 61e: putfield org/rusherhack/client/impl/Rusherhack$33.C_0439 I
      // 621: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 624: getfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 627: aload 4
      // 629: ifnull 669
      // 62c: ifne 66c
      // 62f: goto 639
      // 632: checkcast net/minecraft/class_151
      // 635: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 638: athrow
      // 639: aload 5
      // 63b: aload 4
      // 63d: ifnull 8cb
      // 640: goto 64a
      // 643: checkcast net/minecraft/class_151
      // 646: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 649: athrow
      // 64a: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 64d: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 650: checkcast org/rusherhack/client/impl/Ű
      // 653: getfield org/rusherhack/client/impl/Ű.ListHudElement$ListItem$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 656: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 659: checkcast java/lang/Boolean
      // 65c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 65f: goto 669
      // 662: checkcast net/minecraft/class_151
      // 665: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 668: athrow
      // 669: ifeq 8c9
      // 66c: aload 5
      // 66e: dup
      // 66f: aload 4
      // 671: ifnull 8cc
      // 674: goto 67e
      // 677: checkcast net/minecraft/class_151
      // 67a: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67d: athrow
      // 67e: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 681: getfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 684: swap
      // 685: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 688: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 68b: checkcast org/rusherhack/client/impl/Ű
      // 68e: getfield org/rusherhack/client/impl/Ű.Module_E23B24 Lorg/rusherhack/core/setting/NumberSetting;
      // 691: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 694: checkcast java/lang/Integer
      // 697: invokestatic java/lang/Integer.intValue ()I
      // 69a: if_icmpge 8c9
      // 69d: goto 6a7
      // 6a0: checkcast net/minecraft/class_151
      // 6a3: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a6: athrow
      // 6a7: iload 12
      // 6a9: ifne 8c9
      // 6ac: goto 6b6
      // 6af: checkcast net/minecraft/class_151
      // 6b2: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b5: athrow
      // 6b6: aload 5
      // 6b8: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 6bb: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 6be: aload 0
      // 6bf: aload 5
      // 6c1: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 6c4: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 6c7: checkcast org/rusherhack/client/impl/Ű
      // 6ca: getfield org/rusherhack/client/impl/Ű.Ш Lorg/rusherhack/core/setting/NumberSetting;
      // 6cd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6d0: checkcast java/lang/Double
      // 6d3: invokestatic java/lang/Double.doubleValue ()D
      // 6d6: astore 33
      // 6d8: checkcast org/rusherhack/client/api/utils/objects/PlayerInput
      // 6db: aload 33
      // 6dd: invokestatic org/rusherhack/client/impl/Ű.Render$3 (Lorg/rusherhack/client/api/utils/objects/PlayerInput;D)D
      // 6e0: iload 11
      // 6e2: aload 4
      // 6e4: ifnull 70f
      // 6e7: goto 6f1
      // 6ea: checkcast net/minecraft/class_151
      // 6ed: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f0: athrow
      // 6f1: ifeq 70d
      // 6f4: goto 6fe
      // 6f7: checkcast net/minecraft/class_151
      // 6fa: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6fd: athrow
      // 6fe: bipush 11
      // 700: bipush 1
      // 701: dup
      // 702: pop2
      // 703: goto 712
      // 706: checkcast net/minecraft/class_151
      // 709: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70c: athrow
      // 70d: bipush 20
      // 70f: bipush 1
      // 710: dup
      // 711: pop2
      // 712: i2d
      // 713: ddiv
      // 714: dstore 7
      // 716: fload 9
      // 718: f2d
      // 719: invokestatic java/lang/Math.sin (D)D
      // 71c: dload 7
      // 71e: dmul
      // 71f: dstore 14
      // 721: fload 9
      // 723: f2d
      // 724: invokestatic java/lang/Math.cos (D)D
      // 727: dload 7
      // 729: dmul
      // 72a: dstore 7
      // 72c: aload 6
      // 72e: dload 14
      // 730: dneg
      // 731: dconst_0
      // 732: dload 7
      // 734: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 737: astore 0
      // 738: aload 5
      // 73a: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 73d: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 740: checkcast org/rusherhack/client/impl/Ű
      // 743: getfield org/rusherhack/client/impl/Ű.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 746: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 749: checkcast java/lang/Boolean
      // 74c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 74f: aload 4
      // 751: ifnull 81d
      // 754: ifeq 7f7
      // 757: goto 761
      // 75a: checkcast net/minecraft/class_151
      // 75d: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 760: athrow
      // 761: aload 0
      // 762: checkcast net/minecraft/class_243
      // 765: getfield net/minecraft/class_243.field_1352 D
      // 768: ldc2_w 20.0
      // 76b: dmul
      // 76c: invokestatic java/lang/Math.abs (D)D
      // 76f: ldc2_w 3.6
      // 772: dmul
      // 773: aload 5
      // 775: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 778: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 77b: checkcast org/rusherhack/client/impl/Ű
      // 77e: getfield org/rusherhack/client/impl/Ű.C_01EA Lorg/rusherhack/core/setting/NumberSetting;
      // 781: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 784: checkcast java/lang/Double
      // 787: invokestatic java/lang/Double.doubleValue ()D
      // 78a: dcmpl
      // 78b: aload 4
      // 78d: ifnull 7db
      // 790: goto 79a
      // 793: checkcast net/minecraft/class_151
      // 796: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 799: athrow
      // 79a: ifle 7b1
      // 79d: goto 7a7
      // 7a0: checkcast net/minecraft/class_151
      // 7a3: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a6: athrow
      // 7a7: aload 0
      // 7a8: ldc2_w 0.9
      // 7ab: dconst_1
      // 7ac: dup2
      // 7ad: invokestatic net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 7b0: astore 0
      // 7b1: aload 0
      // 7b2: checkcast net/minecraft/class_243
      // 7b5: getfield net/minecraft/class_243.field_1350 D
      // 7b8: ldc2_w 20.0
      // 7bb: dmul
      // 7bc: invokestatic java/lang/Math.abs (D)D
      // 7bf: ldc2_w 3.6
      // 7c2: dmul
      // 7c3: aload 5
      // 7c5: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 7c8: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 7cb: checkcast org/rusherhack/client/impl/Ű
      // 7ce: getfield org/rusherhack/client/impl/Ű.C_01EA Lorg/rusherhack/core/setting/NumberSetting;
      // 7d1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7d4: checkcast java/lang/Double
      // 7d7: invokestatic java/lang/Double.doubleValue ()D
      // 7da: dcmpl
      // 7db: aload 4
      // 7dd: ifnull 81d
      // 7e0: ifle 7f7
      // 7e3: goto 7ed
      // 7e6: checkcast net/minecraft/class_151
      // 7e9: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7ec: athrow
      // 7ed: aload 0
      // 7ee: dconst_1
      // 7ef: dup2
      // 7f0: ldc2_w 0.9
      // 7f3: invokestatic net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 7f6: astore 0
      // 7f7: aload 5
      // 7f9: aload 4
      // 7fb: ifnull 8b1
      // 7fe: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 801: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 804: checkcast org/rusherhack/client/impl/Ű
      // 807: getfield org/rusherhack/client/impl/Ű.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 80a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 80d: checkcast java/lang/Boolean
      // 810: invokestatic java/lang/Boolean.booleanValue ()Z
      // 813: goto 81d
      // 816: checkcast net/minecraft/class_151
      // 819: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81c: athrow
      // 81d: ifne 89d
      // 820: aload 0
      // 821: checkcast net/minecraft/class_243
      // 824: getfield net/minecraft/class_243.field_1352 D
      // 827: ldc2_w 20.0
      // 82a: dmul
      // 82b: invokestatic java/lang/Math.abs (D)D
      // 82e: ldc2_w 3.6
      // 831: dmul
      // 832: aload 5
      // 834: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 837: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 83a: checkcast org/rusherhack/client/impl/Ű
      // 83d: getfield org/rusherhack/client/impl/Ű.C_01EA Lorg/rusherhack/core/setting/NumberSetting;
      // 840: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 843: checkcast java/lang/Double
      // 846: invokestatic java/lang/Double.doubleValue ()D
      // 849: dcmpg
      // 84a: aload 4
      // 84c: ifnull 89a
      // 84f: goto 859
      // 852: checkcast net/minecraft/class_151
      // 855: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 858: athrow
      // 859: ifgt 8c9
      // 85c: goto 866
      // 85f: checkcast net/minecraft/class_151
      // 862: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 865: athrow
      // 866: aload 0
      // 867: checkcast net/minecraft/class_243
      // 86a: getfield net/minecraft/class_243.field_1350 D
      // 86d: ldc2_w 20.0
      // 870: dmul
      // 871: invokestatic java/lang/Math.abs (D)D
      // 874: ldc2_w 3.6
      // 877: dmul
      // 878: aload 5
      // 87a: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 87d: getfield org/rusherhack/client/impl/Rusherhack$33.Rusherhack$41 Lorg/rusherhack/client/impl/Ű;
      // 880: checkcast org/rusherhack/client/impl/Ű
      // 883: getfield org/rusherhack/client/impl/Ű.C_01EA Lorg/rusherhack/core/setting/NumberSetting;
      // 886: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 889: checkcast java/lang/Double
      // 88c: invokestatic java/lang/Double.doubleValue ()D
      // 88f: dcmpg
      // 890: goto 89a
      // 893: checkcast net/minecraft/class_151
      // 896: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 899: athrow
      // 89a: ifgt 8c9
      // 89d: aload 1
      // 89e: aload 0
      // 89f: checkcast net/minecraft/class_243
      // 8a2: invokestatic net/minecraft/class_746.method_18799 (Lnet/minecraft/class_243;)V
      // 8a5: aload 5
      // 8a7: goto 8b1
      // 8aa: checkcast net/minecraft/class_151
      // 8ad: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b0: athrow
      // 8b1: dup
      // 8b2: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 8b5: getfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 8b8: bipush 4
      // 8b9: bipush 5
      // 8ba: ixor
      // 8bb: dup
      // 8bc: dup
      // 8bd: pop2
      // 8be: iadd
      // 8bf: istore 34
      // 8c1: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 8c4: iload 34
      // 8c6: putfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 8c9: aload 5
      // 8cb: dup
      // 8cc: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 8cf: getfield org/rusherhack/client/impl/Rusherhack$33.ƛ F
      // 8d2: f2d
      // 8d3: aload 5
      // 8d5: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 8d8: getfield org/rusherhack/client/impl/Rusherhack$33.ü F
      // 8db: f2d
      // 8dc: aload 5
      // 8de: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 8e1: getfield org/rusherhack/client/impl/Rusherhack$33.C_03BB Z
      // 8e4: ifeq 8f4
      // 8e7: ldc2_w 0.1
      // 8ea: goto 8f7
      // 8ed: checkcast net/minecraft/class_151
      // 8f0: invokestatic org/rusherhack/client/impl/Rusherhack$33.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f3: athrow
      // 8f4: ldc2_w 0.2
      // 8f7: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 8fa: d2f
      // 8fb: fstore 35
      // 8fd: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 900: fload 35
      // 902: putfield org/rusherhack/client/impl/Rusherhack$33.ü F
      // 905: aload 5
      // 907: dup
      // 908: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 90b: getfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 90e: bipush 3
      // 90f: bipush 5
      // 910: iand
      // 911: dup
      // 912: dup
      // 913: pop2
      // 914: iadd
      // 915: istore 36
      // 917: checkcast org/rusherhack/client/impl/Rusherhack$33
      // 91a: iload 36
      // 91c: putfield org/rusherhack/client/impl/Rusherhack$33.C_04D1 I
      // 91f: return
   }

   public Rusherhack$33(Ű var1) {
      Ű var16 = var1;
      Rusherhack$33 var17 = this;
      int var10006 = 2 & 5;
      int var10008 = 5 >> 3;
      int var10010 = 5 >> 3;
      int var10012 = 3 >> 2;
      var17.Rusherhack$41 = var16;
      super();
      boolean var10014 = true;
      int var8 = var10012;
      var17.C_03BB = (var8 != 0);
      boolean var20 = true;
      int var9 = var10010;
      var17.C_0439 = var9;
      boolean var19 = true;
      int var10 = var10008;
      var17.Ŧ = var10;
      boolean var18 = true;
      int var11 = var10006;
      var17.C_04D1 = var11;
      float var12 = 0.0F;
      var17.ü = var12;
      float var13 = 0.0F;
      var17.ƛ = var13;
      long var14 = System.currentTimeMillis();
      var17.Module_14C56F = var14;
   }

   public void М(boolean var1) {
      Rusherhack$33 var16 = this;
      int var10003 = 3 & 4;
      int var10005 = 5 >> 3;
      boolean var10007 = true;
      int var8 = var10005;
      var16.C_03BB = (var8 != 0);
      boolean var18 = true;
      int var9;
      int var10002 = var9 = var10003;
      var16.C_04D1 = var9;
      int var10;
      int var10001 = var10 = var10002;
      var16.Ŧ = var10;
      int var11 = var10001;
      var16.C_0439 = var11;
      float var12;
      float var17 = var12 = 0.0F;
      var16.ƛ = var12;
      float var13 = var17;
      var16.ü = var13;
      long var14 = System.currentTimeMillis();
      var16.Module_14C56F = var14;
   }

   public float CommandImpl12() {
      return this.ü;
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
