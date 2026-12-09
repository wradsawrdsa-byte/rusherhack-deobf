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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_107C0D;
import org.rusherhack.client.impl.events.game.C_F3E832;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_CC6D98 extends ToggleableModule {
   private final BooleanSetting ѐ;
   private final BooleanSetting Ǜ;
   public boolean Ǡ;
   private final BooleanSetting ϓ;
   public static Module_CC6D98 Ֆ;
   private final BooleanSetting у;
   private final EnumSetting<Enum_F37D84> Ǔ;
   private final BooleanSetting ӈ;
   private final BooleanSetting Ǧ;
   private final BooleanSetting ļ;
   private static final long a = C_D10D50.a(2667846038522883646L, -3867181077088878550L, MethodHandles.lookup().lookupClass()).a(213027065638910L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[133];
   private static final String[] k = new String[133];

   @Override
   public void onDisable() {
      long var1 = a ^ 111283911266086L;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      long var10002 = -4157750657363158107L;
      this.Ǡ = (boolean)var10001;
   }

   @Subscribe
   private void Ο(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 003: ldc2_w 94518072971728
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2831843705883050621
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -2831171415887037294
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_CC6D98.у Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -2836429079757699631
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -2829116722126722648
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 07d
      // 03b: ifeq 0a1
      // 03e: goto 04e
      // 041: ldc2_w -2829495035021458969
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w -2830173933627218791
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/Module_CC6D98.Ǧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 058: ldc2_w -2836429079757699631
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 061: checkcast java/lang/Boolean
      // 064: ldc2_w -2829116722126722648
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06d: goto 07d
      // 070: ldc2_w -2829495035021458969
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 4
      // 07f: ifnull 09e
      // 082: ifeq 0a1
      // 085: goto 095
      // 088: ldc2_w -2829495035021458969
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: ldc2_w -2829316921986120736
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.isStuck ()Z
      // 09e: ifne 0a2
      // 0a1: return
      // 0a2: ldc2_w -2842888236465301152
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ab: ldc2_w -2831548407833475758
      // 0ae: lload 2
      // 0af: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: aconst_null
      // 0b5: ldc2_w -2829620304709131189
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 0be: ldc2_w -2829236504775121322
      // 0c1: lload 2
      // 0c2: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 1
      // 0c8: aload 4
      // 0ca: ifnull 10a
      // 0cd: ldc2_w -2828399697446419592
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getfield org/rusherhack/client/impl/Module_CC6D98.Ǔ Lorg/rusherhack/core/setting/EnumSetting;
      // 0d6: ldc2_w -2836429079757699631
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0df: ldc2_w -2836514057832084758
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/impl/Enum_F37D84.GRIM Lorg/rusherhack/client/impl/Enum_F37D84;
      // 0e8: if_acmpeq 109
      // 0eb: goto 0fb
      // 0ee: ldc2_w -2829495035021458969
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: return
      // 0fc: ldc2_w -2829495035021458969
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: aload 1
      // 10a: ldc2_w -2829958365014155187
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual org/rusherhack/client/impl/Module_CC6D98.ԧ ()Ljava/util/List;
      // 113: ldc2_w -2829075970873266725
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 11e: dup
      // 11f: astore 0
      // 120: ldc2_w -2830847993593915927
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12b: ifeq 182
      // 12e: aload 0
      // 12f: ldc2_w -2831337165611764156
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 13a: checkcast net/minecraft/class_2338
      // 13d: astore 5
      // 13f: ldc2_w -2842888236465301152
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 148: ldc2_w -2831548407833475758
      // 14b: lload 2
      // 14c: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w -2831926663894485250
      // 154: lload 2
      // 155: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: new net/minecraft/class_2846
      // 15d: dup
      // 15e: ldc2_w -2831997963343356905
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: getstatic net/minecraft/class_2846$class_2847.field_12973 Lnet/minecraft/class_2846$class_2847;
      // 167: aload 5
      // 169: ldc2_w -2830457843329258928
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 172: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 175: ldc2_w -2828716535342696211
      // 178: lload 2
      // 179: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: aload 0
      // 17f: goto 120
      // 182: return
   }

   @Subscribe(
      priority = -100
   )
   private void Ŭ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 003: ldc2_w 129037721319331
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 9133411689311149040
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 015: aload 1
      // 016: bipush 3
      // 017: bipush 2
      // 018: ishr
      // 019: bipush 1
      // 01a: dup
      // 01b: pop2
      // 01c: ldc2_w 9136013243510317856
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: putfield org/rusherhack/client/impl/Module_CC6D98.Ǡ Z
      // 025: astore 4
      // 027: ldc2_w 9151077615283076883
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: ldc2_w 9135394703907480353
      // 033: lload 2
      // 034: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 9136313970170188185
      // 03c: lload 2
      // 03d: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 4
      // 044: ifnull 07a
      // 047: ifeq 05b
      // 04a: goto 05a
      // 04d: ldc2_w 9135760668055578516
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: return
      // 05b: aload 1
      // 05c: ldc2_w 9135663002148816448
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getfield org/rusherhack/client/impl/Module_CC6D98.ӈ Lorg/rusherhack/core/setting/BooleanSetting;
      // 065: ldc2_w 9138325271837205410
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06e: checkcast java/lang/Boolean
      // 071: ldc2_w 9137757437705867227
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 07a: aload 4
      // 07c: ifnull 0bd
      // 07f: ifeq 0d5
      // 082: goto 092
      // 085: ldc2_w 9135760668055578516
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: ldc2_w 9151077615283076883
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09b: ldc2_w 9135394703907480353
      // 09e: lload 2
      // 09f: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w 9134429770573040321
      // 0a7: lload 2
      // 0a8: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: goto 0bd
      // 0b0: ldc2_w 9135760668055578516
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast net/minecraft/class_151
      // 0b9: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bc: athrow
      // 0bd: aload 4
      // 0bf: ifnull 10a
      // 0c2: ifne 0d6
      // 0c5: goto 0d5
      // 0c8: ldc2_w 9135760668055578516
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: return
      // 0d6: aload 1
      // 0d7: aload 4
      // 0d9: ifnull 3c5
      // 0dc: ldc2_w 9136855696153961739
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/Module_CC6D98.Ǔ Lorg/rusherhack/core/setting/EnumSetting;
      // 0e5: ldc2_w 9138325271837205410
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ee: checkcast org/rusherhack/client/impl/Enum_F37D84
      // 0f1: ldc2_w 9137863859420981456
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual java/lang/Enum.ordinal ()I
      // 0fa: goto 10a
      // 0fd: ldc2_w 9135760668055578516
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: tableswitch 698 0 2 26 237 646
      // 124: ldc2_w 9151077615283076883
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12d: bipush 0
      // 12e: ifne 38d
      // 131: ldc2_w 9135394703907480353
      // 134: lload 2
      // 135: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w 9135112693945523490
      // 13d: lload 2
      // 13e: invokedynamic T (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: bipush 2
      // 144: bipush 1
      // 145: dup
      // 146: pop2
      // 147: aload 4
      // 149: ifnull 19e
      // 14c: goto 15c
      // 14f: ldc2_w 9135760668055578516
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast net/minecraft/class_151
      // 158: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15b: athrow
      // 15c: if_icmple 1f6
      // 15f: goto 16f
      // 162: ldc2_w 9135760668055578516
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: ldc2_w 9151077615283076883
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 178: ldc2_w 9135394703907480353
      // 17b: lload 2
      // 17c: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w 9135112693945523490
      // 184: lload 2
      // 185: invokedynamic T (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: bipush 3
      // 18b: bipush 1
      // 18c: dup
      // 18d: pop2
      // 18e: goto 19e
      // 191: ldc2_w 9135760668055578516
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast net/minecraft/class_151
      // 19a: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19d: athrow
      // 19e: irem
      // 19f: aload 4
      // 1a1: ifnull 1f3
      // 1a4: ifeq 1f6
      // 1a7: goto 1b7
      // 1aa: ldc2_w 9135760668055578516
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: checkcast net/minecraft/class_151
      // 1b3: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b6: athrow
      // 1b7: ldc2_w 9151077615283076883
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c0: ldc2_w 9135394703907480353
      // 1c3: lload 2
      // 1c4: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w 9135112693945523490
      // 1cc: lload 2
      // 1cd: invokedynamic T (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: sipush 8634
      // 1d5: ldc2_w 1670256306080027977
      // 1d8: lload 2
      // 1d9: lxor
      // 1da: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_CC6D98.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: bipush 1
      // 1e0: dup
      // 1e1: pop2
      // 1e2: irem
      // 1e3: goto 1f3
      // 1e6: ldc2_w 9135760668055578516
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: checkcast net/minecraft/class_151
      // 1ef: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f2: athrow
      // 1f3: ifne 3c4
      // 1f6: return
      // 1f7: ldc2_w 9137017014037010641
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: getstatic org/rusherhack/client/impl/C_C2553A.ÿ [I
      // 200: ldc2_w 9151077615283076883
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 209: ldc2_w 9135394703907480353
      // 20c: lload 2
      // 20d: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w 9134002449124583133
      // 215: lload 2
      // 216: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_1268; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w 9137127141611185287
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: invokevirtual java/lang/Enum.ordinal ()I
      // 224: iaload
      // 225: lookupswitch 357 2 1 27 2 229
      // 240: ldc2_w 9136949915249203922
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 249: goto 259
      // 24c: ldc2_w 9135760668055578516
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast net/minecraft/class_151
      // 255: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 258: athrow
      // 259: bipush 0
      // 25a: ifne 307
      // 25d: astore 0
      // 25e: ldc2_w 9151077615283076883
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 267: ldc2_w 9135394703907480353
      // 26a: lload 2
      // 26b: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 4
      // 272: ifnull 2bc
      // 275: aload 0
      // 276: ldc2_w 9135338719696568716
      // 279: lload 2
      // 27a: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: aconst_null
      // 280: ldc2_w 9133905292250356677
      // 283: lload 2
      // 284: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: ifeq 2aa
      // 28c: goto 29c
      // 28f: ldc2_w 9135760668055578516
      // 292: lload 2
      // 293: pop2
      // 294: pop2
      // 295: checkcast net/minecraft/class_151
      // 298: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29b: athrow
      // 29c: return
      // 29d: ldc2_w 9135760668055578516
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast net/minecraft/class_151
      // 2a6: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a9: athrow
      // 2aa: ldc2_w 9151077615283076883
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b3: ldc2_w 9135394703907480353
      // 2b6: lload 2
      // 2b7: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ldc2_w 9133820221943713933
      // 2bf: lload 2
      // 2c0: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: new net/minecraft/class_2886
      // 2c8: dup
      // 2c9: aload 0
      // 2ca: bipush 2
      // 2cb: bipush 5
      // 2cc: iand
      // 2cd: bipush 1
      // 2ce: dup
      // 2cf: pop2
      // 2d0: ldc2_w 9151299685229606620
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 2d9: ldc2_w 9134279365598927456
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: invokeinterface org/rusherhack/client/api/system/IServerState.getPlayerYaw ()F 1
      // 2e4: ldc2_w 9151299685229606620
      // 2e7: lload 2
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 2ed: ldc2_w 9134501657907460691
      // 2f0: lload 2
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: invokeinterface org/rusherhack/client/api/system/IServerState.getPlayerPitch ()F 1
      // 2f8: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // 2fb: ldc2_w 9137031653749644958
      // 2fe: lload 2
      // 2ff: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: goto 3c4
      // 307: goto 259
      // 30a: ldc2_w 9151077615283076883
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 313: ldc2_w 9135394703907480353
      // 316: lload 2
      // 317: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w 9133820221943713933
      // 31f: lload 2
      // 320: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: new net/minecraft/class_2868
      // 328: dup
      // 329: ldc2_w 9133626321997584614
      // 32c: lload 2
      // 32d: pop2
      // 32e: pop2
      // 32f: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 332: sipush 24677
      // 335: ldc2_w 8849585207222031511
      // 338: lload 2
      // 339: lxor
      // 33a: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_CC6D98.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: bipush 1
      // 340: dup
      // 341: pop2
      // 342: irem
      // 343: bipush 2
      // 344: bipush 3
      // 345: ixor
      // 346: dup
      // 347: dup
      // 348: pop2
      // 349: iadd
      // 34a: invokespecial net/minecraft/class_2868.<init> (I)V
      // 34d: ldc2_w 9137031653749644958
      // 350: lload 2
      // 351: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: ldc2_w 9151077615283076883
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 35f: ldc2_w 9135394703907480353
      // 362: lload 2
      // 363: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: ldc2_w 9133820221943713933
      // 36b: lload 2
      // 36c: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: new net/minecraft/class_2868
      // 374: dup
      // 375: ldc2_w 9133626321997584614
      // 378: lload 2
      // 379: pop2
      // 37a: pop2
      // 37b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 37e: invokespecial net/minecraft/class_2868.<init> (I)V
      // 381: ldc2_w 9137031653749644958
      // 384: lload 2
      // 385: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: goto 3c4
      // 38d: goto 12d
      // 390: ldc2_w 9151077615283076883
      // 393: lload 2
      // 394: pop2
      // 395: pop2
      // 396: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 399: ldc2_w 9135394703907480353
      // 39c: lload 2
      // 39d: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: ldc2_w 9133820221943713933
      // 3a5: lload 2
      // 3a6: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: new net/minecraft/class_2868
      // 3ae: dup
      // 3af: ldc2_w 9133626321997584614
      // 3b2: lload 2
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 3b8: invokespecial net/minecraft/class_2868.<init> (I)V
      // 3bb: ldc2_w 9137031653749644958
      // 3be: lload 2
      // 3bf: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_CC6D98.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: aload 1
      // 3c5: bipush 3
      // 3c6: bipush 1
      // 3c7: ishr
      // 3c8: dup
      // 3c9: dup
      // 3ca: pop2
      // 3cb: ldc2_w 9136013243510317856
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: putfield org/rusherhack/client/impl/Module_CC6D98.Ǡ Z
      // 3d4: return
   }

   @Subscribe
   private void Ö(C_107C0D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 03: ldc2_w 58741049470098
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1877678075015921471
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -1875810804790918704
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_CC6D98.у Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w -1882334917111744365
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w -1873895680279456534
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 6e
      // 3b: ifne 4f
      // 3e: goto 4e
      // 41: ldc2_w -1875188649485026139
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: return
      // 4f: aload 1
      // 50: ldc2_w -1874432465912111676
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: getfield org/rusherhack/client/impl/Module_CC6D98.Ǜ Lorg/rusherhack/core/setting/BooleanSetting;
      // 59: ldc2_w -1882334917111744365
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 62: checkcast java/lang/Boolean
      // 65: ldc2_w -1873895680279456534
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6e: aload 4
      // 70: ifnull c1
      // 73: ifeq cf
      // 76: goto 86
      // 79: ldc2_w -1875188649485026139
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: aload 0
      // 87: aload 4
      // 89: ifnull c5
      // 8c: goto 9c
      // 8f: ldc2_w -1875188649485026139
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: ldc2_w -1881965125777866746
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual org/rusherhack/client/impl/events/game/C_107C0D.ҭ ()Lnet/minecraft/class_2248;
      // a5: ldc2_w -1876741590591101778
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: getstatic net/minecraft/class_2246.field_10114 Lnet/minecraft/class_2248;
      // ae: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // b1: goto c1
      // b4: ldc2_w -1875188649485026139
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_151
      // bd: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c0: athrow
      // c1: ifeq cf
      // c4: aload 0
      // c5: fconst_1
      // c6: ldc2_w -1877512644693383050
      // c9: lload 2
      // ca: pop2
      // cb: pop2
      // cc: invokevirtual org/rusherhack/client/impl/events/game/C_107C0D.Ǐ (F)V
      // cf: return
   }

   public boolean Ʋ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 03: ldc2_w 79973108197156
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7946417295913683831
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 7946491659238855073
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 1c: aload 3
      // 1d: ifnull 7c
      // 20: ifeq 78
      // 23: goto 33
      // 26: ldc2_w 7948712653194409747
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 7948464408148865959
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Module_CC6D98.Ǡ Z
      // 3d: aload 3
      // 3e: ifnull 7c
      // 41: goto 51
      // 44: ldc2_w 7948712653194409747
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: ifeq 78
      // 54: goto 64
      // 57: ldc2_w 7948712653194409747
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 2
      // 65: bipush 3
      // 66: ixor
      // 67: dup
      // 68: dup
      // 69: pop2
      // 6a: ireturn
      // 6b: ldc2_w 7948712653194409747
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: bipush 0
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
   }

   @Subscribe
   private void ɤ(C_F3E832 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 003: ldc2_w 23981823477156
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 920710276222937591
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 919271581206440166
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_CC6D98.у Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 925132376480125349
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 921185606199885276
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 06e
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w 923199959454143891
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: return
      // 04f: aload 1
      // 050: ldc2_w 920056051037312268
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_CC6D98.ѐ Lorg/rusherhack/core/setting/BooleanSetting;
      // 059: ldc2_w 925132376480125349
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 062: checkcast java/lang/Boolean
      // 065: ldc2_w 921185606199885276
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06e: aload 4
      // 070: ifnull 18d
      // 073: ifeq 18c
      // 076: goto 086
      // 079: ldc2_w 923199959454143891
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast net/minecraft/class_151
      // 082: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 085: athrow
      // 086: aload 0
      // 087: ldc2_w 922675963622862133
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ɓ ()Lnet/minecraft/class_2248;
      // 090: instanceof net/minecraft/class_2386
      // 093: aload 4
      // 095: ifnull 189
      // 098: goto 0a8
      // 09b: ldc2_w 923199959454143891
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: ifne 175
      // 0ab: goto 0bb
      // 0ae: ldc2_w 923199959454143891
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: ldc2_w 922675963622862133
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ɓ ()Lnet/minecraft/class_2248;
      // 0c5: ldc2_w 924905472679141700
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic net/minecraft/class_2246.field_10225 Lnet/minecraft/class_2248;
      // 0ce: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0d1: aload 4
      // 0d3: ifnull 189
      // 0d6: goto 0e6
      // 0d9: ldc2_w 923199959454143891
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: ifne 175
      // 0e9: goto 0f9
      // 0ec: ldc2_w 923199959454143891
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast net/minecraft/class_151
      // 0f5: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: ldc2_w 922675963622862133
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ɓ ()Lnet/minecraft/class_2248;
      // 103: ldc2_w 921947546574216875
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: getstatic net/minecraft/class_2246.field_10110 Lnet/minecraft/class_2248;
      // 10c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 10f: aload 4
      // 111: ifnull 189
      // 114: goto 124
      // 117: ldc2_w 923199959454143891
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: ifne 175
      // 127: goto 137
      // 12a: ldc2_w 923199959454143891
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast net/minecraft/class_151
      // 133: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 136: athrow
      // 137: aload 0
      // 138: ldc2_w 922675963622862133
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ɓ ()Lnet/minecraft/class_2248;
      // 141: ldc2_w 922373456893925175
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: getstatic net/minecraft/class_2246.field_10384 Lnet/minecraft/class_2248;
      // 14a: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 14d: aload 4
      // 14f: ifnull 18d
      // 152: goto 162
      // 155: ldc2_w 923199959454143891
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: ifeq 18c
      // 165: goto 175
      // 168: ldc2_w 923199959454143891
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: bipush 1
      // 176: dup
      // 177: dup
      // 178: pop2
      // 179: goto 189
      // 17c: ldc2_w 923199959454143891
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast net/minecraft/class_151
      // 185: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 188: athrow
      // 189: goto 190
      // 18c: bipush 0
      // 18d: bipush 1
      // 18e: dup
      // 18f: pop2
      // 190: istore 5
      // 192: iload 5
      // 194: aload 4
      // 196: ifnull 1e6
      // 199: ifeq 1c7
      // 19c: goto 1ac
      // 19f: ldc2_w 923199959454143891
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: checkcast net/minecraft/class_151
      // 1a8: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: ldc_w 0.6
      // 1b0: ldc2_w 919954558148644115
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ġ (F)V
      // 1b9: return
      // 1ba: ldc2_w 923199959454143891
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast net/minecraft/class_151
      // 1c3: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c6: athrow
      // 1c7: aload 1
      // 1c8: ldc2_w 921304663963520717
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: getfield org/rusherhack/client/impl/Module_CC6D98.ϓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d1: ldc2_w 925132376480125349
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1da: checkcast java/lang/Boolean
      // 1dd: ldc2_w 921185606199885276
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e6: aload 4
      // 1e8: ifnull 253
      // 1eb: ifeq 252
      // 1ee: goto 1fe
      // 1f1: ldc2_w 923199959454143891
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_151
      // 1fa: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fd: athrow
      // 1fe: aload 0
      // 1ff: ldc2_w 922675963622862133
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ɓ ()Lnet/minecraft/class_2248;
      // 208: ldc2_w 921415765498900609
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: getstatic net/minecraft/class_2246.field_10030 Lnet/minecraft/class_2248;
      // 211: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 214: aload 4
      // 216: ifnull 253
      // 219: goto 229
      // 21c: ldc2_w 923199959454143891
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: checkcast net/minecraft/class_151
      // 225: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 228: athrow
      // 229: ifeq 252
      // 22c: goto 23c
      // 22f: ldc2_w 923199959454143891
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: checkcast net/minecraft/class_151
      // 238: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23b: athrow
      // 23c: bipush 3
      // 23d: bipush 5
      // 23e: iand
      // 23f: dup
      // 240: dup
      // 241: pop2
      // 242: goto 256
      // 245: ldc2_w 923199959454143891
      // 248: lload 2
      // 249: pop2
      // 24a: pop2
      // 24b: checkcast net/minecraft/class_151
      // 24e: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 251: athrow
      // 252: bipush 0
      // 253: bipush 1
      // 254: dup
      // 255: pop2
      // 256: istore 5
      // 258: iload 5
      // 25a: ifeq 27a
      // 25d: aload 0
      // 25e: ldc_w 0.6
      // 261: ldc2_w 919954558148644115
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: invokevirtual org/rusherhack/client/impl/events/game/C_F3E832.ġ (F)V
      // 26a: goto 27a
      // 26d: ldc2_w 923199959454143891
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: checkcast net/minecraft/class_151
      // 276: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 279: athrow
      // 27a: return
   }

   public Module_CC6D98() {
      long var1 = a ^ 127615542335571L;
      int var10010 = 18006;
      long var10011 = 4949573274991706296L ^ var1;
      short var51 = 22278;
      long var10012 = 2931012290409550313L ^ var1;
      var10012 = 5846074364193021998L;
      super("NoSlow", "Removes item slow down", ModuleCategory.MOVEMENT);
      short var59 = 30051;
      long var10013 = 1908638341390562178L ^ var1;
      var10013 = 5845908330229303953L;
      var10013 = 5840993783716148681L;
      this.Ǔ = new EnumSetting<>("Mode", Enum_F37D84.NEW_GRIM);
      short var52 = 29282;
      var10012 = 2982886119441233025L ^ var1;
      var10012 = 5853117661735462555L;
      int var62 = 4 ^ 5;
      int var10014 = 4 ^ 5;
      var10013 = 5853400241967084731L;
      this.ӈ = new BooleanSetting("Items", Boolean.valueOf((boolean)var62));
      var10010 = (short)29358;
      var10011 = 941286596413977675L ^ var1;
      var10011 = 5845908330229303953L;
      int var55 = 3 >> 1;
      int var68 = 3 >> 1;
      var10012 = 5853400241967084731L;
      this.у = new BooleanSetting("Blocks", Boolean.valueOf((boolean)var55));
      int var10009 = 10197;
      long var46 = 6200792552035819825L ^ var1;
      long var47 = 5853117661735462555L;
      var10010 = 3 & 4;
      boolean var64 = true;
      var10011 = 5853400241967084731L;
      this.ѐ = new BooleanSetting("Ice", Boolean.valueOf((boolean)var10010));
      int var10008 = 14919;
      long var40 = 5842193652592360609L ^ var1;
      long var41 = 5845908330229303953L;
      var10009 = 3 >> 1;
      int var57 = 3 >> 1;
      long var49 = 5853400241967084731L;
      this.Ǧ = new BooleanSetting("Webs", Boolean.valueOf((boolean)var10009));
      int var10007 = 26713;
      long var35 = 2509896148602285753L ^ var1;
      long var36 = 5853117661735462555L;
      var10008 = 2 & 5;
      boolean var50 = true;
      long var43 = 5853400241967084731L;
      this.Ǜ = new BooleanSetting("SoulSand", Boolean.valueOf((boolean)var10008));
      int var10006 = 30621;
      long var31 = 3964575908253331834L ^ var1;
      long var32 = 5845908330229303953L;
      var10007 = 3 >> 2;
      boolean var44 = true;
      long var38 = 5853400241967084731L;
      this.ϓ = new BooleanSetting("SlimeBlocks", Boolean.valueOf((boolean)var10007));
      short var10005 = 15365;
      long var28 = 3563935937800878823L ^ var1;
      long var29 = 5853117661735462555L;
      var10006 = 3 & 4;
      boolean var39 = true;
      long var34 = 5853400241967084731L;
      this.ļ = new BooleanSetting("Sneak", Boolean.valueOf((boolean)var10006));
      long var10002 = 5851485554443795141L;
      Ֆ = this;
      long var10001 = 5852015942404125969L;
      BooleanSetting var10000 = this.у;
      int var10003 = 1;
      Setting[] var3 = new Setting[4];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var12 = 1;
      long var13 = 5851253188048931067L;
      var3[var10003] = this.ѐ;
      var10003 = 5 >> 2;
      var12 = 5 >> 2;
      long var15 = 5853010642062011674L;
      var3[var10003] = this.Ǧ;
      int var16 = 1;
      long var17 = 5854095563266189573L;
      var3[2] = this.Ǜ;
      var16 = (boolean)1;
      long var19 = 5854187392096047930L;
      var3[3] = this.ϓ;
      e<"T">(var10000, var3, 5846465875472593225L, var1);
      int var8 = 1;
      Setting[] var4 = new Setting[4];
      var8 = (boolean)1;
      var8 = 3 & 4;
      var16 = (boolean)1;
      long var21 = 5853730171409517307L;
      var4[var8] = this.Ǔ;
      var8 = 3 >> 1;
      var16 = 3 >> 1;
      long var23 = 5852538027143424432L;
      var4[var8] = this.ӈ;
      boolean var24 = true;
      long var25 = 5852015942404125969L;
      var4[2] = this.у;
      var24 = true;
      long var27 = 5845968371682711280L;
      var4[3] = this.ļ;
      e<"T">(this, var4, 5851790358607594142L, var1);
   }

   private List<class_2338> ԧ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 003: ldc2_w 100613136271764
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -9153764909069146681
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: new java/util/ArrayList
      // 017: dup
      // 018: invokespecial java/util/ArrayList.<init> ()V
      // 01b: astore 4
      // 01d: astore 3
      // 01e: ldc2_w -9167070163268533980
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 027: ldc2_w -9155712700639732458
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 030: ldc2_w -9153791718376071129
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 039: dup
      // 03a: astore 0
      // 03b: ldc2_w -9151642660181305264
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: getfield net/minecraft/class_238.field_1323 D
      // 044: dconst_1
      // 045: dsub
      // 046: ldc2_w -9151333293336644348
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 04f: aload 0
      // 050: ldc2_w -9154495197389189638
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: getfield net/minecraft/class_238.field_1322 D
      // 059: dconst_1
      // 05a: dsub
      // 05b: ldc2_w -9151333293336644348
      // 05e: lload 1
      // 05f: pop2
      // 060: pop2
      // 061: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 064: aload 0
      // 065: ldc2_w -9154011020800095441
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: getfield net/minecraft/class_238.field_1321 D
      // 06e: dconst_1
      // 06f: dsub
      // 070: ldc2_w -9151333293336644348
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 079: aload 0
      // 07a: ldc2_w -9152214338174577215
      // 07d: lload 1
      // 07e: pop2
      // 07f: pop2
      // 080: getfield net/minecraft/class_238.field_1320 D
      // 083: dconst_1
      // 084: dadd
      // 085: ldc2_w -9151333293336644348
      // 088: lload 1
      // 089: pop2
      // 08a: pop2
      // 08b: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 08e: aload 0
      // 08f: ldc2_w -9152596693149587486
      // 092: lload 1
      // 093: pop2
      // 094: pop2
      // 095: getfield net/minecraft/class_238.field_1325 D
      // 098: dconst_1
      // 099: dadd
      // 09a: ldc2_w -9151333293336644348
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0a3: aload 0
      // 0a4: ldc2_w -9158249531521450815
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getfield net/minecraft/class_238.field_1324 D
      // 0ad: dconst_1
      // 0ae: dadd
      // 0af: ldc2_w -9151333293336644348
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0b8: ldc2_w -9166894211071154602
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokestatic net/minecraft/class_2338.method_10094 (IIIIII)Ljava/lang/Iterable;
      // 0c1: ldc2_w -9155324513144738888
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0cc: astore 0
      // 0cd: aload 0
      // 0ce: ldc2_w -9155043123127104083
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d9: ifeq 254
      // 0dc: aload 0
      // 0dd: ldc2_w -9155501734438883840
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e8: checkcast net/minecraft/class_2338
      // 0eb: astore 6
      // 0ed: ldc2_w -9167070163268533980
      // 0f0: lload 1
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f6: ldc2_w -9155712700639732458
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ff: ldc2_w -9153791718376071129
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 108: new net/minecraft/class_238
      // 10b: dup
      // 10c: aload 6
      // 10e: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 111: ldc2_w -9153111443867450666
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast net/minecraft/class_238
      // 11a: invokevirtual net/minecraft/class_238.method_994 (Lnet/minecraft/class_238;)Z
      // 11d: aload 3
      // 11e: ifnull 150
      // 121: ifne 145
      // 124: goto 134
      // 127: ldc2_w -9151434054941943389
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast net/minecraft/class_151
      // 130: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 133: athrow
      // 134: aload 0
      // 135: goto 0ce
      // 138: ldc2_w -9151434054941943389
      // 13b: lload 1
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 6
      // 147: ldc2_w -9166757103036041285
      // 14a: lload 1
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 150: ldc2_w -9151820200916763056
      // 153: lload 1
      // 154: pop2
      // 155: pop2
      // 156: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMaxY ()I
      // 159: if_icmpgt 0cd
      // 15c: aload 6
      // 15e: ldc2_w -9166757103036041285
      // 161: lload 1
      // 162: pop2
      // 163: pop2
      // 164: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 167: ldc2_w -9155175730280710779
      // 16a: lload 1
      // 16b: pop2
      // 16c: pop2
      // 16d: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 170: aload 3
      // 171: ifnull 159
      // 174: if_icmpge 188
      // 177: aload 0
      // 178: goto 0ce
      // 17b: ldc2_w -9151434054941943389
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: ldc2_w -9167070163268533980
      // 18b: lload 1
      // 18c: pop2
      // 18d: pop2
      // 18e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 191: ldc2_w -9153450817787457447
      // 194: lload 1
      // 195: pop2
      // 196: pop2
      // 197: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 19a: aload 6
      // 19c: ldc2_w -9154734668253229879
      // 19f: lload 1
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: checkcast net/minecraft/class_2338
      // 1a5: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 1a8: ldc2_w -9155552153651312392
      // 1ab: lload 1
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 1b1: dup
      // 1b2: astore 7
      // 1b4: instanceof net/minecraft/class_5635
      // 1b7: aload 3
      // 1b8: ifnull 24f
      // 1bb: ifne 237
      // 1be: goto 1ce
      // 1c1: ldc2_w -9151434054941943389
      // 1c4: lload 1
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: checkcast net/minecraft/class_151
      // 1ca: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cd: athrow
      // 1ce: aload 7
      // 1d0: instanceof net/minecraft/class_3830
      // 1d3: aload 3
      // 1d4: ifnull 24f
      // 1d7: goto 1e7
      // 1da: ldc2_w -9151434054941943389
      // 1dd: lload 1
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast net/minecraft/class_151
      // 1e3: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e6: athrow
      // 1e7: ifne 237
      // 1ea: goto 1fa
      // 1ed: ldc2_w -9151434054941943389
      // 1f0: lload 1
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast net/minecraft/class_151
      // 1f6: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f9: athrow
      // 1fa: aload 7
      // 1fc: instanceof net/minecraft/class_2560
      // 1ff: aload 3
      // 200: ifnull 24f
      // 203: goto 213
      // 206: ldc2_w -9151434054941943389
      // 209: lload 1
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: ifne 237
      // 216: goto 226
      // 219: ldc2_w -9151434054941943389
      // 21c: lload 1
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast net/minecraft/class_151
      // 222: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 225: athrow
      // 226: aload 0
      // 227: goto 0ce
      // 22a: ldc2_w -9151434054941943389
      // 22d: lload 1
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast net/minecraft/class_151
      // 233: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 236: athrow
      // 237: aload 4
      // 239: aload 6
      // 23b: ldc2_w -9154153344258740889
      // 23e: lload 1
      // 23f: pop2
      // 240: pop2
      // 241: invokevirtual net/minecraft/class_2338.method_10062 ()Lnet/minecraft/class_2338;
      // 244: ldc2_w -9154244876091279929
      // 247: lload 1
      // 248: pop2
      // 249: pop2
      // 24a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 24f: pop
      // 250: aload 0
      // 251: goto 0ce
      // 254: aload 4
      // 256: areturn
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 73162012944660L;
      long var10001 = 2340629396764933052L;
      var10001 = 2337560650114501114L;
      return this.Ǔ.getDisplayValue();
   }

   public boolean ɜ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_CC6D98.a J
      // 03: ldc2_w 5827521158880
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2917464368007073101
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -2917257239713945499
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 1c: aload 3
      // 1d: ifnull 91
      // 20: ifeq 8d
      // 23: goto 33
      // 26: ldc2_w -2915009853175984425
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -2913129536938536893
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Module_CC6D98.ļ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d: ldc2_w -2913078551734760735
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 46: checkcast java/lang/Boolean
      // 49: ldc2_w -2914772412984007016
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 52: aload 3
      // 53: ifnull 91
      // 56: goto 66
      // 59: ldc2_w -2915009853175984425
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifeq 8d
      // 69: goto 79
      // 6c: ldc2_w -2915009853175984425
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: bipush 5
      // 7a: bipush 2
      // 7b: ishr
      // 7c: dup
      // 7d: dup
      // 7e: pop2
      // 7f: ireturn
      // 80: ldc2_w -2915009853175984425
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: bipush 0
      // 8e: bipush 1
      // 8f: dup
      // 90: pop2
      // 91: ireturn
   }

   static {
      b();
      long var11 = a ^ 136187785566255L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "C\u0081¨860e×òG\u001c»L¶ìÎÅ\u001f\u008cç½\u008búÀ\u00ad8{<\bý>â\u0010Ég\u0096bC\u0002µL\u0013\u00adHÆh\u0019Ëà\u0010fgÏyu\u000eo\u001d¯-íÄ\t\u000e4#\u0010@?àCÛÍO\u0002Ë \u0095æs8\u009ay\u0010î¶\u009b&e??Xµt5Ü\u0086\u0013ì5\u0010®mr\u009f©Ñ\bpª6|\u0093gNXÜ\u0010¥kßÅ®¬Äo_>·Á«ëÎî  >ÃN\u0003\u0012\u0001øÏÍ_{<PéhõQ\u009fÍ\u001c\u000bðq\u0083[\u007f¾\u008dw q";
      int var19 = "C\u0081¨860e×òG\u001c»L¶ìÎÅ\u001f\u008cç½\u008búÀ\u00ad8{<\bý>â\u0010Ég\u0096bC\u0002µL\u0013\u00adHÆh\u0019Ëà\u0010fgÏyu\u000eo\u001d¯-íÄ\t\u000e4#\u0010@?àCÛÍO\u0002Ë \u0095æs8\u009ay\u0010î¶\u009b&e??Xµt5Ü\u0086\u0013ì5\u0010®mr\u009f©Ñ\bpª6|\u0093gNXÜ\u0010¥kßÅ®¬Äo_>·Á«ëÎî  >ÃN\u0003\u0012\u0001øÏÍ_{<PéhõQ\u009fÍ\u001c\u000bðq\u0083[\u007f¾\u008dw q"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[10];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "õ\u008c3ù\"Û\u009e¸\u0096a¥.\u0081óÖD";
                     int var5 = "õ\u008c3ù\"Û\u009e¸\u0096a¥.\u0081óÖD".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\u0010\u0006w\u0015Z's#Íe\u0016.+éz¯ñA\u008cå\u0090ñ<\u0093/\u0083ý\u0088z\u0085µñ\u0093¯%V\\ÞáR\u00102\u008b \u0015ÝÀÙc\u0014³üS\u0099LQ\u0088";
                  var19 = "\u0010\u0006w\u0015Z's#Íe\u0016.+éz¯ñA\u008cå\u0090ñ<\u0093/\u0083ý\u0088z\u0085µñ\u0093¯%V\\ÞáR\u00102\u008b \u0015ÝÀÙc\u0014³üS\u0099LQ\u0088"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22472;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_CC6D98", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_CC6D98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18989;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_CC6D98", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_CC6D98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 8;
               case 2 -> 56;
               case 3 -> 37;
               case 4 -> 59;
               case 5 -> 13;
               case 6 -> 22;
               case 7 -> 52;
               case 8 -> 0;
               case 9 -> 1;
               case 10 -> 57;
               case 11 -> 55;
               case 12 -> 11;
               case 13 -> 21;
               case 14 -> 51;
               case 15 -> 54;
               case 16 -> 42;
               case 17 -> 60;
               case 18 -> 38;
               case 19 -> 63;
               case 20 -> 36;
               case 21 -> 26;
               case 22 -> 2;
               case 23 -> 29;
               case 24 -> 24;
               case 25 -> 45;
               case 26 -> 47;
               case 27 -> 12;
               case 28 -> 41;
               case 29 -> 62;
               case 30 -> 50;
               case 31 -> 34;
               case 32 -> 7;
               case 33 -> 18;
               case 34 -> 30;
               case 35 -> 3;
               case 36 -> 49;
               case 37 -> 17;
               case 38 -> 15;
               case 39 -> 4;
               case 40 -> 44;
               case 41 -> 39;
               case 42 -> 6;
               case 43 -> 48;
               case 44 -> 31;
               case 45 -> 61;
               case 46 -> 23;
               case 47 -> 20;
               case 48 -> 53;
               case 49 -> 58;
               case 50 -> 9;
               case 51 -> 16;
               case 52 -> 28;
               case 53 -> 46;
               case 54 -> 14;
               case 55 -> 19;
               case 56 -> 40;
               case 57 -> 10;
               case 58 -> 32;
               case 59 -> 27;
               case 60 -> 25;
               case 61 -> 33;
               case 62 -> 43;
               default -> 5;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "<:}*O*<:jvC%&qjhC0!\u0000?7\u0016";
      j[1] = "\u001e\u0000n]{\b\u001e\u0000y\u0001w\u0007\u0004Ky\u001fw\u0012\u0003:(F/W";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "TG\u0019\u0002C?H]\u001b^Y+X^PO]#^[\n\u0002X'KYPκ";
      j[4] = "'\u0005A'wS'\u0005V{{\\=NVe{I:?\u0004<+";
      j[5] = "\u0003@WrWh\u001fZU.M|\u000fY\u001e?Jo\t\u001cC9Qi\u0005\\Wr`s\u0019_c9Qi\u0005\\W";
      j[6] = "\u0004\u001ak:#S\u0004\u001a|f/\\\u001eQ|x/I\u0019 -'{\n";
      j[7] = "\u0019|\u001ee\r>\u0005f\u001c9\u0017*\u0015eW(\u0013\"\u0013`\re\u0016&\u0006bW˙";
      j[8] = "}mv\tt\u000f}maUx\u0000g&aKx\u0015`W1\u0016)";
      j[9] = "\u0011pM\u0012)'\u0011pZN%(\u000b;ZP%=\fJ\u000e\br";
      j[10] = "\tvfM\u0003\u0005\u0015ld\u0011\u0019\u0011\u0005o/\u0000\u001e\u0002\u0003*r\u0006\u0005\u0004\u000fjfM\"\u0015\u0012ph\r\u0016";
      j[11] = "esV!\u0011\u001en|Gnp\u0010ewC4";
      j[12] = "Tp\u007f*+NTphv'AN;hh'TIJ9<r\u0011\u001evge5Te'30q";
      j[13] = "S*\u0013m_\u000eM\"\t\"8\u000f\\9\u0004x\u001e\t";
      j[14] = "\u0016\u0005P';w\n\u001fR{!c\u001a\u001c\u0019j&p\u001cYDl=v\u0010\u0019P'\u000bm\u0016\u001bRh'Q\u001c\u0003C`'e";
      j[15] = "9w\u0014g\u001fZ%m\u0016;\u0005N5n]*\u0001F3k\u0007g\f_?+\u0006=\u0004C%+#%\fV3w&=\u0004C%";
      j[16] = boolean.class;
      k[16] = "java/lang/Boolean";
      j[17] = "8&P%O\u001e8&GyC\u0011\"mGgC\u0004%\u001c\u0016=\u001aG";
      j[18] = "\u0018C}\u001c\u0015l\u0018Cj@\u0019c\u0002\bj^\u0019v\u0005y;\u0006K";
      j[19] = "8wQ\\`r3x@\u0013\fq=zB\\ ";
      j[20] = "^$?Jue@,%\u0005\u0017yG1";
      j[21] = "0Bd\u0007&@,Xf[<T<[-J8\\:^w\u0007=X/\\-ř";
      j[22] = "-KnI\fZ\u0004rrS\u000e\u0006\u001efbPE\u0017\u0019ud\u0015\u0018\u0011\u0002shU\fZ%buO\u0002\u001a\u0011<";
      j[23] = "6\u0002\u0010\u0006tN*\u0018\u0012ZnZ:\u001bYKjR<\u001e\u0003\u0006gK0^0DiY8\u001c\u0004";
      j[24] = "&&_`P%&&H<\\*<mH\"\\?;\u001c\u001a|\u000bt";
      j[25] = "\u0005$KS\u0012G\u0005$\\\u000f\u001eH\u001fo\\\u0011\u001e]\u0018\u001e\u000eJF\u0017";
      j[26] = int.class;
      k[26] = "java/lang/Integer";
      j[27] = "Jy\u000b=\b\nVc\ta\u0012\u001eF`Bp\u0016\u0016@e\u0018=\u001b\u000fL%\u001fj\t\u000b@fBZ)\u001aW}\ta)\u000bD\u007f\t";
      j[28] = float.class;
      k[28] = "java/lang/Float";
      j[29] = " \u0004d6\u0010M<\u001efj\nY,\u001d-{\u000eQ*\u0018w6\u000bU?\u001a-ɨ";
      j[30] = "66";
      j[31] = "\u0010<T\u0004H7\f&VXR#\u001c%\u001dIV+\u001a G\u0004ð";
      j[32] = "j(V\u007fDlj(A#HcpcA=Hvw\u0012\u0010b\u0010";
      j[33] = "y\r\u0014\u0011 fe\u0017\u0016M:ru\u0014]\\>zs\u0011\u0007\u00113c\u007fQ\u0006K;\u007feQ:Q$vx\u000b\u001cM+Fb\u0016\u001fL";
      j[34] = "`\u001ch}\u0013\f|\u0006j!\t\u0018l\u0005!0\r\u0010j\u0000{}\u0000\tf@]&\u0012\u0011j\u001cG2\u0002\u0012N>F";
      j[35] = "#d}{>,(kl4C4;le}";
      j[36] = "qU4\u0017!omO6K;{}L}Z?s{I'\u00172jw\t5\\2nkU6\u0017>uzR?\\}Nq@4U6{|K6t<~kK6";
      j[37] = "-\u001b&\t1>1\u0001$U+*!\u0002oD/\"'\u00075\t*&2\u0005oB5.,\u001d2\t$*/\foȜ";
      j[38] = "\u0013;\n=\u0017C\u0013;\u001da\u001bL\tp\u001d\u007f\u001bY\u000e\u0001L!N\u0012";
      j[39] = "/!1=A\u001c/!&aM\u00135j&\u007fM\u00062\u001bw!\u0018C";
      j[40] = "\u0000-w\u0000C>\u0000-`\\O1\u001af`BO$\u001d\u00170\u001b\u001de";
      j[41] = double.class;
      k[41] = "java/lang/Double";
      j[42] = "\u000b5\u0004\u001c;)\u000b5\u0013@7&\u0011~\u0013^73\u0016\u000fB\u0001n";
      j[43] = "9gI<\u0015m2hXsru6t^?Wd";
      j[44] = "\u001fhKf\bM\u001fh\\:\u0004B\u0005#\\$\u0004W\u0002R\t{]";
      j[45] = "B\by_\tc^\u0012{\u0003\u0013wN\u00110\u0012\u0017\u007fH\u0014j_\u001afDTk\u0005\u0012z^TI\u001e\tzI/j\u0018\u0017e";
      j[46] = "+EP=Hp+EGaD\u007f1\u000eG\u007fDj6\u007f\u0016 \u0016!";
      j[47] = "%_c\u0017\n09EaK\u0010$)F*Z\u0014,/Cp\u0017\u0011(:A*\\\u000e $Yw\u0017\u001f$'H*Ɨ";
      j[48] = "6/I\u0016),\u001f\u0016U\f+p\u0005\u0002E\u000f`a\u0002\u0011CJ=g\u0019\u0017O\n),>\u0006R\u0010'l\nX";
      j[49] = "\u0004j C9r\u0018p\"\u001f#f\bsi\u000e'n\u000ev3C*w\u00026!\b*s\u001ej\"C&h\u000fm+\beJ\u0004|2\u0001.D\nl\"\n$u\u0012";
      j[50] = "w\n<[[_k\u0010>\u0007AK{\u0013u\u0016EC}\u0016/[HZqV.\u0001@FkV4\u0017CO{\f([yFy\u0001>\u0007dOk\u000b:\u0012L";
      j[51] = "\u000b1&\u000ew;\u0017+$Rm/\u0007(oCj<\u0001m4Tl\"\u0017m\u0017Ew=\r,/";
      j[52] = "yNQLo$eTS\u0010u0uW\u0018\u0001q8sRBL|!\u007f\u0012P\u0007|%cNSLp>rIZ\u00073\u001cyXC\u000ex";
      j[53] = "\u0006t\u0007LVD/M\u001bVT\u00185Y\u000bU\u001f\t2J\r\u0010B\u000f)L\u0001PVD\u000e]\u001cJX\u0004:\u0003";
      j[54] = " \"-#/995b1Dk;*x4\u0013<b}&eD|6#n2-~! g";
      j[55] = "\bP}z7YO\u0005oz\u000eM[Q[xd\u007fZA|dhKL=9=p\u001dVYi\u007f0@S=9}2ZG_g?s\u001c7";
      j[56] = "b\u0007F4\u000fx=\u0012\u0006+qŵXNAcI0!\u0019F.\u0011";
      j[57] = "0JLnC!~\u0010\u0011}8\u0002\u0006(gVu\u0001\u001dv[/^::\u0010\u0015u\u0003)";
      j[58] = "{\u007f\u0001U#_&l\u0002L\u001dp\u001c\\$3 ]&{_S}N%b";
      j[59] = "-I\u001a\r\u001b\u0018j\u001c\b\r\"\n\u007fX9\u001bF\u0018\u007f$X\u0015__uO\u0005\u0002A\u000e\u0012";
      j[60] = "\n9,\u001c\u001agW*/\u0005$`M7-\u001cMc7:'E\u001c?Z\"=\u001cX\u0007";
      j[61] = "uD\u0010\u0001$\r9\u0003\u0013\u0015C\u001ah\u0015\u0005\u0003\u0014M2B]o8\u0005v\b\u001c\n'\u000ed\u0012";
      j[62] = "S95$D!\u0015|c!?ӹ+=4~M6B?#}D\\";
      j[63] = "\u001cS\ttje\f\u0012Ww\n-mO[1e?S\u0014\u000br2\u0001\nEM%4?Q\u0015\u000er\n";
      j[64] = "<jFbG m5\u001cav}.R\u0000f\u001d\u007fUcLz\u0014zksFeO\u001c";
      j[65] = "IGtFDx\n\u001bd\u0000uk\u0016\u0016z\u0012\"<IK!~\bwJ\u0006y\u0010\u0019{G\u0011";
      j[66] = "\\\u0006z(\u0018\u0013Z\u001b:(a\u000b\u000f\u001e*>\r9_Rvea\u0005\r\u001d 7\u0003\u0011\u0002\u00106Y\n\u000f\u0003\f6(\u0003\u0015\u0010\u001dJ`\u0019R\u001c\u0012(>[\u0013Zb";
      j[67] = "Gl\u001baT5M\"\u001b %-L5GvL!u;GfHGAbByCyQh]\"%";
      j[68] = "b1:QZ#i$>\u001e;)s6;FG/u[p\u0010]ys9qW_2\u000f";
      j[69] = "\u001b\u001e[\"\u001cJD\u000b\u001b=bΨ!W\\uZ\u0002X\u0000[8\u0002";
      j[70] = "\u0015n\u001bL2fY)\u0018XUz\u0004.\nE9HXcV\")#\u0018<\r[ed\u001b(jHe~\u000b4TXoaPR";
      j[71] = "f\\Uj<t\u007fK\u001axW&}T\u0000}\u0000q$\u0001_)W1p]\u0016{>3g^\u001f";
      j[72] = "\u001egF5:l\u0010~\u0003jDñ}\u007f\u0004=6{\u001b'\u00160\u007f";
      j[73] = "'\u0018{:\u0017]r\u0005!\u0002KB5\u0001!ny\u0012s^v=.Q'P%:R\u00131XF;V\u00137\u0011$e\u0014Rqa";
      j[74] = "\u0005:Q}W8\u0018:\u0007-9:\u001fl\u0001vP9ea\u000b/\u0001e\by\u0011vE]";
      j[75] = "\u0015fZ\u00003NJs\u001a\u001fMƤ//]Wu\u0006VxZ\u001a-";
      j[76] = "vExn\u0013\u000boR7|xYmM-y/\u000e4\u0019p-xN`D;\u007f\u0011LwG2";
      j[77] = "+c\u0000\u000bG\u0015g$\u0003\u001f \u000262\u0015\twUleLe[\u001d(/\f\u0000D\u0016:5";
      j[78] = "-+Iz\f&r>\terǄ\u0017hI{CtfkOmB";
      j[79] = "\u0006U7?F\b\u001bUao(\u0003\u0007\u0002b>\u007fPVV>RHWW\u0002h7UW\u0001R";
      j[80] = "\fDo9(C\tQ`/U\u0012QCm'\u0002E\t\u00162pU@ZH{6jEOGm";
      j[81] = "\"\u0011xWJ\u0006(_x\u0016;\n'K=@|\u001aNEpLY\u0012pUzS\u0002t\"\u0011xWJ\u0006(_x\u0016;";
      j[82] = "L\u0010\u0006qKTU\u0007Ic \u0006W\u0018SfwQ\u000eN\u00076 \u0011Z\u0011E`I\u0013M\u0012L";
      j[83] = "\u0018o 3fyT(#'\u0001n\u0005>51V9_ii]zq\u001b#,8ez\t9";
      j[84] = "1x\u000fm\u0006\u001cnmOrxǋ\u000b1\b:@Trf\u000fw\u0018";
      j[85] = "k\u001e\u0018ZufxJYZJ#\u0019\u0014O\u0011%1'O\u001fRr\u000f~\u001eY\u0005t1%N\u001aRJ";
      j[86] = "!'>OCo':~O:wr?nYVE\"|0\u0003:x/\"lX\u0004h%=7>";
      j[87] = "f>O_J\u001d9+\u000f@4ԋ\\+ZCJE7 OG\u0005$";
      j[88] = "a/\u0018#he.>C6Ptr?:6 J\u001f\"\u0014`h#r:\u000e9,\u001b";
      j[89] = "SDW/kZB\u0016\u000ff\rɼ#\u0002_:\u007fMJ\u0000H9v'";
      j[90] = "d\u00000<\bs;\u0015p#vƢ^\u0012\u007f:\u0014,`\u0002u%O";
      j[91] = "\fPdYyl@\u0017gM\u001e{\u0011\u0001q[I,KV.7ed\u000f\u001chRzo\u001d\u0006";
      j[92] = "\u0007)}01J\u000e3n!MU\r%x2\u001a\u0002Wu'^&Z\r&`//@\u001e7";
      j[93] = ")\u0003\tH>Gv\u0016IW@Ҿ\u0013J\u000e\u001fx\u000fj\u001d\tR ";
      j[94] = "f$[|Zt91\u001bc$$\\fYqZ*.?\u001c+UMf!NeC??d\u0014j$";
      j[95] = "Jg\u001d\u0010_UA3\u0003\u00125S\\&\u0001IYa\bgZ\u0013\n6J+\u001e^HSU \fD5WZeY\u0016XO@<\u001d.";
      j[96] = "_\u0015q`4oY\b1`Mw\f\r!v!E\\@p!Mr[@,\u007f(o[\u0016|\u0011-x\u001c\f'/,,\u001aAA";
      j[97] = ".\u001bO\u00197$mG__\u00067qJAMQ`/\u001d\u0019!8= V\\\\> `V";
      j[98] = "I\u0017fb3vJ\u0011pcXh\u001f\u0014L2#\u007f\u0016\u0001q\r1c\u000f\u0005\u000045|\u001dV>oe?Jh";
      j[99] = "\u001e\u0010LSam\n\u001fAE\u000fj\u0018\u0003S^cXOA\t\u00013\u000f\f\u0013WKef\u000e\u0004TB\u000f";
      j[100] = "qeC\u0004(\rp\"AOT\t-*Y5k\b=`B^6\u001f#1%";
      j[101] = "q\u0004\n4k%w\u0019J4\u0012=\"\u001cZ\"~\u000fqX\u0006u\u00129$_\u0002}\u007f!>\u0006FE";
      j[102] = "o5\tx2\u000b0 IgLѹU|\u000e/tC,+\tb,";
      j[103] = "\tivXN\\\u000bezZ#L\b5oS_J\u000eX$\u0005E\u001c\b:%BGWt";
      j[104] = "j7z!(=s 53Coq?/6\u00148(krfCx|690*zk50";
      j[105] = "f\"\u001a]a2)3AHY#u28@?\u001d\u0018/\u0016\u001eatu7\fG%L";
      j[106] = "\u000f$4 QHNrt)P#Lqj(R_[f^$U_Wzj2)\u001a\u000eb<(MJL\"a-)\u001aN {9KD\fa=I";
      j[107] = "C#0]\u001bpBd2\u0016gr\u001bg\u0010\u0001\u0017nrvf\r\u0005tLfl\u0012^\u0012";
      j[108] = "M\\R:*dKA\u0012:S|\u001eD\u0002,?NM\u0001[vSsCY\u0000-mcIF[K";
      j[109] = "1I**Q\u001b2\t9$m\u000f=D\u001b \u0004\u0011=B\u001b%\u0011\u000b08!<\u0010\u0002,Q>+\\\rP";
      j[110] = "<\u000f\u00043Nzc\u001aD,0ԝ\u0006M\u0003+W=?\u0012\u0016kH";
      j[111] = "\u001b\t_S\u001f\u001f\n\u0005RDx\u0014\u000b\u0007\u0002I\u0014&V@X\u0016x\u000e^\n\u001b\u0014\u001d\u0014\u0017@\r.\u0013\u001e\u0019\u0011\fL\u0007\u0011\u0014\u0007b";
      j[112] = "4_^\u0003m>%\r\u0006J\u000bŪD\u0002B\u000fi?-\u001dUCfC}\u0018\u0006\f{!#ZGJ\u000b";
      j[113] = "L~1\u001a\t@O>\"\u00145T@s\u0000\u0010\\J@u\t\u001dJ;Ow%\u0016IRP`i\u00195";
      j[114] = "5\u000bK*\u0013\u0005yLH>t\u0012(Z^(#Er\r\u0000D\u000f\r6GG!\u0010\u0006$]";
      j[115] = "N4@\u0001\u000f+\u0011!\u0000\u001eqъt}GVIc\r*@\u001b\u0011";
      j[116] = "qa]$]zm:]97։\u0015d\u000b5Ja+e_3\u0007\u0007ph^wLz%|\u0018x7m%e\u0003.\t}/zXH";
      j[117] = "8{6\bp&>fv\b\t>kcf\u001ee\f8';I\t;<.k\u0017l&<x;y";
      j[118] = "P\u0017\u0012&S\u001c[\u0002\u0016i2\u001eQ\u0011igU\n\u0007\u001a\u0002:B\u0014V}\u0003hS\u0015[C\u0013bLN=";
      j[119] = "\u0016\u0010Y\u0000\r\u001e\fY\u0013\u00167\u001e\u0004TH\u001e[,P\u0010\u0010G\r{\u0016\u0010Y\u0000\r\u001e\fY\u0013\u00167";
      j[120] = "T\u001e\\+!:NMJ%\u001ed_Zz9zfYZL8^lNLH.EoUZ!5u4\n\u001eL-omN&";
      j[121] = "[Xxx\u001cR\u0017\u001f{l{EF\tmz,\u0012\u001c^0\u0016\u0000ZX\u0014ts\u001fQJ\u000e";
      j[122] = "^\u0016\u000eEe\f\u0014@\u0012\u001e\u000e^\u000f\u0015\u0017\u0014Y\tTILC\u000e\u0000\u0000\u0005N\u00132JV\u0019\u0015";
      j[123] = "\u0002\u001b@`=7\u0004\u0006\u0000`D$]\u0012\u0014}\u0013q\rCL\u0011*3\u0001GIc\u007f.[";
      j[124] = "\u001fqn\u000fxb\u0019l.\u000f\u0001zLi>\u0019mH\u001c%dO\u0001c\u001dd0\u0019x/Zg$~";
      j[125] = "HyM>YsYaY$)Å%=\u001e<\u0010oAm\\|Mj%";
      j[126] = "m2\"0%\u0004j/c#JUn\u0001x %Px1\u001f%zUw;!5pJ,]";
      j[127] = "7TnU\b\rq\u00118PsƷOK{\u0016\u0011\f&TlZ\u001epvQ?\u0015\u0003\u0012(\u0013~Ss";
      j[128] = "YD4>}'U\u0005czE{]yf</&\u0007\u0004%`?`";
      j[129] = "!n\u00120=@|}\u0011)\u0003fQS%\u0019YaY\fO4cF\"l\u0012'`_";
      j[130] = "\u0006\u0004\u0005h{W\u001cMO~AW\u0014@\u0014v-e@\u0004L }2\u0018WK)y_\u0000M\u0012mAS\u0012\u0003L),K\bZ\b\u0011 YF\u0004L|8C\u001f@tp*\rA\u0004\u0019h0T\u0005<\u0015z~\nAQ\r`'Ny]\u001f.y\n\u0014E\u0005w=2\u0004\r\u0017s,C\u0006\u0001\u001bqA";
      j[131] = "EIea0\u001b\u001cVi0\u000e\u001eNVR6t\u000fNPR'g\rN*h*g\u001f\u001fQkjt\u0011#";
      j[132] = ":A6,jP \b|:PP(\u0005'2<b|A}kl5$\u0012xmhX<\b!)P";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(780983085218988L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(780983085218988L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(780983085218988L, 0L);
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
         if (var8 != 193 && var8 != 200 && var8 != 'o' && var8 != 213) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_CC6D98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
