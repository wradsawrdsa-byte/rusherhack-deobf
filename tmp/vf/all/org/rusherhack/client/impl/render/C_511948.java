package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_511948() implements class_11244 {
   private final class_8030 ǩ;
   private final class_11231 Ú;
   private final RenderPipeline ʤ;
   private final class_8030 շ;
   private final Consumer<class_4588> ͳ;
   private static final long a = C_D10D50.a(4060939183856204922L, 75395162003985034L, MethodHandles.lookup().lookupClass()).a(38701793839597L);
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public C_511948(RenderPipeline var1, class_11231 var2, class_332 var3, class_8030 var4, Consumer<class_4588> var5) {
      this(var1, var2, ((IMixinGuiGraphics)var3).getScissorStack().method_70863(), var4, var5);
   }

   public C_511948(RenderPipeline var1, class_11231 var2, class_8030 var3, class_8030 var4, Consumer<class_4588> var5) {
      this.ʤ = var1;
      this.Ú = var2;
      this.շ = var3;
      this.ǩ = var4;
      this.ͳ = var5;
   }

   public RenderPipeline comp_4055() {
      long var1 = a ^ 138776002524246L;
      long var10001 = -6248748623568648785L;
      return this.ʤ;
   }

   public void method_70917(class_4588 var1) {
      long var2 = a ^ 121229872045534L;
      long var10001 = 4669999999576301605L;
      long var10002 = 4669694218553455563L;
      this.ͳ.accept(var1);
   }

   public class_8030 comp_4069() {
      long var1 = a ^ 41665217722344L;
      long var10001 = -6126379068677545919L;
      return this.շ;
   }

   public class_8030 comp_4274() {
      long var1 = a ^ 97090134625971L;
      long var10001 = -7808604347722544889L;
      return this.ǩ;
   }

   public Consumer<class_4588> ƍ() {
      long var1 = a ^ 5774508576245L;
      long var10001 = -8006195881262174194L;
      return this.ͳ;
   }

   public class_11231 comp_4056() {
      long var1 = a ^ 50586745854231L;
      long var10001 = -8933201023048555955L;
      return this.Ú;
   }

   static {
      a();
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
               case 0 -> 37;
               case 1 -> 63;
               case 2 -> 57;
               case 3 -> 27;
               case 4 -> 32;
               case 5 -> 40;
               case 6 -> 31;
               case 7 -> 29;
               case 8 -> 20;
               case 9 -> 4;
               case 10 -> 45;
               case 11 -> 41;
               case 12 -> 36;
               case 13 -> 12;
               case 14 -> 56;
               case 15 -> 54;
               case 16 -> 50;
               case 17 -> 44;
               case 18 -> 22;
               case 19 -> 34;
               case 20 -> 13;
               case 21 -> 19;
               case 22 -> 11;
               case 23 -> 47;
               case 24 -> 5;
               case 25 -> 30;
               case 26 -> 16;
               case 27 -> 23;
               case 28 -> 0;
               case 29 -> 43;
               case 30 -> 38;
               case 31 -> 1;
               case 32 -> 26;
               case 33 -> 60;
               case 34 -> 53;
               case 35 -> 10;
               case 36 -> 8;
               case 37 -> 18;
               case 38 -> 33;
               case 39 -> 17;
               case 40 -> 14;
               case 41 -> 51;
               case 42 -> 2;
               case 43 -> 48;
               case 44 -> 6;
               case 45 -> 24;
               case 46 -> 42;
               case 47 -> 46;
               case 48 -> 62;
               case 49 -> 21;
               case 50 -> 15;
               case 51 -> 28;
               case 52 -> 61;
               case 53 -> 7;
               case 54 -> 3;
               case 55 -> 35;
               case 56 -> 55;
               case 57 -> 25;
               case 58 -> 9;
               case 59 -> 59;
               case 60 -> 49;
               case 61 -> 39;
               case 62 -> 52;
               default -> 58;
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
      b[0] = "vN+ghHjT);r\\zWb*vT|R8gsPiPb;\u007fS}Y>gȡ";
      b[1] = "vSi\u001aemvS~Fibl\u0018~Xiwki,\u0005:7)";
      b[2] = "!/zz\u000eL(!y3MA.!m1PGl0~$\u0006O+.rz1F,$r&3J2%{=\rF";
      b[3] = "\buck\u0018a\but7\u0014n\u0012>t)\u0014{\u0015O/uF8";
      b[4] = "Kn-\u0001X6Uf7N\u00106Ol/\t\u0019-\u000fL4\u000e\u00056Lj)";
      b[5] = "5m\"9l(>b3v\r&5i7,";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "382?\u00033xm-ZԖ\u000e9?1(\u00171`c,0";
      b[8] = ")9#'_Qbl<B͎l\"7&9QQsc}y";
      b[9] = "\u0011*\u000fwV\u0013Z\u007f\u0010\u0012ǝ.\u001b-\f`B\u0011Bq\u0011x";
      b[10] = "be\u0002P~,)0\u001d5Æ\u0011k<UGx*hkS^";
      b[11] = "Cy\u001c%\"d\b,\u0003@ˤYJb\u001d'p \tt\r&";
      b[12] = "\u000fmGV%\\^9\u001c\u0016A\b_l@U=a\u000f`\u001cV/\u0003_iAAA]Sa\\Cq\u001cHnS-";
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
               var12 = b(373153674651601L, 0L);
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
               var23 = b(373153674651601L, 0L);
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
               var23 = b(373153674651601L, 0L);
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
         if (var8 != 'D' && var8 != 213 && var8 != 'H' && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_511948" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
