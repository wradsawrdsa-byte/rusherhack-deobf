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
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public enum Enum_F37D84 {
   VANILLA,
   NCP,
   NEW_GRIM,
   GRIM;

   // $VF: synthetic field
   private static final Enum_F37D84[] ք;
   private static final long a = C_D10D50.a(-4055714311878945439L, 364972950291445943L, MethodHandles.lookup().lookupClass()).a(33041969584558L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 30025167663298L;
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
      String var5 = "îÏy\u0095ß~`A\bPL\u000f\u0000¸å\u0085>";
      int var7 = "îÏy\u0095ß~`A\bPL\u000f\u0000¸å\u0085>".length();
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
                     String var23 = var0[3];
                     long var31 = 4255913319436697185L;
                     String var24 = CommandProcessingSink.$(var23);
                     int var32 = 2 & 5;
                     int var10005 = 1;
                     NEW_GRIM = new Enum_F37D84();
                     String var25 = var0[2];
                     long var33 = 4258024611424758568L;
                     String var26 = StringCapture.$(var25);
                     var10005 = 3 >> 1;
                     GRIM = new Enum_F37D84();
                     String var27 = var0[1];
                     long var34 = 4255913319436697185L;
                     String var28 = CommandProcessingSink.$(var27);
                     boolean var37 = true;
                     NCP = new Enum_F37D84();
                     String var29 = var0[0];
                     long var35 = 4258024611424758568L;
                     String var30 = StringCapture.$(var29);
                     var37 = true;
                     VANILLA = new Enum_F37D84();
                     long var15 = 4257766459878148944L;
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

                  var5 = "A\u008bâÅR`å*\u0010îA´6î>º·\u0099\u001a\u00ad\u0084\u009224ñ";
                  var7 = "A\u008bâÅR`å*\u0010îA´6î>º·\u0099\u001a\u00ad\u0084\u009224ñ".length();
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
               case 0 -> 46;
               case 1 -> 24;
               case 2 -> 40;
               case 3 -> 35;
               case 4 -> 12;
               case 5 -> 37;
               case 6 -> 41;
               case 7 -> 27;
               case 8 -> 4;
               case 9 -> 25;
               case 10 -> 58;
               case 11 -> 15;
               case 12 -> 50;
               case 13 -> 2;
               case 14 -> 51;
               case 15 -> 62;
               case 16 -> 61;
               case 17 -> 33;
               case 18 -> 28;
               case 19 -> 5;
               case 20 -> 30;
               case 21 -> 56;
               case 22 -> 14;
               case 23 -> 20;
               case 24 -> 7;
               case 25 -> 42;
               case 26 -> 23;
               case 27 -> 55;
               case 28 -> 63;
               case 29 -> 48;
               case 30 -> 1;
               case 31 -> 44;
               case 32 -> 36;
               case 33 -> 10;
               case 34 -> 47;
               case 35 -> 59;
               case 36 -> 31;
               case 37 -> 6;
               case 38 -> 34;
               case 39 -> 54;
               case 40 -> 53;
               case 41 -> 18;
               case 42 -> 9;
               case 43 -> 43;
               case 44 -> 0;
               case 45 -> 26;
               case 46 -> 19;
               case 47 -> 21;
               case 48 -> 39;
               case 49 -> 3;
               case 50 -> 16;
               case 51 -> 29;
               case 52 -> 60;
               case 53 -> 13;
               case 54 -> 38;
               case 55 -> 45;
               case 56 -> 22;
               case 57 -> 57;
               case 58 -> 49;
               case 59 -> 32;
               case 60 -> 8;
               case 61 -> 52;
               case 62 -> 11;
               default -> 17;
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
      b[0] = "4izO_[(sx\u0013EO8p3\u0002AG>uiODC+w3˳";
      b[1] = "[mH8\u0004<PbYwo>Da";
      b[2] = "(\u0005:\u0014V3#\n+[;3#\u0017?";
      b[3] = "Iy;k\u000b:Bv*$v\"Qq#m";
      b[4] = "E\b#B{3l1?Xyov%/[2~r-)^h3w)<\\2ʏ%";
      b[5] = "u\u0006u*?\u0002i\u001cwv%\u0016y\u001f<g\"\u0005\u007fZqk \u001a{\u001av*,\u0005}\u0001\u007fa#\u00034'fv$\u0019}7st9\u0002h\u0011";
      b[6] = "}R\u0017\u0019EsaH\u0015E_gqK^TXtw\u000e\u0013XZksN\u0014\u0019Gt}C\u0015DDo|G^tXk\u007fA\u001eSgt}C\u0015DDo|G#^Ym";
      b[7] = "\u0002x1\u0002o\u0010+A-\u0018mL1U=\u001b&]5];\u001e|\u00100Y.\u001c&ʬb";
      b[8] = "F/~\r/sM oBN}F+k\u0018";
      b[9] = "\u000f+\u0011,5Q^bV\u0014וm\b3\u0002n2\r\t(\u0003z";
      b[10] = "$\b|v\b(uA;N:]X8A\n-\u0014$\b|v\b(uA;";
      b[11] = "\u0018qG\b<\bI8\u00000Я4\u001fiTJ;T\u001erU^P";
      b[12] = "#\rZs]*rD\u001dK~LX9#q@o!\u0010\u001f \t(";
      b[13] = "\tg\u000e\u0007q\u0005X.I?[rk\u0016MNd\u0001_*\u001c\u0007#";
      b[14] = "_Y4,+hN\u0006-\u00147pJ\u001c'S'\u0019\u0017\u0013#~%eQ\n3tI#\u0010\u0002,n4 C\u00187\u00148!PY(e)~Ia";
      b[15] = "pm#0\n`;7~%r2K1x\"\u0014d62+8\u000f\u001eq5%'\bcrf?<r";
      b[16] = "] lz`%\fi+BJT8\u0006Z\u0018M\\gkd;4u[:-|";
      b[17] = "f V\u0014\fQe(\u000e\u0015tCZq\tO\u0012\u0015'rZU\to`uTJ\u000e\u0012c&NQt";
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
               var12 = b(596204079664698L, 0L);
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
               var23 = b(596204079664698L, 0L);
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
               var23 = b(596204079664698L, 0L);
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
         if (var8 != 'G' && var8 != 'L' && var8 != 212 && var8 != 'H') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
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
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_F37D84" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
