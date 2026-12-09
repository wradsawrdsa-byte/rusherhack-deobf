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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_3CE849 extends ToggleableModule {
   private int v;
   private final NumberSetting<Float> ï;
   private final BooleanSetting M;
   private final BooleanSetting ψ;
   private final BooleanSetting Ս;
   private final NumberSetting<Integer> ճ;
   private final BooleanSetting Ȃ;
   private final BooleanSetting œ;
   private final NumberSetting<Float> S;
   private final BooleanSetting ň;
   private final NumberSetting<Integer> Υ;
   private final NumberSetting<Integer> Ʌ;
   private final NumberSetting<Integer> À;
   private static final long a = C_D10D50.a(-1518388336092918400L, 7177114128366080036L, MethodHandles.lookup().lookupClass()).a(43048737904527L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[104];
   private static final String[] k = new String[104];

   @Subscribe(
      priority = -69
   )
   private void ʘ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_3CE849.a J
      // 003: ldc2_w 35426030669904
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -7536952757760336691
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 014: ldc2_w -7534093522302961353
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w -7531253827692160753
      // 020: lload 2
      // 021: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -7538398364743065632
      // 029: lload 2
      // 02a: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 0
      // 030: astore 4
      // 032: aload 5
      // 034: aload 0
      // 035: ldc2_w -7532018882249166349
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_2338
      // 03e: invokevirtual org/rusherhack/client/impl/Module_3CE849.ϓ (Lnet/minecraft/class_2338;)Z
      // 041: aload 4
      // 043: ifnonnull 0f6
      // 046: ifeq 0d6
      // 049: goto 059
      // 04c: ldc2_w -7534019168354534796
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ldc2_w -7534093522302961353
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 062: ldc2_w -7531253827692160753
      // 065: lload 2
      // 066: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w -7537736738375555549
      // 06e: lload 2
      // 06f: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: aload 4
      // 076: ifnonnull 0f6
      // 079: goto 089
      // 07c: ldc2_w -7534019168354534796
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: ifeq 0d6
      // 08c: goto 09c
      // 08f: ldc2_w -7534019168354534796
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: aload 5
      // 09e: dup
      // 09f: ldc2_w -7530019907930462669
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: getfield org/rusherhack/client/impl/Module_3CE849.Υ Lorg/rusherhack/core/setting/NumberSetting;
      // 0a8: ldc2_w -7537356892166260045
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b1: checkcast java/lang/Integer
      // 0b4: ldc2_w -7530843690505958792
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual java/lang/Integer.intValue ()I
      // 0bd: ldc2_w -7531462961181774530
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: putfield org/rusherhack/client/impl/Module_3CE849.v I
      // 0c6: goto 0d6
      // 0c9: ldc2_w -7534019168354534796
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: aload 5
      // 0d8: ldc2_w -7532168042741427230
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getfield org/rusherhack/client/impl/Module_3CE849.ψ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e1: ldc2_w -7537356892166260045
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ea: checkcast java/lang/Boolean
      // 0ed: ldc2_w -7537003247602190798
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f6: aload 4
      // 0f8: ifnonnull 194
      // 0fb: ifeq 174
      // 0fe: goto 10e
      // 101: ldc2_w -7534019168354534796
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: ldc2_w -7534093522302961353
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 117: ldc2_w -7531253827692160753
      // 11a: lload 2
      // 11b: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w -7530506184198284262
      // 123: lload 2
      // 124: invokedynamic À (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aload 5
      // 12b: ldc2_w -7530591032439886939
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: getfield org/rusherhack/client/impl/Module_3CE849.À Lorg/rusherhack/core/setting/NumberSetting;
      // 134: ldc2_w -7537356892166260045
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13d: checkcast java/lang/Integer
      // 140: ldc2_w -7530843690505958792
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual java/lang/Integer.intValue ()I
      // 149: i2f
      // 14a: fcmpg
      // 14b: aload 4
      // 14d: ifnonnull 194
      // 150: goto 160
      // 153: ldc2_w -7534019168354534796
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast net/minecraft/class_151
      // 15c: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15f: athrow
      // 160: ifge 174
      // 163: goto 173
      // 166: ldc2_w -7534019168354534796
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: return
      // 174: aload 5
      // 176: aload 4
      // 178: ifnonnull 199
      // 17b: ldc2_w -7531462961181774530
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: getfield org/rusherhack/client/impl/Module_3CE849.v I
      // 184: goto 194
      // 187: ldc2_w -7534019168354534796
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: ifle 1b3
      // 197: aload 5
      // 199: dup
      // 19a: ldc2_w -7531462961181774530
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: getfield org/rusherhack/client/impl/Module_3CE849.v I
      // 1a3: bipush 5
      // 1a4: bipush 2
      // 1a5: ishr
      // 1a6: dup
      // 1a7: dup
      // 1a8: pop2
      // 1a9: isub
      // 1aa: ldc2_w -7531462961181774530
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: putfield org/rusherhack/client/impl/Module_3CE849.v I
      // 1b3: aconst_null
      // 1b4: astore 12
      // 1b6: ldc2_w 9999.0
      // 1b9: dstore 7
      // 1bb: aload 5
      // 1bd: aload 0
      // 1be: ldc2_w -7532018882249166349
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast net/minecraft/class_2338
      // 1c7: invokevirtual org/rusherhack/client/impl/Module_3CE849.ϓ (Lnet/minecraft/class_2338;)Z
      // 1ca: aload 4
      // 1cc: ifnonnull 1ed
      // 1cf: ifeq 1e9
      // 1d2: goto 1e2
      // 1d5: ldc2_w -7534019168354534796
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast net/minecraft/class_151
      // 1de: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e1: athrow
      // 1e2: aload 0
      // 1e3: dup
      // 1e4: astore 12
      // 1e6: goto 405
      // 1e9: bipush 1
      // 1ea: dup
      // 1eb: dup
      // 1ec: pop2
      // 1ed: dup
      // 1ee: istore 9
      // 1f0: aload 5
      // 1f2: ldc2_w -7531012017918089887
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: getfield org/rusherhack/client/impl/Module_3CE849.ճ Lorg/rusherhack/core/setting/NumberSetting;
      // 1fb: ldc2_w -7537356892166260045
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 204: checkcast java/lang/Integer
      // 207: ldc2_w -7530843690505958792
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: invokevirtual java/lang/Integer.intValue ()I
      // 210: if_icmpgt 403
      // 213: aload 4
      // 215: ifnonnull 7b1
      // 218: aload 5
      // 21a: ldc2_w -7534243925887125006
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: getfield org/rusherhack/client/impl/Module_3CE849.Ʌ Lorg/rusherhack/core/setting/NumberSetting;
      // 223: ldc2_w -7537356892166260045
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22c: checkcast java/lang/Integer
      // 22f: ldc2_w -7530843690505958792
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: invokevirtual java/lang/Integer.intValue ()I
      // 238: ineg
      // 239: dup
      // 23a: istore 10
      // 23c: aload 5
      // 23e: ldc2_w -7534243925887125006
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: getfield org/rusherhack/client/impl/Module_3CE849.Ʌ Lorg/rusherhack/core/setting/NumberSetting;
      // 247: ldc2_w -7537356892166260045
      // 24a: lload 2
      // 24b: pop2
      // 24c: pop2
      // 24d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 250: checkcast java/lang/Integer
      // 253: ldc2_w -7530843690505958792
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: invokevirtual java/lang/Integer.intValue ()I
      // 25c: if_icmpgt 3fb
      // 25f: aload 5
      // 261: ldc2_w -7534243925887125006
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: getfield org/rusherhack/client/impl/Module_3CE849.Ʌ Lorg/rusherhack/core/setting/NumberSetting;
      // 26a: ldc2_w -7537356892166260045
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 273: checkcast java/lang/Integer
      // 276: ldc2_w -7530843690505958792
      // 279: lload 2
      // 27a: pop2
      // 27b: pop2
      // 27c: invokevirtual java/lang/Integer.intValue ()I
      // 27f: ineg
      // 280: dup
      // 281: aload 4
      // 283: ifnonnull 210
      // 286: goto 296
      // 289: ldc2_w -7534019168354534796
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: checkcast net/minecraft/class_151
      // 292: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 295: athrow
      // 296: istore 11
      // 298: aload 5
      // 29a: ldc2_w -7534243925887125006
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: getfield org/rusherhack/client/impl/Module_3CE849.Ʌ Lorg/rusherhack/core/setting/NumberSetting;
      // 2a3: ldc2_w -7537356892166260045
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2ac: checkcast java/lang/Integer
      // 2af: ldc2_w -7530843690505958792
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: invokevirtual java/lang/Integer.intValue ()I
      // 2b8: if_icmpgt 3f3
      // 2bb: aload 0
      // 2bc: iload 10
      // 2be: ineg
      // 2bf: iload 9
      // 2c1: ineg
      // 2c2: iload 11
      // 2c4: ineg
      // 2c5: ldc2_w -7530876228209070025
      // 2c8: lload 2
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 2ce: dup
      // 2cf: astore 6
      // 2d1: iload 9
      // 2d3: ldc2_w -7536818945261051180
      // 2d6: lload 2
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: invokevirtual net/minecraft/class_2338.method_10086 (I)Lnet/minecraft/class_2338;
      // 2dc: ldc2_w -7538335712695553249
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: checkcast net/minecraft/class_2382
      // 2e5: invokestatic org/rusherhack/client/C_B160FD.T (Lnet/minecraft/class_2382;)F
      // 2e8: f2d
      // 2e9: dup2
      // 2ea: dstore 13
      // 2ec: dload 7
      // 2ee: dcmpg
      // 2ef: aload 4
      // 2f1: ifnonnull 3f8
      // 2f4: aload 4
      // 2f6: ifnonnull 3f0
      // 2f9: goto 309
      // 2fc: ldc2_w -7534019168354534796
      // 2ff: lload 2
      // 300: pop2
      // 301: pop2
      // 302: checkcast net/minecraft/class_151
      // 305: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 308: athrow
      // 309: ifge 3eb
      // 30c: goto 31c
      // 30f: ldc2_w -7534019168354534796
      // 312: lload 2
      // 313: pop2
      // 314: pop2
      // 315: checkcast net/minecraft/class_151
      // 318: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31b: athrow
      // 31c: aload 5
      // 31e: aload 6
      // 320: ldc2_w -7532018882249166349
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: checkcast net/minecraft/class_2338
      // 329: invokevirtual org/rusherhack/client/impl/Module_3CE849.ϓ (Lnet/minecraft/class_2338;)Z
      // 32c: aload 4
      // 32e: ifnonnull 3f0
      // 331: goto 341
      // 334: ldc2_w -7534019168354534796
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: checkcast net/minecraft/class_151
      // 33d: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 340: athrow
      // 341: ifeq 3eb
      // 344: goto 354
      // 347: ldc2_w -7534019168354534796
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: checkcast net/minecraft/class_151
      // 350: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 353: athrow
      // 354: aload 5
      // 356: ldc2_w -7537914177846131638
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: getfield org/rusherhack/client/impl/Module_3CE849.ň Lorg/rusherhack/core/setting/BooleanSetting;
      // 35f: ldc2_w -7537356892166260045
      // 362: lload 2
      // 363: pop2
      // 364: pop2
      // 365: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 368: checkcast java/lang/Boolean
      // 36b: ldc2_w -7537003247602190798
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 374: aload 4
      // 376: ifnonnull 3cb
      // 379: goto 389
      // 37c: ldc2_w -7534019168354534796
      // 37f: lload 2
      // 380: pop2
      // 381: pop2
      // 382: checkcast net/minecraft/class_151
      // 385: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 388: athrow
      // 389: ifeq 3e3
      // 38c: goto 39c
      // 38f: ldc2_w -7534019168354534796
      // 392: lload 2
      // 393: pop2
      // 394: pop2
      // 395: checkcast net/minecraft/class_151
      // 398: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39b: athrow
      // 39c: aload 5
      // 39e: ldc2_w -7534093522302961353
      // 3a1: lload 2
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a7: ldc2_w -7531253827692160753
      // 3aa: lload 2
      // 3ab: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: aload 6
      // 3b2: ldc2_w -7534130562772824912
      // 3b5: lload 2
      // 3b6: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: goto 3cb
      // 3be: ldc2_w -7534019168354534796
      // 3c1: lload 2
      // 3c2: pop2
      // 3c3: pop2
      // 3c4: checkcast net/minecraft/class_151
      // 3c7: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ca: athrow
      // 3cb: ifne 3e3
      // 3ce: aload 4
      // 3d0: ifnull 3eb
      // 3d3: goto 3e3
      // 3d6: ldc2_w -7534019168354534796
      // 3d9: lload 2
      // 3da: pop2
      // 3db: pop2
      // 3dc: checkcast net/minecraft/class_151
      // 3df: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e2: athrow
      // 3e3: aload 6
      // 3e5: astore 12
      // 3e7: dload 13
      // 3e9: dstore 7
      // 3eb: iinc 11 1
      // 3ee: iload 11
      // 3f0: goto 298
      // 3f3: iinc 10 1
      // 3f6: iload 10
      // 3f8: goto 23c
      // 3fb: iinc 9 1
      // 3fe: iload 9
      // 400: goto 1f0
      // 403: aload 12
      // 405: ifnull 7b1
      // 408: aconst_null
      // 409: astore 9
      // 40b: aload 5
      // 40d: ldc2_w -7531614373898402934
      // 410: lload 2
      // 411: pop2
      // 412: pop2
      // 413: getfield org/rusherhack/client/impl/Module_3CE849.Ȃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 416: ldc2_w -7537356892166260045
      // 419: lload 2
      // 41a: pop2
      // 41b: pop2
      // 41c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 41f: checkcast java/lang/Boolean
      // 422: ldc2_w -7537003247602190798
      // 425: lload 2
      // 426: pop2
      // 427: pop2
      // 428: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 42b: ifeq 458
      // 42e: aload 12
      // 430: ldc2_w -7530999584948742883
      // 433: lload 2
      // 434: pop2
      // 435: pop2
      // 436: checkcast net/minecraft/class_2338
      // 439: invokestatic org/rusherhack/client/impl/Module_25BD62.ԥ (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2338;
      // 43c: dup
      // 43d: astore 9
      // 43f: ifnull 458
      // 442: bipush 3
      // 443: bipush 5
      // 444: iand
      // 445: dup
      // 446: dup
      // 447: pop2
      // 448: goto 45c
      // 44b: ldc2_w -7534019168354534796
      // 44e: lload 2
      // 44f: pop2
      // 450: pop2
      // 451: checkcast net/minecraft/class_151
      // 454: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 457: athrow
      // 458: bipush 0
      // 459: bipush 1
      // 45a: dup
      // 45b: pop2
      // 45c: istore 10
      // 45e: new net/minecraft/class_238
      // 461: dup
      // 462: aload 12
      // 464: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 467: astore 11
      // 469: iload 10
      // 46b: ifeq 48a
      // 46e: new net/minecraft/class_238
      // 471: aload 11
      // 473: dup_x1
      // 474: dup
      // 475: pop2
      // 476: dup
      // 477: aload 9
      // 479: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 47c: ldc2_w -7530261448869131797
      // 47f: lload 2
      // 480: pop2
      // 481: pop2
      // 482: checkcast net/minecraft/class_238
      // 485: invokevirtual net/minecraft/class_238.method_999 (Lnet/minecraft/class_238;)Lnet/minecraft/class_238;
      // 488: astore 11
      // 48a: aload 11
      // 48c: ldc2_w -7530529086578076693
      // 48f: lload 2
      // 490: pop2
      // 491: pop2
      // 492: invokevirtual net/minecraft/class_238.method_1005 ()Lnet/minecraft/class_243;
      // 495: astore 6
      // 497: ldc2_w -7534093522302961353
      // 49a: lload 2
      // 49b: pop2
      // 49c: pop2
      // 49d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a0: ldc2_w -7531253827692160753
      // 4a3: lload 2
      // 4a4: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: ldc2_w -7532114369930390330
      // 4ac: lload 2
      // 4ad: invokedynamic À (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: aload 6
      // 4b4: ldc2_w -7537099864680999925
      // 4b7: lload 2
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: getfield net/minecraft/class_243.field_1352 D
      // 4bd: dsub
      // 4be: dstore 13
      // 4c0: ldc2_w -7534093522302961353
      // 4c3: lload 2
      // 4c4: pop2
      // 4c5: pop2
      // 4c6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4c9: ldc2_w -7531253827692160753
      // 4cc: lload 2
      // 4cd: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: ldc2_w -7537294829136616841
      // 4d5: lload 2
      // 4d6: invokedynamic À (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: aload 6
      // 4dd: ldc2_w -7531076908523879968
      // 4e0: lload 2
      // 4e1: pop2
      // 4e2: pop2
      // 4e3: getfield net/minecraft/class_243.field_1350 D
      // 4e6: dsub
      // 4e7: dstore 7
      // 4e9: dload 13
      // 4eb: ldc2_w -7531188739081346648
      // 4ee: lload 2
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: invokestatic java/lang/Math.abs (D)D
      // 4f4: ldc2_w 0.2
      // 4f7: dcmpg
      // 4f8: aload 4
      // 4fa: ifnonnull 55e
      // 4fd: ifge 55d
      // 500: goto 510
      // 503: ldc2_w -7534019168354534796
      // 506: lload 2
      // 507: pop2
      // 508: pop2
      // 509: checkcast net/minecraft/class_151
      // 50c: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50f: athrow
      // 510: dload 7
      // 512: ldc2_w -7531188739081346648
      // 515: lload 2
      // 516: pop2
      // 517: pop2
      // 518: invokestatic java/lang/Math.abs (D)D
      // 51b: ldc2_w 0.2
      // 51e: dcmpg
      // 51f: aload 4
      // 521: ifnonnull 55e
      // 524: goto 534
      // 527: ldc2_w -7534019168354534796
      // 52a: lload 2
      // 52b: pop2
      // 52c: pop2
      // 52d: checkcast net/minecraft/class_151
      // 530: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 533: athrow
      // 534: ifge 55d
      // 537: goto 547
      // 53a: ldc2_w -7534019168354534796
      // 53d: lload 2
      // 53e: pop2
      // 53f: pop2
      // 540: checkcast net/minecraft/class_151
      // 543: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 546: athrow
      // 547: bipush 3
      // 548: bipush 5
      // 549: iand
      // 54a: dup
      // 54b: dup
      // 54c: pop2
      // 54d: goto 561
      // 550: ldc2_w -7534019168354534796
      // 553: lload 2
      // 554: pop2
      // 555: pop2
      // 556: checkcast net/minecraft/class_151
      // 559: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55c: athrow
      // 55d: bipush 0
      // 55e: bipush 1
      // 55f: dup
      // 560: pop2
      // 561: istore 0
      // 562: aload 5
      // 564: ldc2_w -7531825718258029136
      // 567: lload 2
      // 568: pop2
      // 569: pop2
      // 56a: getfield org/rusherhack/client/impl/Module_3CE849.œ Lorg/rusherhack/core/setting/BooleanSetting;
      // 56d: ldc2_w -7537356892166260045
      // 570: lload 2
      // 571: pop2
      // 572: pop2
      // 573: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 576: checkcast java/lang/Boolean
      // 579: ldc2_w -7537003247602190798
      // 57c: lload 2
      // 57d: pop2
      // 57e: pop2
      // 57f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 582: aload 4
      // 584: ifnonnull 651
      // 587: ifeq 650
      // 58a: goto 59a
      // 58d: ldc2_w -7534019168354534796
      // 590: lload 2
      // 591: pop2
      // 592: pop2
      // 593: checkcast net/minecraft/class_151
      // 596: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 599: athrow
      // 59a: iload 0
      // 59b: aload 4
      // 59d: ifnonnull 651
      // 5a0: goto 5b0
      // 5a3: ldc2_w -7534019168354534796
      // 5a6: lload 2
      // 5a7: pop2
      // 5a8: pop2
      // 5a9: checkcast net/minecraft/class_151
      // 5ac: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5af: athrow
      // 5b0: ifne 650
      // 5b3: goto 5c3
      // 5b6: ldc2_w -7534019168354534796
      // 5b9: lload 2
      // 5ba: pop2
      // 5bb: pop2
      // 5bc: checkcast net/minecraft/class_151
      // 5bf: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c2: athrow
      // 5c3: aload 5
      // 5c5: ldc2_w -7531462961181774530
      // 5c8: lload 2
      // 5c9: pop2
      // 5ca: pop2
      // 5cb: getfield org/rusherhack/client/impl/Module_3CE849.v I
      // 5ce: aload 4
      // 5d0: ifnonnull 651
      // 5d3: goto 5e3
      // 5d6: ldc2_w -7534019168354534796
      // 5d9: lload 2
      // 5da: pop2
      // 5db: pop2
      // 5dc: checkcast net/minecraft/class_151
      // 5df: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e2: athrow
      // 5e3: ifgt 650
      // 5e6: goto 5f6
      // 5e9: ldc2_w -7534019168354534796
      // 5ec: lload 2
      // 5ed: pop2
      // 5ee: pop2
      // 5ef: checkcast net/minecraft/class_151
      // 5f2: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f5: athrow
      // 5f6: aload 5
      // 5f8: ldc2_w -7537858588080979584
      // 5fb: lload 2
      // 5fc: pop2
      // 5fd: pop2
      // 5fe: getfield org/rusherhack/client/impl/Module_3CE849.ï Lorg/rusherhack/core/setting/NumberSetting;
      // 601: ldc2_w -7537356892166260045
      // 604: lload 2
      // 605: pop2
      // 606: pop2
      // 607: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 60a: checkcast java/lang/Float
      // 60d: ldc2_w -7532235878087608836
      // 610: lload 2
      // 611: pop2
      // 612: pop2
      // 613: invokevirtual java/lang/Float.floatValue ()F
      // 616: f2d
      // 617: dstore 15
      // 619: dload 7
      // 61b: aload 1
      // 61c: dup_x2
      // 61d: dload 13
      // 61f: dneg
      // 620: dload 15
      // 622: dneg
      // 623: dload 15
      // 625: ldc2_w -7531662680022852119
      // 628: lload 2
      // 629: pop2
      // 62a: pop2
      // 62b: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 62e: ldc2_w -7530384157700021912
      // 631: lload 2
      // 632: pop2
      // 633: pop2
      // 634: invokevirtual org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 637: dneg
      // 638: dload 15
      // 63a: dneg
      // 63b: dload 15
      // 63d: ldc2_w -7531662680022852119
      // 640: lload 2
      // 641: pop2
      // 642: pop2
      // 643: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 646: ldc2_w -7531710738323527659
      // 649: lload 2
      // 64a: pop2
      // 64b: pop2
      // 64c: invokevirtual org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 64f: return
      // 650: iload 0
      // 651: aload 4
      // 653: ifnonnull 684
      // 656: ifeq 7b1
      // 659: goto 669
      // 65c: ldc2_w -7534019168354534796
      // 65f: lload 2
      // 660: pop2
      // 661: pop2
      // 662: checkcast net/minecraft/class_151
      // 665: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 668: athrow
      // 669: aload 5
      // 66b: ldc2_w -7531462961181774530
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: getfield org/rusherhack/client/impl/Module_3CE849.v I
      // 674: goto 684
      // 677: ldc2_w -7534019168354534796
      // 67a: lload 2
      // 67b: pop2
      // 67c: pop2
      // 67d: checkcast net/minecraft/class_151
      // 680: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 683: athrow
      // 684: aload 4
      // 686: ifnonnull 746
      // 689: ifgt 72b
      // 68c: goto 69c
      // 68f: ldc2_w -7534019168354534796
      // 692: lload 2
      // 693: pop2
      // 694: pop2
      // 695: checkcast net/minecraft/class_151
      // 698: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69b: athrow
      // 69c: aload 5
      // 69e: ldc2_w -7534322089249335957
      // 6a1: lload 2
      // 6a2: pop2
      // 6a3: pop2
      // 6a4: getfield org/rusherhack/client/impl/Module_3CE849.M Lorg/rusherhack/core/setting/BooleanSetting;
      // 6a7: ldc2_w -7537356892166260045
      // 6aa: lload 2
      // 6ab: pop2
      // 6ac: pop2
      // 6ad: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6b0: checkcast java/lang/Boolean
      // 6b3: ldc2_w -7537003247602190798
      // 6b6: lload 2
      // 6b7: pop2
      // 6b8: pop2
      // 6b9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6bc: ifeq 715
      // 6bf: goto 6cf
      // 6c2: ldc2_w -7534019168354534796
      // 6c5: lload 2
      // 6c6: pop2
      // 6c7: pop2
      // 6c8: checkcast net/minecraft/class_151
      // 6cb: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6ce: athrow
      // 6cf: aload 1
      // 6d0: dup
      // 6d1: ldc2_w -7534417779511883893
      // 6d4: lload 2
      // 6d5: pop2
      // 6d6: pop2
      // 6d7: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 6da: aload 5
      // 6dc: ldc2_w -7534178680944155520
      // 6df: lload 2
      // 6e0: pop2
      // 6e1: pop2
      // 6e2: getfield org/rusherhack/client/impl/Module_3CE849.S Lorg/rusherhack/core/setting/NumberSetting;
      // 6e5: ldc2_w -7537356892166260045
      // 6e8: lload 2
      // 6e9: pop2
      // 6ea: pop2
      // 6eb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6ee: checkcast java/lang/Float
      // 6f1: ldc2_w -7532235878087608836
      // 6f4: lload 2
      // 6f5: pop2
      // 6f6: pop2
      // 6f7: invokevirtual java/lang/Float.floatValue ()F
      // 6fa: f2d
      // 6fb: dsub
      // 6fc: ldc2_w -7537160095611815740
      // 6ff: lload 2
      // 700: pop2
      // 701: pop2
      // 702: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 705: goto 715
      // 708: ldc2_w -7534019168354534796
      // 70b: lload 2
      // 70c: pop2
      // 70d: pop2
      // 70e: checkcast net/minecraft/class_151
      // 711: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 714: athrow
      // 715: aload 1
      // 716: aload 1
      // 717: dconst_0
      // 718: dup2_x1
      // 719: ldc2_w -7530384157700021912
      // 71c: lload 2
      // 71d: pop2
      // 71e: pop2
      // 71f: invokevirtual org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 722: ldc2_w -7531710738323527659
      // 725: lload 2
      // 726: pop2
      // 727: pop2
      // 728: invokevirtual org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 72b: ldc2_w -7534093522302961353
      // 72e: lload 2
      // 72f: pop2
      // 730: pop2
      // 731: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 734: ldc2_w -7531253827692160753
      // 737: lload 2
      // 738: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73d: ldc2_w -7537736738375555549
      // 740: lload 2
      // 741: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_3CE849.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 746: aload 4
      // 748: ifnonnull 7a3
      // 74b: ifeq 7b1
      // 74e: goto 75e
      // 751: ldc2_w -7534019168354534796
      // 754: lload 2
      // 755: pop2
      // 756: pop2
      // 757: checkcast net/minecraft/class_151
      // 75a: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75d: athrow
      // 75e: aload 5
      // 760: aload 4
      // 762: ifnonnull 7a8
      // 765: goto 775
      // 768: ldc2_w -7534019168354534796
      // 76b: lload 2
      // 76c: pop2
      // 76d: pop2
      // 76e: checkcast net/minecraft/class_151
      // 771: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 774: athrow
      // 775: ldc2_w -7537782549462140383
      // 778: lload 2
      // 779: pop2
      // 77a: pop2
      // 77b: getfield org/rusherhack/client/impl/Module_3CE849.Ս Lorg/rusherhack/core/setting/BooleanSetting;
      // 77e: ldc2_w -7537356892166260045
      // 781: lload 2
      // 782: pop2
      // 783: pop2
      // 784: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 787: checkcast java/lang/Boolean
      // 78a: ldc2_w -7537003247602190798
      // 78d: lload 2
      // 78e: pop2
      // 78f: pop2
      // 790: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 793: goto 7a3
      // 796: ldc2_w -7534019168354534796
      // 799: lload 2
      // 79a: pop2
      // 79b: pop2
      // 79c: checkcast net/minecraft/class_151
      // 79f: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a2: athrow
      // 7a3: ifeq 7b1
      // 7a6: aload 5
      // 7a8: ldc2_w -7531893176992625287
      // 7ab: lload 2
      // 7ac: pop2
      // 7ad: pop2
      // 7ae: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 7b1: return
   }

   private boolean ш(class_1297 var1, class_2338 var2) {
      long var3 = a ^ 90424889072027L;
      class_2338 var6 = var2;

      try {
         long var10000 = -7009017336286777092L;
         long var10 = -7012220073345660360L;
         class_638 var7 = Globals.mc.field_1687;
         long var10003 = -7009017336286777092L;
         long var10004 = -7011842325432856380L;
         var10004 = -7013005084662454712L;
         class_243 var16 = Globals.mc.field_1724.method_73189();
         long var10005 = -7012899425566149074L;
         class_243 var18 = class_243.method_24953((class_2382)var6);
         var10005 = -7010926684528765027L;
         long var10006 = -7011979443910997579L;
         class_3959 var11 = new class_3959(var16, var18, class_3960.field_17558, class_242.field_1348, var1);
         long var10002 = -7008901503059285834L;
         class_3965 var8 = var7.method_17742(var11);
         var10 = -7013909886722286700L;
         class_240 var9 = var8.method_17783();
         var10 = -7010162845360096918L;
         if (var9 == class_240.field_1333) {
            int var15 = 3 & 5;
            return (boolean)(3 & 5);
         }
      } catch (class_151 var5) {
         long var10001 = -7009083718738152513L;
         throw a(var5);
      }

      boolean var14 = true;
      return false;
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 41582425801794L;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      long var10002 = -4365998225384081108L;
      this.v = var10001;
   }

   public Module_3CE849() {
      long var1 = a ^ 55873540397803L;
      int var10002 = 2 & 5;
      int var10015 = 4167;
      long var10016 = 3656744549598409109L ^ var1;
      short var119 = 27048;
      long var10017 = 4551001961447901310L ^ var1;
      var10017 = -2459426936553439205L;
      super("Anchor", "Stops your movement when you are over a hole", ModuleCategory.COMBAT);
      short var129 = 28586;
      long var10018 = 674035329055542906L ^ var1;
      var10018 = -2459370604153396578L;
      boolean var10020 = true;
      long var10019 = -2459501445416563748L;
      Integer var138 = 2;
      int var143 = 3 & 5;
      int var10021 = 3 & 5;
      long var147 = -2459501445416563748L;
      Integer var144 = var143;
      boolean var10022 = true;
      long var148 = -2459501445416563748L;
      this.ճ = new NumberSetting<>("Height", var138, var144, 5);
      short var120 = 10627;
      var10017 = 4431423800304142429L ^ var1;
      var10017 = -2467498411057954623L;
      int var132 = 3 & 5;
      int var145 = 3 & 5;
      var10018 = -2467397649900022471L;
      this.œ = new BooleanSetting("Center", Boolean.valueOf((boolean)var132));
      var10015 = (short)28108;
      var10016 = 7232539115792616465L ^ var1;
      var10016 = -2459370604153396578L;
      int var123 = 4 ^ 5;
      int var140 = 4 ^ 5;
      var10017 = -2467397649900022471L;
      this.ň = new BooleanSetting("RayTrace", Boolean.valueOf((boolean)var123));
      short var10014 = 13474;
      long var111 = 5580485342200403315L ^ var1;
      long var112 = -2467498411057954623L;
      var10015 = 2 & 5;
      boolean var134 = true;
      var10016 = -2459501445416563748L;
      Integer var114 = var10015;
      int var125 = 3 >> 2;
      boolean var141 = true;
      var10017 = -2459501445416563748L;
      Integer var126 = var125;
      boolean var146 = true;
      var10018 = -2459501445416563748L;
      this.Ʌ = new NumberSetting<>("Range", var114, var126, 3);
      int var10013 = 6840;
      long var104 = 5022539113652796271L ^ var1;
      long var105 = -2459370604153396578L;
      long var115 = -2466705096428437203L;
      Float var106 = 0.2F;
      var10016 = -2466705096428437203L;
      Float var116 = 0.1F;
      var10017 = -2466705096428437203L;
      this.ï = new NumberSetting<>("Speed", var106, var116, 0.25F);
      int var10012 = 42;
      long var98 = 5034797528899428848L ^ var1;
      long var99 = -2467498411057954623L;
      var10013 = 3 ^ 3;
      boolean var117 = true;
      long var107 = -2467397649900022471L;
      this.M = new BooleanSetting("Descend", Boolean.valueOf((boolean)var10013));
      short var10011 = 11788;
      long var89 = 8584372077415075795L ^ var1;
      long var90 = -2459370604153396578L;
      long var101 = -2466705096428437203L;
      Float var91 = 0.1F;
      long var108 = -2466705096428437203L;
      Float var102 = 0.1F;
      long var118 = -2466705096428437203L;
      this.S = new NumberSetting<>("Speed", var91, var102, 1.0F);
      int var10010 = 5236;
      long var81 = 3226372221517510048L ^ var1;
      long var82 = -2467498411057954623L;
      var10011 = 657;
      long var92 = 461045768313643853L ^ var1;
      long var93 = -2459370604153396578L;
      var10012 = 5 >> 3;
      boolean var109 = true;
      long var103 = -2467397649900022471L;
      this.Ȃ = new BooleanSetting("Doubles", "Descend into double holes", Boolean.valueOf((boolean)var10012));
      int var10009 = 14201;
      long var70 = 3923065639474534049L ^ var1;
      long var71 = -2467498411057954623L;
      var10010 = 3 & 4;
      boolean var95 = true;
      long var84 = -2467397649900022471L;
      this.Ս = new BooleanSetting("AutoDisable", Boolean.valueOf((boolean)var10010));
      int var10008 = 106;
      long var61 = 7756334099665330609L ^ var1;
      long var62 = -2459370604153396578L;
      var10009 = (short)18677;
      long var73 = 890965830705342752L ^ var1;
      long var74 = -2467498411057954623L;
      var10010 = 3 & 4;
      var95 = true;
      long var85 = -2467397649900022471L;
      this.ψ = new BooleanSetting("PitchControl", "Only descend while looking at set pitch", Boolean.valueOf((boolean)var10010));
      int var10007 = 15721;
      long var54 = 4541473313469373616L ^ var1;
      long var55 = -2459370604153396578L;
      var10008 = d<"c">(4310, 389498312565304668L ^ var1);
      int var76 = 1;
      long var64 = -2459501445416563748L;
      Integer var57 = var10008;
      var10009 = d<"c">(8385, 319406933658312013L ^ var1);
      boolean var86 = true;
      long var77 = -2459501445416563748L;
      Integer var66 = var10009;
      var76 = d<"c">(2907, 8699666085895288533L ^ var1);
      var95 = true;
      long var87 = -2459501445416563748L;
      this.À = new NumberSetting<>("Pitch", var57, var66, var76);
      short var10006 = 6318;
      long var50 = 6350218442240735613L ^ var1;
      long var51 = -2467498411057954623L;
      var10007 = d<"c">(4896, 3594804475877568169L ^ var1);
      boolean var67 = true;
      long var58 = -2459501445416563748L;
      Integer var53 = var10007;
      int var59 = 5 >> 3;
      boolean var79 = true;
      long var68 = -2459501445416563748L;
      Integer var60 = var59;
      int var69 = d<"c">(11054, 3532986323673061029L ^ var1);
      var86 = true;
      long var80 = -2459501445416563748L;
      this.Υ = new NumberSetting<>("Delay", var53, var60, var69);
      boolean var10004 = true;
      long var10003 = -2467466003219355771L;
      this.v = var10002;
      long var10001 = -2467261746760751349L;
      BooleanSetting var10000 = this.œ;
      boolean var12 = true;
      Setting[] var5 = new Setting[3];
      boolean var13 = true;
      int var14 = 5 >> 3;
      int var10005 = 1;
      long var27 = -2464612522168929463L;
      var5[var14] = this.Ʌ;
      int var15 = 3 >> 1;
      var10005 = 3 >> 1;
      long var29 = -2460970804898722063L;
      var5[var15] = this.ň;
      int var30 = 1;
      long var31 = -2459185966817998021L;
      var5[2] = this.ï;
      e<"À">(var10000, var5, -2460774531309364003L, var1);
      var10001 = -2464692670344962096L;
      var10000 = this.M;
      int var16 = 2 ^ 3;
      Setting[] var7 = new Setting[2 ^ 3];
      boolean var17 = true;
      int var18 = 3 & 4;
      var30 = (boolean)1;
      long var33 = -2465111112467681733L;
      var7[var18] = this.S;
      e<"À">(var10000, var7, -2460774531309364003L, var1);
      var10001 = -2467040230630794919L;
      var10000 = this.ψ;
      int var19 = 3 >> 1;
      Setting[] var9 = new Setting[3 >> 1];
      boolean var20 = true;
      int var21 = 3 >> 2;
      var30 = (boolean)1;
      long var35 = -2466031186765160162L;
      var9[var21] = this.À;
      e<"À">(var10000, var9, -2460774531309364003L, var1);
      int var10 = d<"c">(31271, 8078548914268882858L ^ var1);
      boolean var22 = true;
      Setting[] var11 = new Setting[var10];
      boolean var23 = true;
      int var24 = 3 & 4;
      var30 = (boolean)1;
      long var37 = -2465885096440942630L;
      var11[var24] = this.ճ;
      int var25 = 3 & 5;
      var30 = 3 & 5;
      long var39 = -2467261746760751349L;
      var11[var25] = this.œ;
      boolean var40 = true;
      long var41 = -2464692670344962096L;
      var11[2] = this.M;
      var40 = true;
      long var43 = -2467613842483377871L;
      var11[3] = this.Ȃ;
      var40 = true;
      long var45 = -2459114534580391782L;
      var11[4] = this.Ս;
      var40 = true;
      long var47 = -2467040230630794919L;
      var11[5] = this.ψ;
      int var26 = d<"c">(6157, 8279498499031147906L ^ var1);
      var40 = true;
      long var49 = -2466587059527013240L;
      var11[var26] = this.Υ;
      e<"À">(this, var11, -2466151089757465746L, var1);
   }

   private boolean ϓ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_3CE849.a J
      // 03: ldc2_w 132052638413610
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8366849487870148535
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 8358986257013575812
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast net/minecraft/class_2338
      // 21: invokestatic org/rusherhack/client/impl/Module_25BD62.ŋ (Lnet/minecraft/class_2338;)Z
      // 24: aload 4
      // 26: ifnonnull cc
      // 29: ifne b8
      // 2c: goto 3c
      // 2f: ldc2_w 8361936949385992462
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 1
      // 3d: ldc2_w 8358694653233242352
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/Module_3CE849.Ȃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 46: ldc2_w 8367606705079818697
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4f: checkcast java/lang/Boolean
      // 52: ldc2_w 8366974915564754248
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5b: aload 4
      // 5d: ifnonnull d1
      // 60: goto 70
      // 63: ldc2_w 8361936949385992462
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: ifeq cd
      // 73: goto 83
      // 76: ldc2_w 8361936949385992462
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: aload 0
      // 84: ldc2_w 8359983176035275740
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_2338
      // 8d: invokestatic org/rusherhack/client/impl/Module_25BD62.ӑ (Lnet/minecraft/class_2338;)Z
      // 90: aload 4
      // 92: ifnonnull d1
      // 95: goto a5
      // 98: ldc2_w 8361936949385992462
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_151
      // a1: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4: athrow
      // a5: ifeq cd
      // a8: goto b8
      // ab: ldc2_w 8361936949385992462
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: bipush 1
      // b9: dup
      // ba: dup
      // bb: pop2
      // bc: goto cc
      // bf: ldc2_w 8361936949385992462
      // c2: lload 2
      // c3: pop2
      // c4: pop2
      // c5: checkcast net/minecraft/class_151
      // c8: invokestatic org/rusherhack/client/impl/Module_3CE849.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cb: athrow
      // cc: ireturn
      // cd: bipush 0
      // ce: bipush 1
      // cf: dup
      // d0: pop2
      // d1: ireturn
   }

   static {
      b();
      long var11 = a ^ 59287283612244L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[16];
      int var18 = 0;
      String var17 = "n\u0000SîjR\u009dHlðÞf\r\u0003\u0085X\u008b\u00890\u0093\u0093}Ï-çRS\u008fB\u0016a\u0000\u0010£¡9\u0004`\u0090Å§eéÝ0³\u0003¬\u009d\u0010àë3iÒ.L5å\u0012ë0\u0000\u007f¾9 \u0096\u008a\u0000 ÚèW=\u00adxG¾ô°CF\u0092°\u0010&ì¸\u008eG\u0086lðaÀÕ_`\u0010v\u001a<voýð[jü7Í\u007fB«ä\u0010`\u009c´jfb£å\\\u00053¸A6R\u0002 Ñ;\u0017\\ôàÈ\u0090ÊyQ|^ô1ê-3\u0097|¾r\u0004\u0010)éÎxÐm2Þ03Dû#ÿì~p\u0002\u0097(w¿C\u001a\u0012¥¸\u00ad\bL\u0000Å}#Âvü\u001aú\u0019æ¯\u0088³\u008b×§¶\u008f£\u0098á\u0092ÂùS\u009f\u0010xS\u0096s-¢\fî\u0012+?u\u0007ð´Y\u0010.¡ÿ^Â¾«û¨1^\"# ß\u0012\u0010\u0005p\u0081½âîÏ³\u0000ùV\u0002Û!;h\u0010Õ\u009a\\p\u0004é¬gê\u008fE·Kl<ö\u0010\u00102:*'\u0095\u0092\u0018\u0006\u0085Ì\u0005\u001ekeüH5X\u001e£XÈ¬£E\n*Ù¿ò»]×5ÒùC\u00880\u008eê\u009bh\u0016u\u0005zÅXmìåR\u009b}y\u00ad£\u0006\u0091£D)ï/\u0002å?mvÊ;gåµ\u0095î{ñõ2\u0006®\u0083Òôt\u0080";
      int var19 = "n\u0000SîjR\u009dHlðÞf\r\u0003\u0085X\u008b\u00890\u0093\u0093}Ï-çRS\u008fB\u0016a\u0000\u0010£¡9\u0004`\u0090Å§eéÝ0³\u0003¬\u009d\u0010àë3iÒ.L5å\u0012ë0\u0000\u007f¾9 \u0096\u008a\u0000 ÚèW=\u00adxG¾ô°CF\u0092°\u0010&ì¸\u008eG\u0086lðaÀÕ_`\u0010v\u001a<voýð[jü7Í\u007fB«ä\u0010`\u009c´jfb£å\\\u00053¸A6R\u0002 Ñ;\u0017\\ôàÈ\u0090ÊyQ|^ô1ê-3\u0097|¾r\u0004\u0010)éÎxÐm2Þ03Dû#ÿì~p\u0002\u0097(w¿C\u001a\u0012¥¸\u00ad\bL\u0000Å}#Âvü\u001aú\u0019æ¯\u0088³\u008b×§¶\u008f£\u0098á\u0092ÂùS\u009f\u0010xS\u0096s-¢\fî\u0012+?u\u0007ð´Y\u0010.¡ÿ^Â¾«û¨1^\"# ß\u0012\u0010\u0005p\u0081½âîÏ³\u0000ùV\u0002Û!;h\u0010Õ\u009a\\p\u0004é¬gê\u008fE·Kl<ö\u0010\u00102:*'\u0095\u0092\u0018\u0006\u0085Ì\u0005\u001ekeüH5X\u001e£XÈ¬£E\n*Ù¿ò»]×5ÒùC\u00880\u008eê\u009bh\u0016u\u0005zÅXmìåR\u009b}y\u00ad£\u0006\u0091£D)ï/\u0002å?mvÊ;gåµ\u0095î{ñõ2\u0006®\u0083Òôt\u0080"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[16];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "¹\u0098·æ¾Â\u0015ë\u0010\u0015»®[uµ¢Úýv>°ú<ñµ¡P-64\u008e4l\u0010l\u0018\u008e&b\"";
                     int var5 = "¹\u0098·æ¾Â\u0015ë\u0010\u0015»®[uµ¢Úýv>°ú<ñµ¡P-64\u008e4l\u0010l\u0018\u008e&b\"".length();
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
                                    f = var6;
                                    g = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "À\u001e³¶Û5Ìÿ\u00005ix¥òrB";
                                 var5 = "À\u001e³¶Û5Ìÿ\u00005ix¥òrB".length();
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

                  var17 = "J^ä\u007fã+å\u0082¥¿'cO{]|B´Æ\u008f\u009ac\u008a\u0080\u0080ò,2÷\u0017ºêr \u0015\u0096Z\u0017áCâU\u0004ÃCÕ\u008d\u0011\u0081m«°;¡ïýáo=B-Ø¹\u008diM\u0015Á\u008cX\u00016ù\u0086@\u001e Aó¼\u0010FÂó\u008ce\u0018Ú$ÎÃ{s½\u009erÌ";
                  var19 = "J^ä\u007fã+å\u0082¥¿'cO{]|B´Æ\u008f\u009ac\u008a\u0080\u0080ò,2÷\u0017ºêr \u0015\u0096Z\u0017áCâU\u0004ÃCÕ\u008d\u0011\u0081m«°;¡ïýáo=B-Ø¹\u008diM\u0015Á\u008cX\u00016ù\u0086@\u001e Aó¼\u0010FÂó\u008ce\u0018Ú$ÎÃ{s½\u009erÌ"
                     .length();
                  var16 = 'P';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31753;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_3CE849", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_3CE849" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24669;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_3CE849", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_3CE849" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 60;
               case 1 -> 43;
               case 2 -> 46;
               case 3 -> 0;
               case 4 -> 18;
               case 5 -> 40;
               case 6 -> 38;
               case 7 -> 44;
               case 8 -> 32;
               case 9 -> 59;
               case 10 -> 62;
               case 11 -> 10;
               case 12 -> 2;
               case 13 -> 33;
               case 14 -> 7;
               case 15 -> 51;
               case 16 -> 1;
               case 17 -> 56;
               case 18 -> 6;
               case 19 -> 5;
               case 20 -> 55;
               case 21 -> 41;
               case 22 -> 48;
               case 23 -> 49;
               case 24 -> 12;
               case 25 -> 34;
               case 26 -> 29;
               case 27 -> 11;
               case 28 -> 27;
               case 29 -> 61;
               case 30 -> 36;
               case 31 -> 35;
               case 32 -> 17;
               case 33 -> 24;
               case 34 -> 15;
               case 35 -> 25;
               case 36 -> 30;
               case 37 -> 14;
               case 38 -> 28;
               case 39 -> 26;
               case 40 -> 50;
               case 41 -> 4;
               case 42 -> 19;
               case 43 -> 22;
               case 44 -> 52;
               case 45 -> 20;
               case 46 -> 54;
               case 47 -> 37;
               case 48 -> 23;
               case 49 -> 9;
               case 50 -> 57;
               case 51 -> 31;
               case 52 -> 21;
               case 53 -> 45;
               case 54 -> 3;
               case 55 -> 8;
               case 56 -> 16;
               case 57 -> 63;
               case 58 -> 13;
               case 59 -> 47;
               case 60 -> 42;
               case 61 -> 39;
               case 62 -> 58;
               default -> 53;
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
      j[0] = "LCr(\u00142PYpt\u000e&@Z;e\n.F_a(\u000f*S];G";
      j[1] = "\r0U7^\u0000\r0BkR\u000f\u0017{BuR\u001a\u0010\n\u0013*\u0000Q";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = "\u0015\t\u0000yk!\t\u0013\u0002%q5\u0019\u0010I4v&\u001fU\u00142m \u0013\u0015\u0000yJ1\u000e\u000f\u000e9~";
      j[4] = "+X\u001co\u000bB W\r jL+\\\tz";
      j[5] = "\u0005\\Pxa\"\u0019FR${6\tE\u00195\u007f>\u000f@Cxz:\u001aB\u0019њ";
      j[6] = "/9}T]G3#\u007f\bGS# 4\u0019@@%ei\u001f[F)%}Tm]/'\u007f\u001bAa%?n\u0013AU";
      j[7] = "\u0003|f\u001f\u0018{\bswPtx\u0006qu\u001fX";
      j[8] = "C\u0001:MyN_\u001b8\u0011cZO\u0018s\u0000gRI\u001d)MbV\\\u001fsǎ";
      j[9] = "G\u0012";
      j[10] = "v^@\u0002\u0005\u0016v^W^\t\u0019l\u0015W@\t\fkd\u0005\u0019Y";
      j[11] = ".\b:t4X.\b-(8W4C-68B32}cl\bd\u000e\";*B\u001f^wli";
      j[12] = "<`b->=<`uq22&+uo2'!Z%:fmvfzb '\r7\"1";
      j[13] = "\u0019sp52m\u0019sgi>b\u00038gw>w\u0004I7\"i1";
      j[14] = "\u0004G\u001a\u007fgB\u0004G\r#kM\u001e\f\r=kX\u0019}\\b3\u000f\tN\u000f\"ytX\u0016^";
      j[15] = "G|4]u{G|#\u0001yt]7#\u001fyaZFrG+";
      j[16] = "l?\u0016\u0013L\u001al?\u0001O@\u0015vt\u0001Q@\u0000q\u0005P\u000e\u0019A";
      j[17] = "b`\u001d\u001ds@b`\nA\u007fOx+\n_\u007fZ\u007fZZ\u0002.";
      j[18] = ",G~/t\t,Gisx\u00066\fimx\u00131}=5/";
      j[19] = "\u001e\u0000-vrn\u001e\u0000:*~a\u0004K:4~t\u0003:ok'";
      j[20] = "VwjX\u0013\u0002Jmh\u0004\t\u0016Zn#\u0015\r\u001e\\kyX\u0000\u0007P+J\u001a\u000e\u0015Xi~";
      j[21] = "$\u0019&rVU$\u00191.ZZ>R10ZO9#ae\u000e\u0005";
      j[22] = "*974+[!6&{C[/95";
      j[23] = float.class;
      k[23] = "java/lang/Float";
      j[24] = "]'b\u0006\u001cht\u001e~\u001c\u001e4n\nn\u001fU%i\u0019hZ\b#r\u001fd\u001a\u001chU\u000ey\u0000\u0012(aP";
      j[25] = void.class;
      k[25] = "java/lang/Void";
      j[26] = "\u000e0POu@\u0005?A\u0000\u0012B\u00104AK)";
      j[27] = int.class;
      k[27] = "java/lang/Integer";
      j[28] = "V\f\u0011`dLJ\u0016\u0013<~XZ\u0015X-zP\\\u0010\u0002`wIPP\u0010+wML\f\u0013`{V]\u000b\u001a+8tV\u001a\u0003\"szX\n\u0013)yK@";
      j[29] = "\u0017\bL\u0016&O\u000b\u0012NJ<[\u001b\u0011\u0005[;H\u001dTX] N\u0011\u0014L\u0016\u001aO\u0015\u0018NJ\u0007_\f\u000eBV3";
      j[30] = "M\"\u0004uUOQ8\u0006)O[A;M8KSG>\u0017uFJK~\u0016/NVQ~*/BWw$\n7T";
      j[31] = "^\u001c\u0006%t'U\u0013\u0017j\t?F\u0014\u001e#";
      j[32] = "\u0010j^\t,R\fp\\U6F\u001cs\u0017D2N\u001avM\t?W\u00166_B?S\nj\\\t=H\u0012uXI:\t\u001ej^\t\u001cK\u0010{Ru;A\u001aj\\I=B";
      j[33] = "KO&7iQWU$ksEGVozwMAS57zTM\u0013'|zPQO$7vK@H-|5iKY4u~";
      j[34] = "bAWu=)KxKo?uQl[ltdV\u007f]))bMyQi=)jhLs3i^6";
      j[35] = "a\u0006@\nN)}\u001cBVT=m\u001f\tGP5k\u001aS\n~";
      j[36] = "Rp\\sQ0Y\u007fM<2=Ly";
      j[37] = double.class;
      k[37] = "java/lang/Double";
      j[38] = "\u0011C\u001b,h\u000e\rY\u0019pr\u001a\u001dZRau\t\u001b\u001f\tvs\u0017\r\u001f1cn\u0013+E\u0015ni";
      j[39] = "r0E\u001cw4r0R@{;h{R^{.o\n\u0003\u0001\"";
      j[40] = "k@<\"sKwZ>~i_gYuomWa\\/\"`Nm\u001c>zdPpAu|m_}W)\"DHa\\/AnHa";
      j[41] = "\\7J7\u001cV@-Hk\u0006BP.\u0003z\u0002JV+Y7\u000fSZkK|\u000fWF7H7\u0003LW0A|@w\\\"Ju\u000bBQ)HT\u0001GF)H";
      j[42] = "\u0012\u0016\u001dN5S\u0012\u0016\n\u00129\\\b]\n\f9I\u000f,XRa\r";
      j[43] = "AF\u001fzuq\u0001\u0013\u0012t\u0016œ}F\u001fg.jD\u0017Oej";
      j[44] = "-\u001dV\u001e\u001c\f{\u000fS\u0005a\f+\u001d\u000e\u0007\r>|]SY\\i\u007fZW\u0007\u0003S?\u000b\u0001\u001aa";
      j[45] = "O\u0004.sp+\u0014\u000f#>\u001f\u0011(\u0017=!\u007f2R\u001a,6&MG\u001105!/Y\u0014'(\u001f";
      j[46] = "$\u0012\u0015f\u0001Lo\fN/d\u0018r\u0018/ \u000e*s\b\b<\u0002\u001eet\u0012&\u001d\fg\u000e\u00174\r\u001d\u001e\u0014\u0005`Y\u0001#\u0018\u0012%\u0014q";
      j[47] = "Q\u0017h+?\u001f\u0010\u0012cjY\u0010\r\u0001o}5\"YB0*bu\tCc'cI\u000fF0~Y";
      j[48] = "_(H7\t9\u0001!G/y%W,V(>5>*B/\u001d+S8@|\u0016[_(H7\t9\u0001!G/y";
      j[49] = "\u0006JI*^QYO\u000f|'~#a~\u0004{5\u0006JI*^QYO\u000f|";
      j[50] = "66:\u0013;\u007f)<)\u0015B<U)(\r0ji<-\u0015r\u00101/(\u001d8,$*0_B";
      j[51] = "38v?)vx&-vL$d\"Im(6d^,h|1ie}x<1\t";
      j[52] = "Q(Gz\u0014Q\u0011}JtwÔmw\u0014\"\u0010]Ve\u000fvH";
      j[53] = "\b FsIzHuK}*՝4 Fn\u0012a\rq\u0016lV";
      j[54] = "\u0010^\u0005\u001cYyFL\u0000\u0007$y\u0016^]\u0005HKA\u001e\rX\u0014\u001cBS_\u0000V,AAR\u001b$";
      j[55] = "f\u0015dU\t\u001b}\u0017\"Qx\u0007m\n;Z/P2W`6\u0014\bf\u000e!U\u0003\u0006t\r";
      j[56] = "$\u001fC^~)g\u0003A\u000b\u000e}~\u0019K\tgqG\u0017K\u0019c\u0017 \u000fM\u0006|'#\u001d@\u001d\u000e";
      j[57] = "F\u0017d\tKgDTv^tƛ{Vq[\u0011?\u001b\u0019n_\u000e\u0001";
      j[58] = "FS1d&!\u0010A4\u007f[!@Si}7\u0013\u0012\u00140*jDD]du\"%\u0014J1b[";
      j[59] = "6x{D[1v)-Y9nb?\"DU\\6{z\u0013\u0007\u000bm*(GIf\u007f({L924z%A\u0003re,8#";
      j[60] = "^&\u0013kI\u001d\b4\u0016p4\u001dX&KrX/\u000fa\u0010/\rxLk\u0017.[\u001eT:@o4";
      j[61] = "JJ>^G\u0018\u001a]kI>\u001cND3VR.\u0019\u0004b\f\u0005yI[>QA\u0003DJ)\b>\u0010QU<H_@F\u0000+1";
      j[62] = "l>BMs`'a\u0013\u0010Ngz|. 7-+;\u0010F/||z\u007f@?!*pBL(dg\u0000";
      j[63] = "v\u000b\u0019z=A&\u001cLmDN~\u0014\u0010y\u0013\u0019$DN\u0015=\u0011#B\u001bs%@t\u0003";
      j[64] = "4\u0015@\u001f\b|w\tBJx<`\u0010QH?,\tM]G\u001a09NOJ\u0001B4\u0015@\u001f\b|w\tBJx";
      j[65] = "lN:Oi\u000e/KuB\u0018\u0018pYd@udwG6\u0019hY{PsT\u0018";
      j[66] = "M0y\u001bTI\ret\u00157Űq0y\u0006\u000fRHa)\u0004K";
      j[67] = "[t'd\\\u0013\u0010+v9a\u0014M6H\t\u0018^\u001cquo\u0000\u000fK0\u001ai\u0010R\u001d:'e\u0007\u0017PJ";
      j[68] = "*h[\u001f7i>#UYKu tL\u001a\u0015r nHf$w*j\u001b\u0004:r=w%";
      j[69] = "Q\u0010\\l\u0005\u001a\u0011EQbfθm\u0010\\q^\u0001TA\fs\u001a";
      j[70] = "\u000f\fYb \u0010Y\u001e\\y]\u0010\t\f\u0001{1\"^KZ%bu\u001dA]'2\u0013\u0005\u0010\nf]";
      j[71] = "H]\f/\u007f\u000b\b\b\u0001!\u001cβtX\u0006q{\u000bN\u0018W'fiM\u0010_*nYN\u0002R1\u001c";
      j[72] = "w.4\u001cCw7,5T,k&%*\u0000{<|t~l\u001cc=8!\u001e\\a<p";
      j[73] = "nkJ8\b;7nL[Ŷ\u00035m\r<W9u<[!5:}4V)\u00059o9M[";
      j[74] = "\u001d\n!\u000b\u0011H\u0006\bg\u000f`T\u0016\u0015~\u00047\u0003HB&h\u000bFO\u0006g\r]TJ\u001d";
      j[75] = "kq%\tYub=(X;fy7\u0019H\n3(#\u007fP[diL`\u0000\u00074|*xQPu\u0013";
      j[76] = "xt\u0018F\u0019dfdX\u001eb6er\u0001Zb$0'_M\u0004<ap\u001e\"\u001bl= \u000bD\u0003=jad[Sa:t\u0002C\u00026{\u001b\u001d\u0013^fn}\u0005B\t'\u0001";
      j[77] = "&i\u007fLnUf<rB\rȽ\u001ai\u007fQ5N#8/Sq";
      j[78] = "\u0014\u0010Fg}\u0002KEIc\u0014QqD\u0015xf\u0007MQ\u0010`$}\u0015B\u0015hnA\u0000G\r*\u0014";
      j[79] = "\n\u000b 5!GJ^-;B[6Ux8&U[Gzk-";
      j[80] = "4\u0001aW\u007f4j\bnO\u000f73\u001d\\Lk+8a`Le2%\frN69U";
      j[81] = "]\u00011\u007fWnAG3|mvVT0y\u0011aA`<~\u0011m]T*\u0002\u000bwBF(x\u000eeRWQb\u001c1\u0006Kln\u000btK;";
      j[82] = "\f/MX+&\n*\u001e\u0001\u0011t\u0004|E\tF#^*\u001aex$\t,\u001bY~!Zu";
      j[83] = "r\u0006Q&\u001d#2S\\(~\u0089NY\u0002~\u0019/uK\u0019*A";
      j[84] = "\u001bow-j\u001eKx\":\u0013\u0011\u0013p~.DFI \"BjNN&u$r\u001f\u0019g";
      j[85] = "0SvAP5p\u0006{O3Ԭ\f\f%\u0019T97\u001e>M\f";
      j[86] = ".cZ?[nwf\\\\ՋVue\u001d;\u0004l54K&fowgC>\\/&1^\\";
      j[87] = "d;V%,d$j\u00008N;0|\u000f%\"\td8W|\u007f^?i\u0005&>3-kV-N<4j\u000b2#.69\u0000B,77d\u001f/>5doo{ug:bU;$1'\u0000";
      j[88] = "3CXKO;w\u0015\u0019S5o$SDLY]x\u001e\u0015+Of5O^\u001a\u000b0tW$QYv)U\u0015\u0015\u000f71/";
      j[89] = "Z\"&q\u001cH\u0019?<4\u007fB\u00040!#(\u0015Z`x\u007f\u007f\u0013\u001a>{,\u001bP\u0007$>";
      j[90] = "'\u0012%:` 3Y+|\u001c, \r&.[<I\u00067-el+\u00182:xR'\u0012%:` 3Y+|\u001c";
      j[91] = "R\u00103]&/\u0012E>SEϠnO`\u0005\"#U]{Qz";
      j[92] = "j#pG?\u007f.u1_E+}3l@)\u0019)w4\u001aE'b\"c^$wuwt'";
      j[93] = "v(\u0014\u0005\f; :\u0011\u001eq;p(L\u001c\u001d\t&j\u0010FL^r8B\u0002O<l=U\u001fq";
      j[94] = "KQ!Og\u0013\u0000\u000ep\u0012Z\u0014]\u0013L\"#^\fTsD;\u000f[\u0015\u001cB+R\r\u001f!N<\u0017@o";
      j[95] = "\u0017d\bg\u0017\u0012Na\u000e\u0004ӳ*LbOcH\u0010\f3\u0019~*\u0013\u0004;\u0014v\u001a\u0010\u00166\u000f\u0004";
      j[96] = "3Ao?T+s\u0014b17\u0012\u000f\u001e<gP'4\f'3\b";
      j[97] = "\u0015)]\u001fZ9U|P\u00119Л)i\u000e\u0015\\aU$\\@U[\u0010.U\u001f[aP\u007f\u0003\u00029bXw\u000e\n\taJz\u0015x";
      j[98] = "cpo\u0006|-6 ~PA&e\u001auNz \u007fhnL<$";
      j[99] = "zPQ+p4:\u0005\\%\u0013?FS\u0001|m4w\f\u00015yVy\rP2qg&\r\u0019&\u0013";
      j[100] = "uc$nO\nbm6m1\ft~.`]> =q;\u000biw<<hPX$s)x1Xse\u007fa[\u0019vn>\u0007";
      j[101] = "\u0012,\u0018@33YsI\u001d\u000e \u0004nt-w~U)JKo/\u0002h%";
      j[102] = "5\u0017\u0014Y\u0003\fuB\u0019W`+\t\u0017\u0014DX\u00170FDF\u001c";
      j[103] = "_C.\u0011#l\u001f\u0016#\u001f@Ƀc\u001c}I'`X\u000ef\u001d\u007f";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(342041018753871L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(342041018753871L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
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
               var23 = D(342041018753871L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 227 && var8 != 195 && var8 != 'y') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_3CE849" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
