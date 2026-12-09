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
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public enum Enum_6A8984 {
   CUSTOM,
   LONG,
   LOGO;

   private static final long a = C_D10D50.a(-1690030638978592806L, -7020432017297206652L, MethodHandles.lookup().lookupClass()).a(111864146956510L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 121392791792092L;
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
      String var5 = "ð»ó×\u0087\u0012\u0097\u0016\bc'æFJ¸ã\u0094\bÑÚD*Ó\u001a7\u0000";
      int var7 = "ð»ó×\u0087\u0012\u0097\u0016\bc'æFJ¸ã\u0094\bÑÚD*Ó\u001a7\u0000".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = 2747642736048399428L;
            String var17 = StringCapture.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            LOGO = new Enum_6A8984();
            String var18 = var0[0];
            long var24 = 2749286695114879813L;
            String var19 = C_A4B63F.U(var18);
            var10005 = 3 & 5;
            LONG = new Enum_6A8984();
            String var20 = var0[2];
            long var25 = 2747642736048399428L;
            String var21 = StringCapture.$(var20);
            boolean var27 = true;
            CUSTOM = new Enum_6A8984();
            long var12 = 2747517116706936844L;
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
               case 0 -> 17;
               case 1 -> 27;
               case 2 -> 43;
               case 3 -> 26;
               case 4 -> 34;
               case 5 -> 61;
               case 6 -> 60;
               case 7 -> 30;
               case 8 -> 56;
               case 9 -> 52;
               case 10 -> 24;
               case 11 -> 50;
               case 12 -> 16;
               case 13 -> 49;
               case 14 -> 25;
               case 15 -> 11;
               case 16 -> 14;
               case 17 -> 7;
               case 18 -> 20;
               case 19 -> 47;
               case 20 -> 19;
               case 21 -> 9;
               case 22 -> 35;
               case 23 -> 2;
               case 24 -> 32;
               case 25 -> 10;
               case 26 -> 33;
               case 27 -> 42;
               case 28 -> 29;
               case 29 -> 0;
               case 30 -> 57;
               case 31 -> 63;
               case 32 -> 48;
               case 33 -> 36;
               case 34 -> 44;
               case 35 -> 46;
               case 36 -> 62;
               case 37 -> 39;
               case 38 -> 31;
               case 39 -> 21;
               case 40 -> 37;
               case 41 -> 4;
               case 42 -> 41;
               case 43 -> 38;
               case 44 -> 6;
               case 45 -> 18;
               case 46 -> 1;
               case 47 -> 58;
               case 48 -> 28;
               case 49 -> 40;
               case 50 -> 55;
               case 51 -> 5;
               case 52 -> 15;
               case 53 -> 45;
               case 54 -> 13;
               case 55 -> 12;
               case 56 -> 59;
               case 57 -> 3;
               case 58 -> 53;
               case 59 -> 22;
               case 60 -> 23;
               case 61 -> 51;
               case 62 -> 54;
               default -> 8;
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
      b[0] = "~x6VW\u0011bb4\nM\u0005ra\u007f\u001bI\rtd%VL\taf\u007fɌ";
      b[1] = "\u0002`\u0005N\u007f1+Y\u0019T}m1M\tW6|5E\u000fRl10A\u001aP6ȫb";
      b[2] = "i7|7bQu-~kxEe.5z|Mc+o7yIv)5ΰ";
      b[3] = "m\u0015&J#hf\u001a7\u0005^pu\u001d>L";
      b[4] = "s\u0011\u001dG{so\u000b\u001f\u001bag\u007f\bT\nftyM\u0019\u0006dk}\r\u001eGht{\u0016\u0017\fgr20\u000e\u001b`h{ \u001b\u0019}sn\u0006";
      b[5] = ";8bZ,P07s\u0015GR$4";
      b[6] = "\nl|M`,\u0001cm\u0002\r,\u0001~y";
      b[7] = "UP?3U/|i#)Wsf}3*\u001cbbu5/F/gq -\u001cȵ5";
      b[8] = "y\u0002$ut\u0016r\r5:\u0015\u0018y\u00061`";
      b[9] = "H\u001aYHk#\u0010JO,°\u001aH\u0019[M2t\u000fNVUW";
      b[10] = "F\u007f\u001ad9S\u001e/\f\u0000A-4\u0007q=:\u0001\u001f|Hej\u0017";
      b[11] = "\u0015SHr\u001ayGW\r*`o.\u0003O3\u0000$Q@\u001f2\u0012C\u0014\u0007\t+\u0007<WW\b9`";
      b[12] = "=1S\u0003|?;k\u0002\u0012\u0003yhiG\u0015Di\u00011V\u001adzz1\u0000\u0001}\u0007;3B\u0018dxxcC\n\u0003;=dA\u0007;=g5Px";
      b[13] = "LB-C>m\u0014\u0012;'I\t*!\u0001b\u0002iN\u0016\"\u001b;1\u001e\u0000";
      b[14] = "\\Ms\u0003\u001bs\u0004\u001degǽJ\\Nq\u0006B$\u001b\u0019|\u001e";
      b[15] = "\br+\u0001XcP\"=e \u001ds\u0002@X[1Qqy\u0000\u000b'";
      b[16] = "<A@ht\u007fb\u0006Cx\u0019\u0018\u0006ADyy\"y\u0002\u0014xkE<E\u0002a~:\u007f\u0015\u0003s\u0019";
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
               var12 = b(616960178599178L, 0L);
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
               var23 = b(616960178599178L, 0L);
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
               var23 = b(616960178599178L, 0L);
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
         if (var8 != 250 && var8 != 'H' && var8 != 252 && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_6A8984" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
