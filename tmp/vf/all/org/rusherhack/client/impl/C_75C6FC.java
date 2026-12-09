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
import java.util.TreeMap;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.local.LocalAccess;

public final class C_75C6FC implements IConfigManager {
   private final TreeMap<Configuration, ISerializable<?>> ʃ;
   private boolean Ô;
   private final C_E4830C ѹ;
   private static boolean щ;
   private static final long a = C_D10D50.a(9070008678246039323L, -4732501444009196391L, MethodHandles.lookup().lookupClass()).a(232513155831492L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[49];
   private static final String[] f = new String[49];

   @Override
   public boolean saveConfig(Configuration param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_75C6FC.a J
      // 03: ldc2_w 81074729202696
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6554677079894191046
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C6FC.Ë ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: ldc2_w 6554392241181978781
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_75C6FC.ʃ Ljava/util/TreeMap;
      // 21: aload 1
      // 22: ldc2_w 6555921479088366789
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual java/util/TreeMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 2b: checkcast org/rusherhack/core/serialize/ISerializable
      // 2e: dup
      // 2f: astore 0
      // 30: iload 4
      // 32: ifeq 5d
      // 35: ifnonnull 5c
      // 38: goto 48
      // 3b: ldc2_w 6555212244994385905
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: bipush 3
      // 49: bipush 4
      // 4a: iand
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: ireturn
      // 4f: ldc2_w 6555212244994385905
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 0
      // 5d: bipush 3
      // 5e: bipush 2
      // 5f: ishr
      // 60: bipush 1
      // 61: dup
      // 62: pop2
      // 63: ldc2_w 6555053305248045727
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: invokeinterface org/rusherhack/core/serialize/ISerializable.shouldSerialize (Z)Z 2
      // 6e: iload 4
      // 70: ifeq a8
      // 73: ifeq a4
      // 76: goto 86
      // 79: ldc2_w 6555212244994385905
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: aload 1
      // 87: aload 0
      // 88: ldc2_w 6554246464372150959
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast org/rusherhack/core/serialize/ISerializable
      // 91: invokevirtual org/rusherhack/client/api/config/Configuration.write (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 94: goto a4
      // 97: ldc2_w 6555212244994385905
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: checkcast net/minecraft/class_151
      // a0: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a3: athrow
      // a4: bipush 1
      // a5: dup
      // a6: dup
      // a7: pop2
      // a8: ireturn
   }

   @Subscribe(
      priority = 1
   )
   private void կ(EventRusherHack$PostInit var1) {
      long var2 = a ^ 136061285572934L;
      long var10001 = 5744536744736538024L;
      this.load();
   }

   public void ȟ(Configuration param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_75C6FC.a J
      // 03: ldc2_w 46356757184304
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1283059147272511925
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C6FC.я ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 5
      // 19: ifne 64
      // 1c: iload 2
      // 1d: ifeq 4f
      // 20: goto 30
      // 23: ldc2_w 1279208505203109065
      // 26: lload 3
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: aload 1
      // 31: aload 0
      // 32: ldc2_w 1282441429256383716
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: checkcast org/rusherhack/client/api/config/Configuration
      // 3b: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 3e: pop
      // 3f: goto 4f
      // 42: ldc2_w 1279208505203109065
      // 45: lload 3
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: aload 1
      // 50: ldc2_w 1282825031077739429
      // 53: lload 3
      // 54: pop2
      // 55: pop2
      // 56: getfield org/rusherhack/client/impl/C_75C6FC.ʃ Ljava/util/TreeMap;
      // 59: aload 0
      // 5a: ldc2_w 1279402829560917480
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: invokevirtual java/util/TreeMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 63: pop
      // 64: return
   }

   @Override
   public boolean reloadConfig(Configuration param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_75C6FC.a J
      // 03: ldc2_w 57327109503415
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1678041164288927353
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C6FC.Ë ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: ldc2_w 1678326002455559458
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_75C6FC.ʃ Ljava/util/TreeMap;
      // 21: aload 1
      // 22: ldc2_w 1676520240067520890
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual java/util/TreeMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 2b: checkcast org/rusherhack/core/serialize/ISerializable
      // 2e: dup
      // 2f: astore 0
      // 30: iload 4
      // 32: ifeq 5d
      // 35: ifnonnull 5c
      // 38: goto 48
      // 3b: ldc2_w 1677510946445994574
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: bipush 3
      // 49: bipush 2
      // 4a: ishr
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: ireturn
      // 4f: ldc2_w 1677510946445994574
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 0
      // 5d: bipush 3
      // 5e: bipush 2
      // 5f: ishr
      // 60: bipush 1
      // 61: dup
      // 62: pop2
      // 63: ldc2_w 1677388409600939808
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: invokeinterface org/rusherhack/core/serialize/ISerializable.shouldSerialize (Z)Z 2
      // 6e: iload 4
      // 70: ifeq a8
      // 73: ifeq a4
      // 76: goto 86
      // 79: ldc2_w 1677510946445994574
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: aload 1
      // 87: aload 0
      // 88: ldc2_w 1676648907814545776
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast org/rusherhack/core/serialize/ISerializable
      // 91: invokevirtual org/rusherhack/client/api/config/Configuration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 94: goto a4
      // 97: ldc2_w 1677510946445994574
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: checkcast net/minecraft/class_151
      // a0: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a3: athrow
      // a4: bipush 1
      // a5: dup
      // a6: dup
      // a7: pop2
      // a8: ireturn
   }

   public C_75C6FC() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_75C6FC.a J
      // 03: ldc2_w 123611638657498
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: new java/util/TreeMap
      // 0f: aload 0
      // 10: dup_x1
      // 11: dup
      // 12: pop2
      // 13: dup
      // 14: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, org/rusherhack/client/api/config/Configuration.getLoadPriority ()I, (Lorg/rusherhack/client/api/config/Configuration;)I ]
      // 19: ldc2_w -6979152273494970897
      // 1c: lload 1
      // 1d: pop2
      // 1e: pop2
      // 1f: checkcast java/util/function/ToIntFunction
      // 22: invokestatic java/util/Comparator.comparingInt (Ljava/util/function/ToIntFunction;)Ljava/util/Comparator;
      // 25: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/api/config/Configuration.getName ()Ljava/lang/String;, (Lorg/rusherhack/client/api/config/Configuration;)Ljava/lang/String; ]
      // 2a: ldc2_w -6977250073542646680
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: checkcast java/util/function/Function
      // 33: invokeinterface java/util/Comparator.thenComparing (Ljava/util/function/Function;)Ljava/util/Comparator; 2
      // 38: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, java/lang/Object.hashCode ()I, (Lorg/rusherhack/client/api/config/Configuration;)I ]
      // 3d: ldc2_w -6979026854250171924
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast java/util/function/ToIntFunction
      // 46: invokeinterface java/util/Comparator.thenComparingInt (Ljava/util/function/ToIntFunction;)Ljava/util/Comparator; 2
      // 4b: invokespecial java/util/TreeMap.<init> (Ljava/util/Comparator;)V
      // 4e: putfield org/rusherhack/client/impl/C_75C6FC.ʃ Ljava/util/TreeMap;
      // 51: ldc2_w -6979438976281415841
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: invokestatic org/rusherhack/client/impl/C_75C6FC.я ()Z
      // 5a: bipush 5
      // 5b: bipush 3
      // 5c: ishr
      // 5d: aload 0
      // 5e: dup_x1
      // 5f: dup_x1
      // 60: new org/rusherhack/client/impl/C_E4830C
      // 63: aload 0
      // 64: dup
      // 65: pop2
      // 66: dup
      // 67: invokespecial org/rusherhack/client/impl/C_E4830C.<init> ()V
      // 6a: putfield org/rusherhack/client/impl/C_75C6FC.ѹ Lorg/rusherhack/client/impl/C_E4830C;
      // 6d: bipush 1
      // 6e: dup
      // 6f: pop2
      // 70: ldc2_w -6978573414024275475
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: putfield org/rusherhack/client/impl/C_75C6FC.Ô Z
      // 79: ldc2_w -6979093986862238929
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 82: aload 0
      // 83: dup_x2
      // 84: ldc2_w -6978010905301983991
      // 87: lload 1
      // 88: pop2
      // 89: pop2
      // 8a: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 8d: ldc2_w -6977380400683506150
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: getfield org/rusherhack/client/impl/C_75C6FC.ѹ Lorg/rusherhack/client/impl/C_E4830C;
      // 96: aload 0
      // 97: ldc2_w -6977380400683506150
      // 9a: lload 1
      // 9b: pop2
      // 9c: pop2
      // 9d: getfield org/rusherhack/client/impl/C_75C6FC.ѹ Lorg/rusherhack/client/impl/C_E4830C;
      // a0: ldc2_w -6980471661894808281
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: checkcast org/rusherhack/core/serialize/ISerializable
      // a9: checkcast org/rusherhack/client/api/config/Configuration
      // ac: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // af: istore 3
      // b0: iload 3
      // b1: ifeq eb
      // b4: ldc2_w -6978827544081218934
      // b7: lload 1
      // b8: pop2
      // b9: pop2
      // ba: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // bd: ifeq e1
      // c0: goto d0
      // c3: ldc2_w -6977497360476757469
      // c6: lload 1
      // c7: pop2
      // c8: pop2
      // c9: checkcast net/minecraft/class_151
      // cc: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cf: athrow
      // d0: bipush 0
      // d1: goto e2
      // d4: ldc2_w -6977497360476757469
      // d7: lload 1
      // d8: pop2
      // d9: pop2
      // da: checkcast net/minecraft/class_151
      // dd: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e0: athrow
      // e1: bipush 1
      // e2: ldc2_w -6977325976161178760
      // e5: lload 1
      // e6: pop2
      // e7: pop2
      // e8: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // eb: return
   }

   public void Ϯ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_75C6FC.a J
      // 03: ldc2_w 52052678399467
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4965972849160172690
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C6FC.я ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 76
      // 1d: ldc2_w -4965641558147645988
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_75C6FC.Ô Z
      // 26: ifne 47
      // 29: goto 39
      // 2c: ldc2_w -4964184886896851438
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: return
      // 3a: ldc2_w -4964184886896851438
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/impl/C_75C6FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: ldc2_w -4964115616253813966
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 50: sipush 7441
      // 53: ldc2_w 7184115019392729472
      // 56: lload 2
      // 57: lxor
      // 58: pop2
      // 59: pop
      // 5a: ldc_w "<enc:5a67843b>"
      // 5d: ldc2_w -4964996557310719093
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: checkcast java/lang/String
      // 66: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 69: ldc2_w -4964370045464045933
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/String
      // 72: invokevirtual org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 75: aload 1
      // 76: ldc2_w -4965632075925122690
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: getfield org/rusherhack/client/impl/C_75C6FC.ʃ Ljava/util/TreeMap;
      // 7f: iload 0
      // 80: invokedynamic accept (Z)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, org/rusherhack/client/impl/C_75C6FC.lambda$saveAll$0 (ZLorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V, (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V ]
      // 85: ldc2_w -4966027684121502104
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast java/util/function/BiConsumer
      // 8e: invokevirtual java/util/TreeMap.forEach (Ljava/util/function/BiConsumer;)V
      // 91: return
   }

   @Override
   public void registerConfig(Configuration var1, ISerializable<?> var2) {
      long var3 = a ^ 110354826503922L;
      long var10001 = -4030777857210916249L;
      long var10003 = -4031104193030596600L;
      this.ʃ.put(var1, var2);
   }

   public C_E4830C Ȩ() {
      long var1 = a ^ 32326640773016L;
      long var10001 = -3933559522739359656L;
      return this.ѹ;
   }

   @Override
   public void load() {
      long var1 = a ^ 37548757362940L;
      long var10000 = 5047662531096028709L;
      Logger var3 = C_D4316F.Ԥ;
      int var10001 = 5147;
      long var10002 = 2195504635121382812L ^ var1;
      var10002 = 5045049361501165327L;
      String var5 = C_B3684F.ȭ("\\pq{yqw?sp~yyxc1>1");
      var10002 = 5047425564860312452L;
      var3.info(var5);
      long var6 = 5044465470586842217L;
      TreeMap var4 = this.ʃ;
      BiConsumer var7 = Configuration::read;
      var10002 = 5044644354532139903L;
      var4.forEach(var7);
      var10001 = 4 ^ 5;
      int var10003 = 4 ^ 5;
      var10002 = 5044438668942426315L;
      this.Ô = (boolean)var10001;
   }

   @Override
   public void save() {
      long var1 = a ^ 135207403013521L;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = 3129061550068242822L;
      this.Ϯ((boolean)var10001);
   }

   public static void ǐ(boolean var0) {
      щ = var0;
   }

   public static boolean я() {
      return щ;
   }

   public static boolean Ë() {
      boolean var0 = я();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var9 = a ^ 16763087911054L;
      a();
      long var10001 = 1617511919700439756L;
      ǐ(false);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "Ë\u007fÛÅ\u00ad\u00ad2\u0085J¢H;k\u0089\u001bë}\u0083æ\u0001l+aö%(7NÔèÑw\u000bE2_2ã®¶0*\u0083bÔF±~´ý\u008eY±½iÃCyÒò¯]É w\u000bC\u0094Ò\u0092\u001båþ0¾\u000e'\u0019ën\u001d¿\u0094è\u0097xù(V";
      int var6 = "Ë\u007fÛÅ\u00ad\u00ad2\u0085J¢H;k\u0089\u001bë}\u0083æ\u0001l+aö%(7NÔèÑw\u000bE2_2ã®¶0*\u0083bÔF±~´ý\u008eY±½iÃCyÒò¯]É w\u000bC\u0094Ò\u0092\u001båþ0¾\u000e'\u0019ën\u001d¿\u0094è\u0097xù(V"
         .length();
      char var3 = '(';
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var12 = -1;
         var7[var5++] = var14;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new String[2];
            return;
         }

         var3 = var4.charAt(var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26509;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_75C6FC", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_75C6FC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 58;
               case 2 -> 9;
               case 3 -> 33;
               case 4 -> 25;
               case 5 -> 53;
               case 6 -> 59;
               case 7 -> 3;
               case 8 -> 51;
               case 9 -> 60;
               case 10 -> 52;
               case 11 -> 1;
               case 12 -> 57;
               case 13 -> 27;
               case 14 -> 43;
               case 15 -> 26;
               case 16 -> 30;
               case 17 -> 46;
               case 18 -> 55;
               case 19 -> 24;
               case 20 -> 48;
               case 21 -> 17;
               case 22 -> 41;
               case 23 -> 18;
               case 24 -> 63;
               case 25 -> 22;
               case 26 -> 0;
               case 27 -> 12;
               case 28 -> 7;
               case 29 -> 5;
               case 30 -> 50;
               case 31 -> 39;
               case 32 -> 62;
               case 33 -> 20;
               case 34 -> 54;
               case 35 -> 37;
               case 36 -> 56;
               case 37 -> 36;
               case 38 -> 28;
               case 39 -> 2;
               case 40 -> 35;
               case 41 -> 21;
               case 42 -> 10;
               case 43 -> 34;
               case 44 -> 29;
               case 45 -> 13;
               case 46 -> 38;
               case 47 -> 15;
               case 48 -> 4;
               case 49 -> 16;
               case 50 -> 11;
               case 51 -> 14;
               case 52 -> 32;
               case 53 -> 47;
               case 54 -> 6;
               case 55 -> 8;
               case 56 -> 44;
               case 57 -> 61;
               case 58 -> 49;
               case 59 -> 23;
               case 60 -> 31;
               case 61 -> 42;
               case 62 -> 19;
               default -> 45;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = " =W\u0004['<'UXA3,$\u001eIF *aU\\L<;au\\L<;\rEY";
      e[1] = "\u00187+:t\u0018\u00138:u\u0015\u0016\u00183>/";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "pT\u0004OL{n\\\u001e\u0000!awE\u0013\\\u0003zuG";
      e[4] = "ot\u0005\u001cHKq|\u001fS\u0000Kkv\u0007\u0014\tP+A\u001c4\bJC`\u001d\u001e\u0012Wj{";
      e[5] = "p\u0012\u0010X\u0004Zl\b\u0012\u0004\u001eN|\u000bY\u0015\u0019]zN\u0004\u0013\u0002[v\u000e\u0010X%Jk\u0014\u001e\u0018\u0011";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "ep\u0005\u001b\b\u0010yj\u0007G\u0012\u0004iiLV\u0016\fol\u0016\u001b\u0013\bznLÎ";
      e[8] = "VN\u0017G$5VN\u0000\u001b(:L\u0005\u0000\u0005(/KtR\\x";
      e[9] = "Io:BZ\u0016Uu8\u001e@\u0002Evs\u000fD\nCs)BA\u000eVqsȰ";
      e[10] = "^RY8al@ZCw)lZP[0 w\u001auZ7,m]\\A";
      e[11] = "Q$M\u000542M>OY.&]=\u0004H*.[8^\u0005Й";
      e[12] = "\u001f=\u000eIE\u0013\u0003'\f\u0015_\u0007\u0013$G\u0004[\u000f\u0015!\u001dIV\u0016\u0019a\n\bY\u0000\u0019(G$X\b\u0016&\u000e\u0012E\u0007\u0004&\u0006\t";
      e[13] = "\u0004\u0001\u001de]\u001d\u0018\u001b\u001f9G\t\b\u0018T(@\u001a\u000e]\t.]\u0001\n\u001f\u00131JF\" \u001f9F\t\u0007\u001a\u0000*M\u0004\u000e";
      e[14] = "\u0000\u0004W 1W\u001e\fMoKP\u000f\u0000l o";
      e[15] = "SBH\u0003_*OXJ_E>_[\u0001NA6Y^[\u0003D2L\\\u0001_H1XU]\u0003ɀ";
      e[16] = "\u000bUFA\u0016]\u0000ZW\u000ekE\u0013]^G";
      e[17] = "\u0013\u000f#\u0004\u001d8\u000f\u0015!X\u0007,\u001f\u0016jI\u0000?\u0019S(E\b*\u0015\u0013#\u0004#\"\u001b\u001a!X";
      e[18] = "kO\u0013e\u0010[uG\t*X[oM\u0011mQ@/l\fGQ@r[\baL";
      e[19] = "@J\u0016\u0005\u000b\n\\P\u0014Y\u0011\u001eLS_H\u0015\u0016JV\u0005\u0005\u0010\u0012_T_Y\u001c\u0011K]\u0003\u0005\u0558";
      e[20] = "Rd\u0014CkcXh\rUS}V$o\u00069-Z1\u0002\u0007bsVXVUlsR5W\u000e2\u007f;";
      e[21] = "Zz\u0019j1I\u0004vY\u0012(\t\tfIh2\u001e\u000e\u001d\u001bxl\u0015\np\u001a#2\u0019c$^vjL\u001d'Ci5t";
      e[22] = "a0r'\u0007#+#dzhg<#u@Y'm6z$\u0007t5p\u0019y\u0014yhrgz\tf7J";
      e[23] = "\\%\u0002_%KT$\u001bXBƛ0q\u0019]?\u0014@u\u000e\tzwZc[\u001a!\u0007^t\u000f_B";
      e[24] = "*\u001dxn{jpMno\u0017;'\u001ad\u0004}\"{\t`ty5/L\u0003=k>xL}>v!'t";
      e[25] = "\f\u00055n%CRVm(F\\]Xtv*|PEh{\"FOR\t.>BOPvi>HR?5j#UR@rj)H=";
      e[26] = "t \u001es556\"\bqL8HnTu+>0/\u0007'7Qvh\u0003}#)7;QaL";
      e[27] = "?\u0014[@@W{\u0016HY:ԅ\u0000\u0018MPPE0B\u001dFQ";
      e[28] = "J)C%G\u0016\b+U'>ЃvgTsT\u0015\u0006i@3\u0004";
      e[29] = "\rJI(v\u0005\u0007FP>N\u000e\t\u0013U*#t]\u001c\r5'\u0019\\GS9NM\u000eIS=#LU\u0017_T";
      e[30] = "A\u0004sKa\u0015\u0006\u0004fZ\\V\u001b\tec;O\u0003\ryI:E{[gNaWDXs\u0010;*A\u0004sKa\u0015\u0006\u0004fZ\\";
      e[31] = "\u0014?|+QH\u00154tr6ǆ(8fsDMW\u007ffyY\"\u0011xz/\u000e\\\u0012eep6";
      e[32] = "];\u0003Z BW7\u001aL\u0018]S}5OsS4l\u0002VdWRd\u001bEg3\r{\u001c\u001f M\u000ef\u0003@\u0018";
      e[33] = "\u00198 u*\u0002[:6wSС%t*y!\tZ3*s<f";
      e[34] = ",0)\f<On2?\u000eEè\u0010|#\u00007Do;#\n*+";
      e[35] = "`\u0013\u000b<\u0011x\"\u0011\u001d>hx;\n\u0015UQ`8ZA+R}'\u0005y";
      e[36] = "\u0007\u0002\u0013<L\u001fC\u0000\u0000%6ԧ8\\\u000blN\u0003\u0005\u0002\u0007,";
      e[37] = "\u0018AYzPt_ALkm EDQp\u0017*DNh\u007f\u0011K\u0018^Y\"\bzL^L&mqBQJ$R6BD[\u0019";
      e[38] = "=9\u0019\u001e%I3/\u0015\f\u001dɕT>\u0011X`\u0013$:\u0006\f%p>,S\u001f~\u0000:;\u0007Z\u001d";
      e[39] = "Uy},\u0005$\u0012yh=8g\u000ftk\u0004_~\u0017pw.^t.\u007fqO\u0002d\u001f\"h~Vd\n&\ruXk\f$22X~\u001d\u0019";
      e[40] = "\u001apT\u000f1\u0004XrB\rH\u001bO~K-/\u0006HaIfx\u001aMgIX2\t[:&Z0\u0005ToY\u001d0\u000fI\u0000";
      e[41] = "\u0015\u001b\u001c*rj\u0014\u0010\u0014s\u0015ϛ)\u001c\u0006rgoV[\u0006xz\u0000";
      e[42] = "M\u001b\u001e.b\u0012\u000f\u0019\b,\u001bƮqW\u0014\"i\u0019\u000e\u0010\u0014(tvH\u0017\b~#\bK\n\u0017!\u001b";
      e[43] = "dG\u007f)%xnKf?\u001dqp\u0007\u0004lw6l\u0012im,h`{=?\"hd\u0016<d|d\rBnj|``C54p\t";
      e[44] = "'p\r\u0015jxmc\u001bH\u00059mk\u001a\u001f\u0005w-6\u001a\u0011a)~n\\r<:s3^\f?'llf";
      e[45] = "Fy7\f\u0015t\u0004{!\u000elÌz5=\u0000\u001e\u007f\u0005r=\n\u0003";
      e[46] = "Xs-\u0014@,\u001aq;\u00169˃djc\u0006Ep\u0015`o\u001fS";
      e[47] = "a?PY.7#=F[Wε]sZU%<\"4Z_8Sd3F\to-g.YVW";
      e[48] = ".C1\t\u0018<lA'\u000ba\"\u007f\\\"\u001b\u001d5hx$\u0006\u000f9}3s\u001a\n?}\r9\t\u001cb\u0012\u0002y\\\u001d;v\\*\u0004[X+O'YY&(R8\u0006a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(133180525069862L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(133180525069862L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     e[var4] = var19;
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
               var23 = b(133180525069862L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'E' && var8 != 'D' && var8 != 'A') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_75C6FC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
