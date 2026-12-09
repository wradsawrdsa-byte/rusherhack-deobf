package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class ShortListHudElement$2 {
   private static final Object[] a = new Object[14];
   private static final String[] b = new String[14];

   static {
      long var0 = C_D10D50.a(-7989272669338383980L, -556339609646599308L, MethodHandles.lookup().lookupClass()).a(51482142887478L) ^ 94298985920281L;
      a();
      int[] var10000 = new int[a<"j">(-6979234287405523940L, var0).length];
      boolean var10002 = true;
      $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment = var10000;

      try {
         a<"ø">(-6979377793572473373L, var0)[a<"h">(a<"ø">(-6979101478666971681L, var0), -6979116312116182714L, var0)] = 2 ^ 3;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var10000 = a<"ø">(-6979377793572473373L, var0);
         int var10001 = a<"h">(a<"ø">(-6978334007121472252L, var0), -6979116312116182714L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"ø">(-6979377793572473373L, var0);
         int var12 = a<"h">(a<"ø">(-6979268993400862460L, var0), -6979116312116182714L, var0);
         boolean var15 = true;
         var10000[var12] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"ø">(-6979377793572473373L, var0);
         int var13 = a<"h">(a<"ø">(-6979450469364975308L, var0), -6979116312116182714L, var0);
         boolean var16 = true;
         var10000[var13] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"ø">(-6979377793572473373L, var0);
         int var14 = a<"h">(a<"ø">(-6978437012730792689L, var0), -6979116312116182714L, var0);
         boolean var17 = true;
         var10000[var14] = 5;
      } catch (NoSuchFieldError var3) {
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 42;
               case 2 -> 43;
               case 3 -> 45;
               case 4 -> 56;
               case 5 -> 47;
               case 6 -> 39;
               case 7 -> 37;
               case 8 -> 11;
               case 9 -> 63;
               case 10 -> 8;
               case 11 -> 5;
               case 12 -> 7;
               case 13 -> 44;
               case 14 -> 62;
               case 15 -> 15;
               case 16 -> 49;
               case 17 -> 0;
               case 18 -> 16;
               case 19 -> 34;
               case 20 -> 6;
               case 21 -> 27;
               case 22 -> 19;
               case 23 -> 32;
               case 24 -> 59;
               case 25 -> 22;
               case 26 -> 54;
               case 27 -> 2;
               case 28 -> 10;
               case 29 -> 36;
               case 30 -> 1;
               case 31 -> 38;
               case 32 -> 33;
               case 33 -> 35;
               case 34 -> 24;
               case 35 -> 28;
               case 36 -> 40;
               case 37 -> 3;
               case 38 -> 25;
               case 39 -> 61;
               case 40 -> 48;
               case 41 -> 13;
               case 42 -> 52;
               case 43 -> 31;
               case 44 -> 17;
               case 45 -> 29;
               case 46 -> 4;
               case 47 -> 51;
               case 48 -> 20;
               case 49 -> 60;
               case 50 -> 9;
               case 51 -> 23;
               case 52 -> 12;
               case 53 -> 53;
               case 54 -> 30;
               case 55 -> 58;
               case 56 -> 55;
               case 57 -> 41;
               case 58 -> 14;
               case 59 -> 50;
               case 60 -> 26;
               case 61 -> 18;
               case 62 -> 46;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = "\u0001q&^\u0016\u0000\u001dk$\u0002\f\u0014\rho\u0013\b\u001c\u000bm5^\u0005\u0005\u0007-'\u0015\u0005\u0001\u001bq$^\f\u0000\n-\t\u0005\u00000\u0002f,\u0015\n\u0001JB-\u0019\u0003\u001b\u0003f/\u0004";
      a[1] = ")v\u007f\u0005Hf\u0000Oc\u001fJ:\u001a[s\u001c\u0001+\u001eSu\u0019[f\u0013JyYI-\u0013Ne\u0005Jf\u001aOtYg=\u0016\u007f|\u0012B-\u001cN46C!\u0015T}\u0012A<I";
      a[2] = "\u0004`\u0019\u0000?\u001c\u0018z\u001b\\%\b\byPM!\u0000\u000e|\n\u0000,\u0019\u0002<\u0018K,\u001d\u001e`\u001b\u0000%\u001c\u000f<-F\"\u001b\u001f^\u0017]9!\u001ev;B(\u0004\u000e|\n\n\u007f";
      a[3] = "2]";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = "Q\u0017iS;\u001cZ\u0018x\u001cZ\u0012Q\u0013|F";
      a[6] = "HKQ^t\u0000LFN!C#wcblY8bn)F`\u001cP_MBm\u0003";
      a[7] = "karC\u0005\u0018olm<$;PBMy98APV<\t\u0003taaX\r\u000ek";
      a[8] = "x^f2T\u0011|SyMu2C}Y\bh/^n^\u0011?\u0012`Ya&[\u0016mF";
      a[9] = "Y6L\t;r\u00107\u000e\f]a;$\u0014\u00196-%2\rI:7\u000fw\u000f\u0018&-\r!\u0015\f6.L0\u0011\u00040+\u001cw\u001c\u001d<a\u000e6\u001c\u0019 7\rw\u0015\u00181a &\u0019(9 \u00056\u0013\u0019q\u0004\u0004:\u001a\u00038 \u0006'u_35^ J\f=.\u001f";
      a[10] = "nq{<|yj|dCKZQYY\u0002X]U\u000ed<obbj`1p";
      a[11] = "3*@s)\u00127'_\f<\u001f0(UwB\n*;Sb M/<8";
      a[12] = "t!sWV5p,l(Z+\u007f?mAYQ) 4HQ#m0j\u0013=";
      a[13] = "/~\u001d#\u0007$+s\u0002\\0\u0007\u0010V!\u0011\"\u001cHf\u001a$\u0013+,b\u0017;";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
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
               var12 = b(380914581459971L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(380914581459971L, 0L);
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
                     a[var4] = var19;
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
               var23 = b(380914581459971L, 0L);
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
         if (var8 != 192 && var8 != 222 && var8 != 248 && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement$2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
