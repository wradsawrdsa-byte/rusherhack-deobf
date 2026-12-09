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
import net.minecraft.class_1309;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_D55077 extends ToggleableModule {
   private class_1309 ʒ;
   private final BooleanSetting Ǚ;
   public static Module_D55077 ѕ;
   private final double[] Ӥ;
   private final double[] џ;
   private final Timer ҩ;
   private boolean ҵ;
   private final EnumSetting<Enum_DBA485> Ź;
   private final BooleanSetting ӿ;
   private static final long a = C_D10D50.a(7301550514239270018L, 6244362354386386828L, MethodHandles.lookup().lookupClass()).a(47383698987421L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[123];
   private static final String[] g = new String[123];

   @Subscribe
   private void Ƕ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_D55077.a J
      // 03: ldc2_w 86403543768010
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7603766237131916457
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull 5c
      // 1d: ldc2_w -7605803442549181008
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 26: ldc2_w -7609055192925299066
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: ldc2_w -7605971311728589171
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: getstatic org/rusherhack/client/impl/Enum_DBA485.DELAY Lorg/rusherhack/client/impl/Enum_DBA485;
      // 38: if_acmpne 7d
      // 3b: goto 4b
      // 3e: ldc2_w -7609117882173424714
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 1
      // 4c: goto 5c
      // 4f: ldc2_w -7609117882173424714
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 4
      // 5e: ifnonnull 8c
      // 61: ldc2_w -7604049844189090152
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 6a: ifnonnull 8b
      // 6d: goto 7d
      // 70: ldc2_w -7609117882173424714
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: return
      // 7e: ldc2_w -7609117882173424714
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: aload 1
      // 8c: ldc2_w -7602375658651968418
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: getfield org/rusherhack/client/impl/Module_D55077.ҵ Z
      // 95: ifeq c9
      // 98: ldc2_w -7604607177813682955
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a1: ldc2_w -7606039138388720908
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // aa: bipush 5
      // ab: bipush 3
      // ac: ishr
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: ldc2_w -7604259681057700081
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // b9: goto c9
      // bc: ldc2_w -7609117882173424714
      // bf: lload 2
      // c0: pop2
      // c1: pop2
      // c2: checkcast net/minecraft/class_151
      // c5: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c8: athrow
      // c9: return
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void ā(EventInteract param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_D55077.a J
      // 003: ldc2_w 75222008953150
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8398637265260337571
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w 8398695961650704002
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/player/EventInteract.getAction ()Lorg/rusherhack/client/api/events/player/EventInteract$Action;
      // 020: ldc2_w 8399031287392057917
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getstatic org/rusherhack/client/api/events/player/EventInteract$Action.ATTACK Lorg/rusherhack/client/api/events/player/EventInteract$Action;
      // 029: if_acmpeq 03a
      // 02c: return
      // 02d: ldc2_w 8400041672224610626
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: checkcast net/minecraft/class_151
      // 036: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 039: athrow
      // 03a: ldc2_w 8397903460256316961
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getstatic org/rusherhack/client/impl/C_8B59C6.ξ [I
      // 043: aload 1
      // 044: ldc2_w 8399078742960677576
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 04d: ldc2_w 8398887159508930062
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual java/lang/Enum.ordinal ()I
      // 056: iaload
      // 057: lookupswitch 2102 2 1 25 2 1844
      // 070: aload 1
      // 071: goto 081
      // 074: ldc2_w 8400041672224610626
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: bipush 0
      // 082: ifne 788
      // 085: ldc2_w 8397607938178580114
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual org/rusherhack/client/api/events/player/EventInteract.getTargetEntity ()Lnet/minecraft/class_1297;
      // 08e: dup
      // 08f: astore 0
      // 090: aload 4
      // 092: ifnonnull 0bc
      // 095: instanceof net/minecraft/class_1309
      // 098: ifeq 0c6
      // 09b: goto 0ab
      // 09e: ldc2_w 8400041672224610626
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: goto 0bc
      // 0af: ldc2_w 8400041672224610626
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: checkcast net/minecraft/class_1309
      // 0bf: astore 8
      // 0c1: aload 4
      // 0c3: ifnull 0d4
      // 0c6: return
      // 0c7: ldc2_w 8400041672224610626
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: ldc2_w 8395563942596867585
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0dd: ldc2_w 8396364811214561280
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e6: ldc2_w 8397536648603323587
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual net/minecraft/class_1297.method_5799 ()Z
      // 0ef: aload 4
      // 0f1: ifnonnull 132
      // 0f4: ifne 1dc
      // 0f7: goto 107
      // 0fa: ldc2_w 8400041672224610626
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: ldc2_w 8395563942596867585
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 110: ldc2_w 8396364811214561280
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 119: ldc2_w 8397714101125227720
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual net/minecraft/class_1657.method_6101 ()Z
      // 122: goto 132
      // 125: ldc2_w 8400041672224610626
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: aload 4
      // 134: ifnonnull 181
      // 137: ifne 1dc
      // 13a: goto 14a
      // 13d: ldc2_w 8400041672224610626
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: ldc2_w 8395563942596867585
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 153: ldc2_w 8396364811214561280
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15c: ldc2_w 8399249044601978257
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: getstatic net/minecraft/class_1294.field_5919 Lnet/minecraft/class_6880;
      // 165: ldc2_w 8397155178914301792
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast net/minecraft/class_6880
      // 16e: invokevirtual net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 171: goto 181
      // 174: ldc2_w 8400041672224610626
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: checkcast net/minecraft/class_151
      // 17d: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 180: athrow
      // 181: aload 4
      // 183: ifnonnull 1c4
      // 186: ifne 1dc
      // 189: goto 199
      // 18c: ldc2_w 8400041672224610626
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: ldc2_w 8395563942596867585
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a2: ldc2_w 8396364811214561280
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ab: ldc2_w 8397250670872428189
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual net/minecraft/class_1297.method_5765 ()Z
      // 1b4: goto 1c4
      // 1b7: ldc2_w 8400041672224610626
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast net/minecraft/class_151
      // 1c0: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c3: athrow
      // 1c4: aload 4
      // 1c6: ifnonnull 1f1
      // 1c9: ifeq 1dd
      // 1cc: goto 1dc
      // 1cf: ldc2_w 8400041672224610626
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: checkcast net/minecraft/class_151
      // 1d8: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1db: athrow
      // 1dc: return
      // 1dd: ldc2_w 8395796667692252121
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 1e6: ldc2_w 8397336728939620939
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: invokeinterface org/rusherhack/client/api/system/IServerState.isPlayerSprinting ()Z 1
      // 1f1: aload 4
      // 1f3: ifnonnull 34e
      // 1f6: ifeq 333
      // 1f9: goto 209
      // 1fc: ldc2_w 8400041672224610626
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: checkcast net/minecraft/class_151
      // 205: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 208: athrow
      // 209: aload 6
      // 20b: ldc2_w 8396237401965787737
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: getfield org/rusherhack/client/impl/Module_D55077.ӿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 214: ldc2_w 8400126317597523058
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 21d: checkcast java/lang/Boolean
      // 220: aload 4
      // 222: ifnonnull 285
      // 225: goto 235
      // 228: ldc2_w 8400041672224610626
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_151
      // 231: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 234: athrow
      // 235: ldc2_w 8398384097447716251
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 23e: ifeq 325
      // 241: goto 251
      // 244: ldc2_w 8400041672224610626
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: checkcast net/minecraft/class_151
      // 24d: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 250: athrow
      // 251: aload 6
      // 253: dup
      // 254: bipush 3
      // 255: bipush 1
      // 256: ishr
      // 257: dup
      // 258: dup
      // 259: pop2
      // 25a: ldc2_w 8397776666426801834
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: putfield org/rusherhack/client/impl/Module_D55077.ҵ Z
      // 263: ldc2_w 8396619473078867780
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 26c: ldc2_w 8400126317597523058
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 275: goto 285
      // 278: ldc2_w 8400041672224610626
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: checkcast net/minecraft/class_151
      // 281: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 284: athrow
      // 285: ldc2_w 8396437723116528761
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: getstatic org/rusherhack/client/impl/Enum_DBA485.DELAY Lorg/rusherhack/client/impl/Enum_DBA485;
      // 28e: if_acmpeq 2ef
      // 291: ldc2_w 8395563942596867585
      // 294: lload 2
      // 295: pop2
      // 296: pop2
      // 297: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29a: ldc2_w 8396364811214561280
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a3: ldc2_w 8395020135138299878
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2ac: new net/minecraft/class_2848
      // 2af: dup
      // 2b0: ldc2_w 8395563942596867585
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b9: ldc2_w 8396364811214561280
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c2: ldc2_w 8400310878928898270
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: getstatic net/minecraft/class_2848$class_2849.field_12985 Lnet/minecraft/class_2848$class_2849;
      // 2cb: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 2ce: ldc2_w 8398230337120682615
      // 2d1: lload 2
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: checkcast net/minecraft/class_2596
      // 2d7: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2da: aload 4
      // 2dc: ifnull 333
      // 2df: goto 2ef
      // 2e2: ldc2_w 8400041672224610626
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: checkcast net/minecraft/class_151
      // 2eb: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ee: athrow
      // 2ef: ldc2_w 8395563942596867585
      // 2f2: lload 2
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f8: ldc2_w 8396364811214561280
      // 2fb: lload 2
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 301: bipush 5
      // 302: bipush 3
      // 303: ishr
      // 304: bipush 1
      // 305: dup
      // 306: pop2
      // 307: ldc2_w 8398145573679326715
      // 30a: lload 2
      // 30b: pop2
      // 30c: pop2
      // 30d: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 310: aload 4
      // 312: ifnull 333
      // 315: goto 325
      // 318: ldc2_w 8400041672224610626
      // 31b: lload 2
      // 31c: pop2
      // 31d: pop2
      // 31e: checkcast net/minecraft/class_151
      // 321: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 324: athrow
      // 325: return
      // 326: ldc2_w 8400041672224610626
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_151
      // 32f: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 332: athrow
      // 333: ldc2_w 8395563942596867585
      // 336: lload 2
      // 337: pop2
      // 338: pop2
      // 339: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 33c: ldc2_w 8396364811214561280
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 345: ldc2_w 8395669792917362549
      // 348: lload 2
      // 349: pop2
      // 34a: pop2
      // 34b: getfield net/minecraft/class_1297.field_36331 Z
      // 34e: aload 4
      // 350: ifnonnull 3e4
      // 353: ifne 3db
      // 356: goto 366
      // 359: ldc2_w 8400041672224610626
      // 35c: lload 2
      // 35d: pop2
      // 35e: pop2
      // 35f: checkcast net/minecraft/class_151
      // 362: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 365: athrow
      // 366: aload 6
      // 368: ldc2_w 8396619473078867780
      // 36b: lload 2
      // 36c: pop2
      // 36d: pop2
      // 36e: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 371: ldc2_w 8400126317597523058
      // 374: lload 2
      // 375: pop2
      // 376: pop2
      // 377: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 37a: ldc2_w 8396889779227686152
      // 37d: lload 2
      // 37e: pop2
      // 37f: pop2
      // 380: getstatic org/rusherhack/client/impl/Enum_DBA485.PACKET Lorg/rusherhack/client/impl/Enum_DBA485;
      // 383: aload 4
      // 385: ifnonnull 3d8
      // 388: goto 398
      // 38b: ldc2_w 8400041672224610626
      // 38e: lload 2
      // 38f: pop2
      // 390: pop2
      // 391: checkcast net/minecraft/class_151
      // 394: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 397: athrow
      // 398: if_acmpeq 3fc
      // 39b: goto 3ab
      // 39e: ldc2_w 8400041672224610626
      // 3a1: lload 2
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: checkcast net/minecraft/class_151
      // 3a7: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3aa: athrow
      // 3ab: aload 6
      // 3ad: ldc2_w 8396619473078867780
      // 3b0: lload 2
      // 3b1: pop2
      // 3b2: pop2
      // 3b3: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 3b6: ldc2_w 8400126317597523058
      // 3b9: lload 2
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3bf: ldc2_w 8395930774940932670
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: getstatic org/rusherhack/client/impl/Enum_DBA485.JUMP Lorg/rusherhack/client/impl/Enum_DBA485;
      // 3c8: goto 3d8
      // 3cb: ldc2_w 8400041672224610626
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: checkcast net/minecraft/class_151
      // 3d4: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d7: athrow
      // 3d8: if_acmpeq 3fc
      // 3db: ldc2_w 8398454276851872384
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: invokestatic org/rusherhack/client/api/utils/PlayerUtils.isStuck ()Z
      // 3e4: aload 4
      // 3e6: ifnonnull 41d
      // 3e9: ifeq 3fd
      // 3ec: goto 3fc
      // 3ef: ldc2_w 8400041672224610626
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: checkcast net/minecraft/class_151
      // 3f8: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3fb: athrow
      // 3fc: return
      // 3fd: aload 6
      // 3ff: ldc2_w 8396619473078867780
      // 402: lload 2
      // 403: pop2
      // 404: pop2
      // 405: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 408: ldc2_w 8400126317597523058
      // 40b: lload 2
      // 40c: pop2
      // 40d: pop2
      // 40e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 411: checkcast org/rusherhack/client/impl/Enum_DBA485
      // 414: ldc2_w 8396581219099336772
      // 417: lload 2
      // 418: pop2
      // 419: pop2
      // 41a: invokevirtual java/lang/Enum.ordinal ()I
      // 41d: tableswitch 834 0 3 31 337 369 527
      // 43c: aload 6
      // 43e: bipush 0
      // 43f: ifne 629
      // 442: ldc2_w 8399408634907471813
      // 445: lload 2
      // 446: pop2
      // 447: pop2
      // 448: getfield org/rusherhack/client/impl/Module_D55077.Ǚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 44b: ldc2_w 8400126317597523058
      // 44e: lload 2
      // 44f: pop2
      // 450: pop2
      // 451: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 454: checkcast java/lang/Boolean
      // 457: ldc2_w 8398384097447716251
      // 45a: lload 2
      // 45b: pop2
      // 45c: pop2
      // 45d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 460: aload 6
      // 462: swap
      // 463: ifeq 48f
      // 466: goto 476
      // 469: ldc2_w 8400041672224610626
      // 46c: lload 2
      // 46d: pop2
      // 46e: pop2
      // 46f: checkcast net/minecraft/class_151
      // 472: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 475: athrow
      // 476: ldc2_w 8394952785446941381
      // 479: lload 2
      // 47a: pop2
      // 47b: pop2
      // 47c: getfield org/rusherhack/client/impl/Module_D55077.Ӥ [D
      // 47f: goto 498
      // 482: ldc2_w 8400041672224610626
      // 485: lload 2
      // 486: pop2
      // 487: pop2
      // 488: checkcast net/minecraft/class_151
      // 48b: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48e: athrow
      // 48f: ldc2_w 8398202127352081152
      // 492: lload 2
      // 493: pop2
      // 494: pop2
      // 495: getfield org/rusherhack/client/impl/Module_D55077.џ [D
      // 498: astore 0
      // 499: aload 0
      // 49a: arraylength
      // 49b: istore 7
      // 49d: bipush 2
      // 49e: bipush 5
      // 49f: iand
      // 4a0: bipush 1
      // 4a1: dup
      // 4a2: pop2
      // 4a3: dup
      // 4a4: istore 5
      // 4a6: iload 7
      // 4a8: if_icmpge 75f
      // 4ab: aload 0
      // 4ac: iload 5
      // 4ae: daload
      // 4af: dstore 9
      // 4b1: ldc2_w 8395563942596867585
      // 4b4: lload 2
      // 4b5: pop2
      // 4b6: pop2
      // 4b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4ba: ldc2_w 8396364811214561280
      // 4bd: lload 2
      // 4be: pop2
      // 4bf: pop2
      // 4c0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4c3: ldc2_w 8395020135138299878
      // 4c6: lload 2
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 4cc: new net/minecraft/class_2828$class_2829
      // 4cf: dup
      // 4d0: ldc2_w 8395563942596867585
      // 4d3: lload 2
      // 4d4: pop2
      // 4d5: pop2
      // 4d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d9: ldc2_w 8396364811214561280
      // 4dc: lload 2
      // 4dd: pop2
      // 4de: pop2
      // 4df: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4e2: ldc2_w 8397965509964622135
      // 4e5: lload 2
      // 4e6: pop2
      // 4e7: pop2
      // 4e8: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 4eb: ldc2_w 8395563942596867585
      // 4ee: lload 2
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4f4: ldc2_w 8396364811214561280
      // 4f7: lload 2
      // 4f8: pop2
      // 4f9: pop2
      // 4fa: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4fd: ldc2_w 8395227090648535743
      // 500: lload 2
      // 501: pop2
      // 502: pop2
      // 503: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 506: dload 9
      // 508: dadd
      // 509: ldc2_w 8395563942596867585
      // 50c: lload 2
      // 50d: pop2
      // 50e: pop2
      // 50f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 512: ldc2_w 8396364811214561280
      // 515: lload 2
      // 516: pop2
      // 517: pop2
      // 518: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 51b: ldc2_w 8399147737899180083
      // 51e: lload 2
      // 51f: pop2
      // 520: pop2
      // 521: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 524: bipush 5
      // 525: bipush 3
      // 526: ishr
      // 527: bipush 1
      // 528: dup
      // 529: pop2
      // 52a: ldc2_w 8395563942596867585
      // 52d: lload 2
      // 52e: pop2
      // 52f: pop2
      // 530: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 533: ldc2_w 8396364811214561280
      // 536: lload 2
      // 537: pop2
      // 538: pop2
      // 539: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 53c: iinc 5 1
      // 53f: ldc2_w 8396117746230994926
      // 542: lload 2
      // 543: pop2
      // 544: pop2
      // 545: getfield net/minecraft/class_1297.field_5976 Z
      // 548: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 54b: ldc2_w 8398230337120682615
      // 54e: lload 2
      // 54f: pop2
      // 550: pop2
      // 551: checkcast net/minecraft/class_2596
      // 554: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 557: aload 4
      // 559: ifnonnull 787
      // 55c: iload 5
      // 55e: goto 4a6
      // 561: ldc2_w 8400041672224610626
      // 564: lload 2
      // 565: pop2
      // 566: pop2
      // 567: checkcast net/minecraft/class_151
      // 56a: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56d: athrow
      // 56e: ldc2_w 8395563942596867585
      // 571: lload 2
      // 572: pop2
      // 573: pop2
      // 574: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 577: ldc2_w 8396364811214561280
      // 57a: lload 2
      // 57b: pop2
      // 57c: pop2
      // 57d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 580: ldc2_w 8396965279345880681
      // 583: lload 2
      // 584: pop2
      // 585: pop2
      // 586: invokevirtual net/minecraft/class_1309.method_6043 ()V
      // 589: aload 4
      // 58b: ifnull 75f
      // 58e: ldc2_w 8395563942596867585
      // 591: lload 2
      // 592: pop2
      // 593: pop2
      // 594: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 597: ldc2_w 8396364811214561280
      // 59a: lload 2
      // 59b: pop2
      // 59c: pop2
      // 59d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5a0: aload 4
      // 5a2: ifnonnull 60e
      // 5a5: goto 5b5
      // 5a8: ldc2_w 8400041672224610626
      // 5ab: lload 2
      // 5ac: pop2
      // 5ad: pop2
      // 5ae: checkcast net/minecraft/class_151
      // 5b1: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b4: athrow
      // 5b5: ldc2_w 8399783363794664709
      // 5b8: lload 2
      // 5b9: pop2
      // 5ba: pop2
      // 5bb: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 5be: ifeq 5fc
      // 5c1: goto 5d1
      // 5c4: ldc2_w 8400041672224610626
      // 5c7: lload 2
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: checkcast net/minecraft/class_151
      // 5cd: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d0: athrow
      // 5d1: ldc2_w 8395563942596867585
      // 5d4: lload 2
      // 5d5: pop2
      // 5d6: pop2
      // 5d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5da: ldc2_w 8396364811214561280
      // 5dd: lload 2
      // 5de: pop2
      // 5df: pop2
      // 5e0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5e3: ldc2_w 8396965279345880681
      // 5e6: lload 2
      // 5e7: pop2
      // 5e8: pop2
      // 5e9: invokevirtual net/minecraft/class_1309.method_6043 ()V
      // 5ec: goto 5fc
      // 5ef: ldc2_w 8400041672224610626
      // 5f2: lload 2
      // 5f3: pop2
      // 5f4: pop2
      // 5f5: checkcast net/minecraft/class_151
      // 5f8: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5fb: athrow
      // 5fc: ldc2_w 8395563942596867585
      // 5ff: lload 2
      // 600: pop2
      // 601: pop2
      // 602: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 605: ldc2_w 8396364811214561280
      // 608: lload 2
      // 609: pop2
      // 60a: pop2
      // 60b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60e: ldc2_w 8399444919116377423
      // 611: lload 2
      // 612: pop2
      // 613: pop2
      // 614: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 617: ldc2_w 0.1
      // 61a: dconst_0
      // 61b: dup2_x2
      // 61c: ldc2_w 8397051478809302514
      // 61f: lload 2
      // 620: pop2
      // 621: pop2
      // 622: invokevirtual net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 625: pop
      // 626: goto 75f
      // 629: goto 43e
      // 62c: ldc2_w 8395563942596867585
      // 62f: lload 2
      // 630: pop2
      // 631: pop2
      // 632: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 635: ldc2_w 8396364811214561280
      // 638: lload 2
      // 639: pop2
      // 63a: pop2
      // 63b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 63e: ldc2_w 8399783363794664709
      // 641: lload 2
      // 642: pop2
      // 643: pop2
      // 644: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 647: aload 4
      // 649: ifnonnull 6ff
      // 64c: ifne 6cf
      // 64f: goto 65f
      // 652: ldc2_w 8400041672224610626
      // 655: lload 2
      // 656: pop2
      // 657: pop2
      // 658: checkcast net/minecraft/class_151
      // 65b: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65e: athrow
      // 65f: ldc2_w 8395796667692252121
      // 662: lload 2
      // 663: pop2
      // 664: pop2
      // 665: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 668: ldc2_w 8397336728939620939
      // 66b: lload 2
      // 66c: pop2
      // 66d: pop2
      // 66e: invokeinterface org/rusherhack/client/api/system/IServerState.isPlayerSprinting ()Z 1
      // 673: aload 4
      // 675: ifnonnull 6ff
      // 678: goto 688
      // 67b: ldc2_w 8400041672224610626
      // 67e: lload 2
      // 67f: pop2
      // 680: pop2
      // 681: checkcast net/minecraft/class_151
      // 684: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 687: athrow
      // 688: ifne 6cf
      // 68b: goto 69b
      // 68e: ldc2_w 8400041672224610626
      // 691: lload 2
      // 692: pop2
      // 693: pop2
      // 694: checkcast net/minecraft/class_151
      // 697: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69a: athrow
      // 69b: ldc2_w 8396946048115068493
      // 69e: lload 2
      // 69f: pop2
      // 6a0: pop2
      // 6a1: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 6a4: fconst_0
      // 6a5: fcmpl
      // 6a6: aload 4
      // 6a8: ifnonnull 6ff
      // 6ab: goto 6bb
      // 6ae: ldc2_w 8400041672224610626
      // 6b1: lload 2
      // 6b2: pop2
      // 6b3: pop2
      // 6b4: checkcast net/minecraft/class_151
      // 6b7: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6ba: athrow
      // 6bb: ifle 6cf
      // 6be: goto 6ce
      // 6c1: ldc2_w 8400041672224610626
      // 6c4: lload 2
      // 6c5: pop2
      // 6c6: pop2
      // 6c7: checkcast net/minecraft/class_151
      // 6ca: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6cd: athrow
      // 6ce: return
      // 6cf: ldc2_w 8395563942596867585
      // 6d2: lload 2
      // 6d3: pop2
      // 6d4: pop2
      // 6d5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6d8: ldc2_w 8396364811214561280
      // 6db: lload 2
      // 6dc: pop2
      // 6dd: pop2
      // 6de: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6e1: aload 4
      // 6e3: ifnonnull 724
      // 6e6: ldc2_w 8399783363794664709
      // 6e9: lload 2
      // 6ea: pop2
      // 6eb: pop2
      // 6ec: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 6ef: goto 6ff
      // 6f2: ldc2_w 8400041672224610626
      // 6f5: lload 2
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: checkcast net/minecraft/class_151
      // 6fb: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6fe: athrow
      // 6ff: ifeq 72d
      // 702: ldc2_w 8395563942596867585
      // 705: lload 2
      // 706: pop2
      // 707: pop2
      // 708: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 70b: ldc2_w 8396364811214561280
      // 70e: lload 2
      // 70f: pop2
      // 710: pop2
      // 711: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 714: goto 724
      // 717: ldc2_w 8400041672224610626
      // 71a: lload 2
      // 71b: pop2
      // 71c: pop2
      // 71d: checkcast net/minecraft/class_151
      // 720: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 723: athrow
      // 724: ldc2_w 8396965279345880681
      // 727: lload 2
      // 728: pop2
      // 729: pop2
      // 72a: invokevirtual net/minecraft/class_1309.method_6043 ()V
      // 72d: aload 6
      // 72f: aload 8
      // 731: aload 6
      // 733: ldc2_w 8398808376177597054
      // 736: lload 2
      // 737: pop2
      // 738: pop2
      // 739: getfield org/rusherhack/client/impl/Module_D55077.ҩ Lorg/rusherhack/core/utils/Timer;
      // 73c: ldc2_w 8396504704116264072
      // 73f: lload 2
      // 740: pop2
      // 741: pop2
      // 742: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 745: ldc2_w 8398357923640200300
      // 748: lload 2
      // 749: pop2
      // 74a: pop2
      // 74b: putfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 74e: aload 1
      // 74f: bipush 3
      // 750: bipush 5
      // 751: iand
      // 752: dup
      // 753: dup
      // 754: pop2
      // 755: ldc2_w 8398571489085900206
      // 758: lload 2
      // 759: pop2
      // 75a: pop2
      // 75b: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 75e: return
      // 75f: ldc2_w 8395563942596867585
      // 762: lload 2
      // 763: pop2
      // 764: pop2
      // 765: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 768: ldc2_w 8396364811214561280
      // 76b: lload 2
      // 76c: pop2
      // 76d: pop2
      // 76e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 771: aload 1
      // 772: ldc2_w 8397607938178580114
      // 775: lload 2
      // 776: pop2
      // 777: pop2
      // 778: invokevirtual org/rusherhack/client/api/events/player/EventInteract.getTargetEntity ()Lnet/minecraft/class_1297;
      // 77b: ldc2_w 8394723081671319587
      // 77e: lload 2
      // 77f: pop2
      // 780: pop2
      // 781: checkcast net/minecraft/class_1297
      // 784: invokevirtual net/minecraft/class_746.method_7277 (Lnet/minecraft/class_1297;)V
      // 787: return
      // 788: goto 081
      // 78b: aload 6
      // 78d: aload 4
      // 78f: ifnonnull 7e2
      // 792: ldc2_w 8397776666426801834
      // 795: lload 2
      // 796: pop2
      // 797: pop2
      // 798: getfield org/rusherhack/client/impl/Module_D55077.ҵ Z
      // 79b: ifeq 88d
      // 79e: goto 7ae
      // 7a1: ldc2_w 8400041672224610626
      // 7a4: lload 2
      // 7a5: pop2
      // 7a6: pop2
      // 7a7: checkcast net/minecraft/class_151
      // 7aa: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7ad: athrow
      // 7ae: aload 6
      // 7b0: dup
      // 7b1: bipush 3
      // 7b2: bipush 4
      // 7b3: iand
      // 7b4: bipush 1
      // 7b5: dup
      // 7b6: pop2
      // 7b7: ldc2_w 8397776666426801834
      // 7ba: lload 2
      // 7bb: pop2
      // 7bc: pop2
      // 7bd: putfield org/rusherhack/client/impl/Module_D55077.ҵ Z
      // 7c0: ldc2_w 8396619473078867780
      // 7c3: lload 2
      // 7c4: pop2
      // 7c5: pop2
      // 7c6: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 7c9: ldc2_w 8400126317597523058
      // 7cc: lload 2
      // 7cd: pop2
      // 7ce: pop2
      // 7cf: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7d2: goto 7e2
      // 7d5: ldc2_w 8400041672224610626
      // 7d8: lload 2
      // 7d9: pop2
      // 7da: pop2
      // 7db: checkcast net/minecraft/class_151
      // 7de: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e1: athrow
      // 7e2: ldc2_w 8396437723116528761
      // 7e5: lload 2
      // 7e6: pop2
      // 7e7: pop2
      // 7e8: getstatic org/rusherhack/client/impl/Enum_DBA485.DELAY Lorg/rusherhack/client/impl/Enum_DBA485;
      // 7eb: if_acmpne 81d
      // 7ee: ldc2_w 8395563942596867585
      // 7f1: lload 2
      // 7f2: pop2
      // 7f3: pop2
      // 7f4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7f7: ldc2_w 8396364811214561280
      // 7fa: lload 2
      // 7fb: pop2
      // 7fc: pop2
      // 7fd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 800: bipush 2
      // 801: bipush 3
      // 802: ixor
      // 803: dup
      // 804: dup
      // 805: pop2
      // 806: ldc2_w 8398145573679326715
      // 809: lload 2
      // 80a: pop2
      // 80b: pop2
      // 80c: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 80f: return
      // 810: ldc2_w 8400041672224610626
      // 813: lload 2
      // 814: pop2
      // 815: pop2
      // 816: checkcast net/minecraft/class_151
      // 819: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81c: athrow
      // 81d: ldc2_w 8395796667692252121
      // 820: lload 2
      // 821: pop2
      // 822: pop2
      // 823: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 826: ldc2_w 8397336728939620939
      // 829: lload 2
      // 82a: pop2
      // 82b: pop2
      // 82c: invokeinterface org/rusherhack/client/api/system/IServerState.isPlayerSprinting ()Z 1
      // 831: ifne 88d
      // 834: ldc2_w 8395563942596867585
      // 837: lload 2
      // 838: pop2
      // 839: pop2
      // 83a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 83d: ldc2_w 8396364811214561280
      // 840: lload 2
      // 841: pop2
      // 842: pop2
      // 843: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 846: ldc2_w 8395020135138299878
      // 849: lload 2
      // 84a: pop2
      // 84b: pop2
      // 84c: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 84f: new net/minecraft/class_2848
      // 852: dup
      // 853: ldc2_w 8395563942596867585
      // 856: lload 2
      // 857: pop2
      // 858: pop2
      // 859: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 85c: ldc2_w 8396364811214561280
      // 85f: lload 2
      // 860: pop2
      // 861: pop2
      // 862: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 865: ldc2_w 8398068612444394701
      // 868: lload 2
      // 869: pop2
      // 86a: pop2
      // 86b: getstatic net/minecraft/class_2848$class_2849.field_12981 Lnet/minecraft/class_2848$class_2849;
      // 86e: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 871: ldc2_w 8398230337120682615
      // 874: lload 2
      // 875: pop2
      // 876: pop2
      // 877: checkcast net/minecraft/class_2596
      // 87a: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 87d: goto 88d
      // 880: ldc2_w 8400041672224610626
      // 883: lload 2
      // 884: pop2
      // 885: pop2
      // 886: checkcast net/minecraft/class_151
      // 889: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88c: athrow
      // 88d: return
   }

   public boolean Ԅ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_D55077.a J
      // 003: ldc2_w 104749576299164
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 3400199256167219713
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w 3396426130428825862
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 01c: aload 3
      // 01d: ifnonnull 106
      // 020: ifeq 102
      // 023: goto 033
      // 026: ldc2_w 3400475315086770912
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: ldc2_w 3397072846884179174
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 03d: ldc2_w 3400540203475609552
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 046: checkcast org/rusherhack/client/impl/Enum_DBA485
      // 049: ldc2_w 3396902357934194651
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: getstatic org/rusherhack/client/impl/Enum_DBA485.DELAY Lorg/rusherhack/client/impl/Enum_DBA485;
      // 052: ldc2_w 3396744341702713556
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 05b: aload 3
      // 05c: ifnonnull 106
      // 05f: goto 06f
      // 062: ldc2_w 3400475315086770912
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: ifeq 102
      // 072: goto 082
      // 075: ldc2_w 3400475315086770912
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 0
      // 083: aload 3
      // 084: ifnonnull 0c4
      // 087: goto 097
      // 08a: ldc2_w 3400475315086770912
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: ldc2_w 3399915515831850958
      // 09a: lload 1
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 0a0: ifnonnull 0f0
      // 0a3: goto 0b3
      // 0a6: ldc2_w 3400475315086770912
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast net/minecraft/class_151
      // 0af: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: goto 0c4
      // 0b7: ldc2_w 3400475315086770912
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: ldc2_w 3399255187283657180
      // 0c7: lload 1
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: getfield org/rusherhack/client/impl/Module_D55077.ҩ Lorg/rusherhack/core/utils/Timer;
      // 0cd: ldc2_w 50.0
      // 0d0: ldc2_w 3400348902798301537
      // 0d3: lload 1
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 0d9: aload 3
      // 0da: ifnonnull 106
      // 0dd: ifne 102
      // 0e0: goto 0f0
      // 0e3: ldc2_w 3400475315086770912
      // 0e6: lload 1
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: bipush 1
      // 0f1: dup
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ireturn
      // 0f5: ldc2_w 3400475315086770912
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: bipush 0
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: ireturn
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 20136053779915L;
      long var10001 = 2338387272853095345L;
      var10001 = 2337610725403783251L;
      return this.Ź.getDisplayValue();
   }

   @Subscribe(
      priority = 1000
   )
   private void Ό(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_D55077.a J
      // 003: ldc2_w 49110604681666
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7173780263790857889
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 0b9
      // 01d: ldc2_w -7171243329021755464
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield org/rusherhack/client/impl/Module_D55077.Ź Lorg/rusherhack/core/setting/EnumSetting;
      // 026: ldc2_w -7174420424272014194
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02f: ldc2_w -7171336594094945147
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: getstatic org/rusherhack/client/impl/Enum_DBA485.DELAY Lorg/rusherhack/client/impl/Enum_DBA485;
      // 038: if_acmpne 0b8
      // 03b: goto 04b
      // 03e: ldc2_w -7174628214716239426
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: aload 1
      // 04c: aload 4
      // 04e: ifnonnull 0b9
      // 051: goto 061
      // 054: ldc2_w -7174628214716239426
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: ldc2_w -7174059609704651632
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 06a: ifnull 0b8
      // 06d: goto 07d
      // 070: ldc2_w -7174628214716239426
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 1
      // 07e: ldc2_w -7174059609704651632
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 087: ldc2_w -7171806324521591879
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual net/minecraft/class_1309.method_29504 ()Z
      // 090: aload 4
      // 092: ifnonnull 0ce
      // 095: goto 0a5
      // 098: ldc2_w -7174628214716239426
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ifeq 0c4
      // 0a8: goto 0b8
      // 0ab: ldc2_w -7174628214716239426
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: aload 1
      // 0b9: aconst_null
      // 0ba: ldc2_w -7174059609704651632
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: putfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 0c3: return
      // 0c4: aload 1
      // 0c5: ldc2_w -7172389633771956650
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getfield org/rusherhack/client/impl/Module_D55077.ҵ Z
      // 0ce: aload 4
      // 0d0: ifnonnull 131
      // 0d3: ifeq 117
      // 0d6: goto 0e6
      // 0d9: ldc2_w -7174628214716239426
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: ldc2_w -7169906326256312579
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef: ldc2_w -7171549693729421060
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f8: bipush 3
      // 0f9: bipush 3
      // 0fa: ixor
      // 0fb: bipush 1
      // 0fc: dup
      // 0fd: pop2
      // 0fe: ldc2_w -7174132892919526137
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 107: goto 117
      // 10a: ldc2_w -7174628214716239426
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: aload 1
      // 118: ldc2_w -7174059609704651632
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 121: ldc2_w -7170525605795134774
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_1297
      // 12a: invokestatic org/rusherhack/client/C_A5B9D1.Ʀ (Lnet/minecraft/class_1297;)F
      // 12d: ldc_w 3.0
      // 130: fcmpl
      // 131: aload 4
      // 133: ifnonnull 1a4
      // 136: ifle 162
      // 139: goto 149
      // 13c: ldc2_w -7174628214716239426
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: checkcast net/minecraft/class_151
      // 145: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 148: athrow
      // 149: aload 1
      // 14a: aconst_null
      // 14b: ldc2_w -7174059609704651632
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: putfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 154: return
      // 155: ldc2_w -7174628214716239426
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: ldc2_w -7171035330336907753
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 16b: aload 1
      // 16c: ldc2_w -7174059609704651632
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 175: ldc2_w -7171851574631975085
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_1297
      // 17e: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_1297;)V 2
      // 183: ldc2_w -7171035330336907753
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 18c: aload 1
      // 18d: ldc2_w -7174059609704651632
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 196: ldc2_w -7172559034353842440
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast net/minecraft/class_1297
      // 19f: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_1297;)Z 2
      // 1a4: aload 4
      // 1a6: ifnonnull 1d1
      // 1a9: ifne 1bd
      // 1ac: goto 1bc
      // 1af: ldc2_w -7174628214716239426
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: return
      // 1bd: ldc2_w -7169813801749015771
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 1c6: ldc2_w -7172759211100372297
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: invokeinterface org/rusherhack/client/api/system/IServerState.isPlayerSprinting ()Z 1
      // 1d1: aload 4
      // 1d3: ifnonnull 215
      // 1d6: ifeq 1ea
      // 1d9: goto 1e9
      // 1dc: ldc2_w -7174628214716239426
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: checkcast net/minecraft/class_151
      // 1e5: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e8: athrow
      // 1e9: return
      // 1ea: aload 1
      // 1eb: aload 4
      // 1ed: ifnonnull 2b8
      // 1f0: ldc2_w -7173416738034355582
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: getfield org/rusherhack/client/impl/Module_D55077.ҩ Lorg/rusherhack/core/utils/Timer;
      // 1f9: ldc2_w 1000.0
      // 1fc: ldc2_w -7174792065966790081
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 205: goto 215
      // 208: ldc2_w -7174628214716239426
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast net/minecraft/class_151
      // 211: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 214: athrow
      // 215: ifne 2b7
      // 218: aload 1
      // 219: ldc2_w -7173416738034355582
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getfield org/rusherhack/client/impl/Module_D55077.ҩ Lorg/rusherhack/core/utils/Timer;
      // 222: ldc2_w 50.0
      // 225: ldc2_w -7174792065966790081
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 22e: aload 4
      // 230: ifnonnull 2b4
      // 233: goto 243
      // 236: ldc2_w -7174628214716239426
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: checkcast net/minecraft/class_151
      // 23f: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 242: athrow
      // 243: ifeq 299
      // 246: goto 256
      // 249: ldc2_w -7174628214716239426
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast net/minecraft/class_151
      // 252: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 255: athrow
      // 256: ldc2_w -7169906326256312579
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25f: ldc2_w -7171549693729421060
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 268: ldc2_w -7174675434094881287
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 271: aload 4
      // 273: ifnonnull 2b4
      // 276: goto 286
      // 279: ldc2_w -7174628214716239426
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: checkcast net/minecraft/class_151
      // 282: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 285: athrow
      // 286: ifne 2b7
      // 289: goto 299
      // 28c: ldc2_w -7174628214716239426
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: checkcast net/minecraft/class_151
      // 295: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 298: athrow
      // 299: ldc2_w -7170969539126090063
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 2a2: fconst_0
      // 2a3: fcmpl
      // 2a4: goto 2b4
      // 2a7: ldc2_w -7174628214716239426
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: checkcast net/minecraft/class_151
      // 2b0: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b3: athrow
      // 2b4: ifle 349
      // 2b7: aload 1
      // 2b8: aconst_null
      // 2b9: aload 1
      // 2ba: ldc2_w -7173416738034355582
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: getfield org/rusherhack/client/impl/Module_D55077.ҩ Lorg/rusherhack/core/utils/Timer;
      // 2c3: ldc2_w -7171410346026605452
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 2cc: ldc2_w -7169906326256312579
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d5: ldc2_w -7174533189694412396
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 2de: ldc2_w -7169906326256312579
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e7: ldc2_w -7171549693729421060
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2f0: aload 1
      // 2f1: ldc2_w -7174059609704651632
      // 2f4: lload 2
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 2fa: ldc2_w -7172937428493479852
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: checkcast net/minecraft/class_1297
      // 303: checkcast net/minecraft/class_1657
      // 306: invokevirtual net/minecraft/class_636.method_2918 (Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V
      // 309: ldc2_w -7169906326256312579
      // 30c: lload 2
      // 30d: pop2
      // 30e: pop2
      // 30f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 312: ldc2_w -7171549693729421060
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 31b: ldc2_w -7170449043065051366
      // 31e: lload 2
      // 31f: pop2
      // 320: pop2
      // 321: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 324: new net/minecraft/class_2879
      // 327: dup
      // 328: ldc2_w -7172674487520532839
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 331: invokespecial net/minecraft/class_2879.<init> (Lnet/minecraft/class_1268;)V
      // 334: ldc2_w -7173977756172670325
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: checkcast net/minecraft/class_2596
      // 33d: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 340: ldc2_w -7174059609704651632
      // 343: lload 2
      // 344: pop2
      // 345: pop2
      // 346: putfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 349: return
   }

   public boolean ɂ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_D55077.a J
      // 03: ldc2_w 88180636757204
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6816232934451999671
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -6815484565237391538
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 1c: aload 3
      // 1d: ifnonnull ae
      // 20: ifeq aa
      // 23: goto 33
      // 26: ldc2_w -6811442375069152088
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -6814094445724815437
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Module_D55077.ӿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d: ldc2_w -6811366526007400040
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 46: checkcast java/lang/Boolean
      // 49: ldc2_w -6816451414044053391
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 52: aload 3
      // 53: ifnonnull ae
      // 56: goto 66
      // 59: ldc2_w -6811442375069152088
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifeq aa
      // 69: goto 79
      // 6c: ldc2_w -6811442375069152088
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 0
      // 7a: ldc2_w -6816512143531075194
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: getfield org/rusherhack/client/impl/Module_D55077.ʒ Lnet/minecraft/class_1309;
      // 83: ifnull aa
      // 86: goto 96
      // 89: ldc2_w -6811442375069152088
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast net/minecraft/class_151
      // 92: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95: athrow
      // 96: bipush 5
      // 97: bipush 2
      // 98: ishr
      // 99: dup
      // 9a: dup
      // 9b: pop2
      // 9c: ireturn
      // 9d: ldc2_w -6811442375069152088
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: bipush 0
      // ab: bipush 1
      // ac: dup
      // ad: pop2
      // ae: ireturn
   }

   public Module_D55077() {
      long var1 = a ^ 126288276280852L;
      short var10002 = 28921;
      long var10003 = 8000944607064777338L ^ var1;
      short var5 = 8068;
      long var10004 = 356776318987209989L ^ var1;
      var10004 = -2613927109614911826L;
      super("Criticals", "Always do critical hits", ModuleCategory.COMBAT);
      short var14 = 18487;
      long var10005 = 4933768094622210736L ^ var1;
      var10005 = -2619622395425505330L;
      short var19 = 245;
      long var10006 = 8476975706187502193L ^ var1;
      var10006 = -2620748129313666077L;
      var10006 = -2617693999253992621L;
      this.Ź = new EnumSetting<>("Mode", "Method to achieve critical hits", Enum_DBA485.DELAY);
      short var6 = 8928;
      var10004 = 5950894627474223200L ^ var1;
      var10004 = -2619622395425505330L;
      int var17 = 3 >> 1;
      int var30 = 3 >> 1;
      var10005 = -2619894091405910239L;
      BooleanSetting var10001 = new BooleanSetting("Strict", Boolean.valueOf((boolean)var17));
      BooleanSupplier var4 = () -> {
         long var1x = a ^ 101356591607792L;

         try {
            long var4x = 7082139848915698058L;
            var4x = 7087863334719154876L;
            Object var10000 = this.Ź.getValue();
            var4x = 7082374978813125574L;
            if (var10000 == Enum_DBA485.PACKET) {
               int var7x = 5 >> 2;
               return (boolean)(5 >> 2);
            }
         } catch (class_151 var3x) {
            long var10001x = 7087796247252242316L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = -2616994377339815966L;
      this.Ǚ = var10001.setVisibility(var4);
      short var10011 = 21554;
      long var10012 = 5227715924533954228L ^ var1;
      var10012 = -2620748129313666077L;
      short var45 = 2308;
      long var10013 = 7059876722070461318L ^ var1;
      var10013 = -2619622395425505330L;
      int var47 = 2 ^ 3;
      int var10015 = 2 ^ 3;
      long var10014 = -2619894091405910239L;
      this.ӿ = new BooleanSetting("WhileSprinting", "Allows criticals while sprinting", Boolean.valueOf((boolean)var47));
      int var10009 = 1;
      double[] var10007 = new double[4];
      var10009 = (boolean)1;
      var10009 = 3 >> 2;
      int var40 = 1;
      var10007[var10009] = 0.05;
      var40 = 3 & 5;
      var10007[3 & 5] = 0.0;
      boolean var42 = true;
      var10007[2] = 0.012;
      var42 = true;
      var10007[3] = 0.0;
      this.џ = var10007;
      boolean var31 = true;
      double[] var21 = new double[4];
      boolean var32 = true;
      int var33 = 3 & 4;
      int var36 = 1;
      var21[var33] = 0.062;
      var36 = 2 ^ 3;
      var21[2 ^ 3] = 0.0;
      boolean var38 = true;
      var21[2] = 0.072;
      var38 = true;
      var21[3] = 0.0;
      this.Ӥ = var21;
      this.ҩ = new Timer();
      var10003 = -2618188008360429131L;
      ѕ = this;
      boolean var9 = true;
      Setting[] var3 = new Setting[3];
      boolean var10 = true;
      int var11 = 2 & 5;
      boolean var22 = true;
      var10005 = -2617437602315634578L;
      var3[var11] = this.Ź;
      int var12 = 5 >> 2;
      int var24 = 5 >> 2;
      var10005 = -2613628109508476689L;
      var3[var12] = this.Ǚ;
      boolean var26 = true;
      var10005 = -2616771855196662413L;
      var3[2] = this.ӿ;
      d<"é">(this, var3, -2617306071315785583L, var1);
   }

   @Subscribe
   private void Ӗ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_D55077.a J
      // 03: ldc2_w 114324494597169
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5655721187694633812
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
      // 18: ldc2_w -5648434827773164591
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: instanceof net/minecraft/class_2879
      // 24: aload 4
      // 26: ifnonnull 62
      // 29: ifeq 85
      // 2c: goto 3c
      // 2f: ldc2_w -5648126401491903411
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 1
      // 3d: ldc2_w -5656050352469254287
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/Module_D55077.ҩ Lorg/rusherhack/core/utils/Timer;
      // 46: ldc2_w 25.0
      // 49: ldc2_w -5648270459133491252
      // 4c: lload 2
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 52: goto 62
      // 55: ldc2_w -5648126401491903411
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: ifne 85
      // 65: aload 0
      // 66: bipush 4
      // 67: bipush 5
      // 68: ixor
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: ldc2_w -5655786837251424095
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 75: goto 85
      // 78: ldc2_w -5648126401491903411
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/client/impl/Module_D55077.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: return
   }

   static {
      b();
      long var0 = a ^ 133297699650514L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "@HWÁçOä]\u007fy»9ÄG\u00adª¯?d»\u008bÛÝã\u0085\u0087n\u0004\u001bÛ\u0016I:E\u0003\u007f©l\u0000\u009cRé\u008bVCyñí\u001b+ù\u0002`\u0004 \u009b\b}NÒ\u008ba1¿ \u001c\u0094\u0095¶L\u008bòÑïf¬ÇÍ\u0012\u00130ÒÊlQ£\u0015³ñ÷\u0087×V\u0092\u007f\u0084\u0000\u0010VwÌ¶T]ÉÐ*\u000f²\u009erÙ\u001e\r(ý]æhÐ¤fª!b\u0006o5¬¬Ì¬\f\u009cQ¢\u0099\u008b[9\u0003dª~ÆNv¸\u007f¦fY\u0097õE\u0018\nþ\u001d9\u0086;iWÍ° zJl\u000f\u0080ÍqþsV\u0093~«";
      int var8 = "@HWÁçOä]\u007fy»9ÄG\u00adª¯?d»\u008bÛÝã\u0085\u0087n\u0004\u001bÛ\u0016I:E\u0003\u007f©l\u0000\u009cRé\u008bVCyñí\u001b+ù\u0002`\u0004 \u009b\b}NÒ\u008ba1¿ \u001c\u0094\u0095¶L\u008bòÑïf¬ÇÍ\u0012\u00130ÒÊlQ£\u0015³ñ÷\u0087×V\u0092\u007f\u0084\u0000\u0010VwÌ¶T]ÉÐ*\u000f²\u009erÙ\u001e\r(ý]æhÐ¤fª!b\u0006o5¬¬Ì¬\f\u009cQ¢\u0099\u008b[9\u0003dª~ÆNv¸\u007f¦fY\u0097õE\u0018\nþ\u001d9\u0086;iWÍ° zJl\u000f\u0080ÍqþsV\u0093~«"
         .length();
      char var5 = '@';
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
                     c = new String[7];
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

                  var6 = "û0\u0083à\u0001ë{hvÁY\u008b\u0099ë\u0019;8ÉðÑÖu\rfõ \u0088£½Öh:(D\u000fÐ\u009fÄj¨ç\u008cý§\u0013\u0003ÖÖE \u0097mOQ0(\u0013\u0006â\u0087u\u0087\u0085o}Á\u0084\u0002bÇ?\u001ab";
                  var8 = "û0\u0083à\u0001ë{hvÁY\u008b\u0099ë\u0019;8ÉðÑÖu\rfõ \u0088£½Öh:(D\u000fÐ\u009fÄj¨ç\u008cý§\u0013\u0003ÖÖE \u0097mOQ0(\u0013\u0006â\u0087u\u0087\u0085o}Á\u0084\u0002bÇ?\u001ab"
                     .length();
                  var5 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18741;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_D55077", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_D55077" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 55;
               case 2 -> 46;
               case 3 -> 6;
               case 4 -> 7;
               case 5 -> 63;
               case 6 -> 17;
               case 7 -> 21;
               case 8 -> 53;
               case 9 -> 29;
               case 10 -> 44;
               case 11 -> 8;
               case 12 -> 12;
               case 13 -> 4;
               case 14 -> 18;
               case 15 -> 31;
               case 16 -> 9;
               case 17 -> 26;
               case 18 -> 57;
               case 19 -> 43;
               case 20 -> 30;
               case 21 -> 39;
               case 22 -> 41;
               case 23 -> 47;
               case 24 -> 38;
               case 25 -> 35;
               case 26 -> 15;
               case 27 -> 25;
               case 28 -> 16;
               case 29 -> 49;
               case 30 -> 2;
               case 31 -> 32;
               case 32 -> 20;
               case 33 -> 59;
               case 34 -> 60;
               case 35 -> 51;
               case 36 -> 42;
               case 37 -> 54;
               case 38 -> 58;
               case 39 -> 45;
               case 40 -> 10;
               case 41 -> 56;
               case 42 -> 50;
               case 43 -> 61;
               case 44 -> 33;
               case 45 -> 28;
               case 46 -> 24;
               case 47 -> 34;
               case 48 -> 36;
               case 49 -> 27;
               case 50 -> 19;
               case 51 -> 11;
               case 52 -> 52;
               case 53 -> 22;
               case 54 -> 40;
               case 55 -> 1;
               case 56 -> 0;
               case 57 -> 37;
               case 58 -> 23;
               case 59 -> 62;
               case 60 -> 3;
               case 61 -> 14;
               case 62 -> 5;
               default -> 48;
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
      f[0] = "Uy\u000e;m)Ic\fgw=Y`Gvp._%\b{v1[\u007f\u0000zqr{e\u0000x~(Sd\u0007";
      f[1] = "'\u001a\u0001`\"0,\u0015\u0010/_(?\u0012\u0019f";
      f[2] = "ztJLC_fnH\u0010YKvm\u0003\u0001]CphYLXGej\u0003ѷ";
      f[3] = "\u0007'[vH\u0000\u001b=Y*R\u0014\u000b>\u0012;U\u0007\r{O=N\u0001\u0001;[vx\u001a\u00079Y9T&\r!H1T\u0012";
      f[4] = "_A8V!\u0001C[:\n;\u0015SXq\u001b?\u001dU]+V2\u0004Y\u001d9\u001d2\u0000EA:V>\u001bTF3\u001d}9_W*\u001467QG:\u001f<\u0006I";
      f[5] = "_ .}C\u0013C:,!Y\u0007S9g0]\u000fU<=}X\u000b@>gѯ";
      f[6] = "DPk\u0006~XO_zI\u0012[A]x\u0006>";
      f[7] = boolean.class;
      g[7] = "java/lang/Boolean";
      f[8] = "\u007fu\u001aw+\u001bco\u0018+1\u000fslS:6\u001cu)\u000e<-\u001ayi\u001aw\u001c\u0000ej.<-\u001ayi\u001a";
      f[9] = "of,}\tgqn62Agkd.uH|+E5sKwdi\tiWbin?n";
      f[10] = " <\u0010NQ?<&\u0012\u0012K+,%Y\u0003O#* \u0003NB:&`\u0011\u0005B>:<\u0012NN%+;\u001b\u0005\r\u0007 *\u0002\fF";
      f[11] = "Qgs\u001f@6x^o\u0005BjbJ\u007f\u0006\t{eYyCT}~_u\u0003@6YNh\u0019Nvm\u0010";
      f[12] = void.class;
      g[12] = "java/lang/Void";
      f[13] = "Y}zO+WEgx\u00131CUd3\u00026PS!x\u0017<LB!n\u0014;QU}t\u0003<\fez\u007f\u0012:P_mx\u0013\u001bCEj";
      f[14] = "\u0006k;XK\u0004\u001aq9\u0004Q\u0010\nrr\u0015U\u0018\fw(XX\u0001\u000079\u0000\\\u001f\u001djr\u0018\\\u0005\u001ev.\u001d\u00174\u001f|2\u0002i\u0010\nr9\u0002";
      f[15] = "B)aJpPB)v\u0016|_Xbv\b|J_\u0013'Q$\u000f";
      f[16] = "}01N\u0014fa*3\u0012\u000erq)x\u0003\tawl#\u0014\u000f\u007fal\u0002\t\u000bv`";
      f[17] = double.class;
      g[17] = "java/lang/Double";
      f[18] = "c\u001c\u001a6[\\c\u001c\rjWSyW\rtWF~&_-\u0007";
      f[19] = "x0\"|\u000bsd*  \u0011gt)k1\u0015or,1|\u0010kg.kǿ";
      f[20] = "xL";
      f[21] = "P\u001eB\u001fqbL\u0004@Ckv\\\u0007\u000bRleZB@GfyKBQHsr\u0011)STmc|\rKRf{S\rG]f";
      f[22] = "*\r^H:T*\rI\u00146[0FI\n6N77\u001bTn\t";
      f[23] = "wf\u000e\u0004\u000b-wf\u0019X\u0007\"m-\u0019F\u00077j\\L\u0012^t";
      f[24] = "49_bg\n49H>k\u0005.rH k\u0010)\u0003\u001cx<";
      f[25] = "F!\u001fw\u0014#F!\b+\u0018,\\j\b5\u00189[\u001bYmJ";
      f[26] = "jw\\(Krvm^tQffn\u0015eVu`+HcMslk\\(jbqqRh^";
      f[27] = "\u0011\u001c>\u00127I\u001a\u0013/]VG\u0011\u0018+\u0007";
      f[28] = "t9\u0006=.-t9\u0011a\"\"nr\u0011\u007f\"7i\u0003@+w|>?\u001er07EnJ'z";
      f[29] = "s5l(iSo/ntsG\u007f,%ewOy)\u007f(zVui~rrJoi[jz_y5^rrJo";
      f[30] = "\u000ft";
      f[31] = "u\u001a\u0012D\u0014mu\u001a\u0005\u0018\u0018boQ\u0005\u0006\u0018wh WYI=";
      f[32] = "i!}uGEi!j)KJsjj7K_t\u001b?h\u001e";
      f[33] = "EJ QE\u0019YP\"\r_\rISi\u001c[\u0005OV3QV\u001cC\u0016\"\tR\u0002^Ki\u000f[\rS]5Qr\u001aOV36Y\u0018OJ&\u001cCHk[3\u0016X\u0002";
      f[34] = "B_lP\u001f\u0016^En\f\u0005\u0002NF%\u001d\u0002\u0011H\u0003n\b\b\rY\u0003\u007f\u0007\u001d\u0006\u0003h}\u001b\u0003\u0017";
      f[35] = "y\bc\u0002p\u001fe\u0012a^j\u000bu\u0011*Om\u0018sTaZg\u0004bTwXc\rsTWXc\rs";
      f[36] = "vXX\u000ff-jBZS|9zA\u0011Bx1|DK\u000fu(p\u0004ZWq6mY\u0011Qx9`OM\u000fQ.|DKhz,|X^B`";
      f[37] = int.class;
      g[37] = "java/lang/Integer";
      f[38] = "7\u0017&;.;+\r$g4/;\u000eov0'=\u000b5;=>1K2l/:=\bo\\\u000f+*\u0013$g\u000f:9\u0011$";
      f[39] = "BT\rV\u0010b^N\u000f\n\nvNMD\u001b\u000e~HH\u001eV\u000bz]JDԚ";
      f[40] = "\u0006E";
      f[41] = "W-N\u0006g_W-YZkPMfYDkEJ\u0017\u000b\u001a3\u0001";
      f[42] = "\u001cg\u007f\u0012Z'\u001cghNV(\u0006,hPV=\u0001]8\r\u0007";
      f[43] = float.class;
      g[43] = "java/lang/Float";
      f[44] = "\u0013(";
      f[45] = "}{0\u0006RPaa2ZHDqbyKLLwg#\u0006AU{'\u0010DOGse$";
      f[46] = "\n\u0018_L;>\u0016\u0002]\u0010!*\u0006\u0001\u0016\u0001%\"\u0000\u0004LL(;\fDj\u0017:#\u0000\u0018p\u0003* $:q";
      f[47] = "1j\\cV`-p^?Lt=s\u0015.H|;vOcEe76](Ea+j^cIz:mW(\nA1\u007f\\!At<t^\u0000Kq+t^";
      f[48] = "\u001b/}g_#\u001b/j;S,\u0001dj%S9\u0006\u0015?z\u0004";
      f[49] = "\u0018\"h8\u0018Z\u00048jd\u0002N\u0014;!u\u0006F\u0012>{8\u000b_\u001e~|o\u0019[\u0012=!_8@\u00031{\u007f\u0005A:1aw\rJ\u0005";
      f[50] = "\u000bgY+\u0005,\u0017}[w\u001f8\u0007~\u0010f\u001b0\u0001{J+б";
      f[51] = "EOL_\u0005/EO[\u0003\t _\u0004[\u001d\t5Xu\tC^~";
      f[52] = "\u0004\u001c:C\r \u0004\u001c-\u001f\u0001/\u001eW-\u0001\u0001:\u0019&\u007f[U~";
      f[53] = "E\u0010]TS\rBWK\u0005c\u0003J\u0005BV4P\u001aQ\u0017:\r\u001fT\u0003V\u0002S\u001dQS";
      f[54] = "13PFKib!\tXsw32\nF\u001fEg~U\u0010C\u0012>.\u0003OKx90\u0015\u001cs";
      f[55] = "b\t:0}^g\u0014#1\u0013Ǥ[V0o(D9\u0015/+n";
      f[56] = "V\rri+q\u0001L-,NV+8\u0004\u001c\u0012\u001dV\rri+q\u0001L-,";
      f[57] = "4|\u0000}0Sdw\u001evPQ8: r4C8F\u001c*(N%#\u001bf2EU";
      f[58] = "\u0019QOI+t\u0002_Q\u001eF\u007f\u001aQTC\u0011(A\r\u0000\u0012Fs\u0016CVB#h\u0018]\u0001";
      f[59] = "\u0011.e\"\u00175@.m\u007f.bM/\r*EnM/U*KwO>,'RfNS";
      f[60] = "'Esnn(*H<dS=$Tvd?E&Csm)53R54Sx\"H278{&Bq\t";
      f[61] = "c$bs3{06;m\u000bea%8sgW6eh.;\u000016?+5k225h\u000b";
      f[62] = "\na{dFG\u000f|be(E3ozm\u0012\u0011A:\u007fmO,Xap8\u0015^\rdpe(";
      f[63] = "v1\u0010f]\u0000llK=%Qk0\u00162r\u00065cK^U\\ac\u001d&A_`f";
      f[64] = "6Nl\u001f\u001bx:Oh\u0013rb.ys\u0000\u0019`U\u001f`\u001aM=>\u001cd\u0010\u000e\u0003";
      f[65] = "j\u0004]=\u0015g3\nJe(f1\u000e^6Aj\b\u0000^&E\fk\u0006]d\u0016gh\u0002W'(";
      f[66] = "!5\u0002Gr\u001f=6\tQNƸMp^N>_pq\u0003Rp\"";
      f[67] = "\"ExL$\u0018tI9\u0013_[\"K\nD9K\"S%@3 rX&\u0012aKq\\,Q_\u0010%TzO6M=\n -";
      f[68] = "\n\u0004\u00162Lk\u000f\u0019\u000f3\"ї3\u001c\u0014iEdZQ\u0010/Y";
      f[69] = "Z)5V).\t;lH\u00110X(oV}\u0002\bk5\u0001\u0011hZ30\u000fzk^9s1!?VomX|'\b5\u000f";
      f[70] = "6ep.;>3xi/Uˏ\u000fe/'+86o/+d";
      f[71] = ":\u0005W\u0015/1/VT\u0018W12\u001aP\u001b;\u0003b\\\u000fLhT6\u0003J\u0013:-;\u001a[\u0012Wd5\u0005\u000b\u001e>9-[Q|";
      f[72] = "bc\n4',v%Aj\u001dYX\u00043\u001e^\u0010bc\n4',v%Aj";
      f[73] = "Tww[!\u0004\u000f#7ab\u007fR~6P/OT'u\nNF[5|\u0000~@\u0002v&a";
      f[74] = "W^v98~\u0004L/'\u0000`U_,9lR\u0002\u0018wd9\u0005SO2:zuF^tc\u0000";
      f[75] = "\tx(YC8\b3aK!5\u0003?\nTH5\u0003C6K\u00111\t\"lC[$n";
      f[76] = "gZk\"g<>T|zZ)2Sq)\u001d9[\nc#ei0\tg)&WgZk\"g<>T|zZ";
      f[77] = "6i\bks\u001f/b\u0017=\r\u0017#\u007f,oq\u0019)eeb6\b/9YvpCq\u0003";
      f[78] = "H7\u007fb\u0004`\u0012?5wcfU8.o\ne/,?h^:_>14\b\u0001";
      f[79] = "\u0019a\u001b2>=\u001c|\u00023Pӷ n\u0015*7kMc\u0018e=";
      f[80] = "L\u0013\u001a.9\u0018[\u0016U~\u0000HN%N~qDO&RmaOI\u001cLx\u0000\u0014Z\u001a\u0015)k\u0017^\u0010V\u0017";
      f[81] = "\u0012\u001f\u0011\u00054\u0003A\rH\u001b\f\u001d\u0010\u001eK\u0005`/@]\u0015_\fE\u0012\u0005\u0014\\gF\u0016\u000fWb";
      f[82] = "'ms*L51{tt7$4}tw`we( \u001bE76!kdS!1\u007f";
      f[83] = "\rf`b\u0004l\u0018.,\u007f\u007f2\u0006S7{\u001c2\u001bx\u0019`\u007f(\u0005'/{\u001e>\fjo\u001cB<\u001a(nwA8\u0010kP";
      f[84] = "+U\u0015\u0013\u00150,K\u0003@-?&I\u001c\u001aA\rr\rFF-1'K\u0018\u0007]$6\rA}F65Q\u0006\rS's\b|\u0016A$/O\f\u0003Pbv5\u001c\u001dD4s_\u001b\u0003RgK";
      f[85] = "a2Yc402 \u0000}\f.c3\u0003c`\u001c0w_?\f{d,Xfe&|r\u0002\u0004";
      f[86] = "\f\u001d:@:\n\u0018\u001e;EU\u0017\u0011\u00021\u00199%FOhNUKD\u0019<\u001b5\u0018L\u0003j\u0010U\t\u0004N.\u00194\u001f\r\u0003n~e\u0018\u001fE3\u00178\u0000A\u001fQ";
      f[87] = "$SD(|\u0011wA\u001d6D\u000f&R\u001e((=u\u0016C~D\u00049Q\u0015?|Z;TEOy\u0005,\u0011@$z\u0001&R~";
      f[88] = "6HFg}_&\u001c^b\u0005ΊLW\u0007huAqVZt;";
      f[89] = "Yh=/\u007fdUbx|\u0016vh`2k';Xfk(}ZQiy!wjW0:{\u0016";
      f[90] = "'?\u0018\rc{<1\u0006Z\u000ep$?\u0003\u0007Y'\u007fcWR\u000e|(-\u0001\u0006kg&3V";
      f[91] = ">\b/t&vm\u001avj\u001eh<\tutrZkN.*!\r:\u0019kwd}/\b-.\u001e";
      f[92] = "xD<>\u0003\u001faO#h}\u0017mR\r8\u0007\u0017mR\u001c7\u0001\u0019|_Q*\u0005H\u007fI0<\f\u0005?.";
      f[93] = "\u007f6\u0019s`M,$@mXS}7Cs4a-t\u0012%X\u000b\u007f,\u001c*3\b{&_\u0014";
      f[94] = "}|tN\fnxamObҸD$\u007fO];/'{E\u001e";
      f[95] = "J\b\u0005\u0018H^\u0019\u001a\\\u0006p@H\t_\u0018\u001cr\u001bL\u0007Fp\u0018J\u0012\u0000A\u001b\u001bN\u0018C\u007f";
      f[96] = "W\u0004$?jPR\u0019=>\u0004ӌn[.`?J\f\u00181$y";
      f[97] = "\u007f\u0007KaE1,\u0015\u0012\u007f}$q\u0017\u0015j*w!EO\u0006@%wEOmC!}\u0006";
      f[98] = "IT!-\u0003PS\tzv{\u0001TU'y,V\n\u0002\u007f\u0015\u0014\u0012\u000f_{nG\u0000VA";
      f[99] = "iQ&7\u0018q%W\"8xl:\u0010\u00116\u0003{3\u0005,\t\u0011g*\u0001]nHxf\rmh\u0011;<l";
      f[100] = "e3O=D\u0006'\"\n= $\u0003\rlQ\u001b\u001d%$P1Y\f`$";
      f[101] = "v\u0018J-4\u0014cP\u00060OV~\u0005\u0013/\"qa\u0015\u0013/.L`i\u0001+\u007fTa\b\u0017\"2\u0014\u0006Y\u00100tIo\u0004\bn.+";
      f[102] = "In\"<\b\u0007Cn.se[A)-%\ti\u0016dpzY>\u0011:*}[U\u0012> >e";
      f[103] = "]\u0000\u0001L]K\u001e\u001fE\n,R\n\u0012f\u0016WH\r\u000f\\\u0016PXgPT\rFP\r\u001e[\u0015L)]\u0000\u0001L]K\u001e\u001fE\n,";
      f[104] = "\u0018aPh1\u001a\u001a?Rv\nPJ?O\u007fvG]\u000bCxvKA?U\u00045PM>\\ol\u0011I6.4`I\u001c2Gix\u0017FP";
      f[105] = "\u0017T\u0006*\u0001\u0000\u0017\\\u001ahs\n\u0005\u0011 6\u000f\f\u0014\f\u001d76\f\u000e\u0004\u0015<\te\u0018\u001cJ/\bZ\rT\u00062s";
      f[106] = "B#\u0005M[fN\"\u0001A2rL3(FVym.\u001dS[{J\"fR\u000b&K=W]OqXO";
      f[107] = "\\jhe\u001cj\u001e{-exR.ZPD$\n\\jhe\u001cj\u001e{-e";
      f[108] = "n\u001bc!\u00043c\u0016,+9$i\np:9nn\u0012&$P3vL|F";
      f[109] = "1N)\u007f\u0016Us_l\u007fryGq\u001bBr\u000eqN>w\u0012L`\u000b>";
      f[110] = "\u0014^p\bCT\u0011Ci\t-Ŏ-\u0005)\u0015M__I/\u0011B";
      f[111] = "Y'\u0007&\u0019M\u001b6B&}J\u00180\u001d,\u0014Ib$\f+@\u0016\u00126\u0002w\u0016-";
      f[112] = "*:\u001b\u0014W*c2\u0016\u00189ƹXy\u0011ZFp9o\u0018\u0017\u0006\u0017%;R\u0000K&*\u007f\u0005\u00139";
      f[113] = "\u0010G5)m\u0011CUl7U\u0004\u001eWk\"\u0002QN\u00063N0\t\u0018Sw+%Z\u001b^";
      f[114] = "f\"gJrk50>TJud#=J&G3df\u0014z\u0010b3#I0`w\"e\u0010J";
      f[115] = "6*cah8t;&a\f5t,qiwXo``}|=h,zv\feb6'3gff<d\r";
      f[116] = "XX\tz[\u0018]E\u0010{5Юa\u0004\bxS\u001d\n\u0001\u0015aR";
      f[117] = ":FO6\u0017OiT\u0016(/Q8G\u00156Ccj\u0001Jn/O-\u000b\n6NY$FJQ\u001f^6\u0000\u00178BFhZu";
      f[118] = "wO\u0006;<ErR\u001f:RӂNW\u0004`5J'\u001a\u0000&)";
      f[119] = "N}\u00001\u0012E\u000f-\u000e$mKE\u0018\u000b4\u0002NS(lf\u0002M\u0001z\u0007e\u0006GBD";
      f[120] = "\u0000\u000f4O\u0002 S\u001dmQ:5\u000e\u001fjDm`QI5\u0011:f\u0000\u00151\u0016Qe\u0004\u001fr";
      f[121] = "Q_,w\u0012\u0010\u0010@1(m\u0011D2!t\u000fLW\r;)T\u0017";
      f[122] = "a\u000eb\u001d\u0016\u007fa\u0006~_dusKE\u000b\u001edsME\u001a\rfs7g\bT#'\u0006p\r\u001bs\u001e";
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
               var12 = D(1957062137187880L, 0L);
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
               var23 = D(1957062137187880L, 0L);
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
               var23 = D(1957062137187880L, 0L);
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
         if (var8 != 186 && var8 != 'g' && var8 != 218 && var8 != 200) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_D55077" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
