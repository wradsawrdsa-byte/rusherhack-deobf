package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_EA0288 extends EventCancellable {
   private final double Ć;
   private final double ě;
   private final class_1297 ľ;
   private static int[] Ǳ;
   private static final long a = C_D10D50.a(5128945146311934277L, -5835990334377440578L, MethodHandles.lookup().lookupClass()).a(228487281442100L);
   private static final Object[] b = new Object[17];
   private static final String[] e = new String[17];

   public class_1297 ҭ() {
      long var1 = a ^ 137608092506073L;
      long var10001 = 7716582460534771630L;
      return this.ľ;
   }

   public double Ȭ() {
      long var1 = a ^ 31621731558270L;
      long var10001 = 2283341320779827811L;
      return this.ě;
   }

   public double Ԡ() {
      long var1 = a ^ 41693114221053L;
      long var10001 = -201644386878219150L;
      return this.Ć;
   }

   public C_EA0288(class_1297 var1, double var2, double var4) {
      long var6 = a ^ 54837006783010L;
      long var12 = -1230388884674109680L;
      ɝ();
      super();
      this.ľ = var1;
      this.ě = var2;
      this.Ć = var4;

      try {
         var12 = -1230110832593485398L;
         if (Setting.ԉ()) {
            c<"Ò">(new int[3], -1230795178881665903L, var6);
         }
      } catch (class_151 var9) {
         long var10001 = -1230537399990871300L;
         throw a(var9);
      }
   }

   public static void X(int[] var0) {
      Ǳ = var0;
   }

   public static int[] ɝ() {
      return Ǳ;
   }

   static {
      long var0 = a ^ 19292116699307L;
      c();
      long var10000 = -836007616736590439L;
      if (ɝ() != null) {
         c<"Ò">(new int[4], -836976725673726440L, var0);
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
               case 0 -> 12;
               case 1 -> 52;
               case 2 -> 23;
               case 3 -> 16;
               case 4 -> 8;
               case 5 -> 25;
               case 6 -> 29;
               case 7 -> 53;
               case 8 -> 43;
               case 9 -> 41;
               case 10 -> 22;
               case 11 -> 40;
               case 12 -> 35;
               case 13 -> 28;
               case 14 -> 46;
               case 15 -> 44;
               case 16 -> 61;
               case 17 -> 4;
               case 18 -> 20;
               case 19 -> 30;
               case 20 -> 2;
               case 21 -> 32;
               case 22 -> 42;
               case 23 -> 48;
               case 24 -> 3;
               case 25 -> 58;
               case 26 -> 7;
               case 27 -> 39;
               case 28 -> 27;
               case 29 -> 13;
               case 30 -> 59;
               case 31 -> 56;
               case 32 -> 1;
               case 33 -> 34;
               case 34 -> 50;
               case 35 -> 49;
               case 36 -> 26;
               case 37 -> 24;
               case 38 -> 47;
               case 39 -> 14;
               case 40 -> 31;
               case 41 -> 17;
               case 42 -> 60;
               case 43 -> 51;
               case 44 -> 11;
               case 45 -> 18;
               case 46 -> 62;
               case 47 -> 19;
               case 48 -> 5;
               case 49 -> 57;
               case 50 -> 37;
               case 51 -> 10;
               case 52 -> 36;
               case 53 -> 54;
               case 54 -> 21;
               case 55 -> 15;
               case 56 -> 33;
               case 57 -> 63;
               case 58 -> 45;
               case 59 -> 38;
               case 60 -> 9;
               case 61 -> 55;
               case 62 -> 0;
               default -> 6;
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
      b[0] = "\u0015>?e\u000e\u000b\t$=9\u0014\u001f\u0019'v(\u0013\f\u001fb+.\b\n\u0013\"?e/\u001b\u000e81%\u001b";
      b[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      b[2] = "#K\u001eRh4?Q\u001c\u000er /RW\u001fv()W\rRs,<UW\u0019l$\"M\nR} !\\WΫ";
      b[3] = "\u001a\u0010";
      b[4] = "5_";
      b[5] = void.class;
      e[5] = "java/lang/Void";
      b[6] = "\u0016}F\\l%\u0016}Q\u0000`*\f6Q\u001e`?\u000bG\u0003G0";
      b[7] = double.class;
      e[7] = "java/lang/Double";
      b[8] = " s\u001f[X\u0016 s\b\u0007T\u0019:8\b\u0019T\f=IZG\fH";
      b[9] = "\n@]r^(\u0001OL=?&\nDHg";
      b[10] = "vsq\nAfw~)pԫ\u00017)w\u0016\u0012g#3jp";
      b[11] = "9j_[T!iuEE+Ī\u00000]NSr`mC\u0011@";
      b[12] = "{Q\u001027^+N\n,H\nB\n\u0002\u007f$\u001f=\fT?rc~]U/4\u001cx\u000b\u0015yH";
      b[13] = "D;Q)z\u0007\u0014$K7\u0005ĩ}`X`<\u0000\u00007Cge";
      b[14] = "e\u0014\n*Pv5\u000b\u00104/Ȟ\\I\u0003)J2:H\u0017#TK";
      b[15] = "5k?\u0015t6et%\u000b\u000bą\f06\\21qg-[k";
      b[16] = "D\n\bZqe\u0014\u0015\u0012D\u000e\b}W\u0001Yk!\u001bV\u0015SuXF\rOV\u007f)\u0016P\u0000@\u000e";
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
               var12 = j(660070885969262L, 0L);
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
               var23 = j(660070885969262L, 0L);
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
               var23 = j(660070885969262L, 0L);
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
         if (var8 != 211 && var8 != 201 && var8 != 'p' && var8 != 'm') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 210) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_EA0288" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
