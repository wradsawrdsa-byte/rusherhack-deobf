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
public final class C_F8C6DA {
   private static final Object[] a = new Object[12];
   private static final String[] b = new String[12];

   static {
      long var0 = C_D10D50.a(8760599988143652645L, 1396988278526913002L, MethodHandles.lookup().lookupClass()).a(98940804773077L) ^ 135624293493362L;
      a();
      int[] var10000 = new int[a<"î">(-3571673196369721645L, var0).length];
      boolean var10002 = true;
      Ѐ = var10000;

      try {
         a<"é">(-3571941144764501032L, var0)[a<"Ö">(a<"é">(-3571760942599740186L, var0), -3571893281905728560L, var0)] = 5 >> 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"é">(-3571941144764501032L, var0);
         int var10001 = a<"Ö">(a<"é">(-3571783166473976140L, var0), -3571893281905728560L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"é">(-3571941144764501032L, var0);
         int var8 = a<"Ö">(a<"é">(-3572044191424163153L, var0), -3571893281905728560L, var0);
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
               case 0 -> 17;
               case 1 -> 29;
               case 2 -> 8;
               case 3 -> 12;
               case 4 -> 20;
               case 5 -> 13;
               case 6 -> 54;
               case 7 -> 25;
               case 8 -> 51;
               case 9 -> 57;
               case 10 -> 27;
               case 11 -> 22;
               case 12 -> 3;
               case 13 -> 55;
               case 14 -> 35;
               case 15 -> 45;
               case 16 -> 63;
               case 17 -> 34;
               case 18 -> 10;
               case 19 -> 9;
               case 20 -> 52;
               case 21 -> 5;
               case 22 -> 38;
               case 23 -> 0;
               case 24 -> 47;
               case 25 -> 58;
               case 26 -> 21;
               case 27 -> 16;
               case 28 -> 1;
               case 29 -> 19;
               case 30 -> 15;
               case 31 -> 32;
               case 32 -> 41;
               case 33 -> 23;
               case 34 -> 48;
               case 35 -> 50;
               case 36 -> 33;
               case 37 -> 49;
               case 38 -> 7;
               case 39 -> 62;
               case 40 -> 53;
               case 41 -> 46;
               case 42 -> 43;
               case 43 -> 30;
               case 44 -> 44;
               case 45 -> 39;
               case 46 -> 26;
               case 47 -> 42;
               case 48 -> 36;
               case 49 -> 37;
               case 50 -> 18;
               case 51 -> 40;
               case 52 -> 6;
               case 53 -> 4;
               case 54 -> 59;
               case 55 -> 11;
               case 56 -> 31;
               case 57 -> 60;
               case 58 -> 28;
               case 59 -> 24;
               case 60 -> 61;
               case 61 -> 56;
               case 62 -> 2;
               default -> 14;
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
      a[0] = "|\u001c @,@`\u0006\"\u001c6Tp\u0005i\r2\\v\u00003@7Xc\u0002i˭";
      a[1] = "c&";
      a[2] = "\n\nb\u0014i.\n\nuHe!\u0010AuVe4\u00170'\t6u@\fz[w4;^%\b7";
      a[3] = int.class;
      b[3] = "java/lang/Integer";
      a[4] = "\"3gP\u000b/\u0014\u0016gP\u001cs\u0018\u0019}\u001b\u001cm\u0018\fzjN2KM-V\u0013`\n\fV\u0004L3JD";
      a[5] = "\u001d|Q\u0015e\u0016\u0016s@Z\u0004\u0018\u001dxD\u0000";
      a[6] = "D`m#|k\u0010\"|Eы\f\u0012`l7)3G<a%";
      a[7] = "@R(ZJ\u001e\u0005\u000b9_)M\u001b\u0006#\u000e~\u001dAP~b\u0013\u001a\u0015S$_VC\u0004V";
      a[8] = "\u0011\u001dc(0\u0017TDr-SDJIh|\u0004\u0014\u0010\u001f4\u0010i\u0013D\u001co-,JU\u0019";
      a[9] = "=B\u0015\u0012#\u001cx\u001b\u0004\u0017@F}\u0017\u001bL)E\u0007A\u001eZ-B<E\u0000\u001b !";
      a[10] = "\u001d0\u007f\u0014\f Xin\u0011ocNmmA\u0014\u001d\u001c5kGVxWk-Co";
      a[11] = "\f\u00024\u001aVGI[%\u001f5\u0014WV?NbD\r\u0001k\"\u000fCY\u00038\u001fJ\u001aH\u0006";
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
               var12 = b(370935310466990L, 0L);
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
               var23 = b(370935310466990L, 0L);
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
               var23 = b(370935310466990L, 0L);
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
         if (var8 != 197 && var8 != 240 && var8 != 233 && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F8C6DA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
