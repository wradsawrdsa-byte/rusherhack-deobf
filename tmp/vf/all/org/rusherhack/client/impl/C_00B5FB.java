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
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.local.LocalAccess;

public abstract class C_00B5FB extends class_437 {
   private final class_437 Í;
   private static final long a = C_D10D50.a(2588868608310775262L, 1750818473933689154L, MethodHandles.lookup().lookupClass()).a(127217067026423L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[52];
   private static final String[] g = new String[52];

   public void method_25393() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B5FB.a J
      // 03: ldc2_w 64138398260581
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3167310806375531979
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 57
      // 17: ldc2_w -3167389850332129285
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_00B5FB.Í Lnet/minecraft/class_437;
      // 20: ifnull 56
      // 23: goto 33
      // 26: ldc2_w -3168152661171582099
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -3167389850332129285
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_00B5FB.Í Lnet/minecraft/class_437;
      // 3d: ldc2_w -3167725364474598523
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual net/minecraft/class_437.method_25393 ()V
      // 46: goto 56
      // 49: ldc2_w -3168152661171582099
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: aload 0
      // 57: invokespecial net/minecraft/class_437.method_25393 ()V
      // 5a: return
   }

   public void method_25419() {
      long var1 = a ^ 133742384820547L;
      long var10000 = -5175797087862231962L;
      long var10002 = -5175365771603084323L;
      var10002 = -5175580874924192075L;
      Globals.mc.method_1507(this.Í);
   }

   public void method_25394(class_332 param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B5FB.a J
      // 03: ldc2_w 139021484392696
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -8534299220313903655
      // 0c: lload 5
      // 0e: invokedynamic û (JJ)I bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 7
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: iload 7
      // 1b: ifeq 90
      // 1e: aload 1
      // 1f: ldc2_w -8532509765152617882
      // 22: lload 5
      // 24: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifnull 68
      // 2c: goto 3a
      // 2f: ldc2_w -8532859125386144016
      // 32: lload 5
      // 34: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 1
      // 3b: ldc2_w -8532509765152617882
      // 3e: lload 5
      // 40: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 0
      // 46: bipush -1
      // 47: bipush 1
      // 48: dup
      // 49: pop2
      // 4a: bipush -1
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: fload 4
      // 50: ldc2_w -8532735201435440119
      // 53: lload 5
      // 55: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: goto 68
      // 5d: ldc2_w -8532859125386144016
      // 60: lload 5
      // 62: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: ldc2_w -8532220358245700401
      // 6c: lload 5
      // 6e: invokedynamic G (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: fconst_0
      // 74: dup
      // 75: ldc2_w -8532108704759010784
      // 78: lload 5
      // 7a: invokedynamic G (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aload 1
      // 80: aload 0
      // 81: iload 2
      // 82: iload 3
      // 83: fload 4
      // 85: ldc2_w -8534155140433302348
      // 88: lload 5
      // 8a: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=org/rusherhack/client/impl/C_00B5FB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: pop
      // 90: return
   }

   public boolean method_25421() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B5FB.a J
      // 03: ldc2_w 79919750009910
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6726127559240872806
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 6726224230053584552
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_00B5FB.Í Lnet/minecraft/class_437;
      // 1c: iload 3
      // 1d: ifne 4d
      // 20: ifnull 57
      // 23: goto 33
      // 26: ldc2_w 6726978208250872382
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 6726224230053584552
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_00B5FB.Í Lnet/minecraft/class_437;
      // 3d: goto 4d
      // 40: ldc2_w 6726978208250872382
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: ldc2_w 6727208353486737117
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual net/minecraft/class_437.method_25421 ()Z
      // 56: ireturn
      // 57: bipush 0
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: ireturn
   }

   public void method_25420(class_332 param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_00B5FB.a J
      // 003: ldc2_w 19297757090431
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -2661248863414782673
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 013: istore 7
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: iload 7
      // 01b: ifne 192
      // 01e: ldc2_w -2657407511018101796
      // 021: lload 5
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/client/impl/C_632E92.ӫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 028: ldc2_w -2657866921289798251
      // 02b: lload 5
      // 02d: pop2
      // 02e: pop2
      // 02f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 032: checkcast java/lang/Boolean
      // 035: ldc2_w -2657980578448903833
      // 038: lload 5
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03f: ifeq 148
      // 042: goto 053
      // 045: ldc2_w -2660960900488510345
      // 048: lload 5
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast net/minecraft/class_151
      // 04f: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 052: athrow
      // 053: ldc2_w -2657513355138011413
      // 056: lload 5
      // 058: pop2
      // 059: pop2
      // 05a: getstatic org/rusherhack/client/impl/C_632E92.ԡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 05d: ldc2_w -2657866921289798251
      // 060: lload 5
      // 062: pop2
      // 063: pop2
      // 064: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 067: checkcast java/lang/Boolean
      // 06a: ldc2_w -2657980578448903833
      // 06d: lload 5
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 074: ifeq 148
      // 077: goto 088
      // 07a: ldc2_w -2660960900488510345
      // 07d: lload 5
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: ldc2_w -2657907343462111409
      // 08b: lload 5
      // 08d: pop2
      // 08e: pop2
      // 08f: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 092: ldc2_w -2658071670465354551
      // 095: lload 5
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/client/impl/render/C_B3684F.ӑ ()V
      // 09c: ldc2_w -2657907343462111409
      // 09f: lload 5
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 0a6: fconst_0
      // 0a7: dup
      // 0a8: ldc2_w -2659454921617043622
      // 0ab: lload 5
      // 0ad: pop2
      // 0ae: pop2
      // 0af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b2: ldc2_w -2661512122203779623
      // 0b5: lload 5
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0bc: ldc2_w -2657802132678130628
      // 0bf: lload 5
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 0c6: i2f
      // 0c7: ldc2_w -2659454921617043622
      // 0ca: lload 5
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d1: ldc2_w -2661512122203779623
      // 0d4: lload 5
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0db: ldc2_w -2661095584820701360
      // 0de: lload 5
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 0e5: i2f
      // 0e6: ldc2_w -2658231937158224104
      // 0e9: lload 5
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual org/rusherhack/client/impl/render/C_B3684F.ʭ (FFFF)V
      // 0f0: ldc2_w -2657907343462111409
      // 0f3: lload 5
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 0fa: ldc2_w -2661048620376331512
      // 0fd: lload 5
      // 0ff: pop2
      // 100: pop2
      // 101: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ż ()V
      // 104: ldc2_w -2657907343462111409
      // 107: lload 5
      // 109: pop2
      // 10a: pop2
      // 10b: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 10e: ldc2_w -2661191317545706843
      // 111: lload 5
      // 113: pop2
      // 114: pop2
      // 115: getstatic org/rusherhack/client/impl/C_632E92.ћ Lorg/rusherhack/core/setting/NumberSetting;
      // 118: ldc2_w -2657866921289798251
      // 11b: lload 5
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 122: checkcast java/lang/Integer
      // 125: ldc2_w -2658130864406530368
      // 128: lload 5
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual java/lang/Integer.intValue ()I
      // 12f: ldc2_w -2657748852194320066
      // 132: lload 5
      // 134: pop2
      // 135: pop2
      // 136: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Դ (I)V
      // 139: return
      // 13a: ldc2_w -2660960900488510345
      // 13d: lload 5
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: aload 0
      // 149: bipush 3
      // 14a: bipush 2
      // 14b: ishr
      // 14c: bipush 1
      // 14d: dup
      // 14e: pop2
      // 14f: bipush 3
      // 150: bipush 2
      // 151: ishr
      // 152: bipush 1
      // 153: dup
      // 154: pop2
      // 155: aload 1
      // 156: dup
      // 157: ldc2_w -2660576120825963730
      // 15a: lload 5
      // 15c: pop2
      // 15d: pop2
      // 15e: getfield net/minecraft/class_437.field_22789 I
      // 161: swap
      // 162: ldc2_w -2660655770402372696
      // 165: lload 5
      // 167: pop2
      // 168: pop2
      // 169: getfield net/minecraft/class_437.field_22790 I
      // 16c: sipush 4500
      // 16f: ldc2_w 812496242186139381
      // 172: lload 5
      // 174: lxor
      // 175: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_00B5FB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: sipush 20459
      // 17d: ldc2_w 4701753476548126859
      // 180: lload 5
      // 182: lxor
      // 183: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_00B5FB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w -2660782594994451363
      // 18b: lload 5
      // 18d: pop2
      // 18e: pop2
      // 18f: invokevirtual net/minecraft/class_332.method_25296 (IIIIII)V
      // 192: return
   }

   public C_00B5FB(class_2561 var1, class_437 var2) {
      super(var1);
      this.Í = var2;
   }

   public void method_25410(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B5FB.a J
      // 03: ldc2_w 134688579666484
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5429709134141941092
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 11: istore 5
      // 13: aload 0
      // 14: iload 2
      // 15: istore 0
      // 16: astore 2
      // 17: aload 2
      // 18: iload 5
      // 1a: ifne 72
      // 1d: ldc2_w 5429770621515270314
      // 20: lload 3
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_00B5FB.Í Lnet/minecraft/class_437;
      // 26: ifnull 71
      // 29: goto 39
      // 2c: ldc2_w 5429430038173537340
      // 2f: lload 3
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 2
      // 3a: dup
      // 3b: ldc2_w 5429770621515270314
      // 3e: lload 3
      // 3f: pop2
      // 40: pop2
      // 41: getfield org/rusherhack/client/impl/C_00B5FB.Í Lnet/minecraft/class_437;
      // 44: swap
      // 45: ldc2_w 5429326776441408357
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: getfield net/minecraft/class_437.field_22789 I
      // 4e: aload 2
      // 4f: ldc2_w 5429116146367615971
      // 52: lload 3
      // 53: pop2
      // 54: pop2
      // 55: getfield net/minecraft/class_437.field_22790 I
      // 58: ldc2_w 5430293332101026719
      // 5b: lload 3
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual net/minecraft/class_437.method_25410 (II)V
      // 61: goto 71
      // 64: ldc2_w 5429430038173537340
      // 67: lload 3
      // 68: pop2
      // 69: pop2
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/client/impl/C_00B5FB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: aload 2
      // 72: iload 1
      // 73: iload 0
      // 74: invokespecial net/minecraft/class_437.method_25410 (II)V
      // 77: return
   }

   static {
      a();
      long var0 = a ^ 25913146996325L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "°j\rG\u0099\u0014uç¤>ÁÕ£_\u00ad2";
      int var7 = "°j\rG\u0099\u0014uç¤>ÁÕ£_\u00ad2".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)((int)(var10 >>> 56)),
               (byte)((int)(var10 >>> 48)),
               (byte)((int)(var10 >>> 40)),
               (byte)((int)(var10 >>> 32)),
               (byte)((int)(var10 >>> 24)),
               (byte)((int)(var10 >>> 16)),
               (byte)((int)(var10 >>> 8)),
               (byte)((int)var10)
            }
         );
         long var10004 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      d = new Integer[2];
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31867;
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_00B5FB", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_00B5FB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 18;
               case 1 -> 4;
               case 2 -> 47;
               case 3 -> 59;
               case 4 -> 3;
               case 5 -> 54;
               case 6 -> 14;
               case 7 -> 42;
               case 8 -> 44;
               case 9 -> 23;
               case 10 -> 22;
               case 11 -> 33;
               case 12 -> 8;
               case 13 -> 5;
               case 14 -> 16;
               case 15 -> 1;
               case 16 -> 61;
               case 17 -> 50;
               case 18 -> 12;
               case 19 -> 29;
               case 20 -> 53;
               case 21 -> 9;
               case 22 -> 20;
               case 23 -> 19;
               case 24 -> 35;
               case 25 -> 38;
               case 26 -> 25;
               case 27 -> 15;
               case 28 -> 58;
               case 29 -> 60;
               case 30 -> 27;
               case 31 -> 34;
               case 32 -> 48;
               case 33 -> 43;
               case 34 -> 13;
               case 35 -> 31;
               case 36 -> 46;
               case 37 -> 56;
               case 38 -> 30;
               case 39 -> 62;
               case 40 -> 7;
               case 41 -> 28;
               case 42 -> 17;
               case 43 -> 36;
               case 44 -> 32;
               case 45 -> 21;
               case 46 -> 10;
               case 47 -> 24;
               case 48 -> 63;
               case 49 -> 40;
               case 50 -> 41;
               case 51 -> 0;
               case 52 -> 55;
               case 53 -> 11;
               case 54 -> 39;
               case 55 -> 57;
               case 56 -> 45;
               case 57 -> 49;
               case 58 -> 6;
               case 59 -> 26;
               case 60 -> 52;
               case 61 -> 37;
               case 62 -> 51;
               default -> 2;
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

   private static void a() {
      f[0] = "\fPP\u001e*\u001a\u0010JRB0\u000e\u0000I\u0019S4\u0006\u0006LC\u001e1\u0002\u0013N\u0019Ѯ";
      f[1] = "1;n\u0018X\u00001;yDT\u000f+pyZT\u001a,\u0001.\u0005\u0002";
      f[2] = "ZxB!}#ZxU}q,@3Ucq9GB\u0005> ";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "#kp\th*?qrUr>/r9Dv6)wc\t{/%7PKu=-ud";
      f[5] = "FFGR\u0011YFFP\u000e\u001dV\\\rP\u0010\u001dC[|\u0002IM";
      f[6] = "pGz;\u0000\u0013l]xg\u001a\u0007|^3v\u001e\u000fz[i;\u001b\u000boY3Ć";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "\u001c$Z~sq\u0000>X\"ie\u0010=\u00133mm\u00168I~hi\u0003:\u0013Ԕ";
      f[10] = "A'],5G]=_p/SM>\u0014a(@K{Ig3FG;],\u0005]A9_c)aK!Nk)U";
      f[11] = "\f\u0012,5^\u000f\u0010\b.iD\u001b\u0000\u000bex@\u0013\u0006\u000e?5E\u0017\u0013\feiI\u0014\u0007\u000595Ɂ";
      f[12] = "B\u0004af=\f^\u001ec:'\u0018N\u001d(+ \u000bHXu-;\rD\u0018af\u001c\u001cY\u0002o&(";
      f[13] = "P\u0010z@R\u0004[\u001fk\u000f3\nP\u0014oU";
      f[14] = "\u0000*\u0007\u0011n\u0001\u0000*\u0010Mb\u000e\u001aa\u0010Sb\u001b\u001d\u0010B\u000f7Y";
      f[15] = "AF\u0014guk]\\\u0016;o\u007fM_]*hlK\u001a\u0000,sjGZ\u0014gIkCV\u0016;T{Z@\u001a'`";
      f[16] = float.class;
      g[16] = "java/lang/Float";
      f[17] = "\\\u0015N\u0000JHW\u001a_O-JB\u0011_\u0004\u0016";
      f[18] = "\u001c11\u0012\u0015\u0004\u0017> ]y\u0007\u0019<\"\u0012U";
      f[19] = "h*y\u001da\u000fh*nAm\u0000ran_m\u0015u\u0010>\u0000>";
      f[20] = "[a4KIMY\u007f}(BVFz+V[\u0010R@'\u0004@I";
      f[21] = "^A>Vz<\\_w5q'CZ!KhaW";
      f[22] = "\u0003.\u001922=A5@|Rվ=nHv-%\u0002(Xvi";
      f[23] = "\u0012zH' |Pa\u0011i@ӵ,:\u0019c?d\u0013|\tc{";
      f[24] = "1Fi~V*|Y#;nН\u000e\u001cw}\u0016rnQh7S";
      f[25] = "oV<F&A>\u001b*\u0015\\\u00122X\u000b\u00158\u00002$dBdC&[n\u0017.\u0005_";
      f[26] = "2S0@BL?R/T?Mn^(VS\u007f?\u001ex\u000f?\u0015m\\$P[C=F'1";
      f[27] = "x\n\u001d>p\u00195\u0015W{HՅGR\b8$\u0018#\u0004X\"'y}Q\u0005)t\u0017)\u0001\b~H";
      f[28] = "Wy\u0006IQ\u0004\u001afL\fiˁhv\u0005X\t\u0004R,FLRd\u0002d\u0014Q\t^X'\u0000\ni\u000e\u0010u\u001dQSTSaF1\u0003\u001c\u0001|\u001d\u000bY_\u0015'}\u000bW\u0007\u0007 \u0013_\u0007\nP\u001c";
      f[29] = "=hPr\u007f03'R%O.0$ju+2;X\tr1#7<_\"+ V";
      f[30] = " .<'wrm1vbOӋ\u001fqy< .q%)1w\u0012";
      f[31] = "A\u0018P\u001byJ\u0010MJ\u001c\u001d_JCV\ntSsMV\u001ap5\u0010U\u000eYl\t\u0017]RY\u001d";
      f[32] = "\u0010Q\u000e%H2\u0001X\u001b4!,\u0011U\u0005.M\u001eF\u0014_x\u001fIAG\u001b%@-\u0017\u0017\u0001&!t\u0012W\t(E\"BM\nI\u001c'\u0002E\u0004-Jw\u0018FetO7\u0010H\u0001\"\u001f-\u0013)X'_%\u001dM\u000ewE&|\u0014\u000b7M(\u0018B[-NIF\u0017\u0006&\u001d'\u0012G\u000bq!";
      f[33] = "cBu\u007fLh0\u001e\u007f\u0012\u0019h1FrEM3c\u0013&\u0012Jg\"N\u007fv\u001c78M";
      f[34] = "T)*\u007f@A\u0007u \u0012\u0015A\u0006--EA\u001aTyp\u0012FN\u0015% v\u0010\u001e\u000f&";
      f[35] = "\u0018Z;_-4\u001b_`\rF>L\u001dbQ*\f\u001b\\9\u0007}[\u001b_aYz5O\u000fl\u000eF";
      f[36] = "\u0018i4T`kUv~\u0011XŸ'6qO77Ib!B`\u000b";
      f[37] = "*\u0015'r\u0016:yI-\u001fD[)OszU>qD&p-g/J)gH?$\u001f#\u001f";
      f[38] = "v7\u0011\u001dq\u001du2JO\u001a\u0017\"pH\u0013v%u1\u0014N#rr}\u0014JkNuuHJ\u001a";
      f[39] = "\u001b\u001cc^{\u0005\u0018\u00198\f\u0010\u000fO[:P|=\u0018\u001aa\u0006,jN_1[y\u0011_V$J\u0010WLY6Vt\u0001\u001cC57-\u0004\\K;S{TFHZ]h\u0003BG`\u0007+\u0017\u0019'`\ts\u0005\u001eI4Y~R\"";
      f[40] = "N\u001d\u0012a1\u001c\u001dA\u0018\fÏ}HF@ea\u0012KC\u001b7";
      f[41] = "X\u0013l\u0005,S\u0003Pm\u0003Eҷd\u001fh\u001f)L\u0000I8\u0005*-";
      f[42] = "`qIp\u0011V\"j\u0010>qѯ^dNs\u0017\r,hEuA";
      f[43] = "BT\u0004hx,OU\u001b|\u0005-\u001eY\u001c~i\u001fO\u0018D#\u0005u\u001d[\u0010xa#MA\u0013\u0019";
      f[44] = "P>SkHAA7Fz!_Q:X`Mm\u0001\u007f\u0004;\u0011:Q{\u00018GY\u00074H|!";
      f[45] = "d*I\u0007sF=+\u0017M\u0012B3nF\u0012~pd(\u0018E)'oc^\u0004oCbbA\u0010\u0012";
      f[46] = ">Lh\u0018rzh\u0003!\\\u0014e)\u00187\\pp/\u001cQMlp3\u0011k\u0017/dhq;_}y3Ka\u001ci\"S\u001c!Mu$-\t6\u0017q\u0019";
      f[47] = "\u0000D\u001b[S6YEE\u001122W\u0000\u0014N^\u0000\u0003AL\u00162n\u0001E\u001dB]m\u0004\u001eO)\biY\u0013HG\\9TDt";
      f[48] = "nO?}@&mJd/+,:\bfsG\u001emI:-\u0013Ij\u001axxJ-<Jb{+t9\njuO\"i\u0010i\u0014\u0011w4\u001b:zE'9L\u0006";
      f[49] = "Ed)LJ^\u001e'(J#ϝyh-VOA\u001d>}LL ";
      f[50] = "k0\bRIho$\u0005Np|:OP\u000f\u001fk0.\t\u000eA!";
      f[51] = "X}ZoyA\u000b!P\u0002'M\u001b}Vn\u0015\u001aZ!\u000b:BL\u001fv]k9]\u0016cL\u0002\u007fN\u0019qPf)\u001e\u0003r1?,^\u000b|Ui|D\b\u001d[z+@\u0007'\u00019?\u001bg'\u000fa-\u001c\ts_lz ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(930980956179589L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(930980956179589L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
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
               var23 = b(930980956179589L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 't' && var8 != 221 && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 251) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_00B5FB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
