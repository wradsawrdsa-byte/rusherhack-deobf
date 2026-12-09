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
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.local.LocalAccess;

public enum Enum_AB6EC6 {
   CIRCLE,
   DIRECTION,
   OFF;

   private static final long a = C_D10D50.a(7798979678131569163L, -5140263878932389266L, MethodHandles.lookup().lookupClass()).a(169195398961805L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 136436680304350L;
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
      String var5 = "'\u0010Zd#|C\u001a\u0010r=xñ\u0094mª\u0011\u001d\u00927J÷\u0098\u008dÓ\b\u0087}ÿ\u00ady~\u0095Ä";
      int var7 = "'\u0010Zd#|C\u001a\u0010r=xñ\u0094mª\u0011\u001d\u00927J÷\u0098\u008dÓ\b\u0087}ÿ\u00ady~\u0095Ä".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = 8505397301415639944L;
            String var17 = BlockReference.$(var16);
            int var23 = 3 & 4;
            int var10005 = 1;
            OFF = new Enum_AB6EC6();
            String var18 = var0[2];
            long var24 = 8506886946259394149L;
            String var19 = C_1DE792.Ǥ(var18);
            var10005 = 3 >> 1;
            CIRCLE = new Enum_AB6EC6();
            String var20 = var0[1];
            long var25 = 8505397301415639944L;
            String var21 = BlockReference.$(var20);
            boolean var27 = true;
            DIRECTION = new Enum_AB6EC6();
            long var12 = 8507009038985971442L;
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
               case 0 -> 19;
               case 1 -> 22;
               case 2 -> 59;
               case 3 -> 13;
               case 4 -> 60;
               case 5 -> 27;
               case 6 -> 15;
               case 7 -> 5;
               case 8 -> 61;
               case 9 -> 47;
               case 10 -> 33;
               case 11 -> 11;
               case 12 -> 31;
               case 13 -> 36;
               case 14 -> 42;
               case 15 -> 17;
               case 16 -> 45;
               case 17 -> 38;
               case 18 -> 25;
               case 19 -> 57;
               case 20 -> 35;
               case 21 -> 52;
               case 22 -> 53;
               case 23 -> 12;
               case 24 -> 20;
               case 25 -> 39;
               case 26 -> 7;
               case 27 -> 4;
               case 28 -> 18;
               case 29 -> 16;
               case 30 -> 10;
               case 31 -> 50;
               case 32 -> 26;
               case 33 -> 58;
               case 34 -> 51;
               case 35 -> 56;
               case 36 -> 48;
               case 37 -> 55;
               case 38 -> 1;
               case 39 -> 49;
               case 40 -> 34;
               case 41 -> 62;
               case 42 -> 46;
               case 43 -> 30;
               case 44 -> 6;
               case 45 -> 54;
               case 46 -> 32;
               case 47 -> 29;
               case 48 -> 0;
               case 49 -> 23;
               case 50 -> 14;
               case 51 -> 43;
               case 52 -> 9;
               case 53 -> 8;
               case 54 -> 40;
               case 55 -> 28;
               case 56 -> 21;
               case 57 -> 3;
               case 58 -> 37;
               case 59 -> 44;
               case 60 -> 63;
               case 61 -> 2;
               case 62 -> 24;
               default -> 41;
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
      b[0] = "\u001e\u000bF\u007fdV\u0002\u0011D#~B\u0012\u0012\u000f2zJ\u0014\u0017U\u007f\u007fN\u0001\u0015\u000fѺ";
      b[1] = "\fk\u001cx\t\u0004\u0007d\r7b\u0006\u0013g";
      b[2] = "\t\u0000,j\u0005W\u0002\u000f=%hW\u0002\u0012)";
      b[3] = "R)0\u000f}sY&!@\u0000kJ!(\t";
      b[4] = "U\u001e\u001cyKgI\u0004\u001e%QsY\u0007U4U{_\u0002\u000fyP\u007fJ\u0000U%\\|^\t\tyԘ";
      b[5] = "wdx\u0014S ^]d\u000eQ|DIt\r\u001am@Ar\b@ EEg\n\u001aХ\u0017";
      b[6] = "\u0001\u0012}z'\u0011\u001d\b\u007f&=\u0005\r\u000b479\r\u000b\u000enz4\u0014\u0007N|14\u0010\u001b\u0012\u007fz6\u000b\u0003\r{:1J\u000f\u0012}z\u0017\b\u0001\u0003q\u00060\u0002\u000b\u0012\u007f:6\u0001";
      b[7] = "l\b@>JzE1\\$H&_%L'\u00037[-J\"Yz^)_ \u0003ѿ\f";
      b[8] = "\bk0M3[\u0003d!\u0002RU\bo%X";
      b[9] = "t\rE\u0003:p$\u0019^eJ^\u001f-{(\u0001..\u001cY^n~:\u0007";
      b[10] = "7JI\u0005r^g^Rc\u0005p\\lx?\bv@!\u0002\b3W=NR\u001c(";
      b[11] = "Lh0O\t\u0016Vllp\u001c\u001cX/b7\fu\u0005\"q\f\bOM>q\u0014bO\u0002.2\u001b\r\u0016C8\u007fp\u0012O\u0003md\u0013\bK_R";
      b[12] = "\u00179\u0013((dG-\bNǀ\u000b\u001a#\n-m6\u001e3\u0002/";
      b[13] = "\u001dR,\ne\u000bMF7l\u0019*b9g\u0007$\u0002\u0017V7\u0013?";
      b[14] = "D\nFfoD\u0005RO?\u0011Ǖ\u007f\nA#,R\u0010S\u00005a9E\u000e\u0003bzV\u001cO\u0015/\u0011";
      b[15] = "\u001d{n+\u000f=MouMØR\u0010aw.Jo\u0014q\u007f,4";
      b[16] = "sNC!+).\u0014\u001b<VlO\u0010\u00191k+ IX'&@u\u0014[p=/,UM=V";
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
               var12 = b(572761004698738L, 0L);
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
               var23 = b(572761004698738L, 0L);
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
               var23 = b(572761004698738L, 0L);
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
         if (var8 != 'D' && var8 != 'T' && var8 != 201 && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 226) {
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
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_AB6EC6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
