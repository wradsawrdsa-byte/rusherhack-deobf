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
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Enum_1B0193 {
   GRIM,
   LEGIT,
   ANTI,
   TP,
   PACKET,
   NEW_GRIM;

   private static final long a = C_D10D50.a(-1612450642844294708L, 1713303483853510483L, MethodHandles.lookup().lookupClass()).a(221218283416521L);
   private static final long b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 124843066038981L;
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
      String var10 = "tqEå(8Ï\u001c\u0084\u008af$f¾!Ù\b\u009aåÛPöÏ\u009bn\bâ\u0083ßÙö¤y³\bÐ\u009bG\u0000ü-¨\u008b";
      int var12 = "tqEå(8Ï\u001c\u0084\u008af$f¾!Ù\b\u009aåÛPöÏ\u009bn\bâ\u0083ßÙö¤y³\bÐ\u009bG\u0000ü-¨\u008b".length();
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
                     long var2 = 2073303342643465672L;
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
                     long var45 = -4780210852985003780L;
                     String var33 = Notification.$(var32);
                     int var46 = 3 ^ 3;
                     int var10005 = 1;
                     PACKET = new Enum_1B0193();
                     String var34 = var5[3];
                     long var47 = -4778784268454530969L;
                     String var35 = Animation.$(var34);
                     var10005 = 3 & 5;
                     GRIM = new Enum_1B0193();
                     String var36 = var5[0];
                     long var48 = -4780210852985003780L;
                     String var37 = Notification.$(var36);
                     boolean var53 = true;
                     NEW_GRIM = new Enum_1B0193();
                     String var38 = var5[2];
                     long var49 = -4778784268454530969L;
                     String var39 = Animation.$(var38);
                     var53 = true;
                     ANTI = new Enum_1B0193();
                     String var40 = var5[1];
                     long var50 = -4780210852985003780L;
                     String var41 = Notification.$(var40);
                     var53 = true;
                     TP = new Enum_1B0193();
                     String var42 = var5[5];
                     long var51 = -4778784268454530969L;
                     String var43 = Animation.$(var42);
                     var53 = true;
                     LEGIT = new Enum_1B0193();
                     long var21 = -4778353685339359178L;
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

                  var10 = "?Ä\u001býËèTá\buFo ý#%£";
                  var12 = "?Ä\u001býËèTá\buFo ý#%£".length();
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
               case 1 -> 15;
               case 2 -> 0;
               case 3 -> 51;
               case 4 -> 42;
               case 5 -> 32;
               case 6 -> 17;
               case 7 -> 16;
               case 8 -> 46;
               case 9 -> 28;
               case 10 -> 8;
               case 11 -> 61;
               case 12 -> 20;
               case 13 -> 21;
               case 14 -> 45;
               case 15 -> 11;
               case 16 -> 47;
               case 17 -> 56;
               case 18 -> 22;
               case 19 -> 10;
               case 20 -> 23;
               case 21 -> 7;
               case 22 -> 49;
               case 23 -> 26;
               case 24 -> 29;
               case 25 -> 52;
               case 26 -> 43;
               case 27 -> 30;
               case 28 -> 14;
               case 29 -> 50;
               case 30 -> 62;
               case 31 -> 6;
               case 32 -> 53;
               case 33 -> 2;
               case 34 -> 35;
               case 35 -> 63;
               case 36 -> 31;
               case 37 -> 40;
               case 38 -> 9;
               case 39 -> 54;
               case 40 -> 44;
               case 41 -> 33;
               case 42 -> 58;
               case 43 -> 55;
               case 44 -> 59;
               case 45 -> 4;
               case 46 -> 18;
               case 47 -> 37;
               case 48 -> 13;
               case 49 -> 57;
               case 50 -> 36;
               case 51 -> 60;
               case 52 -> 12;
               case 53 -> 1;
               case 54 -> 5;
               case 55 -> 27;
               case 56 -> 38;
               case 57 -> 34;
               case 58 -> 3;
               case 59 -> 24;
               case 60 -> 25;
               case 61 -> 41;
               case 62 -> 19;
               default -> 39;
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
      c[0] = "*\bZ-\u0002{!\u0007Kbiy5\u0004";
      c[1] = "W\u0000l%R.\\\u000f}j?.\\\u0012i";
      c[2] = "\r?=}}'\u00060,2\u0000?\u00157%{";
      c[3] = "\u00105\r~8J\f/\u000f\"\"^\u001c,D3&V\u001a)\u001e~#R\u000f+Dű";
      c[4] = "@hYM^\u0018iQEW\\DsEUT\u0017UwMSQM\u0018rIFS\u0017ė ";
      c[5] = "1D\nRH\u001e\u0018}\u0016HJB\u0002i\u0006K\u0001S\u0006a\u0000N[\u001e\u0003e\u0015L\u0001đQ";
      c[6] = ":!4Cv\u000b&;6\u001fl\u001f68}\u000ek\f0}2\u0003m\u00134':\u0002jP\u0014=:\u0000e\n<<=";
      c[7] = "]Xc\u0002\u0014 ABa^\u000e4QA*O\t'W\u0004jC\u0012<TCgM\u0012<]D*X\u001f%W\u0004JC\u0012<TCgM\u0012<]D";
      c[8] = "2:KCr\\95Z\f\u0013R2>^V";
      c[9] = "\u00015:\t\"H\u0007u'\u001bY8a\r\u0018rc\u000e\\7&MeNA%";
      c[10] = "#\u0007I+KS%GT900A~\u0014)W\u0017bA\u0012iJ\u0005";
      c[11] = "Pl3B\r9V,.Pvճj)mS\u0006e\u000bo-Y\u000b\u0006";
      c[12] = "=\u0001\u001eIJ\u0011;A\u0003[1gA$82\u000bW`\u0003\u0002\r\r\u0017}\u0011";
      c[13] = ")R\u000b\u0014/{-\u0003OIU(\u0015\t\u000f\u001donsT\u000e\u0014:\u0004/\nXI?br\u000bQ\u001cU";
      c[14] = "B\u0006\f\rO\u0005DF\u0011\u001f4~50**4\u0000\u0001\u0018\u0010\r\u000b\u0006A\u0005\u0002";
      c[15] = "\u001508!MuQ.1\u001bO&J22\\_O\u0017r$f^~Js8w1u\u0017!eqW(\u0016(0\u001b\n0Iu#!N.@O";
      c[16] = "\u007fy?r\fhy9\"`w\u0011\b_\u000fF-\u0016\u0000\u0000bp\u0010,>?d0\r>";
      c[17] = "c\u000ejBwi.\bl\u0019\u000e9^\r7J4\u007f8P6Ca\u0015d\u000e`\u001eds9\u000fiK\u000e";
      c[18] = "_3q,8UYsl>C2,\u0001U\u001a\u001fj_3q,8UYsl>";
      c[19] = "sp.\u0005z|u03\u0017\u0001ΝI5p\u0014q (s0\u001e|";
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
               var12 = b(632349797348283L, 0L);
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
               var23 = b(632349797348283L, 0L);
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
               var23 = b(632349797348283L, 0L);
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
         if (var8 != 'P' && var8 != 245 && var8 != 200 && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_1B0193" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
