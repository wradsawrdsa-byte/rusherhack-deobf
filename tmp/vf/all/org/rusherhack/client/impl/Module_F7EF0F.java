package org.rusherhack.client.impl;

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
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_1676;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_C02A9B;
import org.rusherhack.client.impl.events.game.C_F85F1A;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class Module_F7EF0F extends ToggleableModule {
   private final BooleanSetting ʗ;
   private boolean ժ;
   private final BooleanSetting Ɯ;
   private final BooleanSetting ȯ;
   private final BooleanSetting ϐ;
   private final BooleanSetting ч;
   private final BooleanSetting Ը;
   private final BooleanSetting ʄ;
   private final BooleanSetting ν;
   private final Queue<Pair<class_1657, class_1676>> Ԛ;
   private final BooleanSetting ɓ;
   private final BooleanSetting a;
   private final BooleanSetting Њ;
   private final BooleanSetting ϗ;
   private final Set<class_1657> ғ;
   private static final long b = C_D10D50.a(-2482291473567583821L, 4539563202917271714L, MethodHandles.lookup().lookupClass()).a(124620112147811L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[186];
   private static final String[] l = new String[186];

   @Subscribe
   private void ĸ(EventEntity$Add param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F7EF0F.b J
      // 003: ldc2_w 114708349674563
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 681276519269674646
      // 00b: lload 2
      // 00c: invokedynamic b (JJ)[I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 683606064770142769
      // 01b: lload 2
      // 01c: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 668319099112309291
      // 024: lload 2
      // 025: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 682049282127403788
      // 030: lload 2
      // 031: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 4
      // 038: ifnonnull 21e
      // 03b: ifeq 1fe
      // 03e: goto 04b
      // 041: ldc2_w 669808240824667786
      // 044: lload 2
      // 045: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: ldc2_w 670923822069977846
      // 04e: lload 2
      // 04f: invokedynamic $ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w 669026380833529269
      // 057: lload 2
      // 058: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: instanceof net/minecraft/class_418
      // 060: aload 4
      // 062: ifnonnull 21e
      // 065: goto 072
      // 068: ldc2_w 669808240824667786
      // 06b: lload 2
      // 06c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: ifne 1fe
      // 075: goto 082
      // 078: ldc2_w 669808240824667786
      // 07b: lload 2
      // 07c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 1
      // 083: ldc2_w 669516488848741932
      // 086: lload 2
      // 087: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: dup
      // 08d: astore 0
      // 08e: instanceof net/minecraft/class_1657
      // 091: aload 4
      // 093: ifnonnull 21e
      // 096: ifeq 1fe
      // 099: goto 0a6
      // 09c: ldc2_w 669808240824667786
      // 09f: lload 2
      // 0a0: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: checkcast net/minecraft/class_1657
      // 0aa: dup
      // 0ab: astore 5
      // 0ad: instanceof net/minecraft/class_746
      // 0b0: aload 4
      // 0b2: ifnonnull 21e
      // 0b5: ifne 1fe
      // 0b8: goto 0c5
      // 0bb: ldc2_w 669808240824667786
      // 0be: lload 2
      // 0bf: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 5
      // 0c7: instanceof org/rusherhack/client/impl/C_BA455E
      // 0ca: aload 4
      // 0cc: ifnonnull 21e
      // 0cf: goto 0dc
      // 0d2: ldc2_w 669808240824667786
      // 0d5: lload 2
      // 0d6: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: ifne 1fe
      // 0df: goto 0ec
      // 0e2: ldc2_w 669808240824667786
      // 0e5: lload 2
      // 0e6: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 6
      // 0ee: ldc2_w 667359601623045292
      // 0f1: lload 2
      // 0f2: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w 668319099112309291
      // 0fa: lload 2
      // 0fb: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: checkcast java/lang/Boolean
      // 103: ldc2_w 682049282127403788
      // 106: lload 2
      // 107: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 4
      // 10e: ifnonnull 1a3
      // 111: goto 11e
      // 114: ldc2_w 669808240824667786
      // 117: lload 2
      // 118: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: ifeq 164
      // 121: goto 12e
      // 124: ldc2_w 669808240824667786
      // 127: lload 2
      // 128: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ldc2_w 683903578214875693
      // 131: lload 2
      // 132: invokedynamic b (JJ)Lorg/rusherhack/client/api/system/IRelationManager; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 5
      // 139: ldc2_w 667536162250478342
      // 13c: lload 2
      // 13d: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 4
      // 144: ifnonnull 21e
      // 147: goto 154
      // 14a: ldc2_w 669808240824667786
      // 14d: lload 2
      // 14e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: ifne 1fe
      // 157: goto 164
      // 15a: ldc2_w 669808240824667786
      // 15d: lload 2
      // 15e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: aload 6
      // 166: aload 4
      // 168: ifnonnull 1a8
      // 16b: goto 178
      // 16e: ldc2_w 669808240824667786
      // 171: lload 2
      // 172: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: ldc2_w 666716097615976361
      // 17b: lload 2
      // 17c: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w 668319099112309291
      // 184: lload 2
      // 185: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: checkcast java/lang/Boolean
      // 18d: ldc2_w 682049282127403788
      // 190: lload 2
      // 191: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 1a3
      // 199: ldc2_w 669808240824667786
      // 19c: lload 2
      // 19d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: ifeq 1b7
      // 1a6: aload 6
      // 1a8: bipush 3
      // 1a9: bipush 5
      // 1aa: iand
      // 1ab: dup
      // 1ac: dup
      // 1ad: pop2
      // 1ae: ldc2_w 668612076314602191
      // 1b1: lload 2
      // 1b2: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 5
      // 1b9: ldc2_w 683720416577674812
      // 1bc: lload 2
      // 1bd: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w 669372371574588210
      // 1c5: lload 2
      // 1c6: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: sipush 2035
      // 1ce: ldc2_w 6884312389000951000
      // 1d1: lload 2
      // 1d2: lxor
      // 1d3: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1dd: astore 0
      // 1de: aload 6
      // 1e0: ldc2_w 666582135721449992
      // 1e3: lload 2
      // 1e4: invokedynamic $ (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: aload 0
      // 1ea: aload 5
      // 1ec: ldc2_w 681500167958292425
      // 1ef: lload 2
      // 1f0: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ldc2_w 670825325517773916
      // 1f8: lload 2
      // 1f9: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 6
      // 200: ldc2_w 683035274266502695
      // 203: lload 2
      // 204: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ldc2_w 668319099112309291
      // 20c: lload 2
      // 20d: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: checkcast java/lang/Boolean
      // 215: ldc2_w 682049282127403788
      // 218: lload 2
      // 219: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ifeq 31a
      // 221: aload 1
      // 222: ldc2_w 669516488848741932
      // 225: lload 2
      // 226: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: dup
      // 22c: astore 0
      // 22d: aload 4
      // 22f: ifnonnull 253
      // 232: instanceof net/minecraft/class_1684
      // 235: ifeq 31a
      // 238: goto 245
      // 23b: ldc2_w 669808240824667786
      // 23e: lload 2
      // 23f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: aload 0
      // 246: goto 253
      // 249: ldc2_w 669808240824667786
      // 24c: lload 2
      // 24d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: checkcast net/minecraft/class_1684
      // 256: dup
      // 257: astore 5
      // 259: ldc2_w 682501876214258874
      // 25c: lload 2
      // 25d: invokedynamic b (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: dup
      // 263: astore 0
      // 264: aload 4
      // 266: ifnonnull 27a
      // 269: ifnull 31a
      // 26c: goto 279
      // 26f: ldc2_w 669808240824667786
      // 272: lload 2
      // 273: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: aload 0
      // 27a: ldc2_w 670923822069977846
      // 27d: lload 2
      // 27e: invokedynamic $ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: ldc2_w 669631679172472298
      // 286: lload 2
      // 287: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: ldc2_w 669883444792405861
      // 28f: lload 2
      // 290: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: aload 4
      // 297: ifnonnull 2d9
      // 29a: ifne 31a
      // 29d: goto 2aa
      // 2a0: ldc2_w 669808240824667786
      // 2a3: lload 2
      // 2a4: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: athrow
      // 2aa: aload 0
      // 2ab: ldc2_w 681222913555035516
      // 2ae: lload 2
      // 2af: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: aload 5
      // 2b6: ldc2_w 666638245742570748
      // 2b9: lload 2
      // 2ba: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ldc2_w 680521756852476906
      // 2c2: lload 2
      // 2c3: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: ldc2_w 2.0
      // 2cb: dcmpg
      // 2cc: goto 2d9
      // 2cf: ldc2_w 669808240824667786
      // 2d2: lload 2
      // 2d3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: athrow
      // 2d9: aload 4
      // 2db: ifnonnull 319
      // 2de: ifge 31a
      // 2e1: goto 2ee
      // 2e4: ldc2_w 669808240824667786
      // 2e7: lload 2
      // 2e8: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: aload 6
      // 2f0: ldc2_w 669467253571222756
      // 2f3: lload 2
      // 2f4: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: new org/rusherhack/core/utils/Pair
      // 2fc: dup
      // 2fd: aload 0
      // 2fe: aload 5
      // 300: invokespecial org/rusherhack/core/utils/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 303: ldc2_w 683199101847268524
      // 306: lload 2
      // 307: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: goto 319
      // 30f: ldc2_w 669808240824667786
      // 312: lload 2
      // 313: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: athrow
      // 319: pop
      // 31a: return
   }

   @Subscribe
   private void Ƣ(EventEntity$Remove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F7EF0F.b J
      // 003: ldc2_w 27668734964099
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2068295840301267798
      // 00b: lload 2
      // 00c: invokedynamic b (JJ)[I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 2070768942264895473
      // 01b: lload 2
      // 01c: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 2055376286494480363
      // 024: lload 2
      // 025: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 2069211944483720908
      // 030: lload 2
      // 031: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 4
      // 038: ifnonnull 06d
      // 03b: ifeq 191
      // 03e: goto 04b
      // 041: ldc2_w 2056969043680353098
      // 044: lload 2
      // 045: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: ldc2_w 2058119538719131446
      // 04e: lload 2
      // 04f: invokedynamic $ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w 2056080745507817589
      // 057: lload 2
      // 058: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: instanceof net/minecraft/class_418
      // 060: goto 06d
      // 063: ldc2_w 2056969043680353098
      // 066: lload 2
      // 067: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: ifne 191
      // 070: aload 0
      // 071: ldc2_w 2056712137189458924
      // 074: lload 2
      // 075: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: dup
      // 07b: astore 5
      // 07d: aload 4
      // 07f: ifnonnull 0a4
      // 082: instanceof net/minecraft/class_1657
      // 085: ifeq 191
      // 088: goto 095
      // 08b: ldc2_w 2056969043680353098
      // 08e: lload 2
      // 08f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 5
      // 097: goto 0a4
      // 09a: ldc2_w 2056969043680353098
      // 09d: lload 2
      // 09e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: checkcast net/minecraft/class_1657
      // 0a7: dup
      // 0a8: astore 0
      // 0a9: instanceof net/minecraft/class_746
      // 0ac: aload 4
      // 0ae: ifnonnull 0d2
      // 0b1: ifne 191
      // 0b4: goto 0c1
      // 0b7: ldc2_w 2056969043680353098
      // 0ba: lload 2
      // 0bb: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: instanceof org/rusherhack/client/impl/C_BA455E
      // 0c5: goto 0d2
      // 0c8: ldc2_w 2056969043680353098
      // 0cb: lload 2
      // 0cc: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 4
      // 0d4: ifnonnull 113
      // 0d7: ifne 191
      // 0da: goto 0e7
      // 0dd: ldc2_w 2056969043680353098
      // 0e0: lload 2
      // 0e1: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 1
      // 0e8: ldc2_w 2054346750268866924
      // 0eb: lload 2
      // 0ec: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w 2055376286494480363
      // 0f4: lload 2
      // 0f5: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: checkcast java/lang/Boolean
      // 0fd: ldc2_w 2069211944483720908
      // 100: lload 2
      // 101: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: goto 113
      // 109: ldc2_w 2056969043680353098
      // 10c: lload 2
      // 10d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 4
      // 115: ifnonnull 148
      // 118: ifeq 14b
      // 11b: goto 128
      // 11e: ldc2_w 2056969043680353098
      // 121: lload 2
      // 122: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: ldc2_w 2071031133909080045
      // 12b: lload 2
      // 12c: invokedynamic b (JJ)Lorg/rusherhack/client/api/system/IRelationManager; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 0
      // 132: ldc2_w 2054734224092284614
      // 135: lload 2
      // 136: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 148
      // 13e: ldc2_w 2056969043680353098
      // 141: lload 2
      // 142: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: ifne 191
      // 14b: aload 0
      // 14c: ldc2_w 2070918473247771644
      // 14f: lload 2
      // 150: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w 2056570364260718322
      // 158: lload 2
      // 159: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: sipush 6151
      // 161: ldc2_w 7947210197256666858
      // 164: lload 2
      // 165: lxor
      // 166: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 170: astore 5
      // 172: aload 1
      // 173: ldc2_w 2056165035139753326
      // 176: lload 2
      // 177: invokedynamic $ (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: aload 5
      // 17e: aload 0
      // 17f: ldc2_w 2068662629357122057
      // 182: lload 2
      // 183: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w 2057917902956497308
      // 18b: lload 2
      // 18c: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: return
   }

   @Subscribe
   private void շ(C_F85F1A param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F7EF0F.b J
      // 003: ldc2_w 120839430360703
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2542392864195675306
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 2553565489198524172
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_F7EF0F.ч Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 2556458106918791191
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 2543167654282047792
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 07e
      // 03b: ifeq 0e3
      // 03e: goto 04e
      // 041: ldc2_w 2555694654247330998
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 5
      // 050: ldc2_w 2555158889824248974
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_F7EF0F.ʗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 059: ldc2_w 2556458106918791191
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 062: checkcast java/lang/Boolean
      // 065: ldc2_w 2543167654282047792
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06e: goto 07e
      // 071: ldc2_w 2555694654247330998
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/Throwable
      // 07a: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07d: athrow
      // 07e: aload 4
      // 080: ifnonnull 0e0
      // 083: ifeq 0e3
      // 086: goto 096
      // 089: ldc2_w 2555694654247330998
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/Throwable
      // 092: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 095: athrow
      // 096: aload 1
      // 097: aload 4
      // 099: ifnonnull 0e5
      // 09c: goto 0ac
      // 09f: ldc2_w 2555694654247330998
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast java/lang/Throwable
      // 0a8: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ab: athrow
      // 0ac: ldc2_w 2556630223861109460
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual org/rusherhack/client/impl/events/game/C_F85F1A.ϩ ()Lnet/minecraft/class_1309;
      // 0b5: ldc2_w 2554557065589242058
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0be: ldc2_w 2555519844943480790
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c7: ldc2_w 2557640663948188626
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 0d0: goto 0e0
      // 0d3: ldc2_w 2555694654247330998
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast java/lang/Throwable
      // 0dc: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0df: athrow
      // 0e0: ifeq 0e4
      // 0e3: return
      // 0e4: aload 1
      // 0e5: ldc2_w 2543589255525933185
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/client/impl/events/game/C_F85F1A.L ()Lnet/minecraft/class_1799;
      // 0ee: dup
      // 0ef: astore 0
      // 0f0: ldc2_w 2543785727055854407
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getstatic net/minecraft/class_9334.field_49651 Lnet/minecraft/class_9331;
      // 0f9: aload 4
      // 0fb: ifnonnull 137
      // 0fe: ldc2_w 2542749171501326837
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_9331
      // 107: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 10c: ifne 12d
      // 10f: goto 11f
      // 112: ldc2_w 2555694654247330998
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast java/lang/Throwable
      // 11b: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11e: athrow
      // 11f: return
      // 120: ldc2_w 2555694654247330998
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: checkcast java/lang/Throwable
      // 129: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12c: athrow
      // 12d: aload 0
      // 12e: ldc2_w 2543785727055854407
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: getstatic net/minecraft/class_9334.field_49651 Lnet/minecraft/class_9331;
      // 137: ldc2_w 2557397936368684329
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast net/minecraft/class_9331
      // 140: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 145: checkcast net/minecraft/class_1844
      // 148: ldc2_w 2541280509122789846
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual net/minecraft/class_1844.method_57397 ()Ljava/lang/Iterable;
      // 151: ldc2_w 2540702085185599100
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 15c: astore 0
      // 15d: aload 0
      // 15e: ldc2_w 2541111615482752169
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 169: ifeq 1e0
      // 16c: aload 0
      // 16d: ldc2_w 2541591764403560604
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 178: checkcast net/minecraft/class_1293
      // 17b: ldc2_w 2540038983802931756
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: invokevirtual net/minecraft/class_1293.method_5579 ()Lnet/minecraft/class_6880;
      // 184: ldc2_w 2555089058458713508
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: getstatic net/minecraft/class_1294.field_5910 Lnet/minecraft/class_6880;
      // 18d: if_acmpne 15d
      // 190: aload 5
      // 192: aload 4
      // 194: ifnonnull 178
      // 197: ldc2_w 2556964177318080564
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 1a0: aload 1
      // 1a1: ldc2_w 2556630223861109460
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: invokevirtual org/rusherhack/client/impl/events/game/C_F85F1A.ϩ ()Lnet/minecraft/class_1309;
      // 1aa: ldc2_w 2557589684610220288
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: invokevirtual net/minecraft/class_1297.method_5476 ()Lnet/minecraft/class_2561;
      // 1b3: ldc2_w 2555250817868704014
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1be: sipush 11475
      // 1c1: ldc2_w 3825796017459459556
      // 1c4: lload 2
      // 1c5: lxor
      // 1c6: pop2
      // 1c7: pop
      // 1c8: ldc_w " just drank a strength potion!"
      // 1cb: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1d0: ldc2_w 2556022125051746457
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast java/lang/String
      // 1d9: checkcast org/rusherhack/core/notification/NotificationType
      // 1dc: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 1df: return
      // 1e0: return
   }

   public Module_F7EF0F() {
      long var1 = b ^ 65175759805973L;
      int var10002 = 3 ^ 3;
      int var10017 = 15261;
      long var10018 = 3961885496790807291L ^ var1;
      short var105 = 15634;
      long var10019 = 6880015165740414060L ^ var1;
      var10019 = -5537279352148659049L;
      super("PvpInfo", "Sends you messages with info relating to pvp", ModuleCategory.COMBAT);
      short var114 = 23886;
      long var10020 = 7521415336961250363L ^ var1;
      var10020 = -5539426054630944724L;
      String var115 = "Potions";
      int var122 = 4 ^ 5;
      int var10022 = 4 ^ 5;
      long var10021 = -5535922242173362423L;
      this.ч = new BooleanSetting(var115, Boolean.valueOf((boolean)var122));
      short var106 = 857;
      var10019 = 3907506124323244545L ^ var1;
      var10019 = -5535048933451225879L;
      String var107 = "StrengthDetect";
      int var118 = 5 >> 2;
      int var125 = 5 >> 2;
      var10020 = -5535922242173362423L;
      this.ʗ = new BooleanSetting(var107, Boolean.valueOf((boolean)var118));
      var10017 = (short)19702;
      var10018 = 6696525536860898712L ^ var1;
      var10018 = -5539426054630944724L;
      String var99 = "SelfRunOut";
      int var110 = 3 >> 2;
      boolean var124 = true;
      var10019 = -5535922242173362423L;
      this.Ը = new BooleanSetting(var99, Boolean.valueOf((boolean)var110));
      int var10016 = 6067;
      long var100 = 2022924355154534125L ^ var1;
      long var101 = -5535048933451225879L;
      String var92 = "Strength";
      var10017 = 3 & 5;
      int var120 = 3 & 5;
      var10018 = -5535922242173362423L;
      this.ʄ = new BooleanSetting(var92, Boolean.valueOf((boolean)var10017));
      int var10015 = 3681;
      long var93 = 1164306282905585435L ^ var1;
      long var94 = -5539426054630944724L;
      String var86 = "Absorption";
      var10016 = 3 >> 1;
      int var112 = 3 >> 1;
      long var103 = -5535922242173362423L;
      this.ϐ = new BooleanSetting(var86, Boolean.valueOf((boolean)var10016));
      int var10014 = 21553;
      long var87 = 6218843398801464654L ^ var1;
      long var88 = -5535048933451225879L;
      String var80 = "Pearls";
      var10015 = 4 ^ 5;
      var10017 = 4 ^ 5;
      long var96 = -5535922242173362423L;
      this.Ɯ = new BooleanSetting(var80, Boolean.valueOf((boolean)var10015));
      int var10013 = 14308;
      long var81 = 2861365010795953805L ^ var1;
      long var82 = -5539426054630944724L;
      String var74 = "VisualRange";
      var10014 = 3 & 4;
      boolean var97 = true;
      long var90 = -5535922242173362423L;
      this.ȯ = new BooleanSetting(var74, Boolean.valueOf((boolean)var10014));
      int var10012 = 20489;
      long var75 = 8320104761851255139L ^ var1;
      long var76 = -5535048933451225879L;
      String var68 = "Sound";
      var10013 = 2 & 5;
      boolean var91 = true;
      long var84 = -5535922242173362423L;
      this.ɓ = new BooleanSetting(var68, Boolean.valueOf((boolean)var10013));
      int var10011 = 23291;
      long var69 = 691930734648824724L ^ var1;
      long var70 = -5539426054630944724L;
      String var62 = "IgnoreFriends";
      var10012 = 5 >> 3;
      boolean var85 = true;
      long var78 = -5535922242173362423L;
      this.ν = new BooleanSetting(var62, Boolean.valueOf((boolean)var10012));
      int var10010 = 17163;
      long var63 = 8764408116905380456L ^ var1;
      long var64 = -5535048933451225879L;
      String var57 = "TotemPops";
      var10011 = 3 >> 1;
      var10013 = 3 >> 1;
      long var72 = -5535922242173362423L;
      this.a = new BooleanSetting(var57, Boolean.valueOf((boolean)var10011));
      int var10009 = 20590;
      long var58 = 7526422373889382706L ^ var1;
      long var59 = -5539426054630944724L;
      String var53 = "SelfPops";
      var10010 = 3 >> 1;
      var10012 = 3 >> 1;
      long var66 = -5535922242173362423L;
      this.ϗ = new BooleanSetting(var53, Boolean.valueOf((boolean)var10010));
      short var10008 = 23624;
      long var54 = 1874378067201332529L ^ var1;
      long var55 = -5535048933451225879L;
      String var52 = "32k Detect";
      var10009 = 3 ^ 3;
      boolean var67 = true;
      long var61 = -5535922242173362423L;
      this.Њ = new BooleanSetting(var52, Boolean.valueOf((boolean)var10009));
      WeakHashMap var10005 = new WeakHashMap();
      long var10006 = -5539111529677303430L;
      this.ғ = Collections.newSetFromMap(var10005);
      this.Ԛ = new ConcurrentLinkedQueue<>();
      boolean var10004 = true;
      long var10003 = -5543596677674757991L;
      this.ժ = (boolean)var10002;
      long var10001 = -5541045019855587482L;
      BooleanSetting var10000 = this.ч;
      boolean var12 = true;
      Setting[] var5 = new Setting[2];
      boolean var13 = true;
      int var14 = 3 >> 2;
      boolean var28 = true;
      long var29 = -5539451898392251164L;
      var5[var14] = this.ʗ;
      int var15 = 5 >> 2;
      int var30 = 5 >> 2;
      long var31 = -5538947106911034158L;
      var5[var15] = this.Ը;
      e<"Ï">(var10000, var5, -5537321571714508291L, var1);
      var10001 = -5538947106911034158L;
      var10000 = this.Ը;
      boolean var16 = true;
      Setting[] var7 = new Setting[2];
      boolean var17 = true;
      int var18 = 5 >> 3;
      boolean var32 = true;
      long var33 = -5541663606161120492L;
      var7[var18] = this.ʄ;
      int var19 = 4 ^ 5;
      int var34 = 4 ^ 5;
      long var35 = -5537031188304094478L;
      var7[var19] = this.ϐ;
      e<"Ï">(var10000, var7, -5537321571714508291L, var1);
      var10001 = -5536336756959287193L;
      var10000 = this.ȯ;
      boolean var20 = true;
      Setting[] var9 = new Setting[2];
      boolean var21 = true;
      int var22 = 3 & 4;
      boolean var36 = true;
      long var37 = -5541971986323673601L;
      var9[var22] = this.ɓ;
      int var23 = 2 ^ 3;
      int var38 = 2 ^ 3;
      long var39 = -5542625948305871110L;
      var9[var23] = this.ν;
      e<"Ï">(var10000, var9, -5537321571714508291L, var1);
      int var10 = d<"u">(32507, 467616175803740928L ^ var1);
      boolean var24 = true;
      Setting[] var11 = new Setting[var10];
      boolean var25 = true;
      int var26 = 3 & 4;
      boolean var40 = true;
      long var41 = -5541045019855587482L;
      var11[var26] = this.ч;
      int var27 = 3 >> 1;
      int var42 = 3 >> 1;
      long var43 = -5535781681369523087L;
      var11[var27] = this.Ɯ;
      boolean var44 = true;
      long var45 = -5536336756959287193L;
      var11[2] = this.ȯ;
      boolean var46 = true;
      long var47 = -5542098362195388732L;
      var11[3] = this.a;
      boolean var48 = true;
      long var49 = -5539279695412925538L;
      var11[4] = this.ϗ;
      boolean var50 = true;
      long var51 = -5542834142327939336L;
      var11[5] = this.Њ;
      e<"Ï">(this, var11, -5536825066737976919L, var1);
   }

   @Subscribe
   private void Ŋ(C_C02A9B param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F7EF0F.b J
      // 003: ldc2_w 96980348804638
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -925119178918013749
      // 00f: lload 2
      // 010: invokedynamic b (JJ)[I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 0
      // 016: ldc2_w -928270956815181408
      // 019: lload 2
      // 01a: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: astore 0
      // 020: astore 4
      // 022: ldc2_w -925245178920996865
      // 025: lload 2
      // 026: invokedynamic $ (JJ)Lorg/rusherhack/client/C_05A203; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: ldc2_w -926879182756570741
      // 02f: lload 2
      // 030: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: dup
      // 036: istore 5
      // 038: bipush 2
      // 039: bipush 3
      // 03a: ixor
      // 03b: dup
      // 03c: dup
      // 03d: pop2
      // 03e: if_icmple 05a
      // 041: ldc_w "\u0019"
      // 044: ldc2_w -926354870531562270
      // 047: lload 2
      // 048: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: goto 05d
      // 050: ldc2_w -930394182203657001
      // 053: lload 2
      // 054: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: ldc_w ""
      // 05d: sipush 9636
      // 060: ldc2_w 3748616389953924312
      // 063: lload 2
      // 064: lxor
      // 065: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: swap
      // 06b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 070: astore 6
      // 072: aload 0
      // 073: ldc2_w -931495491277494101
      // 076: lload 2
      // 077: invokedynamic $ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w -930501199742986313
      // 07f: lload 2
      // 080: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -926578669572573847
      // 088: lload 2
      // 089: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: aload 4
      // 090: ifnonnull 16e
      // 093: ifeq 152
      // 096: goto 0a3
      // 099: ldc2_w -930394182203657001
      // 09c: lload 2
      // 09d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 1
      // 0a4: ldc2_w -924393500829570155
      // 0a7: lload 2
      // 0a8: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w -929033662498850698
      // 0b0: lload 2
      // 0b1: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: checkcast java/lang/Boolean
      // 0b9: ldc2_w -924908815175818927
      // 0bc: lload 2
      // 0bd: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 4
      // 0c4: ifnonnull 16e
      // 0c7: goto 0d4
      // 0ca: ldc2_w -930394182203657001
      // 0cd: lload 2
      // 0ce: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: ifeq 152
      // 0d7: goto 0e4
      // 0da: ldc2_w -930394182203657001
      // 0dd: lload 2
      // 0de: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 1
      // 0e5: ldc2_w -928554561283645355
      // 0e8: lload 2
      // 0e9: invokedynamic $ (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: sipush 1089
      // 0f1: ldc2_w 6655177879986310458
      // 0f4: lload 2
      // 0f5: lxor
      // 0f6: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w -924537343701774297
      // 0fe: lload 2
      // 0ff: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: bipush 2
      // 105: bipush 1
      // 106: dup
      // 107: pop2
      // 108: anewarray 182
      // 10b: bipush 1
      // 10c: dup
      // 10d: pop2
      // 10e: dup
      // 10f: bipush 5
      // 110: bipush 3
      // 111: ishr
      // 112: bipush 1
      // 113: dup
      // 114: pop2
      // 115: iload 5
      // 117: ldc2_w -928602277703744365
      // 11a: lload 2
      // 11b: invokedynamic b (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aastore
      // 121: dup
      // 122: bipush 5
      // 123: bipush 2
      // 124: ishr
      // 125: dup
      // 126: dup
      // 127: pop2
      // 128: aload 6
      // 12a: aastore
      // 12b: ldc2_w -925811207733644097
      // 12e: lload 2
      // 12f: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: aload 0
      // 135: ldc2_w -929218898759938000
      // 138: lload 2
      // 139: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w -931558528580033023
      // 141: lload 2
      // 142: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: return
      // 148: ldc2_w -930394182203657001
      // 14b: lload 2
      // 14c: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: ldc2_w -931495491277494101
      // 156: lload 2
      // 157: invokedynamic $ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ldc2_w -930501199742986313
      // 15f: lload 2
      // 160: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w -926578669572573847
      // 168: lload 2
      // 169: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 4
      // 170: ifnonnull 1c1
      // 173: ifne 240
      // 176: goto 183
      // 179: ldc2_w -930394182203657001
      // 17c: lload 2
      // 17d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 1
      // 184: aload 4
      // 186: ifnonnull 1c5
      // 189: goto 196
      // 18c: ldc2_w -930394182203657001
      // 18f: lload 2
      // 190: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: ldc2_w -928337930077956401
      // 199: lload 2
      // 19a: invokedynamic Ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w -929033662498850698
      // 1a2: lload 2
      // 1a3: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: checkcast java/lang/Boolean
      // 1ab: ldc2_w -924908815175818927
      // 1ae: lload 2
      // 1af: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: goto 1c1
      // 1b7: ldc2_w -930394182203657001
      // 1ba: lload 2
      // 1bb: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: ifeq 240
      // 1c4: aload 1
      // 1c5: ldc2_w -930637442364044557
      // 1c8: lload 2
      // 1c9: invokedynamic $ (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: sipush 16563
      // 1d1: ldc2_w 2960520117840103893
      // 1d4: lload 2
      // 1d5: lxor
      // 1d6: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ldc2_w -926354870531562270
      // 1de: lload 2
      // 1df: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: bipush 3
      // 1e5: bipush 1
      // 1e6: dup
      // 1e7: pop2
      // 1e8: anewarray 182
      // 1eb: bipush 1
      // 1ec: dup
      // 1ed: pop2
      // 1ee: dup
      // 1ef: bipush 3
      // 1f0: bipush 4
      // 1f1: iand
      // 1f2: bipush 1
      // 1f3: dup
      // 1f4: pop2
      // 1f5: aload 0
      // 1f6: ldc2_w -926301098264684939
      // 1f9: lload 2
      // 1fa: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc2_w -930232189814507153
      // 202: lload 2
      // 203: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: aastore
      // 209: dup
      // 20a: bipush 3
      // 20b: bipush 5
      // 20c: iand
      // 20d: dup
      // 20e: dup
      // 20f: pop2
      // 210: iload 5
      // 212: ldc2_w -928602277703744365
      // 215: lload 2
      // 216: invokedynamic b (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: aastore
      // 21c: dup
      // 21d: bipush 2
      // 21e: bipush 1
      // 21f: dup
      // 220: pop2
      // 221: aload 6
      // 223: aastore
      // 224: ldc2_w -925811207733644097
      // 227: lload 2
      // 228: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: aload 0
      // 22e: ldc2_w -929218898759938000
      // 231: lload 2
      // 232: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ldc2_w -931558528580033023
      // 23a: lload 2
      // 23b: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: return
   }

   @Subscribe
   private void Ɯ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F7EF0F.b J
      // 003: ldc2_w 105322149461904
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5955824671944570181
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 5950474181381845276
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_F7EF0F.ժ Z
      // 021: aload 4
      // 023: ifnonnull 0a0
      // 026: ifeq 080
      // 029: goto 039
      // 02c: ldc2_w 5951670264283174233
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/Throwable
      // 035: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 038: athrow
      // 039: ldc2_w 5952824332734777637
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 042: ldc2_w 5951566210201892409
      // 045: lload 2
      // 046: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w 5952073811422419433
      // 04e: lload 2
      // 04f: invokedynamic $ (JJ)Lnet/minecraft/class_3414; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: fconst_1
      // 055: dup
      // 056: ldc2_w 5955907778269268499
      // 059: lload 2
      // 05a: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 5
      // 061: bipush 3
      // 062: bipush 4
      // 063: iand
      // 064: bipush 1
      // 065: dup
      // 066: pop2
      // 067: ldc2_w 5950474181381845276
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: putfield org/rusherhack/client/impl/Module_F7EF0F.ժ Z
      // 070: goto 080
      // 073: ldc2_w 5951670264283174233
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/Throwable
      // 07c: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07f: athrow
      // 080: aload 5
      // 082: ldc2_w 5953517249963988707
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_F7EF0F.ч Lorg/rusherhack/core/setting/BooleanSetting;
      // 08b: ldc2_w 5950784767406610936
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 094: checkcast java/lang/Boolean
      // 097: ldc2_w 5954910639014199519
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a0: aload 4
      // 0a2: ifnonnull 44a
      // 0a5: ifeq 42a
      // 0a8: goto 0b8
      // 0ab: ldc2_w 5951670264283174233
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast java/lang/Throwable
      // 0b4: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7: athrow
      // 0b8: aload 5
      // 0ba: ldc2_w 5955113852204942679
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getfield org/rusherhack/client/impl/Module_F7EF0F.Ը Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c3: ldc2_w 5950784767406610936
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cc: checkcast java/lang/Boolean
      // 0cf: ldc2_w 5954910639014199519
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d8: aload 4
      // 0da: ifnonnull 44a
      // 0dd: goto 0ed
      // 0e0: ldc2_w 5951670264283174233
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/Throwable
      // 0e9: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ec: athrow
      // 0ed: ifeq 42a
      // 0f0: goto 100
      // 0f3: ldc2_w 5951670264283174233
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/Throwable
      // 0fc: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ff: athrow
      // 100: ldc2_w 5952824332734777637
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 109: ldc2_w 5951566210201892409
      // 10c: lload 2
      // 10d: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w 5955184413740498215
      // 115: lload 2
      // 116: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 5955350002044043577
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 126: ldc2_w 5957314126746851787
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 131: astore 1
      // 132: aload 1
      // 133: ldc2_w 5957388883022552390
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 13e: ifeq 42a
      // 141: aload 1
      // 142: ldc2_w 5956782447294763379
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 14d: checkcast java/util/Map$Entry
      // 150: dup
      // 151: astore 0
      // 152: ldc2_w 5952464838658848304
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 15d: checkcast net/minecraft/class_6880
      // 160: ldc2_w 5952155461405330507
      // 163: lload 2
      // 164: invokedynamic $ (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 16e: aload 4
      // 170: ifnonnull 44a
      // 173: aload 4
      // 175: ifnonnull 1cb
      // 178: goto 188
      // 17b: ldc2_w 5951670264283174233
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: checkcast java/lang/Throwable
      // 184: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 187: athrow
      // 188: ifeq 2d9
      // 18b: goto 19b
      // 18e: ldc2_w 5951670264283174233
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: checkcast java/lang/Throwable
      // 197: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 19a: athrow
      // 19b: aload 5
      // 19d: ldc2_w 5953031670239232657
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield org/rusherhack/client/impl/Module_F7EF0F.ʄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a6: ldc2_w 5950784767406610936
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1af: checkcast java/lang/Boolean
      // 1b2: ldc2_w 5954910639014199519
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1bb: goto 1cb
      // 1be: ldc2_w 5951670264283174233
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast java/lang/Throwable
      // 1c7: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ca: athrow
      // 1cb: aload 4
      // 1cd: ifnonnull 20b
      // 1d0: ifeq 2d9
      // 1d3: goto 1e3
      // 1d6: ldc2_w 5951670264283174233
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/Throwable
      // 1df: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e2: athrow
      // 1e3: aload 0
      // 1e4: ldc2_w 5957103562951009843
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 1ef: checkcast net/minecraft/class_1293
      // 1f2: ldc2_w 5956127624993428605
      // 1f5: lload 2
      // 1f6: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: goto 20b
      // 1fe: ldc2_w 5951670264283174233
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: checkcast java/lang/Throwable
      // 207: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 20a: athrow
      // 20b: sipush 31655
      // 20e: ldc2_w 2799342064262961118
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: bipush 1
      // 219: dup
      // 21a: pop2
      // 21b: aload 4
      // 21d: ifnonnull 293
      // 220: if_icmpne 277
      // 223: goto 233
      // 226: ldc2_w 5951670264283174233
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: checkcast java/lang/Throwable
      // 22f: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 232: athrow
      // 233: aload 0
      // 234: aload 5
      // 236: ldc2_w 5950129709435912667
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 23f: sipush 2151
      // 242: ldc2_w 1730649439333458109
      // 245: lload 2
      // 246: lxor
      // 247: pop2
      // 248: pop
      // 249: ldc_w "You are going to run out of the Strength effect in 10 seconds!"
      // 24c: ldc2_w 5955278055980216745
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/String
      // 255: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.$ (Ljava/lang/String;)Ljava/lang/String;
      // 258: ldc2_w 5951474719871199606
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast java/lang/String
      // 261: checkcast org/rusherhack/core/notification/NotificationType
      // 264: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 267: goto 2da
      // 26a: ldc2_w 5951670264283174233
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: checkcast java/lang/Throwable
      // 273: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 276: athrow
      // 277: aload 0
      // 278: ldc2_w 5957103562951009843
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 283: checkcast net/minecraft/class_1293
      // 286: ldc2_w 5956127624993428605
      // 289: lload 2
      // 28a: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: bipush 2
      // 290: bipush 1
      // 291: dup
      // 292: pop2
      // 293: if_icmpne 2d9
      // 296: aload 5
      // 298: ldc2_w 5950129709435912667
      // 29b: lload 2
      // 29c: pop2
      // 29d: pop2
      // 29e: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 2a1: sipush 4910
      // 2a4: ldc2_w 7279750841431079879
      // 2a7: lload 2
      // 2a8: lxor
      // 2a9: pop2
      // 2aa: pop
      // 2ab: ldc_w "You have ran out of the Strength effect!"
      // 2ae: ldc2_w 5956831700522681708
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast java/lang/String
      // 2b7: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2ba: ldc2_w 5951474719871199606
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: checkcast java/lang/String
      // 2c3: checkcast org/rusherhack/core/notification/NotificationType
      // 2c6: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 2c9: goto 2d9
      // 2cc: ldc2_w 5951670264283174233
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: checkcast java/lang/Throwable
      // 2d5: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2d8: athrow
      // 2d9: aload 0
      // 2da: ldc2_w 5952464838658848304
      // 2dd: lload 2
      // 2de: pop2
      // 2df: pop2
      // 2e0: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2e5: checkcast net/minecraft/class_6880
      // 2e8: ldc2_w 5953547906033611917
      // 2eb: lload 2
      // 2ec: invokedynamic $ (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 2f6: aload 4
      // 2f8: ifnonnull 32e
      // 2fb: ifeq 132
      // 2fe: goto 30e
      // 301: ldc2_w 5951670264283174233
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: checkcast java/lang/Throwable
      // 30a: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 30d: athrow
      // 30e: aload 5
      // 310: ldc2_w 5957672920152865655
      // 313: lload 2
      // 314: pop2
      // 315: pop2
      // 316: getfield org/rusherhack/client/impl/Module_F7EF0F.ϐ Lorg/rusherhack/core/setting/BooleanSetting;
      // 319: ldc2_w 5950784767406610936
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 322: checkcast java/lang/Boolean
      // 325: ldc2_w 5954910639014199519
      // 328: lload 2
      // 329: pop2
      // 32a: pop2
      // 32b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 32e: aload 4
      // 330: ifnonnull 35e
      // 333: ifeq 132
      // 336: goto 346
      // 339: ldc2_w 5951670264283174233
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast java/lang/Throwable
      // 342: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 345: athrow
      // 346: aload 0
      // 347: ldc2_w 5957103562951009843
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 352: checkcast net/minecraft/class_1293
      // 355: ldc2_w 5956127624993428605
      // 358: lload 2
      // 359: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: sipush 24856
      // 361: ldc2_w 315281661188394341
      // 364: lload 2
      // 365: lxor
      // 366: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: bipush 1
      // 36c: dup
      // 36d: pop2
      // 36e: aload 4
      // 370: ifnonnull 3ef
      // 373: if_icmpne 3ce
      // 376: goto 386
      // 379: ldc2_w 5951670264283174233
      // 37c: lload 2
      // 37d: pop2
      // 37e: pop2
      // 37f: checkcast java/lang/Throwable
      // 382: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 385: athrow
      // 386: aload 5
      // 388: ldc2_w 5950129709435912667
      // 38b: lload 2
      // 38c: pop2
      // 38d: pop2
      // 38e: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 391: sipush 10569
      // 394: ldc2_w 1723943723398693293
      // 397: lload 2
      // 398: lxor
      // 399: pop2
      // 39a: pop
      // 39b: ldc_w "You are going to run out of the Absorption effect in 10 seconds!"
      // 39e: ldc2_w 5955278055980216745
      // 3a1: lload 2
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: checkcast java/lang/String
      // 3a7: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.$ (Ljava/lang/String;)Ljava/lang/String;
      // 3aa: ldc2_w 5951474719871199606
      // 3ad: lload 2
      // 3ae: pop2
      // 3af: pop2
      // 3b0: checkcast java/lang/String
      // 3b3: checkcast org/rusherhack/core/notification/NotificationType
      // 3b6: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 3b9: aload 4
      // 3bb: ifnull 132
      // 3be: goto 3ce
      // 3c1: ldc2_w 5951670264283174233
      // 3c4: lload 2
      // 3c5: pop2
      // 3c6: pop2
      // 3c7: checkcast java/lang/Throwable
      // 3ca: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3cd: athrow
      // 3ce: aload 0
      // 3cf: ldc2_w 5957103562951009843
      // 3d2: lload 2
      // 3d3: pop2
      // 3d4: pop2
      // 3d5: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 3da: checkcast net/minecraft/class_1293
      // 3dd: ldc2_w 5956127624993428605
      // 3e0: lload 2
      // 3e1: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: aload 4
      // 3e8: ifnonnull 13e
      // 3eb: bipush 2
      // 3ec: bipush 1
      // 3ed: dup
      // 3ee: pop2
      // 3ef: if_icmpne 132
      // 3f2: aload 5
      // 3f4: ldc2_w 5950129709435912667
      // 3f7: lload 2
      // 3f8: pop2
      // 3f9: pop2
      // 3fa: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 3fd: sipush 24991
      // 400: ldc2_w 8242349347075344745
      // 403: lload 2
      // 404: lxor
      // 405: pop2
      // 406: pop
      // 407: ldc_w "You have ran out of the Absorption effect!"
      // 40a: ldc2_w 5956831700522681708
      // 40d: lload 2
      // 40e: pop2
      // 40f: pop2
      // 410: checkcast java/lang/String
      // 413: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 416: ldc2_w 5951474719871199606
      // 419: lload 2
      // 41a: pop2
      // 41b: pop2
      // 41c: checkcast java/lang/String
      // 41f: checkcast org/rusherhack/core/notification/NotificationType
      // 422: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 425: aload 4
      // 427: ifnull 132
      // 42a: aload 5
      // 42c: ldc2_w 5951086044445032317
      // 42f: lload 2
      // 430: pop2
      // 431: pop2
      // 432: getfield org/rusherhack/client/impl/Module_F7EF0F.Њ Lorg/rusherhack/core/setting/BooleanSetting;
      // 435: ldc2_w 5950784767406610936
      // 438: lload 2
      // 439: pop2
      // 43a: pop2
      // 43b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 43e: checkcast java/lang/Boolean
      // 441: ldc2_w 5954910639014199519
      // 444: lload 2
      // 445: pop2
      // 446: pop2
      // 447: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 44a: aload 4
      // 44c: ifnonnull 719
      // 44f: ifeq 6f9
      // 452: goto 462
      // 455: ldc2_w 5951670264283174233
      // 458: lload 2
      // 459: pop2
      // 45a: pop2
      // 45b: checkcast java/lang/Throwable
      // 45e: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 461: athrow
      // 462: ldc2_w 5956665472273608887
      // 465: lload 2
      // 466: pop2
      // 467: pop2
      // 468: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 46b: ldc2_w 5950698593880762561
      // 46e: lload 2
      // 46f: pop2
      // 470: pop2
      // 471: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 476: astore 1
      // 477: aload 1
      // 478: ldc2_w 5957388883022552390
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 483: ifeq 6f9
      // 486: aload 1
      // 487: ldc2_w 5956782447294763379
      // 48a: lload 2
      // 48b: pop2
      // 48c: pop2
      // 48d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 492: checkcast net/minecraft/class_1297
      // 495: dup
      // 496: astore 0
      // 497: aload 4
      // 499: ifnonnull 4c8
      // 49c: instanceof net/minecraft/class_1657
      // 49f: aload 4
      // 4a1: ifnonnull 719
      // 4a4: goto 4b4
      // 4a7: ldc2_w 5951670264283174233
      // 4aa: lload 2
      // 4ab: pop2
      // 4ac: pop2
      // 4ad: checkcast java/lang/Throwable
      // 4b0: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4b3: athrow
      // 4b4: ifeq 477
      // 4b7: goto 4c7
      // 4ba: ldc2_w 5951670264283174233
      // 4bd: lload 2
      // 4be: pop2
      // 4bf: pop2
      // 4c0: checkcast java/lang/Throwable
      // 4c3: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c6: athrow
      // 4c7: aload 0
      // 4c8: checkcast net/minecraft/class_1657
      // 4cb: dup
      // 4cc: astore 6
      // 4ce: aload 4
      // 4d0: ifnonnull 514
      // 4d3: ldc2_w 5952824332734777637
      // 4d6: lload 2
      // 4d7: pop2
      // 4d8: pop2
      // 4d9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4dc: ldc2_w 5951566210201892409
      // 4df: lload 2
      // 4e0: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: ldc2_w 5951736603375662262
      // 4e8: lload 2
      // 4e9: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: ifeq 512
      // 4f1: goto 501
      // 4f4: ldc2_w 5951670264283174233
      // 4f7: lload 2
      // 4f8: pop2
      // 4f9: pop2
      // 4fa: checkcast java/lang/Throwable
      // 4fd: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 500: athrow
      // 501: aload 1
      // 502: goto 478
      // 505: ldc2_w 5951670264283174233
      // 508: lload 2
      // 509: pop2
      // 50a: pop2
      // 50b: checkcast java/lang/Throwable
      // 50e: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 511: athrow
      // 512: aload 6
      // 514: ldc2_w 5949605492737893143
      // 517: lload 2
      // 518: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51d: astore 7
      // 51f: bipush 2
      // 520: bipush 5
      // 521: iand
      // 522: bipush 1
      // 523: dup
      // 524: pop2
      // 525: istore 8
      // 527: aload 7
      // 529: ldc2_w 5955556059078817007
      // 52c: lload 2
      // 52d: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_9304; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: dup
      // 533: astore 9
      // 535: ldc2_w 5951076567370068107
      // 538: lload 2
      // 539: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: ldc2_w 5957314126746851787
      // 541: lload 2
      // 542: pop2
      // 543: pop2
      // 544: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 549: astore 10
      // 54b: aload 10
      // 54d: ldc2_w 5957388883022552390
      // 550: lload 2
      // 551: pop2
      // 552: pop2
      // 553: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 558: ifeq 59a
      // 55b: aload 10
      // 55d: ldc2_w 5956782447294763379
      // 560: lload 2
      // 561: pop2
      // 562: pop2
      // 563: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 568: checkcast net/minecraft/class_6880
      // 56b: aload 7
      // 56d: ldc2_w 5957563198725501663
      // 570: lload 2
      // 571: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 576: sipush 1103
      // 579: ldc2_w 2415927066512992307
      // 57c: lload 2
      // 57d: lxor
      // 57e: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: bipush 1
      // 584: dup
      // 585: pop2
      // 586: if_icmple 54b
      // 589: bipush 5
      // 58a: bipush 2
      // 58b: ishr
      // 58c: dup
      // 58d: dup
      // 58e: pop2
      // 58f: dup
      // 590: istore 8
      // 592: aload 4
      // 594: ifnonnull 576
      // 597: goto 59c
      // 59a: iload 8
      // 59c: ifeq 64f
      // 59f: aload 5
      // 5a1: ldc2_w 5952923977146709311
      // 5a4: lload 2
      // 5a5: pop2
      // 5a6: pop2
      // 5a7: getfield org/rusherhack/client/impl/Module_F7EF0F.ғ Ljava/util/Set;
      // 5aa: aload 6
      // 5ac: ldc2_w 5957195793743136048
      // 5af: lload 2
      // 5b0: pop2
      // 5b1: pop2
      // 5b2: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 5b7: aload 4
      // 5b9: ifnonnull 651
      // 5bc: goto 5cc
      // 5bf: ldc2_w 5951670264283174233
      // 5c2: lload 2
      // 5c3: pop2
      // 5c4: pop2
      // 5c5: checkcast java/lang/Throwable
      // 5c8: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5cb: athrow
      // 5cc: ifne 64f
      // 5cf: goto 5df
      // 5d2: ldc2_w 5951670264283174233
      // 5d5: lload 2
      // 5d6: pop2
      // 5d7: pop2
      // 5d8: checkcast java/lang/Throwable
      // 5db: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5de: athrow
      // 5df: aload 5
      // 5e1: ldc2_w 5950129709435912667
      // 5e4: lload 2
      // 5e5: pop2
      // 5e6: pop2
      // 5e7: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 5ea: aload 6
      // 5ec: ldc2_w 5957742792278672879
      // 5ef: lload 2
      // 5f0: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: ldc2_w 5951824914348202209
      // 5f8: lload 2
      // 5f9: pop2
      // 5fa: pop2
      // 5fb: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 600: sipush 18738
      // 603: ldc2_w 4671374772609573335
      // 606: lload 2
      // 607: lxor
      // 608: pop2
      // 609: pop
      // 60a: ldc_w " is holding an illegal item!"
      // 60d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 612: ldc2_w 5951474719871199606
      // 615: lload 2
      // 616: pop2
      // 617: pop2
      // 618: checkcast java/lang/String
      // 61b: checkcast org/rusherhack/core/notification/NotificationType
      // 61e: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 621: aload 5
      // 623: ldc2_w 5952923977146709311
      // 626: lload 2
      // 627: pop2
      // 628: pop2
      // 629: getfield org/rusherhack/client/impl/Module_F7EF0F.ғ Ljava/util/Set;
      // 62c: aload 6
      // 62e: ldc2_w 5953185772204049024
      // 631: lload 2
      // 632: pop2
      // 633: pop2
      // 634: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 639: pop
      // 63a: aload 4
      // 63c: ifnull 477
      // 63f: goto 64f
      // 642: ldc2_w 5951670264283174233
      // 645: lload 2
      // 646: pop2
      // 647: pop2
      // 648: checkcast java/lang/Throwable
      // 64b: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 64e: athrow
      // 64f: iload 8
      // 651: aload 4
      // 653: ifnonnull 681
      // 656: ifne 477
      // 659: goto 669
      // 65c: ldc2_w 5951670264283174233
      // 65f: lload 2
      // 660: pop2
      // 661: pop2
      // 662: checkcast java/lang/Throwable
      // 665: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 668: athrow
      // 669: aload 5
      // 66b: ldc2_w 5952923977146709311
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: getfield org/rusherhack/client/impl/Module_F7EF0F.ғ Ljava/util/Set;
      // 674: aload 6
      // 676: ldc2_w 5957195793743136048
      // 679: lload 2
      // 67a: pop2
      // 67b: pop2
      // 67c: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 681: aload 4
      // 683: ifnonnull 6f3
      // 686: ifeq 477
      // 689: goto 699
      // 68c: ldc2_w 5951670264283174233
      // 68f: lload 2
      // 690: pop2
      // 691: pop2
      // 692: checkcast java/lang/Throwable
      // 695: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 698: athrow
      // 699: aload 5
      // 69b: ldc2_w 5952546858995100541
      // 69e: lload 2
      // 69f: pop2
      // 6a0: pop2
      // 6a1: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 6a4: aload 6
      // 6a6: ldc2_w 5957742792278672879
      // 6a9: lload 2
      // 6aa: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: ldc2_w 5951824914348202209
      // 6b2: lload 2
      // 6b3: pop2
      // 6b4: pop2
      // 6b5: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 6ba: sipush 29755
      // 6bd: ldc2_w 626821767239392473
      // 6c0: lload 2
      // 6c1: lxor
      // 6c2: pop2
      // 6c3: pop
      // 6c4: ldc_w " is no longer holding an illegal item!"
      // 6c7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 6cc: ldc2_w 5951474719871199606
      // 6cf: lload 2
      // 6d0: pop2
      // 6d1: pop2
      // 6d2: checkcast java/lang/String
      // 6d5: checkcast org/rusherhack/core/notification/NotificationType
      // 6d8: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 6db: aload 5
      // 6dd: ldc2_w 5952923977146709311
      // 6e0: lload 2
      // 6e1: pop2
      // 6e2: pop2
      // 6e3: getfield org/rusherhack/client/impl/Module_F7EF0F.ғ Ljava/util/Set;
      // 6e6: aload 6
      // 6e8: ldc2_w 5952889421653044628
      // 6eb: lload 2
      // 6ec: pop2
      // 6ed: pop2
      // 6ee: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 6f3: pop
      // 6f4: aload 4
      // 6f6: ifnull 477
      // 6f9: aload 5
      // 6fb: ldc2_w 5956458485919399412
      // 6fe: lload 2
      // 6ff: pop2
      // 700: pop2
      // 701: getfield org/rusherhack/client/impl/Module_F7EF0F.Ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 704: ldc2_w 5950784767406610936
      // 707: lload 2
      // 708: pop2
      // 709: pop2
      // 70a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 70d: checkcast java/lang/Boolean
      // 710: ldc2_w 5954910639014199519
      // 713: lload 2
      // 714: pop2
      // 715: pop2
      // 716: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 719: aload 4
      // 71b: ifnonnull 76c
      // 71e: ifeq b73
      // 721: goto 731
      // 724: ldc2_w 5951670264283174233
      // 727: lload 2
      // 728: pop2
      // 729: pop2
      // 72a: checkcast java/lang/Throwable
      // 72d: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 730: athrow
      // 731: aload 5
      // 733: ldc2_w 5951888928452585271
      // 736: lload 2
      // 737: pop2
      // 738: pop2
      // 739: getfield org/rusherhack/client/impl/Module_F7EF0F.Ԛ Ljava/util/Queue;
      // 73c: aload 4
      // 73e: ifnonnull 795
      // 741: goto 751
      // 744: ldc2_w 5951670264283174233
      // 747: lload 2
      // 748: pop2
      // 749: pop2
      // 74a: checkcast java/lang/Throwable
      // 74d: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 750: athrow
      // 751: ldc2_w 5951332763160988301
      // 754: lload 2
      // 755: pop2
      // 756: pop2
      // 757: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 75c: goto 76c
      // 75f: ldc2_w 5951670264283174233
      // 762: lload 2
      // 763: pop2
      // 764: pop2
      // 765: checkcast java/lang/Throwable
      // 768: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 76b: athrow
      // 76c: ifne b73
      // 76f: aload 5
      // 771: ldc2_w 5951888928452585271
      // 774: lload 2
      // 775: pop2
      // 776: pop2
      // 777: getfield org/rusherhack/client/impl/Module_F7EF0F.Ԛ Ljava/util/Queue;
      // 77a: ldc2_w 5950555711158673710
      // 77d: lload 2
      // 77e: pop2
      // 77f: pop2
      // 780: invokeinterface java/util/Queue.peek ()Ljava/lang/Object; 1
      // 785: goto 795
      // 788: ldc2_w 5951670264283174233
      // 78b: lload 2
      // 78c: pop2
      // 78d: pop2
      // 78e: checkcast java/lang/Throwable
      // 791: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 794: athrow
      // 795: checkcast org/rusherhack/core/utils/Pair
      // 798: dup
      // 799: astore 1
      // 79a: ldc2_w 5958262166741220286
      // 79d: lload 2
      // 79e: pop2
      // 79f: pop2
      // 7a0: invokevirtual org/rusherhack/core/utils/Pair.getA ()Ljava/lang/Object;
      // 7a3: checkcast net/minecraft/class_1657
      // 7a6: astore 0
      // 7a7: aload 1
      // 7a8: ldc2_w 5956219074109950189
      // 7ab: lload 2
      // 7ac: pop2
      // 7ad: pop2
      // 7ae: invokevirtual org/rusherhack/core/utils/Pair.getB ()Ljava/lang/Object;
      // 7b1: checkcast net/minecraft/class_1676
      // 7b4: astore 6
      // 7b6: aload 0
      // 7b7: aload 4
      // 7b9: ifnonnull 81f
      // 7bc: ifnull 7f9
      // 7bf: goto 7cf
      // 7c2: ldc2_w 5951670264283174233
      // 7c5: lload 2
      // 7c6: pop2
      // 7c7: pop2
      // 7c8: checkcast java/lang/Throwable
      // 7cb: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7ce: athrow
      // 7cf: aload 6
      // 7d1: aload 4
      // 7d3: ifnonnull 823
      // 7d6: goto 7e6
      // 7d9: ldc2_w 5951670264283174233
      // 7dc: lload 2
      // 7dd: pop2
      // 7de: pop2
      // 7df: checkcast java/lang/Throwable
      // 7e2: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7e5: athrow
      // 7e6: ifnonnull 821
      // 7e9: goto 7f9
      // 7ec: ldc2_w 5951670264283174233
      // 7ef: lload 2
      // 7f0: pop2
      // 7f1: pop2
      // 7f2: checkcast java/lang/Throwable
      // 7f5: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7f8: athrow
      // 7f9: aload 5
      // 7fb: ldc2_w 5951888928452585271
      // 7fe: lload 2
      // 7ff: pop2
      // 800: pop2
      // 801: getfield org/rusherhack/client/impl/Module_F7EF0F.Ԛ Ljava/util/Queue;
      // 804: ldc2_w 5950987211503249531
      // 807: lload 2
      // 808: pop2
      // 809: pop2
      // 80a: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 80f: goto 81f
      // 812: ldc2_w 5951670264283174233
      // 815: lload 2
      // 816: pop2
      // 817: pop2
      // 818: checkcast java/lang/Throwable
      // 81b: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 81e: athrow
      // 81f: pop
      // 820: return
      // 821: aload 6
      // 823: aload 4
      // 825: ifnonnull 86f
      // 828: ldc2_w 5952034079261167663
      // 82b: lload 2
      // 82c: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 831: bipush 5
      // 832: bipush 1
      // 833: dup
      // 834: pop2
      // 835: if_icmpge 856
      // 838: goto 848
      // 83b: ldc2_w 5951670264283174233
      // 83e: lload 2
      // 83f: pop2
      // 840: pop2
      // 841: checkcast java/lang/Throwable
      // 844: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 847: athrow
      // 848: return
      // 849: ldc2_w 5951670264283174233
      // 84c: lload 2
      // 84d: pop2
      // 84e: pop2
      // 84f: checkcast java/lang/Throwable
      // 852: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 855: athrow
      // 856: aload 5
      // 858: ldc2_w 5951888928452585271
      // 85b: lload 2
      // 85c: pop2
      // 85d: pop2
      // 85e: getfield org/rusherhack/client/impl/Module_F7EF0F.Ԛ Ljava/util/Queue;
      // 861: ldc2_w 5950987211503249531
      // 864: lload 2
      // 865: pop2
      // 866: pop2
      // 867: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 86c: pop
      // 86d: aload 6
      // 86f: sipush 31406
      // 872: ldc2_w 3162370619300566737
      // 875: lload 2
      // 876: lxor
      // 877: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_F7EF0F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87c: bipush 1
      // 87d: dup
      // 87e: pop2
      // 87f: ldc2_w 5957934014405178348
      // 882: lload 2
      // 883: invokedynamic b (Ljava/lang/Object;IJJ)Lorg/rusherhack/client/C_4C5DD2; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 888: astore 7
      // 88a: ldc2_w 5955029744269384909
      // 88d: lload 2
      // 88e: pop2
      // 88f: pop2
      // 890: getstatic org/rusherhack/client/impl/C_40FDE5.Ѷ [I
      // 893: aload 7
      // 895: ldc2_w 5949384389229453861
      // 898: lload 2
      // 899: pop2
      // 89a: pop2
      // 89b: invokevirtual org/rusherhack/client/C_4C5DD2.ʬ ()Lnet/minecraft/class_239;
      // 89e: ldc2_w 5952331886931119886
      // 8a1: lload 2
      // 8a2: pop2
      // 8a3: pop2
      // 8a4: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 8a7: ldc2_w 5951436306241508722
      // 8aa: lload 2
      // 8ab: pop2
      // 8ac: pop2
      // 8ad: invokevirtual java/lang/Enum.ordinal ()I
      // 8b0: iaload
      // 8b1: tableswitch 27 1 3 50 316 447
      // 8cc: new java/lang/MatchException
      // 8cf: dup
      // 8d0: aconst_null
      // 8d1: dup
      // 8d2: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 8d5: athrow
      // 8d6: ldc2_w 5951670264283174233
      // 8d9: lload 2
      // 8da: pop2
      // 8db: pop2
      // 8dc: checkcast java/lang/Throwable
      // 8df: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8e2: athrow
      // 8e3: aload 0
      // 8e4: bipush 0
      // 8e5: ifne a6d
      // 8e8: ldc2_w 5950820834413595647
      // 8eb: lload 2
      // 8ec: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f1: ldc2_w 5951225430651416795
      // 8f4: lload 2
      // 8f5: pop2
      // 8f6: pop2
      // 8f7: invokevirtual net/minecraft/class_2350.method_10151 ()Ljava/lang/String;
      // 8fa: aload 0
      // 8fb: ldc2_w 5949522884897774503
      // 8fe: lload 2
      // 8ff: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 904: fconst_0
      // 905: fcmpl
      // 906: ifle 942
      // 909: goto 919
      // 90c: ldc2_w 5951670264283174233
      // 90f: lload 2
      // 910: pop2
      // 911: pop2
      // 912: checkcast java/lang/Throwable
      // 915: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 918: athrow
      // 919: sipush 22324
      // 91c: ldc2_w 8705407163484471253
      // 91f: lload 2
      // 920: lxor
      // 921: pop2
      // 922: pop
      // 923: ldc_w ", downwards"
      // 926: ldc2_w 5955278055980216745
      // 929: lload 2
      // 92a: pop2
      // 92b: pop2
      // 92c: checkcast java/lang/String
      // 92f: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.$ (Ljava/lang/String;)Ljava/lang/String;
      // 932: goto 95b
      // 935: ldc2_w 5951670264283174233
      // 938: lload 2
      // 939: pop2
      // 93a: pop2
      // 93b: checkcast java/lang/Throwable
      // 93e: invokestatic org/rusherhack/client/impl/Module_F7EF0F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 941: athrow
      // 942: sipush 21019
      // 945: ldc2_w 8522012646777879292
      // 948: lload 2
      // 949: lxor
      // 94a: pop2
      // 94b: pop
      // 94c: ldc_w ", upwards"
      // 94f: ldc2_w 5956831700522681708
      // 952: lload 2
      // 953: pop2
      // 954: pop2
      // 955: checkcast java/lang/String
      // 958: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 95b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 960: astore 9
      // 962: sipush 10545
      // 965: aload 7
      // 967: ldc2_w 5949384389229453861
      // 96a: lload 2
      // 96b: pop2
      // 96c: pop2
      // 96d: invokevirtual org/rusherhack/client/C_4C5DD2.ʬ ()Lnet/minecraft/class_239;
      // 970: ldc2_w 5953107846492852404
      // 973: lload 2
      // 974: pop2
      // 975: pop2
      // 976: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 979: astore 10
      // 97b: ldc2_w 677485780406337986
      // 97e: lload 2
      // 97f: lxor
      // 980: aload 9
      // 982: aload 10
      // 984: ldc2_w 5951256375541478024
      // 987: lload 2
      // 988: pop2
      // 989: pop2
      // 98a: getfield net/minecraft/class_243.field_1352 D
      // 98d: d2i
      // 98e: aload 10
      // 990: ldc2_w 5955995490143646110
      // 993: lload 2
      // 994: pop2
      // 995: pop2
      // 996: getfield net/minecraft/class_243.field_1351 D
      // 999: d2i
      // 99a: aload 10
      // 99c: ldc2_w 5958106223100516956
      // 99f: lload 2
      // 9a0: pop2
      // 9a1: pop2
      // 9a2: getfield net/minecraft/class_243.field_1350 D
      // 9a5: d2i
      // 9a6: istore 11
      // 9a8: istore 12
      // 9aa: istore 13
      // 9ac: astore 14
      // 9ae: pop2
      // 9af: pop
      // 9b0: ldc_w "<enc:73cb4016>"
      // 9b3: aload 14
      // 9b5: sipush 10819
      // 9b8: ldc2_w 5663576497883480750
      // 9bb: lload 2
      // 9bc: lxor
      // 9bd: pop2
      // 9be: pop
      // 9bf: ldc_w " (X: "
      // 9c2: iload 13
      // 9c4: sipush 271
      // 9c7: ldc2_w 2414591761234471407
      // 9ca: lload 2
      // 9cb: lxor
      // 9cc: pop2
      // 9cd: pop
      // 9ce: ldc_w ", Y: "
      // 9d1: iload 12
      // 9d3: sipush 13751
      // 9d6: ldc2_w 8287811040695688515
      // 9d9: lload 2
      // 9da: lxor
      // 9db: pop2
      // 9dc: pop
      // 9dd: ldc_w ", Z: "
      // 9e0: iload 11
      // 9e2: ldc_w ")"
      // 9e5: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 9ea: goto ae7
      // 9ed: aload 7
      // 9ef: ldc2_w 5949384389229453861
      // 9f2: lload 2
      // 9f3: pop2
      // 9f4: pop2
      // 9f5: invokevirtual org/rusherhack/client/C_4C5DD2.ʬ ()Lnet/minecraft/class_239;
      // 9f8: checkcast net/minecraft/class_3966
      // 9fb: ldc2_w 5949878566224570470
      // 9fe: lload 2
      // 9ff: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a04: ldc2_w 5950429945818136139
      // a07: lload 2
      // a08: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0d: dup
      // a0e: astore 9
      // a10: ldc2_w 5956396382057610834
      // a13: lload 2
      // a14: pop2
      // a15: pop2
      // a16: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // a19: aload 9
      // a1b: ldc2_w 5949906472722404805
      // a1e: lload 2
      // a1f: pop2
      // a20: pop2
      // a21: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // a24: aload 9
      // a26: ldc2_w 5951639724347439599
      // a29: lload 2
      // a2a: pop2
      // a2b: pop2
      // a2c: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // a2f: istore 15
      // a31: istore 16
      // a33: istore 17
      // a35: sipush 28757
      // a38: ldc2_w 2108306765287544996
      // a3b: lload 2
      // a3c: lxor
      // a3d: pop2
      // a3e: pop
      // a3f: ldc_w "at (X: "
      // a42: iload 17
      // a44: sipush 2354
      // a47: ldc2_w 8692120186435805660
      // a4a: lload 2
      // a4b: lxor
      // a4c: pop2
      // a4d: pop
      // a4e: ldc_w ", Y: "
      // a51: iload 16
      // a53: sipush 19851
      // a56: ldc2_w 7475706233451734390
      // a59: lload 2
      // a5a: lxor
      // a5b: pop2
      // a5c: pop
      // a5d: ldc_w ", Z: "
      // a60: iload 15
      // a62: ldc_w ")"
      // a65: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // a6a: goto ae7
      // a6d: goto 8e4
      // a70: aload 7
      // a72: ldc2_w 5949384389229453861
      // a75: lload 2
      // a76: pop2
      // a77: pop2
      // a78: invokevirtual org/rusherhack/client/C_4C5DD2.ʬ ()Lnet/minecraft/class_239;
      // a7b: checkcast net/minecraft/class_3965
      // a7e: ldc2_w 5952659272778582118
      // a81: lload 2
      // a82: pop2
      // a83: pop2
      // a84: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // a87: dup
      // a88: astore 9
      // a8a: ldc2_w 5956396382057610834
      // a8d: lload 2
      // a8e: pop2
      // a8f: pop2
      // a90: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // a93: aload 9
      // a95: ldc2_w 5949906472722404805
      // a98: lload 2
      // a99: pop2
      // a9a: pop2
      // a9b: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // a9e: aload 9
      // aa0: ldc2_w 5951639724347439599
      // aa3: lload 2
      // aa4: pop2
      // aa5: pop2
      // aa6: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // aa9: istore 18
      // aab: istore 19
      // aad: istore 20
      // aaf: sipush 20996
      // ab2: ldc2_w 8952578787178969816
      // ab5: lload 2
      // ab6: lxor
      // ab7: pop2
      // ab8: pop
      // ab9: ldc_w "at (X: "
      // abc: iload 20
      // abe: sipush 2354
      // ac1: ldc2_w 8692120186435805660
      // ac4: lload 2
      // ac5: lxor
      // ac6: pop2
      // ac7: pop
      // ac8: ldc_w ", Y: "
      // acb: iload 19
      // acd: sipush 19851
      // ad0: ldc2_w 7475706233451734390
      // ad3: lload 2
      // ad4: lxor
      // ad5: pop2
      // ad6: pop
      // ad7: ldc_w ", Z: "
      // ada: iload 18
      // adc: ldc_w ")"
      // adf: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // ae4: goto ae7
      // ae7: astore 8
      // ae9: aload 5
      // aeb: ldc2_w 5952546858995100541
      // aee: lload 2
      // aef: pop2
      // af0: pop2
      // af1: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // af4: aload 0
      // af5: ldc2_w 5952365903062288350
      // af8: lload 2
      // af9: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // afe: ldc2_w 5951824914348202209
      // b01: lload 2
      // b02: pop2
      // b03: pop2
      // b04: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // b09: aload 8
      // b0b: sipush 27673
      // b0e: ldc2_w 3057183850055255264
      // b11: lload 2
      // b12: lxor
      // b13: pop2
      // b14: pop
      // b15: ldc_w " threw a pearl "
      // b18: swap
      // b19: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // b1e: ldc2_w 5951474719871199606
      // b21: lload 2
      // b22: pop2
      // b23: pop2
      // b24: checkcast java/lang/String
      // b27: checkcast org/rusherhack/core/notification/NotificationType
      // b2a: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // b2d: return
      // b2e: astore 7
      // b30: aload 5
      // b32: ldc2_w 5956523488359662444
      // b35: lload 2
      // b36: pop2
      // b37: pop2
      // b38: getfield org/rusherhack/client/api/feature/module/Module.logger Lorg/rusherhack/core/logging/ILogger;
      // b3b: sipush 9740
      // b3e: ldc2_w 2839958924546969339
      // b41: lload 2
      // b42: lxor
      // b43: pop2
      // b44: pop
      // b45: ldc_w "Error getting pearl path"
      // b48: ldc2_w 5955278055980216745
      // b4b: lload 2
      // b4c: pop2
      // b4d: pop2
      // b4e: checkcast java/lang/String
      // b51: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.$ (Ljava/lang/String;)Ljava/lang/String;
      // b54: bipush 5
      // b55: bipush 2
      // b56: ishr
      // b57: dup
      // b58: dup
      // b59: pop2
      // b5a: anewarray 182
      // b5d: bipush 1
      // b5e: dup
      // b5f: pop2
      // b60: dup
      // b61: bipush 3
      // b62: bipush 2
      // b63: ishr
      // b64: bipush 1
      // b65: dup
      // b66: pop2
      // b67: aload 7
      // b69: aastore
      // b6a: ldc2_w 5957782819652336506
      // b6d: lload 2
      // b6e: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_F7EF0F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b73: return
   }

   static {
      b();
      long var11 = b ^ 90938530385900L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[38];
      int var18 = 0;
      String var17 = "vÒ7Þ\u000eLm\u008d]\u0086GVPÎzL\u0098?C\u008bTÏÌ\u0097\u009b\u0081\u0085W\u0094/ãÅØÛ:M²à«D\u0080´Pð79Sì\u001bA\u008b\u0091³ì\u0015\u0085 fzêßWµÎ/®0Ñ\u008c\u0090Ò)y\u0083msïÔ\">iz\u0091>\u0011äüÑâ\u0010iè¹l}E\"¨×3_\u0099ñºt\u008bP/ImAn®¿\u0090x1d\u007fK]Wõd`fd¼¯\b\r\u000e%lõ\u00815âï\u008d\u0018IÍà\u009cÚ\u0099UÎ,\u0005¹\u009a®B\"Ç\u0089NÅ\u0095øU\u008d\u0099Ñ c³*¡\u008eÖÃ\r£\u0082ò?Åò!á\u008d£@\u008f _\u0085üÀ6\u0007\tËª°DÔ\u009a¶V\u0018*\u0082N\"Yû\u008bÉa0Ì\u009bº\u00adû\u000b\u0010á\u007f¬Ð´°\u0088\u0018®\b\u0099I\fo\u000bM(<0äµÓÓL Þ\u008e«R±2é\t|íÇàUø½Cú\u0098\u001a\u0095\u009dÆ³7\u008fÓ½ «´¸C ×h=\u008c>Zûi\f±D\u001eõè:n\u001d\u000b=\u0083\u0088ÄOÇ&\u0084v\u0087A\u0093uê\u0010\b\u0007ìc\b#c\u000b2à:\u009d%Ð=\u008e\u0010\u0007\u0018Ù\u0081\u0083gé@@;ù¤\u001bMØA\u0010Êê\u0081y\u000b k1j\u0095DýÜ\u00ad±Ë £§\u0006Îrüó_ký\u00ade\u0016\u009eª ÊÍÿ×\u001fá\u0004\u000ejcï\u009b_ û¥\u0010\u001d\u0003\u001b\u0002óþ\u0090!\u0085ûé5¡4©\u009a(¾\u001dW\u000eÀÈùwÀ½Ä\u001a\u0016â\u000e\u001b@Q\u000b¯hj\u0089éã1Þ0þ§£\u0002\u000eå²\u001e\u00adÙ\u008fFPW°@C¨×D ³³ô\u008c\u008e%RãgVoÏ\u009fËáÎ\n¹Ð¢´ãE\u00adq\u009cÛºxï1\u001b\b<¯\u00ad\u0015ZÁ\u0013\u001c°mqÙýcô\u0097ö¶a\u0016U\u001bw#Á!^#\u00891\u0001\u0094\u0081;Î¼Ê\u0001ÿ0\u0096<\u009a\u009cf&g¬zhHÐÄM\u0098ò\u0090A¥\r[MÑ0\u000eáæ×¾=6²?Êf|\\K\")I\u0016h+\u0094\u0014Å·()\u0088ÑÏô\u0089OÏäó\u008eç*ETÔ8n\u0098âè\u0081»©\tý× \u009a\u001d£;\u0002Ì\u0004\u0006U\u0099\u0011\u0096P\u0015Ø\u0086\u001d?Ç¸Ðw\\\u009d2\u008b\u009cO\u0003=}9\u0011`jÅ[© ßS% \u001eMÉa\u0006gÆ\u001eæbÇÛÒ\u0097\u001b\u000b\u0001FÇ®\u008bq_\u0002)ÂI2\u0085%\u009eD\u0091ßK\u0011A§¸ù\u0012nðÑ¹\u008b3n¦Z \u008dÝÚ¾\u0019\u0001\u001cJð¢ã«\u00adÍEÂóèÜ\b\u008b}\u001a_\u009b£l\u0095wíÐ¿\u0018ð7Ú½~UÛ«ô\u0093\\ÇqÉ½\u001b\u0093\u009d3~D+\u0014¼\u0018\u0007/6\u0015ÒÀT\b\f 1ÝJ\u0085L¿Ø:â$ä¯EÒ\u0010\u0007S/Q\u0094\u0082¬á¥\u0090ÁhÌ\u0099«\u0013\u0010ã³Îì\u0011ýJ¿Éñm\u00962K\t\u0014\u0010¿8\u000b4=%\u0005ß§Dq\u008f@.`%\u0010n¤ \u0017|\u000bÃZÀw¯Ä\u0018@\u009fõ\u0018ìe\u0094b| ¦3\u0019\u0005µ\u0082s±\tï\nY\u009c¬i¡r[@!Æ\u008d\u0017\u0012\u00183\u008f\u0015Z\u009a?¾&Sr\u0002\u0005\u0014öH\u0095¯s°öàl\u001epd¯Û\u0087q¶Åüþî\u0090iA\u008dÖvèàÝ\u0090P'J\u0091a¤\u0092\u008aÐË\u008cb\u008c\u008c\u0010ðhwu\u0083\u007f-\u0002Â9F}\u0002\u0019\u0005\u0090p£D\u0015\u001cý¢:wÀí~_Ô÷½ØÇnO\u0090\u009fCoÛ_\u00847®\u0000¬\u0082\u0097¯\r¾m\u0097\\$Å\tÏ\u008dÖuÙú\u009e\u008eÛ\u001fÑTu\u000eÉÝËÐ\u00adË\u0095©fÝÓóô3öE \u0007Î\u0094\u000f]¥ñ±\"rÕW¨þE« »k'ßô©f}ÓÍcÓP©l ÞÎ\u001fi\u0086¾é8ù\u008fVÓ\u00016®#p¸Ôj ¥¨\u0089)ÄÉf¦\u0086:Áf\u0019\u0017r.§ólªÛ\u0019\u0085\u007f\u009e\u0006]õ\u0081çÃ²ì\u0007=ñ]²wrå\u00009\u0018\u008a¨\u008bÿà\u008aÔB¨gå®?9þ\u0001\u001aÄ\u007fÄohär Ê\u001b\u0013\u0090lp'\u001e\u0003v\u0013\u001a\u008eKI\u001f\u007fýáÒD\u008cd\u009f\u0094khH\u0088×éi0\r3.Jjà\u0004)\u0098Æç\u0004 ¨\u0002>nFðCóÆ£¸/`ëÆ¡,w\u00ad9Ã\u0084\u0004 Ó©Ò\u0001ü þ\u008etâ}\u0018G\u0001NÎ\u001a¢\u0095Â\u009fPS¬Ë%ÉÉjï\u0092;¶ä7Ex|\u0091\u000bº®,¥ëTÃôÂ½W\u0007'\\\u008cy\u0017wÂ8YîT\u008eup«·)\u0097çócÛ\u0016\u0013\u0018¶!Exp¿QAG\u009f\u008a\nªÈ!\u0015\u0085\u0089+aß9\u0083½$=1\u0007¯\u0094&³\u0013=\u0095éSY\u0091núî\u001b\u0005M\u001c\u0011\u0082Q×ä\u0087£Õ>{R0W?ºC\u0098È\u008b\u0012æ\u0098p¨&Pî\\ÿ\u0091¼1+\u00ad ù$¤Úì\u0004Osöäé\u008b³î6ÿ¦êq§¾!V\u0085\u008e\u000fÖjíùYq";
      int var19 = "vÒ7Þ\u000eLm\u008d]\u0086GVPÎzL\u0098?C\u008bTÏÌ\u0097\u009b\u0081\u0085W\u0094/ãÅØÛ:M²à«D\u0080´Pð79Sì\u001bA\u008b\u0091³ì\u0015\u0085 fzêßWµÎ/®0Ñ\u008c\u0090Ò)y\u0083msïÔ\">iz\u0091>\u0011äüÑâ\u0010iè¹l}E\"¨×3_\u0099ñºt\u008bP/ImAn®¿\u0090x1d\u007fK]Wõd`fd¼¯\b\r\u000e%lõ\u00815âï\u008d\u0018IÍà\u009cÚ\u0099UÎ,\u0005¹\u009a®B\"Ç\u0089NÅ\u0095øU\u008d\u0099Ñ c³*¡\u008eÖÃ\r£\u0082ò?Åò!á\u008d£@\u008f _\u0085üÀ6\u0007\tËª°DÔ\u009a¶V\u0018*\u0082N\"Yû\u008bÉa0Ì\u009bº\u00adû\u000b\u0010á\u007f¬Ð´°\u0088\u0018®\b\u0099I\fo\u000bM(<0äµÓÓL Þ\u008e«R±2é\t|íÇàUø½Cú\u0098\u001a\u0095\u009dÆ³7\u008fÓ½ «´¸C ×h=\u008c>Zûi\f±D\u001eõè:n\u001d\u000b=\u0083\u0088ÄOÇ&\u0084v\u0087A\u0093uê\u0010\b\u0007ìc\b#c\u000b2à:\u009d%Ð=\u008e\u0010\u0007\u0018Ù\u0081\u0083gé@@;ù¤\u001bMØA\u0010Êê\u0081y\u000b k1j\u0095DýÜ\u00ad±Ë £§\u0006Îrüó_ký\u00ade\u0016\u009eª ÊÍÿ×\u001fá\u0004\u000ejcï\u009b_ û¥\u0010\u001d\u0003\u001b\u0002óþ\u0090!\u0085ûé5¡4©\u009a(¾\u001dW\u000eÀÈùwÀ½Ä\u001a\u0016â\u000e\u001b@Q\u000b¯hj\u0089éã1Þ0þ§£\u0002\u000eå²\u001e\u00adÙ\u008fFPW°@C¨×D ³³ô\u008c\u008e%RãgVoÏ\u009fËáÎ\n¹Ð¢´ãE\u00adq\u009cÛºxï1\u001b\b<¯\u00ad\u0015ZÁ\u0013\u001c°mqÙýcô\u0097ö¶a\u0016U\u001bw#Á!^#\u00891\u0001\u0094\u0081;Î¼Ê\u0001ÿ0\u0096<\u009a\u009cf&g¬zhHÐÄM\u0098ò\u0090A¥\r[MÑ0\u000eáæ×¾=6²?Êf|\\K\")I\u0016h+\u0094\u0014Å·()\u0088ÑÏô\u0089OÏäó\u008eç*ETÔ8n\u0098âè\u0081»©\tý× \u009a\u001d£;\u0002Ì\u0004\u0006U\u0099\u0011\u0096P\u0015Ø\u0086\u001d?Ç¸Ðw\\\u009d2\u008b\u009cO\u0003=}9\u0011`jÅ[© ßS% \u001eMÉa\u0006gÆ\u001eæbÇÛÒ\u0097\u001b\u000b\u0001FÇ®\u008bq_\u0002)ÂI2\u0085%\u009eD\u0091ßK\u0011A§¸ù\u0012nðÑ¹\u008b3n¦Z \u008dÝÚ¾\u0019\u0001\u001cJð¢ã«\u00adÍEÂóèÜ\b\u008b}\u001a_\u009b£l\u0095wíÐ¿\u0018ð7Ú½~UÛ«ô\u0093\\ÇqÉ½\u001b\u0093\u009d3~D+\u0014¼\u0018\u0007/6\u0015ÒÀT\b\f 1ÝJ\u0085L¿Ø:â$ä¯EÒ\u0010\u0007S/Q\u0094\u0082¬á¥\u0090ÁhÌ\u0099«\u0013\u0010ã³Îì\u0011ýJ¿Éñm\u00962K\t\u0014\u0010¿8\u000b4=%\u0005ß§Dq\u008f@.`%\u0010n¤ \u0017|\u000bÃZÀw¯Ä\u0018@\u009fõ\u0018ìe\u0094b| ¦3\u0019\u0005µ\u0082s±\tï\nY\u009c¬i¡r[@!Æ\u008d\u0017\u0012\u00183\u008f\u0015Z\u009a?¾&Sr\u0002\u0005\u0014öH\u0095¯s°öàl\u001epd¯Û\u0087q¶Åüþî\u0090iA\u008dÖvèàÝ\u0090P'J\u0091a¤\u0092\u008aÐË\u008cb\u008c\u008c\u0010ðhwu\u0083\u007f-\u0002Â9F}\u0002\u0019\u0005\u0090p£D\u0015\u001cý¢:wÀí~_Ô÷½ØÇnO\u0090\u009fCoÛ_\u00847®\u0000¬\u0082\u0097¯\r¾m\u0097\\$Å\tÏ\u008dÖuÙú\u009e\u008eÛ\u001fÑTu\u000eÉÝËÐ\u00adË\u0095©fÝÓóô3öE \u0007Î\u0094\u000f]¥ñ±\"rÕW¨þE« »k'ßô©f}ÓÍcÓP©l ÞÎ\u001fi\u0086¾é8ù\u008fVÓ\u00016®#p¸Ôj ¥¨\u0089)ÄÉf¦\u0086:Áf\u0019\u0017r.§ólªÛ\u0019\u0085\u007f\u009e\u0006]õ\u0081çÃ²ì\u0007=ñ]²wrå\u00009\u0018\u008a¨\u008bÿà\u008aÔB¨gå®?9þ\u0001\u001aÄ\u007fÄohär Ê\u001b\u0013\u0090lp'\u001e\u0003v\u0013\u001a\u008eKI\u001f\u007fýáÒD\u008cd\u009f\u0094khH\u0088×éi0\r3.Jjà\u0004)\u0098Æç\u0004 ¨\u0002>nFðCóÆ£¸/`ëÆ¡,w\u00ad9Ã\u0084\u0004 Ó©Ò\u0001ü þ\u008etâ}\u0018G\u0001NÎ\u001a¢\u0095Â\u009fPS¬Ë%ÉÉjï\u0092;¶ä7Ex|\u0091\u000bº®,¥ëTÃôÂ½W\u0007'\\\u008cy\u0017wÂ8YîT\u008eup«·)\u0097çócÛ\u0016\u0013\u0018¶!Exp¿QAG\u009f\u008a\nªÈ!\u0015\u0085\u0089+aß9\u0083½$=1\u0007¯\u0094&³\u0013=\u0095éSY\u0091núî\u001b\u0005M\u001c\u0011\u0082Q×ä\u0087£Õ>{R0W?ºC\u0098È\u008b\u0012æ\u0098p¨&Pî\\ÿ\u0091¼1+\u00ad ù$¤Úì\u0004Osöäé\u008b³î6ÿ¦êq§¾!V\u0085\u008e\u000fÖjíùYq"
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
                     c = var20;
                     e = new String[38];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "8\u0001:\u0011Ïõá\u001fê¡\u0098|WZ\u00ad\u0092±²m\u0014äeáè";
                     int var5 = "8\u0001:\u0011Ïõá\u001fê¡\u0098|WZ\u00ad\u0092±²m\u0014äeáè".length();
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
                                    i = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "jwD\u0094ÝºÖ^\f9\u000e\u0094§Á &";
                                 var5 = "jwD\u0094ÝºÖ^\f9\u000e\u0094§Á &".length();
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

                  var17 = "`½k\u0087_£+¡Ü(\u0081\u001c\u000b\u0092ØG\u0018\u008eÀ\u000f\u001dW>\u009eB\u0013«Iú«\u0090ÃÄ<q\u0083\u009d\u009eîÐ\u0003";
                  var19 = "`½k\u0087_£+¡Ü(\u0081\u001c\u000b\u0092ØG\u0018\u008eÀ\u000f\u001dW>\u009eB\u0013«Iú«\u0090ÃÄ<q\u0083\u009d\u009eîÐ\u0003".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31305;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_F7EF0F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F7EF0F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32460;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_F7EF0F", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F7EF0F" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 40;
               case 1 -> 3;
               case 2 -> 24;
               case 3 -> 7;
               case 4 -> 55;
               case 5 -> 56;
               case 6 -> 43;
               case 7 -> 59;
               case 8 -> 5;
               case 9 -> 30;
               case 10 -> 45;
               case 11 -> 14;
               case 12 -> 44;
               case 13 -> 2;
               case 14 -> 11;
               case 15 -> 37;
               case 16 -> 49;
               case 17 -> 57;
               case 18 -> 35;
               case 19 -> 41;
               case 20 -> 26;
               case 21 -> 39;
               case 22 -> 16;
               case 23 -> 17;
               case 24 -> 31;
               case 25 -> 38;
               case 26 -> 15;
               case 27 -> 46;
               case 28 -> 23;
               case 29 -> 33;
               case 30 -> 61;
               case 31 -> 18;
               case 32 -> 27;
               case 33 -> 48;
               case 34 -> 36;
               case 35 -> 9;
               case 36 -> 62;
               case 37 -> 6;
               case 38 -> 19;
               case 39 -> 10;
               case 40 -> 34;
               case 41 -> 53;
               case 42 -> 60;
               case 43 -> 21;
               case 44 -> 1;
               case 45 -> 20;
               case 46 -> 29;
               case 47 -> 13;
               case 48 -> 8;
               case 49 -> 47;
               case 50 -> 12;
               case 51 -> 51;
               case 52 -> 32;
               case 53 -> 28;
               case 54 -> 50;
               case 55 -> 42;
               case 56 -> 58;
               case 57 -> 63;
               case 58 -> 54;
               case 59 -> 0;
               case 60 -> 52;
               case 61 -> 25;
               case 62 -> 4;
               default -> 22;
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
      k[0] = ";F\u000bS D'\\\t\u000f:P7_B\u001e>X1Z\u0018Sϡ";
      k[1] = "O\u00074;&/O\u0007#g* UL#y*5R=q'rq";
      k[2] = "WqH\rhnWq_QdaM:_OdtJK\r\u001500";
      k[3] = ";\r`\u0012(9'\u0017bN2-7\u0014)_6%1\u0011s\u0012;<=QbJ?\" \f)K5>8\u001b)y,):\u000bBR.% \u0006";
      k[4] = "v4ENh\u0013v4R\u0012d\u001cl\u007fR\fd\tk\u000e\u0003T6";
      k[5] = double.class;
      l[5] = "java/lang/Double";
      k[6] = "\u0001X.#\u0013L\u0001X9\u007f\u001fC\u001b\u00139a\u001fV\u001cbi<N";
      k[7] = "S?\u0003IS\u0019S?\u0014\u0015_\u0016It\u0014\u000b_\u0003N\u0005@S\b";
      k[8] = "!u\bn \u001c=o\n2:\b-lA#=\u001b+)\u001c%&\u001d'i\bn\u0001\f:s\u0006.5";
      k[9] = "%=\u001e)\u0017&.2\u000ffv(%9\u000b<";
      k[10] = boolean.class;
      l[10] = "java/lang/Boolean";
      k[11] = "a(\u0007\u0018\u0014x}2\u0005D\u000elm1NU\ndk4\u0014\u0018\u000f`~6Nս";
      k[12] = "-\r@:9\"&\u0002QuC&5\u0003A:u\"\"";
      k[13] = ";^#t450Q2;X6>S0tt";
      k[14] = "@h\u0015T:D\\r\u0017\b PLq\\\u0019$XJt\u0006T!\\_v\\Ǘ";
      k[15] = "\"+";
      k[16] = "Lw{ELhLwl\u0019@gV<l\u0007@rQM;X\u0016";
      k[17] = int.class;
      l[17] = "java/lang/Integer";
      k[18] = "W]#C\u0005fKG!\u001f\u001fr[Dj\u000e\u0018a]\u00017\b\u0003gQA#C5|WC!\f\u0019@][0\u0004\u0019t";
      k[19] = "dX\u001b|:mdX\f 6b~\u0013\f>6wyb]ga5";
      k[20] = "s\u00050;=-o\u001f2g'9\u007f\u001cyv#1y\u0019#;.(uY\u0005`<0y\u0005\u001ft,3]'\u001e";
      k[21] = "Uq~\u0000s,Ik|\\i8Yh7Mm0_mm\u0000`)S-jWr-_n7gS<VbmGn7wbwOf<H";
      k[22] = "=5\u0016v\u0012~!/\u0014*\bj1,_;\fb7)\u0005v\u0001{;i\u0017=\u0001\u007f'5\u0014v\rd62\u001d=NF=#\u00044\u0005";
      k[23] = "mjn\u001ch8qpl@r,as'Qu?g6g]n$dqjSn$mv'|u9k~`Q{9kwgfc=g";
      k[24] = "Y\u000f%\t\u000e\u0006R\u00004Fs\u001eA\u0007=\u000f";
      k[25] = void.class;
      l[25] = "java/lang/Void";
      k[26] = "EZG#\u0012#EZP\u007f\u001e,_\u0011Pa\u001e9X`\u0002;G~";
      k[27] = "{\u001d\u007fisme\u0015e&\fmt\tl";
      k[28] = "d[a='NxAca=ZhB(p9RnGr=4Kb\u0007A\u007f:YjEu";
      k[29] = ",gX8\u0001s0}Zd\u001bg ~\u0011u\u001fo&{K8ɡ";
      k[30] = "r\r\u0017l*yy\u0002\u0006#M{l\t\u0006hv";
      k[31] = "^^)\np\u0005BD+Vj\u0011RG`Gn\u0019TB:\nc\u0000X\u0002;Pk\u001cB\u0002!Fh\u0015RX=\nR\u001cPU+VK\u001eAY:";
      k[32] = "E\u0012t3\"WY\bvo8CI\u000b=~?PONpr=OK\u000ew35ZI\u0005ci9MD\u0013=Y9QZ\u0001g~8gR\u0003vm$KE\u000e";
      k[33] = "\u0011T^\u000e^\t\rN\\RD\u001d\u001dM\u0017C@\u0015\u001bHM\u000eE\u0011\u000eJ\u0017EZ\u0019\u0010RJ\u000eK\u001d\u0013C\u0017Ğ";
      k[34] = "47)A\u0007~A\u0017\"N\u00161 \u0019)E\u0012kT";
      k[35] = "R\u001fO&n\u0012{&S<lNa2C?'_f!EzzY}'I:n\u0012Z6T `Rnh";
      k[36] = "\u0003g]zjd\u001f}_&pp\u000f~\u00147tx\t{Nzya\u0005;\\1ye\u0019g_zu~\b`V16\\\u0003qO8}R\ra_3wc\u0015";
      k[37] = "[\u0019\u000evg{E\u0011\u00149\na]\u0014\u001dt=g^\u0016\u000b";
      k[38] = "d\u001f:1\u0017<z\u0017 ~t(~";
      k[39] = "\nCr\u0018\u001f\u001e\u0014KhWb\u000e\u0014";
      k[40] = "\b|vP:\u0018!EjJ8D;QzIsU<B|\f.S'DpL:\u0018\u0000UmV4X4\u000b";
      k[41] = "su^,%\u0014suIp)\u001bi>In)\u000enO\u0019;~K";
      k[42] = "J\u0012zbl\u000fT\u001a`-\u000e\u0013S\u0007";
      k[43] = "R\"W\u0010-$L*M_J%]1@\u0005l#";
      k[44] = "vRJ\u001b\rsjHHG\u0017gzK\u0003V\u0013o|NY\u001b\u0016kiL\u0003Կ";
      k[45] = "~z";
      k[46] = "\u0011\u0017On\u0006v\u0011\u0017X2\ny\u000b\\X,\nl\f-\ts^/";
      k[47] = "IU5\u00199aIU\"E5nS\u001e\"[5{Tor\u0003e<";
      k[48] = float.class;
      l[48] = "java/lang/Float";
      k[49] = "\u0002\u0002__aM\u0002\u0002H\u0003mB\u0018IH\u001dmW\u001f8\u001aF5\u001d";
      k[50] = "vaRi\u000f%vaE5\u0003*l*E+\u0003?k[\u001ftRx";
      k[51] = "F\\\nW&\u0016F\\\u001d\u000b*\u0019\\\u0017\u001d\u0015*\f[fLJxG";
      k[52] = ")\u0017vK[L5\rt\u0017AX%\u000e?\u0006FK#K}\nN^/\u000bvK`u)\u0002v\u0000[";
      k[53] = "X\u000f[/h*X\u000fLsd%BDLmd0E5\u001d2<gU\u0006Nrv\u001c\u0004^\u001f";
      k[54] = "\u001cmrM>U\u001cme\u00112Z\u0006&e\u000f2O\u0001W7Qj\u000f";
      k[55] = "r^\u0014XX'nD\u0016\u0004B3~G]\u0015E x\u0002\u0006\u0002C>n\u0002#\u0017C ";
      k[56] = "\\\u0004k7\u0018\u001bB\fqx{\u000fFAX8B\u001cO";
      k[57] = "+E$)\u0017\u0015+E3u\u001b\u001a1\u000e3k\u001b\u000f6\u007fa1MJ";
      k[58] = "n\bFj-:r\u0012D67.b\u0011\u000f'3&d\u0014Uj>?hTT06#rTv+-#e/U-3<";
      k[59] = "aqv}\u0017D}kt!\rPmh?0\tXkme}ē";
      k[60] = "\u0005?H\u00128\u001a\u0005?_N4\u0015\u001ft_P4\u0000\u0018\u0005\n\u0004mC";
      k[61] = "Q,0(ZdQ,'tVkKg'jV~L\u0016u4\u000e9";
      k[62] = "4F\u001cB\u001eT(\\\u001e\u001e\u0004@8_U\u000f\u0003S>\u001a\u0017\u0003\u000bF2Z\u001cB%m4S";
      k[63] = ".9K\u001b\u0016w[\u0019@\u0014\u00078:\u0017K\u001f\u0003bN";
      k[64] = "p=\u000e\bS\u0004l'\fTI\u0010|$GEM\u0018z!\u001d\bʆ";
      k[65] = ">e\u0002Fir\"\u007f\u0000\u001asf2|K\u000bwn4y\u0011FѬ";
      k[66] = "\u0019yOMq<\u0019yX\u0011}3\u00032X\u000f}&\u0004C\bW-b";
      k[67] = "5\\J+\u001f\u001b5\\]w\u0013\u0014/\u0017]i\u0013\u0001(f\f6K";
      k[68] = "ajkDBjaj|\u0018Ne{!|\u0006Np|P,S\u00196";
      k[69] = "\u0019g\u0006A^\u000e\u0005}\u0004\u001dD\u001a\u0015~O\f@\u0012\u0013{\u0015AE\u0016\u0006yO\nZ\u001e\u0018a\u0012AK\u001a\u001bpOČ";
      k[70] = "H*\f~O#H*\u001b\"C,Ra\u001b<C9U\u0010Ih\u0016~";
      k[71] = "Y\u0003}v-qR\fl9JiV\u0010juox";
      k[72] = "\u0003\f:P\u0007c\u0003\f-\f\u000bl\u0019G-\u0012\u000by\u001e6wMY>";
      k[73] = "\u0019\u0003\u0011z&\u0005\u0019\u0003\u0006&*\n\u0003H\u00068*\u001f\u00049\\gx]";
      k[74] = "\fQcz<:\fQt&05\u0016\u001at80 \u0011k&gaj";
      k[75] = "*7\u001c}\u0006*q?\u0017$WNW\\\u0002r\u0006+rf\u0014y\u0003?\u0013";
      k[76] = "jp0\u0011\u001bp7~tA\u001f\u001e=}\"JIIo-q\u0013\u001c\u001ejruNDl#x%^\u001b";
      k[77] = "6v\u001c\u000erZ{-\u001fXKVgy5\u0014!dfi\u0012\b-Pp\u0015\u0014\u0016w\u0005h,P\f4S\u000bu\bSqFwm\u0012\u00139?";
      k[78] = "a==Pc\u0003'0>NR-^\u0017\u0013i\u000efa==Pc\u0003'0>N";
      k[79] = "1\u000b\u0006.\r\"pO\u0017|n$gL\u001ew\u0002\u00163\bD*nz1H@s\r;uY\u0012\u0010U=qY\u001ezQ8w\u0000~";
      k[80] = ">\u0016fou +\tomK1Z\u000e+u)$=Ulj{\u001d:Qwtrza\u0016h&K";
      k[81] = "VMU|\"\u0016\u001aM\r(@\u0012\u0006ZT$, U\u001e\u0004s@\u000e\u0016\\Y{}\u001a\u0015\\YC";
      k[82] = "\"jS\u0013b~yo]\u001c\u001eϘ\u001d~J\u0010qb#-PHn";
      k[83] = ")C\u0016'Hl=@\u0016'p<6B\u0016;+<,>\u0016w@42W\u001d%\u00177P";
      k[84] = "\u0019\u00035\u001e\u007fL\tC<\u0019\u0011M\rD\u0002Ime\u001a\\<axS`B$^|\u0013]V'^|+\u001a\u0006iAsB\u0011T>B\u0011";
      k[85] = "@\u0017\t{p>OM\u001ah\u000b/\u0016H\u0004hb#/F\u0004xfENL\u001c~v}\u000fS\u001c5\u000b";
      k[86] = "h\u0004QqZ\u00143\u0001_~&՝W\u0010HrI\biCR*V";
      k[87] = "E)Cc.\f\u0001,\u0017jUы85Q3/OU5J#1";
      k[88] = "O\b|M\"\u000bVSyLEǠ&N|N?\u0000KNg^!z";
      k[89] = "S\u0015\u001c\u00103\u0010RW\u0007\u001dZ\u0015\u0007\u0011\u0019\u001e6'QVDFcpQV\u0001G9\u0013\u0010\u0012\u0010\u0015Z";
      k[90] = "Tsl\rc\u001a\u00157}_\u0000\u0017\u000e%p_W@Tu-3;\u0005\u0014!tY?\u0000\u0012x";
      k[91] = "\u0000tp\rCsLt(Y!wPcqUME\u0000 !\t!b\u0000rsNSwQbi2QrOs/QA-Cb\u0011BA`Q!rR\u001el@\u001fqT\u001b(DciN[`=";
      k[92] = "k$~UM\u0004}/{A,[w3~W@i'\u007f \r\u0013>h~xUNXh4`\\,";
      k[93] = "y\u0004I\u001bA\u0006xFR\u0016(\u0003-\u0000L\u0015D1}B\u0016B(\rzFL\tN\u001dxLMr";
      k[94] = "+YN\u0019)H/XQV\u0014ՐH\u0004\u001e\u0007d\u0016+\u0000\u001f\u0018+";
      k[95] = "KN\n h\u0015]E\u000f4\tJWY\n\"ex\u0007\u001aZ\u007f7/\u0003KP%h]JA\u000057/\u0005F\u0016>t\u0017DY\u0016u\t";
      k[96] = "vm`'BJye\u007f><Si\u007f~;Pa=;$b\u00076o9$<GP\u007f;.=<";
      k[97] = "Q1^32U^kM IP\tmJ \u000e@`6T12SXwK1y.Q1^32U^kM I";
      k[98] = "[#hXH,G/y\u0002*0R<m\bPT\fk9\u0004XkU!l\u0004\u0016";
      k[99] = "^+~\r1]\u0005.p\u0002Mưa?g\u000e\"A_l}V=";
      k[100] = "\u0016\u0004+5DW\u0011\u0006`/\r<JSl*\u001aPx\u0003-zA<D\u0004**\u0006ZT\u0006 +}";
      k[101] = "i<,\u001c\u0019I4-#U$Ng<G\u0012M\u001ae ,U\u0018H0PxOX\\vh9PX\u0017\u000b";
      k[102] = ">rpE3\u001ce5o\u0017\n\u001597vNv{>rpE3\u001ce5o\u0017\nBnrmVi\u001944\"M\n\u001ba.q\u001em@&1#'";
      k[103] = "\u001eS&R}[\u0017\u0007?\u0010c:H\u00043f\u0002\u0004NT!\\iC\u001b\u0006t,";
      k[104] = ";9U;xd=j\u000e<-\u000bg?J</gUo\tgy4\u0002kZ?3wh8Z<sq\u0002";
      k[105] = "bZAV;h-_\u0007:`h`E\\VR8 \u001a\u0004:ie|JC_tw#\u001f;";
      k[106] = "!]iU;\u001d}\u0001f]6ow\nd:/\u000be\n\u0018Z/Rv\u0017s\u001dz\u0000#g";
      k[107] = "\n\r\u0017p\u0012)\n\u0019H\u000fԌP\u0010\u0018\rc\u001d=_\u001dK\u000f\u001a(\u000b\u000e\u001eo\u001bj\u0010\u0003w";
      k[108] = "_xP_z)\u00068\u0015\u000ekR\t)Q{v.\u00078L[kR\u001a*\u0017Vrc\u001f#_Q\u0010";
      k[109] = "\u001c\u001cSFexS\u0019\u0015*6l\u001f\nMQ[+\u000b^GZ0l^\f\u0012*dv\u001e\u0018T\u0012%i\u001eS)";
      k[110] = "}7\u001c'l\u000ftuJ2\u0003\u001d\u0018,D)a\b\u007fw\u0003631xs\u0018(:V#4\u0007z\u0003";
      k[111] = "w\u007fa0:(lnanUvfqp^ky6o|5,,d:\f";
      k[112] = "-8'(\n\u0014~8$h\f~u())\u001f\u0002s.D/\b\u0013z;|4\u0019\u0013$T";
      k[113] = "\u00138pn\u0001x\u00179o!<İpxadP%\u001d7d\"<pJ<~eZ`H6\u007f\u001e";
      k[114] = "Vj`\u000fWg\ron\u0000+φi~y\fD{W-cT[";
      k[115] = "\u001aS%leYESrav'ƅnu47\u0018R\u0010'2k^_n=aiBBT+jlV#\u0005v0i\\E\u0015t:h'";
      k[116] = "~Q\u0015D`bb]\u0004\u001e\u0002`}N\u001e\u0002~wjz\u0012\u0005~{vN\u0004yxe,\u001b\u001c@<\u007foM\u007f\u0019d *X\u0003\u0001~`b!";
      k[117] = "z%yjb;qw.i\u00009g~5fa4{\u0018wf=<ps03oi\u0000'*s{/8f5s0R";
      k[118] = "_#J=\bwD2Jcg/J&a>\u00173#bD/\u001c2\u001b#[/WO";
      k[119] = "!\u0013U\u0016d\u0013*A\u0002\u0015\u0006\u001b'C\u001f\u001az\u001d!.\u0019\rk\u00144\u0016\u0002\u001ckJ[";
      k[120] = "DAT\u00071]\u0005\u0005EURP\u001e\u0017HU\u0005\u0007DG\u00149iB\u0004\u0013LSmG\u0002J";
      k[121] = "\u001f4u\u0013\u001a(\u00186>\tSCCc2\fD/q3sS\u0012C\u001f0pSR=M6,\u0015_C";
      k[122] = ";Z\u0005T?l2\u000e\u001c\u0016!\rm\r\u0010c@3k]\u0002Z+t>\u000fW*";
      k[123] = ">q=\u0016TLet3\u0019(Ȓ\u0001e$\u0015GP?6>MX";
      k[124] = "TWZ\nGz\u001f\u001a\u000e\u0006T\u0016\u0000\u0012K\fT\u0016\rWR\t\u0017qV\u0010M[./]WO\u001aMt\u0007\u0011\u0000\u0001.v\u000bR\u000b\u0012Rn\u0011\u0012Ck";
      k[125] = "W.\u00175\u0014MVl\f8}H\u0003*\u0012;\u0011zSjMb}A\u000e6\u001d$\u0018\\\u001ciH\\";
      k[126] = "\u001f%\u001e\u0002I1Xs\u0005\u001b\u0016AЙ\u0015G[_>E*\u001f\u0011H/@\u0015\u0015Z\u001c!]s\u0005X\u0016 &,O\u0003\u001f,\u001el\u0006\u0001@9&";
      k[127] = "kIGw&|9DK*TrjJax0t{W\\s\u0011ta_Tx.\u001djL\u0001i>ewQ\u000bwT";
      k[128] = "\u0007\u0000\u0010x,D\u0004\u0011\u001d&y:[\u0003\u000f}wViSO\".:R\u000e\u0013rh_O\u001cL'\u0010";
      k[129] = "\u0018AH\\3}\u0019\u0003SQZxLEMR6J\u001f\u0001\u0011\nZlJYHT`zA\\\\5";
      k[130] = "Px\u001eBrh\u000b}\u0010M\u000eΤol\u0007AatQ?\u001d\u0019~";
      k[131] = "\u0007\u000b*F]r\u0004\u001a'\u0018\b\fS\u001c4J\u0005w>[ \u001e\u000f|U\u001cuLZ\f\u0001\u00065X\u001c4@\u00195\u0013a";
      k[132] = "\u0014-u6LlTdwiYTʉ\u001c/fF-S&dwL/N\u001c";
      k[133] = "LT\\=!RR\u0011U6\u0010¦*UM#y\u0003JT\u000f8tj";
      k[134] = "Q\u001e\f\f50P\\\u0017\u0001\\5\u0005\u001a\t\u00020\u0007SXUXaP\u0018\u0006\u001b\tb3\bY\u0017\u0018\\";
      k[135] = "\u0005{\u0003(gE\u0018f\t6\r\\\u0013OC5`[\u0004\u0001G+wQVl\b.1=WbE/p\u0005\u0016}Ed\r";
      k[136] = "#0\u000eL[2x=\tO;k/|T\u0014WY};\rC\n\u000ey;LMXm8\u007f]\u001f;";
      k[137] = "#Yp!PZsZ|0az\u0005;D\u001d'jL\u000e:.\u001c\u00143^9\"\r";
      k[138] = "E\u007fOHo1\u001ezAG\u0013!zkVK|-D8L\u0013c";
      k[139] = "'|s\u0000}f|y}\u000f\u0001Ʉ\u0018hj\u0003nz&;p[q";
      k[140] = "L\u0016\u0005\u0010\u0014<C\u001e\u001a\tj%S\u0004\u001b\f\u0006\u0017\u0007@AUV@UBA\u000b\u0011&E@K\nj";
      k[141] = "\u00143k~$R\t;s F]\u0002)aw*oVj> |8\u0011*{|xU^/=\u0010";
      k[142] = "B\f\u00042\u001bLFI\u0001paPORFb&@&]\u00015\u0001U@M\u0003?\u0000.B\f\u00042\u001bLFI\u0001pa";
      k[143] = "n\u0011\u001e\tK\u000fx\u001a\u001b\u001d*Pr\u0006\u001e\u000bFb\"J@]\u00165&\u0014D\fKGo\u001e\u0014\u001c\u00145!\u0013C\u0002Z^fF\u0011W*";
      k[144] = "7\u001d\u0017\u000b>/zF\u0014]\u0007%g\u0002;\u0005c7g~[\u0005:$z\u0015\u001cPhq\n";
      k[145] = "0,:\t)\u00065%r\u000eKV0/z\u00007P6B|\u0017&Y#zg\u0006&\u0007L";
      k[146] = "S\u0003egO\"\b\u000bn>\u001eF\u038bh3mL#V\u00160|A}\u0003h";
      k[147] = "\nQ$%\u001fr\u000b\u0013?(vw^U!+\u001aE\u000e\u0016zqvlBX*vL`\\D+L";
      k[148] = "A-,Y1Z\u001a(\"VMՁ~m.D6^F,1D}";
      k[149] = " \rg0\u00064o\b!\\]4\"\u0012z0ocbO$a8+0\ff\"D$8\u0013\u007f\\";
      k[150] = "\u0013|~l'?\\y8\u0000|?\u0011cclNoS94\u0000rhWc\u007ffbj]b\u0004";
      k[151] = "wHWHdo*YX\u0001YyxI_xgh(JL\u0013 =z\u001f<";
      k[152] = "^V\r\u001e=r\u0003G\u0002W\u0000}Gw\u0003V|m<\u0005\u0005R{a\u0004D\u001aR0\u001c";
      k[153] = "j\u001d-7EL+Y<e&A0K1eq\u0016j\u001bo\t\u001dS*O5c\u0019V,\u0016";
      k[154] = "{y,:6\\gu=`T_xo*A3Xtg'l=Xtn \u0007;\u001cgtwxk\u001fkeFgkGw0!<,X%\t&an\u001elu>{.V\u0015";
      k[155] = "]AP\u0010\u0015\u007f\n\t\u0019LW\u0011\u0003\u0002\r\u0017\u000bx\u0000x\nLWq\u001f\u001e\u001aN]pd";
      k[156] = "+*|\\sa+`dU\u0011b4gz^}Pd$'\u0002-\u0007#&*\\sn(t}_\u0011";
      k[157] = "&UTh\tw{D[!4a#][X\npyWO3M%+\u0002?";
      k[158] = "p\fR2\bR|\u0012N32\rc\u0001C>^?7E\u001ad\u000bhnB@;\u000b\u000f5\u0005_i2";
      k[159] = "9\u001c \nUcb\u0019.\u0005)И\u0006\b9\tF\u007f8[#QY";
      k[160] = "Am\u0011'\u0014\n\u001ah\u001f(hա~p\u001c-XN\u0010-\r\"\u0011";
      k[161] = "s\u0003\u00030\u0013rn\u0011\\ekxr\u001f8#\u0011vy\fc?Tt}Z\u0004d\u0013k/c";
      k[162] = "E|ca\u0013&\u001d6tp\u0016\u0019\u0012&wz\u001cNB\u007f#$prF}ze\u0016bDw{";
      k[163] = "E\u0016Be3(E\tBl\u0003|\u0012\u000e7a\u007fr\u0003\u0003zy|i\u0013L\u00176y/\u007f";
      k[164] = "1iQ5]G>aN,#^.{O)Olz?\u0015p\u001b;(=\u0015.X]8?\u001f/#";
      k[165] = "\u001f \f\u0006F\u000eE3\u0001\u0018*\u0007B,\u0003\u000e}P\u001c{[b\u0017\u0002B~\u0005\u0003[\u0002\u001a*";
      k[166] = "@s\u007fN*nA1dCCc\u0000vsC8\u000eGb'I3e\u00007u\u001cC1\u001awaZ{p\u0005w*'";
      k[167] = "Sp@_\u0002>\buNP~.l?^^\u0018\u007f]2C@BG\\pAXFvQm_\u0002~";
      k[168] = "4\u000b\u001a\u001c3\u0004hW\u0015\u0014>vb\\\u0017n#\u0007\r\u000f\u0002\u0010 \u0006fHWBuv";
      k[169] = "(\"\u0002\t\u001d))`\u0019\u0004t,|&\u0007\u0007\u0018\u001e,fX_t%q:\b\u0018\u00118ce]`";
      k[170] = "mNr\rD!7]\u007f\u0013((0B}\u0005\u007f\u007fn\u0012$iBx!Dg\u0004Q7*\u001e";
      k[171] = "R\u001ftdj[\u0002\u001cxu[e{iA\u00194\u001cOZ7fd\u001fCK";
      k[172] = "w\u0010\u001d\u0012X\u0001!H\f\tId O\u0000\u0006K3s\u001fTZ']p\u0010R\u0013Y\u000fvL\u0014\u001e";
      k[173] = "LV6C\u0012\b\u0007\u0002{ZB1\u001b\u0006'^\u0013fL[t\u0000@1\u0005Z'X\u0003C\u0010\u000b7B";
      k[174] = "-\u0016~WD\u0004f\u0007tUY>q\u0012eN]RCF&\u0011\n\u0005\u0014F \u001f\\Fz\u0011hV\u0000\u0004\u0014";
      k[175] = "r-(\"{!)(&-\u0007ˇM91!h=sj+yw";
      k[176] = "(oo~|ysjaq\u0000ʌ\u0017{v}oe)(l%p";
      k[177] = "Qrk/4\u000e\nwe HӬnw7~-\u0015\u0007|e).";
      k[178] = "^\u001a\u0007qpJUHPr\u0012JHK7*{\u001eJW\\m.L\u001f'\bwnXY\u001fIhn\u0013$";
      k[179] = "\u007f|E\u0004\u0012W4mO\u0006\u000fm#x^\u001d\u000b\u0001\u0011,\u001dB\\QF.\u0019\u0005R\u000e%o]\u0014\u0000m";
      k[180] = "\u0000XI\u0007\u0018v\u001cTX]zu\u0003NO|\u001dr\u000fFBQ\u0013r\u000fOE:\u00156\u001cU\u0012EE5\u0010D#ZEm\f\u0011D\u0001\u0002r^(H\u0000@n\u0015NX\u0002JonHE\u0000@w\u0012P_@\b\u000e";
      k[181] = "\u0001>\u0005\tHtTh\u000b\u001b\n\u0012]9\u0012\u0014\u0017~omQKO-8&\u0000\n\u000blD)\b\u0015\u0012\u0012";
      k[182] = "m,v\u00190`f~!\u001aRszt!\u0002?\t)x{\u0012\"bn-)GR6tm=\u0001jwkmv|";
      k[183] = "\u001c `\u0004k\u0002\u0017b\u007fR\f\f\u0015]$Tg\r\u0012:~Gj\u0013";
      k[184] = "SUJK0Z\u0005\r[P!?\u0004\nW_#hW[\u000b\u000bO\u0006TU\u0005J1TR\tCG";
      k[185] = "\u001dnt\u001b;hFkz\u0014Gў\"zm\u0018(t\u001c)w@7";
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
               var12 = D(637997328398595L, 0L);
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
               var23 = D(637997328398595L, 0L);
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
               var23 = D(637997328398595L, 0L);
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
         if (var8 != 210 && var8 != 241 && var8 != '$' && var8 != 164) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F7EF0F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
