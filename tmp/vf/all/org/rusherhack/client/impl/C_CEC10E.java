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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class C_CEC10E extends ResizeableHudElement {
   private final BooleanSetting ю;
   private final EnumSetting<Enum_913DA8> Ǹ;
   private final BooleanSetting λ;
   private double ý;
   private final EnumSetting<Enum_B25411> Ӱ;
   private static final long e = C_D10D50.a(-3825252524941286946L, 5377512742088593973L, MethodHandles.lookup().lookupClass()).a(162854163772192L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] r;
   private static final Map s;
   private static final Object[] v = new Object[111];
   private static final String[] w = new String[111];

   @Override
   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_CEC10E.e J
      // 003: ldc2_w 25183468007455
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 13
      // 00c: ldc2_w -6375751220248177520
      // 00f: lload 6
      // 011: invokedynamic ê (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 13
      // 018: ldc2_w -6374480733635942629
      // 01b: lload 6
      // 01d: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w -6368838087373392876
      // 025: lload 6
      // 027: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: checkcast org/rusherhack/client/impl/Enum_913DA8
      // 02f: ldc2_w -6368709656512669937
      // 032: lload 6
      // 034: invokedynamic Q (JJ)Lorg/rusherhack/client/impl/Enum_913DA8; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w -6376803479473672191
      // 03c: lload 6
      // 03e: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: istore 2
      // 044: astore 8
      // 046: aload 13
      // 048: ldc2_w -6374611158729497602
      // 04b: lload 6
      // 04d: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w -6368838087373392876
      // 055: lload 6
      // 057: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: checkcast org/rusherhack/client/impl/Enum_B25411
      // 05f: ldc2_w -6375776072976136324
      // 062: lload 6
      // 064: invokedynamic Q (JJ)Lorg/rusherhack/client/impl/Enum_B25411; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -6375003191664489339
      // 06c: lload 6
      // 06e: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 8
      // 075: ifnonnull 09e
      // 078: ifne 09d
      // 07b: goto 089
      // 07e: ldc2_w -6376210666496816478
      // 081: lload 6
      // 083: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: bipush 2
      // 08a: bipush 3
      // 08b: ixor
      // 08c: dup
      // 08d: dup
      // 08e: pop2
      // 08f: goto 0a1
      // 092: ldc2_w -6376210666496816478
      // 095: lload 6
      // 097: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: bipush 0
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: istore 3
      // 0a2: aload 13
      // 0a4: dup
      // 0a5: dup2
      // 0a6: ldc2_w -6369251936571251131
      // 0a9: lload 6
      // 0ab: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: pop
      // 0b1: ldc2_w -6376672768963982662
      // 0b4: lload 6
      // 0b6: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: astore 4
      // 0bd: aload 1
      // 0be: dup
      // 0bf: ldc2_w -6376331042389479761
      // 0c2: lload 6
      // 0c4: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: astore 1
      // 0ca: ldc2_w -6368518625937262884
      // 0cd: lload 6
      // 0cf: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: astore 5
      // 0d6: aload 4
      // 0d8: ldc2_w -6373835061250710366
      // 0db: lload 6
      // 0dd: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: dup2
      // 0e3: dstore 10
      // 0e5: ldc2_w -6375316105067292966
      // 0e8: lload 6
      // 0ea: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w -6377047164440701231
      // 0f2: lload 6
      // 0f4: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w -6368838087373392876
      // 0fc: lload 6
      // 0fe: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: checkcast java/lang/Boolean
      // 106: ldc2_w -6368212056735879491
      // 109: lload 6
      // 10b: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 8
      // 112: ifnonnull 127
      // 115: ifeq 1b0
      // 118: goto 126
      // 11b: ldc2_w -6376210666496816478
      // 11e: lload 6
      // 120: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: iload 2
      // 127: ifeq 1b0
      // 12a: ldc2_w -6373894521896501518
      // 12d: lload 6
      // 12f: invokedynamic Q (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w -6376084918979350234
      // 137: lload 6
      // 139: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: dup
      // 13f: astore 9
      // 141: aload 13
      // 143: dup_x1
      // 144: aload 9
      // 146: ldc2_w -6368733576964933024
      // 149: lload 6
      // 14b: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: i2d
      // 151: ldc2_w 2.0
      // 154: ddiv
      // 155: ldc2_w 11.0
      // 158: dadd
      // 159: ldc2_w -6373995141263242782
      // 15c: lload 6
      // 15e: invokedynamic ü (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w -6374005983793267555
      // 166: lload 6
      // 168: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: sipush 6176
      // 170: ldc2_w 8130658646176320264
      // 173: lload 6
      // 175: lxor
      // 176: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: bipush 1
      // 17c: dup
      // 17d: pop2
      // 17e: isub
      // 17f: i2d
      // 180: iload 3
      // 181: ifeq 196
      // 184: dload 10
      // 186: dconst_1
      // 187: dadd
      // 188: goto 197
      // 18b: ldc2_w -6376210666496816478
      // 18e: lload 6
      // 190: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: dconst_0
      // 197: dsub
      // 198: aload 13
      // 19a: ldc2_w -6375206572615060822
      // 19d: lload 6
      // 19f: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: i2d
      // 1a5: dsub
      // 1a6: ldc2_w -6376552252253506735
      // 1a9: lload 6
      // 1ab: invokedynamic ü (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 1
      // 1b1: ldc2_w -6375884851189273997
      // 1b4: lload 6
      // 1b6: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: bipush 3
      // 1bc: bipush 3
      // 1bd: ixor
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: pop2
      // 1c1: istore 9
      // 1c3: ldc2_w -6375634807573763619
      // 1c6: lload 6
      // 1c8: invokedynamic ê (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w -6368151208393975325
      // 1d0: lload 6
      // 1d2: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: astore 12
      // 1d9: pop
      // 1da: aload 12
      // 1dc: ldc2_w -6374856236376803991
      // 1df: lload 6
      // 1e1: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ifeq 471
      // 1e9: aload 12
      // 1eb: ldc2_w -6375406544764048664
      // 1ee: lload 6
      // 1f0: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: checkcast net/minecraft/class_1799
      // 1f8: astore 0
      // 1f9: aload 8
      // 1fb: ifnonnull 47d
      // 1fe: iload 2
      // 1ff: aload 8
      // 201: ifnonnull 234
      // 204: goto 212
      // 207: ldc2_w -6376210666496816478
      // 20a: lload 6
      // 20c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: athrow
      // 212: ifeq 233
      // 215: goto 223
      // 218: ldc2_w -6376210666496816478
      // 21b: lload 6
      // 21d: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: athrow
      // 223: iload 9
      // 225: goto 237
      // 228: ldc2_w -6376210666496816478
      // 22b: lload 6
      // 22d: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: bipush 0
      // 234: bipush 1
      // 235: dup
      // 236: pop2
      // 237: istore 14
      // 239: iload 2
      // 23a: aload 8
      // 23c: ifnonnull 261
      // 23f: ifne 260
      // 242: goto 250
      // 245: ldc2_w -6376210666496816478
      // 248: lload 6
      // 24a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: iload 9
      // 252: goto 293
      // 255: ldc2_w -6376210666496816478
      // 258: lload 6
      // 25a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: iload 3
      // 261: aload 8
      // 263: ifnonnull 290
      // 266: ifeq 28f
      // 269: goto 277
      // 26c: ldc2_w -6376210666496816478
      // 26f: lload 6
      // 271: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: athrow
      // 277: dload 10
      // 279: d2i
      // 27a: bipush 2
      // 27b: bipush 3
      // 27c: ixor
      // 27d: dup
      // 27e: dup
      // 27f: pop2
      // 280: iadd
      // 281: goto 293
      // 284: ldc2_w -6376210666496816478
      // 287: lload 6
      // 289: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: bipush 0
      // 290: bipush 1
      // 291: dup
      // 292: pop2
      // 293: istore 15
      // 295: aload 0
      // 296: ldc2_w -6374202611828256668
      // 299: lload 6
      // 29b: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: iinc 9 19
      // 2a3: aload 8
      // 2a5: ifnonnull 2ff
      // 2a8: ifeq 2c9
      // 2ab: goto 2b9
      // 2ae: ldc2_w -6376210666496816478
      // 2b1: lload 6
      // 2b3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: athrow
      // 2b9: aload 12
      // 2bb: goto 1dc
      // 2be: ldc2_w -6376210666496816478
      // 2c1: lload 6
      // 2c3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: athrow
      // 2c9: aload 5
      // 2cb: dup
      // 2cc: aload 0
      // 2cd: iload 14
      // 2cf: iload 15
      // 2d1: ldc2_w -6374414206735899342
      // 2d4: lload 6
      // 2d6: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ldc2_w -6373894521896501518
      // 2de: lload 6
      // 2e0: invokedynamic Q (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: ldc2_w -6374736417195028494
      // 2e8: lload 6
      // 2ea: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: aload 0
      // 2f0: iload 14
      // 2f2: iload 15
      // 2f4: ldc2_w -6368248240870328985
      // 2f7: lload 6
      // 2f9: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: iload 3
      // 2ff: aload 8
      // 301: ifnonnull 334
      // 304: ifne 325
      // 307: goto 315
      // 30a: ldc2_w -6376210666496816478
      // 30d: lload 6
      // 30f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: athrow
      // 315: aload 12
      // 317: goto 1dc
      // 31a: ldc2_w -6376210666496816478
      // 31d: lload 6
      // 31f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: athrow
      // 325: aload 0
      // 326: ldc2_w -6376136232143229080
      // 329: lload 6
      // 32b: invokedynamic ê (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc 100.0
      // 332: fmul
      // 333: f2i
      // 334: dup
      // 335: istore 16
      // 337: aload 8
      // 339: ifnonnull 37a
      // 33c: iflt 1da
      // 33f: goto 34d
      // 342: ldc2_w -6376210666496816478
      // 345: lload 6
      // 347: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: athrow
      // 34d: aload 13
      // 34f: ldc2_w -6374611158729497602
      // 352: lload 6
      // 354: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: ldc2_w -6368838087373392876
      // 35c: lload 6
      // 35e: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: checkcast org/rusherhack/client/impl/Enum_B25411
      // 366: ldc2_w -6375925509636585084
      // 369: lload 6
      // 36b: invokedynamic Q (JJ)Lorg/rusherhack/client/impl/Enum_B25411; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: ldc2_w -6375003191664489339
      // 373: lload 6
      // 375: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: aload 8
      // 37c: ifnonnull 3c1
      // 37f: ifeq 3aa
      // 382: goto 390
      // 385: ldc2_w -6376210666496816478
      // 388: lload 6
      // 38a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: athrow
      // 390: iload 16
      // 392: ldc2_w -6369068982777513411
      // 395: lload 6
      // 397: invokedynamic ê (IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: goto 3cb
      // 39f: ldc2_w -6376210666496816478
      // 3a2: lload 6
      // 3a4: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: athrow
      // 3aa: aload 0
      // 3ab: ldc2_w -6376294577934754848
      // 3ae: lload 6
      // 3b0: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: aload 0
      // 3b6: ldc2_w -6374128573325552334
      // 3b9: lload 6
      // 3bb: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: isub
      // 3c1: ldc2_w -6369068982777513411
      // 3c4: lload 6
      // 3c6: invokedynamic ê (IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: astore 17
      // 3cd: aload 4
      // 3cf: aload 17
      // 3d1: iload 2
      // 3d2: iload 14
      // 3d4: swap
      // 3d5: aload 8
      // 3d7: ifnonnull 431
      // 3da: ifeq 420
      // 3dd: goto 3eb
      // 3e0: ldc2_w -6376210666496816478
      // 3e3: lload 6
      // 3e5: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: athrow
      // 3eb: sipush 12069
      // 3ee: ldc2_w 1169565020174842889
      // 3f1: lload 6
      // 3f3: lxor
      // 3f4: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: bipush 1
      // 3fa: dup
      // 3fb: pop2
      // 3fc: iadd
      // 3fd: i2d
      // 3fe: aload 4
      // 400: aload 17
      // 402: ldc2_w -6368442336863797745
      // 405: lload 6
      // 407: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: ldc2_w 2.0
      // 40f: ddiv
      // 410: dsub
      // 411: iload 2
      // 412: goto 434
      // 415: ldc2_w -6376210666496816478
      // 418: lload 6
      // 41a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: athrow
      // 420: sipush 22180
      // 423: ldc2_w 7214510047854495115
      // 426: lload 6
      // 428: lxor
      // 429: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: bipush 1
      // 42f: dup
      // 430: pop2
      // 431: iadd
      // 432: i2d
      // 433: iload 2
      // 434: ifeq 44e
      // 437: iload 15
      // 439: i2d
      // 43a: dload 10
      // 43c: dsub
      // 43d: dconst_1
      // 43e: dsub
      // 43f: aload 0
      // 440: goto 457
      // 443: ldc2_w -6376210666496816478
      // 446: lload 6
      // 448: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: athrow
      // 44e: iload 15
      // 450: bipush 3
      // 451: bipush 1
      // 452: dup
      // 453: pop2
      // 454: iadd
      // 455: i2d
      // 456: aload 0
      // 457: ldc2_w -6375430667785161861
      // 45a: lload 6
      // 45c: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: ldc2_w -6376935785129765825
      // 464: lload 6
      // 466: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: pop2
      // 46c: aload 8
      // 46e: ifnull 1da
      // 471: aload 1
      // 472: ldc2_w -6375577095380833112
      // 475: lload 6
      // 477: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_CEC10E.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: pop
      // 47d: return
   }

   public C_CEC10E() {
      long var1 = e ^ 96065451848318L;
      int var10003 = 28607;
      long var10004 = 8980414907546968538L ^ var1;
      super("Armor");
      int var10005 = 22887;
      long var10006 = 4785662429639743239L ^ var1;
      var10006 = 7344050417477248272L;
      String var35 = "XSnG~OpOh_";
      var10006 = 7342539512005346589L;
      this.Ӱ = new EnumSetting<>(var35, Enum_B25411.OFF);
      short var29 = 10876;
      long var36 = 3983288922630808605L ^ var1;
      long var37 = 7340924355724526096L;
      String var30 = "p:X1";
      long var38 = 7348904783647708526L;
      this.Ǹ = new EnumSetting<>(var30, Enum_913DA8.X);
      var10003 = (short)13434;
      var10004 = 3960953910023617054L ^ var1;
      var10004 = 7344050417477248272L;
      String var14 = "HotbarLock";
      int var33 = 2 ^ 3;
      int var52 = 2 ^ 3;
      long var39 = 7341770825657476570L;
      BooleanSetting var10001 = new BooleanSetting(var14, Boolean.valueOf((boolean)var33));
      BooleanSupplier var10002 = () -> {
         long var1x = e ^ 25152917088277L;
         long var10001x = -4646787321804030191L;
         var10001x = -4641144649636156386L;
         Enum_913DA8 var10000x = this.Ǹ.getValue();
         var10001x = -4641016280148848891L;
         long var10002x = -4644606486169442293L;
         return var10000x.equals(Enum_913DA8.X);
      };
      long var15 = 7343001646426655834L;
      this.ю = var10001.setVisibility(var10002);
      short var9 = 18219;
      long var16 = 7871564472046651720L ^ var1;
      long var17 = 7340924355724526096L;
      String var10 = EnchantReference.$("p7E-p&[7B6");
      var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      var10004 = 7341770825657476570L;
      var10001 = new BooleanSetting(var10, Boolean.valueOf((boolean)var10003));
      var10002 = () -> {
         long var1x = e ^ 800011913943L;
         long var10001x = -7115302758608413229L;
         var10001x = -7109704015165370660L;
         Enum_913DA8 var10000x = this.Ǹ.getValue();
         var10001x = -7109536664511222329L;
         long var10002x = -7113121871239312695L;
         return var10000x.equals(Enum_913DA8.X);
      };
      long var19 = 7343001646426655834L;
      this.λ = var10001.setVisibility(var10002);
      short var10000 = 15141;
      long var5 = 657247620458902855L ^ var1;
      long var41 = 7342858050936034491L;
      this.ý = 9.0;
      long var20 = 7344050417477248272L;
      String var12 = MathUtils.$("The armor that the player is currently wearing");
      long var21 = 7343286919795635347L;
      this.setDescription(var12);
      long var6 = 7341268566568752304L;
      BooleanSetting var3 = this.ю;
      var10003 = 3 & 5;
      Setting[] var7 = new Setting[3 & 5];
      int var23 = 1;
      var23 = 5 >> 3;
      int var42 = 1;
      long var43 = 7343488809019125209L;
      var7[var23] = this.λ;
      p<"ü">(var3, var7, 7349128557782776110L, var1);
      int var25 = 1;
      Setting[] var8 = new Setting[3];
      var25 = (boolean)1;
      var25 = 2 & 5;
      var42 = (boolean)1;
      long var45 = 7343564861288489375L;
      var8[var25] = this.Ӱ;
      var25 = 5 >> 2;
      var42 = 5 >> 2;
      long var47 = 7343130403710248314L;
      var8[var25] = this.Ǹ;
      boolean var48 = true;
      long var49 = 7341268566568752304L;
      var8[2] = this.ю;
      p<"ü">(this, var8, 7341203918053661728L, var1);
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
      // 00: getstatic org/rusherhack/client/impl/C_CEC10E.e J
      // 03: ldc2_w 112811207746352
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8407015942076549055
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8405471679199982644
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_CEC10E.Ǹ Lorg/rusherhack/core/setting/EnumSetting;
      // 1c: ldc2_w 8408827427580389179
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25: checkcast org/rusherhack/client/impl/Enum_913DA8
      // 28: ldc2_w 8408990376948040736
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: getstatic org/rusherhack/client/impl/Enum_913DA8.X Lorg/rusherhack/client/impl/Enum_913DA8;
      // 31: ldc2_w 8407793326704812846
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3a: ifeq 4e
      // 3d: ldc2_w 76.0
      // 40: dreturn
      // 41: ldc2_w 8407189509988047245
      // 44: lload 1
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: ldc2_w 19.0
      // 51: aload 0
      // 52: aload 3
      // 53: ifnonnull a1
      // 56: ldc2_w 8405868177605734609
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: getfield org/rusherhack/client/impl/C_CEC10E.Ӱ Lorg/rusherhack/core/setting/EnumSetting;
      // 5f: ldc2_w 8408827427580389179
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 68: checkcast org/rusherhack/client/impl/Enum_B25411
      // 6b: ldc2_w 8407025402782831699
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: getstatic org/rusherhack/client/impl/Enum_B25411.OFF Lorg/rusherhack/client/impl/Enum_B25411;
      // 74: ldc2_w 8405968846397611946
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 7d: ifne ad
      // 80: goto 90
      // 83: ldc2_w 8407189509988047245
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: aload 0
      // 91: goto a1
      // 94: ldc2_w 8407189509988047245
      // 97: lload 1
      // 98: pop2
      // 99: pop2
      // 9a: checkcast net/minecraft/class_151
      // 9d: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a0: athrow
      // a1: ldc2_w 8406289458533484021
      // a4: lload 1
      // a5: pop2
      // a6: pop2
      // a7: getfield org/rusherhack/client/impl/C_CEC10E.ý D
      // aa: goto ae
      // ad: dconst_0
      // ae: dadd
      // af: dreturn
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
      // 00: getstatic org/rusherhack/client/impl/C_CEC10E.e J
      // 03: ldc2_w 132867424933594
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4521149776475426219
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4518194840196972066
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_CEC10E.Ǹ Lorg/rusherhack/core/setting/EnumSetting;
      // 1c: ldc2_w -4514795197655084335
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25: checkcast org/rusherhack/client/impl/Enum_913DA8
      // 28: ldc2_w -4513933240179218462
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: getstatic org/rusherhack/client/impl/Enum_913DA8.Y Lorg/rusherhack/client/impl/Enum_913DA8;
      // 31: ldc2_w -4520376845325084988
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3a: ifeq 4e
      // 3d: ldc2_w 76.0
      // 40: dreturn
      // 41: ldc2_w -4519845879877276569
      // 44: lload 1
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: ldc2_w 19.0
      // 51: aload 0
      // 52: aload 3
      // 53: ifnonnull a1
      // 56: ldc2_w -4517749396075477701
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: getfield org/rusherhack/client/impl/C_CEC10E.Ӱ Lorg/rusherhack/core/setting/EnumSetting;
      // 5f: ldc2_w -4514795197655084335
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 68: checkcast org/rusherhack/client/impl/Enum_B25411
      // 6b: ldc2_w -4521087077368798791
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: getstatic org/rusherhack/client/impl/Enum_B25411.OFF Lorg/rusherhack/client/impl/Enum_B25411;
      // 74: ldc2_w -4521017611842278848
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 7d: ifne ad
      // 80: goto 90
      // 83: ldc2_w -4519845879877276569
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: aload 0
      // 91: goto a1
      // 94: ldc2_w -4519845879877276569
      // 97: lload 1
      // 98: pop2
      // 99: pop2
      // 9a: checkcast net/minecraft/class_151
      // 9d: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a0: athrow
      // a1: ldc2_w -4520701469302493153
      // a4: lload 1
      // a5: pop2
      // a6: pop2
      // a7: getfield org/rusherhack/client/impl/C_CEC10E.ý D
      // aa: goto ae
      // ad: dconst_0
      // ae: dadd
      // af: dreturn
   }

   @Override
   public boolean shouldUpdateAlignment() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   private int ӎ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_CEC10E.e J
      // 003: ldc2_w 28623025986035
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5649982219125128572
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 6
      // 015: aload 6
      // 017: ldc2_w 5648672254193436244
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_CEC10E.λ Lorg/rusherhack/core/setting/BooleanSetting;
      // 020: ldc2_w 5652399543396900344
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 029: checkcast java/lang/Boolean
      // 02c: ldc2_w 5653033690692061009
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 035: aload 3
      // 036: ifnonnull 064
      // 039: ifne 060
      // 03c: goto 04c
      // 03f: ldc2_w 5651783067275584334
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: bipush 3
      // 04d: bipush 2
      // 04e: ishr
      // 04f: bipush 1
      // 050: dup
      // 051: pop2
      // 052: ireturn
      // 053: ldc2_w 5651783067275584334
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: bipush 0
      // 061: bipush 1
      // 062: dup
      // 063: pop2
      // 064: istore 4
      // 066: ldc2_w 5649603403314960158
      // 069: lload 1
      // 06a: pop2
      // 06b: pop2
      // 06c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06f: ldc2_w 5650201521989038393
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 078: aload 3
      // 079: ifnonnull 1a4
      // 07c: ldc2_w 5652266026139656383
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual net/minecraft/class_1657.method_68878 ()Z
      // 085: ifne 189
      // 088: goto 098
      // 08b: ldc2_w 5651783067275584334
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: ldc2_w 5649603403314960158
      // 09b: lload 1
      // 09c: pop2
      // 09d: pop2
      // 09e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a1: ldc2_w 5650201521989038393
      // 0a4: lload 1
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0aa: ldc2_w 5651517251882973304
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getstatic net/minecraft/class_3486.field_15517 Lnet/minecraft/class_6862;
      // 0b3: ldc2_w 5650803994843055138
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_6862
      // 0bc: invokevirtual net/minecraft/class_1297.method_5777 (Lnet/minecraft/class_6862;)Z
      // 0bf: aload 3
      // 0c0: ifnonnull 187
      // 0c3: goto 0d3
      // 0c6: ldc2_w 5651783067275584334
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast net/minecraft/class_151
      // 0cf: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d2: athrow
      // 0d3: ifne 167
      // 0d6: goto 0e6
      // 0d9: ldc2_w 5651783067275584334
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: ldc2_w 5649603403314960158
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef: ldc2_w 5650201521989038393
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f8: aload 3
      // 0f9: ifnonnull 1a4
      // 0fc: goto 10c
      // 0ff: ldc2_w 5651783067275584334
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: ldc2_w 5652000745509422884
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual net/minecraft/class_1297.method_5669 ()I
      // 115: ldc2_w 5649603403314960158
      // 118: lload 1
      // 119: pop2
      // 11a: pop2
      // 11b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11e: ldc2_w 5650201521989038393
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 127: ldc2_w 5648790212822303221
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual net/minecraft/class_1297.method_5748 ()I
      // 130: ldc2_w 5651164060175338473
      // 133: lload 1
      // 134: pop2
      // 135: pop2
      // 136: invokestatic java/lang/Math.min (II)I
      // 139: ldc2_w 5649603403314960158
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 142: ldc2_w 5650201521989038393
      // 145: lload 1
      // 146: pop2
      // 147: pop2
      // 148: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14b: ldc2_w 5648790212822303221
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: invokevirtual net/minecraft/class_1297.method_5748 ()I
      // 154: if_icmpge 189
      // 157: goto 167
      // 15a: ldc2_w 5651783067275584334
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: sipush 23834
      // 16a: ldc2_w 5001657277805848543
      // 16d: lload 1
      // 16e: lxor
      // 16f: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: bipush 1
      // 175: dup
      // 176: pop2
      // 177: goto 187
      // 17a: ldc2_w 5651783067275584334
      // 17d: lload 1
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: istore 4
      // 189: ldc2_w 5649603403314960158
      // 18c: lload 1
      // 18d: pop2
      // 18e: pop2
      // 18f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 192: ldc2_w 5650201521989038393
      // 195: lload 1
      // 196: pop2
      // 197: pop2
      // 198: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19b: ldc2_w 5652118932445142435
      // 19e: lload 1
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 1a4: dup
      // 1a5: astore 0
      // 1a6: instanceof net/minecraft/class_1309
      // 1a9: aload 3
      // 1aa: ifnonnull 301
      // 1ad: ifeq 2e6
      // 1b0: goto 1c0
      // 1b3: ldc2_w 5651783067275584334
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast net/minecraft/class_151
      // 1bc: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bf: athrow
      // 1c0: aload 0
      // 1c1: checkcast net/minecraft/class_1309
      // 1c4: dup
      // 1c5: astore 5
      // 1c7: ldc2_w 5650635406668221514
      // 1ca: lload 1
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokevirtual net/minecraft/class_1297.method_5709 ()Z
      // 1d0: aload 3
      // 1d1: ifnonnull 20d
      // 1d4: ifeq 20c
      // 1d7: goto 1e7
      // 1da: ldc2_w 5651783067275584334
      // 1dd: lload 1
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast net/minecraft/class_151
      // 1e3: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e6: athrow
      // 1e7: aload 5
      // 1e9: ldc2_w 5652862630606676712
      // 1ec: lload 1
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokevirtual net/minecraft/class_1309.method_6063 ()F
      // 1f2: ldc_w 0.5
      // 1f5: fadd
      // 1f6: f2i
      // 1f7: bipush 2
      // 1f8: bipush 1
      // 1f9: dup
      // 1fa: pop2
      // 1fb: idiv
      // 1fc: goto 210
      // 1ff: ldc2_w 5651783067275584334
      // 202: lload 1
      // 203: pop2
      // 204: pop2
      // 205: checkcast net/minecraft/class_151
      // 208: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20b: athrow
      // 20c: bipush 0
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: istore 0
      // 211: iload 0
      // 212: aload 3
      // 213: ifnonnull 25a
      // 216: sipush 8752
      // 219: ldc2_w 5519320631639775474
      // 21c: lload 1
      // 21d: lxor
      // 21e: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: bipush 1
      // 224: dup
      // 225: pop2
      // 226: if_icmple 24a
      // 229: goto 239
      // 22c: ldc2_w 5651783067275584334
      // 22f: lload 1
      // 230: pop2
      // 231: pop2
      // 232: checkcast net/minecraft/class_151
      // 235: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 238: athrow
      // 239: sipush 15409
      // 23c: ldc2_w 8096785588151551734
      // 23f: lload 1
      // 240: lxor
      // 241: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: bipush 1
      // 247: dup
      // 248: pop2
      // 249: istore 0
      // 24a: iload 0
      // 24b: i2d
      // 24c: ldc2_w 10.0
      // 24f: ddiv
      // 250: ldc2_w 5648979638631484049
      // 253: lload 1
      // 254: pop2
      // 255: pop2
      // 256: invokestatic java/lang/Math.ceil (D)D
      // 259: d2i
      // 25a: istore 5
      // 25c: iload 0
      // 25d: aload 3
      // 25e: ifnonnull 2e5
      // 261: ifne 2be
      // 264: goto 274
      // 267: ldc2_w 5651783067275584334
      // 26a: lload 1
      // 26b: pop2
      // 26c: pop2
      // 26d: checkcast net/minecraft/class_151
      // 270: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 273: athrow
      // 274: ldc2_w 5649603403314960158
      // 277: lload 1
      // 278: pop2
      // 279: pop2
      // 27a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 27d: ldc2_w 5652812141366401368
      // 280: lload 1
      // 281: pop2
      // 282: pop2
      // 283: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 286: ldc2_w 5652324980835108169
      // 289: lload 1
      // 28a: pop2
      // 28b: pop2
      // 28c: invokevirtual net/minecraft/class_636.method_2908 ()Z
      // 28f: aload 3
      // 290: ifnonnull 2e5
      // 293: goto 2a3
      // 296: ldc2_w 5651783067275584334
      // 299: lload 1
      // 29a: pop2
      // 29b: pop2
      // 29c: checkcast net/minecraft/class_151
      // 29f: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a2: athrow
      // 2a3: ifeq 2be
      // 2a6: goto 2b6
      // 2a9: ldc2_w 5651783067275584334
      // 2ac: lload 1
      // 2ad: pop2
      // 2ae: pop2
      // 2af: checkcast net/minecraft/class_151
      // 2b2: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b5: athrow
      // 2b6: bipush 3
      // 2b7: bipush 1
      // 2b8: ishr
      // 2b9: dup
      // 2ba: dup
      // 2bb: pop2
      // 2bc: istore 5
      // 2be: iload 4
      // 2c0: sipush 32157
      // 2c3: ldc2_w 6599356891308541788
      // 2c6: lload 1
      // 2c7: lxor
      // 2c8: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: bipush 1
      // 2ce: dup
      // 2cf: pop2
      // 2d0: iload 5
      // 2d2: imul
      // 2d3: iadd
      // 2d4: sipush 32157
      // 2d7: ldc2_w 6599356891308541788
      // 2da: lload 1
      // 2db: lxor
      // 2dc: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: isub
      // 2e5: ireturn
      // 2e6: ldc2_w 5649603403314960158
      // 2e9: lload 1
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ef: ldc2_w 5650201521989038393
      // 2f2: lload 1
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2f8: ldc2_w 5652266026139656383
      // 2fb: lload 1
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: invokevirtual net/minecraft/class_1657.method_68878 ()Z
      // 301: aload 3
      // 302: ifnonnull 338
      // 305: ifeq 336
      // 308: goto 318
      // 30b: ldc2_w 5651783067275584334
      // 30e: lload 1
      // 30f: pop2
      // 310: pop2
      // 311: checkcast net/minecraft/class_151
      // 314: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 317: athrow
      // 318: sipush 24788
      // 31b: ldc2_w 4190623637318031890
      // 31e: lload 1
      // 31f: lxor
      // 320: invokedynamic z (IJ)I bsm=org/rusherhack/client/impl/C_CEC10E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: bipush 1
      // 326: dup
      // 327: pop2
      // 328: ireturn
      // 329: ldc2_w 5651783067275584334
      // 32c: lload 1
      // 32d: pop2
      // 32e: pop2
      // 32f: checkcast net/minecraft/class_151
      // 332: invokestatic org/rusherhack/client/impl/C_CEC10E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 335: athrow
      // 336: iload 4
      // 338: ireturn
   }

   static {
      l();
      long var11 = e ^ 129656754168927L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "Q7\u008cn \u009d\u0093¨?¦\u0086_kekN`ñ\u001bgkmi>\u009a\u0018SUfÃñ\u0099\u0010ã\u00947 ³«\u008aH¼Äß´\u000b\u000eÜ%P\u0016Y\u0083n;{_åóü>\u0001\u0010`ú4Å\u000bKðÃ¢Hö>®¼áýâû7'Î\u001f\u008fPp93ÅÐë( \u009aeXÞ\u001b«ÿÓ\u0099\u0094« -\u0000\u0004ö©±\u0080vÇ¿Æ\u009cÚû\u000bê»VQx\u001b\u009a\u0017 5Nm&\u007fp¸`\u001dx\n\u0083§g¸½·¾ò§dÆëõ½V}ú2²\u0015º";
      int var19 = "Q7\u008cn \u009d\u0093¨?¦\u0086_kekN`ñ\u001bgkmi>\u009a\u0018SUfÃñ\u0099\u0010ã\u00947 ³«\u008aH¼Äß´\u000b\u000eÜ%P\u0016Y\u0083n;{_åóü>\u0001\u0010`ú4Å\u000bKðÃ¢Hö>®¼áýâû7'Î\u001f\u008fPp93ÅÐë( \u009aeXÞ\u001b«ÿÓ\u0099\u0094« -\u0000\u0004ö©±\u0080vÇ¿Æ\u009cÚû\u000bê»VQx\u001b\u009a\u0017 5Nm&\u007fp¸`\u001dx\n\u0083§g¸½·¾ò§dÆëõ½V}ú2²\u0015º"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = e(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     n = var20;
                     o = new String[6];
                     s = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "\u0002\u0085Ûü¶E\u0087ís'©i\u009bòïT9§}Þ\u001d\u001fý·\u001cå°çq\u0086á\u0083>õtm£4;\u007f\u0097ê\u001ez\u009fí\u0010\u008d";
                     int var5 = "\u0002\u0085Ûü¶E\u0087ís'©i\u009bòïT9§}Þ\u001d\u001fý·\u001cå°çq\u0086á\u0083>õtm£4;\u007f\u0097ê\u001ez\u009fí\u0010\u008d"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)((int)(var8 >>> 56)),
                                 (byte)((int)(var8 >>> 48)),
                                 (byte)((int)(var8 >>> 40)),
                                 (byte)((int)(var8 >>> 32)),
                                 (byte)((int)(var8 >>> 24)),
                                 (byte)((int)(var8 >>> 16)),
                                 (byte)((int)(var8 >>> 8)),
                                 (byte)((int)var8)
                              }
                           );
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    q = var6;
                                    r = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¿ E\u0081*17Fùî(>9Ü¸æ";
                                 var5 = "¿ E\u0081*17Fùî(>9Ü¸æ".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u001e\u009f\u009d\u00184 X,C©ï4\u009fé\u0091ft\u007f|w\u001aX\u0099+\u0010\u0098êP-¬\u0082·û}ê  ª}Àæ";
                  var19 = "\u001e\u009f\u009d\u00184 X,C©ï4\u009fé\u0091ft\u007f|w\u001aX\u0099+\u0010\u0098êP-¬\u0082·û}ê  ª}Àæ".length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11153;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_CEC10E", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CEC10E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29886;
      if (r[var3] == null) {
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
         long var5 = q[var3];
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
         Object[] var9 = (Object[])s.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_CEC10E", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         r[var3] = var15;
      }

      return r[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CEC10E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 27;
               case 2 -> 53;
               case 3 -> 28;
               case 4 -> 61;
               case 5 -> 18;
               case 6 -> 5;
               case 7 -> 46;
               case 8 -> 54;
               case 9 -> 20;
               case 10 -> 13;
               case 11 -> 34;
               case 12 -> 47;
               case 13 -> 49;
               case 14 -> 56;
               case 15 -> 0;
               case 16 -> 57;
               case 17 -> 7;
               case 18 -> 16;
               case 19 -> 26;
               case 20 -> 44;
               case 21 -> 24;
               case 22 -> 32;
               case 23 -> 29;
               case 24 -> 43;
               case 25 -> 42;
               case 26 -> 52;
               case 27 -> 38;
               case 28 -> 11;
               case 29 -> 50;
               case 30 -> 58;
               case 31 -> 10;
               case 32 -> 60;
               case 33 -> 15;
               case 34 -> 25;
               case 35 -> 9;
               case 36 -> 23;
               case 37 -> 19;
               case 38 -> 63;
               case 39 -> 51;
               case 40 -> 21;
               case 41 -> 8;
               case 42 -> 14;
               case 43 -> 59;
               case 44 -> 1;
               case 45 -> 33;
               case 46 -> 36;
               case 47 -> 55;
               case 48 -> 39;
               case 49 -> 4;
               case 50 -> 22;
               case 51 -> 62;
               case 52 -> 45;
               case 53 -> 40;
               case 54 -> 37;
               case 55 -> 30;
               case 56 -> 35;
               case 57 -> 41;
               case 58 -> 2;
               case 59 -> 17;
               case 60 -> 12;
               case 61 -> 3;
               case 62 -> 48;
               default -> 31;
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

            w[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      v[0] = "NEG\rY<NEPQU3T\u000ePOU&S\u007f\u0000\u0017\fc";
      v[1] = "\t#K2\u0003\u007f\t#\\n\u000fp\u0013h\\p\u000fe\u0014\u0019\t$X$";
      v[2] = "r\u001eV5(\u0000r\u001eAi$\u000fhUAw$\u001ao$\u0015/s";
      v[3] = "\u000ediX\u001c\u0002\u000ed~\u0004\u0010\r\u0014/~\u001a\u0010\u0018\u0013^,DH\\";
      v[4] = boolean.class;
      w[4] = "java/lang/Boolean";
      v[5] = "\u001fN&+q=\u001fN1w}2\u0005\u00051i}'\u0002ta4,";
      v[6] = "\u0004,~\"V*\u0004,i~Z%\u001egi`Z0\u0019\u0016<?\r";
      v[7] = "[Tt'\u0014BP[ehwOE]";
      v[8] = double.class;
      w[8] = "java/lang/Double";
      v[9] = "K.e#>~W4g\u007f$jG7,n#yArqh8\u007fM2e#\u001fnP(kc+";
      v[10] = "*2W71I!=FxPG*6B\"";
      v[11] = "y\u00031#Q?y\u0003&\u007f]0cH&a]%d9t>\fo";
      v[12] = float.class;
      w[12] = "java/lang/Float";
      v[13] = "N^GD2\u0010RDE\u0018(\u0004BG\u000e\t,\fDBTD)\bQ@\u000eԞ";
      v[14] = "_a1>=Z_a&b1UE*&|1@B[t%a";
      v[15] = " Dl`\u0006P+K}/jS%I\u007f`F";
      v[16] = int.class;
      w[16] = "java/lang/Integer";
      v[17] = "\u001c'-\u0018\u007f\u001a\u0000=/De\u000e\u0010>dUb\u001d\u0016{9Sy\u001b\u001a;-\u0018O\u0000\u001c9/Wc<\u0016!>_c\b";
      v[18] = "Dmi\u001b\u0002JXwkG\u0018^Ht V\u001cVNqz\u001b\u0011OB1IY\u001f]Js}";
      v[19] = "atb@\u0002\u0017}n`\u001c\u0018\u0003mm+\r\u001c\u000bkhq@\u0019\u000f~j+ы";
      v[20] = "HbRx{&a[Nbyz{O^a2k|\\X$omgZTd{&@KI~uft\u0015";
      v[21] = "^\\@4?\u0015BFBh%\u0001RE\ty\"\u0012T\u0000T\u007f9\u0014X@@4\b\u000eDCt\u007f9\u0014X@@";
      v[22] = "/m(%j\u001c3w*yp\b#taht\u0000%q;%q\u00040saè";
      v[23] = "Y\u0002\u000b\n/^E\u0018\tV5JU\u001bBG1BS\u001e\u0018\n4FF\u001cBȂ";
      v[24] = "lXZ#4\u001fpBX\u007f.\u000b`A\u0013n*\u0003fDI#'\u001aj\u0004Oh(\u000efX\u0013D\u0014\u000fmNX\u007f'\boO\u000fI";
      v[25] = "+a9T/\u001f7{;\b5\u000b'xp\u00191\u0003!}*T<\u001a-=,\u001f3\u000e!ap3\u000f\u000f*w;\b8\u0018vW";
      v[26] = "\u0006\u0000\u0005PDm\u001a\u001a\u0007\f^y\n\u0019L\u001dZq\f\u001c\u0016PWh\u0000\\\u0017\n_t\u001a\\2\u0012Wa\f\u00007\n_t\u001a";
      v[27] = "\u0019SIrI0\u0007[S=+,\u0000F";
      v[28] = "1w0;%Q3iyX.J,l/&7\f8V#t,U";
      v[29] = "V2\u0007\u00104|]=\u0016_IdN:\u001f\u0016";
      v[30] = "hS+,\u001e\u001fhS<p\u0012\u0010r\u0018<n\u0012\u0005uin2GG";
      v[31] = "D{\u007f\"6\u0002Xa}~,\u0016Hb6o(\u001eNgl\"%\u0007B'ji*\u0013N{6^!\u0019OljO+\u0019_l`x";
      v[32] = "\u000f.{7BY\u000f.lkNV\u0015eluNC\u0012\u0014<*\u001d";
      v[33] = "j03h$\tv*14>\u001df)z%:\u0015`, h?\u0011u.z՜";
      v[34] = "H\u0006\u001aw{nH\u0006\r+waRM\r5wtU<_n/>";
      v[35] = "tShQn=hIj\rt)xJ!\u001cp!~O{Q}8r\u000f}\u001ar,~S!\u0019s&o\u000fF9s&osj\u0011x-iD}";
      v[36] = "&E\"@Wi8M8\u000f0h)V5U\u0016n";
      v[37] = "\u0015Y*I\u0001+\u0015Y=\u0015\r$\u000f\u0012=\u000b\r1\bcmU[";
      v[38] = void.class;
      w[38] = "java/lang/Void";
      v[39] = "]=Q'z|A'S{`hQ$\u0018jd`W!B'iy[aPli}G=S'`|Va~|lL^*[lf}";
      v[40] = "\u0007Y\u0014v\u000bz\u001bC\u0016*\u0011n\u000b@];\u0015f\rE\u0007v\u0018\u007f\u0001\u0005\u0006,\u0010c\u001b\u0005:,\u001cb=_\u001a4\n";
      v[41] = "Z'nwtss\u001ermv/i\nbn=>n\u0019d+`8u\u001fhktsR\u000euqz3fP";
      v[42] = "29\t\u0000+\f.#\u000b\\1\u0018> @M6\u000b8e\u001bZ0\u0015.e#O-\u0011\b?\u0007B*";
      v[43] = "5lm\u000bit+dwD!t1no\u0003(oqOt\u0005+d>cH\u001f7q3d~\u0018";
      v[44] = "v#P|Toj9R N{z:\u00191Ih|\u007fQ7Gnl#R|o\\|0C'T\u007fZ>Y4O}l#V0J\u007f";
      v[45] = "e:E5qrL\u0003Y/s.V\u0017I,8?Q\u0004Oie9J\u0002C)qrm\u0013^3\u007f2YM";
      v[46] = "i6$\u0011PDu,&MJPe/m\\NXc*7\u0011CAoj%ZCEs6&\u0011A^k)\"QF\u001fg6$\u0011g_e,\"QVcc\"&MG_e!";
      v[47] = "{w\u0002?b)hj\u0007~\t4yze#o7y|R4\t;i?V3t=dvDN";
      v[48] = "u\u0002\u0010\r\u007fS+[\u0010G\u001f\\'\b+Jun&\u0018\fVyZ0d\u000eXnLwY\u000f\\t^K\u001d\u001cKdH)\r\u000eT|5";
      v[49] = "\f{\u000f\u0006\u0015\fVk]\u0017uXX|\u0004\u001c\u0019j\b0YGu\u0007P}\u001f\u0014\f\\\t9\u0006{";
      v[50] = "'tQl_J!)A52Z-/B;uJD!P/\rB}7^mY$'tQl_J!)A52";
      v[51] = "J{miP'\u0010k?x0s\u001e|fs\\AM06+\u0000\u0016Hkb*Vq\u0019\u007faq0";
      v[52] = "E_\f/\u000et\u001bVM\"|~\u0014F\u00149\u0010LC\u000bLn| \u0012^J8\u001bq\u0006]\u0011^";
      v[53] = "T_\"j\u00147\n\u0006\" t>\u0007E\u001c9\u0010,\u00079}`\u001fnV\b-2\u001a6j";
      v[54] = "\u001c\u0011\u0011\n\fU\tA\u000e\u0018wY\u0015\u0000\u0017\u000e\u001bkD@GWwV\u0017\u0005H\u000fN@\u0019G\u001ci";
      v[55] = "\"\u001ct\u001cG\u000e2\u0012~X97L\u0010q@\u0002\u0019%\u0000\u007fJF";
      v[56] = "4W\u000eAf\u001b$Y\u0004\u0005\u0018#Z[\u000b\u001d#\f3K\u0005\u0017g";
      v[57] = "N\u0007)i<\\V\u0003fc\u0000UP\bnsaQQassiJA\u0001&~r[*";
      v[58] = "\u0018i,s~sDsy}\u0012a\u0012eKoho\u0019vOr~r\u001f\u0019s,|4\u0012wuqlm\u007f$sy~b\u0019`r(u\u000e";
      v[59] = "\u0007B\"MZEDF5G$D]P<Ds\u0013\u0003\u0003a(\u0018ODL*GFF\u0005A";
      v[60] = "\u0003\u0002\u0010#G9QGH#)1^BH6E\u0003\r\u0006\u0016j)dM]Z4N1Z\u0006EQ";
      v[61] = "\u000ejnuf?[gud\r:\u0006vgba\bV3;>4_\u00125~`so\u00123}b\r9\rxm?ge\u0012u?\u0005g0\u00125a<q>Pa\u0007ob&Tl>yld\u0000\n~iq$\u0016hn{n<k";
      v[62] = "?Wp0k\u001d9V&d\u0002G1I\u007flkK\bG\u007f|o-mE\u007f?dJ<Q|d\u0002";
      v[63] = "63uAl1-4p[U=(`hK);.\rj\u001a.357c\u0018?6T";
      v[64] = "uc%29Z~kihUѲDneh;H)d&\"(";
      v[65] = "wbd\tZ>s-'\u0010d8d0:\u000e\u0018/s\u00046\t\u0018#o0 u\u001a-x&gH\u001b)b4[\f\b>r\"9\u001c\u001a!j_";
      v[66] = "L)F\u0002;R\u00103\u0013\fWCQ0\u00059+UJ?\u0015b4\u0010Ec\u0017\f2MU:z_4EG5\u001c\u001b5\u0014LYG\u0001=CG?\u0003\u0000lH+3\u0015\u001bhI\u0012%\u001bY</\u0016:\u0010\u000e;IR;A\u0005W";
      v[67] = "o\u000flgz`0Te`E:3R\fw*&mR5a$d94fr<`4\rp|~4R^cdz9kHm&._";
      v[68] = "{l\u0010IYpkb\u001a\r'tls\u001e\u0016\\\u0019*>\u001cM\u001b(zl\u0019\u0015'\"~jI\u0014@sji\u0012r";
      v[69] = "[x\u001f\"\u007f9@u\u001a4@~$v\u001f#z?JpB3#RG*Nw-<Aw^.@";
      v[70] = "RtSj_lVd\u0004*1nEh$3W}ry\f8\\{Enj3A=Hx\u0017o[hF\u0014";
      v[71] = "\u001a0M\fby\u001e \u001aL\fo\r,/Nen\u001c\u0001t\u000fo~\f<\u0012Kn/\u0007P\r^po\u001d2\u001dLow`";
      v[72] = "\u00117\u0003\u0013\u0000M\u001c%]h\u0000\u0017\u001c\"\u000e?WKL\u007f]hWO\u0017v\u0006\u0003\u001c\tI\u007f";
      v[73] = "'\\7T&J!]a\u0000O\u0004'A!\b\b\u0014N\u001e7\u0001q\u001c)O#\u0002*z'\\7T&J!]a\u0000O";
      v[74] = "\u000e5,?=X\u00161c5\u0001F\r(~EcN\u00031p$>[\u0005?\u0013";
      v[75] = "[\u001d\u0018[U=\u0007\u0002\u0015\to2P\u0007\nV\u0003\u0000\u0002JQ\u000fo=R\u0002UWV+\\@\u00011";
      v[76] = "B\u0015L6y\u0013I\u001d\u0000l\u0015\u0017sC\u0000'rA\u001e\u001d\u001e+x}B\u0000\u00020)\u0010\u001c\u001e\u000e:\u0015";
      v[77] = "VWcd\u001b\"\u0013K4;|<AW\u001f%\u0006:FJ79\u0000\",M5*\u0016iF\u0011*'DS\u001cU0*\u00194IBk5|";
      v[78] = "\u0002-\u0007<\u0004\u001cA)\u00106z\u0016T.\u001d>\u0016$\u0003hCiAs]?\u001b:\u0001\u001aHo\u0004(z";
      v[79] = "Pw(J\u0014{\ngz[t/\u0004p#P\u0018\u001dT2}\u0006t \u0006u|QM6\b7(7";
      v[80] = "xH9<T_h\u0013~-&6Z/O\u001b`2^:IVIS*\u001fvgY\bm\u000e";
      v[81] = "\u0019Akl\n@DTmbiY\u0006JbK\u0000]\u0001Pr\u000e\u000bQ\u0012SaoVD\u0014]\u0002";
      v[82] = "#\u0006\u0016_Hd3]QN:\u0012\u0002u+Z\u0007h&I\u001aJ\\/7";
      v[83] = "9/G0\"\u00069zI2O˫U<D>6Uh=@$$i";
      v[84] = "L\u001dCAoZ@\u0013K\u0019\tU@\u0001i]l]W&\\NbYV}B\u0019nY\u0014\u0010Y\u001ekC-";
      v[85] = "no\fM\u0001e3z\nCb|kg F\u001e~moeM\u0012mn|\u0004\u0010\u0007k`\u001f";
      v[86] = "yx<\u0011+C:|+\u001bUB#j\"\u0018\u0002\u0015}=ztlW)z&E6G{k";
      v[87] = "\u001fu\u00113f'\u0017pSk\u0003ĩy|L|i\u007f\u0013 Sq;E\u0013uS1e|\u0005{\u0011e\u0003";
      v[88] = "l9\u0003=\u0000ue;\u00128a)yq\u0004R^\u007f\u007f>Dc\u000e-zfx";
      v[89] = "bm1\t\\Fie}S0ÝS7l\u0002\\D5smSW";
      v[90] = "l\u0017z\u0007\n\u0018g\u001f6]fҰ]\u001a+\u001fY\u0010d\f%]\rv";
      v[91] = "'fLVDm-%\u0006E8{ d)YCa'y\u0013YDqMd\u0007]\u0003or \u0007HR\u0000'fLVDm-%\u0006E8";
      v[92] = "$\u0018,T\u0004qv]tTjyyXtA\u0006K)\u001b,\u0017j'\u007f@*@\rvkCq&";
      v[93] = "\b\u0017>\u000657\u0018Ly\u0017Gk\u001eWj\b<\u0006X\u001ahS{7\bHm\u000bG=\fN=\n l\u0018Mfl";
      v[94] = "a\u000eP'\u0013|;\u001e\u00026s(5\t[=\u001f\u001aeJ\u0004esta\u0013\u000b>\u0018?'M\u0002ZH&<K]=\u00192?\u0010;";
      v[95] = "fMJF\u0017`oO[Cv:w\u000ewD\u0006&\u001eNZMH<y\u001fNN\u0013Z";
      v[96] = "\u0002:/L\u0018r\t2c\u0016tί37o\u0016\u001a`^=,\\\t";
      v[97] = "62\\#N-u6K)0,l B*g{2r\u001cFI}t(XvI{w*";
      v[98] = "F\u0001x\u001dv1\u001c\u0011*\f\u0016e\u0012\u0006s\u0007zWBE/P\u0016j\u0010\u0003,\u0006/|\u001eAx`";
      v[99] = "\u0004\u0015\u0018\u007f\u0001-\u000f\u001dT%mһ5\u001c\u001bw\u0014)\r\rKn\u0000";
      v[100] = "\u0010i?bZfO26ee2@3;\u0018X:G>3~\u001c;\u00165_%\u00063A>9a\u0007bJR";
      v[101] = ";\fLZ\u0013g0\u0004\u0000\u0000\u007fǹ\n\u0005OR\u0006c2\u0014\u001fK\u0012";
      v[102] = "(&.\u0001-\u0003}+5\u0010F\u0006 :'\u0016*4p\u007f{Kyc+ 5\u001b|\tw?8IF\t\"?x\u0017\u007f\u001f,},q,\f4y!H:\u0002v-G\b*\u001f6;%\u00188\u0000.F";
      v[103] = "8\u0010\u0011ow4<\u0000F/\u0019\"/\fd<b28\u0011P-x>$pKnwc/\u001eM3g:B\tD-b$ \u0019V2zY";
      v[104] = "(xI<8PlnN'A\rTp\r.{L:vP>\"!7,\\z,O1qL#A";
      v[105] = "\u0006y\u0014\u000eW\bZf\u0019\\m\u0007\rc\u0006\u0003\u00015_.X\\mY\u000b{X\u0002\n\b\u001fx\u0003d";
      v[106] = ">?E6\u001c\tb Hd&\u00065%W;J4gh\u000em&\t7 \b:\u001f\u001f9b\\\\";
      v[107] = "51\u0012\t\u000b. a\r\u001bp\"< \u0014\r\u001c\u0010maLPp->%K\fI;0g\u001fj";
      v[108] = "^B%.K&ZRrn%0I^GlL1Xr\u001c-F!HNziGpC\"e|Y0Y@unF($";
      v[109] = "09).\u007f$:1vl\u0012'0^+jh'%1hn\u007f-";
      v[110] = "`EL'\u0015h<_\u0019)yzjI> \u001fiGX\u0011(\u0019i\u0007\b\u0013-\u0015yaL\u0012|\u001e\u0015";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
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
               var12 = T(734444441136996L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(734444441136996L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     v[var4] = var19;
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
               var23 = T(734444441136996L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 200 && var8 != 'Q' && var8 != 't') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite p(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CEC10E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
