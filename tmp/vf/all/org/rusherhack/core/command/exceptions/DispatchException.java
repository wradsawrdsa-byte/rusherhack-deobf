package org.rusherhack.core.command.exceptions;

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

public final class DispatchException extends Exception {
   private static boolean ժ;
   private static final long a = C_D10D50.a(-7916706496669829609L, 552833246386566123L, MethodHandles.lookup().lookupClass()).a(69139527305079L);
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public DispatchException(String var1) {
      super(var1);
   }

   public DispatchException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/exceptions/DispatchException.a J
      // 03: ldc2_w 47917274752528
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: dup
      // 0d: ishl
      // 0e: bipush 3
      // 0f: ixor
      // 10: bipush 3
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 4
      // 14: ishl
      // 15: bipush 5
      // 16: bipush 4
      // 17: bipush 5
      // 18: ixor
      // 19: ishl
      // 1a: ixor
      // 1b: bipush 4
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 3
      // 1f: bipush 5
      // 20: bipush 2
      // 21: ishr
      // 22: ishl
      // 23: ixor
      // 24: aload 5
      // 26: checkcast java/lang/String
      // 29: dup
      // 2a: astore 5
      // 2c: ldc2_w -7235620867154109482
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual java/lang/String.length ()I
      // 35: dup
      // 36: newarray 5
      // 38: bipush 1
      // 39: dup
      // 3a: pop2
      // 3b: swap
      // 3c: bipush 3
      // 3d: bipush 5
      // 3e: iand
      // 3f: isub
      // 40: dup_x2
      // 41: istore 0
      // 42: astore 3
      // 43: istore 6
      // 45: dup_x2
      // 46: pop
      // 47: istore 4
      // 49: pop
      // 4a: iflt 9e
      // 4d: aload 3
      // 4e: aload 5
      // 50: iload 0
      // 51: dup_x1
      // 52: ldc2_w -7235831712911418921
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/lang/String.charAt (I)C
      // 5b: iinc 0 -1
      // 5e: iload 4
      // 60: ixor
      // 61: i2c
      // 62: castore
      // 63: iload 0
      // 64: iflt 9e
      // 67: goto 77
      // 6a: ldc2_w -7235727129594623485
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/core/command/exceptions/DispatchException.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 3
      // 78: aload 5
      // 7a: iload 0
      // 7b: iinc 0 -1
      // 7e: dup_x1
      // 7f: ldc2_w -7235831712911418921
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: invokevirtual java/lang/String.charAt (I)C
      // 88: iload 6
      // 8a: ixor
      // 8b: i2c
      // 8c: castore
      // 8d: iload 0
      // 8e: goto 4a
      // 91: ldc2_w -7235727129594623485
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/core/command/exceptions/DispatchException.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: new java/lang/String
      // a1: dup
      // a2: aload 3
      // a3: invokespecial java/lang/String.<init> ([C)V
      // a6: areturn
   }

   public static void Ц(boolean var0) {
      ժ = var0;
   }

   public static boolean ʎ() {
      return ժ;
   }

   public static boolean ʐ() {
      boolean var0 = ʎ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 29342285054671L;
      a();
      long var10000 = 4560846473654166341L;
      if (ʎ()) {
         long var10001 = 4560543703200312434L;
         Ц(true);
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
               case 0 -> 49;
               case 1 -> 16;
               case 2 -> 47;
               case 3 -> 14;
               case 4 -> 40;
               case 5 -> 25;
               case 6 -> 7;
               case 7 -> 33;
               case 8 -> 39;
               case 9 -> 8;
               case 10 -> 61;
               case 11 -> 18;
               case 12 -> 51;
               case 13 -> 1;
               case 14 -> 19;
               case 15 -> 20;
               case 16 -> 45;
               case 17 -> 48;
               case 18 -> 10;
               case 19 -> 6;
               case 20 -> 34;
               case 21 -> 17;
               case 22 -> 43;
               case 23 -> 29;
               case 24 -> 60;
               case 25 -> 54;
               case 26 -> 21;
               case 27 -> 37;
               case 28 -> 5;
               case 29 -> 63;
               case 30 -> 0;
               case 31 -> 41;
               case 32 -> 28;
               case 33 -> 12;
               case 34 -> 30;
               case 35 -> 31;
               case 36 -> 56;
               case 37 -> 59;
               case 38 -> 38;
               case 39 -> 53;
               case 40 -> 42;
               case 41 -> 2;
               case 42 -> 58;
               case 43 -> 3;
               case 44 -> 55;
               case 45 -> 23;
               case 46 -> 50;
               case 47 -> 46;
               case 48 -> 13;
               case 49 -> 52;
               case 50 -> 62;
               case 51 -> 36;
               case 52 -> 11;
               case 53 -> 27;
               case 54 -> 44;
               case 55 -> 24;
               case 56 -> 9;
               case 57 -> 32;
               case 58 -> 57;
               case 59 -> 22;
               case 60 -> 4;
               case 61 -> 35;
               case 62 -> 26;
               default -> 15;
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
      b[0] = "Y\r{eQ\u001bE\u0017y9K\u000fU\u00142(L\u001cSQ\u007f$N\u0003W\u0011xeF\u0016U\u001al?J\u0001X\f2\u000fJ\u001dF\u001eh(K+N\u001cy;W\u0007Y\u0011";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = ">\u0011FFk\u001a5\u001eW\t\u0016\u0002&\u0019^@";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = char.class;
      c[5] = "java/lang/Character";
      b[6] = "g;l\u0013\u0012ag;{O\u001en}p{Q\u001e{z\u0001)\bN";
      b[7] = "0!3\u0013\u0016/;.\"\\w!0%&\u0006";
      b[8] = "\u001d\r\"7\rLY]a[яu\u001bY80\u0018\u001f_\u0007=8aLM\u001db&\u0005\u000fDQ2[";
      b[9] = "O%_O(u\tb\n\u001aSt\u00156Kb/\u001fN`C\u0015jx\u001a$\u000b\u0013S$\u0005?^F2t\u001faS+";
      b[10] = "3nn,!qu);yZ\u007fdro4:\u001b2+rvc|fo:pZ";
      b[11] = "5\u0003B\u000eoMqS\u0001bjt6\u0016U\u001fr\u00126\u0000QY\u0003Hs\u0005B\u0013eHe\u0001\u0004b";
      b[12] = "<N\u0007\u0003LLx\u001eDoʦu:\u001a\u001d\u0004Y\u001f~D\u0018\f ";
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
               var12 = b(531186956820684L, 0L);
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
               var23 = b(531186956820684L, 0L);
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
               var23 = b(531186956820684L, 0L);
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
         if (var8 != 'L' && var8 != 213 && var8 != 'E' && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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
         throw new RuntimeException("org/rusherhack/core/command/exceptions/DispatchException" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
