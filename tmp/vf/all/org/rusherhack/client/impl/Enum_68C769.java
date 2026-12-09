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
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_68C769 {
   ALL,
   BLACKLIST,
   WHITELIST;

   // $VF: synthetic field
   private static final Enum_68C769[] ɧ;
   private static final long a = C_D10D50.a(6542401887626205304L, -1570797210663088138L, MethodHandles.lookup().lookupClass()).a(247269747691861L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 1787818801652L;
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
      String var5 = "i,é\u001aÊ/\u0096(±ý\u0001ôJ\u0015ì~\u0010/\u0080ýÚbRD¾Ã`Ü¸Ä\u0085\u0092]\b@î9\u001f¥$ç\u008e";
      int var7 = "i,é\u001aÊ/\u0096(±ý\u0001ôJ\u0015ì~\u0010/\u0080ýÚbRD¾Ã`Ü¸Ä\u0085\u0092]\b@î9\u001f¥$ç\u008e".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = -2502069731389494627L;
            String var17 = InputBuilder.$(var16);
            int var23 = 3 ^ 3;
            int var10005 = 1;
            ALL = new Enum_68C769();
            String var18 = var0[1];
            long var24 = -2503592209761241400L;
            String var19 = MathUtils.$(var18);
            var10005 = 4 ^ 5;
            WHITELIST = new Enum_68C769();
            String var20 = var0[0];
            long var25 = -2502069731389494627L;
            String var21 = InputBuilder.$(var20);
            boolean var27 = true;
            BLACKLIST = new Enum_68C769();
            long var12 = -2501772393713850360L;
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
               case 0 -> 57;
               case 1 -> 27;
               case 2 -> 44;
               case 3 -> 16;
               case 4 -> 59;
               case 5 -> 23;
               case 6 -> 2;
               case 7 -> 33;
               case 8 -> 45;
               case 9 -> 41;
               case 10 -> 56;
               case 11 -> 20;
               case 12 -> 39;
               case 13 -> 4;
               case 14 -> 54;
               case 15 -> 42;
               case 16 -> 58;
               case 17 -> 30;
               case 18 -> 47;
               case 19 -> 31;
               case 20 -> 62;
               case 21 -> 35;
               case 22 -> 25;
               case 23 -> 10;
               case 24 -> 29;
               case 25 -> 26;
               case 26 -> 7;
               case 27 -> 36;
               case 28 -> 51;
               case 29 -> 3;
               case 30 -> 22;
               case 31 -> 55;
               case 32 -> 53;
               case 33 -> 1;
               case 34 -> 43;
               case 35 -> 11;
               case 36 -> 19;
               case 37 -> 14;
               case 38 -> 12;
               case 39 -> 63;
               case 40 -> 8;
               case 41 -> 5;
               case 42 -> 9;
               case 43 -> 61;
               case 44 -> 28;
               case 45 -> 46;
               case 46 -> 18;
               case 47 -> 6;
               case 48 -> 32;
               case 49 -> 48;
               case 50 -> 38;
               case 51 -> 24;
               case 52 -> 50;
               case 53 -> 40;
               case 54 -> 34;
               case 55 -> 0;
               case 56 -> 52;
               case 57 -> 49;
               case 58 -> 37;
               case 59 -> 17;
               case 60 -> 15;
               case 61 -> 13;
               case 62 -> 60;
               default -> 21;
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
      b[0] = ".\u0005q\u000fju%\n`@\u0001w1\t";
      b[1] = "S\u001a','!X\u00156cJ!X\b\"";
      b[2] = "bcmp\"[il|?_Czkuv";
      b[3] = "kN#)#~wT!u9jgWjd=baR0)8ftPj×";
      b[4] = "\u001f2<\u0003f 6\u000b \u0019d|,\u001f0\u001a/m(\u00176\u001fu -\u0013#\u001d/Þ\u007f";
      b[5] = "',U\u0006\u0002\u0014\u000e\u0015I\u001c\u0000H\u0014\u0001Y\u001fKY\u0010\t_\u001a\u0011\u0014\u0015\rJ\u0018KêG";
      b[6] = ";\u0017\u0010E\u001a\u000b'\r\u0012\u0019\u0000\u001f7\u000eY\b\u0004\u00171\u000b\u0003E\t\u000e=K\u0002\u001f\u0001\u0012'K>\u0005\u0018\u000b '\u0002\u0002\u0004\u001a1\u0017";
      b[7] = "Nu:V*\u001bRo8\n0\u000fBls\u001b7\u001cD)(\f1\u0002R)\u0010\u0019,\u0006ts4\u0014+";
      b[8] = "SjqPX?Xe`\u001f91SndE";
      b[9] = "c\u001a~v\u0012%$\u000f.-`ȺYL|2]di\u0010|0Y";
      b[10] = "\"g\u000fq\u001b<er_*i&\u00181\r5T}(m\r7PL";
      b[11] = "jObC\u0012\u0015-Z2\u0018`/\u0014l\u0017=$$\u000by\\D\n[mW,\u0003\u001f\u000b6";
      b[12] = "\u0003 >6}JD5nm\u000fs}\u000e\u00001e\u0004\u00048pvpT_";
      b[13] = "OX+W\t \u0011X{%\u001c%O\u0018'b\fLV\u001dr@\u000f<NX-%[4LX0G\u00063@[JA_-Y\u000e&\u001f_}+";
      b[14] = "\u0018UfMZ/\u0018\\!\u001a8=$\u0017gM\u0005kFJ`A\u0006\u0011\u001dVx\u0017Bs@Qt\u00148";
      b[15] = "pSf%8f7F6~JI\nx\u0004U\u000eW\u0011eX\" (wK(e5x,";
      b[16] = "E\")j'j\u0019/ k[-yj5gf{\u001b72ke\u0001@+*=!c\u001d,&>[";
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
               var12 = b(578659650913123L, 0L);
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
               var23 = b(578659650913123L, 0L);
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
               var23 = b(578659650913123L, 0L);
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
         if (var8 != 197 && var8 != 'm' && var8 != 'c' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_68C769" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
