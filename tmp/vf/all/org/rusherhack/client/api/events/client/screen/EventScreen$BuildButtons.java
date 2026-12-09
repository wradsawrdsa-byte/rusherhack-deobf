package org.rusherhack.client.api.events.client.screen;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventScreen$BuildButtons extends EventScreen {
   private final List<class_4068> X;
   private static final long b = C_D10D50.a(-5938993371402768563L, 85135743815355200L, MethodHandles.lookup().lookupClass()).a(29089777098326L);
   private static final Object[] g = new Object[16];
   private static final String[] i = new String[16];

   public EventScreen$BuildButtons(class_437 var1, List<class_4068> var2) {
      long var3 = b ^ 32970277342255L;
      long var9 = -9114143292530683570L;
      EventScreen.Ϲ();
      super(var1);
      this.X = var2;

      try {
         var9 = -9113647642533399043L;
         if (Setting.ԉ()) {
            long var11 = -9113700155085448391L;
            EventScreen.Ϫ("ntJKDb");
         }
      } catch (class_151 var6) {
         long var10001 = -9114079525351983903L;
         throw a(var6);
      }
   }

   public List<class_4068> getElements() {
      long var1 = b ^ 102773801028579L;
      long var10001 = -4158817508466282844L;
      return this.X;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = b ^ 40082647324517L;
      long var10000 = 6543427519052754739L;
      return Stage.POST;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 43;
               case 1 -> 5;
               case 2 -> 25;
               case 3 -> 13;
               case 4 -> 27;
               case 5 -> 4;
               case 6 -> 56;
               case 7 -> 8;
               case 8 -> 63;
               case 9 -> 39;
               case 10 -> 23;
               case 11 -> 49;
               case 12 -> 7;
               case 13 -> 55;
               case 14 -> 37;
               case 15 -> 1;
               case 16 -> 31;
               case 17 -> 48;
               case 18 -> 40;
               case 19 -> 35;
               case 20 -> 2;
               case 21 -> 52;
               case 22 -> 6;
               case 23 -> 15;
               case 24 -> 33;
               case 25 -> 9;
               case 26 -> 10;
               case 27 -> 18;
               case 28 -> 51;
               case 29 -> 11;
               case 30 -> 61;
               case 31 -> 57;
               case 32 -> 22;
               case 33 -> 14;
               case 34 -> 28;
               case 35 -> 42;
               case 36 -> 54;
               case 37 -> 38;
               case 38 -> 21;
               case 39 -> 3;
               case 40 -> 24;
               case 41 -> 30;
               case 42 -> 32;
               case 43 -> 60;
               case 44 -> 26;
               case 45 -> 0;
               case 46 -> 46;
               case 47 -> 20;
               case 48 -> 62;
               case 49 -> 12;
               case 50 -> 19;
               case 51 -> 47;
               case 52 -> 36;
               case 53 -> 45;
               case 54 -> 41;
               case 55 -> 16;
               case 56 -> 29;
               case 57 -> 44;
               case 58 -> 34;
               case 59 -> 53;
               case 60 -> 59;
               case 61 -> 50;
               case 62 -> 58;
               default -> 17;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      g[0] = "#D36*q?^1j0e/]z{7v)\u00181n=j8\u0018'l9c)\u0018\u0007l9c)";
      g[1] = "Y*\t3=bE0\u000bo'vU3@~#~S6\u001a3.g_v\u000bk*yB+@~#~S6\u001a3<tD=\u000bsaR@=\u0000i\u001ctD=\u000bskUC1\u0002y\rbB,\u0001s<";
      g[2] = "S\"W!y3M*Mn\u001b/J7";
      g[3] = "e~\u0004\u0014\u00027yd\u0006H\u0018#igMY\u001f0o\"\u0010_\u00046cb\u0004\u0014#'~x\nT\u0017";
      g[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      g[5] = "8Yk \u0016\u0018$Ci|\f\f4@\"m\b\u00042Ex \u0005\u001d>\u0005ix\u0001\u0003#X\"m\b\u00042Ex \u0017\u000e%Ni`J(!Nbz7\u000e%Ni`";
      g[6] = "A[2i1\u0018JT#&L\u0000YS*o";
      g[7] = void.class;
      i[7] = "java/lang/Void";
      g[8] = "u\u001a\"\u0000[\u0013u\u001a5\\W\u001coQ5BW\th g\u001b\u0007";
      g[9] = "\u0005p\u0015(\u0016E\u000e\u007f\u0004gwK\u0005t\u0000=";
      g[10] = "LR7P/3O\u00195LJ՝vY,U{=\u0014[o\u0017)\\";
      g[11] = "DG!#afAIr.\u0001ϸ\u007f\t{vxd\u0007Xd-f\u001aB\\w7;{C\n$,\u0001";
      g[12] = "D{SZ$2\u00038SEU8}}\u0017H48\u0002xO^1QC\u007fWU<.F'APU";
      g[13] = ");]%\u0011U,5\u000e(qϘ\u0012u\u0007p\bWj$\u0018+\u0016)";
      g[14] = "m7\u000fbC?x \b\u0019e\u0007Q\u0001t~W;q#\u000bk@<";
      g[15] = "6\u00021xeQqA1g\u0014b\u000f\u0003.)*WoXp\u007ff";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = j(663733461573423L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(663733461573423L, 0L);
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
                     g[var4] = var19;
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
               var23 = j(663733461573423L, 0L);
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
         if (var8 != 237 && var8 != 232 && var8 != 'J' && var8 != 164) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
