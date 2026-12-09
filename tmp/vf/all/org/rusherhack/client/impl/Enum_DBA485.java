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
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_DBA485 {
   PACKET,
   MOTION,
   JUMP,
   DELAY;

   // $VF: synthetic field
   private static final Enum_DBA485[] ɓ;
   private static final long a = C_D10D50.a(3609141748881422006L, 706756437615625103L, MethodHandles.lookup().lookupClass()).a(207658843192522L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 76953067747122L;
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
      String var5 = "U\u0007\u007fÈ!Þó\u0086\b\u0091\u0087|\u0011ù\u0016\u0014z";
      int var7 = "U\u0007\u007fÈ!Þó\u0086\b\u0091\u0087|\u0011ù\u0016\u0014z".length();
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
                     long var31 = -939743333910091090L;
                     String var24 = Animation.$(var23);
                     int var32 = 2 & 5;
                     int var10005 = 1;
                     PACKET = new Enum_DBA485();
                     String var25 = var0[0];
                     long var33 = -939824255973195813L;
                     String var26 = StringUtils.$(var25);
                     var10005 = 3 & 5;
                     JUMP = new Enum_DBA485();
                     String var27 = var0[2];
                     long var34 = -939743333910091090L;
                     String var28 = Animation.$(var27);
                     boolean var37 = true;
                     MOTION = new Enum_DBA485();
                     String var29 = var0[1];
                     long var35 = -939824255973195813L;
                     String var30 = StringUtils.$(var29);
                     var37 = true;
                     DELAY = new Enum_DBA485();
                     long var15 = -939856577534776854L;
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

                  var5 = "\u008cð¨C^ÈÏ\u009a\b}9üç7©\u0010Å";
                  var7 = "\u008cð¨C^ÈÏ\u009a\b}9üç7©\u0010Å".length();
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
               case 0 -> 6;
               case 1 -> 32;
               case 2 -> 51;
               case 3 -> 53;
               case 4 -> 30;
               case 5 -> 21;
               case 6 -> 29;
               case 7 -> 18;
               case 8 -> 26;
               case 9 -> 7;
               case 10 -> 15;
               case 11 -> 46;
               case 12 -> 56;
               case 13 -> 5;
               case 14 -> 25;
               case 15 -> 61;
               case 16 -> 4;
               case 17 -> 23;
               case 18 -> 0;
               case 19 -> 2;
               case 20 -> 54;
               case 21 -> 22;
               case 22 -> 27;
               case 23 -> 43;
               case 24 -> 37;
               case 25 -> 9;
               case 26 -> 38;
               case 27 -> 17;
               case 28 -> 34;
               case 29 -> 41;
               case 30 -> 12;
               case 31 -> 36;
               case 32 -> 63;
               case 33 -> 59;
               case 34 -> 3;
               case 35 -> 1;
               case 36 -> 44;
               case 37 -> 33;
               case 38 -> 31;
               case 39 -> 42;
               case 40 -> 19;
               case 41 -> 14;
               case 42 -> 48;
               case 43 -> 11;
               case 44 -> 58;
               case 45 -> 10;
               case 46 -> 8;
               case 47 -> 55;
               case 48 -> 49;
               case 49 -> 50;
               case 50 -> 62;
               case 51 -> 57;
               case 52 -> 52;
               case 53 -> 40;
               case 54 -> 60;
               case 55 -> 24;
               case 56 -> 35;
               case 57 -> 13;
               case 58 -> 16;
               case 59 -> 20;
               case 60 -> 39;
               case 61 -> 28;
               case 62 -> 45;
               default -> 47;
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
      b[0] = "u~~\u000bgCid|W}Wyg7Fy_\u007fbm\u000b|[j`7Й";
      b[1] = "b}d\u00014\u0017iruN_\u0015}q";
      b[2] = "\u001f[yT\u0002p\u0014Th\u001bop\u0014I|";
      b[3] = "+\u00169\u0003T\u0007 \u0019(L)\u001f3\u001e!\u0005";
      b[4] = "v\u0019\u0015\bRC_ \t\u0012P\u001fE4\u0019\u0011\u001b\u000eA<\u001f\u0014ACD8\n\u0016\u001bё\u0016";
      b[5] = "s\u0002 i0zo\u0018\"5*n\u007f\u001bi$-}y^&)+b}\u0004.(,!]\u001e.*#{u\u001f)";
      b[6] = "JQ?d\u001ajch#~\u00186y|3}S'}t5x\tjxp zSѸ*";
      b[7] = "yE\u001dn\rNe_\u001f2\u0017Zu\\T#\u0010Is\u0019\u000f4\u0016We\u0019)4\rRxP/4\u0016We";
      b[8] = "5j\u0014\u0001X;>e\u0005N955n\u0001\u0014";
      b[9] = "\u000e\u0011\u0001\u001eV~\u0007\u0016L`ɠO[JI\u0007P0\tP\r\u0005";
      b[10] = "&w<8\u001a\\/pqFϋms,t!\u001c\u0012!60#w";
      b[11] = "VB\u001e\n4\u0007_ESt\u001cqc;+2Y_\u0007\b\u0012\u0019hV\u0000E";
      b[12] = "z\u000e\txa.y\u0019M?\u0013gAML1*{?\u0007\u00000#K{K@8#51\u0007A1\u0013";
      b[13] = "[?yIF&\u001d~8Gw6f>x\tN*\u0018t4\bG\u001a\\8t\u0000Gd\u0016tu\tw";
      b[14] = "_\u001efx*nV\u0019+\u0006\u000b\u0012roE\u0006.gDXy7'`\t";
      b[15] = "\u0019\u0005!L}\"\u0012F22mt\rC3u}\u001dS\u0007\"]br\f[`H\u0013'U\u000eg\u0002mm\u0019\u000fn2c&\u0016@0\rhe\u0005>";
      b[16] = "\u0012yCUue\u001b~\u000e+@\u001d0\u0002|w\u0018=C3OF)4D~";
      b[17] = "fL\u0004pHGoKI\u000eg+J,vg\u001d\u0004q\u0019Gn\u001aI";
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
               var12 = b(593609845852660L, 0L);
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
               var23 = b(593609845852660L, 0L);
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
               var23 = b(593609845852660L, 0L);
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
         if (var8 != 230 && var8 != 'a' && var8 != 221 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_DBA485" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
