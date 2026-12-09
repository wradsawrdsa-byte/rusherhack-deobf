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
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class NumberSetting_89D3F6 extends NumberSetting<Integer> {
   private static final long a = C_D10D50.a(-2136138002282763436L, 6429449459732919843L, MethodHandles.lookup().lookupClass()).a(3332497708572L);
   private static final Object[] i = new Object[13];
   private static final String[] j = new String[13];

   public void Ŏ(Integer var1) {
      long var2 = a ^ 23431378124595L;
      super.setValue(var1);
      long var10001 = 1177591007300942817L;
      ColorSetting var6 = this.Ŧ;
      long var10002 = 1176842834371295583L;
      int var7 = var1;
      var10002 = 1177627417029930735L;
      var6.setRainbowOffset(var7);
   }

   public NumberSetting_89D3F6(C_9C50B3 var1, String var2, Integer var3, Integer var4, Integer var5, ColorSetting var6) {
      super(var2, var3, var4, var5);
      this.Ŧ = var6;
   }

   public Integer ʀ() {
      long var1 = a ^ 110482099448349L;
      long var10001 = -8828790315563389233L;
      var10001 = -8829169802409849493L;
      int var10000 = this.Ŧ.getRainbowOffset();
      var10001 = -8829017025034027294L;
      return var10000;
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
               case 0 -> 23;
               case 1 -> 10;
               case 2 -> 38;
               case 3 -> 9;
               case 4 -> 15;
               case 5 -> 56;
               case 6 -> 24;
               case 7 -> 53;
               case 8 -> 19;
               case 9 -> 40;
               case 10 -> 1;
               case 11 -> 6;
               case 12 -> 8;
               case 13 -> 32;
               case 14 -> 7;
               case 15 -> 31;
               case 16 -> 21;
               case 17 -> 47;
               case 18 -> 28;
               case 19 -> 22;
               case 20 -> 43;
               case 21 -> 37;
               case 22 -> 34;
               case 23 -> 20;
               case 24 -> 11;
               case 25 -> 54;
               case 26 -> 52;
               case 27 -> 33;
               case 28 -> 14;
               case 29 -> 48;
               case 30 -> 18;
               case 31 -> 41;
               case 32 -> 42;
               case 33 -> 4;
               case 34 -> 46;
               case 35 -> 16;
               case 36 -> 35;
               case 37 -> 36;
               case 38 -> 26;
               case 39 -> 63;
               case 40 -> 27;
               case 41 -> 50;
               case 42 -> 39;
               case 43 -> 17;
               case 44 -> 45;
               case 45 -> 44;
               case 46 -> 60;
               case 47 -> 61;
               case 48 -> 51;
               case 49 -> 0;
               case 50 -> 55;
               case 51 -> 2;
               case 52 -> 62;
               case 53 -> 5;
               case 54 -> 3;
               case 55 -> 57;
               case 56 -> 59;
               case 57 -> 30;
               case 58 -> 49;
               case 59 -> 13;
               case 60 -> 58;
               case 61 -> 25;
               case 62 -> 29;
               default -> 12;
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
      i[0] = "]nr^\u000e1Vac\u0011i3CjcZR";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = "O\u0004\u0002 \u0006\"S\u001e\u0000|\u001c6C\u001dKm\u0018>E\u0018\u0011 \u001d:P\u001aKȻ";
      i[3] = "V]\u007fk:}JG}7 iZD6&$a\\Alk)xP\u0001k <|PA\u007fk\u000bgU@j\u0016-|MFv\"";
      i[4] = void.class;
      j[4] = "java/lang/Void";
      i[5] = "Rs\u000e\u001a\u0013PY|\u001fUr^Rw\u001b\u000f";
      i[6] = "`35l,\u00165.vdA˿Y.>cp\u0015%=dcA";
      i[7] = "pYSK:|c\u0003Sz9fc6G\u001e%m\u001f\u0010R\u00012a&PI\u001aX";
      i[8] = "%Qho\u001a\\pL+gwŻ\u001cLc`F_`_9`w\u0006w\u0019*t\u0018TdD \u001d";
      i[9] = "z3!q\"\u001eii!@>\u000bq\u007f1\u0007.bm~'*![-e<@/Sh3><<\th\u0002";
      i[10] = "W^a}Vy\u0002C\"u;Ŷn\u00169wJq\r\u0010\"s\u0006";
      i[11] = "$iv\r\u0005J\"rrAlRswT\u0015\rOtlq;\u0002Gefr|\u0014UeaoETN~\u000b5\u0017VQwdg\u0004\u000b[\u001e";
      i[12] = "\"<\u000b\r\u0010\u001a$'\u000fAy\u0016u\")\u0015\u0018\u001fr9\f;\u0017\u0017c3\u000f|\u0001\u0005c4\u0012EA\u001ex^";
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
               var12 = j(415968677554126L, 0L);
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
               var23 = j(415968677554126L, 0L);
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
               var23 = j(415968677554126L, 0L);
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
         if (var8 != 'u' && var8 != 194 && var8 != 211 && var8 != 'h') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 251) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("org/rusherhack/client/impl/NumberSetting_89D3F6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
