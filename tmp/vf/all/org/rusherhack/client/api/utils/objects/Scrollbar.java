package org.rusherhack.client.api.utils.objects;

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
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Scrollbar {
   private double Ť;
   private final Animation ɶ;
   private double ǧ;
   private static int[] ʁ;
   private static final long a = C_D10D50.a(-7542254157010141831L, -8533006604024983251L, MethodHandles.lookup().lookupClass()).a(114731516029009L);
   private static final Object[] b = new Object[31];
   private static final String[] c = new String[31];

   public double getRenderHeight(double var1, double var3, double var5) {
      var1 /= var3;
      return var5 * var1;
   }

   public void scroll(double var1) {
      long var3 = a ^ 82093040464174L;
      int var10002 = 4 ^ 5;
      int var10004 = 4 ^ 5;
      long var10003 = -8295704370110060800L;
      this.scroll(var1, (boolean)var10002);
   }

   public Scrollbar(Animation var1) {
      long var2 = a ^ 29753213843246L;
      super();
      long var10006 = -8440694286431922299L;
      this.ǧ = 0.0;
      long var10004 = -8440142329450216866L;
      this.Ť = 0.0;
      this.ɶ = var1;
   }

   public void scroll(double param1, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/Scrollbar.a J
      // 03: ldc2_w 16568456999242
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 916831022171283900
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: iload 3
      // 17: istore 0
      // 18: astore 3
      // 19: aload 6
      // 1b: ifnonnull a8
      // 1e: iload 0
      // 1f: ifeq 7a
      // 22: goto 33
      // 25: ldc2_w 917106164818544108
      // 28: lload 4
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 3
      // 34: dup
      // 35: dup
      // 36: ldc2_w 917189897601827898
      // 39: lload 4
      // 3b: pop2
      // 3c: pop2
      // 3d: getfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // 40: dload 1
      // 41: dadd
      // 42: ldc2_w 917189897601827898
      // 45: lload 4
      // 47: pop2
      // 48: pop2
      // 49: putfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // 4c: ldc2_w 917345051816333574
      // 4f: lload 4
      // 51: pop2
      // 52: pop2
      // 53: getfield org/rusherhack/client/api/utils/objects/Scrollbar.ɶ Lorg/rusherhack/core/animation/Animation;
      // 56: ldc2_w 917019158593807875
      // 59: lload 4
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/core/animation/Animation.restart ()Lorg/rusherhack/core/animation/Animation;
      // 60: ldc2_w 916545644951913930
      // 63: lload 4
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/core/animation/Animation.play ()Lorg/rusherhack/core/animation/Animation;
      // 6a: pop
      // 6b: return
      // 6c: ldc2_w 917106164818544108
      // 6f: lload 4
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: aload 3
      // 7b: dup
      // 7c: dup_x1
      // 7d: dup
      // 7e: ldc2_w 916681925388521953
      // 81: lload 4
      // 83: pop2
      // 84: pop2
      // 85: getfield org/rusherhack/client/api/utils/objects/Scrollbar.ǧ D
      // 88: dload 1
      // 89: dadd
      // 8a: ldc2_w 916681925388521953
      // 8d: lload 4
      // 8f: pop2
      // 90: pop2
      // 91: putfield org/rusherhack/client/api/utils/objects/Scrollbar.ǧ D
      // 94: ldc2_w 916681925388521953
      // 97: lload 4
      // 99: pop2
      // 9a: pop2
      // 9b: getfield org/rusherhack/client/api/utils/objects/Scrollbar.ǧ D
      // 9e: ldc2_w 917189897601827898
      // a1: lload 4
      // a3: pop2
      // a4: pop2
      // a5: putfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // a8: return
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/Scrollbar.a J
      // 03: ldc2_w 50312358506016
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 3
      // 0f: ixor
      // 10: bipush 2
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 3
      // 14: ishl
      // 15: bipush 4
      // 16: ixor
      // 17: bipush 4
      // 18: dup
      // 19: ishl
      // 1a: bipush 2
      // 1b: bipush 5
      // 1c: ixor
      // 1d: bipush 3
      // 1e: bipush 1
      // 1f: ishr
      // 20: ishl
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -3183652414856798715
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
      // 50: ldc2_w -3182458808953068836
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
      // 68: ldc2_w -3184020879333172602
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 3
      // 76: aload 5
      // 78: iload 0
      // 79: iinc 0 -1
      // 7c: dup_x1
      // 7d: ldc2_w -3182458808953068836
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
      // 8f: ldc2_w -3184020879333172602
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: new java/lang/String
      // 9f: dup
      // a0: aload 3
      // a1: invokespecial java/lang/String.<init> ([C)V
      // a4: areturn
   }

   public double getScrollOffset() {
      long var1 = a ^ 86180222295684L;
      long var10001 = 2555498301813882415L;
      return this.ǧ;
   }

   public void update() {
      long var1 = a ^ 64980336723297L;
      long var10001 = 4076240704777449489L;
      double var3 = this.Ť;
      long var10003 = 4076744278965020106L;
      double var10002 = this.ǧ;
      long var10004 = 4075797786638198061L;
      var10004 = 4076526889578295394L;
      double var6 = this.ɶ.get();
      var10004 = 4076678974925631016L;
      double var4 = MathUtils.interpolate(var3, var10002, var6);
      long var5 = 4076744278965020106L;
      this.ǧ = var4;
   }

   public void clamp(boolean param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/Scrollbar.a J
      // 03: ldc2_w 125791660798162
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: iload 1
      // 0b: istore 0
      // 0c: astore 1
      // 0d: ldc2_w -8277262568428642268
      // 10: lload 6
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 17: aload 1
      // 18: ldc2_w -8276773735829224030
      // 1b: lload 6
      // 1d: pop2
      // 1e: pop2
      // 1f: getfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // 22: dload 2
      // 23: dload 4
      // 25: ldc2_w -8277009075994410592
      // 28: lload 6
      // 2a: pop2
      // 2b: pop2
      // 2c: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 2f: dstore 9
      // 31: astore 8
      // 33: aload 8
      // 35: ifnonnull b1
      // 38: iload 0
      // 39: ifeq 8c
      // 3c: goto 4d
      // 3f: ldc2_w -8276971478551165836
      // 42: lload 6
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: aload 1
      // 4e: dup
      // 4f: dup_x1
      // 50: dload 9
      // 52: ldc2_w -8276773735829224030
      // 55: lload 6
      // 57: pop2
      // 58: pop2
      // 59: putfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // 5c: ldc2_w -8277396061560876935
      // 5f: lload 6
      // 61: pop2
      // 62: pop2
      // 63: getfield org/rusherhack/client/api/utils/objects/Scrollbar.ǧ D
      // 66: dload 2
      // 67: dload 4
      // 69: ldc2_w -8277009075994410592
      // 6c: lload 6
      // 6e: pop2
      // 6f: pop2
      // 70: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 73: ldc2_w -8277396061560876935
      // 76: lload 6
      // 78: pop2
      // 79: pop2
      // 7a: putfield org/rusherhack/client/api/utils/objects/Scrollbar.ǧ D
      // 7d: return
      // 7e: ldc2_w -8276971478551165836
      // 81: lload 6
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: aload 1
      // 8d: dload 9
      // 8f: aload 1
      // 90: ldc2_w -8276773735829224030
      // 93: lload 6
      // 95: pop2
      // 96: pop2
      // 97: getfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // 9a: ldc2_w 0.15
      // 9d: ldc2_w -8277602246706046053
      // a0: lload 6
      // a2: pop2
      // a3: pop2
      // a4: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // a7: ldc2_w -8276773735829224030
      // aa: lload 6
      // ac: pop2
      // ad: pop2
      // ae: putfield org/rusherhack/client/api/utils/objects/Scrollbar.Ť D
      // b1: return
   }

   public void setScrollOffset(double var1) {
      long var3 = a ^ 16148277505901L;
      long var10002 = 5953058199333771805L;
      this.Ť = var1;
   }

   public double getRenderOffset(double var1, double var3) {
      long var5 = a ^ 98274100601661L;
      long var10004 = 2220163091480950409L;
      return this.getRenderOffset(var1, var3, var1);
   }

   public double getRenderHeight(double var1, double var3) {
      long var5 = a ^ 25567085736372L;
      long var10004 = 5494899205632156390L;
      return this.getRenderHeight(var1, var3, var1);
   }

   public double getRenderOffset(double var1, double var3, double var5) {
      long var7 = a ^ 3853829912723L;
      var3 = var1 / var3;
      long var10001 = -4223890696784177096L;
      var3 = this.ǧ * var3;
      var1 = var5 / var1;
      return var3 * var1;
   }

   public static void ȸ(int[] var0) {
      ʁ = var0;
   }

   public static int[] ɛ() {
      return ʁ;
   }

   static {
      long var0 = a ^ 22388123807293L;
      a();
      long var10000 = -3184523810088245238L;
      if (ɛ() == null) {
         a<"ü">(new int[4], -3184619938117126994L, var0);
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
               case 0 -> 19;
               case 1 -> 4;
               case 2 -> 15;
               case 3 -> 43;
               case 4 -> 23;
               case 5 -> 58;
               case 6 -> 56;
               case 7 -> 28;
               case 8 -> 9;
               case 9 -> 30;
               case 10 -> 16;
               case 11 -> 21;
               case 12 -> 48;
               case 13 -> 11;
               case 14 -> 1;
               case 15 -> 24;
               case 16 -> 31;
               case 17 -> 20;
               case 18 -> 10;
               case 19 -> 50;
               case 20 -> 25;
               case 21 -> 18;
               case 22 -> 0;
               case 23 -> 55;
               case 24 -> 6;
               case 25 -> 17;
               case 26 -> 34;
               case 27 -> 13;
               case 28 -> 12;
               case 29 -> 29;
               case 30 -> 51;
               case 31 -> 7;
               case 32 -> 32;
               case 33 -> 57;
               case 34 -> 38;
               case 35 -> 44;
               case 36 -> 41;
               case 37 -> 3;
               case 38 -> 46;
               case 39 -> 26;
               case 40 -> 22;
               case 41 -> 54;
               case 42 -> 63;
               case 43 -> 33;
               case 44 -> 62;
               case 45 -> 5;
               case 46 -> 14;
               case 47 -> 52;
               case 48 -> 60;
               case 49 -> 36;
               case 50 -> 27;
               case 51 -> 42;
               case 52 -> 8;
               case 53 -> 53;
               case 54 -> 47;
               case 55 -> 45;
               case 56 -> 2;
               case 57 -> 39;
               case 58 -> 49;
               case 59 -> 35;
               case 60 -> 40;
               case 61 -> 61;
               case 62 -> 37;
               default -> 59;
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
      b[0] = "S`C1;ZXoR~FBKh[7";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = char.class;
      c[2] = "java/lang/Character";
      b[3] = "AZ\u00193tG]@\u001bonSMCP~j[KF\n3gBG\u0006\u000bio^]\u0006\u0011\u007flWM\\\r3UQ\\G\u0012qdS\\";
      b[4] = "lb1k\u0004~lb&7\bqv)&)\bdqXtpX";
      b[5] = "\u0002sw_7D\u001eiu\u0003-P\u000ej>\u0012*C\b/e\u0005,]\u001e/]\u00101Y8uy\u001d6";
      b[6] = double.class;
      c[6] = "java/lang/Double";
      b[7] = "6c\t\u001b/\u001d*y\u000bG5\t:z@V1\u0001<\u007f\u001a\u001b<\u00180?\u001bA4\u0004*?\u0001W7\r:e\u001d\u001b\r\u00048h\u000bG\u0014\u0006)d\u001a";
      b[8] = ":5";
      b[9] = "mY";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "}~\u0006f-Vad\u0004:7BqgO+0Qw\"\u0000&6Nsx\b'1\rSb\b%>W{c\u000f";
      b[12] = boolean.class;
      c[12] = "java/lang/Boolean";
      b[13] = "ElwXfKNcf\u0017\u0007EEhbM";
      b[14] = "\u001dkH(\u0005\u0019\u001coGe<\u001cJmsxZ\u001fJkix]\u001cGm))S\u001f\u0018|Be\u0007\u001a@\u0011\u0015zPLJzY.U\u0014'-Fy\u0003\u001eLa\u0012|[s\u001b~E*Q\u0018W*@r<";
      b[15] = ".!j!H\ry'i\u001b]\u000e)`Og6\u0010\u007f|~{G\u000e.}\u0006\"T\u001f&x{dP\rq\u001a";
      b[16] = "~\u000ff\u0006GW\"Vq\u0002*]#\u0017b\u0016R[!\u0002s\u0001*\u0000*\u00070\u0001AL~\u0002hl\u0016S)Tb\u0007Z\u0007,\f\u000fPEPz\u0006d\u001c\u0011U\"k3\u0003F\u0003(\u0000\u007fWC[E";
      b[17] = "uD\n,<\u0004,\u0004\n,\u0003\u001f.V\u000bJ<\u001c:YE)e\\:Yz";
      b[18] = "`qPq\u001b~au_<\"{7wk!Dx7qv\"Lo7w1pMxefZ<\u0019}=\u000b\r#N+7`AwKsZ7^ \u001dy1{\n%E\u0014fd]sO\u007f*0X+\"";
      b[19] = "\u0015\u0018@\u001a#W\u0014\u001cOW\u001aǒ/^NK%PD\u0012\u001aN}";
      b[20] = "^\u000b&7QH_\u000f)zhɱdOvhV\u001dU\r-oV\"";
      b[21] = "rP}\u001e\u001et1\u0000xI/ԘOP{\u0018\u0015;,\u0007}\u001b/";
      b[22] = "rf=y\u0003u+&=y<l f1vFjM\"6oZ).{voZ\u0016";
      b[23] = "L\u0002\u0007\u0004A1\u0015B\u0007\u0004~=\u001e\u0005w^\u0011>L\u0014\u001c\u0012E;\u0014y";
      b[24] = "\u0002r\u0019~g\u000e^+\u000ez\n\u000e]\u007f\u0015l\nYVzOya\u0015\u0002\u007f\u0017\u00146\nU)\u001d\u007fz^Pqp(e\t\u0006{\u001bd1\f^\u0016L{fZT}\u0000/c\u00029";
      b[25] = "Du8\u00137&Eq7^\u000e%~45K\u007f&OufTuLEc<_d}\u00040#U\u000e";
      b[26] = "_xV\\>D^|Y\u0011\u0007Ȟe<\u0006\u00039\u0011T~]\u00049.Zf\\\u000e{\u001e\u0018~ZZ\u0007";
      b[27] = "Y\u0004[p\\\u0000X\u0000T=eĆcBU!Z\u0007\b\u000e\u0001$\u0002";
      b[28] = "hP\u0004E~+?V\u0007\u007fd%`\u0004\u0014\u001f\u000069\r\u0010\u001fq(h\fh";
      b[29] = "j0\u001fA\u0018Jk4\u0010\f!ɞPu\u0005\fG\u001f3,E\fG";
      b[30] = "'>.C\u0012F&:!\u000e+Wv>(\u001aO,!+#AFGm\u007f&\u0019+\u001cd/$\u001aG\u001dv;\u007f~\u0014Hv+3NVPp\u007fO";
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
               var12 = b(969604196297267L, 0L);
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
               var23 = b(969604196297267L, 0L);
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
               var23 = b(969604196297267L, 0L);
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
         if (var8 != 'j' && var8 != 239 && var8 != 195 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 252) {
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
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/Scrollbar" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
