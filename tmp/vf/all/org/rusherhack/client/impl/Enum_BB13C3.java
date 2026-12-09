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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_BB13C3 {
   VANILLA,
   ALTERNATE,
   SEQUENTIAL,
   INSTANT;

   // $VF: synthetic field
   private static final Enum_BB13C3[] Ҍ;
   private static final long a = C_D10D50.a(8061210709188765558L, 1593808198685199694L, MethodHandles.lookup().lookupClass()).a(49398100227578L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 135027327609025L;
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
      String var5 = "ü\u0087~ÖüXæ\u0091\u0002\u0095b\u0018L\u008e\\\u0080\bã\u0002¾lõ\u008e³b";
      int var7 = "ü\u0087~ÖüXæ\u0091\u0002\u0095b\u0018L\u008e\\\u0080\bã\u0002¾lõ\u008e³b".length();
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
                     String var23 = var0[1];
                     long var31 = -1797063798085140881L;
                     String var24 = BlockReference.$(var23);
                     int var32 = 5 >> 3;
                     int var10005 = 1;
                     VANILLA = new Enum_BB13C3();
                     String var25 = var0[3];
                     long var33 = -1799139149738152653L;
                     String var26 = WindowContentHandlerBase.$(var25);
                     var10005 = 4 ^ 5;
                     SEQUENTIAL = new Enum_BB13C3();
                     String var27 = var0[0];
                     long var34 = -1797063798085140881L;
                     String var28 = BlockReference.$(var27);
                     boolean var37 = true;
                     ALTERNATE = new Enum_BB13C3();
                     String var29 = var0[2];
                     long var35 = -1799139149738152653L;
                     String var30 = WindowContentHandlerBase.$(var29);
                     var37 = true;
                     INSTANT = new Enum_BB13C3();
                     long var15 = -1797290998761831775L;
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

                  var5 = "×B\n\u009bâáÐÅ\u0010 Ò°ü3Í«ù»F\u0018ÿ½^\b\"";
                  var7 = "×B\n\u009bâáÐÅ\u0010 Ò°ü3Í«ù»F\u0018ÿ½^\b\"".length();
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
               case 0 -> 15;
               case 1 -> 21;
               case 2 -> 53;
               case 3 -> 11;
               case 4 -> 3;
               case 5 -> 34;
               case 6 -> 35;
               case 7 -> 14;
               case 8 -> 41;
               case 9 -> 25;
               case 10 -> 17;
               case 11 -> 57;
               case 12 -> 38;
               case 13 -> 24;
               case 14 -> 60;
               case 15 -> 55;
               case 16 -> 54;
               case 17 -> 6;
               case 18 -> 1;
               case 19 -> 7;
               case 20 -> 4;
               case 21 -> 33;
               case 22 -> 50;
               case 23 -> 56;
               case 24 -> 0;
               case 25 -> 8;
               case 26 -> 16;
               case 27 -> 49;
               case 28 -> 28;
               case 29 -> 9;
               case 30 -> 10;
               case 31 -> 36;
               case 32 -> 58;
               case 33 -> 62;
               case 34 -> 59;
               case 35 -> 39;
               case 36 -> 40;
               case 37 -> 32;
               case 38 -> 46;
               case 39 -> 51;
               case 40 -> 2;
               case 41 -> 5;
               case 42 -> 44;
               case 43 -> 37;
               case 44 -> 47;
               case 45 -> 23;
               case 46 -> 31;
               case 47 -> 63;
               case 48 -> 29;
               case 49 -> 18;
               case 50 -> 20;
               case 51 -> 48;
               case 52 -> 26;
               case 53 -> 42;
               case 54 -> 13;
               case 55 -> 30;
               case 56 -> 43;
               case 57 -> 12;
               case 58 -> 22;
               case 59 -> 52;
               case 60 -> 19;
               case 61 -> 61;
               case 62 -> 45;
               default -> 27;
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
      b[0] = "*Z6N `6@4\u0012:t&C\u007f\u0003>| F%N3e,\u00067\u00053a0Z4N1z(E0\u000e6;$Z6N\u0010y*K:27s Z4\u000e1p";
      b[1] = "\\IB8\u0002&WFSw\u007f>DAZ>";
      b[2] = "\u0006n\u000fr}|\u001at\r.gh\nwF?c`\fr\u001crfd\u0019pFŕ";
      b[3] = "9v]i?r\u0010OAs=.\n[Qpv?\u000eSWu,r\u000bWBwvŕY";
      b[4] = "\u00044Y\u0012g\u0006\u0018.[N}\u0012\b-\u0010_y\u001a\u000e(J\u0012t\u0003\u0002hKU;\u0004\u0002(ZSb]</PXz\u0004()PHp\u001d\u001f\u000e_Rq\u001f\u000e4|]f\u0016";
      b[5] = "\u0019MH\u001b:\u000b0tT\u00018W*`D\u0002sF.hB\u0007)\u000b+lW\u0005sĬy";
      b[6] = "q\u0003(SV>z\f9\u001c=<n\u000f";
      b[7] = "\u001b\"^\u0011l>\u0010-O^\u0001>\u00100[";
      b[8] = "w\u0005S[n!|\nB\u0014\u000f/w\u0001FN";
      b[9] = "w\frS!27AuLST\u0007;\u000eo\u0017CND>\u0016+xv\u0004s\u00114";
      b[10] = "o)\u007f85N/dx'G7\u0010\u0003\u001e\t\u0001*Va3}?\u0004n!~z ";
      b[11] = "\u000b\tA\u0002aMKDF\u001d\u0013¶2C\u0004\u0002a\n\n\u0005\u0019\u0004zu";
      b[12] = "\u0007\u0004\r6\u0004x\\ZS#hxR\u0001\u0010%/h;X\u0004!\u0005e\u0000]\u0010!\u0017\u0006AU\u000ewSx\u000b]\u0002HTg[\u001b\u00016\u000f9\u0005\u000em";
      b[13] = ",pl\u0001&_l=k\u001eTӣ\u0015:)\u0001&\u0018-|4\u0007=";
      b[14] = ";Z-\u000bF\u001f{\u0017*\u00144|OrM>r{CbTs\rV?SbKM\u001b8L";
      b[15] = " q\u0004\u0007dFi.[|!>cx_C6@)pS|w\u000ezw\u0007\u0002=\u0006vH";
      b[16] = "2n>C56r#9\\GGOCNa\u0001GWR\u0003\u000263sm;B{4l";
      b[17] = "$9AGow\"9@AT#\u001e?@Ck4`uHOTu.&O\u001b*?&*p";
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
               var12 = b(600543162070262L, 0L);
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
               var23 = b(600543162070262L, 0L);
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
               var23 = b(600543162070262L, 0L);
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
         if (var8 != 'c' && var8 != 'K' && var8 != 'Z' && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_BB13C3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
