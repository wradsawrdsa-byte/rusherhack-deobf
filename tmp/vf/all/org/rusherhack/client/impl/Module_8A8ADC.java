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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_8A8ADC extends ToggleableModule {
   private class_1297 ʳ;
   private final BooleanSetting Ϫ;
   private final EnumSetting<Enum_15A4EC> Ʌ;
   private final BooleanSetting ë;
   private final BooleanSetting щ;
   private final BooleanSetting ң;
   private class_2338 Ł;
   private final BooleanSetting ȡ;
   private final BooleanSetting ф;
   private final Setting_68FECE ĸ;
   private final BooleanSetting ʝ;
   private static final long a = C_D10D50.a(451901920922000770L, 6095290879690949744L, MethodHandles.lookup().lookupClass()).a(193343978660561L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[159];
   private static final String[] k = new String[159];

   @Subscribe
   private void ƪ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8A8ADC.a J
      // 003: ldc2_w 67606143969971
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3503547310570017513
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -3503303493292418472
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/impl/Ș.č Lorg/rusherhack/client/impl/Ș;
      // 01f: ldc2_w -3503792614054930789
      // 022: lload 2
      // 023: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: iload 4
      // 02a: ifeq 083
      // 02d: ifeq 063
      // 030: goto 03d
      // 033: ldc2_w -3504263227561927541
      // 036: lload 2
      // 037: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: ldc2_w -3501754139060354866
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 046: ldc2_w -3507309767657434860
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 04f: ldc2_w -3502231529286092574
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual net/minecraft/class_636.method_2925 ()V
      // 058: return
      // 059: ldc2_w -3504263227561927541
      // 05c: lload 2
      // 05d: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 5
      // 065: ldc2_w -3507569642288861651
      // 068: lload 2
      // 069: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w -3507629971884936740
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 077: checkcast org/rusherhack/client/impl/Enum_15A4EC
      // 07a: ldc2_w -3505330516409077134
      // 07d: lload 2
      // 07e: invokedynamic S (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: lookupswitch 2208 2 0 25 1 614
      // 09c: aload 5
      // 09e: bipush 0
      // 09f: ifne 2e6
      // 0a2: ldc2_w -3503114404787424394
      // 0a5: lload 2
      // 0a6: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w -3507629971884936740
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b4: checkcast java/lang/Boolean
      // 0b7: ldc2_w -3506907801545694755
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c0: ifeq 1a5
      // 0c3: goto 0d0
      // 0c6: ldc2_w -3504263227561927541
      // 0c9: lload 2
      // 0ca: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: ldc2_w -3501754139060354866
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d9: ldc2_w -3504406870752560331
      // 0dc: lload 2
      // 0dd: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w -3507512520427888335
      // 0e5: lload 2
      // 0e6: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: dup
      // 0ec: astore 0
      // 0ed: ldc2_w -3501754139060354866
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f6: ldc2_w -3504406870752560331
      // 0f9: lload 2
      // 0fa: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 102: ldc2_w -3501754139060354866
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10b: ldc2_w -3504406870752560331
      // 10e: lload 2
      // 10f: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -3502866861740413102
      // 117: lload 2
      // 118: invokedynamic S (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -3501754139060354866
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 126: ldc2_w -3504406870752560331
      // 129: lload 2
      // 12a: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w -3502313600265501380
      // 132: lload 2
      // 133: invokedynamic S (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w -3502117236264626545
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.invokeCalculateViewVector (FF)Lnet/minecraft/class_243; 3
      // 143: ldc2_w -3505707307833279809
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 14c: ldc2_w -3506058244678472259
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 155: ldc2_w -3505091151084457374
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_243
      // 15e: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 161: astore 9
      // 163: new net/minecraft/class_3959
      // 166: dup
      // 167: aload 0
      // 168: aload 9
      // 16a: ldc2_w -3502668042388296936
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 173: ldc2_w -3504673409399395897
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 17c: ldc2_w -3501754139060354866
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 185: ldc2_w -3504406870752560331
      // 188: lload 2
      // 189: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 191: dup
      // 192: astore 7
      // 194: ldc2_w -3505387387321159601
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_3959
      // 19d: invokestatic org/rusherhack/client/ц.ζ (Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;
      // 1a0: dup
      // 1a1: astore 1
      // 1a2: goto 1b9
      // 1a5: ldc2_w -3501754139060354866
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ae: ldc2_w -3506883592632286944
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 1b7: dup
      // 1b8: astore 1
      // 1b9: instanceof net/minecraft/class_3965
      // 1bc: ifeq 2ca
      // 1bf: aload 1
      // 1c0: checkcast net/minecraft/class_3965
      // 1c3: dup
      // 1c4: astore 0
      // 1c5: ldc2_w -3507992958747652284
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 1ce: iload 4
      // 1d0: ifeq 20d
      // 1d3: ldc2_w -3505940034486952547
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 1dc: if_acmpne 2ca
      // 1df: goto 1ec
      // 1e2: ldc2_w -3504263227561927541
      // 1e5: lload 2
      // 1e6: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: aload 5
      // 1ee: ldc2_w -3501597361468043674
      // 1f1: lload 2
      // 1f2: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w -3507629971884936740
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 200: goto 20d
      // 203: ldc2_w -3504263227561927541
      // 206: lload 2
      // 207: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: checkcast java/lang/Boolean
      // 210: ldc2_w -3506907801545694755
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 219: iload 4
      // 21b: ifeq 2c8
      // 21e: ifeq 262
      // 221: goto 22e
      // 224: ldc2_w -3504263227561927541
      // 227: lload 2
      // 228: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: athrow
      // 22e: ldc2_w -3501754139060354866
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 237: iload 4
      // 239: ifeq 2d3
      // 23c: goto 249
      // 23f: ldc2_w -3504263227561927541
      // 242: lload 2
      // 243: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: ldc2_w -3507811753916452843
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: invokevirtual net/minecraft/class_310.method_1569 ()Z
      // 252: ifeq 2ca
      // 255: goto 262
      // 258: ldc2_w -3504263227561927541
      // 25b: lload 2
      // 25c: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: ldc2_w -3501754139060354866
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26b: ldc2_w -3507309767657434860
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 274: aload 0
      // 275: ldc2_w -3502093115663867195
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 27e: aload 0
      // 27f: ldc2_w -3502709917034750059
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 288: ldc2_w -3502577318270637130
      // 28b: lload 2
      // 28c: pop2
      // 28d: pop2
      // 28e: checkcast net/minecraft/class_2350
      // 291: checkcast net/minecraft/class_2338
      // 294: invokevirtual net/minecraft/class_636.method_2902 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 297: ldc2_w -3501754139060354866
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a0: ldc2_w -3504406870752560331
      // 2a3: lload 2
      // 2a4: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: ldc2_w -3505650164633768527
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 2b2: ldc2_w -3506760846604701647
      // 2b5: lload 2
      // 2b6: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: goto 2c8
      // 2be: ldc2_w -3504263227561927541
      // 2c1: lload 2
      // 2c2: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: athrow
      // 2c8: pop
      // 2c9: return
      // 2ca: ldc2_w -3501754139060354866
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d3: ldc2_w -3507309767657434860
      // 2d6: lload 2
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 2dc: ldc2_w -3502231529286092574
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: invokevirtual net/minecraft/class_636.method_2925 ()V
      // 2e5: return
      // 2e6: goto 09e
      // 2e9: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/api/utils/ItemUtils.isPickaxe (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 2ee: ldc2_w -3503871872608570043
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: checkcast java/util/function/Predicate
      // 2f7: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;)I
      // 2fa: istore 1
      // 2fb: aload 5
      // 2fd: iload 4
      // 2ff: ifeq 3c8
      // 302: ldc2_w -3504304714540684094
      // 305: lload 2
      // 306: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: ldc2_w -3507629971884936740
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 314: checkcast java/lang/Boolean
      // 317: ldc2_w -3506907801545694755
      // 31a: lload 2
      // 31b: pop2
      // 31c: pop2
      // 31d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 320: ifeq 3c6
      // 323: goto 330
      // 326: ldc2_w -3504263227561927541
      // 329: lload 2
      // 32a: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: athrow
      // 330: iload 1
      // 331: bipush -1
      // 332: bipush 1
      // 333: dup
      // 334: pop2
      // 335: iload 4
      // 337: ifeq 380
      // 33a: goto 347
      // 33d: ldc2_w -3504263227561927541
      // 340: lload 2
      // 341: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: athrow
      // 347: if_icmpeq 3c5
      // 34a: goto 357
      // 34d: ldc2_w -3504263227561927541
      // 350: lload 2
      // 351: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: athrow
      // 357: iload 1
      // 358: iload 4
      // 35a: ifeq 3c2
      // 35d: goto 36a
      // 360: ldc2_w -3504263227561927541
      // 363: lload 2
      // 364: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: athrow
      // 36a: ldc2_w -3502947907180401973
      // 36d: lload 2
      // 36e: pop2
      // 36f: pop2
      // 370: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 373: goto 380
      // 376: ldc2_w -3504263227561927541
      // 379: lload 2
      // 37a: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: athrow
      // 380: if_icmpeq 3c6
      // 383: aload 5
      // 385: iload 4
      // 387: ifeq 3c8
      // 38a: goto 397
      // 38d: ldc2_w -3504263227561927541
      // 390: lload 2
      // 391: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: athrow
      // 397: ldc2_w -3506590058153937934
      // 39a: lload 2
      // 39b: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: ldc2_w -3507629971884936740
      // 3a3: lload 2
      // 3a4: pop2
      // 3a5: pop2
      // 3a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a9: checkcast java/lang/Boolean
      // 3ac: ldc2_w -3506907801545694755
      // 3af: lload 2
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b5: goto 3c2
      // 3b8: ldc2_w -3504263227561927541
      // 3bb: lload 2
      // 3bc: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: athrow
      // 3c2: ifne 3c6
      // 3c5: return
      // 3c6: aload 5
      // 3c8: ldc2_w -3505770903708194598
      // 3cb: lload 2
      // 3cc: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: ifnull 423
      // 3d4: ldc2_w -3501754139060354866
      // 3d7: lload 2
      // 3d8: pop2
      // 3d9: pop2
      // 3da: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3dd: ldc2_w -3507082555888507715
      // 3e0: lload 2
      // 3e1: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: aload 5
      // 3e8: ldc2_w -3505770903708194598
      // 3eb: lload 2
      // 3ec: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: ldc2_w -3502479381041625506
      // 3f4: lload 2
      // 3f5: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: ifeq 423
      // 3fd: goto 40a
      // 400: ldc2_w -3504263227561927541
      // 403: lload 2
      // 404: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: athrow
      // 40a: aload 5
      // 40c: aconst_null
      // 40d: ldc2_w -3505770903708194598
      // 410: lload 2
      // 411: invokedynamic c (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: goto 423
      // 419: ldc2_w -3504263227561927541
      // 41c: lload 2
      // 41d: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: athrow
      // 423: aconst_null
      // 424: astore 0
      // 425: aconst_null
      // 426: astore 9
      // 428: ldc2_w -3505707307833279809
      // 42b: lload 2
      // 42c: pop2
      // 42d: pop2
      // 42e: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 431: dstore 7
      // 433: ldc2_w -3501754139060354866
      // 436: lload 2
      // 437: pop2
      // 438: pop2
      // 439: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 43c: ldc2_w -3504406870752560331
      // 43f: lload 2
      // 440: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: aload 5
      // 447: ldc2_w -3507804765004591419
      // 44a: lload 2
      // 44b: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Setting_68FECE; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: dup
      // 451: ldc2_w -3504730265804218830
      // 454: lload 2
      // 455: pop2
      // 456: pop2
      // 457: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 45a: pop
      // 45b: invokedynamic test (Lorg/rusherhack/client/impl/Setting_68FECE;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 460: ldc2_w -3506004329684009366
      // 463: lload 2
      // 464: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: ldc2_w -3506982046188495799
      // 46c: lload 2
      // 46d: pop2
      // 46e: pop2
      // 46f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 474: astore 6
      // 476: aload 6
      // 478: ldc2_w -3503672835180080843
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 483: ifeq 728
      // 486: aload 6
      // 488: ldc2_w -3504446209478579312
      // 48b: lload 2
      // 48c: pop2
      // 48d: pop2
      // 48e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 493: checkcast net/minecraft/class_1297
      // 496: astore 10
      // 498: iload 4
      // 49a: ifeq 72d
      // 49d: ldc2_w -3501754139060354866
      // 4a0: lload 2
      // 4a1: pop2
      // 4a2: pop2
      // 4a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a6: ldc2_w -3504406870752560331
      // 4a9: lload 2
      // 4aa: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: iload 4
      // 4b1: ifeq 4f0
      // 4b4: goto 4c1
      // 4b7: ldc2_w -3504263227561927541
      // 4ba: lload 2
      // 4bb: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c0: athrow
      // 4c1: aload 10
      // 4c3: ldc2_w -3502340870295108575
      // 4c6: lload 2
      // 4c7: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: ldc_w 7.0
      // 4cf: fcmpl
      // 4d0: ifle 4ee
      // 4d3: goto 4e0
      // 4d6: ldc2_w -3504263227561927541
      // 4d9: lload 2
      // 4da: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: athrow
      // 4e0: aload 0
      // 4e1: goto 729
      // 4e4: ldc2_w -3504263227561927541
      // 4e7: lload 2
      // 4e8: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: athrow
      // 4ee: aload 10
      // 4f0: ldc2_w -3506654889640111441
      // 4f3: lload 2
      // 4f4: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: astore 11
      // 4fb: ldc2_w -3501754139060354866
      // 4fe: lload 2
      // 4ff: pop2
      // 500: pop2
      // 501: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 504: ldc2_w -3507082555888507715
      // 507: lload 2
      // 508: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50d: aload 11
      // 50f: ldc2_w -3503436102088120372
      // 512: lload 2
      // 513: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: dup
      // 519: astore 12
      // 51b: ldc2_w -3501754139060354866
      // 51e: lload 2
      // 51f: pop2
      // 520: pop2
      // 521: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 524: ldc2_w -3507082555888507715
      // 527: lload 2
      // 528: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: aload 11
      // 52f: ldc2_w -3505184227568193952
      // 532: lload 2
      // 533: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 538: ldc_w -1.0
      // 53b: fcmpl
      // 53c: iload 4
      // 53e: ifeq 5a8
      // 541: ifne 59b
      // 544: goto 551
      // 547: ldc2_w -3504263227561927541
      // 54a: lload 2
      // 54b: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 550: athrow
      // 551: aload 12
      // 553: ldc2_w -3501754139060354866
      // 556: lload 2
      // 557: pop2
      // 558: pop2
      // 559: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 55c: ldc2_w -3507082555888507715
      // 55f: lload 2
      // 560: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 565: aload 11
      // 567: ldc2_w -3505596932608792111
      // 56a: lload 2
      // 56b: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: ldc2_w -3505516545599313231
      // 573: lload 2
      // 574: pop2
      // 575: pop2
      // 576: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 579: iload 4
      // 57b: ifeq 5a8
      // 57e: goto 58b
      // 581: ldc2_w -3504263227561927541
      // 584: lload 2
      // 585: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58a: athrow
      // 58b: ifeq 476
      // 58e: goto 59b
      // 591: ldc2_w -3504263227561927541
      // 594: lload 2
      // 595: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: athrow
      // 59b: aload 5
      // 59d: aload 11
      // 59f: ldc2_w -3506373704076078994
      // 5a2: lload 2
      // 5a3: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: ifne 5ba
      // 5ab: aload 6
      // 5ad: goto 478
      // 5b0: ldc2_w -3504263227561927541
      // 5b3: lload 2
      // 5b4: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b9: athrow
      // 5ba: aload 11
      // 5bc: bipush 3
      // 5bd: bipush 5
      // 5be: iand
      // 5bf: dup
      // 5c0: dup
      // 5c1: pop2
      // 5c2: ldc2_w -3507174848374170760
      // 5c5: lload 2
      // 5c6: invokedynamic Y (Ljava/lang/Object;ZJJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cb: dup
      // 5cc: astore 11
      // 5ce: arraylength
      // 5cf: istore 12
      // 5d1: bipush 3
      // 5d2: bipush 2
      // 5d3: ishr
      // 5d4: bipush 1
      // 5d5: dup
      // 5d6: pop2
      // 5d7: dup
      // 5d8: istore 13
      // 5da: iload 12
      // 5dc: if_icmpge 476
      // 5df: aload 11
      // 5e1: iload 13
      // 5e3: aaload
      // 5e4: astore 14
      // 5e6: ldc2_w -3501754139060354866
      // 5e9: lload 2
      // 5ea: pop2
      // 5eb: pop2
      // 5ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5ef: ldc2_w -3507082555888507715
      // 5f2: lload 2
      // 5f3: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f8: aload 14
      // 5fa: ldc2_w -3503436102088120372
      // 5fd: lload 2
      // 5fe: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: dup
      // 604: astore 15
      // 606: ldc2_w -3502755658702748796
      // 609: lload 2
      // 60a: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: iload 4
      // 611: ifeq 483
      // 614: iload 4
      // 616: ifeq 483
      // 619: iload 4
      // 61b: ifeq 725
      // 61e: ifne 720
      // 621: goto 62e
      // 624: ldc2_w -3504263227561927541
      // 627: lload 2
      // 628: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: athrow
      // 62e: aload 15
      // 630: ldc2_w -3501754139060354866
      // 633: lload 2
      // 634: pop2
      // 635: pop2
      // 636: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 639: ldc2_w -3507082555888507715
      // 63c: lload 2
      // 63d: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 642: aload 14
      // 644: ldc2_w -3505184227568193952
      // 647: lload 2
      // 648: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64d: ldc_w -1.0
      // 650: fcmpl
      // 651: ifne 673
      // 654: goto 661
      // 657: ldc2_w -3504263227561927541
      // 65a: lload 2
      // 65b: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 660: athrow
      // 661: iload 4
      // 663: ifne 720
      // 666: goto 673
      // 669: ldc2_w -3504263227561927541
      // 66c: lload 2
      // 66d: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 672: athrow
      // 673: aload 14
      // 675: aload 5
      // 677: ldc2_w -3503622505847583113
      // 67a: lload 2
      // 67b: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: ldc2_w -3507629971884936740
      // 683: lload 2
      // 684: pop2
      // 685: pop2
      // 686: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 689: checkcast java/lang/Boolean
      // 68c: ldc2_w -3506907801545694755
      // 68f: lload 2
      // 690: pop2
      // 691: pop2
      // 692: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 695: aload 5
      // 697: ldc2_w -3506263400890859698
      // 69a: lload 2
      // 69b: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: ldc2_w -3507629971884936740
      // 6a3: lload 2
      // 6a4: pop2
      // 6a5: pop2
      // 6a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6a9: checkcast java/lang/Boolean
      // 6ac: ldc2_w -3506907801545694755
      // 6af: lload 2
      // 6b0: pop2
      // 6b1: pop2
      // 6b2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6b5: ldc2_w -3505707307833279809
      // 6b8: lload 2
      // 6b9: pop2
      // 6ba: pop2
      // 6bb: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 6be: ldc2_w -3503202621414209779
      // 6c1: lload 2
      // 6c2: invokedynamic Y (Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: dup
      // 6c8: astore 15
      // 6ca: ifnonnull 6df
      // 6cd: iload 4
      // 6cf: ifne 720
      // 6d2: goto 6df
      // 6d5: ldc2_w -3504263227561927541
      // 6d8: lload 2
      // 6d9: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6de: athrow
      // 6df: aload 14
      // 6e1: ldc2_w -3508138673091660612
      // 6e4: lload 2
      // 6e5: pop2
      // 6e6: pop2
      // 6e7: checkcast net/minecraft/class_2382
      // 6ea: invokestatic org/rusherhack/client/B.T (Lnet/minecraft/class_2382;)F
      // 6ed: f2d
      // 6ee: dup2
      // 6ef: dstore 16
      // 6f1: dload 7
      // 6f3: dcmpg
      // 6f4: iload 4
      // 6f6: ifeq 725
      // 6f9: ifgt 720
      // 6fc: goto 709
      // 6ff: ldc2_w -3504263227561927541
      // 702: lload 2
      // 703: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 708: athrow
      // 709: dload 16
      // 70b: dstore 7
      // 70d: aload 0
      // 70e: astore 9
      // 710: aload 15
      // 712: astore 0
      // 713: aload 5
      // 715: aload 10
      // 717: ldc2_w -3501928105325715790
      // 71a: lload 2
      // 71b: invokedynamic c (Ljava/lang/Object;Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 720: iinc 13 1
      // 723: iload 13
      // 725: goto 5da
      // 728: aload 0
      // 729: ifnonnull 72d
      // 72c: return
      // 72d: aload 0
      // 72e: ldc2_w -3502093115663867195
      // 731: lload 2
      // 732: pop2
      // 733: pop2
      // 734: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 737: astore 6
      // 739: ldc2_w -3503346468481870859
      // 73c: lload 2
      // 73d: pop2
      // 73e: pop2
      // 73f: getstatic org/rusherhack/client/impl/Ɛ.ǵ Lorg/rusherhack/client/impl/Ɛ;
      // 742: aload 6
      // 744: ldc2_w -3506280428904287892
      // 747: lload 2
      // 748: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74d: iload 4
      // 74f: ifeq 7ab
      // 752: ifeq 763
      // 755: goto 762
      // 758: ldc2_w -3504263227561927541
      // 75b: lload 2
      // 75c: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 761: athrow
      // 762: return
      // 763: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/api/utils/ItemUtils.isPickaxe (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 768: aload 6
      // 76a: invokedynamic applyAsDouble (Lnet/minecraft/class_2338;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, org/rusherhack/client/impl/Module_8A8ADC.lambda$onUpdate$7 (Lnet/minecraft/class_2338;Lnet/minecraft/class_1799;)D, (Lnet/minecraft/class_1799;)D ]
      // 76f: ldc2_w -3507674199652415734
      // 772: lload 2
      // 773: pop2
      // 774: pop2
      // 775: checkcast java/util/function/ToDoubleFunction
      // 778: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 77b: ldc2_w -3506466503129373476
      // 77e: lload 2
      // 77f: pop2
      // 780: pop2
      // 781: checkcast java/util/Comparator
      // 784: checkcast java/util/function/Predicate
      // 787: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;Ljava/util/Comparator;)I
      // 78a: istore 1
      // 78b: aload 5
      // 78d: ldc2_w -3504304714540684094
      // 790: lload 2
      // 791: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: ldc2_w -3507629971884936740
      // 799: lload 2
      // 79a: pop2
      // 79b: pop2
      // 79c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 79f: checkcast java/lang/Boolean
      // 7a2: ldc2_w -3506907801545694755
      // 7a5: lload 2
      // 7a6: pop2
      // 7a7: pop2
      // 7a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7ab: iload 4
      // 7ad: ifeq 839
      // 7b0: ifeq 819
      // 7b3: goto 7c0
      // 7b6: ldc2_w -3504263227561927541
      // 7b9: lload 2
      // 7ba: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bf: athrow
      // 7c0: aload 5
      // 7c2: ldc2_w -3506590058153937934
      // 7c5: lload 2
      // 7c6: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cb: ldc2_w -3507629971884936740
      // 7ce: lload 2
      // 7cf: pop2
      // 7d0: pop2
      // 7d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7d4: checkcast java/lang/Boolean
      // 7d7: ldc2_w -3506907801545694755
      // 7da: lload 2
      // 7db: pop2
      // 7dc: pop2
      // 7dd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7e0: iload 4
      // 7e2: ifeq 839
      // 7e5: goto 7f2
      // 7e8: ldc2_w -3504263227561927541
      // 7eb: lload 2
      // 7ec: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f1: athrow
      // 7f2: ifeq 819
      // 7f5: goto 802
      // 7f8: ldc2_w -3504263227561927541
      // 7fb: lload 2
      // 7fc: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 801: athrow
      // 802: iload 1
      // 803: ldc2_w -3507320413180938917
      // 806: lload 2
      // 807: pop2
      // 808: pop2
      // 809: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 80c: goto 819
      // 80f: ldc2_w -3504263227561927541
      // 812: lload 2
      // 813: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 818: athrow
      // 819: aload 5
      // 81b: ldc2_w -3505895725220776667
      // 81e: lload 2
      // 81f: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 824: ldc2_w -3507629971884936740
      // 827: lload 2
      // 828: pop2
      // 829: pop2
      // 82a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 82d: checkcast java/lang/Boolean
      // 830: ldc2_w -3506907801545694755
      // 833: lload 2
      // 834: pop2
      // 835: pop2
      // 836: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 839: iload 4
      // 83b: ifeq 922
      // 83e: ifeq 8c4
      // 841: goto 84e
      // 844: ldc2_w -3504263227561927541
      // 847: lload 2
      // 848: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84d: athrow
      // 84e: ldc2_w -3503832109833626088
      // 851: lload 2
      // 852: pop2
      // 853: pop2
      // 854: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 857: aload 0
      // 858: ldc_w 180.0
      // 85b: ldc2_w -3501772436049392939
      // 85e: lload 2
      // 85f: pop2
      // 860: pop2
      // 861: checkcast net/minecraft/class_3965
      // 864: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_3965;F)V 3
      // 869: ldc2_w -3503832109833626088
      // 86c: lload 2
      // 86d: pop2
      // 86e: pop2
      // 86f: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 872: aload 0
      // 873: aload 5
      // 875: ldc2_w -3503622505847583113
      // 878: lload 2
      // 879: invokedynamic È (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: ldc2_w -3507629971884936740
      // 881: lload 2
      // 882: pop2
      // 883: pop2
      // 884: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 887: checkcast java/lang/Boolean
      // 88a: ldc2_w -3506907801545694755
      // 88d: lload 2
      // 88e: pop2
      // 88f: pop2
      // 890: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 893: ldc2_w -3503463136072294804
      // 896: lload 2
      // 897: pop2
      // 898: pop2
      // 899: checkcast net/minecraft/class_3965
      // 89c: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_3965;Z)Z 3
      // 8a1: iload 4
      // 8a3: ifeq 922
      // 8a6: goto 8b3
      // 8a9: ldc2_w -3504263227561927541
      // 8ac: lload 2
      // 8ad: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b2: athrow
      // 8b3: ifne 8c4
      // 8b6: goto 8c3
      // 8b9: ldc2_w -3504263227561927541
      // 8bc: lload 2
      // 8bd: invokedynamic Y (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c2: athrow
      // 8c3: return
      // 8c4: ldc2_w -3501754139060354866
      // 8c7: lload 2
      // 8c8: pop2
      // 8c9: pop2
      // 8ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8cd: ldc2_w -3507309767657434860
      // 8d0: lload 2
      // 8d1: pop2
      // 8d2: pop2
      // 8d3: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 8d6: aload 6
      // 8d8: aload 0
      // 8d9: ldc2_w -3502709917034750059
      // 8dc: lload 2
      // 8dd: pop2
      // 8de: pop2
      // 8df: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 8e2: ldc2_w -3502577318270637130
      // 8e5: lload 2
      // 8e6: pop2
      // 8e7: pop2
      // 8e8: checkcast net/minecraft/class_2350
      // 8eb: checkcast net/minecraft/class_2338
      // 8ee: invokevirtual net/minecraft/class_636.method_2902 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 8f1: ldc2_w -3501754139060354866
      // 8f4: lload 2
      // 8f5: pop2
      // 8f6: pop2
      // 8f7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8fa: ldc2_w -3504406870752560331
      // 8fd: lload 2
      // 8fe: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 903: ldc2_w -3505650164633768527
      // 906: lload 2
      // 907: pop2
      // 908: pop2
      // 909: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 90c: ldc2_w -3506760846604701647
      // 90f: lload 2
      // 910: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 915: aload 5
      // 917: aload 6
      // 919: ldc2_w -3505770903708194598
      // 91c: lload 2
      // 91d: invokedynamic c (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 922: pop
      // 923: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 101173443503017L;
      long var10000 = -4144116149961438764L;
      long var10001 = -4143698412244164626L;
      var10001 = -4161195571238341735L;
      int var4 = 3 & 4;
      boolean var10003 = true;
      long var10002 = -4144294740273763836L;
      Globals.mc.field_1690.field_1886.method_23481((boolean)var4);
      var10002 = -4160588732421267008L;
      this.Ł = null;
   }

   private boolean λ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8A8ADC.a J
      // 003: ldc2_w 101222374578048
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -981675561405059716
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -985122447356199427
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -979753318255961714
      // 023: lload 2
      // 024: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: ldc2_w -977451896492189434
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 033: ldc2_w -985679059124086017
      // 036: lload 2
      // 037: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: iload 4
      // 03e: ifne 08d
      // 041: ldc2_w -986051674024657225
      // 044: lload 2
      // 045: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifeq 071
      // 04d: goto 05d
      // 050: ldc2_w -978061384469634632
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: bipush 3
      // 05e: bipush 4
      // 05f: iand
      // 060: bipush 1
      // 061: dup
      // 062: pop2
      // 063: ireturn
      // 064: ldc2_w -978061384469634632
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: ldc2_w -985122447356199427
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07a: ldc2_w -979753318255961714
      // 07d: lload 2
      // 07e: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: aload 0
      // 084: ldc2_w -985679059124086017
      // 087: lload 2
      // 088: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: dup
      // 08e: astore 5
      // 090: ldc2_w -986051674024657225
      // 093: lload 2
      // 094: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: iload 4
      // 09b: ifne 0d9
      // 09e: ifne 108
      // 0a1: goto 0b1
      // 0a4: ldc2_w -978061384469634632
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: aload 5
      // 0b3: ldc2_w -977739169691193294
      // 0b6: lload 2
      // 0b7: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -985826186479949791
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual net/minecraft/class_2248.method_9520 ()F
      // 0c5: ldc_w 1200.0
      // 0c8: fcmpl
      // 0c9: goto 0d9
      // 0cc: ldc2_w -978061384469634632
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: checkcast net/minecraft/class_151
      // 0d5: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d8: athrow
      // 0d9: iload 4
      // 0db: ifne 107
      // 0de: iflt 108
      // 0e1: goto 0f1
      // 0e4: ldc2_w -978061384469634632
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: bipush 3
      // 0f2: bipush 5
      // 0f3: iand
      // 0f4: dup
      // 0f5: dup
      // 0f6: pop2
      // 0f7: goto 107
      // 0fa: ldc2_w -978061384469634632
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: ireturn
      // 108: aload 0
      // 109: bipush 2
      // 10a: bipush 5
      // 10b: iand
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: ldc2_w -979706101582453173
      // 112: lload 2
      // 113: invokedynamic Y (Ljava/lang/Object;ZJJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: dup
      // 119: astore 0
      // 11a: arraylength
      // 11b: istore 5
      // 11d: bipush 3
      // 11e: bipush 4
      // 11f: iand
      // 120: bipush 1
      // 121: dup
      // 122: pop2
      // 123: dup
      // 124: istore 7
      // 126: iload 5
      // 128: if_icmpge 1e4
      // 12b: aload 0
      // 12c: iload 7
      // 12e: aaload
      // 12f: astore 6
      // 131: ldc2_w -985122447356199427
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13a: ldc2_w -979753318255961714
      // 13d: lload 2
      // 13e: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: aload 6
      // 145: ldc2_w -985679059124086017
      // 148: lload 2
      // 149: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: dup
      // 14f: astore 6
      // 151: ldc2_w -986051674024657225
      // 154: lload 2
      // 155: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: iload 4
      // 15c: ifne 1e8
      // 15f: iload 4
      // 161: ifne 1db
      // 164: goto 174
      // 167: ldc2_w -978061384469634632
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast net/minecraft/class_151
      // 170: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 173: athrow
      // 174: ifne 1c7
      // 177: goto 187
      // 17a: ldc2_w -978061384469634632
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: aload 6
      // 189: ldc2_w -977739169691193294
      // 18c: lload 2
      // 18d: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_8A8ADC.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w -985826186479949791
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: invokevirtual net/minecraft/class_2248.method_9520 ()F
      // 19b: ldc_w 1200.0
      // 19e: fcmpg
      // 19f: iload 4
      // 1a1: ifne 1e1
      // 1a4: goto 1b4
      // 1a7: ldc2_w -978061384469634632
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast net/minecraft/class_151
      // 1b0: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b3: athrow
      // 1b4: ifge 1dc
      // 1b7: goto 1c7
      // 1ba: ldc2_w -978061384469634632
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast net/minecraft/class_151
      // 1c3: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c6: athrow
      // 1c7: bipush 0
      // 1c8: bipush 1
      // 1c9: dup
      // 1ca: pop2
      // 1cb: goto 1db
      // 1ce: ldc2_w -978061384469634632
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast net/minecraft/class_151
      // 1d7: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1da: athrow
      // 1db: ireturn
      // 1dc: iinc 7 1
      // 1df: iload 7
      // 1e1: goto 126
      // 1e4: bipush 1
      // 1e5: dup
      // 1e6: dup
      // 1e7: pop2
      // 1e8: ireturn
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 127168496150152L;
      long var10002 = -4367452344281291551L;
      this.Ł = null;
   }

   public Module_8A8ADC() {
      long var1 = a ^ 91085906814848L;
      short var10002 = 30768;
      long var10003 = 6451803168852467064L ^ var1;
      short var33 = 2207;
      long var10004 = 5278054559730773462L ^ var1;
      String var34 = C_7B66BF.Ӿ("Automatically mines");
      var10004 = 4784722950469615156L;
      super("AutoMine", var34, ModuleCategory.PLAYER);
      short var70 = 13844;
      long var10005 = 3052921804108600153L ^ var1;
      var10005 = 4785302917595424939L;
      String var71 = "Ih`b";
      var10005 = 4784263081019107035L;
      this.Ʌ = new EnumSetting<>(var71, Enum_15A4EC.CONTINUOUS);
      short var35 = 4165;
      var10004 = 4764609656301270286L ^ var1;
      var10004 = 4786696139623440296L;
      String var36 = C_7B66BF.Ӿ("<enc:50ee7857>");
      int var74 = 3 >> 2;
      boolean var10006 = true;
      var10005 = 4784217941705659157L;
      BooleanSetting var10001 = new BooleanSetting(var36, Boolean.valueOf((boolean)var74));
      BooleanSupplier var16 = () -> {
         long var1x = a ^ 23073171822061L;

         try {
            long var4x = 3462338469562044787L;
            var4x = 3462226459833077378L;
            Object var10000x = this.Ʌ.getValue();
            var4x = 3461117224478282934L;
            if (var10000x == Enum_15A4EC.CONTINUOUS) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var3x) {
            long var10001x = 3458890587715068885L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4786684379155794695L;
      this.щ = var10001.setVisibility(var16);
      var10002 = 30303;
      var10003 = 6714225294342476572L ^ var1;
      var10003 = 4785302917595424939L;
      String var18 = "SlukrcoAipnpnat";
      int var40 = 3 >> 1;
      int var89 = 3 >> 1;
      var10004 = 4784217941705659157L;
      var10001 = new BooleanSetting(var18, Boolean.valueOf((boolean)var40));
      BooleanSupplier var19 = () -> {
         long var1x = a ^ 76958500252941L;

         try {
            long var4x = 643138968561281427L;
            var4x = 642921408940947042L;
            Object var10000x = this.Ʌ.getValue();
            var4x = 641774789386021974L;
            if (var10000x == Enum_15A4EC.CONTINUOUS) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var3x) {
            long var10001x = 639550367479552821L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4786684379155794695L;
      this.Ϫ = var10001.setVisibility(var19);
      Setting_68FECE var10000 = new Setting_68FECE();
      short var20 = 1;
      int var5 = 3 ^ 3;
      boolean var42 = true;
      int var76 = 3 >> 1;
      int var43 = 3 >> 1;
      boolean var90 = true;
      int var91 = 4 ^ 5;
      int var77 = 4 ^ 5;
      long var117 = 4779775370839392507L;
      Setting_68FECE var7 = var10000.ό((boolean)var76, (boolean)var5, (boolean)var43, (boolean)var77, (boolean)var91);
      BooleanSupplier var22 = () -> {
         long var1x = a ^ 36672640732822L;

         try {
            long var4x = -6091250605758166520L;
            var4x = -6091266682158606855L;
            Object var10000x = this.Ʌ.getValue();
            var4x = -6104749410232268654L;
            if (var10000x == Enum_15A4EC.FEET) {
               int var7x = 3 & 5;
               return (boolean)(3 & 5);
            }
         } catch (class_151 var3x) {
            long var10001x = -6090195939287467858L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4782965398271869130L;
      this.ĸ = var7.ǧ(var22);
      var20 = 16794;
      var10003 = 3836926775612007636L ^ var1;
      var10003 = 4786696139623440296L;
      String var24 = C_7B66BF.Ӿ("<enc:48455005>");
      int var47 = 2 ^ 3;
      int var92 = 2 ^ 3;
      var10004 = 4784217941705659157L;
      var10001 = new BooleanSetting(var24, Boolean.valueOf((boolean)var47));
      BooleanSupplier var25 = () -> {
         long var1x = a ^ 65461101322539L;

         try {
            long var4x = 345260992419030453L;
            var4x = 345198179794958916L;
            Object var10000x = this.Ʌ.getValue();
            var4x = 358748733944178479L;
            if (var10000x == Enum_15A4EC.FEET) {
               int var7x = 3 >> 1;
               return (boolean)(3 >> 1);
            }
         } catch (class_151 var3x) {
            long var10001x = 344065623702624019L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4786684379155794695L;
      this.ȡ = var10001.setVisibility(var25);
      short var79 = 16299;
      var10005 = 3378524001471929063L ^ var1;
      var10005 = 4785302917595424939L;
      String var80 = "Wpmsgo";
      int var95 = 3 >> 1;
      int var10007 = 3 >> 1;
      long var118 = 4784217941705659157L;
      this.ʝ = new BooleanSetting(var80, Boolean.valueOf((boolean)var95));
      short var49 = 14216;
      var10004 = 6266858724213560007L ^ var1;
      var10004 = 4786696139623440296L;
      String var50 = C_7B66BF.Ӿ("<enc:223a679>");
      int var83 = 3 >> 2;
      var10006 = true;
      var10005 = 4784217941705659157L;
      var10001 = new BooleanSetting(var50, Boolean.valueOf((boolean)var83));
      BooleanSupplier var26 = () -> {
         long var1x = a ^ 73317415445299L;

         try {
            long var4x = 491706190269474733L;
            var4x = 491484780076611676L;
            Object var10000x = this.Ʌ.getValue();
            var4x = 496224120802714935L;
            if (var10000x == Enum_15A4EC.FEET) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var3x) {
            long var10001x = 494873671442617611L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4786684379155794695L;
      this.ë = var10001.setVisibility(var26);
      var20 = 8517;
      var10003 = 8748463784434729991L ^ var1;
      var10003 = 4785302917595424939L;
      String var28 = "Vf}svfgb";
      int var54 = 3 & 4;
      boolean var97 = true;
      var10004 = 4784217941705659157L;
      var10001 = new BooleanSetting(var28, Boolean.valueOf((boolean)var54));
      BooleanSupplier var29 = () -> {
         long var1x = a ^ 111580709547353L;

         try {
            long var4x = -8594904413971027513L;
            var4x = -8595052714156313034L;
            Object var10000x = this.Ʌ.getValue();
            var4x = -8608394427684902051L;
            if (var10000x == Enum_15A4EC.FEET) {
               int var7x = 5 >> 2;
               return (boolean)(5 >> 2);
            }
         } catch (class_151 var3x) {
            long var10001x = -8596242290206745759L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4786684379155794695L;
      this.ф = var10001.setVisibility(var29);
      var20 = 27635;
      var10003 = 5307552402375429817L ^ var1;
      var10003 = 4786696139623440296L;
      String var31 = C_7B66BF.Ӿ("<enc:6b00eaae>");
      int var58 = 5 >> 2;
      int var98 = 5 >> 2;
      var10004 = 4784217941705659157L;
      var10001 = new BooleanSetting(var31, Boolean.valueOf((boolean)var58));
      BooleanSupplier var32 = () -> {
         long var1x = a ^ 80590102184574L;

         try {
            long var4x = 2855264337863788256L;
            var4x = 2855019556065450257L;
            Object var10000x = this.Ʌ.getValue();
            var4x = 2859780060259550330L;
            if (var10000x == Enum_15A4EC.FEET) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var3x) {
            long var10001x = 2851674795520488518L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 4786684379155794695L;
      this.ң = var10001.setVisibility(var32);
      long var12 = 4786581788069716465L;
      BooleanSetting var3 = this.ȡ;
      int var60 = 4 ^ 5;
      Setting[] var13 = new Setting[4 ^ 5];
      boolean var61 = true;
      int var62 = 5 >> 3;
      boolean var99 = true;
      var10005 = 4784363498794516161L;
      var13[var62] = this.ʝ;
      e<"S">(var3, var13, 4783404861190705140L, var1);
      int var14 = d<"b">(30536, 7663223819920355837L ^ var1);
      boolean var63 = true;
      Setting[] var15 = new Setting[var14];
      boolean var64 = true;
      int var65 = 3 ^ 3;
      boolean var101 = true;
      var10005 = 4783372928798499614L;
      var15[var65] = this.Ʌ;
      int var66 = 3 & 5;
      int var103 = 3 & 5;
      var10005 = 4779652275992527701L;
      var15[var66] = this.щ;
      boolean var105 = true;
      var10005 = 4778635490464890437L;
      var15[2] = this.Ϫ;
      boolean var107 = true;
      var10005 = 4783572179949585398L;
      var15[3] = this.ĸ;
      boolean var109 = true;
      var10005 = 4786581788069716465L;
      var15[4] = this.ȡ;
      boolean var111 = true;
      var10005 = 4779390470562808644L;
      var15[5] = this.ë;
      int var67 = d<"b">(3268, 6008326760139508339L ^ var1);
      boolean var113 = true;
      var10005 = 4784001106329924221L;
      var15[var67] = this.ф;
      int var68 = d<"b">(11769, 748547404342618959L ^ var1);
      boolean var115 = true;
      var10005 = 4786167256269404182L;
      var15[var68] = this.ң;
      e<"S">(this, var15, 4786231163204254321L, var1);
   }

   @Override
   public String getMetadata() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8A8ADC.a J
      // 03: ldc2_w 136031594857883
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2340540232497708903
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 2340426198032335109
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_8A8ADC.Ʌ Lorg/rusherhack/core/setting/EnumSetting;
      // 1c: iload 3
      // 1d: ifne b3
      // 20: ldc2_w 2340222381632069364
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 29: ldc2_w 2326892212975960991
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: getstatic org/rusherhack/client/impl/Enum_15A4EC.FEET Lorg/rusherhack/client/impl/Enum_15A4EC;
      // 32: if_acmpne a9
      // 35: goto 45
      // 38: ldc2_w 2339089963085525923
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w 2328044578584359322
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield org/rusherhack/client/impl/Module_8A8ADC.ʳ Lnet/minecraft/class_1297;
      // 4f: iload 3
      // 50: ifne 90
      // 53: goto 63
      // 56: ldc2_w 2339089963085525923
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: ifnull a5
      // 66: goto 76
      // 69: ldc2_w 2339089963085525923
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 0
      // 77: ldc2_w 2328044578584359322
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: getfield org/rusherhack/client/impl/Module_8A8ADC.ʳ Lnet/minecraft/class_1297;
      // 80: goto 90
      // 83: ldc2_w 2339089963085525923
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: ldc2_w 2338511641556535074
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 99: ldc2_w 2338355480392570938
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // a4: areturn
      // a5: ldc_w ""
      // a8: areturn
      // a9: aload 0
      // aa: ldc2_w 2340426198032335109
      // ad: lload 1
      // ae: pop2
      // af: pop2
      // b0: getfield org/rusherhack/client/impl/Module_8A8ADC.Ʌ Lorg/rusherhack/core/setting/EnumSetting;
      // b3: ldc2_w 2338840002641916900
      // b6: lload 1
      // b7: pop2
      // b8: pop2
      // b9: invokevirtual org/rusherhack/core/setting/EnumSetting.getDisplayValue ()Ljava/lang/String;
      // bc: areturn
   }

   static {
      b();
      long var11 = a ^ 32504225589508L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "Å\u008b\u001ecËÎAô\u0017à$ìÙÒôÛ\u0010a¨\u001ez½$({eB\u009e\u0002ë$XP ÐøW9_\u0098\u0016\u0084Ù\u0004é\u008dRÊ£?Y*ê\u0097\u008f¦\\(tlp\u0085jýÊè(dDU%ý|+ ú\u0081ø\rå\u0097\u008a¶\u0005ÁrGÍù.ø\u0093FK7Êk\u00119«\u008eò\u0082Ðs\u0001´\u0018ëûÓ5\u0010 ](æÀbUÑ\u009b\u008f$\u008b¶\bx>{5S\u0018,Ì\u007fG-ÍÔ\bt¾¥\u0010eB\\#¦»\u0002; \u0000\u001dß\u0010¿øtÉPz*ð\u0017\u0081q\u009fÜH>;\u0010áÀ2\u001fæmË~*m\u0004¢Úâ\u000b\u0017";
      int var19 = "Å\u008b\u001ecËÎAô\u0017à$ìÙÒôÛ\u0010a¨\u001ez½$({eB\u009e\u0002ë$XP ÐøW9_\u0098\u0016\u0084Ù\u0004é\u008dRÊ£?Y*ê\u0097\u008f¦\\(tlp\u0085jýÊè(dDU%ý|+ ú\u0081ø\rå\u0097\u008a¶\u0005ÁrGÍù.ø\u0093FK7Êk\u00119«\u008eò\u0082Ðs\u0001´\u0018ëûÓ5\u0010 ](æÀbUÑ\u009b\u008f$\u008b¶\bx>{5S\u0018,Ì\u007fG-ÍÔ\bt¾¥\u0010eB\\#¦»\u0002; \u0000\u001dß\u0010¿øtÉPz*ð\u0017\u0081q\u009fÜH>;\u0010áÀ2\u001fæmË~*m\u0004¢Úâ\u000b\u0017"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[10];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u009f¦Q^(ù2_ÒgÊ\u0011\fÅÊL@$§ùöîâ\u0004";
                     int var5 = "\u009f¦Q^(ù2_ÒgÊ\u0011\fÅÊL@$§ùöîâ\u0004".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "¤\u008e¦×!%VÐD\u009b¬LËW\u0015ÃËWÚK*V\u0091õM\u009c\u00994$#çÄ\u0018\u0018\u0093\u009cyKJÂª,@¿ x[ÁlGJ|\u0004õ\noz";
                  var19 = "¤\u008e¦×!%VÐD\u009b¬LËW\u0015ÃËWÚK*V\u0091õM\u009c\u00994$#çÄ\u0018\u0018\u0093\u009cyKJÂª,@¿ x[ÁlGJ|\u0004õ\noz".length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26425;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8A8ADC", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8A8ADC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1220;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8A8ADC", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8A8ADC" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 12;
               case 1 -> 61;
               case 2 -> 11;
               case 3 -> 33;
               case 4 -> 37;
               case 5 -> 23;
               case 6 -> 10;
               case 7 -> 32;
               case 8 -> 19;
               case 9 -> 31;
               case 10 -> 36;
               case 11 -> 5;
               case 12 -> 4;
               case 13 -> 25;
               case 14 -> 16;
               case 15 -> 26;
               case 16 -> 45;
               case 17 -> 21;
               case 18 -> 53;
               case 19 -> 8;
               case 20 -> 3;
               case 21 -> 9;
               case 22 -> 50;
               case 23 -> 34;
               case 24 -> 42;
               case 25 -> 0;
               case 26 -> 2;
               case 27 -> 48;
               case 28 -> 55;
               case 29 -> 56;
               case 30 -> 49;
               case 31 -> 46;
               case 32 -> 13;
               case 33 -> 47;
               case 34 -> 30;
               case 35 -> 60;
               case 36 -> 57;
               case 37 -> 41;
               case 38 -> 24;
               case 39 -> 29;
               case 40 -> 43;
               case 41 -> 40;
               case 42 -> 28;
               case 43 -> 63;
               case 44 -> 62;
               case 45 -> 54;
               case 46 -> 44;
               case 47 -> 38;
               case 48 -> 52;
               case 49 -> 35;
               case 50 -> 27;
               case 51 -> 17;
               case 52 -> 1;
               case 53 -> 14;
               case 54 -> 15;
               case 55 -> 20;
               case 56 -> 51;
               case 57 -> 22;
               case 58 -> 39;
               case 59 -> 7;
               case 60 -> 59;
               case 61 -> 18;
               case 62 -> 58;
               default -> 6;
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
      j[0] = ",\u0019s_\u0019\u0007,\u0019d\u0003\u0015\b6Rd\u001d\u0015\u001d1#6CMY";
      j[1] = "\u0006?y,\u00078\u0006?np\u000b7\u001ctnn\u000b\"\u001b\u0005?7\\`";
      j[2] = "A\u0004\u001cF\u0005S]\u001e\u001e\u001a\u001fGM\u001dU\u000b\u0018TKX\b\r\u0003RG\u0018\u001cF$CZ\u0002\u0012\u0006\u0010";
      j[3] = "\rk\u0011j9U\u0006d\u0000%X[\ro\u0004\u007f";
      j[4] = "\u00171#}\u0013\u001f\u000b+!!\t\u000b\u001b(j0\u000e\u0018\u001dm76\u0015\u001e\u0011-#}$\u0004\r.\u00176\u0015\u001e\u0011-#";
      j[5] = ">_fBRf5Pw\r/~&W~D";
      j[6] = "U\u001dQylsI\u0007S%vgY\u0004\u00184ro_\u0001BywkJ\u0003\u0018Έ";
      j[7] = "\u000b\u0016n\u0007\u0006m\u0017\fl[\u001cy\u0007\u000f'J\u0018q\u0001\n}\u0007\u001du\u0014\b'ɟ";
      j[8] = "\u007ffY\u001eF\u001cc|[B\\\bs\u007f\u0010SX\u0000uzJ\u001e]\u0004`x\u0010Ȩ";
      j[9] = int.class;
      k[9] = "java/lang/Integer";
      j[10] = " \u0015o\u00174; \u0015xK84:^xU8!=/*\fh";
      j[11] = "5\u00028$\u0016%)\u0018:x\f19\u001bqi\u000b\"?^,o\u0010$3\u001e8$&?5\u001c:k\n\u0003?\u0004+c\n7";
      j[12] = "h[\u001a#T?Ab\u00069Vc[v\u0016:\u001dr\\e\u0010\u007f@tGc\u001c?T?`r\u0001%Z\u007fT,";
      j[13] = void.class;
      k[13] = "java/lang/Void";
      j[14] = "\u00109P\u0018!\u0010\f#RD;\u0004\u001c \u0019U?\f\u001a%C\u0018:\b\u000f'\u0019ȱ";
      j[15] = "Q+Jj<qZ$[%PrT&Yj|";
      j[16] = boolean.class;
      k[16] = "java/lang/Boolean";
      j[17] = "tq\u0016}+Sjy\f2cSps\u0014ujH0R\u000fsiC\u007f~3iuVry\u0005n";
      j[18] = "X!\u0003W2{D;\u0001\u000b(oT8J\u001a,gR=\u0010W)cG?J¸";
      j[19] = "Pi  :9Ls\"| -\\pim$%Zu3 )<V5!k)8Ji\" %#[n+kf\u0001P\u007f2b-";
      j[20] = "j\u0011#d)SC(?~+\u000fY</}`\u001e^/)8=\u0018E)%x)Sb88b'\u0013Vf";
      j[21] = "g79P\u0000!{-;\f\u001a5k.p\u001d\u001e=m+*P\u0013$ak,\u001b\u001c0m7p:\u00005\u007f\b1\u001a\u0017";
      j[22] = "#M>N\u001c8?W<\u0012\u0006,/Tw\u0003\u0002$)Q-N\u000f=%\u0011?\u0005\u000f99M<N\u0003\"(J5\u0005@\u0000#[,\f\u000b\u000e-K<\u0007\u0001?5";
      j[23] = " f\u0004\u001e\u001f\u000f f\u0013B\u0013\u0000:-\u0013\\\u0013\u0015=\\B\u0003A^";
      j[24] = "P!.4\u001epP!9h\u0012\u007fJj9v\u0012jM\u001bl)K";
      j[25] = "THY&SCTHNz_LN\u0003Nd_YIr\u001f>\u0006\u001a";
      j[26] = "\u000f\u001bB 0\u0002\u000f\u001bU|<\r\u0015PUb<\u0018\u0012!\u0004<iS";
      j[27] = float.class;
      k[27] = "java/lang/Float";
      j[28] = "k*\u0018F7.k*\u000f\u001a;!qa\u000f\u0004;4v\u0010_Yj";
      j[29] = "b\u0005<iY<~\u001f>5C(n\u001cu$G h\u0019/iԕ";
      j[30] = "\u007f\u0017mi\bPI2mi\u001f\fE=w\"\u001f\u0012E(pSNM\u0017c8";
      j[31] = "P.\u0017:6oL4\u0015f,{\\7^w(sZ2\u0004:%jVr7x+x^0\u0003";
      j[32] = "0B\\[ {,X^\u0007:o<[\u0015\u0016>g:^O[;c/\\\u0015ǩ";
      j[33] = "r^\u000bo>jr^\u001c32eh\u0015\u001c-2podNvj:";
      j[34] = "!RzK21=Hx\u0017(%-K3\u0006,-+NiK\u0002";
      j[35] = "o\u00189iu{o\u0018.5ytuS.+yar\"\u007ft  ";
      j[36] = "Az?y\r\u001dAz(%\u0001\u0012[1(;\u0001\u0007\\@xnVA";
      j[37] = "\u0010\u0011\u0003\fC.\u0010\u0011\u0014PO!\nZ\u0014NO4\r+E\u0011\u0017c\u001d\u0018\u0016Q]\u0018L@G";
      j[38] = "dvS<?Nz~IsRTcgD/pOae";
      j[39] = "@=3{jy^5)4\"yD?1s+b\u0004\b*^+yH0 \\1bI(,u*";
      j[40] = "\u0016\u0003\u0004\u000fFS\u0016\u0003\u0013SJ\\\fH\u0013MJI\u000b9G\u0015\u001d";
      j[41] = ";,P\"56;,G~99!gG`9,&\u0016\u00168k";
      j[42] = "2\r\u0017(\u000e\u0000.\u0017\u0015t\u0014\u0014>\u0014^e\u0010\u001c8\u0011\u0004(\u001d\u00054Q\u0005r\u0015\u0019.Q9h\n\u00103\u000b\u001ft\u0005 )\u0016\u001cu";
      j[43] = "{hW\u00121/{h@N= a#@P=5fR\u0015\u000fj";
      j[44] = "\u0005Eod\bo\u001bMu+js\u001cP";
      j[45] = "r\u001aw&'Jl\u0012mi@K}\t`3fM";
      j[46] = "\u000fg]\b%w\u000fgJT)x\u0015,JJ)m\u0012]\u0018\u0014~&";
      j[47] = "\u000f\u0014s|Z<\u000f\u0014d V3\u0015_d>V&\u0012.5a\u000e";
      j[48] = "3T9EW`-\\#\n\u001f`7V;M\u0016{we=A\u001d|:T;A";
      j[49] = "fb<A\u0006czx>\u001d\u001cwj{u\f\u0018\u007fl~/A\u001d{y|uǿ";
      j[50] = double.class;
      k[50] = "java/lang/Double";
      j[51] = "\"PmrWc>Jo.Mw.I$?I\u007f(L~rDf$\f\u007f(Lz>\f]3Wz)w~5Ie";
      j[52] = "=V\n\u0002`U!L\b^zA1OCO~I7J\u0019\u0002sP;\n\u0018X{L!\n=@sY7V8X{L!";
      j[53] = "ruod\u000f`rux8\u0003oh>x&\u0003zoO)|W";
      j[54] = "\u0012\u0013[$_a\u0012\u0013LxSn\bXLfS{\u000f)\u001e3\u0000:";
      j[55] = "j\u0013#\u0013$8v\t!O>,f\nj^:$`\u000f0\u0013А";
      j[56] = "\u0005;RxL\u001b\u0005;E$@\u0014\u001fpE:@\u0001\u0018\u0001\u0015o\u0014K";
      j[57] = "/N\u001cu\r|/N\u000b)\u0001s5\u0005\u000b7\u0001f2t[bU,eH\u0004:\u0013f\u001e\u0019\\i";
      j[58] = "K.5(,kU&/gM|K* =q";
      j[59] = "\b\b5e\u0018\u0004\u0014\u001279\u0002\u0010\u0004\u0011|(\u0006\u0018\u0002\u0014&e\u000b\u0001\u000eT\u0000>\u0019\u0019\u0002\b\u001a*\t\u001a&*\u001b";
      j[60] = "{a\u001d(\u0012?g{\u001ft\b+wxTe\f#q}\u000e(\u0001:}=\t\u007f\u0013>q~TO2%`r\u000eo\u000f$Yr\u0014g\u0007/f";
      j[61] = "\t F~\u0013\u0012\u0015:D\"\t\u0006\u00059\u000f3\r\u000e\u0003<U~«";
      j[62] = "\u0012\f\u0002\u0010WE\u0012\f\u0015L[J\bG\u0015R[_\u000f6D\r\u000f\u001c";
      j[63] = "CQ\u0002\u0001jBCQ\u0015]fMY\u001a\u0015CfX^kE\u00162\u0012\tW\u001aNtXr\u0007O\u00197";
      j[64] = "D,Ya\r0X6[=\u0017$H5\u0010,\u0013,N0Ja\u001e5Bp_,\u001c X-Q=\fkN0J&\u000b<\u0005\u0017s&\u0007,E\u001bP;\u00161R";
      j[65] = "f\u00176\u0015@2f\u0017!IL=|\\!WL({-q\n\u0018";
      j[66] = "Q\u0019b$B$Q\u0019uxN+KRufN>L#%:\u001b";
      j[67] = "?W(\u001fLt'Y-\u00174\u0015X\u0000*\u000fE9b\u0019=RWI:Z*\u0000V/&\u00180\u00024";
      j[68] = "#\u00197YsD`\u001adQ\u0019\u001cv\u0011\u0000^s.w\u0001'B\u007f\u001aa}6\u0013'\u0011f\u000fg\u0012}\u001e\u001aL;_t\u0014*\f*\u001d#u";
      j[69] = "\u001c\u0002e:;$XQ=aZ;\t\u001c976\t]_f`a^\u001c\u0012'2*a\u0003\u001d!<Z";
      j[70] = "ce\u0019 1j;t\u0003'PŢ^cK\"k;4a\u0003!!";
      j[71] = "G\u0006B>\u001e<L]\u0018ng+H\u001e\u001c9\u000b\u0019\u001c_Bog$O\u0001\u001e&\b2\\\u001d\u001a^";
      j[72] = "k^OB\u0013)(]\u001cJyw?F}Q\u001de?:\u0019Y\u0015h\"\u000bAJ\u0015rR";
      j[73] = "V\u001baw1iF\u0000mgV{H\u001fhe,qI\u0015\\k+zK\u0017\u0010v?m^\u0007\u007fh-,Ezim'kH\u0003yv+{/";
      j[74] = "ltP-xfp1AsH8z2\\p$\n,u\u0001(q]kvXsr0gpPlH";
      j[75] = "\u0001DrIUWYUhN4Ȣ<\u0011iG[_YM|O^";
      j[76] = "r\u0007\u001e1X)6\u0007@8bbc\u0014a8\u001esg\u0012z;\u0005e\u000eV^5Yg1\u0005O\"\u000e\u0019?\b]2\u0003)\u007f\u0019\u001feb";
      j[77] = "6o ISeqw$\u00106Ń\u000b3 \u001e\ry4`1\tZ\u0007";
      j[78] = "\tbU\u001b\u0006y\u000b*VQoǼ`1YLU\"\u0001 P\u001d\u0006\u0013\tbU\u001b\u0006y\u000b*VQo";
      j[79] = "-\"tkD7&y.;=+.+.gj|pxs\u000bA7u66k\u0006#.(";
      j[80] = "|CED\"\u0003w\u0018\u001f\u0014[\u001f\u007fJ\u001fH\fH \u0017D$4\u000f~FG\u00185N&\u001f";
      j[81] = "OCe\u001fCZKJh\u001f ȉ,L=\u0011N\u0001QL|\u0015J0FIe\u0011X_PZy\u0015 TCGh\u001e\u001aISB}s";
      j[82] = "^\u0012(j\u0013\u000f\t\b%s,\u0006P\u0014&yE\ni\u001a&iAl]\u0019!vT\u0003K\n=r,";
      j[83] = "\u000f,tf~\u0015Ix#\u007f\u0010\u0012\u000e$cdl\u0014\bIgph\u001f\u0013)sfyNr";
      j[84] = "d<nNfbxy\u007f\u0010V<rzb\u0013:\u000e!?:HV&tw3\u0004:%t8?tg9ckcD'(!<\u0002";
      j[85] = "a#\u0007\u0000\u001dJjx]PdVb*]\f3\u0001<y\u0004`\u001bDb,E\u001a\u0005@r-";
      j[86] = "|X/)~'c\u001d%Lx,a\u0000( J{!]vq\u001d.&\u0002!}`.g\u0006%L";
      j[87] = "|q\u001a|0]~x]cU|VTu\\\u000f$|q\u001a|0]~x]c";
      j[88] = "BI'\u0012\nzO\u001f<N:R9h\u0012>|D9s\u0015\u007f\u0006~\u0017C~\u001c\u000b(\f\u001f";
      j[89] = "T$^I+K\f5DNJ˦i{\rY$\u0013T,RK8";
      j[90] = "8U\u000f\nq8`D\u0015\r\u0010γ\u0005U^\n~1xU\u001f\u000ez\u0000oP\u0006\nhoyC\u001a\u000e\u0010";
      j[91] = "\r'Fg\u0016QI'\u0018n,\u000f\u0010.\u0015HP\f\u0014\b\u001euF\b\u000bH\to\u0017^I4\u0006rKQq1\u0018xW\u0006\b!\u0003tGaO7\u00132R^\u001c&\u0004e,";
      j[92] = "\u0013=A](_K,[ZIЫ.b\u0012M'\u0007\u00135M_;";
      j[93] = "5B'aAN#G(b{ӋDAm{\u0015\u001a9A,\u007f\u0011+.D5{\u0003D8W)\u007f{";
      j[94] = "\ru\u0004>\u001a\u0005\u0001s\f! \r\u001c1\u0000=L?HuZc \u001aA2\u000bj_\u000e\u001dpXZ\\P\u0015)Z7PV\u001d6`";
      j[95] = "DpCw+\u000b\u0013jNn\u0014\u0016DuTdS\u0006-{Cjv\u0010BmPvrhDpCw+\u000b\u0013jNn\u0014";
      j[96] = "\n}#Waf\u0015r%Y\u00117\u0013b9YF`I4g5i+\fm-\nv$\nc";
      j[97] = "S\u000bM21\u001bN\u0019\n,REL\u00199&.K]\u0004\u0019;\tM[\u0019\u0019,RK\u0019\u0005\u0011#4T\\\u000ft04\u0011\u001e]\b?)M\u0011e\t%?AO\u0003OqhX!";
      j[98] = "\u0015AKW^2MPQP?Ń(A\u001aWQ;UA[SU";
      j[99] = "TT\u000b0$\u000e\fE\u00117Eҝi\u000bX +VT\\\u000727";
      j[100] = "\u0010L0\u0000B\u0002\u0013L\u007f\f2\u0000\u000eJ%]eS_\u001fq1M\u0005\u001e\u00161]N\u0005Q\u001a";
      j[101] = "j?^?~.:bWc1U<jG\u0013%28da4(>3\u0007Ii>>cx]5|mS";
      j[102] = "\u0011&SNQ\rQ\u007f\u0013F\\lMr\u0016IQ\u0000\u007f&S\u0010\u000elBu\tKN\u0003Tf\u0015O6";
      j[103] = ".K\b:y'(Z]!\u001b:#WR'w\bt\u0015\bz#_w\u0012O=*ft\u001a_-p_!\u0010P.*\"!QT*\u001bfw\u0012U'z&.R]*\u001b";
      j[104] = "s&TO\\\u0007''\u0010A\twϴ\u001cP\u0005]\u00120fS@\n\t%\u001c\u0011\\Z\u001d+fU\u000f\u0002FJ";
      j[105] = "9wAlMm{&Bx\u0000\u0004n'JuPS9v\u0017/<=ixUxFzj9[u";
      j[106] = "`\\{\bJ\u000f9@9E6Ǜ\u0005YqY\f\r`],]N`e_{CT\u0018cN.X6\u00028C/[P\u001ezY-9";
      j[107] = "\rF\u001a\u0002PK\u0000\u0010\u0001^`OKM\u0012\t\tL1\u001f\f\u0005[V\u000eL\u001d\u0012\f(";
      j[108] = "+a?/kd'g70Ql:%;,=^nabzQuo=?q<yi5 K-13=a&!7;\"[";
      j[109] = "V$u_a\u0019P5 D\u0003\u0004[8/Bo6\fzu\u001c?a\u000f}2X2X\fu\"HhaY\u007f-K2\u001cY>)O\u0003\u0003\u000b8!Ge\u001fI\"#%";
      j[110] = "D7p_vH\u00045d\u001aM@\u0010rN]7N\u001ba\u0015\u001a1\u0015\u0006gtBqU\u0002\u000e";
      j[111] = "G^^\u0011\u0005EP\u001d\u0005\u0016:\u0011)\\DSATH\u0004\u0004\u0013E=\u0012\u001b\u0002\u0012S\\J[B\u0016:";
      j[112] = "7.6o\"+(k<\n$ *v1f\u0016pj)i\nxt3hmm8v'-V";
      j[113] = "32YW\u0015>3s]S$&1u[^H\u0014e1\u0003\u0006\u0018C32YW\u0015>3s]S$";
      j[114] = "Hk\u001614\b\u001an\u0010)2r\u001f1\u00007$%HkQcHKJ+\u000f/2\u0019O-\u0017)";
      j[115] = "JMx|g\r\u0015\rs|vl\t\u001coo}\u0016\u001e7qtZ\u0011\u0017\u0015\u0016(}\u0000\u0003\u0001'pn\u0000\u0019q,sp\u001c\u0003@t`p\u0006s";
      j[116] = "w\b&r%o+\u001d.w\u0015e \u0005\u0006|nr)\u0010;C|n0\u0014J&i06\u0010+~)p2y";
      j[117] = "=1\u0001\u00078\u007f; T\u001cZb0-[\u001a6Pgo\u0001Ef\u0007<<\\\u00139~e2]\u001bZ";
      j[118] = "E\tw&35NR-vJ)F\u0000-*\u001d~\u0018WuF1}KWy}-8Z\t";
      j[119] = "'cx8!'3uii@!4n|Tz&5npe\"55t\u0000";
      j[120] = "3_l[d\u0001kNv\\\u0005P\u000e\u000feC=Gt]t_d91S|\u0001{CcB`X\u0005";
      j[121] = "P}H%-O\blR\"Lɞm\"\u001b5\"\u0017PuD'>";
      j[122] = "LLSq<\u0003\u001b\u0013Am\\E\u0011\t\u007f~'_\u0016\u0014E~ O|\u001eMsf\u000f\u001d\u000fD\"5>LLSq<\u0003\u001b\u0013Am\\";
      j[123] = ".\u001cNPT)t\n\u0016O(ҾEX\f\fS!$\u0000LLWH~\u001fJMA)&_\nI(";
      j[124] = "C_\n618JOZ/C/BJU5?8U~Y2?4IJON.e\u0011AH<\u007fdKN4\u007f#)BD\u0004?2k\u0015%";
      j[125] = "Yj#@0~\u0000va\rLÂ<lzK}mS5f\t0";
      j[126] = "O\fv_JL\u001b\f|\u001f\u0019!\u0019\\`5\u001c]\u001fM}\b\u001dd\u001fWu\u0000\u0016[v\b!\u0010E\u001a\u0019\u000b`\u001f\u0016Pv";
      j[127] = "c^vsWN'^(zm\u0010~W%\\\u0011\u0013zq.a\u0007\u0017e19{VA'M6f\nN\u001f\u000f6wV\u0000 \\'`\u0001~";
      j[128] = "Wsu?~8Cedn\u001f8@uK>o$)dg0} Frt,yX";
      j[129] = "C\u0016\u0000\td[\u0004\u000e\u0004P\u0001բ~\u001e\u0015WcA\u0011\b\u0006Kg9";
      j[130] = "JQ\u001crZ \rI\u0018+?Έw\r\u001c%\u0004<H^\r2SB";
      j[131] = "c\u000e\u0015\u00066$;\u001f\u000f\u0001Wÿ^QF\u00169|c\u0006\u0019\u0004%";
      j[132] = "Dy\u000e{x3E8V\"DjF{\u000e}(X\u001b<T\"D`\u0010e\u0000+9`Qa\u0004\u001a$o\u0011}\fb\"~Dfn";
      j[133] = "'\u001dPP*D$\\_\u0003`+\u007f[k\tvH\u007fF@'m+fB\u0013\u0004pQ\"\u0011K_\u0011AtCM\u0016~Wg_In{A}BW\u0001mRaF/";
      j[134] = ",uh3\u0012\u0007kmljwŠ\u0011*uqJ\u0000smmu\u0013";
      j[135] = "XWj\"M\u0016NRe!wƎ)Jw+\u000fIL\\r$\f";
      j[136] = "\u001b*dA\b/C;~Fiϵ&u7Q\u0007w\u001b\"hC\u001b";
      j[137] = "=JJ\u0015<~v\u0016LPh\u0014ѩtBS5z5\tB\u00121~\u0004\u001eG\u000b5lk\bT\u00171\u0014n\u001eN\n/{x\rR\u000eWf4\u000bFX(rhI\u0015h/v8\u001eL\u0012k%`E-";
      j[138] = "^\u0000=hbV\u0007\u000e<`\u0001JR\u0011:amx\u000eP`>\u0001M\u0002\u00114dgQ@\u000b6\u0006";
      j[139] = "Fdu\\\u0018;K2n\u0000(\u00167N@1\u0014?\u0013n,R\u0019i\b2";
      j[140] = ";7yR\u001fJ'rh\f/\u0014-qu\u000fC&{3)U\u0012q\"0i\u0006M\u0017>rs\u0004/";
      j[141] = "uqVR\u0013Y1q\b[)\u0006db2QM\u0004bb\u0004Pi\u000eut\u0000Fr\rnbi\u0002V\u00032`VQG\u0014e\u001e";
      j[142] = "} z6\u001c[9s\"m}Dh>&;\u0011v<}ylE!<}#6E\u0010y8/'G!";
      j[143] = "c>vNr3e/#U\u0010.n\",S|\u001c9`v\r-Ki4/Vh$\u007f'3R\u0010";
      j[144] = "D\u0015h\u0000[4\u0003\u00013\u001e'1U\u001b2\u0017K\u0003\u0002VjJ';\u0003\u0005<AZ;B\u00018p\u001ek]\rjA[.Q\u001chpM>[\u0005*\u001f[-G\u0001R";
      j[145] = "a\u0011\rIsX:M@Vj&6@PMzqa\u001e\u0000\u0014'&a\u0011\rIsX:M@Vj";
      j[146] = "/d\u001dkzv$?G;\u0003j,mGgT=s1\u001b\u000b:5+}Rbxd(i\u001f";
      j[147] = "\u0001PDa0$\u0000\u0011\u001c8\f}\u0003RDg`OT\u0014\u001f<3\u0018\u0001\u0015Fn=e\u0001TBj\fr\u0004MFxcd\u0017QB\u0000";
      j[148] = "9,[I7D%iJ\u0017\u0007\u001a/jW\u0014k(y(\u000bN;\u007f +K\u001de\u0019<iQ\u001f\u0007";
      j[149] = "\f%GsY\u001f\u0010`V-iA\u001acK.\u0005sJ \u0010xiEO\u007fN*\u000fZ\nu++TX\u0019}M7\u0016B\u001b\u001f";
      j[150] = "JE7\"{W\u0016\u001e!dr:\u0012\u0013%\u007f}W8\u001c?sc^\u001a\t6F\u007fW\f+6sb]\tu9%bT\u0011\u0013%gxVs\u0017fdpX\u0015\u000b$~r:\u000fM?|$W\u0003K7c\u001e";
      j[151] = "|!t\u001b)x;5/\u0005U}m/.\f9O:btVU)`/#\neiqmtk";
      j[152] = "|f}Q\u0007\u000b~.~\u001bnΥ\u00154w\t\f\u0019z\"d\u0015\ba\u007f4~\b\u0016\u000ei'b\fn\u000b\u007f=\u007f\u0012\u0001\u001dl!{j\u0004\u000bv<e\u0005\u0012\u0018j8\u001d\u0000\u0004\u0002w&r\u0016\u0017\u001es^tR\u000eZ|4v\u001a\r\u0010\u0015";
      j[153] = "V\b-;J?\u0012[u`+ C\u0016q6G\u0012\u0017U.n\u0014EAQs?\u001a8A\u0010w;+";
      j[154] = "\u0016=\u0011\u0001H]Q>P\u000fE'J9S\u0013FKxn\u0014O\u0011\u001e/>E\u0010C_@(V\fG'\u001e4S\u001e@\u0017^%\u0011I!";
      j[155] = "Ry;+\u0006\u000e\nh!,gʍowi)\u0002U\th,#";
      j[156] = " xtlh\u0014:4kv\u0004\u0016.Dty:\u0013<6\u007f\"`C";
      j[157] = "c/\u001d0;u`n\u0012cq\u001a'j\u000eg|w\u0000u\u001eg|{=tbvb&0s\u001821~k\u0012\u00003|t8t\u001cqfvZ#\u0002rm{jc\u00130:\u001a";
      j[158] = "2tk\r%@jeq\nDй\u000f+8\u001d*\u00182|g\u000f6";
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
               var12 = D(254992471054031L, 0L);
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
               var23 = D(254992471054031L, 0L);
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
               var23 = D(254992471054031L, 0L);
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
         if (var8 != 200 && var8 != 'c' && var8 != 'D' && var8 != 224) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8A8ADC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
