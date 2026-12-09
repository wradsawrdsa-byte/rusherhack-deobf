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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.local.LocalAccess;

public enum Enum_1D0640 {
   SOLID,
   BOUNCY,
   DOLPHIN,
   STRICT;

   // $VF: synthetic field
   private static final Enum_1D0640[] Ӌ;
   private static final long a = C_D10D50.a(-7104645864243102562L, -8031401461137297404L, MethodHandles.lookup().lookupClass()).a(113993050062012L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 15704549367285L;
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
      String var5 = "\u009a\u0096{YÜ\u009b\u001aj\b\u0096eÂ(í\u0085Op";
      int var7 = "\u009a\u0096{YÜ\u009b\u001aj\b\u0096eÂ(í\u0085Op".length();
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
                     String var23 = var0[0];
                     long var31 = -64860173390748945L;
                     String var24 = CommandException.$(var23);
                     int var32 = 5 >> 3;
                     int var10005 = 1;
                     SOLID = new Enum_1D0640();
                     String var25 = var0[2];
                     long var33 = -65068927210971996L;
                     String var26 = RenderContext.$(var25);
                     var10005 = 3 & 5;
                     STRICT = new Enum_1D0640();
                     String var27 = var0[1];
                     long var34 = -64860173390748945L;
                     String var28 = CommandException.$(var27);
                     boolean var37 = true;
                     DOLPHIN = new Enum_1D0640();
                     String var29 = var0[3];
                     long var35 = -65068927210971996L;
                     String var30 = RenderContext.$(var29);
                     var37 = true;
                     BOUNCY = new Enum_1D0640();
                     long var15 = -65254685348597025L;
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

                  var5 = "ØsÈKbÃÁ/\bp¨«ý3º\u009bT";
                  var7 = "ØsÈKbÃÁ/\bp¨«ý3º\u009bT".length();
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
               case 0 -> 43;
               case 1 -> 17;
               case 2 -> 41;
               case 3 -> 49;
               case 4 -> 39;
               case 5 -> 38;
               case 6 -> 44;
               case 7 -> 31;
               case 8 -> 48;
               case 9 -> 34;
               case 10 -> 55;
               case 11 -> 6;
               case 12 -> 27;
               case 13 -> 28;
               case 14 -> 42;
               case 15 -> 11;
               case 16 -> 15;
               case 17 -> 5;
               case 18 -> 20;
               case 19 -> 3;
               case 20 -> 0;
               case 21 -> 16;
               case 22 -> 23;
               case 23 -> 1;
               case 24 -> 62;
               case 25 -> 57;
               case 26 -> 14;
               case 27 -> 63;
               case 28 -> 58;
               case 29 -> 7;
               case 30 -> 24;
               case 31 -> 45;
               case 32 -> 32;
               case 33 -> 50;
               case 34 -> 21;
               case 35 -> 2;
               case 36 -> 46;
               case 37 -> 4;
               case 38 -> 37;
               case 39 -> 12;
               case 40 -> 26;
               case 41 -> 22;
               case 42 -> 25;
               case 43 -> 35;
               case 44 -> 10;
               case 45 -> 59;
               case 46 -> 33;
               case 47 -> 60;
               case 48 -> 52;
               case 49 -> 36;
               case 50 -> 9;
               case 51 -> 56;
               case 52 -> 53;
               case 53 -> 30;
               case 54 -> 51;
               case 55 -> 47;
               case 56 -> 54;
               case 57 -> 40;
               case 58 -> 8;
               case 59 -> 19;
               case 60 -> 18;
               case 61 -> 29;
               case 62 -> 61;
               default -> 13;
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
      b[0] = "@8I\u000e1*\\\"KR+>L!\u0000C/6J$Z\u000e*2_&\u0000Ɵ";
      b[1] = "\bXt\u001d_d!ah\u0007]8;ux\u0004\u0016)?}~\u0001Ld:yk\u0003\u0016ǵh";
      b[2] = "v1\bLj]}>\u0019\u0003\u0001_i=";
      b[3] = ");C\u0012\bm\"4R]em\")F";
      b[4] = "\u000b\u0004\u0000\u0015-K\u0000\u000b\u0011ZPS\u0013\f\u0018\u0013";
      b[5] = "Bj.V#K^p,\n9_Nsg\u001b=WHv=V0ND6;\u001d?ZHjg*4PI};;>PY}1\f";
      b[6] = "\u0018cew\u001c\u00171Zym\u001eK+NinUZ/Fok\u000f\u0017*BziUƆx";
      b[7] = ":\\\rGzm&F\u000f\u001b`y6ED\ngj0\u0000\t\u0006eu4@\u000eGm`6K\u001a\u001daw;]D*gu8O\u0004\rM`6K\u001a\u001daw;";
      b[8] = "\u0001\u0016':!c\n\u00196u@m\u0001\u00122/";
      b[9] = "n$%<\u000bti'?_Ώ\u00105/ <\u0014r6x'-f";
      b[10] = "\u001f7\"XWrI ?O/:$s-PB'Jyi\u0010\u0013\u0016\u001e4)D\u001ex\u0014pi\u0015/";
      b[11] = "2v#2W_5u9Qӹ;i}&2HYj*!#";
      b[12] = "r\rL\u001fKj%\u0015\t_7}\"\u0014\r\bpmKJ\u0012\u000e[< \u000f\u0019\u001b[\u0003q\r\t\b\u0006m{IIY7:6L\n\u0019^m.\tJe";
      b[13] = "jh\u0002W2%mk\u00184\u0004\u0006I\u0012-48zn0\fP?yt";
      b[14] = "#\n!|?\u007f$\t;\u001f\tG\u001ep\tCR|\u007fR!r6{|H";
      b[15] = "Q\\n\b 5\u0013T9\u0000\u001ful\n+\u0003rh\u0002\u0000oC#YVM/\u0017.7\\\toF\u001f";
      b[16] = "\r&1%\u0017~\n%+F0]7[\u0019\u0017z}Q~1+\u001ezRd";
      b[17] = "F\u0003VhaEA\u0000L\u000b@fe`uJJ!F\u0003VhaEA\u0000L";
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
               var12 = b(594086018848558L, 0L);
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
               var23 = b(594086018848558L, 0L);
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
               var23 = b(594086018848558L, 0L);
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
         if (var8 != 'D' && var8 != 'B' && var8 != 'Q' && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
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
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_1D0640" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
