package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.Pair;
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
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2352;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.C_3EE415;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_7488B7 extends ToggleableModule {
   private float Ѣ;
   private final BooleanSetting Á;
   private final BooleanSetting Ǫ;
   private final BooleanSetting ɔ;
   private final ColorSetting Ě;
   private final BooleanSetting ʁ;
   private float ϝ;
   private final Timer Յ;
   private final BooleanSetting ȵ;
   private final EnumSetting<Enum_9ABEBC> Ž;
   private final BooleanSetting ԍ;
   private final NumberSetting<Integer> ˁ;
   private final EnumSetting<Enum_740DAA> ð;
   private final ListSetting<class_2248> ͳ;
   private final NumberSetting<Integer> ǻ;
   private final BooleanSetting Ã;
   private final NumberSetting<Integer> ǌ;
   private final BooleanSetting ǘ;
   private Map<class_2338, class_3965> Ù;
   private final BooleanSetting Ԃ;
   private final Timer ĉ;
   private final BooleanSetting ǩ;
   private final BooleanSetting ė;
   private class_2350 Ҁ;
   private final BooleanSetting ϵ;
   private final BooleanSetting ѹ;
   private final NumberSetting<Integer> ˢ;
   private Pair<class_2338, class_3965> ɞ;
   private final NumberSetting<Integer> Ӕ;
   private final BooleanSetting ő;
   private final BooleanSetting Җ;
   private final NumberSetting<Float> ф;
   private final WeakHashMap<Integer, Long> ռ;
   private final ListSetting<class_2248> Ҩ;
   private final BooleanSetting ҿ;
   private final BooleanSetting Ї;
   private double ɇ;
   public static Module_7488B7 ӈ;
   private final BooleanSetting ӱ;
   private final Timer Լ;
   private final BooleanSetting ƀ;
   private static final long a = C_D10D50.a(-4549795815192482541L, 3701122134602948153L, MethodHandles.lookup().lookupClass()).a(170378684161481L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[405];
   private static final String[] l = new String[405];

   private class_3965 ű(class_3965 param1, class_2338 param2, class_2680 param3, class_265 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 80169400673793
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -7577673840411708940
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 013: astore 7
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 3
      // 01a: ldc2_w -7574635992764933542
      // 01d: lload 5
      // 01f: pop2
      // 020: pop2
      // 021: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 024: ldc2_w -7587493407021509047
      // 027: lload 5
      // 029: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 2
      // 02f: ldc2_w -7591138448043961989
      // 032: lload 5
      // 034: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ifne 04c
      // 03c: aconst_null
      // 03d: areturn
      // 03e: ldc2_w -7575272592760579950
      // 041: lload 5
      // 043: pop2
      // 044: pop2
      // 045: checkcast java/lang/MatchException
      // 048: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04b: athrow
      // 04c: aload 0
      // 04d: aload 7
      // 04f: ifnull 1f8
      // 052: ldc2_w -7579134225316298429
      // 055: lload 5
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 05c: ldc2_w -7582192662358573832
      // 05f: lload 5
      // 061: pop2
      // 062: pop2
      // 063: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 066: if_acmpeq 1f7
      // 069: goto 07a
      // 06c: ldc2_w -7575272592760579950
      // 06f: lload 5
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: aload 3
      // 07b: ldc2_w -7590511026069605421
      // 07e: lload 5
      // 080: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: instanceof net/minecraft/class_2482
      // 088: aload 7
      // 08a: ifnull 133
      // 08d: goto 09e
      // 090: ldc2_w -7575272592760579950
      // 093: lload 5
      // 095: pop2
      // 096: pop2
      // 097: checkcast java/lang/MatchException
      // 09a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09d: athrow
      // 09e: ifne 0ea
      // 0a1: goto 0b2
      // 0a4: ldc2_w -7575272592760579950
      // 0a7: lload 5
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/MatchException
      // 0ae: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b1: athrow
      // 0b2: aload 3
      // 0b3: ldc2_w -7590511026069605421
      // 0b6: lload 5
      // 0b8: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: instanceof net/minecraft/class_2510
      // 0c0: aload 7
      // 0c2: ifnull 133
      // 0c5: goto 0d6
      // 0c8: ldc2_w -7575272592760579950
      // 0cb: lload 5
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/MatchException
      // 0d2: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d5: athrow
      // 0d6: ifeq 1f7
      // 0d9: goto 0ea
      // 0dc: ldc2_w -7575272592760579950
      // 0df: lload 5
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/MatchException
      // 0e6: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e9: athrow
      // 0ea: aload 1
      // 0eb: aload 7
      // 0ed: ifnull 137
      // 0f0: goto 101
      // 0f3: ldc2_w -7575272592760579950
      // 0f6: lload 5
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast java/lang/MatchException
      // 0fd: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 100: athrow
      // 101: ldc2_w -7578596337975404851
      // 104: lload 5
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/Module_7488B7.Ԃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 10b: ldc2_w -7587679564380290014
      // 10e: lload 5
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 115: checkcast java/lang/Boolean
      // 118: ldc2_w -7593052435680265848
      // 11b: lload 5
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 122: goto 133
      // 125: ldc2_w -7575272592760579950
      // 128: lload 5
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/MatchException
      // 12f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 132: athrow
      // 133: ifeq 144
      // 136: aload 1
      // 137: ldc2_w -7578896035229718718
      // 13a: lload 5
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield org/rusherhack/client/impl/Module_7488B7.ɇ D
      // 141: goto 177
      // 144: ldc2_w -7574635992764933542
      // 147: lload 5
      // 149: pop2
      // 14a: pop2
      // 14b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14e: ldc2_w -7585520066331752371
      // 151: lload 5
      // 153: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w -7583566032998964190
      // 15b: lload 5
      // 15d: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w -7581535933292972757
      // 165: lload 5
      // 167: pop2
      // 168: pop2
      // 169: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMaxY ()I
      // 16c: i2d
      // 16d: ldc2_w -7575754126281542250
      // 170: lload 5
      // 172: pop2
      // 173: pop2
      // 174: invokestatic java/lang/Math.min (DD)D
      // 177: dstore 8
      // 179: dload 8
      // 17b: dup2
      // 17c: ldc2_w -7589107068522197336
      // 17f: lload 5
      // 181: pop2
      // 182: pop2
      // 183: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 186: i2d
      // 187: dcmpl
      // 188: ifne 1f7
      // 18b: aload 0
      // 18c: ldc2_w -7582393765884014230
      // 18f: lload 5
      // 191: pop2
      // 192: pop2
      // 193: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 196: astore 2
      // 197: new net/minecraft/class_3965
      // 19a: dup
      // 19b: new net/minecraft/class_243
      // 19e: dup
      // 19f: aload 2
      // 1a0: ldc2_w -7584460543678627884
      // 1a3: lload 5
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: getfield net/minecraft/class_243.field_1352 D
      // 1aa: aload 2
      // 1ab: ldc2_w -7592917589188261895
      // 1ae: lload 5
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: getfield net/minecraft/class_243.field_1351 D
      // 1b5: ldc2_w -7589107068522197336
      // 1b8: lload 5
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 1bf: i2d
      // 1c0: ldc2_w 0.9
      // 1c3: dadd
      // 1c4: aload 2
      // 1c5: ldc2_w -7590208861485711201
      // 1c8: lload 5
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getfield net/minecraft/class_243.field_1350 D
      // 1cf: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1d2: aload 0
      // 1d3: ldc2_w -7579134225316298429
      // 1d6: lload 5
      // 1d8: pop2
      // 1d9: pop2
      // 1da: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 1dd: aload 0
      // 1de: ldc2_w -7583055342015402389
      // 1e1: lload 5
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 1e8: aload 0
      // 1e9: ldc2_w -7573462773419144566
      // 1ec: lload 5
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: invokevirtual net/minecraft/class_3965.method_17781 ()Z
      // 1f3: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 1f6: areturn
      // 1f7: aload 0
      // 1f8: areturn
   }

   private Map<class_2338, class_3965> ɮ(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 24940445476999
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 1752163645338419058
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 014: new java/util/LinkedHashMap
      // 017: dup
      // 018: invokespecial java/util/LinkedHashMap.<init> ()V
      // 01b: astore 5
      // 01d: astore 4
      // 01f: ldc2_w 1758412616760890588
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 028: ldc2_w 1746429048737777355
      // 02b: lload 2
      // 02c: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w 1756986655505574873
      // 034: lload 2
      // 035: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: iload 1
      // 03b: ldc2_w 1740595499582818293
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 044: ldc2_w 1754626168509804870
      // 047: lload 2
      // 048: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 1757287950356405159
      // 050: lload 2
      // 051: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: dup
      // 057: astore 0
      // 058: aload 4
      // 05a: ifnull 084
      // 05d: instanceof net/minecraft/class_1747
      // 060: ifeq 08c
      // 063: goto 073
      // 066: ldc2_w 1754547816182732308
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast java/lang/MatchException
      // 06f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 072: athrow
      // 073: aload 0
      // 074: goto 084
      // 077: ldc2_w 1754547816182732308
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/MatchException
      // 080: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 083: athrow
      // 084: checkcast net/minecraft/class_1747
      // 087: dup
      // 088: astore 1
      // 089: goto 08f
      // 08c: aload 5
      // 08e: areturn
      // 08f: ldc2_w 1738471494556145532
      // 092: lload 2
      // 093: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: dup
      // 099: astore 0
      // 09a: ldc2_w 1742368814238821485
      // 09d: lload 2
      // 09e: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: dup
      // 0a4: astore 1
      // 0a5: dup
      // 0a6: ldc2_w 1758412616760890588
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0af: ldc2_w 1744459539083679951
      // 0b2: lload 2
      // 0b3: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 1741503800471409277
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 0c1: ldc2_w 1741366842254244623
      // 0c4: lload 2
      // 0c5: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: astore 0
      // 0cb: ldc2_w 1758412616760890588
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d4: ldc2_w 1744459539083679951
      // 0d7: lload 2
      // 0d8: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w 1741503800471409277
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 0e6: ldc2_w 1740952815526346052
      // 0e9: lload 2
      // 0ea: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ifeq 103
      // 0f2: dconst_1
      // 0f3: goto 119
      // 0f6: ldc2_w 1754547816182732308
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast java/lang/MatchException
      // 0ff: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 102: athrow
      // 103: aload 0
      // 104: ldc2_w 1744894983075900949
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: getstatic net/minecraft/class_2350$class_2351.field_11052 Lnet/minecraft/class_2350$class_2351;
      // 10d: ldc2_w 1743219814146648339
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: checkcast net/minecraft/class_2350$class_2351
      // 116: invokevirtual net/minecraft/class_265.method_1105 (Lnet/minecraft/class_2350$class_2351;)D
      // 119: dstore 8
      // 11b: ldc2_w 1758412616760890588
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 124: ldc2_w 1746429048737777355
      // 127: lload 2
      // 128: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w 1749539158426282660
      // 130: lload 2
      // 131: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 1751521455154461613
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMaxY ()I
      // 13f: i2d
      // 140: ldc2_w 1755240045768047376
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokestatic java/lang/Math.min (DD)D
      // 149: dstore 10
      // 14b: ldc2_w 1745112357373374694
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 154: astore 7
      // 156: aload 6
      // 158: aload 4
      // 15a: ifnull 22f
      // 15d: ldc2_w 1753031046590802372
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: getfield org/rusherhack/client/impl/Module_7488B7.ɇ D
      // 166: ldc2_w 1747968500560598018
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 16f: i2d
      // 170: dcmpg
      // 171: iflt 22d
      // 174: goto 184
      // 177: ldc2_w 1754547816182732308
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast java/lang/MatchException
      // 180: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 183: athrow
      // 184: ldc2_w 1758412616760890588
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18d: ldc2_w 1746429048737777355
      // 190: lload 2
      // 191: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w 1750692016931817292
      // 199: lload 2
      // 19a: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 4
      // 1a1: ifnull 1e2
      // 1a4: goto 1b4
      // 1a7: ldc2_w 1754547816182732308
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast java/lang/MatchException
      // 1b0: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b3: athrow
      // 1b4: ifne 22d
      // 1b7: goto 1c7
      // 1ba: ldc2_w 1754547816182732308
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast java/lang/MatchException
      // 1c3: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c6: athrow
      // 1c7: aload 7
      // 1c9: ldc2_w 1739983529452443707
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 1d2: goto 1e2
      // 1d5: ldc2_w 1754547816182732308
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast java/lang/MatchException
      // 1de: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e1: athrow
      // 1e2: aload 4
      // 1e4: ifnull 26f
      // 1e7: ifeq 23a
      // 1ea: goto 1fa
      // 1ed: ldc2_w 1754547816182732308
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast java/lang/MatchException
      // 1f6: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f9: athrow
      // 1fa: aload 7
      // 1fc: ldc2_w 1751309096858565277
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 205: aload 4
      // 207: ifnull 26f
      // 20a: goto 21a
      // 20d: ldc2_w 1754547816182732308
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: checkcast java/lang/MatchException
      // 216: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 219: athrow
      // 21a: ifne 23a
      // 21d: goto 22d
      // 220: ldc2_w 1754547816182732308
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: checkcast java/lang/MatchException
      // 229: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 22c: athrow
      // 22d: aload 6
      // 22f: dload 10
      // 231: ldc2_w 1753031046590802372
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: putfield org/rusherhack/client/impl/Module_7488B7.ɇ D
      // 23a: aload 6
      // 23c: aload 4
      // 23e: ifnull 274
      // 241: ldc2_w 1753365421402413131
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: getfield org/rusherhack/client/impl/Module_7488B7.Ԃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 24a: ldc2_w 1744436650619816612
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 253: checkcast java/lang/Boolean
      // 256: ldc2_w 1740167697592645390
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 25f: goto 26f
      // 262: ldc2_w 1754547816182732308
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: checkcast java/lang/MatchException
      // 26b: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 26e: athrow
      // 26f: ifeq 280
      // 272: aload 6
      // 274: ldc2_w 1753031046590802372
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: getfield org/rusherhack/client/impl/Module_7488B7.ɇ D
      // 27d: goto 282
      // 280: dload 10
      // 282: dstore 12
      // 284: dload 12
      // 286: dload 8
      // 288: dsub
      // 289: ldc2_w 1740726002001543214
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 292: istore 8
      // 294: ldc2_w 1758412616760890588
      // 297: lload 2
      // 298: pop2
      // 299: pop2
      // 29a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29d: ldc2_w 1746429048737777355
      // 2a0: lload 2
      // 2a1: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w 1753522779213891006
      // 2a9: lload 2
      // 2aa: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: dup
      // 2b0: astore 9
      // 2b2: ldc2_w 1745368154643837266
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: getfield net/minecraft/class_243.field_1352 D
      // 2bb: ldc2_w 1755813711710054035
      // 2be: lload 2
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: invokestatic java/lang/Math.abs (D)D
      // 2c4: ldc2_w 0.01
      // 2c7: dcmpl
      // 2c8: aload 4
      // 2ca: ifnull 334
      // 2cd: ifgt 320
      // 2d0: goto 2e0
      // 2d3: ldc2_w 1754547816182732308
      // 2d6: lload 2
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: checkcast java/lang/MatchException
      // 2dc: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2df: athrow
      // 2e0: aload 9
      // 2e2: ldc2_w 1741898024929316377
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: getfield net/minecraft/class_243.field_1350 D
      // 2eb: ldc2_w 1755813711710054035
      // 2ee: lload 2
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: invokestatic java/lang/Math.abs (D)D
      // 2f4: ldc2_w 0.01
      // 2f7: dcmpl
      // 2f8: aload 4
      // 2fa: ifnull 338
      // 2fd: goto 30d
      // 300: ldc2_w 1754547816182732308
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: checkcast java/lang/MatchException
      // 309: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30c: athrow
      // 30d: ifle 337
      // 310: goto 320
      // 313: ldc2_w 1754547816182732308
      // 316: lload 2
      // 317: pop2
      // 318: pop2
      // 319: checkcast java/lang/MatchException
      // 31c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31f: athrow
      // 320: bipush 1
      // 321: dup
      // 322: dup
      // 323: pop2
      // 324: goto 334
      // 327: ldc2_w 1754547816182732308
      // 32a: lload 2
      // 32b: pop2
      // 32c: pop2
      // 32d: checkcast java/lang/MatchException
      // 330: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 333: athrow
      // 334: goto 33b
      // 337: bipush 0
      // 338: bipush 1
      // 339: dup
      // 33a: pop2
      // 33b: istore 10
      // 33d: bipush 5
      // 33e: bipush 3
      // 33f: ishr
      // 340: bipush 1
      // 341: dup
      // 342: pop2
      // 343: dup
      // 344: istore 14
      // 346: iload 10
      // 348: ifeq 397
      // 34b: aload 6
      // 34d: ldc2_w 1744175910085054027
      // 350: lload 2
      // 351: pop2
      // 352: pop2
      // 353: getfield org/rusherhack/client/impl/Module_7488B7.ˁ Lorg/rusherhack/core/setting/NumberSetting;
      // 356: ldc2_w 1744436650619816612
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 35f: checkcast java/lang/Integer
      // 362: ldc2_w 1748071319043541236
      // 365: lload 2
      // 366: pop2
      // 367: pop2
      // 368: invokevirtual java/lang/Integer.intValue ()I
      // 36b: bipush 4
      // 36c: bipush 5
      // 36d: ixor
      // 36e: dup
      // 36f: dup
      // 370: pop2
      // 371: iadd
      // 372: aload 4
      // 374: ifnull 398
      // 377: goto 387
      // 37a: ldc2_w 1754547816182732308
      // 37d: lload 2
      // 37e: pop2
      // 37f: pop2
      // 380: checkcast java/lang/MatchException
      // 383: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 386: athrow
      // 387: goto 39b
      // 38a: ldc2_w 1754547816182732308
      // 38d: lload 2
      // 38e: pop2
      // 38f: pop2
      // 390: checkcast java/lang/MatchException
      // 393: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 396: athrow
      // 397: bipush 1
      // 398: dup
      // 399: dup
      // 39a: pop2
      // 39b: if_icmpge 6d3
      // 39e: ldc2_w 1758412616760890588
      // 3a1: lload 2
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a7: ldc2_w 1746429048737777355
      // 3aa: lload 2
      // 3ab: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: iload 14
      // 3b2: ldc2_w 1747426848864250734
      // 3b5: lload 2
      // 3b6: invokedynamic c (Ljava/lang/Object;IJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: astore 11
      // 3bd: new net/minecraft/class_2338
      // 3c0: dup
      // 3c1: aload 11
      // 3c3: ldc2_w 1745368154643837266
      // 3c6: lload 2
      // 3c7: pop2
      // 3c8: pop2
      // 3c9: getfield net/minecraft/class_243.field_1352 D
      // 3cc: ldc2_w 1740726002001543214
      // 3cf: lload 2
      // 3d0: pop2
      // 3d1: pop2
      // 3d2: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 3d5: iload 8
      // 3d7: aload 11
      // 3d9: ldc2_w 1741898024929316377
      // 3dc: lload 2
      // 3dd: pop2
      // 3de: pop2
      // 3df: getfield net/minecraft/class_243.field_1350 D
      // 3e2: ldc2_w 1740726002001543214
      // 3e5: lload 2
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 3eb: invokespecial net/minecraft/class_2338.<init> (III)V
      // 3ee: dup
      // 3ef: astore 12
      // 3f1: ldc2_w 1745241342920788919
      // 3f4: lload 2
      // 3f5: pop2
      // 3f6: pop2
      // 3f7: checkcast net/minecraft/class_2338
      // 3fa: invokestatic org/rusherhack/client/api/utils/WorldUtils.isReplaceble (Lnet/minecraft/class_2338;)Z
      // 3fd: aload 4
      // 3ff: ifnull 43e
      // 402: ifne 42a
      // 405: goto 415
      // 408: ldc2_w 1754547816182732308
      // 40b: lload 2
      // 40c: pop2
      // 40d: pop2
      // 40e: checkcast java/lang/MatchException
      // 411: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 414: athrow
      // 415: aload 4
      // 417: ifnonnull 6cb
      // 41a: goto 42a
      // 41d: ldc2_w 1754547816182732308
      // 420: lload 2
      // 421: pop2
      // 422: pop2
      // 423: checkcast java/lang/MatchException
      // 426: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 429: athrow
      // 42a: bipush 0
      // 42b: bipush 1
      // 42c: dup
      // 42d: pop2
      // 42e: goto 43e
      // 431: ldc2_w 1754547816182732308
      // 434: lload 2
      // 435: pop2
      // 436: pop2
      // 437: checkcast java/lang/MatchException
      // 43a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 43d: athrow
      // 43e: istore 13
      // 440: aconst_null
      // 441: astore 15
      // 443: aconst_null
      // 444: astore 16
      // 446: ldc2_w 1740649141096509842
      // 449: lload 2
      // 44a: pop2
      // 44b: pop2
      // 44c: invokestatic net/minecraft/class_2350.values ()[Lnet/minecraft/class_2350;
      // 44f: dup
      // 450: astore 17
      // 452: arraylength
      // 453: istore 18
      // 455: bipush 3
      // 456: bipush 3
      // 457: ixor
      // 458: bipush 1
      // 459: dup
      // 45a: pop2
      // 45b: dup
      // 45c: istore 19
      // 45e: iload 18
      // 460: if_icmpge 5ee
      // 463: aload 17
      // 465: iload 19
      // 467: aaload
      // 468: dup
      // 469: astore 20
      // 46b: aload 4
      // 46d: ifnull 730
      // 470: ldc2_w 1747675609775583870
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 479: if_acmpne 4a1
      // 47c: goto 48c
      // 47f: ldc2_w 1754547816182732308
      // 482: lload 2
      // 483: pop2
      // 484: pop2
      // 485: checkcast java/lang/MatchException
      // 488: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 48b: athrow
      // 48c: aload 4
      // 48e: ifnonnull 5e6
      // 491: goto 4a1
      // 494: ldc2_w 1754547816182732308
      // 497: lload 2
      // 498: pop2
      // 499: pop2
      // 49a: checkcast java/lang/MatchException
      // 49d: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4a0: athrow
      // 4a1: aload 12
      // 4a3: aload 20
      // 4a5: ldc2_w 1751923422726444298
      // 4a8: lload 2
      // 4a9: pop2
      // 4aa: pop2
      // 4ab: checkcast net/minecraft/class_2350
      // 4ae: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 4b1: dup
      // 4b2: astore 21
      // 4b4: ldc2_w 1745241342920788919
      // 4b7: lload 2
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: checkcast net/minecraft/class_2338
      // 4bd: invokestatic org/rusherhack/client/api/utils/WorldUtils.isReplaceble (Lnet/minecraft/class_2338;)Z
      // 4c0: aload 4
      // 4c2: ifnull 4e1
      // 4c5: ifne 4e4
      // 4c8: goto 4d8
      // 4cb: ldc2_w 1754547816182732308
      // 4ce: lload 2
      // 4cf: pop2
      // 4d0: pop2
      // 4d1: checkcast java/lang/MatchException
      // 4d4: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d7: athrow
      // 4d8: bipush 2
      // 4d9: bipush 3
      // 4da: ixor
      // 4db: dup
      // 4dc: dup
      // 4dd: pop2
      // 4de: dup
      // 4df: istore 13
      // 4e1: goto 5f0
      // 4e4: ldc2_w 1740649141096509842
      // 4e7: lload 2
      // 4e8: pop2
      // 4e9: pop2
      // 4ea: invokestatic net/minecraft/class_2350.values ()[Lnet/minecraft/class_2350;
      // 4ed: dup
      // 4ee: astore 22
      // 4f0: arraylength
      // 4f1: istore 23
      // 4f3: bipush 3
      // 4f4: bipush 4
      // 4f5: iand
      // 4f6: bipush 1
      // 4f7: dup
      // 4f8: pop2
      // 4f9: dup
      // 4fa: istore 24
      // 4fc: iload 23
      // 4fe: if_icmpge 5e6
      // 501: aload 22
      // 503: iload 24
      // 505: aaload
      // 506: dup
      // 507: astore 25
      // 509: ldc2_w 1755202113216372643
      // 50c: lload 2
      // 50d: pop2
      // 50e: pop2
      // 50f: invokevirtual net/minecraft/class_2350.method_10166 ()Lnet/minecraft/class_2350$class_2351;
      // 512: aload 4
      // 514: ifnull 730
      // 517: ldc2_w 1744894983075900949
      // 51a: lload 2
      // 51b: pop2
      // 51c: pop2
      // 51d: getstatic net/minecraft/class_2350$class_2351.field_11052 Lnet/minecraft/class_2350$class_2351;
      // 520: if_acmpne 548
      // 523: goto 533
      // 526: ldc2_w 1754547816182732308
      // 529: lload 2
      // 52a: pop2
      // 52b: pop2
      // 52c: checkcast java/lang/MatchException
      // 52f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 532: athrow
      // 533: aload 4
      // 535: ifnonnull 5ce
      // 538: goto 548
      // 53b: ldc2_w 1754547816182732308
      // 53e: lload 2
      // 53f: pop2
      // 540: pop2
      // 541: checkcast java/lang/MatchException
      // 544: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 547: athrow
      // 548: aload 21
      // 54a: aload 25
      // 54c: ldc2_w 1751923422726444298
      // 54f: lload 2
      // 550: pop2
      // 551: pop2
      // 552: checkcast net/minecraft/class_2350
      // 555: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 558: ldc2_w 1745241342920788919
      // 55b: lload 2
      // 55c: pop2
      // 55d: pop2
      // 55e: checkcast net/minecraft/class_2338
      // 561: invokestatic org/rusherhack/client/api/utils/WorldUtils.isReplaceble (Lnet/minecraft/class_2338;)Z
      // 564: aload 4
      // 566: ifnull 5e3
      // 569: goto 579
      // 56c: ldc2_w 1754547816182732308
      // 56f: lload 2
      // 570: pop2
      // 571: pop2
      // 572: checkcast java/lang/MatchException
      // 575: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 578: athrow
      // 579: ifne 5ce
      // 57c: goto 58c
      // 57f: ldc2_w 1754547816182732308
      // 582: lload 2
      // 583: pop2
      // 584: pop2
      // 585: checkcast java/lang/MatchException
      // 588: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 58b: athrow
      // 58c: aload 21
      // 58e: astore 15
      // 590: aload 20
      // 592: astore 16
      // 594: aload 4
      // 596: ifnull 5e1
      // 599: aload 25
      // 59b: aload 6
      // 59d: ldc2_w 1743112588195839463
      // 5a0: lload 2
      // 5a1: pop2
      // 5a2: pop2
      // 5a3: getfield org/rusherhack/client/impl/Module_7488B7.Ҁ Lnet/minecraft/class_2350;
      // 5a6: if_acmpeq 5ce
      // 5a9: goto 5b9
      // 5ac: ldc2_w 1754547816182732308
      // 5af: lload 2
      // 5b0: pop2
      // 5b1: pop2
      // 5b2: checkcast java/lang/MatchException
      // 5b5: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5b8: athrow
      // 5b9: aload 4
      // 5bb: ifnonnull 5e6
      // 5be: goto 5ce
      // 5c1: ldc2_w 1754547816182732308
      // 5c4: lload 2
      // 5c5: pop2
      // 5c6: pop2
      // 5c7: checkcast java/lang/MatchException
      // 5ca: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5cd: athrow
      // 5ce: iinc 24 1
      // 5d1: goto 5e1
      // 5d4: ldc2_w 1754547816182732308
      // 5d7: lload 2
      // 5d8: pop2
      // 5d9: pop2
      // 5da: checkcast java/lang/MatchException
      // 5dd: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5e0: athrow
      // 5e1: iload 24
      // 5e3: goto 4fc
      // 5e6: iinc 19 1
      // 5e9: iload 19
      // 5eb: goto 45e
      // 5ee: iload 13
      // 5f0: ifeq 620
      // 5f3: aload 5
      // 5f5: dup
      // 5f6: aload 6
      // 5f8: aload 12
      // 5fa: dup_x1
      // 5fb: aload 1
      // 5fc: aload 0
      // 5fd: ldc2_w 1756256308363060576
      // 600: lload 2
      // 601: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 606: ldc2_w 1742847746439176530
      // 609: lload 2
      // 60a: pop2
      // 60b: pop2
      // 60c: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 60f: pop
      // 610: goto 6d5
      // 613: ldc2_w 1754547816182732308
      // 616: lload 2
      // 617: pop2
      // 618: pop2
      // 619: checkcast java/lang/MatchException
      // 61c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 61f: athrow
      // 620: aload 15
      // 622: aload 4
      // 624: ifnull 665
      // 627: ifnull 6d3
      // 62a: goto 63a
      // 62d: ldc2_w 1754547816182732308
      // 630: lload 2
      // 631: pop2
      // 632: pop2
      // 633: checkcast java/lang/MatchException
      // 636: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 639: athrow
      // 63a: aload 5
      // 63c: aload 6
      // 63e: aload 15
      // 640: dup_x1
      // 641: aload 1
      // 642: aload 0
      // 643: ldc2_w 1756256308363060576
      // 646: lload 2
      // 647: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64c: ldc2_w 1742847746439176530
      // 64f: lload 2
      // 650: pop2
      // 651: pop2
      // 652: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 655: goto 665
      // 658: ldc2_w 1754547816182732308
      // 65b: lload 2
      // 65c: pop2
      // 65d: pop2
      // 65e: checkcast java/lang/MatchException
      // 661: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 664: athrow
      // 665: aload 15
      // 667: aload 16
      // 669: ldc2_w 1750987060557555459
      // 66c: lload 2
      // 66d: pop2
      // 66e: pop2
      // 66f: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 672: ldc2_w 1747485777208960189
      // 675: lload 2
      // 676: pop2
      // 677: pop2
      // 678: astore 27
      // 67a: astore 26
      // 67c: aload 26
      // 67e: checkcast net/minecraft/class_2338
      // 681: aload 27
      // 683: checkcast net/minecraft/class_2350
      // 686: invokestatic org/rusherhack/client/C_A5B9D1.ҿ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lnet/minecraft/class_243;
      // 689: astore 17
      // 68b: new net/minecraft/class_3965
      // 68e: dup
      // 68f: aload 17
      // 691: aload 16
      // 693: ldc2_w 1750987060557555459
      // 696: lload 2
      // 697: pop2
      // 698: pop2
      // 699: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 69c: aload 15
      // 69e: bipush 3
      // 69f: bipush 3
      // 6a0: ixor
      // 6a1: bipush 1
      // 6a2: dup
      // 6a3: pop2
      // 6a4: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 6a7: astore 18
      // 6a9: aload 5
      // 6ab: dup_x1
      // 6ac: aload 6
      // 6ae: aload 18
      // 6b0: aload 12
      // 6b2: dup_x2
      // 6b3: aload 1
      // 6b4: aload 0
      // 6b5: ldc2_w 1747129674276628896
      // 6b8: lload 2
      // 6b9: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6be: ldc2_w 1742847746439176530
      // 6c1: lload 2
      // 6c2: pop2
      // 6c3: pop2
      // 6c4: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 6c7: pop2
      // 6c8: goto 6d5
      // 6cb: iinc 14 1
      // 6ce: iload 14
      // 6d0: goto 346
      // 6d3: aload 5
      // 6d5: ldc2_w 1749098222905174837
      // 6d8: lload 2
      // 6d9: pop2
      // 6da: pop2
      // 6db: invokevirtual java/util/HashMap.isEmpty ()Z
      // 6de: aload 4
      // 6e0: ifnull 73c
      // 6e3: ifeq 71c
      // 6e6: goto 6f6
      // 6e9: ldc2_w 1754547816182732308
      // 6ec: lload 2
      // 6ed: pop2
      // 6ee: pop2
      // 6ef: checkcast java/lang/MatchException
      // 6f2: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6f5: athrow
      // 6f6: aload 5
      // 6f8: ldc2_w 1741503800471409277
      // 6fb: lload 2
      // 6fc: pop2
      // 6fd: pop2
      // 6fe: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 701: aconst_null
      // 702: ldc2_w 1742847746439176530
      // 705: lload 2
      // 706: pop2
      // 707: pop2
      // 708: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 70b: pop
      // 70c: goto 71c
      // 70f: ldc2_w 1754547816182732308
      // 712: lload 2
      // 713: pop2
      // 714: pop2
      // 715: checkcast java/lang/MatchException
      // 718: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71b: athrow
      // 71c: aload 6
      // 71e: ldc2_w 1743851221711274508
      // 721: lload 2
      // 722: pop2
      // 723: pop2
      // 724: getfield org/rusherhack/client/impl/Module_7488B7.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 727: ldc2_w 1744436650619816612
      // 72a: lload 2
      // 72b: pop2
      // 72c: pop2
      // 72d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 730: checkcast java/lang/Boolean
      // 733: ldc2_w 1740167697592645390
      // 736: lload 2
      // 737: pop2
      // 738: pop2
      // 739: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 73c: aload 4
      // 73e: ifnull 784
      // 741: ifeq 7ba
      // 744: goto 754
      // 747: ldc2_w 1754547816182732308
      // 74a: lload 2
      // 74b: pop2
      // 74c: pop2
      // 74d: checkcast java/lang/MatchException
      // 750: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 753: athrow
      // 754: aload 6
      // 756: ldc2_w 1755474008536983646
      // 759: lload 2
      // 75a: pop2
      // 75b: pop2
      // 75c: getfield org/rusherhack/client/impl/Module_7488B7.ϵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 75f: ldc2_w 1744436650619816612
      // 762: lload 2
      // 763: pop2
      // 764: pop2
      // 765: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 768: checkcast java/lang/Boolean
      // 76b: ldc2_w 1740167697592645390
      // 76e: lload 2
      // 76f: pop2
      // 770: pop2
      // 771: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 774: goto 784
      // 777: ldc2_w 1754547816182732308
      // 77a: lload 2
      // 77b: pop2
      // 77c: pop2
      // 77d: checkcast java/lang/MatchException
      // 780: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 783: athrow
      // 784: aload 4
      // 786: ifnull 7b7
      // 789: ifeq 7ca
      // 78c: goto 79c
      // 78f: ldc2_w 1754547816182732308
      // 792: lload 2
      // 793: pop2
      // 794: pop2
      // 795: checkcast java/lang/MatchException
      // 798: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 79b: athrow
      // 79c: aload 7
      // 79e: ldc2_w 1751309096858565277
      // 7a1: lload 2
      // 7a2: pop2
      // 7a3: pop2
      // 7a4: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 7a7: goto 7b7
      // 7aa: ldc2_w 1754547816182732308
      // 7ad: lload 2
      // 7ae: pop2
      // 7af: pop2
      // 7b0: checkcast java/lang/MatchException
      // 7b3: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7b6: athrow
      // 7b7: ifne 7ca
      // 7ba: aload 5
      // 7bc: areturn
      // 7bd: ldc2_w 1754547816182732308
      // 7c0: lload 2
      // 7c1: pop2
      // 7c2: pop2
      // 7c3: checkcast java/lang/MatchException
      // 7c6: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7c9: athrow
      // 7ca: new java/util/TreeMap
      // 7cd: dup
      // 7ce: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, org/rusherhack/client/C_B160FD.T (Lnet/minecraft/class_2382;)F, (Lnet/minecraft/class_2338;)D ]
      // 7d3: ldc2_w 1740468524423088878
      // 7d6: lload 2
      // 7d7: pop2
      // 7d8: pop2
      // 7d9: checkcast java/util/function/ToDoubleFunction
      // 7dc: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 7df: invokespecial java/util/TreeMap.<init> (Ljava/util/Comparator;)V
      // 7e2: astore 14
      // 7e4: aload 6
      // 7e6: ldc2_w 1746963767858949037
      // 7e9: lload 2
      // 7ea: pop2
      // 7eb: pop2
      // 7ec: getfield org/rusherhack/client/impl/Module_7488B7.Ї Lorg/rusherhack/core/setting/BooleanSetting;
      // 7ef: ldc2_w 1744436650619816612
      // 7f2: lload 2
      // 7f3: pop2
      // 7f4: pop2
      // 7f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7f8: checkcast java/lang/Boolean
      // 7fb: ldc2_w 1740167697592645390
      // 7fe: lload 2
      // 7ff: pop2
      // 800: pop2
      // 801: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 804: aload 4
      // 806: ifnull 832
      // 809: ifeq 9a8
      // 80c: goto 81c
      // 80f: ldc2_w 1754547816182732308
      // 812: lload 2
      // 813: pop2
      // 814: pop2
      // 815: checkcast java/lang/MatchException
      // 818: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 81b: athrow
      // 81c: bipush 4
      // 81d: bipush 5
      // 81e: ixor
      // 81f: dup
      // 820: dup
      // 821: pop2
      // 822: goto 832
      // 825: ldc2_w 1754547816182732308
      // 828: lload 2
      // 829: pop2
      // 82a: pop2
      // 82b: checkcast java/lang/MatchException
      // 82e: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 831: athrow
      // 832: dup
      // 833: istore 11
      // 835: aload 6
      // 837: ldc2_w 1756065462656747462
      // 83a: lload 2
      // 83b: pop2
      // 83c: pop2
      // 83d: getfield org/rusherhack/client/impl/Module_7488B7.ǻ Lorg/rusherhack/core/setting/NumberSetting;
      // 840: ldc2_w 1744436650619816612
      // 843: lload 2
      // 844: pop2
      // 845: pop2
      // 846: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 849: checkcast java/lang/Integer
      // 84c: ldc2_w 1748071319043541236
      // 84f: lload 2
      // 850: pop2
      // 851: pop2
      // 852: invokevirtual java/lang/Integer.intValue ()I
      // 855: bipush 2
      // 856: bipush 3
      // 857: ixor
      // 858: dup
      // 859: dup
      // 85a: pop2
      // 85b: iadd
      // 85c: if_icmpge a6d
      // 85f: new net/minecraft/class_2338
      // 862: dup
      // 863: ldc2_w 1758412616760890588
      // 866: lload 2
      // 867: pop2
      // 868: pop2
      // 869: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 86c: ldc2_w 1746429048737777355
      // 86f: lload 2
      // 870: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 875: ldc2_w 1749938563326502364
      // 878: lload 2
      // 879: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: ldc2_w 1749668541342987948
      // 881: lload 2
      // 882: pop2
      // 883: pop2
      // 884: getstatic org/rusherhack/client/impl/C_A1BB3F.ΐ [I
      // 887: ldc2_w 1758412616760890588
      // 88a: lload 2
      // 88b: pop2
      // 88c: pop2
      // 88d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 890: ldc2_w 1746429048737777355
      // 893: lload 2
      // 894: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 899: ldc2_w 1738625880227736362
      // 89c: lload 2
      // 89d: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a2: ldc2_w 1753593937850118150
      // 8a5: lload 2
      // 8a6: pop2
      // 8a7: pop2
      // 8a8: invokevirtual java/lang/Enum.ordinal ()I
      // 8ab: iaload
      // 8ac: lookupswitch 77 2 1 41 2 72
      // 8c8: ldc2_w 1754547816182732308
      // 8cb: lload 2
      // 8cc: pop2
      // 8cd: pop2
      // 8ce: checkcast java/lang/MatchException
      // 8d1: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8d4: athrow
      // 8d5: iload 11
      // 8d7: goto 8e7
      // 8da: ldc2_w 1754547816182732308
      // 8dd: lload 2
      // 8de: pop2
      // 8df: pop2
      // 8e0: checkcast java/lang/MatchException
      // 8e3: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8e6: athrow
      // 8e7: bipush 0
      // 8e8: ifne 8f1
      // 8eb: ineg
      // 8ec: aload 4
      // 8ee: ifnonnull 8fd
      // 8f1: goto 8e7
      // 8f4: iload 11
      // 8f6: goto 8fd
      // 8f9: bipush 0
      // 8fa: bipush 1
      // 8fb: dup
      // 8fc: pop2
      // 8fd: iadd
      // 8fe: iload 8
      // 900: ldc2_w 1758412616760890588
      // 903: lload 2
      // 904: pop2
      // 905: pop2
      // 906: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 909: ldc2_w 1746429048737777355
      // 90c: lload 2
      // 90d: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 912: ldc2_w 1744052045133909340
      // 915: lload 2
      // 916: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91b: ldc2_w 1749668541342987948
      // 91e: lload 2
      // 91f: pop2
      // 920: pop2
      // 921: getstatic org/rusherhack/client/impl/C_A1BB3F.ΐ [I
      // 924: ldc2_w 1758412616760890588
      // 927: lload 2
      // 928: pop2
      // 929: pop2
      // 92a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 92d: ldc2_w 1746429048737777355
      // 930: lload 2
      // 931: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 936: ldc2_w 1738625880227736362
      // 939: lload 2
      // 93a: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93f: ldc2_w 1753593937850118150
      // 942: lload 2
      // 943: pop2
      // 944: pop2
      // 945: invokevirtual java/lang/Enum.ordinal ()I
      // 948: iaload
      // 949: lookupswitch 47 2 3 27 4 42
      // 964: iload 11
      // 966: bipush 0
      // 967: ifne 970
      // 96a: ineg
      // 96b: aload 4
      // 96d: ifnonnull 97c
      // 970: goto 966
      // 973: iload 11
      // 975: goto 97c
      // 978: bipush 0
      // 979: bipush 1
      // 97a: dup
      // 97b: pop2
      // 97c: iadd
      // 97d: invokespecial net/minecraft/class_2338.<init> (III)V
      // 980: astore 12
      // 982: aload 14
      // 984: aload 6
      // 986: aload 12
      // 988: dup_x1
      // 989: aload 1
      // 98a: iinc 11 1
      // 98d: aload 0
      // 98e: ldc2_w 1756256308363060576
      // 991: lload 2
      // 992: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 997: ldc2_w 1753842006882998888
      // 99a: lload 2
      // 99b: pop2
      // 99c: pop2
      // 99d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 9a2: pop
      // 9a3: iload 11
      // 9a5: goto 835
      // 9a8: new net/minecraft/class_2338
      // 9ab: dup
      // 9ac: ldc2_w 1758412616760890588
      // 9af: lload 2
      // 9b0: pop2
      // 9b1: pop2
      // 9b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 9b5: ldc2_w 1746429048737777355
      // 9b8: lload 2
      // 9b9: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9be: ldc2_w 1749938563326502364
      // 9c1: lload 2
      // 9c2: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c7: iload 8
      // 9c9: ldc2_w 1758412616760890588
      // 9cc: lload 2
      // 9cd: pop2
      // 9ce: pop2
      // 9cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 9d2: ldc2_w 1746429048737777355
      // 9d5: lload 2
      // 9d6: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9db: ldc2_w 1744052045133909340
      // 9de: lload 2
      // 9df: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e4: invokespecial net/minecraft/class_2338.<init> (III)V
      // 9e7: aload 6
      // 9e9: ldc2_w 1756065462656747462
      // 9ec: lload 2
      // 9ed: pop2
      // 9ee: pop2
      // 9ef: getfield org/rusherhack/client/impl/Module_7488B7.ǻ Lorg/rusherhack/core/setting/NumberSetting;
      // 9f2: ldc2_w 1744436650619816612
      // 9f5: lload 2
      // 9f6: pop2
      // 9f7: pop2
      // 9f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9fb: checkcast java/lang/Integer
      // 9fe: ldc2_w 1748071319043541236
      // a01: lload 2
      // a02: pop2
      // a03: pop2
      // a04: invokevirtual java/lang/Integer.intValue ()I
      // a07: i2f
      // a08: ldc2_w 1756423822250254092
      // a0b: lload 2
      // a0c: pop2
      // a0d: pop2
      // a0e: fstore 29
      // a10: astore 28
      // a12: aload 28
      // a14: checkcast net/minecraft/class_2382
      // a17: fload 29
      // a19: invokestatic org/rusherhack/client/api/utils/WorldUtils.getCircle (Lnet/minecraft/class_2382;F)Ljava/util/List;
      // a1c: ldc2_w 1754648434286835106
      // a1f: lload 2
      // a20: pop2
      // a21: pop2
      // a22: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // a27: dup
      // a28: astore 11
      // a2a: ldc2_w 1742069450859796134
      // a2d: lload 2
      // a2e: pop2
      // a2f: pop2
      // a30: invokeinterface java/util/Iterator.hasNext ()Z 1
      // a35: ifeq a6d
      // a38: aload 11
      // a3a: ldc2_w 1742621710619581324
      // a3d: lload 2
      // a3e: pop2
      // a3f: pop2
      // a40: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // a45: checkcast net/minecraft/class_2338
      // a48: astore 12
      // a4a: aload 11
      // a4c: aload 14
      // a4e: aload 6
      // a50: aload 12
      // a52: dup_x1
      // a53: aload 1
      // a54: aload 0
      // a55: ldc2_w 1756256308363060576
      // a58: lload 2
      // a59: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5e: ldc2_w 1753842006882998888
      // a61: lload 2
      // a62: pop2
      // a63: pop2
      // a64: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // a69: pop
      // a6a: goto a2a
      // a6d: aload 5
      // a6f: dup
      // a70: aload 14
      // a72: ldc2_w 1744843147451608320
      // a75: lload 2
      // a76: pop2
      // a77: pop2
      // a78: checkcast java/util/Map
      // a7b: invokevirtual java/util/HashMap.putAll (Ljava/util/Map;)V
      // a7e: areturn
   }

   private class_3965 Ԗ(class_2338 param1, class_2680 param2, class_265 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 84757088774787
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -7326032550895256202
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 013: astore 6
      // 015: aload 0
      // 016: astore 7
      // 018: aload 1
      // 019: aload 3
      // 01a: aload 7
      // 01c: ldc2_w -7329697202435661800
      // 01f: lload 4
      // 021: pop2
      // 022: pop2
      // 023: getfield org/rusherhack/client/impl/Module_7488B7.ő Lorg/rusherhack/core/setting/BooleanSetting;
      // 026: ldc2_w -7336046735160883040
      // 029: lload 4
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 030: checkcast java/lang/Boolean
      // 033: ldc2_w -7340292391203375862
      // 036: lload 4
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03d: aload 6
      // 03f: ifnull 0c0
      // 042: ifeq 0bc
      // 045: goto 056
      // 048: ldc2_w -7323631131728948208
      // 04b: lload 4
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/lang/MatchException
      // 052: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 055: athrow
      // 056: aload 7
      // 058: ldc2_w -7332249870818403132
      // 05b: lload 4
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 062: ldc2_w -7336046735160883040
      // 065: lload 4
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06c: checkcast java/lang/Boolean
      // 06f: ldc2_w -7340292391203375862
      // 072: lload 4
      // 074: pop2
      // 075: pop2
      // 076: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 079: aload 6
      // 07b: ifnull 0c0
      // 07e: goto 08f
      // 081: ldc2_w -7323631131728948208
      // 084: lload 4
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/lang/MatchException
      // 08b: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08e: athrow
      // 08f: ifne 0bc
      // 092: goto 0a3
      // 095: ldc2_w -7323631131728948208
      // 098: lload 4
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast java/lang/MatchException
      // 09f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a2: athrow
      // 0a3: bipush 3
      // 0a4: bipush 1
      // 0a5: ishr
      // 0a6: dup
      // 0a7: dup
      // 0a8: pop2
      // 0a9: aload 7
      // 0ab: goto 0c2
      // 0ae: ldc2_w -7323631131728948208
      // 0b1: lload 4
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast java/lang/MatchException
      // 0b8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bb: athrow
      // 0bc: bipush 0
      // 0bd: bipush 1
      // 0be: dup
      // 0bf: pop2
      // 0c0: aload 7
      // 0c2: ldc2_w -7338427936064408586
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield org/rusherhack/client/impl/Module_7488B7.ѹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cc: ldc2_w -7336046735160883040
      // 0cf: lload 4
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d6: checkcast java/lang/Boolean
      // 0d9: ldc2_w -7340292391203375862
      // 0dc: lload 4
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e3: aload 6
      // 0e5: ifnull 161
      // 0e8: ifeq 160
      // 0eb: goto 0fc
      // 0ee: ldc2_w -7323631131728948208
      // 0f1: lload 4
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/MatchException
      // 0f8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fb: athrow
      // 0fc: aload 7
      // 0fe: ldc2_w -7332249870818403132
      // 101: lload 4
      // 103: pop2
      // 104: pop2
      // 105: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 108: ldc2_w -7336046735160883040
      // 10b: lload 4
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 112: checkcast java/lang/Boolean
      // 115: ldc2_w -7340292391203375862
      // 118: lload 4
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11f: aload 6
      // 121: ifnull 161
      // 124: goto 135
      // 127: ldc2_w -7323631131728948208
      // 12a: lload 4
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast java/lang/MatchException
      // 131: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 134: athrow
      // 135: ifne 160
      // 138: goto 149
      // 13b: ldc2_w -7323631131728948208
      // 13e: lload 4
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/MatchException
      // 145: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: bipush 5
      // 14a: bipush 2
      // 14b: ishr
      // 14c: dup
      // 14d: dup
      // 14e: pop2
      // 14f: goto 164
      // 152: ldc2_w -7323631131728948208
      // 155: lload 4
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/MatchException
      // 15c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15f: athrow
      // 160: bipush 0
      // 161: bipush 1
      // 162: dup
      // 163: pop2
      // 164: ldc2_w -7333400191438772899
      // 167: lload 4
      // 169: pop2
      // 16a: pop2
      // 16b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 16e: ldc2_w -7325926295831888885
      // 171: lload 4
      // 173: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: dup
      // 179: astore 0
      // 17a: aload 6
      // 17c: ifnull 1b3
      // 17f: ifnonnull 1a3
      // 182: goto 193
      // 185: ldc2_w -7323631131728948208
      // 188: lload 4
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast java/lang/MatchException
      // 18f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 192: athrow
      // 193: aconst_null
      // 194: areturn
      // 195: ldc2_w -7323631131728948208
      // 198: lload 4
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast java/lang/MatchException
      // 19f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a2: athrow
      // 1a3: aload 7
      // 1a5: aload 0
      // 1a6: aload 1
      // 1a7: aload 2
      // 1a8: aload 3
      // 1a9: ldc2_w -7333172364093232220
      // 1ac: lload 4
      // 1ae: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: areturn
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 113431765873663L;
      long var10005 = -4371311510343075545L;
      var10005 = -4385717895629090956L;
      this.Ù.clear();
      long var10004 = -4371761046844009882L;
      this.ɞ = null;
      long var10002 = -4382998636066344260L;
      this.ɇ = -999.0;
   }

   @Subscribe
   private void Ȥ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 03: ldc2_w 56024058140213
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2802026045355508160
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 6
      // 16: aload 1
      // 17: ldc2_w 2803755378105153808
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: aload 4
      // 24: ifnull 4e
      // 27: instanceof net/minecraft/class_2848
      // 2a: ifeq b1
      // 2d: goto 3d
      // 30: ldc2_w 2804409597462538406
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/MatchException
      // 39: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c: athrow
      // 3d: aload 0
      // 3e: goto 4e
      // 41: ldc2_w 2804409597462538406
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/MatchException
      // 4a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d: athrow
      // 4e: checkcast net/minecraft/class_2848
      // 51: astore 5
      // 53: aload 6
      // 55: ldc2_w 2783134998530972909
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: getfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 5e: aload 4
      // 60: ifnull a5
      // 63: ldc2_w 2781729276302347596
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: invokeinterface java/util/Map.isEmpty ()Z 1
      // 6e: ifne b1
      // 71: goto 81
      // 74: ldc2_w 2804409597462538406
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: checkcast java/lang/MatchException
      // 7d: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 80: athrow
      // 81: aload 6
      // 83: ldc2_w 2797141113016017525
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: getfield org/rusherhack/client/impl/Module_7488B7.ð Lorg/rusherhack/core/setting/EnumSetting;
      // 8c: ldc2_w 2776292968522118166
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 95: goto a5
      // 98: ldc2_w 2804409597462538406
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast java/lang/MatchException
      // a1: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a4: athrow
      // a5: ldc2_w 2801691515593532863
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: getstatic org/rusherhack/client/impl/Enum_740DAA.NCP Lorg/rusherhack/client/impl/Enum_740DAA;
      // ae: if_acmpeq bf
      // b1: return
      // b2: ldc2_w 2804409597462538406
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: checkcast java/lang/MatchException
      // bb: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // be: athrow
      // bf: aload 5
      // c1: ldc2_w 2775394022792781658
      // c4: lload 2
      // c5: pop2
      // c6: pop2
      // c7: invokevirtual net/minecraft/class_2848.method_12365 ()Lnet/minecraft/class_2848$class_2849;
      // ca: ldc2_w 2805108708713802987
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: getstatic net/minecraft/class_2848$class_2849.field_12981 Lnet/minecraft/class_2848$class_2849;
      // d3: if_acmpne f6
      // d6: aload 1
      // d7: bipush 3
      // d8: bipush 1
      // d9: ishr
      // da: dup
      // db: dup
      // dc: pop2
      // dd: ldc2_w 2776959262956476150
      // e0: lload 2
      // e1: pop2
      // e2: pop2
      // e3: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // e6: goto f6
      // e9: ldc2_w 2804409597462538406
      // ec: lload 2
      // ed: pop2
      // ee: pop2
      // ef: checkcast java/lang/MatchException
      // f2: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // f5: athrow
      // f6: return
   }

   @Subscribe
   private void Ц(C_3EE415 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 65091799914829
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2997921879958212280
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 2999264174430724974
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_7488B7.ҿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 3026232554834754414
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 3020926685595190980
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 07d
      // 03b: ifeq 116
      // 03e: goto 04e
      // 041: ldc2_w 2995820008723605470
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/MatchException
      // 04a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w 2994178916425112409
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/Module_7488B7.ǘ Lorg/rusherhack/core/setting/BooleanSetting;
      // 058: ldc2_w 3026232554834754414
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 061: checkcast java/lang/Boolean
      // 064: ldc2_w 3020926685595190980
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06d: goto 07d
      // 070: ldc2_w 2995820008723605470
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast java/lang/MatchException
      // 079: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07c: athrow
      // 07d: aload 4
      // 07f: ifnull 09e
      // 082: ifeq 116
      // 085: goto 095
      // 088: ldc2_w 2995820008723605470
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/MatchException
      // 091: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: ldc2_w 2991825873441240124
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokestatic org/rusherhack/client/impl/Module_E15C8D.ӓ ()Z
      // 09e: aload 4
      // 0a0: ifnull 103
      // 0a3: ifeq 116
      // 0a6: goto 0b6
      // 0a9: ldc2_w 2995820008723605470
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast java/lang/MatchException
      // 0b2: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: aload 4
      // 0b9: ifnull 107
      // 0bc: goto 0cc
      // 0bf: ldc2_w 2995820008723605470
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/MatchException
      // 0c8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cb: athrow
      // 0cc: ldc2_w 3025097225157743961
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/client/impl/events/game/C_B136F3.Ŷ ()Lnet/minecraft/class_304;
      // 0d5: ldc2_w 3003073469725353238
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0de: ldc2_w 3024931826338900612
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0e7: ldc2_w 3026110571337305361
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getfield net/minecraft/class_315.field_1867 Lnet/minecraft/class_304;
      // 0f0: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f3: goto 103
      // 0f6: ldc2_w 2995820008723605470
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast java/lang/MatchException
      // 0ff: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 102: athrow
      // 103: ifeq 116
      // 106: aload 0
      // 107: bipush 5
      // 108: bipush 3
      // 109: ishr
      // 10a: bipush 1
      // 10b: dup
      // 10c: pop2
      // 10d: ldc2_w 2997872209809658314
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual org/rusherhack/client/impl/events/game/C_3EE415.Ļ (Z)V
      // 116: return
   }

   @Subscribe
   private void ӻ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 03: ldc2_w 40559569730742
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5503924037138885443
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnull 76
      // 1c: aload 1
      // 1d: ldc2_w 5504693079872751253
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_7488B7.ҿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 5477584038221291157
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 5482959925082858303
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq ba
      // 3e: goto 4e
      // 41: ldc2_w 5505744811373101605
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/MatchException
      // 4a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d: athrow
      // 4e: ldc2_w 5507101746372757702
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/impl/Module_E15C8D.Ř Lorg/rusherhack/client/impl/Module_E15C8D;
      // 57: bipush 5
      // 58: bipush 3
      // 59: ishr
      // 5a: bipush 1
      // 5b: dup
      // 5c: pop2
      // 5d: ldc2_w 5482753350079678808
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: putfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 66: goto 76
      // 69: ldc2_w 5505744811373101605
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/MatchException
      // 72: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75: athrow
      // 76: ldc2_w 5507101746372757702
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: getstatic org/rusherhack/client/impl/Module_E15C8D.Ř Lorg/rusherhack/client/impl/Module_E15C8D;
      // 7f: ldc2_w 5500602378317152493
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 88: ldc2_w 5480244932028011258
      // 8b: lload 2
      // 8c: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 0
      // 92: aload 1
      // 93: ldc2_w 5509707796261240482
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: getfield org/rusherhack/client/impl/Module_7488B7.ǘ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9c: ldc2_w 5477584038221291157
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a5: checkcast java/lang/Boolean
      // a8: ldc2_w 5482959925082858303
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // b1: ldc2_w 5499919288134538365
      // b4: lload 2
      // b5: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 79742950667998L;
      long var10000 = -4177849819781741906L;
      int var10001 = 3 & 4;
      boolean var10003 = true;
      long var10002 = -4151349979195083949L;
      Module_E15C8D.Ř.Ӷ = (boolean)var10001;
   }

   @Subscribe
   private void ǝ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 03: ldc2_w 9279019613124
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5409932919448906801
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 5410711714373681639
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_7488B7.ҿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 5437644903025973735
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 5432836020658775117
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 7d
      // 3b: ifeq e4
      // 3e: goto 4e
      // 41: ldc2_w 5411771148428641623
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/MatchException
      // 4a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d: athrow
      // 4e: aload 1
      // 4f: ldc2_w 5405523103584221648
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_7488B7.ǘ Lorg/rusherhack/core/setting/BooleanSetting;
      // 58: ldc2_w 5437644903025973735
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 61: checkcast java/lang/Boolean
      // 64: ldc2_w 5432836020658775117
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6d: goto 7d
      // 70: ldc2_w 5411771148428641623
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast java/lang/MatchException
      // 79: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7c: athrow
      // 7d: aload 4
      // 7f: ifnull b7
      // 82: ifeq e4
      // 85: goto 95
      // 88: ldc2_w 5411771148428641623
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast java/lang/MatchException
      // 91: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 94: athrow
      // 95: ldc2_w 5413057714080141236
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: getstatic org/rusherhack/client/impl/Module_E15C8D.Ř Lorg/rusherhack/client/impl/Module_E15C8D;
      // 9e: ldc2_w 5432620486284611114
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: getfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // a7: goto b7
      // aa: ldc2_w 5411771148428641623
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: checkcast java/lang/MatchException
      // b3: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b6: athrow
      // b7: ifeq e4
      // ba: aload 0
      // bb: ldc2_w 5440176867010755940
      // be: lload 2
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // c4: bipush 3
      // c5: bipush 1
      // c6: ishr
      // c7: dup
      // c8: dup
      // c9: pop2
      // ca: ldc2_w 5414729344468893831
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.sneak (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // d3: pop
      // d4: goto e4
      // d7: ldc2_w 5411771148428641623
      // da: lload 2
      // db: pop2
      // dc: pop2
      // dd: checkcast java/lang/MatchException
      // e0: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e3: athrow
      // e4: return
   }

   @Subscribe
   private void ԉ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 88953099540877
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1631805252682576264
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -1638024164045346602
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_7488B7.ԍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -1639523922697307218
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -1644914453669706236
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 047
      // 039: return
      // 03a: ldc2_w -1633925162518665442
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/lang/MatchException
      // 043: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 046: athrow
      // 047: aload 1
      // 048: ldc2_w -1642885936811312311
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 051: astore 0
      // 052: aload 5
      // 054: aload 0
      // 055: dup_x1
      // 056: aload 1
      // 057: ldc2_w -1644216315661915999
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 060: ldc2_w -1631080082881904021
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_4587
      // 069: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 06e: ldc2_w -1647864524163915023
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getfield org/rusherhack/client/impl/Module_7488B7.ф Lorg/rusherhack/core/setting/NumberSetting;
      // 077: ldc2_w -1639523922697307218
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 080: checkcast java/lang/Float
      // 083: ldc2_w -1641709477488210698
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual java/lang/Float.floatValue ()F
      // 08c: ldc2_w -1634848852117478734
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 097: aload 0
      // 098: aload 5
      // 09a: ldc2_w -1646364382445799717
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_7488B7.ʁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a3: ldc2_w -1639523922697307218
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ac: checkcast java/lang/Boolean
      // 0af: ldc2_w -1644914453669706236
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b8: ldc2_w -1632718849557918996
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setDepthTest (Z)V 2
      // 0c3: aload 5
      // 0c5: ldc2_w -1646534395428653036
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 0ce: aload 4
      // 0d0: ifnull 10c
      // 0d3: ifnull 112
      // 0d6: goto 0e6
      // 0d9: ldc2_w -1633925162518665442
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast java/lang/MatchException
      // 0e2: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e5: athrow
      // 0e6: aload 5
      // 0e8: ldc2_w -1646534395428653036
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 0f1: ldc2_w -1632097755329938396
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokeinterface it/unimi/dsi/fastutil/Pair.first ()Ljava/lang/Object; 1
      // 0fc: goto 10c
      // 0ff: ldc2_w -1633925162518665442
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast java/lang/MatchException
      // 108: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10b: athrow
      // 10c: checkcast net/minecraft/class_2338
      // 10f: goto 113
      // 112: aconst_null
      // 113: astore 1
      // 114: aload 5
      // 116: ldc2_w -1646122176805956779
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: getfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 11f: ldc2_w -1644566480869198058
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 12a: ldc2_w -1632274000744496571
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 135: dup
      // 136: astore 6
      // 138: ldc2_w -1646254064976255060
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 143: ifeq 203
      // 146: aload 6
      // 148: ldc2_w -1646822680229320058
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 153: checkcast java/util/Map$Entry
      // 156: dup
      // 157: astore 7
      // 159: ldc2_w -1636783568206938308
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 164: checkcast net/minecraft/class_2338
      // 167: astore 8
      // 169: aload 4
      // 16b: ifnull 20f
      // 16e: aload 4
      // 170: ifnull 1fe
      // 173: goto 183
      // 176: ldc2_w -1633925162518665442
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast java/lang/MatchException
      // 17f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 182: athrow
      // 183: aload 7
      // 185: ldc2_w -1637393340754975634
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 190: checkcast net/minecraft/class_3965
      // 193: ifnonnull 1b8
      // 196: goto 1a6
      // 199: ldc2_w -1633925162518665442
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/MatchException
      // 1a2: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a5: athrow
      // 1a6: aload 6
      // 1a8: goto 138
      // 1ab: ldc2_w -1633925162518665442
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: checkcast java/lang/MatchException
      // 1b4: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b7: athrow
      // 1b8: aload 0
      // 1b9: aload 8
      // 1bb: dup
      // 1bc: aload 1
      // 1bd: ldc2_w -1630610910174755231
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 1c6: bipush 4
      // 1c7: bipush 5
      // 1c8: ixor
      // 1c9: dup
      // 1ca: dup
      // 1cb: pop2
      // 1cc: aload 5
      // 1ce: ldc2_w -1645381720729592118
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: getfield org/rusherhack/client/impl/Module_7488B7.Ě Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1d7: ldc2_w -1638839631208983239
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1e0: ldc2_w -1631606047408208071
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: istore 12
      // 1e8: istore 11
      // 1ea: istore 10
      // 1ec: astore 9
      // 1ee: aload 9
      // 1f0: checkcast net/minecraft/class_2338
      // 1f3: iload 10
      // 1f5: iload 11
      // 1f7: iload 12
      // 1f9: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 1fe: aload 6
      // 200: goto 138
      // 203: aload 0
      // 204: ldc2_w -1630665649261459384
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 20f: return
   }

   public Module_7488B7() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 0003: ldc2_w 100273569843312
      // 0006: lxor
      // 0007: lstore 1
      // 0008: aload 0
      // 0009: astore 6
      // 000b: aload 6
      // 000d: dup
      // 000e: ldc_w "Scaffold"
      // 0011: ldc_w "Automatically bridges and towers with blocks"
      // 0014: ldc2_w 8689392169475071878
      // 0017: lload 1
      // 0018: pop2
      // 0019: pop2
      // 001a: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.WORLD Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 001d: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 0020: new org/rusherhack/core/setting/EnumSetting
      // 0023: aload 6
      // 0025: dup_x2
      // 0026: dup
      // 0027: pop2
      // 0028: dup
      // 0029: sipush 22362
      // 002c: ldc2_w 550728844229390388
      // 002f: lload 1
      // 0030: lxor
      // 0031: pop2
      // 0032: pop
      // 0033: ldc_w "Blocks"
      // 0036: ldc2_w 8704899137990807982
      // 0039: lload 1
      // 003a: pop2
      // 003b: pop2
      // 003c: checkcast java/lang/String
      // 003f: pop
      // 0040: ldc_w "Blocks"
      // 0043: ldc2_w 8705156431185600377
      // 0046: lload 1
      // 0047: pop2
      // 0048: pop2
      // 0049: getstatic org/rusherhack/client/impl/Enum_9ABEBC.BLACKLIST Lorg/rusherhack/client/impl/Enum_9ABEBC;
      // 004c: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 004f: putfield org/rusherhack/client/impl/Module_7488B7.Ž Lorg/rusherhack/core/setting/EnumSetting;
      // 0052: new org/rusherhack/client/api/setting/BlockListSetting
      // 0055: aload 6
      // 0057: dup
      // 0058: pop2
      // 0059: dup
      // 005a: sipush 12447
      // 005d: ldc2_w 2962812056042690543
      // 0060: lload 1
      // 0061: lxor
      // 0062: pop2
      // 0063: pop
      // 0064: ldc_w "~\"]-W\"U=H"
      // 0067: ldc2_w 8698226018878437085
      // 006a: lload 1
      // 006b: pop2
      // 006c: pop2
      // 006d: checkcast java/lang/String
      // 0070: pop
      // 0071: ldc_w "Blacklist"
      // 0074: sipush 25390
      // 0077: ldc2_w 6411655363862725718
      // 007a: lload 1
      // 007b: lxor
      // 007c: pop2
      // 007d: pop
      // 007e: ldc_w "Configure Scaffold Blacklist"
      // 0081: ldc2_w 8704899137990807982
      // 0084: lload 1
      // 0085: pop2
      // 0086: pop2
      // 0087: checkcast java/lang/String
      // 008a: pop
      // 008b: ldc_w "Configure Scaffold Blacklist"
      // 008e: bipush 2
      // 008f: bipush 1
      // 0090: dup
      // 0091: pop2
      // 0092: anewarray 1235
      // 0095: bipush 1
      // 0096: dup
      // 0097: pop2
      // 0098: dup
      // 0099: bipush 3
      // 009a: bipush 4
      // 009b: iand
      // 009c: bipush 1
      // 009d: dup
      // 009e: pop2
      // 009f: sipush 19665
      // 00a2: ldc2_w 787424874998442903
      // 00a5: lload 1
      // 00a6: lxor
      // 00a7: pop2
      // 00a8: pop
      // 00a9: ldc_w "=T;P%Y<O"
      // 00ac: ldc2_w 8698226018878437085
      // 00af: lload 1
      // 00b0: pop2
      // 00b1: pop2
      // 00b2: checkcast java/lang/String
      // 00b5: pop
      // 00b6: ldc_w "shulkers"
      // 00b9: ldc2_w 8702589422990447472
      // 00bc: lload 1
      // 00bd: invokedynamic c (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c2: ldc2_w 8699330403780019077
      // 00c5: lload 1
      // 00c6: invokedynamic c (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00cb: aastore
      // 00cc: dup
      // 00cd: bipush 1
      // 00ce: dup
      // 00cf: pop2
      // 00d0: sipush 7036
      // 00d3: ldc2_w 844715069352318757
      // 00d6: lload 1
      // 00d7: lxor
      // 00d8: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00dd: bipush 2
      // 00de: bipush 3
      // 00df: ixor
      // 00e0: dup_x1
      // 00e1: dup
      // 00e2: pop2
      // 00e3: anewarray 92
      // 00e6: bipush 1
      // 00e7: dup
      // 00e8: pop2
      // 00e9: dup
      // 00ea: bipush 5
      // 00eb: bipush 3
      // 00ec: ishr
      // 00ed: bipush 1
      // 00ee: dup
      // 00ef: pop2
      // 00f0: ldc2_w 8702555241182269927
      // 00f3: lload 1
      // 00f4: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f9: aastore
      // 00fa: dup
      // 00fb: bipush 4
      // 00fc: bipush 5
      // 00fd: ixor
      // 00fe: dup
      // 00ff: dup
      // 0100: pop2
      // 0101: ldc2_w 8693901608678548468
      // 0104: lload 1
      // 0105: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 010a: aastore
      // 010b: dup
      // 010c: bipush 2
      // 010d: bipush 1
      // 010e: dup
      // 010f: pop2
      // 0110: ldc2_w 8697318503915178098
      // 0113: lload 1
      // 0114: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0119: aastore
      // 011a: dup
      // 011b: bipush 3
      // 011c: bipush 1
      // 011d: dup
      // 011e: pop2
      // 011f: ldc2_w 8706536992368267586
      // 0122: lload 1
      // 0123: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0128: aastore
      // 0129: dup
      // 012a: bipush 4
      // 012b: bipush 1
      // 012c: dup
      // 012d: pop2
      // 012e: ldc2_w 8700827665840043307
      // 0131: lload 1
      // 0132: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0137: aastore
      // 0138: dup
      // 0139: bipush 5
      // 013a: bipush 1
      // 013b: dup
      // 013c: pop2
      // 013d: ldc2_w 8700222496840153934
      // 0140: lload 1
      // 0141: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0146: aastore
      // 0147: dup
      // 0148: sipush 22781
      // 014b: ldc2_w 6386641139475698875
      // 014e: lload 1
      // 014f: lxor
      // 0150: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0155: bipush 1
      // 0156: dup
      // 0157: pop2
      // 0158: ldc2_w 8704153138765105938
      // 015b: lload 1
      // 015c: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0161: aastore
      // 0162: dup
      // 0163: sipush 32725
      // 0166: ldc2_w 2119448531976745874
      // 0169: lload 1
      // 016a: lxor
      // 016b: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0170: bipush 1
      // 0171: dup
      // 0172: pop2
      // 0173: ldc2_w 8702942957356988296
      // 0176: lload 1
      // 0177: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017c: aastore
      // 017d: dup
      // 017e: sipush 15427
      // 0181: ldc2_w 6357726905694892057
      // 0184: lload 1
      // 0185: lxor
      // 0186: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018b: bipush 1
      // 018c: dup
      // 018d: pop2
      // 018e: ldc2_w 8699089729688430128
      // 0191: lload 1
      // 0192: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0197: aastore
      // 0198: dup
      // 0199: sipush 17239
      // 019c: ldc2_w 9131113769267547934
      // 019f: lload 1
      // 01a0: lxor
      // 01a1: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a6: bipush 1
      // 01a7: dup
      // 01a8: pop2
      // 01a9: ldc2_w 8692255835127530524
      // 01ac: lload 1
      // 01ad: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b2: aastore
      // 01b3: dup
      // 01b4: sipush 558
      // 01b7: ldc2_w 5244493872889040507
      // 01ba: lload 1
      // 01bb: lxor
      // 01bc: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c1: bipush 1
      // 01c2: dup
      // 01c3: pop2
      // 01c4: ldc2_w 8705978204451819341
      // 01c7: lload 1
      // 01c8: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01cd: aastore
      // 01ce: dup
      // 01cf: sipush 10443
      // 01d2: ldc2_w 1431838885527397520
      // 01d5: lload 1
      // 01d6: lxor
      // 01d7: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01dc: bipush 1
      // 01dd: dup
      // 01de: pop2
      // 01df: ldc2_w 8701195680940537837
      // 01e2: lload 1
      // 01e3: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e8: aastore
      // 01e9: dup
      // 01ea: sipush 3269
      // 01ed: ldc2_w 6792788496336715929
      // 01f0: lload 1
      // 01f1: lxor
      // 01f2: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f7: bipush 1
      // 01f8: dup
      // 01f9: pop2
      // 01fa: ldc2_w 8700893912748242688
      // 01fd: lload 1
      // 01fe: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0203: aastore
      // 0204: ldc2_w 8699330403780019077
      // 0207: lload 1
      // 0208: invokedynamic c (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020d: aastore
      // 020e: ldc2_w 8698183366324612528
      // 0211: lload 1
      // 0212: invokedynamic c (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0217: invokedynamic apply ()Ljava/util/function/IntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)Ljava/lang/Object;, org/rusherhack/client/impl/Module_7488B7.lambda$new$0 (I)[Lnet/minecraft/class_2248;, (I)[Lnet/minecraft/class_2248; ]
      // 021c: ldc2_w 8696390538256211284
      // 021f: lload 1
      // 0220: pop2
      // 0221: pop2
      // 0222: checkcast java/util/function/IntFunction
      // 0225: invokeinterface java/util/stream/Stream.toArray (Ljava/util/function/IntFunction;)[Ljava/lang/Object; 2
      // 022a: checkcast [Lnet/minecraft/class_2248;
      // 022d: invokespecial org/rusherhack/client/api/setting/BlockListSetting.<init> (Ljava/lang/String;Ljava/lang/String;[Lnet/minecraft/class_2248;)V
      // 0230: aload 6
      // 0232: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_7488B7.lambda$new$1 ()Z, ()Z ]
      // 0237: ldc2_w 8694535563493667399
      // 023a: lload 1
      // 023b: pop2
      // 023c: pop2
      // 023d: checkcast java/util/function/BooleanSupplier
      // 0240: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 0243: putfield org/rusherhack/client/impl/Module_7488B7.ͳ Lorg/rusherhack/core/setting/ListSetting;
      // 0246: new org/rusherhack/client/api/setting/BlockListSetting
      // 0249: aload 6
      // 024b: dup_x1
      // 024c: dup
      // 024d: pop2
      // 024e: dup
      // 024f: sipush 4530
      // 0252: ldc2_w 6955260410751153881
      // 0255: lload 1
      // 0256: lxor
      // 0257: pop2
      // 0258: pop
      // 0259: ldc_w "Whitelist"
      // 025c: ldc2_w 8704899137990807982
      // 025f: lload 1
      // 0260: pop2
      // 0261: pop2
      // 0262: checkcast java/lang/String
      // 0265: pop
      // 0266: ldc_w "Whitelist"
      // 0269: sipush 17102
      // 026c: ldc2_w 2443213075184297379
      // 026f: lload 1
      // 0270: lxor
      // 0271: pop2
      // 0272: pop
      // 0273: ldc_w "Configure Scaffold Whitelist"
      // 0276: ldc2_w 8698226018878437085
      // 0279: lload 1
      // 027a: pop2
      // 027b: pop2
      // 027c: checkcast java/lang/String
      // 027f: pop
      // 0280: ldc_w "Configure Scaffold Whitelist"
      // 0283: bipush 3
      // 0284: bipush 1
      // 0285: dup
      // 0286: pop2
      // 0287: anewarray 92
      // 028a: bipush 1
      // 028b: dup
      // 028c: pop2
      // 028d: dup
      // 028e: bipush 5
      // 028f: bipush 3
      // 0290: ishr
      // 0291: bipush 1
      // 0292: dup
      // 0293: pop2
      // 0294: ldc2_w 8703824618677858224
      // 0297: lload 1
      // 0298: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029d: aastore
      // 029e: dup
      // 029f: bipush 3
      // 02a0: bipush 1
      // 02a1: ishr
      // 02a2: dup
      // 02a3: dup
      // 02a4: pop2
      // 02a5: ldc2_w 8694567167138807789
      // 02a8: lload 1
      // 02a9: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ae: aastore
      // 02af: dup
      // 02b0: bipush 2
      // 02b1: bipush 1
      // 02b2: dup
      // 02b3: pop2
      // 02b4: ldc2_w 8698317984547194469
      // 02b7: lload 1
      // 02b8: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02bd: aastore
      // 02be: invokespecial org/rusherhack/client/api/setting/BlockListSetting.<init> (Ljava/lang/String;Ljava/lang/String;[Lnet/minecraft/class_2248;)V
      // 02c1: aload 6
      // 02c3: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_7488B7.lambda$new$2 ()Z, ()Z ]
      // 02c8: ldc2_w 8694535563493667399
      // 02cb: lload 1
      // 02cc: pop2
      // 02cd: pop2
      // 02ce: checkcast java/util/function/BooleanSupplier
      // 02d1: invokevirtual org/rusherhack/core/setting/ListSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/ListSetting;
      // 02d4: putfield org/rusherhack/client/impl/Module_7488B7.Ҩ Lorg/rusherhack/core/setting/ListSetting;
      // 02d7: ldc2_w 8694095801445097349
      // 02da: lload 1
      // 02db: pop2
      // 02dc: pop2
      // 02dd: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 02e0: aload 6
      // 02e2: dup
      // 02e3: dup2
      // 02e4: dup2
      // 02e5: dup2
      // 02e6: dup2
      // 02e7: new org/rusherhack/core/setting/BooleanSetting
      // 02ea: aload 6
      // 02ec: dup_x1
      // 02ed: dup
      // 02ee: pop2
      // 02ef: dup
      // 02f0: sipush 9475
      // 02f3: ldc2_w 7898840466348393031
      // 02f6: lload 1
      // 02f7: lxor
      // 02f8: pop2
      // 02f9: pop
      // 02fa: ldc_w "Swap"
      // 02fd: ldc2_w 8704899137990807982
      // 0300: lload 1
      // 0301: pop2
      // 0302: pop2
      // 0303: checkcast java/lang/String
      // 0306: pop
      // 0307: ldc_w "Swap"
      // 030a: sipush 31284
      // 030d: ldc2_w 5352873555167124842
      // 0310: lload 1
      // 0311: lxor
      // 0312: pop2
      // 0313: pop
      // 0314: ldc_w "Automatically swap to the block"
      // 0317: ldc2_w 8698226018878437085
      // 031a: lload 1
      // 031b: pop2
      // 031c: pop2
      // 031d: checkcast java/lang/String
      // 0320: pop
      // 0321: ldc_w "Automatically swap to the block"
      // 0324: bipush 2
      // 0325: bipush 3
      // 0326: ixor
      // 0327: dup
      // 0328: dup
      // 0329: pop2
      // 032a: ldc2_w 8708873428815894399
      // 032d: lload 1
      // 032e: pop2
      // 032f: pop2
      // 0330: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0333: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0336: putfield org/rusherhack/client/impl/Module_7488B7.ɔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0339: new org/rusherhack/core/setting/BooleanSetting
      // 033c: aload 6
      // 033e: dup_x2
      // 033f: dup
      // 0340: pop2
      // 0341: dup
      // 0342: sipush 30885
      // 0345: ldc2_w 982896842927972331
      // 0348: lload 1
      // 0349: lxor
      // 034a: pop2
      // 034b: pop
      // 034c: ldc_w "Silent"
      // 034f: ldc2_w 8704899137990807982
      // 0352: lload 1
      // 0353: pop2
      // 0354: pop2
      // 0355: checkcast java/lang/String
      // 0358: pop
      // 0359: ldc_w "Silent"
      // 035c: bipush 5
      // 035d: bipush 2
      // 035e: ishr
      // 035f: dup
      // 0360: dup
      // 0361: pop2
      // 0362: ldc2_w 8708873428815894399
      // 0365: lload 1
      // 0366: pop2
      // 0367: pop2
      // 0368: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 036b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 036e: putfield org/rusherhack/client/impl/Module_7488B7.ƀ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0371: new org/rusherhack/core/setting/BooleanSetting
      // 0374: aload 6
      // 0376: dup
      // 0377: pop2
      // 0378: dup
      // 0379: sipush 25288
      // 037c: ldc2_w 9003777409728513415
      // 037f: lload 1
      // 0380: lxor
      // 0381: pop2
      // 0382: pop
      // 0383: ldc_w "Safewalk"
      // 0386: ldc2_w 8698226018878437085
      // 0389: lload 1
      // 038a: pop2
      // 038b: pop2
      // 038c: checkcast java/lang/String
      // 038f: pop
      // 0390: ldc_w "Safewalk"
      // 0393: sipush 21542
      // 0396: ldc2_w 4289770776966148948
      // 0399: lload 1
      // 039a: lxor
      // 039b: pop2
      // 039c: pop
      // 039d: ldc_w "Prevents you from walking off the edge of blocks"
      // 03a0: ldc2_w 8704899137990807982
      // 03a3: lload 1
      // 03a4: pop2
      // 03a5: pop2
      // 03a6: checkcast java/lang/String
      // 03a9: pop
      // 03aa: ldc_w "Prevents you from walking off the edge of blocks"
      // 03ad: bipush 3
      // 03ae: bipush 3
      // 03af: ixor
      // 03b0: bipush 1
      // 03b1: dup
      // 03b2: pop2
      // 03b3: ldc2_w 8708873428815894399
      // 03b6: lload 1
      // 03b7: pop2
      // 03b8: pop2
      // 03b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 03bc: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 03bf: putfield org/rusherhack/client/impl/Module_7488B7.ҿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 03c2: new org/rusherhack/core/setting/BooleanSetting
      // 03c5: aload 6
      // 03c7: dup
      // 03c8: pop2
      // 03c9: dup
      // 03ca: sipush 26566
      // 03cd: ldc2_w 4513459232716128417
      // 03d0: lload 1
      // 03d1: lxor
      // 03d2: pop2
      // 03d3: pop
      // 03d4: ldc_w "o Y/W"
      // 03d7: ldc2_w 8698226018878437085
      // 03da: lload 1
      // 03db: pop2
      // 03dc: pop2
      // 03dd: checkcast java/lang/String
      // 03e0: pop
      // 03e1: ldc_w "Sneak"
      // 03e4: sipush 31200
      // 03e7: ldc2_w 2517840788803591812
      // 03ea: lload 1
      // 03eb: lxor
      // 03ec: pop2
      // 03ed: pop
      // 03ee: ldc_w "Sneak at the edge of blocks"
      // 03f1: ldc2_w 8704899137990807982
      // 03f4: lload 1
      // 03f5: pop2
      // 03f6: pop2
      // 03f7: checkcast java/lang/String
      // 03fa: pop
      // 03fb: ldc_w "Sneak at the edge of blocks"
      // 03fe: bipush 3
      // 03ff: bipush 4
      // 0400: iand
      // 0401: bipush 1
      // 0402: dup
      // 0403: pop2
      // 0404: ldc2_w 8708873428815894399
      // 0407: lload 1
      // 0408: pop2
      // 0409: pop2
      // 040a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 040d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0410: putfield org/rusherhack/client/impl/Module_7488B7.ǘ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0413: new org/rusherhack/core/setting/BooleanSetting
      // 0416: aload 6
      // 0418: dup
      // 0419: pop2
      // 041a: dup
      // 041b: sipush 3940
      // 041e: ldc2_w 8067640902724970536
      // 0421: lload 1
      // 0422: lxor
      // 0423: pop2
      // 0424: pop
      // 0425: ldc_w "Expand"
      // 0428: ldc2_w 8698226018878437085
      // 042b: lload 1
      // 042c: pop2
      // 042d: pop2
      // 042e: checkcast java/lang/String
      // 0431: pop
      // 0432: ldc_w "Expand"
      // 0435: sipush 13751
      // 0438: ldc2_w 2583436228722086644
      // 043b: lload 1
      // 043c: lxor
      // 043d: pop2
      // 043e: pop
      // 043f: ldc_w "Place blocks around you"
      // 0442: ldc2_w 8704899137990807982
      // 0445: lload 1
      // 0446: pop2
      // 0447: pop2
      // 0448: checkcast java/lang/String
      // 044b: pop
      // 044c: ldc_w "Place blocks around you"
      // 044f: bipush 3
      // 0450: bipush 3
      // 0451: ixor
      // 0452: bipush 1
      // 0453: dup
      // 0454: pop2
      // 0455: ldc2_w 8708873428815894399
      // 0458: lload 1
      // 0459: pop2
      // 045a: pop2
      // 045b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 045e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0461: putfield org/rusherhack/client/impl/Module_7488B7.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0464: new org/rusherhack/core/setting/NumberSetting
      // 0467: aload 6
      // 0469: dup
      // 046a: pop2
      // 046b: dup
      // 046c: sipush 26737
      // 046f: ldc2_w 5139884288577408817
      // 0472: lload 1
      // 0473: lxor
      // 0474: pop2
      // 0475: pop
      // 0476: ldc_w "n/R)Y"
      // 0479: ldc2_w 8698226018878437085
      // 047c: lload 1
      // 047d: pop2
      // 047e: pop2
      // 047f: checkcast java/lang/String
      // 0482: pop
      // 0483: ldc_w "Range"
      // 0486: bipush 4
      // 0487: bipush 1
      // 0488: dup
      // 0489: pop2
      // 048a: ldc2_w 8701485028356188881
      // 048d: lload 1
      // 048e: pop2
      // 048f: pop2
      // 0490: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0493: bipush 3
      // 0494: bipush 1
      // 0495: ishr
      // 0496: dup
      // 0497: dup
      // 0498: pop2
      // 0499: ldc2_w 8701485028356188881
      // 049c: lload 1
      // 049d: pop2
      // 049e: pop2
      // 049f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04a2: bipush 4
      // 04a3: bipush 1
      // 04a4: dup
      // 04a5: pop2
      // 04a6: ldc2_w 8701485028356188881
      // 04a9: lload 1
      // 04aa: pop2
      // 04ab: pop2
      // 04ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04af: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 04b2: putfield org/rusherhack/client/impl/Module_7488B7.ǻ Lorg/rusherhack/core/setting/NumberSetting;
      // 04b5: new org/rusherhack/core/setting/BooleanSetting
      // 04b8: aload 6
      // 04ba: dup
      // 04bb: pop2
      // 04bc: dup
      // 04bd: sipush 606
      // 04c0: ldc2_w 8395622341953348883
      // 04c3: lload 1
      // 04c4: lxor
      // 04c5: pop2
      // 04c6: pop
      // 04c7: ldc_w "OnlyForward"
      // 04ca: ldc2_w 8704899137990807982
      // 04cd: lload 1
      // 04ce: pop2
      // 04cf: pop2
      // 04d0: checkcast java/lang/String
      // 04d3: pop
      // 04d4: ldc_w "OnlyForward"
      // 04d7: sipush 21610
      // 04da: ldc2_w 5744823808259306259
      // 04dd: lload 1
      // 04de: lxor
      // 04df: pop2
      // 04e0: pop
      // 04e1: ldc_w "Only place blocks in front of you"
      // 04e4: ldc2_w 8698226018878437085
      // 04e7: lload 1
      // 04e8: pop2
      // 04e9: pop2
      // 04ea: checkcast java/lang/String
      // 04ed: pop
      // 04ee: ldc_w "Only place blocks in front of you"
      // 04f1: bipush 3
      // 04f2: bipush 5
      // 04f3: iand
      // 04f4: dup
      // 04f5: dup
      // 04f6: pop2
      // 04f7: ldc2_w 8708873428815894399
      // 04fa: lload 1
      // 04fb: pop2
      // 04fc: pop2
      // 04fd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0500: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0503: putfield org/rusherhack/client/impl/Module_7488B7.Ї Lorg/rusherhack/core/setting/BooleanSetting;
      // 0506: new org/rusherhack/core/setting/BooleanSetting
      // 0509: aload 6
      // 050b: dup
      // 050c: pop2
      // 050d: dup
      // 050e: sipush 10826
      // 0511: ldc2_w 7418735502954417439
      // 0514: lload 1
      // 0515: lxor
      // 0516: pop2
      // 0517: pop
      // 0518: ldc_w "WhileMoving"
      // 051b: ldc2_w 8704899137990807982
      // 051e: lload 1
      // 051f: pop2
      // 0520: pop2
      // 0521: checkcast java/lang/String
      // 0524: pop
      // 0525: ldc_w "WhileMoving"
      // 0528: sipush 21889
      // 052b: ldc2_w 7269458056470180548
      // 052e: lload 1
      // 052f: lxor
      // 0530: pop2
      // 0531: pop
      // 0532: ldc_w "Only expand while moving"
      // 0535: ldc2_w 8698226018878437085
      // 0538: lload 1
      // 0539: pop2
      // 053a: pop2
      // 053b: checkcast java/lang/String
      // 053e: pop
      // 053f: ldc_w "Only expand while moving"
      // 0542: bipush 4
      // 0543: bipush 5
      // 0544: ixor
      // 0545: dup
      // 0546: dup
      // 0547: pop2
      // 0548: ldc2_w 8708873428815894399
      // 054b: lload 1
      // 054c: pop2
      // 054d: pop2
      // 054e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0551: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0554: putfield org/rusherhack/client/impl/Module_7488B7.ϵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0557: new org/rusherhack/core/setting/BooleanSetting
      // 055a: aload 6
      // 055c: dup
      // 055d: pop2
      // 055e: dup
      // 055f: sipush 1275
      // 0562: ldc2_w 8998220615343268776
      // 0565: lload 1
      // 0566: lxor
      // 0567: pop2
      // 0568: pop
      // 0569: ldc_w "Tower"
      // 056c: ldc2_w 8704899137990807982
      // 056f: lload 1
      // 0570: pop2
      // 0571: pop2
      // 0572: checkcast java/lang/String
      // 0575: pop
      // 0576: ldc_w "Tower"
      // 0579: sipush 24308
      // 057c: ldc2_w 7912944418631432638
      // 057f: lload 1
      // 0580: lxor
      // 0581: pop2
      // 0582: pop
      // 0583: ldc_w "Build up faster"
      // 0586: ldc2_w 8698226018878437085
      // 0589: lload 1
      // 058a: pop2
      // 058b: pop2
      // 058c: checkcast java/lang/String
      // 058f: pop
      // 0590: ldc_w "Build up faster"
      // 0593: bipush 3
      // 0594: bipush 3
      // 0595: ixor
      // 0596: bipush 1
      // 0597: dup
      // 0598: pop2
      // 0599: ldc2_w 8708873428815894399
      // 059c: lload 1
      // 059d: pop2
      // 059e: pop2
      // 059f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 05a2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 05a5: putfield org/rusherhack/client/impl/Module_7488B7.ė Lorg/rusherhack/core/setting/BooleanSetting;
      // 05a8: new org/rusherhack/core/setting/BooleanSetting
      // 05ab: aload 6
      // 05ad: dup
      // 05ae: pop2
      // 05af: dup
      // 05b0: sipush 16575
      // 05b3: ldc2_w 7865791470920050676
      // 05b6: lload 1
      // 05b7: lxor
      // 05b8: pop2
      // 05b9: pop
      // 05ba: ldc_w "Strict"
      // 05bd: ldc2_w 8704899137990807982
      // 05c0: lload 1
      // 05c1: pop2
      // 05c2: pop2
      // 05c3: checkcast java/lang/String
      // 05c6: pop
      // 05c7: ldc_w "Strict"
      // 05ca: sipush 21137
      // 05cd: ldc2_w 1974384282085635564
      // 05d0: lload 1
      // 05d1: lxor
      // 05d2: pop2
      // 05d3: pop
      // 05d4: ldc_w "Disable tower for certain blocks for Updated-NCP"
      // 05d7: ldc2_w 8698226018878437085
      // 05da: lload 1
      // 05db: pop2
      // 05dc: pop2
      // 05dd: checkcast java/lang/String
      // 05e0: pop
      // 05e1: ldc_w "Disable tower for certain blocks for Updated-NCP"
      // 05e4: bipush 4
      // 05e5: bipush 5
      // 05e6: ixor
      // 05e7: dup
      // 05e8: dup
      // 05e9: pop2
      // 05ea: ldc2_w 8708873428815894399
      // 05ed: lload 1
      // 05ee: pop2
      // 05ef: pop2
      // 05f0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 05f3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 05f6: putfield org/rusherhack/client/impl/Module_7488B7.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 05f9: new org/rusherhack/core/setting/BooleanSetting
      // 05fc: aload 6
      // 05fe: dup
      // 05ff: pop2
      // 0600: dup
      // 0601: sipush 18179
      // 0604: ldc2_w 541214959862292594
      // 0607: lload 1
      // 0608: lxor
      // 0609: pop2
      // 060a: pop
      // 060b: ldc_w "GrimPlace"
      // 060e: ldc2_w 8704899137990807982
      // 0611: lload 1
      // 0612: pop2
      // 0613: pop2
      // 0614: checkcast java/lang/String
      // 0617: pop
      // 0618: ldc_w "GrimPlace"
      // 061b: sipush 18147
      // 061e: ldc2_w 3671912843860877699
      // 0621: lload 1
      // 0622: lxor
      // 0623: pop2
      // 0624: pop
      // 0625: ldc_w "Bypasses placement checks on grim"
      // 0628: ldc2_w 8698226018878437085
      // 062b: lload 1
      // 062c: pop2
      // 062d: pop2
      // 062e: checkcast java/lang/String
      // 0631: pop
      // 0632: ldc_w "Bypasses placement checks on grim"
      // 0635: bipush 3
      // 0636: bipush 2
      // 0637: ishr
      // 0638: bipush 1
      // 0639: dup
      // 063a: pop2
      // 063b: ldc2_w 8708873428815894399
      // 063e: lload 1
      // 063f: pop2
      // 0640: pop2
      // 0641: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0644: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0647: putfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 064a: new org/rusherhack/core/setting/EnumSetting
      // 064d: aload 6
      // 064f: dup
      // 0650: pop2
      // 0651: dup
      // 0652: sipush 32177
      // 0655: ldc2_w 4526657185041488599
      // 0658: lload 1
      // 0659: lxor
      // 065a: pop2
      // 065b: pop
      // 065c: ldc_w "StrictSprint"
      // 065f: ldc2_w 8704899137990807982
      // 0662: lload 1
      // 0663: pop2
      // 0664: pop2
      // 0665: checkcast java/lang/String
      // 0668: pop
      // 0669: ldc_w "StrictSprint"
      // 066c: sipush 2827
      // 066f: ldc2_w 2619426818542693481
      // 0672: lload 1
      // 0673: lxor
      // 0674: pop2
      // 0675: pop
      // 0676: ldc_w "Allows you to sprint on certain anticheats"
      // 0679: ldc2_w 8698226018878437085
      // 067c: lload 1
      // 067d: pop2
      // 067e: pop2
      // 067f: checkcast java/lang/String
      // 0682: pop
      // 0683: ldc_w "Allows you to sprint on certain anticheats"
      // 0686: ldc2_w 8700291683225471130
      // 0689: lload 1
      // 068a: pop2
      // 068b: pop2
      // 068c: getstatic org/rusherhack/client/impl/Enum_740DAA.OFF Lorg/rusherhack/client/impl/Enum_740DAA;
      // 068f: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Enum;)V
      // 0692: aload 6
      // 0694: invokedynamic accept (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_7488B7.lambda$new$3 (Lorg/rusherhack/client/impl/Enum_740DAA;)V, (Lorg/rusherhack/client/impl/Enum_740DAA;)V ]
      // 0699: ldc2_w 8694704599592927822
      // 069c: lload 1
      // 069d: pop2
      // 069e: pop2
      // 069f: checkcast java/util/function/Consumer
      // 06a2: invokevirtual org/rusherhack/core/setting/EnumSetting.onChange (Ljava/util/function/Consumer;)Lorg/rusherhack/core/setting/EnumSetting;
      // 06a5: putfield org/rusherhack/client/impl/Module_7488B7.ð Lorg/rusherhack/core/setting/EnumSetting;
      // 06a8: new org/rusherhack/core/setting/BooleanSetting
      // 06ab: aload 6
      // 06ad: dup_x1
      // 06ae: dup_x1
      // 06af: dup
      // 06b0: pop2
      // 06b1: dup
      // 06b2: sipush 11431
      // 06b5: ldc2_w 8058915171811576816
      // 06b8: lload 1
      // 06b9: lxor
      // 06ba: pop2
      // 06bb: pop
      // 06bc: ldc_w "HoldY"
      // 06bf: ldc2_w 8704899137990807982
      // 06c2: lload 1
      // 06c3: pop2
      // 06c4: pop2
      // 06c5: checkcast java/lang/String
      // 06c8: pop
      // 06c9: ldc_w "HoldY"
      // 06cc: sipush 13725
      // 06cf: ldc2_w 8064171417253368567
      // 06d2: lload 1
      // 06d3: lxor
      // 06d4: pop2
      // 06d5: pop
      // 06d6: ldc_w "Allows you to jump without increasing height"
      // 06d9: ldc2_w 8698226018878437085
      // 06dc: lload 1
      // 06dd: pop2
      // 06de: pop2
      // 06df: checkcast java/lang/String
      // 06e2: pop
      // 06e3: ldc_w "Allows you to jump without increasing height"
      // 06e6: bipush 3
      // 06e7: bipush 3
      // 06e8: ixor
      // 06e9: bipush 1
      // 06ea: dup
      // 06eb: pop2
      // 06ec: ldc2_w 8708873428815894399
      // 06ef: lload 1
      // 06f0: pop2
      // 06f1: pop2
      // 06f2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 06f5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 06f8: putfield org/rusherhack/client/impl/Module_7488B7.Ԃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 06fb: new org/rusherhack/core/setting/NumberSetting
      // 06fe: aload 6
      // 0700: dup_x2
      // 0701: dup
      // 0702: pop2
      // 0703: dup
      // 0704: sipush 884
      // 0707: ldc2_w 4287030213455078461
      // 070a: lload 1
      // 070b: lxor
      // 070c: pop2
      // 070d: pop
      // 070e: ldc_w "Delay"
      // 0711: ldc2_w 8704899137990807982
      // 0714: lload 1
      // 0715: pop2
      // 0716: pop2
      // 0717: checkcast java/lang/String
      // 071a: pop
      // 071b: ldc_w "Delay"
      // 071e: sipush 24186
      // 0721: ldc2_w 7476850571096570162
      // 0724: lload 1
      // 0725: lxor
      // 0726: pop2
      // 0727: pop
      // 0728: ldc_w "Delay between block placements"
      // 072b: ldc2_w 8698226018878437085
      // 072e: lload 1
      // 072f: pop2
      // 0730: pop2
      // 0731: checkcast java/lang/String
      // 0734: pop
      // 0735: ldc_w "Delay between block placements"
      // 0738: bipush 2
      // 0739: bipush 5
      // 073a: iand
      // 073b: bipush 1
      // 073c: dup
      // 073d: pop2
      // 073e: ldc2_w 8701485028356188881
      // 0741: lload 1
      // 0742: pop2
      // 0743: pop2
      // 0744: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0747: bipush 3
      // 0748: bipush 4
      // 0749: iand
      // 074a: bipush 1
      // 074b: dup
      // 074c: pop2
      // 074d: ldc2_w 8701485028356188881
      // 0750: lload 1
      // 0751: pop2
      // 0752: pop2
      // 0753: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0756: bipush 4
      // 0757: bipush 1
      // 0758: dup
      // 0759: pop2
      // 075a: ldc2_w 8701485028356188881
      // 075d: lload 1
      // 075e: pop2
      // 075f: pop2
      // 0760: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0763: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0766: putfield org/rusherhack/client/impl/Module_7488B7.ǌ Lorg/rusherhack/core/setting/NumberSetting;
      // 0769: new org/rusherhack/core/setting/BooleanSetting
      // 076c: aload 6
      // 076e: dup
      // 076f: pop2
      // 0770: dup
      // 0771: bipush 102
      // 0773: ldc2_w 2378904833149134606
      // 0776: lload 1
      // 0777: lxor
      // 0778: pop2
      // 0779: pop
      // 077a: ldc_w "StrictDir"
      // 077d: ldc2_w 8704899137990807982
      // 0780: lload 1
      // 0781: pop2
      // 0782: pop2
      // 0783: checkcast java/lang/String
      // 0786: pop
      // 0787: ldc_w "StrictDir"
      // 078a: bipush 2
      // 078b: bipush 3
      // 078c: ixor
      // 078d: dup
      // 078e: dup
      // 078f: pop2
      // 0790: ldc2_w 8708873428815894399
      // 0793: lload 1
      // 0794: pop2
      // 0795: pop2
      // 0796: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0799: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 079c: aload 6
      // 079e: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_7488B7.lambda$new$4 ()Z, ()Z ]
      // 07a3: ldc2_w 8698003578148719497
      // 07a6: lload 1
      // 07a7: pop2
      // 07a8: pop2
      // 07a9: checkcast java/util/function/BooleanSupplier
      // 07ac: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 07af: putfield org/rusherhack/client/impl/Module_7488B7.ő Lorg/rusherhack/core/setting/BooleanSetting;
      // 07b2: new org/rusherhack/core/setting/BooleanSetting
      // 07b5: aload 6
      // 07b7: dup
      // 07b8: pop2
      // 07b9: dup
      // 07ba: sipush 8151
      // 07bd: ldc2_w 6440043977957243067
      // 07c0: lload 1
      // 07c1: lxor
      // 07c2: pop2
      // 07c3: pop
      // 07c4: ldc_w "Raytrace"
      // 07c7: ldc2_w 8698226018878437085
      // 07ca: lload 1
      // 07cb: pop2
      // 07cc: pop2
      // 07cd: checkcast java/lang/String
      // 07d0: pop
      // 07d1: ldc_w "Raytrace"
      // 07d4: bipush 3
      // 07d5: bipush 2
      // 07d6: ishr
      // 07d7: bipush 1
      // 07d8: dup
      // 07d9: pop2
      // 07da: ldc2_w 8708873428815894399
      // 07dd: lload 1
      // 07de: pop2
      // 07df: pop2
      // 07e0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07e3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 07e6: aload 6
      // 07e8: dup_x1
      // 07e9: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_7488B7.lambda$new$5 ()Z, ()Z ]
      // 07ee: ldc2_w 8698003578148719497
      // 07f1: lload 1
      // 07f2: pop2
      // 07f3: pop2
      // 07f4: checkcast java/util/function/BooleanSupplier
      // 07f7: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 07fa: putfield org/rusherhack/client/impl/Module_7488B7.ѹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07fd: new org/rusherhack/core/setting/BooleanSetting
      // 0800: aload 6
      // 0802: dup
      // 0803: pop2
      // 0804: dup
      // 0805: sipush 22963
      // 0808: ldc2_w 13956552604663540
      // 080b: lload 1
      // 080c: lxor
      // 080d: pop2
      // 080e: pop
      // 080f: ldc_w "Rotate"
      // 0812: ldc2_w 8704899137990807982
      // 0815: lload 1
      // 0816: pop2
      // 0817: pop2
      // 0818: checkcast java/lang/String
      // 081b: pop
      // 081c: ldc_w "Rotate"
      // 081f: bipush 3
      // 0820: bipush 1
      // 0821: ishr
      // 0822: dup
      // 0823: dup
      // 0824: pop2
      // 0825: ldc2_w 8708873428815894399
      // 0828: lload 1
      // 0829: pop2
      // 082a: pop2
      // 082b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 082e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0831: aload 6
      // 0833: dup_x1
      // 0834: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_7488B7.lambda$new$6 ()Z, ()Z ]
      // 0839: ldc2_w 8698003578148719497
      // 083c: lload 1
      // 083d: pop2
      // 083e: pop2
      // 083f: checkcast java/util/function/BooleanSupplier
      // 0842: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 0845: putfield org/rusherhack/client/impl/Module_7488B7.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0848: astore 3
      // 0849: aload 6
      // 084b: dup
      // 084c: dup_x1
      // 084d: new org/rusherhack/core/setting/NumberSetting
      // 0850: aload 6
      // 0852: dup_x1
      // 0853: dup
      // 0854: pop2
      // 0855: dup
      // 0856: sipush 14451
      // 0859: ldc2_w 2209973348360347405
      // 085c: lload 1
      // 085d: lxor
      // 085e: pop2
      // 085f: pop
      // 0860: ldc_w "o>Y+X"
      // 0863: ldc2_w 8698226018878437085
      // 0866: lload 1
      // 0867: pop2
      // 0868: pop2
      // 0869: checkcast java/lang/String
      // 086c: pop
      // 086d: ldc_w "Speed"
      // 0870: sipush 6380
      // 0873: ldc2_w 8990519360096867507
      // 0876: lload 1
      // 0877: lxor
      // 0878: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087d: bipush 1
      // 087e: dup
      // 087f: pop2
      // 0880: ldc2_w 8701485028356188881
      // 0883: lload 1
      // 0884: pop2
      // 0885: pop2
      // 0886: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0889: bipush 3
      // 088a: bipush 1
      // 088b: ishr
      // 088c: dup
      // 088d: dup
      // 088e: pop2
      // 088f: ldc2_w 8701485028356188881
      // 0892: lload 1
      // 0893: pop2
      // 0894: pop2
      // 0895: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0898: sipush 5091
      // 089b: ldc2_w 4853003151448350640
      // 089e: lload 1
      // 089f: lxor
      // 08a0: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a5: bipush 1
      // 08a6: dup
      // 08a7: pop2
      // 08a8: ldc2_w 8701485028356188881
      // 08ab: lload 1
      // 08ac: pop2
      // 08ad: pop2
      // 08ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08b1: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 08b4: putfield org/rusherhack/client/impl/Module_7488B7.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // 08b7: new org/rusherhack/core/setting/BooleanSetting
      // 08ba: aload 6
      // 08bc: dup_x2
      // 08bd: dup
      // 08be: pop2
      // 08bf: dup
      // 08c0: sipush 11704
      // 08c3: ldc2_w 918973183625808620
      // 08c6: lload 1
      // 08c7: lxor
      // 08c8: pop2
      // 08c9: pop
      // 08ca: ldc_w "Constant"
      // 08cd: ldc2_w 8704899137990807982
      // 08d0: lload 1
      // 08d1: pop2
      // 08d2: pop2
      // 08d3: checkcast java/lang/String
      // 08d6: pop
      // 08d7: ldc_w "Constant"
      // 08da: sipush 27883
      // 08dd: ldc2_w 7312771730362502040
      // 08e0: lload 1
      // 08e1: lxor
      // 08e2: pop2
      // 08e3: pop
      // 08e4: ldc_w "Keep rotations for however many ticks for Updated-NCP"
      // 08e7: ldc2_w 8698226018878437085
      // 08ea: lload 1
      // 08eb: pop2
      // 08ec: pop2
      // 08ed: checkcast java/lang/String
      // 08f0: pop
      // 08f1: ldc_w "Keep rotations for however many ticks for Updated-NCP"
      // 08f4: bipush 3
      // 08f5: bipush 4
      // 08f6: iand
      // 08f7: bipush 1
      // 08f8: dup
      // 08f9: pop2
      // 08fa: ldc2_w 8708873428815894399
      // 08fd: lload 1
      // 08fe: pop2
      // 08ff: pop2
      // 0900: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0903: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0906: putfield org/rusherhack/client/impl/Module_7488B7.Ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0909: new org/rusherhack/core/setting/NumberSetting
      // 090c: aload 6
      // 090e: dup
      // 090f: pop2
      // 0910: dup
      // 0911: sipush 7874
      // 0914: ldc2_w 9170788514990356882
      // 0917: lload 1
      // 0918: lxor
      // 0919: pop2
      // 091a: pop
      // 091b: ldc_w "Ticks"
      // 091e: ldc2_w 8704899137990807982
      // 0921: lload 1
      // 0922: pop2
      // 0923: pop2
      // 0924: checkcast java/lang/String
      // 0927: pop
      // 0928: ldc_w "Ticks"
      // 092b: bipush 2
      // 092c: bipush 3
      // 092d: ixor
      // 092e: dup
      // 092f: dup
      // 0930: pop2
      // 0931: ldc2_w 8701485028356188881
      // 0934: lload 1
      // 0935: pop2
      // 0936: pop2
      // 0937: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 093a: bipush 2
      // 093b: bipush 3
      // 093c: ixor
      // 093d: dup
      // 093e: dup
      // 093f: pop2
      // 0940: ldc2_w 8701485028356188881
      // 0943: lload 1
      // 0944: pop2
      // 0945: pop2
      // 0946: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0949: sipush 15671
      // 094c: ldc2_w 9190943996899799415
      // 094f: lload 1
      // 0950: lxor
      // 0951: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0956: bipush 1
      // 0957: dup
      // 0958: pop2
      // 0959: ldc2_w 8701485028356188881
      // 095c: lload 1
      // 095d: pop2
      // 095e: pop2
      // 095f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0962: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0965: putfield org/rusherhack/client/impl/Module_7488B7.Ӕ Lorg/rusherhack/core/setting/NumberSetting;
      // 0968: new org/rusherhack/core/setting/BooleanSetting
      // 096b: aload 6
      // 096d: dup
      // 096e: pop2
      // 096f: dup
      // 0970: sipush 30053
      // 0973: ldc2_w 5093539395266449950
      // 0976: lload 1
      // 0977: lxor
      // 0978: pop2
      // 0979: pop
      // 097a: ldc_w "Strict"
      // 097d: ldc2_w 8698226018878437085
      // 0980: lload 1
      // 0981: pop2
      // 0982: pop2
      // 0983: checkcast java/lang/String
      // 0986: pop
      // 0987: ldc_w "Strict"
      // 098a: sipush 26112
      // 098d: ldc2_w 7238427690473062767
      // 0990: lload 1
      // 0991: lxor
      // 0992: pop2
      // 0993: pop
      // 0994: ldc_w "Adjust rotations for Updated-NCP"
      // 0997: ldc2_w 8704899137990807982
      // 099a: lload 1
      // 099b: pop2
      // 099c: pop2
      // 099d: checkcast java/lang/String
      // 09a0: pop
      // 09a1: ldc_w "Adjust rotations for Updated-NCP"
      // 09a4: bipush 5
      // 09a5: bipush 3
      // 09a6: ishr
      // 09a7: bipush 1
      // 09a8: dup
      // 09a9: pop2
      // 09aa: ldc2_w 8708873428815894399
      // 09ad: lload 1
      // 09ae: pop2
      // 09af: pop2
      // 09b0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09b3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 09b6: putfield org/rusherhack/client/impl/Module_7488B7.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 09b9: new org/rusherhack/core/setting/BooleanSetting
      // 09bc: aload 6
      // 09be: dup
      // 09bf: pop2
      // 09c0: dup
      // 09c1: sipush 7151
      // 09c4: ldc2_w 158754836439268494
      // 09c7: lload 1
      // 09c8: lxor
      // 09c9: pop2
      // 09ca: pop
      // 09cb: ldc_w "u O:] H"
      // 09ce: ldc2_w 8698226018878437085
      // 09d1: lload 1
      // 09d2: pop2
      // 09d3: pop2
      // 09d4: checkcast java/lang/String
      // 09d7: pop
      // 09d8: ldc_w "Instant"
      // 09db: sipush 2214
      // 09de: ldc2_w 5366129949938839543
      // 09e1: lload 1
      // 09e2: lxor
      // 09e3: pop2
      // 09e4: pop
      // 09e5: ldc_w "Send rotations instantly"
      // 09e8: ldc2_w 8704899137990807982
      // 09eb: lload 1
      // 09ec: pop2
      // 09ed: pop2
      // 09ee: checkcast java/lang/String
      // 09f1: pop
      // 09f2: ldc_w "Send rotations instantly"
      // 09f5: bipush 5
      // 09f6: bipush 3
      // 09f7: ishr
      // 09f8: bipush 1
      // 09f9: dup
      // 09fa: pop2
      // 09fb: ldc2_w 8708873428815894399
      // 09fe: lload 1
      // 09ff: pop2
      // 0a00: pop2
      // 0a01: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a04: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a07: aload 6
      // 0a09: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_7488B7.lambda$new$7 ()Z, ()Z ]
      // 0a0e: ldc2_w 8698003578148719497
      // 0a11: lload 1
      // 0a12: pop2
      // 0a13: pop2
      // 0a14: checkcast java/util/function/BooleanSupplier
      // 0a17: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a1a: putfield org/rusherhack/client/impl/Module_7488B7.ȵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a1d: aload 6
      // 0a1f: dup
      // 0a20: ldc2_w -999.0
      // 0a23: aload 6
      // 0a25: dup_x2
      // 0a26: aload 6
      // 0a28: dup
      // 0a29: dup_x1
      // 0a2a: dup2
      // 0a2b: dup2
      // 0a2c: new org/rusherhack/core/setting/BooleanSetting
      // 0a2f: aload 6
      // 0a31: dup_x1
      // 0a32: dup
      // 0a33: pop2
      // 0a34: dup
      // 0a35: sipush 29687
      // 0a38: ldc2_w 6859875519898424461
      // 0a3b: lload 1
      // 0a3c: lxor
      // 0a3d: pop2
      // 0a3e: pop
      // 0a3f: ldc_w "Render"
      // 0a42: ldc2_w 8698226018878437085
      // 0a45: lload 1
      // 0a46: pop2
      // 0a47: pop2
      // 0a48: checkcast java/lang/String
      // 0a4b: pop
      // 0a4c: ldc_w "Render"
      // 0a4f: bipush 3
      // 0a50: bipush 1
      // 0a51: ishr
      // 0a52: dup
      // 0a53: dup
      // 0a54: pop2
      // 0a55: ldc2_w 8708873428815894399
      // 0a58: lload 1
      // 0a59: pop2
      // 0a5a: pop2
      // 0a5b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a5e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a61: putfield org/rusherhack/client/impl/Module_7488B7.ԍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a64: new org/rusherhack/client/api/setting/ColorSetting
      // 0a67: aload 6
      // 0a69: dup_x2
      // 0a6a: dup
      // 0a6b: pop2
      // 0a6c: dup
      // 0a6d: sipush 1702
      // 0a70: ldc2_w 4464513328350388688
      // 0a73: lload 1
      // 0a74: lxor
      // 0a75: pop2
      // 0a76: pop
      // 0a77: ldc_w "Color"
      // 0a7a: ldc2_w 8704899137990807982
      // 0a7d: lload 1
      // 0a7e: pop2
      // 0a7f: pop2
      // 0a80: checkcast java/lang/String
      // 0a83: pop
      // 0a84: ldc_w "Color"
      // 0a87: ldc2_w 8701275076240376736
      // 0a8a: lload 1
      // 0a8b: pop2
      // 0a8c: pop2
      // 0a8d: getstatic java/awt/Color.CYAN Ljava/awt/Color;
      // 0a90: sipush 7915
      // 0a93: ldc2_w 8032616049091744425
      // 0a96: lload 1
      // 0a97: lxor
      // 0a98: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9d: bipush 1
      // 0a9e: dup
      // 0a9f: pop2
      // 0aa0: ldc2_w 8692506423469609217
      // 0aa3: lload 1
      // 0aa4: pop2
      // 0aa5: pop2
      // 0aa6: istore 9
      // 0aa8: astore 8
      // 0aaa: aload 8
      // 0aac: checkcast java/awt/Color
      // 0aaf: iload 9
      // 0ab1: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;I)Ljava/awt/Color;
      // 0ab4: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 0ab7: bipush 4
      // 0ab8: bipush 5
      // 0ab9: ixor
      // 0aba: dup
      // 0abb: dup
      // 0abc: pop2
      // 0abd: ldc2_w 8708203876922113753
      // 0ac0: lload 1
      // 0ac1: pop2
      // 0ac2: pop2
      // 0ac3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setThemeSync (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0ac6: putfield org/rusherhack/client/impl/Module_7488B7.Ě Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0ac9: new org/rusherhack/core/setting/NumberSetting
      // 0acc: aload 6
      // 0ace: dup
      // 0acf: pop2
      // 0ad0: dup
      // 0ad1: sipush 24135
      // 0ad4: ldc2_w 176495688976447803
      // 0ad7: lload 1
      // 0ad8: lxor
      // 0ad9: pop2
      // 0ada: pop
      // 0adb: ldc_w "k'X:T"
      // 0ade: ldc2_w 8698226018878437085
      // 0ae1: lload 1
      // 0ae2: pop2
      // 0ae3: pop2
      // 0ae4: checkcast java/lang/String
      // 0ae7: pop
      // 0ae8: ldc_w "Width"
      // 0aeb: sipush 32487
      // 0aee: ldc2_w 3960019751533844901
      // 0af1: lload 1
      // 0af2: lxor
      // 0af3: pop2
      // 0af4: pop
      // 0af5: ldc_w "Width of outline"
      // 0af8: ldc2_w 8704899137990807982
      // 0afb: lload 1
      // 0afc: pop2
      // 0afd: pop2
      // 0afe: checkcast java/lang/String
      // 0b01: pop
      // 0b02: ldc_w "Width of outline"
      // 0b05: fconst_2
      // 0b06: ldc2_w 8702471640845657558
      // 0b09: lload 1
      // 0b0a: pop2
      // 0b0b: pop2
      // 0b0c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b0f: ldc_w 0.1
      // 0b12: ldc2_w 8702471640845657558
      // 0b15: lload 1
      // 0b16: pop2
      // 0b17: pop2
      // 0b18: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b1b: ldc_w 3.0
      // 0b1e: ldc2_w 8702471640845657558
      // 0b21: lload 1
      // 0b22: pop2
      // 0b23: pop2
      // 0b24: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b27: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0b2a: putfield org/rusherhack/client/impl/Module_7488B7.ф Lorg/rusherhack/core/setting/NumberSetting;
      // 0b2d: new org/rusherhack/core/setting/BooleanSetting
      // 0b30: aload 6
      // 0b32: dup
      // 0b33: pop2
      // 0b34: dup
      // 0b35: sipush 1263
      // 0b38: ldc2_w 3112930718157267897
      // 0b3b: lload 1
      // 0b3c: lxor
      // 0b3d: pop2
      // 0b3e: pop
      // 0b3f: ldc_w "DepthTest"
      // 0b42: ldc2_w 8698226018878437085
      // 0b45: lload 1
      // 0b46: pop2
      // 0b47: pop2
      // 0b48: checkcast java/lang/String
      // 0b4b: pop
      // 0b4c: ldc_w "DepthTest"
      // 0b4f: sipush 16956
      // 0b52: ldc2_w 7215426178211063129
      // 0b55: lload 1
      // 0b56: lxor
      // 0b57: pop2
      // 0b58: pop
      // 0b59: ldc_w "Hide hidden sides"
      // 0b5c: ldc2_w 8704899137990807982
      // 0b5f: lload 1
      // 0b60: pop2
      // 0b61: pop2
      // 0b62: checkcast java/lang/String
      // 0b65: pop
      // 0b66: ldc_w "Hide hidden sides"
      // 0b69: bipush 3
      // 0b6a: bipush 2
      // 0b6b: ishr
      // 0b6c: bipush 1
      // 0b6d: dup
      // 0b6e: pop2
      // 0b6f: ldc2_w 8708873428815894399
      // 0b72: lload 1
      // 0b73: pop2
      // 0b74: pop2
      // 0b75: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b78: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0b7b: putfield org/rusherhack/client/impl/Module_7488B7.ʁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b7e: new org/rusherhack/core/setting/NumberSetting
      // 0b81: aload 6
      // 0b83: dup
      // 0b84: pop2
      // 0b85: dup
      // 0b86: sipush 32085
      // 0b89: ldc2_w 2932369599501408802
      // 0b8c: lload 1
      // 0b8d: lxor
      // 0b8e: pop2
      // 0b8f: pop
      // 0b90: ldc_w "y6H<]>S\"]:U!R"
      // 0b93: ldc2_w 8698226018878437085
      // 0b96: lload 1
      // 0b97: pop2
      // 0b98: pop2
      // 0b99: checkcast java/lang/String
      // 0b9c: pop
      // 0b9d: ldc_w "Extrapolation"
      // 0ba0: bipush 5
      // 0ba1: bipush 3
      // 0ba2: ishr
      // 0ba3: bipush 1
      // 0ba4: dup
      // 0ba5: pop2
      // 0ba6: ldc2_w 8701485028356188881
      // 0ba9: lload 1
      // 0baa: pop2
      // 0bab: pop2
      // 0bac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0baf: bipush 5
      // 0bb0: bipush 3
      // 0bb1: ishr
      // 0bb2: bipush 1
      // 0bb3: dup
      // 0bb4: pop2
      // 0bb5: ldc2_w 8701485028356188881
      // 0bb8: lload 1
      // 0bb9: pop2
      // 0bba: pop2
      // 0bbb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bbe: sipush 20842
      // 0bc1: ldc2_w 8210163003101404450
      // 0bc4: lload 1
      // 0bc5: lxor
      // 0bc6: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bcb: bipush 1
      // 0bcc: dup
      // 0bcd: pop2
      // 0bce: ldc2_w 8701485028356188881
      // 0bd1: lload 1
      // 0bd2: pop2
      // 0bd3: pop2
      // 0bd4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bd7: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0bda: bipush 4
      // 0bdb: bipush 5
      // 0bdc: ixor
      // 0bdd: dup
      // 0bde: dup
      // 0bdf: pop2
      // 0be0: ldc2_w 8699039097405042050
      // 0be3: lload 1
      // 0be4: pop2
      // 0be5: pop2
      // 0be6: invokevirtual org/rusherhack/core/setting/NumberSetting.setHidden (Z)Lorg/rusherhack/core/setting/NumberSetting;
      // 0be9: putfield org/rusherhack/client/impl/Module_7488B7.ˁ Lorg/rusherhack/core/setting/NumberSetting;
      // 0bec: new java/util/WeakHashMap
      // 0bef: aload 6
      // 0bf1: dup
      // 0bf2: pop2
      // 0bf3: dup
      // 0bf4: invokespecial java/util/WeakHashMap.<init> ()V
      // 0bf7: putfield org/rusherhack/client/impl/Module_7488B7.ռ Ljava/util/WeakHashMap;
      // 0bfa: new org/rusherhack/core/utils/Timer
      // 0bfd: aload 6
      // 0bff: dup
      // 0c00: pop2
      // 0c01: dup
      // 0c02: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 0c05: putfield org/rusherhack/client/impl/Module_7488B7.ĉ Lorg/rusherhack/core/utils/Timer;
      // 0c08: new org/rusherhack/core/utils/Timer
      // 0c0b: aload 6
      // 0c0d: dup
      // 0c0e: pop2
      // 0c0f: dup
      // 0c10: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 0c13: putfield org/rusherhack/client/impl/Module_7488B7.Յ Lorg/rusherhack/core/utils/Timer;
      // 0c16: new org/rusherhack/core/utils/Timer
      // 0c19: aload 6
      // 0c1b: dup
      // 0c1c: pop2
      // 0c1d: dup
      // 0c1e: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 0c21: putfield org/rusherhack/client/impl/Module_7488B7.Լ Lorg/rusherhack/core/utils/Timer;
      // 0c24: new java/util/LinkedHashMap
      // 0c27: aload 6
      // 0c29: dup
      // 0c2a: pop2
      // 0c2b: dup
      // 0c2c: invokespecial java/util/LinkedHashMap.<init> ()V
      // 0c2f: ldc2_w 8708491974978699944
      // 0c32: lload 1
      // 0c33: pop2
      // 0c34: pop2
      // 0c35: putfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 0c38: ldc2_w 8692872995672213811
      // 0c3b: lload 1
      // 0c3c: pop2
      // 0c3d: pop2
      // 0c3e: putfield org/rusherhack/client/impl/Module_7488B7.ɇ D
      // 0c41: ldc2_w 8704358095253442634
      // 0c44: lload 1
      // 0c45: pop2
      // 0c46: pop2
      // 0c47: putstatic org/rusherhack/client/impl/Module_7488B7.ӈ Lorg/rusherhack/client/impl/Module_7488B7;
      // 0c4a: ldc2_w 8708170273302425953
      // 0c4d: lload 1
      // 0c4e: pop2
      // 0c4f: pop2
      // 0c50: getfield org/rusherhack/client/impl/Module_7488B7.ɔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c53: bipush 3
      // 0c54: bipush 5
      // 0c55: iand
      // 0c56: dup
      // 0c57: dup
      // 0c58: pop2
      // 0c59: anewarray 137
      // 0c5c: bipush 1
      // 0c5d: dup
      // 0c5e: pop2
      // 0c5f: dup
      // 0c60: bipush 2
      // 0c61: bipush 5
      // 0c62: iand
      // 0c63: bipush 1
      // 0c64: dup
      // 0c65: pop2
      // 0c66: aload 6
      // 0c68: ldc2_w 8698700634633473268
      // 0c6b: lload 1
      // 0c6c: pop2
      // 0c6d: pop2
      // 0c6e: getfield org/rusherhack/client/impl/Module_7488B7.ƀ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c71: aastore
      // 0c72: ldc2_w 8697406662668336738
      // 0c75: lload 1
      // 0c76: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7b: aload 6
      // 0c7d: ldc2_w 8692764087628722771
      // 0c80: lload 1
      // 0c81: pop2
      // 0c82: pop2
      // 0c83: getfield org/rusherhack/client/impl/Module_7488B7.ҿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c86: bipush 3
      // 0c87: bipush 5
      // 0c88: iand
      // 0c89: dup
      // 0c8a: dup
      // 0c8b: pop2
      // 0c8c: anewarray 137
      // 0c8f: bipush 1
      // 0c90: dup
      // 0c91: pop2
      // 0c92: dup
      // 0c93: bipush 3
      // 0c94: bipush 3
      // 0c95: ixor
      // 0c96: bipush 1
      // 0c97: dup
      // 0c98: pop2
      // 0c99: aload 6
      // 0c9b: ldc2_w 8696474922813606500
      // 0c9e: lload 1
      // 0c9f: pop2
      // 0ca0: pop2
      // 0ca1: getfield org/rusherhack/client/impl/Module_7488B7.ǘ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ca4: aastore
      // 0ca5: ldc2_w 8697406662668336738
      // 0ca8: lload 1
      // 0ca9: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cae: aload 6
      // 0cb0: ldc2_w 8702127582882898683
      // 0cb3: lload 1
      // 0cb4: pop2
      // 0cb5: pop2
      // 0cb6: getfield org/rusherhack/client/impl/Module_7488B7.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cb9: bipush 3
      // 0cba: bipush 1
      // 0cbb: dup
      // 0cbc: pop2
      // 0cbd: anewarray 137
      // 0cc0: bipush 1
      // 0cc1: dup
      // 0cc2: pop2
      // 0cc3: dup
      // 0cc4: bipush 3
      // 0cc5: bipush 2
      // 0cc6: ishr
      // 0cc7: bipush 1
      // 0cc8: dup
      // 0cc9: pop2
      // 0cca: aload 6
      // 0ccc: ldc2_w 8694623113416714033
      // 0ccf: lload 1
      // 0cd0: pop2
      // 0cd1: pop2
      // 0cd2: getfield org/rusherhack/client/impl/Module_7488B7.ǻ Lorg/rusherhack/core/setting/NumberSetting;
      // 0cd5: aastore
      // 0cd6: dup
      // 0cd7: bipush 3
      // 0cd8: bipush 5
      // 0cd9: iand
      // 0cda: dup
      // 0cdb: dup
      // 0cdc: pop2
      // 0cdd: aload 6
      // 0cdf: ldc2_w 8703553547969727322
      // 0ce2: lload 1
      // 0ce3: pop2
      // 0ce4: pop2
      // 0ce5: getfield org/rusherhack/client/impl/Module_7488B7.Ї Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ce8: aastore
      // 0ce9: dup
      // 0cea: bipush 2
      // 0ceb: bipush 1
      // 0cec: dup
      // 0ced: pop2
      // 0cee: aload 6
      // 0cf0: ldc2_w 8695324789279115433
      // 0cf3: lload 1
      // 0cf4: pop2
      // 0cf5: pop2
      // 0cf6: getfield org/rusherhack/client/impl/Module_7488B7.ϵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cf9: aastore
      // 0cfa: ldc2_w 8697406662668336738
      // 0cfd: lload 1
      // 0cfe: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d03: aload 6
      // 0d05: ldc2_w 8703564743868150119
      // 0d08: lload 1
      // 0d09: pop2
      // 0d0a: pop2
      // 0d0b: getfield org/rusherhack/client/impl/Module_7488B7.ė Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d0e: bipush 4
      // 0d0f: bipush 5
      // 0d10: ixor
      // 0d11: dup
      // 0d12: dup
      // 0d13: pop2
      // 0d14: anewarray 137
      // 0d17: bipush 1
      // 0d18: dup
      // 0d19: pop2
      // 0d1a: dup
      // 0d1b: bipush 5
      // 0d1c: bipush 3
      // 0d1d: ishr
      // 0d1e: bipush 1
      // 0d1f: dup
      // 0d20: pop2
      // 0d21: aload 6
      // 0d23: ldc2_w 8700596543034598114
      // 0d26: lload 1
      // 0d27: pop2
      // 0d28: pop2
      // 0d29: getfield org/rusherhack/client/impl/Module_7488B7.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d2c: aastore
      // 0d2d: ldc2_w 8697406662668336738
      // 0d30: lload 1
      // 0d31: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d36: aload 6
      // 0d38: ldc2_w 8705873988428423612
      // 0d3b: lload 1
      // 0d3c: pop2
      // 0d3d: pop2
      // 0d3e: getfield org/rusherhack/client/impl/Module_7488B7.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d41: bipush 4
      // 0d42: bipush 1
      // 0d43: dup
      // 0d44: pop2
      // 0d45: anewarray 137
      // 0d48: bipush 1
      // 0d49: dup
      // 0d4a: pop2
      // 0d4b: dup
      // 0d4c: bipush 3
      // 0d4d: bipush 3
      // 0d4e: ixor
      // 0d4f: bipush 1
      // 0d50: dup
      // 0d51: pop2
      // 0d52: aload 6
      // 0d54: ldc2_w 8709877171205360884
      // 0d57: lload 1
      // 0d58: pop2
      // 0d59: pop2
      // 0d5a: getfield org/rusherhack/client/impl/Module_7488B7.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // 0d5d: aastore
      // 0d5e: dup
      // 0d5f: bipush 4
      // 0d60: bipush 5
      // 0d61: ixor
      // 0d62: dup
      // 0d63: dup
      // 0d64: pop2
      // 0d65: aload 6
      // 0d67: ldc2_w 8694346119248430240
      // 0d6a: lload 1
      // 0d6b: pop2
      // 0d6c: pop2
      // 0d6d: getfield org/rusherhack/client/impl/Module_7488B7.Ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d70: aastore
      // 0d71: dup
      // 0d72: bipush 2
      // 0d73: bipush 1
      // 0d74: dup
      // 0d75: pop2
      // 0d76: aload 6
      // 0d78: ldc2_w 8693811411254812486
      // 0d7b: lload 1
      // 0d7c: pop2
      // 0d7d: pop2
      // 0d7e: getfield org/rusherhack/client/impl/Module_7488B7.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d81: aastore
      // 0d82: dup
      // 0d83: bipush 3
      // 0d84: bipush 1
      // 0d85: dup
      // 0d86: pop2
      // 0d87: aload 6
      // 0d89: ldc2_w 8704840542156532528
      // 0d8c: lload 1
      // 0d8d: pop2
      // 0d8e: pop2
      // 0d8f: getfield org/rusherhack/client/impl/Module_7488B7.ȵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d92: aastore
      // 0d93: ldc2_w 8697406662668336738
      // 0d96: lload 1
      // 0d97: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9c: aload 6
      // 0d9e: ldc2_w 8694346119248430240
      // 0da1: lload 1
      // 0da2: pop2
      // 0da3: pop2
      // 0da4: getfield org/rusherhack/client/impl/Module_7488B7.Ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0da7: bipush 3
      // 0da8: bipush 5
      // 0da9: iand
      // 0daa: dup
      // 0dab: dup
      // 0dac: pop2
      // 0dad: anewarray 137
      // 0db0: bipush 1
      // 0db1: dup
      // 0db2: pop2
      // 0db3: dup
      // 0db4: bipush 3
      // 0db5: bipush 4
      // 0db6: iand
      // 0db7: bipush 1
      // 0db8: dup
      // 0db9: pop2
      // 0dba: aload 6
      // 0dbc: ldc2_w 8699958464237748670
      // 0dbf: lload 1
      // 0dc0: pop2
      // 0dc1: pop2
      // 0dc2: getfield org/rusherhack/client/impl/Module_7488B7.Ӕ Lorg/rusherhack/core/setting/NumberSetting;
      // 0dc5: aastore
      // 0dc6: ldc2_w 8697406662668336738
      // 0dc9: lload 1
      // 0dca: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dcf: aload 6
      // 0dd1: ldc2_w 8699153919528843563
      // 0dd4: lload 1
      // 0dd5: pop2
      // 0dd6: pop2
      // 0dd7: getfield org/rusherhack/client/impl/Module_7488B7.ԍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0dda: bipush 3
      // 0ddb: bipush 1
      // 0ddc: dup
      // 0ddd: pop2
      // 0dde: anewarray 137
      // 0de1: bipush 1
      // 0de2: dup
      // 0de3: pop2
      // 0de4: dup
      // 0de5: bipush 3
      // 0de6: bipush 4
      // 0de7: iand
      // 0de8: bipush 1
      // 0de9: dup
      // 0dea: pop2
      // 0deb: aload 6
      // 0ded: ldc2_w 8707540413610282807
      // 0df0: lload 1
      // 0df1: pop2
      // 0df2: pop2
      // 0df3: getfield org/rusherhack/client/impl/Module_7488B7.Ě Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0df6: aastore
      // 0df7: dup
      // 0df8: bipush 2
      // 0df9: bipush 3
      // 0dfa: ixor
      // 0dfb: dup
      // 0dfc: dup
      // 0dfd: pop2
      // 0dfe: aload 6
      // 0e00: ldc2_w 8708994280571106060
      // 0e03: lload 1
      // 0e04: pop2
      // 0e05: pop2
      // 0e06: getfield org/rusherhack/client/impl/Module_7488B7.ф Lorg/rusherhack/core/setting/NumberSetting;
      // 0e09: aastore
      // 0e0a: dup
      // 0e0b: bipush 2
      // 0e0c: bipush 1
      // 0e0d: dup
      // 0e0e: pop2
      // 0e0f: aload 6
      // 0e11: ldc2_w 8708830852665239334
      // 0e14: lload 1
      // 0e15: pop2
      // 0e16: pop2
      // 0e17: getfield org/rusherhack/client/impl/Module_7488B7.ʁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e1a: aastore
      // 0e1b: ldc2_w 8697406662668336738
      // 0e1e: lload 1
      // 0e1f: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e24: aload 6
      // 0e26: sipush 10022
      // 0e29: ldc2_w 6484920380523031414
      // 0e2c: lload 1
      // 0e2d: lxor
      // 0e2e: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e33: bipush 1
      // 0e34: dup
      // 0e35: pop2
      // 0e36: anewarray 137
      // 0e39: bipush 1
      // 0e3a: dup
      // 0e3b: pop2
      // 0e3c: dup
      // 0e3d: bipush 5
      // 0e3e: bipush 3
      // 0e3f: ishr
      // 0e40: bipush 1
      // 0e41: dup
      // 0e42: pop2
      // 0e43: aload 6
      // 0e45: ldc2_w 8696629792841195394
      // 0e48: lload 1
      // 0e49: pop2
      // 0e4a: pop2
      // 0e4b: getfield org/rusherhack/client/impl/Module_7488B7.Ž Lorg/rusherhack/core/setting/EnumSetting;
      // 0e4e: aastore
      // 0e4f: dup
      // 0e50: bipush 4
      // 0e51: bipush 5
      // 0e52: ixor
      // 0e53: dup
      // 0e54: dup
      // 0e55: pop2
      // 0e56: aload 6
      // 0e58: ldc2_w 8694784081166549434
      // 0e5b: lload 1
      // 0e5c: pop2
      // 0e5d: pop2
      // 0e5e: getfield org/rusherhack/client/impl/Module_7488B7.ͳ Lorg/rusherhack/core/setting/ListSetting;
      // 0e61: aastore
      // 0e62: dup
      // 0e63: bipush 2
      // 0e64: bipush 1
      // 0e65: dup
      // 0e66: pop2
      // 0e67: aload 6
      // 0e69: ldc2_w 8692203372109528856
      // 0e6c: lload 1
      // 0e6d: pop2
      // 0e6e: pop2
      // 0e6f: getfield org/rusherhack/client/impl/Module_7488B7.Ҩ Lorg/rusherhack/core/setting/ListSetting;
      // 0e72: aastore
      // 0e73: dup
      // 0e74: bipush 3
      // 0e75: bipush 1
      // 0e76: dup
      // 0e77: pop2
      // 0e78: aload 6
      // 0e7a: ldc2_w 8708170273302425953
      // 0e7d: lload 1
      // 0e7e: pop2
      // 0e7f: pop2
      // 0e80: getfield org/rusherhack/client/impl/Module_7488B7.ɔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e83: aastore
      // 0e84: dup
      // 0e85: bipush 4
      // 0e86: bipush 1
      // 0e87: dup
      // 0e88: pop2
      // 0e89: aload 6
      // 0e8b: ldc2_w 8692764087628722771
      // 0e8e: lload 1
      // 0e8f: pop2
      // 0e90: pop2
      // 0e91: getfield org/rusherhack/client/impl/Module_7488B7.ҿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e94: aastore
      // 0e95: dup
      // 0e96: bipush 5
      // 0e97: bipush 1
      // 0e98: dup
      // 0e99: pop2
      // 0e9a: aload 6
      // 0e9c: ldc2_w 8702127582882898683
      // 0e9f: lload 1
      // 0ea0: pop2
      // 0ea1: pop2
      // 0ea2: getfield org/rusherhack/client/impl/Module_7488B7.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ea5: aastore
      // 0ea6: dup
      // 0ea7: sipush 30735
      // 0eaa: ldc2_w 1370360427315491933
      // 0ead: lload 1
      // 0eae: lxor
      // 0eaf: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb4: bipush 1
      // 0eb5: dup
      // 0eb6: pop2
      // 0eb7: aload 6
      // 0eb9: ldc2_w 8703564743868150119
      // 0ebc: lload 1
      // 0ebd: pop2
      // 0ebe: pop2
      // 0ebf: getfield org/rusherhack/client/impl/Module_7488B7.ė Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ec2: aastore
      // 0ec3: dup
      // 0ec4: sipush 8410
      // 0ec7: ldc2_w 5285778701280128155
      // 0eca: lload 1
      // 0ecb: lxor
      // 0ecc: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed1: bipush 1
      // 0ed2: dup
      // 0ed3: pop2
      // 0ed4: aload 6
      // 0ed6: ldc2_w 8704767259649703479
      // 0ed9: lload 1
      // 0eda: pop2
      // 0edb: pop2
      // 0edc: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 0edf: aastore
      // 0ee0: dup
      // 0ee1: sipush 22982
      // 0ee4: ldc2_w 4554189401877894530
      // 0ee7: lload 1
      // 0ee8: lxor
      // 0ee9: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eee: bipush 1
      // 0eef: dup
      // 0ef0: pop2
      // 0ef1: aload 6
      // 0ef3: ldc2_w 8688596808636742704
      // 0ef6: lload 1
      // 0ef7: pop2
      // 0ef8: pop2
      // 0ef9: getfield org/rusherhack/client/impl/Module_7488B7.ð Lorg/rusherhack/core/setting/EnumSetting;
      // 0efc: aastore
      // 0efd: dup
      // 0efe: sipush 19789
      // 0f01: ldc2_w 5319417873765744912
      // 0f04: lload 1
      // 0f05: lxor
      // 0f06: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0b: bipush 1
      // 0f0c: dup
      // 0f0d: pop2
      // 0f0e: aload 6
      // 0f10: ldc2_w 8692643355517171900
      // 0f13: lload 1
      // 0f14: pop2
      // 0f15: pop2
      // 0f16: getfield org/rusherhack/client/impl/Module_7488B7.Ԃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f19: aastore
      // 0f1a: dup
      // 0f1b: sipush 15370
      // 0f1e: ldc2_w 945768254725369940
      // 0f21: lload 1
      // 0f22: lxor
      // 0f23: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f28: bipush 1
      // 0f29: dup
      // 0f2a: pop2
      // 0f2b: aload 6
      // 0f2d: ldc2_w 8704404067906513190
      // 0f30: lload 1
      // 0f31: pop2
      // 0f32: pop2
      // 0f33: getfield org/rusherhack/client/impl/Module_7488B7.ǌ Lorg/rusherhack/core/setting/NumberSetting;
      // 0f36: aastore
      // 0f37: dup
      // 0f38: sipush 15857
      // 0f3b: ldc2_w 4437757163116179872
      // 0f3e: lload 1
      // 0f3f: lxor
      // 0f40: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f45: bipush 1
      // 0f46: dup
      // 0f47: pop2
      // 0f48: aload 6
      // 0f4a: ldc2_w 8697780320454050539
      // 0f4d: lload 1
      // 0f4e: pop2
      // 0f4f: pop2
      // 0f50: getfield org/rusherhack/client/impl/Module_7488B7.ő Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f53: aastore
      // 0f54: dup
      // 0f55: sipush 29025
      // 0f58: ldc2_w 4419203324822912311
      // 0f5b: lload 1
      // 0f5c: lxor
      // 0f5d: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f62: bipush 1
      // 0f63: dup
      // 0f64: pop2
      // 0f65: aload 6
      // 0f67: ldc2_w 8708761600841617669
      // 0f6a: lload 1
      // 0f6b: pop2
      // 0f6c: pop2
      // 0f6d: getfield org/rusherhack/client/impl/Module_7488B7.ѹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f70: aastore
      // 0f71: dup
      // 0f72: sipush 422
      // 0f75: ldc2_w 5658769425886186994
      // 0f78: lload 1
      // 0f79: lxor
      // 0f7a: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7f: bipush 1
      // 0f80: dup
      // 0f81: pop2
      // 0f82: aload 6
      // 0f84: ldc2_w 8705873988428423612
      // 0f87: lload 1
      // 0f88: pop2
      // 0f89: pop2
      // 0f8a: getfield org/rusherhack/client/impl/Module_7488B7.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f8d: aastore
      // 0f8e: dup
      // 0f8f: sipush 23671
      // 0f92: ldc2_w 6345348465781002272
      // 0f95: lload 1
      // 0f96: lxor
      // 0f97: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9c: bipush 1
      // 0f9d: dup
      // 0f9e: pop2
      // 0f9f: aload 6
      // 0fa1: ldc2_w 8699153919528843563
      // 0fa4: lload 1
      // 0fa5: pop2
      // 0fa6: pop2
      // 0fa7: getfield org/rusherhack/client/impl/Module_7488B7.ԍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0faa: aastore
      // 0fab: ldc2_w 8693459779671417278
      // 0fae: lload 1
      // 0faf: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb4: new org/rusherhack/client/impl/C_063B22
      // 0fb7: dup
      // 0fb8: sipush 25962
      // 0fbb: ldc2_w 3979180144577741321
      // 0fbe: lload 1
      // 0fbf: lxor
      // 0fc0: pop2
      // 0fc1: pop
      // 0fc2: ldc_w "scaffold"
      // 0fc5: ldc2_w 8704899137990807982
      // 0fc8: lload 1
      // 0fc9: pop2
      // 0fca: pop2
      // 0fcb: checkcast java/lang/String
      // 0fce: pop
      // 0fcf: ldc_w "scaffold"
      // 0fd2: sipush 28888
      // 0fd5: ldc2_w 2439538760556255129
      // 0fd8: lload 1
      // 0fd9: lxor
      // 0fda: pop2
      // 0fdb: pop
      // 0fdc: ldc_w "K&U:Y\"U=H"
      // 0fdf: ldc2_w 8698226018878437085
      // 0fe2: lload 1
      // 0fe3: pop2
      // 0fe4: pop2
      // 0fe5: checkcast java/lang/String
      // 0fe8: pop
      // 0fe9: ldc_w "whitelist"
      // 0fec: invokespecial org/rusherhack/client/impl/C_063B22.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 0fef: astore 7
      // 0ff1: new org/rusherhack/client/impl/C_063B22
      // 0ff4: dup
      // 0ff5: sipush 5650
      // 0ff8: ldc2_w 8862236386987176294
      // 0ffb: lload 1
      // 0ffc: lxor
      // 0ffd: pop2
      // 0ffe: pop
      // 0fff: ldc_w "scaffold"
      // 1002: ldc2_w 8704899137990807982
      // 1005: lload 1
      // 1006: pop2
      // 1007: pop2
      // 1008: checkcast java/lang/String
      // 100b: pop
      // 100c: ldc_w "scaffold"
      // 100f: sipush 19157
      // 1012: ldc2_w 7081360590917184928
      // 1015: lload 1
      // 1016: lxor
      // 1017: pop2
      // 1018: pop
      // 1019: ldc_w "^\"]-W\"U=H"
      // 101c: ldc2_w 8698226018878437085
      // 101f: lload 1
      // 1020: pop2
      // 1021: pop2
      // 1022: checkcast java/lang/String
      // 1025: pop
      // 1026: ldc_w "blacklist"
      // 1029: invokespecial org/rusherhack/client/impl/C_063B22.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 102c: astore 5
      // 102e: aload 7
      // 1030: ldc2_w 8688794621657665550
      // 1033: lload 1
      // 1034: pop2
      // 1035: pop2
      // 1036: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 1039: ldc2_w 8703355222022139476
      // 103c: lload 1
      // 103d: pop2
      // 103e: pop2
      // 103f: invokevirtual java/io/File.exists ()Z
      // 1042: aload 3
      // 1043: ifnull 112e
      // 1046: ifeq 1106
      // 1049: goto 1059
      // 104c: ldc2_w 8695934580183807715
      // 104f: lload 1
      // 1050: pop2
      // 1051: pop2
      // 1052: checkcast java/lang/MatchException
      // 1055: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1058: athrow
      // 1059: aload 7
      // 105b: dup
      // 105c: dup_x1
      // 105d: ldc2_w 8701830850481362598
      // 1060: lload 1
      // 1061: pop2
      // 1062: pop2
      // 1063: checkcast org/rusherhack/core/serialize/ISerializable
      // 1066: invokevirtual org/rusherhack/client/api/config/JsonConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 1069: ldc2_w 8689191970054510375
      // 106c: lload 1
      // 106d: pop2
      // 106e: pop2
      // 106f: invokevirtual org/rusherhack/client/impl/C_3FC5E3.ɖ ()Ljava/util/List;
      // 1072: ldc2_w 8696045059524187477
      // 1075: lload 1
      // 1076: pop2
      // 1077: pop2
      // 1078: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 107d: dup
      // 107e: astore 0
      // 107f: ldc2_w 8708377779892696657
      // 1082: lload 1
      // 1083: pop2
      // 1084: pop2
      // 1085: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 108a: ifeq 10d3
      // 108d: aload 0
      // 108e: ldc2_w 8707785379202956155
      // 1091: lload 1
      // 1092: pop2
      // 1093: pop2
      // 1094: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1099: checkcast org/rusherhack/client/impl/C_BA9177
      // 109c: astore 4
      // 109e: aload 0
      // 109f: aload 6
      // 10a1: ldc2_w 8692203372109528856
      // 10a4: lload 1
      // 10a5: pop2
      // 10a6: pop2
      // 10a7: getfield org/rusherhack/client/impl/Module_7488B7.Ҩ Lorg/rusherhack/core/setting/ListSetting;
      // 10aa: aload 4
      // 10ac: ldc2_w 8700383202090141254
      // 10af: lload 1
      // 10b0: pop2
      // 10b1: pop2
      // 10b2: invokevirtual org/rusherhack/client/impl/C_BA9177.Ҟ ()Lnet/minecraft/class_2248;
      // 10b5: ldc2_w 8693950401684109001
      // 10b8: lload 1
      // 10b9: pop2
      // 10ba: pop2
      // 10bb: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // 10be: pop
      // 10bf: aload 3
      // 10c0: ifnull 1165
      // 10c3: goto 107f
      // 10c6: ldc2_w 8695934580183807715
      // 10c9: lload 1
      // 10ca: pop2
      // 10cb: pop2
      // 10cc: checkcast java/lang/MatchException
      // 10cf: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10d2: athrow
      // 10d3: ldc2_w 8699363507598394557
      // 10d6: lload 1
      // 10d7: invokedynamic è (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10dc: ldc2_w 8708052387848983500
      // 10df: lload 1
      // 10e0: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e5: ldc2_w 8695351298548472119
      // 10e8: lload 1
      // 10e9: pop2
      // 10ea: pop2
      // 10eb: invokevirtual org/rusherhack/client/impl/C_75C6FC.Ȩ ()Lorg/rusherhack/client/impl/C_E4830C;
      // 10ee: aload 6
      // 10f0: ldc2_w 8692203372109528856
      // 10f3: lload 1
      // 10f4: pop2
      // 10f5: pop2
      // 10f6: getfield org/rusherhack/client/impl/Module_7488B7.Ҩ Lorg/rusherhack/core/setting/ListSetting;
      // 10f9: ldc2_w 8702373859831903561
      // 10fc: lload 1
      // 10fd: pop2
      // 10fe: pop2
      // 10ff: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 1102: invokevirtual org/rusherhack/client/impl/C_E4830C.Ё (Lorg/rusherhack/core/interfaces/IReferenceable;)Z
      // 1105: pop
      // 1106: aload 5
      // 1108: aload 3
      // 1109: ifnull 1151
      // 110c: ldc2_w 8688794621657665550
      // 110f: lload 1
      // 1110: pop2
      // 1111: pop2
      // 1112: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 1115: ldc2_w 8703355222022139476
      // 1118: lload 1
      // 1119: pop2
      // 111a: pop2
      // 111b: invokevirtual java/io/File.exists ()Z
      // 111e: goto 112e
      // 1121: ldc2_w 8695934580183807715
      // 1124: lload 1
      // 1125: pop2
      // 1126: pop2
      // 1127: checkcast java/lang/MatchException
      // 112a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 112d: athrow
      // 112e: ifeq 11ee
      // 1131: aload 5
      // 1133: dup
      // 1134: dup_x1
      // 1135: ldc2_w 8701830850481362598
      // 1138: lload 1
      // 1139: pop2
      // 113a: pop2
      // 113b: checkcast org/rusherhack/core/serialize/ISerializable
      // 113e: invokevirtual org/rusherhack/client/api/config/JsonConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 1141: goto 1151
      // 1144: ldc2_w 8695934580183807715
      // 1147: lload 1
      // 1148: pop2
      // 1149: pop2
      // 114a: checkcast java/lang/MatchException
      // 114d: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1150: athrow
      // 1151: ldc2_w 8689191970054510375
      // 1154: lload 1
      // 1155: pop2
      // 1156: pop2
      // 1157: invokevirtual org/rusherhack/client/impl/C_3FC5E3.ɖ ()Ljava/util/List;
      // 115a: ldc2_w 8696045059524187477
      // 115d: lload 1
      // 115e: pop2
      // 115f: pop2
      // 1160: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1165: dup
      // 1166: astore 0
      // 1167: ldc2_w 8708377779892696657
      // 116a: lload 1
      // 116b: pop2
      // 116c: pop2
      // 116d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1172: ifeq 11bb
      // 1175: aload 0
      // 1176: ldc2_w 8707785379202956155
      // 1179: lload 1
      // 117a: pop2
      // 117b: pop2
      // 117c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1181: checkcast org/rusherhack/client/impl/C_BA9177
      // 1184: astore 4
      // 1186: aload 3
      // 1187: ifnull 11ee
      // 118a: aload 0
      // 118b: aload 6
      // 118d: ldc2_w 8694784081166549434
      // 1190: lload 1
      // 1191: pop2
      // 1192: pop2
      // 1193: getfield org/rusherhack/client/impl/Module_7488B7.ͳ Lorg/rusherhack/core/setting/ListSetting;
      // 1196: aload 4
      // 1198: ldc2_w 8700383202090141254
      // 119b: lload 1
      // 119c: pop2
      // 119d: pop2
      // 119e: invokevirtual org/rusherhack/client/impl/C_BA9177.Ҟ ()Lnet/minecraft/class_2248;
      // 11a1: ldc2_w 8693950401684109001
      // 11a4: lload 1
      // 11a5: pop2
      // 11a6: pop2
      // 11a7: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // 11aa: pop
      // 11ab: goto 1167
      // 11ae: ldc2_w 8695934580183807715
      // 11b1: lload 1
      // 11b2: pop2
      // 11b3: pop2
      // 11b4: checkcast java/lang/MatchException
      // 11b7: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11ba: athrow
      // 11bb: ldc2_w 8699363507598394557
      // 11be: lload 1
      // 11bf: invokedynamic è (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c4: ldc2_w 8708052387848983500
      // 11c7: lload 1
      // 11c8: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11cd: ldc2_w 8695351298548472119
      // 11d0: lload 1
      // 11d1: pop2
      // 11d2: pop2
      // 11d3: invokevirtual org/rusherhack/client/impl/C_75C6FC.Ȩ ()Lorg/rusherhack/client/impl/C_E4830C;
      // 11d6: aload 6
      // 11d8: ldc2_w 8694784081166549434
      // 11db: lload 1
      // 11dc: pop2
      // 11dd: pop2
      // 11de: getfield org/rusherhack/client/impl/Module_7488B7.ͳ Lorg/rusherhack/core/setting/ListSetting;
      // 11e1: ldc2_w 8702373859831903561
      // 11e4: lload 1
      // 11e5: pop2
      // 11e6: pop2
      // 11e7: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 11ea: invokevirtual org/rusherhack/client/impl/C_E4830C.Ё (Lorg/rusherhack/core/interfaces/IReferenceable;)Z
      // 11ed: pop
      // 11ee: aload 3
      // 11ef: ifnonnull 1229
      // 11f2: ldc2_w 8703272002788836894
      // 11f5: lload 1
      // 11f6: pop2
      // 11f7: pop2
      // 11f8: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 11fb: ifeq 121f
      // 11fe: goto 120e
      // 1201: ldc2_w 8695934580183807715
      // 1204: lload 1
      // 1205: pop2
      // 1206: pop2
      // 1207: checkcast java/lang/MatchException
      // 120a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 120d: athrow
      // 120e: bipush 0
      // 120f: goto 1220
      // 1212: ldc2_w 8695934580183807715
      // 1215: lload 1
      // 1216: pop2
      // 1217: pop2
      // 1218: checkcast java/lang/MatchException
      // 121b: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 121e: athrow
      // 121f: bipush 1
      // 1220: ldc2_w 8704503994502830423
      // 1223: lload 1
      // 1224: pop2
      // 1225: pop2
      // 1226: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 1229: return
   }

   private float Ӳ(class_243 var1) {
      long var2 = a ^ 32527827642990L;
      long var10000 = 1913512859663406645L;
      long var10001 = 1933597627212383266L;
      var10001 = 1923991957462454395L;
      class_243 var13 = Globals.mc.field_1724.method_33571();
      var10000 = 1913512859663406645L;
      var10001 = 1933597627212383266L;
      var10001 = 1912866085584214163L;
      float var6 = Globals.mc.field_1724.method_36455();
      var10000 = 1913512859663406645L;
      var10001 = 1933597627212383266L;
      var10001 = 1930316071395289539L;
      class_2350 var5 = Globals.mc.field_1724.method_5735();

      label63: {
         label62: {
            label61: {
               try {
                  var10000 = 1929414292827391474L;
                  int[] var18 = C_A1BB3F.Ӯ;
                  long var10002 = 1923793772731096394L;
                  class_2351 var33 = var5.method_10166();
                  var10002 = 1923081296872351243L;
                  switch (var18[var33.ordinal()]) {
                     case 1:
                        var20 = var1;
                        break;
                     case 2:
                        break label62;
                     default:
                        break label61;
                  }
               } catch (MatchException var12) {
                  var10001 = 1923156658997581053L;
                  throw a(var12);
               }

               try {
                  while (false) {
                  }

                  var10001 = 1929084620274781424L;
                  long var45 = 1929084620274781424L;
                  var19 = var20.field_1350 - var13.field_1350;
                  break label63;
               } catch (MatchException var11) {
                  var10001 = 1923156658997581053L;
                  throw a(var11);
               }
            }

            var19 = 0.0;
            break label63;
         }

         var10001 = 1932537015768396731L;
         long var44 = 1932537015768396731L;
         var19 = var1.field_1352 - var13.field_1352;
      }

      double var7 = var19;

      label45: {
         label67: {
            try {
               var10000 = 1935072835660828734L;
               int[] var23 = C_A1BB3F.ʚ;
               long var46 = 1923012735827422164L;
               class_2352 var38 = var5.method_10171();
               var46 = 1926985490085680372L;
               switch (var23[var38.ordinal()]) {
                  case 1:
                     break;
                  case 2:
                     break label67;
                  default:
                     throw new MatchException(null, null);
               }
            } catch (MatchException var10) {
               var10001 = 1923156658997581053L;
               throw a(var10);
            }

            var24 = var7;

            while (true) {
               try {
                  if (true) {
                     break label45;
                  }
               } catch (MatchException var9) {
                  var10001 = 1923156658997581053L;
                  throw a(var9);
               }
            }
         }

         var24 = -var7;
      }

      var7 = var24;
      var10001 = 1932005563468925846L;
      long var48 = 1932005563468925846L;
      double var25 = (double)((float)(var1.field_1351 - var13.field_1351));
      var48 = 1933326011625598685L;
      double var26 = class_3532.method_15349(var25, var7);
      var10001 = 1933435660991445404L;
      float var42 = (float)(-Math.toDegrees(var26)) - var6;
      var48 = 1923883756400967940L;
      return var6 + class_3532.method_15393(var42);
   }

   @Subscribe(
      stage = Stage.PRE,
      priority = 1000
   )
   private void Ƴ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 129065653639705
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6138815027992637972
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -6146312745013686079
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 021: ldc2_w -6145452376256167584
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokeinterface java/util/Map.isEmpty ()Z 1
      // 02c: aload 4
      // 02e: ifnull 079
      // 031: ifeq 045
      // 034: goto 044
      // 037: ldc2_w -6140934903449590646
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast java/lang/MatchException
      // 040: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 043: athrow
      // 044: return
      // 045: aload 1
      // 046: ldc2_w -6145069242486869035
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getfield org/rusherhack/client/impl/Module_7488B7.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 04f: ldc2_w -6148794303024367558
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 058: checkcast java/lang/Boolean
      // 05b: aload 4
      // 05d: ifnull 1b4
      // 060: ldc2_w -6145106159523412592
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 069: goto 079
      // 06c: ldc2_w -6140934903449590646
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/MatchException
      // 075: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: ifeq 1a1
      // 07c: aload 1
      // 07d: ldc2_w -6150608795209028514
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 086: ldc2_w -6148794303024367558
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08f: checkcast java/lang/Boolean
      // 092: aload 4
      // 094: ifnull 1b4
      // 097: goto 0a7
      // 09a: ldc2_w -6140934903449590646
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/MatchException
      // 0a3: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a6: athrow
      // 0a7: ldc2_w -6145106159523412592
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b0: ifne 1a1
      // 0b3: goto 0c3
      // 0b6: ldc2_w -6140934903449590646
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast java/lang/MatchException
      // 0bf: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c2: athrow
      // 0c3: aload 1
      // 0c4: ldc2_w -6142439388083415351
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: getfield org/rusherhack/client/impl/Module_7488B7.Ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cd: ldc2_w -6148794303024367558
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d6: checkcast java/lang/Boolean
      // 0d9: aload 4
      // 0db: ifnull 1b4
      // 0de: goto 0ee
      // 0e1: ldc2_w -6140934903449590646
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast java/lang/MatchException
      // 0ea: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ed: athrow
      // 0ee: ldc2_w -6145106159523412592
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f7: ifeq 1a1
      // 0fa: goto 10a
      // 0fd: ldc2_w -6140934903449590646
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/MatchException
      // 106: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 109: athrow
      // 10a: aload 1
      // 10b: aload 4
      // 10d: ifnull 1b4
      // 110: goto 120
      // 113: ldc2_w -6140934903449590646
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: checkcast java/lang/MatchException
      // 11c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11f: athrow
      // 120: dup
      // 121: ldc2_w -6139191067509817432
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: getfield org/rusherhack/client/impl/Module_7488B7.Լ Lorg/rusherhack/core/utils/Timer;
      // 12a: swap
      // 12b: ldc2_w -6136901677829483561
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: getfield org/rusherhack/client/impl/Module_7488B7.Ӕ Lorg/rusherhack/core/setting/NumberSetting;
      // 134: ldc2_w -6148794303024367558
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13d: checkcast java/lang/Integer
      // 140: ldc2_w -6135021622530721174
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual java/lang/Integer.intValue ()I
      // 149: ldc2_w -6144540126008506317
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 152: ifne 1a1
      // 155: goto 165
      // 158: ldc2_w -6140934903449590646
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast java/lang/MatchException
      // 161: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 164: athrow
      // 165: ldc2_w -6146540337568098284
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 16e: aload 1
      // 16f: dup
      // 170: ldc2_w -6148746652363892095
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: getfield org/rusherhack/client/impl/Module_7488B7.Ѣ F
      // 179: swap
      // 17a: ldc2_w -6147460059090028987
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield org/rusherhack/client/impl/Module_7488B7.ϝ F
      // 183: ldc_w 180.0
      // 186: ldc2_w -6151646355146926209
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (FFF)V 4
      // 191: goto 1a1
      // 194: ldc2_w -6140934903449590646
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast java/lang/MatchException
      // 19d: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a0: athrow
      // 1a1: aload 1
      // 1a2: ldc2_w -6125679909582901671
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getfield org/rusherhack/client/impl/Module_7488B7.ð Lorg/rusherhack/core/setting/EnumSetting;
      // 1ab: ldc2_w -6148794303024367558
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b4: ldc2_w -6139008822141245037
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getstatic org/rusherhack/client/impl/Enum_740DAA.NCP Lorg/rusherhack/client/impl/Enum_740DAA;
      // 1bd: if_acmpne 250
      // 1c0: aload 0
      // 1c1: bipush 5
      // 1c2: bipush 3
      // 1c3: ishr
      // 1c4: bipush 1
      // 1c5: dup
      // 1c6: pop2
      // 1c7: ldc2_w -6126822603560744378
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setOnGround (Z)V
      // 1d0: ldc2_w -6127098903004653731
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 1d9: ldc2_w -6146255635995655063
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokeinterface org/rusherhack/client/api/system/IServerState.isPlayerSprinting ()Z 1
      // 1e4: ifeq 250
      // 1e7: goto 1f7
      // 1ea: ldc2_w -6140934903449590646
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: checkcast java/lang/MatchException
      // 1f3: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f6: athrow
      // 1f7: ldc2_w -6126794101627181502
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 200: ldc2_w -6151094402528512939
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 209: ldc2_w -6125084010308306653
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 212: new net/minecraft/class_2848
      // 215: dup
      // 216: ldc2_w -6126794101627181502
      // 219: lload 2
      // 21a: pop2
      // 21b: pop2
      // 21c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21f: ldc2_w -6151094402528512939
      // 222: lload 2
      // 223: pop2
      // 224: pop2
      // 225: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 228: ldc2_w -6135324279512716230
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: getstatic net/minecraft/class_2848$class_2849.field_12985 Lnet/minecraft/class_2848$class_2849;
      // 231: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 234: ldc2_w -6149761108157302881
      // 237: lload 2
      // 238: pop2
      // 239: pop2
      // 23a: checkcast net/minecraft/class_2596
      // 23d: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 240: goto 250
      // 243: ldc2_w -6140934903449590646
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: checkcast java/lang/MatchException
      // 24c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 24f: athrow
      // 250: return
   }

   @Subscribe
   private void Ȫ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 81381111451174
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -76082735534958125
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: invokedynamic test (Lorg/rusherhack/client/impl/Module_7488B7;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_7488B7.lambda$onUpdate$8 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 01d: bipush 1
      // 01e: dup
      // 01f: pop2
      // 020: bipush 2
      // 021: bipush 3
      // 022: ixor
      // 023: dup
      // 024: dup_x1
      // 025: dup
      // 026: pop2
      // 027: ldc2_w -77378920365969301
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: istore 14
      // 02f: istore 13
      // 031: astore 12
      // 033: aload 12
      // 035: checkcast java/util/function/Predicate
      // 038: iload 13
      // 03a: iload 14
      // 03c: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 03f: dup
      // 040: istore 1
      // 041: aload 6
      // 043: aconst_null
      // 044: ldc2_w -104339994434850881
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: putfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 04d: aload 4
      // 04f: ifnull 0ba
      // 052: sipush 30513
      // 055: ldc2_w 157082190590278975
      // 058: lload 2
      // 059: lxor
      // 05a: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: if_icmplt 124
      // 065: goto 075
      // 068: ldc2_w -74244128613093195
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/MatchException
      // 071: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 074: athrow
      // 075: aload 6
      // 077: aload 4
      // 079: ifnull 14a
      // 07c: goto 08c
      // 07f: ldc2_w -74244128613093195
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/MatchException
      // 088: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08b: athrow
      // 08c: ldc2_w -103666839620339913
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: getfield org/rusherhack/client/impl/Module_7488B7.ɔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 095: ldc2_w -102413672088589307
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09e: checkcast java/lang/Boolean
      // 0a1: ldc2_w -106100776223927889
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0aa: goto 0ba
      // 0ad: ldc2_w -74244128613093195
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/MatchException
      // 0b6: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b9: athrow
      // 0ba: ifne 148
      // 0bd: iload 1
      // 0be: ldc2_w -103389454863488223
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 0c7: sipush 2435
      // 0ca: ldc2_w 6544543484956902302
      // 0cd: lload 2
      // 0ce: lxor
      // 0cf: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: pop2
      // 0d7: iadd
      // 0d8: aload 4
      // 0da: ifnull 121
      // 0dd: goto 0ed
      // 0e0: ldc2_w -74244128613093195
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/MatchException
      // 0e9: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ec: athrow
      // 0ed: if_icmpeq 148
      // 0f0: goto 100
      // 0f3: ldc2_w -74244128613093195
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/MatchException
      // 0fc: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ff: athrow
      // 100: iload 1
      // 101: sipush 15960
      // 104: ldc2_w 3588270395282928717
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: goto 121
      // 114: ldc2_w -74244128613093195
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/MatchException
      // 11d: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 120: athrow
      // 121: if_icmpeq 148
      // 124: aload 6
      // 126: ldc2_w -104472875900238594
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 12f: ldc2_w -73216612004171091
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokeinterface java/util/Map.clear ()V 1
      // 13a: return
      // 13b: ldc2_w -74244128613093195
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast java/lang/MatchException
      // 144: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 147: athrow
      // 148: aload 6
      // 14a: aconst_null
      // 14b: aload 6
      // 14d: dup
      // 14e: iload 1
      // 14f: ldc2_w -75530350245317398
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual org/rusherhack/client/impl/Module_7488B7.ɮ (I)Ljava/util/Map;
      // 158: ldc2_w -104472875900238594
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: putfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 161: astore 10
      // 163: ldc2_w -104472875900238594
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: getfield org/rusherhack/client/impl/Module_7488B7.Ù Ljava/util/Map;
      // 16c: ldc2_w -106316603618107203
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 177: ldc2_w -75464350078347794
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 182: dup
      // 183: astore 8
      // 185: ldc2_w -104622631284166649
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 190: ifeq 240
      // 193: aload 8
      // 195: ldc2_w -104051611184857811
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a0: checkcast java/util/Map$Entry
      // 1a3: dup
      // 1a4: astore 7
      // 1a6: ldc2_w -79973084294076265
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1b1: checkcast net/minecraft/class_2338
      // 1b4: astore 0
      // 1b5: aload 7
      // 1b7: ldc2_w -77170814689037371
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1c2: checkcast net/minecraft/class_3965
      // 1c5: astore 9
      // 1c7: aload 6
      // 1c9: ldc2_w -104339994434850881
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: getfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 1d2: aload 4
      // 1d4: ifnull 206
      // 1d7: ifnull 20d
      // 1da: goto 1ea
      // 1dd: ldc2_w -74244128613093195
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast java/lang/MatchException
      // 1e6: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e9: athrow
      // 1ea: aload 0
      // 1eb: aload 9
      // 1ed: ldc2_w -76922178392993551
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokestatic it/unimi/dsi/fastutil/Pair.of (Ljava/lang/Object;Ljava/lang/Object;)Lit/unimi/dsi/fastutil/Pair;
      // 1f6: goto 206
      // 1f9: ldc2_w -74244128613093195
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: checkcast java/lang/MatchException
      // 202: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 205: athrow
      // 206: astore 10
      // 208: aload 6
      // 20a: goto 242
      // 20d: aload 9
      // 20f: ifnonnull 224
      // 212: aload 8
      // 214: goto 185
      // 217: ldc2_w -74244128613093195
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast java/lang/MatchException
      // 220: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 223: athrow
      // 224: aload 6
      // 226: aload 0
      // 227: aload 9
      // 229: ldc2_w -76922178392993551
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: invokestatic it/unimi/dsi/fastutil/Pair.of (Ljava/lang/Object;Ljava/lang/Object;)Lit/unimi/dsi/fastutil/Pair;
      // 232: ldc2_w -104339994434850881
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: putfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 23b: aload 8
      // 23d: goto 185
      // 240: aload 6
      // 242: ldc2_w -104339994434850881
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: getfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 24b: ifnonnull 25c
      // 24e: return
      // 24f: ldc2_w -74244128613093195
      // 252: lload 2
      // 253: pop2
      // 254: pop2
      // 255: checkcast java/lang/MatchException
      // 258: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25b: athrow
      // 25c: ldc2_w -88244193033391491
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 265: ldc2_w -103083271783055889
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 26e: ldc2_w -89555261554201791
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 277: ldc2_w -73929944079890886
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 280: ifeq 291
      // 283: return
      // 284: ldc2_w -74244128613093195
      // 287: lload 2
      // 288: pop2
      // 289: pop2
      // 28a: checkcast java/lang/MatchException
      // 28d: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 290: athrow
      // 291: ldc2_w -77607713502559509
      // 294: lload 2
      // 295: invokedynamic è (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w -78584059664706905
      // 29d: lload 2
      // 29e: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_89894F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: astore 8
      // 2a5: ldc2_w -88244193033391491
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ae: ldc2_w -99691218716745622
      // 2b1: lload 2
      // 2b2: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: ldc2_w -73407877349116877
      // 2ba: lload 2
      // 2bb: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: ldc2_w -88244193033391491
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c9: ldc2_w -99691218716745622
      // 2cc: lload 2
      // 2cd: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: bipush 2
      // 2d3: bipush 1
      // 2d4: dup
      // 2d5: pop2
      // 2d6: ldc2_w -80476888100073322
      // 2d9: lload 2
      // 2da: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;IJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: astore 7
      // 2e1: aload 6
      // 2e3: ldc2_w -104339994434850881
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: getfield org/rusherhack/client/impl/Module_7488B7.ɞ Lit/unimi/dsi/fastutil/Pair;
      // 2ec: ldc2_w -79290910762745607
      // 2ef: lload 2
      // 2f0: pop2
      // 2f1: pop2
      // 2f2: invokeinterface it/unimi/dsi/fastutil/Pair.right ()Ljava/lang/Object; 1
      // 2f7: checkcast net/minecraft/class_3965
      // 2fa: astore 0
      // 2fb: bipush 3
      // 2fc: bipush 2
      // 2fd: ishr
      // 2fe: bipush 1
      // 2ff: dup
      // 300: pop2
      // 301: istore 9
      // 303: aload 6
      // 305: ldc2_w -105997926481172502
      // 308: lload 2
      // 309: pop2
      // 30a: pop2
      // 30b: getfield org/rusherhack/client/impl/Module_7488B7.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 30e: ldc2_w -102413672088589307
      // 311: lload 2
      // 312: pop2
      // 313: pop2
      // 314: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 317: checkcast java/lang/Boolean
      // 31a: ldc2_w -106100776223927889
      // 31d: lload 2
      // 31e: pop2
      // 31f: pop2
      // 320: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 323: aload 4
      // 325: ifnull 865
      // 328: ifeq 831
      // 32b: goto 33b
      // 32e: ldc2_w -74244128613093195
      // 331: lload 2
      // 332: pop2
      // 333: pop2
      // 334: checkcast java/lang/MatchException
      // 337: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 33a: athrow
      // 33b: aload 6
      // 33d: ldc2_w -100316669903013791
      // 340: lload 2
      // 341: pop2
      // 342: pop2
      // 343: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 346: ldc2_w -102413672088589307
      // 349: lload 2
      // 34a: pop2
      // 34b: pop2
      // 34c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 34f: checkcast java/lang/Boolean
      // 352: ldc2_w -106100776223927889
      // 355: lload 2
      // 356: pop2
      // 357: pop2
      // 358: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 35b: aload 4
      // 35d: ifnull 865
      // 360: goto 370
      // 363: ldc2_w -74244128613093195
      // 366: lload 2
      // 367: pop2
      // 368: pop2
      // 369: checkcast java/lang/MatchException
      // 36c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 36f: athrow
      // 370: ifne 831
      // 373: goto 383
      // 376: ldc2_w -74244128613093195
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: checkcast java/lang/MatchException
      // 37f: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 382: athrow
      // 383: aload 6
      // 385: ldc2_w -89498092006720922
      // 388: lload 2
      // 389: pop2
      // 38a: pop2
      // 38b: getfield org/rusherhack/client/impl/Module_7488B7.ð Lorg/rusherhack/core/setting/EnumSetting;
      // 38e: ldc2_w -102413672088589307
      // 391: lload 2
      // 392: pop2
      // 393: pop2
      // 394: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 397: aload 4
      // 399: ifnull 3ec
      // 39c: goto 3ac
      // 39f: ldc2_w -74244128613093195
      // 3a2: lload 2
      // 3a3: pop2
      // 3a4: pop2
      // 3a5: checkcast java/lang/MatchException
      // 3a8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3ab: athrow
      // 3ac: ldc2_w -80803144401818471
      // 3af: lload 2
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: getstatic org/rusherhack/client/impl/Enum_740DAA.GRIM Lorg/rusherhack/client/impl/Enum_740DAA;
      // 3b5: if_acmpne 543
      // 3b8: goto 3c8
      // 3bb: ldc2_w -74244128613093195
      // 3be: lload 2
      // 3bf: pop2
      // 3c0: pop2
      // 3c1: checkcast java/lang/MatchException
      // 3c4: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c7: athrow
      // 3c8: aload 6
      // 3ca: ldc2_w -76404665886238448
      // 3cd: lload 2
      // 3ce: pop2
      // 3cf: pop2
      // 3d0: getfield org/rusherhack/client/impl/Module_7488B7.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d3: ldc2_w -102413672088589307
      // 3d6: lload 2
      // 3d7: pop2
      // 3d8: pop2
      // 3d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3dc: goto 3ec
      // 3df: ldc2_w -74244128613093195
      // 3e2: lload 2
      // 3e3: pop2
      // 3e4: pop2
      // 3e5: checkcast java/lang/MatchException
      // 3e8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3eb: athrow
      // 3ec: checkcast java/lang/Boolean
      // 3ef: ldc2_w -106100776223927889
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3f8: ifne 543
      // 3fb: aload 0
      // 3fc: ldc2_w -79778664336570804
      // 3ff: lload 2
      // 400: pop2
      // 401: pop2
      // 402: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 405: ldc2_w -106912057947102675
      // 408: lload 2
      // 409: pop2
      // 40a: pop2
      // 40b: invokevirtual net/minecraft/class_2338.method_46558 ()Lnet/minecraft/class_243;
      // 40e: astore 5
      // 410: aload 8
      // 412: aload 6
      // 414: aload 5
      // 416: ldc2_w -75887046009411926
      // 419: lload 2
      // 41a: pop2
      // 41b: pop2
      // 41c: checkcast net/minecraft/class_243
      // 41f: invokevirtual org/rusherhack/client/impl/Module_7488B7.Ӳ (Lnet/minecraft/class_243;)F
      // 422: fstore 11
      // 424: aload 0
      // 425: ldc2_w -79778664336570804
      // 428: lload 2
      // 429: pop2
      // 42a: pop2
      // 42b: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 42e: ldc2_w -88244193033391491
      // 431: lload 2
      // 432: pop2
      // 433: pop2
      // 434: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 437: ldc2_w -99691218716745622
      // 43a: lload 2
      // 43b: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ldc2_w -89787270473290645
      // 443: lload 2
      // 444: invokedynamic Ý (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: aload 4
      // 44b: ifnull 528
      // 44e: fload 11
      // 450: ldc2_w -79086077293990881
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: fstore 17
      // 458: fstore 16
      // 45a: astore 15
      // 45c: aload 15
      // 45e: checkcast net/minecraft/class_2338
      // 461: fload 16
      // 463: fload 17
      // 465: invokevirtual org/rusherhack/client/impl/C_89894F.Ζ (Lnet/minecraft/class_2338;FF)Lnet/minecraft/class_3965;
      // 468: ldc2_w -79457757631310058
      // 46b: lload 2
      // 46c: pop2
      // 46d: pop2
      // 46e: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 471: ldc2_w -72742142353003068
      // 474: lload 2
      // 475: pop2
      // 476: pop2
      // 477: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 47a: if_acmpeq 4eb
      // 47d: goto 48d
      // 480: ldc2_w -74244128613093195
      // 483: lload 2
      // 484: pop2
      // 485: pop2
      // 486: checkcast java/lang/MatchException
      // 489: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 48c: athrow
      // 48d: aload 8
      // 48f: ldc2_w -88244193033391491
      // 492: lload 2
      // 493: pop2
      // 494: pop2
      // 495: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 498: ldc2_w -99691218716745622
      // 49b: lload 2
      // 49c: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: ldc2_w -89787270473290645
      // 4a4: lload 2
      // 4a5: invokedynamic Ý (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4aa: fload 11
      // 4ac: aload 6
      // 4ae: ldc2_w -105374904445744478
      // 4b1: lload 2
      // 4b2: pop2
      // 4b3: pop2
      // 4b4: getfield org/rusherhack/client/impl/Module_7488B7.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // 4b7: ldc2_w -102413672088589307
      // 4ba: lload 2
      // 4bb: pop2
      // 4bc: pop2
      // 4bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c0: checkcast java/lang/Integer
      // 4c3: ldc2_w -80157486820463019
      // 4c6: lload 2
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: invokevirtual java/lang/Integer.intValue ()I
      // 4cc: i2f
      // 4cd: ldc2_w -76864679548689916
      // 4d0: lload 2
      // 4d1: pop2
      // 4d2: pop2
      // 4d3: invokevirtual org/rusherhack/client/impl/C_89894F.updateRotation (FFF)V
      // 4d6: aload 4
      // 4d8: ifnonnull 5e4
      // 4db: goto 4eb
      // 4de: ldc2_w -74244128613093195
      // 4e1: lload 2
      // 4e2: pop2
      // 4e3: pop2
      // 4e4: checkcast java/lang/MatchException
      // 4e7: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4ea: athrow
      // 4eb: aload 8
      // 4ed: aload 0
      // 4ee: ldc2_w -79778664336570804
      // 4f1: lload 2
      // 4f2: pop2
      // 4f3: pop2
      // 4f4: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 4f7: aload 6
      // 4f9: ldc2_w -105374904445744478
      // 4fc: lload 2
      // 4fd: pop2
      // 4fe: pop2
      // 4ff: getfield org/rusherhack/client/impl/Module_7488B7.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // 502: ldc2_w -102413672088589307
      // 505: lload 2
      // 506: pop2
      // 507: pop2
      // 508: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 50b: checkcast java/lang/Integer
      // 50e: ldc2_w -80157486820463019
      // 511: lload 2
      // 512: pop2
      // 513: pop2
      // 514: invokevirtual java/lang/Integer.intValue ()I
      // 517: i2f
      // 518: goto 528
      // 51b: ldc2_w -74244128613093195
      // 51e: lload 2
      // 51f: pop2
      // 520: pop2
      // 521: checkcast java/lang/MatchException
      // 524: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 527: athrow
      // 528: ldc2_w -89648694081327620
      // 52b: lload 2
      // 52c: pop2
      // 52d: pop2
      // 52e: fstore 19
      // 530: astore 18
      // 532: aload 18
      // 534: checkcast net/minecraft/class_2338
      // 537: fload 19
      // 539: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;F)V 3
      // 53e: aload 4
      // 540: ifnonnull 5e4
      // 543: aload 8
      // 545: aload 7
      // 547: aload 0
      // 548: ldc2_w -79778664336570804
      // 54b: lload 2
      // 54c: pop2
      // 54d: pop2
      // 54e: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 551: aload 6
      // 553: ldc2_w -76404665886238448
      // 556: lload 2
      // 557: pop2
      // 558: pop2
      // 559: getfield org/rusherhack/client/impl/Module_7488B7.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 55c: ldc2_w -102413672088589307
      // 55f: lload 2
      // 560: pop2
      // 561: pop2
      // 562: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 565: checkcast java/lang/Boolean
      // 568: ldc2_w -106100776223927889
      // 56b: lload 2
      // 56c: pop2
      // 56d: pop2
      // 56e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 571: ifeq 5a0
      // 574: goto 584
      // 577: ldc2_w -74244128613093195
      // 57a: lload 2
      // 57b: pop2
      // 57c: pop2
      // 57d: checkcast java/lang/MatchException
      // 580: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 583: athrow
      // 584: aload 0
      // 585: ldc2_w -74727766152500892
      // 588: lload 2
      // 589: pop2
      // 58a: pop2
      // 58b: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 58e: aload 6
      // 590: goto 5a3
      // 593: ldc2_w -74244128613093195
      // 596: lload 2
      // 597: pop2
      // 598: pop2
      // 599: checkcast java/lang/MatchException
      // 59c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 59f: athrow
      // 5a0: aconst_null
      // 5a1: aload 6
      // 5a3: ldc2_w -105374904445744478
      // 5a6: lload 2
      // 5a7: pop2
      // 5a8: pop2
      // 5a9: getfield org/rusherhack/client/impl/Module_7488B7.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // 5ac: ldc2_w -102413672088589307
      // 5af: lload 2
      // 5b0: pop2
      // 5b1: pop2
      // 5b2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5b5: checkcast java/lang/Integer
      // 5b8: ldc2_w -80157486820463019
      // 5bb: lload 2
      // 5bc: pop2
      // 5bd: pop2
      // 5be: invokevirtual java/lang/Integer.intValue ()I
      // 5c1: i2f
      // 5c2: ldc2_w -80368828810930368
      // 5c5: lload 2
      // 5c6: pop2
      // 5c7: pop2
      // 5c8: fstore 23
      // 5ca: astore 22
      // 5cc: astore 21
      // 5ce: astore 20
      // 5d0: aload 20
      // 5d2: checkcast net/minecraft/class_243
      // 5d5: aload 21
      // 5d7: checkcast net/minecraft/class_2338
      // 5da: aload 22
      // 5dc: checkcast net/minecraft/class_2350
      // 5df: fload 23
      // 5e1: invokevirtual org/rusherhack/client/impl/C_89894F.ř (Lnet/minecraft/class_243;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;F)V
      // 5e4: aload 6
      // 5e6: dup
      // 5e7: dup_x1
      // 5e8: ldc2_w -77607713502559509
      // 5eb: lload 2
      // 5ec: invokedynamic è (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f1: ldc2_w -78584059664706905
      // 5f4: lload 2
      // 5f5: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_89894F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: ldc2_w -101838097027419700
      // 5fd: lload 2
      // 5fe: pop2
      // 5ff: pop2
      // 600: getfield org/rusherhack/client/impl/C_89894F.ȁ F
      // 603: ldc2_w -102320443771908418
      // 606: lload 2
      // 607: pop2
      // 608: pop2
      // 609: putfield org/rusherhack/client/impl/Module_7488B7.Ѣ F
      // 60c: ldc2_w -77607713502559509
      // 60f: lload 2
      // 610: invokedynamic è (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 615: ldc2_w -78584059664706905
      // 618: lload 2
      // 619: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_89894F; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61e: ldc2_w -78743146794987986
      // 621: lload 2
      // 622: pop2
      // 623: pop2
      // 624: getfield org/rusherhack/client/impl/C_89894F.ѳ F
      // 627: ldc2_w -103324664175779206
      // 62a: lload 2
      // 62b: pop2
      // 62c: pop2
      // 62d: putfield org/rusherhack/client/impl/Module_7488B7.ϝ F
      // 630: ldc2_w -75988183680144489
      // 633: lload 2
      // 634: pop2
      // 635: pop2
      // 636: getfield org/rusherhack/client/impl/Module_7488B7.Լ Lorg/rusherhack/core/utils/Timer;
      // 639: ldc2_w -102885642077658184
      // 63c: lload 2
      // 63d: pop2
      // 63e: pop2
      // 63f: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 642: aload 8
      // 644: aload 0
      // 645: ldc2_w -79778664336570804
      // 648: lload 2
      // 649: pop2
      // 64a: pop2
      // 64b: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 64e: ldc2_w -72543772730563318
      // 651: lload 2
      // 652: pop2
      // 653: pop2
      // 654: checkcast net/minecraft/class_2338
      // 657: invokevirtual org/rusherhack/client/impl/C_89894F.getLookRaycast (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965;
      // 65a: dup
      // 65b: astore 5
      // 65d: ldc2_w -79457757631310058
      // 660: lload 2
      // 661: pop2
      // 662: pop2
      // 663: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 666: aload 4
      // 668: ifnull 6ab
      // 66b: ldc2_w -72742142353003068
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 674: if_acmpne 7bb
      // 677: goto 687
      // 67a: ldc2_w -74244128613093195
      // 67d: lload 2
      // 67e: pop2
      // 67f: pop2
      // 680: checkcast java/lang/MatchException
      // 683: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 686: athrow
      // 687: aload 6
      // 689: ldc2_w -100240909268472474
      // 68c: lload 2
      // 68d: pop2
      // 68e: pop2
      // 68f: getfield org/rusherhack/client/impl/Module_7488B7.ȵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 692: ldc2_w -102413672088589307
      // 695: lload 2
      // 696: pop2
      // 697: pop2
      // 698: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 69b: goto 6ab
      // 69e: ldc2_w -74244128613093195
      // 6a1: lload 2
      // 6a2: pop2
      // 6a3: pop2
      // 6a4: checkcast java/lang/MatchException
      // 6a7: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6aa: athrow
      // 6ab: checkcast java/lang/Boolean
      // 6ae: ldc2_w -106100776223927889
      // 6b1: lload 2
      // 6b2: pop2
      // 6b3: pop2
      // 6b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6b7: aload 4
      // 6b9: ifnull 7b7
      // 6bc: ifeq 797
      // 6bf: goto 6cf
      // 6c2: ldc2_w -74244128613093195
      // 6c5: lload 2
      // 6c6: pop2
      // 6c7: pop2
      // 6c8: checkcast java/lang/MatchException
      // 6cb: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6ce: athrow
      // 6cf: aload 6
      // 6d1: ldc2_w -76404665886238448
      // 6d4: lload 2
      // 6d5: pop2
      // 6d6: pop2
      // 6d7: getfield org/rusherhack/client/impl/Module_7488B7.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 6da: ldc2_w -102413672088589307
      // 6dd: lload 2
      // 6de: pop2
      // 6df: pop2
      // 6e0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6e3: checkcast java/lang/Boolean
      // 6e6: ldc2_w -106100776223927889
      // 6e9: lload 2
      // 6ea: pop2
      // 6eb: pop2
      // 6ec: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6ef: aload 4
      // 6f1: ifnull 7b7
      // 6f4: goto 704
      // 6f7: ldc2_w -74244128613093195
      // 6fa: lload 2
      // 6fb: pop2
      // 6fc: pop2
      // 6fd: checkcast java/lang/MatchException
      // 700: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 703: athrow
      // 704: ifne 797
      // 707: goto 717
      // 70a: ldc2_w -74244128613093195
      // 70d: lload 2
      // 70e: pop2
      // 70f: pop2
      // 710: checkcast java/lang/MatchException
      // 713: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 716: athrow
      // 717: aload 8
      // 719: aload 0
      // 71a: ldc2_w -79778664336570804
      // 71d: lload 2
      // 71e: pop2
      // 71f: pop2
      // 720: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 723: aload 6
      // 725: dup
      // 726: ldc2_w -102320443771908418
      // 729: lload 2
      // 72a: pop2
      // 72b: pop2
      // 72c: getfield org/rusherhack/client/impl/Module_7488B7.Ѣ F
      // 72f: swap
      // 730: ldc2_w -103324664175779206
      // 733: lload 2
      // 734: pop2
      // 735: pop2
      // 736: getfield org/rusherhack/client/impl/Module_7488B7.ϝ F
      // 739: ldc2_w -79086077293990881
      // 73c: lload 2
      // 73d: pop2
      // 73e: pop2
      // 73f: fstore 26
      // 741: fstore 25
      // 743: astore 24
      // 745: aload 24
      // 747: checkcast net/minecraft/class_2338
      // 74a: fload 25
      // 74c: fload 26
      // 74e: invokevirtual org/rusherhack/client/impl/C_89894F.Ζ (Lnet/minecraft/class_2338;FF)Lnet/minecraft/class_3965;
      // 751: dup
      // 752: astore 5
      // 754: aload 4
      // 756: ifnull 794
      // 759: ldc2_w -79457757631310058
      // 75c: lload 2
      // 75d: pop2
      // 75e: pop2
      // 75f: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 762: ldc2_w -72742142353003068
      // 765: lload 2
      // 766: pop2
      // 767: pop2
      // 768: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 76b: if_acmpne 78c
      // 76e: goto 77e
      // 771: ldc2_w -74244128613093195
      // 774: lload 2
      // 775: pop2
      // 776: pop2
      // 777: checkcast java/lang/MatchException
      // 77a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 77d: athrow
      // 77e: return
      // 77f: ldc2_w -74244128613093195
      // 782: lload 2
      // 783: pop2
      // 784: pop2
      // 785: checkcast java/lang/MatchException
      // 788: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 78b: athrow
      // 78c: bipush 1
      // 78d: dup
      // 78e: dup
      // 78f: pop2
      // 790: istore 9
      // 792: aload 5
      // 794: goto 7bd
      // 797: aload 6
      // 799: ldc2_w -100316669903013791
      // 79c: lload 2
      // 79d: pop2
      // 79e: pop2
      // 79f: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // 7a2: ldc2_w -102413672088589307
      // 7a5: lload 2
      // 7a6: pop2
      // 7a7: pop2
      // 7a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7ab: checkcast java/lang/Boolean
      // 7ae: ldc2_w -106100776223927889
      // 7b1: lload 2
      // 7b2: pop2
      // 7b3: pop2
      // 7b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7b7: ifne 7bb
      // 7ba: return
      // 7bb: aload 5
      // 7bd: ldc2_w -74727766152500892
      // 7c0: lload 2
      // 7c1: pop2
      // 7c2: pop2
      // 7c3: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 7c6: aload 4
      // 7c8: ifnull 80c
      // 7cb: aload 0
      // 7cc: ldc2_w -74727766152500892
      // 7cf: lload 2
      // 7d0: pop2
      // 7d1: pop2
      // 7d2: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 7d5: if_acmpeq 831
      // 7d8: goto 7e8
      // 7db: ldc2_w -74244128613093195
      // 7de: lload 2
      // 7df: pop2
      // 7e0: pop2
      // 7e1: checkcast java/lang/MatchException
      // 7e4: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7e7: athrow
      // 7e8: aload 6
      // 7ea: ldc2_w -76404665886238448
      // 7ed: lload 2
      // 7ee: pop2
      // 7ef: pop2
      // 7f0: getfield org/rusherhack/client/impl/Module_7488B7.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 7f3: ldc2_w -102413672088589307
      // 7f6: lload 2
      // 7f7: pop2
      // 7f8: pop2
      // 7f9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7fc: goto 80c
      // 7ff: ldc2_w -74244128613093195
      // 802: lload 2
      // 803: pop2
      // 804: pop2
      // 805: checkcast java/lang/MatchException
      // 808: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 80b: athrow
      // 80c: checkcast java/lang/Boolean
      // 80f: ldc2_w -106100776223927889
      // 812: lload 2
      // 813: pop2
      // 814: pop2
      // 815: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 818: aload 4
      // 81a: ifnull 865
      // 81d: ifeq 831
      // 820: goto 830
      // 823: ldc2_w -74244128613093195
      // 826: lload 2
      // 827: pop2
      // 828: pop2
      // 829: checkcast java/lang/MatchException
      // 82c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 82f: athrow
      // 830: return
      // 831: aload 6
      // 833: dup
      // 834: ldc2_w -75131342239091379
      // 837: lload 2
      // 838: pop2
      // 839: pop2
      // 83a: getfield org/rusherhack/client/impl/Module_7488B7.ĉ Lorg/rusherhack/core/utils/Timer;
      // 83d: swap
      // 83e: ldc2_w -100679706940543120
      // 841: lload 2
      // 842: pop2
      // 843: pop2
      // 844: getfield org/rusherhack/client/impl/Module_7488B7.ǌ Lorg/rusherhack/core/setting/NumberSetting;
      // 847: ldc2_w -102413672088589307
      // 84a: lload 2
      // 84b: pop2
      // 84c: pop2
      // 84d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 850: checkcast java/lang/Integer
      // 853: ldc2_w -80157486820463019
      // 856: lload 2
      // 857: pop2
      // 858: pop2
      // 859: invokevirtual java/lang/Integer.intValue ()I
      // 85c: ldc2_w -106667840845882356
      // 85f: lload 2
      // 860: pop2
      // 861: pop2
      // 862: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 865: ifne 869
      // 868: return
      // 869: ldc2_w -88244193033391491
      // 86c: lload 2
      // 86d: pop2
      // 86e: pop2
      // 86f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 872: ldc2_w -102232455015678354
      // 875: lload 2
      // 876: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87b: aload 0
      // 87c: ldc2_w -79778664336570804
      // 87f: lload 2
      // 880: pop2
      // 881: pop2
      // 882: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 885: ldc2_w -102763732885347600
      // 888: lload 2
      // 889: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88e: astore 5
      // 890: ldc2_w -88244193033391491
      // 893: lload 2
      // 894: pop2
      // 895: pop2
      // 896: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 899: ldc2_w -102232455015678354
      // 89c: lload 2
      // 89d: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a2: aload 0
      // 8a3: ldc2_w -79778664336570804
      // 8a6: lload 2
      // 8a7: pop2
      // 8a8: pop2
      // 8a9: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 8ac: ldc2_w -77081111927270458
      // 8af: lload 2
      // 8b0: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b5: ifnonnull 92a
      // 8b8: aload 5
      // 8ba: ldc2_w -79652816033657308
      // 8bd: lload 2
      // 8be: invokedynamic è (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c3: ldc2_w -104539753905734449
      // 8c6: lload 2
      // 8c7: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cc: aload 4
      // 8ce: ifnull 93e
      // 8d1: goto 8e1
      // 8d4: ldc2_w -74244128613093195
      // 8d7: lload 2
      // 8d8: pop2
      // 8d9: pop2
      // 8da: checkcast java/lang/MatchException
      // 8dd: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8e0: athrow
      // 8e1: ifne 92a
      // 8e4: goto 8f4
      // 8e7: ldc2_w -74244128613093195
      // 8ea: lload 2
      // 8eb: pop2
      // 8ec: pop2
      // 8ed: checkcast java/lang/MatchException
      // 8f0: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8f3: athrow
      // 8f4: aload 5
      // 8f6: ldc2_w -104123073552966668
      // 8f9: lload 2
      // 8fa: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ff: instanceof net/minecraft/class_2482
      // 902: aload 4
      // 904: ifnull 942
      // 907: goto 917
      // 90a: ldc2_w -74244128613093195
      // 90d: lload 2
      // 90e: pop2
      // 90f: pop2
      // 910: checkcast java/lang/MatchException
      // 913: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 916: athrow
      // 917: ifeq 941
      // 91a: goto 92a
      // 91d: ldc2_w -74244128613093195
      // 920: lload 2
      // 921: pop2
      // 922: pop2
      // 923: checkcast java/lang/MatchException
      // 926: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 929: athrow
      // 92a: bipush 1
      // 92b: dup
      // 92c: dup
      // 92d: pop2
      // 92e: goto 93e
      // 931: ldc2_w -74244128613093195
      // 934: lload 2
      // 935: pop2
      // 936: pop2
      // 937: checkcast java/lang/MatchException
      // 93a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 93d: athrow
      // 93e: goto 945
      // 941: bipush 0
      // 942: bipush 1
      // 943: dup
      // 944: pop2
      // 945: istore 11
      // 947: ldc2_w -101684091476535737
      // 94a: lload 2
      // 94b: pop2
      // 94c: pop2
      // 94d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 950: astore 5
      // 952: aload 6
      // 954: aload 4
      // 956: ifnull b1e
      // 959: ldc2_w -99264787482904783
      // 95c: lload 2
      // 95d: pop2
      // 95e: pop2
      // 95f: getfield org/rusherhack/client/impl/Module_7488B7.ė Lorg/rusherhack/core/setting/BooleanSetting;
      // 962: ldc2_w -102413672088589307
      // 965: lload 2
      // 966: pop2
      // 967: pop2
      // 968: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 96b: checkcast java/lang/Boolean
      // 96e: ldc2_w -106100776223927889
      // 971: lload 2
      // 972: pop2
      // 973: pop2
      // 974: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 977: ifeq b09
      // 97a: goto 98a
      // 97d: ldc2_w -74244128613093195
      // 980: lload 2
      // 981: pop2
      // 982: pop2
      // 983: checkcast java/lang/MatchException
      // 986: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 989: athrow
      // 98a: aload 5
      // 98c: ldc2_w -106690664152760678
      // 98f: lload 2
      // 990: pop2
      // 991: pop2
      // 992: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 995: aload 4
      // 997: ifnull 9d8
      // 99a: goto 9aa
      // 99d: ldc2_w -74244128613093195
      // 9a0: lload 2
      // 9a1: pop2
      // 9a2: pop2
      // 9a3: checkcast java/lang/MatchException
      // 9a6: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9a9: athrow
      // 9aa: ifeq b09
      // 9ad: goto 9bd
      // 9b0: ldc2_w -74244128613093195
      // 9b3: lload 2
      // 9b4: pop2
      // 9b5: pop2
      // 9b6: checkcast java/lang/MatchException
      // 9b9: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9bc: athrow
      // 9bd: aload 5
      // 9bf: ldc2_w -77481542335341508
      // 9c2: lload 2
      // 9c3: pop2
      // 9c4: pop2
      // 9c5: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 9c8: goto 9d8
      // 9cb: ldc2_w -74244128613093195
      // 9ce: lload 2
      // 9cf: pop2
      // 9d0: pop2
      // 9d1: checkcast java/lang/MatchException
      // 9d4: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9d7: athrow
      // 9d8: aload 4
      // 9da: ifnull a20
      // 9dd: ifne b09
      // 9e0: goto 9f0
      // 9e3: ldc2_w -74244128613093195
      // 9e6: lload 2
      // 9e7: pop2
      // 9e8: pop2
      // 9e9: checkcast java/lang/MatchException
      // 9ec: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9ef: athrow
      // 9f0: aload 6
      // 9f2: ldc2_w -78624686825659212
      // 9f5: lload 2
      // 9f6: pop2
      // 9f7: pop2
      // 9f8: getfield org/rusherhack/client/impl/Module_7488B7.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9fb: ldc2_w -102413672088589307
      // 9fe: lload 2
      // 9ff: pop2
      // a00: pop2
      // a01: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a04: checkcast java/lang/Boolean
      // a07: ldc2_w -106100776223927889
      // a0a: lload 2
      // a0b: pop2
      // a0c: pop2
      // a0d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a10: goto a20
      // a13: ldc2_w -74244128613093195
      // a16: lload 2
      // a17: pop2
      // a18: pop2
      // a19: checkcast java/lang/MatchException
      // a1c: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a1f: athrow
      // a20: aload 4
      // a22: ifnull aa9
      // a25: ifeq a62
      // a28: goto a38
      // a2b: ldc2_w -74244128613093195
      // a2e: lload 2
      // a2f: pop2
      // a30: pop2
      // a31: checkcast java/lang/MatchException
      // a34: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a37: athrow
      // a38: iload 11
      // a3a: aload 4
      // a3c: ifnull aa9
      // a3f: goto a4f
      // a42: ldc2_w -74244128613093195
      // a45: lload 2
      // a46: pop2
      // a47: pop2
      // a48: checkcast java/lang/MatchException
      // a4b: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a4e: athrow
      // a4f: ifne b09
      // a52: goto a62
      // a55: ldc2_w -74244128613093195
      // a58: lload 2
      // a59: pop2
      // a5a: pop2
      // a5b: checkcast java/lang/MatchException
      // a5e: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a61: athrow
      // a62: ldc2_w -88244193033391491
      // a65: lload 2
      // a66: pop2
      // a67: pop2
      // a68: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a6b: ldc2_w -99691218716745622
      // a6e: lload 2
      // a6f: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a74: ldc2_w 0.42
      // a77: dconst_0
      // a78: dup2_x2
      // a79: ldc2_w -105629431664600640
      // a7c: lload 2
      // a7d: invokedynamic Ý (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a82: aload 6
      // a84: ldc2_w -79892907357923294
      // a87: lload 2
      // a88: pop2
      // a89: pop2
      // a8a: getfield org/rusherhack/client/impl/Module_7488B7.Յ Lorg/rusherhack/core/utils/Timer;
      // a8d: ldc2_w 1500.0
      // a90: ldc2_w -77901459060899509
      // a93: lload 2
      // a94: pop2
      // a95: pop2
      // a96: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // a99: goto aa9
      // a9c: ldc2_w -74244128613093195
      // a9f: lload 2
      // aa0: pop2
      // aa1: pop2
      // aa2: checkcast java/lang/MatchException
      // aa5: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // aa8: athrow
      // aa9: aload 4
      // aab: ifnull b06
      // aae: ifeq b30
      // ab1: goto ac1
      // ab4: ldc2_w -74244128613093195
      // ab7: lload 2
      // ab8: pop2
      // ab9: pop2
      // aba: checkcast java/lang/MatchException
      // abd: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ac0: athrow
      // ac1: ldc2_w -88244193033391491
      // ac4: lload 2
      // ac5: pop2
      // ac6: pop2
      // ac7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // aca: ldc2_w -99691218716745622
      // acd: lload 2
      // ace: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad3: ldc2_w -0.28
      // ad6: dconst_0
      // ad7: dup2_x2
      // ad8: ldc2_w -105629431664600640
      // adb: lload 2
      // adc: invokedynamic Ý (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae1: iload 1
      // ae2: aload 6
      // ae4: ldc2_w -79892907357923294
      // ae7: lload 2
      // ae8: pop2
      // ae9: pop2
      // aea: getfield org/rusherhack/client/impl/Module_7488B7.Յ Lorg/rusherhack/core/utils/Timer;
      // aed: ldc2_w -102885642077658184
      // af0: lload 2
      // af1: pop2
      // af2: pop2
      // af3: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // af6: goto b06
      // af9: ldc2_w -74244128613093195
      // afc: lload 2
      // afd: pop2
      // afe: pop2
      // aff: checkcast java/lang/MatchException
      // b02: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b05: athrow
      // b06: goto b31
      // b09: aload 6
      // b0b: dup
      // b0c: ldc2_w -75131342239091379
      // b0f: lload 2
      // b10: pop2
      // b11: pop2
      // b12: getfield org/rusherhack/client/impl/Module_7488B7.ĉ Lorg/rusherhack/core/utils/Timer;
      // b15: ldc2_w -102885642077658184
      // b18: lload 2
      // b19: pop2
      // b1a: pop2
      // b1b: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // b1e: ldc2_w -79892907357923294
      // b21: lload 2
      // b22: pop2
      // b23: pop2
      // b24: getfield org/rusherhack/client/impl/Module_7488B7.Յ Lorg/rusherhack/core/utils/Timer;
      // b27: ldc2_w -102885642077658184
      // b2a: lload 2
      // b2b: pop2
      // b2c: pop2
      // b2d: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // b30: iload 1
      // b31: sipush 25352
      // b34: ldc2_w 5970177101094021403
      // b37: lload 2
      // b38: lxor
      // b39: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3e: bipush 1
      // b3f: dup
      // b40: pop2
      // b41: if_icmpge b5d
      // b44: ldc2_w -104878400270254575
      // b47: lload 2
      // b48: pop2
      // b49: pop2
      // b4a: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // b4d: goto b66
      // b50: ldc2_w -74244128613093195
      // b53: lload 2
      // b54: pop2
      // b55: pop2
      // b56: checkcast java/lang/MatchException
      // b59: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b5c: athrow
      // b5d: ldc2_w -74015712046290651
      // b60: lload 2
      // b61: pop2
      // b62: pop2
      // b63: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // b66: astore 5
      // b68: ldc2_w -103389454863488223
      // b6b: lload 2
      // b6c: pop2
      // b6d: pop2
      // b6e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // b71: aload 4
      // b73: ifnull bb3
      // b76: istore 11
      // b78: aload 5
      // b7a: ldc2_w -104878400270254575
      // b7d: lload 2
      // b7e: pop2
      // b7f: pop2
      // b80: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // b83: if_acmpne bb1
      // b86: iload 1
      // b87: sipush 2435
      // b8a: ldc2_w 6544543484956902302
      // b8d: lload 2
      // b8e: lxor
      // b8f: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_7488B7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b94: bipush 1
      // b95: dup
      // b96: pop2
      // b97: isub
      // b98: ldc2_w -78242595001807445
      // b9b: lload 2
      // b9c: pop2
      // b9d: pop2
      // b9e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // ba1: goto bb1
      // ba4: ldc2_w -74244128613093195
      // ba7: lload 2
      // ba8: pop2
      // ba9: pop2
      // baa: checkcast java/lang/MatchException
      // bad: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bb0: athrow
      // bb1: iload 9
      // bb3: aload 4
      // bb5: ifnull d2c
      // bb8: ifeq d0c
      // bbb: goto bcb
      // bbe: ldc2_w -74244128613093195
      // bc1: lload 2
      // bc2: pop2
      // bc3: pop2
      // bc4: checkcast java/lang/MatchException
      // bc7: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bca: athrow
      // bcb: ldc2_w -88244193033391491
      // bce: lload 2
      // bcf: pop2
      // bd0: pop2
      // bd1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // bd4: ldc2_w -99691218716745622
      // bd7: lload 2
      // bd8: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdd: ldc2_w -89953326788465380
      // be0: lload 2
      // be1: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be6: new net/minecraft/class_2828$class_2830
      // be9: dup
      // bea: ldc2_w -88244193033391491
      // bed: lload 2
      // bee: pop2
      // bef: pop2
      // bf0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // bf3: ldc2_w -99691218716745622
      // bf6: lload 2
      // bf7: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bfc: ldc2_w -77465104514910640
      // bff: lload 2
      // c00: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c05: ldc2_w -88244193033391491
      // c08: lload 2
      // c09: pop2
      // c0a: pop2
      // c0b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c0e: ldc2_w -99691218716745622
      // c11: lload 2
      // c12: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c17: ldc2_w -79164619348014075
      // c1a: lload 2
      // c1b: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c20: ldc2_w -88244193033391491
      // c23: lload 2
      // c24: pop2
      // c25: pop2
      // c26: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c29: ldc2_w -99691218716745622
      // c2c: lload 2
      // c2d: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c32: ldc2_w -106582779832975710
      // c35: lload 2
      // c36: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3b: aload 6
      // c3d: dup
      // c3e: ldc2_w -102320443771908418
      // c41: lload 2
      // c42: pop2
      // c43: pop2
      // c44: getfield org/rusherhack/client/impl/Module_7488B7.Ѣ F
      // c47: swap
      // c48: ldc2_w -103324664175779206
      // c4b: lload 2
      // c4c: pop2
      // c4d: pop2
      // c4e: getfield org/rusherhack/client/impl/Module_7488B7.ϝ F
      // c51: ldc2_w -88244193033391491
      // c54: lload 2
      // c55: pop2
      // c56: pop2
      // c57: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c5a: ldc2_w -99691218716745622
      // c5d: lload 2
      // c5e: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c63: ldc2_w -77993068014558739
      // c66: lload 2
      // c67: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6c: ldc2_w -88244193033391491
      // c6f: lload 2
      // c70: pop2
      // c71: pop2
      // c72: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c75: ldc2_w -99691218716745622
      // c78: lload 2
      // c79: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7e: ldc2_w -99759876566106052
      // c81: lload 2
      // c82: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c87: invokespecial net/minecraft/class_2828$class_2830.<init> (DDDFFZZ)V
      // c8a: ldc2_w -101164155045141600
      // c8d: lload 2
      // c8e: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c93: ldc2_w -88244193033391491
      // c96: lload 2
      // c97: pop2
      // c98: pop2
      // c99: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c9c: ldc2_w -102269058643673297
      // c9f: lload 2
      // ca0: pop2
      // ca1: pop2
      // ca2: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // ca5: checkcast org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode
      // ca8: ldc2_w -100801995624825199
      // cab: lload 2
      // cac: pop2
      // cad: pop2
      // cae: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem ()V 1
      // cb3: ldc2_w -88244193033391491
      // cb6: lload 2
      // cb7: pop2
      // cb8: pop2
      // cb9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // cbc: ldc2_w -99691218716745622
      // cbf: lload 2
      // cc0: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc5: ldc2_w -89953326788465380
      // cc8: lload 2
      // cc9: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cce: new net/minecraft/class_2886
      // cd1: dup
      // cd2: aload 5
      // cd4: bipush 2
      // cd5: bipush 5
      // cd6: iand
      // cd7: bipush 1
      // cd8: dup
      // cd9: pop2
      // cda: aload 6
      // cdc: dup
      // cdd: ldc2_w -102320443771908418
      // ce0: lload 2
      // ce1: pop2
      // ce2: pop2
      // ce3: getfield org/rusherhack/client/impl/Module_7488B7.Ѣ F
      // ce6: swap
      // ce7: ldc2_w -103324664175779206
      // cea: lload 2
      // ceb: pop2
      // cec: pop2
      // ced: getfield org/rusherhack/client/impl/Module_7488B7.ϝ F
      // cf0: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // cf3: ldc2_w -101164155045141600
      // cf6: lload 2
      // cf7: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfc: goto d0c
      // cff: ldc2_w -74244128613093195
      // d02: lload 2
      // d03: pop2
      // d04: pop2
      // d05: checkcast java/lang/MatchException
      // d08: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d0b: athrow
      // d0c: aload 6
      // d0e: ldc2_w -100316669903013791
      // d11: lload 2
      // d12: pop2
      // d13: pop2
      // d14: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // d17: ldc2_w -102413672088589307
      // d1a: lload 2
      // d1b: pop2
      // d1c: pop2
      // d1d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // d20: checkcast java/lang/Boolean
      // d23: ldc2_w -106100776223927889
      // d26: lload 2
      // d27: pop2
      // d28: pop2
      // d29: invokevirtual java/lang/Boolean.booleanValue ()Z
      // d2c: aload 4
      // d2e: ifnull de7
      // d31: ifeq d66
      // d34: goto d44
      // d37: ldc2_w -74244128613093195
      // d3a: lload 2
      // d3b: pop2
      // d3c: pop2
      // d3d: checkcast java/lang/MatchException
      // d40: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d43: athrow
      // d44: ldc2_w -73642264229859479
      // d47: lload 2
      // d48: pop2
      // d49: pop2
      // d4a: getstatic org/rusherhack/client/impl/Module_E4D625.D Lorg/rusherhack/client/impl/Module_E4D625;
      // d4d: ldc2_w -105567185985692951
      // d50: lload 2
      // d51: pop2
      // d52: pop2
      // d53: invokevirtual org/rusherhack/client/impl/Module_E4D625.Ӧ ()V
      // d56: goto d66
      // d59: ldc2_w -74244128613093195
      // d5c: lload 2
      // d5d: pop2
      // d5e: pop2
      // d5f: checkcast java/lang/MatchException
      // d62: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d65: athrow
      // d66: aload 0
      // d67: aload 5
      // d69: bipush 3
      // d6a: bipush 5
      // d6b: iand
      // d6c: dup
      // d6d: dup
      // d6e: pop2
      // d6f: ldc2_w -105021454331019718
      // d72: lload 2
      // d73: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_7488B7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d78: aload 6
      // d7a: ldc2_w -89862750086355273
      // d7d: lload 2
      // d7e: pop2
      // d7f: pop2
      // d80: getfield org/rusherhack/client/impl/Module_7488B7.ռ Ljava/util/WeakHashMap;
      // d83: iload 1
      // d84: ldc2_w -101344524467213177
      // d87: lload 2
      // d88: pop2
      // d89: pop2
      // d8a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // d8d: ldc2_w -89178510984529547
      // d90: lload 2
      // d91: pop2
      // d92: pop2
      // d93: invokestatic java/lang/System.currentTimeMillis ()J
      // d96: ldc2_w -75391460613780743
      // d99: lload 2
      // d9a: pop2
      // d9b: pop2
      // d9c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d9f: ldc2_w -106878089946451652
      // da2: lload 2
      // da3: pop2
      // da4: pop2
      // da5: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // da8: aload 6
      // daa: aload 0
      // dab: ldc2_w -74727766152500892
      // dae: lload 2
      // daf: pop2
      // db0: pop2
      // db1: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // db4: ldc2_w -77232038757842526
      // db7: lload 2
      // db8: pop2
      // db9: pop2
      // dba: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // dbd: ldc2_w -103130878247085242
      // dc0: lload 2
      // dc1: pop2
      // dc2: pop2
      // dc3: putfield org/rusherhack/client/impl/Module_7488B7.Ҁ Lnet/minecraft/class_2350;
      // dc6: pop2
      // dc7: aload 6
      // dc9: ldc2_w -80520442955920734
      // dcc: lload 2
      // dcd: pop2
      // dce: pop2
      // dcf: getfield org/rusherhack/client/impl/Module_7488B7.ƀ Lorg/rusherhack/core/setting/BooleanSetting;
      // dd2: ldc2_w -102413672088589307
      // dd5: lload 2
      // dd6: pop2
      // dd7: pop2
      // dd8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // ddb: checkcast java/lang/Boolean
      // dde: ldc2_w -106100776223927889
      // de1: lload 2
      // de2: pop2
      // de3: pop2
      // de4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // de7: aload 4
      // de9: ifnull e3a
      // dec: ifeq e1a
      // def: goto dff
      // df2: ldc2_w -74244128613093195
      // df5: lload 2
      // df6: pop2
      // df7: pop2
      // df8: checkcast java/lang/MatchException
      // dfb: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // dfe: athrow
      // dff: iload 11
      // e01: ldc2_w -78242595001807445
      // e04: lload 2
      // e05: pop2
      // e06: pop2
      // e07: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // e0a: goto e1a
      // e0d: ldc2_w -74244128613093195
      // e10: lload 2
      // e11: pop2
      // e12: pop2
      // e13: checkcast java/lang/MatchException
      // e16: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e19: athrow
      // e1a: aload 6
      // e1c: ldc2_w -105997926481172502
      // e1f: lload 2
      // e20: pop2
      // e21: pop2
      // e22: getfield org/rusherhack/client/impl/Module_7488B7.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // e25: ldc2_w -102413672088589307
      // e28: lload 2
      // e29: pop2
      // e2a: pop2
      // e2b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // e2e: checkcast java/lang/Boolean
      // e31: ldc2_w -106100776223927889
      // e34: lload 2
      // e35: pop2
      // e36: pop2
      // e37: invokevirtual java/lang/Boolean.booleanValue ()Z
      // e3a: aload 4
      // e3c: ifnull e82
      // e3f: ifeq ff7
      // e42: goto e52
      // e45: ldc2_w -74244128613093195
      // e48: lload 2
      // e49: pop2
      // e4a: pop2
      // e4b: checkcast java/lang/MatchException
      // e4e: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e51: athrow
      // e52: aload 6
      // e54: ldc2_w -100240909268472474
      // e57: lload 2
      // e58: pop2
      // e59: pop2
      // e5a: getfield org/rusherhack/client/impl/Module_7488B7.ȵ Lorg/rusherhack/core/setting/BooleanSetting;
      // e5d: ldc2_w -102413672088589307
      // e60: lload 2
      // e61: pop2
      // e62: pop2
      // e63: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // e66: checkcast java/lang/Boolean
      // e69: ldc2_w -106100776223927889
      // e6c: lload 2
      // e6d: pop2
      // e6e: pop2
      // e6f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // e72: goto e82
      // e75: ldc2_w -74244128613093195
      // e78: lload 2
      // e79: pop2
      // e7a: pop2
      // e7b: checkcast java/lang/MatchException
      // e7e: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e81: athrow
      // e82: ifne ff7
      // e85: aload 10
      // e87: aload 4
      // e89: ifnull ecc
      // e8c: goto e9c
      // e8f: ldc2_w -74244128613093195
      // e92: lload 2
      // e93: pop2
      // e94: pop2
      // e95: checkcast java/lang/MatchException
      // e98: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e9b: athrow
      // e9c: ifnull ff7
      // e9f: goto eaf
      // ea2: ldc2_w -74244128613093195
      // ea5: lload 2
      // ea6: pop2
      // ea7: pop2
      // ea8: checkcast java/lang/MatchException
      // eab: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // eae: athrow
      // eaf: aload 10
      // eb1: ldc2_w -75697493641309156
      // eb4: lload 2
      // eb5: pop2
      // eb6: pop2
      // eb7: invokeinterface it/unimi/dsi/fastutil/Pair.second ()Ljava/lang/Object; 1
      // ebc: goto ecc
      // ebf: ldc2_w -74244128613093195
      // ec2: lload 2
      // ec3: pop2
      // ec4: pop2
      // ec5: checkcast java/lang/MatchException
      // ec8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ecb: athrow
      // ecc: aload 4
      // ece: ifnull f08
      // ed1: ifnull ff7
      // ed4: goto ee4
      // ed7: ldc2_w -74244128613093195
      // eda: lload 2
      // edb: pop2
      // edc: pop2
      // edd: checkcast java/lang/MatchException
      // ee0: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ee3: athrow
      // ee4: aload 6
      // ee6: ldc2_w -100316669903013791
      // ee9: lload 2
      // eea: pop2
      // eeb: pop2
      // eec: getfield org/rusherhack/client/impl/Module_7488B7.Ã Lorg/rusherhack/core/setting/BooleanSetting;
      // eef: ldc2_w -102413672088589307
      // ef2: lload 2
      // ef3: pop2
      // ef4: pop2
      // ef5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // ef8: goto f08
      // efb: ldc2_w -74244128613093195
      // efe: lload 2
      // eff: pop2
      // f00: pop2
      // f01: checkcast java/lang/MatchException
      // f04: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // f07: athrow
      // f08: checkcast java/lang/Boolean
      // f0b: aload 4
      // f0d: ifnull f5a
      // f10: ldc2_w -106100776223927889
      // f13: lload 2
      // f14: pop2
      // f15: pop2
      // f16: invokevirtual java/lang/Boolean.booleanValue ()Z
      // f19: ifne ff7
      // f1c: goto f2c
      // f1f: ldc2_w -74244128613093195
      // f22: lload 2
      // f23: pop2
      // f24: pop2
      // f25: checkcast java/lang/MatchException
      // f28: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // f2b: athrow
      // f2c: aload 10
      // f2e: ldc2_w -75851604485231729
      // f31: lload 2
      // f32: pop2
      // f33: pop2
      // f34: invokeinterface it/unimi/dsi/fastutil/Pair.first ()Ljava/lang/Object; 1
      // f39: checkcast net/minecraft/class_2338
      // f3c: pop
      // f3d: aload 10
      // f3f: ldc2_w -75697493641309156
      // f42: lload 2
      // f43: pop2
      // f44: pop2
      // f45: invokeinterface it/unimi/dsi/fastutil/Pair.second ()Ljava/lang/Object; 1
      // f4a: goto f5a
      // f4d: ldc2_w -74244128613093195
      // f50: lload 2
      // f51: pop2
      // f52: pop2
      // f53: checkcast java/lang/MatchException
      // f56: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // f59: athrow
      // f5a: checkcast net/minecraft/class_3965
      // f5d: astore 1
      // f5e: aload 7
      // f60: aload 1
      // f61: dup
      // f62: ldc2_w -80238068228703923
      // f65: lload 2
      // f66: pop2
      // f67: pop2
      // f68: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // f6b: ldc2_w -88128402515866892
      // f6e: lload 2
      // f6f: pop2
      // f70: pop2
      // f71: putstatic org/rusherhack/client/impl/Module_14C56F.ц Lnet/minecraft/class_243;
      // f74: ldc2_w -80238068228703923
      // f77: lload 2
      // f78: pop2
      // f79: pop2
      // f7a: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // f7d: ldc2_w -78862758589753283
      // f80: lload 2
      // f81: pop2
      // f82: pop2
      // f83: astore 28
      // f85: astore 27
      // f87: aload 27
      // f89: checkcast net/minecraft/class_243
      // f8c: aload 28
      // f8e: checkcast net/minecraft/class_243
      // f91: invokestatic org/rusherhack/client/api/utils/RotationUtils.getRotations (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)[F
      // f94: astore 1
      // f95: aload 8
      // f97: aload 6
      // f99: aload 1
      // f9a: dup_x1
      // f9b: bipush 5
      // f9c: bipush 2
      // f9d: ishr
      // f9e: aload 6
      // fa0: aload 1
      // fa1: bipush 3
      // fa2: bipush 2
      // fa3: ishr
      // fa4: bipush 1
      // fa5: dup
      // fa6: pop2
      // fa7: faload
      // fa8: ldc2_w -102320443771908418
      // fab: lload 2
      // fac: pop2
      // fad: pop2
      // fae: putfield org/rusherhack/client/impl/Module_7488B7.Ѣ F
      // fb1: bipush 1
      // fb2: dup
      // fb3: pop2
      // fb4: faload
      // fb5: ldc2_w -103324664175779206
      // fb8: lload 2
      // fb9: pop2
      // fba: pop2
      // fbb: putfield org/rusherhack/client/impl/Module_7488B7.ϝ F
      // fbe: bipush 3
      // fbf: bipush 3
      // fc0: ixor
      // fc1: bipush 1
      // fc2: dup
      // fc3: pop2
      // fc4: faload
      // fc5: aload 1
      // fc6: bipush 3
      // fc7: bipush 1
      // fc8: ishr
      // fc9: dup
      // fca: dup
      // fcb: pop2
      // fcc: faload
      // fcd: aload 6
      // fcf: ldc2_w -105374904445744478
      // fd2: lload 2
      // fd3: pop2
      // fd4: pop2
      // fd5: getfield org/rusherhack/client/impl/Module_7488B7.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // fd8: ldc2_w -102413672088589307
      // fdb: lload 2
      // fdc: pop2
      // fdd: pop2
      // fde: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // fe1: checkcast java/lang/Integer
      // fe4: ldc2_w -80157486820463019
      // fe7: lload 2
      // fe8: pop2
      // fe9: pop2
      // fea: invokevirtual java/lang/Integer.intValue ()I
      // fed: i2f
      // fee: ldc2_w -76864679548689916
      // ff1: lload 2
      // ff2: pop2
      // ff3: pop2
      // ff4: invokevirtual org/rusherhack/client/impl/C_89894F.updateRotation (FFF)V
      // ff7: return
   }

   @Subscribe
   private void ɒ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7488B7.a J
      // 003: ldc2_w 27828952923161
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3688764286617703444
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -3691584923547495620
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnull 04e
      // 027: instanceof net/minecraft/class_2653
      // 02a: ifeq 057
      // 02d: goto 03d
      // 030: ldc2_w -3690866948092165494
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/MatchException
      // 039: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -3690866948092165494
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/MatchException
      // 04a: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2653
      // 051: dup
      // 052: astore 5
      // 054: goto 058
      // 057: return
      // 058: ldc2_w -3687870228432190817
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual net/minecraft/class_2653.method_11450 ()I
      // 061: istore 0
      // 062: aload 6
      // 064: ldc2_w -3674958163494890360
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getfield org/rusherhack/client/impl/Module_7488B7.ռ Ljava/util/WeakHashMap;
      // 06d: iload 0
      // 06e: ldc2_w -3699530097043939656
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: aload 4
      // 079: ifnull 0bd
      // 07c: ldc2_w -3697998929302362878
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual java/util/WeakHashMap.containsKey (Ljava/lang/Object;)Z
      // 085: ifeq 13c
      // 088: goto 098
      // 08b: ldc2_w -3690866948092165494
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/MatchException
      // 094: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 097: athrow
      // 098: aload 6
      // 09a: ldc2_w -3674958163494890360
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_7488B7.ռ Ljava/util/WeakHashMap;
      // 0a3: iload 0
      // 0a4: ldc2_w -3699530097043939656
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad: goto 0bd
      // 0b0: ldc2_w -3690866948092165494
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/MatchException
      // 0b9: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bc: athrow
      // 0bd: ldc2_w -3693082292714224262
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual java/util/WeakHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c6: checkcast java/lang/Long
      // 0c9: ldc2_w -3700243278420686966
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual java/lang/Long.longValue ()J
      // 0d2: lstore 7
      // 0d4: aload 4
      // 0d6: ifnull 11c
      // 0d9: ldc2_w -3675922636429587638
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e2: lload 7
      // 0e4: lsub
      // 0e5: getstatic org/rusherhack/client/impl/Module_7488B7.j J
      // 0e8: lcmp
      // 0e9: ifgt 11d
      // 0ec: goto 0fc
      // 0ef: ldc2_w -3690866948092165494
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/MatchException
      // 0f8: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fb: athrow
      // 0fc: aload 1
      // 0fd: bipush 2
      // 0fe: bipush 3
      // 0ff: ixor
      // 100: dup
      // 101: dup
      // 102: pop2
      // 103: ldc2_w -3700386558104322854
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 10c: goto 11c
      // 10f: ldc2_w -3690866948092165494
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/MatchException
      // 118: invokestatic org/rusherhack/client/impl/Module_7488B7.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11b: athrow
      // 11c: return
      // 11d: aload 6
      // 11f: ldc2_w -3674958163494890360
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: getfield org/rusherhack/client/impl/Module_7488B7.ռ Ljava/util/WeakHashMap;
      // 128: iload 0
      // 129: ldc2_w -3699530097043939656
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: ldc2_w -3685345822977957103
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: invokevirtual java/util/WeakHashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 13b: pop
      // 13c: return
   }

   static {
      b();
      long var16 = a ^ 4291026746312L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[57];
      int var23 = 0;
      String var22 = ".è´!û\u0002\u007fB|H\u0013cy\u009dU¬U\u009brÊ\u008ec<I\u0012üþÇcm`\u0002\u0010tÔ^«Ð\u00034\u001a\\\u0082\u0015\\±Û+\\0\u0081ì\u0095¨\u008bR\u0087\u0087\u000fC}\u0015xZÔ eÊÝMÕ\u001a:R~îq&¬?²\u0081«JÚ>\u001b\\\u009fyc÷\u009b\"_a~0(yâ\u0010n®inM¢\u009bßEÉZ\u0090è\u0091Çó\u0099\t\rg\u009cro\bW\u0095e\u0017\u0087\u0087yÊÌô\u008b  HþÈÒ\u001d³^¯>%Ó\t*Ò¡{|ÊïTNh\u0016®ó.½¯Bú\u0007ù\u009aQ®ÙÞ\u009cÕ½\u0092ø×\f¡¦\u001exc-\bîÎ`U¥{=µ\u0086/ì\u0090\u0096îªX\u0097óª\u008eE¸\u0018Ä%u\r\u0010ð4=3ô7ëäÉÅC°[ªH¸D[þ@³B>\b\u001ee}lÐêïï=F%\"n\u001d×i4Û\u0097´èSD>n¼\u0081æ\u0098_;¤îz6{ðìç7VåÈ\u0080êk\u00844Oa\u008f\u00adª\u009fÌ{Âºv\u0007\u0010\u0000\u0088\u001a9íd\u0003ã\u0094.+ÿUM\u008c\u0093\u0010¡\u0012Ø´\u0099¢\u0097Ù\u009a\u0097´ª\u0013\u0099\u0004B@UãNSD\u0015.6\u0005o© |\u0093\u0019¦ù¦8Lëí`\u00ad\u0095x6ô\u0087·§C.\u0010\u0015¡\u00ad\u0015Vä\u000e\u009fÞäÇÔ\fN\u0013\u0084\u009apD\u001cVg<®YÀq\u0011ðH\u0018©c¯£;\u009fõ¢S\u0006\u009fÿµÜàrZ®^\u0005¼\u009a}:8cªý\u0006 ÔfÜ\u0014\"$4\u0085\u001d\u00928x%aÛoij`÷\u0017?¨n\n±\u0096fJ½©å\"`\fÝ\bSBÑ\u008d\u0007êùýsõ\"lwäH\u0092î÷\fqÃ\u0082\u0087¨ªàñ\u0018Ú\u0083µ¢\u0089HDøhG¶ØÆ{&â(òð3Æ\u0018àË\u0085\u001c2¯ß£\u008d\u0015<§à\u000frË\u0017Fè7 \u0019à#ß\u009bQ?°n\u001cÝb\u008f´1\u008f `hÿfúÅðRÔFwµ5õ$/b)¿¹¤Q¸»V9¾=E>\u008d\u009a ÊP\u008f1³$\u0086Ù\\vX ¸qç>\u001dº7{Ì\u0084v·?1-5éfªü\u0080çÅC¢\u0001[\u0088\u008eî<G¾¥\f\u0080\u008f±ØAs°\t\r;í\u0017$:O\nÎò\u0097M\u0098ý\n\u0015Ð!EÍäýÐ6D\u0088ÿ'\u0004,¢ÞYiâ/GR%\u009cü\u0003ye\u0097À[\u0094BUÙ\u000eÅ\u009cXÄ)Ó/¬\u0083´\u0017½\u008c\u009e\tÙ\u008f\u009eëXN\u0094\"f\u0002\u0002s¹ü#ë\u0099J\u0019¼éÕ\u0019À\u009bÐîÁ\tâVÙ/}þÎæA@\u0010ú\u000e¿Ú^ÜíÃ\u0080\u0087PÍì-\u0091\u0015\u0018X*Ï3Qý\u007f\tíðf\u0094ÔÔ\r)\u0099²\u0001vc\u00186\u008c zùç\u0016±\u009am\u0018]ü[DõD\u009b\"\u0080«Ê\u0002À¹Y¦×^ie6Dð6 ª\u001a Yvº²X\u001c\r:æ¤Ø\u0081ÌÜ\u0085Ö\u0004\u000eßçi\u0088\u000bÈ<Hw\u008a\u007fXIÚïÔÍÕ<\u009c\u008e\u0087X@ùy\u007fÃý\u009d\u0087Ú«\ré\u0095>!9ÑhP\u009f\u00830ÙK\u008eð½Å¬Ð8c\u0002»Ø0\bPô¯\u001f3½®<Ý`3 vâïZ9QÚ<û6·/\u008cõä\u009dÔË\u0013ñ\u0002\"\u0084<R\u0084Ì\u009f`\u0011äpqä\u009eÊ\u000bâa\u0086ü¶î\u000b}Ú=.\u0006¾Új\u0015Í\u001arå?õ\u0001\u007f\u0092ïÍ·¿Ë \u000b\u0001îìd%W.\u0016!\u009bUEû¹\nÎçWm@ôæâÏ.\u001c\u0085³§þWûË\u0080¨g¼UÄZ[\u009aM¬Ñ\u007f\"\"\u0002s\u0094:Û\u0090\t³ \u0085kZ{xôGk\u0000\u0004\b\u001cñ?ÕÕðÐy\u00064óµíÄ-ÃÐ#k°é\u0018\u0007ÎJ£Ù\u0018Xú\u0016XÐ¡\u0097PÊå ^#\u008eÄ¾ñi\u0010\u0098\u0016ãÊèºO\u0080¼ïXcýÂ\t\u000e\u0018~kTÈÞ\u0017\u001a~\u009eê\u0081\u009b-ä\u000eú´{å\u0086\u0019ë³g\u0010²øõ\u0093WTW\u0005è)\u009a\u0006ÊØ%MX©ÍÍ\u009dç|Ò«Ó\u0088['ÜmèÚ\u0098W\u00adò6úþ'~\u0018£\u0011Þ\u008d-\u0097x}£\u001f\u008ar\u009eR6W\u00856xLâÌJí/Ã«\u009f\u009c*\u0011í\u001eD´ãú\u0084Î\u00847\fð¬\u001fáÊä\u0016Ãs\u0084\u0019\u0007\u0017\u0093\u0095\u0092Ø[\u0001:\u0010\u009f\u00ad(ùí}&Ë±¾\u0004-Lø\u0013¦\u0010»æê¸Ã8n\u009f\u0000rþkëâ}ö0¾3=\u001dô%=\u0014\u0098ý\u0090«YÈÐ¸\u0001õ*Ê\u001e\u00132¢\u0092£õ0Ø-O\u009f\u0013Ó?\u008d\u0092&eXH\u00adÁ¡WL\u00138@a ßIÉìg\\é?\fE'ÎÛ\u0084\u0016\u0016\u008f_\u0087\u009b±;/;®J8¸\u001b\u000fS~ºã\u007fhí8+\u0096ÕÝ¡Å'\u000bj\u0081î\u001bÆóèT)Y¯\u0087UÒ\u0014\u0014\u00186#óRí\u0098Øà\u009c¯Fðì,¥{%\u0091\u0012p\u009bô(s\u0010\\É\r¼\u00adµ²õÚ¨i¼:\u008b\u008eÿ\u0010Ðàb\n5Pk\"\u0087\u001d\b\u0004¢´$v0w.Ö¶Â¶#\u0096çHdì{\u0002ð\u008fæ:0x£ÏÞßØ\u009fR5Ó±¸9ET\u0006\u0011~Ku?ì2\u0012¥ÂÛRe(7ÏcLS\u0005ËóP=À»\u0000X\u00adþ\u0080ß±LQZ¶då\u0012I¹´JÁ|·ñ÷\u0094\u0005îàB(Â\u0002¶V\u0091±\u001e[¾³\u008aI\u001d\u0019\u001fÖò¬\u0083û\u0088Cü\\Ó\u0099»\u0093/\u0086Î·Îî\u0003,òM\u0016i\u00109K¬½UÑ+K\tæ\u009bÉ8R\u0014å q\u0095æÂ4\u008cÕ\u0016j\u0094,\u008c\u009d2#³¡ì\u0093dB`.B\u001d´Ee\u0096ÀA\u0096\u0010\u009eG¦\u0016«\u0098g[È\u0005\u0081\t\u009bÙãà\u0018Qª\u0092^pðÝéï\u00adÀXéFQy\u0086ÈK\u001c§\u0085\u0003\u001d\u0010)Àÿ\u0085\u001eÖõÁ+oî\u0095>ú\t\u0015 a\u0000ÞSg\u008d\u008bm\u0080w·ÉÔË\u0090g \u009bó\t\u008e¹x\u0012ø\u008dYÛÄC\u0086\" \n\u0018Áoã4åkÕ*K\u0086D* \u0085d\n/e\\³,öÈ~vy->=]\u0010*`/U¿×\u00137n#DøRÀö¡0@\u000fû\\\u0090¶\u0018dÃc.\u0015]\u000e\u0093(@\u0087üÀ4î\nÜFR\u0094;o°\\j°!\u0085ÈÂ\u009f\nlvÉ8.îní#\u00108\u0019µ9H'?\bå(Ñ\u009d\u008aêÎ\u000e \u0012ÒÒ\u009a¼[£[ó\u0092£æxS\u0015c\u0096,\b×\u0018\u000e\u0091*!\u008ch]XX\u008dP\u0010j@RM\u001e\u0000\u0097al~\u0089\u0001kÃôX\u0018\u00ad1ß\u0089Ã\bgk\u0097LÿK8\"¾&·ïM&Ë¬gé \u0013õI¦-«Úu\u001bþ`$¬\u0089ºn©¨@ü\u0019Æ/Tß L(yðL\u0001Hå\u0099h\u001fB©ô>%«¶Ùó-óL8\u008chÉZV&\u0094âÈ\u0006(ÿ>\"¸\u0083\u0092¬\u0090 ¢\u009b\u008bñKLÛ¿Î\u0001\f\u0081\u001d\u0091ñ\u000f/1\u007fò\u0012PEC\u0017 ud`\u0081~\u001cÒÌ\u000f\u0010nA\u008eïÒä*\u00070Ð*\u001b\u0010\u0082É:\u0010\u0013v\u009d1\u0004eÛë0\u0086\u001bÞH5ºµ";
      int var24 = ".è´!û\u0002\u007fB|H\u0013cy\u009dU¬U\u009brÊ\u008ec<I\u0012üþÇcm`\u0002\u0010tÔ^«Ð\u00034\u001a\\\u0082\u0015\\±Û+\\0\u0081ì\u0095¨\u008bR\u0087\u0087\u000fC}\u0015xZÔ eÊÝMÕ\u001a:R~îq&¬?²\u0081«JÚ>\u001b\\\u009fyc÷\u009b\"_a~0(yâ\u0010n®inM¢\u009bßEÉZ\u0090è\u0091Çó\u0099\t\rg\u009cro\bW\u0095e\u0017\u0087\u0087yÊÌô\u008b  HþÈÒ\u001d³^¯>%Ó\t*Ò¡{|ÊïTNh\u0016®ó.½¯Bú\u0007ù\u009aQ®ÙÞ\u009cÕ½\u0092ø×\f¡¦\u001exc-\bîÎ`U¥{=µ\u0086/ì\u0090\u0096îªX\u0097óª\u008eE¸\u0018Ä%u\r\u0010ð4=3ô7ëäÉÅC°[ªH¸D[þ@³B>\b\u001ee}lÐêïï=F%\"n\u001d×i4Û\u0097´èSD>n¼\u0081æ\u0098_;¤îz6{ðìç7VåÈ\u0080êk\u00844Oa\u008f\u00adª\u009fÌ{Âºv\u0007\u0010\u0000\u0088\u001a9íd\u0003ã\u0094.+ÿUM\u008c\u0093\u0010¡\u0012Ø´\u0099¢\u0097Ù\u009a\u0097´ª\u0013\u0099\u0004B@UãNSD\u0015.6\u0005o© |\u0093\u0019¦ù¦8Lëí`\u00ad\u0095x6ô\u0087·§C.\u0010\u0015¡\u00ad\u0015Vä\u000e\u009fÞäÇÔ\fN\u0013\u0084\u009apD\u001cVg<®YÀq\u0011ðH\u0018©c¯£;\u009fõ¢S\u0006\u009fÿµÜàrZ®^\u0005¼\u009a}:8cªý\u0006 ÔfÜ\u0014\"$4\u0085\u001d\u00928x%aÛoij`÷\u0017?¨n\n±\u0096fJ½©å\"`\fÝ\bSBÑ\u008d\u0007êùýsõ\"lwäH\u0092î÷\fqÃ\u0082\u0087¨ªàñ\u0018Ú\u0083µ¢\u0089HDøhG¶ØÆ{&â(òð3Æ\u0018àË\u0085\u001c2¯ß£\u008d\u0015<§à\u000frË\u0017Fè7 \u0019à#ß\u009bQ?°n\u001cÝb\u008f´1\u008f `hÿfúÅðRÔFwµ5õ$/b)¿¹¤Q¸»V9¾=E>\u008d\u009a ÊP\u008f1³$\u0086Ù\\vX ¸qç>\u001dº7{Ì\u0084v·?1-5éfªü\u0080çÅC¢\u0001[\u0088\u008eî<G¾¥\f\u0080\u008f±ØAs°\t\r;í\u0017$:O\nÎò\u0097M\u0098ý\n\u0015Ð!EÍäýÐ6D\u0088ÿ'\u0004,¢ÞYiâ/GR%\u009cü\u0003ye\u0097À[\u0094BUÙ\u000eÅ\u009cXÄ)Ó/¬\u0083´\u0017½\u008c\u009e\tÙ\u008f\u009eëXN\u0094\"f\u0002\u0002s¹ü#ë\u0099J\u0019¼éÕ\u0019À\u009bÐîÁ\tâVÙ/}þÎæA@\u0010ú\u000e¿Ú^ÜíÃ\u0080\u0087PÍì-\u0091\u0015\u0018X*Ï3Qý\u007f\tíðf\u0094ÔÔ\r)\u0099²\u0001vc\u00186\u008c zùç\u0016±\u009am\u0018]ü[DõD\u009b\"\u0080«Ê\u0002À¹Y¦×^ie6Dð6 ª\u001a Yvº²X\u001c\r:æ¤Ø\u0081ÌÜ\u0085Ö\u0004\u000eßçi\u0088\u000bÈ<Hw\u008a\u007fXIÚïÔÍÕ<\u009c\u008e\u0087X@ùy\u007fÃý\u009d\u0087Ú«\ré\u0095>!9ÑhP\u009f\u00830ÙK\u008eð½Å¬Ð8c\u0002»Ø0\bPô¯\u001f3½®<Ý`3 vâïZ9QÚ<û6·/\u008cõä\u009dÔË\u0013ñ\u0002\"\u0084<R\u0084Ì\u009f`\u0011äpqä\u009eÊ\u000bâa\u0086ü¶î\u000b}Ú=.\u0006¾Új\u0015Í\u001arå?õ\u0001\u007f\u0092ïÍ·¿Ë \u000b\u0001îìd%W.\u0016!\u009bUEû¹\nÎçWm@ôæâÏ.\u001c\u0085³§þWûË\u0080¨g¼UÄZ[\u009aM¬Ñ\u007f\"\"\u0002s\u0094:Û\u0090\t³ \u0085kZ{xôGk\u0000\u0004\b\u001cñ?ÕÕðÐy\u00064óµíÄ-ÃÐ#k°é\u0018\u0007ÎJ£Ù\u0018Xú\u0016XÐ¡\u0097PÊå ^#\u008eÄ¾ñi\u0010\u0098\u0016ãÊèºO\u0080¼ïXcýÂ\t\u000e\u0018~kTÈÞ\u0017\u001a~\u009eê\u0081\u009b-ä\u000eú´{å\u0086\u0019ë³g\u0010²øõ\u0093WTW\u0005è)\u009a\u0006ÊØ%MX©ÍÍ\u009dç|Ò«Ó\u0088['ÜmèÚ\u0098W\u00adò6úþ'~\u0018£\u0011Þ\u008d-\u0097x}£\u001f\u008ar\u009eR6W\u00856xLâÌJí/Ã«\u009f\u009c*\u0011í\u001eD´ãú\u0084Î\u00847\fð¬\u001fáÊä\u0016Ãs\u0084\u0019\u0007\u0017\u0093\u0095\u0092Ø[\u0001:\u0010\u009f\u00ad(ùí}&Ë±¾\u0004-Lø\u0013¦\u0010»æê¸Ã8n\u009f\u0000rþkëâ}ö0¾3=\u001dô%=\u0014\u0098ý\u0090«YÈÐ¸\u0001õ*Ê\u001e\u00132¢\u0092£õ0Ø-O\u009f\u0013Ó?\u008d\u0092&eXH\u00adÁ¡WL\u00138@a ßIÉìg\\é?\fE'ÎÛ\u0084\u0016\u0016\u008f_\u0087\u009b±;/;®J8¸\u001b\u000fS~ºã\u007fhí8+\u0096ÕÝ¡Å'\u000bj\u0081î\u001bÆóèT)Y¯\u0087UÒ\u0014\u0014\u00186#óRí\u0098Øà\u009c¯Fðì,¥{%\u0091\u0012p\u009bô(s\u0010\\É\r¼\u00adµ²õÚ¨i¼:\u008b\u008eÿ\u0010Ðàb\n5Pk\"\u0087\u001d\b\u0004¢´$v0w.Ö¶Â¶#\u0096çHdì{\u0002ð\u008fæ:0x£ÏÞßØ\u009fR5Ó±¸9ET\u0006\u0011~Ku?ì2\u0012¥ÂÛRe(7ÏcLS\u0005ËóP=À»\u0000X\u00adþ\u0080ß±LQZ¶då\u0012I¹´JÁ|·ñ÷\u0094\u0005îàB(Â\u0002¶V\u0091±\u001e[¾³\u008aI\u001d\u0019\u001fÖò¬\u0083û\u0088Cü\\Ó\u0099»\u0093/\u0086Î·Îî\u0003,òM\u0016i\u00109K¬½UÑ+K\tæ\u009bÉ8R\u0014å q\u0095æÂ4\u008cÕ\u0016j\u0094,\u008c\u009d2#³¡ì\u0093dB`.B\u001d´Ee\u0096ÀA\u0096\u0010\u009eG¦\u0016«\u0098g[È\u0005\u0081\t\u009bÙãà\u0018Qª\u0092^pðÝéï\u00adÀXéFQy\u0086ÈK\u001c§\u0085\u0003\u001d\u0010)Àÿ\u0085\u001eÖõÁ+oî\u0095>ú\t\u0015 a\u0000ÞSg\u008d\u008bm\u0080w·ÉÔË\u0090g \u009bó\t\u008e¹x\u0012ø\u008dYÛÄC\u0086\" \n\u0018Áoã4åkÕ*K\u0086D* \u0085d\n/e\\³,öÈ~vy->=]\u0010*`/U¿×\u00137n#DøRÀö¡0@\u000fû\\\u0090¶\u0018dÃc.\u0015]\u000e\u0093(@\u0087üÀ4î\nÜFR\u0094;o°\\j°!\u0085ÈÂ\u009f\nlvÉ8.îní#\u00108\u0019µ9H'?\bå(Ñ\u009d\u008aêÎ\u000e \u0012ÒÒ\u009a¼[£[ó\u0092£æxS\u0015c\u0096,\b×\u0018\u000e\u0091*!\u008ch]XX\u008dP\u0010j@RM\u001e\u0000\u0097al~\u0089\u0001kÃôX\u0018\u00ad1ß\u0089Ã\bgk\u0097LÿK8\"¾&·ïM&Ë¬gé \u0013õI¦-«Úu\u001bþ`$¬\u0089ºn©¨@ü\u0019Æ/Tß L(yðL\u0001Hå\u0099h\u001fB©ô>%«¶Ùó-óL8\u008chÉZV&\u0094âÈ\u0006(ÿ>\"¸\u0083\u0092¬\u0090 ¢\u009b\u008bñKLÛ¿Î\u0001\f\u0081\u001d\u0091ñ\u000f/1\u007fò\u0012PEC\u0017 ud`\u0081~\u001cÒÌ\u000f\u0010nA\u008eïÒä*\u00070Ð*\u001b\u0010\u0082É:\u0010\u0013v\u009d1\u0004eÛë0\u0086\u001bÞH5ºµ"
         .length();
      char var21 = ' ';
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     b = var25;
                     c = new String[57];
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[27];
                     int var8 = 0;
                     String var9 = "Öh¨×¥ÜUÇ7Q\u009f\u001bà~ë{\u000eÕ~]æ>n½f\u009e\u0085\u0002ny\u0089\u0086,ßÂ\u0080ä¿\u0084 \u0085aDäk\u0093¸|t¹\u0015z_´ÜË\u0092ö°ÌNÛª4ËJc\u0090õ *\u0090\tèÛ\u0015íÈë\u0002®\u0013Vuö×þ\u008eã$ÿ#ÿ¾»¶J,yPþ\u009bÜ%¤q\u0084mb\u0016q=Ü±¯\u0081,\u000e~\u001d¿=k\u001f¢¸Vu\u001d\u0003ø\u0086¤¼\"¥ô^)\u001c\u008cæ¶]z\u0016ÿN|Æ¹\u001dé9!J\u0099\u0089\u001c\u009a\nÄ\u0011?\u0003+ÅJ\u0001²v5u¬|¦ø]Ìç\u001d\u009eQ»Z½\u000f\u0001øÊ î\u008cN\u0012\u0083[×\u009c6";
                     int var10 = "Öh¨×¥ÜUÇ7Q\u009f\u001bà~ë{\u000eÕ~]æ>n½f\u009e\u0085\u0002ny\u0089\u0086,ßÂ\u0080ä¿\u0084 \u0085aDäk\u0093¸|t¹\u0015z_´ÜË\u0092ö°ÌNÛª4ËJc\u0090õ *\u0090\tèÛ\u0015íÈë\u0002®\u0013Vuö×þ\u008eã$ÿ#ÿ¾»¶J,yPþ\u009bÜ%¤q\u0084mb\u0016q=Ü±¯\u0081,\u000e~\u001d¿=k\u001f¢¸Vu\u001d\u0003ø\u0086¤¼\"¥ô^)\u001c\u008cæ¶]z\u0016ÿN|Æ¹\u001dé9!J\u0099\u0089\u001c\u009a\nÄ\u0011?\u0003+ÅJ\u0001²v5u¬|¦ø]Ìç\u001d\u009eQ»Z½\u000f\u0001øÊ î\u008cN\u0012\u0083[×\u009c6"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)((int)(var13 >>> 56)),
                                 (byte)((int)(var13 >>> 48)),
                                 (byte)((int)(var13 >>> 40)),
                                 (byte)((int)(var13 >>> 32)),
                                 (byte)((int)(var13 >>> 24)),
                                 (byte)((int)(var13 >>> 16)),
                                 (byte)((int)(var13 >>> 8)),
                                 (byte)((int)var13)
                              }
                           );
                           long var55 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    f = var11;
                                    g = new Integer[27];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -7282916348998934946L;
                                    byte[] var4 = var0.doFinal(
                                       new byte[]{
                                          (byte)((int)(var2 >>> 56)),
                                          (byte)((int)(var2 >>> 48)),
                                          (byte)((int)(var2 >>> 40)),
                                          (byte)((int)(var2 >>> 32)),
                                          (byte)((int)(var2 >>> 24)),
                                          (byte)((int)(var2 >>> 16)),
                                          (byte)((int)(var2 >>> 8)),
                                          (byte)((int)var2)
                                       }
                                    );
                                    long var50 = ((long)var4[0] & 255L) << 56
                                       | ((long)var4[1] & 255L) << 48
                                       | ((long)var4[2] & 255L) << 40
                                       | ((long)var4[3] & 255L) << 32
                                       | ((long)var4[4] & 255L) << 24
                                       | ((long)var4[5] & 255L) << 16
                                       | ((long)var4[6] & 255L) << 8
                                       | (long)var4[7] & 255L;
                                    byte var41 = -1;
                                    j = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "Ø/Ã\u0001P~²\\îí½l³¥ê\u0095";
                                 var10 = "Ø/Ã\u0001P~²\\îí½l³¥ê\u0095".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = ((long)var12[0] & 255L) << 56
                              | ((long)var12[1] & 255L) << 48
                              | ((long)var12[2] & 255L) << 40
                              | ((long)var12[3] & 255L) << 32
                              | ((long)var12[4] & 255L) << 24
                              | ((long)var12[5] & 255L) << 16
                              | ((long)var12[6] & 255L) << 8
                              | (long)var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "\u0082Ò¢##\u001f\u0015Üa<\u0002Q?¸\b\u0083\u001cÀqÎÍ\u008cJÐ\u008céMzB!o\u0089\u0018«\u0099õ4zó;K\u0019\u009cZ?\f\u000bl873\u00adPø\u0086N\u0019\u000fü¥Ib\u008d\u009f+¿z;\u009cpc_ûe&^Zë=®úÕFl£+¼ÑÑ^uøaZÛÙ\u001d}ãþ\u0016\u0087\b×d";
                  var24 = "\u0082Ò¢##\u001f\u0015Üa<\u0002Q?¸\b\u0083\u001cÀqÎÍ\u008cJÐ\u008céMzB!o\u0089\u0018«\u0099õ4zó;K\u0019\u009cZ?\f\u000bl873\u00adPø\u0086N\u0019\u000fü¥Ib\u008d\u009f+¿z;\u009cpc_ûe&^Zë=®úÕFl£+¼ÑÑ^uøaZÛÙ\u001d}ãþ\u0016\u0087\b×d"
                     .length();
                  var21 = '0';
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8082;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7488B7", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7488B7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29861;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7488B7", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7488B7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 23;
               case 1 -> 41;
               case 2 -> 60;
               case 3 -> 38;
               case 4 -> 22;
               case 5 -> 35;
               case 6 -> 5;
               case 7 -> 33;
               case 8 -> 62;
               case 9 -> 18;
               case 10 -> 28;
               case 11 -> 37;
               case 12 -> 61;
               case 13 -> 8;
               case 14 -> 25;
               case 15 -> 19;
               case 16 -> 36;
               case 17 -> 30;
               case 18 -> 63;
               case 19 -> 14;
               case 20 -> 58;
               case 21 -> 53;
               case 22 -> 29;
               case 23 -> 40;
               case 24 -> 11;
               case 25 -> 26;
               case 26 -> 32;
               case 27 -> 47;
               case 28 -> 17;
               case 29 -> 52;
               case 30 -> 54;
               case 31 -> 0;
               case 32 -> 6;
               case 33 -> 43;
               case 34 -> 48;
               case 35 -> 21;
               case 36 -> 34;
               case 37 -> 24;
               case 38 -> 50;
               case 39 -> 49;
               case 40 -> 57;
               case 41 -> 44;
               case 42 -> 59;
               case 43 -> 15;
               case 44 -> 51;
               case 45 -> 13;
               case 46 -> 2;
               case 47 -> 31;
               case 48 -> 1;
               case 49 -> 46;
               case 50 -> 20;
               case 51 -> 39;
               case 52 -> 3;
               case 53 -> 16;
               case 54 -> 27;
               case 55 -> 12;
               case 56 -> 42;
               case 57 -> 9;
               case 58 -> 56;
               case 59 -> 45;
               case 60 -> 4;
               case 61 -> 10;
               case 62 -> 7;
               default -> 55;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "Q*h\u0014FFQ*\u007fHJIKa\u007fVJ\\L\u0010-\r\u001f\u0018";
      k[1] = "X\u001bx\u001bUmX\u001boGYbBPoYYwE!>\u0007\f<";
      k[2] = "[\u0003_f\"([\u0003H:.'AHH$.2F9\u001c|y";
      k[3] = "/?jY\u000e}/?}\u0005\u0002r5t}\u001b\u0002g2\u0005,CP";
      k[4] = "\u0015\u0007k<{\u001f\u000b\u000fqs\u0019\u0003\u0011\rx9\u001d\u000b\f\u000eP<%";
      k[5] = "i\r6C>Rw\u0005,\f]Fs";
      k[6] = void.class;
      l[6] = "java/lang/Void";
      k[7] = "[Rp';\u0019GHr{!\rWK9j%\u0005QNc' \u0001DL9Ӻ";
      k[8] = double.class;
      l[8] = "java/lang/Double";
      k[9] = "\u001f\bZ\u000f(\r\u001f\bMS$\u0002\u0005CMM$\u0017\u00022\u001c\u0012pT";
      k[10] = "aLMNsW}VO\u0012iCmU\u0004\u0003nPk\u0010Y\u0005uVgPMNRGzJC\u000ef";
      k[11] = "5Rw1L\u001e>]f~-\u00105Vb$";
      k[12] = "\u0011Sq\u000b^\u0013\u000f[kD3\t\u0016Bf\u0018\u0011\u0012\u0014@";
      k[13] = "Q\u0004\u007f`|\u0011O\fe/4\u0011U\u0006}h=\n\u00151fE=\u0011Y\tlG'\nX\u0011`n<";
      k[14] = "O\u0003o/>rD\f~`]\u007fQ\n";
      k[15] = "?l'W\u0005d?l0\u000b\tk%'0\u0015\t~\"VaJ]=uj?\u0018\u001b~\u000e;`LY";
      k[16] = "pbuoT:pbb3X5j)b-X mX0v\u000b`";
      k[17] = int.class;
      l[17] = "java/lang/Integer";
      k[18] = ")zy\u0010W{)znL[t31nR[a4@<\t\t'";
      k[19] = boolean.class;
      l[19] = "java/lang/Boolean";
      k[20] = "$3#kUv$347Yy>x4)Yl9\tdt\b";
      k[21] = "@\u0011\u007f&\u0012U@\u0011hz\u001eZZZhd\u001eO]+=;G";
      k[22] = "'uO\"+\u001b,z^mG\u0018\"x\\\"k";
      k[23] = "O\u0007m9\u0015 D\b|vv-Q\u0005s\u001dC/@\u0016o1T\"";
      k[24] = "@\u000fsBy5^\u0007i\r\u001b)Y\u001a";
      k[25] = "v\u0013RV\u0013wh\u001bH\u0019tvy\u0000ECRp";
      k[26] = "\t3sFsQ\u0015)q\u001aiE\u0005*:\u000bnV\u0003og\ruP\u000f/sFOQ\u000b#q\u001aRA\u00125}\u0006f";
      k[27] = "?|0]pa?|'\u0001|n%7'\u001f|{\"FuD$1";
      k[28] = "\u000e.C\u000e\n*\u00124AR\u0010>\u00027\nC\u00146\u00042P\u000e\u00112\u00110\nƕ";
      k[29] = "N4";
      k[30] = "Wv\"o\u00017Kl 3\u001b#[ok\"\u001f+]j1o\u00122Q*05\u001a.K*\u0012.\u0001.\\Q1(\u001f1";
      k[31] = "%&r[\u0007\u0015%&e\u0007\u000b\u001a?me\u0019\u000b\u000f8\u001c4FYD";
      k[32] = "\u0004\u001d1g\u0004x\u0018\u00073;\u001el\b\u0004x*\u001ad\u000e\u0001\"g\u0017}\u0002A#=\u001fa\u0018A9+\u001ch\b\u001b%g&a\n\u00163;?c\u001b\u001a\"";
      k[33] = "O\u0000Oe\u0012LO\u0000X9\u001eCUKX'\u001eVR:\brI\u0010";
      k[34] = "F\u0012w-NRF\u0012`qB]\\Y`oBH[(15\u001b\u000b";
      k[35] = "y!\u00144\u0000Ky!\u0003h\fDcj\u0003v\fQd\u001bR,X";
      k[36] = "yW\u0006j\u0015\teM\u00046\u000f\u001duNO'\b\u000es\u000b\u0012!\u0013\b\u007fK\u0006j%\u0013yI\u0004%\t/sQ\u0015-\t\u001b";
      k[37] = "ga\u0006XA'ga\u0011\u0004M(}*\u0011\u001aM=z[CO\u001e|";
      k[38] = "\u001eX\u0011Pl\u000e\u001eX\u0006\f`\u0001\u0004\u0013\u0006\u0012`\u0014\u0003bVK2U";
      k[39] = "\u0005}\u001f\b{U3X\u001f\bl\t?W\u0005Cl\u0017?B\u00022=Hk\u0001J";
      k[40] = "x2\u0016\fdns=\u0007C\u0003lf6\u0007\b8";
      k[41] = "S7}\b|4S7jTp;I|jJp.N\r8\u0011(o";
      k[42] = "Y{6FM\u001dEa4\u001aW\tUb\u007f\u000bS\u0001Sg%FV\u0005Fe\u007fǸ";
      k[43] = "IX\u000fT\u0002\u001c<x\u0004[\u0013SA`\u0017\\\u001a\u001a)";
      k[44] = "\rf_!z\u0002\u0011|]}`\u0016\u0001\u007f\u0016ld\u001e\u0007zL!ю";
      k[45] = " \u001e.3=:<\u0004,o'.,\u0007g~#&*\u0002=3љ";
      k[46] = "Rx_\u0005\u0011FRxHY\u001dIH3HG\u001d\\OB\u001a\u0018L\u0016";
      k[47] = "\u0004[B\u00196 \u001aSXVK:\u001cNQ\u001cU4\u001e";
      k[48] = "{>x6K?{>ojG0auotG%f\u0004>+\u001ed";
      k[49] = float.class;
      l[49] = "java/lang/Float";
      k[50] = "mV\u0006D+nqL\u0004\u00181zaOO\t5rgJ\u0015D8kk\n\u0014\u001e0wq\n1\u00068bgV4\u001e0wq";
      k[51] = "\u001ad\n3:1\u0006~\bo %\u0016}C~$-\u0010x\u00193)4\u001c8*q'&\u0014z\u001e";
      k[52] = "}FrvM,a\\p*W8q_;;S0wZavV4bX;\u0090";
      k[53] = "\u0010_>tw\u001b\u0010_)({\u0014\n\u0014)6{\u0001\rexi#V\u001dV+)i-L\u000ez";
      k[54] = "c\u0003E*-a}\u000b_ePq}";
      k[55] = "\u0001\bs1\u0013F\u001d\u0012qm\tR\r\u0011:|\rZ\u000b\u0014`1\u0000C\u0007Tak\b_\u001dT]q\u0017V\u0000\u000e{m\u0018f\u001a\u0013xl";
      k[56] = "[\u0017Ga}ZG\rE=gNW\u000e\u000e,`]QKU;fCGKt&bJF";
      k[57] = "_dA\u0003hfC~C_rrS}\bNvzUxR\u0003s~@z\bŹ";
      k[58] = "ia+4c@u{)hyTexby}\\c}84ю";
      k[59] = "V:\u0011#oFH2\u000bl\u0016V]0/#2[q:\u0017";
      k[60] = "'.\u001cy\u0017\u0004'.\u000b%\u001b\u000b=e\u000b;\u001b\u001e:\u0014ZbB[";
      k[61] = "/>v\b\b>+#v\u0019\u0015>h,9\u000e\u0012\"2#4S66/8";
      k[62] = "\u0005( RNW\u00192\"\u000eTC\t1i\u001fPK\u000f43Rö";
      k[63] = "t\u000b\b\u000er}t\u000b\u001fR~rn@\u001fL~gi1M\u0012),";
      k[64] = "VM-`g'HE7//'RO/h&<\u0012|)d-;_M/d";
      k[65] = "_%DaC\u001dC?F=Y\tS<\r,]\u0001U9WaX\u0005@;\rȇ";
      k[66] = "_#fp\u0011SA+|?rGEfU\u007fKTL";
      k[67] = "P#\u0017Kn\u001bP#\u0000\u0017b\u0014Jh\u0000\tb\u0001M\u0019PT6";
      k[68] = "S\u0002!\fp)X\r0C\u0012*W\u0004";
      k[69] = long.class;
      l[69] = "java/lang/Long";
      k[70] = "1\u000e\u0014o ;1\u000e\u00033,4+E\u0003-,!,4Vr{";
      k[71] = "Nm\u001c\u000f\u0012jNm\u000bS\u001eeT&\u000bM\u001epSW^\u0012K";
      k[72] = "\tkB7}T\tkUkq[\u0013 UuqN\u0014Q\u0004,)\u000b";
      k[73] = "gcR\u0010\u0004WgcEL\bX}(ER\bMzY\u0015\u000e]";
      k[74] = "\"\fR\u001bY\u0016>\u0016PGC\u0002.\u0015\u001bVG\n(\u0010A\u001bJ\u0013$PTVH\u0006>\rZGXM.\u0012\\PE\u0017c7x\\S\n#3@Y_\n\u001d\u0012TLN\u0011\n\u001fXPf\f)\u001b";
      k[75] = "\f%x,g?\u0010?zp}+\u0000<1az8\u0006ylga>\n9x,P$\u0016:Lga>\n9x";
      k[76] = "<\u001dz:Y+ \u0007xfC?0\u00043wG76\u0001i:B3#\u00033ȁ";
      k[77] = "5\u001d*\u00125\u0010>\u0012;]H\u0005,\b9\u001e";
      k[78] = "1j]#\u0010\u0007-p_\u007f\n\u0013=s\u0014n\u000e\u001b;vN#\u0003\u000276Oy\u000b\u001e-6hb\u0016\u0013*qUc7\u00067tI";
      k[79] = "E\u0017";
      k[80] = "\u0010nmlW\u0005\fto0M\u0011\u001cw$!I\u0019\u001ar~lD\u0000\u00162y;V\u0004\u001aq$\u000bw\u001f\u000b}~+J\u001e2}d#B\u0015\r";
      k[81] = "\u001b%#,JT\u001b%4pF[\u0001n4nFN\u0006\u001fe0\u0013\u000b";
      k[82] = "\u0015f:6\u0001l\t|8j\u001bx\u0019\u007fs{\u001fp\u001fz)6\u001at\nxsɈ";
      k[83] = "U6G=*{U6Pa&tO}P\u007f&aH\f\u0001 r\"\u001f0_r4ada\u0000&u";
      k[84] = "p\r";
      k[85] = "6E";
      k[86] = "[~\u0001\u0002L#Gd\u0003^V7WgHOQ$Q\"\u0015IJ\"]b\u0001\u0002r?Gx5IJ\"]b\u0001";
      k[87] = "Y$\u0016t\u0018\bE>\u0014(\u0002\u001cU=_9\u0006\u0014S8\u0005t\u0003\u0010F:_Ǝ";
      k[88] = "o\n\u001c9{Wo\n\u000bewXuA\u000b{wMr0Y%/\t";
      k[89] = "h1\u001eQhot+\u001c\rr{d(W\u001cvsb-\rQ{jnm\u001c\t\u007fts0W\u000fv{~&\u000bQ_lb-\r2ulb";
      k[90] = "4\u0003N[$ 4\u0003Y\u0007(/.HY\u0019(:)9\bM}q";
      k[91] = "\u0012\u001f\u001eoh\\\u0012\u001f\t3dS\bT\t-dF\u000f%Xy1\rX\u0019\u0006 vF#HRu<";
      k[92] = "\u0012#\u001f:\u0016d\u000e9\u001df\fp\u001e:Vw\bx\u0018?\f:\u0005a\u0014\u007f\u001db\u0001\u007f\t\"Vz\u0001e\n>\n\u007fJT\u000b4\u0016`4p\u001e:\u001d`";
      k[93] = "\u0018~x^Jw\u0004dz\u0002Pc\u0014g1\u0013Wp\u0012\"z\u0006]l\u0003\"k\tHgYIi\u0015Vv4mq\u0013]n\u001bm}\u001c]";
      k[94] = ">[.\u0010,t>[9L {$\u00109R n#an\u000br%";
      k[95] = "'*-=c%:?u\u001f\"(\"9";
      k[96] = "2{ lw=.a\"0m)>bi!i!8g3ld84'4'q<4g lF'1f5\u0011`<)`)%";
      k[97] = "\u0017Q`\u0006x)>h|\u001czu$|l\u001f1d#ojZlb8if\u001ax)\u001fx{\u0000vi+&";
      k[98] = "\u007f\u001d{`\u001fVc\u0007y<\u0005Bs\u00042-\u0001Ju\u0001h`\u0004N`\u00032µ";
      k[99] = "x\u0010GVY\u007fd\nE\nCkt\t\u000e\u001bGcr\fTVBgg\u000e\u000eȤ";
      k[100] = "\u0007\u0018\u00060N]\u001b\u0002\u0004lTI\u000b\u0001O}PA\r\u0004\u00150]X\u0001D\u0002qRN\u0001\rOTOG\u0006)\u000epZA\u000f\u001f\u0013\u007fHA\u0007\u0004";
      k[101] = "C/SO\u007f\u001e_5Q\u0013e\nO6\u001a\u0002b\u0019IsG\u0004\u007f\u0002M1]\u001bhEe\u000eQ\u0013d\n@4N\u0000o\u0007I";
      k[102] = "2)\u0018-\b-.3\u001aq\u00129>0Q`\u0016185\u000b-\u00135-7Qω";
      k[103] = "\fI\u0005o-f\u0010S\u000737r\u0000PL\"0a\u0006\u0015\u0001.2~\u0002U\u0006o/a\fX\u00072,z\r\\L\u00020~\u000eZ\f%\u000fa\fX\u00072,z\r\\1(1x";
      k[104] = "\t\u0004\u0018:'#\u0002\u000b\tuZ;\u0011\f\u0000<";
      k[105] = "[IbI^I^\u0006RA\u001cE";
      k[106] = "]\n\u0006f\u0012\u0005C\u0002\u001c)O\u0004E\u000e\u0011j\u0012#C\u0019\u0015fQ";
      k[107] = "yMo.MxgEua\u0005x}Om&\fc=ew;%x}Om&\fc";
      k[108] = "\u0017\u000e\u001b}.pb.\u0010r??\u0003 \u001by;ew";
      k[109] = "f,xAt\u0004x$b\u000e\u001b\u0003~,wS";
      k[110] = "T{\ti\u001f\u0001![\u0002f\u000eN@U\tm\n\u00144";
      k[111] = "(8\u001f\u0007k.60\u0005H#.,:\u001d\u000f*5l\u001b\u0006\t)>#7:\u00135+.0\f\u0014";
      k[112] = "LefZYdRm|\u0015\u0011dHgdR\u0018\u007f\bG\u007fU\u0004dKab";
      k[113] = "\u000e#*\u0012C;\u00129(NY/\u0002:c_]'\u0004?9\u0012P>\b\u007f+YP:\u0014#(\u0012\\!\u0005$!Y\u001f\u0003\u000e58PT";
      k[114] = "f\u0000A\u000f;AO9]\u00159\u001dU-M\u0016r\fR>KS/\nI8G\u0013;An)Z\t5\u0001Zw";
      k[115] = "Ap58\u001feMx4sViMr5y\u0016$Ap4z\u001diV1\u000bb\noCr+";
      k[116] = "rjuf\u000fj\u0007Skn\u0015%ZRmb\u0018f\u0007uku\u001cjD\u001d";
      k[117] = "Ty\u0018S,(Hc\u001a\u000f6<X`Q\u001e24^e\u000bS?-R%\n\t71H%\u0010\u001f48X\u007f\fS\r>Id\u0013\u0011<<I";
      k[118] = "uDQahqi^S=rey]\u0018,uv\u007f\u0018_!nahPW,\u007fw4\u007fd*|ahSX,\u007fexZS";
      k[119] = "\u001dLrP)Y\u0016Cc\u001fAY\u0018Lp";
      k[120] = "H#?C~ET9=\u001fdQD:v\u000e`YB?,Cm@N\u007f;\u0002bVN6v.c^A8?\u0018~QS87\u0003";
      k[121] = "\u0013Y2]\u000f@\u000fC0\u0001\u0015T\u001f@{\u0010\u0011\\\u0019E!]\u001cE\u0015\u0005 \u0007\u0014Y\u000f\u0005'\u0016\u001a\\\u000f_'\nSw\u0010D6\u0018/P\u001bB&\u0007\u000fL";
      k[122] = "}T(7*\u0000Kq(7=\\G~2|=BGk5\rl\u001c\u0012 }";
      k[123] = "\u001f)\u000f+C(\u00033\rwY<\u00130Ff]4\u00155\u001c+X0\u00007Fʅ";
      k[124] = "'U=B#\u0005;O?\u001e9\u0011+Lt\u000f=\u0019-I.B0\u0000!\t<\t0\u0004=U?B<\u001f,R6\t\u007f='C/\u000043)S?\u000b>\u00021";
      k[125] = "\b8=HIe\u0014\"?\u0014Sq\u0004!t\u0005Tb\u0002d/\u0012R|\u0014d\u0019\tW\u007f\u0015\u001f.\u000fWc";
      k[126] = "g(\u0000phA{2\u0002,rUk1I=v]m4\u0013p{Dat\u0012*sX{t\b<pQk.\u0014pJXi#\u0002,SZx/\u0013zXAa6\u0003;h";
      k[127] = "pS\u001bU2\u001blI\u0019\t(\u000f|JR\u0018,\u0007zO\bU!\u001ev\u000f\u0019\r%\u0000kRR\u0018,\u0007zO\bU)\u0000oT\bU\u0005\u0018zO\b2.\u001ejU(\u0012#\u0005";
      k[128] = "CpqRG!Cpf\u000eK.Y;f\u0010K;^J7J\u001f{";
      k[129] = "\u0001g>gT\u0002\u001d}<;N\u0016\r~w*J\u001e\u000b{-gO\u001a\u001eyw,P\u0012\u0000a*gA\u0016\u0003pw\r";
      k[130] = "w.!CX(k4#\u001fB<{7h\u000eF4}22CC0h0h\b\\8v(5CM<u9h\u05eb";
      k[131] = "YD7\u0010\u0014WE^5L\u000eCU]~]\nKSX$\u0010\u0007R_\u0018\u0002K\u0015JSD\u0018_\u0005Iwf\u0019";
      k[132] = "-!\u0010b\u0014+1;\u0012>\u000e?!8Y/\n7'=\u0003b\u0007.+}\u00045\u0015*'>Y\u00055;0%\u0012>5*#'\u0012";
      k[133] = "\u001f\u000bQ]\u0013a\u0003\u0011S\u0001\tu\u0013\u0012\u0018\u0010\r}\u0015\u0017B]\u0000d\u0019WS\u0005\u0004z\u0004\n\u0018\u0003\ru\t\u001cD]$b\u0015\u0017B#\ru\t\u001cD&\u0011p\u0011\rS";
      k[134] = "aSd\u0001:U}If] AmJ-L$IkOw\u0001)Pg\u000fqJ&DkS-f\u001aE`Ef]-R=e";
      k[135] = "\u0006\u0015b@c\u0002\u001a\u000f`\u001cy\u0016\n\f+\r}\u001e\f\tq@p\u0007\u0000I`\u0018t\u0019\u001d\u0014+\u001ct\u0019\r\u0002w@T\u0001\f\tq<t\u0019\r\u0002w]U";
      k[136] = "{q%wXH{q2+TGa:25TRfKel\r\u0016";
      k[137] = "\u001avI`\u001cd\u0006lK<\u0006p\u0016o\u0000-\u0001c\u0010*@!\u001ax\u0013mM/\u001ax\u001aj\u0000\u0000\u0001e\u001cbG-\u000fe\u001ck@\u001a\u0017a\u0010";
      k[138] = "?wH\b]0#mJTG$3n\u0001EC,5k[\bF( i\u0001ղ";
      k[139] = "Yd\u0014\u001973_:\u0014N2S\u000f4Yt0\"\u0004>LE3)\u0011g%K~7\u00070\u0014Hu\"^Y";
      k[140] = "\tmtYx\u0019\u001fl%+e\f\u0012`/GW^Q9q+9XV>(Lo\u0010\u0015{H";
      k[141] = "#\u000fB .\n&\fN,VĨ\u001e\\^>f\n|\u0002I!jG";
      k[142] = "\u000ba>\u001c+&Xf>\u0012Yy_y`\u001f5K\u000f:;EY\"N:g\u0016$eYc{x";
      k[143] = "|\u0019\u001cNm\u0013b\u0019_\u000e\u000b\u001fw\u0017A\u0013g- U\u0018D7z#\u0017\u001e\u000el\u001ct\u000eC\u001e`z~\u0014K\u001dwAeV\u0011\u0010\u000b\u0016\u007f\u0004K\u001fn\u0011w\u0017\u001at";
      k[144] = "b|Nghl(\u007fEb\u000475dO4~=4n{:y66l7lb3 cG4}.?\u0001\u0007 }f>1M#vcR";
      k[145] = "HutNI!\rl:\u0004&t\u0015i1\u0007}t\u000f\u0015rO@$\u0003l1\u0017\u001c!\u0018\u0015";
      k[146] = ",;}\tBVzerX\"\f+%p\u0004N>yg)Z\"\u0002\u007f\" \u0003G\u0007;>kcI\u0016\"&!\u0019C\u0019;d\u0010";
      k[147] = "ox.BUsj,w\n\u001bKӫ@\"\u0017\u0004!=%%\u001f\u0017p";
      k[148] = ",\u0015UZW;-\u0002XY*3%\fSLC?\u001c\u0002S\\GY.\u000eXKA<)\u0006K\u001a*";
      k[149] = "\u0010{|@s!\u0015xpL\u000bҏ-i!^z)\\m!Cv";
      k[150] = "\u000fw.oz\r\u000b/5.\u0005\u0001T!,>RV\u000eqqR8\u0015Kv80b\u000fV,";
      k[151] = "'wC_$|p~U\u0016!\u001apuC\u0003,M',\u0012W}\u001a'-\u0016Y }qeU\u001c";
      k[152] = "sx5\u001bi@h:o\u0016\u0015\u001ez{?\u0015y,+9bO%{-<9Oj\u0019)d\"\u000e\u0015";
      k[153] = "g_)h!xa\u0001)?$\u0018&\u001fd\u0005&i:\u0005q4%b/\\\u0018:h|9\u000b)9ci`b't}\u007f7S$\u007fh&^";
      k[154] = "~N0\u0018Zt&\u0010b[\u001e\u0013\trT\"z\u0013~N0\u0018Zt&\u0010b[\u001e";
      k[155] = "\u007f|#N\u001aZcyi]t^gv+E\u0012S\u001a\u007f6K\u001eW\u007fx>XO<";
      k[156] = "hk\u0014Vpf,o\rR~\u0000-0\u0003OlX8*\u0013A{\u0000:h\u0013\u001cwe?,\u000fW\u0017l4>\u0002Grk<-S,";
      k[157] = "!>f/<tr9f!N+u&8,\"\u0019\"acqwN% &q>,\u007f:;+N";
      k[158] = "v$vO[t!=3H\u0005\u001b#,2v\u000fg6 >h\u001ar'\"N\t\u0003t0,3A\u0019\"0>N";
      k[159] = "\u0002Z\u0013\u0016>[US\u0005_;=UX\u0013J6j\u0002\u0001G\u0016g=\u0002\u0000F\u0010:ZTH\u0005U";
      k[160] = "5<\tm\"i4+\u0004n_u2&\u0016{\u0018e[.\u000ey5`>)\u0006jd\u000b5<\tm\"i4+\u0004n_";
      k[161] = "\rTRc!\f\u0016\u0016\bn]Y\bF\\f\n\u000eQ\u001a\b2]S\u0016AQvfHT\u001b\\";
      k[162] = "X%&Z\u001cu]&*VdЉe.|M\u00054\nu\"OT";
      k[163] = "s}Jw\u0001v#yQ.\b\u0007ČBO5\u0002m7'X(\twJ{\u0015;\u001f9*rM,\u001auJ.O$\u001al/)G7K\u0007&'E!\u001bb!/Vpp";
      k[164] = "P\u0018hK1\u0017\u0006\u0003{R&j\u000b\u0001@F*\u001b\u0007\u0000CZ9\u000b\f\u0006yD,j\u0006\u001fwH(\u000f\u0001\u0017d\u0019C";
      k[165] = "2J4=@@;\u0012#8\f e\u0014)6\u0012w6E|b~\u00194\u0005+l\u001e\u0010l\u0012. ";
      k[166] = "\u0012O$^V#\u0015BbQ\u0013\u001bLR4^HrO(3\u0006U+KM6BI`+";
      k[167] = "P+_\u0006\\\u0019N+\u001cF:\u0015[%\u0002[V'\fgX\u0006\u0002pN'\rL\u0005\nM>]\u0003:\u0014I3\u000b@\u0001\u000f\u000bi\u0006<]\bR0XQXLZgb";
      k[168] = "b\u0018\u00154\u0013,g\\\u001dc)$h\u001c\u0011:E\u0016<YHe)-`\u000f\u001b6L*h\u001cJ]";
      k[169] = "N\u0019\u000f%HBP\u0019Le.NE\u0017RxB|\u0012U\b$\u0012+P\u0015]o\u0011QS\f\r .OW\u0001[c\u0015T\u0015[V\u001fBNG\u0001YzEFTP2";
      k[170] = "x\u001b\u0002HUq+\u001c\u0002F'.,\u0003\\KK\u001cxO\f\u0014\u001fK|\u0005B\u0016W)&\u001f_L'v;\u0001\u0006\\E,!\u001c\\,\u001a1?ELN@+\"\u001f<\u0010@u(E\f\\L\">\u007f";
      k[171] = "c!\u001f\u0012Kw'kF\u0000SIҴ\u0010\u0018\b\b ` T\u0004_6Z";
      k[172] = "\u001b<*An8\u0005bmA\u0005g\u000f\"0LiU[ck\u0016:\u0002_$.\u0011u`\u0005>3K\u0005i[%`K`l\u001f9++";
      k[173] = "\u0014<]\u000eM\u001cS+\u0004\u0012#\u001fC$\u001f\u0004XaP*\u0007\u0019\u001d\\L\u007f\u0013\u0014#";
      k[174] = "ydJ-Ll|gF!4ʶDo\u0010:U-+4N8\u0004";
      k[175] = "M=h\nWf\b$&@8?\r\u00102JD/v12]R5\u00136:N\u0003^";
      k[176] = "}\\)'Z!c\\jg<-vRtzP\u001f!\u0010.%\u0000H\"\u0017,#\\/t_of<";
      k[177] = "'\u0002(\u001f''y\u0002(OE;*\u0014?&z,#\u0003*\u0017y'6ZC";
      k[178] = "RaX\u0019*\u000bXj\u0004\fUL\u0014&b]$P\u000e3S^/EWZ]\u00131S\u0000k^\u0018$\nie\u0013\u00062]Xf\u0018\u0013k4";
      k[179] = ")0w:\u0007b**lg?ӿKws0Gu!ve.\u000fs";
      k[180] = "\u001fXF\\ \u0012@\u000bDR-rʂd\u0012\\q\u0010\u001b\u001dQGk\nVd";
      k[181] = "\"a6AZWt)u\u0004:Uv$n\u0018Vg*e0C:Vie4\u0019SHi&t\u007f";
      k[182] = "\u000bap]v0\u000eb|Q\u000eɜ6s-C\u007f8Gw-^s";
      k[183] = "\u0014rEQDwJeZ]\t\u0015Vb@=\u0014xHbg\u0010\u0012~-cY\u000e\u001e~HdQ\u001dO\u0015\u0014rEQDwJeZ]\t\u0015";
      k[184] = "f#\u0012q\u0012s2}Rk\u0015C3/\u0010MH?5>\rpI\u00065$\u0005xB9\\{\u000ef_9%{]yT/\\";
      k[185] = "[\u0019_Y4\u0014\u0005\u0019_\tV\u000eR\u0004r\r&\u0012;\u0013Q\u000f<\u0005^\u0014Y\u001cmn";
      k[186] = "3q\u0015\u0012=]-qVR[Q8\u007fHO7co<\u0018\u0015a4l:\u0010\u0016;S:rSS[X0lBC>_8\u007f\u0013(";
      k[187] = "G\u000f=%\u0001aB\f1)y\u0080z^<}A>B\u001b%3\u000b";
      k[188] = "\u00185jsp\u001f\u001cmq2\u000f\u0013Cch\"XD\u001934N2\u0007\\4|,h\u001dAn";
      k[189] = "$}}3\u0013f!~q?kȀ\u0019.\"(\u0000h q{d\u000bj";
      k[190] = "g*#]h\u000eb)/Q\u0010яZ8~Ca\u0006+<~^m";
      k[191] = "\nw\u0012Nb\u001d\u000ft\u001eB\u001aʤ7eOPk\u0015FaOMg";
      k[192] = "\u001b7z1QD\u001e4v=)ҍ&%'/XLW!'2T";
      k[193] = "J\t\u0002mUt\u000e\r\u001bi[\u0012\t^\u0005zN\u0012OT@~\b\"\u0003X\u0017h2";
      k[194] = "\u000f~4}CA\fd/ {ʨm90w\u0003V\u00078&iKP";
      k[195] = "\u001c&fzqDO~#9\u0003H\u001fe|fozB\"&9\u0003I\rsu}8RO)x\u0001e_O#zh{_\fc\u001c";
      k[196] = "\u0011kXa\u0011)CpXo\t\u0014С\u0014\u0004tMfGn\u0007b\u001bq\u0017\u0014Rx\u001d~CqUp\u000e/(";
      k[197] = "\u0001\u00028\b2\u000bWSkYvfE\u0001d\u0014c!Uhq\t?[^Qm\u0002e\u001c;RjQoZV\u0004;\u0002>\u001e;";
      k[198] = "oF\u0018;<\u007f8O\u000er9\u00198D\u0018g4No\u001dO>e\u0019o\u001cM=8~9T\u000ex";
      k[199] = "\u001a\u00071iZ\u001aR\u0014~wZaO\u0000<QP\u0006K\u000e;\u001b\u000eYY\u001c2$[\r\u001b\u0001=\u001b\u000e\r\u001a\u001d\u007fdY\u0004^\u0013$\u001b";
      k[200] = "55\u0003YV\u001fl7\u001f^\u0018\u007fűTZV\r\u000f?d\u001b\u0005W\u0013hT";
      k[201] = "\u0016Z=bc\u001a\u0013\u001e55Y\u0012\u001c^9l5 H\u001ba6Y\u001e\u0011\u0013:5$\u000eJZf\u000bd\r\u000f\u0018)i>\u0017\u0012BY";
      k[202] = "4}~\u001d\u001e~l6oT\u0011@b*x?\u0015$`,x\t\u0014\u0000j;n\r\u0002\u001bi xd\u0013yvwd\u0001\u0016=j<\u0004";
      k[203] = "\u0000SCQ|\u0013\u0005PO]\u0004϶=HB\u00079F\u0004TI]~";
      k[204] = "Ri\bl\u0019=\u0005`\u001e%\u001c[\u0005k\b0\u0011\fQ5UkL[R3]j\u001d<\u0004{\u001e/";
      k[205] = "r\u001d\\M\u0005itC\\\u001a\u0000\t G\u000b\\Th-[.ML\ttQ\tGT8wZ\u001c\u001e=e.O\u0007KXb&\\V ";
      k[206] = "\u001c@~\u0012j\u000b\u0019Cr\u001e\u0012ҳ!\u0014cJuU\\St\u0013i";
      k[207] = "\u0017!GGs4\u0015c\u0006@\r*\u001bs\u0018OZ}D/D#4.F'\u0019Zb'\u0003aM";
      k[208] = "j\u000eL@c_4QL@lnɚ5LK/S6\fP@u\u0014";
      k[209] = "{xD7x\rk#\rkF\u001esu\u00118\u0011I+ HnF\u0019r)\u0016j;\t)`J";
      k[210] = "%b\u0000yv\u00020?\u0010fG\u0004:\"#}?\u0016+^\u0007t7\u000198\u001bq}\u0012W";
      k[211] = "aW8d\u001b\u001c6^.-\u001ez6U88\u0013-a\fhmDza\rmb\u001f\u001d7E.'";
      k[212] = "WH\u0011n\u0007|\u0016P\u001dnWD%d3Af}\u0013^\u0013f^<\u000bR\u00136";
      k[213] = "\u0016Ai\u0013_\u0007\u0011^tPQ9JUpOVUx\u00016\u0014\u000f\u0004/\u0001vMPEH\u0005ePK\\/";
      k[214] = "<a_b*A6j\u0003wU\u0006z&,}1~<:Z!:Fy#\u0014kUB`d\f#e\u000el3\u001a\u0019";
      k[215] = "0\u0011\u001d\u001fs,2\u001a@\u0015\u0012m#\u0004_IU}J\u000b\u001b_\"s/\u000e_Ci\u00130\u0011\u001d\u001fs,2\u001a@\u0015\u0012";
      k[216] = "\"/d\u0015\u000e^-,o\u001ao\u000ep:AL\u000b\u001cpF T\u000b\u0006tw#_\u001e_\u001d";
      k[217] = "6_3\u001eZ^3\\?\u0012\"Є\u000bD2H\u001f\u000b2X9\u0012X";
      k[218] = "4\u0012-:\u0002\u00066Pl=|\u00188@r2+Of\u0013/^E\u001d;Tt#\u0015\u001c0H+";
      k[219] = "@0\u0018#\u001b@BrY$e^LbG+2\t\u0013?\u001cG\u000b\u000fWtQ.XW\u00127";
      k[220] = "0n8\u0001\u0017 5c \tG\u001ess.U('x}>EL`y`'S(\"n .\u0003\u0018nbw89";
      k[221] = "\u007fCw\u0012vs,Dw\u001c\u0004,+[)\u0011h\u001e}\u001euI5I-\u001e2Fd,(Z.\r\u0004";
      k[222] = "z\u0010\u000eVJG,\u0019K\u0010\u001e>-\u001b_\u000bCizJ\fP/\u0007.\u001fB_\u001fF}E^\b";
      k[223] = "]@5Dl\u0000XC9H\u0014˹`KoSuA\u000f\u00101Q$";
      k[224] = "b\u0019U\u001fJ\u001fg\u001aY\u00132ӯ_N^\u0019UWoK]\u0015Y";
      k[225] = "N92\u0000\u001e%K:>\ffǑs2h\u0017\u0007d\u001ci6\u0015V";
      k[226] = "Sfi0zD\\eb?\u001bƟlcwoq\u0010\td\u007f| {Ph,i!K\u001cd{\u007f\u001b";
      k[227] = "#TU3-? W\n9gNaBI\u001b>(qBQ4:\"\u001aCP?=%\u007fDX,lN&H\u000b9m~jD\\/W";
      k[228] = "\u0002\u0007\u0017\u000f<<\u0005\nQ\u0000y\u0004d *2\t@z;7n}cG\u0001\u0013Vzn\u0001\u000eV";
      k[229] = "))\u0007\u0006\u0000e,}^NN]Ӯ\u0011\u000bSQ7{t\f[Bf";
      k[230] = "\fc|\",*\t`p.TÑ1q!<%\"@u!!)";
      k[231] = "\tlsc|\u0011\fo\u007fo\u0004Ȝ4~.}u\u0019Ez.`y";
      k[232] = "tF\"m__/]=rD?a4c7^N?\u000b6c\u001cS04c7^N?\u000b6c\u001cS04";
      k[233] = "Qtg\u0015Zl\u0006m\"\u0012\u0004\u0003\u0004|#3\ne\u0007|%\u0004\u001d\u0003Qu5\u0018\fn\u0019+g\u0015\u001d\u0003";
      k[234] = "\u001al>^-\u0018[0<\u0000zhFm#Qw\u0004t=e\u000e W#92Rl\u0004\u001fz;Ib\u000b#<8\u000fyR\u0013p4Xoh";
      k[235] = "\u00103M|86\u0017>\u000bs}\u000ec\u0010xV\u0003Jh\u000fm\u001dyiU5I%~d\u0013:\f";
      k[236] = "]\u0005\u0000*6;KC\u000fx\tgBe\u001c0moRR\u001b,d\u0006]@\u001b!u=F\u0002A,\tj\\P\u001b#lmTCJH";
      k[237] = "z~C\\=x#f\fW}\u0001's\u001bC^h'i\u0010,9j~,\u0002\u0011>m<)\u0001,";
      k[238] = "\u00192Q\u001bGE\u001djJZ8IBdSJo\u001e\u00184\r&\u0005]]3GD_G@i";
      k[239] = "!\u0018\u0000\u001e\u001e\u001ay\t\u0012\u001c\u001e\"y\u0010\u0005\u001b\u001cOU\u0010\u0000\u0001\u0005OX\u001f\u0000'\u0012Dd=\u0012\u0006\u0005Cu\u001a:\u0000\u0012G\u0018J\u001cB\u0016\u0018(\u0006\u0010\u0015\u0000\"";
      k[240] = "\b\"\"\t1r\u0007!)\u0006PΖ7'<V:&R 4EkM";
      k[241] = "`\u0010E\u001b^Ve\u0013I\u0017&ğ]\u001fZ\u000eL\u001b8\bG\u0005Vf9\u0005N\u0015Z]\"G\u0014\u0018&\u0000/G\u001e\u001aO\u001e/\u0004^|A\u001e9\u0013\u001e\u0011DZ1D$\u0019X\u00147\u0007A\u000eE\u001f-z";
      k[242] = "bvRd{M*s\u001albv5>Bz\u007f\rX\"Fni\u001d=%N}8v";
      k[243] = "\u001caO'NKGf\u0015tF)]2N%dNZ>F(I@Z>O/\"\u0013@aU3EK\u001e3\u0016w\"\u0013\u001e&Y;\u001dFJdD4\"\u0015AaAs\u0012YM6WI";
      k[244] = "t#lI21q `EJЎI11W;9851J7";
      k[245] = "\u0017B\u0015/)a\u0012A\u0019#QŎ*PH1 i[TH,,";
      k[246] = "s\u001d\\\u0017jNf@L\b[Hl]t\u0011<Lb{S\u001c0G\u0001\u001cD\u000baWcF^\u0016;'";
      k[247] = "[}bO&J[.}D03\u001fg\u007fV ^8xoV R\u0005y\u0013N<\u0002_z*R7X\u0018\u001fb_m\u000e\u0007&~T7Ibns\u000eaV[rxT&3^x-Vf\u0003\u0012tz@\\";
      k[248] = "\u000f\u0016wxp\\X\u001fa1u:X\u0014w$xm\u000fM!|,:\u000fL\"~t]Y\u0004a;";
      k[249] = "s\u0012\u0002e\u0005\u0000%CQ4Am'\u001c]mE3 \u001cGi9\u001c)I\u0007a\u0000\u0000\"\u0013@\u0004";
      k[250] = "O\\jP`SA\u0003!\u0018\u0005IA,7\u000e\u007fXK\u001bZ\\\u007fK\u001c\u00108\u0006eVF`g\u001b{\u000fV\u0002=\u0001fU&";
      k[251] = "\u0015+Qw?\u0019\u000bu\u0016wTF\u00015Kz8tUt\u0010!e#Q3U'$A\u000b)H}T\u001e\u00167\u0011m6D\f*K\u001diY\u0012s[\u007f3C\u000f)+";
      k[252] = "\u0005f2k[^[4r6JnPdpJ@\u0016Bu\f1H\u0014U1qe\u001a^_c\f";
      k[253] = "K:+>DI\u001c3=wA/\u001c8+bLxKgw7\u0011/K`~8@H\u001d(=}";
      k[254] = "4Ujz!NgRjtS\u001al\\0r\u0004I<\u000ej\u001e?\u0011b[?{8\u0019q\n";
      k[255] = "$\u0011'![@&Sf&%^(Cx)r\tv\u0014 E\u001cTwJn\u007fOSwD";
      k[256] = " \u0018 \r'/aH\"MNϓ^\u001deUsi<\u0019=N2\u0016!N&V/jaB#\bN}g\\nS+x#@%3t-8\u001a!Qpu#[^";
      k[257] = "\u0014N\tO&[J\u0011\tO)jżuB\u001f=WR\u0017FG&\u0016-\u0011\u0007N2\u0016\u0016\nE\u0014?j\u0013\tGC5\u0017T\u001e\u001e_[\u001bMDEAb\u0007F\u001e\u0002$g\r\u0013\u001cB\u0014+\u0001D\nx";
      k[258] = "\u000588I\u0015(\u0000;4EmŁ8*eW\u001c I.eJ\u0010";
      k[259] = "c q_\"Zt=zE_Zk\"cR3h?a<\u0005c?<ee\b ]8=~I_";
      k[260] = "{!\bLgSy*UF\u0006\rg,i\u001eb\u0011lP\\N}\\a5Y\na\u0017\u0001";
      k[261] = "\u001f7\u000b^ir\tq\u0004\fV \u0016q?]0\u001e{fCGf/\u001ec\u0007[-O";
      k[262] = "\u0007'Z\u0018t\"\u0003'G\u0014L(\u0012g}\b72\u0015zG\b0\"\u007f!\u001e\r(*\u0010&DW<>\u007fc\u001f\u0010=k\u000eg\u001f\r1S";
      k[263] = ",jyW\u0010Bhg.\bB$zn8uFU\u0015<5RLM$?>G\u0015$";
      k[264] = "\u001e\u000bu\\\u0015?@I.@\b\u000fO\\,P\fs$\u0001zK\u000b1MK:T\u0001l$\u0001sT\u001e5\u0018PwG\u00021$";
      k[265] = "\u00041$.\u0012xPy.%\u0015\u0004\u0012\u0000w,\u000euL?\"xLhC\u0000w,\u000euL?\"xLhC\u0000";
      k[266] = "c\u0004\b\r\u001cj4\r\u001eD\u0019\f4\u0006\bQ\u0014[c_X\t@\fc^]\u000b\u0018k5\u0016\u001eN";
      k[267] = "}\u000eXj\u001de~\u0016Y6\u0015\u000b\u000b4%Id2$R\u0002u\n1<S^}";
      k[268] = "'\u001d\u000byVtbYHj5ҽZ\u0002Hk\\va\u0019\n1Q\nd\u001a\bf[w#\rQz50a\u0000\n~W49\u001bK\u0001";
      k[269] = "kZ\u0019,#x*\n\u001blJȡ\u0015\u001a\u000ej/ iZ\u0002oqA~\\\u001c\"*${\u0018\u0000iJ{.\u0003Zm(\u007fv\u0018\u001b\u0012";
      k[270] = "[\u0007.aN$\u001c\u0010w} 7\u0004\u0016ujw`\\C*8 g\u0019Dvh] \u000e\u001dj";
      k[271] = "\u0015\u001d\u001f\u001e@p\u0010\u001e\u0013\u00128ǈ(\u000fB\u0000IxY\u000bB\u001dE";
      k[272] = "%[\r\u0014>A X\u0001\u0018Fơ\u0018IP\n7IiMP\u0017;";
      k[273] = "`r*\u001e\u000b-?+f\u0015\t\u0014#-9\u0015I\u0014f=2\u0012\\%e6'K5";
      k[274] = "\u000b\u0019/\u00161Q\u000e\u001a#\u001aIĔ6J!\u0012%\u0003M\u001f(O9\u000e";
      k[275] = "?q\n\u000bMKlv\n\u0005?\u0014kiT\bS&<.\u000fV\u000fq;oJUO\u0013auW\u000f?";
      k[276] = "\u0006W,h{\u001fX\b,ht.Ρl9|lGCW\">6J?\u001d=2;K\u0006\u00016h|.N\fl>c\u0017R\u00076y\u0006KA\u001e7~c\\\\\u0015-\u0003";
      k[277] = "\u0010\u0017+;[K\u001a\u001cw.$\u0015Pat8X\u0005+@t/N\u001fNG|<\u001ft";
      k[278] = "DQ=?\u0006I\u0003Fd#hQ\u0017Qb?\u0004cC\u0015;gQ4CIeg\u0003W\u0007V\u007f7\u00104";
      k[279] = "lKk\u001cYmhR0\fD\u0007:G+9R{<V6\u0004S|U\u0010l\u0005\bx7\u00144\u001eI\u0007o\u00111^JekI*\u001f5>7A+\u0012Uf4Cl\n5";
      k[280] = "nH\u000f\u001fXckK\u0003\u0013 ԞS\u001bT\u0004Z45_P\u001d^:";
      k[281] = "sZ\ns\u0015:u\u0004\n$\u0010Z0\n^yS7JXJzJ3{[Ao\u0013Zu\u0016_yDkv\u001dJ -";
      k[282] = "\u0018]#@,;\u000f@(ZQ;\u0010_1M=\tD\u001cn\u0015n^\u0019\\;C-e\u0002\u001eaNQ";
      k[283] = "\u0016uWl\nh^+\u0005a\u001b\u0005W|AY\u0000cAN\\q\u001de,`],\\`\u0015|Vv\u001b\u0005\u0010v\u0003t[5\\zTba";
      k[284] = "\u0019iF#&\u0001N`Pj#gNkF\u007f.0\u00192\u0016 \u007fg\u00193\u0013%\"\u0000O{P`";
      k[285] = "\u0014\b\u0001t\u00152\u001b\u000b\n{tdG\r!9\u001eVF\u001d\u0006%\u0012bPa@{\u0016kS\u0019G\u007f\u0010g\u0015aF#Jd\u0011Q\n/\u001dr+";
      k[286] = "8)74Ul/4<.(l0+%9D^dhzn\u0013\tdo7&C9`7\"<Z\t";
      k[287] = "\u0011fG\u0011\r|\u0015uZ\n\u0014\u001bF}H\u0014\u001dL\u0011&\u0014@L\u001b\u0011fG\u0011\r|\u0015uZ\n\u0014";
      k[288] = "z^0\u0000!D\"\u0015!I.z8\t69 \u0006)\r0\"#\u001d?d!@<J#\u0001$\u0004 \u0001CX-G.@s\u0014!\u00108z";
      k[289] = "x\u001a\u0000r\u0017\u0007}\u0019\f~oӫE\u0011Ze\u000eF*J\u0004g_";
      k[290] = "\u0005o()}\u0017[x7%0uS\u007f-G$\u0011A\u007f\u000bV\u0007uW+*)-\u0010Ro6bM";
      k[291] = "n\u0003Fpk\u0010=\u0004F~\u0019O:\u001b\u0018su}m[H.)*;\u0002\u0017~rO<\n\u0004/\u0019";
      k[292] = "3k\u001fm\t>wo\u0006i\u0007Xr8\u0018l\u00034\nl\u0019iT(h6\u0003t\u000eXf4\f}\u0005=a<\u001f,n";
      k[293] = "rK*5\u001aG%B<|\u001f!%I*i\u0012vr\u0010|1E!r\u0011\u007f3\u001eF$Y<v";
      k[294] = "6:8z\\]5\"9&T3H\u0014J\u001c\u001cS3<}r\u001fK2`u";
      k[295] = "UomZ#4\u0005~sLf\rӺ\u001e,\f`3\fyzD#vl";
      k[296] = "\u0000][ =J^\u0002[ 2{тf[+qF\\_G +\u0001";
      k[297] = "\u001d*\u001fM)\u0005N-\u001fC[ZI2AN7h\u001fw\u001d\u0016d?OwZ\u0019;ZJ3FR[";
      k[298] = "v+,[U?s( W-ǮK9qE\\7:=qXP";
      k[299] = "\u001dH-Ip\u001dB\u001b/G}}мty\r1\u0016YE'R1\u0016Vt";
      k[300] = "Q9\u0018T>6\u000f9YQ4I\u00039E\u0014=(\u000e%#W%-\u000f7\u0012T.8V^O\r;#\u0003;H\u0005(rh";
      k[301] = "B3_\u0001.\u0003A)D\\\u0016Ϡ t[\u000bn\u0014JuM\u0015&\u0012";
      k[302] = "f5=^\u0005C1<+\u0017\u0000%17=\u0002\rrfnl_]%fohX\u0001B0'+\u001d";
      k[303] = "DJl\u007f\u007f\u0006\u0013Cz6z`\u0013Hl#w7D\u0011:~!`D\u00109y{\u0007\u0012Xz<";
      k[304] = "F$XqfG\u0015|\u001d2\u0014KEgBmxy\u0018 \u00183\u0014JWqKv/Q\u0015+F\n-\u0013Q}EodDJu\u001d\n";
      k[305] = "D\t[\u0013:vA]\u0002[tNҦ1WFk$\u0016TPNxu}";
      k[306] = "-^\u001aH\u001f\u0011r\u0007VC\u001d(s\u000ef\u001cPLs\tW\u001f[Y*`YREO}QZYP\u0016\u0014YX_J\u0016-\u0006\u0001\u0013A\u0014\u0014";
      k[307] = ")\u0016Z\fy@wIZ\fvqmUG\u000ex\u001cJJW\u000ex\u0010wK+\u0016d@-H\u0012\no\u001aj-Z\u00075Lu\u0014F\fo\u000b\u0010\\KV9\u0014)@@\f~q,J\u0015\u000e>A`FB\u0018\u0004";
      k[308] = "xN>Aa\u0003#\u0010<\u0010\u0010\u0017t\t\u000eA|\u0000t\u0013NLu\u0003s\u001e+K}\u0010\"u/\u001b`\rh\u001atEb\\\u0019";
      k[309] = "Yd\u000b&e~\u000em\u001do`\u0018\u000ef\u000bzmOY?^%=\u0018Y>^ a\u007f\u000fv\u001de";
      k[310] = "\u000e6\u001b%\u001er\u000b5\u0017)fՇ3$F;\u0017zB F&\u001b";
      k[311] = "e\t(r'BsO' \u0018\u0010lO\u001cyh.\u0001X`k(\u001fd]$wc\u007f";
      k[312] = ".@xo&5m\u001any8Do\u0007yz0!\u0014A?u8\u007f(\u0001g)by\u0014A:x\"~(\u0010>k>z\u0014";
      k[313] = "\u001f\u0007XxRS@TZv_3Ϯ;\f;\u000fL\u0016[Sh\rB\u001b";
      k[314] = "(Lww@\u00114I=d.\u0017$XGzT\u0016?DaaG\u0013\fE\u007f`Rw!FhwE\u0012&N{&.";
      k[315] = "nzeW\u0010y=}eYb&:b;T\u000e\u0014m%`\n]Cjd%\t\u0012!0~8Sb";
      k[316] = "#s/\u0005\u0012\u001e{8>L\u001d t(3\u00105\\w,UEDN$4d\u000eN\u001f{rU\u0010\u0011Op\"0\u0017\u0019\\!I9\u0019\u001bJq,>\u0011\b\u001b\u001a\"l\u0007D@\u007f'(\u001b\u000f ";
      k[317] = "vN\u0017I\u001e\u00104\u001cQ\f\nm)L\u0015T\u0010\u0001\u001b\u0018P\bJULJPOG\r)O\u0014S\fm";
      k[318] = "y-`{*;>:9gD#*-?{(\u0011~if!\u007fFy-`{*;>:9gD";
      k[319] = "9TFW$\n}Y\u0011\bvloP\u0007hv\b}P{\tn\bgTJ\ne\u001d>=";
      k[320] = "M<*2t7H?&>\fԳpoq)v`\u0016+u0rn";
      k[321] = "&Z\u000fWUE#Y\u0003[-ҏ\u001b\nUV\u0010\ny\u000e\rMQujP_\rHLv[\u0005J-";
      k[322] = ":M\u001b\f\u0012\u0016e\u0014W\u0007\u0010/m\u0012\u001d\u001cP/<\u0002\u0003\u0000E\u001e?\t\u0016Y,";
      k[323] = "|nx\u000b\fc\u007fvyW\u0004\r\u0003E\u001cmLmyh=\u0003Oux45";
      k[324] = "VL\u0016\u0000\u0004*\t\u0015Z\u000b\u0006\u0013\u0014\u001f\u0001\f\\\u007foM\u001b\u000f]z^N\u0010\u001a\u0004\u0013";
      k[325] = "\u00028\u0013u\u0017aY?I&\u001f\u0003Bk\u001bz\u0000\u007fU|/v\u0007\u007fY`\u001b`{9\u0007d\u0012c\u0003>\u0003b\u001e%{?_8\u001d!KsSo\u000b\u001b";
      k[326] = "I--\u0012u\u0001L.!\u001e\rɗt,u\u000e=Q\u0011)1\u0012v1O'sMb\t\n>=\u0007\r";
      k[327] = "o\u0013KoTS,K\u0017jO*7V@(MV1P-2BAoHWlBA?*";
      k[328] = "\u0011\u0018\u0011\u000fP\u0010A\u001c\nVYaћ'\u0015LK\bT\u001c\u000e\u000e\u0011\u0005(@\tWH[EEM_\u001faDB\u001eYJ\u0004CJ\r\b!\rMH\u001bXD\nE[J3\u001c\u001bV\u001d\u0001QF\u0001KGqV_\u0013BZ\u0014AB\u0018X'";
      k[329] = "&DS![in\u001a\u0001,J\u0004pZP/zcl ]/Zm`\u001bFm\u0000`\u001cL\\?ZoyKT,\u000b\u0004pEV:[awMEk0o%[\t0UjaGBP\fc\"I\u0003`@ou_9";
      k[330] = "t\u0015\u0001Ho:q\u0016\rD\u0017ÃI\u0007\\Vf28\u0003\\Kj";
      k[331] = "\u0018Z/oA\u0019OS9&D\u007fOX/3I(\u0018\u0001{o\u001f\u007f\u0018\u0000ziE\u0018NH9,";
      k[332] = "[\u00196v\u0002v\u0005\u0019ws\b\t\u000b\u0012aJWx\u0006\u0019d{Ts\u0013@\r&\rf\b\u0015h!\u0005uY~";
      k[333] = "\u0013)eDxH\bk?I\u0004\u0016\u001a*oJh$Nn7\u001c?sI*0Jj\u000e\u000e=iV\u0004\u0017\b<fQ?\fJfk-";
      k[334] = "%9w/p]hy?1I˔Yzzc2\u00178k?etl";
      k[335] = "dD9\u000bro8@g\u0003wQŭ$7\u001e!;5A0\u00162j^\u0018<E'knT0\u00121Q";
      k[336] = "#\u0015\u0003P{AkKQ]j,s\u001c\u0006@v,#\u0014\u0006]}Qk\u000eP]o,%\u0016WH*\u001ci\u001a\u0000^\u0010";
      k[337] = "D?%\n\u0004\u0002\u0000 ?Z\u0017a\u001a!.T\t\b\u0019[)\f\u0014Q\u001d>,H\b\u001a}";
      k[338] = "G <>qvP=7$\fvO\".3`D\u001baqd4\u0013\u001c\"q3bn[5(/\f";
      k[339] = "\u007f9\u0018\u001a(\rz:\u0014\u0016PҝBj\u001eFlW=4\u001e\u0007i]";
      k[340] = "S7k\u0004?,\u0004>}M:J\u00045kX7\u001dSl:\u0000`JSm>\u0002;-\u0005%}G";
      k[341] = "M\u0006>MN(\n\u0011gQ 2\t\u0016`LI1s\u00118Q\u00105\u0016\u0014|M[U";
      k[342] = "'2\u0014#U~*4\r~m<%(u%\u001c ?=D&\u00175fTJk\t#1eI`\u001czXk\u0004~\n-ih\u000fkSD";
      k[343] = "g9fuxU&3bsn5!.twhM4.pwxD]m`zzTe,xvz\u0004]?$j#U8:`vh5d)vxr\r%1zx\"5";
      k[344] = "2\u001fAS\u001flk\u0007\u000eX_\u0015u\u001c\u001b^OReuFH\u001f-tHAO](wuFI\u001ce6\f\u001fQSnvu";
      k[345] = ":gf\u000f!!?dj\u0003Yԛ\u0007u;\u0011()vq;\f$";
      k[346] = "\u0019\u0005\u007f$s9J\u0002\u007f*\u0001fM\u001d!'mT\u0019Q~q1\u0003\u001aZ'}~a\u001e\u0002<<\u0001";
      k[347] = "\tpv\u0011a\u001b\fsz\u001d\u0019Ҝ4b+\u000fh\u0013Ef+\u0012d";
      k[348] = "+?\u0000~qa.<\fr\tŐ\u0016l[es6p(_|w8";
      k[349] = "LZ\\1K'IYP=3ɘq\rG(\tg\u0013W]5S";
      k[350] = "TEDhdc\u001c\u001b\u0016eu\u000e\u0003GB\u00193iPH\u0014)\u007fe\u0007^.";
      k[351] = "0~:M m+<`@\\;-|9@'Vkp4C5gh{!\u001a\\:1n:O9=9}k$";
      k[352] = "{(\u0003\"\u0019]83\u00198T$ɢW[?BX!j\t$BV9W";
      k[353] = "t\u007fc\u001ds\u001805:\u000fk&\u0001NaQ5[0p%\u001blI(";
      k[354] = "\u0015X ?v\u0006\u001b\u0007kw\u0013\u0005\u001d\u0002\u00103i\u001eF\u0014ris\u0003\u001cd-tmZ\f\u0006wnp\u0000|Yjp)\u0010\u001e\u0003pms`";
      k[355] = "\u0013\u001cL2\u0003\u0003T\u000b\u0015.m\u001b@\u001c\u00132\u0001)\u0014XJkS~D\u0000B6S\u0003T[\u000bjm";
      k[356] = "\u000eND\u0000w;]ID\u000e\u0005dZV\u001a\u0003iV\f\u0011G[<\u0001\r\u0011\u001cYzc\tI\u0007\u0018\u0005";
      k[357] = "!\u0002cv\u001e\u0006?\\$vuY5\u001cy{\u0019ka]\"-N<)\u0000(!\u0010\u00055\u000brfuM8Q$yLQ3\u000bc\u001c";
      k[358] = "-,\u000fc\u0012}o'R8\u0018\u0004{:K\u0004Kow:K\\\u001biw+[`X`l%T\\";
      k[359] = "N\u0000m\u0015h6\u000b\u0019#_\u0007e\u0011\r;W\u00072\u0012^;\u00177~\u001e\t--";
      k[360] = "\u000b*-my<\u000e)!a\u0001e6/&79cN:'tx\fY*q2ntL+2s\u0001";
      k[361] = "kW\u0005Eu^{\fL\u0019KDx[U@\"G\u0002\\\r]{CgYIA0#";
      k[362] = "h/7MG\\b-6N!\u0006{<!]]\u0000}Q;RJ^e+eRJ\u000e\u0007";
      k[363] = "\\uTgqIVzM%@VZvP\u007f,d\b4\u000f'@Q\u00074\n&y\u0002Hf@\u0018";
      k[364] = "\u0002,R}?\t\u000btExsiUrOvm>\u0006#\u001b*\u0001P\u0004cM,aY\\tH`";
      k[365] = "@U.\u0011qH\u0001\u0006t\r&x\u001cU7\u0001&\u0014.\u0001wZ}x\u0015]$\u000b*\u001d\u0012U7ZA";
      k[366] = "\u007fC\u0018Pi\u0015xN^_,-+]\u0019XuVF\u001b\u0015UvDw\u0018\u001e@/-*A\u000b[zH-I\u0018\n\u0011";
      k[367] = "\u0001n\u0015;\r Pj\u0006'\t\u001cG03:MuJW@z[#\u0001g\u001ezWq_W@|U}\u0000k\u0000$\t'\u0006W";
      k[368] = "m\u0005\u0004>L\u001dh\u0006\b24ԳP\u000b\u001a3]Qk\u0010XiP-6\u001dXcRD(\u001d\u001b#4J(\u000b\fcYOl\u0003[YQS\"\u0005\u0018<FN)\u001fe";
      k[369] = "m\u0014u\rf=3Ku\ri\f;Bx\"|k7um\u0017pe/S\u0004\u0002df=S?\u0019&<0/a\u0018if)Jv\u0005b|T";
      k[370] = "<y_Q&\n9zS]^ǘ\u0001k\u0002O/\u0002po\u0002R#";
      k[371] = "b0NDg6f#S_~Q5+AAw\u0006bp\u001d\u0015\"Qb0NDg6f#S_~";
      k[372] = "{\r-.aV%\rl+k)9\u0007jLjR#\u0000wvjU3j,/oM;\u0005+u5Y/j/u0\u0015(\u0015quq\u0010\"j";
      k[373] = "\u0016_\u0016\u0004\u001d\u0012AV\u0000M\u0018tA]\u0016X\u0015#\u0016\u0004G\u0000Dt\u0016\u0005C\u0002\u0019\u0013@M\u0000G";
      k[374] = "%;\u00018W\u0015 8\r4/ǖ\u00180[/NTwk\u0005-\u001f";
      k[375] = "i[\u0002Q\u0003]<R_M\u000e&7R*]\b@?Ya\u0007\\AoR\u0010E_\u001bjEa\u0004\u000eE<V\u001aQ\u0007\u0018 [a";
      k[376] = "37\u000fn+\u000f64\u0003bS̈́\u000ed\t2oUq:\tsj_";
      k[377] = ";]}*pTs\u0003/'a9zTk\u0017vA}YK6`E\u0001Ur4qRdRz' 9=^)2!\tqR~$\u001b";
      k[378] = "IQ7i3\u001fG\u000e|!V\u0010J\u0016\u0007e,\u0007\u001a\u001de?6\u001a@m:\"(CP\u000f`85\u0019 ";
      k[379] = "@2z!\u0007\u000bD>\u007f<\u0011vӝT~`\u001a\u0007B%z`\u0007\u000b";
      k[380] = "\u0002e;%I\u007f\u0006i>8_\u0002θ\u0003}>Q\u007f\\~y2TbJ";
      k[381] = ">~t2MV;*-z\u0003nŗF-:\u0013^9~(nJ\u0016w";
      k[382] = "NzIwmvJ\"\\mtF\u0019#Vkj\u0011Ny\u00004\u0006\u007fO0Cd6{\u0017%Y}";
      k[383] = "\u001ba\u0004'X\u001d\u001eb\b+ ϐ&sY9Q\u0015WwY$]";
      k[384] = "kv\u0014\u0006\u0013&nu\u0018\nkîV%\u001a\u0002\u0007t-p\u0013_\u001by";
      k[385] = "G?\u0001k1\u0015\u0014pS!\u000fIHs_6c{\u001a>\u0007`\u000fP\u001cpM0nNY7\u0004Q";
      k[386] = ":?\u0019k\n;-\"\u0012qw;2=\u000bf\u001b\tf~T1N^3$\u0004k\u001c;4,\u0017:w";
      k[387] = "\\L|&YmZJ\u007f7ZW\tKz\u0015_3\u000b&<cO2\u001e\u001dtf\u0007:\u0007&";
      k[388] = "<K)\f\u001cB`ArBG3nWjI\u0016UyvqV\u0016vdNtR\u00003<A-\u000b\u0004\u000e;Fo\u000e\u00073";
      k[389] = "\u001e=j4R)M:j: }F40<w,\u001bhdPJqJ34o\u001c/Eb";
      k[390] = "T8*1\u0015V\u0007?*?g\t\u0000 t2\u000b;Vb(hZl\u001c<%h\u0002U\u00007\u007f/g";
      k[391] = "E\"q)*\u000b@v(ad3џ\u001a(a{U\u001e!re-K\u0012\u001a(`$A\u0015|(emZB\u001a}|{Y\u0017\u007fzth\b|&v'}\tLjzpk3";
      k[392] = "-%w\b\u0011y}1f\tM\u001dɉI{\u0017Edqrq\u0015Dg\u0017";
      k[393] = ")mYF\u0002=zjYHpiqd\u0003N'<!5[\"IkqfZR\b7s8\r";
      k[394] = "D\u001c>V^+A\u001f2Z&կyOb\u0000K#\u0019I<\u0000\u001c&";
      k[395] = "#L~DqY%B,\u001e.cFfO=\u0003c#L~DqY%B,\u001e.";
      k[396] = "\n\u001bB\u0015\u0006\u0012Y\u001cB\u001btM^\u0003\u001c\u0016\u0018\u007f\bA@LH(B\u001fML\u0011\u0011^\u0014\u0017\u000bt";
      k[397] = "G\u0012\u0007=xeQT\boG7NT=>=3GEv/;`\u001fFO;\u007fiM(\u0007?veF\u0011\u001b4,\"#G\b3>>\u0018M\n2=X";
      k[398] = "Kh4\u0007\tBK;+\f\u001f;\u000fr)\u001e\u000fV(m9\u001e\u000fZ\u0015lE\u0013\fQ\u001bv~\bN\u000b\u0016\n4\u0017B\u0006\u00173(\u001c\u0018Ar6\"I\u001a\u0001Bz.\u001e\f;";
      k[399] = "0k`bE\u0011fb%$\u0011hg`1?L?01ga Qdd,k\u0010\u00107>0<";
      k[400] = ",WM9P\f.\f@/A2mYS\u0018N}lSR9D2zQ@5CW}YSd(\u000eq\nFe\u0018B}]P_";
      k[401] = "\nU%s\u001b\u0010K\u0010!/\u0019!V\u0006\u001d'T\u001aW\u0013m%\u0016[P";
      k[402] = "SGE)H]\u0007\u0015\u000f#\u001a \u0012OR*\u0013 \u0005LP)\u001bE\u0002DCxp\u001a\u0007SU{\rNU\u0019_)p";
      k[403] = "\u0014\u0007JD\u0006M_^\tXK$ѣcN\u001fP\u0019R\u0001JGKX";
      k[404] = "\u0001c!dm%U=a~j\u0015To#Y=oEo%Y,|Go_82eRp\"n)vKg_";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(808535943755646L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(808535943755646L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(808535943755646L, 0L);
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
         if (var8 != 'M' && var8 != 244 && var8 != 232 && var8 != 'L') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7488B7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
