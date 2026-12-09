package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class EntityUtils implements Globals {
   private static final long a = C_D10D50.a(-4336925947080066330L, -5830311854145774778L, MethodHandles.lookup().lookupClass()).a(9248134465988L);
   private static final String b;
   private static final Object[] c = new Object[29];
   private static final String[] d = new String[29];

   public static String getNameForEntity(class_1297 var0) {
      long var1 = a ^ 39671288248293L;
      long var10000 = -4823436165560022523L;
      String var3 = ItemUtils.ү();
      class_1297 var5 = var0;

      label30: {
         label25: {
            try {
               var9 = var5;
               if (var3 != null) {
                  break label30;
               }

               if (var5 instanceof class_1542) {
                  break label25;
               }
            } catch (class_151 var6) {
               long var10001 = -4823708157183563132L;
               throw a(var6);
            }

            var9 = var0;
            break label30;
         }

         class_1542 var4 = (class_1542)var0;
         long var14 = -4823592009395079533L;
         class_2561 var10 = var0.method_5477();
         var14 = -4824437486799623280L;
         String var7 = var10.getString();
         var14 = -4824134934577325530L;
         class_1799 var11 = var4.method_6983();
         var14 = -4823673306103554590L;
         int var8;
         int var12 = var8 = var11.method_7947();
         int var18 = 5 >> 2;
         int var10003 = 5 >> 2;
         if (var12 > var18) {
            var7 = var7 + b + var8;
         }

         return var7;
      }

      long var19 = -4823592009395079533L;
      class_2561 var13 = var9.method_5477();
      var19 = -4824437486799623280L;
      return var13.getString();
   }

   public static class_243 interpolateEntityVec(class_1297 var0, float var1) {
      long var2 = a ^ 58425258740199L;
      double[] var5 = a<"¥">(var0, var1, -9004168013711723148L, var2);
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      double var10002 = var5[var10003];
      int var10006 = 5 >> 2;
      double var7 = var5[5 >> 2];
      boolean var10007 = true;
      return new class_243(var10002, var7, var5[2]);
   }

   public static double[] interpolateEntityPosition(class_1297 param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/EntityUtils.a J
      // 003: ldc2_w 14451861449030
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2041081242415295322
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: fload 1
      // 015: fstore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 085
      // 01d: ldc2_w -2041025762569735596
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_1297.field_6012 I
      // 026: ifne 084
      // 029: goto 039
      // 02c: ldc2_w -2040808151251340249
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/utils/EntityUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 3
      // 03a: bipush 1
      // 03b: dup
      // 03c: pop2
      // 03d: newarray 7
      // 03f: bipush 1
      // 040: dup
      // 041: pop2
      // 042: dup
      // 043: bipush 3
      // 044: bipush 4
      // 045: iand
      // 046: bipush 1
      // 047: dup
      // 048: pop2
      // 049: aload 1
      // 04a: ldc2_w -2041370033585367517
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 053: dastore
      // 054: dup
      // 055: bipush 3
      // 056: bipush 5
      // 057: iand
      // 058: dup
      // 059: dup
      // 05a: pop2
      // 05b: aload 1
      // 05c: ldc2_w -2040874080190731652
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 065: dastore
      // 066: dup
      // 067: bipush 2
      // 068: bipush 1
      // 069: dup
      // 06a: pop2
      // 06b: aload 1
      // 06c: ldc2_w -2040541282600606524
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 075: dastore
      // 076: areturn
      // 077: ldc2_w -2040808151251340249
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/api/utils/EntityUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: aload 1
      // 085: dup
      // 086: ldc2_w -2041370033585367517
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 08f: aload 1
      // 090: dup_x2
      // 091: ldc2_w -2040918465369899302
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: getfield net/minecraft/class_1297.field_6014 D
      // 09a: fload 0
      // 09b: f2d
      // 09c: ldc2_w -2041182089600080158
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 0a5: dstore 5
      // 0a7: ldc2_w -2040874080190731652
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 0b0: aload 1
      // 0b1: ldc2_w -2040601460077750507
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getfield net/minecraft/class_1297.field_6036 D
      // 0ba: fload 0
      // 0bb: f2d
      // 0bc: ldc2_w -2041182089600080158
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 0c5: dstore 7
      // 0c7: ldc2_w -2040541282600606524
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 0d0: aload 1
      // 0d1: ldc2_w -2040462764568945038
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getfield net/minecraft/class_1297.field_5969 D
      // 0da: fload 0
      // 0db: f2d
      // 0dc: ldc2_w -2041182089600080158
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 0e5: dstore 9
      // 0e7: bipush 3
      // 0e8: bipush 1
      // 0e9: dup
      // 0ea: pop2
      // 0eb: newarray 7
      // 0ed: bipush 1
      // 0ee: dup
      // 0ef: pop2
      // 0f0: dup
      // 0f1: bipush 3
      // 0f2: bipush 2
      // 0f3: ishr
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: dload 5
      // 0f9: dastore
      // 0fa: dup
      // 0fb: bipush 5
      // 0fc: bipush 2
      // 0fd: ishr
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: dload 7
      // 103: dastore
      // 104: dup
      // 105: bipush 2
      // 106: bipush 1
      // 107: dup
      // 108: pop2
      // 109: dload 9
      // 10b: dastore
      // 10c: areturn
   }

   static {
      b();
      long var0 = a ^ 33399360814505L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("VdÒ'(Î\"Ý".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 20;
               case 2 -> 12;
               case 3 -> 6;
               case 4 -> 1;
               case 5 -> 47;
               case 6 -> 42;
               case 7 -> 38;
               case 8 -> 27;
               case 9 -> 53;
               case 10 -> 28;
               case 11 -> 41;
               case 12 -> 19;
               case 13 -> 33;
               case 14 -> 22;
               case 15 -> 23;
               case 16 -> 25;
               case 17 -> 43;
               case 18 -> 58;
               case 19 -> 13;
               case 20 -> 32;
               case 21 -> 56;
               case 22 -> 7;
               case 23 -> 57;
               case 24 -> 45;
               case 25 -> 16;
               case 26 -> 11;
               case 27 -> 21;
               case 28 -> 8;
               case 29 -> 4;
               case 30 -> 44;
               case 31 -> 63;
               case 32 -> 31;
               case 33 -> 34;
               case 34 -> 14;
               case 35 -> 35;
               case 36 -> 54;
               case 37 -> 52;
               case 38 -> 50;
               case 39 -> 37;
               case 40 -> 5;
               case 41 -> 51;
               case 42 -> 61;
               case 43 -> 59;
               case 44 -> 17;
               case 45 -> 18;
               case 46 -> 46;
               case 47 -> 0;
               case 48 -> 9;
               case 49 -> 3;
               case 50 -> 62;
               case 51 -> 48;
               case 52 -> 2;
               case 53 -> 36;
               case 54 -> 29;
               case 55 -> 30;
               case 56 -> 49;
               case 57 -> 40;
               case 58 -> 60;
               case 59 -> 24;
               case 60 -> 39;
               case 61 -> 55;
               case 62 -> 15;
               default -> 26;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "{\u001cwMUMg\u0006u\u0011OYw\u0005>\u0000KQq\u0000dMFH}@e\u0017NTg@U\rSQ`\u0017E\u0017NTg";
      c[1] = "@[_\u001eE\u000e@[HBI\u0001Z\u0010H\\I\u0014]a\u001a\u0002\u0011P";
      c[2] = float.class;
      d[2] = "java/lang/Float";
      c[3] = "\u001fw";
      c[4] = "O!_k|_O!H7pPUjH)pER\u001b\u0019p'\u0007";
      c[5] = "\u0014f\\^vP\b|^\u0002lD\u0018\u007f\u0015\u0013hL\u001ezO^eU\u0012:N\u0004mI\b:r\u0004aH.`R\u001cw";
      c[6] = "|=\u0006g{\bw2\u0017(\u0006\u0010d5\u001ea";
      c[7] = "3\u000fL%Nx3\u000f[yBw)D[gBb.5\t>\u0012";
      c[8] = "loq\u001dRSlofA^\\v$f_^IqU4\u0004\u0006\u0003";
      c[9] = int.class;
      d[9] = "java/lang/Integer";
      c[10] = "\rB`m\u0018N\rBw1\u0014A\u0017\tw/\u0014T\u0010x%vA\u0015";
      c[11] = double.class;
      d[11] = "java/lang/Double";
      c[12] = "\u0014Y\u001a] H\bC\u0018\u0001:\\\u0018@S\u0010=O\u001e\u0005\b\u0007;Q\b\u00050\u0012&U._\u0014\u001f!";
      c[13] = "5.sU!\\>!b\u001a@R5*f@";
      c[14] = "\u001an{bY?Glb\"8=N~|<T\u000f\u00199'b\u0007X\u00132zfC \u00189z48";
      c[15] = "A\u000fAG@HM\u0002\u0015$GQP\u0012\u000b\\ASE\u0003\u001ci@KM\u0003\u0000|ALM\u0003\u0010C@7\u0015\u0013\u0016\u001dGPH\u0011\u000f]&\u000eIN\u001a\u0019\u001eZWFN$\u001c\u0006\\\u0016KBX\bV\u0005q";
      c[16] = "\u001b-\u00059\u001f\u0018F/\u001cy~\u001aO=\u0002g\u0012(\u001f}]?~DI<\u0018{\u0017@K\u007f\u001c\u0000";
      c[17] = "< J7s64x\u0010j\u000e/j;\u001d,v)h.\f;\u000e~<!M-vu7!\u001fV>~jz\u000b.5uj(pf>(1<\bm5(cG@fhsw?Kmh!\f";
      c[18] = "eQ?\u0017Vb,W{\u00119Ӿ^\u0015oGI+dIs\u0015ZY";
      c[19] = "+\u00044v\u0012;v\u0006-6s2s\u00057#$b*QiOM,*\u00173#\u00017|\u0010";
      c[20] = "Lf<\u001fO1\u0011d%_.8\u0014g?JyhM3g&\u001ef\u00137 ^\u0015m\u0013e";
      c[21] = "^:t\"\u0017P\u00038mbvR\n*s|\u001a`]m(\"F7Wfu&\rO\\mutv";
      c[22] = "g![=D}k,\u000f^K\u00026#\u0005/B~f!Pc\">x?\u001a>^nzjV^";
      c[23] = "1!D)\u0000\u0011r?\u001c10\ra/E'\\?3b\u0019\u007f0V|kZ \\\u001ag=]@";
      c[24] = "z^2\u001d(L~I1@\u0011\u0015(O#\u0019}'{\u0002sE\u0011M7R*Nh\u000e)\n2~";
      c[25] = "FjG.0B\u001bh^nQK\u001ekD{\u0006\u001bG=\u001e\u0017a\u0015\u0019;[oj\u001e\u0019i";
      c[26] = "\u001fO fg\u0003BM9&\u0006\u0001K_'8j3\u001c\u0018|e?d\u0016\u0013!b}\u001c\u001d\u0018!0\u0006";
      c[27] = "*y3\u0015:]w{*U[Trx0@\f\u0007\"+e,k\nu(/T`\u0001uz";
      c[28] = "$Fmudd D.q\u001fbrQKselyB\u00103rfo_*on4|-";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(975392192989620L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(975392192989620L, 0L);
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
                     c[var4] = var19;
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
               var23 = f(975392192989620L, 0L);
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
         if (var8 != 222 && var8 != 221 && var8 != 'j' && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 165) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/EntityUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
