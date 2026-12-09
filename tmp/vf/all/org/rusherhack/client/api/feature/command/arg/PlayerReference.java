package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record PlayerReference() {
   private final String ϡ;
   @Nullable
   private final class_640 М;
   private static int Å;
   private static final long a = C_D10D50.a(-7535011552129811914L, -115912342724551730L, MethodHandles.lookup().lookupClass()).a(8415073773794L);
   private static final Object[] b = new Object[15];
   private static final String[] c = new String[15];

   public String name() {
      long var1 = a ^ 8383935861561L;
      long var10001 = 6406417397277669421L;
      return this.ϡ;
   }

   public PlayerReference(String var1, @Nullable class_640 var2) {
      this.ϡ = var1;
      this.М = var2;
   }

   @Nullable
   public class_640 playerInfo() {
      long var1 = a ^ 3130595972839L;
      long var10001 = 2104995088398387559L;
      return this.М;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/command/arg/PlayerReference.a J
      // 03: ldc2_w 1549971679058
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 3
      // 11: bipush 4
      // 12: bipush 5
      // 13: ixor
      // 14: ishl
      // 15: ixor
      // 16: bipush 5
      // 17: bipush 4
      // 18: ishl
      // 19: bipush 3
      // 1a: bipush 5
      // 1b: ixor
      // 1c: bipush 4
      // 1d: ishl
      // 1e: bipush 5
      // 1f: bipush 2
      // 20: bipush 3
      // 21: ixor
      // 22: ishl
      // 23: ixor
      // 24: aload 5
      // 26: checkcast java/lang/String
      // 29: dup
      // 2a: astore 5
      // 2c: ldc2_w 7819069878314640973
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
      // 46: pop2
      // 47: istore 4
      // 49: iflt 9d
      // 4c: aload 3
      // 4d: aload 5
      // 4f: iload 0
      // 50: dup_x1
      // 51: ldc2_w 7819003133218221049
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual java/lang/String.charAt (I)C
      // 5a: iinc 0 -1
      // 5d: iload 4
      // 5f: ixor
      // 60: i2c
      // 61: castore
      // 62: iload 0
      // 63: iflt 9d
      // 66: goto 76
      // 69: ldc2_w 7818879647911769370
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 3
      // 77: aload 5
      // 79: iload 0
      // 7a: iinc 0 -1
      // 7d: dup_x1
      // 7e: ldc2_w 7819003133218221049
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: invokevirtual java/lang/String.charAt (I)C
      // 87: iload 6
      // 89: ixor
      // 8a: i2c
      // 8b: castore
      // 8c: iload 0
      // 8d: goto 49
      // 90: ldc2_w 7818879647911769370
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: new java/lang/String
      // a0: dup
      // a1: aload 3
      // a2: invokespecial java/lang/String.<init> ([C)V
      // a5: areturn
   }

   public static void Ѐ(int var0) {
      Å = var0;
   }

   public static int ϟ() {
      return Å;
   }

   public static int ӆ() {
      int var0 = ϟ();

      try {
         return var0 == 0 ? 47 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 90634407094907L;
      a();
      long var10000 = 2426017142738131501L;
      if (ϟ() != 0) {
         long var10001 = 2426088751417123611L;
         Ѐ(101);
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
               case 0 -> 59;
               case 1 -> 11;
               case 2 -> 49;
               case 3 -> 12;
               case 4 -> 38;
               case 5 -> 46;
               case 6 -> 7;
               case 7 -> 0;
               case 8 -> 6;
               case 9 -> 44;
               case 10 -> 45;
               case 11 -> 20;
               case 12 -> 50;
               case 13 -> 5;
               case 14 -> 14;
               case 15 -> 15;
               case 16 -> 48;
               case 17 -> 58;
               case 18 -> 23;
               case 19 -> 18;
               case 20 -> 3;
               case 21 -> 9;
               case 22 -> 22;
               case 23 -> 31;
               case 24 -> 25;
               case 25 -> 57;
               case 26 -> 17;
               case 27 -> 30;
               case 28 -> 39;
               case 29 -> 53;
               case 30 -> 16;
               case 31 -> 19;
               case 32 -> 63;
               case 33 -> 40;
               case 34 -> 8;
               case 35 -> 29;
               case 36 -> 2;
               case 37 -> 60;
               case 38 -> 33;
               case 39 -> 61;
               case 40 -> 55;
               case 41 -> 24;
               case 42 -> 13;
               case 43 -> 34;
               case 44 -> 36;
               case 45 -> 27;
               case 46 -> 21;
               case 47 -> 42;
               case 48 -> 10;
               case 49 -> 37;
               case 50 -> 1;
               case 51 -> 26;
               case 52 -> 41;
               case 53 -> 28;
               case 54 -> 35;
               case 55 -> 52;
               case 56 -> 56;
               case 57 -> 32;
               case 58 -> 4;
               case 59 -> 51;
               case 60 -> 62;
               case 61 -> 54;
               case 62 -> 47;
               default -> 43;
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
      b[0] = "umY\u0004w?~bHK\n'meA\u0002";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = char.class;
      c[2] = "java/lang/Character";
      b[3] = "l5\u0011G<vp/\u0013\u001b&b`,X\n\"jf)\u0002G/sji\u0010\f/wv5\u0013G-ln*\u0017\u0007*-b5\u0011G\u001eob>\u0013\u001b\u001cfe\"\u0004\f `f";
      b[4] = "e/\u0001I\u0017\be/\u0016\u0015\u001b\u0007\u007fd\u0016\u000b\u001b\u0012x\u0015DRK";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "|q,c\u001a;|q;?\u00164f:;!\u0016!aKnyG";
      b[7] = "E\u000ef\u0019\rkN\u0001wVleE\ns\f";
      b[8] = "\u001czP\u0005{\u0004Z%\u0002B\n\b&!\tG0\u001dO}AB0a\u001d*\u0003Gv\bAb\u0006G\n";
      b[9] = "|r\u007fB\u0005D:--\u0005tЩFbh\u0006KK>))\u0007t\u001a4h(\u000b\u0012\u0010&n-:";
      b[10] = "UIF\u0001X:\u0005B\n{\u000e0QB1\u0007e F\u0004G\u0011\u001dk\u0007\u0005xB\u00194\u0000\u0004\u001d\n^ ^8";
      b[11] = "a\u001fM=T{1\u0014\u0001G\r|j\u0001\u000f'iarRL-\u0011*3Ss";
      b[12] = "k\u001e\\\u0002CR-A\u000eE2ϞQ\u0013DDH\n;CO\b";
      b[13] = "^%p\u0010\u0017u\u0018z\"WfЄdye\u0013XbYy \u0004\u0001";
      b[14] = "M\u0012;\bB%\u000bMiO3Ηw\u0002,L\f*\u000fImM3";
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
               var12 = b(544336243256122L, 0L);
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
               var23 = b(544336243256122L, 0L);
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
               var23 = b(544336243256122L, 0L);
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
         if (var8 != 'x' && var8 != 'J' && var8 != 'X' && var8 != 231) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/command/arg/PlayerReference" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
