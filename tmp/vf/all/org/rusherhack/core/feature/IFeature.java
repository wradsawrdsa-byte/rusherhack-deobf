package org.rusherhack.core.feature;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.local.LocalAccess;

public interface IFeature extends INamed, IReferenceable {
   long ab = C_D10D50.a(541716634870927363L, 6875038634894795327L, MethodHandles.lookup().lookupClass()).a(72682965568839L);
   Object[] pb = new Object[11];
   String[] qb = new String[11];

   default boolean reset() {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   default String getReferenceKey() {
      long var1 = ab ^ 137154662165070L;
      long var10001 = -8302621164809576875L;
      String var10000 = this.getName();
      long var10002 = -8303365481896187073L;
      String var4 = C_1F2043.ӭ("8");
      long var10003 = -8302413856081441198L;
      String var6 = "\u001d";
      var10003 = -8303285541564198570L;
      var10000 = var10000.replace(var4, var6);
      var10001 = -8302561570268456105L;
      return var10000.toLowerCase();
   }

   String getDescription();

   static {
      e();
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (qb[var4] != null) {
         return var4;
      } else {
         Object var5 = pb[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 22;
               case 2 -> 24;
               case 3 -> 2;
               case 4 -> 56;
               case 5 -> 35;
               case 6 -> 0;
               case 7 -> 31;
               case 8 -> 11;
               case 9 -> 53;
               case 10 -> 20;
               case 11 -> 59;
               case 12 -> 39;
               case 13 -> 34;
               case 14 -> 44;
               case 15 -> 41;
               case 16 -> 37;
               case 17 -> 48;
               case 18 -> 45;
               case 19 -> 52;
               case 20 -> 25;
               case 21 -> 29;
               case 22 -> 12;
               case 23 -> 14;
               case 24 -> 4;
               case 25 -> 43;
               case 26 -> 42;
               case 27 -> 46;
               case 28 -> 18;
               case 29 -> 47;
               case 30 -> 1;
               case 31 -> 13;
               case 32 -> 60;
               case 33 -> 21;
               case 34 -> 19;
               case 35 -> 57;
               case 36 -> 16;
               case 37 -> 38;
               case 38 -> 7;
               case 39 -> 62;
               case 40 -> 30;
               case 41 -> 58;
               case 42 -> 49;
               case 43 -> 5;
               case 44 -> 33;
               case 45 -> 36;
               case 46 -> 15;
               case 47 -> 27;
               case 48 -> 17;
               case 49 -> 3;
               case 50 -> 32;
               case 51 -> 6;
               case 52 -> 51;
               case 53 -> 23;
               case 54 -> 26;
               case 55 -> 55;
               case 56 -> 9;
               case 57 -> 28;
               case 58 -> 61;
               case 59 -> 63;
               case 60 -> 10;
               case 61 -> 54;
               case 62 -> 40;
               default -> 8;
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

            qb[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      pb[0] = "\r} \f3g\u0011g\"P)s\u0001diA-{\u0007a3\f(\u007f\u0012ciP$|\u0006j5\fŘ";
      pb[1] = "\bFbw|f\u0003Is8\u0001~\u0010Nzq";
      pb[2] = "2@\u00077\u001by.Z\u0005k\u0001m>YNz\u0006~8\u001c\tw\u001di/T\u0001z\f\u007fs{.x\u0004i9";
      pb[3] = "\u0006}F!B\u0004\rrWn/\u0000\rnc%\u001d\u001d\trS%";
      pb[4] = "\u0006?S9\u0005 \u001a%Qe\u001f4\n&\u001at\u001b<\f#@9\u0016%\u0000cRr\u0016!\u001c?Q9\u0014:\u0004 Uy\u0013{\b?S92;\n%Uy\u0003\u0007\f+Qe\u0012;\n(";
      pb[5] = "d\u0010\u0004''Yo\u001f\u0015hFWd\u0014\u00112";
      pb[6] = "a\u001aR\u0015xY)\u0013\u0005\u001b\u001d\u001f5SX\u0016v\bX\u0011U\u0018%\u001c*[AA\"ebB[Gd\u0017(V\u0002@\u001d\\iEV\u001a!\u0014`\u0012X\u007f";
      pb[7] = "^z/_/)C1m4ӵK\u0007rz^uwO{-P\u0010r\u000f-~Q,:\u0006zp4";
      pb[8] = "-+)'nRe\"~)\u000b\u0012s^ 2f\u0014_s< \u000bW%t-(7\u001f,##M";
      pb[9] = "M@[g$\u0010\u0019\u0002\n\u007f\u001b\u0019\u0019G\"o~\u001bt\u0002Uhq\u0013HJ\\?\u007fv";
      pb[10] = "1Y\u0004\u000eRD2\t\u0003LbX\n]RY\b\u00116\u0015[\u000e\u0006t3U\r]\u0007H{\\ZSb";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = pb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(qb[var4]);
            pb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = pb[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = qb[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               pb[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     pb[var4] = var13;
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
               var12 = r(370778645713230L, 0L);
            }
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = pb[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = qb[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = i(var23, var10, var15, var13, var14);
            if (var26 != null) {
               pb[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(370778645713230L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = j(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     pb[var4] = var19;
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
               var23 = r(370778645713230L, 0L);
            }
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 'e' && var8 != 236 && var8 != 196) {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/feature/IFeature" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
