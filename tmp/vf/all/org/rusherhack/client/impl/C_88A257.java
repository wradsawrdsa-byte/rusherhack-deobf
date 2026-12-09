package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_88A257 extends C_204AD9 {
   private double Ă;
   private final double ƶ;
   private final Enum_883AE0 ʪ;
   private boolean ɞ;
   private static final long a = C_D10D50.a(-875069221230718575L, -5109421563309331930L, MethodHandles.lookup().lookupClass()).a(5257793015940L);
   private static final long c;
   private static final Object[] e = new Object[60];
   private static final String[] f = new String[60];

   public C_88A257(C_5A063F param1, double param2, C_5A063F param4, Enum_883AE0 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88A257.a J
      // 003: ldc2_w 19466732834345
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6980869141940938387
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: aload 5
      // 018: astore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dup
      // 01e: aload 0
      // 01f: dup_x2
      // 020: aload 5
      // 022: dup_x2
      // 023: bipush 3
      // 024: bipush 4
      // 025: iand
      // 026: aload 5
      // 028: aload 1
      // 029: dload 2
      // 02a: aload 4
      // 02c: invokespecial org/rusherhack/client/impl/C_204AD9.<init> (Lorg/rusherhack/client/impl/C_5A063F;DLorg/rusherhack/client/impl/C_5A063F;)V
      // 02f: bipush 1
      // 030: dup
      // 031: pop2
      // 032: ldc2_w -6980694788234553892
      // 035: lload 6
      // 037: pop2
      // 038: pop2
      // 039: putfield org/rusherhack/client/impl/C_88A257.ɞ Z
      // 03c: putfield org/rusherhack/client/impl/C_88A257.ʪ Lorg/rusherhack/client/impl/Enum_883AE0;
      // 03f: ldc2_w -6981354232086821225
      // 042: lload 6
      // 044: pop2
      // 045: pop2
      // 046: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 049: ldc2_w -6983864780202457058
      // 04c: lload 6
      // 04e: pop2
      // 04f: pop2
      // 050: invokevirtual org/rusherhack/client/impl/C_007646.getWidth ()D
      // 053: ldc2_w 2.0
      // 056: dsub
      // 057: ldc2_w -6984055181138617044
      // 05a: lload 6
      // 05c: pop2
      // 05d: pop2
      // 05e: putfield org/rusherhack/client/impl/C_88A257.Ă D
      // 061: iload 8
      // 063: ifne 0cf
      // 066: ldc2_w -6984309286095289358
      // 069: lload 6
      // 06b: pop2
      // 06c: pop2
      // 06d: getstatic org/rusherhack/client/impl/Enum_883AE0.ALPHA Lorg/rusherhack/client/impl/Enum_883AE0;
      // 070: if_acmpeq 0ad
      // 073: aload 5
      // 075: dup
      // 076: ldc2_w -6981354232086821225
      // 079: lload 6
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 080: ldc2_w -6983864780202457058
      // 083: lload 6
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual org/rusherhack/client/impl/C_007646.getWidth ()D
      // 08a: ldc2_w 4.0
      // 08d: dsub
      // 08e: ldc2_w 3.0
      // 091: ddiv
      // 092: ldc2_w -6984055181138617044
      // 095: lload 6
      // 097: pop2
      // 098: pop2
      // 099: putfield org/rusherhack/client/impl/C_88A257.Ă D
      // 09c: goto 0ad
      // 09f: ldc2_w -6984447493033660461
      // 0a2: lload 6
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: aload 5
      // 0af: iload 8
      // 0b1: ifne 140
      // 0b4: ldc2_w -6981605598848094460
      // 0b7: lload 6
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getfield org/rusherhack/client/impl/C_88A257.ʪ Lorg/rusherhack/client/impl/Enum_883AE0;
      // 0be: goto 0cf
      // 0c1: ldc2_w -6984447493033660461
      // 0c4: lload 6
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: ldc2_w -6983894955517673992
      // 0d2: lload 6
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokevirtual java/lang/Enum.ordinal ()I
      // 0d9: lookupswitch 101 2 1 27 2 74
      // 0f4: aload 5
      // 0f6: goto 107
      // 0f9: ldc2_w -6984447493033660461
      // 0fc: lload 6
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: bipush 0
      // 108: ifne 107
      // 10b: dup
      // 10c: ldc2_w -6984055181138617044
      // 10f: lload 6
      // 111: pop2
      // 112: pop2
      // 113: getfield org/rusherhack/client/impl/C_88A257.Ă D
      // 116: dconst_1
      // 117: dadd
      // 118: d2i
      // 119: iload 8
      // 11b: ifne 108
      // 11e: i2d
      // 11f: putfield org/rusherhack/client/impl/C_88A257.ƶ D
      // 122: return
      // 123: aload 5
      // 125: dup
      // 126: ldc2_w -6984055181138617044
      // 129: lload 6
      // 12b: pop2
      // 12c: pop2
      // 12d: getfield org/rusherhack/client/impl/C_88A257.Ă D
      // 130: ldc2_w 2.0
      // 133: dmul
      // 134: ldc2_w 2.0
      // 137: dadd
      // 138: d2i
      // 139: i2d
      // 13a: putfield org/rusherhack/client/impl/C_88A257.ƶ D
      // 13d: return
      // 13e: aload 5
      // 140: dconst_0
      // 141: putfield org/rusherhack/client/impl/C_88A257.ƶ D
      // 144: return
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88A257.a J
      // 003: ldc2_w 35960331423383
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6894153417553178837
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: aload 0
      // 014: ldc2_w 6891367592779204137
      // 017: lload 5
      // 019: pop2
      // 01a: pop2
      // 01b: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 01e: ldc2_w 6893120371544136983
      // 021: lload 5
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 028: aload 0
      // 029: ldc2_w 6890796420427984356
      // 02c: lload 5
      // 02e: pop2
      // 02f: pop2
      // 030: getfield org/rusherhack/client/impl/C_88A257.ƶ D
      // 033: dadd
      // 034: dstore 8
      // 036: istore 7
      // 038: dload 1
      // 039: dload 8
      // 03b: dcmpl
      // 03c: iload 7
      // 03e: ifeq 14e
      // 041: iflt 14a
      // 044: goto 055
      // 047: ldc2_w 6894011584040513389
      // 04a: lload 5
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast net/minecraft/class_151
      // 051: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 054: athrow
      // 055: dload 1
      // 056: dload 8
      // 058: aload 0
      // 059: ldc2_w 6891454373548534456
      // 05c: lload 5
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual org/rusherhack/client/impl/C_88A257.Ө ()D
      // 063: dadd
      // 064: dcmpg
      // 065: iload 7
      // 067: ifeq 14e
      // 06a: goto 07b
      // 06d: ldc2_w 6894011584040513389
      // 070: lload 5
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: ifgt 14a
      // 07e: goto 08f
      // 081: ldc2_w 6894011584040513389
      // 084: lload 5
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: dload 3
      // 090: aload 0
      // 091: ldc2_w 6891367592779204137
      // 094: lload 5
      // 096: pop2
      // 097: pop2
      // 098: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 09b: ldc2_w 6890893859052950084
      // 09e: lload 5
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 0a5: aload 0
      // 0a6: ldc2_w 6893598358350578296
      // 0a9: lload 5
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 0b0: dadd
      // 0b1: dcmpl
      // 0b2: iload 7
      // 0b4: ifeq 14e
      // 0b7: goto 0c8
      // 0ba: ldc2_w 6894011584040513389
      // 0bd: lload 5
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: iflt 14a
      // 0cb: goto 0dc
      // 0ce: ldc2_w 6894011584040513389
      // 0d1: lload 5
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_151
      // 0d8: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0db: athrow
      // 0dc: dload 3
      // 0dd: aload 0
      // 0de: ldc2_w 6891367592779204137
      // 0e1: lload 5
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0e8: ldc2_w 6890893859052950084
      // 0eb: lload 5
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 0f2: aload 0
      // 0f3: ldc2_w 6893598358350578296
      // 0f6: lload 5
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 0fd: dadd
      // 0fe: aload 0
      // 0ff: ldc2_w 6891065800782655730
      // 102: lload 5
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/client/impl/C_88A257.ƣ ()D
      // 109: dadd
      // 10a: dcmpg
      // 10b: iload 7
      // 10d: ifeq 14e
      // 110: goto 121
      // 113: ldc2_w 6894011584040513389
      // 116: lload 5
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: ifgt 14a
      // 124: goto 135
      // 127: ldc2_w 6894011584040513389
      // 12a: lload 5
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast net/minecraft/class_151
      // 131: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 134: athrow
      // 135: bipush 3
      // 136: bipush 5
      // 137: iand
      // 138: dup
      // 139: dup
      // 13a: pop2
      // 13b: ireturn
      // 13c: ldc2_w 6894011584040513389
      // 13f: lload 5
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/C_88A257.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: bipush 0
      // 14b: bipush 1
      // 14c: dup
      // 14d: pop2
      // 14e: ireturn
   }

   @Override
   public double ƣ() {
      return 6.0;
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88A257.a J
      // 003: ldc2_w 55217346590816
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6244281512347701468
      // 00c: lload 6
      // 00e: invokedynamic â (JJ)Z bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: dup
      // 01b: dup_x1
      // 01c: ldc2_w -6242259428009689121
      // 01f: lload 6
      // 021: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 0
      // 027: ldc2_w -6245335049207697186
      // 02a: lload 6
      // 02c: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -6243705055007924439
      // 034: lload 6
      // 036: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 4
      // 03d: ldc2_w -6244605236359601259
      // 040: lload 6
      // 042: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: iload 8
      // 049: ifne 0b7
      // 04c: ifeq 0ac
      // 04f: goto 05d
      // 052: ldc2_w -6243289193343460966
      // 055: lload 6
      // 057: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 4
      // 05f: ldc2_w -6244882612645722168
      // 062: lload 6
      // 064: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: iload 8
      // 06b: ifne 0b7
      // 06e: goto 07c
      // 071: ldc2_w -6243289193343460966
      // 074: lload 6
      // 076: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: ifeq 0ac
      // 07f: goto 08d
      // 082: ldc2_w -6243289193343460966
      // 085: lload 6
      // 087: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 1
      // 08e: bipush 5
      // 08f: bipush 3
      // 090: ishr
      // 091: bipush 1
      // 092: dup
      // 093: pop2
      // 094: ldc2_w -6244605236359601259
      // 097: lload 6
      // 099: invokedynamic ê (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: goto 0ac
      // 0a1: ldc2_w -6243289193343460966
      // 0a4: lload 6
      // 0a6: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: ldc2_w -6244605236359601259
      // 0b0: lload 6
      // 0b2: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: iload 8
      // 0b9: ifne 1e5
      // 0bc: ifeq 1d1
      // 0bf: goto 0cd
      // 0c2: ldc2_w -6243289193343460966
      // 0c5: lload 6
      // 0c7: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 1
      // 0ce: ldc2_w -6245335049207697186
      // 0d1: lload 6
      // 0d3: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w -6242452012232447008
      // 0db: lload 6
      // 0dd: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 1
      // 0e3: dup_x2
      // 0e4: ldc2_w -6244781459816097005
      // 0e7: lload 6
      // 0e9: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: dadd
      // 0ef: dstore 9
      // 0f1: dload 2
      // 0f2: dload 9
      // 0f4: dsub
      // 0f5: dconst_0
      // 0f6: aload 1
      // 0f7: ldc2_w -6245279159988265905
      // 0fa: lload 6
      // 0fc: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -6244835676338317091
      // 104: lload 6
      // 106: invokedynamic â (DDDJJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: dup2
      // 10c: dstore 11
      // 10e: aload 1
      // 10f: ldc2_w -6245279159988265905
      // 112: lload 6
      // 114: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ddiv
      // 11a: ldc2_w 255.0
      // 11d: dmul
      // 11e: dstore 13
      // 120: ldc2_w -6244951998548813491
      // 123: lload 6
      // 125: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_883AE0; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w -6242803793963005007
      // 12d: lload 6
      // 12f: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: tableswitch 136 0 3 32 80 99 121
      // 154: aload 4
      // 156: goto 164
      // 159: ldc2_w -6243289193343460966
      // 15c: lload 6
      // 15e: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: bipush 0
      // 165: ifne 1aa
      // 168: dload 13
      // 16a: d2i
      // 16b: ldc2_w -6244133938909554568
      // 16e: lload 6
      // 170: invokedynamic ü (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 1
      // 176: goto 1bd
      // 179: ldc2_w -6243289193343460966
      // 17c: lload 6
      // 17e: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: aload 4
      // 186: dload 13
      // 188: d2i
      // 189: ldc2_w -6244039031639836810
      // 18c: lload 6
      // 18e: invokedynamic ü (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aload 1
      // 194: goto 1bd
      // 197: aload 4
      // 199: dload 13
      // 19b: d2i
      // 19c: ldc2_w -6243457424564470011
      // 19f: lload 6
      // 1a1: invokedynamic ü (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 1
      // 1a7: goto 1bd
      // 1aa: goto 164
      // 1ad: aload 4
      // 1af: dload 13
      // 1b1: d2i
      // 1b2: ldc2_w -6244212953856078358
      // 1b5: lload 6
      // 1b7: invokedynamic ü (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 1
      // 1bd: ldc2_w -6245335049207697186
      // 1c0: lload 6
      // 1c2: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w -6245117561181753304
      // 1ca: lload 6
      // 1cc: invokedynamic ü (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -6242482611195178891
      // 1d4: lload 6
      // 1d6: invokedynamic þ (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ldc2_w -6242004882141285908
      // 1de: lload 6
      // 1e0: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: istore 9
      // 1e7: bipush 3
      // 1e8: bipush 2
      // 1e9: ishr
      // 1ea: bipush 1
      // 1eb: dup
      // 1ec: pop2
      // 1ed: istore 10
      // 1ef: aload 1
      // 1f0: ldc2_w -6244951998548813491
      // 1f3: lload 6
      // 1f5: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_883AE0; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w -6242803793963005007
      // 1fd: lload 6
      // 1ff: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: tableswitch 211 0 3 32 76 102 131
      // 224: ldc2_w -6243918414785879649
      // 227: lload 6
      // 229: invokedynamic þ (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: goto 23c
      // 231: ldc2_w -6243289193343460966
      // 234: lload 6
      // 236: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: athrow
      // 23c: bipush 0
      // 23d: ifne 284
      // 240: ldc2_w -6242004882141285908
      // 243: lload 6
      // 245: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: istore 10
      // 24c: aload 0
      // 24d: goto 2d8
      // 250: ldc2_w -6243567873447293090
      // 253: lload 6
      // 255: invokedynamic þ (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w -6242004882141285908
      // 25d: lload 6
      // 25f: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: istore 10
      // 266: aload 0
      // 267: goto 2d8
      // 26a: ldc2_w -6243639663944845755
      // 26d: lload 6
      // 26f: invokedynamic þ (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: ldc2_w -6242004882141285908
      // 277: lload 6
      // 279: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: istore 10
      // 280: aload 0
      // 281: goto 2d8
      // 284: goto 23c
      // 287: new java/awt/Color
      // 28a: dup
      // 28b: bipush 1
      // 28c: dup
      // 28d: pop2
      // 28e: bipush 1
      // 28f: dup
      // 290: pop2
      // 291: bipush 3
      // 292: bipush 5
      // 293: iand
      // 294: dup
      // 295: dup_x1
      // 296: dup_x2
      // 297: dup
      // 298: pop2
      // 299: bipush 3
      // 29a: bipush 3
      // 29b: ixor
      // 29c: bipush 1
      // 29d: dup
      // 29e: pop2
      // 29f: invokespecial java/awt/Color.<init> (IIII)V
      // 2a2: ldc2_w -6242004882141285908
      // 2a5: lload 6
      // 2a7: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: istore 9
      // 2ae: aload 4
      // 2b0: ldc2_w -6244513487379767457
      // 2b3: lload 6
      // 2b5: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: getstatic org/rusherhack/client/impl/C_88A257.c J
      // 2bd: l2i
      // 2be: bipush 1
      // 2bf: dup
      // 2c0: pop2
      // 2c1: ldc2_w -6242397532502763775
      // 2c4: lload 6
      // 2c6: invokedynamic â (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ldc2_w -6242004882141285908
      // 2ce: lload 6
      // 2d0: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: istore 10
      // 2d7: aload 0
      // 2d8: aload 1
      // 2d9: ldc2_w -6244781459816097005
      // 2dc: lload 6
      // 2de: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: aload 1
      // 2e4: ldc2_w -6242576625446144881
      // 2e7: lload 6
      // 2e9: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: aload 1
      // 2ef: ldc2_w -6244781459816097005
      // 2f2: lload 6
      // 2f4: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: aload 1
      // 2fa: ldc2_w -6245279159988265905
      // 2fd: lload 6
      // 2ff: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: dadd
      // 305: aload 1
      // 306: ldc2_w -6242576625446144881
      // 309: lload 6
      // 30b: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: aload 1
      // 311: ldc2_w -6244547263835814395
      // 314: lload 6
      // 316: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: dadd
      // 31c: ldc2_w -6243856668240227694
      // 31f: lload 6
      // 321: invokedynamic ü (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: aload 1
      // 327: ldc2_w -6244951998548813491
      // 32a: lload 6
      // 32c: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_883AE0; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: ldc2_w -6243224688563964485
      // 334: lload 6
      // 336: invokedynamic þ (JJ)Lorg/rusherhack/client/impl/Enum_883AE0; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: ldc2_w -6243962638714025523
      // 33e: lload 6
      // 340: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: iload 8
      // 347: ifne 53d
      // 34a: ifeq 4cf
      // 34d: goto 35b
      // 350: ldc2_w -6243289193343460966
      // 353: lload 6
      // 355: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: athrow
      // 35b: bipush 3
      // 35c: bipush 2
      // 35d: ishr
      // 35e: bipush 1
      // 35f: dup
      // 360: pop2
      // 361: dup
      // 362: istore 11
      // 364: i2d
      // 365: aload 1
      // 366: ldc2_w -6244547263835814395
      // 369: lload 6
      // 36b: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: dcmpg
      // 371: ifge 4cf
      // 374: iload 11
      // 376: bipush 3
      // 377: bipush 1
      // 378: dup
      // 379: pop2
      // 37a: idiv
      // 37b: bipush 2
      // 37c: bipush 1
      // 37d: dup
      // 37e: pop2
      // 37f: irem
      // 380: iload 8
      // 382: ifne 554
      // 385: goto 393
      // 388: ldc2_w -6243289193343460966
      // 38b: lload 6
      // 38d: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: athrow
      // 393: iload 8
      // 395: ifne 3cc
      // 398: goto 3a6
      // 39b: ldc2_w -6243289193343460966
      // 39e: lload 6
      // 3a0: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: athrow
      // 3a6: ifne 3cb
      // 3a9: goto 3b7
      // 3ac: ldc2_w -6243289193343460966
      // 3af: lload 6
      // 3b1: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: athrow
      // 3b7: bipush 3
      // 3b8: bipush 1
      // 3b9: ishr
      // 3ba: dup
      // 3bb: dup
      // 3bc: pop2
      // 3bd: goto 3cf
      // 3c0: ldc2_w -6243289193343460966
      // 3c3: lload 6
      // 3c5: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: athrow
      // 3cb: bipush 0
      // 3cc: bipush 1
      // 3cd: dup
      // 3ce: pop2
      // 3cf: istore 12
      // 3d1: bipush 2
      // 3d2: bipush 5
      // 3d3: iand
      // 3d4: bipush 1
      // 3d5: dup
      // 3d6: pop2
      // 3d7: dup
      // 3d8: istore 13
      // 3da: i2d
      // 3db: aload 1
      // 3dc: ldc2_w -6245279159988265905
      // 3df: lload 6
      // 3e1: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: dcmpg
      // 3e7: ifge 4c7
      // 3ea: iload 13
      // 3ec: bipush 3
      // 3ed: bipush 1
      // 3ee: dup
      // 3ef: pop2
      // 3f0: idiv
      // 3f1: bipush 2
      // 3f2: bipush 1
      // 3f3: dup
      // 3f4: pop2
      // 3f5: irem
      // 3f6: iload 12
      // 3f8: iload 8
      // 3fa: ifne 53b
      // 3fd: goto 40b
      // 400: ldc2_w -6243289193343460966
      // 403: lload 6
      // 405: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: athrow
      // 40b: iload 8
      // 40d: ifne 444
      // 410: goto 41e
      // 413: ldc2_w -6243289193343460966
      // 416: lload 6
      // 418: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: athrow
      // 41e: ifeq 443
      // 421: goto 42f
      // 424: ldc2_w -6243289193343460966
      // 427: lload 6
      // 429: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: athrow
      // 42f: bipush 3
      // 430: bipush 1
      // 431: ishr
      // 432: dup
      // 433: dup
      // 434: pop2
      // 435: goto 447
      // 438: ldc2_w -6243289193343460966
      // 43b: lload 6
      // 43d: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: athrow
      // 443: bipush 0
      // 444: bipush 1
      // 445: dup
      // 446: pop2
      // 447: if_icmpne 46c
      // 44a: ldc2_w -6242340449317614688
      // 44d: lload 6
      // 44f: invokedynamic þ (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: ldc2_w -6242004882141285908
      // 457: lload 6
      // 459: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: goto 480
      // 461: ldc2_w -6243289193343460966
      // 464: lload 6
      // 466: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: athrow
      // 46c: ldc2_w -6242152857486340803
      // 46f: lload 6
      // 471: invokedynamic þ (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: ldc2_w -6242004882141285908
      // 479: lload 6
      // 47b: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: istore 14
      // 482: aload 0
      // 483: iload 13
      // 485: i2d
      // 486: aload 1
      // 487: ldc2_w -6242576625446144881
      // 48a: lload 6
      // 48c: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: iload 11
      // 493: i2d
      // 494: dadd
      // 495: ldc2_w 3.0
      // 498: iload 12
      // 49a: ifeq 4b0
      // 49d: ldc2_w 4.0
      // 4a0: iload 14
      // 4a2: goto 4b5
      // 4a5: ldc2_w -6243289193343460966
      // 4a8: lload 6
      // 4aa: invokedynamic â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: athrow
      // 4b0: ldc2_w 3.0
      // 4b3: iload 14
      // 4b5: ldc2_w -6242074916068604895
      // 4b8: lload 6
      // 4ba: invokedynamic ü (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: iinc 13 3
      // 4c2: iload 13
      // 4c4: goto 3da
      // 4c7: iinc 11 3
      // 4ca: iload 11
      // 4cc: goto 364
      // 4cf: aload 0
      // 4d0: aload 1
      // 4d1: aload 0
      // 4d2: ldc2_w -6245178921522415852
      // 4d5: lload 6
      // 4d7: invokedynamic ü (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: ldc2_w -6244781459816097005
      // 4df: lload 6
      // 4e1: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e6: aload 1
      // 4e7: ldc2_w -6242576625446144881
      // 4ea: lload 6
      // 4ec: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: aload 1
      // 4f2: ldc2_w -6244781459816097005
      // 4f5: lload 6
      // 4f7: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: aload 1
      // 4fd: ldc2_w -6245279159988265905
      // 500: lload 6
      // 502: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: dadd
      // 508: aload 1
      // 509: ldc2_w -6242576625446144881
      // 50c: lload 6
      // 50e: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: aload 1
      // 514: ldc2_w -6245279159988265905
      // 517: lload 6
      // 519: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: aload 1
      // 51f: ldc2_w -6244547263835814395
      // 522: lload 6
      // 524: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: iload 9
      // 52b: iload 10
      // 52d: ldc2_w -6243800894579125872
      // 530: lload 6
      // 532: invokedynamic ü (Ljava/lang/Object;DDDDDDIIJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 537: bipush 3
      // 538: bipush 3
      // 539: ixor
      // 53a: bipush 1
      // 53b: dup
      // 53c: pop2
      // 53d: istore 11
      // 53f: aload 1
      // 540: ldc2_w -6244951998548813491
      // 543: lload 6
      // 545: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_883AE0; bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: ldc2_w -6242803793963005007
      // 54d: lload 6
      // 54f: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: tableswitch 107 0 3 32 54 72 93
      // 574: aload 4
      // 576: bipush 0
      // 577: ifne 5ae
      // 57a: ldc2_w -6242649939097033913
      // 57d: lload 6
      // 57f: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: istore 11
      // 586: aload 1
      // 587: goto 5c0
      // 58a: aload 4
      // 58c: ldc2_w -6243339384786442972
      // 58f: lload 6
      // 591: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: istore 11
      // 598: aload 1
      // 599: goto 5c0
      // 59c: aload 4
      // 59e: ldc2_w -6244373519015920414
      // 5a1: lload 6
      // 5a3: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: istore 11
      // 5aa: aload 1
      // 5ab: goto 5c0
      // 5ae: goto 576
      // 5b1: aload 4
      // 5b3: ldc2_w -6245081504272926228
      // 5b6: lload 6
      // 5b8: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: istore 11
      // 5bf: aload 1
      // 5c0: ldc2_w -6244781459816097005
      // 5c3: lload 6
      // 5c5: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: iload 11
      // 5cc: i2f
      // 5cd: ldc_w 255.0
      // 5d0: fdiv
      // 5d1: f2d
      // 5d2: aload 1
      // 5d3: ldc2_w -6245279159988265905
      // 5d6: lload 6
      // 5d8: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dd: dmul
      // 5de: dadd
      // 5df: dstore 12
      // 5e1: aload 0
      // 5e2: dload 12
      // 5e4: ldc2_w 0.75
      // 5e7: dsub
      // 5e8: aload 1
      // 5e9: ldc2_w -6242576625446144881
      // 5ec: lload 6
      // 5ee: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: dconst_1
      // 5f4: ldc2_w 6.0
      // 5f7: bipush -1
      // 5f8: bipush 1
      // 5f9: dup
      // 5fa: pop2
      // 5fb: ldc2_w -6242074916068604895
      // 5fe: lload 6
      // 600: invokedynamic ü (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_88A257.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: return
   }

   @Override
   public double Ө() {
      long var1 = a ^ 78692553688560L;
      long var10001 = 1498274768200537845L;
      return this.Ă;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 3441447444518L;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      long var10002 = 3535472520073935827L;
      this.ɞ = (boolean)var10001;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = a ^ 12494005749842L;
      int var10 = 3 & 5;
      int var10004 = 5 >> 2;
      int var10006 = 5 >> 2;
      long var10005 = -2781942557365529689L;
      this.ɞ = (boolean)var10004;
      super.mouseClicked(var1, var3, var5);
      boolean var10002 = true;
      return (boolean)var10;
   }

   static {
      b();
      long var0 = a ^ 47107534274317L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6255612014265402510L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 32;
               case 1 -> 2;
               case 2 -> 16;
               case 3 -> 45;
               case 4 -> 22;
               case 5 -> 51;
               case 6 -> 34;
               case 7 -> 38;
               case 8 -> 58;
               case 9 -> 28;
               case 10 -> 60;
               case 11 -> 48;
               case 12 -> 54;
               case 13 -> 49;
               case 14 -> 23;
               case 15 -> 61;
               case 16 -> 7;
               case 17 -> 43;
               case 18 -> 36;
               case 19 -> 20;
               case 20 -> 6;
               case 21 -> 15;
               case 22 -> 0;
               case 23 -> 30;
               case 24 -> 63;
               case 25 -> 62;
               case 26 -> 17;
               case 27 -> 35;
               case 28 -> 8;
               case 29 -> 9;
               case 30 -> 39;
               case 31 -> 24;
               case 32 -> 12;
               case 33 -> 53;
               case 34 -> 1;
               case 35 -> 50;
               case 36 -> 52;
               case 37 -> 5;
               case 38 -> 55;
               case 39 -> 31;
               case 40 -> 56;
               case 41 -> 57;
               case 42 -> 46;
               case 43 -> 59;
               case 44 -> 19;
               case 45 -> 13;
               case 46 -> 18;
               case 47 -> 40;
               case 48 -> 4;
               case 49 -> 47;
               case 50 -> 29;
               case 51 -> 33;
               case 52 -> 27;
               case 53 -> 41;
               case 54 -> 11;
               case 55 -> 3;
               case 56 -> 37;
               case 57 -> 25;
               case 58 -> 14;
               case 59 -> 42;
               case 60 -> 21;
               case 61 -> 44;
               case 62 -> 26;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      e[0] = "#x\u0016j\u0006\u0005?b\u00146\u001c\u0011/a_'\u0018\u0019)d\u0005j\u0015\u0000%$\u0002!\u0000\u0004%d\u0016j7\u001f e\u0003\u0017\u0011\u00048c\u001f#";
      e[1] = "\u0014G/\u0013\u001di\tRw1\\d\u0011T";
      e[2] = "\b\u0006:*\b\u001b\u0014\u001c8v\u0012\u000f\u0004\u001fsg\u0016\u0007\u0002\u001a)*\u0013\u0003\u0017\u0018sĬ";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = int.class;
      f[4] = "java/lang/Integer";
      e[5] = "=k}^-\\!q\u007f\u00027H1r4\u00133@7wn^6D\"u4˧";
      e[6] = double.class;
      f[6] = "java/lang/Double";
      e[7] = ")A\\6{Q5[^jaE%X\u0015{eM#]O6`I6_\u0015φ";
      e[8] = "\u0001\\1Y[\\\u001dF3\u0005AH\rEx\u0014F[\u000b\u0000#\u0003@E\u001d\u0000\u001b\u0016]A;Z?\u001bZ";
      e[9] = "ub}*yhix\u007fvc|y{4ggt\u007f~n*bpj|4Ս";
      e[10] = void.class;
      f[10] = "java/lang/Void";
      e[11] = "8\u0006W3#>$\u001cUo9*4\u001f\u001e~=\"2\u001aD30;>ZBx?/2\u0006\u001eT\u0002(>\u0007Cr#*5\u0018U";
      e[12] = "N.\u0000R\u0017\u0006N.\u0017\u000e\u001b\tTe\u0017\u0010\u001b\u001cS\u0014EIK";
      e[13] = "4BB\u0019{)(X@Ea=8[\u000bTe5>^Q\u0019h,2\u001eWRg8>B\u000b~[95T@El.it";
      e[14] = "pL\u0006V\fD{C\u0017\u0019mJpH\u0013C";
      e[15] = "\u0002AO)4i\u001e[Mu.}\u000eX\u0006d*u\b]\\)/q\u001d_\u0006Ś";
      e[16] = "YY7W\u001axEC5\u000b\u0000lU@~\u001a\u0007\u007fS\u0005%\r\u0001aE\u0005\u0013\u0016\u0004bD~$\u0010\u0004~";
      e[17] = "@\u0001\u007fH\u0003~K\u0019zq\u0003aX$s\u0015\u0011a$\u0001z\u001d\u0015|CG|\u000el";
      e[18] = "-@Nf:P.\u0000Dt\\Ī\u0017CAp&]+\u0013Bw=7";
      e[19] = "?\fp9F]4\u0014u\u0000FB'=q}D/`H+9SDe\u0013s~)";
      e[20] = "9S[2[Ha\\_2bÓP\r\n$RD3[\r`\u001f'";
      e[21] = ").:\r5d++iQIƫ\u0012hi\u0012yvq>nV4";
      e[22] = "Z9GX^[X<\u0014\u0004\"Ɓa\u007f\u0014G\u0012I\u0002)\u0013\u0003_*";
      e[23] = "7\b\u0004e\u0000\\5\rW9|ɻ\fH^y\u0006G0\u0018]~\u001d";
      e[24] = "B\u0017\u001dT4\u0007@\u0012N\bH˔yQWU+M\bTG\\\"";
      e[25] = "]c#Z\u001dbV{&c\u001d}EQ\"\u001b\u0012y9#y]KjR&\"\u0005\f\u0010";
      e[26] = "\u0015IhTY8O_bA$4L]uK$cAN PG5F\nm3\u00186R\u0004sPN1\u0016I\u0010\u000fM%\u0018WsYJaU4,Z^oKWz]\u001a\"(";
      e[27] = "U\u001f\u0016\u0017>m^\u0007\u0013.0dk\r\u0012H;xNdIN(e[X\u0019M/~1";
      e[28] = "<;x\u001dM\u0012>>+A1҃\u0007}+\u0002\u0001\u0000d+,FLc";
      e[29] = "]Y\u0012M\u001b ^\u0019\u0018_}ǭg^\u0001\u001c\u0007;\u0001XGP\u0004";
      e[30] = "\u001ay>!\u000f*\u001c?r\"sώ$:c1Ov\u0019`z6\u0002L";
      e[31] = "j\u000eA[KF:BY\u001c)\\=H}HH_!W\\iNTZ\u000fEI\u0015\u001egU\\NX$";
      e[32] = "V\u0011#xK^T\u0014p$7Fm[erV\u0010\n\u0019\u007fqM/]\u0017v|\bH\u001f\rug7";
      e[33] = "K4\u001b'\u0013)@,\u001e\u001e\u00136S\u0000\u0004s\u0011=/tA E!Dq\u001ax\u0002[";
      e[34] = "z(vbQ=yh|p7х@+ytM0|{zsVZ";
      e[35] = ",'J\u0016\u00136)7C\u001f(\u000eT\u000fn<({`3MNY~p:D";
      e[36] = "|;UA^\b:=F8a5J\u0016\u007f8U\u000fk\"I_\u0013\tx";
      e[37] = "\u001c`z3FyZfiJ|Z:M\u00161Vr\u001epqwPa";
      e[38] = "x_B~~9sGGGj&`nC:|K'\u001b\u0019~k \"@A9\u0011t\u007fN\u001b},.fIVG";
      e[39] = " ja[\u000eU\"o2\u0007rĮ\u001b,2DBGxz5\u0000\u000f";
      e[40] = "DVm\u001b1O\u0014\u001au\\SV\u001f\tq\u00184W>\u000fzcoD\u000eXi\u00009CJ\u0015\n_:WD\u000bi\t=\u0013\th6\n)\u001d\u0017\u000b`\rmPtTc\u0019cN\u0017\u0002d].-K\u000b`_i\u0010\u0011\u0012g\u0012S";
      e[41] = "r/=&\u000bA4)._!kEO*?\u0017_y(l9\u0004";
      e[42] = "\u000bml\t95\r+ \nEɕ5u)\u0016|<G~1\u0013";
      e[43] = "\u001cR\u0007W\u0007XL[\u0003ZkQWR\u0001v\u0011TAZ\u0013_\u0017g@P\u0002P\rRIV~\u0005\u0002G\u001dX\u001dS\u0005\u0003P;BP\u0011\rNX\u0014WU@-\u0007\u0017C[^NQ\u0010\u0007\u0016=\u0011R\u0004\t\b^GU@Dk\u0001DANZ\bWC\u0005\u00039WTW\u000b\u001dZ\u0001S\u0013F~\u0002T\u0003\u0014A\u0015\u0007\u000f[S;E\u0006U\u0004WP@]\rC-\u0004\u001dSW\u0007\u0010^\u0004T\u001a=";
      e[44] = "\u0010B7V's\u001bZ2o3l\bc?\u0003H:K\u0007k\u0015#?\u0010_,owb\u001e\u0005hR-{\u0019HR";
      e[45] = "71f>m\u0000<)c\u0007y\u001f/\u0003g\u007fb\u001bSq<9;\b8tga|rl)i;8O60nv\u0002";
      e[46] = "V%Rw?\u0010S5[~\u0004\f\u0013(_p\u007fa\u0003oQjc\u0001Z?T(\u0004[\n,L~8\u000b\t+W\u0014";
      e[47] = "Od!u|~D|$LhaWP>!~j+${r*v@! *m\f\u0014|.p)1Ne)=\u0013";
      e[48] = "2|V\u0000J7tzEye\u0010\b@wyA0%eJ\u001e\u000766";
      e[49] = "_=4YKk\\}>K-c\bx\u0001[K`\b~6L-=\f}5ZHm\u0005y86";
      e[50] = "r\u001c^uHQ4\u001aM\fW[u&}F8\r6B\u000bvS\bm\u001aL\f";
      e[51] = "W\u0016\u0016~Y8\u0007\u001f\u0012s51\u001c\u0016\u0010JX6\u001a\u0016\t\u007fQ0fC\u0006j\u0005>\u0005\u0015\u0001.H]Z\u0016\u0015 V>\f\u0011Qm5a\u000f\u0005_sV7\bA\u0012\u0010\t4\u001cO\fs_3X\u0002o+\nc_\u0005\u0004.Q;\u0018\u007fPs_a\\B\njX,f";
      e[52] = "NX\u0003)z\u001e\u0016W\u0007)CǗ'\u0006R?s\u0012DPU{>q";
      e[53] = "TC  ?\u0014\u0012E3Y\u00057fh\u000fY4\u0013CZ<>r\u0015P";
      e[54] = "Zn^aK\u000e\u001chM\u0018\u007f(nNnOt3h_2c[\u0005X~U%]\u0016";
      e[55] = "\u0018M|td\u0014\n\u001d=$XR\b\u0018'n G\b\u001c'~).\t\u0011-l(IO\u0017>\u0015c\u0011LH;~fJ\u0014\u000fAn8B\u000b\u0001&(>Qr";
      e[56] = "I5\\=/\u0013\u0011:X=\u0016\u0013M+;0z\u0000@WX8lLC4\u000e?(\u0001 ";
      e[57] = "#4I\t5Z&$@\u0000\u000eLe(L\fgO\u001f\u007f\u0012T7QtzI\fp+";
      e[58] = "|*\fMiG\u007fj\u0006_\u000fƼF/\nX?C%y\r\u001cr";
      e[59] = "\tQ\u0006gvk\u0002I\u0003^vt\u0011p\u000e2\u0019\"R\u0014Z$r'\tL\u001d^";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = f(1023191486819680L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1023191486819680L, 0L);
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
                     e[var4] = var19;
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
               var23 = f(1023191486819680L, 0L);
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
         if (var8 != 'l' && var8 != 234 && var8 != 254 && var8 != 186) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 226) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_88A257" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
