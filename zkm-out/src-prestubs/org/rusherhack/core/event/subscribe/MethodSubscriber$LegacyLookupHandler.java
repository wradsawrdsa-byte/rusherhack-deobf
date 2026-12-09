package org.rusherhack.core.event.subscribe;

import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber$LegacyLookupHandler extends MethodSubscriber$LookupHandler {
   private static final long a = 65298847157468L;
   private static final Object[] c;
   private static final String[] d;

   @Override
   public Lookup lookup(Class<?> var1) {
      long var2 = a ^ 122022391346420L;
      Class var7 = var1;
      Object[] var10000 = b();
      Method var9 = d(-5175836627371964188L, var2);
      Object[] var17 = var10000;
      Object var14 = null;

      try {
         var10000 = (Object[])LocalAccess.invoke(var9, var14, var17);
      } catch (InvocationTargetException var6) {
         throw var6.getTargetException();
      }

      var14 = a(var7);
      Method var10003 = d(-5175806241611100300L, var2);
      var17 = var14;
      var14 = var10000;
      Method var11 = var10003;

      try {
         var10000 = (Lookup)LocalAccess.invoke(var11, var14, var17);
      } catch (InvocationTargetException var5) {
         throw var5.getTargetException();
      }

      Lookup var8 = var10000;
      Class<Lookup> var13 = Lookup.class;
      Field var4 = Class.getDeclaredField(ContextAction.$("H\u001dE\u001e^\u0014M<F\u0015L\u0002"));
      int var10008 = 3 & 5;
      Field.setAccessible(true & true);
      boolean var10007 = true;
      Field.setInt(-1, (int)var4);
      return var8;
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 2;
         case 2 -> 48;
         case 3 -> 25;
         case 4 -> 22;
         case 5 -> 44;
         case 6 -> 50;
         case 7 -> 18;
         case 8 -> 34;
         case 9 -> 53;
         case 10 -> 0;
         case 11 -> 56;
         case 12 -> 32;
         case 13 -> 15;
         case 14 -> 1;
         case 15 -> 37;
         case 16 -> 49;
         case 17 -> 31;
         case 18 -> 28;
         case 19 -> 10;
         case 20 -> 4;
         case 21 -> 33;
         case 22 -> 9;
         case 23 -> 42;
         case 24 -> 39;
         case 25 -> 14;
         case 26 -> 11;
         case 27 -> 8;
         case 28 -> 24;
         case 29 -> 35;
         case 30 -> 63;
         case 31 -> 21;
         case 32 -> 17;
         case 33 -> 23;
         case 34 -> 29;
         case 35 -> 43;
         case 36 -> 60;
         case 37 -> 62;
         case 38 -> 26;
         case 39 -> 46;
         case 40 -> 38;
         case 41 -> 55;
         case 42 -> 19;
         case 43 -> 47;
         case 44 -> 52;
         case 45 -> 7;
         case 46 -> 59;
         case 47 -> 3;
         case 48 -> 36;
         case 49 -> 16;
         case 50 -> 45;
         case 51 -> 30;
         case 52 -> 13;
         case 53 -> 57;
         case 54 -> 51;
         case 55 -> 61;
         case 56 -> 54;
         case 57 -> 40;
         case 58 -> 6;
         case 59 -> 20;
         case 60 -> 58;
         case 61 -> 41;
         case 62 -> 27;
         default -> 5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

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
            var23 = b(435224180859432L, 0L);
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
            var23 = b(435224180859432L, 0L);
         }
      }
   }

   private static Object[] b() {
      return new Object[0];
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }
}
