package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public abstract class C_86E016 extends C_007646 {
   public final Timer ό;
   public int Ƈ;
   private static String[] ȥ;
   private static final long c = C_D10D50.a(-4214445238379419956L, -7599498088920011816L, MethodHandles.lookup().lookupClass()).a(61384215050560L);
   private static final Object[] J = new Object[34];
   private static final String[] K = new String[34];

   public C_86E016(PanelBase<?> var1, C_007646 var2) {
      long var3 = c ^ 26161302123799L;
      int var10002 = 2 & 5;
      super(var1, var2);
      boolean var10004 = true;
      long var10003 = -9047890900883893277L;
      this.Ƈ = var10002;
      this.ό = new Timer();
   }

   public Color ď(boolean var1) {
      long var2 = c ^ 29792566367975L;
      long var10000 = -2189793684217935669L;
      long var10001 = -2189498626897663009L;
      Color var6 = C_632E92.Ւ.getPrimaryColor();

      try {
         if (var1) {
            var10001 = -2189072211304391886L;
            return var6.darker();
         } else {
            return var6;
         }
      } catch (class_151 var5) {
         var10001 = -2189583414676836652L;
         throw d(var5);
      }
   }

   public int ԏ(double var1, double var3) {
      long var5 = c ^ 15930519411861L;
      long var10005 = 7777031526840731255L;
      boolean var10002 = this.ͷ(var1, var3);
      long var10003 = 7773335508697485609L;
      Color var10001 = this.ď(var10002);
      long var11 = 7777110794179086478L;
      int var8 = var10001.getRGB();
      long var10 = 7777002560799275617L;
      var10003 = 7777335903985220214L;
      return ColorUtils.interpolateColor(this.Ƈ, var8, 0.3F);
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = c ^ 90937655074350L;
      super.render(var1, var2, var4);
      long var10003 = -6243318863864459296L;
      this.Π(var2, var4);
   }

   public void Π(double var1, double var3) {
      long var5 = c ^ 90390704296075L;
      IFontRenderer var10000 = g<"Ý">(g<"Ý">(this, 2878722797104906518L, var5), 2877944508878095142L, var5);
      String var10001 = g<"Ý">(this, 2878619056771775583L, var5);
      boolean var10006 = true;
      g<"Ý">(var10000, var10001, 2.0, 2.0, -1, 2878349051630861807L, var5);
   }

   public abstract String Қ();

   public static void օ(String[] var0) {
      ȥ = var0;
   }

   public static String[] ǵ() {
      return ȥ;
   }

   static {
      long var0 = c ^ 128911322818857L;
      f();
      long var10000 = -7038103272088910828L;
      if (ǵ() != null) {
         g<"ñ">(new String[1], -7038440087249299967L, var0);
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (K[var4] != null) {
         return var4;
      } else {
         Object var5 = J[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 43;
               case 2 -> 13;
               case 3 -> 22;
               case 4 -> 52;
               case 5 -> 58;
               case 6 -> 25;
               case 7 -> 14;
               case 8 -> 6;
               case 9 -> 28;
               case 10 -> 16;
               case 11 -> 0;
               case 12 -> 57;
               case 13 -> 35;
               case 14 -> 54;
               case 15 -> 31;
               case 16 -> 30;
               case 17 -> 10;
               case 18 -> 27;
               case 19 -> 11;
               case 20 -> 36;
               case 21 -> 19;
               case 22 -> 21;
               case 23 -> 63;
               case 24 -> 23;
               case 25 -> 32;
               case 26 -> 1;
               case 27 -> 7;
               case 28 -> 50;
               case 29 -> 33;
               case 30 -> 8;
               case 31 -> 51;
               case 32 -> 9;
               case 33 -> 5;
               case 34 -> 44;
               case 35 -> 62;
               case 36 -> 12;
               case 37 -> 26;
               case 38 -> 55;
               case 39 -> 49;
               case 40 -> 29;
               case 41 -> 2;
               case 42 -> 41;
               case 43 -> 45;
               case 44 -> 61;
               case 45 -> 40;
               case 46 -> 20;
               case 47 -> 42;
               case 48 -> 38;
               case 49 -> 24;
               case 50 -> 17;
               case 51 -> 47;
               case 52 -> 3;
               case 53 -> 53;
               case 54 -> 39;
               case 55 -> 56;
               case 56 -> 48;
               case 57 -> 34;
               case 58 -> 18;
               case 59 -> 59;
               case 60 -> 60;
               case 61 -> 4;
               case 62 -> 15;
               default -> 37;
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

            K[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      J[0] = "IY2s\f\u0006UC0/\u0016\u0012E@{>\u0012\u001aCE!s\u0017\u001eVG{ɿ";
      J[1] = double.class;
      K[1] = "java/lang/Double";
      J[2] = void.class;
      K[2] = "java/lang/Void";
      J[3] = int.class;
      K[3] = "java/lang/Integer";
      J[4] = "/\u0015\\3lO3\u000f^ov[#\f\u0015~rS%\tO3wW0\u000b\u0015ŀ";
      J[5] = boolean.class;
      K[5] = "java/lang/Boolean";
      J[6] = "p~_{6emk\u0007Ywhum";
      J[7] = "CgV?\nq_}Tc\u0010eO~\u001fr\u0017vI;De\u0011h_;r~\u0014k^@Ex\u0014w";
      J[8] = "T\u0011\u0016xax_\u001e\u00077\u001c`L\u0019\u000e~";
      J[9] = "\f\u0007p\u007f`^\u0010\u001dr#zJ\u0000\u001e92~B\u0006\u001bc\u007fs[\n[b8<[\u0002\u001br=<{\u0002\u001br=[_\u0006\u0018U0aN";
      J[10] = "gQ|QM[{K~\rWOkH5\u001cSGmMoQ^^a\rn\u0016\u0011^iM~\u0013\u0011~iM~\u0013}O{F";
      J[11] = "9K\u007fX\u001dI%Q}\u0004\u0007]5R6\u0015\u0003U3WlX\u000eL?\u0017j\u0013\u0001X3K6\u0010\u0000R\"\u0017Q0\u0000R\"k}\u0018\u000bY$\\j";
      J[12] = "C\u0001\u0002\u0010c\u00186!\t\u001frWK9\u001a\u0018{\u001e#";
      J[13] = "ODTX\u001d\u0013:d_W\f\\G|LP\u0005\u0015/";
      J[14] = ">z-Czy\"`/\u001f`m2cd\u000ede4f>Caa!ddԩ";
      J[15] = "J.bHB\u0012J.u\u0014N\u001dPeu\nN\bW\u0014'S\u001e";
      J[16] = "t{[\u001a%\u0016haYF?\u0002xb\u0012W;\n~gH\u001a6\u0013r'I]y\u0017slQQy7slQQ\u0015\u0002hl";
      J[17] = "L88\u0010a\tG7)_\u0000\u0007L<-\u0005";
      J[18] = "^:[z\\eCeL\u001cұ\u0015\u0007bH$XhFj@##";
      J[19] = "\b\trh\u0013lOU3ckr]\u0010(o\u0011\u001e\b\trh\u0013lOU3ck";
      J[20] = "\u0015-}\u0000\u001c6[ozC&&F/@\u0015@$OS'E\u0019p\u0012iy\u0018T4+";
      J[21] = "4[3*\b\u001d)\u0004$LǸmj\u000031I\u001d`\u0004sv";
      J[22] = ";w\t;P\u0015i?\u0006f;̀\u0000t\u0007`U\u0010c=O1^\u007f9|\u000b3T\u001cp4Z8;Dy\"Z'@\u001dn7\t]";
      J[23] = "]\u0005\u0017\u0004Q;\u001aYV\u000f)&\f\u001at!cI[\u0000P\u0013\u00179Q\u0004\u0010T)";
      J[24] = "*bLSg-7=[5֕]\u007f;\fQc%(.\u0002W\u0018d0\"B^r/,!\\5";
      J[25] = "]\n6t&,\u000fK3dBԛ4]a}\"%Y\u000f x2";
      J[26] = "8EBL#!aRGB\u0012|cU\u0017Rjza@\u0006EYzaN\u0000(({{TDX\"\u007f;\u0013z\u0012tcx\u0017\n\u0018p#?)C\u0019/sjJ\nQ~x\u0005\u0013\u001cVo#u\u0019\u0018\u0016(\u001d";
      J[27] = "w`<\b\u000bs)=qL2&%%MVT5\u00124e]_3%#\u0003\u000eK3#2xC\u000b78Y";
      J[28] = "\u001ateY\u001f`\u0007+r?\f\u0010\u00178\"\u0002\u001c)O0jQ`y\u000fp&CY!\u00078u?";
      J[29] = "RcDa\u0019Q\u0001pGe|BUvue\u001dHQp\\T\u001bI_p-#\u001f\u0014Rr_dCUY\n";
      J[30] = "#&#sk\u001enf'h\u0000\tf6&C|\u001f}96\u0018=\u0000qg\"e|\by`Y!1Xr0:hy\ty_`)=\u000bs<)al\u0000\u001ce?f}[lo;&:e%ndvo\u0006l&5}\u0000";
      J[31] = "\u000bU\u0003|xc\u0016\n\u0014\u001aǺ\u0013^\fC~|k\t\u0019Mx\u0007";
      J[32] = ")\u001e?eYl4A(\u0003Ύ\u001ct\u0012|mI\u007f=Z-f&%|\u001e/lEl4O$\u0003\u001fb0S*iT~3MA";
      J[33] = "J#\t8-^W|\u001e^ŕ.\u0015g\u00182(ULp\raR\u0012M'\u001d& U\u0011f\u0016^";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = J[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(K[var4]);
            J[var4] = var5;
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
      Object var5 = J[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = K[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               J[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     J[var4] = var13;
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
               var12 = r(1255915779307526L, 0L);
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
      Object var5 = J[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = K[var4];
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
               J[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(1255915779307526L, 0L);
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
                     J[var4] = var19;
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
               var23 = r(1255915779307526L, 0L);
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
         if (var8 != 238 && var8 != 193 && var8 != 210 && var8 != 's') {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_86E016" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
