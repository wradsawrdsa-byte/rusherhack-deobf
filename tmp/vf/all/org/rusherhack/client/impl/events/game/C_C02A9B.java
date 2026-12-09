package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1657;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_C02A9B extends Event {
   private final class_1657 Ӡ;
   private static Setting[] ϸ;
   private static final long a = C_D10D50.a(974916827812540480L, -2778470279239551051L, MethodHandles.lookup().lookupClass()).a(19870010877969L);
   private static final Object[] b = new Object[11];
   private static final String[] d = new String[11];

   public class_1657 Ä() {
      long var1 = a ^ 97434936009101L;
      long var10001 = -430045802798380095L;
      return this.Ӡ;
   }

   public C_C02A9B(class_1657 var1) {
      this.Ӡ = var1;
   }

   public int ɋ() {
      long var1 = a ^ 132965037557536L;
      long var10001 = -2547616899854422676L;
      var10001 = -2547358485555113601L;
      return this.Ӡ.method_5628();
   }

   public static void ϧ(Setting[] var0) {
      ϸ = var0;
   }

   public static Setting[] Ƴ() {
      return ϸ;
   }

   static {
      long var0 = a ^ 33559221152325L;
      b();
      long var10000 = -5638479548772078839L;
      if (Ƴ() == null) {
         b<"Ã">(new Setting[5], -5637442951127747725L, var0);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 9;
               case 2 -> 38;
               case 3 -> 15;
               case 4 -> 60;
               case 5 -> 6;
               case 6 -> 11;
               case 7 -> 26;
               case 8 -> 7;
               case 9 -> 58;
               case 10 -> 43;
               case 11 -> 50;
               case 12 -> 63;
               case 13 -> 22;
               case 14 -> 12;
               case 15 -> 25;
               case 16 -> 44;
               case 17 -> 33;
               case 18 -> 35;
               case 19 -> 30;
               case 20 -> 37;
               case 21 -> 62;
               case 22 -> 16;
               case 23 -> 1;
               case 24 -> 17;
               case 25 -> 48;
               case 26 -> 42;
               case 27 -> 51;
               case 28 -> 27;
               case 29 -> 29;
               case 30 -> 61;
               case 31 -> 14;
               case 32 -> 49;
               case 33 -> 47;
               case 34 -> 23;
               case 35 -> 53;
               case 36 -> 34;
               case 37 -> 39;
               case 38 -> 52;
               case 39 -> 40;
               case 40 -> 21;
               case 41 -> 4;
               case 42 -> 24;
               case 43 -> 5;
               case 44 -> 28;
               case 45 -> 46;
               case 46 -> 20;
               case 47 -> 19;
               case 48 -> 3;
               case 49 -> 8;
               case 50 -> 10;
               case 51 -> 56;
               case 52 -> 2;
               case 53 -> 54;
               case 54 -> 32;
               case 55 -> 0;
               case 56 -> 31;
               case 57 -> 59;
               case 58 -> 36;
               case 59 -> 57;
               case 60 -> 45;
               case 61 -> 41;
               case 62 -> 55;
               default -> 13;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      b[0] = "K\u007f\u0005v\"yWe\u0007*8mGfL;<eAc\u0016v9aTaL=&iJy\u0011v7mIhLŦ";
      b[1] = "\u00147)\u0000n*\u00147>\\b%\u000e|>Bb0\t\rl\u00186t";
      b[2] = int.class;
      d[2] = "java/lang/Integer";
      b[3] = "0\u00111MR\f\u0019(-WPP\u0003<=T\u001bA\u0004/;\u0011FG\u001f)7QR\f88*K\\L\ff";
      b[4] = void.class;
      d[4] = "java/lang/Void";
      b[5] = "~B\u0017x\u001c&W{\u000bb\u001ezMo\u001baUkJ|\u001d$\bmQz\u0011d\u001c&vk\f~\u0012fB5";
      b[6] = "\u0000GRndt\u000bHC!\u0005z\u0000CG{";
      b[7] = "*\u001cp6f\b#\u000b4RϢ9r\u001f<jkE/\t?<\r\u0002pT?+fWp\u00020R";
      b[8] = "\u007f*+R@\u0000v=o6Ɛ1')g\u000eMMz?dX+";
      b[9] = "\u000f{\u007f^%\u0017\u0006l;:Ҧ&U62\u0003qH]y0K";
      b[10] = ":C\u0014Y3'2\f\u0016\u0011\f,n\u0000\u0004\u0007`\u001e>B^P\fp\u007f\u0007\u0014\u001di$q\u0017\u0004`";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(466278419132720L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(466278419132720L, 0L);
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
               var23 = f(466278419132720L, 0L);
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
         if (var8 != 233 && var8 != 229 && var8 != 'T' && var8 != 232) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 195) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_C02A9B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
