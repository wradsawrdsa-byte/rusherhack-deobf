package org.rusherhack.core.utils;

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

public final class Pair<A, B> {
   private B њ;
   private A Ժ;
   private static String Z;
   private static final long a = C_D10D50.a(-8098375781175402171L, 6118329158790692700L, MethodHandles.lookup().lookupClass()).a(236048111089018L);
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   public void setA(A var1) {
      long var2 = a ^ 42033439095030L;
      long var10002 = -3192819287017885950L;
      this.Ժ = (A)var1;
   }

   public A getA() {
      long var1 = a ^ 108845807747615L;
      long var10001 = -6243793372003691029L;
      return this.Ժ;
   }

   public Pair(A var1, B var2) {
      long var3 = a ^ 52764484999364L;
      super();
      long var10004 = -899917274316648656L;
      this.Ժ = (A)var1;
      long var10002 = -900398602051780978L;
      this.њ = (B)var2;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Pair.a J
      // 03: ldc2_w 129102044985779
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 4
      // 0c: dup
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 5
      // 10: ixor
      // 11: bipush 4
      // 12: bipush 5
      // 13: ixor
      // 14: ishl
      // 15: ixor
      // 16: bipush 5
      // 17: bipush 3
      // 18: ishl
      // 19: bipush 2
      // 1a: bipush 3
      // 1b: ixor
      // 1c: ixor
      // 1d: bipush 4
      // 1e: dup
      // 1f: ishl
      // 20: bipush 4
      // 21: bipush 3
      // 22: bipush 1
      // 23: ishr
      // 24: ishl
      // 25: ixor
      // 26: aload 5
      // 28: checkcast java/lang/String
      // 2b: dup
      // 2c: astore 5
      // 2e: ldc2_w -7856869471500530608
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokevirtual java/lang/String.length ()I
      // 37: dup
      // 38: newarray 5
      // 3a: bipush 1
      // 3b: dup
      // 3c: pop2
      // 3d: swap
      // 3e: bipush 3
      // 3f: bipush 5
      // 40: iand
      // 41: isub
      // 42: dup_x2
      // 43: istore 0
      // 44: astore 3
      // 45: istore 6
      // 47: dup_x2
      // 48: pop
      // 49: istore 4
      // 4b: pop
      // 4c: iflt a0
      // 4f: aload 3
      // 50: aload 5
      // 52: iload 0
      // 53: dup_x1
      // 54: ldc2_w -7857087205450096669
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual java/lang/String.charAt (I)C
      // 5d: iinc 0 -1
      // 60: iload 4
      // 62: ixor
      // 63: i2c
      // 64: castore
      // 65: iload 0
      // 66: iflt a0
      // 69: goto 79
      // 6c: ldc2_w -7856676446402826633
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/core/utils/Pair.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 3
      // 7a: aload 5
      // 7c: iload 0
      // 7d: iinc 0 -1
      // 80: dup_x1
      // 81: ldc2_w -7857087205450096669
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/lang/String.charAt (I)C
      // 8a: iload 6
      // 8c: ixor
      // 8d: i2c
      // 8e: castore
      // 8f: iload 0
      // 90: goto 4c
      // 93: ldc2_w -7856676446402826633
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/core/utils/Pair.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: new java/lang/String
      // a3: dup
      // a4: aload 3
      // a5: invokespecial java/lang/String.<init> ([C)V
      // a8: areturn
   }

   public B getB() {
      long var1 = a ^ 59646035546049L;
      long var10001 = -6592075786238187125L;
      return this.њ;
   }

   public void setB(B var1) {
      long var2 = a ^ 131591668473234L;
      long var10002 = -659922007110648872L;
      this.њ = (B)var1;
   }

   public static void Ǌ(String var0) {
      Z = var0;
   }

   public static String Е() {
      return Z;
   }

   static {
      long var0 = a ^ 35593506279415L;
      a();
      long var10000 = 2644409693738385360L;
      if (Е() == null) {
         long var10001 = 2644550659055113261L;
         Ǌ("HZdPIc");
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
               case 0 -> 40;
               case 1 -> 41;
               case 2 -> 12;
               case 3 -> 15;
               case 4 -> 47;
               case 5 -> 55;
               case 6 -> 19;
               case 7 -> 36;
               case 8 -> 2;
               case 9 -> 32;
               case 10 -> 24;
               case 11 -> 39;
               case 12 -> 13;
               case 13 -> 20;
               case 14 -> 17;
               case 15 -> 7;
               case 16 -> 26;
               case 17 -> 37;
               case 18 -> 48;
               case 19 -> 0;
               case 20 -> 33;
               case 21 -> 57;
               case 22 -> 27;
               case 23 -> 31;
               case 24 -> 63;
               case 25 -> 25;
               case 26 -> 3;
               case 27 -> 61;
               case 28 -> 16;
               case 29 -> 51;
               case 30 -> 23;
               case 31 -> 28;
               case 32 -> 50;
               case 33 -> 45;
               case 34 -> 43;
               case 35 -> 6;
               case 36 -> 52;
               case 37 -> 35;
               case 38 -> 22;
               case 39 -> 18;
               case 40 -> 34;
               case 41 -> 11;
               case 42 -> 8;
               case 43 -> 62;
               case 44 -> 42;
               case 45 -> 44;
               case 46 -> 54;
               case 47 -> 56;
               case 48 -> 21;
               case 49 -> 1;
               case 50 -> 14;
               case 51 -> 30;
               case 52 -> 9;
               case 53 -> 53;
               case 54 -> 60;
               case 55 -> 38;
               case 56 -> 59;
               case 57 -> 29;
               case 58 -> 46;
               case 59 -> 5;
               case 60 -> 58;
               case 61 -> 10;
               case 62 -> 4;
               default -> 49;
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
      b[0] = "Y,Q\u0015FHE6SI\\\\U5\u0018X[OSpCO]QEpfZ]O";
      b[1] = "\u0010N9-\u007f2\u001bA(b\u001e<\u0010J,8";
      b[2] = "\n:d3F`\u00015u|;x\u00122|5";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = char.class;
      c[4] = "java/lang/Character";
      b[5] = "/\u007f\"'E!/\u007f5{I.545eI;2Eg<\u0019";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "rn\u0003,\u0001qv?TQ՞\u0016/nWo\tru(\u0006!";
      b[8] = "\u0001\u0011L<vi\u0005@\u001bAщ\u000e\\\u0011\u0018\u007f~j\u0006WI1";
      b[9] = "'\u0013\u001aW\u0003\u001c \u0016N\u0017}\u0011~\u0003_#\u0001z$\u0007B\u0011\u0001Je\u001bF\n}Aw\n]\u0011\u0010@}\u0012Aj";
      b[10] = "a79\fd\u0017f2mL\u001a\u00155(iMzqb#aJfA#?eQ\u001a";
      b[11] = "\u0013dAbD$\u00175\u0016\u001fдCN#\u0010\"W%I&Db)";
      b[12] = "0m\u000f(\r\u001d4<XU\tzhk\f'\u001c\u001di6\ne`Fl>\u0013)\u0007G18QU";
      b[13] = "o\u000b#z\"lkZt\u0007ƍ\u000b2Lr:1m5I&zO7i\\|x6l2T}\u0007";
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
               var12 = b(118657771629153L, 0L);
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
               var23 = b(118657771629153L, 0L);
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
               var23 = b(118657771629153L, 0L);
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
         if (var8 != 'f' && var8 != 255 && var8 != 'X' && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 201) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/core/utils/Pair" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
