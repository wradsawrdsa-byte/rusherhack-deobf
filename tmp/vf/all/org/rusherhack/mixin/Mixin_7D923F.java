package org.rusherhack.mixin;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class Mixin_7D923F {
   private static final Object[] a = new Object[28];
   private static final String[] b = new String[28];

   static {
      long var0 = C_D10D50.a(-6199903712241601600L, 2181929647799809285L, MethodHandles.lookup().lookupClass()).a(252062099111222L) ^ 69666139266668L;
      a();
      int[] var10000 = new int[a<"Ý">(6426976004311886840L, var0).length];
      boolean var10002 = true;
      k = var10000;

      try {
         a<"¢">(6426823327713766131L, var0)[a<"µ">(a<"¢">(6428717327478376775L, var0), 6428810968441086090L, var0)] = 5 >> 2;
      } catch (NoSuchFieldError var9) {
      }

      try {
         var10000 = a<"¢">(6426823327713766131L, var0);
         int var10001 = a<"µ">(a<"¢">(6426998013601475678L, var0), 6428810968441086090L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var8) {
      }

      var10000 = new int[a<"Ý">(6427348546524905988L, var0).length];
      var10002 = true;
      ֆ = var10000;

      try {
         a<"¢">(6427183556138295474L, var0)[a<"µ">(a<"¢">(6427217804444520371L, var0), 6426850509819702393L, var0)] = 4 ^ 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var10000 = a<"¢">(6427183556138295474L, var0);
         int var16 = a<"µ">(a<"¢">(6427293777978116836L, var0), 6426850509819702393L, var0);
         boolean var21 = true;
         var10000[var16] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"¢">(6427183556138295474L, var0);
         int var17 = a<"µ">(a<"¢">(6428666450435390207L, var0), 6426850509819702393L, var0);
         boolean var22 = true;
         var10000[var17] = 3;
      } catch (NoSuchFieldError var5) {
      }

      var10000 = new int[a<"Ý">(6427083037349559091L, var0).length];
      var10002 = true;
      ѳ = var10000;

      try {
         a<"¢">(6428859622058532320L, var0)[a<"µ">(a<"¢">(6426671332004271930L, var0), 6426707972426689449L, var0)] = 2 ^ 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"¢">(6428859622058532320L, var0);
         int var18 = a<"µ">(a<"¢">(6427446540509189253L, var0), 6426707972426689449L, var0);
         boolean var23 = true;
         var10000[var18] = 2;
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
               case 0 -> 23;
               case 1 -> 55;
               case 2 -> 52;
               case 3 -> 50;
               case 4 -> 33;
               case 5 -> 3;
               case 6 -> 58;
               case 7 -> 51;
               case 8 -> 26;
               case 9 -> 40;
               case 10 -> 61;
               case 11 -> 10;
               case 12 -> 60;
               case 13 -> 30;
               case 14 -> 43;
               case 15 -> 12;
               case 16 -> 27;
               case 17 -> 19;
               case 18 -> 16;
               case 19 -> 35;
               case 20 -> 15;
               case 21 -> 28;
               case 22 -> 20;
               case 23 -> 6;
               case 24 -> 62;
               case 25 -> 18;
               case 26 -> 44;
               case 27 -> 31;
               case 28 -> 45;
               case 29 -> 38;
               case 30 -> 49;
               case 31 -> 34;
               case 32 -> 41;
               case 33 -> 7;
               case 34 -> 21;
               case 35 -> 2;
               case 36 -> 0;
               case 37 -> 36;
               case 38 -> 8;
               case 39 -> 9;
               case 40 -> 42;
               case 41 -> 39;
               case 42 -> 57;
               case 43 -> 54;
               case 44 -> 37;
               case 45 -> 63;
               case 46 -> 4;
               case 47 -> 32;
               case 48 -> 56;
               case 49 -> 13;
               case 50 -> 11;
               case 51 -> 48;
               case 52 -> 5;
               case 53 -> 29;
               case 54 -> 1;
               case 55 -> 25;
               case 56 -> 22;
               case 57 -> 47;
               case 58 -> 59;
               case 59 -> 53;
               case 60 -> 17;
               case 61 -> 46;
               case 62 -> 14;
               default -> 24;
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
      a[0] = ";zu~\u000fv'`w\"\u0015b7c<3\u0011j1ff~\u001cs=&g$\u0014o'&}2\u0017f7|a~9j9m|#\u0014l:";
      a[1] = "\u000e4M\u0018=\u0016\u0012.OD'\u0002\u0002-\u0004U#\n\u0004(^\u0018&\u000e\u0011*\u0004Ƶ";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "vQ*-\u001cLjK(q\u0006XzHcn\u0007ApMcķ";
      a[4] = "\u007f_";
      a[5] = "R\u0003\fQb&N\u0019\u000e\rx2^\u001aE\u001c\u007f!X_\u000e\tu=I_\u0018\u000bq4X_8\u000bq4X";
      a[6] = "}\u0011";
      a[7] = "%\u001e;7XY\f''-Z\u0005\u001637.\u0011\u0014\u0012;1+KY\u0017?$)\u0011ǴE";
      a[8] = "\f_yjQ@%fepS\u001c?rus\u0018\r8as6S\u00182}b6E\u001a6ts6e\u001a6ts#";
      a[9] = "l5";
      a[10] = "G\u0003LHn\u0000n:PRl\\t.@Q'Mp&FT}\u0000}?J\u0014|Zu#P\u0014fLv*@Nz\u0000X&N_g]u M\u0001";
      a[11] = "\u0016d\rEEA\u001dk\u001c\n$O\u0016`\u0018P";
      a[12] = "\u0019rk\u001dE\u001a\t(.clc?J=[\u001d[\u0017u-\u0001X";
      a[13] = "DC)[y\u0013HG-:@.l\u007f\n~\u0006\u001bOP\"E|\u0017KT";
      a[14] = "\u001d\u0019~\u001f\u0018H\u0011\u001dz~\u0000H\u0003\u0001r\u0017\u00032V\u001aq\u0006\fU\u0005Q/Eg";
      a[15] = "\u0006Z(\u00049@BV9\u0002Rі<\n/\u001b-\u001cR[0L6";
      a[16] = "L8o-\u001f-\u0016?-ba\u000b*M\u0017nY+\u000f~i4^i@";
      a[17] = "\u0011\u0000Bt<tK\u0007\u0000;BmWT[m+n-\u0001@n:aJR\u000b0y\n";
      a[18] = "\u00188}JMk\\4lL&e\"hzUY7L9e\u0002B";
      a[19] = ">R\u001eZ^\".\b[$]g8\u000bDM^\u001dm\u0010G\\Qz>[\u0019\u001f:";
      a[20] = "P}{R0\\\\y\u007f31OFy|HO\u001b\u001fx-\t)^\\~r3";
      a[21] = "ErD--(Iv@L\u0013\u0014yJh\r\u000e\u001f7yW&3-MuS\"";
      a[22] = "t\u001du\u0000V\u0015.\u001a7O(\u0015!Ap\u0012Skv\u001fm\u0002LR'[h\u000e(";
      a[23] = "Td{1\u0001\u0010\u0010hj7j׳n4|.\u0015L\u0000ecy\u000e";
      a[24] = "KbzE`Q[8?;C0l\u0000\u0019|^*mZ,\u00038\u0010Ee<Y}";
      a[25] = "1w;0g\u0003!-~NEq\u0007\u000fJ\u0014\u0003Vcsy*<F96";
      a[26] = "Lo6>C\u001e\\5s@YHB*g;'\u001e\u001aopy\u0019[\u0017)0@";
      a[27] = "\u0007`\b@sm]gJ\u000f\rK|\u0003,?1+C'\u000eAk,\u0001h";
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
               var12 = b(805572162044486L, 0L);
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
               var23 = b(805572162044486L, 0L);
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
               var23 = b(805572162044486L, 0L);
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
         if (var8 != 170 && var8 != 209 && var8 != 162 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("org/rusherhack/mixin/Mixin_7D923F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
