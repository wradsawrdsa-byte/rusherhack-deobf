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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public enum Enum_792E51 {
   MD5,
   DERP,
   MORSE_CODE,
   NHACK,
   REVERSE,
   CLASSIC,
   L33T,
   UWU,
   BRAILLE;

   // $VF: synthetic field
   private static final Enum_792E51[] d;
   private static final long a = C_D10D50.a(5773715715307391191L, 6294189285552937986L, MethodHandles.lookup().lookupClass()).a(21744262721702L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map e;
   private static final Object[] f = new Object[23];
   private static final String[] g = new String[23];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 65743261156968L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[9];
      int var17 = 0;
      String var16 = "\u007f\u0089ÃXxR\u009f<\b°zy±û\u0002\u009c\u008e\bÉ\u009c¾÷6\"\u0001E\b\u0004Z\u001e\u0091mÔË\u0090\b[|k;%\u001bNi\b»5Ú\u0081î\u0088\u0018\u0080\b¯.QÁ\u0007>A¨";
      int var18 = "\u007f\u0089ÃXxR\u009f<\b°zy±û\u0002\u009c\u008e\bÉ\u009c¾÷6\"\u0001E\b\u0004Z\u001e\u0091mÔË\u0090\b[|k;%\u001bNi\b»5Ú\u0081î\u0088\u0018\u0080\b¯.QÁ\u0007>A¨"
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
                     e = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "ù\u0014\u0003qÛX.p)r(ú\u0080ª\u009f·Ò÷üß\u008eK$ÁÃ[\u0019Ê¹æ~ìu\u0094\u0007\u0081\u000b\u0015ù\u0082";
                     int var5 = "ù\u0014\u0003qÛX.p)r(ú\u0080ª\u009f·Ò÷üß\u008eK$ÁÃ[\u0019Ê¹æ~ìu\u0094\u0007\u0081\u000b\u0015ù\u0082".length();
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
                        byte var62 = -1;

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
                           long var77 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var62) {
                              case 0:
                                 var28[var10001] = var77;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Integer[7];
                                    String var43 = var11[6];
                                    long var64 = 391615302634540766L;
                                    String var44 = C_86EDD6.p(var43);
                                    int var65 = 3 ^ 3;
                                    int var10005 = 1;
                                    NHACK = new Enum_792E51();
                                    String var45 = var11[8];
                                    long var66 = 391473546568164094L;
                                    String var46 = RenderContext.$(var45);
                                    var10005 = 2 ^ 3;
                                    CLASSIC = new Enum_792E51();
                                    String var47 = var11[2];
                                    long var67 = 391615302634540766L;
                                    String var48 = C_86EDD6.p(var47);
                                    boolean var79 = true;
                                    DERP = new Enum_792E51();
                                    String var49 = var11[0];
                                    long var68 = 391473546568164094L;
                                    String var50 = RenderContext.$(var49);
                                    var79 = true;
                                    BRAILLE = new Enum_792E51();
                                    String var51 = var11[7];
                                    long var69 = 391615302634540766L;
                                    String var52 = C_86EDD6.p(var51);
                                    var79 = true;
                                    MORSE_CODE = new Enum_792E51();
                                    String var53 = var11[5];
                                    long var70 = 391473546568164094L;
                                    String var54 = RenderContext.$(var53);
                                    var79 = true;
                                    L33T = new Enum_792E51();
                                    String var55 = var11[1];
                                    long var71 = 391615302634540766L;
                                    String var56 = C_86EDD6.p(var55);
                                    int var72 = a<"d">(18305, 8397479977774338197L ^ var20);
                                    var79 = true;
                                    REVERSE = new Enum_792E51();
                                    String var57 = var11[3];
                                    long var73 = 391473546568164094L;
                                    String var58 = RenderContext.$(var57);
                                    int var74 = a<"d">(28258, 1831841906176784754L ^ var20);
                                    var79 = true;
                                    MD5 = new Enum_792E51();
                                    String var59 = var11[4];
                                    long var75 = 391615302634540766L;
                                    String var60 = C_86EDD6.p(var59);
                                    int var76 = a<"d">(18234, 5202395770752487467L ^ var20);
                                    var79 = true;
                                    UWU = new Enum_792E51();
                                    long var29 = 389789690309450339L;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var77;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "!ñ}Å&B\u0014\u0091¸\u0011\u009açÙ\u0004Ý\u001c";
                                 var5 = "!ñ}Å&B\u0014\u0091¸\u0011\u009açÙ\u0004Ý\u001c".length();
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
                           var62 = 0;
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

                  var16 = "&Lá\u0005)\u0081A»'ñBAöy\u0000Ä\b3AzÐ\u0005Á\u0001\f";
                  var18 = "&Lá\u0005)\u0081A»'ñBAöy\u0000Ä\b3AzÐ\u0005Á\u0001\f".length();
                  var15 = 16;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4732;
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Enum_792E51", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_792E51" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 30;
               case 1 -> 43;
               case 2 -> 21;
               case 3 -> 20;
               case 4 -> 13;
               case 5 -> 1;
               case 6 -> 2;
               case 7 -> 56;
               case 8 -> 0;
               case 9 -> 8;
               case 10 -> 55;
               case 11 -> 16;
               case 12 -> 45;
               case 13 -> 41;
               case 14 -> 40;
               case 15 -> 33;
               case 16 -> 4;
               case 17 -> 26;
               case 18 -> 3;
               case 19 -> 47;
               case 20 -> 5;
               case 21 -> 24;
               case 22 -> 17;
               case 23 -> 63;
               case 24 -> 52;
               case 25 -> 18;
               case 26 -> 49;
               case 27 -> 36;
               case 28 -> 39;
               case 29 -> 50;
               case 30 -> 10;
               case 31 -> 25;
               case 32 -> 58;
               case 33 -> 28;
               case 34 -> 35;
               case 35 -> 46;
               case 36 -> 61;
               case 37 -> 22;
               case 38 -> 53;
               case 39 -> 37;
               case 40 -> 44;
               case 41 -> 59;
               case 42 -> 38;
               case 43 -> 14;
               case 44 -> 48;
               case 45 -> 11;
               case 46 -> 62;
               case 47 -> 32;
               case 48 -> 23;
               case 49 -> 19;
               case 50 -> 57;
               case 51 -> 51;
               case 52 -> 29;
               case 53 -> 9;
               case 54 -> 12;
               case 55 -> 60;
               case 56 -> 7;
               case 57 -> 15;
               case 58 -> 27;
               case 59 -> 54;
               case 60 -> 6;
               case 61 -> 42;
               case 62 -> 31;
               default -> 34;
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

   private static void a() {
      f[0] = "X\fS'\u00171D\u0016Q{\r%T\u0015\u001aj\t-R\u0010@'\u00044^PFl\u000b R\f\u001a[\u0000*S\u001bFJ\n*C\u001bL}";
      f[1] = "r+{N\u0001_y$j\u0001|Gj#cH";
      f[2] = "\u0015`Ej\u001c/\tzG6\u0006;\u0019y\f'\u00023\u001f|Vj\u00077\n~\fό";
      f[3] = "na`d9\u001cr{b8#\bbx))'\u0000d}sd\"\u0004q\u007f)ĭ";
      f[4] = "l\u0004d[sDE=xAq\u0018_)hB:\t[!nG`D^%{E:č\f";
      f[5] = "B3;5nPk\n'/l\fq\u001e7,'\u001du\u00161)}Pp\u0012$+'ę\"";
      f[6] = "\u0003\u001f\u001ai7t\b\u0010\u000b&\\v\u001c\u0013";
      f[7] = "|4DwOMw;U8\"Mw&A";
      f[8] = "N2m\b\b\u001cE=|Gi\u0012N6x\u001d";
      f[9] = ",a\u0017He\u0005.i\r\u0013\u001b)I]m\u0011z\u000eu~\u001c\u0013r\u0014.";
      f[10] = "NO~{\u000e\u0018\u001eK<\u001b\u001dt\f\\/x\u000f\u001d\r_$\u001bI\u001d\u0015VprH\u001e\u001e5";
      f[11] = "h\fsl?lj\u0004i7AQ\u001f7Q\u000f{|(\u000ew~yt2U";
      f[12] = "Q$j\u0011}\u0010\u000bpu\n\u0002Ukdn\u0010a\u0013\u0002em\u001b\u0002U\u0002}dOkT\u0001v\u0007";
      f[13] = "w\u001ds%omu\u0015i~\u0011W\t5R\u001dPWMFh<rb<D`&)";
      f[14] = "R\u000ev\u001a\ttP\u0006lAwC(&G:w?\t\u0015o\u0007\u0006=\u0001\u000f4";
      f[15] = "\u000b\u00019\u0010M6\t\t#K3\u0003\n[\u001fs\t&K\u0003=\u0002\u000b.QX";
      f[16] = "z>MGz\u0019x6W\u001c\u0004-\fb7\u001ee\u0012#!F\u001cm\bx";
      f[17] = "E\u001bRuJAG\u0013H.4\\\u007fAX)L\u000b\u000f\u0005Hx\u000f";
      f[18] = "u%\u0002$w+w-\u0018\u007f\tκO\u007f\bxqa?;\u0018)2Z";
      f[19] = "\n]pNF\u0012K\tc\u0006}S_VtR:C6\u000exX\u0004A\\We[\u0018-N[h\\CDOXc?ABOC2\u0000\u0000\u0016\\\u000b\t";
      f[20] = "WXE\u0005\u0011oUP_^oD gr<4Sm\u0003^\u001c\f`\u001c\u0001V\u0006W";
      f[21] = "oa@\u000f\u0018fmiZTfR\u0012Za!1\\\u0012Lwl\\v/cD\u001d^~58";
      f[22] = "@z0\u001c\u0010LBr*Gnw R\u000b;*pz!+\u0005\rC\u000b##\u001fV";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(604068703393656L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(604068703393656L, 0L);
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
               var23 = b(604068703393656L, 0L);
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
         if (var8 != 196 && var8 != 163 && var8 != 'S' && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 243) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_792E51" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
