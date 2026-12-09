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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_E960F5 extends C_204AD9 {
   private boolean Ʒ;
   private float Ĭ;
   private static final long a = C_D10D50.a(-4174540340310129925L, -4956049148625626324L, MethodHandles.lookup().lookupClass()).a(115656021848215L);
   private static final Object[] c = new Object[36];
   private static final String[] e = new String[36];

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E960F5.a J
      // 003: ldc2_w 27120848381980
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6245144001032192059
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: dup
      // 01b: dup_x1
      // 01c: ldc2_w -6244781669817864319
      // 01f: lload 6
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/impl/C_204AD9.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 026: astore 0
      // 027: ldc2_w -6244912562483784963
      // 02a: lload 6
      // 02c: pop2
      // 02d: pop2
      // 02e: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 031: ldc2_w -6244416751023555868
      // 034: lload 6
      // 036: pop2
      // 037: pop2
      // 038: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 03b: astore 4
      // 03d: ldc2_w -6244255651537364232
      // 040: lload 6
      // 042: pop2
      // 043: pop2
      // 044: getfield org/rusherhack/client/impl/C_E960F5.Ʒ Z
      // 047: iload 8
      // 049: ifeq 0c3
      // 04c: ifeq 0b8
      // 04f: goto 060
      // 052: ldc2_w -6244829909772772520
      // 055: lload 6
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: aload 4
      // 062: ldc2_w -6245049128139470695
      // 065: lload 6
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 06c: iload 8
      // 06e: ifeq 0c3
      // 071: goto 082
      // 074: ldc2_w -6244829909772772520
      // 077: lload 6
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: ifeq 0b8
      // 085: goto 096
      // 088: ldc2_w -6244829909772772520
      // 08b: lload 6
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 1
      // 097: bipush 3
      // 098: bipush 4
      // 099: iand
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: ldc2_w -6244255651537364232
      // 0a0: lload 6
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: putfield org/rusherhack/client/impl/C_E960F5.Ʒ Z
      // 0a7: goto 0b8
      // 0aa: ldc2_w -6244829909772772520
      // 0ad: lload 6
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: aload 1
      // 0b9: ldc2_w -6244255651537364232
      // 0bc: lload 6
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getfield org/rusherhack/client/impl/C_E960F5.Ʒ Z
      // 0c3: iload 8
      // 0c5: ifeq 152
      // 0c8: ifeq 13b
      // 0cb: goto 0dc
      // 0ce: ldc2_w -6244829909772772520
      // 0d1: lload 6
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_151
      // 0d8: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0db: athrow
      // 0dc: aload 4
      // 0de: aload 1
      // 0df: ldc2_w -6244912562483784963
      // 0e2: lload 6
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0e9: ldc2_w -6245292947454080663
      // 0ec: lload 6
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 0f3: dstore 9
      // 0f5: dload 2
      // 0f6: dload 9
      // 0f8: dsub
      // 0f9: dconst_0
      // 0fa: aload 1
      // 0fb: ldc2_w -6243320181469607652
      // 0fe: lload 6
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 105: dconst_1
      // 106: dsub
      // 107: ldc2_w -6244585203076881819
      // 10a: lload 6
      // 10c: pop2
      // 10d: pop2
      // 10e: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 111: dup2
      // 112: dstore 11
      // 114: aload 1
      // 115: ldc2_w -6243320181469607652
      // 118: lload 6
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 11f: ddiv
      // 120: d2f
      // 121: fstore 4
      // 123: aload 1
      // 124: fload 4
      // 126: dup_x1
      // 127: ldc2_w -6245184581004493379
      // 12a: lload 6
      // 12c: pop2
      // 12d: pop2
      // 12e: putfield org/rusherhack/client/impl/C_E960F5.Ĭ F
      // 131: ldc2_w -6243204212747276479
      // 134: lload 6
      // 136: pop2
      // 137: pop2
      // 138: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setHue (F)V
      // 13b: fconst_0
      // 13c: fconst_1
      // 13d: dup
      // 13e: ldc2_w -6244727360560917782
      // 141: lload 6
      // 143: pop2
      // 144: pop2
      // 145: invokestatic java/awt/Color.getHSBColor (FFF)Ljava/awt/Color;
      // 148: ldc2_w -6244629585030595290
      // 14b: lload 6
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual java/awt/Color.getRGB ()I
      // 152: istore 9
      // 154: bipush 3
      // 155: bipush 3
      // 156: ixor
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: dup
      // 15b: istore 10
      // 15d: i2d
      // 15e: aload 1
      // 15f: ldc2_w -6243320181469607652
      // 162: lload 6
      // 164: pop2
      // 165: pop2
      // 166: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 169: dcmpg
      // 16a: ifge 1f1
      // 16d: iload 10
      // 16f: bipush 5
      // 170: bipush 2
      // 171: ishr
      // 172: dup
      // 173: dup
      // 174: pop2
      // 175: iadd
      // 176: i2d
      // 177: aload 1
      // 178: ldc2_w -6243320181469607652
      // 17b: lload 6
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 182: ddiv
      // 183: d2f
      // 184: iload 8
      // 186: ifeq 1fc
      // 189: goto 19a
      // 18c: ldc2_w -6244829909772772520
      // 18f: lload 6
      // 191: pop2
      // 192: pop2
      // 193: checkcast net/minecraft/class_151
      // 196: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 199: athrow
      // 19a: fconst_1
      // 19b: dup
      // 19c: ldc2_w -6244727360560917782
      // 19f: lload 6
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokestatic java/awt/Color.getHSBColor (FFF)Ljava/awt/Color;
      // 1a6: ldc2_w -6244629585030595290
      // 1a9: lload 6
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokevirtual java/awt/Color.getRGB ()I
      // 1b0: istore 11
      // 1b2: aload 0
      // 1b3: iload 10
      // 1b5: i2d
      // 1b6: aload 1
      // 1b7: ldc2_w -6243174686070001246
      // 1ba: lload 6
      // 1bc: pop2
      // 1bd: pop2
      // 1be: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 1c1: iload 10
      // 1c3: i2f
      // 1c4: fconst_1
      // 1c5: fadd
      // 1c6: f2d
      // 1c7: dconst_0
      // 1c8: ldc2_w 1.100000023841858
      // 1cb: aload 1
      // 1cc: ldc2_w -6244366711357425501
      // 1cf: lload 6
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: invokevirtual org/rusherhack/client/impl/C_E960F5.ƣ ()D
      // 1d6: iload 9
      // 1d8: iload 11
      // 1da: iinc 10 1
      // 1dd: dup
      // 1de: istore 9
      // 1e0: ldc2_w -6244517043096301872
      // 1e3: lload 6
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawGradientRectangle (DDDDDDII)V 15
      // 1ec: iload 10
      // 1ee: goto 15d
      // 1f1: aload 1
      // 1f2: ldc2_w -6245302068032999525
      // 1f5: lload 6
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: invokevirtual org/rusherhack/client/impl/C_E960F5.Ν ()F
      // 1fc: f2d
      // 1fd: aload 1
      // 1fe: ldc2_w -6243320181469607652
      // 201: lload 6
      // 203: pop2
      // 204: pop2
      // 205: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 208: dmul
      // 209: dstore 10
      // 20b: aload 0
      // 20c: dload 10
      // 20e: ldc2_w 0.75
      // 211: dsub
      // 212: aload 1
      // 213: ldc2_w -6243174686070001246
      // 216: lload 6
      // 218: pop2
      // 219: pop2
      // 21a: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 21d: dconst_1
      // 21e: ldc2_w 6.0
      // 221: bipush -1
      // 222: bipush 1
      // 223: dup
      // 224: pop2
      // 225: ldc2_w -6244971586445881856
      // 228: lload 6
      // 22a: pop2
      // 22b: pop2
      // 22c: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V 10
      // 231: return
   }

   public float Ν() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E960F5.a J
      // 03: ldc2_w 107659358613951
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5694885435809241498
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 70
      // 17: ldc2_w -5695113592985318562
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 20: ldc2_w -5695899812748663993
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 29: ldc2_w -5695266104210271942
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 32: ifeq 6f
      // 35: goto 45
      // 38: ldc2_w -5695205213404052741
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w -5695113592985318562
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 4f: ldc2_w -5695899812748663993
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 58: ldc2_w -5694727459589541205
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getHue ()F
      // 61: freturn
      // 62: ldc2_w -5695205213404052741
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: aload 0
      // 70: ldc2_w -5694840251694848994
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: getfield org/rusherhack/client/impl/C_E960F5.Ĭ F
      // 79: freturn
   }

   public C_E960F5(C_5A063F var1, double var2, C_5A063F var4) {
      long var5 = a ^ 23008971922541L;
      int var10003 = 3 ^ 3;
      super(var1, var2, var4);
      boolean var10005 = true;
      long var10004 = 2100646471869296265L;
      this.Ʒ = (boolean)var10003;
      long var10002 = 2099963146874005132L;
      var10002 = 2100485346611187349L;
      var10002 = 2101552148675960697L;
      float var10001 = super.Ƣ.Ȏ.getHue();
      var10002 = 2100271657639430604L;
      this.Ĭ = var10001;
   }

   @Override
   public double ƣ() {
      return 6.0;
   }

   public int ҿ(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E960F5.a J
      // 003: ldc2_w 75735956920953
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 1959513157426204064
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: istore 7
      // 015: dload 1
      // 016: dconst_0
      // 017: dcmpg
      // 018: iload 7
      // 01a: ifeq 0e1
      // 01d: iflt 0cc
      // 020: goto 031
      // 023: ldc2_w 1959263765820467517
      // 026: lload 5
      // 028: pop2
      // 029: pop2
      // 02a: checkcast net/minecraft/class_151
      // 02d: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 030: athrow
      // 031: dload 1
      // 032: aload 0
      // 033: ldc2_w 1963034064126327673
      // 036: lload 5
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 03d: dcmpl
      // 03e: iload 7
      // 040: ifeq 0e1
      // 043: goto 054
      // 046: ldc2_w 1959263765820467517
      // 049: lload 5
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: ifgt 0cc
      // 057: goto 068
      // 05a: ldc2_w 1959263765820467517
      // 05d: lload 5
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: dload 3
      // 069: dconst_0
      // 06a: dcmpg
      // 06b: iload 7
      // 06d: ifeq 0e1
      // 070: goto 081
      // 073: ldc2_w 1959263765820467517
      // 076: lload 5
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: iflt 0cc
      // 084: goto 095
      // 087: ldc2_w 1959263765820467517
      // 08a: lload 5
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: dload 3
      // 096: aload 0
      // 097: ldc2_w 1963034064126327673
      // 09a: lload 5
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 0a1: dcmpl
      // 0a2: iload 7
      // 0a4: ifeq 119
      // 0a7: goto 0b8
      // 0aa: ldc2_w 1959263765820467517
      // 0ad: lload 5
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: ifle 0e2
      // 0bb: goto 0cc
      // 0be: ldc2_w 1959263765820467517
      // 0c1: lload 5
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_151
      // 0c8: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cb: athrow
      // 0cc: bipush 0
      // 0cd: bipush 1
      // 0ce: dup
      // 0cf: pop2
      // 0d0: goto 0e1
      // 0d3: ldc2_w 1959263765820467517
      // 0d6: lload 5
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/impl/C_E960F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: ireturn
      // 0e2: dload 1
      // 0e3: aload 0
      // 0e4: ldc2_w 1963034064126327673
      // 0e7: lload 5
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 0ee: ddiv
      // 0ef: dstore 1
      // 0f0: dconst_1
      // 0f1: dload 3
      // 0f2: aload 0
      // 0f3: ldc2_w 1963034064126327673
      // 0f6: lload 5
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 0fd: ddiv
      // 0fe: dsub
      // 0ff: dstore 3
      // 100: aload 0
      // 101: ldc2_w 1959622179821539288
      // 104: lload 5
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_E960F5.Ĭ F
      // 10b: dload 1
      // 10c: d2f
      // 10d: dload 3
      // 10e: d2f
      // 10f: ldc2_w 1960746973909746820
      // 112: lload 5
      // 114: pop2
      // 115: pop2
      // 116: invokestatic java/awt/Color.HSBtoRGB (FFF)I
      // 119: ireturn
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = a ^ 37169286273070L;
      int var10 = 2 ^ 3;
      int var10004 = 3 & 5;
      int var10006 = 3 & 5;
      long var10005 = -2781592940798956854L;
      this.Ʒ = (boolean)var10004;
      super.mouseClicked(var1, var3, var5);
      boolean var10002 = true;
      return (boolean)var10;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 45851403366490L;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      long var10002 = 3535822173752476350L;
      this.Ʒ = (boolean)var10001;
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 29;
               case 2 -> 43;
               case 3 -> 0;
               case 4 -> 20;
               case 5 -> 50;
               case 6 -> 48;
               case 7 -> 4;
               case 8 -> 59;
               case 9 -> 36;
               case 10 -> 8;
               case 11 -> 51;
               case 12 -> 54;
               case 13 -> 46;
               case 14 -> 52;
               case 15 -> 30;
               case 16 -> 38;
               case 17 -> 57;
               case 18 -> 31;
               case 19 -> 26;
               case 20 -> 3;
               case 21 -> 25;
               case 22 -> 18;
               case 23 -> 63;
               case 24 -> 44;
               case 25 -> 5;
               case 26 -> 1;
               case 27 -> 62;
               case 28 -> 6;
               case 29 -> 60;
               case 30 -> 37;
               case 31 -> 19;
               case 32 -> 14;
               case 33 -> 27;
               case 34 -> 34;
               case 35 -> 7;
               case 36 -> 40;
               case 37 -> 61;
               case 38 -> 32;
               case 39 -> 24;
               case 40 -> 13;
               case 41 -> 35;
               case 42 -> 22;
               case 43 -> 15;
               case 44 -> 11;
               case 45 -> 49;
               case 46 -> 9;
               case 47 -> 21;
               case 48 -> 10;
               case 49 -> 58;
               case 50 -> 12;
               case 51 -> 45;
               case 52 -> 17;
               case 53 -> 16;
               case 54 -> 47;
               case 55 -> 39;
               case 56 -> 55;
               case 57 -> 53;
               case 58 -> 33;
               case 59 -> 56;
               case 60 -> 28;
               case 61 -> 23;
               case 62 -> 41;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = ";p\u0011~=='j\u0013\"')7iX3#!1l\u0002~&%$nXę";
      c[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      c[2] = "N\rv e,R\u0017t|\u007f8B\u0014?m{0D\u0011e ~4Q\u0013?Շ";
      c[3] = "-\u007f8PM21e:\fW&!fq\u001dS.'c+P^7+#,\u001bK3+c8P|(.b--Z36d1\u0019";
      c[4] = "(\fF5Ox4\u0016DiUl$\u0015\u000fxQd\"\u0010U5\\}.PS~Si\"\f\u000fRoh)\u001aDiX\u007fu:";
      c[5] = double.class;
      e[5] = "java/lang/Double";
      c[6] = int.class;
      e[6] = "java/lang/Integer";
      c[7] = void.class;
      e[7] = "java/lang/Void";
      c[8] = "gNDr\u0005:z[\u001cPD7b]";
      c[9] = float.class;
      e[9] = "java/lang/Float";
      c[10] = "\u000e;\"7\u007f,\u0012! ke8\u0002\"kza0\u0004'17d4\u0011%kı";
      c[11] = "(\u001eq\u000bzi4\u0004sW`}$\u00078Fgn\"BcQap4B[D|t\u0012\u0018\u007fI{";
      c[12] = ":K(F\u0007\u0000:K?\u001a\u000b\u000f \u0000?\u0004\u000b\u001a'qm][";
      c[13] = "36*&v%/,(zl1?/ckh99*9&m=,(cŕ";
      c[14] = "y\fI6[^r\u0003Xy:Py\b\\#";
      c[15] = "L@Y7zn\u0011\t\u001e7\u0010C*{\u001b6JL;1Y!-~\u000e@\u000elhdq\u000f\u0017lm|\u0000XZ)w\u0003OAZ,or\u0018\f\u001f6\u0010?\bJ\u0004:v\u007fHZ\u001aQ";
      c[16] = "6\u001fZ\u000f\u00136}\u0016\u0000\u001e\u007fȉ\u000fG\t\u0014\u001b5?\u0017\u0011\u001d\u001d";
      c[17] = "*\u0012m}F\u0001kE1!4\u0014k@vWN\u0011}Hd~H\"|BuqR\u0017uD\t#R\u0000jMn{\u000b@u)2~L\u0003uNj'\f\u001c\u0011\u0012o`O\u001cvJ6 Px*OqcP\u001fr\u00161|4CwQr|S\u001b.\u0011m\u0018\u000f\u001eiRm\u007fWG)M\t$M\u0003rBod\r\u0013l)5aO\u001bzOu!_\u0005\u0011\u00146!H\u0006uJl\u007f\tx";
      c[18] = "!<9[ `t&-'ǲ\u0001;=.C604?,";
      c[19] = "\u0013m?Ci0Fw+?ƯQCm=D`6\u001b4}[\u0004";
      c[20] = "\\Xrx;~\u0001\u00115xQ|\fU\fE\u001bX\u0006M+dQ-\u0011\u00141a z\\Q+\u001eoc\\T3o8.\u0019NL !.\u001cV=wlk\u0006)qoou\u000bD,&(ua";
      c[21] = "B\u001bl|?v\u001eI0qGs\u0010_Ws!p\u0010Y`dG'FGhl>f\u0011\u001b4\u001e";
      c[22] = "oK/lcO \u000b62\tB;\u001d1u\t\u00129\f/inJ`L0\r2O'\u000f0jj\u0016g\u0010T6oQ$\u00103n6\u0011;tokqR;\u0013721M_";
      c[23] = "qm9\u0013\u0011%,$~\u0013{'!`]:1Hpe|\u0016\u0010.0%l\b{";
      c[24] = "d\u001duF0>%J)\u001aB+%Ony/,#OwL&*_\u001dw[9#8E.\u001b&Gd@iX& <\u0019)GB|9^jG%$`\u001eu#y!']uD!xgB\u0011\u001f;<<Mw_{,\"&,\u001c{;!BrF%z_";
      c[25] = "*\u001dN)\u0003\u0000z\u0005G/9Qk-B,_Zw\b+<^]t\f\u001a3\\_\u0010";
      c[26] = "tSf[Y\n!Ir']k/U%\u001fZ\u000evWlC4[\u007f\f$IQ\u0002}Ex'";
      c[27] = "W_Za2\u001b\u000b\r\u0006lJǛh^Y:4\u001dQ\u0015P`%";
      c[28] = "'_(Z?r\u007f\t5\u0005\u0004ƨ\u0016X1\u001f\u007fjq\u0000h_`\u000e";
      c[29] = "$^\u0011A\u0002KqD\u0005=Ϻ*qHV@\u0010[&\u0005\u0013Zo";
      c[30] = "mI(~Ri1\u001bts*МR\u0000.qNxc\u000f,s*";
      c[31] = ":\u000f\\zg.o\u0015H\u0006ĮOo\u0019\u001b{u>8T^a";
      c[32] = "HG\u001erRS\u0014\u0015B\u007f*әwD\u0019hQ]\u0010\u001c@(N9";
      c[33] = "{\u0019/fl\r+\u0001&`VR,\u000f\n\u007f;=\u007f\u0003w\u007f)L(N2eV";
      c[34] = "B\u007fR\u0011V\u0004\u001e-\u000e\u001c.ǲ}|U\u000bU\n\u001a$\fKJ";
      c[35] = "o4\u001cEN:?,\u0015Ctq8\"9\\\u0019\nk.D\\\u000b{<c\u0001Ft7jg\u0005_\u0010i09D!";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(1021479212351807L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1021479212351807L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     c[var4] = var19;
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
               var23 = f(1021479212351807L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 221 && var8 != 'V' && var8 != 207 && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E960F5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
