package org.rusherhack.client.impl;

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

public final class C_78E698 {
   private static String[] ϡ;
   private static final long a = C_D10D50.a(-4507559514418764122L, -6343372808411049232L, MethodHandles.lookup().lookupClass()).a(177718590212147L);
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public static String ġ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_78E698.a J
      // 03: ldc2_w 109010778287930
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 5
      // 0f: ixor
      // 10: bipush 2
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 5
      // 14: bipush 4
      // 15: ishl
      // 16: bipush 5
      // 17: ixor
      // 18: aload 5
      // 1a: checkcast java/lang/String
      // 1d: dup
      // 1e: astore 5
      // 20: ldc2_w -5620052942993403277
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual java/lang/String.length ()I
      // 29: dup
      // 2a: newarray 5
      // 2c: bipush 1
      // 2d: dup
      // 2e: pop2
      // 2f: swap
      // 30: bipush 5
      // 31: bipush 2
      // 32: ishr
      // 33: isub
      // 34: dup_x2
      // 35: istore 0
      // 36: astore 3
      // 37: istore 6
      // 39: dup_x2
      // 3a: pop
      // 3b: istore 4
      // 3d: pop
      // 3e: iflt 92
      // 41: aload 3
      // 42: aload 5
      // 44: iload 0
      // 45: dup_x1
      // 46: ldc2_w -5620116522795441739
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual java/lang/String.charAt (I)C
      // 4f: iinc 0 -1
      // 52: iload 4
      // 54: ixor
      // 55: i2c
      // 56: castore
      // 57: iload 0
      // 58: iflt 92
      // 5b: goto 6b
      // 5e: ldc2_w -5620364859662575595
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/C_78E698.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: aload 3
      // 6c: aload 5
      // 6e: iload 0
      // 6f: iinc 0 -1
      // 72: dup_x1
      // 73: ldc2_w -5620116522795441739
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual java/lang/String.charAt (I)C
      // 7c: iload 6
      // 7e: ixor
      // 7f: i2c
      // 80: castore
      // 81: iload 0
      // 82: goto 3e
      // 85: ldc2_w -5620364859662575595
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast net/minecraft/class_151
      // 8e: invokestatic org/rusherhack/client/impl/C_78E698.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 91: athrow
      // 92: new java/lang/String
      // 95: dup
      // 96: aload 3
      // 97: invokespecial java/lang/String.<init> ([C)V
      // 9a: areturn
   }

   public static void ώ(String[] var0) {
      ϡ = var0;
   }

   public static String[] Ţ() {
      return ϡ;
   }

   static {
      long var0 = a ^ 94350572186780L;
      a();
      long var10000 = 3578074795959779566L;
      if (Ţ() == null) {
         a<"K">(new String[3], 3577581965512584971L, var0);
      }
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
               case 0 -> 28;
               case 1 -> 13;
               case 2 -> 5;
               case 3 -> 23;
               case 4 -> 54;
               case 5 -> 14;
               case 6 -> 57;
               case 7 -> 60;
               case 8 -> 41;
               case 9 -> 25;
               case 10 -> 16;
               case 11 -> 36;
               case 12 -> 8;
               case 13 -> 3;
               case 14 -> 39;
               case 15 -> 45;
               case 16 -> 56;
               case 17 -> 4;
               case 18 -> 7;
               case 19 -> 27;
               case 20 -> 37;
               case 21 -> 26;
               case 22 -> 31;
               case 23 -> 50;
               case 24 -> 49;
               case 25 -> 10;
               case 26 -> 52;
               case 27 -> 61;
               case 28 -> 55;
               case 29 -> 0;
               case 30 -> 40;
               case 31 -> 17;
               case 32 -> 6;
               case 33 -> 1;
               case 34 -> 34;
               case 35 -> 38;
               case 36 -> 19;
               case 37 -> 12;
               case 38 -> 43;
               case 39 -> 51;
               case 40 -> 42;
               case 41 -> 29;
               case 42 -> 2;
               case 43 -> 62;
               case 44 -> 33;
               case 45 -> 21;
               case 46 -> 63;
               case 47 -> 46;
               case 48 -> 59;
               case 49 -> 20;
               case 50 -> 35;
               case 51 -> 53;
               case 52 -> 9;
               case 53 -> 48;
               case 54 -> 47;
               case 55 -> 22;
               case 56 -> 11;
               case 57 -> 15;
               case 58 -> 44;
               case 59 -> 24;
               case 60 -> 32;
               case 61 -> 30;
               case 62 -> 18;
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
      b[0] = ">:\"{A*5534<2&2:}";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = char.class;
      c[2] = "java/lang/Character";
      b[3] = ";Lp,*M'Vrp0Y7U9a4Q1Pc,1U$R9ž";
      b[4] = "r&E1l7r&Rm`8hmRs`-o\u001c\u0000*0";
      b[5] = "<\u001bZD`lI;QKq#4#BLxj\\";
      b[6] = "yY5Z_~\fy>UN1qa-RGx\u0019";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = " SgfS[+\\v)2U Wrs";
      b[9] = "GJ\u0006E\u001a\u0017\u0011\u001b\u001e,\u0013\u0017H]%PxNJ\u0019\tP\u0007\u0006DA\b,A\u0013J\u001c\u001c\u0010DN\u0019\u001al";
      b[10] = "F*\u0007(T\u0006\u0010{\u001fAR\u000bF(\u0011!6_Ky\b=I\u0017E!\tA";
      b[11] = "TOe-*CW\rzqJŉnLmp3\u001dT\u0002i.$#";
      b[12] = "UV\".N\u007fV\u0014=r.ϙoU*sW!U\u001b.-@\u001fR\u0002<p@a\u0003\u0007  .";
      b[13] = "?$\u0016,R\u0014<f\tp2\u001d\u0005 H3H\u0013hv\u001e'Ot> \t3U\u0019hv\u001d42";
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
               var12 = b(605954207386448L, 0L);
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
               var23 = b(605954207386448L, 0L);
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
               var23 = b(605954207386448L, 0L);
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
         if (var8 != 'a' && var8 != 'A' && var8 != 'D' && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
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
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_78E698" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
