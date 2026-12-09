package org.rusherhack.client.api.ui.window;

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
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public enum WindowHandlerBase$WindowSide {
   BOTTOM,
   RIGHT,
   LEFT,
   TOP;

   private static final long a = C_D10D50.a(7150391625794213614L, -5308954953849447584L, MethodHandles.lookup().lookupClass()).a(175691069423181L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 112031574833967L;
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
      String var5 = "ùkF\u0017\\oyÊ\b±\u0007Ù\u0086K;ô¸";
      int var7 = "ùkF\u0017\\oyÊ\b±\u0007Ù\u0086K;ô¸".length();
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
                     long var31 = 8239760375952543133L;
                     String var24 = ItemUtils.$(var23);
                     int var32 = 3 ^ 3;
                     int var10005 = 1;
                     LEFT = new WindowHandlerBase$WindowSide();
                     String var25 = var0[1];
                     long var33 = 8239463997607712511L;
                     String var26 = Pair.$(var25);
                     var10005 = 2 ^ 3;
                     TOP = new WindowHandlerBase$WindowSide();
                     String var27 = var0[3];
                     long var34 = 8239760375952543133L;
                     String var28 = ItemUtils.$(var27);
                     boolean var37 = true;
                     RIGHT = new WindowHandlerBase$WindowSide();
                     String var29 = var0[2];
                     long var35 = 8239463997607712511L;
                     String var30 = Pair.$(var29);
                     var37 = true;
                     BOTTOM = new WindowHandlerBase$WindowSide();
                     long var15 = 8239495890538704319L;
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

                  var5 = "\u00ad`5úrä,-\blâ¯?¡Äöb";
                  var7 = "\u00ad`5úrä,-\blâ¯?¡Äöb".length();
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
               case 0 -> 9;
               case 1 -> 28;
               case 2 -> 5;
               case 3 -> 55;
               case 4 -> 31;
               case 5 -> 22;
               case 6 -> 57;
               case 7 -> 18;
               case 8 -> 54;
               case 9 -> 39;
               case 10 -> 0;
               case 11 -> 34;
               case 12 -> 49;
               case 13 -> 44;
               case 14 -> 50;
               case 15 -> 16;
               case 16 -> 8;
               case 17 -> 26;
               case 18 -> 24;
               case 19 -> 29;
               case 20 -> 35;
               case 21 -> 23;
               case 22 -> 42;
               case 23 -> 52;
               case 24 -> 6;
               case 25 -> 15;
               case 26 -> 51;
               case 27 -> 10;
               case 28 -> 32;
               case 29 -> 40;
               case 30 -> 30;
               case 31 -> 62;
               case 32 -> 58;
               case 33 -> 43;
               case 34 -> 2;
               case 35 -> 46;
               case 36 -> 61;
               case 37 -> 45;
               case 38 -> 14;
               case 39 -> 37;
               case 40 -> 11;
               case 41 -> 13;
               case 42 -> 19;
               case 43 -> 41;
               case 44 -> 63;
               case 45 -> 59;
               case 46 -> 53;
               case 47 -> 48;
               case 48 -> 60;
               case 49 -> 1;
               case 50 -> 47;
               case 51 -> 38;
               case 52 -> 56;
               case 53 -> 7;
               case 54 -> 20;
               case 55 -> 33;
               case 56 -> 3;
               case 57 -> 36;
               case 58 -> 27;
               case 59 -> 21;
               case 60 -> 12;
               case 61 -> 17;
               case 62 -> 25;
               default -> 4;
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
      b[0] = "C%7s#EH*&<HG\\)";
      b[1] = " \u000b4\nq\u0005+\u0004%E\u001c\u0005+\u00191";
      b[2] = "\u001c\u0019\u0019M'e\u0017\u0016\b\u0002Z}\u0004\u0011\u0001K";
      b[3] = "R\u0005H\t\u0013\u000fN\u001fJU\t\u001b^\u001c\u0001D\u000e\bXYZS\b\u0016NY\u007fF\b\b";
      b[4] = "y\u0011;\u001a=\re\u000b9F'\u0019u\brW#\u0011s\r(\u001a.\b\u007fM)]a\u000f\u007f\r8[8VA\n2P \u000f^\u00022P#\u001dd!=G*\\A\n2P \u000fE\n8Q";
      b[5] = "f\u001f0|uHO&,fw\u0014U2<e<\u0005Q::`fH\\#6 g\u000f\u0013$6`v\tJ}\bg|\u0002R$\u0017o|\u0002Q6-Ls\u0015Xw\bg|\u0002R$\fgv\u0003\u0006";
      b[6] = "A\u0002$\u00071\u007f]\u0018&[+kM\u001bmJ/cK\u001e7\u0007\"zG^6]*f]^\n]&g{\u0004*E0";
      b[7] = "X^\u001e\u0003&\rqg\u0002\u0019$Qks\u0012\u001ao@o{\u0014\u001f5\rbb\u0018_4J-e\u0018\u001f%Lt<&\u0018/Gle9\u0010/Gow\u00033 Pf6&\u0018/Gle\"\u0018%F8";
      b[8] = "\\\u0013nUY-W\u001c\u007f\u001a8#\\\u0017{@";
      b[9] = "j.\u0016#e\u000f?.\u0016/\u0003CPxOw3Q: T0eoi#\u0015\u007f=\u000518R)\u0003";
      b[10] = "\u001b$m\u0003E/Ay5\u001f9ԝ &q\u0015^$\u0019*h\u0016G_";
      b[11] = "l}\u0001G\u0012]6 Y[nw\u0016\f#an\u0016i!\u0019A\u001eL4y\u0005";
      b[12] = "w/h\"3l-r0>OV\u000bMV\u001f\n\u001cw/h\"3l-r0>";
      b[13] = "jo\u0013\u0011ut8kD)w%dtGngLpy\u0016F5,acI)0.89\u0014Ch5\u007fo*Cou8u\u0012\u0011k\"\u0000";
      b[14] = "\u000b\\~\u0004\u00192Y\u000f.\u000eua7Tp]Es]\fk\u001a\u0013M\u000e\u000f*UK'V\u0014m\u0003u";
      b[15] = "s\u0012v\n\u001c-)O.\u0016`\u0019\u0005bHp[c*Vh\u0000\u0001>rJ";
      b[16] = "\u001c|\u0016\fM\u0004F!N\u00101Щ'~\n\u001aV\u000f\u001er\u0013\u0019O";
      b[17] = "\u001f\u0004\u0001\u0016GnEYY\n;BcbcW\u0005|^F\u0013\rX$B";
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
               var12 = b(587553771259607L, 0L);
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
               var23 = b(587553771259607L, 0L);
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
               var23 = b(587553771259607L, 0L);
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
         if (var8 != 'x' && var8 != 211 && var8 != 237 && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 240) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowHandlerBase$WindowSide" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
