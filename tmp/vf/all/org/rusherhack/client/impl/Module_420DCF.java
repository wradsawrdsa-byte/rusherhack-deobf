package org.rusherhack.client.impl;

import baritone.api.utils.BetterBlockPos;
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
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_BBF07A;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_420DCF extends ToggleableModule {
   private final BooleanSetting Ѻ;
   private final BooleanSetting ʟ;
   private final BooleanSetting Ӎ;
   private final NumberSetting<Float> ҝ;
   private static int Ȅ;
   private static final long a = C_D10D50.a(-965456523732591736L, -1176012760438335100L, MethodHandles.lookup().lookupClass()).a(66704555104496L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[89];
   private static final String[] g = new String[89];

   @Subscribe
   private void ӟ(EventQuit var1) {
      long var2 = a ^ 118605798987168L;
      d<"Æ">(this, 5356629661384466426L, var2);
   }

   @Override
   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_420DCF.a J
      // 03: ldc2_w 111407014795683
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4158361468679561553
      // 0b: lload 1
      // 0c: invokedynamic ó (JJ)I bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.onDisable ()V
      // 15: istore 3
      // 16: ldc2_w -4154724855604316847
      // 19: lload 1
      // 1a: invokedynamic ¥ (JJ)Lorg/rusherhack/client/impl/Module_60D6F7; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ldc2_w -4157157566347973012
      // 22: lload 1
      // 23: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: iload 3
      // 29: ifeq c9
      // 2c: ifeq c5
      // 2f: goto 3c
      // 32: ldc2_w -4155383322911799166
      // 35: lload 1
      // 36: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: ldc2_w -4154724855604316847
      // 3f: lload 1
      // 40: invokedynamic ¥ (JJ)Lorg/rusherhack/client/impl/Module_60D6F7; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w -4155242706841709575
      // 48: lload 1
      // 49: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w -4158695047998739219
      // 51: lload 1
      // 52: invokedynamic ó (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w -4157334197826015662
      // 5a: lload 1
      // 5b: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w -4158852258006918371
      // 63: lload 1
      // 64: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w -4156916676855320927
      // 6c: lload 1
      // 6d: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: iload 3
      // 73: ifeq c9
      // 76: goto 83
      // 79: ldc2_w -4155383322911799166
      // 7c: lload 1
      // 7d: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: ifeq c5
      // 86: goto 93
      // 89: ldc2_w -4155383322911799166
      // 8c: lload 1
      // 8d: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: ldc2_w -4158695047998739219
      // 96: lload 1
      // 97: invokedynamic ó (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: ldc2_w -4157334197826015662
      // 9f: lload 1
      // a0: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: ldc2_w -4158852258006918371
      // a8: lload 1
      // a9: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: aconst_null
      // af: ldc2_w -4156701796799566517
      // b2: lload 1
      // b3: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: goto c5
      // bb: ldc2_w -4155383322911799166
      // be: lload 1
      // bf: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: bipush 0
      // c6: bipush 1
      // c7: dup
      // c8: pop2
      // c9: ldc2_w -4155511791906674006
      // cc: lload 1
      // cd: invokedynamic Õ (ZJJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: ldc2_w -4154674529514183381
      // d5: lload 1
      // d6: invokedynamic ó (JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: ifeq f8
      // de: iinc 3 1
      // e1: iload 3
      // e2: ldc2_w -4157014519326340824
      // e5: lload 1
      // e6: invokedynamic ó (IJJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: goto f8
      // ee: ldc2_w -4155383322911799166
      // f1: lload 1
      // f2: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7: athrow
      // f8: return
   }

   @Subscribe
   private void Ȝ(C_BBF07A var1) {
      long var2 = a ^ 73516503516406L;
      d<"Æ">(this, -2665925061127188820L, var2);
   }

   @Subscribe
   private void Ӻ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_420DCF.a J
      // 003: ldc2_w 138370805635694
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -8819259521645614080
      // 00f: lload 2
      // 010: invokedynamic ó (JJ)I bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: ldc2_w -8818741860516716195
      // 018: lload 2
      // 019: invokedynamic ó (JJ)Lbaritone/api/Settings; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w -8825078065496975891
      // 021: lload 2
      // 022: invokedynamic Ã (Ljava/lang/Object;JJ)Lbaritone/api/Settings$Setting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: bipush 2
      // 028: bipush 5
      // 029: iand
      // 02a: bipush 1
      // 02b: dup
      // 02c: pop2
      // 02d: ldc2_w -8819900238361272828
      // 030: lload 2
      // 031: invokedynamic ó (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ldc2_w -8825739152584395523
      // 039: lload 2
      // 03a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: istore 4
      // 041: ldc2_w -8825858549085720800
      // 044: lload 2
      // 045: invokedynamic ó (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w -8826151364439413345
      // 04d: lload 2
      // 04e: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w -8825417624770324272
      // 056: lload 2
      // 057: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w -8826295762626712212
      // 05f: lload 2
      // 060: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: iload 4
      // 067: ifne 13a
      // 06a: ifne 116
      // 06d: goto 07a
      // 070: ldc2_w -8820295024181785777
      // 073: lload 2
      // 074: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 1
      // 07b: ldc2_w -8826027037642948602
      // 07e: lload 2
      // 07f: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w -8819009753275939552
      // 087: lload 2
      // 088: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: checkcast java/lang/Boolean
      // 090: ldc2_w -8818943503389893312
      // 093: lload 2
      // 094: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: iload 4
      // 09b: ifne 13a
      // 09e: goto 0ab
      // 0a1: ldc2_w -8820295024181785777
      // 0a4: lload 2
      // 0a5: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: ifeq 116
      // 0ae: goto 0bb
      // 0b1: ldc2_w -8820295024181785777
      // 0b4: lload 2
      // 0b5: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: ldc2_w -8819618947515369828
      // 0be: lload 2
      // 0bf: invokedynamic ¥ (JJ)Lorg/rusherhack/client/impl/Module_60D6F7; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -8820154408150527948
      // 0c7: lload 2
      // 0c8: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w -8819618947515369828
      // 0d0: lload 2
      // 0d1: invokedynamic ¥ (JJ)Lorg/rusherhack/client/impl/Module_60D6F7; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w -8825973684947833439
      // 0d9: lload 2
      // 0da: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: iload 4
      // 0e1: ifne 13a
      // 0e4: goto 0f1
      // 0e7: ldc2_w -8820295024181785777
      // 0ea: lload 2
      // 0eb: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: ifne 116
      // 0f4: goto 101
      // 0f7: ldc2_w -8820295024181785777
      // 0fa: lload 2
      // 0fb: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 1
      // 102: ldc2_w -8820154408150527948
      // 105: lload 2
      // 106: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: return
      // 10c: ldc2_w -8820295024181785777
      // 10f: lload 2
      // 110: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: ldc2_w -8825858549085720800
      // 119: lload 2
      // 11a: invokedynamic ó (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w -8826151364439413345
      // 122: lload 2
      // 123: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w -8825417624770324272
      // 12b: lload 2
      // 12c: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w -8826295762626712212
      // 134: lload 2
      // 135: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: iload 4
      // 13c: ifne 162
      // 13f: ifeq 16c
      // 142: goto 14f
      // 145: ldc2_w -8820295024181785777
      // 148: lload 2
      // 149: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: bipush 5
      // 150: bipush 2
      // 151: ishr
      // 152: dup
      // 153: dup
      // 154: pop2
      // 155: goto 162
      // 158: ldc2_w -8820295024181785777
      // 15b: lload 2
      // 15c: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: ldc2_w -8819824328099370649
      // 165: lload 2
      // 166: invokedynamic Õ (ZJJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: return
      // 16c: aload 1
      // 16d: ldc2_w -8826101467197072477
      // 170: lload 2
      // 171: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/utils/BetterBlockPos; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: dup
      // 177: astore 0
      // 178: ifnull 1b5
      // 17b: ldc2_w -8825858549085720800
      // 17e: lload 2
      // 17f: invokedynamic ó (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w -8826151364439413345
      // 187: lload 2
      // 188: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ldc2_w -8825417624770324272
      // 190: lload 2
      // 191: invokedynamic Æ (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: new baritone/api/pathing/goals/GoalBlock
      // 199: dup
      // 19a: aload 0
      // 19b: invokespecial baritone/api/pathing/goals/GoalBlock.<init> (Lnet/minecraft/class_2338;)V
      // 19e: ldc2_w -8825145607051759054
      // 1a1: lload 2
      // 1a2: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 1
      // 1a8: goto 1df
      // 1ab: ldc2_w -8820295024181785777
      // 1ae: lload 2
      // 1af: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: aload 1
      // 1b6: dup
      // 1b7: ldc2_w -8819459452264116100
      // 1ba: lload 2
      // 1bb: invokedynamic ¥ (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: sipush 21788
      // 1c3: ldc2_w 4015784930454525232
      // 1c6: lload 2
      // 1c7: lxor
      // 1c8: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w -8824869251804529450
      // 1d0: lload 2
      // 1d1: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w -8819796964104522040
      // 1d9: lload 2
      // 1da: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w -8826027037642948602
      // 1e2: lload 2
      // 1e3: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: ldc2_w -8819009753275939552
      // 1eb: lload 2
      // 1ec: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: checkcast java/lang/Boolean
      // 1f4: ldc2_w -8818943503389893312
      // 1f7: lload 2
      // 1f8: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ifne 217
      // 200: aload 1
      // 201: ldc2_w -8820154408150527948
      // 204: lload 2
      // 205: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: goto 217
      // 20d: ldc2_w -8820295024181785777
      // 210: lload 2
      // 211: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: return
   }

   private BetterBlockPos ǿ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_420DCF.a J
      // 003: ldc2_w 7310290743797
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 9999999.0
      // 00e: dstore 4
      // 010: aconst_null
      // 011: astore 8
      // 013: ldc2_w 7934475794522076921
      // 016: lload 1
      // 017: invokedynamic ó (JJ)I bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: ldc2_w 7933739125384425118
      // 01f: lload 1
      // 020: invokedynamic ¥ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ldc2_w 7934709459241475328
      // 028: lload 1
      // 029: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w 7928158882499609460
      // 031: lload 1
      // 032: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 6
      // 039: ldc2_w 7933558940922435409
      // 03c: lload 1
      // 03d: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ldc2_w 7928567508346842811
      // 045: lload 1
      // 046: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: checkcast java/lang/Float
      // 04e: ldc2_w 7927384307277561726
      // 051: lload 1
      // 052: invokedynamic Æ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 7933492600838423236
      // 05a: lload 1
      // 05b: invokedynamic ó (Ljava/lang/Object;FJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w 7926419903325618897
      // 063: lload 1
      // 064: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: astore 7
      // 06b: istore 3
      // 06c: aload 7
      // 06e: ldc2_w 7935041572024197820
      // 071: lload 1
      // 072: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ifeq 1f3
      // 07a: aload 7
      // 07c: ldc2_w 7934874114622073183
      // 07f: lload 1
      // 080: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: checkcast net/minecraft/class_2338
      // 088: astore 0
      // 089: ldc2_w 7933739125384425118
      // 08c: lload 1
      // 08d: invokedynamic ¥ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w 7934709459241475328
      // 095: lload 1
      // 096: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w 7926480178611009025
      // 09e: lload 1
      // 09f: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: ldc2_w 7926756907943330992
      // 0a8: lload 1
      // 0a9: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w 7934245338388744892
      // 0b1: lload 1
      // 0b2: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: dstore 9
      // 0b9: aload 0
      // 0ba: ldc2_w 7934607607895126082
      // 0bd: lload 1
      // 0be: invokedynamic ó (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: iload 3
      // 0c4: ifeq 0dc
      // 0c7: ifeq 06c
      // 0ca: goto 0d7
      // 0cd: ldc2_w 7927319504596508884
      // 0d0: lload 1
      // 0d1: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: dload 9
      // 0d9: dload 4
      // 0db: dcmpg
      // 0dc: iload 3
      // 0dd: ifeq 110
      // 0e0: ifge 06c
      // 0e3: goto 0f0
      // 0e6: ldc2_w 7927319504596508884
      // 0e9: lload 1
      // 0ea: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 6
      // 0f2: ldc2_w 7928400840929212114
      // 0f5: lload 1
      // 0f6: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w 7928567508346842811
      // 0fe: lload 1
      // 0ff: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: checkcast java/lang/Boolean
      // 107: ldc2_w 7928493570536453851
      // 10a: lload 1
      // 10b: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: iload 3
      // 111: ifeq 1a4
      // 114: ifeq 184
      // 117: goto 124
      // 11a: ldc2_w 7927319504596508884
      // 11d: lload 1
      // 11e: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: ldc2_w 7933739125384425118
      // 127: lload 1
      // 128: invokedynamic ¥ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w 7934709459241475328
      // 130: lload 1
      // 131: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 7926480178611009025
      // 139: lload 1
      // 13a: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 0
      // 140: ldc2_w 7926756907943330992
      // 143: lload 1
      // 144: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w 7928323706862958816
      // 14c: lload 1
      // 14d: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: dconst_1
      // 153: dcmpg
      // 154: iload 3
      // 155: ifeq 1a4
      // 158: goto 165
      // 15b: ldc2_w 7927319504596508884
      // 15e: lload 1
      // 15f: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: ifgt 184
      // 168: goto 175
      // 16b: ldc2_w 7927319504596508884
      // 16e: lload 1
      // 16f: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: aload 7
      // 177: goto 06e
      // 17a: ldc2_w 7927319504596508884
      // 17d: lload 1
      // 17e: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: aload 6
      // 186: ldc2_w 7927222151623388881
      // 189: lload 1
      // 18a: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w 7928567508346842811
      // 192: lload 1
      // 193: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: checkcast java/lang/Boolean
      // 19b: ldc2_w 7928493570536453851
      // 19e: lload 1
      // 19f: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: iload 3
      // 1a5: ifeq 1cf
      // 1a8: ifeq 1e1
      // 1ab: goto 1b8
      // 1ae: ldc2_w 7927319504596508884
      // 1b1: lload 1
      // 1b2: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 0
      // 1b9: ldc2_w 7935195607240953094
      // 1bc: lload 1
      // 1bd: invokedynamic ó (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: goto 1cf
      // 1c5: ldc2_w 7927319504596508884
      // 1c8: lload 1
      // 1c9: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: ifeq 1e1
      // 1d2: aload 7
      // 1d4: goto 06e
      // 1d7: ldc2_w 7927319504596508884
      // 1da: lload 1
      // 1db: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: dload 9
      // 1e3: dstore 4
      // 1e5: new baritone/api/utils/BetterBlockPos
      // 1e8: dup
      // 1e9: aload 0
      // 1ea: invokespecial baritone/api/utils/BetterBlockPos.<init> (Lnet/minecraft/class_2338;)V
      // 1ed: astore 8
      // 1ef: iload 3
      // 1f0: ifne 06c
      // 1f3: aload 8
      // 1f5: areturn
   }

   public Module_420DCF() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_420DCF.a J
      // 003: ldc2_w 128545131329034
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1585342931680591772
      // 00b: lload 1
      // 00c: invokedynamic ó (JJ)I bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: bipush 4
      // 012: aload 0
      // 013: dup_x1
      // 014: bipush 3
      // 015: bipush 2
      // 016: ishr
      // 017: aload 0
      // 018: dup
      // 019: dup2
      // 01a: ldc_w "AutoHole"
      // 01d: ldc_w "Automatically move to holes with baritone"
      // 020: ldc2_w -1587008805678198268
      // 023: lload 1
      // 024: invokedynamic ¥ (JJ)Lorg/rusherhack/client/api/feature/module/ModuleCategory; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 02c: new org/rusherhack/core/setting/NumberSetting
      // 02f: aload 0
      // 030: dup_x2
      // 031: dup
      // 032: pop2
      // 033: dup
      // 034: sipush 8612
      // 037: ldc2_w 1030153496774266350
      // 03a: lload 1
      // 03b: lxor
      // 03c: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -1593204330654592846
      // 044: lload 1
      // 045: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc_w 10.0
      // 04d: ldc2_w -1594009076158418686
      // 050: lload 1
      // 051: invokedynamic ó (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: fconst_1
      // 057: ldc2_w -1594009076158418686
      // 05a: lload 1
      // 05b: invokedynamic ó (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc_w 30.0
      // 063: ldc2_w -1594009076158418686
      // 066: lload 1
      // 067: invokedynamic ó (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 06f: putfield org/rusherhack/client/impl/Module_420DCF.ҝ Lorg/rusherhack/core/setting/NumberSetting;
      // 072: new org/rusherhack/core/setting/BooleanSetting
      // 075: aload 0
      // 076: dup
      // 077: pop2
      // 078: dup
      // 079: sipush 17768
      // 07c: ldc2_w 80558816574220577
      // 07f: lload 1
      // 080: lxor
      // 081: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w -1593204330654592846
      // 089: lload 1
      // 08a: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: bipush 5
      // 090: bipush 2
      // 091: ishr
      // 092: dup
      // 093: dup
      // 094: pop2
      // 095: ldc2_w -1586003435570613664
      // 098: lload 1
      // 099: invokedynamic ó (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a1: putfield org/rusherhack/client/impl/Module_420DCF.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a4: new org/rusherhack/core/setting/BooleanSetting
      // 0a7: aload 0
      // 0a8: dup
      // 0a9: pop2
      // 0aa: dup
      // 0ab: sipush 6520
      // 0ae: ldc2_w 3851026750076581175
      // 0b1: lload 1
      // 0b2: lxor
      // 0b3: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w -1593204330654592846
      // 0bb: lload 1
      // 0bc: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: bipush 3
      // 0c2: bipush 5
      // 0c3: iand
      // 0c4: dup
      // 0c5: dup
      // 0c6: pop2
      // 0c7: ldc2_w -1586003435570613664
      // 0ca: lload 1
      // 0cb: invokedynamic ó (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0d3: putfield org/rusherhack/client/impl/Module_420DCF.ʟ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d6: new org/rusherhack/core/setting/BooleanSetting
      // 0d9: aload 0
      // 0da: dup
      // 0db: pop2
      // 0dc: dup
      // 0dd: sipush 7020
      // 0e0: ldc2_w 8248586640514873121
      // 0e3: lload 1
      // 0e4: lxor
      // 0e5: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -1593204330654592846
      // 0ed: lload 1
      // 0ee: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: bipush 2
      // 0f4: bipush 3
      // 0f5: ixor
      // 0f6: dup
      // 0f7: dup
      // 0f8: pop2
      // 0f9: ldc2_w -1586003435570613664
      // 0fc: lload 1
      // 0fd: invokedynamic ó (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 105: putfield org/rusherhack/client/impl/Module_420DCF.Ӎ Lorg/rusherhack/core/setting/BooleanSetting;
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: ldc2_w -1593583852225528114
      // 10e: lload 1
      // 10f: invokedynamic Æ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: bipush 1
      // 115: dup
      // 116: pop2
      // 117: anewarray 364
      // 11a: bipush 1
      // 11b: dup
      // 11c: pop2
      // 11d: dup
      // 11e: bipush 3
      // 11f: bipush 2
      // 120: ishr
      // 121: bipush 1
      // 122: dup
      // 123: pop2
      // 124: aload 0
      // 125: ldc2_w -1592343948189904722
      // 128: lload 1
      // 129: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aastore
      // 12f: dup
      // 130: bipush 3
      // 131: bipush 5
      // 132: iand
      // 133: dup
      // 134: dup
      // 135: pop2
      // 136: aload 0
      // 137: ldc2_w -1592112515970962334
      // 13a: lload 1
      // 13b: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aastore
      // 141: dup
      // 142: bipush 2
      // 143: bipush 1
      // 144: dup
      // 145: pop2
      // 146: aload 0
      // 147: ldc2_w -1587478454048788179
      // 14a: lload 1
      // 14b: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aastore
      // 151: dup
      // 152: bipush 3
      // 153: bipush 1
      // 154: dup
      // 155: pop2
      // 156: aload 0
      // 157: ldc2_w -1586299764684281554
      // 15a: lload 1
      // 15b: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aastore
      // 161: ldc2_w -1593886973038829737
      // 164: lload 1
      // 165: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: istore 3
      // 16b: iload 3
      // 16c: ifeq 1a0
      // 16f: ldc2_w -1586094271927787673
      // 172: lload 1
      // 173: invokedynamic ó (JJ)Z bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ifeq 196
      // 17b: goto 188
      // 17e: ldc2_w -1586378290603776213
      // 181: lload 1
      // 182: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: bipush 0
      // 189: goto 197
      // 18c: ldc2_w -1586378290603776213
      // 18f: lload 1
      // 190: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: bipush 1
      // 197: ldc2_w -1585436062750010827
      // 19a: lload 1
      // 19b: invokedynamic ó (ZJJ)V bsm=org/rusherhack/client/impl/Module_420DCF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: return
   }

   public static void ѝ(int var0) {
      Ȅ = var0;
   }

   public static int ƚ() {
      return Ȅ;
   }

   public static int α() {
      int var0 = ƚ();

      try {
         return var0 == 0 ? 116 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var9 = a ^ 116061046314693L;
      b();
      d<"ó">(6, 660161683503924814L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[7];
      int var5 = 0;
      String var4 = "Ï±qÂÈÞ1Unbìr\u00846üÚ ¢k\u009d8e\u009fã\u0004rlpÅoÖ\u0007LBk\u001aWêf\u008b3\u0004\u0013\u001e¬FÄ\u0002x `u\u0096¾#V@Kv!~\bmMU¨êKM<\u0004qd'«`È¥\u00148\u0005 \u0010\u001fáC\u009dV\u0089tb_ØP\u001b\t®Øý õ¼èãõ$\u009elþ\tèº U\u0085\u008b÷\u0087·\u0092P¸G\"\u0082.p\u0096O\u001c©\u0006";
      int var6 = "Ï±qÂÈÞ1Unbìr\u00846üÚ ¢k\u009d8e\u009fã\u0004rlpÅoÖ\u0007LBk\u001aWêf\u008b3\u0004\u0013\u001e¬FÄ\u0002x `u\u0096¾#V@Kv!~\bmMU¨êKM<\u0004qd'«`È¥\u00148\u0005 \u0010\u001fáC\u009dV\u0089tb_ØP\u001b\t®Øý õ¼èãõ$\u009elþ\tèº U\u0085\u008b÷\u0087·\u0092P¸G\"\u0082.p\u0096O\u001c©\u0006"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[7];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "²Î\u008al\u0090Hxïá\u000f\u007f,\\\u008aÏá\u0092\u009eò\u0014²í!7\u009f98Ý¹\u0088Ñb&·\u0091}\u009e/Bã~Îá®'Ry}U\u00953:§\u009d\u0017A#\u0081\u0001\u00adî6i\nÃ\u0085Øi8<ÀtÓ\u009aEÝî\u009f²q T\u0085vPã\u0014\u007f_\u0086d\u001aÝäà0¡tL-\rù×\u0090\u0012ø¼Aàiç\u0002(";
                  var6 = "²Î\u008al\u0090Hxïá\u000f\u007f,\\\u008aÏá\u0092\u009eò\u0014²í!7\u009f98Ý¹\u0088Ñb&·\u0091}\u009e/Bã~Îá®'Ry}U\u00953:§\u009d\u0017A#\u0081\u0001\u00adî6i\nÃ\u0085Øi8<ÀtÓ\u009aEÝî\u009f²q T\u0085vPã\u0014\u007f_\u0086d\u001aÝäà0¡tL-\rù×\u0090\u0012ø¼Aàiç\u0002("
                     .length();
                  var3 = 'P';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1466;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_420DCF", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_420DCF" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 32;
               case 1 -> 44;
               case 2 -> 6;
               case 3 -> 28;
               case 4 -> 60;
               case 5 -> 34;
               case 6 -> 53;
               case 7 -> 30;
               case 8 -> 57;
               case 9 -> 35;
               case 10 -> 62;
               case 11 -> 29;
               case 12 -> 37;
               case 13 -> 2;
               case 14 -> 7;
               case 15 -> 18;
               case 16 -> 20;
               case 17 -> 27;
               case 18 -> 38;
               case 19 -> 48;
               case 20 -> 51;
               case 21 -> 36;
               case 22 -> 22;
               case 23 -> 1;
               case 24 -> 41;
               case 25 -> 19;
               case 26 -> 15;
               case 27 -> 5;
               case 28 -> 16;
               case 29 -> 3;
               case 30 -> 13;
               case 31 -> 55;
               case 32 -> 12;
               case 33 -> 49;
               case 34 -> 52;
               case 35 -> 26;
               case 36 -> 17;
               case 37 -> 4;
               case 38 -> 61;
               case 39 -> 40;
               case 40 -> 11;
               case 41 -> 58;
               case 42 -> 14;
               case 43 -> 59;
               case 44 -> 33;
               case 45 -> 54;
               case 46 -> 50;
               case 47 -> 63;
               case 48 -> 0;
               case 49 -> 10;
               case 50 -> 9;
               case 51 -> 21;
               case 52 -> 24;
               case 53 -> 47;
               case 54 -> 46;
               case 55 -> 31;
               case 56 -> 25;
               case 57 -> 23;
               case 58 -> 56;
               case 59 -> 45;
               case 60 -> 42;
               case 61 -> 39;
               case 62 -> 43;
               default -> 8;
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
      f[0] = "\u001faxi!M\u0003{z5;Y\u0013x1$?Q\u0015}ki2H\u0019=y\"2L\u0005azi>W\u0014fs\"}l\u001ftx+6Y\u0012\u007fz\n<\\\u0005\u007fz";
      f[1] = void.class;
      g[1] = "java/lang/Void";
      f[2] = "r\u0018\u000b^*\\n\u0002\t\u00020H~\u0001B\u00134@x\u0004\u0018^1Dm\u0006BϢ";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = ";D\b=Ui'^\naO}7]ApHn1\u0018\u001cvSh=X\b=ty B\u0006}@";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = "%%!0AV)!}8EPi\u00062+\\M(*6\u0018ep";
      f[7] = "OB-M~SCFqEzU\u0003j\u001dExUYL1AZNBU6@oN";
      f[8] = "\u00167OGxf\u001a3\u0013O|`Z\u001f\u007fO~`\u00009SK";
      f[9] = "\u001e=GW!s\u00129\u001b_%uR,GQ6y\u000f/\u001bw\u0016i\u000f(ZS\u0012s\u001d0eL:\u007f\u0019/F";
      f[10] = "|\u0005\u0011X[9p\u0001MP_?0\u0014\u0002EG?p\u0003MV@7r\u0017Mv@7r";
      f[11] = "a&\u0011S\\N}<\u0013\u000fFZm?X\u001eBRk:\u0002SGV~8Xˢ";
      f[12] = "`\u001ecOSK`\u001et\u0013_DzUt\r_Q}$&T\u000f";
      f[13] = "@;*T]\t\\!(\bG\u001dL\"c\u0019C\u0015J'9TF\u0011_%cԙ";
      f[14] = "|\u0000\t6V\"`\u001a\u000bjL6p\u0019@{K%v\\\u0000wP>u\u001b\ryP>|\u001c@VK#z\u0014\u0007{E#z\u001d\u0000L]'v";
      f[15] = "!gc;\\N-c?3XHmUt&\\H-abv{D7rx<O";
      f[16] = "W+\b|1=\\$\u00193P3W/\u001di";
      f[17] = "F(ii\u0010\u001fZ2k5\n\u000bJ1 $\u000e\u0003L4zi\u0003\u001a@t|\"\f\u000eL( \u0015\u0007\u0004M?|\u0004\r\u0004]?v3";
      f[18] = "MF\u001b^iAFI\n\u0011\u0014YUN\u0003X";
      f[19] = "x6<_m\bt2`Wi\u000e4\u0004+Bm\u000et0=";
      f[20] = "#@\u0015k\bh/DIc\fnoT\u0013k\u0010toc\u0002v\bb3c\u000bm\u001fl\u0011N\u0014";
      f[21] = "/)\u0014\u000f\u0016\u0018$&\u0005@z\u001b*$\u0007\u000fV";
      f[22] = "<G-3,; ]/o6/0^d~2'6[>3?>:\u001b,x?:&G/33!7@&xp\u0003<Q?q;";
      f[23] = "\u000fE6Oy8\u0013_4\u0013c,\u0003\\\u007f\u0002d?\u0005\u0019\"\u0004\u007f9\tY6OI\"\u000f[4\u0000e\u001e\u0005C%\be*";
      f[24] = "?%\u0010vE\r4*\u00019-\r:%\u0012";
      f[25] = float.class;
      g[25] = "java/lang/Float";
      f[26] = "l1\u000e\u001a\bNp+\fF\u0012Z`(GW\u0016Rf-\u001d\u001a\u001bKjm\u000fQ\u001bOv1\f\u001a\u0017Tg6\u0005QTvl'\u001cX\u001fxb7\fS\u0015Iz";
      f[27] = "\u0016M\rB|\u001d?t\u0011X~A%`\u0001[5P\"s\u0007\u001ehV9u\u000b^|\u001d\u001ed\u0016Dr]*:";
      f[28] = ",4\u00196\u001cf0.\u001bj\u0006r -P{\u0001a&h\r}\u001ag*(\u00196 f.$\u001bj=v72\u0017v\t";
      f[29] = "O~U}\u00195O~B!\u0015:U5B?\u0015/RD\u0016gB";
      f[30] = "0+SB\u0007\u001b0+D\u001e\u000b\u0014*`D\u0000\u000b\u0001-\u0011\u0015_YJ";
      f[31] = "-\u0006Q\u007fl{1\u001cS#vo!\u001f\u00182rg'\u001aB\u007fwc2\u0018\u0018\u0010";
      f[32] = "H3;5)hH3,i%gRx,w%rU\t}/w";
      f[33] = double.class;
      g[33] = "java/lang/Double";
      f[34] = "LM@]!\u0003LMW\u0001-\fV\u0006W\u001f-\u0019Qw\u0007B|";
      f[35] = "<\u000e\u001bR\nf\"\u0006\u0001\u001dmg3\u001d\fGKa";
      f[36] = "x_k?wZfWqp\u0015FaJ";
      f[37] = "\u0003c\b\u000b\u000e \u001fy\nW\u00144\u000fzAF\u0010<\t\u007f\u001b\u000b\u001d%\u0005?\u001aQ\u00159\u001f?8J\u000e9\bD\u001bL\u0010&";
      f[38] = "rUz,\u001bArUmp\u0017Nh\u001emn\u0017[oo<1N\u001a";
      f[39] = "A-\u000b).r]7\tu4fM4Bd0nK1\u0018)=wGq+k3eO3\u001f";
      f[40] = "VX\u001d\u0007J0M\t\u0019^47X\u0015D\tX\u0005\u000fU\u0019W\tRQ\u0002X\u000fW0SSB\u00054";
      f[41] = "x4Zwv09bMrOq+xm-&nF;K$vx |\\z/\n9jO.3a'k\u0012J";
      f[42] = "c\rRB(rb\u0002\fYM!2\u001f3E12>\u0005\u0007SM\"9\u0013\u0019\u00181 9\u0019\u000f(";
      f[43] = "\u001aWz\u0000#>\u0007TsZA\n<.[q\u001dA\u001aWz\u0000#>\u0007TsZ";
      f[44] = "\u0011<\u001059\f\u0016(\u0000:\u0004ʦ(#F4zQC.\u0012/4";
      f[45] = "x\u0002;wR\u0002{\u0013cq\"\u0004p\u0003jlN6$G01\"\u0004`Nv{A\u0007q\u0016p\u000bD\u0003|Czh[\u0011&\u0001\n";
      f[46] = "/ \u0012\u000b=t)}\u001f\u0017Edye|\u0012!vy\u0019H\u0003?`l|D\u001b=7\u0014";
      f[47] = "V0H'fpR8\u0004t\u0014 \\/\\%},e!\\5yJ\u0000*Zv/0C-Zw\u0014";
      f[48] = ":X\u0005kl(}T\u000ew\u0013v>^\u0019gop83\u0004knq0]X?uhB";
      f[49] = "7$s{\u0017A1y~goǚ\f&!iQ\u0005ve&iP>ss.o\u0013Umrs\u000b";
      f[50] = "3FHt-i4RX{\u0010ϭ\n\f[q!7f\u000fFloT";
      f[51] = "'8+%o\u001c<i/|\u0011\u001b)ur+}){2+| ~!t#0a\u001d\"e{6\u0011";
      f[52] = "(7\f\u0005Km*f\u0016\u000f(j! \u0010\u0003DXpbMY\u0018\u000f)!A\u0018Xl*0\u0019\u001e(";
      f[53] = "6a:K\tf6gbNkҼ\u0007i8\u001a\u0001bai>B\u0004";
      f[54] = "\u0013OH\u0003|@\u0015\u0012E\u001f\u0004Ծ(M\u001a\u0011:\u0004R\u000e\u001d\u0011;?";
      f[55] = "n6o3g5f9*6\u001a\u0017\u0005\u0012V\u0017\u001ak!6o0uc.sj";
      f[56] = "@\u00050!H(FX==0Ό{\u0007b3\u000el\u0001De3\u000fW";
      f[57] = "w\u000ey1N\"s\u00065b<fs\u0012t3{v\u001aMk<\u0002#`\u000el<\u0003\u0018w\u000ey1N\"s\u00065b<";
      f[58] = "\b\u0012\\\u0013.\rT\u001a[\u001f\u0016Ȩ8\u0019A\f(\u0006BZF\f)";
      f[59] = "NK\u0016S\u0003JD\u001fXR?CMIDuXDAAIXVDAHN3\u000eF^QU\\\u0006I\u001bT(XDF\u0010]\u0019\u000b@\u0005P/W]R\\\\DI\\\u000f8";
      f[60] = "p@i*]\u0016wTy%`BI\u0000\u007f*\u0004Sq\u000f}t_+yMd(\u0018\u0013vO:s`";
      f[61] = "\u0000]\f\u0001X|\u0007I\u001c\u000ee҄9BZ\u0000\u001b!RO\u000e\u001bU";
      f[62] = "PUJq\u0005\u0010P\u0006A\u0013\u001a\tR\u000bK~f\u0011S\tKo\r\u000fRT/";
      f[63] = "]y\u0015MdjB1\u001aY\u000b5Y$\u0013OU2Y>\u00173k\"Fy\nK38R~z";
      f[64] = "\u001aSVPS1\u0018S\\Fc$\u0012QA^)7\u001b\\E!\n2\u0011\nM\u0019\b&\u0012L";
      f[65] = "M*0\u0003j\u0012N;h\u0005\u001a\u0014E+a\u0018v&\u0011o;B\u001a\u0014Uf}\u000fy\u0017D>{\u007f|\u0013Ikq\u001cc\u0001\u0013)\u0001";
      f[66] = "ypE@\"n~dUO\u001fǁ@:VE.0,9KX`S";
      f[67] = "3\u0010Gg,fa\u001bDqL7XKV\u007f|ii\u0018R<<\u001b3[S1>*`_\u0010qL";
      f[68] = "W$39sIBf'8\u0018ũ2y1|yIP{`fs*\t\u007f8>#PJx8?\u0018";
      f[69] = "k{w;/Pa/9:\u0013Yhc\u000f<oCknI`q@;$3#v@:\u001f65~Fyt(4#\"";
      f[70] = "6@}A\u001a6lTb]$41P}Wsco\u0007%;GkiTgY\\:m\r";
      f[71] = "\u0004\u001f\u0011\u0010qDEI\u0006\u0015H\u0005WS&J!\u001asI\u0005u!\u0002Z/VD&GHI\u0011Sx\u001e:P\u0007@,\u0002QN\u0006\u001dH";
      f[72] = "j&n\u0004\u0013H6ru\u001da@`3ob\u000b^w(k\u0007\u0007Fu\u007f\u0013";
      f[73] = "1x\u0010U^[;,^TbS2sON\u001eD%GCI\u001eH9sU5\u0000\u00189$IQ\u0007V0`.J\fD;`ET\r\u0019_";
      f[74] = "Gu!\u0015\u001f\u001a\u001b!:\fm\u0014Ik\u001a\u001e\u001d\b +>\u0011SOZh9\u0011Rt";
      f[75] = "tM20K\u0005(\u00134.-U$VD1VF.O@+D^\u0011Ph'@A2*1|U\u0007p\u0010p*B\u0002I";
      f[76] = ",\u001d\u001e3K\u00079_\n2 ԀI@\u001cvA\u0007+BMlKdrF\u00154\u001b\u001e1A\u00155 ";
      f[77] = "A\u001fXy9\u0002@\u0010\u0006b\\Q\u0010\r:i;@\u001c\u001d\u000fi\\\u0003\u0017\u001f\u0007r\"_M\u0018\t\u0013";
      f[78] = "[9U\u001e\"yY-VXI?[\"OLI+J<YY,'R>\u000e";
      f[79] = "\fP.\u0006}c\u0013\u0018!\u0012\u0012,\u0005\u000e<\u0015U<l\n8\u0003(\"\u0014R\"\u0017/R\fP.\u0006}c\u0013\u0018!\u0012\u0012";
      f[80] = "ODR<{<\u0013\u001eU2\u001a-\u001fRd#{'\u001bTM\u0013s8\u0013R[?wBOI\u0001%|}\u0013\u0017\u0007;\u001a";
      f[81] = "lo}\u00190Hk{m\u0016\rƂUr,\u00194\u001blb\u007fO6u";
      f[82] = "]]?lljZI/cQХdBim/7\u000fO=va";
      f[83] = "ayM\u0003,[a*Fa.^P/G\u000e+H`H\u0013\u0003-\u001b72P\u0004-\u001a\f";
      f[84] = "E1\r$1+\u0005*[=[%P2?;;'G#d:!;G\u007fT1f$TN\u0004: pM6\\ 4w=6\u000f%>5\u0002q\u0003.\"J";
      f[85] = "-I\u0011_O{*]\u0001PrГ\u0014\u0003\u0002ZC%x\u0000\u001fG\rFkW\u0017]\u000e-uVJ9";
      f[86] = "^^y\u001d'r\u001f\bn\u0018\u001e)\u001b'j\\\u007f6\rn:B|v[\u0014yE|w`";
      f[87] = "(o7Eh}/{'JUӕ\u0011}!\u001b+.)mb\u00135";
      f[88] = "\u0016\u0015\u001ac{\"\u0000D\u001azK9\u0007~\u001an/&R\u0012@z0:";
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
               var12 = D(1189830774559576L, 0L);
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
               var23 = D(1189830774559576L, 0L);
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
               var23 = D(1189830774559576L, 0L);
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
         if (var8 != 195 && var8 != 163 && var8 != 165 && var8 != 213) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 243) {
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
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_420DCF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
