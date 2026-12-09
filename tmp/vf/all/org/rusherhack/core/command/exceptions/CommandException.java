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
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class CommandException extends Exception {
   private CommandProcessingSink Ͳ;
   private static Setting[] Ƒ;
   private static final long b = C_D10D50.a(5321235295756313625L, 2483491038252627569L, MethodHandles.lookup().lookupClass()).a(96236037893454L);
   private static final Object[] f = new Object[20];
   private static final String[] g = new String[20];

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/exceptions/CommandException.b J
      // 03: ldc2_w 138441183601318
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 2
      // 0f: ixor
      // 10: bipush 5
      // 11: bipush 4
      // 12: ishl
      // 13: bipush 2
      // 14: bipush 5
      // 15: ixor
      // 16: bipush 3
      // 17: ishl
      // 18: bipush 2
      // 19: ixor
      // 1a: aload 5
      // 1c: checkcast java/lang/String
      // 1f: dup
      // 20: astore 5
      // 22: ldc2_w 6164563781606219732
      // 25: lload 1
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual java/lang/String.length ()I
      // 2b: dup
      // 2c: newarray 5
      // 2e: bipush 1
      // 2f: dup
      // 30: pop2
      // 31: swap
      // 32: bipush 2
      // 33: bipush 3
      // 34: ixor
      // 35: isub
      // 36: dup_x2
      // 37: istore 0
      // 38: astore 3
      // 39: istore 6
      // 3b: dup_x2
      // 3c: pop2
      // 3d: istore 4
      // 3f: iflt 93
      // 42: aload 3
      // 43: aload 5
      // 45: iload 0
      // 46: dup_x1
      // 47: ldc2_w 6164332626668605064
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual java/lang/String.charAt (I)C
      // 50: iinc 0 -1
      // 53: iload 4
      // 55: ixor
      // 56: i2c
      // 57: castore
      // 58: iload 0
      // 59: iflt 93
      // 5c: goto 6c
      // 5f: ldc2_w 6164477099463504674
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/core/command/exceptions/CommandException.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: aload 3
      // 6d: aload 5
      // 6f: iload 0
      // 70: iinc 0 -1
      // 73: dup_x1
      // 74: ldc2_w 6164332626668605064
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: invokevirtual java/lang/String.charAt (I)C
      // 7d: iload 6
      // 7f: ixor
      // 80: i2c
      // 81: castore
      // 82: iload 0
      // 83: goto 3f
      // 86: ldc2_w 6164477099463504674
      // 89: lload 1
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/core/command/exceptions/CommandException.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: new java/lang/String
      // 96: dup
      // 97: aload 3
      // 98: invokespecial java/lang/String.<init> ([C)V
      // 9b: areturn
   }

   public void setContext(CommandProcessingSink var1) {
      long var2 = b ^ 23622682584829L;
      long var10002 = -3327928947066895006L;
      this.Ͳ = var1;
   }

   public CommandException(String var1, CommandProcessingSink var2) {
      long var3 = b ^ 64540680033691L;
      long var9 = -2110482910531163572L;
      Ǆ();
      super(var1);
      long var10005 = -2110220588487100924L;
      this.Ͳ = null;
      long var10003 = -2110220588487100924L;
      this.Ͳ = var2;

      try {
         var9 = -2110350133492006716L;
         if (!Setting.ϓ()) {
            b<"k">(new Setting[1], -2111851966172561426L, var3);
         }
      } catch (class_151 var6) {
         long var10001 = -2111669150281513953L;
         throw b(var6);
      }
   }

   public CommandException(String var1) {
      long var2 = b ^ 27227025006687L;
      super(var1);
      long var10002 = 1689659093925184448L;
      this.Ͳ = null;
   }

   public boolean shouldPrintSyntax() {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public CommandProcessingSink getContext() {
      long var1 = b ^ 32938282621340L;
      long var10001 = -1246975068615034365L;
      return this.Ͳ;
   }

   public CommandException(String param1, CommandProcessingSink param2, Throwable param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/exceptions/CommandException.b J
      // 03: ldc2_w 93741843666364
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 3
      // 0b: astore 0
      // 0c: astore 3
      // 0d: ldc2_w -6732493266186032533
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/core/command/exceptions/CommandException.Ǆ ()[Lorg/rusherhack/core/setting/Setting;
      // 17: aload 2
      // 18: aload 3
      // 19: dup_x1
      // 1a: aconst_null
      // 1b: aload 3
      // 1c: aload 1
      // 1d: aload 0
      // 1e: invokespecial java/lang/Exception.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 21: ldc2_w -6732438903102966237
      // 24: lload 4
      // 26: pop2
      // 27: pop2
      // 28: putfield org/rusherhack/core/command/exceptions/CommandException.Ͳ Lorg/rusherhack/core/command/processing/CommandProcessingSink;
      // 2b: ldc2_w -6732438903102966237
      // 2e: lload 4
      // 30: pop2
      // 31: pop2
      // 32: putfield org/rusherhack/core/command/exceptions/CommandException.Ͳ Lorg/rusherhack/core/command/processing/CommandProcessingSink;
      // 35: astore 6
      // 37: aload 6
      // 39: ifnonnull 77
      // 3c: ldc2_w -6732344542470176541
      // 3f: lload 4
      // 41: pop2
      // 42: pop2
      // 43: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 46: ifeq 6c
      // 49: goto 5a
      // 4c: ldc2_w -6730990375339195336
      // 4f: lload 4
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/core/command/exceptions/CommandException.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 0
      // 5b: goto 6d
      // 5e: ldc2_w -6730990375339195336
      // 61: lload 4
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/core/command/exceptions/CommandException.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: bipush 1
      // 6d: ldc2_w -6732561000043591689
      // 70: lload 4
      // 72: pop2
      // 73: pop2
      // 74: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 77: return
   }

   public CommandException(String var1, Throwable var2) {
      long var3 = b ^ 122486332161135L;
      super(var1, var2);
      long var10002 = 811395994890362864L;
      this.Ͳ = null;
   }

   public static void t(Setting[] var0) {
      Ƒ = var0;
   }

   public static Setting[] Ǆ() {
      return Ƒ;
   }

   static {
      long var0 = b ^ 106839882801678L;
      a();
      long var10000 = 6134840992782376409L;
      if (Ǆ() == null) {
         b<"k">(new Setting[5], 6135145467020789883L, var0);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 53;
               case 2 -> 36;
               case 3 -> 43;
               case 4 -> 22;
               case 5 -> 51;
               case 6 -> 13;
               case 7 -> 37;
               case 8 -> 30;
               case 9 -> 29;
               case 10 -> 40;
               case 11 -> 5;
               case 12 -> 50;
               case 13 -> 16;
               case 14 -> 56;
               case 15 -> 31;
               case 16 -> 2;
               case 17 -> 3;
               case 18 -> 10;
               case 19 -> 9;
               case 20 -> 6;
               case 21 -> 55;
               case 22 -> 54;
               case 23 -> 21;
               case 24 -> 25;
               case 25 -> 8;
               case 26 -> 60;
               case 27 -> 18;
               case 28 -> 15;
               case 29 -> 0;
               case 30 -> 59;
               case 31 -> 39;
               case 32 -> 52;
               case 33 -> 41;
               case 34 -> 17;
               case 35 -> 7;
               case 36 -> 33;
               case 37 -> 35;
               case 38 -> 48;
               case 39 -> 38;
               case 40 -> 12;
               case 41 -> 28;
               case 42 -> 14;
               case 43 -> 47;
               case 44 -> 4;
               case 45 -> 62;
               case 46 -> 44;
               case 47 -> 27;
               case 48 -> 32;
               case 49 -> 46;
               case 50 -> 11;
               case 51 -> 49;
               case 52 -> 42;
               case 53 -> 58;
               case 54 -> 57;
               case 55 -> 20;
               case 56 -> 45;
               case 57 -> 63;
               case 58 -> 24;
               case 59 -> 26;
               case 60 -> 34;
               case 61 -> 1;
               case 62 -> 23;
               default -> 19;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "\t\u000f>s\u0013W\u0015\u0015</\tC\u0005\u0016w>\u000eP\u0003S:2\fO\u0007\u0013=s\u0004Z\u0005\u0018))\bM\b\u000ew\u001e\u000eO\u000b\u001c79$Z\u0005\u0018))\bM\b";
      f[1] = "U+9F\u0000\u0016I1;\u001a\u001a\u0002Y2p\u000b\u001d\u0011_w=\u0007\u001f\u000e[7:F\u0002\u0011U:;\u001b\u0001\nT>p+\u001d\u000eW80\f\"\u0011U:;\u001b\u0001\nT>\r\u0001\u001c\b";
      f[2] = "w2j'x>|={h\u0005&o:r!";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = char.class;
      g[4] = "java/lang/Character";
      f[5] = "\n3J\ftD\n3]PxK\u0010x]Nx^\u0017\t\u000f\u0017(";
      f[6] = "?\u0005.F:o\u0016<2\\83\f(\"_s\"\u000b;$\u001a.$\u0010=(Z:o7,5@4/\u0003r";
      f[7] = "tB\bFw\u007fhX\n\u001amkx[A\u000bjx~\u001e\u001c\rq~r^\bFVooD\u0006\u0006b";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = void.class;
      g[9] = "java/lang/Void";
      f[10] = ">tf\u0012\u000eD\u0017Mz\b\f\u0018\rYj\u000bG\t\nJlN\u001a\u000f\u0011L`\u000e\u000eD6]}\u0014\u0000\u0004\u0002\u0003";
      f[11] = "K\u00159r\u0004b@\u001a(=elK\u0011,g";
      f[12] = "+#b\u001d\u001aw+//'YG\u007f(vG\u001e'8)mN%y-&pU\u001b{-&t'";
      f[13] = "M'lNLkJt\"\u000f>d\u0017wg\u007fB\u000fM a_\u0001e\u001ab~S>4\u001cq{L[d\u001ey!6";
      f[14] = "!\u0010x#\u001aK&C6bhKvOf'\b/!\u0017u2WEvUj>h";
      f[15] = ").\u0011<\u001c3)\"\\\u0006I\u0003y*\u0015mOqr6\u0013c#8'6\u0007jQ3;0\t\u0006";
      f[16] = "p54aCYp9y[ưi$> ;G\tc?;2|";
      f[17] = "C@Hdr7\u001fM\u0018>Jƶ\u007f\r\r'4#\u0018\\J>,RA]\u0016:8lC]\u0016>J";
      f[18] = "]\t\u001bt%*\u0001\u0004K.\u001dΔaD^7c>\u0006\u0015\u0019.{O";
      f[19] = "G KqXDG,\u0006K̝tW>Z+\u0002\u0014\u0011\u007f\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(799185522881096L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(799185522881096L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(799185522881096L, 0L);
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
         if (var8 != 236 && var8 != 219 && var8 != 196 && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/command/exceptions/CommandException" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
