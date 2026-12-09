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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.local.LocalAccess;

public final class C_75C3F6 extends ҿ<C_7FFF53> {
   private final List<C_7FFF53> Ƹ;
   private static int[] Ձ;
   private static final long b = C_D10D50.a(3594989022036816467L, -3616192734416058881L, MethodHandles.lookup().lookupClass()).a(180674443028004L);
   private static final Object[] f = new Object[32];
   private static final String[] n = new String[32];

   public C_75C3F6(int var1) {
      long var2 = b ^ 31771134744256L;
      C_75C3F6 var7 = this;
      super(var1);
      this.Ƹ = new ArrayList<>();
      long var8 = -2100512454960751609L;
      long var10001 = -2100128291755864311L;
      C_B4FC8B var9 = C_D4316F.π.Է();
      var10001 = -2100401402098267123L;
      List var10 = var9.Ŧ();
      var10001 = -2100720334087794808L;
      Iterator var6;
      Iterator var11 = var6 = var10.iterator();

      while (true) {
         var10001 = -2100644130844897679L;
         if (!var11.hasNext()) {
            return;
         }

         var10001 = -2099855817488754981L;
         C_93551E var4 = (C_93551E)var6.next();
         var11 = var6;
         long var10002 = -2100226555631400228L;
         List var16 = var7.Ƹ;
         C_7FFF53 var17 = new C_7FFF53(var7, var4);
         long var10003 = -2100015784549703455L;
         var16.add(var17);
      }
   }

   @Override
   public List<C_7FFF53> ϵ() {
      long var1 = b ^ 124239300535340L;
      long var10001 = -8055229955070691280L;
      return this.Ƹ;
   }

   @Override
   public Color þ() {
      long var1 = b ^ 124136155709181L;
      long var10000 = 5396463606210655290L;
      long var10001 = 5397481079800162100L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 5397232846267243332L;
      ITheme var4 = var3.getClickGuiTheme();
      var10001 = 5397056842141997993L;
      return var4.getPrimaryColor();
   }

   @Override
   public double getScale() {
      long var1 = b ^ 29487854745106L;
      long var10000 = -4464524068016105764L;
      IThemeManager var3 = RusherHackAPI.getThemeManager();
      long var10001 = -4464725898475060475L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = -4465149366049696278L;
      return (double)var4.getScale();
   }

   public static void ơ(int[] var0) {
      Ձ = var0;
   }

   public static int[] l() {
      return Ձ;
   }

   static {
      long var0 = b ^ 86535298320912L;
      c();
      long var10000 = 4470317092346982146L;
      if (l() == null) {
         c<"x">(new int[3], 4469833408174739390L, var0);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 1;
               case 2 -> 42;
               case 3 -> 4;
               case 4 -> 48;
               case 5 -> 58;
               case 6 -> 55;
               case 7 -> 63;
               case 8 -> 31;
               case 9 -> 16;
               case 10 -> 40;
               case 11 -> 21;
               case 12 -> 43;
               case 13 -> 39;
               case 14 -> 46;
               case 15 -> 52;
               case 16 -> 18;
               case 17 -> 9;
               case 18 -> 51;
               case 19 -> 32;
               case 20 -> 33;
               case 21 -> 30;
               case 22 -> 24;
               case 23 -> 14;
               case 24 -> 41;
               case 25 -> 49;
               case 26 -> 50;
               case 27 -> 36;
               case 28 -> 27;
               case 29 -> 34;
               case 30 -> 22;
               case 31 -> 2;
               case 32 -> 61;
               case 33 -> 20;
               case 34 -> 53;
               case 35 -> 29;
               case 36 -> 7;
               case 37 -> 62;
               case 38 -> 25;
               case 39 -> 11;
               case 40 -> 54;
               case 41 -> 19;
               case 42 -> 60;
               case 43 -> 57;
               case 44 -> 0;
               case 45 -> 56;
               case 46 -> 35;
               case 47 -> 5;
               case 48 -> 37;
               case 49 -> 3;
               case 50 -> 59;
               case 51 -> 44;
               case 52 -> 26;
               case 53 -> 6;
               case 54 -> 47;
               case 55 -> 8;
               case 56 -> 38;
               case 57 -> 17;
               case 58 -> 28;
               case 59 -> 12;
               case 60 -> 13;
               case 61 -> 10;
               case 62 -> 15;
               default -> 23;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      f[0] = "+P@s]n7JB/Gz'I\t>Cr!LSsFv4N\tе";
      f[1] = "%#acX\u0013;+{,:\u000f<6";
      f[2] = "!Mn\fKc=WlPQw-T'AU\u007f+Q}\fѦ";
      f[3] = "\u00008HXoF\u001c\"J\u0004uR\f!\u0001\u0015qZ\n$[Xt^\u001f&\u0001Ӗ";
      f[4] = "1ypP\u001e%:va\u001f\u007f+1}eE";
      f[5] = boolean.class;
      n[5] = "java/lang/Boolean";
      f[6] = "Hi\u0016\u001a\u000f7Va\fUh6Gz\u0001\u000fN0";
      f[7] = "u<\u0019i%-i&\u001b5?9y%P$;1\u007f \ni6(s`\u000b.y\u001dv+\u0013\"9,R/\u0010#;=h\f\u001f42";
      f[8] = float.class;
      n[8] = "java/lang/Float";
      f[9] = "rJf\u000e/lnPdR5x~S/C1pxVu\u000e<it\u0016tIsmu]lEsPIPdM8T|V`G8k";
      f[10] = ". 0E \u001b2:2\u0019:\u000f\"9y\b>\u0007$<#E3\u001e(|\"\u0002|\u001e <2\u0007|> <2\u0007\u001a\u000f/6;\u000e , !2";
      f[11] = "59\u0018T{j)#\u001a\ba~9 Q\u0019ev?%\u000bTho3e-\u000fzw?97\u001bjt\u001b\u001b6";
      f[12] = "S[";
      f[13] = void.class;
      n[13] = "java/lang/Void";
      f[14] = "N@";
      f[15] = "/\u001e(a)#3\u0004*=37#\u0007a,7?%\u0002;a:&)B:&u\"(\t\"*u\u001f\u0014\u0004*\">";
      f[16] = "'D^&p\u007f:Q\u0006\u00041r\"W";
      f[17] = "\u0006\u00005Lr+\u0000B\"rƥGV\u0011-\u0011{9\u000fD*\r";
      f[18] = "\u000e\\c}B\u0018R]{q{M^\u001cEd\u0012F^` ?CX\r\u0007ua\u001d\u00183";
      f[19] = "[X\u000eG~%\u0003H^VGռb\u001cV\\'?\u0002T\u000e\u0001-C";
      f[20] = "Gz~\u0018<c\u001e/y\u0004Rt\u0012z\u0014@9'\u001dks\u0019.r\u0001\u0016/\u0018\"eEvfB=\"~";
      f[21] = "\u0018(xP\tk\u0014>d\u0001x\u007f\u001c$\\\u0015\u0019u\u0018\"u$\u001ft\u0016\"\u0004\u0005Dt\u001bg9UAu\u0003X";
      f[22] = "J+f7\u001a\u001a\u0002s;=f\u0015\u001d3M3\u0007\u0011\u0013\u0000{6:\u001a\u001d*kW\u000f\n\fpw,\u0003\u001c\u0010!\u0006";
      f[23] = "k\u001b`\u001dd\u001f9J.Z_\u001a:Tbdd\u0017mGc\u0003=\u00008[\u001e";
      f[24] = "\u001eJN\u0018j\u0007]\u000bQ]R\u0006MLzF3\u0002C\u007fLC\u0012\u0000F\\UO(i\u001f\u000b\u0000E?\u0011ZK\tHR";
      f[25] = "\u0006@\u0016ePh\u0000\u0002\u0001[ƞ\u0004\u0006\u0007\u0000<X{SD\u001cb75U^]'\nvT[U[";
      f[26] = "#C:tCWz\u0016=h-HfB*~QN`/l(SP!L>y\u001d\u0017\u001a";
      f[27] = "\u000f0#7z\u0012]963\u000bM]=\u0001nfG]\u00044hbM];]0q]\ny3s0BOA";
      f[28] = "^9{i\u0001c\fh5.:`\u000b}C}J|b=f`B;\u0002t<\u007f\u0005\u0000";
      f[29] = "H\\U_lW\u0010L\u0005NUϹq\u001b\u0017\u0018.\b\u0017C\u0007H?";
      f[30] = "\u0010KqN`\u001d\u0016\tfpcq\u0010\fg\u0017h\u000eEO{I\u0007";
      f[31] = "AP@p#%\t\b\u001dz_ī{\rLz<+\u0005T\u0019} E";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(338735308090352L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(338735308090352L, 0L);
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
               var23 = n(338735308090352L, 0L);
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
         if (var8 != '$' && var8 != 255 && var8 != 194 && var8 != 219) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_75C3F6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
