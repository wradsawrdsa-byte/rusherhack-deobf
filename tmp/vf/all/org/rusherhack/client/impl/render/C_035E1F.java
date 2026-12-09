package org.rusherhack.client.impl.render;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_035E1F {
   private static final Map<IGraphic, C_00BF5B> Ƭ;
   private static final long a = C_D10D50.a(-6117338008468010129L, -1022511330259149502L, MethodHandles.lookup().lookupClass()).a(480779920527L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[86];
   private static final String[] f = new String[86];

   private static class_1011 Ր(VectorGraphic param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_035E1F.a J
      // 003: ldc2_w 1401241383232
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -461852615192466949
      // 00e: lload 1
      // 00f: invokedynamic Ö (JJ)[I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 5
      // 016: ldc2_w -465699734972647683
      // 019: lload 1
      // 01a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: astore 0
      // 020: astore 3
      // 021: new java/lang/String
      // 024: dup
      // 025: aload 0
      // 026: ldc2_w -465573755028067714
      // 029: lload 1
      // 02a: invokedynamic Ø (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w -462688386181877719
      // 032: lload 1
      // 033: invokedynamic Ì (JJ)Ljava/nio/charset/Charset; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 03b: astore 7
      // 03d: aload 0
      // 03e: aload 3
      // 03f: ifnonnull 053
      // 042: ifnull 098
      // 045: goto 052
      // 048: ldc2_w -461676127189763424
      // 04b: lload 1
      // 04c: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 0
      // 053: ldc2_w -462323109079724265
      // 056: lload 1
      // 057: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: goto 098
      // 05f: astore 6
      // 061: aload 0
      // 062: aload 3
      // 063: ifnonnull 077
      // 066: ifnull 095
      // 069: goto 076
      // 06c: ldc2_w -461676127189763424
      // 06f: lload 1
      // 070: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: ldc2_w -462323109079724265
      // 07a: lload 1
      // 07b: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 6
      // 082: aload 3
      // 083: ifnull 097
      // 086: astore 4
      // 088: aload 6
      // 08a: aload 4
      // 08c: ldc2_w -463177456332694708
      // 08f: lload 1
      // 090: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 6
      // 097: athrow
      // 098: new java/io/ByteArrayInputStream
      // 09b: dup
      // 09c: aload 7
      // 09e: ldc2_w -462688386181877719
      // 0a1: lload 1
      // 0a2: invokedynamic Ì (JJ)Ljava/nio/charset/Charset; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w -465382868216703081
      // 0aa: lload 1
      // 0ab: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 0b3: astore 6
      // 0b5: new com/github/weisj/jsvg/rh/parser/SVGLoader
      // 0b8: dup
      // 0b9: invokespecial com/github/weisj/jsvg/rh/parser/SVGLoader.<init> ()V
      // 0bc: aload 6
      // 0be: sipush 3725
      // 0c1: ldc2_w 12607531084101651
      // 0c4: lload 1
      // 0c5: lxor
      // 0c6: pop2
      // 0c7: pop
      // 0c8: ldc "0?1\"'8*+!!xe%8#:*#!d1<%"
      // 0ca: ldc2_w -464893647054489272
      // 0cd: lload 1
      // 0ce: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w -464523281716270391
      // 0d6: lload 1
      // 0d7: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/net/URI; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w -462309257759720122
      // 0df: lload 1
      // 0e0: invokedynamic Ö (JJ)Lcom/github/weisj/jsvg/rh/parser/LoaderContext; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w -466033462641800414
      // 0e8: lload 1
      // 0e9: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/github/weisj/jsvg/rh/SVGDocument; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: astore 0
      // 0ef: aload 0
      // 0f0: aload 6
      // 0f2: ldc2_w -462323109079724265
      // 0f5: lload 1
      // 0f6: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: goto 122
      // 0fe: astore 4
      // 100: aload 6
      // 102: ldc2_w -462323109079724265
      // 105: lload 1
      // 106: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aload 4
      // 10d: aload 3
      // 10e: ifnull 121
      // 111: astore 7
      // 113: aload 4
      // 115: dup
      // 116: aload 7
      // 118: ldc2_w -463177456332694708
      // 11b: lload 1
      // 11c: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: ifnonnull 14c
      // 125: new java/io/IOException
      // 128: dup
      // 129: sipush 30772
      // 12c: ldc2_w 4098192094148808363
      // 12f: lload 1
      // 130: lxor
      // 131: pop2
      // 132: pop
      // 133: ldc "Failed to parse SVG graphic"
      // 135: ldc2_w -463000394345180441
      // 138: lload 1
      // 139: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 141: athrow
      // 142: ldc2_w -461676127189763424
      // 145: lload 1
      // 146: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 0
      // 14d: ldc2_w -461736921062506501
      // 150: lload 1
      // 151: invokedynamic Ø (Ljava/lang/Object;JJ)Lcom/github/weisj/jsvg/rh/view/FloatSize; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: astore 6
      // 158: bipush 2
      // 159: bipush 3
      // 15a: ixor
      // 15b: dup
      // 15c: dup
      // 15d: pop2
      // 15e: aload 6
      // 160: ldc2_w -464936215799337717
      // 163: lload 1
      // 164: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ldc2_w -461765167735775096
      // 16c: lload 1
      // 16d: invokedynamic Ö (FJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w -465067002852173634
      // 175: lload 1
      // 176: invokedynamic Ö (IIJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: istore 4
      // 17d: bipush 3
      // 17e: bipush 1
      // 17f: ishr
      // 180: dup
      // 181: dup
      // 182: pop2
      // 183: aload 6
      // 185: ldc2_w -465084729297162078
      // 188: lload 1
      // 189: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ldc2_w -461765167735775096
      // 191: lload 1
      // 192: invokedynamic Ö (FJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w -465067002852173634
      // 19a: lload 1
      // 19b: invokedynamic Ö (IIJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: dup
      // 1a1: istore 7
      // 1a3: aload 5
      // 1a5: dup_x1
      // 1a6: dup_x2
      // 1a7: iload 4
      // 1a9: ldc2_w -462496717669390921
      // 1ac: lload 1
      // 1ad: invokedynamic Ø (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ldc2_w -464632444792497553
      // 1b5: lload 1
      // 1b6: invokedynamic Ø (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ldc2_w -465201460688780633
      // 1be: lload 1
      // 1bf: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: i2f
      // 1c5: iload 4
      // 1c7: i2f
      // 1c8: fdiv
      // 1c9: aload 5
      // 1cb: ldc2_w -464720176063345464
      // 1ce: lload 1
      // 1cf: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: i2f
      // 1d5: iload 7
      // 1d7: i2f
      // 1d8: fdiv
      // 1d9: ldc2_w -462899625735304950
      // 1dc: lload 1
      // 1dd: invokedynamic Ö (FFJJ)F bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: fstore 8
      // 1e4: bipush 4
      // 1e5: bipush 5
      // 1e6: ixor
      // 1e7: dup
      // 1e8: dup
      // 1e9: pop2
      // 1ea: iload 4
      // 1ec: i2f
      // 1ed: fload 8
      // 1ef: fmul
      // 1f0: ldc2_w -461765167735775096
      // 1f3: lload 1
      // 1f4: invokedynamic Ö (FJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w -465067002852173634
      // 1fc: lload 1
      // 1fd: invokedynamic Ö (IIJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: istore 4
      // 204: bipush 3
      // 205: bipush 5
      // 206: iand
      // 207: dup
      // 208: dup
      // 209: pop2
      // 20a: iload 7
      // 20c: i2f
      // 20d: fload 8
      // 20f: fmul
      // 210: ldc2_w -461765167735775096
      // 213: lload 1
      // 214: invokedynamic Ö (FJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: ldc2_w -465067002852173634
      // 21c: lload 1
      // 21d: invokedynamic Ö (IIJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: istore 7
      // 224: new java/awt/image/BufferedImage
      // 227: dup
      // 228: iload 4
      // 22a: iload 7
      // 22c: bipush 2
      // 22d: bipush 1
      // 22e: dup
      // 22f: pop2
      // 230: invokespecial java/awt/image/BufferedImage.<init> (III)V
      // 233: dup
      // 234: astore 8
      // 236: ldc2_w -465478275309710433
      // 239: lload 1
      // 23a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/awt/Graphics2D; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: astore 9
      // 241: aload 9
      // 243: dup
      // 244: ldc2_w -464794790129849871
      // 247: lload 1
      // 248: invokedynamic Ì (JJ)Ljava/awt/RenderingHints$Key; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w -462804532961708673
      // 250: lload 1
      // 251: invokedynamic Ì (JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: ldc2_w -465893222533633616
      // 259: lload 1
      // 25a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ldc2_w -466062055576232638
      // 262: lload 1
      // 263: invokedynamic Ì (JJ)Ljava/awt/RenderingHints$Key; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w -465966323288841175
      // 26b: lload 1
      // 26c: invokedynamic Ì (JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc2_w -465893222533633616
      // 274: lload 1
      // 275: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: aload 0
      // 27b: aconst_null
      // 27c: new com/github/weisj/jsvg/rh/view/ViewBox
      // 27f: aload 9
      // 281: dup_x1
      // 282: dup
      // 283: pop2
      // 284: dup
      // 285: fconst_0
      // 286: dup
      // 287: iload 4
      // 289: i2f
      // 28a: iload 7
      // 28c: i2f
      // 28d: invokespecial com/github/weisj/jsvg/rh/view/ViewBox.<init> (FFFF)V
      // 290: ldc2_w -465287862346516911
      // 293: lload 1
      // 294: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: aload 9
      // 29b: ldc2_w -462639467035467797
      // 29e: lload 1
      // 29f: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: goto 2b5
      // 2a7: astore 0
      // 2a8: aload 0
      // 2a9: aload 9
      // 2ab: ldc2_w -462639467035467797
      // 2ae: lload 1
      // 2af: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: athrow
      // 2b5: new net/minecraft/class_1011
      // 2b8: dup
      // 2b9: ldc2_w -462436716345561903
      // 2bc: lload 1
      // 2bd: invokedynamic Ì (JJ)Lnet/minecraft/class_1011$class_1012; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: iload 4
      // 2c4: iload 7
      // 2c6: bipush 2
      // 2c7: bipush 5
      // 2c8: iand
      // 2c9: bipush 1
      // 2ca: dup
      // 2cb: pop2
      // 2cc: invokespecial net/minecraft/class_1011.<init> (Lnet/minecraft/class_1011$class_1012;IIZ)V
      // 2cf: astore 0
      // 2d0: bipush 3
      // 2d1: bipush 2
      // 2d2: ishr
      // 2d3: bipush 1
      // 2d4: dup
      // 2d5: pop2
      // 2d6: dup
      // 2d7: istore 9
      // 2d9: iload 7
      // 2db: if_icmpge 333
      // 2de: bipush 3
      // 2df: bipush 3
      // 2e0: ixor
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: dup
      // 2e5: istore 10
      // 2e7: iload 4
      // 2e9: if_icmpge 32b
      // 2ec: aload 0
      // 2ed: iload 9
      // 2ef: aload 8
      // 2f1: iload 10
      // 2f3: dup_x2
      // 2f4: iinc 10 1
      // 2f7: iload 9
      // 2f9: ldc2_w -464654630497253538
      // 2fc: lload 1
      // 2fd: invokedynamic Ø (Ljava/lang/Object;IIJJ)I bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ldc2_w -462141008357725855
      // 305: lload 1
      // 306: invokedynamic Ø (Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: iload 10
      // 30d: aload 3
      // 30e: ifnonnull 330
      // 311: goto 31e
      // 314: ldc2_w -461676127189763424
      // 317: lload 1
      // 318: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: athrow
      // 31e: goto 2e7
      // 321: ldc2_w -461676127189763424
      // 324: lload 1
      // 325: invokedynamic Ö (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: athrow
      // 32b: iinc 9 1
      // 32e: iload 9
      // 330: goto 2d9
      // 333: aload 0
      // 334: areturn
   }

   private C_035E1F() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static class_1011 Ў(IGraphic var0) {
      long var1 = a ^ 33973988605992L;
      long var10000 = -8575077036410447725L;
      int[] var3 = C_00BF5B.ư();
      IGraphic var4 = var0;

      label91: {
         label80: {
            try {
               var15 = var4;
               if (var3 != null) {
                  break label80;
               }

               if (var4 instanceof VectorGraphic) {
                  break label91;
               }
            } catch (Throwable var11) {
               long var10001 = -8574902471503639608L;
               throw a(var11);
            }

            var15 = var0;
         }

         long var21 = -8575428019457691819L;
         InputStream var13 = var15.openInputStream();

         class_1011 var5;
         try {
            var21 = -8575160986172318804L;
            var5 = class_1011.method_4309(var13);
         } catch (Throwable var9) {
            label88: {
               label53: {
                  try {
                     var17 = var13;
                     if (var3 != null) {
                        break label53;
                     }

                     if (var13 == null) {
                        throw var9;
                     }
                  } catch (Throwable var8) {
                     var21 = -8574902471503639608L;
                     throw a(var8);
                  }

                  try {
                     var17 = var13;
                  } catch (Throwable var7) {
                     var18 = var7;
                     boolean var23 = false;
                     break label88;
                  }
               }

               try {
                  var21 = -8575592336839262593L;
                  var17.close();
               } catch (Throwable var6) {
                  var18 = var6;
                  boolean var24 = false;
                  break label88;
               }

               var18 = var9;
               if (var3 == null) {
                  throw var9;
               }
            }

            Throwable var14 = var18;
            long var10002 = -8576426890449294812L;
            var9.addSuppressed(var14);
            throw var9;
         }

         label69: {
            try {
               var19 = var13;
               if (var3 != null) {
                  break label69;
               }

               if (var13 == null) {
                  return var5;
               }
            } catch (Throwable var10) {
               var21 = -8574902471503639608L;
               throw a(var10);
            }

            var19 = var13;
         }

         var21 = -8575592336839262593L;
         var19.close();
         return var5;
      }

      VectorGraphic var12;
      VectorGraphic var16 = var12 = (VectorGraphic)var0;
      long var20 = -8583564344182202251L;
      return Ր(var16);
   }

   public static C_00BF5B Ը(IGraphic param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_035E1F.a J
      // 003: ldc2_w 71086948115153
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 3028225031339178602
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/render/C_00BF5B.ư ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: aload 3
      // 018: ifnonnull 053
      // 01b: ifnonnull 03d
      // 01e: goto 02e
      // 021: ldc2_w 3028263807121598769
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: checkcast java/lang/Throwable
      // 02a: invokestatic org/rusherhack/client/impl/render/C_035E1F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02d: athrow
      // 02e: aconst_null
      // 02f: areturn
      // 030: ldc2_w 3028263807121598769
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/Throwable
      // 039: invokestatic org/rusherhack/client/impl/render/C_035E1F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03c: athrow
      // 03d: ldc2_w 3033182707253890266
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/impl/render/C_035E1F.Ƭ Ljava/util/Map;
      // 046: aload 4
      // 048: ldc2_w 3034474282849321928
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 053: checkcast org/rusherhack/client/impl/render/C_00BF5B
      // 056: dup
      // 057: astore 0
      // 058: aload 3
      // 059: ifnonnull 070
      // 05c: ifnull 071
      // 05f: goto 06f
      // 062: ldc2_w 3028263807121598769
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: checkcast java/lang/Throwable
      // 06b: invokestatic org/rusherhack/client/impl/render/C_035E1F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06e: athrow
      // 06f: aload 0
      // 070: areturn
      // 071: aload 4
      // 073: ldc2_w 3033845329071673159
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: checkcast org/rusherhack/client/api/render/graphic/IGraphic
      // 07c: invokestatic org/rusherhack/client/impl/render/C_035E1F.Ў (Lorg/rusherhack/client/api/render/graphic/IGraphic;)Lnet/minecraft/class_1011;
      // 07f: astore 0
      // 080: aload 0
      // 081: ifnonnull 0ac
      // 084: aconst_null
      // 085: astore 5
      // 087: aload 0
      // 088: aload 3
      // 089: ifnonnull 0a0
      // 08c: ifnull 0a9
      // 08f: goto 09f
      // 092: ldc2_w 3028263807121598769
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/Throwable
      // 09b: invokestatic org/rusherhack/client/impl/render/C_035E1F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: ldc2_w 3027194895151366553
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual net/minecraft/class_1011.close ()V
      // 0a9: aload 5
      // 0ab: areturn
      // 0ac: new org/rusherhack/client/impl/render/C_00BF5B
      // 0af: dup
      // 0b0: invokespecial org/rusherhack/client/impl/render/C_00BF5B.<init> ()V
      // 0b3: dup
      // 0b4: astore 5
      // 0b6: aload 0
      // 0b7: ldc2_w 3027376585221675994
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_1011
      // 0c0: invokevirtual org/rusherhack/client/C_A49CA6.ƪ (Lnet/minecraft/class_1011;)V
      // 0c3: ldc2_w 3033182707253890266
      // 0c6: lload 1
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getstatic org/rusherhack/client/impl/render/C_035E1F.Ƭ Ljava/util/Map;
      // 0cc: aload 4
      // 0ce: aload 5
      // 0d0: dup_x2
      // 0d1: ldc2_w 3028658568434422529
      // 0d4: lload 1
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0dc: pop
      // 0dd: astore 6
      // 0df: aload 0
      // 0e0: aload 3
      // 0e1: ifnonnull 0f8
      // 0e4: ifnull 101
      // 0e7: goto 0f7
      // 0ea: ldc2_w 3028263807121598769
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast java/lang/Throwable
      // 0f3: invokestatic org/rusherhack/client/impl/render/C_035E1F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: ldc2_w 3027194895151366553
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual net/minecraft/class_1011.close ()V
      // 101: aload 6
      // 103: areturn
      // 104: astore 5
      // 106: aload 0
      // 107: aload 3
      // 108: ifnonnull 11f
      // 10b: ifnull 140
      // 10e: goto 11e
      // 111: ldc2_w 3028263807121598769
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/Throwable
      // 11a: invokestatic org/rusherhack/client/impl/render/C_035E1F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11d: athrow
      // 11e: aload 0
      // 11f: ldc2_w 3027194895151366553
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual net/minecraft/class_1011.close ()V
      // 128: aload 5
      // 12a: aload 3
      // 12b: ifnull 142
      // 12e: astore 6
      // 130: aload 5
      // 132: aload 6
      // 134: ldc2_w 3027324327883622621
      // 137: lload 1
      // 138: pop2
      // 139: pop2
      // 13a: checkcast java/lang/Throwable
      // 13d: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 140: aload 5
      // 142: athrow
      // 143: astore 0
      // 144: ldc2_w 3034113640530204190
      // 147: lload 1
      // 148: pop2
      // 149: pop2
      // 14a: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 14d: sipush 3231
      // 150: ldc2_w 6635300796720671123
      // 153: lload 1
      // 154: lxor
      // 155: pop2
      // 156: pop
      // 157: ldc_w "Failed to cache graphic texture"
      // 15a: ldc2_w 3027076978646991222
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast java/lang/String
      // 163: bipush 5
      // 164: bipush 2
      // 165: ishr
      // 166: dup
      // 167: dup
      // 168: pop2
      // 169: anewarray 4
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: dup
      // 170: bipush 3
      // 171: bipush 2
      // 172: ishr
      // 173: bipush 1
      // 174: dup
      // 175: pop2
      // 176: aload 0
      // 177: aastore
      // 178: ldc2_w 3028456194766220233
      // 17b: lload 1
      // 17c: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_035E1F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aconst_null
      // 182: areturn
   }

   static {
      long var9 = a ^ 125751429822313L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "\u0016>ép\u0091$\u009fÆ\u0000#ÊP,1â\u000f£p¡3ÆyÒ\u0015÷á\u001fÂ\u008a\\FÆÕcöÜÊ+óT\fº\u001b»ìªO$(ìÉÔ»ÅB¸[|¦¤\u0088X\u001d¨ôI®Öâ\u00903VÙ>r#Þ(\u001b\u0092ÂÃ9T`\u007fù,$0R\u001fÈ|¯Âï\u008eÄÅ\u001b\u0082í\u0090Q\u001c/\u0087ìA=ó\u0097\u0085}\u00149tr}S\u0098^Î\u0099lx*\u0010ª\u0019M³Ð\u0015Ô\u00101";
      int var6 = "\u0016>ép\u0091$\u009fÆ\u0000#ÊP,1â\u000f£p¡3ÆyÒ\u0015÷á\u001fÂ\u008a\\FÆÕcöÜÊ+óT\fº\u001b»ìªO$(ìÉÔ»ÅB¸[|¦¤\u0088X\u001d¨ôI®Öâ\u00903VÙ>r#Þ(\u001b\u0092ÂÃ9T`\u007fù,$0R\u001fÈ|¯Âï\u008eÄÅ\u001b\u0082í\u0090Q\u001c/\u0087ìA=ó\u0097\u0085}\u00149tr}S\u0098^Î\u0099lx*\u0010ª\u0019M³Ð\u0015Ô\u00101"
         .length();
      char var3 = '0';
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var15 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var15;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new String[3];
            IdentityHashMap var12 = new IdentityHashMap();
            long var14 = -4630273827878814498L;
            Ƭ = Collections.synchronizedMap(var12);
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20248;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/render/C_035E1F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_035E1F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 12;
               case 1 -> 4;
               case 2 -> 29;
               case 3 -> 11;
               case 4 -> 25;
               case 5 -> 43;
               case 6 -> 52;
               case 7 -> 0;
               case 8 -> 40;
               case 9 -> 24;
               case 10 -> 55;
               case 11 -> 7;
               case 12 -> 23;
               case 13 -> 54;
               case 14 -> 5;
               case 15 -> 48;
               case 16 -> 22;
               case 17 -> 37;
               case 18 -> 6;
               case 19 -> 18;
               case 20 -> 59;
               case 21 -> 34;
               case 22 -> 30;
               case 23 -> 32;
               case 24 -> 51;
               case 25 -> 58;
               case 26 -> 57;
               case 27 -> 42;
               case 28 -> 53;
               case 29 -> 38;
               case 30 -> 17;
               case 31 -> 9;
               case 32 -> 60;
               case 33 -> 39;
               case 34 -> 14;
               case 35 -> 41;
               case 36 -> 46;
               case 37 -> 8;
               case 38 -> 45;
               case 39 -> 28;
               case 40 -> 19;
               case 41 -> 33;
               case 42 -> 62;
               case 43 -> 63;
               case 44 -> 56;
               case 45 -> 35;
               case 46 -> 26;
               case 47 -> 15;
               case 48 -> 2;
               case 49 -> 20;
               case 50 -> 36;
               case 51 -> 31;
               case 52 -> 1;
               case 53 -> 13;
               case 54 -> 21;
               case 55 -> 44;
               case 56 -> 27;
               case 57 -> 61;
               case 58 -> 50;
               case 59 -> 16;
               case 60 -> 3;
               case 61 -> 47;
               case 62 -> 49;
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

   private static void a() {
      e[0] = "Y>\u0018fEYE$\u001a:_MU'Q+[ES\"\u000bf^AF Q:RBR)\rfԔ";
      e[1] = "\u0013*!:\u0014\u0014\u0018%0un\u0010\u000b$ :X\u0014\u001c";
      e[2] = "lJ\u0014\fY\u000blJ\u0003PU\u0004v\u0001\u0003NU\u0011qpQ\u0012\u0005S";
      e[3] = "_#8b\fQZl\u0007mRMA\u0011:qGYX";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = ";GB6^U']@jDA7^\u000b{@I1[Q6MP=\u001bW}BD1G\u000b\u007f^A$]L{\u0002i\u0013GDhDI7";
      e[6] = "yQa[\u000f0eKc\u0007\u0015$uH(\u0016\u0011,sMr[\u001c5\u007f\rt\u0010\u0013!sQ(\u0012\u000f$fKo\u0016S\u0013s@r\u001a\u000f\u0002dBv\u001d\u0014&";
      e[7] = "[~(u\u0001[Gd*)\u001bOWga8\u001fGQb;u\u001aCD`a)\u0016@Pi=uȍ";
      e[8] = "\u0007T";
      e[9] = "t;\u0000JWUi.XB\u0014Uy?Xi\fRx?\u0004N\u001d}s;\u0011N";
      e[10] = int.class;
      f[10] = "java/lang/Integer";
      e[11] = "8vBs\u000eP7c\u001aGrw";
      e[12] = "\u0004Y\u0013=Q(\u000fV\u0002r,0\u001cQ\u000b;";
      e[13] = "2i\u0013{\b\"%n\u000b7A<4o\r?A!\"p\u0019{\u001d#\u007fp\u00170\u0018e\u0017j\u00114\u001b\u00188|\u001b";
      e[14] = float.class;
      f[14] = "java/lang/Float";
      e[15] = "w?^\u0018\n<k%\\D\u0010({&\u0017U\u0014 }#M\u0018\u0011$h!\u0017ξ";
      e[16] = "E\f\u0011\u001c{YX\u0019I/0VK\b\u0015\u0014;_g\u0004\t\t&";
      e[17] = "W\u00162)/\u0013J\u0003j\u001ad\u001cY\u00126!o\u0015u\u001e*<rVv\u0012=";
      e[18] = ".);n9\u001b2392#\u000f\"0r#'\u0007$5(n*\u001e(u.%%\n$)r'9\u000f135#e/#((2*\r5\u001c.!;\u0006(8";
      e[19] = "\u001boE\u0002%Y\u0010`TMFT\u0005f";
      e[20] = "\tOuHtT\u0014Z-n(T\u0013FjJ)\u0007'";
      e[21] = "aA0\u0012_9bOh\u0010\u00196yS#\u0007_\u0014cA4\u0000\u0014#";
      e[22] = "hQ";
      e[23] = "i\u0016\u0004'Dd~\u0011\u001ck\rzo\u0010\u001ac\rgy\u000f\u000e'Qe$*?Ngbi\f\u0004lMy";
      e[24] = "b\bK\u0000j\u0014\u007f\u001d\u0013\"+\u0018x\u0006S\u0004*\u0001";
      e[25] = "45vM \u0016#2n\u0001i\b23h\ti\u0015$,|M5\u0017y,r\u00060Q\u00013~\u0014\u0005\u0010/";
      e[26] = "$H";
      e[27] = "dfE\b%\u0012sa]Dl\fb`[Ll\u0011t\u007fO\b0\u0013)yIT1\u001eu'{p\u00057hhLC0";
      e[28] = "<0_ |q+7Gl5o:6Ad5r,)U ipq/S|h}-q~az|:-qaul:'F";
      e[29] = "+\u000e\u0007G\u0007) \u0001\u0016\bf'+\n\u0012R";
      e[30] = "(\u001cc\u0014av(\u001ctHmy2WtVml5&&\n=.b\u001a{[\u007fl\u0019H'\u000b>";
      e[31] = "@\u000f)H;\u0011C\u0001qJ}\u001eX\u001d:];,^\u000f1Mt\rN-7Hg\fO\u001a,";
      e[32] = "5@x,\u0016T)Zzp\f@9Y1a\u000bS?\u001c|m\tL;\\{,'N7_~l\u0000t.[sq";
      e[33] = "B\\&\bQC^F$TKWNEoELDH\u0000-IDQD@&\bjzBI";
      e[34] = "\u001c)!RT.i\t*]Ea\b\u0007!VA;|";
      e[35] = "\u0019}i<y\u001e\u0007uss\u001a\n\u0003";
      e[36] = "`\u001c\u001bZ''|\u0006\u0019\u0006=3l\u0005R\u00179;j\u0000\bZЊ";
      e[37] = "\u00034e}!n\u001f.g!;z\u000f-,0<i\thn<4|\u0005(e}\u001ft\u000b!g!";
      e[38] = "S%\u001e1z\u001aO?\u001cm`\u000e_<W|d\u0006Y9\r1ȓ";
      e[39] = "s:PRC\u001em2J\u001d.\u0004u7CP\u0019\u0002v5U";
      e[40] = "+\t\u0018u7\u0018x\r\u0007cZIx\f#]\u0010&*\u0013@t#\u001d\u007f\u0010\u0017vZ\u0019vI\u001fkaLu\u001e\u001d\u0012eE,\u0016\u0000)0F{\u0014y";
      e[41] = "=V;\u00019\u001e~\u0013:\u0017\u0006\\l\u0015\u0011\u000eigl\b%\u0010z'>\ns\u0016\u007f\u001ck\t$\u0014\u0006\u001c<\n$\u000ex]8R(p";
      e[42] = "jo\u000b{\u0012\u001d4lU'uF <^f\u0018-j7Tj\tF7mLyu\u001ddmV}ECg3\n\u001a";
      e[43] = ":\ry!y#!J|?A30\bF>pe-D:/8<?t%lx,m\b4$!>]";
      e[44] = "s\u0005\"^\u0018\u0004sS;Rv\u0016#\u0007,Qv\u0000y\u000f!\\\u0012T>U`";
      e[45] = "rzb$N)\"qg)p6\u001b(e)\u00002pu?1\u0013N+~`:\f%v$x)p";
      e[46] = "3e@0u\bcn\u001a*\u0010%\u0014[r\u0000V:\u0018Ca\bY=\u0018LjI{['s[5o\u001bh3";
      e[47] = "Kl@\u000f,T[mX\u0018]]J*`\t<]G* [>\u000bA/\u001b\u000e=\\CV";
      e[48] = ">\u0014\u0001!H7\"KJFаMa\n\u0000&Y|f\t\u000e+6t8L\u001f:\\*'\u001d\u000eF";
      e[49] = "\u0007$\u0004bE\b\u0017%\u001cu4\u0001\u0006b;hX\u0012\u000b\u001e[j\r\b\u0012%\u000eiZ\nk";
      e[50] = "\u0014[\u001e;\u000f\u0019\u0014\r\u00077a\u0014HT\u00034\u001dtL\u000e\b%\f\u0010\u0018IRd";
      e[51] = "k>p\u000e\u0011u\u007f<(^/sn.O\u0001L/a'tTOxc^p]\u0016p~e%^Ar\u0007a,\u0007Io<4/PK\u0016";
      e[52] = "X~e-40R\"12Jն 6e&64\u0011=&3r";
      e[53] = "j'\u000f\u0004~i9#\u0010\u0012\u0013<.3\u0007\u001f~\u0018.7\u0016\u0003r</^\u0003Yn7e \u0012\u0019\u007f,T";
      e[54] = "9F'\u0003T7d\u001c?\u0010(3d\\\u000e\u0002T1r )\nW\"yZ+MX1\tA&\u0003\u00121oC<L\u0016\\";
      e[55] = "&\u000eX\u000e|#6\u0012\r\u0015\u001a;$\f^\u0012`A)UU@'+)\u0005Q\u0005\u001a,s\u0017RNd=3\u0006I\u007fz<&P\\\u0011b,q\t2D'\"'\u0014L\u0005#z+j";
      e[56] = "=#^2Lq!|\u0015Uժ\u000be\u007f^$\r2&:_222;{@)Xl$*QU";
      e[57] = "G\rd6e`[R/Qƿ\u001aD\u0017*-#e_P/3";
      e[58] = "LW)\u000fr\t\\V1\u0018\u0003\bX\u0000/%e\u0017]\u0011\u0012\u0018y\u0002I\bI^3\rOPy\u001a\u007fVRm";
      e[59] = "\u007f\u000f\u000e{\u0013@;CUf.\n(V\u0000]J\u0014\u000fN\u0010yUp$]\u001c.C\u0016&GS*.";
      e[60] = "}$5!s|-/o;\u0016QZ\u001a\u0007\u0003JHP\b\u001d\u000f]UQ\u0017\n\u001fR\u0012|v.!hnh6aa";
      e[61] = "?\u0016\f8\u0001Hc\u0017\r78\u001c9\u0005\fQ\u0002H<\u0003]aF\u0004g\u001e`a\u0006D?\u000bP?\u0005\u001acl\u0003hXC9W\n<Q\u001c^\u0003\u0004;I\u001e<\u0013\u0018nRx";
      e[62] = "H/a\\\u0011\t\u0018$;Ft9k\u0004Yh#<~\u001aCf90z\u001d^ht\u0004\u0013yt\u0015\b\u0015[ f";
      e[63] = "Pqy1$BA1h*\u0015GP7^<sPP1e7z|\\-xQ~\u0001C2z-jA\fr\u00042$\u0005M{x#l\\_K?lvRC5~h.^=";
      e[64] = "\u001d7^;s3M1\fr\u000bǯ `Ww:1\u001cmL*sW";
      e[65] = "H5\u001dj\"\u001a\\7E:\u001c\u0003C(D6\u001c\u0010\u001f1S7xDXk\u0012Z#\u001a\u001d3[av\u0019J1\"";
      e[66] = "~Qop\u00073nM:ka*pGh\u0001P?cZklPizV\u0005";
      e[67] = "vN65\u0000ej\u0011}R\u0017\u001f+\u001465\u001f\"t]$8~&+\\ 3CybN-R";
      e[68] = "9@A\ri\u0000g_\u0010\u001c\u0015\u000fm^\u001a\u0005y=>\u001bK^,j?AC\u0004lQjB\u0014\u0006\u0015Uc\u001b\u001c\u001b.\u0000`L\u001eb*\t9D\u0003Y\u007f\nnFzY(\tn\\\u0004\u0018,Qb\"";
      e[69] = "\u0003\u0004!\u0010\u0005Y\u0015\u0000,\u001fkZ\u001fC+\u001ak\u0007\u0003Z<\u001c\u0000ZYB/`\f\b^A\"Z[P\u0014IL[VT\u000bG2\u001aR\f\u00079";
      e[70] = "lG&`Zxw\u0000#~b\u007fvB\u0019\u007fS>{\u000een\u001bgi>z-[w;Bke\u0002e\u000b](%\u00127wL`|\u0000\u0007";
      e[71] = "p,\u0019\u0006mT.3H\u0017\u0011[$2B\u000e}iuu\u001aX\u0011\u0004y,MT!@5wPi(\\r!^\u0003vC#0\"";
      e[72] = "q97*\u0013ip~w5-7tmj7ze$11[I`,q0kH'ln";
      e[73] = "\n\u0001\u0007ExHNM\\XE\u0013TV\u001eGEC\rR\u000bT;\u0002\t\n\u0007*";
      e[74] = "\u001b8N8%1\u0012lGgBa\u0002lG\u007f/F\u0015oG~&vxb\u0017cymCkCj&\n";
      e[75] = "u!*UL/r\"$X#y61<tEf3 \u0001IYs'9Z\u000f\u0013|!ajK_'<\\";
      e[76] = "DYwnNqD_ver@|mL>rpY\\e~\br\u001eSv";
      e[77] = "-/}]z\u0015<olFK\u0007!nxZ0\u0006@.=^%\u0015>o9\u0006)k";
      e[78] = "\u0017\u0000\n\u0006V!\u0015UJ\u001cm<\u001cW[\u0007\u0017 \u000bPB\n\u0001\u0002\u0004I0\u0000\u0014x\u0011\tO\u001bS}\u000f1W\u001eR;UNLYW%m";
      e[79] = ")ZD|\u0001\u001fj\u001fEj>]x\u0019nsQyt\tIm>\u0019v\\St\u0005Lu\u000bQ\r\u0005\u001bv\u000bKsD\u001f.\u00075";
      e[80] = "N+,A\u0012RV1e[(\u000e+g2DX^@:h\\K\"\u001b17WTIFk/D(";
      e[81] = "vQ\nI\u00109bSR\u0019.?sA5\u0010\u0015>k\\QDRd*1\\BJ+wU\b\u0005\u0010j\u001aX\u000e\u001d_7~\fIG\u001eZ";
      e[82] = "<\u0001F\u00100\u001eb\u001e\u0017\u0001L\u001fa\u0004\u0006\u0012LO8\u0000\u0013\u00012\u000e<X\u001f\u007f";
      e[83] = "\tms\u0005\n Yf)\u001fo\u0010*FK18\u0007%^W5+\u000f*YA;)N\u00003/\f_2\u0011{v\u001e";
      e[84] = "5\u0019\u001dc%1<\u0002S9WǢL[\u000f?8<&\u0005\u0010n)@w_\u000ej)>6[VfW";
      e[85] = "hk^\"J\u001c7\"L/+H=>t8SY+?T>FMQk\u00164L@l4_&A!joL+U_+k\u0014'+";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(2056739854622167L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(2056739854622167L, 0L);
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
               var23 = b(2056739854622167L, 0L);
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
         if (var8 != 170 && var8 != 's' && var8 != 204 && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_035E1F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
