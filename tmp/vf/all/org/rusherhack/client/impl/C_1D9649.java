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
import net.minecraft.class_1041;
import net.minecraft.class_332;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_1D9649 extends BooleanSetting_5D8C20 {
   private final ColorSetting û;
   private final ColorSetting Ƥ;
   private static final long a = C_D10D50.a(-4563596001070777278L, -6072395735669899955L, MethodHandles.lookup().lookupClass()).a(254929132570533L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static final Object[] l = new Object[36];
   private static final String[] m = new String[36];

   public C_1D9649() {
      long var1 = a ^ 124419056951850L;
      short var10005 = 469;
      long var10006 = 2975093660527048770L ^ var1;
      super(C_86EDD6.p("Gradient"));
      short var9 = 24345;
      long var10007 = 1410997547128481421L ^ var1;
      String var10 = c<"é">("Top", 5025655870758220374L, var1);
      Color var13 = c<"p">(5025334811072122568L, var1);
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      this.û = new ColorSetting(var10, c<"é">(var13, var10008, 5025886765792730321L, var1));
      var10005 = 13614;
      var10006 = 5694615856640167096L ^ var1;
      String var6 = c<"é">("<enc:34c10504>", 5025211961609723561L, var1);
      Color var12 = c<"p">(5025036996597837565L, var1);
      int var14 = (int)k;
      boolean var10009 = true;
      this.Ƥ = new ColorSetting(var6, c<"é">(var12, var14, 5025886765792730321L, var1));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var7 = 1;
      var10001[var10003] = c<"x">(this, 5021570787633455868L, var1);
      var7 = 3 & 5;
      var10001[3 & 5] = c<"x">(this, 5021628860253606630L, var1);
      c<"E">(this, var10001, 5025841899985018849L, var1);
   }

   @Override
   public void Ή(int var1, int var2, RenderContext var3, IRenderer2D var4) {
      long var5 = a ^ 80112661373342L;
      long var10000 = 433746603460531562L;
      long var10001 = 435660410914806691L;
      class_1041 var10 = Globals.mc.method_22683();
      long var10002 = 435104538645339967L;
      var1 = var10.method_4486();
      var10001 = 435481863144440782L;
      int var7 = var10.method_4502();
      long var10005 = 435292551870441197L;
      class_332 var10004 = var3.graphics();
      var10005 = 435211232783527537L;
      var4.begin(var10004);
      double var14 = (double)var7;
      double var10006 = (double)var1;
      double var10007 = (double)var7;
      long var10009 = 433486799790580040L;
      var10009 = 435441079512187340L;
      int var10008 = this.û.getValueRGB();
      long var10010 = 433560677153263954L;
      var10010 = 435441079512187340L;
      int var16 = this.Ƥ.getValueRGB();
      var10010 = 434987682186577783L;
      var4.drawGradientRectangle(0.0, 0.0, 0.0, var14, var10006, var10007, var10008, var16);
      var10001 = 433631482721554003L;
      var4.end();
   }

   static {
      d();
      long var5 = a ^ 28682954396091L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "\u0080\u001fäì\u009bÎ\u0089\u0081s\u0097Î¨\u008cbüÊ 5åw\t÷\\\u0092\u0000wvÍÚy2º<±¡Ã\u009e\u0019A\u008cTv\u0005÷ejàhþ\u0010\u0094ä\u0083ç\u0081z\u001d¾©ÀÿÌ\u0015è\bÿ";
      int var13 = "\u0080\u001fäì\u009bÎ\u0089\u0081s\u0097Î¨\u008cbüÊ 5åw\t÷\\\u0092\u0000wvÍÚy2º<±¡Ã\u009e\u0019A\u008cTv\u0005÷ejàhþ\u0010\u0094ä\u0083ç\u0081z\u001d¾©ÀÿÌ\u0015è\bÿ"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = c(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            h = var14;
            i = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -400621370366584582L;
            byte[] var4 = var0.doFinal(
               new byte[]{
                  (byte)((int)(var2 >>> 56)),
                  (byte)((int)(var2 >>> 48)),
                  (byte)((int)(var2 >>> 40)),
                  (byte)((int)(var2 >>> 32)),
                  (byte)((int)(var2 >>> 24)),
                  (byte)((int)(var2 >>> 16)),
                  (byte)((int)(var2 >>> 8)),
                  (byte)((int)var2)
               }
            );
            long var23 = ((long)var4[0] & 255L) << 56
               | ((long)var4[1] & 255L) << 48
               | ((long)var4[2] & 255L) << 40
               | ((long)var4[3] & 255L) << 32
               | ((long)var4[4] & 255L) << 24
               | ((long)var4[5] & 255L) << 16
               | ((long)var4[6] & 255L) << 8
               | (long)var4[7] & 255L;
            var10001 = -1;
            k = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
   }

   private static String c(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31790;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_1D9649", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_1D9649" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 57;
               case 2 -> 5;
               case 3 -> 10;
               case 4 -> 7;
               case 5 -> 31;
               case 6 -> 61;
               case 7 -> 53;
               case 8 -> 32;
               case 9 -> 59;
               case 10 -> 14;
               case 11 -> 17;
               case 12 -> 39;
               case 13 -> 26;
               case 14 -> 37;
               case 15 -> 47;
               case 16 -> 34;
               case 17 -> 49;
               case 18 -> 15;
               case 19 -> 20;
               case 20 -> 27;
               case 21 -> 55;
               case 22 -> 40;
               case 23 -> 58;
               case 24 -> 35;
               case 25 -> 9;
               case 26 -> 29;
               case 27 -> 42;
               case 28 -> 25;
               case 29 -> 1;
               case 30 -> 12;
               case 31 -> 52;
               case 32 -> 45;
               case 33 -> 23;
               case 34 -> 41;
               case 35 -> 3;
               case 36 -> 44;
               case 37 -> 4;
               case 38 -> 54;
               case 39 -> 13;
               case 40 -> 56;
               case 41 -> 24;
               case 42 -> 18;
               case 43 -> 19;
               case 44 -> 38;
               case 45 -> 22;
               case 46 -> 50;
               case 47 -> 43;
               case 48 -> 11;
               case 49 -> 33;
               case 50 -> 63;
               case 51 -> 36;
               case 52 -> 62;
               case 53 -> 6;
               case 54 -> 21;
               case 55 -> 0;
               case 56 -> 30;
               case 57 -> 46;
               case 58 -> 51;
               case 59 -> 28;
               case 60 -> 2;
               case 61 -> 8;
               case 62 -> 60;
               default -> 48;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      l[0] = ">*n~<'\"0l\"&323'3\";46}~/\"8v{5 64*'\u0019\u001c7?<l\"+ c\u001c";
      l[1] = double.class;
      m[1] = "java/lang/Double";
      l[2] = int.class;
      m[2] = "java/lang/Integer";
      l[3] = void.class;
      m[3] = "java/lang/Void";
      l[4] = "Y$}}4RY$j!8]Coj?8HD\u001e8cm\n";
      l[5] = "V9L\u0019DgJ#NE^sZ \u0005TZ{\\%_\u0019WbPeYRXv\\9\u0005eS|].YtY|M.SC";
      l[6] = "u6\nV8Su6\u001d\n4\\o}\u001d\u00144Ih\fMKg";
      l[7] = "13do`?-)f3z+=*-\"~#;/wos:7op$f>7/doQ%2.q\u0012w>*(m&";
      l[8] = "\u0001l\u0010toW\u0001l\u0007(cX\u001b'\u00076cM\u001cVWk2";
      l[9] = "i`0;[\u0019uz2gA\reyyvE\u0005c|#;@\u0001v~y\u038d";
      l[10] = "&y\u001b\u0005\u0013L:c\u0019Y\tX*`RH\rP,e\b\u0005\u0000I %;G\u000e[(g\u000f";
      l[11] = ".y\u001as}c3lBQ<n+j";
      l[12] = "4\u0007V\u000b\u001fB(\u001dTW\u0005V8\u001e\u001fF\u0001^>\u001bE\u000b\u0004Z+\u0019\u001fέ";
      l[13] = "gGRg_wlHC(\"o\u007fOJa";
      l[14] = "DAT\u001d+0X[VA1$HX\u001dP67N\u001dQZ7!\u0005qZ]=\bJ]RT<7iR@V";
      l[15] = "vGR\u00145\u000bj]PH/\u001fz^\u001bY+\u0017|[A\u0014.\u0013iY\u001bѾ";
      l[16] = "jH\u00017\u0019cCq\u001d-\u001b?Ye\r.P.^v\u000bk\r(Ep\u0007+\u0019cba\u001a1\u0017#V?";
      l[17] = "\u00058OD\u0005\u0007\u0019\"M\u0018\u001f\u0013\t!\u0006\t\u0018\u0000\u000fd]\u001e\u001e\u001e\u0019dk\u0005\u001b\u001d\u0018\u001f\\\u0003\u001b\u0001";
      l[18] = "\u0010\u000b> \u000eg\u001b\u0004/ooi\u0010\u000f+5";
      l[19] = "\"%V9S\u001b+r\bo2jCW~R\u0002\u001a|uYh\u000bM\"#";
      l[20] = "I-*&=<X>#@?&A9\u0002::0I++<\t1C:$&<8EF1)=fY| &l\\T/#z\"fE r@/5F|<z>:\u0017F1)=fY| &l\\T/#z\"fE r@/5F|<z>:\u0017Ft=,:\u0011(}z,-(\u007f0?5eFvw?\"\\\u0012xv:m7J-& S";
      l[21] = "{y\u001f\u0015U2s-\u001fD/rK&J\u0007Cj;k\u0010\u0017^\nz'\u0005\u0014Oz7}\u0015\t/";
      l[22] = "\u0010\u000b5\u0010OB\u0010Pt\u0014-KFHj\u001aAy\u0017\b:C-\u0017VKlDC\u001e\u0011K{}";
      l[23] = "6sg\u001d3\u0006?$9KRcF\tU;R\f=&b\u0017h\u0005jx4";
      l[24] = "6\u00040C@fo]=\u0016;4pV%\u001fZ0q?a\u0003D p\u00052EF7\n";
      l[25] = "tM&gz!e^/\u0001~,zG'\u0001(=j];;{{hJA;*zo\u0018*c\u007f*u&";
      l[26] = "UD N\r\u001bXQt\u0001tJ\u0005Q\u0013Y\u0010X\u0005w\u0002zt\u001c\u0015R+\t\u001a\u0015RR<0";
      l[27] = "s\u0010\u001b6\u0004\u0016)\u001e\rzgJB]@;\u000b\u00062\u0010\u001a+\u0016fs\\\u000f(\u0007\u0016>\u0006\u001f5g";
      l[28] = "Nf\b4E!\u0018|Z+'ɼ'n\u00018L>Zn\u001a=\\\\\u001d:P<\u00197Eo\u0000&'";
      l[29] = "&\u0006\u001ft`%&]^p\u0002,pE@~n\u001e!\u0004\u0018#\u0002p`FF ly'FQ\u0019";
      l[30] = "\u000b+-\nZA\tp0\u0012?F[3)\u000bSt\fuw\\\u0004#\rpv\u0001]O\r+7\u0005?";
      l[31] = "\u000fPK?'!\u0018\b\u00178\u001c?\u001e\u0000H&d*\u001e\u0004H6mCTR@6}y]\u0005\u001e`\u001cz\u0019\u0016Hdrs^\u0016_],x\n\u0002Og%/TT.";
      l[32] = "\u001ah7Rr'\u0014+*Z\u0016Ǫ$(<Ph?\u001a%)\u0004'";
      l[33] = "Zwi\u0013xcT4t\u001b\u001cñd7b\u0011b{Z:wE-";
      l[34] = "zv)\u0003}%u3,\u0006\u001c9.N*^x: ,(\u0005e\"";
      l[35] = "w\u0018\u0013 c<f\u000b\u001aF`:zsNx6&(\u0018\u0016-f<\u0016";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = n(1292986643206671L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1292986643206671L, 0L);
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
                     l[var4] = var19;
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
               var23 = n(1292986643206671L, 0L);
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
         if (var8 != 'x' && var8 != 'D' && var8 != 'p' && var8 != 211) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 233) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_1D9649" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
