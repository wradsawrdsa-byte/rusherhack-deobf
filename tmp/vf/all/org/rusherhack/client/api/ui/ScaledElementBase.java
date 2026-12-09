package org.rusherhack.client.api.ui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class ScaledElementBase extends ElementBase {
   private static boolean ɇ;
   private static final long i = C_D10D50.a(6996241656033701684L, -3443657332895927196L, MethodHandles.lookup().lookupClass()).a(151857562238671L);
   private static final Object[] D = new Object[11];
   private static final String[] E = new String[11];

   public double getScaledHeight() {
      long var1 = i ^ 78539692050151L;
      long var10001 = 6496442974394735121L;
      double var10000 = this.getHeight();
      long var10002 = 6497461616901002647L;
      return var10000 * this.getScale();
   }

   public double getScaledWidth() {
      long var1 = i ^ 35712882719227L;
      long var10001 = 7292466073263711821L;
      double var10000 = this.getWidth();
      long var10002 = 7293572995679562379L;
      return var10000 * this.getScale();
   }

   public double getScale() {
      return 1.0;
   }

   public static void վ(boolean var0) {
      ɇ = var0;
   }

   public static boolean Ģ() {
      return ɇ;
   }

   public static boolean ѩ() {
      boolean var0 = Ģ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw c(var1);
      }
   }

   static {
      long var0 = i ^ 102345567626132L;
      i();
      long var10000 = -4657910936900997963L;
      if (!Ģ()) {
         long var10001 = -4658720596969087204L;
         վ(true);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (E[var4] != null) {
         return var4;
      } else {
         Object var5 = D[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 37;
               case 1 -> 23;
               case 2 -> 56;
               case 3 -> 54;
               case 4 -> 61;
               case 5 -> 45;
               case 6 -> 46;
               case 7 -> 1;
               case 8 -> 39;
               case 9 -> 0;
               case 10 -> 10;
               case 11 -> 63;
               case 12 -> 21;
               case 13 -> 26;
               case 14 -> 25;
               case 15 -> 35;
               case 16 -> 32;
               case 17 -> 30;
               case 18 -> 44;
               case 19 -> 8;
               case 20 -> 6;
               case 21 -> 14;
               case 22 -> 12;
               case 23 -> 50;
               case 24 -> 2;
               case 25 -> 43;
               case 26 -> 60;
               case 27 -> 62;
               case 28 -> 42;
               case 29 -> 15;
               case 30 -> 49;
               case 31 -> 57;
               case 32 -> 9;
               case 33 -> 24;
               case 34 -> 48;
               case 35 -> 16;
               case 36 -> 31;
               case 37 -> 5;
               case 38 -> 27;
               case 39 -> 34;
               case 40 -> 29;
               case 41 -> 52;
               case 42 -> 41;
               case 43 -> 22;
               case 44 -> 18;
               case 45 -> 40;
               case 46 -> 3;
               case 47 -> 13;
               case 48 -> 19;
               case 49 -> 20;
               case 50 -> 4;
               case 51 -> 36;
               case 52 -> 58;
               case 53 -> 7;
               case 54 -> 55;
               case 55 -> 11;
               case 56 -> 38;
               case 57 -> 33;
               case 58 -> 47;
               case 59 -> 53;
               case 60 -> 51;
               case 61 -> 17;
               case 62 -> 28;
               default -> 59;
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

            E[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      D[0] = "Q\"O\u001dZ\u001fM8MA@\u000b];\u0006PD\u0003[>\\\u001dI\u001aW~]Z\u00069]1DVL/R5EVF\u001e|1[V";
      D[1] = double.class;
      E[1] = "java/lang/Double";
      D[2] = "mm84Okqw:hU\u007fatqyQwgq+4\\nk1*s\u0013[nz2\u007fSj@~,\u007f";
      D[3] = boolean.class;
      E[3] = "java/lang/Boolean";
      D[4] = void.class;
      E[4] = "java/lang/Void";
      D[5] = "\rG\u001d;v>\u0006H\ft\u00170\rC\b.";
      D[6] = "#\"T0SPs#Z_՝ t J!MCu0E8+\u001bvi\f$T[*+\u000f_";
      D[7] = "@mV\u000f|R\u0010lX`kOQM^\t`O-jTYdFV/H\u001e\u0004";
      D[8] = "k-52\u0003\b()m7y\u0001?1\u000f?\u0015\u00122M,?@\u000e66i#\u0007n";
      D[9] = "\bZD6<gK^\u001c3Fn\\Fa7'nQF!&'8Q^Zc;\u007f1";
      D[10] = "\u0013O6\u0007n\u001bCN8hļkDM(\u0016p\bE]'\u000f\u0016";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = D[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(E[var4]);
            D[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = E[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               D[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     D[var4] = var13;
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
               var12 = H(397053165668878L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = E[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               D[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(397053165668878L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     D[var4] = var19;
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
               var23 = H(397053165668878L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 'n' && var8 != 'V' && var8 != 226) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite n(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/ScaledElementBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
