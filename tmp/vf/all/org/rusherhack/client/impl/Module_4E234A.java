package org.rusherhack.client.impl;

import com.google.common.util.concurrent.AtomicDouble;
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
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_4E234A extends ToggleableModule {
   private final BooleanSetting Ӂ;
   private final BooleanSetting ԕ;
   public static Module_4E234A ĺ;
   private final BooleanSetting Ʈ;
   private final NumberSetting<Integer> E;
   private boolean ƀ;
   private final BooleanSetting Ҏ;
   private class_1304 с;
   private final BooleanSetting Ƨ;
   private final Queue<Integer> ơ;
   private final WeakHashMap<Integer, Long> Ƅ;
   private final BooleanSetting ѐ;
   private final BooleanSetting Ұ;
   private final Timer ω;
   private final NumberSetting<Integer> ϝ;
   private final NumberSetting<Double> Ϝ;
   private final BooleanSetting φ;
   private static final long a = C_D10D50.a(-7046847233278844963L, 1411945253313493958L, MethodHandles.lookup().lookupClass()).a(121333235340963L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[182];
   private static final String[] l = new String[182];

   private boolean ʦ(
      int param1, class_1799 param2, class_1304 param3, double param4, AtomicInteger param6, AtomicReference<class_1799> param7, AtomicDouble param8
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 95895214851549
      // 006: lxor
      // 007: lstore 9
      // 009: ldc2_w 7170595993164995742
      // 00c: lload 9
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 013: astore 11
      // 015: aload 0
      // 016: aload 2
      // 017: astore 0
      // 018: astore 2
      // 019: aload 0
      // 01a: aload 11
      // 01c: ifnonnull 034
      // 01f: ifnull 057
      // 022: goto 033
      // 025: ldc2_w 7170485407602652178
      // 028: lload 9
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast java/lang/MatchException
      // 02f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 032: athrow
      // 033: aload 0
      // 034: ldc2_w 7172395560381645342
      // 037: lload 9
      // 039: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 11
      // 040: ifnonnull 076
      // 043: ifeq 06a
      // 046: goto 057
      // 049: ldc2_w 7170485407602652178
      // 04c: lload 9
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/lang/MatchException
      // 053: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 056: athrow
      // 057: bipush 0
      // 058: bipush 1
      // 059: dup
      // 05a: pop2
      // 05b: ireturn
      // 05c: ldc2_w 7170485407602652178
      // 05f: lload 9
      // 061: pop2
      // 062: pop2
      // 063: checkcast java/lang/MatchException
      // 066: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 069: athrow
      // 06a: aload 0
      // 06b: aload 3
      // 06c: ldc2_w 7184117702124316376
      // 06f: lload 9
      // 071: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 11
      // 078: ifnonnull 0c6
      // 07b: ifne 0a4
      // 07e: goto 08f
      // 081: ldc2_w 7170485407602652178
      // 084: lload 9
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/lang/MatchException
      // 08b: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08e: athrow
      // 08f: bipush 2
      // 090: bipush 5
      // 091: iand
      // 092: bipush 1
      // 093: dup
      // 094: pop2
      // 095: ireturn
      // 096: ldc2_w 7170485407602652178
      // 099: lload 9
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast java/lang/MatchException
      // 0a0: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a3: athrow
      // 0a4: aload 2
      // 0a5: ldc2_w 7172986107040193231
      // 0a8: lload 9
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/Module_4E234A.Ƨ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0af: ldc2_w 7185338153836279081
      // 0b2: lload 9
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b9: checkcast java/lang/Boolean
      // 0bc: ldc2_w 7171038008692850282
      // 0bf: lload 9
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c6: aload 11
      // 0c8: ifnonnull 111
      // 0cb: ifne 129
      // 0ce: goto 0df
      // 0d1: ldc2_w 7170485407602652178
      // 0d4: lload 9
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast java/lang/MatchException
      // 0db: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0de: athrow
      // 0df: aload 0
      // 0e0: aload 11
      // 0e2: ifnonnull 12a
      // 0e5: goto 0f6
      // 0e8: ldc2_w 7170485407602652178
      // 0eb: lload 9
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast java/lang/MatchException
      // 0f2: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f5: athrow
      // 0f6: ldc2_w 7172651733742997699
      // 0f9: lload 9
      // 0fb: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: goto 111
      // 103: ldc2_w 7170485407602652178
      // 106: lload 9
      // 108: pop2
      // 109: pop2
      // 10a: checkcast java/lang/MatchException
      // 10d: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 110: athrow
      // 111: ifeq 129
      // 114: bipush 3
      // 115: bipush 3
      // 116: ixor
      // 117: bipush 1
      // 118: dup
      // 119: pop2
      // 11a: ireturn
      // 11b: ldc2_w 7170485407602652178
      // 11e: lload 9
      // 120: pop2
      // 121: pop2
      // 122: checkcast java/lang/MatchException
      // 125: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 128: athrow
      // 129: aload 0
      // 12a: ldc2_w 7169976530294437432
      // 12d: lload 9
      // 12f: invokedynamic B (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: f2d
      // 135: dstore 12
      // 137: aload 2
      // 138: ldc2_w 7171396952182411329
      // 13b: lload 9
      // 13d: pop2
      // 13e: pop2
      // 13f: getfield org/rusherhack/client/impl/Module_4E234A.ѐ Lorg/rusherhack/core/setting/BooleanSetting;
      // 142: ldc2_w 7185338153836279081
      // 145: lload 9
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14c: checkcast java/lang/Boolean
      // 14f: ldc2_w 7171038008692850282
      // 152: lload 9
      // 154: pop2
      // 155: pop2
      // 156: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 159: aload 11
      // 15b: ifnonnull 1fd
      // 15e: ifeq 1db
      // 161: goto 172
      // 164: ldc2_w 7170485407602652178
      // 167: lload 9
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast java/lang/MatchException
      // 16e: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 171: athrow
      // 172: dload 12
      // 174: aload 2
      // 175: ldc2_w 7184478271535430567
      // 178: lload 9
      // 17a: pop2
      // 17b: pop2
      // 17c: getfield org/rusherhack/client/impl/Module_4E234A.E Lorg/rusherhack/core/setting/NumberSetting;
      // 17f: ldc2_w 7185338153836279081
      // 182: lload 9
      // 184: pop2
      // 185: pop2
      // 186: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 189: checkcast java/lang/Integer
      // 18c: ldc2_w 7187545574712370535
      // 18f: lload 9
      // 191: pop2
      // 192: pop2
      // 193: invokevirtual java/lang/Integer.intValue ()I
      // 196: i2d
      // 197: ldc2_w 100.0
      // 19a: ddiv
      // 19b: dcmpg
      // 19c: aload 11
      // 19e: ifnonnull 1fd
      // 1a1: goto 1b2
      // 1a4: ldc2_w 7170485407602652178
      // 1a7: lload 9
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast java/lang/MatchException
      // 1ae: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b1: athrow
      // 1b2: ifge 1db
      // 1b5: goto 1c6
      // 1b8: ldc2_w 7170485407602652178
      // 1bb: lload 9
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast java/lang/MatchException
      // 1c2: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c5: athrow
      // 1c6: bipush 5
      // 1c7: bipush 3
      // 1c8: ishr
      // 1c9: bipush 1
      // 1ca: dup
      // 1cb: pop2
      // 1cc: ireturn
      // 1cd: ldc2_w 7170485407602652178
      // 1d0: lload 9
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/MatchException
      // 1d7: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1da: athrow
      // 1db: aload 2
      // 1dc: ldc2_w 7171280785308499232
      // 1df: lload 9
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getfield org/rusherhack/client/impl/Module_4E234A.Ʈ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e6: ldc2_w 7185338153836279081
      // 1e9: lload 9
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f0: checkcast java/lang/Boolean
      // 1f3: ldc2_w 7171038008692850282
      // 1f6: lload 9
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1fd: aload 11
      // 1ff: ifnonnull 282
      // 202: ifne 260
      // 205: goto 216
      // 208: ldc2_w 7170485407602652178
      // 20b: lload 9
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast java/lang/MatchException
      // 212: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 215: athrow
      // 216: aload 0
      // 217: ldc2_w 7170937326524194170
      // 21a: lload 9
      // 21c: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: aload 11
      // 223: ifnonnull 282
      // 226: goto 237
      // 229: ldc2_w 7170485407602652178
      // 22c: lload 9
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast java/lang/MatchException
      // 233: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 236: athrow
      // 237: ifeq 260
      // 23a: goto 24b
      // 23d: ldc2_w 7170485407602652178
      // 240: lload 9
      // 242: pop2
      // 243: pop2
      // 244: checkcast java/lang/MatchException
      // 247: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 24a: athrow
      // 24b: bipush 2
      // 24c: bipush 5
      // 24d: iand
      // 24e: bipush 1
      // 24f: dup
      // 250: pop2
      // 251: ireturn
      // 252: ldc2_w 7170485407602652178
      // 255: lload 9
      // 257: pop2
      // 258: pop2
      // 259: checkcast java/lang/MatchException
      // 25c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25f: athrow
      // 260: aload 2
      // 261: ldc2_w 7183281360553351714
      // 264: lload 9
      // 266: pop2
      // 267: pop2
      // 268: getfield org/rusherhack/client/impl/Module_4E234A.ԕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26b: ldc2_w 7185338153836279081
      // 26e: lload 9
      // 270: pop2
      // 271: pop2
      // 272: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 275: checkcast java/lang/Boolean
      // 278: ldc2_w 7171038008692850282
      // 27b: lload 9
      // 27d: pop2
      // 27e: pop2
      // 27f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 282: aload 11
      // 284: ifnonnull 51a
      // 287: ifeq 4fd
      // 28a: goto 29b
      // 28d: ldc2_w 7170485407602652178
      // 290: lload 9
      // 292: pop2
      // 293: pop2
      // 294: checkcast java/lang/MatchException
      // 297: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 29a: athrow
      // 29b: aload 3
      // 29c: ldc2_w 7183469344417047458
      // 29f: lload 9
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 2a6: ldc2_w 7186874208755609781
      // 2a9: lload 9
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 2b0: aload 11
      // 2b2: ifnonnull 51a
      // 2b5: goto 2c6
      // 2b8: ldc2_w 7170485407602652178
      // 2bb: lload 9
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast java/lang/MatchException
      // 2c2: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c5: athrow
      // 2c6: ifeq 4fd
      // 2c9: goto 2da
      // 2cc: ldc2_w 7170485407602652178
      // 2cf: lload 9
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: checkcast java/lang/MatchException
      // 2d6: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d9: athrow
      // 2da: aload 0
      // 2db: ldc2_w 7184043596824903292
      // 2de: lload 9
      // 2e0: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: aload 11
      // 2e7: ifnonnull 42e
      // 2ea: goto 2fb
      // 2ed: ldc2_w 7170485407602652178
      // 2f0: lload 9
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: checkcast java/lang/MatchException
      // 2f7: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2fa: athrow
      // 2fb: ifeq 415
      // 2fe: goto 30f
      // 301: ldc2_w 7170485407602652178
      // 304: lload 9
      // 306: pop2
      // 307: pop2
      // 308: checkcast java/lang/MatchException
      // 30b: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30e: athrow
      // 30f: bipush 5
      // 310: bipush 2
      // 311: ishr
      // 312: dup
      // 313: dup
      // 314: pop2
      // 315: ldc2_w 7174111270738711830
      // 318: lload 9
      // 31a: pop2
      // 31b: pop2
      // 31c: getstatic net/minecraft/class_1893.field_9119 Lnet/minecraft/class_5321;
      // 31f: aload 0
      // 320: ldc2_w 7183580299130911661
      // 323: lload 9
      // 325: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: iadd
      // 32b: i2d
      // 32c: dstore 12
      // 32e: aload 7
      // 330: ldc2_w 7170819797159742506
      // 333: lload 9
      // 335: pop2
      // 336: pop2
      // 337: invokevirtual java/util/concurrent/atomic/AtomicReference.get ()Ljava/lang/Object;
      // 33a: checkcast net/minecraft/class_1799
      // 33d: ldc2_w 7184043596824903292
      // 340: lload 9
      // 342: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: aload 11
      // 349: ifnonnull 3be
      // 34c: ifne 39e
      // 34f: goto 360
      // 352: ldc2_w 7170485407602652178
      // 355: lload 9
      // 357: pop2
      // 358: pop2
      // 359: checkcast java/lang/MatchException
      // 35c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 35f: athrow
      // 360: aload 8
      // 362: dload 12
      // 364: aload 7
      // 366: aload 0
      // 367: aload 6
      // 369: iload 1
      // 36a: ldc2_w 7184708535864493325
      // 36d: lload 9
      // 36f: pop2
      // 370: pop2
      // 371: invokevirtual java/util/concurrent/atomic/AtomicInteger.set (I)V
      // 374: ldc2_w 7170686962948561032
      // 377: lload 9
      // 379: pop2
      // 37a: pop2
      // 37b: invokevirtual java/util/concurrent/atomic/AtomicReference.set (Ljava/lang/Object;)V
      // 37e: ldc2_w 7185255478078228541
      // 381: lload 9
      // 383: pop2
      // 384: pop2
      // 385: invokevirtual com/google/common/util/concurrent/AtomicDouble.set (D)V
      // 388: aload 11
      // 38a: ifnull 410
      // 38d: goto 39e
      // 390: ldc2_w 7170485407602652178
      // 393: lload 9
      // 395: pop2
      // 396: pop2
      // 397: checkcast java/lang/MatchException
      // 39a: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 39d: athrow
      // 39e: dload 12
      // 3a0: aload 8
      // 3a2: ldc2_w 7173895476134123877
      // 3a5: lload 9
      // 3a7: pop2
      // 3a8: pop2
      // 3a9: invokevirtual com/google/common/util/concurrent/AtomicDouble.get ()D
      // 3ac: dcmpl
      // 3ad: goto 3be
      // 3b0: ldc2_w 7170485407602652178
      // 3b3: lload 9
      // 3b5: pop2
      // 3b6: pop2
      // 3b7: checkcast java/lang/MatchException
      // 3ba: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3bd: athrow
      // 3be: aload 11
      // 3c0: ifnonnull 414
      // 3c3: ifle 410
      // 3c6: goto 3d7
      // 3c9: ldc2_w 7170485407602652178
      // 3cc: lload 9
      // 3ce: pop2
      // 3cf: pop2
      // 3d0: checkcast java/lang/MatchException
      // 3d3: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d6: athrow
      // 3d7: aload 8
      // 3d9: dload 12
      // 3db: aload 7
      // 3dd: aload 0
      // 3de: aload 6
      // 3e0: iload 1
      // 3e1: ldc2_w 7184708535864493325
      // 3e4: lload 9
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: invokevirtual java/util/concurrent/atomic/AtomicInteger.set (I)V
      // 3eb: ldc2_w 7170686962948561032
      // 3ee: lload 9
      // 3f0: pop2
      // 3f1: pop2
      // 3f2: invokevirtual java/util/concurrent/atomic/AtomicReference.set (Ljava/lang/Object;)V
      // 3f5: ldc2_w 7185255478078228541
      // 3f8: lload 9
      // 3fa: pop2
      // 3fb: pop2
      // 3fc: invokevirtual com/google/common/util/concurrent/AtomicDouble.set (D)V
      // 3ff: goto 410
      // 402: ldc2_w 7170485407602652178
      // 405: lload 9
      // 407: pop2
      // 408: pop2
      // 409: checkcast java/lang/MatchException
      // 40c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40f: athrow
      // 410: bipush 0
      // 411: bipush 1
      // 412: dup
      // 413: pop2
      // 414: ireturn
      // 415: aload 7
      // 417: ldc2_w 7170819797159742506
      // 41a: lload 9
      // 41c: pop2
      // 41d: pop2
      // 41e: invokevirtual java/util/concurrent/atomic/AtomicReference.get ()Ljava/lang/Object;
      // 421: checkcast net/minecraft/class_1799
      // 424: ldc2_w 7184043596824903292
      // 427: lload 9
      // 429: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: aload 11
      // 430: ifnonnull 51a
      // 433: ifeq 4fd
      // 436: goto 447
      // 439: ldc2_w 7170485407602652178
      // 43c: lload 9
      // 43e: pop2
      // 43f: pop2
      // 440: checkcast java/lang/MatchException
      // 443: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 446: athrow
      // 447: aload 2
      // 448: ldc2_w 7171396952182411329
      // 44b: lload 9
      // 44d: pop2
      // 44e: pop2
      // 44f: getfield org/rusherhack/client/impl/Module_4E234A.ѐ Lorg/rusherhack/core/setting/BooleanSetting;
      // 452: ldc2_w 7185338153836279081
      // 455: lload 9
      // 457: pop2
      // 458: pop2
      // 459: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 45c: checkcast java/lang/Boolean
      // 45f: ldc2_w 7171038008692850282
      // 462: lload 9
      // 464: pop2
      // 465: pop2
      // 466: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 469: aload 11
      // 46b: ifnonnull 4fc
      // 46e: goto 47f
      // 471: ldc2_w 7170485407602652178
      // 474: lload 9
      // 476: pop2
      // 477: pop2
      // 478: checkcast java/lang/MatchException
      // 47b: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 47e: athrow
      // 47f: ifeq 4e7
      // 482: goto 493
      // 485: ldc2_w 7170485407602652178
      // 488: lload 9
      // 48a: pop2
      // 48b: pop2
      // 48c: checkcast java/lang/MatchException
      // 48f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 492: athrow
      // 493: dload 4
      // 495: aload 2
      // 496: ldc2_w 7184478271535430567
      // 499: lload 9
      // 49b: pop2
      // 49c: pop2
      // 49d: getfield org/rusherhack/client/impl/Module_4E234A.E Lorg/rusherhack/core/setting/NumberSetting;
      // 4a0: ldc2_w 7185338153836279081
      // 4a3: lload 9
      // 4a5: pop2
      // 4a6: pop2
      // 4a7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4aa: checkcast java/lang/Integer
      // 4ad: ldc2_w 7187545574712370535
      // 4b0: lload 9
      // 4b2: pop2
      // 4b3: pop2
      // 4b4: invokevirtual java/lang/Integer.intValue ()I
      // 4b7: i2d
      // 4b8: ldc2_w 100.0
      // 4bb: ddiv
      // 4bc: dcmpl
      // 4bd: aload 11
      // 4bf: ifnonnull 51a
      // 4c2: goto 4d3
      // 4c5: ldc2_w 7170485407602652178
      // 4c8: lload 9
      // 4ca: pop2
      // 4cb: pop2
      // 4cc: checkcast java/lang/MatchException
      // 4cf: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d2: athrow
      // 4d3: ifle 4fd
      // 4d6: goto 4e7
      // 4d9: ldc2_w 7170485407602652178
      // 4dc: lload 9
      // 4de: pop2
      // 4df: pop2
      // 4e0: checkcast java/lang/MatchException
      // 4e3: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e6: athrow
      // 4e7: bipush 0
      // 4e8: bipush 1
      // 4e9: dup
      // 4ea: pop2
      // 4eb: goto 4fc
      // 4ee: ldc2_w 7170485407602652178
      // 4f1: lload 9
      // 4f3: pop2
      // 4f4: pop2
      // 4f5: checkcast java/lang/MatchException
      // 4f8: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4fb: athrow
      // 4fc: ireturn
      // 4fd: aload 2
      // 4fe: aload 0
      // 4ff: aload 3
      // 500: ldc2_w 7173156124053544123
      // 503: lload 9
      // 505: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: dup2
      // 50b: dstore 12
      // 50d: aload 8
      // 50f: ldc2_w 7173895476134123877
      // 512: lload 9
      // 514: pop2
      // 515: pop2
      // 516: invokevirtual com/google/common/util/concurrent/AtomicDouble.get ()D
      // 519: dcmpl
      // 51a: aload 11
      // 51c: ifnonnull 570
      // 51f: ifle 56c
      // 522: goto 533
      // 525: ldc2_w 7170485407602652178
      // 528: lload 9
      // 52a: pop2
      // 52b: pop2
      // 52c: checkcast java/lang/MatchException
      // 52f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 532: athrow
      // 533: aload 8
      // 535: dload 12
      // 537: aload 7
      // 539: aload 0
      // 53a: aload 6
      // 53c: iload 1
      // 53d: ldc2_w 7184708535864493325
      // 540: lload 9
      // 542: pop2
      // 543: pop2
      // 544: invokevirtual java/util/concurrent/atomic/AtomicInteger.set (I)V
      // 547: ldc2_w 7170686962948561032
      // 54a: lload 9
      // 54c: pop2
      // 54d: pop2
      // 54e: invokevirtual java/util/concurrent/atomic/AtomicReference.set (Ljava/lang/Object;)V
      // 551: ldc2_w 7185255478078228541
      // 554: lload 9
      // 556: pop2
      // 557: pop2
      // 558: invokevirtual com/google/common/util/concurrent/AtomicDouble.set (D)V
      // 55b: goto 56c
      // 55e: ldc2_w 7170485407602652178
      // 561: lload 9
      // 563: pop2
      // 564: pop2
      // 565: checkcast java/lang/MatchException
      // 568: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 56b: athrow
      // 56c: bipush 0
      // 56d: bipush 1
      // 56e: dup
      // 56f: pop2
      // 570: ireturn
   }

   private double Ԧ(class_1799 param1, class_1304 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 30373964445527
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 9
      // 00b: ldc2_w -7995754415831405036
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 014: dconst_0
      // 015: dstore 6
      // 017: astore 5
      // 019: aload 1
      // 01a: aload 2
      // 01b: ldc2_w -7995505510422069047
      // 01e: lload 3
      // 01f: pop2
      // 020: pop2
      // 021: checkcast net/minecraft/class_1304
      // 024: checkcast net/minecraft/class_1799
      // 027: invokestatic org/rusherhack/client/api/utils/ItemUtils.getAttributeModifiers (Lnet/minecraft/class_1799;Lnet/minecraft/class_1304;)Lcom/google/common/collect/Multimap;
      // 02a: ldc2_w -7997590552680896251
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: invokeinterface com/google/common/collect/Multimap.entries ()Ljava/util/Collection; 1
      // 035: ldc2_w -7983318201299830175
      // 038: lload 3
      // 039: pop2
      // 03a: pop2
      // 03b: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 040: astore 8
      // 042: aload 8
      // 044: ldc2_w -7996438196820911817
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04f: ifeq 197
      // 052: aload 8
      // 054: ldc2_w -7996291360196004093
      // 057: lload 3
      // 058: pop2
      // 059: pop2
      // 05a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05f: checkcast java/util/Map$Entry
      // 062: dup
      // 063: astore 0
      // 064: ldc2_w -7983507245668167611
      // 067: lload 3
      // 068: pop2
      // 069: pop2
      // 06a: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 06f: checkcast net/minecraft/class_6880
      // 072: astore 10
      // 074: aload 0
      // 075: ldc2_w -7997206923631903381
      // 078: lload 3
      // 079: pop2
      // 07a: pop2
      // 07b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 080: checkcast net/minecraft/class_1322
      // 083: astore 0
      // 084: aload 5
      // 086: ifnonnull 22e
      // 089: aload 10
      // 08b: ldc2_w -7983384761912011645
      // 08e: lload 3
      // 08f: pop2
      // 090: pop2
      // 091: getstatic net/minecraft/class_5134.field_23724 Lnet/minecraft/class_6880;
      // 094: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 099: aload 5
      // 09b: ifnonnull 0e1
      // 09e: goto 0ae
      // 0a1: ldc2_w -7995891736521161064
      // 0a4: lload 3
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast java/lang/MatchException
      // 0aa: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ad: athrow
      // 0ae: ifne 0e9
      // 0b1: goto 0c1
      // 0b4: ldc2_w -7995891736521161064
      // 0b7: lload 3
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast java/lang/MatchException
      // 0bd: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c0: athrow
      // 0c1: aload 10
      // 0c3: ldc2_w -7996692324194143182
      // 0c6: lload 3
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getstatic net/minecraft/class_5134.field_23725 Lnet/minecraft/class_6880;
      // 0cc: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 0d1: goto 0e1
      // 0d4: ldc2_w -7995891736521161064
      // 0d7: lload 3
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/MatchException
      // 0dd: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e0: athrow
      // 0e1: aload 5
      // 0e3: ifnonnull 04f
      // 0e6: ifeq 042
      // 0e9: aload 0
      // 0ea: ldc2_w -7982730455580726967
      // 0ed: lload 3
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual net/minecraft/class_1322.comp_2449 ()D
      // 0f3: dstore 11
      // 0f5: dload 6
      // 0f7: ldc2_w -7997948344427427894
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getstatic org/rusherhack/client/impl/C_F8C6DA.Ѐ [I
      // 100: aload 0
      // 101: ldc2_w -7981432748418434927
      // 104: lload 3
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual net/minecraft/class_1322.comp_2450 ()Lnet/minecraft/class_1322$class_1323;
      // 10a: ldc2_w -7998157698986910715
      // 10d: lload 3
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual java/lang/Enum.ordinal ()I
      // 113: iaload
      // 114: tableswitch 28 1 3 51 73 118
      // 130: new java/lang/MatchException
      // 133: dup
      // 134: aconst_null
      // 135: dup
      // 136: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 139: athrow
      // 13a: ldc2_w -7995891736521161064
      // 13d: lload 3
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast java/lang/MatchException
      // 143: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 146: athrow
      // 147: dload 11
      // 149: bipush 0
      // 14a: ifne 149
      // 14d: goto 18f
      // 150: ldc2_w -7995891736521161064
      // 153: lload 3
      // 154: pop2
      // 155: pop2
      // 156: checkcast java/lang/MatchException
      // 159: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15c: athrow
      // 15d: dload 11
      // 15f: ldc2_w -7984759699913338910
      // 162: lload 3
      // 163: pop2
      // 164: pop2
      // 165: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 168: ldc2_w -7981580807533715080
      // 16b: lload 3
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 171: ldc2_w -7983384761912011645
      // 174: lload 3
      // 175: pop2
      // 176: pop2
      // 177: getstatic net/minecraft/class_5134.field_23724 Lnet/minecraft/class_6880;
      // 17a: ldc2_w -7981002195288172931
      // 17d: lload 3
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_6880
      // 183: invokevirtual net/minecraft/class_1309.method_45326 (Lnet/minecraft/class_6880;)D
      // 186: dmul
      // 187: goto 18f
      // 18a: dload 11
      // 18c: dload 6
      // 18e: dmul
      // 18f: dadd
      // 190: dstore 6
      // 192: aload 5
      // 194: ifnull 042
      // 197: dload 6
      // 199: aload 2
      // 19a: ldc2_w -7996376766819341597
      // 19d: lload 3
      // 19e: pop2
      // 19f: pop2
      // 1a0: getstatic net/minecraft/class_1304.field_6172 Lnet/minecraft/class_1304;
      // 1a3: ldc2_w -7983012233927949761
      // 1a6: lload 3
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1ac: aload 5
      // 1ae: ifnonnull 1f4
      // 1b1: ifeq 211
      // 1b4: goto 1c4
      // 1b7: ldc2_w -7995891736521161064
      // 1ba: lload 3
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast java/lang/MatchException
      // 1c0: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c3: athrow
      // 1c4: aload 9
      // 1c6: ldc2_w -7996161079911290173
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getfield org/rusherhack/client/impl/Module_4E234A.Ҏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1cf: ldc2_w -7981154435758618717
      // 1d2: lload 3
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d8: checkcast java/lang/Boolean
      // 1db: ldc2_w -7994195296489976608
      // 1de: lload 3
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e4: goto 1f4
      // 1e7: ldc2_w -7995891736521161064
      // 1ea: lload 3
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast java/lang/MatchException
      // 1f0: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f3: athrow
      // 1f4: ifeq 211
      // 1f7: ldc2_w -7995175635541641567
      // 1fa: lload 3
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: getstatic net/minecraft/class_1893.field_9107 Lnet/minecraft/class_5321;
      // 200: aload 1
      // 201: goto 21b
      // 204: ldc2_w -7995891736521161064
      // 207: lload 3
      // 208: pop2
      // 209: pop2
      // 20a: checkcast java/lang/MatchException
      // 20d: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 210: athrow
      // 211: ldc2_w -7997301909737184264
      // 214: lload 3
      // 215: pop2
      // 216: pop2
      // 217: getstatic net/minecraft/class_1893.field_9111 Lnet/minecraft/class_5321;
      // 21a: aload 1
      // 21b: ldc2_w -7981653352895559385
      // 21e: lload 3
      // 21f: pop2
      // 220: pop2
      // 221: checkcast net/minecraft/class_1799
      // 224: checkcast net/minecraft/class_5321
      // 227: invokestatic org/rusherhack/client/C_C69C99.Đ (Lnet/minecraft/class_5321;Lnet/minecraft/class_1799;)I
      // 22a: i2d
      // 22b: dadd
      // 22c: dstore 6
      // 22e: aload 9
      // 230: dup
      // 231: aload 1
      // 232: ldc2_w -7980760225378862544
      // 235: lload 3
      // 236: pop2
      // 237: pop2
      // 238: checkcast net/minecraft/class_1799
      // 23b: invokevirtual org/rusherhack/client/impl/Module_4E234A.š (Lnet/minecraft/class_1799;)Z
      // 23e: istore 8
      // 240: ldc2_w -7994356638050157537
      // 243: lload 3
      // 244: pop2
      // 245: pop2
      // 246: getfield org/rusherhack/client/impl/Module_4E234A.Ұ Lorg/rusherhack/core/setting/BooleanSetting;
      // 249: ldc2_w -7981154435758618717
      // 24c: lload 3
      // 24d: pop2
      // 24e: pop2
      // 24f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 252: checkcast java/lang/Boolean
      // 255: ldc2_w -7994195296489976608
      // 258: lload 3
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 25e: aload 5
      // 260: ifnonnull 278
      // 263: ifeq 319
      // 266: goto 276
      // 269: ldc2_w -7995891736521161064
      // 26c: lload 3
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast java/lang/MatchException
      // 272: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 275: athrow
      // 276: iload 8
      // 278: aload 5
      // 27a: ifnonnull 2c0
      // 27d: ifeq 319
      // 280: goto 290
      // 283: ldc2_w -7995891736521161064
      // 286: lload 3
      // 287: pop2
      // 288: pop2
      // 289: checkcast java/lang/MatchException
      // 28c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 28f: athrow
      // 290: aload 9
      // 292: aload 5
      // 294: ifnonnull 2c5
      // 297: goto 2a7
      // 29a: ldc2_w -7995891736521161064
      // 29d: lload 3
      // 29e: pop2
      // 29f: pop2
      // 2a0: checkcast java/lang/MatchException
      // 2a3: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2a6: athrow
      // 2a7: ldc2_w -7982002164380185703
      // 2aa: lload 3
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: getfield org/rusherhack/client/impl/Module_4E234A.ƀ Z
      // 2b0: goto 2c0
      // 2b3: ldc2_w -7995891736521161064
      // 2b6: lload 3
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: checkcast java/lang/MatchException
      // 2bc: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2bf: athrow
      // 2c0: ifeq 319
      // 2c3: aload 9
      // 2c5: ldc2_w -7982653256266129587
      // 2c8: lload 3
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: getfield org/rusherhack/client/impl/Module_4E234A.с Lnet/minecraft/class_1304;
      // 2ce: aload 5
      // 2d0: ifnonnull 30d
      // 2d3: ifnonnull 302
      // 2d6: goto 2e6
      // 2d9: ldc2_w -7995891736521161064
      // 2dc: lload 3
      // 2dd: pop2
      // 2de: pop2
      // 2df: checkcast java/lang/MatchException
      // 2e2: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e5: athrow
      // 2e6: aload 9
      // 2e8: aload 2
      // 2e9: ldc2_w -7982653256266129587
      // 2ec: lload 3
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: putfield org/rusherhack/client/impl/Module_4E234A.с Lnet/minecraft/class_1304;
      // 2f2: goto 302
      // 2f5: ldc2_w -7995891736521161064
      // 2f8: lload 3
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast java/lang/MatchException
      // 2fe: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 301: athrow
      // 302: aload 9
      // 304: ldc2_w -7982653256266129587
      // 307: lload 3
      // 308: pop2
      // 309: pop2
      // 30a: getfield org/rusherhack/client/impl/Module_4E234A.с Lnet/minecraft/class_1304;
      // 30d: aload 2
      // 30e: if_acmpne 319
      // 311: dload 6
      // 313: ldc2_w 999.0
      // 316: dadd
      // 317: dstore 6
      // 319: dload 6
      // 31b: dreturn
   }

   @Subscribe
   private void М(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 40318312085817
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6960488542670905222
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -6965372978672059022
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/Module_9862F5.ʠ Lorg/rusherhack/client/impl/Module_9862F5;
      // 020: ldc2_w -6961197541542578036
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/impl/Module_9862F5.ʎ ()Z
      // 029: aload 4
      // 02b: ifnonnull 063
      // 02e: ifne 066
      // 031: goto 041
      // 034: ldc2_w -6960632216458376970
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast java/lang/MatchException
      // 03d: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: ldc2_w -6966523984921182151
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/impl/Module_2A52DB.Ȁ Lorg/rusherhack/client/impl/Module_2A52DB;
      // 04a: ldc2_w -6958743327980741025
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/client/impl/Module_2A52DB.ʳ Z
      // 053: goto 063
      // 056: ldc2_w -6960632216458376970
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/MatchException
      // 05f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 062: athrow
      // 063: ifeq 067
      // 066: return
      // 067: aload 1
      // 068: dup
      // 069: ldc2_w -6962448703469849999
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: getfield org/rusherhack/client/impl/Module_4E234A.Ұ Lorg/rusherhack/core/setting/BooleanSetting;
      // 072: ldc2_w -6966222655831406131
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07b: checkcast java/lang/Boolean
      // 07e: ldc2_w -6962329113366707570
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 087: aload 4
      // 089: ifnonnull 0fb
      // 08c: ifeq 0fa
      // 08f: goto 09f
      // 092: ldc2_w -6960632216458376970
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/MatchException
      // 09b: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: aload 1
      // 0a0: invokedynamic test (Lorg/rusherhack/client/impl/Module_4E234A;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_4E234A.lambda$onUpdate$0 (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 0a5: ldc2_w -6966842239815795565
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/util/function/Predicate
      // 0ae: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities (Ljava/util/function/Predicate;)Ljava/util/List;
      // 0b1: ldc2_w -6963748219512519467
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokeinterface java/util/List.isEmpty ()Z 1
      // 0bc: aload 4
      // 0be: ifnonnull 0fb
      // 0c1: goto 0d1
      // 0c4: ldc2_w -6960632216458376970
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/MatchException
      // 0cd: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d0: athrow
      // 0d1: ifne 0fa
      // 0d4: goto 0e4
      // 0d7: ldc2_w -6960632216458376970
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast java/lang/MatchException
      // 0e0: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e3: athrow
      // 0e4: bipush 3
      // 0e5: bipush 5
      // 0e6: iand
      // 0e7: dup
      // 0e8: dup
      // 0e9: pop2
      // 0ea: goto 0fe
      // 0ed: ldc2_w -6960632216458376970
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast java/lang/MatchException
      // 0f6: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f9: athrow
      // 0fa: bipush 0
      // 0fb: bipush 1
      // 0fc: dup
      // 0fd: pop2
      // 0fe: ldc2_w -6965937884275718665
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: putfield org/rusherhack/client/impl/Module_4E234A.ƀ Z
      // 107: aload 1
      // 108: ldc2_w -6965937884275718665
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield org/rusherhack/client/impl/Module_4E234A.ƀ Z
      // 111: aload 4
      // 113: ifnonnull 159
      // 116: ifne 144
      // 119: goto 129
      // 11c: ldc2_w -6960632216458376970
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: checkcast java/lang/MatchException
      // 125: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 128: athrow
      // 129: aload 1
      // 12a: aconst_null
      // 12b: ldc2_w -6964302128054316765
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: putfield org/rusherhack/client/impl/Module_4E234A.с Lnet/minecraft/class_1304;
      // 134: goto 144
      // 137: ldc2_w -6960632216458376970
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast java/lang/MatchException
      // 140: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 143: athrow
      // 144: aload 1
      // 145: ldc2_w -6963126312001181183
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: getfield org/rusherhack/client/impl/Module_4E234A.ơ Ljava/util/Queue;
      // 14e: ldc2_w -6966971715848988248
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 159: aload 4
      // 15b: ifnonnull 188
      // 15e: ifne 187
      // 161: goto 171
      // 164: ldc2_w -6960632216458376970
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast java/lang/MatchException
      // 16d: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 170: athrow
      // 171: bipush 3
      // 172: bipush 5
      // 173: iand
      // 174: dup
      // 175: dup
      // 176: pop2
      // 177: goto 18b
      // 17a: ldc2_w -6960632216458376970
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast java/lang/MatchException
      // 183: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 186: athrow
      // 187: bipush 0
      // 188: bipush 1
      // 189: dup
      // 18a: pop2
      // 18b: istore 0
      // 18c: iload 0
      // 18d: ifeq 284
      // 190: aload 1
      // 191: dup
      // 192: ldc2_w -6960138606054755303
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: getfield org/rusherhack/client/impl/Module_4E234A.ω Lorg/rusherhack/core/utils/Timer;
      // 19b: swap
      // 19c: ldc2_w -6964468488233693876
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: getfield org/rusherhack/client/impl/Module_4E234A.ϝ Lorg/rusherhack/core/setting/NumberSetting;
      // 1a5: ldc2_w -6966222655831406131
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ae: checkcast java/lang/Integer
      // 1b1: ldc2_w -6963909715944957565
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokevirtual java/lang/Integer.intValue ()I
      // 1ba: ldc2_w -6960673068850036037
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 1c3: aload 4
      // 1c5: ifnonnull 299
      // 1c8: goto 1d8
      // 1cb: ldc2_w -6960632216458376970
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: checkcast java/lang/MatchException
      // 1d4: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d7: athrow
      // 1d8: aload 4
      // 1da: ifnonnull 299
      // 1dd: goto 1ed
      // 1e0: ldc2_w -6960632216458376970
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/MatchException
      // 1e9: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ec: athrow
      // 1ed: ifeq 284
      // 1f0: goto 200
      // 1f3: ldc2_w -6960632216458376970
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast java/lang/MatchException
      // 1fc: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ff: athrow
      // 200: aload 1
      // 201: ldc2_w -6963126312001181183
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: getfield org/rusherhack/client/impl/Module_4E234A.ơ Ljava/util/Queue;
      // 20a: ldc2_w -6965273392592402486
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 215: checkcast java/lang/Integer
      // 218: dup
      // 219: astore 5
      // 21b: ifnull 284
      // 21e: iload 0
      // 21f: aload 1
      // 220: aload 5
      // 222: ldc2_w -6963909715944957565
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: invokevirtual java/lang/Integer.intValue ()I
      // 22b: bipush 3
      // 22c: bipush 3
      // 22d: ixor
      // 22e: bipush 1
      // 22f: dup
      // 230: pop2
      // 231: ldc2_w -6966452457050221276
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 23a: ldc2_w -6960958996465811286
      // 23d: lload 2
      // 23e: pop2
      // 23f: pop2
      // 240: getfield org/rusherhack/client/impl/Module_4E234A.Ƅ Ljava/util/WeakHashMap;
      // 243: aload 5
      // 245: ldc2_w -6964725005380306467
      // 248: lload 2
      // 249: pop2
      // 24a: pop2
      // 24b: invokestatic java/lang/System.currentTimeMillis ()J
      // 24e: ldc2_w -6959127397937902652
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 257: ldc2_w -6960372724097653501
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 260: aload 1
      // 261: ldc2_w -6960138606054755303
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: getfield org/rusherhack/client/impl/Module_4E234A.ω Lorg/rusherhack/core/utils/Timer;
      // 26a: ldc2_w -6958273982979802399
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 273: pop
      // 274: goto 18d
      // 277: ldc2_w -6960632216458376970
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast java/lang/MatchException
      // 280: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 283: athrow
      // 284: ldc2_w -6963039535958031988
      // 287: lload 2
      // 288: pop2
      // 289: pop2
      // 28a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28d: ldc2_w -6964081320096066859
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 296: instanceof net/minecraft/class_490
      // 299: aload 4
      // 29b: ifnonnull 2f9
      // 29e: ifeq 2f8
      // 2a1: goto 2b1
      // 2a4: ldc2_w -6960632216458376970
      // 2a7: lload 2
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast java/lang/MatchException
      // 2ad: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b0: athrow
      // 2b1: aload 1
      // 2b2: ldc2_w -6958434106683520216
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: getfield org/rusherhack/client/impl/Module_4E234A.Ӂ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2bb: ldc2_w -6966222655831406131
      // 2be: lload 2
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c4: checkcast java/lang/Boolean
      // 2c7: ldc2_w -6962329113366707570
      // 2ca: lload 2
      // 2cb: pop2
      // 2cc: pop2
      // 2cd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2d0: aload 4
      // 2d2: ifnonnull 2f9
      // 2d5: goto 2e5
      // 2d8: ldc2_w -6960632216458376970
      // 2db: lload 2
      // 2dc: pop2
      // 2dd: pop2
      // 2de: checkcast java/lang/MatchException
      // 2e1: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e4: athrow
      // 2e5: ifeq 38b
      // 2e8: goto 2f8
      // 2eb: ldc2_w -6960632216458376970
      // 2ee: lload 2
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: checkcast java/lang/MatchException
      // 2f4: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f7: athrow
      // 2f8: iload 0
      // 2f9: aload 4
      // 2fb: ifnonnull 336
      // 2fe: ifne 38b
      // 301: goto 311
      // 304: ldc2_w -6960632216458376970
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: checkcast java/lang/MatchException
      // 30d: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 310: athrow
      // 311: ldc2_w -6963039535958031988
      // 314: lload 2
      // 315: pop2
      // 316: pop2
      // 317: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 31a: ldc2_w -6964081320096066859
      // 31d: lload 2
      // 31e: pop2
      // 31f: pop2
      // 320: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 323: instanceof net/minecraft/class_465
      // 326: goto 336
      // 329: ldc2_w -6960632216458376970
      // 32c: lload 2
      // 32d: pop2
      // 32e: pop2
      // 32f: checkcast java/lang/MatchException
      // 332: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 335: athrow
      // 336: aload 4
      // 338: ifnonnull 3ab
      // 33b: ifeq 38c
      // 33e: goto 34e
      // 341: ldc2_w -6960632216458376970
      // 344: lload 2
      // 345: pop2
      // 346: pop2
      // 347: checkcast java/lang/MatchException
      // 34a: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34d: athrow
      // 34e: ldc2_w -6963039535958031988
      // 351: lload 2
      // 352: pop2
      // 353: pop2
      // 354: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 357: ldc2_w -6964081320096066859
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 360: instanceof net/minecraft/class_490
      // 363: aload 4
      // 365: ifnonnull 3ab
      // 368: goto 378
      // 36b: ldc2_w -6960632216458376970
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: checkcast java/lang/MatchException
      // 374: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 377: athrow
      // 378: ifne 38c
      // 37b: goto 38b
      // 37e: ldc2_w -6960632216458376970
      // 381: lload 2
      // 382: pop2
      // 383: pop2
      // 384: checkcast java/lang/MatchException
      // 387: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 38a: athrow
      // 38b: return
      // 38c: aload 1
      // 38d: ldc2_w -6959351659669547818
      // 390: lload 2
      // 391: pop2
      // 392: pop2
      // 393: getfield org/rusherhack/client/impl/Module_4E234A.φ Lorg/rusherhack/core/setting/BooleanSetting;
      // 396: ldc2_w -6966222655831406131
      // 399: lload 2
      // 39a: pop2
      // 39b: pop2
      // 39c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 39f: checkcast java/lang/Boolean
      // 3a2: ldc2_w -6962329113366707570
      // 3a5: lload 2
      // 3a6: pop2
      // 3a7: pop2
      // 3a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3ab: istore 5
      // 3ad: ldc2_w -6963039535958031988
      // 3b0: lload 2
      // 3b1: pop2
      // 3b2: pop2
      // 3b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3b6: ldc2_w -6965514190604226794
      // 3b9: lload 2
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3bf: ldc2_w -6965719673228151180
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: getstatic net/minecraft/class_1304.field_6169 Lnet/minecraft/class_1304;
      // 3c8: ldc2_w -6960834960399608374
      // 3cb: lload 2
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: checkcast net/minecraft/class_1304
      // 3d1: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 3d4: astore 0
      // 3d5: iload 5
      // 3d7: aload 4
      // 3d9: ifnonnull 453
      // 3dc: ifeq 421
      // 3df: goto 3ef
      // 3e2: ldc2_w -6960632216458376970
      // 3e5: lload 2
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: checkcast java/lang/MatchException
      // 3eb: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3ee: athrow
      // 3ef: aload 0
      // 3f0: aload 4
      // 3f2: ifnonnull 4c7
      // 3f5: goto 405
      // 3f8: ldc2_w -6960632216458376970
      // 3fb: lload 2
      // 3fc: pop2
      // 3fd: pop2
      // 3fe: checkcast java/lang/MatchException
      // 401: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 404: athrow
      // 405: ldc2_w -6958901043891536134
      // 408: lload 2
      // 409: pop2
      // 40a: pop2
      // 40b: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 40e: ifeq 4a0
      // 411: goto 421
      // 414: ldc2_w -6960632216458376970
      // 417: lload 2
      // 418: pop2
      // 419: pop2
      // 41a: checkcast java/lang/MatchException
      // 41d: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 420: athrow
      // 421: aload 0
      // 422: aload 4
      // 424: ifnonnull 4c7
      // 427: goto 437
      // 42a: ldc2_w -6960632216458376970
      // 42d: lload 2
      // 42e: pop2
      // 42f: pop2
      // 430: checkcast java/lang/MatchException
      // 433: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 436: athrow
      // 437: ldc2_w -6958603329676268505
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: checkcast net/minecraft/class_1799
      // 440: invokestatic org/rusherhack/client/C_C69C99.ο (Lnet/minecraft/class_1799;)Z
      // 443: goto 453
      // 446: ldc2_w -6960632216458376970
      // 449: lload 2
      // 44a: pop2
      // 44b: pop2
      // 44c: checkcast java/lang/MatchException
      // 44f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 452: athrow
      // 453: ifne 4a0
      // 456: aload 1
      // 457: ldc2_w -6965719673228151180
      // 45a: lload 2
      // 45b: pop2
      // 45c: pop2
      // 45d: getstatic net/minecraft/class_1304.field_6169 Lnet/minecraft/class_1304;
      // 460: ldc2_w -6960929013952596919
      // 463: lload 2
      // 464: pop2
      // 465: pop2
      // 466: checkcast net/minecraft/class_1304
      // 469: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ç (Lnet/minecraft/class_1304;)I
      // 46c: dup
      // 46d: istore 6
      // 46f: bipush -1
      // 470: bipush 1
      // 471: dup
      // 472: pop2
      // 473: if_icmpeq 4a0
      // 476: aload 1
      // 477: iload 6
      // 479: bipush 5
      // 47a: bipush 1
      // 47b: dup
      // 47c: pop2
      // 47d: aload 0
      // 47e: ldc2_w -6958901043891536134
      // 481: lload 2
      // 482: pop2
      // 483: pop2
      // 484: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 487: ldc2_w -6964937591693051005
      // 48a: lload 2
      // 48b: pop2
      // 48c: pop2
      // 48d: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ƅ (IIZ)V
      // 490: goto 4a0
      // 493: ldc2_w -6960632216458376970
      // 496: lload 2
      // 497: pop2
      // 498: pop2
      // 499: checkcast java/lang/MatchException
      // 49c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 49f: athrow
      // 4a0: ldc2_w -6963039535958031988
      // 4a3: lload 2
      // 4a4: pop2
      // 4a5: pop2
      // 4a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a9: ldc2_w -6965514190604226794
      // 4ac: lload 2
      // 4ad: pop2
      // 4ae: pop2
      // 4af: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4b2: ldc2_w -6965735108431175866
      // 4b5: lload 2
      // 4b6: pop2
      // 4b7: pop2
      // 4b8: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 4bb: ldc2_w -6960834960399608374
      // 4be: lload 2
      // 4bf: pop2
      // 4c0: pop2
      // 4c1: checkcast net/minecraft/class_1304
      // 4c4: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 4c7: astore 6
      // 4c9: iload 5
      // 4cb: aload 4
      // 4cd: ifnonnull 534
      // 4d0: ifeq 516
      // 4d3: goto 4e3
      // 4d6: ldc2_w -6960632216458376970
      // 4d9: lload 2
      // 4da: pop2
      // 4db: pop2
      // 4dc: checkcast java/lang/MatchException
      // 4df: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e2: athrow
      // 4e3: aload 6
      // 4e5: ldc2_w -6958901043891536134
      // 4e8: lload 2
      // 4e9: pop2
      // 4ea: pop2
      // 4eb: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 4ee: aload 4
      // 4f0: ifnonnull 5e0
      // 4f3: goto 503
      // 4f6: ldc2_w -6960632216458376970
      // 4f9: lload 2
      // 4fa: pop2
      // 4fb: pop2
      // 4fc: checkcast java/lang/MatchException
      // 4ff: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 502: athrow
      // 503: ifeq 5b6
      // 506: goto 516
      // 509: ldc2_w -6960632216458376970
      // 50c: lload 2
      // 50d: pop2
      // 50e: pop2
      // 50f: checkcast java/lang/MatchException
      // 512: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 515: athrow
      // 516: aload 6
      // 518: ldc2_w -6958603329676268505
      // 51b: lload 2
      // 51c: pop2
      // 51d: pop2
      // 51e: checkcast net/minecraft/class_1799
      // 521: invokestatic org/rusherhack/client/C_C69C99.ο (Lnet/minecraft/class_1799;)Z
      // 524: goto 534
      // 527: ldc2_w -6960632216458376970
      // 52a: lload 2
      // 52b: pop2
      // 52c: pop2
      // 52d: checkcast java/lang/MatchException
      // 530: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 533: athrow
      // 534: aload 4
      // 536: ifnonnull 5e0
      // 539: ifne 5b6
      // 53c: goto 54c
      // 53f: ldc2_w -6960632216458376970
      // 542: lload 2
      // 543: pop2
      // 544: pop2
      // 545: checkcast java/lang/MatchException
      // 548: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 54b: athrow
      // 54c: aload 1
      // 54d: ldc2_w -6965735108431175866
      // 550: lload 2
      // 551: pop2
      // 552: pop2
      // 553: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 556: ldc2_w -6960929013952596919
      // 559: lload 2
      // 55a: pop2
      // 55b: pop2
      // 55c: checkcast net/minecraft/class_1304
      // 55f: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ç (Lnet/minecraft/class_1304;)I
      // 562: aload 4
      // 564: ifnonnull 5e0
      // 567: goto 577
      // 56a: ldc2_w -6960632216458376970
      // 56d: lload 2
      // 56e: pop2
      // 56f: pop2
      // 570: checkcast java/lang/MatchException
      // 573: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 576: athrow
      // 577: dup
      // 578: istore 0
      // 579: bipush -1
      // 57a: bipush 1
      // 57b: dup
      // 57c: pop2
      // 57d: if_icmpeq 5b6
      // 580: aload 1
      // 581: iload 0
      // 582: sipush 2354
      // 585: ldc2_w 6969163788621719649
      // 588: lload 2
      // 589: lxor
      // 58a: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_4E234A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58f: bipush 1
      // 590: dup
      // 591: pop2
      // 592: aload 6
      // 594: ldc2_w -6958901043891536134
      // 597: lload 2
      // 598: pop2
      // 599: pop2
      // 59a: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 59d: ldc2_w -6964937591693051005
      // 5a0: lload 2
      // 5a1: pop2
      // 5a2: pop2
      // 5a3: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ƅ (IIZ)V
      // 5a6: goto 5b6
      // 5a9: ldc2_w -6960632216458376970
      // 5ac: lload 2
      // 5ad: pop2
      // 5ae: pop2
      // 5af: checkcast java/lang/MatchException
      // 5b2: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5b5: athrow
      // 5b6: ldc2_w -6963039535958031988
      // 5b9: lload 2
      // 5ba: pop2
      // 5bb: pop2
      // 5bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5bf: ldc2_w -6965514190604226794
      // 5c2: lload 2
      // 5c3: pop2
      // 5c4: pop2
      // 5c5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5c8: ldc2_w -6960006980845116275
      // 5cb: lload 2
      // 5cc: pop2
      // 5cd: pop2
      // 5ce: getstatic net/minecraft/class_1304.field_6172 Lnet/minecraft/class_1304;
      // 5d1: ldc2_w -6960834960399608374
      // 5d4: lload 2
      // 5d5: pop2
      // 5d6: pop2
      // 5d7: checkcast net/minecraft/class_1304
      // 5da: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 5dd: astore 0
      // 5de: iload 5
      // 5e0: aload 4
      // 5e2: ifnonnull 647
      // 5e5: ifeq 62a
      // 5e8: goto 5f8
      // 5eb: ldc2_w -6960632216458376970
      // 5ee: lload 2
      // 5ef: pop2
      // 5f0: pop2
      // 5f1: checkcast java/lang/MatchException
      // 5f4: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5f7: athrow
      // 5f8: aload 0
      // 5f9: ldc2_w -6958901043891536134
      // 5fc: lload 2
      // 5fd: pop2
      // 5fe: pop2
      // 5ff: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 602: aload 4
      // 604: ifnonnull 6f5
      // 607: goto 617
      // 60a: ldc2_w -6960632216458376970
      // 60d: lload 2
      // 60e: pop2
      // 60f: pop2
      // 610: checkcast java/lang/MatchException
      // 613: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 616: athrow
      // 617: ifeq 6ca
      // 61a: goto 62a
      // 61d: ldc2_w -6960632216458376970
      // 620: lload 2
      // 621: pop2
      // 622: pop2
      // 623: checkcast java/lang/MatchException
      // 626: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 629: athrow
      // 62a: aload 0
      // 62b: ldc2_w -6958603329676268505
      // 62e: lload 2
      // 62f: pop2
      // 630: pop2
      // 631: checkcast net/minecraft/class_1799
      // 634: invokestatic org/rusherhack/client/C_C69C99.ο (Lnet/minecraft/class_1799;)Z
      // 637: goto 647
      // 63a: ldc2_w -6960632216458376970
      // 63d: lload 2
      // 63e: pop2
      // 63f: pop2
      // 640: checkcast java/lang/MatchException
      // 643: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 646: athrow
      // 647: aload 4
      // 649: ifnonnull 6f5
      // 64c: ifne 6ca
      // 64f: goto 65f
      // 652: ldc2_w -6960632216458376970
      // 655: lload 2
      // 656: pop2
      // 657: pop2
      // 658: checkcast java/lang/MatchException
      // 65b: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 65e: athrow
      // 65f: aload 1
      // 660: ldc2_w -6960006980845116275
      // 663: lload 2
      // 664: pop2
      // 665: pop2
      // 666: getstatic net/minecraft/class_1304.field_6172 Lnet/minecraft/class_1304;
      // 669: ldc2_w -6960929013952596919
      // 66c: lload 2
      // 66d: pop2
      // 66e: pop2
      // 66f: checkcast net/minecraft/class_1304
      // 672: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ç (Lnet/minecraft/class_1304;)I
      // 675: aload 4
      // 677: ifnonnull 6f5
      // 67a: goto 68a
      // 67d: ldc2_w -6960632216458376970
      // 680: lload 2
      // 681: pop2
      // 682: pop2
      // 683: checkcast java/lang/MatchException
      // 686: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 689: athrow
      // 68a: dup
      // 68b: istore 6
      // 68d: bipush -1
      // 68e: bipush 1
      // 68f: dup
      // 690: pop2
      // 691: if_icmpeq 6ca
      // 694: aload 1
      // 695: iload 6
      // 697: sipush 15640
      // 69a: ldc2_w 1791538724989377615
      // 69d: lload 2
      // 69e: lxor
      // 69f: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_4E234A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a4: bipush 1
      // 6a5: dup
      // 6a6: pop2
      // 6a7: aload 0
      // 6a8: ldc2_w -6958901043891536134
      // 6ab: lload 2
      // 6ac: pop2
      // 6ad: pop2
      // 6ae: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 6b1: ldc2_w -6964937591693051005
      // 6b4: lload 2
      // 6b5: pop2
      // 6b6: pop2
      // 6b7: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ƅ (IIZ)V
      // 6ba: goto 6ca
      // 6bd: ldc2_w -6960632216458376970
      // 6c0: lload 2
      // 6c1: pop2
      // 6c2: pop2
      // 6c3: checkcast java/lang/MatchException
      // 6c6: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6c9: athrow
      // 6ca: ldc2_w -6963039535958031988
      // 6cd: lload 2
      // 6ce: pop2
      // 6cf: pop2
      // 6d0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6d3: ldc2_w -6965514190604226794
      // 6d6: lload 2
      // 6d7: pop2
      // 6d8: pop2
      // 6d9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6dc: ldc2_w -6962419399293640155
      // 6df: lload 2
      // 6e0: pop2
      // 6e1: pop2
      // 6e2: getstatic net/minecraft/class_1304.field_6166 Lnet/minecraft/class_1304;
      // 6e5: ldc2_w -6960834960399608374
      // 6e8: lload 2
      // 6e9: pop2
      // 6ea: pop2
      // 6eb: checkcast net/minecraft/class_1304
      // 6ee: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 6f1: astore 6
      // 6f3: iload 5
      // 6f5: aload 4
      // 6f7: ifnonnull 75e
      // 6fa: ifeq 740
      // 6fd: goto 70d
      // 700: ldc2_w -6960632216458376970
      // 703: lload 2
      // 704: pop2
      // 705: pop2
      // 706: checkcast java/lang/MatchException
      // 709: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 70c: athrow
      // 70d: aload 6
      // 70f: ldc2_w -6958901043891536134
      // 712: lload 2
      // 713: pop2
      // 714: pop2
      // 715: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 718: aload 4
      // 71a: ifnonnull 75e
      // 71d: goto 72d
      // 720: ldc2_w -6960632216458376970
      // 723: lload 2
      // 724: pop2
      // 725: pop2
      // 726: checkcast java/lang/MatchException
      // 729: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 72c: athrow
      // 72d: ifeq 7db
      // 730: goto 740
      // 733: ldc2_w -6960632216458376970
      // 736: lload 2
      // 737: pop2
      // 738: pop2
      // 739: checkcast java/lang/MatchException
      // 73c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 73f: athrow
      // 740: aload 6
      // 742: ldc2_w -6958603329676268505
      // 745: lload 2
      // 746: pop2
      // 747: pop2
      // 748: checkcast net/minecraft/class_1799
      // 74b: invokestatic org/rusherhack/client/C_C69C99.ο (Lnet/minecraft/class_1799;)Z
      // 74e: goto 75e
      // 751: ldc2_w -6960632216458376970
      // 754: lload 2
      // 755: pop2
      // 756: pop2
      // 757: checkcast java/lang/MatchException
      // 75a: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75d: athrow
      // 75e: aload 4
      // 760: ifnonnull 79c
      // 763: ifne 7db
      // 766: goto 776
      // 769: ldc2_w -6960632216458376970
      // 76c: lload 2
      // 76d: pop2
      // 76e: pop2
      // 76f: checkcast java/lang/MatchException
      // 772: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 775: athrow
      // 776: aload 1
      // 777: ldc2_w -6962419399293640155
      // 77a: lload 2
      // 77b: pop2
      // 77c: pop2
      // 77d: getstatic net/minecraft/class_1304.field_6166 Lnet/minecraft/class_1304;
      // 780: ldc2_w -6960929013952596919
      // 783: lload 2
      // 784: pop2
      // 785: pop2
      // 786: checkcast net/minecraft/class_1304
      // 789: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ç (Lnet/minecraft/class_1304;)I
      // 78c: goto 79c
      // 78f: ldc2_w -6960632216458376970
      // 792: lload 2
      // 793: pop2
      // 794: pop2
      // 795: checkcast java/lang/MatchException
      // 798: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 79b: athrow
      // 79c: dup
      // 79d: istore 0
      // 79e: bipush -1
      // 79f: bipush 1
      // 7a0: dup
      // 7a1: pop2
      // 7a2: if_icmpeq 7db
      // 7a5: aload 1
      // 7a6: iload 0
      // 7a7: sipush 356
      // 7aa: ldc2_w 2493229282042060859
      // 7ad: lload 2
      // 7ae: lxor
      // 7af: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_4E234A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b4: bipush 1
      // 7b5: dup
      // 7b6: pop2
      // 7b7: aload 6
      // 7b9: ldc2_w -6958901043891536134
      // 7bc: lload 2
      // 7bd: pop2
      // 7be: pop2
      // 7bf: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 7c2: ldc2_w -6964937591693051005
      // 7c5: lload 2
      // 7c6: pop2
      // 7c7: pop2
      // 7c8: invokevirtual org/rusherhack/client/impl/Module_4E234A.Ƅ (IIZ)V
      // 7cb: goto 7db
      // 7ce: ldc2_w -6960632216458376970
      // 7d1: lload 2
      // 7d2: pop2
      // 7d3: pop2
      // 7d4: checkcast java/lang/MatchException
      // 7d7: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7da: athrow
      // 7db: return
   }

   private int Ç(class_1304 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 105140258451992
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 6072571628930624347
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/ƭ.ƒ ()[I
      // 014: ldc2_w 6088632893340535469
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w 6085768869815608375
      // 020: lload 2
      // 021: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 1
      // 027: ldc2_w 6072926317071310571
      // 02a: lload 2
      // 02b: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: astore 0
      // 031: aload 5
      // 033: aload 0
      // 034: ldc2_w 6086139410091717238
      // 037: lload 2
      // 038: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: aload 0
      // 03e: ldc2_w 6088355088581054396
      // 041: lload 2
      // 042: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: isub
      // 048: i2d
      // 049: aload 0
      // 04a: ldc2_w 6086139410091717238
      // 04d: lload 2
      // 04e: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: i2d
      // 054: ddiv
      // 055: dstore 7
      // 057: ldc2_w 6085819941943094759
      // 05a: lload 2
      // 05b: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w 6085060546612085484
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 069: checkcast java/lang/Boolean
      // 06c: ldc2_w 6071324794513525167
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 075: istore 6
      // 077: ldc2_w -1.0
      // 07a: dstore 9
      // 07c: astore 4
      // 07e: aload 0
      // 07f: ldc2_w 6074370092183139803
      // 082: lload 2
      // 083: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 4
      // 08a: ifnonnull 0ca
      // 08d: ifne 1e3
      // 090: goto 09d
      // 093: ldc2_w 6073006053148132311
      // 096: lload 2
      // 097: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 5
      // 09f: ldc2_w 6071102027525580676
      // 0a2: lload 2
      // 0a3: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 6085060546612085484
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b1: checkcast java/lang/Boolean
      // 0b4: ldc2_w 6071324794513525167
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0bd: goto 0ca
      // 0c0: ldc2_w 6073006053148132311
      // 0c3: lload 2
      // 0c4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 4
      // 0cc: ifnonnull 140
      // 0cf: ifeq 129
      // 0d2: goto 0df
      // 0d5: ldc2_w 6073006053148132311
      // 0d8: lload 2
      // 0d9: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: dload 7
      // 0e1: aload 5
      // 0e3: ldc2_w 6084763614098984034
      // 0e6: lload 2
      // 0e7: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 6085060546612085484
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f5: checkcast java/lang/Integer
      // 0f8: ldc2_w 6087250650140201634
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual java/lang/Integer.intValue ()I
      // 101: i2d
      // 102: ldc2_w 100.0
      // 105: ddiv
      // 106: dcmpl
      // 107: aload 4
      // 109: ifnonnull 140
      // 10c: goto 119
      // 10f: ldc2_w 6073006053148132311
      // 112: lload 2
      // 113: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: iflt 1e3
      // 11c: goto 129
      // 11f: ldc2_w 6073006053148132311
      // 122: lload 2
      // 123: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 0
      // 12a: ldc2_w 6074157447977194213
      // 12d: lload 2
      // 12e: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: goto 140
      // 136: ldc2_w 6073006053148132311
      // 139: lload 2
      // 13a: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 4
      // 142: ifnonnull 178
      // 145: ifeq 169
      // 148: goto 155
      // 14b: ldc2_w 6073006053148132311
      // 14e: lload 2
      // 14f: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 5
      // 157: aload 0
      // 158: aload 1
      // 159: ldc2_w 6073424974034971518
      // 15c: lload 2
      // 15d: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: dstore 9
      // 164: aload 4
      // 166: ifnull 1e3
      // 169: iload 6
      // 16b: goto 178
      // 16e: ldc2_w 6073006053148132311
      // 171: lload 2
      // 172: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: aload 4
      // 17a: ifnonnull 1a4
      // 17d: ifeq 1e3
      // 180: goto 18d
      // 183: ldc2_w 6073006053148132311
      // 186: lload 2
      // 187: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: aload 0
      // 18e: ldc2_w 6086563486309861817
      // 191: lload 2
      // 192: invokedynamic B (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: goto 1a4
      // 19a: ldc2_w 6073006053148132311
      // 19d: lload 2
      // 19e: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 4
      // 1a6: ifnonnull 1e0
      // 1a9: ifeq 1e3
      // 1ac: goto 1b9
      // 1af: ldc2_w 6073006053148132311
      // 1b2: lload 2
      // 1b3: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: bipush 4
      // 1ba: bipush 5
      // 1bb: ixor
      // 1bc: dup
      // 1bd: dup
      // 1be: pop2
      // 1bf: ldc2_w 6073834827280802515
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: getstatic net/minecraft/class_1893.field_9119 Lnet/minecraft/class_5321;
      // 1c8: aload 0
      // 1c9: ldc2_w 6085555586979007592
      // 1cc: lload 2
      // 1cd: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: iadd
      // 1d3: goto 1e0
      // 1d6: ldc2_w 6073006053148132311
      // 1d9: lload 2
      // 1da: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: i2d
      // 1e1: dstore 9
      // 1e3: new java/util/concurrent/atomic/AtomicInteger
      // 1e6: dup
      // 1e7: bipush -1
      // 1e8: bipush 1
      // 1e9: dup
      // 1ea: pop2
      // 1eb: invokespecial java/util/concurrent/atomic/AtomicInteger.<init> (I)V
      // 1ee: astore 6
      // 1f0: new java/util/concurrent/atomic/AtomicReference
      // 1f3: dup
      // 1f4: aload 0
      // 1f5: invokespecial java/util/concurrent/atomic/AtomicReference.<init> (Ljava/lang/Object;)V
      // 1f8: astore 0
      // 1f9: new com/google/common/util/concurrent/AtomicDouble
      // 1fc: dup
      // 1fd: dload 9
      // 1ff: invokespecial com/google/common/util/concurrent/AtomicDouble.<init> (D)V
      // 202: astore 9
      // 204: aload 5
      // 206: aload 1
      // 207: dload 7
      // 209: aload 6
      // 20b: aload 0
      // 20c: aload 9
      // 20e: invokedynamic apply (Lorg/rusherhack/client/impl/Module_4E234A;Lnet/minecraft/class_1304;DLjava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicReference;Lcom/google/common/util/concurrent/AtomicDouble;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/Module_4E234A.lambda$findArmorSlot$1 (Lnet/minecraft/class_1304;DLjava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicReference;Lcom/google/common/util/concurrent/AtomicDouble;Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean;, (Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean; ]
      // 213: bipush 1
      // 214: dup
      // 215: pop2
      // 216: bipush 2
      // 217: bipush 5
      // 218: iand
      // 219: bipush 1
      // 21a: dup
      // 21b: pop2
      // 21c: bipush 3
      // 21d: bipush 5
      // 21e: iand
      // 21f: dup
      // 220: dup_x2
      // 221: dup
      // 222: pop2
      // 223: bipush 3
      // 224: bipush 4
      // 225: iand
      // 226: bipush 1
      // 227: dup
      // 228: pop2
      // 229: ldc2_w 6084443554659295601
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: checkcast java/util/function/BiFunction
      // 232: invokestatic org/rusherhack/client/api/utils/InventoryUtils.loopInventory (Ljava/util/function/BiFunction;ZZZZ)V
      // 235: aload 6
      // 237: aload 5
      // 239: sipush 19430
      // 23c: ldc2_w 5280010276414136725
      // 23f: lload 2
      // 240: lxor
      // 241: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_4E234A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: bipush 1
      // 247: dup
      // 248: pop2
      // 249: ldc2_w 6088632893340535469
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 252: ldc2_w 6085768869815608375
      // 255: lload 2
      // 256: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w 6087046273276221067
      // 25e: lload 2
      // 25f: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w 6087015972517718562
      // 267: lload 2
      // 268: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 1
      // 26e: dload 7
      // 270: aload 6
      // 272: aload 0
      // 273: aload 9
      // 275: ldc2_w 6072887108797181540
      // 278: lload 2
      // 279: invokedynamic ÿ (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;DLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_4E234A.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: pop
      // 27f: ldc2_w 6086213589119212256
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
      // 288: ireturn
   }

   @Subscribe
   private void ծ(EventQuit var1) {
      long var2 = a ^ 74567085349232L;
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      long var10004 = -4675471865856760386L;
      this.ƀ = (boolean)var10003;
      long var10002 = -4679042761182514838L;
      this.с = null;
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 106844906399025L;
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      long var10004 = -4369545102451467777L;
      this.ƀ = (boolean)var10003;
      long var10002 = -4372553666166977237L;
      this.с = null;
   }

   private boolean š(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 71632447214873
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -916758496843281318
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -900847493090767624
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic net/minecraft/class_1802.field_8862 Lnet/minecraft/class_1792;
      // 021: ldc2_w -902271708105397725
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: checkcast net/minecraft/class_1792
      // 02a: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 02d: aload 4
      // 02f: ifnonnull 113
      // 032: ifne 0ff
      // 035: goto 045
      // 038: ldc2_w -916842693116386090
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast java/lang/MatchException
      // 041: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 044: athrow
      // 045: aload 0
      // 046: ldc2_w -915329722403399092
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getstatic net/minecraft/class_1802.field_8678 Lnet/minecraft/class_1792;
      // 04f: ldc2_w -902271708105397725
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: checkcast net/minecraft/class_1792
      // 058: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 05b: aload 4
      // 05d: ifnonnull 113
      // 060: goto 070
      // 063: ldc2_w -916842693116386090
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast java/lang/MatchException
      // 06c: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06f: athrow
      // 070: ifne 0ff
      // 073: goto 083
      // 076: ldc2_w -916842693116386090
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast java/lang/MatchException
      // 07f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 082: athrow
      // 083: aload 0
      // 084: ldc2_w -902664516972430509
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: getstatic net/minecraft/class_1802.field_8416 Lnet/minecraft/class_1792;
      // 08d: ldc2_w -902271708105397725
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: checkcast net/minecraft/class_1792
      // 096: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 099: aload 4
      // 09b: ifnonnull 113
      // 09e: goto 0ae
      // 0a1: ldc2_w -916842693116386090
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast java/lang/MatchException
      // 0aa: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ad: athrow
      // 0ae: ifne 0ff
      // 0b1: goto 0c1
      // 0b4: ldc2_w -916842693116386090
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast java/lang/MatchException
      // 0bd: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: ldc2_w -918021788930425041
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getstatic net/minecraft/class_1802.field_8753 Lnet/minecraft/class_1792;
      // 0cb: ldc2_w -902271708105397725
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_1792
      // 0d4: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 0d7: aload 4
      // 0d9: ifnonnull 118
      // 0dc: goto 0ec
      // 0df: ldc2_w -916842693116386090
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/MatchException
      // 0e8: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0eb: athrow
      // 0ec: ifeq 114
      // 0ef: goto 0ff
      // 0f2: ldc2_w -916842693116386090
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/MatchException
      // 0fb: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fe: athrow
      // 0ff: bipush 1
      // 100: dup
      // 101: dup
      // 102: pop2
      // 103: goto 113
      // 106: ldc2_w -916842693116386090
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/MatchException
      // 10f: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 112: athrow
      // 113: ireturn
      // 114: bipush 0
      // 115: bipush 1
      // 116: dup
      // 117: pop2
      // 118: ireturn
   }

   @Subscribe
   private void р(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 61466319914671
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2237880270844993556
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -2250227658933317332
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnonnull 04e
      // 027: instanceof net/minecraft/class_2653
      // 02a: ifeq 057
      // 02d: goto 03d
      // 030: ldc2_w -2238061773899253920
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/MatchException
      // 039: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -2238061773899253920
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/MatchException
      // 04a: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2653
      // 051: dup
      // 052: astore 5
      // 054: goto 058
      // 057: return
      // 058: ldc2_w -2234808239115942435
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual net/minecraft/class_2653.method_11450 ()I
      // 061: istore 0
      // 062: aload 6
      // 064: ldc2_w -2237260009105129668
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getfield org/rusherhack/client/impl/Module_4E234A.Ƅ Ljava/util/WeakHashMap;
      // 06d: iload 0
      // 06e: ldc2_w -2235267146503286781
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: aload 4
      // 079: ifnonnull 0bd
      // 07c: ldc2_w -2235079285386713403
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual java/util/WeakHashMap.containsKey (Ljava/lang/Object;)Z
      // 085: ifeq 13c
      // 088: goto 098
      // 08b: ldc2_w -2238061773899253920
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/MatchException
      // 094: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 097: athrow
      // 098: aload 6
      // 09a: ldc2_w -2237260009105129668
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_4E234A.Ƅ Ljava/util/WeakHashMap;
      // 0a3: iload 0
      // 0a4: ldc2_w -2235267146503286781
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad: goto 0bd
      // 0b0: ldc2_w -2238061773899253920
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/MatchException
      // 0b9: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bc: athrow
      // 0bd: ldc2_w -2237132746543189445
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual java/util/WeakHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c6: checkcast java/lang/Long
      // 0c9: ldc2_w -2249655343490344905
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual java/lang/Long.longValue ()J
      // 0d2: lstore 7
      // 0d4: aload 4
      // 0d6: ifnonnull 11c
      // 0d9: ldc2_w -2247787909287000501
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e2: lload 7
      // 0e4: lsub
      // 0e5: getstatic org/rusherhack/client/impl/Module_4E234A.j J
      // 0e8: lcmp
      // 0e9: ifgt 11d
      // 0ec: goto 0fc
      // 0ef: ldc2_w -2238061773899253920
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/MatchException
      // 0f8: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fb: athrow
      // 0fc: aload 1
      // 0fd: bipush 4
      // 0fe: bipush 5
      // 0ff: ixor
      // 100: dup
      // 101: dup
      // 102: pop2
      // 103: ldc2_w -2250466341059896357
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 10c: goto 11c
      // 10f: ldc2_w -2238061773899253920
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/MatchException
      // 118: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11b: athrow
      // 11c: return
      // 11d: aload 6
      // 11f: ldc2_w -2237260009105129668
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: getfield org/rusherhack/client/impl/Module_4E234A.Ƅ Ljava/util/WeakHashMap;
      // 128: iload 0
      // 129: ldc2_w -2235267146503286781
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: ldc2_w -2249073407463645082
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: invokevirtual java/util/WeakHashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 13b: pop
      // 13c: return
   }

   private void Ƅ(int param1, int param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_4E234A.a J
      // 003: ldc2_w 26961517643187
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 7200513231564659952
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 013: astore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: iload 0
      // 01a: sipush 30913
      // 01d: ldc2_w 1569818317088630043
      // 020: lload 4
      // 022: lxor
      // 023: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_4E234A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: bipush 1
      // 029: dup
      // 02a: pop2
      // 02b: aload 6
      // 02d: ifnonnull 0ba
      // 030: if_icmpne 076
      // 033: goto 044
      // 036: ldc2_w 7200378183112078460
      // 039: lload 4
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast java/lang/MatchException
      // 040: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w 7193442317250565771
      // 048: lload 4
      // 04a: pop2
      // 04b: pop2
      // 04c: getfield org/rusherhack/client/impl/Module_4E234A.ơ Ljava/util/Queue;
      // 04f: iload 2
      // 050: ldc2_w 7198602947873641247
      // 053: lload 4
      // 055: pop2
      // 056: pop2
      // 057: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05a: ldc2_w 7197045662128120514
      // 05d: lload 4
      // 05f: pop2
      // 060: pop2
      // 061: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 066: pop
      // 067: return
      // 068: ldc2_w 7200378183112078460
      // 06b: lload 4
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast java/lang/MatchException
      // 072: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 075: athrow
      // 076: aload 1
      // 077: ldc2_w 7193442317250565771
      // 07a: lload 4
      // 07c: pop2
      // 07d: pop2
      // 07e: getfield org/rusherhack/client/impl/Module_4E234A.ơ Ljava/util/Queue;
      // 081: iload 0
      // 082: ldc2_w 7198602947873641247
      // 085: lload 4
      // 087: pop2
      // 088: pop2
      // 089: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08c: ldc2_w 7197045662128120514
      // 08f: lload 4
      // 091: pop2
      // 092: pop2
      // 093: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 098: aload 1
      // 099: ldc2_w 7193442317250565771
      // 09c: lload 4
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_4E234A.ơ Ljava/util/Queue;
      // 0a3: iload 2
      // 0a4: ldc2_w 7198602947873641247
      // 0a7: lload 4
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ae: ldc2_w 7197045662128120514
      // 0b1: lload 4
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 0ba: pop2
      // 0bb: iload 3
      // 0bc: aload 6
      // 0be: ifnonnull 108
      // 0c1: ifne 109
      // 0c4: goto 0d5
      // 0c7: ldc2_w 7200378183112078460
      // 0ca: lload 4
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast java/lang/MatchException
      // 0d1: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d4: athrow
      // 0d5: aload 1
      // 0d6: ldc2_w 7193442317250565771
      // 0d9: lload 4
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/Module_4E234A.ơ Ljava/util/Queue;
      // 0e0: iload 0
      // 0e1: ldc2_w 7198602947873641247
      // 0e4: lload 4
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0eb: ldc2_w 7197045662128120514
      // 0ee: lload 4
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 0f7: goto 108
      // 0fa: ldc2_w 7200378183112078460
      // 0fd: lload 4
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/MatchException
      // 104: invokestatic org/rusherhack/client/impl/Module_4E234A.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 107: athrow
      // 108: pop
      // 109: return
   }

   public Module_4E234A() {
      long var1 = a ^ 54790156391132L;
      int var10006 = 24170;
      long var10007 = 3131344623805904136L ^ var1;
      short var69 = 31319;
      long var10008 = 2526736092345504054L ^ var1;
      var10008 = -827521672900691869L;
      super("AutoArmor", "Automatically equips your best armor", ModuleCategory.COMBAT);
      short var80 = 25380;
      long var10009 = 4551137006975617091L ^ var1;
      var10009 = -824546379160975170L;
      String var81 = "Delay";
      int var10011 = 1;
      long var10010 = -825924081890687888L;
      Integer var91 = 2;
      int var96 = 3 & 4;
      short var10012 = 1;
      long var101 = -825924081890687888L;
      Integer var97 = var96;
      var10011 = d<"y">(23574, 2334445869421893293L ^ var1);
      short var10013 = 1;
      long var104 = -825924081890687888L;
      this.ϝ = new NumberSetting<>(var81, var91, var97, var10011);
      short var70 = 3641;
      var10008 = 3328334193118537052L ^ var1;
      var10008 = -814911111614585571L;
      String var71 = "Soft";
      short var84 = 15672;
      var10009 = 2120455175553111632L ^ var1;
      var10009 = -824546379160975170L;
      String var85 = "Never replace armor already in the slot";
      int var94 = 5 >> 3;
      boolean var103 = true;
      var10010 = -828656966424828258L;
      this.φ = new BooleanSetting(var71, var85, Boolean.valueOf((boolean)var94));
      var10006 = (short)22007;
      var10007 = 3202049330703220369L ^ var1;
      var10007 = -814911111614585571L;
      String var62 = "C+| d1e7s";
      short var74 = 8480;
      var10008 = 3216713886136289868L ^ var1;
      var10008 = -824546379160975170L;
      String var75 = "Allow AutoArmor while inside of inventory";
      int var88 = 4 ^ 5;
      int var99 = 4 ^ 5;
      var10009 = -828656966424828258L;
      this.Ӂ = new BooleanSetting(var62, var75, Boolean.valueOf((boolean)var88));
      int var10005 = 4034;
      long var63 = 4626359060724573357L ^ var1;
      long var64 = -814911111614585571L;
      String var33 = "BindingCurse";
      var10006 = 2 & 5;
      boolean var89 = true;
      var10007 = -828656966424828258L;
      this.Ƨ = new BooleanSetting(var33, Boolean.valueOf((boolean)var10006));
      int var10004 = 12221;
      long var34 = 3935340673037845721L ^ var1;
      long var35 = -824546379160975170L;
      String var27 = "Elytras";
      var10005 = 4 ^ 5;
      int var77 = 4 ^ 5;
      long var66 = -828656966424828258L;
      this.Ʈ = new BooleanSetting(var27, Boolean.valueOf((boolean)var10005));
      int var10003 = 9838;
      long var28 = 2183062161471753479L ^ var1;
      long var29 = -814911111614585571L;
      String var11 = "ElytraPriority";
      var10004 = 3 ^ 3;
      boolean var67 = true;
      long var37 = -828656966424828258L;
      BooleanSetting var10001 = new BooleanSetting(var11, Boolean.valueOf((boolean)var10004));
      long var12 = -827282433150997983L;
      long var31 = -815135330987363933L;
      BooleanSupplier var10002 = this.Ʈ::getValue;
      long var13 = -810811087778597865L;
      this.ԕ = var10001.setVisibility(var10002);
      var10005 = 2 & 5;
      int var10015 = 29886;
      long var10016 = 4864893696349118416L ^ var1;
      var10016 = -824546379160975170L;
      String var120 = "BlastPriority";
      int var131 = 3 & 5;
      int var10018 = 3 & 5;
      long var10017 = -828656966424828258L;
      this.Ҏ = new BooleanSetting(var120, Boolean.valueOf((boolean)var131));
      var10015 = (short)3498;
      var10016 = 4346113671941842633L ^ var1;
      var10016 = -814911111614585571L;
      String var122 = "Durability";
      int var134 = 3 ^ 3;
      int var145 = 1;
      var10017 = -828656966424828258L;
      this.ѐ = new BooleanSetting(var122, Boolean.valueOf((boolean)var134));
      short var10014 = 19826;
      long var123 = 7952177945380103704L ^ var1;
      long var124 = -824546379160975170L;
      String var113 = "Threshold";
      boolean var141 = true;
      var10016 = -825924081890687888L;
      Integer var125 = 5;
      int var136 = 3 >> 1;
      var145 = 3 >> 1;
      var10017 = -825924081890687888L;
      Integer var137 = var136;
      int var143 = d<"y">(12728, 4813515305180756737L ^ var1);
      boolean var10019 = true;
      long var147 = -825924081890687888L;
      this.E = new NumberSetting<>(var113, var125, var137, var143);
      var10013 = 614;
      long var114 = 559053477656979723L ^ var1;
      long var115 = -814911111614585571L;
      String var109 = "PiglinGold";
      var10014 = 24170;
      long var126 = 8204272923410904330L ^ var1;
      long var127 = -824546379160975170L;
      String var117 = "<enc:a184485>";
      var10015 = 5 >> 3;
      boolean var144 = true;
      var10016 = -828656966424828258L;
      this.Ұ = new BooleanSetting(var109, var117, Boolean.valueOf((boolean)var10015));
      var10012 = 32274;
      long var110 = 7082838065975989625L ^ var1;
      long var111 = -814911111614585571L;
      String var106 = RenderContext.$("X$d\"o");
      long var118 = -827429623738092060L;
      Double var112 = 20.0;
      long var129 = -827429623738092060L;
      Double var119 = 0.0;
      var10016 = -827429623738092060L;
      NumberSetting var100 = new NumberSetting<>(var106, var112, var119, 100.0);
      long var107 = -828366507940569612L;
      this.Ϝ = var100.incremental(0.1);
      this.ω = new Timer();
      this.Ƅ = new WeakHashMap<>();
      this.ơ = new ConcurrentLinkedQueue<>();
      boolean var78 = true;
      long var68 = -814851257345036782L;
      this.ƀ = (boolean)var10005;
      long var32 = -811561200113993018L;
      this.с = null;
      long var10 = -825486538712562890L;
      ĺ = this;
      long var4 = -827380937374415040L;
      BooleanSetting var10000 = this.ѐ;
      var10003 = 3 >> 1;
      Setting[] var5 = new Setting[3 >> 1];
      int var15 = 1;
      var15 = 2 & 5;
      int var39 = 1;
      long var40 = -813741890790151002L;
      var5[var15] = this.E;
      e<"ÿ">(var10000, var5, -826533213440618457L, var1);
      long var6 = -827117837781263980L;
      var10000 = this.Ұ;
      var15 = 3 & 5;
      Setting[] var7 = new Setting[3 & 5];
      int var18 = 1;
      var18 = 3 >> 2;
      var39 = (boolean)1;
      long var42 = -814089204120357981L;
      var7[var18] = this.Ϝ;
      e<"ÿ">(var10000, var7, -826533213440618457L, var1);
      int var8 = d<"y">(25767, 6972318423332269587L ^ var1);
      int var20 = 1;
      Setting[] var9 = new Setting[var8];
      var20 = (boolean)1;
      var20 = 3 ^ 3;
      var39 = (boolean)1;
      long var44 = -811727994123344215L;
      var9[var20] = this.ϝ;
      var20 = 3 >> 1;
      var39 = 3 >> 1;
      long var46 = -824580986431111373L;
      var9[var20] = this.φ;
      boolean var47 = true;
      long var48 = -825363300025966387L;
      var9[2] = this.Ӂ;
      var47 = true;
      long var50 = -825576828221927986L;
      var9[3] = this.Ƨ;
      var47 = true;
      long var52 = -827282433150997983L;
      var9[4] = this.Ʈ;
      var47 = true;
      long var54 = -814796711572599517L;
      var9[5] = this.ԕ;
      var20 = d<"y">(1827, 1271943342299598226L ^ var1);
      var47 = true;
      long var56 = -825065183859306680L;
      var9[var20] = this.Ҏ;
      var20 = d<"y">(8809, 8679366911802534105L ^ var1);
      var47 = true;
      long var58 = -827380937374415040L;
      var9[var20] = this.ѐ;
      var20 = d<"y">(7475, 3546699264123295616L ^ var1);
      var47 = true;
      long var60 = -827117837781263980L;
      var9[var20] = this.Ұ;
      e<"ÿ">(this, var9, -825123579223005776L, var1);
   }

   static {
      b();
      long var16 = a ^ 25862124265051L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[16];
      int var23 = 0;
      String var22 = "d\u008f¥\u0087Ú»n\u009cu\u001dhÝ,7ê\n\u00103äo¿\u001e?µ¾Ýdó\rÇ\u009bÄç\u0010b\\¹=\u0081«\u0002ÝL¯ñ\u0080\u0012ýbï\u0018\b2\u001buQ¾Ë)ØO>n¼\u001e\u0013e\u0016ñCå\u008câþ\u0015@`b¤Â5þ\u0010ò}Ãf))Íö\u001fç¤ø°\nÂù@=KÕág.;À\u001c¸2\u0094\u001a¸ôbP/\u0005.ÝÚò\u001e£òí4% /5\u0015×\u009c\u000bmr¨9`û»\u000ev³9{°hz\u00020RE,Ô\u008d\t\u0001wÒË\u0091\\æº<j+ZÿÝ\"Ð\u009fX£¾1`~Ù¿\u008b IÉûöz¦°\u001a;3\f\u0002\u009e\u0091t\u001b\u0083\u0086RÏ\u0015\u0003dp\u0092èñ\u0099b\u0005\u0001SS\u0006õnß\u0019R7ìÄ^*\u0012ù¦Ï\u000f\u009eö Äv*f\u000eD\u0003\u0003\u008cÔï\n¯¤©jE\u001d8ú½\"ô4õp\f}\u009c_Ð5\u0018<à¨\u0017x²{\u0011Æµ\u00ad!\u0018\u0099ÅHûIuBª\u008d\u0089ñ\u0018\u0089\u009bâs?\u001a0³\u0013²DL\fÕ\\\b(ö\u0085$\u001dë¬wHSü~\u0092M7\u0002u¹zÝ§u\u0000$pw\u0097.¹àå\u0080uì Ô.\u00852Xøç\u0019Y?æ~\u0086ãO®3{V7\u001f\u008cò&>\u008fÓ\u0016XU+*\u001eìû/£\u0081î\u009e:Ø=j§\u0016\u0018½KAëùf$JÛ¦/n\u000eÆP\u0004\u0002\u0010úêíN\u0083Ý\u0018\u0003W\r°ã\u008b0½\u008b)\u0099%\u0007ó;s·-ã\u008cÎ\u0090)\u0001\u0018Úg¼5a\u0098\t~ô\u0010Ç\u001b÷#Q\u000eZÍáL`\u0004A\u008d@9\r~;Þ\u0002\u0018\u0015{äJlo\u0088mG\u008eù\u0016C=·Ê\u001e)³ÓÞ\fÓË<½þø\u007fø\u0097PâÛ ·\u009e÷ìö\u001a\u0098¿þï\u0016\u008bO\u009djÕ\u0097\u008e\\áÃ\u001e";
      int var24 = "d\u008f¥\u0087Ú»n\u009cu\u001dhÝ,7ê\n\u00103äo¿\u001e?µ¾Ýdó\rÇ\u009bÄç\u0010b\\¹=\u0081«\u0002ÝL¯ñ\u0080\u0012ýbï\u0018\b2\u001buQ¾Ë)ØO>n¼\u001e\u0013e\u0016ñCå\u008câþ\u0015@`b¤Â5þ\u0010ò}Ãf))Íö\u001fç¤ø°\nÂù@=KÕág.;À\u001c¸2\u0094\u001a¸ôbP/\u0005.ÝÚò\u001e£òí4% /5\u0015×\u009c\u000bmr¨9`û»\u000ev³9{°hz\u00020RE,Ô\u008d\t\u0001wÒË\u0091\\æº<j+ZÿÝ\"Ð\u009fX£¾1`~Ù¿\u008b IÉûöz¦°\u001a;3\f\u0002\u009e\u0091t\u001b\u0083\u0086RÏ\u0015\u0003dp\u0092èñ\u0099b\u0005\u0001SS\u0006õnß\u0019R7ìÄ^*\u0012ù¦Ï\u000f\u009eö Äv*f\u000eD\u0003\u0003\u008cÔï\n¯¤©jE\u001d8ú½\"ô4õp\f}\u009c_Ð5\u0018<à¨\u0017x²{\u0011Æµ\u00ad!\u0018\u0099ÅHûIuBª\u008d\u0089ñ\u0018\u0089\u009bâs?\u001a0³\u0013²DL\fÕ\\\b(ö\u0085$\u001dë¬wHSü~\u0092M7\u0002u¹zÝ§u\u0000$pw\u0097.¹àå\u0080uì Ô.\u00852Xøç\u0019Y?æ~\u0086ãO®3{V7\u001f\u008cò&>\u008fÓ\u0016XU+*\u001eìû/£\u0081î\u009e:Ø=j§\u0016\u0018½KAëùf$JÛ¦/n\u000eÆP\u0004\u0002\u0010úêíN\u0083Ý\u0018\u0003W\r°ã\u008b0½\u008b)\u0099%\u0007ó;s·-ã\u008cÎ\u0090)\u0001\u0018Úg¼5a\u0098\t~ô\u0010Ç\u001b÷#Q\u000eZÍáL`\u0004A\u008d@9\r~;Þ\u0002\u0018\u0015{äJlo\u0088mG\u008eù\u0016C=·Ê\u001e)³ÓÞ\fÓË<½þø\u007fø\u0097PâÛ ·\u009e÷ìö\u001a\u0098¿þï\u0016\u008bO\u009djÕ\u0097\u008e\\áÃ\u001e"
         .length();
      char var21 = 16;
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
                     c = new String[16];
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[11];
                     int var8 = 0;
                     String var9 = "\u008a\u0012n\u009d¥yõø=d\u0083»\u0002\u009d\u001e\u0000ç·\u0012óÃÌ\u008ex\u009bi\u009fç\u001cçXhÞ©¥+\u001ch[MïµS4ð\u0003tÂ_Þ\u007ff\u0019ôj\u007fØmXï\u0002\u008bRl½Ç\u008e]7½r\u0013";
                     int var10 = "\u008a\u0012n\u009d¥yõø=d\u0083»\u0002\u009d\u001e\u0000ç·\u0012óÃÌ\u008ex\u009bi\u009fç\u001cçXhÞ©¥+\u001ch[MïµS4ð\u0003tÂ_Þ\u007ff\u0019ôj\u007fØmXï\u0002\u008bRl½Ç\u008e]7½r\u0013"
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
                                    g = new Integer[11];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 6037844836898619088L;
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

                                 var9 = "fz4\u0003çÂ\u009a\u001a7¢+b\u001cû±I";
                                 var10 = "fz4\u0003çÂ\u009a\u001a7¢+b\u001cû±I".length();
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

                  var22 = "c2X\u008aÉ»¥â¢ìê5^Á\u001b|\u0018\u0099éÊm'{ÑÌ×m±f0ÆjºÁ \u009cñW\u000bÍ\u0001";
                  var24 = "c2X\u008aÉ»¥â¢ìê5^Á\u001b|\u0018\u0099éÊm'{ÑÌ×m±f0ÆjºÁ \u009cñW\u000bÍ\u0001".length();
                  var21 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8179;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_4E234A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_4E234A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15909;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_4E234A", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_4E234A" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 12;
               case 1 -> 27;
               case 2 -> 5;
               case 3 -> 51;
               case 4 -> 2;
               case 5 -> 30;
               case 6 -> 45;
               case 7 -> 62;
               case 8 -> 8;
               case 9 -> 13;
               case 10 -> 31;
               case 11 -> 49;
               case 12 -> 24;
               case 13 -> 37;
               case 14 -> 38;
               case 15 -> 39;
               case 16 -> 48;
               case 17 -> 33;
               case 18 -> 42;
               case 19 -> 1;
               case 20 -> 15;
               case 21 -> 40;
               case 22 -> 11;
               case 23 -> 61;
               case 24 -> 56;
               case 25 -> 9;
               case 26 -> 46;
               case 27 -> 26;
               case 28 -> 34;
               case 29 -> 28;
               case 30 -> 14;
               case 31 -> 53;
               case 32 -> 63;
               case 33 -> 0;
               case 34 -> 54;
               case 35 -> 55;
               case 36 -> 44;
               case 37 -> 35;
               case 38 -> 52;
               case 39 -> 20;
               case 40 -> 3;
               case 41 -> 41;
               case 42 -> 7;
               case 43 -> 50;
               case 44 -> 17;
               case 45 -> 19;
               case 46 -> 18;
               case 47 -> 6;
               case 48 -> 58;
               case 49 -> 23;
               case 50 -> 25;
               case 51 -> 4;
               case 52 -> 16;
               case 53 -> 21;
               case 54 -> 43;
               case 55 -> 10;
               case 56 -> 60;
               case 57 -> 22;
               case 58 -> 29;
               case 59 -> 32;
               case 60 -> 36;
               case 61 -> 47;
               case 62 -> 59;
               default -> 57;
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
      k[0] = "eZW*}]eZ@vqR\u007f\u0011@hqGx`\u00105 ";
      k[1] = "GrsceAGrd?iN]9d!i[ZH0y>";
      k[2] = "D&*3MBX<(oWVH?c~PENz>xKCB:*3lR_ $sX";
      k[3] = "\u0015\u001f^v`t\u001e\u0010O9\u0001z\u0015\u001bKc";
      k[4] = "DB>-LSXX<qVGH[w`RON^--WK[\\wȜ";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "FQ^a(jFQI=$e\\\u001aI#$p[k\u001b|u7";
      k[7] = "\u001a%1\t\u0012#\u0006?3U\b7\u0016<xD\u000f$\u0010y%B\u0014\"\u001c91\t\"9\u001a;3F\u000e\u0005\u0010#\"N\u000e1";
      k[8] = "l\u0015 :J\u0019g\u001a1u-\u001br\u00111>\u0016";
      k[9] = int.class;
      l[9] = "java/lang/Integer";
      k[10] = "nh<43Ep`&{QYw}";
      k[11] = "\u001a&_n>J\u0011)N!RI\u001f+Ln~";
      k[12] = "U(($I0I2*xS$Y1aiW,_4;$Z5St:~R)It\u0006dM T. xB\u0010N3#y";
      k[13] = void.class;
      l[13] = "java/lang/Void";
      k[14] = "O\u0010\u000fk@\u0007S\n\r7Z\u0013C\tF&^\u001bE\f\u001ck[\u001fP\u000eFǨ";
      k[15] = "JR";
      k[16] = "\r6\u0007/fJ\r6\u0010sjE\u0017}\u0010mjP\u0010\fG2<";
      k[17] = "\u0018RAjF\u0012\u0004HC6\\\u0006\u0014K\b'[\u0015\u0012\u000eS0]\u000b\u0004\u000er-Y\u0002\u0005";
      k[18] = "%\u0017V(\"E9\rTt8Q)\u000e\u001fe?B/KBc$D#\u000bV(\u001eE'\u0007Tt\u0003U>\u0011Xh7";
      k[19] = "Sp\u001a)z\u007fMx\u0000f\u0003oXz$)'btp\u001c";
      k[20] = "u\u0003~\u0019\nei\u0019|E\u0010qy\u001a7T\u0014y\u007f\u001fm\u0019\u0011}j\u001d7ŝ";
      k[21] = "BE\u001cf\u0002uBE\u000b:\u000ezX\u000e\u000b$\u000eo_\u007fY\u007fV%";
      k[22] = "{r:\u0012TWp}+]7Zep$6\u0002Xtc8\u001a\u0015U";
      k[23] = " H\n\"&0>@\u0010mY0/\\\u0019";
      k[24] = "2Iuo@U.Sw3ZA>P<\"^I8Ufoń";
      k[25] = "W,M9)\u007f\\#\\vTjN9^5";
      k[26] = long.class;
      l[26] = "java/lang/Long";
      k[27] = "i\")\\,ru8+\u00006fe;`\u00112nc>:\\?wo~;\u00067ku~\u0019\u001d,kb\u0005:\u001b2t";
      k[28] = ">ya@x} q{\u000f0}:{cH9fzHeD2a7ycD";
      k[29] = "d\u001d,\u0004\u0007=o\u0012=Ke>`\u001b";
      k[30] = "R\tFTdPN\u0013D\b~D^\u0010\u000f\u0019zLX\u0015UTwUTUf\u0016yG\\\u0017R";
      k[31] = "+Oc',H'GbleD'Mcf%\t=TgeeD'Nm|9U-Nz'\nS'Mgj\u000fH=Bbl";
      k[32] = double.class;
      l[32] = "java/lang/Double";
      k[33] = "P$\fo\u0005%L>\u000e3\u001f1\\=E\"\u001b9Z8\u001fo\u0016 Vx\u001e5\u001e<Lx\"5\u0012=j\"\u0002-\u0004";
      k[34] = "^ZiCV\u0000@Rs\f\u001b\u001aZXjP\n\u0010ZO1C\f\u001aYR|\f9\u0001[VvA1\u001b@^xG\n";
      k[35] = "~\u00182>km`\u0010(q&wz\u001a1-7}z\rj>1wy\u0010'q\u0004l{\u0014-<\u0017}r\u001c6:+{q";
      k[36] = float.class;
      l[36] = "java/lang/Float";
      k[37] = "\u0016i1,Gp\u0016i&pK\u007f\f\"&nKj\u000bSt:\u0013*";
      k[38] = "\u0002u\u001fbAz\u0002u\b>Mu\u0018>\b M`\u001fO^\u007f\u001e\"";
      k[39] = "VYLi(yVY[5$vL\u0012[+$cKc\t\u007fu\"";
      k[40] = "\u001e\u0002\u001c#d-\u001e\u0002\u000b\u007fh\"\u0004I\u000bah7\u00038Y:0v";
      k[41] = "g+o\u000b$yy#uDGm}n\\\u0004~~t";
      k[42] = "d\u0010V\u0005o8h\u0018WN&4h\u0012VDfyd\u0010WGm4sQv^d#n\u0012Z[";
      k[43] = " Vb&(o>^xiEu&[q$rs%Y";
      k[44] = "q]lCY\u000bq]{\u001fU\u0004k\u0016{\u0001U\u0011lg.U\fR";
      k[45] = "Sz\nJ}WMr\u0010\u0005\u001aV\\i\u001d_<P";
      k[46] = "\u0016[\u0003z\u0018@\u0016[\u0014&\u0014O\f\u0010\u00148\u0014Z\u000baFgG\u001b";
      k[47] = "J\u001cK\u007f:\u001eJ\u001c\\#6\u0011PW\\=6\u0004W&\u000ebeE\u0000\u001aS0$\u0004{H\fcd";
      k[48] = ")\\,C\u007fW)\\;\u001fsX3\u0017;\u0001sM4fm\\!\n";
      k[49] = "<\u001fMoz\u0000 \u0005O3`\u00140\u0006\u0004\"d\u001c6\u0003^oa\u0018#\u0001\u0004˂";
      k[50] = ":w";
      k[51] = "\u00136.+S8:\u000f21Qd \u001b\"2\u001au'\b$wGs<\u000e(7S8\u001b\u001f5-]x/A";
      k[52] = "\u001cL`6\u001aa\u0002Dzy{v\u001cHu#G";
      k[53] = "@\u001a9vsRK\u0015(9\u0019Q_\u0019#r";
      k[54] = "h\u0019(ue\u0019t\u0003*)\u007f\rd\u0000a8{\u0005b\u0005;uv\u001cnE=>y\bb\u0019a\tr\u0002c\u000e=\u0018x\u0002s\u000e7/";
      k[55] = "gJ\fY\u001a\u0018lE\u001d\u0016g\u0000\u007fB\u0014_";
      k[56] = "\",\u0001\u0000@.>6\u0003\\Z:.5HM^2(0\u0012\u0000S+$p\u0000KS/8,\u0003\u0000_4)+\nK\u001c\u0016\":\u0013BW\u0018,*\u0003I])4";
      k[57] = "K\\AD\u0010]UT[\u000bX]O^CLQF\u000f\u007fXJRM@SdPNXMTRW";
      k[58] = "\u0004\u0004n\u007fD2\u0018\u001el#^&\b\u001d'2Z.\u000e\u0018}\u007fW7\u0002Xo4W3\u001e\u0004l\u007f[(\u000f\u0003e4\u0018\n\u0004\u0012|=S";
      k[59] = "!m K]\u001e\bT<Q_B\u0012@,R\u0014S\u0015S*\u0017IU\u000eU&W]\u001e)D;MS^\u001d\u001a";
      k[60] = "\u0001I)Ah\u0004\u001dS+\u001dr\u0010\rP`\fu\u0003\u000b\u0015+\u0019\u007f\u001f\u001a\u0015=\u001ax\u0002\rI'\r\u007f_=N,\u001cy\u0003\u0007Y+\u001dX\u0010\u001d^";
      k[61] = "@lGw&\t@lP+*\u0006Z'P5*\u0013]V\u0002nyS";
      k[62] = "\n\u0007z}\u0010\u0006\u0014\u000f`2X\u0006\u000e\u0005xuQ\u001dN$eZK\u001d\u0003\u0012esP";
      k[63] = "\u001c`Q?p?\u001c`Fc|0\u0006+F}|%\u0001Z\u0014#$a";
      k[64] = "\u0002A`\u0016z\u0000\u0002AwJv\u000f\u0018\nwTv\u001a\u001f{ \u0000$_";
      k[65] = "b_rCc1b_e\u001fo>x\u0014e\u0001o+\u007fe4[;k";
      k[66] = "up\u000eo0\u0003ij\f3*\u0017yiG\".\u001f\u007fl\u001do#\u0006s,\f7'\u0018nqG/'\u0002mm\u001b*l3lg\u00075\u0012\u0017yi\f5";
      k[67] = "\u0011\u001de?n\u001d\u0011\u001drcb\u0012\u000bVr}b\u0007\f'#$:B";
      k[68] = "aZ_I&~}@]\u0015<jmC\u0016\u0004;yk\u0006]\u00111ez\u0006L\u001e$n mN\u0002:\u007fMIV\u00041gbIZ\u000b1";
      k[69] = "H!~`i:E=om\u00142I>\u000e0+?@>1v~mOB45v9X}r`$6$";
      k[70] = "\u00125\r:;P\rb\u0006<Q[\t2\u0005:\u0006\u0005WbZV+H\u00159_(,R\b=";
      k[71] = "Ap\nq\u001d&\u0014l\fw$u\u0014xohNG\u0015hHtBs\u0003\u0014\r(\u0019|\u0019{StTz\u0016\u0014\u0005z\u001cy\u0014eE$[lx";
      k[72] = "F(\u0014@>\"Bz\u0016MbM\u0001y\u000b]0\n\u0011\u0010\nKf<\u000fk\u000e@/u\u007f)W[=.\u0010-\u0005Y0r\u007f";
      k[73] = " \u0014\rIN4h\u0015\u0011J\fQRh(e<\r\u0019\u0016VO\u0013j|^WS\u0010(";
      k[74] = "\u007f~\u000b*\\E&-\u000f=!ƍD/\u000f<BM/}N=E";
      k[75] = "Mhz:MA\u0014;~-0ѷv9~,SI\u001dk?-T";
      k[76] = "HQ_\u007fJ\u0001\u0011\u0002[h7ӗs\u0000[iT\t\u0018R\u001ahS";
      k[77] = "*03Oe1};c\u0006],7G<\u0005!7%\n5\b  |5*D>+L6a\na(=s9\u0012=M";
      k[78] = "TOnJF\u0002\u0016\f9J!\t\u0003\u0015aNH\u0005:\u001ba^LcXK{\u001fD\u0012\u001d\u0013cC!";
      k[79] = "0s]^)Ow(\u0013[U_m I^\u0002\u000f5s\u00132i\u000f|!QL.T2$";
      k[80] = "j7lH=`>m(\tCǄ\u0003|(\t.,>|4G!^";
      k[81] = "8\u0004ZBYu>\u0015X\u0014`b2\u0015b\u0012_{;\u0015]T\n)4iSGX|3\u0018\u0013\u0019\u001fi_";
      k[82] = "\u000eF\u0001@>(\u0003Z\u0010MC7\u001fYq\u0010|-\u0006YNV)\u007f\t%K\u0015!+\u001e\u001a\r@s$b\u001fNH'3]Y\u001b\u001a(O";
      k[83] = ":R\u000es\u0014g<C\f%-d0C6#\u0012i9C\teG;6?";
      k[84] = "_D\u000f\u00076c\u0006\u0017\u000b\u0010Kʣd\u0016Y\u00063j\u0004H\f\u0019'\r\tTJ\u0017{2\u0016\u0018T\u001cK1ZX[\u00065v\u0001\u0016^z.f_YG\u0001*m\u0016\u00107\u001c0|_K\u000e\u00115}X(P\u0017sg]DV\u0006q1dM\u000e\u0013v\u007f\u0002VE\u0016t\rX\u0011IF.|\u001dIQ\u001aK";
      k[85] = ".hN\u001b\u0011dflC{\u0006j\"qC\u001749g(\u0014{_9.}X\u0005\u0018b`x$\u0016\u001fz3!\u001b\tSd8\u0011";
      k[86] = "1\u0006q\u001dk\u0012hUu\n\u0016\u0015\n\u00047XuCeT \u000ev|d\u0014q\u0003)\u00134\u0003'\u0000\u0016";
      k[87] = "@;\tv\u001fGM2A4.GJ:P3vRP*^$.\u0005E-K/N[\u00102_H\u0012\u0002UmV9WZM13";
      k[88] = "\u0012\u000fI/X!ST\u0019- s\n]C-w,R\b\u0018AYdV]_0Ew\u0013\u0000";
      k[89] = "_U5P\u0000:\u001d\u0016bPg%\u0006\f#T 5oTgG[>\u001e\u0011?_\u0007[_U5P\u0000:\u001d\u0016bPg";
      k[90] = "}\f\u0006\n&Q$_\u0002\u001d[ðF\\\u0000\u00077C8\u001b[I2?x\u000eB\u000f<_&[]\u001b[";
      k[91] = "<je<aHe9a+\u001cƪ\u0007j>1v[`g\" {";
      k[92] = "f\u001f^\u000e\u0011&1\u0014\u000eG)5mY|IU aOHID\u001fgIT[H7z^5XU'm\u0015\nG\u00199f%\t\u000bY6|[NP\u00173\u0000YWX\u0017jbLSYPZ";
      k[93] = "fZl4O p\u001bb%>/kL{:[#k[h3>+f\u001cp'E/mU9WU3`Dp9CrnU\u0001";
      k[94] = "'Bu\u001aJZs\u00181[4ˢNDpU\b\u0001?\u0001(MTd";
      k[95] = "\u0001o-1A\u0001Vd}xy\u0012\n)\nw\u0003\u0014\r4\"k\u0005\fg8:w\u0014MX'vi\u001f}\u001f>\u007f3\bB\u001e+xly";
      k[96] = "P.c:\tl\t}g-tόk\u007fg,\u0017d\u0000-&-\u0010";
      k[97] = "\fY]}\u0019\\\u0006S\u0003-\u007fQ\u000f\\l.@Z\u0007LSh\u0015\b\b0P-\u0001\u0004\u0006A\u0015u\u0019Xc";
      k[98] = "RK\u001bMF~\u0013\u0010KO>,J\u0019\u0011Ois\u0012MD#G;\u0016\u0019\rR[(SD";
      k[99] = "fQj4\u0018g!\u000b3a\u001a\u001asl65\u0013\u007ff\u00155b\u0013{`l65\u0013\u007ff\u00155b\u0013{`l";
      k[100] = "X{n;(A\u0000+vd58\u0004'w`-T6s2<w\u0000ate|2_\u0001*0c&8";
      k[101] = "`\u0002\u0015#!\u0007f\u001eD8G\nv\u0000s #\u0018v|\u0017v%\u0001gCQ#w\u000e\u001b";
      k[102] = "l^.b6D;U~+\u000eYq-?<iB\n\t9$c\b5\u0016u:h86];ekIs\u0005#9\u000e";
      k[103] = "af\b{\u001a3z-\ryh:i#a#\u0003nu/\u001a'\b'<_";
      k[104] = "c^\u0012\\\\arN\u0011^7\u007fpD\u00138\r&\u007fP\u0013\u0007Ks-_o";
      k[105] = "E2I3\u001d\u0006\u0002i\u00076a\u0016\u0018a]36F@3\u0003_]F\t`E!\u001a\u001dGe";
      k[106] = "_;Ul\u0004>\u0006hQ{yӖdjQz\u001a6\u000f8\u0010{\u001d";
      k[107] = "\u0003Os&0gDK|5d\u0001@\u001eq?v}W\tE3q}[\u0015q%\r8\u0007N~?bf[\u0003x0\r0UK{2|p\u000b\fn^";
      k[108] = "= xI,ads|^Qԡ\u0006!<I<?9>pW7\u000f:r0X-q})~]Qjmw1D*nf>x4";
      k[109] = "l\u0013d\t\fBr\u0019m\u001e7B}\u001fj\u0019`\u0016'M4H7Qn\u0014o\u0016EI|J5";
      k[110] = "\u0006i\u0005^nW\u0017y\u0006\\\u0005O\u0011x>WuSx?AD9J\tz\u0019\\e/";
      k[111] = "b1\u00141G ;b\u0010&:ΏY6Fv\u0004\u007f%;O>F";
      k[112] = "!PehDV!\u0001eb@l}\r`a\u001e\u0000O^%9Hl$Yb=\u001c\u001da\u0001zay";
      k[113] = "\bq(B\u0005w\u0005x`\u00004q\u000e`\u007f\u00004:\f#w\u0010EzRdb|";
      k[114] = "#!h\u001cNGzrl\u000b3Ɔ\u0018pl\nPOs\"-\u000bW";
      k[115] = "R\u0007\u001dogx\u001a\b\u0012d\u001eр#\u0017\trs:\u001e\u0017\u0015<|";
      k[116] = "@&Ve\"n\u0019uRr_Ĳ{q\u0002 \"}\u0015(Q$5";
      k[117] = "qzIp\b'&:Oo9Π\u001eh\tvT'!wEh_\u0017\"<\u000b7\\fgd\u0013k9";
      k[118] = "\u000f+ |*a\u001e*9l\u0012w\u0005\u007f8u{t\u007f-7ojw\u001fsbp~\u0010";
      k[119] = "g`#w\u001bG>3'`fӠ\\1'a\u0005O7cf`\u0002";
      k[120] = "\u00104\u0010A*\u001c\u001d(\u0001LW\u0010\u001b1\u001cB6\u001d\u0007\u0014\rZWAC5\u0004Wh\u0007\u0016g\u000b+kB\u0002k\u0005Z.\u001a\u001a7`";
      k[121] = "\u0013\u0010\u0006^-l\f\\\u0018U\u001d6\u0013\u0010\u001bTq\u0004A]E\u000b\u001doG\u0012GVl*\u001f\n\u001b3";
      k[122] = "^\u0010\u0010\u0002$`\u001fK@\u0000\\2FB\u001a\u0000\u000bm\u001e\u0016Gl%%\u001aB\u0006\u001d96_\u001f";
      k[123] = "x wr(\u001c(!fvAˀ\u0015|.e}\u001ed9v}!";
      k[124] = "|,%62pc{.0X{g+-6\u000f%8yyZ\"h{ w$%rf$";
      k[125] = "\u001f^n\u000flX\u0004[<\u000b\u0016Z\u0015\u0006/\u0002QJ|\u0003nSw\u0015\u0018\t9\u000b+$\u001f^n\u000flX\u0004[<\u000b\u0016";
      k[126] = "O>Ow\u0002\bZ:N02\u0007U X(_\u00113!\u0013'\\\u000fVgL;Hj";
      k[127] = "&\u007f\u0006\u0016HIj0\u001b@/Zrk\u0007DhJ\u001b1\u0014UWC{oAJC$&\u007f\u0006\u0016HIj0\u001b@/";
      k[128] = "\u0012L-+Kj\t\u0007()9w\u001a\tDsR7\u0006\u0005?wY~Ouuy\u0001i\u001b\u00045'F|w";
      k[129] = "X\u001e7\u0000\"\u0016\r\u00021\u0006\u001bC\f\u0006W\r\u007fQ\fz3[yH\u001dEu\u000e+Ga";
      k[130] = "d\u0005<o G,\u00011\u000f7Ih\u001c1c\u0005\u0018)Gl1RYf\u001a7l AtDm\u000f7O/\r&t3DfDV";
      k[131] = "Q)\u0014\u0007p\u001b\r&C\u001a)$\u0007-\u00039'O\u000b-\u0003awM\by\u0001\u0002wC\u00072\u0001a";
      k[132] = "\u001a94\u001c:z\u00148)\u0019Yi\u0002d+rc>X9SUa{\n9\"D`b\u001a\u0001";
      k[133] = "^/\u000fU=m\u0017>J]_y\n2\u001eG\u0004v\t/u\u001a1n\u00164\u0015Ddq\u0002SI\u001d!.\u000b\"\fE9rnb\u001a\u001c:~\u001f\"D[/\u0012";
      k[134] = "[@O2[\t_\u0012M?\u0007f\u000e\u001fI8\\\u000b<\u0011P/Uf\u0007\u0013\u000f#H\u001d\u0003\u0018Fj8";
      k[135] = "\u0014\u0011\u0004,\u0004b\u0013G\f*Q\fV\u0016\u001b\r]jF\u0016\u0003\"Y`-G^8\bi\\\u0002\u0006 T\f\u001c\u0014_#X}\\J\u001864";
      k[136] = "\u0016`Y\u001fEJ\u001beX\u0018&\b\u001dg(\u001aH\u000f\b|HD\u001d\u0010\u001c\u001b\u0019K\u001e\u0016\u001cjY\u0015Y\u0003p";
      k[137] = "\u0017]\u001d\u0004G\u0011^LX\f%\n@F\u001f4C\u0010JG\u001b\u0012_\u001f'\u0018XE\u001e\u0015]E\u0019JAU'\u001d^\u000b\u0019\u000bVX\u0006\u0013En\u001b\u0018\u0019I@\u001f^@\u0001\u0015%R\u001e_[\u0010T\u0017FG\u0007u\u0019WY\u001d\u0002\u0004\\\u000fAAgDJVBM\u0016\u0004\u0014\u0011W!";
      k[138] = "`Pi\u0017\u001ed0Qx\u0013wȋ\r]i\u001e\u001ejj\rh\u000f\u001a";
      k[139] = "%W\ttGb>R[p=z!\rZJTz;\u00065u\u0001\"'ZQ\u007fVz{k";
      k[140] = "aHM\u000e\u0006ZkB\u0013^`_ul\u0019\u001f\u001cO\u000e\u001dE\u0019\\[\u007fX\u001d\u0001\u0000>";
      k[141] = "\u0000\tU WDYZQ7*g;\u000e\u00100I[U\u0018Q>X";
      k[142] = "z\u001bA /kfGH|L:u_h+04dBH6L7iL\u001b+*0r@ZMs6hQX'&6hB%";
      k[143] = "\u00108\u0007\u000bR\u0018Ik\u0003\u001c/ğ+9C\u000bBF\u0014&\u000f\u0015Iv\u0017mAJJ\u0007R5Y\u0016/";
      k[144] = "Y[j\u001eN7\u000eP:Wv*D }H\u0013\u0006F\u001c`]\u001f![\f@C-/X\u001d\u0001H\n6RQ>WF(Ya=\u001b\u0006'C\u001fz@H\"?]8[J.N\u0018`C\u0016K";
      k[145] = "H\u001dYEy.WQGNItH\u001dDO%F\u001aP\u001f\u0016I/K\u001d\\O)q\u001e\u0002H(";
      k[146] = "Gqzbv\u0003Jt{e\u0015ULv\u000bg{FYmk9.YM\n";
      k[147] = "\u0002JUAeQ[\u0019QV\u0018Ƴ9\u0018\u0003@`XYFV_t?\u0007H\u0011D\u007f_Y\u001d\u000eP\u0018\u0003\u0000XQYiFX@\r<)P\u0001C\u0001Mi\u000eFVm";
      k[148] = "c!h\u0013\u0010ji+6Cvvk,=zL1n,%E\nd<#Y";
      k[149] = "]Bkk`e\t\u0018/*\u001e˳4\u0011mf/%\nE7\"n";
      k[150] = "\f\fZ[}IU_^L\u0000ϳ7\u000b\u001fKcVY\u001d^Er";
      k[151] = "9\f}\u0004\u0014 n\u0007-M,=$yr^@16\\rR,1#K{\u000f\u0013.oUp?\u0010e!\nsNU=9V\u0016";
      k[152] = "[cVq(#\f#Pn\u0019ċ4e\u00137tkEy\u0000r)\u0013Y`\u0017g),F,\tl\u0019-Z`\u0012mys\u000f\u007f\u0006\n";
      k[153] = "\n\u0018\u0003\u0006\u001b!\u000bYC\u000f\u001a\u0011IMG\u001c\u0007k^fY\u0007 lWD>[YsW\\\u0001\u001d\f!X \u0004^\u0004uO\u001fB\u000bVz3";
      k[154] = "c>\u001aO\u00179d7\u001fGR\u0000v\u0007^\fQec~][Qae\u0007^\fQec~][Qae\u0007";
      k[155] = "\u001aXIS9,\u001f\u0010\u001e#%!\u001e\u0005Ctr\u007fI]/S2*\u0013\u0013L\u001b6'";
      k[156] = "\u0003Jm`8iZ\u0019iwEԚ8\u001biv&aSI(w!";
      k[157] = "F\u0001 \br0\u001fR$\u001f\u000fǖ}Q!\u000b3;\f\u0014y\u0013o";
      k[158] = "\u007f1-m](8jch!8\"b9mvhz1l\u0001\u001dh3c!\u007fZ3}f";
      k[159] = "\u0011\u000bG:\u0004SVP\t?xCLXS:/\u0013\u0014\n\u000bVD\u0013]YK(\u0003H\u0013\\";
      k[160] = "\u001e\u001dz}Lt\u0000\u0017sjwt\u000f\u0011tm  UC*=wg\u001c\u001aqb\u0005\u007f\u000eD+";
      k[161] = "RHY/\n-\u001e\u0007Dym!\tD{y\t=\u00028\u001b~\u00118\bXE+\u000e,o";
      k[162] = "\u001dqXI{\u001fHqXZ\u0006\u0014Y_MCz\u0004\".\u0011E:\u0010SkI]fu";
      k[163] = "\u000eM\u000bI!\u001fH\u0012\u0017]D\u001b\u000f\u0011\u001fN8\u001d\t|\u001bM9\u001e\u0018\u0004\n]:\u001cs";
      k[164] = "Dy\u001ef\u0011\u001c\u00168\u001faw\f\u00149+d\f\u0016\u0013$\u0011d\u000b\u0006y|N\u007f\u0010\u0012\u00194\u001cgOLyxIn\u0014\u0011\u0012*\bo\u0013w";
      k[165] = "\nV_\n.c\u0015\u001aA\u0001\u001e9\nVB\u0000r\u000b\\\u0013\u001fX\"\\\u001dW_\u0001 \"\u001aMB\u0005\u001e`^T\u001e\u0002o%\u0006LBg";
      k[166] = "\u0005$a\u001f\u001f-\u000380\u0004y \u0013&\u001a\u0018\bODe;\u0011\u0005p\u00020i\u001ey";
      k[167] = "on;D\rfj&l4\u0011kk31cF5;j]^\u0014lo8-U\u001b1e";
      k[168] = "FqoY0/Y&d_Z$]vgY\rz\u0000\"=5 7A}=K'-\\y";
      k[169] = "\u0014\u001axg`VMI|p\u001dϭ/\u001d=w~IA\u000b|yo";
      k[170] = "){x<\u007fXp(|+\u0002ѿ\u0012+~1nJll%\u007fk";
      k[171] = "_L\u0016\u0006*UQM\u000b\u0003IFG\u0011\ths\u0011\u001cEqZ\"\u0016Q\u0004\n^)_\u0018t";
      k[172] = "P^$VN~BA,\u0002.dMDg\u0000Hsl_x\u0000knTZ|\u0016.n\f\u0002|\\Jd[Z m";
      k[173] = "rz\u001b\u0013W\u001525]N\u0003j.)\u001d\u0017\u0001\u0006\u001c\u007f]M[WK)\u001d\n\u000bZt6Q\u0014\u0000j";
      k[174] = "W&\u0006[\u000b.\u001f\"\u000b;\u0017,J;\u0000lFq\u0016ol\u0002G7Cn\u0013B\bq\u001e:";
      k[175] = "\u0019dS}\u0003\u0005^?\u001dx\u007f\u0016\\'Ju\u0004{\u001feAu\u0003DY0\u0013z\u007fG\u001c$\u001ft\u000e\u0002D<C\u0011";
      k[176] = "\u001c\u0004\"=)\u007f\u0003H<6\u0019%\u001c\u0004?7u\u0017NIfa\u0019~\u001f\u0004'7y J\u001b3P";
      k[177] = "P|\u000bnq\u0003\u0018x\u0006\u000ef\r\\e\u0006bT]\u001f>P\u000e:_Fw\u0006lh\u001d]<\n\u000e{\u000b\u0019<\u00101z\u001e\u001eca";
      k[178] = "P/6H\"\u0001Ox=NH\nK(>H\u001fT\u001a{`$2\u0019W#dZ5\u0003J'";
      k[179] = "F,b\t\u0004\u001cK0s\u0004y\u0001G*u\u001d\u0014{\u0010pp\u0007\u0005DV%\"\byA\u0015-v\u001fF\u0007@\u007fyc";
      k[180] = "\u0017]M!a-\u001a\u0018D.\u001e5\u0018`G|x \u0001\fB4/";
      k[181] = "6S\u0001 %>o\u0000\u00057Xǹ\rPPl16iZZ2a";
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
               var12 = D(224404080879900L, 0L);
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
               var23 = D(224404080879900L, 0L);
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
               var23 = D(224404080879900L, 0L);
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
         if (var8 != 195 && var8 != 'l' && var8 != 196 && var8 != 'w') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_4E234A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
