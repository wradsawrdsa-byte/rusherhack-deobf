package org.rusherhack.core.animation;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.C_A4B63F;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public enum Easing implements Function<Double, Double> {
   BEZIER_CURVE,
   SINE_PULSE,
   EASE_IN_OUT,
   LINEAR,
   EASE_IN,
   EASE_OUT;

   // $VF: synthetic field
   private static final Easing[] ȕ;
   private final Function<Double, Double> Ә;
   private static final long a = C_D10D50.a(7956010649349902030L, 1886177315750089948L, MethodHandles.lookup().lookupClass()).a(69079309931620L);
   private static final long b;
   private static final Object[] c = new Object[32];
   private static final String[] d = new String[32];

   private Easing(Function<Double, Double> var3) {
      this.Ә = var3;
   }

   public Double apply(Double var1) {
      long var2 = a ^ 120819254801586L;
      long var10001 = 3969198137280753325L;
      long var10002 = 3969746977843729418L;
      return this.Ә.apply(var1);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 97778381376426L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)((int)(var14 << var7 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[6];
      int var11 = 0;
      String var10 = "¥K4ü·%o§\b_\u0010\u0082p¢\u0083h\u0000\u0010\u0019=xpL¦¾\u0015¼j\u0083ÿv\u009b\u0097º\u0010\u009c'\u0012[[\u0080F\u0006Qlc\\U\b µ";
      int var12 = "¥K4ü·%o§\b_\u0010\u0082p¢\u0083h\u0000\u0010\u0019=xpL¦¾\u0015¼j\u0083ÿv\u009b\u0097º\u0010\u009c'\u0012[[\u0080F\u0006Qlc\\U\b µ".length();
      char var9 = '\b';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var10.substring(++var17, var17 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var27;
                  if ((var17 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -2321953201489981344L;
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
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     b = var31;
                     String var32 = var5[0];
                     long var45 = -4031126156179439599L;
                     String var33 = C_A4B63F.U(var32);
                     int var46 = 2 & 5;
                     int var10005 = 1;
                     LINEAR = new Easing(var0x -> var0x);
                     String var34 = var5[1];
                     long var47 = -4031575361197158842L;
                     String var35 = DrawMode.$(var34);
                     var10005 = 2 ^ 3;
                     EASE_IN = new Easing(var0x -> {
                        long var1x = a ^ 83762983937959L;
                        long var10002x = -6629043702928001032L;
                        double var10001x = var0x * Math.PI / 2.0;
                        var10002x = -6629286087976733986L;
                        double var10000x = 1.0 - Math.cos(var10001x);
                        long var3 = -6628723425251645166L;
                        return var10000x;
                     });
                     String var36 = var5[2];
                     long var48 = -4031126156179439599L;
                     String var37 = C_A4B63F.U(var36);
                     boolean var53 = true;
                     EASE_OUT = new Easing(var0x -> {
                        long var1x = a ^ 121630038334566L;
                        long var10001x = 2288327163859045433L;
                        double var10000x = var0x * Math.PI / 2.0;
                        var10001x = 2289227058249235860L;
                        var10000x = Math.sin(var10000x);
                        var10001x = 2288718785329042131L;
                        return var10000x;
                     });
                     String var38 = var5[5];
                     long var49 = -4031575361197158842L;
                     String var39 = DrawMode.$(var38);
                     var53 = true;
                     EASE_IN_OUT = new Easing(var0x -> {
                        long var1x = a ^ 31085601609323L;
                        long var10002x = 6182518376199702068L;
                        double var10000x = Math.PI * var0x;
                        long var10001x = 6182416470126871314L;
                        var10000x = -(Math.cos(var10000x) - 1.0) / 2.0;
                        var10001x = 6182979675091523806L;
                        return var10000x;
                     });
                     String var40 = var5[4];
                     long var50 = -4031126156179439599L;
                     String var41 = C_A4B63F.U(var40);
                     var53 = true;
                     BEZIER_CURVE = new Easing(var0x -> {
                        long var1x = a ^ 100129211544996L;
                        long var10002x = 8503905367990560251L;
                        double var10001x = -var0x + 1.0;
                        var10002x = 8503817800775007622L;
                        double var10000x = -1.0 + Math.sqrt(var10001x);
                        var10000x *= var10000x;
                        long var4x = 8503108452189633297L;
                        return var10000x;
                     });
                     String var42 = var5[3];
                     long var51 = -4031575361197158842L;
                     String var43 = DrawMode.$(var42);
                     var53 = true;
                     SINE_PULSE = new Easing(var0x -> {
                        long var1x = a ^ 121897837014160L;
                        long var10001x = -5820967197130965809L;
                        double var10000x = (var0x - 0.5) * Math.PI * 3.0;
                        var10001x = -5822319085306458782L;
                        var10000x = (Math.sin(var10000x) + 1.0) / 2.0;
                        var10001x = -5821700929976425947L;
                        return var10000x;
                     });
                     long var21 = -4031700039519257327L;
                     return;
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var5[var11++] = var27;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label37;
                  }

                  var10 = "ûÔF\\\u008a|Nå\u009fèÞa.\u0089\u0019}\u0010<pÌõ®)ç\u0097ð/æm±1\u009bÀ";
                  var12 = "ûÔF\\\u008a|Nå\u009fèÞa.\u0089\u0019}\u0010<pÌõ®)ç\u0097ð/æm±1\u009bÀ".length();
                  var9 = 16;
                  var17 = -1;
            }

            var18 = var10.substring(++var17, var17 + var9);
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 33;
               case 2 -> 32;
               case 3 -> 3;
               case 4 -> 57;
               case 5 -> 6;
               case 6 -> 12;
               case 7 -> 0;
               case 8 -> 18;
               case 9 -> 11;
               case 10 -> 23;
               case 11 -> 52;
               case 12 -> 50;
               case 13 -> 20;
               case 14 -> 25;
               case 15 -> 54;
               case 16 -> 15;
               case 17 -> 19;
               case 18 -> 48;
               case 19 -> 13;
               case 20 -> 45;
               case 21 -> 39;
               case 22 -> 27;
               case 23 -> 30;
               case 24 -> 55;
               case 25 -> 17;
               case 26 -> 62;
               case 27 -> 24;
               case 28 -> 29;
               case 29 -> 31;
               case 30 -> 46;
               case 31 -> 49;
               case 32 -> 59;
               case 33 -> 4;
               case 34 -> 35;
               case 35 -> 1;
               case 36 -> 51;
               case 37 -> 36;
               case 38 -> 8;
               case 39 -> 9;
               case 40 -> 44;
               case 41 -> 43;
               case 42 -> 61;
               case 43 -> 41;
               case 44 -> 60;
               case 45 -> 2;
               case 46 -> 38;
               case 47 -> 34;
               case 48 -> 16;
               case 49 -> 10;
               case 50 -> 7;
               case 51 -> 56;
               case 52 -> 21;
               case 53 -> 53;
               case 54 -> 37;
               case 55 -> 47;
               case 56 -> 40;
               case 57 -> 58;
               case 58 -> 26;
               case 59 -> 14;
               case 60 -> 28;
               case 61 -> 42;
               case 62 -> 22;
               default -> 63;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = ">\\:QX)\"F8\rB=2Es\u001cE.4\u0000<\u0011C10Z4\u0010Dr\u0014O.\u0016D;";
      c[1] = "\u000e!R:6&\u0005.Cu\\%\u0011\"H>";
      c[2] = "XXiP\f~SWx\u001fosFQ";
      c[3] = double.class;
      d[3] = "java/lang/Double";
      c[4] = "y\u0003RY+\u000er\fC\u0016@\ff\u000f";
      c[5] = "\u000ek/K:V\u0005d>\u0004WV\u0005y*";
      c[6] = "\n^6!?[\u0001Q'nBC\u0012V.'";
      c[7] = "\fnb_Na\u0010t`\u0003Tu\u0000w+\u0012P}\u0006rq_Uy\u0013p+Ϙ";
      c[8] = ",VL*<'\u0005oP0>{\u001f{@3uj\u0018hFv:g\u001ewB,2f\u00194f9(`\u0019}\u0018";
      c[9] = "\u0006.\\I\u001f\f\u001a4^\u0015\u0005\u0018\n7\u0015\u0004\u0001\u0010\f2OI\f\t\u0000rI\u0002\u0003\u001d\f.\u0015#\u001f\u0018\u001e\u0011T\u0003\b";
      c[10] = "\u000fwc\u0012\bX&N\u007f\b\n\u0004<Zo\u000bA\u0015;IiN\u000e\u0018=Vm\u0014\u0006\u0019:\u0015I\u0001\u001c\u001f:\\7";
      c[11] = ".XHT\u000b|0PR\u001bC|*ZJ\\Jgj\u007fK[F}-VP";
      c[12] = "q\u001b\f\u00162\u0006z\u0014\u001dYS\bq\u001f\u0019\u0003";
      c[13] = "1]>cAXbX>S\u0018E'\u0004)SH\u0002;\u0012(\"H\r'\u001dXjNY-\u0010)jAE\"`";
      c[14] = "A\u0006\u0018\u0010ys\u0012\u0003\u0018 \u0004_tv)a\u000fAhf\" '+I\u000bNEt.I";
      c[15] = "gn\u000b\u0017A\u000b=q\u001b\u0012&N?rjM\u0017Dd+\u0012\u0007B\td\u0014PFW\u000fal\u001a\u0013\u001a\u000f^";
      c[16] = ")'\u0014\u000fwp)(\b\u0000\u0007\u007fy|\r\u0010@o\u0010\"A\f=>hh\u0014A=\u0001)'\u0014\u000fwp)(\b\u0000\u0007";
      c[17] = "`[9\u0005x\u0002 R7O\u0011\r(\u0012!E\u0011T\"\u0012{Tc\u001e \u0005*4!\u0016(T%Fk\u0014?\u0005E";
      c[18] = "\u0007\u0013zsD*T\u0016zC/\u000e/cK\u001b)\u000b2c\u001c-I)Y\u001ey~L)";
      c[19] = "Y\u0010\u001eWA4\n\u0015\u001eg;\u001cel5=&\u001ajw&*q?\nKHW\u0014l\u000fK";
      c[20] = "^\u000e:^mz\r\u000b:n\u0010Vk~\u000b/\u001b\u001f^\u000e:^mz\r\u000b:";
      c[21] = ">eAj&pm`AZRT\u0016\u0015n\u0000\u0016{m>\u0017js(h>";
      c[22] = "\u0014Wo!0:J@l1[\b(\u001bdab7N\u001b326U\u0014L2e93\u0014\u001ba1[";
      c[23] = "UA{=\u001aL\u0006D{\rȷ)\u0004\u0019,h\u0014\u0012\u000b\u001bpr";
      c[24] = "\u0011\u0010\u001ecM{K\u000f\u000ef*.O\u0011\u007f9\u001b4\u0012U\u0007sNy\u0012jE2[\u007f\u0017\u0012\u000fg\u0016\u007f(";
      c[25] = "U_\u0017\u001cDj\u0006Z\u0017,Ҥ\u000f\u000bS\r\u001d\u001diKZ\u0003W";
      c[26] = "O\u000f' `M\u0015\u00107%\u0007\b\u000f\u000f:@=B\u0007Oy8w\u0017JOFz6\u0002LJ>0cOLu";
      c[27] = "\u0007\f\t\u000fX\u000e\u0007\u0003\u0015\u0000(\u0013YN\u0007\u0019E!WW\u0010\u0010(E\u000fBWBP\u000fZ\u000fW}";
      c[28] = "j!/Lf=0\")\t\u000b\u007f9>h[LoPagZs<2g.\bb\u0001l1(\u000figlf{[\u000b;+`o[7a(f*6";
      c[29] = "\u0016\tc\n0\\E\fc:Mp#yR}]exZ8\\0\t\u001d\t=\\";
      c[30] = "\u001f\u0011y[p\u0015L\u0014ykљpNI.\u000e~KAKr\u0014@";
      c[31] = "B;\u0013\u000bg#\u0010a\r\r\\1|m\u001bSe\u007f\u001amL\u00001\u001d@:MW>{@m\u001e\u0003\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(913191752919328L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(913191752919328L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(913191752919328L, 0L);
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
         if (var8 != 208 && var8 != 199 && var8 != 170 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("org/rusherhack/core/animation/Easing" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
