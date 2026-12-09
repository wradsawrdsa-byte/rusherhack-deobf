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
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public enum Enum_05CC1F {
   CRYSTAL_DISTANCE,
   DAMAGE,
   HEALTH,
   DAMAGE_RATIO,
   ANGLE,
   DISTANCE;

   // $VF: synthetic field
   private static final Enum_05CC1F[] խ;
   private static final long a = C_D10D50.a(-1960308704332662978L, 1905245726271629117L, MethodHandles.lookup().lookupClass()).a(32179995467972L);
   private static final long b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 3978475861295L;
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
      String var10 = "m_Óp\u0082Ã\u0015)W\u0010Æ\u0081Åy^òÊ\u001c\u008d± &\u0001ñ\u0010j%\u0081¶#3!ÍÃ(u±£\u0094\\\u009a\u001083N3ÙÛ\u0005\u00020ão\u00036¢d}\b\u009b\u001f'\u0006\u0015|<³";
      int var12 = "m_Óp\u0082Ã\u0015)W\u0010Æ\u0081Åy^òÊ\u001c\u008d± &\u0001ñ\u0010j%\u0081¶#3!ÍÃ(u±£\u0094\\\u009a\u001083N3ÙÛ\u0005\u00020ão\u00036¢d}\b\u009b\u001f'\u0006\u0015|<³"
         .length();
      char var9 = 24;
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
                     long var2 = -8265881184925464445L;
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
                     String var32 = var5[5];
                     long var45 = 1474668329869967862L;
                     String var33 = StringCapture.$(var32);
                     int var46 = 3 ^ 3;
                     int var10005 = 1;
                     ANGLE = new Enum_05CC1F();
                     String var34 = var5[3];
                     long var47 = 1472732249158631743L;
                     String var35 = DrawMode.$(var34);
                     var10005 = 3 & 5;
                     DAMAGE = new Enum_05CC1F();
                     String var36 = var5[1];
                     long var48 = 1474668329869967862L;
                     String var37 = StringCapture.$(var36);
                     boolean var53 = true;
                     DAMAGE_RATIO = new Enum_05CC1F();
                     String var38 = var5[0];
                     long var49 = 1472732249158631743L;
                     String var39 = DrawMode.$(var38);
                     var53 = true;
                     CRYSTAL_DISTANCE = new Enum_05CC1F();
                     String var40 = var5[2];
                     long var50 = 1474668329869967862L;
                     String var41 = StringCapture.$(var40);
                     var53 = true;
                     DISTANCE = new Enum_05CC1F();
                     String var42 = var5[4];
                     long var51 = 1472732249158631743L;
                     String var43 = DrawMode.$(var42);
                     var53 = true;
                     HEALTH = new Enum_05CC1F();
                     long var21 = 1472835325550247604L;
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

                  var10 = "Cì@\u0004´\u0098ï\u0010\bE\u0083ó64*ò6";
                  var12 = "Cì@\u0004´\u0098ï\u0010\bE\u0083ó64*ò6".length();
                  var9 = '\b';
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
               case 0 -> 48;
               case 1 -> 54;
               case 2 -> 5;
               case 3 -> 50;
               case 4 -> 59;
               case 5 -> 3;
               case 6 -> 12;
               case 7 -> 37;
               case 8 -> 47;
               case 9 -> 22;
               case 10 -> 39;
               case 11 -> 18;
               case 12 -> 34;
               case 13 -> 30;
               case 14 -> 51;
               case 15 -> 26;
               case 16 -> 21;
               case 17 -> 60;
               case 18 -> 53;
               case 19 -> 7;
               case 20 -> 27;
               case 21 -> 63;
               case 22 -> 36;
               case 23 -> 10;
               case 24 -> 16;
               case 25 -> 23;
               case 26 -> 57;
               case 27 -> 1;
               case 28 -> 31;
               case 29 -> 6;
               case 30 -> 38;
               case 31 -> 29;
               case 32 -> 46;
               case 33 -> 41;
               case 34 -> 42;
               case 35 -> 17;
               case 36 -> 58;
               case 37 -> 0;
               case 38 -> 52;
               case 39 -> 9;
               case 40 -> 43;
               case 41 -> 45;
               case 42 -> 14;
               case 43 -> 49;
               case 44 -> 40;
               case 45 -> 4;
               case 46 -> 33;
               case 47 -> 44;
               case 48 -> 56;
               case 49 -> 15;
               case 50 -> 28;
               case 51 -> 8;
               case 52 -> 11;
               case 53 -> 61;
               case 54 -> 62;
               case 55 -> 19;
               case 56 -> 2;
               case 57 -> 20;
               case 58 -> 35;
               case 59 -> 13;
               case 60 -> 32;
               case 61 -> 55;
               case 62 -> 25;
               default -> 24;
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
      c[0] = "7v f\u0013^+l\":\tJ;oi+\rB=j3f\bF(hiՔ";
      c[1] = ":R}=*\u0017\u0013ka'(K\t\u007fq$cZ\rww!9\u0017\bsb#cԥZ";
      c[2] = "i/9-z\u0016u5;q`\u0002e6p`g\u0011cs=le\u000eg3:-i\u0011a(3ff\u0017(\u000e*qa\ra\u001e?s|\u0016t8";
      c[3] = "YVal:vRYp#GnA^yj";
      c[4] = "bs'\\sQ~i%\u0000iEnjn\u0011mMho4\\`Td/2\u0017o@hsn6sEzL/\u0016d";
      c[5] = "b\u001c38NVi\u0013\"w%T}\u0010";
      c[6] = "n5s\u0015MXe:bZ Xe'v";
      c[7] = "l-\u0018$\u0014xE\u0014\u0004>\u0016$_\u0000\u0014=]5[\b\u00128\u0007x^\f\u0007:]Պ\f";
      c[8] = "]\u0000fQ>LV\u000fw\u001e_B]\u0004sD";
      c[9] = "\t\u000b{'l+\u0006\f\u007f\u001bB\u001a%!RV\u000e:\u0003\u000e!yv5\u0004\n";
      c[10] = "J\u0011NDt\u0017E\u0016Jxճo\u001e\u0012F@r\tXBR\n";
      c[11] = "hs,?H^gt(\u0003fgZL\u0003Eak\u0001y)e\u0016Dyv.a";
      c[12] = "TTu\u0011K&S\u0003j\u000eqtm\u0003)UN\"S\u0004\u007f\u0013HXW\u0004+U\u000bfPRmSq";
      c[13] = "W-1R8V\\=jRBO\u00055,R\u0005_lm(\u0006rP\n7m\u0002~1Vln\u00008\u000fQ:(\u0006B\n\u00101<E%\u0001\u0000j<?";
      c[14] = "[JbD\u001e<TMfx7\u001ecrX18\u0013~h_$5\u0002yd\u0004\u0011\u001f\"\u000eK|\u001e\u0018&";
      c[15] = "xVke3BwQoY\u0018|^q@Y8Yw\to!7^s";
      c[16] = "\u0012\u001acTh@\u0011\u001b1N\u0010\u001d)\u00190\u000e/K\u0017\u001efH)1\u0013\u001e2\u000ej\u000f\u0014Ht\b\u0010";
      c[17] = "\u001f&\u0016W\u0001w\u0010!\u0012k#B?\u0001,+cf\u0015#L\t\u001bi\u0012'";
      c[18] = "0\u0005upqv?\u0002qLҹ\u000ed\u0006}twh\"Vi>\u0013";
      c[19] = "tE_\t)\u0002{B[5\u00073Xovx\u001c TzxrK\u0013~@\u0005W3\u001cyD";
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
               var12 = b(584466824881627L, 0L);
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
               var23 = b(584466824881627L, 0L);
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
               var23 = b(584466824881627L, 0L);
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
         if (var8 != 212 && var8 != 'U' && var8 != 223 && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 219) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_05CC1F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
