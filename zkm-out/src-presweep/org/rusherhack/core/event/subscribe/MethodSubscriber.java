package org.rusherhack.core.event.subscribe;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;
import org.rusherhack.client.impl.db;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber extends SubscriberBase {
   private static MethodSubscriber$LookupHandler ListHudElement$ListItem$4;
   private final Consumer<Object> Օ;
   private static final long a = 81350456907543L;
   private static final Object[] f;
   private static final String[] g;

   @Override
   public void invoke(Event var1) {
      Event var2 = var1;
      Consumer.accept(var2);
   }

   static {
      try {
         ListHudElement$ListItem$4 = new MethodSubscriber$ModernLookupHandler();
      } catch (Exception var0) {
         ListHudElement$ListItem$4 = new MethodSubscriber$LegacyLookupHandler();
      }
   }

   public MethodSubscriber(Object var1, Subscribe var2, Method var3) {
      long var4 = a ^ 34139845212090L;
      Setting[] var6 = SubscriberBase.ҭ();
      Subscribe var20 = var2;
      MethodSubscriber var23 = this;
      this(var1, var20);
      Object var8 = var1;
      Class var7;
      Class var21 = var1 instanceof Class ? (var7 = (Class)var8) : var1.getClass();
      boolean var25 = Modifier.isStatic(Method.getModifiers());
      Lookup var26 = MethodSubscriber$LookupHandler.lookup(var21);
      Class[] var10004 = Method.getParameterTypes();
      int var10005 = 3 ^ 3;
      boolean var10007 = true;
      Object[] var10003 = a(var3, var10004[var10005]);
      Method var27 = h(-6870809164717677751L, var4);
      Object[] var45 = var10003;
      MethodHandle var30 = null;

      try {
         var10003 = (MethodType)LocalAccess.invoke(var27, var30, var45);
      } catch (InvocationTargetException var19) {
         throw var19.getTargetException();
      }

      MethodType var9 = var10003;
      if (var25) {
         Object[] var46 = a(var3, db.b(Method.getName(), var3, var9.parameterArray()), var9);
         Method var72 = h(-6870360986922514153L, var4);
         Object[] var10006 = var46;
         Class var47 = var21;
         var30 = var72;

         try {
            var30 = (MethodHandle)LocalAccess.invoke(var30, var47, var10006);
         } catch (InvocationTargetException var18) {
            throw var18.getTargetException();
         }
      } else {
         Object[] var48 = a(var3, db.b(Method.getName(), var3, var9.parameterArray()), var9);
         Method var73 = h(-6869651841705088972L, var4);
         Object[] var62 = var48;
         Class var49 = var21;
         var30 = var73;

         try {
            var30 = (MethodHandle)LocalAccess.invoke(var30, var49, var62);
         } catch (InvocationTargetException var17) {
            throw var17.getTargetException();
         }
      }

      MethodHandle var10 = var30;
      MethodType var36;
      if (var25) {
         Object[] var34 = a(Consumer.class);
         var30 = h(-6869460086421451433L, var4);
         Object[] var64 = var34;
         Object var51 = null;

         try {
            var36 = (MethodType)LocalAccess.invoke(var30, var51, var64);
         } catch (InvocationTargetException var16) {
            throw var16.getTargetException();
         }
      } else {
         Object[] var37 = a(Consumer.class, var21);
         var30 = h(-6870809164717677751L, var4);
         Object[] var66 = var37;
         Object var53 = null;

         try {
            var36 = (MethodType)LocalAccess.invoke(var30, var53, var66);
         } catch (InvocationTargetException var15) {
            throw var15.getTargetException();
         }
      }

      MethodType var24 = var36;
      String var54 = RusherhackImpl25.C_0121("4d6b%s");
      Object[] var74 = a(void.class, Object.class);
      Method var75 = h(-6870809164717677751L, var4);
      Object[] var81 = var74;
      Method var79 = null;

      try {
         var76 = LocalAccess.invoke(var75, var79, var81);
      } catch (InvocationTargetException var14) {
         throw var14.getTargetException();
      }

      Object[] var39 = a(var26, var54, var24, var76, var10, var9);
      var30 = h(-6869269555975282793L, var4);
      Object[] var68 = var39;
      MethodHandle var56 = null;

      try {
         var30 = LocalAccess.invoke(var30, var56, var68);
      } catch (InvocationTargetException var13) {
         throw var13.getTargetException();
      }

      var56 = c();
      Method var77 = h(-6869121145518568975L, var4);
      var68 = var56;
      var56 = var30;
      var30 = var77;

      try {
         var30 = (MethodHandle)LocalAccess.invoke(var30, var56, var68);
      } catch (InvocationTargetException var12) {
         throw var12.getTargetException();
      }

      MethodHandle var22 = var30;
      if (var25) {
         var56 = (Consumer)var22.invokeExact();
      } else {
         var68 = a(var1);
         var79 = h(-6871167528725367428L, var4);
         Object[] var78 = var68;
         MethodHandle var71 = var22;
         Method var60 = var79;

         try {
            var56 = (MethodHandle)LocalAccess.invoke(var60, var71, var78);
         } catch (InvocationTargetException var11) {
            throw var11.getTargetException();
         }

         var56 = (Consumer)var56.invokeExact();
      }

      var23.Օ = var56;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 38;
         case 2 -> 31;
         case 3 -> 7;
         case 4 -> 26;
         case 5 -> 25;
         case 6 -> 1;
         case 7 -> 52;
         case 8 -> 57;
         case 9 -> 3;
         case 10 -> 48;
         case 11 -> 24;
         case 12 -> 35;
         case 13 -> 17;
         case 14 -> 5;
         case 15 -> 51;
         case 16 -> 49;
         case 17 -> 53;
         case 18 -> 62;
         case 19 -> 29;
         case 20 -> 2;
         case 21 -> 18;
         case 22 -> 0;
         case 23 -> 42;
         case 24 -> 15;
         case 25 -> 32;
         case 26 -> 36;
         case 27 -> 19;
         case 28 -> 8;
         case 29 -> 39;
         case 30 -> 37;
         case 31 -> 16;
         case 32 -> 63;
         case 33 -> 60;
         case 34 -> 43;
         case 35 -> 20;
         case 36 -> 30;
         case 37 -> 46;
         case 38 -> 50;
         case 39 -> 21;
         case 40 -> 11;
         case 41 -> 40;
         case 42 -> 12;
         case 43 -> 47;
         case 44 -> 14;
         case 45 -> 54;
         case 46 -> 61;
         case 47 -> 4;
         case 48 -> 10;
         case 49 -> 6;
         case 50 -> 13;
         case 51 -> 33;
         case 52 -> 9;
         case 53 -> 41;
         case 54 -> 55;
         case 55 -> 23;
         case 56 -> 45;
         case 57 -> 56;
         case 58 -> 22;
         case 59 -> 44;
         case 60 -> 28;
         case 61 -> 58;
         case 62 -> 59;
         default -> 27;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1417911913232806L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = var19;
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
            var23 = f(1417911913232806L, 0L);
         }
      }
   }

   private static Object[] c() {
      return new Object[0];
   }

   private static Object[] a(Object var0, Object var1, Object var2) {
      return new Object[]{var0, var1, var2};
   }

   private static Object[] a(Object var0, Object var1) {
      return new Object[]{var0, var1};
   }

   private static Object[] a(Object var0, Object var1, Object var2, Object var3, Object var4, Object var5) {
      return new Object[]{var0, var1, var2, var3, var4, var5};
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }
}
