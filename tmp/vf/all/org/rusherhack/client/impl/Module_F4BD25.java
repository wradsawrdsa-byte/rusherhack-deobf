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
import net.minecraft.class_2680;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_8ADD44;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_F4BD25 extends ToggleableModule {
   private int Ζ;
   private boolean ŀ;
   private final EnumSetting<Enum_1D0640> а;
   private static final long a = C_D10D50.a(7544622754435610035L, -2284971055755905076L, MethodHandles.lookup().lookupClass()).a(262084379708004L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[124];
   private static final String[] g = new String[124];

   public static boolean ն(class_1297 var0) {
      long var1 = a ^ 32756364566736L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      return d<"Þ">(var0, (boolean)var10001, 6764663239402557987L, var1);
   }

   public static class_2680 Ί(class_1297 param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 003: ldc2_w 130190522514908
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4547773938283078527
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: aload 5
      // 01a: ifnull 041
      // 01d: ifnonnull 03f
      // 020: goto 030
      // 023: ldc2_w -4543660712154441278
      // 026: lload 3
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: aconst_null
      // 031: areturn
      // 032: ldc2_w -4543660712154441278
      // 035: lload 3
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 6
      // 041: dup
      // 042: ldc2_w -4543427102362229971
      // 045: lload 3
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 04b: astore 0
      // 04c: ldc2_w -4544635270647097511
      // 04f: lload 3
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 055: astore 7
      // 057: aload 0
      // 058: ldc2_w -4543762536792653363
      // 05b: lload 3
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield net/minecraft/class_243.field_1351 D
      // 061: dload 1
      // 062: dadd
      // 063: dstore 1
      // 064: new net/minecraft/class_2338
      // 067: dup
      // 068: aload 7
      // 06a: ldc2_w -4545043239101367073
      // 06d: lload 3
      // 06e: pop2
      // 06f: pop2
      // 070: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 073: dload 1
      // 074: ldc2_w -4546375242530319539
      // 077: lload 3
      // 078: pop2
      // 079: pop2
      // 07a: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 07d: aload 7
      // 07f: ldc2_w -4545980774563614998
      // 082: lload 3
      // 083: pop2
      // 084: pop2
      // 085: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 088: invokespecial net/minecraft/class_2338.<init> (III)V
      // 08b: astore 0
      // 08c: ldc2_w -4548506905804729306
      // 08f: lload 3
      // 090: pop2
      // 091: pop2
      // 092: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 095: ldc2_w -4544114309714344214
      // 098: lload 3
      // 099: pop2
      // 09a: pop2
      // 09b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 09e: aload 0
      // 09f: ldc2_w -4546960572859900152
      // 0a2: lload 3
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_2338
      // 0a8: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0ab: dup
      // 0ac: astore 0
      // 0ad: aload 5
      // 0af: ifnull 132
      // 0b2: ldc2_w -4545937110157993868
      // 0b5: lload 3
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0bb: instanceof net/minecraft/class_2402
      // 0be: ifeq 131
      // 0c1: goto 0d1
      // 0c4: ldc2_w -4543660712154441278
      // 0c7: lload 3
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: aload 0
      // 0d2: aload 5
      // 0d4: ifnull 132
      // 0d7: goto 0e7
      // 0da: ldc2_w -4543660712154441278
      // 0dd: lload 3
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: ldc2_w -4547957579246850256
      // 0ea: lload 3
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual net/minecraft/class_4970$class_4971.method_51367 ()Z
      // 0f0: ifne 131
      // 0f3: goto 103
      // 0f6: ldc2_w -4543660712154441278
      // 0f9: lload 3
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: aload 0
      // 104: ldc2_w -4545937110157993868
      // 107: lload 3
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 10d: aload 0
      // 10e: ldc2_w -4548385022989777617
      // 111: lload 3
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_2680
      // 117: invokevirtual net/minecraft/class_4970.method_9545 (Lnet/minecraft/class_2680;)Lnet/minecraft/class_3610;
      // 11a: ldc2_w -4543226993351352607
      // 11d: lload 3
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual net/minecraft/class_3610.method_15759 ()Lnet/minecraft/class_2680;
      // 123: areturn
      // 124: ldc2_w -4543660712154441278
      // 127: lload 3
      // 128: pop2
      // 129: pop2
      // 12a: checkcast net/minecraft/class_151
      // 12d: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 130: athrow
      // 131: aload 0
      // 132: areturn
   }

   @Subscribe
   private void ҩ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 03: ldc2_w 18004887851567
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1220359249269181582
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -1218907569578752364
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 21: ldc2_w -1224908839411352611
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: ldc2_w -1218028978230945603
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: getstatic org/rusherhack/client/impl/Enum_1D0640.DOLPHIN Lorg/rusherhack/client/impl/Enum_1D0640;
      // 33: if_acmpne 44
      // 36: return
      // 37: ldc2_w -1224193293155568079
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: ldc2_w -1219610075116586027
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d: ldc2_w -1217484977877878661
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 56: ldc2_w -1216130588991184446
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 5f: dup
      // 60: astore 0
      // 61: aload 4
      // 63: ifnull 7a
      // 66: ifnull fd
      // 69: goto 79
      // 6c: ldc2_w -1224193293155568079
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 0
      // 7a: ldc2_w -1223911041991058658
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast net/minecraft/class_1297
      // 83: invokestatic org/rusherhack/client/impl/Module_F4BD25.Ƒ (Lnet/minecraft/class_1297;)Z
      // 86: aload 4
      // 88: ifnull c7
      // 8b: ifeq fd
      // 8e: goto 9e
      // 91: ldc2_w -1224193293155568079
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: aload 0
      // 9f: aload 4
      // a1: ifnull cb
      // a4: goto b4
      // a7: ldc2_w -1224193293155568079
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: instanceof net/minecraft/class_1690
      // b7: goto c7
      // ba: ldc2_w -1224193293155568079
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: ifne fd
      // ca: aload 0
      // cb: dup
      // cc: ldc2_w -1216646444563256906
      // cf: lload 2
      // d0: pop2
      // d1: pop2
      // d2: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // d5: ldc2_w -1216221917141129139
      // d8: lload 2
      // d9: pop2
      // da: pop2
      // db: getfield net/minecraft/class_243.field_1352 D
      // de: ldc2_w 0.1
      // e1: aload 0
      // e2: ldc2_w -1216646444563256906
      // e5: lload 2
      // e6: pop2
      // e7: pop2
      // e8: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // eb: ldc2_w -1218345135345787256
      // ee: lload 2
      // ef: pop2
      // f0: pop2
      // f1: getfield net/minecraft/class_243.field_1350 D
      // f4: ldc2_w -1216880108890367527
      // f7: lload 2
      // f8: pop2
      // f9: pop2
      // fa: invokevirtual net/minecraft/class_1297.method_18800 (DDD)V
      // fd: return
   }

   @Subscribe
   private void ͽ(C_8ADD44 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 003: ldc2_w 5582762016353
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4368917384689836228
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -4369750073542481190
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -4373511367603497069
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -4371125609886927629
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/Enum_1D0640.DOLPHIN Lorg/rusherhack/client/impl/Enum_1D0640;
      // 033: if_acmpne 044
      // 036: return
      // 037: ldc2_w -4373875000597161345
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ldc2_w -4369329007044716645
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -4373730365049273001
      // 050: lload 2
      // 051: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: aload 1
      // 057: ldc2_w -4371534842998942511
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.Р ()Lnet/minecraft/class_2338;
      // 060: ldc2_w -4371372715671488397
      // 063: lload 2
      // 064: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3610; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -4370332738116690386
      // 06c: lload 2
      // 06d: invokedynamic ß (JJ)Lnet/minecraft/class_3611; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w -4369915721447035041
      // 075: lload 2
      // 076: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 4
      // 07d: ifnull 0af
      // 080: ifeq 094
      // 083: goto 093
      // 086: ldc2_w -4373875000597161345
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: return
      // 094: ldc2_w -4369329007044716645
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09d: ldc2_w -4371716853134994379
      // 0a0: lload 2
      // 0a1: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w -4371444559483761229
      // 0a9: lload 2
      // 0aa: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 4
      // 0b1: ifnull 0f2
      // 0b4: ifne 10a
      // 0b7: goto 0c7
      // 0ba: ldc2_w -4373875000597161345
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: ldc2_w -4369329007044716645
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d0: ldc2_w -4371716853134994379
      // 0d3: lload 2
      // 0d4: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w -4370158821327647093
      // 0dc: lload 2
      // 0dd: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: goto 0f2
      // 0e5: ldc2_w -4373875000597161345
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: aload 4
      // 0f4: ifnull 126
      // 0f7: ifeq 10b
      // 0fa: goto 10a
      // 0fd: ldc2_w -4373875000597161345
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: return
      // 10b: ldc2_w -4369329007044716645
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 114: ldc2_w -4371716853134994379
      // 117: lload 2
      // 118: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -4370397291512307864
      // 120: lload 2
      // 121: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 4
      // 128: ifnull 15b
      // 12b: ifne 173
      // 12e: goto 13e
      // 131: ldc2_w -4373875000597161345
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: ldc2_w -4370738457343039201
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 147: ldc_w 3.0
      // 14a: fcmpl
      // 14b: goto 15b
      // 14e: ldc2_w -4373875000597161345
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: aload 4
      // 15d: ifnull 18f
      // 160: ifle 174
      // 163: goto 173
      // 166: ldc2_w -4373875000597161345
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: return
      // 174: ldc2_w -4369329007044716645
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17d: ldc2_w -4371716853134994379
      // 180: lload 2
      // 181: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w -4373595470307788976
      // 189: lload 2
      // 18a: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: istore 0
      // 190: ldc2_w -4369329007044716645
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 199: ldc2_w -4371716853134994379
      // 19c: lload 2
      // 19d: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: bipush 2
      // 1a3: bipush 5
      // 1a4: iand
      // 1a5: bipush 1
      // 1a6: dup
      // 1a7: pop2
      // 1a8: ldc2_w -4372447984847614830
      // 1ab: lload 2
      // 1ac: invokedynamic Þ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: aload 4
      // 1b3: ifnull 22f
      // 1b6: ifne 21b
      // 1b9: goto 1c9
      // 1bc: ldc2_w -4373875000597161345
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: ldc2_w -4369329007044716645
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d2: ldc2_w -4371716853134994379
      // 1d5: lload 2
      // 1d6: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ldc2_w -4372578660930318964
      // 1de: lload 2
      // 1df: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: bipush 3
      // 1e5: bipush 3
      // 1e6: ixor
      // 1e7: bipush 1
      // 1e8: dup
      // 1e9: pop2
      // 1ea: ldc2_w -4372447984847614830
      // 1ed: lload 2
      // 1ee: invokedynamic Þ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: aload 4
      // 1f5: ifnull 233
      // 1f8: goto 208
      // 1fb: ldc2_w -4373875000597161345
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast net/minecraft/class_151
      // 204: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 207: athrow
      // 208: ifeq 232
      // 20b: goto 21b
      // 20e: ldc2_w -4373875000597161345
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: checkcast net/minecraft/class_151
      // 217: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21a: athrow
      // 21b: bipush 1
      // 21c: dup
      // 21d: dup
      // 21e: pop2
      // 21f: goto 22f
      // 222: ldc2_w -4373875000597161345
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: checkcast net/minecraft/class_151
      // 22b: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22e: athrow
      // 22f: goto 236
      // 232: bipush 0
      // 233: bipush 1
      // 234: dup
      // 235: pop2
      // 236: istore 6
      // 238: iload 0
      // 239: aload 4
      // 23b: ifnull 2f3
      // 23e: ifne 2f2
      // 241: goto 251
      // 244: ldc2_w -4373875000597161345
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: checkcast net/minecraft/class_151
      // 24d: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 250: athrow
      // 251: iload 6
      // 253: aload 4
      // 255: ifnull 2f3
      // 258: goto 268
      // 25b: ldc2_w -4373875000597161345
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: checkcast net/minecraft/class_151
      // 264: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 267: athrow
      // 268: ifeq 2f2
      // 26b: goto 27b
      // 26e: ldc2_w -4373875000597161345
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: checkcast net/minecraft/class_151
      // 277: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27a: athrow
      // 27b: ldc2_w -4369329007044716645
      // 27e: lload 2
      // 27f: pop2
      // 280: pop2
      // 281: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 284: ldc2_w -4371716853134994379
      // 287: lload 2
      // 288: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: ldc2_w -4372137568624241626
      // 290: lload 2
      // 291: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: ldc2_w -4374082172195437968
      // 299: lload 2
      // 29a: pop2
      // 29b: pop2
      // 29c: getfield net/minecraft/class_243.field_1351 D
      // 29f: aload 1
      // 2a0: ldc2_w -4371534842998942511
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.Р ()Lnet/minecraft/class_2338;
      // 2a9: ldc2_w -4369061612957577915
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 2b2: i2d
      // 2b3: dcmpl
      // 2b4: aload 4
      // 2b6: ifnull 2f3
      // 2b9: goto 2c9
      // 2bc: ldc2_w -4373875000597161345
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: checkcast net/minecraft/class_151
      // 2c5: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c8: athrow
      // 2c9: iflt 2f2
      // 2cc: goto 2dc
      // 2cf: ldc2_w -4373875000597161345
      // 2d2: lload 2
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: checkcast net/minecraft/class_151
      // 2d8: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2db: athrow
      // 2dc: bipush 5
      // 2dd: bipush 2
      // 2de: ishr
      // 2df: dup
      // 2e0: dup
      // 2e1: pop2
      // 2e2: goto 2f6
      // 2e5: ldc2_w -4373875000597161345
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: checkcast net/minecraft/class_151
      // 2ee: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f1: athrow
      // 2f2: bipush 0
      // 2f3: bipush 1
      // 2f4: dup
      // 2f5: pop2
      // 2f6: istore 0
      // 2f7: iload 0
      // 2f8: ifne 309
      // 2fb: return
      // 2fc: ldc2_w -4373875000597161345
      // 2ff: lload 2
      // 300: pop2
      // 301: pop2
      // 302: checkcast net/minecraft/class_151
      // 305: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 308: athrow
      // 309: aload 1
      // 30a: ldc2_w -4369041378417797952
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.ы ()Lnet/minecraft/class_265;
      // 313: dup
      // 314: astore 0
      // 315: ldc2_w -4370928629100537273
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 31e: aload 4
      // 320: ifnull 360
      // 323: ifne 337
      // 326: goto 336
      // 329: ldc2_w -4373875000597161345
      // 32c: lload 2
      // 32d: pop2
      // 32e: pop2
      // 32f: checkcast net/minecraft/class_151
      // 332: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 335: athrow
      // 336: return
      // 337: aload 5
      // 339: ldc2_w -4369750073542481190
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 342: ldc2_w -4373511367603497069
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 34b: checkcast org/rusherhack/client/impl/Enum_1D0640
      // 34e: ldc2_w -4370500939376185620
      // 351: lload 2
      // 352: pop2
      // 353: pop2
      // 354: getstatic org/rusherhack/client/impl/Enum_1D0640.SOLID Lorg/rusherhack/client/impl/Enum_1D0640;
      // 357: ldc2_w -4372735966071330591
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 360: aload 4
      // 362: ifnull 402
      // 365: ifne 3c9
      // 368: goto 378
      // 36b: ldc2_w -4373875000597161345
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: checkcast net/minecraft/class_151
      // 374: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 377: athrow
      // 378: aload 5
      // 37a: ldc2_w -4369750073542481190
      // 37d: lload 2
      // 37e: pop2
      // 37f: pop2
      // 380: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 383: ldc2_w -4373511367603497069
      // 386: lload 2
      // 387: pop2
      // 388: pop2
      // 389: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 38c: checkcast org/rusherhack/client/impl/Enum_1D0640
      // 38f: ldc2_w -4368773650593826061
      // 392: lload 2
      // 393: pop2
      // 394: pop2
      // 395: getstatic org/rusherhack/client/impl/Enum_1D0640.STRICT Lorg/rusherhack/client/impl/Enum_1D0640;
      // 398: ldc2_w -4372735966071330591
      // 39b: lload 2
      // 39c: pop2
      // 39d: pop2
      // 39e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3a1: aload 4
      // 3a3: ifnull 402
      // 3a6: goto 3b6
      // 3a9: ldc2_w -4373875000597161345
      // 3ac: lload 2
      // 3ad: pop2
      // 3ae: pop2
      // 3af: checkcast net/minecraft/class_151
      // 3b2: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b5: athrow
      // 3b6: ifeq 461
      // 3b9: goto 3c9
      // 3bc: ldc2_w -4373875000597161345
      // 3bf: lload 2
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: checkcast net/minecraft/class_151
      // 3c5: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c8: athrow
      // 3c9: aload 5
      // 3cb: ldc2_w -4369750073542481190
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 3d4: ldc2_w -4373511367603497069
      // 3d7: lload 2
      // 3d8: pop2
      // 3d9: pop2
      // 3da: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3dd: checkcast org/rusherhack/client/impl/Enum_1D0640
      // 3e0: ldc2_w -4368773650593826061
      // 3e3: lload 2
      // 3e4: pop2
      // 3e5: pop2
      // 3e6: getstatic org/rusherhack/client/impl/Enum_1D0640.STRICT Lorg/rusherhack/client/impl/Enum_1D0640;
      // 3e9: ldc2_w -4372735966071330591
      // 3ec: lload 2
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3f2: goto 402
      // 3f5: ldc2_w -4373875000597161345
      // 3f8: lload 2
      // 3f9: pop2
      // 3fa: pop2
      // 3fb: checkcast net/minecraft/class_151
      // 3fe: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 401: athrow
      // 402: ifeq 441
      // 405: ldc2_w -4369329007044716645
      // 408: lload 2
      // 409: pop2
      // 40a: pop2
      // 40b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 40e: ldc2_w -4371716853134994379
      // 411: lload 2
      // 412: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: ldc2_w -4372578660930318964
      // 41a: lload 2
      // 41b: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: ifnull 441
      // 423: goto 433
      // 426: ldc2_w -4373875000597161345
      // 429: lload 2
      // 42a: pop2
      // 42b: pop2
      // 42c: checkcast net/minecraft/class_151
      // 42f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 432: athrow
      // 433: ldc2_w -4369679981816011853
      // 436: lload 2
      // 437: pop2
      // 438: pop2
      // 439: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 43c: astore 0
      // 43d: aload 1
      // 43e: goto 47e
      // 441: new net/minecraft/class_238
      // 444: dup
      // 445: dconst_0
      // 446: dup2
      // 447: dup2_x2
      // 448: ldc2_w 0.99
      // 44b: dconst_1
      // 44c: dup2_x2
      // 44d: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 450: ldc2_w -4372836411640593363
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: checkcast net/minecraft/class_238
      // 459: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 45c: astore 0
      // 45d: aload 1
      // 45e: goto 47e
      // 461: new net/minecraft/class_238
      // 464: dup
      // 465: dconst_0
      // 466: dup2
      // 467: dup2_x2
      // 468: ldc2_w 0.9
      // 46b: dconst_1
      // 46c: dup2_x2
      // 46d: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 470: ldc2_w -4372836411640593363
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: checkcast net/minecraft/class_238
      // 479: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 47c: astore 0
      // 47d: aload 1
      // 47e: aload 0
      // 47f: ldc2_w -4369228691821388349
      // 482: lload 2
      // 483: pop2
      // 484: pop2
      // 485: checkcast net/minecraft/class_265
      // 488: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.à (Lnet/minecraft/class_265;)V
      // 48b: return
   }

   @Override
   public void setToggled(boolean var1) {
      long var2 = a ^ 20128746595066L;
      super.setToggled(var1);
      long var6 = 6900475488125481345L;
      long var10002 = 6905249804629376681L;
      C_C80E8A.ˁ.Ƙ(var1);
   }

   @Subscribe
   private void Ζ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 003: ldc2_w 109746768823645
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -548847570052930560
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -547220655840210458
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -544288668421165905
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -546410371557912625
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/Enum_1D0640.DOLPHIN Lorg/rusherhack/client/impl/Enum_1D0640;
      // 033: if_acmpne 044
      // 036: return
      // 037: ldc2_w -544732008244190909
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ldc2_w -549051399323112281
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -546927403810885879
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 056: ldc2_w -544450858479530900
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast net/minecraft/class_1297
      // 05f: invokestatic org/rusherhack/client/impl/Module_F4BD25.Ƒ (Lnet/minecraft/class_1297;)Z
      // 062: aload 4
      // 064: ifnull 0ba
      // 067: ifeq 133
      // 06a: goto 07a
      // 06d: ldc2_w -544732008244190909
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: ldc2_w -549051399323112281
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 083: ldc2_w -546927403810885879
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 08c: aload 4
      // 08e: ifnull 0df
      // 091: goto 0a1
      // 094: ldc2_w -544732008244190909
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: ldc2_w -547930546610346924
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual net/minecraft/class_746.method_5715 ()Z
      // 0aa: goto 0ba
      // 0ad: ldc2_w -544732008244190909
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast net/minecraft/class_151
      // 0b6: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b9: athrow
      // 0ba: ifne 133
      // 0bd: ldc2_w -549051399323112281
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c6: ldc2_w -546927403810885879
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0cf: goto 0df
      // 0d2: ldc2_w -544732008244190909
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: ldc2_w -549051399323112281
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e8: ldc2_w -546927403810885879
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f1: ldc2_w -544007281288846618
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 0fa: ldc2_w -545657743812837569
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield net/minecraft/class_243.field_1352 D
      // 103: ldc2_w 0.1
      // 106: ldc2_w -549051399323112281
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10f: ldc2_w -546927403810885879
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 118: ldc2_w -544007281288846618
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 121: ldc2_w -547783025648629254
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: getfield net/minecraft/class_243.field_1350 D
      // 12a: ldc2_w -546140876486157185
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: invokevirtual net/minecraft/class_1297.method_18800 (DDD)V
      // 133: return
   }

   public Module_F4BD25() {
      long var1 = a ^ 6213114586807L;
      int var10001 = 3 >> 1;
      int var10003 = 2 & 5;
      short var10005 = 4885;
      long var10006 = 2551900675928083157L ^ var1;
      short var10 = 17262;
      long var10007 = 1480946154112850604L ^ var1;
      var10007 = -2622875081631263686L;
      super("Jesus", "Allows you to walk on water", ModuleCategory.MOVEMENT);
      short var12 = 1846;
      long var10008 = 8212774373764030199L ^ var1;
      var10008 = -2630003970329790217L;
      var10008 = -2625919397535959494L;
      this.а = new EnumSetting<>("Mode", Enum_1D0640.SOLID);
      boolean var7 = true;
      long var10004 = -2627702292078947864L;
      this.Ζ = var10003;
      int var4 = 1;
      Setting[] var3 = new Setting[var10001];
      var4 = (boolean)1;
      var4 = 3 >> 2;
      var7 = true;
      long var9 = -2626293746673356276L;
      var3[var4] = this.а;
      d<"V">(this, var3, -2626521918919210583L, var1);
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 23851493825866L;
      long var10001 = 2337535157488683505L;
      var10001 = 2337412448913501410L;
      return this.а.getDisplayValue();
   }

   public static boolean ԑ(class_1297 param0, boolean param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 003: ldc2_w 107639706416814
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -3778211952376571917
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 6
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: aload 6
      // 01c: ifnull 04a
      // 01f: ifnonnull 048
      // 022: goto 033
      // 025: ldc2_w -3781973471428554064
      // 028: lload 4
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: bipush 5
      // 034: bipush 3
      // 035: ishr
      // 036: bipush 1
      // 037: dup
      // 038: pop2
      // 039: ireturn
      // 03a: ldc2_w -3781973471428554064
      // 03d: lload 4
      // 03f: pop2
      // 040: pop2
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: aload 10
      // 04a: ldc2_w -3782858129532835745
      // 04d: lload 4
      // 04f: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w -3782100619212289345
      // 057: lload 4
      // 059: pop2
      // 05a: pop2
      // 05b: getfield net/minecraft/class_243.field_1351 D
      // 05e: dload 2
      // 05f: dsub
      // 060: dstore 7
      // 062: iload 1
      // 063: ifne 0b0
      // 066: aload 10
      // 068: dload 2
      // 069: dneg
      // 06a: ldc2_w -3774954306027648273
      // 06d: lload 4
      // 06f: invokedynamic Þ (Ljava/lang/Object;DJJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: dup
      // 075: astore 1
      // 076: aload 6
      // 078: ifnull 0a5
      // 07b: ifnonnull 0a4
      // 07e: goto 08f
      // 081: ldc2_w -3781973471428554064
      // 084: lload 4
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: bipush 3
      // 090: bipush 4
      // 091: iand
      // 092: bipush 1
      // 093: dup
      // 094: pop2
      // 095: ireturn
      // 096: ldc2_w -3781973471428554064
      // 099: lload 4
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: aload 1
      // 0a5: ldc2_w -3778380311833074622
      // 0a8: lload 4
      // 0aa: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ireturn
      // 0b0: aload 10
      // 0b2: ldc2_w -3778370403742673511
      // 0b5: lload 4
      // 0b7: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: dup
      // 0bd: astore 1
      // 0be: dup
      // 0bf: dup2
      // 0c0: ldc2_w -3775888885679777981
      // 0c3: lload 4
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getfield net/minecraft/class_238.field_1323 D
      // 0ca: ldc2_w -3775687468503295937
      // 0cd: lload 4
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0d4: istore 1
      // 0d5: ldc2_w -3774172447214436859
      // 0d8: lload 4
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield net/minecraft/class_238.field_1320 D
      // 0df: ldc2_w -3777376234112147800
      // 0e2: lload 4
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokestatic net/minecraft/class_3532.method_15384 (D)I
      // 0e9: istore 2
      // 0ea: ldc2_w -3778519119473313084
      // 0ed: lload 4
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getfield net/minecraft/class_238.field_1321 D
      // 0f4: ldc2_w -3775687468503295937
      // 0f7: lload 4
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0fe: istore 3
      // 0ff: ldc2_w -3782520658429077297
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: getfield net/minecraft/class_238.field_1324 D
      // 109: ldc2_w -3777376234112147800
      // 10c: lload 4
      // 10e: pop2
      // 10f: pop2
      // 110: invokestatic net/minecraft/class_3532.method_15384 (D)I
      // 113: istore 9
      // 115: new net/minecraft/class_2338
      // 118: dup
      // 119: iload 1
      // 11a: dload 7
      // 11c: ldc2_w -3775687468503295937
      // 11f: lload 4
      // 121: pop2
      // 122: pop2
      // 123: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 126: iload 3
      // 127: invokespecial net/minecraft/class_2338.<init> (III)V
      // 12a: astore 0
      // 12b: ldc2_w -3777848711217471660
      // 12e: lload 4
      // 130: pop2
      // 131: pop2
      // 132: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 135: ldc2_w -3782452413741724264
      // 138: lload 4
      // 13a: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 0
      // 140: ldc2_w -3776297980213816198
      // 143: lload 4
      // 145: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w -3778380311833074622
      // 14d: lload 4
      // 14f: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 6
      // 156: ifnull 1c1
      // 159: ifeq 182
      // 15c: goto 16d
      // 15f: ldc2_w -3781973471428554064
      // 162: lload 4
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: bipush 3
      // 16e: bipush 5
      // 16f: iand
      // 170: dup
      // 171: dup
      // 172: pop2
      // 173: ireturn
      // 174: ldc2_w -3781973471428554064
      // 177: lload 4
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: new net/minecraft/class_2338
      // 185: dup
      // 186: iload 2
      // 187: dload 7
      // 189: ldc2_w -3775687468503295937
      // 18c: lload 4
      // 18e: pop2
      // 18f: pop2
      // 190: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 193: iload 3
      // 194: invokespecial net/minecraft/class_2338.<init> (III)V
      // 197: astore 0
      // 198: ldc2_w -3777848711217471660
      // 19b: lload 4
      // 19d: pop2
      // 19e: pop2
      // 19f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a2: ldc2_w -3782452413741724264
      // 1a5: lload 4
      // 1a7: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 0
      // 1ad: ldc2_w -3776297980213816198
      // 1b0: lload 4
      // 1b2: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ldc2_w -3778380311833074622
      // 1ba: lload 4
      // 1bc: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 6
      // 1c3: ifnull 22f
      // 1c6: ifeq 1ef
      // 1c9: goto 1da
      // 1cc: ldc2_w -3781973471428554064
      // 1cf: lload 4
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast net/minecraft/class_151
      // 1d6: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d9: athrow
      // 1da: bipush 3
      // 1db: bipush 5
      // 1dc: iand
      // 1dd: dup
      // 1de: dup
      // 1df: pop2
      // 1e0: ireturn
      // 1e1: ldc2_w -3781973471428554064
      // 1e4: lload 4
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: checkcast net/minecraft/class_151
      // 1eb: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ee: athrow
      // 1ef: new net/minecraft/class_2338
      // 1f2: dup
      // 1f3: iload 1
      // 1f4: dload 7
      // 1f6: ldc2_w -3775687468503295937
      // 1f9: lload 4
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 200: iload 9
      // 202: invokespecial net/minecraft/class_2338.<init> (III)V
      // 205: astore 0
      // 206: ldc2_w -3777848711217471660
      // 209: lload 4
      // 20b: pop2
      // 20c: pop2
      // 20d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 210: ldc2_w -3782452413741724264
      // 213: lload 4
      // 215: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aload 0
      // 21b: ldc2_w -3776297980213816198
      // 21e: lload 4
      // 220: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc2_w -3778380311833074622
      // 228: lload 4
      // 22a: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: aload 6
      // 231: ifnull 29d
      // 234: ifeq 25d
      // 237: goto 248
      // 23a: ldc2_w -3781973471428554064
      // 23d: lload 4
      // 23f: pop2
      // 240: pop2
      // 241: checkcast net/minecraft/class_151
      // 244: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 247: athrow
      // 248: bipush 2
      // 249: bipush 3
      // 24a: ixor
      // 24b: dup
      // 24c: dup
      // 24d: pop2
      // 24e: ireturn
      // 24f: ldc2_w -3781973471428554064
      // 252: lload 4
      // 254: pop2
      // 255: pop2
      // 256: checkcast net/minecraft/class_151
      // 259: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25c: athrow
      // 25d: new net/minecraft/class_2338
      // 260: dup
      // 261: iload 2
      // 262: dload 7
      // 264: ldc2_w -3775687468503295937
      // 267: lload 4
      // 269: pop2
      // 26a: pop2
      // 26b: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 26e: iload 9
      // 270: invokespecial net/minecraft/class_2338.<init> (III)V
      // 273: astore 0
      // 274: ldc2_w -3777848711217471660
      // 277: lload 4
      // 279: pop2
      // 27a: pop2
      // 27b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 27e: ldc2_w -3782452413741724264
      // 281: lload 4
      // 283: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: aload 0
      // 289: ldc2_w -3776297980213816198
      // 28c: lload 4
      // 28e: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w -3778380311833074622
      // 296: lload 4
      // 298: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ireturn
   }

   @Subscribe
   private void ΐ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 03: ldc2_w 43216340550685
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5106415035578325696
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -5104930061293186906
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 21: ldc2_w -5102005770607186449
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast org/rusherhack/client/impl/Enum_1D0640
      // 2d: ldc2_w -5105675904167455600
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: getstatic org/rusherhack/client/impl/Enum_1D0640.SOLID Lorg/rusherhack/client/impl/Enum_1D0640;
      // 36: ldc2_w -5103482641339575651
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3f: aload 4
      // 41: ifnull 89
      // 44: ifeq 9c
      // 47: goto 57
      // 4a: ldc2_w -5102299644745310205
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 0
      // 58: aload 4
      // 5a: ifnull 8d
      // 5d: goto 6d
      // 60: ldc2_w -5102299644745310205
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: ldc2_w -5101753404083562427
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 76: instanceof net/minecraft/class_2692
      // 79: goto 89
      // 7c: ldc2_w -5102299644745310205
      // 7f: lload 2
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: ifeq 9c
      // 8c: aload 0
      // 8d: bipush 4
      // 8e: bipush 5
      // 8f: ixor
      // 90: dup
      // 91: dup
      // 92: pop2
      // 93: ldc2_w -5102371960825691189
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 9c: return
   }

   public static boolean Ƒ(class_1297 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 03: ldc2_w 58024667728363
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8418438401110714550
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: aload 3
      // 18: ifnull 4d
      // 1b: ldc2_w 8419517266110936843
      // 1e: lload 1
      // 1f: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ifeq 4b
      // 27: goto 37
      // 2a: ldc2_w 8414674682188361205
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: checkcast net/minecraft/class_151
      // 33: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36: athrow
      // 37: bipush 2
      // 38: bipush 5
      // 39: iand
      // 3a: bipush 1
      // 3b: dup
      // 3c: pop2
      // 3d: ireturn
      // 3e: ldc2_w 8414674682188361205
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 4
      // 4d: ldc2_w 0.01
      // 50: ldc2_w 8420040456433808810
      // 53: lload 1
      // 54: invokedynamic Þ (Ljava/lang/Object;DJJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: dup
      // 5a: astore 0
      // 5b: aload 3
      // 5c: ifnull 87
      // 5f: ifnonnull 86
      // 62: goto 72
      // 65: ldc2_w 8414674682188361205
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: bipush 3
      // 73: bipush 3
      // 74: ixor
      // 75: bipush 1
      // 76: dup
      // 77: pop2
      // 78: ireturn
      // 79: ldc2_w 8414674682188361205
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: aload 0
      // 87: ldc2_w 8421402433739680835
      // 8a: lload 1
      // 8b: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: instanceof net/minecraft/class_2404
      // 93: ireturn
   }

   public static boolean Ϸ(class_1297 param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 03: ldc2_w 102521108590300
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6044715689086881665
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: iload 0
      // 18: ifeq 2e
      // 1b: ldc2_w 0.03
      // 1e: goto 5a
      // 21: ldc2_w 6048765245868493506
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: checkcast net/minecraft/class_151
      // 2a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d: athrow
      // 2e: aload 1
      // 2f: ldc2_w 6043934359713711910
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 38: ldc2_w 6046595434510894216
      // 3b: lload 2
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: if_acmpne 57
      // 44: ldc2_w 0.2
      // 47: goto 5a
      // 4a: ldc2_w 6048765245868493506
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: ldc2_w 0.5
      // 5a: dneg
      // 5b: dstore 5
      // 5d: aload 1
      // 5e: dload 5
      // 60: ldc2_w 6047938290518102685
      // 63: lload 2
      // 64: invokedynamic Þ (Ljava/lang/Object;DJJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: dup
      // 6a: astore 0
      // 6b: aload 4
      // 6d: ifnull 98
      // 70: ifnonnull 97
      // 73: goto 83
      // 76: ldc2_w 6048765245868493506
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: bipush 3
      // 84: bipush 2
      // 85: ishr
      // 86: bipush 1
      // 87: dup
      // 88: pop2
      // 89: ireturn
      // 8a: ldc2_w 6048765245868493506
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast net/minecraft/class_151
      // 93: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 96: athrow
      // 97: aload 0
      // 98: ldc2_w 6046571915435232116
      // 9b: lload 2
      // 9c: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: instanceof net/minecraft/class_2404
      // a4: ireturn
   }

   @Subscribe
   private void ǟ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 03: ldc2_w 136026992932184
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: aload 1
      // 0d: ldc2_w -4007366040964079133
      // 10: lload 2
      // 11: pop2
      // 12: pop2
      // 13: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 16: ldc2_w -4001637170862334806
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f: ldc2_w -4003740964000645174
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: getstatic org/rusherhack/client/impl/Enum_1D0640.DOLPHIN Lorg/rusherhack/client/impl/Enum_1D0640;
      // 28: if_acmpne 86
      // 2b: ldc2_w -4006944940644492126
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 34: ldc2_w -4004276162891030772
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3d: ldc2_w -4002397478046925719
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_1297
      // 46: invokestatic org/rusherhack/client/impl/Module_F4BD25.Ƒ (Lnet/minecraft/class_1297;)Z
      // 49: ifeq 86
      // 4c: goto 5c
      // 4f: ldc2_w -4002115153600589498
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 0
      // 5d: ldc2_w -4003795796484472241
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 66: bipush 2
      // 67: bipush 3
      // 68: ixor
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: ldc2_w -4002326932924946222
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.jump (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 75: pop
      // 76: goto 86
      // 79: ldc2_w -4002115153600589498
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: return
   }

   @Subscribe
   private void g(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F4BD25.a J
      // 003: ldc2_w 12454103865984
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1747552197049271331
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -1748934641841648069
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -1752141232169520270
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -1749742830043557870
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/Enum_1D0640.DOLPHIN Lorg/rusherhack/client/impl/Enum_1D0640;
      // 033: if_acmpne 044
      // 036: return
      // 037: ldc2_w -1752514210998911330
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w -1751968070211287336
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 04e: dup
      // 04f: astore 0
      // 050: aload 4
      // 052: ifnull 07c
      // 055: instanceof net/minecraft/class_2828
      // 058: ifeq 40b
      // 05b: goto 06b
      // 05e: ldc2_w -1752514210998911330
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 0
      // 06c: goto 07c
      // 06f: ldc2_w -1752514210998911330
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: checkcast net/minecraft/class_2828
      // 07f: dup
      // 080: astore 7
      // 082: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 085: astore 0
      // 086: aload 6
      // 088: ldc2_w -1748934641841648069
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 091: ldc2_w -1752141232169520270
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09a: checkcast org/rusherhack/client/impl/Enum_1D0640
      // 09d: ldc2_w -1747412312444068334
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getstatic org/rusherhack/client/impl/Enum_1D0640.STRICT Lorg/rusherhack/client/impl/Enum_1D0640;
      // 0a6: ldc2_w -1751366381596947456
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0af: aload 4
      // 0b1: ifnull 2ea
      // 0b4: ifeq 2b8
      // 0b7: goto 0c7
      // 0ba: ldc2_w -1752514210998911330
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: ldc2_w -1748513576417610886
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d0: ldc2_w -1750346716744716076
      // 0d3: lload 2
      // 0d4: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: bipush 4
      // 0da: bipush 5
      // 0db: ixor
      // 0dc: dup
      // 0dd: dup
      // 0de: pop2
      // 0df: ldc2_w 0.01
      // 0e2: ldc2_w -1748673403497432083
      // 0e5: lload 2
      // 0e6: invokedynamic Þ (Ljava/lang/Object;ZDJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 4
      // 0ed: ifnull 13e
      // 0f0: goto 100
      // 0f3: ldc2_w -1752514210998911330
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast net/minecraft/class_151
      // 0fc: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ff: athrow
      // 100: ifne 2a6
      // 103: goto 113
      // 106: ldc2_w -1752514210998911330
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: ldc2_w -1748513576417610886
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11c: ldc2_w -1750346716744716076
      // 11f: lload 2
      // 120: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w -1752797078747098191
      // 128: lload 2
      // 129: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: goto 13e
      // 131: ldc2_w -1752514210998911330
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: aload 4
      // 140: ifnull 181
      // 143: ifne 2a6
      // 146: goto 156
      // 149: ldc2_w -1752514210998911330
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast net/minecraft/class_151
      // 152: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 155: athrow
      // 156: ldc2_w -1748513576417610886
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15f: ldc2_w -1750346716744716076
      // 162: lload 2
      // 163: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w -1750392497081216083
      // 16b: lload 2
      // 16c: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: goto 181
      // 174: ldc2_w -1752514210998911330
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: checkcast net/minecraft/class_151
      // 17d: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 180: athrow
      // 181: aload 4
      // 183: ifnull 1ca
      // 186: ifne 2a6
      // 189: goto 199
      // 18c: ldc2_w -1752514210998911330
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: ldc2_w -1748513576417610886
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a2: ldc2_w -1750346716744716076
      // 1a5: lload 2
      // 1a6: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: bipush 3
      // 1ac: bipush 2
      // 1ad: ishr
      // 1ae: bipush 1
      // 1af: dup
      // 1b0: pop2
      // 1b1: ldc2_w -1751618809117202317
      // 1b4: lload 2
      // 1b5: invokedynamic Þ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: goto 1ca
      // 1bd: ldc2_w -1752514210998911330
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast net/minecraft/class_151
      // 1c6: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c9: athrow
      // 1ca: aload 4
      // 1cc: ifnull 212
      // 1cf: ifeq 2a6
      // 1d2: goto 1e2
      // 1d5: ldc2_w -1752514210998911330
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast net/minecraft/class_151
      // 1de: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e1: athrow
      // 1e2: ldc2_w -1748513576417610886
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1eb: ldc2_w -1750346716744716076
      // 1ee: lload 2
      // 1ef: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w -1750182636487399459
      // 1f7: lload 2
      // 1f8: invokedynamic s (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: bipush 2
      // 1fe: bipush 1
      // 1ff: dup
      // 200: pop2
      // 201: irem
      // 202: goto 212
      // 205: ldc2_w -1752514210998911330
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: dup
      // 213: istore 5
      // 215: ifne 25f
      // 218: aload 0
      // 219: dup
      // 21a: aload 7
      // 21c: ldc2_w -1748513576417610886
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 225: ldc2_w -1750346716744716076
      // 228: lload 2
      // 229: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w -1747780465113173104
      // 231: lload 2
      // 232: invokedynamic V (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ldc2_w -1750857422896998556
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: invokevirtual net/minecraft/class_2828.method_12268 (D)D
      // 240: ldc2_w 0.1
      // 243: dsub
      // 244: ldc2_w -1752990322210218694
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setY (D)V 3
      // 24f: goto 296
      // 252: ldc2_w -1752514210998911330
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: checkcast net/minecraft/class_151
      // 25b: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25e: athrow
      // 25f: aload 0
      // 260: dup
      // 261: aload 7
      // 263: ldc2_w -1748513576417610886
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26c: ldc2_w -1750346716744716076
      // 26f: lload 2
      // 270: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w -1747780465113173104
      // 278: lload 2
      // 279: invokedynamic V (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w -1750857422896998556
      // 281: lload 2
      // 282: pop2
      // 283: pop2
      // 284: invokevirtual net/minecraft/class_2828.method_12268 (D)D
      // 287: ldc2_w 0.11
      // 28a: dsub
      // 28b: ldc2_w -1752990322210218694
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setY (D)V 3
      // 296: bipush 0
      // 297: bipush 1
      // 298: dup
      // 299: pop2
      // 29a: ldc2_w -1751548052145924333
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setOnGround (Z)V 2
      // 2a5: return
      // 2a6: aload 6
      // 2a8: bipush 5
      // 2a9: bipush 3
      // 2aa: ishr
      // 2ab: bipush 1
      // 2ac: dup
      // 2ad: pop2
      // 2ae: ldc2_w -1747528299771023905
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: putfield org/rusherhack/client/impl/Module_F4BD25.Ζ I
      // 2b7: return
      // 2b8: aload 6
      // 2ba: bipush 3
      // 2bb: bipush 4
      // 2bc: iand
      // 2bd: bipush 1
      // 2be: dup
      // 2bf: pop2
      // 2c0: ldc2_w -1747528299771023905
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: putfield org/rusherhack/client/impl/Module_F4BD25.Ζ I
      // 2c9: ldc2_w -1748513576417610886
      // 2cc: lload 2
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d2: ldc2_w -1750346716744716076
      // 2d5: lload 2
      // 2d6: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: bipush 5
      // 2dc: bipush 2
      // 2dd: ishr
      // 2de: dup
      // 2df: dup
      // 2e0: pop2
      // 2e1: ldc2_w -1751618809117202317
      // 2e4: lload 2
      // 2e5: invokedynamic Þ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: aload 4
      // 2ec: ifnull 32d
      // 2ef: ifeq 5ab
      // 2f2: goto 302
      // 2f5: ldc2_w -1752514210998911330
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast net/minecraft/class_151
      // 2fe: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 301: athrow
      // 302: ldc2_w -1748513576417610886
      // 305: lload 2
      // 306: pop2
      // 307: pop2
      // 308: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30b: ldc2_w -1750346716744716076
      // 30e: lload 2
      // 30f: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: ldc2_w -1752797078747098191
      // 317: lload 2
      // 318: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: goto 32d
      // 320: ldc2_w -1752514210998911330
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: checkcast net/minecraft/class_151
      // 329: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32c: athrow
      // 32d: aload 4
      // 32f: ifnull 379
      // 332: ifne 5ab
      // 335: goto 345
      // 338: ldc2_w -1752514210998911330
      // 33b: lload 2
      // 33c: pop2
      // 33d: pop2
      // 33e: checkcast net/minecraft/class_151
      // 341: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 344: athrow
      // 345: ldc2_w -1748513576417610886
      // 348: lload 2
      // 349: pop2
      // 34a: pop2
      // 34b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 34e: ldc2_w -1750346716744716076
      // 351: lload 2
      // 352: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: bipush 3
      // 358: bipush 4
      // 359: iand
      // 35a: bipush 1
      // 35b: dup
      // 35c: pop2
      // 35d: ldc2_w 0.01
      // 360: ldc2_w -1748673403497432083
      // 363: lload 2
      // 364: invokedynamic Þ (Ljava/lang/Object;ZDJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: goto 379
      // 36c: ldc2_w -1752514210998911330
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: checkcast net/minecraft/class_151
      // 375: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 378: athrow
      // 379: aload 4
      // 37b: ifnull 3c1
      // 37e: ifne 5ab
      // 381: goto 391
      // 384: ldc2_w -1752514210998911330
      // 387: lload 2
      // 388: pop2
      // 389: pop2
      // 38a: checkcast net/minecraft/class_151
      // 38d: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 390: athrow
      // 391: ldc2_w -1748513576417610886
      // 394: lload 2
      // 395: pop2
      // 396: pop2
      // 397: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 39a: ldc2_w -1750346716744716076
      // 39d: lload 2
      // 39e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: ldc2_w -1750182636487399459
      // 3a6: lload 2
      // 3a7: invokedynamic s (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: bipush 2
      // 3ad: bipush 1
      // 3ae: dup
      // 3af: pop2
      // 3b0: irem
      // 3b1: goto 3c1
      // 3b4: ldc2_w -1752514210998911330
      // 3b7: lload 2
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: checkcast net/minecraft/class_151
      // 3bd: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c0: athrow
      // 3c1: dup
      // 3c2: istore 5
      // 3c4: ifne 5ab
      // 3c7: aload 0
      // 3c8: aload 7
      // 3ca: ldc2_w -1748513576417610886
      // 3cd: lload 2
      // 3ce: pop2
      // 3cf: pop2
      // 3d0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3d3: ldc2_w -1750346716744716076
      // 3d6: lload 2
      // 3d7: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: ldc2_w -1747780465113173104
      // 3df: lload 2
      // 3e0: invokedynamic V (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: ldc2_w -1750857422896998556
      // 3e8: lload 2
      // 3e9: pop2
      // 3ea: pop2
      // 3eb: invokevirtual net/minecraft/class_2828.method_12268 (D)D
      // 3ee: ldc2_w 0.02
      // 3f1: dadd
      // 3f2: ldc2_w -1752990322210218694
      // 3f5: lload 2
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setY (D)V 3
      // 3fd: return
      // 3fe: ldc2_w -1752514210998911330
      // 401: lload 2
      // 402: pop2
      // 403: pop2
      // 404: checkcast net/minecraft/class_151
      // 407: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40a: athrow
      // 40b: ldc2_w -1748513576417610886
      // 40e: lload 2
      // 40f: pop2
      // 410: pop2
      // 411: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 414: ldc2_w -1750346716744716076
      // 417: lload 2
      // 418: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: ldc2_w -1751772026278794899
      // 420: lload 2
      // 421: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: astore 0
      // 427: aload 1
      // 428: ldc2_w -1751968070211287336
      // 42b: lload 2
      // 42c: pop2
      // 42d: pop2
      // 42e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 431: dup
      // 432: astore 1
      // 433: aload 4
      // 435: ifnull 45f
      // 438: instanceof net/minecraft/class_2833
      // 43b: ifeq 5ab
      // 43e: goto 44e
      // 441: ldc2_w -1752514210998911330
      // 444: lload 2
      // 445: pop2
      // 446: pop2
      // 447: checkcast net/minecraft/class_151
      // 44a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44d: athrow
      // 44e: aload 1
      // 44f: goto 45f
      // 452: ldc2_w -1752514210998911330
      // 455: lload 2
      // 456: pop2
      // 457: pop2
      // 458: checkcast net/minecraft/class_151
      // 45b: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45e: athrow
      // 45f: checkcast net/minecraft/class_2833
      // 462: astore 5
      // 464: aload 0
      // 465: aload 4
      // 467: ifnull 47e
      // 46a: ifnull 5ab
      // 46d: goto 47d
      // 470: ldc2_w -1752514210998911330
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: checkcast net/minecraft/class_151
      // 479: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47c: athrow
      // 47d: aload 0
      // 47e: bipush 5
      // 47f: bipush 2
      // 480: ishr
      // 481: dup
      // 482: dup
      // 483: pop2
      // 484: ldc2_w 0.01
      // 487: ldc2_w -1748673403497432083
      // 48a: lload 2
      // 48b: invokedynamic Þ (Ljava/lang/Object;ZDJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: aload 4
      // 492: ifnull 4e1
      // 495: ifne 5ab
      // 498: goto 4a8
      // 49b: ldc2_w -1752514210998911330
      // 49e: lload 2
      // 49f: pop2
      // 4a0: pop2
      // 4a1: checkcast net/minecraft/class_151
      // 4a4: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a7: athrow
      // 4a8: aload 6
      // 4aa: ldc2_w -1748934641841648069
      // 4ad: lload 2
      // 4ae: pop2
      // 4af: pop2
      // 4b0: getfield org/rusherhack/client/impl/Module_F4BD25.а Lorg/rusherhack/core/setting/EnumSetting;
      // 4b3: ldc2_w -1752141232169520270
      // 4b6: lload 2
      // 4b7: pop2
      // 4b8: pop2
      // 4b9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4bc: checkcast org/rusherhack/client/impl/Enum_1D0640
      // 4bf: ldc2_w -1747412312444068334
      // 4c2: lload 2
      // 4c3: pop2
      // 4c4: pop2
      // 4c5: getstatic org/rusherhack/client/impl/Enum_1D0640.STRICT Lorg/rusherhack/client/impl/Enum_1D0640;
      // 4c8: ldc2_w -1751366381596947456
      // 4cb: lload 2
      // 4cc: pop2
      // 4cd: pop2
      // 4ce: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 4d1: goto 4e1
      // 4d4: ldc2_w -1752514210998911330
      // 4d7: lload 2
      // 4d8: pop2
      // 4d9: pop2
      // 4da: checkcast net/minecraft/class_151
      // 4dd: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e0: athrow
      // 4e1: ifeq 5ab
      // 4e4: aload 5
      // 4e6: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMoveVehiclePacket
      // 4e9: astore 1
      // 4ea: aload 0
      // 4eb: bipush 4
      // 4ec: bipush 5
      // 4ed: ixor
      // 4ee: dup
      // 4ef: dup
      // 4f0: pop2
      // 4f1: ldc2_w -1751618809117202317
      // 4f4: lload 2
      // 4f5: invokedynamic Þ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: aload 4
      // 4fc: ifnull 52c
      // 4ff: ifeq 5ab
      // 502: goto 512
      // 505: ldc2_w -1752514210998911330
      // 508: lload 2
      // 509: pop2
      // 50a: pop2
      // 50b: checkcast net/minecraft/class_151
      // 50e: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 511: athrow
      // 512: aload 0
      // 513: ldc2_w -1752797078747098191
      // 516: lload 2
      // 517: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51c: goto 52c
      // 51f: ldc2_w -1752514210998911330
      // 522: lload 2
      // 523: pop2
      // 524: pop2
      // 525: checkcast net/minecraft/class_151
      // 528: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52b: athrow
      // 52c: aload 4
      // 52e: ifnull 567
      // 531: ifne 5ab
      // 534: goto 544
      // 537: ldc2_w -1752514210998911330
      // 53a: lload 2
      // 53b: pop2
      // 53c: pop2
      // 53d: checkcast net/minecraft/class_151
      // 540: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 543: athrow
      // 544: aload 0
      // 545: bipush 2
      // 546: bipush 3
      // 547: ixor
      // 548: dup
      // 549: dup
      // 54a: pop2
      // 54b: ldc2_w 0.01
      // 54e: ldc2_w -1748673403497432083
      // 551: lload 2
      // 552: invokedynamic Þ (Ljava/lang/Object;ZDJJ)Z bsm=org/rusherhack/client/impl/Module_F4BD25.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: goto 567
      // 55a: ldc2_w -1752514210998911330
      // 55d: lload 2
      // 55e: pop2
      // 55f: pop2
      // 560: checkcast net/minecraft/class_151
      // 563: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 566: athrow
      // 567: ifne 5ab
      // 56a: ldc2_w 0.2
      // 56d: new java/util/Random
      // 570: dup
      // 571: invokespecial java/util/Random.<init> ()V
      // 574: ldc2_w -1750948970290432108
      // 577: lload 2
      // 578: pop2
      // 579: pop2
      // 57a: invokevirtual java/util/Random.nextDouble ()D
      // 57d: ldc2_w 3.0
      // 580: ddiv
      // 581: dadd
      // 582: dstore 8
      // 584: aload 1
      // 585: aload 5
      // 587: ldc2_w -1749432359479680865
      // 58a: lload 2
      // 58b: pop2
      // 58c: pop2
      // 58d: invokevirtual net/minecraft/class_2833.comp_3350 ()Lnet/minecraft/class_243;
      // 590: dload 8
      // 592: dconst_0
      // 593: dup2_x2
      // 594: ldc2_w -1750054268184803813
      // 597: lload 2
      // 598: pop2
      // 599: pop2
      // 59a: invokevirtual net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 59d: ldc2_w -1752654920260783467
      // 5a0: lload 2
      // 5a1: pop2
      // 5a2: pop2
      // 5a3: checkcast net/minecraft/class_243
      // 5a6: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMoveVehiclePacket.setPosition (Lnet/minecraft/class_243;)V 2
      // 5ab: return
   }

   static {
      b();
      long var0 = a ^ 115678456739686L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "AéÛ¿}Öw\u0081ÏÍÅe?q\r\t\u0010E\tu¿[:\fîHÿ\u0012°Ñ!Ì\u00878+\u0097äØbã1\u0092Õ©uí¸\u000eÀ4ÿ\u009a?åe\u0099\u0089Ö\u008eÙÈ2\u0080\u0082e\\i{ã7Wtý\u009e\u00913#\u001f¨.ôt ÛÃ·\u0001[\u0096¹";
      int var8 = "AéÛ¿}Öw\u0081ÏÍÅe?q\r\t\u0010E\tu¿[:\fîHÿ\u0012°Ñ!Ì\u00878+\u0097äØbã1\u0092Õ©uí¸\u000eÀ4ÿ\u009a?åe\u0099\u0089Ö\u008eÙÈ2\u0080\u0082e\\i{ã7Wtý\u009e\u00913#\u001f¨.ôt ÛÃ·\u0001[\u0096¹"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 597;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_F4BD25", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F4BD25" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 31;
               case 1 -> 24;
               case 2 -> 27;
               case 3 -> 63;
               case 4 -> 62;
               case 5 -> 54;
               case 6 -> 43;
               case 7 -> 55;
               case 8 -> 14;
               case 9 -> 36;
               case 10 -> 19;
               case 11 -> 34;
               case 12 -> 2;
               case 13 -> 45;
               case 14 -> 50;
               case 15 -> 39;
               case 16 -> 8;
               case 17 -> 59;
               case 18 -> 9;
               case 19 -> 42;
               case 20 -> 17;
               case 21 -> 56;
               case 22 -> 60;
               case 23 -> 10;
               case 24 -> 0;
               case 25 -> 52;
               case 26 -> 20;
               case 27 -> 12;
               case 28 -> 49;
               case 29 -> 25;
               case 30 -> 40;
               case 31 -> 23;
               case 32 -> 35;
               case 33 -> 53;
               case 34 -> 57;
               case 35 -> 1;
               case 36 -> 33;
               case 37 -> 51;
               case 38 -> 21;
               case 39 -> 16;
               case 40 -> 13;
               case 41 -> 58;
               case 42 -> 37;
               case 43 -> 48;
               case 44 -> 11;
               case 45 -> 41;
               case 46 -> 38;
               case 47 -> 44;
               case 48 -> 47;
               case 49 -> 3;
               case 50 -> 15;
               case 51 -> 32;
               case 52 -> 7;
               case 53 -> 22;
               case 54 -> 61;
               case 55 -> 4;
               case 56 -> 29;
               case 57 -> 28;
               case 58 -> 5;
               case 59 -> 46;
               case 60 -> 18;
               case 61 -> 6;
               case 62 -> 30;
               default -> 26;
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
      f[0] = ">hI|\u0013m\"rK \ty2q\u00001\rq4tZ|\bu!v\u0000ב";
      f[1] = "\\\u0016\u0013tY\u0018\\\u0016\u0004(U\u0017F]\u00046U\u0002A,Vh\rF";
      f[2] = double.class;
      g[2] = "java/lang/Double";
      f[3] = "__kX}7__|\u0004q8E\u0014|\u001aq-Be-@(n";
      f[4] = "CHkm}\nCH|1q\u0005Y\u0003|/q\u0010^r,r ";
      f[5] = "F(\u000b\u0015^\u0000F(\u001cIR\u000f\\c\u001cWR\u001a[\u0012H\u000f\u0005";
      f[6] = "g3*X9\u0004g3=\u00045\u000b}x=\u001a5\u001ez\tlD`U";
      f[7] = "22M\u0014\u0001l.(OH\u001bx>+\u0004Y\u001fp8.^\u0014\u001at-,\u0004Ŋ";
      f[8] = "5Wl\"&(\u001cnp8$t\u0006z`;oe\u0001if~2c\u001aoj>&(=~w$(h\t ";
      f[9] = "S`4,:\u0010S`#p6\u001fI+#n6\nNZq7f";
      f[10] = "\"-+&GO>7)z][.4bkYS(18&TJ$q\u000bdZX,3?";
      f[11] = "G^C`;0G^T<7?]\u0015T\"7*Zd\u0001}n";
      f[12] = "\u001e\u0001\u001d2+P\u001e\u0001\nn'_\u0004J\np'J\u0003;[/u\u0001";
      f[13] = "\u0018\u000f\u0001\u000f!\\\u0018\u000f\u0016S-S\u0002D\u0016M-F\u00055F\u0014\u007f\u0007";
      f[14] = int.class;
      g[14] = "java/lang/Integer";
      f[15] = "f0.9\u001a\u0007f09e\u0016\b|{9{\u0016\u001d{\nh#D";
      f[16] = boolean.class;
      g[16] = "java/lang/Boolean";
      f[17] = "l\u0005_p\u0011\u0016l\u0005H,\u001d\u0019vNH2\u001d\fq?\u0018hMO";
      f[18] = "2_8Fg\u001c.E:\u001a}\b>Fq\u000by\u00008C+Ft\u00194\u00039\rt\u001d(_:Fx\u00069X3\r;$2I*\u0004p*<Y:\u000fz\u001b$";
      f[19] = "D\u0001wJ<GX\u001bu\u0016&SH\u0018>\u0007\"[N\u001ddJ'_[\u001f>Ǜ";
      f[20] = "\u0006?ayM3\u001a%c%W'\n&(4P4\fcu2K2\u0000#ayz(\u001c U2K2\u0000#a";
      f[21] = "\u000e?,JB\u0013\u0012%.\u0016X\u0007\u0002&e\u0007\\\u000f\u0004#?JQ\u0016\bc-\u0001Q\u0012\u0014?.J]\t\u00058'\u0001\u001e+\u000e)>\bU";
      f[22] = "\fd\u001a.\u0005\u0006%]\u00064\u0007Z?I\u00167LK8Z\u0010r\u0011M#\\\u001c2\u0005\u0006\u0004M\u0001(\u000bF0\u0013";
      f[23] = void.class;
      g[23] = "java/lang/Void";
      f[24] = "\u0004dZ\u001d/\r\u0018~XA5\u0019\b}\u0013P2\n\u000e8XE8\u0016\u001f8NF?\u000b\bdTQ8V8c_@>\n\u0002tXA\u001f\u0019\u0018s";
      f[25] = "([Y}\u0000~#TH2}f0SA{";
      f[26] = "{$vT[Fg>t\bARw=?\u0019FAqxb\u001f]G}8vTzV`\"x\u0014N";
      f[27] = "\u001d$o;x]\u0016+~t\u0019S\u001d z.";
      f[28] = "W\u0011h^\noK\u000bj\u0002\u0010{[\b!\u0013\u0014s]\r{^\u0019jQMj\u0006\u001dtL\u0010!\u001e\u001dnO\f}\u001bV_N\u0006a\u0004({[\bj\u0004";
      f[29] = "\u0018+SAw@\u0018+D\u001d{O\u0002`D\u0003{Z\u0005\u0011\u0015Z#\u001f";
      f[30] = "\u0006P`hE7\u001aJb4_#\nI)%X0\f\fb0R,\u001d\fs?G'Ggq#Y6*Ci%R.\u0005Ce*R";
      f[31] = "uH\n)+*iR\bu1>yQCd56\u007fT\u0019)8/s\u0014\fd::iI\u0002u*qj[\u000el<+4s n!6ti\bu/:hX\u0002r7;WU\u001bb\t3{C\bu\t>yQ\bs";
      f[32] = "^P\u0012\u0010\u0002\u0000BJ\u0010L\u0018\u0014RI[]\u001c\u001cTL\u0001\u0010\u0011\u0005X\f\u0014]\u0013\u0010BQ\u001aL\u0003[AC\u0016U\u0015\u0001\u001fk8W\b\u001c_q\u0010L\u0006\u0010C@\u001aK\u001e\u0011|M\u0003[&\u0010YK\u0016R\u0015%PA\u001e[\u0004";
      f[33] = "\b\u001c,<\u0003\u0014\b\u001c;`\u000f\u001b\u0012W;~\u000f\u000e\u0015&j*]N";
      f[34] = "Jw_\u0018\u0011\u0006T\u007fEWm\u0012NrF\u0014";
      f[35] = "Z-S`O%Z-D<C*@fD\"C?G\u0017\u0015v\u0010t";
      f[36] = "C'qt0\u0003_=s(*\u0017O>89.\u001fI;bt+\u001b\\98?4\u0013B!et%\u0017A08Ϧ";
      f[37] = "S'\u0017L\u0006?S'\u0000\u0010\n0Il\u0000\u000e\n%N\u001dQWR";
      f[38] = "oyZ\f2NoyMP>Au2MN>TrC\u001c\u0014j";
      f[39] = "0+\u0019ZG\u00130+\u000e\u0006K\u001c*`\u000e\u0018K\t-\u0011^B\u001bK";
      f[40] = "<{9<\u001fq<{.`\u0013~&0.~\u0013k!A~$C*";
      f[41] = "S8\u0012`4fO\"\u0010<.r_![-*zY$\u0001`'cUd\u0000:/\u007fOd%\"'jY8 :/\u007fO";
      f[42] = float.class;
      g[42] = "java/lang/Float";
      f[43] = "|'\rc\u0016\u000e|'\u001a?\u001a\u0001fl\u001a!\u001a\u0014a\u001dK~C";
      f[44] = "ac!=\u000b\t}y#a\u0011\u001dmzhp\u0015\u0015k\u007f2=\u0010\u0011~}hǠ";
      f[45] = "\u00048\u0001eEm\u0018\"\u00039_y\b!H([q\u000e$\u0012e^u\u001b&HΎ";
      f[46] = "hDRW\u001b\u001dt^P\u000b\u0001\td]\u001b\u001a\u0005\u0001bXAW\b\u0018n\u0018@\r\u0000\u0004t\u0018Z\u001b\u0003\rdBFW9\u0004fOP\u000b \u0006wCA]+\u001dnZQ\u001c\u001b";
      f[47] = "~U)8cXbO+dyLrL`u}DtI:8p]x\t+`tCeT`u}DtI:8xCaR:8T[tI:_\u007f]dS\u001a\u007frF";
      f[48] = "\u001d`omr\rK<k7\u0002\u0003K|e4n1\u001f0:b2fOx:!\u007f\u0006\u001e?l*\u0002";
      f[49] = "Szg\u0001uO@m;\u0019\u000fƮ.`;\u0004k^Vz~\u001c}>Ak9\\i\u0004Ta?\u0003\u000f";
      f[50] = "L:%[y{\u0017t3\r\u0007R`\u001a\u0002&JQ{D$\u001dm/Y(\u007fS{y";
      f[51] = "'Zqz+\\a]7{\u0010IsJ.c|{!\rw4!,wNqvmL&\t'}\u0010";
      f[52] = "Y \u001dq\fORq@}vBU=\"v\u0012PUA\u001euGSC.\u0011&\u001cW8";
      f[53] = "\u000e$i/GoYebp+k\t(8wGY]ig-\u001a\u000e^,=sVo\u00020?{+";
      f[54] = "bP\u0011\bqBe\u0006\u0012\n\u001eU~R\u0014[I\u0002$\u0005L7'C/\\\u0012\t&D X";
      f[55] = "\u001b\u0000V@Y\u0016F\u001bX\u0018 \u0007\u0014\u0000mOK\u000b\u0014\u00005E\u001c\u0017\u0001CXVF\u0017@|";
      f[56] = "p`5&\b\u0011eyh(6\u0012yf\u0003K\u000f\u0011$y0u\u000e\u0016+}R$WV+|h1]Pt\u001a";
      f[57] = "g('vCmau2vse=(9~$2bub\u0012C2m.1.\t{6=";
      f[58] = "aKA\u001f\u007f\u0010p\f\n[\u0019\u0012c\u0015I%sMy\u0014Q]i\ba\u00021Z\"\u0000$\u0016QKeK`p";
      f[59] = "tA\u0019\u0006K\u000f{\u001c\u0006fƫm,OT\u0018\t\u001djH\u0012\u00192\u0007(D\u000f\u0006J\u001dm\\\u0019f";
      f[60] = "H\u0019\u007f?1\u001d\u0019^)4L\u0013@\f$!\u001bD\u001a\\yMu\u0005\u0011\u0002\"st\u0002\u001e\u0006";
      f[61] = "\u0004\u000b\nHnY\u001e\u001dZJ\u0016X\f\u000bbOmB\u001d\u0016]N\u0016J\u0019HHUv\u001b^\u001eC(yB^H\\\u0012lHX\u0017:";
      f[62] = "|\"iC\"9~m9@X<un\u0018S>,uv7W4Gr/4^8?hj,HX(y-l\\b=s+3:";
      f[63] = "-]^.ud\"\u0000ANe\u0006rAN1o}*V\u001c>\f82]S-w`%\u000f\\N";
      f[64] = "R\u001d\b.\u007f]\u0004A\ft\u000fS\u0004\u0001\u0002wcaVF[ >6\u0000\u0005]brVQB\u000bi\u000f";
      f[65] = "'_G\u001b%vaX\u0001\u001a\u001ecsO\u0018\u0002rQ$\u000fE\\#\u0006.\\\u001b\u001clz`P\u001cY\u001e";
      f[66] = "z\u00075\u001bRw<\u0000s\u001aib.\u0017j\u0002\u0005Pz[5TY\u0007*\u00135\u0017\u0014g{Tc\u001ci";
      f[67] = "5r-U\u0019#:/25ϢAm|`K[1+{&J`x, <W^y+/85Z91s\"T\u0006%3{_";
      f[68] = "[\\o\u0010JL\u001d[)\u0011qY\u000fL0\t\u001dk]\u000bjSqV_W4\u000e\tL\u001aO\"n";
      f[69] = "3kqo|H9a>x\u001eB8c0SyY?w!\u001f'\\ep.!&[jtL";
      f[70] = "y2*O\\n :pJ `s-/NLR'ku\u0017\u0010\u0005')\u007fJB;&.pN <fa,K\u001e=an()";
      f[71] = "JRticO\fU2hXZ\u001eB+p4hJ\u000e{/`?JF{t:\u0001KAtpX\u0006\u000b\u000e(uf\u0007\f\u0001,\u0017aGC]))`@LYKx9\u0000LXqm3\u0006\u0013>";
      f[72] = "c]=[)f2\u001akPThkHfE\u0003?1\u00188)m~:F`\u0017ly5B";
      f[73] = "z>d\"l%,b`x\u001c+,\"n{p\u0019}o0- Nx21b'>>5wc\u001c";
      f[74] = "S\u000f\u007fb/\n\u001d\u0003x']\u0013\u000e\u001c||1!ZX&%fv\n]e+,\u000b\u000e\r\"\"]";
      f[75] = "flV\u0000\u0001Hi1I`·*>b\u001b\u001eCZxe]\u001fx@:i@\u0000\u0000Z\u007fqV`\u0012\u0017`jD\u0018\bRx|$";
      f[76] = "Z~.A \u0014](-CO\u0003F|+\u0012\u0018T\u001c+w~v\u0015\u0017r-@w\u0012\u0018v";
      f[77] = "XwN/|jMn\u0013!BiQqn$\rh[pO.Bx\u0001jM\":bDr[B-s\u00032Ox8y\u0005m)";
      f[78] = "\u000b>>jxY\u0000z;z\t\f\u001fy>|e>K=a+\t\u0014\u001ddatp\u0013Kgc\u001bp\u0015\u0016w, 4\u0003\u001eg^";
      f[79] = "WbQoh\\\u0006kP`\u0012\u0000B\u007fVaimYh\u000e{i\u0002V;U\u007f\u0012\u0007\u0006e[ej\u001dC}M\u0005";
      f[80] = "S\tX\u001b$8\u0005U\\AT=\t\u0004VI\u0003mPP\b%=n\u0011YCX9>VP";
      f[81] = "6~~\u0007\u0004crhv\u0017v=\"~z\u0012\u001a\u000fv;#Mv2re~\u0015\u000e(7}hu";
      f[82] = "p\u0007\u000b-MF!@]&0Ct\u0003T8\\q G\u000ed0\u001faOW=\u000e\u001ef@S_\t^)\u001cVa\bY&\u00184fH\u0016z\u001d\ngO\u0019~\u007f]'\u000fTd\u001f\f`Y_\u0019";
      f[83] = "?S>\u0005S\u0000i\u000f:_#\u000eiO4\\O<=\u0003d\u0003\u001bk=KdXAU<Lk\\#R|\u00037Y\u001dS{\f3;\u001a\u00134P6\u0005\u001b\u0014;TTTBT;UnAHRd3";
      f[84] = "\u0003`\u001dW\u001da\u00046\u001eUrv\u001fb\u0018\u0004%!E5GhK`Nl\u001eVJgAh";
      f[85] = "F4B8_,W/R):j),A+X\"V!Z\"@FI2G1^9D)N):";
      f[86] = "510(NDd81'49\u001e\u0015\u0006\u0002u3Y=>,^\u000fhl7-Q";
      f[87] = "S\u0019\u00111\u0014vPN\u00066p~A\u0003.l\blP\u007f\u00101\u0000+J\u001f\u0001vKo,";
      f[88] = "\u001fi+Z \u001e\u0002~/\u001c\u0018ѓg4/\u0007a\t\u001bz#\u0000${";
      f[89] = "]aY5\rA\u00128P&d\u0015\u0001xV1\b'U9\rk[pU|\u00065\u0006NT{\t1d\u0019Q}\u0006'\u0019\u001d\u0001:\u000fV";
      f[90] = "\u000b\u0005S>j\u0006]YWd\u001a\b]\u0019Ygv:\rZ\b1\u001a\u0007\r\u0002]`b\u001dH\u001aK\u0000";
      f[91] = "Rl\u001a=\u0000*\u0018%A.ls\u000f)K1\u0000ARn\u0012hl&\r6R$\u0010h\u00011\u0017V\u0006fSjG7Q'X5+";
      f[92] = "*~E)@\u0006drBl2\u001fwmF7^-#)\u001cn\nzs,_`C\u0007w|\u0018i2";
      f[93] = "GF\u001f}L8\u0011\u001a\u001b'<=\u001dK\u0011/knM\u0019KCVn\u001bB\u0015;L+\u0003T";
      f[94] = "\u0005Hw60>\u0003\u0015b6\u00006_Hi>Wa\u0001\u001f1R;8T\u001b}9mdPA";
      f[95] = "+\fj3n\u001dw\u0010h;\u0013\u0019|\bo7\u007f++J5h/|-\u0010s6xM,\u0016s=\u0013";
      f[96] = "\u001a\u0015\u0002\u0012H\u0001\u001cN\u0001\u0012v\b\u001aXt\u0016\r\u001f\u0013MI)\u001f\u0003\nI8\u0017\b\u001f\u0015@G\u001a\u0013\u0016\r$";
      f[97] = "[+7o\u000eP\u0014r>|g\u0004\u000728k\u000b6Ssc<[aS6ho\u0005_R1gkg\bW7h}\u001a\f\u0007pa\f";
      f[98] = "W9p}[\u001aXdo\u001dКx[j8x\u001c\u001e]1;x";
      f[99] = "\u0018]F2BR\u0013\u0019C\"3\u0007\f\u001aF$_5X^\u0019|3\u001b\u001d\u0002T1\b_\u000b\nDC";
      f[100] = "B6\u001cpuY\u0014j\u0018*\u0005W\u0014*\u0016)ieDiIw\u0005XD1\u0012.}B\u0001)\u0004N";
      f[101] = "f\u0005) ^,iX6@ԾN>\u000bd>\u001c>x\f\"?'$:\u0000? _>\u007f\u0018)@\u001e67\u00049~\u001f18\u0000[*\u001a)c\u0007#0_1ug";
      f[102] = ":s\r<\\d4r\u000bkcq:l\fy\u001ff-X\u0000~\u001fj1l\u0016\u0002\r`mr\u0003e\u000e38smm\u00024heWx\b27\u0003";
      f[103] = "\u00036i?M\u0004Twb`!\u0000\u0004:8gM2Rwc>\u0019e\u0013y`}S\u000b\u0005vba!\u000fT!<`Y\u0015\u00119*\u0000";
      f[104] = "\u000bv\\qes]*X+\u0015}]jV(yO\r)\u000fr\u0015r\rqR/mhHiDO";
      f[105] = "\r|}\u000f\u001aX\ru|\u000ewT\u0017{|\u0007 \u0003K' Uw@I.e\u0019\u0019VF,y";
      f[106] = "\fj[VO4]-\r]2:\u0004\u007f\u0000Hem^/\\$\u000b,Uq\u0006\u001a\n+Zu";
      f[107] = "\\wX>\u001e|B~\u0018jx|]r\u001dQC,\u0007/eo\u0000(Hj\u0005>G~C\u0017";
      f[108] = "\u001f@n6JAZKk!/H\tZ_6KC(Gj#FA\u000fK\u0011#L\u001d\u001a\u001ci4][T&";
      f[109] = "B\b+{G\u001cW\rha:ˮ<\ra{X]M\u001ev'@";
      f[110] = "E. iP_\u000fg{z<\u0006\u0018kqeP4E,+:<S\u001athp@\u001d\u0016s-\u0002\u0006\u001b\u0010tlcZ\u0007\u0012|\u0011";
      f[111] = "\u000e-\u000eA_8_$\u000fN%R%\t!g%e\u0002#\nQ\u00144\u000b\"\u0005";
      f[112] = "R]\u0018O9R\u000eA\u001aGDV\u0005Y\u001dK(dU\u001cF\u0012{3\u0002\u0018\u001aH$K\u0018]\u0002^D";
      f[113] = "&zY-Ma!,Z/\"v:x\\~u!`/\u0001\u0012\u001b`kvZ,\u001agdr";
      f[114] = "?\u000b\u0010:`AiW\u0014`\u0010Oi\u0017\u001ac|}>PA= *=\u0013Jgr\u0014<\u0014Ec\u0010";
      f[115] = ">\u000eu\u000b\u000bix\t3\n0|j\u001e*\u0012\\N:RpD0dh\u0003u\u001aIc>\u0000wu";
      f[116] = "\u0012\u0011`l81\u000f\u0006d*\u0000Зj\u0005w6r&QAa>bT";
      f[117] = "Rr\u0010_|e\u0001o\u0006S\u0006\u0096nl\u0010Uw3\toC\u0000v]";
      f[118] = "I!4 \u001a>F|+@Ͻ\\A~?p\u0012!E.xy";
      f[119] = "=\u0007}c!)l\u000e|l[C\r=RB\u0007\u0018=\u0007}c!)l\u000e|l";
      f[120] = "!\u0018>\u001dL[}\f6\u0018tFtj=\u000b\u000eG/\f;V\u001bG";
      f[121] = "\\ '>\u001c\u0002A7#x$\u008f$40dV\u0015\u001fp&lFgK,s?B]^&u`$";
      f[122] = ":\u007f\u0003\u0011\u001d};y\u0003\u001av)kg\u001f\u0010\u001a\u001b7&CJvv~~\u001c\n\u0017*b|\u0014w\u001c<7$\u0013\u0016K}<{\u007f";
      f[123] = "\u0013?\u0003Jw\u0003]3\u0004\u000f\u0005\u001aN,\u0000Ti(\u001ahZ\r9\u007fJm\u0019\u0003t\u0002N=^\n\u0005";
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
               var12 = D(1961445863992887L, 0L);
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
               var23 = D(1961445863992887L, 0L);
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
               var23 = D(1961445863992887L, 0L);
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
         if (var8 != 's' && var8 != 'E' && var8 != 223 && var8 != 242) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F4BD25" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
