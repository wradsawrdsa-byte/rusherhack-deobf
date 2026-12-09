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
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.local.LocalAccess;

public abstract class C_D4F9A0 extends C_95FCAA {
   private static final long b = C_D10D50.a(-8765378950469885126L, -6702184237005453141L, MethodHandles.lookup().lookupClass()).a(160735644236600L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] l = new Object[70];
   private static final String[] m = new String[70];

   public abstract List<class_1799> ի();

   @Override
   public void դ(class_332 param1, Matrix3x2fStack param2, double param3, double param5, double param7, double param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D4F9A0.b J
      // 003: ldc2_w 6215701901550
      // 006: lxor
      // 007: lstore 11
      // 009: aload 0
      // 00a: astore 20
      // 00c: ldc2_w 331933354401053987
      // 00f: lload 11
      // 011: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: dload 7
      // 018: dload 3
      // 019: dsub
      // 01a: dstore 7
      // 01c: istore 13
      // 01e: dload 9
      // 020: dload 5
      // 022: dsub
      // 023: dstore 9
      // 025: aload 2
      // 026: ldc2_w 326509450811902244
      // 029: lload 11
      // 02b: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 2
      // 031: dload 3
      // 032: d2f
      // 033: dload 5
      // 035: d2f
      // 036: ldc2_w 331174933611201254
      // 039: lload 11
      // 03b: invokedynamic E (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 2
      // 041: aload 20
      // 043: ldc2_w 326388412760359585
      // 046: lload 11
      // 048: invokedynamic E (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 20
      // 04f: ldc2_w 326388412760359585
      // 052: lload 11
      // 054: invokedynamic E (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w 331056474265432111
      // 05c: lload 11
      // 05e: invokedynamic E (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: pop
      // 064: pop2
      // 065: ldc2_w 326264488309957440
      // 068: lload 11
      // 06a: invokedynamic Ú (JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifnull 0e6
      // 072: aload 1
      // 073: aload 20
      // 075: ldc2_w 333061137389516763
      // 078: lload 11
      // 07a: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: istore 14
      // 081: ldc2_w 331827208351328273
      // 084: lload 11
      // 086: invokedynamic Ú (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w 326264488309957440
      // 08e: lload 11
      // 090: invokedynamic Ú (JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: bipush 3
      // 096: bipush 4
      // 097: iand
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: bipush 2
      // 09c: bipush 5
      // 09d: iand
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: fconst_0
      // 0a2: dup
      // 0a3: bipush 1
      // 0a4: dup
      // 0a5: pop2
      // 0a6: sipush 20584
      // 0a9: ldc2_w 2896145189686681303
      // 0ac: lload 11
      // 0ae: lxor
      // 0af: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: bipush 1
      // 0b5: dup
      // 0b6: pop2
      // 0b7: sipush 8012
      // 0ba: ldc2_w 2672234151966331386
      // 0bd: lload 11
      // 0bf: lxor
      // 0c0: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: dup_x1
      // 0c6: bipush 1
      // 0c7: dup
      // 0c8: pop2
      // 0c9: sipush 13695
      // 0cc: ldc2_w 4539226199716101066
      // 0cf: lload 11
      // 0d1: lxor
      // 0d2: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: bipush 1
      // 0d8: dup
      // 0d9: pop2
      // 0da: iload 14
      // 0dc: ldc2_w 325990402769709909
      // 0df: lload 11
      // 0e1: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: aconst_null
      // 0e7: astore 14
      // 0e9: aload 20
      // 0eb: ldc2_w 328942626066123448
      // 0ee: lload 11
      // 0f0: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: astore 15
      // 0f7: bipush 2
      // 0f8: bipush 5
      // 0f9: iand
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: dup
      // 0fe: istore 16
      // 100: aload 15
      // 102: ldc2_w 332718004685491223
      // 105: lload 11
      // 107: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: if_icmpge 604
      // 10f: iload 16
      // 111: sipush 10644
      // 114: ldc2_w 8586277439638333222
      // 117: lload 11
      // 119: lxor
      // 11a: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: bipush 1
      // 120: dup
      // 121: pop2
      // 122: idiv
      // 123: istore 17
      // 125: iload 16
      // 127: sipush 3947
      // 12a: ldc2_w 3042749669866029526
      // 12d: lload 11
      // 12f: lxor
      // 130: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: irem
      // 139: sipush 15850
      // 13c: ldc2_w 1019288920392594262
      // 13f: lload 11
      // 141: lxor
      // 142: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: bipush 1
      // 148: dup
      // 149: pop2
      // 14a: imul
      // 14b: sipush 7241
      // 14e: ldc2_w 8507620699522257661
      // 151: lload 11
      // 153: lxor
      // 154: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: bipush 1
      // 15a: dup
      // 15b: pop2
      // 15c: iadd
      // 15d: istore 18
      // 15f: iload 17
      // 161: sipush 20530
      // 164: ldc2_w 1327107063706689161
      // 167: lload 11
      // 169: lxor
      // 16a: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: bipush 1
      // 170: dup
      // 171: pop2
      // 172: imul
      // 173: sipush 9198
      // 176: ldc2_w 1504669755097476441
      // 179: lload 11
      // 17b: lxor
      // 17c: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: bipush 1
      // 182: dup
      // 183: pop2
      // 184: iadd
      // 185: istore 17
      // 187: dload 7
      // 189: d2i
      // 18a: iload 13
      // 18c: ifeq 642
      // 18f: iload 18
      // 191: bipush 4
      // 192: bipush 5
      // 193: ixor
      // 194: dup
      // 195: dup
      // 196: pop2
      // 197: isub
      // 198: iload 13
      // 19a: ifeq 278
      // 19d: goto 1ab
      // 1a0: ldc2_w 331772741830132044
      // 1a3: lload 11
      // 1a5: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: if_icmplt 276
      // 1ae: goto 1bc
      // 1b1: ldc2_w 331772741830132044
      // 1b4: lload 11
      // 1b6: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: dload 7
      // 1be: d2i
      // 1bf: iload 18
      // 1c1: sipush 16192
      // 1c4: ldc2_w 3971061638184137203
      // 1c7: lload 11
      // 1c9: lxor
      // 1ca: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: bipush 1
      // 1d0: dup
      // 1d1: pop2
      // 1d2: iadd
      // 1d3: iload 13
      // 1d5: ifeq 278
      // 1d8: goto 1e6
      // 1db: ldc2_w 331772741830132044
      // 1de: lload 11
      // 1e0: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: if_icmpgt 276
      // 1e9: goto 1f7
      // 1ec: ldc2_w 331772741830132044
      // 1ef: lload 11
      // 1f1: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: dload 9
      // 1f9: d2i
      // 1fa: iload 17
      // 1fc: bipush 4
      // 1fd: bipush 5
      // 1fe: ixor
      // 1ff: dup
      // 200: dup
      // 201: pop2
      // 202: isub
      // 203: iload 13
      // 205: ifeq 278
      // 208: goto 216
      // 20b: ldc2_w 331772741830132044
      // 20e: lload 11
      // 210: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: athrow
      // 216: if_icmplt 276
      // 219: goto 227
      // 21c: ldc2_w 331772741830132044
      // 21f: lload 11
      // 221: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: dload 9
      // 229: d2i
      // 22a: iload 17
      // 22c: sipush 23550
      // 22f: ldc2_w 8748172621712299334
      // 232: lload 11
      // 234: lxor
      // 235: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: bipush 1
      // 23b: dup
      // 23c: pop2
      // 23d: iadd
      // 23e: iload 13
      // 240: ifeq 278
      // 243: goto 251
      // 246: ldc2_w 331772741830132044
      // 249: lload 11
      // 24b: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: if_icmpgt 276
      // 254: goto 262
      // 257: ldc2_w 331772741830132044
      // 25a: lload 11
      // 25c: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: bipush 2
      // 263: bipush 3
      // 264: ixor
      // 265: dup
      // 266: dup
      // 267: pop2
      // 268: goto 27a
      // 26b: ldc2_w 331772741830132044
      // 26e: lload 11
      // 270: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: athrow
      // 276: bipush 0
      // 277: bipush 1
      // 278: dup
      // 279: pop2
      // 27a: istore 19
      // 27c: aload 15
      // 27e: iload 16
      // 280: ldc2_w 331396157687733139
      // 283: lload 11
      // 285: invokedynamic E (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: checkcast net/minecraft/class_1799
      // 28d: astore 0
      // 28e: iload 19
      // 290: iload 13
      // 292: ifeq 325
      // 295: ifeq 2f8
      // 298: goto 2a6
      // 29b: ldc2_w 331772741830132044
      // 29e: lload 11
      // 2a0: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: athrow
      // 2a6: aload 0
      // 2a7: astore 14
      // 2a9: aload 1
      // 2aa: ldc2_w 331827208351328273
      // 2ad: lload 11
      // 2af: invokedynamic Ú (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w 332085400186279421
      // 2b7: lload 11
      // 2b9: invokedynamic Ú (JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: iload 18
      // 2c0: bipush 4
      // 2c1: bipush 1
      // 2c2: dup
      // 2c3: pop2
      // 2c4: isub
      // 2c5: iload 17
      // 2c7: bipush 4
      // 2c8: bipush 1
      // 2c9: dup
      // 2ca: pop2
      // 2cb: isub
      // 2cc: sipush 918
      // 2cf: ldc2_w 8195557772087217448
      // 2d2: lload 11
      // 2d4: lxor
      // 2d5: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: bipush 1
      // 2db: dup
      // 2dc: pop2
      // 2dd: sipush 23427
      // 2e0: ldc2_w 7041212271154402618
      // 2e3: lload 11
      // 2e5: lxor
      // 2e6: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: bipush 1
      // 2ec: dup
      // 2ed: pop2
      // 2ee: ldc2_w 332645240140468478
      // 2f1: lload 11
      // 2f3: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: aload 20
      // 2fa: ldc2_w 333207947529807612
      // 2fd: lload 11
      // 2ff: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: ldc2_w 332557288790348218
      // 307: lload 11
      // 309: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: ldc2_w 333160697239881805
      // 311: lload 11
      // 313: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: checkcast java/lang/Boolean
      // 31b: ldc2_w 332444985948498059
      // 31e: lload 11
      // 320: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: iload 13
      // 327: ifeq 39f
      // 32a: ifeq 394
      // 32d: goto 33b
      // 330: ldc2_w 331772741830132044
      // 333: lload 11
      // 335: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: athrow
      // 33b: aload 0
      // 33c: ldc2_w 332621296501984590
      // 33f: lload 11
      // 341: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: iload 13
      // 348: ifeq 39f
      // 34b: goto 359
      // 34e: ldc2_w 331772741830132044
      // 351: lload 11
      // 353: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: athrow
      // 359: ifne 394
      // 35c: goto 36a
      // 35f: ldc2_w 331772741830132044
      // 362: lload 11
      // 364: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: athrow
      // 36a: aload 0
      // 36b: sipush 5493
      // 36e: ldc2_w 957591766115933135
      // 371: lload 11
      // 373: lxor
      // 374: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D4F9A0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: bipush 1
      // 37a: dup
      // 37b: pop2
      // 37c: ldc2_w 326331071913497963
      // 37f: lload 11
      // 381: invokedynamic E (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: goto 394
      // 389: ldc2_w 331772741830132044
      // 38c: lload 11
      // 38e: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: athrow
      // 394: aload 0
      // 395: ldc2_w 331442242660418856
      // 398: lload 11
      // 39a: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: iload 13
      // 3a1: ifeq 403
      // 3a4: ifeq 3c8
      // 3a7: goto 3b5
      // 3aa: ldc2_w 331772741830132044
      // 3ad: lload 11
      // 3af: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: athrow
      // 3b5: iload 13
      // 3b7: ifne 5fc
      // 3ba: goto 3c8
      // 3bd: ldc2_w 331772741830132044
      // 3c0: lload 11
      // 3c2: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: athrow
      // 3c8: aload 20
      // 3ca: ldc2_w 333207947529807612
      // 3cd: lload 11
      // 3cf: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: ldc2_w 332170910420268759
      // 3d7: lload 11
      // 3d9: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: ldc2_w 333160697239881805
      // 3e1: lload 11
      // 3e3: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: checkcast java/lang/Boolean
      // 3eb: ldc2_w 332444985948498059
      // 3ee: lload 11
      // 3f0: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: goto 403
      // 3f8: ldc2_w 331772741830132044
      // 3fb: lload 11
      // 3fd: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: athrow
      // 403: iload 13
      // 405: ifeq 52f
      // 408: ifeq 4bf
      // 40b: goto 419
      // 40e: ldc2_w 331772741830132044
      // 411: lload 11
      // 413: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: athrow
      // 419: aload 20
      // 41b: ldc2_w 333207947529807612
      // 41e: lload 11
      // 420: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: ldc2_w 332831396259236816
      // 428: lload 11
      // 42a: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: ldc2_w 333160697239881805
      // 432: lload 11
      // 434: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: checkcast java/lang/Boolean
      // 43c: ldc2_w 332444985948498059
      // 43f: lload 11
      // 441: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: iload 13
      // 448: ifeq 52f
      // 44b: goto 459
      // 44e: ldc2_w 331772741830132044
      // 451: lload 11
      // 453: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: athrow
      // 459: ifeq 4bf
      // 45c: goto 46a
      // 45f: ldc2_w 331772741830132044
      // 462: lload 11
      // 464: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: athrow
      // 46a: aload 20
      // 46c: ldc2_w 333207947529807612
      // 46f: lload 11
      // 471: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: aload 1
      // 477: aload 0
      // 478: iload 18
      // 47a: i2d
      // 47b: iload 17
      // 47d: i2d
      // 47e: ldc2_w 332849185782234570
      // 481: lload 11
      // 483: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: iload 13
      // 48a: ifeq 52f
      // 48d: goto 49b
      // 490: ldc2_w 331772741830132044
      // 493: lload 11
      // 495: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49a: athrow
      // 49b: ifeq 4bf
      // 49e: goto 4ac
      // 4a1: ldc2_w 331772741830132044
      // 4a4: lload 11
      // 4a6: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ab: athrow
      // 4ac: iload 13
      // 4ae: ifne 5fc
      // 4b1: goto 4bf
      // 4b4: ldc2_w 331772741830132044
      // 4b7: lload 11
      // 4b9: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: athrow
      // 4bf: aload 1
      // 4c0: dup
      // 4c1: aload 0
      // 4c2: iload 18
      // 4c4: iload 17
      // 4c6: ldc2_w 331598127508397875
      // 4c9: lload 11
      // 4cb: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d0: ldc2_w 326057355512086858
      // 4d3: lload 11
      // 4d5: invokedynamic Ú (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4da: ldc2_w 332241904451648133
      // 4dd: lload 11
      // 4df: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: aload 0
      // 4e5: iload 18
      // 4e7: iload 17
      // 4e9: aconst_null
      // 4ea: ldc2_w 332322631468438335
      // 4ed: lload 11
      // 4ef: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f4: aload 20
      // 4f6: ldc2_w 333207947529807612
      // 4f9: lload 11
      // 4fb: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 500: ldc2_w 329025231949268248
      // 503: lload 11
      // 505: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: ldc2_w 333160697239881805
      // 50d: lload 11
      // 50f: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: checkcast java/lang/Boolean
      // 517: ldc2_w 332444985948498059
      // 51a: lload 11
      // 51c: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 521: goto 52f
      // 524: ldc2_w 331772741830132044
      // 527: lload 11
      // 529: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52e: athrow
      // 52f: iload 13
      // 531: ifeq 601
      // 534: ifeq 5fc
      // 537: goto 545
      // 53a: ldc2_w 331772741830132044
      // 53d: lload 11
      // 53f: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 544: athrow
      // 545: aload 20
      // 547: ldc2_w 333207947529807612
      // 54a: lload 11
      // 54c: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: ldc2_w 331089559307374372
      // 554: lload 11
      // 556: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55b: ldc2_w 333160697239881805
      // 55e: lload 11
      // 560: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 565: checkcast java/lang/Boolean
      // 568: ldc2_w 332444985948498059
      // 56b: lload 11
      // 56d: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 572: iload 13
      // 574: ifeq 601
      // 577: goto 585
      // 57a: ldc2_w 331772741830132044
      // 57d: lload 11
      // 57f: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: athrow
      // 585: ifeq 5fc
      // 588: goto 596
      // 58b: ldc2_w 331772741830132044
      // 58e: lload 11
      // 590: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 595: athrow
      // 596: aload 0
      // 597: ldc2_w 332398280423261112
      // 59a: lload 11
      // 59c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a1: ldc2_w 331526810066350451
      // 5a4: lload 11
      // 5a6: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: instanceof net/minecraft/class_2480
      // 5ae: iload 13
      // 5b0: ifeq 601
      // 5b3: goto 5c1
      // 5b6: ldc2_w 331772741830132044
      // 5b9: lload 11
      // 5bb: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c0: athrow
      // 5c1: ifeq 5fc
      // 5c4: goto 5d2
      // 5c7: ldc2_w 331772741830132044
      // 5ca: lload 11
      // 5cc: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: athrow
      // 5d2: aload 20
      // 5d4: ldc2_w 333207947529807612
      // 5d7: lload 11
      // 5d9: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5de: aload 0
      // 5df: aload 1
      // 5e0: iload 18
      // 5e2: iload 17
      // 5e4: ldc2_w 331264746367972989
      // 5e7: lload 11
      // 5e9: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: goto 5fc
      // 5f1: ldc2_w 331772741830132044
      // 5f4: lload 11
      // 5f6: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: athrow
      // 5fc: iinc 16 1
      // 5ff: iload 16
      // 601: goto 100
      // 604: aload 2
      // 605: ldc2_w 332999276514419503
      // 608: lload 11
      // 60a: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: pop
      // 610: iload 13
      // 612: ifeq 74f
      // 615: aload 14
      // 617: ifnull 738
      // 61a: goto 628
      // 61d: ldc2_w 331772741830132044
      // 620: lload 11
      // 622: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: athrow
      // 628: aload 14
      // 62a: ldc2_w 331442242660418856
      // 62d: lload 11
      // 62f: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: goto 642
      // 637: ldc2_w 331772741830132044
      // 63a: lload 11
      // 63c: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 641: athrow
      // 642: iload 13
      // 644: ifeq 68f
      // 647: ifne 738
      // 64a: goto 658
      // 64d: ldc2_w 331772741830132044
      // 650: lload 11
      // 652: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: athrow
      // 658: aload 20
      // 65a: ldc2_w 333207947529807612
      // 65d: lload 11
      // 65f: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 664: iload 13
      // 666: ifeq 744
      // 669: goto 677
      // 66c: ldc2_w 331772741830132044
      // 66f: lload 11
      // 671: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 676: athrow
      // 677: ldc2_w 331927150780474247
      // 67a: lload 11
      // 67c: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 681: goto 68f
      // 684: ldc2_w 331772741830132044
      // 687: lload 11
      // 689: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: athrow
      // 68f: ifne 738
      // 692: aload 2
      // 693: aload 20
      // 695: dup
      // 696: ldc2_w 333207947529807612
      // 699: lload 11
      // 69b: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: bipush 3
      // 6a1: bipush 1
      // 6a2: ishr
      // 6a3: dup
      // 6a4: dup
      // 6a5: pop2
      // 6a6: ldc2_w 331927150780474247
      // 6a9: lload 11
      // 6ab: invokedynamic ù (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b0: ldc2_w 333207947529807612
      // 6b3: lload 11
      // 6b5: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ba: aload 14
      // 6bc: ldc2_w 332965741035148346
      // 6bf: lload 11
      // 6c1: invokedynamic ù (Ljava/lang/Object;Lnet/minecraft/class_1799;JJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c6: ldc2_w 326509450811902244
      // 6c9: lload 11
      // 6cb: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d0: aload 2
      // 6d1: fconst_0
      // 6d2: dup
      // 6d3: ldc2_w 331174933611201254
      // 6d6: lload 11
      // 6d8: invokedynamic E (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dd: aload 2
      // 6de: aload 20
      // 6e0: ldc2_w 333207947529807612
      // 6e3: lload 11
      // 6e5: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ea: aload 1
      // 6eb: aload 14
      // 6ed: dload 3
      // 6ee: dload 7
      // 6f0: dadd
      // 6f1: d2i
      // 6f2: dload 5
      // 6f4: dload 9
      // 6f6: dadd
      // 6f7: d2i
      // 6f8: ldc2_w 331300659602264926
      // 6fb: lload 11
      // 6fd: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 702: ldc2_w 332999276514419503
      // 705: lload 11
      // 707: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70c: aload 20
      // 70e: ldc2_w 333207947529807612
      // 711: lload 11
      // 713: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 718: bipush 3
      // 719: bipush 3
      // 71a: ixor
      // 71b: bipush 1
      // 71c: dup
      // 71d: pop2
      // 71e: ldc2_w 331927150780474247
      // 721: lload 11
      // 723: invokedynamic ù (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 728: pop
      // 729: pop2
      // 72a: goto 738
      // 72d: ldc2_w 331772741830132044
      // 730: lload 11
      // 732: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 737: athrow
      // 738: aload 20
      // 73a: ldc2_w 333207947529807612
      // 73d: lload 11
      // 73f: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 744: aconst_null
      // 745: ldc2_w 332965741035148346
      // 748: lload 11
      // 74a: invokedynamic ù (Ljava/lang/Object;Lnet/minecraft/class_1799;JJ)V bsm=org/rusherhack/client/impl/C_D4F9A0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: return
   }

   public int method_32661(class_327 var1) {
      long var2 = b ^ 71035508755445L;
      long var10002 = 4583773490692405690L;
      int var10000 = (int)(66.0F * this.ѯ());
      int var10003 = 4 ^ 5;
      return var10000 + (4 ^ 5);
   }

   public int method_32664(class_327 var1) {
      long var2 = b ^ 51954732780744L;
      long var10002 = 8692433744569761415L;
      return (int)(176.0F * this.ѯ());
   }

   public int ª() {
      long var1 = b ^ 109787440374659L;
      long var10000 = 6338488240260681289L;
      long var10001 = 6338566185368251769L;
      return Color.WHITE.getRGB();
   }

   public C_D4F9A0(Predicate<class_1799> var1, Predicate var2) {
      super(var2);
      this.ӄ = var1;
   }

   static {
      b();
      long var0 = b ^ 23202616037684L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[14];
      int var5 = 0;
      String var6 = "Õ\u001a¾nüjÐÎÁ5m\u00ad×éOmF±R\u0083i\np)\u0082ccÔÎ\u0004~?í\u0086ê»i\u001c\u0093\u0091Í\u0096x\u0015CÈBmj\u008b&¢5\u0019\t\u0000\u0016\u001bnïÁ\u009fÞÌ\u0013³\u001dR×2î\n±ÚV\u0096\u009c\u0087ê]M\u0088óE\u0016È5\u0093\u0014ªb\u009amçº/";
      int var7 = "Õ\u001a¾nüjÐÎÁ5m\u00ad×éOmF±R\u0083i\np)\u0082ccÔÎ\u0004~?í\u0086ê»i\u001c\u0093\u0091Í\u0096x\u0015CÈBmj\u008b&¢5\u0019\t\u0000\u0016\u001bnïÁ\u009fÞÌ\u0013³\u001dR×2î\n±ÚV\u0096\u009c\u0087ê]M\u0088óE\u0016È5\u0093\u0014ªb\u009amçº/"
         .length();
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
                     d = var8;
                     e = new Integer[14];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "B¡|?\u0094\u00813\u0099\u00adý\u009d\u009fÍ\u0004\u0082\"";
                  var7 = "B¡|?\u0094\u00813\u0099\u00adý\u009d\u009fÍ\u0004\u0082\"".length();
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

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18985;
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
         long var5 = d[var3];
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D4F9A0", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D4F9A0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 59;
               case 2 -> 15;
               case 3 -> 55;
               case 4 -> 4;
               case 5 -> 5;
               case 6 -> 25;
               case 7 -> 57;
               case 8 -> 8;
               case 9 -> 13;
               case 10 -> 7;
               case 11 -> 58;
               case 12 -> 2;
               case 13 -> 22;
               case 14 -> 31;
               case 15 -> 1;
               case 16 -> 43;
               case 17 -> 40;
               case 18 -> 56;
               case 19 -> 49;
               case 20 -> 39;
               case 21 -> 54;
               case 22 -> 27;
               case 23 -> 28;
               case 24 -> 53;
               case 25 -> 29;
               case 26 -> 14;
               case 27 -> 16;
               case 28 -> 19;
               case 29 -> 37;
               case 30 -> 0;
               case 31 -> 34;
               case 32 -> 61;
               case 33 -> 9;
               case 34 -> 33;
               case 35 -> 23;
               case 36 -> 10;
               case 37 -> 46;
               case 38 -> 62;
               case 39 -> 51;
               case 40 -> 42;
               case 41 -> 48;
               case 42 -> 38;
               case 43 -> 17;
               case 44 -> 3;
               case 45 -> 6;
               case 46 -> 24;
               case 47 -> 30;
               case 48 -> 47;
               case 49 -> 50;
               case 50 -> 18;
               case 51 -> 36;
               case 52 -> 60;
               case 53 -> 21;
               case 54 -> 26;
               case 55 -> 44;
               case 56 -> 52;
               case 57 -> 41;
               case 58 -> 32;
               case 59 -> 12;
               case 60 -> 35;
               case 61 -> 63;
               case 62 -> 11;
               default -> 45;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      l[0] = "_\u0015\u0007)u6C\u000f\u0005uo\"S\fNdk*U\t\u0014)n.@\u000bNͻ";
      l[1] = float.class;
      m[1] = "java/lang/Float";
      l[2] = "rUh\u0010X\u0006o@02\u0019\u000bwF";
      l[3] = int.class;
      m[3] = "java/lang/Integer";
      l[4] = "\u0017*\u0017P\u0014N\u000b0\u0015\f\u000eZ\u001b3^\u001d\nR\u001d6\u0004P\u000fV\b4^ғ";
      l[5] = "RdJ\u001b\u0000\rN~HG\u001a\u0019^}\u0003V\u001d\nX8^P\u0006\fTxJ\u001b0\u0017RzHT\u001c+XbY\\\u001c\u001f";
      l[6] = "C\u000e\u0018i\u0006{_\u0014\u001a5\u001coO\u0017Q$\u0018gI\u0012\u000bi\u001dc\\\u0010Qư";
      l[7] = "\u001f\u001aWw]q\u0001\u0012M8?m\u0006\u000f";
      l[8] = "@h8/X0BvqLS+]s'2JmII+`Q4";
      l[9] = "\\W<\u00041z@M>X+nPNuI,}V\u000b(O7{ZK<\u0004\u0010jGQ2D$";
      l[10] = "I< 8T&B31w5(I85-";
      l[11] = "R\u0018KcW\u0011R\u0018\\?[\u001eHS\\![\u000bO\"\u000ez\u0003A";
      l[12] = "Dn\u001f`~HDn\b<rG^%\b\"rRYTX}!";
      l[13] = double.class;
      m[13] = "java/lang/Double";
      l[14] = boolean.class;
      m[14] = "java/lang/Boolean";
      l[15] = "\u0011\u000b3Nw0\u001a\u0004\"\u0001\u001b3\u0014\u0006 N7";
      l[16] = "!+qk\"I(%r\"aD.%f |Bl4u5*J+*yk\u001dC, y7\u001fO2!p,!C";
      l[17] = "\f\u0016N@:\u001d\f\u0016Y\u001c6\u0012\u0016]Y\u00026\u0007\u0011,\bWaD";
      l[18] = void.class;
      m[18] = "java/lang/Void";
      l[19] = "\f2\u000e}PC\f2\u0019!\\L\u0016y\u0019?\\Y\u0011\bIb\r";
      l[20] = "\tcoE\u001c\u007f\tcx\u0019\u0010p\u0013(x\u0007\u0010e\u0014Y(YF";
      l[21] = "0-VHP\u00100-A\u0014\\\u001f*fA\n\\\n-\u0017\u0013Q\u0004K";
      l[22] = "\u0012m\u001b[vm\u0019b\n\u0014\u000bu\ne\u0003]";
      l[23] = "o\b\u0013\u001f%vo\b\u0004C)yuC\u0004])lr2S\u0007}";
      l[24] = "O\t`\u007f\u0019AO\tw#\u0015NUBw=\u0015[R3%aC\u0011\u0018";
      l[25] = "K9\u0011Pd4K9\u0006\fh;Qr\u0006\u0012h.V\u0003TK8";
      l[26] = "9_\u000b\u0011\u000eH9_\u001cM\u0002G#\u0014\u001cS\u0002R$eM\rW\u0019";
      l[27] = "\u001fA4T3k\u001d_}78p\u0002Z+I!6\u0016";
      l[28] = "(\u0017W\u0013&x4\rUO<l$\u000e\u001e^8d\"\u000bD\u0013=`7\t\u001eɞ";
      l[29] = "\u0006S\u0001*%Z\u001aI\u0003v?N\nJHg;F\fO\u0012*6_\u0000\u000f!h8M\bM\u0015";
      l[30] = "U.\t\u001c;RW>\u0006@Q\u0095og\u001b\u0016j\u0002\u0015\"\u0007O<";
      l[31] = "\u001dNc[}DH\u001aj\u0014\u0018Ո!B!JeR\u0011\u001c}Jh+";
      l[32] = "js[$:Z?'Rk_\u0097VxO0\"\u00054!B1c5";
      l[33] = "\flQH\u0012{Xo\u001aC,}U-fNP\u007fS%#\u0019\u0015w]k]M\u0016<VU";
      l[34] = "'V/6V\u0005r\u0002&y3Ҧ\u001b]%$\t\u0000$_5+U";
      l[35] = "I>\nr.z\nd\u0000|Uy\u001a'd~1k\u001a[\u0005{*g\u0011$Gq*.w";
      l[36] = "\u001e,\u001a'\u001d\u001f\u001c<\u0015{wĥ$e\b-LO^ \u0014t\u001a";
      l[37] = "qkaq\u0017m/7a|n&-#m\fT1(,0n\r<)m\u0000";
      l[38] = "Y\u001a\u0014M\u00154[\n\u001b\u0011\u007fӄcXJ\u001a\u001az\u0006R\u0010\u000bG";
      l[39] = "qx`_\u0002|sho\u0003hĵK:}\t\u0006.\"a>\u0002\u000eC{6o\u0000\u0019&ql~]hr 7o\u001eR(p69eY(vgy_\u0003xw1\u0002\f\u000182xs\u0007R(s\n";
      l[40] = "=C\u0000ov ?S\u000f3\u001c˵\u0007\n\u0012e'p}O\u000e<q";
      l[41] = "_<$5PuR-/15cQ4q9\\oh:q)X\t_:n-GxTi~l5";
      l[42] = "$-K\u0011z\u0001\u007fn@\u0019\u0017\ry.G\u0018{?)h\u0018G)h~<F\u0005}\u0014r\"X\u0011\u0017\u0002omMO'\u0011+7A\u007f-\u0004p/\u0017\u001dt\tqn'E{\fibE\u001cv\r(R\u001d\u0013s\u0015$0D\u001erT\u0014hK\u001bjXv1F\u001a+h\u007f1]C*\u0003n)\u0017D\u0017";
      l[43] = "[gU<q#Q=Da\u0000#\u0006'X>l\u0011Tj\u0004f\u0000|\u0007?Eib%\n>\u0004Y";
      l[44] = "/B\b\r\u001b\u007f?^\u0016\u000fph\"H\u0014\u0003'?|\u001aJo\u001dk>T\b\u0016\r8(\u0015";
      l[45] = "NX|\rL=LHsQ&Ǿt\u0011n\u0007\u001dm\u000eTr^K";
      l[46] = "`K_\\'\u0012j\u0011N\u0001V\u0012=\u000bR^: oF\n\bV\u001a*\t\r[8\t1\u001cL9";
      l[47] = "j#qIji1`zA\u0007e7 }@kWge!\u001c=\u000071`V\u007fy'bv\u0017\u00070f1xVb:< %'=l>!-Eda?`\u001d\u001dkd'l\u007fDfef\\sD8i>bm\u0017u0Z7~];=1&f\u0017<\u0000";
      l[48] = "D`0y^K\u0013roGӹuNcd:\u0004\u0017\u0017ne{4";
      l[49] = "W\u001b\u0005^YJU\u000b\n\u00023ėm\u0000\u000e\u001fJ\u0007\u001c\u000b]\u000f\u000b";
      l[50] = "[\u001e<D\\NZ\n3LmKT\u0001&X:\u0018\tV|\u0004mONS(\u0004]\\\n\t$";
      l[51] = "K_\u001894a\u0000\u0018\u00182\u000eQ2ct\u0013\u000e7\u000f\u0012Oda|H\u0012D";
      l[52] = "\\t3)m\n\u001733\"W\n\buY\u0001\u001de_eg3g\u0007\u0006hfrW";
      l[53] = "L2\u00048~i\u0017q\u000f0\u0013e\u00111\b1\u007fWAtTl,\u0000Lq\u00053beF+\u0014n\u0013:\u0010)\u0015fqc\u001d(TV)l\u00180X4pa\u0019qh=pz@p\u0003,h0GM";
      l[54] = "||\u0001!>\u001df?^n@\u0013}(U?\u0017@\"u\u0001h@\u0017r$K9<\u001bl:_";
      l[55] = "}\u0000<03I(T5\u007fVLAQ$*;OyP|?;&!Q.-?\u001e \t;-V";
      l[56] = "\u0014J=~HGJ\u0016=s1\u0018D\f\\9]\u0013T@>`P\u0012\u0015pcoN\u0006O\u000f!eNO)";
      l[57] = ";\tgr\u0015&9\u0019h.\u007fʟ\u0001Kz$\u0011th\u00109/\u0019\u00191Gh-\u000e|;\u001dyp\u007f#m\u001fxx\u001dz`\u001e9HEue\u00065*\u001cxdG\u0005#\u001cc=Fn2\u0004):{";
      l[58] = "!4z\u0011KV!8l\u00020\\-xw\u001b\\nq9/G0T:z(\u001e^G!oi|Q\t-il\u0013Q\u0005;z\u0017";
      l[59] = "\u007f\u007fW>\b@u%Fcy@\"?Z<\u0015rpr\u0004cyL&8C)\bGu(\u0002[";
      l[60] = "\u0000\f/|j\u0013\u0002\u001c  \u0000Վ:E=v;C@\u0000!/m";
      l[61] = "@Jc\u0019m\\\u0014I(\u0012SY\u0015\u001au\u001bS\u001b\u0017B/\f=D\u0004K~vjKOMk\u00185XF\u001c\u0011\u0017)M\u001a\u0018v\u0010(\u001b\u001fs";
      l[62] = "\u0017\\e\u000e6n\u0015LjR\\ȏ-\u001e;Y9 H\u0014aHdQ\u001dQkZ18F\u0012`R\\kAJz\u0004>2LK;4f=IS7V?0H\u0012\u0007_?+\u0011\u0013lN'a\u0016.";
      l[63] = "f<;\u0000V32?p\u000bh1\"l/\u0014\f$$hIV\u0001|f\u007f'\t\u0012u7\u0005p\u0006Ys\"k/\u0015P\"Xd3\u0000\f&?c2V\tM";
      l[64] = "\u007f\u001e\u0003\u0017f\u0015uD\u0012J\u0017\u0015\"^\u000e\u0015{'p\u0013UC\u0017J#F\u0013Bu\u0013.GRr|\u00135\u001eS\u0019m\u000b\u007f\u0019n";
      l[65] = "|\u001a\u0016\u0019FG\u007f\rPC ũ\u001e\u0016PFJ\b.\u0005\u0014\u001cF";
      l[66] = "']\b\u001c.Fs^C\u0017\u0010@d\u001f\u001a6yDc\u0005\ns.\u0001k\u000bD\rz\u0002 \u0000z";
      l[67] = "\u0012na8\u0002<E|>\u0006Џ\u0002\u001bh`8\u0012lD{iih";
      l[68] = "\u001bjz\"gD\u00027*2YN\u0013\u0007}+!I\u0013~m7?K";
      l[69] = "0\u0003r}4Uk@yuYYm\u0000~t5k:A$\"`<j\u0012\u007fi3@f\fa}YV{Ct#iE?\u0019x\u0013cPd\u0001.q:]e@\u001e)5X}L|p8Y<|'zh\u0002z\u0012xiaS\u0000Ew\"gFn\u001ad+6<:\u0010zni^c\u001d{/Y\u0006l\u0018c#;_a\u0019\"\u0013cPd\u0001.q:]e@\u001e)5X}L|p8Y<|$\u007f=A0\u001e}r<\u0000\u0000\u0017}ie\u0001k\u0006e#b<";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = f(750177235226736L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(750177235226736L, 0L);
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
                     l[var4] = var19;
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
               var23 = f(750177235226736L, 0L);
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
         if (var8 != 199 && var8 != 249 && var8 != 218 && var8 != 253) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D4F9A0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
