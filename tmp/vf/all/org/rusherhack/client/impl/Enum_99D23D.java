package org.rusherhack.client.impl;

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
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public enum Enum_99D23D {
   FIREWORK,
   BOOST,
   PACKET,
   CONTROL,
   PITCH_PILOT,
   OFF,
   BOUNCE;

   public final NumberSetting<Double> accelerationSpeed;
   public final NumberSetting<Double> accelerationMaxSpeed;
   // $VF: synthetic field
   private static final Enum_99D23D[] ǝ;
   public final BooleanSetting acceleration;
   private static final long a = C_D10D50.a(2678862785094850689L, 340260334467808746L, MethodHandles.lookup().lookupClass()).a(94076980574191L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[37];
   private static final String[] i = new String[37];

   private Enum_99D23D(double var3, double var5) {
      long var7 = a ^ 36870928591718L;
      super(var1, var2);
      short var10006 = 23598;
      long var10007 = 1404392238932141807L ^ var7;
      var10007 = -764974771735323214L;
      String var26 = "<enc:72b7eb06>";
      short var33 = 19947;
      long var10008 = 6298776331815925541L ^ var7;
      var10008 = -762030786383998046L;
      int var39 = 2 & 5;
      boolean var10010 = true;
      long var10009 = -761797034225480067L;
      this.acceleration = new BooleanSetting(var26, "Acceleration", Boolean.valueOf((boolean)var39));
      short var10005 = 7910;
      long var27 = 8561689361281049641L ^ var7;
      long var28 = -764974771735323214L;
      var10006 = 1682;
      var10007 = 6093325101801864287L ^ var7;
      var10007 = -762030786383998046L;
      var10008 = -761434279286848488L;
      Double var36 = var3;
      var10009 = -761434279286848488L;
      Double var41 = 0.01;
      long var44 = -761434279286848488L;
      NumberSetting var10003 = new NumberSetting<>("Get to a higher speed faster", "Acceleration factor", var36, var41, 1.0);
      long var18 = -762103266427187906L;
      this.accelerationSpeed = var10003.incremental(0.1);
      short var10004 = 2746;
      long var19 = 2820380050165035128L ^ var7;
      long var20 = -764974771735323214L;
      long var30 = -761434279286848488L;
      Double var21 = var5;
      var10007 = -761434279286848488L;
      Double var31 = 1.0;
      var10008 = -761434279286848488L;
      NumberSetting var10002 = new NumberSetting<>("MaxSpeed", var21, var31, 10.0);
      long var17 = -762103266427187906L;
      this.accelerationMaxSpeed = var10002.incremental(0.1);
      long var10001 = -761214082971867411L;
      BooleanSetting var11 = this.acceleration;
      boolean var13 = true;
      Setting[] var12 = new Setting[2];
      boolean var14 = true;
      int var15 = 2 & 5;
      int var22 = 1;
      long var23 = -761932288754708863L;
      var12[var15] = this.accelerationSpeed;
      int var16 = 3 & 5;
      var22 = 3 & 5;
      long var25 = -761735664560795800L;
      var12[var16] = this.accelerationMaxSpeed;
      c<"Ë">(var11, var12, -761655166261488857L, var7);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 125164970511178L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[12];
      int var16 = 0;
      String var15 = "¹¬Î\u0015a¹á¢Ú\u0014©\u0000çM*\u0089\u0018Ü\u009dÃ\fþ\u0093ön\u0018Z¡©&\u0086@~ò\u0097±xÞ.|¼\u0010d\u000f8\u007fÞÅZÂ+7\u008exÈ\füÆ\u0010CÞÞß½\u009c$'\\E\u0088«\u0006\u008e»\u009e8ªG»¹éû\u001fsÁ®Ù\u0094\u0015\u0010¬\u001a\u0080P¨\u0098:\u0092\u008ddëñÊ´\r\b¾2Î×¾\u0015jª\u0002£-¤ÜÎ\"B Ñ*\u009ajî?t\u0082\u0093\u0010Ý\u0007\u001a\rL \u0001\u0082\u0013(Á¶aù¼3\u0010ÞIæï!<\"ä\u0001Ôv\u000bÌÀ&²(\u009f\u0014&G´-£}ðò®ÜQ\u0098çô}\u009b\u0002¬\u0014@¥x\u0084Ìú¦¨V\nÚô\u008eaÒgðH\u008c\u0018Í÷ÉøØ$J$\u001añó\u0082J\u0099_v\u0088ýÛôü\u0016MB \u0087ÜT\u0016çéT§ê ö¯\u000bÇ©Ôâ\u0086!7\u001d¢\u0093F$\n{Â·\"YB";
      int var17 = "¹¬Î\u0015a¹á¢Ú\u0014©\u0000çM*\u0089\u0018Ü\u009dÃ\fþ\u0093ön\u0018Z¡©&\u0086@~ò\u0097±xÞ.|¼\u0010d\u000f8\u007fÞÅZÂ+7\u008exÈ\füÆ\u0010CÞÞß½\u009c$'\\E\u0088«\u0006\u008e»\u009e8ªG»¹éû\u001fsÁ®Ù\u0094\u0015\u0010¬\u001a\u0080P¨\u0098:\u0092\u008ddëñÊ´\r\b¾2Î×¾\u0015jª\u0002£-¤ÜÎ\"B Ñ*\u009ajî?t\u0082\u0093\u0010Ý\u0007\u001a\rL \u0001\u0082\u0013(Á¶aù¼3\u0010ÞIæï!<\"ä\u0001Ôv\u000bÌÀ&²(\u009f\u0014&G´-£}ðò®ÜQ\u0098çô}\u009b\u0002¬\u0014@¥x\u0084Ìú¦¨V\nÚô\u008eaÒgðH\u008c\u0018Í÷ÉøØ$J$\u001añó\u0082J\u0099_v\u0088ýÛôü\u0016MB \u0087ÜT\u0016çéT§ê ö¯\u000bÇ©Ôâ\u0086!7\u001d¢\u0093F$\n{Â·\"YB"
         .length();
      char var14 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new String[12];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "eÏ\u000f+oÏ)\u0000·lì¾)|\u0098%9ò\u001cNÅ\u0017\u0090Ç";
                     int var5 = "eÏ\u000f+oÏ)\u0000·lì¾)|\u0098%9ò\u001cNÅ\u0017\u0090Ç".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var46 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     short var38 = 31946;
                     long var47 = 5064927755487634982L ^ var20;
                     long var48 = 1531480433557599118L;
                     int var49 = 3 ^ 3;
                     int var10005 = 1;
                     CONTROL = new Enum_99D23D(0.5, 2.3);
                     short var39 = 19713;
                     long var50 = 9175649722049091566L ^ var20;
                     long var51 = 1535185555830504862L;
                     var10005 = 3 >> 1;
                     FIREWORK = new Enum_99D23D(0.1, 2.0);
                     short var40 = 30902;
                     long var52 = 1632856848762069590L ^ var20;
                     long var53 = 1531480433557599118L;
                     boolean var64 = true;
                     BOOST = new Enum_99D23D(0.1, 2.0);
                     short var41 = 5972;
                     long var54 = 5074406735999503792L ^ var20;
                     long var55 = 1535185555830504862L;
                     var64 = true;
                     PACKET = new Enum_99D23D(1.0, 5.5);
                     short var42 = 25201;
                     long var56 = 5853562074479163540L ^ var20;
                     long var57 = 1531480433557599118L;
                     var64 = true;
                     BOUNCE = new Enum_99D23D(0.1, 2.0);
                     short var43 = 30707;
                     long var58 = 145383119361273108L ^ var20;
                     long var59 = 1535185555830504862L;
                     var64 = true;
                     PITCH_PILOT = new Enum_99D23D(0.1, 2.0);
                     short var44 = 15205;
                     long var60 = 4156295748324172163L ^ var20;
                     long var61 = 1531480433557599118L;
                     int var62 = b<"m">(3173, 1412972061181660999L ^ var20);
                     var64 = true;
                     OFF = new Enum_99D23D(0.0, 0.0);
                     long var27 = 1532022128966288029L;
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "ÙU~nÇ\u0005H9\u0015ÃÛ,1÷32 \u0003½¯\u00891^Ì\b>µ~\u008eÂ\u0090¨\t\u0011=\u0005¡\u0087u~:0\u0099»g=a+\u000e";
                  var17 = "ÙU~nÇ\u0005H9\u0015ÃÛ,1÷32 \u0003½¯\u00891^Ì\b>µ~\u008eÂ\u0090¨\t\u0011=\u0005¡\u0087u~:0\u0099»g=a+\u000e".length();
                  var14 = 16;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4001;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Enum_99D23D", var10);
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Enum_99D23D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22117;
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Enum_99D23D", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_99D23D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 47;
               case 2 -> 55;
               case 3 -> 44;
               case 4 -> 7;
               case 5 -> 24;
               case 6 -> 50;
               case 7 -> 21;
               case 8 -> 41;
               case 9 -> 1;
               case 10 -> 35;
               case 11 -> 9;
               case 12 -> 39;
               case 13 -> 42;
               case 14 -> 13;
               case 15 -> 49;
               case 16 -> 29;
               case 17 -> 43;
               case 18 -> 14;
               case 19 -> 46;
               case 20 -> 33;
               case 21 -> 16;
               case 22 -> 36;
               case 23 -> 48;
               case 24 -> 15;
               case 25 -> 6;
               case 26 -> 12;
               case 27 -> 23;
               case 28 -> 30;
               case 29 -> 18;
               case 30 -> 60;
               case 31 -> 40;
               case 32 -> 2;
               case 33 -> 8;
               case 34 -> 0;
               case 35 -> 62;
               case 36 -> 31;
               case 37 -> 32;
               case 38 -> 34;
               case 39 -> 10;
               case 40 -> 3;
               case 41 -> 53;
               case 42 -> 28;
               case 43 -> 56;
               case 44 -> 63;
               case 45 -> 38;
               case 46 -> 37;
               case 47 -> 61;
               case 48 -> 19;
               case 49 -> 4;
               case 50 -> 54;
               case 51 -> 25;
               case 52 -> 52;
               case 53 -> 57;
               case 54 -> 11;
               case 55 -> 51;
               case 56 -> 59;
               case 57 -> 27;
               case 58 -> 22;
               case 59 -> 20;
               case 60 -> 17;
               case 61 -> 5;
               case 62 -> 45;
               default -> 26;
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

   private static void a() {
      h[0] = "F\u0002d^<ZZ\u0018f\u0002&NJ\u001b-\u0013\"FL\u001ew^'BY\u001c-Ʀ";
      h[1] = "j\u000fs\b\u0019\u0018C6o\u0012\u001bDY\"\u007f\u0011PU]*y\u0014\n\u0018X.l\u0016PǠ\n";
      h[2] = "?\u001aQM?&#\u0000S\u0011%23\u0003\u0018\u0000\"!5FX\f9:6\u0001U\u00029:?\u0006\u0018\u00174#5Fx\f9:6\u0001U\u00029:?\u0006";
      h[3] = "B\fnz\u0011uI\u0003\u007f5lmZ\u0004v|";
      h[4] = "\u001c/~0\u0000v\u00005|l\u001ab\u001067}\u001dq\u0016slj\u001bo\u0000sMw\u001ff\u0001";
      h[5] = "+\"g\t\u0017` -vF|b4.";
      h[6] = "\"x<6l\u0012)w-y\u0001\u0012)j9";
      h[7] = "\u001e&-Nuz7\u001f1Tw&-\u000b!W<7)\u0003'Rfz,\u00072P<Ƃ~";
      h[8] = "\u0013\u000fo]\u0014n\u000f\u0015m\u0001\u000ez\u001f\u0016&\u0010\ti\u0019S{\u0016\u0012o\u0015\u0013o]$t\u0013\u0011m\u0012\bH\u0019\t|\u001a\b|";
      h[9] = "rZ\t5\u0019Pn@\u000bi\u0003D~C@x\u0004Wx\u0006\u001d~\u001fQtF\t58@i\\\u0007u\f";
      h[10] = "\u000f\u0006X\u001e\u0017j&?D\u0004\u00156<+T\u0007^';8RB\u0003! >^\u0002\u0017j\u0007/C\u0018\u0019*3q";
      h[11] = void.class;
      i[11] = "java/lang/Void";
      h[12] = "]2\u0000 _yV=\u0011o5zB1\u001a$";
      h[13] = double.class;
      i[13] = "java/lang/Double";
      h[14] = "ld'qA}p~%-[i`}n<\\zf83:G|jx'q}}nt%-`mwb)1T";
      h[15] = "~\u00049\u0019\f\u0011u\u000b(V`\u0012{\t*\u0019L";
      h[16] = boolean.class;
      i[16] = "java/lang/Boolean";
      h[17] = "_i^\u000bsMTfOD\u0012C_mK\u001e";
      h[18] = "!\u0007Y\b\u0004%y\u001bL9&\u0002\u0000;m~)E!\u0007Y\b\u0004%y\u001bL";
      h[19] = "\u0002\u0016j[l\u0004Z\n\u007fjl\u000f\u000e\u001b`\u0007\u007f\r\u0019\u0017c\f\u0005Y\u0003\u001ff\u0018u\u0002\nIa";
      h[20] = "!Top?\u0012yHzA\u0011<\b4f!8C/T>=-";
      h[21] = "'\\\"\u000f\fBy\u0011*T=TuL\u0012OWft\\5S[Rb v\f[_f\u0010;MEB\u0019\u001f1]@D(^.@\u0001=";
      h[22] = "^i\u00104D,U(E!4;\u0007q\\5s+n$\u0018;O8\u0004zJ<NE^i\u00104D,U(E!4";
      h[23] = "t#,QuW,?9`ѕ7/=%\u001c,\u0006q1.\u0012\u001c";
      h[24] = "m.\u0016]?c52\u0003lƃ\u000360\u001f\u0010f2h<\u0014\u001e";
      h[25] = "\u007fOz\u001c8$'So-8/sBp@+-dNsK\n<uBx-8y&K}NnzqT";
      h[26] = "q:\u000eA^&)&\u001bp^-}7\u0004\u001dM/j;\u0007\u0016r/f\u0001\u0018\u001dZ*\u00163]NS/ue^\u0019L";
      h[27] = "T\u0003X7\u00152\\\u000e\u0016ijtT\u001a\u0014?-d=\u0014Yn\u001b0^\u0017\u000b\"\u0011\nT\u0003X7\u00152\\\u000e\u0016ij";
      h[28] = "gkx\u00029V1h/\u001dPTh=<\u000b5Xh*/\u0002P\u000475=\u001b:Ze2<f9\b02/\u0005o\u000bg-F";
      h[29] = "\u0014\u0012O\r\u0000<L\u000eZ<1\u001d/9ak1\u001d75}<\u000e<\u001dCH\\V \b";
      h[30] = "p3?'\u0007\f(/*\u00166%\\\u0010\u001cJn\u000bw=`\u007f\u000eSk(";
      h[31] = "`C:[&U8\u0010{\u0016J\u001aY\u0014~\b1\tfM|\u0016z6c\u0015'\u0011u\t:\u00179ZJ";
      h[32] = "\u0019=+\f6c^gvTF\u007fLd;Z\u0001o%<+NvdT<8\u0007+\u0001\u001f;$Ly>F9:\u0007F=\u0018m}G$zB0%7";
      h[33] = "*Z+\u001d-CrF>,\u000ed\u0010|\u000eaDD-TtE$\u001c1A";
      h[34] = "\u00021yv\u0014\u001cZ-lG7;\"\nKG\u001a\u001c\u000b`~'B\u0000\u001e";
      h[35] = "B\u0000&Ezs\u001a\u001c3t]R\u007f-\u00173IP%\u0007(\u001a\"zE_4\u000f";
      h[36] = "Z\u001fE\u001a@Y\u000fI]\r \u0014a\u001a\u001b\u0002[\u0007^C\u0019\u001c\u00108[\u001bB\u001b\u001f\u0007\u0002\u0019\\P ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = b(1247266956409400L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1247266956409400L, 0L);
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
                     h[var4] = var19;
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
               var23 = b(1247266956409400L, 0L);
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
         if (var8 != 206 && var8 != 'y' && var8 != 194 && var8 != 213) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 220) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Enum_99D23D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
