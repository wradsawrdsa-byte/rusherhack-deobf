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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_FA36A7 implements Globals {
   private boolean ց;
   public static final C_FA36A7 Ъ;
   private float ȗ;
   public boolean φ;
   private float ά;
   private static boolean ӛ;
   private static final long a = C_D10D50.a(-5701145015689352086L, 2238444426432118300L, MethodHandles.lookup().lookupClass()).a(33873678571520L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[169];
   private static final String[] i = new String[169];

   @Subscribe
   private void С(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FA36A7.a J
      // 003: ldc2_w 33462966409307
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5305792201282386908
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -5304781794378032235
      // 01b: lload 2
      // 01c: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: iload 4
      // 023: ifeq 04d
      // 026: ifeq 148
      // 029: goto 036
      // 02c: ldc2_w -5300782977861407882
      // 02f: lload 2
      // 030: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: ldc2_w -5301087986094397254
      // 03a: lload 2
      // 03b: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: goto 04d
      // 043: ldc2_w -5300782977861407882
      // 046: lload 2
      // 047: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: iload 4
      // 04f: ifeq 08a
      // 052: ifne 148
      // 055: goto 062
      // 058: ldc2_w -5300782977861407882
      // 05b: lload 2
      // 05c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: ldc2_w -5309150730850285918
      // 065: lload 2
      // 066: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w -5306791713880257859
      // 06e: lload 2
      // 06f: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w -5298720694066239050
      // 077: lload 2
      // 078: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: goto 08a
      // 080: ldc2_w -5300782977861407882
      // 083: lload 2
      // 084: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: iload 4
      // 08c: ifeq 107
      // 08f: ifeq 0dc
      // 092: goto 09f
      // 095: ldc2_w -5300782977861407882
      // 098: lload 2
      // 099: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: ldc2_w -5309150730850285918
      // 0a2: lload 2
      // 0a3: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -5306791713880257859
      // 0ab: lload 2
      // 0ac: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w -5304502769884464507
      // 0b4: lload 2
      // 0b5: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: iload 4
      // 0bc: ifeq 107
      // 0bf: goto 0cc
      // 0c2: ldc2_w -5300782977861407882
      // 0c5: lload 2
      // 0c6: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: ifeq 148
      // 0cf: goto 0dc
      // 0d2: ldc2_w -5300782977861407882
      // 0d5: lload 2
      // 0d6: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: ldc2_w -5303109600206748105
      // 0df: lload 2
      // 0e0: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w -5302693409541013886
      // 0e8: lload 2
      // 0e9: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w 500.0
      // 0f1: ldc2_w -5298626495907857212
      // 0f4: lload 2
      // 0f5: invokedynamic é (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: goto 107
      // 0fd: ldc2_w -5300782977861407882
      // 100: lload 2
      // 101: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: ifeq 148
      // 10a: aload 0
      // 10b: ldc2_w -5303109600206748105
      // 10e: lload 2
      // 10f: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -5305147536911306695
      // 117: lload 2
      // 118: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -5304396282729941815
      // 120: lload 2
      // 121: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: checkcast java/lang/Float
      // 129: ldc2_w -5307041371334031710
      // 12c: lload 2
      // 12d: invokedynamic é (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w -5305642457135478199
      // 135: lload 2
      // 136: invokedynamic é (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 148
      // 13e: ldc2_w -5300782977861407882
      // 141: lload 2
      // 142: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: return
   }

   @Subscribe
   private void Å(EventMove var1) {
   }

   @Subscribe
   private void ǿ(EventTravel param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FA36A7.a J
      // 003: ldc2_w 43696484841776
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7551072264053349041
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -7563064662901753090
      // 01b: lload 2
      // 01c: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: iload 4
      // 023: ifeq 04d
      // 026: ifeq 148
      // 029: goto 036
      // 02c: ldc2_w -7564661827457578467
      // 02f: lload 2
      // 030: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: ldc2_w -7564365933132805679
      // 03a: lload 2
      // 03b: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: goto 04d
      // 043: ldc2_w -7564661827457578467
      // 046: lload 2
      // 047: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: iload 4
      // 04f: ifeq 08a
      // 052: ifne 148
      // 055: goto 062
      // 058: ldc2_w -7564661827457578467
      // 05b: lload 2
      // 05c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: ldc2_w -7549965535704455223
      // 065: lload 2
      // 066: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w -7552179374206522410
      // 06e: lload 2
      // 06f: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w -7558148170670765859
      // 077: lload 2
      // 078: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: goto 08a
      // 080: ldc2_w -7564661827457578467
      // 083: lload 2
      // 084: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: iload 4
      // 08c: ifeq 107
      // 08f: ifeq 0dc
      // 092: goto 09f
      // 095: ldc2_w -7564661827457578467
      // 098: lload 2
      // 099: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: ldc2_w -7549965535704455223
      // 0a2: lload 2
      // 0a3: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -7552179374206522410
      // 0ab: lload 2
      // 0ac: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w -7563330450555872274
      // 0b4: lload 2
      // 0b5: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: iload 4
      // 0bc: ifeq 107
      // 0bf: goto 0cc
      // 0c2: ldc2_w -7564661827457578467
      // 0c5: lload 2
      // 0c6: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: ifeq 148
      // 0cf: goto 0dc
      // 0d2: ldc2_w -7564661827457578467
      // 0d5: lload 2
      // 0d6: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: ldc2_w -7562484712569329828
      // 0df: lload 2
      // 0e0: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w -7565425451732197399
      // 0e8: lload 2
      // 0e9: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w 500.0
      // 0f1: ldc2_w -7558088470267339345
      // 0f4: lload 2
      // 0f5: invokedynamic é (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: goto 107
      // 0fd: ldc2_w -7564661827457578467
      // 100: lload 2
      // 101: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: ifeq 148
      // 10a: aload 0
      // 10b: ldc2_w -7562484712569329828
      // 10e: lload 2
      // 10f: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -7562830483876097710
      // 117: lload 2
      // 118: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -7563295856355994206
      // 120: lload 2
      // 121: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: checkcast java/lang/Float
      // 129: ldc2_w -7551797500213434423
      // 12c: lload 2
      // 12d: invokedynamic é (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w -7562234007093259972
      // 135: lload 2
      // 136: invokedynamic é (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 148
      // 13e: ldc2_w -7564661827457578467
      // 141: lload 2
      // 142: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: return
   }

   static {
      long var20 = a ^ 27842119942676L;
      b();
      c<"k">(true, 3182486084361023724L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "Cx\u008c(w\u0007\u0000øøÑ\u009a\u0014³Ã%mµ\u0012\u0085\u0015UB,M6\u0012W\u009aÌ,òÈ¨\u001fAº£·¤} î\u0004\u0094¹\u0095\fdXÈRó+\u0003\u008bÌ\u0016¹>\u000b\u0006¤\u0014\u00adæ^$tSãÿô#\u0010\u0001Øäýnµ7>Ù'Ñ YþÖ0";
      int var17 = "Cx\u008c(w\u0007\u0000øøÑ\u009a\u0014³Ã%mµ\u0012\u0085\u0015UB,M6\u0012W\u009aÌ,òÈ¨\u001fAº£·¤} î\u0004\u0094¹\u0095\fdXÈRó+\u0003\u008bÌ\u0016¹>\u000b\u0006¤\u0014\u00adæ^$tSãÿô#\u0010\u0001Øäýnµ7>Ù'Ñ YþÖ0"
         .length();
      char var14 = '(';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var30 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var30;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[3];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "éI6®\u0090\u009dI\r<\f\u0089\u0086\u000f½\u0001º©\u000b0\u001abY\u0099\u0014";
            int var5 = "éI6®\u0090\u009dI\r<\f\u0089\u0086\u000f½\u0001º©\u000b0\u001abY\u0099\u0014".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = ((long)var10[0] & 255L) << 56
                     | ((long)var10[1] & 255L) << 48
                     | ((long)var10[2] & 255L) << 40
                     | ((long)var10[3] & 255L) << 32
                     | ((long)var10[4] & 255L) << 24
                     | ((long)var10[5] & 255L) << 16
                     | ((long)var10[6] & 255L) << 8
                     | (long)var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[5];
                           Ъ = new C_FA36A7();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "ý\u0088F6Ë9®¥\u0090#\u0085ÙÂ\u0097J\u001f";
                        var5 = "ý\u0088F6Ë9®¥\u0090#\u0085ÙÂ\u0097J\u001f".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   public C_FA36A7() {
      long var1 = a ^ 112296387299335L;
      int var10001 = 3 ^ 3;
      int var10003 = 5 >> 3;
      super();
      boolean var10005 = true;
      c<"z">(this, (boolean)var10003, 2755597542109268937L, var1);
      boolean var3 = true;
      c<"z">(this, (boolean)var10001, 2752465582136703206L, var1);
   }

   @Subscribe
   private void Ġ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic org/rusherhack/client/impl/C_FA36A7.a J
      // 0003: ldc2_w 100801392978844
      // 0006: lxor
      // 0007: lstore 2
      // 0008: ldc2_w -4205602374514756484
      // 000b: lload 2
      // 000c: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0011: istore 4
      // 0013: aload 0
      // 0014: astore 5
      // 0016: ldc2_w -4206128779510680080
      // 0019: lload 2
      // 001a: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 001f: iload 4
      // 0021: ifne 00e7
      // 0024: ifnull 00b1
      // 0027: goto 0034
      // 002a: ldc2_w -4203951690713179983
      // 002d: lload 2
      // 002e: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0033: athrow
      // 0034: ldc2_w -4206128779510680080
      // 0037: lload 2
      // 0038: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003d: iload 4
      // 003f: ifne 00e7
      // 0042: goto 004f
      // 0045: ldc2_w -4203951690713179983
      // 0048: lload 2
      // 0049: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 004e: athrow
      // 004f: ldc2_w -4204194773172566443
      // 0052: lload 2
      // 0053: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0058: ifeq 00b1
      // 005b: goto 0068
      // 005e: ldc2_w -4203951690713179983
      // 0061: lload 2
      // 0062: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0067: athrow
      // 0068: ldc2_w -4206128779510680080
      // 006b: lload 2
      // 006c: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0071: ldc2_w -4202694674327318113
      // 0074: lload 2
      // 0075: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 007a: ldc2_w -4204749696125909234
      // 007d: lload 2
      // 007e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0083: checkcast java/lang/Boolean
      // 0086: iload 4
      // 0088: ifne 0112
      // 008b: goto 0098
      // 008e: ldc2_w -4203951690713179983
      // 0091: lload 2
      // 0092: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0097: athrow
      // 0098: ldc2_w -4202054694215953274
      // 009b: lload 2
      // 009c: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a1: ifne 00f7
      // 00a4: goto 00b1
      // 00a7: ldc2_w -4203951690713179983
      // 00aa: lload 2
      // 00ab: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b0: athrow
      // 00b1: aload 5
      // 00b3: aload 5
      // 00b5: bipush 5
      // 00b6: bipush 3
      // 00b7: ishr
      // 00b8: dup_x1
      // 00b9: bipush 1
      // 00ba: dup
      // 00bb: pop2
      // 00bc: ldc2_w -4204421608084723630
      // 00bf: lload 2
      // 00c0: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c5: bipush 1
      // 00c6: dup
      // 00c7: pop2
      // 00c8: ldc2_w -4203682186940785795
      // 00cb: lload 2
      // 00cc: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d1: ldc2_w -4206128779510680080
      // 00d4: lload 2
      // 00d5: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00da: goto 00e7
      // 00dd: ldc2_w -4203951690713179983
      // 00e0: lload 2
      // 00e1: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00e6: athrow
      // 00e7: bipush 2
      // 00e8: bipush 5
      // 00e9: iand
      // 00ea: bipush 1
      // 00eb: dup
      // 00ec: pop2
      // 00ed: ldc2_w -4206179902811560958
      // 00f0: lload 2
      // 00f1: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f6: return
      // 00f7: ldc2_w -4206128779510680080
      // 00fa: lload 2
      // 00fb: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0100: ldc2_w -4204094247191629347
      // 0103: lload 2
      // 0104: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0109: ldc2_w -4204749696125909234
      // 010c: lload 2
      // 010d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0112: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0115: astore 1
      // 0116: ldc2_w -4206128779510680080
      // 0119: lload 2
      // 011a: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011f: ldc2_w -4207224368368473345
      // 0122: lload 2
      // 0123: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0128: ldc2_w -4204749696125909234
      // 012b: lload 2
      // 012c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0131: checkcast java/lang/Boolean
      // 0134: ldc2_w -4202054694215953274
      // 0137: lload 2
      // 0138: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013d: iload 4
      // 013f: ifne 0198
      // 0142: ifeq 019c
      // 0145: goto 0152
      // 0148: ldc2_w -4203951690713179983
      // 014b: lload 2
      // 014c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0151: athrow
      // 0152: ldc2_w -4209354611101223579
      // 0155: lload 2
      // 0156: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015b: ldc2_w -4207144014812595846
      // 015e: lload 2
      // 015f: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0164: ldc2_w -4208881779150263947
      // 0167: lload 2
      // 0168: invokedynamic é (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016d: ldc_w 45.0
      // 0170: fdiv
      // 0171: ldc2_w -4203982279858771935
      // 0174: lload 2
      // 0175: invokedynamic k (FJJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017a: sipush 3377
      // 017d: ldc2_w 9171222597790478072
      // 0180: lload 2
      // 0181: lxor
      // 0182: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_FA36A7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0187: bipush 1
      // 0188: dup
      // 0189: pop2
      // 018a: imul
      // 018b: goto 0198
      // 018e: ldc2_w -4203951690713179983
      // 0191: lload 2
      // 0192: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0197: athrow
      // 0198: i2f
      // 0199: goto 01b7
      // 019c: ldc2_w -4209354611101223579
      // 019f: lload 2
      // 01a0: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a5: ldc2_w -4207144014812595846
      // 01a8: lload 2
      // 01a9: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ae: ldc2_w -4208881779150263947
      // 01b1: lload 2
      // 01b2: invokedynamic é (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b7: fstore 7
      // 01b9: aload 5
      // 01bb: ldc2_w -4204421608084723630
      // 01be: lload 2
      // 01bf: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c4: iload 4
      // 01c6: ifne 0212
      // 01c9: ifeq 0200
      // 01cc: goto 01d9
      // 01cf: ldc2_w -4203951690713179983
      // 01d2: lload 2
      // 01d3: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d8: athrow
      // 01d9: ldc2_w -4206128779510680080
      // 01dc: lload 2
      // 01dd: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e2: bipush 3
      // 01e3: bipush 4
      // 01e4: iand
      // 01e5: bipush 1
      // 01e6: dup
      // 01e7: pop2
      // 01e8: ldc2_w -4204635110011641141
      // 01eb: lload 2
      // 01ec: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f1: aload 5
      // 01f3: goto 075e
      // 01f6: ldc2_w -4203951690713179983
      // 01f9: lload 2
      // 01fa: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ff: athrow
      // 0200: ldc2_w -4204573839090038867
      // 0203: lload 2
      // 0204: invokedynamic k (JJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0209: ldc2_w -4203259464178272836
      // 020c: lload 2
      // 020d: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0212: iload 4
      // 0214: ifne 023a
      // 0217: ifne 0236
      // 021a: goto 0227
      // 021d: ldc2_w -4203951690713179983
      // 0220: lload 2
      // 0221: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0226: athrow
      // 0227: aload 5
      // 0229: goto 075e
      // 022c: ldc2_w -4203951690713179983
      // 022f: lload 2
      // 0230: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0235: athrow
      // 0236: bipush 0
      // 0237: bipush 1
      // 0238: dup
      // 0239: pop2
      // 023a: istore 14
      // 023c: ldc2_w -4209354611101223579
      // 023f: lload 2
      // 0240: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0245: ldc2_w -4207144014812595846
      // 0248: lload 2
      // 0249: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024e: iload 4
      // 0250: ifne 02e5
      // 0253: ldc2_w -4204713784143214270
      // 0256: lload 2
      // 0257: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025c: ifne 02d3
      // 025f: goto 026c
      // 0262: ldc2_w -4203951690713179983
      // 0265: lload 2
      // 0266: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026b: athrow
      // 026c: aload 1
      // 026d: ldc2_w -4206721394874492844
      // 0270: lload 2
      // 0271: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Enum_99D23D; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0276: ldc2_w -4207864848719938825
      // 0279: lload 2
      // 027a: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027f: iload 4
      // 0281: ifne 02c1
      // 0284: goto 0291
      // 0287: ldc2_w -4203951690713179983
      // 028a: lload 2
      // 028b: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0290: athrow
      // 0291: ifne 02d3
      // 0294: goto 02a1
      // 0297: ldc2_w -4203951690713179983
      // 029a: lload 2
      // 029b: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a0: athrow
      // 02a1: aload 1
      // 02a2: ldc2_w -4203538426588343842
      // 02a5: lload 2
      // 02a6: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Enum_99D23D; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ab: ldc2_w -4207864848719938825
      // 02ae: lload 2
      // 02af: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b4: goto 02c1
      // 02b7: ldc2_w -4203951690713179983
      // 02ba: lload 2
      // 02bb: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c0: athrow
      // 02c1: ifne 02d3
      // 02c4: aload 5
      // 02c6: goto 075e
      // 02c9: ldc2_w -4203951690713179983
      // 02cc: lload 2
      // 02cd: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d2: athrow
      // 02d3: ldc2_w -4209354611101223579
      // 02d6: lload 2
      // 02d7: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02dc: ldc2_w -4207144014812595846
      // 02df: lload 2
      // 02e0: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e5: fload 7
      // 02e7: ldc2_w 3.0
      // 02ea: fconst_1
      // 02eb: fconst_0
      // 02ec: ldc2_w -4206635917573029831
      // 02ef: lload 2
      // 02f0: invokedynamic k (Ljava/lang/Object;FDFFJJ)[D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f5: astore 0
      // 02f6: ldc2_w -4206128779510680080
      // 02f9: lload 2
      // 02fa: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ff: ldc2_w -4208808347718978709
      // 0302: lload 2
      // 0303: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0308: ldc2_w -4204749696125909234
      // 030b: lload 2
      // 030c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0311: checkcast java/lang/Double
      // 0314: ldc2_w -4205384801745846401
      // 0317: lload 2
      // 0318: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031d: dstore 8
      // 031f: ldc2_w -4206128779510680080
      // 0322: lload 2
      // 0323: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0328: ldc2_w -4207117182047618812
      // 032b: lload 2
      // 032c: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0331: ldc2_w -4204749696125909234
      // 0334: lload 2
      // 0335: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033a: checkcast java/lang/Double
      // 033d: ldc2_w -4205384801745846401
      // 0340: lload 2
      // 0341: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0346: dstore 10
      // 0348: ldc2_w -4206128779510680080
      // 034b: lload 2
      // 034c: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0351: ldc2_w -4206861500611614947
      // 0354: lload 2
      // 0355: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035a: ldc2_w -4204749696125909234
      // 035d: lload 2
      // 035e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0363: checkcast java/lang/Double
      // 0366: ldc2_w -4205384801745846401
      // 0369: lload 2
      // 036a: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036f: dstore 12
      // 0371: new net/minecraft/class_243
      // 0374: dup
      // 0375: aload 0
      // 0376: bipush 3
      // 0377: bipush 3
      // 0378: ixor
      // 0379: bipush 1
      // 037a: dup
      // 037b: pop2
      // 037c: daload
      // 037d: dconst_0
      // 037e: aload 0
      // 037f: bipush 3
      // 0380: bipush 5
      // 0381: iand
      // 0382: dup
      // 0383: dup
      // 0384: pop2
      // 0385: daload
      // 0386: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0389: ldc2_w -4206063172950039067
      // 038c: lload 2
      // 038d: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0392: dload 8
      // 0394: ldc2_w -4206291033770327109
      // 0397: lload 2
      // 0398: invokedynamic é (Ljava/lang/Object;DJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039d: astore 6
      // 039f: new net/minecraft/class_238
      // 03a2: dup
      // 03a3: dconst_0
      // 03a4: dup2
      // 03a5: dup2_x2
      // 03a6: dload 12
      // 03a8: dconst_0
      // 03a9: dup2_x2
      // 03aa: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 03ad: dload 10
      // 03af: ldc2_w 2.0
      // 03b2: ddiv
      // 03b3: dconst_0
      // 03b4: dload 10
      // 03b6: ldc2_w 2.0
      // 03b9: ddiv
      // 03ba: ldc2_w -4208658683282747165
      // 03bd: lload 2
      // 03be: invokedynamic é (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c3: ldc2_w -4209354611101223579
      // 03c6: lload 2
      // 03c7: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03cc: ldc2_w -4207144014812595846
      // 03cf: lload 2
      // 03d0: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d5: ldc2_w -4205347016229606113
      // 03d8: lload 2
      // 03d9: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03de: ldc2_w -4203474775475800264
      // 03e1: lload 2
      // 03e2: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e7: astore 15
      // 03e9: bipush 3
      // 03ea: bipush 4
      // 03eb: iand
      // 03ec: bipush 1
      // 03ed: dup
      // 03ee: pop2
      // 03ef: istore 16
      // 03f1: ldc2_w -4206128779510680080
      // 03f4: lload 2
      // 03f5: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03fa: iload 4
      // 03fc: ifne 044c
      // 03ff: ldc2_w -4204094247191629347
      // 0402: lload 2
      // 0403: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0408: ldc2_w -4204749696125909234
      // 040b: lload 2
      // 040c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0411: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0414: ldc2_w -4204819619520325241
      // 0417: lload 2
      // 0418: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Enum_99D23D; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041d: ldc2_w -4207864848719938825
      // 0420: lload 2
      // 0421: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0426: ifeq 045e
      // 0429: goto 0436
      // 042c: ldc2_w -4203951690713179983
      // 042f: lload 2
      // 0430: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0435: athrow
      // 0436: ldc2_w -4206128779510680080
      // 0439: lload 2
      // 043a: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043f: goto 044c
      // 0442: ldc2_w -4203951690713179983
      // 0445: lload 2
      // 0446: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044b: athrow
      // 044c: bipush 2
      // 044d: bipush 5
      // 044e: iand
      // 044f: bipush 1
      // 0450: dup
      // 0451: pop2
      // 0452: ldc2_w -4205229427496897064
      // 0455: lload 2
      // 0456: invokedynamic é (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045b: goto 045f
      // 045e: dconst_0
      // 045f: dstore 17
      // 0461: dload 17
      // 0463: ldc2_w 5.0
      // 0466: dcmpl
      // 0467: iload 4
      // 0469: ifne 049c
      // 046c: ifle 0484
      // 046f: goto 047c
      // 0472: ldc2_w -4203951690713179983
      // 0475: lload 2
      // 0476: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047b: athrow
      // 047c: dconst_0
      // 047d: dstore 17
      // 047f: dload 10
      // 0481: goto 04a4
      // 0484: dload 17
      // 0486: iload 4
      // 0488: ifne 04a0
      // 048b: ldc2_w 0.01
      // 048e: dcmpg
      // 048f: goto 049c
      // 0492: ldc2_w -4203951690713179983
      // 0495: lload 2
      // 0496: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049b: athrow
      // 049c: ifge 04a2
      // 049f: dconst_0
      // 04a0: dstore 17
      // 04a2: dload 10
      // 04a4: dneg
      // 04a5: ldc2_w 2.0
      // 04a8: ddiv
      // 04a9: dup2
      // 04aa: dstore 19
      // 04ac: dload 10
      // 04ae: ldc2_w 2.0
      // 04b1: ddiv
      // 04b2: dcmpg
      // 04b3: ifge 068f
      // 04b6: iload 4
      // 04b8: ifne 075d
      // 04bb: goto 04c8
      // 04be: ldc2_w -4203951690713179983
      // 04c1: lload 2
      // 04c2: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c7: athrow
      // 04c8: dconst_0
      // 04c9: dup2
      // 04ca: dstore 21
      // 04cc: dload 12
      // 04ce: dcmpg
      // 04cf: ifge 0683
      // 04d2: fload 7
      // 04d4: ldc_w 90.0
      // 04d7: fadd
      // 04d8: f2d
      // 04d9: ldc2_w -4208281260108975546
      // 04dc: lload 2
      // 04dd: invokedynamic k (DJJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e2: dup2
      // 04e3: dstore 23
      // 04e5: ldc2_w -4207360121292180429
      // 04e8: lload 2
      // 04e9: invokedynamic k (DJJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ee: dstore 25
      // 04f0: dload 23
      // 04f2: ldc2_w -4205945034517095148
      // 04f5: lload 2
      // 04f6: invokedynamic k (DJJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04fb: dstore 23
      // 04fd: dload 19
      // 04ff: dload 23
      // 0501: dmul
      // 0502: dstore 23
      // 0504: dload 19
      // 0506: dneg
      // 0507: dload 25
      // 0509: dmul
      // 050a: dstore 25
      // 050c: iload 4
      // 050e: ifne 068f
      // 0511: ldc2_w -4209354611101223579
      // 0514: lload 2
      // 0515: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051a: ldc2_w -4207144014812595846
      // 051d: lload 2
      // 051e: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0523: ldc2_w -4205347016229606113
      // 0526: lload 2
      // 0527: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052c: dload 23
      // 052e: dload 21
      // 0530: dload 25
      // 0532: ldc2_w -4201660863433408037
      // 0535: lload 2
      // 0536: invokedynamic é (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053b: dload 17
      // 053d: dconst_0
      // 053e: dup2_x2
      // 053f: ldc2_w -4206458855358234693
      // 0542: lload 2
      // 0543: invokedynamic é (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0548: dup
      // 0549: astore 23
      // 054b: dup
      // 054c: aload 6
      // 054e: ldc2_w -4206805772976728381
      // 0551: lload 2
      // 0552: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0557: dup
      // 0558: astore 24
      // 055a: ldc2_w -4203830037260949204
      // 055d: lload 2
      // 055e: invokedynamic å (JJ)Lnet/minecraft/class_3959$class_3960; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0563: ldc2_w -4202993206830057153
      // 0566: lload 2
      // 0567: invokedynamic å (JJ)Lnet/minecraft/class_3959$class_242; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056c: ldc2_w -4209354611101223579
      // 056f: lload 2
      // 0570: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0575: ldc2_w -4207144014812595846
      // 0578: lload 2
      // 0579: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057e: ldc2_w -4207920728621709562
      // 0581: lload 2
      // 0582: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0587: ldc2_w -4201394071097152739
      // 058a: lload 2
      // 058b: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0590: iload 4
      // 0592: ifne 05d6
      // 0595: ldc2_w -4207529151730509452
      // 0598: lload 2
      // 0599: invokedynamic å (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059e: if_acmpeq 05bb
      // 05a1: goto 05ae
      // 05a4: ldc2_w -4203951690713179983
      // 05a7: lload 2
      // 05a8: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ad: athrow
      // 05ae: bipush 3
      // 05af: bipush 1
      // 05b0: ishr
      // 05b1: dup
      // 05b2: dup
      // 05b3: pop2
      // 05b4: istore 16
      // 05b6: dload 21
      // 05b8: goto 0679
      // 05bb: ldc2_w -4206128779510680080
      // 05be: lload 2
      // 05bf: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c4: ldc2_w -4209123910001264493
      // 05c7: lload 2
      // 05c8: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05cd: ldc2_w -4204749696125909234
      // 05d0: lload 2
      // 05d1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d6: checkcast java/lang/Boolean
      // 05d9: ldc2_w -4202054694215953274
      // 05dc: lload 2
      // 05dd: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e2: ifeq 0677
      // 05e5: ldc2_w -4209354611101223579
      // 05e8: lload 2
      // 05e9: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ee: ldc2_w -4207144014812595846
      // 05f1: lload 2
      // 05f2: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f7: aload 23
      // 05f9: aload 24
      // 05fb: aload 15
      // 05fd: aload 6
      // 05ff: ldc2_w -4202721034966001812
      // 0602: lload 2
      // 0603: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0608: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, net/minecraft/class_1297.method_5810 ()Z, (Lnet/minecraft/class_1297;)Z ]
      // 060d: dload 8
      // 060f: ldc2_w -4202362209697905577
      // 0612: lload 2
      // 0613: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)Lnet/minecraft/class_3966; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0618: dup
      // 0619: astore 27
      // 061b: iload 4
      // 061d: ifne 0632
      // 0620: ifnull 0677
      // 0623: goto 0630
      // 0626: ldc2_w -4203951690713179983
      // 0629: lload 2
      // 062a: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062f: athrow
      // 0630: aload 27
      // 0632: ldc2_w -4206515927931969730
      // 0635: lload 2
      // 0636: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063b: ldc2_w -4207529151730509452
      // 063e: lload 2
      // 063f: invokedynamic å (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0644: ldc2_w -4202447146950921034
      // 0647: lload 2
      // 0648: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064d: iload 4
      // 064f: ifne 0675
      // 0652: ifne 0677
      // 0655: goto 0662
      // 0658: ldc2_w -4203951690713179983
      // 065b: lload 2
      // 065c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0661: athrow
      // 0662: bipush 2
      // 0663: bipush 3
      // 0664: ixor
      // 0665: dup
      // 0666: dup
      // 0667: pop2
      // 0668: goto 0675
      // 066b: ldc2_w -4203951690713179983
      // 066e: lload 2
      // 066f: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0674: athrow
      // 0675: istore 16
      // 0677: dload 21
      // 0679: ldc2_w 0.5
      // 067c: dadd
      // 067d: dup2
      // 067e: dstore 21
      // 0680: goto 04cc
      // 0683: dload 19
      // 0685: ldc2_w 0.1
      // 0688: dadd
      // 0689: dup2
      // 068a: dstore 19
      // 068c: goto 04ac
      // 068f: iload 16
      // 0691: ifeq 075d
      // 0694: sipush 28047
      // 0697: ldc2_w 8791534549709037920
      // 069a: lload 2
      // 069b: lxor
      // 069c: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a1: ldc2_w -4208595435310922651
      // 06a4: lload 2
      // 06a5: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06aa: ldc2_w -4208919233755364126
      // 06ad: lload 2
      // 06ae: invokedynamic k (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b3: aload 5
      // 06b5: dup
      // 06b6: dup_x1
      // 06b7: bipush 3
      // 06b8: bipush 1
      // 06b9: ishr
      // 06ba: dup
      // 06bb: dup
      // 06bc: pop2
      // 06bd: ldc2_w -4204421608084723630
      // 06c0: lload 2
      // 06c1: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c6: ldc2_w -4206128779510680080
      // 06c9: lload 2
      // 06ca: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06cf: bipush 3
      // 06d0: bipush 3
      // 06d1: ixor
      // 06d2: bipush 1
      // 06d3: dup
      // 06d4: pop2
      // 06d5: ldc2_w -4203268610964316668
      // 06d8: lload 2
      // 06d9: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06de: ldc2_w -4206128779510680080
      // 06e1: lload 2
      // 06e2: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e7: ldc2_w -4203820393030648895
      // 06ea: lload 2
      // 06eb: invokedynamic é (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f0: ldc2_w -4206128779510680080
      // 06f3: lload 2
      // 06f4: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f9: bipush 3
      // 06fa: bipush 5
      // 06fb: iand
      // 06fc: dup
      // 06fd: dup
      // 06fe: pop2
      // 06ff: ldc2_w -4206179902811560958
      // 0702: lload 2
      // 0703: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0708: ldc2_w -4209354611101223579
      // 070b: lload 2
      // 070c: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0711: ldc2_w -4207144014812595846
      // 0714: lload 2
      // 0715: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071a: ldc2_w -4208881779150263947
      // 071d: lload 2
      // 071e: invokedynamic é (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0723: ldc2_w -4208024987694087836
      // 0726: lload 2
      // 0727: invokedynamic z (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072c: ldc2_w -4209354611101223579
      // 072f: lload 2
      // 0730: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0735: ldc2_w -4207144014812595846
      // 0738: lload 2
      // 0739: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073e: ldc2_w -4208529371097830580
      // 0741: lload 2
      // 0742: invokedynamic é (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0747: ldc2_w -4205151551579498780
      // 074a: lload 2
      // 074b: invokedynamic z (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0750: goto 075d
      // 0753: ldc2_w -4203951690713179983
      // 0756: lload 2
      // 0757: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075c: athrow
      // 075d: return
      // 075e: ldc2_w -4204421608084723630
      // 0761: lload 2
      // 0762: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0767: iload 4
      // 0769: ifne 07a0
      // 076c: ifne 077d
      // 076f: goto 077c
      // 0772: ldc2_w -4203951690713179983
      // 0775: lload 2
      // 0776: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077b: athrow
      // 077c: return
      // 077d: ldc2_w -4206128779510680080
      // 0780: lload 2
      // 0781: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0786: bipush 5
      // 0787: bipush 3
      // 0788: ishr
      // 0789: bipush 1
      // 078a: dup
      // 078b: pop2
      // 078c: ldc2_w -4204906696658745952
      // 078f: lload 2
      // 0790: invokedynamic z (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0795: aload 5
      // 0797: ldc2_w -4203682186940785795
      // 079a: lload 2
      // 079b: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a0: iload 4
      // 07a2: ifne 0fca
      // 07a5: ifne 0fa6
      // 07a8: goto 07b5
      // 07ab: ldc2_w -4203951690713179983
      // 07ae: lload 2
      // 07af: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b4: athrow
      // 07b5: ldc2_w -4209354611101223579
      // 07b8: lload 2
      // 07b9: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07be: ldc2_w -4207144014812595846
      // 07c1: lload 2
      // 07c2: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c7: ldc2_w -4201739323614504335
      // 07ca: lload 2
      // 07cb: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d0: iload 4
      // 07d2: ifne 084f
      // 07d5: goto 07e2
      // 07d8: ldc2_w -4203951690713179983
      // 07db: lload 2
      // 07dc: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e1: athrow
      // 07e2: ifeq 082f
      // 07e5: goto 07f2
      // 07e8: ldc2_w -4203951690713179983
      // 07eb: lload 2
      // 07ec: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f1: athrow
      // 07f2: ldc2_w -4209354611101223579
      // 07f5: lload 2
      // 07f6: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07fb: ldc2_w -4207144014812595846
      // 07fe: lload 2
      // 07ff: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0804: iload 4
      // 0806: ifne 0907
      // 0809: goto 0816
      // 080c: ldc2_w -4203951690713179983
      // 080f: lload 2
      // 0810: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0815: athrow
      // 0816: ldc2_w -4204713784143214270
      // 0819: lload 2
      // 081a: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081f: ifeq 08f5
      // 0822: goto 082f
      // 0825: ldc2_w -4203951690713179983
      // 0828: lload 2
      // 0829: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082e: athrow
      // 082f: aload 1
      // 0830: ldc2_w -4206721394874492844
      // 0833: lload 2
      // 0834: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Enum_99D23D; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0839: ldc2_w -4207864848719938825
      // 083c: lload 2
      // 083d: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0842: goto 084f
      // 0845: ldc2_w -4203951690713179983
      // 0848: lload 2
      // 0849: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084e: athrow
      // 084f: iload 4
      // 0851: ifne 089e
      // 0854: ifne 08f5
      // 0857: goto 0864
      // 085a: ldc2_w -4203951690713179983
      // 085d: lload 2
      // 085e: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0863: athrow
      // 0864: ldc2_w -4209354611101223579
      // 0867: lload 2
      // 0868: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086d: ldc2_w -4207144014812595846
      // 0870: lload 2
      // 0871: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0876: iload 4
      // 0878: ifne 08c0
      // 087b: goto 0888
      // 087e: ldc2_w -4203951690713179983
      // 0881: lload 2
      // 0882: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0887: athrow
      // 0888: ldc2_w -4204713784143214270
      // 088b: lload 2
      // 088c: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0891: goto 089e
      // 0894: ldc2_w -4203951690713179983
      // 0897: lload 2
      // 0898: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089d: athrow
      // 089e: ifeq 08f4
      // 08a1: ldc2_w -4209354611101223579
      // 08a4: lload 2
      // 08a5: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08aa: ldc2_w -4207144014812595846
      // 08ad: lload 2
      // 08ae: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b3: goto 08c0
      // 08b6: ldc2_w -4203951690713179983
      // 08b9: lload 2
      // 08ba: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bf: athrow
      // 08c0: ldc2_w -4208403820499170650
      // 08c3: lload 2
      // 08c4: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c9: new net/minecraft/class_2848
      // 08cc: dup
      // 08cd: ldc2_w -4209354611101223579
      // 08d0: lload 2
      // 08d1: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d6: ldc2_w -4207144014812595846
      // 08d9: lload 2
      // 08da: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08df: ldc2_w -4202180105810191232
      // 08e2: lload 2
      // 08e3: invokedynamic å (JJ)Lnet/minecraft/class_2848$class_2849; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e8: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 08eb: ldc2_w -4205557742569818563
      // 08ee: lload 2
      // 08ef: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f4: return
      // 08f5: ldc2_w -4209354611101223579
      // 08f8: lload 2
      // 08f9: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fe: ldc2_w -4207144014812595846
      // 0901: lload 2
      // 0902: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0907: ldc2_w -4205347016229606113
      // 090a: lload 2
      // 090b: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0910: dup
      // 0911: astore 14
      // 0913: fload 7
      // 0915: ldc2_w -4206128779510680080
      // 0918: lload 2
      // 0919: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091e: ldc2_w -4201865078119054101
      // 0921: lload 2
      // 0922: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0927: ldc2_w -4204749696125909234
      // 092a: lload 2
      // 092b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0930: checkcast java/lang/Double
      // 0933: ldc2_w -4205384801745846401
      // 0936: lload 2
      // 0937: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093c: ldc2_w -4208368413600540651
      // 093f: lload 2
      // 0940: invokedynamic k (Ljava/lang/Object;FDJJ)Lbaritone/api/pathing/goals/GoalXZ; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0945: astore 0
      // 0946: ldc2_w -4206128779510680080
      // 0949: lload 2
      // 094a: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094f: ldc2_w -4203069263875980322
      // 0952: lload 2
      // 0953: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0958: ldc2_w -4204749696125909234
      // 095b: lload 2
      // 095c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0961: checkcast java/lang/Boolean
      // 0964: ldc2_w -4202054694215953274
      // 0967: lload 2
      // 0968: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096d: iload 4
      // 096f: ifne 0d3b
      // 0972: ifeq 0d07
      // 0975: goto 0982
      // 0978: ldc2_w -4203951690713179983
      // 097b: lload 2
      // 097c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0981: athrow
      // 0982: aload 0
      // 0983: checkcast baritone/api/pathing/goals/GoalXZ
      // 0986: dup
      // 0987: astore 8
      // 0989: dup
      // 098a: ldc2_w -4203164370455044494
      // 098d: lload 2
      // 098e: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0993: ldc2_w -4202856720353287774
      // 0996: lload 2
      // 0997: invokedynamic k (IJJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099c: istore 9
      // 099e: ldc2_w -4204494330945509642
      // 09a1: lload 2
      // 09a2: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a7: ldc2_w -4202856720353287774
      // 09aa: lload 2
      // 09ab: invokedynamic k (IJJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b0: istore 10
      // 09b2: iload 9
      // 09b4: sipush 27987
      // 09b7: ldc2_w 8214346136823025307
      // 09ba: lload 2
      // 09bb: lxor
      // 09bc: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_FA36A7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c1: bipush 1
      // 09c2: dup
      // 09c3: pop2
      // 09c4: iload 4
      // 09c6: ifne 0a62
      // 09c9: if_icmple 0a60
      // 09cc: goto 09d9
      // 09cf: ldc2_w -4203951690713179983
      // 09d2: lload 2
      // 09d3: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d8: athrow
      // 09d9: iload 10
      // 09db: sipush 13976
      // 09de: ldc2_w 1998016048621688147
      // 09e1: lload 2
      // 09e2: lxor
      // 09e3: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_FA36A7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e8: bipush 1
      // 09e9: dup
      // 09ea: pop2
      // 09eb: iload 4
      // 09ed: ifne 0a62
      // 09f0: goto 09fd
      // 09f3: ldc2_w -4203951690713179983
      // 09f6: lload 2
      // 09f7: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09fc: athrow
      // 09fd: if_icmple 0a60
      // 0a00: goto 0a0d
      // 0a03: ldc2_w -4203951690713179983
      // 0a06: lload 2
      // 0a07: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0c: athrow
      // 0a0d: iload 9
      // 0a0f: iload 10
      // 0a11: isub
      // 0a12: ldc2_w -4202856720353287774
      // 0a15: lload 2
      // 0a16: invokedynamic k (IJJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1b: sipush 30598
      // 0a1e: ldc2_w 8627460509427487817
      // 0a21: lload 2
      // 0a22: lxor
      // 0a23: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_FA36A7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a28: bipush 1
      // 0a29: dup
      // 0a2a: pop2
      // 0a2b: iload 4
      // 0a2d: ifne 0a62
      // 0a30: goto 0a3d
      // 0a33: ldc2_w -4203951690713179983
      // 0a36: lload 2
      // 0a37: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3c: athrow
      // 0a3d: if_icmpge 0a60
      // 0a40: goto 0a4d
      // 0a43: ldc2_w -4203951690713179983
      // 0a46: lload 2
      // 0a47: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4c: athrow
      // 0a4d: bipush 4
      // 0a4e: bipush 5
      // 0a4f: ixor
      // 0a50: dup
      // 0a51: dup
      // 0a52: pop2
      // 0a53: goto 0a64
      // 0a56: ldc2_w -4203951690713179983
      // 0a59: lload 2
      // 0a5a: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5f: athrow
      // 0a60: bipush 0
      // 0a61: bipush 1
      // 0a62: dup
      // 0a63: pop2
      // 0a64: istore 11
      // 0a66: iload 11
      // 0a68: iload 4
      // 0a6a: ifne 0c72
      // 0a6d: ifeq 0c63
      // 0a70: goto 0a7d
      // 0a73: ldc2_w -4203951690713179983
      // 0a76: lload 2
      // 0a77: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7c: athrow
      // 0a7d: aload 8
      // 0a7f: ldc2_w -4203164370455044494
      // 0a82: lload 2
      // 0a83: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a88: iload 4
      // 0a8a: ifne 0abe
      // 0a8d: goto 0a9a
      // 0a90: ldc2_w -4203951690713179983
      // 0a93: lload 2
      // 0a94: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a99: athrow
      // 0a9a: ifge 0abd
      // 0a9d: goto 0aaa
      // 0aa0: ldc2_w -4203951690713179983
      // 0aa3: lload 2
      // 0aa4: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa9: athrow
      // 0aaa: bipush 3
      // 0aab: bipush 5
      // 0aac: iand
      // 0aad: dup
      // 0aae: dup
      // 0aaf: pop2
      // 0ab0: goto 0ac1
      // 0ab3: ldc2_w -4203951690713179983
      // 0ab6: lload 2
      // 0ab7: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0abc: athrow
      // 0abd: bipush 0
      // 0abe: bipush 1
      // 0abf: dup
      // 0ac0: pop2
      // 0ac1: istore 12
      // 0ac3: aload 8
      // 0ac5: ldc2_w -4204494330945509642
      // 0ac8: lload 2
      // 0ac9: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ace: iload 4
      // 0ad0: ifne 0af7
      // 0ad3: ifge 0af6
      // 0ad6: goto 0ae3
      // 0ad9: ldc2_w -4203951690713179983
      // 0adc: lload 2
      // 0add: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae2: athrow
      // 0ae3: bipush 2
      // 0ae4: bipush 3
      // 0ae5: ixor
      // 0ae6: dup
      // 0ae7: dup
      // 0ae8: pop2
      // 0ae9: goto 0afa
      // 0aec: ldc2_w -4203951690713179983
      // 0aef: lload 2
      // 0af0: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af5: athrow
      // 0af6: bipush 0
      // 0af7: bipush 1
      // 0af8: dup
      // 0af9: pop2
      // 0afa: istore 13
      // 0afc: iload 9
      // 0afe: i2d
      // 0aff: aload 14
      // 0b01: ldc2_w -4205895877161381308
      // 0b04: lload 2
      // 0b05: invokedynamic e (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0a: ldc2_w -4206929763314462442
      // 0b0d: lload 2
      // 0b0e: invokedynamic k (DJJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b13: dcmpg
      // 0b14: iload 4
      // 0b16: ifne 0b74
      // 0b19: iflt 0b63
      // 0b1c: goto 0b29
      // 0b1f: ldc2_w -4203951690713179983
      // 0b22: lload 2
      // 0b23: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b28: athrow
      // 0b29: iload 10
      // 0b2b: i2d
      // 0b2c: aload 14
      // 0b2e: ldc2_w -4203757104448992809
      // 0b31: lload 2
      // 0b32: invokedynamic e (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b37: ldc2_w -4206929763314462442
      // 0b3a: lload 2
      // 0b3b: invokedynamic k (DJJ)D bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b40: dcmpg
      // 0b41: iload 4
      // 0b43: ifne 0b78
      // 0b46: goto 0b53
      // 0b49: ldc2_w -4203951690713179983
      // 0b4c: lload 2
      // 0b4d: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b52: athrow
      // 0b53: ifge 0b77
      // 0b56: goto 0b63
      // 0b59: ldc2_w -4203951690713179983
      // 0b5c: lload 2
      // 0b5d: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b62: athrow
      // 0b63: bipush 1
      // 0b64: dup
      // 0b65: dup
      // 0b66: pop2
      // 0b67: goto 0b74
      // 0b6a: ldc2_w -4203951690713179983
      // 0b6d: lload 2
      // 0b6e: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b73: athrow
      // 0b74: goto 0b7b
      // 0b77: bipush 0
      // 0b78: bipush 1
      // 0b79: dup
      // 0b7a: pop2
      // 0b7b: istore 6
      // 0b7d: iload 6
      // 0b7f: iload 4
      // 0b81: ifne 0bc9
      // 0b84: ifeq 0bba
      // 0b87: goto 0b94
      // 0b8a: ldc2_w -4203951690713179983
      // 0b8d: lload 2
      // 0b8e: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b93: athrow
      // 0b94: iload 9
      // 0b96: iload 4
      // 0b98: ifne 0bc9
      // 0b9b: goto 0ba8
      // 0b9e: ldc2_w -4203951690713179983
      // 0ba1: lload 2
      // 0ba2: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba7: athrow
      // 0ba8: iload 10
      // 0baa: if_icmpgt 0be5
      // 0bad: goto 0bba
      // 0bb0: ldc2_w -4203951690713179983
      // 0bb3: lload 2
      // 0bb4: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb9: athrow
      // 0bba: iload 6
      // 0bbc: goto 0bc9
      // 0bbf: ldc2_w -4203951690713179983
      // 0bc2: lload 2
      // 0bc3: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc8: athrow
      // 0bc9: iload 4
      // 0bcb: ifne 0be0
      // 0bce: ifne 0c24
      // 0bd1: goto 0bde
      // 0bd4: ldc2_w -4203951690713179983
      // 0bd7: lload 2
      // 0bd8: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bdd: athrow
      // 0bde: iload 9
      // 0be0: iload 10
      // 0be2: if_icmpge 0c24
      // 0be5: new baritone/api/pathing/goals/GoalXZ
      // 0be8: dup
      // 0be9: iload 12
      // 0beb: iload 9
      // 0bed: swap
      // 0bee: ifeq 0c0e
      // 0bf1: goto 0bfe
      // 0bf4: ldc2_w -4203951690713179983
      // 0bf7: lload 2
      // 0bf8: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bfd: athrow
      // 0bfe: ineg
      // 0bff: iload 13
      // 0c01: goto 0c10
      // 0c04: ldc2_w -4203951690713179983
      // 0c07: lload 2
      // 0c08: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0d: athrow
      // 0c0e: iload 13
      // 0c10: ifeq 0c19
      // 0c13: iload 9
      // 0c15: ineg
      // 0c16: goto 0c1b
      // 0c19: iload 9
      // 0c1b: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 0c1e: astore 0
      // 0c1f: iload 4
      // 0c21: ifeq 0e0c
      // 0c24: new baritone/api/pathing/goals/GoalXZ
      // 0c27: dup
      // 0c28: iload 12
      // 0c2a: iload 10
      // 0c2c: swap
      // 0c2d: ifeq 0c4d
      // 0c30: goto 0c3d
      // 0c33: ldc2_w -4203951690713179983
      // 0c36: lload 2
      // 0c37: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3c: athrow
      // 0c3d: ineg
      // 0c3e: iload 13
      // 0c40: goto 0c4f
      // 0c43: ldc2_w -4203951690713179983
      // 0c46: lload 2
      // 0c47: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4c: athrow
      // 0c4d: iload 13
      // 0c4f: ifeq 0c58
      // 0c52: iload 10
      // 0c54: ineg
      // 0c55: goto 0c5a
      // 0c58: iload 10
      // 0c5a: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 0c5d: astore 0
      // 0c5e: iload 4
      // 0c60: ifeq 0e0c
      // 0c63: iload 9
      // 0c65: goto 0c72
      // 0c68: ldc2_w -4203951690713179983
      // 0c6b: lload 2
      // 0c6c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c71: athrow
      // 0c72: sipush 27101
      // 0c75: ldc2_w 4298698537531623959
      // 0c78: lload 2
      // 0c79: lxor
      // 0c7a: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_FA36A7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7f: bipush 1
      // 0c80: dup
      // 0c81: pop2
      // 0c82: iload 4
      // 0c84: ifne 0ce6
      // 0c87: if_icmpgt 0cb5
      // 0c8a: goto 0c97
      // 0c8d: ldc2_w -4203951690713179983
      // 0c90: lload 2
      // 0c91: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c96: athrow
      // 0c97: new baritone/api/pathing/goals/GoalXZ
      // 0c9a: dup
      // 0c9b: bipush 3
      // 0c9c: bipush 2
      // 0c9d: ishr
      // 0c9e: bipush 1
      // 0c9f: dup
      // 0ca0: pop2
      // 0ca1: aload 8
      // 0ca3: ldc2_w -4204494330945509642
      // 0ca6: lload 2
      // 0ca7: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cac: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 0caf: astore 0
      // 0cb0: iload 4
      // 0cb2: ifeq 0e0c
      // 0cb5: iload 10
      // 0cb7: iload 4
      // 0cb9: ifne 0e33
      // 0cbc: goto 0cc9
      // 0cbf: ldc2_w -4203951690713179983
      // 0cc2: lload 2
      // 0cc3: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc8: athrow
      // 0cc9: sipush 27101
      // 0ccc: ldc2_w 4298698537531623959
      // 0ccf: lload 2
      // 0cd0: lxor
      // 0cd1: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_FA36A7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd6: bipush 1
      // 0cd7: dup
      // 0cd8: pop2
      // 0cd9: goto 0ce6
      // 0cdc: ldc2_w -4203951690713179983
      // 0cdf: lload 2
      // 0ce0: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce5: athrow
      // 0ce6: if_icmpgt 0e0c
      // 0ce9: new baritone/api/pathing/goals/GoalXZ
      // 0cec: dup
      // 0ced: aload 8
      // 0cef: ldc2_w -4203164370455044494
      // 0cf2: lload 2
      // 0cf3: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf8: bipush 2
      // 0cf9: bipush 5
      // 0cfa: iand
      // 0cfb: bipush 1
      // 0cfc: dup
      // 0cfd: pop2
      // 0cfe: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 0d01: astore 0
      // 0d02: iload 4
      // 0d04: ifeq 0e0c
      // 0d07: ldc2_w -4206128779510680080
      // 0d0a: lload 2
      // 0d0b: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d10: ldc2_w -4202573587265008159
      // 0d13: lload 2
      // 0d14: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d19: ldc2_w -4204749696125909234
      // 0d1c: lload 2
      // 0d1d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d22: checkcast java/lang/Boolean
      // 0d25: ldc2_w -4202054694215953274
      // 0d28: lload 2
      // 0d29: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2e: goto 0d3b
      // 0d31: ldc2_w -4203951690713179983
      // 0d34: lload 2
      // 0d35: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3a: athrow
      // 0d3b: iload 4
      // 0d3d: ifne 0db7
      // 0d40: ifeq 0d90
      // 0d43: goto 0d50
      // 0d46: ldc2_w -4203951690713179983
      // 0d49: lload 2
      // 0d4a: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4f: athrow
      // 0d50: aload 0
      // 0d51: checkcast baritone/api/pathing/goals/GoalXZ
      // 0d54: astore 8
      // 0d56: new baritone/api/pathing/goals/GoalXZ
      // 0d59: dup
      // 0d5a: ldc2_w -4206128779510680080
      // 0d5d: lload 2
      // 0d5e: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d63: ldc2_w -4208149121264328432
      // 0d66: lload 2
      // 0d67: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6c: ldc2_w -4204749696125909234
      // 0d6f: lload 2
      // 0d70: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d75: checkcast java/lang/Integer
      // 0d78: ldc2_w -4207277606560780561
      // 0d7b: lload 2
      // 0d7c: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d81: aload 8
      // 0d83: ldc2_w -4204494330945509642
      // 0d86: lload 2
      // 0d87: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8c: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 0d8f: astore 0
      // 0d90: ldc2_w -4206128779510680080
      // 0d93: lload 2
      // 0d94: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d99: ldc2_w -4207675920078733550
      // 0d9c: lload 2
      // 0d9d: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da2: ldc2_w -4204749696125909234
      // 0da5: lload 2
      // 0da6: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dab: checkcast java/lang/Boolean
      // 0dae: ldc2_w -4202054694215953274
      // 0db1: lload 2
      // 0db2: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db7: iload 4
      // 0db9: ifne 0e33
      // 0dbc: ifeq 0e0c
      // 0dbf: goto 0dcc
      // 0dc2: ldc2_w -4203951690713179983
      // 0dc5: lload 2
      // 0dc6: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dcb: athrow
      // 0dcc: aload 0
      // 0dcd: checkcast baritone/api/pathing/goals/GoalXZ
      // 0dd0: astore 8
      // 0dd2: new baritone/api/pathing/goals/GoalXZ
      // 0dd5: dup
      // 0dd6: aload 8
      // 0dd8: ldc2_w -4203164370455044494
      // 0ddb: lload 2
      // 0ddc: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de1: ldc2_w -4206128779510680080
      // 0de4: lload 2
      // 0de5: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dea: ldc2_w -4207580583014391136
      // 0ded: lload 2
      // 0dee: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df3: ldc2_w -4204749696125909234
      // 0df6: lload 2
      // 0df7: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dfc: checkcast java/lang/Integer
      // 0dff: ldc2_w -4207277606560780561
      // 0e02: lload 2
      // 0e03: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e08: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 0e0b: astore 0
      // 0e0c: ldc2_w -4206128779510680080
      // 0e0f: lload 2
      // 0e10: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e15: ldc2_w -4206342236834566980
      // 0e18: lload 2
      // 0e19: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1e: ldc2_w -4204749696125909234
      // 0e21: lload 2
      // 0e22: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e27: checkcast java/lang/Boolean
      // 0e2a: ldc2_w -4202054694215953274
      // 0e2d: lload 2
      // 0e2e: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e33: ifeq 0e81
      // 0e36: aload 0
      // 0e37: checkcast baritone/api/pathing/goals/GoalXZ
      // 0e3a: astore 8
      // 0e3c: new baritone/api/pathing/goals/GoalBlock
      // 0e3f: dup
      // 0e40: aload 8
      // 0e42: ldc2_w -4203164370455044494
      // 0e45: lload 2
      // 0e46: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4b: ldc2_w -4206128779510680080
      // 0e4e: lload 2
      // 0e4f: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e54: ldc2_w -4207709531018534291
      // 0e57: lload 2
      // 0e58: invokedynamic e (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5d: ldc2_w -4204749696125909234
      // 0e60: lload 2
      // 0e61: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e66: checkcast java/lang/Integer
      // 0e69: ldc2_w -4207277606560780561
      // 0e6c: lload 2
      // 0e6d: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e72: aload 8
      // 0e74: ldc2_w -4204494330945509642
      // 0e77: lload 2
      // 0e78: invokedynamic é (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7d: invokespecial baritone/api/pathing/goals/GoalBlock.<init> (III)V
      // 0e80: astore 0
      // 0e81: ldc2_w -4203565575343906925
      // 0e84: lload 2
      // 0e85: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8a: ldc2_w -4207818319285159894
      // 0e8d: lload 2
      // 0e8e: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e93: ldc2_w -4204292709930954545
      // 0e96: lload 2
      // 0e97: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/pathing/calc/IPathingControlManager; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9c: ldc2_w -4202937428292752924
      // 0e9f: lload 2
      // 0ea0: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea5: dup
      // 0ea6: astore 8
      // 0ea8: ldc2_w -4201619193909534049
      // 0eab: lload 2
      // 0eac: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb1: iload 4
      // 0eb3: ifne 0f12
      // 0eb6: ifeq 0f6f
      // 0eb9: goto 0ec6
      // 0ebc: ldc2_w -4203951690713179983
      // 0ebf: lload 2
      // 0ec0: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec5: athrow
      // 0ec6: aload 8
      // 0ec8: ldc2_w -4202087230289219330
      // 0ecb: lload 2
      // 0ecc: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed1: checkcast baritone/api/process/IBaritoneProcess
      // 0ed4: ldc2_w -4207477870814033214
      // 0ed7: lload 2
      // 0ed8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0edd: ldc2_w -4202498919641892089
      // 0ee0: lload 2
      // 0ee1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee6: sipush 27162
      // 0ee9: ldc2_w 5997600377610053364
      // 0eec: lload 2
      // 0eed: lxor
      // 0eee: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef3: ldc2_w -4202257029932643986
      // 0ef6: lload 2
      // 0ef7: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0efc: ldc2_w -4208712280399813126
      // 0eff: lload 2
      // 0f00: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f05: goto 0f12
      // 0f08: ldc2_w -4203951690713179983
      // 0f0b: lload 2
      // 0f0c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f11: athrow
      // 0f12: iload 4
      // 0f14: ifne 0f6e
      // 0f17: ifeq 0f6f
      // 0f1a: goto 0f27
      // 0f1d: ldc2_w -4203951690713179983
      // 0f20: lload 2
      // 0f21: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f26: athrow
      // 0f27: ldc2_w -4203565575343906925
      // 0f2a: lload 2
      // 0f2b: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f30: ldc2_w -4207818319285159894
      // 0f33: lload 2
      // 0f34: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f39: ldc2_w -4206373545397832815
      // 0f3c: lload 2
      // 0f3d: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/command/manager/ICommandManager; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f42: sipush 386
      // 0f45: ldc2_w 1904547923760401775
      // 0f48: lload 2
      // 0f49: lxor
      // 0f4a: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4f: ldc2_w -4208595435310922651
      // 0f52: lload 2
      // 0f53: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f58: ldc2_w -4208994217803112031
      // 0f5b: lload 2
      // 0f5c: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f61: goto 0f6e
      // 0f64: ldc2_w -4203951690713179983
      // 0f67: lload 2
      // 0f68: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6d: athrow
      // 0f6e: pop
      // 0f6f: ldc2_w -4203565575343906925
      // 0f72: lload 2
      // 0f73: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f78: ldc2_w -4207818319285159894
      // 0f7b: lload 2
      // 0f7c: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f81: ldc2_w -4203364507228350191
      // 0f84: lload 2
      // 0f85: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8a: aload 0
      // 0f8b: ldc2_w -4207002423733490067
      // 0f8e: lload 2
      // 0f8f: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f94: aload 5
      // 0f96: bipush 2
      // 0f97: bipush 3
      // 0f98: ixor
      // 0f99: dup
      // 0f9a: dup
      // 0f9b: pop2
      // 0f9c: ldc2_w -4203682186940785795
      // 0f9f: lload 2
      // 0fa0: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa5: return
      // 0fa6: ldc2_w -4203565575343906925
      // 0fa9: lload 2
      // 0faa: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0faf: ldc2_w -4207818319285159894
      // 0fb2: lload 2
      // 0fb3: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb8: ldc2_w -4203364507228350191
      // 0fbb: lload 2
      // 0fbc: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc1: ldc2_w -4209089948104367877
      // 0fc4: lload 2
      // 0fc5: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fca: iload 4
      // 0fcc: ifne 10ab
      // 0fcf: ifne 10ac
      // 0fd2: goto 0fdf
      // 0fd5: ldc2_w -4203951690713179983
      // 0fd8: lload 2
      // 0fd9: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fde: athrow
      // 0fdf: bipush 3
      // 0fe0: bipush 3
      // 0fe1: ixor
      // 0fe2: aload 5
      // 0fe4: dup_x1
      // 0fe5: bipush 3
      // 0fe6: bipush 3
      // 0fe7: ixor
      // 0fe8: bipush 1
      // 0fe9: dup
      // 0fea: pop2
      // 0feb: ldc2_w -4204421608084723630
      // 0fee: lload 2
      // 0fef: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff4: ldc2_w -4206128779510680080
      // 0ff7: lload 2
      // 0ff8: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffd: bipush 3
      // 0ffe: bipush 3
      // 0fff: ixor
      // 1000: bipush 1
      // 1001: dup
      // 1002: pop2
      // 1003: ldc2_w -4206179902811560958
      // 1006: lload 2
      // 1007: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100c: ldc2_w -4206128779510680080
      // 100f: lload 2
      // 1010: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1015: bipush 3
      // 1016: bipush 1
      // 1017: dup
      // 1018: pop2
      // 1019: ldc2_w -4205686514430204494
      // 101c: lload 2
      // 101d: invokedynamic z (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1022: bipush 1
      // 1023: dup
      // 1024: pop2
      // 1025: ldc2_w -4203682186940785795
      // 1028: lload 2
      // 1029: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102e: ldc2_w -4203565575343906925
      // 1031: lload 2
      // 1032: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1037: ldc2_w -4207818319285159894
      // 103a: lload 2
      // 103b: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1040: ldc2_w -4205038259708087414
      // 1043: lload 2
      // 1044: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/behavior/IPathingBehavior; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1049: ldc2_w -4204147959474842948
      // 104c: lload 2
      // 104d: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1052: ldc2_w -4209354611101223579
      // 1055: lload 2
      // 1056: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105b: ldc2_w -4207144014812595846
      // 105e: lload 2
      // 105f: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1064: aload 5
      // 1066: ldc2_w -4208024987694087836
      // 1069: lload 2
      // 106a: invokedynamic e (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106f: ldc2_w -4202804925926539395
      // 1072: lload 2
      // 1073: invokedynamic é (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1078: ldc2_w -4209354611101223579
      // 107b: lload 2
      // 107c: invokedynamic å (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1081: ldc2_w -4207144014812595846
      // 1084: lload 2
      // 1085: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108a: aload 5
      // 108c: ldc2_w -4205151551579498780
      // 108f: lload 2
      // 1090: invokedynamic e (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1095: ldc2_w -4204954970470689412
      // 1098: lload 2
      // 1099: invokedynamic é (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109e: goto 10ab
      // 10a1: ldc2_w -4203951690713179983
      // 10a4: lload 2
      // 10a5: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10aa: athrow
      // 10ab: pop
      // 10ac: return
   }

   public static void Ȇ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_FA36A7.a J
      // 03: ldc2_w 33879015036794
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 8754727906700643077
      // 0b: lload 0
      // 0c: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 2
      // 12: ldc2_w 8738831922494916886
      // 15: lload 0
      // 16: invokedynamic å (JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 8738919329473960164
      // 1e: lload 0
      // 1f: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: iload 2
      // 25: ifeq 8e
      // 28: ifeq 8f
      // 2b: goto 38
      // 2e: ldc2_w 8741158433122935895
      // 31: lload 0
      // 32: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 8741392442307142517
      // 3b: lload 0
      // 3c: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 8754037758507402444
      // 44: lload 0
      // 45: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 8740610831990646263
      // 4d: lload 0
      // 4e: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aconst_null
      // 54: ldc2_w 8753868375726805643
      // 57: lload 0
      // 58: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w 8741392442307142517
      // 60: lload 0
      // 61: invokedynamic k (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w 8754037758507402444
      // 69: lload 0
      // 6a: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w 8737817285973806956
      // 72: lload 0
      // 73: invokedynamic é (Ljava/lang/Object;JJ)Lbaritone/api/behavior/IPathingBehavior; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldc2_w 8737432741697629786
      // 7b: lload 0
      // 7c: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: goto 8e
      // 84: ldc2_w 8741158433122935895
      // 87: lload 0
      // 88: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: pop
      // 8f: ldc2_w 8738552883022371422
      // 92: lload 0
      // 93: invokedynamic å (JJ)Lorg/rusherhack/client/impl/C_FA36A7; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: bipush 2
      // 99: bipush 5
      // 9a: iand
      // 9b: bipush 1
      // 9c: dup
      // 9d: pop2
      // 9e: ldc2_w 8737161052131857588
      // a1: lload 0
      // a2: invokedynamic z (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: iload 2
      // a8: ifne dc
      // ab: ldc2_w 8739755568905622581
      // ae: lload 0
      // af: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ifeq d2
      // b7: goto c4
      // ba: ldc2_w 8741158433122935895
      // bd: lload 0
      // be: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: athrow
      // c4: bipush 0
      // c5: goto d3
      // c8: ldc2_w 8741158433122935895
      // cb: lload 0
      // cc: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: athrow
      // d2: bipush 1
      // d3: ldc2_w 8738483943918518504
      // d6: lload 0
      // d7: invokedynamic k (ZJJ)V bsm=org/rusherhack/client/impl/C_FA36A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: return
   }

   public static void α(boolean var0) {
      ӛ = var0;
   }

   public static boolean Þ() {
      return ӛ;
   }

   public static boolean Ĉ() {
      boolean var0 = Þ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2384;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_FA36A7", var10);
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FA36A7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26228;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_FA36A7", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FA36A7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 18;
               case 2 -> 61;
               case 3 -> 54;
               case 4 -> 22;
               case 5 -> 57;
               case 6 -> 43;
               case 7 -> 11;
               case 8 -> 5;
               case 9 -> 13;
               case 10 -> 14;
               case 11 -> 1;
               case 12 -> 36;
               case 13 -> 12;
               case 14 -> 35;
               case 15 -> 25;
               case 16 -> 19;
               case 17 -> 32;
               case 18 -> 17;
               case 19 -> 16;
               case 20 -> 59;
               case 21 -> 9;
               case 22 -> 40;
               case 23 -> 49;
               case 24 -> 4;
               case 25 -> 2;
               case 26 -> 39;
               case 27 -> 46;
               case 28 -> 31;
               case 29 -> 24;
               case 30 -> 6;
               case 31 -> 37;
               case 32 -> 3;
               case 33 -> 44;
               case 34 -> 56;
               case 35 -> 10;
               case 36 -> 48;
               case 37 -> 15;
               case 38 -> 52;
               case 39 -> 30;
               case 40 -> 51;
               case 41 -> 23;
               case 42 -> 21;
               case 43 -> 20;
               case 44 -> 45;
               case 45 -> 63;
               case 46 -> 7;
               case 47 -> 55;
               case 48 -> 62;
               case 49 -> 50;
               case 50 -> 38;
               case 51 -> 29;
               case 52 -> 26;
               case 53 -> 53;
               case 54 -> 60;
               case 55 -> 42;
               case 56 -> 34;
               case 57 -> 27;
               case 58 -> 58;
               case 59 -> 0;
               case 60 -> 33;
               case 61 -> 28;
               case 62 -> 8;
               default -> 41;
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
      h[0] = "J\u001fKd\\nV\u0005I8FzF\u0006\u0002)Br@\u0003XdGvU\u0001\u0002Ȯ";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "$\u0016uc/w$\u0016b?#x>]b!#m9,2tt+";
      h[4] = "\u0003]\u0004\u0002\u001c\u0005\u0003]\u0013^\u0010\n\u0019\u0016\u0013@\u0010\u001f\u001egB\u001fHH\u000eT\u0011_\u00023_\f@";
      h[5] = "PGXuQ#PGO)],J\fO7]9M}\u001bo\n";
      h[6] = "D\"nw\t:Z*t8h?Z*wxF#";
      h[7] = "9\u0002.::,9\u00029f6##I9x66$8h d";
      h[8] = double.class;
      i[8] = "java/lang/Double";
      h[9] = "#^?O$G(Q.\u0000HD&S,Od";
      h[10] = "M\u001cTYn~F\u0013E\u0016\u000fpM\u0018AL";
      h[11] = "SqMlA\tOkO0[\u001d_h\u0004!_\u0015Ym^lZ\u0011Lo\u0004Ĳ";
      h[12] = "J~ng\u0000'Vdl;\u001a3Fg'*\u001d @\"z,\u0006&Lbng<'Hnl;!7Qx`'\u0015";
      h[13] = "<x\u0002C~9<x\u0015\u001fr6&3\u0015\u0001r#!BG[$e";
      h[14] = "'I\u001f\r[\u000e'I\bQW\u0001=\u0002\bOW\u0014:sZ\u0011\u000fP";
      h[15] = "\b\u001fg\\c,\b\u001fp\u0000o#\u0012Tp\u001eo6\u0015%!A6";
      h[16] = "u,ajY\u001ek${%\u0011\u001eq.cb\u0018\u00051\u001den\u0013\u0002|,cn";
      h[17] = "89\u0000**'89\u0017v&(\"r\u0017h&=%\u0003G=qx";
      h[18] = "%\u007fRU\u00141%\u007fE\t\u0018>?4E\u0017\u0018+8E\u0014CM`oyJ\u001a\n+\u0014(\u001eO@";
      h[19] = "\tZ\u001fy\u0000\"\u0015@\u001d%\u001a6\u0005CV4\u001e>\u0003F\fy\u0013'\u000f\u0006\r>\\ \u000fF\u001c8\u0005y\u0005G\u0016#\u0017/\u0012\u0006;8\u001c#\u0003P\f\u0016\u0011#\u000fG\u0016";
      h[20] = "wwDN\u0013\u0002|xU\u0001n\u001ao\u007f\\H";
      h[21] = "\\y0^%Y@c2\u0002?MP`y\u00138^V%$\u0015#XZe0^\u0015C\\g2\u00119\u007fV\u007f#\u00199K";
      h[22] = "\u001dcV!>P\u0016lGn]]\u0003j";
      h[23] = int.class;
      i[23] = "java/lang/Integer";
      h[24] = "f\u00168\u001f\n/j\u0012d\u0017\u000e)*\u0007+\u0002\u0016)j\u0010d\u0015\u001f,gY\u0003&\u001f4l\u001e$\u0011=/j\u00038\u0019\u0012\re\u0019+\u0011\u001b2";
      h[25] = float.class;
      i[25] = "java/lang/Float";
      h[26] = "\u000ezu4!y\u0002~)<%\u007fBkf)=\u007f\u0002|)::w\u0000h)\u001a:w\u0000C]";
      h[27] = "6b\u00050\u0000'*x\u0007l\u001a3:{L}\u001e;<~\u00160\u0013\"0>\u0017j\u001b>*>\r|\u00187:d\u00110\">8i\u0007l;<)e\u0016";
      h[28] = "C#\f\f-[C#\u001bP!TYh\u001bN!A^\u0019K\u001bu\u000b\t%\u0014C3ArtL\u0010";
      h[29] = "@+ LS\u001b\\1\"\u0010I\u000fL2i\u0001M\u0007J73LH\u0003_5iƴ";
      h[30] = "\u000f\u0007\u001dL@G\u0003\u0003ADDAC/-DFA\u0019\t\u0001@";
      h[31] = "\\n\u0011t]<PjM|Y:\u0010\u007f\u0011rJ6M|MTj&M{\fpn<_c3oF0[|\u0010";
      h[32] = "0x\u007f\u000e\u0005\"<|#\u0006\u0001$|[l\u0015\u00189=wh&!\u0004";
      h[33] = "W(&e7.[,zm3(\u001b\u0000\u0016m1(A&:i\u00133Z?=h&3";
      h[34] = "d@^T>\u0005xZ\\\b$\u0011hY\u0017\u0019#\u0002n\u001cJ\u001f8\u0004b\\^T\t\u001e~_j\u001f8\u0004b\\^";
      h[35] = "/*\u001d(]y/*\ntQv5a\njQc2\u0010Z?\u0005)e,\u0005gCc\u001e|P0\u0000";
      h[36] = "\u0015]h%Qr\u0015]\u007fy]}\u000f\u0016\u007fg]h\bg->\r";
      h[37] = "x3y\u0002wjt7%\nsl40n\u0003bss=yEJU{&c\u0002mbX7c\nulu ";
      h[38] = "T\u00120%z\u0019H\b2y`\rX\u000byhd\u0005^\u000e#%i\u001cRN1ni\u0018N\u00122%e\u0003_\u0015;n&8T\u00070gm\rY\f2Fg\bN\f2";
      h[39] = "D=@!.)X'B}4=H$\tl05N!S!=,BaR{50Xawc=%N=r{50X";
      h[40] = "m\u0013\tH?Cq\t\u000b\u0014%Wa\n@\u0005\"DgO\u001d\u00039Bk\u000f\tH\u001eSv\u0015\u0007\b*";
      h[41] = "C.>u\u0010~H!/:z}\\-$q";
      h[42] = "[Q\u0005fw\\[Q\u0012:{SA\u001a\u0012${FFkG{.";
      h[43] = "B]\u001ehO\u000bB]\t4C\u0004X\u0016\t*C\u0011_gXs\u001bT";
      h[44] = "\u0011>";
      h[45] = "P}#\u000e\u0006g\\y\u007f\u0006\u0002a\u001c\u007f>\n\u001fi\\x\u007f\n\u0013fS{4\u0015\\Aqs<\n\u0013fVQ0\t\u0013oWn";
      h[46] = "wz*I4Fwz=\u00158Im1=\u000b8\\j@mVi";
      h[47] = "\u0002 \"\bEy\u000e$~\u0000A\u007fN11\u0015Y\u007f\u000e&~\u0006^w\f2~&^w\f";
      h[48] = "tq6]E\u0019xujUA\u001f8`6[R\u0013ecj}s\u0017dy0[_\u0013Fb+WT\u0005e";
      h[49] = "Y>e\b?9R1tGX;G:t\fc";
      h[50] = "\u0005)}~P\u0006\u00193\u007f\"J\u0012\t043N\u001a\u000f5n~Ѥ";
      h[51] = "p\u0013yV*Yl\t{\n0M|\n0\u001b7^zOk\f1@lOS\u0019,DJ\u0015w\u0014+";
      h[52] = ";e\u0011\u001b\u0013O0j\u0000T~K0v4\u001fLV4j\u0004\u001f";
      h[53] = "nK!\u000f)\u001erQ#S3\nbRhB7\u0002dW2\u000f:\u001bh\u00173U2\u0007r\u0017\u0005I:\u001fTM/M(";
      h[54] = "9\r6\u0010.=%\u00174L4)5\u0014\u007f]0!3\u0011%\u0010=8?Q\u0016R3*7\u0013\"";
      h[55] = "\u0001^\u00117\u007fT\u001dD\u0013ke@\rGXzbS\u000b\u0002\u0003mdM\u001d\u0002\"p`D\u001c";
      h[56] = "*y^\u0003\u0005&6c\\_\u001f2&`\u0017N\u001b: eM\u0003\u0016#,%\\[\u0012=1x\u0017]\u001b2<nK\u00032% eM}\u001b2<nKx\u00077$\u007f\\";
      h[57] = "8m3,MD3b\"c%D=m1";
      h[58] = "\u001c\u0000\"2-O\u0000\u001a n7[\u0010\u0019k\u007f3S\u0016\u001c12>J\u001a\\ j:T\u0007\u0001kl3[\n\u001772\u001aL\u0016\u001c1H-[\u0005\u0017)";
      h[59] = "X\u001fsMR\u0000\u0005Vu\u0012 \u0000\u000fSiJL2[\u00106\u001d\u001beY\u001fwDN\u0007_D{@ ";
      h[60] = "g\u001bDB\f)%\u0002\u0007\u001a<.1\u001cVBP\u001cf\\\u0006\u001f\fK%YF[M+ XF%";
      h[61] = "B-`r7\u001b\u0005ebwj#\u0003~u5aO{*u4q\u001e\nfn(f#\u0002.~0}C\u0007/~N";
      h[62] = "f(^y_9!tUb1b!\u0010E\u007fJn<4?k\bs$9_n\tsZ";
      h[63] = "Q@3? BTD6)BK\u0001\u0000m*.yUD6tB\u0013\u0017\u0006pp3_\f\u001agM\u007fU\u0016\u00010<3N\n\u0016\rp9T\u0011A|<\"H\u0006|0q|\\\u000e\u00105uyJl";
      h[64] = "}.G,sC(eF>\u0001B$xF*hN\u001dvF:l(:&R9pH?'RG";
      h[65] = "L\u0010\u00038_\"\u000bL\b#1w\u001d\fbl[ \u001a\u0016R3U(\u0014p";
      h[66] = "\u0004Cm\r<{[QtKBć;\u000bv]>+I\\:Sy";
      h[67] = "$a>P.\u00045tlWRե_s?[,\u0015?v>[R";
      h[68] = "\b_\u0000F\u00180WM\u0019\u0000f˻7\u001eS\u0017Zd\u000fY\u001b\u0015_9";
      h[69] = "wo\u001f|\u0010q/o\u001f>k%+w\u0003e\u0007\u0017\u007f;[=V@/7\r:\u0015*-w\rck}z5\u0011`\u0007x~0\u0007\u0002V|xy\u0001nSx}ock\u0004x*1\u001cx\u001a8$\u000b\t?Z/9t\u0003o\u0011 F6\u0018x\u0016}7z\u0003d\u0001@-6\u0006k\u0002|)y\u001csk";
      h[70] = "Fh\u0014-.\u0018\u0010v\b?\u0015LL}\u000e9B\u001b\u0017!Zo\u0015IUn\u0012n/\u001fKr\u0000";
      h[71] = "\u0004\u0004<U\fZ\u0018\u001bu\u0012v\u0012h\u0010a\u0004\u0012\\\u0013\u001at\u0013\u0017>\u0005\u0010`\f\u0014E\u000f\u0005w\tv";
      h[72] = "crr3\b+<`kuvǾ\\d m\u0007;2n}s\f";
      h[73] = "\u0015x3\u0011foJj*W\u0018Ο*naOi\u007fDd<Qb";
      h[74] = "!W\u0017\u0005H?'\f\u001b\u0001&0c\u001a\u0000\b]]%\rQ\u0006@mz\u0003Y\b&$#\u0017\u0017\u001dF!\"\u0017i";
      h[75] = "0\u0004,a=a:\u0011;d_f:-'z2`\u0016\u0000;h_w0\u0005$g$}%\u0012!\u0005";
      h[76] = "\"T(\n\u0000a/I)W>j&V\u0011\u0000^yu\u001c.VT`(-~\u000fD:}\u0012(\u0005]gL";
      h[77] = ">{2c\u0002\u00037o)w8^6p7CUP<m7X^p6m7c__Q7+xSUkpwsH;";
      h[78] = "|zxy5Bod8w\u000fXxi rcj,%p-3=()~gmQ--{q\u000fTz-,/pGdm\"\u0015";
      h[79] = "$\u0014O\u0011cBf\r\fISEr\u0013]\u0011?w$Q\u0001Km \u007f\u0013O\u00111O|UQ\u001dS\u0019f\u0001_\u0019o\u001d{^Mv";
      h[80] = "2*\\?W#*)@c>+>hj_Q$)-\u000b`\u0007.0p:";
      h[81] = "?-V\u000by\b&{D\u0015@\u00034=v\u000f:\u0002/!P\u0014)\u0007\u001c N\u0015<c$\u007fF\u00161\u0003!~Fh";
      h[82] = "\u0015\u001d\u0018\u0012&0\u0006MSDE2\u0017IL\u0015\u0012eM\u0018\u0018y&eFOK\u001555\r\u0019";
      h[83] = "y\u0013%G8D&\u0001<\u0001FƌF\u0005w\u00197T(\u000f*\u0007<";
      h[84] = "'\u0012\u0017_s\u00144\fWQI\u000e#\u0001OT%<\u007fL\u00103tWp\u000fM_qSu\u0019/Z&S\"GPI8\u0013,}";
      h[85] = ";2 \u0006[)8a8\u000e*\u000b\u0011\u0013\u001e-vS;2 \u0006[)8a8\u000e";
      h[86] = "G\tt.[V\u0018\u001bmh%Čx\b$a[H\u0018\r%a";
      h[87] = "\f0\u00020|\u000f\nvL9\f\u001e\u00021w|w\r\b(sfe\u001577[ja\n\u0014MY80\u001c\u0006w]lpIo";
      h[88] = "xW@a\u001e }SEw|\"$\u0006\u001a\u007f+u~VF\u0013A7?\u0016Cb\r,#\u0001";
      h[89] = "?\u00177y\u0012\u0001`\u0005.?lӽ\u0000V'(\u000e\u0001<R:w\u001cn";
      h[90] = "w9S\u0002||)*V^\u001ei\u007f?n@yxs/[@\u001ec`\u007f_Zo`-s\f:";
      h[91] = "ZAC\bNI\b[Up֠.\u0013\bB\u000eXN\u0016\tB";
      h[92] = " @\u0014\u0000\u007ff-]\u0015]A~)DK\tAd2KJ\u0007.gtUFe.d4\u0000\u001cZxn-]-";
      h[93] = "W\u0004KE5Z\b\u0016R\u0003KŠh\u001b\u0012\u0013vI\u0012FD\u0011t";
      h[94] = "j'j 's6!{<Gol(q/\u001082x(sGfo:v#5:i+j";
      h[95] = "\b\u00076\fw\u0003Z\u001d tyd@\u0017}\u001fz\u0005BJ~\u001e\u0010\u001cXM,\u001eq\u001e\u0005N-t";
      h[96] = "lz. d\u0014j<`)\u0014\u0005b{Hxh\nna\u007fZs\fs}wuQ\u0003in\u007f|nj`wik.Ricr\u007f\u0014";
      h[97] = "j\u007fOV~Z5mV\u0010\u0000ЫU7T\u0006|\n'`\u0018\b;";
      h[98] = ">U{v-\n,B6 \u0012\f/M-$v*8F<8n\u0007'M)Ik^6U7)n_6+";
      h[99] = "\u0000\u00028^zC\u001eZ2@AE\u0001f:M.@\u0017V][xT\u0004K=^yTz";
      h[100] = "c2_&\u00107ke\u000f)~ctpr~\u0006qe\fQs\u001eo gH%\fq\u0019";
      h[101] = "r\u0003p\u001ae^-\u0011i\\\u001bÉM\u0002 Ue@-\u0007!U";
      h[102] = "\u0007;k|#1U!}\u0004ΊVNrjz56Ksj";
      h[103] = "\u000eLJ4M@\u0016OVh$H\u0002\u000e~TKG\u0015K\u001dk\u001dM\f\u0016,";
      h[104] = ":\u000b')\u0002\t9X?!s9\u001e<\u001c\u0004>s:\u000b')\u0002\t9X?!";
      h[105] = "ORvv.\u0010\u0010@o0PѥpE\u007f3iNO\u0013u*4";
      h[106] = "\u0012\u0006@C<\u0002P\u001f\u0003\u001b\f\u0005D\u0001RC`7\u0017D\b\u0014\f\u0019\u0010\rLUl\u001c\u0011\r2";
      h[107] = "\u0000\u001eQ%+c\u0011\u000b\u0003\"Wl\u0016\t773~\u0016uV4oi\u001dE\t:gg{";
      h[108] = "\t6+Sb-[,=+ΡJY:(Lg%Z|6@";
      h[109] = "H|A@>(\u0017nX\u0006@цw}\u0011\u000f>6\u0017x\u0010\u000f@z\f~UB16\u0017bB\u007f";
      h[110] = "*H@Y/ShQ\u0003\u0001\u001fT|ORYsf*\r\u000e\u0003 1qO@Y}^r\t^U\u001f\bh]PQ#\fu\u0002B>";
      h[111] = "\u0006\u007f\r\\V\u0001\u00009CU&\u0010\b~k\u0004Z\u001f\u0004d\\'K\u001f\f|R\n\\\u007f\u001d|\u000eR\u0019\u0012\u000fkC\u0004&";
      h[112] = "c\u0011Z\u0015Mte\u0010\u001bC0g\u007f\u0010\u0001H]Uq\t\u0016A06c\u0017\u0016\u0011Azx\u000b\u0001,";
      h[113] = "/Q\u0015y\u001bE>DG~gǁTC\u0014r\u0019T4F\u0015rg\u001c-TOm[\u00180\u000b]\u0002";
      h[114] = "K1`8@\u001f\u0019+v@ЅxK1`8@\u001f\u0019+v";
      h[115] = "D}\u00130/\f\u0006dPh\u001f\u000b\u0012z\u00010s9@=Xg.nB:_%}\u0002G>Z3\u001f";
      h[116] = "h\u001a]\u001fq37\bDY\u000fɳW\rTZ6mh[^Ck";
      h[117] = "\u0014l\u001a\u0015vTFv\fmΨ3]%\u001b\u0013`SX$\u001bm(JJ~\u0004Q,W\u0015lk";
      h[118] = "{K\u0011\u001e+\u0004}ZL\\Z\u0000jZ@\u000662:\u001c\u001fQee{XI\u000e1\u0005v\u001a\u001a\nZ\\~HB\u000efXc\u0017Pa";
      h[119] = "s\u0007\u007f-Jj!\u001diUĭ\r:N~+\\m?O~U";
      h[120] = "\u0019-8\u0010B\u0004\u001409M|\u001d\u00162\u0001H\u0007\u001c\nip\u0004\u001c\u0000\u001dT<\u000e\u0006\u001bJ%p\u0015\u001a\fw";
      h[121] = "<,\u0010eqQ9(\u0015s\u0013XllNp\u007fj8(\u0014&\u0013\u0000=.\\u\u007f\u00059+J\u0017";
      h[122] = "\u007f\u0019\u0019\\nK>FC\u001a0$=HU:`X-E)\u0002}V!GF\u0001;H-%\u0010\u001boF)\u0019\u0014\u00060TF";
      h[123] = "C9q4\u0010\"F=t\"r \u001fh+*%wE8uFO5\u0004xr7\u0003.\u0018o";
      h[124] = "\u0017]{[\u0002\u0004\u0012Y~M`\rG\u001d%N\f?\u0013Y\u007f\u0010`UQ\u001b8\u0014\u0011\u0019J\u0007/)]T\u0014\u0013'EXP\u0011\u0005E";
      h[125] = "'S+;8\u0018xA2}FƦ\u0018Eye7\bvO${<";
      h[126] = "\r*\u0017\u0002?_R8\u000eDAӲ2m\u0006T~N]2\u0014M8";
      h[127] = "\u001b[&oxoDI?)\u0006ġ$Zv xqD_w ";
      h[128] = " *7ZB[$e-B+\u0002&k2TG0r(m\u0003\u0010gp',ZE\u0005v| ^+";
      h[129] = "\u0003\u001bQ)\u0015]\u000bL\u0001&{\t\u0014Yqv\u0001\u000b\u0012Y\\p\u001d\u000f\u001d~Ez\u0016\ny\u001eFe\u001cV\u001b\\_&Df\u0019YOp\u0019\t\u001a\u001fQ|{[\u0002_@*\n\u0017\u0019CW\u0017\u001b\u001a\u000bB_x\u0018\\\u0015N=w\u0007\u0014\u001eGRtA\n\u0012%@k\u0014\u0018\u0015ZFyA\u0000y";
      h[130] = "R`U&8tT&\u001b/He\\a p-oX{\u0007R!lXr\u0006mHtKx\u001b(ppIv\u0014\u0017";
      h[131] = "@L\u001dSU+EH\u0018E7\"\u0010\fCF[\u0010DH\u0019\u001a7z\u0006\n^\u001cF6\u001d\u0016I!\n<\u0007\r\u001ePF'\u001b\u001a#\u001cL=\u0000MRPW!\u0017p\u001e\u001d\t5\u001f\u001c\u001b\u0019\f#}";
      h[132] = "zE\\_q\u0015\u007fAYI\u0013\u001c*\u0005\u0002J\u007f.~A[\u001c\u0013D{G\u0010O\u007fA\u007fB\u0006-.Ey\u000b\u0000A+A|\u001db";
      h[133] = "l-tIBv3?m\u000f<ͬSeo\u0019@&!2#\u0017\u0007";
      h[134] = "\u000eIo@5(G\f*B=NY\u0016qN9\u0010^\u0016kJE.K\u0000qE*-\r\u001e}'";
      h[135] = " \u00190\"l7#J(*\u001d\n\r=M'w0%\u00027$$(-";
      h[136] = "Zb6@\u0002Q\u0005p/\u0006|Ɗe*-\u0010\u0000\u0001\u0017}a\u001eG";
      h[137] = "KH\u001ak\u001aPEGU'`RU\u001b\fz7\u0005\u000bLT\u0016[GF\u0011Xt\u0019^\u0005I";
      h[138] = "\u000fa\rXG\u001b\u0002|\f\u0005y\u0010\u000bc4\u0000\u0002\u0003\u001c%EL\u0019\u001f\u000b\u0018\tF\u0003\u0004\\iE]\u001f\u0013a";
      h[139] = "-L\u000fiP\u001e)\u0018O<9_%\t|cP@\u0001\u0013_\\PX(uLzT\u0015r\u000e\t~FKHLJj[KtHW5I$";
      h[140] = ",O\u001e<g\u0010!R\u001faY\u0019%M'd\"\b?\u000bV(9\u0014(6\u001a\"#\u000f\u007fGV9?\u0018B";
      h[141] = "\u00135X=*\u001f\u0005vL{\u0010\u0013\u00025X!y\u000e%'E(\u0010\u0012\u000e\"D'k\u0018\u001b5AE";
      h[142] = "2MKX6Em_R\u001eHő\r[\u0019\u00069UcQD\u00182";
      h[143] = "YC:/\r\u0005XO;r1ZN\u0002\u0018+UFE~)\"K\u0002\u0019A\u007f(R_(";
      h[144] = "_0A`\u001eG\u0000\"X&`ʉ`&\u0013>\u0011W\u000e,N \u001a";
      h[145] = "L7-qYU\u0013%47'Ѷs\u007f6![\u0005\u0001(z/\u001c";
      h[146] = "\\K\u0005\u001dB\\Z\u0010\t\u0019,P\u0006\u0016\u001f\u0018{\u0007\\@@t\u0017\u000e\u0019\u0012\u0015\u0016\u0011U\u0015\u0016";
      h[147] = "GHq\u0002d\u0004\u0018ZhD\u001aȑx\u0000jRfT\nW&\\!";
      h[148] = "\u007f_Mj\nSl\u001aCp{ɖ\u000e\u001d\u001e7\tMb\u0018\u001a2\u001f/3\u001c\u001c{\u0019C6\u0018\u0019m{Hl_Ai\t\u0014jN]\t\u0018\u0016>KAe\u000bFu\u001d\"`GA6^Hb\u0007Ao \u00189\u0001O|EEp\u0007\u0010\u000e";
      h[149] = "\u001c\u001dkvh6N\u0007}\u000eȐQL\u0011him>OWve";
      h[150] = "\u001f2~> \u001b\u001c\u007frm@\u0005\u0017<\u001a-!\u000f\u0013:3\u001d)\u0010\u001b<%1-j\u0019=|f0\u0014\u001f{2o@";
      h[151] = "]5\u0018v;~^f\u0000~JiG\"\ft1\u0004\u00015]z,4^;UtJ}\u0007/\u001ba*x\u0006/e";
      h[152] = ".\u001cj\u0003$,|\u0006|{\u0095KgUk\u00052+bTk{";
      h[153] = "\f\u0004`8\b\"\u0001\u0019ae6<\u0005'01W)\u0004\u0006Y`M:\u001f@(,V&\b}d&L=_\f(=P*b";
      h[154] = "?g \u0019\u0016\u007f`/5G\u0005\u0012}0.y\bnm=RA\u0015`a?=BS~m]kX\u0007piaoEXb\u0006";
      h[155] = "{au4b\u001d$slr\u001cϯD)nd`M6~\"j'";
      h[156] = "\u0006\u007fTN|0Df\u0017\u0016L7PxFN \u0005\u0006:\u001a\u0014qR]xTN.=^>JBL";
      h[157] = "E\u0004' L/J\na%wr7\u0019v\"\u0013<L\u0013c5\u0016^Z\u0019w*\u0015%P\f`/w";
      h[158] = "vd\b9Fyng\u0014e/pm=\u000b\u0015Ndz1\u00128Hx\u0017gRg]|{bVbK\u001ew&\u001c>Mqt`\u00022/#l \u0013d^ow<\u0004YN q:\u0007>V#mfn";
      h[159] = "${\u001b\u00199\u0016fbXA\t\u001a~m\r\u0012^O.<U~u\u0019.\u007f\u0018\u001fs\bs=";
      h[160] = ")_ZH\"\\vMC\u000e\\Ѡ\u0016\u0017A\u0018 \fd@\r\u0016g";
      h[161] = "\nF\u0006\u001a\fOH_EB<H\\A\u0014\u001aPz\n\u0003H@\u0000-QA\u0006\u001a^BR\u0007\u0018\u0016<";
      h[162] = "}+IZ!2n5\tT\u001b(y8\u0011Qw\u001a-|I\u0007\u001bpo>\f\u000bj<t\"\u001b6&6n9LGj-r.q\u000b`7iy\u0000G{+~D\u0018Y#!.;\u000bGc/\u0014";
      h[163] = "\u0003x\u0016sac\tm\u0001v\u0003s\ts\u0006~b~\u0015\u0015C/l(\u0010t\u000b'c}^\u0015\u0003.sf\u001fu\u0006/s\u0018";
      h[164] = "\u001f2\u0017$P\u0019\u001bfWq9B\u0001B@5X]\u0017\u000bRpI]\u000bkWqI#";
      h[165] = "s0RD\u0011~,\"K\u0002oԖL&\u0000\u001a\u001en\",]\u0004\u0015";
      h[166] = "Y\u0000-^/D\u001fA|@=!\u0018C F:!\rT-D$Z\u0007A:AF\u0018\u0019W#Oz\u001c\u0004\b1 ";
      h[167] = "\u0016%q\u0016$Y\u0012'\u007f\u0019\u001b\f\u00182\u007f\u001bg\fh2y\n\u007f\u0003\u00138l\u001dza\u0011fd\u0018j\u0001\u0014gdf";
      h[168] = "-D\u0004@\u00046x\u001aOZ\u0010Qq\u0016tGV#i\u0007\u0018IYl%";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(741977255246277L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(741977255246277L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = f(741977255246277L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 'z' && var8 != 229 && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FA36A7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
