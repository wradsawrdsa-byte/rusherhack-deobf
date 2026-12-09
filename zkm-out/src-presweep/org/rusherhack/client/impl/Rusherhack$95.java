package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;

public final class Rusherhack$95 extends ClickableImpl {
   private double Ă;
   public final double Module_8131F5;
   public final Ϟ Module_0FEF57;
   private boolean ResizeableWindowImpl4;
   private static final long a = 83075480654131L;
   private static final long c;

   public Rusherhack$95(Չ param1, double param2, Չ param4, Ϟ param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/ClickableImpl.Rusherhack$105 ()Z
      // 03: istore 8
      // 05: aload 0
      // 06: aload 5
      // 08: astore 0
      // 09: astore 5
      // 0b: aload 5
      // 0d: dup
      // 0e: aload 0
      // 0f: dup_x2
      // 10: aload 5
      // 12: dup_x2
      // 13: bipush 3
      // 14: bipush 4
      // 15: iand
      // 16: aload 5
      // 18: aload 1
      // 19: dload 2
      // 1a: aload 4
      // 1c: invokespecial org/rusherhack/client/impl/ClickableImpl.<init> (Lorg/rusherhack/client/impl/Չ;DLorg/rusherhack/client/impl/Չ;)V
      // 1f: bipush 1
      // 20: dup
      // 21: pop2
      // 22: istore 13
      // 24: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 27: iload 13
      // 29: putfield org/rusherhack/client/impl/Rusherhack$95.ResizeableWindowImpl4 Z
      // 2c: putfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 2f: checkcast org/rusherhack/client/impl/ClickableImpl
      // 32: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 35: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 38: ldc2_w 2.0
      // 3b: dsub
      // 3c: dstore 14
      // 3e: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 41: dload 14
      // 43: putfield org/rusherhack/client/impl/Rusherhack$95.Ă D
      // 46: iload 8
      // 48: ifne 90
      // 4b: getstatic org/rusherhack/client/impl/Ϟ.ALPHA Lorg/rusherhack/client/impl/Ϟ;
      // 4e: if_acmpeq 79
      // 51: aload 5
      // 53: dup
      // 54: checkcast org/rusherhack/client/impl/ClickableImpl
      // 57: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 5a: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 5d: ldc2_w 4.0
      // 60: dsub
      // 61: ldc2_w 3.0
      // 64: ddiv
      // 65: dstore 16
      // 67: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 6a: dload 16
      // 6c: putfield org/rusherhack/client/impl/Rusherhack$95.Ă D
      // 6f: goto 79
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 5
      // 7b: iload 8
      // 7d: ifne e9
      // 80: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 83: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 86: goto 90
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 93: lookupswitch 84 2 1 25 2 61
      // ac: aload 5
      // ae: goto b8
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: bipush 0
      // b9: ifne b8
      // bc: dup
      // bd: checkcast org/rusherhack/client/impl/Rusherhack$95
      // c0: getfield org/rusherhack/client/impl/Rusherhack$95.Ă D
      // c3: dconst_1
      // c4: dadd
      // c5: d2i
      // c6: iload 8
      // c8: ifne b9
      // cb: i2d
      // cc: putfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // cf: return
      // d0: aload 5
      // d2: dup
      // d3: checkcast org/rusherhack/client/impl/Rusherhack$95
      // d6: getfield org/rusherhack/client/impl/Rusherhack$95.Ă D
      // d9: ldc2_w 2.0
      // dc: dmul
      // dd: ldc2_w 2.0
      // e0: dadd
      // e1: d2i
      // e2: i2d
      // e3: putfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // e6: return
      // e7: aload 5
      // e9: dconst_0
      // ea: putfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // ed: return
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/ClickableImpl.З ()Z
      // 03: aload 0
      // 04: checkcast org/rusherhack/client/impl/ClickableImpl
      // 07: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0a: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.EventImpl11 ()D
      // 0d: aload 0
      // 0e: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 11: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 14: dadd
      // 15: dstore 8
      // 17: istore 7
      // 19: dload 1
      // 1a: dload 8
      // 1c: dcmpl
      // 1d: iload 7
      // 1f: ifeq cb
      // 22: iflt c7
      // 25: goto 2f
      // 28: checkcast net/minecraft/class_151
      // 2b: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e: athrow
      // 2f: dload 1
      // 30: dload 8
      // 32: aload 0
      // 33: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 36: dadd
      // 37: dcmpg
      // 38: iload 7
      // 3a: ifeq cb
      // 3d: goto 47
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: ifgt c7
      // 4a: goto 54
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: dload 3
      // 55: aload 0
      // 56: checkcast org/rusherhack/client/impl/ClickableImpl
      // 59: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 5c: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 5f: aload 0
      // 60: checkcast org/rusherhack/client/impl/ClickableImpl
      // 63: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 66: dadd
      // 67: dcmpl
      // 68: iload 7
      // 6a: ifeq cb
      // 6d: goto 77
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: iflt c7
      // 7a: goto 84
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: dload 3
      // 85: aload 0
      // 86: checkcast org/rusherhack/client/impl/ClickableImpl
      // 89: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 8c: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 8f: aload 0
      // 90: checkcast org/rusherhack/client/impl/ClickableImpl
      // 93: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 96: dadd
      // 97: aload 0
      // 98: invokestatic org/rusherhack/client/impl/Rusherhack$95.ƣ ()D
      // 9b: dadd
      // 9c: dcmpg
      // 9d: iload 7
      // 9f: ifeq cb
      // a2: goto ac
      // a5: checkcast net/minecraft/class_151
      // a8: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ab: athrow
      // ac: ifgt c7
      // af: goto b9
      // b2: checkcast net/minecraft/class_151
      // b5: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b8: athrow
      // b9: bipush 3
      // ba: bipush 5
      // bb: iand
      // bc: dup
      // bd: dup
      // be: pop2
      // bf: ireturn
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: bipush 0
      // c8: bipush 1
      // c9: dup
      // ca: pop2
      // cb: ireturn
   }

   @Override
   public double ƣ() {
      return 6.0;
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/ClickableImpl.Rusherhack$105 ()Z
      // 003: istore 8
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: dup
      // 00b: dup_x1
      // 00c: invokestatic org/rusherhack/client/impl/ClickableImpl.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 00f: astore 0
      // 010: checkcast org/rusherhack/client/impl/ClickableImpl
      // 013: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 016: checkcast org/rusherhack/client/impl/Չ
      // 019: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 01c: astore 4
      // 01e: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 021: getfield org/rusherhack/client/impl/Rusherhack$95.ResizeableWindowImpl4 Z
      // 024: iload 8
      // 026: ifne 079
      // 029: ifeq 072
      // 02c: goto 036
      // 02f: checkcast net/minecraft/class_151
      // 032: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 035: athrow
      // 036: aload 4
      // 038: invokestatic org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 03b: iload 8
      // 03d: ifne 079
      // 040: goto 04a
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: ifeq 072
      // 04d: goto 057
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: aload 1
      // 058: bipush 5
      // 059: bipush 3
      // 05a: ishr
      // 05b: bipush 1
      // 05c: dup
      // 05d: pop2
      // 05e: istore 19
      // 060: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 063: iload 19
      // 065: putfield org/rusherhack/client/impl/Rusherhack$95.ResizeableWindowImpl4 Z
      // 068: goto 072
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 1
      // 073: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 076: getfield org/rusherhack/client/impl/Rusherhack$95.ResizeableWindowImpl4 Z
      // 079: iload 8
      // 07b: ifne 134
      // 07e: ifeq 12e
      // 081: goto 08b
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: aload 1
      // 08c: checkcast org/rusherhack/client/impl/ClickableImpl
      // 08f: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 092: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.EventImpl11 ()D
      // 095: aload 1
      // 096: dup_x2
      // 097: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 09a: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 09d: dadd
      // 09e: dstore 9
      // 0a0: dload 2
      // 0a1: dload 9
      // 0a3: dsub
      // 0a4: dconst_0
      // 0a5: aload 1
      // 0a6: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 0a9: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 0ac: dup2
      // 0ad: dstore 11
      // 0af: aload 1
      // 0b0: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 0b3: ddiv
      // 0b4: ldc2_w 255.0
      // 0b7: dmul
      // 0b8: dstore 13
      // 0ba: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 0bd: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 0c0: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 0c3: tableswitch 97 0 3 29 62 74 89
      // 0e0: aload 4
      // 0e2: goto 0ec
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: bipush 0
      // 0ed: ifne 119
      // 0f0: dload 13
      // 0f2: d2i
      // 0f3: invokestatic org/rusherhack/client/api/setting/ColorSetting.setRed (I)V
      // 0f6: aload 1
      // 0f7: goto 125
      // 0fa: checkcast net/minecraft/class_151
      // 0fd: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 100: athrow
      // 101: aload 4
      // 103: dload 13
      // 105: d2i
      // 106: invokestatic org/rusherhack/client/api/setting/ColorSetting.setGreen (I)V
      // 109: aload 1
      // 10a: goto 125
      // 10d: aload 4
      // 10f: dload 13
      // 111: d2i
      // 112: invokestatic org/rusherhack/client/api/setting/ColorSetting.setBlue (I)V
      // 115: aload 1
      // 116: goto 125
      // 119: goto 0ec
      // 11c: aload 4
      // 11e: dload 13
      // 120: d2i
      // 121: invokestatic org/rusherhack/client/api/setting/ColorSetting.setAlpha (I)V
      // 124: aload 1
      // 125: checkcast org/rusherhack/client/impl/ClickableImpl
      // 128: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 12b: invokestatic org/rusherhack/client/impl/Չ.Rusherhack$47 ()V
      // 12e: getstatic java/awt/Color.BLACK Ljava/awt/Color;
      // 131: invokestatic java/awt/Color.getRGB ()I
      // 134: istore 9
      // 136: bipush 3
      // 137: bipush 2
      // 138: ishr
      // 139: bipush 1
      // 13a: dup
      // 13b: pop2
      // 13c: istore 10
      // 13e: aload 1
      // 13f: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 142: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 145: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 148: tableswitch 144 0 3 32 58 70 85
      // 168: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 16b: goto 175
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: bipush 0
      // 176: ifne 19a
      // 179: invokestatic java/awt/Color.getRGB ()I
      // 17c: istore 10
      // 17e: aload 0
      // 17f: goto 1d9
      // 182: getstatic java/awt/Color.GREEN Ljava/awt/Color;
      // 185: invokestatic java/awt/Color.getRGB ()I
      // 188: istore 10
      // 18a: aload 0
      // 18b: goto 1d9
      // 18e: getstatic java/awt/Color.BLUE Ljava/awt/Color;
      // 191: invokestatic java/awt/Color.getRGB ()I
      // 194: istore 10
      // 196: aload 0
      // 197: goto 1d9
      // 19a: goto 175
      // 19d: new java/awt/Color
      // 1a0: dup
      // 1a1: bipush 1
      // 1a2: dup
      // 1a3: pop2
      // 1a4: bipush 1
      // 1a5: dup
      // 1a6: pop2
      // 1a7: bipush 3
      // 1a8: bipush 5
      // 1a9: iand
      // 1aa: dup
      // 1ab: dup_x1
      // 1ac: dup_x2
      // 1ad: dup
      // 1ae: pop2
      // 1af: bipush 3
      // 1b0: bipush 3
      // 1b1: ixor
      // 1b2: bipush 1
      // 1b3: dup
      // 1b4: pop2
      // 1b5: invokespecial java/awt/Color.<init> (IIII)V
      // 1b8: invokestatic java/awt/Color.getRGB ()I
      // 1bb: istore 9
      // 1bd: aload 4
      // 1bf: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 1c2: getstatic org/rusherhack/client/impl/Rusherhack$95.c J
      // 1c5: l2i
      // 1c6: bipush 1
      // 1c7: dup
      // 1c8: pop2
      // 1c9: istore 20
      // 1cb: checkcast java/awt/Color
      // 1ce: iload 20
      // 1d0: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;I)Ljava/awt/Color;
      // 1d3: invokestatic java/awt/Color.getRGB ()I
      // 1d6: istore 10
      // 1d8: aload 0
      // 1d9: aload 1
      // 1da: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 1dd: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 1e0: aload 1
      // 1e1: checkcast org/rusherhack/client/impl/ClickableImpl
      // 1e4: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 1e7: aload 1
      // 1e8: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 1eb: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 1ee: aload 1
      // 1ef: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 1f2: dadd
      // 1f3: aload 1
      // 1f4: checkcast org/rusherhack/client/impl/ClickableImpl
      // 1f7: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 1fa: aload 1
      // 1fb: invokestatic org/rusherhack/client/impl/Rusherhack$95.ƣ ()D
      // 1fe: dadd
      // 1ff: invokestatic org/rusherhack/client/api/render/IScissorable.scissorBox (DDDD)V
      // 202: aload 1
      // 203: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 206: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 209: getstatic org/rusherhack/client/impl/Ϟ.ALPHA Lorg/rusherhack/client/impl/Ϟ;
      // 20c: invokestatic org/rusherhack/client/impl/Ϟ.equals (Ljava/lang/Object;)Z
      // 20f: iload 8
      // 211: ifne 373
      // 214: ifeq 338
      // 217: goto 221
      // 21a: checkcast net/minecraft/class_151
      // 21d: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 220: athrow
      // 221: bipush 3
      // 222: bipush 2
      // 223: ishr
      // 224: bipush 1
      // 225: dup
      // 226: pop2
      // 227: dup
      // 228: istore 11
      // 22a: i2d
      // 22b: aload 1
      // 22c: invokestatic org/rusherhack/client/impl/Rusherhack$95.ƣ ()D
      // 22f: dcmpg
      // 230: ifge 338
      // 233: iload 11
      // 235: bipush 3
      // 236: bipush 1
      // 237: dup
      // 238: pop2
      // 239: idiv
      // 23a: bipush 2
      // 23b: bipush 1
      // 23c: dup
      // 23d: pop2
      // 23e: irem
      // 23f: iload 8
      // 241: ifne 37f
      // 244: goto 24e
      // 247: checkcast net/minecraft/class_151
      // 24a: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24d: athrow
      // 24e: iload 8
      // 250: ifne 27b
      // 253: goto 25d
      // 256: checkcast net/minecraft/class_151
      // 259: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25c: athrow
      // 25d: ifne 27a
      // 260: goto 26a
      // 263: checkcast net/minecraft/class_151
      // 266: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 269: athrow
      // 26a: bipush 3
      // 26b: bipush 1
      // 26c: ishr
      // 26d: dup
      // 26e: dup
      // 26f: pop2
      // 270: goto 27e
      // 273: checkcast net/minecraft/class_151
      // 276: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 279: athrow
      // 27a: bipush 0
      // 27b: bipush 1
      // 27c: dup
      // 27d: pop2
      // 27e: istore 12
      // 280: bipush 2
      // 281: bipush 5
      // 282: iand
      // 283: bipush 1
      // 284: dup
      // 285: pop2
      // 286: dup
      // 287: istore 13
      // 289: i2d
      // 28a: aload 1
      // 28b: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 28e: dcmpg
      // 28f: ifge 330
      // 292: iload 13
      // 294: bipush 3
      // 295: bipush 1
      // 296: dup
      // 297: pop2
      // 298: idiv
      // 299: bipush 2
      // 29a: bipush 1
      // 29b: dup
      // 29c: pop2
      // 29d: irem
      // 29e: iload 12
      // 2a0: iload 8
      // 2a2: ifne 371
      // 2a5: goto 2af
      // 2a8: checkcast net/minecraft/class_151
      // 2ab: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ae: athrow
      // 2af: iload 8
      // 2b1: ifne 2dc
      // 2b4: goto 2be
      // 2b7: checkcast net/minecraft/class_151
      // 2ba: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bd: athrow
      // 2be: ifeq 2db
      // 2c1: goto 2cb
      // 2c4: checkcast net/minecraft/class_151
      // 2c7: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ca: athrow
      // 2cb: bipush 3
      // 2cc: bipush 1
      // 2cd: ishr
      // 2ce: dup
      // 2cf: dup
      // 2d0: pop2
      // 2d1: goto 2df
      // 2d4: checkcast net/minecraft/class_151
      // 2d7: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2da: athrow
      // 2db: bipush 0
      // 2dc: bipush 1
      // 2dd: dup
      // 2de: pop2
      // 2df: if_icmpne 2f2
      // 2e2: getstatic java/awt/Color.LIGHT_GRAY Ljava/awt/Color;
      // 2e5: invokestatic java/awt/Color.getRGB ()I
      // 2e8: goto 2f8
      // 2eb: checkcast net/minecraft/class_151
      // 2ee: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f1: athrow
      // 2f2: getstatic java/awt/Color.WHITE Ljava/awt/Color;
      // 2f5: invokestatic java/awt/Color.getRGB ()I
      // 2f8: istore 14
      // 2fa: aload 0
      // 2fb: iload 13
      // 2fd: i2d
      // 2fe: aload 1
      // 2ff: checkcast org/rusherhack/client/impl/ClickableImpl
      // 302: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 305: iload 11
      // 307: i2d
      // 308: dadd
      // 309: ldc2_w 3.0
      // 30c: iload 12
      // 30e: ifeq 320
      // 311: ldc2_w 4.0
      // 314: iload 14
      // 316: goto 325
      // 319: checkcast net/minecraft/class_151
      // 31c: invokestatic org/rusherhack/client/impl/Rusherhack$95.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31f: athrow
      // 320: ldc2_w 3.0
      // 323: iload 14
      // 325: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 328: iinc 13 3
      // 32b: iload 13
      // 32d: goto 289
      // 330: iinc 11 3
      // 333: iload 11
      // 335: goto 22a
      // 338: aload 0
      // 339: aload 1
      // 33a: aload 0
      // 33b: invokestatic org/rusherhack/client/api/render/IScissorable.popScissorBox ()V
      // 33e: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 341: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 344: aload 1
      // 345: checkcast org/rusherhack/client/impl/ClickableImpl
      // 348: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 34b: aload 1
      // 34c: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 34f: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 352: aload 1
      // 353: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 356: dadd
      // 357: aload 1
      // 358: checkcast org/rusherhack/client/impl/ClickableImpl
      // 35b: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 35e: aload 1
      // 35f: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 362: aload 1
      // 363: invokestatic org/rusherhack/client/impl/Rusherhack$95.ƣ ()D
      // 366: iload 9
      // 368: iload 10
      // 36a: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawGradientRectangle (DDDDDDII)V
      // 36d: bipush 3
      // 36e: bipush 3
      // 36f: ixor
      // 370: bipush 1
      // 371: dup
      // 372: pop2
      // 373: istore 11
      // 375: aload 1
      // 376: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 379: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 37c: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 37f: tableswitch 76 0 3 29 44 55 69
      // 39c: aload 4
      // 39e: bipush 0
      // 39f: ifne 3c1
      // 3a2: invokestatic org/rusherhack/client/api/setting/ColorSetting.getRed ()I
      // 3a5: istore 11
      // 3a7: aload 1
      // 3a8: goto 3cc
      // 3ab: aload 4
      // 3ad: invokestatic org/rusherhack/client/api/setting/ColorSetting.getGreen ()I
      // 3b0: istore 11
      // 3b2: aload 1
      // 3b3: goto 3cc
      // 3b6: aload 4
      // 3b8: invokestatic org/rusherhack/client/api/setting/ColorSetting.getBlue ()I
      // 3bb: istore 11
      // 3bd: aload 1
      // 3be: goto 3cc
      // 3c1: goto 39e
      // 3c4: aload 4
      // 3c6: invokestatic org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // 3c9: istore 11
      // 3cb: aload 1
      // 3cc: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 3cf: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 3d2: iload 11
      // 3d4: i2f
      // 3d5: ldc 255.0
      // 3d7: fdiv
      // 3d8: f2d
      // 3d9: aload 1
      // 3da: invokestatic org/rusherhack/client/impl/Rusherhack$95.RichTextView$2 ()D
      // 3dd: dmul
      // 3de: dadd
      // 3df: dstore 12
      // 3e1: aload 0
      // 3e2: dload 12
      // 3e4: ldc2_w 0.75
      // 3e7: dsub
      // 3e8: aload 1
      // 3e9: checkcast org/rusherhack/client/impl/ClickableImpl
      // 3ec: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 3ef: dconst_1
      // 3f0: ldc2_w 6.0
      // 3f3: bipush -1
      // 3f4: bipush 1
      // 3f5: dup
      // 3f6: pop2
      // 3f7: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 3fa: return
   }

   @Override
   public double RichTextView$2() {
      return this.Ă;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      Rusherhack$95 var13 = this;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var12 = var10001;
      var13.ResizeableWindowImpl4 = (var12 != 0);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var13 = var5;
      Rusherhack$95 var14 = this;
      int var15 = 3 & 5;
      int var12 = 5 >> 2;
      var14.ResizeableWindowImpl4 = (var12 != 0);
      var14.mouseClicked(var1, var3, var13);
      boolean var10002 = true;
      return (var15 != 0);
   }

   static {
      long var0 = a ^ 47107534274317L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6255612014265402510L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
