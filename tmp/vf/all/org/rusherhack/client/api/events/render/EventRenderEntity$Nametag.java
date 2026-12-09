package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity$Nametag extends EventCancellable {
   private class_2561 Ŗ;
   private final class_11659 t;
   private final int Ҝ;
   private final class_1297 ƥ;
   private final class_4587 і;
   private static final long a = C_D10D50.a(-1797834176263247418L, 5430092338738651449L, MethodHandles.lookup().lookupClass()).a(175611762789899L);
   private static final Object[] b = new Object[14];
   private static final String[] e = new String[14];

   public class_2561 getDisplayName() {
      long var1 = a ^ 24375652416670L;
      long var10001 = 2158421956826548790L;
      return this.Ŗ;
   }

   public EventRenderEntity$Nametag(class_1297 var1, class_2561 var2, class_4587 var3, class_11659 var4, int var5) {
      long var6 = a ^ 14275931131422L;
      super();
      this.ƥ = var1;
      long var10008 = -5803913389665453898L;
      this.Ŗ = var2;
      this.і = var3;
      this.t = var4;
      this.Ҝ = var5;
   }

   public class_11659 getNodeCollector() {
      long var1 = a ^ 45120328858439L;
      long var10001 = 1886027825793952731L;
      return this.t;
   }

   public void setDisplayName(class_2561 var1) {
      long var2 = a ^ 17649031682040L;
      long var10002 = -679402033889599152L;
      this.Ŗ = var1;
   }

   public class_4587 getMatrixStack() {
      long var1 = a ^ 20300721492035L;
      long var10001 = 8154056095165617975L;
      return this.і;
   }

   public class_1297 getEntity() {
      long var1 = a ^ 60173294744595L;
      long var10001 = -3064444300739702979L;
      return this.ƥ;
   }

   public int getPackedLight() {
      long var1 = a ^ 14686724707659L;
      long var10001 = 3756118747339905179L;
      return this.Ҝ;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 14833734925220L;
      long var10000 = 6543491557622098015L;
      return Stage.PRE;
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
               case 0 -> 30;
               case 1 -> 10;
               case 2 -> 35;
               case 3 -> 48;
               case 4 -> 1;
               case 5 -> 45;
               case 6 -> 11;
               case 7 -> 38;
               case 8 -> 53;
               case 9 -> 17;
               case 10 -> 12;
               case 11 -> 3;
               case 12 -> 4;
               case 13 -> 44;
               case 14 -> 29;
               case 15 -> 47;
               case 16 -> 20;
               case 17 -> 24;
               case 18 -> 15;
               case 19 -> 6;
               case 20 -> 49;
               case 21 -> 32;
               case 22 -> 60;
               case 23 -> 41;
               case 24 -> 43;
               case 25 -> 61;
               case 26 -> 26;
               case 27 -> 56;
               case 28 -> 62;
               case 29 -> 31;
               case 30 -> 54;
               case 31 -> 16;
               case 32 -> 14;
               case 33 -> 9;
               case 34 -> 57;
               case 35 -> 21;
               case 36 -> 52;
               case 37 -> 8;
               case 38 -> 18;
               case 39 -> 23;
               case 40 -> 50;
               case 41 -> 7;
               case 42 -> 33;
               case 43 -> 51;
               case 44 -> 13;
               case 45 -> 58;
               case 46 -> 59;
               case 47 -> 27;
               case 48 -> 55;
               case 49 -> 28;
               case 50 -> 19;
               case 51 -> 37;
               case 52 -> 39;
               case 53 -> 36;
               case 54 -> 22;
               case 55 -> 46;
               case 56 -> 5;
               case 57 -> 0;
               case 58 -> 2;
               case 59 -> 40;
               case 60 -> 42;
               case 61 -> 63;
               case 62 -> 34;
               default -> 25;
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
      b[0] = "&\"A\u0007I]:8C[SI*;\bJWA,>R\u0007ZX ~C_^F=#\b[^F-5T\u0007~^,>R{^F-5TlU\\ $_\ruI$5RH\\";
      b[1] = "O\u007f\u001c\\z?O\u007f\u000b\u0000v0U4\u000b\u001ev%REZG!g";
      b[2] = "(&s\fs6(&dP\u007f92mdN\u007f,5\u001c3\u0017&h";
      b[3] = int.class;
      e[3] = "java/lang/Integer";
      b[4] = ")\u000eWV\u0019\u0001)\u000e@\n\u0015\u000e3E@\u0014\u0015\u001b44\u0012IB]~";
      b[5] = "V\u0018%`x\u0006V\u00182<t\tLS2\"t\u001cK\"`|,X";
      b[6] = "\u0010I?\u0015*<\fS=I0(\u001cPvX7;\u001a\u0015=M='\u000b\u0015+O9.\u001a\u0015\u000bO9.\u001a";
      b[7] = "\u0017z\u0002\u001bLf\u001cu\u0013T-h\u0017~\u0017\u000e";
      b[8] = "\fh!O\u001ag_4> Ұ\u0004\u000f=']KdL$\"\u001a";
      b[9] = "\u0001Mq5M`M\n}6!\u0006g|\u001de]2Q]#)\u001a>R";
      b[10] = "/C\u0019%7\u007f|\u001f\u0006JƤ\u001c-\u0000K*{uy\u0015\u001e$";
      b[11] = "J,M\u0010\u0003,\u0019pR\u007fAOHwB\u001aY=McKO";
      b[12] = "m\u0014p\u0015([>Hozň8+\u001bu\u0010,_,L|";
      b[13] = "hQc\r9\u000b;\r|bљhh\u0002f\u0003g\u0015>\u001c1^";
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
               var12 = j(515722275423022L, 0L);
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
               var23 = j(515722275423022L, 0L);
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
               var23 = j(515722275423022L, 0L);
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
         if (var8 != 193 && var8 != 'i' && var8 != 208 && var8 != 212) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderEntity$Nametag" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
