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
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_7CFFA3 extends Module {
   public final BooleanSetting ȿ;
   public static Module_7CFFA3 Έ;
   public final BooleanSetting ү;
   private float կ;
   private float ɡ;
   private static final long a = C_D10D50.a(-6164178256293718541L, -8408930117213210135L, MethodHandles.lookup().lookupClass()).a(205348241036106L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[22];
   private static final String[] g = new String[22];

   public Module_7CFFA3() {
      long var1 = a ^ 2856087164184L;
      int var10001 = 4 ^ 5;
      short var10010 = 5152;
      long var10011 = 1361466885833690794L ^ var1;
      String var9 = C_50E836.ˤ("OZiTi\\r[n");
      short var12 = 22923;
      long var10012 = 1861911087861646080L ^ var1;
      var10012 = 4660156652954556820L;
      super(var9, "Control global rotation settings", ModuleCategory.CLIENT);
      short var13 = 26464;
      var10012 = 3967347799963270637L ^ var1;
      var10012 = 4660044958625348634L;
      String var14 = C_50E836.ˤ("PZkP[\\e");
      short var22 = 21970;
      long var10013 = 4334604642978516828L ^ var1;
      var10013 = 4659662925262294019L;
      String var23 = "Fix rotations on strict servers like 2b2t";
      int var28 = 4 ^ 5;
      int var10015 = 4 ^ 5;
      long var10014 = 4659866588282505323L;
      this.ү = new BooleanSetting(var14, var23, Boolean.valueOf((boolean)var28));
      var10010 = 17811;
      var10011 = 384523496147279644L ^ var1;
      var10011 = 4660044958625348634L;
      String var11 = C_50E836.ˤ("eqT~P[\\e");
      short var17 = 28413;
      var10012 = 451405873378260081L ^ var1;
      var10012 = 4659662925262294019L;
      String var18 = "Fix block placements while your rotations are being spoofed";
      int var26 = 3 >> 2;
      boolean var30 = true;
      var10013 = 4659866588282505323L;
      this.ȿ = new BooleanSetting(var11, var18, Boolean.valueOf((boolean)var26));
      long var10007 = 4660319087414678917L;
      this.կ = -999.0F;
      long var10005 = 4660006867985620055L;
      this.ɡ = -999.0F;
      long var10003 = 4659602878164366433L;
      Έ = this;
      boolean var4 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var5 = true;
      int var6 = 5 >> 3;
      boolean var7 = true;
      var10005 = 4659949128658447764L;
      var3[var6] = this.ү;
      c<"c">(this, var3, 4660282733041615861L, var1);
   }

   static {
      b();
      long var0 = a ^ 37387489560851L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "[ý*\u0091 H\u0089¨pN\u001b\u009fÛíÉó\u008cBÆÓõs)WuT\u0085Wx\u009f:øûÍ\u0088/$\u0019¿9]à()÷¤Iä\u0084¿á[\u0083\u0084ßNÜ/yÁF\u0099 Ç\u0016¹d\u001cbB¼^ \u0099¦sÔ\u0000\u009cÿyÞÓÄ\u007fÆ\n\f\u0014¥\u00ad\u001c¥TJ¦ðêú*ø}pû\u001c` \u008e5éVI\u0088À>â\u000f@nÅ\tÉ\u001d×¶\u008cÃ¼$I\"%ñA\u00848\u0089\u0015±\u009d\u007fö=f\f¾k\u0019\u0013yy\u0005l¸\u008cõ?\\ð^òÜc\u0014Ã;pP\u0091\u0089\u0095§E#¶-ïo~\u001eÂ@\u000e4k£ØB\u0010\u0018\u001eB\u0016\u009ev´\f\u0018ì´`l\u0010½^£æ·\u0019\rq\u0013\u0003ý¸Åü\u0094;";
      int var8 = "[ý*\u0091 H\u0089¨pN\u001b\u009fÛíÉó\u008cBÆÓõs)WuT\u0085Wx\u009f:øûÍ\u0088/$\u0019¿9]à()÷¤Iä\u0084¿á[\u0083\u0084ßNÜ/yÁF\u0099 Ç\u0016¹d\u001cbB¼^ \u0099¦sÔ\u0000\u009cÿyÞÓÄ\u007fÆ\n\f\u0014¥\u00ad\u001c¥TJ¦ðêú*ø}pû\u001c` \u008e5éVI\u0088À>â\u000f@nÅ\tÉ\u001d×¶\u008cÃ¼$I\"%ñA\u00848\u0089\u0015±\u009d\u007fö=f\f¾k\u0019\u0013yy\u0005l¸\u008cõ?\\ð^òÜc\u0014Ã;pP\u0091\u0089\u0095§E#¶-ïo~\u001eÂ@\u000e4k£ØB\u0010\u0018\u001eB\u0016\u009ev´\f\u0018ì´`l\u0010½^£æ·\u0019\rq\u0013\u0003ý¸Åü\u0094;"
         .length();
      char var5 = 'H';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "3\u008e~ôª)OÂða%Äó\u0092\u0002{w`1²\u0084\u0087oÞ@º\u0087ØÉ\u0019;\u008e>=¸\u0096,ÛS+\u0002g\u008f\u0011$\u0001\rì\bîX\u0086\u008e\u0092Ç§_\u0005\u001d5(|ÛóÕ\u0005\u00adÑ³¾pØ/J\u0012# \u009e Eã.ÄMþç~~\u0004";
                  var8 = "3\u008e~ôª)OÂða%Äó\u0092\u0002{w`1²\u0084\u0087oÞ@º\u0087ØÉ\u0019;\u008e>=¸\u0096,ÛS+\u0002g\u008f\u0011$\u0001\rì\bîX\u0086\u008e\u0092Ç§_\u0005\u001d5(|ÛóÕ\u0005\u00adÑ³¾pØ/J\u0012# \u009e Eã.ÄMþç~~\u0004"
                     .length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23073;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7CFFA3", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7CFFA3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 41;
               case 1 -> 62;
               case 2 -> 63;
               case 3 -> 49;
               case 4 -> 2;
               case 5 -> 9;
               case 6 -> 51;
               case 7 -> 47;
               case 8 -> 29;
               case 9 -> 3;
               case 10 -> 12;
               case 11 -> 10;
               case 12 -> 1;
               case 13 -> 13;
               case 14 -> 58;
               case 15 -> 42;
               case 16 -> 26;
               case 17 -> 31;
               case 18 -> 14;
               case 19 -> 25;
               case 20 -> 34;
               case 21 -> 32;
               case 22 -> 20;
               case 23 -> 4;
               case 24 -> 8;
               case 25 -> 39;
               case 26 -> 6;
               case 27 -> 36;
               case 28 -> 17;
               case 29 -> 57;
               case 30 -> 56;
               case 31 -> 37;
               case 32 -> 60;
               case 33 -> 61;
               case 34 -> 40;
               case 35 -> 18;
               case 36 -> 43;
               case 37 -> 33;
               case 38 -> 0;
               case 39 -> 44;
               case 40 -> 28;
               case 41 -> 54;
               case 42 -> 52;
               case 43 -> 7;
               case 44 -> 50;
               case 45 -> 59;
               case 46 -> 11;
               case 47 -> 53;
               case 48 -> 48;
               case 49 -> 27;
               case 50 -> 22;
               case 51 -> 21;
               case 52 -> 38;
               case 53 -> 55;
               case 54 -> 45;
               case 55 -> 19;
               case 56 -> 15;
               case 57 -> 46;
               case 58 -> 24;
               case 59 -> 30;
               case 60 -> 35;
               case 61 -> 16;
               case 62 -> 23;
               default -> 5;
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
      f[0] = ")R\u001b\u0017n@5H\u0019KtT%KRZp\\#N\b\u0017}E/\u000e\u001a\\}A3R\u0019\u0017qZ\"U\u0010\\2x)D\tUyv'T\u0019^sG?";
      f[1] = "\u0012\u0015\u001d|my\u000e\u000f\u001f wm\u001e\fT1se\u0018\t\u000e|va\r\u000bTԆ";
      f[2] = "\u0001L~a\"L\u001dV|=8X\rU7,?K\u000b\u0010j*$M\u0007P~a\u0012V\u0001R|.>j\u000bJm&>^";
      f[3] = "(]\u000e\u0000ze#R\u001fO\u0016f-P\u001d\u0000:";
      f[4] = boolean.class;
      g[4] = "java/lang/Boolean";
      f[5] = float.class;
      g[5] = "java/lang/Float";
      f[6] = "]\u001b|#\u001cNA\u0001~\u007f\u0006ZQ\u00025n\u0002RW\u0007o#\u000fK[G}h\u000fOG\u001b~#\u0003TV\u001cwh@v]\rna\u000b";
      f[7] = "/g\u001cI^%\u0006^\u0000S\\y\u001cJ\u0010P\u0017h\u001bY\u0016\u0015Jn\u0000_\u001aU^%'N\u0007OPe\u0013\u0010";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "&R/^wt:H-\u0002m`*Kf\u0013ih,N<^ρ";
      f[10] = "\b+7j-S\u0003$&%PK\u0010#/l";
      f[11] = "e{NiiAyaL5sUib\u0007$tFo'L1~Z~'Z2yGi{@%~\u001aY|K4xFckL5YUyl";
      f[12] = "{c${Dspl54%}{g1n";
      f[13] = ",\\C\u0002j}-T\u0014=SU]kha\u0018!fK\u0011Ot n\u001c";
      f[14] = "8o\",\r\u000ea';z|ԛ\u0001e';F\u00059;c!\u001b";
      f[15] = "R\b\u0015d\u0007RT\u001fGrcM\u0003\rJq\u001fZ\u00149Fv\u001fV\b\rP\n^Z\u001e\tQ0\u0019\n\u0011\b+7\u001aE\n\u0007Gn\rRRb";
      f[16] = "\u0014^i\u001e(HM\u0016pHYҝ-Vk\n9\u0000@\u0000}Hh";
      f[17] = "\u0010\"O1a\\\u0017:F(\u000b@C/Y7LP*p\u001agq\u0005\u001b/Xch>\u0010\"O1a\\\u0017:F(\u000b";
      f[18] = "4\fkh\u0018\u001d6\u001e+~zˊ\n\\8k\u0013E6\u0002h4\u0000&5\t=m\u0019\u001akYb~z";
      f[19] = "\u0019+\u0005;Z\u0018@c\u001cm+ȃ !\u0000,\u0011\u0013\u0018\u007fD6L";
      f[20] = "!j2;y]s+*}\u001f\u000e\u001e(*lvA\"vz3e\"!}/j|\u001e\u007f-py\u001f";
      f[21] = "vi Q\u001c0/!9\u0007mςOaoD\u00063=8']P";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(867311660104104L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(867311660104104L, 0L);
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
               var23 = j(867311660104104L, 0L);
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
         if (var8 != 'z' && var8 != 'm' && var8 != 186 && var8 != 194) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_7CFFA3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
