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
import net.minecraft.class_1560;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2818;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_8ADD44;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_7BB173 extends ToggleableModule {
   private final BooleanSetting Ŏ;
   private final BooleanSetting H;
   private final EnumSetting<Enum_B6CC18> ʁ;
   public boolean Ŷ;
   private final BooleanSetting ѝ;
   public static Module_7BB173 ά;
   private final BooleanSetting y;
   private final BooleanSetting Ʀ;
   private static final long a = C_D10D50.a(1972503519205527968L, 7266946018421831903L, MethodHandles.lookup().lookupClass()).a(236877298177978L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[124];
   private static final String[] i = new String[124];

   @Subscribe
   private void ք(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7BB173.a J
      // 003: ldc2_w 43477932849202
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8604905267877581316
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -8610345012691697843
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_7BB173.ʁ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -8610123901586298592
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_B6CC18
      // 02d: ldc2_w -8602918951857277423
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Enum.ordinal ()I
      // 036: lookupswitch 571 2 1 26 2 203
      // 050: ldc2_w -8605998386576858247
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 059: goto 069
      // 05c: ldc2_w -8604746108834160544
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: bipush 0
      // 06a: ifne 0fe
      // 06d: ldc2_w -8610424480059275698
      // 070: lload 2
      // 071: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w -8604528294108752269
      // 079: lload 2
      // 07a: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w -8603917940172606655
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 08a: astore 0
      // 08b: aload 0
      // 08c: ldc2_w -8604641570279745161
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 097: ifeq 271
      // 09a: aload 0
      // 09b: ldc2_w -8603591847867756880
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a6: checkcast net/minecraft/class_1297
      // 0a9: dup
      // 0aa: astore 6
      // 0ac: instanceof net/minecraft/class_1560
      // 0af: aload 4
      // 0b1: ifnull 0e9
      // 0b4: ifeq 08b
      // 0b7: goto 0c7
      // 0ba: ldc2_w -8604746108834160544
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 5
      // 0c9: ldc2_w -8605998386576858247
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d2: ldc2_w -8603360976280983387
      // 0d5: lload 2
      // 0d6: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 6
      // 0dd: checkcast net/minecraft/class_1560
      // 0e0: ldc2_w -8602767883839850956
      // 0e3: lload 2
      // 0e4: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ifeq 08b
      // 0ec: aload 1
      // 0ed: ldc 90.0
      // 0ef: ldc2_w -8604987006435624641
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 0f8: aload 4
      // 0fa: ifnull 08b
      // 0fd: return
      // 0fe: goto 069
      // 101: aconst_null
      // 102: astore 0
      // 103: ldc2_w 200.0
      // 106: dstore 6
      // 108: ldc2_w -8605998386576858247
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 111: ldc2_w -8610424480059275698
      // 114: lload 2
      // 115: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -8604528294108752269
      // 11d: lload 2
      // 11e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -8603917940172606655
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 12e: astore 8
      // 130: aload 8
      // 132: ldc2_w -8604641570279745161
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 13d: ifeq 21a
      // 140: aload 8
      // 142: ldc2_w -8603591847867756880
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 14d: checkcast net/minecraft/class_1297
      // 150: astore 9
      // 152: aload 4
      // 154: ifnull 271
      // 157: ldc2_w -8605998386576858247
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 160: ldc2_w -8603360976280983387
      // 163: lload 2
      // 164: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 9
      // 16b: ldc2_w -8609918560682680095
      // 16e: lload 2
      // 16f: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 4
      // 176: ifnull 1a1
      // 179: goto 189
      // 17c: ldc2_w -8604746108834160544
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast net/minecraft/class_151
      // 185: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 188: athrow
      // 189: ifeq 130
      // 18c: goto 19c
      // 18f: ldc2_w -8604746108834160544
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: checkcast net/minecraft/class_151
      // 198: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19b: athrow
      // 19c: aload 9
      // 19e: instanceof net/minecraft/class_1560
      // 1a1: aload 4
      // 1a3: ifnull 1c7
      // 1a6: ifeq 130
      // 1a9: goto 1b9
      // 1ac: ldc2_w -8604746108834160544
      // 1af: lload 2
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: checkcast net/minecraft/class_151
      // 1b5: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b8: athrow
      // 1b9: aload 9
      // 1bb: checkcast net/minecraft/class_1560
      // 1be: ldc2_w -8605494190553770628
      // 1c1: lload 2
      // 1c2: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: aload 4
      // 1c9: ifnull 13d
      // 1cc: ifne 130
      // 1cf: ldc2_w -8605998386576858247
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d8: ldc2_w -8603360976280983387
      // 1db: lload 2
      // 1dc: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: aload 9
      // 1e3: ldc2_w -8605685064562585027
      // 1e6: lload 2
      // 1e7: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: f2d
      // 1ed: dup2
      // 1ee: dstore 10
      // 1f0: aload 4
      // 1f2: ifnull 213
      // 1f5: dload 6
      // 1f7: dcmpg
      // 1f8: ifge 130
      // 1fb: goto 20b
      // 1fe: ldc2_w -8604746108834160544
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: checkcast net/minecraft/class_151
      // 207: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20a: athrow
      // 20b: aload 9
      // 20d: checkcast net/minecraft/class_1560
      // 210: astore 0
      // 211: dload 10
      // 213: dstore 6
      // 215: aload 4
      // 217: ifnonnull 130
      // 21a: aload 0
      // 21b: aload 4
      // 21d: ifnull 234
      // 220: ifnull 271
      // 223: goto 233
      // 226: ldc2_w -8604746108834160544
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: checkcast net/minecraft/class_151
      // 22f: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 232: athrow
      // 233: aload 0
      // 234: ldc2_w -8606079456602456737
      // 237: lload 2
      // 238: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_7BB173.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w -8605649520301229016
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: checkcast net/minecraft/class_243
      // 246: invokestatic org/rusherhack/client/api/utils/RotationUtils.getRotations (Lnet/minecraft/class_243;)[F
      // 249: dup
      // 24a: astore 8
      // 24c: bipush 5
      // 24d: bipush 2
      // 24e: ishr
      // 24f: aload 1
      // 250: dup_x2
      // 251: aload 8
      // 253: bipush 5
      // 254: bipush 3
      // 255: ishr
      // 256: bipush 1
      // 257: dup
      // 258: pop2
      // 259: faload
      // 25a: ldc2_w -8605237475952778032
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 263: bipush 1
      // 264: dup
      // 265: pop2
      // 266: faload
      // 267: ldc2_w -8604987006435624641
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 270: return
      // 271: return
   }

   @Subscribe
   private void ʵ(C_8ADD44 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7BB173.a J
      // 003: ldc2_w 90357648418138
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -3027182443926671212
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 014: ldc2_w -3028336821475525103
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w -3030133775399438899
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 026: ldc2_w -3027572644547946768
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 02f: pop
      // 030: astore 4
      // 032: aload 1
      // 033: ldc2_w -3029467247155501278
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.ϗ ()Lnet/minecraft/class_2680;
      // 03c: ldc2_w -3030540756438154250
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 045: astore 0
      // 046: aload 5
      // 048: ldc2_w -3029045276629781560
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: getfield org/rusherhack/client/impl/Module_7BB173.Ŏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 051: ldc2_w -3032395572864715704
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05a: checkcast java/lang/Boolean
      // 05d: ldc2_w -3033059808648172622
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 066: aload 4
      // 068: ifnull 117
      // 06b: ifeq 0fc
      // 06e: goto 07e
      // 071: ldc2_w -3027060351524619000
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: aload 0
      // 07f: instanceof net/minecraft/class_2423
      // 082: aload 4
      // 084: ifnull 0be
      // 087: goto 097
      // 08a: ldc2_w -3027060351524619000
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: ifne 0d6
      // 09a: goto 0aa
      // 09d: ldc2_w -3027060351524619000
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: instanceof net/minecraft/class_2334
      // 0ae: goto 0be
      // 0b1: ldc2_w -3027060351524619000
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_151
      // 0ba: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bd: athrow
      // 0be: aload 4
      // 0c0: ifnull 117
      // 0c3: ifeq 0fc
      // 0c6: goto 0d6
      // 0c9: ldc2_w -3027060351524619000
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: ldc2_w -3030812487832470715
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 0e0: ldc2_w -3028207758585731783
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_265
      // 0e9: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.à (Lnet/minecraft/class_265;)V
      // 0ec: goto 0fc
      // 0ef: ldc2_w -3027060351524619000
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: ldc2_w -3028336821475525103
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 105: ldc2_w -3030133775399438899
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 10e: ldc2_w -3032817382155625079
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 117: aload 4
      // 119: ifnull 19e
      // 11c: ifne 17e
      // 11f: goto 12f
      // 122: ldc2_w -3027060351524619000
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: ldc2_w -3028336821475525103
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 138: ldc2_w -3030133775399438899
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 141: ldc2_w -3032061143739243185
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 14a: ldc2_w -3033122422755248609
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: getfield net/minecraft/class_243.field_1351 D
      // 153: dconst_0
      // 154: dcmpg
      // 155: aload 4
      // 157: ifnull 19e
      // 15a: goto 16a
      // 15d: ldc2_w -3027060351524619000
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: ifge 17e
      // 16d: goto 17d
      // 170: ldc2_w -3027060351524619000
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: checkcast net/minecraft/class_151
      // 179: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17c: athrow
      // 17d: return
      // 17e: aload 5
      // 180: ldc2_w -3027026365924809253
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: getfield org/rusherhack/client/impl/Module_7BB173.H Lorg/rusherhack/core/setting/BooleanSetting;
      // 189: ldc2_w -3032395572864715704
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 192: checkcast java/lang/Boolean
      // 195: ldc2_w -3033059808648172622
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 19e: aload 4
      // 1a0: ifnull 226
      // 1a3: ifeq 206
      // 1a6: goto 1b6
      // 1a9: ldc2_w -3027060351524619000
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast net/minecraft/class_151
      // 1b2: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: instanceof net/minecraft/class_4770
      // 1ba: aload 4
      // 1bc: ifnull 226
      // 1bf: goto 1cf
      // 1c2: ldc2_w -3027060351524619000
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast net/minecraft/class_151
      // 1cb: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ce: athrow
      // 1cf: ifeq 206
      // 1d2: goto 1e2
      // 1d5: ldc2_w -3027060351524619000
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast net/minecraft/class_151
      // 1de: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e1: athrow
      // 1e2: aload 1
      // 1e3: ldc2_w -3030812487832470715
      // 1e6: lload 2
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 1ec: ldc2_w -3028207758585731783
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast net/minecraft/class_265
      // 1f5: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.à (Lnet/minecraft/class_265;)V
      // 1f8: return
      // 1f9: ldc2_w -3027060351524619000
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: checkcast net/minecraft/class_151
      // 202: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 205: athrow
      // 206: aload 5
      // 208: ldc2_w -3030320290928730012
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: getfield org/rusherhack/client/impl/Module_7BB173.y Lorg/rusherhack/core/setting/BooleanSetting;
      // 211: ldc2_w -3032395572864715704
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 21a: checkcast java/lang/Boolean
      // 21d: ldc2_w -3033059808648172622
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 226: aload 4
      // 228: ifnull 2b7
      // 22b: ifeq 297
      // 22e: goto 23e
      // 231: ldc2_w -3027060351524619000
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: checkcast net/minecraft/class_151
      // 23a: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23d: athrow
      // 23e: aload 0
      // 23f: ldc2_w -3032122851142004880
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: getstatic net/minecraft/class_2246.field_10029 Lnet/minecraft/class_2248;
      // 248: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 24b: aload 4
      // 24d: ifnull 2b7
      // 250: goto 260
      // 253: ldc2_w -3027060351524619000
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: checkcast net/minecraft/class_151
      // 25c: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25f: athrow
      // 260: ifeq 297
      // 263: goto 273
      // 266: ldc2_w -3027060351524619000
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: checkcast net/minecraft/class_151
      // 26f: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 272: athrow
      // 273: aload 1
      // 274: ldc2_w -3030812487832470715
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 27d: ldc2_w -3028207758585731783
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: checkcast net/minecraft/class_265
      // 286: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.à (Lnet/minecraft/class_265;)V
      // 289: return
      // 28a: ldc2_w -3027060351524619000
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: aload 5
      // 299: ldc2_w -3029192269200271805
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: getfield org/rusherhack/client/impl/Module_7BB173.ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2a2: ldc2_w -3032395572864715704
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2ab: checkcast java/lang/Boolean
      // 2ae: ldc2_w -3033059808648172622
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2b7: aload 4
      // 2b9: ifnull 2ec
      // 2bc: ifeq 315
      // 2bf: goto 2cf
      // 2c2: ldc2_w -3027060351524619000
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast net/minecraft/class_151
      // 2cb: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ce: athrow
      // 2cf: aload 0
      // 2d0: ldc2_w -3032855083842816926
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: getstatic net/minecraft/class_2246.field_10343 Lnet/minecraft/class_2248;
      // 2d9: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2dc: goto 2ec
      // 2df: ldc2_w -3027060351524619000
      // 2e2: lload 2
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: checkcast net/minecraft/class_151
      // 2e8: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2eb: athrow
      // 2ec: ifeq 315
      // 2ef: aload 1
      // 2f0: ldc2_w -3030812487832470715
      // 2f3: lload 2
      // 2f4: pop2
      // 2f5: pop2
      // 2f6: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 2f9: ldc2_w -3028207758585731783
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: checkcast net/minecraft/class_265
      // 302: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.à (Lnet/minecraft/class_265;)V
      // 305: goto 315
      // 308: ldc2_w -3027060351524619000
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast net/minecraft/class_151
      // 311: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 314: athrow
      // 315: return
   }

   private boolean Ӭ(class_1657 param1, class_1560 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7BB173.a J
      // 003: ldc2_w 65388920122842
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -7098481370348783596
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -7099565400368253295
      // 01a: lload 3
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -7101433118162846387
      // 023: lload 3
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: aload 5
      // 02b: ifnull 089
      // 02e: ldc2_w -7101711008869523038
      // 031: lload 3
      // 032: pop2
      // 033: pop2
      // 034: getstatic net/minecraft/class_1304.field_6169 Lnet/minecraft/class_1304;
      // 037: ldc2_w -7099979354481359282
      // 03a: lload 3
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_1304
      // 040: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 043: ldc2_w -7098163035908561448
      // 046: lload 3
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 04c: ldc2_w -7097977227671771567
      // 04f: lload 3
      // 050: pop2
      // 051: pop2
      // 052: getstatic net/minecraft/class_2246.field_10147 Lnet/minecraft/class_2248;
      // 055: ldc2_w -7100195455682492291
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual net/minecraft/class_2248.method_8389 ()Lnet/minecraft/class_1792;
      // 05e: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 061: ifeq 088
      // 064: goto 074
      // 067: ldc2_w -7098286594089093752
      // 06a: lload 3
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: bipush 3
      // 075: bipush 3
      // 076: ixor
      // 077: bipush 1
      // 078: dup
      // 079: pop2
      // 07a: ireturn
      // 07b: ldc2_w -7098286594089093752
      // 07e: lload 3
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: aload 0
      // 089: ldc2_w -7099145791541903675
      // 08c: lload 3
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual net/minecraft/class_1297.method_5720 ()Lnet/minecraft/class_243;
      // 092: ldc2_w -7100332664033357426
      // 095: lload 3
      // 096: pop2
      // 097: pop2
      // 098: invokevirtual net/minecraft/class_243.method_1029 ()Lnet/minecraft/class_243;
      // 09b: astore 7
      // 09d: new net/minecraft/class_243
      // 0a0: dup
      // 0a1: aload 2
      // 0a2: ldc2_w -7101805146235309849
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 0ab: aload 0
      // 0ac: ldc2_w -7100426204951909595
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 0b5: dsub
      // 0b6: aload 2
      // 0b7: ldc2_w -7103801702929878908
      // 0ba: lload 3
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 0c0: ldc2_w -7098379320464000528
      // 0c3: lload 3
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield net/minecraft/class_238.field_1322 D
      // 0c9: aload 2
      // 0ca: ldc2_w -7101112876358417652
      // 0cd: lload 3
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual net/minecraft/class_1297.method_5751 ()F
      // 0d3: f2d
      // 0d4: dadd
      // 0d5: aload 0
      // 0d6: ldc2_w -7098823866717631377
      // 0d9: lload 3
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 0df: aload 0
      // 0e0: ldc2_w -7101899068444829776
      // 0e3: lload 3
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual net/minecraft/class_1297.method_5751 ()F
      // 0e9: f2d
      // 0ea: dadd
      // 0eb: dsub
      // 0ec: aload 2
      // 0ed: ldc2_w -7097743885851168746
      // 0f0: lload 3
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 0f6: aload 0
      // 0f7: ldc2_w -7101200213353833096
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 100: dsub
      // 101: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 104: dup
      // 105: astore 6
      // 107: dup
      // 108: ldc2_w -7099463247377828077
      // 10b: lload 3
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual net/minecraft/class_243.method_1033 ()D
      // 111: dstore 8
      // 113: ldc2_w -7100332664033357426
      // 116: lload 3
      // 117: pop2
      // 118: pop2
      // 119: invokevirtual net/minecraft/class_243.method_1029 ()Lnet/minecraft/class_243;
      // 11c: astore 6
      // 11e: aload 7
      // 120: aload 6
      // 122: ldc2_w -7098599852804674231
      // 125: lload 3
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_243
      // 12b: invokevirtual net/minecraft/class_243.method_1026 (Lnet/minecraft/class_243;)D
      // 12e: dconst_1
      // 12f: ldc2_w 0.025
      // 132: dload 8
      // 134: ddiv
      // 135: dsub
      // 136: dcmpl
      // 137: aload 5
      // 139: ifnull 19d
      // 13c: ifle 199
      // 13f: goto 14f
      // 142: ldc2_w -7098286594089093752
      // 145: lload 3
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: aload 0
      // 150: aload 2
      // 151: ldc2_w -7100000952158440949
      // 154: lload 3
      // 155: pop2
      // 156: pop2
      // 157: checkcast net/minecraft/class_1297
      // 15a: invokevirtual net/minecraft/class_1309.method_6057 (Lnet/minecraft/class_1297;)Z
      // 15d: aload 5
      // 15f: ifnull 19d
      // 162: goto 172
      // 165: ldc2_w -7098286594089093752
      // 168: lload 3
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast net/minecraft/class_151
      // 16e: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 171: athrow
      // 172: ifeq 199
      // 175: goto 185
      // 178: ldc2_w -7098286594089093752
      // 17b: lload 3
      // 17c: pop2
      // 17d: pop2
      // 17e: checkcast net/minecraft/class_151
      // 181: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 184: athrow
      // 185: bipush 3
      // 186: bipush 5
      // 187: iand
      // 188: dup
      // 189: dup
      // 18a: pop2
      // 18b: ireturn
      // 18c: ldc2_w -7098286594089093752
      // 18f: lload 3
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: bipush 0
      // 19a: bipush 1
      // 19b: dup
      // 19c: pop2
      // 19d: ireturn
   }

   @Subscribe(
      priority = -999
   )
   private void Б(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7BB173.a J
      // 003: ldc2_w 120876190233206
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4408612428236216392
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: dup
      // 019: bipush 3
      // 01a: bipush 2
      // 01b: ishr
      // 01c: bipush 1
      // 01d: dup
      // 01e: pop2
      // 01f: ldc2_w -4404681272535403217
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: putfield org/rusherhack/client/impl/Module_7BB173.Ŷ Z
      // 028: ldc2_w -4406538323823931737
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: getfield org/rusherhack/client/impl/Module_7BB173.Ʀ Lorg/rusherhack/core/setting/BooleanSetting;
      // 031: ldc2_w -4411562208983096476
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03a: checkcast java/lang/Boolean
      // 03d: ldc2_w -4412305058777334626
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 046: ifne 057
      // 049: return
      // 04a: ldc2_w -4408593695304275420
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: ldc2_w -4407598565373826755
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 060: ldc2_w -4404816603115478303
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 069: ldc2_w -4412251531078437878
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 072: aload 1
      // 073: ldc2_w -4406369243757484469
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 07c: ldc2_w -4404587502374798407
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_243
      // 085: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 088: ldc2_w -4411678071496524737
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_2374
      // 091: invokestatic net/minecraft/class_2338.method_49638 (Lnet/minecraft/class_2374;)Lnet/minecraft/class_2338;
      // 094: astore 0
      // 095: ldc2_w -4407598565373826755
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09e: aload 4
      // 0a0: ifnull 0ee
      // 0a3: ldc2_w -4411861962814518262
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0ac: aload 0
      // 0ad: ldc2_w -4408955315833356155
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast net/minecraft/class_2338
      // 0b6: invokevirtual net/minecraft/class_1937.method_8500 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2818;
      // 0b9: ldc2_w -4406633822977010569
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokevirtual net/minecraft/class_2818.method_12223 ()Z
      // 0c2: ifeq 133
      // 0c5: goto 0d5
      // 0c8: ldc2_w -4408593695304275420
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: ldc2_w -4407598565373826755
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0de: goto 0ee
      // 0e1: ldc2_w -4408593695304275420
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: ldc2_w -4404816603115478303
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f7: ldc2_w -4404968884531704835
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 100: ldc2_w -4408032589417464863
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: checkcast net/minecraft/class_243
      // 109: invokevirtual net/minecraft/class_1297.method_18799 (Lnet/minecraft/class_243;)V
      // 10c: aload 5
      // 10e: bipush 5
      // 10f: bipush 2
      // 110: ishr
      // 111: aload 1
      // 112: ldc2_w -4404968884531704835
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 11b: ldc2_w -4405918818521700972
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_243
      // 124: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 127: bipush 1
      // 128: dup
      // 129: pop2
      // 12a: ldc2_w -4404681272535403217
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: putfield org/rusherhack/client/impl/Module_7BB173.Ŷ Z
      // 133: return
   }

   public Module_7BB173() {
      long var1 = a ^ 92581487137857L;
      int var10001 = (int)f;
      int var10004 = 3 ^ 3;
      int var10011 = 1418;
      long var10012 = 7033385457969634446L ^ var1;
      short var35 = 5045;
      long var10013 = 1324033200149924533L ^ var1;
      var10013 = -1954149472975725324L;
      super("Avoid", "Avoid dangerous stuff", ModuleCategory.WORLD);
      short var42 = 5496;
      long var10014 = 7945619308523818111L ^ var1;
      var10014 = -1948970023427834529L;
      int var49 = 4 ^ 5;
      int var10016 = 4 ^ 5;
      long var10015 = -1950351265823163234L;
      this.H = new BooleanSetting("Fire", Boolean.valueOf((boolean)var49));
      short var36 = 11568;
      var10013 = 6522063557666026555L ^ var1;
      var10013 = -1951446136837462473L;
      int var45 = 3 & 5;
      int var52 = 3 & 5;
      var10014 = -1950351265823163234L;
      this.y = new BooleanSetting("Cactus", Boolean.valueOf((boolean)var45));
      var10011 = (short)17114;
      var10012 = 4320128392038407132L ^ var1;
      var10012 = -1948970023427834529L;
      int var39 = 4 ^ 5;
      int var51 = 4 ^ 5;
      var10013 = -1950351265823163234L;
      this.ѝ = new BooleanSetting("Web", Boolean.valueOf((boolean)var39));
      short var10010 = 5369;
      long var28 = 6510216582011424250L ^ var1;
      long var29 = -1951446136837462473L;
      var10011 = 2 & 5;
      boolean var47 = true;
      var10012 = -1950351265823163234L;
      this.Ŏ = new BooleanSetting("Portal", Boolean.valueOf((boolean)var10011));
      int var10009 = 20756;
      long var23 = 3144144646116001813L ^ var1;
      long var24 = -1948970023427834529L;
      var10010 = 15251;
      long var31 = 4982320650718880401L ^ var1;
      long var32 = -1951446136837462473L;
      long var33 = -1953309538502374484L;
      this.ʁ = new EnumSetting<>("Endermen", "Avoid looking into the eyes of endermen", Enum_B6CC18.OFF);
      short var10008 = 17569;
      long var20 = 2736946187217886628L ^ var1;
      long var21 = -1948970023427834529L;
      var10009 = 5 >> 2;
      var10011 = 5 >> 2;
      long var26 = -1950351265823163234L;
      this.Ʀ = new BooleanSetting("Unloaded", Boolean.valueOf((boolean)var10009));
      boolean var10006 = true;
      long var10005 = -1952217648491130088L;
      this.Ŷ = (boolean)var10004;
      long var10003 = -1954549179061533818L;
      ά = this;
      boolean var4 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var5 = true;
      int var6 = 3 & 4;
      boolean var8 = true;
      var10005 = -1952642958786210624L;
      var3[var6] = this.H;
      int var7 = 5 >> 2;
      int var10 = 5 >> 2;
      var10005 = -1951987328500706945L;
      var3[var7] = this.y;
      boolean var12 = true;
      var10005 = -1950863807633201320L;
      var3[2] = this.ѝ;
      boolean var14 = true;
      var10005 = -1950712558750661933L;
      var3[3] = this.Ŏ;
      boolean var16 = true;
      var10005 = -1949324793343044802L;
      var3[4] = this.ʁ;
      boolean var18 = true;
      var10005 = -1950079109949134704L;
      var3[5] = this.Ʀ;
      d<"z">(this, var3, -1953430553915085204L, var1);
   }

   @Subscribe(
      priority = -900
   )
   private void Ϋ(EventMove$Mount var1) {
      long var2 = a ^ 131595192602230L;
      long var10000 = 4526517961494584248L;
      String[] var4 = Module_69A968.ʰ();
      Module_7BB173 var5 = this;

      try {
         long var17 = 4528597011569619623L;
         var17 = 4523551140282015588L;
         Boolean var11 = (Boolean)var5.Ʀ.getValue();
         var17 = 4522825334973661342L;
         if (!var11) {
            return;
         }
      } catch (class_151 var9) {
         long var10001 = 4526571881021068836L;
         throw a(var9);
      }

      long var20 = 4528820691921440699L;
      class_1297 var10;
      class_1297 var12 = var10 = var1.getEntity();

      label37: {
         try {
            if (var4 == null) {
               break label37;
            }

            if (var12 == null) {
               return;
            }
         } catch (class_151 var8) {
            var20 = 4526571881021068836L;
            throw a(var8);
         }

         var12 = var10;
      }

      var20 = 4523336881023678317L;
      class_243 var13 = var12.method_73189();
      long var10002 = 4528779285568428619L;
      class_243 var23 = var1.getMotion();
      var10002 = 4530578619059652537L;
      class_243 var14 = var13.method_1019(var23);
      var20 = 4523452872368930879L;
      class_2338 var6 = class_2338.method_49638((class_2374)var14);

      try {
         var10000 = 4527536226437944637L;
         var20 = 4523286021059047434L;
         var10002 = 4526157479380925573L;
         class_2818 var16 = Globals.mc.field_1687.method_8500(var6);
         var20 = 4528483372631009399L;
         if (var16.method_12223()) {
            int var28 = 3 >> 1;
            long var10004 = 4530184047326017533L;
            long var10005 = 4530253821152734095L;
            var10.method_18799(class_243.field_1353);
            long var10003 = 4530184047326017533L;
            var10004 = 4529234110989392276L;
            var1.setMotion(class_243.field_1353);
            boolean var32 = true;
            var10002 = 4530471661276940591L;
            var5.Ŷ = (boolean)var28;
         }
      } catch (class_151 var7) {
         var20 = 4526571881021068836L;
         throw a(var7);
      }
   }

   static {
      b();
      long var5 = a ^ 10769188414439L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[9];
      int var12 = 0;
      String var11 = "\u0096/uØg÷\u00ad)\u009b\u0092\u0005ã\u008a§j¡@Ú´â)H¬ú\u0099\u0003`\u0086 ÿã^jn]íí,\\\u00012\u0016«V_rSh®BkäÃéøV¹\\(.ÏéAÚéZz%\u0007\t£×ØÐ*È\"ÑCÿÿ \u0017\u0080rÄ\u0000.Re\u0098)~UÝ|Ó\tÜ\u008c-Í\u0000·Á\u0084åR¡ PCýû(\u008e\u000eäZVÓâÊ¼!x\u00adq D9·að\u0007$\u0011Ø:ñtëseë\u001e7\u0093 «Ú°}®\u0092\u0010ñ\u0013\u001eBf}~¶ò=Ýo·óÔ\u0013\u0010ÿ%ø< \u0082\u0090ãî\u000bÙ¼\u000eagm\u0018\u001a9%\u001aÑ\u0004\u0093«µA\u0086nz\u0018\u0013tFkKOÏRO\u00ad";
      int var13 = "\u0096/uØg÷\u00ad)\u009b\u0092\u0005ã\u008a§j¡@Ú´â)H¬ú\u0099\u0003`\u0086 ÿã^jn]íí,\\\u00012\u0016«V_rSh®BkäÃéøV¹\\(.ÏéAÚéZz%\u0007\t£×ØÐ*È\"ÑCÿÿ \u0017\u0080rÄ\u0000.Re\u0098)~UÝ|Ó\tÜ\u008c-Í\u0000·Á\u0084åR¡ PCýû(\u008e\u000eäZVÓâÊ¼!x\u00adq D9·að\u0007$\u0011Ø:ñtëseë\u001e7\u0093 «Ú°}®\u0092\u0010ñ\u0013\u001eBf}~¶ò=Ýo·óÔ\u0013\u0010ÿ%ø< \u0082\u0090ãî\u000bÙ¼\u000eagm\u0018\u001a9%\u001aÑ\u0004\u0093«µA\u0086nz\u0018\u0013tFkKOÏRO\u00ad"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[9];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -8314945739811396528L;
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
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = " ¾\u0001ÀØa \u0014\u0007¼è#\u0003Ä\nN\u0010\u0097ü¶k¢\u0095´Wn\u0001¡·ß9¹y";
                  var13 = " ¾\u0001ÀØa \u0014\u0007¼è#\u0003Ä\nN\u0010\u0097ü¶k¢\u0095´Wn\u0001¡·ß9¹y".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32255;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7BB173", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7BB173" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 39;
               case 2 -> 37;
               case 3 -> 63;
               case 4 -> 9;
               case 5 -> 54;
               case 6 -> 15;
               case 7 -> 23;
               case 8 -> 32;
               case 9 -> 14;
               case 10 -> 42;
               case 11 -> 38;
               case 12 -> 12;
               case 13 -> 22;
               case 14 -> 8;
               case 15 -> 43;
               case 16 -> 21;
               case 17 -> 44;
               case 18 -> 4;
               case 19 -> 51;
               case 20 -> 34;
               case 21 -> 55;
               case 22 -> 3;
               case 23 -> 33;
               case 24 -> 46;
               case 25 -> 52;
               case 26 -> 31;
               case 27 -> 35;
               case 28 -> 0;
               case 29 -> 41;
               case 30 -> 47;
               case 31 -> 11;
               case 32 -> 26;
               case 33 -> 20;
               case 34 -> 40;
               case 35 -> 45;
               case 36 -> 7;
               case 37 -> 5;
               case 38 -> 19;
               case 39 -> 60;
               case 40 -> 57;
               case 41 -> 59;
               case 42 -> 58;
               case 43 -> 27;
               case 44 -> 48;
               case 45 -> 62;
               case 46 -> 28;
               case 47 -> 1;
               case 48 -> 6;
               case 49 -> 49;
               case 50 -> 56;
               case 51 -> 2;
               case 52 -> 16;
               case 53 -> 13;
               case 54 -> 61;
               case 55 -> 17;
               case 56 -> 24;
               case 57 -> 25;
               case 58 -> 29;
               case 59 -> 50;
               case 60 -> 53;
               case 61 -> 30;
               case 62 -> 36;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "^\\7,[\u0016^\\ pW\u0019D\u0017 nW\fCft6\u0000";
      g[1] = "ut9\u0015bXut.InWo?.WnBhN|\b?\u0005";
      g[2] = "&bc{wS&bt'{\\<)t9{I;X&b#\u0003";
      g[3] = "-q\u0001p#E-q\u0016,/J7:\u00162/_0KDh{\u001b";
      g[4] = double.class;
      i[4] = "java/lang/Double";
      g[5] = "<\u000eI\u0014PC<\u000e^H\\L&E^V\\Y!4\u000f\b\t\u001c";
      g[6] = "\u001eP%\u001f\u0018#\u001eP2C\u0014,\u0004\u001b2]\u00149\u0003jc\u0003Ar";
      g[7] = "lgoB\u001bWp}m\u001e\u0001C`~&\u000f\u0005Kf{|B\u0000Osy&Ǽ";
      g[8] = "<a8M\fTIA3B\u001d\u001b4Y E\u0014R\\";
      g[9] = "(8qB(E(8f\u001e$J2sf\u0000$_5\u00027_}";
      g[10] = "_a\u0016\fZrC{\u0014P@fSx_ADnU}\u0005\fAj@\u007f_ԇ";
      g[11] = "l\n-\u000ba\u0005l\n:Wm\nvA:Im\u001fq0h\u0010=";
      g[12] = "\u0010T!7Fb\u0010T6kJm\n\u001f6uJx\rnd,\u001d;";
      g[13] = "7\u0004i\u0000\"X7\u0004~\\.W-O~B.B*>/\u001a|";
      g[14] = "e\u0016s# He\u0016d\u007f,G\u007f]da,Rx,4<}";
      g[15] = float.class;
      i[15] = "java/lang/Float";
      g[16] = "0\u0014\u0014I\\#,\u000e\u0016\u0015F7<\r]\u0004B?:\b\u0007IO&6H4\u000bA4>\n\u0000";
      g[17] = "Q\u001a.\tZ\nQ\u001a9UV\u0005KQ9KV\u0010L k\u0010\u000eQ";
      g[18] = "vBMcENvBZ?IAl\tZ!ITkx\b\u007f\u0011\u0010";
      g[19] = boolean.class;
      i[19] = "java/lang/Boolean";
      g[20] = "isHq^8uiJ-D,ej\u0001<@$co[qM=o/J)I#rr\u0001/@,\u007fd]qi;co[\u000f@,\u007fd]\n\\)guJ";
      g[21] = void.class;
      i[21] = "java/lang/Void";
      g[22] = "\fd(\u001f+)\u0010~*C1=\u0000}aR6.\u00068<T-(\nx(\u001f\n9\u0017b&_>";
      g[23] = "`r[p\u0006Hk}J?gF`vNe";
      g[24] = "3k\u0018oR\u0000-c\u0002 5\u0001<x\u000fz\u0013\u0007";
      g[25] = "\u0015\nC\u001a0\u001a\t\u0010AF*\u000e\u0019\u0013\nW.\u0006\u001f\u0016P\u001a+\u0002\n\u0014\nŅ";
      g[26] = int.class;
      i[26] = "java/lang/Integer";
      g[27] = "\u007fm&sMitb7<*qp~1p\u000f`";
      g[28] = "iM\bVjGiM\u001f\nfHs\u0006\u001f\u0014f]twJK?";
      g[29] = "\u001eGf\\~/\u0002]d\u0000d;\u0012^/\u0011c(\u0014\u001br\u0017x.\u0018[f\\I4\u0004XR\u0017x.\u0018[f";
      g[30] = "|]\u007f\u0017m?`G}Kw+pD6Zs#vAl\u0017~:z\u0001mMv&`\u0001JVk+gFwWJ>zCk";
      g[31] = "yh";
      g[32] = "\u0014 ee*\u0017\b:g90\u0003\u00189,(4\u000b\u001e<ve9\u0012\u0012|g==\f\u000f!,;4\u0003\u00027pe\u001d\u0014\u001e<v\u00067\u0014\u001e";
      g[33] = "6\u0004cs\u0011\u001c6\u0004t/\u001d\u0013,Ot1\u001d\u0006+>%nOM";
      g[34] = "`\u001bnC@w`\u001by\u001fLxzPy\u0001Lm}!(U\u001c&";
      g[35] = "fk\u00193\b\u0018fk\u000eo\u0004\u0017| \u000eq\u0004\u0002{Q_.RE";
      g[36] = "Yvsgm}Elq;wiUo:*saSj`g~x_*q?zfBw:9siOafgZ~Sj`\u0004p~S Y&jfB";
      g[37] = "]m\fZ\u0002WAw\u000e\u0006\u0018CQtE\u0017\u001fPW1\u0018\u0011\u0004V[q\fZ2M]s\u000e\u0015\u001eqWk\u001f\u001d\u001eE";
      g[38] = "<\u0004i;\n=7\u000bxtf>9\tz;J";
      g[39] = "$\n\u000eH>k8\u0010\f\u0014$\u007f(\u0013G\u0005 w.\u0016\u001dH%s;\u0014G\u0003:{%\f\u001aH+\u007f&\u001dGϚ";
      g[40] = "\u001c\u001d\u0007\u0012'T\u001c\u001d\u0010N+[\u0006V\u0010P+N\u0001'A\nr\r";
      g[41] = "Wi%}\u001d3Wi2!\u0011<M\"2?\u0011)JScfI";
      g[42] = "U<|L\u0013%U<k\u0010\u001f*Owk\u000e\u001f?H\u0006:TK";
      g[43] = "\u0005t3\r\f\u007f\u0019n1Q\u0016k\tmz@\u0011x\u000f(7L\u0013g\u000bh0\r\u001br\tc$W\u0017e\u0004uzg\u0017y\u001ag @\u0016O\u0012e1S\nc\u0005h";
      g[44] = "&\u0012\u0006<G}-\u001d\u0017s:e>\u001a\u001e:";
      g[45] = "9\u0012vaL6%\bt=V\"5\u000b?,R*3\u000eea_3?Nw*_7#\u0012taS,2\u0015}*\u0010\u000e9\u0004d#[\u00007\u0014t(Q1/";
      g[46] = "'d 1<\u001a;~\"m&\u000e+}i|\"\u0006-x31/\u001f!8!z/\u001b=d\"1#\u0000,c+z`\"'r2s+";
      g[47] = "\u0016rwnb\u0016?Kkt`J%_{w+[\"L}2v]9Jqrb\u0016\u001e[lhlV*\u0005";
      g[48] = "c5lRX\u0015\u007f/n\u000eB\u0001o,%\u001fE\u0012iih\u0013G\rm)oRK\u0012k2f\u0019D\u0014\"\u0014\u007f\u000eC\u000ek\u0004j\f^\u0015~\"";
      g[49] = "I1\u0002:t\u0000\u0012=\u0000\u000b!\u000f\tl\u0018g\u0013\\M1@\u000b/\u0004\u0011t\re{\u0007\u001f6\u007fg>S\u0016cNl6\u0000J\f";
      g[50] = "G\bXR\u001e\u0007\u001c\u0004ZcK\b\u0007UB\u000fy\\K\n\u0014S.T\u001b_J\u0011\u0015\u0001\u001d\tJc";
      g[51] = "K+N\u001bu\u0002\u0002+AL\u000b\u0003\u0011%UI\\THp\u000b\u0014\u000bQ\n.\nOl\u0004L&X";
      g[52] = "\u001b\u001b\u0013\u000f1;TF\u001e\u0001A<F\u0007\u0015\u0005-\u000e\u0016KOSAgLC\u0018\u000e=dA\tIb";
      g[53] = "M0K`\u000ea\u00193E\"|jK*O\u007f\u0010X\u0019m\u0016(M\u000f\u00176Ew\u000e4B0\u0013w|";
      g[54] = "BjTC\u0006\\\u001c~VI6MAzoXR_A\u0006_CDA\u0011wMTXZ,";
      g[55] = "}j\u0012cK\u0006$hD2{\u0007vx\u001c8\u00175'5BdKb|gL/C\u0018}j\u0001&{\u0004uj@o\u001f]w<\u0011_";
      g[56] = "KN%\u000bbR\u0010B':7]\u000b\u0013?V\u0005\nKCb\nR\\\rB;UcW\u0005\u0011g:";
      g[57] = "X<,\u000f5b\u0011<#XKc\u000227]\u001c4[do\nK1\u00199h[,d_1:";
      g[58] = "\u0010I\u0012qq[\u0003\u001f\u0017p\u0001K\u0018\u0018M\u007fV\u001cGE\u0016\u0013cW@\rRld\u001c@\u001a";
      g[59] = ";[F9_5i_[?eˁ\u0004SF0\u0001%~RQ;\t";
      g[60] = "l\u0003\u0010o\u0016,m^\u001fa|/r\u0003\u0015a\u0015#K\r\u0015q\u0011Ey\u001e@o\u0013tr\u0016\u00133|";
      g[61] = "\u0005yuuF^P\u007f#u4\u000bUt{vc\\\u000f$&\u001a\u000f[]#%j\fT\u000fr";
      g[62] = "\u0001\u0005\r+|CNP\\&\u0003_q\u0011W6i\u0014@W\u0014 as\u000fU\u001f.dBI\u0016\t&\u0003";
      g[63] = "\u0006xy lB]t{\u00119MF%c}\u000b\u001f\u0001|4 \\\u0011Z/kcgD\\yk\u0011";
      g[64] = "\u0011M|F|aD\u000bt\u0014\u0016c@Kz\u001azQ\u001d\f*L\u0016lSE'AmjO\fp}";
      g[65] = "D#?]uR\u001cz>\u001f\u0012XL?\u0011\u0004nBF%TRrIN1o\u0007t\u001fNC9\u001fp\u0019\u0010z=S)G!";
      g[66] = "\nYHi%aO\u0001K<L?]C\u0010? \r\u000e\u0007MgL1V[\b*\"eUUJX  \u0001\\\u001fi+(R\u0000p";
      g[67] = "\u001cHPi aGDRXun\\\u0015J4G=\u0019L\u001dX)j\u0019\u0011\u001dg`zG\f-aioDH\u0017(/l\u001bu";
      g[68] = "\u0004:QmL0AbR8%nS \t;I\\\u0004gRe\u001a\u000b\u0005b\u0000f\u001f{\u0006mR7%";
      g[69] = "[U~\u0019l\u000e\tQc\u001fVЦdFt\\;\u001e\t\u0001:Y8";
      g[70] = "T\u0018:6!\u0018\u0001\u001el6SF\b\u00040>?t\\@jhS\u0012\u0005\u0012?+hG\u0003D?Y";
      g[71] = "\u0010Ra3\u001a~BV|5 Ņ/AkvMnB\u0006%sN";
      g[72] = "\u001b0B$X\u0017CiCf?\t\u0013,l}C\u0007\u00196)+_\f\u0011\"\u0012~YZ\u0011P";
      g[73] = "QKp0E \u0011I{(>ρ+Qdv\u0007q\u0014Ig)E\u001e";
      g[74] = "nrkn\u0015Ho/d`\u007f_~qw`8O\u0017yp<\u001cN&rxo@!nrkn\u0015Ho/d`\u007f";
      g[75] = "[M1^DWE\u00178\u001c8YN[\u001cBDW_VQO^R[U?\u001b]\\\u0019'";
      g[76] = "458\u0007VU0;+\r,^>w6P@lj1l\r\u0017;?qgTC\n4y4\b,";
      g[77] = "BsMW(\u0011\u001e,\u0010\u001aR\u0014XzL\u0001;\u0017\"wJ\u001d9\bN,\u0016\u001a<s";
      g[78] = "\u0004=#jN%V9>ltǶ;.)/\u00195Vig*\u001a";
      g[79] = "j#\\}zs8'A{@ӪUrA}qgn7\u0019~$\u000ee(A(0l*uL&@b/yD*qi'*\u0018E";
      g[80] = "jpz]o'8tg[UĤUw{T65d|s\u0007j";
      g[81] = "Gv:\u001d\n9\u0002.9Hcg\u0010lbK\u000fUG+9\u0016Z\u0002F.k\u0016YrE!9Gc";
      g[82] = "$g\u00077-dqaQ7_:x{\r?3\b,?Ti_num\u0002*d;s;\u0002Xn?\u007fh\u001fc;9)hm";
      g[83] = "bO.pJ\u000b-\u0012#~:\f?S(zV>o\u0010u$:\u0000)L/pE\u0007m\u00115\u001d";
      g[84] = "\f\u0004[2\u0011<Y\u0002\r2ci\\\tU14>\u0006Y\n]RgW\u000bCf\u0007a\u0001\u000b";
      g[85] = "o]\u0016\u0014Yv=Y\u000b\u0012czPN\u001cQ\u000ef=\tRT\r";
      g[86] = "1oU5|\u0018\"9P4\f\b9>\n;[_giRW0[%b^5kW'";
      g[87] = "\u0019d|[\u0003uMgr\u0019q~\u001f~xD\u001dLK2'\u0012@\u001bCbrL\u0003 \u0016d$Lqv\u000e`\"\u0012HrB9|#";
      g[88] = "P=\u000fO`[H>P\r\u000f\u0001G3S\u0011c3\u0010q\tN3d\u00165UMe\u0003Cs]\u001f\u000f";
      g[89] = "*(\"mD\u000beu/c4\fw4$gX> s\u007f9\u000bi!v-:\u000e\u0019\"y\u007fk4";
      g[90] = "\u0019\u001d\u001c\u0001\u0005>P\rB\u001c5oA\u0019A\tb?\u0019J\u0014e\fh\u0019\u0010\u0015ZExG\r";
      g[91] = " Ew<6\u0000v\u00004$\u000eW\"H1A`C=[p0rT!@M";
      g[92] = "~}qxu`xzusOahd(s#S< w+Oxc~wz4j}}+\u0014";
      g[93] = "\u0000\u0007\ri.q\u0013\u0006Y/Q;}D\rc;pL\u0002Nu3\u0017\u0003\u0000E{6&ECSsQ";
      g[94] = ")\u001a\r\u0018\u0015I:\r\u0015LlR4\u0005\nL\u0010T2h\u001fXVNpYI\u001d\u0015VH";
      g[95] = "d\u0000I\b\u0005\u0015!XJ]lK3\u001a\u0011^\u0000ycYL\u0000lG%\u0005\u0016T\u0013@aX\f9";
      g[96] = "\u0013-\u0003M\"(Or^\u0000X\r=\u0006c\u001d=*C2\u0001Abw\u000e";
      g[97] = "_Pf\u0019\u0015V\\EtW{\u001cLMxR\u0007\u000b[ytU\u0007\u0007GMb)\u000bYB\u0012cN\t\n\\A\u0019D\u0007\u0004\u001b\u0013 @K]E\"";
      g[98] = "_\u0001\fH>7\u0010\\\u0001FN0\u0002\u001d\nB\"\u0002UZQ\u001fwUT_\u0003\u001ft%WPQNN";
      g[99] = "e\u0019\u0015Omg>\u0015\u0017~8h%D\u000f\u0012\n<i\u001bYO]49N\u0007\ffa?\u0018\u0007~0y;\u001eYG45b@h";
      g[100] = "\u0016ox>Nj@*;&v;\u0010i\u0004.\u0006'y~8r\u00154Hu0!I[";
      g[101] = " O~aw\"i\t}>J}tJrb&O&\u0007*4JrgD/91t{\rx\u0005";
      g[102] = "Sd\u0011\u000e\fIT/\u0011\u0019wS\\jH\u0011\u001ba\b&\u0011OM6PdUK\u000eLCsM\u001fw";
      g[103] = "cX\u001eW\u0010A*X\u0011\u0000n@9V\u0005\u00059\u0017`\u0002]Vn\u0012\"]Z\u0003\tGdU\b";
      g[104] = "0\t CW\u0011|\u00177L3˔\fK?\u000b\n\u00036\u00195OMl";
      g[105] = ";1Mqy\u001f8<\u0007 \u0015\rd;\u0011pBZ>lO\u001c.]llOl-R>=";
      g[106] = "\n^,\u0016~]XZ1\u0010D`5M&S)MX\nhV*";
      g[107] = " %D\b\u0006'r!Y\u000e<3\u001fqZPX3d6\\K\u0006Z +_TU!g-D\n<";
      g[108] = "H}$+FFK*c<&FHkL?Y=Ll~1KBK(#+&PYu'g\u001fT\u0015,yV";
      g[109] = "\u001fML\n\u0011[\u0018\u0006L\u001djA\u0010C\u0015\u0015\u0006sM\u0002MJjB\u0013QIB\u000e\u001b\u0011\u0007\u0018r\r\u001a\u0013\u000f\u000f\u001c\t\u0014\u0000\u0005u";
      g[110] = "GR\u0019#I2\u0012TO#;l\u001bN\u0013+W^O\nIr;8\u0016X\u001c>\u0000m\u0010\u000e\u001cL\u00007\u001f\bI<\u00038MYs";
      g[111] = "y\u000e6\u0017>PzYq\u0000^Py\u0018W\u000b\"@tdf\u0011=Ly\u001baU`V\u0014\ts\bd\u001a-\r?Q:+";
      g[112] = "V\u000f6zQ\u000b\u0019R;t!\f\u000b\u00130pM>XRi/!\u0005\u001c^3x\u0010\u000e\u0014\ro\u0017";
      g[113] = "I+L(\u001f,\u001b/Q.%ϵv\u007f\\k\u001dk\u000b-Xv\u001b";
      g[114] = "\rH\u001ebp3VD\u001cS%<M\u0015\u0004?\u0017l\u0001ORS~6\t\u0018\u000f/};CIc";
      g[115] = "!\u00146+sKdL5~\u001a\u0015v\u000en}v'!I5#*p Lg  \u0000#C5q\u001a";
      g[116] = "\u0018$C\"!\u0006\r?\u0011&X?!\u00146TX\u001e\f\u007fHa>\u000b\u0017-L";
      g[117] = "fQ)>+z=]+\u000f~u&\f3cL%eWe\u000fp~>\u0014&a$}0VTf`{=\u0001+a$&'l";
      g[118] = "$f\u0012\\U\u001d'|I[1\u0010*euYM\u0016;xHXJ\u007fvyEQCD#\u007f\u0013Q1\u001b \"VW\r\u0019,h\u0011>";
      g[119] = "\"\u000frP\\+gWq\u00055uu\u0015*\u0006YG%VpY5!x\u0003%\u0013\u000et~U%a";
      g[120] = "0A\u00130-P\u007f\u001c\u001e>]Wm]\u0015:1e;\u001aHbd21A\u001f2/\tdGI2]";
      g[121] = ")\u0000{d$\u0003y\u0000h;D\u0006(cxd\u007f\u00013\u001dk2z\u0000";
      g[122] = "Y\u0001.s;R\f\u0007xsI\f\u0005\u001d${%>QY\u007f'IRV\b~&9QYZ/\u001c";
      g[123] = "\u0016U\nb0vVW\u0001zK lI\n~t&\u0017[\u0014}(H\u0001I\u000e\"zq\u0005\u0005W|K";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(1624924838997205L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1624924838997205L, 0L);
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
               var23 = D(1624924838997205L, 0L);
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
         if (var8 != 249 && var8 != 232 && var8 != 'X' && var8 != 'C') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 199) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7BB173" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
