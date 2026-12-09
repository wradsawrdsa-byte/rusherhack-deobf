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
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public enum Enum_853368 {
   PAYLOAD,
   ELYTRA,
   TEST,
   HAND,
   BREAK,
   USE,
   SWITCH,
   SWAP,
   BOAT,
   ARMOR,
   SPRINT,
   SIGN;

   // $VF: synthetic field
   private static final Enum_853368[] Ѷ;
   private static final long a = C_D10D50.a(8216711641165542296L, -1322002193175302814L, MethodHandles.lookup().lookupClass()).a(213529734352197L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[26];
   private static final String[] f = new String[26];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 42375128976416L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[12];
      int var17 = 0;
      String var16 = "Ôº3ÉKF®b\bx\u0099Øö\b[\u0019Ó\bR\u0099\u0001\u0090\u001c\u0090Ê\\\b\u0017wE<µ°\u0003\u0089\bG\u0002¾~Æ(¬k\b9#\u009dÙ\u0095ÃnÖ\bÞ\u0000N¢ý\u008c'ì\b§É¢ÒV? è\bt,ßé\u008d`Ù¡\b\r\u0089DééÖ\u0086l";
      int var18 = "Ôº3ÉKF®b\bx\u0099Øö\b[\u0019Ó\bR\u0099\u0001\u0090\u001c\u0090Ê\\\b\u0017wE<µ°\u0003\u0089\bG\u0002¾~Æ(¬k\b9#\u009dÙ\u0095ÃnÖ\bÞ\u0000N¢ý\u008c'ì\b§É¢ÒV? è\bt,ßé\u008d`Ù¡\b\r\u0089DééÖ\u0086l"
         .length();
      char var15 = '\b';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var37;
                  if ((var24 += var15) >= var18) {
                     d = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[13];
                     int var3 = 0;
                     String var4 = "-W¼\u009ftdG1aX\u0015<Nïjy\u008a\u0091\u000bL´DÕ\u0014¶\u0018[öð¬ã³ñ¤\u0004S\u0091G©È,v\u0017\u0096h°64 \u009eç\b\u0001kÏê(\u0088C\u009f\u00153î\u008c\u009dW¾ó^å\"\u009fyý\u0091ß\u008b\"Ð\u00150\u0086í`½uÒ;";
                     int var5 = "-W¼\u009ftdG1aX\u0015<Nïjy\u008a\u0091\u000bL´DÕ\u0014¶\u0018[öð¬ã³ñ¤\u0004S\u0091G©È,v\u0017\u0096h°64 \u009eç\b\u0001kÏê(\u0088C\u009f\u00153î\u008c\u009dW¾ó^å\"\u009fyý\u0091ß\u008b\"Ð\u00150\u0086í`½uÒ;"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var68 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var89 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var68) {
                              case 0:
                                 var28[var10001] = var89;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Integer[13];
                                    String var43 = var11[6];
                                    long var70 = 2564914816631687537L;
                                    String var44 = Timer.$(var43);
                                    int var71 = 3 >> 2;
                                    int var10005 = 1;
                                    SWAP = new Enum_853368();
                                    String var45 = var11[11];
                                    long var72 = 2565941139672000390L;
                                    String var46 = C_1F2043.ӭ(var45);
                                    var10005 = 3 & 5;
                                    TEST = new Enum_853368();
                                    String var47 = var11[2];
                                    long var73 = 2564914816631687537L;
                                    String var48 = Timer.$(var47);
                                    boolean var91 = true;
                                    HAND = new Enum_853368();
                                    String var49 = var11[8];
                                    long var74 = 2565941139672000390L;
                                    String var50 = C_1F2043.ӭ(var49);
                                    var91 = true;
                                    ARMOR = new Enum_853368();
                                    String var51 = var11[7];
                                    long var75 = 2564914816631687537L;
                                    String var52 = Timer.$(var51);
                                    var91 = true;
                                    SIGN = new Enum_853368();
                                    String var53 = var11[4];
                                    long var76 = 2565941139672000390L;
                                    String var54 = C_1F2043.ӭ(var53);
                                    var91 = true;
                                    SWITCH = new Enum_853368();
                                    String var55 = var11[10];
                                    long var77 = 2564914816631687537L;
                                    String var56 = Timer.$(var55);
                                    int var78 = a<"v">(13579, 7930769532766459336L ^ var20);
                                    var91 = true;
                                    PAYLOAD = new Enum_853368();
                                    String var57 = var11[3];
                                    long var79 = 2565941139672000390L;
                                    String var58 = C_1F2043.ӭ(var57);
                                    int var80 = a<"v">(30377, 1570957667563099750L ^ var20);
                                    var91 = true;
                                    USE = new Enum_853368();
                                    String var59 = var11[1];
                                    long var81 = 2564914816631687537L;
                                    String var60 = Timer.$(var59);
                                    int var82 = a<"v">(25854, 8251942801393992767L ^ var20);
                                    var91 = true;
                                    SPRINT = new Enum_853368();
                                    String var61 = var11[0];
                                    long var83 = 2565941139672000390L;
                                    String var62 = C_1F2043.ӭ(var61);
                                    int var84 = a<"v">(11224, 1538235670631942936L ^ var20);
                                    var91 = true;
                                    BREAK = new Enum_853368();
                                    String var63 = var11[5];
                                    long var85 = 2564914816631687537L;
                                    String var64 = Timer.$(var63);
                                    int var86 = a<"v">(21722, 7901645704385917980L ^ var20);
                                    var91 = true;
                                    ELYTRA = new Enum_853368();
                                    String var65 = var11[9];
                                    long var87 = 2565941139672000390L;
                                    String var66 = C_1F2043.ӭ(var65);
                                    int var88 = a<"v">(24129, 7203797439921323654L ^ var20);
                                    var91 = true;
                                    BOAT = new Enum_853368();
                                    long var29 = 2566073716776786430L;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var89;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0010ÏF\u0087\f\u0094j\u009b\u009c±ÀØí\u0011\u001cù";
                                 var5 = "\u0010ÏF\u0087\f\u0094j\u009b\u009c±ÀØí\u0011\u001cù".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var68 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var11[var17++] = var37;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label54;
                  }

                  var16 = "óXmä?Êºt\bQ\u0099PM/[´\r";
                  var18 = "óXmä?Êºt\bQ\u0099PM/[´\r".length();
                  var15 = '\b';
                  var24 = -1;
            }

            var25 = var16.substring(++var24, var24 + var15);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 856;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Enum_853368", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_853368" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 52;
               case 2 -> 35;
               case 3 -> 8;
               case 4 -> 37;
               case 5 -> 20;
               case 6 -> 42;
               case 7 -> 62;
               case 8 -> 6;
               case 9 -> 0;
               case 10 -> 10;
               case 11 -> 61;
               case 12 -> 29;
               case 13 -> 56;
               case 14 -> 13;
               case 15 -> 4;
               case 16 -> 22;
               case 17 -> 57;
               case 18 -> 47;
               case 19 -> 58;
               case 20 -> 17;
               case 21 -> 63;
               case 22 -> 32;
               case 23 -> 3;
               case 24 -> 60;
               case 25 -> 27;
               case 26 -> 45;
               case 27 -> 34;
               case 28 -> 2;
               case 29 -> 23;
               case 30 -> 5;
               case 31 -> 38;
               case 32 -> 19;
               case 33 -> 15;
               case 34 -> 25;
               case 35 -> 36;
               case 36 -> 24;
               case 37 -> 12;
               case 38 -> 33;
               case 39 -> 55;
               case 40 -> 59;
               case 41 -> 40;
               case 42 -> 30;
               case 43 -> 11;
               case 44 -> 54;
               case 45 -> 26;
               case 46 -> 44;
               case 47 -> 1;
               case 48 -> 28;
               case 49 -> 18;
               case 50 -> 48;
               case 51 -> 43;
               case 52 -> 50;
               case 53 -> 16;
               case 54 -> 46;
               case 55 -> 53;
               case 56 -> 51;
               case 57 -> 39;
               case 58 -> 7;
               case 59 -> 9;
               case 60 -> 41;
               case 61 -> 31;
               case 62 -> 49;
               default -> 14;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\u0011\u0012i\u0007_X\r\bk[EL\u001d\u000b JAD\u001b\u000ez\u0007D@\u000e\f [HC\u001a\u0005|\u0007Ĵ";
      e[1] = "$\u001d\",\u00010/\u00123c|(<\u0015:*";
      e[2] = "/P\u0000(WD3J\u0002tMP#IIeIX%L\u0013(L\\0NIʕ";
      e[3] = "r\u0007\r6\\\u0005[>\u0011,^YA*\u0001/\u0015HE\"\u0007*O\u0005@&\u0012(\u0015ʸ\u0012";
      e[4] = "S\u001f62:\u0011O\u00054n \u0005_\u0006\u007f\u007f'\u0016YC$h!\bOC\u0005u%\u0001N";
      e[5] = "\u0003'\"\u001a\u00064\b(3Um6\u001c+";
      e[6] = "F0\f99\rM?\u001dvT\rM\"\t";
      e[7] = "5c\t\nt \u001cZ\u0015\u0010v|\u0006N\u0005\u0013=m\u0002F\u0003\u0016g \u0007B\u0016\u0014=ʝU";
      e[8] = "C\r\u001cCH>H\u0002\r\f)0C\t\tV";
      e[9] = "H@V\ts$C\u0005QlӨ\u001dA@T\u0017dfI\u001cK\u001e\r$@\u0005R\u0005v,\u001c\u001a[l";
      e[10] = "@ih\u00149!\u00191(HS\b>BOyj \u0002fy\u001a3xB:";
      e[11] = "GI]\f\u0006;\u001e\u0011\u001dPl҆~\u0017Y_Qh\fDL\u001aTX";
      e[12] = ";K0w:\u0010b\u0013p+P9Xd\u0002YPJ`R&p3\u00138\u0012z";
      e[13] = "x\u0001|-)#!Y<qC\u001b\u001e\"[\u000b\u0003@x\u0001|-)#!Y<q";
      e[14] = "\u0011D\"\u00044,H\u001cbX^\u0013e}\u0005ig-SK3\n>u\u0013\u0017";
      e[15] = "b\u0003\u007f\u0011\u0017~;[?M}F\u001a.B|D\u007f \fn\u001f\u001d'`P";
      e[16] = "O\u007fc\u001a9\"\u0016'#FSпv!gInq\u0004rr\fk";
      e[17] = "\fm\u0005tJ\u0014U5E( 7|I2\u0019\u0019\u0015Nb\u0014z@M\u000e>";
      e[18] = "wFzI$j.\u001e:\u0015N@\u0014aF~N0,_lN-it\u001f0";
      e[19] = "+`L\u0002YIr8\f^3r[Ss(zf\u0012;U\u0014^@qb\rT\u0002";
      e[20] = "\u0010kD?Y&Uw\u0002-:fBnA8}v+6D6SaYmP,D\u0018\u00122A.Sc\u001an^':#JrV6\u0004fV4DU";
      e[21] = ":(o7_\u0007cp/k5?[\u0010U\u001cid:(o7_\u0007cp/k";
      e[22] = "\u0003{\b?S\u0010Z#Hc9>~H/\bps\u0003{\b?S\u0010Z#Hc";
      e[23] = "v4\\\u001fo2/l\u001cC\u0005\f\u0014\u001b'Kg*\"<D\u0012?j~";
      e[24] = "\n\u001dG\u00078\u001b\f\u001dS\u0016@F0_\u0005\u0017;\u0003KWY\b2j\t^@\u0011)\u0011\u0001\u0002_\u0018@";
      e[25] = "pbQx~`):\u0011$\u0014X\u0016Ir\u0015-a2m@vt9r1";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(608714684577884L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(608714684577884L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(608714684577884L, 0L);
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
         if (var8 != 245 && var8 != 234 && var8 != 'Z' && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 207) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Enum_853368" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
