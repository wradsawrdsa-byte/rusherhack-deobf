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
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_D2DF4B {
   PARTICLE,
   SOUND,
   NORMAL;

   private static final long a = C_D10D50.a(3301505748544623488L, -7273936932502746925L, MethodHandles.lookup().lookupClass()).a(48612220988459L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 89960809689770L;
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
      String var5 = "\u007fa8\u000e#\u0085t9¦¨¼þ\u0013s\u0093ä\b^èMEé\u009d\u000b_\bç6iñ8\u0091\u001aÏ";
      int var7 = "\u007fa8\u000e#\u0085t9¦¨¼þ\u0013s\u0093ä\b^èMEé\u009d\u000b_\bç6iñ8\u0091\u001aÏ".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = 216987368608488596L;
            String var17 = PlayerMessage.$(var16);
            int var23 = 3 ^ 3;
            int var10005 = 1;
            NORMAL = new Enum_D2DF4B();
            String var18 = var0[0];
            long var24 = 217646770032457703L;
            String var19 = MathUtils.$(var18);
            var10005 = 3 >> 1;
            PARTICLE = new Enum_D2DF4B();
            String var20 = var0[2];
            long var25 = 216987368608488596L;
            String var21 = PlayerMessage.$(var20);
            boolean var27 = true;
            SOUND = new Enum_D2DF4B();
            long var12 = 217276951799211699L;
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
               case 0 -> 60;
               case 1 -> 32;
               case 2 -> 12;
               case 3 -> 10;
               case 4 -> 8;
               case 5 -> 6;
               case 6 -> 4;
               case 7 -> 11;
               case 8 -> 34;
               case 9 -> 38;
               case 10 -> 15;
               case 11 -> 0;
               case 12 -> 3;
               case 13 -> 41;
               case 14 -> 23;
               case 15 -> 30;
               case 16 -> 37;
               case 17 -> 55;
               case 18 -> 47;
               case 19 -> 13;
               case 20 -> 17;
               case 21 -> 14;
               case 22 -> 5;
               case 23 -> 29;
               case 24 -> 62;
               case 25 -> 59;
               case 26 -> 63;
               case 27 -> 57;
               case 28 -> 9;
               case 29 -> 21;
               case 30 -> 61;
               case 31 -> 35;
               case 32 -> 50;
               case 33 -> 43;
               case 34 -> 7;
               case 35 -> 33;
               case 36 -> 45;
               case 37 -> 28;
               case 38 -> 25;
               case 39 -> 16;
               case 40 -> 18;
               case 41 -> 27;
               case 42 -> 46;
               case 43 -> 48;
               case 44 -> 31;
               case 45 -> 40;
               case 46 -> 24;
               case 47 -> 26;
               case 48 -> 1;
               case 49 -> 49;
               case 50 -> 51;
               case 51 -> 53;
               case 52 -> 58;
               case 53 -> 42;
               case 54 -> 39;
               case 55 -> 22;
               case 56 -> 56;
               case 57 -> 2;
               case 58 -> 54;
               case 59 -> 19;
               case 60 -> 36;
               case 61 -> 20;
               case 62 -> 44;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "\u00143:\u0018>I\b)8D$]\u0018*sU U\u001e/)\u0018%Q\u000b-sO";
      b[1] = "`|}YK|IEaCI SQq@\u00021WYwEX|R]bG\u0002+\u0000";
      b[2] = "5k\u0004W\u001b3)q\u0006\u000b\u0001'9rM\u001a\u0005/?w\u0017W\b637\u0016\r\u0000*)7\f\u001b\u0003#9m\u0010W9*;`\u0006\u000b$#)j\u0002\u001e\f";
      b[3] = "\u0005\u0017\u0014s\u0007\u0017\u000e\u0018\u0005<z\u000f\u001d\u001f\fu";
      b[4] = "-4b\n-s1.`V7g!-+G0t'hpP6j1hHE+n\u00172lH,";
      b[5] = "d/*\u0006\"@M\u00166\u001c \u001cW\u0002&\u001fk\rS\n \u001a1@V\u000e5\u0018k\u0017\u0004";
      b[6] = "1d\u001cn\u0007w:k\r!lu.h";
      b[7] = "v\u001d(NH\u0011}\u00129\u0001%\u0011}\u000f-";
      b[8] = "BFhMdOIIy\u0002\u0005ABB}X";
      b[9] = "2*qT\u001bLics%ҩ2hhu]TM&2tK";
      b[10] = "\"LI(\u001e0y\u0005KY(\t\u001eq<\u001dn(<\b\u0004)\u0010su\n";
      b[11] = "o]qD@i4\u0014s5Ħ\u00175\u001fuM\u000fh{Et[0";
      b[12] = "j\r3FLv=\u0007qS<l?\u0003<Y{|VZ+\u000b\u0001ql[.ZZ\u0012l\u0003;H\u0003\",\u0007;\u000f<.<\u00153DXy6W&4";
      b[13] = "\u001cq\u000eg\u001b\u0011G8\f\u00163& Us]/\"zoJ*\u001a\u001f\u00044\u0003(";
      b[14] = "A\u001e\\^\u000b|\u001aW^/ Ez ,/\u001dz\u001b\u0017\u0010QF3\u0019";
      b[15] = "774IV o/{@57\u000esmCI$>3iC\u000e\u001b4-sE\n+t)s\u00025";
      b[16] = "QG,\u00069 \u0011G#\u0001Clk\u0000*\u0016?\u007f[@.\u0016x@Q^4\u0010|p\u0011Z4WC";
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
               var12 = b(590861675800359L, 0L);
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
               var23 = b(590861675800359L, 0L);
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
               var23 = b(590861675800359L, 0L);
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
         if (var8 != 'd' && var8 != 231 && var8 != 213 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_D2DF4B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
