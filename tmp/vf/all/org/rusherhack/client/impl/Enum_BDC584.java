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
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_BDC584 {
   OFF,
   JUMP,
   AIM;

   // $VF: synthetic field
   private static final Enum_BDC584[] ӝ;
   private static final long a = C_D10D50.a(1451593610202670731L, 3306823364874437522L, MethodHandles.lookup().lookupClass()).a(79799423818338L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 93444834239373L;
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
      String var5 = "\f-6üü\u001bí\u0018\b\u009e\rÛê\u0098g\u0099Ù\bZ\u0019\u0007\u0098{ÕeÒ";
      int var7 = "\f-6üü\u001bí\u0018\b\u009e\rÛê\u0098g\u0099Ù\bZ\u0019\u0007\u0098{ÕeÒ".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = 3969777390787930663L;
            String var17 = C_78E698.ġ(var16);
            int var23 = 5 >> 3;
            int var10005 = 1;
            AIM = new Enum_BDC584();
            String var18 = var0[0];
            long var24 = 3969886327524202268L;
            String var19 = WindowViewHandlerBase.$(var18);
            var10005 = 2 ^ 3;
            JUMP = new Enum_BDC584();
            String var20 = var0[1];
            long var25 = 3969777390787930663L;
            String var21 = C_78E698.ġ(var20);
            boolean var27 = true;
            OFF = new Enum_BDC584();
            long var12 = 3969561469831046832L;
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
               case 0 -> 2;
               case 1 -> 6;
               case 2 -> 1;
               case 3 -> 8;
               case 4 -> 32;
               case 5 -> 43;
               case 6 -> 19;
               case 7 -> 16;
               case 8 -> 49;
               case 9 -> 54;
               case 10 -> 37;
               case 11 -> 63;
               case 12 -> 21;
               case 13 -> 36;
               case 14 -> 34;
               case 15 -> 17;
               case 16 -> 47;
               case 17 -> 35;
               case 18 -> 58;
               case 19 -> 12;
               case 20 -> 40;
               case 21 -> 27;
               case 22 -> 48;
               case 23 -> 28;
               case 24 -> 38;
               case 25 -> 57;
               case 26 -> 50;
               case 27 -> 62;
               case 28 -> 4;
               case 29 -> 13;
               case 30 -> 52;
               case 31 -> 20;
               case 32 -> 14;
               case 33 -> 9;
               case 34 -> 0;
               case 35 -> 7;
               case 36 -> 15;
               case 37 -> 24;
               case 38 -> 3;
               case 39 -> 59;
               case 40 -> 56;
               case 41 -> 45;
               case 42 -> 11;
               case 43 -> 39;
               case 44 -> 60;
               case 45 -> 41;
               case 46 -> 10;
               case 47 -> 44;
               case 48 -> 22;
               case 49 -> 25;
               case 50 -> 18;
               case 51 -> 33;
               case 52 -> 51;
               case 53 -> 23;
               case 54 -> 42;
               case 55 -> 46;
               case 56 -> 31;
               case 57 -> 53;
               case 58 -> 26;
               case 59 -> 5;
               case 60 -> 55;
               case 61 -> 61;
               case 62 -> 30;
               default -> 29;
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
      b[0] = "C[,c@e_A.?ZqOBe.^yIG?c[}\\Ee\u001a";
      b[1] = "b8,=@rK\u00010'B.Q\u0015 $\t?U\u001d&!SrP\u00193#\t\u000b\u0002";
      b[2] = ";AX\u001b&H'[ZG<\\7X\u0011V8T1]K\u001b5M=\u001dJ\\zJ=][Z#\u0013\u0003ZQQ;J\u0002ZZB\u001c\\:WSP&\u007f5@Z";
      b[3] = "\u001b\u0013z'%0\u0010\u001ckhX(\u0003\u001bb!";
      b[4] = "|6; HL`,9|RXp/rmVPv*( STc(rŲ";
      b[5] = ":\u0012;dB\u001e1\u001d*+)\u001c%\u001e";
      b[6] = "Z;W\u0017g\nQ4FX\n\nQ)R";
      b[7] = ":T0=dv\u0013m,'f*\ty<$-;\rq:!wv\bu/#-\u000fZ";
      b[8] = "\u0010uVN\u0016\u0013\u001bzG\u0001w\u001d\u0010qC[";
      b[9] = "\"x\\S\"[j&Y1\u000bg]FY\u000f}Dx;\u0011Qx";
      b[10] = "4gg=}c|9b_\u0380\u001e3`c5qg?ec!\u001d";
      b[11] = "e7c[\u0014X-if93k\u0011\tf\u0007KG?t.YN";
      b[12] = "\u001b@3h\u0019f\u001fZ#/%\"IC ?b2 \u001b l\u001cm\u0018Y2(\u001b\\\u001aC3?U6[\u00171>%gGIgn\u001fc]Y R";
      b[13] = "GpFr]D\u001fv\u001e#&Ć|q\u001epK_\u00160JrJ/F/\u0014sVE\u0007{\u0016r&";
      b[14] = "NT&*xc\u0006\n#HZC12\u0019r&!\u0016\nd:x$";
      b[15] = ":H.[E\b9@9\u001e.J\u0000J4\u000eC\u0016j\u000b`\fBf:\u0014>\r^\f{@<\f.";
      b[16] = "UaRZ\u000eF\u001d?W8һ;RfVR\u0002B^cVF";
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
               var12 = b(586228566503850L, 0L);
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
               var23 = b(586228566503850L, 0L);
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
               var23 = b(586228566503850L, 0L);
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
         if (var8 != 'i' && var8 != 'x' && var8 != 'L' && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_BDC584" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
