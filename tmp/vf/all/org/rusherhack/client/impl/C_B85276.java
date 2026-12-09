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
public final class C_B85276 {
   private static final Object[] a = new Object[21];
   private static final String[] b = new String[21];

   static {
      long var0 = C_D10D50.a(-5281120226818296378L, -8004584517090478377L, MethodHandles.lookup().lookupClass()).a(65691942927352L) ^ 97118700153534L;
      a();
      int[] var10000 = new int[a<"d">(-4793656842577116958L, var0).length];
      boolean var10002 = true;
      Ŧ = var10000;

      try {
         a<"F">(-4792316204380050703L, var0)[a<"A">(a<"F">(-4793946295029414584L, var0), -4793560856436243916L, var0)] = 4 ^ 5;
      } catch (NoSuchFieldError var8) {
      }

      try {
         var10000 = a<"F">(-4792316204380050703L, var0);
         int var10001 = a<"A">(a<"F">(-4791842673623634990L, var0), -4793560856436243916L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var10000 = a<"F">(-4792316204380050703L, var0);
         int var14 = a<"A">(a<"F">(-4793915169318529256L, var0), -4793560856436243916L, var0);
         boolean var18 = true;
         var10000[var14] = 3;
      } catch (NoSuchFieldError var6) {
      }

      var10000 = new int[a<"d">(-4793734997612686464L, var0).length];
      var10002 = true;
      ϙ = var10000;

      try {
         a<"F">(-4794072966407592150L, var0)[a<"A">(a<"F">(-4793855907762172361L, var0), -4791978717686937327L, var0)] = 2 ^ 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"F">(-4794072966407592150L, var0);
         int var15 = a<"A">(a<"F">(-4792092928755193175L, var0), -4791978717686937327L, var0);
         boolean var19 = true;
         var10000[var15] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"F">(-4794072966407592150L, var0);
         int var16 = a<"A">(a<"F">(-4791935784968577559L, var0), -4791978717686937327L, var0);
         boolean var20 = true;
         var10000[var16] = 3;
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
               case 0 -> 26;
               case 1 -> 0;
               case 2 -> 37;
               case 3 -> 63;
               case 4 -> 41;
               case 5 -> 45;
               case 6 -> 40;
               case 7 -> 7;
               case 8 -> 18;
               case 9 -> 44;
               case 10 -> 55;
               case 11 -> 15;
               case 12 -> 36;
               case 13 -> 20;
               case 14 -> 43;
               case 15 -> 54;
               case 16 -> 53;
               case 17 -> 59;
               case 18 -> 62;
               case 19 -> 46;
               case 20 -> 58;
               case 21 -> 56;
               case 22 -> 13;
               case 23 -> 57;
               case 24 -> 60;
               case 25 -> 19;
               case 26 -> 32;
               case 27 -> 28;
               case 28 -> 49;
               case 29 -> 33;
               case 30 -> 10;
               case 31 -> 12;
               case 32 -> 3;
               case 33 -> 5;
               case 34 -> 29;
               case 35 -> 61;
               case 36 -> 21;
               case 37 -> 14;
               case 38 -> 31;
               case 39 -> 4;
               case 40 -> 16;
               case 41 -> 47;
               case 42 -> 8;
               case 43 -> 34;
               case 44 -> 27;
               case 45 -> 25;
               case 46 -> 2;
               case 47 -> 30;
               case 48 -> 24;
               case 49 -> 6;
               case 50 -> 38;
               case 51 -> 50;
               case 52 -> 11;
               case 53 -> 52;
               case 54 -> 48;
               case 55 -> 1;
               case 56 -> 22;
               case 57 -> 35;
               case 58 -> 9;
               case 59 -> 17;
               case 60 -> 39;
               case 61 -> 51;
               case 62 -> 23;
               default -> 42;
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
      a[0] = "q`\tSL3q`\u001e\u000f@<k+\u001e\u0011@)lZOE\u0015l;f\u0011\u001cR)@7EI\u0016";
      a[1] = "\u0005i\u001bRh%\u0019s\u0019\u000er1\tpR\u001fv9\u000fu\bRs=\u001awR\u001f";
      a[2] = "\b8";
      a[3] = "?\b9Ym\u0016#\u0012;\u0005w\u00023\u0011p\u0014p\u00115T;\u0001z\r$T-\u0003~\u00045T\r\u0003~\u00045";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = "eU";
      a[6] = "\u0007\u0003\u0001MI\u0001.:\u001dWK]4.\rT\u0000L3=\u000b\u0011KY9!\u001a\u0011][=(\u000b\u0011}[=(\u000b\u0004";
      a[7] = "y=K\u0013;9O\u0018K\u0013,eC\u0017QX,{C\u0002V)}/\u0016G\u0001\u0015#vQ\u0002zDw#\u0015J";
      a[8] = "eQce<~n^r*]peUvp";
      a[9] = "\u000b\u001e\u0015-e\u000b@\t\u00119\u0017KX\u0002\u0017=l5\r\u0003\no{N[\u0005Z6\u0017";
      a[10] = "z\u0005P3\u001f \"\u000b\u0011L\u00195\u007fT\u000e%\u001aO)G\u000b+\u001f7/G\u001a+~";
      a[11] = "On\u0010\u0000=\u0015\u0017`Q\u007f\"\u0013B#E\u0004\\FX4\u0019\u0013d\u0007T:B\u007f";
      a[12] = "9\u0007'g\"ia\tf\u0018-g=SsOz<a\t/\u0018*6hH~wr8)";
      a[13] = "as3\u001d],bi>#ϳO\"~ \u0012H0}g-]";
      a[14] = "$g\u000172\u0018op\u0005#@~DR~p8Ycm@;/]w";
      a[15] = ")\u0000\u0001:X'q\u000e@EW)-TU\u0012\u0000rq\u000f\u0000EPxxOX*\bv9";
      a[16] = "Z:\u000599s\u0011-\u0001-K*\u001a.\u001b\"\")`x\b',,\u0018~\b6,M";
      a[17] = "w@{U\t <W\u007fA{Y\u000b8>P\u0004c?\u0006uG\u0000w";
      a[18] = "q&rOAC)(30NMur&g\u0019\u0016))q0I\u001c i+_\u0011\u0012a";
      a[19] = "`m,\fJ7+z(\u00188Q\u001dN\u000fq\u0002q%h!OIf!|";
      a[20] = "\u007f%\u0002Dl\u001d|?\u000fzŽ~<(\u0011Ky\u0001c1\u001c\u0004";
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
               var12 = b(617501526989622L, 0L);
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
               var23 = b(617501526989622L, 0L);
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
               var23 = b(617501526989622L, 0L);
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
         if (var8 != 181 && var8 != 246 && var8 != 'F' && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B85276" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
