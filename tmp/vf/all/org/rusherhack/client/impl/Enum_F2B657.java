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
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public enum Enum_F2B657 {
   DOWN,
   STUTTER,
   UP,
   REVERSE,
   CUSTOM,
   OFF;

   // $VF: synthetic field
   private static final Enum_F2B657[] Ҁ;
   private static final long a = C_D10D50.a(-5874020833710344195L, -9004870161326034832L, MethodHandles.lookup().lookupClass()).a(214064662773668L);
   private static final long b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 90646780642003L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)((int)(var14 << var7 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[6];
      int var11 = 0;
      String var10 = "\u009f¤-\"Dp¶Ã\b\u0097;\u0088\u0010õ\u00ad\u0000a\b²ìØìµÑÁ¨\bR\u0090\u0005\u0088\u0095|½Â";
      int var12 = "\u009f¤-\"Dp¶Ã\b\u0097;\u0088\u0010õ\u00ad\u0000a\b²ìØìµÑÁ¨\bR\u0090\u0005\u0088\u0095|½Â".length();
      char var9 = '\b';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var10.substring(++var17, var17 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var27;
                  if ((var17 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -6480830797239959788L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     b = var31;
                     String var32 = var5[2];
                     long var45 = -829140572302782729L;
                     String var33 = Animation.$(var32);
                     int var46 = 3 ^ 3;
                     int var10005 = 1;
                     CUSTOM = new Enum_F2B657();
                     String var34 = var5[1];
                     long var47 = -830484031599127725L;
                     String var35 = Timer.$(var34);
                     var10005 = 2 ^ 3;
                     REVERSE = new Enum_F2B657();
                     String var36 = var5[0];
                     long var48 = -829140572302782729L;
                     String var37 = Animation.$(var36);
                     boolean var53 = true;
                     DOWN = new Enum_F2B657();
                     String var38 = var5[3];
                     long var49 = -830484031599127725L;
                     String var39 = Timer.$(var38);
                     var53 = true;
                     UP = new Enum_F2B657();
                     String var40 = var5[4];
                     long var50 = -829140572302782729L;
                     String var41 = Animation.$(var40);
                     var53 = true;
                     STUTTER = new Enum_F2B657();
                     String var42 = var5[5];
                     long var51 = -830484031599127725L;
                     String var43 = Timer.$(var42);
                     var53 = true;
                     OFF = new Enum_F2B657();
                     long var21 = -828873953062269341L;
                     return;
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var5[var11++] = var27;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label37;
                  }

                  var10 = "Jx«¢\u001cÑs¼\b\u0088«ê©\u0017AÈ°";
                  var12 = "Jx«¢\u001cÑs¼\b\u0088«ê©\u0017AÈ°".length();
                  var9 = '\b';
                  var17 = -1;
            }

            var18 = var10.substring(++var17, var17 + var9);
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
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 43;
               case 2 -> 38;
               case 3 -> 36;
               case 4 -> 46;
               case 5 -> 22;
               case 6 -> 44;
               case 7 -> 19;
               case 8 -> 42;
               case 9 -> 16;
               case 10 -> 32;
               case 11 -> 56;
               case 12 -> 39;
               case 13 -> 47;
               case 14 -> 29;
               case 15 -> 33;
               case 16 -> 10;
               case 17 -> 51;
               case 18 -> 7;
               case 19 -> 18;
               case 20 -> 60;
               case 21 -> 6;
               case 22 -> 23;
               case 23 -> 31;
               case 24 -> 57;
               case 25 -> 59;
               case 26 -> 34;
               case 27 -> 63;
               case 28 -> 58;
               case 29 -> 0;
               case 30 -> 11;
               case 31 -> 5;
               case 32 -> 61;
               case 33 -> 55;
               case 34 -> 2;
               case 35 -> 12;
               case 36 -> 40;
               case 37 -> 17;
               case 38 -> 24;
               case 39 -> 9;
               case 40 -> 25;
               case 41 -> 45;
               case 42 -> 41;
               case 43 -> 30;
               case 44 -> 53;
               case 45 -> 26;
               case 46 -> 28;
               case 47 -> 50;
               case 48 -> 35;
               case 49 -> 14;
               case 50 -> 48;
               case 51 -> 21;
               case 52 -> 20;
               case 53 -> 15;
               case 54 -> 62;
               case 55 -> 27;
               case 56 -> 1;
               case 57 -> 13;
               case 58 -> 37;
               case 59 -> 54;
               case 60 -> 49;
               case 61 -> 4;
               case 62 -> 3;
               default -> 52;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "\r@7qL`\u0011Z5-Vt\u0001Y~<R|\u0007\\$qWx\u0012^~ɩ";
      c[1] = "mkDl\u000fdDRXv\r8^FHuF)ZNNp\u001cd_J[rFɼ\r";
      c[2] = "#\u000euO]\u0015?\u0014w\u0013G\u0001/\u0017<\u0002@\u0012)Rs\u000fF\r-\b{\u000eAN\r\u0012{\fN\u0014%\u0013|";
      c[3] = "\\8jNu\u0012W7{\u0001\b\nD0rH";
      c[4] = "b&y\u0005p~~<{Yjjn?0Hmyhzk_kg~zJBon\u007f";
      c[5] = "\r\u000f\\l\t\u0017\u0006\u0000M#b\u0015\u0012\u0003";
      c[6] = "|?Je[Dw0[*6Dw-O";
      c[7] = "q\u0004Ht\u00121X=Tn\u0010mB)Dm[|F!Bh\u00011C%Wj[ȩ\u0011";
      c[8] = "\u007f'r<\u0001vt(cs`x\u007f#g)";
      c[9] = "]hG\u000f(\u0005UhJ0ΦtY \u0010Z3K\rs\u001dKZ";
      c[10] = "`~L<9^h~A\u0003\u0010s\u0004[-N\u0011/`~L<9^h~A";
      c[11] = "sPj\b^W{Pg7g{\u0011u\u0010r,\u001f3\u0014hE]\u00173\u0019";
      c[12] = "\u0003\u0005&^!3H\u00068EAz:X)]8'A[.\u0000zV\u0000\u0002.C0-\u0003\u0005s\u0001A";
      c[13] = "\u0005$[\u0015\f?U%K\f6=W%X\u0011q->}\u0014FF)E0K\u0019GC\u0004!B\u0005G8\u0007&\u001fG6x[?LFJ(Z/U|";
      c[14] = "P\b7\u000e~cX\b:1҄\u0012T@`[e-\u0000\u0013mJ";
      c[15] = "S;J\"\u0014)[;G\u001d*\u001f5\u0004w$\u001feU0\u0006,\u001fh";
      c[16] = "<\u001cJ9mh4\u001cG\u0006BA\u0005\\\u000e; ktT\u000e6";
      c[17] = "?jL\u0011#\b7jA.\u00167H\u0013HWlFtb@Wa";
      c[18] = "\"xnZln*xceDREL\t>S\u001f\"xnZln*xc";
      c[19] = "5P\f,[cw\u001f\fq2>\u000e[\u0016)KcuX\u0011t\t\u00124\u0001\u00117Ci7\u0006Lu2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(617817445575489L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(617817445575489L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(617817445575489L, 0L);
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
         if (var8 != 209 && var8 != 'M' && var8 != 'V' && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_F2B657" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
