package org.rusherhack.core.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MathUtils {
   private static String ɕ;
   private static final long a = C_D10D50.a(6612212433116939357L, 6499804360457545025L, MethodHandles.lookup().lookupClass()).a(99311337780954L);
   private static final Object[] b = new Object[29];
   private static final String[] c = new String[29];

   public static long clamp(long param0, long param2, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/MathUtils.a J
      // 03: ldc2_w 117401930947681
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6678083822042263265
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/core/utils/Timer.Џ ()I
      // 13: istore 8
      // 15: lload 0
      // 16: lload 2
      // 17: lcmp
      // 18: iload 8
      // 1a: ifeq 5b
      // 1d: ifge 41
      // 20: goto 31
      // 23: ldc2_w -6678331645061219333
      // 26: lload 6
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_151
      // 2d: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30: athrow
      // 31: lload 2
      // 32: lreturn
      // 33: ldc2_w -6678331645061219333
      // 36: lload 6
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: lload 0
      // 42: iload 8
      // 44: ifeq 70
      // 47: lload 4
      // 49: lcmp
      // 4a: goto 5b
      // 4d: ldc2_w -6678331645061219333
      // 50: lload 6
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: ifle 6f
      // 5e: lload 4
      // 60: lreturn
      // 61: ldc2_w -6678331645061219333
      // 64: lload 6
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: lload 0
      // 70: lreturn
   }

   public static int clamp(int param0, int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/MathUtils.a J
      // 03: ldc2_w 107531154061221
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 618863620607834843
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/utils/Timer.Џ ()I
      // 11: istore 5
      // 13: iload 0
      // 14: iload 2
      // 15: istore 0
      // 16: istore 2
      // 17: iload 2
      // 18: iload 1
      // 19: iload 5
      // 1b: ifeq 57
      // 1e: if_icmpge 40
      // 21: goto 31
      // 24: ldc2_w 618620197514678335
      // 27: lload 3
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_151
      // 2d: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30: athrow
      // 31: iload 1
      // 32: ireturn
      // 33: ldc2_w 618620197514678335
      // 36: lload 3
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: iload 2
      // 41: iload 5
      // 43: ifeq 6a
      // 46: iload 0
      // 47: goto 57
      // 4a: ldc2_w 618620197514678335
      // 4d: lload 3
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: if_icmple 69
      // 5a: iload 0
      // 5b: ireturn
      // 5c: ldc2_w 618620197514678335
      // 5f: lload 3
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: iload 2
      // 6a: ireturn
   }

   public static double round(double var0, double var2) {
      long var4 = a ^ 6097144016011L;
      double var10000 = var0 / var2;
      long var10001 = 1421761887922452413L;
      return (double)Math.round(var10000) * var2;
   }

   public static double[] calculateIntersection(double[] var0, double[] var1) {
      long var2 = a ^ 64658776419136L;
      int var10004 = 1;
      double var10001 = var0[3];
      int var10005 = 3 >> 1;
      double var5 = var10001 - var0[3 >> 1];
      int var30 = 3 ^ 3;
      boolean var10003 = true;
      double var23 = var0[var30];
      var10004 = (boolean)1;
      double var7 = var23 - var0[2];
      int var10002 = 3 ^ 3;
      var10004 = (boolean)1;
      var23 = var5 * var0[var10002];
      var10005 = 3 & 5;
      double var9 = var23 + var7 * var0[3 & 5];
      var10003 = true;
      var10001 = var1[3];
      var10005 = 4 ^ 5;
      double var11 = var10001 - var1[4 ^ 5];
      int var32 = 5 >> 3;
      var10003 = true;
      var23 = var1[var32];
      var10004 = (boolean)1;
      double var13 = var23 - var1[2];
      var10002 = 3 >> 2;
      var10004 = (boolean)1;
      var23 = var11 * var1[var10002];
      var10005 = 2 ^ 3;
      double var15 = var23 + var13 * var1[2 ^ 3];
      long var27 = 1473118853005383387L;
      int var28 = Timer.ƫ();
      double var17 = var5 * var13 - var11 * var7;
      int var4 = var28;

      try {
         int var36 = 1;
         double[] var29 = new double[2];
         var36 = (boolean)1;
         var36 = 3 >> 2;
         var10004 = (boolean)1;
         var29[var36] = (var13 * var9 - var7 * var15) / var17;
         var10004 = 3 >> 1;
         var29[3 >> 1] = (var5 * var15 - var11 * var9) / var17;
         long var34 = 1473014717250325678L;
         if (!Setting.ϓ()) {
            var4++;
            long var39 = 1472895873264234683L;
            Timer.ѽ(var4);
         }

         return var29;
      } catch (class_151 var19) {
         long var33 = 1472849464260922586L;
         throw a(var19);
      }
   }

   public static double round(double var0, int var2) {
      long var3 = a ^ 23888790087778L;

      try {
         if (var2 < 0) {
            return var0;
         }
      } catch (class_151 var5) {
         long var10001 = -7542768804693340168L;
         throw a(var5);
      }

      BigDecimal var10000 = new BigDecimal(var0);
      long var10002 = -7542836597585743637L;
      long var10003 = -7542549158174862315L;
      var10000 = var10000.setScale(var2, RoundingMode.HALF_UP);
      long var7 = -7542461558047992038L;
      return var10000.doubleValue();
   }

   public static double interpolate(double var0, double var2, double var4) {
      return var2 + (var0 - var2) * var4;
   }

   public static double distance(double var0, double var2, double var4, double var6, double var8, double var10) {
      long var12 = a ^ 81093337175615L;
      var6 = var0 - var6;
      var2 -= var8;
      var4 -= var10;
      double var10000 = var6 * var6 + var2 * var2 + var4 * var4;
      long var10001 = 2957849386861632974L;
      return Math.sqrt(var10000);
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/MathUtils.a J
      // 03: ldc2_w 121487656467818
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 4
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 3
      // 10: bipush 5
      // 11: iand
      // 12: ishl
      // 13: ixor
      // 14: bipush 4
      // 15: bipush 3
      // 16: ishl
      // 17: bipush 3
      // 18: bipush 5
      // 19: ixor
      // 1a: ixor
      // 1b: bipush 3
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 4
      // 1f: ixor
      // 20: aload 5
      // 22: checkcast java/lang/String
      // 25: dup
      // 26: astore 5
      // 28: ldc2_w -4442467857478599791
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/String.length ()I
      // 31: dup
      // 32: newarray 5
      // 34: bipush 1
      // 35: dup
      // 36: pop2
      // 37: swap
      // 38: bipush 5
      // 39: bipush 2
      // 3a: ishr
      // 3b: isub
      // 3c: dup_x2
      // 3d: istore 0
      // 3e: astore 3
      // 3f: istore 6
      // 41: dup_x2
      // 42: pop
      // 43: istore 4
      // 45: pop
      // 46: iflt 9a
      // 49: aload 3
      // 4a: aload 5
      // 4c: iload 0
      // 4d: dup_x1
      // 4e: ldc2_w -4441448933018941929
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual java/lang/String.charAt (I)C
      // 57: iinc 0 -1
      // 5a: iload 4
      // 5c: ixor
      // 5d: i2c
      // 5e: castore
      // 5f: iload 0
      // 60: iflt 9a
      // 63: goto 73
      // 66: ldc2_w -4442017663600272656
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast net/minecraft/class_151
      // 6f: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 72: athrow
      // 73: aload 3
      // 74: aload 5
      // 76: iload 0
      // 77: iinc 0 -1
      // 7a: dup_x1
      // 7b: ldc2_w -4441448933018941929
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual java/lang/String.charAt (I)C
      // 84: iload 6
      // 86: ixor
      // 87: i2c
      // 88: castore
      // 89: iload 0
      // 8a: goto 46
      // 8d: ldc2_w -4442017663600272656
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: new java/lang/String
      // 9d: dup
      // 9e: aload 3
      // 9f: invokespecial java/lang/String.<init> ([C)V
      // a2: areturn
   }

   public static double clamp(double param0, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/MathUtils.a J
      // 03: ldc2_w 53099375302587
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 7532539382321355461
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/core/utils/Timer.Џ ()I
      // 13: istore 8
      // 15: dload 0
      // 16: dload 2
      // 17: dcmpg
      // 18: iload 8
      // 1a: ifeq 5b
      // 1d: ifge 41
      // 20: goto 31
      // 23: ldc2_w 7533280060890214433
      // 26: lload 6
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_151
      // 2d: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30: athrow
      // 31: dload 2
      // 32: dreturn
      // 33: ldc2_w 7533280060890214433
      // 36: lload 6
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: dload 0
      // 42: iload 8
      // 44: ifeq 70
      // 47: dload 4
      // 49: dcmpl
      // 4a: goto 5b
      // 4d: ldc2_w 7533280060890214433
      // 50: lload 6
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: ifle 6f
      // 5e: dload 4
      // 60: dreturn
      // 61: ldc2_w 7533280060890214433
      // 64: lload 6
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: dload 0
      // 70: dreturn
   }

   public static float hypot(float var0, float var1) {
      long var2 = a ^ 111240248182917L;
      double var6 = (double)(var0 * var0 + var1 * var1);
      long var10001 = 4014476063060689780L;
      return (float)Math.sqrt(var6);
   }

   public static float clamp(float param0, float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/MathUtils.a J
      // 03: ldc2_w 115000471753145
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -1258003530862289721
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/utils/Timer.Џ ()I
      // 11: istore 5
      // 13: fload 0
      // 14: fload 2
      // 15: fstore 0
      // 16: fstore 2
      // 17: fload 2
      // 18: fload 1
      // 19: fcmpg
      // 1a: iload 5
      // 1c: ifeq 59
      // 1f: ifge 41
      // 22: goto 32
      // 25: ldc2_w -1258247494718491101
      // 28: lload 3
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: fload 1
      // 33: freturn
      // 34: ldc2_w -1258247494718491101
      // 37: lload 3
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: fload 2
      // 42: iload 5
      // 44: ifeq 6c
      // 47: fload 0
      // 48: fcmpl
      // 49: goto 59
      // 4c: ldc2_w -1258247494718491101
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: ifle 6b
      // 5c: fload 0
      // 5d: freturn
      // 5e: ldc2_w -1258247494718491101
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/core/utils/MathUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: fload 2
      // 6c: freturn
   }

   public static void Ś(String var0) {
      ɕ = var0;
   }

   public static String Ѳ() {
      return ɕ;
   }

   static {
      long var0 = a ^ 106607007607899L;
      a();
      long var10000 = -3212984202684921857L;
      if (Ѳ() != null) {
         long var10001 = -3213069877036301507L;
         Ś("HIoHc");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 15;
               case 2 -> 61;
               case 3 -> 31;
               case 4 -> 9;
               case 5 -> 16;
               case 6 -> 33;
               case 7 -> 44;
               case 8 -> 21;
               case 9 -> 19;
               case 10 -> 41;
               case 11 -> 42;
               case 12 -> 51;
               case 13 -> 56;
               case 14 -> 50;
               case 15 -> 63;
               case 16 -> 48;
               case 17 -> 2;
               case 18 -> 40;
               case 19 -> 29;
               case 20 -> 57;
               case 21 -> 10;
               case 22 -> 6;
               case 23 -> 62;
               case 24 -> 28;
               case 25 -> 55;
               case 26 -> 54;
               case 27 -> 39;
               case 28 -> 35;
               case 29 -> 17;
               case 30 -> 20;
               case 31 -> 52;
               case 32 -> 37;
               case 33 -> 60;
               case 34 -> 26;
               case 35 -> 53;
               case 36 -> 43;
               case 37 -> 25;
               case 38 -> 12;
               case 39 -> 13;
               case 40 -> 8;
               case 41 -> 36;
               case 42 -> 59;
               case 43 -> 30;
               case 44 -> 23;
               case 45 -> 46;
               case 46 -> 47;
               case 47 -> 4;
               case 48 -> 24;
               case 49 -> 32;
               case 50 -> 1;
               case 51 -> 49;
               case 52 -> 34;
               case 53 -> 22;
               case 54 -> 58;
               case 55 -> 5;
               case 56 -> 27;
               case 57 -> 38;
               case 58 -> 14;
               case 59 -> 11;
               case 60 -> 45;
               case 61 -> 3;
               case 62 -> 18;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "\r\u0019gqcg\u0006\u0016v>\u0000j\u0013\u0010";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = long.class;
      c[2] = "java/lang/Long";
      b[3] = "4\n\u001c\u001dC\u000e(\u0010\u001eAY\u001a8\u0013UP^\t>V\u000eGX\u0017(V6RE\u0013\u000e\f\u0012_B";
      b[4] = "MvdZuxMvs\u0006ywW=s\u0018ybPL!A)";
      b[5] = "@h0l`\u0001\\r20z\u0015Lqy!}\u0006J4\"6{\u0018\\4\u0003+\u007f\u0011]";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = "X|g\u001c\u0013-SsvSn5@t\u007f\u001a";
      b[8] = char.class;
      c[8] = "java/lang/Character";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "^\u0003a7Y=B\u0019ckC)R\u001a(zD:T_u|_<X\u001fa7x-E\u0005owL";
      b[11] = boolean.class;
      c[11] = "java/lang/Boolean";
      b[12] = "8\u001bP\u0010A\u00133\u000eN_-\u00175>C\u0012\u0006\u00133\u0016";
      b[13] = "L\u0018\u0006<3\tG\r\u0018sO\u000bS\u0017\u00144s\u0003k\u0016\u00148";
      b[14] = "HJ\u0015<U\u0006CE\u0004s4\bHN\u0000)";
      b[15] = "#.\u0011n\u0014G$bDtu^~wS^\t5\"!MqL\f`rRlu\b}uDeJ\u000e& T\u0017";
      b[16] = "1KhiGUd\nkoy^lG\fk\u0010Al;k?\u001dC8\u0002)l\u0002^\u0001\njz\u0016\u001d`\ni~D%1KhiGUd\nkoy";
      b[17] = "W\u0007.\u0013\\4\u0012]/]'Ίh\tkBDn\tXvW\u001cQ";
      b[18] = "X%\u0002HcZ\rd\u0001N]F\u000f(WE0t\u00011@L]SU*YD7\u0016W7=";
      b[19] = " \njVhm{\u000f:OWƣ\u001bNjV19\"\f9I,\u0000";
      b[20] = ";lX8\u0015{;o\\j-ZC\u0015l\u0000pB\n`\u001f-B\"k`\u001c)\u0010";
      b[21] = "^Q(\u0014\t\u0016^ZckL\u0016\u001fM~kOL\u001dOw\u0001\nN\u0000++\u000eH\u001c\u001aU*UQ\rb";
      b[22] = "{!}\u0017\u0005R $-\u000e:ъ@e}\u0017\\\u0006y'.\bA?~%<\u0002\u0003U/ !\u0012:";
      b[23] = "9NRSZOi\b\u0006\u0014+@\u0003K\u0017\u0016KXoHYA\u0015)9\u000eRLZE:@\u0005\u0012+";
      b[24] = "b\u000f\u0002W=UeCWM\\C2YUR<'c\u0000^He\u001e!SAU\\";
      b[25] = "z,O\u0015zGz'\u0004j>Y<*u\u0013x_\"3\u001fVzBF/H\u0015!E,jJ\bE";
      b[26] = "\u00180[I}TC5\u000bPBо#t[I$\u0000\u001a6\bV99";
      b[27] = "u5r&\u0016L%s&agŸO7xa\u001eK=044\u0004*qv6(^@ s+8g";
      b[28] = "\u0006Y\u000f+[dV\u001f[l*Ѹ<[\u0005lScN\\I9I\u0002";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(1005423419331349L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1005423419331349L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(1005423419331349L, 0L);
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
         if (var8 != 165 && var8 != 212 && var8 != 200 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/utils/MathUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
