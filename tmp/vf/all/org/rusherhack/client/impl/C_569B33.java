package org.rusherhack.client.impl;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.local.LocalAccess;

public final class C_569B33 implements Transferable {
   private static final long a = C_D10D50.a(-1174067028130080820L, 6000158616326949654L, MethodHandles.lookup().lookupClass()).a(278124944367544L);
   private static final Object[] b = new Object[10];
   private static final String[] c = new String[10];

   @Override
   public Object getTransferData(DataFlavor var1) {
      long var2 = a ^ 32330527199895L;
      DataFlavor var5 = var1;
      C_569B33 var6 = this;

      try {
         long var7 = 4568047930709466589L;
         long var10002 = 4568664054668444942L;
         if (DataFlavor.imageFlavor.equals(var5)) {
            long var8 = 4568761021075601954L;
            return var6.e;
         }
      } catch (class_151 var4) {
         long var10001 = 4567975842556897372L;
         throw a(var4);
      }

      throw new UnsupportedFlavorException(var1);
   }

   @Override
   public DataFlavor[] getTransferDataFlavors() {
      long var1 = a ^ 4376562392331L;
      int var10002 = 4 ^ 5;
      DataFlavor[] var10000 = new DataFlavor[4 ^ 5];
      int var3 = 1;
      var3 = 3 ^ 3;
      boolean var10004 = true;
      long var10003 = -5694544449464315327L;
      var10000[var3] = DataFlavor.imageFlavor;
      return var10000;
   }

   public C_569B33(BufferedImage var1) {
      this.e = var1;
   }

   @Override
   public boolean isDataFlavorSupported(DataFlavor var1) {
      long var2 = a ^ 29846529502219L;
      long var10000 = 142128513719886657L;
      long var10002 = 142744659092110226L;
      return DataFlavor.imageFlavor.equals(var1);
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 23;
               case 1 -> 21;
               case 2 -> 27;
               case 3 -> 36;
               case 4 -> 18;
               case 5 -> 9;
               case 6 -> 58;
               case 7 -> 14;
               case 8 -> 49;
               case 9 -> 29;
               case 10 -> 41;
               case 11 -> 37;
               case 12 -> 20;
               case 13 -> 16;
               case 14 -> 6;
               case 15 -> 50;
               case 16 -> 24;
               case 17 -> 45;
               case 18 -> 59;
               case 19 -> 51;
               case 20 -> 19;
               case 21 -> 10;
               case 22 -> 63;
               case 23 -> 60;
               case 24 -> 13;
               case 25 -> 28;
               case 26 -> 43;
               case 27 -> 31;
               case 28 -> 22;
               case 29 -> 4;
               case 30 -> 62;
               case 31 -> 57;
               case 32 -> 12;
               case 33 -> 47;
               case 34 -> 7;
               case 35 -> 54;
               case 36 -> 1;
               case 37 -> 26;
               case 38 -> 52;
               case 39 -> 48;
               case 40 -> 2;
               case 41 -> 30;
               case 42 -> 3;
               case 43 -> 53;
               case 44 -> 5;
               case 45 -> 56;
               case 46 -> 15;
               case 47 -> 46;
               case 48 -> 33;
               case 49 -> 17;
               case 50 -> 44;
               case 51 -> 35;
               case 52 -> 11;
               case 53 -> 42;
               case 54 -> 34;
               case 55 -> 38;
               case 56 -> 39;
               case 57 -> 55;
               case 58 -> 61;
               case 59 -> 32;
               case 60 -> 0;
               case 61 -> 25;
               case 62 -> 8;
               default -> 40;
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
      b[0] = "PLEl!.MY\u001din;[YAla<\\HA#K.NLuan9U_";
      b[1] = "-e3\u001b$i1\u007f1G>}!|zV:u'y \u001b?q2{zН";
      b[2] = "\u0001\u0019wV\u00102\u001c\f/^S2\f\u001d/uK5\r\u001dsRZ\u001a\u0006\u0019fR";
      b[3] = "]=K\"\u0002B]=\\~\u000eMGv\\`\u000eX@\u0007\u000e9^";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "v%\u0003#4o}*\u0012lUav!\u00166";
      b[6] = "9\u0005w\u001d.D0\u0006fs*[9\u0010k=/W.\u0018|s\"D!\u0011c\t+G0";
      b[7] = "T`>(qv\u0014**\u007f\u000fsmj|h2a\u0000=?k3\u001aWk9+tw\u0000(:*\u000f";
      b[8] = ".\u0014IG\u0017zn^]\u0010i{\u0017\u001dHE\u0012*&E\u0000\u000b\u000f";
      b[9] = "YY4\u00173'PZ%y;$MJ!\u0002V4JR+\u001c,=ICEBkm\u000bLu\u001c4aY#";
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
               var12 = b(388458591015824L, 0L);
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
               var23 = b(388458591015824L, 0L);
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
               var23 = b(388458591015824L, 0L);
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
         if (var8 != 207 && var8 != 198 && var8 != 242 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 't') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_569B33" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
