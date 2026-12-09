package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface IRenderer2D extends IScissorable {
   long a = C_D10D50.a(3547816986019946142L, -8698217494313071257L, MethodHandles.lookup().lookupClass()).a(184144981264698L);
   Object[] f = new Object[14];
   String[] g = new String[14];

   boolean isBuilding();

   default void drawOutlinedRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      long var12 = a ^ 87724057219724L;
      long var10008 = 6105971364461442448L;
      this.drawRectangle(var1, var3, var5, var7, var9, var10, var11);
   }

   void begin(class_332 var1, IFontRenderer var2);

   default void drawRectangleOutline(double var1, double var3, double var5, double var7, float var9, int var10) {
      long var11 = a ^ 37807142223433L;
      int var10006 = 3 >> 2;
      boolean var10008 = true;
      long var15 = -5153902272318367403L;
      this.drawRectangle(var1, var3, var5, var7, var9, var10006, var10);
   }

   default void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, double var10) {
      long var12 = a ^ 36776669606806L;
      b<"p">(this, var1, var2, var4, var6, var8, 1.0F, var10, 8477366803628451262L, var12);
   }

   default void drawCircleOutline(double var1, double var3, double var5, float var7, int var8) {
      long var9 = a ^ 16990408340668L;
      int var10005 = 5 >> 3;
      boolean var10007 = true;
      long var13 = 8253986342702863531L;
      this.drawCircle(var1, var3, var5, var7, var10005, var8);
   }

   default void drawRectangle(double var1, double var3, double var5, double var7, int var9) {
      long var10 = a ^ 109854670638616L;
      int var10007 = 3 & 4;
      boolean var10009 = true;
      long var10008 = 5199661662788151556L;
      this.drawRectangle(var1, var3, var5, var7, 0.0F, var9, var10007);
   }

   default void drawCircle(double var1, double var3, double var5, int var7) {
      long var8 = a ^ 30182429105433L;
      int var10006 = 2 & 5;
      boolean var10008 = true;
      long var10007 = -7266249206081438450L;
      this.drawCircle(var1, var3, var5, 0.0F, var7, var10006);
   }

   default void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, int var11) {
      long var12 = a ^ 57887836795777L;
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      long var10009 = 8480410824721850072L;
      this.drawRoundedRectangle(var1, var3, var5, var7, var9, 0.0F, var11, var10008);
   }

   void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

   void begin(Matrix3x2fStack var1);

   void drawLine(double var1, double var3, double var5, double var7, float var9, int var10);

   IFontRenderer getFontRenderer();

   void flushQueue();

   default void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8) {
      long var10 = a ^ 75735073946383L;
      b<"p">(this, var1, var2, var4, var6, var8, 0.0, 9024770415609719946L, var10);
   }

   default void drawOutlinedCircle(double var1, double var3, double var5, float var7, int var8, int var9) {
      long var10 = a ^ 105232560456195L;
      long var10007 = 302686885486567956L;
      this.drawCircle(var1, var3, var5, var7, var8, var9);
   }

   void begin(Matrix3x2fStack var1, IFontRenderer var2);

   default void drawTriangleOutline(double var1, double var3, double var5, double var7, float var9, int var10) {
      long var11 = a ^ 55557633433708L;
      int var10006 = 5 >> 3;
      boolean var10008 = true;
      long var15 = -1847374139402901537L;
      this.drawTriangle(var1, var3, var5, var7, var9, var10006, var10);
   }

   void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11);

   default void drawEllipse(double var1, double var3, double var5, double var7, int var9) {
      long var10 = a ^ 109247335349391L;
      int var10007 = 5 >> 3;
      boolean var10009 = true;
      long var10008 = 4233116835486414252L;
      this.drawEllipse(var1, var3, var5, var7, 0.0F, var9, var10007);
   }

   void drawTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

   void begin(class_332 var1);

   void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

   void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14);

   default void drawTriangle(double var1, double var3, double var5, double var7, int var9) {
      long var10 = a ^ 138962567936862L;
      int var10007 = 3 & 4;
      boolean var10009 = true;
      long var10008 = 4426620512832814317L;
      this.drawTriangle(var1, var3, var5, var7, 0.0F, var9, var10007);
   }

   default void drawOutlinedTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      long var12 = a ^ 54808768250293L;
      long var10008 = 542064028387460614L;
      this.drawTriangle(var1, var3, var5, var7, var9, var10, var11);
   }

   void end();

   default void drawCircle(double var1, double var3, double var5, float var7, int var8, int var9) {
      long var10 = a ^ 139892762869785L;
      long var10008 = -8779467092051556038L;
      this.drawEllipse(var1, var3, var5, var5, var7, var8, var9);
   }

   void queue(Runnable var1);

   void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13);

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 12;
               case 1 -> 10;
               case 2 -> 21;
               case 3 -> 26;
               case 4 -> 33;
               case 5 -> 31;
               case 6 -> 5;
               case 7 -> 45;
               case 8 -> 57;
               case 9 -> 24;
               case 10 -> 34;
               case 11 -> 50;
               case 12 -> 30;
               case 13 -> 46;
               case 14 -> 25;
               case 15 -> 49;
               case 16 -> 4;
               case 17 -> 20;
               case 18 -> 3;
               case 19 -> 37;
               case 20 -> 63;
               case 21 -> 58;
               case 22 -> 53;
               case 23 -> 23;
               case 24 -> 8;
               case 25 -> 56;
               case 26 -> 39;
               case 27 -> 47;
               case 28 -> 6;
               case 29 -> 59;
               case 30 -> 44;
               case 31 -> 43;
               case 32 -> 17;
               case 33 -> 19;
               case 34 -> 42;
               case 35 -> 29;
               case 36 -> 11;
               case 37 -> 48;
               case 38 -> 16;
               case 39 -> 28;
               case 40 -> 51;
               case 41 -> 36;
               case 42 -> 14;
               case 43 -> 52;
               case 44 -> 40;
               case 45 -> 13;
               case 46 -> 62;
               case 47 -> 35;
               case 48 -> 32;
               case 49 -> 2;
               case 50 -> 41;
               case 51 -> 9;
               case 52 -> 15;
               case 53 -> 1;
               case 54 -> 61;
               case 55 -> 7;
               case 56 -> 54;
               case 57 -> 22;
               case 58 -> 27;
               case 59 -> 18;
               case 60 -> 60;
               case 61 -> 38;
               case 62 -> 55;
               default -> 0;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "\u0006R;D\r\n\u001aH9\u0018\u0017\u001e\nKr\t\u0013\u0016\fN(D\u001e\u000f\u0000\u000e.\u000f\u0011\u001b\fRr#-\u001a\u0007D9\u0018\u001a\r[d";
      f[1] = double.class;
      g[1] = "java/lang/Double";
      f[2] = float.class;
      g[2] = "java/lang/Float";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "co\u0002gdh\u007fu\u0000;~|ovK*ztis\u0011gwme3\u0017,xyioK.d||u\f*8TKo\u00049~to";
      f[6] = "dq\u001d<gHo~\fs\u0006Fdu\b)";
      f[7] = "c_\u0012e1\rf\u001f\u0007\u0019a\r`\u001e'cd\u000fi\u0000\u0003C`\u001cu\b\u000evi\u001a\tZ\u0011ga\u0016r\u0002\u001aapwr\u0003\u0016tf\u000e5\u001e\u0005\u0019v\u0015w\f\u0003`1\bda\u0013{s\u001ab\u0018Tf`wr\u0003\u0016tf\u000e5\u001e\u0005\u00194\u0017v\u001eQt5\u001e9]hbo\td\n\u0011%r\u001a\tZX$pJ6Q\u0005v=w";
      f[8] = "9$y00\u0005<dlL`\u0005:eN(h\u001e+anLw\u001d-wh50\u0000>\u001ax.r\u00128c?3a\u007f(x}!g\u0006oenLw\u001d-wh50\u0000>\u001a:,s\u0000jw;%<CS g+lA#b90c\u007fi~d,2\u000f+ \u007f#\fDc'~q3O>u3L";
      f[9] = "[7s>po^wfB oXvB#6~Ud\t9.k\\bp~3x1rk<!~H5v/LnSwd)5)Nd\t{,jN0dz%%\r\t3&+u\u000fyqx0z13m%,+Aq3>#\u0015\n94?q*\u0001dfrL";
      f[10] = "\nsMyS\u0017\u000f3X\u0005\u0003\u0017\t2k\u007f\u000e\u0004\u0006\"Sho\u0016\u00023Zn\u0016Q\u001f 7~\r\u0013\r&N9\u0010\u0000`6U{\u0002\u0006\u0019qHho\u0016\u00023Zn\u0016Q\u001f 7<\u000f\u0012\u001ftZ=\u0006]\\M\ra\b\r^=O?\u0013\u0002`wSb\u000fS\u00105\ry\u0000m[}\nxRRP X5o";
      f[11] = "!I\u0006\u0001\u0013a$\t\u0013}Ca\"\b&\u0010Dg\"\u0011\u0013\u0019B\u001b0\u0015\u0002\u0010Dbw\b\u0011}Ty5\u001a\u0017\u0004\u0013d&w\u0007\u001fQv \u000e@\u0002B\u001b0\u0015\u0002\u0010Dbw\b\u0011}\u0016{4\bE\u0010\u0017r{K|GK|+I\f\u0005\u0015g$wF\u0019H{u\u0007\u0004GStKLL@R&tG\u0011\u0012\u001f\u001b";
      f[12] = "f5fz\u0010Kcus\u0006@KetFaQW`fp\\AZpbziH\\\fp~xAZu7ck,JnuqmU\rsf\u001c}NOa`e:S\\\fp~xAZu7ck,JnuqmU\rsf\u001c?LNs2q>E\u00010\u000b&bKQ2{d<P^\f1xaL\u000f|s&zC17;!{\u0011\u000e<fs6,";
      f[13] = "S\u0014\f\u001a\u0014FVT\u0019fDFPU9\u001cADYK\u001d<EWEC\u0010\tLQ9\u0011\u000f\u0018D]BI\u0004\u001eU<BH\b\u000bCE\u0005U\u001bfS^GG\u001d\u001f\u0014CT*\r\u0004VQRSJ\u0019E<BH\b\u000bCE\u0005U\u001bfS^GG\u001d\u001f\u0014CT*MV\u0015A\u0004\u0015F\u000bG\f9";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(463526860715720L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(463526860715720L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(463526860715720L, 0L);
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
         if (var8 != 214 && var8 != 'I' && var8 != 194 && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/render/IRenderer2D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
