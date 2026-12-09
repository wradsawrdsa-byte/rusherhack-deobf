package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber$LegacyLookupHandler extends MethodSubscriber$LookupHandler {
   private static final long a = C_D10D50.a(5713081377249609756L, -2215880270715974802L, MethodHandles.lookup().lookupClass()).a(84354214173383L);
   private static final String b;
   private static final Object[] c = new Object[16];
   private static final String[] d = new String[16];

   @Override
   public Lookup lookup(Class<?> var1) {
      long var2 = a ^ 122022391346420L;
      Object[] var10000 = b();
      Method var8 = d(-5175836627371964188L, var2);
      Object[] var17 = var10000;
      Field var12 = null;

      try {
         var10000 = (Object[])LocalAccess.invoke(var8, var12, var17);
      } catch (InvocationTargetException var6) {
         throw var6.getTargetException();
      }

      var12 = a(var1);
      Method var10003 = d(-5175806241611100300L, var2);
      var17 = (Object[])var12;
      var12 = var10000;
      Method var10 = var10003;

      try {
         var10000 = (Lookup)LocalAccess.invoke(var10, var12, var17);
      } catch (InvocationTargetException var5) {
         throw var5.getTargetException();
      }

      Lookup var7 = var10000;
      long var19 = -5176020902943238280L;
      var12 = ContextAction.$(b);
      long var20 = -5176059693263415410L;
      Field var4;
      var12 = var4 = Lookup.class.getDeclaredField((String)var12);
      int var10005 = 3 & 5;
      int var10007 = 3 & 5;
      long var10006 = -5175969245849346928L;
      var4.setAccessible((boolean)var10005);
      boolean var21 = true;
      long var10004 = -5176170250107631516L;
      var12.setInt(var7, -1);
      return var7;
   }

   static {
      a();
      long var0 = a ^ 136087716559915L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(" \u001dâ?}¦;Æt<9\u007fQë(Ø".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
      }
   }

   private static void a() {
      c[0] = "Dq\u0003'ktO~\u0012h7}H|\u0010%16hy\u0010*!";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "$O\u0005[\u001fI8U\u0007\u0007\u0005](VL\u0016\u0001U.S\u0016[\fL\"\u0013\u0017\u001cCK\"S\u0006\u001a\u001a\u0012(R\f\u0001\bD?\u0013!\u001a\u0003H.E\u00164\u000eH\"R\f";
      c[4] = ".>x\u0013\u007f$%1i\\\u0002<66`\u0015";
      c[5] = "Z,D%'sQ#UjJsQ>A";
      c[6] = "7ZnL\tg<U\u007f\u0003hi7^{Y";
      c[7] = int.class;
      d[7] = "java/lang/Integer";
      c[8] = ".\u0019oR(6%\u0016~\u001do42\u0017rV(\u0017!\fq\\b\u0012%\u0016}_c)`4v\\m/4";
      c[9] = "H\\.\u0000fzCS?O!xTR3\u0004f[GI0\u000e,^CS<\r-e";
      c[10] = "S\u0012f\u000bA\u0000\tO~\b \b\u0005\u000eU\u001aK\u0003\u0001\bt\u001bn\u0006\u0005\u0016uw\u001bX\u0001N&\u001b\u001e[UC\u0019\u001eB]TJy\u0005\u001a\u0006h";
      c[11] = "\u000fdp~\u001dq\u0014<+B^|\u001aG,>%-\u000f74r\u0015-\u0003m-B\u0018)]az?GcWmJ{D ]{1\"O+\u000f\u0006";
      c[12] = "RX\u001e,-dI\u0000E\u0010niGsO{x\u007f@[Ntx\u0004@YFy{u\u000b\u0003\u001d\u0010,e\n\u0001Ykun\u0001S$";
      c[13] = "?o\u000eg^/cc\u0019<%;\u0005dJk\u0019(iaI?\u0014\u0017>`\u001c>\u001a{;cH3%";
      c[14] = "\u0003BO$/&XZ[bU\"X;\n>*?_\\Pc2<>\u0006H /9[]P4iC";
      c[15] = "\u001bZ\u001c}j(TVGxS*B]C:+N\u0018C^=)+C[J{S";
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
               var12 = b(435224180859432L, 0L);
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
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 214 && var8 != 202 && var8 != 's') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$LegacyLookupHandler" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static Object[] b() {
      return new Object[0];
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }
}
