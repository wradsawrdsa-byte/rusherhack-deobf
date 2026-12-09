package org.rusherhack.client.api.ui.panel;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class PanelHandlerBase<T extends ElementBase> extends ElementHandlerBase<T> {
   public final List<T> panels = new ArrayList<>();
   private static final long b = C_D10D50.a(4265221697717089796L, 5019185437763422081L, MethodHandles.lookup().lookupClass()).a(114631223805237L);
   private static final Object[] m = new Object[12];
   private static final String[] p = new String[12];

   public abstract T createPanel(String var1);

   @Override
   public List<T> getElements() {
      long var1 = b ^ 96825733196459L;
      long var10001 = -5764060151490220983L;
      return this.panels;
   }

   public void addPanel(T var1) {
      long var2 = b ^ 63541042239470L;
      long var10001 = 5567733443843723532L;
      long var10002 = 5568536653227473049L;
      this.panels.add((T)var1);
   }

   public PanelHandlerBase(boolean var1) {
      super(var1);
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 800165508921L;
      long var10000 = -5940058251156261371L;
      Fonts var3 = RusherHackAPI.fonts();
      long var10001 = -5940228038294846093L;
      return var3.getClickGuiFontRenderer();
   }

   @Override
   public void moveElementToTop(T var1) {
      long var2 = b ^ 123682474782473L;
      long var10001 = 8476858231449659883L;
      long var10002 = 8475934984576478277L;
      this.panels.remove(var1);
      var10002 = 8476858231449659883L;
      long var10003 = 8475813129574711422L;
      this.panels.add((T)var1);
   }

   static {
      c();
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 24;
               case 2 -> 9;
               case 3 -> 6;
               case 4 -> 52;
               case 5 -> 2;
               case 6 -> 61;
               case 7 -> 41;
               case 8 -> 26;
               case 9 -> 28;
               case 10 -> 13;
               case 11 -> 16;
               case 12 -> 0;
               case 13 -> 46;
               case 14 -> 54;
               case 15 -> 8;
               case 16 -> 39;
               case 17 -> 59;
               case 18 -> 3;
               case 19 -> 56;
               case 20 -> 47;
               case 21 -> 38;
               case 22 -> 37;
               case 23 -> 20;
               case 24 -> 30;
               case 25 -> 40;
               case 26 -> 17;
               case 27 -> 15;
               case 28 -> 51;
               case 29 -> 53;
               case 30 -> 55;
               case 31 -> 34;
               case 32 -> 50;
               case 33 -> 43;
               case 34 -> 33;
               case 35 -> 36;
               case 36 -> 4;
               case 37 -> 19;
               case 38 -> 18;
               case 39 -> 60;
               case 40 -> 1;
               case 41 -> 48;
               case 42 -> 58;
               case 43 -> 29;
               case 44 -> 12;
               case 45 -> 21;
               case 46 -> 22;
               case 47 -> 35;
               case 48 -> 31;
               case 49 -> 44;
               case 50 -> 57;
               case 51 -> 23;
               case 52 -> 45;
               case 53 -> 42;
               case 54 -> 49;
               case 55 -> 25;
               case 56 -> 62;
               case 57 -> 32;
               case 58 -> 7;
               case 59 -> 5;
               case 60 -> 11;
               case 61 -> 27;
               case 62 -> 63;
               default -> 10;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      m[0] = "\u0016\u000e0%Xf\n\u00142yBr\u001a\u0017yhFz\u001c\u0012#%Kc\u0010R\"b\u0004c\u0018\u00122g\u0004C\u0018\u00122gbr\u0017\u0018;nXQ\u0018\u000f2";
      m[1] = "}f\u001e\u0018x cn\u0004W\u001a<ds";
      m[2] = "\u0002s'\u000bmy\t|6D\fw\u0002w2\u001e";
      m[3] = boolean.class;
      p[3] = "java/lang/Boolean";
      m[4] = "ec*{\u001a'yy('\u00003izc6\u0004;o\u007f9{\t\"c?>,\u001b&o|c\u0013\u0007<~b";
      m[5] = "\u001eMC9[=\u0002WAeA)\u0012T\ntE!\u0014QP9H8\u0018\u0011VrG,\u0014M\nqF&\u0005\u0011mQF&\u0005mAyM-\u0003ZV";
      m[6] = "t3Ra\u0001\u0007h)P=\u001b\u0013x*\u001b,\u001f\u001b~/Aa\u0012\u0002rog:\u0000\u001a~3}.\u0010\u0019Z\u0011|";
      m[7] = "\u0000\nc{l]DA\u001ffxDVUd\u001e(\u0018\u0001[{\"aM^K";
      m[8] = "}TBgY\u00124\u0001\u001dw=G(\u0002x4AQ/\u0004\u0016=R\u0013>nBo]Q#P\u0006t_AD";
      m[9] = "7B\rGq\u0012d[GM\u0012M`E|BsInvJG\\EkEmKtN`CZ\\\u0012\u0019kRM\u0017v[uY\f&";
      m[10] = "\u0006\bWX~rO]\bH\u001a4RW\nLwN\u0006N\u0012Yp \u000f]PH\u001at]R\u0012U$0FP\u00022";
      m[11] = "qgkRm\n&10\u0010\u0003\r*l/V\u0003Y602N3\n/z8-";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = n(185906609340111L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(185906609340111L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     m[var4] = var19;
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
               var23 = n(185906609340111L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 254 && var8 != 244 && var8 != 165) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
