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
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.local.LocalAccess;

public final class C_7E2B77 extends TextHudElement {
   private static final long e = C_D10D50.a(-7076288007605280628L, -3879913541995870274L, MethodHandles.lookup().lookupClass()).a(238365933437741L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Long[] u;
   private static final Map v;
   private static final Object[] I = new Object[21];
   private static final String[] J = new String[21];

   public C_7E2B77() {
      long var1 = e ^ 92606382848419L;
      short var10000 = 11696;
      long var10001 = 5019870396022474510L ^ var1;
      short var10003 = 18079;
      long var10004 = 606281560044940322L ^ var1;
      super(C_7B66BF.Ӿ(";p\\u001Bz\\u0004l"));
      long var10002 = 3873737972588879000L;
      String var3 = EnchantReference.$("Current memory usage of the game");
      var10002 = 3874193484950686973L;
      this.setDescription(var3);
   }

   private long ч(long var1) {
      long var3 = e ^ 675479795499L;
      return var1 / e<"b">(12952, 846108585682190473L ^ var3) / e<"b">(28969, 5140586636272337722L ^ var3);
   }

   @Override
   public String getText() {
      long var1 = e ^ 47754029316626L;
      long var10000 = -5300126258749406546L;
      Runtime var10 = Runtime.getRuntime();
      long var10001 = -5299949361785951378L;
      long var3 = var10.maxMemory();
      var10000 = -5300126258749406546L;
      Runtime var12 = Runtime.getRuntime();
      var10001 = -5299251809883601140L;
      long var5 = var12.totalMemory();
      var10000 = -5300126258749406546L;
      Runtime var14 = Runtime.getRuntime();
      var10001 = -5299356005924500385L;
      long var7 = var14.freeMemory();
      var5 -= var7;
      short var15 = 29615;
      var10001 = 5571007853287152289L ^ var1;
      var10001 = -5299271744466035609L;
      String var16 = C_7B66BF.Ӿ("<enc:a538a7f>");
      int var10003 = 1;
      Object[] var21 = new Object[3];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var10005 = 1;
      long var10004 = var5 * e<"b">(15078, 3668374028407391695L ^ var1) / var3;
      long var27 = -5300059852627135085L;
      var21[var10003] = var10004;
      var10003 = 3 >> 1;
      var10005 = 3 >> 1;
      long var10006 = -5299151556555328809L;
      var10004 = this.ч(var5);
      long var29 = -5300059852627135085L;
      var21[var10003] = var10004;
      boolean var30 = true;
      var10006 = -5299151556555328809L;
      var10004 = this.ч(var3);
      long var31 = -5300059852627135085L;
      var21[2] = var10004;
      return q<"Æ">(var16, var21, -5299095099457762665L, var1);
   }

   static {
      l();
      long var11 = e ^ 133191375059766L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "ò\u0007\u0017ñ§ÛT»G{Q\u0085ý\u008dvH\u009e\u009e\u001cÜ°\t\u001a÷X\u0083I\u0011{\u009dËU$\u0001g]½ï÷T\u0094\u0000\u0011\u0098?¥µH@$¥\u0095'ò\u0017\u00846@T¾vÁû\u0018\u0096MGÑoX¿M.¶Ïý;\u000b\u0087Ø¨\u008d>\u0017\t;S\u0092éÝ×'ÁA\u0002ò\u0019>âð\u001dh`ÈP3k0\u0005\u0090°(n\u0010\\.\u008fÇ¯~`\u0081ÇGü_\u0015ËvS";
      int var19 = "ò\u0007\u0017ñ§ÛT»G{Q\u0085ý\u008dvH\u009e\u009e\u001cÜ°\t\u001a÷X\u0083I\u0011{\u009dËU$\u0001g]½ï÷T\u0094\u0000\u0011\u0098?¥µH@$¥\u0095'ò\u0017\u00846@T¾vÁû\u0018\u0096MGÑoX¿M.¶Ïý;\u000b\u0087Ø¨\u008d>\u0017\t;S\u0092éÝ×'ÁA\u0002ò\u0019>âð\u001dh`ÈP3k0\u0005\u0090°(n\u0010\\.\u008fÇ¯~`\u0081ÇGü_\u0015ËvS"
         .length();
      char var16 = '0';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = e(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            f = var20;
            o = new String[3];
            v = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "Ñ\u0095%\u0094Ñe£´°Î\u001fþÊø&\u0002 îDÍÌ¹Ø\u0017";
            int var5 = "Ñ\u0095%\u0094Ñe£´°Î\u001fþÊø&\u0002 îDÍÌ¹Ø\u0017".length();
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
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            q = var6;
            u = new Long[3];
            return;
         }

         var16 = var17.charAt(var15);
      }
   }

   private static String e(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24440;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_7E2B77", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7E2B77" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18782;
      if (u[var3] == null) {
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
         long var5 = q[var3];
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
         Object[] var9 = (Object[])v.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_7E2B77", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         u[var3] = var15;
      }

      return u[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7E2B77" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (J[var4] != null) {
         return var4;
      } else {
         Object var5 = I[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 56;
               case 2 -> 27;
               case 3 -> 42;
               case 4 -> 43;
               case 5 -> 63;
               case 6 -> 38;
               case 7 -> 49;
               case 8 -> 29;
               case 9 -> 50;
               case 10 -> 36;
               case 11 -> 32;
               case 12 -> 2;
               case 13 -> 10;
               case 14 -> 14;
               case 15 -> 8;
               case 16 -> 47;
               case 17 -> 23;
               case 18 -> 15;
               case 19 -> 11;
               case 20 -> 62;
               case 21 -> 33;
               case 22 -> 25;
               case 23 -> 34;
               case 24 -> 48;
               case 25 -> 12;
               case 26 -> 16;
               case 27 -> 7;
               case 28 -> 28;
               case 29 -> 35;
               case 30 -> 22;
               case 31 -> 61;
               case 32 -> 4;
               case 33 -> 26;
               case 34 -> 20;
               case 35 -> 40;
               case 36 -> 6;
               case 37 -> 41;
               case 38 -> 57;
               case 39 -> 44;
               case 40 -> 54;
               case 41 -> 3;
               case 42 -> 58;
               case 43 -> 52;
               case 44 -> 1;
               case 45 -> 24;
               case 46 -> 51;
               case 47 -> 55;
               case 48 -> 60;
               case 49 -> 39;
               case 50 -> 5;
               case 51 -> 46;
               case 52 -> 9;
               case 53 -> 21;
               case 54 -> 59;
               case 55 -> 13;
               case 56 -> 30;
               case 57 -> 19;
               case 58 -> 37;
               case 59 -> 45;
               case 60 -> 53;
               case 61 -> 17;
               case 62 -> 0;
               default -> 18;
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

            J[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      I[0] = "\t\u0001\u001aX\u001b+\u0015\u001b\u0018\u0004\u0001?\u0005\u0018S\u0015\u00057\u0003\u001d\tX\b.\u000f]\u001b\u0013\b*\u0013\u0001\u0018X\u0001+\u0002]5\u0003\r\u001b\n\u0016\u0010\u0013\u0007*";
      I[1] = "s\u000e~l<\u0010x\u0001o#A\bk\u0006fj";
      I[2] = void.class;
      J[2] = "java/lang/Void";
      I[3] = "jQYn\u0018;vK[2\u0002/fH\u0010#\u0006'`MJn\u000b>l\rX%\u000b:pQ[n\t!hN_.\u000e`dQYn/ fK_.\u001e\u001c`E[2\u000f fF";
      I[4] = "b\"mlr\u0011i-|#\u000e\bf7r`9";
      I[5] = long.class;
      J[5] = "java/lang/Long";
      I[6] = "C\u0000\u0004\u0016\u0005^_\u001a\u0006J\u001fJO\u0019M[\u001bBI\u001c\u0017\u0016\u001eF\\\u001eMù";
      I[7] = "]Q>uq,AK<)k8QHw8o0WM-uj4BOwſ";
      I[8] = "zl\u001a72 \u000fL\u00118#onB\u001a3'5\u001a";
      I[9] = "f'.VO#m(?\u0019- b!";
      I[10] = "h=\u0006POsc2\u0017\u001f.}h9\u0013E";
      I[11] = "\u0012o\u00076/zX1Ws^mS9\u0007O3fN.\u001b\neeW/\u000ec1n\u0019dj";
      I[12] = "}z^986.wT'ZӱA#T9=hzjT%g\u0007xvT25<1vHhZ";
      I[13] = "[8tJJ:\u0011f$\u000f;?\u0007\u007fp\u0012~.\u0005dc\u0007;x\u0006}b\u0012R,\r3)v";
      I[14] = "[si[1(\n.rW\u000eљf)sCur\u000f}x\r>\u0016]tkFj\u007f\t\u007f%\r\u000e";
      I[15] = "jeE\\\u0017k#eY\u0006x>4sLR\u0004PjeE\\\u0017k#eY\u0006xm5dHE\u0017a4g\u0011;A<?nF\u0000\b<#4)";
      I[16] = "21UD0Ixo\u0005\u0001A_dvb\u0005'LhoUxz\u000bd6I\u00010U4s8";
      I[17] = "47LZ:\u0003g9\u001fR_Cc4_U\u0018S\nkDF$Yc?O\bo=47LZ:\u0003g9\u001fR_";
      I[18] = "\u000eow\u000b!i\u0006\"~e5kB\u0012\"\u001e%|_&3\u0004)`>g#\t)i\u0005.#\u0015s\u0006\u0007'+\u001c\u007ff]nv\u0006N";
      I[19] = "\u000eC}\u000bLbD\u001d-N=~\\\bUZX|O\t\u0010\f[eN\u001cyXP+\u0005x";
      I[20] = "\u0015Lo759\u001eA#7Xy/\u001eqb?:\u0014Wq~eU\u0016Kqi7n_Km3X";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = I[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(J[var4]);
            I[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = I[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = J[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               I[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     I[var4] = var13;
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
               var12 = T(740800872434645L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = I[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = J[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               I[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(740800872434645L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     I[var4] = var19;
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
               var23 = T(740800872434645L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 204 && var8 != 254 && var8 != 'j' && var8 != 208) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite q(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7E2B77" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
