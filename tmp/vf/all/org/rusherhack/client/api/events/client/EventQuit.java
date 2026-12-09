package org.rusherhack.client.api.events.client;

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
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventQuit extends EventCancellable {
   private final EventQuit$Reason ʎ;
   private static final long a = C_D10D50.a(1704320774242497343L, 5975095799087954342L, MethodHandles.lookup().lookupClass()).a(106210501380530L);
   private static final Object[] b = new Object[17];
   private static final String[] e = new String[17];

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 103662547228838L;
      long var10000 = 6543425571657181340L;
      return Stage.POST;
   }

   public EventQuit(EventQuit$Reason var1) {
      long var2 = a ^ 136136861640775L;
      long var8 = -1571924858604708649L;
      EventUpdate.ɝ();
      super();
      this.ʎ = var1;

      try {
         var8 = -1571985550488840954L;
         if (!Setting.ϓ()) {
            c<"ã">(new int[3], -1573922823984991022L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = -1571889725648246673L;
         throw a(var5);
      }
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public EventQuit$Reason getReason() {
      long var1 = a ^ 81014643256938L;
      long var10001 = -1440149182039330745L;
      return this.ʎ;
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
               case 0 -> 39;
               case 1 -> 32;
               case 2 -> 31;
               case 3 -> 33;
               case 4 -> 56;
               case 5 -> 5;
               case 6 -> 11;
               case 7 -> 15;
               case 8 -> 14;
               case 9 -> 58;
               case 10 -> 10;
               case 11 -> 24;
               case 12 -> 2;
               case 13 -> 1;
               case 14 -> 19;
               case 15 -> 20;
               case 16 -> 61;
               case 17 -> 26;
               case 18 -> 9;
               case 19 -> 54;
               case 20 -> 6;
               case 21 -> 46;
               case 22 -> 12;
               case 23 -> 48;
               case 24 -> 25;
               case 25 -> 51;
               case 26 -> 42;
               case 27 -> 7;
               case 28 -> 22;
               case 29 -> 55;
               case 30 -> 13;
               case 31 -> 17;
               case 32 -> 53;
               case 33 -> 28;
               case 34 -> 44;
               case 35 -> 3;
               case 36 -> 60;
               case 37 -> 50;
               case 38 -> 49;
               case 39 -> 59;
               case 40 -> 38;
               case 41 -> 4;
               case 42 -> 27;
               case 43 -> 63;
               case 44 -> 34;
               case 45 -> 21;
               case 46 -> 52;
               case 47 -> 29;
               case 48 -> 57;
               case 49 -> 40;
               case 50 -> 62;
               case 51 -> 23;
               case 52 -> 30;
               case 53 -> 16;
               case 54 -> 0;
               case 55 -> 47;
               case 56 -> 45;
               case 57 -> 36;
               case 58 -> 8;
               case 59 -> 18;
               case 60 -> 35;
               case 61 -> 43;
               case 62 -> 41;
               default -> 37;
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
      b[0] = "\"i.9\u0010S>s,e\nG.pgt\u000eO(u=9\u0003V$5,a\u0007H9hgt\u000eO(u=9'P(u=F\u0017O9";
      b[1] = "Q$q`,<M>s<6(]=8-2 [8b`?9Wxs8;'J%8-2 [8b`\u001b?[8b\u001f+ JrD+?:Q8";
      b[2] = "\u001cK\t\u0019Bv\u0000Q\u000bEXb\u0010R@T_q\u0016\u0017\u000bAUm\u0007\u0017\u001dCQd\u0016\u0017=CQd\u0016";
      b[3] = "\u000f{\u0011Xe\u0019\u0013a\u0013\u0004\u007f\r\u0003bX\u0015x\u001e\u0005'\u0005\u0013c\u0018\tg\u0011XD\t\u0014}\u001f\u0018p";
      b[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      b[5] = "H_A\u0001}WH_V]qXR\u0014VCqMUe\u0004\u001a!";
      b[6] = "9&4DK7%<6\u0018Q#5?}\tU+3:'DX2?z6\u001c\\,\"'}\tU+3:'D|43:'?I&7 6";
      b[7] = "r[";
      b[8] = "\u0018_";
      b[9] = void.class;
      e[9] = "java/lang/Void";
      b[10] = "=\u001aiNF\u00066\u0015x\u0001'\b=\u001e|[";
      b[11] = "<xGswUbwW\fʚ*;/FspEajMs";
      b[12] = "\u0002\\A\u0015=\u0010Q^L\u000fQȺ>\u001b\r\u0010-\rD\u001b\u0003\n!o";
      b[13] = "\u000bRP\u0010+JIT\u000b\u0017OΠ1\u000e\u001f\u0016%\u0006I\u000f\u0006Nv{";
      b[14] = "\u000eg\u001aoQ~U`\u001e\":OpY{R\u0003r\n?L;Xu\u000er";
      b[15] = "+2jL6cu=z34\u001c.*u\u000e-g/5}K]'d5&C&&{=c3";
      b[16] = "\u001evGt\\\u000eMtJn0Ԉ\"1\u000bqL\u0013X1\u0005k@q\u001cg\u0006g[OS3\u001c10";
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
               var12 = j(704112821341855L, 0L);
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
               var23 = j(704112821341855L, 0L);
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
               var23 = j(704112821341855L, 0L);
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
         if (var8 != 250 && var8 != 'Z' && var8 != 'U' && var8 != 'O') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 227) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/EventQuit" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
