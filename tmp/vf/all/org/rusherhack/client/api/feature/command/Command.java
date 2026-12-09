package org.rusherhack.client.api.feature.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Command extends AbstractCommand implements Globals {
   private static String Ҁ;
   private static final long a = C_D10D50.a(-7226613917749186563L, -3212448618466868717L, MethodHandles.lookup().lookupClass()).a(253739455262424L);
   private static final Object[] u = new Object[11];
   private static final String[] v = new String[11];

   public Command(String var1, String var2) {
      long var3 = a ^ 49313805786242L;
      long var9 = 4505272184909244186L;
      Ӌ();
      super(var1, var2);

      try {
         var9 = 4505467138316829272L;
         if (Setting.ԉ()) {
            long var11 = 4505072516146604476L;
            ĕ("yCzfH");
         }
      } catch (class_151 var6) {
         long var10001 = 4505109627707584132L;
         throw c(var6);
      }
   }

   public static void ĕ(String var0) {
      Ҁ = var0;
   }

   public static String Ӌ() {
      return Ҁ;
   }

   static {
      long var0 = a ^ 42802534041350L;
      c();
      long var10000 = 2666688547154607262L;
      if (Ӌ() == null) {
         long var10001 = 2666467025605177912L;
         ĕ("cdFVwc");
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 33;
               case 2 -> 21;
               case 3 -> 11;
               case 4 -> 48;
               case 5 -> 31;
               case 6 -> 44;
               case 7 -> 25;
               case 8 -> 19;
               case 9 -> 39;
               case 10 -> 32;
               case 11 -> 45;
               case 12 -> 61;
               case 13 -> 3;
               case 14 -> 37;
               case 15 -> 41;
               case 16 -> 4;
               case 17 -> 43;
               case 18 -> 27;
               case 19 -> 34;
               case 20 -> 13;
               case 21 -> 15;
               case 22 -> 56;
               case 23 -> 6;
               case 24 -> 63;
               case 25 -> 23;
               case 26 -> 49;
               case 27 -> 28;
               case 28 -> 5;
               case 29 -> 60;
               case 30 -> 2;
               case 31 -> 17;
               case 32 -> 62;
               case 33 -> 38;
               case 34 -> 1;
               case 35 -> 22;
               case 36 -> 14;
               case 37 -> 18;
               case 38 -> 9;
               case 39 -> 36;
               case 40 -> 7;
               case 41 -> 8;
               case 42 -> 54;
               case 43 -> 52;
               case 44 -> 46;
               case 45 -> 58;
               case 46 -> 20;
               case 47 -> 53;
               case 48 -> 40;
               case 49 -> 55;
               case 50 -> 42;
               case 51 -> 59;
               case 52 -> 0;
               case 53 -> 30;
               case 54 -> 29;
               case 55 -> 35;
               case 56 -> 10;
               case 57 -> 57;
               case 58 -> 26;
               case 59 -> 12;
               case 60 -> 51;
               case 61 -> 24;
               case 62 -> 50;
               default -> 47;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      u[0] = "'J:F_S;P8\u001aEG+Ss\u000bAO-V)FLV!\u0016;\rLR=J8FNI%U<\u0006I\b\u000bW0\u0005LH,";
      u[1] = "\u000f~x2id\u0004qi}\u0014|\u0017v`4";
      u[2] = void.class;
      v[2] = "java/lang/Void";
      u[3] = "5\u0001L\u000e!4)\u001bNR; 9\u0018\u0005C<3?]XE'53\u001dL\u000e\u0000$.\u0007BN4";
      u[4] = boolean.class;
      v[4] = "java/lang/Boolean";
      u[5] = "&^MM1\u0002&^Z\u0011=\r<\u0015Z\u000f=\u0018;d\bVm";
      u[6] = "b97Z\u001c\u000bi6&\u0015}\u0005b=\"O";
      u[7] = "brr|=E:%m)BԹXtdw+\t>-|k,8";
      u[8] = ">\u0005EP$F3\u000e^?s{9M\u0016M\u007fDzMJ\u0000\u0018@{\u000e^X'\u0003{R\u0013?";
      u[9] = "\u001fe%j#\u0011\u0012n>\u0005Ă,R259$AJ5+\u0005&W\u001f,6?'W\u0019lL";
      u[10] = "U6CyK\\X=X\u0016Ҵa\u0018aS*L\f\u0000fM\u0016";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            u[var4] = var5;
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
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = j(436467108439165L, 0L);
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
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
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
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(436467108439165L, 0L);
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
                     u[var4] = var19;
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
               var23 = j(436467108439165L, 0L);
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
         if (var8 != 186 && var8 != 200 && var8 != 163 && var8 != 162) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/command/Command" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
