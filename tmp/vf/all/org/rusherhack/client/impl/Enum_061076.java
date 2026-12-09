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
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public enum Enum_061076 {
   UPPER_CASE,
   NORMAL,
   LOWER_CASE;

   // $VF: synthetic field
   private static final Enum_061076[] ȳ;
   private static final long a = C_D10D50.a(6482837655902301451L, 771869696232634613L, MethodHandles.lookup().lookupClass()).a(180432408568495L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 59286104140140L;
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
      String var5 = "Î2Ö,3\u00036Ì\u008d~ÅVú=è\n\b$cÊ\u0085\u009d\"Å\u008b\u0010í´\u0005Ï\u009cû{é·\u0013°Î¢\u0096\u0099Ý";
      int var7 = "Î2Ö,3\u00036Ì\u008d~ÅVú=è\n\b$cÊ\u0085\u009d\"Å\u008b\u0010í´\u0005Ï\u009cû{é·\u0013°Î¢\u0096\u0099Ý".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = -732193332295977374L;
            String var17 = StringCapture.$(var16);
            int var23 = 3 & 4;
            int var10005 = 1;
            NORMAL = new Enum_061076();
            String var18 = var0[2];
            long var24 = -731922241128370443L;
            String var19 = PlayerMessage.$(var18);
            var10005 = 3 >> 1;
            LOWER_CASE = new Enum_061076();
            String var20 = var0[0];
            long var25 = -732193332295977374L;
            String var21 = StringCapture.$(var20);
            boolean var27 = true;
            UPPER_CASE = new Enum_061076();
            long var12 = -731897882366412053L;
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
               case 0 -> 38;
               case 1 -> 27;
               case 2 -> 63;
               case 3 -> 49;
               case 4 -> 14;
               case 5 -> 40;
               case 6 -> 20;
               case 7 -> 18;
               case 8 -> 28;
               case 9 -> 16;
               case 10 -> 57;
               case 11 -> 5;
               case 12 -> 35;
               case 13 -> 58;
               case 14 -> 3;
               case 15 -> 45;
               case 16 -> 41;
               case 17 -> 9;
               case 18 -> 46;
               case 19 -> 34;
               case 20 -> 37;
               case 21 -> 62;
               case 22 -> 36;
               case 23 -> 12;
               case 24 -> 43;
               case 25 -> 29;
               case 26 -> 32;
               case 27 -> 50;
               case 28 -> 55;
               case 29 -> 53;
               case 30 -> 25;
               case 31 -> 26;
               case 32 -> 15;
               case 33 -> 24;
               case 34 -> 6;
               case 35 -> 22;
               case 36 -> 7;
               case 37 -> 30;
               case 38 -> 17;
               case 39 -> 8;
               case 40 -> 31;
               case 41 -> 13;
               case 42 -> 11;
               case 43 -> 48;
               case 44 -> 2;
               case 45 -> 33;
               case 46 -> 44;
               case 47 -> 42;
               case 48 -> 52;
               case 49 -> 10;
               case 50 -> 21;
               case 51 -> 51;
               case 52 -> 0;
               case 53 -> 61;
               case 54 -> 39;
               case 55 -> 1;
               case 56 -> 4;
               case 57 -> 54;
               case 58 -> 47;
               case 59 -> 60;
               case 60 -> 59;
               case 61 -> 23;
               case 62 -> 19;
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
      b[0] = "{8_ C>p7No(<d4";
      b[1] = "\r\u0016!r\u007fW\u0006\u00190=\u0012W\u0006\u0004$";
      b[2] = "]HK\u000b9\u0000VGZDD\u0018E@S\r";
      b[3] = "\u0001\u001b\u0001\f:j\u001d\u0001\u0003P ~\r\u0002HA$v\u000b\u0007\u0012\f!r\u001e\u0005Hǚ";
      b[4] = "_\u0018!\u001aM\u0019v!=\u0000OEl5-\u0003\u0004Th=+\u0006^\u0019m9>\u0004\u0004Ǐ?";
      b[5] = ")$<0\u0000a5>>l\u001au%=u}\u001e}#8/0\u0013d/x.j\u001bx5x4|\u0018q%\"(0\"x'/>l?q5%:y\u0017";
      b[6] = "|\b3]OZ`\u00121\u0001UNp\u0011z\u0010R]vT7\u001cPBr\u00140]\\]t\u000f9\u0016S[=) \u0001TAt95\u0003IZa\u001f";
      b[7] = ">?r\u0019f/\u0017\u0006n\u0003ds\r\u0012~\u0000/b\t\u001ax\u0005u/\f\u001em\u0007/ǹ^";
      b[8] = "#\u0014P\u00134j(\u001bA\\Ud#\u0010E\u0006";
      b[9] = "-y'-N0xsb<?LPB\u0018\u0014{\n-y'-N0xsb<";
      b[10] = "\u001c\u0006(`T~\u001f@4]Xm\u001dA9\u001aH\u0004@\fl'Km\u0014A0 &=\u0004U=<Vo\u0018S2]C>\u0005\u0001&'@x\u0019<";
      b[11] = "BS:>\u0006<\u001f@1~h+~\u0007}o\u0001f\u000eUai\u000e\u0007GCio\tw\u0015_o`h";
      b[12] = "g\u001c\u0003dT^2\u0016Fu% \u001a\"4Nr/\u0014&4\u0014\u001f\u0005'\r\b.J\u000fb\u001c";
      b[13] = "-T\u0016?J|x^S.;ɽ\u0017\b\f0\u0006>pKV!\\";
      b[14] = "E:3Yh\u0000\u00100vH\u0019҈\u007ff)V$B\u0018%sG~:";
      b[15] = "|\u0002sMFO&O\u007fI>\u0005GIdYWH7\u001bx_X)~\rpY_Y,\u0011vV>";
      b[16] = "4_tWnIaU1F\u001f.VfC}H8GeC'%\u0012tN\u007f\u001dp\u00181_";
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
               var12 = b(583532351067156L, 0L);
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
               var23 = b(583532351067156L, 0L);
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
               var23 = b(583532351067156L, 0L);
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
         if (var8 != 229 && var8 != 'G' && var8 != 204 && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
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
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_061076" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
