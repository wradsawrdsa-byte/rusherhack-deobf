package org.rusherhack.client.impl;

import java.awt.Color;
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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_12A66E extends C_204AD9 {
   private final C_88A257 Ȩ;
   private boolean ǜ;
   private String ű;
   private final double έ;
   private static final long a = C_D10D50.a(-5024140415624532604L, -1296811737772836838L, MethodHandles.lookup().lookupClass()).a(266840404730996L);
   private static final long[] c;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] i = new Object[76];
   private static final String[] j = new String[76];

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 65789847619890
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6893722649429005856
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: istore 7
      // 015: aload 0
      // 016: ldc2_w 6893370824684174095
      // 019: lload 5
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 020: ldc2_w 6894864669557873638
      // 023: lload 5
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 02a: aload 0
      // 02b: ldc2_w 6894587370434427228
      // 02e: lload 5
      // 030: pop2
      // 031: pop2
      // 032: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 035: iload 7
      // 037: ifeq 06a
      // 03a: ifnull 077
      // 03d: goto 04e
      // 040: ldc2_w 6893909970662321313
      // 043: lload 5
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 0
      // 04f: ldc2_w 6894587370434427228
      // 052: lload 5
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 059: goto 06a
      // 05c: ldc2_w 6893909970662321313
      // 05f: lload 5
      // 061: pop2
      // 062: pop2
      // 063: checkcast java/lang/Throwable
      // 066: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 069: athrow
      // 06a: ldc2_w 6893098566441472400
      // 06d: lload 5
      // 06f: pop2
      // 070: pop2
      // 071: getfield org/rusherhack/client/impl/C_88A257.ƶ D
      // 074: goto 078
      // 077: dconst_0
      // 078: dadd
      // 079: dstore 8
      // 07b: dload 1
      // 07c: dload 8
      // 07e: dcmpl
      // 07f: iload 7
      // 081: ifeq 191
      // 084: iflt 18d
      // 087: goto 098
      // 08a: ldc2_w 6893909970662321313
      // 08d: lload 5
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/Throwable
      // 094: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 097: athrow
      // 098: dload 1
      // 099: dload 8
      // 09b: aload 0
      // 09c: ldc2_w 6893216817361613480
      // 09f: lload 5
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual org/rusherhack/client/impl/C_12A66E.Ө ()D
      // 0a6: dadd
      // 0a7: dcmpg
      // 0a8: iload 7
      // 0aa: ifeq 191
      // 0ad: goto 0be
      // 0b0: ldc2_w 6893909970662321313
      // 0b3: lload 5
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast java/lang/Throwable
      // 0ba: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bd: athrow
      // 0be: ifgt 18d
      // 0c1: goto 0d2
      // 0c4: ldc2_w 6893909970662321313
      // 0c7: lload 5
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/Throwable
      // 0ce: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d1: athrow
      // 0d2: dload 3
      // 0d3: aload 0
      // 0d4: ldc2_w 6893370824684174095
      // 0d7: lload 5
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0de: ldc2_w 6893161463341935209
      // 0e1: lload 5
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 0e8: aload 0
      // 0e9: ldc2_w 6893038886381737488
      // 0ec: lload 5
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 0f3: dadd
      // 0f4: dcmpl
      // 0f5: iload 7
      // 0f7: ifeq 191
      // 0fa: goto 10b
      // 0fd: ldc2_w 6893909970662321313
      // 100: lload 5
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/Throwable
      // 107: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10a: athrow
      // 10b: iflt 18d
      // 10e: goto 11f
      // 111: ldc2_w 6893909970662321313
      // 114: lload 5
      // 116: pop2
      // 117: pop2
      // 118: checkcast java/lang/Throwable
      // 11b: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11e: athrow
      // 11f: dload 3
      // 120: aload 0
      // 121: ldc2_w 6893370824684174095
      // 124: lload 5
      // 126: pop2
      // 127: pop2
      // 128: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 12b: ldc2_w 6893161463341935209
      // 12e: lload 5
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 135: aload 0
      // 136: ldc2_w 6893038886381737488
      // 139: lload 5
      // 13b: pop2
      // 13c: pop2
      // 13d: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 140: dadd
      // 141: aload 0
      // 142: ldc2_w 6893444136516946759
      // 145: lload 5
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual org/rusherhack/client/impl/C_12A66E.ƣ ()D
      // 14c: dadd
      // 14d: dcmpg
      // 14e: iload 7
      // 150: ifeq 191
      // 153: goto 164
      // 156: ldc2_w 6893909970662321313
      // 159: lload 5
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast java/lang/Throwable
      // 160: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 163: athrow
      // 164: ifgt 18d
      // 167: goto 178
      // 16a: ldc2_w 6893909970662321313
      // 16d: lload 5
      // 16f: pop2
      // 170: pop2
      // 171: checkcast java/lang/Throwable
      // 174: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 177: athrow
      // 178: bipush 2
      // 179: bipush 3
      // 17a: ixor
      // 17b: dup
      // 17c: dup
      // 17d: pop2
      // 17e: ireturn
      // 17f: ldc2_w 6893909970662321313
      // 182: lload 5
      // 184: pop2
      // 185: pop2
      // 186: checkcast java/lang/Throwable
      // 189: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18c: athrow
      // 18d: bipush 0
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: ireturn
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
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 85536569638306
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3115112325550547632
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: istore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: ldc2_w 3109203195643869643
      // 01d: lload 4
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 024: iload 6
      // 026: ifeq 135
      // 029: ifeq 12e
      // 02c: goto 03d
      // 02f: ldc2_w 3115471186687924273
      // 032: lload 4
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/Throwable
      // 039: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03c: athrow
      // 03d: iload 0
      // 03e: iload 6
      // 040: ifeq 12d
      // 043: goto 054
      // 046: ldc2_w 3115471186687924273
      // 049: lload 4
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/lang/Throwable
      // 050: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 053: athrow
      // 054: tableswitch 213 256 259 46 46 213 79
      // 074: ldc2_w 3115471186687924273
      // 077: lload 4
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/Throwable
      // 07e: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 081: athrow
      // 082: aload 1
      // 083: bipush 0
      // 084: ifne 083
      // 087: bipush 2
      // 088: bipush 5
      // 089: iand
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: iload 6
      // 08f: ifeq 084
      // 092: ldc2_w 3109203195643869643
      // 095: lload 4
      // 097: pop2
      // 098: pop2
      // 099: putfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 09c: bipush 4
      // 09d: bipush 5
      // 09e: ixor
      // 09f: dup
      // 0a0: dup
      // 0a1: pop2
      // 0a2: ireturn
      // 0a3: aload 1
      // 0a4: ldc2_w 3109016411662276730
      // 0a7: lload 4
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 0ae: ldc2_w 3116451887764792998
      // 0b1: lload 4
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual java/lang/String.isEmpty ()Z
      // 0b8: iload 6
      // 0ba: ifeq 128
      // 0bd: ifne 124
      // 0c0: goto 0d1
      // 0c3: ldc2_w 3115471186687924273
      // 0c6: lload 4
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/Throwable
      // 0cd: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d0: athrow
      // 0d1: aload 1
      // 0d2: ldc2_w 3109016411662276730
      // 0d5: lload 4
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 0dc: bipush 3
      // 0dd: bipush 4
      // 0de: iand
      // 0df: bipush 1
      // 0e0: dup
      // 0e1: pop2
      // 0e2: aload 1
      // 0e3: dup_x2
      // 0e4: ldc2_w 3109016411662276730
      // 0e7: lload 4
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: getfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 0ee: ldc2_w 3116398957893038017
      // 0f1: lload 4
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual java/lang/String.length ()I
      // 0f8: bipush 5
      // 0f9: bipush 2
      // 0fa: ishr
      // 0fb: dup
      // 0fc: dup
      // 0fd: pop2
      // 0fe: isub
      // 0ff: ldc2_w 3115685379643029847
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 109: ldc2_w 3109016411662276730
      // 10c: lload 4
      // 10e: pop2
      // 10f: pop2
      // 110: putfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 113: goto 124
      // 116: ldc2_w 3115471186687924273
      // 119: lload 4
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast java/lang/Throwable
      // 120: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 123: athrow
      // 124: bipush 1
      // 125: dup
      // 126: dup
      // 127: pop2
      // 128: ireturn
      // 129: bipush 1
      // 12a: dup
      // 12b: dup
      // 12c: pop2
      // 12d: ireturn
      // 12e: aload 1
      // 12f: iload 0
      // 130: iload 2
      // 131: iload 3
      // 132: invokespecial org/rusherhack/client/impl/C_204AD9.keyTyped (III)Z
      // 135: ireturn
   }

   public String Ÿ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 86840065083204
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5896657884447911574
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: dup
      // 018: ldc2_w 5898687541180331385
      // 01b: lload 1
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 021: ldc2_w 5891353299662747865
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 02a: astore 0
      // 02b: ldc2_w 5897476364158072618
      // 02e: lload 1
      // 02f: pop2
      // 030: pop2
      // 031: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 034: iload 3
      // 035: ifne 077
      // 038: ifnonnull 06c
      // 03b: goto 04b
      // 03e: ldc2_w 5898136308779180759
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/Throwable
      // 047: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04a: athrow
      // 04b: aload 0
      // 04c: ldc2_w 5898182138369058425
      // 04f: lload 1
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 055: ldc2_w 5891787380510822012
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 05e: areturn
      // 05f: ldc2_w 5898136308779180759
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/Throwable
      // 068: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06b: athrow
      // 06c: aload 4
      // 06e: ldc2_w 5897476364158072618
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 077: ldc2_w 5896813256371803286
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield org/rusherhack/client/impl/C_88A257.ʪ Lorg/rusherhack/client/impl/Enum_883AE0;
      // 080: ldc2_w 5890902045527077216
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual java/lang/Enum.ordinal ()I
      // 089: iload 3
      // 08a: ifne 12a
      // 08d: tableswitch 44 0 3 67 104 124 147
      // 0ac: ldc2_w 5898136308779180759
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast java/lang/Throwable
      // 0b5: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b8: athrow
      // 0b9: new java/lang/MatchException
      // 0bc: dup
      // 0bd: aconst_null
      // 0be: dup
      // 0bf: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0c2: athrow
      // 0c3: ldc2_w 5898136308779180759
      // 0c6: lload 1
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast java/lang/Throwable
      // 0cc: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: bipush 0
      // 0d2: ifne 11d
      // 0d5: ldc2_w 5890934172133868548
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRed ()I
      // 0de: ldc2_w 5899023691526392764
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 0e7: areturn
      // 0e8: ldc2_w 5898136308779180759
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/Throwable
      // 0f1: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: ldc2_w 5898987267134957504
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getGreen ()I
      // 0ff: ldc2_w 5899023691526392764
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 108: areturn
      // 109: aload 0
      // 10a: ldc2_w 5896572932204516372
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getBlue ()I
      // 113: ldc2_w 5899023691526392764
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 11c: areturn
      // 11d: goto 0d1
      // 120: aload 0
      // 121: ldc2_w 5896850001714121525
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // 12a: ldc2_w 5899023691526392764
      // 12d: lload 1
      // 12e: pop2
      // 12f: pop2
      // 130: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 133: areturn
   }

   @Override
   public double ƣ() {
      return 12.0;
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
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 45462311452613
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6245291223384205801
      // 00c: lload 6
      // 00e: invokedynamic P (JJ)Z bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: dup
      // 01b: ldc2_w -6243749499693379473
      // 01e: lload 6
      // 020: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 0
      // 026: dconst_0
      // 027: dstore 9
      // 029: iload 8
      // 02b: ifne 0c2
      // 02e: ldc2_w -6243840507316760661
      // 031: lload 6
      // 033: invokedynamic I (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_88A257; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ifnull 060
      // 03b: goto 049
      // 03e: ldc2_w -6243391943833150890
      // 041: lload 6
      // 043: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: aload 1
      // 04a: ldc2_w -6243840507316760661
      // 04d: lload 6
      // 04f: invokedynamic I (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_88A257; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w -6242510169923885209
      // 057: lload 6
      // 059: invokedynamic I (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: dstore 9
      // 060: aload 0
      // 061: dload 9
      // 063: aload 1
      // 064: ldc2_w -6242010162074279705
      // 067: lload 6
      // 069: invokedynamic I (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 1
      // 06f: ldc2_w -6242355630841691041
      // 072: lload 6
      // 074: invokedynamic e (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 1
      // 07a: ldc2_w -6242696723747799632
      // 07d: lload 6
      // 07f: invokedynamic e (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: fconst_1
      // 085: ldc2_w -6244201761407478806
      // 088: lload 6
      // 08a: invokedynamic ó (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc2_w -6250211821735576309
      // 092: lload 6
      // 094: invokedynamic e (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc2_w -6243246185637500171
      // 09c: lload 6
      // 09e: invokedynamic ó (JJ)Lorg/rusherhack/client/impl/C_632E92; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w -6242918588629635188
      // 0a6: lload 6
      // 0a8: invokedynamic e (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w -6250211821735576309
      // 0b0: lload 6
      // 0b2: invokedynamic e (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w -6242178157161142941
      // 0ba: lload 6
      // 0bc: invokedynamic e (Ljava/lang/Object;DDDDFIIJJ)V bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 1
      // 0c2: ldc2_w -6250696769196998836
      // 0c5: lload 6
      // 0c7: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 1
      // 0cd: iload 8
      // 0cf: ifne 109
      // 0d2: ldc2_w -6250574861556958292
      // 0d5: lload 6
      // 0d7: invokedynamic I (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ifeq 108
      // 0df: goto 0ed
      // 0e2: ldc2_w -6243391943833150890
      // 0e5: lload 6
      // 0e7: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 1
      // 0ee: ldc2_w -6250409801553487331
      // 0f1: lload 6
      // 0f3: invokedynamic I (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: dload 9
      // 0fa: goto 115
      // 0fd: ldc2_w -6243391943833150890
      // 100: lload 6
      // 102: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 1
      // 109: ldc2_w -6242290192527071787
      // 10c: lload 6
      // 10e: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: dload 9
      // 115: ldc2_w 2.0
      // 118: dadd
      // 119: aload 1
      // 11a: ldc2_w -6242010162074279705
      // 11d: lload 6
      // 11f: invokedynamic I (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w 2.0
      // 127: dadd
      // 128: ldc2_w -6250346297482337800
      // 12b: lload 6
      // 12d: invokedynamic ó (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w -6250211821735576309
      // 135: lload 6
      // 137: invokedynamic e (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w -6243444373282382418
      // 13f: lload 6
      // 141: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_12A66E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: pop2
      // 147: return
   }

   public C_12A66E(C_5A063F var1, double var2, C_5A063F var4, double var5) {
      long var7 = a ^ 79474066975697L;
      int var10007 = 3 >> 2;
      super(var1, var2, var4);
      boolean var10009 = true;
      long var10008 = -192214040460496968L;
      this.ǜ = (boolean)var10007;
      long var10006 = -191837874455081463L;
      this.ű = "";
      this.Ȩ = null;
      this.έ = var5;
   }

   public C_12A66E(C_5A063F var1, double var2, C_5A063F var4, C_88A257 var5) {
      long var6 = a ^ 124211498120115L;
      int var10007 = 2 & 5;
      super(var1, var2, var4);
      boolean var10009 = true;
      long var10008 = -1930031141788747814L;
      this.ǜ = (boolean)var10007;
      long var10006 = -1930833918507051413L;
      this.ű = "";
      this.Ȩ = var5;
      long var10002 = -1933253237709596780L;
      this.έ = var5.Ө();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void ƛ() {
      long var1 = a ^ 20176392650574L;
      boolean var3 = c<"P">(7628956722258384540L, var1);
      C_12A66E var4 = this;

      C_12A66E var10000;
      label123: {
         try {
            var10000 = var4;
            if (var3) {
               break label123;
            }

            if (c<"e">(c<"I">(var4, 7622674861660510870L, var1), 7625583630143628362L, var1)) {
               return;
            }
         } catch (Throwable var20) {
            throw c<"P">(var20, 7624663556617788125L, var1);
         }

         try {
            var10000 = var4;
         } catch (Throwable var19) {
            boolean var10001 = false;
            return;
         }
      }

      label115: {
         label114: {
            label113: {
               label112: {
                  label111: {
                     label110: {
                        label109: {
                           try {
                              try {
                                 if (var3) {
                                    break label114;
                                 }

                                 if (c<"I">(var10000, 7625252928628674336L, var1) == null) {
                                    break label111;
                                 }
                              } catch (Throwable var16) {
                                 throw c<"P">(var16, 7624663556617788125L, var1);
                              }

                              var10000 = var4;
                              var21 = c<"P">(c<"I">(var4, 7622674861660510870L, var1), 7624895248729371520L, var1);

                              try {
                                 switch (c<"e">(c<"I">(c<"I">(var10000, 7625252928628674336L, var1), 7629076651843202204L, var1), 7623165424104851818L, var1)) {
                                    case 0:
                                       var10000 = var4;
                                       break label110;
                                    case 1:
                                       break label112;
                                    case 2:
                                       break;
                                    case 3:
                                       break label109;
                                    default:
                                       break label113;
                                 }
                              } catch (Throwable var17) {
                                 throw c<"P">(var17, 7624663556617788125L, var1);
                              }
                           } catch (Throwable var18) {
                              boolean var26 = false;
                              return;
                           }

                           try {
                              try {
                                 var10000 = var4;
                                 c<"e">(c<"I">(c<"I">(var4, 7626289282212121971L, var1), 7622366826633429203L, var1), var21, 7622412868303902469L, var1);
                                 if (!var3) {
                                    break label115;
                                 }
                                 break label110;
                              } catch (Throwable var14) {
                                 throw c<"P">(var14, 7624663556617788125L, var1);
                              }
                           } catch (Throwable var15) {
                              boolean var29 = false;
                              return;
                           }
                        }

                        try {
                           c<"e">(c<"I">(c<"I">(var4, 7626289282212121971L, var1), 7622366826633429203L, var1), var21, 7622608993828405610L, var1);
                           break label113;
                        } catch (Throwable var9) {
                           boolean var27 = false;
                           return;
                        }
                     }

                     try {
                        try {
                           while (false) {
                           }

                           c<"e">(c<"I">(c<"I">(var10000, 7626289282212121971L, var1), 7622366826633429203L, var1), var21, 7625026227785068292L, var1);
                           break label115;
                        } catch (Throwable var12) {
                           throw c<"P">(var12, 7624663556617788125L, var1);
                        }
                     } catch (Throwable var13) {
                        boolean var31 = false;
                        return;
                     }
                  }

                  try {
                     var10000 = var4;
                     break label114;
                  } catch (Throwable var11) {
                     boolean var33 = false;
                     return;
                  }
               }

               try {
                  var10000 = var4;
                  c<"e">(c<"I">(c<"I">(var4, 7626289282212121971L, var1), 7622366826633429203L, var1), var21, 7625405641698269167L, var1);
                  break label115;
               } catch (Throwable var10) {
                  boolean var30 = false;
                  return;
               }
            }

            try {
               var10000 = var4;
               break label115;
            } catch (Throwable var8) {
               boolean var28 = false;
               return;
            }
         }

         try {
            String var35 = c<"I">(var10000, 7622674861660510870L, var1);
            int var10002 = a<"g">(12918, 949535698950082953L ^ var1);
            int var10004 = 1;
            int var22 = (int)c<"P">(var35, var10002, 7625738467400186134L, var1);

            int var10003;
            label64: {
               try {
                  var25 = c<"I">(c<"I">(var10000, 7626289282212121971L, var1), 7622366826633429203L, var1);
                  var36 = new Color;
                  var37 = var36;
                  var10003 = var22;
                  var10004 = c<"e">(c<"I">(var4, 7622674861660510870L, var1), 7625706621937839405L, var1);
                  int var10005 = a<"g">(19324, 6551450335588001920L ^ var1);
                  boolean var10007 = true;
                  if (var10004 == var10005) {
                     var10004 = 2 ^ 3;
                     int var40 = 2 ^ 3;
                     break label64;
                  }
               } catch (Throwable var5) {
                  throw c<"P">(var5, 7624663556617788125L, var1);
               }

               var10004 = 0;
               boolean var10006 = true;
            }

            var37./* $VF: Unable to resugar constructor */<init>(var10003, (boolean)var10004);
            c<"e">(var25, var36, 7622534485434136911L, var1);
            c<"e">(c<"I">(var4, 7626289282212121971L, var1), 7626477725026102303L, var1);
            return;
         } catch (Throwable var7) {
            boolean var34 = false;
            return;
         }
      }

      try {
         c<"e">(c<"I">(var10000, 7626289282212121971L, var1), 7626477725026102303L, var1);
      } catch (Throwable var6) {
         boolean var32 = false;
      }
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
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 17857173704695
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2779204952952254235
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: dload 1
      // 01b: dload 3
      // 01c: ldc2_w -2779375573681671209
      // 01f: lload 6
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/impl/C_12A66E.isHovered (DD)Z
      // 026: iload 8
      // 028: ifeq 21b
      // 02b: ifeq 20f
      // 02e: goto 03f
      // 031: ldc2_w -2780623676757218716
      // 034: lload 6
      // 036: pop2
      // 037: pop2
      // 038: checkcast java/lang/Throwable
      // 03b: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e: athrow
      // 03f: iload 5
      // 041: iload 8
      // 043: ifeq 1b7
      // 046: goto 057
      // 049: ldc2_w -2780623676757218716
      // 04c: lload 6
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/lang/Throwable
      // 053: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 056: athrow
      // 057: ifne 1ab
      // 05a: goto 06b
      // 05d: ldc2_w -2780623676757218716
      // 060: lload 6
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/Throwable
      // 067: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06a: athrow
      // 06b: aload 10
      // 06d: dup
      // 06e: ldc2_w -2778993827877814838
      // 071: lload 6
      // 073: pop2
      // 074: pop2
      // 075: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 078: ldc2_w -2778417116351778710
      // 07b: lload 6
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 082: astore 9
      // 084: ldc_w ""
      // 087: astore 0
      // 088: ldc2_w -2780034579499384935
      // 08b: lload 6
      // 08d: pop2
      // 08e: pop2
      // 08f: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 092: iload 8
      // 094: ifeq 0d3
      // 097: ifnonnull 0c7
      // 09a: goto 0ab
      // 09d: ldc2_w -2780623676757218716
      // 0a0: lload 6
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast java/lang/Throwable
      // 0a7: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aa: athrow
      // 0ab: aload 9
      // 0ad: ldc2_w -2780458605956092214
      // 0b0: lload 6
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0b7: ldc2_w -2778567387857844529
      // 0ba: lload 6
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 0c1: astore 0
      // 0c2: aload 10
      // 0c4: goto 189
      // 0c7: aload 10
      // 0c9: ldc2_w -2780034579499384935
      // 0cc: lload 6
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 0d3: ldc2_w -2781273283232883675
      // 0d6: lload 6
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getfield org/rusherhack/client/impl/C_88A257.ʪ Lorg/rusherhack/client/impl/Enum_883AE0;
      // 0dd: ldc2_w -2777613812293502509
      // 0e0: lload 6
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual java/lang/Enum.ordinal ()I
      // 0e7: tableswitch 160 0 3 29 78 106 137
      // 104: aload 9
      // 106: goto 117
      // 109: ldc2_w -2780623676757218716
      // 10c: lload 6
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast java/lang/Throwable
      // 113: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 116: athrow
      // 117: bipush 0
      // 118: ifne 16d
      // 11b: ldc2_w -2777714170958033737
      // 11e: lload 6
      // 120: pop2
      // 121: pop2
      // 122: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRed ()I
      // 125: ldc2_w -2779050764749847793
      // 128: lload 6
      // 12a: pop2
      // 12b: pop2
      // 12c: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 12f: astore 0
      // 130: aload 10
      // 132: goto 189
      // 135: aload 9
      // 137: ldc2_w -2779222979196473485
      // 13a: lload 6
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getGreen ()I
      // 141: ldc2_w -2779050764749847793
      // 144: lload 6
      // 146: pop2
      // 147: pop2
      // 148: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 14b: astore 0
      // 14c: aload 10
      // 14e: goto 189
      // 151: aload 9
      // 153: ldc2_w -2781101337104982873
      // 156: lload 6
      // 158: pop2
      // 159: pop2
      // 15a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getBlue ()I
      // 15d: ldc2_w -2779050764749847793
      // 160: lload 6
      // 162: pop2
      // 163: pop2
      // 164: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 167: astore 0
      // 168: aload 10
      // 16a: goto 189
      // 16d: goto 117
      // 170: aload 9
      // 172: ldc2_w -2781378404452465786
      // 175: lload 6
      // 177: pop2
      // 178: pop2
      // 179: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // 17c: ldc2_w -2779050764749847793
      // 17f: lload 6
      // 181: pop2
      // 182: pop2
      // 183: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 186: astore 0
      // 187: aload 10
      // 189: aload 0
      // 18a: ldc2_w -2778672580916499921
      // 18d: lload 6
      // 18f: pop2
      // 190: pop2
      // 191: putfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 194: aload 10
      // 196: bipush 3
      // 197: bipush 1
      // 198: ishr
      // 199: dup
      // 19a: dup_x2
      // 19b: dup
      // 19c: pop2
      // 19d: ldc2_w -2777799427132535906
      // 1a0: lload 6
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: putfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 1a7: bipush 1
      // 1a8: dup
      // 1a9: pop2
      // 1aa: ireturn
      // 1ab: aload 10
      // 1ad: ldc2_w -2777799427132535906
      // 1b0: lload 6
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: getfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 1b7: iload 8
      // 1b9: ifeq 20e
      // 1bc: ifeq 1fe
      // 1bf: goto 1d0
      // 1c2: ldc2_w -2780623676757218716
      // 1c5: lload 6
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast java/lang/Throwable
      // 1cc: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1cf: athrow
      // 1d0: aload 10
      // 1d2: dup
      // 1d3: bipush 2
      // 1d4: bipush 5
      // 1d5: iand
      // 1d6: bipush 1
      // 1d7: dup
      // 1d8: pop2
      // 1d9: ldc2_w -2777799427132535906
      // 1dc: lload 6
      // 1de: pop2
      // 1df: pop2
      // 1e0: putfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 1e3: ldc2_w -2781036311839378706
      // 1e6: lload 6
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/client/impl/C_12A66E.ƛ ()V
      // 1ed: goto 1fe
      // 1f0: ldc2_w -2780623676757218716
      // 1f3: lload 6
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast java/lang/Throwable
      // 1fa: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1fd: athrow
      // 1fe: aload 10
      // 200: dload 1
      // 201: dload 3
      // 202: iload 5
      // 204: invokespecial org/rusherhack/client/impl/C_204AD9.mouseClicked (DDI)Z
      // 207: pop
      // 208: bipush 4
      // 209: bipush 5
      // 20a: ixor
      // 20b: dup
      // 20c: dup
      // 20d: pop2
      // 20e: ireturn
      // 20f: aload 10
      // 211: ldc2_w -2777799427132535906
      // 214: lload 6
      // 216: pop2
      // 217: pop2
      // 218: getfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 21b: iload 8
      // 21d: ifeq 266
      // 220: ifeq 262
      // 223: goto 234
      // 226: ldc2_w -2780623676757218716
      // 229: lload 6
      // 22b: pop2
      // 22c: pop2
      // 22d: checkcast java/lang/Throwable
      // 230: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 233: athrow
      // 234: aload 10
      // 236: dup
      // 237: bipush 5
      // 238: bipush 3
      // 239: ishr
      // 23a: bipush 1
      // 23b: dup
      // 23c: pop2
      // 23d: ldc2_w -2777799427132535906
      // 240: lload 6
      // 242: pop2
      // 243: pop2
      // 244: putfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 247: ldc2_w -2781036311839378706
      // 24a: lload 6
      // 24c: pop2
      // 24d: pop2
      // 24e: invokevirtual org/rusherhack/client/impl/C_12A66E.ƛ ()V
      // 251: goto 262
      // 254: ldc2_w -2780623676757218716
      // 257: lload 6
      // 259: pop2
      // 25a: pop2
      // 25b: checkcast java/lang/Throwable
      // 25e: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 261: athrow
      // 262: bipush 0
      // 263: bipush 1
      // 264: dup
      // 265: pop2
      // 266: ireturn
   }

   private int К() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 51409085080732
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 3606612682385149262
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: iload 3
      // 014: ifne 116
      // 017: ldc2_w 3602998154269365490
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 020: ifnull 115
      // 023: goto 033
      // 026: ldc2_w 3603446516161151247
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast java/lang/Throwable
      // 02f: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 032: athrow
      // 033: aload 0
      // 034: ldc2_w 3602998154269365490
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 03d: ldc2_w 3606767933233133390
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: getfield org/rusherhack/client/impl/C_88A257.ʪ Lorg/rusherhack/client/impl/Enum_883AE0;
      // 046: ldc2_w 3609863835948225208
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: invokevirtual java/lang/Enum.ordinal ()I
      // 04f: iload 3
      // 050: ifne 131
      // 053: goto 063
      // 056: ldc2_w 3603446516161151247
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/Throwable
      // 05f: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 062: athrow
      // 063: tableswitch 178 0 3 42 88 117 149
      // 080: ldc2_w 3603446516161151247
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: checkcast java/lang/Throwable
      // 089: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08c: athrow
      // 08d: aload 0
      // 08e: bipush 0
      // 08f: ifne 0f5
      // 092: ldc2_w 3604068456341247649
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 09b: ldc2_w 3610244945283341057
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0a4: ldc2_w 3609825667396773852
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRed ()I
      // 0ad: ireturn
      // 0ae: ldc2_w 3603446516161151247
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/Throwable
      // 0b7: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: ldc2_w 3604068456341247649
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0c5: ldc2_w 3610244945283341057
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0ce: ldc2_w 3604297594271679512
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getGreen ()I
      // 0d7: ireturn
      // 0d8: aload 0
      // 0d9: ldc2_w 3604068456341247649
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0e2: ldc2_w 3610244945283341057
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0eb: ldc2_w 3606457434136229836
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getBlue ()I
      // 0f4: ireturn
      // 0f5: goto 08e
      // 0f8: aload 0
      // 0f9: ldc2_w 3604068456341247649
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 102: ldc2_w 3610244945283341057
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 10b: ldc2_w 3606734520785889517
      // 10e: lload 1
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // 114: ireturn
      // 115: aload 0
      // 116: ldc2_w 3604068456341247649
      // 119: lload 1
      // 11a: pop2
      // 11b: pop2
      // 11c: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 11f: ldc2_w 3610244945283341057
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: getfield org/rusherhack/client/impl/C_5A063F.Ȏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 128: ldc2_w 3603703636367033761
      // 12b: lload 1
      // 12c: pop2
      // 12d: pop2
      // 12e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 131: ireturn
   }

   @Override
   public double Ө() {
      long var1 = a ^ 102199938843221L;
      long var10001 = 1497848845103347545L;
      return this.έ;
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
      // 000: getstatic org/rusherhack/client/impl/C_12A66E.a J
      // 003: ldc2_w 24149536806368
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 248111496325594162
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 244394943539679625
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_12A66E.ǜ Z
      // 021: iload 4
      // 023: ifne 25c
      // 026: ifeq 258
      // 029: goto 039
      // 02c: ldc2_w 251700978786938995
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/Throwable
      // 035: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w 251164241641088398
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/C_12A66E.Ȩ Lorg/rusherhack/client/impl/C_88A257;
      // 043: ifnull 06c
      // 046: goto 056
      // 049: ldc2_w 251700978786938995
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/lang/Throwable
      // 052: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 055: athrow
      // 056: bipush 3
      // 057: bipush 5
      // 058: iand
      // 059: dup
      // 05a: dup
      // 05b: pop2
      // 05c: goto 070
      // 05f: ldc2_w 251700978786938995
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/Throwable
      // 068: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06b: athrow
      // 06c: bipush 0
      // 06d: bipush 1
      // 06e: dup
      // 06f: pop2
      // 070: istore 5
      // 072: iload 5
      // 074: iload 4
      // 076: ifne 13f
      // 079: ifeq 12a
      // 07c: goto 08c
      // 07f: ldc2_w 251700978786938995
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/Throwable
      // 088: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08b: athrow
      // 08c: iload 0
      // 08d: ldc2_w 247983565336337476
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokestatic java/lang/Character.isDigit (C)Z
      // 096: iload 4
      // 098: ifne 0ee
      // 09b: goto 0ab
      // 09e: ldc2_w 251700978786938995
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast java/lang/Throwable
      // 0a7: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aa: athrow
      // 0ab: ifne 0d2
      // 0ae: goto 0be
      // 0b1: ldc2_w 251700978786938995
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast java/lang/Throwable
      // 0ba: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bd: athrow
      // 0be: bipush 5
      // 0bf: bipush 3
      // 0c0: ishr
      // 0c1: bipush 1
      // 0c2: dup
      // 0c3: pop2
      // 0c4: ireturn
      // 0c5: ldc2_w 251700978786938995
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/Throwable
      // 0ce: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d1: athrow
      // 0d2: aload 1
      // 0d3: ldc2_w 245210648142966840
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 0dc: iload 0
      // 0dd: invokedynamic makeConcatWithConstants (Ljava/lang/String;C)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0e2: ldc2_w 251944825454369070
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/String
      // 0eb: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 0ee: sipush 1075
      // 0f1: ldc2_w 2347319214128926051
      // 0f4: lload 2
      // 0f5: lxor
      // 0f6: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: bipush 1
      // 0fc: dup
      // 0fd: pop2
      // 0fe: iload 4
      // 100: ifne 255
      // 103: if_icmple 22d
      // 106: goto 116
      // 109: ldc2_w 251700978786938995
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/lang/Throwable
      // 112: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 115: athrow
      // 116: bipush 3
      // 117: bipush 3
      // 118: ixor
      // 119: bipush 1
      // 11a: dup
      // 11b: pop2
      // 11c: ireturn
      // 11d: ldc2_w 251700978786938995
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: checkcast java/lang/Throwable
      // 126: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 129: athrow
      // 12a: iload 0
      // 12b: ldc2_w 251713788761645550
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokestatic java/lang/Character.toLowerCase (C)C
      // 134: dup
      // 135: istore 0
      // 136: ldc2_w 247983565336337476
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokestatic java/lang/Character.isDigit (C)Z
      // 13f: iload 4
      // 141: ifne 1f1
      // 144: ifne 1de
      // 147: goto 157
      // 14a: ldc2_w 251700978786938995
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast java/lang/Throwable
      // 153: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 156: athrow
      // 157: iload 0
      // 158: sipush 23222
      // 15b: ldc2_w 8956432267510535137
      // 15e: lload 2
      // 15f: lxor
      // 160: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: iload 4
      // 16a: ifne 1db
      // 16d: goto 17d
      // 170: ldc2_w 251700978786938995
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: checkcast java/lang/Throwable
      // 179: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17c: athrow
      // 17d: if_icmplt 1c9
      // 180: goto 190
      // 183: ldc2_w 251700978786938995
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: checkcast java/lang/Throwable
      // 18c: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18f: athrow
      // 190: iload 0
      // 191: sipush 19308
      // 194: ldc2_w 217924434023301690
      // 197: lload 2
      // 198: lxor
      // 199: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: bipush 1
      // 19f: dup
      // 1a0: pop2
      // 1a1: iload 4
      // 1a3: ifne 201
      // 1a6: goto 1b6
      // 1a9: ldc2_w 251700978786938995
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast java/lang/Throwable
      // 1b2: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b5: athrow
      // 1b6: if_icmple 1de
      // 1b9: goto 1c9
      // 1bc: ldc2_w 251700978786938995
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast java/lang/Throwable
      // 1c5: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c8: athrow
      // 1c9: bipush 0
      // 1ca: bipush 1
      // 1cb: goto 1db
      // 1ce: ldc2_w 251700978786938995
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/Throwable
      // 1d7: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1da: athrow
      // 1db: dup
      // 1dc: pop2
      // 1dd: ireturn
      // 1de: aload 1
      // 1df: ldc2_w 245210648142966840
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: getfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 1e8: ldc2_w 251625892316809091
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual java/lang/String.length ()I
      // 1f1: sipush 21664
      // 1f4: ldc2_w 9116794248959942131
      // 1f7: lload 2
      // 1f8: lxor
      // 1f9: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: bipush 1
      // 1ff: dup
      // 200: pop2
      // 201: iload 4
      // 203: ifne 255
      // 206: if_icmpne 22d
      // 209: goto 219
      // 20c: ldc2_w 251700978786938995
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: checkcast java/lang/Throwable
      // 215: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 218: athrow
      // 219: bipush 3
      // 21a: bipush 3
      // 21b: ixor
      // 21c: bipush 1
      // 21d: dup
      // 21e: pop2
      // 21f: ireturn
      // 220: ldc2_w 251700978786938995
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: checkcast java/lang/Throwable
      // 229: invokestatic org/rusherhack/client/impl/C_12A66E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 22c: athrow
      // 22d: aload 1
      // 22e: dup
      // 22f: ldc2_w 245210648142966840
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: getfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 238: iload 0
      // 239: invokedynamic makeConcatWithConstants (Ljava/lang/String;C)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 23e: ldc2_w 245210648142966840
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: putfield org/rusherhack/client/impl/C_12A66E.ű Ljava/lang/String;
      // 247: bipush 2
      // 248: bipush 3
      // 249: ixor
      // 24a: aload 1
      // 24b: ldc2_w 247913475458148601
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: invokevirtual org/rusherhack/client/impl/C_12A66E.ƛ ()V
      // 254: bipush 1
      // 255: dup
      // 256: pop2
      // 257: ireturn
      // 258: bipush 0
      // 259: bipush 1
      // 25a: dup
      // 25b: pop2
      // 25c: ireturn
   }

   static {
      b();
      long var0 = a ^ 17731124207843L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "ÄoJwÇ%m\u0081\u0007<úÞÑMòÏèµâìYks\u0018\t\u0000![ ÝÞ\b";
      int var7 = "ÄoJwÇ%m\u0081\u0007<úÞÑMòÏèµâìYks\u0018\t\u0000![ ÝÞ\b".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)((int)(var10 >>> 56)),
                  (byte)((int)(var10 >>> 48)),
                  (byte)((int)(var10 >>> 40)),
                  (byte)((int)(var10 >>> 32)),
                  (byte)((int)(var10 >>> 24)),
                  (byte)((int)(var10 >>> 16)),
                  (byte)((int)(var10 >>> 8)),
                  (byte)((int)var10)
               }
            );
            long var21 = ((long)var12[0] & 255L) << 56
               | ((long)var12[1] & 255L) << 48
               | ((long)var12[2] & 255L) << 40
               | ((long)var12[3] & 255L) << 32
               | ((long)var12[4] & 255L) << 24
               | ((long)var12[5] & 255L) << 16
               | ((long)var12[6] & 255L) << 8
               | (long)var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     e = new Integer[6];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "³ø`Â\båçQE\u008b\u0013¡Æ\u001b+¨";
                  var7 = "³ø`Â\båçQE\u008b\u0013¡Æ\u001b+¨".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = ((long)var9[0] & 255L) << 56
               | ((long)var9[1] & 255L) << 48
               | ((long)var9[2] & 255L) << 40
               | ((long)var9[3] & 255L) << 32
               | ((long)var9[4] & 255L) << 24
               | ((long)var9[5] & 255L) << 16
               | ((long)var9[6] & 255L) << 8
               | (long)var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2596;
      if (e[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_12A66E", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         e[var3] = var15;
      }

      return e[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_12A66E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 2;
               case 2 -> 22;
               case 3 -> 59;
               case 4 -> 46;
               case 5 -> 8;
               case 6 -> 44;
               case 7 -> 30;
               case 8 -> 17;
               case 9 -> 20;
               case 10 -> 57;
               case 11 -> 11;
               case 12 -> 14;
               case 13 -> 27;
               case 14 -> 26;
               case 15 -> 15;
               case 16 -> 1;
               case 17 -> 25;
               case 18 -> 55;
               case 19 -> 54;
               case 20 -> 39;
               case 21 -> 45;
               case 22 -> 24;
               case 23 -> 23;
               case 24 -> 56;
               case 25 -> 3;
               case 26 -> 32;
               case 27 -> 37;
               case 28 -> 21;
               case 29 -> 33;
               case 30 -> 12;
               case 31 -> 47;
               case 32 -> 38;
               case 33 -> 42;
               case 34 -> 52;
               case 35 -> 60;
               case 36 -> 58;
               case 37 -> 13;
               case 38 -> 62;
               case 39 -> 6;
               case 40 -> 50;
               case 41 -> 49;
               case 42 -> 34;
               case 43 -> 16;
               case 44 -> 48;
               case 45 -> 61;
               case 46 -> 28;
               case 47 -> 31;
               case 48 -> 7;
               case 49 -> 0;
               case 50 -> 51;
               case 51 -> 29;
               case 52 -> 53;
               case 53 -> 18;
               case 54 -> 63;
               case 55 -> 41;
               case 56 -> 9;
               case 57 -> 10;
               case 58 -> 19;
               case 59 -> 40;
               case 60 -> 5;
               case 61 -> 36;
               case 62 -> 43;
               default -> 35;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      i[0] = "\u0001S\u0015n\t\u0017\u001dI\u00172\u0013\u0003\rJ\\#\u0017\u000b\u000bO\u0006n\u0012\u000f\u001eM\\Ʀ";
      i[1] = "s\ry\u0016u%x\u0002hY\b=k\u0005a\u0010";
      i[2] = "w\u000e]\t\u0015>|\u0001LFo:o\u0000\\\tY>x";
      i[3] = "SI1ne\u0007OS32\u007f\u0013_Px#{\u001bYU\"n~\u001fLWxŨ";
      i[4] = boolean.class;
      j[4] = "java/lang/Boolean";
      i[5] = int.class;
      j[5] = "java/lang/Integer";
      i[6] = void.class;
      j[6] = "java/lang/Void";
      i[7] = double.class;
      j[7] = "java/lang/Double";
      i[8] = "\u000f?o*\\\u001b\u0013%mvF\u000f\u0003&&gB\u0007\u0005#|*O\u001e\tc{aZ\u001a\t#o*m\u0001\f\"zWK\u001a\u0014$fc";
      i[9] = "\"J2H\u0014\u0005>P0\u0014\u000e\u0011.S{\u0005\n\u0019(V!H\u000f\u001d=T{ԯ";
      i[10] = "xm<bh7dw>>r#ttu/v+rq/bs/gsu˛";
      i[11] = "`7XM9\u0012|-Z\u0011#\u0006l.\u0011\u0000'\u000ej+KM\"\n\u007f)\u0011ν";
      i[12] = "]RAh/\u001dV]P'H\u001fCVPls";
      i[13] = "t\u0017R}\f\u0000h\rP!\u0016\u0014x\u000e\u001b0\u0012\u001c~\u000bA}\u0017\u0018k\t\u001bĎ";
      i[14] = "<!&j)T7.7%DP721hs]$";
      i[15] = char.class;
      j[15] = "java/lang/Character";
      i[16] = "\u000f<Q\u0010\u001fC\u0013&SL\u0005W\u0003%\u0018]\u0002D\u0005`E[\u0019B\t Q\u0010>S\u0014:_P\n";
      i[17] = "aN\u000f$!ujA\u001ek@{aJ\u001a1";
      i[18] = "%q\u0017zSa.~\u000651b!w";
      i[19] = long.class;
      j[19] = "java/lang/Long";
      i[20] = "H\u0003C\u000fccU\u0016\u001b-\"nM\u0010";
      i[21] = "\u001f>\u0003Cse\u0003$\u0001\u001fiq\u0013'J\u000emy\u0015\"\u0010C``\u0019b\u0016\bot\u0015>J$Su\u001e(\u0001\u001fdbB\b";
      i[22] = "\u0007sh\u0019\u001c\u000e\u001bijE\u0006\u001a\u000bj!T\u0002\u0012\ro{\u0019\u0007\u0016\u0018m!ճ";
      i[23] = float.class;
      j[23] = "java/lang/Float";
      i[24] = "^c\u0004\u001e\u0010\u001cBy\u0006B\n\bRzMS\u000e\u0000T\u007f\u0017\u001e\u0003\u0019X?\u0011U\f\rTcMV\r\u0007E?*v\r\u0007EC\u0006^\u0006\fCt\u0011";
      i[25] = "R\u0007d\u007fE=N\u001df#_)^\u001e-2[!X\u001bw\u007fV8T[v8\u0019<U\u0010n4\u0019\u001cU\u0010n4u)N\u0010";
      i[26] = "Ut\u0010u\u001aPC3MNƶm\u0006\"\u0007-^\u000b\u0004!\u0004 %";
      i[27] = "pqF\t3 )c\u000e^Pt \u007f4W-vM8\u0004\b9\"q\u007f\u0011J=\u001b";
      i[28] = " 5Vp\u001a\u0006h>M}gĠ\u001aeK:\\Sy4\u000boY=";
      i[29] = "\u0002P\u001bdQ)\rYJb-pHmEuLm3HI|Fr\\ZFeR\u0011\t_\u001c!CrX\u001fI$-";
      i[30] = "\b'\u000fh\b\f]4\u000e*rʞ7{Jj\u0013N^4\u000b,M";
      i[31] = "n\u0007Z,sy7\u0015\u0012{\u0010->\t+rh\":uYl++jI\u001eyi/S";
      i[32] = "\u001dZG\f5$\u0012S\u0016\nI`Ko\u001f\r$fgB\u0003\u001fIuAM\u0013\u0011&gNT\u0007r qJ@\u001b\u001d2~STx";
      i[33] = "a\u001d[t\u0000cwZ\u0006OV^7HW&\u0000 \u007f\u0018\u0005$?gaMTpA/1\u001fVO";
      i[34] = "\u0001\u0006NC^BX\u0014\u0006\u0014=\u0016Q\b(\u0010Y\u0004Q.93=BFO\u001f@\u0001\u0005S\r\u001by";
      i[35] = "x\\K.gNoBO \nճ\u0016NW#gDqYI'i";
      i[36] = "q\u0007TA\u007f!7J\u0015\u0011\u001d'5P\u001f\rg=.UdJgg!\u0003X\rr%%:_\u000b&5q\u0006\u0018\u001ed1H\u0003YA->5E\u0014\u0000}\\";
      i[37] = "}hB1{D\"hL&\u0005A$u^2D_1\u000f\u001cb5\t/rZ/tYM4_dl\u0000qsJ&h9";
      i[38] = "L27\u0004?XO( \u001aQ\tY\"-#-\u001fB-=xhX\u0013{0\u0005.\u0015R+REl[\u0012r)E`\nLKoEoT\u001a0oI>\n#p(C8\\\u001f7=\u0001<e\u001evlIh\u001e\u001ez=\u0017Q";
      i[39] = " \u0014\u0012W1\u001ay\u0006Z\u0000RZp\u001ap\u0000>!&\u001c\u0011\u0004k\u001da\tS\u0000R\u001dq\u0017I\u00164\u001fr\u0014Dm";
      i[40] = "Mzi'rE[=4\u001cɭx\u001d,v!7HH?wc";
      i[41] = "\u001eYSG8W\b\u001e\u000e|\u03a2jL^\u000bM>\u0011LRZ\u0013";
      i[42] = "Q\u0010'h!6\b\u0002o?Bv\u0001\u001eP(/`\nb$(ydU^c=;`l^s#!v\n\\p ,\r";
      i[43] = "Y\u001c\u007f'\u0007\u000f\u0011\u0017d*z[\u000e\nF8\u001cX\u000e\fq/zY\u0007I#?FI\u0000L-U";
      i[44] = "49\u0010\u001f('of\u0010[Rƺ\u0005kNXc%~kB\t=\u001c";
      i[45] = "I1Njm\u0011[y_fUc`IfLUD\u0015cH7mV]rD";
      i[46] = "O2\u0003r30\t\u007fB\"Q)\u001bi\\>1MMu\b+hq\n`J/Q";
      i[47] = "\u0015Q*|~~S\u001ck,\u001cbW!\u007f4`r,Vdt'mO\u0007$!\"\u0003";
      i[48] = "I\n'Ho\u0011Y\r\"F\u0005A^\u0007g-hFX\u0007~\u0018a@$S%I4\u0014_S)\u0018j-\u0019S&F<V\u0019_w\u0018\u0005\u0010\u0019P)N~\u0010\u0015\u0001ww8\u0010\u001a_!\f8\u001cK\u0001\u0018\u00189A\u001b\u0002v\u0012gQUn#\r>D\u001dRd\u0018|@$UbLl\u0014\u0018\u0012w\u000eh-\u0018\u0002i\u0014~K\u001a\u0001j\u0019\u0005";
      i[49] = "yBpA\u0016Su\u0005zFrW{Dk\u00106HtQ\u0010DO\u001f\"\\m\u0002\u0002^r>+\u0007IF+\u0002l\u0012\u000bB\u0012R L\u0013\u001fo\\)\u001eI/";
      i[50] = "-y9/s\u0014er\"\"\u000eƳ\u0017.gc?\u0016l.k2a";
      i[51] = "\u0001\u000e\u000e5\u001a;\u0017IS\u000eD}.S\u0016c_k\u00024U3\u001b7WOU?Jin\tU0\u0014?\u0015\tYaJ\u0006TJP5Ke\u0005\n\u00050%";
      i[52] = "b\u0002\u0010_\u001bx9]\u0010\u001ba·SPN\u0018Pz(PBI\u000eC";
      i[53] = "j\"\u001bmw%?1\u001a/\rƫUs_n<,.sS?b";
      i[54] = "\u0002*Cs;L\u0014m\u001eHŴqT-\u0015xf\f\u0012`T(\u0004";
      i[55] = "H\u0003=&\u0010l^D`\u001dӏQ\u001a\u0004e,\u0016*\u001a\b4r/";
      i[56] = "_&~~\u0010TIa#EƄi\r!&t\u0016\u0012\r-w*/";
      i[57] = "uK\fIE!=@\u0017D8ưO\u001f\u0015\u0002Uw5\\\u000f\u0004\t";
      i[58] = "5Io\u000f*\u001c`ZnMPӌ\n\u0018+\fa\u0015q\u0018']?,";
      i[59] = "YK\"Yc0\u001aQ$\u0005\u000eψg\rwEm1\u0001\u000ftF`J";
      i[60] = "lT\rvd1$_\u0016{\u0019ЕV\u0004\u0010<\"d5UPi'\n";
      i[61] = "c2xT B: 0\u0003C\u00163<\u000f\u0014.\u00148@{\u0014x\u0010g|<\u0001:\u0014^";
      i[62] = "6\u0000,yQ\u0014i\u0000\"n/\u0015a<7mN\u000figpm\u0014\u0000?[7xV\u0004\u0006^v'\u001f\u000b{\u0018;fOi";
      i[63] = "Z>JK1JT9\u0015QRKW +I3AS&\u0002x5@]&s^cG_dKL+VS\\";
      i[64] = "d\u0005\u001ct\u0012j=\u0017T#q*4\u000bn*\f<YL^u\u0018he\u000bK7\u001cQe\u001bU-\n7g\u0018V q";
      i[65] = "R!q]@,\u0011;w\u0001-ɐlf:\b\u00175W?(@@";
      i[66] = "\\)r\u000fJ1\u0005;:X)q\f'\u0003QQj\b[qO\u0012cXg6ZPgag&DJq\u0007e%GG\n";
      i[67] = ";Hj/N\u001e.\u0010f3q\u001c<R\t%\u0015\u001a<.<rA\u0017<^g7K\u0004Q\u0012;=\u0012\u001c7\u00108>\u001fg";
      i[68] = "]i\u0019ZF O!\bV~Gp\u0019&r~u\u0001;\u001f\u0007FgI*\u0013";
      i[69] = "\u0012i\u001dkv\u001c\u0004.@Pİ!DnK`+\\\u0002#\n0";
      i[70] = "\rlY@H\u0018\u001f$HLpO\r!`j: ['\u0001LI\u001c\u001c2CHp";
      i[71] = "\u0004u/Pz\u000e[u!G\u0004\u000fSR%N_\u000fNs.Q\u0004HN)!\u00078\u000f[k%>=N\u0004\"*C{\u0003ErH";
      i[72] = ";<QK\u0014H-{\fpǿunx\u000fKE\u0016?8ZN";
      i[73] = "(\u00117\u0016yL`\u001a,\u001b\u0004\u0018\u007f\u0007\u001a\u0003b\u000bH\u00162\bi\r\u007f\u0001T\u000b}\u0012n\u0015i\bg\u0005p{";
      i[74] = "\fg}\u0015KCC&;K9MF7#\u0012PN<`8OP\u0013\u0000'-\rT*";
      i[75] = "\u000f=<{\u001d\u0012V/t,~F_3^,\u0012)\t5?(G\u0015N },~";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = f(1236345788959004L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1236345788959004L, 0L);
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
                     i[var4] = var19;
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
               var23 = f(1236345788959004L, 0L);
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
         if (var8 != 'I' && var8 != 'g' && var8 != 243 && var8 != 'W') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_12A66E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
