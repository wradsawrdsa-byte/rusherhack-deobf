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
public final class C_72F997 {
   private static final Object[] a = new Object[24];
   private static final String[] b = new String[24];

   static {
      long var0 = C_D10D50.a(-514374377466245989L, -2017157365607383609L, MethodHandles.lookup().lookupClass()).a(96767530003817L) ^ 17127495140754L;
      a();
      int[] var10000 = new int[a<"Ô">(-5320155571718339781L, var0).length];
      boolean var10002 = true;
      ї = var10000;

      try {
         a<"q">(-5319404727255887384L, var0)[a<"á">(a<"q">(-5319837920776724457L, var0), -5320063081449775159L, var0)] = 2 ^ 3;
      } catch (NoSuchFieldError var11) {
      }

      try {
         var10000 = a<"q">(-5319404727255887384L, var0);
         int var10001 = a<"á">(a<"q">(-5319663637430572150L, var0), -5320063081449775159L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         var10000 = a<"q">(-5319404727255887384L, var0);
         int var20 = a<"á">(a<"q">(-5319999435544036594L, var0), -5320063081449775159L, var0);
         boolean var27 = true;
         var10000[var20] = 3;
      } catch (NoSuchFieldError var9) {
      }

      try {
         var10000 = a<"q">(-5319404727255887384L, var0);
         int var21 = a<"á">(a<"q">(-5319478984361322795L, var0), -5320063081449775159L, var0);
         boolean var28 = true;
         var10000[var21] = 4;
      } catch (NoSuchFieldError var8) {
      }

      var10000 = new int[a<"Ô">(-5319916429139507371L, var0).length];
      var10002 = true;
      ҝ = var10000;

      try {
         a<"q">(-5319527755835501717L, var0)[a<"á">(a<"q">(-5319788762151011352L, var0), -5319319014916988787L, var0)] = 3 & 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var10000 = a<"q">(-5319527755835501717L, var0);
         int var22 = a<"á">(a<"q">(-5320188611456870843L, var0), -5319319014916988787L, var0);
         boolean var29 = true;
         var10000[var22] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"q">(-5319527755835501717L, var0);
         int var23 = a<"á">(a<"q">(-5319726740920701045L, var0), -5319319014916988787L, var0);
         boolean var30 = true;
         var10000[var23] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"q">(-5319527755835501717L, var0);
         int var24 = a<"á">(a<"q">(-5320296495739798082L, var0), -5319319014916988787L, var0);
         boolean var31 = true;
         var10000[var24] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"q">(-5319527755835501717L, var0);
         int var25 = a<"á">(a<"q">(-5320394225258534741L, var0), -5319319014916988787L, var0);
         boolean var32 = true;
         var10000[var25] = 5;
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
               case 0 -> 62;
               case 1 -> 41;
               case 2 -> 4;
               case 3 -> 38;
               case 4 -> 33;
               case 5 -> 24;
               case 6 -> 54;
               case 7 -> 3;
               case 8 -> 7;
               case 9 -> 0;
               case 10 -> 40;
               case 11 -> 18;
               case 12 -> 32;
               case 13 -> 6;
               case 14 -> 30;
               case 15 -> 15;
               case 16 -> 56;
               case 17 -> 23;
               case 18 -> 45;
               case 19 -> 35;
               case 20 -> 14;
               case 21 -> 28;
               case 22 -> 17;
               case 23 -> 21;
               case 24 -> 16;
               case 25 -> 49;
               case 26 -> 39;
               case 27 -> 42;
               case 28 -> 22;
               case 29 -> 37;
               case 30 -> 26;
               case 31 -> 55;
               case 32 -> 13;
               case 33 -> 9;
               case 34 -> 52;
               case 35 -> 11;
               case 36 -> 57;
               case 37 -> 44;
               case 38 -> 29;
               case 39 -> 51;
               case 40 -> 31;
               case 41 -> 43;
               case 42 -> 12;
               case 43 -> 48;
               case 44 -> 60;
               case 45 -> 63;
               case 46 -> 58;
               case 47 -> 25;
               case 48 -> 61;
               case 49 -> 5;
               case 50 -> 36;
               case 51 -> 1;
               case 52 -> 27;
               case 53 -> 47;
               case 54 -> 34;
               case 55 -> 59;
               case 56 -> 50;
               case 57 -> 19;
               case 58 -> 10;
               case 59 -> 8;
               case 60 -> 46;
               case 61 -> 20;
               case 62 -> 2;
               default -> 53;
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
      a[0] = "2\u000em\u0000b^.\u0014o\\xJ>\u0017$M|B8\u0012~\u0000q[4RlKq_(\u000eo\u0000x^9RB[tn1\u0019gK~_y=fGwE0\u0019dZ";
      a[1] = "k5=\u0015v*w/?Il>g,tXh6a).\u0015e/mi<^e+q5?\u0015l*`i\u0012N`\u001ah\"7^j+ \u00144Zt\u000fk.4O";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "5r4h/\u0014\u001cK(r-H\u0006_8qfY\u0002W>t<\u0014\u000fN24._\u000fJ.h-\u0014\u0006K?4\u0000O\n{7\u007f%_\u0000J\u007fI&[\u001en4s&NU";
      a[4] = "Q\u001a\u0001]2Xx#\u001dG0\u0004b7\rD{\u0015f?\u000bA!Xk&\u0007\u00013\u0013k\"\u001b]0Xb#\n\u0001\u001d\u0003n\u0013\u0002J8\u0013d\"Jn9\u001fm8\u0003J;\u00021";
      a[5] = "t\u0013\u000f 7Vh\t\r|-Bx\nFm)J~\u000f\u001c ,Nk\rFӫ";
      a[6] = "x?";
      a[7] = "\u001bA";
      a[8] = "\u0013]\u0019r4\u0012\u0018R\b=U\u001c\u0013Y\fg";
      a[9] = " \u0007\u0000\u0013|29W\u0000*B\u0013\u0013k&gX\b\u0006fmA%9r^\u000bXu9";
      a[10] = "|.q\u001f\u007f,e~q&W\rKI[cJ\u000eZ[@&vqz,~@o!z";
      a[11] = "2\f@?07+\\@\u0006\u0018\u0016\u0005kjC\u0005\u000b\u0018xmZR:bZ\u0014d4#2Z";
      a[12] = "\u0014029\u000ep\u000bb=ZT;\bm%3WA]c=gI}[v/c3";
      a[13] = "(yAN\u0007b7+N-D:<8]V:ie>WSH:;>^-";
      a[14] = "F|\u001cvE$_,\u001cOY+I:\u001c4'x]~\btF.\u00105\u000eO";
      a[15] = "U:u\u0003J2Jhz`=DyZC% GhHX`\u0007?Te9Q\u0018m[";
      a[16] = "Uo%R\u0010qL?%k.Pf\u0003\f&<K>?s\u0006KuX&#\u0006";
      a[17] = "e3\u001dL)\u0016za\u0012/H`MX'bR{XUl_(Vv2]@zY";
      a[18] = "h\u0016&\u0001\u001b,wD)bzZ@}\r#i]D*'^W~%\u001b8\fX";
      a[19] = "Ga\u0014\u000ee\u0011^1\u00147[0t\r#vH7pZ\u0012\fjNN<\u000b\\j";
      a[20] = "\u000f\u0005\u0019\n,l\u0010W\u0016i[\u001a#e/,F\u0007>v(5\u0011-CH\u000bT 2\u0011G";
      a[21] = "\u0002)<U&kE-aS\u001bґ9on\u0005&`G0c\u0016p";
      a[22] = "\u0016y[\u0000\u0019\u0005\u000f)[9\u001c\u0019\u0011#PP\u001fcD-H\u0004\u0001_B8Z\u0000{";
      a[23] = "W7$@r_\u00103yFOѯlqv\u0010rT\u0012.{\u0003$";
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
               var12 = b(624506207358980L, 0L);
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
               var23 = b(624506207358980L, 0L);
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
               var23 = b(624506207358980L, 0L);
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
         if (var8 != 'a' && var8 != 243 && var8 != 'q' && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_72F997" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
