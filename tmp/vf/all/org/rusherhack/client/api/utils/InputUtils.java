package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1041;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class InputUtils implements Globals {
   private static final long a = C_D10D50.a(4882340600849835827L, 8183620397088498841L, MethodHandles.lookup().lookupClass()).a(156575667345614L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   public static double getMouseY() {
      long var0 = a ^ 18965752776054L;
      long var10000 = 23909995970849548L;
      long var10001 = 23940267909971898L;
      var10001 = 23715535345517255L;
      double var2 = Globals.mc.field_1729.method_1604();
      var10001 = 23909995970849548L;
      long var10002 = 24128745630375486L;
      class_1041 var6 = Globals.mc.method_22683();
      var10002 = 24432602902373432L;
      double var3 = var2 * (double)var6.method_4502();
      var10001 = 23909995970849548L;
      var10002 = 24128745630375486L;
      class_1041 var8 = Globals.mc.method_22683();
      var10002 = 24171779912872951L;
      return var3 / (double)var8.method_4507();
   }

   public static double getMouseX() {
      long var0 = a ^ 117239754239084L;
      long var10000 = -6246904325453463018L;
      long var10001 = -6246644324708428128L;
      var10001 = -6246779164158839435L;
      double var2 = Globals.mc.field_1729.method_1603();
      var10001 = -6246904325453463018L;
      long var10002 = -6246559299460516060L;
      class_1041 var6 = Globals.mc.method_22683();
      var10002 = -6246925857289697557L;
      double var3 = var2 * (double)var6.method_4486();
      var10001 = -6246904325453463018L;
      var10002 = -6246559299460516060L;
      class_1041 var8 = Globals.mc.method_22683();
      var10002 = -6246718108832966147L;
      return var3 / (double)var8.method_4480();
   }

   static {
      b();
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
               case 0 -> 7;
               case 1 -> 48;
               case 2 -> 4;
               case 3 -> 0;
               case 4 -> 35;
               case 5 -> 40;
               case 6 -> 36;
               case 7 -> 47;
               case 8 -> 24;
               case 9 -> 59;
               case 10 -> 61;
               case 11 -> 46;
               case 12 -> 50;
               case 13 -> 34;
               case 14 -> 58;
               case 15 -> 29;
               case 16 -> 37;
               case 17 -> 41;
               case 18 -> 56;
               case 19 -> 44;
               case 20 -> 43;
               case 21 -> 17;
               case 22 -> 9;
               case 23 -> 51;
               case 24 -> 19;
               case 25 -> 57;
               case 26 -> 10;
               case 27 -> 27;
               case 28 -> 15;
               case 29 -> 13;
               case 30 -> 11;
               case 31 -> 26;
               case 32 -> 45;
               case 33 -> 28;
               case 34 -> 63;
               case 35 -> 3;
               case 36 -> 20;
               case 37 -> 32;
               case 38 -> 39;
               case 39 -> 12;
               case 40 -> 1;
               case 41 -> 55;
               case 42 -> 52;
               case 43 -> 38;
               case 44 -> 22;
               case 45 -> 6;
               case 46 -> 49;
               case 47 -> 62;
               case 48 -> 33;
               case 49 -> 42;
               case 50 -> 16;
               case 51 -> 60;
               case 52 -> 21;
               case 53 -> 2;
               case 54 -> 54;
               case 55 -> 5;
               case 56 -> 18;
               case 57 -> 14;
               case 58 -> 23;
               case 59 -> 25;
               case 60 -> 8;
               case 61 -> 53;
               case 62 -> 31;
               default -> 30;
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
      b[0] = "\u001b= j`d\u001b=76lk\u0001v7(l~\u0006\u0007gu=";
      b[1] = "\u0005\u0017\u0011\f5\u0010\u0005\u0017\u0006P9\u001f\u001f\\\u0006N9\n\u0018-V\u0013j";
      b[2] = ":\u001e\u0019\"?\u0011:\u001e\u000e~3\u001e U\u000e`3\u000b'$\\<fI";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = double.class;
      c[4] = "java/lang/Double";
      b[5] = "bT^>\"P~N\\b8DnM\u0017s<LhHM>1Ud\b~|?GlJJ";
      b[6] = "U9LC;J^6]\fZDU=YV";
      b[7] = "kMjrGobZ{*';?KgpK\tn\n?-'d*Ef(Ka\"]7\u0017";
      b[8] = "\u0002*>\u0004 O\\hh=7V_s9j`\b\b&U\u0004bY\nxo]=Y\f";
      b[9] = "Z\u0005\u0000V?\u001fS\u0012\u0011\u000e_K\u000e\u0003\rT3y_C]\u000b_\u0014\u001b\r\f\f3\u0011\u0013\u0015]3";
      b[10] = "\u0018h$>d2F*r\u0007x'T5(kJp\u0012k\u007f<\u001dsR8*g,zE)r\u0007";
      b[11] = "\bP1d.F\u0001G <N\u0012\\V<f\" \r\u0017d>NMIX=>\"HA@l\u0001";
      b[12] = "\rF|_YA\u0004Qm\u00079\u0015Y@q]U'\b\u0000!\u00049JLNp\u0005UODV!:";
      b[13] = "[G{/\u0015O\u0002\u0018{)z\u0010\u000f\u0000up\u0016\"[B-+zN\t\u000e,xG\r\u0010L+\u0017";
      b[14] = "r\u000b`}P\u0005+T`{?Z&Ln\"Shr\u000e6~?\u0004 B7*\u0002G9\u00000E";
      b[15] = "7H4E(s0\b5II+g1o\u0015\"wuI1Wt";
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
               var12 = f(437698903493673L, 0L);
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
               var23 = f(437698903493673L, 0L);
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
               var23 = f(437698903493673L, 0L);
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
         if (var8 != 's' && var8 != 250 && var8 != 202 && var8 != 223) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/InputUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
