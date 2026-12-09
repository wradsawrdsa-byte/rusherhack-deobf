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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.local.LocalAccess;

public final class C_EAF67A extends ColorSetting {
   private static final long a = C_D10D50.a(2193474125742306858L, 5988972847577075418L, MethodHandles.lookup().lookupClass()).a(199493438146289L);
   private static final Object[] m = new Object[32];
   private static final String[] n = new String[32];

   public C_EAF67A(Module_6E4AC5 var1, String var2, Color var3) {
      super(var2, var3);
      this.ψ = var1;
   }

   @Override
   public void setHue(float var1) {
      long var2 = a ^ 23072958790838L;
      long var10001 = -8826966905211255018L;
      var10001 = -8826174889380430619L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = -8826224768033062844L;
      var6.setHue(var1);
   }

   @Override
   public void setBlue(int var1) {
      long var2 = a ^ 59191033562219L;
      long var10001 = 4421815154757713867L;
      var10001 = 4421973648987194424L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = 4422299210509325803L;
      var6.setBlue(var1);
   }

   @Override
   public boolean isAlphaAllowed() {
      long var1 = a ^ 13476752771735L;
      long var10001 = 8332020913198199095L;
      var10001 = 8332283894905522884L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = 8332490165749305226L;
      return var10000.isAlphaAllowed();
   }

   @Override
   public boolean isRainbow() {
      long var1 = a ^ 64000325087812L;
      long var10001 = -3786825158889158172L;
      var10001 = -3787229891638398441L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = -3786894707534081541L;
      return var10000.isRainbow();
   }

   @Override
   public void setAlpha(int var1) {
      long var2 = a ^ 103916636955830L;
      long var10001 = -2485958256154288362L;
      var10001 = -2485025138853419803L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = -2484089341099373066L;
      var6.setAlpha(var1);
   }

   @Override
   public void setRed(int var1) {
      long var2 = a ^ 2090404092867L;
      long var10001 = -6704376297674956701L;
      var10001 = -6704111994736632944L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = -6704984489019504410L;
      var6.setRed(var1);
   }

   @Override
   public Color getValue() {
      long var1 = a ^ 45273495562280L;
      long var10001 = 5845229818393449352L;
      var10001 = 5844860200692770939L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = 5843907967247434336L;
      return var10000.getValue();
   }

   @Override
   public void setGreen(int var1) {
      long var2 = a ^ 121552299070530L;
      long var10001 = 3275289201714245602L;
      var10001 = 3276187045606265873L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = 3275652461256644676L;
      var6.setGreen(var1);
   }

   @Override
   public ColorSetting setRainbow(boolean var1) {
      long var2 = a ^ 44683785487389L;
      long var10001 = -203950601658466371L;
      var10001 = -204881981636623282L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = -203880095014589083L;
      return var6.setRainbow(var1);
   }

   @Override
   public boolean isRainbowAllowed() {
      long var1 = a ^ 79406437901821L;
      long var10001 = -7148606129469907363L;
      var10001 = -7149327554317081170L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = -7148414571290375996L;
      return var10000.isRainbowAllowed();
   }

   @Override
   public Color getRealValue() {
      long var1 = a ^ 110280264668286L;
      long var10001 = -1348791884956143650L;
      var10001 = -1347895688737663955L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = -1346587056716546506L;
      return var10000.getValue();
   }

   @Override
   public int getAlpha() {
      long var1 = a ^ 83321235241818L;
      long var10001 = 4786217436257108218L;
      var10001 = 4787185151717309193L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = 4785866057950289436L;
      return var10000.getAlpha();
   }

   public void ŭ(Color var1) {
      long var2 = a ^ 55219951472290L;
      long var10001 = 4004956368155292930L;
      var10001 = 4005677503670980337L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = 4005182718411515504L;
      var6.setValue(var1);
   }

   @Override
   public void setRainbowOffset(int var1) {
      long var2 = a ^ 64888837400741L;
      long var10001 = -3345189747376499963L;
      var10001 = -3346157706014037770L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = -3345701961492907102L;
      var6.setRainbowOffset(var1);
   }

   @Override
   public int getRainbowOffset() {
      long var1 = a ^ 42533895450785L;
      long var10001 = 691128883666782977L;
      var10001 = 690197398981980402L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = 690256925787960288L;
      return var10000.getRainbowOffset();
   }

   @Override
   public ColorSetting$RainbowMode getRainbowMode() {
      long var1 = a ^ 19200201647889L;
      long var10001 = 6784485747718151345L;
      var10001 = 6783587869558597442L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = 6783941290886641801L;
      return var10000.getRainbowMode();
   }

   @Override
   public boolean reset() {
      long var1 = a ^ 103071391836848L;
      long var10001 = -3204846460521656048L;
      var10001 = -3205039072855659805L;
      ColorSetting var10000 = this.ψ.primaryColor();
      var10001 = -3204379377385059583L;
      return var10000.reset();
   }

   @Override
   public void setRainbowMode(ColorSetting$RainbowMode var1) {
      long var2 = a ^ 51521147525952L;
      long var10001 = -2128396700208832288L;
      var10001 = -2128766025281250541L;
      ColorSetting var6 = this.ψ.primaryColor();
      long var10002 = -2127985630325472695L;
      var6.setRainbowMode(var1);
   }

   static {
      c();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 39;
               case 2 -> 46;
               case 3 -> 7;
               case 4 -> 22;
               case 5 -> 40;
               case 6 -> 50;
               case 7 -> 58;
               case 8 -> 43;
               case 9 -> 24;
               case 10 -> 32;
               case 11 -> 42;
               case 12 -> 2;
               case 13 -> 62;
               case 14 -> 55;
               case 15 -> 25;
               case 16 -> 12;
               case 17 -> 56;
               case 18 -> 44;
               case 19 -> 27;
               case 20 -> 20;
               case 21 -> 1;
               case 22 -> 4;
               case 23 -> 51;
               case 24 -> 13;
               case 25 -> 33;
               case 26 -> 28;
               case 27 -> 19;
               case 28 -> 53;
               case 29 -> 49;
               case 30 -> 45;
               case 31 -> 48;
               case 32 -> 57;
               case 33 -> 15;
               case 34 -> 18;
               case 35 -> 29;
               case 36 -> 47;
               case 37 -> 59;
               case 38 -> 61;
               case 39 -> 52;
               case 40 -> 34;
               case 41 -> 3;
               case 42 -> 10;
               case 43 -> 41;
               case 44 -> 26;
               case 45 -> 30;
               case 46 -> 31;
               case 47 -> 14;
               case 48 -> 37;
               case 49 -> 16;
               case 50 -> 60;
               case 51 -> 17;
               case 52 -> 38;
               case 53 -> 36;
               case 54 -> 54;
               case 55 -> 0;
               case 56 -> 9;
               case 57 -> 23;
               case 58 -> 63;
               case 59 -> 11;
               case 60 -> 21;
               case 61 -> 5;
               case 62 -> 6;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      m[0] = "qaP\u0004Nhm{RXT|}x\u0019ISo{=DOHiw}P\u0004oxjg^D[";
      m[1] = "\u0013?\u0007%W5\u00180\u0016j6;\u0013;\u00120";
      m[2] = void.class;
      n[2] = "java/lang/Void";
      m[3] = "f\u0015Au\u0002:z\u000fC)\u0018.j\f\b8\u001c&l\tRu\u0019\"y\u000b\bǦ";
      m[4] = "V sT\u0012\u0014J:q\b\b\u0000Z9:\u0019\f\b\\<`T\t\fI>:Ĝ";
      m[5] = "IM\u001f\u001bPlUW\u001dGJxETVVNpCQ\f\u001bCiO\u0011\u000bPVmOQ\u001f\u001bavJP\nfGmRV\u0016R";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = int.class;
      n[7] = "java/lang/Integer";
      m[8] = "/\\9w\u0004.3F;+\u001e:#Ep:\u001a2%@*w\u0017+)\u0000-<\u0002/)@9w54,A,\n\u0013/4G0>R\t!G0;\u0019,\rA:<";
      m[9] = "'\rz\\-{:\u0018\"~lv\"\u001e";
      m[10] = float.class;
      n[10] = "java/lang/Float";
      m[11] = "_j_5}K\njQ#\u0016\u0014\u000e-b7r\u0006\u000eQ\u0002<{\u0003\u0002(Ud*\u0007c";
      m[12] = "h^#+\\\\o\u000ef0&ŉR\n\u007f/^M+]'~Z,kR$$F\u001d9\n'#&";
      m[13] = "{R%>|Y.R+(\u0017\u0012*\u0015\u001c8{izTz<.\u0006=\u00167<\u0017P!P 5&\u0002yS'U";
      m[14] = "\u0007$d)`nR$j?\u000b%VcN&s>R\u001f:\u007f77\u0002p}=z7;&a{m>\nt9xj^";
      m[15] = "KD\f\f\u001a\u000e\u001eD\u0002\u001aqQ\u001a\u0003&\u0003\t^\u001e\u007fRZMWN\u0010\u0015\u0018\u0000Ww";
      m[16] = ")iDQ\u0006_/iU \u0002J7\fND\u0004JK*\u001fBCE-8\u001c\u0011y\u001e-kA@HLuhF ";
      m[17] = "\u007f\u0014`(Z<*\u0014n>1w.SL9\\a%/>~\rez@y<@eC\u0016ezWlrD=yP\f";
      m[18] = "~\bT|} +\bZj\u0016k/Om~wv(THRq|/3\nlsyzCOigzB\nQ.ppsX\t-w\u0010";
      m[19] = "Kl0\u0014k\u001dMl!en\bR:/e(\u0002Y&.]\u007f\u0019JkS";
      m[20] = "::\nC\u0017\u000b=jOXmλ\u0000jEX\u0001\u0016{iV\u0015\u0007";
      m[21] = "@^XkzH\u0015^V}\u0011\u0019\u0007?Raw\u0012\u001b\u001a;<v\b\r\u0018\u0003km\u001b@e";
      m[22] = "\u0019!]F\u0017nL!SP|?^@WL\u001a4BewI\u00189ZwR-@9UkC\u0015\u0017\"F&>";
      m[23] = "Y\t*J\u00024\f\t$\\i\u007f\bN\u0013H\bb\u000fU6!Uc\u0015C4\u0019\u0002x\u0006\u000eI\u001dRg\u000eYyHRi\u00182";
      m[24] = "\u0012\u001e%~2wG\u001e+hY(CY\u001c|8!DB9R7)UH:\u0015dz\u0012L\u007fz#8_LF";
      m[25] = "\u0003bDX\u000b/\u0000q\t^f,CrS]\u001c%rtRS\u001cT\u0005(U_\rdP([If";
      m[26] = "&p\u0019v*Gsp\u0017`A\u0016a\u0002\u001ee!\u001eS/\u001ez>\u001avKFz1\u0006gs\u0011a\"K\u001a";
      m[27] = "4\u001eD\u007f9\n3N\u0001dC\u0015c\b$\u007f'\u0007ctDt.\u0002o\r\u0013,\u007f\u0006\u000e";
      m[28] = "!Q!\bxAtQ/\u001e\u0013\u001ep\u0016\u0018\nr\u0017w\r=&t\u001dpj\u007f\u0018v\u0018%\u001a:\u001db\u001b\u001d";
      m[29] = "O`+t\u007fF\u001a`%b\u0014\r\u001e'\u0002{i\u001bsfu#}O\u001c!7n}vJ=qytG\u0018er~\u0014";
      m[30] = "\u0003\u0001\u001eY\u001a\u0017V\u0001\u0010Oq\\RF=O\u001c'\u0000\u0000\u0004\u000f\u0000I\u0000\u0005BBq\u001eY\u0003\u001bR@L\u0001\u0000\u001c2";
      m[31] = "k7@J-\u0016>7N\\F]:pyH'@=k\\f(H,a_!{\u001bke\u001aN<Y&e#\u0018 \u001f1l\u0012Jx\u001c6\f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(70569260483301L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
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
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(70569260483301L, 0L);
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
               var23 = j(70569260483301L, 0L);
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
         if (var8 != 'Y' && var8 != 'X' && var8 != 252 && var8 != 'u') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_EAF67A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
