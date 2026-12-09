package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.apache.commons.codec.binary.Base64;
import org.rusherhack.client.impl.C_78E698;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_CA6F47 {
   private static Cipher Ӟ;
   private static KeySpec ҳ;
   public static final String ҧ;
   private static final String ď;
   private static final String À;
   private static byte[] ӻ;
   private static final String θ;
   private static SecretKey Ɂ;
   private static SecretKeyFactory ӹ;
   private static final long a = C_D10D50.a(-4381567173428577888L, 9129954583212871967L, MethodHandles.lookup().lookupClass()).a(165394199703307L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[53];
   private static final String[] i = new String[53];

   public static String Ӌ(String var0) {
      long var1 = a ^ 89610584244516L;
      short var10000 = 26041;
      long var10001 = 4446605031218524521L ^ var1;
      var10001 = 2653824912497994332L;
      String var3 = C_78E698.ġ("<enc:549d1a11>");
      var10001 = 2653456648205184835L;
      MessageDigest var4 = MessageDigest.getInstance(var3);
      long var10003 = 2653302533505970735L;
      long var10004 = 2653188674786333350L;
      byte[] var10002 = var0.getBytes(StandardCharsets.ISO_8859_1);
      int var8 = 3 ^ 3;
      boolean var10005 = true;
      long var9 = 2653581376570249500L;
      c<"v">(var4, var10002, var8, var0.length(), 2653004217417388873L, var1);
      var10001 = 2652640721201280405L;
      return c<"Ù">(var4.digest(), 2653776683201812981L, var1);
   }

   static {
      long var20 = a ^ 53283786510371L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "#úñ\"o\nü§\u0083wÂQ\u0083\u0095ä\u009a èÜ¾\u009e\u0017Óóþ¸éîÉ \u0083à¨\u0004©Rè>äfãÃ}¨$üÞ\u0094\u0010ø\u009f¹\u0095KOïO#Û\u0013%\u0098Í}\u00ad\u0010\u000fÃ\u0090`Ý^ù³\u0084¸s\u0097³åò²0\u000f0\u0086<\u00851+r¥S\bm\u001f\u0092H@\u008ejq¹\u0004±Ýb9\u008fl\u0002½k=ù/=u±S\fôn\u0014Wî\u0011¸\u0087*ê\u0010hpãÄ\"-ÌU.n\u0082ZÉw8b\u0010C:\u00903Çå\u0085,v\u009e\u0003\u0084Epz5\u0010(\u0010&¾s\u00adå\u0016\u0087¶\f5\u000eÙgM";
      int var17 = "#úñ\"o\nü§\u0083wÂQ\u0083\u0095ä\u009a èÜ¾\u009e\u0017Óóþ¸éîÉ \u0083à¨\u0004©Rè>äfãÃ}¨$üÞ\u0094\u0010ø\u009f¹\u0095KOïO#Û\u0013%\u0098Í}\u00ad\u0010\u000fÃ\u0090`Ý^ù³\u0084¸s\u0097³åò²0\u000f0\u0086<\u00851+r¥S\bm\u001f\u0092H@\u008ejq¹\u0004±Ýb9\u008fl\u0002½k=ù/=u±S\fôn\u0014Wî\u0011¸\u0087*ê\u0010hpãÄ\"-ÌU.n\u0082ZÉw8b\u0010C:\u00903Çå\u0085,v\u009e\u0003\u0084Epz5\u0010(\u0010&¾s\u00adå\u0016\u0087¶\f5\u000eÙgM"
         .length();
      char var14 = '0';
      int var26 = -1;

      label61:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var67 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var67;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new String[9];
                     short var29 = 1925;
                     long var47 = 591760080478585432L ^ var20;
                     À = "DESede";
                     short var30 = 1925;
                     long var48 = 591760080478585432L ^ var20;
                     ҧ = "DESede";
                     short var31 = 1056;
                     long var49 = 3136110274035892735L ^ var20;
                     ď = "ThisIstesttaThisIstestta";
                     short var32 = 17709;
                     long var50 = 436592092891840755L ^ var20;
                     θ = "UTF8";
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "- \u008dÐco\u0004OßÔ\u001a\u0085OA4»Ï\u0006=\u0088êÝ \u0085wÍÀ¹\u009e\u0089æs";
                     int var5 = "- \u008dÐco\u0004OßÔ\u001a\u0085OA4»Ï\u0006=\u0088êÝ \u0085wÍÀ¹\u009e\u0089æs".length();
                     byte var2 = 0;

                     label43:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var34 = var6;
                        var10001 = var3++;
                        long var71 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var78 = -1;

                        while (true) {
                           long var8 = var71;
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
                           long var80 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var78) {
                              case 0:
                                 var34[var10001] = var80;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[6];

                                    try {
                                       short var35 = 18988;
                                       long var54 = 2642931768793534448L ^ var20;
                                       short var55 = 32094;
                                       long var73 = 5409029487244523652L ^ var20;
                                       long var74 = 3878707505748642909L;
                                       byte[] var36 = "ThisIstesttaThisIstestta".getBytes("UTF8");
                                       long var56 = 3879407081591592967L;
                                       ӻ = var36;
                                       long var75 = 3879407081591592967L;
                                       DESedeKeySpec var37 = new DESedeKeySpec(ӻ);
                                       long var57 = 3879740919924898543L;
                                       ҳ = var37;
                                       short var38 = 11252;
                                       long var58 = 8434786129156861484L ^ var20;
                                       long var59 = 3878605160019787665L;
                                       SecretKeyFactory var39 = SecretKeyFactory.getInstance("DESede");
                                       long var60 = 3879985932587181577L;
                                       ӹ = var39;
                                       short var40 = 7152;
                                       long var61 = 1418413906877898281L ^ var20;
                                       long var62 = 3878814164110836896L;
                                       var10000 = Cipher.getInstance("DESede");
                                       long var63 = 3879493668930802547L;
                                       Ӟ = var10000;
                                       long var42 = 3879985932587181577L;
                                       long var64 = 3879740919924898543L;
                                       long var76 = 3879622852826303131L;
                                       SecretKey var43 = ӹ.generateSecret(ҳ);
                                       long var65 = 3878979324488298620L;
                                       Ɂ = var43;
                                       return;
                                    } catch (Throwable var23) {
                                       return;
                                    }
                                 }
                                 break;
                              default:
                                 var34[var10001] = var80;
                                 if (var2 < var5) {
                                    continue label43;
                                 }

                                 var4 = "\f¿Jv¼´õdM\u0081v¿í\u0006Vï";
                                 var5 = "\f¿Jv¼´õdM\u0081v¿í\u0006Vï".length();
                                 var2 = 0;
                           }

                           byte var53 = var2;
                           var2 += 8;
                           var7 = var4.substring(var53, var2).getBytes("ISO-8859-1");
                           var34 = var6;
                           var10001 = var3++;
                           var71 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var78 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var67;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label61;
                  }

                  var15 = "\u0096¿f6\u0094Ývv\u001fþ{F\u009b¿»ú\u0010À}\u0095þúpø$u\u0095¦ðïXk\u001f";
                  var17 = "\u0096¿f6\u0094Ývv\u001fþ{F\u009b¿»ú\u0010À}\u0095þúpø$u\u0095¦ðïXk\u001f".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
         }
      }
   }

   public static String ј(byte[] var0) {
      long var1 = a ^ 22628411413947L;
      long var10000 = 8088631294987465812L;
      C_A5B9D1.Վ();
      StringBuilder var9 = new StringBuilder();
      byte[] var8 = var0;
      int var7 = var0.length;
      int var13 = 2 & 5;
      int var10002 = 1;

      for (int var6 = var13; var13 < var7; var13 = ++var6) {
         byte var5;
         byte var14 = var5 = var8[var6];
         int var10003 = 1;
         int var15 = var14 >>> 2;
         int var10001 = b<"r">(24276, 7800874441133790727L ^ var1);
         var10003 = (boolean)1;
         int var11 = var15 & var10001;
         int var16 = 3 >> 2;
         var10002 = (boolean)1;
         int var10 = var16;

         while (true) {
            var10001 = b<"r">(4581, 5674931998456994097L ^ var1);
            var10003 = (boolean)1;
            byte var35;
            if (var11 <= var10001) {
               var35 = var5;
               var10002 = b<"r">(345, 7589430723386231180L ^ var1);
               boolean var10004 = true;
               char var26 = (char)(var10002 + var11);
               long var30 = 8092049220106393211L;
               var9.append(var26);
            } else {
               var10001 = b<"r">(12757, 5756824799022545156L ^ var1);
               var10003 = (boolean)1;
               var10003 = b<"r">(3062, 6157854846728520486L ^ var1);
               boolean var10005 = true;
               char var20 = (char)(var10001 + (var11 - var10003));
               long var27 = 8092049220106393211L;
               var9.append(var20);
               var35 = var5;
            }

            do {
               var10001 = b<"r">(32597, 1734981745586026375L ^ var1);
               int var33 = 1;
               var11 = var35 & var10001;
               var17 = var10;
               var10001 = 5 >> 2;
               var33 = 5 >> 2;
               var10++;
            } while (var17 < var10001);
         }
      }

      long var23 = 8092955321513749713L;
      return var9.toString();
   }

   public static String Y(String var0) {
      long var1 = a ^ 41567455917263L;
      String var3 = var0;
      var0 = null;

      try {
         long var10000 = 5853183457284601759L;
         boolean var10003 = true;
         long var10002 = 5852694471412470928L;
         long var9 = 5852972346583498936L;
         Ӟ.init(2, Ɂ);
         long var10001 = 5851538962930160988L;
         byte[] var4 = Base64.decodeBase64(var3);
         var10000 = 5853183457284601759L;
         byte[] var5 = c<"v">(Ӟ, var4, 5854158339614398320L, var1);
         return new String(var5);
      } catch (Exception var6) {
         return var0;
      }
   }

   public static String ѻ(String var0) {
      long var1 = a ^ 100229437319478L;
      String var3 = var0;
      var0 = null;

      try {
         long var10000 = 919809309633964646L;
         int var10001 = 3 >> 1;
         int var10003 = 3 >> 1;
         long var10002 = 919170257562536297L;
         long var12 = 918894513097481537L;
         Ӟ.init(var10001, Ɂ);
         short var9 = 9396;
         var10002 = 6887675950168135802L ^ var1;
         var10002 = 920569080306545992L;
         byte[] var4 = var3.getBytes("UTF8");
         var10000 = 919809309633964646L;
         byte[] var5 = c<"v">(Ӟ, var4, 920804807775292041L, var1);
         return new String(c<"Ù">(var5, 919769440775967099L, var1));
      } catch (Exception var6) {
         return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28672;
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
            throw new RuntimeException("org/rusherhack/client/C_CA6F47", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_CA6F47" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14487;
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
            throw new RuntimeException("org/rusherhack/client/C_CA6F47", var14);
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
         throw new RuntimeException("org/rusherhack/client/C_CA6F47" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 57;
               case 1 -> 35;
               case 2 -> 62;
               case 3 -> 38;
               case 4 -> 8;
               case 5 -> 46;
               case 6 -> 12;
               case 7 -> 34;
               case 8 -> 40;
               case 9 -> 27;
               case 10 -> 21;
               case 11 -> 11;
               case 12 -> 10;
               case 13 -> 47;
               case 14 -> 59;
               case 15 -> 24;
               case 16 -> 16;
               case 17 -> 28;
               case 18 -> 19;
               case 19 -> 13;
               case 20 -> 26;
               case 21 -> 15;
               case 22 -> 1;
               case 23 -> 4;
               case 24 -> 58;
               case 25 -> 54;
               case 26 -> 0;
               case 27 -> 17;
               case 28 -> 56;
               case 29 -> 14;
               case 30 -> 30;
               case 31 -> 61;
               case 32 -> 3;
               case 33 -> 9;
               case 34 -> 63;
               case 35 -> 39;
               case 36 -> 6;
               case 37 -> 44;
               case 38 -> 29;
               case 39 -> 55;
               case 40 -> 20;
               case 41 -> 32;
               case 42 -> 53;
               case 43 -> 41;
               case 44 -> 25;
               case 45 -> 60;
               case 46 -> 22;
               case 47 -> 51;
               case 48 -> 7;
               case 49 -> 31;
               case 50 -> 18;
               case 51 -> 43;
               case 52 -> 48;
               case 53 -> 49;
               case 54 -> 33;
               case 55 -> 5;
               case 56 -> 2;
               case 57 -> 45;
               case 58 -> 37;
               case 59 -> 23;
               case 60 -> 42;
               case 61 -> 52;
               case 62 -> 50;
               default -> 36;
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
      h[0] = "\u001bHI`\u0019/\u0015YF+V<\u001bWC!\u0016,ZYA*\u001d<ZXG \u0019-\r\u0014l/\u000b:B\u000e";
      h[1] = "\u001d\u0004^h^H\u0016\u000bO'#P\u0005\fFn";
      h[2] = ",z";
      h[3] = "^9;Kw?B#9\u0017m+R r\u0006i#T%(Kɏ";
      h[4] = "\\\u0006eSVFU\u0015jBZ\u0007\u0018$zBF\rD";
      h[5] = int.class;
      i[5] = "java/lang/Integer";
      h[6] = "9\u0000@\n`C6\u0002C\u0019'D*O}\u000e7";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "R:}y\bn[)rh\u0004/\u0016\bn{\u0002%L\u0010na";
      h[9] = "\u001c\u0013";
      h[10] = "R.";
      h[11] = "\fJ";
      h[12] = "_a";
      h[13] = ",\u0017";
      h[14] = "@k-*\u0003\u001eIx\";\u000f_\u0004Y>(\tU^A>2=QI~49\u0002";
      h[15] = "),@kp`&.Cx7g:cEz;pm\u0006Ss\rc&.";
      h[16] = " \\";
      h[17] = "\u001fgNdie\u0010eMw.b\f(u`4e\u0014a]A.q\u0010uL";
      h[18] = "!z";
      h[19] = "a\u0015";
      h[20] = "INp\n\nxJ@(\bLwQ\\c\u001f\nEWNh\u000fEdGln\nVeF[u";
      h[21] = "2gUy%-1i\r{c\"*uFl%\u00000gQkn7";
      h[22] = "=\u0000";
      h[23] = "_\u000e\u0006Jv\rC\u0014\u0004\u0016l\u0019S\u0017O\u0007h\u0011U\u0012\u0015Jm\u0015@\u0010OĘ";
      h[24] = "6T";
      h[25] = "jN\u0013\u0007S\\vT\u0011[IHfWZJM@`R\u0000\u0007ѧ";
      h[26] = "40\u0010\u0000\u0010H??\u0001OmP,8\b\u0006|Q7=\u0002\u0004L";
      h[27] = char.class;
      i[27] = "java/lang/Character";
      h[28] = "5ZC?\u000en>URpo`5^V*";
      h[29] = "(\u0017\"\n;]qV\u007f\u0010\u0003Ӄ\u0012Es\t`Q`V(\u001b{";
      h[30] = "\u0018U}\u0011\u000b\u001a\u0012\u0005yHiԢx\u000f<K\u0013[A\n#\u0017\u0018d";
      h[31] = "EM/u\u000b;M\u0019#\u001c\u0000.\u001fA1q&*\u000fKc lzEO`f\u0003sJEg\u001c\u0003>\u000eT$|P!\u0014\u001a]";
      h[32] = "(a\u000f\u00153d;:\u001d\u000ePy,7\u001b\f9j,\n\u001b\u001d*{=Q\u001f\u000e!\u007fxi\u0017\u0017=.Al\u0011M-&3-G\u001c!\u0016";
      h[33] = "\u001ec\u0011tg*\n,\u0014/\u001d$\u0015}\u0013haH\u001bo\u0004ad(Hp\u001e/\u001d";
      h[34] = "I\nATNw\u0010K\u001cNvңsXX_\u001f!KPACN";
      h[35] = "5/0]uI8/=\u0019\u001c\u00053O'Z}\u001f;\u0014b\u0011uD.{k\u001e\u007fCT";
      h[36] = "Y\u00066UD2MI3\u000e>-K\u001b0NSP\\\n#@G0\u000f\u00159\u000e>kMK#\r\u0007nR\u0017(2\u0005.\u000f\rf\u000b\u00001S\u0006Y\u000f\u0004)]L7\u000fDjCw";
      h[37] = "\u007fq%+qY&0x1IӅE%9+;O%v&1u";
      h[38] = "\u0004e\b~tD]$UdLӽ>d\u0019g)ZAo\u000e>r";
      h[39] = "K\u0015U\u000bf\u000fCAYbl\u0011\u0011\u0019K\u000fK\u001e\u0001\u0013\u0019^\u0001\u0018\u0007\u0004U\u001baK\u0018\u001e\u001bbn\n\u0000\f^\u0002=\u0015\u001aB'";
      h[40] = " #\u0010Z\u0016_ 5\u001b^+$\u0016\u000f#W\u001bX|\u001fMgF\u0018|v\u0019^T\t*+";
      h[41] = "MT\t4\u0019\u001aD[\u00033c\u001a\u0019\u0019*x\u001f\u0018\u000fe\rtRK\u0019\\\u001fe\u0004\u0016t\n\u001ds\u0011\f\u0014Y\u0002i_u";
      h[42] = "F-\u0002K\u0005\u0011Rb\u0007\u0010\u007f\u001cA ,J\u0004\u000fE:\u0006A\u007fJ\u001d5PV\u0010C\u0012?W,\u0015\u0002C;\u0017N\u0001MF`m";
      h[43] = "\u0012QUd}\u001b\u0019F\f?\f\u0005N@J\u00017\u001a\u0014[\t82\u0005HP6=c\u001c\u0015FUs7\u0016B!\u000b;u\n\u0013O\u000b{6\u0014(";
      h[44] = "ZvD\u001dNrSyN\u001a4y\u000e!B\\T\u001dX9\u0011Z\u000b$]&MQ4";
      h[45] = "\\N\u001bD(\u0019WYB\u001fY\t\u000bB9G\"\u001a\u000fX\u0013LY_WWE[6VX]B!c\u0016\u0005[\t^h\u0001\\\u0000x";
      h[46] = "\u0007\t+<Y\u0010\n\t&x0I\u001eJ-'\\ \u0004\u000f#/MGZQ)!0A]Y=(\u0000L]TyA";
      h[47] = "W\u007fzoZe\u000e>'ubɃmy|.\u001f:\u001f8*\u007f\u0013";
      h[48] = "y6r\u001c!\u0012h2(]\u0019ř\u0016m}\u0004$\nydr\u000e#p/e%Pc\u001f&j/W\u0019";
      h[49] = "8K\"Snva\n\u007fIVщ\u0002\u001f>S$`bL!Ij\u0019;A*\u0014,v2N \u0013V";
      h[50] = "n\r\u0000\r\u0000_}V\u0012\u0016cBjA8\b\u0018Qn[\u0012\u0003c\u00146TD\u0014\f\u001d9^Cn\n\u001d~^\u001a\u001c\u0019FlEy";
      h[51] = "^xB%15WwH\"K5\n5ai77\u001cI\u0012)\"g\u001d&\u001b&(`g&Vb9#\u0007uIxwZ";
      h[52] = "vYf/\u001fj}N?tny+gd,\u0007qLFx0\u001cl,\u0015g*R\u0015#T\u007f8\u0017upKevn";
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
               var12 = b(2022364407289229L, 0L);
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
               var23 = b(2022364407289229L, 0L);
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
               var23 = b(2022364407289229L, 0L);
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
         if (var8 != 't' && var8 != 223 && var8 != 'c' && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 217) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("org/rusherhack/client/C_CA6F47" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
