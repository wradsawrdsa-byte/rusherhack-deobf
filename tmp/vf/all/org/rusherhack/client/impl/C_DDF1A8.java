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
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_DDF1A8 extends ListHudElement$ListItem {
   private final C_17A0D4 Ǻ;
   private static final long b = C_D10D50.a(5143905139419055581L, 2807803286724878785L, MethodHandles.lookup().lookupClass()).a(102931961137965L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] j = new Object[49];
   private static final String[] k = new String[49];

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DDF1A8.b J
      // 03: ldc2_w 123970566923631
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2810677719378078374
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: astore 6
      // 15: aload 6
      // 17: dup
      // 18: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getHeight ()D
      // 1b: dstore 4
      // 1d: iload 3
      // 1e: ifne 6d
      // 21: ldc2_w 2814191630903965392
      // 24: lload 1
      // 25: pop2
      // 26: pop2
      // 27: getfield org/rusherhack/client/impl/C_DDF1A8.ä Lorg/rusherhack/client/impl/C_E62C16;
      // 2a: ldc2_w 2814648965629829272
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: getfield org/rusherhack/client/impl/C_E62C16.Ż Lorg/rusherhack/core/setting/BooleanSetting;
      // 33: ldc2_w 2814394593722164944
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3c: checkcast java/lang/Boolean
      // 3f: ldc2_w 2810509951446168857
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 48: ifeq ab
      // 4b: goto 5b
      // 4e: ldc2_w 2810357233068618655
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: aload 6
      // 5d: goto 6d
      // 60: ldc2_w 2810357233068618655
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: ldc2_w 2814726092659521663
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 76: astore 0
      // 77: dload 4
      // 79: aload 0
      // 7a: ldc2_w 2810984152984742329
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 85: dconst_1
      // 86: dadd
      // 87: aload 6
      // 89: ldc2_w 2814578793806922554
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // 92: ldc2_w 2814322314435531272
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 9b: ldc2_w 2810644032155287022
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: invokeinterface java/util/List.size ()I 1
      // a6: i2d
      // a7: dmul
      // a8: dadd
      // a9: dstore 4
      // ab: dload 4
      // ad: dreturn
   }

   @Override
   public void render(RenderContext param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DDF1A8.b J
      // 003: ldc2_w 114727682343498
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 10292419815312771
      // 00b: lload 3
      // 00c: invokedynamic ö (JJ)Z bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: aload 0
      // 014: astore 9
      // 016: aload 9
      // 018: dup
      // 019: aload 1
      // 01a: iload 2
      // 01b: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.render (Lorg/rusherhack/client/api/render/RenderContext;I)V
      // 01e: iload 5
      // 020: ifne 069
      // 023: ldc2_w 12135279547798005
      // 026: lload 3
      // 027: invokedynamic ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E62C16; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w 12029526545745853
      // 02f: lload 3
      // 030: invokedynamic ô (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w 12284160446874101
      // 038: lload 3
      // 039: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: checkcast java/lang/Boolean
      // 041: ldc2_w 10686637885100604
      // 044: lload 3
      // 045: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifeq 129
      // 04d: goto 05a
      // 050: ldc2_w 10552679924962490
      // 053: lload 3
      // 054: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 9
      // 05c: goto 069
      // 05f: ldc2_w 10552679924962490
      // 062: lload 3
      // 063: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: ldc2_w 12089061219262298
      // 06c: lload 3
      // 06d: invokedynamic ä (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: dup
      // 073: astore 1
      // 074: ldc2_w 11126686572760732
      // 077: lload 3
      // 078: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: dconst_1
      // 07e: dadd
      // 07f: dstore 6
      // 081: bipush 2
      // 082: bipush 5
      // 083: iand
      // 084: bipush 1
      // 085: dup
      // 086: pop2
      // 087: dup
      // 088: istore 8
      // 08a: aload 9
      // 08c: ldc2_w 11958391919322143
      // 08f: lload 3
      // 090: invokedynamic ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_17A0D4; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w 12212979222754605
      // 098: lload 3
      // 099: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w 10257632509418187
      // 0a1: lload 3
      // 0a2: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: if_icmpge 129
      // 0aa: aload 9
      // 0ac: ldc2_w 11958391919322143
      // 0af: lload 3
      // 0b0: invokedynamic ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_17A0D4; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w 12212979222754605
      // 0b8: lload 3
      // 0b9: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: iload 8
      // 0c0: ldc2_w 10384472256118460
      // 0c3: lload 3
      // 0c4: invokedynamic ä (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: checkcast java/lang/String
      // 0cc: astore 0
      // 0cd: iload 8
      // 0cf: bipush 2
      // 0d0: bipush 3
      // 0d1: ixor
      // 0d2: dup
      // 0d3: dup
      // 0d4: pop2
      // 0d5: iadd
      // 0d6: aload 0
      // 0d7: sipush 24663
      // 0da: ldc2_w 4820753447592490388
      // 0dd: lload 3
      // 0de: lxor
      // 0df: pop2
      // 0e0: pop
      // 0e1: ldc ". "
      // 0e3: swap
      // 0e4: invokedynamic makeConcatWithConstants (ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 0e9: ldc2_w 10719742497971537
      // 0ec: lload 3
      // 0ed: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: astore 0
      // 0f3: aload 1
      // 0f4: aload 0
      // 0f5: ldc2_w 10.0
      // 0f8: dload 6
      // 0fa: aload 9
      // 0fc: iload 2
      // 0fd: ldc2_w 10840238579692284
      // 100: lload 3
      // 101: invokedynamic ä (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w 11066289226059696
      // 109: lload 3
      // 10a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: dload 6
      // 111: aload 1
      // 112: ldc2_w 11126686572760732
      // 115: lload 3
      // 116: invokedynamic ä (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DDF1A8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: dconst_1
      // 11c: iinc 8 1
      // 11f: dadd
      // 120: dadd
      // 121: dstore 6
      // 123: pop2
      // 124: iload 8
      // 126: goto 08a
      // 129: return
   }

   @Override
   public boolean shouldRemove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DDF1A8.b J
      // 03: ldc2_w 65248873517279
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1347073170327576342
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 1350604860594013024
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/client/impl/C_DDF1A8.ä Lorg/rusherhack/client/impl/C_E62C16;
      // 1d: swap
      // 1e: ldc2_w 1350850192945100426
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // 27: ldc2_w 1350683034728608764
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast org/rusherhack/client/impl/C_17A0D4
      // 30: invokevirtual org/rusherhack/client/impl/C_E62C16.ƅ (Lorg/rusherhack/client/impl/C_17A0D4;)Z
      // 33: iload 3
      // 34: ifne 62
      // 37: ifne 5e
      // 3a: goto 4a
      // 3d: ldc2_w 1346627504784672303
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: bipush 3
      // 4b: bipush 1
      // 4c: ishr
      // 4d: dup
      // 4e: dup
      // 4f: pop2
      // 50: ireturn
      // 51: ldc2_w 1346627504784672303
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: ireturn
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DDF1A8.b J
      // 03: ldc2_w 95319130650425
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5379639847959643920
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: astore 5
      // 15: ldc2_w -5380416282854535119
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1e: ldc2_w -5380127789986594791
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 27: aload 5
      // 29: ldc2_w -5379194676018212500
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // 32: ldc2_w -5380106660686834594
      // 35: lload 1
      // 36: pop2
      // 37: pop2
      // 38: checkcast org/rusherhack/core/bind/IBindable
      // 3b: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBind (Lorg/rusherhack/core/bind/IBindable;)Lorg/rusherhack/core/bind/key/IKey;
      // 3e: dup
      // 3f: astore 4
      // 41: iload 3
      // 42: ifne 83
      // 45: instanceof org/rusherhack/core/bind/key/NullKey
      // 48: ifeq 81
      // 4b: goto 5b
      // 4e: ldc2_w -5380038546155920951
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: sipush 11563
      // 5e: ldc2_w 4753007218305731994
      // 61: lload 1
      // 62: lxor
      // 63: pop2
      // 64: pop
      // 65: ldc_w "7_ ^7_&"
      // 68: ldc2_w -5380910054942278491
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/String
      // 71: goto c3
      // 74: ldc2_w -5380038546155920951
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: aload 4
      // 83: dup
      // 84: instanceof org/rusherhack/client/api/bind/key/KeyboardKey
      // 87: iload 3
      // 88: ifne b5
      // 8b: ifne b4
      // 8e: goto 9e
      // 91: ldc2_w -5380038546155920951
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: bipush 2
      // 9f: bipush 3
      // a0: ixor
      // a1: dup
      // a2: dup
      // a3: pop2
      // a4: goto b8
      // a7: ldc2_w -5380038546155920951
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: bipush 0
      // b5: bipush 1
      // b6: dup
      // b7: pop2
      // b8: ldc2_w -5380666583167005154
      // bb: lload 1
      // bc: pop2
      // bd: pop2
      // be: invokeinterface org/rusherhack/core/bind/key/IKey.getLabel (Z)Ljava/lang/String; 2
      // c3: astore 0
      // c4: aload 5
      // c6: ldc2_w -5379194676018212500
      // c9: lload 1
      // ca: pop2
      // cb: pop2
      // cc: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // cf: ldc2_w -5380309490898986546
      // d2: lload 1
      // d3: pop2
      // d4: pop2
      // d5: invokevirtual org/rusherhack/client/impl/C_17A0D4.getName ()Ljava/lang/String;
      // d8: aload 0
      // d9: sipush 1489
      // dc: ldc2_w 6719251303272621411
      // df: lload 1
      // e0: lxor
      // e1: pop2
      // e2: pop
      // e3: ldc_w " - "
      // e6: swap
      // e7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // ec: ldc2_w -5380346464289396702
      // ef: lload 1
      // f0: pop2
      // f1: pop2
      // f2: checkcast java/lang/String
      // f5: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // f8: areturn
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DDF1A8.b J
      // 003: ldc2_w 69591259584447
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 1571975222118561325
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: astore 7
      // 015: aload 7
      // 017: dup
      // 018: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getWidth ()D
      // 01b: dstore 4
      // 01d: iload 3
      // 01e: ifeq 06d
      // 021: ldc2_w 1575780388393731072
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: getfield org/rusherhack/client/impl/C_DDF1A8.ä Lorg/rusherhack/client/impl/C_E62C16;
      // 02a: ldc2_w 1576237709899158088
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: getfield org/rusherhack/client/impl/C_E62C16.Ż Lorg/rusherhack/core/setting/BooleanSetting;
      // 033: ldc2_w 1575964591102546944
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03c: checkcast java/lang/Boolean
      // 03f: ldc2_w 1571932613297440713
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 048: ifeq 137
      // 04b: goto 05b
      // 04e: ldc2_w 1571803040650166607
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: aload 7
      // 05d: goto 06d
      // 060: ldc2_w 1571803040650166607
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: ldc2_w 1576160900701375151
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 076: astore 8
      // 078: bipush 2
      // 079: bipush 5
      // 07a: iand
      // 07b: bipush 1
      // 07c: dup
      // 07d: pop2
      // 07e: dup
      // 07f: istore 0
      // 080: aload 7
      // 082: ldc2_w 1576025720627507690
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // 08b: ldc2_w 1575754855324491992
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 094: ldc2_w 1572079877643554622
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: invokeinterface java/util/List.size ()I 1
      // 09f: if_icmpge 137
      // 0a2: aload 7
      // 0a4: ldc2_w 1576025720627507690
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // 0ad: ldc2_w 1575754855324491992
      // 0b0: lload 1
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 0b6: iload 0
      // 0b7: ldc2_w 1572235166197181257
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0c2: checkcast java/lang/String
      // 0c5: astore 6
      // 0c7: iload 0
      // 0c8: bipush 3
      // 0c9: bipush 5
      // 0ca: iand
      // 0cb: dup
      // 0cc: dup
      // 0cd: pop2
      // 0ce: iadd
      // 0cf: aload 6
      // 0d1: sipush 3008
      // 0d4: ldc2_w 1097543935809686517
      // 0d7: lload 1
      // 0d8: lxor
      // 0d9: pop2
      // 0da: pop
      // 0db: ldc ". "
      // 0dd: swap
      // 0de: invokedynamic makeConcatWithConstants (ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 0e3: astore 6
      // 0e5: aload 8
      // 0e7: aload 6
      // 0e9: ldc2_w 1572175590938938434
      // 0ec: lload 1
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast java/lang/String
      // 0f2: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 0f7: ldc2_w 10.0
      // 0fa: dadd
      // 0fb: dup2
      // 0fc: dstore 9
      // 0fe: iload 3
      // 0ff: ifeq 139
      // 102: dload 4
      // 104: dcmpl
      // 105: iload 3
      // 106: ifeq 134
      // 109: goto 119
      // 10c: ldc2_w 1571803040650166607
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: ifle 130
      // 11c: goto 12c
      // 11f: ldc2_w 1571803040650166607
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/C_DDF1A8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: dload 9
      // 12e: dstore 4
      // 130: iinc 0 1
      // 133: iload 0
      // 134: goto 080
      // 137: dload 4
      // 139: dreturn
   }

   public C_DDF1A8(C_E62C16 var1, ListHudElement var2, C_17A0D4 var3) {
      super(this.ä = var1, var2);
      this.Ǻ = var3;
   }

   static {
      b();
      long var0 = b ^ 90007687593426L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "À5'ßÒ5_\u008b\u0017«Ø±PJUJ\u0010Wü\u0000DÜ\u009dÿüÀ¶ÎØú¡\u008a\u0087";
      int var8 = "À5'ßÒ5_\u008b\u0017«Ø±PJUJ\u0010Wü\u0000DÜ\u009dÿüÀ¶ÎØú¡\u008a\u0087".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0006²07yªàyx\u0096\u0089Ô£¼²\u0005\u0010Ðø\u001d«µn3ó\u001e\u00ad\u008e*µ\u0001ëv";
                  var8 = "\u0006²07yªàyx\u0096\u0089Ô£¼²\u0005\u0010Ðø\u001d«µn3ó\u001e\u00ad\u008e*µ\u0001ëv".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5614;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_DDF1A8", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DDF1A8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 22;
               case 2 -> 44;
               case 3 -> 20;
               case 4 -> 21;
               case 5 -> 57;
               case 6 -> 56;
               case 7 -> 12;
               case 8 -> 11;
               case 9 -> 37;
               case 10 -> 31;
               case 11 -> 41;
               case 12 -> 29;
               case 13 -> 39;
               case 14 -> 62;
               case 15 -> 16;
               case 16 -> 15;
               case 17 -> 32;
               case 18 -> 33;
               case 19 -> 18;
               case 20 -> 53;
               case 21 -> 42;
               case 22 -> 1;
               case 23 -> 35;
               case 24 -> 13;
               case 25 -> 27;
               case 26 -> 55;
               case 27 -> 24;
               case 28 -> 28;
               case 29 -> 58;
               case 30 -> 2;
               case 31 -> 38;
               case 32 -> 40;
               case 33 -> 59;
               case 34 -> 0;
               case 35 -> 9;
               case 36 -> 17;
               case 37 -> 47;
               case 38 -> 36;
               case 39 -> 51;
               case 40 -> 14;
               case 41 -> 43;
               case 42 -> 61;
               case 43 -> 52;
               case 44 -> 8;
               case 45 -> 48;
               case 46 -> 30;
               case 47 -> 23;
               case 48 -> 10;
               case 49 -> 5;
               case 50 -> 45;
               case 51 -> 3;
               case 52 -> 4;
               case 53 -> 60;
               case 54 -> 50;
               case 55 -> 25;
               case 56 -> 6;
               case 57 -> 7;
               case 58 -> 63;
               case 59 -> 26;
               case 60 -> 46;
               case 61 -> 49;
               case 62 -> 54;
               default -> 34;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "\u0014Nwdw\u000b\bTu8m\u001f\u0018W>)i\u0017\u001eRddl\u0013\u000bP>Գ";
      j[1] = "Pb)YVeLx+\u0005Lq\\{`\u0014HyZ~:YM}O|`ƌ";
      j[2] = "W\u0007I`\u001eRK\u001dK<\u0004F[\u001e\u0000-\u0000N]\u001bZ`\u0005JH\u0019\u0000˨";
      j[3] = "\u0002)\u000e\u0001(O\u001e3\f]2[\u000e0GL5H\bu\u001aJ.N\u00045\u000e\u0001\u0018U\u00027\fN4i\b/\u001dF4]";
      j[4] = "\u0005];\u001b^P\u0019G9GDD\tDrV@L\u000fA(\u001bMU\u0003\u0001:PMQ\u001f]9\u001bDP\u000e\u0001\u0010\\_Q\"Z8p@@\u0007J2A\bi\u0003\\(|X@\u0007";
      j[5] = "B/Ts\u0002\u0004^5V/\u0018\u0010N6\u001d>\u001c\u0018H3Gs\u0011\u0001DsA8\u001e\u0015H/\u001d;\u001f\u001fYsz\u001b\u001f\u001fY\u000fV3\u0014\u0014_8A";
      j[6] = "z`[)\u0005\ndhAfg\u0016cu";
      j[7] = "y7^\u0010}Ae-\\LgUu.\u0017]`FskJ[{@\u007f+^\u0010\\Qb1PPh";
      j[8] = "\u0004^+K`\u0014\u000fQ:\u0004\u0001\u001a\u0004Z>^";
      j[9] = "R:W,@/Y5Fc=7J2O*";
      j[10] = double.class;
      k[10] = "java/lang/Double";
      j[11] = int.class;
      k[11] = "java/lang/Integer";
      j[12] = "qMb\u0002\u0004fqMu^\bik\u0006u@\b|lw'\u0019X";
      j[13] = "3HLADb/RN\u001d^v?Q\u0005\fZ~9T_A_z,V\u0005š";
      j[14] = boolean.class;
      k[14] = "java/lang/Boolean";
      j[15] = ",fa\u007f2\f'ip0^\u000f)kr\u007fr";
      j[16] = "qezjEem\u007fx6_q}|3'Xb{9\u007f-Yt0Ut*S]\u007fy|#Rb\\vn!";
      j[17] = "\u0001;_j$Q\u001d!]6>E\r\"\u0016'9V\u000bgZ-8@@\u0000z-8@\u000f+T!";
      j[18] = "JXH\n:MVBJV YFA\u0001G'J@\u0004MM&\\\u000bAJ]fqnOV";
      j[19] = "\u0017ku\f=E\u0017kbP1J\r bN1_\nQ3\u0017f\u001d";
      j[20] = "\u0004&NG-\u0002\u0004&Y\u001b!\r\u001emY\u0005!\u0018\u0019\u001c\u000f[u[";
      j[21] = "\u0007UV\u001a[V\u001bOTFAB\u000bL\u001fWEJ\rIE\u001aѶ";
      j[22] = "|p+^O\u007f`j)\u0002Ukpib\u0013Qcvl8^TgcnbŰ";
      j[23] = "&/\u0004d\u0013x:5\u00068\tl*6M)\rd,3\u0017d\u0000} s\u0005/\u0000y</\u0006d\u0002b$0\u0002$\u0005#(/\u0004d$c*5\u0002$\u0015_,;\u00068\u0004c*8";
      j[24] = ";}\u001atk\n;}\r(g\u0005!6\r6g\u0010&G[i2[";
      j[25] = "t~uE\nKz\u007fo%ǁ.}*bIJ\u001f}{vY";
      j[26] = "\u0007D\u0019]v0^\u000e\u001f\n\tŸ=F\bP`eV\u001d\u0012Xr";
      j[27] = "^w\u000e\u0019].\u0005(\u000e\u001c,;\b4 \u0014J(?%\b\u001fA.\b2nHKi\t1Q\u0012Sd[H";
      j[28] = "\n~aR!+\u0004\u007f{2ôN\u0000(g\\guYba\u000b";
      j[29] = "9Au$5b9\u0010a4LӤ\u0000G{wucg\u001bqwtS";
      j[30] = "\re! \n^W?<+m\\]y\u0013x\tN]\u0005pa\f\tY5v{\u0000I0";
      j[31] = "\u0015\u001c9\u0014g LV?C\u0018Ɩ/\u001dy\u0011tb\u001e\u001d(\u0005d\u001b\u001e_{\u0002irNN\"\u0005\u0018";
      j[32] = "_P6#}C\u0005H;q\u0004\u0013\tKP3~\u001d\u0002XT.h\u0000\u000475+x\u0017^G5+v\u001fd\be1hE\u0002I0\u007fy|";
      j[33] = "n\u0013\r\n% 2\u0019\r\u000b\u0015<3\u0004_3*=(\u0013O^ey1\u00062";
      j[34] = "\u0004p\u0011$+T\u0004?\te\u001aȾ5\u007f\u0012mb_\\/\u00034e.";
      j[35] = "'v\u0010z\u007f5{|\u0010{O=vo/|5(~nB3q1k\u0013\u00123.hr#\u0014)\"(\u001b";
      j[36] = "a$N\bteadB\u0006\u0015;fiu\u000bs8\u000b~Q\rtd1wM\u0017dT`o\u000f\no(hw\u0006Z\u0015";
      j[37] = "deV3-djdLS}\u0001dzC2*kml\u00153\u00141%bKm~834JS";
      j[38] = "j+P \u0007\u0019jdHa6յ[$SiN\u00122tB0Ic";
      j[39] = "\u0014\u0000$P\u0012;\u0006\u001exMm3\u001a\u0006'P\u0004?#\b'@\u0000YL\u001a{E\u001c0\u001c\u000b\"Bm";
      j[40] = "[.V2}7JxS=\u0006<Z4\\dj\u000e\u000bs\u0000<>Y\t,@h<)\t,N`\u00064\r.CnybF0G\u0003";
      j[41] = ">\u000e\u001d\f0@>_\t\u001cI\u001ejH0\t,\u001c\u0007\n\u0012\u001c\"Kw\n\u0012\u0012*q";
      j[42] = "8[(yKoc\u0004(|:zn\u0018\u0003t^rydwi@p~\t8-Ye\u0003[2i_hn\u0014vpJ\u0015";
      j[43] = ".<KA\u001e(.\"UZnңC/VIU/:0WAWJ";
      j[44] = "\u0013g\u0019o%V\u001b\u007f\u0010?_E\u0015amf5G\u001c\u001d\u0018tgR\ttHe>Ux#Ms4\u0010\b#M}<*";
      j[45] = "\bj\bz|=Rr\u0005(\u0005nIdJMyxRkZ\u0016e8\r1\u000exuhLj5)k|_4Sh>2N\r\nx{n\nkK-5\u007f32Ol`\u007f^}\u000buu\u0002\fcKz<dM6\u0005k\u0005";
      j[46] = "8vaM\b;bnl\u001fqknm\u0012F\u0017xC|=N\u0011x\u0003.2_\u001d=eog\u0011\f\u0004";
      j[47] = "+5\u001aPe+++\u0004K\u0015\u0381F%\u0019D\u007f9$%\u0007Zd";
      j[48] = "V<j(\f'C3m.oj93r7\u0004|I3r9\fF\u0007ij U6\u0007id(o";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = f(602311937059971L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(602311937059971L, 0L);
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
                     j[var4] = var19;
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
               var23 = f(602311937059971L, 0L);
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
         if (var8 != 244 && var8 != 211 && var8 != 254 && var8 != 210) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 246) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_DDF1A8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
