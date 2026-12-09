package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class C_A1BB3F {
   private static final Object[] a = new Object[29];
   private static final String[] b = new String[29];

   static {
      long var0 = C_D10D50.a(6421655821100683234L, -8525275781952261376L, MethodHandles.lookup().lookupClass()).a(261232275712621L) ^ 55704828152560L;
      a();
      int[] var10000 = new int[a<"Æ">(-7637659352608815406L, var0).length];
      boolean var10002 = true;
      ʚ = var10000;

      try {
         a<"Þ">(-7638093856161967930L, var0)[a<"W">(a<"Þ">(-7637168676835763965L, var0), -7636731416288043749L, var0)] = 3 >> 1;
      } catch (NoSuchFieldError var10) {
      }

      try {
         var10000 = a<"Þ">(-7638093856161967930L, var0);
         int var10001 = a<"W">(a<"Þ">(-7637213939033319499L, var0), -7636731416288043749L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var9) {
      }

      var10000 = new int[a<"Æ">(-7636777998293932863L, var0).length];
      var10002 = true;
      Ӯ = var10000;

      try {
         a<"Þ">(-7636983140569482568L, var0)[a<"W">(a<"Þ">(-7636891481364358344L, var0), -7637499632984139078L, var0)] = 5 >> 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         var10000 = a<"Þ">(-7636983140569482568L, var0);
         int var18 = a<"W">(a<"Þ">(-7637084023589950574L, var0), -7637499632984139078L, var0);
         boolean var24 = true;
         var10000[var18] = 2;
      } catch (NoSuchFieldError var7) {
      }

      var10000 = new int[a<"Æ">(-7636951814593217917L, var0).length];
      var10002 = true;
      ΐ = var10000;

      try {
         a<"Þ">(-7637567291570457464L, var0)[a<"W">(a<"Þ">(-7637312099947409681L, var0), -7637457031132224321L, var0)] = 4 ^ 5;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"Þ">(-7637567291570457464L, var0);
         int var19 = a<"W">(a<"Þ">(-7637725504906182735L, var0), -7637457031132224321L, var0);
         boolean var25 = true;
         var10000[var19] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"Þ">(-7637567291570457464L, var0);
         int var20 = a<"W">(a<"Þ">(-7637383055913929728L, var0), -7637457031132224321L, var0);
         boolean var26 = true;
         var10000[var20] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"Þ">(-7637567291570457464L, var0);
         int var21 = a<"W">(a<"Þ">(-7637805329902875831L, var0), -7637457031132224321L, var0);
         boolean var27 = true;
         var10000[var21] = 4;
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
               case 0 -> 15;
               case 1 -> 38;
               case 2 -> 7;
               case 3 -> 63;
               case 4 -> 30;
               case 5 -> 8;
               case 6 -> 50;
               case 7 -> 16;
               case 8 -> 10;
               case 9 -> 2;
               case 10 -> 44;
               case 11 -> 27;
               case 12 -> 26;
               case 13 -> 52;
               case 14 -> 39;
               case 15 -> 12;
               case 16 -> 14;
               case 17 -> 59;
               case 18 -> 3;
               case 19 -> 6;
               case 20 -> 35;
               case 21 -> 24;
               case 22 -> 21;
               case 23 -> 37;
               case 24 -> 29;
               case 25 -> 51;
               case 26 -> 13;
               case 27 -> 49;
               case 28 -> 48;
               case 29 -> 58;
               case 30 -> 43;
               case 31 -> 60;
               case 32 -> 22;
               case 33 -> 61;
               case 34 -> 62;
               case 35 -> 19;
               case 36 -> 23;
               case 37 -> 57;
               case 38 -> 34;
               case 39 -> 41;
               case 40 -> 9;
               case 41 -> 5;
               case 42 -> 42;
               case 43 -> 28;
               case 44 -> 17;
               case 45 -> 53;
               case 46 -> 31;
               case 47 -> 36;
               case 48 -> 40;
               case 49 -> 32;
               case 50 -> 47;
               case 51 -> 25;
               case 52 -> 1;
               case 53 -> 56;
               case 54 -> 4;
               case 55 -> 11;
               case 56 -> 55;
               case 57 -> 45;
               case 58 -> 20;
               case 59 -> 33;
               case 60 -> 18;
               case 61 -> 54;
               case 62 -> 46;
               default -> 0;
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
      a[0] = "_u)>#v_u>b/yE>>|/lBOo#{/";
      a[1] = "q\u0000\u0013!\rwG%\u0013!\u001a+K*\tj\u001a5K?\u000e\u001bKj\u001f|F";
      a[2] = "S~wPKBS~`\fGMI5`\u0012GXND1M\u0013\u001b\u0019xo\u001fUXb)0K\u0017";
      a[3] = "B\u0006\u0010KF1t#\u0010KQmx,\n\u0000Qsx9\rq\u0000,,zZM^~j9!\u001c\u0001*(q";
      a[4] = ";\u0016\u001bc&P;\u0016\f?*_!]\f!*J&,]~~\tq\u0010\u0003,8J\nA\\xy";
      a[5] = int.class;
      b[5] = "java/lang/Integer";
      a[6] = "\u0016\u001cU+\u0007O\n\u0006Ww\u001d[\u001a\u0005\u001cf\u0019S\u001c\u0000F+\u001cW\t\u0002\u001cư";
      a[7] = "jJ";
      a[8] = "@RX\u001a0 vwX\u001a'|zxBQ'bzmE v=..\u0012\u001c(ohmiMw;)%";
      a[9] = ".6";
      a[10] = "|\u0011";
      a[11] = "](\u001f>sfV'\u000eq\u0012h],\n+";
      a[12] = "D=X\u00188\u0011M?Mh<\u0014G|R\u0013BDOb\\\n>A^<\u0006h";
      a[13] = "\u000f\u001c$qoK\u000b\u001b:/\nAW\f9~]\u0016\u000fY`+\n\u0016K\u0018>wn\u0012L\u0006`";
      a[14] = "m\u00151R$Fi\u0012/\fA\\=\f5\\:\"n\u0010*\u000f \u001bi\b%\fA";
      a[15] = "d`\u0015\u000e\u0006\u00068#\\\f`\u0001$w\u0006\u0011\t\u0002^'_\nY\u0019!j]\u0006\tf";
      a[16] = "g{g\u0012\u0007p;8.\u0010a~<mq\u00076)d8+Sa*&rl\r\u0001ve;n";
      a[17] = "}+!oui!hhm\u0013g&=7zD0~hn(\u00133<\"*pso\u007fk(";
      a[18] = "\"kG\u00001\u001a&lY^T\u0010z{Z\u000f\u0003G\".\u0002STGfo]\u00060Caq\u0003";
      a[19] = "Ir\u0006eN#Ej\u0013c$Ӽu1TmZ{H\u007fW5K";
      a[20] = "WN^*`]SI@t\u0005^\u0014_F/l]n\u000f\u001f4<F\u0011B\u001d8l9";
      a[21] = "\u001d*\"M?D\u0014(7=\"R\u0016w#T!(F.8\u0004:W\u000b,4TE";
      a[22] = "\u001cI]ft-\u0015KH\u0016` \u0016\u0011VA7xCI\u0001\u0016i}\u001c\u0005@z`\u007f\t";
      a[23] = ">5c\rp]77v}dP4mh*3\ba25}m\r>y~\u0011d\u000f+";
      a[24] = "C\u000e}>A#J\fhNU.IVv\u0019\u0002v\u001c\t'N\\sCB`\"UqV";
      a[25] = "\u001dcY\u00147L\u0014aLd#A\u0017;R3t\u0019Bd\u0002d*\u001c\u001d/D\b#\u001e\b";
      a[26] = "E\u001d\u000eC`*\u0019^GA\u00064\u0016\u0002\u0001W}JB\u0000G\u0003zp@^\u0006\u000b\u0006";
      a[27] = "EQ\u001cPQLII\tV;ϭy\u0012NXE\u0014D\\M\u0000T";
      a[28] = "vk\u001c\u000e\r\u0012zs\t\bgʹJ(N\u0006\u0019JwfM^\b";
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
               var12 = b(790025417407267L, 0L);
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
               var23 = b(790025417407267L, 0L);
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
               var23 = b(790025417407267L, 0L);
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
         if (var8 != 'c' && var8 != 242 && var8 != 222 && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A1BB3F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
