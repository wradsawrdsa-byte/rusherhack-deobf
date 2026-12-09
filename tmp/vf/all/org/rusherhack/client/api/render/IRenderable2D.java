package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface IRenderable2D {
   long d = C_D10D50.a(-3276927191980628095L, 6378219752902307866L, MethodHandles.lookup().lookupClass()).a(142846210225724L);
   Object[] A = new Object[13];
   String[] C = new String[13];

   void render(RenderContext var1, double var2, double var4);

   default void render(RenderContext var1) {
      long var2 = d ^ 88917638419327L;
      h<"ï">(this, var1, -1.0, -1.0, 6912892203173269816L, var2);
   }

   default IRenderer2D getRenderer() {
      long var1 = d ^ 122775001202462L;
      long var10000 = -5508198025981094282L;
      return RusherHackAPI.getRenderer2D();
   }

   default IFontRenderer getFontRenderer() {
      long var1 = d ^ 94976429220096L;
      long var10000 = -5939836201821709188L;
      Fonts var3 = RusherHackAPI.fonts();
      long var10001 = -5940221759521362928L;
      return var3.getFontRenderer();
   }

   static {
      d();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (C[var4] != null) {
         return var4;
      } else {
         Object var5 = A[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 9;
               case 2 -> 23;
               case 3 -> 57;
               case 4 -> 36;
               case 5 -> 28;
               case 6 -> 58;
               case 7 -> 56;
               case 8 -> 52;
               case 9 -> 32;
               case 10 -> 3;
               case 11 -> 48;
               case 12 -> 21;
               case 13 -> 61;
               case 14 -> 40;
               case 15 -> 50;
               case 16 -> 0;
               case 17 -> 43;
               case 18 -> 19;
               case 19 -> 37;
               case 20 -> 31;
               case 21 -> 45;
               case 22 -> 63;
               case 23 -> 55;
               case 24 -> 44;
               case 25 -> 30;
               case 26 -> 33;
               case 27 -> 26;
               case 28 -> 62;
               case 29 -> 11;
               case 30 -> 41;
               case 31 -> 53;
               case 32 -> 27;
               case 33 -> 15;
               case 34 -> 60;
               case 35 -> 6;
               case 36 -> 13;
               case 37 -> 7;
               case 38 -> 20;
               case 39 -> 18;
               case 40 -> 38;
               case 41 -> 49;
               case 42 -> 2;
               case 43 -> 16;
               case 44 -> 29;
               case 45 -> 59;
               case 46 -> 46;
               case 47 -> 54;
               case 48 -> 17;
               case 49 -> 8;
               case 50 -> 39;
               case 51 -> 24;
               case 52 -> 51;
               case 53 -> 34;
               case 54 -> 1;
               case 55 -> 25;
               case 56 -> 5;
               case 57 -> 47;
               case 58 -> 14;
               case 59 -> 10;
               case 60 -> 4;
               case 61 -> 12;
               case 62 -> 42;
               default -> 22;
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

            C[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      A[0] = "\u0007\b*C3\u001c\u001b\u0012(\u001f)\b\u000b\u0011c\u000e-\u0000\r\u00149C \u0019\u0001T>\u00142\u001d\r\u0017c+.\u0007\u001c\t";
      A[1] = "&iM ^t:sO|D`*p\u0004m@h,u^ Mq 5XkBe,i\u0004hCo=5cHCo=IO`Hd;~X";
      A[2] = "\nJk\nJc\u0016PiVPw\u0006S\"GT\u007f\u0000Vx\nYf\f\u0016^QK~\u0000JDE[}$hE";
      A[3] = ".c\u0006\u0003cb2y\u0004_yv\"zON}~$\u007f\u0015\u0003pg(?\u0013H\u007fs$cOdCr/u\u0004_tesU";
      A[4] = "[u\u0015\u0001n9Go\u0017]t-Wl\\Lp%Qi\u0006\u0001}<])\u0000Jr(Qu\\fN)Zc\u0017]}.Xb@k";
      A[5] = "q/ 0f\rm5\"l|\u0019}6i}x\u0011{330u\bws5{z\u001c{/iLq\u0016z85]{\u0016j8?j";
      A[6] = double.class;
      C[6] = "java/lang/Double";
      A[7] = void.class;
      C[7] = "java/lang/Void";
      A[8] = "7+%,\r\u0004<$4cl\n7/09";
      A[9] = "`m\r\u001a6x9fPx)(&S\r\u001e:\u001f7{\u0006\u0015<( \u001dSB;$`z\r\u0004 5Z";
      A[10] = "N\u0006\u0019T\u0010lL\u000b\u0017\n-3\u001a\u0015=\u0007K0\u001a\u0013\n\u0010\u0017\u0010wS\u000e\nLd\u0005\u0013\u001e\tT\\";
      A[11] = "Vn=\u0001h1\bl+\u000f\u00075\u00006-\u001d}OV+&J<+\ta;\u0012\u0007s]1x\u001e?4\u0002>$p;\u007f\fi/H| \u00035AM=+\\5*\u00176&\u001fP";
      A[12] = "I\u007f\u001f5\u001e\u000eKr\u0011k#P\u0017v\u001dp#\u0004\u0000w\u0003{\u001e]\u000b*a";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(C[var4]);
            A[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = C[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               A[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     A[var4] = var13;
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
               var12 = j(590129607601826L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = C[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               A[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(590129607601826L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     A[var4] = var19;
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
               var23 = j(590129607601826L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 211 && var8 != 'M' && var8 != 'U') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/render/IRenderable2D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
