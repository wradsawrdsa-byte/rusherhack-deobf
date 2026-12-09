package org.rusherhack.core.event.subscribe;

import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.local.LocalAccess;
import sun.misc.Unsafe;

public final class MethodSubscriber$ModernLookupHandler extends MethodSubscriber$LookupHandler {
   private static final long a = 120182677796216L;
   private static final Map d = new HashMap(13);
   private static final Object[] e;
   private static final String[] f;

   @Override
   public Lookup lookup(Class<?> var1) {
      long var2 = a ^ 62496774671696L;
      Class<Unsafe> var10000 = Unsafe.class;
      Field var7 = Class.getDeclaredField(RenderContext.$("~-o\u0010d6k#o"));
      Object var10002 = null;
      int var10006 = 4 ^ 5;
      Field.setAccessible(true ^ true);
      Unsafe var8 = (Unsafe)Field.get(var7);
      Class<Lookup> var10003 = Lookup.class;
      Field var5 = Class.getDeclaredField(ItemUtils.$(";{\"z-z=y9c\""));
      Unsafe.staticFieldBase(var5);
      Lookup var10007 = (Lookup)Unsafe.getObject(var8, Unsafe.staticFieldOffset(var5));
      Object[] var10008 = a(var1);
      Method var10010 = d(-5175502650211583284L, var2);
      Object[] var10009 = var10008;
      Lookup var10 = var10007;
      Method var9 = var10010;

      try {
         return (Lookup)LocalAccess.invoke(var9, var10, var10009);
      } catch (InvocationTargetException var6) {
         throw var6.getTargetException();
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 38;
         case 2 -> 53;
         case 3 -> 2;
         case 4 -> 33;
         case 5 -> 20;
         case 6 -> 57;
         case 7 -> 34;
         case 8 -> 52;
         case 9 -> 58;
         case 10 -> 44;
         case 11 -> 10;
         case 12 -> 63;
         case 13 -> 15;
         case 14 -> 62;
         case 15 -> 5;
         case 16 -> 55;
         case 17 -> 56;
         case 18 -> 32;
         case 19 -> 59;
         case 20 -> 61;
         case 21 -> 25;
         case 22 -> 41;
         case 23 -> 29;
         case 24 -> 28;
         case 25 -> 27;
         case 26 -> 9;
         case 27 -> 16;
         case 28 -> 60;
         case 29 -> 51;
         case 30 -> 26;
         case 31 -> 42;
         case 32 -> 35;
         case 33 -> 24;
         case 34 -> 19;
         case 35 -> 37;
         case 36 -> 11;
         case 37 -> 1;
         case 38 -> 0;
         case 39 -> 6;
         case 40 -> 30;
         case 41 -> 48;
         case 42 -> 49;
         case 43 -> 43;
         case 44 -> 36;
         case 45 -> 31;
         case 46 -> 3;
         case 47 -> 40;
         case 48 -> 39;
         case 49 -> 12;
         case 50 -> 18;
         case 51 -> 4;
         case 52 -> 46;
         case 53 -> 47;
         case 54 -> 17;
         case 55 -> 50;
         case 56 -> 21;
         case 57 -> 8;
         case 58 -> 7;
         case 59 -> 23;
         case 60 -> 45;
         case 61 -> 14;
         case 62 -> 13;
         default -> 22;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      }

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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = f[var4];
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
            e[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(654027361635087L, 0L);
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
                  e[var4] = var19;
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
            var23 = b(654027361635087L, 0L);
         }
      }
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }
}
