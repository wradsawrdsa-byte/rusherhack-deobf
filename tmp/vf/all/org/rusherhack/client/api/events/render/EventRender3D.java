package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1937;
import net.minecraft.class_4587;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class EventRender3D extends EventRender {
   private final IRenderer3D ց;
   private final class_4587 Ǡ;
   private static int[] ʮ;
   private static final long b = C_D10D50.a(5197010690765948512L, -3075635147407001731L, MethodHandles.lookup().lookupClass()).a(10505260501047L);
   private static final Object[] g = new Object[16];
   private static final String[] i = new String[16];

   public EventRender3D(IRenderer3D var1, class_4587 var2, float var3) {
      super(var3);
      this.ց = var1;
      this.Ǡ = var2;
   }

   public IRenderer3D getRenderer() {
      long var1 = b ^ 41291332299072L;
      long var10001 = 1599217280888792797L;
      return this.ց;
   }

   public class_1937 getLevel() {
      long var1 = b ^ 106117635340668L;
      long var10000 = -4175811916253825872L;
      long var10001 = -4175539159541902514L;
      return Globals.mc.field_1687;
   }

   public class_4587 getMatrixStack() {
      long var1 = b ^ 14938039465438L;
      long var10001 = -8453613596569256549L;
      return this.Ǡ;
   }

   public static void Ư(int[] var0) {
      ʮ = var0;
   }

   public static int[] Ӄ() {
      return ʮ;
   }

   static {
      long var0 = b ^ 105819899471937L;
      c();
      long var10000 = 1671211420858351108L;
      if (Ӄ() != null) {
         c<"ú">(new int[2], 1671128693411840756L, var0);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 26;
               case 1 -> 24;
               case 2 -> 12;
               case 3 -> 29;
               case 4 -> 58;
               case 5 -> 0;
               case 6 -> 27;
               case 7 -> 4;
               case 8 -> 19;
               case 9 -> 61;
               case 10 -> 39;
               case 11 -> 6;
               case 12 -> 35;
               case 13 -> 1;
               case 14 -> 33;
               case 15 -> 17;
               case 16 -> 23;
               case 17 -> 41;
               case 18 -> 42;
               case 19 -> 46;
               case 20 -> 13;
               case 21 -> 22;
               case 22 -> 45;
               case 23 -> 3;
               case 24 -> 53;
               case 25 -> 52;
               case 26 -> 63;
               case 27 -> 47;
               case 28 -> 18;
               case 29 -> 25;
               case 30 -> 38;
               case 31 -> 56;
               case 32 -> 15;
               case 33 -> 32;
               case 34 -> 54;
               case 35 -> 37;
               case 36 -> 30;
               case 37 -> 57;
               case 38 -> 62;
               case 39 -> 31;
               case 40 -> 2;
               case 41 -> 16;
               case 42 -> 9;
               case 43 -> 48;
               case 44 -> 11;
               case 45 -> 49;
               case 46 -> 5;
               case 47 -> 50;
               case 48 -> 28;
               case 49 -> 10;
               case 50 -> 21;
               case 51 -> 43;
               case 52 -> 55;
               case 53 -> 36;
               case 54 -> 59;
               case 55 -> 40;
               case 56 -> 20;
               case 57 -> 51;
               case 58 -> 14;
               case 59 -> 34;
               case 60 -> 44;
               case 61 -> 60;
               case 62 -> 8;
               default -> 7;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      g[0] = "e&.y'\u0004y<,%=\u0010i?g49\u0018o:=y4\u0001cz,!0\u001f~'g%0\u001fn1;y\u0010\u0007o:=\u00050\u001fn1;d\u0011";
      g[1] = "6g";
      g[2] = "\\h";
      g[3] = void.class;
      i[3] = "java/lang/Void";
      g[4] = "9\u0017\u000b~8d%\r\t\"\"p5\u000eB3&x3\u000b\u0018~+a?K\u001e5$u3\u0017B\u0019\u0018t8\u0001\t\"/ce!";
      g[5] = "lUC,>5lUTp2:v\u001eTn2/qo\u00037kk";
      g[6] = "#\u001b\u00145E\u0014#\u001b\u0003iI\u001b9P\u0003wI\u000e>!S*\u0018";
      g[7] = "\u00077I\u001f\u0005U\u00077^C\tZ\u001d|^]\tO\u001a\r\u000b\u0002P";
      g[8] = "$#Ko^|89I3Dh(:\u0002\"@`.?XoMy\"\u007fk-Ck*=_";
      g[9] = "JFseR-AIb*3#JBfp";
      g[10] = "3^\u0007+DZc_U\u0011֮4gQD`^I1\u001c\\j";
      g[11] = "\u000b\tAZ\u0007uT\fVXfcV\u0001LM14\t\\\u0017!ZpP\u0000\u0019H\t5\r\u0003";
      g[12] = "\u0001E!hTEQDsRӼ+W\u001afbYLQK`m7";
      g[13] = "=s:D\u0018hmrh~ǜ\u0006k,}N\u0015am}{A{<c5z\u0017\u0015ek2w~";
      g[14] = "s@2x\u0007R#A`Bƌ< Cs\"\u001d\\`\u0016\u007f-";
      g[15] = "ZULa?U\u000eV\faVU\f3\td?K\u0006KVa(I";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = j(640246577058538L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(640246577058538L, 0L);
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
                     g[var4] = var19;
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
               var23 = j(640246577058538L, 0L);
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
         if (var8 != 198 && var8 != 'K' && var8 != 'O' && var8 != 164) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 250) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/render/EventRender3D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
