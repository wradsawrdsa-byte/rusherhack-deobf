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
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public enum Enum_740DAA {
   OFF,
   GRIM,
   NCP;

   // $VF: synthetic field
   private static final Enum_740DAA[] Ρ;
   private static final long a = C_D10D50.a(-6948568419618558154L, 8828678709565435920L, MethodHandles.lookup().lookupClass()).a(19591787846236L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 128966486327754L;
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
      String var5 = "îm9¶µ\u001e[6\bí'ñ\\8º§Á\bw\u0090_½Q¾Vr";
      int var7 = "îm9¶µ\u001e[6\bí'ñ\\8º§Á\bw\u0090_½Q¾Vr".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = -8915319117463184117L;
            String var17 = CommandUtils.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            GRIM = new Enum_740DAA();
            String var18 = var0[0];
            long var24 = -8916826912837749935L;
            String var19 = StringCapture.$(var18);
            var10005 = 5 >> 2;
            NCP = new Enum_740DAA();
            String var20 = var0[2];
            long var25 = -8915319117463184117L;
            String var21 = CommandUtils.$(var20);
            boolean var27 = true;
            OFF = new Enum_740DAA();
            long var12 = -8916739379610372028L;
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
               case 0 -> 31;
               case 1 -> 15;
               case 2 -> 61;
               case 3 -> 56;
               case 4 -> 55;
               case 5 -> 29;
               case 6 -> 52;
               case 7 -> 24;
               case 8 -> 8;
               case 9 -> 18;
               case 10 -> 6;
               case 11 -> 28;
               case 12 -> 22;
               case 13 -> 36;
               case 14 -> 30;
               case 15 -> 39;
               case 16 -> 5;
               case 17 -> 47;
               case 18 -> 59;
               case 19 -> 26;
               case 20 -> 63;
               case 21 -> 10;
               case 22 -> 44;
               case 23 -> 58;
               case 24 -> 54;
               case 25 -> 43;
               case 26 -> 33;
               case 27 -> 11;
               case 28 -> 13;
               case 29 -> 53;
               case 30 -> 0;
               case 31 -> 48;
               case 32 -> 40;
               case 33 -> 21;
               case 34 -> 42;
               case 35 -> 62;
               case 36 -> 16;
               case 37 -> 37;
               case 38 -> 46;
               case 39 -> 14;
               case 40 -> 35;
               case 41 -> 17;
               case 42 -> 50;
               case 43 -> 60;
               case 44 -> 23;
               case 45 -> 38;
               case 46 -> 49;
               case 47 -> 3;
               case 48 -> 57;
               case 49 -> 27;
               case 50 -> 51;
               case 51 -> 20;
               case 52 -> 1;
               case 53 -> 45;
               case 54 -> 4;
               case 55 -> 25;
               case 56 -> 34;
               case 57 -> 9;
               case 58 -> 12;
               case 59 -> 19;
               case 60 -> 7;
               case 61 -> 32;
               case 62 -> 2;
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
      b[0] = "/o\u0003j~<3u\u00016d(#vJ'` %s\u0010je$0qJɑ";
      b[1] = "\u001fK1\u0007?66r-\u001d=j,f=\u001ev{(n;\u001b,6-j.\u0019vȍ\u007f";
      b[2] = "t~H\u0019+hhdJE1|xg\u0001T6o~\"LX4pzbK\u0019\u001arvaNY=HoeCD";
      b[3] = "`\r#T\u0010qk\u00022\u001bmix\u0005;R";
      b[4] = "^%/\u0013<^w\u001c3\t>\u0002m\b#\nu\u0013i\u0000%\u000f/^l\u00040\ruɥ>";
      b[5] = "V\u0016-V =J\f/\n:)Z\u000fd\u001b=:\\J)\u0017?%X\n.V3:^\u0011'\u001d<<\u00177>\n;&^'+\b&=K\u0001";
      b[6] = "Km\u001ay2_@b\u000b6Y]Ta";
      b[7] = "\u0004\bm\u001e'7\u000f\u0007|QJ7\u000f\u001ah";
      b[8] = "\u0012\f-FJt\u0019\u0003<\t+z\u0012\b8S";
      b[9] = "sw\b|)n}bE\u001c\u0019_\rUy#1t,o\u0012-$9";
      b[10] = "A6\u0006\u0015k$O#KuR\u0004&QH\u0012e/\u0001:F\u0007(";
      b[11] = "S]Xv}9]H\u0015\u0016E\u001c\":\u0016qs2\u0013Q\u0018d>";
      b[12] = "C(7_\u001e\u0014M=z?ȁ\u007fG\"~M\u000b\u001b\u0015+$^a";
      b[13] = ":(~;Kh<kvf1z\u0001n-bH?8;w1\u000bV;>.rXond}11";
      b[14] = "\u0012\u0018K9\u0002%\u0012O\r`>?GMNiy/.\u0014Y\u007f\u0006%\u0014SMf_A\u0014CZ}WxA\u0019\t>>}\u001fQ\u000e8Z}H\u0017W\u0004";
      b[15] = "M\u00018g:sC\u0014u\u0007Ϭ\u0018I\u000bqu/|\u001b\u0002+f";
      b[16] = "ftgE\u0011v6w4I}(_6dR\u0004mfc>\u0001G\u0004efgB\u0014=0<4\u0001}";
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
               var12 = b(612018326388788L, 0L);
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
               var23 = b(612018326388788L, 0L);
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
               var23 = b(612018326388788L, 0L);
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
         if (var8 != 254 && var8 != 'w' && var8 != 'F' && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 252) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_740DAA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
