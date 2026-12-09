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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_AB1B82 extends ToggleableModule {
   private final BooleanSetting Ͱ;
   private boolean ќ;
   private final ColorSetting Պ;
   private final BooleanSetting Ȕ;
   private final NumberSetting<Float> ώ;
   private final DecimalFormat ñ;
   private final BooleanSetting Ŏ;
   private static final long a = C_D10D50.a(8661731825610803193L, -7952453485291287475L, MethodHandles.lookup().lookupClass()).a(77879560156499L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[81];
   private static final String[] g = new String[81];

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AB1B82.a J
      // 03: ldc2_w 12243468126504
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4827652884954522822
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.isListening ()Z
      // 16: aload 3
      // 17: ifnonnull 7e
      // 1a: ifeq 7a
      // 1d: goto 2d
      // 20: ldc2_w -4818918156530102604
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast net/minecraft/class_151
      // 29: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c: athrow
      // 2d: ldc2_w -4827220584729407746
      // 30: lload 1
      // 31: pop2
      // 32: pop2
      // 33: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 36: ldc2_w -4819442696710037117
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 3f: aload 3
      // 40: ifnonnull 7e
      // 43: goto 53
      // 46: ldc2_w -4818918156530102604
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ifne 7a
      // 56: goto 66
      // 59: ldc2_w -4818918156530102604
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: bipush 5
      // 67: bipush 2
      // 68: ishr
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: ireturn
      // 6d: ldc2_w -4818918156530102604
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 0
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: ireturn
   }

   @Subscribe
   private void ǭ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AB1B82.a J
      // 003: ldc2_w 118184101946308
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1723993658662777302
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 7
      // 016: ldc2_w 1725997218063139090
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokestatic java/lang/System.currentTimeMillis ()J
      // 01f: ldc2_w 1725090685735069691
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/client/impl/ȿ.ѣ Lorg/rusherhack/client/impl/ȿ;
      // 028: ldc2_w 1727121747149369432
      // 02b: lload 2
      // 02c: invokedynamic y (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: lsub
      // 032: dup2
      // 033: lstore 5
      // 035: l2f
      // 036: aload 7
      // 038: ldc2_w 1725243444264561600
      // 03b: lload 2
      // 03c: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w 1726614519006357809
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04a: checkcast java/lang/Float
      // 04d: ldc2_w 1724419771990994814
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual java/lang/Float.floatValue ()F
      // 056: ldc 1000.0
      // 058: fmul
      // 059: fcmpg
      // 05a: aload 4
      // 05c: ifnonnull 143
      // 05f: ifge 123
      // 062: goto 06f
      // 065: ldc2_w 1725902481397671000
      // 068: lload 2
      // 069: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 7
      // 071: aload 4
      // 073: ifnonnull 113
      // 076: goto 083
      // 079: ldc2_w 1725902481397671000
      // 07c: lload 2
      // 07d: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ldc2_w 1726520665877120246
      // 086: lload 2
      // 087: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w 1726614519006357809
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 095: checkcast java/lang/Boolean
      // 098: ldc2_w 1724928146652414209
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a1: ifeq 111
      // 0a4: goto 0b1
      // 0a7: ldc2_w 1725902481397671000
      // 0aa: lload 2
      // 0ab: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 7
      // 0b3: aload 4
      // 0b5: ifnonnull 113
      // 0b8: goto 0c5
      // 0bb: ldc2_w 1725902481397671000
      // 0be: lload 2
      // 0bf: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: ldc2_w 1725434112530705800
      // 0c8: lload 2
      // 0c9: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ifeq 111
      // 0d1: goto 0de
      // 0d4: ldc2_w 1725902481397671000
      // 0d7: lload 2
      // 0d8: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 7
      // 0e0: bipush 3
      // 0e1: bipush 4
      // 0e2: iand
      // 0e3: bipush 1
      // 0e4: dup
      // 0e5: pop2
      // 0e6: sipush 563
      // 0e9: ldc2_w 4702430856696739517
      // 0ec: lload 2
      // 0ed: lxor
      // 0ee: pop2
      // 0ef: pop
      // 0f0: ldc "Taurbv'mt$ik'hhj`au$ke`cnj`"
      // 0f2: ldc2_w 1724787777449576305
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/String
      // 0fb: ldc2_w 1726713879754062472
      // 0fe: lload 2
      // 0ff: invokedynamic y (Ljava/lang/Object;ZLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: goto 111
      // 107: ldc2_w 1725902481397671000
      // 10a: lload 2
      // 10b: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 7
      // 113: bipush 3
      // 114: bipush 3
      // 115: ixor
      // 116: bipush 1
      // 117: dup
      // 118: pop2
      // 119: ldc2_w 1725434112530705800
      // 11c: lload 2
      // 11d: invokedynamic ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: return
      // 123: aload 7
      // 125: ldc2_w 1726520665877120246
      // 128: lload 2
      // 129: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w 1726614519006357809
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 137: checkcast java/lang/Boolean
      // 13a: ldc2_w 1724928146652414209
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 143: aload 4
      // 145: ifnonnull 1e8
      // 148: ifeq 1b8
      // 14b: goto 158
      // 14e: ldc2_w 1725902481397671000
      // 151: lload 2
      // 152: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: aload 7
      // 15a: ldc2_w 1725434112530705800
      // 15d: lload 2
      // 15e: invokedynamic Û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 4
      // 165: ifnonnull 1e8
      // 168: goto 175
      // 16b: ldc2_w 1725902481397671000
      // 16e: lload 2
      // 16f: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: ifne 1b8
      // 178: goto 185
      // 17b: ldc2_w 1725902481397671000
      // 17e: lload 2
      // 17f: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 7
      // 187: bipush 3
      // 188: bipush 5
      // 189: iand
      // 18a: dup
      // 18b: dup
      // 18c: pop2
      // 18d: sipush 18954
      // 190: ldc2_w 3129268357367955080
      // 193: lload 2
      // 194: lxor
      // 195: pop2
      // 196: pop
      // 197: ldc "Server has started lagging"
      // 199: ldc2_w 1725660104706850230
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/String
      // 1a2: ldc2_w 1726713879754062472
      // 1a5: lload 2
      // 1a6: invokedynamic y (Ljava/lang/Object;ZLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: goto 1b8
      // 1ae: ldc2_w 1725902481397671000
      // 1b1: lload 2
      // 1b2: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 7
      // 1ba: dup
      // 1bb: bipush 3
      // 1bc: bipush 1
      // 1bd: ishr
      // 1be: dup
      // 1bf: dup
      // 1c0: pop2
      // 1c1: ldc2_w 1725434112530705800
      // 1c4: lload 2
      // 1c5: invokedynamic ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w 1725760863217022044
      // 1cd: lload 2
      // 1ce: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ldc2_w 1726614519006357809
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1dc: checkcast java/lang/Boolean
      // 1df: ldc2_w 1724928146652414209
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e8: ifne 1ec
      // 1eb: return
      // 1ec: ldc2_w 1724874004136156843
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: invokestatic org/rusherhack/client/api/RusherHackAPI.fonts ()Lorg/rusherhack/client/api/system/Fonts;
      // 1f5: ldc2_w 1726681177346549487
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokeinterface org/rusherhack/client/api/system/Fonts.getHudFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer; 1
      // 200: astore 0
      // 201: aload 7
      // 203: ldc2_w 1724260400391258242
      // 206: lload 2
      // 207: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/text/DecimalFormat; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: lload 5
      // 20e: l2d
      // 20f: ldc2_w 1000.0
      // 212: ddiv
      // 213: ldc2_w 1724702732513704196
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 21c: sipush 4287
      // 21f: ldc2_w 4291504839491494965
      // 222: lload 2
      // 223: lxor
      // 224: pop2
      // 225: pop
      // 226: ldc "Server has been lagging for "
      // 228: swap
      // 229: sipush 31334
      // 22c: ldc2_w 6337909610177515247
      // 22f: lload 2
      // 230: lxor
      // 231: pop2
      // 232: pop
      // 233: ldc " seconds"
      // 235: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 23a: astore 8
      // 23c: lload 5
      // 23e: l2f
      // 23f: aload 7
      // 241: ldc2_w 1725243444264561600
      // 244: lload 2
      // 245: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w 1726614519006357809
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 253: checkcast java/lang/Float
      // 256: ldc2_w 1724419771990994814
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokevirtual java/lang/Float.floatValue ()F
      // 25f: ldc 1000.0
      // 261: fmul
      // 262: fsub
      // 263: ldc 500.0
      // 265: ldc2_w 1727026579725442950
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: invokestatic java/lang/Math.min (FF)F
      // 26e: f2d
      // 26f: ldc2_w 500.0
      // 272: ddiv
      // 273: ldc2_w 10.0
      // 276: dmul
      // 277: dstore 5
      // 279: aload 8
      // 27b: aload 1
      // 27c: aload 0
      // 27d: dup_x2
      // 27e: aload 1
      // 27f: ldc2_w 1724506283314076291
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 288: ldc2_w 1725064498367630833
      // 28b: lload 2
      // 28c: pop2
      // 28d: pop2
      // 28e: checkcast net/minecraft/class_332
      // 291: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.begin (Lnet/minecraft/class_332;)V 2
      // 296: ldc2_w 1724506283314076291
      // 299: lload 2
      // 29a: pop2
      // 29b: pop2
      // 29c: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 29f: ldc2_w 1724662513790475839
      // 2a2: lload 2
      // 2a3: pop2
      // 2a4: pop2
      // 2a5: invokevirtual net/minecraft/class_332.method_51421 ()I
      // 2a8: i2f
      // 2a9: fconst_2
      // 2aa: fdiv
      // 2ab: f2d
      // 2ac: aload 0
      // 2ad: aload 8
      // 2af: ldc2_w 1726930594948796968
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: checkcast java/lang/String
      // 2b8: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 2bd: ldc2_w 2.0
      // 2c0: ddiv
      // 2c1: dsub
      // 2c2: d2f
      // 2c3: f2d
      // 2c4: dload 5
      // 2c6: aload 7
      // 2c8: ldc2_w 1725000060933944997
      // 2cb: lload 2
      // 2cc: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: ldc2_w 1726909867886902930
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 2da: ldc2_w 1725537538284472201
      // 2dd: lload 2
      // 2de: pop2
      // 2df: pop2
      // 2e0: checkcast java/lang/String
      // 2e3: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D 7
      // 2e8: aload 0
      // 2e9: ldc2_w 1724541649319250455
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.end ()V 1
      // 2f4: pop2
      // 2f5: return
   }

   private void ò(boolean param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AB1B82.a J
      // 03: ldc2_w 61504555068366
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 2298673737997547996
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 5
      // 19: ifnonnull c0
      // 1c: aload 2
      // 1d: ldc2_w 2297468831694424599
      // 20: lload 3
      // 21: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ldc2_w 2304847182544888123
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 2304279015663880459
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq 9b
      // 3e: goto 4b
      // 41: ldc2_w 2304153770204752978
      // 44: lload 3
      // 45: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 2
      // 4c: iload 1
      // 4d: ifeq 74
      // 50: goto 5d
      // 53: ldc2_w 2304153770204752978
      // 56: lload 3
      // 57: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: ldc2_w 2299059861395706050
      // 60: lload 3
      // 61: pop2
      // 62: pop2
      // 63: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 66: aload 0
      // 67: goto 7e
      // 6a: ldc2_w 2304153770204752978
      // 6d: lload 3
      // 6e: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: ldc2_w 2303696408744522079
      // 77: lload 3
      // 78: pop2
      // 79: pop2
      // 7a: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 7d: aload 0
      // 7e: aload 2
      // 7f: ldc2_w 2305713168841182460
      // 82: lload 3
      // 83: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: invokevirtual java/lang/Object.hashCode ()I
      // 8b: ldc2_w 2298881636258600620
      // 8e: lload 3
      // 8f: pop2
      // 90: pop2
      // 91: checkcast java/lang/String
      // 94: checkcast org/rusherhack/core/notification/NotificationType
      // 97: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 9a: return
      // 9b: ldc2_w 2298094367186463768
      // 9e: lload 3
      // 9f: pop2
      // a0: pop2
      // a1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a4: ldc2_w 2304901501440172769
      // a7: lload 3
      // a8: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w 2298831621030689097
      // b0: lload 3
      // b1: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: aload 0
      // b7: ldc2_w 2298775474308854902
      // ba: lload 3
      // bb: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AB1B82.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: return
   }

   public Module_AB1B82() {
      long var1 = a ^ 58666874796124L;
      int var10002 = 2 & 5;
      int var10009 = 21284;
      long var10010 = 3057182980958534719L ^ var1;
      short var34 = 32149;
      long var10011 = 3936653282188432013L ^ var1;
      var10011 = 5506488046298641746L;
      super("LagDetector", "Prints a message in chat/on screen when the server is lagging", ModuleCategory.CHAT);
      short var43 = 14934;
      long var10012 = 3379246767547503951L ^ var1;
      var10012 = 5506381305149662766L;
      long var10013 = 5506546059324672967L;
      Float var50 = 1.5F;
      long var10014 = 5506546059324672967L;
      Float var54 = 0.0F;
      long var10015 = 5506546059324672967L;
      this.ώ = new NumberSetting<>("Delay", var50, var54, 5.0F);
      short var35 = 29608;
      var10011 = 265542220859808950L ^ var1;
      var10011 = 5510140399932415209L;
      String var36 = "Vbjcau";
      short var46 = 2674;
      var10012 = 8195282778296313199L ^ var1;
      var10012 = 5506381305149662766L;
      String var47 = "Draws text on your screen when the server is lagging";
      int var53 = 3 & 5;
      int var56 = 3 & 5;
      var10013 = 5509148763654527322L;
      this.Ͱ = new BooleanSetting(var36, var47, Boolean.valueOf((boolean)var53));
      var10009 = (short)4936;
      var10010 = 2133553570490612824L ^ var1;
      var10010 = 5510140399932415209L;
      String var29 = "Dkkku";
      var10010 = 5509072178434963283L;
      this.Պ = new ColorSetting(var29, Color.WHITE);
      int var10008 = 5769;
      long var30 = 7958616841329080730L ^ var1;
      long var31 = 5506381305149662766L;
      String var24 = "Notification";
      var10009 = 5 >> 3;
      boolean var48 = true;
      var10010 = 5509148763654527322L;
      this.Ȕ = new BooleanSetting(var24, Boolean.valueOf((boolean)var10009));
      short var10007 = 30012;
      long var25 = 1622983819348548128L ^ var1;
      long var26 = 5510140399932415209L;
      String var21 = "Gkmbjswn`b";
      var10008 = 5 >> 2;
      int var41 = 5 >> 2;
      long var33 = 5509148763654527322L;
      this.Ŏ = new BooleanSetting(var21, Boolean.valueOf((boolean)var10008));
      short var10006 = 15007;
      long var22 = 7821001363862017408L ^ var1;
      long var23 = 5506381305149662766L;
      this.ñ = new DecimalFormat("#.#");
      boolean var10004 = true;
      long var10003 = 5506115674720351760L;
      this.ќ = (boolean)var10002;
      long var10001 = 5506631837113593796L;
      BooleanSetting var10000 = this.Ͱ;
      int var5 = 2 ^ 3;
      Setting[] var3 = new Setting[2 ^ 3];
      boolean var6 = true;
      int var7 = 5 >> 3;
      int var10005 = 1;
      long var12 = 5505703655727164733L;
      var3[var7] = this.Պ;
      d<"y">(var10000, var3, 5507303462983574402L, var1);
      boolean var8 = true;
      Setting[] var4 = new Setting[4];
      boolean var9 = true;
      int var10 = 5 >> 3;
      var10005 = (boolean)1;
      long var14 = 5505956079930224728L;
      var4[var10] = this.ώ;
      int var11 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var16 = 5506631837113593796L;
      var4[var11] = this.Ͱ;
      boolean var17 = true;
      long var18 = 5507211036969361262L;
      var4[2] = this.Ȕ;
      var17 = true;
      long var20 = 5507969489859172741L;
      var4[3] = this.Ŏ;
      d<"y">(this, var4, 5506041702053477417L, var1);
   }

   static {
      b();
      long var0 = a ^ 60715357810727L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[13];
      int var7 = 0;
      String var6 = "ùôC6;µ\u0090'\u0004\u0093\u0091K\u008e\\ëFX\rý\u0011\u009b«Ô\u001f\u0087Ïð\u0091#e\u0095g×^\u0095jQYÅ äôó\u0086©«\u008cU\u0018²³w|\u0001\u0019\u009fà=×Á!±Kí\n\u0015\f.·\u000f\u0092{Fh\u008eÅNJe§ù\rÔò=\u0014¾\u0087\u0089:ö¿#\u0014\u0086¿=Û¡«Á%\t\rUz\u0011\u0096©j¡&4Å_U\u0090I³\u0015Y\n§\u0088\u0000®\u0010WÉèw\\gë\u0010\u0000zÈ\u0093Ûííïií\u0010ç\u0001Ð\u0098A\u0017P=\u0095¥\u0089\u008eè\u0086\u0011\u008cÇJ>ÿ\u009f\b¸âIW»\u009dL\u001b\u001dÅ\u0010\bçc\u0001¥Aà\u0001`X\u009eÎ:åú-\u0010³\u0014wÁKI\u0096R\u009dÔPõº\u0094Òý\u0010e!Þ\u0013\u008b\u0019Ï\u008cZÚVZ\u0083öÎ- ®A¹°Ö\u0000«\u0086\"*³Û\u000ffê/ /\u0095ßIå¬©\u0081íÜQe¨\"ÒX\u0001*ÉLÜ\u0096\u001cRo¨ÿ¸s\u0017á²¿ùG\u001dØ\u009f\u007f|¿K0\u0093\u009ebd?tÎ\"ø[\u0084c\f¿\u0007\u0004±É/\n;\u0011+¹\tAw\u009aùoü\u0089%óîi÷h$í\u0012\u009f1'àì\u0013hzýÚNí\u0017£új¯á\u0086i8|î\u0087w@\u008a\u0092«¿>ÿ0:Z\u0016¿Ñ×\u008d\\ë\u0090ÕÝ\u009ed+ã9\u001bÌ½ÀH0\u0085.\u0012fO6PÒXÖ\u0089Íç\u0096\u0007\u0092G¡ì\u0082\u000f\u001852]*ú\u009d\"jû\"\u001d¦¦M»bÜflTØi\u0007\u008a\u0010öë¯>\u009cd\u0095lÌÚ2¤t5¿V";
      int var8 = "ùôC6;µ\u0090'\u0004\u0093\u0091K\u008e\\ëFX\rý\u0011\u009b«Ô\u001f\u0087Ïð\u0091#e\u0095g×^\u0095jQYÅ äôó\u0086©«\u008cU\u0018²³w|\u0001\u0019\u009fà=×Á!±Kí\n\u0015\f.·\u000f\u0092{Fh\u008eÅNJe§ù\rÔò=\u0014¾\u0087\u0089:ö¿#\u0014\u0086¿=Û¡«Á%\t\rUz\u0011\u0096©j¡&4Å_U\u0090I³\u0015Y\n§\u0088\u0000®\u0010WÉèw\\gë\u0010\u0000zÈ\u0093Ûííïií\u0010ç\u0001Ð\u0098A\u0017P=\u0095¥\u0089\u008eè\u0086\u0011\u008cÇJ>ÿ\u009f\b¸âIW»\u009dL\u001b\u001dÅ\u0010\bçc\u0001¥Aà\u0001`X\u009eÎ:åú-\u0010³\u0014wÁKI\u0096R\u009dÔPõº\u0094Òý\u0010e!Þ\u0013\u008b\u0019Ï\u008cZÚVZ\u0083öÎ- ®A¹°Ö\u0000«\u0086\"*³Û\u000ffê/ /\u0095ßIå¬©\u0081íÜQe¨\"ÒX\u0001*ÉLÜ\u0096\u001cRo¨ÿ¸s\u0017á²¿ùG\u001dØ\u009f\u007f|¿K0\u0093\u009ebd?tÎ\"ø[\u0084c\f¿\u0007\u0004±É/\n;\u0011+¹\tAw\u009aùoü\u0089%óîi÷h$í\u0012\u009f1'àì\u0013hzýÚNí\u0017£új¯á\u0086i8|î\u0087w@\u008a\u0092«¿>ÿ0:Z\u0016¿Ñ×\u008d\\ë\u0090ÕÝ\u009ed+ã9\u001bÌ½ÀH0\u0085.\u0012fO6PÒXÖ\u0089Íç\u0096\u0007\u0092G¡ì\u0082\u000f\u001852]*ú\u009d\"jû\"\u001d¦¦M»bÜflTØi\u0007\u008a\u0010öë¯>\u009cd\u0095lÌÚ2¤t5¿V"
         .length();
      char var5 = '0';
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
                     b = var9;
                     c = new String[13];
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

                  var6 = "\u0096¿\u0001Y\u009d=·b\u007f,#ÿÐ¥¸Í è5\u0096]y\u0012µ0\u008a0f·Ì-\u0083½$\u008a\r\u0082¢+À:\u0016ñ³°\u008a\u009a¨¨\u000bÑ@%\u0090¦£rØÆ0L°1\u001aû\u009b\u0097\tT[\u0081õ\u0089";
                  var8 = "\u0096¿\u0001Y\u009d=·b\u007f,#ÿÐ¥¸Í è5\u0096]y\u0012µ0\u008a0f·Ì-\u0083½$\u008a\r\u0082¢+À:\u0016ñ³°\u008a\u009a¨¨\u000bÑ@%\u0090¦£rØÆ0L°1\u001aû\u009b\u0097\tT[\u0081õ\u0089"
                     .length();
                  var5 = 24;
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9086;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AB1B82", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AB1B82" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 13;
               case 1 -> 33;
               case 2 -> 44;
               case 3 -> 53;
               case 4 -> 21;
               case 5 -> 18;
               case 6 -> 63;
               case 7 -> 25;
               case 8 -> 36;
               case 9 -> 62;
               case 10 -> 37;
               case 11 -> 5;
               case 12 -> 1;
               case 13 -> 7;
               case 14 -> 32;
               case 15 -> 41;
               case 16 -> 58;
               case 17 -> 16;
               case 18 -> 3;
               case 19 -> 28;
               case 20 -> 22;
               case 21 -> 10;
               case 22 -> 17;
               case 23 -> 46;
               case 24 -> 39;
               case 25 -> 40;
               case 26 -> 31;
               case 27 -> 9;
               case 28 -> 12;
               case 29 -> 29;
               case 30 -> 61;
               case 31 -> 45;
               case 32 -> 0;
               case 33 -> 23;
               case 34 -> 56;
               case 35 -> 47;
               case 36 -> 60;
               case 37 -> 27;
               case 38 -> 19;
               case 39 -> 49;
               case 40 -> 14;
               case 41 -> 11;
               case 42 -> 20;
               case 43 -> 48;
               case 44 -> 34;
               case 45 -> 54;
               case 46 -> 42;
               case 47 -> 43;
               case 48 -> 24;
               case 49 -> 15;
               case 50 -> 57;
               case 51 -> 30;
               case 52 -> 35;
               case 53 -> 51;
               case 54 -> 26;
               case 55 -> 2;
               case 56 -> 55;
               case 57 -> 4;
               case 58 -> 38;
               case 59 -> 8;
               case 60 -> 59;
               case 61 -> 50;
               case 62 -> 6;
               default -> 52;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u00117\u0016\u0018\u007f\u0013\r-\u0014De\u0007\u001d._Ua\u000f\u001b+\u0005\u0018d\u000b\u000e)_Ý";
      f[1] = "\u0016\u000b(d\u0013'\n\u0011*8\t3\u001a\u0012a)\u000e \u001cW</\u0015&\u0010\u0017(d#=\u0016\u0015*+\u000f\u0001\u001c\r;#\u000f5";
      f[2] = "hx\u0002M04tb\u0000\u0011* daK\u0000.(bd\u0011M#1n$\u0016\u001a15bgK%-/sy";
      f[3] = "hP IpitJ\"\u0015j}dIi\u0004nubL3Icln\f5\u0002lxbPi\u0001mrs\f\u000e!mrsp\"\tfyuG5";
      f[4] = "\u000b|\u0019}Qh\u0017f\u001b!K|\u0007eP0Lo\u0001 \r6Wi\r`\u0019}px\u0010z\u0017=D";
      f[5] = "~DH\u00078$uKYHY*~@]\u0012";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "\u0015=\bf`\u001d\u001e2\u0019)\u001d\u0005\r5\u0010`";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = double.class;
      g[9] = "java/lang/Double";
      f[10] = "\u001b$qq\u0017M\u0007>s-\rY\u0017=8<\tQ\u00118bq\u0004H\u001dxe:\u0011L\u001d8qq&W\u00189d\f\u0000L\u0000?x8";
      f[11] = int.class;
      g[11] = "java/lang/Integer";
      f[12] = "\u001e5N6)F\u0002/Lj3R\u0012,\u0007{7Z\u0014)]62^\u0001+\u0007ȧ";
      f[13] = long.class;
      g[13] = "java/lang/Long";
      f[14] = "sQ\u0017u\u0013:x^\u0006:p7mX";
      f[15] = float.class;
      g[15] = "java/lang/Float";
      f[16] = "\u0003\u0012&l4\u000f\b\u001d7#X\f\u0006\u001f5lt";
      f[17] = "N\u001av\u000e2DN\u001aaR>KTQaL>^S 1\u0013m";
      f[18] = "bK<\r#H~Q>Q9\\nRu@>Oh\u0017(F%IdW<\r\u001fH`[>Q\u0002XyM2M6";
      f[19] = "hBNyL\u0006tXL%V\u0012d[\u00074R\u001ab^]y_\u0003n\u001e\\#W\u001ft\u001eF5T\u0016dDZym\u0010u_E;\\\u0012u";
      f[20] = "S\u000e@^\u000fHX\u0001Q\u0011r]J\u001bSR";
      f[21] = "\u001cg%\u0007r\u001d\u001cg2[~\u0012\u0006,2E~\u0007\u0001]`\u001c.";
      f[22] = "\u001db\u0011x\u0013\"\u0001x\u0013$\t6\u0011{X5\r>\u0017~\u0002x\b:\u0002|Xɿ";
      f[23] = "\u0014gR\u000f\u0017\u0014\u001b~P@}\u0005\u001doI\u000fU&\u0011tI\u000fM";
      f[24] = "Xi\u0015b\u001bTSf\u0004-sT]i\u0017";
      f[25] = "%z1(\u0003\u00199`3t\u0019\r)cxe\u001d\u0005/f\"(\u0010\u001c#&3p\u0014\u0002>{xt\u0014\u0002.m$(4\u001a/f\"T\u0014\u0002.m$45";
      f[26] = "&p\u0002\u0016/\u0018:j\u0000J5\f*iK[1\u0004,l\u0011\u0016<\u001d ,7M.\u0005,p-Y>\u0006\bR,";
      f[27] = "8\u0002d\u0007a($\u0018f[{<4\u001b-J\u007f42\u001ew\u0007r->^qL}92\u0002-ma< =lMv";
      f[28] = ">(|9Tr>(keX}$ck{Xh#\u0012;&\t";
      f[29] = "s\nE\u0001\u000fSs\nR]\u0003\\iARC\u0003In0\u0006\u001bT";
      f[30] = "zoZwZqzoM+V~`$M5VkgU\u0018j\u0003";
      f[31] = "scYLWdoy[\u0010Mp\u007fz\u0010\u0001Ixy\u007fJLDau?X\u0007Deic[LH~xdR\u0007\u000b\\suK\u000e@";
      f[32] = "\u000eCH$Y\u001a\u0012YJxC\u000e\u0002Z\u0001iD\u001d\u0004\u001fAe_\u0006\u0007XLk_\u0006\u000e_\u0001DD\u001b\bWFiJ\u001b\b^A^R\u001f\u0004";
      f[33] = ".o5?Ve2u7cLq\"v|rHy$s&?E`(3\u0015}Kr q!";
      f[34] = "{Wy[F?gM{\u0007\\+wN0\u0016X#qKj[U:}\u000bx\u0010U>aW{[Y%pPr\u0010\u001a\u0007{Ak\u0019Q\tuQ{\u0012[8m";
      f[35] = "U`$a4C|Y8{6\u001ffM(x}\u000ea^.= \bzX\"}4C]I?g:\u0003i\u0017";
      f[36] = "#.%y\u0004K>;}[EF&=";
      f[37] = "X\u00132M\u007f5q*.W}ik>>T6xl-8\u0011k~w+4Q\u007f5P:)Kqudd";
      f[38] = "q=\u001ec\u0018+w-\u0006\u001bɡQ.)\u001axG +-Le";
      f[39] = "*%q`\u0016^m%w{.L}%A}D~|5faHJjIbz\\O!.&`KK\u0011w z\u0013T!\"#k\u0011%";
      f[40] = ":O\u0006-,6{\u0006\u0002)UinC}29HdYA\u00158`oRG\"/\u00069\u0003[22|8[\u0001%U";
      f[41] = "Ns\tdfU\ts\u000f\u007f^A\u0018c<m:S\u0018\u001fYz>L\u001e`\u0019aaMu";
      f[42] = "\u0013`\u0017Ta\u0018\b2EAP\u0013\u0010oNB\u0007DN8\u0016.3\u0013N:\u001a_:L\r>";
      f[43] = "TrAVQ$RbY.Î^\u000evQ\\\b8\f}A\u00134cXqHGQ<QeK.\ndH1Z\u001e_gY3+";
      f[44] = "\u001c\u0004Ty\u00115\u001d\\\u000env KDix\f.@Wme\u001a3F8\u000fn\u000b,O]Pg\u001f/&\u0006W~\r\"XYK\u007f\nO";
      f[45] = "T@7\u0000H9\u0015@,\u001c-&\u0006\u0002\u0017\u0017I4\u0006$\u00064-v\u0019\u000f,E@5\u0010\u0013w~";
      f[46] = "d0\u0015(Tr$/\u00198%e94!-^v\t0\t-YgTy\u001dzHp3w\u0004{E\n";
      f[47] = "G)j,\u001d9Rqw/b9Ot\r\"\u0019.Dcd*\u001c7\u0016\u0012d0\u00106_{l5\td.{v9\b-Gss Z\\";
      f[48] = "\u001d11hii\u001b!)\u0010Վ\u0013Dq%nic\u0005q>r";
      f[49] = "V\f\\7=/\u0001\f^.\r7[\u000f\\8d;b\u0001\\(`]\u0000\u0012B'1;\u0002\u0019Rh\r";
      f[50] = "\u0016a~KQ?V~r[ Ь&)vWL6^ii[\\";
      f[51] = "\u0017\n#L\u0012$\u0016Ry[u4@Y$Wu5\u0016I<\u000b\u00107]P+1KdW\u000b4\u0001\u001egF\tE";
      f[52] = "\u0019\u0018^\u001e\u0006]\u001f\bFfΥ'\u0014\u001dR\u0018\u0012C\u0012\u0007_\u001b";
      f[53] = "O]7-:B[\u00168pKBFHg07UQ|k77YMH}K3BYM6,wXNI\u0006uqB\u0016V6 rS\u0014'";
      f[54] = "YF?Q? _V')ЎZ\u0003B/[f<\u0001I?\u0014";
      f[55] = "wg#S\"\u0018l5qF\u0013\u0018xy~N\u007f*,8\"\u0013\u0013Ao\u007fl\u0015uCdo#)";
      f[56] = "0t\u000fqh.1,Uf\u000f8p!\u0016Ws.k.\u0006\f2>w+\u0000im7c(i2j.q%\u0017mv/vHWiu/g6\but(\nw\u001b}jog4\u0012a1T4-\u0013wb*k1\u0012p\u000f";
      f[57] = "xSdp)K-Th&Ro[w\u001e\u001e7D W\"{bC,\u0001";
      f[58] = "\u0018\u001arLBy\u0004\u00189N-?tHi_Nz\u0011\u0017`KM\u0013I\u001f~ADv\u0016\u0016jB-";
      f[59] = "i$;\u0014ZOvy'\u0017bmNS\u0000+\u0005\u0018i%dB\u001aEu&";
      f[60] = ">m_A\u001878:\r\u001egu7c\u001f\u0013 e^n\u0019\f\rz7f\u001c\u0015_\u000b>m_A\u001878:\r\u001eg";
      f[61] = "v:#6Esp*;N͘\t).'-\u001ax,*q0";
      f[62] = "P\u0019b%o RVx'\u0003/A\u001da*e8`\u0006~*F%X\u0003z<\u0003uDYv=d{]X{G";
      f[63] = "\u001dd;\u0007,\f\u001bt#\u007f v\u0015%2\r5G\u0015`3BI\u0018Dy#\u0003x\u0018\u0001xl\u007f";
      f[64] = "*};\u0005\u0014Qvtf\t}a\rN_:}Y?7q\u001e\u0012\u00056j}";
      f[65] = ",8JzU{{8Hcew/8Su\"gF`Tb\u00175 b_rX\t,8JzU{{8Hce";
      f[66] = "\u0005\u0014\u001f~z\u0004UMXy\u0018\u0007k@Hn{\u000f\u000e\u001fAzxf";
      f[67] = "_Iq*u2G\u000b63\u0014(V\u000bi2x\u001a\u0007J6o%M\u0006\u001dt6}(Y\u0014`5\u0014s\u0001\r4$$&\u0002\u001c6U";
      f[68] = "\u0010B=\u0007xK\u0019\u001d~\u0003HT\u0012AfS\u001f\u0001B\u0010>?,\u0004\u000bSc@4FLJ";
      f[69] = "\u000e:\u0019/\u00056\u001aq\u0016rt7\u0007&D\u000f\u00130\u000b.I\"\u001d0\u000b'NI\u0011&W.S,D![x(t\u001e1\t)M+\u0017%\n@\u0017;\u0005)Q-T2\u0019rj~\u00123I=Z+\u0011\"KL";
      f[70] = "]\u000e}Ez\u0015[\u001ee=æoTIwBb\u0003JN'E";
      f[71] = "\u0017B>a\u0010\u0014BE27k.;rEN->rMi2\u0005\n\u0017\u0018n>S";
      f[72] = "~\u0001T2(DxV\u0006mW\u0016z\f\u0000q\t\u0011z\u0016\u0004\r>\u0003l\u0001\u0018d6\u0006uSi";
      f[73] = "\u001eD$Om\u0004\u0019\u0010+OV\b\u0013t8Sk\u0017I\u0011#\u00019\u0002";
      f[74] = "\u000e\u001eM\u001bK&\u000fF\u0017\f,1RN+X\u0016&\tS\u001b\r\u00157\u000b\"";
      f[75] = ":z~l#\r\"|g8\u001e\u001c7lW'w\u000b:qs&\u001e\u0018aoag{\u001a*vv]";
      f[76] = "\u0016t46>\u0002\bsd1C\u0000\u001e71 ?nG(.2.\u0010\u00184/5CS\u001307 &\f\u001a$4I";
      f[77] = "f7n\u000e5Zd|w\u0019\u000fZ`pq\u0010ch05-M6?2~`\u00124Rqw|I\u000f";
      f[78] = "\u000b!3-\n\u0004\u0014q27xS\r'~<x\u0004\u001az`>HES~dG";
      f[79] = "9\u0016\f\u0007dbj\u0017\u0019\u0007\u0015-[\u0015\u0002\u0010vh>J\u000b\u0004u\u0001fB\u0015\u000e|d9K\u0001\r\u0015";
      f[80] = "\u001bh\u0002\u001dkN\u001dx\u001aeň4D|\u0006\u00064EAxP\u001b";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(393508607467376L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(393508607467376L, 0L);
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
                     f[var4] = var19;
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
               var23 = D(393508607467376L, 0L);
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
         if (var8 != 219 && var8 != 243 && var8 != 'b' && var8 != 244) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_AB1B82" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
