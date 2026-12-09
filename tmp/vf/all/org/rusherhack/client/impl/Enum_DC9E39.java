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
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_DC9E39 {
   DOWN,
   BOBBLE,
   GLIDE;

   private static final long a = C_D10D50.a(2462148922913213351L, 1427340676144346918L, MethodHandles.lookup().lookupClass()).a(19539159101460L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 114692103885420L;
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
      String var5 = "Ñ\u001bG\u0099 gg\u009f\b|GÐÒ]Å\u0017¡\bÃA7Ü¯q,\u009d";
      int var7 = "Ñ\u001bG\u0099 gg\u009f\b|GÐÒ]Å\u0017¡\bÃA7Ü¯q,\u009d".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = 9055189311467073490L;
            String var17 = WindowViewHandlerBase.$(var16);
            int var23 = 3 ^ 3;
            int var10005 = 1;
            GLIDE = new Enum_DC9E39();
            String var18 = var0[1];
            long var24 = 9055193571989509880L;
            String var19 = WindowContentHandlerBase.$(var18);
            var10005 = 5 >> 2;
            DOWN = new Enum_DC9E39();
            String var20 = var0[2];
            long var25 = 9055189311467073490L;
            String var21 = WindowViewHandlerBase.$(var20);
            boolean var27 = true;
            BOBBLE = new Enum_DC9E39();
            long var12 = 9055422919882342742L;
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
               case 0 -> 2;
               case 1 -> 50;
               case 2 -> 15;
               case 3 -> 39;
               case 4 -> 35;
               case 5 -> 37;
               case 6 -> 24;
               case 7 -> 1;
               case 8 -> 27;
               case 9 -> 33;
               case 10 -> 52;
               case 11 -> 26;
               case 12 -> 57;
               case 13 -> 36;
               case 14 -> 18;
               case 15 -> 16;
               case 16 -> 41;
               case 17 -> 47;
               case 18 -> 13;
               case 19 -> 43;
               case 20 -> 53;
               case 21 -> 55;
               case 22 -> 58;
               case 23 -> 21;
               case 24 -> 40;
               case 25 -> 7;
               case 26 -> 54;
               case 27 -> 60;
               case 28 -> 3;
               case 29 -> 25;
               case 30 -> 23;
               case 31 -> 63;
               case 32 -> 48;
               case 33 -> 0;
               case 34 -> 51;
               case 35 -> 56;
               case 36 -> 28;
               case 37 -> 49;
               case 38 -> 42;
               case 39 -> 19;
               case 40 -> 62;
               case 41 -> 61;
               case 42 -> 29;
               case 43 -> 9;
               case 44 -> 5;
               case 45 -> 31;
               case 46 -> 12;
               case 47 -> 8;
               case 48 -> 46;
               case 49 -> 4;
               case 50 -> 17;
               case 51 -> 32;
               case 52 -> 38;
               case 53 -> 34;
               case 54 -> 6;
               case 55 -> 45;
               case 56 -> 11;
               case 57 -> 10;
               case 58 -> 59;
               case 59 -> 30;
               case 60 -> 14;
               case 61 -> 22;
               case 62 -> 20;
               default -> 44;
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
      b[0] = "\u0002o\u0000\u007f'#\u001eu\u0002#=7\u000evI29?\bs\u0013\u007f<;\u001dqIЁ";
      b[1] = "\u0010]\u0007\u000f{I\u001bR\u0016@\u0010K\u000fQ";
      b[2] = "~\u0001\u0003\u007f\u0019au\u000e\u00120tau\u0013\u0006";
      b[3] = "\u001b\u0005/\u001b\u0003!\u0010\n>T~9\u0003\r7\u001d";
      b[4] = "\u001b|GG\u001fr2E[]\u001d.(QK^V?,YM[\fr)]XYVЌ{";
      b[5] = "Eu2\u0017\u0003jlL.\r\u00016vX>\u000eJ'rP8\u000b\u0010jwT-\tJД%";
      b[6] = "\u00128\u0014cEg\u000e\"\u0016?_s\u001e!].[{\u0018$\u0007cVb\u0014d\u0006$\u0019e\u0014$\u0017\"@<*#\u001d)Xe+#\u0016:\u007fs\u0013.\u001f(EP\u001c9\u0016";
      b[7] = ":t\u001e7g\r&n\u001ck}\u00196mWzy\u00110h\r7t\b<(\fp;\u000f<h\u001dvbV\u0002o\u0017}z\u000f\u0016i\u0017mp\u0016!N\u0018wq\u00140t;xf\u001d";
      b[8] = "F\\o8\u0006zMS~wgtFXz-";
      b[9] = "'\"j\fc3!-36Ł^{)0\r6ox(k\tX";
      b[10] = ",\u0011\u0000\u001c8,*\u001eY&ȂAp\u001aZ\u001dmps\u001b\u0001\u0019";
      b[11] = "\u000bpZqwF\u000f+A>\u0018C[-Z#_S2pG0tCY2\\u{=\br\u0018-uL\b*I0\u0018\u0004\u000b4\u0018!c\u0000P/WN";
      b[12] = "W \u0018\u001f\u0019\u0018Q/A%h2}Z9h\"\u0015\u0007uG\u001eO\u0013\b,";
      b[13] = ";s,+\u001bKw{mo`\u001b\u0007&l,\u0003Zv&4}\u001e7='hp\rF=\u007f9m`";
      b[14] = "\u0006\\&h^_\u000bL q2\u0011;\u0006e1QPJ\u0006=`L=\u0001\u0007am_L\u0001_0p2";
      b[15] = "~1*a-\u001ex>s[Y7_M\u0002[vC{;t6pL\"";
      b[16] = "4\u001e\u0006jGD2\u0011_P0n\u000bhc0LLn\u0015\u000e6C\u0015";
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
               var12 = b(600597600215473L, 0L);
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
               var23 = b(600597600215473L, 0L);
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
               var23 = b(600597600215473L, 0L);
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
         if (var8 != 225 && var8 != 'G' && var8 != 207 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 205) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_DC9E39" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
