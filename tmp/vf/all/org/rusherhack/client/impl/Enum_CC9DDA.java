package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_CC9DDA {
   OUT_OF_RANGE,
   EMPTY_WHITELIST,
   NO_PROFESSION,
   EMPTY_TRADE_LIST,
   ALREADY_CHECKED,
   EMPTY_TRADE_MAP;

   // $VF: synthetic field
   private static final Enum_CC9DDA[] ȸ;
   private static final long a = C_D10D50.a(4587623121153229868L, -4476627746382380317L, MethodHandles.lookup().lookupClass()).a(154835005543605L);
   private static final long b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 139495084684244L;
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
      String var10 = "¸\u0096º\u009b\u0096¡ìyx7ë\u000bÄ\n\u000b\u0082\u0010bá¢Þ\u0004õ36\u0086h³\u008ddQ'à\u0018³¨²Îa¾\u0083f\u0088À\u0085p#?øåößDèsÎÄ²\u0010\u000f\u009bº7Í\u0081!\u00878\u0017\u0014\u0004é.m\u0018";
      int var12 = "¸\u0096º\u009b\u0096¡ìyx7ë\u000bÄ\n\u000b\u0082\u0010bá¢Þ\u0004õ36\u0086h³\u008ddQ'à\u0018³¨²Îa¾\u0083f\u0088À\u0085p#?øåößDèsÎÄ²\u0010\u000f\u009bº7Í\u0081!\u00878\u0017\u0014\u0004é.m\u0018"
         .length();
      char var9 = 16;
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
                     long var2 = -4405164404273943378L;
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
                     String var32 = var5[4];
                     long var45 = -3339140748540439133L;
                     String var33 = EnchantReference.$(var32);
                     int var46 = 3 ^ 3;
                     int var10005 = 1;
                     ALREADY_CHECKED = new Enum_CC9DDA();
                     String var34 = var5[0];
                     long var47 = -3339346512609133095L;
                     String var35 = ElementBase.$(var34);
                     var10005 = 5 >> 2;
                     NO_PROFESSION = new Enum_CC9DDA();
                     String var36 = var5[3];
                     long var48 = -3339140748540439133L;
                     String var37 = EnchantReference.$(var36);
                     boolean var53 = true;
                     OUT_OF_RANGE = new Enum_CC9DDA();
                     String var38 = var5[5];
                     long var49 = -3339346512609133095L;
                     String var39 = ElementBase.$(var38);
                     var53 = true;
                     EMPTY_TRADE_MAP = new Enum_CC9DDA();
                     String var40 = var5[2];
                     long var50 = -3339140748540439133L;
                     String var41 = EnchantReference.$(var40);
                     var53 = true;
                     EMPTY_TRADE_LIST = new Enum_CC9DDA();
                     String var42 = var5[1];
                     long var51 = -3339346512609133095L;
                     String var43 = ElementBase.$(var42);
                     var53 = true;
                     EMPTY_WHITELIST = new Enum_CC9DDA();
                     long var21 = -3339238485652322833L;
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

                  var10 = "oÚÞÝÈ¡o\u0094\u008f\u0015\u0098\u008aë-ÿä\u0010\u0082H/aW·§ø\u009a,\u009e*É÷ä\u0080";
                  var12 = "oÚÞÝÈ¡o\u0094\u008f\u0015\u0098\u008aë-ÿä\u0010\u0082H/aW·§ø\u009a,\u009e*É÷ä\u0080".length();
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
               case 0 -> 53;
               case 1 -> 36;
               case 2 -> 23;
               case 3 -> 42;
               case 4 -> 51;
               case 5 -> 27;
               case 6 -> 40;
               case 7 -> 26;
               case 8 -> 59;
               case 9 -> 29;
               case 10 -> 13;
               case 11 -> 21;
               case 12 -> 60;
               case 13 -> 24;
               case 14 -> 46;
               case 15 -> 62;
               case 16 -> 39;
               case 17 -> 57;
               case 18 -> 37;
               case 19 -> 25;
               case 20 -> 32;
               case 21 -> 33;
               case 22 -> 52;
               case 23 -> 44;
               case 24 -> 6;
               case 25 -> 0;
               case 26 -> 14;
               case 27 -> 9;
               case 28 -> 41;
               case 29 -> 58;
               case 30 -> 16;
               case 31 -> 17;
               case 32 -> 20;
               case 33 -> 47;
               case 34 -> 54;
               case 35 -> 49;
               case 36 -> 11;
               case 37 -> 63;
               case 38 -> 31;
               case 39 -> 2;
               case 40 -> 56;
               case 41 -> 18;
               case 42 -> 4;
               case 43 -> 50;
               case 44 -> 28;
               case 45 -> 61;
               case 46 -> 3;
               case 47 -> 19;
               case 48 -> 15;
               case 49 -> 35;
               case 50 -> 22;
               case 51 -> 43;
               case 52 -> 12;
               case 53 -> 45;
               case 54 -> 30;
               case 55 -> 8;
               case 56 -> 48;
               case 57 -> 38;
               case 58 -> 5;
               case 59 -> 1;
               case 60 -> 10;
               case 61 -> 55;
               case 62 -> 7;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "V\u0001N\u001dSXJ\u001bLAILZ\u0018\u0007PMD\\\u001d]\u001dH@I\u001f\u0007Ɓ";
      c[1] = "l2C@mcp(A\u001cww`+\n\rs\u007ff.P@~fjnQ\u00071So%I\u000bqbA!W\u000b";
      c[2] = "\u001f%MI\u0013\u0016\u0014*\\\u0006n\u000e\u0007-UO";
      c[3] = "d\b&z\frM1:`\u000e.W%*cE?S-,f\u001frV)9dEǮ\u0004";
      c[4] = "\u0013jB\u0004\u0017\u000f\u000fp@X\r\u001b\u001fs\u000bI\t\u0013\u0019vQ\u0004\u0004\n\u00156CO\u0004\u000e\tj@\u0004\u0006\u0015\u0011uDD\u0001T\u001djB\u0004 \u0014\u001fpDD\u0011(\u0019~@X\u0000\u0014\u001f}";
      c[5] = "m\u0013\u000b]B\u001df\u001c\u001a\u0012)\u001fr\u001f";
      c[6] = "7\u0001L\u0004?\f<\u000e]KR\f<\u0013I";
      c[7] = "L/sP4\u0003e\u0016oJ6_\u007f\u0002\u007fI}N{\nyL'\u0003~\u000elN}Ɵ,";
      c[8] = "~\u001c3.qVu\u0013\"a\u0010X~\u0018&;";
      c[9] = "!\f\u000fPZ\u000f-\nJ6))F?8z1:W2<}# PrLH\u001e\u000b&\u0010@N[";
      c[10] = "xlg/\u0019\u001btj\"In<\u001dNH\u001e|9\u0004NT\rb\"\u0019\u0012$7]\u001f\u007fp(1\u0018";
      c[11] = "\u0007_N&\r\u001e\u0005][90\u0012R\u0001O,w\u0002;Y^:L\u0010\u000bT]\"^l\u0002\u0018C!\f\u001eP\u0000J80P\u0001\u0019U|BR\u0003\fJA";
      c[12] = ">uD\\5\u000f2s\u0001:ȿm>eF]s\u000bnsGA";
      c[13] = "\nti7V\"\u0006r,Q*\u0007`RM\u0016\"\rlQV\u0016*@\nti7V\"\u0006r,";
      c[14] = "\u000b(J\u0007 i\u0007.\u000faWNn\ne6FQ\u007f\u001ay6_BnV\t\u001fdm\f4\u0005\u0019!";
      c[15] = "Gzz\u0002\u0018yK|?do^\"XU3~A3HI3fZ!X\u0004Y\\e\u001c>fUZ ";
      c[16] = "\u007f%\u0015\u0010Dss#Pv9L\u001e\f,8)K\u000b\u001d$;~,<%\rL\u001c :`";
      c[17] = "\u000e\u0004u`&\u0015U\tg!BC7\fyh\"SE^aa;o\u000eHuy~\u001d\\P|`B";
      c[18] = "al\u0003_ExmjF9ȓ\u001aa|\u0001^\u0003|1j\u0000B\u007f";
      c[19] = "N\u001b\u0012|>P\u001b\f\r7SFtP\u0012w3V\u0006\u0002\n~*jM\u0014\u001efo\u0018\u001f\f\u0017\u007fS";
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
               var12 = b(612742236551759L, 0L);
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
               var23 = b(612742236551759L, 0L);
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
               var23 = b(612742236551759L, 0L);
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
         if (var8 != 203 && var8 != 219 && var8 != 'v' && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_CC9DDA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
