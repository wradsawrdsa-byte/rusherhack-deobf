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
public final class C_EAA171 {
   private static final Object[] a = new Object[19];
   private static final String[] b = new String[19];

   static {
      long var0 = C_D10D50.a(5744096025837501903L, 5404757185900287823L, MethodHandles.lookup().lookupClass()).a(263571885882805L) ^ 42459497057779L;
      a();
      int[] var10000 = new int[a<"Y">(2196599713617956735L, var0).length];
      boolean var10002 = true;
      ԓ = var10000;

      try {
         a<"s">(2196316097789596284L, var0)[a<"Ú">(a<"s">(2196226033408588505L, var0), 2196173311472316906L, var0)] = 3 & 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"s">(2196316097789596284L, var0);
         int var10001 = a<"Ú">(a<"s">(2196528980908835490L, var0), 2196173311472316906L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var5) {
      }

      var10000 = new int[a<"Y">(2196422189741090035L, var0).length];
      var10002 = true;
      ш = var10000;

      try {
         a<"s">(2196655889791440425L, var0)[a<"Ú">(a<"s">(2196776212850228561L, var0), 2196389994393765485L, var0)] = 5 >> 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"s">(2196655889791440425L, var0);
         int var10 = a<"Ú">(a<"s">(2196749532553773407L, var0), 2196389994393765485L, var0);
         boolean var12 = true;
         var10000[var10] = 2;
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
               case 0 -> 53;
               case 1 -> 25;
               case 2 -> 51;
               case 3 -> 6;
               case 4 -> 21;
               case 5 -> 36;
               case 6 -> 49;
               case 7 -> 10;
               case 8 -> 41;
               case 9 -> 63;
               case 10 -> 28;
               case 11 -> 57;
               case 12 -> 2;
               case 13 -> 11;
               case 14 -> 13;
               case 15 -> 20;
               case 16 -> 22;
               case 17 -> 14;
               case 18 -> 7;
               case 19 -> 16;
               case 20 -> 23;
               case 21 -> 1;
               case 22 -> 55;
               case 23 -> 39;
               case 24 -> 12;
               case 25 -> 33;
               case 26 -> 9;
               case 27 -> 34;
               case 28 -> 38;
               case 29 -> 43;
               case 30 -> 32;
               case 31 -> 3;
               case 32 -> 40;
               case 33 -> 26;
               case 34 -> 27;
               case 35 -> 35;
               case 36 -> 15;
               case 37 -> 59;
               case 38 -> 60;
               case 39 -> 45;
               case 40 -> 30;
               case 41 -> 48;
               case 42 -> 24;
               case 43 -> 62;
               case 44 -> 56;
               case 45 -> 17;
               case 46 -> 4;
               case 47 -> 31;
               case 48 -> 50;
               case 49 -> 8;
               case 50 -> 47;
               case 51 -> 52;
               case 52 -> 58;
               case 53 -> 19;
               case 54 -> 61;
               case 55 -> 29;
               case 56 -> 42;
               case 57 -> 5;
               case 58 -> 37;
               case 59 -> 44;
               case 60 -> 54;
               case 61 -> 18;
               case 62 -> 0;
               default -> 46;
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
      a[0] = "\u000bLD\u001cd3\u000bLS@h<\u0011\u0007S^h)\u0016v\u0001\u0000?b";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "/I6J=03S4\u0016'$#P\u007f\u0007#,%U%J&(0W\u007fϴ";
      a[3] = "\u0016D";
      a[4] = "\tVZs\t\t\tVM/\u0005\u0006\u0013\u001dM1\u0005\u0013\u0014l\u001cePXCPB<\u0017\u00138\u0001\u0016i]";
      a[5] = "\u0019Um\u0011b^/pm\u0011u\u0002#\u007fwZu\u001c#jp+$Hv!'\u0017z\u00111j\\F.D{\"";
      a[6] = "EijMOXsLjMX\u0004\u007fCp\u0006X\u001a\u007fVww\nD(\u001d?";
      a[7] = "\u001a\u000f";
      a[8] = "Dw2\u0000Q%Ox#O0+Ds'\u0015";
      a[9] = "4\u0006\u0005]21&\tG<<t8\u0006\u001eU?\u000em\u000bC[ hi\u001f\u0004^[";
      a[10] = "Y\u001fsCp^K\u00101\"w\u0000T\u001abu$Q\u0001N\u000eBx\u001cX\u00171Pw^";
      a[11] = ">\u0001/g\u000e\u0015?\u000b.vsմ\u0007Yk5\u0016\u0013\u007f^xm\b";
      a[12] = "7YN~\u000f\bv\\\u001b9w\u000bv\u000bF!\u001e\b\f^K|\u0010\u0017jZ_;\u0015l";
      a[13] = "j\u0016>B\u0002d+\u0013k\u0005z~8L*\u0016\u0001\u0000m\u0014&B\u0005>!N*\u0011z";
      a[14] = "#\u00137*m\u001a1\u001cuKjD.\u0016&\u001c9\u0015zJJ+eX\"\u001bu9j\u001a";
      a[15] = "9?7=d]+0u\\s\u000b=#''\r^21zcm\u000bdg*\\";
      a[16] = "\u001e\"9)\u0001G\u001f(88|ѽ'z}{\u0019A_}n#\u0007";
      a[17] = "Lw*\u0016W|\rr\u007fQ/v\u0016$'Cx!Mxs\u0012/#I zWKbLu=";
      a[18] = "*\"*)2Ik'\u007fnJCpq'|\u001d\u0014+-s)J\u0016/uzh.W* =";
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
               var12 = b(631199854578141L, 0L);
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
               var23 = b(631199854578141L, 0L);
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
               var23 = b(631199854578141L, 0L);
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
         if (var8 != 'p' && var8 != 'A' && var8 != 's' && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_EAA171" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
