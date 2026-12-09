package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class C_AA330E {
   private static final Object[] a = new Object[14];
   private static final String[] b = new String[14];

   static {
      long var0 = C_D10D50.a(1646978794281664743L, 143091116173263780L, MethodHandles.lookup().lookupClass()).a(269671300896332L) ^ 26319415078363L;
      a();
      int[] var10000 = new int[a<"E">(534498282482464154L, var0).length];
      boolean var10002 = true;
      î = var10000;

      try {
         a<"ú">(534561858861726639L, var0)[a<"ó">(a<"ú">(534382449700899162L, var0), 534118057390479714L, var0)] = 5 >> 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var10000 = a<"ú">(534561858861726639L, var0);
         int var10001 = a<"ó">(a<"ú">(534602717839154664L, var0), 534118057390479714L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"ú">(534561858861726639L, var0);
         int var12 = a<"ó">(a<"ú">(534287831182555238L, var0), 534118057390479714L, var0);
         boolean var15 = true;
         var10000[var12] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"ú">(534561858861726639L, var0);
         int var13 = a<"ó">(a<"ú">(534226807725409350L, var0), 534118057390479714L, var0);
         boolean var16 = true;
         var10000[var13] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"ú">(534561858861726639L, var0);
         int var14 = a<"ó">(a<"ú">(534368503964023846L, var0), 534118057390479714L, var0);
         boolean var17 = true;
         var10000[var14] = 5;
      } catch (NoSuchFieldError var3) {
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
               case 0 -> 8;
               case 1 -> 16;
               case 2 -> 0;
               case 3 -> 40;
               case 4 -> 17;
               case 5 -> 28;
               case 6 -> 36;
               case 7 -> 47;
               case 8 -> 44;
               case 9 -> 58;
               case 10 -> 2;
               case 11 -> 22;
               case 12 -> 1;
               case 13 -> 48;
               case 14 -> 10;
               case 15 -> 41;
               case 16 -> 24;
               case 17 -> 14;
               case 18 -> 62;
               case 19 -> 25;
               case 20 -> 11;
               case 21 -> 46;
               case 22 -> 63;
               case 23 -> 27;
               case 24 -> 15;
               case 25 -> 37;
               case 26 -> 9;
               case 27 -> 55;
               case 28 -> 4;
               case 29 -> 33;
               case 30 -> 52;
               case 31 -> 34;
               case 32 -> 20;
               case 33 -> 6;
               case 34 -> 7;
               case 35 -> 45;
               case 36 -> 60;
               case 37 -> 56;
               case 38 -> 39;
               case 39 -> 23;
               case 40 -> 42;
               case 41 -> 3;
               case 42 -> 61;
               case 43 -> 50;
               case 44 -> 21;
               case 45 -> 26;
               case 46 -> 53;
               case 47 -> 5;
               case 48 -> 35;
               case 49 -> 59;
               case 50 -> 57;
               case 51 -> 30;
               case 52 -> 12;
               case 53 -> 32;
               case 54 -> 51;
               case 55 -> 54;
               case 56 -> 31;
               case 57 -> 38;
               case 58 -> 43;
               case 59 -> 29;
               case 60 -> 18;
               case 61 -> 13;
               case 62 -> 19;
               default -> 49;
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
      a[0] = "s\u0010&a\u001c9o\n$=\u0006-\u007f\to,\u0001>yL/ \u001a%z\u000b\".\u001a%s\fo\u0001\u00018u\u0004(,\u000f8u\r/\u001b\u0017<y";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "M{X+G\u0000QaZw]\u0014Ab\u0011fY\u001cGgK+\\\u0018Re\u0011ќ";
      a[3] = "%!";
      a[4] = "h\u0005\u0013KEzA<\u000fQG&[(\u001fR\f7\\;\u0019\u0017L;G \u001aPA5G \u0013W\f\u001a\\=\u0015_K7R=\u0015VL\u0000J9\u0019\u0002";
      a[5] = "BU5#lqIZ$l\r\u007fBQ 6";
      a[6] = "\\t\u000fR\u0013jTzNn4Ka\u0003hn\u001e!\u0006xX\u0015\u0016/G";
      a[7] = "8\u007fR2~\u00190q\u0013\u000es\u00183.\tgpbf%\rl,\\`0\u0001l\u0014";
      a[8] = "\u0004DK-\u0017>\fJ\n\u00111\b))9\u0011\u001au^H\u001cj\u0012{\u001f";
      a[9] = "n\r1\u0001%$f\u0003p=\u0010\u0016S{M{\u0000_n\r1\u0001%$f\u0003p";
      a[10] = "\u0014\nTkQ3\u001c\u0004\u0015WE!\u0017G\u0004,;r\u000e\u0007\u000e+\np\u0012\u000bQW";
      a[11] = "$*\u000fQ\u0003\u0004,$Nm(9\r]2\nYB\u007fpI\u0002W\u0003";
      a[12] = "\u000b([7o+\u0003&\u001a\u000bE\u0011*Dfl5mPr\u001dd;,";
      a[13] = "e\u001b\u0018j\u0004\u0001&\u000e\bjbÖ\\OY3\\Ll\u0018\u0004k\u001a";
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
               var12 = b(371205329872552L, 0L);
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
               var23 = b(371205329872552L, 0L);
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
               var23 = b(371205329872552L, 0L);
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
         if (var8 != 'v' && var8 != 222 && var8 != 250 && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AA330E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
