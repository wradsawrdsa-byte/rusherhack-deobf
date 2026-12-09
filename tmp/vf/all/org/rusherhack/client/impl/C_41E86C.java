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
public final class C_41E86C {
   private static final Object[] a = new Object[13];
   private static final String[] b = new String[13];

   static {
      long var0 = C_D10D50.a(-2991688623534381388L, 2903149216437233856L, MethodHandles.lookup().lookupClass()).a(140200097992359L) ^ 17530312175847L;
      a();
      int[] var10000 = new int[a<"Ó">(4762258521067009902L, var0).length];
      boolean var10002 = true;
      Ϲ = var10000;

      try {
         a<"í">(4762028636120542936L, var0)[a<"Ù">(a<"í">(4761932469302991409L, var0), 4762187666025975009L, var0)] = 4 ^ 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"í">(4762028636120542936L, var0);
         int var10001 = a<"Ù">(a<"í">(4762064733463394490L, var0), 4762187666025975009L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"í">(4762028636120542936L, var0);
         int var10 = a<"Ù">(a<"í">(4762291805225838131L, var0), 4762187666025975009L, var0);
         boolean var12 = true;
         var10000[var10] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"í">(4762028636120542936L, var0);
         int var11 = a<"Ù">(a<"í">(4761855547021878752L, var0), 4762187666025975009L, var0);
         boolean var13 = true;
         var10000[var11] = 4;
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
               case 0 -> 34;
               case 1 -> 57;
               case 2 -> 62;
               case 3 -> 46;
               case 4 -> 0;
               case 5 -> 28;
               case 6 -> 8;
               case 7 -> 60;
               case 8 -> 53;
               case 9 -> 44;
               case 10 -> 3;
               case 11 -> 4;
               case 12 -> 31;
               case 13 -> 63;
               case 14 -> 37;
               case 15 -> 55;
               case 16 -> 52;
               case 17 -> 42;
               case 18 -> 1;
               case 19 -> 26;
               case 20 -> 17;
               case 21 -> 30;
               case 22 -> 25;
               case 23 -> 13;
               case 24 -> 33;
               case 25 -> 41;
               case 26 -> 2;
               case 27 -> 58;
               case 28 -> 59;
               case 29 -> 51;
               case 30 -> 61;
               case 31 -> 18;
               case 32 -> 9;
               case 33 -> 36;
               case 34 -> 23;
               case 35 -> 24;
               case 36 -> 29;
               case 37 -> 50;
               case 38 -> 6;
               case 39 -> 10;
               case 40 -> 12;
               case 41 -> 38;
               case 42 -> 45;
               case 43 -> 40;
               case 44 -> 11;
               case 45 -> 20;
               case 46 -> 43;
               case 47 -> 22;
               case 48 -> 47;
               case 49 -> 49;
               case 50 -> 7;
               case 51 -> 39;
               case 52 -> 15;
               case 53 -> 56;
               case 54 -> 14;
               case 55 -> 27;
               case 56 -> 35;
               case 57 -> 5;
               case 58 -> 54;
               case 59 -> 21;
               case 60 -> 16;
               case 61 -> 48;
               case 62 -> 32;
               default -> 19;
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
      a[0] = "\u007f\"\u0014i\b>\u007f\"\u00035\u00041ei\u0003+\u0004$b\u0018Q~Vc";
      a[1] = "S\u001fy5 !O\u0005{i:5_\u00060x>=Y\u0003j5;9L\u00010ĝ";
      a[2] = "Da";
      a[3] = int.class;
      b[3] = "java/lang/Integer";
      a[4] = "k\u0007?V|9]\"?VkeQ-%\u001dk{Q8\"l9.\u0003\u007fj";
      a[5] = "'\n+MA-,\u0005:\u0002 #'\u000e>X";
      a[6] = "c\u001d3\u0005zYj\u000fq~/\u0007k\u0019%)p\\?LI\u001b!\u001c}Fv\u00123^";
      a[7] = ")\"0\u0015\u0012! 0rnG\u007f!&&9\u0018$u\u007fJ\u000bId7yu\u0002[&";
      a[8] = "X>GWWq\u001de\u0005\u0004(Ϫa;\u001a\tNr[>\u001dAQ";
      a[9] = "^\u0013y\u007fo\"W\u0001;\u0004:|V\u0017oSe'\u0001K\u0003a4g@H<h&%";
      a[10] = "D.FeC\u007fM<\u0004\u001e\u001f:M/Zw\u001c@\u001b+\rnI>\u001b/N.x";
      a[11] = "c1\u001az\u0007sj#X\u0001B%b,\rz<w>0^oXpk`\u000e\u0001";
      a[12] = "L,\u0017G\u001f<E>U<JbD(\u0001k\u00159\u0010rmYDyRwRPV;";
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
               var12 = b(363349062416450L, 0L);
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
               var23 = b(363349062416450L, 0L);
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
               var23 = b(363349062416450L, 0L);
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
         if (var8 != 221 && var8 != 193 && var8 != 237 && var8 != 250) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_41E86C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
