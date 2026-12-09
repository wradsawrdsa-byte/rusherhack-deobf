package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class EnumSetting_8D265F extends EnumSetting<ColorSetting$RainbowMode> {
   private static final long a = C_D10D50.a(5497849896343230917L, 1779897292852758285L, MethodHandles.lookup().lookupClass()).a(59961047335866L);
   private static final Object[] i = new Object[10];
   private static final String[] j = new String[10];

   public void О(ColorSetting$RainbowMode var1) {
      long var2 = a ^ 29646315543215L;
      super.setValue(var1);
      long var10001 = -1993895118149129252L;
      long var10002 = -1992883647251078901L;
      this.ϒ.setRainbowMode(var1);
   }

   public EnumSetting_8D265F(C_9C50B3 var1, String var2, ColorSetting$RainbowMode var3, ColorSetting var4) {
      super(var2, var3);
      this.ϒ = var4;
   }

   public ColorSetting$RainbowMode ŭ() {
      long var1 = a ^ 104720388634726L;
      long var10001 = 476545093287676181L;
      var10001 = 477049480330368882L;
      return this.ϒ.getRainbowMode();
   }

   static {
      c();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 26;
               case 2 -> 10;
               case 3 -> 25;
               case 4 -> 44;
               case 5 -> 43;
               case 6 -> 31;
               case 7 -> 47;
               case 8 -> 15;
               case 9 -> 8;
               case 10 -> 61;
               case 11 -> 16;
               case 12 -> 33;
               case 13 -> 48;
               case 14 -> 18;
               case 15 -> 21;
               case 16 -> 23;
               case 17 -> 58;
               case 18 -> 22;
               case 19 -> 14;
               case 20 -> 28;
               case 21 -> 62;
               case 22 -> 5;
               case 23 -> 42;
               case 24 -> 6;
               case 25 -> 7;
               case 26 -> 24;
               case 27 -> 19;
               case 28 -> 32;
               case 29 -> 46;
               case 30 -> 35;
               case 31 -> 20;
               case 32 -> 9;
               case 33 -> 52;
               case 34 -> 29;
               case 35 -> 4;
               case 36 -> 56;
               case 37 -> 60;
               case 38 -> 53;
               case 39 -> 63;
               case 40 -> 50;
               case 41 -> 39;
               case 42 -> 17;
               case 43 -> 36;
               case 44 -> 12;
               case 45 -> 45;
               case 46 -> 13;
               case 47 -> 3;
               case 48 -> 40;
               case 49 -> 49;
               case 50 -> 55;
               case 51 -> 37;
               case 52 -> 41;
               case 53 -> 27;
               case 54 -> 1;
               case 55 -> 34;
               case 56 -> 2;
               case 57 -> 57;
               case 58 -> 59;
               case 59 -> 51;
               case 60 -> 11;
               case 61 -> 30;
               case 62 -> 38;
               default -> 54;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      i[0] = "\u0010+}\u001e&>\f1\u007fB<*\u001c24S8\"\u001a7n\u001e=&\u000f54ɪ";
      i[1] = "a^\u001e\u0010<\u0011}D\u001cL&\u0005mGW]\"\rkB\r\u0010/\u0014g\u0002\n[:\u0010gB\u001e\u0010\r\u000bbC\u000bm+\u0010zE\u0017Yj6oE\u0017\\!\u0013CC\u001d[";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = "0zwa%{,`u=?o<c>,;g:fda6~6&c*#z6fwa\u0014a3gb\u001c2z+a~(";
      i[4] = "dlU\u00169#ocDYX-dh@\u0003";
      i[5] = "*+Xt\u001d\n+sY\u001eăf?5\u0004|\u001f\u001fq6W\u001e";
      i[6] = "KHs$\u007f`\u000f\u0010.~\u000e7\u001c\bM}o>\u001b\u0013hQi4\u001ctil2:\b\r'oaX";
      i[7] = ")Vw6 \u001cm\u000e*lQ_~\u0016Io0By\rlC6H~jm~mFj\u0013#}>$*\u0013o<3Kh\u001aczQ";
      i[8] = "mb\u0004/{vl:\u0005EЖ\u001ax|X'yc6\u007f\u000bE9cz>\u0006*{jvxd";
      i[9] = "GM\u001ft\u0006\u0004F\u0015\u001e\u001eΧh\u0016\u0017\u001b.\fPROFt";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(348657509668452L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(348657509668452L, 0L);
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
               var23 = j(348657509668452L, 0L);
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
         if (var8 != 's' && var8 != 220 && var8 != 'p' && var8 != 198) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/EnumSetting_8D265F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
