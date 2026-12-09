package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import net.minecraft.class_151;
import net.minecraft.class_11280.class_11281;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_59A8F5() implements class_11281 {
   private final boolean ŧ;
   private final float ɶ;
   private final float ź;
   private final boolean ö;
   private final boolean у;
   private final float щ;
   private final float ʓ;
   private final float Բ;
   private final boolean Ϥ;
   private final int Ȱ;
   private final int Ʌ;
   private static final long a = C_D10D50.a(-1726149201901478763L, 7683991086050298053L, MethodHandles.lookup().lookupClass()).a(107522234108118L);
   private static final Object[] b = new Object[27];
   private static final String[] c = new String[27];

   public float f() {
      long var1 = a ^ 35472519534319L;
      long var10001 = 825696824664192794L;
      return this.ɶ;
   }

   public float ȃ() {
      long var1 = a ^ 115435920115956L;
      long var10001 = 6156014854564538175L;
      return this.ʓ;
   }

   public int ν() {
      long var1 = a ^ 8788953356323L;
      long var10001 = 5023942663431417793L;
      return this.Ȱ;
   }

   public void method_71104(ByteBuffer param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_59A8F5.a J
      // 003: ldc2_w 4619877352498
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1850557870117160596
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 1850932892044247701
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: checkcast java/nio/ByteBuffer
      // 021: invokestatic com/mojang/blaze3d/buffers/Std140Builder.intoBuffer (Ljava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 024: aload 1
      // 025: dup
      // 026: ldc2_w 1850655610826937058
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: getfield org/rusherhack/client/impl/render/C_59A8F5.щ F
      // 02f: swap
      // 030: ldc2_w 1848786919234563573
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: getfield org/rusherhack/client/impl/render/C_59A8F5.ź F
      // 039: ldc2_w 1850872448953134642
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putVec2 (FF)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 042: aload 1
      // 043: ldc2_w 1850719305468471932
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: getfield org/rusherhack/client/impl/render/C_59A8F5.ö Z
      // 04c: aload 4
      // 04e: ifnull 07b
      // 051: ifeq 07a
      // 054: goto 064
      // 057: ldc2_w 1850246062522989647
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: bipush 2
      // 065: bipush 3
      // 066: ixor
      // 067: dup
      // 068: dup
      // 069: pop2
      // 06a: goto 07e
      // 06d: ldc2_w 1850246062522989647
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: bipush 0
      // 07b: bipush 1
      // 07c: dup
      // 07d: pop2
      // 07e: ldc2_w 1850493371471752683
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putInt (I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 087: aload 1
      // 088: ldc2_w 1848818440875140551
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: getfield org/rusherhack/client/impl/render/C_59A8F5.ɶ F
      // 091: ldc2_w 1850189765891329099
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putFloat (F)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 09a: aload 1
      // 09b: ldc2_w 1849188282036204496
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getfield org/rusherhack/client/impl/render/C_59A8F5.Ȱ I
      // 0a4: ldc2_w 1850493371471752683
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putInt (I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 0ad: aload 1
      // 0ae: ldc2_w 1849240658538730527
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield org/rusherhack/client/impl/render/C_59A8F5.у Z
      // 0b7: aload 4
      // 0b9: ifnull 0e6
      // 0bc: ifeq 0e5
      // 0bf: goto 0cf
      // 0c2: ldc2_w 1850246062522989647
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: bipush 3
      // 0d0: bipush 1
      // 0d1: ishr
      // 0d2: dup
      // 0d3: dup
      // 0d4: pop2
      // 0d5: goto 0e9
      // 0d8: ldc2_w 1850246062522989647
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: bipush 0
      // 0e6: bipush 1
      // 0e7: dup
      // 0e8: pop2
      // 0e9: ldc2_w 1850493371471752683
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putInt (I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 0f2: aload 1
      // 0f3: ldc2_w 1850471827267355511
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getfield org/rusherhack/client/impl/render/C_59A8F5.Ʌ I
      // 0fc: ldc2_w 1850493371471752683
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putInt (I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 105: aload 1
      // 106: ldc2_w 1848926364513090242
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: getfield org/rusherhack/client/impl/render/C_59A8F5.ŧ Z
      // 10f: aload 4
      // 111: ifnull 13e
      // 114: ifeq 13d
      // 117: goto 127
      // 11a: ldc2_w 1850246062522989647
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: bipush 5
      // 128: bipush 2
      // 129: ishr
      // 12a: dup
      // 12b: dup
      // 12c: pop2
      // 12d: goto 141
      // 130: ldc2_w 1850246062522989647
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: bipush 0
      // 13e: bipush 1
      // 13f: dup
      // 140: pop2
      // 141: ldc2_w 1850493371471752683
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putInt (I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 14a: aload 1
      // 14b: ldc2_w 1850785191835397394
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: getfield org/rusherhack/client/impl/render/C_59A8F5.Ϥ Z
      // 154: aload 4
      // 156: ifnull 183
      // 159: ifeq 182
      // 15c: goto 16c
      // 15f: ldc2_w 1850246062522989647
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: bipush 5
      // 16d: bipush 2
      // 16e: ishr
      // 16f: dup
      // 170: dup
      // 171: pop2
      // 172: goto 186
      // 175: ldc2_w 1850246062522989647
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/render/C_59A8F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: bipush 0
      // 183: bipush 1
      // 184: dup
      // 185: pop2
      // 186: ldc2_w 1850493371471752683
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putInt (I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 18f: aload 1
      // 190: ldc2_w 1848976318352174073
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: getfield org/rusherhack/client/impl/render/C_59A8F5.ʓ F
      // 199: ldc2_w 1850189765891329099
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putFloat (F)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 1a2: aload 1
      // 1a3: ldc2_w 1850306929594905762
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: getfield org/rusherhack/client/impl/render/C_59A8F5.Բ F
      // 1ac: ldc2_w 1850189765891329099
      // 1af: lload 2
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putFloat (F)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 1b5: pop
      // 1b6: return
   }

   public float v() {
      long var1 = a ^ 47927128735701L;
      long var10001 = -6751148397803022830L;
      return this.ź;
   }

   public float ɿ() {
      long var1 = a ^ 519631871520L;
      long var10001 = 269333286008080624L;
      return this.щ;
   }

   public boolean ě() {
      long var1 = a ^ 93613161652918L;
      long var10001 = 4552439398774354587L;
      return this.у;
   }

   public boolean ƴ() {
      long var1 = a ^ 115560067627546L;
      long var10001 = -1765171833674808086L;
      return this.ŧ;
   }

   public boolean ъ() {
      long var1 = a ^ 56347558452929L;
      long var10001 = -8981171204564682783L;
      return this.Ϥ;
   }

   public float Ʀ() {
      long var1 = a ^ 17965707420501L;
      long var10001 = -87107451260808251L;
      return this.Բ;
   }

   public boolean ϩ() {
      long var1 = a ^ 16821917355900L;
      long var10001 = -7862976982732414670L;
      return this.ö;
   }

   public int в() {
      long var1 = a ^ 126569236153618L;
      long var10001 = 6381114121166373463L;
      return this.Ʌ;
   }

   private C_59A8F5(float var1, float var2, boolean var3, float var4, int var5, boolean var6, int var7, boolean var8, boolean var9, float var10, float var11) {
      this.щ = var1;
      this.ź = var2;
      this.ö = var3;
      this.ɶ = var4;
      this.Ȱ = var5;
      this.у = var6;
      this.Ʌ = var7;
      this.ŧ = var8;
      this.Ϥ = var9;
      this.ʓ = var10;
      this.Բ = var11;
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
               case 0 -> 57;
               case 1 -> 33;
               case 2 -> 31;
               case 3 -> 53;
               case 4 -> 3;
               case 5 -> 26;
               case 6 -> 36;
               case 7 -> 4;
               case 8 -> 46;
               case 9 -> 47;
               case 10 -> 51;
               case 11 -> 20;
               case 12 -> 0;
               case 13 -> 55;
               case 14 -> 1;
               case 15 -> 8;
               case 16 -> 22;
               case 17 -> 59;
               case 18 -> 48;
               case 19 -> 6;
               case 20 -> 50;
               case 21 -> 10;
               case 22 -> 44;
               case 23 -> 38;
               case 24 -> 25;
               case 25 -> 60;
               case 26 -> 39;
               case 27 -> 52;
               case 28 -> 43;
               case 29 -> 62;
               case 30 -> 27;
               case 31 -> 13;
               case 32 -> 58;
               case 33 -> 11;
               case 34 -> 34;
               case 35 -> 32;
               case 36 -> 56;
               case 37 -> 23;
               case 38 -> 37;
               case 39 -> 7;
               case 40 -> 49;
               case 41 -> 12;
               case 42 -> 63;
               case 43 -> 19;
               case 44 -> 24;
               case 45 -> 15;
               case 46 -> 41;
               case 47 -> 17;
               case 48 -> 42;
               case 49 -> 18;
               case 50 -> 16;
               case 51 -> 61;
               case 52 -> 54;
               case 53 -> 30;
               case 54 -> 5;
               case 55 -> 35;
               case 56 -> 29;
               case 57 -> 21;
               case 58 -> 45;
               case 59 -> 40;
               case 60 -> 14;
               case 61 -> 9;
               case 62 -> 28;
               default -> 2;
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
      b[0] = "+\u001d)\u001a\tL7\u0007+F\u0013X'\u0004`W\u0017P!\u0001:\u001a\u0012T4\u0003`F\u001eW \n<\u001aɚ";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = boolean.class;
      c[2] = "java/lang/Boolean";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "\u001a\u0003\u0019\u0011t\f\u0013\r\u001aX7\u0001\u0015\r\u000eZ*\u0007W\u000e\u0001Y\u007f\u0006\u000b\u001fZlm\u0007HXD}l\n\u0015\b\u0011M";
      b[5] = ";COtP\u001b8M\u0017W\u0007\u00014`Ls\u0018\u0010#";
      b[6] = "b\u001an\rP~~\u0000lQJjn\u0003'@Nbh\u0006}\rKf}\u0004'QGei\r{\rċ";
      b[7] = "\u0001OK/sU\n@Z`\u000eM\u0019GS)";
      b[8] = "<Jya_5<Jn=S:&\u0001n#S/!p<z\u0003";
      b[9] = "8sk[\u0006j3|z\u0014gd8w~N";
      b[10] = "CD>\nR%\u001fWhwȓB\u001dX7\u0014\u001b,IC4\u000b";
      b[11] = "Z\fV\u007f\u0014\u0011\u0006\u001f\u0000\u0002Цv\u0007\u0012\u000bk\u001d\u001aYM_h";
      b[12] = " 5\u0006/@H|&PRŋ/=~]7\u0003D!q\t";
      b[13] = "V}iT7U\nn?)Ȱ2K62LtYW9f";
      b[14] = "vCw@F5*P!=ŐR+]*TO>u\u0002~W";
      b[15] = "2M'\u00006Zn^q}˔=/\u0006|\u0018uV3\t(";
      b[16] = "#t\r\r\u0015;\u007fg[p\u0092\\~jP\u0019\u001c0 5\u0004\u001a";
      b[17] = "\";:\f\u0012\\~(lq·;\u007f%g\u0018\u001bW!z3\u001b";
      b[18] = "W\u0019\nQ\u0000}\u0011\u0010UF`b\u0011\u000e1Z\u000b l\u000b^\n\u0005 \u0007\u0017Q^`c]O\n\r\u000b\u007fR\u001bo\f\u000b\u007f\n\u0012\bJ\u0002 \u001dr";
      b[19] = "^0%!pO\u00189z6\u0010I\u0003''\rmF\u000b6:G+R\u0001<~(}Z\u001b?@|{M\u0003;':r\u0012\u0014[";
      b[20] = "\u0018#:\u001fD3D0lbɰTF?3\u0001\r:\u0012$0\u001e";
      b[21] = "{z%fEj=szq%u=m\u0001fY\rzw/c\u0015c.l,|%6+t&`Bp\"+1\u0000";
      b[22] = "F\u0019\u001a[27J\u0006\u000f_\fԕzK\tOc2\u0011HYIm\r";
      b[23] = "`\u0011\u000b%`+<\u0002]XјL}ZP=#'aU\u0004";
      b[24] = "4:x\u001aC\u000fr3'\r#\u0010r-S\u0018D\u0001sQdM\u001e\r5:xBJh4:x\u001aC\u000fr3'\r#";
      b[25] = "\t\u0014\u001a(~GU\u0007LUn P\u000b\u001d18]\u0000W\u001b9\u0007\u001d\b\u000f\u0018jzMT\t\u0010U";
      b[26] = "B\u0014\u0005R\"m\u001e\u0007S/ա\n__^JaaCP\n";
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
               var12 = b(651066743663928L, 0L);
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
               var23 = b(651066743663928L, 0L);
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
               var23 = b(651066743663928L, 0L);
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
         if (var8 != 'j' && var8 != 'Y' && var8 != 'T' && var8 != 223) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_59A8F5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
