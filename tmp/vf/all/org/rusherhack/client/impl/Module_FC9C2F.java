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
import net.minecraft.class_151;
import net.minecraft.class_634;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_FC9C2F extends ToggleableModule {
   private final BooleanSetting Ґ;
   private final StringSetting ŉ;
   private final BooleanSetting Ȗ;
   private final StringSetting ɳ;
   private final Timer ǳ;
   private final BooleanSetting è;
   private final StringSetting x;
   private final BooleanSetting β;
   private final StringSetting Բ;
   private final BooleanSetting ӳ;
   private final NumberSetting<Float> Կ;
   private final StringSetting ш;
   private final BooleanSetting ց;
   private final BooleanSetting ǯ;
   private static final long a = C_D10D50.a(1915408979491991525L, 7516345775535696797L, MethodHandles.lookup().lookupClass()).a(4390086293356L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[95];
   private static final String[] g = new String[95];

   @Subscribe
   private void Ђ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_FC9C2F.a J
      // 003: ldc2_w 94986561056245
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 510935417751206863
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 507171621841622724
      // 01b: lload 2
      // 01c: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 509780856831158782
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 510345974198839091
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 06a
      // 03b: ifeq 06e
      // 03e: goto 04b
      // 041: ldc2_w 508672796711857505
      // 044: lload 2
      // 045: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: ldc2_w 508383760602437984
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 054: ldc2_w 509876826899859028
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual net/minecraft/class_310.method_1569 ()Z
      // 05d: goto 06a
      // 060: ldc2_w 508672796711857505
      // 063: lload 2
      // 064: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: ifeq 06e
      // 06d: return
      // 06e: aload 1
      // 06f: ldc2_w 509632376705085435
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 078: dup
      // 079: astore 0
      // 07a: instanceof net/minecraft/class_7439
      // 07d: aload 4
      // 07f: ifnonnull 0b7
      // 082: ifeq 0a8
      // 085: goto 092
      // 088: ldc2_w 508672796711857505
      // 08b: lload 2
      // 08c: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: checkcast net/minecraft/class_7439
      // 096: dup
      // 097: astore 6
      // 099: ldc2_w 506764663836814478
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual net/minecraft/class_7439.comp_763 ()Lnet/minecraft/class_2561;
      // 0a2: dup
      // 0a3: astore 8
      // 0a5: goto 133
      // 0a8: aload 1
      // 0a9: ldc2_w 509632376705085435
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0b2: dup
      // 0b3: astore 0
      // 0b4: instanceof net/minecraft/class_7438
      // 0b7: aload 4
      // 0b9: ifnonnull 11c
      // 0bc: ifeq 0fb
      // 0bf: goto 0cc
      // 0c2: ldc2_w 508672796711857505
      // 0c5: lload 2
      // 0c6: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: checkcast net/minecraft/class_7438
      // 0d0: dup
      // 0d1: astore 7
      // 0d3: ldc2_w 510041737497322863
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual net/minecraft/class_7438.comp_1103 ()Lnet/minecraft/class_2561;
      // 0dc: dup
      // 0dd: astore 0
      // 0de: aload 4
      // 0e0: ifnonnull 0f5
      // 0e3: ifnonnull 0f4
      // 0e6: goto 0f3
      // 0e9: ldc2_w 508672796711857505
      // 0ec: lload 2
      // 0ed: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: return
      // 0f4: aload 0
      // 0f5: dup
      // 0f6: astore 8
      // 0f8: goto 133
      // 0fb: aload 1
      // 0fc: ldc2_w 509632376705085435
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 105: dup
      // 106: astore 0
      // 107: aload 4
      // 109: ifnonnull 120
      // 10c: instanceof net/minecraft/class_7827
      // 10f: goto 11c
      // 112: ldc2_w 508672796711857505
      // 115: lload 2
      // 116: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: ifeq 132
      // 11f: aload 0
      // 120: checkcast net/minecraft/class_7827
      // 123: ldc2_w 507517978532274475
      // 126: lload 2
      // 127: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dup
      // 12d: astore 8
      // 12f: goto 133
      // 132: return
      // 133: ldc2_w 506959762331061019
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 13e: ldc2_w 510584125704936284
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/String
      // 147: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 14a: bipush 4
      // 14b: bipush 5
      // 14c: ixor
      // 14d: dup
      // 14e: dup
      // 14f: pop2
      // 150: ldc2_w 508201152675542341
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast java/lang/String
      // 159: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.parse (Ljava/lang/String;Z)Lorg/rusherhack/client/api/utils/objects/PlayerMessage;
      // 15c: dup
      // 15d: astore 6
      // 15f: ldc2_w 509157133252365572
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 168: aload 4
      // 16a: ifnonnull 195
      // 16d: ifnull 1dc
      // 170: goto 17d
      // 173: ldc2_w 508672796711857505
      // 176: lload 2
      // 177: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 6
      // 17f: ldc2_w 509157133252365572
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 188: goto 195
      // 18b: ldc2_w 508672796711857505
      // 18e: lload 2
      // 18f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: ldc2_w 508383760602437984
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19e: ldc2_w 506709251867734653
      // 1a1: lload 2
      // 1a2: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ldc2_w 506919885762096137
      // 1aa: lload 2
      // 1ab: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w 506959762331061019
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1bb: ldc2_w 506810470445652434
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: checkcast java/lang/String
      // 1c4: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 1c7: aload 4
      // 1c9: ifnonnull 215
      // 1cc: ifeq 1dd
      // 1cf: goto 1dc
      // 1d2: ldc2_w 508672796711857505
      // 1d5: lload 2
      // 1d6: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: return
      // 1dd: aload 5
      // 1df: dup
      // 1e0: ldc2_w 509934861009798101
      // 1e3: lload 2
      // 1e4: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: swap
      // 1ea: ldc2_w 509968595024463832
      // 1ed: lload 2
      // 1ee: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w 509780856831158782
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fc: checkcast java/lang/Float
      // 1ff: ldc2_w 510776960512678653
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: invokevirtual java/lang/Float.floatValue ()F
      // 208: ldc 1000.0
      // 20a: fmul
      // 20b: f2d
      // 20c: ldc2_w 510416867893314175
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 215: aload 4
      // 217: ifnonnull 230
      // 21a: ifne 22b
      // 21d: goto 22a
      // 220: ldc2_w 508672796711857505
      // 223: lload 2
      // 224: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: athrow
      // 22a: return
      // 22b: aload 6
      // 22d: instanceof org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 230: aload 4
      // 232: ifnonnull 4ab
      // 235: ifeq 48b
      // 238: goto 245
      // 23b: ldc2_w 508672796711857505
      // 23e: lload 2
      // 23f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: aload 6
      // 247: checkcast org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 24a: astore 7
      // 24c: aload 5
      // 24e: ldc2_w 507756434056590057
      // 251: lload 2
      // 252: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: ldc2_w 509780856831158782
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 260: checkcast java/lang/Boolean
      // 263: ldc2_w 510345974198839091
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 26c: ifne 27a
      // 26f: return
      // 270: ldc2_w 508672796711857505
      // 273: lload 2
      // 274: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: aload 7
      // 27c: ldc2_w 509157133252365572
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 285: astore 0
      // 286: ldc2_w 507868548972396947
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 28f: aload 0
      // 290: ldc2_w 508589983074866849
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: checkcast java/lang/String
      // 299: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 29e: aload 4
      // 2a0: ifnonnull 361
      // 2a3: ifeq 349
      // 2a6: goto 2b3
      // 2a9: ldc2_w 508672796711857505
      // 2ac: lload 2
      // 2ad: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: athrow
      // 2b3: aload 5
      // 2b5: ldc2_w 511049940997820249
      // 2b8: lload 2
      // 2b9: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ldc2_w 509780856831158782
      // 2c1: lload 2
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c7: checkcast java/lang/Boolean
      // 2ca: ldc2_w 510345974198839091
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2d3: aload 4
      // 2d5: ifnonnull 361
      // 2d8: goto 2e5
      // 2db: ldc2_w 508672796711857505
      // 2de: lload 2
      // 2df: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: ifeq 349
      // 2e8: goto 2f5
      // 2eb: ldc2_w 508672796711857505
      // 2ee: lload 2
      // 2ef: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: athrow
      // 2f5: aload 5
      // 2f7: dup
      // 2f8: ldc2_w 508760320252883440
      // 2fb: lload 2
      // 2fc: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: ldc2_w 509780856831158782
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 30a: checkcast java/lang/String
      // 30d: sipush 11311
      // 310: ldc2_w 2703901011648591591
      // 313: lload 2
      // 314: lxor
      // 315: pop2
      // 316: pop
      // 317: ldc "[name]"
      // 319: ldc2_w 508434099263785454
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: checkcast java/lang/String
      // 322: invokestatic org/rusherhack/core/command/exceptions/CommandException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 325: aload 0
      // 326: ldc2_w 507313473054528872
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast java/lang/CharSequence
      // 32f: checkcast java/lang/CharSequence
      // 332: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 335: ldc2_w 510190817461356227
      // 338: lload 2
      // 339: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: return
      // 33f: ldc2_w 508672796711857505
      // 342: lload 2
      // 343: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: athrow
      // 349: ldc2_w 507868548972396947
      // 34c: lload 2
      // 34d: pop2
      // 34e: pop2
      // 34f: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 352: aload 0
      // 353: ldc2_w 507571680460029646
      // 356: lload 2
      // 357: pop2
      // 358: pop2
      // 359: checkcast java/lang/String
      // 35c: invokeinterface org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z 2
      // 361: aload 4
      // 363: ifnonnull 43e
      // 366: ifeq 40c
      // 369: goto 376
      // 36c: ldc2_w 508672796711857505
      // 36f: lload 2
      // 370: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: athrow
      // 376: aload 5
      // 378: ldc2_w 509531239361661821
      // 37b: lload 2
      // 37c: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: ldc2_w 509780856831158782
      // 384: lload 2
      // 385: pop2
      // 386: pop2
      // 387: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 38a: checkcast java/lang/Boolean
      // 38d: ldc2_w 510345974198839091
      // 390: lload 2
      // 391: pop2
      // 392: pop2
      // 393: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 396: aload 4
      // 398: ifnonnull 43e
      // 39b: goto 3a8
      // 39e: ldc2_w 508672796711857505
      // 3a1: lload 2
      // 3a2: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: athrow
      // 3a8: ifeq 40c
      // 3ab: goto 3b8
      // 3ae: ldc2_w 508672796711857505
      // 3b1: lload 2
      // 3b2: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: athrow
      // 3b8: aload 5
      // 3ba: dup
      // 3bb: ldc2_w 508091330595439314
      // 3be: lload 2
      // 3bf: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: ldc2_w 509780856831158782
      // 3c7: lload 2
      // 3c8: pop2
      // 3c9: pop2
      // 3ca: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3cd: checkcast java/lang/String
      // 3d0: sipush 28045
      // 3d3: ldc2_w 3343929645891352395
      // 3d6: lload 2
      // 3d7: lxor
      // 3d8: pop2
      // 3d9: pop
      // 3da: ldc "[name]"
      // 3dc: ldc2_w 508800808035513187
      // 3df: lload 2
      // 3e0: pop2
      // 3e1: pop2
      // 3e2: checkcast java/lang/String
      // 3e5: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 3e8: aload 0
      // 3e9: ldc2_w 507313473054528872
      // 3ec: lload 2
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: checkcast java/lang/CharSequence
      // 3f2: checkcast java/lang/CharSequence
      // 3f5: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 3f8: ldc2_w 510190817461356227
      // 3fb: lload 2
      // 3fc: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: return
      // 402: ldc2_w 508672796711857505
      // 405: lload 2
      // 406: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: athrow
      // 40c: aload 5
      // 40e: aload 4
      // 410: ifnonnull 443
      // 413: ldc2_w 507698358741213315
      // 416: lload 2
      // 417: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41c: ldc2_w 509780856831158782
      // 41f: lload 2
      // 420: pop2
      // 421: pop2
      // 422: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 425: checkcast java/lang/Boolean
      // 428: ldc2_w 510345974198839091
      // 42b: lload 2
      // 42c: pop2
      // 42d: pop2
      // 42e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 431: goto 43e
      // 434: ldc2_w 508672796711857505
      // 437: lload 2
      // 438: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: athrow
      // 43e: ifeq 68f
      // 441: aload 5
      // 443: dup
      // 444: ldc2_w 509729812204676044
      // 447: lload 2
      // 448: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: ldc2_w 509780856831158782
      // 450: lload 2
      // 451: pop2
      // 452: pop2
      // 453: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 456: checkcast java/lang/String
      // 459: sipush 6134
      // 45c: ldc2_w 8007470352206826792
      // 45f: lload 2
      // 460: lxor
      // 461: pop2
      // 462: pop
      // 463: ldc "[name]"
      // 465: ldc2_w 508434099263785454
      // 468: lload 2
      // 469: pop2
      // 46a: pop2
      // 46b: checkcast java/lang/String
      // 46e: invokestatic org/rusherhack/core/command/exceptions/CommandException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 471: aload 0
      // 472: ldc2_w 507313473054528872
      // 475: lload 2
      // 476: pop2
      // 477: pop2
      // 478: checkcast java/lang/CharSequence
      // 47b: checkcast java/lang/CharSequence
      // 47e: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 481: ldc2_w 510190817461356227
      // 484: lload 2
      // 485: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: return
      // 48b: aload 5
      // 48d: ldc2_w 507116970444832982
      // 490: lload 2
      // 491: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: ldc2_w 509780856831158782
      // 499: lload 2
      // 49a: pop2
      // 49b: pop2
      // 49c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 49f: checkcast java/lang/Boolean
      // 4a2: ldc2_w 510345974198839091
      // 4a5: lload 2
      // 4a6: pop2
      // 4a7: pop2
      // 4a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4ab: ifeq 68f
      // 4ae: aload 6
      // 4b0: ldc2_w 510491644418293704
      // 4b3: lload 2
      // 4b4: pop2
      // 4b5: pop2
      // 4b6: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getMessage ()Ljava/lang/String;
      // 4b9: astore 0
      // 4ba: aload 5
      // 4bc: ldc2_w 507496805883723957
      // 4bf: lload 2
      // 4c0: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: ldc2_w 509780856831158782
      // 4c8: lload 2
      // 4c9: pop2
      // 4ca: pop2
      // 4cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4ce: checkcast java/lang/Boolean
      // 4d1: ldc2_w 510345974198839091
      // 4d4: lload 2
      // 4d5: pop2
      // 4d6: pop2
      // 4d7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4da: aload 4
      // 4dc: ifnonnull 56a
      // 4df: ifeq 569
      // 4e2: goto 4ef
      // 4e5: ldc2_w 508672796711857505
      // 4e8: lload 2
      // 4e9: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: athrow
      // 4ef: aload 0
      // 4f0: ldc2_w 511146172501986651
      // 4f3: lload 2
      // 4f4: pop2
      // 4f5: pop2
      // 4f6: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 4f9: ldc2_w 508383760602437984
      // 4fc: lload 2
      // 4fd: pop2
      // 4fe: pop2
      // 4ff: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 502: ldc2_w 506709251867734653
      // 505: lload 2
      // 506: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50b: ldc2_w 506919885762096137
      // 50e: lload 2
      // 50f: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: ldc2_w 506959762331061019
      // 517: lload 2
      // 518: pop2
      // 519: pop2
      // 51a: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 51f: ldc2_w 511146172501986651
      // 522: lload 2
      // 523: pop2
      // 524: pop2
      // 525: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 528: ldc2_w 508885456775573025
      // 52b: lload 2
      // 52c: pop2
      // 52d: pop2
      // 52e: checkcast java/lang/CharSequence
      // 531: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 534: aload 4
      // 536: ifnonnull 56a
      // 539: goto 546
      // 53c: ldc2_w 508672796711857505
      // 53f: lload 2
      // 540: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: athrow
      // 546: ifeq 569
      // 549: goto 556
      // 54c: ldc2_w 508672796711857505
      // 54f: lload 2
      // 550: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: athrow
      // 556: bipush 4
      // 557: bipush 5
      // 558: ixor
      // 559: dup
      // 55a: dup
      // 55b: pop2
      // 55c: goto 56d
      // 55f: ldc2_w 508672796711857505
      // 562: lload 2
      // 563: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 568: athrow
      // 569: bipush 0
      // 56a: bipush 1
      // 56b: dup
      // 56c: pop2
      // 56d: istore 1
      // 56e: aload 5
      // 570: ldc2_w 509578290874826745
      // 573: lload 2
      // 574: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 579: ldc2_w 509780856831158782
      // 57c: lload 2
      // 57d: pop2
      // 57e: pop2
      // 57f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 582: checkcast java/lang/String
      // 585: ldc2_w 507038284662623417
      // 588: lload 2
      // 589: pop2
      // 58a: pop2
      // 58b: invokevirtual java/lang/String.isBlank ()Z
      // 58e: aload 4
      // 590: ifnonnull 60f
      // 593: ifne 60e
      // 596: goto 5a3
      // 599: ldc2_w 508672796711857505
      // 59c: lload 2
      // 59d: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: athrow
      // 5a3: aload 0
      // 5a4: ldc2_w 511146172501986651
      // 5a7: lload 2
      // 5a8: pop2
      // 5a9: pop2
      // 5aa: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 5ad: aload 5
      // 5af: ldc2_w 509578290874826745
      // 5b2: lload 2
      // 5b3: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: ldc2_w 509780856831158782
      // 5bb: lload 2
      // 5bc: pop2
      // 5bd: pop2
      // 5be: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5c1: checkcast java/lang/String
      // 5c4: ldc2_w 511146172501986651
      // 5c7: lload 2
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 5cd: ldc2_w 508885456775573025
      // 5d0: lload 2
      // 5d1: pop2
      // 5d2: pop2
      // 5d3: checkcast java/lang/CharSequence
      // 5d6: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 5d9: aload 4
      // 5db: ifnonnull 60f
      // 5de: goto 5eb
      // 5e1: ldc2_w 508672796711857505
      // 5e4: lload 2
      // 5e5: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ea: athrow
      // 5eb: ifeq 60e
      // 5ee: goto 5fb
      // 5f1: ldc2_w 508672796711857505
      // 5f4: lload 2
      // 5f5: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: athrow
      // 5fb: bipush 3
      // 5fc: bipush 5
      // 5fd: iand
      // 5fe: dup
      // 5ff: dup
      // 600: pop2
      // 601: goto 612
      // 604: ldc2_w 508672796711857505
      // 607: lload 2
      // 608: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: athrow
      // 60e: bipush 0
      // 60f: bipush 1
      // 610: dup
      // 611: pop2
      // 612: istore 8
      // 614: iload 1
      // 615: aload 4
      // 617: ifnonnull 62c
      // 61a: ifne 62f
      // 61d: goto 62a
      // 620: ldc2_w 508672796711857505
      // 623: lload 2
      // 624: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: athrow
      // 62a: iload 8
      // 62c: ifeq 68f
      // 62f: aload 5
      // 631: dup
      // 632: ldc2_w 508260010988308629
      // 635: lload 2
      // 636: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63b: ldc2_w 509780856831158782
      // 63e: lload 2
      // 63f: pop2
      // 640: pop2
      // 641: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 644: checkcast java/lang/String
      // 647: sipush 4104
      // 64a: ldc2_w 3255549375087839955
      // 64d: lload 2
      // 64e: lxor
      // 64f: pop2
      // 650: pop
      // 651: ldc "[name]"
      // 653: ldc2_w 508800808035513187
      // 656: lload 2
      // 657: pop2
      // 658: pop2
      // 659: checkcast java/lang/String
      // 65c: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 65f: aload 6
      // 661: ldc2_w 509157133252365572
      // 664: lload 2
      // 665: pop2
      // 666: pop2
      // 667: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 66a: ldc2_w 507313473054528872
      // 66d: lload 2
      // 66e: pop2
      // 66f: pop2
      // 670: checkcast java/lang/CharSequence
      // 673: checkcast java/lang/CharSequence
      // 676: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 679: ldc2_w 510190817461356227
      // 67c: lload 2
      // 67d: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 682: goto 68f
      // 685: ldc2_w 508672796711857505
      // 688: lload 2
      // 689: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_FC9C2F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: athrow
      // 68f: return
   }

   public Module_FC9C2F() {
      long var1 = a ^ 17508982717021L;
      int var10015 = 17274;
      long var10016 = 4953902762621488664L ^ var1;
      short var166 = 7448;
      long var10017 = 2821194054774394997L ^ var1;
      var10017 = 1206025734751882449L;
      super("AutoReply", "Automatically reply to messages", ModuleCategory.CHAT);
      short var178 = 22169;
      long var10018 = 8650917633344363507L ^ var1;
      var10018 = 1199659072414768710L;
      String var179 = "}~Up[~yz[f";
      short var190 = 31512;
      long var10019 = 1228798381809530464L ^ var1;
      var10019 = 1200145721369060555L;
      String var191 = "Trigger reply for global chat messages";
      int var196 = 5 >> 3;
      boolean var10021 = true;
      long var10020 = 1206743507608784660L;
      this.β = new BooleanSetting(var179, var191, Boolean.valueOf((boolean)var196));
      short var167 = 14835;
      var10017 = 3668285536406156431L ^ var1;
      var10017 = 1199659072414768710L;
      String var168 = "wwTfS}Ta";
      short var182 = 11487;
      var10018 = 9066031715878117815L ^ var1;
      var10018 = 1200145721369060555L;
      String var183 = "Trigger response on mention of the player's name";
      int var194 = 3 >> 1;
      int var198 = 3 >> 1;
      var10019 = 1206743507608784660L;
      this.ց = new BooleanSetting(var168, var183, Boolean.valueOf((boolean)var194));
      var10015 = (short)170;
      var10016 = 5619154281580334539L ^ var1;
      var10016 = 1199659072414768710L;
      String var157 = "FH{]u_`nwBf";
      short var171 = 30710;
      var10017 = 6389847164514433675L ^ var1;
      var10017 = 1200145721369060555L;
      this.ŉ = new StringSetting(var157, "Text that must be in the message to trigger a reply", "");
      int var10014 = 11279;
      long var158 = 3061724918652379514L ^ var1;
      long var159 = 1199659072414768710L;
      String var146 = "@_bVk";
      var10015 = (short)13097;
      var10016 = 257508135627964014L ^ var1;
      var10016 = 1200145721369060555L;
      String var161 = "The response for global chat messages";
      short var174 = 29659;
      var10017 = 611300390939655851L ^ var1;
      var10017 = 1199659072414768710L;
      this.ш = new StringSetting(var146, var161, "Hello [name]");
      short var10013 = 8836;
      long var147 = 1494199297965797374L ^ var1;
      long var148 = 1200145721369060555L;
      String var137 = "Whispers";
      var10014 = (short)13365;
      long var162 = 3579599873653717338L ^ var1;
      long var163 = 1199659072414768710L;
      var10015 = 2 ^ 3;
      int var188 = 2 ^ 3;
      var10016 = 1206743507608784660L;
      this.Ȗ = new BooleanSetting(var137, "Trigger reply for whispers", Boolean.valueOf((boolean)var10015));
      short var10012 = 3688;
      long var138 = 650938579552994092L ^ var1;
      long var139 = 1200145721369060555L;
      var10013 = 19272;
      long var150 = 5745939045103978017L ^ var1;
      long var151 = 1199659072414768710L;
      String var141 = "Reply to friends";
      var10014 = 3 >> 1;
      int var176 = 3 >> 1;
      long var165 = 1206743507608784660L;
      this.è = new BooleanSetting("Friends", var141, Boolean.valueOf((boolean)var10014));
      short var10011 = 30303;
      long var126 = 6536273121328331571L ^ var1;
      long var127 = 1200145721369060555L;
      var10012 = 5681;
      long var142 = 4334512565847858005L ^ var1;
      long var143 = 1199659072414768710L;
      String var129 = "The response for friends";
      var10013 = 31869;
      long var153 = 5288357004023230779L ^ var1;
      long var154 = 1200145721369060555L;
      StringSetting var10009 = new StringSetting("Reply", var129, "/msg [name] I am AFK right now, please message me later");
      int var10010 = 2 & 5;
      int var130 = 1;
      long var117 = 1199155914087771642L;
      this.ɳ = var10009.setNameVisible((boolean)var10010);
      short var104 = 7087;
      long var118 = 316821122321487579L ^ var1;
      long var119 = 1199659072414768710L;
      var10011 = 29318;
      long var131 = 3576011928666865633L ^ var1;
      long var132 = 1200145721369060555L;
      String var121 = "Reply to enemies";
      var130 = 2 ^ 3;
      var10014 = 2 ^ 3;
      long var145 = 1206743507608784660L;
      this.ǯ = new BooleanSetting("Enemies", var121, Boolean.valueOf((boolean)var130));
      short var92 = 22176;
      long var105 = 7774242748612205534L ^ var1;
      long var106 = 1199659072414768710L;
      String var93 = "@_bVk";
      var104 = 14199;
      long var122 = 7366756693813082642L ^ var1;
      long var123 = 1200145721369060555L;
      String var108 = "The response for enemies";
      var10011 = 25645;
      long var134 = 2529978940510857547L ^ var1;
      long var135 = 1199659072414768710L;
      StringSetting var10007 = new StringSetting(var93, var108, "/msg [name] kys");
      int var10008 = 2 & 5;
      int var109 = 1;
      long var94 = 1199155914087771642L;
      this.x = var10007.setNameVisible((boolean)var10008);
      short var81 = 5697;
      long var95 = 8731212145814215478L ^ var1;
      long var96 = 1200145721369060555L;
      short var97 = 16241;
      long var110 = 137443187680915968L ^ var1;
      long var111 = 1199659072414768710L;
      String var98 = "Reply to randoms";
      var109 = 5 >> 2;
      var130 = 5 >> 2;
      long var125 = 1206743507608784660L;
      this.ӳ = new BooleanSetting("Randoms", var98, Boolean.valueOf((boolean)var109));
      short var72 = 29785;
      long var82 = 1709093554570918194L ^ var1;
      long var83 = 1200145721369060555L;
      var81 = 31878;
      long var99 = 200397935645979109L ^ var1;
      long var100 = 1199659072414768710L;
      String var85 = "The response for random players";
      short var101 = 1049;
      long var113 = 9002131559993411938L ^ var1;
      long var114 = 1200145721369060555L;
      StringSetting var10005 = new StringSetting("Reply", var85, "/msg [name] Who are you? Are you relevant enough to be telling me such things?");
      int var10006 = 5 >> 3;
      int var86 = 1;
      long var73 = 1199155914087771642L;
      this.Բ = var10005.setNameVisible((boolean)var10006);
      short var67 = 28027;
      long var74 = 6883532368510148612L ^ var1;
      long var75 = 1199659072414768710L;
      short var76 = 18104;
      long var87 = 4053309073723804609L ^ var1;
      long var88 = 1200145721369060555L;
      String var77 = "Only trigger while not actively tabbed into the game";
      var86 = 3 & 4;
      boolean var115 = true;
      long var102 = 1206743507608784660L;
      this.Ґ = new BooleanSetting("FocusCheck", var77, Boolean.valueOf((boolean)var86));
      short var38 = 9472;
      long var68 = 3030672633459288133L ^ var1;
      long var69 = 1199659072414768710L;
      String var39 = "n`Su]wHV_~[k";
      var67 = 23063;
      long var78 = 7943623215754598245L ^ var1;
      long var79 = 1200145721369060555L;
      String var71 = "The time to wait in seconds before being able to reply to another message";
      long var90 = 1199546829142428587L;
      Float var80 = 1.0F;
      long var103 = 1199546829142428587L;
      Float var91 = 0.0F;
      long var116 = 1199546829142428587L;
      NumberSetting var10003 = new NumberSetting<>(var39, var71, var80, var91, 5.0F);
      long var40 = 1206458736828811711L;
      this.Կ = var10003.incremental(0.1);
      this.ǳ = new Timer();
      long var10001 = 1198517967443515262L;
      BooleanSetting var10000 = this.β;
      boolean var17 = true;
      Setting[] var7 = new Setting[3];
      boolean var18 = true;
      int var19 = 5 >> 3;
      boolean var41 = true;
      long var42 = 1198700945221048093L;
      var7[var19] = this.ց;
      int var20 = 5 >> 2;
      int var43 = 5 >> 2;
      long var44 = 1205341056943728721L;
      var7[var20] = this.ŉ;
      boolean var45 = true;
      long var46 = 1199622466041126717L;
      var7[2] = this.ш;
      d<"í">(var10000, var7, 1204981942835499149L, var1);
      var10001 = 1206899527683135729L;
      var10000 = this.è;
      int var21 = 3 & 5;
      Setting[] var9 = new Setting[3 & 5];
      boolean var22 = true;
      int var23 = 3 & 4;
      boolean var47 = true;
      long var48 = 1199966719816738392L;
      var9[var23] = this.ɳ;
      d<"í">(var10000, var9, 1204981942835499149L, var1);
      var10001 = 1205397316322122965L;
      var10000 = this.ǯ;
      int var24 = 2 ^ 3;
      Setting[] var11 = new Setting[2 ^ 3];
      boolean var25 = true;
      int var26 = 3 & 4;
      boolean var49 = true;
      long var50 = 1199439440172537210L;
      var11[var26] = this.x;
      d<"í">(var10000, var11, 1204981942835499149L, var1);
      var10001 = 1199063028907816747L;
      var10000 = this.ӳ;
      int var27 = 2 ^ 3;
      Setting[] var13 = new Setting[2 ^ 3];
      boolean var28 = true;
      int var29 = 3 >> 2;
      boolean var51 = true;
      long var52 = 1205474995752006756L;
      var13[var29] = this.Բ;
      d<"í">(var10000, var13, 1204981942835499149L, var1);
      var10001 = 1198995741391430977L;
      var10000 = this.Ȗ;
      boolean var30 = true;
      Setting[] var15 = new Setting[3];
      boolean var31 = true;
      int var32 = 3 >> 2;
      boolean var53 = true;
      long var54 = 1206899527683135729L;
      var15[var32] = this.è;
      int var33 = 2 ^ 3;
      int var55 = 2 ^ 3;
      long var56 = 1205397316322122965L;
      var15[var33] = this.ǯ;
      boolean var57 = true;
      long var58 = 1199063028907816747L;
      var15[2] = this.ӳ;
      d<"í">(var10000, var15, 1204981942835499149L, var1);
      boolean var34 = true;
      Setting[] var16 = new Setting[4];
      boolean var35 = true;
      int var36 = 3 >> 2;
      boolean var59 = true;
      long var60 = 1198517967443515262L;
      var16[var36] = this.β;
      int var37 = 5 >> 2;
      int var61 = 5 >> 2;
      long var62 = 1198995741391430977L;
      var16[var37] = this.Ȗ;
      boolean var63 = true;
      long var64 = 1198393355244683628L;
      var16[2] = this.Ґ;
      boolean var65 = true;
      long var66 = 1205729069476532336L;
      var16[3] = this.Կ;
      d<"í">(this, var16, 1198651672734456142L, var1);
   }

   private void Ä(String var1) {
      long var2 = a ^ 38297407607008L;
      long var10000 = -5043396369182406950L;
      String var4 = Module_A8CD24.i();
      String var7 = var1;
      Module_FC9C2F var8 = this;

      label34: {
         try {
            long var16 = -5036106211917008468L;
            var10 = var7.isBlank();
            if (var4 != null) {
               break label34;
            }

            if (var10) {
               return;
            }
         } catch (class_151 var6) {
            long var10001 = -5036608222691028876L;
            throw a(var6);
         }

         long var10002 = -5036389248559024901L;
         String var17 = "=";
         var10002 = -5043008307363121537L;
         var10 = var1.startsWith(var17);
      }

      label24: {
         try {
            if (var10) {
               var10000 = -5036342830128978827L;
               long var21 = -5035792021720117400L;
               var21 = -5036743973098540988L;
               class_634 var14 = Globals.mc.field_1724.field_3944;
               int var28 = 4 ^ 5;
               int var10004 = 4 ^ 5;
               long var10003 = -5043749577311457632L;
               String var23 = var7.substring(var28);
               long var29 = -5043053867135001461L;
               var14.method_45730(var23);
               var12 = var8;
               break label24;
            }
         } catch (class_151 var5) {
            long var18 = -5036608222691028876L;
            throw a(var5);
         }

         var10000 = -5036342830128978827L;
         long var19 = -5035792021720117400L;
         var19 = -5036743973098540988L;
         long var27 = -5036851905072749708L;
         Globals.mc.field_1724.field_3944.method_45729(var1);
         var12 = this;
      }

      long var24 = -5042109932979519808L;
      var24 = -5035071327333844547L;
      var12.ǳ.reset();
   }

   static {
      b();
      long var0 = a ^ 12063050274171L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[36];
      int var7 = 0;
      String var6 = "¯Î_·ïóy%<\u0002\u00ad¹¯ù\u0004\u001dmi\u0005Ñ??Ç\u001e(Ë\rz\u0013ÿó·\u0016I÷\u0016\u0082®];\u009d½#Ô4\"\u0019ðÿ`I¿VNöE\u0012'G2\b\u0098Ø\u0016Y0~YYá®:o\u008a©=]M±\u001b\u008dÄJêHN ;´Ù\u0080'%\u000f¾5\u0097\u0001\u0010Ðî \t\b\u0086¾\u0090\"\u0093¤<âËý0H0\u009f\u001b\u001bÛÅà,]9×\u0014ÜÜ¡\u0007¾Bà\u0017\u008e_T\u001a\u0099\u0080º¦C\u0083\b\u0081)`\u009e¼§vRUFQçÒo8Â S\u001cË\u008eå§_\u0002\u001eö\u008bX\u001dc\fTZåãÅ\u0016½*\u009b'\u0083\u0000.´8×\u00040án\u009c lÿêûò\u001eYbð\u0007>K\u0094J(\u0086æ\u0015\u0088F÷e¼PJQ\u0000\u0087^C\u008aÒd\u0086@¼\u0003¥þO?\tÿ(\u0010Ç¹\u0012G\u009d¡\u0080ÈÑópl÷Àv\b\u0018Î\u0092û#\u0016,\u0096\u0010ï12\u0014Â(×\u001bÜÜ¶å\u0001ªq`\u0010¤c·¾9\u0082»\u008e*rTõÂ>e-8ðüî\u001f½QEä_º\u0081oHÚ-\u0002©\u0010`\u0081o%§\f\u000fSó<º\u0097,\u0092?\u0018\u0096¸éuº7\u0004\u009bájy¾Êè\u0098ZþWpaÃ¨\u0010¥¼\u0085\u0081Wà¤k<¸Ø\u0096\u0010'yâ8\f37ÉØ¯ë\u0006îÿïÑ\u0014¢H-íüoä£NRú&Ì\u0096â\u0004V\u0099ªÑh\u009aUâ\u009b,«·Òo|\u008e*d»Øä.\u008a\u001ec£\u0097 ¥Ï>þ¯98KÔ\u009f¤*bh òe±@\u008b\u0014D£ÓU\u001fçÁ\u001a&Þþ\u0010À\u0001\u0092ø\u008eÕ)V]µCâ\u001fK\u0080JP<\u007f]òJ\tð¡\u0014\u0081Û¹*\u0098\u00994¿\u0098´5\u0085I\u0081ÔyF\"Ò\u0082*j\u0099µ¿iu\u0007íÇ]+ôð±\u0088Rã\u000b\u0088·ù\nù\u0085\u0092)\u009e9\u0085Fã¸K\u0002ÛG\u000f·»[\u009b¶ód½´\u0094wàX0m*¶\u00ad1|»}\u0000~\u001er¯Vq\u0087C¹Ãå¬êmUÄ£\u001c©r#ð®ù½´ËSÁe\u0007r}\u009bä\u0015M\u0011}\u0010ä\u0015EËt±!£qÞËëñ\u0016\u0004\t\u0010Ì\\\u0096?ÞÖÊÊÄ;NÅ<ë\u0092A\u0010dW×¢z¿8´\u0089>c\u0098úi!I\u0010\u0096%Ø\u009cuP+ºÄ®\u007fî\u0003*\u001d\u001f\u0080õô\u0000TÙé'ùwz\u0094)ò2e¶\u0081Ý\u009e\u0019\u0010\u0081 0\u0084ã©}Ã_\u0092Ù=j¸\u000f¢\u001e\u0012Ìj\u0000%Oc\u0015\u009e\u0018¶¼ãâ5\u008b\u0013¿ÖÛö÷$ýRÈG(q(bÜ%¦\u0084T§ªT\u0087Ù=Y[\u0006\u0016IH\u008aË\u009bð\u0093\u008fË·ß\u0011\u0084\u007fÐe\u0095\u0093kuÖÏÅ3èX}.\rÑa\u0016\u008cfA\u0087Ê\u00115n\f\u008bÄÍ\u0010H\u00ad&\u0080+mÑEÄF\r)\u0098êç\u0000 \u0012\u0088æ\u0085Ãw\u0001Øf\u0011\u0080\u0004ã.ìWó÷ß¬\u00adâ\u009e\u0089ö\u0099QU\u001b¯8ë(7¨+æµº\u009f\u0083lîÞ$õ÷®%\u0005\u0010yÚ\u0086ü¦ý\r¬\u007f!+1t Î÷\u0081¬k\u000f\u0088x\u0010zø®\u0099DÌ*a¨\f.0\u000fø\u0094P \u0096ßÔk\u00187\u0006\u0007ÛTï\u0091\"Ä²Vñ\u0089Æ\u0081\u008bÃÏt\u009cÝI\u009e\u009b\u001d$ç\u0018\u009eE?\u008d?\u0011¼'=ÙÔ-\u007fYõ¡Ó:\u001du\u001bß^SXø;\u0083ìwÐªa}@\u0093³Áù+´ØJHÇ®[\u000f1þ\rzÖßW\bÝ1j\u0016Õ\u00836\u0092·\nµ(H¥\u00140\u008b¿\u0099VÎõµÿÍ¦SÃ_$'Á©*'a¾i@\u0089è\f%[$)\u0083zM\n9«\u00ad=§q\u0017\u0018â\u0014G\u008c\u0081ö\u0013û\u0087:W\u0081\u0081\u009b\u008a\u001c\u001fNËMæÇ_g\u0080)\u00970\u0019ã\u009f\"\u0011fý`\u001d¹×{\u0014M«dA%\u0085:\\\u001aR§o\u0011óUNvµE\fÐ~A\u008eL\u0091i7\u008fuâZ\u0088\"%ÝÑ\u000b\u0001Þ.\u0010¦\u0012dµ\\Z8\u00adP\u000eº©ò\u0012¼ÞÈ\u0001vy*ÌZñÜÎúÈ·B\u0015\u0013\tô\f\u001fKmA\u009d\u0094e©jÏÖê¥o\u0000ªøø¿³\u0015tÚW_-ªþcfÀ\u009aâ\u0016º@\b\u0086\u001d2D\u00023md\u0092ÜµW2\u009efªÒ\u0084\"7\u0088²5\u009fa\bNõ cØó\u00167;\u0090îb\b4\u0094\u0002£ü¬X+BÃ%ù'¬\u0098±b@nþÆ\u0010\u0016\u0081XðôY\u008bBõ¥ËWÂà+gYÎøe¥¥ØÞ\u009f¹Vnv/±V\u001aé&´\u0088\\\u0082C>¥´2wÙK\tY\u0005ýVºI\u0011²¤mÊ1%cýö²ù\u0095¾¢\u0011D\u009f<¯ÍpâRu\u000b¢\u008b¨R8|Ísl©\u008b`X\u00073\u0095\u0014\u0088@u\u009bóÑ\u0091R\u009b\"ê\u0093Nå`\u0018s\u0090´±ºM¬j%qåæç\u009càëaÚÁ:\u0089\\\u0089\u0082\rÜ±RæhZ1\u008d\u009a\u0081\u00073Óf\u009d\u008f\u0011Bõî\u0089Q4\u000eïI\u009e*¼©/:½m!\u0086ÇÈd\u001f·\u001c·üÔ¹û¥_ª@TùÊïë¿\":\u0095Ìér\u001bß1^\u009a±\u0091ç\u0003IÃ¼M¯zä\u0093Ôò\u0080ã$\u0005öUZµ\u0011\u009eW\u000bHªb\b\u0002jË|ü*ã¤]~\u0095õâ\u00adxd{";
      int var8 = "¯Î_·ïóy%<\u0002\u00ad¹¯ù\u0004\u001dmi\u0005Ñ??Ç\u001e(Ë\rz\u0013ÿó·\u0016I÷\u0016\u0082®];\u009d½#Ô4\"\u0019ðÿ`I¿VNöE\u0012'G2\b\u0098Ø\u0016Y0~YYá®:o\u008a©=]M±\u001b\u008dÄJêHN ;´Ù\u0080'%\u000f¾5\u0097\u0001\u0010Ðî \t\b\u0086¾\u0090\"\u0093¤<âËý0H0\u009f\u001b\u001bÛÅà,]9×\u0014ÜÜ¡\u0007¾Bà\u0017\u008e_T\u001a\u0099\u0080º¦C\u0083\b\u0081)`\u009e¼§vRUFQçÒo8Â S\u001cË\u008eå§_\u0002\u001eö\u008bX\u001dc\fTZåãÅ\u0016½*\u009b'\u0083\u0000.´8×\u00040án\u009c lÿêûò\u001eYbð\u0007>K\u0094J(\u0086æ\u0015\u0088F÷e¼PJQ\u0000\u0087^C\u008aÒd\u0086@¼\u0003¥þO?\tÿ(\u0010Ç¹\u0012G\u009d¡\u0080ÈÑópl÷Àv\b\u0018Î\u0092û#\u0016,\u0096\u0010ï12\u0014Â(×\u001bÜÜ¶å\u0001ªq`\u0010¤c·¾9\u0082»\u008e*rTõÂ>e-8ðüî\u001f½QEä_º\u0081oHÚ-\u0002©\u0010`\u0081o%§\f\u000fSó<º\u0097,\u0092?\u0018\u0096¸éuº7\u0004\u009bájy¾Êè\u0098ZþWpaÃ¨\u0010¥¼\u0085\u0081Wà¤k<¸Ø\u0096\u0010'yâ8\f37ÉØ¯ë\u0006îÿïÑ\u0014¢H-íüoä£NRú&Ì\u0096â\u0004V\u0099ªÑh\u009aUâ\u009b,«·Òo|\u008e*d»Øä.\u008a\u001ec£\u0097 ¥Ï>þ¯98KÔ\u009f¤*bh òe±@\u008b\u0014D£ÓU\u001fçÁ\u001a&Þþ\u0010À\u0001\u0092ø\u008eÕ)V]µCâ\u001fK\u0080JP<\u007f]òJ\tð¡\u0014\u0081Û¹*\u0098\u00994¿\u0098´5\u0085I\u0081ÔyF\"Ò\u0082*j\u0099µ¿iu\u0007íÇ]+ôð±\u0088Rã\u000b\u0088·ù\nù\u0085\u0092)\u009e9\u0085Fã¸K\u0002ÛG\u000f·»[\u009b¶ód½´\u0094wàX0m*¶\u00ad1|»}\u0000~\u001er¯Vq\u0087C¹Ãå¬êmUÄ£\u001c©r#ð®ù½´ËSÁe\u0007r}\u009bä\u0015M\u0011}\u0010ä\u0015EËt±!£qÞËëñ\u0016\u0004\t\u0010Ì\\\u0096?ÞÖÊÊÄ;NÅ<ë\u0092A\u0010dW×¢z¿8´\u0089>c\u0098úi!I\u0010\u0096%Ø\u009cuP+ºÄ®\u007fî\u0003*\u001d\u001f\u0080õô\u0000TÙé'ùwz\u0094)ò2e¶\u0081Ý\u009e\u0019\u0010\u0081 0\u0084ã©}Ã_\u0092Ù=j¸\u000f¢\u001e\u0012Ìj\u0000%Oc\u0015\u009e\u0018¶¼ãâ5\u008b\u0013¿ÖÛö÷$ýRÈG(q(bÜ%¦\u0084T§ªT\u0087Ù=Y[\u0006\u0016IH\u008aË\u009bð\u0093\u008fË·ß\u0011\u0084\u007fÐe\u0095\u0093kuÖÏÅ3èX}.\rÑa\u0016\u008cfA\u0087Ê\u00115n\f\u008bÄÍ\u0010H\u00ad&\u0080+mÑEÄF\r)\u0098êç\u0000 \u0012\u0088æ\u0085Ãw\u0001Øf\u0011\u0080\u0004ã.ìWó÷ß¬\u00adâ\u009e\u0089ö\u0099QU\u001b¯8ë(7¨+æµº\u009f\u0083lîÞ$õ÷®%\u0005\u0010yÚ\u0086ü¦ý\r¬\u007f!+1t Î÷\u0081¬k\u000f\u0088x\u0010zø®\u0099DÌ*a¨\f.0\u000fø\u0094P \u0096ßÔk\u00187\u0006\u0007ÛTï\u0091\"Ä²Vñ\u0089Æ\u0081\u008bÃÏt\u009cÝI\u009e\u009b\u001d$ç\u0018\u009eE?\u008d?\u0011¼'=ÙÔ-\u007fYõ¡Ó:\u001du\u001bß^SXø;\u0083ìwÐªa}@\u0093³Áù+´ØJHÇ®[\u000f1þ\rzÖßW\bÝ1j\u0016Õ\u00836\u0092·\nµ(H¥\u00140\u008b¿\u0099VÎõµÿÍ¦SÃ_$'Á©*'a¾i@\u0089è\f%[$)\u0083zM\n9«\u00ad=§q\u0017\u0018â\u0014G\u008c\u0081ö\u0013û\u0087:W\u0081\u0081\u009b\u008a\u001c\u001fNËMæÇ_g\u0080)\u00970\u0019ã\u009f\"\u0011fý`\u001d¹×{\u0014M«dA%\u0085:\\\u001aR§o\u0011óUNvµE\fÐ~A\u008eL\u0091i7\u008fuâZ\u0088\"%ÝÑ\u000b\u0001Þ.\u0010¦\u0012dµ\\Z8\u00adP\u000eº©ò\u0012¼ÞÈ\u0001vy*ÌZñÜÎúÈ·B\u0015\u0013\tô\f\u001fKmA\u009d\u0094e©jÏÖê¥o\u0000ªøø¿³\u0015tÚW_-ªþcfÀ\u009aâ\u0016º@\b\u0086\u001d2D\u00023md\u0092ÜµW2\u009efªÒ\u0084\"7\u0088²5\u009fa\bNõ cØó\u00167;\u0090îb\b4\u0094\u0002£ü¬X+BÃ%ù'¬\u0098±b@nþÆ\u0010\u0016\u0081XðôY\u008bBõ¥ËWÂà+gYÎøe¥¥ØÞ\u009f¹Vnv/±V\u001aé&´\u0088\\\u0082C>¥´2wÙK\tY\u0005ýVºI\u0011²¤mÊ1%cýö²ù\u0095¾¢\u0011D\u009f<¯ÍpâRu\u000b¢\u008b¨R8|Ísl©\u008b`X\u00073\u0095\u0014\u0088@u\u009bóÑ\u0091R\u009b\"ê\u0093Nå`\u0018s\u0090´±ºM¬j%qåæç\u009càëaÚÁ:\u0089\\\u0089\u0082\rÜ±RæhZ1\u008d\u009a\u0081\u00073Óf\u009d\u008f\u0011Bõî\u0089Q4\u000eïI\u009e*¼©/:½m!\u0086ÇÈd\u001f·\u001c·üÔ¹û¥_ª@TùÊïë¿\":\u0095Ìér\u001bß1^\u009a±\u0091ç\u0003IÃ¼M¯zä\u0093Ôò\u0080ã$\u0005öUZµ\u0011\u009eW\u000bHªb\b\u0002jË|ü*ã¤]~\u0095õâ\u00adxd{"
         .length();
      char var5 = 24;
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
                     c = new String[36];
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

                  var6 = "Ç*\\\u001c³\u008càAæ¹h\u001evÒã£\u0018Æ\u0007\u0017Aª'Â'Ê\u001düûÔ\u0097_ÔÈÑ\u0084\u000f\u0014\u0088S_";
                  var8 = "Ç*\\\u001c³\u008càAæ¹h\u001evÒã£\u0018Æ\u0007\u0017Aª'Â'Ê\u001düûÔ\u0097_ÔÈÑ\u0084\u000f\u0014\u0088S_".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7639;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_FC9C2F", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_FC9C2F" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 38;
               case 1 -> 22;
               case 2 -> 46;
               case 3 -> 29;
               case 4 -> 14;
               case 5 -> 54;
               case 6 -> 16;
               case 7 -> 5;
               case 8 -> 27;
               case 9 -> 3;
               case 10 -> 0;
               case 11 -> 13;
               case 12 -> 39;
               case 13 -> 31;
               case 14 -> 44;
               case 15 -> 51;
               case 16 -> 17;
               case 17 -> 48;
               case 18 -> 12;
               case 19 -> 47;
               case 20 -> 8;
               case 21 -> 41;
               case 22 -> 4;
               case 23 -> 61;
               case 24 -> 55;
               case 25 -> 10;
               case 26 -> 56;
               case 27 -> 59;
               case 28 -> 33;
               case 29 -> 2;
               case 30 -> 25;
               case 31 -> 32;
               case 32 -> 15;
               case 33 -> 28;
               case 34 -> 53;
               case 35 -> 63;
               case 36 -> 1;
               case 37 -> 57;
               case 38 -> 60;
               case 39 -> 24;
               case 40 -> 34;
               case 41 -> 30;
               case 42 -> 19;
               case 43 -> 49;
               case 44 -> 18;
               case 45 -> 20;
               case 46 -> 7;
               case 47 -> 26;
               case 48 -> 35;
               case 49 -> 43;
               case 50 -> 40;
               case 51 -> 23;
               case 52 -> 6;
               case 53 -> 9;
               case 54 -> 58;
               case 55 -> 21;
               case 56 -> 62;
               case 57 -> 36;
               case 58 -> 50;
               case 59 -> 52;
               case 60 -> 45;
               case 61 -> 42;
               case 62 -> 11;
               default -> 37;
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
      f[0] = "\u001b&<AN\u0018\u001b&+\u001dB\u0017\u0001m+\u0003B\u0002\u0006\u001c{^\u0013";
      f[1] = "\u000e\u0016Dh\f[\u000e\u0016S4\u0000T\u0014]S*\u0000A\u0013,\u0007rW";
      f[2] = "(b\u007fC#d4x}\u001f9p${6\u000e=x\"~lC8|7|6Ʉ";
      f[3] = "@es$\r Kjbkp8Xmk\"";
      f[4] = "\u0001\u001c\r\u0010\u0018 \u001d\u0006\u000fL\u00024\r\u0005D]\u0006<\u000b\u0000\u001e\u0010\u00038\u001e\u0002Dx";
      f[5] = "q]o\u0019VMmGmELY}D&TKJ{\u0001}CMTm\u0001\\^I]l";
      f[6] = "1~\u0019\u0002e*1~\u000e^i%+5\u000e@i0,D[\u001f<";
      f[7] = void.class;
      g[7] = "java/lang/Void";
      f[8] = "$\u0014?j[\u0019$\u0014(6W\u0016>_((W\u00039.zq\u0007";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = "OR9@ahSH;\u001c{|CKp\r|oE\u000e=\u0001~pAN:@veCE.\u001azrNSp-|pMA0\nVeCE.\u001azrN";
      f[11] = "\u0001]%dA-\u001dG'8[9\rDl)_1\u000bA6dR(\u0007\u0001\u0005&\\:\u000fC1";
      f[12] = int.class;
      g[12] = "java/lang/Integer";
      f[13] = "\u0011`\u0000$KL\rz\u0002xQX\u001dyIiVK\u001b<\u0014oMM\u0017|\u0000${V\u0011~\u0002kWj\u001bf\u0013cW^";
      f[14] = "K\u000e\u0012G5MW\u0014\u0010\u001b/YG\u0017[\n+QA\u0012\u0001G&HMR\u0000\u001d.TWR\u001a\u000b-]G\b\u0006G\u0017TE\u0005\u0010\u001b\n]W\u000f\u0014\u000e\"";
      f[15] = ".F\u001d!\"..F\n}.!4\r\nc.43|^;|~";
      f[16] = "f\\\"\u0006LFf\\5Z@I|\u00175D@\\{fd\u001d\u0017\u001e";
      f[17] = "HAHd\u0010\u0010T[J8\n\u0004DX\u0001)\r\u0017B\u001d\\/\u0016\u0011N]Hd1\u0000SGF$\u0005";
      f[18] = "c\u001a'jW\u000fh\u00156%6\u0001c\u001e2\u007f";
      f[19] = "\u0014aM41E\b{Oh+Q\u0018x\u0004y,B\u001e=Y\u007f7D\u0012}M4\rE\u0016qOh\u0010U\u000fgCt$";
      f[20] = "e:d\t\u0000Jy fU\u001a^i#-D\u001dMofpB\u0006Kc&d\t!Kx!m@!Z~<jI\u0015";
      f[21] = "\u000f\u0012\\;#H\u0013\b^g9\\\u0003\u000b\u0015v=T\u0005\u000eO;0M\tNHl\"I\u0005\r\u0015\\\u0003X\f\u0001O|>S-\u0001Ut6X\u0012";
      f[22] = "N2^TdAR(\\\b~UB+\u0017\u0019z]D.MTwDHn\\\fsZU3\u0017\u0014s@V/K\u00118qW%W\u000eFUB+\\\u000e";
      f[23] = "V:]q-SV:J-!\\LqJ3!IK\u0000\u001bjy\f";
      f[24] = double.class;
      g[24] = "java/lang/Double";
      f[25] = "lz!0W lz6l[/v16r[:q@b&\b~";
      f[26] = ",\u001dKub\"'\u0012Z:\u000e!)\u0010Xu\"";
      f[27] = "rn<-\u0010Fya-b}By}\u0019)O_}a))";
      f[28] = "S;T{k*O!V'q>_\"\u001d6u6Y'G{x/UgF!p3Ogp=x+i=Z9j";
      f[29] = "Tn}Q\u0002\u001cTnj\r\u000e\u0013N%j\u0013\u000e\u0006IT>K\\M";
      f[30] = "2\u001eRr7p.\u0004P.-d>\u0007\u001b?)l8\u0002Ar$u4Bg)6m8\u001e}=&n\u001c<|";
      f[31] = "\b%?>{m\u0014?=bay\u0004<vsfj\u0002y6\u007f}q\u0001>;q}q\b9vdph\u0002y\u0016\u007f}q\u0001>;q}q\b9";
      f[32] = "h\td@\u0018qc\u0006u\u000fpqm\tf";
      f[33] = float.class;
      g[33] = "java/lang/Float";
      f[34] = "L\u001e\u0014\bWnP\u0004\u0016TMz@\u0007]EIrF\u0002\u0007\bDkJB\u0015CDoV\u001e\u0016\bHtG\u0019\u001fC\u000bVL\b\u0006J@XB\u0018\u0016AJiZ";
      f[35] = "u!8aH \\\u0018${J|F\f4x\u0001mA\u001f2=\\kZ\u0019>}H }\b#gF`IV";
      f[36] = "\u001fOXw\u001a#\u0003UZ+\u00007\u0013V\u0011:\u0004?\u0015SKw\t&\u0019\u0013Y<\t\"\u0005OZw\u00059\u0014HS<F\u001b\u001fYJ5\r";
      f[37] = "E\u007f8~iJlF$dk\u0016vR4g \u0007qA2\"}\u0001jG>biJMV#xg\ny\b";
      f[38] = "FT\u007fK\u0017s^\u001a&QpfB\u0018G]\u0016eB\u001e\u001c\n\n7M\u000bbT\u001c3Wd";
      f[39] = "\t\u0012pr3d\u0004\u001dt}Pu\u000e\u0017F0:G\u000f\u0007a,6s\u0019{e15uSC 0j bF$t-q\u0010A%u(\u001c";
      f[40] = "$\u0001\u0002A:a/\u001bT9!r3\u0006\u000fU\u0013&rXY9z/>\u000b\u0007A=~=\u0005h";
      f[41] = ")i\"kV7$f&d5 /|\u0011=Q2/\u0000$(G!y16-UvB";
      f[42] = "S+\u0007\u0004&*\fzZ\u0011WԠh}\u0000T8n\u0003u\u0019\\'";
      f[43] = "\u00021\b-\u001f\u001c]`U8nǚ90\u000f-\tBYp\u001f=\u000e";
      f[44] = "dk!K\"\u007f;:|^Să_=8M..d6x\u001db";
      f[45] = "p$u.ii/u(;\u0018ƳK/\u007f*si5aq.b";
      f[46] = "AuG\u0017m\u0015\u001e$\u001a\u0002\u001cԒz#^\u0011aDA(\u001eA-";
      f[47] = "GZ\u001a\u0016SLXV@\u0007/_DF$\u0002DSDF|\u0004DMR[AVIZX:";
      f[48] = "_2Fc5R\u001f\"VdVJ\r)Ti:2\u0004;_imN\u000ek\u0017aV\fT#Bk.K\u0005 L\u0004";
      f[49] = "{g\u000f\u0006Uyyz\u000b\u0003/s}f\u0002\u0012F\u007fDh\u0002\u0002B\u0019$1\u0017\u0012@ac`\u0014\u001c/";
      f[50] = "ic</A04%$(?7wc,1q+q|$5C-mvMsEriv3-Svs\u0019w3\u0001.dg)%\u00054\u000b";
      f[51] = "\u0011\u0017.Q)T\tYwKNA\u0015[\bG5U\u0011H *tTFE\"T*BB_M";
      f[52] = ",C:\u0019|hrU>\u0003\u0013mkS\u007f\u0007iwpV\u0004Kcg/\u0007z\u0011m+{9>\u0001-tyG`\u0017)n\u0016";
      f[53] = "is~\u0010{M{,8M\u0001Xmp8 8\n2.@\u001d1\u0003d\u007f=\ro\u000fa\u0015";
      f[54] = "e{\n2\u001d^=oX3wdCW;I\u0011Jne\r8I^<d";
      f[55] = "/~0Z(\u001dp/mOYì\u0014~-\r;Oj ;\t! )}nN4R.|oKY";
      f[56] = "YgI\u0014c\u001f[zM\u0011\u0019\u0001Qe]\u0000^\u00118?\u0010\u001ct\u0010@xA\u001fz\u007fYgI\u0014c\u001f[zM\u0011\u0019";
      f[57] = "=|J\u0006\u0013>8g\u001dSy'\u0004 Y\t\u001b)z~O\r\u0001F";
      f[58] = "\u0013NI\u0015t7MXM\u000f\u001b5Np\u0010\bv3b]\f\u001a\u001bsS\n\u0015\u0018e-E\u000e\u000fw";
      f[59] = ";:;\u0019|\u0000dkf\f\rÝ\u000011\u001df\u0000~\u007f?\u0019w";
      f[60] = "\u0005Xr,d\u0012\rAz3\u001d\u0018\u000fS1.x\u0014\u000fD\"'\u001d\u0019\u0000H&xa\u0013P\u0000.Cq\u0019PW2(y\u0000XHK";
      f[61] = "x\u001b\u0003;s<?\u0007S`\u001d\")\u0006Zeq\u0010xG\u00059%G~\u0000\u0004`r9 \u0016\u0000z\u001dz}CGoo}|BB\u0002";
      f[62] = "Vq\u001eUa\u0017\bg\u001aO\u000e\u0012\u0010bZKu6\rw@74\u0013RiOIj\u0005Vs \t>\u0018\u0001dXNo\u001b\u000f\u000b";
      f[63] = "edCI} 9i\u0006\u0006\u0010'd3\u0010\bN d)\u0014tv)?+\u0001Et%\u007f&y";
      f[64] = "G\\N%\f\u0002\u0019JJ?c\u001d\u0006l\u0014.\u0005\u001f}\u0018@6\u000e\u0013\u0005_\u00115\u0000|";
      f[65] = "\u0010[r\u0004\u0015\u0014\u0000\u0005~\u0001\u007f\u0006\u0017\u0017\u0019\u0016\u0005\b\u001c\u0004BP\u0005W\u0018\u0004<\u000e\u0013S\u0002k";
      f[66] = "DJ\u001fJh~\u001b\u001bB_\u0019ӛ\u007fA\u0015Nr~\u0001\u000f\u001bJc";
      f[67] = "#\u001d]\u001d\u0015\u0019|L\u0000\bdΞ\u0018\u0016W\u0019\u000f\u0019fXY\u001d\u001e";
      f[68] = "V\u0013)\u0013te\u0005\t#\bIbX\u0012a;v7\u0004ws\\ygU\nc\u0002ub?";
      f[69] = "\u0013,FR7M\u00186\u0010*'R\u0015/@}p\fBw,\u0013u\u0002\n*@O*^D";
      f[70] = "C'q\u001at3\u001fx-T\u0015:\u0017g \u000fy\bG'\u007fW\u00155J+.\u0002h%\u0014'+h";
      f[71] = "[4PJlo\u0005\"TP\u0003|\u00183\u0007LxP\u000e(\tRnZ\b5\u0003(9k_,\u0001Vg}[6n\u00163`\f!\u0016Qbc\u0002N";
      f[72] = "lR\r9B,:\f\u00018x=y W0\u001d-\u0002WKc\u001a3|\t]g\u0000\\<]@0\u0017${\fC>x";
      f[73] = "N3,u&\u0005\\3$sBSI2lX{\u0000\u001fh\u0014er\b@=iu,\u0004EW";
      f[74] = "~\u001c\u000erU\u0004!MSg$ȧE\u0017\u0004vO\u0004;Y\nr^";
      f[75] = "\u0016N\t\u00010!I\u001fT\u0014Aӧ-E\u0003\u0005*!S\u000b\r\u0001;";
      f[76] = "sJb\u001c\u001a<-\\f\u0006u8$H8\u0017\u001e/IRc\u001dI!2W:\u001d\bB+\u000f?B\u00169.V?\u0003ux3\u000e>\u0011\u000b&%\n$~";
      f[77] = "\u0013\u00117\u001d>\n\u0016\u0014r\u001f\u000f\u0001\u0006\u001a-\u0004s\u0016\u0011.!\u0003s\u001a\r\u001a7\u007fw\u0007\u000e\u001c}G2\u0006QILB6B\u0016\u0018>E7C\u0013u";
      f[78] = "vySd*E)(\u000eq[ױMrY`0E3<Wd!";
      f[79] = "lUXy7n,EH~Tt:N\\bT3n\fLs&4o\rI\u001e";
      f[80] = "\fgd\u000e;>\u0014)=\u0014\\<\f-|\u0018\\~\u001fie\u001a\" \tm\u007fubt\u0014:h\r%%\u00174\u0007\u001cl'\u001e0}\u0004\"~\u0004W";
      f[81] = "mR\u0001B\u0012\u001e2\u0003\\WcSV\u0004\u0018D\u001eOm\u000fX\u0014R";
      f[82] = "\u00027k\u0011\u001f?^:.^r(\u000ec,A58ga1\u0013\r.Vc=S\u0000V\u00027k\u0011\u001f?^:.^r";
      f[83] = "peW0o6/4\n%\u001eыK3N6cgp8\u000ef/";
      f[84] = "!\\\u0010\nfs4\u0013E\u001d\u0005m(\u001e \u001aak9\u0003\u001d\u0011@k#\u000b\u0015\u001a\u007f\u0002+]F\u0013?r}\u0003J\u0012\u0005";
      f[85] = "~m\r\u0013>\u0018u-]_RX\u007fo$\u00077NLr\u0019\u000f8G\u007f\u0013\\^#N}k\u001b\u000f @\u0012\u007f\u001c\u0001/O)t\\Qc#";
      f[86] = "*oWrW\u0004ms\u0007)9\u001a{r\u000e,U(*3Qq\b\u007f,tP)V\u0001rbT39B/7\u0013&KE.6\u0016K";
      f[87] = "IO}v\u0003z\u0015\u0010!8bx\u0011\u001e(h5-AOp\u0004^wIJ\"\u007f\u0019k\u0019\u0011";
      f[88] = "YB3,\u0011Q\u0006\u0013n9`ȗb\u0014**\u001d\u0000Y\u001fjzQ";
      f[89] = "\u0017Q\t8\\|H\u0000T--(,V\u0017/D\u007f\u001c\u0019\b7LA\u0011\u0012\u00108\u0013q^\r\b0-";
      f[90] = "^8*fzu\u0000..|\u0015`\u0003$hmtm\u001fBv;v7\u00079sbvvd|$uxd\u001c;uvv\u000b";
      f[91] = "ZY^\u0011;\u001a]OP\u0011UK>\u0005D\u00147\b@[R\u0010-g\u0004E\u0000H:\u0019ZS\u0004RU";
      f[92] = "a\u000ba*\u001c,4\u001e:!v|_@#t\u0014?!\u001e5p\u000ePe\u0000g(\u0019.;\u0016c2v";
      f[93] = "\u00168+\u0012\u001a^Mc'E#\u0005M\u0002,\u001cI\u0018X|'\u0006\u001f";
      f[94] = "$\u0015\u00164.IrK\u001a5\u0014X1dP1y_&*\u0010**[%TN<.AJ\u0014\u001a!yV2SK\"w9";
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
               var12 = D(1303307262578053L, 0L);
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
               var23 = D(1303307262578053L, 0L);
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
               var23 = D(1303307262578053L, 0L);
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
         if (var8 != 'e' && var8 != 'w' && var8 != 226 && var8 != 'Y') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 249) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_FC9C2F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
