package org.rusherhack.client.impl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import org.rusherhack.local.LocalAccess;

public final class C_DAD157 extends URLConnection {
   private static final long a = C_D10D50.a(-3221114076690345129L, -6973987554349541580L, MethodHandles.lookup().lookupClass()).a(98595141838785L);
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public C_DAD157(C_244795 var1, URL var2) {
      super(var2);
      this.Ɲ = var1;
   }

   @Override
   public InputStream getInputStream() {
      long var1 = a ^ 120912223357722L;
      long var10001 = 7291843209319533190L;
      var10001 = 7291623433733650474L;
      String var4 = super.url.getFile();
      long var10003 = 7291746107860924448L;
      var10003 = 7292049924432911980L;
      var10003 = 7291790649903535243L;
      long var10004 = 7291416840505223909L;
      return new ByteArrayInputStream(this.Ɲ.Ÿ.Z.get(var4));
   }

   @Override
   public void connect() {
   }

   @Override
   public long getContentLengthLong() {
      long var1 = a ^ 135904461968384L;
      long var10002 = -420028141564111460L;
      var10002 = -420212986248354000L;
      String var4 = super.url.getFile();
      long var10001 = -420125518775343302L;
      var10001 = -420938509632781962L;
      var10001 = -420045788229317743L;
      var10002 = -420445967755512321L;
      return (long)this.Ɲ.Ÿ.Z.get(var4).length;
   }

   static {
      a();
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
               case 0 -> 33;
               case 1 -> 44;
               case 2 -> 36;
               case 3 -> 34;
               case 4 -> 14;
               case 5 -> 1;
               case 6 -> 15;
               case 7 -> 60;
               case 8 -> 18;
               case 9 -> 13;
               case 10 -> 5;
               case 11 -> 17;
               case 12 -> 23;
               case 13 -> 52;
               case 14 -> 10;
               case 15 -> 12;
               case 16 -> 28;
               case 17 -> 48;
               case 18 -> 25;
               case 19 -> 32;
               case 20 -> 21;
               case 21 -> 61;
               case 22 -> 27;
               case 23 -> 0;
               case 24 -> 3;
               case 25 -> 35;
               case 26 -> 57;
               case 27 -> 26;
               case 28 -> 43;
               case 29 -> 30;
               case 30 -> 47;
               case 31 -> 45;
               case 32 -> 20;
               case 33 -> 7;
               case 34 -> 42;
               case 35 -> 24;
               case 36 -> 31;
               case 37 -> 62;
               case 38 -> 39;
               case 39 -> 59;
               case 40 -> 56;
               case 41 -> 8;
               case 42 -> 51;
               case 43 -> 16;
               case 44 -> 49;
               case 45 -> 54;
               case 46 -> 37;
               case 47 -> 9;
               case 48 -> 11;
               case 49 -> 40;
               case 50 -> 53;
               case 51 -> 2;
               case 52 -> 29;
               case 53 -> 6;
               case 54 -> 38;
               case 55 -> 63;
               case 56 -> 55;
               case 57 -> 19;
               case 58 -> 50;
               case 59 -> 46;
               case 60 -> 41;
               case 61 -> 4;
               case 62 -> 22;
               default -> 58;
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
      b[0] = "f`\nbP\u000ezz\b>J\u001ajyC/N\u0012l|\u0019bK\u0016y~Cϒ";
      b[1] = "qZ8T;dm@:\b!p}Cq\u0019%x{F+T |nDqĂ";
      b[2] = "m\u0010<r\u000e\u0016q\n>.\u0014\u0002a\tu?\u0010\ng\f/r\u0015\u000er\u000euϕ";
      b[3] = "\u0013x\u0011O6D\u001cmI{Jf";
      b[4] = "h\u000e;/3\nc\u0001*`N\u0012p\u0006#)";
      b[5] = ":. \u0000pn$&:O\u0016z#'\u001b\u0000.";
      b[6] = "d{K\u000fBWotZ@#Yd\u007f^\u001a";
      b[7] = "CKMfES\t^\u0012\u001bŏ(A@@iCFCS\u0017f";
      b[8] = "\u0013\u0005\u0014q\u0017\u0018\u0013@It+ǡ*DI#V\u000eQ\u000e\\|";
      b[9] = "=<\u000eQ-\u0007|u\nP\u0016\u001ajqxZr\u0018\u00077G\u0004j\u0010:`Y\u0000&u";
      b[10] = "9\u0010\u0017(\fj9UJ-0{z\u000e-}\u0001>jQ_<H:k";
      b[11] = "FD,\u0006E`DW{\t9\\\u007f\u0013}MZr\u001cNzKS";
      b[12] = "_P\u000fs\u0017q\u0002W\tzk}\tM6,\u0005u]\b\u0007u\u0007xZ1\n~\f+]\u0000S|\u0001,d";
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
               var12 = b(450439468632546L, 0L);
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
               var23 = b(450439468632546L, 0L);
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
               var23 = b(450439468632546L, 0L);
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
         if (var8 != 'q' && var8 != 'x' && var8 != 238 && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DAD157" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
