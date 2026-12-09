package org.rusherhack.client.impl.render;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class C_95D876 {
   private static final Object[] a = new Object[15];
   private static final String[] b = new String[15];

   static {
      long var7 = C_D10D50.a(5961973391123055145L, -6070566971551332390L, MethodHandles.lookup().lookupClass()).a(201272885929898L) ^ 87610843301911L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var7 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var7 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6113926999676557413L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var27 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      int var10001 = -1;
      long var0 = var27;
      int[] var16 = new int[a<"í">(8592472006116562715L, var7).length];
      boolean var28 = true;
      ɚ = var16;

      try {
         a<"U">(8591928445116112032L, var7)[a<"i">(a<"U">(8592044334876922661L, var7), 8592544940506067027L, var7)] = 3 & 5;
      } catch (NoSuchFieldError var15) {
      }

      try {
         int[] var17 = a<"U">(8591928445116112032L, var7);
         var10001 = a<"i">(a<"U">(8592176763421279217L, var7), 8592544940506067027L, var7);
         boolean var10004 = true;
         var17[var10001] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         int[] var18 = a<"U">(8591928445116112032L, var7);
         var10001 = a<"i">(a<"U">(8592122619919830091L, var7), 8592544940506067027L, var7);
         boolean var30 = true;
         var18[var10001] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         int[] var19 = a<"U">(8591928445116112032L, var7);
         var10001 = a<"i">(a<"U">(8591774918811817348L, var7), 8592544940506067027L, var7);
         boolean var31 = true;
         var19[var10001] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         int[] var20 = a<"U">(8591928445116112032L, var7);
         var10001 = a<"i">(a<"U">(8592262932557208737L, var7), 8592544940506067027L, var7);
         boolean var32 = true;
         var20[var10001] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         int[] var21 = a<"U">(8591928445116112032L, var7);
         var10001 = a<"i">(a<"U">(8591851954929184958L, var7), 8592544940506067027L, var7);
         int var29 = (int)var0;
         boolean var33 = true;
         var21[var10001] = var29;
      } catch (NoSuchFieldError var10) {
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 13;
               case 1 -> 55;
               case 2 -> 4;
               case 3 -> 3;
               case 4 -> 15;
               case 5 -> 9;
               case 6 -> 37;
               case 7 -> 50;
               case 8 -> 31;
               case 9 -> 51;
               case 10 -> 34;
               case 11 -> 24;
               case 12 -> 33;
               case 13 -> 42;
               case 14 -> 46;
               case 15 -> 22;
               case 16 -> 25;
               case 17 -> 23;
               case 18 -> 49;
               case 19 -> 17;
               case 20 -> 20;
               case 21 -> 53;
               case 22 -> 28;
               case 23 -> 10;
               case 24 -> 62;
               case 25 -> 18;
               case 26 -> 45;
               case 27 -> 44;
               case 28 -> 8;
               case 29 -> 19;
               case 30 -> 26;
               case 31 -> 47;
               case 32 -> 39;
               case 33 -> 41;
               case 34 -> 38;
               case 35 -> 35;
               case 36 -> 61;
               case 37 -> 2;
               case 38 -> 21;
               case 39 -> 12;
               case 40 -> 56;
               case 41 -> 11;
               case 42 -> 40;
               case 43 -> 27;
               case 44 -> 59;
               case 45 -> 48;
               case 46 -> 57;
               case 47 -> 58;
               case 48 -> 43;
               case 49 -> 7;
               case 50 -> 1;
               case 51 -> 6;
               case 52 -> 60;
               case 53 -> 63;
               case 54 -> 14;
               case 55 -> 16;
               case 56 -> 32;
               case 57 -> 0;
               case 58 -> 30;
               case 59 -> 52;
               case 60 -> 29;
               case 61 -> 5;
               case 62 -> 54;
               default -> 36;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = "Z0}k/]Z0j7#R@{j)#GG\n;vw\u0004";
      a[1] = "@Gg5!\u0015vbg56Izm}~6Wzxz\u000fg\b.;2";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "\u000e&\u007f\u0010I\u001b\u0012<}LS\u000f\u0002?6]W\u0007\u0004:l\u0010R\u0003\u001186L^\u0000\u00051j\u0010é";
      a[4] = "D\u0004";
      a[5] = "D:3\u0011\u000eqO5\"^o\u007fD>&\u0004";
      a[6] = "Q\u001bcz*\u0015Z\u0016c\u000bo\u001cY\u0006tp\u0011L\u0003\n\u007fb*\u0016GB{\u000b";
      a[7] = "\u0005Y'P;\u000e\u000eT'!g\u0014\u0005X;HdnP[2Gq\u0000T[7Y\u0000";
      a[8] = "\"[L'\"\u000b)VLVw\n#_Z\u0001 Rv\u0000\bVu\u000b4J\r6~\u00064";
      a[9] = "n TOV\u000be-T>\u0003\no$BiTR:|\u0015>\u0001\u000bx1\u0015^\n\u0006x";
      a[10] = "SQ~Qn*X\\~ ;+RUhwls\u0007\n? 9*E@?@2'E";
      a[11] = "u\u0018jJbp~\u0015j;7qt\u001c|l`)!C!;5pc\t+[>}c";
      a[12] = "|5\u0019\u001ar_w8\u0019k'^}1\u000f<p\u0006(n^k%_j$X\u000b.Rj";
      a[13] = "/0=1O\u0006$==@\u001a\u0007.4+\u0017M_{k{@\u0018\u00069!| \u0013\u000b9";
      a[14] = "|iQ r\u0010:>Rz\u0015ȿF?B%h\u001f6fA'm";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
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
               var12 = b(371733632719409L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(371733632719409L, 0L);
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
                     a[var4] = var19;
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
               var23 = b(371733632719409L, 0L);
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
         if (var8 != 234 && var8 != 'r' && var8 != 'U' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 237) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_95D876" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
