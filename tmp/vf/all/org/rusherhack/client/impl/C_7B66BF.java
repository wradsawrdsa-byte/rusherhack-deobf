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
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;
import net.minecraft.class_640;
import net.minecraft.class_8685;
import org.rusherhack.client.C_A49CA6;
import org.rusherhack.client.C_C4ACF3;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.impl.events.game.C_517463;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class C_7B66BF {
   private Module_03F45A Ѫ;
   private final HashMap<Integer, C_A49CA6> ѻ;
   private final HashMap<class_640, class_8685> ĕ;
   private final HashMap<UUID, Integer> Ԁ;
   private final Timer ґ;
   private static int[] Ǜ;
   private static final long a = C_D10D50.a(-1595720131028037256L, 2481844493076532187L, MethodHandles.lookup().lookupClass()).a(250819516047845L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[119];
   private static final String[] g = new String[119];

   @Subscribe
   private void Ğ(C_517463 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7B66BF.a J
      // 003: ldc2_w 156009616284
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9079349364270696117
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_7B66BF.ɝ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 9079440119526033500
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_7B66BF.Ѫ Lorg/rusherhack/client/impl/Module_03F45A;
      // 021: ldc2_w 9083394494091708737
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 02a: ifne 03b
      // 02d: return
      // 02e: ldc2_w 9080992560805508355
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: checkcast java/lang/Throwable
      // 037: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03a: athrow
      // 03b: aload 1
      // 03c: dup
      // 03d: ldc2_w 9082137522494979512
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/impl/events/game/C_517463.ʬ ()Lnet/minecraft/class_640;
      // 046: astore 5
      // 048: ldc2_w 9087553037788231333
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/impl/events/game/C_517463.Ѹ ()Lnet/minecraft/class_8685;
      // 051: astore 0
      // 052: aload 6
      // 054: aload 4
      // 056: ifnull 0eb
      // 059: ldc2_w 9083563890479676243
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield org/rusherhack/client/impl/C_7B66BF.ĕ Ljava/util/HashMap;
      // 062: aload 5
      // 064: ldc2_w 9081277654145050060
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 06d: ifeq 0e9
      // 070: goto 080
      // 073: ldc2_w 9080992560805508355
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/Throwable
      // 07c: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07f: athrow
      // 080: aload 6
      // 082: aload 4
      // 084: ifnull 0eb
      // 087: goto 097
      // 08a: ldc2_w 9080992560805508355
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/Throwable
      // 093: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 096: athrow
      // 097: ldc2_w 9083563890479676243
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/C_7B66BF.ĕ Ljava/util/HashMap;
      // 0a0: aload 5
      // 0a2: ldc2_w 9081222365112864456
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ab: checkcast net/minecraft/class_8685
      // 0ae: dup
      // 0af: astore 7
      // 0b1: ldc2_w 9082315230831173653
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokevirtual net/minecraft/class_8685.comp_1626 ()Lnet/minecraft/class_12079$class_12081;
      // 0ba: aload 0
      // 0bb: ldc2_w 9082315230831173653
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual net/minecraft/class_8685.comp_1626 ()Lnet/minecraft/class_12079$class_12081;
      // 0c4: invokeinterface net/minecraft/class_12079$class_12081.equals (Ljava/lang/Object;)Z 2
      // 0c9: ifeq 0e9
      // 0cc: aload 1
      // 0cd: aload 7
      // 0cf: ldc2_w 9087216274098136188
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_8685
      // 0d8: invokevirtual org/rusherhack/client/impl/events/game/C_517463.Ǌ (Lnet/minecraft/class_8685;)V
      // 0db: return
      // 0dc: ldc2_w 9080992560805508355
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast java/lang/Throwable
      // 0e5: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e8: athrow
      // 0e9: aload 6
      // 0eb: aload 5
      // 0ed: ldc2_w 9083698034542978762
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 0f6: ldc2_w 9081827968296633541
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual com/mojang/authlib/GameProfile.id ()Ljava/util/UUID;
      // 0ff: ldc2_w 9080897681674789477
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast java/util/UUID
      // 108: invokevirtual org/rusherhack/client/impl/C_7B66BF.ƅ (Ljava/util/UUID;)Lnet/minecraft/class_2960;
      // 10b: dup
      // 10c: astore 7
      // 10e: aload 4
      // 110: ifnull 186
      // 113: ifnull 187
      // 116: goto 126
      // 119: ldc2_w 9080992560805508355
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/Throwable
      // 122: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 125: athrow
      // 126: new net/minecraft/class_8685
      // 129: dup
      // 12a: aload 0
      // 12b: ldc2_w 9082315230831173653
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual net/minecraft/class_8685.comp_1626 ()Lnet/minecraft/class_12079$class_12081;
      // 134: new org/rusherhack/client/impl/C_53E5F2
      // 137: dup
      // 138: aload 6
      // 13a: aload 7
      // 13c: invokespecial org/rusherhack/client/impl/C_53E5F2.<init> (Lorg/rusherhack/client/impl/C_7B66BF;Lnet/minecraft/class_2960;)V
      // 13f: aload 0
      // 140: ldc2_w 9079719850347370102
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual net/minecraft/class_8685.comp_1628 ()Lnet/minecraft/class_12079$class_12081;
      // 149: aload 0
      // 14a: ldc2_w 9082371604115760588
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual net/minecraft/class_8685.comp_1629 ()Lnet/minecraft/class_7920;
      // 153: aload 0
      // 154: ldc2_w 9081324066745372260
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: invokevirtual net/minecraft/class_8685.comp_1630 ()Z
      // 15d: invokespecial net/minecraft/class_8685.<init> (Lnet/minecraft/class_12079$class_12081;Lnet/minecraft/class_12079$class_12081;Lnet/minecraft/class_12079$class_12081;Lnet/minecraft/class_7920;Z)V
      // 160: astore 0
      // 161: aload 6
      // 163: ldc2_w 9083563890479676243
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: getfield org/rusherhack/client/impl/C_7B66BF.ĕ Ljava/util/HashMap;
      // 16c: aload 5
      // 16e: aload 0
      // 16f: ldc2_w 9082172573068197282
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 178: aload 1
      // 179: aload 0
      // 17a: ldc2_w 9087216274098136188
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_8685
      // 183: invokevirtual org/rusherhack/client/impl/events/game/C_517463.Ǌ (Lnet/minecraft/class_8685;)V
      // 186: pop
      // 187: return
   }

   @Subscribe
   private void ͺ(EventRusherHack$PostInit var1) {
      long var2 = a ^ 57316912320887L;
      long var10001 = 9002197275291599621L;
      long var10002 = 9002541982202833605L;
      C_C0940A var4 = C_D4316F.π.Ū();
      long var10003 = 9002262972341122364L;
      Module_03F45A var5 = var4.Ɏ(Module_03F45A.class);
      var10002 = 9001449541136845495L;
      this.Ѫ = var5;
   }

   public void Ә() {
      long var1 = a ^ 56354788947709L;
      long var10000 = -7250510243829200380L;
      ExecutorService var3 = C_C4ACF3.Ò;
      Runnable var10001 = () -> {
      };
      long var10002 = -7242697087946677558L;
      var3.submit(var10001);
   }

   @Subscribe
   private void ƨ(EventLoadWorld param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7B66BF.a J
      // 03: ldc2_w 45291161787702
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5716619127443961825
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7B66BF.ɝ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -5716598746041661706
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_7B66BF.Ѫ Lorg/rusherhack/client/impl/Module_03F45A;
      // 21: ldc2_w -5718276027614328853
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 2a: aload 4
      // 2c: ifnull 90
      // 2f: ifeq c0
      // 32: goto 42
      // 35: ldc2_w -5716189929160098903
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast java/lang/Throwable
      // 3e: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 41: athrow
      // 42: aload 1
      // 43: ldc2_w -5718853327171155291
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/client/impl/C_7B66BF.ґ Lorg/rusherhack/core/utils/Timer;
      // 4c: aload 4
      // 4e: ifnull b7
      // 51: goto 61
      // 54: ldc2_w -5716189929160098903
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast java/lang/Throwable
      // 5d: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 60: athrow
      // 61: ldc2_w -5718194964042569804
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: getstatic java/util/concurrent/TimeUnit.MINUTES Ljava/util/concurrent/TimeUnit;
      // 6a: getstatic org/rusherhack/client/impl/C_7B66BF.e J
      // 6d: ldc2_w -5716964829211403107
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 76: l2d
      // 77: ldc2_w -5717292670406012475
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 80: goto 90
      // 83: ldc2_w -5716189929160098903
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast java/lang/Throwable
      // 8c: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8f: athrow
      // 90: ifeq c0
      // 93: aload 1
      // 94: dup
      // 95: ldc2_w -5718749754331267222
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: invokevirtual org/rusherhack/client/impl/C_7B66BF.Ә ()V
      // 9e: ldc2_w -5718853327171155291
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: getfield org/rusherhack/client/impl/C_7B66BF.ґ Lorg/rusherhack/core/utils/Timer;
      // a7: goto b7
      // aa: ldc2_w -5716189929160098903
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: checkcast java/lang/Throwable
      // b3: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b6: athrow
      // b7: ldc2_w -5718623731991091861
      // ba: lload 2
      // bb: pop2
      // bc: pop2
      // bd: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // c0: return
   }

   public C_7B66BF() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7B66BF.a J
      // 03: ldc2_w 51315852804714
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3456084642213287747
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7B66BF.ɝ ()[I
      // 11: aconst_null
      // 12: aload 0
      // 13: dup_x1
      // 14: dup_x2
      // 15: aload 0
      // 16: dup
      // 17: dup_x1
      // 18: invokespecial java/lang/Object.<init> ()V
      // 1b: new java/util/HashMap
      // 1e: aload 0
      // 1f: dup_x2
      // 20: dup
      // 21: pop2
      // 22: dup
      // 23: invokespecial java/util/HashMap.<init> ()V
      // 26: putfield org/rusherhack/client/impl/C_7B66BF.Ԁ Ljava/util/HashMap;
      // 29: new java/util/HashMap
      // 2c: aload 0
      // 2d: dup
      // 2e: pop2
      // 2f: dup
      // 30: invokespecial java/util/HashMap.<init> ()V
      // 33: putfield org/rusherhack/client/impl/C_7B66BF.ĕ Ljava/util/HashMap;
      // 36: new java/util/HashMap
      // 39: aload 0
      // 3a: dup
      // 3b: pop2
      // 3c: dup
      // 3d: invokespecial java/util/HashMap.<init> ()V
      // 40: putfield org/rusherhack/client/impl/C_7B66BF.ѻ Ljava/util/HashMap;
      // 43: new org/rusherhack/core/utils/Timer
      // 46: aload 0
      // 47: dup
      // 48: pop2
      // 49: dup
      // 4a: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 4d: putfield org/rusherhack/client/impl/C_7B66BF.ґ Lorg/rusherhack/core/utils/Timer;
      // 50: ldc2_w 3456099438262475178
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: putfield org/rusherhack/client/impl/C_7B66BF.Ѫ Lorg/rusherhack/client/impl/Module_03F45A;
      // 59: ldc2_w 3456226854225815050
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 62: aload 0
      // 63: ldc2_w 3453056519994098161
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 6c: ldc2_w 3458462143845425206
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/impl/C_7B66BF.Ә ()V
      // 75: astore 3
      // 76: aload 3
      // 77: ifnonnull b1
      // 7a: ldc2_w 3456342305988250221
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 83: ifeq a7
      // 86: goto 96
      // 89: ldc2_w 3454265386446267637
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast java/lang/Throwable
      // 92: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 95: athrow
      // 96: bipush 0
      // 97: goto a8
      // 9a: ldc2_w 3454265386446267637
      // 9d: lload 1
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast java/lang/Throwable
      // a3: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a6: athrow
      // a7: bipush 1
      // a8: ldc2_w 3455687709049605058
      // ab: lload 1
      // ac: pop2
      // ad: pop2
      // ae: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // b1: return
   }

   public class_2960 ƅ(UUID param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7B66BF.a J
      // 003: ldc2_w 20108635951682
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -9492866439477397
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_7B66BF.ɝ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -10513698205252135
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_7B66BF.Ԁ Ljava/util/HashMap;
      // 021: aload 0
      // 022: ldc2_w -10907684417199086
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 02b: aload 4
      // 02d: ifnull 072
      // 030: ifne 052
      // 033: goto 043
      // 036: ldc2_w -11196381528492835
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast java/lang/Throwable
      // 03f: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 042: athrow
      // 043: aconst_null
      // 044: areturn
      // 045: ldc2_w -11196381528492835
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast java/lang/Throwable
      // 04e: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 051: athrow
      // 052: aload 1
      // 053: ldc2_w -10513698205252135
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: getfield org/rusherhack/client/impl/C_7B66BF.Ԁ Ljava/util/HashMap;
      // 05c: aload 0
      // 05d: ldc2_w -11001928832184554
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 066: checkcast java/lang/Integer
      // 069: ldc2_w -11681452649763269
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual java/lang/Integer.intValue ()I
      // 072: istore 0
      // 073: aload 1
      // 074: ldc2_w -13182719445714324
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: getfield org/rusherhack/client/impl/C_7B66BF.ѻ Ljava/util/HashMap;
      // 07d: iload 0
      // 07e: ldc2_w -17111942394931903
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: aload 4
      // 089: ifnull 104
      // 08c: ldc2_w -10907684417199086
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 095: ifne 0f0
      // 098: goto 0a8
      // 09b: ldc2_w -11196381528492835
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/lang/Throwable
      // 0a4: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a7: athrow
      // 0a8: new org/rusherhack/client/C_A49CA6
      // 0ab: dup
      // 0ac: invokespecial org/rusherhack/client/C_A49CA6.<init> ()V
      // 0af: astore 5
      // 0b1: aload 1
      // 0b2: ldc2_w -13182719445714324
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: getfield org/rusherhack/client/impl/C_7B66BF.ѻ Ljava/util/HashMap;
      // 0bb: iload 0
      // 0bc: ldc2_w -17111942394931903
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c5: aload 5
      // 0c7: ldc2_w -12303843069395844
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0d0: pop
      // 0d1: ldc2_w -9532413976924485
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getstatic org/rusherhack/client/C_C4ACF3.Ò Ljava/util/concurrent/ExecutorService;
      // 0da: iload 0
      // 0db: aload 5
      // 0dd: invokedynamic run (ILorg/rusherhack/client/C_A49CA6;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_7B66BF.lambda$getCapeTexture$1 (ILorg/rusherhack/client/C_A49CA6;)V, ()V ]
      // 0e2: ldc2_w -10817388239255210
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/Runnable
      // 0eb: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 0f0: aload 1
      // 0f1: ldc2_w -13182719445714324
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/impl/C_7B66BF.ѻ Ljava/util/HashMap;
      // 0fa: iload 0
      // 0fb: ldc2_w -17111942394931903
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 104: ldc2_w -11001928832184554
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 10d: checkcast org/rusherhack/client/C_A49CA6
      // 110: dup
      // 111: astore 5
      // 113: aload 4
      // 115: ifnull 13c
      // 118: ifnonnull 13a
      // 11b: goto 12b
      // 11e: ldc2_w -11196381528492835
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/Throwable
      // 127: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12a: athrow
      // 12b: aconst_null
      // 12c: areturn
      // 12d: ldc2_w -11196381528492835
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast java/lang/Throwable
      // 136: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 139: athrow
      // 13a: aload 5
      // 13c: ldc2_w -9853025875578108
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual org/rusherhack/client/C_A49CA6.и ()Lnet/minecraft/class_2960;
      // 145: ldc2_w -9189848013186491
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 14e: ifeq 16d
      // 151: bipush 4
      // 152: newarray 10
      // 154: ldc2_w -12011001408026828
      // 157: lload 2
      // 158: invokedynamic i (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7B66BF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: goto 16d
      // 160: ldc2_w -11196381528492835
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: checkcast java/lang/Throwable
      // 169: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16c: athrow
      // 16d: areturn
   }

   public static String Ӿ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7B66BF.a J
      // 03: ldc2_w 64544466640906
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 1
      // 10: ishr
      // 11: ixor
      // 12: bipush 5
      // 13: bipush 4
      // 14: ishl
      // 15: bipush 2
      // 16: bipush 5
      // 17: ixor
      // 18: ixor
      // 19: bipush 4
      // 1a: dup
      // 1b: ishl
      // 1c: bipush 2
      // 1d: bipush 5
      // 1e: ixor
      // 1f: ixor
      // 20: aload 5
      // 22: checkcast java/lang/String
      // 25: dup
      // 26: astore 5
      // 28: ldc2_w 977806802779571166
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/String.length ()I
      // 31: dup
      // 32: newarray 5
      // 34: bipush 1
      // 35: dup
      // 36: pop2
      // 37: swap
      // 38: bipush 2
      // 39: bipush 3
      // 3a: ixor
      // 3b: isub
      // 3c: dup_x2
      // 3d: istore 0
      // 3e: astore 3
      // 3f: istore 6
      // 41: dup_x2
      // 42: pop
      // 43: istore 4
      // 45: pop
      // 46: iflt 9a
      // 49: aload 3
      // 4a: aload 5
      // 4c: iload 0
      // 4d: dup_x1
      // 4e: ldc2_w 975832625243269542
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual java/lang/String.charAt (I)C
      // 57: iinc 0 -1
      // 5a: iload 4
      // 5c: ixor
      // 5d: i2c
      // 5e: castore
      // 5f: iload 0
      // 60: iflt 9a
      // 63: goto 73
      // 66: ldc2_w 977298751291033237
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast java/lang/Throwable
      // 6f: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 72: athrow
      // 73: aload 3
      // 74: aload 5
      // 76: iload 0
      // 77: iinc 0 -1
      // 7a: dup_x1
      // 7b: ldc2_w 975832625243269542
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual java/lang/String.charAt (I)C
      // 84: iload 6
      // 86: ixor
      // 87: i2c
      // 88: castore
      // 89: iload 0
      // 8a: goto 46
      // 8d: ldc2_w 977298751291033237
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/lang/Throwable
      // 96: invokestatic org/rusherhack/client/impl/C_7B66BF.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 99: athrow
      // 9a: new java/lang/String
      // 9d: dup
      // 9e: aload 3
      // 9f: invokespecial java/lang/String.<init> ([C)V
      // a2: areturn
   }

   public static void z(int[] var0) {
      Ǜ = var0;
   }

   public static int[] ɝ() {
      return Ǜ;
   }

   static {
      long var14 = a ^ 30260317808451L;
      a();
      int[] var10000 = new int[1];
      b<"i">(var10000, -3831334292482837963L, var14);
      Cipher var5;
      Cipher var18 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var18.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[5];
      int var10 = 0;
      String var9 = "\u0087\u0012\u009bö\u0019Y¬#BB+»\u0095\u0018/ê\u0080\u0098z\u0085¢\u009dýãPÃ\u009e~c@]\u009cÝ\u0083ÖBp\u0080ÛNçV&E\u0014!Ù¨må0*±G\u0083W@»\u0082ú1\u009fÑ)¼k¹¥1?\u0094`B\u0083ZOLº\u0015Ãÿ\u009c¦¶A\"ù\u0083à\u0005ê\b\u0086\u0097ôt\u001e°\u0019}£è¢I\u0019S±§\u0018O\u0093m\u0088\u0013Nf¼vÔ\u0097õ8FêE\u008a\fÞ0Â©I\u0000\u0093Ód*\u0018\u0011}èBU:§<>sN\r\u001f\u0010\f\u0016VX\u0000Ð\u0086Ë5áAéÇL GÙw\u009fS\u0097>\u0019Áòl";
      int var11 = "\u0087\u0012\u009bö\u0019Y¬#BB+»\u0095\u0018/ê\u0080\u0098z\u0085¢\u009dýãPÃ\u009e~c@]\u009cÝ\u0083ÖBp\u0080ÛNçV&E\u0014!Ù¨må0*±G\u0083W@»\u0082ú1\u009fÑ)¼k¹¥1?\u0094`B\u0083ZOLº\u0015Ãÿ\u009c¦¶A\"ù\u0083à\u0005ê\b\u0086\u0097ôt\u001e°\u0019}£è¢I\u0019S±§\u0018O\u0093m\u0088\u0013Nf¼vÔ\u0097õ8FêE\u008a\fÞ0Â©I\u0000\u0093Ód*\u0018\u0011}èBU:§<>sN\r\u001f\u0010\f\u0016VX\u0000Ð\u0086Ë5áAéÇL GÙw\u009fS\u0097>\u0019Áòl"
         .length();
      char var8 = '8';
      int var17 = -1;

      label37:
      while (true) {
         String var19 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var19.getBytes("ISO-8859-1"));
            String var27 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new String[5];
                     Cipher var0;
                     Cipher var21 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var21.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4432953488485368450L;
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
                     e = var31;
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

                  var9 = "rì¶O;É\u0006â\u0015Þ¡\"Êj@çtAU\u009f/ã\u001aÒÓãéÚ@x\u0019D]^à\u009cAs\u0092Ð?ÉxÃ¸lF\u0099ú\u0093ìR\u0000\u008cÿT8\u0098Qóª\u0004\u009e®UäÀ÷Ø\u001a\tù°\u0014È\u000eÕ\u009bhÏHÓm\u0091³®Hwýç\u0006\u009bP§\u009dø¾2¨\u0091É\u0083ÁøqÃÇÂ½ÈgéæÐ\u001fÍy §\u0089\u008bês\u0087iü«öõVEL\u009d\u001d ¸b\u008fNé*\u0085ñ½,\u0089½\u0081Oà'\u008d\u0007";
                  var11 = "rì¶O;É\u0006â\u0015Þ¡\"Êj@çtAU\u009f/ã\u001aÒÓãéÚ@x\u0019D]^à\u009cAs\u0092Ð?ÉxÃ¸lF\u0099ú\u0093ìR\u0000\u008cÿT8\u0098Qóª\u0004\u009e®UäÀ÷Ø\u001a\tù°\u0014È\u000eÕ\u009bhÏHÓm\u0091³®Hwýç\u0006\u009bP§\u009dø¾2¨\u0091É\u0083ÁøqÃÇÂ½ÈgéæÐ\u001fÍy §\u0089\u008bês\u0087iü«öõVEL\u009d\u001d ¸b\u008fNé*\u0085ñ½,\u0089½\u0081Oà'\u008d\u0007"
                     .length();
                  var8 = 'P';
                  var17 = -1;
            }

            var19 = var9.substring(++var17, var17 + var8);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6912;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_7B66BF", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7B66BF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 24;
               case 1 -> 34;
               case 2 -> 32;
               case 3 -> 12;
               case 4 -> 3;
               case 5 -> 20;
               case 6 -> 17;
               case 7 -> 47;
               case 8 -> 51;
               case 9 -> 15;
               case 10 -> 63;
               case 11 -> 18;
               case 12 -> 16;
               case 13 -> 62;
               case 14 -> 25;
               case 15 -> 19;
               case 16 -> 29;
               case 17 -> 58;
               case 18 -> 26;
               case 19 -> 38;
               case 20 -> 6;
               case 21 -> 35;
               case 22 -> 28;
               case 23 -> 43;
               case 24 -> 56;
               case 25 -> 22;
               case 26 -> 11;
               case 27 -> 46;
               case 28 -> 27;
               case 29 -> 10;
               case 30 -> 40;
               case 31 -> 49;
               case 32 -> 44;
               case 33 -> 45;
               case 34 -> 9;
               case 35 -> 0;
               case 36 -> 7;
               case 37 -> 41;
               case 38 -> 2;
               case 39 -> 23;
               case 40 -> 53;
               case 41 -> 52;
               case 42 -> 14;
               case 43 -> 5;
               case 44 -> 42;
               case 45 -> 13;
               case 46 -> 48;
               case 47 -> 33;
               case 48 -> 50;
               case 49 -> 59;
               case 50 -> 61;
               case 51 -> 8;
               case 52 -> 30;
               case 53 -> 57;
               case 54 -> 60;
               case 55 -> 31;
               case 56 -> 36;
               case 57 -> 21;
               case 58 -> 1;
               case 59 -> 37;
               case 60 -> 54;
               case 61 -> 55;
               case 62 -> 39;
               default -> 4;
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

   private static void a() {
      f[0] = "\f\u001cOl\u0007h\u0007\u0013^#zp\u0014\u0014Wj";
      f[1] = "L0B\u0005O-9\u0010I\n^bD\bZ\rW+,";
      f[2] = "\\\"r{\u001cHW-c4{JB&c\u007f@";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "\u0001\u0002WF_\u0006\u001d\u0018U\u001aE\u0012\r\u001b\u001e\u000bA\u001a\u000b\u001eDFL\u0003\u0007^E\u001cD\u001f\u001d^y\u0006]\u0006\u001a2E\u0001A\u0017\u000b\u0002";
      f[5] = "^\u0012Z\fPh@\u001a@C+H}7";
      f[6] = "nc5u:nry7) zbz|8$rd\u007f&u!vq}|ϲ";
      f[7] = ";R}-\u0002~'H\u007fq\u0018j7K4`\u001cb1Nn-Я";
      f[8] = "\u0011<5T\u000eP\r&7\b\u0014D\u001d%|\u0019\u0013W\u001b`>\u0015\u001bB\u0017 5T0J\u0019)7\b";
      f[9] = "nmOs0!rwM/*5bt\u0006>-&d1D2%3hqOs\u000b\u0018nx";
      f[10] = "_y\u0014A\u0002\"*Y\u001fN\u0013mKW\u0014E\u00177?";
      f[11] = void.class;
      g[11] = "java/lang/Void";
      f[12] = "pqy?)\u0006{~hpS\u0002h\u007fx?e\u0006\u007f";
      f[13] = "P-^8W]N%Dw1II$e8\t";
      f[14] = "4\u0007\u0000*|K?\b\u0011e\u001dE4\u0003\u0015?";
      f[15] = "CHPw_\u000f]@J8\u0012\u0015GJSd\u0003\u001fG]\bS\t\u001fJ\\Ry\u0003)L[P\u007f\u0012\u001f";
      f[16] = "6\u0011\u0018J2\u001c=\u001e\t\u0005N\u00052\u001e\u000fIp\u0015";
      f[17] = "\u0005{\u0000\u000e\u0000,\u001bs\u001aAM6\u0001y\u0003\u001d\\<\u0001nX)[-\u001ah\u0013";
      f[18] = "(|`Rc\f4fb\u000ey\u0018$e)\u001f}\u0010\"`sRŅ";
      f[19] = ".\u0015d\u0018SU2\u000ffDIA\"\f-UMI$\tw\u0018HM1\u000b-ʷ";
      f[20] = "N~9;>\u0005Eq(tS\u0005El<";
      f[21] = "A\fQ)s\"]\u0016Sui6M\u0015\u0018dn%KPPb`#[\fS)H\u0011K\u001fBrs2";
      f[22] = "1>\u001b+\"*-$\u0019w8>='Rf<6;\"\b+92. RÄ";
      f[23] = "-Xcn\u000eS1Ba2\u0014G!A*#\u0010O'Dpn\u0015K2F*\u0381";
      f[24] = "\u0004[o\"d,\u0018Am~~8\bB&oy+\u000e\u0007{ib-\u0002Go\"E<\u001f]abq";
      f[25] = boolean.class;
      g[25] = "java/lang/Boolean";
      f[26] = "\u00036\u007fDbc\u001f,}\u0018xw\u000f/6\t\u007fd\tj}\u001cux\u0018j]\u001cux\u0018\u0006m\u0019";
      f[27] = "w\u0013";
      f[28] = "\u0019\u001dh]7L\u0016\b0iKk";
      f[29] = ";Z1#\u0001\f;Z&\u007f\r\u0003!\u0011&a\r\u0016&`t=]T";
      f[30] = "PY$M5~U\u0016\u001bBkbNk&^~vW";
      f[31] = "\u0018\u0005X2*\u0003\u0004\u001fZn0\u0017\u0014\u001c\u0011\u007f4\u001f\u0012\u0019K29\u0006\u001eYmi+\u001e\u0012\u0005w};\u001d6'v";
      f[32] = "\u0018\u0004l n'\u0004\u001en|t3\u0014\u001d%mp;\u0012\u0018\u007f }\"\u001eX~zu>\u0004X\\k~\u0007\u0003\u001fg}";
      f[33] = "Np66zZAen? @T?\b# Dvt3';ZWtd\u0015;P]Y!90XAc";
      f[34] = "\u0007D;\u001d!\u0015\bQc\u0014{\u000f\u001d\u000b\u0005\b{\u000b?@>\f`\u0015\u001e@";
      f[35] = "\rg]\b_P\u0002r\u0005\u0001\u0005J\u0017(c\u001d\u0005N5cX\u0019\u001eP\u0014c\u000f+\u001eZ\u001eNJ\u0007\u0015R\u0002tX";
      f[36] = "RVd|f\u007f[Xg5%qDMa>br\u001f~h?n@CVo;gu";
      f[37] = "\u0013\u0013,\u001e;\"\u000f\t.B!6\u001f\neS%>\u0019\u000f?\u001e :\f\reU?2\u0012\u00158\u001e.6\u0011\u0004eʺ";
      f[38] = "Q[xDbbQ[o\u0018nmK\u0010o\u0006nxLa4\\7>";
      f[39] = "@.{-Ey@.lqIvZeloIc]\u001497\u0018";
      f[40] = "mo{-0\tmolq<\u0006w$lo<\u0013pU>1mW:.lo<\u0013pU>1mX2";
      f[41] = "f0\u0000p+Qf0\u0017,'^|{\u00172'K{\nCgt\b";
      f[42] = "\\ubk\u001eb@o`7\u0004vPl+&\u0000~Viqk\rgZ)c \rcFu`k\u0001xWri BC\\`b)\tvQk`\b\u0003sFk`";
      f[43] = "{q|\"GR{qk~K]a:k`KHfK:5\u001c\u000b";
      f[44] = "W\u0013";
      f[45] = "\u001cc\u0004U!\u001a\u0000y\u0006\t;\u000e\u0010zM\u0018<\u001d\u0016?\u0016\u000f:\u0003\u0000?7\u0012>\n\u0001";
      f[46] = double.class;
      g[46] = "java/lang/Double";
      f[47] = "zK\u0017HE_dC\r\u0007\bE~I\u0014[\u0019O~^O}\u0002Gu\u007f\u000f@\u001f";
      f[48] = long.class;
      g[48] = "java/lang/Long";
      f[49] = "\u0007_Gu\u00111\u001bEE)\u000b%\u000bF\u000e8\u000f-\rCTuɸ";
      f[50] = "*\b9d(F_(2k9\t>&9`=SJ";
      f[51] = "gi\u000e\u000b)!ya\u0014Dt \u007fm\u0019\u0007)\u0007yz\u001d\u000bj";
      f[52] = "~\u000f3\u0005\u0016j`\u0007)J^jz\r1\rWq:-*\nKjy\u000b7";
      f[53] = "~RU%1\"`ZOjR6d";
      f[54] = char.class;
      g[54] = "java/lang/Character";
      f[55] = "_PJSn\u0001M\u000f\u0000jr\u0002Q\u000f\u0006jcD\u0005W\u001d\u0011q\u001bOnCQh\u0004Z\u0000\u0016\u00074\u00175";
      f[56] = "5M.]E)6Js\u0010*ƖMLn\\C,s\f\"\u0010ATrGv[Rn'H,\\*";
      f[57] = ")|Y\u0002\u0015L\"nMDgW AR\u001d\nKNc]\n\u0018V-?ZC\u001a0";
      f[58] = "L[bpPj^\u0004(I\\qO\u001f\u001b57+\u001d\u000e?/E*\u001c\f4I\u000e(HZoxLa\u001b\u001f<I";
      f[59] = "M{<\u0016\u0010OCg&P,CUp)\u0013A(E#pVKSW|:oNNSd|\b@RI\"@";
      f[60] = "i+^PiAj,\u0003\u001d\u0006ь\u0011*\u001eQoD/jR\u001dm<";
      f[61] = "\f6^\u000eZ\nRmVR'\u0011\\0\u0013\\`\u00015nUZJ\tGoTXAo\f6^\u000eZ\nRmVR'";
      f[62] = ";\u0015\u001eo2C0\u0007\u0004 TQ/\u0010\u000bp(*8\u0016\u0015+2L,\bR(TAn\b\u0010~/[c\b\n\u0011";
      f[63] = "\u0019\u007f7Pik\u001f\"f\u0007Pb\u0005rw\u0006*x\u0012u\f\\/~\u0001h5\u0000>dF\u00183\u001f4c\u0000\"f\u0010ndx";
      f[64] = "um\u000f\u0002G+\u007f:QTy?`x\u007f\u0004\u00121\u0007;\nV\u0010:fp\\\u0004\u0015=\u0007=@\t\u0003)=hOS\u0004Q";
      f[65] = "\u001dL`X_\r^^sZ.\u0011\nWbJBi\u001cLyJ\\\u0007RHc].\t\u0018NcJ\u0012\r\b\u001ce'";
      f[66] = "\u0007;\u00196\u001b.\t0MvdУw6\u0001`\u001f+\u0015s\u0014d\b\u0013";
      f[67] = "17w4\u0005g\u007fk{3x5dfpwxarocuB4}5d\r";
      f[68] = "LFw\u001bt>\u0004\u001b5\u0005Hy[=k\u0005,dGxz\u00027z\u0005\u0007:\u001e(l<\bi\u001e7<CHu\u0001!\u0005";
      f[69] = "H\\u\n@dJE!S-ǯ'A>VWf\u001bE.\u0004Q\u000b\u0018S!NU1M\\{I-";
      f[70] = "\u001cF=\rF\u001fB\u001d5Q;\u0002L^v_z\u001cY$g\f\u000bCB_uSAz\u001f\u001ff_]\b\u001e\u001edT;";
      f[71] = "o%\t2\u000318h\u001d4g-8o\u0011\t\rla,\u0010r\u001f3+\u0015\u00054\u001d-n/\u00104\u0019jQ*\u0005m\u001d*k\u007f\n7\u001aR";
      f[72] = "y3S)5'.0RpVɉ\u0017#Iio!h8Yi;\u001c";
      f[73] = "v;\b*m(\u007fyR2\u000e\u0089\u001d.^=p5t%L'?";
      f[74] = "\u0002\u0006\u0016\u001e\bR\u0006[FCkհ?]AEV\u000fM[\u001c\u0014\u0001";
      f[75] = "=3\u0010\u0018\u000fuj0\u0011AlЬS1\u0014Y\u0016~bf\u0016\u001e\\";
      f[76] = "sCU\u001d}1qZ\u0001D\u0010՟\u001c^\u001eAj3 Z\u000e\u0013l^";
      f[77] = "OU\nI;\u0019L\u0015NA]\u0001AP\u0013\u001713\u0010\u0017KA]\u0007POLL$\u0006@\u001c\u0011p>\u001dU\u0015\u0015\r=]\u0011\u001ds";
      f[78] = "\u00193vTYb\u0018#%\tep\u001e(n\u0006e$\b+o\u0013_q\u0007qhk";
      f[79] = "|m\u0007R8j<!KP@?bt\u0002lyj?!zA9n~u\u0004G~)z\u0011";
      f[80] = "cQ]\u0011\u0002J3\u000bMQ`K%\u000fBp\u001c_>\u000eH+\n\u001boQ@P\u0018D%h\u001b\u0012\u001a\u001f=\u0007KH\n__";
      f[81] = ".AC\"\u0012GyBB{q\u0015@\u001cEz\u0012C}CJsK|pN@~NA/AI'q";
      f[82] = "\u0002\u0015@-/bLIL*R4^U.%-<JY\u0017y<&\r)\u001fk5\"C\u0010Cz/e3";
      f[83] = "?-IJ\u0018n4{B\u0018i~7'Un\th1\"TI&h&\u001bT\\\u0014h!=9G\u000fy#}^I\u0013ceA_K\u0018z<\"\u0003LQxZ'B\u0018\u000b`#(X\u001e\u000e\u0005";
      f[84] = "T1;9 P\u0014}w;X\u0005J(>\u0007aP\u0016uF0#\fW z43^QM";
      f[85] = "hJ6V\b\u0015&\u0016:QuG>\u0010$\u0006\u0014J\"55\u001eu\u001d&\u0011!\u001fLA7\u000bfo\u0015W;\f5S\u0011Gi\nX";
      f[86] = "EW\u0010\u0005s)W\bZ<p?I\u0006\\\\\u0014h\u0014\u0002MZfi\u0015\u0000F<";
      f[87] = "/[0H\u0002x$I*\u0007d|6Y+K\u0018|F^,M^w J2\n]\u0011yF$L\u001c+,I~Kd";
      f[88] = "GIB,\u0006\u0011C\u0014\u0012qeėz\u001f\u000bwZ\u0019CLHr\u0018u";
      f[89] = "\f9U\u001a.\\\u00022\u0001ZQǃ|+F[h\u0007\u0001(\u0006\u001f`aC:[X)[\u00165\u0001_Q";
      f[90] = "-&h\u0018\u0018pr)aA'$q(T\u0006_5g)t\u0000J!\u001dtm\u001cDr +b\u0015\u001dM\"6k\u0001_ww91\u0006'";
      f[91] = "G9\tL>E\u0010:\b\u0015]ն)eQ\u001dd\u0003\u0010+\r\u0011c";
      f[92] = "^j&.07\r)#l\\Ɉ2~p.\"6\b~bc0\u000e_v{{gv\f+ym\\";
      f[93] = "~cs\u0010\u0002\nz>#MaΦCdy@\u0001\r'`$\u0010\\";
      f[94] = "}.x.|e*-yw\u001fǓ\u0013\u007f%k%<|/\u007f{e^o1rj'<*$v}\u001f";
      f[95] = "2ax657mnqo\neo\u007fZ8qqklrU`42:x.rkx\u0003";
      f[96] = "\u0005U8\u0011\u0002\u0011K\t4\u0016\u007fPI\u0015V\u0019\u0000OM\u0019oE\u0011U\nigW\u0018QDP;F\u0002\u00164X)O\u0006X\r\u00048UA(";
      f[97] = "2\t\u0004{fQ1\u000eY6\tʈJ\u000b\u0001ud\u0015%\u000f\u0001gd,";
      f[98] = "\u0006\u0005bh_LFI.j'\u0019\u0018\u001cgV\u001eLEG\u001f{^H\u0004\u001da}\u0019\u000f\u0000y";
      f[99] = "j\u0019i9%C9\u0003b<\u001aPP\u0003&7#\u001b+\u0011y}\u001a\u0016nY!`a\u00041\u0013\u0018";
      f[100] = "\u000eb2x4UYa3!W\u001c`r(8nS\u001fi88:n_}2=/T\nrh:W";
      f[101] = "t\u0015|8\u007f\u00004Y0:\u0007Uj\fy\u0006>\u00007X\u0001*f\u000ef\u0004hi6\u0003`i";
      f[102] = "U)\u007fLoOQt/\u0011\fԇh-p\u0011aHQ| G<";
      f[103] = "^6c3a\u0016U$wu\u0013\rW\u000eo2n\u0016b3s'z\u000f9)g;l\fZu`rnj";
      f[104] = "P\fu8t8\u000eW}d\t<\u000f\u0012\u001bnm \u0004n\u007f<b0\u000f\u001c~=`;i";
      f[105] = "uFP\\1xz\\VYTktQ\u001c>e~tD\u001d\u00079on\u0003m";
      f[106] = "\fr\u0002\"zw[q\u0003{\u0019Ҝb \u0014yc4Xu\u001b#dL";
      f[107] = "L)\u000e}\u0007&\u001b*\u000f$d҄\":\n;\u001blFy\u0018(\u0019";
      f[108] = "S|g;\u0005H\u0010nt9tV@gs8t\u0013_xd<NFP\"cD";
      f[109] = "\u0011H\u0011)lQT\b\u0014}ST\u0005vH+)\u000f\u000b\u0019\u0018q9Oi";
      f[110] = "N\\;A\u0001\u0002\u0019\u0011/Ge\f\n\u0016\"\u0000e\u000bN\\|\u001d\u001e\u0019\u0011\u0016E\bX\u001b\u000fS\u007f\u001dX\u001fHlz\b\u0001\u001b\bV/\u0007[\u001cp";
      f[111] = "W1l\u001c.|Pa\u007fFWDkk-Nn~\u0010yr\u0004WsU1*\u0019,a\n{\u0013";
      f[112] = "xF\u001b7\u0002\u000fs\u001a\u0005ikJw@\u0016?\u0016Uq \u0011?\u0010\u000bzF\u0005!W\b\u001c\u001f\t7\u0011I&J\u0006m\u00161";
      f[113] = "X#o\u0019<k\u0016\u007fc\u001eA*\u0014cHD%RP&=Cq0PcqJ!RVmeZ9h\u0003b?]A";
      f[114] = "N\u0007o%Md\u0006Z-;q\u001a\u007f\u007fO\u0003<\u0004>I,\"\u000bc\u0005\u0001q`\u0015";
      f[115] = "c VD\u0000#!>\u0017\\:~d\u001f\tOU{r/n@A}e.RDQ/cC";
      f[116] = "dn\u0013\u0001\u0010\u00013m\u0012Xsħ\n2KPJG3|\u0017\\M";
      f[117] = "W1udn)\u00002t=\rѡ9m-54o\u0000#q93";
      f[118] = ">VE-\u001d4:VW-$>)\u0013W'H\f~^\t~$#z\n\f\u007f@f:\u000fX@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1006254461070510L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1006254461070510L, 0L);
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
               var23 = b(1006254461070510L, 0L);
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
         if (var8 != 218 && var8 != 240 && var8 != 'D' && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7B66BF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
