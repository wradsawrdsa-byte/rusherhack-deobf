package org.rusherhack.client.api.setting;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public enum ColorSetting$RainbowMode {
   RAINBOW,
   DEFAULT,
   GRADIENT;

   private static final long a = C_D10D50.a(-149913537846557909L, 4549357267329566173L, MethodHandles.lookup().lookupClass()).a(250565606636597L);
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 52622511335196L;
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
      String var5 = "B,» \rÔ\u009fR\u0010\u0002»kÀ?\u000faÿ^Ö\\:v!D\u001a\bõcÇEV;Pu";
      int var7 = "B,» \rÔ\u009fR\u0010\u0002»kÀ?\u000faÿ^Ö\\:v!D\u001a\bõcÇEV;Pu".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = 8105649786660018102L;
            String var17 = DispatchException.$(var16);
            int var23 = 3 >> 2;
            int var10005 = 1;
            DEFAULT = new ColorSetting$RainbowMode();
            String var18 = var0[2];
            long var24 = 8105649786660018102L;
            String var19 = DispatchException.$(var18);
            var10005 = 3 & 5;
            RAINBOW = new ColorSetting$RainbowMode();
            String var20 = var0[1];
            long var25 = 8105649786660018102L;
            String var21 = DispatchException.$(var20);
            boolean var27 = true;
            GRADIENT = new ColorSetting$RainbowMode();
            long var12 = 8105402764575441813L;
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
               case 0 -> 27;
               case 1 -> 15;
               case 2 -> 23;
               case 3 -> 32;
               case 4 -> 6;
               case 5 -> 7;
               case 6 -> 49;
               case 7 -> 13;
               case 8 -> 11;
               case 9 -> 51;
               case 10 -> 58;
               case 11 -> 3;
               case 12 -> 28;
               case 13 -> 8;
               case 14 -> 41;
               case 15 -> 19;
               case 16 -> 48;
               case 17 -> 54;
               case 18 -> 46;
               case 19 -> 9;
               case 20 -> 38;
               case 21 -> 22;
               case 22 -> 39;
               case 23 -> 59;
               case 24 -> 26;
               case 25 -> 29;
               case 26 -> 21;
               case 27 -> 17;
               case 28 -> 16;
               case 29 -> 20;
               case 30 -> 56;
               case 31 -> 42;
               case 32 -> 18;
               case 33 -> 24;
               case 34 -> 50;
               case 35 -> 35;
               case 36 -> 55;
               case 37 -> 4;
               case 38 -> 14;
               case 39 -> 31;
               case 40 -> 10;
               case 41 -> 40;
               case 42 -> 5;
               case 43 -> 63;
               case 44 -> 2;
               case 45 -> 53;
               case 46 -> 25;
               case 47 -> 33;
               case 48 -> 37;
               case 49 -> 52;
               case 50 -> 0;
               case 51 -> 1;
               case 52 -> 36;
               case 53 -> 61;
               case 54 -> 34;
               case 55 -> 47;
               case 56 -> 62;
               case 57 -> 30;
               case 58 -> 60;
               case 59 -> 45;
               case 60 -> 44;
               case 61 -> 12;
               case 62 -> 43;
               default -> 57;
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
      b[0] = "\t\u001by\u0004[T\u0015\u0001{XA@\u0005\u00020IEH\u0003\u0007j\u0004HQ\u000fGmO]U\u000f\u0007y\u0004jN\n\u0006lyLU\u0012\u0000pM\rs\u0007\u0000pHFV+\u0006zO";
      b[1] = "f%\u0001\u0007.[O\u001c\u001d\u001d,\u0007U\b\r\u001eg\u0016Q\u0000\u000b\u001b=[\\\u0019\u0007[:\u0010I\u001d\u0007\u001b.[~\u0006\u0002\u001a;&X\u001d\u001a\u001c'\u0012\u0019;\u000f\u001c'\u0017R\u001e#\u001a-\u0010\u0006";
      b[2] = "bA*\u0012pF~[(NjRnXc_mAh\u001d.So^l])\u0012gKnV=Hk\\c@cxk@}R9_jvuP(LvZb]";
      b[3] = "F1\n|z`M>\u001b3\u0007x^9\u0012z";
      b[4] = "`HJCq>kG[\f\u001a<\u007fD";
      b[5] = "9?Hq^T20Y>3T2-M";
      b[6] = "\u0012>N\u001c/i;\u0007R\u0006-5!\u0013B\u0005f$%\u001bD\u0000<i(\u0002H@;\"=\u0006H\u0000/i\n\u001dM\u0001:\u0014,\u0006U\u0007& m @\u0007&%&\u0005l\u0001,\"r";
      b[7] = "\u000ezgl8I\u0005uv#YG\u000e~ry";
      b[8] = "\u007f!A?7/p6\u0010\u0005E\u0016[\u0006>HL\u0010\u0012'\u0014;0qq(\u0003j";
      b[9] = "J\u000fk%d>E\u0018:\u001f˻]\u001b\u001c<{e&\u001fTh{Y";
      b[10] = "U\u0014BQJ\u000eZ\u0003\u0013k; v6!/+mU\u0014BQJ\u000eZ\u0003\u0013";
      b[11] = "aLb#Q\u000en[3\u0019Ӈm0_5}P\u00164\u0017a}";
      b[12] = "8)&`U%=gl7<7j|`6{'\u0003#|7N4`vm:YI9xg&R(='s&<r2#&2Pw|iq[";
      b[13] = "iUj\u001cZ\u0002:\\-\u001b3\u0010SW4\u0002NR2Sk\u0016N<i\r.\u0005]]mR:\u00053";
      b[14] = "\u000e\u007fePUh\u0001h4j2B\"R\u0011-7\u000b\u000e\u007fePUh\u0001h4";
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
               var12 = b(559571044247518L, 0L);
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
               var23 = b(559571044247518L, 0L);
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
               var23 = b(559571044247518L, 0L);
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
         if (var8 != 'n' && var8 != 163 && var8 != 'P' && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting$RainbowMode" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
