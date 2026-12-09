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
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum Enum_13B799 {
   NORMAL,
   LENGTH,
   PING,
   FRIENDS;

   // $VF: synthetic field
   private static final Enum_13B799[] ր;
   private static final long a = C_D10D50.a(3340781754160740367L, 1445521961581245463L, MethodHandles.lookup().lookupClass()).a(243206922380876L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 104547850842990L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[4];
      int var6 = 0;
      String var5 = "þ*\u0080ÁlSX\u0094\b\u001d\u0003'\u00ad\u0099\b\u0011\"";
      int var7 = "þ*\u0080ÁlSX\u0094\b\u001d\u0003'\u00ad\u0099\b\u0011\"".length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var12 += var4) >= var7) {
                     String var23 = var0[2];
                     long var31 = 3933696525908029557L;
                     String var24 = Animation.$(var23);
                     int var32 = 2 & 5;
                     int var10005 = 1;
                     NORMAL = new Enum_13B799();
                     String var25 = var0[0];
                     long var33 = 3931726416022765730L;
                     String var26 = Version.$(var25);
                     var10005 = 4 ^ 5;
                     FRIENDS = new Enum_13B799();
                     String var27 = var0[1];
                     long var34 = 3933696525908029557L;
                     String var28 = Animation.$(var27);
                     boolean var37 = true;
                     PING = new Enum_13B799();
                     String var29 = var0[3];
                     long var35 = 3931726416022765730L;
                     String var30 = Version.$(var29);
                     var37 = true;
                     LENGTH = new Enum_13B799();
                     long var15 = 3933349559452183493L;
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "!0'xpm¥p\bGÞ\u0094\u0015ïð¢¯";
                  var7 = "!0'xpm¥p\bGÞ\u0094\u0015ïð¢¯".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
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
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 22;
               case 2 -> 55;
               case 3 -> 63;
               case 4 -> 28;
               case 5 -> 26;
               case 6 -> 7;
               case 7 -> 3;
               case 8 -> 42;
               case 9 -> 10;
               case 10 -> 52;
               case 11 -> 56;
               case 12 -> 54;
               case 13 -> 0;
               case 14 -> 8;
               case 15 -> 32;
               case 16 -> 15;
               case 17 -> 6;
               case 18 -> 19;
               case 19 -> 46;
               case 20 -> 59;
               case 21 -> 57;
               case 22 -> 4;
               case 23 -> 23;
               case 24 -> 33;
               case 25 -> 29;
               case 26 -> 5;
               case 27 -> 43;
               case 28 -> 39;
               case 29 -> 13;
               case 30 -> 11;
               case 31 -> 16;
               case 32 -> 61;
               case 33 -> 50;
               case 34 -> 2;
               case 35 -> 17;
               case 36 -> 40;
               case 37 -> 18;
               case 38 -> 27;
               case 39 -> 31;
               case 40 -> 62;
               case 41 -> 60;
               case 42 -> 48;
               case 43 -> 24;
               case 44 -> 47;
               case 45 -> 53;
               case 46 -> 12;
               case 47 -> 44;
               case 48 -> 14;
               case 49 -> 25;
               case 50 -> 51;
               case 51 -> 20;
               case 52 -> 30;
               case 53 -> 37;
               case 54 -> 41;
               case 55 -> 21;
               case 56 -> 9;
               case 57 -> 45;
               case 58 -> 1;
               case 59 -> 36;
               case 60 -> 49;
               case 61 -> 58;
               case 62 -> 35;
               default -> 38;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "u\b<%+Wi\u0012>y1Cy\u0011uh5K\u007f\u0014/%0Oj\u0016uʒ";
      b[1] = "xa\u0012V\u0010MQX\u000eL\u0012\u0011KL\u001eOY\u0000OD\u0018J\u0003MJ@\rHY˺\u0018";
      b[2] = "/\u0015${>|3\u000f&'$h#\fm6#{%I\";%d!\u0013*:\"'\u0001\t*8-})\b-";
      b[3] = "ECg\tE%NLvF8=]K\u007f\u000f";
      b[4] = "E*}\u001cL\u001fY0\u007f@V\u000bI34QQ\u0018OvoFW\u0006YvLWL\u0019C7t";
      b[5] = "F\u007fzeH;Mpk*#9Ys";
      b[6] = "\u0018ufv-q\u0013zw9@q\u0013gc";
      b[7] = "K-b\u001a7=b\u0014~\u00005ax\u0000n\u0003~p|\bh\u0006$=y\f}\u0004~ʊ+";
      b[8] = "4WH\t;D?XYFZJ4S]\u001c";
      b[9] = "z)x%y,}j`\u001bχ\u0010{\"~{op&!xj\t";
      b[10] = "U\\~WK\u0002R\u001ffiud)k\\%`>U\\~WK\u0002R\u001ff";
      b[11] = "3bX8\u000fl4!@\u0006;\u001dHW`F\u007fmt|\u0002vCj7d";
      b[12] = "V\u0002\\\u000b.A\rAA\u001a^\u000eoJX\u0017 H\r\u0016\u0007\u0002$\"U\u0017S\u00054@\tHF\u0001^";
      b[13] = ",\u001dG\u0002?!~\u0005X\u001a\u000ec~\u0000\\\u0015Is\u0017XJG~wt\u0016F\u0011r\u001d-\u0003M\u0006d\u007fq\\X\u0002\u000e&n\u0002[I2tv\u001dCx";
      b[14] = "{_Gyq\"|\u001c_G։\u001ezTA'g~'WG6";
      b[15] = "MvYpyRJ5ANQ/6C=ss\nN|\u0001t0\u0012";
      b[16] = "i{!@T\t q#E=[R*%\u0013C\u001d0vz\u0006Gwhw.\u0001W\u00154(;\u0005=";
      b[17] = "YZB2fB^\u0019Z\fP9>eoH\u0016C\u001eD\u0018|*D]\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(589085014005698L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(589085014005698L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(589085014005698L, 0L);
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
         if (var8 != 220 && var8 != 'm' && var8 != 'q' && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_13B799" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
