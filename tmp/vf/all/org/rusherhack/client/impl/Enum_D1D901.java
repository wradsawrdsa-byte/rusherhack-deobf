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
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public enum Enum_D1D901 {
   CYLINDER,
   DIAMOND,
   BOX;

   // $VF: synthetic field
   private static final Enum_D1D901[] ö;
   private static final long a = C_D10D50.a(-2780392879392178284L, -8109256308449150853L, MethodHandles.lookup().lookupClass()).a(41749739097877L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 66906152401105L;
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
      String var5 = "Ãï\u0019\u0005´\u001cGnX;´\u009bTÇÖu\u0010vº\u0017Ôr\u0098wÏ\u009f®\u009eÈ°Üà\u008e\b)\u0012Ýæ\u0019\u0010ù¶";
      int var7 = "Ãï\u0019\u0005´\u001cGnX;´\u009bTÇÖu\u0010vº\u0017Ôr\u0098wÏ\u009f®\u009eÈ°Üà\u008e\b)\u0012Ýæ\u0019\u0010ù¶".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = 852680031715626821L;
            String var17 = CommandProcessingSink.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            BOX = new Enum_D1D901();
            String var18 = var0[0];
            long var24 = 851912138091470597L;
            String var19 = PlayerMessage.$(var18);
            var10005 = 2 ^ 3;
            CYLINDER = new Enum_D1D901();
            String var20 = var0[1];
            long var25 = 852680031715626821L;
            String var21 = CommandProcessingSink.$(var20);
            boolean var27 = true;
            DIAMOND = new Enum_D1D901();
            long var12 = 851858389923069099L;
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
               case 0 -> 56;
               case 1 -> 55;
               case 2 -> 1;
               case 3 -> 19;
               case 4 -> 45;
               case 5 -> 36;
               case 6 -> 23;
               case 7 -> 49;
               case 8 -> 38;
               case 9 -> 27;
               case 10 -> 22;
               case 11 -> 7;
               case 12 -> 48;
               case 13 -> 6;
               case 14 -> 61;
               case 15 -> 18;
               case 16 -> 10;
               case 17 -> 46;
               case 18 -> 60;
               case 19 -> 9;
               case 20 -> 31;
               case 21 -> 13;
               case 22 -> 54;
               case 23 -> 39;
               case 24 -> 33;
               case 25 -> 37;
               case 26 -> 34;
               case 27 -> 12;
               case 28 -> 15;
               case 29 -> 52;
               case 30 -> 3;
               case 31 -> 57;
               case 32 -> 51;
               case 33 -> 2;
               case 34 -> 17;
               case 35 -> 63;
               case 36 -> 32;
               case 37 -> 24;
               case 38 -> 4;
               case 39 -> 0;
               case 40 -> 40;
               case 41 -> 50;
               case 42 -> 62;
               case 43 -> 30;
               case 44 -> 47;
               case 45 -> 35;
               case 46 -> 29;
               case 47 -> 16;
               case 48 -> 58;
               case 49 -> 20;
               case 50 -> 25;
               case 51 -> 42;
               case 52 -> 44;
               case 53 -> 59;
               case 54 -> 21;
               case 55 -> 28;
               case 56 -> 5;
               case 57 -> 53;
               case 58 -> 8;
               case 59 -> 43;
               case 60 -> 41;
               case 61 -> 14;
               case 62 -> 11;
               default -> 26;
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
      b[0] = "m\u0004=;>&f\u000b,tU$r\b";
      b[1] = "\r\u0016[81\u0017\u0006\u0019Jw\\\u0017\u0006\u0004^";
      b[2] = "\u0002iS\u0001F^\tfBN;F\u001aaK\u0007";
      b[3] = "9[FrJS%AD.PG5B\u000f?TO3GUrYV?\u0007T(QJ%\u0007N>RC5]RrhJ7PD.uC%Z@;]";
      b[4] = "\t=2\u001cj.\u0015'0@p:\u0005${Qt2\u0003!!\u001cq6\u0016#{Ս";
      b[5] = "t\u0005\t\u00136\u0007]<\u0015\t4[G(\u0005\n\u007fJC \u0003\u000f%\u0007F$\u0016\r\u007fՖ\u0014";
      b[6] = "<\u0004_q1\t \u001e]-+\u001d0\u001d\u0016<,\u000e6X[0.\u00112\u0018\\q3\u000e<\u0015],0\u0015=\u0011\u0016\u001c,\u0011>\u0017V;\u0013\u000e<\u0015],0\u0015=\u0011k6-\u0017";
      b[7] = "\u0016'?y\u0016\u001d?\u001e#c\u0014A%\n3`_P!\u00025e\u0005\u001d$\u0006 g_Ռv";
      b[8] = "[%+o1|P*: Pr[!>z";
      b[9] = "+ZYF\f\\iL\u0016C<yVqdFG\u000e+\u0011\u000b\u0004QA.";
      b[10] = "In\u0013>\u0014I\u000bx\\;$Øs(\u0014nJL\u0011t@cJ";
      b[11] = "L\u0019\u001c>4PG\u0013\u0004\u00022_\u0018\u000e\u0010E\"6\rN\u0012zw\\\u0001\u0013A\u0002uR\u001b\u0014F=w\fF\u0002}2&W@\u000b\u001b9,O|";
      b[12] = "\u000b5rur1I#=pBЇ1su%,4S/!(,^";
      b[13] = "ZmL.ns\u0018{\u0003+^P!_4S\u0018P`,\n)d,\u000fn\u001cfa";
      b[14] = "\u0000nmf\u0015lBx\"c%HkQ\u0011\u001aiN`\u0015j'\u00189\nz(1W<";
      b[15] = "v I,\u0005'%s\n2|;L(\u0016(\u001b,s*Hu\r\u0017uu\u0015(G(w+H>|";
      b[16] = "\u0019\u001b/\u00126wI[3Y\n)%X'Dm>\u001aZy\u0019{\u0005\u001c\u0005$D1:\u001e[yR\n";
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
               var12 = b(605169465842987L, 0L);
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
               var23 = b(605169465842987L, 0L);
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
               var23 = b(605169465842987L, 0L);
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
         if (var8 != 'P' && var8 != 217 && var8 != 163 && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 170) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_D1D901" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
