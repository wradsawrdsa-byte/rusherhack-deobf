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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_0FEF57 extends ToggleableModule {
   public static final ColorSetting r;
   public static Module_0FEF57 Ĝ;
   public static final BooleanSetting ȧ;
   private static final long a = C_D10D50.a(-2280279059785896760L, 3785130361983600587L, MethodHandles.lookup().lookupClass()).a(254063286364075L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[25];
   private static final String[] g = new String[25];

   public Module_0FEF57() {
      long var1 = a ^ 61831414024882L;
      short var10004 = 30820;
      long var10005 = 6361153251544219917L ^ var1;
      short var9 = 19934;
      long var10006 = 2722258496142275764L ^ var1;
      var10006 = 617726602580544848L;
      super("RainbowEnchant", "Makes the enchant glint rainbow", ModuleCategory.RENDER);
      long var10003 = 619016783833466768L;
      Ĝ = this;
      boolean var3 = true;
      Setting[] var10001 = new Setting[2];
      boolean var4 = true;
      int var5 = 3 & 4;
      boolean var10 = true;
      long var7 = 618490418534525454L;
      var10001[var5] = r;
      int var6 = 5 >> 2;
      int var11 = 5 >> 2;
      long var8 = 618136204069556972L;
      var10001[var6] = ȧ;
      d<"Î">(this, var10001, 618455923690274624L, var1);
   }

   static {
      long var9 = a ^ 107636959570434L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\u0018ö¾±ª¶ì\u00075\u0090ÙDÅ_1\t |\u001eS¡¹©K\u009c\u0081Tiò\"Õ\u0004ÁãöR¼õL\u0002è@T\u0090v-¡ã\u001b";
      int var6 = "\u0018ö¾±ª¶ì\u00075\u0090ÙDÅ_1\t |\u001eS¡¹©K\u009c\u0081Tiò\"Õ\u0004ÁãöR¼õL\u0002è@T\u0090v-¡ã\u001b".length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         int var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var23;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[4];
                     short var26 = 31813;
                     long var30 = 6691139730487027101L ^ var9;
                     long var31 = 7504610616022159398L;
                     long var32 = 7504350138467285948L;
                     ColorSetting var15 = new ColorSetting("Color", Color.RED);
                     var10001 = 3 >> 1;
                     int var33 = 3 >> 1;
                     long var27 = 7504180758854923535L;
                     ColorSetting var16 = var15.setRainbow((boolean)var10001);
                     var10001 = 2 ^ 3;
                     int var34 = 2 ^ 3;
                     long var28 = 7503745953395785408L;
                     r = var16.setThemeSync((boolean)var10001);
                     short var29 = 21286;
                     long var35 = 8698160144919399165L ^ var9;
                     long var36 = 7504307218846570789L;
                     int var37 = 5 >> 2;
                     int var10005 = 5 >> 2;
                     long var10004 = 7504647213782638686L;
                     ȧ = new BooleanSetting("Strong", Boolean.valueOf((boolean)var37));
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "¹_S\u0088]w÷\fÂ`Ål»Ør\u001fWG\u000b+\u000bº\u00adÔ»UÌXå\\à$S\u0082ûJË^mT¿\u001b*\u008a%qÃIn\u0083)â®ýÝ$\u0010A*)¢vP²GÀþø{h4\u0005,";
                  var6 = "¹_S\u0088]w÷\fÂ`Ål»Ør\u001fWG\u000b+\u000bº\u00adÔ»UÌXå\\à$S\u0082ûJË^mT¿\u001b*\u008a%qÃIn\u0083)â®ýÝ$\u0010A*)¢vP²GÀþø{h4\u0005,"
                     .length();
                  var3 = '8';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12793;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_0FEF57", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_0FEF57" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 58;
               case 1 -> 26;
               case 2 -> 35;
               case 3 -> 43;
               case 4 -> 62;
               case 5 -> 10;
               case 6 -> 2;
               case 7 -> 19;
               case 8 -> 59;
               case 9 -> 47;
               case 10 -> 28;
               case 11 -> 24;
               case 12 -> 55;
               case 13 -> 29;
               case 14 -> 36;
               case 15 -> 45;
               case 16 -> 8;
               case 17 -> 49;
               case 18 -> 23;
               case 19 -> 13;
               case 20 -> 7;
               case 21 -> 60;
               case 22 -> 12;
               case 23 -> 44;
               case 24 -> 5;
               case 25 -> 0;
               case 26 -> 9;
               case 27 -> 51;
               case 28 -> 25;
               case 29 -> 38;
               case 30 -> 48;
               case 31 -> 39;
               case 32 -> 40;
               case 33 -> 30;
               case 34 -> 57;
               case 35 -> 14;
               case 36 -> 1;
               case 37 -> 46;
               case 38 -> 56;
               case 39 -> 3;
               case 40 -> 61;
               case 41 -> 41;
               case 42 -> 18;
               case 43 -> 54;
               case 44 -> 50;
               case 45 -> 33;
               case 46 -> 16;
               case 47 -> 6;
               case 48 -> 4;
               case 49 -> 34;
               case 50 -> 63;
               case 51 -> 22;
               case 52 -> 52;
               case 53 -> 17;
               case 54 -> 32;
               case 55 -> 31;
               case 56 -> 37;
               case 57 -> 15;
               case 58 -> 27;
               case 59 -> 20;
               case 60 -> 21;
               case 61 -> 42;
               case 62 -> 11;
               default -> 53;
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
      f[0] = "[\u000e\u0007\u0018S\u0015G\u0014\u0005DI\u0001W\u0017NUM\tQ\u0012\u0014\u0018@\u0010]R\u0006S@\u0014A\u000e\u0005\u0018L\u000fP\t\fS\u000f-[\u0018\u0015ZD#U\b\u0005QN\u0012M";
      f[1] = "C\u0006S:\u0017\"_\u001cQf\r6O\u001f\u001aw\t>I\u001a@:\u0004'EZRq\u0004#Y\u0006Q:\b8H\u0001XqK\u001aC\u0010Ax\u0000";
      f[2] = "v\t@\u0013\u0017C_0\\\t\u0015\u001fE$L\n^\u000eB7JO\u0003\bY1F\u000f\u0017C~ [\u0015\u0019\u0003J~";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = " ,\"\u001aph<6 Fj|,5kWnt*01\u001akp?2kʞ";
      f[5] = "h\u0001/v'jt\u001b-*=~d\u0018f;9vb\u001d<v4on];=!kn\u001d/v\u0016pk\u001c:\u000b0ks\u001a&?";
      f[6] = "(DA=D\u001d4^Ca^\t$]\bpY\u001a\"\u0018UvB\u001c.XA=t\u0007(ZCrX;\"BRzX\u000f";
      f[7] = "\u0013e\u001f~&_\u0018j\u000e1J\\\u0016h\f~f";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "\rYT\u0012}P\u0011CVNgD\u0001@\u001d_cL\u0007EG\u0012nU\u000b\u0005FU!R\u000bEWSx\u000b\u0001D]Hj]\u0016\u0005pSaQ\u0007SG}lQ\u000bD]";
      f[10] = "x_\f^\u0019\"sP\u001d\u0011d:`W\u0014X";
      f[11] = "H\u0002\n]N\u001bT\u0018\b\u0001T\u000fD\u001bC\u0010S\u001cB^\u0018\u0007U\u0002T^;\u0016N\u001dN\u001f\u0003";
      f[12] = "\u0013\r~tH]\u000e\u0018&V\tP\u0016\u001e";
      f[13] = "*cKQ(\u001c!lZ\u001eI\u0012*g^D";
      f[14] = "Uv C:sNvk;\u0007NyATa]iD4a\\-rD\u007f";
      f[15] = "C\u0006#vb^\u001f\u0014qb\u0003L\u0015\u0019@\u007fnR\u0015>myh7E\u001ffulE\u0016_m&\u0003\f\u001bZu~jP\t\ba\u001f";
      f[16] = "\\t\\)a\u0004F.\u000b\u0017'RN\u007fLk0EzsKk<YNe7.2SH~\n&;\u000eG\u001e\rn:\u0005LzO|/U!";
      f[17] = "\u0004^\u0019H\"}\u0000K\u001cBMm?\f\u0019M$vVP\u000b\u001f0";
      f[18] = "C\u0004Em=9\u0010\u001c\u001d.V;\u0017\u0001[8\u0011+~X\\/<*\f\u000b\u001c$oEC\u0004Em=9\u0010\u001c\u001d.V";
      f[19] = "\u0000\u0011}\u0018<\u0002UO*VWR>L\"\r%\u000f^Jy\u0003-~\u0001\u0012)\u0015&\u001e\u0007I'\u001dW";
      f[20] = "ku\u0002uw;o`\u0007\u007f\u0018ɾP \u0004$r,:p\u000f2y";
      f[21] = "'(D\rGC{:\u0016\u0019&Qq7!\rGLv,\u0004d\u001bPf!\u0014\u0016H\u0010mr{_E\u0015u*\u0012\u0003WGaK";
      f[22] = "\u001d?k\u0005\u0012\u0006H#<Ub2`\u0001U\u0005\u0010V\u001d=;P\f\u0001M";
      f[23] = "6J`^A<iW:K+a\t\u0004<]Y<i\u0002gSQM6Z7EZ-0\u00019M+";
      f[24] = "U$y@c\u0005Q1|J\fŻnvs\u00196\u0000\u0004rf\u001c<";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(930637696420349L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(930637696420349L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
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
               var23 = D(930637696420349L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 192 && var8 != 'D' && var8 != 196) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 245) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 192) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_0FEF57" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
