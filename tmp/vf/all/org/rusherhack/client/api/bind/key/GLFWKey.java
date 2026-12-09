package org.rusherhack.client.api.bind.key;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11908;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.local.LocalAccess;

public abstract class GLFWKey implements IKey {
   private final int ʌ;
   private final int ճ;
   private static String[] Ɛ;
   private static final long a = C_D10D50.a(-7942921932253628602L, 528080079084923311L, MethodHandles.lookup().lookupClass()).a(118491515830051L);
   private static final Object[] f = new Object[10];
   private static final String[] g = new String[10];

   public int getScanCode() {
      long var1 = a ^ 57506051538455L;
      long var10001 = 5861752138368450608L;
      return this.ʌ;
   }

   public GLFWKey(int var1, int var2) {
      this.ճ = var1;
      this.ʌ = var2;
   }

   public int getKeyCode() {
      long var1 = a ^ 120111303624634L;
      long var10001 = 7562739918056018451L;
      return this.ճ;
   }

   public GLFWKey(int var1) {
      boolean var10003 = true;
      this(-1, var1);
   }

   public class_11908 toKeyEvent() {
      long var1 = a ^ 72693653210745L;
      long var10004 = -1641825112928562224L;
      var10004 = -1641748074035398562L;
      boolean var10006 = true;
      return new class_11908(this.ճ, this.ʌ, -1);
   }

   public static void K(String[] var0) {
      Ɛ = var0;
   }

   public static String[] Z() {
      return Ɛ;
   }

   static {
      long var0 = a ^ 50069084401429L;
      b();
      long var10000 = 24980481809535934L;
      if (Z() != null) {
         b<"L">(new String[1], 25038343164836269L, var0);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 60;
               case 2 -> 40;
               case 3 -> 25;
               case 4 -> 34;
               case 5 -> 19;
               case 6 -> 42;
               case 7 -> 4;
               case 8 -> 12;
               case 9 -> 23;
               case 10 -> 52;
               case 11 -> 44;
               case 12 -> 37;
               case 13 -> 49;
               case 14 -> 55;
               case 15 -> 21;
               case 16 -> 9;
               case 17 -> 20;
               case 18 -> 56;
               case 19 -> 57;
               case 20 -> 59;
               case 21 -> 18;
               case 22 -> 41;
               case 23 -> 54;
               case 24 -> 24;
               case 25 -> 31;
               case 26 -> 27;
               case 27 -> 7;
               case 28 -> 53;
               case 29 -> 2;
               case 30 -> 28;
               case 31 -> 38;
               case 32 -> 16;
               case 33 -> 48;
               case 34 -> 17;
               case 35 -> 22;
               case 36 -> 43;
               case 37 -> 47;
               case 38 -> 5;
               case 39 -> 50;
               case 40 -> 62;
               case 41 -> 6;
               case 42 -> 13;
               case 43 -> 30;
               case 44 -> 63;
               case 45 -> 0;
               case 46 -> 32;
               case 47 -> 14;
               case 48 -> 1;
               case 49 -> 8;
               case 50 -> 39;
               case 51 -> 45;
               case 52 -> 51;
               case 53 -> 15;
               case 54 -> 35;
               case 55 -> 33;
               case 56 -> 36;
               case 57 -> 46;
               case 58 -> 3;
               case 59 -> 26;
               case 60 -> 29;
               case 61 -> 11;
               case 62 -> 61;
               default -> 58;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "C1x@(\u000e_+z\u001c2\u001aO(1\r6\u0012I-k@;\u000bEm}\u00074\u001f\u0002(z\u0017t<`\u0005H%?\u0002";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "\u001f@\u001a\u0010SFj`\u0011\u001fB\t\u0017x\u0002\u0018K@\u007f";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "5b\u0000FF\u000e@B\u000bIWA=Z\u0018N^\bU";
      f[5] = "`\\<lD%kS-#%+`X)y";
      f[6] = "\u0003dt?_\u0016\u000f<qQ-o_gl?S\u001f\u00015i4nU\u000f9\"h\u0005\u0017Y9oQ";
      f[7] = "\u0006\u000f\u0001{:2\nW\u0004\u0015YKZ\f\u0019{6;\u0004^\u001cp\u000b";
      f[8] = "gkUNP(k3P ԚQ9lNK\f6o$VC";
      f[9] = "Xl/z:=T4*\u0014ʏD\u0006k4\u007ff#P#,w";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = f(397119331107556L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(397119331107556L, 0L);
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
                     f[var4] = var19;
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
               var23 = f(397119331107556L, 0L);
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
         if (var8 != 'Q' && var8 != 198 && var8 != 224 && var8 != 195) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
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
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/bind/key/GLFWKey" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
