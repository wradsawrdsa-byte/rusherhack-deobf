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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public record DrawMode() {
   private final int ʞ;
   private final float A;
   private final int ŉ;
   private final boolean ŗ;
   private final boolean ɚ;
   private static Setting[] i;
   private static final long a = C_D10D50.a(-3129657128472879038L, 70075055699503879L, MethodHandles.lookup().lookupClass()).a(79770244791642L);
   private static final Object[] b = new Object[31];
   private static final String[] c = new String[31];

   public DrawMode withFill(int var1) {
      long var2 = a ^ 65938243433605L;
      int var10002 = 3 >> 1;
      int var10004 = 3 >> 1;
      long var10006 = 6860686860844432881L;
      var10006 = 6860903593914158493L;
      long var10007 = 6861194216156721877L;
      return new DrawMode((boolean)var10002, var1, this.ŗ, this.A, this.ŉ);
   }

   public static DrawMode outline(int var0) {
      long var1 = a ^ 139332226677417L;
      float var10000 = (float)var0;
      int var10001 = 5 >> 2;
      int var10003 = 5 >> 2;
      long var10002 = -7991010798425611424L;
      return outline(var10000, var10001);
   }

   public DrawMode withOutline(float var1, int var2) {
      long var3 = a ^ 20682558681913L;
      long var10004 = -2843263554119655780L;
      var10004 = -2843131579959177532L;
      int var10006 = 5 >> 2;
      return new DrawMode(this.ɚ, this.ʞ, (boolean)(5 >> 2), var1, var2);
   }

   public DrawMode(boolean var1, int var2, boolean var3, float var4, int var5) {
      this.ɚ = var1;
      this.ʞ = var2;
      this.ŗ = var3;
      this.A = var4;
      this.ŉ = var5;
   }

   public DrawMode withOutline(int var1) {
      long var2 = a ^ 61613122682579L;
      long var10003 = -7682240058115302891L;
      return this.withOutline(1.0F, var1);
   }

   public boolean outline() {
      long var1 = a ^ 78294296856569L;
      long var10001 = 7803175286660484749L;
      return this.ŗ;
   }

   public int fillColor() {
      long var1 = a ^ 96299960850902L;
      long var10001 = -5592221974870629333L;
      return this.ʞ;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/render/DrawMode.a J
      // 03: ldc2_w 67263909473743
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 2
      // 0f: bipush 5
      // 10: ixor
      // 11: bipush 4
      // 12: ishl
      // 13: bipush 2
      // 14: bipush 3
      // 15: ixor
      // 16: dup
      // 17: ishl
      // 18: ixor
      // 19: bipush 4
      // 1a: aload 5
      // 1c: checkcast java/lang/String
      // 1f: dup
      // 20: astore 5
      // 22: ldc2_w -4143363999443977264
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
      // 32: bipush 4
      // 33: bipush 5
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
      // 47: ldc2_w -4144054206265529477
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
      // 5f: ldc2_w -4143951457361781925
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/api/render/DrawMode.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: aload 3
      // 6d: aload 5
      // 6f: iload 0
      // 70: iinc 0 -1
      // 73: dup_x1
      // 74: ldc2_w -4144054206265529477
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
      // 86: ldc2_w -4143951457361781925
      // 89: lload 1
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/api/render/DrawMode.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: new java/lang/String
      // 96: dup
      // 97: aload 3
      // 98: invokespecial java/lang/String.<init> ([C)V
      // 9b: areturn
   }

   public boolean fill() {
      long var1 = a ^ 14549671214658L;
      long var10001 = 1581235333885449191L;
      return this.ɚ;
   }

   public static DrawMode outline(float param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/render/DrawMode.a J
      // 03: ldc2_w 128434563324745
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1082573620910648670
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/render/RenderContext.Д ()Ljava/lang/String;
      // 11: astore 4
      // 13: fload 0
      // 14: iload 1
      // 15: istore 0
      // 16: fstore 1
      // 17: new org/rusherhack/client/api/render/DrawMode
      // 1a: dup
      // 1b: bipush 3
      // 1c: bipush 4
      // 1d: iand
      // 1e: bipush 1
      // 1f: dup
      // 20: pop2
      // 21: bipush 5
      // 22: bipush 3
      // 23: ishr
      // 24: bipush 1
      // 25: dup
      // 26: pop2
      // 27: bipush 3
      // 28: bipush 1
      // 29: ishr
      // 2a: dup
      // 2b: dup
      // 2c: pop2
      // 2d: fload 1
      // 2e: iload 0
      // 2f: invokespecial org/rusherhack/client/api/render/DrawMode.<init> (ZIZFI)V
      // 32: aload 4
      // 34: ifnonnull 6e
      // 37: ldc2_w -1081777558451208394
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 40: ifeq 64
      // 43: goto 53
      // 46: ldc2_w -1082003037086208547
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/api/render/DrawMode.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: bipush 0
      // 54: goto 65
      // 57: ldc2_w -1082003037086208547
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/render/DrawMode.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 1
      // 65: ldc2_w -1083106732736918155
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 6e: areturn
   }

   public int outlineColor() {
      long var1 = a ^ 71838730489735L;
      long var10001 = -2002516992733689385L;
      return this.ŉ;
   }

   public float outlineWidth() {
      long var1 = a ^ 66716269304781L;
      long var10001 = -5728908432544652587L;
      return this.A;
   }

   public static DrawMode fill(int var0) {
      long var1 = a ^ 105919973002727L;
      long var10000 = 7374637371317421068L;
      String var3 = RenderContext.Д();

      try {
         int var10003 = 1;
         var10003 = 3 >> 2;
         int var10005 = 3 & 5;
         int var10006 = 5 >> 3;
         boolean var10008 = true;
         DrawMode var5 = new DrawMode((boolean)var10005, var0, (boolean)var10003, 0.0F, var10006);
         long var6 = 7373190355155233176L;
         if (Setting.ԉ()) {
            long var10002 = 7373163713311892229L;
            RenderContext.ĉ("hM6mI");
         }

         return var5;
      } catch (class_151 var4) {
         long var10001 = 7374054375570717555L;
         throw a(var4);
      }
   }

   public static DrawMode fillAndOutline(int var0, float var1) {
      long var2 = a ^ 68649599182025L;
      boolean var10003 = true;
      int var10002 = 2 ^ 3;
      int var10004 = 2 ^ 3;
      long var10008 = -3496800768331450090L;
      return new DrawMode((boolean)var10004, var0, (boolean)var10002, var1, ColorUtils.transparency(var0, 1.0F));
   }

   public static DrawMode fillAndOutline(int var0, float var1, int var2) {
      boolean var10003 = true;
      return new DrawMode((boolean)(4 ^ 5), var0, (boolean)(4 ^ 5), var1, var2);
   }

   public static void ǹ(Setting[] var0) {
      i = var0;
   }

   public static Setting[] Ή() {
      return i;
   }

   static {
      long var0 = a ^ 46410017748061L;
      a();
      long var10000 = -2311418619866621117L;
      if (Ή() == null) {
         a<"ú">(new Setting[1], -2311070902022034098L, var0);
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
               case 0 -> 63;
               case 1 -> 6;
               case 2 -> 22;
               case 3 -> 9;
               case 4 -> 24;
               case 5 -> 20;
               case 6 -> 36;
               case 7 -> 58;
               case 8 -> 15;
               case 9 -> 5;
               case 10 -> 60;
               case 11 -> 62;
               case 12 -> 51;
               case 13 -> 45;
               case 14 -> 29;
               case 15 -> 56;
               case 16 -> 37;
               case 17 -> 12;
               case 18 -> 34;
               case 19 -> 30;
               case 20 -> 13;
               case 21 -> 52;
               case 22 -> 8;
               case 23 -> 54;
               case 24 -> 44;
               case 25 -> 40;
               case 26 -> 1;
               case 27 -> 50;
               case 28 -> 31;
               case 29 -> 32;
               case 30 -> 38;
               case 31 -> 14;
               case 32 -> 48;
               case 33 -> 33;
               case 34 -> 39;
               case 35 -> 59;
               case 36 -> 47;
               case 37 -> 21;
               case 38 -> 61;
               case 39 -> 16;
               case 40 -> 55;
               case 41 -> 43;
               case 42 -> 7;
               case 43 -> 19;
               case 44 -> 53;
               case 45 -> 2;
               case 46 -> 26;
               case 47 -> 17;
               case 48 -> 49;
               case 49 -> 18;
               case 50 -> 3;
               case 51 -> 25;
               case 52 -> 0;
               case 53 -> 4;
               case 54 -> 57;
               case 55 -> 42;
               case 56 -> 28;
               case 57 -> 10;
               case 58 -> 35;
               case 59 -> 41;
               case 60 -> 11;
               case 61 -> 46;
               case 62 -> 23;
               default -> 27;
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
      b[0] = "m/00+\tq52l1\u001da6y}5\u0015g3#08\fks%{7\u0018g/yZ+\u001du\u00108z<";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = int.class;
      c[2] = "java/lang/Integer";
      b[3] = "KkCJ92@dR\u0005D*Sc[L";
      b[4] = char.class;
      c[4] = "java/lang/Character";
      b[5] = "{\u0006g6DK{\u0006pjHDaMptHQf<\"-\u0018";
      b[6] = ":'\u0012\u0012t$&=\u0010Nn06>[_i#0{\u0000Ho=&{6Sj>'\u0000\u0001Uj\"";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "\u00117:\tl\u0012\r-8Uv\u0006\u001d.sDr\u000e\u001b+)\t\u007f\u0017\u0017k/Bp\u0003\u001b7su{\t\u001a /dq\t\n %S";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "u4'B@Zi.%\u001eZNy-n\u000f]]\u007fh3\tF[s('BaJn2)\u0002U";
      b[11] = "/>\u000b2`p\u0006\u0007\u0017(b,\u001c\u0013\u0007+)=\u001b\u0000\u0001nt;\u0000\u0006\r.`p'\u0017\u00104n0\u0013I";
      b[12] = "c4uX\"]J\riB \u0001P\u0019yAk\u0010W\n\u007f\u00046\u0016L\fsD\"]k\u001dn^,\u001d_C";
      b[13] = "\u001cf\n+\u001dM\u0017i\u001bd|C\u001cb\u001f>";
      b[14] = "Q\u0013\ne\u001b\n\u0017\u0018W+xĳlMU+D\r]\u0019Z}A2R\b\u000ep\u0000NU\u0010Xax";
      b[15] = "Q/\u0018noy_xL<\u0017Հn|E,w|\b0\u001cjuA";
      b[16] = "[Am\u0004cE\u000fN;\u0001\\\u001f\u0001J&q t[\u001a S\"\u001e\u0000\u001d8W\\OYN8Dm\u001b__-8";
      b[17] = "F\u001f\r7\u0013v\u001d\u0019J\u0007˨\u001d\u0017A\rl\u0000wLF\u0015h";
      b[18] = "T\ra\u0007_&\u000f\u000b&7ųM\u0005Sa\\L'^TyX";
      b[19] = "\u007f)uO{e$/2\u007f\u007f\u000e/?p\u0012f0j!6\u0018\u00165e7d\u000f(p{qn\u007f";
      b[20] = "Y*[\n0\u0013\u0002,\u001c::\u0005N)F\\0xL2\u0017Ye\u0001\u000b1A:gAN&YP<FV\"'Q:\u0004\u0002 L\n<C2";
      b[21] = ">\u001bVs]Ve\u001d\u0011Ců=h\u001cS#\r[$E\u0015!";
      b[22] = "wC+=\u000f\u0010,El\r+{b[gnZ\u0002%X1";
      b[23] = ")uP=\u001fbrs\u0017\rȠ\t\u007frUmOo3+\u0013o";
      b[24] = "B<m|3u\u0019:*LƯ\u001e\u0019$m*,{\u00194m'^ Vb{4\"'N4jL";
      b[25] = "a_3s\t]:YtC\u001bWvX\b>\u0018Rk^\"C\u001aI:[w:]Jl8uz\u0018]tR.}\u0000Y\nS(?T[a\b.xd";
      b[26] = "b\u001c+Ec;6\u0013}@\\n5\u0018u\u0005<\nbGf\u0012\"`9@~\u0016\\";
      b[27] = "y\u0016\u001a1Br?\u001dG\u007f!іDHE\u007f\u001duu\u001cJ)\u0018J";
      b[28] = "){;/'V',o}_Ɗ\u0016(fm?Spd?+=n(j?~'\u0012/rio_";
      b[29] = "I5b,\u001ey\u00123%\u001cϲ\u0012\u0012-bz\u0001w\u0012=bws";
      b[30] = "\u0007~uH'>\u0006-k\u001eC<A~q\u0002;)Azq\u00122@\u0001.k\u0012=*Z)s\u0016C>D'tA:yGq\u0017Cz<Pi}\u0018}$T\u0017";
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
               var12 = b(915733269441606L, 0L);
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
               var23 = b(915733269441606L, 0L);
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
               var23 = b(915733269441606L, 0L);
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
         if (var8 != 194 && var8 != 'H' && var8 != 197 && var8 != 234) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 250) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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
         throw new RuntimeException("org/rusherhack/client/api/render/DrawMode" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
