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
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_BED472 {
   ENTITY,
   VANILLA,
   STRAFE,
   GROUND_STRAFE,
   ON_GROUND;

   // $VF: synthetic field
   private static final Enum_BED472[] ϧ;
   private static final long a = C_D10D50.a(-8217688469384822438L, -4611231052086797450L, MethodHandles.lookup().lookupClass()).a(256321769549553L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 42291208861313L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[5];
      int var6 = 0;
      String var5 = "ÁV¿b>7ÊB\bh\u0004|?c\u007fÒH\u0010Y\u008azµK8×\fÖwûj\u001d¼\"¦";
      int var7 = "ÁV¿b>7ÊB\bh\u0004|?c\u007fÒH\u0010Y\u008azµK8×\fÖwûj\u001d¼\"¦".length();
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
                     String var23 = var0[3];
                     long var33 = 7145141461804192469L;
                     String var24 = C_86EDD6.p(var23);
                     int var34 = 3 & 4;
                     int var10005 = 1;
                     STRAFE = new Enum_BED472();
                     String var25 = var0[4];
                     long var35 = 7146910198263772333L;
                     String var26 = MathUtils.$(var25);
                     var10005 = 5 >> 2;
                     ON_GROUND = new Enum_BED472();
                     String var27 = var0[2];
                     long var36 = 7145141461804192469L;
                     String var28 = C_86EDD6.p(var27);
                     boolean var40 = true;
                     GROUND_STRAFE = new Enum_BED472();
                     String var29 = var0[1];
                     long var37 = 7146910198263772333L;
                     String var30 = MathUtils.$(var29);
                     var40 = true;
                     VANILLA = new Enum_BED472();
                     String var31 = var0[0];
                     long var38 = 7145141461804192469L;
                     String var32 = C_86EDD6.p(var31);
                     var40 = true;
                     ENTITY = new Enum_BED472();
                     long var15 = 7145029351474210352L;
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

                  var5 = "«$ï\u001dG6¼\u0083\u0010Ú\u0095\u0000-\u0011\u008c\u0000n\u0017\u001fïÊÒ0Öc";
                  var7 = "«$ï\u001dG6¼\u0083\u0010Ú\u0095\u0000-\u0011\u008c\u0000n\u0017\u001fïÊÒ0Öc".length();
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
               case 0 -> 9;
               case 1 -> 28;
               case 2 -> 29;
               case 3 -> 58;
               case 4 -> 53;
               case 5 -> 31;
               case 6 -> 63;
               case 7 -> 18;
               case 8 -> 11;
               case 9 -> 32;
               case 10 -> 60;
               case 11 -> 25;
               case 12 -> 26;
               case 13 -> 1;
               case 14 -> 38;
               case 15 -> 23;
               case 16 -> 5;
               case 17 -> 39;
               case 18 -> 49;
               case 19 -> 8;
               case 20 -> 46;
               case 21 -> 41;
               case 22 -> 42;
               case 23 -> 13;
               case 24 -> 48;
               case 25 -> 3;
               case 26 -> 50;
               case 27 -> 15;
               case 28 -> 35;
               case 29 -> 62;
               case 30 -> 20;
               case 31 -> 36;
               case 32 -> 0;
               case 33 -> 14;
               case 34 -> 47;
               case 35 -> 54;
               case 36 -> 16;
               case 37 -> 22;
               case 38 -> 33;
               case 39 -> 21;
               case 40 -> 51;
               case 41 -> 4;
               case 42 -> 55;
               case 43 -> 7;
               case 44 -> 57;
               case 45 -> 10;
               case 46 -> 17;
               case 47 -> 37;
               case 48 -> 40;
               case 49 -> 30;
               case 50 -> 6;
               case 51 -> 2;
               case 52 -> 61;
               case 53 -> 12;
               case 54 -> 52;
               case 55 -> 24;
               case 56 -> 27;
               case 57 -> 34;
               case 58 -> 45;
               case 59 -> 44;
               case 60 -> 19;
               case 61 -> 43;
               case 62 -> 56;
               default -> 59;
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
      b[0] = "i/\u000e\u001a\u0005\bu5\fF\u001f\u001ce6GW\u001b\u0014c3\u001d\u001a\u001e\u0010v1GȞ";
      b[1] = "]mF+zstTZ1x/n@J23>jHL7isoLY53ɷ=";
      b[2] = "bP0m6W~J21,CnIy (KhL#m-O}Nyϋ";
      b[3] = "?N?\u0005\nT4A.JwL'F'\u0003";
      b[4] = ".\u000438t|2\u001e1dnh\"\u001dzui{$X!boe2X\u0019wra\u0014\u0002=zu";
      b[5] = "\u001e+%Fj]7\u00129\\h\u0001-\u0006)_#\u0010)\u000e/Zy],\n:X#ə~";
      b[6] = "\u0010q5\"xO\u001b~$m\u0013M\u000f}";
      b[7] = "Y0\u0003!-nR?\u0012n@nR\"\u0006";
      b[8] = "`k\u0016da+kd\u0007+\u0000%`o\u0003q";
      b[9] = "\u0005T(O/\u0004UR*#Ăd\u0005Ju\u0013l\u000fRX*YT";
      b[10] = "M\b\u0002\bML\u001d\u000e\u0000dmp,\"t)6\u0017\u0015SV\u001fVG\u0013Q";
      b[11] = "\u00107MU9\u0001Qa\u001f\u0015U\t)`\u0015E5AN9\u0015J$q\u0013;\u001eOe\u0016J;\u0011^U";
      b[12] = "\u0015}\n\u007f\u0018'U{X$!9@}G#f))$\u0001pJ=BzH\u007fXG\u0013xP.\u0011 Jx_?!{M)\u000bwA;K{PN";
      b[13] = "{2\u0006\u001d8%+4\u0004qάE{,[A{.,>\u0004\u000b";
      b[14] = "@B\r\u0002K\f\u0010D\u000fn\u007f6<|s\"g7'{| }l@B\r\u0002K\f\u0010D\u000f";
      b[15] = "uu-xo\u000b%s/\u0014S-\u0019YOSI-\u0002\u0016.w,\u00075v~q.";
      b[16] = "o5VS?Q?3T?\tw\b\u00172nD\n7n\u0002D$Z1l";
      b[17] = "o\u007fw\u0004]]?yuhxt\u0012]\u000b,o=o\u007fw\u0004]]?yu";
      b[18] = "\u0003h\u0019YUd_-H\u001a'#8kDHG?_2DGV\u000f\u00020OB\u0017h[0@S'";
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
               var12 = b(582723759407740L, 0L);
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
               var23 = b(582723759407740L, 0L);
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
               var23 = b(582723759407740L, 0L);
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
         if (var8 != 199 && var8 != 'd' && var8 != 218 && var8 != 'M') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 210) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_BED472" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
