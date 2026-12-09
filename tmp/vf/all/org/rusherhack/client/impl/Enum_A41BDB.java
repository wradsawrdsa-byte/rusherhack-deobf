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
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.local.LocalAccess;

public enum Enum_A41BDB {
   NONE,
   ENABLED,
   DISABLED;

   // $VF: synthetic field
   private static final Enum_A41BDB[] ǧ;
   private static final long a = C_D10D50.a(2789395539863676293L, 6397275467699516907L, MethodHandles.lookup().lookupClass()).a(90970756435331L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 113007135441161L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "ÕÛ\u008bz%h\u0003r\bqÂ\u0018ÈÝØ\u0089L\u0010Ç/\u009d¥L©Û^_ÜCR²úÓë";
      int var7 = "ÕÛ\u008bz%h\u0003r\bqÂ\u0018ÈÝØ\u0089L\u0010Ç/\u009d¥L©Û^_ÜCR²úÓë".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = -7815381098992122607L;
            String var17 = C_1DE792.Ǥ(var16);
            int var23 = 5 >> 3;
            int var10005 = 1;
            NONE = new Enum_A41BDB();
            String var18 = var0[1];
            long var24 = -7814981914893923236L;
            String var19 = ItemUtils.$(var18);
            var10005 = 3 & 5;
            ENABLED = new Enum_A41BDB();
            String var20 = var0[2];
            long var25 = -7815381098992122607L;
            String var21 = C_1DE792.Ǥ(var20);
            boolean var27 = true;
            DISABLED = new Enum_A41BDB();
            long var12 = -7815338532815149457L;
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
               case 0 -> 8;
               case 1 -> 33;
               case 2 -> 55;
               case 3 -> 4;
               case 4 -> 9;
               case 5 -> 0;
               case 6 -> 32;
               case 7 -> 21;
               case 8 -> 14;
               case 9 -> 40;
               case 10 -> 17;
               case 11 -> 47;
               case 12 -> 6;
               case 13 -> 26;
               case 14 -> 50;
               case 15 -> 43;
               case 16 -> 60;
               case 17 -> 25;
               case 18 -> 11;
               case 19 -> 10;
               case 20 -> 38;
               case 21 -> 27;
               case 22 -> 13;
               case 23 -> 41;
               case 24 -> 30;
               case 25 -> 44;
               case 26 -> 34;
               case 27 -> 23;
               case 28 -> 51;
               case 29 -> 12;
               case 30 -> 35;
               case 31 -> 20;
               case 32 -> 31;
               case 33 -> 16;
               case 34 -> 49;
               case 35 -> 24;
               case 36 -> 22;
               case 37 -> 52;
               case 38 -> 46;
               case 39 -> 48;
               case 40 -> 18;
               case 41 -> 37;
               case 42 -> 7;
               case 43 -> 39;
               case 44 -> 1;
               case 45 -> 58;
               case 46 -> 3;
               case 47 -> 54;
               case 48 -> 63;
               case 49 -> 19;
               case 50 -> 5;
               case 51 -> 42;
               case 52 -> 61;
               case 53 -> 59;
               case 54 -> 2;
               case 55 -> 36;
               case 56 -> 62;
               case 57 -> 29;
               case 58 -> 56;
               case 59 -> 57;
               case 60 -> 53;
               case 61 -> 28;
               case 62 -> 15;
               default -> 45;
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
      b[0] = ">\u001b\u001a\u0000\u001f]5\u0014\u000bOt_!\u0017";
      b[1] = "\u0006qo2O\u0016\r~~}\"\u0016\rcj";
      b[2] = "-X\u0010\tt5&W\u0001F\t-5P\b\u000f";
      b[3] = "\u00106k5iN\f,iisZ\u001c/\"xwR\u001a*x5rV\u000f(\"ϼ";
      b[4] = "7+=\"+\u001b\u001e\u0012!8)G\u0004\u00061;bV\u0000\u000e7>8\u001b\u0005\n\"<bϒW";
      b[5] = "\u0002K\u00104QJ\u001eQ\u0012hK^\u000eRYyOV\bW\u00034BO\u0004\u0017\u0002nJS\u001e\u0017>nFR8M\u001evP";
      b[6] = "\b\u001e'J\u0017X\u0014\u0004%\u0016\rL\u0004\u0007n\u0007\tD\u0002\u00024J\f@\u0017\u0000n\u0016\u0000C\u0003\t2JՄ";
      b[7] = "f\u0001x\u0015-\u007fO8d\u000f/#U,t\fd2Q$r\t>\u007fT g\u000bdζ\u0006";
      b[8] = "N1H$\u00129E>Yks7N5]1";
      b[9] = "\u0003G\f8\u001c\u0017SF\toc;\u007fey\u0016.:9\u0016Xm\t\tXFYh^";
      b[10] = "UCUW0,\\EA>s\"Z\u0000IycK\u0007M\u001d\u000fq4\u000f\u0003\u001b\u0007\rrPAUEquZD\u0018>fuO\u0014\u0019Yos[}";
      b[11] = "d\u0016_zr/ \u0012\u001bh\t3X\u0015H9xd$\u0012B<5\u001faB\u001atrcfH\u001f9\t";
      b[12] = "d/.NK^4.+\u00194Ğ^y\u007fUO\u0002/uc_X?";
      b[13] = "Ugv\nT`\u0011`zP*ǩi2v\n[~\u00155|\u000f\u0016\u0005Pe$GQyWo!\n*";
      b[14] = "\r_(\u0003\fh]^-TsEvo^#7D{4-\u0002LcHU}\u0003I4";
      b[15] = "\u0012LS/S8BMVx,ƶ(\u001a\u00024WdY\u0016\u001e>@";
      b[16] = "G\rA\u0007\u0002-\u0017\fDP}\n: 3mG'B\f\u0001\f\u0017&G[";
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
               var12 = b(627478315792135L, 0L);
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
               var23 = b(627478315792135L, 0L);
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
               var23 = b(627478315792135L, 0L);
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
         if (var8 != 232 && var8 != 253 && var8 != 'J' && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_A41BDB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
