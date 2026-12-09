package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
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

public final class TextureGraphic extends AbstractGraphic {
   private static final long c = C_D10D50.a(7169647605059731050L, 3204663246015672936L, MethodHandles.lookup().lookupClass()).a(57539886603216L);
   private static final Object[] i = new Object[16];
   private static final String[] j = new String[16];

   public TextureGraphic(String param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/render/graphic/TextureGraphic.c J
      // 03: ldc2_w 36102044951184
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: iload 3
      // 0b: istore 0
      // 0c: astore 3
      // 0d: ldc2_w 4574428489053357173
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/api/render/graphic/AbstractGraphic.ԝ ()Z
      // 17: aload 3
      // 18: ldc2_w 4574044841604149015
      // 1b: lload 4
      // 1d: pop2
      // 1e: pop2
      // 1f: getstatic java/lang/StackWalker$Option.RETAIN_CLASS_REFERENCE Ljava/lang/StackWalker$Option;
      // 22: invokestatic java/lang/StackWalker.getInstance (Ljava/lang/StackWalker$Option;)Ljava/lang/StackWalker;
      // 25: invokevirtual java/lang/StackWalker.getCallerClass ()Ljava/lang/Class;
      // 28: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 2b: aload 1
      // 2c: invokevirtual java/lang/ClassLoader.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 2f: iload 2
      // 30: iload 0
      // 31: invokespecial org/rusherhack/client/api/render/graphic/TextureGraphic.<init> (Ljava/io/InputStream;II)V
      // 34: istore 6
      // 36: ldc2_w 4574125192725749276
      // 39: lload 4
      // 3b: pop2
      // 3c: pop2
      // 3d: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 40: ifne 76
      // 43: iload 6
      // 45: ifeq 6b
      // 48: goto 59
      // 4b: ldc2_w 4574524856606131336
      // 4e: lload 4
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/render/graphic/TextureGraphic.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 0
      // 5a: goto 6c
      // 5d: ldc2_w 4574524856606131336
      // 60: lload 4
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/api/render/graphic/TextureGraphic.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: ldc2_w 4574276005848197609
      // 6f: lload 4
      // 71: pop2
      // 72: pop2
      // 73: invokestatic org/rusherhack/client/api/render/graphic/AbstractGraphic.Á (Z)V
      // 76: return
   }

   public TextureGraphic(InputStream var1, int var2, int var3, int var4, int var5) {
      super(var1, var4, var5, var2, var3);
   }

   public TextureGraphic(InputStream param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/render/graphic/TextureGraphic.c J
      // 03: ldc2_w 136082983036225
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: iload 3
      // 0b: istore 0
      // 0c: astore 3
      // 0d: ldc2_w -5139848544993371703
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/api/render/graphic/AbstractGraphic.Ⱦ ()Z
      // 17: aload 3
      // 18: aload 1
      // 19: bipush 3
      // 1a: bipush 3
      // 1b: ixor
      // 1c: bipush 1
      // 1d: dup
      // 1e: pop2
      // 1f: bipush 2
      // 20: bipush 5
      // 21: iand
      // 22: bipush 1
      // 23: dup
      // 24: pop2
      // 25: iload 2
      // 26: iload 0
      // 27: invokespecial org/rusherhack/client/api/render/graphic/TextureGraphic.<init> (Ljava/io/InputStream;IIII)V
      // 2a: istore 6
      // 2c: iload 6
      // 2e: ifeq 6c
      // 31: ldc2_w -5140276858942543730
      // 34: lload 4
      // 36: pop2
      // 37: pop2
      // 38: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 3b: ifeq 61
      // 3e: goto 4f
      // 41: ldc2_w -5140118938247920807
      // 44: lload 4
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/api/render/graphic/TextureGraphic.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: bipush 0
      // 50: goto 62
      // 53: ldc2_w -5140118938247920807
      // 56: lload 4
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/api/render/graphic/TextureGraphic.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: bipush 1
      // 62: ldc2_w -5139925997061757054
      // 65: lload 4
      // 67: pop2
      // 68: pop2
      // 69: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 6c: return
   }

   static {
      c();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 21;
               case 2 -> 15;
               case 3 -> 9;
               case 4 -> 63;
               case 5 -> 34;
               case 6 -> 10;
               case 7 -> 56;
               case 8 -> 26;
               case 9 -> 42;
               case 10 -> 37;
               case 11 -> 51;
               case 12 -> 36;
               case 13 -> 32;
               case 14 -> 11;
               case 15 -> 38;
               case 16 -> 59;
               case 17 -> 52;
               case 18 -> 28;
               case 19 -> 25;
               case 20 -> 53;
               case 21 -> 46;
               case 22 -> 2;
               case 23 -> 3;
               case 24 -> 8;
               case 25 -> 24;
               case 26 -> 20;
               case 27 -> 18;
               case 28 -> 54;
               case 29 -> 6;
               case 30 -> 44;
               case 31 -> 40;
               case 32 -> 58;
               case 33 -> 62;
               case 34 -> 7;
               case 35 -> 0;
               case 36 -> 41;
               case 37 -> 61;
               case 38 -> 49;
               case 39 -> 12;
               case 40 -> 29;
               case 41 -> 23;
               case 42 -> 50;
               case 43 -> 39;
               case 44 -> 1;
               case 45 -> 27;
               case 46 -> 19;
               case 47 -> 57;
               case 48 -> 33;
               case 49 -> 48;
               case 50 -> 22;
               case 51 -> 13;
               case 52 -> 4;
               case 53 -> 55;
               case 54 -> 43;
               case 55 -> 16;
               case 56 -> 17;
               case 57 -> 60;
               case 58 -> 31;
               case 59 -> 5;
               case 60 -> 30;
               case 61 -> 47;
               case 62 -> 14;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      i[0] = "(\u001am\u001d^\u007f4\u0000oADk$\u0003$P@c\"\u0006~\u001dMz.FxVBn\"\u001a$T^k7\u0000cP\u0002^\"\u0010~F^o\u0000\u001akCDc$";
      i[1] = "\u0012\u00016\"c\u0007\u0012\u0001!~o\b\bJ!`o\u001d\u000f;s9?";
      i[2] = "EYN\u00158\"YCLI\"6I@\u0007X&>OE]\u0015+'C\u0005[^$3OY\u0007\\86ZC@Xd\u0016HX]I+4^l[Z:?CH";
      i[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      i[4] = "\fIY([\u0012\u0010S[tA\u0006\u0000P\u0010eF\u0015\u0006\u0015Mc]\u0013\nUY(z\u0002\u0017OWhN";
      i[5] = void.class;
      j[5] = "java/lang/Void";
      i[6] = "33\u0012\u001c-\u000b8<\u0003SP\u001381\u000f*b\u000b27\u0016YL\u0017-;\u000b\u0013";
      i[7] = "DQ<\u0016\u0012<O^-Ys2DU)\u0003";
      i[8] = "TRuM\u001dq\nNk\u000evԍn\u0015cY\u0015v\nL`S\u0017\f";
      i[9] = "\u0013\u0015/ww\u0000\u0015\u0007(w\u0019µ*O&az\u0006N\u0016%kx|\u0011\r$:zMG\u0017;;\u0019";
      i[10] = "X)%TRj\u0019$:m\u0002R\u001e$!\u0014\u00162\f\u007f1m\u00139\u001c6&\r\u0001b\fO";
      i[11] = "Tj>55\u001dRx95[մm07#8\u001b\ti4):a";
      i[12] = "X\u0002L\b\"\u000e^\u0017\bP\u001e6)%yxX;/=ybE;>4~tD!\"2}9\"\u0017\u0018H\f[$\u0002\\\u0010";
      i[13] = "4w#es\tjk=&\u0018Ɛ\u000e05q{\u000eji6{yt5r7*{Ech(+\u0018";
      i[14] = "`2aJ\u007fLf fJ\u0011ȆYhh\\rJ=1kVp0";
      i[15] = "=O-\u0002]\u0014cS3A6β\u0007\b;\u0016U\u0013cQ8\u001cWi";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = j(547990263917934L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(547990263917934L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     i[var4] = var19;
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
               var23 = j(547990263917934L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 186 && var8 != 170 && var8 != 'e') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/render/graphic/TextureGraphic" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
