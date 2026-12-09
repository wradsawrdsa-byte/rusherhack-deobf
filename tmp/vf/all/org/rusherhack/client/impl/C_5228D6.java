package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class C_5228D6 extends ԁ<NumberSetting<?>> {
   private boolean U;
   private double ɝ;
   private boolean Ŏ;
   private final Animation И;
   private String ӷ;
   private static final long j = C_D10D50.a(2455530440180597639L, -6100848837632097136L, MethodHandles.lookup().lookupClass()).a(55372856092056L);
   private static final String l;
   private static final long[] m;
   private static final Integer[] q;
   private static final Map r;
   private static final long z;
   private static final Object[] R = new Object[85];
   private static final String[] S = new String[85];

   @Override
   public String Қ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 03: ldc2_w 41253453695196
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6972204535552797893
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 51
      // 17: ldc2_w -6978545662794079141
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 20: ifeq 50
      // 23: goto 33
      // 26: ldc2_w -6973579518170086211
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/RuntimeException
      // 2f: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -6979607328084682139
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 3d: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001_" ]
      // 42: areturn
      // 43: ldc2_w -6973579518170086211
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast java/lang/RuntimeException
      // 4c: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 4f: athrow
      // 50: aload 0
      // 51: ldc2_w -6980030384115638435
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 5a: checkcast org/rusherhack/core/setting/NumberSetting
      // 5d: ldc2_w -6980556960621593679
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/core/setting/Setting.getDisplayName ()Ljava/lang/String;
      // 66: areturn
   }

   @Override
   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 003: ldc2_w 15942329275545
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 244410735275679566
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 243777444740036638
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 021: iload 4
      // 023: ifne 101
      // 026: ifeq 0fc
      // 029: goto 039
      // 02c: ldc2_w 251627200189815032
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/RuntimeException
      // 035: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 038: athrow
      // 039: iload 0
      // 03a: ldc2_w 251824858992104909
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokestatic java/lang/Character.isDigit (C)Z
      // 043: iload 4
      // 045: ifne 06c
      // 048: goto 058
      // 04b: ldc2_w 251627200189815032
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/lang/RuntimeException
      // 054: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 057: athrow
      // 058: ifne 0cd
      // 05b: goto 06b
      // 05e: ldc2_w 251627200189815032
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/RuntimeException
      // 067: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 06a: athrow
      // 06b: iload 0
      // 06c: sipush 5115
      // 06f: ldc2_w 4704715980323754143
      // 072: lload 2
      // 073: lxor
      // 074: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: bipush 1
      // 07a: dup
      // 07b: pop2
      // 07c: iload 4
      // 07e: ifne 0b5
      // 081: if_icmpeq 0cd
      // 084: goto 094
      // 087: ldc2_w 251627200189815032
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/RuntimeException
      // 090: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 093: athrow
      // 094: iload 0
      // 095: sipush 14102
      // 098: ldc2_w 7037072816636408947
      // 09b: lload 2
      // 09c: lxor
      // 09d: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: bipush 1
      // 0a3: dup
      // 0a4: pop2
      // 0a5: goto 0b5
      // 0a8: ldc2_w 251627200189815032
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast java/lang/RuntimeException
      // 0b1: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0b4: athrow
      // 0b5: iload 4
      // 0b7: ifne 0f9
      // 0ba: if_icmpne 0f7
      // 0bd: goto 0cd
      // 0c0: ldc2_w 251627200189815032
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/RuntimeException
      // 0c9: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0cc: athrow
      // 0cd: aload 1
      // 0ce: dup
      // 0cf: ldc2_w 244988677970134560
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 0d8: iload 0
      // 0d9: invokedynamic makeConcatWithConstants (Ljava/lang/String;C)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0de: ldc2_w 244988677970134560
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: putfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 0e7: goto 0f7
      // 0ea: ldc2_w 251627200189815032
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast java/lang/RuntimeException
      // 0f3: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0f6: athrow
      // 0f7: bipush 1
      // 0f8: dup
      // 0f9: dup
      // 0fa: pop2
      // 0fb: ireturn
      // 0fc: aload 1
      // 0fd: iload 0
      // 0fe: invokespecial org/rusherhack/client/impl/C_A80DA6.charTyped (C)Z
      // 101: ireturn
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 003: ldc2_w 94843960736987
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3109184109821245196
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 013: istore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: ldc2_w 3107565613916246108
      // 01d: lload 4
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 024: iload 6
      // 026: ifne 16e
      // 029: ifeq 167
      // 02c: goto 03d
      // 02f: ldc2_w 3116400402944946362
      // 032: lload 4
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/RuntimeException
      // 039: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 03c: athrow
      // 03d: iload 0
      // 03e: iload 6
      // 040: ifne 166
      // 043: goto 054
      // 046: ldc2_w 3116400402944946362
      // 049: lload 4
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/lang/RuntimeException
      // 050: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 053: athrow
      // 054: tableswitch 270 256 259 46 46 270 133
      // 074: ldc2_w 3116400402944946362
      // 077: lload 4
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/RuntimeException
      // 07e: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 081: athrow
      // 082: aload 1
      // 083: bipush 0
      // 084: ifne 15f
      // 087: bipush 2
      // 088: bipush 5
      // 089: iand
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: ldc2_w 3107565613916246108
      // 090: lload 4
      // 092: pop2
      // 093: pop2
      // 094: putfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 097: aload 1
      // 098: ldc2_w 3109157702984361395
      // 09b: lload 4
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/client/impl/C_5228D6.Ĕ ()V
      // 0a2: goto 0d4
      // 0a5: ldc2_w 3116400402944946362
      // 0a8: lload 4
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast java/lang/RuntimeException
      // 0af: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0b2: athrow
      // 0b3: pop
      // 0b4: aload 1
      // 0b5: ldc2_w 3108997660285749635
      // 0b8: lload 4
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield org/rusherhack/client/impl/C_5228D6.И Lorg/rusherhack/core/animation/Animation;
      // 0bf: ldc2_w 3115238943371812759
      // 0c2: lload 4
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokevirtual org/rusherhack/core/animation/Animation.restart ()Lorg/rusherhack/core/animation/Animation;
      // 0c9: ldc2_w 3116488359589527391
      // 0cc: lload 4
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual org/rusherhack/core/animation/Animation.play ()Lorg/rusherhack/core/animation/Animation;
      // 0d3: pop
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: dup
      // 0d7: pop2
      // 0d8: ireturn
      // 0d9: aload 1
      // 0da: ldc2_w 3108618279370763874
      // 0dd: lload 4
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 0e4: ldc2_w 3114531495731954584
      // 0e7: lload 4
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual java/lang/String.length ()I
      // 0ee: iload 6
      // 0f0: ifne 15e
      // 0f3: ifle 15a
      // 0f6: goto 107
      // 0f9: ldc2_w 3116400402944946362
      // 0fc: lload 4
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast java/lang/RuntimeException
      // 103: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 106: athrow
      // 107: aload 1
      // 108: ldc2_w 3108618279370763874
      // 10b: lload 4
      // 10d: pop2
      // 10e: pop2
      // 10f: getfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 112: bipush 3
      // 113: bipush 2
      // 114: ishr
      // 115: bipush 1
      // 116: dup
      // 117: pop2
      // 118: aload 1
      // 119: dup_x2
      // 11a: ldc2_w 3108618279370763874
      // 11d: lload 4
      // 11f: pop2
      // 120: pop2
      // 121: getfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 124: ldc2_w 3114531495731954584
      // 127: lload 4
      // 129: pop2
      // 12a: pop2
      // 12b: invokevirtual java/lang/String.length ()I
      // 12e: bipush 2
      // 12f: bipush 3
      // 130: ixor
      // 131: dup
      // 132: dup
      // 133: pop2
      // 134: isub
      // 135: ldc2_w 3115907142119715192
      // 138: lload 4
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 13f: ldc2_w 3108618279370763874
      // 142: lload 4
      // 144: pop2
      // 145: pop2
      // 146: putfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 149: goto 15a
      // 14c: ldc2_w 3116400402944946362
      // 14f: lload 4
      // 151: pop2
      // 152: pop2
      // 153: checkcast java/lang/RuntimeException
      // 156: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 159: athrow
      // 15a: bipush 1
      // 15b: dup
      // 15c: dup
      // 15d: pop2
      // 15e: ireturn
      // 15f: goto 083
      // 162: bipush 1
      // 163: dup
      // 164: dup
      // 165: pop2
      // 166: ireturn
      // 167: aload 1
      // 168: iload 0
      // 169: iload 2
      // 16a: iload 3
      // 16b: invokespecial org/rusherhack/client/impl/C_A80DA6.keyTyped (III)Z
      // 16e: ireturn
   }

   public C_5228D6(PanelBase<?> var1, C_007646 var2, NumberSetting<?> var3) {
      long var4 = j ^ 34500114493604L;
      int var10004 = 3 & 4;
      int var10008 = 2 & 5;
      super(var1, var2, var3);
      boolean var10010 = true;
      long var10009 = 2829759287096140887L;
      this.U = (boolean)var10008;
      long var10007 = 2830154465782361480L;
      this.ɝ = 0.0;
      boolean var10006 = true;
      long var10005 = 2836989950354086947L;
      this.Ŏ = (boolean)var10004;
      var10005 = 2829082162726144776L;
      this.И = new Animation(Easing.SINE_PULSE, z);
      long var10002 = 2835947221305336349L;
      this.ӷ = "";
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 003: ldc2_w 12870644485774
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2777780270285666983
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2779276463822452502
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 029: iload 8
      // 02b: ifne 14a
      // 02e: ifeq 13e
      // 031: goto 042
      // 034: ldc2_w -2780145586952928529
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast java/lang/RuntimeException
      // 03e: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 041: athrow
      // 042: iload 0
      // 043: iload 8
      // 045: ifne 0f2
      // 048: goto 059
      // 04b: ldc2_w -2780145586952928529
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/RuntimeException
      // 055: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 058: athrow
      // 059: lookupswitch 141 2 0 41 2 75
      // 074: ldc2_w -2780145586952928529
      // 077: lload 6
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/RuntimeException
      // 07e: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 081: athrow
      // 082: aload 5
      // 084: bipush 0
      // 085: ifne 084
      // 088: bipush 3
      // 089: bipush 1
      // 08a: ishr
      // 08b: dup
      // 08c: dup
      // 08d: pop2
      // 08e: iload 8
      // 090: ifne 085
      // 093: ldc2_w -2778923554264409475
      // 096: lload 6
      // 098: pop2
      // 099: pop2
      // 09a: putfield org/rusherhack/client/impl/C_5228D6.U Z
      // 09d: bipush 3
      // 09e: bipush 5
      // 09f: iand
      // 0a0: dup
      // 0a1: dup
      // 0a2: pop2
      // 0a3: ireturn
      // 0a4: aload 5
      // 0a6: dup
      // 0a7: dup_x1
      // 0a8: bipush 5
      // 0a9: bipush 2
      // 0aa: ishr
      // 0ab: dup
      // 0ac: dup
      // 0ad: pop2
      // 0ae: ldc2_w -2777287755890843127
      // 0b1: lload 6
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: putfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 0b8: ldc2_w -2777633100805449457
      // 0bb: lload 6
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0c2: checkcast org/rusherhack/core/setting/NumberSetting
      // 0c5: ldc2_w -2780952176289753639
      // 0c8: lload 6
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cf: checkcast java/lang/Number
      // 0d2: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0d5: ldc2_w -2778340346218030025
      // 0d8: lload 6
      // 0da: pop2
      // 0db: pop2
      // 0dc: putfield org/rusherhack/client/impl/C_5228D6.ӷ Ljava/lang/String;
      // 0df: bipush 3
      // 0e0: bipush 1
      // 0e1: ishr
      // 0e2: dup
      // 0e3: dup
      // 0e4: pop2
      // 0e5: ireturn
      // 0e6: aload 5
      // 0e8: ldc2_w -2777287755890843127
      // 0eb: lload 6
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 0f2: iload 8
      // 0f4: ifne 13d
      // 0f7: ifeq 139
      // 0fa: goto 10b
      // 0fd: ldc2_w -2780145586952928529
      // 100: lload 6
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/RuntimeException
      // 107: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 10a: athrow
      // 10b: aload 5
      // 10d: dup
      // 10e: bipush 3
      // 10f: bipush 3
      // 110: ixor
      // 111: bipush 1
      // 112: dup
      // 113: pop2
      // 114: ldc2_w -2777287755890843127
      // 117: lload 6
      // 119: pop2
      // 11a: pop2
      // 11b: putfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 11e: ldc2_w -2778527992649181210
      // 121: lload 6
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual org/rusherhack/client/impl/C_5228D6.Ĕ ()V
      // 128: goto 139
      // 12b: ldc2_w -2780145586952928529
      // 12e: lload 6
      // 130: pop2
      // 131: pop2
      // 132: checkcast java/lang/RuntimeException
      // 135: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 138: athrow
      // 139: bipush 1
      // 13a: dup
      // 13b: dup
      // 13c: pop2
      // 13d: ireturn
      // 13e: aload 5
      // 140: ldc2_w -2777287755890843127
      // 143: lload 6
      // 145: pop2
      // 146: pop2
      // 147: getfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 14a: iload 8
      // 14c: ifne 199
      // 14f: ifeq 191
      // 152: goto 163
      // 155: ldc2_w -2780145586952928529
      // 158: lload 6
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/RuntimeException
      // 15f: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 162: athrow
      // 163: aload 5
      // 165: dup
      // 166: bipush 2
      // 167: bipush 5
      // 168: iand
      // 169: bipush 1
      // 16a: dup
      // 16b: pop2
      // 16c: ldc2_w -2777287755890843127
      // 16f: lload 6
      // 171: pop2
      // 172: pop2
      // 173: putfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 176: ldc2_w -2778527992649181210
      // 179: lload 6
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual org/rusherhack/client/impl/C_5228D6.Ĕ ()V
      // 180: goto 191
      // 183: ldc2_w -2780145586952928529
      // 186: lload 6
      // 188: pop2
      // 189: pop2
      // 18a: checkcast java/lang/RuntimeException
      // 18d: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 190: athrow
      // 191: aload 5
      // 193: dload 1
      // 194: dload 3
      // 195: iload 0
      // 196: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // 199: ireturn
   }

   @Override
   public void mouseReleased(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 03: ldc2_w 4162170889978
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 3538675534089272605
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: iload 8
      // 1d: ifeq 96
      // 20: iload 0
      // 21: ifne 8e
      // 24: goto 35
      // 27: ldc2_w 3539539225882651291
      // 2a: lload 6
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast java/lang/RuntimeException
      // 31: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 34: athrow
      // 35: aload 5
      // 37: iload 8
      // 39: ifeq 90
      // 3c: goto 4d
      // 3f: ldc2_w 3539539225882651291
      // 42: lload 6
      // 44: pop2
      // 45: pop2
      // 46: checkcast java/lang/RuntimeException
      // 49: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 4c: athrow
      // 4d: ldc2_w 3538509607689024009
      // 50: lload 6
      // 52: pop2
      // 53: pop2
      // 54: getfield org/rusherhack/client/impl/C_5228D6.U Z
      // 57: ifeq 8e
      // 5a: goto 6b
      // 5d: ldc2_w 3539539225882651291
      // 60: lload 6
      // 62: pop2
      // 63: pop2
      // 64: checkcast java/lang/RuntimeException
      // 67: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 6a: athrow
      // 6b: aload 5
      // 6d: bipush 2
      // 6e: bipush 5
      // 6f: iand
      // 70: bipush 1
      // 71: dup
      // 72: pop2
      // 73: ldc2_w 3538509607689024009
      // 76: lload 6
      // 78: pop2
      // 79: pop2
      // 7a: putfield org/rusherhack/client/impl/C_5228D6.U Z
      // 7d: goto 8e
      // 80: ldc2_w 3539539225882651291
      // 83: lload 6
      // 85: pop2
      // 86: pop2
      // 87: checkcast java/lang/RuntimeException
      // 8a: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 8d: athrow
      // 8e: aload 5
      // 90: dload 1
      // 91: dload 3
      // 92: iload 0
      // 93: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseReleased (DDI)V
      // 96: return
   }

   @Override
   public boolean Ѣ() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public String Ъ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 03: ldc2_w 95850764290609
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6758789338172506598
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 44
      // 17: ldc2_w 6758296759419872950
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_5228D6.Ŏ Z
      // 20: ifeq 43
      // 23: goto 33
      // 26: ldc2_w 6761500398499759696
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/RuntimeException
      // 2f: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 32: athrow
      // 33: ldc ""
      // 35: areturn
      // 36: ldc2_w 6761500398499759696
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast java/lang/RuntimeException
      // 3f: invokestatic org/rusherhack/client/impl/C_5228D6.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 42: athrow
      // 43: aload 0
      // 44: ldc2_w 6758920013382376880
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 4d: checkcast org/rusherhack/core/setting/NumberSetting
      // 50: ldc2_w 6761348301445566802
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/core/setting/NumberSetting.getDisplayValue ()Ljava/lang/String;
      // 59: areturn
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
      // 000: getstatic org/rusherhack/client/impl/C_5228D6.j J
      // 003: ldc2_w 55869347937980
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 11
      // 00c: ldc2_w -6242596291972094629
      // 00f: lload 6
      // 011: invokedynamic u (JJ)Z bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 11
      // 018: dup
      // 019: dup2
      // 01a: ldc2_w -6250892289772608501
      // 01d: lload 6
      // 01f: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelBase; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w -6242309840842091663
      // 027: lload 6
      // 029: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: astore 9
      // 030: ldc2_w -6250892289772608501
      // 033: lload 6
      // 035: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelBase; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -6242493824882062594
      // 03d: lload 6
      // 03f: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: pop
      // 045: dload 2
      // 046: dload 4
      // 048: ldc2_w -6242654207508650836
      // 04b: lload 6
      // 04d: invokedynamic r (Ljava/lang/Object;DDJJ)I bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: dup_x1
      // 053: ldc2_w -6243028048522477658
      // 056: lload 6
      // 058: invokedynamic Ò (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: istore 10
      // 05f: aload 11
      // 061: ldc2_w -6250464059157796547
      // 064: lload 6
      // 066: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: checkcast org/rusherhack/core/setting/NumberSetting
      // 06e: ldc2_w -6243162969044804277
      // 071: lload 6
      // 073: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Number; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: astore 0
      // 079: istore 8
      // 07b: aload 11
      // 07d: ldc2_w -6250464059157796547
      // 080: lload 6
      // 082: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: checkcast org/rusherhack/core/setting/NumberSetting
      // 08a: ldc2_w -6248931816214858839
      // 08d: lload 6
      // 08f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Number; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: astore 12
      // 096: aload 11
      // 098: iload 8
      // 09a: ifeq 1b1
      // 09d: ldc2_w -6242694263402337713
      // 0a0: lload 6
      // 0a2: invokedynamic U (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ifeq 158
      // 0aa: goto 0b8
      // 0ad: ldc2_w -6244019652815523107
      // 0b0: lload 6
      // 0b2: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: dload 2
      // 0b9: aload 11
      // 0bb: ldc2_w -6242097674722970404
      // 0be: lload 6
      // 0c0: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: dsub
      // 0c6: aload 11
      // 0c8: ldc2_w -6248823060338352224
      // 0cb: lload 6
      // 0cd: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ddiv
      // 0d3: dstore 13
      // 0d5: aload 11
      // 0d7: aload 0
      // 0d8: ldc2_w -6242221275825444656
      // 0db: lload 6
      // 0dd: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 12
      // 0e4: ldc2_w -6242221275825444656
      // 0e7: lload 6
      // 0e9: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 0
      // 0ef: ldc2_w -6242221275825444656
      // 0f2: lload 6
      // 0f4: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: dsub
      // 0fa: dload 13
      // 0fc: dmul
      // 0fd: dadd
      // 0fe: dup2
      // 0ff: dstore 15
      // 101: bipush 2
      // 102: bipush 1
      // 103: dup
      // 104: pop2
      // 105: ldc2_w -6243899893252903459
      // 108: lload 6
      // 10a: invokedynamic u (DIJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: dup2
      // 110: dstore 15
      // 112: aload 0
      // 113: ldc2_w -6242221275825444656
      // 116: lload 6
      // 118: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: aload 12
      // 11f: ldc2_w -6242221275825444656
      // 122: lload 6
      // 124: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w -6242924948818762792
      // 12c: lload 6
      // 12e: invokedynamic u (DDDJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: dstore 15
      // 135: ldc2_w -6250464059157796547
      // 138: lload 6
      // 13a: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: checkcast org/rusherhack/core/setting/NumberSetting
      // 142: dload 15
      // 144: bipush 1
      // 145: dup
      // 146: pop2
      // 147: bipush 2
      // 148: bipush 3
      // 149: ixor
      // 14a: dup
      // 14b: dup_x1
      // 14c: dup
      // 14d: pop2
      // 14e: ldc2_w -6244197992520927961
      // 151: lload 6
      // 153: invokedynamic r (Ljava/lang/Object;DZZJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 9
      // 15a: dconst_0
      // 15b: dup2
      // 15c: aload 11
      // 15e: ldc2_w -6248823060338352224
      // 161: lload 6
      // 163: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: aload 11
      // 16a: bipush 3
      // 16b: bipush 4
      // 16c: iand
      // 16d: bipush 1
      // 16e: dup
      // 16f: pop2
      // 170: ldc2_w -6250207130051200603
      // 173: lload 6
      // 175: invokedynamic r (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w -6242796594223607361
      // 17d: lload 6
      // 17f: invokedynamic j (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w -6250802431341693098
      // 187: lload 6
      // 189: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ldc2_w -6242017983528733649
      // 191: lload 6
      // 193: invokedynamic r (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: aload 11
      // 19a: ldc2_w -6250464059157796547
      // 19d: lload 6
      // 19f: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: checkcast org/rusherhack/core/setting/NumberSetting
      // 1a7: ldc2_w -6243629699227703829
      // 1aa: lload 6
      // 1ac: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: checkcast java/lang/Number
      // 1b4: ldc2_w -6242221275825444656
      // 1b7: lload 6
      // 1b9: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: aload 0
      // 1bf: ldc2_w -6242221275825444656
      // 1c2: lload 6
      // 1c4: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: dsub
      // 1ca: aload 12
      // 1cc: ldc2_w -6242221275825444656
      // 1cf: lload 6
      // 1d1: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: aload 0
      // 1d7: ldc2_w -6242221275825444656
      // 1da: lload 6
      // 1dc: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: dsub
      // 1e2: ddiv
      // 1e3: dstore 13
      // 1e5: aload 9
      // 1e7: aload 11
      // 1e9: dup
      // 1ea: dup_x2
      // 1eb: dload 13
      // 1ed: aload 11
      // 1ef: ldc2_w -6242385125158165616
      // 1f2: lload 6
      // 1f4: invokedynamic U (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w 0.2
      // 1fc: ldc2_w -6243582293022255540
      // 1ff: lload 6
      // 201: invokedynamic u (DDDJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: d2f
      // 207: f2d
      // 208: ldc2_w -6242385125158165616
      // 20b: lload 6
      // 20d: invokedynamic Ò (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w -6248823060338352224
      // 215: lload 6
      // 217: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: aload 11
      // 21e: ldc2_w -6242385125158165616
      // 221: lload 6
      // 223: invokedynamic U (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: dmul
      // 229: dconst_0
      // 22a: aload 11
      // 22c: ldc2_w -6248823060338352224
      // 22f: lload 6
      // 231: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ldc2_w -6242924948818762792
      // 239: lload 6
      // 23b: invokedynamic u (DDDJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: dstore 15
      // 242: dconst_0
      // 243: dup2
      // 244: dload 15
      // 246: ldc2_w 0.1
      // 249: ldc2_w -6243690679975643487
      // 24c: lload 6
      // 24e: invokedynamic u (DDJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 11
      // 255: bipush 3
      // 256: bipush 4
      // 257: iand
      // 258: bipush 1
      // 259: dup
      // 25a: pop2
      // 25b: ldc2_w -6250207130051200603
      // 25e: lload 6
      // 260: invokedynamic r (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: iload 10
      // 267: ldc2_w -6242017983528733649
      // 26a: lload 6
      // 26c: invokedynamic r (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: iload 8
      // 273: ifeq 313
      // 276: ldc2_w -6250428433068733468
      // 279: lload 6
      // 27b: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/animation/Animation; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w -6243863621427203063
      // 283: lload 6
      // 285: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ifeq 311
      // 28d: goto 29b
      // 290: ldc2_w -6244019652815523107
      // 293: lload 6
      // 295: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: athrow
      // 29b: aload 9
      // 29d: aload 11
      // 29f: ldc2_w -6250428433068733468
      // 2a2: lload 6
      // 2a4: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/animation/Animation; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: ldc2_w -6250783199447698531
      // 2ac: lload 6
      // 2ae: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: dstore 13
      // 2b5: dconst_0
      // 2b6: dup2
      // 2b7: aload 11
      // 2b9: ldc2_w -6248823060338352224
      // 2bc: lload 6
      // 2be: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: aload 11
      // 2c5: bipush 3
      // 2c6: bipush 3
      // 2c7: ixor
      // 2c8: bipush 1
      // 2c9: dup
      // 2ca: pop2
      // 2cb: ldc2_w -6250207130051200603
      // 2ce: lload 6
      // 2d0: invokedynamic r (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: ldc2_w -6250676533910724821
      // 2d8: lload 6
      // 2da: invokedynamic j (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ldc2_w 255.0
      // 2e2: dload 13
      // 2e4: dmul
      // 2e5: ldc2_w 100.0
      // 2e8: ldc2_w -6249874042946467871
      // 2eb: lload 6
      // 2ed: invokedynamic u (DDJJ)D bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: d2i
      // 2f3: ldc2_w -6249192656868190936
      // 2f6: lload 6
      // 2f8: invokedynamic u (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w -6250802431341693098
      // 300: lload 6
      // 302: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: ldc2_w -6242017983528733649
      // 30a: lload 6
      // 30c: invokedynamic r (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: aload 11
      // 313: aload 1
      // 314: dload 2
      // 315: dload 4
      // 317: invokespecial org/rusherhack/client/impl/C_A80DA6.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 31a: ldc2_w -6242153392794158845
      // 31d: lload 6
      // 31f: invokedynamic u (JJ)Z bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: ifne 354
      // 327: iload 8
      // 329: ifeq 349
      // 32c: goto 33a
      // 32f: ldc2_w -6244019652815523107
      // 332: lload 6
      // 334: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: athrow
      // 33a: bipush 0
      // 33b: goto 34a
      // 33e: ldc2_w -6244019652815523107
      // 341: lload 6
      // 343: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: athrow
      // 349: bipush 1
      // 34a: ldc2_w -6250344909718303792
      // 34d: lload 6
      // 34f: invokedynamic u (ZJJ)V bsm=org/rusherhack/client/impl/C_5228D6.l (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: return
   }

   private void Ĕ() {
      long var1 = j ^ 23317211485442L;
      C_5228D6 var3 = this;

      try {
         long var7 = 216106713004442243L;
         NumberSetting var6 = (NumberSetting)var3.ƀ;
         long var10 = 215403865907070907L;
         var10 = 214432030370154051L;
         double var8 = Double.parseDouble(var3.ӷ);
         var10 = 209345352927432832L;
         var6.setValue(var8);
      } catch (NumberFormatException var4) {
         long var10000 = 215481588926006156L;
         Logger var5 = C_D4316F.Ԥ;
         long var10002 = 215395021325621870L;
         String var10001 = InputBuilder.$(l);
         int var10004 = 1;
         Object[] var9 = new Object[2];
         var10004 = (boolean)1;
         var10004 = 5 >> 3;
         int var10006 = 1;
         long var15 = 215403865907070907L;
         var9[var10004] = this.ӷ;
         var10006 = 3 >> 1;
         var9[3 >> 1] = var4;
         l<"r">(var5, var10001, var9, 216053471996614045L, var1);
      }
   }

   static {
      j();
      long var16 = j ^ 27687112169704L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("?k\u0084+8!µiÀù¯¢3â+xo¾~\\qãÊ\u0010Ñ|Ò9\u0010ðAO".getBytes("ISO-8859-1"));
      String var26 = b(var20).intern();
      int var10001 = -1;
      l = var26;
      r = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var8 = 0;
      String var9 = "XåÓÿøØ¯\fZ\u0087·¾E\u001bü/";
      int var10 = "XåÓÿøØ¯\fZ\u0087·¾E\u001bü/".length();
      byte var7 = 0;

      do {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         var10001 = var8++;
         long var13 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte[] var15 = var5.doFinal(
            new byte[]{
               (byte)((int)(var13 >>> 56)),
               (byte)((int)(var13 >>> 48)),
               (byte)((int)(var13 >>> 40)),
               (byte)((int)(var13 >>> 32)),
               (byte)((int)(var13 >>> 24)),
               (byte)((int)(var13 >>> 16)),
               (byte)((int)(var13 >>> 8)),
               (byte)((int)var13)
            }
         );
         long var10004 = ((long)var15[0] & 255L) << 56
            | ((long)var15[1] & 255L) << 48
            | ((long)var15[2] & 255L) << 40
            | ((long)var15[3] & 255L) << 32
            | ((long)var15[4] & 255L) << 24
            | ((long)var15[5] & 255L) << 16
            | ((long)var15[6] & 255L) << 8
            | (long)var15[7] & 255L;
         byte var31 = -1;
         var11[var10001] = var10004;
      } while (var7 < var10);

      m = var11;
      q = new Integer[2];
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -694578503408961195L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)((int)(var2 >>> 56)),
            (byte)((int)(var2 >>> 48)),
            (byte)((int)(var2 >>> 40)),
            (byte)((int)(var2 >>> 32)),
            (byte)((int)(var2 >>> 24)),
            (byte)((int)(var2 >>> 16)),
            (byte)((int)(var2 >>> 8)),
            (byte)((int)var2)
         }
      );
      long var29 = ((long)var4[0] & 255L) << 56
         | ((long)var4[1] & 255L) << 48
         | ((long)var4[2] & 255L) << 40
         | ((long)var4[3] & 255L) << 32
         | ((long)var4[4] & 255L) << 24
         | ((long)var4[5] & 255L) << 16
         | ((long)var4[6] & 255L) << 8
         | (long)var4[7] & 255L;
      byte var25 = -1;
      z = var29;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18;
      if (q[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = m[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_5228D6", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_5228D6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (S[var4] != null) {
         return var4;
      } else {
         Object var5 = R[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 7;
               case 2 -> 38;
               case 3 -> 34;
               case 4 -> 62;
               case 5 -> 63;
               case 6 -> 30;
               case 7 -> 56;
               case 8 -> 1;
               case 9 -> 40;
               case 10 -> 54;
               case 11 -> 47;
               case 12 -> 0;
               case 13 -> 35;
               case 14 -> 48;
               case 15 -> 4;
               case 16 -> 6;
               case 17 -> 42;
               case 18 -> 49;
               case 19 -> 24;
               case 20 -> 22;
               case 21 -> 46;
               case 22 -> 13;
               case 23 -> 3;
               case 24 -> 29;
               case 25 -> 58;
               case 26 -> 16;
               case 27 -> 61;
               case 28 -> 23;
               case 29 -> 60;
               case 30 -> 5;
               case 31 -> 26;
               case 32 -> 32;
               case 33 -> 36;
               case 34 -> 14;
               case 35 -> 53;
               case 36 -> 50;
               case 37 -> 12;
               case 38 -> 8;
               case 39 -> 9;
               case 40 -> 51;
               case 41 -> 41;
               case 42 -> 43;
               case 43 -> 39;
               case 44 -> 20;
               case 45 -> 18;
               case 46 -> 37;
               case 47 -> 52;
               case 48 -> 45;
               case 49 -> 19;
               case 50 -> 28;
               case 51 -> 17;
               case 52 -> 27;
               case 53 -> 10;
               case 54 -> 11;
               case 55 -> 31;
               case 56 -> 2;
               case 57 -> 44;
               case 58 -> 55;
               case 59 -> 33;
               case 60 -> 15;
               case 61 -> 21;
               case 62 -> 57;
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

            S[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      R[0] = "_GQg,6C]S;6\"S^\u0018*2*U[Bg7.@Y\u0018ɪ";
      R[1] = boolean.class;
      S[1] = "java/lang/Boolean";
      R[2] = "a'2\u000e$\"}=0R>6m>{C9%k{&E\"#g;2\u000e\u0018\"c70R\u00052z!<N1";
      R[3] = "S\u0017Emu(X\u0018T\"\u00151T\u0014V~";
      R[4] = "_8 }3-C\"\"!)9S!i0.*Ud2'(4Cd\n250e>.?2";
      R[5] = double.class;
      S[5] = "java/lang/Double";
      R[6] = "\u0004>WS\u0019\u0011\u0018$U\u000f\u0003\u0005\b'\u001e\u001e\u0007\r\u000e\"DS\u0002\t\u001b \u001e'";
      R[7] = int.class;
      S[7] = "java/lang/Integer";
      R[8] = "\u001ew^y\u000f)\u0002m\\%\u0015=\u0012n\u00174\u00115\u0014kMy\u00141\u0001i\u0017ɵ";
      R[9] = "\rqZS\u0000y\u0011kX\u000f\u001am\u0001h\u0013\u001e\u001d~\u0007-N\u0018\u0006x\u000bmZS!i\u0016wT\u0013\u0015";
      R[10] = "|bab1Nwmp-P@|ftw";
      R[11] = "/\n;W\b'$\u0005*\u0018k*1\u0003";
      R[12] = "r\u001aX~\u0012`n\u0000Z\"\bt~\u0003\u00113\u000fgxF^>\tx|\u001cV?\u000e;\\\u0006V=\u0001at\u0007Q";
      R[13] = void.class;
      S[13] = "java/lang/Void";
      R[14] = "\u0003~\u0000<d\u0014\u001fd\u0002`~\u0000\u000fgIqz\b\tb\u0013<\u007f\f\u001c`IÕ";
      R[15] = "{D`JD+g^b\u0016^?w])\u0007Z7qXsJ_3dZ)Ĺ";
      R[16] = "`4R6\u000e[}!\n\u0014OVe'";
      R[17] = "-n[\u001e\u0018m&aJQdt){D\u0012SD?lH\u000fBh(a";
      R[18] = "e<5'|`y&7{fti%|jb|o &'gxz\"|Ԉ";
      R[19] = "\tP\nk]\u0001\u0015J\b7G\u0015\u0005IC&C\u001d\u0003L\u0019kN\u0004\u000f\f\u0018,\u0001\u0004\u0007L\b)\u0001$\u0007L\b)f\u0000\u0003O/$\\\u0011";
      R[20] = "/5\u0013\u0016$Q3/\u0011J>E#,Z[:M%)\u0000\u00167T)i\u0001QxT!)\u0011Txt!)\u0011T\u0014E3\"";
      R[21] = "\tJ\u001e\u000eX\u001e\u0015P\u001cRB\n\u0005SWCF\u0002\u0003V\r\u000eK\u001b\u000f\u0016\u000bED\u000f\u0003JWix\u000e\b\\\u001cRO\u0019T|";
      R[22] = "!duMi/=~w\u0011s;-}<\u0000w3+xfMz*'8`\u0006u>+d<\u0005t4:8[%t4:Dw\r\u007f?<s`";
      R[23] = "\u0002N_43!\u001eT]h)5\u000eW\u0016y.&\b\u0012Mn(8\u001e\u0012{u-;\u001fiLs-'";
      R[24] = "\u001ccQV#R\u0017l@\u0019^J\u0004kIP";
      R[25] = "Y\u001a[ L\u001eR\u0015Jo!\u001aR\tL\"\u0016\u0017A";
      R[26] = char.class;
      S[26] = "java/lang/Character";
      R[27] = "\ry8NWL\u0011c:\u0012MX\u0001`q\u0003JK\u0007%3\u000fB^\u000be8Nlu\rl";
      R[28] = "\u0003>6R+Vv\u001e=]:\u0019\u0017\u00106V>Cc";
      R[29] = "N,\u0010}nrR6\u0012!tfB5Y0pnD0\u0003}}wHp\u0002'ukRp>=lrU\u001c\u0002:pcD,";
      R[30] = "{\u0001c}\u0016Cg\u001ba!\fWw\u0018*0\b_q\u001dp}л";
      R[31] = "\u000bw\u0005e6D\u0017m\u00079,P\u0007nL(+C\u0001+\u000e$#V\rk\u0005e\b^\u0003b\u00079";
      R[32] = "\u0000\u0011m%}\u001f\u000b\u001e|j\u0017\u001c\u001f\u0012w!";
      R[33] = "\u000fP5`\t \u0013J7<\u00134\u0003I|-\u0014'\u0005\f3 \u00128\u0001V;!\u0015{%C!'\u00152";
      R[34] = "'Za1\"Gp\u0001o9I\u0016s@E6/\u0018{AeWs\u0003{Gb(p\u0003%N\u0000";
      R[35] = "\u0006\u0015M-ki\u0003\u0007R;\u0004s\u001d+S3enf\u0006^3{#\\\u0002Q,|\u0012\u001e^Q<4w_\\L\\";
      R[36] = "\b\u000eYD*\u0015SI\\IG\u0019T\tS\u000e?\u001fV\u001cB\u0019GCJ\u001e\u0004\u0016%\u0015X\u001cSt|\u0000YO\\\u0016*\u0012[\u0018>O?\u0013\b\u0017\\\u0019-\u0011_u\u0005\f,BP\u0017S\u001e.\u00152";
      R[37] = "\u0001\u0016J\u0010t\u0012N\u0012\u0006A\u000bER\u0000i\u0019oWR|\t\u0002sGT\u0003LHiS?";
      R[38] = "]DSN\u001c<A\u0013T\u000e,\\z;w)tZ\u007f&w~J>RM\nEViU\r";
      R[39] = "\u001es(jQX\u001f*~)-N\u0003&ldWT\u0018#\u0017%GL\u0007-z\"KV\u0000L*rTL\u001f!-~NK~,('_I\u0013-qq\u001c5";
      R[40] = "\u001e;Sv|\u0013\\&Ia\u0003BU\u000f]orBH89~:@Ng\\?8].";
      R[41] = "h8\rp\u0014\u00133\u007f\b}y\u00045>\f,yE*(P\"\u001b\u00138*\u0007@D\u0014+:\u000b-C\u00181=j{\u0001\u0015h!\b-\u0013\u0017?C";
      R[42] = "4Iq\u001aoXo\u000et\u0017\u0002OiOpF\u0002\u000evY,H`Xd[{*9Me\btHo_g_\u0016\u0011z^4PtGh\\c2";
      R[43] = "2\u001aL-A]eAB%*\u0018f\u0000s\"N\u001ef|\u00163AYi\u001e@!C\u000e\u000bMA'C^;LU.Jc";
      R[44] = "r\u0007ZUv>%\\T]\u001do&\u001dwRfx/\bJmtd6\f;S\"?9\u001dVR{iza";
      R[45] = "b+fiVG5pha=\u000261YfY\u00046M<wVC9/jeT\u0014[5>l]I>t<q=\u0001b.g?X@`3\u0007>Q\u00152p7?E\u001c;M";
      R[46] = "\u001d\u001c\u00009M\u0019NH\fw+\u001btH\u001fb\u0013\u0000\u0016\u0019MaEr\u001fL\u0015?Y\u0010N\u001e\u0016i+";
      R[47] = "6Id\u0012QQtT~\u0005.\u0019bL\u007fb\u001e\rlUqR\\\u0010vB\u000e";
      R[48] = "\u001f0Ut\u0015\"P4\u0019%jρ!\"\u0011w\n*Dc\u0013jj";
      R[49] = "Ld]8?\"Od\u00031]1\u0011cR'0\u0003\u001fzE.]f\u000eu\u0002!?0\u001cwUC";
      R[50] = "\u0011\"7\u000b@\u001b\u000ft*\u00109\u0017\u0005w)8T\u0010\u0003w0\r]\u0016\u007f%.\t\u0003\u0019\u001ds<\u000bT{Df=X[\u0019\u0012t?\u000f9@\u0007ul\u0000[\u0016\u0015w;b\u0002\u0003\u0014$4\u0000T\u0011\u0016sV_S\u0002\u0006\u007f;X_\u0018\u0001\u001eg\u000eU\u0012B.f\u001a\\\u001b\u007f";
      R[51] = "\u0004\u000fK!?\f]HL{\u0007ǍmITp=\t\u000f\u001fFrjk";
      R[52] = "1}EIf\b0$\u0013\n\u001a\u0001<$\u0015Gzel(\u0003B{\bk$\u0019E\u001a";
      R[53] = "t5L\u0003Hf}=D\u0000'ru;2\u001eAaB*\u001a\u0015Jgu=|\u0017Z\"&6C\t]\" G";
      R[54] = "qrbI,\nxzjJC\u001ep|\b^%\u001dpz?IC\u001f!a;J#\u0001w| 3";
      R[55] = "O/\u001f\u0006\u001aA\u001c{\u0013H|ɿ&+\u0017SFHD}\u0005Q\u0011";
      R[56] = ":*3@\u0011vi~?\u000ew@Smz\u001d\u0017-6,x\u0000";
      R[57] = "\u0016F(]T0O\u0001/\u0007lś\u007fQ)\u0017\u0005l\u0006@5\u001b\u0014";
      R[58] = "p\u0010Y\u0004\u0005\u0016/G[kѥij@B\u000bI\f+B_k";
      R[59] = "}VTWe\u0007{S\u000bQ\u0018ջA\u0006\u001dS\"\u001e#P\u000fQu|zE\u000e\u0002z\u001e,W\fU\u0018A+D\u001cYuF'^\u001b8";
      R[60] = "\u0004(\u0003Bpg\u0000-\u0002F\u0002Ǖ9o\u0019]{;Th\u0015G|";
      R[61] = "x\b1FI\u000e!O6\u001cq̖\u0011N.\u0017K\u000bs\u0018<\u0015\u001ci*\r=F\u0013\u000b|\u001f?\u0011q\u0011(\u00166L\u0014P*\u000bV";
      R[62] = "dk6-@I&v,:?\u00039| 4E\u0005T707O\u0006du--Xy";
      R[63] = "\u0010[2\u001fndK\u001c7\u0012\u0003bNI0W\u00032RKoMad@I8/8qA\u001a7MncCMU\u0014{b\u0010B7Bi`G nWh3HB8Ejd*";
      R[64] = " | $\u0002[s(,jdӏI#o%\u0016L$\"6sU";
      R[65] = "*jbAv\u00018 l\u0015\u001cBIp=\u0017n\u0012$qdA-n)/=Z`\u0003(vk\u0019\u001c";
      R[66] = "G\u001c8c\b9\u001c\u001a{21c\u001eUC6ImMG!`[o\u001a%xuZ<\u0015G.gXkw\u001e;f\u000bd\u0015H)d\\\u0006";
      R[67] = "{Ze\u0000\u001d?q\u0001#Ypճ\u001f\u0004=\f\tcv[ \u001eN";
      R[68] = "o~,\u0004{:0).kīEu.7\u000b7 4,*k6)a~i[7=hwT";
      R[69] = "\u007f0/qE~,d#?#Ѕ\u0016?3%Sj&}.?D";
      R[70] = "\u000eD\u000eb?\u000bW\u0003\t8\u0007\u0003\nE)5f\u0003\u0007Ei >\u000f\u0007\t\fa<\u0012g\u0002\u00113=\u000e\u0005T\u00031jl";
      R[71] = "(Af*\u0012\u0005{\u0015jdtŲAOzx\u001dSqNnq\u0014n";
      R[72] = "F|\u001f\u0012\r\u000e\u0019+\u001d}ŉq\\,\u0004\u001dA\u0014\u001d.\u0019}";
      R[73] = "\u0000b@*l\u001a\u0011~L;W9'H0)1\u0013\u0003?I8-\u001f\u0012";
      R[74] = "M@\u001dj\u0001\u001dFM\u001f'\u007fǥ&\u001cK*\u001f\u0012\u001eSOfN";
      R[75] = "})02{&#95/\u0015:f.k5\u00157#k~3x6z==Ovml/7tl)s>\f~y;ui<\u007fm2|T";
      R[76] = "XN\u000f\u0007\u0006V_\u000b^NzWY\fiW\u001cUPp]LJB[\u000bTDBA4";
      R[77] = "z9\u0014d3M5=X5L\u001a)/%e7\r :\u0018B%\u0010)S\t;s\u00078>\bb%DD";
      R[78] = "R`N\u000fg\u0011\u0010}T\u0018\u0018N\u000fp$D`JXnF\u0012rH\u000f\f";
      R[79] = "A\u0006\u001fx\u0013\u0018P\u001a\u0013i(\u000eF\u001c5^ba\u0016\n\u0016hI\f\u0011\u0006\fo(";
      R[80] = "g\u0000K^e}0[EV\u000e,3\u001aoQ~\";\u001bO849;\u001dHG79e\u0014*";
      R[81] = "]@t%&Y\u000e\u0014xk@Ŵ4\u0007=x \u0002QF?e";
      R[82] = "s\u001263'J,\u0006q0\\\t\u007f\u0011r3\u0010\u0016k\u0001m3\\\u0011)T{\"1\u0010p\u00028^g\t}Qk<1\u001b\u007f\u0006\t";
      R[83] = "\u001bFh\u0014p)B\u0001oNH!\u001fGPO$2\u0012;4V#t\u0010YbD!#r";
      R[84] = "\u001b/_&J\f\u000fkH$2I\u000e}IbJ\\\u000eyIrC5\u001er_p\tL\u000fnSa2\b\u001emVx_\u000f\u0012wQ\u0019XS\u0004}\u0014`IO\bl/";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = R[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(S[var4]);
            R[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = R[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = S[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               R[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     R[var4] = var13;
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
               var12 = H(710088946475462L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = R[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = S[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               R[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(710088946475462L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     R[var4] = var19;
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
               var23 = H(710088946475462L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 210 && var8 != 'j' && var8 != 'Z') {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite l(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_5228D6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
