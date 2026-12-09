package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_1F2043() {
   private final class_243 ƶ;
   private final class_2350[] յ;
   private final class_243 ɨ;
   private static int[] Ì;
   private static final long a = C_D10D50.a(-3370563725580516608L, -552898584244663833L, MethodHandles.lookup().lookupClass()).a(104440389883885L);
   private static final Object[] b = new Object[27];
   private static final String[] c = new String[27];

   public C_1F2043(class_243 var1, class_243 var2, class_2350... var3) {
      this.ƶ = var1;
      this.ɨ = var2;
      this.յ = var3;
   }

   public static String ӭ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_1F2043.a J
      // 03: ldc2_w 130304466851778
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
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 2
      // 14: bipush 3
      // 15: ixor
      // 16: ishl
      // 17: ixor
      // 18: bipush 3
      // 19: dup
      // 1a: ishl
      // 1b: bipush 2
      // 1c: bipush 5
      // 1d: ixor
      // 1e: bipush 4
      // 1f: ishl
      // 20: bipush 5
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -2038792457839219260
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/lang/String.length ()I
      // 33: dup
      // 34: newarray 5
      // 36: bipush 1
      // 37: dup
      // 38: pop2
      // 39: swap
      // 3a: bipush 3
      // 3b: bipush 1
      // 3c: ishr
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop
      // 45: istore 4
      // 47: pop
      // 48: iflt 9c
      // 4b: aload 3
      // 4c: aload 5
      // 4e: iload 0
      // 4f: dup_x1
      // 50: ldc2_w -2038945990586924658
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual java/lang/String.charAt (I)C
      // 59: iinc 0 -1
      // 5c: iload 4
      // 5e: ixor
      // 5f: i2c
      // 60: castore
      // 61: iload 0
      // 62: iflt 9c
      // 65: goto 75
      // 68: ldc2_w -2038496271006947119
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 3
      // 76: aload 5
      // 78: iload 0
      // 79: iinc 0 -1
      // 7c: dup_x1
      // 7d: ldc2_w -2038945990586924658
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual java/lang/String.charAt (I)C
      // 86: iload 6
      // 88: ixor
      // 89: i2c
      // 8a: castore
      // 8b: iload 0
      // 8c: goto 48
      // 8f: ldc2_w -2038496271006947119
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: new java/lang/String
      // 9f: dup
      // a0: aload 3
      // a1: invokespecial java/lang/String.<init> ([C)V
      // a4: areturn
   }

   public class_2350[] ԑ() {
      long var1 = a ^ 78874815800741L;
      long var10001 = -3327223664088569425L;
      return this.յ;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 87178181877989L;
      int var10002 = 1;
      Object[] var10000 = new Object[2];
      var10002 = (boolean)1;
      var10002 = 3 >> 2;
      int var10004 = 1;
      long var6 = 6093779241744941883L;
      var10000[var10002] = this.ƶ;
      var10002 = 3 >> 1;
      var10004 = 3 >> 1;
      long var8 = 6094002465663598440L;
      var10000[var10002] = this.ɨ;
      return a<"c">(var10000, 6094134357823370217L, var1);
   }

   public class_243 ϱ() {
      long var1 = a ^ 18777565507993L;
      long var10001 = 5039071336680697364L;
      return this.ɨ;
   }

   public class_243 ɓ() {
      long var1 = a ^ 98275590519170L;
      long var10001 = -3605582544363136420L;
      return this.ƶ;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_1F2043.a J
      // 003: ldc2_w 44221751273701
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2552457257196945984
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/render/C_1DE792.ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 4
      // 01a: ifnonnull 046
      // 01d: aload 1
      // 01e: if_acmpne 045
      // 021: goto 031
      // 024: ldc2_w -2552818833721190410
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: checkcast net/minecraft/class_151
      // 02d: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 030: athrow
      // 031: bipush 5
      // 032: bipush 2
      // 033: ishr
      // 034: dup
      // 035: dup
      // 036: pop2
      // 037: ireturn
      // 038: ldc2_w -2552818833721190410
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: aload 1
      // 046: instanceof org/rusherhack/client/impl/render/C_1F2043
      // 049: aload 4
      // 04b: ifnonnull 06f
      // 04e: ifeq 06b
      // 051: goto 061
      // 054: ldc2_w -2552818833721190410
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: aload 1
      // 062: checkcast org/rusherhack/client/impl/render/C_1F2043
      // 065: astore 0
      // 066: aload 5
      // 068: goto 070
      // 06b: bipush 0
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: ireturn
      // 070: ldc2_w -2552879609130698904
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/render/C_1F2043.ɨ Lnet/minecraft/class_243;
      // 079: aload 0
      // 07a: ldc2_w -2552879609130698904
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: getfield org/rusherhack/client/impl/render/C_1F2043.ɨ Lnet/minecraft/class_243;
      // 083: ldc2_w -2553149783520486973
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 08c: aload 4
      // 08e: ifnonnull 102
      // 091: ifeq 0fe
      // 094: goto 0a4
      // 097: ldc2_w -2552818833721190410
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: aload 5
      // 0a6: ldc2_w -2553236841439573189
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/render/C_1F2043.ƶ Lnet/minecraft/class_243;
      // 0af: aload 0
      // 0b0: ldc2_w -2553236841439573189
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getfield org/rusherhack/client/impl/render/C_1F2043.ƶ Lnet/minecraft/class_243;
      // 0b9: ldc2_w -2553149783520486973
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0c2: aload 4
      // 0c4: ifnonnull 102
      // 0c7: goto 0d7
      // 0ca: ldc2_w -2552818833721190410
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: ifeq 0fe
      // 0da: goto 0ea
      // 0dd: ldc2_w -2552818833721190410
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: bipush 3
      // 0eb: bipush 1
      // 0ec: ishr
      // 0ed: dup
      // 0ee: dup
      // 0ef: pop2
      // 0f0: ireturn
      // 0f1: ldc2_w -2552818833721190410
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/render/C_1F2043.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: bipush 0
      // 0ff: bipush 1
      // 100: dup
      // 101: pop2
      // 102: ireturn
   }

   public static void Ɩ(int[] var0) {
      Ì = var0;
   }

   public static int[] Ց() {
      return Ì;
   }

   static {
      long var0 = a ^ 41416265117523L;
      a();
      long var10000 = 6568410109419171120L;
      if (Ց() != null) {
         a<"c">(new int[5], 6567407920135151102L, var0);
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
               case 0 -> 24;
               case 1 -> 25;
               case 2 -> 11;
               case 3 -> 19;
               case 4 -> 35;
               case 5 -> 6;
               case 6 -> 26;
               case 7 -> 51;
               case 8 -> 21;
               case 9 -> 18;
               case 10 -> 43;
               case 11 -> 60;
               case 12 -> 30;
               case 13 -> 27;
               case 14 -> 28;
               case 15 -> 29;
               case 16 -> 0;
               case 17 -> 49;
               case 18 -> 59;
               case 19 -> 7;
               case 20 -> 20;
               case 21 -> 42;
               case 22 -> 15;
               case 23 -> 58;
               case 24 -> 52;
               case 25 -> 63;
               case 26 -> 8;
               case 27 -> 1;
               case 28 -> 22;
               case 29 -> 50;
               case 30 -> 53;
               case 31 -> 36;
               case 32 -> 45;
               case 33 -> 57;
               case 34 -> 4;
               case 35 -> 47;
               case 36 -> 48;
               case 37 -> 54;
               case 38 -> 3;
               case 39 -> 2;
               case 40 -> 32;
               case 41 -> 61;
               case 42 -> 40;
               case 43 -> 38;
               case 44 -> 34;
               case 45 -> 12;
               case 46 -> 13;
               case 47 -> 31;
               case 48 -> 14;
               case 49 -> 16;
               case 50 -> 33;
               case 51 -> 17;
               case 52 -> 44;
               case 53 -> 56;
               case 54 -> 46;
               case 55 -> 37;
               case 56 -> 41;
               case 57 -> 39;
               case 58 -> 55;
               case 59 -> 5;
               case 60 -> 9;
               case 61 -> 23;
               case 62 -> 62;
               default -> 10;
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
      b[0] = "#cY98\u0017(lHvE\u000f;kA?";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = char.class;
      c[2] = "java/lang/Character";
      b[3] = "@n&D&.\\t$\u0018<:Lwo\t82Jr5D=6_po\u001815Ky3Dō";
      b[4] = ".Z\u0002\\|\u0016.Z\u0015\u0000p\u00194\u0011\u0015\u001ep\f3`GG ";
      b[5] = "#\bF7){#\bQk%t9CQu%a>2\u0000-w";
      b[6] = "9tGUu:%nE\to.5m\u000e\u0018k&3hTUn\"&j\u000e\tb!2cRUԦ";
      b[7] = "\fI\u001e?\n4yi\u00150\u001b{\u0004q\u00067\u00122l";
      b[8] = "Ho`Yg\u0013Vgz\u0016\u0006\u0004HkuL:";
      b[9] = "A>\f1C6J1\u001d~\"8A:\u0019$";
      b[10] = boolean.class;
      c[10] = "java/lang/Boolean";
      b[11] = "m?";
      b[12] = "b\u0019";
      b[13] = void.class;
      c[13] = "java/lang/Void";
      b[14] = "_e\r\u001c\u000fhi@\r\u001c\u00184eO\u0017W\u0018*eZ\u0010&Iu1\u0019X";
      b[15] = "5\u0015W%~\u0013@5\\*o\\!;W!k\u0006U";
      b[16] = "$\u001cB=8;|\u0001\u0018k_Ԫ\u001eAX\".,p\u001aD=4";
      b[17] = "WQltR_^Vp\u001bSB^\u0014_g8\u001b[\u0013m'DCY\u0014-\u001b\u0001G\u000e\f*i\u0000R\bS\u0016";
      b[18] = "J8\u000e\n=BC?\u0012e3RLh\b\u0005W\u0006Fz\u000fY+^D}Oe";
      b[19] = "@y,zrI\u001d !`\u0011Â|-~#aXDt$g+&";
      b[20] = "\u0010Q[-\rPHL\u0001{jƢ*\rN/\u0005U\u0017\u0007[%\b<\u001bYQ4\u0000V\u0010YO+j";
      b[21] = "Wqt\u0014L/\u000fl.B+ȣm&dL@3\\#b\u000eS";
      b[22] = ":\u001ekP\u0001]b\u00031\u0006fX\u0000Im\n\u0001CcLoGX1;\u001e<P\u0014R>\u001cq\tf";
      b[23] = "V6$;/wZ\"6&\u001f/\u0002)8Dv)\u00166&{n \n5X}s2\u0010n$%q5PR";
      b[24] = "LSk\u001f\u001c\u0014\u0014N1I{ǆv\u0004{G\u0010\bG\u0001}\u0005\u0003";
      b[25] = "t$C\bCux0Q\u0015s 0=V\u0013\bMw U\u0011\u00170+8C\bss)*Y\u0013\u000e/1<@wM?;.\\\t\fpv0?";
      b[26] = "hC\u0004w\u0006j0^^!a՟R\u001f\u0011u\u000eoo\u0015\u0004\u007f\u0003\u0006";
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
               var12 = b(658232001334148L, 0L);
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
               var23 = b(658232001334148L, 0L);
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
               var23 = b(658232001334148L, 0L);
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
         if (var8 != 204 && var8 != 248 && var8 != 'd' && var8 != 224) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_1F2043" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
