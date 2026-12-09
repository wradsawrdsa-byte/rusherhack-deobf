package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_3966;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventInteract extends EventCancellable {
   private final class_1297 վ;
   private final class_1268 ƞ;
   private boolean U;
   private final class_3966 Ũ;
   private final EventInteract$Action Ͼ;
   private static final long a = C_D10D50.a(6212986909959482231L, 5304339976106697402L, MethodHandles.lookup().lookupClass()).a(158451574596453L);
   private static final Object[] b = new Object[23];
   private static final String[] e = new String[23];

   public class_3966 getHitResult() {
      long var1 = a ^ 107412098569528L;
      long var10001 = -1959972451891152257L;
      return this.Ũ;
   }

   public boolean isUsingSecondaryAction() {
      long var1 = a ^ 5978012860795L;
      long var10001 = 8110766263910446110L;
      return this.U;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 69307254729533L;
      long var10000 = 6541833633647431721L;
      return Stage.PRE;
   }

   public void setUsingSecondaryAction(boolean var1) {
      long var2 = a ^ 131638201988011L;
      long var10002 = -9052437391678421298L;
      this.U = var1;
   }

   public EventInteract$Action getAction() {
      long var1 = a ^ 45176312076877L;
      long var10001 = -6071154025894530274L;
      return this.Ͼ;
   }

   public EventInteract(class_1297 var1, class_1268 var2, boolean var3, EventInteract$Action var4, class_3966 var5) {
      long var6 = a ^ 31873438182591L;
      long var12 = -2500631824106192917L;
      EventMove.Ý();
      super();
      this.վ = var1;
      this.ƞ = var2;
      long var10007 = -2500866259944859174L;
      this.U = var3;
      this.Ͼ = var4;
      this.Ũ = var5;

      try {
         var12 = -2500597663394690962L;
         if (Setting.ԉ()) {
            long var14 = -2501174250988351717L;
            EventMove.x("yPBcZ");
         }
      } catch (class_151 var9) {
         long var10001 = -2500968720678093886L;
         throw a(var9);
      }
   }

   public class_1297 getTargetEntity() {
      long var1 = a ^ 136098023803190L;
      long var10001 = 4090948810924898862L;
      return this.վ;
   }

   public class_1268 getHand() {
      long var1 = a ^ 98816758282188L;
      long var10001 = 5060135682685238595L;
      return this.ƞ;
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
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 38;
               case 2 -> 29;
               case 3 -> 3;
               case 4 -> 25;
               case 5 -> 16;
               case 6 -> 22;
               case 7 -> 50;
               case 8 -> 13;
               case 9 -> 7;
               case 10 -> 8;
               case 11 -> 32;
               case 12 -> 10;
               case 13 -> 46;
               case 14 -> 59;
               case 15 -> 6;
               case 16 -> 2;
               case 17 -> 36;
               case 18 -> 27;
               case 19 -> 56;
               case 20 -> 17;
               case 21 -> 61;
               case 22 -> 63;
               case 23 -> 42;
               case 24 -> 12;
               case 25 -> 30;
               case 26 -> 55;
               case 27 -> 37;
               case 28 -> 58;
               case 29 -> 14;
               case 30 -> 54;
               case 31 -> 34;
               case 32 -> 4;
               case 33 -> 40;
               case 34 -> 35;
               case 35 -> 5;
               case 36 -> 33;
               case 37 -> 24;
               case 38 -> 60;
               case 39 -> 21;
               case 40 -> 51;
               case 41 -> 47;
               case 42 -> 1;
               case 43 -> 57;
               case 44 -> 15;
               case 45 -> 20;
               case 46 -> 23;
               case 47 -> 39;
               case 48 -> 62;
               case 49 -> 19;
               case 50 -> 41;
               case 51 -> 28;
               case 52 -> 0;
               case 53 -> 18;
               case 54 -> 53;
               case 55 -> 49;
               case 56 -> 52;
               case 57 -> 43;
               case 58 -> 44;
               case 59 -> 26;
               case 60 -> 11;
               case 61 -> 9;
               case 62 -> 48;
               default -> 45;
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
      b[0] = "\u0013/e<FF\u000f5g`\\R\u001f6,qXZ\u00193v<UC\u0015sgdQ]\b.,bXR\u00058p<qE\u00193v[ZG\u0019/cq@";
      b[1] = "\u000b\n8\u0001\u0006\u0005\u000b\n/]\n\n\u0011A/C\n\u001f\u00160}\u001dR[";
      b[2] = "\u000fo*#ML\u000fo=\u007fAC\u0015$=aAV\u0012Um4\u0016\u0013";
      b[3] = ">/|2G\u001e>/knK\u0011$dkpK\u0004#\u00159.\u001cO";
      b[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      b[5] = "C\u0010c\u000bM\u0003_\naWW\u0017O\t*FS\u001fI\fp\u000b^\u0006ELaSZ\u0018X\u0011*US\u0017U\u0007v\u000bz\u0000I\fplQ\u0002I\u0010eFKRm\u0001pLP\u0018";
      b[6] = "S_\u000by2\u0018OE\t%(\f_FB4/\u001fY\u0003\t!%\u0003H\u0003\u001f#!\nY\u0003?#!\nY";
      b[7] = "_Cn\u000e4NCYlR.ZSZ'C)IU\u001fzE2OY_n\u000e\u0015^DE`N!";
      b[8] = "\"I3AP'>S1\u001dJ3.Pz\fN;(U AC\"$\u00151\u0019G<9Hz\u001fN34^&Ag$(U \"M$(";
      b[9] = "\u001c|\u001d\"\u000b\u007f\u0017s\fmvg\u0004t\u0005$";
      b[10] = void.class;
      e[10] = "java/lang/Void";
      b[11] = "gfwN\u001fagf`\u0012\u0013n}-`\f\u0013{z\\2UC";
      b[12] = "qR{G\u007ffz]j\b\u001ehqVnR";
      b[13] = ">\u0016~\u0011{>9Dz\u0014\u0007ԏ\u0003GgUv2;Lb\u0017`\u000e";
      b[14] = "WmBa`\n\u00001\u0013\u0004Ϸs\u00004\u0012t9\u0002B9V{";
      b[15] = "\u001d\u0017OC.[JK\u001e&Թ\"OOXB>F\u0006J\u001bX";
      b[16] = "s\u0018\u007f?w;+\u00066>\u0007\u000e\u00152O\u007f`f3\u000f\"'~/2";
      b[17] = "~*xX\u000e\u0002)v)=2{/1(LSC$4jZ";
      b[18] = "'sQsdDt![n\u001e¨\u0019pZt'C)#Vn$}";
      b[19] = "\n4\u0007T{}]hV1ź\u0004X.\u0005Avg\b,\u0016X";
      b[20] = "f\u0003\u0017\u0011?.1_FtǈW7\u0000\u0019Ng-k]\u0003\u001a";
      b[21] = "Hz\u0016\u007f\u0015&\u001b(\u001cboovy\u001dxV!F*\u0011bU\u001fI%\u0017zSy\u0013$\ffo";
      b[22] = ":@cgx m\u001c2\u0002pYa\u0019`p$96\u001ft=\u0019ilNx?y>jZ5\u0002";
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
               var12 = j(858664391567885L, 0L);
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
               var23 = j(858664391567885L, 0L);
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
               var23 = j(858664391567885L, 0L);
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
         if (var8 != 181 && var8 != '$' && var8 != 'c' && var8 != 'j') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 223) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/player/EventInteract" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
