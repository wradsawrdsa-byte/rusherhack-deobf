package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class C_2E2A31 extends EventCancellable {
   private final float Ӕ;
   private final class_4587 Є;
   private class_11659 Р;
   private static final long a = C_D10D50.a(1474192838737310500L, 3041371441435811791L, MethodHandles.lookup().lookupClass()).a(262641650923763L);
   private static final Object[] b = new Object[10];
   private static final String[] e = new String[10];

   public void ԇ(class_11659 var1) {
      long var2 = a ^ 13309166745406L;
      long var10002 = -7928672591350467861L;
      this.Р = var1;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 131789969177605L;
      long var10000 = 6542752408196909517L;
      return Stage.PRE;
   }

   public class_11659 Õ() {
      long var1 = a ^ 49813600124554L;
      long var10001 = -2863283181724189857L;
      return this.Р;
   }

   public class_4587 º() {
      long var1 = a ^ 137874485711209L;
      long var10001 = -602582051844313838L;
      return this.Є;
   }

   public float Ǵ() {
      long var1 = a ^ 67206385701819L;
      long var10001 = 8462555857679498567L;
      return this.Ӕ;
   }

   public C_2E2A31(class_4587 var1, float var2, class_11659 var3) {
      long var4 = a ^ 48407400952224L;
      super();
      this.Є = var1;
      this.Ӕ = var2;
      long var10002 = 6298726448932467829L;
      this.Р = var3;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   static {
      c();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 37;
               case 1 -> 40;
               case 2 -> 26;
               case 3 -> 19;
               case 4 -> 5;
               case 5 -> 58;
               case 6 -> 15;
               case 7 -> 8;
               case 8 -> 16;
               case 9 -> 7;
               case 10 -> 42;
               case 11 -> 10;
               case 12 -> 2;
               case 13 -> 56;
               case 14 -> 48;
               case 15 -> 3;
               case 16 -> 30;
               case 17 -> 31;
               case 18 -> 1;
               case 19 -> 28;
               case 20 -> 50;
               case 21 -> 47;
               case 22 -> 38;
               case 23 -> 17;
               case 24 -> 9;
               case 25 -> 52;
               case 26 -> 34;
               case 27 -> 46;
               case 28 -> 49;
               case 29 -> 27;
               case 30 -> 21;
               case 31 -> 22;
               case 32 -> 20;
               case 33 -> 57;
               case 34 -> 6;
               case 35 -> 13;
               case 36 -> 25;
               case 37 -> 33;
               case 38 -> 54;
               case 39 -> 43;
               case 40 -> 4;
               case 41 -> 61;
               case 42 -> 55;
               case 43 -> 0;
               case 44 -> 35;
               case 45 -> 60;
               case 46 -> 62;
               case 47 -> 18;
               case 48 -> 51;
               case 49 -> 14;
               case 50 -> 29;
               case 51 -> 11;
               case 52 -> 32;
               case 53 -> 59;
               case 54 -> 44;
               case 55 -> 12;
               case 56 -> 63;
               case 57 -> 39;
               case 58 -> 41;
               case 59 -> 23;
               case 60 -> 45;
               case 61 -> 53;
               case 62 -> 36;
               default -> 24;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      b[0] = "j()\u0010'Tv2+L=@f1`]9H`4:\u0010<Lu6`[#Dk.=\u00102@h?`L0Oa?<\u0010\u0098";
      b[1] = "\u000b>\\aE\u0001\u000b>K=I\u000e\u0011uK#I\u001b\u0016\u0004\u0019~\u001e]\\";
      b[2] = "\u0001\u0004\")@-\u001d\u001e uZ9\r\u001dkd]*\u000bX qW6\u001aX6sS?\u000bX\u0016sS?\u000b";
      b[3] = float.class;
      e[3] = "java/lang/Float";
      b[4] = "CEK\u0007h\u0007CE\\[d\bY\u000e\\Ed\u001d^\u007f\u000b\u001c=Y";
      b[5] = "DN{>%\u0007OAjqD\tDJn+";
      b[6] = "\tGo1{\u0000\u0001\u0007w\rЪiQ\u0002{j\u007fWX[{d";
      b[7] = "dYl5tn&]\"n\n\f\u0007z\u001cfd$7I&$`jl";
      b[8] = ")NB\"|P!\u000eZ\u001eә9r\u000b\rbeB:\u0004L\u007f";
      b[9] = "h\u0019A\u0014gu`YY(В\u001c3\u0013ZFp&p\u0010FR";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(411546536547078L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(411546536547078L, 0L);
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
               var23 = j(411546536547078L, 0L);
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
         if (var8 != 'x' && var8 != 'w' && var8 != 221 && var8 != 'g') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/C_2E2A31" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
