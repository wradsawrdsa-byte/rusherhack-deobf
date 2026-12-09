package org.rusherhack.mixin.util;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11768;
import net.minecraft.class_151;
import net.minecraft.class_2583;
import net.minecraft.class_379;
import net.minecraft.class_11767.class_12238;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ControlCharacterGlyph implements class_11768 {
   private final class_379 ũ;
   public static final ControlCharacterGlyph INSTANCE = new ControlCharacterGlyph(9.0F);
   private static final long a = C_D10D50.a(4767546552114025345L, -4974328755213431159L, MethodHandles.lookup().lookupClass()).a(201042914244254L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public class_12238 method_73399(float var1, float var2, int var3, int var4, class_2583 var5, float var6, float var7) {
      long var8 = a ^ 47966460605757L;
      class_2583 var12 = var5;
      long var16 = 5645804886603787385L;
      int var17 = Mixin_FD8F4E.Մ();
      long var10002 = 5645521196967722015L;
      class_379 var10001 = this.ũ;
      long var10003 = 5645326764104284613L;
      boolean var21 = var5.method_10984();
      var10003 = 5645344670238007804L;
      float var13 = var10001.method_16798(var21);
      int var10 = var17;

      try {
         Mixin_FD8F4E var18 = new Mixin_FD8F4E(var1, var2, var13, var12);
         long var20 = 5647313087174101738L;
         if (!Setting.ϓ()) {
            var10++;
            var10002 = 5647437593442531998L;
            Mixin_FD8F4E.ȷ(var10);
         }

         return var18;
      } catch (class_151 var11) {
         long var19 = 5645413334301004979L;
         throw a(var11);
      }
   }

   public class_379 method_73398() {
      long var1 = a ^ 89860960713685L;
      long var10001 = 4661385612065960695L;
      return this.ũ;
   }

   static {
      a();
   }

   private ControlCharacterGlyph(float var1) {
      long var2 = a ^ 118725802196971L;
      super();
      long var10002 = -4284781615868924516L;
      this.ũ = class_379.method_73329(var1);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 39;
               case 2 -> 57;
               case 3 -> 53;
               case 4 -> 54;
               case 5 -> 0;
               case 6 -> 17;
               case 7 -> 63;
               case 8 -> 60;
               case 9 -> 36;
               case 10 -> 42;
               case 11 -> 48;
               case 12 -> 24;
               case 13 -> 25;
               case 14 -> 9;
               case 15 -> 49;
               case 16 -> 51;
               case 17 -> 50;
               case 18 -> 55;
               case 19 -> 15;
               case 20 -> 2;
               case 21 -> 12;
               case 22 -> 38;
               case 23 -> 1;
               case 24 -> 11;
               case 25 -> 56;
               case 26 -> 16;
               case 27 -> 34;
               case 28 -> 62;
               case 29 -> 23;
               case 30 -> 33;
               case 31 -> 28;
               case 32 -> 21;
               case 33 -> 8;
               case 34 -> 32;
               case 35 -> 5;
               case 36 -> 3;
               case 37 -> 45;
               case 38 -> 44;
               case 39 -> 59;
               case 40 -> 46;
               case 41 -> 14;
               case 42 -> 43;
               case 43 -> 29;
               case 44 -> 52;
               case 45 -> 6;
               case 46 -> 41;
               case 47 -> 26;
               case 48 -> 35;
               case 49 -> 22;
               case 50 -> 4;
               case 51 -> 27;
               case 52 -> 30;
               case 53 -> 10;
               case 54 -> 31;
               case 55 -> 40;
               case 56 -> 20;
               case 57 -> 19;
               case 58 -> 47;
               case 59 -> 58;
               case 60 -> 7;
               case 61 -> 61;
               case 62 -> 37;
               default -> 13;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "XbHN42Xb_\u00128=B)_\f8(EX\u000eUah";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "C6E-\bw_,Gq\u0012cO/\f`\u0015pIjQf\u000evE*E-)gX0Km\u001d";
      b[3] = "!.T\u0011WP=4VMMD-7\u001dRL]'2\u001dJQL\"rȬ";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "\u001175 8\u0000\u00117\"|4\u000f\u000b|\"b4\u001a\f\rr9l";
      b[6] = float.class;
      c[6] = "java/lang/Float";
      b[7] = "p8 h\u007fTl\"\"4e@|!i+dYv$i3yHsd\u0004)cUm%+\u0005e@m+$2hSX&>6e";
      b[8] = "v-R\r\u001aBv-EQ\u0016MlfEO\u0016Xk\u0017\u0017\u0016F";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "QM\u0006\u000b\u0012YZB\u0017DsWQI\u0013\u001e";
      b[11] = "=f>4v\u0015gyo7\u000fԡ\u0007>j&n\u000fc??5am";
      b[12] = "\fqF:\n\u0012\nw\rB^\u0007\u0011|\u0010.lSU-G~;SV|\n>B\n\u0001`\bB";
      b[13] = "+-\u0005H-]b5\n\u0010UH}4\u0017\u00159z)vHCe-)s\u0017\u000f)Tp$\u000b\rU\u0011s'\u001a\u001be\u0016u9Nr";
      b[14] = "pu4pAV4`p$:\u0004M$,uZ\u00143u!tJmpzu/C\u0013!wt?:";
      b[15] = "1NQ0.\u000eu[\u0015dUŔ\f\u0019O}oM|PWr7";
      b[16] = "+x)@Q\u0018b`&\u0018)\r}a;\u001dE?/&`@\u0018h,~4\u0017@X+x*C)Suoa\u0002Y\u001am`9z";
      b[17] = "a\t9\u0003}^$Os\u0000\u000fϼXNr\u0006r[!\u0017%\u001ap'";
      b[18] = "NJ&\u0012Jg\u0014Uw\u00113Ƞt\u0012r\u0000R}\u0010\u0013'\u0013]\u001fJTg\u000fT|M@!\r3";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(755109233552594L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(755109233552594L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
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
               var23 = b(755109233552594L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 'm' && var8 != 'e' && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/mixin/util/ControlCharacterGlyph" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
