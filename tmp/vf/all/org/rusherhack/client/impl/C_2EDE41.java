package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectSet;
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
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_2EDE41 extends BindManagerBase implements IBindManager {
   private final JsonConfiguration ћ;
   private final C_D4F171 k;
   private final JsonConfiguration η;
   private final JsonConfiguration Ӌ;
   private final C_473D90 Ř;
   private final C_0FF289 Ժ;
   private static Setting[] ĺ;
   private static final long b = C_D10D50.a(-2441964588619687308L, -4913648347144285115L, MethodHandles.lookup().lookupClass()).a(116854260543878L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final Object[] o = new Object[79];
   private static final String[] p = new String[79];

   @Override
   public IKey createKeyboardKey(int var1) {
      return new KeyboardKey(var1);
   }

   @Subscribe
   private void Ņ(EventKeybindPress var1) {
      long var2 = b ^ 31746414114028L;
      long var10001 = -2893551708284880729L;
      Object2ObjectMap var6 = this.getBindRegistry();
      var10001 = -2899737091728100173L;
      ObjectSet var7 = var6.object2ObjectEntrySet();
      var10001 = -2892265995671879782L;
      Stream var8 = var7.stream();
      Predicate var12 = var1x -> {
         long var2x = b ^ 8379711019292L;
         long var10002x = 8804526674303611293L;
         IKey var10001x = (IKey)var1x.getValue();
         var10002x = 8805537175654632352L;
         return var1.doesMatch(var10001x);
      };
      long var10002 = -2891592570649141595L;
      Stream var9 = var8.filter(var12);
      Consumer var13 = var0 -> {
         long var1x = b ^ 49021978505623L;
         long var10001x = -3268945319151909132L;
         IBindable var10000 = (IBindable)var0.getKey();
         var10001x = -3267634869706615579L;
         var10000.onKeybindEvent();
      };
      var10002 = -2893356162227537580L;
      var9.forEach(var13);
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void ɛ(EventKeyboard param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2EDE41.b J
      // 003: ldc2_w 31328696605815
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4664486056252481869
      // 00b: lload 2
      // 00c: invokedynamic Ü (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -4658852007282012361
      // 01b: lload 2
      // 01c: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 4
      // 023: ifnull 065
      // 026: bipush 3
      // 027: bipush 1
      // 028: ishr
      // 029: dup
      // 02a: dup
      // 02b: pop2
      // 02c: if_icmpne 07a
      // 02f: goto 03c
      // 032: ldc2_w -4658595500477514663
      // 035: lload 2
      // 036: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: ldc2_w -4663890305098439612
      // 040: lload 2
      // 041: invokedynamic ä (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w -4658097967525279237
      // 049: lload 2
      // 04a: invokedynamic É (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ldc2_w -4658419280625657733
      // 052: lload 2
      // 053: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: goto 065
      // 05b: ldc2_w -4658595500477514663
      // 05e: lload 2
      // 05f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 4
      // 067: ifnull 085
      // 06a: ifeq 07b
      // 06d: goto 07a
      // 070: ldc2_w -4658595500477514663
      // 073: lload 2
      // 074: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: return
      // 07b: aload 0
      // 07c: ldc2_w -4664138612543419149
      // 07f: lload 2
      // 080: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 4
      // 087: ifnull 0e2
      // 08a: sipush 24679
      // 08d: ldc2_w 4667276322675157395
      // 090: lload 2
      // 091: lxor
      // 092: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_2EDE41.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: if_icmpeq 0e6
      // 09d: goto 0aa
      // 0a0: ldc2_w -4658595500477514663
      // 0a3: lload 2
      // 0a4: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: ldc2_w -4664196692642733961
      // 0ad: lload 2
      // 0ae: invokedynamic Ü (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w -4658158748244569939
      // 0b6: lload 2
      // 0b7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: sipush 16935
      // 0bf: ldc2_w 4799939205853236178
      // 0c2: lload 2
      // 0c3: lxor
      // 0c4: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_2EDE41.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: ldc2_w -4658367529087970490
      // 0cf: lload 2
      // 0d0: invokedynamic Ü (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0e2
      // 0d8: ldc2_w -4658595500477514663
      // 0db: lload 2
      // 0dc: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: ifeq 0e6
      // 0e5: return
      // 0e6: ldc2_w -4663944759367158245
      // 0e9: lload 2
      // 0ea: invokedynamic É (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: new org/rusherhack/client/api/events/internal/EventKeybindPress
      // 0f2: dup
      // 0f3: aload 0
      // 0f4: invokespecial org/rusherhack/client/api/events/internal/EventKeybindPress.<init> (Lorg/rusherhack/client/api/events/client/input/EventKeyboard;)V
      // 0f7: aload 0
      // 0f8: ldc2_w -4663890305098439612
      // 0fb: lload 2
      // 0fc: invokedynamic ä (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -4663653270276328006
      // 104: lload 2
      // 105: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: return
   }

   @Override
   public IKey parseKey(String var1) {
      long var2 = b ^ 130509577729897L;
      long var10001 = -7756148082723107311L;
      return GLFWConstants.fromLabel(var1);
   }

   @Override
   public IKey createMouseKey(int var1) {
      return new MouseKey(var1);
   }

   public C_2EDE41() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2EDE41.b J
      // 003: ldc2_w 57574729444611
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5634076278673911751
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_2EDE41.і ()[Lorg/rusherhack/core/setting/Setting;
      // 011: aload 0
      // 012: dup
      // 013: sipush 6952
      // 016: ldc2_w 4553319247072106813
      // 019: lload 1
      // 01a: lxor
      // 01b: pop2
      // 01c: pop
      // 01d: ldc_w "ehiet"
      // 020: aload 0
      // 021: dup_x1
      // 022: sipush 17347
      // 025: ldc2_w 1789234834601951701
      // 028: lload 1
      // 029: lxor
      // 02a: pop2
      // 02b: pop
      // 02c: ldc_w "binds"
      // 02f: dup
      // 030: aload 0
      // 031: dup_x1
      // 032: invokespecial org/rusherhack/core/bind/BindManagerBase.<init> ()V
      // 035: ldc2_w 5636091640786573120
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast java/lang/String
      // 03e: sipush 14693
      // 041: ldc2_w 3241374414916336500
      // 044: lload 1
      // 045: lxor
      // 046: pop2
      // 047: pop
      // 048: ldc_w "modules"
      // 04b: ldc2_w 5636231868038512398
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/lang/String
      // 054: ldc2_w 5633630224060291719
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: checkcast java/lang/String
      // 05d: checkcast java/lang/String
      // 060: invokestatic org/rusherhack/client/api/config/JsonConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 063: putfield org/rusherhack/client/impl/C_2EDE41.Ӌ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 066: ldc2_w 5636091640786573120
      // 069: lload 1
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast java/lang/String
      // 06f: sipush 23303
      // 072: ldc2_w 608634040262940947
      // 075: lload 1
      // 076: lxor
      // 077: pop2
      // 078: pop
      // 079: ldc_w "macros"
      // 07c: ldc2_w 5636231868038512398
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: checkcast java/lang/String
      // 085: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 088: ldc2_w 5633630224060291719
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/String
      // 091: checkcast java/lang/String
      // 094: invokestatic org/rusherhack/client/api/config/JsonConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 097: putfield org/rusherhack/client/impl/C_2EDE41.η Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 09a: ldc2_w 5636091640786573120
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/String
      // 0a3: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0a6: sipush 5328
      // 0a9: ldc2_w 8655213841955559111
      // 0ac: lload 1
      // 0ad: lxor
      // 0ae: pop2
      // 0af: pop
      // 0b0: ldc_w "other"
      // 0b3: ldc2_w 5636231868038512398
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast java/lang/String
      // 0bc: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0bf: ldc2_w 5633630224060291719
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/String
      // 0c8: checkcast java/lang/String
      // 0cb: invokestatic org/rusherhack/client/api/config/JsonConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 0ce: putfield org/rusherhack/client/impl/C_2EDE41.ћ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 0d1: new org/rusherhack/client/impl/C_0FF289
      // 0d4: aload 0
      // 0d5: dup_x2
      // 0d6: dup
      // 0d7: pop2
      // 0d8: dup
      // 0d9: aload 0
      // 0da: invokespecial org/rusherhack/client/impl/C_0FF289.<init> (Lorg/rusherhack/client/impl/C_2EDE41;)V
      // 0dd: putfield org/rusherhack/client/impl/C_2EDE41.Ժ Lorg/rusherhack/client/impl/C_0FF289;
      // 0e0: new org/rusherhack/client/impl/C_473D90
      // 0e3: aload 0
      // 0e4: dup
      // 0e5: pop2
      // 0e6: dup
      // 0e7: aload 0
      // 0e8: invokespecial org/rusherhack/client/impl/C_473D90.<init> (Lorg/rusherhack/client/impl/C_2EDE41;)V
      // 0eb: putfield org/rusherhack/client/impl/C_2EDE41.Ř Lorg/rusherhack/client/impl/C_473D90;
      // 0ee: new org/rusherhack/client/impl/C_D4F171
      // 0f1: aload 0
      // 0f2: dup
      // 0f3: pop2
      // 0f4: dup
      // 0f5: aload 0
      // 0f6: invokespecial org/rusherhack/client/impl/C_D4F171.<init> (Lorg/rusherhack/client/impl/C_2EDE41;)V
      // 0f9: putfield org/rusherhack/client/impl/C_2EDE41.k Lorg/rusherhack/client/impl/C_D4F171;
      // 0fc: ldc2_w 5634705519294728047
      // 0ff: lload 1
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 105: aload 0
      // 106: ldc2_w 5635869000000805090
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 10f: astore 3
      // 110: ldc2_w 5633793391311405706
      // 113: lload 1
      // 114: pop2
      // 115: pop2
      // 116: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 119: ldc2_w 5634050785797430578
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 122: aload 0
      // 123: dup
      // 124: ldc2_w 5635587852190515398
      // 127: lload 1
      // 128: pop2
      // 129: pop2
      // 12a: getfield org/rusherhack/client/impl/C_2EDE41.Ӌ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 12d: swap
      // 12e: ldc2_w 5633148224929514403
      // 131: lload 1
      // 132: pop2
      // 133: pop2
      // 134: getfield org/rusherhack/client/impl/C_2EDE41.Ժ Lorg/rusherhack/client/impl/C_0FF289;
      // 137: ldc2_w 5633938071777478374
      // 13a: lload 1
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast org/rusherhack/core/serialize/ISerializable
      // 140: checkcast org/rusherhack/client/api/config/Configuration
      // 143: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // 146: ldc2_w 5633793391311405706
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 14f: ldc2_w 5634050785797430578
      // 152: lload 1
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 158: aload 0
      // 159: dup
      // 15a: ldc2_w 5633514164787877286
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: getfield org/rusherhack/client/impl/C_2EDE41.η Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 163: swap
      // 164: ldc2_w 5633344613453038312
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: getfield org/rusherhack/client/impl/C_2EDE41.Ř Lorg/rusherhack/client/impl/C_473D90;
      // 16d: ldc2_w 5633938071777478374
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: checkcast org/rusherhack/core/serialize/ISerializable
      // 176: checkcast org/rusherhack/client/api/config/Configuration
      // 179: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // 17c: ldc2_w 5633793391311405706
      // 17f: lload 1
      // 180: pop2
      // 181: pop2
      // 182: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 185: ldc2_w 5634050785797430578
      // 188: lload 1
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 18e: aload 0
      // 18f: dup
      // 190: ldc2_w 5634618514537783989
      // 193: lload 1
      // 194: pop2
      // 195: pop2
      // 196: getfield org/rusherhack/client/impl/C_2EDE41.ћ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 199: swap
      // 19a: ldc2_w 5634289995362139158
      // 19d: lload 1
      // 19e: pop2
      // 19f: pop2
      // 1a0: getfield org/rusherhack/client/impl/C_2EDE41.k Lorg/rusherhack/client/impl/C_D4F171;
      // 1a3: ldc2_w 5633938071777478374
      // 1a6: lload 1
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast org/rusherhack/core/serialize/ISerializable
      // 1ac: checkcast org/rusherhack/client/api/config/Configuration
      // 1af: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // 1b2: aload 3
      // 1b3: ifnonnull 1ed
      // 1b6: ldc2_w 5634847404502007899
      // 1b9: lload 1
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 1bf: ifeq 1e3
      // 1c2: goto 1d2
      // 1c5: ldc2_w 5633282062373031213
      // 1c8: lload 1
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast net/minecraft/class_151
      // 1ce: invokestatic org/rusherhack/client/impl/C_2EDE41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d1: athrow
      // 1d2: bipush 0
      // 1d3: goto 1e4
      // 1d6: ldc2_w 5633282062373031213
      // 1d9: lload 1
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast net/minecraft/class_151
      // 1df: invokestatic org/rusherhack/client/impl/C_2EDE41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e2: athrow
      // 1e3: bipush 1
      // 1e4: ldc2_w 5634162174543748126
      // 1e7: lload 1
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 1ed: return
   }

   @Subscribe
   private void έ(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_2EDE41.b J
      // 03: ldc2_w 98723174143041
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8606993595253266053
      // 0b: lload 2
      // 0c: invokedynamic Ü (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 8607600363830698862
      // 1b: lload 2
      // 1c: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnull 65
      // 26: bipush 3
      // 27: bipush 5
      // 28: iand
      // 29: dup
      // 2a: dup
      // 2b: pop2
      // 2c: if_icmpne 68
      // 2f: goto 3c
      // 32: ldc2_w 8606130005717628015
      // 35: lload 2
      // 36: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: ldc2_w 8605932908028107128
      // 40: lload 2
      // 41: invokedynamic ä (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w 8605632472060985805
      // 49: lload 2
      // 4a: invokedynamic É (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w 8606306251335716941
      // 52: lload 2
      // 53: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: goto 65
      // 5b: ldc2_w 8606130005717628015
      // 5e: lload 2
      // 5f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ifeq 69
      // 68: return
      // 69: ldc2_w 8606400071582154285
      // 6c: lload 2
      // 6d: invokedynamic É (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: new org/rusherhack/client/api/events/internal/EventKeybindPress
      // 75: dup
      // 76: aload 0
      // 77: invokespecial org/rusherhack/client/api/events/internal/EventKeybindPress.<init> (Lorg/rusherhack/client/api/events/client/input/EventMouse$Key;)V
      // 7a: aload 0
      // 7b: ldc2_w 8605932908028107128
      // 7e: lload 2
      // 7f: invokedynamic ä (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ldc2_w 8606701838541782412
      // 87: lload 2
      // 88: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_2EDE41.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: return
   }

   public static void ȉ(Setting[] var0) {
      ĺ = var0;
   }

   public static Setting[] і() {
      return ĺ;
   }

   static {
      long var20 = b ^ 137638840749302L;
      c();
      Setting[] var10000 = new Setting[2];
      e<"Ü">(var10000, 8054323728981974370L, var20);
      Cipher var11;
      Cipher var24 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var16 = 0;
      String var15 = "Ü\u009eHsÝDÈþ\\s;Î\u009fØ÷\\\u0010U¯¼\u001frc!w\u000bp\u0097#½s;\u001b\u0010ß±|ÎïÏº¾\u0087âsm\u0082zw\u0088";
      int var17 = "Ü\u009eHsÝDÈþ\\s;Î\u009fØ÷\\\u0010U¯¼\u001frc!w\u000bp\u0097#½s;\u001b\u0010ß±|ÎïÏº¾\u0087âsm\u0082zw\u0088".length();
      char var14 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var25 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var34 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     d = var18;
                     e = new String[5];
                     i = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "/®Êð*ö\u0096\u0099<ºh«\u000e1\u0001¼";
                     int var5 = "/®Êð*ö\u0096\u0099<ºh«\u000e1\u0001¼".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var39 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     g = var6;
                     h = new Integer[2];
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "{O\u009e\u00912\u0000\u0080l\u008a~©È=}Á\r\u0010P5\u0017\tþ¦\u0005I\u0003|úz\u009a\u0002Ë\u0017";
                  var17 = "{O\u009e\u00912\u0000\u0080l\u008a~©È=}Á\r\u0010P5\u0017\tþ¦\u0005I\u0003|úz\u009a\u0002Ë\u0017".length();
                  var14 = 16;
                  var23 = -1;
            }

            var25 = var15.substring(++var23, var23 + var14);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19497;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2EDE41", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2EDE41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14013;
      if (h[var3] == null) {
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2EDE41", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         h[var3] = var15;
      }

      return h[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2EDE41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 23;
               case 2 -> 29;
               case 3 -> 49;
               case 4 -> 62;
               case 5 -> 54;
               case 6 -> 47;
               case 7 -> 25;
               case 8 -> 60;
               case 9 -> 21;
               case 10 -> 32;
               case 11 -> 5;
               case 12 -> 45;
               case 13 -> 37;
               case 14 -> 28;
               case 15 -> 13;
               case 16 -> 34;
               case 17 -> 26;
               case 18 -> 50;
               case 19 -> 3;
               case 20 -> 56;
               case 21 -> 11;
               case 22 -> 63;
               case 23 -> 40;
               case 24 -> 8;
               case 25 -> 48;
               case 26 -> 10;
               case 27 -> 16;
               case 28 -> 46;
               case 29 -> 6;
               case 30 -> 61;
               case 31 -> 15;
               case 32 -> 53;
               case 33 -> 27;
               case 34 -> 42;
               case 35 -> 35;
               case 36 -> 51;
               case 37 -> 44;
               case 38 -> 2;
               case 39 -> 57;
               case 40 -> 20;
               case 41 -> 7;
               case 42 -> 9;
               case 43 -> 43;
               case 44 -> 39;
               case 45 -> 14;
               case 46 -> 18;
               case 47 -> 33;
               case 48 -> 0;
               case 49 -> 12;
               case 50 -> 36;
               case 51 -> 4;
               case 52 -> 24;
               case 53 -> 30;
               case 54 -> 1;
               case 55 -> 31;
               case 56 -> 41;
               case 57 -> 52;
               case 58 -> 19;
               case 59 -> 22;
               case 60 -> 58;
               case 61 -> 17;
               case 62 -> 38;
               default -> 55;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      o[0] = "\u007f_Z;i\u0002cEXgs\u0016sF\u0013vt\u0005u\u0003Npo\u0003yCZ;H\u0012dYT{|";
      o[1] = boolean.class;
      p[1] = "java/lang/Boolean";
      o[2] = "\u0019\u00121\u000eD}\u0005\b3R^i\u0015\u000bxCZa\u0013\u000e\"\u000e_e\u0006\fxĠ";
      o[3] = "`[nU\u00024|Al\t\u0018 lB'\u0018\u001c(jG}U\u00111f\u0007j\u0014\u001e'fN'1\u0003.ajf\u0015\u0016(h\\{\u001a\u0004(`G";
      o[4] = "\u007f\u0007}\u0019\u0005_c\u001d\u007fE\u001fKs\u001e4T\u0018Xu[\u007fA\u0012Dd[_A\u0012Dd7oD";
      o[5] = "Y\f\n\b\u0017fR\u0003\u001bGvhY\b\u001f\u001d";
      o[6] = void.class;
      p[6] = "java/lang/Void";
      o[7] = "C6U\"k\u0003_,W~q\u0017O/\u001cou\u001fI*F\"x\u0006EjGxp\u001a_j{x|\u001by0[`j";
      o[8] = "WQ\"\"f5\\^3m\u001b-OY:$";
      o[9] = "\u0018R\u0004`M\u001a\u0004H\u0006<W\u000e\u0014KM-S\u0006\u0012N\u0017`^\u001f\u001e\u000e\u0016'\u0011\u0018\u001eN\u0007!HA I\r*P\u0018!I\u00069w\u000e\u0019D\u000f+M-\u0016S\u0006";
      o[10] = "U6+_I\\|\u000f7EK\u0000f\u001b'F\u0000\u0011a\b!\u0003]\u0017z\u000e-CI\\]\u001f0YG\u001ciA";
      o[11] = "\u0006Dt/3\u0019\u001a^vs)\r\n]=b-\u0005\fXg/О";
      o[12] = "v\u0017\u000f\u0013\u0000&j\r\rO\u001a2z\u000eF^\u001e:|\u000b\u001c\u0013\u001b>i\tFÆ";
      o[13] = "C\u0013rA\u000f\f_\tp\u001d\u0015\u0018O\n;\f\u0011\u0010I\u000faA\u0014\u0014\\\r;Ѥ";
      o[14] = "RITvQdRIC*]kH\u0002C4]~Os\u0011m\r";
      o[15] = "\u001b\u0014\u0003EX\u0017\u0007\u000e\u0001\u0019B\u0003\u0017\rJ\bF\u000b\u0011\b\u0010EC\u000f\u0004\nJԗ";
      o[16] = "f#pB(\u007fz9r\u001e2kj:9\u000f6cl?cB3gy=9ǫ";
      o[17] = "\u00050\u0014<\u0015n\u0019*\u0016`\u000fz\t)]q\u000br\u000f,\u0007<\u0006k\u0003l\u0010}\t}\u0003%]Q\bu\f+\u0014g\u0015z\u001e+\u001c|";
      o[18] = "@j%b3z\\p'>)nLsl/.}J61)3fNt+6$!fK'>(nCq8-#cJ";
      o[19] = "#X#\nl+'E#\u001bq+dJl\fv7>EaQm  In\u000bql\u0005Ng\u001aa6\u0019Iy";
      o[20] = "Z\u0002\u0006y' D\n\u001c6z!B\u0006\u0011u'\u0006D\u0011\u0015yd";
      o[21] = "y9\u0011a!\u0014e#\u0013=;\u0000u X,<\u0013se\u0014&=\u00058\t\u001f!7,w%\u0017(6\u0013T*\u0005*";
      o[22] = "\"w4,md&j4=pdee{*wx?jvwlo!fy-p#\u0004ap<`yyLx3fn?N{)";
      o[23] = ")\u0014@\u0002u87\u001cZM=8-\u0016B\n4#m6Y\r(8.\u0010D";
      o[24] = "\rl\u001de\u0003`\u0013d\u0007*K`\tn\u001fmB{I]\u0019aI|\u0004l\u001fa";
      o[25] = "Z:\u001277\u001a^'\u0012&*\u001a\u001d(]1-\u0006G'Pl6\u0011Y+_6*]|,V':\u0007\u0001\u0001^(<\u0010G\u0003]2}6]:N;";
      o[26] = "\u00063(chl\u001a)*?rx\n*a.uk\fo-$t}G\b\r$t}\b##(";
      o[27] = "&u%\rD\u0007:o'Q^\u0013*ll@Z\u001b,i6\rW\u0002 )'US\u001c=tlJX\u0006,u,BZ\\\fq'MB9,~ JX\u0016\u0019u'PE";
      o[28] = "\u001du5N\f\t\u0001o7\u0012\u0016\u001d\u0011l|\u0003\u0011\u000e\u0017)0\t\u0010\u0018\\l7\u0019P59b+";
      o[29] = "f=iI\u0011\tO\u0004uS\u0013UU\u0010ePXDR\u0003c\u0015\u0005BI\u0005oU\u0011\tn\u0014rO\u001fIZJ";
      o[30] = "\u001b\u0005\u0012k*C\u0007\u001f\u001070W\u0017\u001c[&7D\u0011Y\u00103=X\u0000Y\u0001<(SZ2\u0003 6B";
      o[31] = "]w1UL~Am3\tVjQnx\u0018QyW+3\r[eF+%\u000f_lW+\u0005\u000f_lW";
      o[32] = "I.vs3\rU4t/)\u0019E7?>-\u0011C2es \bOrt+$\u0016R/?>-\u0011C2es(\u0016V)es\u0004\u000eC2e\u0010.\rU95\u0016$\u0001";
      o[33] = int.class;
      p[33] = "java/lang/Integer";
      o[34] = "9\u001486b\t%\u000e:jx\u001d5\rq{|\u00153\b+6q\f?H:nu\u0012\"\u0015q{|\u00153\b+6y\u0012&\u0013+6U\n3\b+Su\u00054\t>jt";
      o[35] = "\u0014ri\u0003d\u000b\u0014r~_h\u0004\u000e9~Ah\u0011\tH.\u001b>W";
      o[36] = "V7e)\u0005)V7ru\t&L|rk\t3K\r 7\\q";
      o[37] = "y$d`j\u0015y$s<f\u001acos\"f\u000fd\u001e#\u007f7";
      o[38] = "d4(2FGx.*n\\Sh-a\u007fX[n(;2UBbh-uZV%-*e\u001auG\u0000\u0018_[\\x2.r@A";
      o[39] = "}L \u0015F)tP'HvҐD\u0013~\u001a\u000f6?Dv\u0011M";
      o[40] = "f{a\u000ek5;(>\u0012\u0004'klG\u0013uH=hmDi&x)y\u0012\u0004";
      o[41] = "~<\u0011\u000e\u007f\u0015c5\u0005]\u0006\u0011v#)\u000bz\u001f|9`\u0006o\u0005zo\u0010\t8@*_";
      o[42] = "(=w\t\nb88r\u000esh+:)6\u001al<9LO\rg5l+J\n7<].\u001dHjh`=\u0019IlQ";
      o[43] = "\rTWvf\fMWO7\u0006LK\u0001]-|V\\\u0006&}~^\f\u0006H8?JZk\u001a$`JU\u001a]*x\t6";
      o[44] = "BKkF\u00180\u0018\u0002)Ztb\u007fF)I\u0010\u007f\u0018C.\u0019\u0019NB\u00056LE)G\u0002fEt";
      o[45] = "\u000e\u001etBO-\u001e\u0018}^>+\u000e\u001c^_X(9\r{_E8\u0019\u0011\u0014P[)Y\u001fpBQ~\u001b`";
      o[46] = "@d5eLi\u0011cs(>\"~?s;Z?\u0019:tkS\u000eC|l>\u000fiF{<7>";
      o[47] = "}ey\u0013/\u001a,i$\u001cO\u0017w\u007fQ\u0005$\u0019\u0010j\"\u000b-\u001e*8!\u00035y,gz\u0011,\bkibRO";
      o[48] = "4\u0010\"m\u000e\u001c=\f%0>и\r\u0016~c\\\u0002l\u0007g7^f";
      o[49] = "%B\rv)er\u000e\u00137\u0013ʯ\u0015O\u00022pz*D\u0005qx\u000b";
      o[50] = "7\u0016V&bYjE\t:\rK:\u0001m?iY:}\b.d\u001e:\u0013MopHW";
      o[51] = "xO`p<4x\u00107\u001eǢ\u0004q\u0017<ph|\"@\u007f&\u00068*O{}w\u007f$W8\u001e";
      o[52] = "\u0017J JAE\u0017\u0000t\u001d!G\u0002F*AMuV\u0007w\u001f!Z\u001fP&FFZU\u0004q&";
      o[53] = "\u0010=\b\u001c\u001f\u001f\u0019!\u000fA/\u0006)2ZB\u0010\u0003O$JGP";
      o[54] = "@+\u0019Ca\u0006\u0011'DL\u0001\u000bL/\u0000Q{eMq\u0016Fk\u000fK*\rP\u0001\bM.\u0003\\bYAs\f<";
      o[55] = "7k\u000e'\u0018099B.%f=/0#T\t6:\b/\u0015y9mM\u007f%";
      o[56] = "e\u0012\t\u0018e~2^\u0017Y_ՖU\u0014W\u0016opnTT\u000e.";
      o[57] = "N\rU\u0004\u0019#G\u0011RY)ЊwR\u000b\u000bP<\f\u0005\u0003\u0000\u0012";
      o[58] = "<\u0017_\u001fU\n<H\bqծ:5O\u0003\u001f\u0001Bf\u0018@Io";
      o[59] = "Em\u000bJ\"\\K?GC\u001f\nO)-_v\nOU\u0012Z'\u001aS'\u0019H\u007fX\"";
      o[60] = "\u0011?Ji\u0018~Q<R(x=M{GY\u001cyTfA8\u001a{Oa;=\u0001}UqI6\u0013%\u0017\u0000\u0007;\u001e8Iq@5\u0006{*";
      o[61] = "F\u0017D#`3\u001a@\u0019a\f*A3\u0010.f,A\u001c0!a+[pA=j0D\u0001\u00063rs'";
      o[62] = "\u000e-<z\b\u0004\u00071;'8ɿ7+`tZ\u001aV:y X~\u000b*af[\u000fL$y%8";
      o[63] = "^O\u0014\u001fy7LXKAD6NZFF!M_@NP$.\u000eL\u0013_D";
      o[64] = "lr\u0003;qRb O2L\u0004f6790\nl,~4%\u0010jz\u000e;rU:J";
      o[65] = "\u0012.5Jn*\u000f'!\u0019\u0017.\u001a1\u001fX~.\u001aM ]/>\u0006?+Ow|w";
      o[66] = "S\u0018\u0015=I\u0007Z\u0004\u0012`yՏjLEc\u0012\u001fZMJ3\u0019";
      o[67] = "}\u007f\u000fG\u0011ke8\u001f\u001dkgx-\u000fh\u0002wt tO\u00040syI\\\u00001u@M\u0013Qeq8\u001eD\u00123\u001f";
      o[68] = "\"Zz\u0005m\u0012+F}X]\u0001\u001bV-\u001d=\u0006!\u0002$\t8hrS8\u00043R&Z,\u0001]";
      o[69] = "%>TM[*74\u0003\u000f$)!9T\u001cXt\f1[\u001aO2\u0006=E\rU\u0015&'9\u001bKq{fC\t\\.%[";
      o[70] = "NBt`ZrEP,\"+mSF%{P\u0000\u0011C%%FnT\u00021s+9\u0014\u0001\"qSjCBt\u001f";
      o[71] = "s``tCDz|g)sŮJl r\u001aC)ucd\u001e";
      o[72] = "/\u001fnm\u0012\u007f&\u0003i0\"κ\u0016@0b[`m\u00178i\u0019";
      o[73] = "\u0012eeCC\u0002\u0014/2^\"\r\u0018biFN?L#8\u0011\u001dh\r%yMB\u0019L&5Q\"\u000e\u001ceh\u0011R\u0001K 8!\u001bVOpgYH\u0001\f&\t";
      o[74] = "8\u0000\u0003cPQ8JW40S-\f\th\\azJW?\u000b68K\u0019cPGyHU\u007f0";
      o[75] = "rhvZ|P%`}\u0018\u0019@2`q_t`/kvBvV2ddB~MH0fB}\u001a/5a\u0012t+usyG(Lpt)N\u0019\u0011-caFbF%h##";
      o[76] = "`\u001f\"(>O7S<i\u0004ϩP\u0012~6{\u001b>E2(:";
      o[77] = "N\u0016o\u0014B{E\u00047V3Qm4\u000bkWp\u0012\u0010&\u0019\\bJR";
      o[78] = "~#\u0017J\u0006\u007fu$TBw:#\"MR\u000b-4\u0006KO\u0019!!MFRH{<?OJ\u0010<N!\u0015[\u0006/67PM\u000f@r/JT\u001415!R\u0017w";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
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
               var12 = j(375996486066709L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(375996486066709L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     o[var4] = var19;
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
               var23 = j(375996486066709L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 198 && var8 != 201 && var8 != 224) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 220) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_2EDE41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
