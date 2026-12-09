package org.rusherhack.client.api.ui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class ElementBase {
   private double đ;
   private double Æ;
   private static String ԥ;
   private static final long h = C_D10D50.a(6770903347420458751L, -2127536992745889591L, MethodHandles.lookup().lookupClass()).a(133879488607595L);
   private static final Object[] z = new Object[15];
   private static final String[] B = new String[15];

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementBase.h J
      // 03: ldc2_w 21375310159811
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 2
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 4
      // 14: bipush 5
      // 15: ixor
      // 16: ishl
      // 17: ixor
      // 18: bipush 2
      // 19: bipush 3
      // 1a: ishl
      // 1b: bipush 4
      // 1c: ixor
      // 1d: bipush 4
      // 1e: dup
      // 1f: ishl
      // 20: bipush 5
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -1157571328502609245
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/lang/String.length ()I
      // 33: dup
      // 34: newarray 5
      // 36: bipush 1
      // 37: dup
      // 38: pop2
      // 39: swap
      // 3a: bipush 5
      // 3b: bipush 2
      // 3c: ishr
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop
      // 45: istore 4
      // 47: pop
      // 48: iflt 9c
      // 4b: aload 3
      // 4c: aload 5
      // 4e: iload 0
      // 4f: dup_x1
      // 50: ldc2_w -1157644656075215580
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual java/lang/String.charAt (I)C
      // 59: iinc 0 -1
      // 5c: iload 4
      // 5e: ixor
      // 5f: i2c
      // 60: castore
      // 61: iload 0
      // 62: iflt 9c
      // 65: goto 75
      // 68: ldc2_w -1157469819002728513
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/api/ui/ElementBase.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 3
      // 76: aload 5
      // 78: iload 0
      // 79: iinc 0 -1
      // 7c: dup_x1
      // 7d: ldc2_w -1157644656075215580
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual java/lang/String.charAt (I)C
      // 86: iload 6
      // 88: ixor
      // 89: i2c
      // 8a: castore
      // 8b: iload 0
      // 8c: goto 48
      // 8f: ldc2_w -1157469819002728513
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/api/ui/ElementBase.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: new java/lang/String
      // 9f: dup
      // a0: aload 3
      // a1: invokespecial java/lang/String.<init> ([C)V
      // a4: areturn
   }

   public double getY() {
      long var1 = h ^ 132242052701885L;
      long var10001 = 7967144876735511909L;
      return this.đ;
   }

   public void setX(double var1) {
      long var3 = h ^ 71272808978908L;
      long var10002 = 3022254914672505967L;
      this.Æ = var1;
   }

   public abstract double getWidth();

   public void setY(double var1) {
      long var3 = h ^ 10564060601135L;
      long var10002 = 7710881436913613047L;
      this.đ = var1;
   }

   public double getX() {
      long var1 = h ^ 129640764879613L;
      long var10001 = 202664110187388750L;
      return this.Æ;
   }

   public abstract double getHeight();

   public static void ԗ(String var0) {
      ԥ = var0;
   }

   public static String τ() {
      return ԥ;
   }

   static {
      long var0 = h ^ 63704467020538L;
      h();
      long var10000 = -6136420648089639158L;
      if (τ() == null) {
         long var10001 = -6136547776020086855L;
         ԗ("eWlEt");
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      } else {
         Object var5 = z[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 59;
               case 2 -> 14;
               case 3 -> 23;
               case 4 -> 1;
               case 5 -> 24;
               case 6 -> 42;
               case 7 -> 28;
               case 8 -> 34;
               case 9 -> 10;
               case 10 -> 60;
               case 11 -> 4;
               case 12 -> 32;
               case 13 -> 15;
               case 14 -> 30;
               case 15 -> 45;
               case 16 -> 8;
               case 17 -> 38;
               case 18 -> 12;
               case 19 -> 58;
               case 20 -> 31;
               case 21 -> 50;
               case 22 -> 5;
               case 23 -> 52;
               case 24 -> 20;
               case 25 -> 13;
               case 26 -> 47;
               case 27 -> 6;
               case 28 -> 53;
               case 29 -> 48;
               case 30 -> 17;
               case 31 -> 40;
               case 32 -> 16;
               case 33 -> 2;
               case 34 -> 22;
               case 35 -> 46;
               case 36 -> 43;
               case 37 -> 29;
               case 38 -> 7;
               case 39 -> 51;
               case 40 -> 26;
               case 41 -> 36;
               case 42 -> 37;
               case 43 -> 19;
               case 44 -> 56;
               case 45 -> 35;
               case 46 -> 61;
               case 47 -> 39;
               case 48 -> 55;
               case 49 -> 63;
               case 50 -> 44;
               case 51 -> 25;
               case 52 -> 57;
               case 53 -> 33;
               case 54 -> 11;
               case 55 -> 27;
               case 56 -> 18;
               case 57 -> 9;
               case 58 -> 21;
               case 59 -> 62;
               case 60 -> 49;
               case 61 -> 0;
               case 62 -> 54;
               default -> 41;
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

            B[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      z[0] = "\bO\u0006Tf\u0015\u0014U\u0004\b|\u0001\u0004VO\u0019x\t\u0002S\u0015Tu\u0010\u000e\u0013\u0014\u0013:%\u000bX\f\u001fz\u0014%\\\u0012\u001f";
      z[1] = "`\u0019/\u000ej\u0012k\u0016>A\u0017\nx\u00117\b";
      z[2] = void.class;
      B[2] = "java/lang/Void";
      z[3] = int.class;
      B[3] = "java/lang/Integer";
      z[4] = char.class;
      B[4] = "java/lang/Character";
      z[5] = "\u0015A\"\u0017\u000e\u0016\u0015A5K\u0002\u0019\u000f\n5U\u0002\f\b{g\fR";
      z[6] = double.class;
      B[6] = "java/lang/Double";
      z[7] = "~}X(4iurIgUg~yM=";
      z[8] = "~|.\b\u001aU:9 H\u007fX'.e\u007f\u00033}$'H\u0006\\7+%T\u007f\b($\"\fD^(%f6";
      z[9] = "\u001aSoZS,^\u0016a\u001a6.N\u000e1\u0018VJ\u0019\u000bf\u001aO%S\u0004d\u00066";
      z[10] = "WL^Pu,F@\u0002-ԍU\u000f\u0018\u000f\u0013w3K]\u0001S\u0012lKHE\u0014l7K\u001f\u0007-";
      z[11] = "]l@hX8L`\u001c\u0015SA\u0000:Aq]{X?\\o?}\u0005bDw\u0005%\u0000\u007fZ\u0015";
      z[12] = "Ko\u001f}l7ZcC\u0000χN\u0013;N>n(W~@~\u000b";
      z[13] = "nj7If\u001a\u007ffk4Ïc3o3N:Sjj2\t";
      z[14] = "e)x\u0016l#t%$kĒZ8,|\u00110ja)}V";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = z[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4]);
            z[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = B[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               z[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     z[var4] = var13;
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
               var12 = D(529083735135767L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = B[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               z[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(529083735135767L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     z[var4] = var19;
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
               var23 = D(529083735135767L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 249 && var8 != 220 && var8 != 239) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite m(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/ElementBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
