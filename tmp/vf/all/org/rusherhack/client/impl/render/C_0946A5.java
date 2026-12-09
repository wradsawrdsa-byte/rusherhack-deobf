package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_0946A5() {
   private final double Ԃ;
   private final double н;
   private final double Յ;
   private final double Ʒ;
   private final List<C_8FF65F> ɝ;
   private final double ή;
   private static final long a = C_D10D50.a(-2530086043326776011L, -4557687186347353251L, MethodHandles.lookup().lookupClass()).a(217551777230485L);
   private static final Object[] b = new Object[10];
   private static final String[] c = new String[10];

   public double վ() {
      long var1 = a ^ 61301489221043L;
      long var10001 = -7953296411275158936L;
      return this.Ԃ;
   }

   public double ɰ() {
      long var1 = a ^ 125942400855366L;
      long var10001 = 96516166891677846L;
      return this.ή;
   }

   public List<C_8FF65F> é() {
      long var1 = a ^ 92292973316158L;
      long var10001 = 7218774023753034595L;
      return this.ɝ;
   }

   public double ϑ() {
      long var1 = a ^ 25474941721218L;
      long var10001 = -5291096283064997888L;
      return this.н;
   }

   private C_0946A5(List<C_8FF65F> var1, double var2, double var4, double var6, double var8, double var10) {
      this.ɝ = var1;
      this.н = var2;
      this.Ԃ = var4;
      this.Յ = var6;
      this.Ʒ = var8;
      this.ή = var10;
   }

   public double Ċ() {
      long var1 = a ^ 111931067397147L;
      long var10001 = 6344339183355227198L;
      return this.Ʒ;
   }

   public double Ĥ() {
      long var1 = a ^ 128661745975323L;
      long var10001 = -1438878941390906440L;
      return this.Յ;
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 4;
               case 1 -> 36;
               case 2 -> 60;
               case 3 -> 35;
               case 4 -> 56;
               case 5 -> 26;
               case 6 -> 41;
               case 7 -> 44;
               case 8 -> 31;
               case 9 -> 33;
               case 10 -> 32;
               case 11 -> 34;
               case 12 -> 38;
               case 13 -> 28;
               case 14 -> 8;
               case 15 -> 13;
               case 16 -> 14;
               case 17 -> 42;
               case 18 -> 63;
               case 19 -> 7;
               case 20 -> 30;
               case 21 -> 20;
               case 22 -> 55;
               case 23 -> 3;
               case 24 -> 59;
               case 25 -> 22;
               case 26 -> 15;
               case 27 -> 61;
               case 28 -> 62;
               case 29 -> 19;
               case 30 -> 49;
               case 31 -> 37;
               case 32 -> 40;
               case 33 -> 11;
               case 34 -> 27;
               case 35 -> 58;
               case 36 -> 2;
               case 37 -> 52;
               case 38 -> 23;
               case 39 -> 29;
               case 40 -> 6;
               case 41 -> 47;
               case 42 -> 12;
               case 43 -> 43;
               case 44 -> 21;
               case 45 -> 1;
               case 46 -> 24;
               case 47 -> 5;
               case 48 -> 39;
               case 49 -> 17;
               case 50 -> 25;
               case 51 -> 54;
               case 52 -> 16;
               case 53 -> 45;
               case 54 -> 18;
               case 55 -> 48;
               case 56 -> 50;
               case 57 -> 46;
               case 58 -> 57;
               case 59 -> 10;
               case 60 -> 9;
               case 61 -> 51;
               case 62 -> 53;
               default -> 0;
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

   private static void a() {
      b[0] = "vj}\u0003\u0016Zjp\u007f_\fNzs4N\bF|vn\u0003\rBit4_\u0001A}}h\u0003ƛ";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "]A\u0017ta CI\r;\u0003<DT";
      b[3] = "Tk~HL(_do\u0007-&Tok]";
      b[4] = "\u0007\u000f\u0010F.\u0007\u000b\u0011 Б\u0016E\\\u001f\u001cBwE\u000e\r\u001d";
      b[5] = "8\"@R8E4<pɥ\u0000\u0007=g\r[?Wl:\b";
      b[6] = "Y23Y\u0006WU,\u0003Ν>\u0015\u0002\"?]_\u0015P0>";
      b[7] = "\u0012\u00181'oX\u001e\u0006\u0001ǺW\u001aI\b=#6\u001a\u001b\u001a<";
      b[8] = "&(\u000eTk}*6>ԼS?}8\u0002P2?/*\u0003";
      b[9] = "A*\u0017]\u0002\u0006M4'ղ:D\u001a:\u001bY[DH(\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(279209935794500L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(279209935794500L, 0L);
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
               var23 = b(279209935794500L, 0L);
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
         if (var8 != 186 && var8 != 203 && var8 != 219 && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_0946A5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
