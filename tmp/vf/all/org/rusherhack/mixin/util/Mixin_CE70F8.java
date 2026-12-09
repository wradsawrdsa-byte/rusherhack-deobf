package org.rusherhack.mixin.util;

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
public final class Mixin_CE70F8 {
   private static final Object[] a = new Object[12];
   private static final String[] b = new String[12];

   static {
      long var0 = C_D10D50.a(6639569243560042268L, 8229295441420050540L, MethodHandles.lookup().lookupClass()).a(175190887014696L) ^ 134977701052073L;
      a();
      int[] var10000 = new int[a<"N">(-2271112164034632742L, var0).length];
      boolean var10002 = true;
      X = var10000;

      try {
         a<"õ">(-2271175201890732702L, var0)[a<"ï">(a<"õ">(-2271835833044356411L, var0), -2271025393882456016L, var0)] = 2 ^ 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"õ">(-2271175201890732702L, var0);
         int var10001 = a<"ï">(a<"õ">(-2271867359738467054L, var0), -2271025393882456016L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"õ">(-2271175201890732702L, var0);
         int var8 = a<"ï">(a<"õ">(-2270942861764895106L, var0), -2271025393882456016L, var0);
         boolean var9 = true;
         var10000[var8] = 3;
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
               case 0 -> 37;
               case 1 -> 9;
               case 2 -> 59;
               case 3 -> 46;
               case 4 -> 53;
               case 5 -> 4;
               case 6 -> 56;
               case 7 -> 5;
               case 8 -> 15;
               case 9 -> 57;
               case 10 -> 0;
               case 11 -> 1;
               case 12 -> 60;
               case 13 -> 38;
               case 14 -> 52;
               case 15 -> 23;
               case 16 -> 44;
               case 17 -> 34;
               case 18 -> 14;
               case 19 -> 41;
               case 20 -> 32;
               case 21 -> 42;
               case 22 -> 25;
               case 23 -> 11;
               case 24 -> 2;
               case 25 -> 36;
               case 26 -> 24;
               case 27 -> 16;
               case 28 -> 54;
               case 29 -> 51;
               case 30 -> 12;
               case 31 -> 27;
               case 32 -> 39;
               case 33 -> 13;
               case 34 -> 8;
               case 35 -> 33;
               case 36 -> 20;
               case 37 -> 48;
               case 38 -> 45;
               case 39 -> 29;
               case 40 -> 50;
               case 41 -> 21;
               case 42 -> 58;
               case 43 -> 31;
               case 44 -> 40;
               case 45 -> 6;
               case 46 -> 30;
               case 47 -> 43;
               case 48 -> 61;
               case 49 -> 47;
               case 50 -> 28;
               case 51 -> 10;
               case 52 -> 55;
               case 53 -> 17;
               case 54 -> 19;
               case 55 -> 18;
               case 56 -> 49;
               case 57 -> 62;
               case 58 -> 26;
               case 59 -> 7;
               case 60 -> 22;
               case 61 -> 3;
               case 62 -> 63;
               default -> 35;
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
      a[0] = "74\u000b\u001cx'74\u001c@t(-\u007f\u001c^t=*\u000eL\u0000\"j:=\u001eAf\u0011oeN\u0007";
      a[1] = "\u001a\r[\u001c\u000e2\u0006\u0017Y@\u0014&\u0016\u0014\u0012_\u0015?\u001c\u0011\u0012G\b.\u0019Q\u0380";
      a[2] = "]'";
      a[3] = "Il\u001az7\u0007\u007fI\u001az [sF\u00001 EsS\u0007@p\u001b%\u0004\u0017s\"Za\u007fB+r\u001c)";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = ".r;\rk\b%}*B\n\u0006.v.\u0018";
      a[6] = "N<{}c8@2(\u0017k7Ni.@>m\u0012<~\u0017hg\u001ag$yfiI";
      a[7] = "0\u0012#|\u001am>\u001cp\u0016\u0012b0GvAG8l\u0012!\u0016\u00112dI|x\u001f<7";
      a[8] = "A\u0002Df\u001a\u0013_\t\u0010\u0002*k\u0001\u001fS>\u0004\n\u0007\u0014Dz";
      a[9] = "X^$W\teVPw=\u0011bQ\u0012pFo1S\u0004`S^5_P%=";
      a[10] = "\\=?p7DR3l\u001a6P]m`s5*\nbm|.[U<~`Q";
      a[11] = "\u001d\u0018)\u0006\u001c\u001b\u0013\u0016zl\u0014\u0014\u001dM|;ANA\u0018-l\u0017DICv\u0002\u0019J\u001a";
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
               var12 = b(363466363677170L, 0L);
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
               var23 = b(363466363677170L, 0L);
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
               var23 = b(363466363677170L, 0L);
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
         if (var8 != 'g' && var8 != 'u' && var8 != 245 && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("org/rusherhack/mixin/util/Mixin_CE70F8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
