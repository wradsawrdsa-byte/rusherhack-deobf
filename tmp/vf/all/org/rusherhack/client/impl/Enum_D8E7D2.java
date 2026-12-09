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
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.local.LocalAccess;

public enum Enum_D8E7D2 {
   BRACKETS,
   ARROW,
   PARENTHESES,
   CURLY_BRACKETS;

   // $VF: synthetic field
   private static final Enum_D8E7D2[] ȩ;
   private final String Ξ;
   private final String ō;
   private static final long a = C_D10D50.a(222776847004696734L, 4552165013893439475L, MethodHandles.lookup().lookupClass()).a(18940662173588L);
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   private Enum_D8E7D2(String var3, String var4) {
      this.ō = var3;
      this.Ξ = var4;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 30629539952430L;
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
      String var5 = "!¶<\u0081;\u0010¡îßP&*TÍ¸¢\u0010q~\u0011=\tçÆ¨\u0017Sà»Ú\u000bG\u008f";
      int var7 = "!¶<\u0081;\u0010¡îßP&*TÍ¸¢\u0010q~\u0011=\tçÆ¨\u0017Sà»Ú\u000bG\u008f".length();
      char var4 = 16;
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
                     String var23 = var0[0];
                     long var31 = -5064079044063485809L;
                     String var24 = var23;
                     int var32 = 5 >> 3;
                     int var10005 = 1;
                     long var39 = -5062127409500086417L;
                     String var10004 = C_A4B63F.U("}");
                     long var10006 = -5064079044063485809L;
                     BRACKETS = new Enum_D8E7D2(var10004, "a");
                     String var25 = var0[2];
                     long var33 = -5062127409500086417L;
                     String var26 = C_A4B63F.U(var25);
                     int var34 = 3 >> 1;
                     var10005 = 3 >> 1;
                     long var41 = -5064079044063485809L;
                     var10004 = "\u0014";
                     var10006 = -5062127409500086417L;
                     PARENTHESES = new Enum_D8E7D2(var10004, C_A4B63F.U("\u000f"));
                     String var27 = var0[1];
                     long var35 = -5064079044063485809L;
                     String var28 = Scrollbar.$(var27);
                     boolean var42 = true;
                     long var43 = -5062127409500086417L;
                     var10004 = C_A4B63F.U("]");
                     var10006 = -5064079044063485809L;
                     CURLY_BRACKETS = new Enum_D8E7D2(var10004, Scrollbar.$("A"));
                     String var29 = var0[3];
                     long var36 = -5062127409500086417L;
                     String var30 = C_A4B63F.U(var29);
                     var42 = true;
                     long var45 = -5064079044063485809L;
                     var10006 = -5062127409500086417L;
                     ARROW = new Enum_D8E7D2("}", C_A4B63F.U("\u0018"));
                     long var15 = -5064157646433507847L;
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

                  var5 = "°\u0003vÏE}ÿH´s}æ\u0089í¿o\b\u0099K\u0011×åhY9";
                  var7 = "°\u0003vÏE}ÿH´s}æ\u0089í¿o\b\u0099K\u0011×åhY9".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   public String ɴ() {
      long var1 = a ^ 99562994175755L;
      long var10001 = 116372483167560737L;
      return this.ō;
   }

   public String ĸ() {
      long var1 = a ^ 4062193370890L;
      long var10001 = 5303565394803217898L;
      return this.Ξ;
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
               case 0 -> 5;
               case 1 -> 57;
               case 2 -> 50;
               case 3 -> 24;
               case 4 -> 2;
               case 5 -> 45;
               case 6 -> 20;
               case 7 -> 0;
               case 8 -> 34;
               case 9 -> 42;
               case 10 -> 47;
               case 11 -> 13;
               case 12 -> 39;
               case 13 -> 54;
               case 14 -> 51;
               case 15 -> 3;
               case 16 -> 8;
               case 17 -> 37;
               case 18 -> 43;
               case 19 -> 22;
               case 20 -> 28;
               case 21 -> 29;
               case 22 -> 30;
               case 23 -> 58;
               case 24 -> 6;
               case 25 -> 38;
               case 26 -> 4;
               case 27 -> 44;
               case 28 -> 63;
               case 29 -> 49;
               case 30 -> 48;
               case 31 -> 32;
               case 32 -> 56;
               case 33 -> 15;
               case 34 -> 61;
               case 35 -> 7;
               case 36 -> 18;
               case 37 -> 25;
               case 38 -> 55;
               case 39 -> 36;
               case 40 -> 11;
               case 41 -> 53;
               case 42 -> 19;
               case 43 -> 16;
               case 44 -> 10;
               case 45 -> 40;
               case 46 -> 26;
               case 47 -> 14;
               case 48 -> 27;
               case 49 -> 41;
               case 50 -> 17;
               case 51 -> 46;
               case 52 -> 21;
               case 53 -> 60;
               case 54 -> 35;
               case 55 -> 33;
               case 56 -> 62;
               case 57 -> 31;
               case 58 -> 9;
               case 59 -> 59;
               case 60 -> 1;
               case 61 -> 52;
               case 62 -> 23;
               default -> 12;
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
      b[0] = "D\u0007d6 )O\buyK+[\u000b";
      b[1] = "H3rbscC<c-\u001ecC!w";
      b[2] = "\u0017]8\u0015j%\u001cR)Z\u0017=\u000fU \u0013";
      b[3] = "^9yr\u0006[B#{.\u001cOR 0?\u0018GT%jr\u001dCA'0ԧ";
      b[4] = "@tK\u0019Nv\\nIETbLm\u0002TPjJhX\u0019Un_j\u0002Ξ";
      b[5] = "\u0004E:NGm-|&TE17h6W\u000e 3`0RTm6d%P\u000eԸd";
      b[6] = "7\u0011.W\u001b'+\u000b,\u000b\u00013;\bg\u001a\u0005;=\r=W\b\"1M<\r\u0000>+M&\u001b\u00037;\u0017:W:1*\f%\u0015\u000b3*";
      b[7] = "]jV\u00107\u001atSJ\n5FnGZ\t~WjO\\\f$\u001aoKI\u000e~Տ=";
      b[8] = "\u0014?\u0013\u000bT%\u001f0\u0002D5+\u0014;\u0006\u001e";
      b[9] = "C\t\u000b\\R^EF\u0018\t<ϰy\u0001\u0018XUZ\u001f[B]V";
      b[10] = "U/\r\r4tS`\u001eXZ\u0014&D0%\u0006\f\"E08Zv^n\u0013\rbp\u0011}F";
      b[11] = "h\u000e\fgbc2S\u001c\u001b't1\u0011\u0001\\7\u001d(\u0006]\"#`d\u0006]\u001b`~?\u0005P}:$:\u0006l&;})W\u0012|fmU";
      b[12] = "\u001cf3*.t\u001a) \u007f@\u0006|\u001e\b\u0007\r\u0010}Wyu0\"Ho\u007f:#w";
      b[13] = ".@\fY\u0007*(\u000f\u001f\fiYI+8f>XN87t$NOqF\u0006\u0019|zI@I\n)";
      b[14] = "V8=+H?Pw.~&N6S\n\u001a&=]y#+\u001e;\u0012jv";
      b[15] = "r1@}W$*sAz4\u0017I6\\)]v/l\u0006,^JplU*\b,*6P)4";
      b[16] = "O\u0010DIUpI_W\u001c;\u0010u\u001cZC\u0006q\rG]CXH";
      b[17] = "\u001fXz`S\u0012\u0019\u0017i5=ů%PidT\u0016C\n3aW";
      b[18] = ",v4Iylkr;\u000e\u0010=\u00102>Xy-vhd]z\u0011)h7[,ws22X\u0010";
      b[19] = "&\u0005S\r\nM J@Xdɔ\u001c\tM\u0007YLdRJ\u0007\u0007";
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
               var12 = b(611735385785302L, 0L);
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
               var23 = b(611735385785302L, 0L);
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
               var23 = b(611735385785302L, 0L);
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
         if (var8 != 192 && var8 != 'M' && var8 != 'c' && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_D8E7D2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
