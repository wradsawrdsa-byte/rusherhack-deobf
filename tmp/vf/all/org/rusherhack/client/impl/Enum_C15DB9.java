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
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_C15DB9 {
   CROSSHAIR_PRIORITY,
   ENTITIES_BLOCKING,
   DAMAGE_PRIORITY,
   OUT_OF_RANGE,
   INVALID_BLOCK,
   SUCCESS,
   SELF_DAMAGE,
   DAMAGE_RATIO,
   ABOVE_NOT_EMPTY,
   INVALID_FACES,
   OUT_OF_WALL_RANGE;

   // $VF: synthetic field
   private static final Enum_C15DB9[] Ѵ;
   private static final long a = C_D10D50.a(-6029311715855850000L, -8052627515053424407L, MethodHandles.lookup().lookupClass()).a(203747034948073L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[25];
   private static final String[] f = new String[25];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 47024545718103L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[11];
      int var17 = 0;
      String var16 = "Øþ¸\u007fÉbpÆ#º5X\u0004DÙa\u0010öñ\u008bÓ\u001fz±Å+\u0098\u0086=ùÝn\u008c\u0018b.|ÿY\u001e\u0004ÝyÒòSõéXMþ±\u0005\u0080Bá\u0006,\b:\u008eä\u0000o\u008cW¾\u0010¯{Þâ?ÒÐtÖ4´¤÷V\u0085Q\u0010\u009d\u009a\u0080\u0099\u0089CÓ\u001b\b?ªNôôR\u009e\u0010Ï/Í*ûò³\u008dü6s0ÀNtí\u0018d!ÆDaÂºÅ¬oÔqÉá\u001e\u008e\u008b6éÃ\\L©\u0005\u0010\u0005\u00001n¾ÈéEJÕ\u0089XÜ¬U(";
      int var18 = "Øþ¸\u007fÉbpÆ#º5X\u0004DÙa\u0010öñ\u008bÓ\u001fz±Å+\u0098\u0086=ùÝn\u008c\u0018b.|ÿY\u001e\u0004ÝyÒòSõéXMþ±\u0005\u0080Bá\u0006,\b:\u008eä\u0000o\u008cW¾\u0010¯{Þâ?ÒÐtÖ4´¤÷V\u0085Q\u0010\u009d\u009a\u0080\u0099\u0089CÓ\u001b\b?ªNôôR\u009e\u0010Ï/Í*ûò³\u008dü6s0ÀNtí\u0018d!ÆDaÂºÅ¬oÔqÉá\u001e\u008e\u008b6éÃ\\L©\u0005\u0010\u0005\u00001n¾ÈéEJÕ\u0089XÜ¬U("
         .length();
      char var15 = 16;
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
                     long[] var6 = new long[11];
                     int var3 = 0;
                     String var4 = "&:[\u0001þ¥v\u0091|²\u0002.¼Ø°½ô¥Öß\u0010Í¶wqýD$\u0087Å\u0099\u0080z\u0000\u009fõ#0½·Ìã¥9·3W \u00838\u0016Ð£¢à=ô\r\u0085Æ],\fùcnù\u00adQð#¾";
                     int var5 = "&:[\u0001þ¥v\u0091|²\u0002.¼Ø°½ô¥Öß\u0010Í¶wqýD$\u0087Å\u0099\u0080z\u0000\u009fõ#0½·Ìã¥9·3W \u00838\u0016Ð£¢à=ô\r\u0085Æ],\fùcnù\u00adQð#¾"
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
                        byte var66 = -1;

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
                           long var85 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var66) {
                              case 0:
                                 var28[var10001] = var85;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Integer[11];
                                    String var43 = var11[6];
                                    long var68 = 4099748512713127332L;
                                    String var44 = StringUtils.$(var43);
                                    int var69 = 3 >> 2;
                                    int var10005 = 1;
                                    INVALID_BLOCK = new Enum_C15DB9();
                                    String var45 = var11[8];
                                    long var70 = 4099419421332519784L;
                                    String var46 = CommandException.$(var45);
                                    var10005 = 2 ^ 3;
                                    ABOVE_NOT_EMPTY = new Enum_C15DB9();
                                    String var47 = var11[1];
                                    long var71 = 4099748512713127332L;
                                    String var48 = StringUtils.$(var47);
                                    boolean var87 = true;
                                    OUT_OF_RANGE = new Enum_C15DB9();
                                    String var49 = var11[9];
                                    long var72 = 4099419421332519784L;
                                    String var50 = CommandException.$(var49);
                                    var87 = true;
                                    OUT_OF_WALL_RANGE = new Enum_C15DB9();
                                    String var51 = var11[10];
                                    long var73 = 4099748512713127332L;
                                    String var52 = StringUtils.$(var51);
                                    var87 = true;
                                    INVALID_FACES = new Enum_C15DB9();
                                    String var53 = var11[7];
                                    long var74 = 4099419421332519784L;
                                    String var54 = CommandException.$(var53);
                                    var87 = true;
                                    ENTITIES_BLOCKING = new Enum_C15DB9();
                                    String var55 = var11[4];
                                    long var75 = 4099748512713127332L;
                                    String var56 = StringUtils.$(var55);
                                    int var76 = a<"q">(5093, 3312031908942159131L ^ var20);
                                    var87 = true;
                                    SELF_DAMAGE = new Enum_C15DB9();
                                    String var57 = var11[5];
                                    long var77 = 4099419421332519784L;
                                    String var58 = CommandException.$(var57);
                                    int var78 = a<"q">(640, 6317604579293301882L ^ var20);
                                    var87 = true;
                                    DAMAGE_RATIO = new Enum_C15DB9();
                                    String var59 = var11[2];
                                    long var79 = 4099748512713127332L;
                                    String var60 = StringUtils.$(var59);
                                    int var80 = a<"q">(3950, 8615423711085068690L ^ var20);
                                    var87 = true;
                                    CROSSHAIR_PRIORITY = new Enum_C15DB9();
                                    String var61 = var11[0];
                                    long var81 = 4099419421332519784L;
                                    String var62 = CommandException.$(var61);
                                    int var82 = a<"q">(22671, 5439907117408605808L ^ var20);
                                    var87 = true;
                                    DAMAGE_PRIORITY = new Enum_C15DB9();
                                    String var63 = var11[3];
                                    long var83 = 4099748512713127332L;
                                    String var64 = StringUtils.$(var63);
                                    int var84 = a<"q">(829, 6199464799030480324L ^ var20);
                                    var87 = true;
                                    SUCCESS = new Enum_C15DB9();
                                    long var29 = 4099266683173950358L;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var85;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "½«\n\f\u008d\u001e]xÞâÊà¼4³\u0006";
                                 var5 = "½«\n\f\u008d\u001e]xÞâÊà¼4³\u0006".length();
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
                           var66 = 0;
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

                  var16 = "ÚÐ#(ÈDaë\u0088P¢l\u00926µÂd0|^\u001e\u0005ÚÄ\u0010Ï/Í*ûò³\u008d\u0017y\u0099àDù;õ";
                  var18 = "ÚÐ#(ÈDaë\u0088P¢l\u00926µÂd0|^\u001e\u0005ÚÄ\u0010Ï/Í*ûò³\u008d\u0017y\u0099àDù;õ".length();
                  var15 = 24;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13851;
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
            throw new RuntimeException("org/rusherhack/client/impl/Enum_C15DB9", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_C15DB9" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 12;
               case 1 -> 20;
               case 2 -> 63;
               case 3 -> 18;
               case 4 -> 62;
               case 5 -> 61;
               case 6 -> 39;
               case 7 -> 15;
               case 8 -> 32;
               case 9 -> 21;
               case 10 -> 10;
               case 11 -> 14;
               case 12 -> 24;
               case 13 -> 7;
               case 14 -> 48;
               case 15 -> 42;
               case 16 -> 46;
               case 17 -> 1;
               case 18 -> 2;
               case 19 -> 59;
               case 20 -> 54;
               case 21 -> 3;
               case 22 -> 4;
               case 23 -> 47;
               case 24 -> 51;
               case 25 -> 28;
               case 26 -> 19;
               case 27 -> 52;
               case 28 -> 40;
               case 29 -> 55;
               case 30 -> 30;
               case 31 -> 5;
               case 32 -> 35;
               case 33 -> 25;
               case 34 -> 8;
               case 35 -> 37;
               case 36 -> 58;
               case 37 -> 53;
               case 38 -> 11;
               case 39 -> 22;
               case 40 -> 60;
               case 41 -> 49;
               case 42 -> 41;
               case 43 -> 44;
               case 44 -> 26;
               case 45 -> 33;
               case 46 -> 27;
               case 47 -> 45;
               case 48 -> 57;
               case 49 -> 13;
               case 50 -> 0;
               case 51 -> 43;
               case 52 -> 38;
               case 53 -> 17;
               case 54 -> 29;
               case 55 -> 36;
               case 56 -> 56;
               case 57 -> 31;
               case 58 -> 34;
               case 59 -> 23;
               case 60 -> 6;
               case 61 -> 16;
               case 62 -> 9;
               default -> 50;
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
      e[0] = "zK|MA\nfQ~\u0011[\u001evR5\u0000_\u0016pWoMZ\u0012eU5ү";
      e[1] = "$e@}F?\r\\\\gDc\u0017HLd\u000fr\u0013@JaU?\u0016D_c\u000fӝD";
      e[2] = "\u0019j{\f\u001e\r\u0005pyP\u0004\u0019\u0015s2A\u0003\n\u00136iV\u0005\u0014\u00056OV\u001e\u0011\u0018\u007fIV\u0005\u0014\u0005";
      e[3] = "<D\u0003 8g7K\u0012oE\u007f$L\u001b&";
      e[4] = "?\u001dZ\u001d\u0012}#\u0007XA\bi3\u0004\u0013P\u000fz5A^\\\re1\u0001Y\u001d\u0005p3\nMG\tg>\u001c\u0013p\u000fe=\u000eSW%p3\nMG\tg>";
      e[5] = "d[t#\u0003\bMbh9\u0001TWvx:JES~~?\u0010\bVzk=JӪ\u0004";
      e[6] = "\u001365LT^\u00189$\u0003?\\\f:";
      e[7] = "o6U,S#d9Dc>#d$P";
      e[8] = "mXGC\u001aqfWV\f{\u007fm\\RV";
      e[9] = "iNu\u000f#f?LxkGBD;N'UJI:Tku4l\u0011&\u0002#6a";
      e[10] = ",\rJaP3z\u000fG\u00054\u0007\u000e}k^4Z,\rJaP3z\u000fG";
      e[11] = "&,Y r\u0007p.TDƿns-[+5\np+D M";
      e[12] = "mG\u001e\u0000\u0011r;E\u0013dgQC\"?3h\\X+?!vGU|\u001b_B\u007f;\u0015M]O";
      e[13] = "=W!\u0018!\u0006kU,|U5\u00137\u0016<W.\u000e;\u0015&_(\u000e-\u0011-\u001e\u0006o\u0000)CwPm\r";
      e[14] = "\u0007\u000eM\u0003{dQ\f@g\u0003P2bf)\u0013R'qe0\u001eD(zlg-6\u0002Q\u001e\u000e{4\u000f";
      e[15] = "b#V\u0001Mg4![e>GNQu(%VQY}?3RZ\u0018S^\u001ej4q\u0005\\\u0013";
      e[16] = "'|3]P\u001dq~>9Гtr}1V\u0017\u0010q{.]";
      e[17] = "Af2iiD\u0012 rw\u000f\u0016x 7g`S\u0011qt|3:Bb3tfS\u0013!('\u000f";
      e[18] = "](ao <\u000b*l\u000b^\u0013jZIJS\u0002~WJ@\\U](ao <\u000b*l";
      e[19] = "hk\u001dEQa8xMC4`=aZNspT8FEO|*l\\\u001aH\u001en}[L]w?>@\u001f4\":?AFKr)oG#";
      e[20] = "I:U\u0005M\u0002\u001f8Xa?-|@e ?0wK}&9(aGva\u001bPLe\u0006\bMRA";
      e[21] = "tQN]ml.\u000fLTQ\u007fOVS\u0018>:&\u0007\u0010\u0003mSu\u0014W\u000b8:$WLXQ";
      e[22] = "X!1vu2\u000e#<\u0012\r\u0006mM\u001a\\\u001d\u0001x\\\u0012_J2\nv9-#d\b{";
      e[23] = "8--\u007f\u0014:n/ \u001bg\u001a\u0014_\u000eV|\t\u0018J\u0000\\+:jz%$Blhw";
      e[24] = "@R\u0000YA\u0003\u0016P\r=?,w (|2=g 'p%j@R\u0000YA\u0003\u0016P\r";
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
               var12 = b(599498417023549L, 0L);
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
               var23 = b(599498417023549L, 0L);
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
               var23 = b(599498417023549L, 0L);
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
         if (var8 != 245 && var8 != 'T' && var8 != 'I' && var8 != 'M') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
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
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_C15DB9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
