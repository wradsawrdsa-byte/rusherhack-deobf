package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public abstract class C_399573<T extends C_8509E6> extends C_304BA0 {
   public final int e;
   public T ӄ;
   private static boolean ҁ;
   private static final long c = C_D10D50.a(-3500021795822579659L, 1446201400473929094L, MethodHandles.lookup().lookupClass()).a(263920365997642L);
   private static final Object[] g = new Object[64];
   private static final String[] m = new String[64];

   public abstract List<T> ϵ();

   @Override
   public void Ԙ(RenderContext param1, double param2, double param4, double param6, double param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_399573.c J
      // 003: ldc2_w 62750735832987
      // 006: lxor
      // 007: lstore 10
      // 009: aload 0
      // 00a: astore 18
      // 00c: ldc2_w -1967362066664858710
      // 00f: lload 10
      // 011: invokedynamic m (JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 1
      // 017: ldc2_w -1967933135390924333
      // 01a: lload 10
      // 01c: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 13
      // 023: istore 12
      // 025: aload 18
      // 027: dup
      // 028: dup_x1
      // 029: ldc2_w -1964949430969465746
      // 02c: lload 10
      // 02e: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 14
      // 035: ldc2_w -1965182751497201231
      // 038: lload 10
      // 03a: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 15
      // 041: ldc2_w -1966949489435578011
      // 044: lload 10
      // 046: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_F9269C; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: dup
      // 04c: astore 16
      // 04e: ldc2_w -1964809511336229043
      // 051: lload 10
      // 053: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_F9269C; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: iload 12
      // 05a: ifeq 088
      // 05d: if_acmpeq 08b
      // 060: goto 06e
      // 063: ldc2_w -1966946385608005815
      // 066: lload 10
      // 068: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 16
      // 070: ldc2_w -1967153631988230841
      // 073: lload 10
      // 075: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_F9269C; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: goto 088
      // 07d: ldc2_w -1966946385608005815
      // 080: lload 10
      // 082: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: if_acmpne 09d
      // 08b: bipush 1
      // 08c: dup
      // 08d: dup
      // 08e: pop2
      // 08f: goto 0a1
      // 092: ldc2_w -1966946385608005815
      // 095: lload 10
      // 097: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: bipush 0
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: istore 17
      // 0a3: iload 12
      // 0a5: ifeq 4cc
      // 0a8: aload 18
      // 0aa: dup
      // 0ab: dup_x1
      // 0ac: ldc2_w -1966351419188132113
      // 0af: lload 10
      // 0b1: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: astore 16
      // 0b8: aconst_null
      // 0b9: ldc2_w -1964982256122742981
      // 0bc: lload 10
      // 0be: invokedynamic y (Ljava/lang/Object;Lorg/rusherhack/client/impl/C_8509E6;JJ)V bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 13
      // 0c5: ldc2_w -1967037414999731562
      // 0c8: lload 10
      // 0ca: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: pop
      // 0d0: ldc2_w -1967822969045487758
      // 0d3: lload 10
      // 0d5: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ifeq 4bf
      // 0dd: aload 13
      // 0df: dload 2
      // 0e0: aload 18
      // 0e2: ldc2_w -1966536021654996540
      // 0e5: lload 10
      // 0e7: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: i2d
      // 0ed: dadd
      // 0ee: d2f
      // 0ef: dload 4
      // 0f1: aload 18
      // 0f3: ldc2_w -1966536021654996540
      // 0f6: lload 10
      // 0f8: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: i2d
      // 0fe: dadd
      // 0ff: d2f
      // 100: ldc2_w -1967169056052150400
      // 103: lload 10
      // 105: invokedynamic ÿ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: dload 2
      // 10b: aload 18
      // 10d: ldc2_w -1966536021654996540
      // 110: lload 10
      // 112: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: i2d
      // 118: dadd
      // 119: dstore 2
      // 11a: dload 4
      // 11c: aload 18
      // 11e: ldc2_w -1966536021654996540
      // 121: lload 10
      // 123: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: i2d
      // 129: dadd
      // 12a: dstore 4
      // 12c: aload 16
      // 12e: ldc2_w -1966842832597543339
      // 131: lload 10
      // 133: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: astore 16
      // 13a: pop
      // 13b: aload 16
      // 13d: ldc2_w -1966757464428533183
      // 140: lload 10
      // 142: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ifeq 4bf
      // 14a: aload 16
      // 14c: ldc2_w -1965103082163368223
      // 14f: lload 10
      // 151: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: checkcast org/rusherhack/client/impl/C_8509E6
      // 159: astore 0
      // 15a: iload 12
      // 15c: ifeq 4cc
      // 15f: dload 6
      // 161: aload 18
      // 163: ldc2_w -1966067130112296131
      // 166: lload 10
      // 168: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: dload 2
      // 16e: aload 18
      // 170: ldc2_w -1965882742944931207
      // 173: lload 10
      // 175: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: dmul
      // 17b: dadd
      // 17c: dcmpl
      // 17d: iload 12
      // 17f: ifeq 296
      // 182: goto 190
      // 185: ldc2_w -1966946385608005815
      // 188: lload 10
      // 18a: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: iflt 295
      // 193: goto 1a1
      // 196: ldc2_w -1966946385608005815
      // 199: lload 10
      // 19b: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: dload 6
      // 1a3: aload 18
      // 1a5: ldc2_w -1966067130112296131
      // 1a8: lload 10
      // 1aa: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: dload 2
      // 1b0: aload 0
      // 1b1: ldc2_w -1967458517230325785
      // 1b4: lload 10
      // 1b6: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: dadd
      // 1bc: aload 18
      // 1be: ldc2_w -1965882742944931207
      // 1c1: lload 10
      // 1c3: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: dmul
      // 1c9: dadd
      // 1ca: dcmpg
      // 1cb: iload 12
      // 1cd: ifeq 296
      // 1d0: goto 1de
      // 1d3: ldc2_w -1966946385608005815
      // 1d6: lload 10
      // 1d8: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: ifgt 295
      // 1e1: goto 1ef
      // 1e4: ldc2_w -1966946385608005815
      // 1e7: lload 10
      // 1e9: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: dload 8
      // 1f1: aload 18
      // 1f3: ldc2_w -1968067199453149548
      // 1f6: lload 10
      // 1f8: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: dload 4
      // 1ff: aload 18
      // 201: ldc2_w -1965882742944931207
      // 204: lload 10
      // 206: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: dmul
      // 20c: dadd
      // 20d: dcmpl
      // 20e: iload 12
      // 210: ifeq 296
      // 213: goto 221
      // 216: ldc2_w -1966946385608005815
      // 219: lload 10
      // 21b: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: athrow
      // 221: iflt 295
      // 224: goto 232
      // 227: ldc2_w -1966946385608005815
      // 22a: lload 10
      // 22c: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: dload 8
      // 234: aload 18
      // 236: ldc2_w -1968067199453149548
      // 239: lload 10
      // 23b: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: dload 4
      // 242: aload 0
      // 243: ldc2_w -1966302606293737419
      // 246: lload 10
      // 248: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: dadd
      // 24e: aload 18
      // 250: ldc2_w -1965882742944931207
      // 253: lload 10
      // 255: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: dmul
      // 25b: dadd
      // 25c: dcmpg
      // 25d: iload 12
      // 25f: ifeq 296
      // 262: goto 270
      // 265: ldc2_w -1966946385608005815
      // 268: lload 10
      // 26a: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: athrow
      // 270: ifgt 295
      // 273: goto 281
      // 276: ldc2_w -1966946385608005815
      // 279: lload 10
      // 27b: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: athrow
      // 281: bipush 4
      // 282: bipush 5
      // 283: ixor
      // 284: dup
      // 285: dup
      // 286: pop2
      // 287: goto 299
      // 28a: ldc2_w -1966946385608005815
      // 28d: lload 10
      // 28f: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: bipush 0
      // 296: bipush 1
      // 297: dup
      // 298: pop2
      // 299: istore 19
      // 29b: iload 19
      // 29d: ifeq 2bb
      // 2a0: aload 18
      // 2a2: aload 0
      // 2a3: ldc2_w -1964982256122742981
      // 2a6: lload 10
      // 2a8: invokedynamic y (Ljava/lang/Object;Lorg/rusherhack/client/impl/C_8509E6;JJ)V bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: goto 2bb
      // 2b0: ldc2_w -1966946385608005815
      // 2b3: lload 10
      // 2b5: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: athrow
      // 2bb: new java/awt/Color
      // 2be: dup
      // 2bf: bipush 1
      // 2c0: dup
      // 2c1: pop2
      // 2c2: bipush 1
      // 2c3: dup
      // 2c4: pop2
      // 2c5: bipush 3
      // 2c6: bipush 4
      // 2c7: iand
      // 2c8: bipush 1
      // 2c9: dup
      // 2ca: pop2
      // 2cb: bipush 5
      // 2cc: bipush 3
      // 2cd: ishr
      // 2ce: dup_x1
      // 2cf: dup_x2
      // 2d0: bipush 1
      // 2d1: dup
      // 2d2: pop2
      // 2d3: invokespecial java/awt/Color.<init> (IIII)V
      // 2d6: astore 20
      // 2d8: aload 0
      // 2d9: ldc2_w -1967716360941406736
      // 2dc: lload 10
      // 2de: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: iload 12
      // 2e5: ifeq 338
      // 2e8: ifne 31f
      // 2eb: goto 2f9
      // 2ee: ldc2_w -1966946385608005815
      // 2f1: lload 10
      // 2f3: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: athrow
      // 2f9: iload 19
      // 2fb: iload 12
      // 2fd: ifeq 401
      // 300: goto 30e
      // 303: ldc2_w -1966946385608005815
      // 306: lload 10
      // 308: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: ifeq 3ab
      // 311: goto 31f
      // 314: ldc2_w -1966946385608005815
      // 317: lload 10
      // 319: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: athrow
      // 31f: aload 0
      // 320: ldc2_w -1967716360941406736
      // 323: lload 10
      // 325: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: goto 338
      // 32d: ldc2_w -1966946385608005815
      // 330: lload 10
      // 332: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: dup
      // 339: istore 21
      // 33b: ifeq 34e
      // 33e: aload 15
      // 340: goto 358
      // 343: ldc2_w -1966946385608005815
      // 346: lload 10
      // 348: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: athrow
      // 34e: ldc2_w -1967249600088873787
      // 351: lload 10
      // 353: invokedynamic ö (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: astore 20
      // 35a: iload 19
      // 35c: iload 12
      // 35e: ifeq 401
      // 361: ifeq 3ab
      // 364: goto 372
      // 367: ldc2_w -1966946385608005815
      // 36a: lload 10
      // 36c: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: athrow
      // 372: iload 21
      // 374: ifeq 39f
      // 377: goto 385
      // 37a: ldc2_w -1966946385608005815
      // 37d: lload 10
      // 37f: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: athrow
      // 385: aload 20
      // 387: ldc2_w -1966224926962514628
      // 38a: lload 10
      // 38c: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: goto 3a9
      // 394: ldc2_w -1966946385608005815
      // 397: lload 10
      // 399: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: athrow
      // 39f: ldc2_w -1966478266952978367
      // 3a2: lload 10
      // 3a4: invokedynamic ö (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: astore 20
      // 3ab: aload 0
      // 3ac: aload 1
      // 3ad: dload 6
      // 3af: aload 0
      // 3b0: aload 14
      // 3b2: aload 18
      // 3b4: ldc2_w -1967913788218362887
      // 3b7: lload 10
      // 3b9: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: aload 18
      // 3c0: ldc2_w -1965249921906949546
      // 3c3: lload 10
      // 3c5: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: aload 20
      // 3cc: ldc2_w -1967603490284663459
      // 3cf: lload 10
      // 3d1: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: ldc2_w -1966616946155274069
      // 3d9: lload 10
      // 3db: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;ZDIJJ)V bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: dload 8
      // 3e2: ldc2_w -1966421327989389186
      // 3e5: lload 10
      // 3e7: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: iload 12
      // 3ee: ifeq 4ba
      // 3f1: iload 17
      // 3f3: goto 401
      // 3f6: ldc2_w -1966946385608005815
      // 3f9: lload 10
      // 3fb: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: athrow
      // 401: ifeq 474
      // 404: dload 2
      // 405: aload 0
      // 406: ldc2_w -1967458517230325785
      // 409: lload 10
      // 40b: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: aload 18
      // 412: ldc2_w -1966536021654996540
      // 415: lload 10
      // 417: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41c: i2d
      // 41d: dadd
      // 41e: dadd
      // 41f: dstore 2
      // 420: aload 13
      // 422: aload 0
      // 423: ldc2_w -1967458517230325785
      // 426: lload 10
      // 428: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: aload 18
      // 42f: ldc2_w -1966536021654996540
      // 432: lload 10
      // 434: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: i2d
      // 43a: dadd
      // 43b: d2f
      // 43c: fconst_0
      // 43d: ldc2_w -1967169056052150400
      // 440: lload 10
      // 442: invokedynamic ÿ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: pop
      // 448: iload 12
      // 44a: ifne 13b
      // 44d: ldc2_w -1967775297503984774
      // 450: lload 10
      // 452: invokedynamic m (JJ)Z bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: ifeq 469
      // 45a: bipush 0
      // 45b: goto 46a
      // 45e: ldc2_w -1966946385608005815
      // 461: lload 10
      // 463: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: athrow
      // 469: bipush 1
      // 46a: ldc2_w -1966735137164757861
      // 46d: lload 10
      // 46f: invokedynamic m (ZJJ)V bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: dload 4
      // 476: aload 0
      // 477: ldc2_w -1966302606293737419
      // 47a: lload 10
      // 47c: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: aload 18
      // 483: ldc2_w -1966536021654996540
      // 486: lload 10
      // 488: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48d: i2d
      // 48e: dadd
      // 48f: dadd
      // 490: dstore 4
      // 492: aload 13
      // 494: fconst_0
      // 495: aload 0
      // 496: ldc2_w -1966302606293737419
      // 499: lload 10
      // 49b: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: aload 18
      // 4a2: ldc2_w -1966536021654996540
      // 4a5: lload 10
      // 4a7: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ac: i2d
      // 4ad: dadd
      // 4ae: d2f
      // 4af: ldc2_w -1967169056052150400
      // 4b2: lload 10
      // 4b4: invokedynamic ÿ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: pop
      // 4ba: iload 12
      // 4bc: ifne 13b
      // 4bf: aload 13
      // 4c1: ldc2_w -1964696091252912778
      // 4c4: lload 10
      // 4c6: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_399573.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: pop
      // 4cc: return
   }

   public C_399573(int var1) {
      long var2 = c ^ 20496002859845L;
      super();
      long var10004 = 3487141512439030757L;
      this.ӄ = null;
      this.e = var1;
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
      // 00: getstatic org/rusherhack/client/impl/C_399573.c J
      // 03: ldc2_w 58092716730951
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2779130708907268490
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_399573.ʢ ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: iload 0
      // 20: invokespecial org/rusherhack/client/impl/C_304BA0.mouseClicked (DDI)Z
      // 23: iload 8
      // 25: ifeq a2
      // 28: ifeq 9e
      // 2b: goto 3c
      // 2e: ldc2_w -2780958027267204459
      // 31: lload 6
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 5
      // 3e: ldc2_w -2781264368095687961
      // 41: lload 6
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/impl/C_399573.ӄ Lorg/rusherhack/client/impl/C_8509E6;
      // 48: iload 8
      // 4a: ifeq 8f
      // 4d: goto 5e
      // 50: ldc2_w -2780958027267204459
      // 53: lload 6
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: ifnull 99
      // 61: goto 72
      // 64: ldc2_w -2780958027267204459
      // 67: lload 6
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: aload 5
      // 74: ldc2_w -2781264368095687961
      // 77: lload 6
      // 79: pop2
      // 7a: pop2
      // 7b: getfield org/rusherhack/client/impl/C_399573.ӄ Lorg/rusherhack/client/impl/C_8509E6;
      // 7e: goto 8f
      // 81: ldc2_w -2780958027267204459
      // 84: lload 6
      // 86: pop2
      // 87: pop2
      // 88: checkcast net/minecraft/class_151
      // 8b: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8e: athrow
      // 8f: ldc2_w -2780036712624173499
      // 92: lload 6
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual org/rusherhack/client/impl/C_8509E6.ц ()V
      // 99: bipush 1
      // 9a: dup
      // 9b: dup
      // 9c: pop2
      // 9d: ireturn
      // 9e: bipush 0
      // 9f: bipush 1
      // a0: dup
      // a1: pop2
      // a2: ireturn
   }

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_399573.c J
      // 003: ldc2_w 50415927997043
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -4512699658813123672
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_399573.ɩ ()Z
      // 014: aload 4
      // 016: ldc2_w -4513159857357987065
      // 019: lload 1
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual org/rusherhack/client/impl/C_399573.ϵ ()Ljava/util/List;
      // 01f: astore 7
      // 021: istore 3
      // 022: ldc2_w -4512909035485656649
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getstatic org/rusherhack/client/impl/C_43FD0D.ɳ [I
      // 02b: aload 4
      // 02d: ldc2_w -4513757928273652595
      // 030: lload 1
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual org/rusherhack/client/impl/C_304BA0.Փ ()Lorg/rusherhack/client/impl/Enum_F9269C;
      // 036: ldc2_w -4514316628094440315
      // 039: lload 1
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.ordinal ()I
      // 03f: iaload
      // 040: lookupswitch 148 2 1 28 2 28
      // 05c: aload 4
      // 05e: goto 06e
      // 061: ldc2_w -4513710293553806687
      // 064: lload 1
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: bipush 0
      // 06f: ifne 06e
      // 072: ldc2_w -4513344459960394708
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: getfield org/rusherhack/client/impl/C_399573.e I
      // 07b: i2d
      // 07c: dstore 5
      // 07e: aload 7
      // 080: ldc2_w -4513651271300074563
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 08b: dup
      // 08c: astore 0
      // 08d: ldc2_w -4513530099885633623
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 098: ifeq 0d1
      // 09b: aload 0
      // 09c: ldc2_w -4516378286321063159
      // 09f: lload 1
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a7: checkcast org/rusherhack/client/impl/C_8509E6
      // 0aa: astore 8
      // 0ac: dload 5
      // 0ae: aload 8
      // 0b0: ldc2_w -4513065346147236387
      // 0b3: lload 1
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 0b9: aload 4
      // 0bb: ldc2_w -4513344459960394708
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: getfield org/rusherhack/client/impl/C_399573.e I
      // 0c4: i2d
      // 0c5: dadd
      // 0c6: dadd
      // 0c7: iload 3
      // 0c8: ifne 0d3
      // 0cb: dstore 5
      // 0cd: aload 0
      // 0ce: goto 08d
      // 0d1: dload 5
      // 0d3: dreturn
      // 0d4: dconst_0
      // 0d5: dstore 5
      // 0d7: aload 7
      // 0d9: ldc2_w -4513651271300074563
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0e4: astore 0
      // 0e5: aload 0
      // 0e6: ldc2_w -4513530099885633623
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f1: ifeq 14e
      // 0f4: aload 0
      // 0f5: ldc2_w -4516378286321063159
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 100: checkcast org/rusherhack/client/impl/C_8509E6
      // 103: dup
      // 104: astore 8
      // 106: ldc2_w -4513065346147236387
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 10f: iload 3
      // 110: ifne 148
      // 113: dload 5
      // 115: iload 3
      // 116: ifne 161
      // 119: goto 129
      // 11c: ldc2_w -4513710293553806687
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: checkcast net/minecraft/class_151
      // 125: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 128: athrow
      // 129: dcmpl
      // 12a: ifle 0e5
      // 12d: goto 13d
      // 130: ldc2_w -4513710293553806687
      // 133: lload 1
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: aload 8
      // 13f: ldc2_w -4513065346147236387
      // 142: lload 1
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 148: dstore 5
      // 14a: iload 3
      // 14b: ifeq 0e5
      // 14e: dload 5
      // 150: aload 4
      // 152: ldc2_w -4513344459960394708
      // 155: lload 1
      // 156: pop2
      // 157: pop2
      // 158: getfield org/rusherhack/client/impl/C_399573.e I
      // 15b: bipush 2
      // 15c: bipush 1
      // 15d: dup
      // 15e: pop2
      // 15f: imul
      // 160: i2d
      // 161: dadd
      // 162: ldc2_w -4514548551302797678
      // 165: lload 1
      // 166: pop2
      // 167: pop2
      // 168: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 16b: ifne 19d
      // 16e: iload 3
      // 16f: ifeq 193
      // 172: goto 182
      // 175: ldc2_w -4513710293553806687
      // 178: lload 1
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: bipush 0
      // 183: goto 194
      // 186: ldc2_w -4513710293553806687
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: bipush 1
      // 194: ldc2_w -4514189209612751664
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: invokestatic org/rusherhack/client/impl/C_399573.A (Z)V
      // 19d: dreturn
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
      // 000: getstatic org/rusherhack/client/impl/C_399573.c J
      // 003: ldc2_w 56711337871257
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 8409827851489404482
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_399573.ɩ ()Z
      // 014: aload 4
      // 016: ldc2_w 8409372015160678125
      // 019: lload 1
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual org/rusherhack/client/impl/C_399573.ϵ ()Ljava/util/List;
      // 01f: astore 7
      // 021: istore 3
      // 022: ldc2_w 8409614044967124061
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getstatic org/rusherhack/client/impl/C_43FD0D.ɳ [I
      // 02b: aload 4
      // 02d: ldc2_w 8408773946261496167
      // 030: lload 1
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual org/rusherhack/client/impl/C_304BA0.Փ ()Lorg/rusherhack/client/impl/Enum_F9269C;
      // 036: ldc2_w 8409331834312595823
      // 039: lload 1
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.ordinal ()I
      // 03f: iaload
      // 040: iload 3
      // 041: ifne 10b
      // 044: lookupswitch 188 2 1 41 2 41
      // 060: ldc2_w 8409920527148201803
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: dconst_0
      // 06e: bipush 0
      // 06f: ifne 06e
      // 072: dstore 5
      // 074: aload 7
      // 076: ldc2_w 8410002104960648791
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 081: astore 0
      // 082: aload 0
      // 083: ldc2_w 8410091906596616771
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08e: ifeq 0eb
      // 091: aload 0
      // 092: ldc2_w 8410621489280655075
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09d: checkcast org/rusherhack/client/impl/C_8509E6
      // 0a0: dup
      // 0a1: astore 8
      // 0a3: ldc2_w 8408260505384058853
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 0ac: iload 3
      // 0ad: ifne 0e5
      // 0b0: dload 5
      // 0b2: iload 3
      // 0b3: ifne 0fe
      // 0b6: goto 0c6
      // 0b9: ldc2_w 8409920527148201803
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: dcmpl
      // 0c7: ifle 082
      // 0ca: goto 0da
      // 0cd: ldc2_w 8409920527148201803
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/C_399573.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: aload 8
      // 0dc: ldc2_w 8408260505384058853
      // 0df: lload 1
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 0e5: dstore 5
      // 0e7: iload 3
      // 0e8: ifeq 082
      // 0eb: dload 5
      // 0ed: aload 4
      // 0ef: ldc2_w 8410330940219976134
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield org/rusherhack/client/impl/C_399573.e I
      // 0f8: bipush 2
      // 0f9: bipush 1
      // 0fa: dup
      // 0fb: pop2
      // 0fc: imul
      // 0fd: i2d
      // 0fe: dadd
      // 0ff: dreturn
      // 100: aload 4
      // 102: ldc2_w 8410330940219976134
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_399573.e I
      // 10b: i2d
      // 10c: dstore 5
      // 10e: aload 7
      // 110: ldc2_w 8410002104960648791
      // 113: lload 1
      // 114: pop2
      // 115: pop2
      // 116: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 11b: dup
      // 11c: astore 0
      // 11d: ldc2_w 8410091906596616771
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 128: ifeq 161
      // 12b: aload 0
      // 12c: ldc2_w 8410621489280655075
      // 12f: lload 1
      // 130: pop2
      // 131: pop2
      // 132: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 137: checkcast org/rusherhack/client/impl/C_8509E6
      // 13a: astore 8
      // 13c: dload 5
      // 13e: aload 8
      // 140: ldc2_w 8408260505384058853
      // 143: lload 1
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 149: aload 4
      // 14b: ldc2_w 8410330940219976134
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: getfield org/rusherhack/client/impl/C_399573.e I
      // 154: i2d
      // 155: dadd
      // 156: dadd
      // 157: iload 3
      // 158: ifne 163
      // 15b: dstore 5
      // 15d: aload 0
      // 15e: goto 11d
      // 161: dload 5
      // 163: dreturn
   }

   public static void A(boolean var0) {
      ҁ = var0;
   }

   public static boolean ʢ() {
      return ҁ;
   }

   public static boolean ɩ() {
      boolean var0 = ʢ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw e(var1);
      }
   }

   static {
      long var0 = c ^ 1545505280869L;
      b();
      long var10000 = 6939131038837137236L;
      if (!ʢ()) {
         long var10001 = 6939005140935429574L;
         A(true);
      }
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 1;
               case 2 -> 25;
               case 3 -> 7;
               case 4 -> 62;
               case 5 -> 32;
               case 6 -> 24;
               case 7 -> 29;
               case 8 -> 15;
               case 9 -> 37;
               case 10 -> 34;
               case 11 -> 47;
               case 12 -> 4;
               case 13 -> 31;
               case 14 -> 30;
               case 15 -> 44;
               case 16 -> 53;
               case 17 -> 40;
               case 18 -> 12;
               case 19 -> 58;
               case 20 -> 18;
               case 21 -> 33;
               case 22 -> 23;
               case 23 -> 54;
               case 24 -> 11;
               case 25 -> 14;
               case 26 -> 36;
               case 27 -> 16;
               case 28 -> 10;
               case 29 -> 63;
               case 30 -> 26;
               case 31 -> 27;
               case 32 -> 5;
               case 33 -> 61;
               case 34 -> 41;
               case 35 -> 6;
               case 36 -> 13;
               case 37 -> 3;
               case 38 -> 8;
               case 39 -> 9;
               case 40 -> 56;
               case 41 -> 57;
               case 42 -> 42;
               case 43 -> 21;
               case 44 -> 19;
               case 45 -> 46;
               case 46 -> 49;
               case 47 -> 2;
               case 48 -> 45;
               case 49 -> 0;
               case 50 -> 17;
               case 51 -> 55;
               case 52 -> 48;
               case 53 -> 38;
               case 54 -> 59;
               case 55 -> 52;
               case 56 -> 28;
               case 57 -> 60;
               case 58 -> 35;
               case 59 -> 51;
               case 60 -> 39;
               case 61 -> 22;
               case 62 -> 20;
               default -> 43;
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
      g[0] = "\b7h\u0002\u0006\u0014\u0014-j^\u001c\u0000\u0004.!O\u0018\b\u0002+{\u0002\u001d\f\u0017)!ғ";
      g[1] = ">{_#\u0019# sEl{?'n";
      g[2] = "\u00059\u001eG&U\u0019#\u001c\u001b<A\t W\n8I\u000f%\rG=M\u001a'WŇ";
      g[3] = "#\u0013";
      g[4] = "C4I9t\u001e_.Ken\nO-\u0000tj\u0002I(Z9o\u0006\\*\u0000ȶ";
      g[5] = int.class;
      m[5] = "java/lang/Integer";
      g[6] = "m\u0002[?\"4s\nApE5b\u0011L*c3";
      g[7] = "Cc4z~`Hl%5\u001fnCg!o";
      g[8] = "\u001e@);u}\u001e@>gyr\u0004\u000b>yyg\u0003zl )";
      g[9] = boolean.class;
      m[9] = "java/lang/Boolean";
      g[10] = "?<]\u0005c)#&_Yy=3%\u0014H}55 N\u0005x1 \"\u0014ә";
      g[11] = "f]PoW7zGR3M#jD\u0019\"I+lACoD2`\u0001B(\u000b\u0007eJZ$K6KND$";
      g[12] = double.class;
      m[12] = "java/lang/Double";
      g[13] = ")\u0013n\u0017/\u001d5\tlK5\t%\n'Z1\u0001#\u000f}\u0017<\u0018/O{\\3\f#\u0013'p\u000f\r(\u0005lK<\n*\u0004;}";
      g[14] = ":n\u0016\u0015\u0002A&t\u0014I\u0018U6w_X\u001c]0r\u0005\u0015\u0011D<2\u0003^\u001eP0n_r\"Q;x\u0014I\u0015FgX";
      g[15] = "0k_7G$2u\u0016TL?-p@*Uy9JLxN ";
      g[16] = "k\u000bZ\u0006Dpv\u001e\u0002$\u0005}n\u0018";
      g[17] = "zfKL\u001b1f|I\u0010\u0001%v\u007f\u0002\u0001\u0005-pzXL\u0000)ex\u0002\u0091";
      g[18] = void.class;
      m[18] = "java/lang/Void";
      g[19] = "2iT\\9\u0013.sV\u0000#\u0007>p\u001d\u0011'\u000f8uG\\*\u001645A\u0017%\u00028i\u001d .\b9~A1$\b)~K\u0006";
      g[20] = "\u007fh[\u0016l\u000fcrYJv\u001bsq\u0012[r\u0013utH\u0016w\u0017`v\u0012ť";
      g[21] = "5\rx!cs)\u0017z}yg9\u00141l~t?Qljer3\u0011x!Bc.\u000bvav";
      g[22] = "\"='Vc\u0007>'%\ny\u0013.$n\u001b}\u001b(!4Vp\u0002$a5\u0011?!..,\u001du7!*-\u001d\u007f\u0006\u000f.3\u001d";
      g[23] = float.class;
      m[23] = "java/lang/Float";
      g[24] = "3#E\u0001m\f1=\fbf\u0017.8Z\u001c\u007fQ:";
      g[25] = "$cx?LPt8)d(Ux\u007f\u001f9NVxy(.(S,~&:ZWr}*T";
      g[26] = "T5>\u001a6^Ru9\u001dHHZ5\u0011K4J\\=TK0Z\u00053:Mp]\u0002M";
      g[27] = "3V\t\\C>i_P\u0013)\u001eN|`\u0018[+wN\u001cBRr8";
      g[28] = ",a\n\u000e\u000b\u0000(1\u0015Vi\u008d\u00137\u0014[T\u001d)\"G\u0006\u0013{";
      g[29] = "rl+++,v<4sIαM`7,)9(<7'xW";
      g[30] = "&]v~I:m\u0004t\u001fҽPw\u001fvu\u0003,e\u001dw|";
      g[31] = "nY%JE\u00186_&\t/A?Rgt\u0013Y4E!\u0019\u001fN.\u001f\u001b";
      g[32] = "2\t5],9yP7<yS5\r8Xw3fJnS";
      g[33] = "B]:GG\u007fP_;N5Ƙ(J`PVmZN>SZ\u0003\u0016_(_Vd\u0010\u001be@53HM9CPoHFh-\t;FG:MZ|\u0010LYFR;CO0B\fyC#";
      g[34] = "a\"<8 T1ymcDD=$m>>><)k,*W=|jmD\u000e0,a=!R0'0St^>\"o6(^5s\u00018#\u0006;.h<}D;B";
      g[35] = "VYM\u0015]8D\u0001OPeո;\fV\u0014X.\u0001\u0019\u0005I\u001f";
      g[36] = "H|8\u001aNX\f/\"eN^^>6\u0019HX3x$[\u0011H\f \"XR\"";
      g[37] = "NA$f}X\u0005\u0018&\u0007(2H\r:lxWM\u0012>gE\u000f\u0005\u0000,: \n\u001a\u0004'\u0007";
      g[38] = "Tk\u001eolPCl\fi\u0012ǌ:n\u001bg`K]h_*\u007f(Q7_}~AUi\u001d}\u0012";
      g[39] = "\"Z$?cWz\\'|\t\bwZ\\ly\u0014\u001e\u001ffp{\u000by\u0019\"=dh";
      g[40] = "Pz`@\n\u0012BxaIxР:od\u0012\u0013\u0002Sk:P\u0013n";
      g[41] = ".1\t\fE\u0003*a\u0016T'\u0017|q%e\u0017\u0018\u007fm\u001b\u0000K\u0018t<u";
      g[42] = "\u0000\u001aM\u001c i\u0015]RQX`\u0003\u001dpF1k\u0003a\u001bM6o\u0000\u0004GM=>n";
      g[43] = "\u0011({lN4Zqy\rȗ^\u0014hi\u007f\u00159\u0012,$`v";
      g[44] = "[A@':0\u0004\u0013\u0002+\u0000`\u0006\u00029va`\u000b\u0002y+`a\u000b\u0010\u001cw`jZ~";
      g[45] = ":C-\u000f\u0002\"q\u001a/nχHzG)\u0011[2>\u00143n";
      g[46] = "CXf9\nSF\u001e1tkɇyZas\u000b\u0004C\fd3U";
      g[47] = "gKrLa\u007fr\u0018/\u000b\u0007)dS-\u001c}EgKrLa\u007fr\u0018/\u000b\u0007";
      g[48] = "w\u0002M]s@e\u0000LT\u0001ϡ\u001dBRFs_zD\u0016\u000bl<";
      g[49] = " \u000fPUlb7\bBS\u0012ρN\nU]`y)\f\u0011\u0010\u007f\u001a";
      g[50] = "Eoe\tOV\u001ff<F%M\u0005qm\u0011LN\u007f!4\u0019AI\u001frsOJ*";
      g[51] = "e?C\\y\u0016pl\u001e\u001b\u001fCb!%.U,3e\u0011\u0005|L`\"G\u000e\u001f";
      g[52] = "%f9n`\u000b$38/\u000e\u001a.v>\u0011g\u001a#5-\u007faZ$2S";
      g[53] = "H\u0014~+RnLDas0z\u001aTSB\u0000u\u0019Hl'\\u\u0012\u0019\u0002";
      g[54] = "\r&c4hI\tv|l\nҋ2$c,xQU\"'ag2";
      g[55] = "3?x\u001c\u0010c7ogDrϹ\f=x\u0004\u0000{k;<I\u001f\u0018";
      g[56] = "9Q\u0016Y(\u0015cXO\u0016B#D\u007f#`\u0007i9Q\u0016Y(\u0015cXO\u0016";
      g[57] = ",-\u000b\u0006jE*m\f\u0001\u0014W?<\u0007EpB98aQu\u0012{$ZAl\u0015yU\u000e_-\u00154n\u001eF*\u0017E5QP+Zt%\u0004@*+";
      g[58] = "13^\u001er65cAF\u0010Ԗ\u000e5P\u001en'roYG!M";
      g[59] = "c\nc@&ieJdGX\u007fw\ti=1{p\u0013yx1\u007f`Jw\u00167?gM\t";
      g[60] = "0@l\r\r\u0005{\u0019nl|o5\u0000~\u001eV\b3D3\u00015\u0004lDd\u0000\\\u00002\u0006dl";
      g[61] = "K\u00148O9x\u0014FzC\u0003(\u0016W^\u0012o;\u001b+1\u0013m'\u0015Nm\u0013fv{";
      g[62] = "0%(\u0003\"34u7[@ѫ\u000fs6V}.5fe\u000b:";
      g[63] = "S'A.]d\u0018~COˏ\u000eVgS=\u0006iP#\u001e\"e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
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
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = f(495548997189305L, 0L);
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
      Object var5 = g[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(495548997189305L, 0L);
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
                     g[var4] = var19;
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
               var23 = f(495548997189305L, 0L);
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
         if (var8 != '$' && var8 != 'y' && var8 != 246 && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_399573" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
