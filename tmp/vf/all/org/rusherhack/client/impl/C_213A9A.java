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
import net.minecraft.class_1860;
import net.minecraft.class_5321;
import net.minecraft.class_8779;
import net.minecraft.class_8790;
import net.minecraft.class_161.class_162;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.local.LocalAccess;

public final class C_213A9A implements class_8790 {
   private static final long a = C_D10D50.a(-6255484092500207661L, -5326489717776920502L, MethodHandles.lookup().lookupClass()).a(11528269511132L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public C_213A9A(Module_1091C1 var1) {
      this.Λ = var1;
   }

   public void method_53819(class_5321<class_1860<?>> param1, class_1860<?> param2, @Nullable class_8779 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_213A9A.a J
      // 03: ldc2_w 95625203400272
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5300009131456904553
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 13: istore 6
      // 15: aload 0
      // 16: aload 2
      // 17: astore 0
      // 18: astore 2
      // 19: aload 0
      // 1a: iload 6
      // 1c: ifne 89
      // 1f: instanceof net/minecraft/class_3955
      // 22: ifeq 8a
      // 25: goto 36
      // 28: ldc2_w -5300074012076214735
      // 2b: lload 4
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/impl/C_213A9A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: checkcast net/minecraft/class_3955
      // 3a: pop
      // 3b: aload 2
      // 3c: ldc2_w -5300118030408321985
      // 3f: lload 4
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/C_213A9A.Λ Lorg/rusherhack/client/impl/Module_1091C1;
      // 46: ldc2_w -5299711930574107304
      // 49: lload 4
      // 4b: pop2
      // 4c: pop2
      // 4d: getfield org/rusherhack/client/impl/Module_1091C1.ƈ Ljava/util/HashMap;
      // 50: aload 1
      // 51: ldc2_w -5299252470557662654
      // 54: lload 4
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual net/minecraft/class_5321.method_29177 ()Lnet/minecraft/class_2960;
      // 5b: ldc2_w -5299926562104076058
      // 5e: lload 4
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 65: new net/minecraft/class_8786
      // 68: dup
      // 69: aload 1
      // 6a: aload 0
      // 6b: invokespecial net/minecraft/class_8786.<init> (Lnet/minecraft/class_5321;Lnet/minecraft/class_1860;)V
      // 6e: ldc2_w -5299092708664999984
      // 71: lload 4
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 78: goto 89
      // 7b: ldc2_w -5300074012076214735
      // 7e: lload 4
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/C_213A9A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: pop
      // 8a: return
   }

   public class_162 method_53818() {
      long var1 = a ^ 7456492082555L;
      long var10000 = -2495449965723668649L;
      return class_162.method_707();
   }

   public void method_62738() {
   }

   static {
      a();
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
               case 0 -> 46;
               case 1 -> 14;
               case 2 -> 19;
               case 3 -> 4;
               case 4 -> 37;
               case 5 -> 16;
               case 6 -> 61;
               case 7 -> 56;
               case 8 -> 11;
               case 9 -> 55;
               case 10 -> 27;
               case 11 -> 38;
               case 12 -> 2;
               case 13 -> 5;
               case 14 -> 39;
               case 15 -> 17;
               case 16 -> 40;
               case 17 -> 21;
               case 18 -> 54;
               case 19 -> 47;
               case 20 -> 6;
               case 21 -> 25;
               case 22 -> 49;
               case 23 -> 50;
               case 24 -> 52;
               case 25 -> 22;
               case 26 -> 18;
               case 27 -> 12;
               case 28 -> 1;
               case 29 -> 60;
               case 30 -> 41;
               case 31 -> 62;
               case 32 -> 13;
               case 33 -> 53;
               case 34 -> 48;
               case 35 -> 43;
               case 36 -> 32;
               case 37 -> 63;
               case 38 -> 28;
               case 39 -> 33;
               case 40 -> 3;
               case 41 -> 15;
               case 42 -> 51;
               case 43 -> 42;
               case 44 -> 7;
               case 45 -> 45;
               case 46 -> 8;
               case 47 -> 30;
               case 48 -> 0;
               case 49 -> 57;
               case 50 -> 9;
               case 51 -> 58;
               case 52 -> 36;
               case 53 -> 44;
               case 54 -> 10;
               case 55 -> 35;
               case 56 -> 31;
               case 57 -> 23;
               case 58 -> 59;
               case 59 -> 26;
               case 60 -> 34;
               case 61 -> 24;
               case 62 -> 29;
               default -> 20;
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
      b[0] = "\u001bJ\u001f<)M\u0007P\u001d`3Y\u0017SVq7Q\u0011V\f<2U\u0004TVǌ";
      b[1] = "##q\u0015//##fI# 9hfW#5>\u00194\u000es";
      b[2] = "C9VzP<_#T&J(O \u001f7N I%EzK$\\'\u001fա";
      b[3] = "\"sW9II>iUeS].j\u001etWU(oD9RQ=m\u001eͫ";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "(\u0015<|ZV6\u001d&3<B1\u001c\u0007|\u0004";
      b[6] = "3my|\u0012-3mn \u001e\")&n>\u001e7.W?kIt";
      b[7] = "\u0015Qe)h\f\u001e^tf\u0015\u0014\rY}/";
      b[8] = "o5\u0003\u0001\u0018\u001bo5\u0014]\u0014\u0014u~\u0014C\u0014\u0001r\u000fB\u001cGC";
      b[9] = "$}\u0015J&i/r\u0004\u0005Gg$y\u0000_";
      b[10] = "L~\u0005\u0016h\nL~\u0012Jd\u0005V5\u0012Td\u0010QD@\u000e4GAw\u0010Kv<\u0013-C";
      b[11] = "'1bS:ipalQ[Ǝ\u001d09M$0ve7Q>";
      b[12] = "?p4i\r\u0003/vo\u0012\u0014=/bkm\u001b\u0000&k`\u0012\rO:oh/\u0004F1\u0010";
      b[13] = "_@`26.OF;Iϕ\u0010\u0005\u001ad-'wRJj/";
      b[14] = "1\u001d\b\u00171CjL\n\fI\u0016`\r\u0013\u0001%$4KC]ss1\u000eN\u0000x\b1\u001b\u0011ZI";
      b[15] = "Z\u001d|l5#\u000eL-wGƔ`Gwk|;\u001f\u001dr|yD";
      b[16] = "F~bIyF\u001fl/\u0018\u001fO\u0016{3Ds}A6j\u001c *Gk(Rg\u001a\u001c:*I\u001f";
      b[17] = "jbX\u000fL!kwM\u000b&:8z\\\u0014J\bj>\u0003s\u0019;1zV\r\u0018.$~<";
      b[18] = "\u001b<\u000ft_\u0014N2\u0013na\u0007]%u5\u000f\u0005\u001e;\u001f;\u0000\u001cZYKe\u001bAB3Ej\u0002\u0005 g\u001bq_\u001dJi\u0014h\u001b\u007f";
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
               var12 = b(653806449477387L, 0L);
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
               var23 = b(653806449477387L, 0L);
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
               var23 = b(653806449477387L, 0L);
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
         if (var8 != 205 && var8 != 'z' && var8 != 229 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 227) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_213A9A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
