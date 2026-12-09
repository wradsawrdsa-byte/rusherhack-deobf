package org.rusherhack.client.api.events.network;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class EventPacket extends EventCancellable {
   private final class_2596<?> i;
   private static String į;
   private static final long a = C_D10D50.a(-652329574166887960L, 8791849853814592285L, MethodHandles.lookup().lookupClass()).a(36441780514563L);
   private static final Object[] b = new Object[15];
   private static final String[] e = new String[15];

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 121008179358979L;
      long var10000 = 6543643860194188814L;
      return Stage.PRE;
   }

   public class_2596<?> getPacket() {
      long var1 = a ^ 58681126962032L;
      long var10001 = -5423268035806521792L;
      return this.i;
   }

   public EventPacket(class_2596<?> var1) {
      long var2 = a ^ 63196870237825L;
      long var8 = -6247223348240505035L;
      î();
      super();
      this.i = var1;

      try {
         var8 = -6247442387315243929L;
         if (!Setting.ϓ()) {
            long var10 = -6247508258796234938L;
            Ь("lKWkm");
         }
      } catch (class_151 var5) {
         long var10001 = -6247613297584017562L;
         throw a(var5);
      }
   }

   public static void Ь(String var0) {
      į = var0;
   }

   public static String î() {
      return į;
   }

   static {
      long var0 = a ^ 48577881728484L;
      c();
      long var10000 = -7914950852467811248L;
      if (î() == null) {
         long var10001 = -7914670614051050461L;
         Ь("PS9cRb");
      }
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
               case 0 -> 47;
               case 1 -> 63;
               case 2 -> 9;
               case 3 -> 50;
               case 4 -> 34;
               case 5 -> 52;
               case 6 -> 56;
               case 7 -> 30;
               case 8 -> 23;
               case 9 -> 5;
               case 10 -> 46;
               case 11 -> 27;
               case 12 -> 22;
               case 13 -> 37;
               case 14 -> 54;
               case 15 -> 0;
               case 16 -> 48;
               case 17 -> 39;
               case 18 -> 4;
               case 19 -> 58;
               case 20 -> 16;
               case 21 -> 42;
               case 22 -> 49;
               case 23 -> 55;
               case 24 -> 43;
               case 25 -> 31;
               case 26 -> 29;
               case 27 -> 11;
               case 28 -> 26;
               case 29 -> 53;
               case 30 -> 3;
               case 31 -> 59;
               case 32 -> 51;
               case 33 -> 13;
               case 34 -> 1;
               case 35 -> 15;
               case 36 -> 25;
               case 37 -> 12;
               case 38 -> 17;
               case 39 -> 45;
               case 40 -> 62;
               case 41 -> 61;
               case 42 -> 36;
               case 43 -> 33;
               case 44 -> 60;
               case 45 -> 6;
               case 46 -> 21;
               case 47 -> 20;
               case 48 -> 44;
               case 49 -> 41;
               case 50 -> 14;
               case 51 -> 24;
               case 52 -> 32;
               case 53 -> 8;
               case 54 -> 35;
               case 55 -> 19;
               case 56 -> 10;
               case 57 -> 18;
               case 58 -> 7;
               case 59 -> 28;
               case 60 -> 40;
               case 61 -> 38;
               case 62 -> 57;
               default -> 2;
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
      b[0] = "'\bS\u001bQ,;\u0012QGK8+\u0011\u001aVL+-TQCF7<TGAB>-TgAB>-";
      b[1] = "v\u0019@d-\fj\u0003B87\u0018z\u0000\t)3\u0010|\u0005Sd>\tpEB<:\u0017m\u0018\t$:\rn\u0004U!q<o\u000eI>\u000f\u0018z\u0000B>";
      b[2] = "v 2F?\u000e}/#\tB\u0016n(*@";
      b[3] = void.class;
      e[3] = "java/lang/Void";
      b[4] = "~Dw<y\u0012b^u`c\u0006r]>qd\u0015t\u0018cw\u007f\u0013xXw<X\u0002eBy|l";
      b[5] = boolean.class;
      e[5] = "java/lang/Boolean";
      b[6] = "ij@2\u001b5ijWn\u0017:s!Wp\u0017/tP\u0005)G";
      b[7] = "7\u0000L)H\u000b7\u0000[uD\u0004-K[kD\u0011*:\n2\u001cT";
      b[8] = ";\u0006o\u001e,?0\t~QM1;\u0002z\u000b";
      b[9] = "B\u0013@.\u0017$\u0015\u0003\u0007jj®{@E:\u0005t\u0007\nD5\u0004H";
      b[10] = "9$@q1\u0019n4\u00075L\u0014\u0000pL~|\u001cz/\u0018lp";
      b[11] = "^\u0016S3AO\u0000M\u0019P!y-(UnA@XD\u000b5\u000b";
      b[12] = "\u000eox\u0006\u0004jY\u007f?Byo7:&\u001aAf\u0007<.\u0005\t\u0006\u000be'@\u00196\rm8\by";
      b[13] = ">\u0012\u0005@7+i\u0002B\u0004Jѣ\u0007A\u0000T%{{\u000b\u0001[$G=\u001cQ_-}c\u0003I\u0001J";
      b[14] = "qBV+1\u0013r\fArQϴK\u000f\t)kK!H\u0001(j/";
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
               var12 = j(562956010756226L, 0L);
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
               var23 = j(562956010756226L, 0L);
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
               var23 = j(562956010756226L, 0L);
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
         if (var8 != 163 && var8 != 'F' && var8 != 194 && var8 != 'v') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/network/EventPacket" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
