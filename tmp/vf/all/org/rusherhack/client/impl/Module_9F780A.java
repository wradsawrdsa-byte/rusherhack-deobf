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
import net.minecraft.class_1657;
import net.minecraft.class_3965;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_9F780A extends ToggleableModule {
   private final BooleanSetting ǫ;
   private final BooleanSetting Ʉ;
   private final BooleanSetting ʗ;
   private final BooleanSetting Ӄ;
   public static class_3965 έ;
   private final BooleanSetting Ҩ;
   private final BooleanSetting Ҙ;
   private final BooleanSetting ɻ;
   private final BooleanSetting ɶ;
   private static final long a = C_D10D50.a(6920261634260224277L, 2187072131480255057L, MethodHandles.lookup().lookupClass()).a(25717569503012L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[172];
   private static final String[] i = new String[172];

   @Subscribe
   private void Ϝ(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9F780A.a J
      // 003: ldc2_w 109169669050207
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8696519853210510680
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -8698639300647643614
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // 020: bipush 2
      // 021: bipush 1
      // 022: dup
      // 023: pop2
      // 024: iload 4
      // 026: ifne 071
      // 029: if_icmpne 074
      // 02c: goto 03c
      // 02f: ldc2_w -8685198705599748006
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: aload 1
      // 03d: ldc2_w -8698316212784694508
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 046: iload 4
      // 048: ifne 0aa
      // 04b: goto 05b
      // 04e: ldc2_w -8685198705599748006
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: bipush 3
      // 05c: bipush 1
      // 05d: ishr
      // 05e: dup
      // 05f: dup
      // 060: pop2
      // 061: goto 071
      // 064: ldc2_w -8685198705599748006
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: if_icmpeq 075
      // 074: return
      // 075: aload 5
      // 077: iload 4
      // 079: ifne 0af
      // 07c: ldc2_w -8687066002701143105
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: getfield org/rusherhack/client/impl/Module_9F780A.Ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 085: ldc2_w -8696644361459074133
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08e: checkcast java/lang/Boolean
      // 091: ldc2_w -8700210494811189628
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 09a: goto 0aa
      // 09d: ldc2_w -8685198705599748006
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: ifeq 257
      // 0ad: aload 5
      // 0af: ldc2_w -8700030470975606518
      // 0b2: lload 2
      // 0b3: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: dup
      // 0b9: astore 1
      // 0ba: iload 4
      // 0bc: ifne 0d3
      // 0bf: ifnull 257
      // 0c2: goto 0d2
      // 0c5: ldc2_w -8685198705599748006
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: aload 1
      // 0d3: ldc2_w -8685325169058437761
      // 0d6: lload 2
      // 0d7: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w -8685804710173101375
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0e7: astore 0
      // 0e8: ldc2_w -8699076952103333448
      // 0eb: lload 2
      // 0ec: invokedynamic e (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w -8697102486079966422
      // 0f4: lload 2
      // 0f5: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_188B1C; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: dup
      // 0fb: astore 6
      // 0fd: aload 0
      // 0fe: ldc2_w -8700910435898650652
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/String
      // 107: invokevirtual org/rusherhack/client/impl/C_188B1C.isFriend (Ljava/lang/String;)Z
      // 10a: iload 4
      // 10c: ifne 21b
      // 10f: ifeq 1c7
      // 112: goto 122
      // 115: ldc2_w -8685198705599748006
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast net/minecraft/class_151
      // 11e: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 121: athrow
      // 122: aload 5
      // 124: aload 6
      // 126: aload 0
      // 127: ldc2_w -8697178611920065862
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/String
      // 130: invokevirtual org/rusherhack/client/impl/C_188B1C.removeFriend (Ljava/lang/String;)V
      // 133: iload 4
      // 135: ifne 18b
      // 138: goto 148
      // 13b: ldc2_w -8685198705599748006
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: ldc2_w -8697674877884163123
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getfield org/rusherhack/client/impl/Module_9F780A.ʗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 151: ldc2_w -8696644361459074133
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15a: checkcast java/lang/Boolean
      // 15d: ldc2_w -8700210494811189628
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 166: ifeq 257
      // 169: goto 179
      // 16c: ldc2_w -8685198705599748006
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: checkcast net/minecraft/class_151
      // 175: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 178: athrow
      // 179: aload 5
      // 17b: goto 18b
      // 17e: ldc2_w -8685198705599748006
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: checkcast net/minecraft/class_151
      // 187: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18a: athrow
      // 18b: ldc2_w -8685712215202617575
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 194: aload 0
      // 195: sipush 24818
      // 198: ldc2_w 2396161591370020897
      // 19b: lload 2
      // 19c: lxor
      // 19d: pop2
      // 19e: pop
      // 19f: ldc "Removed "
      // 1a1: swap
      // 1a2: sipush 25545
      // 1a5: ldc2_w 1650334155790809874
      // 1a8: lload 2
      // 1a9: lxor
      // 1aa: pop2
      // 1ab: pop
      // 1ac: ldc " from your friends list"
      // 1ae: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 1b3: ldc2_w -8686382566269676679
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast java/lang/String
      // 1bc: checkcast org/rusherhack/core/notification/NotificationType
      // 1bf: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 1c2: iload 4
      // 1c4: ifeq 257
      // 1c7: aload 6
      // 1c9: aload 0
      // 1ca: ldc2_w -8697050102751954530
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: checkcast java/lang/String
      // 1d3: invokevirtual org/rusherhack/client/impl/C_188B1C.addFriend (Ljava/lang/String;)V
      // 1d6: aload 5
      // 1d8: iload 4
      // 1da: ifne 220
      // 1dd: goto 1ed
      // 1e0: ldc2_w -8685198705599748006
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast net/minecraft/class_151
      // 1e9: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ec: athrow
      // 1ed: ldc2_w -8697674877884163123
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: getfield org/rusherhack/client/impl/Module_9F780A.ʗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f6: ldc2_w -8696644361459074133
      // 1f9: lload 2
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ff: checkcast java/lang/Boolean
      // 202: ldc2_w -8700210494811189628
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20b: goto 21b
      // 20e: ldc2_w -8685198705599748006
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: checkcast net/minecraft/class_151
      // 217: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21a: athrow
      // 21b: ifeq 257
      // 21e: aload 5
      // 220: ldc2_w -8685712215202617575
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 229: aload 0
      // 22a: sipush 1931
      // 22d: ldc2_w 677071428749139777
      // 230: lload 2
      // 231: lxor
      // 232: pop2
      // 233: pop
      // 234: ldc "Added "
      // 236: swap
      // 237: sipush 17597
      // 23a: ldc2_w 6457256059627035757
      // 23d: lload 2
      // 23e: lxor
      // 23f: pop2
      // 240: pop
      // 241: ldc " to your friends list"
      // 243: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 248: ldc2_w -8686382566269676679
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast java/lang/String
      // 251: checkcast org/rusherhack/core/notification/NotificationType
      // 254: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 257: ldc2_w -8684135945928907427
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 260: ldc2_w -8686915481490358609
      // 263: lload 2
      // 264: pop2
      // 265: pop2
      // 266: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 269: ifnull 509
      // 26c: ldc2_w -8686091915132519484
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: getstatic org/rusherhack/client/impl/C_A63448.ƈ [I
      // 275: ldc2_w -8684135945928907427
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 27e: ldc2_w -8686915481490358609
      // 281: lload 2
      // 282: pop2
      // 283: pop2
      // 284: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 287: ldc2_w -8684845341127603688
      // 28a: lload 2
      // 28b: pop2
      // 28c: pop2
      // 28d: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 290: ldc2_w -8686756257768473430
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: invokevirtual java/lang/Enum.ordinal ()I
      // 299: iaload
      // 29a: lookupswitch 623 2 1 39 2 225
      // 2b4: ldc2_w -8685198705599748006
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: checkcast net/minecraft/class_151
      // 2bd: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c0: athrow
      // 2c1: ldc2_w -8684135945928907427
      // 2c4: lload 2
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ca: goto 2da
      // 2cd: ldc2_w -8685198705599748006
      // 2d0: lload 2
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: checkcast net/minecraft/class_151
      // 2d6: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d9: athrow
      // 2da: bipush 0
      // 2db: ifne 378
      // 2de: ldc2_w -8686915481490358609
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 2e7: checkcast net/minecraft/class_3966
      // 2ea: ldc2_w -8697543557644682515
      // 2ed: lload 2
      // 2ee: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: astore 0
      // 2f4: aload 5
      // 2f6: iload 4
      // 2f8: ifne 50b
      // 2fb: ldc2_w -8684334748171892865
      // 2fe: lload 2
      // 2ff: pop2
      // 300: pop2
      // 301: getfield org/rusherhack/client/impl/Module_9F780A.Ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 304: ldc2_w -8696644361459074133
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 30d: checkcast java/lang/Boolean
      // 310: ldc2_w -8700210494811189628
      // 313: lload 2
      // 314: pop2
      // 315: pop2
      // 316: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 319: ifeq 509
      // 31c: goto 32c
      // 31f: ldc2_w -8685198705599748006
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: checkcast net/minecraft/class_151
      // 328: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32b: athrow
      // 32c: ldc2_w -8699776980854470090
      // 32f: lload 2
      // 330: pop2
      // 331: pop2
      // 332: getstatic net/minecraft/class_8942.field_60348 Lnet/minecraft/class_8942;
      // 335: ldc2_w -8699925245401292224
      // 338: lload 2
      // 339: pop2
      // 33a: pop2
      // 33b: checkcast net/minecraft/class_8942
      // 33e: invokestatic net/minecraft/class_11362.method_71458 (Lnet/minecraft/class_8942;)Lnet/minecraft/class_11362;
      // 341: astore 6
      // 343: aload 0
      // 344: aload 6
      // 346: dup_x1
      // 347: ldc2_w -8696901130178239460
      // 34a: lload 2
      // 34b: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: ldc2_w -8697373935740942960
      // 353: lload 2
      // 354: pop2
      // 355: pop2
      // 356: invokevirtual net/minecraft/class_11362.method_71475 ()Lnet/minecraft/class_2487;
      // 359: ldc2_w -8698744910339620874
      // 35c: lload 2
      // 35d: pop2
      // 35e: pop2
      // 35f: invokeinterface net/minecraft/class_2520.method_68658 ()Ljava/util/Optional; 1
      // 364: dup
      // 365: pop
      // 366: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 36b: ldc2_w -8686621277406632637
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: checkcast java/util/function/Consumer
      // 374: invokevirtual java/util/Optional.ifPresent (Ljava/util/function/Consumer;)V
      // 377: return
      // 378: goto 2da
      // 37b: aload 5
      // 37d: ldc2_w -8687005011513468629
      // 380: lload 2
      // 381: pop2
      // 382: pop2
      // 383: getfield org/rusherhack/client/impl/Module_9F780A.ɻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 386: ldc2_w -8696644361459074133
      // 389: lload 2
      // 38a: pop2
      // 38b: pop2
      // 38c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 38f: checkcast java/lang/Boolean
      // 392: ldc2_w -8700210494811189628
      // 395: lload 2
      // 396: pop2
      // 397: pop2
      // 398: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 39b: iload 4
      // 39d: ifne 42e
      // 3a0: ifeq 3f9
      // 3a3: goto 3b3
      // 3a6: ldc2_w -8685198705599748006
      // 3a9: lload 2
      // 3aa: pop2
      // 3ab: pop2
      // 3ac: checkcast net/minecraft/class_151
      // 3af: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b2: athrow
      // 3b3: ldc2_w -8684135945928907427
      // 3b6: lload 2
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3bc: ldc2_w -8686915481490358609
      // 3bf: lload 2
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 3c5: checkcast net/minecraft/class_3965
      // 3c8: ldc2_w -8684253990636956665
      // 3cb: lload 2
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 3d1: dup
      // 3d2: astore 0
      // 3d3: bipush 1
      // 3d4: dup
      // 3d5: pop2
      // 3d6: bipush 4
      // 3d7: bipush 5
      // 3d8: ixor
      // 3d9: dup
      // 3da: dup_x1
      // 3db: dup
      // 3dc: pop2
      // 3dd: ldc2_w -8686693282911454783
      // 3e0: lload 2
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 3e6: ldc2_w -8698014062903243694
      // 3e9: lload 2
      // 3ea: invokedynamic w (Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: ldc2_w -8686410099379934466
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: putstatic org/rusherhack/client/impl/Module_9F780A.έ Lnet/minecraft/class_3965;
      // 3f8: return
      // 3f9: aload 5
      // 3fb: iload 4
      // 3fd: ifne 50b
      // 400: ldc2_w -8685170232668431321
      // 403: lload 2
      // 404: pop2
      // 405: pop2
      // 406: getfield org/rusherhack/client/impl/Module_9F780A.ɶ Lorg/rusherhack/core/setting/BooleanSetting;
      // 409: ldc2_w -8696644361459074133
      // 40c: lload 2
      // 40d: pop2
      // 40e: pop2
      // 40f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 412: checkcast java/lang/Boolean
      // 415: ldc2_w -8700210494811189628
      // 418: lload 2
      // 419: pop2
      // 41a: pop2
      // 41b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 41e: goto 42e
      // 421: ldc2_w -8685198705599748006
      // 424: lload 2
      // 425: pop2
      // 426: pop2
      // 427: checkcast net/minecraft/class_151
      // 42a: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42d: athrow
      // 42e: ifeq 509
      // 431: ldc2_w -8684135945928907427
      // 434: lload 2
      // 435: pop2
      // 436: pop2
      // 437: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 43a: ldc2_w -8686915481490358609
      // 43d: lload 2
      // 43e: pop2
      // 43f: pop2
      // 440: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 443: checkcast net/minecraft/class_3965
      // 446: ldc2_w -8684253990636956665
      // 449: lload 2
      // 44a: pop2
      // 44b: pop2
      // 44c: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 44f: astore 0
      // 450: ldc2_w -8684135945928907427
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 459: ldc2_w -8696864970239453473
      // 45c: lload 2
      // 45d: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: aload 0
      // 463: ldc2_w -8697733213127664692
      // 466: lload 2
      // 467: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: dup
      // 46d: astore 6
      // 46f: dup
      // 470: ldc2_w -8698237649641602250
      // 473: lload 2
      // 474: invokedynamic á (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ldc2_w -8698359771964614328
      // 47c: lload 2
      // 47d: pop2
      // 47e: pop2
      // 47f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 482: ldc2_w -8684163216048246402
      // 485: lload 2
      // 486: pop2
      // 487: pop2
      // 488: checkcast java/lang/String
      // 48b: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 48e: ldc2_w -8686122604360507134
      // 491: lload 2
      // 492: invokedynamic á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: ifeq 508
      // 49a: ldc2_w -8684135945928907427
      // 49d: lload 2
      // 49e: pop2
      // 49f: pop2
      // 4a0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a3: ldc2_w -8696864970239453473
      // 4a6: lload 2
      // 4a7: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ac: aload 0
      // 4ad: ldc2_w -8699592029397538398
      // 4b0: lload 2
      // 4b1: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: ldc2_w -8684135945928907427
      // 4b9: lload 2
      // 4ba: pop2
      // 4bb: pop2
      // 4bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4bf: ldc2_w -8696864970239453473
      // 4c2: lload 2
      // 4c3: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: ldc2_w -8700270351909324603
      // 4cb: lload 2
      // 4cc: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_5455; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: ldc2_w -8698608686384116820
      // 4d4: lload 2
      // 4d5: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2487; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4da: ldc2_w -8698744910339620874
      // 4dd: lload 2
      // 4de: pop2
      // 4df: pop2
      // 4e0: invokeinterface net/minecraft/class_2520.method_68658 ()Ljava/util/Optional; 1
      // 4e5: dup
      // 4e6: pop
      // 4e7: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 4ec: ldc2_w -8686621277406632637
      // 4ef: lload 2
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: checkcast java/util/function/Consumer
      // 4f5: invokevirtual java/util/Optional.ifPresent (Ljava/util/function/Consumer;)V
      // 4f8: goto 508
      // 4fb: ldc2_w -8685198705599748006
      // 4fe: lload 2
      // 4ff: pop2
      // 500: pop2
      // 501: checkcast net/minecraft/class_151
      // 504: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 507: athrow
      // 508: return
      // 509: aload 5
      // 50b: ldc2_w -8686290883108333934
      // 50e: lload 2
      // 50f: pop2
      // 510: pop2
      // 511: invokevirtual org/rusherhack/client/impl/Module_9F780A.ƌ ()V
      // 514: return
   }

   private void ƌ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9F780A.a J
      // 003: ldc2_w 124602990622671
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -9056280381021640
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 014: aconst_null
      // 015: astore 0
      // 016: istore 3
      // 017: aload 4
      // 019: ldc2_w -11921398773010143
      // 01c: lload 1
      // 01d: pop2
      // 01e: pop2
      // 01f: getfield org/rusherhack/client/impl/Module_9F780A.Ʉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 022: ldc2_w -9215973874367685
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02b: checkcast java/lang/Boolean
      // 02e: ldc2_w -12746913212189164
      // 031: lload 1
      // 032: pop2
      // 033: pop2
      // 034: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 037: iload 3
      // 038: ifne 0be
      // 03b: ifeq 09e
      // 03e: goto 04e
      // 041: ldc2_w -6777585318162230
      // 044: lload 1
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: ldc2_w -5679770816569907
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w -7794538719699188
      // 05a: lload 1
      // 05b: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w -9271819839399050
      // 063: lload 1
      // 064: invokedynamic á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: iload 3
      // 06a: ifne 0be
      // 06d: goto 07d
      // 070: ldc2_w -6777585318162230
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: ifne 09e
      // 080: goto 090
      // 083: ldc2_w -6777585318162230
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: ldc2_w -12714389098701710
      // 093: lload 1
      // 094: invokedynamic e (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: dup
      // 09a: astore 0
      // 09b: goto 191
      // 09e: aload 4
      // 0a0: ldc2_w -7524269070538316
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield org/rusherhack/client/impl/Module_9F780A.ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a9: ldc2_w -9215973874367685
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b2: checkcast java/lang/Boolean
      // 0b5: ldc2_w -12746913212189164
      // 0b8: lload 1
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0be: iload 3
      // 0bf: ifne 105
      // 0c2: ifeq 190
      // 0c5: goto 0d5
      // 0c8: ldc2_w -6777585318162230
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: aload 4
      // 0d7: ldc2_w -12394478589495503
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/Module_9F780A.Ҙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e0: ldc2_w -9215973874367685
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e9: checkcast java/lang/Boolean
      // 0ec: ldc2_w -12746913212189164
      // 0ef: lload 1
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f5: goto 105
      // 0f8: ldc2_w -6777585318162230
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: ifeq 186
      // 108: ldc2_w -5679770816569907
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 111: ldc2_w -8459107802905025
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 11a: iload 3
      // 11b: ifne 163
      // 11e: goto 12e
      // 121: ldc2_w -6777585318162230
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: ifnull 186
      // 131: goto 141
      // 134: ldc2_w -6777585318162230
      // 137: lload 1
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: ldc2_w -5679770816569907
      // 144: lload 1
      // 145: pop2
      // 146: pop2
      // 147: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14a: ldc2_w -8459107802905025
      // 14d: lload 1
      // 14e: pop2
      // 14f: pop2
      // 150: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 153: goto 163
      // 156: ldc2_w -6777585318162230
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast net/minecraft/class_151
      // 15f: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 162: athrow
      // 163: ldc2_w -6428619550985592
      // 166: lload 1
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 16c: ldc2_w -8090570195384365
      // 16f: lload 1
      // 170: pop2
      // 171: pop2
      // 172: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 175: if_acmpne 186
      // 178: return
      // 179: ldc2_w -6777585318162230
      // 17c: lload 1
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: ldc2_w -7039945225486482
      // 189: lload 1
      // 18a: invokedynamic e (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: astore 0
      // 190: aload 0
      // 191: ifnonnull 195
      // 194: return
      // 195: ldc2_w -5679770816569907
      // 198: lload 1
      // 199: pop2
      // 19a: pop2
      // 19b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19e: ldc2_w -7794538719699188
      // 1a1: lload 1
      // 1a2: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ldc2_w -6586103214779630
      // 1aa: lload 1
      // 1ab: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w -7130664331685880
      // 1b3: lload 1
      // 1b4: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 0
      // 1ba: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1bd: iload 3
      // 1be: ifne 265
      // 1c1: ifeq 23d
      // 1c4: goto 1d4
      // 1c7: ldc2_w -6777585318162230
      // 1ca: lload 1
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: checkcast net/minecraft/class_151
      // 1d0: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d3: athrow
      // 1d4: ldc2_w -5679770816569907
      // 1d7: lload 1
      // 1d8: pop2
      // 1d9: pop2
      // 1da: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1dd: ldc2_w -9505715139156443
      // 1e0: lload 1
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 1e6: ldc2_w -5679770816569907
      // 1e9: lload 1
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ef: ldc2_w -7794538719699188
      // 1f2: lload 1
      // 1f3: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w -11709115755508870
      // 1fb: lload 1
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 201: ldc2_w -8693521722682759
      // 204: lload 1
      // 205: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ldc2_w -5679770816569907
      // 20d: lload 1
      // 20e: pop2
      // 20f: pop2
      // 210: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 213: ldc2_w -7794538719699188
      // 216: lload 1
      // 217: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w -11709115755508870
      // 21f: lload 1
      // 220: pop2
      // 221: pop2
      // 222: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 225: ldc2_w -11965747148143449
      // 228: lload 1
      // 229: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: pop
      // 22f: return
      // 230: ldc2_w -6777585318162230
      // 233: lload 1
      // 234: pop2
      // 235: pop2
      // 236: checkcast net/minecraft/class_151
      // 239: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23c: athrow
      // 23d: ldc2_w -5679770816569907
      // 240: lload 1
      // 241: pop2
      // 242: pop2
      // 243: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 246: ldc2_w -7794538719699188
      // 249: lload 1
      // 24a: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ldc2_w -12659123415892581
      // 252: lload 1
      // 253: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w -7130664331685880
      // 25b: lload 1
      // 25c: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 0
      // 262: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 265: iload 3
      // 266: ifne 2fb
      // 269: ifeq 2e5
      // 26c: goto 27c
      // 26f: ldc2_w -6777585318162230
      // 272: lload 1
      // 273: pop2
      // 274: pop2
      // 275: checkcast net/minecraft/class_151
      // 278: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27b: athrow
      // 27c: ldc2_w -5679770816569907
      // 27f: lload 1
      // 280: pop2
      // 281: pop2
      // 282: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 285: ldc2_w -9505715139156443
      // 288: lload 1
      // 289: pop2
      // 28a: pop2
      // 28b: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 28e: ldc2_w -5679770816569907
      // 291: lload 1
      // 292: pop2
      // 293: pop2
      // 294: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 297: ldc2_w -7794538719699188
      // 29a: lload 1
      // 29b: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: ldc2_w -8887514720169863
      // 2a3: lload 1
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 2a9: ldc2_w -8693521722682759
      // 2ac: lload 1
      // 2ad: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: ldc2_w -5679770816569907
      // 2b5: lload 1
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2bb: ldc2_w -7794538719699188
      // 2be: lload 1
      // 2bf: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: ldc2_w -8887514720169863
      // 2c7: lload 1
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 2cd: ldc2_w -11965747148143449
      // 2d0: lload 1
      // 2d1: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: pop
      // 2d7: return
      // 2d8: ldc2_w -6777585318162230
      // 2db: lload 1
      // 2dc: pop2
      // 2dd: pop2
      // 2de: checkcast net/minecraft/class_151
      // 2e1: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e4: athrow
      // 2e5: aload 0
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: bipush 2
      // 2ea: bipush 5
      // 2eb: iand
      // 2ec: bipush 3
      // 2ed: bipush 1
      // 2ee: ishr
      // 2ef: dup_x1
      // 2f0: dup
      // 2f1: pop2
      // 2f2: ldc2_w -9855649573310229
      // 2f5: lload 1
      // 2f6: invokedynamic w (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: dup
      // 2fc: istore 5
      // 2fe: iload 3
      // 2ff: ifne 369
      // 302: bipush -1
      // 303: bipush 1
      // 304: dup
      // 305: pop2
      // 306: if_icmpne 35e
      // 309: goto 319
      // 30c: ldc2_w -6777585318162230
      // 30f: lload 1
      // 310: pop2
      // 311: pop2
      // 312: checkcast net/minecraft/class_151
      // 315: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 318: athrow
      // 319: aload 4
      // 31b: ldc2_w -12248974844241389
      // 31e: lload 1
      // 31f: pop2
      // 320: pop2
      // 321: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 324: aload 0
      // 325: ldc2_w -9839038699195754
      // 328: lload 1
      // 329: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: sipush 9992
      // 331: ldc2_w 926606352059418454
      // 334: lload 1
      // 335: lxor
      // 336: pop2
      // 337: pop
      // 338: ldc_w "Cannot find item: "
      // 33b: swap
      // 33c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 341: ldc2_w -7926321376138263
      // 344: lload 1
      // 345: pop2
      // 346: pop2
      // 347: checkcast java/lang/String
      // 34a: checkcast org/rusherhack/core/notification/NotificationType
      // 34d: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 350: return
      // 351: ldc2_w -6777585318162230
      // 354: lload 1
      // 355: pop2
      // 356: pop2
      // 357: checkcast net/minecraft/class_151
      // 35a: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35d: athrow
      // 35e: iload 5
      // 360: ldc2_w -10754907063597061
      // 363: lload 1
      // 364: pop2
      // 365: pop2
      // 366: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 369: istore 0
      // 36a: iload 5
      // 36c: iload 3
      // 36d: ifne 448
      // 370: iload 0
      // 371: if_icmpeq 41b
      // 374: goto 384
      // 377: ldc2_w -6777585318162230
      // 37a: lload 1
      // 37b: pop2
      // 37c: pop2
      // 37d: checkcast net/minecraft/class_151
      // 380: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 383: athrow
      // 384: ldc2_w -10514692116485081
      // 387: lload 1
      // 388: pop2
      // 389: pop2
      // 38a: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 38d: istore 6
      // 38f: iload 0
      // 390: ldc2_w -12900429601127219
      // 393: lload 1
      // 394: pop2
      // 395: pop2
      // 396: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 399: ldc2_w -5679770816569907
      // 39c: lload 1
      // 39d: pop2
      // 39e: pop2
      // 39f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a2: ldc2_w -9505715139156443
      // 3a5: lload 1
      // 3a6: pop2
      // 3a7: pop2
      // 3a8: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 3ab: ldc2_w -8146898894051072
      // 3ae: lload 1
      // 3af: pop2
      // 3b0: pop2
      // 3b1: invokevirtual net/minecraft/class_636.method_2927 ()V
      // 3b4: ldc2_w -5679770816569907
      // 3b7: lload 1
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3bd: ldc2_w -9505715139156443
      // 3c0: lload 1
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 3c6: ldc2_w -5679770816569907
      // 3c9: lload 1
      // 3ca: pop2
      // 3cb: pop2
      // 3cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3cf: ldc2_w -7794538719699188
      // 3d2: lload 1
      // 3d3: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: ldc2_w -11709115755508870
      // 3db: lload 1
      // 3dc: pop2
      // 3dd: pop2
      // 3de: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 3e1: ldc2_w -8693521722682759
      // 3e4: lload 1
      // 3e5: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: ldc2_w -5679770816569907
      // 3ed: lload 1
      // 3ee: pop2
      // 3ef: pop2
      // 3f0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f3: ldc2_w -7794538719699188
      // 3f6: lload 1
      // 3f7: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: ldc2_w -11709115755508870
      // 3ff: lload 1
      // 400: pop2
      // 401: pop2
      // 402: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 405: ldc2_w -11965747148143449
      // 408: lload 1
      // 409: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: iload 6
      // 410: ldc2_w -12900429601127219
      // 413: lload 1
      // 414: pop2
      // 415: pop2
      // 416: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 419: pop
      // 41a: return
      // 41b: ldc2_w -5679770816569907
      // 41e: lload 1
      // 41f: pop2
      // 420: pop2
      // 421: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 424: ldc2_w -7794538719699188
      // 427: lload 1
      // 428: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: ldc2_w -6286613149410097
      // 430: lload 1
      // 431: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: ldc2_w -6348107750750334
      // 439: lload 1
      // 43a: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: ldc2_w -10417718222372957
      // 442: lload 1
      // 443: invokedynamic á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: istore 6
      // 44a: iload 5
      // 44c: ldc2_w -10514692116485081
      // 44f: lload 1
      // 450: pop2
      // 451: pop2
      // 452: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 455: ldc2_w -13439469322816316
      // 458: lload 1
      // 459: pop2
      // 45a: pop2
      // 45b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 45e: ldc2_w -5679770816569907
      // 461: lload 1
      // 462: pop2
      // 463: pop2
      // 464: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 467: ldc2_w -9505715139156443
      // 46a: lload 1
      // 46b: pop2
      // 46c: pop2
      // 46d: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 470: ldc2_w -5679770816569907
      // 473: lload 1
      // 474: pop2
      // 475: pop2
      // 476: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 479: ldc2_w -7794538719699188
      // 47c: lload 1
      // 47d: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: ldc2_w -11709115755508870
      // 485: lload 1
      // 486: pop2
      // 487: pop2
      // 488: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 48b: ldc2_w -8693521722682759
      // 48e: lload 1
      // 48f: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: ldc2_w -5679770816569907
      // 497: lload 1
      // 498: pop2
      // 499: pop2
      // 49a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 49d: ldc2_w -7794538719699188
      // 4a0: lload 1
      // 4a1: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: ldc2_w -11709115755508870
      // 4a9: lload 1
      // 4aa: pop2
      // 4ab: pop2
      // 4ac: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 4af: ldc2_w -11965747148143449
      // 4b2: lload 1
      // 4b3: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: iload 5
      // 4ba: ldc2_w -10514692116485081
      // 4bd: lload 1
      // 4be: pop2
      // 4bf: pop2
      // 4c0: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 4c3: ldc2_w -13439469322816316
      // 4c6: lload 1
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 4cc: pop
      // 4cd: return
   }

   private class_1657 ρ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9F780A.a J
      // 003: ldc2_w 121635035057165
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 100.0
      // 00e: pop2
      // 00f: ldc2_w 298458837424694232
      // 012: lload 1
      // 013: pop2
      // 014: pop2
      // 015: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 018: ldc2_w 299997025185981967
      // 01b: lload 1
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w 299015604652500174
      // 024: lload 1
      // 025: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w 296562842662978516
      // 02d: lload 1
      // 02e: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 0
      // 034: ldc2_w 299997025185981967
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03d: ldc2_w 299015604652500174
      // 040: lload 1
      // 041: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: fconst_1
      // 047: ldc2_w 296341002855161770
      // 04a: lload 1
      // 04b: invokedynamic á (Ljava/lang/Object;FJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 100.0
      // 053: ldc2_w 298079483634351111
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 05c: astore 5
      // 05e: istore 3
      // 05f: aload 0
      // 060: aload 5
      // 062: ldc2_w 299223527915167718
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_243
      // 06b: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 06e: astore 6
      // 070: ldc2_w 299997025185981967
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 079: ldc2_w 299015604652500174
      // 07c: lload 1
      // 07d: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w 300178547314252386
      // 085: lload 1
      // 086: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 5
      // 08d: ldc2_w 293871424607068067
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: checkcast net/minecraft/class_243
      // 096: invokevirtual net/minecraft/class_238.method_18804 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 099: dconst_1
      // 09a: dup2
      // 09b: dup2_x2
      // 09c: ldc2_w 300283177806626962
      // 09f: lload 1
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual net/minecraft/class_238.method_1009 (DDD)Lnet/minecraft/class_238;
      // 0a5: astore 5
      // 0a7: ldc2_w 299997025185981967
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b0: ldc2_w 299015604652500174
      // 0b3: lload 1
      // 0b4: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: aload 6
      // 0bc: aload 5
      // 0be: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_9F780A.lambda$findFriend$0 (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 0c3: ldc2_w 100.0
      // 0c6: ldc2_w 298742418117185488
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokestatic net/minecraft/class_3532.method_33723 (D)D
      // 0cf: ldc2_w 294627972762778147
      // 0d2: lload 1
      // 0d3: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)Lnet/minecraft/class_3966; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dup
      // 0d9: astore 0
      // 0da: iload 3
      // 0db: ifeq 0f2
      // 0de: ifnull 166
      // 0e1: goto 0f1
      // 0e4: ldc2_w 298913374125550344
      // 0e7: lload 1
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: iload 3
      // 0f3: ifeq 12c
      // 0f6: ldc2_w 297300115157152133
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual net/minecraft/class_3966.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 0ff: ldc2_w 295497728046446157
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: getstatic net/minecraft/class_239$class_240.field_1331 Lnet/minecraft/class_239$class_240;
      // 108: if_acmpne 166
      // 10b: goto 11b
      // 10e: ldc2_w 298913374125550344
      // 111: lload 1
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: aload 0
      // 11c: goto 12c
      // 11f: ldc2_w 298913374125550344
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: ldc2_w 296696465668929983
      // 12f: lload 1
      // 130: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_9F780A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: dup
      // 136: astore 0
      // 137: iload 3
      // 138: ifeq 162
      // 13b: instanceof net/minecraft/class_1657
      // 13e: ifeq 166
      // 141: goto 151
      // 144: ldc2_w 298913374125550344
      // 147: lload 1
      // 148: pop2
      // 149: pop2
      // 14a: checkcast net/minecraft/class_151
      // 14d: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 150: athrow
      // 151: aload 0
      // 152: goto 162
      // 155: ldc2_w 298913374125550344
      // 158: lload 1
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: checkcast net/minecraft/class_1657
      // 165: areturn
      // 166: aconst_null
      // 167: areturn
   }

   public Module_9F780A() {
      long var1 = a ^ 47900121507515L;
      int var10009 = 186;
      long var10010 = 4872151408693555601L ^ var1;
      short var77 = 1979;
      long var10011 = 5699087284780054157L ^ var1;
      String var78 = C_1F2043.ӭ("Actions for middle clicking");
      var10011 = -5863254424480279051L;
      super("MiddleClick", var78, ModuleCategory.PLAYER);
      short var91 = 24702;
      long var10012 = 5898216009872200013L ^ var1;
      var10012 = -5862956724398603412L;
      String var92 = "Friend";
      short var102 = 5352;
      long var10013 = 8326352774900655571L ^ var1;
      var10013 = -5862387802973635908L;
      String var103 = C_1F2043.ӭ("<enc:41cf885f>");
      int var108 = 4 ^ 5;
      int var10015 = 4 ^ 5;
      long var10014 = -5862783947292951523L;
      this.Ӄ = new BooleanSetting(var92, var103, Boolean.valueOf((boolean)var108));
      short var79 = 16256;
      var10011 = 8692803057873260208L ^ var1;
      var10011 = -5862956724398603412L;
      String var80 = "Notification";
      int var95 = 5 >> 3;
      boolean var109 = true;
      var10012 = -5862783947292951523L;
      this.ʗ = new BooleanSetting(var80, Boolean.valueOf((boolean)var95));
      var10009 = (short)5438;
      var10010 = 5767333795528057879L ^ var1;
      var10010 = -5862387802973635908L;
      String var67 = C_1F2043.ӭ("<enc:24037ea>");
      short var83 = 31075;
      var10011 = 9146728859651033174L ^ var1;
      var10011 = -5862956724398603412L;
      String var84 = "Throws an Ender Pearl";
      int var98 = 3 ^ 3;
      boolean var110 = true;
      var10012 = -5862783947292951523L;
      this.Ʉ = new BooleanSetting(var67, var84, Boolean.valueOf((boolean)var98));
      int var10008 = 1320;
      long var68 = 2232721287562802198L ^ var1;
      long var69 = -5862387802973635908L;
      String var57 = C_1F2043.ӭ("<enc:3072b38f>");
      var10009 = (short)3571;
      var10010 = 3706858418376391887L ^ var1;
      var10010 = -5862956724398603412L;
      String var71 = "Uses a firework rocket";
      int var87 = 3 ^ 3;
      boolean var106 = true;
      var10011 = -5862783947292951523L;
      this.ǫ = new BooleanSetting(var57, var71, Boolean.valueOf((boolean)var87));
      int var10007 = 22272;
      long var58 = 3619784735278360114L ^ var1;
      long var59 = -5862387802973635908L;
      String var48 = C_1F2043.ӭ("<enc:623f27a9>");
      var10008 = (short)5506;
      long var72 = 6099778800484295866L ^ var1;
      long var73 = -5862956724398603412L;
      String var61 = "Don't use a firework if looking at a block";
      var10009 = 2 ^ 3;
      int var100 = 2 ^ 3;
      var10010 = -5862783947292951523L;
      this.Ҙ = new BooleanSetting(var48, var61, Boolean.valueOf((boolean)var10009));
      short var10006 = 29380;
      long var49 = 4738842284756812793L ^ var1;
      long var50 = -5862387802973635908L;
      String var42 = C_1F2043.ӭ("<enc:58d1340e>");
      var10007 = (short)32685;
      long var62 = 2712721738426142356L ^ var1;
      long var63 = -5862956724398603412L;
      String var52 = "Prints entity data to chat";
      var10008 = 3 >> 2;
      boolean var89 = true;
      long var75 = -5862783947292951523L;
      this.Ҩ = new BooleanSetting(var42, var52, Boolean.valueOf((boolean)var10008));
      int var10005 = 25889;
      long var43 = 5209673897413432336L ^ var1;
      long var44 = -5862387802973635908L;
      String var21 = C_1F2043.ӭ("<enc:3f6f5e03>");
      var10006 = 15930;
      long var53 = 8972784835588493074L ^ var1;
      long var54 = -5862956724398603412L;
      String var46 = "Prints block data to chat";
      var10007 = 2 & 5;
      boolean var76 = true;
      long var65 = -5862783947292951523L;
      this.ɶ = new BooleanSetting(var21, var46, Boolean.valueOf((boolean)var10007));
      short var10004 = 30404;
      long var22 = 749445288919910398L ^ var1;
      long var23 = -5862387802973635908L;
      String var19 = C_1F2043.ӭ("<enc:438fc55e>");
      var10005 = 5 >> 3;
      boolean var56 = true;
      long var47 = -5862783947292951523L;
      BooleanSetting var10002 = new BooleanSetting(var19, Boolean.valueOf((boolean)var10005));
      int var10003 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var20 = -5867685874881239274L;
      this.ɻ = var10002.setHidden((boolean)var10003);
      long var10001 = -5867875354049283904L;
      BooleanSetting var10000 = this.ǫ;
      var10003 = 3 >> 1;
      Setting[] var4 = new Setting[3 >> 1];
      int var10 = 1;
      var10 = 2 & 5;
      int var26 = 1;
      long var27 = -5861525579983264187L;
      var4[var10] = this.Ҙ;
      d<"á">(var10000, var4, -5862280169167469105L, var1);
      var10001 = -5866748142992352677L;
      var10000 = this.Ӄ;
      var10 = 5 >> 2;
      Setting[] var6 = new Setting[5 >> 2];
      int var13 = 1;
      var13 = 3 >> 2;
      var26 = (boolean)1;
      long var29 = -5859202779901185495L;
      var6[var13] = this.ʗ;
      d<"á">(var10000, var6, -5862280169167469105L, var1);
      int var7 = (int)f;
      int var15 = 1;
      Setting[] var8 = new Setting[var7];
      var15 = (boolean)1;
      var15 = 3 >> 2;
      var26 = (boolean)1;
      long var31 = -5866748142992352677L;
      var8[var15] = this.Ӄ;
      var15 = 3 >> 1;
      var26 = 3 >> 1;
      long var33 = -5863124525265395627L;
      var8[var15] = this.Ʉ;
      boolean var34 = true;
      long var35 = -5867875354049283904L;
      var8[2] = this.ǫ;
      var34 = true;
      long var37 = -5863894159772864869L;
      var8[3] = this.Ҩ;
      var34 = true;
      long var39 = -5864712099977857597L;
      var8[4] = this.ɶ;
      var34 = true;
      long var41 = -5866565042327932721L;
      var8[5] = this.ɻ;
      d<"á">(this, var8, -5860087176383752528L, var1);
   }

   @Subscribe
   private void ĳ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9F780A.a J
      // 003: ldc2_w 95032275193261
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4214121902374280584
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -4214318307736888359
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_9F780A.ɻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -4198088073033369255
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -4201698460644275082
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifeq 114
      // 039: ldc2_w -4214919353875912692
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getstatic org/rusherhack/client/impl/Module_9F780A.έ Lnet/minecraft/class_3965;
      // 042: iload 4
      // 044: ifeq 073
      // 047: goto 057
      // 04a: ldc2_w -4213736547396998488
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: ifnull 114
      // 05a: goto 06a
      // 05d: ldc2_w -4213736547396998488
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: ldc2_w -4214919353875912692
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: getstatic org/rusherhack/client/impl/Module_9F780A.έ Lnet/minecraft/class_3965;
      // 073: ldc2_w -4213951612399179086
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 07c: astore 0
      // 07d: aload 1
      // 07e: dup
      // 07f: ldc2_w -4214757141565912159
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 088: aload 1
      // 089: dup_x2
      // 08a: ldc2_w -4200403738406075683
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 093: ldc2_w -4199576876598850201
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_4587
      // 09c: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 0a1: ldc2_w -4214757141565912159
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 0aa: aload 0
      // 0ab: ldc2_w -4214641041797004701
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield net/minecraft/class_243.field_1352 D
      // 0b4: ldc2_w 0.1
      // 0b7: dsub
      // 0b8: aload 0
      // 0b9: ldc2_w -4199824430595409972
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield net/minecraft/class_243.field_1351 D
      // 0c2: ldc2_w 0.1
      // 0c5: dsub
      // 0c6: aload 0
      // 0c7: ldc2_w -4198790829739604761
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getfield net/minecraft/class_243.field_1350 D
      // 0d0: ldc2_w 0.1
      // 0d3: dsub
      // 0d4: ldc2_w 0.2
      // 0d7: dup2
      // 0d8: dup2_x2
      // 0d9: bipush 1
      // 0da: dup
      // 0db: pop2
      // 0dc: bipush 3
      // 0dd: bipush 5
      // 0de: iand
      // 0df: dup
      // 0e0: dup_x1
      // 0e1: dup
      // 0e2: pop2
      // 0e3: ldc2_w -4199292709384323158
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 0ec: ldc2_w -4212023393316017716
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual java/awt/Color.getRGB ()I
      // 0f5: ldc2_w -4200307022272534302
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 100: ldc2_w -4214757141565912159
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 109: ldc2_w -4197810337744233539
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 114: return
   }

   static {
      long var14 = a ^ 123597759956042L;
      b();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[21];
      int var10 = 0;
      String var9 = "\u0083Ê\u001e\u0094©°´ÈýÔv\rs×ûù1EÒ\u0017ä#ð\u0092X¤&£\f9Â7%#¹gòB.,wu\u0007q\nì¢¨×}u\u0019Ûõì\nÛ£LÏðúiRIæü\u0086\u0083¥]e\u009f°¹ÌP\u008bÖÊå\u001b(îì75f5¾nïª°s\u0000=j9G^)Û\u0093`\u0001\u0010+\u0002×ã·bPß\tÇ\u009dìêùB\u0093\u0003cÅÓKû£²Í¨[\u0096#!]2Cª9O\u0012ç8|³G=%ÙA\u0086\u0083î`ÔTÉ($\u008eÐÛ\u0080|ÑPÿ\u0007,\u0089¬\u001aÜZ\n\u0003Ø2\u009dÉhâÞìäý\u001f=Ü7c0\u0004\b\u001blK[ò\u0016¤h\u0082/\u009f\u0094É©\u00145\rÉ)Êj#Ù?\u0099\u001eô\u0097M\u0000H\u0013N7j³Û\u0010yb\b9²§¿Ë TÎB[¾Ìà\\³|î$\u009eó5Ðû]Z©w\u0088-ø\u0080³ý\u008bt\u000f\u0098y(UÉç¨ÂHüØ)G¥:Ãy§[Þ\u008c\\ê\f\u0085®Ñ\u0082þÛà\u00067\u0088ê?\u0084\u0005Á8\u001bÌh(-ÈP,í\u0083t§Bg§ú8ðyG]¨&Hþ\u001aUÙ\u000fò\u00adBeÕ\"0ha§î\bä¦Z\u0018a*õ\u008ayY\u000eÍ\u0017\u0094\u0098ór\u001b¢\u0093\u0086j°\u0094\b\u008d)» eiÖT\"×|\u0016{Ì[½Eç.÷\nÁ\u008bC\u0018\u009a\u0084$wçÄÑû}\u0017;\u0010@÷I²é\u008bKJw»\u0015mý0Ëè \u0098=5\u008b¥Xµ¨j\u0099G\u0007<\\¿å+äKký&C\u007füb\u0099\u000bÐ0ý, \u0089O\u0087\u008d\u000bÚ#âg\u0084Gz§¦$¢×N?\u0090D3w®\u0012GÊ\u0005R\u0096ì10]Ð\u009e\u007fà¨8L³c½Î,3#\u0099\u008aøÐÚâ\u0015{0!8\u0082Ó¥\u0090Â¨\u0091\u0099\u008fèn#\u0016qÏ·üö\u0088aÉÿ \u0094\u001cø\u0091ËÄNÒý\u008e}\u0005\u008cÇkb5 ¹\u001cÜ\u0003cý\u009cÆW*¹ÐÀÇ(¬Ø~R\u0018¿Zþ\tÀ13` \u007fE¨#-L\u0096\u001dÚ\u0016\u001e*ÝB\u0004&9\u0004ÖÙN\u0010`ê:L(ò\u001f\u008fØÜºEûéÿ`V\u0002*È\u001f^\u0086µ\u0098\u0097t\u0081¡;\u001c\u000fv\b¼Míò\u0084si?H¢L0¥È÷\\¨¾ÊÆÏ\r\u0090½ß¹\u001f×fT\u0013«p\u0089\u0093Ôã\u0093*iþ\u0004.\u000eg\u0004\u0014ÈK{,åF³ÖãKh\u0087Ú ²4#ÿ/Ü¶B5v\u0007ë²®\u00ad¥\"\u009aæ¯mqÚ¹¯¨w\u008bÃ·¢\u001c0=\u0095NtIû\u0018\n\u0002Á}ÛÁÙßp\u0087y\u0005û1ýs\u0002¦íM\u008d-eöï\u0080\r/Á\u0007å\fÉ\u0010ï,@Ë´\u000fÄ";
      int var11 = "\u0083Ê\u001e\u0094©°´ÈýÔv\rs×ûù1EÒ\u0017ä#ð\u0092X¤&£\f9Â7%#¹gòB.,wu\u0007q\nì¢¨×}u\u0019Ûõì\nÛ£LÏðúiRIæü\u0086\u0083¥]e\u009f°¹ÌP\u008bÖÊå\u001b(îì75f5¾nïª°s\u0000=j9G^)Û\u0093`\u0001\u0010+\u0002×ã·bPß\tÇ\u009dìêùB\u0093\u0003cÅÓKû£²Í¨[\u0096#!]2Cª9O\u0012ç8|³G=%ÙA\u0086\u0083î`ÔTÉ($\u008eÐÛ\u0080|ÑPÿ\u0007,\u0089¬\u001aÜZ\n\u0003Ø2\u009dÉhâÞìäý\u001f=Ü7c0\u0004\b\u001blK[ò\u0016¤h\u0082/\u009f\u0094É©\u00145\rÉ)Êj#Ù?\u0099\u001eô\u0097M\u0000H\u0013N7j³Û\u0010yb\b9²§¿Ë TÎB[¾Ìà\\³|î$\u009eó5Ðû]Z©w\u0088-ø\u0080³ý\u008bt\u000f\u0098y(UÉç¨ÂHüØ)G¥:Ãy§[Þ\u008c\\ê\f\u0085®Ñ\u0082þÛà\u00067\u0088ê?\u0084\u0005Á8\u001bÌh(-ÈP,í\u0083t§Bg§ú8ðyG]¨&Hþ\u001aUÙ\u000fò\u00adBeÕ\"0ha§î\bä¦Z\u0018a*õ\u008ayY\u000eÍ\u0017\u0094\u0098ór\u001b¢\u0093\u0086j°\u0094\b\u008d)» eiÖT\"×|\u0016{Ì[½Eç.÷\nÁ\u008bC\u0018\u009a\u0084$wçÄÑû}\u0017;\u0010@÷I²é\u008bKJw»\u0015mý0Ëè \u0098=5\u008b¥Xµ¨j\u0099G\u0007<\\¿å+äKký&C\u007füb\u0099\u000bÐ0ý, \u0089O\u0087\u008d\u000bÚ#âg\u0084Gz§¦$¢×N?\u0090D3w®\u0012GÊ\u0005R\u0096ì10]Ð\u009e\u007fà¨8L³c½Î,3#\u0099\u008aøÐÚâ\u0015{0!8\u0082Ó¥\u0090Â¨\u0091\u0099\u008fèn#\u0016qÏ·üö\u0088aÉÿ \u0094\u001cø\u0091ËÄNÒý\u008e}\u0005\u008cÇkb5 ¹\u001cÜ\u0003cý\u009cÆW*¹ÐÀÇ(¬Ø~R\u0018¿Zþ\tÀ13` \u007fE¨#-L\u0096\u001dÚ\u0016\u001e*ÝB\u0004&9\u0004ÖÙN\u0010`ê:L(ò\u001f\u008fØÜºEûéÿ`V\u0002*È\u001f^\u0086µ\u0098\u0097t\u0081¡;\u001c\u000fv\b¼Míò\u0084si?H¢L0¥È÷\\¨¾ÊÆÏ\r\u0090½ß¹\u001f×fT\u0013«p\u0089\u0093Ôã\u0093*iþ\u0004.\u000eg\u0004\u0014ÈK{,åF³ÖãKh\u0087Ú ²4#ÿ/Ü¶B5v\u0007ë²®\u00ad¥\"\u009aæ¯mqÚ¹¯¨w\u008bÃ·¢\u001c0=\u0095NtIû\u0018\n\u0002Á}ÛÁÙßp\u0087y\u0005û1ýs\u0002¦íM\u008d-eöï\u0080\r/Á\u0007å\fÉ\u0010ï,@Ë´\u000fÄ"
         .length();
      char var8 = 24;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new String[21];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4225697331854185398L;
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
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var31;
                     long var25 = 5505297785221292523L;
                     έ = null;
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var27;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "\u001eÃ\u0007H¿\u007f\u0091£yÁî¨:ùkÌ\u0010PøQÒ\u009e\u0086Æ]B©²d\u0088mºý";
                  var11 = "\u001eÃ\u0007H¿\u007f\u0091£yÁî¨:ùkÌ\u0010PøQÒ\u009e\u0086Æ]B©²d\u0088mºý".length();
                  var8 = 16;
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8079;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_9F780A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9F780A" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 51;
               case 1 -> 11;
               case 2 -> 25;
               case 3 -> 21;
               case 4 -> 52;
               case 5 -> 24;
               case 6 -> 4;
               case 7 -> 3;
               case 8 -> 15;
               case 9 -> 45;
               case 10 -> 40;
               case 11 -> 13;
               case 12 -> 37;
               case 13 -> 28;
               case 14 -> 41;
               case 15 -> 56;
               case 16 -> 58;
               case 17 -> 29;
               case 18 -> 43;
               case 19 -> 7;
               case 20 -> 62;
               case 21 -> 18;
               case 22 -> 46;
               case 23 -> 22;
               case 24 -> 26;
               case 25 -> 54;
               case 26 -> 9;
               case 27 -> 33;
               case 28 -> 57;
               case 29 -> 2;
               case 30 -> 34;
               case 31 -> 8;
               case 32 -> 50;
               case 33 -> 49;
               case 34 -> 53;
               case 35 -> 48;
               case 36 -> 39;
               case 37 -> 31;
               case 38 -> 1;
               case 39 -> 0;
               case 40 -> 32;
               case 41 -> 5;
               case 42 -> 35;
               case 43 -> 17;
               case 44 -> 30;
               case 45 -> 23;
               case 46 -> 60;
               case 47 -> 20;
               case 48 -> 12;
               case 49 -> 19;
               case 50 -> 38;
               case 51 -> 36;
               case 52 -> 55;
               case 53 -> 59;
               case 54 -> 6;
               case 55 -> 47;
               case 56 -> 27;
               case 57 -> 42;
               case 58 -> 14;
               case 59 -> 16;
               case 60 -> 44;
               case 61 -> 61;
               case 62 -> 63;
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
      g[0] = "|lCJL$`vA\u0016V0pu\n\u0007R8vpPJW<cr\nǘ";
      g[1] = "&\u001d!+k\u0006-\u00120d\u0016\u001e>\u00159-";
      g[2] = boolean.class;
      i[2] = "java/lang/Boolean";
      g[3] = ";\u001a1+\f\u001e;\u001a&w\u0000\u0011!Q&i\u0000\u0004& v<WA";
      g[4] = "]|&\u0001J|]|1]FsG71CFf@Fc\u001d\u001e\"";
      g[5] = "\u001b\u0000kZB\u0012\u0010\u000fz\u0015#\u001c\u001b\u0004~O";
      g[6] = "U'SOZ9I=Q\u0013@-Y>\u001a\u0002D%_;@OI<S{Q\u0017M\"N&\u001a\u0002D%_;@OA\"J @Om:_;@,G9I0\u0010*M5";
      g[7] = int.class;
      i[7] = "java/lang/Integer";
      g[8] = "\u001ek\u00166a\u001c\u001ek\u0001jm\u0013\u0004 \u0001tm\u0006\u0003QS)?CB";
      g[9] = "bC\u0018VSsbC\u000f\n_|x\b\u000f\u0014_i\u007fy^L\u0006-";
      g[10] = " \\\u0002}\u0017\u0006 \\\u0015!\u001b\t:\u0017\u0015?\u001b\u001c=fDeB_";
      g[11] = "m5p\u0006*\u001bs=jIG\u0001k8c\u0004p\u0007h:";
      g[12] = "\u0015\u0003W\u0012{&\t\u0019UNa2\u0019\u001a\u001e_e:\u001f\u001fD\u0012`>\n\u001d\u001eʋ";
      g[13] = void.class;
      i[13] = "java/lang/Void";
      g[14] = "C\fe\u001e;d_\u0016gB!pO\u0015,S&cIPqU=eE\u0010e\u001e\u001atX\nk^.";
      g[15] = "Jg\n\u000f\u001fVJg\u001dS\u0013YP,\u001dM\u0013LW]O\u0017G\b";
      g[16] = "\t\u0006Oyc\u001d\t\u0006X%o\u0012\u0013MX;o\u0007\u0014<\u0003n:F";
      g[17] = "WsEZm:KiG\u0006w.[j\f\u0017s&]oVZv\"Hm\fɬ";
      g[18] = "qzlc6{qz{?:tk1{!:al@)|h%-";
      g[19] = "UHd$lDUHsx`KO\u0003sf`^Hr\"?9\u001b";
      g[20] = "\u0002\u0000CO\u0002t\u0002\u0000T\u0013\u000e{\u0018KT\r\u000en\u001f:\u0000S](H\u0006[\u0000\u001cn3R\u000fV[";
      g[21] = "\u007f^\u0005%j\u0019\u007f^\u0012yf\u0016e\u0015\u0012gf\u0003bdB:7";
      g[22] = "25.\rKf259QGi(~9OG|/\u000fl\u0010\u001e";
      g[23] = "\u007fS^@lE\u007fSI\u001c`Je\u0018I\u0002`_bi\u001fZ4\u0019";
      g[24] = "k\u000f\t'J\u007fw\u0015\u000b{Pkg\u0016@jTca\u0013\u001a'Qgt\u0011@ň";
      g[25] = "@1";
      g[26] = ">n/da>5a>+\r=;c<d!";
      g[27] = "I\u000e\nPdPI\u000e\u001d\fh_SE\u001d\u0012hJT4LK?\b";
      g[28] = "yY?k6leC=7,xu@v&+ks\u0005+ 0m\u007fE?k\u0006vyG=$*Js_,,*~";
      g[29] = "\u001558{?m\u00155/'3b\u000f~/93w\b\u000f}`c";
      g[30] = "h\u001dj=d4t\u0007ha~ d\u0004#py3bAc|b(a\u0006nrb(h\u0001#]y5n\tdpw5n\u0000cGo1b";
      g[31] = "t\tTw|Kt\tC+pDnBC5pQi3\u0012j(";
      g[32] = "8CN<9\u00048CY`5\u000b\"\bY~5\u001e%y\b!gU";
      g[33] = "\u0012yA)i{\u0012yVuet\b2Vkea\u000fC\u00074=6\u001fpTtwMN(\u0005";
      g[34] = "=k\u001b4\u001d7!q\u0019h\u0007#1rRy\u0003+7w\b4¥";
      g[35] = double.class;
      i[35] = "java/lang/Double";
      g[36] = "4\u0006O|A\u001c4\u0006X M\u0013.MX>M\u0006)<\bk\u001a@";
      g[37] = "|/\u0015@n\u000b`5\u0017\u001ct\u001fp6\\\rp\u0017v3\u0006@}\u000ezs\u0014\u000b}\nf/\u0017@q\u0011w(\u001e\u000b23|9\u0007\u0002y";
      g[38] = "T_A\u000e8_JW[AYZJWX\u0001wF";
      g[39] = "52b?\\\u0013)(`cF\u00079++rB\u000f?.q?O\u00163npeG\n)nU}O\u001f?2PeG\n)";
      g[40] = "7Ap\u000b\u0015\u0016+[rW\u000f\u0002;X9F\u000b\n=]c\u000b\u0006\u00131\u001dbQ\u000e\u000f+\u001dTM\u0006\u0017\rG~I\u0014";
      g[41] = "~~\b\u00143\u0014`v\u0012[{\u0014z|\n\u001cr\u000f:\\\u0011\u001bn\u0014yz\f";
      g[42] = "[7ry\u001d\u001dG-p%\u0007\tW.;4\u0003\u0001Q+ayа";
      g[43] = "\r%X^\u0007?\u0011?Z\u0002\u001d+\u0001<\u0011\u0013\u0019#\u00079K^\u0014:\u000byx\u001c\u001a(\u0003;L";
      g[44] = "\u000eF(FtY\u000eF?\u001axV\u0014\r?\u0004xC\u0013|m^.\u0005";
      g[45] = "0pR-_\\0pEqSS*;EoSF-J\u00147\u0001";
      g[46] = "\u0006~G\tuL\u0006~PUyC\u001c5PKyV\u001bD\u0001\u0014 ";
      g[47] = "$'\u0001\u0004\u0007\":/\u001bKO\" %\u0003\fF9`\u0016\u0005\u0000M>-'\u0003\u0000";
      g[48] = "\u0011L\u0015\u0018:\u0002\u0011L\u0002D6\r\u000b\u0007\u0002Z6\u0018\fvV\u0002a";
      g[49] = float.class;
      i[49] = "java/lang/Float";
      g[50] = "gNO\u0013]\u001dgNXOQ\u0012}\u0005XQQ\u0007zt\b\b\u0003F";
      g[51] = "\"Sdl\r0>If0\u0017$.J-!\u0013,(Owl\u001e5$\u000fq'\u0011!(S-\u000b- #Ef0\u001a7~e";
      g[52] = "\u001bw^@C)\u001bwI\u001cO&\u0001<I\u0002O3\u0006M\u001e[\u0016w";
      g[53] = "\u0010\r]\b\u000fA\f\u0017_T\u0015U\u001c\u0014\u0014E\u0011]\u001a\u0011N\b\u001cD\u0016Q_P\u0018Z\u000b\f\u0014T\u0018Z\u001b\u001aH\b8B\u001a\u0011Nt\u0018Z\u001b\u001aH\u00159";
      g[54] = "\u0018(9\u001e`\f\u0005=a<!\u0001\u001d;";
      g[55] = "}fnP}Va|l\fgBq\u007f'\u001dcJwz}PnS{:|\nfOa:@\u0010yF|`f\fvvf}e\r";
      g[56] = "INcI@HINt\u0015LGS\u0005t\u000bLRTt&P\u0014\u0013";
      g[57] = "C<=\\WnC<*\u0000[aYw*\u001e[t^\u0006xE\u0003>";
      g[58] = "M^ujZyM^b6VvW\u0015b(VcPd7w\u0001";
      g[59] = "@t\u001a\u007fT @t\r#X/Z?\r=X:]N_i\t{";
      g[60] = "\u0000+\u001bgh0\u0000+\f;d?\u001a`\f%d*\u001d\u0011^{3a";
      g[61] = "t[\u0005\u000e#\u0007t[\u0012R/\bn\u0010\u0012L/\u001dia@\u0012xW";
      g[62] = ";b;\u0015\\P;b,IP_!),WPJ&X~\f\u0003\n";
      g[63] = "@/\tN\\si\u0016\u0015T^/s\u0002\u0005W\u0015>t\u0011\u0003\u0012H8o\u0017\u000fR\\sH\u0006\u0012HR3|X";
      g[64] = "e67pTty,5,N`i/~=Jho*$pOlz(~,Con!\"pĿ";
      g[65] = "0E]bJ\u000f\u0019|AxHS\u0003hQ{\u0003B\u0004{W>^D\u001f}[~J\u000f8lFdDO\f2";
      g[66] = "P0\u007f\r&XL*}Q<L\\)6@;_Zl}U1CKlkV6^\\0qA1\u0003l7zP7_V }Q\u0016LL'";
      g[67] = "@`\f'KT\\z\u000e{Q@LyEjUHJ|\u001f'XQF<\rlXUZ`\u000e'TNKg\u0007l\u0017l@v\u001ee\\bNf\u000enVSV";
      g[68] = "^\u0006\u0001EA}XVH\u007f\u0011ow\u0016Y\u0012\u0016x9UT\u0014\u0016eI\u0012E\u0002\t\u0014\u0000\rQ\u0000\u000e}R\b\b\u0000p";
      g[69] = "kv\u0010\u0015l{l3I\u0010%D)3\u0018\n\u000e 50\nrh)/(\u0015K862rqO896(H\u001f'$lL@\u0012,?\"s\u001b\u000e%-R";
      g[70] = "!B<VNnhM{\f?:|\\[KU\b}L|WY<k09\u0007^8!HkSD)m01VF(`\u000fjJO:\u0010";
      g[71] = "\u000fY\u00044\u000f&\u000e\n\u0002u\u001cDӓiEf\b\"G\u0019\u0002w\u001e=6P\u0010a\u00055F\u0017\u0001w\u001aD";
      g[72] = "G\u0000\u007fk^RV\u0003cw`SZ\u001csn\fa\tX,8`\u000f\f\u0006(t\u000f\u000f\\\u000fk``";
      g[73] = "\u0006f]F\u0000d[1\u000f@kΓ6`\u0004\u001b\u0012$T3]CRZ";
      g[74] = "!j\u0001\u0015}4d{\u0017\u0015\u001d1qd\u000f\nq\u0003#!SP-Tv`S\u0007}-}y\u0002P\u001dinv\u0017\r},\u007f`\u0017m";
      g[75] = "vk@=\u001dk+<\u0012;vӅFf\u00102\u00170yh\u0003!J";
      g[76] = "Y:\u001eGC?^\u007fGB\n\u0000\u001bm\u0003`\u001d|\ni\u0005{\u001eg\u001c\u0000BM\u0007d\u00049\u0012R\u001a>`1\u001fY\u0001p_j\u0003P\u0013\u0000";
      g[77] = "`\u0007&/\u0014bg[j=p`c\u001d4!\u001cR5YozA\u0005`\u0013,&\boe\u0019>4p";
      g[78] = "GxTY\t\u0010\\9\bZjFA'U\u000f\u0003Jx)U\u001f\u0007,\u001f!X\u001d\u0014EM$\u0001\u001dj";
      g[79] = "i\u0010C>eya\u0013\u0017(.\u0001>LD(yV`\u0013\u0012p\u00158k\u0017Pps9<\u0010D0";
      g[80] = "3Y\u0013\t \u00125\u0004W\u0013_\u0004,W\u000e\u0019\bSv\u0007Su8\u0012}S\u0015\u00056W?A";
      g[81] = "_\u0001\u0019aY3N\u0002\u0005}g2B\u001d\u0015d\u000b\u0000\u0011XM?gn\u0011Y\u0015a\b&W\u0007\u000f>gfO\u0018\u000esX=S\u0011\u001c\u0003";
      g[82] = "\"Phs\u001dw\u007f\u0007:uvȅ\u0012]8|\u0017,-S+oJ";
      g[83] = "ka\u000f8:@8b\b?o-\nO|\u0004\u001ewR2_o>D?a\\h9\u0011";
      g[84] = "cI~}m#hP/*\r4h\\&{Zd1\n~'\r0q\r(wt;h\\\u007f";
      g[85] = ";=xs\u0018J$ \"r(b\u0002\u0015\u0004W(L*t==MS7.<";
      g[86] = "p/\fd,8g)H2Ul`*\u0017>9^4fOfh\t6h\u00053)87m\u001dgUwn/\u000b&-q3k\u0011Y+jt*\b!-700w&6c42\u0011!;miV\b ;btk\u0005h?w\r1\u000fi<v}?J+.\t7:\u001e:6c1(\u0013!U";
      g[87] = "\u0014yyfLY\u0013%5t([\u0017ckhDiJ$16([\u0015ye7O_Aow\u000fD_G$q`EB\u0017|\u000b";
      g[88] = "g``\u000en'd3$HcN14!372$8--\"'5:]Of ? f\u001c#3&h]";
      g[89] = "2\u0000BQd&)A\u001eR\u0007d:\\Z\u0007@tS\u0001F\u0003xd:SCZx\u001a2\u0000BQd&)A\u001eR\u0007";
      g[90] = "\n\u001b:GSC\u0007\u00038M3F\u0002\u0013+7TZx\u001d,MZU\b\u0013i\u000fH*\u001f\u0002d\u0014LZ\u0011G&\u00063M\u0000J=\u0002CCE\b/}TRH\u0013+\rZ\u0017\n\u0001T\u001aK\u001a\u0011\u0005$\u0014\u000eX\u0003z3\u0005\u0003C\u0007\n=@AQxC5\u0014LT\u0011\u00110ML*A\u001b=\u0002MC\u0013\u001ed\u00023\u0017\u0015\u00070\u0019\nG\n\u001aj}\u0002J\u0001\u0001$BYV\b\u0013T";
      g[91] = "\fZLTBPS_\u001a]:\u0005_]\u0015HV7\f\u0011K\u0012\n`KL\u000e\u0015^\u0006XM\u001aE:";
      g[92] = "\u000efPdf\u001d\tk^9\u0002\u001e\u001cyZ:n,H5\ne>{\u000ffC!}\u0003\t;\u0007;\u0002\u0004\u0012o\u00039d\u0003\u001fa^]";
      g[93] = "xR\nl=N0\u0014Tvb!/\r_h3v|\\\n<_\u0018\u007fTRn0P9\nH1";
      g[94] = "w\u00151N\u0000\u0004g\u0001bIpϴ\u000b\u000f<G\u0012L3\u001f(\u0014\u0015";
      g[95] = "\u0012H\u001c58%O\u001f]9`G\u0007yZ32!Z\t\u001d\"$>+@\u000f4?6[\u0007\u001e\" G";
      g[96] = ")4`\u0001]yn%v\u001e,wy<v\nkg\u0010cr\b\u001clv``\u000e\u0010\t)4`\u0001]yn%v\u001e,";
      g[97] = "(\tbp\u0016V/S+uxZyKY$\u0004TsQ\u0010r\u0015HpS)\"\nU*7";
      g[98] = "SfSf'W\\!Zo_[\u0001!Uf3iVm\b9f>\\d\ry0\u0005Qa\t1_";
      g[99] = "9z76\u0000L>?n3Isa&(\r^3g<<8C(d'*Q\u0004\u001e}$2hT\u0001`~VlT\u000ed$o<K\u0013>@";
      g[100] = "Oa,9x\u0004H;e<\u0016\b\u001e#\u0014{j\u001b\u00149^;{\u001a\u0017;gkd\u0007M_";
      g[101] = "\u00061cye\u001c\u0007,3!\u001f\u0016\u0007,>%s$Q`d~%s\u00071&\u007f}\u0014\u0005m>2\u001fM\u0011i%:/\u0012\u0014?,B";
      g[102] = "8\u000e\u001f\u0013#\u0011p\f\u001cQX\u0017-\u0013\u000fQ$\u0000:'\u0003V$\f&\u0013\u0015*a\\!\u0017_R3\b;\u0006\u0013*i\r9\u0007\u001e\u00152\u00110\u0015n";
      g[103] = "R\u0019\u0011s!hTDUi^~M\u0017\fc\t)\u0017GP\u000f9h\u001c\u0013\u0017\u007f7-^\u0001";
      g[104] = "w'\u000046\nrqT4lx\u0014S\"YjA s\u000b+o\u0017tsQ";
      g[105] = "X\"\u001c\u0007\u00170_~P\u0015s2[8\u000e\t\u001f\u0000\u0006\u007fTVs2Y\"\u0000V\u00146\r4\u0012nLlP#\u0016\u0007C+Y*n";
      g[106] = "ZZq8k]\u0007\r#>\u0000˼jW!7a\u0006UY2$<";
      g[107] = "V6\u007f10#\r;o<R\"R)f \u0005u\b\u007f;L7>N9`#l3^4";
      g[108] = "\u0002a\u007fb\u0014N\u000fy}htM\u001dop>t\u001eHnp!OM\r}iit\u0016\u0010yj(KM\fpxX";
      g[109] = "*\u0013\u0015\u000fi7>\f\u0004\u001ePРL\b\b\u0019>u+\f\\\u000f,Mu\f\u000e\u0000.$'\tW\u0000Pt-\u0004\u0018\u00019&(]\u0018\u007f75|\u0004\u0018\u000f9p>\u0016g\u00071}q\u0007\u0007E4<vm";
      g[110] = "F@k49pA\u000521pO\u0010\u0017v\bm+\u0012\u0011v>l\u000f\u0018\u0006`:z\u0014\u001b\u001dvS=\"\u0002\u001enjm=\u001fD\n";
      g[111] = "9&\u007fx)Y9vv;=6epe#3ZW\"(}l69|p<*_ky)<T";
      g[112] = "\fJ\u001a+E@\r\u001d\u001d?\u0005&P\u001c\\2\u001eJbN\u0010mG&\f\u001dK4\bVK\f]+y";
      g[113] = "\u000b\u0000\be\t!\rPA_B%\t\rO2v2\r\u0007W38q\u0000\u0001W.H6\u0011\u0017H_\t(\u0015\u0011A`R4\u001c\u00031";
      g[114] = "\u0004-\u0004\u0019@{\u00149W\u001e0ҝx,\u0005B\nr\u0011*U\u000b0";
      g[115] = "NR!\u0005J$H\u0002h?\u0012!Evb^\u0016+E8!S\u0010+XHfB\u00064)\txF\u0000=\u0016RdO\u0012M";
      g[116] = "gHnB(faZcYKi0XgF'[d\u001b8\u0011q\ff\u001auK7=g\u001fm\u001fK";
      g[117] = ",k3tR}!s1~2y8f]\u007fRm%zb$Nd7\n";
      g[118] = "v,\rWl(3=\u001bW\f-&\"\u0003H`\u001ftg_\u00101Hu%ZTtx* \f]\f";
      g[119] = "ot~\u000fK1h1'\n\u0002\u000e8/y\u00043r;+\u001fQI4/ryP\u001e3;2\u001fQ\u0013g)0v\u0003\u0016>)N&\t\u001bq('t\fBqVsr\u0015\u0016jo#m\bL\u000e";
      g[120] = "ReF\u0019'\u0013CfZ\u0005\u0019\u0012OyJ\u001cu \u001c<\u0010K\u0019NClU\u0005p\u001cF5U{";
      g[121] = "+H\u0000x9tbGG\"H&wFbq,4w:\u0007a'y\u007f\\\u0004s!u\u001a";
      g[122] = "]>\u000e.N,L=\u00122p-@\"\u0002+\u001c\u001f\u0016e_sIHS=\u001b0\u000f0U`_*p";
      g[123] = "+\u00165\u0006Di$J/\f(Ē@\u0010'\u001dL2y@8\u0000\u0016V";
      g[124] = "$:\u0002jtz6k\u0002|\u0012-+iW}Ezu:\n\u0011+\u007fu~Brx<%9^";
      g[125] = "MB(h]\tLG0<!]\u001b\u0000:eMoKBf=!S\u0006\u0010$cE\u0007\u0016F&\u0002\u0010X\u000f\u0007*=KD\u0006\u0015Z";
      g[126] = "D(q+p8Vyq=\u0016oK{$<A8\u0014&\u007fPxgX\u007f$7\u007f;\u0014m";
      g[127] = "\"a{~\u001bs3bgb%r?}w{I@o1-,%fb|{vNt-9}\u001c[t+}hd])og\u0017";
      g[128] = "%$P'7@vg\u0000`+#yu\u0013=!OK\"^dw#u\u007fW$8A&&\u000fdF\u001a\" \u000f?)Rd~\u0015`F\u001a\"h\u0003mx_m&\u0017<F";
      g[129] = "\u001a\u0007Vi\u0004ZGP\u0004ooү*\n\u0006f\u000e\u0001\u0015\u0004\u0015uS";
      g[130] = "<=7ZH_aje\\#Ȓ\f0gUB\u00043>tF\u001f";
      g[131] = "]\u0003UZ\tCORULo\u0014RP\u0000M8C\f\u0003Y!\u000b\u001fTE\u0000\u0010W\u000bYD";
      g[132] = "an(YK8b=l\u001fFQ7:i{\u001674:oL\u0001Q*6{\u001b\u001b8'.y\u0011{";
      g[133] = "L9\u0005u#E\u0004\u007f[o|*\u001bfPq-}H7\u0004-A\u0013K?]w.[\raG(";
      g[134] = "\u0002$Id*~\u0004y\r~Uh\u001d*Tt\u0002?Gz\n\u00182~L.Oh<;\u000e<";
      g[135] = "\u007fu-\u000eN=y(i\u00141 lj4\u0015]\u00128.nK1\"y&=\rA,<d/rO&xj+\nI{<pT";
      g[136] = "?~.=\fbl=~z\u0010\u0001c/m'\u001amQx }B\u00017\"h<\r>l>a.}";
      g[137] = "i\u0000\r4]>2\r\u001d9??m\u001f\u0014%hh7IJIZ#q\u000f\u0012&\u0001.a\u0002";
      g[138] = "\"?)DHI\u007fh{B#ϒ\u0012(v\u0011\u001e\u001drjsP\u0019";
      g[139] = "O]2\u0007\r\n\u0007_1Ev\rZI/x\u0011\nVA\"U\u001f\nVH%>\u0015\u0004\fQs[\n\u0019VPC\u0007\u001a\u001dQ^3@\u000b\u000bN/r^\u000f\rG\u0010)B\u0006\u001f7";
      g[140] = "`k\u0010`8\ffy\u001d{[\u00037{\u0019d71c8F3`f?u\u0004~9\tdx\u0014s[";
      g[141] = "B\u007f:\nSZ\u0019r*\u00071R]a&\u0011XQ'0*\nUQ\u001e`5\u0017\u000f5";
      g[142] = "=N^N|b-AG\u0012@<*\u0002j\u0016'8$$M\u001b+3G\u0019XB),7\u0017\u001d\u0000;S";
      g[143] = "\u007f\u0013\u0010\u0011r\u0002l\u0012\u0004A\u0016\u0005h&\u0011Fm\t`\u0002kPx\u0002l\u0012\u000eL|\u001ex~ZKo\u001fvA\u0001Wf\r\u0006";
      g[144] = "W&}s_&Q{9i ;D9dhL\t\u0010}=>  J<xpX&\u0017xb\u000f^=P9{wX`\u0014#\u0004";
      g[145] = "$\u001a\u001c\u001cIEyMN\u001a\"Ƙ\u0014\u0017L\u0013C\u001e+\u0019_\u0000\u001e";
      g[146] = "\u0003pc\u0006\u001e4\rcp[{p\fbI\u0006\u0017g\fx\t^\u001ab\u001e``\f\u001f;\u001e\u001ek\t\u0011j\u0004!e\u001a\u00027a";
      g[147] = "\u0019j9U\t\b\u00157?N7\u0003\u0016z\rXM\r\u001diV\u001d[\u0007\u001dw&ZJ\u0011\u0002\u0006";
      g[148] = "$5L$\u0019,yb\u001e\"rƖ\u0014k\u00128\tb+0\u000e1\u001b\u0012";
      g[149] = "+0hVWt9ah@1#$c=Aftz4e-A-)lgIP.5p";
      g[150] = "cHzUUMl\u000fs\\-A1\u000f|UAsgJ#\n\u001c$e\u0012uMSM7\u0017,M-";
      g[151] = ">pf\tYk;:>\u0018aƍ^!1\u0011\u0013o ,=F\u0007";
      g[152] = "2n|Y9fpk=^Sc's,\u0003?Qs0sTo\u00064l5\u0018,~21q\u0002S";
      g[153] = "\u0019\u0019\u001d\u0016\"2\u0013\u0010A\u0014\u001d<\u0005\u0014B\u0010q\u000eSS\u001dM&Y\u000f\u0010\u0012\u001eb)\u0001UP\f\u001d>\u0010XK\bm0U\u001aYw";
      g[154] = "o\u001c\u0006tIC<E^47Dk\u0007^j[v;G\u000127Cj\u0014O3SO7\u0012T\r";
      g[155] = "T|?H;3\t+mNPddphD7s\u0016ce\u0011!\r\u0007zhJ.\u007f\u0014w=\\P";
      g[156] = "cPcK\rP|M9J=tFl\u001f5^G;\\hPAZa]";
      g[157] = "\u001cW\u0006MI\u000e\u0013\u000b\u001cG%ϻwQ\u0014VAUN\u0001\u000bK\u001b1";
      g[158] = "l\u0019^R+/lIW\u0011?@0OD\t1,\u0002\u001d\tQg@l\u0019\u0002\u0010j&mN\u0005\u0004*@";
      g[159] = ";\u0007p#%{3\u0004$5n\u0003l[w59T2\u0004!`U:9\u0000cm3;n\u0007w-";
      g[160] = "FR3zz|\u001aF>{\u001e(OK4er\u001a\u001b\bk2%MGE)\u007f|\"\u001cH9r\u001e";
      g[161] = ":(\";\u0000s{/s4Y\u0001fz08YmT,pb\u0003<\u0003.w>\u0005|l.'7Fh\u0003";
      g[162] = ":R|zsa+Q`fMk+_tt\u001a:v\u0003 \u0018t:$Q.j5=u^w";
      g[163] = "`\t\bTvHe_\\T,:6]\u001ac\\pY\r\u000bDw^`]\u0014Y-:";
      g[164] = " \u0015T\u000frg}B\u0006\t\u0019ȧ\u0010\u0018\u0004\u0000x</\u0016\u0017\u0013%";
      g[165] = "a5!w\u0010'p6=k.&|)-rB\u0014,ew$.<r?tqH;\u007f1)\u0015";
      g[166] = "l\u0018Jo\u0000\\}\u001bVs>]q\u0004FjRo\"@\u001a2>\u0001'\u001e\u001dpQ\u0001w\u0017^d>";
      g[167] = "I\t0%\u0013iN\u0004>xwj[\u0016:{\u001bX\u000fRb-whNZ3c\u0007f\u000b\u0018!\u001c\u0010w\u0006\u0003%l\u001e2D\u0011Z{\u000f?_\u0015*uJ}Mj%\u007f\u001d6R\f\"r\u0013k6";
      g[168] = "*1\f\u000b;0wf^\rPҮ\u001a<\\\u00041k%2O\u0017l";
      g[169] = "\u0019`\u0007vF<[eFq,9\f}W,@\u000bX>\bt\u0013\\\u0004nQ%\u0014;\u0000:G7,";
      g[170] = "{Z\u0015~Y\u0012<\u001e\u0017?3\u000ez\u0002\ty3Ol\b\ttC\b}\u001e\u0016\u0005\u0002\u0016y\u0018\u001f:Y\np\no";
      g[171] = "P5{]\u001b\u0012@67W!\u001cF_)\f\u0010\u0002Kf;]\u0010\u0014";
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
               var12 = D(379301337386284L, 0L);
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
               var23 = D(379301337386284L, 0L);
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
               var23 = D(379301337386284L, 0L);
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
         if (var8 != 252 && var8 != 255 && var8 != 'e' && var8 != 164) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9F780A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
