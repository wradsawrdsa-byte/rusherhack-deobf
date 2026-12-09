package org.rusherhack.core.interfaces;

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

public interface INamed {
   long cb = C_D10D50.a(-354638378735595398L, -2169952997939256122L, MethodHandles.lookup().lookupClass()).a(127077816187685L);
   Object[] tb = new Object[11];
   String[] ub = new String[11];

   default String getDisplayName() {
      long var1 = cb ^ 111681019843990L;
      long var10001 = -329930502397830585L;
      return this.getName();
   }

   String getName();

   default String[] getAliases() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/interfaces/INamed.cb J
      // 03: ldc2_w 53433924081271
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -5149356697531572530
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.ǩ ()Ljava/lang/String;
      // 14: aload 4
      // 16: dup
      // 17: ldc2_w -5149148196939327066
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 22: astore 0
      // 23: ldc2_w -5149168384388698773
      // 26: lload 1
      // 27: pop2
      // 28: pop2
      // 29: invokeinterface org/rusherhack/core/interfaces/INamed.getDisplayName ()Ljava/lang/String; 1
      // 2e: astore 5
      // 30: astore 3
      // 31: aload 0
      // 32: aload 5
      // 34: ldc2_w -5149263777586624545
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3d: aload 3
      // 3e: ifnonnull 7b
      // 41: ifeq 77
      // 44: goto 54
      // 47: ldc2_w -5149411487183062321
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/core/interfaces/INamed.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: bipush 2
      // 55: bipush 3
      // 56: ixor
      // 57: dup
      // 58: dup
      // 59: pop2
      // 5a: anewarray 45
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: dup
      // 61: bipush 3
      // 62: bipush 3
      // 63: ixor
      // 64: bipush 1
      // 65: dup
      // 66: pop2
      // 67: aload 0
      // 68: aastore
      // 69: areturn
      // 6a: ldc2_w -5149411487183062321
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/core/interfaces/INamed.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: bipush 2
      // 78: bipush 1
      // 79: dup
      // 7a: pop2
      // 7b: anewarray 45
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: dup
      // 82: bipush 2
      // 83: bipush 5
      // 84: iand
      // 85: bipush 1
      // 86: dup
      // 87: pop2
      // 88: aload 0
      // 89: aastore
      // 8a: dup
      // 8b: bipush 2
      // 8c: bipush 3
      // 8d: ixor
      // 8e: dup
      // 8f: dup
      // 90: pop2
      // 91: aload 5
      // 93: aastore
      // 94: areturn
   }

   static {
      g();
   }

   private static class_151 g(class_151 var0) {
      return var0;
   }

   private static int y(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ub[var4] != null) {
         return var4;
      } else {
         Object var5 = tb[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 44;
               case 1 -> 12;
               case 2 -> 21;
               case 3 -> 57;
               case 4 -> 38;
               case 5 -> 45;
               case 6 -> 15;
               case 7 -> 18;
               case 8 -> 46;
               case 9 -> 56;
               case 10 -> 22;
               case 11 -> 7;
               case 12 -> 52;
               case 13 -> 55;
               case 14 -> 17;
               case 15 -> 20;
               case 16 -> 31;
               case 17 -> 32;
               case 18 -> 29;
               case 19 -> 42;
               case 20 -> 0;
               case 21 -> 60;
               case 22 -> 53;
               case 23 -> 27;
               case 24 -> 62;
               case 25 -> 39;
               case 26 -> 9;
               case 27 -> 36;
               case 28 -> 43;
               case 29 -> 49;
               case 30 -> 4;
               case 31 -> 50;
               case 32 -> 59;
               case 33 -> 54;
               case 34 -> 6;
               case 35 -> 40;
               case 36 -> 63;
               case 37 -> 30;
               case 38 -> 51;
               case 39 -> 5;
               case 40 -> 16;
               case 41 -> 14;
               case 42 -> 11;
               case 43 -> 2;
               case 44 -> 48;
               case 45 -> 13;
               case 46 -> 24;
               case 47 -> 19;
               case 48 -> 1;
               case 49 -> 8;
               case 50 -> 33;
               case 51 -> 47;
               case 52 -> 41;
               case 53 -> 10;
               case 54 -> 3;
               case 55 -> 23;
               case 56 -> 37;
               case 57 -> 26;
               case 58 -> 25;
               case 59 -> 35;
               case 60 -> 34;
               case 61 -> 58;
               case 62 -> 28;
               default -> 61;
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

            ub[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void g() {
      tb[0] = "EE\u0019ZV\\Y_\u001b\u0006LHI\\P\u0017K[O\u0019\u0017\u001aPLXQ\u001f\u0017AZ\u0004~0\u0015ILN";
      tb[1] = "\u001fHj\u0002\u0010V\u0014G{MmN\u0007@r\u0004";
      tb[2] = "mSG\u001csHmSP@\u007fGw\u0018P^\u007fRpi\u0002\u0007/";
      tb[3] = "_\u0002}]\fnC\u0018\u007f\u0001\u0016zS\u001b4\u0010\u0012rU\u001en]\u001fkY^|\u0016\u001foE\u0002\u007f]\tr^\u0014u\u0004PIU\u0003s\t\u001bzR\u001c\u007f$\u0017uT\u001fm";
      tb[4] = "\u0016#\u0012\u0013Hk\u001d,\u0003\\)e\u0016'\u0007\u0006";
      tb[5] = boolean.class;
      ub[5] = "java/lang/Boolean";
      tb[6] = "\u0003_\u0004$G&J]\u0000]\u0018J\u0003\u0007\u0006=\u00126\u0006\u001a[1wsX^]8\u000bvE\u0003Q]";
      tb[7] = "\fb\u0014f)p\u0006?Pk\u0015Ǿ6;UmpeS:\u000bnm\u001f";
      tb[8] = "}\n\u001e.\"D|T\u001d3XL=L\u001d/#!\u007f\r\u000e,b^?T\u000ezX\u001a8ZLp$C}\u000f\u001eK";
      tb[9] = "\u007fx0x\u001f;6z4\u0001@::\u000ehzW3/3OhJ:F{2kJ-#zlhWW";
      tb[10] = "@X~\u0015\"b\tZzl}c\u0005$.\t\u007f\u000e@Y-\thkA\u0007.\u0014\u0012";
   }

   private static Class z(long var0, long var2) {
      Class var5 = null;
      int var4 = y(var0, var2);
      Object var6 = tb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ub[var4]);
            tb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field A(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = tb[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = ub[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = z(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = m(var12, var10, var11);
            if (var13 != null) {
               tb[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = n(var14[var15], var10, var11);
                  if (var13 != null) {
                     tb[var4] = var13;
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
               var12 = z(318132560857653L, 0L);
            }
         }
      }
   }

   private static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method B(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = tb[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = ub[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = z(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = m(var23, var10, var15, var13, var14);
            if (var26 != null) {
               tb[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = z(318132560857653L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = n(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     tb[var4] = var19;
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
               var23 = z(318132560857653L, 0L);
            }
         }
      }
   }

   private static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 227 && var8 != 217 && var8 != 209) {
            var11 = B(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = A(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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

   private static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite l(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/interfaces/INamed" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
