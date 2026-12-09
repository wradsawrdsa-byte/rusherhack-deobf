package org.rusherhack.client.api.ui.window.context;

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
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public record ContextAction() {
   private final String ķ;
   private final Runnable Ӡ;
   private static String ƾ;
   private static final long a = C_D10D50.a(5401854494340259177L, 1904932749173863042L, MethodHandles.lookup().lookupClass()).a(108198760723619L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public String name() {
      long var1 = a ^ 80019827789615L;
      long var10001 = 4834856254056234260L;
      return this.ķ;
   }

   public ContextAction(String var1, Runnable var2) {
      long var3 = a ^ 75976053533505L;
      long var10000 = -1768056211556173303L;
      String var5 = ң();
      super();
      this.ķ = var1;
      this.Ӡ = var2;
      if (var5 == null) {
         label18: {
            try {
               var10000 = -1767768717752160866L;
               if (Setting.ϓ()) {
                  var11 = false;
                  break label18;
               }
            } catch (class_151 var6) {
               long var10001 = -1769680806662374423L;
               throw a(var6);
            }

            var11 = true;
         }

         long var12 = -1767691506258594819L;
         Setting.Ǭ(var11);
      }
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/context/ContextAction.a J
      // 03: ldc2_w 114105514333013
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 4
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 5
      // 10: iand
      // 11: dup
      // 12: ishl
      // 13: ixor
      // 14: bipush 2
      // 15: bipush 5
      // 16: ixor
      // 17: bipush 4
      // 18: ishl
      // 19: bipush 4
      // 1a: bipush 5
      // 1b: ixor
      // 1c: ixor
      // 1d: bipush 5
      // 1e: bipush 3
      // 1f: ishl
      // 20: bipush 3
      // 21: bipush 1
      // 22: ishr
      // 23: ixor
      // 24: aload 5
      // 26: checkcast java/lang/String
      // 29: dup
      // 2a: astore 5
      // 2c: ldc2_w 6873357369515606711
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
      // 3c: bipush 4
      // 3d: bipush 5
      // 3e: ixor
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
      // 52: ldc2_w 6873436290363938637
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
      // 6a: ldc2_w 6873889894151177213
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 3
      // 78: aload 5
      // 7a: iload 0
      // 7b: iinc 0 -1
      // 7e: dup_x1
      // 7f: ldc2_w 6873436290363938637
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
      // 91: ldc2_w 6873889894151177213
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: new java/lang/String
      // a1: dup
      // a2: aload 3
      // a3: invokespecial java/lang/String.<init> ([C)V
      // a6: areturn
   }

   public Runnable action() {
      long var1 = a ^ 17166805242590L;
      long var10001 = 6840697607721490209L;
      return this.Ӡ;
   }

   public static void D(String var0) {
      ƾ = var0;
   }

   public static String ң() {
      return ƾ;
   }

   static {
      long var0 = a ^ 23195825805513L;
      a();
      long var10000 = 6124554915204221313L;
      if (ң() == null) {
         long var10001 = 6122720507569313201L;
         D("Wjf0Gc");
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
               case 0 -> 3;
               case 1 -> 29;
               case 2 -> 56;
               case 3 -> 30;
               case 4 -> 13;
               case 5 -> 5;
               case 6 -> 43;
               case 7 -> 20;
               case 8 -> 1;
               case 9 -> 26;
               case 10 -> 59;
               case 11 -> 4;
               case 12 -> 48;
               case 13 -> 34;
               case 14 -> 39;
               case 15 -> 54;
               case 16 -> 17;
               case 17 -> 25;
               case 18 -> 18;
               case 19 -> 6;
               case 20 -> 49;
               case 21 -> 36;
               case 22 -> 33;
               case 23 -> 23;
               case 24 -> 12;
               case 25 -> 14;
               case 26 -> 61;
               case 27 -> 0;
               case 28 -> 7;
               case 29 -> 42;
               case 30 -> 21;
               case 31 -> 45;
               case 32 -> 50;
               case 33 -> 53;
               case 34 -> 55;
               case 35 -> 47;
               case 36 -> 35;
               case 37 -> 52;
               case 38 -> 8;
               case 39 -> 44;
               case 40 -> 19;
               case 41 -> 24;
               case 42 -> 31;
               case 43 -> 11;
               case 44 -> 41;
               case 45 -> 60;
               case 46 -> 16;
               case 47 -> 22;
               case 48 -> 40;
               case 49 -> 2;
               case 50 -> 57;
               case 51 -> 51;
               case 52 -> 38;
               case 53 -> 28;
               case 54 -> 32;
               case 55 -> 63;
               case 56 -> 15;
               case 57 -> 27;
               case 58 -> 10;
               case 59 -> 37;
               case 60 -> 62;
               case 61 -> 58;
               case 62 -> 46;
               default -> 9;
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
      b[0] = ")fT\u0004v25|VXl&%\u007f\u001dIk5#:@Op3/zT\u0004W\"2`ZDc";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "?4\u0014%d##.\u0016y~73-]hz?5(\u0007%w&9h\u0006b8!9(\u0017dax3)\u001d\u007fs.$h0dx\"5>\u0007Ju\"9)\u001d";
      b[3] = "\u0014|\u0013\n2s\u0014|\u0004V>|\u000e7\u0004H>i\tFV\u0011n";
      b[4] = "#2Q-{R(=@b\u0006J;:I+";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "{*[\u0017\u000f\u0018p%JXs\u0001\u007f%L\u0014M\u0011";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = char.class;
      c[8] = "java/lang/Character";
      b[9] = "\r\bxs`\u001d\u0006\u0007i<\u0001\u0013\r\fmf";
      b[10] = "Q\u0013\u001de9l\u0003\u0017@;@ŭhHIz/l\u0013\u000b\u001f>#";
      b[11] = "\u001cUTx\n\bNQ\t&sҝ%\u000e\u0000g\u001c\b^MV#\u00106";
      b[12] = "%sI\u007fl\u0004f%\rsR\u0014~uKY.\u007f#&_/i\u001dx\"\r(RA$!\u0000*;F.mI\u0010";
      b[13] = ":lLF'^y:\bJ\u0019Ale[Uy%<9Z\u0016\"Gg=\b\u0011\u0019";
      b[14] = "uL~-~\u0006gM@ǰ\u001eG6\u001e~i\u007f\u0010gI*\u0014%\u0005c\u0006+z~\u0001hL@";
      b[15] = "Ju D\u001d:Xt\u001eΦ}{\t' \u0000\u001c,Xpt}";
      b[16] = ".3mI\u0007\u001b|70\u0017~Ӎ\u0017o<\u0012\u0019Ik>7QE";
      b[17] = "n~A? *<z\u001caYXW%\u0015 6*,fCd:\u0014le\u0013)2z7a\u0018cY";
      b[18] = "*9B6gLx=\u001fh\u001e\u001b\u0013c\u0019ms\u0015)(\u0015 br)9E<yHb5\b-\u001e";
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
               var12 = b(672485901577597L, 0L);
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
               var23 = b(672485901577597L, 0L);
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
               var23 = b(672485901577597L, 0L);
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
         if (var8 != 224 && var8 != 198 && var8 != 'l' && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/context/ContextAction" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
