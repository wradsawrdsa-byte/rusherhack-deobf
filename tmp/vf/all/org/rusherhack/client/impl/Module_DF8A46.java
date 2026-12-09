package org.rusherhack.client.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_DF8A46 extends ToggleableModule {
   private final NumberSetting<Float> Τ;
   private File ɬ;
   private final BooleanSetting ǭ;
   private final BooleanSetting ï;
   private final EnumSetting<Enum_CC563D> Ԋ;
   private final WeakHashMap<String, EventPlayerConnection$Action> Ծ;
   private File λ;
   private final EnumSetting<Enum_FF29F7> ҕ;
   private final Timer ŷ;
   private static final long a = C_D10D50.a(-122161561298011404L, -8644558080047094647L, MethodHandles.lookup().lookupClass()).a(277736140045112L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[122];
   private static final String[] g = new String[122];

   @Subscribe
   private void ӣ(EventPlayerConnection param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_DF8A46.a J
      // 003: ldc2_w 9802388987444
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6299812723313798328
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: dup
      // 018: ldc2_w 6299420349231434203
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPlayerConnection.getAction ()Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;
      // 021: astore 1
      // 022: ldc2_w 6297499333793432049
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual org/rusherhack/client/api/events/network/EventPlayerConnection.getName ()Ljava/lang/String;
      // 02b: dup
      // 02c: astore 0
      // 02d: ldc2_w 6299118547537371443
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: checkcast java/lang/String
      // 036: invokestatic net/minecraft/class_3544.method_57179 (Ljava/lang/String;)Z
      // 039: aload 4
      // 03b: ifnonnull 07b
      // 03e: ifne 052
      // 041: goto 051
      // 044: ldc2_w 6301010072967723626
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast java/lang/Throwable
      // 04d: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 050: athrow
      // 051: return
      // 052: aload 5
      // 054: ldc2_w 6300461179263583097
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: getfield org/rusherhack/client/impl/Module_DF8A46.Ԋ Lorg/rusherhack/core/setting/EnumSetting;
      // 05d: ldc2_w 6301114440241766907
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 066: checkcast org/rusherhack/client/impl/Enum_CC563D
      // 069: ldc2_w 6300480063072421230
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: getstatic org/rusherhack/client/impl/Enum_CC563D.FRIENDS Lorg/rusherhack/client/impl/Enum_CC563D;
      // 072: ldc2_w 6299297316031906321
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 07b: aload 4
      // 07d: ifnonnull 0e9
      // 080: ifeq 0d4
      // 083: goto 093
      // 086: ldc2_w 6301010072967723626
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast java/lang/Throwable
      // 08f: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 092: athrow
      // 093: ldc2_w 6298158407854706626
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 09c: aload 0
      // 09d: ldc2_w 6296874834899809407
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast java/lang/String
      // 0a6: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 0ab: aload 4
      // 0ad: ifnonnull 0e9
      // 0b0: goto 0c0
      // 0b3: ldc2_w 6301010072967723626
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast java/lang/Throwable
      // 0bc: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bf: athrow
      // 0c0: ifne 0d4
      // 0c3: goto 0d3
      // 0c6: ldc2_w 6301010072967723626
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/Throwable
      // 0cf: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d2: athrow
      // 0d3: return
      // 0d4: aload 5
      // 0d6: ldc2_w 6296991159171628449
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield org/rusherhack/client/impl/Module_DF8A46.Ծ Ljava/util/WeakHashMap;
      // 0df: aload 0
      // 0e0: ldc2_w 6297999580424110914
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual java/util/WeakHashMap.containsKey (Ljava/lang/Object;)Z
      // 0e9: aload 4
      // 0eb: ifnonnull 16c
      // 0ee: ifeq 14c
      // 0f1: goto 101
      // 0f4: ldc2_w 6301010072967723626
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast java/lang/Throwable
      // 0fd: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 100: athrow
      // 101: aload 5
      // 103: ldc2_w 6296991159171628449
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: getfield org/rusherhack/client/impl/Module_DF8A46.Ծ Ljava/util/WeakHashMap;
      // 10c: aload 0
      // 10d: ldc2_w 6301391898911845454
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual java/util/WeakHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 116: checkcast org/rusherhack/client/api/events/network/EventPlayerConnection$Action
      // 119: aload 1
      // 11a: ldc2_w 6297741195341081927
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 123: aload 4
      // 125: ifnonnull 16c
      // 128: goto 138
      // 12b: ldc2_w 6301010072967723626
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/Throwable
      // 134: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 137: athrow
      // 138: ifeq 14c
      // 13b: goto 14b
      // 13e: ldc2_w 6301010072967723626
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/Throwable
      // 147: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14a: athrow
      // 14b: return
      // 14c: aload 5
      // 14e: ldc2_w 6299393545507056572
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: getfield org/rusherhack/client/impl/Module_DF8A46.ǭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 157: ldc2_w 6301114440241766907
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 160: checkcast java/lang/Boolean
      // 163: ldc2_w 6300642478586084286
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 16c: aload 4
      // 16e: ifnonnull 20c
      // 171: ifeq 1ec
      // 174: goto 184
      // 177: ldc2_w 6301010072967723626
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast java/lang/Throwable
      // 180: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 183: athrow
      // 184: aload 1
      // 185: ldc2_w 6297359951283766104
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: getstatic org/rusherhack/client/api/events/network/EventPlayerConnection$Action.LEAVE Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;
      // 18e: ldc2_w 6297741195341081927
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 197: aload 4
      // 199: ifnonnull 20c
      // 19c: goto 1ac
      // 19f: ldc2_w 6301010072967723626
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: checkcast java/lang/Throwable
      // 1a8: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ab: athrow
      // 1ac: ifeq 1ec
      // 1af: goto 1bf
      // 1b2: ldc2_w 6301010072967723626
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast java/lang/Throwable
      // 1bb: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1be: athrow
      // 1bf: aload 0
      // 1c0: aload 5
      // 1c2: dup_x1
      // 1c3: dup_x2
      // 1c4: ldc2_w 6298305294890617138
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: getfield org/rusherhack/client/impl/Module_DF8A46.λ Ljava/io/File;
      // 1cd: ldc2_w 6300102414768776430
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast java/io/File
      // 1d6: checkcast java/lang/String
      // 1d9: invokevirtual org/rusherhack/client/impl/Module_DF8A46.Ҥ (Ljava/lang/String;Ljava/io/File;)V
      // 1dc: goto 278
      // 1df: ldc2_w 6301010072967723626
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast java/lang/Throwable
      // 1e8: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1eb: athrow
      // 1ec: aload 5
      // 1ee: ldc2_w 6299642146535214160
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: getfield org/rusherhack/client/impl/Module_DF8A46.ï Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f7: ldc2_w 6301114440241766907
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 200: checkcast java/lang/Boolean
      // 203: ldc2_w 6300642478586084286
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20c: aload 4
      // 20e: ifnonnull 247
      // 211: ifeq 276
      // 214: goto 224
      // 217: ldc2_w 6301010072967723626
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast java/lang/Throwable
      // 220: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 223: athrow
      // 224: aload 1
      // 225: ldc2_w 6300311610686252313
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: getstatic org/rusherhack/client/api/events/network/EventPlayerConnection$Action.JOIN Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;
      // 22e: ldc2_w 6297741195341081927
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 237: goto 247
      // 23a: ldc2_w 6301010072967723626
      // 23d: lload 2
      // 23e: pop2
      // 23f: pop2
      // 240: checkcast java/lang/Throwable
      // 243: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 246: athrow
      // 247: ifeq 276
      // 24a: aload 0
      // 24b: aload 5
      // 24d: dup_x1
      // 24e: ldc2_w 6297397853956095107
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: getfield org/rusherhack/client/impl/Module_DF8A46.ɬ Ljava/io/File;
      // 257: ldc2_w 6300102414768776430
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast java/io/File
      // 260: checkcast java/lang/String
      // 263: invokevirtual org/rusherhack/client/impl/Module_DF8A46.Ҥ (Ljava/lang/String;Ljava/io/File;)V
      // 266: goto 276
      // 269: ldc2_w 6301010072967723626
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast java/lang/Throwable
      // 272: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 275: athrow
      // 276: aload 5
      // 278: ldc2_w 6296991159171628449
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: getfield org/rusherhack/client/impl/Module_DF8A46.Ծ Ljava/util/WeakHashMap;
      // 281: aload 0
      // 282: aload 1
      // 283: ldc2_w 6300704890612444698
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 28c: pop
      // 28d: return
   }

   private void Ҥ(String param1, File param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_DF8A46.a J
      // 003: ldc2_w 25943503557920
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -2559890421440092244
      // 00b: lload 3
      // 00c: invokedynamic s (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 2
      // 018: aload 5
      // 01a: ifnonnull 0ba
      // 01d: ldc2_w -2558542982908038629
      // 020: lload 3
      // 021: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -2565343967389914385
      // 029: lload 3
      // 02a: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: checkcast org/rusherhack/client/impl/Enum_FF29F7
      // 032: ldc2_w -2561848784781713060
      // 035: lload 3
      // 036: invokedynamic k (JJ)Lorg/rusherhack/client/impl/Enum_FF29F7; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w -2558774536526332352
      // 03e: lload 3
      // 03f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ifeq 0b9
      // 047: goto 054
      // 04a: ldc2_w -2565450671845297794
      // 04d: lload 3
      // 04e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 2
      // 055: dup
      // 056: aload 5
      // 058: ifnonnull 0bb
      // 05b: goto 068
      // 05e: ldc2_w -2565450671845297794
      // 061: lload 3
      // 062: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: ldc2_w -2560735745865733963
      // 06b: lload 3
      // 06c: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: swap
      // 072: ldc2_w -2565111777381476654
      // 075: lload 3
      // 076: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w -2565343967389914385
      // 07e: lload 3
      // 07f: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: checkcast java/lang/Float
      // 087: ldc2_w -2560151322695889174
      // 08a: lload 3
      // 08b: invokedynamic º (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ldc_w 1000.0
      // 093: fmul
      // 094: f2d
      // 095: ldc2_w -2565593726315413053
      // 098: lload 3
      // 099: invokedynamic º (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ifne 0b9
      // 0a1: goto 0ae
      // 0a4: ldc2_w -2565450671845297794
      // 0a7: lload 3
      // 0a8: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: return
      // 0af: ldc2_w -2565450671845297794
      // 0b2: lload 3
      // 0b3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 2
      // 0ba: dup
      // 0bb: aload 1
      // 0bc: aload 0
      // 0bd: ldc2_w -2565234399075549980
      // 0c0: lload 3
      // 0c1: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: astore 0
      // 0c7: ldc2_w -2558542982908038629
      // 0ca: lload 3
      // 0cb: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -2565343967389914385
      // 0d3: lload 3
      // 0d4: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: checkcast org/rusherhack/client/impl/Enum_FF29F7
      // 0dc: ldc2_w -2558445191762945522
      // 0df: lload 3
      // 0e0: invokedynamic º (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: tableswitch 169 0 2 27 95 139
      // 100: ldc2_w -2560857827122474562
      // 103: lload 3
      // 104: invokedynamic k (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: goto 116
      // 10c: ldc2_w -2565450671845297794
      // 10f: lload 3
      // 110: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: bipush 0
      // 117: ifne 16d
      // 11a: ldc2_w -2558479190016062785
      // 11d: lload 3
      // 11e: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -2562163453439812448
      // 126: lload 3
      // 127: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 0
      // 12d: ldc2_w -2561812244819917472
      // 130: lload 3
      // 131: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 2
      // 137: goto 18f
      // 13a: ldc2_w -2565450671845297794
      // 13d: lload 3
      // 13e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: aload 0
      // 145: ldc2_w -2558871500122895103
      // 148: lload 3
      // 149: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w -2565402424005862235
      // 151: lload 3
      // 152: invokedynamic k (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w -2561641231941472548
      // 15a: lload 3
      // 15b: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w -2562083257982245473
      // 163: lload 3
      // 164: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 2
      // 16a: goto 18f
      // 16d: goto 116
      // 170: aload 2
      // 171: ldc2_w -2559048603732141700
      // 174: lload 3
      // 175: invokedynamic k (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 0
      // 17b: aload 1
      // 17c: ldc2_w -2560545569333365785
      // 17f: lload 3
      // 180: invokedynamic º (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w -2562430498809235033
      // 188: lload 3
      // 189: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 2
      // 18f: ldc2_w -2560735745865733963
      // 192: lload 3
      // 193: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w -2558919162304740896
      // 19b: lload 3
      // 19c: invokedynamic º (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_DF8A46.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: return
      // 1a2: astore 0
      // 1a3: return
   }

   private String Ƃ(String var1, File var2) {
      long var3 = a ^ 114488794504722L;
      long var10000 = -2933234783198745442L;
      String var13 = Module_A8CD24.i();
      long var10004 = -2935647036466245094L;
      FileInputStream var9 = new FileInputStream(var2.getAbsolutePath());
      DataInputStream var10 = new DataInputStream(var9);
      BufferedReader var11 = new BufferedReader(new InputStreamReader(var10));
      String var5 = var13;
      ArrayList var7 = new ArrayList();
      Object var14 = var11;

      while (true) {
         long var10001 = -2929998273783661225L;
         String var6;
         if ((var6 = var14.readLine()) != null) {
            short var18 = 10331;
            long var22 = 3548793953301840593L ^ var3;
            var22 = -2933093019419935551L;
            String var19 = "!p";
            long var25 = -2933004528456159449L;
            var6 = var6.replaceAll(var19, var1);

            try {
               var14 = var11;
               var25 = -2930277388043398512L;
               var7.add(var6);
               if (var5 == null) {
                  continue;
               }
               break;
            } catch (class_151 var8) {
               var10001 = -2929644829134374324L;
               throw a((Throwable)var8);
            }
         }

         var10001 = -2934989248877808793L;
         var11.close();
         Random var16 = new Random();
         long var10003 = -2931938700019706208L;
         int var10002 = var7.size();
         var10003 = -2934300151222494027L;
         int var17 = var16.nextInt(var10002);
         long var21 = -2934017532904975402L;
         var14 = var7.get(var17);
         break;
      }

      return (String)var14;
   }

   @Subscribe
   private void ǆ(EventLoadWorld var1) {
      long var2 = a ^ 79162611962604L;
      long var10001 = 1998233799083127161L;
      var10001 = 1997681425320689615L;
      this.Ծ.clear();
   }

   public Module_DF8A46() {
      long var1 = a ^ 12949919430165L;
      Module_DF8A46 var4 = this;
      int var10005 = 2493;
      long var10006 = 2896615523937635125L ^ var1;
      short var91 = 25264;
      long var10007 = 2393790365267140659L ^ var1;
      String var92 = C_78E698.ġ("\\u0006b;cufuj0t&f2bup=b;'%k4~0u&'?h<iuh''9b4q0'!o0'&b'q0u");
      var10007 = 9173383600553897679L;
      super("Greeter", var92, ModuleCategory.CHAT);
      short var107 = 26603;
      long var10008 = 5047432193346839914L ^ var1;
      var10008 = 9172966675287266502L;
      String var108 = "ClientSide";
      short var118 = 25383;
      long var10009 = 4009580678492266920L ^ var1;
      var10009 = 9170099389947961803L;
      String var119 = C_78E698.ġ("P=b!o0uus=buj0t&f2b&'&o:r9cue0'\"u<s!b;'9h6f9k,':uun;'%r7k<du`4j0'6o4s");
      var10009 = 9170112582620043072L;
      this.ҕ = new EnumSetting<>(var108, var119, Enum_FF29F7.CHAT);
      short var93 = 19354;
      var10007 = 1624072641000147217L ^ var1;
      var10007 = 9172966675287266502L;
      String var94 = "Filter";
      var10007 = 9171251813050576190L;
      this.Ԋ = new EnumSetting<>(var94, Enum_CC563D.ALL);
      var10005 = (short)6569;
      var10006 = 2663698124945349415L ^ var1;
      var10006 = 9170099389947961803L;
      String var74 = C_78E698.ġ("M:n;t");
      int var97 = 4 ^ 5;
      int var120 = 4 ^ 5;
      var10007 = 9173698610517258142L;
      this.ï = new BooleanSetting(var74, Boolean.valueOf((boolean)var97));
      int var10004 = 18812;
      long var75 = 8281828587500112889L ^ var1;
      long var76 = 9172966675287266502L;
      String var62 = "Leaves";
      var10005 = 3 >> 1;
      int var113 = 3 >> 1;
      var10006 = 9173698610517258142L;
      this.ǭ = new BooleanSetting(var62, Boolean.valueOf((boolean)var10005));
      short var10003 = 18767;
      long var63 = 5290694034871815119L ^ var1;
      long var64 = 9170099389947961803L;
      String var49 = C_78E698.ġ("C0k4~");
      long var78 = 9172053774810008853L;
      Float var65 = 1.0F;
      var10006 = 9172053774810008853L;
      Float var79 = 0.0F;
      var10007 = 9172053774810008853L;
      NumberSetting var10001 = new NumberSetting<>(var49, var65, var79, 10.0F);
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 140227256792907L;

         try {
            long var4x = -4749799353777467280L;
            var4x = -4752008640262829948L;
            Object var10000x = this.ҕ.getValue();
            var4x = -4748742293596044489L;
            if (var10000x != Enum_FF29F7.OFF) {
               int var7x = 3 & 5;
               return (boolean)(3 & 5);
            }
         } catch (class_151 var3x) {
            long var10001x = -4751622901032299755L;
            throw a((Throwable)var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var50 = 9172216614761238587L;
      this.Τ = var10001.setVisibility(var10002);
      long var10000 = 9172826826642015385L;
      String var10 = Module_A8CD24.i();
      this.Ծ = new WeakHashMap<>();
      this.ŷ = new Timer();
      String var3 = var10;

      label41: {
         try {
            var10000 = 9173800616363774991L;
            Path var13 = RusherHackAPI.getConfigPath();
            short var21 = 6235;
            long var42 = 6179149590292388567L ^ var1;
            long var43 = 9172966675287266502L;
            String var22 = "greeter";
            long var44 = 9173086744423119344L;
            Path var14 = var13.resolve(var22);
            long var23 = 9174869282345235449L;
            File var9;
            File var15 = var9 = var14.toFile();

            label37: {
               label36: {
                  try {
                     long var25 = 9174555107905011616L;
                     var15.mkdirs();
                     short var101 = 5374;
                     var10007 = 7103101691179226745L ^ var1;
                     var10007 = 9170099389947961803L;
                     File var51 = new File(var9, C_78E698.ġ("<enc:4c49193a>"));
                     long var69 = 9170976832205165730L;
                     var4.ɬ = var51;
                     long var26 = 9170976832205165730L;
                     long var27 = 9172775864183954171L;
                     var16 = var4.ɬ.exists();
                     if (var3 != null) {
                        break label37;
                     }

                     if (var16) {
                        break label36;
                     }
                  } catch (Throwable var7) {
                     long var24 = 9174022019163296331L;
                     throw a(var7);
                  }

                  long var28 = 9170976832205165730L;
                  long var29 = 9170705027047904706L;
                  var4.ɬ.createNewFile();
                  var10006 = 9170976832205165730L;
                  BufferedWriter var30 = new BufferedWriter(new FileWriter(var4.ɬ));
                  var10003 = 32204;
                  long var70 = 4624165500343533390L ^ var1;
                  long var71 = 9172966675287266502L;
                  String var53 = "Hello, !p\\r\\nWelcome, !p\\r\\nGreetings, !p";
                  long var72 = 9174175864735935756L;
                  var30.write(var53);
                  long var45 = 9172172061069073084L;
                  var30.close();
               }

               try {
                  var17 = var4;
                  short var80 = 27142;
                  var10006 = 315108760112572559L ^ var1;
                  var10006 = 9170099389947961803L;
                  File var46 = new File(var9, C_78E698.ġ("<enc:38b65eb9>"));
                  long var54 = 9171880149952225555L;
                  var4.λ = var46;
                  if (var3 != null) {
                     break label41;
                  }

                  long var32 = 9171880149952225555L;
                  long var33 = 9172775864183954171L;
                  var16 = var4.λ.exists();
               } catch (Throwable var6) {
                  long var31 = 9174022019163296331L;
                  throw a(var6);
               }
            }

            if (!var16) {
               long var34 = 9171880149952225555L;
               long var35 = 9170705027047904706L;
               var4.λ.createNewFile();
               var10006 = 9171880149952225555L;
               BufferedWriter var5;
               BufferedWriter var36 = var5 = new BufferedWriter(new FileWriter(var4.λ));
               short var47 = 5564;
               long var55 = 7360997633552832314L ^ var1;
               long var56 = 9172966675287266502L;
               String var48 = "Goodbye, !p\\r\\nBye, !p\\r\\nCya, !p";
               long var57 = 9174175864735935756L;
               var36.write(var48);
               long var37 = 9172172061069073084L;
               var5.close();
            }
         } catch (Throwable var8) {
            long var18 = 9173909132484761052L;
            ILogger var11 = this.getLogger();
            short var19 = 17781;
            long var39 = 5018683902377494513L ^ var1;
            long var40 = 9170099389947961803L;
            String var20 = C_78E698.ġ("<enc:39b5d60>");
            var10004 = 3 & 5;
            Object[] var41 = new Object[3 & 5];
            int var67 = 1;
            var67 = 3 >> 2;
            boolean var100 = true;
            var41[var67] = var8;
            d<"º">(var11, var20, var41, 9171092668091477444L, var1);
         }

         var17 = this;
      }

      int var58 = 1;
      Setting[] var38 = new Setting[5];
      var58 = (boolean)1;
      var58 = 3 >> 2;
      int var81 = 1;
      long var82 = 9172467848964608302L;
      var38[var58] = this.ҕ;
      var58 = 4 ^ 5;
      var81 = 4 ^ 5;
      long var84 = 9173479647098448728L;
      var38[var58] = this.Ԋ;
      boolean var85 = true;
      long var86 = 9173216760294188145L;
      var38[2] = this.ï;
      var85 = true;
      long var88 = 9172409813515568029L;
      var38[3] = this.ǭ;
      var85 = true;
      long var90 = 9174949761764636135L;
      var38[4] = this.Τ;
      d<"º">(var17, var38, 9171726475424569596L, var1);
   }

   static {
      b();
      long var0 = a ^ 41126260637493L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[15];
      int var7 = 0;
      String var6 = "`¸ð\u000f\u0094T\u009d\u009cb»ñ\np\u0090'\u0006@\u001f-@¡\u0005 ?èÐÙ\u0005ÚýG1\u0092'¬%>öÏ\u0010ñD\u0094ÁÄý4N¸8ÊÃ\u0099®`Ò\u001cëç\t¤K\\ô\u0080\u0014§5\r®R½mÖ#\u009cÃ\u001fÓ5å(º®\u0010ÃÄ/ÙÆ\u007f®\u008dm\u001e$BÄ\u0019\u0004Ñ\u0002¸\u0080;\u007fÙ5ÁûÓ¨uä\u008f:/ø±4f\u00048\u000b(VCD\u0002\u0099ç|#\u0087y.\u008b\u000e\u0084ê)·¤A\u009c\u0002\u00956÷ÄØÇNoH\u0091j\u0097ÁSÓ·8ÄðªêË$\u0014²5¥ªÚCÔRÖ \u0001ûNÀz\u0093'`i¶\nc²\u0011Ú\b\u00ads¿¥ã·O¸¥±Ôë\ts`\u0004\u0010kFÏ\u0090}Õ\u0098M'-ÚÜ;F¸\u0013XÎ×\u0091\u0018R_\u009b¨\u00943Î\u0081vÉ\u0081Ô\u0084ãY\fä^\u0081\u001e¹]×yD\u0085-*×hi«¤\u0087\u0001\u007f\u001cÃlö\u001c\tûô\u00197¶\u000eÄ\u001cm¿\u0017\u001dd\u0002á(½Å¢\u00ad\u009f:>í\u007f!õ\u007f\u0000\u0016\u008fk×ÿÛäöÄ;éJ\u0084@igIzLmþ\u0084 ¨_X\u0091ä&})\bF\u000eagúø\u0002\u0098\r\u008flä°\u0093¤\u0083\u0001?\u0080Ê¯yíí\u009a\u000eø¥(~3\u008d&âýí\u008b\u0003Zn\u0091:¡G²\t\u0010A½C_&\u009fY8ªô)\u0091¾¢¼c\u0010\u0084 \u0010xÓ\u0006«ñ·\u001a¼~D¶\u0088\u008apÁUy \u001f;ÅBöþÿ'\u009e\u009c\u00854SÖÚfÐeóÍ«á\u001b 8BBUk\u0080¶;Oá3IÀmh?w\"jxhÇ\u0089ÛÚÇ\u0003\u009cr\u0082\u001f\u0000\u0006\u0088N (\u0090\u0080èÍ¨pø}\u001c\u001e^\u001dÓ¹\u0005-\u000e5pm\u0099ûé\u0089\\\u0001s\u00133ÑË\u008ai\u0004ÇÆ,¸k\u008d\u001cAßYh\u008e5\u0010Sn\u0000Pç\t\u008d\u009bøGÜ6º#xe(ä Î£ºÙ{\u0097[T\n¿\\/×¡Á«Y\u007f[m\u0015Ónd\fòÖ.\u008br`U×\u000b¤\"àá";
      int var8 = "`¸ð\u000f\u0094T\u009d\u009cb»ñ\np\u0090'\u0006@\u001f-@¡\u0005 ?èÐÙ\u0005ÚýG1\u0092'¬%>öÏ\u0010ñD\u0094ÁÄý4N¸8ÊÃ\u0099®`Ò\u001cëç\t¤K\\ô\u0080\u0014§5\r®R½mÖ#\u009cÃ\u001fÓ5å(º®\u0010ÃÄ/ÙÆ\u007f®\u008dm\u001e$BÄ\u0019\u0004Ñ\u0002¸\u0080;\u007fÙ5ÁûÓ¨uä\u008f:/ø±4f\u00048\u000b(VCD\u0002\u0099ç|#\u0087y.\u008b\u000e\u0084ê)·¤A\u009c\u0002\u00956÷ÄØÇNoH\u0091j\u0097ÁSÓ·8ÄðªêË$\u0014²5¥ªÚCÔRÖ \u0001ûNÀz\u0093'`i¶\nc²\u0011Ú\b\u00ads¿¥ã·O¸¥±Ôë\ts`\u0004\u0010kFÏ\u0090}Õ\u0098M'-ÚÜ;F¸\u0013XÎ×\u0091\u0018R_\u009b¨\u00943Î\u0081vÉ\u0081Ô\u0084ãY\fä^\u0081\u001e¹]×yD\u0085-*×hi«¤\u0087\u0001\u007f\u001cÃlö\u001c\tûô\u00197¶\u000eÄ\u001cm¿\u0017\u001dd\u0002á(½Å¢\u00ad\u009f:>í\u007f!õ\u007f\u0000\u0016\u008fk×ÿÛäöÄ;éJ\u0084@igIzLmþ\u0084 ¨_X\u0091ä&})\bF\u000eagúø\u0002\u0098\r\u008flä°\u0093¤\u0083\u0001?\u0080Ê¯yíí\u009a\u000eø¥(~3\u008d&âýí\u008b\u0003Zn\u0091:¡G²\t\u0010A½C_&\u009fY8ªô)\u0091¾¢¼c\u0010\u0084 \u0010xÓ\u0006«ñ·\u001a¼~D¶\u0088\u008apÁUy \u001f;ÅBöþÿ'\u009e\u009c\u00854SÖÚfÐeóÍ«á\u001b 8BBUk\u0080¶;Oá3IÀmh?w\"jxhÇ\u0089ÛÚÇ\u0003\u009cr\u0082\u001f\u0000\u0006\u0088N (\u0090\u0080èÍ¨pø}\u001c\u001e^\u001dÓ¹\u0005-\u000e5pm\u0099ûé\u0089\\\u0001s\u00133ÑË\u008ai\u0004ÇÆ,¸k\u008d\u001cAßYh\u008e5\u0010Sn\u0000Pç\t\u008d\u009bøGÜ6º#xe(ä Î£ºÙ{\u0097[T\n¿\\/×¡Á«Y\u007f[m\u0015Ónd\fòÖ.\u008br`U×\u000b¤\"àá"
         .length();
      char var5 = 16;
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
                     c = new String[15];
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

                  var6 = "<ÇrÜk²ë\u0095\u009f\b\u008f\nñR©ë\u0010«\u0010Â¾¬ö\u0086à\u000eÙW\u0000Î>c\u000e";
                  var8 = "<ÇrÜk²ë\u0095\u009f\b\u008f\nñR©ë\u0010«\u0010Â¾¬ö\u0086à\u000eÙW\u0000Î>c\u000e".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15835;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_DF8A46", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_DF8A46" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 1;
               case 1 -> 48;
               case 2 -> 15;
               case 3 -> 19;
               case 4 -> 40;
               case 5 -> 47;
               case 6 -> 54;
               case 7 -> 14;
               case 8 -> 62;
               case 9 -> 8;
               case 10 -> 37;
               case 11 -> 33;
               case 12 -> 41;
               case 13 -> 42;
               case 14 -> 5;
               case 15 -> 21;
               case 16 -> 55;
               case 17 -> 49;
               case 18 -> 36;
               case 19 -> 10;
               case 20 -> 12;
               case 21 -> 53;
               case 22 -> 50;
               case 23 -> 9;
               case 24 -> 11;
               case 25 -> 26;
               case 26 -> 51;
               case 27 -> 29;
               case 28 -> 25;
               case 29 -> 22;
               case 30 -> 18;
               case 31 -> 27;
               case 32 -> 44;
               case 33 -> 52;
               case 34 -> 43;
               case 35 -> 6;
               case 36 -> 7;
               case 37 -> 32;
               case 38 -> 13;
               case 39 -> 38;
               case 40 -> 58;
               case 41 -> 0;
               case 42 -> 57;
               case 43 -> 39;
               case 44 -> 2;
               case 45 -> 45;
               case 46 -> 35;
               case 47 -> 56;
               case 48 -> 4;
               case 49 -> 59;
               case 50 -> 28;
               case 51 -> 30;
               case 52 -> 3;
               case 53 -> 17;
               case 54 -> 23;
               case 55 -> 60;
               case 56 -> 20;
               case 57 -> 31;
               case 58 -> 63;
               case 59 -> 24;
               case 60 -> 61;
               case 61 -> 16;
               case 62 -> 34;
               default -> 46;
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
      f[0] = "\u0017K\u000e<\u0017^\u000bQ\f`\rJ\u001bRGq\tB\u001dW\u001d<\fF\bUGӍ";
      f[1] = "5\u0013^k\nb+\u001bD$sr>\u0019`kW\u007f\u0012\u0013X";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\u00128\tk\n|\u00128\u001e7\u0006s\bs\u001e)\u0006f\u000f\u0002HwR%";
      f[4] = "B\u001bO\"O\u0016B\u001bX~C\u0019XPX`C\f_!\n>\u0016";
      f[5] = "'A\u001d\u0003\u0000(,N\fL}0?I\u0005\u0005";
      f[6] = "(DK\rnb-\u000b{\u0005,n";
      f[7] = "7&f\u0001Ly7&q]@v-mqC@c*\u001c!\u001e\u0011";
      f[8] = "\u0007>u%[\t\u0007>byW\u0006\u001dubgW\u0013\u001a\u00046?\u0000";
      f[9] = "2@DYVc.ZF\u0005Lw>Y\r\u0014Kd8\u001cP\u0012Pb4\\DYws)FJ\u0019C";
      f[10] = "3\u000b\u0004g7c8\u0004\u0015(Vm3\u000f\u0011r";
      f[11] = "\\S,\u000bTd@I.WNpPJeFIcV\u000f8@ReZO,\u000bhd^C.WutGU\"KA";
      f[12] = "-\u00009\n]\u00131\u001a;VG\u0007!\u0019pGC\u000f'\u001c*\nF\u000b2\u001epȍ";
      f[13] = "5wvFV;)mt\u001aL/9n?\u000bK<?+b\rP:3kvFa /hB\rP:3kv";
      f[14] = ";c@\u0010g*'yBL}>7z\t]y61\u007fS\u0010|2$}\tѪ";
      f[15] = "\n\".KaU\n\"9\u0017mZ\u0010i9\tmO\u0017\u0018lV8";
      f[16] = int.class;
      g[16] = "java/lang/Integer";
      f[17] = "%\u0006\u00000\u0012_9\u001c\u0002l\bK)\u001fI}\u000fX/Z\u0012j\tF9Z3w\rO8";
      f[18] = double.class;
      g[18] = "java/lang/Double";
      f[19] = boolean.class;
      g[19] = "java/lang/Boolean";
      f[20] = "\u0005QTg\u007f*\u000e^E(\u0005.\u001d_Ug3*\n";
      f[21] = "\u0002\b\t2Hd\u001e\u0012\u000bnRp\u000e\u0011@\u007fVx\b\u0014\u001a2[a\u0004T\u001bhS}\u001eT-t[e8\u000e\u0007pI";
      f[22] = "9{Q9\u001eA9{Fe\u0012N#0F{\u0012[$A\u0017\"E\u0019";
      f[23] = "\u000e$8\u0011\">\u0012>:M8*\u0002=q\\<\"\u00048+\u00111;\bx9Z1?\u0014$:\u0011=$\u0005#3Z~\u0006\u000e2*S5";
      f[24] = "\u0002W$?Hr\u001eM&cRf\u000eNmrUu\b\u000b-~Nn\u000bL pNn\u0002Km_Us\u0004C*r[s\u0004J-ECw\b";
      f[25] = "C\\z\u001a]*HSkU5*F\\x";
      f[26] = float.class;
      g[26] = "java/lang/Float";
      f[27] = "qOWS\u00041mUU\u000f\u001e%}V\u001e\u001e\u001a-{SDS\u00174w\u0013w\u0011\u0019&\u007fQC";
      f[28] = ":[8\u0013\u0005\b&A:O\u001f\u001c6Bq^\u0018\u000f0\u0007,X\u0003\t<G8\u00135\u0012:E:\\\u0019.0]+T\u0019\u001a";
      f[29] = "n>q?n m0)8)\"aqW?4&";
      f[30] = "z3\u0014w\u0012yf)\u0016+\bmv*]:\u000f~po\u001f6\u0007k|/\u0014w)@z&\u0014<\u0012";
      f[31] = "W4LC^\u0015~\rPY\\Id\u0019@Z\u0017Xc\nF\u001fJ^x\fJ_^\u0015_\u001dWEPUkC";
      f[32] = "J3\u0003RLMO|7F\u0004BE \u0010W5VI&\u0010A";
      f[33] = "i4\u001c\u007f`\u0010u.\u001e#z\u0004e-U2~\fc(\u000f\u007fs\u0015oh\u001d4s\u0011s4\u001e\u007f\u007f\nb3\u00174<(i\"\u000e=w&g2\u001e6}\u0017\u007f";
      f[34] = "9=4\u0013{z%'6Oan5$}^f}3a?Rnh?!4\u0013@C9(";
      f[35] = "\u0001w\u0015l\u0012<tW\u001ec\u0003s\u0015Y\u0015h\u0007)a";
      f[36] = "\u00075\u0001@1_\u001b/\u0003\u001c+K\u000b,H\r/C\r)\u0012@*G\u0018+HՑ";
      f[37] = "\f&\u001aB0a\u0010<\u0018\u001e*u\u0000?S\u000f.}\u0006:\tB#d\nz/\u00191|\u0006&5\r!\u007f\"\u00044";
      f[38] = "\u0002y&<u{\tv7s\u0019x\u0007t5<5";
      f[39] = "\u0019\u000f\u0011IN&\u0005\u0015\u0013\u0015T2\u0015\u0016X\u0004P:\u0013\u0013\u0002I]#\u001fS\u0003\u000e\u0012$\u001f\u0013\u0012\bK}\u0015\u0012\u0018\u0013Y+\u0002S5\bR'\u0013\u0005\u0002&_'\u001f\u0012\u0018";
      f[40] = "Z/\u00132\u0000yF5\u0011n\u001amV6Z\u007f\u001eeP3\u00002\u001baE1ZŠ";
      f[41] = "o#o\u0001 Wq+uNhWk!m\taL+\u0000v\u000fbGd,J\u0015~Ri+|\u0012";
      f[42] = "<Ahy\u0000; [j%\u001a/0X!4\u001e'6]{y\u0013>:\u001dj!\u0017 '@!9\u0017:$\\}<\\\u000b%Va#\"\"2Jj%1!=]j4\u0006'<]+\u0016\u0011::\\a";
      f[43] = "%ulc\u0011U9on?\u000bA)l%.\u000fI/i\u007fc\u0002P#)x4\u0010T/j%\u00041E&f\u007f$\fN\u0007fe,\u0004E8";
      f[44] = "us\u0016}a2us\u0001!m=o8\u0001?m(hIQf8o";
      f[45] = "t8,/G\u0018h\".s]\fx!ebY\u0004~$?/T\u001drd.wP\u0003o9eoP\u0019l%9j\u001b(m/%ue\u0001z3.sv\u0002u$.bA\u0004t$";
      f[46] = "\u0000\u001d\u0007/lR\u001e\u0015\u001d`\u0003U\u0018\u001d\b\u0002+T\u001e";
      f[47] = "S\u0017\u001c\u000e%$VX(\u001am+\\\u0004\u000f\u000bY(X\u0012\u000f\u001d";
      f[48] = "\u001d\u001bk]5\u0013\u0003\u0013q\u0012I\u0007\u0019\u001erQ";
      f[49] = "XR\u0013`\u0001DLW\u0005P\nM[2P4\\\u001cA\b\u000fkTB'\r\u000biYF\u001dRTa\u0007 ";
      f[50] = "\u00009\u0019wh.\u0015sMj\u0003(\u0013es-gxCoIr8p\u001d\t\u001ft:,\u0014f\u000bhm\u007f\u007f";
      f[51] = "]\u0010a2wzP\u0011alN.\u0002\u0007ys5K\r\r!d%$\u0019\u0011v7N";
      f[52] = "0fg2]\u00120:tNƮr5l`1CCi\u007f*$$Nuz!w\u0015Ctz\u007fN\u001f\u001dt|}\u007fC\u000e>i\u001a";
      f[53] = "KB*?Z%I\u0012j635\u0018WD=W'\u0018+%0\nf\u0013\u0011zo\u00028u";
      f[54] = "U20v\u001fzUn#\nϊ\u001a[n {\u001c\"\u00199u2";
      f[55] = "!jNO\u001fh;dXG\u007fq%AAQ\u0012\r~tY\u000eF<suYP\u007f";
      f[56] = "k<fR\u001do}hkR%=ipSGJ=iv\u0017CYn<0'\u001d\u001bn4\f";
      f[57] = "HN\u0013FJ8RSGC)~KG\u0002SE\u0006IY\u0005LKo@P\u001a])jD\u0005\u0014UF~XRG>";
      f[58] = "V-Z5P^S,\u0002'iH\fxY:>\u001fU%\u0005VR\u001e\nv\u0004.W\u001fRd";
      f[59] = "i\u0018e[I\u001biDv'Y{:BgFR\u0014f\u0011qL0\u0016h\u0002yE_J;\u0014s'";
      f[60] = "<m\u0002>_c/,Sf'u\"vYjNy\u001bxYzJ\u001f)w\u0004jLp=kS9'";
      f[61] = "\u0004R4Fm\u0000^X*Q\u000fB\u001bS/E\u000f\u0006\u000eH,O>Z\u001d\u00029(6ZQ\u0003/TnA\u001c\bS";
      f[62] = "gBmlW\u0005xI}j9\u0019uYnEX\u0005u09nC\u001c\u007f\u0001e}\t\t\u0018";
      f[63] = "6\u0004s\u00068+\"\u0001e6$25d0Res/^o\rm-I[k\u000f`)s\u00044\u0007>Ov\u00006\n:u)_>T\\";
      f[64] = "\"7p\u007fL\u001d)0z0r+\u0004EJ\u000e\u0014[\"}(s\u001f\\(2";
      f[65] = "*L F8>4\u0018tEQ\u0011\u0011<\u000b*-b;\u0011$G36o\u0012";
      f[66] = "1]~\\po8S9K\u001fB\u0013x\u000fcSWIA&\u0019fc*H(^q";
      f[67] = "\u001f.Tj\u0018/\u001frG\u0016գO\u00103\u0013h\u0018t\u001dqBn";
      f[68] = "%\u0012\u0014\rX;%N\u0007qҍ[ \u0018\u0013\u000eFj|\u000bY\u001b!g`\u000eRH\u0010ja\u000e\fq\u0018<+F\u0015\r@'fMi";
      f[69] = "}\rs$\u0013\u0011hG'9x\u0011oA\u0019+\u0015\fyOz0AC~=&%ABd\u0007yzI\u001c\u0002";
      f[70] = "1%u:\u0019@'\u007ft2!C%iX,GB)zK\"]LHvv%[L-lx3S,";
      f[71] = "3]\u000b;nI \u001cZc\u0016K#EIoQ[JMR;{^%YNl(53]\u000b;nI \u001cZc\u0016";
      f[72] = "#=JrE1x7\u000ewz+\u0013t_o\u0005-\"(L%\u0010J";
      f[73] = "\u000e@y\u0011)K\u0003AyO\u0010\u0017BZ{Vkz^]9G{\u0015JAn\u0014\u0010";
      f[74] = "\t^\u001d0[D\u0010H\u001bf<Qs\t\u001f#C\u001aBU\fiV}H]\n&[L\u0014N@3<";
      f[75] = "}ORc^\u0006!\\\u0018v9M+XLuRZ\u000fDL\u001c\u0002X<_O-^KvJ('VM9G\u0019{E\u0007, \u0013sCH!\u0011O`\t]F";
      f[76] = "I\u0003tl\u0012vS\rbdriG\u001d}r\f~*]ul\rt\u001b\u0001f&\u0018\u0013I\u0003tl\u0012vS\rbdr";
      f[77] = "Mo\u0012\u0007_wQj\u0013\u001f<|^s'\t@rTin\u001e\r~_f\u0003\u0000Y*\\\u000f";
      f[78] = "o=r7s\u0013oaaKís3;c'7\u001d62qw";
      f[79] = "6\u007food\u0013-fl/\u0001\u00032jz#_\u00042p~_`R=fv&p\u001d;b\u0013";
      f[80] = "*l&\u001d]\u0006h;sT'Ew)\u0015\r\\_p4/\r[O\u001a.,\u0015\u001dWq72\u0000X>*l&\u001d]\u0006h;sT'";
      f[81] = "K2OB+m\u00118QUI;J5SAIiIb\u0019P51R/\u0012,";
      f[82] = "~HNe\b+~\u0014]\u0019ƔK\"N_uL%'GM%";
      f[83] = "J8\nGk;C6MP\u00045K!_Z\u007fX\r8\u000f\u0002bbRg\u0007\\\u00044Te[Uk H2\b>";
      f[84] = "N9\u0005-.N\bk]0\u0010Y\u0012=\u0001\"G\u000eLjYN-O\u0001)Y,-P\u0015;";
      f[85] = "\u000eN\u001982?\u000e\u0012\nDӖ_\u0001S^:2d\f\u0011\u000f<";
      f[86] = "\b_'H@a\u0005\u001b.O:\u007f\u0018X7HVMH\u001bn\u0010\u000b\u001aNK-P]+\u0012XgE:v\u0013\u001d:DUb\u000fJi/";
      f[87] = "ekk\b\u0000}5unI}!.us\u001f\u0014\"Ts\u007f\u000b\u000647h+D\u0001F";
      f[88] = "\u007f8o)s^/&jh\u000e\b77\u007f<ueq./dh_.q':\u000e\t(s{3a\u001d4$(X";
      f[89] = "/&g\u0014\u0006P\"3\"\u0015yT,%=\b\u0015f}baPA1z6'\u0010\u001e\u0000&%m\u0005y\u000b8 b\u0016\u001aC3:fo";
      f[90] = "D\u0010ag>4QZ5zU ZRf\u0002?6I[ya$b\u0006\\\u000b";
      f[91] = "r:/\u0018|*dn\"\u0018Dmpe?\u00118zgQ3\u00168v{e%j ope9\u0013#x`i^S#',v\"\u000b8j'\n";
      f[92] = "3\u0006*\u00195g9\u0002%\u0006\nF\u001a2\u0007ge}6\u0002\u007f\u0007oy9\u001d";
      f[93] = "y\u007f8Ezty#+9ΰ\u0014{a<\u0002:%v`<\\";
      f[94] = "\f\f~\r\u007fR\u0016\u0011*\b\u001c\u0016\u000b\u0005y\t\u001cU\u0001N%\t`\r\u001a\u0003.u";
      f[95] = "Lv(\u0004/_Wo+DJ_E`)Y\rO,ek_!DUu$Y%!Lv(\u0004/_Wo+DJ";
      f[96] = "\f\r4mK\u0006\u0006\u0012\"=u\u0017\u0010\n5wuA\u0005\n-jD\u001d\u0016@8\r\u0012\u0005\u000b\bmb\u0012F\b\u000eR4\u0012J[\f.l\t\u0007Pp";
      f[97] = "1a\u0005:=uyj\u001f>Dsfd\u001cb(A1'B4~\u00160 \u001bf}n5!CtD,raC|'dy{G\u0005";
      f[98] = "\u0015uH\r\u001f_\u001c{\u000f\u001apu)Ut\f\u0014\u0000\u0014~\u0017\u0005\u001aG\u0003";
      f[99] = "9\u0017\"\u000e*B/M#\u0006\u0012A-[\u001e\u0012vG<F#\u0019WG&N+\u0012h.=\u0019{Ft@{F'C\u0012";
      f[100] = "c(aG%>36d\u0006XB\u001c\u0014\u0018\u0007*|#'#W4yb";
      f[101] = "\u0004q6D\"b\u001a%bGKb\u0001=2L0\u000fG$b\u0014-5\u0018{jJKc\u001ey6C$w\u0002.e(";
      f[102] = "\u007fWg<\u0003hkRq\f\fkfKrm\u0001wCZj\fXh9\u000b}6\u000771U\u001b`\u00015m\\tt\u001db>7";
      f[103] = "}\\\u001b$VBrE_g)\u0017y]E~E%(\u001c\u001a#\u0018r/N_fNCs]\u0015s)Ks\u0011\u0014eU\u0013h\\\u001f\u0019";
      f[104] = ">e\fbfv>z\u0018pZzbp\u001aw\r/2!B\u001b3i= \u0001+<pyc";
      f[105] = "`i\u001a Io|l\u001b8*dsu ,Of\u001e2\t?Ul/n\u001au@\u000b";
      f[106] = "\u007f\u00136\u001c\u0019Vr\u00126B \f9\u0005&[M!.\u0017\u0001FD\nC\u0004)\u001eM\f,\u00105I\u001eg";
      f[107] = "!^*F7k6@9GS,6E-KS:3\u001e0H27&[17j3|\u00157K2(1\u001eK";
      f[108] = "O;Uw=;YoXw\u0005}MmHCbzAeEnlzAlB\u0005j|Ju\u001be`xEj$>j|_l\u0015by6J\u000bNhw}RhU<8z 2C54z\\jXx?\u0006";
      f[109] = "\n#\u0000\u0005W&\u0007\"\u0000[nx[$0T\u0015pR%\u0005S6~J8y\u0005\u0001mI?HY\u0012'\\X";
      f[110] = "fQ\u0010G \u001ef\r\u0003;Ƚ~dO\u0014\u0000`OiN\u0014^";
      f[111] = "qyh(uvo-<+\u001c_@\u0001[\t\u001cg<%i-qyhqj";
      f[112] = "c0\u0016\u00041!cl\u0005xվA\"5\u0017H,%60\u0001";
      f[113] = "D\u0018\u0006)En\u0018\u000bL<\"?\u0016\f\u001c\u001dE3\u0012w\u0016;P$\r\u0014\ro\u001f#\u007f";
      f[114] = "Va`\u007f_K\u0006\u007fe>\";'ZE\u000e\u0013\u0002\u001ebd5C\u001c\u001b#";
      f[115] = "$oQR\u0017?5z\t\u0007vŷ^/\\A\t9osO\u000b\u001c^e{ID\u0011o9h\u0003Qv";
      f[116] = "382Z\u001513d!&ēQg/%^\u000fo}2q[";
      f[117] = "avod\u0010[bui2\u007f\\k\u000b-2\u001fZ>rk`GG";
      f[118] = "\u0012Jmsc!T\u00151v\u0005.\u0014:(+h)\u0003ti%\u007f0\bE565%o\u00184sh$\u0000\f($;O";
      f[119] = "|\u0001u)Oqc\ne/!|g\u0014a)!.dC+8]v\u007f\u000e D";
      f[120] = "\u000e-\u0010UO/\u001a(\u0006e@/\u001c$\u0016e\u0012,A|\u0010\u0019J7\fwl";
      f[121] = "PpBTH=Qd\\Pv=MiDs\u0010' sU@\r)Ch\u0001\u000f\n[JtJI\u00048Q \u0005Nv";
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
               var12 = D(770251470907591L, 0L);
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
               var23 = D(770251470907591L, 0L);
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
               var23 = D(770251470907591L, 0L);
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
         if (var8 != 'O' && var8 != 201 && var8 != 'k' && var8 != 249) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_DF8A46" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
