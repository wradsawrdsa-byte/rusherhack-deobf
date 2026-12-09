package org.rusherhack.core.utils;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class Timer {
   private long Ӊ;
   private static int ϩ;
   private static final long a = C_D10D50.a(-2363612283887309037L, 6632359119311428035L, MethodHandles.lookup().lookupClass()).a(172704952707021L);
   private static final long[] b;
   private static final Long[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[16];
   private static final String[] f = new String[16];

   public void reset() {
      long var1 = a ^ 74139552408657L;
      long var10001 = -622246153057322661L;
      var10001 = System.currentTimeMillis();
      long var10002 = -622471418294200763L;
      this.Ӊ = var10001;
   }

   public long getTime() {
      long var1 = a ^ 73998666277068L;
      long var10000 = 3729075373492862406L;
      var10000 = System.currentTimeMillis();
      long var10002 = 3729413337598218968L;
      return var10000 - this.Ӊ;
   }

   public boolean ticksPassed(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Timer.a J
      // 03: ldc2_w 29432137152027
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1938866309864673218
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: ldc2_w -1939063784675923183
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokestatic java/lang/System.currentTimeMillis ()J
      // 20: aload 1
      // 21: ldc2_w -1939133743947676657
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: getfield org/rusherhack/core/utils/Timer.Ӊ J
      // 2a: lsub
      // 2b: iload 0
      // 2c: i2l
      // 2d: sipush 10056
      // 30: ldc2_w 7942997761733136443
      // 33: lload 2
      // 34: lxor
      // 35: invokedynamic x (IJ)J bsm=org/rusherhack/core/utils/Timer.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: lmul
      // 3b: lcmp
      // 3c: iload 4
      // 3e: ifne 6c
      // 41: iflt 68
      // 44: goto 54
      // 47: ldc2_w -1938925273035346536
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/core/utils/Timer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: bipush 2
      // 55: bipush 3
      // 56: ixor
      // 57: dup
      // 58: dup
      // 59: pop2
      // 5a: ireturn
      // 5b: ldc2_w -1938925273035346536
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: checkcast net/minecraft/class_151
      // 64: invokestatic org/rusherhack/core/utils/Timer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67: athrow
      // 68: bipush 0
      // 69: bipush 1
      // 6a: dup
      // 6b: pop2
      // 6c: ireturn
   }

   public void setTime(long var1) {
      long var3 = a ^ 104048032616964L;
      long var10002 = -9148618133717327856L;
      this.Ӊ = var1;
   }

   public Timer() {
      this(System.currentTimeMillis());
   }

   public int getTicksPassed() {
      long var1 = a ^ 76725917357599L;
      long var10000 = 365724842530032405L;
      var10000 = System.currentTimeMillis();
      long var10002 = 365511951077237771L;
      return (int)((var10000 - this.Ӊ) / a<"x">(9403, 8757230704591107021L ^ var1));
   }

   public boolean passed(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Timer.a J
      // 03: ldc2_w 62810461213527
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 25861310648800626
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 11: istore 5
      // 13: ldc2_w 25662766392004189
      // 16: lload 3
      // 17: pop2
      // 18: pop2
      // 19: invokestatic java/lang/System.currentTimeMillis ()J
      // 1c: aload 0
      // 1d: ldc2_w 25600782907236675
      // 20: lload 3
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/core/utils/Timer.Ӊ J
      // 26: lsub
      // 27: l2d
      // 28: dload 1
      // 29: dcmpl
      // 2a: iload 5
      // 2c: ifne 5a
      // 2f: iflt 56
      // 32: goto 42
      // 35: ldc2_w 25805916559214804
      // 38: lload 3
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/core/utils/Timer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: bipush 5
      // 43: bipush 2
      // 44: ishr
      // 45: dup
      // 46: dup
      // 47: pop2
      // 48: ireturn
      // 49: ldc2_w 25805916559214804
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/core/utils/Timer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: bipush 0
      // 57: bipush 1
      // 58: dup
      // 59: pop2
      // 5a: ireturn
   }

   public Timer(long var1) {
      long var3 = a ^ 1052012267681L;
      super();
      long var10002 = -2617495104738051403L;
      this.Ӊ = var1;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Timer.a J
      // 03: ldc2_w 112902430329800
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 3
      // 0f: ishl
      // 10: bipush 2
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 4
      // 14: dup
      // 15: ishl
      // 16: bipush 5
      // 17: bipush 3
      // 18: bipush 5
      // 19: iand
      // 1a: ishl
      // 1b: ixor
      // 1c: aload 5
      // 1e: checkcast java/lang/String
      // 21: dup
      // 22: astore 5
      // 24: ldc2_w -7438813726127327108
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: invokevirtual java/lang/String.length ()I
      // 2d: dup
      // 2e: newarray 5
      // 30: bipush 1
      // 31: dup
      // 32: pop2
      // 33: swap
      // 34: bipush 3
      // 35: bipush 1
      // 36: ishr
      // 37: isub
      // 38: dup_x2
      // 39: istore 0
      // 3a: astore 3
      // 3b: istore 6
      // 3d: dup_x2
      // 3e: pop2
      // 3f: istore 4
      // 41: iflt 95
      // 44: aload 3
      // 45: aload 5
      // 47: iload 0
      // 48: dup_x1
      // 49: ldc2_w -7438272794401057895
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual java/lang/String.charAt (I)C
      // 52: iinc 0 -1
      // 55: iload 4
      // 57: ixor
      // 58: i2c
      // 59: castore
      // 5a: iload 0
      // 5b: iflt 95
      // 5e: goto 6e
      // 61: ldc2_w -7438554777716912053
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: checkcast net/minecraft/class_151
      // 6a: invokestatic org/rusherhack/core/utils/Timer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d: athrow
      // 6e: aload 3
      // 6f: aload 5
      // 71: iload 0
      // 72: iinc 0 -1
      // 75: dup_x1
      // 76: ldc2_w -7438272794401057895
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual java/lang/String.charAt (I)C
      // 7f: iload 6
      // 81: ixor
      // 82: i2c
      // 83: castore
      // 84: iload 0
      // 85: goto 41
      // 88: ldc2_w -7438554777716912053
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/core/utils/Timer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: new java/lang/String
      // 98: dup
      // 99: aload 3
      // 9a: invokespecial java/lang/String.<init> ([C)V
      // 9d: areturn
   }

   public static void ѽ(int var0) {
      ϩ = var0;
   }

   public static int Џ() {
      return ϩ;
   }

   public static int ƫ() {
      int var0 = Џ();

      try {
         return var0 == 0 ? 56 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var11 = a ^ 19894824562690L;
      a();
      long var10001 = -2085434288088674669L;
      ѽ(95);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "ÍÎ¹È\u0092f\t´\u001a\bO×ß\u000f\r\u008b";
      int var5 = "ÍÎ¹È\u0092f\t´\u001a\bO×ß\u000f\r\u008b".length();
      byte var2 = 0;

      do {
         byte var13 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var13, var2).getBytes("ISO-8859-1");
         int var14 = var3++;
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
         byte var15 = -1;
         var6[var14] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new Long[2];
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21094;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/core/utils/Timer", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/core/utils/Timer" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 30;
               case 2 -> 38;
               case 3 -> 60;
               case 4 -> 61;
               case 5 -> 59;
               case 6 -> 23;
               case 7 -> 26;
               case 8 -> 37;
               case 9 -> 18;
               case 10 -> 21;
               case 11 -> 8;
               case 12 -> 25;
               case 13 -> 62;
               case 14 -> 33;
               case 15 -> 53;
               case 16 -> 36;
               case 17 -> 35;
               case 18 -> 40;
               case 19 -> 31;
               case 20 -> 45;
               case 21 -> 54;
               case 22 -> 1;
               case 23 -> 49;
               case 24 -> 3;
               case 25 -> 46;
               case 26 -> 12;
               case 27 -> 5;
               case 28 -> 27;
               case 29 -> 17;
               case 30 -> 24;
               case 31 -> 6;
               case 32 -> 63;
               case 33 -> 34;
               case 34 -> 55;
               case 35 -> 7;
               case 36 -> 48;
               case 37 -> 43;
               case 38 -> 15;
               case 39 -> 13;
               case 40 -> 41;
               case 41 -> 0;
               case 42 -> 42;
               case 43 -> 50;
               case 44 -> 19;
               case 45 -> 52;
               case 46 -> 28;
               case 47 -> 14;
               case 48 -> 58;
               case 49 -> 9;
               case 50 -> 57;
               case 51 -> 20;
               case 52 -> 47;
               case 53 -> 2;
               case 54 -> 32;
               case 55 -> 11;
               case 56 -> 39;
               case 57 -> 56;
               case 58 -> 29;
               case 59 -> 22;
               case 60 -> 44;
               case 61 -> 51;
               case 62 -> 4;
               default -> 10;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "X\u000e\"+\u0001MD\u0014 w\u001bYT\u0017kf\u001cJRR0q\u001aTDR\u0011l\u001e]E";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = long.class;
      f[3] = "java/lang/Long";
      e[4] = "7JJ\"Y\u0002<E[m$\u0017._Y.";
      e[5] = "\u001dOF{!\u0001\u001dOQ'-\u000e\u0007\u0004Q9-\u001b\u0000u\u0003`}";
      e[6] = "uu>Y/)~z/\u0016R1m}&_";
      e[7] = char.class;
      f[7] = "java/lang/Character";
      e[8] = "fND\u000b~,mAUD\u001f\"fJQ\u001e";
      e[9] = "Rjh\u001b\u001a\u0014Nezfѓy@0v\u001fZ\u0017Dvkf\u001cCZs9\u0002\u0016\u0018\u0007?\u0006";
      e[10] = "(U\u0004v\u0014\u001c4Z\u0016\u000bөq~[\nj\u0016\u000b\u007f_Pw";
      e[11] = ":F!l\u0011\b}\u00175i~]f\u001e&\u001c\u00026xI,,\u0002X|\u000f1UC\u000f9J=(BTj\u0006\\";
      e[12] = "\u0011F<V^\u0005V\u0017(S1_@\u0011.\u0013Q;SI1\u0016MUW\u000f,o";
      e[13] = "\"h5\u0018w0&'v\f\u0013gd\"5\u001fupE9*\u001fVm}<.\t\u00136s8.Li7wb3r";
      e[14] = "2o{\u001dK\u001a.`i`ǔw 5e\u0019\u000b\u0019$sx`";
      e[15] = "YyW'E\tEvEZ\u0010d\u000emD+\u0019\u0002TcB9y_E`H:\u001f\u0005KfZZ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(563929077952592L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(563929077952592L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(563929077952592L, 0L);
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
         if (var8 != 228 && var8 != 204 && var8 != 236 && var8 != 'L') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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
         throw new RuntimeException("org/rusherhack/core/utils/Timer" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
