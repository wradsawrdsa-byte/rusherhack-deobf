package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class TextComponent extends WindowContent {
   public String text;
   private static int[] ɍ;
   private static final long c = C_D10D50.a(-3769758096259267902L, 7060846882447157366L, MethodHandles.lookup().lookupClass()).a(212331595003257L);
   private static final Object[] f = new Object[20];
   private static final String[] g = new String[20];

   public TextComponent(Window var1, String var2) {
      int var10003 = 2 & 5;
      boolean var10005 = true;
      this(var1, var2, (boolean)var10003);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      long var6 = c ^ 125301932682349L;
      IFontRenderer var10000 = a<"ü">(this, 5879786231670498219L, var6);
      String var10001 = a<"ü">(this, 5879884981952365739L, var6);
      double var10002 = a<"Ð">(this, 5881663380596507121L, var6);
      double var10003 = a<"Ð">(this, 5881315462194610136L, var6);
      boolean var10006 = true;
      a<"ü">(var10000, var10001, var10002, var10003, -1, 5881194313338200057L, var6);
   }

   @Override
   public double getHeight() {
      long var1 = c ^ 55914472293877L;
      long var10001 = -576054755913217485L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = -574613169914359417L;
      return var10000.getFontHeight();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void setText(String var1) {
      long var2 = c ^ 12720394104409L;
      long var10002 = -3194687295176308307L;
      this.text = var1;
   }

   @Override
   public double getWidth() {
      long var1 = c ^ 122850900430311L;
      long var10001 = 8075847079342883361L;
      IFontRenderer var10000 = this.getFontRenderer();
      long var10002 = 8075959573519066401L;
      String var3 = this.getText();
      var10002 = 8076024342560694244L;
      return var10000.getStringWidth(var3);
   }

   public String getText() {
      long var1 = c ^ 11420300756141L;
      long var10001 = -477890464616668327L;
      return this.text;
   }

   public TextComponent(Window var1, String var2, boolean var3) {
      long var4 = c ^ 17138927096423L;
      super(var1);
      long var10004 = -1183262720985975405L;
      this.text = "";
      long var10002 = -1183262720985975405L;
      this.text = var2;
   }

   public TextComponent(Window var1) {
      long var2 = c ^ 96812312459522L;
      super(var1);
      long var10002 = -4255511004894716170L;
      this.text = "";
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public static void ӛ(int[] var0) {
      ɍ = var0;
   }

   public static int[] æ() {
      return ɍ;
   }

   static {
      long var0 = c ^ 31380638057268L;
      b();
      long var10000 = 9135227544653697885L;
      if (æ() != null) {
         a<"h">(new int[1], 9133360773247672158L, var0);
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 49;
               case 1 -> 22;
               case 2 -> 32;
               case 3 -> 56;
               case 4 -> 7;
               case 5 -> 42;
               case 6 -> 15;
               case 7 -> 2;
               case 8 -> 8;
               case 9 -> 10;
               case 10 -> 47;
               case 11 -> 1;
               case 12 -> 9;
               case 13 -> 41;
               case 14 -> 25;
               case 15 -> 16;
               case 16 -> 45;
               case 17 -> 37;
               case 18 -> 35;
               case 19 -> 62;
               case 20 -> 13;
               case 21 -> 17;
               case 22 -> 40;
               case 23 -> 4;
               case 24 -> 23;
               case 25 -> 60;
               case 26 -> 5;
               case 27 -> 20;
               case 28 -> 43;
               case 29 -> 30;
               case 30 -> 53;
               case 31 -> 3;
               case 32 -> 52;
               case 33 -> 19;
               case 34 -> 63;
               case 35 -> 55;
               case 36 -> 36;
               case 37 -> 34;
               case 38 -> 27;
               case 39 -> 24;
               case 40 -> 44;
               case 41 -> 18;
               case 42 -> 54;
               case 43 -> 31;
               case 44 -> 39;
               case 45 -> 38;
               case 46 -> 61;
               case 47 -> 57;
               case 48 -> 0;
               case 49 -> 59;
               case 50 -> 6;
               case 51 -> 14;
               case 52 -> 51;
               case 53 -> 46;
               case 54 -> 21;
               case 55 -> 29;
               case 56 -> 12;
               case 57 -> 26;
               case 58 -> 50;
               case 59 -> 48;
               case 60 -> 28;
               case 61 -> 11;
               case 62 -> 33;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u007fW<\u0013K.cM>OQ:sNu^U2uK/\u0013X+y\u000b)XW?uWu[V5d\u000b\u0012{V5dw>S]>b@)";
      f[1] = double.class;
      g[1] = "java/lang/Double";
      f[2] = "n\u000b\b\u000eQnr\u0011\nRKzb\u0012ACOrd\u0017\u001b\u000eBkhW\u001aI\rlh\u0017\u000bOT5b\u0016\u0001TFuuW8IM\u007fn\u000e,OMod\u0017\u001b";
      f[3] = "=FK*eW!\\Iv\u007fC1_\u0002g{K7ZX*vR;\u001aYm9U;ZHk`\f1[BprL&\u001aOkzR=ZIjc\f\u0006QTpTM?DCjrL&";
      f[4] = "\u001dC\u007f(W\b\u0016Lng*\u0010\u0005Kg.";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "\u0016;";
      f[7] = "\u000f#";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "\u0006Cx\u0017*\r\rLiXK\u0003\u0006Gm\u0002";
      f[10] = "\u0007:\"d\u0005{P*0{t0>cbi\u0005;\u0001>g{\r";
      f[11] = "r\u0001{<\r\u001cx\u000e.!2\u009eH]%'O\u00001[%!Np";
      f[12] = "\u0011zS\u0013)\n\u001bu\u0006\u000e\u0016\u001aFk\u0011u,\u001aKd\u0000O&\u001bW%";
      f[13] = "mcn_z\u000bca>b}\u0013kp\b\u001ek\bd`SXm\t}biRl\u0015<\u000fjYr\u0018y07\\`\u0010\u00026h\u0001`\u0012=km\u0013hi9~<^|\u000f~3/\u0010\u0011P9l\"\u0019.\r<~*b";
      f[14] = "\u000e\u0017+gX\u0000\u0000\u0015{Z\\\u000f\u001d5q<O\"\f\u001ay:ObX@u+H]\u0005Eg#3";
      f[15] = "&\r1OU&q\u001d#P$l\u001fTqBUf \ttP]";
      f[16] = "OP>\t.\u0014E_k\u0014\u0011ҫu\f`\u0012l\b\f\n`\u0014mxHTd\u000el\u0013\u000bK0U\u0011";
      f[17] = ".&)\u0001\u0018\u0000y6;\u001eiTz:\u001c\b\u000fGM+4\u0003\u0004Az<R\u0000\u0005\u0006*-0\u000e\u0007V\u0017";
      f[18] = "\u0012X9k$1\u001cZiV >\u0001ox,.5\u0012ke:33}\u000ex60>G\u0004y*qSD\u000fg'4l\u0019\nu/O";
      f[19] = "Z:/x\u001dRP5ze\"Q\r'MsRB`am~]SZklb\u001c>";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(674300894683165L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(674300894683165L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(674300894683165L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 193 && var8 != 196 && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/TextComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
