package org.rusherhack.client;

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
public final class C_A7A7D2 {
   private static final Object[] a = new Object[13];
   private static final String[] b = new String[13];

   static {
      long var0 = C_D10D50.a(5780538935037959098L, 5438009465315406717L, MethodHandles.lookup().lookupClass()).a(204838305871596L) ^ 43041035231471L;
      a();
      int[] var10000 = new int[a<"Ê">(-465892869667820212L, var0).length];
      boolean var10002 = true;
      ʑ = var10000;

      try {
         a<"e">(-465942249826956660L, var0)[a<"R">(a<"e">(-466122277793437488L, var0), -465799860202190799L, var0)] = 3 & 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"e">(-465942249826956660L, var0);
         int var10001 = a<"R">(a<"e">(-465064869797870304L, var0), -465799860202190799L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"e">(-465942249826956660L, var0);
         int var10 = a<"R">(a<"e">(-465081494183531203L, var0), -465799860202190799L, var0);
         boolean var12 = true;
         var10000[var10] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"e">(-465942249826956660L, var0);
         int var11 = a<"R">(a<"e">(-465988957897238338L, var0), -465799860202190799L, var0);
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
               case 0 -> 15;
               case 1 -> 39;
               case 2 -> 59;
               case 3 -> 57;
               case 4 -> 29;
               case 5 -> 35;
               case 6 -> 4;
               case 7 -> 43;
               case 8 -> 0;
               case 9 -> 25;
               case 10 -> 45;
               case 11 -> 52;
               case 12 -> 23;
               case 13 -> 63;
               case 14 -> 8;
               case 15 -> 58;
               case 16 -> 14;
               case 17 -> 55;
               case 18 -> 34;
               case 19 -> 61;
               case 20 -> 12;
               case 21 -> 13;
               case 22 -> 37;
               case 23 -> 19;
               case 24 -> 3;
               case 25 -> 21;
               case 26 -> 38;
               case 27 -> 51;
               case 28 -> 31;
               case 29 -> 24;
               case 30 -> 5;
               case 31 -> 7;
               case 32 -> 16;
               case 33 -> 2;
               case 34 -> 50;
               case 35 -> 20;
               case 36 -> 49;
               case 37 -> 53;
               case 38 -> 26;
               case 39 -> 36;
               case 40 -> 6;
               case 41 -> 18;
               case 42 -> 17;
               case 43 -> 40;
               case 44 -> 27;
               case 45 -> 48;
               case 46 -> 42;
               case 47 -> 30;
               case 48 -> 32;
               case 49 -> 44;
               case 50 -> 1;
               case 51 -> 62;
               case 52 -> 56;
               case 53 -> 11;
               case 54 -> 22;
               case 55 -> 33;
               case 56 -> 9;
               case 57 -> 60;
               case 58 -> 46;
               case 59 -> 28;
               case 60 -> 41;
               case 61 -> 54;
               case 62 -> 47;
               default -> 10;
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
      a[0] = "Ar\u0004P\u001fNAr\u0013\f\u0013A[9\u0013\u0012\u0013T\\HALD\u0010";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "\u000ea%%6|\u0012{'y,h\u0002xlh(`\u0004}6%У";
      a[3] = "3\\";
      a[4] = "D.H^Qur\u000bH^F)~\u0004R\u0015F7~\u0011Ud\u0014i)U\u001d";
      a[5] = "\u000b|z3u\u000f\u0000sk|\u0014\u0001\u000bxo&";
      a[6] = "G>\u0005^Kf\u001d6T;\u001fnN?UlL?\u001bb9_\u00143FaP\u0005\u001cb";
      a[7] = "~'T3\u007f\u001f$/\u0005V+\u0017w&\u0004\u0001xF\"xh2 J\u007fx\u0001h(\u001b";
      a[8] = "\r\u0012qDIRW\u001a !\u001dZ\u0004\u0013!vN\u000bQJME\u0016\u0007\fM$\u001f\u001eV";
      a[9] = "EOtL\tL\u001fG%)]DLN$~\u000e\u0015\u0019\u0015HMV\u0019D\u0010!\u0017^H";
      a[10] = "\\9[17C\u0006>M#\\˥egIgb\u0001Y#C28";
      a[11] = "}\nF\u0010,Z'\u0002\u0017uhZ}\u0012\u0017\u000e\u0016\tb\u0004\u0014\nzVv\f\u0003u";
      a[12] = "C\u0000h9QZ\u0019\b9\\\fIK\u000425\u000f3\u001eY/`\u001aHA\u00011?k";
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
               var12 = b(386628727699318L, 0L);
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
               var23 = b(386628727699318L, 0L);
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
               var23 = b(386628727699318L, 0L);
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
         if (var8 != 'd' && var8 != 'k' && var8 != 'e' && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("org/rusherhack/client/C_A7A7D2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
