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
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.local.LocalAccess;

public enum Enum_883AE0 {
   GREEN,
   BLUE,
   ALPHA,
   RED;

   // $VF: synthetic field
   private static final Enum_883AE0[] ʪ;
   private static final long a = C_D10D50.a(7878462207622246710L, 1115560215330445949L, MethodHandles.lookup().lookupClass()).a(212068623322508L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 93188207025953L;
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
      String var5 = "aH(ez¥\u0000U\b0%\u008c!\u009e\u000fÎÁ";
      int var7 = "aH(ez¥\u0000U\b0%\u008c!\u009e\u000fÎÁ".length();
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
                     String var23 = var0[1];
                     long var31 = -8905360852283006246L;
                     String var24 = PlayerMessage.$(var23);
                     int var32 = 3 & 4;
                     int var10005 = 1;
                     RED = new Enum_883AE0();
                     String var25 = var0[0];
                     long var33 = -8904116989807290502L;
                     String var26 = WindowContentHandlerBase.$(var25);
                     var10005 = 5 >> 2;
                     GREEN = new Enum_883AE0();
                     String var27 = var0[2];
                     long var34 = -8905360852283006246L;
                     String var28 = PlayerMessage.$(var27);
                     boolean var37 = true;
                     BLUE = new Enum_883AE0();
                     String var29 = var0[3];
                     long var35 = -8904116989807290502L;
                     String var30 = WindowContentHandlerBase.$(var29);
                     var37 = true;
                     ALPHA = new Enum_883AE0();
                     long var15 = -8905571606729404720L;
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

                  var5 = "þäûL«\\¬Ì\bîxÕ2îB$·";
                  var7 = "þäûL«\\¬Ì\bîxÕ2îB$·".length();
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
               case 0 -> 35;
               case 1 -> 0;
               case 2 -> 57;
               case 3 -> 6;
               case 4 -> 13;
               case 5 -> 19;
               case 6 -> 23;
               case 7 -> 26;
               case 8 -> 33;
               case 9 -> 22;
               case 10 -> 54;
               case 11 -> 40;
               case 12 -> 20;
               case 13 -> 53;
               case 14 -> 36;
               case 15 -> 47;
               case 16 -> 30;
               case 17 -> 28;
               case 18 -> 41;
               case 19 -> 9;
               case 20 -> 49;
               case 21 -> 17;
               case 22 -> 16;
               case 23 -> 31;
               case 24 -> 8;
               case 25 -> 1;
               case 26 -> 2;
               case 27 -> 58;
               case 28 -> 27;
               case 29 -> 43;
               case 30 -> 32;
               case 31 -> 62;
               case 32 -> 42;
               case 33 -> 29;
               case 34 -> 59;
               case 35 -> 63;
               case 36 -> 15;
               case 37 -> 48;
               case 38 -> 5;
               case 39 -> 60;
               case 40 -> 37;
               case 41 -> 21;
               case 42 -> 45;
               case 43 -> 38;
               case 44 -> 11;
               case 45 -> 3;
               case 46 -> 12;
               case 47 -> 51;
               case 48 -> 44;
               case 49 -> 39;
               case 50 -> 25;
               case 51 -> 34;
               case 52 -> 7;
               case 53 -> 4;
               case 54 -> 55;
               case 55 -> 52;
               case 56 -> 61;
               case 57 -> 10;
               case 58 -> 18;
               case 59 -> 46;
               case 60 -> 50;
               case 61 -> 24;
               case 62 -> 14;
               default -> 56;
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
      b[0] = "UB&~ArIX$\"[fY[o3_n_^5~ZjJ\\oΎ";
      b[1] = " )\u0014\u000f \u001c\t\u0010\b\u0015\"@\u0013\u0004\u0018\u0016iQ\u0017\f\u001e\u00133\u001c\u0012\b\u000b\u0011iϬ@";
      b[2] = "9bn_\u000f\u00162m\u007f\u0010d\u0014&n";
      b[3] = "mPD+8Qf_UdUQfBA";
      b[4] = "f_:h+LmP+'VT~W\"n";
      b[5] = "}T-5\u0017$aN/i\r0qMdx\t8wH>5\u0004!{\b?o\f=a\b%y\u000f4qR955=s_/i(4aU+|\u0000";
      b[6] = "\u0003\u001d\u0018\r\nV*$\u0004\u0017\b\n00\u0014\u0014C\u001b48\u0012\u0011\u0019V1<\u0007\u0013CΦc";
      b[7] = " j/u):<p-)3.,sf87&*v<u:?&6=2u8&v,4,a\u0018q&?48\fw&/>!;P)5?#*j\n:(*";
      b[8] = "g\u0000N8p7l\u000f_w\u00119g\u0004[-";
      b[9] = "9\u0001m,@]4\u001ed\\|mEx9%BPo\u00054:K";
      b[10] = "\f>KN 2\u0001!B>\u000f\u000bd\u0007f>v6X7IC{)Q";
      b[11] = "\u0001I\u0013!v~\u0000\u0016\u0003y\rgQI\u0017uJw8\u0017\rh7(RG[&\u007f\u0019\u0002Q\nxak\\][s\r \\TScj!\u0003D\u000b\u0018";
      b[12] = "(|ys\u0015U%cp\u0003\u00ad($j eJ\u0017\u007ff{:s";
      b[13] = "G\u0010,N\u0004\u0004J\u000f%>ˀyK\u0006uX[F\u0010\n.\u0007";
      b[14] = "h\u001deO[%e\u0002l?w\u001c\u0005)\u0001\u000fD<(\u0002|\u0002[5";
      b[15] = ";9A-qI<:M}\u0011X\u0000~O#q\u0018r Crzt:8S#}\u0006d4\u0002(\u0011";
      b[16] = "`@y[B;>\u00181\u0000x~]E5P\u0018>/\u001b9\u0001\u0013Rg\u0003)P\u0014 9\u000fx[x";
      b[17] = "?P<IlQ2O59EvBd\u001e9:UkY>D7Jb";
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
               var12 = b(599715599007740L, 0L);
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
               var23 = b(599715599007740L, 0L);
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
               var23 = b(599715599007740L, 0L);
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
         if (var8 != 'D' && var8 != 244 && var8 != 234 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_883AE0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
