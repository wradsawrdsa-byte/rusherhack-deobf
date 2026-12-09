package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class RotationUtils implements Globals {
   private static final long a = C_D10D50.a(7240511661335403895L, -7892499943350106104L, MethodHandles.lookup().lookupClass()).a(64979659417630L);
   private static final Object[] b = new Object[34];
   private static final String[] c = new String[34];

   public static float[] getRotations(class_243 param0, class_243 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/RotationUtils.a J
      // 003: ldc2_w 61661214258683
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 9063322082307741462
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 015: ldc2_w 9062825341906904060
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w 9063155980889498064
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 027: ldc2_w 9062492733635432985
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 030: fstore 7
      // 032: ldc2_w 9062825341906904060
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03b: ldc2_w 9063155980889498064
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 044: ldc2_w 9063429624003420139
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 04d: fstore 8
      // 04f: astore 4
      // 051: aload 0
      // 052: dup
      // 053: dup_x1
      // 054: ldc2_w 9063096657643421140
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: getfield net/minecraft/class_243.field_1352 D
      // 05d: aload 1
      // 05e: ldc2_w 9063096657643421140
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: getfield net/minecraft/class_243.field_1352 D
      // 067: dsub
      // 068: d2f
      // 069: fstore 0
      // 06a: ldc2_w 9062667129446495156
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: getfield net/minecraft/class_243.field_1351 D
      // 073: aload 1
      // 074: ldc2_w 9062667129446495156
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: getfield net/minecraft/class_243.field_1351 D
      // 07d: dsub
      // 07e: d2f
      // 07f: fstore 5
      // 081: ldc2_w 9062744328932900694
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: getfield net/minecraft/class_243.field_1350 D
      // 08a: aload 1
      // 08b: ldc2_w 9062744328932900694
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: getfield net/minecraft/class_243.field_1350 D
      // 094: dsub
      // 095: d2f
      // 096: fstore 6
      // 098: fload 0
      // 099: dup
      // 09a: fmul
      // 09b: fload 6
      // 09d: dup
      // 09e: fmul
      // 09f: fadd
      // 0a0: ldc2_w 9063014008931885009
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokestatic net/minecraft/class_3532.method_15355 (F)F
      // 0a9: fstore 9
      // 0ab: fload 6
      // 0ad: f2d
      // 0ae: fload 0
      // 0af: f2d
      // 0b0: ldc2_w 9064138897841176355
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokestatic net/minecraft/class_3532.method_15349 (DD)D
      // 0b9: ldc2_w 9064082084032035117
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokestatic java/lang/Math.toDegrees (D)D
      // 0c2: d2f
      // 0c3: ldc 90.0
      // 0c5: fsub
      // 0c6: fstore 0
      // 0c7: fload 5
      // 0c9: f2d
      // 0ca: fload 9
      // 0cc: f2d
      // 0cd: ldc2_w 9064138897841176355
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokestatic net/minecraft/class_3532.method_15349 (DD)D
      // 0d6: ldc2_w 9064082084032035117
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokestatic java/lang/Math.toDegrees (D)D
      // 0df: dneg
      // 0e0: d2f
      // 0e1: fstore 5
      // 0e3: bipush 2
      // 0e4: bipush 1
      // 0e5: dup
      // 0e6: pop2
      // 0e7: newarray 6
      // 0e9: bipush 1
      // 0ea: dup
      // 0eb: pop2
      // 0ec: dup
      // 0ed: bipush 5
      // 0ee: bipush 3
      // 0ef: ishr
      // 0f0: bipush 1
      // 0f1: dup
      // 0f2: pop2
      // 0f3: fload 0
      // 0f4: fload 7
      // 0f6: dup_x1
      // 0f7: fsub
      // 0f8: ldc2_w 9062422070733852097
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokestatic net/minecraft/class_3532.method_15393 (F)F
      // 101: fadd
      // 102: fastore
      // 103: dup
      // 104: bipush 2
      // 105: bipush 3
      // 106: ixor
      // 107: dup
      // 108: dup
      // 109: pop2
      // 10a: fload 5
      // 10c: fload 8
      // 10e: dup_x1
      // 10f: fsub
      // 110: ldc2_w 9062422070733852097
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: invokestatic net/minecraft/class_3532.method_15393 (F)F
      // 119: fadd
      // 11a: fastore
      // 11b: aload 4
      // 11d: ifnull 157
      // 120: ldc2_w 9063239228326638806
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 129: ifeq 14d
      // 12c: goto 13c
      // 12f: ldc2_w 9062923057508441930
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/api/utils/RotationUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: bipush 0
      // 13d: goto 14e
      // 140: ldc2_w 9062923057508441930
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/api/utils/RotationUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: bipush 1
      // 14e: ldc2_w 9062604823518166355
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 157: areturn
   }

   public static float[] getRotations(class_243 var0) {
      long var1 = a ^ 17373426285798L;
      long var10000 = 3807978718893681377L;
      long var10001 = 3808914441857362125L;
      var10001 = 3808499974452593702L;
      class_243 var3 = Globals.mc.field_1724.method_33571();
      long var10002 = 3808259338733639852L;
      return getRotations(var3, var0);
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 45;
               case 1 -> 42;
               case 2 -> 9;
               case 3 -> 19;
               case 4 -> 3;
               case 5 -> 30;
               case 6 -> 39;
               case 7 -> 11;
               case 8 -> 12;
               case 9 -> 18;
               case 10 -> 35;
               case 11 -> 26;
               case 12 -> 22;
               case 13 -> 56;
               case 14 -> 33;
               case 15 -> 50;
               case 16 -> 15;
               case 17 -> 16;
               case 18 -> 24;
               case 19 -> 8;
               case 20 -> 34;
               case 21 -> 37;
               case 22 -> 43;
               case 23 -> 46;
               case 24 -> 57;
               case 25 -> 10;
               case 26 -> 41;
               case 27 -> 28;
               case 28 -> 36;
               case 29 -> 61;
               case 30 -> 6;
               case 31 -> 4;
               case 32 -> 13;
               case 33 -> 48;
               case 34 -> 40;
               case 35 -> 55;
               case 36 -> 60;
               case 37 -> 7;
               case 38 -> 52;
               case 39 -> 0;
               case 40 -> 53;
               case 41 -> 32;
               case 42 -> 62;
               case 43 -> 51;
               case 44 -> 1;
               case 45 -> 54;
               case 46 -> 14;
               case 47 -> 49;
               case 48 -> 63;
               case 49 -> 20;
               case 50 -> 59;
               case 51 -> 31;
               case 52 -> 2;
               case 53 -> 29;
               case 54 -> 25;
               case 55 -> 44;
               case 56 -> 38;
               case 57 -> 47;
               case 58 -> 27;
               case 59 -> 17;
               case 60 -> 5;
               case 61 -> 58;
               case 62 -> 23;
               default -> 21;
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

   private static void b() {
      b[0] = "|-h0!\"|-\u007fl--ff\u007fr-8a\u0017/+\u007fy";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = "KfqXA,Kff\u0004M#Q-f\u001aM6V\\7B\u001f";
      b[3] = double.class;
      c[3] = "java/lang/Double";
      b[4] = "1kWR]q1k@\u000eQ~+ @\u0010Qk,Q\u0010M\u0000";
      b[5] = "\r\u0010\u0005v!v\r\u0010\u0012*-y\u0017[\u00124-l\u0010*Flz";
      b[6] = "\u0018t\u0010BL\u0010\u0004n\u0012\u001eV\u0004\u0014mY\u000fQ\u0017\u0012(\u0004\tJ\u0011\u001eh\u0010Bm\u0000\u0003r\u001e\u0002Y";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "/\u0018\n\t)T3\u0002\bU3@#\u0001CD7H%\u0004\u0019\t:Q)D\u0018S2M3D$S>L\u0015\u001e\u0004K(";
      b[9] = "\u001b:S0\u007f9\u00105B\u007f\u0002!\u00032K6";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "I+r6ntU1pjt`E2;{phC7a6}qOwRtscG5f";
      b[12] = "&\u0002I>p\u0000:\u0018Kbj\u0014*\u001b\u0000sn\u001c,\u001eZ>c\u0005 ^[dk\u0019:^|\u007fv\u0014=\u0019A~W\u0001 \u001c]";
      b[13] = "\u0003\rhCKX\u0003\r\u007f\u001fGW\u0019F\u007f\u0001GB\u001e7-X\u0017";
      b[14] = "<o3*M/7`\"e.\"\"f";
      b[15] = "\n\u0013";
      b[16] = "R|$\u000e>\u0001Ys5A_\u000fRx1\u001b";
      b[17] = "%t\frB\b<6[\tA\u001e=*ResJ|q\b4$Jp-\u000b5\u001fI;0\u000f\t\u001dB&t\t2\u001e\t;p5";
      b[18] = "rr\u0012B\u001em%kL\u0003qi*`J\u0014&>p0\u0014xK:*=T\u001b\u000f<vk";
      b[19] = "]\u0013b\u0004h\u0002\u000f\u00171\u0010\u0011\u0015\u0007G9\u0006FBY\u0010aj*\u0007\u0004\u001b-\f{\u0003\u0019\u001a";
      b[20] = "Ts)n\u0004\u0014\u0011|<rcξh'8m\u0002\u0004\u0012\"+nYe";
      b[21] = "\u0007E\u000e\u0019*rG\u0005S\u0003\u0014Ҵ:\u0006Q\u001b$.TR\n\u0002+\u0013";
      b[22] = "E\u0014`\u0010S-\u0014\u0010}\u0011#.\u0013\u0014bFO\u001cES?\u001e\u001aKG\u0017>\u001bL!\u0010\u000e`Z#";
      b[23] = ">1\u000ekH{o5\u0013j8xh1\f=TJ>sPg\u0005\u001d<|\u000bd\u0004&?7\u0016`8";
      b[24] = "kh>\u0019$\u001er*ib'\bs6`\u000e\u0015\\2m6YB\\>19^y_u,=b{Thh;Yx\u001ful\u0007";
      b[25] = "M\\BLCY\u001cX_M3Z\u001b\\@\u001a_hM\u001e\u001c@\u000f?O\u0011GC\u000f\u0004LZZG3";
      b[26] = "w}v\u0006jM.p)C\u0014P*pB\u001ehV;m\u007f\u001fo?~s$C{U)jz\u0002\u0014\u000680\"\u0016~Q!ncy~\u0005<m!\u0014hM*k\u0018";
      b[27] = "s/ue\u000b\r6 `ylƘO{df\r\u001d5~weV|p%:v\u000f\u001b1<{ml";
      b[28] = "o\u0003*On\u00018\u001at\u000e\u0001\u00057\u0011r\u0019VRmA/u;V7Ll\u0016\u007fPk\u001a";
      b[29] = "\".yz\u0007\ru7';h\tz<!,?^ l}@RZza?#\u0016\\&7";
      b[30] = "Jgpq\u000eODj.c4S\u0011Z.#\u000bX\u0003#|'XL";
      b[31] = "GWg,X\u000b\u001eZ8i&\u0010w\u00178,WH\u0017D37\u0016yF\u0017v\"\u0017\u0019\u0015\u001cmc&";
      b[32] = "UU\u000fJR9PL\f\\c%[r\u0005\\\u00194QEh\t^8\fD\u000bMXdZ>R\u000e\u0002iF]\u0016\b^?<";
      b[33] = "[Jn\u0014\u0003:B\b9o\u0000,C\u00140\u00032x\u0002Ok^e{\u0002\u0015g\u0015\u0006?\u0004I1o_|^D-\f\u001bz\u0002\u0012WUX \u000f\u000e4\u0011^|Yt";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1145528087513584L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1145528087513584L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(1145528087513584L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 244 && var8 != 'J' && var8 != 255) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 218) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/RotationUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
