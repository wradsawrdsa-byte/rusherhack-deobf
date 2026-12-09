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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_332;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_AEAE70 extends ToggleableModule {
   private final NumberSetting<Integer> џ;
   private final Set<class_1657> ʈ;
   private final BooleanSetting Ղ;
   private final ColorSetting Ň;
   private final BooleanSetting f;
   private final BooleanSetting գ;
   private final BooleanSetting Т;
   private final BooleanSetting ԛ;
   private final BooleanSetting ȅ;
   private final BooleanSetting Ȁ;
   private static final long a = C_D10D50.a(4358019391556944096L, 1474352211392027725L, MethodHandles.lookup().lookupClass()).a(113394465778164L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[111];
   private static final String[] l = new String[111];

   @Subscribe
   public void ª(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AEAE70.a J
      // 003: ldc2_w 5323896301418
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -509172910610267452
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 014: aload 5
      // 016: ldc2_w -511537118590424928
      // 019: lload 2
      // 01a: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_AEAE70.lambda$onUpdate$0 (Lnet/minecraft/class_1657;)Z, (Lnet/minecraft/class_1657;)Z ]
      // 024: ldc2_w -510847802600964984
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: checkcast java/util/function/Predicate
      // 02d: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 032: pop
      // 033: astore 4
      // 035: aload 5
      // 037: ldc2_w -511035863064123093
      // 03a: lload 2
      // 03b: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w -508121696527415414
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 049: checkcast java/lang/Boolean
      // 04c: ldc2_w -508798703201226722
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 055: aload 4
      // 057: ifnonnull 094
      // 05a: ifeq 41c
      // 05d: goto 06a
      // 060: ldc2_w -508018029364118613
      // 063: lload 2
      // 064: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 5
      // 06c: ldc2_w -511847416984809731
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 075: ldc2_w -509705080364804001
      // 078: lload 2
      // 079: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w -510688884825689087
      // 081: lload 2
      // 082: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: goto 094
      // 08a: ldc2_w -508018029364118613
      // 08d: lload 2
      // 08e: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 4
      // 096: ifnonnull 246
      // 099: ifeq 229
      // 09c: goto 0a9
      // 09f: ldc2_w -508018029364118613
      // 0a2: lload 2
      // 0a3: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 5
      // 0ab: ldc2_w -511537118590424928
      // 0ae: lload 2
      // 0af: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc2_w -511847416984809731
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bd: ldc2_w -509705080364804001
      // 0c0: lload 2
      // 0c1: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w -510125539620917596
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0d1: aload 4
      // 0d3: ifnonnull 246
      // 0d6: goto 0e3
      // 0d9: ldc2_w -508018029364118613
      // 0dc: lload 2
      // 0dd: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifne 229
      // 0e6: goto 0f3
      // 0e9: ldc2_w -508018029364118613
      // 0ec: lload 2
      // 0ed: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 5
      // 0f5: ldc2_w -509549817729971808
      // 0f8: lload 2
      // 0f9: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w -508121696527415414
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 107: checkcast java/lang/Boolean
      // 10a: ldc2_w -508798703201226722
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 113: aload 4
      // 115: ifnonnull 174
      // 118: goto 125
      // 11b: ldc2_w -508018029364118613
      // 11e: lload 2
      // 11f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: ifeq 200
      // 128: goto 135
      // 12b: ldc2_w -508018029364118613
      // 12e: lload 2
      // 12f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 5
      // 137: aload 4
      // 139: ifnonnull 1c4
      // 13c: goto 149
      // 13f: ldc2_w -508018029364118613
      // 142: lload 2
      // 143: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: ldc2_w -509324029501353854
      // 14c: lload 2
      // 14d: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w -508121696527415414
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15b: checkcast java/lang/Boolean
      // 15e: ldc2_w -508798703201226722
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 167: goto 174
      // 16a: ldc2_w -508018029364118613
      // 16d: lload 2
      // 16e: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: ifeq 1c7
      // 177: ldc2_w -511973221396642551
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 180: sipush 2482
      // 183: ldc2_w 8921726437643006163
      // 186: lload 2
      // 187: lxor
      // 188: pop2
      // 189: pop
      // 18a: ldc "<enc:445eed0b>"
      // 18c: ldc2_w -507877479676596301
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast java/lang/String
      // 195: invokestatic org/rusherhack/client/impl/render/ę.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 198: aload 5
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: ldc2_w -511035863064123093
      // 19f: lload 2
      // 1a0: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: invokevirtual java/lang/Object.hashCode ()I
      // 1a8: ldc2_w -511652379309956423
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast java/lang/String
      // 1b1: checkcast org/rusherhack/core/notification/NotificationType
      // 1b4: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 1b7: goto 1c4
      // 1ba: ldc2_w -508018029364118613
      // 1bd: lload 2
      // 1be: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: goto 202
      // 1c7: ldc2_w -511847416984809731
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d0: ldc2_w -509705080364804001
      // 1d3: lload 2
      // 1d4: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w -511173267887543009
      // 1dc: lload 2
      // 1dd: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: sipush 30249
      // 1e5: ldc2_w 674043227031424835
      // 1e8: lload 2
      // 1e9: lxor
      // 1ea: pop2
      // 1eb: pop
      // 1ec: ldc "My armor durability is low!"
      // 1ee: ldc2_w -511469460363280222
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast java/lang/String
      // 1f7: ldc2_w -511426677035247720
      // 1fa: lload 2
      // 1fb: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 5
      // 202: ldc2_w -511537118590424928
      // 205: lload 2
      // 206: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w -511847416984809731
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 214: ldc2_w -509705080364804001
      // 217: lload 2
      // 218: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w -510998176315490215
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 228: pop
      // 229: aload 5
      // 22b: ldc2_w -511847416984809731
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 234: ldc2_w -509705080364804001
      // 237: lload 2
      // 238: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w -510688884825689087
      // 240: lload 2
      // 241: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: aload 4
      // 248: ifnonnull 290
      // 24b: ifne 41c
      // 24e: goto 25b
      // 251: ldc2_w -508018029364118613
      // 254: lload 2
      // 255: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: athrow
      // 25b: aload 5
      // 25d: ldc2_w -511537118590424928
      // 260: lload 2
      // 261: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w -511847416984809731
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26f: ldc2_w -509705080364804001
      // 272: lload 2
      // 273: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ldc2_w -510125539620917596
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 283: goto 290
      // 286: ldc2_w -508018029364118613
      // 289: lload 2
      // 28a: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: aload 4
      // 292: ifnonnull 2d2
      // 295: ifeq 41c
      // 298: goto 2a5
      // 29b: ldc2_w -508018029364118613
      // 29e: lload 2
      // 29f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: athrow
      // 2a5: aload 5
      // 2a7: ldc2_w -509549817729971808
      // 2aa: lload 2
      // 2ab: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ldc2_w -508121696527415414
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b9: checkcast java/lang/Boolean
      // 2bc: ldc2_w -508798703201226722
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2c5: goto 2d2
      // 2c8: ldc2_w -508018029364118613
      // 2cb: lload 2
      // 2cc: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: aload 4
      // 2d4: ifnonnull 314
      // 2d7: ifeq 3f3
      // 2da: goto 2e7
      // 2dd: ldc2_w -508018029364118613
      // 2e0: lload 2
      // 2e1: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: aload 5
      // 2e9: ldc2_w -508136565226078964
      // 2ec: lload 2
      // 2ed: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc2_w -508121696527415414
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2fb: checkcast java/lang/Boolean
      // 2fe: ldc2_w -508798703201226722
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 307: goto 314
      // 30a: ldc2_w -508018029364118613
      // 30d: lload 2
      // 30e: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: athrow
      // 314: aload 4
      // 316: ifnonnull 368
      // 319: ifeq 3f3
      // 31c: goto 329
      // 31f: ldc2_w -508018029364118613
      // 322: lload 2
      // 323: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: athrow
      // 329: aload 5
      // 32b: aload 4
      // 32d: ifnonnull 3b8
      // 330: goto 33d
      // 333: ldc2_w -508018029364118613
      // 336: lload 2
      // 337: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: athrow
      // 33d: ldc2_w -509324029501353854
      // 340: lload 2
      // 341: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: ldc2_w -508121696527415414
      // 349: lload 2
      // 34a: pop2
      // 34b: pop2
      // 34c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 34f: checkcast java/lang/Boolean
      // 352: ldc2_w -508798703201226722
      // 355: lload 2
      // 356: pop2
      // 357: pop2
      // 358: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 35b: goto 368
      // 35e: ldc2_w -508018029364118613
      // 361: lload 2
      // 362: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: athrow
      // 368: ifeq 3bb
      // 36b: ldc2_w -510424107619265166
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 374: sipush 14052
      // 377: ldc2_w 4797861852550270879
      // 37a: lload 2
      // 37b: lxor
      // 37c: pop2
      // 37d: pop
      // 37e: ldc "<enc:2a201aa9>"
      // 380: ldc2_w -507877479676596301
      // 383: lload 2
      // 384: pop2
      // 385: pop2
      // 386: checkcast java/lang/String
      // 389: invokestatic org/rusherhack/client/impl/render/ę.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 38c: aload 5
      // 38e: dup_x2
      // 38f: dup_x2
      // 390: ldc2_w -511035863064123093
      // 393: lload 2
      // 394: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: invokevirtual java/lang/Object.hashCode ()I
      // 39c: ldc2_w -511652379309956423
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: checkcast java/lang/String
      // 3a5: checkcast org/rusherhack/core/notification/NotificationType
      // 3a8: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 3ab: goto 3b8
      // 3ae: ldc2_w -508018029364118613
      // 3b1: lload 2
      // 3b2: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: athrow
      // 3b8: goto 3f5
      // 3bb: ldc2_w -511847416984809731
      // 3be: lload 2
      // 3bf: pop2
      // 3c0: pop2
      // 3c1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3c4: ldc2_w -509705080364804001
      // 3c7: lload 2
      // 3c8: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: ldc2_w -511173267887543009
      // 3d0: lload 2
      // 3d1: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: bipush 83
      // 3d8: ldc2_w 7818307661750417717
      // 3db: lload 2
      // 3dc: lxor
      // 3dd: pop2
      // 3de: pop
      // 3df: ldc "My armor durability is no longer low!"
      // 3e1: ldc2_w -511469460363280222
      // 3e4: lload 2
      // 3e5: pop2
      // 3e6: pop2
      // 3e7: checkcast java/lang/String
      // 3ea: ldc2_w -511426677035247720
      // 3ed: lload 2
      // 3ee: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: aload 5
      // 3f5: ldc2_w -511537118590424928
      // 3f8: lload 2
      // 3f9: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: ldc2_w -511847416984809731
      // 401: lload 2
      // 402: pop2
      // 403: pop2
      // 404: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 407: ldc2_w -509705080364804001
      // 40a: lload 2
      // 40b: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: ldc2_w -511888662950314149
      // 413: lload 2
      // 414: pop2
      // 415: pop2
      // 416: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 41b: pop
      // 41c: ldc2_w -509667483089448076
      // 41f: lload 2
      // 420: pop2
      // 421: pop2
      // 422: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 425: ldc2_w -508891865665868054
      // 428: lload 2
      // 429: pop2
      // 42a: pop2
      // 42b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 430: astore 1
      // 431: aload 1
      // 432: ldc2_w -510592642472529575
      // 435: lload 2
      // 436: pop2
      // 437: pop2
      // 438: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 43d: ifeq 98d
      // 440: aload 1
      // 441: ldc2_w -509758938415523485
      // 444: lload 2
      // 445: pop2
      // 446: pop2
      // 447: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 44c: checkcast net/minecraft/class_1297
      // 44f: dup
      // 450: astore 0
      // 451: aload 4
      // 453: ifnonnull 46a
      // 456: instanceof net/minecraft/class_1657
      // 459: ifeq 431
      // 45c: goto 469
      // 45f: ldc2_w -508018029364118613
      // 462: lload 2
      // 463: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: athrow
      // 469: aload 0
      // 46a: checkcast net/minecraft/class_1657
      // 46d: dup
      // 46e: astore 0
      // 46f: ldc2_w -511847416984809731
      // 472: lload 2
      // 473: pop2
      // 474: pop2
      // 475: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 478: ldc2_w -509705080364804001
      // 47b: lload 2
      // 47c: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: ldc2_w -510010264232301251
      // 484: lload 2
      // 485: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: aload 4
      // 48c: ifnonnull 4b9
      // 48f: ifeq 4ad
      // 492: goto 49f
      // 495: ldc2_w -508018029364118613
      // 498: lload 2
      // 499: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: athrow
      // 49f: aload 1
      // 4a0: goto 432
      // 4a3: ldc2_w -508018029364118613
      // 4a6: lload 2
      // 4a7: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ac: athrow
      // 4ad: aload 5
      // 4af: aload 0
      // 4b0: ldc2_w -510688884825689087
      // 4b3: lload 2
      // 4b4: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: aload 4
      // 4bb: ifnonnull 787
      // 4be: ifeq 77b
      // 4c1: goto 4ce
      // 4c4: ldc2_w -508018029364118613
      // 4c7: lload 2
      // 4c8: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cd: athrow
      // 4ce: aload 5
      // 4d0: ldc2_w -511537118590424928
      // 4d3: lload 2
      // 4d4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: aload 0
      // 4da: ldc2_w -510125539620917596
      // 4dd: lload 2
      // 4de: pop2
      // 4df: pop2
      // 4e0: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 4e5: aload 4
      // 4e7: ifnonnull 787
      // 4ea: goto 4f7
      // 4ed: ldc2_w -508018029364118613
      // 4f0: lload 2
      // 4f1: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: athrow
      // 4f7: ifne 77b
      // 4fa: goto 507
      // 4fd: ldc2_w -508018029364118613
      // 500: lload 2
      // 501: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: athrow
      // 507: aload 5
      // 509: ldc2_w -510747149626647877
      // 50c: lload 2
      // 50d: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 512: ldc2_w -508121696527415414
      // 515: lload 2
      // 516: pop2
      // 517: pop2
      // 518: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 51b: checkcast java/lang/Boolean
      // 51e: ldc2_w -508798703201226722
      // 521: lload 2
      // 522: pop2
      // 523: pop2
      // 524: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 527: aload 4
      // 529: ifnonnull 61d
      // 52c: goto 539
      // 52f: ldc2_w -508018029364118613
      // 532: lload 2
      // 533: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 538: athrow
      // 539: ifeq 5fd
      // 53c: goto 549
      // 53f: ldc2_w -508018029364118613
      // 542: lload 2
      // 543: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: athrow
      // 549: ldc2_w -510891141279519396
      // 54c: lload 2
      // 54d: pop2
      // 54e: pop2
      // 54f: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 552: aload 0
      // 553: ldc2_w -510502365354752382
      // 556: lload 2
      // 557: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55c: ldc2_w -509423035873392893
      // 55f: lload 2
      // 560: pop2
      // 561: pop2
      // 562: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 567: ldc2_w -511775364442748595
      // 56a: lload 2
      // 56b: pop2
      // 56c: pop2
      // 56d: checkcast java/lang/String
      // 570: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 575: aload 4
      // 577: ifnonnull 61d
      // 57a: goto 587
      // 57d: ldc2_w -508018029364118613
      // 580: lload 2
      // 581: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 586: athrow
      // 587: ifeq 5fd
      // 58a: goto 597
      // 58d: ldc2_w -508018029364118613
      // 590: lload 2
      // 591: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: athrow
      // 597: ldc2_w -511847416984809731
      // 59a: lload 2
      // 59b: pop2
      // 59c: pop2
      // 59d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5a0: ldc2_w -509705080364804001
      // 5a3: lload 2
      // 5a4: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a9: ldc2_w -511173267887543009
      // 5ac: lload 2
      // 5ad: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: aload 0
      // 5b3: ldc2_w -510502365354752382
      // 5b6: lload 2
      // 5b7: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: ldc2_w -509423035873392893
      // 5bf: lload 2
      // 5c0: pop2
      // 5c1: pop2
      // 5c2: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 5c7: sipush 10114
      // 5ca: ldc2_w 6370234489591045885
      // 5cd: lload 2
      // 5ce: lxor
      // 5cf: pop2
      // 5d0: pop
      // 5d1: ldc_w "msg "
      // 5d4: swap
      // 5d5: sipush 30579
      // 5d8: ldc2_w 8265797059293072913
      // 5db: lload 2
      // 5dc: lxor
      // 5dd: pop2
      // 5de: pop
      // 5df: ldc_w " Your armor durability is low!"
      // 5e2: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 5e7: ldc2_w -508927007282007028
      // 5ea: lload 2
      // 5eb: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f0: goto 5fd
      // 5f3: ldc2_w -508018029364118613
      // 5f6: lload 2
      // 5f7: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: athrow
      // 5fd: aload 5
      // 5ff: ldc2_w -509549817729971808
      // 602: lload 2
      // 603: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: ldc2_w -508121696527415414
      // 60b: lload 2
      // 60c: pop2
      // 60d: pop2
      // 60e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 611: checkcast java/lang/Boolean
      // 614: ldc2_w -508798703201226722
      // 617: lload 2
      // 618: pop2
      // 619: pop2
      // 61a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 61d: aload 4
      // 61f: ifnonnull 65f
      // 622: ifeq 763
      // 625: goto 632
      // 628: ldc2_w -508018029364118613
      // 62b: lload 2
      // 62c: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 631: athrow
      // 632: aload 5
      // 634: ldc2_w -508438443938468812
      // 637: lload 2
      // 638: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: ldc2_w -508121696527415414
      // 640: lload 2
      // 641: pop2
      // 642: pop2
      // 643: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 646: checkcast java/lang/Boolean
      // 649: ldc2_w -508798703201226722
      // 64c: lload 2
      // 64d: pop2
      // 64e: pop2
      // 64f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 652: goto 65f
      // 655: ldc2_w -508018029364118613
      // 658: lload 2
      // 659: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65e: athrow
      // 65f: aload 4
      // 661: ifnonnull 6b3
      // 664: ifeq 763
      // 667: goto 674
      // 66a: ldc2_w -508018029364118613
      // 66d: lload 2
      // 66e: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: athrow
      // 674: aload 5
      // 676: aload 4
      // 678: ifnonnull 715
      // 67b: goto 688
      // 67e: ldc2_w -508018029364118613
      // 681: lload 2
      // 682: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 687: athrow
      // 688: ldc2_w -509324029501353854
      // 68b: lload 2
      // 68c: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 691: ldc2_w -508121696527415414
      // 694: lload 2
      // 695: pop2
      // 696: pop2
      // 697: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 69a: checkcast java/lang/Boolean
      // 69d: ldc2_w -508798703201226722
      // 6a0: lload 2
      // 6a1: pop2
      // 6a2: pop2
      // 6a3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6a6: goto 6b3
      // 6a9: ldc2_w -508018029364118613
      // 6ac: lload 2
      // 6ad: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: athrow
      // 6b3: ifeq 718
      // 6b6: aload 5
      // 6b8: ldc2_w -511973221396642551
      // 6bb: lload 2
      // 6bc: pop2
      // 6bd: pop2
      // 6be: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 6c1: aload 0
      // 6c2: ldc2_w -510502365354752382
      // 6c5: lload 2
      // 6c6: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cb: ldc2_w -509423035873392893
      // 6ce: lload 2
      // 6cf: pop2
      // 6d0: pop2
      // 6d1: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 6d6: sipush 14261
      // 6d9: ldc2_w 7157555772977286864
      // 6dc: lload 2
      // 6dd: lxor
      // 6de: pop2
      // 6df: pop
      // 6e0: ldc_w " has low armor durability!"
      // 6e3: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 6e8: aload 0
      // 6e9: ldc2_w -510502365354752382
      // 6ec: lload 2
      // 6ed: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f2: invokeinterface net/minecraft/class_2561.hashCode ()I 1
      // 6f7: ldc2_w -511652379309956423
      // 6fa: lload 2
      // 6fb: pop2
      // 6fc: pop2
      // 6fd: checkcast java/lang/String
      // 700: checkcast org/rusherhack/core/notification/NotificationType
      // 703: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 706: aload 5
      // 708: goto 715
      // 70b: ldc2_w -508018029364118613
      // 70e: lload 2
      // 70f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 714: athrow
      // 715: goto 765
      // 718: ldc2_w -511847416984809731
      // 71b: lload 2
      // 71c: pop2
      // 71d: pop2
      // 71e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 721: ldc2_w -509705080364804001
      // 724: lload 2
      // 725: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72a: ldc2_w -511173267887543009
      // 72d: lload 2
      // 72e: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 733: aload 0
      // 734: ldc2_w -510502365354752382
      // 737: lload 2
      // 738: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73d: ldc2_w -509423035873392893
      // 740: lload 2
      // 741: pop2
      // 742: pop2
      // 743: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 748: sipush 31251
      // 74b: ldc2_w 1619907888964027260
      // 74e: lload 2
      // 74f: lxor
      // 750: pop2
      // 751: pop
      // 752: ldc_w " has low armor durability!"
      // 755: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 75a: ldc2_w -511426677035247720
      // 75d: lload 2
      // 75e: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 763: aload 5
      // 765: ldc2_w -511537118590424928
      // 768: lload 2
      // 769: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76e: aload 0
      // 76f: ldc2_w -510998176315490215
      // 772: lload 2
      // 773: pop2
      // 774: pop2
      // 775: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 77a: pop
      // 77b: aload 5
      // 77d: aload 0
      // 77e: ldc2_w -510688884825689087
      // 781: lload 2
      // 782: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 787: aload 4
      // 789: ifnonnull 7b3
      // 78c: ifne 431
      // 78f: goto 79c
      // 792: ldc2_w -508018029364118613
      // 795: lload 2
      // 796: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79b: athrow
      // 79c: aload 5
      // 79e: ldc2_w -511537118590424928
      // 7a1: lload 2
      // 7a2: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a7: aload 0
      // 7a8: ldc2_w -510125539620917596
      // 7ab: lload 2
      // 7ac: pop2
      // 7ad: pop2
      // 7ae: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 7b3: aload 4
      // 7b5: ifnonnull 7e8
      // 7b8: ifeq 431
      // 7bb: goto 7c8
      // 7be: ldc2_w -508018029364118613
      // 7c1: lload 2
      // 7c2: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: athrow
      // 7c8: aload 5
      // 7ca: ldc2_w -509549817729971808
      // 7cd: lload 2
      // 7ce: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d3: ldc2_w -508121696527415414
      // 7d6: lload 2
      // 7d7: pop2
      // 7d8: pop2
      // 7d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7dc: checkcast java/lang/Boolean
      // 7df: ldc2_w -508798703201226722
      // 7e2: lload 2
      // 7e3: pop2
      // 7e4: pop2
      // 7e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7e8: aload 4
      // 7ea: ifnonnull 82a
      // 7ed: ifeq 970
      // 7f0: goto 7fd
      // 7f3: ldc2_w -508018029364118613
      // 7f6: lload 2
      // 7f7: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fc: athrow
      // 7fd: aload 5
      // 7ff: ldc2_w -508438443938468812
      // 802: lload 2
      // 803: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 808: ldc2_w -508121696527415414
      // 80b: lload 2
      // 80c: pop2
      // 80d: pop2
      // 80e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 811: checkcast java/lang/Boolean
      // 814: ldc2_w -508798703201226722
      // 817: lload 2
      // 818: pop2
      // 819: pop2
      // 81a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 81d: goto 82a
      // 820: ldc2_w -508018029364118613
      // 823: lload 2
      // 824: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 829: athrow
      // 82a: aload 4
      // 82c: ifnonnull 86c
      // 82f: ifeq 970
      // 832: goto 83f
      // 835: ldc2_w -508018029364118613
      // 838: lload 2
      // 839: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83e: athrow
      // 83f: aload 5
      // 841: ldc2_w -508136565226078964
      // 844: lload 2
      // 845: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84a: ldc2_w -508121696527415414
      // 84d: lload 2
      // 84e: pop2
      // 84f: pop2
      // 850: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 853: checkcast java/lang/Boolean
      // 856: ldc2_w -508798703201226722
      // 859: lload 2
      // 85a: pop2
      // 85b: pop2
      // 85c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 85f: goto 86c
      // 862: ldc2_w -508018029364118613
      // 865: lload 2
      // 866: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86b: athrow
      // 86c: aload 4
      // 86e: ifnonnull 8c0
      // 871: ifeq 970
      // 874: goto 881
      // 877: ldc2_w -508018029364118613
      // 87a: lload 2
      // 87b: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 880: athrow
      // 881: aload 5
      // 883: aload 4
      // 885: ifnonnull 922
      // 888: goto 895
      // 88b: ldc2_w -508018029364118613
      // 88e: lload 2
      // 88f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 894: athrow
      // 895: ldc2_w -509324029501353854
      // 898: lload 2
      // 899: invokedynamic B (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89e: ldc2_w -508121696527415414
      // 8a1: lload 2
      // 8a2: pop2
      // 8a3: pop2
      // 8a4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8a7: checkcast java/lang/Boolean
      // 8aa: ldc2_w -508798703201226722
      // 8ad: lload 2
      // 8ae: pop2
      // 8af: pop2
      // 8b0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 8b3: goto 8c0
      // 8b6: ldc2_w -508018029364118613
      // 8b9: lload 2
      // 8ba: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bf: athrow
      // 8c0: ifeq 925
      // 8c3: aload 5
      // 8c5: ldc2_w -510424107619265166
      // 8c8: lload 2
      // 8c9: pop2
      // 8ca: pop2
      // 8cb: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 8ce: aload 0
      // 8cf: ldc2_w -510502365354752382
      // 8d2: lload 2
      // 8d3: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d8: ldc2_w -509423035873392893
      // 8db: lload 2
      // 8dc: pop2
      // 8dd: pop2
      // 8de: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 8e3: sipush 28388
      // 8e6: ldc2_w 3559582564925921167
      // 8e9: lload 2
      // 8ea: lxor
      // 8eb: pop2
      // 8ec: pop
      // 8ed: ldc_w " no longer has low armor durability!"
      // 8f0: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 8f5: aload 0
      // 8f6: ldc2_w -510502365354752382
      // 8f9: lload 2
      // 8fa: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ff: invokeinterface net/minecraft/class_2561.hashCode ()I 1
      // 904: ldc2_w -511652379309956423
      // 907: lload 2
      // 908: pop2
      // 909: pop2
      // 90a: checkcast java/lang/String
      // 90d: checkcast org/rusherhack/core/notification/NotificationType
      // 910: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 913: aload 5
      // 915: goto 922
      // 918: ldc2_w -508018029364118613
      // 91b: lload 2
      // 91c: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 921: athrow
      // 922: goto 972
      // 925: ldc2_w -511847416984809731
      // 928: lload 2
      // 929: pop2
      // 92a: pop2
      // 92b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 92e: ldc2_w -509705080364804001
      // 931: lload 2
      // 932: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 937: ldc2_w -511173267887543009
      // 93a: lload 2
      // 93b: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 940: aload 0
      // 941: ldc2_w -510502365354752382
      // 944: lload 2
      // 945: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94a: ldc2_w -509423035873392893
      // 94d: lload 2
      // 94e: pop2
      // 94f: pop2
      // 950: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 955: sipush 27299
      // 958: ldc2_w 7147981032973816782
      // 95b: lload 2
      // 95c: lxor
      // 95d: pop2
      // 95e: pop
      // 95f: ldc_w " no longer has low armor durability!"
      // 962: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 967: ldc2_w -511426677035247720
      // 96a: lload 2
      // 96b: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 970: aload 5
      // 972: ldc2_w -511537118590424928
      // 975: lload 2
      // 976: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_AEAE70.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97b: aload 0
      // 97c: ldc2_w -511888662950314149
      // 97f: lload 2
      // 980: pop2
      // 981: pop2
      // 982: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 987: pop
      // 988: aload 4
      // 98a: ifnull 431
      // 98d: return
   }

   private boolean Q(class_1657 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AEAE70.a J
      // 03: ldc2_w 140222743849492
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 8471682875768852410
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 15: aload 0
      // 16: ldc2_w 8473032227748236370
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: checkcast net/minecraft/class_1309
      // 1f: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getArmorStacks (Lnet/minecraft/class_1309;)Ljava/util/List;
      // 22: ldc2_w 8470838605991043988
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2d: astore 0
      // 2e: astore 4
      // 30: aload 0
      // 31: ldc2_w 8472530861535509543
      // 34: lload 2
      // 35: pop2
      // 36: pop2
      // 37: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3c: ifeq da
      // 3f: aload 0
      // 40: ldc2_w 8471978632192791581
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast net/minecraft/class_1799
      // 4e: dup
      // 4f: astore 5
      // 51: ldc2_w 8473566627379951928
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 5a: aload 4
      // 5c: ifnonnull de
      // 5f: aload 4
      // 61: ifnonnull cb
      // 64: goto 74
      // 67: ldc2_w 8470517821840127701
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/Module_AEAE70.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: ifeq 98
      // 77: goto 87
      // 7a: ldc2_w 8470517821840127701
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast net/minecraft/class_151
      // 83: invokestatic org/rusherhack/client/impl/Module_AEAE70.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 86: athrow
      // 87: aload 0
      // 88: goto 31
      // 8b: ldc2_w 8470517821840127701
      // 8e: lload 2
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/client/impl/Module_AEAE70.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: aload 5
      // 9a: ldc2_w 8471807860061208108
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_1799
      // a3: invokestatic org/rusherhack/client/api/utils/ItemUtils.getDurability (Lnet/minecraft/class_1799;)F
      // a6: ldc_w 100.0
      // a9: fmul
      // aa: aload 1
      // ab: ldc2_w 8472835719457037802
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: getfield org/rusherhack/client/impl/Module_AEAE70.џ Lorg/rusherhack/core/setting/NumberSetting;
      // b4: ldc2_w 8470340015958002420
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // bd: checkcast java/lang/Integer
      // c0: ldc2_w 8472085649726094414
      // c3: lload 2
      // c4: pop2
      // c5: pop2
      // c6: invokevirtual java/lang/Integer.intValue ()I
      // c9: i2f
      // ca: fcmpg
      // cb: ifge 30
      // ce: bipush 4
      // cf: bipush 5
      // d0: ixor
      // d1: dup
      // d2: dup
      // d3: pop2
      // d4: aload 4
      // d6: ifnonnull 3c
      // d9: ireturn
      // da: bipush 0
      // db: bipush 1
      // dc: dup
      // dd: pop2
      // de: ireturn
   }

   @Subscribe
   public void Ј(EventRender2D var1) {
      long var2 = a ^ 36446148110219L;
      long var10000 = 8650896039958954533L;
      String var4 = ȩ.i();
      Module_AEAE70 var5 = this;
      BooleanSetting var11 = e<"B">(this, 8648702033988121266L, var2);
      long var10001 = 8652523123189745515L;
      Boolean var12 = (Boolean)var11.getValue();
      var10001 = 8651775198225658111L;
      if (var12) {
         var10000 = 8648597115683299897L;
         Fonts var14 = RusherHackAPI.fonts();
         var10001 = 8652312829889167300L;
         IFontRenderer var10 = var14.getHudFontRenderer();
         long var10004 = 8648333966276008223L;
         class_332 var10003 = var1.getGraphics();
         var10004 = 8649823938037278068L;
         var10.begin(var10003);
         double var6 = 0.0;
         Set var15 = e<"B">(this, 8649024826074802241L, var2);
         var10001 = 8650280068703458476L;
         Iterator var8;
         Iterator var16 = var8 = var15.iterator();

         while (true) {
            var10001 = 8650050666187436472L;
            if (!var16.hasNext()) {
               var10001 = 8651225113016705783L;
               var10.end();
               break;
            }

            var10001 = 8650813451686189442L;
            String var17 = e<"f">((class_1657)var8.next(), 8648777400158128610L, var2);
            short var23 = 7989;
            long var10002 = 3339932688804325044L ^ var2;
            String var9 = var17 + " has low durability";
            if (var4 != null) {
               break;
            }

            var16 = var8;
            var10004 = 8648333966276008223L;
            var10003 = var1.getGraphics();
            var10004 = 8651346930993308660L;
            double var26 = (double)((float)var10003.method_51421() / 2.0F);
            long var10006 = 8651442926666491739L;
            double var27 = (double)((float)(var26 - var10.getStringWidth(var9) / 2.0));
            double var31 = 20.0 + var6;
            ColorSetting var10005 = e<"B">(var5, 8650528424133859662L, var2);
            var10006 = 8651680566382445840L;
            int var33 = var10005.getValueRGB();
            var10006 = 8651952856541962754L;
            var10.drawString(var9, var27, var31, (int)((String)var33));
            var10004 = 8648454445590224167L;
            var6 += var10.getFontHeight() + 2.0;
         }
      }
   }

   public Module_AEAE70() {
      long var1 = a ^ 26001387381853L;
      int var10011 = 17033;
      long var10012 = 2621910674742294723L ^ var1;
      short var81 = 10208;
      long var10013 = 3319227982784191913L ^ var1;
      String var82 = C_1F2043.ӭ("Alerts you and other players when your or someone's armor durability is low");
      var10013 = 4307575032704634686L;
      super("ArmorAlert", var82, ModuleCategory.CHAT);
      short var91 = 26844;
      long var10014 = 4151319187560665735L ^ var1;
      var10014 = 4310497134011073429L;
      String var92 = "Render";
      int var99 = 4 ^ 5;
      int var10016 = 4 ^ 5;
      long var10015 = 4312276952901302760L;
      this.ԛ = new BooleanSetting(var92, Boolean.valueOf((boolean)var99));
      short var83 = 13043;
      var10013 = 6443332052719749292L ^ var1;
      var10013 = 4306773224692345988L;
      String var84 = C_1F2043.ӭ("<enc:5c0ae317>");
      var10013 = 4314153039273883965L;
      this.Ň = new ColorSetting(var84, Color.RED);
      var10011 = (short)12987;
      var10012 = 3816542375326501104L ^ var1;
      var10012 = 4310497134011073429L;
      String var75 = "Notification";
      int var87 = 3 & 5;
      int var100 = 3 & 5;
      var10013 = 4312276952901302760L;
      this.Ȁ = new BooleanSetting(var75, Boolean.valueOf((boolean)var87));
      int var10010 = 16943;
      long var76 = 1668770358733125730L ^ var1;
      long var77 = 4306773224692345988L;
      String var67 = C_1F2043.ӭ("<enc:47127c29>");
      var10011 = 2 ^ 3;
      int var97 = 2 ^ 3;
      var10012 = 4312276952901302760L;
      this.ȅ = new BooleanSetting(var67, Boolean.valueOf((boolean)var10011));
      int var10009 = 32305;
      long var68 = 6578238145856013423L ^ var1;
      long var69 = 4310497134011073429L;
      String var59 = "Self";
      var10010 = 3 >> 1;
      int var89 = 3 >> 1;
      long var79 = 4312276952901302760L;
      this.Т = new BooleanSetting(var59, Boolean.valueOf((boolean)var10010));
      int var10008 = 8439;
      long var60 = 3382514338056133294L ^ var1;
      long var61 = 4306773224692345988L;
      String var51 = C_1F2043.ӭ("<enc:faca8e8>");
      var10009 = 5 >> 2;
      var10011 = 5 >> 2;
      long var71 = 4312276952901302760L;
      this.f = new BooleanSetting(var51, Boolean.valueOf((boolean)var10009));
      int var10007 = 25833;
      long var52 = 4724353598044511930L ^ var1;
      long var53 = 4310497134011073429L;
      String var44 = "Friends";
      var10008 = 4 ^ 5;
      var10010 = 4 ^ 5;
      long var63 = 4312276952901302760L;
      this.Ղ = new BooleanSetting(var44, Boolean.valueOf((boolean)var10008));
      int var10006 = 13114;
      long var45 = 4174731082456549742L ^ var1;
      long var46 = 4306773224692345988L;
      String var39 = C_1F2043.ӭ("<enc:6f22784d>");
      var10007 = 5 >> 3;
      int var64 = 1;
      long var55 = 4312276952901302760L;
      this.գ = new BooleanSetting(var39, Boolean.valueOf((boolean)var10007));
      short var10005 = 21339;
      long var40 = 802474280260282635L ^ var1;
      long var41 = 4310497134011073429L;
      String var20 = "Threshold%";
      var10006 = d<"v">(5159, 1171017283632986151L ^ var1);
      int var56 = 1;
      long var48 = 4306978044378285155L;
      Integer var43 = var10006;
      var10007 = 5 >> 2;
      var64 = 5 >> 2;
      long var57 = 4306978044378285155L;
      Integer var50 = var10007;
      var56 = d<"v">(19083, 2752886460140430984L ^ var1);
      boolean var73 = true;
      long var66 = 4306978044378285155L;
      this.џ = new NumberSetting<>(var20, var43, var50, var56);
      WeakHashMap var10002 = new WeakHashMap();
      long var10003 = 4307213454376691086L;
      this.ʈ = Collections.newSetFromMap(var10002);
      long var10001 = 4310061586859176292L;
      BooleanSetting var10000 = this.ԛ;
      int var9 = 4 ^ 5;
      Setting[] var4 = new Setting[4 ^ 5];
      boolean var10 = true;
      int var11 = 5 >> 3;
      int var21 = 1;
      long var22 = 4313022671771687576L;
      var4[var11] = this.Ň;
      e<"n">(var10000, var4, 4306815500423055651L, var1);
      var10001 = 4312940263330859671L;
      var10000 = this.Ȁ;
      int var12 = 5 >> 2;
      Setting[] var6 = new Setting[5 >> 2];
      boolean var13 = true;
      int var14 = 2 & 5;
      var21 = (boolean)1;
      long var24 = 4312644196407677877L;
      var6[var14] = this.ȅ;
      e<"n">(var10000, var6, 4306815500423055651L, var1);
      int var7 = d<"v">(8167, 8109770409941234661L ^ var1);
      boolean var15 = true;
      Setting[] var8 = new Setting[var7];
      boolean var16 = true;
      int var17 = 5 >> 3;
      var21 = (boolean)1;
      long var26 = 4310061586859176292L;
      var8[var17] = this.ԛ;
      int var18 = 4 ^ 5;
      var21 = 4 ^ 5;
      long var28 = 4312940263330859671L;
      var8[var18] = this.Ȁ;
      boolean var29 = true;
      long var30 = 4314304292796508700L;
      var8[2] = this.Т;
      var29 = true;
      long var32 = 4307335288597966595L;
      var8[3] = this.f;
      var29 = true;
      long var34 = 4313996947803478412L;
      var8[4] = this.Ղ;
      var29 = true;
      long var36 = 4307041093578931771L;
      var8[5] = this.գ;
      int var19 = d<"v">(28480, 8001497491100042049L ^ var1);
      var29 = true;
      long var38 = 4313576667468075939L;
      var8[var19] = this.џ;
      e<"n">(this, var8, 4313369853723327432L, var1);
   }

   static {
      b();
      long var11 = a ^ 55441921815061L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[22];
      int var18 = 0;
      String var17 = "û\u0019\u0002míà[\u0003U\u008c\u000f\u0018z\u0015¶\u007fÝ!pÙI\u0096±xÅÊV¹z\u0090\u0087·.\u0012{Òðx\n^å\u0016ñ\u0006¦)ó2\u00185M\u0084Î\u000b\r\u009a\u0010CÈÜ8°(À\u0093\u0088\"Q.ñ«H\f@C¢*ßÀ\u008e{¡ÉÃ~:Wî`1\u0012a\u001c\u0099N|#(ü\u009b\u0018d2\u001cC`²¢Tµ\fj\u008b¸Coý\u009eáKWL;¨Õð\u0014D\u001dlØÝ?óàô\u0086?\u0010\u0006óI\u0081èA\u0005'Ú\u0083»\u0085Ñû\u0086{@X4_Å\u0015E_T\u0006t«æëÄæß\u0005ÕÖD\u0004 (ôK¤|M\u0007\u00014Ó\u000e\u008aÁZo3JàÞrZOÅ½\u0085âAá»Wq¤Êe2A\u0000\u0098\u0003±\u009bî8X\u0019\u0005NCu\fù~\u0099ãÏÄ# w \u0006\u008aÕJ\u008e4\u0093\u0088ëU.\u0016W\nn\u0082ª&qM!\u0085\u0005ü;\u001a¯\u008cQéCù¶úyÿWÙÜ\u0010ÒÒ\u0004\u0014·:-¤ìÔ_«Ùð\u0095á\u0010;b®ø\u0090±4Î\u0003ã¬ö<~3ù\u0018\"³ÐÞv\r\u0010\b\u0012\u0016¬ä[\u0091\u008c\\\u009f´¥Â#þQ4@^D1êÂCi\u0096\"\u008b_ô\u0015n\u0001ÆßI\u008f\u0083B\nP\u0014»\u000fCL\u008b¦Ù<Ôñ20è{&íZB\u0096OaÌ¦¼}\u0017\r@ÃNÎ\r\u009c¬U\u0088\u008a)½,0v°\u0085\u0017\f\u0012~ð¶5mW\u009c\b'X)=5\u0084.Ì\u008eMÅÃ¿JðIwg¹àÈ\"|WðGr°\u001eÊ±\u0006f\u0002 Î§\u0002\u008b±\u0097b$\u009by\u0001Ó»ÍÆ\b\u001b¼\u0096M¾7z\u008d¼t\u0099\u0082}\u007f{±(¤P\u0012.D&\u008e\f\u000bú]z\u009eþWÈX8\u0097½]ÿ\u0098U>Åmz#@\u001e¶Iþ\u0083·S·\u0015\u00120\u0012\u008e\u0097hWU\u001ehÆ\u009eaù\u0018È6¨\u00adåª\u0001\u000b7µq\u008c/\nl>\u001bÖæãw´\tÂ4ï8Ðaº#>\u0092Ä?0\u0000áªå\u009b!#¶)\u001e\u000eE\u0000\u008aí±@µ²\u0000ç\u0011ÁF\u008f¿ê;¥«\u001aiV\u0015h^\u0083\u000e\u001c½\u0013\u0016M¾¸\u0019\u0082N(T¿¡V¾PÖþeM\u0082þ¬\u0012\u001fÊæÐ\r\u008d«\u000b¿wéõ² \u001ayÿSÀ\fö\u0087Æ]ÿÑ\u0010\u0012ê<Ý.MÑÐÕ\u008di¨\u0085¢1«\u0080\u0019©Ñú÷Ow´\u008e3ë;ä MÕb\u001f-\n\u007f\u009c`÷õ_4=®á´ à\u0095\u0098Ûà)áÝ@§g \u000eõG:\u0089ÅÐ[Õä[ÉÓ\u0081\u00884\u0097ùêU\u0080c\u000e2\u0092sÎ±'î R<\u0098½®Ã\u001e\u001f\u0097£a\b\f\u0092¾<ZÖÈ5ñÿJfyxÞvì²ÿù\u0097\u00adÒ\bx\n\u0090nWuh\u0096A=\u0092åsÝBÚ¥\u00183,¬®\u001bú\u0099$zôuÑïa¯ÿz\u009fsÐ, òü ¯\u0012¹6uÓsùº(\u0012$'b\f\u000e\u0082õ[>Î ^\u0081G§jV8¼¸~";
      int var19 = "û\u0019\u0002míà[\u0003U\u008c\u000f\u0018z\u0015¶\u007fÝ!pÙI\u0096±xÅÊV¹z\u0090\u0087·.\u0012{Òðx\n^å\u0016ñ\u0006¦)ó2\u00185M\u0084Î\u000b\r\u009a\u0010CÈÜ8°(À\u0093\u0088\"Q.ñ«H\f@C¢*ßÀ\u008e{¡ÉÃ~:Wî`1\u0012a\u001c\u0099N|#(ü\u009b\u0018d2\u001cC`²¢Tµ\fj\u008b¸Coý\u009eáKWL;¨Õð\u0014D\u001dlØÝ?óàô\u0086?\u0010\u0006óI\u0081èA\u0005'Ú\u0083»\u0085Ñû\u0086{@X4_Å\u0015E_T\u0006t«æëÄæß\u0005ÕÖD\u0004 (ôK¤|M\u0007\u00014Ó\u000e\u008aÁZo3JàÞrZOÅ½\u0085âAá»Wq¤Êe2A\u0000\u0098\u0003±\u009bî8X\u0019\u0005NCu\fù~\u0099ãÏÄ# w \u0006\u008aÕJ\u008e4\u0093\u0088ëU.\u0016W\nn\u0082ª&qM!\u0085\u0005ü;\u001a¯\u008cQéCù¶úyÿWÙÜ\u0010ÒÒ\u0004\u0014·:-¤ìÔ_«Ùð\u0095á\u0010;b®ø\u0090±4Î\u0003ã¬ö<~3ù\u0018\"³ÐÞv\r\u0010\b\u0012\u0016¬ä[\u0091\u008c\\\u009f´¥Â#þQ4@^D1êÂCi\u0096\"\u008b_ô\u0015n\u0001ÆßI\u008f\u0083B\nP\u0014»\u000fCL\u008b¦Ù<Ôñ20è{&íZB\u0096OaÌ¦¼}\u0017\r@ÃNÎ\r\u009c¬U\u0088\u008a)½,0v°\u0085\u0017\f\u0012~ð¶5mW\u009c\b'X)=5\u0084.Ì\u008eMÅÃ¿JðIwg¹àÈ\"|WðGr°\u001eÊ±\u0006f\u0002 Î§\u0002\u008b±\u0097b$\u009by\u0001Ó»ÍÆ\b\u001b¼\u0096M¾7z\u008d¼t\u0099\u0082}\u007f{±(¤P\u0012.D&\u008e\f\u000bú]z\u009eþWÈX8\u0097½]ÿ\u0098U>Åmz#@\u001e¶Iþ\u0083·S·\u0015\u00120\u0012\u008e\u0097hWU\u001ehÆ\u009eaù\u0018È6¨\u00adåª\u0001\u000b7µq\u008c/\nl>\u001bÖæãw´\tÂ4ï8Ðaº#>\u0092Ä?0\u0000áªå\u009b!#¶)\u001e\u000eE\u0000\u008aí±@µ²\u0000ç\u0011ÁF\u008f¿ê;¥«\u001aiV\u0015h^\u0083\u000e\u001c½\u0013\u0016M¾¸\u0019\u0082N(T¿¡V¾PÖþeM\u0082þ¬\u0012\u001fÊæÐ\r\u008d«\u000b¿wéõ² \u001ayÿSÀ\fö\u0087Æ]ÿÑ\u0010\u0012ê<Ý.MÑÐÕ\u008di¨\u0085¢1«\u0080\u0019©Ñú÷Ow´\u008e3ë;ä MÕb\u001f-\n\u007f\u009c`÷õ_4=®á´ à\u0095\u0098Ûà)áÝ@§g \u000eõG:\u0089ÅÐ[Õä[ÉÓ\u0081\u00884\u0097ùêU\u0080c\u000e2\u0092sÎ±'î R<\u0098½®Ã\u001e\u001f\u0097£a\b\f\u0092¾<ZÖÈ5ñÿJfyxÞvì²ÿù\u0097\u00adÒ\bx\n\u0090nWuh\u0096A=\u0092åsÝBÚ¥\u00183,¬®\u001bú\u0099$zôuÑïa¯ÿz\u009fsÐ, òü ¯\u0012¹6uÓsùº(\u0012$'b\f\u000e\u0082õ[>Î ^\u0081G§jV8¼¸~"
         .length();
      char var16 = '8';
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
                     c = new String[22];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u000bôâ\r/5¿ÞdK0\\ïúÀß";
                     int var5 = "\u000bôâ\r/5¿ÞdK0\\ïúÀß".length();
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
                                    g = var6;
                                    i = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Uò_ÍU©Ä\u008fàºlî\u0010ÙEÓ";
                                 var5 = "Uò_ÍU©Ä\u008fàºlî\u0010ÙEÓ".length();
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

                  var17 = "Ý÷A\u008f\u0089`M\u001d\u0094\u0015V&P\u008a³µ¨RË\"·N\u0089Ï\u0000gÉ2\u0093l\u0006\u009a3ÄêèÂdÊc\u0013ÛZ,flN¼\u0018\u0081\u0096ÂçÜ,Ö°\u0018n3Ú~ëY lA\nÓ+fºà\u0013°ôIª\u008e'Rz\u0000X\u0005ÖU\u0018\u0093\u0084Æ\u0004q+ÀKÒ";
                  var19 = "Ý÷A\u008f\u0089`M\u001d\u0094\u0015V&P\u008a³µ¨RË\"·N\u0089Ï\u0000gÉ2\u0093l\u0006\u009a3ÄêèÂdÊc\u0013ÛZ,flN¼\u0018\u0081\u0096ÂçÜ,Ö°\u0018n3Ú~ëY lA\nÓ+fºà\u0013°ôIª\u008e'Rz\u0000X\u0005ÖU\u0018\u0093\u0084Æ\u0004q+ÀKÒ"
                     .length();
                  var16 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16784;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AEAE70", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AEAE70" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22474;
      if (i[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_AEAE70", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AEAE70" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 7;
               case 1 -> 54;
               case 2 -> 16;
               case 3 -> 36;
               case 4 -> 5;
               case 5 -> 53;
               case 6 -> 47;
               case 7 -> 63;
               case 8 -> 42;
               case 9 -> 50;
               case 10 -> 0;
               case 11 -> 2;
               case 12 -> 45;
               case 13 -> 59;
               case 14 -> 1;
               case 15 -> 8;
               case 16 -> 32;
               case 17 -> 28;
               case 18 -> 40;
               case 19 -> 57;
               case 20 -> 48;
               case 21 -> 43;
               case 22 -> 4;
               case 23 -> 25;
               case 24 -> 24;
               case 25 -> 6;
               case 26 -> 15;
               case 27 -> 62;
               case 28 -> 33;
               case 29 -> 37;
               case 30 -> 12;
               case 31 -> 51;
               case 32 -> 52;
               case 33 -> 23;
               case 34 -> 10;
               case 35 -> 38;
               case 36 -> 11;
               case 37 -> 19;
               case 38 -> 58;
               case 39 -> 14;
               case 40 -> 29;
               case 41 -> 55;
               case 42 -> 56;
               case 43 -> 26;
               case 44 -> 60;
               case 45 -> 49;
               case 46 -> 61;
               case 47 -> 41;
               case 48 -> 46;
               case 49 -> 30;
               case 50 -> 27;
               case 51 -> 22;
               case 52 -> 13;
               case 53 -> 39;
               case 54 -> 21;
               case 55 -> 9;
               case 56 -> 18;
               case 57 -> 34;
               case 58 -> 44;
               case 59 -> 31;
               case 60 -> 35;
               case 61 -> 17;
               case 62 -> 20;
               default -> 3;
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
      k[0] = "AV\u001cfRw]L\u001e:HcMOU+LkKJ\u000ffIo^HUϣ";
      k[1] = "\u0010T\n\"\u0014\"\u0010T\u001d~\u0018-\n\u001f\u001d`\u00188\rnO9H";
      k[2] = "0\u007fssP(,eq/J<<f:>M/:#g8V)6css`20aq<L\u000e:y`4L:";
      k[3] = "5.*\u0007@\u0000)4([Z\u001497cJ^\u001c?29\u0007[\u0018*0c[W\u001b>9?\u0007ī";
      k[4] = "Z\u0006_\u0012uxQ\tN]\b`B\u000eG\u0014";
      k[5] = "w<%]odk&'\u0001up{%l\u0010qx} 6]|aq`7\u0007t}k`\u0015\u001co}|\u001b6\u001aqb";
      k[6] = "\u0014+j\u000f?c\n#p@]\u007f\r>";
      k[7] = "\u00127\ni9m\u00127\u001d55b\b|\u001d+5w\u000f\rMvd";
      k[8] = "5o\u0014JiE5o\u0003\u0016eJ/$\u0003\be_(UWP2";
      k[9] = "c8~-k\u001b\u007f\"|qq\u000fo!7`v\u001cidjfm\u001ae$~-J\u000bx>pm~";
      k[10] = "1i\u000bu\u000fd:f\u001a:nj1m\u001e`";
      k[11] = "~\u00114ZG=~\u0011#\u0006K2dZ#\u0018K'c+qB\u001fc";
      k[12] = boolean.class;
      l[12] = "java/lang/Boolean";
      k[13] = "u4\nJ|Bk<\u0010\u0005\u001bCz'\u001d_=E";
      k[14] = "\fGA\u001c\u001e\f\u0007HPSr\u000f\tJR\u001c^";
      k[15] = "%\u0014^eXI;\u001cD*%Y;";
      k[16] = "Qy\u001alKEQy\r0GJK2\r.G_LC\\w\u0010\u001d";
      k[17] = "YR\u0011b/1EH\u0013>5%UKX/26S\u000e\u0018#)-PI\u0015-)-YNX\u000220_F\u001f/<0_O\u0018\u0018$4S";
      k[18] = "\u0007R}W\u001a2\u0019Zg\u0018R2\u0003P\u007f_[)CcySP.\u000eR\u007fS";
      k[19] = "B6y\u0014(+^,{H2?N/0Y67H*j\u0014;.DjLO)6H6V[95l\u0014W";
      k[20] = "I\u0018\u0007sHyU\u0002\u0005/RmE\u0001N>VeC\u0004\u0014s[|OD\u0013$IxC\u0007N\u0014hiJ\u000b\u00144Ubk\u000b\u000e<]iT";
      k[21] = "\u0011\t\u001b|G]\r\u0013\u0019 ]I\u001d\u0010R1YA\u001b\u0015\b|\\E\u000e\u0017Rɻ";
      k[22] = "c.-\u0013W\u001dc.:O[\u0012ye:Q[\u0007~\u0014o\u000e\u000e";
      k[23] = void.class;
      l[23] = "java/lang/Void";
      k[24] = "zfx/>\u0011f|zs$\u0005v\u007f1b \rpzk/-\u0014|:yd-\u0010`fz/!\u000bqasdb)zpjm)";
      k[25] = int.class;
      l[25] = "java/lang/Integer";
      k[26] = "1<&\u001c.\u001a-&$@4\u000e=%oQ3\u001d;`4F5\u0003-`\u0012F.\u00060)\u0014F5\u0003-";
      k[27] = "];EfTmA!G:NyQ\"\f+JqW'VfGh[ge$IzS%Q";
      k[28] = "p\u0002s)$nl\u0018qu>z|\u001b:d:rz\u001e`)7kv^as?wl^Dk7bz\u0002As?wl";
      k[29] = "]\u0014!CPL]\u00146\u001f\\CG_6\u0001\\V@.d^\r\u001c";
      k[30] = "M\u0013&\tr?M\u00131U~0WX1K~%P)c\u0010&o";
      k[31] = "\u001e `h~\r\u0015/q'\u0019\u000f\u0000$ql\"";
      k[32] = "5~\u001c:\b\u0015)d\u001ef\u0012\u00019gUw\u0016\t?b\u000f:\u001b\u00103\"\u000e`\u0013\f)\"2`\u001f\r\u000fx\u0012x\t";
      k[33] = float.class;
      l[33] = "java/lang/Float";
      k[34] = ",\tMU[=0\u0013O\tA) \u0010\u0004\u0018F:&UY\u001e]<*\u0015MUg=.\u0019O\tz-7\u000fC\u0015N";
      k[35] = "\u001fbM\u0003w\u0013\u0003xO_m\u0007\u0013{\u0004Ni\u000f\u0015~^\u0003d\u0016\u0019>LHd\u0012\u0005bO\u0003h\t\u0014eFH++\u001ft_A`%\u0011dOJj\u0014\t";
      k[36] = "k\u001b\f\u0002Y}B\"\u0010\u0018[!X6\u0000\u001b\u00100_%\u0006^M6D#\n\u001eY}c2\u0017\u0004W=Wl";
      k[37] = "\u001e}V+\u001bt\u0002gTw\u0001`\u0012d\u001ff\u0005h\u0014aE+\bq\u0018!B`\u001du\u0018aV+*n\u001d`CV\fu\u0005f_b";
      k[38] = "*4|\u0015lr4<fZ\u0001h,9o\u00176n/;y";
      k[39] = "!G\u0015\n\u0012W?O\u000fEqC;";
      k[40] = "pBSJ$DY{OP&\u0018Co_Sm\tD|Y\u00160\u000f_zUV$DxkHL*\u0004L5";
      k[41] = "S\u0001{LU\fN\u0014#n\u0014\u0001V\u0012";
      k[42] = "7\u0010#\u007f\u0011\u0013+\n!#\u000b\u0007;\tj2\u000f\u000f=\f0\u007f\u0002\u00161L7(\u0010\u0012=\u000fj\u0017\f\b,\u0011";
      k[43] = "\u001f?Vg[\u0011\u0003%T;A\u0005\u0013&\u001f*E\r\u0015#EgH\u0014\u0019cC,G\u0000\u0015?\u001f/F\n\u0004cx\u000fF\n\u0004\u001fT'M\u0001\u0002(C";
      k[44] = double.class;
      l[44] = "java/lang/Double";
      k[45] = "_=r\u000b`\u0001C'pWz\u0015S$;F~\u001dU!a\u000bs\u0004Ya`Q{\u0018CaPKf\u001dD6@Q{\u0018C";
      k[46] = "!f`d5.!fw89!;-w&94<\\%xap";
      k[47] = "\u0003t\f3^y\u0003t\u001boRv\u0019?\u001bqRc\u001eNK.\u0001";
      k[48] = "98:\u001d&\u000e%\"8A<\u001a5!sP8\u00123$)\u001d5\u000b?d8E1\u0015\"9sA1\u00152//\u001d\u0011\r3$)a1\u00152//\u0001\u0010";
      k[49] = "60\nG*D'dV92)ad\u001a_2W5bUH[\u00103\u007f\fP%D50\u001b9";
      k[50] = "\u0017d'nJB@as=&UEcM-LgDsj1@SR\u000fl+FE\u0019bt3G[)`{aXN\u00193/hV<";
      k[51] = "4Y\u0005XIpc\u000b\fA#Ҥ\u000e\\\u0017AG$p\u001f\u0013A@A4\u0018\u000eBF?w\u001c\u000eE#";
      k[52] = "Iu\u001dfcM\\w\u001cyZ\bDq\u0007f\u001d\u0018-u\u001ayaNPy\u001fzbvIu\u001dfcM\\w\u001cyZ";
      k[53] = "u<b\u001c\nU5iaEg]d,\u001d\u0000\u000b|n6!'\nTe='\u0010\u001d2th;\u0000\u0000\nb.e\u0007g";
      k[54] = "\n}\u0002%\u0014\u0011]xVvx\u0000Yjmr\u001c\u0012Y\u0016\fq\u001f\u001fYwJ C\u001d4";
      k[55] = "?\u0015AF&\".A\u001d8ԼOhG\u001dX(.8N\u0018D";
      k[56] = "\u000b\t\u0004\f}I\nKX[\u0010L\u001f\u000bcZld\b\u0013]ryRr\u000e\u0006Qb\u0014J\u0004\u0006Hw*\u001b\u0014\u0001UwXI\bSN\u0010";
      k[57] = "\u0000\u001f\u0004-@\u0006\u0016YZ*'Q\u0010[9,]_\u001bH=1KB\u001d'X.@Z\u0018Y\u001b*@]}Z\u0001-FA\u001b\u001aZ:\u0019>";
      k[58] = "=zG[(#>6U\u000eN=);d]*/)\u001du~N2$5\u0001\f3>!6\u00024";
      k[59] = "RfU\u0002_-C2\t|@@\u00054\t\u001cQ!U=\f\u0000";
      k[60] = "fQ(\u001dnNiW3Y^Dh\\,H7HQR,X3.?Ix\u0018>_oT)L^";
      k[61] = "\u0003\u000f|\u001eFvM^u\u001a xC]f\u0017\\~E0-NQ~XJv\u0005\u0011d?";
      k[62] = "\u0016Ay2\u0015R\u0000\u0007'5r\u0006\u0011\u0010`\u0014\u000e\u0010\n\u001fpOH\u0014\f\u001dz1\u000b\u0010\f\u001a\u001f2\u0011\u0017\n\u0006yrJ\u0000Uyb,\u000f\u000b\u0014\u001f\"w\u0018Tk\u0019\u007f=IR\u0016\u0015z>Jj\u0016\u001ab.\r\fVAuqr";
      k[63] = "\u000b}M\u0017)ZSyF\u0010T*,M}-3\u0018\u0000>\\\u0016k\u001c\u000b9";
      k[64] = "@\u0000Q\u0004X\u0014O\u0006J@h\n@\u000eLQ/\u001a)ZC\fU\u0014X\n^]\u0001t@\u0000Q\u0004X\u0014O\u0006J@h";
      k[65] = "UKe\u001c\nBG\bq]x^;HcK\u001cZE\u000bgK\u001b?";
      k[66] = "\u001dqE,6TCyY'T[\u001ek@\"8iO*\u001f~l>IiG!1@\nmG&TQ\u001e&^7d\u0002J/PE";
      k[67] = "!y\bW\u0013i;l\u0014\u001dqh)k\"[\u000bn.v\nG\rvDs\u0001C\u001c~ k\u0002\u001dJ\u0007!f\fM\u001fc5mQYq";
      k[68] = "[\u0001Sld\u000fMG\rk\u0003Z@U5~n\u0006XK\u0005-:\u000fV9";
      k[69] = "s\u001a\u0015\n!|cB\u001c\u0005D.t\u0004!\u0016> \u007f\u0017zP:&}\u001d\u0004\u0013>&zx";
      k[70] = "NxhG\u0017J\u0004~*SsCS:5D\u001fq\u0003\u007fi\u0019J&^&'\u0018K[R#$\u001bs";
      k[71] = "\u001eU2#:\u0015\u000f\u0001n]ɆxI\u0007n=4\u0019\u0019\u000ek!";
      k[72] = "i3U\\F7h?\u0013K ;?1$W\\5.,\u0004J hm-\tWO&<$\r1";
      k[73] = "1TPGt\u00182\u0005\u000bJ\u0006\u000bmPSYQ\\3\u0007\u000b58]<MOM\u007f\u0017e^";
      k[74] = "2\u001d\u0012Ss}#IN-ō\u0010%\u001f\u000fBda&S\u001d\u0017";
      k[75] = ":\u0013G[)(+G\u001b%ɐEmA\u001bE'$=H\u001eY";
      k[76] = "t\\\u0001\u0013gSs\u0003\u0000IYDr\u001d\u0016\u0014\")4\n\u0018\u00004Hr[D\u0002Y\u0019yPB\u0010(Id\u0001\u0016p";
      k[77] = "VY&<l\u0014\u001bE{'\u0003G\u0010Bs*x*VU}>nK\u0010\u0004!<\u0003\u001a\u001b\u000f'.rJ\u0006^sN";
      k[78] = "C+1DFp\u0018`q^!l\u001fk<#\u001e`\u0015k-BX1Ii@";
      k[79] = "J)\u0018aI\u0007_+\u0019~p]H5!e\u0014ACI\u001fl\u0002\u0007\u00164\u0013i\u0001\u0004.";
      k[80] = "`3@\u0003UZvu\u001e\u00042\bpdG\u00182\u0012#6B\u001a^X%tV~]\u000f,uTN\u000e[%{&";
      k[81] = ".|iq-*>ro\u007fJ0#zd{6'4Nh|6+(z~\u000001.l5m()/r\u0005o'{0g5<sr>\u0015";
      k[82] = "\f\u0004P\rJ+\u001dP\fsѬF\u0004EB\u001d\u000bz\u001dPT\u0002";
      k[83] = "\u0016\u0002e-F\"D\u001e76!;\u0018\u0004 &@6\u0004bc%F \u0012\u0003%t\u001a\"\u007fR.\u007f\u001c0\u000e\u00023.HP";
      k[84] = ";%D@\u0012@v9\u0019[}\u001bi?\u0018U\u0011)9\u007fG\r}\u0014f,\u0018W@\u0004>%\u00172";
      k[85] = "\b<p\u001b\u0007\tSw0\u0001`\u0013PwG\u0011\u0010\u000f9<sL]\u0013Hln\u001d\ts";
      k[86] = "P?\u0010x-a\u0002#BcJrE2Ss6tC_\u0018*;t^%Ca{n9";
      k[87] = "<-\u001a41\u000f9}E1M>\u0011^2J&B8n\t:#\u0012gk";
      k[88] = "C\u0012b|c\u007fRF>\u0002\u0558\u0012\u0014@>bmsDI;~";
      k[89] = "D\f`H D\u0016\u00102SGL@\t>T*wCl5\u0012x\\G\u0013iI7H-\\+\u001azV\\\f6K.6";
      k[90] = ")\u0001:E$6dVk\u001c\\\u0016\u0018tV\u0004e h@,I2q1";
      k[91] = "\n\u0010suo\u001e\u001bD/\u000bGs[I/yqM\u0016Urb\u001eC\u0016\u001f.ko\u0013\u000bNz\u000b";
      k[92] = "\u0011@\n][6\u0000\u0014V#Ѐ[F\u0012VCU:\u0016\u001bS_";
      k[93] = "tz=uG,}1$u=r{|\u000f>Xzl[:-V~m\u0000%<Lmn{,%L,\u0016<y$]{yr(-Y\u001d";
      k[94] = "QDWR\u0000\u0002TL\u000fE|\u000bP_5P\u0018\rAB\b[9\r[J\u0000P\u0006dP\u0018\u0014\u0004\u001d\u0006AZ\u0015Y|";
      k[95] = "r\\zt<r @(o[iwPC)1gkQ\"o`;i<sdk={M#y:i\u001b";
      k[96] = "y@c<jOh\u0014?BԈ\".\u0012?\"dC~\u001b:>";
      k[97] = "l\"s\u00190\u00012*o\u0012R\u000eo8v\u0017><>y)Jck8:q\u00147\u0015{>q\u0013R\u0004ouh\u0002bW;|fp";
      k[98] = "\u0014r!@\u0004YS8xS|OK'u\\+\u001a\u001bv-0\u0012GO#sZLOS(";
      k[99] = "pg$u9X~{2`^\bca\u0018m;\n@z$I8\u001boa/\u0004![p~`~&\u0004q$^> \u0000jx }$\u0000m\u001d";
      k[100] = "c[7|xE{Xi*\u0001DjH2vmv8\u0005l)\u0001\u0011u\u0004oqpAhU;\u0011";
      k[101] = "*\n7iJ_:\u00041g-D'\u00057^JC+\r:sDC+\u0004=\u0018F\u0002%\u001d'hCRz\u0018[\"SX.\u0006%aWX)c;x_\u0004r\u001e7}\\\u0007J\f6)SMz_b ]?";
      k[102] = "\u0018{e\t\u0004LE{x\b<\u0005y\"i\u0010XL\u0007am\u0010_)Cfp\u0013YW\u0000bp\u0014<";
      k[103] = "?+\u0005\u0004\u0004Y.\u007fYz˵48t\\\u0018\u0012Fjh\u000e\u0003";
      k[104] = ")\u0006yu\r\r{\u001a+nj\u0005-\u0003'i\u0007\u007f\u007f\f'g\u0007\u001e9]{ejO2V}w\u001b\u001f/\u0007)\u0017";
      k[105] = "LVzL6EI\u0006%IJjn1Ss\fz'\u0000(]4IW\u0005x\u00021";
      k[106] = "U'\u0012x@\u0012De\u0013%!\u0011CR\u0013 L\u0016T\u001cS?F\u0014]b\u0010;F\u00138,\u001bq\u001c\u0010I|\u0006 Hp";
      k[107] = "yOfQ4\u0004dN-\u000b_\u0000s1bX8\u0017jLa\tc\u001a";
      k[108] = ">~\u007fBU\u0019(8!E2N.:WXT]\u0003+xPR]C;zBS^%{!U\f!";
      k[109] = ".68un#;= a\u0007)3+\u000f~n>>6+\u007f\u00076`j$`k|f(0\u0004";
      k[110] = "\u0012w\rYzo\u0017\u007fUN\u0006g\u0019vIM\u0006u\u0012/T[a5G,\r6";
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
               var12 = D(743905357392959L, 0L);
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
               var23 = D(743905357392959L, 0L);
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
               var23 = D(743905357392959L, 0L);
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
         if (var8 != 'B' && var8 != 'A' && var8 != 214 && var8 != 231) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AEAE70" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
