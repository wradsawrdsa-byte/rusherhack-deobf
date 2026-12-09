package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class C_632E92 extends ThemeBase {
   private final NumberSetting<Float> Ǎ;
   private final NumberSetting<Float> ϻ;
   public static final BooleanSetting Ձ;
   private final EnumSetting<Enum_CB896F> Į;
   public static final BooleanSetting ԡ;
   public static final BooleanSetting Ӧ;
   public static final BooleanSetting ҧ;
   private Object ա;
   private final BooleanSetting Ɨ;
   public static final NumberSetting<Integer> ŵ;
   public static final boolean վ;
   private final NullSetting ϴ;
   public static C_632E92 Ւ;
   public static final BooleanSetting Ȱ;
   private Object ū;
   private final C_8137F7 Ǜ;
   private final BooleanSetting ѭ;
   public static final NumberSetting<Float> Ɔ;
   private final Timer ñ;
   public static final BooleanSetting և;
   private static final NullSetting д;
   public static final EnumSetting<Enum_068BC5> գ;
   public static final BooleanSetting ӫ;
   public static final NumberSetting<Integer> ћ;
   private final NumberSetting<Integer> ě;
   private final BooleanSetting ś;
   private final BooleanSetting ӵ;
   private static final NullSetting Д;
   private static boolean ө;
   private final C_801BC5 ȟ;
   private final C_88FB25 Ъ;
   private static final long c = C_D10D50.a(-4472471207120611121L, -8391766663675032455L, MethodHandles.lookup().lookupClass()).a(149614875292646L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;
   private static final Object[] u = new Object[194];
   private static final String[] v = new String[194];

   @Subscribe(
      stage = Stage.POST
   )
   private void ˢ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_632E92.c J
      // 003: ldc2_w 37265769501839
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4863539059253963468
      // 00b: lload 2
      // 00c: invokedynamic ß (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w 4850328808444867548
      // 019: lload 2
      // 01a: invokedynamic Ô (JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: aload 4
      // 021: ifnonnull 07f
      // 024: ifeq 07e
      // 027: goto 034
      // 02a: ldc2_w 4859392432633852887
      // 02d: lload 2
      // 02e: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: ldc2_w 4851294545301416270
      // 037: lload 2
      // 038: invokedynamic Ô (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w 4850183949176097135
      // 040: lload 2
      // 041: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: instanceof org/rusherhack/client/impl/C_93551E
      // 049: aload 4
      // 04b: ifnonnull 07f
      // 04e: goto 05b
      // 051: ldc2_w 4859392432633852887
      // 054: lload 2
      // 055: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: ifeq 07e
      // 05e: goto 06b
      // 061: ldc2_w 4859392432633852887
      // 064: lload 2
      // 065: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: bipush 3
      // 06c: bipush 5
      // 06d: iand
      // 06e: dup
      // 06f: dup
      // 070: pop2
      // 071: goto 082
      // 074: ldc2_w 4859392432633852887
      // 077: lload 2
      // 078: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: bipush 0
      // 07f: bipush 1
      // 080: dup
      // 081: pop2
      // 082: istore 5
      // 084: aload 6
      // 086: dup
      // 087: aload 4
      // 089: ifnonnull 163
      // 08c: ldc2_w 4848603756438493040
      // 08f: lload 2
      // 090: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: swap
      // 096: ldc2_w 4845993128064552923
      // 099: lload 2
      // 09a: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: if_acmpeq 160
      // 0a2: goto 0af
      // 0a5: ldc2_w 4859392432633852887
      // 0a8: lload 2
      // 0a9: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: iload 5
      // 0b1: ifeq 14c
      // 0b4: goto 0c1
      // 0b7: ldc2_w 4859392432633852887
      // 0ba: lload 2
      // 0bb: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: ldc2_w 4863808835983107491
      // 0c4: lload 2
      // 0c5: invokedynamic Ô (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w 4849877116154066785
      // 0cd: lload 2
      // 0ce: invokedynamic ß (JJ)J bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 6
      // 0d5: ldc2_w 4848603756438493040
      // 0d8: lload 2
      // 0d9: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w 4862060313108054914
      // 0e1: lload 2
      // 0e2: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 6
      // 0e9: ldc2_w 4845993128064552923
      // 0ec: lload 2
      // 0ed: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w 4862060313108054914
      // 0f5: lload 2
      // 0f6: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: sipush 28578
      // 0fe: ldc2_w 5388673886521953522
      // 101: lload 2
      // 102: lxor
      // 103: pop2
      // 104: pop
      // 105: ldc " TOOLTIP DEBUG 1: "
      // 107: dup_x2
      // 108: pop
      // 109: sipush 694
      // 10c: ldc2_w 4372000910152262101
      // 10f: lload 2
      // 110: lxor
      // 111: pop2
      // 112: pop
      // 113: ldc " <- "
      // 115: swap
      // 116: invokedynamic makeConcatWithConstants (JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 11b: bipush 4
      // 11c: bipush 5
      // 11d: ixor
      // 11e: dup
      // 11f: dup
      // 120: pop2
      // 121: anewarray 164
      // 124: bipush 1
      // 125: dup
      // 126: pop2
      // 127: dup
      // 128: bipush 3
      // 129: bipush 2
      // 12a: ishr
      // 12b: bipush 1
      // 12c: dup
      // 12d: pop2
      // 12e: new java/lang/Exception
      // 131: dup
      // 132: invokespecial java/lang/Exception.<init> ()V
      // 135: aastore
      // 136: ldc2_w 4846301083324629865
      // 139: lload 2
      // 13a: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: goto 14c
      // 142: ldc2_w 4859392432633852887
      // 145: lload 2
      // 146: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 6
      // 14e: ldc2_w 4861284618605957752
      // 151: lload 2
      // 152: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w 4863503869147981672
      // 15a: lload 2
      // 15b: invokedynamic l (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 6
      // 162: dup
      // 163: dup_x1
      // 164: ldc2_w 4848603756438493040
      // 167: lload 2
      // 168: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 4845993128064552923
      // 170: lload 2
      // 171: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w 4848603756438493040
      // 179: lload 2
      // 17a: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 4
      // 181: ifnonnull 1eb
      // 184: ifnonnull 1e0
      // 187: goto 194
      // 18a: ldc2_w 4859392432633852887
      // 18d: lload 2
      // 18e: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: iload 5
      // 196: ifeq 1df
      // 199: goto 1a6
      // 19c: ldc2_w 4859392432633852887
      // 19f: lload 2
      // 1a0: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: ldc2_w 4863808835983107491
      // 1a9: lload 2
      // 1aa: invokedynamic Ô (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w 4849877116154066785
      // 1b2: lload 2
      // 1b3: invokedynamic ß (JJ)J bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: sipush 22077
      // 1bb: ldc2_w 1552805191665399148
      // 1be: lload 2
      // 1bf: lxor
      // 1c0: pop2
      // 1c1: pop
      // 1c2: ldc " TOOLTIP DEBUG 2:"
      // 1c4: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1c9: ldc2_w 4861886980410093955
      // 1cc: lload 2
      // 1cd: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: goto 1df
      // 1d5: ldc2_w 4859392432633852887
      // 1d8: lload 2
      // 1d9: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: return
      // 1e0: aload 6
      // 1e2: ldc2_w 4848603756438493040
      // 1e5: lload 2
      // 1e6: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: instanceof org/rusherhack/core/setting/Setting
      // 1ee: aload 4
      // 1f0: ifnonnull 2ea
      // 1f3: ifeq 2a0
      // 1f6: goto 203
      // 1f9: ldc2_w 4859392432633852887
      // 1fc: lload 2
      // 1fd: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: aload 6
      // 205: ldc2_w 4848344808680148375
      // 208: lload 2
      // 209: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: ldc2_w 4846157543730851207
      // 211: lload 2
      // 212: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: checkcast java/lang/Boolean
      // 21a: ldc2_w 4860839457536431172
      // 21d: lload 2
      // 21e: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: aload 4
      // 225: ifnonnull 28a
      // 228: goto 235
      // 22b: ldc2_w 4859392432633852887
      // 22e: lload 2
      // 22f: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: athrow
      // 235: ifeq 29f
      // 238: goto 245
      // 23b: ldc2_w 4859392432633852887
      // 23e: lload 2
      // 23f: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: aload 6
      // 247: dup
      // 248: ldc2_w 4861284618605957752
      // 24b: lload 2
      // 24c: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: swap
      // 252: ldc2_w 4862485317624503940
      // 255: lload 2
      // 256: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w 4846157543730851207
      // 25e: lload 2
      // 25f: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: checkcast java/lang/Float
      // 267: ldc2_w 4849188499882022254
      // 26a: lload 2
      // 26b: invokedynamic l (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ldc 1000.0
      // 272: fmul
      // 273: f2d
      // 274: ldc2_w 4861160901554383654
      // 277: lload 2
      // 278: invokedynamic l (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: goto 28a
      // 280: ldc2_w 4859392432633852887
      // 283: lload 2
      // 284: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: aload 4
      // 28c: ifnonnull 2ea
      // 28f: ifne 2a0
      // 292: goto 29f
      // 295: ldc2_w 4859392432633852887
      // 298: lload 2
      // 299: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: athrow
      // 29f: return
      // 2a0: aload 6
      // 2a2: dup
      // 2a3: ldc2_w 4861284618605957752
      // 2a6: lload 2
      // 2a7: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: aload 4
      // 2ae: ifnonnull 345
      // 2b1: swap
      // 2b2: ldc2_w 4861798376617287557
      // 2b5: lload 2
      // 2b6: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: ldc2_w 4846157543730851207
      // 2be: lload 2
      // 2bf: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: checkcast java/lang/Float
      // 2c7: ldc2_w 4849188499882022254
      // 2ca: lload 2
      // 2cb: invokedynamic l (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc 1000.0
      // 2d2: fmul
      // 2d3: f2d
      // 2d4: ldc2_w 4861160901554383654
      // 2d7: lload 2
      // 2d8: invokedynamic l (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: goto 2ea
      // 2e0: ldc2_w 4859392432633852887
      // 2e3: lload 2
      // 2e4: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: athrow
      // 2ea: ifne 339
      // 2ed: iload 5
      // 2ef: ifeq 338
      // 2f2: goto 2ff
      // 2f5: ldc2_w 4859392432633852887
      // 2f8: lload 2
      // 2f9: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: athrow
      // 2ff: ldc2_w 4863808835983107491
      // 302: lload 2
      // 303: invokedynamic Ô (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: ldc2_w 4849877116154066785
      // 30b: lload 2
      // 30c: invokedynamic ß (JJ)J bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: sipush 18507
      // 314: ldc2_w 2899838057695521556
      // 317: lload 2
      // 318: lxor
      // 319: pop2
      // 31a: pop
      // 31b: ldc " TOOLTIP DEBUG 4:"
      // 31d: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 322: ldc2_w 4861886980410093955
      // 325: lload 2
      // 326: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: goto 338
      // 32e: ldc2_w 4859392432633852887
      // 331: lload 2
      // 332: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: return
      // 339: aload 6
      // 33b: dup
      // 33c: ldc2_w 4848603756438493040
      // 33f: lload 2
      // 340: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 348: astore 0
      // 349: ldc2_w 4848603756438493040
      // 34c: lload 2
      // 34d: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: dup
      // 353: astore 8
      // 355: aload 4
      // 357: ifnonnull 37c
      // 35a: instanceof org/rusherhack/core/feature/IFeature
      // 35d: ifeq 38c
      // 360: goto 36d
      // 363: ldc2_w 4859392432633852887
      // 366: lload 2
      // 367: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: athrow
      // 36d: aload 8
      // 36f: goto 37c
      // 372: ldc2_w 4859392432633852887
      // 375: lload 2
      // 376: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: athrow
      // 37c: checkcast org/rusherhack/core/feature/IFeature
      // 37f: dup
      // 380: astore 7
      // 382: ldc2_w 4846508832090227925
      // 385: lload 2
      // 386: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: astore 0
      // 38c: aload 0
      // 38d: aload 4
      // 38f: ifnonnull 3a3
      // 392: ifnull 3af
      // 395: goto 3a2
      // 398: ldc2_w 4859392432633852887
      // 39b: lload 2
      // 39c: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: athrow
      // 3a2: aload 0
      // 3a3: ldc2_w 4861991233403058750
      // 3a6: lload 2
      // 3a7: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: ifeq 3ba
      // 3af: return
      // 3b0: ldc2_w 4859392432633852887
      // 3b3: lload 2
      // 3b4: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: athrow
      // 3ba: fconst_1
      // 3bb: fstore 7
      // 3bd: ldc2_w 4851294545301416270
      // 3c0: lload 2
      // 3c1: invokedynamic Ô (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: ldc2_w 4850183949176097135
      // 3c9: lload 2
      // 3ca: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: dup
      // 3d0: astore 9
      // 3d2: instanceof org/rusherhack/client/impl/C_93551E
      // 3d5: aload 4
      // 3d7: ifnonnull 3ff
      // 3da: ifeq 3fd
      // 3dd: goto 3ea
      // 3e0: ldc2_w 4859392432633852887
      // 3e3: lload 2
      // 3e4: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: athrow
      // 3ea: aload 9
      // 3ec: checkcast org/rusherhack/client/impl/C_93551E
      // 3ef: dup
      // 3f0: astore 8
      // 3f2: ldc2_w 4861933254982792506
      // 3f5: lload 2
      // 3f6: invokedynamic l (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: fstore 7
      // 3fd: iload 5
      // 3ff: ifeq 445
      // 402: ldc2_w 4863808835983107491
      // 405: lload 2
      // 406: invokedynamic Ô (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: ldc2_w 4849877116154066785
      // 40e: lload 2
      // 40f: invokedynamic ß (JJ)J bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: aload 0
      // 415: fload 7
      // 417: sipush 4313
      // 41a: ldc2_w 1077487176331293592
      // 41d: lload 2
      // 41e: lxor
      // 41f: pop2
      // 420: pop
      // 421: ldc_w " TOOLTIP DEBUG 5: "
      // 424: dup_x2
      // 425: pop
      // 426: ldc_w " "
      // 429: swap
      // 42a: invokedynamic makeConcatWithConstants (JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 42f: ldc2_w 4861886980410093955
      // 432: lload 2
      // 433: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: goto 445
      // 43b: ldc2_w 4859392432633852887
      // 43e: lload 2
      // 43f: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: athrow
      // 445: aload 6
      // 447: aconst_null
      // 448: aload 6
      // 44a: aload 1
      // 44b: ldc2_w 4851278021944338792
      // 44e: lload 2
      // 44f: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: aload 0
      // 455: ldc2_w 4863857603169704617
      // 458: lload 2
      // 459: invokedynamic ß (JJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: ldc2_w 4860665225286887506
      // 461: lload 2
      // 462: invokedynamic ß (JJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: fload 7
      // 469: ldc2_w 4863325719984507289
      // 46c: lload 2
      // 46d: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDFJJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: ldc2_w 4848603756438493040
      // 475: lload 2
      // 476: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: return
   }

   private void X(class_332 param1, String param2, double param3, double param5, float param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_632E92.c J
      // 003: ldc2_w 7441657596329
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w -2424937566206789654
      // 00c: lload 8
      // 00e: invokedynamic ß (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 10
      // 015: aload 0
      // 016: astore 13
      // 018: aload 13
      // 01a: ldc2_w -2422472632403537171
      // 01d: lload 8
      // 01f: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w -2420924784800452447
      // 027: lload 8
      // 029: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: checkcast java/lang/Boolean
      // 031: ldc2_w -2426581911661524638
      // 034: lload 8
      // 036: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifne 04a
      // 03e: return
      // 03f: ldc2_w -2425715564112302351
      // 042: lload 8
      // 044: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 1
      // 04b: ldc2_w -2420097292910426185
      // 04e: lload 8
      // 050: invokedynamic l (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 11
      // 057: ldc2_w -2421502546949541231
      // 05a: lload 8
      // 05c: invokedynamic ß (JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 12
      // 063: ldc2_w -2421750448571096828
      // 066: lload 8
      // 068: invokedynamic ß (JJ)Lorg/rusherhack/client/api/system/Fonts; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w -2420238934106758983
      // 070: lload 8
      // 072: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 0
      // 078: ldc2_w -2416913957192944536
      // 07b: lload 8
      // 07d: invokedynamic Ô (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -2422189247421784220
      // 085: lload 8
      // 087: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -2420745724238749635
      // 08f: lload 8
      // 091: invokedynamic l (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: i2d
      // 097: dstore 14
      // 099: aload 13
      // 09b: ldc2_w -2422055972441959552
      // 09e: lload 8
      // 0a0: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -2420924784800452447
      // 0a8: lload 8
      // 0aa: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: checkcast java/lang/Boolean
      // 0b2: ldc2_w -2426581911661524638
      // 0b5: lload 8
      // 0b7: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ifeq 0e3
      // 0bf: aload 0
      // 0c0: aload 2
      // 0c1: dload 14
      // 0c3: fload 7
      // 0c5: f2d
      // 0c6: ddiv
      // 0c7: ldc2_w 4.0
      // 0ca: ddiv
      // 0cb: ldc2_w -2422270514001845214
      // 0ce: lload 8
      // 0d0: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;DJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0ee
      // 0d8: ldc2_w -2425715564112302351
      // 0db: lload 8
      // 0dd: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 2
      // 0e4: ldc2_w -2421290124063139618
      // 0e7: lload 8
      // 0e9: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: astore 16
      // 0f0: dconst_0
      // 0f1: dstore 17
      // 0f3: ldc2_w 4.0
      // 0f6: dstore 19
      // 0f8: aload 16
      // 0fa: ldc2_w -2421045507804995944
      // 0fd: lload 8
      // 0ff: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: dup
      // 105: astore 21
      // 107: ldc2_w -2425099558311070248
      // 10a: lload 8
      // 10c: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ifeq 16b
      // 114: aload 21
      // 116: ldc2_w -2424771528540671290
      // 119: lload 8
      // 11b: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: checkcast java/lang/String
      // 123: astore 22
      // 125: dload 17
      // 127: aload 0
      // 128: aload 22
      // 12a: ldc2_w -2427027373231811710
      // 12d: lload 8
      // 12f: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w 10.0
      // 137: dadd
      // 138: ldc2_w -2418464867128137984
      // 13b: lload 8
      // 13d: invokedynamic ß (DDJJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: dstore 17
      // 144: dload 19
      // 146: aload 0
      // 147: ldc2_w -2419936106223821115
      // 14a: lload 8
      // 14c: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: dconst_1
      // 152: dadd
      // 153: dadd
      // 154: dstore 19
      // 156: aload 10
      // 158: ifnonnull 294
      // 15b: aload 21
      // 15d: goto 107
      // 160: ldc2_w -2425715564112302351
      // 163: lload 8
      // 165: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: dload 3
      // 16c: dload 17
      // 16e: fload 7
      // 170: f2d
      // 171: dmul
      // 172: dadd
      // 173: dload 14
      // 175: aload 10
      // 177: ifnonnull 1a6
      // 17a: dcmpl
      // 17b: ifle 1a8
      // 17e: goto 18c
      // 181: ldc2_w -2425715564112302351
      // 184: lload 8
      // 186: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: dload 3
      // 18d: dup2
      // 18e: dload 17
      // 190: fload 7
      // 192: f2d
      // 193: dmul
      // 194: dadd
      // 195: dload 14
      // 197: dsub
      // 198: goto 1a6
      // 19b: ldc2_w -2425715564112302351
      // 19e: lload 8
      // 1a0: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: dsub
      // 1a7: dstore 3
      // 1a8: aload 11
      // 1aa: ldc2_w -2419263811285572933
      // 1ad: lload 8
      // 1af: invokedynamic l (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 11
      // 1b6: dload 3
      // 1b7: d2f
      // 1b8: dload 5
      // 1ba: d2f
      // 1bb: ldc2_w -2419140054789788148
      // 1be: lload 8
      // 1c0: invokedynamic l (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: aload 11
      // 1c7: fload 7
      // 1c9: dup
      // 1ca: ldc2_w -2422155537060102872
      // 1cd: lload 8
      // 1cf: invokedynamic l (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 11
      // 1d6: fconst_0
      // 1d7: ldc_w 6.0
      // 1da: ldc2_w -2419140054789788148
      // 1dd: lload 8
      // 1df: invokedynamic l (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 12
      // 1e6: aload 1
      // 1e7: aload 0
      // 1e8: ldc2_w -2425528963362273473
      // 1eb: lload 8
      // 1ed: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: aload 0
      // 1f5: ldc2_w -2423451114432637701
      // 1f8: lload 8
      // 1fa: invokedynamic Ô (JJ)Lorg/rusherhack/client/impl/Module_704912; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc2_w -2422839523865583256
      // 202: lload 8
      // 204: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ldc2_w -2420924784800452447
      // 20c: lload 8
      // 20e: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: checkcast java/lang/Boolean
      // 216: ldc2_w -2426581911661524638
      // 219: lload 8
      // 21b: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w -2425594598089868169
      // 223: lload 8
      // 225: invokedynamic l (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: aload 12
      // 22c: dconst_0
      // 22d: dup2
      // 22e: dload 17
      // 230: dload 19
      // 232: fconst_1
      // 233: ldc2_w -2421882374861450205
      // 236: lload 8
      // 238: invokedynamic Ô (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w -2420498260842294729
      // 240: lload 8
      // 242: invokedynamic l (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: aload 13
      // 249: ldc2_w -2424572897492010400
      // 24c: lload 8
      // 24e: invokedynamic Â (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w -2420924784800452447
      // 256: lload 8
      // 258: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: checkcast java/lang/Integer
      // 260: ldc2_w -2418953568876465671
      // 263: lload 8
      // 265: invokedynamic l (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: ldc2_w -2426396868235287026
      // 26d: lload 8
      // 26f: invokedynamic ß (IIJJ)I bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: aload 13
      // 276: ldc2_w -2418821452100830991
      // 279: lload 8
      // 27b: invokedynamic l (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w -2420498260842294729
      // 283: lload 8
      // 285: invokedynamic l (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ldc2_w -2423817244402213879
      // 28d: lload 8
      // 28f: invokedynamic l (Ljava/lang/Object;DDDDFIIJJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: aload 11
      // 296: ldc_w 6.0
      // 299: ldc_w 3.0
      // 29c: ldc2_w -2419140054789788148
      // 29f: lload 8
      // 2a1: invokedynamic l (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: dconst_0
      // 2a7: dstore 21
      // 2a9: aload 16
      // 2ab: ldc2_w -2421045507804995944
      // 2ae: lload 8
      // 2b0: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: astore 1
      // 2b6: pop
      // 2b7: aload 1
      // 2b8: ldc2_w -2425099558311070248
      // 2bb: lload 8
      // 2bd: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: ifeq 303
      // 2c5: aload 1
      // 2c6: ldc2_w -2424771528540671290
      // 2c9: lload 8
      // 2cb: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: checkcast java/lang/String
      // 2d3: astore 2
      // 2d4: aload 10
      // 2d6: ifnonnull 31c
      // 2d9: aload 1
      // 2da: aload 0
      // 2db: aload 2
      // 2dc: dconst_0
      // 2dd: dload 21
      // 2df: bipush -1
      // 2e0: bipush 1
      // 2e1: dup
      // 2e2: pop2
      // 2e3: ldc2_w -2426874804203132783
      // 2e6: lload 8
      // 2e8: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: dload 21
      // 2ef: aload 0
      // 2f0: ldc2_w -2419936106223821115
      // 2f3: lload 8
      // 2f5: invokedynamic l (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: dconst_1
      // 2fb: dadd
      // 2fc: dadd
      // 2fd: dstore 21
      // 2ff: pop2
      // 300: goto 2b8
      // 303: aload 12
      // 305: ldc2_w -2426605883755429050
      // 308: lload 8
      // 30a: invokedynamic l (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: aload 11
      // 311: ldc2_w -2423396318596469491
      // 314: lload 8
      // 316: invokedynamic l (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: pop
      // 31c: return
   }

   public C_88FB25 č() {
      long var1 = c ^ 26069113504027L;
      long var10001 = 6264486791850961657L;
      return this.Ъ;
   }

   @Subscribe
   private void ż(EventRusherHack$PostInit param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_632E92.c J
      // 03: ldc2_w 124834144513769
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5109171684377423702
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Enum_068BC5.ĥ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -5103706647452238184
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/C_632E92.ө Z
      // 20: aload 4
      // 22: ifnonnull 68
      // 25: ifne 9c
      // 28: goto 38
      // 2b: ldc2_w -5109800217386006095
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast net/minecraft/class_151
      // 34: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37: athrow
      // 38: ldc2_w -5103086967299391213
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: getstatic org/rusherhack/client/impl/Module_653C6C.Ĺ Lorg/rusherhack/core/setting/NumberSetting;
      // 41: ldc2_w -5105020455185885215
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4a: checkcast java/lang/Float
      // 4d: ldc2_w -5103256424125665528
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual java/lang/Float.floatValue ()F
      // 56: fconst_1
      // 57: fcmpl
      // 58: goto 68
      // 5b: ldc2_w -5109800217386006095
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: checkcast net/minecraft/class_151
      // 64: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67: athrow
      // 68: ifeq 9c
      // 6b: ldc2_w -5110680059847313018
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: getstatic org/rusherhack/client/impl/C_632E92.ҧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 74: bipush 2
      // 75: bipush 5
      // 76: iand
      // 77: bipush 1
      // 78: dup
      // 79: pop2
      // 7a: ldc2_w -5107677151455979643
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 83: ldc2_w -5108749821837362200
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 8c: goto 9c
      // 8f: ldc2_w -5109800217386006095
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: return
   }

   static {
      long var20 = c ^ 138649432476394L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[41];
      int var16 = 0;
      String var15 = "Ê|&Ø\u0080Ê&Û~ª\u0096´®í\u001a\"\u0010Jãs×«ÿ¤÷ñs×\u0002é\u008cå\u0084\u0010¡A>ì\u0082W8¢w7nµp)\"\f8ª½L2è+Rß÷¾<r®O6\u0004\u000bÉTl\u008bAP\u009fÛË1Iýçw[î\u0096,Uµï\u0080\u008eu\u0012\u001b%\u0004â¡ìw\u001b\u001a+jg\u009eNP\n/\u0015ÊxU®_Ï{d2lÆfoÝç~\u0005*0'îxU\u001eU\u008d\u0018o\u009b¼\u0081\u0080Z\u0093»°÷÷Â\u0086ü\u009f\u001ek9ÍæÊz-\u0006\u0092àJ#\u00ad´ÖÎ@>Òø\u0011ÝÿaÍò\u0094\u0018[Å\u009dSî}(\u0080\u0015Ü½\u001e\u0017XîÙåÅz'\u001e±A\u0089n1¡\"¿öÈäæ\u0012Õ>´Pj\u0018\u0004 ·k¢*\u0097\u0010k;í8DPó#|È\u001e ëõMD\u0010Ý\u0019\u001bKëÆ\u009cð-\u0089ãÄ¤\bÖ-\u0010\u001b®®ga@\u008cTå\u009dQ!\u00adYs©\u0018\u0082¯6Q\u0086\u0005\u009d\u0087Ø¢¡Å8í¡¾¹\u0017Úú\u0083Î§5\u0010ô/\u001aåd0\u001fÁmË©¬ùl\u00ad\u0004P\u0014\u0089\f\u000fº0UL;oxíPñ\u001b×^ú\u00114\r@\u000eú\u001d\u008a\u008d\u008fn{²·\u0004\u008f\u0095~\u0085RÒªµÏé\u008aË°®\u009dsÀ\u008ch'\u008fÄ\u000f\u0093g_Û\u0007ý\u0086I\u0005\u0002\u009f4&D:\u0089 ÐÔ\u0010£|\u0002A8tý\u0081Vô}+\u001d\u0084\u0088DR\u000fY5\u008cü4\u00865¡\u0005v8±Þf\u0080³é\u0019\f\u0006&\u0010B\u000bãó¾5^Ñ\u001b)¨Í\u0089^\u0081g$\u0001Øøô\u0018þkVÁI\u0093´ÿYs\u008dppm5\u008e\f\b\u0016\u000f\\y,³\u0018q`ì\u001fþ\u008cÂý³Þ\u0092\\¡\u0097\u0091ßØ\u009dÊ÷ìNÃù\u0018X\u0087É\u0081òÌ\u0087ÙR+2§]^+ \u0011\u0006G\\¦ÏeÙ \rì\u001a\u001atg\u0083\u008d^\u008bøð\u001d¬úûZ\u00889Ñ\nÓ`\tCò\u001b¯m¾!\u0086 ÁÝIhÍ\u0010ü\u0089\u0005È.þt\u0096|¬x\u008bìq¾ÖÑ´\u0082ï(1í\u009f\\?\u0018\u008c»æÌÒá\u008a0Ð\u0017\fþ§Ük©\u0083U\u0091û\u001e\\Û8 à¼B\u0087UÄt\u0005=9\u001d¥é§\u00adIµï`óÈ-!óó¾wW¨\\s§(È\u0018òxA9×}Çòôà\u0090b*\u0018-\u0010\u009f6ß\u0005, *\u0096´ðð+\u0082Y\u0085¹`qÑ\u0012<Ï(\u000f×ä×û\n¨$D;\u0094ýÌiãíx[©Ù\u0013ñÝd\u001d\u0096V\u0082\u0082é+m!él/\u0081ÜMï Å Í2¿v\u0080\u0080\u00adkÛA5\u0082\u001d\u008eØ-#\u001bì.6\"·X_vÄ\u001d\u0093\u000f rMh4\u0086BA?\u0094_\u0010¹)¶6\u0088\\õõ¯\u0017õí\u009f´\u009fýÅÚg5N\u0010£S|\u0080\u0093C2_,ññ××Ê¡W0Æ¥`cû\u0092¨HZcK xÍ\u001c5ý\u00ad\u0093\u0095ìëyÏ@è\u000b.}¾#4©w'¨¶©\u0087\u008d,Ð\u0004ÿí`±¾\u0010Ëê\u008d¾U.Y\tL\u0006¥M»þí[(®òïþt_k\u0015\u000b¹\u008cî,dc/Mº'\u009d\u009b\"ºâmÃ*Ûs\u0006ZèM(3V¿P\u001d\u000e\u0010\u001eK\u009f\u0006½(9}Ú y\u0096\u0091êT\u0090\u0010\u0095þ'¼\u0001°)\u0098\u0092;\u001fDMÁoK\u00109\u009f\u000e~YY\u008c\u0006ï5\u0003\rvÛÌf ¨«Å\u008c\u0089qïÆ\u009e\u0003×d\u0000Olâ;ûÆ`\u0086\u0012v\u0014\u0085\u0005\u0085©ô8i\"\u0010#À<îòç~\u0082# `Øu&\u000b-\u0010r\u009cóº\u0091i¤÷:FKnw£¹\u008d ¡ééñlO\u0083Ì\u0018~2_Õ\u001b0^dM»#>ól¯ZÍËu\u000f4îp\u0010n}``\u0095rä\fÐ[\u008cm8\u0013\u0083Ð(Uð@UQ\u0094²\u0099c×Ú$¹O\u00ad\u0016¹\u0016\u0085!r½\u00011@É\u000e\r\u0084\u000e5ÚõÒ»\u00977_\u0017\u001f\u0010]#°hØÄÿÿ¸q\u0084&z\u00915ð\u0010ÔåÑDÔ\u0000KE\u001apQ\u00025\u009f\u008dy";
      int var17 = "Ê|&Ø\u0080Ê&Û~ª\u0096´®í\u001a\"\u0010Jãs×«ÿ¤÷ñs×\u0002é\u008cå\u0084\u0010¡A>ì\u0082W8¢w7nµp)\"\f8ª½L2è+Rß÷¾<r®O6\u0004\u000bÉTl\u008bAP\u009fÛË1Iýçw[î\u0096,Uµï\u0080\u008eu\u0012\u001b%\u0004â¡ìw\u001b\u001a+jg\u009eNP\n/\u0015ÊxU®_Ï{d2lÆfoÝç~\u0005*0'îxU\u001eU\u008d\u0018o\u009b¼\u0081\u0080Z\u0093»°÷÷Â\u0086ü\u009f\u001ek9ÍæÊz-\u0006\u0092àJ#\u00ad´ÖÎ@>Òø\u0011ÝÿaÍò\u0094\u0018[Å\u009dSî}(\u0080\u0015Ü½\u001e\u0017XîÙåÅz'\u001e±A\u0089n1¡\"¿öÈäæ\u0012Õ>´Pj\u0018\u0004 ·k¢*\u0097\u0010k;í8DPó#|È\u001e ëõMD\u0010Ý\u0019\u001bKëÆ\u009cð-\u0089ãÄ¤\bÖ-\u0010\u001b®®ga@\u008cTå\u009dQ!\u00adYs©\u0018\u0082¯6Q\u0086\u0005\u009d\u0087Ø¢¡Å8í¡¾¹\u0017Úú\u0083Î§5\u0010ô/\u001aåd0\u001fÁmË©¬ùl\u00ad\u0004P\u0014\u0089\f\u000fº0UL;oxíPñ\u001b×^ú\u00114\r@\u000eú\u001d\u008a\u008d\u008fn{²·\u0004\u008f\u0095~\u0085RÒªµÏé\u008aË°®\u009dsÀ\u008ch'\u008fÄ\u000f\u0093g_Û\u0007ý\u0086I\u0005\u0002\u009f4&D:\u0089 ÐÔ\u0010£|\u0002A8tý\u0081Vô}+\u001d\u0084\u0088DR\u000fY5\u008cü4\u00865¡\u0005v8±Þf\u0080³é\u0019\f\u0006&\u0010B\u000bãó¾5^Ñ\u001b)¨Í\u0089^\u0081g$\u0001Øøô\u0018þkVÁI\u0093´ÿYs\u008dppm5\u008e\f\b\u0016\u000f\\y,³\u0018q`ì\u001fþ\u008cÂý³Þ\u0092\\¡\u0097\u0091ßØ\u009dÊ÷ìNÃù\u0018X\u0087É\u0081òÌ\u0087ÙR+2§]^+ \u0011\u0006G\\¦ÏeÙ \rì\u001a\u001atg\u0083\u008d^\u008bøð\u001d¬úûZ\u00889Ñ\nÓ`\tCò\u001b¯m¾!\u0086 ÁÝIhÍ\u0010ü\u0089\u0005È.þt\u0096|¬x\u008bìq¾ÖÑ´\u0082ï(1í\u009f\\?\u0018\u008c»æÌÒá\u008a0Ð\u0017\fþ§Ük©\u0083U\u0091û\u001e\\Û8 à¼B\u0087UÄt\u0005=9\u001d¥é§\u00adIµï`óÈ-!óó¾wW¨\\s§(È\u0018òxA9×}Çòôà\u0090b*\u0018-\u0010\u009f6ß\u0005, *\u0096´ðð+\u0082Y\u0085¹`qÑ\u0012<Ï(\u000f×ä×û\n¨$D;\u0094ýÌiãíx[©Ù\u0013ñÝd\u001d\u0096V\u0082\u0082é+m!él/\u0081ÜMï Å Í2¿v\u0080\u0080\u00adkÛA5\u0082\u001d\u008eØ-#\u001bì.6\"·X_vÄ\u001d\u0093\u000f rMh4\u0086BA?\u0094_\u0010¹)¶6\u0088\\õõ¯\u0017õí\u009f´\u009fýÅÚg5N\u0010£S|\u0080\u0093C2_,ññ××Ê¡W0Æ¥`cû\u0092¨HZcK xÍ\u001c5ý\u00ad\u0093\u0095ìëyÏ@è\u000b.}¾#4©w'¨¶©\u0087\u008d,Ð\u0004ÿí`±¾\u0010Ëê\u008d¾U.Y\tL\u0006¥M»þí[(®òïþt_k\u0015\u000b¹\u008cî,dc/Mº'\u009d\u009b\"ºâmÃ*Ûs\u0006ZèM(3V¿P\u001d\u000e\u0010\u001eK\u009f\u0006½(9}Ú y\u0096\u0091êT\u0090\u0010\u0095þ'¼\u0001°)\u0098\u0092;\u001fDMÁoK\u00109\u009f\u000e~YY\u008c\u0006ï5\u0003\rvÛÌf ¨«Å\u008c\u0089qïÆ\u009e\u0003×d\u0000Olâ;ûÆ`\u0086\u0012v\u0014\u0085\u0005\u0085©ô8i\"\u0010#À<îòç~\u0082# `Øu&\u000b-\u0010r\u009cóº\u0091i¤÷:FKnw£¹\u008d ¡ééñlO\u0083Ì\u0018~2_Õ\u001b0^dM»#>ól¯ZÍËu\u000f4îp\u0010n}``\u0095rä\fÐ[\u008cm8\u0013\u0083Ð(Uð@UQ\u0094²\u0099c×Ú$¹O\u00ad\u0016¹\u0016\u0085!r½\u00011@É\u000e\r\u0084\u000e5ÚõÒ»\u00977_\u0017\u001f\u0010]#°hØÄÿÿ¸q\u0084&z\u00915ð\u0010ÔåÑDÔ\u0000KE\u001apQ\u00025\u009f\u008dy"
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var64 = d(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var64;
                  if ((var24 += var14) >= var17) {
                     h = var18;
                     i = new String[41];
                     p = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "Ó\u008e\u0083\u0093\u0007~Ë\u009c\u0091¤Ï\u008aga¬ùT±ïÝ\u000e¿ÎEAúÏ&\f;=\u001eâ°\u0003Fï\u0012È4\u000eõJÕ\u0002ä\nôÙÏ°\"ü\u009dµ*ý\u0004Ïyp\u0097õ\u009e";
                     int var5 = "Ó\u008e\u0083\u0093\u0007~Ë\u009c\u0091¤Ï\u008aga¬ùT±ïÝ\u000e¿ÎEAúÏ&\f;=\u001eâ°\u0003Fï\u0012È4\u000eõJÕ\u0002ä\nôÙÏ°\"ü\u009dµ*ý\u0004Ïyp\u0097õ\u009e"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var68 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var105 = -1;

                        while (true) {
                           long var8 = var68;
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
                           long var162 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var105) {
                              case 0:
                                 var28[var10001] = var162;
                                 if (var2 >= var5) {
                                    n = var6;
                                    o = new Integer[10];
                                    short var29 = 21387;
                                    long var50 = 2542053255209086633L ^ var20;
                                    long var51 = -7125650893139581856L;
                                    String var30 = "<enc:6a67e945>";
                                    int var52 = 29957;
                                    long var70 = 2647758529887979580L ^ var20;
                                    long var71 = -7123735412515194467L;
                                    String var53 = Animation.$("<enc:22887352>");
                                    long var72 = -7121434938934792962L;
                                    String var31 = System.getProperty(var30, var53);
                                    var52 = (short)1540;
                                    long var73 = 7887796828369664802L ^ var20;
                                    long var74 = -7125650893139581856L;
                                    String var55 = Pair.$("<[=L");
                                    long var75 = -7121237256466951200L;
                                    վ = var31.equalsIgnoreCase(var55);
                                    int var32 = 3 ^ 3;
                                    boolean var76 = true;
                                    long var56 = -7122176416947234149L;
                                    ө = (boolean)var32;
                                    short var77 = 21221;
                                    long var107 = 3693011980631797705L ^ var20;
                                    long var108 = -7123735412515194467L;
                                    String var78 = Animation.$("<enc:7fc998ef>");
                                    short var109 = 5721;
                                    var162 = 3863861825312107379L ^ var20;
                                    var162 = -7125650893139581856L;
                                    String var110 = Pair.$("<enc:18723aac>");
                                    int var165 = 5 >> 2;
                                    int var10006 = 5 >> 2;
                                    long var10005 = -7124996831764057210L;
                                    BooleanSetting var33 = new BooleanSetting(var78, var110, Boolean.valueOf((boolean)var165));
                                    Consumer var57 = var0x -> {
                                       long var1x = c ^ 101901070375904L;
                                       int var10000x = 3 & 5;
                                       int var10002x = 3 & 5;
                                       long var10001x = 5486177080179936145L;
                                       ө = (boolean)var10000x;
                                    };
                                    long var79 = -7128906289617796377L;
                                    ҧ = var33.onChange(var57);
                                    short var80 = 26513;
                                    long var111 = 5456501160930564794L ^ var20;
                                    long var112 = -7123735412515194467L;
                                    Д = new NullSetting(Animation.$("<enc:4d0ad526>"));
                                    short var81 = 6451;
                                    long var113 = 7028358104927511607L ^ var20;
                                    long var114 = -7125650893139581856L;
                                    String var82 = Pair.$("m!D");
                                    short var115 = 166;
                                    var162 = 2208840489912876419L ^ var20;
                                    var162 = -7123735412515194467L;
                                    String var116 = Animation.$("<enc:2c792d36>");
                                    int var168 = 4 ^ 5;
                                    var10006 = 4 ^ 5;
                                    var10005 = -7124996831764057210L;
                                    Ȱ = new BooleanSetting(var82, var116, Boolean.valueOf((boolean)var168));
                                    short var83 = 29906;
                                    long var117 = 1395726730527787490L ^ var20;
                                    long var118 = -7125650893139581856L;
                                    String var84 = Pair.$("<enc:1f44c6b6>");
                                    var162 = -7126817114204589201L;
                                    Float var119 = 0.4F;
                                    var10005 = -7126817114204589201L;
                                    Float var170 = 0.0F;
                                    long var211 = -7126817114204589201L;
                                    Ɔ = new NumberSetting<>(var84, var119, var170, 1.0F);
                                    short var85 = 19703;
                                    long var120 = 3333290819014160844L ^ var20;
                                    long var121 = -7123735412515194467L;
                                    String var86 = Animation.$("<enc:166a38a8>");
                                    int var122 = 3 & 5;
                                    int var192 = 3 & 5;
                                    var162 = -7124996831764057210L;
                                    Ձ = new BooleanSetting(var86, Boolean.valueOf((boolean)var122));
                                    short var87 = 16863;
                                    long var123 = 7186513628568026333L ^ var20;
                                    long var124 = -7125650893139581856L;
                                    String var88 = Pair.$("<enc:dd26ca6>");
                                    int var125 = d<"m">(24954, 8072468362503932726L ^ var20);
                                    boolean var193 = true;
                                    var162 = -7122464458072846846L;
                                    Integer var126 = var125;
                                    int var173 = d<"m">(15077, 2150888936818413736L ^ var20);
                                    int var212 = 1;
                                    var10005 = -7122464458072846846L;
                                    Integer var174 = var173;
                                    int var195 = d<"m">(7841, 1581033003510478050L ^ var20);
                                    boolean var10007 = true;
                                    long var213 = -7122464458072846846L;
                                    NumberSetting var34 = new NumberSetting<>(var88, var126, var174, var195);
                                    long var89 = -7124903646232810061L;
                                    ŵ = var34.incremental(10.0);
                                    short var90 = 3594;
                                    long var127 = 2343275164196123407L ^ var20;
                                    long var128 = -7123735412515194467L;
                                    String var91 = Animation.$("<enc:6827f0b7>");
                                    int var129 = 3 & 5;
                                    int var196 = 3 & 5;
                                    var162 = -7124996831764057210L;
                                    BooleanSetting var35 = new BooleanSetting(var91, Boolean.valueOf((boolean)var129));
                                    var52 = 4 ^ 5;
                                    int var130 = 4 ^ 5;
                                    long var92 = -7120487962524388800L;
                                    և = var35.setHidden((boolean)var52);
                                    short var93 = 21590;
                                    long var131 = 2166542689027549547L ^ var20;
                                    long var132 = -7125650893139581856L;
                                    д = new NullSetting(Pair.$("`<L%Z"));
                                    short var94 = 8584;
                                    long var133 = 7494777717458115744L ^ var20;
                                    long var134 = -7123735412515194467L;
                                    String var95 = Animation.$("<enc:516ffa73>");
                                    long var135 = -7126263292755474391L;
                                    գ = new EnumSetting<>(var95, Enum_068BC5.VERTICAL);
                                    short var96 = 14335;
                                    long var136 = 8668010316489853645L ^ var20;
                                    long var137 = -7125650893139581856L;
                                    String var97 = Pair.$("z+['E$j$H%Y");
                                    int var138 = 3 & 4;
                                    boolean var197 = true;
                                    var162 = -7124996831764057210L;
                                    Ӧ = new BooleanSetting(var97, Boolean.valueOf((boolean)var138));
                                    short var98 = 9160;
                                    long var139 = 8640577594500325064L ^ var20;
                                    long var140 = -7123735412515194467L;
                                    String var99 = Animation.$("<enc:1607278e>");
                                    int var141 = 2 & 5;
                                    boolean var198 = true;
                                    var162 = -7124996831764057210L;
                                    ӫ = new BooleanSetting(var99, Boolean.valueOf((boolean)var141));
                                    short var100 = 7579;
                                    long var142 = 6995426978557239460L ^ var20;
                                    long var143 = -7125650893139581856L;
                                    String var101 = Pair.$("<enc:8aedeb4>");
                                    int var144 = 3 >> 2;
                                    boolean var199 = true;
                                    var162 = -7124996831764057210L;
                                    ԡ = new BooleanSetting(var101, Boolean.valueOf((boolean)var144));
                                    short var102 = 17829;
                                    long var145 = 6618224001798273170L ^ var20;
                                    long var146 = -7123735412515194467L;
                                    String var103 = Animation.$("<enc:5f5b255e>");
                                    boolean var200 = true;
                                    var162 = -7122464458072846846L;
                                    Integer var147 = 3;
                                    int var180 = 5 >> 2;
                                    var212 = 5 >> 2;
                                    var10005 = -7122464458072846846L;
                                    Integer var181 = var180;
                                    var10007 = true;
                                    long var215 = -7122464458072846846L;
                                    ћ = new NumberSetting<>(var103, var147, var181, 5);
                                    long var36 = -7122746474409142019L;
                                    NullSetting var37 = Д;
                                    boolean var148 = true;
                                    Setting[] var59 = new Setting[4];
                                    boolean var149 = true;
                                    int var150 = 3 & 4;
                                    boolean var202 = true;
                                    var162 = -7121541672912112721L;
                                    var59[var150] = Ȱ;
                                    int var151 = 2 ^ 3;
                                    int var203 = 2 ^ 3;
                                    var162 = -7126482656800300757L;
                                    var59[var151] = Ձ;
                                    boolean var204 = true;
                                    var162 = -7122379045432670199L;
                                    var59[2] = ŵ;
                                    boolean var205 = true;
                                    var162 = -7128116811217648300L;
                                    var59[3] = և;
                                    g<"l">(var37, var59, -7127974589962505856L, var20);
                                    long var38 = -7126805288488094295L;
                                    NullSetting var39 = д;
                                    int var152 = 2 ^ 3;
                                    Setting[] var60 = new Setting[2 ^ 3];
                                    boolean var153 = true;
                                    int var154 = 2 & 5;
                                    boolean var206 = true;
                                    var162 = -7127829742303751439L;
                                    var60[var154] = գ;
                                    g<"l">(var39, var60, -7127974589962505856L, var20);
                                    long var40 = -7127883407995895843L;
                                    BooleanSetting var41 = ӫ;
                                    boolean var155 = true;
                                    Setting[] var61 = new Setting[2];
                                    boolean var156 = true;
                                    int var157 = 2 & 5;
                                    boolean var207 = true;
                                    var162 = -7128003390051589541L;
                                    var61[var157] = ԡ;
                                    int var158 = 4 ^ 5;
                                    int var208 = 4 ^ 5;
                                    var162 = -7122288181225632570L;
                                    var61[var158] = ћ;
                                    g<"l">(var41, var61, -7127974589962505856L, var20);
                                    long var42 = -7121541672912112721L;
                                    BooleanSetting var43 = Ȱ;
                                    int var159 = 4 ^ 5;
                                    Setting[] var62 = new Setting[4 ^ 5];
                                    boolean var160 = true;
                                    int var161 = 3 >> 2;
                                    boolean var209 = true;
                                    var162 = -7124543961395231503L;
                                    var62[var161] = Ɔ;
                                    g<"l">(var43, var62, -7127974589962505856L, var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var162;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "U\u000b\u009aÜj\\ÿ\u0016.ÑY\u0016qø,M";
                                 var5 = "U\u000b\u009aÜj\\ÿ\u0016.ÑY\u0016qø,M".length();
                                 var2 = 0;
                           }

                           byte var49 = var2;
                           var2 += 8;
                           var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var68 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var105 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var64;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\u0092\u0013\u0017Mu\u00902\u0096\u0016$\u0006\u0080\u0014té¨\u0010oá\u001fÊ¼\\\u008cÝ ,\t»Öá[S";
                  var17 = "\u0092\u0013\u0017Mu\u00902\u0096\u0016$\u0006\u0080\u0014té¨\u0010oá\u001fÊ¼\\\u008cÝ ,\t»Öá[S".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public WindowHandlerBase getWindowHandler() {
      long var1 = c ^ 12595056870757L;
      long var10001 = 5953909165158782067L;
      return this.Ǜ;
   }

   public C_632E92() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_632E92.c J
      // 003: ldc2_w 100688745272998
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4708435853674866917
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Enum_068BC5.ĥ ()[Ljava/lang/String;
      // 011: aload 0
      // 012: dup
      // 013: dup2
      // 014: dup2
      // 015: dup2
      // 016: dup2
      // 017: dup2
      // 018: sipush 25670
      // 01b: ldc2_w 1139319034726843689
      // 01e: lload 1
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc_w "<enc:71c9e0a4>"
      // 025: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 028: sipush 19206
      // 02b: ldc2_w 2851908603225057895
      // 02e: lload 1
      // 02f: lxor
      // 030: pop2
      // 031: pop
      // 032: ldc_w "<enc:5e5d9244>"
      // 035: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 038: new java/awt/Color
      // 03b: dup
      // 03c: bipush 3
      // 03d: bipush 4
      // 03e: iand
      // 03f: bipush 1
      // 040: dup
      // 041: pop2
      // 042: sipush 30575
      // 045: ldc2_w 4941000499081249126
      // 048: lload 1
      // 049: lxor
      // 04a: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: bipush 1
      // 050: dup
      // 051: pop2
      // 052: sipush 5070
      // 055: ldc2_w 1010044532438558148
      // 058: lload 1
      // 059: lxor
      // 05a: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: sipush 16820
      // 065: ldc2_w 7189817642733090745
      // 068: lload 1
      // 069: lxor
      // 06a: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: bipush 1
      // 070: dup
      // 071: pop2
      // 072: invokespecial java/awt/Color.<init> (IIII)V
      // 075: invokespecial org/rusherhack/client/api/ui/theme/ThemeBase.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/awt/Color;)V
      // 078: new org/rusherhack/client/impl/C_88FB25
      // 07b: aload 0
      // 07c: dup_x2
      // 07d: dup
      // 07e: pop2
      // 07f: dup
      // 080: aload 0
      // 081: invokespecial org/rusherhack/client/impl/C_88FB25.<init> (Lorg/rusherhack/client/impl/C_632E92;)V
      // 084: putfield org/rusherhack/client/impl/C_632E92.Ъ Lorg/rusherhack/client/impl/C_88FB25;
      // 087: new org/rusherhack/client/impl/C_801BC5
      // 08a: aload 0
      // 08b: dup
      // 08c: pop2
      // 08d: dup
      // 08e: aload 0
      // 08f: invokespecial org/rusherhack/client/impl/C_801BC5.<init> (Lorg/rusherhack/client/impl/C_632E92;)V
      // 092: putfield org/rusherhack/client/impl/C_632E92.ȟ Lorg/rusherhack/client/impl/C_801BC5;
      // 095: new org/rusherhack/client/impl/C_8137F7
      // 098: aload 0
      // 099: dup
      // 09a: pop2
      // 09b: dup
      // 09c: aload 0
      // 09d: invokespecial org/rusherhack/client/impl/C_8137F7.<init> (Lorg/rusherhack/client/impl/C_632E92;)V
      // 0a0: putfield org/rusherhack/client/impl/C_632E92.Ǜ Lorg/rusherhack/client/impl/C_8137F7;
      // 0a3: new org/rusherhack/core/setting/BooleanSetting
      // 0a6: aload 0
      // 0a7: dup
      // 0a8: pop2
      // 0a9: dup
      // 0aa: sipush 1342
      // 0ad: ldc2_w 8163866334529840196
      // 0b0: lload 1
      // 0b1: lxor
      // 0b2: pop2
      // 0b3: pop
      // 0b4: ldc_w "<enc:20f8bc45>"
      // 0b7: ldc2_w 4715072994075469265
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast java/lang/String
      // 0c0: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0c3: bipush 2
      // 0c4: bipush 3
      // 0c5: ixor
      // 0c6: dup
      // 0c7: dup
      // 0c8: pop2
      // 0c9: ldc2_w 4707045197759229898
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0d5: putfield org/rusherhack/client/impl/C_632E92.Ɨ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d8: new org/rusherhack/core/setting/NumberSetting
      // 0db: aload 0
      // 0dc: dup
      // 0dd: pop2
      // 0de: dup
      // 0df: sipush 29280
      // 0e2: ldc2_w 4596607524923904773
      // 0e5: lload 1
      // 0e6: lxor
      // 0e7: pop2
      // 0e8: pop
      // 0e9: ldc_w "m-E)P"
      // 0ec: ldc2_w 4706472504807831596
      // 0ef: lload 1
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast java/lang/String
      // 0f5: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0f8: fconst_0
      // 0f9: ldc2_w 4707475551473364771
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 102: fconst_0
      // 103: ldc2_w 4707475551473364771
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10c: fconst_1
      // 10d: ldc2_w 4707475551473364771
      // 110: lload 1
      // 111: pop2
      // 112: pop2
      // 113: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 116: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 119: ldc2_w 0.10000000149011612
      // 11c: ldc2_w 4707216436217950719
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 125: putfield org/rusherhack/client/impl/C_632E92.Ǎ Lorg/rusherhack/core/setting/NumberSetting;
      // 128: new org/rusherhack/core/setting/BooleanSetting
      // 12b: aload 0
      // 12c: dup
      // 12d: pop2
      // 12e: dup
      // 12f: sipush 15901
      // 132: ldc2_w 2444326030513266543
      // 135: lload 1
      // 136: lxor
      // 137: pop2
      // 138: pop
      // 139: ldc_w "<enc:268f0cd1>"
      // 13c: ldc2_w 4715072994075469265
      // 13f: lload 1
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/String
      // 145: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 148: bipush 3
      // 149: bipush 1
      // 14a: ishr
      // 14b: dup
      // 14c: dup
      // 14d: pop2
      // 14e: ldc2_w 4707045197759229898
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 157: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 15a: putfield org/rusherhack/client/impl/C_632E92.ѭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 15d: new org/rusherhack/core/setting/NumberSetting
      // 160: aload 0
      // 161: dup
      // 162: pop2
      // 163: dup
      // 164: sipush 13213
      // 167: ldc2_w 8539400992601756401
      // 16a: lload 1
      // 16b: lxor
      // 16c: pop2
      // 16d: pop
      // 16e: ldc_w "m-E)P"
      // 171: ldc2_w 4706472504807831596
      // 174: lload 1
      // 175: pop2
      // 176: pop2
      // 177: checkcast java/lang/String
      // 17a: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17d: ldc_w 0.5
      // 180: ldc2_w 4707475551473364771
      // 183: lload 1
      // 184: pop2
      // 185: pop2
      // 186: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 189: fconst_0
      // 18a: ldc2_w 4707475551473364771
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 193: fconst_1
      // 194: ldc2_w 4707475551473364771
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19d: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1a0: ldc2_w 0.10000000149011612
      // 1a3: ldc2_w 4707216436217950719
      // 1a6: lload 1
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 1ac: putfield org/rusherhack/client/impl/C_632E92.ϻ Lorg/rusherhack/core/setting/NumberSetting;
      // 1af: new org/rusherhack/core/setting/BooleanSetting
      // 1b2: aload 0
      // 1b3: dup
      // 1b4: pop2
      // 1b5: dup
      // 1b6: sipush 21322
      // 1b9: ldc2_w 7946299644697293353
      // 1bc: lload 1
      // 1bd: lxor
      // 1be: pop2
      // 1bf: pop
      // 1c0: ldc_w "<enc:18fd1464>"
      // 1c3: ldc2_w 4715072994075469265
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast java/lang/String
      // 1cc: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1cf: bipush 3
      // 1d0: bipush 5
      // 1d1: iand
      // 1d2: dup
      // 1d3: dup
      // 1d4: pop2
      // 1d5: ldc2_w 4707045197759229898
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1de: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1e1: putfield org/rusherhack/client/impl/C_632E92.ӵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e4: new org/rusherhack/core/setting/NumberSetting
      // 1e7: aload 0
      // 1e8: dup
      // 1e9: pop2
      // 1ea: dup
      // 1eb: sipush 415
      // 1ee: ldc2_w 4536465075753804018
      // 1f1: lload 1
      // 1f2: lxor
      // 1f3: pop2
      // 1f4: pop
      // 1f5: ldc_w "f8H+@<P"
      // 1f8: ldc2_w 4706472504807831596
      // 1fb: lload 1
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: checkcast java/lang/String
      // 201: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 204: sipush 17907
      // 207: ldc2_w 8460683964953342973
      // 20a: lload 1
      // 20b: lxor
      // 20c: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: bipush 1
      // 212: dup
      // 213: pop2
      // 214: ldc2_w 4714083284696945230
      // 217: lload 1
      // 218: pop2
      // 219: pop2
      // 21a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21d: bipush 5
      // 21e: bipush 3
      // 21f: ishr
      // 220: bipush 1
      // 221: dup
      // 222: pop2
      // 223: ldc2_w 4714083284696945230
      // 226: lload 1
      // 227: pop2
      // 228: pop2
      // 229: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22c: sipush 1508
      // 22f: ldc2_w 8576903739268527084
      // 232: lload 1
      // 233: lxor
      // 234: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: bipush 1
      // 23a: dup
      // 23b: pop2
      // 23c: ldc2_w 4714083284696945230
      // 23f: lload 1
      // 240: pop2
      // 241: pop2
      // 242: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 245: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 248: putfield org/rusherhack/client/impl/C_632E92.ě Lorg/rusherhack/core/setting/NumberSetting;
      // 24b: new org/rusherhack/core/setting/BooleanSetting
      // 24e: aload 0
      // 24f: dup
      // 250: pop2
      // 251: dup
      // 252: sipush 3343
      // 255: ldc2_w 2823905328492866634
      // 258: lload 1
      // 259: lxor
      // 25a: pop2
      // 25b: pop
      // 25c: ldc_w "<enc:2a806a8d>"
      // 25f: ldc2_w 4715072994075469265
      // 262: lload 1
      // 263: pop2
      // 264: pop2
      // 265: checkcast java/lang/String
      // 268: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 26b: bipush 2
      // 26c: bipush 3
      // 26d: ixor
      // 26e: dup
      // 26f: dup
      // 270: pop2
      // 271: ldc2_w 4707045197759229898
      // 274: lload 1
      // 275: pop2
      // 276: pop2
      // 277: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 27d: putfield org/rusherhack/client/impl/C_632E92.ś Lorg/rusherhack/core/setting/BooleanSetting;
      // 280: new org/rusherhack/core/setting/NullSetting
      // 283: aload 0
      // 284: dup
      // 285: pop2
      // 286: dup
      // 287: sipush 18496
      // 28a: ldc2_w 4870014224617187627
      // 28d: lload 1
      // 28e: lxor
      // 28f: pop2
      // 290: pop
      // 291: ldc_w "~!G,F?Z"
      // 294: ldc2_w 4706472504807831596
      // 297: lload 1
      // 298: pop2
      // 299: pop2
      // 29a: checkcast java/lang/String
      // 29d: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2a0: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 2a3: putfield org/rusherhack/client/impl/C_632E92.ϴ Lorg/rusherhack/core/setting/NullSetting;
      // 2a6: new org/rusherhack/core/setting/EnumSetting
      // 2a9: aload 0
      // 2aa: dup
      // 2ab: pop2
      // 2ac: dup
      // 2ad: sipush 6716
      // 2b0: ldc2_w 3702620404340259649
      // 2b3: lload 1
      // 2b4: lxor
      // 2b5: pop2
      // 2b6: pop
      // 2b7: ldc_w "<enc:4ffff10c>"
      // 2ba: ldc2_w 4715072994075469265
      // 2bd: lload 1
      // 2be: pop2
      // 2bf: pop2
      // 2c0: checkcast java/lang/String
      // 2c3: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2c6: ldc2_w 4714523734075817123
      // 2c9: lload 1
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: getstatic org/rusherhack/client/impl/Enum_CB896F.BOTTOM Lorg/rusherhack/client/impl/Enum_CB896F;
      // 2cf: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 2d2: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_632E92.lambda$new$1 (Lorg/rusherhack/client/impl/Enum_CB896F;)V, (Lorg/rusherhack/client/impl/Enum_CB896F;)V ]
      // 2d7: ldc2_w 4711661771582836081
      // 2da: lload 1
      // 2db: pop2
      // 2dc: pop2
      // 2dd: checkcast java/util/function/Consumer
      // 2e0: invokevirtual org/rusherhack/core/setting/EnumSetting.onChange (Ljava/util/function/Consumer;)Lorg/rusherhack/core/setting/EnumSetting;
      // 2e3: putfield org/rusherhack/client/impl/C_632E92.Į Lorg/rusherhack/core/setting/EnumSetting;
      // 2e6: astore 3
      // 2e7: aload 0
      // 2e8: dup
      // 2e9: aconst_null
      // 2ea: aload 0
      // 2eb: dup_x2
      // 2ec: aconst_null
      // 2ed: new org/rusherhack/core/utils/Timer
      // 2f0: aload 0
      // 2f1: dup_x1
      // 2f2: dup
      // 2f3: pop2
      // 2f4: dup
      // 2f5: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 2f8: putfield org/rusherhack/client/impl/C_632E92.ñ Lorg/rusherhack/core/utils/Timer;
      // 2fb: ldc2_w 4710986326406927705
      // 2fe: lload 1
      // 2ff: pop2
      // 300: pop2
      // 301: putfield org/rusherhack/client/impl/C_632E92.ա Ljava/lang/Object;
      // 304: ldc2_w 4713324206879968754
      // 307: lload 1
      // 308: pop2
      // 309: pop2
      // 30a: putfield org/rusherhack/client/impl/C_632E92.ū Ljava/lang/Object;
      // 30d: ldc2_w 4713405404514018346
      // 310: lload 1
      // 311: pop2
      // 312: pop2
      // 313: putstatic org/rusherhack/client/impl/C_632E92.Ւ Lorg/rusherhack/client/impl/C_632E92;
      // 316: ldc2_w 4711255169460621246
      // 319: lload 1
      // 31a: pop2
      // 31b: pop2
      // 31c: getfield org/rusherhack/client/impl/C_632E92.ѭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 31f: bipush 3
      // 320: bipush 5
      // 321: iand
      // 322: dup
      // 323: dup
      // 324: pop2
      // 325: anewarray 205
      // 328: bipush 1
      // 329: dup
      // 32a: pop2
      // 32b: dup
      // 32c: bipush 5
      // 32d: bipush 3
      // 32e: ishr
      // 32f: bipush 1
      // 330: dup
      // 331: pop2
      // 332: aload 0
      // 333: ldc2_w 4706964016845462701
      // 336: lload 1
      // 337: pop2
      // 338: pop2
      // 339: getfield org/rusherhack/client/impl/C_632E92.ϻ Lorg/rusherhack/core/setting/NumberSetting;
      // 33c: aastore
      // 33d: ldc2_w 4708651308923022796
      // 340: lload 1
      // 341: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: aload 0
      // 347: ldc2_w 4714979286292221410
      // 34a: lload 1
      // 34b: pop2
      // 34c: pop2
      // 34d: getfield org/rusherhack/client/impl/C_632E92.Ɨ Lorg/rusherhack/core/setting/BooleanSetting;
      // 350: bipush 5
      // 351: bipush 1
      // 352: dup
      // 353: pop2
      // 354: anewarray 205
      // 357: bipush 1
      // 358: dup
      // 359: pop2
      // 35a: dup
      // 35b: bipush 3
      // 35c: bipush 2
      // 35d: ishr
      // 35e: bipush 1
      // 35f: dup
      // 360: pop2
      // 361: aload 0
      // 362: ldc2_w 4706800004747566508
      // 365: lload 1
      // 366: pop2
      // 367: pop2
      // 368: getfield org/rusherhack/client/impl/C_632E92.Ǎ Lorg/rusherhack/core/setting/NumberSetting;
      // 36b: aastore
      // 36c: dup
      // 36d: bipush 2
      // 36e: bipush 3
      // 36f: ixor
      // 370: dup
      // 371: dup
      // 372: pop2
      // 373: aload 0
      // 374: ldc2_w 4711255169460621246
      // 377: lload 1
      // 378: pop2
      // 379: pop2
      // 37a: getfield org/rusherhack/client/impl/C_632E92.ѭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 37d: aastore
      // 37e: dup
      // 37f: bipush 2
      // 380: bipush 1
      // 381: dup
      // 382: pop2
      // 383: aload 0
      // 384: ldc2_w 4714281152897436815
      // 387: lload 1
      // 388: pop2
      // 389: pop2
      // 38a: getfield org/rusherhack/client/impl/C_632E92.ӵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 38d: aastore
      // 38e: dup
      // 38f: bipush 3
      // 390: bipush 1
      // 391: dup
      // 392: pop2
      // 393: aload 0
      // 394: ldc2_w 4707795001861236079
      // 397: lload 1
      // 398: pop2
      // 399: pop2
      // 39a: getfield org/rusherhack/client/impl/C_632E92.ě Lorg/rusherhack/core/setting/NumberSetting;
      // 39d: aastore
      // 39e: dup
      // 39f: bipush 4
      // 3a0: bipush 1
      // 3a1: dup
      // 3a2: pop2
      // 3a3: aload 0
      // 3a4: ldc2_w 4712029947320979053
      // 3a7: lload 1
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: getfield org/rusherhack/client/impl/C_632E92.ś Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ad: aastore
      // 3ae: ldc2_w 4708651308923022796
      // 3b1: lload 1
      // 3b2: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: aload 0
      // 3b8: ldc2_w 4714718913279642596
      // 3bb: lload 1
      // 3bc: pop2
      // 3bd: pop2
      // 3be: getfield org/rusherhack/client/impl/C_632E92.ϴ Lorg/rusherhack/core/setting/NullSetting;
      // 3c1: bipush 3
      // 3c2: bipush 5
      // 3c3: iand
      // 3c4: dup
      // 3c5: dup
      // 3c6: pop2
      // 3c7: anewarray 205
      // 3ca: bipush 1
      // 3cb: dup
      // 3cc: pop2
      // 3cd: dup
      // 3ce: bipush 3
      // 3cf: bipush 2
      // 3d0: ishr
      // 3d1: bipush 1
      // 3d2: dup
      // 3d3: pop2
      // 3d4: aload 0
      // 3d5: ldc2_w 4710390489660499917
      // 3d8: lload 1
      // 3d9: pop2
      // 3da: pop2
      // 3db: getfield org/rusherhack/client/impl/C_632E92.Į Lorg/rusherhack/core/setting/EnumSetting;
      // 3de: aastore
      // 3df: ldc2_w 4708651308923022796
      // 3e2: lload 1
      // 3e3: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: aload 0
      // 3e9: sipush 21834
      // 3ec: ldc2_w 2972509926465610561
      // 3ef: lload 1
      // 3f0: lxor
      // 3f1: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: bipush 1
      // 3f7: dup
      // 3f8: pop2
      // 3f9: anewarray 205
      // 3fc: bipush 1
      // 3fd: dup
      // 3fe: pop2
      // 3ff: dup
      // 400: bipush 5
      // 401: bipush 3
      // 402: ishr
      // 403: bipush 1
      // 404: dup
      // 405: pop2
      // 406: ldc2_w 4709671790779236809
      // 409: lload 1
      // 40a: pop2
      // 40b: pop2
      // 40c: getstatic org/rusherhack/client/impl/C_632E92.ҧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 40f: aastore
      // 410: dup
      // 411: bipush 4
      // 412: bipush 5
      // 413: ixor
      // 414: dup
      // 415: dup
      // 416: pop2
      // 417: aload 0
      // 418: ldc2_w 4714979286292221410
      // 41b: lload 1
      // 41c: pop2
      // 41d: pop2
      // 41e: getfield org/rusherhack/client/impl/C_632E92.Ɨ Lorg/rusherhack/core/setting/BooleanSetting;
      // 421: aastore
      // 422: dup
      // 423: bipush 2
      // 424: bipush 1
      // 425: dup
      // 426: pop2
      // 427: ldc2_w 4713806852337665201
      // 42a: lload 1
      // 42b: pop2
      // 42c: pop2
      // 42d: getstatic org/rusherhack/client/impl/C_632E92.Д Lorg/rusherhack/core/setting/NullSetting;
      // 430: aastore
      // 431: dup
      // 432: bipush 3
      // 433: bipush 1
      // 434: dup
      // 435: pop2
      // 436: ldc2_w 4707569839496260069
      // 439: lload 1
      // 43a: pop2
      // 43b: pop2
      // 43c: getstatic org/rusherhack/client/impl/C_632E92.д Lorg/rusherhack/core/setting/NullSetting;
      // 43f: aastore
      // 440: dup
      // 441: bipush 4
      // 442: bipush 1
      // 443: dup
      // 444: pop2
      // 445: aload 0
      // 446: ldc2_w 4714718913279642596
      // 449: lload 1
      // 44a: pop2
      // 44b: pop2
      // 44c: getfield org/rusherhack/client/impl/C_632E92.ϴ Lorg/rusherhack/core/setting/NullSetting;
      // 44f: aastore
      // 450: dup
      // 451: bipush 5
      // 452: bipush 1
      // 453: dup
      // 454: pop2
      // 455: ldc2_w 4713460027170058546
      // 458: lload 1
      // 459: pop2
      // 45a: pop2
      // 45b: getstatic org/rusherhack/client/impl/C_632E92.Ӧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 45e: aastore
      // 45f: dup
      // 460: sipush 21432
      // 463: ldc2_w 7075368080993953204
      // 466: lload 1
      // 467: lxor
      // 468: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_632E92.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46d: bipush 1
      // 46e: dup
      // 46f: pop2
      // 470: ldc2_w 4708669835285767057
      // 473: lload 1
      // 474: pop2
      // 475: pop2
      // 476: getstatic org/rusherhack/client/impl/C_632E92.ӫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 479: aastore
      // 47a: ldc2_w 4709811631963565962
      // 47d: lload 1
      // 47e: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 483: ldc2_w 4714855598944982613
      // 486: lload 1
      // 487: pop2
      // 488: pop2
      // 489: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 48c: aload 0
      // 48d: ldc2_w 4714049996358794142
      // 490: lload 1
      // 491: pop2
      // 492: pop2
      // 493: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 496: aload 3
      // 497: ifnull 4d1
      // 49a: ldc2_w 4714210072591411298
      // 49d: lload 1
      // 49e: pop2
      // 49f: pop2
      // 4a0: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 4a3: ifeq 4c7
      // 4a6: goto 4b6
      // 4a9: ldc2_w 4708933269965353470
      // 4ac: lload 1
      // 4ad: pop2
      // 4ae: pop2
      // 4af: checkcast net/minecraft/class_151
      // 4b2: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b5: athrow
      // 4b6: bipush 0
      // 4b7: goto 4c8
      // 4ba: ldc2_w 4708933269965353470
      // 4bd: lload 1
      // 4be: pop2
      // 4bf: pop2
      // 4c0: checkcast net/minecraft/class_151
      // 4c3: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c6: athrow
      // 4c7: bipush 1
      // 4c8: ldc2_w 4714831822311149297
      // 4cb: lload 1
      // 4cc: pop2
      // 4cd: pop2
      // 4ce: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 4d1: return
   }

   public void ӥ(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_632E92.c J
      // 03: ldc2_w 47959056354643
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2692368095747411184
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Enum_068BC5.ĥ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnonnull b6
      // 1c: ldc2_w -2696567519937582592
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: getstatic org/rusherhack/client/impl/C_632E92.վ Z
      // 25: ifeq ab
      // 28: goto 38
      // 2b: ldc2_w -2689759685859595765
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast net/minecraft/class_151
      // 34: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37: athrow
      // 38: ldc2_w -2697857570981564270
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 41: ldc2_w -2696711831807733581
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 4a: instanceof org/rusherhack/client/impl/C_93551E
      // 4d: ifeq ab
      // 50: goto 60
      // 53: ldc2_w -2689759685859595765
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: ldc2_w -2692112270886077313
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 69: ldc2_w -2697036119566438723
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokestatic java/lang/System.currentTimeMillis ()J
      // 72: aload 0
      // 73: ldc2_w -2691595243951482274
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 7c: sipush 17072
      // 7f: ldc2_w 5744350962542852145
      // 82: lload 2
      // 83: lxor
      // 84: pop2
      // 85: pop
      // 86: ldc_w " REQUESTED TOOLTIP: "
      // 89: swap
      // 8a: invokedynamic makeConcatWithConstants (JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 8f: ldc2_w -2691764951365703585
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: checkcast java/lang/String
      // 98: invokevirtual org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 9b: goto ab
      // 9e: ldc2_w -2689759685859595765
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: checkcast net/minecraft/class_151
      // a7: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa: athrow
      // ab: aload 1
      // ac: aload 0
      // ad: ldc2_w -2696045290702205268
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: putfield org/rusherhack/client/impl/C_632E92.ա Ljava/lang/Object;
      // b6: return
   }

   @Override
   public HudHandlerBase getHudHandler() {
      long var1 = c ^ 30798151325791L;
      long var10001 = -3487253143352854756L;
      return this.ȟ;
   }

   @Override
   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_632E92.c J
      // 003: ldc2_w 122483942535390
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1788054933178200419
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Enum_068BC5.ĥ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 0
      // 019: invokespecial org/rusherhack/client/api/ui/theme/ThemeBase.deserialize (Lcom/google/gson/JsonElement;)Z
      // 01c: dup
      // 01d: istore 5
      // 01f: aload 4
      // 021: ifnonnull 1c8
      // 024: ifeq 1c6
      // 027: goto 037
      // 02a: ldc2_w -1792070735128553594
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: aload 0
      // 038: ldc2_w -1790383604056206108
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 041: dup
      // 042: astore 0
      // 043: sipush 26357
      // 046: ldc2_w 4094388379890164160
      // 049: lload 2
      // 04a: lxor
      // 04b: pop2
      // 04c: pop
      // 04d: ldc_w "8H&L$Z"
      // 050: ldc2_w -1790027762917892524
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: checkcast java/lang/String
      // 059: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 05c: ldc2_w -1793078223458123871
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: checkcast java/lang/String
      // 065: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 068: aload 4
      // 06a: ifnonnull 1c8
      // 06d: ifeq 1c6
      // 070: goto 080
      // 073: ldc2_w -1792070735128553594
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: aload 0
      // 081: sipush 23484
      // 084: ldc2_w 3672471779128515727
      // 087: lload 2
      // 088: lxor
      // 089: pop2
      // 08a: pop
      // 08b: ldc_w "<enc:11c885a6>"
      // 08e: ldc2_w -1794832758961323095
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/String
      // 097: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 09a: ldc2_w -1788774074381328301
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/String
      // 0a3: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 0a6: dup
      // 0a7: astore 0
      // 0a8: sipush 29549
      // 0ab: ldc2_w 3121694112494171226
      // 0ae: lload 2
      // 0af: lxor
      // 0b0: pop2
      // 0b1: pop
      // 0b2: ldc_w "+E!J#N=@"
      // 0b5: ldc2_w -1790027762917892524
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/String
      // 0be: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0c1: ldc2_w -1793078223458123871
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast java/lang/String
      // 0ca: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0cd: aload 4
      // 0cf: ifnonnull 158
      // 0d2: ifeq 132
      // 0d5: goto 0e5
      // 0d8: ldc2_w -1792070735128553594
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: aload 1
      // 0e6: ldc2_w -1792902579790626976
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/client/impl/C_632E92.č ()Lorg/rusherhack/client/impl/C_88FB25;
      // 0ef: aload 0
      // 0f0: sipush 24839
      // 0f3: ldc2_w 6382093021694240285
      // 0f6: lload 2
      // 0f7: lxor
      // 0f8: pop2
      // 0f9: pop
      // 0fa: ldc_w "<enc:6166edcf>"
      // 0fd: ldc2_w -1794832758961323095
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/String
      // 106: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 109: ldc2_w -1789318373495046751
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/lang/String
      // 112: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 115: ldc2_w -1793745688474742659
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast com/google/gson/JsonElement
      // 11e: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.deserialize (Lcom/google/gson/JsonElement;)Z
      // 121: pop
      // 122: goto 132
      // 125: ldc2_w -1792070735128553594
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: aload 0
      // 133: sipush 12362
      // 136: ldc2_w 9221674278797965133
      // 139: lload 2
      // 13a: lxor
      // 13b: pop2
      // 13c: pop
      // 13d: ldc_w "A=M"
      // 140: ldc2_w -1790027762917892524
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast java/lang/String
      // 149: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14c: ldc2_w -1793078223458123871
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast java/lang/String
      // 155: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 158: aload 4
      // 15a: ifnonnull 1c8
      // 15d: ifeq 1c6
      // 160: goto 170
      // 163: ldc2_w -1792070735128553594
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_151
      // 16c: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16f: athrow
      // 170: aload 1
      // 171: ldc2_w -1788557498860237218
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual org/rusherhack/client/impl/C_632E92.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase;
      // 17a: ldc2_w -1794659272494733162
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.getHudManagerPanel ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 183: aload 0
      // 184: sipush 26476
      // 187: ldc2_w 7253684003618398308
      // 18a: lload 2
      // 18b: lxor
      // 18c: pop2
      // 18d: pop
      // 18e: ldc_w "<enc:481b276c>"
      // 191: ldc2_w -1794832758961323095
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast java/lang/String
      // 19a: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19d: ldc2_w -1789318373495046751
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast java/lang/String
      // 1a6: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 1a9: ldc2_w -1793745688474742659
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast com/google/gson/JsonElement
      // 1b2: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.deserialize (Lcom/google/gson/JsonElement;)Z
      // 1b5: pop
      // 1b6: goto 1c6
      // 1b9: ldc2_w -1792070735128553594
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast net/minecraft/class_151
      // 1c2: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c5: athrow
      // 1c6: iload 5
      // 1c8: ldc2_w -1789562290051635279
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 1d1: ifeq 1f1
      // 1d4: bipush 4
      // 1d5: anewarray 253
      // 1d8: ldc2_w -1789015400079101405
      // 1db: lload 2
      // 1dc: invokedynamic ß (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_632E92.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: goto 1f1
      // 1e4: ldc2_w -1792070735128553594
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: checkcast net/minecraft/class_151
      // 1ed: invokestatic org/rusherhack/client/impl/C_632E92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f0: athrow
      // 1f1: ireturn
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8231;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_632E92", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_632E92" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14147;
      if (o[var3] == null) {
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
         long var5 = n[var3];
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
         Object[] var9 = (Object[])p.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_632E92", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         o[var3] = var15;
      }

      return o[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_632E92" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 40;
               case 2 -> 1;
               case 3 -> 16;
               case 4 -> 50;
               case 5 -> 44;
               case 6 -> 41;
               case 7 -> 4;
               case 8 -> 22;
               case 9 -> 26;
               case 10 -> 33;
               case 11 -> 30;
               case 12 -> 42;
               case 13 -> 31;
               case 14 -> 62;
               case 15 -> 13;
               case 16 -> 63;
               case 17 -> 24;
               case 18 -> 14;
               case 19 -> 6;
               case 20 -> 27;
               case 21 -> 32;
               case 22 -> 9;
               case 23 -> 28;
               case 24 -> 34;
               case 25 -> 12;
               case 26 -> 15;
               case 27 -> 46;
               case 28 -> 3;
               case 29 -> 11;
               case 30 -> 47;
               case 31 -> 55;
               case 32 -> 57;
               case 33 -> 48;
               case 34 -> 54;
               case 35 -> 20;
               case 36 -> 19;
               case 37 -> 56;
               case 38 -> 53;
               case 39 -> 58;
               case 40 -> 52;
               case 41 -> 39;
               case 42 -> 21;
               case 43 -> 59;
               case 44 -> 49;
               case 45 -> 10;
               case 46 -> 17;
               case 47 -> 2;
               case 48 -> 60;
               case 49 -> 0;
               case 50 -> 29;
               case 51 -> 23;
               case 52 -> 43;
               case 53 -> 35;
               case 54 -> 18;
               case 55 -> 5;
               case 56 -> 61;
               case 57 -> 51;
               case 58 -> 37;
               case 59 -> 25;
               case 60 -> 8;
               case 61 -> 38;
               case 62 -> 36;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      u[0] = ":|@m\u001a-&fB1\u000096e\t \u000410`Sm\u00015%b\tԇ";
      u[1] = "\u0011R\f<{*\rH\u000e`a>\u001dKEqe6\u001bN\u001f<`2\u000eLEÜ";
      u[2] = "<n\fy\u001b\u000b t\u000e%\u0001\u001f0wE4\u0006\f62\u001e#\u0000\u0012 2;6\u0000\f";
      u[3] = ",\b\u0019K#L'\u0007\b\u0004^T4\u0000\u0001M";
      u[4] = "\u0002B@\u0018\u0004@\u001eXBD\u001eT\u000e[\tU\u0019G\b\u001eTS\u0002A\u0004^@\u00183[\u0018]tS\u0002A\u0004^@";
      u[5] = "\fc]'//\u0012kGhg/\ba_/n4HAD(r/\u000bgY";
      u[6] = "Eez3@oY\u007fxoZ{I|3~]hO9nxFnCyz3a\u007f^ctsU";
      u[7] = "J77'$\nc\u000e+=&Vy\u001a;>mG~\t={0Ae\u000f1;$\nB\u001e,!*Jv@";
      u[8] = void.class;
      v[8] = "java/lang/Void";
      u[9] = "\b\u0003X&\u0003j\u0014\u0019Zz\u0019~\u0004\u001a\u0011k\u001em\u0002_Lm\u0005k\u000e\u001fX&3p\b\u001dZi\u001fL\u0002\u0005Ka\u001fx";
      u[10] = "\u0017'}caf\u000b=\u007f?{r\u001b>4.|a\u001d{\u007f;v}\f{_;v}\f\u0017o>";
      u[11] = "xJn3V\u0016sE\u007f|7\u0018xN{&";
      u[12] = "Zv\u0003sonQy\u0012<\blDr\u0012w3";
      u[13] = int.class;
      v[13] = "java/lang/Integer";
      u[14] = "0aq4,)0afh &**fv 3-[4/p";
      u[15] = "EB\u0015NvHYX\u0017\u0012l\\I[\\\u0003kOO\u001e\u0001\u0005pIC^\u0015NJHGR\u0017\u0012WX^D\u001b\u000ec";
      u[16] = "i@\u0002\u001d\u001diuZ\u0000A\u0007}eYKP\u0000nc\u001c\u0016V\u001bho\\\u0002\u001d!ij^6V\u001bho\\\u0002";
      u[17] = boolean.class;
      v[17] = "java/lang/Boolean";
      u[18] = "D>E>\u0000NX$Gb\u001aZH'\fs\u001dINbDu\u0013O^>G>;}N-Ve\u0000^h#Lv\u001b\\^>Cr\u001e^";
      u[19] = "f\fn:P7O5r RkU!b#\u0019zR2dfD|I4h&P7n%u<^wZ{";
      u[20] = "a\u0010\u0019\u0002Rh}\n\u001b^H|m\tPOLtk\f\n\u0002ѿ";
      u[21] = "\t\u000eK0({\u0015\u0014Il2o\u0005\u0017\u0002}6g\u0003\u0012X03c\u0016\u0010\u0002ϐ";
      u[22] = "R\nL:O\u0003'*G5^LZ2T2W\u00052";
      u[23] = "\u001fX7-\rC\u0014W&beC\u001aX5";
      u[24] = float.class;
      v[24] = "java/lang/Float";
      u[25] = "IlCT\u0010\u0012UvA\b\n\u0006Eu\n\u0019\r\u0015C0E\u0014\u000b\nGjM\u0015\fIgpM\u0017\u0003\u0013OqJ";
      u[26] = "Tr\u0011d\u0007a_}\u0000+kbQ\u007f\u0002dG";
      u[27] = ".{=8+J2a?d1^\"btu5V$g.80R1etŽ";
      u[28] = double.class;
      v[28] = "java/lang/Double";
      u[29] = "\f]Tu`\u0006\u0010GV)z\u0012\u0000D\u001d8~\u001a\u0006AGu{\u001e\u0013C\u001dԓ";
      u[30] = "\u001cEy]\u0014!\u001e[0>\u001f:\u0001^f@\u0006|\u0015dj\u0012\u001d%";
      u[31] = "\u00028m\u0015Y\u0010\u001e\"oIC\u0004\u000e!$XG\f\b$~\u0015J\u0015\u0004dx^E\u0001\b8$ry\u0000\u0003.oIN\u0017_\u000e";
      u[32] = "\u000bas)\u0007\u0011\u000badu\u000b\u001e\u0011*dk\u000b\u000b\u0016[44X";
      u[33] = "k1\u001e\u001ak\"w+\u001cFq6g(WWu>a-\r\u001ax'mm\u000bQw3a1WRv9pm0rv9p\u0011\u001cZ}2v&\u000b";
      u[34] = ")'\u00193I\b)'\u000eoE\u00073l\u000eqE\u00124\u001d\\-\u0010P";
      u[35] = "KM\u00143\u0017\fWW\u0016o\r\u0018GT]~\t\u0010AQ\u00073\f\u0014TS]ç";
      u[36] = "\u007fq\t\u0005:%ay\u0013J]$pb\u001e\u0010{\"";
      u[37] = "G\u00113\u0001\u0003\u0013L\u001e\"N`\u001eY\u0018";
      u[38] = "3bBnG\u0014-jX!%\b*w";
      u[39] = "\u0001`z\u000eL\u0006\u001dzxRV\u0012\ry3CQ\u0001\u000b<hTW\u001f\u001d<^OR\u001c\u001cGiIR\u0000";
      u[40] = "\u0003#{\u0006!e\u001f9yZ;q\u000f:2K?y\t?h\u00062`\u0005\u007fiA}d\u00044qM}D\u00044qM\u0011q\u001f4";
      u[41] = "\u007f*2\u0012afb?j0 kz9";
      u[42] = ">g^o ?\"}\\3:+2~\u0017\">#4{Mo3:8;J8!>4x\u0017\u0007=$%f";
      u[43] = "?ss\u001ak\u0013#iqFq\u00073j:Wu\u000f5o`\u001ax\u00169/FAj\u000e5s\\Uz\r\u0011Q]";
      u[44] = "BeB\u0017'b@{\u000bt,y_~]\n5?K";
      u[45] = "-rcQ^>-rt\rR179t\u0013R$0H$N\u0003";
      u[46] = "x:l7\u00046d nk\u001e\"t#%z\u001a*r&\u007f7\u00173~fLu\u0019!v$x";
      u[47] = "Y9ZfBQE#X:XEU \u0013+\\MS%IfQT_eH!\u001eaZ.P-^P~*S,\\AD\t\\;U";
      u[48] = "\u0006\u0003g$\u0003q\n\u000bfoJy\u0016\u0003d$.m\n\u0002Of\u0001s\u0000\u0002~";
      u[49] = "J\u000e\tV-JF\u0006\b\u001ddBZ\u000e\nV\u0000VF\u000f+\u001a @J\u0015";
      u[50] = "W>1\rU\u001dK$3QO\t['x@K\u0001]\"\"\rF\u0018Qb#J\t\u0000M(xkR\fp-8GK\rJ\u000e7PB";
      u[51] = "DME\u001b$\u0005XWGG>\u0011HT\fV:\u0019NQV\u001b7\u0000B\u0011W\\x\u0000JQGYx JQGY\u001e\u0011E[NP$2JLG";
      u[52] = "&T)Y*\u0004*\\(\u0012c\f6T*Y\u0007\u0018*U\u0005\u0005?\n<";
      u[53] = ";ICe\u001b\u0018NiHj\nW3q[m\u0003\u001e[";
      u[54] = "\u0010?sh=<\u001b0b'@)\t*`d";
      u[55] = long.class;
      v[55] = "java/lang/Long";
      u[56] = "UEOV^/I_M\nD;Y\\\u0006\u001bC(_\u0019D\u0017K=SYOV`5]PM\n";
      u[57] = "\u0014d\u001e\u0006\u001aC\u0014d\tZ\u0016L\u000e/\tD\u0016Y\t^^\u001b@";
      u[58] = "\u0006\u0013\u0017/)\u000f\u001a\t\u0015s3\u001b\n\n^b7\u0013\f\u000f\u0004/2\u0017\u0019\r^Ɓ";
      u[59] = "l\u0012\u001cZH\u0012p\b\u001e\u0006R\u0006`\u000bU\u0017V\u000ef\u000e\u000fZS\ns\fU҆";
      u[60] = "\u0013\u0016\u001fg\u0007(\u000f\f\u001d;\u001d<\u001f\u000fV*\u00194\u0019\n\fg\u001c0\f\bVɨ";
      u[61] = "\nCa\u000e\u0004?\u0016YcR\u001e+\u0006Z(C\u001a#\u0000_r\u000e\u001f'\u0015](ÿ";
      u[62] = "\u007fdc<xhc~a`b|s}*qftuxp<cp`z*ǣ";
      u[63] = "ykb\f\u000ebeq`P\u0014vur+A\u0010~swq\f\u001dg\u007f7pKR`\u007fwaM\u000b9ApkF\u0013`^xkF\u0010rd[dQ\u0019";
      u[64] = "y75C?Xe-7\u001f%Lu.|\u000e\"_sk>\u0002*J\u007f+5C\u0004ay\"";
      u[65] = "F9\rrw\b3\u0019\u0006}fGR\u0017\rvb\u001d&";
      u[66] = "(\u001bcF%r4\u0001a\u001a?f$\u0002*\u000b;n\"\u0007pF6w.Gq\u001c>k4GM\u0006'r3<p\u0001;t";
      u[67] = "P3/]Y&L)-\u0001C2\\*f\u0010D!Zo=\u0007B?Lo\u001c\u001aF6M";
      u[68] = "*PwV*Q6Ju\n0E&I>\u001b7V \fv\u001d9P0PuV\u0011b Cd\r*A";
      u[69] = "eE/o;$y_-3!0i\\f\"%8oY<o(!c\u0019-7,?~Df3,?nR:o\f'oY<\u0013,?nR:s\r";
      u[70] = "\u001cRTu_\u007f\u0000HV)Ek\u0010K\u001d8Ac\u0016NGuDg\u0003L\u001dň";
      u[71] = "\u001844jl.\u0004.66v:\u0014-}'r2\u0012('jw6\u0007*}Ѣ";
      u[72] = "<\u001aLr/\u001e&\u0004W\u001bխ#f\u0005Hc Zb\u001b\u0019f";
      u[73] = "t^s8%J.\u000bm6F\u001a$YNz,(%Iif \u001c35yk(\f0Dlj*\u001cH\bkh&M3\u0004nvvs";
      u[74] = "\u0012\u0010O0v\u001e\b\u000eTYӾ#H\u000fK!yZL\u0011\u001a$";
      u[75] = "Px\u0003ntZJf\u0018\u0007մg\u000em\u0018|&WJp\u0007\u007f";
      u[76] = ";\f&b.\u001d?O5))a^v\u0006Sq\\z\u00008/u\u001fiK?";
      u[77] = ">une5\u001c$ku\f7!3*e2/\u001cfrgi^Hb|5}c\u001d:~n\f";
      u[78] = "&m#M\u00133)79\np\"/b8\u0010p-&w(\u000b\u001073\u007fgv\u0016$2q(\b\ru#7YK\u000e'\"3\"G\u000b9r\r";
      u[79] = "bnJYKVy?[\u001f:Si~vHTAyfF~ZAheE~FAxo:NQSx|FG_Wm\u0002\u0007[UH:y\u000b^K\u0018\u0004";
      u[80] = "b9mP|Gyh|\u0016\rVi)FPwXb:BMaEdU'\u0011<\u0002moeRjV\u00047cLb_:-o\u0016a9";
      u[81] = "gX\u0018\u000f\b\u0001`\u000b]@Qa1\nYnW\u00072\u0000Zq_\u00072\u0003HK6XnZ\u001b[\u000eP4Z]J6";
      u[82] = " %IRzf:;R;ķ[~0R@(k:-MC";
      u[83] = "Y\"7\u0000jW\r\"k\u0005UĦ4uoGk\tTr<\u0002$P4";
      u[84] = "%J@0_XsFO2\\'dJT2_K\u001cAQ)]A\"[]s^'wHT5L[~FP 2";
      u[85] = "$\bk,IU+Hi+0@9\u0005\u0018*rT3\u001f\u0016;RB?\u0005Q!BN=\u0015`2T\u0013hy";
      u[86] = "fmn\u001d\u0012_|sut\u0080b;cd\r\u0014\u001dmok\u000f\u0017";
      u[87] = "o\u0013$\u0000o\u001bu\r?i\u058b&5\f \u0011`_1\u0012q\u0014";
      u[88] = "G{u(6b]enAӲ_\u001ddq99&\u0019z <";
      u[89] = "?}m(O)&kk'-|9wd*Dp\u0000yd:@\u00165{{;Sj<u\u007f.-";
      u[90] = "Z*:!F|\b\"=)-z\\$d1QmK\u0010h6QaW$~JAl_4};Tm]$\u0005wSoQu~{Vq\u0001K";
      u[91] = "aV'\r^`*@tT;zaQq\u0011CoaUq\u0001J\u0006*^}\u001bKvk@r\u0005;7}Rf\u001aKvc]xj\n`qIg\u001aK~~W\u0017";
      u[92] = "{B_vI6\u007f\\\u000es-(#q^gK (:\u0005k\\15EQgW~E\u0004FoU+<\u0000X>PO";
      u[93] = "\u0005\u000bhV4B\u001eZy\u0010EP\u0019\u000egq9F\u0002\u0001w*\u007f\u0001R\\q\u0010=B\u0004\b\u0018H;\\\f\u0001&R7\u0006\u000fgzT%S\u0005Y`X\u007fPcV~@4L\u0013\u0017`O*<\u0001\u0019xE#\u0002\u001b\u0015\"FE";
      u[94] = "\r,\u0018&m<\u0002v\u0002a\u000e*\u000f b p(\tr\u0019,u6YL";
      u[95] = "b\u0013f<Z1&\u001e#=O\f4OeCFq OH\u0006Cr;M\u007f8Y~aN\u0019";
      u[96] = ".\u0000bF\u001aBtU|Hyպ\u0012\u0000o\u0002\u0005\u0005n\ta\u0006\u0010{";
      u[97] = "]^XYSiG@C0ϋTPF\u0001R_/\u0002\u0001\u0005U";
      u[98] = "Rp0}\u0000LHn+\u0014щqHw0p\u0002\u0015\u000e',";
      u[99] = "^\u007f,\u0014KsGi*\u001b)2Vv<\u0016n\"?y*\u0000U2Cp$\u0004@L^\u007f,\u0014KsGi*\u001b)";
      u[100] = "/\u0013\n]sL<\u0005W\b\u001f\u00122\u001d\"O]\u00068\u0007\"Ne\u0014.aQ\t.F6[\u0013Jx\u0012_XSLp\u001f0\u001d\u0010Of\u0012_";
      u[101] = "\\H_\u001f\\t\u000e\u000f[\u0018;nS\\\u0019\u0010^bSK\n\u0019;mKW\f\u001b\u0005wG\r\u000f}Rp\tU\u0004\u0006\u00007\rRc";
      u[102] = "\u001bW*x%e\u0014\r0?Fr\u0005^/\u0019+u\u0003^6,\"s\u007fU.#)xAO\"y*\u001e\u001dI0,  \u0007Ej/F|\u0001W?%xf\r\r<C$`\u001fX6}>lE[P,>oD\\>:*c\u001e7a%,o\u000fG ;#q\u007f\u00066)7n\u000fG(&)\u001eBI?#xeNL!sF";
      u[103] = "-@\u0011|%iy@My\u001aρ@C\u0018a`6 \u0017\u0018=e";
      u[104] = "$\u0006\u0013-)\u0001fEEy@ZeqF\u007f&X\u001ePIm<EbYGi);";
      u[105] = "s00J]I;:5QV*ƪ[;UL\u0011!5-A@KJ";
      u[106] = "$vJ!\u001f5 e_?`x\u001d1\u000e`[='sM6\u000fT'6\u0002j\tneuT>`";
      u[107] = "Q'\u001f\u0014\u0018k\u0013dI@q/\u0002~SB6?k*\u0014I\u0018!\u000bwQ\u0017\u000fQQ'\u001f\u0014\u0018k\u0013dI@q";
      u[108] = "\u0004[`tR!\u001e\u001fp5m7\u0000]Ud\u00115\u0006U\u0010n\u0013?\u001e\u001a~tW/_%";
      u[109] = "qrU_\u0003`p{F\u000enէ\u0016uM\u001dTjqtD\u000e\u0005";
      u[110] = "_Csn@@VA3iD \u0007\u001e!h%\u001a[Itf\u001fX\u0018\u001f \u000f\u0018^\t\u0018qt\u0014[\u0017HO";
      u[111] = "z\u007f@\u0001\u001f\u001c`a[hƱ!wg\u0019\n\u0013Z% \u001d\r";
      u[112] = "z PuZ\np4C|3\u000bo9]\u0005\u0003Wd Qe^\u0012:7!";
      u[113] = "Y\u001d-5[F\u000fD,5c&zz\u000e\u0014(1s <h\u001c\u0018\u000f\u001ej1\u001d\u0018";
      u[114] = "6_c\n\b'rR&\u000b\u001d\u001a`\u0003`u\u0014gt\u0003L0\u0011do\u0001z\u000e\u000bh5\u0002\u001c";
      u[115] = "cO7_\u0007K7OkZ8ԇ\u000e\u0018k\u0019YNn\u0011iY^J";
      u[116] = "]LWFN\u001aWXDO'\u001dL^`[W\u0001%NMM[\u0003YGCIN}";
      u[117] = "X\u0010sUqBB\u000eh<J\u007fY\u0013lMg\u001fC\u0006d\u0002\u001aE\u0001F-U \u0007B\u0010y<x\u0001\\\u0018p\u0002b\r\u0006\u001b\u0016^d\u001fS\u0011(DhEPwyDkDW\u0019oPg\u001e<JhSzAGFmM*\u007f";
      u[118] = "qe$a\u0012H'<%a*ś\u001fac|JN!92hJM\u001f";
      u[119] = ",\u0010,Qx\u0017z\u001c#S{ho\u00148Eih(\u0007,H+\u0013$\u00022\u0018\u0015";
      u[120] = "e\u000es\u0018\u0016;3Wr\u0018.ς\u000b\n4\u0005N=5Re\u0011N>\u000b\u000er\u0017N;p\u0002w\t\u001e\u0005";
      u[121] = "<qMn6\u000fc.\u0006/[\u0016:(Kx\u001c\u0006S#Nd`\u0003=5Zh:h<qMn6\u000fc.\u0006/[";
      u[122] = "MOH\fuAWQSeТ|CKJ\u0014 MY\u0017V\u001c";
      u[123] = "\"9AP6\u001c1/\u001c\u0005ZB?7iB\u0018V5-gS8@97 \u0003g\u001ci\"\u001aA$J=KPK;D>zC]f\u0011R";
      u[124] = "(\\}\u00070rr\tc\tS0yKEQ76y7+\u00025\"dWvGk5\u0014\neW3uo\u0006`IcK";
      u[125] = "j\u001e\u00028zCp\u0000\u0019QĂ~g\u0006[3v\u00055A_4";
      u[126] = "Tyng!BNgu\u000eԃ\u007f\u000efjv.\u0006\nx;s";
      u[127] = "=_\u0005&M}'A\u001eOI-%x\u001d#f)?T\u0004\"\\@+\u0003\u00181E!i\u0005P#&";
      u[128] = "{~$!Arv{~(~ˑ\u0018$q+\u001c3qd~)\u0011s\u0018";
      u[129] = "JQ6M6\"SO7Q[)[SWQ=*[U`Fa\n6KmF`%MD7\\'F";
      u[130] = "?@\nR\u001ej(]\u0004\u0010qh(8EU\u0017f6X\u0018\u0010IqFA\r\u0010L`#V\u0010\u001e\u000e\u000f";
      u[131] = "A?RVhN[!I?ПsO;PN=BUgLF";
      u[132] = "pi\u0003YUn.h\b\u0001\u0004\u0004&n\u001aw\u0000\u007f\"y\u0007C\u0011e.ef\u0001P5rj\\C\u0013c&\u0003";
      u[133] = "\u0007K\u001aO9s\u001eU\u001bSTy\u001cS]ETk\u0018Z_G6y\u001c_C>";
      u[134] = "b>\u0002\u0012(Oe%ENIS 4\u0000\u00183I73{CsN4.\u001b\u001e6\u0010#^F\r&Hc%J\b8\u0018]";
      u[135] = "\u001a\u001a1B\f|Q\u0013kEb>C\u0019*O%.*L1H\u00130Z\r/G\r@\u001a\u001a1B\f|Q\u0013kEb";
      u[136] = ",dP\u0000\u001bRr%^]LoφY\u000b[S^s%\u000f\u0018@\u0015tY\u000f\u0018D\u000f+\"\u0003\u001dZ_\u0015";
      u[137] = "L4\bm1P\u0016a\u0016cR\u0006\u001d#0;6\u0014\u001d_^h4\u0000\u0000?\u0003-j\u0017p";
      u[138] = "JMV(/\\HS\f/JSAO\u000e6&a\u0010\u000f^oJ\u0007JY\u001f!:FTV\u0001Q";
      u[139] = "VSlR/\u0005\u0016\u001cmK/l\u000e\u0005ySRVRR,]h\u0014\u0011\u0004x4k]\u0001\u001d(X7\u0016\u0006\t&4o\u0012\u0000\u0003)Oc\u0017\u001eS\u0017";
      u[140] = "jI\u000f\u0006v\u0001pW\u0014ož<>\u0014\f\u0006m\\cQR\u0011";
      u[141] = "^\u0019U2XdD\u0007N[թY^\u0019U2XdD\u0007N";
      u[142] = "jL_FHvpRD/ӍK0S[WG24M\nR";
      u[143] = "\u0004-|X#M\u00130r\u001aLI\u00018y\f0O\u0007U{\f=X\u00142q\u0018.Q}";
      u[144] = "zb~4m\u0012`|e]Ϻ/tf|,8\u001en:`$";
      u[145] = "<\t\u000f~\u001b=f\\\u0011pxǠ\u0000\t\u0002:\u0004z|\u0000\f>\u0011\u0004=\u001c\u0006!F\u007f1\u0019\u0018qx";
      u[146] = "O\u0007ApB\u000e\u001b\u0007\u001du}Ԩ\"VFs\u001c\u000fEQ]4@";
      u[147] = "\u0007\u0010\u0017Gr\u0015\u001d\u000e\f.Ɔ(]\u000f\u0013V}QY\u0011BS";
      u[148] = "Z@x=\u000br[IklfP=\u001exf\u001eqD\u001af7\u001b";
      u[149] = "+;\u0010{U7'!R89'K|V7\u0002bq>\u0015aV\u000bq{Z=P138\fi9";
      u[150] = "}&\u0018]Y\u0016g8\u00034^Fb,\u0007U[Ox3\u00104BZ#<\u0004NM\u001a!;}_YPe?\u0001VWTpA";
      u[151] = "CdXV[+LrG\\*LeN%YXmLg\u001eVNrF";
      u[152] = "\u0011C\u000e)X8K\u0016\u0010';Ϛ-C\u0003mG\u007fQJ\riR\u0001";
      u[153] = "*&\"@s\u000f089)ӥ2p9&Q|Kt'wT";
      u[154] = "<?G\u0002oe&!\\kƊX1'\u001e\tc#c`\u001a\u000e";
      u[155] = "\u0003%<4Y3B/0vg\u0003<\u0003\u000bOg2\u00176x2\u001ds\u001d::";
      u[156] = "\u001a-\u0018%\n\u0010\u0001|\tc{\u0015\u0004%\t% \u0012\u0006 \u000e6{TApS0A\u0016\u0002&\u0007Y\u0019\u0010\u001c.\u000eg\u0003\u001cF-h \u0003\u0011A.\r7\u001e\u001f\u0003A";
      u[157] = "{>3V\u0019}t(,\\h\f]\u0010\u0012\u007f-F{>3V\u0019}t(,\\";
      u[158] = "\u001f*d\"\u0004<\u0005ntc;)\u0017=p6;=\u0004%/0U+\u0010)u[T*\ro\u007f5B>\u00015\u0014&^\"\u000emzfZb\u0000T";
      u[159] = "DB< B+\u0002C$/rtW\u0000<9\u001eF\u0000FbnI\u0011\\\u0002d'\u0017{^\u001c> r";
      u[160] = "[5b\u0002\bNAqrC7\\B\"t\u0000SID&\u0012\u0014OQ\u0003 |\u0002[]YK}\u0003F\u001bS%k\u0017JA86w\u000bE\u0019VvsKK ";
      u[161] = "\\\u000eZ]G\u0013FJJ\u001cx\u0005B\u000bJa\u0011\u0001E\u0011Z$\u001b\u0003O\t\u0015J\u0001G_H*";
      u[162] = "\"m>\u0006Gl}2uG*e)7,\u0001tb)-(}Es<k.\u0013Sg01E";
      u[163] = "S\u000f\u0002P50W\u0011SUQ2\u0000\u000b#I=%\u0000\u0011cC:2\u0011\t\u001fJ46\u0004w]P01\t\u000eYNa4m";
      u[164] = "CT/NO\u0019\u0007I0MvN\u001fm1\\\u0010F\u0014&jP\u0007W\tY>\\\f\u0018y\u001c#K\r\u0010IX>T\u000e)";
      u[165] = "E\u0018O2jsF\u0002AiW$W\u001dP.6!^\u0007O9W8K\\@--7\u000b^GT<#A\u001aC(5-E\u000f=";
      u[166] = "\u001f\u0002L<\"J\u0005\u001cWUɞwB\tK;'\u0018\u001c\u001dN)\"";
      u[167] = "Y/_D\u0001zC1D-ƹG^+QIU~S.\u000b@";
      u[168] = "y\u0006k,\u0015j;\u0000#>vdfAS/\u001aNb[z=\u001bqSTu?\u0012\u000byX#;If;]\u007f/v";
      u[169] = "\u007fr\u0017Oph=1A\u001b\u0019?<2O\u0010b\u0013*)A\u000et\u0019,4Kt#ottONa,\" &\u001fr)91Z\u0016|-,O";
      u[170] = "Sg\u001f\u0000\u0000NU3K\u0006`VC,/\u001d\u001eSE:\u0011\u0007\u0012\tF\\M\u0001\u0000\\LbW\rZ_*>Q\u001f\u000fU\u0014$]E\f3";
      u[171] = "e}\u001cP\u000fb\u007fc\u00079ԍ_1 \u001fP\u0014?leAG";
      u[172] = "h(x\u0014\r\\>rc\nSlŠ\u0014s\b\n\u000e6o!O\u000e\t";
      u[173] = "\"pEg:\riy\u001f`TPtk}n0L\u007f\u0017\u0012a>@bgS\u007f1^\u0012";
      u[174] = "'Z\u001c\u001fp_=D\u0007vѾb}E\u0018\u000e\u007f\u001by[I\u000b";
      u[175] = "\u000ewm\u0018[u\u001a/l\u00008p\u00184\r\u0013Yz\u001c2$\"_{\u00122U\u0012WcMv/S]o\u000fH";
      u[176] = "S+mTFD\u0015*u[v\u0010LxiF!G\u0012(0*OEPqt\u0015HG_sr";
      u[177] = "0jg?Bv*t|VĬK*mg2@/l={V";
      u[178] = "\u0010x+kY-\nf0\u0002Մ\u0010\u001ft5~Ll\u0016z1k";
      u[179] = "4\u0006%u0*&\u0002 iI'%\u0019\u0004l/4\u0012\b,g$2%\u001fJm%84\u00144vt)re";
      u[180] = "Mh\fU:\u0010Wv\u0017<ɩ-\u0017w\bD5T\u0013iYA";
      u[181] = ":\u0012w4kD~Qm6m|hVq#?\u001a\u007fwj<?9bOo8)|:\u0011n#0L;Br6?|";
      u[182] = "\u0003\u0018*\u0007cWG[0\u0005eoUL*2 \bBL,\u0016+o\u0000\u001cgQ3UB_1\u0005ZU\u0007\u0010m\u0003`\u0017DF9j`R\u000b\u001a?P\"\u0011]NV";
      u[183] = "8P\u0000q]7yZ\f3c\".C&\u0006)MrY\u00168\u0013=3G\u0019&c";
      u[184] = "P\u00171d\u001dVJ\t*\rċk]\u000fho\u0011\u0010\u000fHlh";
      u[185] = "O[\\\u0012p)UEG{ň\u0014\u0015DX\u0003\u007fm\u0011Z\t\u0006";
      u[186] = "cXsB\f9yFh+д\u0004n@*I\u0000\u007f<\u0007.N";
      u[187] = "u.\u0013$i-o0\bMӣ\u0010z\"\r1|ls,\t$";
      u[188] = "\u0000SqD\u001cu\u0004\u0010b\u000f\u001b\ts)U)=L9W4\rKoESw\u001e\u0000h";
      u[189] = "*o\u001b;\u0001[0z\u0013t|^\"w\u0001-\u0010lr2]vL;,u\u00113CU61\u0001r|";
      u[190] = "U0q8\u001fdF&,ms5L9\u0010kNd\u001e+*)\r2JB{:\b)[>r4\f<%";
      u[191] = "J.]V-%Q\u007fL\u0010\\4A>cM:'l/LE<', SJ3=\u0012:_\u00100[";
      u[192] = "$^\u0004_O4k[\u001a\f\"n0>\u0003QBuk\u0004EPZz";
      u[193] = "/=EM%z'.\u0005]&Dy:F`g-n7[DfDs3@^`$i&H\u0011\u001d";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = j(819948041391775L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(819948041391775L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = j(819948041391775L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 'L' && var8 != 212 && var8 != '$') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 223) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_632E92" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
