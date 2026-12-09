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
import net.minecraft.class_1887;
import net.minecraft.class_5321;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record EnchantReference() {
   private final class_5321<class_1887>[] ɢ;
   private final int[] ǰ;
   private static int[] ʩ;
   private static final long a = C_D10D50.a(-5415710561443350092L, 5301545247191593452L, MethodHandles.lookup().lookupClass()).a(94727051604041L);
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   public class_5321<class_1887>[] enchantments() {
      long var1 = a ^ 373638326118L;
      long var10001 = 2140270734651332246L;
      return this.ɢ;
   }

   public EnchantReference(class_5321<class_1887>[] var1, int[] var2) {
      this.ɢ = var1;
      this.ǰ = var2;
   }

   public int[] levels() {
      long var1 = a ^ 37679583528792L;
      long var10001 = 9046634441232087283L;
      return this.ǰ;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/command/arg/EnchantReference.a J
      // 03: ldc2_w 121052492777716
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 3
      // 0d: ixor
      // 0e: bipush 3
      // 0f: ishl
      // 10: bipush 3
      // 11: bipush 5
      // 12: iand
      // 13: ixor
      // 14: bipush 4
      // 15: dup
      // 16: ishl
      // 17: bipush 3
      // 18: bipush 1
      // 19: ishr
      // 1a: dup
      // 1b: ishl
      // 1c: ixor
      // 1d: bipush 3
      // 1e: bipush 5
      // 1f: ixor
      // 20: bipush 3
      // 21: ishl
      // 22: bipush 3
      // 23: bipush 1
      // 24: ishr
      // 25: ixor
      // 26: aload 5
      // 28: checkcast java/lang/String
      // 2b: dup
      // 2c: astore 5
      // 2e: ldc2_w -5609603407612076546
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
      // 3e: bipush 2
      // 3f: bipush 3
      // 40: ixor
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
      // 54: ldc2_w -5609547935928333560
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
      // 6c: ldc2_w -5611118978827802092
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 3
      // 7a: aload 5
      // 7c: iload 0
      // 7d: iinc 0 -1
      // 80: dup_x1
      // 81: ldc2_w -5609547935928333560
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
      // 93: ldc2_w -5611118978827802092
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: new java/lang/String
      // a3: dup
      // a4: aload 3
      // a5: invokespecial java/lang/String.<init> ([C)V
      // a8: areturn
   }

   public EnchantReference(class_5321<class_1887> param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/command/arg/EnchantReference.a J
      // 03: ldc2_w 54643738740129
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: iload 2
      // 0a: istore 0
      // 0b: astore 2
      // 0c: ldc2_w 9184392168950382351
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.ɽ ()I
      // 15: aload 2
      // 16: bipush 2
      // 17: bipush 3
      // 18: ixor
      // 19: dup
      // 1a: dup
      // 1b: pop2
      // 1c: anewarray 110
      // 1f: bipush 1
      // 20: dup
      // 21: pop2
      // 22: dup
      // 23: bipush 3
      // 24: bipush 4
      // 25: iand
      // 26: bipush 1
      // 27: dup
      // 28: pop2
      // 29: aload 1
      // 2a: aastore
      // 2b: bipush 3
      // 2c: bipush 5
      // 2d: iand
      // 2e: dup
      // 2f: dup
      // 30: pop2
      // 31: newarray 10
      // 33: bipush 1
      // 34: dup
      // 35: pop2
      // 36: dup
      // 37: bipush 3
      // 38: bipush 3
      // 39: ixor
      // 3a: bipush 1
      // 3b: dup
      // 3c: pop2
      // 3d: iload 0
      // 3e: iastore
      // 3f: invokespecial org/rusherhack/client/api/feature/command/arg/EnchantReference.<init> ([Lnet/minecraft/class_5321;[I)V
      // 42: istore 5
      // 44: iload 5
      // 46: ifeq 80
      // 49: ldc2_w 9184132702683555216
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 52: ifeq 76
      // 55: goto 65
      // 58: ldc2_w 9183986081013688129
      // 5b: lload 3
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast net/minecraft/class_151
      // 61: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64: athrow
      // 65: bipush 0
      // 66: goto 77
      // 69: ldc2_w 9183986081013688129
      // 6c: lload 3
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: bipush 1
      // 77: ldc2_w 9184095050316847601
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 80: return
   }

   public static void x(int[] var0) {
      ʩ = var0;
   }

   public static int[] ʊ() {
      return ʩ;
   }

   static {
      long var0 = a ^ 89844459214936L;
      a();
      long var10000 = -2122294494126355142L;
      if (ʊ() != null) {
         a<"À">(new int[1], -2122173397727013420L, var0);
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
               case 0 -> 38;
               case 1 -> 55;
               case 2 -> 48;
               case 3 -> 47;
               case 4 -> 4;
               case 5 -> 18;
               case 6 -> 22;
               case 7 -> 7;
               case 8 -> 51;
               case 9 -> 19;
               case 10 -> 20;
               case 11 -> 62;
               case 12 -> 1;
               case 13 -> 57;
               case 14 -> 25;
               case 15 -> 33;
               case 16 -> 34;
               case 17 -> 15;
               case 18 -> 40;
               case 19 -> 6;
               case 20 -> 39;
               case 21 -> 0;
               case 22 -> 43;
               case 23 -> 24;
               case 24 -> 14;
               case 25 -> 52;
               case 26 -> 31;
               case 27 -> 61;
               case 28 -> 10;
               case 29 -> 11;
               case 30 -> 56;
               case 31 -> 50;
               case 32 -> 8;
               case 33 -> 53;
               case 34 -> 59;
               case 35 -> 32;
               case 36 -> 27;
               case 37 -> 26;
               case 38 -> 60;
               case 39 -> 23;
               case 40 -> 13;
               case 41 -> 63;
               case 42 -> 54;
               case 43 -> 21;
               case 44 -> 37;
               case 45 -> 9;
               case 46 -> 29;
               case 47 -> 30;
               case 48 -> 28;
               case 49 -> 17;
               case 50 -> 58;
               case 51 -> 44;
               case 52 -> 45;
               case 53 -> 49;
               case 54 -> 2;
               case 55 -> 3;
               case 56 -> 41;
               case 57 -> 46;
               case 58 -> 42;
               case 59 -> 12;
               case 60 -> 16;
               case 61 -> 36;
               case 62 -> 5;
               default -> 35;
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
      b[0] = "czw*/\u000f\u007f`uv5\u001boc>g1\u0013ifd*<\ne&va<\u000eyzu*>\u0015aeqj9Tmzw*\u0018\u0014o`qj)(inuv8\u0014om";
      b[1] = "qe\u001c\u0010\u0016*G@\u001c\u0010\u0001vKO\u0006[\u0001hKZ\u0001*W7\u0018\u0018I";
      b[2] = "V~\\#+ Jd^\u007f14Zg\u0015n6'\\\"Hh-!Pb\\#\n0MxRc>";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "hks\u001ezStqqB`Gdr:SdObw`\u001eiVn7rUiRrkq\u001ekIjtu^l\bfks\u001eJJhz\u007fbm@bkq^kC";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = "m\u0007\u0010\u0018JVm\u0007\u0007DFYwL\u0007ZFLp=U\u0003\u0016";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "Y0rn:\u000fR?c!G\u0017A8jh";
      b[9] = char.class;
      c[9] = "java/lang/Character";
      b[10] = "C(";
      b[11] = "\u0013j";
      b[12] = "(i";
      b[13] = "$\u0004\u0006(>{/\u000b\u0017g_u$\u0000\u0013=";
      b[14] = "[\u0019n\u0019Q\u0016]XvH>\u0012\u0005N~nBy^\\uJZ\u0005^Un_>G\u0000JcH]\u001f\u001dNi'";
      b[15] = "xDe\u000bIM~\u0005}Z&F+\u001c`IF\"}\u0001~XB^}\beM&";
      b[16] = "L~@\u000b\u0000\u001d\u000e/Ve\u0016pM.R]\u001d\u0019\brR\u0007\u007fLLo\u0016\u0007\u0016\t\u0010oLe";
      b[17] = "\u0006\u0016cFMm\u0001EfB.ƶ?N5\u001cU5\u0002\u0005uW_R\u0002NcBE8@Jb\u001b.";
      b[18] = "y}x\"|u~.}&\u001fΑ@%.xd-}nn3nJ";
      b[19] = "/cJ\u0007\u001e\u0011m2\\iȋ|`e\u0015\u000f^\u0011s1F";
      b[20] = "(\u0002gV;YjSq8Ƽ4%\u00151\u0004<FgS`\u0000";
      b[21] = "f\u001cM\u00060~$M[hˍ\u0013k\u000b\u001bT7a)MJPO";
      b[22] = "iZd_C\u001d=\u0011i]{ȏRX\u007fO\u0016\u001e.XvT\u0003z";
      b[23] = "/#\"#%$mr4M*I\"4tq\";`r%uZt(((&06,)qM";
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
               var12 = b(927647758310463L, 0L);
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
               var23 = b(927647758310463L, 0L);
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
               var23 = b(927647758310463L, 0L);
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
         if (var8 != 'S' && var8 != 193 && var8 != 'a' && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 192) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/command/arg/EnchantReference" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
