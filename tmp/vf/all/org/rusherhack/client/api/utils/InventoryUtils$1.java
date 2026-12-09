package org.rusherhack.client.api.utils;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class InventoryUtils$1 {
   private static final Object[] a = new Object[15];
   private static final String[] b = new String[15];

   static {
      long var7 = C_D10D50.a(-3742417120703832641L, -6073870437662672169L, MethodHandles.lookup().lookupClass()).a(228641199580773L) ^ 100740629134573L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var7 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var7 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2953121703416672794L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var27 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      int var10001 = -1;
      long var0 = var27;
      int[] var16 = new int[a<"¥">(195569916897977743L, var7).length];
      boolean var28 = true;
      $SwitchMap$net$minecraft$world$entity$EquipmentSlot = var16;

      try {
         a<"n">(195402686551370389L, var7)[a<"ö">(a<"n">(195257147845808341L, var7), 195301844787498462L, var7)] = 5 >> 2;
      } catch (NoSuchFieldError var15) {
      }

      try {
         int[] var17 = a<"n">(195402686551370389L, var7);
         var10001 = a<"ö">(a<"n">(195535435668366445L, var7), 195301844787498462L, var7);
         boolean var10004 = true;
         var17[var10001] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         int[] var18 = a<"n">(195402686551370389L, var7);
         var10001 = a<"ö">(a<"n">(195670452924023863L, var7), 195301844787498462L, var7);
         boolean var30 = true;
         var18[var10001] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         int[] var19 = a<"n">(195402686551370389L, var7);
         var10001 = a<"ö">(a<"n">(195789743534355355L, var7), 195301844787498462L, var7);
         boolean var31 = true;
         var19[var10001] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         int[] var20 = a<"n">(195402686551370389L, var7);
         var10001 = a<"ö">(a<"n">(195746184904217392L, var7), 195301844787498462L, var7);
         boolean var32 = true;
         var20[var10001] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         int[] var21 = a<"n">(195402686551370389L, var7);
         var10001 = a<"ö">(a<"n">(195461638320009103L, var7), 195301844787498462L, var7);
         int var29 = (int)var0;
         boolean var33 = true;
         var21[var10001] = var29;
      } catch (NoSuchFieldError var10) {
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 3;
               case 2 -> 46;
               case 3 -> 2;
               case 4 -> 37;
               case 5 -> 19;
               case 6 -> 15;
               case 7 -> 10;
               case 8 -> 29;
               case 9 -> 43;
               case 10 -> 38;
               case 11 -> 36;
               case 12 -> 1;
               case 13 -> 30;
               case 14 -> 44;
               case 15 -> 14;
               case 16 -> 59;
               case 17 -> 6;
               case 18 -> 16;
               case 19 -> 32;
               case 20 -> 50;
               case 21 -> 53;
               case 22 -> 31;
               case 23 -> 7;
               case 24 -> 54;
               case 25 -> 57;
               case 26 -> 62;
               case 27 -> 23;
               case 28 -> 35;
               case 29 -> 5;
               case 30 -> 49;
               case 31 -> 56;
               case 32 -> 4;
               case 33 -> 11;
               case 34 -> 61;
               case 35 -> 26;
               case 36 -> 34;
               case 37 -> 12;
               case 38 -> 33;
               case 39 -> 24;
               case 40 -> 8;
               case 41 -> 42;
               case 42 -> 60;
               case 43 -> 21;
               case 44 -> 40;
               case 45 -> 58;
               case 46 -> 9;
               case 47 -> 51;
               case 48 -> 27;
               case 49 -> 55;
               case 50 -> 52;
               case 51 -> 22;
               case 52 -> 39;
               case 53 -> 17;
               case 54 -> 41;
               case 55 -> 47;
               case 56 -> 28;
               case 57 -> 25;
               case 58 -> 13;
               case 59 -> 48;
               case 60 -> 63;
               case 61 -> 45;
               case 62 -> 20;
               default -> 0;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = "\u0012\u001fp\u000e/1\u0012\u001fgR#>\bTgL#+\u000f%5\u0013rl";
      a[1] = "~h~\u0002*2br|^0&rq7O4.ttm\u000297x4lX1+b4PB.\"\u007fnv^!\u0012esu_|v";
      a[2] = "fM";
      a[3] = int.class;
      b[3] = "java/lang/Integer";
      a[4] = "\\C+\u0006z\u0002jf+\u0006m^fi1Mm@f|6<?\u001f7;~";
      a[5] = "A\u0014C&\u0013KJ\u001bRirEA\u0010V3";
      a[6] = "8+d$_Eqr6E\u0001Mns8\u0012Q\u0015<,T~S\u001cb'=7\nN";
      a[7] = "r\u0019P\u000b:/;@\u0002jm<%D\u0006\u0003nFsN\u000b\to 4Z\r[\n";
      a[8] = "c\u00186Y7/>I|\u0010F;\u0001\u000bg\u001e-w\u001f\u001d~N z&Xc\u0003 z1\u000eo\f:;%\u0013|\u0006*;7\u0012z\u0003:fv9\u007f\u001f'o?\u0019`\u001e\u001ds=\b\u0006[;f5HaZyv(";
      a[9] = "e\\@}\u0010h,\u0005\u0012\u001cN`3\u0004\u001cK\u001e8`^p'\u001c1?P\u0019nEc";
      a[10] = "\u0013\u0007<#y,Z^nB'$E_`\u0015w|\u0017\u0002\fyuuI\u000be0,'";
      a[11] = "\u001dw\u00167\u0019oT.DVWoB6K-)=\u0018%\u001af\u0013o\u001b/DV";
      a[12] = "\u0013l?\u0018P?Z5my\u000e7E4c.^o\u0016a\u000fB\\fI`f\u000b\u00054";
      a[13] = "_ ]\u0014V.\u0016y\u000fu\b&\tx\u0001\"X~[&mNZw\u0005,\u0004\u0007\u0003%";
      a[14] = "sa\u0013Xu{:8A9+s%9On{+wa#\u0002y\")mJK p";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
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
               var12 = b(399445890006501L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(399445890006501L, 0L);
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
                     a[var4] = var19;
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
               var23 = b(399445890006501L, 0L);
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
         if (var8 != 'C' && var8 != 'Y' && var8 != 'n' && var8 != 'A') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 165) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/InventoryUtils$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
