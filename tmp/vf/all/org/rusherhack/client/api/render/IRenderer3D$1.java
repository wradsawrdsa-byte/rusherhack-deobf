package org.rusherhack.client.api.render;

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
public final class IRenderer3D$1 {
   private static final Object[] a = new Object[15];
   private static final String[] b = new String[15];

   static {
      long var7 = C_D10D50.a(7571831656991332870L, 5696228880989454386L, MethodHandles.lookup().lookupClass()).a(118484677122451L) ^ 33221733638691L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var7 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var7 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8630340388154745032L;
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
      int[] var16 = new int[a<"Ö">(7842688725459956042L, var7).length];
      boolean var28 = true;
      $SwitchMap$net$minecraft$core$Direction = var16;

      try {
         a<"l">(7841994581335603385L, var7)[a<"À">(a<"l">(7842428819683790953L, var7), 7842644680977956828L, var7)] = 3 >> 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         int[] var17 = a<"l">(7841994581335603385L, var7);
         var10001 = a<"À">(a<"l">(7842252221442910855L, var7), 7842644680977956828L, var7);
         boolean var10004 = true;
         var17[var10001] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         int[] var18 = a<"l">(7841994581335603385L, var7);
         var10001 = a<"À">(a<"l">(7842232704578318731L, var7), 7842644680977956828L, var7);
         boolean var30 = true;
         var18[var10001] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         int[] var19 = a<"l">(7841994581335603385L, var7);
         var10001 = a<"À">(a<"l">(7841956179601946298L, var7), 7842644680977956828L, var7);
         boolean var31 = true;
         var19[var10001] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         int[] var20 = a<"l">(7841994581335603385L, var7);
         var10001 = a<"À">(a<"l">(7842373172810905142L, var7), 7842644680977956828L, var7);
         boolean var32 = true;
         var20[var10001] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         int[] var21 = a<"l">(7841994581335603385L, var7);
         var10001 = a<"À">(a<"l">(7842105690979655050L, var7), 7842644680977956828L, var7);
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
               case 0 -> 40;
               case 1 -> 46;
               case 2 -> 51;
               case 3 -> 16;
               case 4 -> 57;
               case 5 -> 33;
               case 6 -> 45;
               case 7 -> 26;
               case 8 -> 50;
               case 9 -> 15;
               case 10 -> 60;
               case 11 -> 38;
               case 12 -> 31;
               case 13 -> 0;
               case 14 -> 20;
               case 15 -> 32;
               case 16 -> 27;
               case 17 -> 28;
               case 18 -> 54;
               case 19 -> 48;
               case 20 -> 41;
               case 21 -> 8;
               case 22 -> 42;
               case 23 -> 17;
               case 24 -> 2;
               case 25 -> 24;
               case 26 -> 18;
               case 27 -> 4;
               case 28 -> 47;
               case 29 -> 62;
               case 30 -> 23;
               case 31 -> 9;
               case 32 -> 52;
               case 33 -> 7;
               case 34 -> 56;
               case 35 -> 13;
               case 36 -> 34;
               case 37 -> 53;
               case 38 -> 11;
               case 39 -> 36;
               case 40 -> 63;
               case 41 -> 39;
               case 42 -> 19;
               case 43 -> 12;
               case 44 -> 1;
               case 45 -> 14;
               case 46 -> 25;
               case 47 -> 49;
               case 48 -> 30;
               case 49 -> 44;
               case 50 -> 6;
               case 51 -> 35;
               case 52 -> 61;
               case 53 -> 43;
               case 54 -> 5;
               case 55 -> 59;
               case 56 -> 3;
               case 57 -> 22;
               case 58 -> 21;
               case 59 -> 10;
               case 60 -> 55;
               case 61 -> 37;
               case 62 -> 58;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = "SKF(3,SKQt?#I\u0000Qj?6Nq\u00005ku";
      a[1] = "a\u001e\u0004\u0016b_W;\u0004\u0016u\u0003[4\u001e]u\u001d[!\u0019,$B\u000fbQ";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "(\u0003ovo54\u0019m*u!$\u001a&;q)\"\u001f|v|0._z=s$\"\u0003&\u0011O%)\u0015m*x2t5,i";
      a[4] = "\".";
      a[5] = ";1U5!\u001e0>Dz@\u0010;5@ ";
      a[6] = " \u0000$8h\u001eq\u0010)\u0004q\b)\f/\u007f\u000fX}\u0001\"|a\u000e*\u001f~\u0004";
      a[7] = "%pl\u0003\u0003&t`a?\u0003#$`lV\u0000Yq~0M_ .;c]d";
      a[8] = "RMK/\u0004X\u0003]F\u0013\rFRXADZ\u001e\u0007\u0007\u0013\u0013\u000eVY\u0000Jl_FT";
      a[9] = "mFB0M3<VO\fD-mSH[\u0013u8\u000b\u001f\fG=f\u000bCs\u0016-k";
      a[10] = ":\u0006Bl\u0004Gk\u0016OP\rY:\u0013H\u0007Z\u0001oL\u001fP\u000eI1KC/_Y<";
      a[11] = "gM)Fp<6]$zy\"gX#-.z2\u0007~zz2l\u0000(\u0005+\"a";
      a[12] = "1\u0012{'(7f\u0013q2\u0010zP\nw*{6N\u001cnzv;wYs7v;`\u000f\u007f8lz`\u0012l;<\u001aj\u000f{=l7l\u0013\u0016ll*5\u001ay6i0w";
      a[13] = "{4\u0004\"M,*$\t\u001eD2{!\u000eI\u0013j.~_\u001eG\"py\u0005a\u00162}";
      a[14] = "j>\u0019v/L;.\u0014J&Rj+\u0013\u001dq\n?tCJ%Bas\u00185tRl";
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
               var12 = b(386023449776131L, 0L);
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
               var23 = b(386023449776131L, 0L);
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
               var23 = b(386023449776131L, 0L);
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
         if (var8 != 237 && var8 != 'Q' && var8 != 'l' && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/api/render/IRenderer3D$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
