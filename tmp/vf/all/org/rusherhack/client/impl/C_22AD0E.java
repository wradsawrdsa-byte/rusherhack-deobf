package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.local.LocalAccess;

public final class C_22AD0E implements ILog {
   private final C_0954A2 í;
   private static final long a = C_D10D50.a(-2146207921469796923L, -583486344114770999L, MethodHandles.lookup().lookupClass()).a(276969242511413L);
   private static final Object[] b = new Object[13];
   private static final String[] d = new String[13];

   @Override
   public void debug(String var1) {
      long var2 = a ^ 61267650179053L;
      b<"¤">(b<"J">(this, 3190280597018405021L, var2), b<"Æ">(3190344651279679572L, var2), var1, 3190494701934298371L, var2);
   }

   @Override
   public void warn(String var1) {
      long var2 = a ^ 42828729020736L;
      b<"¤">(b<"J">(this, -5554286307499182544L, var2), b<"Æ">(-5554142914371895595L, var2), var1, -5554069410837898322L, var2);
   }

   @Override
   public void error(String var1) {
      long var2 = a ^ 22887051735503L;
      b<"¤">(b<"J">(this, -980654262351907137L, var2), b<"Æ">(-979611938365964810L, var2), var1, -980437339398497503L, var2);
   }

   public C_22AD0E(C_0954A2 var1) {
      this.í = var1;
   }

   @Override
   public void info(String var1) {
      long var2 = a ^ 124441058906447L;
      b<"¤">(b<"J">(this, -3250365443826739649L, var2), b<"Æ">(-3250183042453304320L, var2), var1, -3250283286729737311L, var2);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 41;
               case 2 -> 24;
               case 3 -> 54;
               case 4 -> 5;
               case 5 -> 49;
               case 6 -> 29;
               case 7 -> 55;
               case 8 -> 36;
               case 9 -> 28;
               case 10 -> 27;
               case 11 -> 11;
               case 12 -> 62;
               case 13 -> 53;
               case 14 -> 21;
               case 15 -> 45;
               case 16 -> 57;
               case 17 -> 17;
               case 18 -> 32;
               case 19 -> 2;
               case 20 -> 60;
               case 21 -> 18;
               case 22 -> 12;
               case 23 -> 44;
               case 24 -> 9;
               case 25 -> 0;
               case 26 -> 42;
               case 27 -> 56;
               case 28 -> 59;
               case 29 -> 58;
               case 30 -> 35;
               case 31 -> 37;
               case 32 -> 51;
               case 33 -> 1;
               case 34 -> 14;
               case 35 -> 46;
               case 36 -> 6;
               case 37 -> 43;
               case 38 -> 26;
               case 39 -> 47;
               case 40 -> 52;
               case 41 -> 19;
               case 42 -> 33;
               case 43 -> 23;
               case 44 -> 40;
               case 45 -> 50;
               case 46 -> 22;
               case 47 -> 15;
               case 48 -> 63;
               case 49 -> 61;
               case 50 -> 8;
               case 51 -> 7;
               case 52 -> 3;
               case 53 -> 10;
               case 54 -> 13;
               case 55 -> 38;
               case 56 -> 34;
               case 57 -> 48;
               case 58 -> 30;
               case 59 -> 39;
               case 60 -> 4;
               case 61 -> 16;
               case 62 -> 20;
               default -> 25;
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
      b[0] = "8Fo\bn|$\\mTth4_&Ep`2Z|\bud'X&ġ";
      b[1] = "a\u0013j-V(}\thqL<m\n#`H4k\u000fy-M0~\r#ʨ";
      b[2] = "(6KV\u0005\u001a4,I\n\u001f\u000e$/\u0002\u001b\u001b\u0006\"*XV\u0016\u001f.j_\u0001\u0004\u001b\")\u000219\u00003-J\u0011\u0014\u000e3-C\u0016:\u000e)%K\u001d\u0005";
      b[3] = "G\u001e\u0002=3H[\u0004\u0000a)\\K\u0007Kp.OMB\u000b|5TN\u0005\u0006r5TG\u0002K].IA\n\fp IA\u0003\u000bG8MM";
      b[4] = "O.z5^2D!kz#*W&b3";
      b[5] = void.class;
      d[5] = "java/lang/Void";
      b[6] = "&&fFa6-)w\t\u00008&\"sS";
      b[7] = "_I`f$0\u0018R 2\u001fM?xZV\u001f:\u000e_w7/}\u0015\u001f#";
      b[8] = "]k}o)j\u001ap=;\u0012\u0016*J]J\u0012`\f}j>\"'\u0017=>";
      b[9] = "\u000fO\u0006'vuUCDK¢\u0017\n\u0014\u0005);nN\u0013G7";
      b[10] = "w1fgMW(vaj4B#(4\u001b\u000eR3$c+IIspX [\u0007rv)uL\u0000(NcgW\bvwg{\u000e\u0005N";
      b[11] = "\u0015E&T7\u0010R^f\u0000\f\u007fft\u001d\u007fJo/\u00140Cf\u001b\u001fS+\u00032";
      b[12] = "\u0006u(R\u000bYAnh\u00060(zP\u00128\n\u0002Atn\bM\u0019\u0001 ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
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
               var12 = b(452131564844276L, 0L);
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(452131564844276L, 0L);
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
               var23 = b(452131564844276L, 0L);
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
         if (var8 != 'J' && var8 != 'N' && var8 != 198 && var8 != 186) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_22AD0E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
