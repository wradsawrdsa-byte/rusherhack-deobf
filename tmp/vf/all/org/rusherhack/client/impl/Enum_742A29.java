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
import org.rusherhack.client.C_50E836;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_742A29 {
   THREE_DIMENSIONAL,
   TWO_DIMENSIONAL;

   // $VF: synthetic field
   private static final Enum_742A29[] џ;
   private static final long a = C_D10D50.a(-5161216842182160075L, 1394568582954583669L, MethodHandles.lookup().lookupClass()).a(213253976321215L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 119314933481183L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "&Ö\u000ez½t+ç¸'FÛÅm²ñ\u0018ì\u0016ËðjÏ¬ÕA¸\b©;@¶ÌpÍ¼ªVÌ\u0010ý";
      int var7 = "&Ö\u000ez½t+ç¸'FÛÅm²ñ\u0018ì\u0016ËðjÏ¬ÕA¸\b©;@¶ÌpÍ¼ªVÌ\u0010ý".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var20 = 1948305402234096081L;
            String var17 = C_50E836.ˤ(var16);
            int var21 = 2 & 5;
            int var10005 = 1;
            THREE_DIMENSIONAL = new Enum_742A29();
            String var18 = var0[0];
            long var22 = 1947985631873723695L;
            String var19 = BindManagerBase.$(var18);
            var10005 = 3 & 5;
            TWO_DIMENSIONAL = new Enum_742A29();
            long var12 = 1948294763469360431L;
            return;
         }

         var4 = var5.charAt(var3);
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
               case 0 -> 24;
               case 1 -> 46;
               case 2 -> 44;
               case 3 -> 29;
               case 4 -> 27;
               case 5 -> 50;
               case 6 -> 62;
               case 7 -> 41;
               case 8 -> 52;
               case 9 -> 37;
               case 10 -> 18;
               case 11 -> 36;
               case 12 -> 14;
               case 13 -> 31;
               case 14 -> 4;
               case 15 -> 16;
               case 16 -> 45;
               case 17 -> 1;
               case 18 -> 7;
               case 19 -> 55;
               case 20 -> 30;
               case 21 -> 34;
               case 22 -> 35;
               case 23 -> 51;
               case 24 -> 40;
               case 25 -> 26;
               case 26 -> 8;
               case 27 -> 58;
               case 28 -> 49;
               case 29 -> 25;
               case 30 -> 32;
               case 31 -> 15;
               case 32 -> 59;
               case 33 -> 33;
               case 34 -> 5;
               case 35 -> 57;
               case 36 -> 47;
               case 37 -> 11;
               case 38 -> 28;
               case 39 -> 12;
               case 40 -> 61;
               case 41 -> 54;
               case 42 -> 19;
               case 43 -> 13;
               case 44 -> 53;
               case 45 -> 23;
               case 46 -> 21;
               case 47 -> 38;
               case 48 -> 39;
               case 49 -> 43;
               case 50 -> 48;
               case 51 -> 56;
               case 52 -> 9;
               case 53 -> 2;
               case 54 -> 42;
               case 55 -> 0;
               case 56 -> 3;
               case 57 -> 17;
               case 58 -> 22;
               case 59 -> 63;
               case 60 -> 60;
               case 61 -> 20;
               case 62 -> 6;
               default -> 10;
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
      b[0] = "h\u0001V{sKt\u001bT'i_d\u0018\u001f6nLb]S<oZ)1X;esf\u001dP2dLE\u0012B0";
      b[1] = "'Y'\u0014e=,V6[\u0018%?Q?\u0012";
      b[2] = "h'\u0004noLt=\u00062uXd>M#qPb;\u0017nϙ";
      b[3] = "t\u0015[\u0018-'h\u000fYD73x\f\u0012U3;~\tH\u00186?k\u000b\u0012ɇ";
      b[4] = "|v0!\u0012\u001dUO,;\u0010AO[<8[PKS:=\u0001\u001dNW/?[ɂ\u001c";
      b[5] = "Ci\u0012p90Hf\u0003?R2\\e";
      b[6] = "NmqrR\u0010Eb`=?\u0010E\u007ft";
      b[7] = "\u001fs\u0011%-]6J\r?/\u0001,^\u001d<d\u0010(V\u001b9>]-R\u000e;dȂ\u007f";
      b[8] = "6\u0012\u0013CfB=\u001d\u0002\f\u0007L6\u0016\u0006V";
      b[9] = "M\u0018`COR\u0007\u001f;\fun7&\u0017p\"~69\u0017{.s0:\u0013yu\b\u0013F$\u0007\u0015B\u0014\u001dk";
      b[10] = "QrUTkF\u001bu\u000e\u001bQѱk+WQ \u001e\u0007l\u0005S3";
      b[11] = "Fpg\u0003\u001b\u0014AgrxM*D8 A\u0013K\r{#Ba\u0013L6&\n\u0000Z\u000f5%x";
      b[12] = "5T\"\u001c\u0000NoS8\u0005\u007fKgV#\u00158[\u000e\u000e`\u0004\u0006\u000e>]<\u0000D57\u0003aA\rT~@bB\u007f\u000ehN:\u0007\u0004ToT#x";
      b[13] = "-^Mle\u0011gY\u0016#_-H} ^\u001e4Z|,S\u00187^~w(;Ki\u0000\u0017b<\u0010&";
      b[14] = "V\u001d\u001d*1S\u0007\u0019\\=\f˞l\u001c\u0016\u007f5@\rUU|62U\u0014\u0018y~S\u001cW\u001bz\f";
      b[15] = "\u007f\u0015?\t\u0014w5\u0012dF.іEL=\f_/)\u000bo\u000eL\u0017";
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
               var12 = b(611334659094098L, 0L);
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
               var23 = b(611334659094098L, 0L);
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
               var23 = b(611334659094098L, 0L);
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
         if (var8 != 226 && var8 != 'U' && var8 != 237 && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 196) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_742A29" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
