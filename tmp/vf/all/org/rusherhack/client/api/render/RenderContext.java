package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record RenderContext() {
   private final class_332 Ѩ;
   private final float N;
   private static String Ԣ;
   private static final long a = C_D10D50.a(-7299019986370094473L, 9070113216471296195L, MethodHandles.lookup().lookupClass()).a(16071964239092L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public RenderContext(class_332 var1, float var2) {
      this.Ѩ = var1;
      this.N = var2;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/render/RenderContext.a J
      // 03: ldc2_w 43510840598885
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 4
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 3
      // 0f: ishl
      // 10: bipush 2
      // 11: ixor
      // 12: bipush 2
      // 13: bipush 5
      // 14: ixor
      // 15: bipush 3
      // 16: ishl
      // 17: bipush 3
      // 18: bipush 5
      // 19: ixor
      // 1a: ixor
      // 1b: bipush 4
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 5
      // 1f: ixor
      // 20: aload 5
      // 22: checkcast java/lang/String
      // 25: dup
      // 26: astore 5
      // 28: ldc2_w -3346164690173132828
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/String.length ()I
      // 31: dup
      // 32: newarray 5
      // 34: bipush 1
      // 35: dup
      // 36: pop2
      // 37: swap
      // 38: bipush 3
      // 39: bipush 5
      // 3a: iand
      // 3b: isub
      // 3c: dup_x2
      // 3d: istore 0
      // 3e: astore 3
      // 3f: istore 6
      // 41: dup_x2
      // 42: pop2
      // 43: istore 4
      // 45: iflt 99
      // 48: aload 3
      // 49: aload 5
      // 4b: iload 0
      // 4c: dup_x1
      // 4d: ldc2_w -3346090333697199667
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual java/lang/String.charAt (I)C
      // 56: iinc 0 -1
      // 59: iload 4
      // 5b: ixor
      // 5c: i2c
      // 5d: castore
      // 5e: iload 0
      // 5f: iflt 99
      // 62: goto 72
      // 65: ldc2_w -3344185272016653222
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/api/render/RenderContext.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: aload 3
      // 73: aload 5
      // 75: iload 0
      // 76: iinc 0 -1
      // 79: dup_x1
      // 7a: ldc2_w -3346090333697199667
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: invokevirtual java/lang/String.charAt (I)C
      // 83: iload 6
      // 85: ixor
      // 86: i2c
      // 87: castore
      // 88: iload 0
      // 89: goto 45
      // 8c: ldc2_w -3344185272016653222
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: checkcast net/minecraft/class_151
      // 95: invokestatic org/rusherhack/client/api/render/RenderContext.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 98: athrow
      // 99: new java/lang/String
      // 9c: dup
      // 9d: aload 3
      // 9e: invokespecial java/lang/String.<init> ([C)V
      // a1: areturn
   }

   public class_332 graphics() {
      long var1 = a ^ 7730750842254L;
      long var10001 = 1548225208915157659L;
      return this.Ѩ;
   }

   public Matrix3x2fStack pose() {
      long var1 = a ^ 137772883563097L;
      long var10001 = -6725249914662431412L;
      var10001 = -6724797546188125192L;
      return this.Ѩ.method_51448();
   }

   public float partialTicks() {
      long var1 = a ^ 131131649071843L;
      long var10001 = -1578573344731075905L;
      return this.N;
   }

   public static void ĉ(String var0) {
      Ԣ = var0;
   }

   public static String Д() {
      return Ԣ;
   }

   static {
      long var0 = a ^ 104552389747940L;
      a();
      long var10000 = 6057877397999551747L;
      if (Д() == null) {
         long var10001 = 6057512416926400523L;
         ĉ("INkfib");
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
               case 0 -> 7;
               case 1 -> 29;
               case 2 -> 8;
               case 3 -> 25;
               case 4 -> 35;
               case 5 -> 41;
               case 6 -> 48;
               case 7 -> 23;
               case 8 -> 21;
               case 9 -> 11;
               case 10 -> 37;
               case 11 -> 36;
               case 12 -> 55;
               case 13 -> 18;
               case 14 -> 33;
               case 15 -> 3;
               case 16 -> 22;
               case 17 -> 13;
               case 18 -> 10;
               case 19 -> 20;
               case 20 -> 6;
               case 21 -> 5;
               case 22 -> 30;
               case 23 -> 42;
               case 24 -> 45;
               case 25 -> 58;
               case 26 -> 50;
               case 27 -> 63;
               case 28 -> 2;
               case 29 -> 31;
               case 30 -> 27;
               case 31 -> 47;
               case 32 -> 54;
               case 33 -> 39;
               case 34 -> 59;
               case 35 -> 28;
               case 36 -> 46;
               case 37 -> 4;
               case 38 -> 24;
               case 39 -> 52;
               case 40 -> 16;
               case 41 -> 43;
               case 42 -> 51;
               case 43 -> 57;
               case 44 -> 34;
               case 45 -> 60;
               case 46 -> 0;
               case 47 -> 26;
               case 48 -> 1;
               case 49 -> 17;
               case 50 -> 53;
               case 51 -> 49;
               case 52 -> 62;
               case 53 -> 15;
               case 54 -> 19;
               case 55 -> 14;
               case 56 -> 61;
               case 57 -> 44;
               case 58 -> 40;
               case 59 -> 38;
               case 60 -> 9;
               case 61 -> 32;
               case 62 -> 56;
               default -> 12;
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
      b[0] = "{\u0013++:-g\t)w 9w\nbf$1q\u000f8+)(}O>`&<q\u0013bW-6p\u0004>F'6`\u00044q";
      b[1] = "NhHmZ\u0001Nh_1V\u000eT#_/V\u001bSR\u000fp\u0005";
      b[2] = "W\u001ar`'\u0017U\u0004;\u0003,\fJ\u0001m}5J^;a/.\u0013";
      b[3] = float.class;
      c[3] = "java/lang/Float";
      b[4] = "\u0010{MhL5\u001bt\\'1-\bsUn";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = char.class;
      c[7] = "java/lang/Character";
      b[8] = "*[Q\u0007'\u0001*[F[+\u000e0\u0010FE+\u001b7a\u0014\u001c{";
      b[9] = "Z\u0001:wt\bQ\u000e+8\u0015\u0006Z\u0005/b";
      b[10] = "DPLQ\u0010\u0006E[G(Ŵf\u001c\u0018CL\u000b\u0002NEDHu]YMTS\u001c\u0005AWA(";
      b[11] = "n\u0016'\r.\u0004o\u001d,t\rd7P0\u0006*\u001b}\u0003p\u0005";
      b[12] = "\u001d&\"\u000bN:O{%\u000f05F~1&L^\u001au\"\u0001M#\u0018g!\u001f0bYl\"\u0002OnEm-o";
      b[13] = "\u0015\"`\u001e>\u000fG\u007fg\u001a@\u000fCuf\u0006 k\u0012q`\u0014=\u0016\u0010cc\n@";
      b[14] = "}\u0003wCUN$C2W/A)O-ICsy\nq\u0012\u001f$}\\)TT@xI*@/";
      b[15] = ".]\u001e%b\u0016/V\u0015\\Лvv\u0015\u00118y\u0012$H\u0016<\u0007";
      b[16] = "5z\t[\u000544q\u0002\"ЀTo3UO\u001a>6s\u0010[";
      b[17] = "\u0016:^\u0001+,\u00171Ux'LH3\u0004B~+\u001c)S\u0004Nq\u0005\u007f\u0002H)%\u001f(Dx";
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
               var12 = b(680671514330646L, 0L);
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
               var23 = b(680671514330646L, 0L);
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
               var23 = b(680671514330646L, 0L);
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
         if (var8 != 'g' && var8 != 203 && var8 != 252 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("org/rusherhack/client/api/render/RenderContext" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
