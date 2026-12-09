package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_332;
import net.minecraft.class_5481;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_4A7B47 extends EventCancellable {
   private final class_7590 ҙ;
   private final class_332 л;
   private final int ǝ;
   private final class_5481 Њ;
   private final class_12233 ƀ;
   private final int ĝ;
   private final int ͽ;
   private static final long a = C_D10D50.a(1940255265506892980L, 9042317933660568973L, MethodHandles.lookup().lookupClass()).a(260748253368565L);
   private static final Object[] b = new Object[25];
   private static final String[] e = new String[25];

   public class_12233 ĳ() {
      long var1 = a ^ 96676416815797L;
      long var10001 = 2096448497649642005L;
      return this.ƀ;
   }

   public class_332 ɹ() {
      long var1 = a ^ 33393532705636L;
      long var10001 = 344762905760088061L;
      return this.л;
   }

   public int ɳ() {
      long var1 = a ^ 29373827713955L;
      long var10001 = -7778249119106024148L;
      return this.ǝ;
   }

   public int Ũ() {
      long var1 = a ^ 117055460955949L;
      long var10001 = -3998665597098031724L;
      return this.ĝ;
   }

   public C_4A7B47(class_12233 var1, class_332 var2, class_5481 var3, class_7590 var4, int var5, int var6, int var7) {
      long var8 = a ^ 17229774753654L;
      long var14 = 1213777170984228169L;
      C_A63281.Ü();
      super();
      this.ƀ = var1;
      this.л = var2;
      this.Њ = var3;
      this.ҙ = var4;
      this.ǝ = var5;
      this.ͽ = var6;
      this.ĝ = var7;

      try {
         var14 = 1215306518924561665L;
         if (Setting.ԉ()) {
            c<"s">(new String[4], 1215377299974274577L, var8);
         }
      } catch (class_151 var11) {
         long var10001 = 1214803838741929652L;
         throw a(var11);
      }
   }

   public int Ѿ() {
      long var1 = a ^ 86629988598116L;
      long var10001 = 2218120509639152109L;
      return this.ͽ;
   }

   public class_5481 ˢ() {
      long var1 = a ^ 48312710292629L;
      long var10001 = -344356249003584671L;
      return this.Њ;
   }

   public class_7590 Ĩ() {
      long var1 = a ^ 20494646195131L;
      long var10001 = -6046268956204132037L;
      return this.ҙ;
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
               case 0 -> 15;
               case 1 -> 59;
               case 2 -> 32;
               case 3 -> 31;
               case 4 -> 9;
               case 5 -> 44;
               case 6 -> 62;
               case 7 -> 4;
               case 8 -> 54;
               case 9 -> 40;
               case 10 -> 17;
               case 11 -> 38;
               case 12 -> 58;
               case 13 -> 60;
               case 14 -> 49;
               case 15 -> 42;
               case 16 -> 6;
               case 17 -> 14;
               case 18 -> 50;
               case 19 -> 26;
               case 20 -> 29;
               case 21 -> 20;
               case 22 -> 22;
               case 23 -> 2;
               case 24 -> 56;
               case 25 -> 19;
               case 26 -> 8;
               case 27 -> 18;
               case 28 -> 43;
               case 29 -> 48;
               case 30 -> 27;
               case 31 -> 24;
               case 32 -> 0;
               case 33 -> 61;
               case 34 -> 21;
               case 35 -> 37;
               case 36 -> 13;
               case 37 -> 47;
               case 38 -> 12;
               case 39 -> 23;
               case 40 -> 55;
               case 41 -> 28;
               case 42 -> 25;
               case 43 -> 46;
               case 44 -> 1;
               case 45 -> 33;
               case 46 -> 53;
               case 47 -> 5;
               case 48 -> 35;
               case 49 -> 57;
               case 50 -> 3;
               case 51 -> 36;
               case 52 -> 39;
               case 53 -> 30;
               case 54 -> 51;
               case 55 -> 11;
               case 56 -> 45;
               case 57 -> 16;
               case 58 -> 52;
               case 59 -> 41;
               case 60 -> 10;
               case 61 -> 7;
               case 62 -> 34;
               default -> 63;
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
      b[0] = "J+k\bL9V1iTV-F2\"ER%@7x\bW!U5\"CH)K-\u007f\bY-H<\"T[\"A<~\b͏";
      b[1] = "\u001eY2):8\u001eY%u67\u0004\u0012%k6\"\u0003cu7du\u0013P't$\u000eG\t\u007f7";
      b[2] = "].Lhj.A4N4p:Q7\u0005%w)WrX#l/[2LhK>F(B(\u007f";
      b[3] = boolean.class;
      e[3] = "java/lang/Boolean";
      b[4] = "\u00026t%V$\u001e,vyL0\u000e/=hH8\b*g%M<\u001d(=nR4\u00030`%C0\u0000!=yA?\t!a%ɒ";
      b[5] = "XF'\u0013\u0018/-f,\u001c\t`P~?\u001b\u0000)8";
      b[6] = void.class;
      e[6] = "java/lang/Void";
      b[7] = "#\u0007\"1*+#\u00075m&$9L5s&1>=g*v";
      b[8] = "\u0014cH\u0012IMaCC\u001dX\u0002\u001c[P\u001aQKt";
      b[9] = int.class;
      e[9] = "java/lang/Integer";
      b[10] = "56eQ\u001e\u000e56r\r\u0012\u0001/}r\u0013\u0012\u0014(\f$KKV";
      b[11] = "G\u0013)\u0017\u0001xG\u0013>K\rw]X>U\rbZ)n\n^";
      b[12] = "W1M+MyW1ZwAvMzZiAcJ\u000b\n6\u00184Z8XvSO\bf\u000b6\u0013";
      b[13] = "\n\u0011\u0000Aba\u0001\u001e\u0011\u000e\u0003o\n\u0015\u0015T";
      b[14] = "+?d#O q0$$*Տ\u0012jyoT?tat4EN";
      b[15] = "iK3f\u0010jo\u000f84!δS\br%Dv8\ttf^\u0013oMy;O#*E75!";
      b[16] = "2DrBsv/\u000f3>ͨ\u0010c\u0016>\u000fg-;\u00102B";
      b[17] = "\u0018\b14\u0002L\u0005CpHӽ*\fYav\b\u001b\u0013K?";
      b[18] = "\u0004q\u007f,\u0013\u0002\u0019:>PŨdU#3a\u0007Y\r%?,";
      b[19] = "T\u0000\u001c75`IK]KѨ\u0006\u000b\u0000\u0011':~\u0003C_-";
      b[20] = "dy0qq\u0002y2q\rǊd5+|<eYm-pq";
      b[21] = "\r\u0015;q\u0006\u0014\u0010^z\rǠrRA6h\u0012\u000fRVd7";
      b[22] = "P\"\u0011|IUMiP\u0000Х3\u0001bB\u007f\u0018YYvY~";
      b[23] = "QmbZ\u0013-L&#&\u0014K\u0003<(\u0019\u001dqPm+I}v^'lFG%\u000f$<&";
      b[24] = "V;;\u0012c\u0017P\u007f0@RºlxzQ7\u000b\u0007y|\u0012-n";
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
               var12 = j(918330303686931L, 0L);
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
               var23 = j(918330303686931L, 0L);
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
               var23 = j(918330303686931L, 0L);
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
         if (var8 != 217 && var8 != 205 && var8 != 246 && var8 != 'I') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/C_4A7B47" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
