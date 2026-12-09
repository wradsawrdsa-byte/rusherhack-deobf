package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2394;
import net.minecraft.class_703;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_E4FEAC extends C_A63281 {
   private final double Ә;
   private final double ј;
   @Nullable
   private final class_2394 ɔ;
   @Nullable
   private final class_703 ƫ;
   private final double Ն;
   private static final long a = C_D10D50.a(2905815169718338674L, -1920899397559825161L, MethodHandles.lookup().lookupClass()).a(121189457015219L);
   private static final Object[] i = new Object[10];
   private static final String[] k = new String[10];

   public double Ֆ() {
      long var1 = a ^ 73567348049658L;
      long var10001 = 7901597042972862254L;
      return this.Ә;
   }

   public class_703 ƚ() {
      long var1 = a ^ 83193630668898L;
      long var10001 = 1383723457877609960L;
      return this.ƫ;
   }

   public class_2394 Ӗ() {
      long var1 = a ^ 94715937425640L;
      long var10001 = -6648921261359497451L;
      return this.ɔ;
   }

   public C_E4FEAC(class_703 var1, double var2, double var4, double var6) {
      this.ɔ = null;
      this.ƫ = var1;
      this.Ն = var2;
      this.ј = var4;
      this.Ә = var6;
   }

   public C_E4FEAC(class_2394 var1, double var2, double var4, double var6) {
      this.ɔ = var1;
      this.ƫ = null;
      this.Ն = var2;
      this.ј = var4;
      this.Ә = var6;
   }

   public double Ҹ() {
      long var1 = a ^ 65547305081141L;
      long var10001 = 8242840191039786907L;
      return this.Ն;
   }

   public double c() {
      long var1 = a ^ 125681495917214L;
      long var10001 = -1598917041033594431L;
      return this.ј;
   }

   static {
      e();
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 5;
               case 2 -> 23;
               case 3 -> 37;
               case 4 -> 34;
               case 5 -> 14;
               case 6 -> 8;
               case 7 -> 38;
               case 8 -> 28;
               case 9 -> 55;
               case 10 -> 33;
               case 11 -> 51;
               case 12 -> 59;
               case 13 -> 63;
               case 14 -> 10;
               case 15 -> 2;
               case 16 -> 7;
               case 17 -> 27;
               case 18 -> 19;
               case 19 -> 22;
               case 20 -> 61;
               case 21 -> 36;
               case 22 -> 6;
               case 23 -> 29;
               case 24 -> 30;
               case 25 -> 49;
               case 26 -> 12;
               case 27 -> 17;
               case 28 -> 62;
               case 29 -> 41;
               case 30 -> 15;
               case 31 -> 50;
               case 32 -> 57;
               case 33 -> 54;
               case 34 -> 44;
               case 35 -> 42;
               case 36 -> 25;
               case 37 -> 16;
               case 38 -> 43;
               case 39 -> 20;
               case 40 -> 53;
               case 41 -> 56;
               case 42 -> 21;
               case 43 -> 11;
               case 44 -> 35;
               case 45 -> 46;
               case 46 -> 40;
               case 47 -> 52;
               case 48 -> 4;
               case 49 -> 1;
               case 50 -> 45;
               case 51 -> 3;
               case 52 -> 26;
               case 53 -> 24;
               case 54 -> 32;
               case 55 -> 48;
               case 56 -> 31;
               case 57 -> 18;
               case 58 -> 0;
               case 59 -> 47;
               case 60 -> 13;
               case 61 -> 9;
               case 62 -> 58;
               default -> 60;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      i[0] = "+\u001d-J8c7\u0007/\u0016\"w'\u0004d\u0007&\u007f!\u0001>J#{4\u0003d\u0001<s*\u001b9J-w)\nd\u0016/x \n8JӪ";
      i[1] = "# dj\u0017m# s6\u001bb9ks(\u001bw>\u001a\"wC0";
      i[2] = double.class;
      k[2] = "java/lang/Double";
      i[3] = "@c+\nLw@c<V@xZ(<H@m]Yh\u0014\u0012";
      i[4] = "D)\u001b2opO&\n}\u000e~D-\u000e'";
      i[5] = "szq\u000b!kz'ctԑR!+\"\u0006`;'=\"\u0014";
      i[6] = "\r\u0001(xD~\u0004\\:\u0007ƙG\\T%m@5\u001cA!=";
      i[7] = "~8\u0012U\u0007Qwe\u0000*Щh,iAXF\u0001*\u007fAJ";
      i[8] = "|5\u0017id7uh\u0005\u0016Ɇ\u000e.6\u001boqo/cEn";
      i[9] = "9u%WxL0(7(Ӗuk$vZ9\u001cm2vH";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = n(337860196810327L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(337860196810327L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     i[var4] = var19;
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
               var23 = n(337860196810327L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'v' && var8 != 223 && var8 != 224 && var8 != 197) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/C_E4FEAC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
