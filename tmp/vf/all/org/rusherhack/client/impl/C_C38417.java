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
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class C_C38417 extends ListHudElement {
   private final EnumSetting<Enum_061076> ŧ;
   public final EnumSetting<Enum_6284EF> ѩ;
   public final ColorSetting ƾ;
   public static C_C38417 ķ;
   private static boolean ʊ;
   private static final long e = C_D10D50.a(2438936693598766889L, -8129370817419231470L, MethodHandles.lookup().lookupClass()).a(205890890427292L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] u;
   private static final Map v;
   private static final Object[] w = new Object[72];
   private static final String[] J = new String[72];

   public C_C38417() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C38417.e J
      // 003: ldc2_w 48012469768240
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -6529992405336474911
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 011: aload 0
      // 012: dup
      // 013: dup_x1
      // 014: sipush 26968
      // 017: ldc2_w 4852639779606840870
      // 01a: lload 1
      // 01b: lxor
      // 01c: pop2
      // 01d: pop
      // 01e: ldc "FeatureList"
      // 020: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement.<init> (Ljava/lang/String;)V
      // 023: new org/rusherhack/core/setting/EnumSetting
      // 026: aload 0
      // 027: dup_x2
      // 028: dup
      // 029: pop2
      // 02a: dup
      // 02b: sipush 8399
      // 02e: ldc2_w 4371569140705071026
      // 031: lload 1
      // 032: lxor
      // 033: pop2
      // 034: pop
      // 035: ldc "Case"
      // 037: ldc2_w -6530098637418940126
      // 03a: lload 1
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast java/lang/String
      // 040: ldc2_w -6528715267455418976
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: getstatic org/rusherhack/client/impl/Enum_061076.NORMAL Lorg/rusherhack/client/impl/Enum_061076;
      // 049: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 04c: putfield org/rusherhack/client/impl/C_C38417.ŧ Lorg/rusherhack/core/setting/EnumSetting;
      // 04f: new org/rusherhack/core/setting/EnumSetting
      // 052: aload 0
      // 053: dup
      // 054: pop2
      // 055: dup
      // 056: sipush 25378
      // 059: ldc2_w 5892417765734141017
      // 05c: lload 1
      // 05d: lxor
      // 05e: pop2
      // 05f: pop
      // 060: ldc "Metadata"
      // 062: ldc2_w -6529645771587275927
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: checkcast java/lang/String
      // 06b: ldc2_w -6528406925442217137
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: getstatic org/rusherhack/client/impl/Enum_6284EF.BRACKETS Lorg/rusherhack/client/impl/Enum_6284EF;
      // 074: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 077: putfield org/rusherhack/client/impl/C_C38417.ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 07a: new org/rusherhack/client/impl/C_52019D
      // 07d: aload 0
      // 07e: dup
      // 07f: pop2
      // 080: dup
      // 081: aload 0
      // 082: sipush 778
      // 085: ldc2_w 2988622686652148854
      // 088: lload 1
      // 089: lxor
      // 08a: pop2
      // 08b: pop
      // 08c: ldc "MetadataColor"
      // 08e: ldc2_w -6530098637418940126
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/String
      // 097: new java/awt/Color
      // 09a: dup
      // 09b: bipush 1
      // 09c: dup
      // 09d: pop2
      // 09e: sipush 9518
      // 0a1: ldc2_w 4485540882580890005
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_C38417.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: bipush 1
      // 0ac: dup
      // 0ad: pop2
      // 0ae: sipush 21578
      // 0b1: ldc2_w 1995651956036931824
      // 0b4: lload 1
      // 0b5: lxor
      // 0b6: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_C38417.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: dup_x1
      // 0bc: bipush 1
      // 0bd: dup
      // 0be: pop2
      // 0bf: invokespecial java/awt/Color.<init> (III)V
      // 0c2: invokespecial org/rusherhack/client/impl/C_52019D.<init> (Lorg/rusherhack/client/impl/C_C38417;Ljava/lang/String;Ljava/awt/Color;)V
      // 0c5: aload 0
      // 0c6: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/C_C38417;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/C_C38417.lambda$new$0 ()Z, ()Z ]
      // 0cb: ldc2_w -6529340399368579258
      // 0ce: lload 1
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/util/function/BooleanSupplier
      // 0d4: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0d7: bipush 5
      // 0d8: bipush 3
      // 0d9: ishr
      // 0da: bipush 1
      // 0db: dup
      // 0dc: pop2
      // 0dd: ldc2_w -6529287002141623910
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setAlphaAllowed (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0e6: putfield org/rusherhack/client/impl/C_C38417.ƾ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0e9: bipush 3
      // 0ea: aload 0
      // 0eb: dup
      // 0ec: dup_x2
      // 0ed: bipush 3
      // 0ee: bipush 5
      // 0ef: iand
      // 0f0: aload 0
      // 0f1: dup
      // 0f2: sipush 20692
      // 0f5: ldc2_w 2704263992228970411
      // 0f8: lload 1
      // 0f9: lxor
      // 0fa: pop2
      // 0fb: pop
      // 0fc: ldc "Lists all of the enabled modules"
      // 0fe: ldc2_w -6529645771587275927
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/String
      // 107: ldc2_w -6529017148167916690
      // 10a: lload 1
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast java/lang/String
      // 110: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setDescription (Ljava/lang/String;)V
      // 113: ldc2_w -6528936004427603341
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: putstatic org/rusherhack/client/impl/C_C38417.ķ Lorg/rusherhack/client/impl/C_C38417;
      // 11c: bipush 1
      // 11d: dup
      // 11e: pop2
      // 11f: ldc2_w -6528247518746998226
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setToggled (Z)V
      // 128: ldc2_w -6530008627889453694
      // 12b: lload 1
      // 12c: pop2
      // 12d: pop2
      // 12e: getstatic org/rusherhack/client/api/feature/hud/HudElement$SnapPoint.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 131: ldc2_w -6522541999172231682
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: checkcast org/rusherhack/client/api/feature/hud/HudElement$SnapPoint
      // 13a: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setSnapPoint (Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;)V
      // 13d: bipush 1
      // 13e: dup
      // 13f: pop2
      // 140: anewarray 189
      // 143: bipush 1
      // 144: dup
      // 145: pop2
      // 146: dup
      // 147: bipush 3
      // 148: bipush 2
      // 149: ishr
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: aload 0
      // 14e: ldc2_w -6528851848955765497
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: getfield org/rusherhack/client/impl/C_C38417.ŧ Lorg/rusherhack/core/setting/EnumSetting;
      // 157: aastore
      // 158: dup
      // 159: bipush 5
      // 15a: bipush 2
      // 15b: ishr
      // 15c: dup
      // 15d: dup
      // 15e: pop2
      // 15f: aload 0
      // 160: ldc2_w -6529576355799081345
      // 163: lload 1
      // 164: pop2
      // 165: pop2
      // 166: getfield org/rusherhack/client/impl/C_C38417.ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 169: aastore
      // 16a: dup
      // 16b: bipush 2
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: aload 0
      // 170: ldc2_w -6522580597629986816
      // 173: lload 1
      // 174: pop2
      // 175: pop2
      // 176: getfield org/rusherhack/client/impl/C_C38417.ƾ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 179: aastore
      // 17a: ldc2_w -6529920144167400660
      // 17d: lload 1
      // 17e: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C38417.q (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: istore 3
      // 184: ldc2_w -6528500327399941844
      // 187: lload 1
      // 188: pop2
      // 189: pop2
      // 18a: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 18d: ifeq 1bf
      // 190: iload 3
      // 191: ifeq 1b5
      // 194: goto 1a4
      // 197: ldc2_w -6528077915622089522
      // 19a: lload 1
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: bipush 0
      // 1a5: goto 1b6
      // 1a8: ldc2_w -6528077915622089522
      // 1ab: lload 1
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast net/minecraft/class_151
      // 1b1: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b4: athrow
      // 1b5: bipush 1
      // 1b6: ldc2_w -6528750730586912765
      // 1b9: lload 1
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: invokestatic org/rusherhack/client/impl/C_C38417.R (Z)V
      // 1bf: return
   }

   private boolean æ(IModule param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C38417.e J
      // 03: ldc2_w 41372378598546
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4161865090538936909
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/client/api/feature/module/ToggleableModule
      // 1b: iload 4
      // 1d: ifne df
      // 20: ifeq db
      // 23: goto 33
      // 26: ldc2_w 4162898026918002796
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 37: dup
      // 38: astore 0
      // 39: iload 4
      // 3b: ifne 74
      // 3e: ldc2_w 4168587071646751974
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: invokevirtual org/rusherhack/client/api/feature/module/Module.getCategory ()Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 47: ldc2_w 4162717560481337674
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 50: if_acmpeq db
      // 53: goto 63
      // 56: ldc2_w 4162898026918002796
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 0
      // 64: goto 74
      // 67: ldc2_w 4162898026918002796
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: ldc2_w 4168185171100902727
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 7d: iload 4
      // 7f: ifne df
      // 82: ifeq db
      // 85: goto 95
      // 88: ldc2_w 4162898026918002796
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: aload 0
      // 96: ldc2_w 4163072041611175075
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual org/rusherhack/client/api/feature/module/Module.isDrawn ()Z
      // 9f: iload 4
      // a1: ifne df
      // a4: goto b4
      // a7: ldc2_w 4162898026918002796
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: ifeq db
      // b7: goto c7
      // ba: ldc2_w 4162898026918002796
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: bipush 4
      // c8: bipush 5
      // c9: ixor
      // ca: dup
      // cb: dup
      // cc: pop2
      // cd: ireturn
      // ce: ldc2_w 4162898026918002796
      // d1: lload 2
      // d2: pop2
      // d3: pop2
      // d4: checkcast net/minecraft/class_151
      // d7: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // da: athrow
      // db: bipush 0
      // dc: bipush 1
      // dd: dup
      // de: pop2
      // df: ireturn
   }

   @Override
   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C38417.e J
      // 003: ldc2_w 98286856451517
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 66916620239708012
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 014: aload 5
      // 016: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement.tick ()V
      // 019: istore 3
      // 01a: new java/util/ArrayList
      // 01d: dup
      // 01e: ldc2_w 69759646546899328
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 027: ldc2_w 69652803898092904
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 030: ldc2_w 66009103652126206
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual org/rusherhack/client/impl/C_C0940A.ҽ ()Ljava/util/List;
      // 039: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 03c: dup
      // 03d: astore 4
      // 03f: aload 5
      // 041: invokedynamic test (Lorg/rusherhack/client/impl/C_C38417;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_C38417.lambda$tick$1 (Lorg/rusherhack/client/api/feature/module/IModule;)Z, (Lorg/rusherhack/client/api/feature/module/IModule;)Z ]
      // 046: ldc2_w 65893729396398074
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast java/util/function/Predicate
      // 04f: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 054: aload 5
      // 056: ldc2_w 69508293833261238
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getMembers ()Ljava/util/List;
      // 05f: ldc2_w 66455663018264512
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 06a: astore 0
      // 06b: pop
      // 06c: aload 0
      // 06d: ldc2_w 66655239812665980
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 078: ifeq 0df
      // 07b: aload 0
      // 07c: ldc2_w 66819649092176213
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 087: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 08a: dup
      // 08b: astore 6
      // 08d: iload 3
      // 08e: ifeq 0bd
      // 091: instanceof org/rusherhack/client/impl/C_59B9F9
      // 094: iload 3
      // 095: ifeq 0f9
      // 098: goto 0a8
      // 09b: ldc2_w 66121845658319171
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: ifeq 06c
      // 0ab: goto 0bb
      // 0ae: ldc2_w 66121845658319171
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/C_C38417.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 6
      // 0bd: checkcast org/rusherhack/client/impl/C_59B9F9
      // 0c0: astore 7
      // 0c2: aload 4
      // 0c4: aload 7
      // 0c6: ldc2_w 65566349420712639
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getfield org/rusherhack/client/impl/C_59B9F9.ɘ Lorg/rusherhack/client/api/feature/module/IModule;
      // 0cf: ldc2_w 69720429071842525
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 0da: pop
      // 0db: iload 3
      // 0dc: ifne 06c
      // 0df: aload 4
      // 0e1: ldc2_w 66455663018264512
      // 0e4: lload 1
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ec: dup
      // 0ed: astore 0
      // 0ee: ldc2_w 66655239812665980
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f9: ifeq 12f
      // 0fc: aload 0
      // 0fd: ldc2_w 66819649092176213
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 108: checkcast org/rusherhack/client/api/feature/module/IModule
      // 10b: astore 6
      // 10d: aload 0
      // 10e: new org/rusherhack/client/impl/C_59B9F9
      // 111: aload 5
      // 113: dup
      // 114: pop2
      // 115: dup
      // 116: aload 5
      // 118: dup_x2
      // 119: aload 5
      // 11b: aload 6
      // 11d: invokespecial org/rusherhack/client/impl/C_59B9F9.<init> (Lorg/rusherhack/client/impl/C_C38417;Lorg/rusherhack/client/api/feature/hud/ListHudElement;Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 120: ldc2_w 66374253866326692
      // 123: lload 1
      // 124: pop2
      // 125: pop2
      // 126: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 129: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.add (Lorg/rusherhack/client/api/feature/hud/ListHudElement$ListItem;)V
      // 12c: goto 0ee
      // 12f: return
   }

   public static void R(boolean var0) {
      ʊ = var0;
   }

   public static boolean Ș() {
      return ʊ;
   }

   public static boolean Ԟ() {
      boolean var0 = Ș();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var20 = e ^ 131628682391243L;
      l();
      long var10001 = 1990146629975684856L;
      R(false);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var16 = 0;
      String var15 = "â(ûF\u009a.~\u0084\u0099\u008b\u0006\u0087²H\u0094 %½\u001c2Ø\u00828\u0019\u0005*&\"\u0089'Ô\u0003U\u0007Õr1BÅy\u00ad»:}\u0015g\u0087<=¥zmþ&b\u0086b@W\u0097ãSÕ[ Â\u0093ô\u009bZÁmi¶\tG\u0005·ï7\r+sQ\u0087ðÌêè\u0080»\u009eSåÒR}\u0010fò¡t\u007f `½îv´\u0099x\u0099\b-";
      int var17 = "â(ûF\u009a.~\u0084\u0099\u008b\u0006\u0087²H\u0094 %½\u001c2Ø\u00828\u0019\u0005*&\"\u0089'Ô\u0003U\u0007Õr1BÅy\u00ad»:}\u0015g\u0087<=¥zmþ&b\u0086b@W\u0097ãSÕ[ Â\u0093ô\u009bZÁmi¶\tG\u0005·ï7\r+sQ\u0087ðÌêè\u0080»\u009eSåÒR}\u0010fò¡t\u007f `½îv´\u0099x\u0099\b-"
         .length();
      char var14 = '@';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         byte var27 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = e(var19).intern();
            switch (var27) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     f = var18;
                     o = new String[5];
                     v = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "¡\u009fTfÖt\nõr\u0016¦\u001d×°{Ø";
                     int var5 = "¡\u009fTfÖt\nõr\u0016¦\u001d×°{Ø".length();
                     byte var2 = 0;

                     do {
                        byte var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        int var32 = var3++;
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
                        var6[var32] = var10004;
                     } while (var2 < var5);

                     q = var6;
                     u = new Integer[2];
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

                  var15 = "\u0092\u0019¯Ç¬ÍçóZûDr\fy5Ë\u0019\u001c\u0090Ö\u0014\u0016÷\u0081 ÷\u0094ó\u0010ð\u0083^Áï¶ày©´m\u0000\u0095¹\u0082Ç\u0014\u0094·\u008b\u0093ô\u0096½\u0091éÖX";
                  var17 = "\u0092\u0019¯Ç¬ÍçóZûDr\fy5Ë\u0019\u001c\u0090Ö\u0014\u0016÷\u0081 ÷\u0094ó\u0010ð\u0083^Áï¶ày©´m\u0000\u0095¹\u0082Ç\u0014\u0094·\u008b\u0093ô\u0096½\u0091éÖX"
                     .length();
                  var14 = 24;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var27 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2581;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_C38417", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_C38417" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25040;
      if (u[var3] == null) {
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
         long var5 = q[var3];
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
         Object[] var9 = (Object[])v.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_C38417", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         u[var3] = var15;
      }

      return u[var3];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C38417" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (J[var4] != null) {
         return var4;
      } else {
         Object var5 = w[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 53;
               case 2 -> 24;
               case 3 -> 20;
               case 4 -> 5;
               case 5 -> 40;
               case 6 -> 61;
               case 7 -> 59;
               case 8 -> 46;
               case 9 -> 56;
               case 10 -> 21;
               case 11 -> 45;
               case 12 -> 29;
               case 13 -> 9;
               case 14 -> 10;
               case 15 -> 4;
               case 16 -> 14;
               case 17 -> 41;
               case 18 -> 18;
               case 19 -> 22;
               case 20 -> 33;
               case 21 -> 27;
               case 22 -> 13;
               case 23 -> 51;
               case 24 -> 49;
               case 25 -> 44;
               case 26 -> 6;
               case 27 -> 31;
               case 28 -> 54;
               case 29 -> 0;
               case 30 -> 3;
               case 31 -> 60;
               case 32 -> 62;
               case 33 -> 7;
               case 34 -> 47;
               case 35 -> 55;
               case 36 -> 43;
               case 37 -> 34;
               case 38 -> 38;
               case 39 -> 30;
               case 40 -> 36;
               case 41 -> 15;
               case 42 -> 50;
               case 43 -> 8;
               case 44 -> 52;
               case 45 -> 2;
               case 46 -> 48;
               case 47 -> 63;
               case 48 -> 12;
               case 49 -> 57;
               case 50 -> 39;
               case 51 -> 25;
               case 52 -> 28;
               case 53 -> 32;
               case 54 -> 58;
               case 55 -> 26;
               case 56 -> 17;
               case 57 -> 35;
               case 58 -> 16;
               case 59 -> 37;
               case 60 -> 1;
               case 61 -> 42;
               case 62 -> 11;
               default -> 23;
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

            J[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      w[0] = "F(WC/\u001dZ2U\u001f5\tJ1\u001e\u000e1\u0001L4DC4\u0005Y6\u001eţ";
      w[1] = "#C\u0013^1m#C\u0004\u0002=b9\b\u0004\u001c=w>yVEm";
      w[2] = boolean.class;
      J[2] = "java/lang/Boolean";
      w[3] = "D#z;\u0015EX9xg\u000fQH:3v\u000bYN?i;\u0006@B\u007f{p\u0006D^#x;\n_O$qpIyf>y`\u000bU";
      w[4] = void.class;
      J[4] = "java/lang/Void";
      w[5] = "_\u001fqqtCC\u0005s-nWS\u00068<j_U\u0003bqgFYCp:gBE\u001fsqkYT\u0018z:({_\tc3cuQ\u0019s8iDI";
      w[6] = "D520Q\u007fX/0lKkH,{}OcN)!0BzBi3{B~^500NeO29{\rGD# rF";
      w[7] = "Zbqz6\u0016Fxs&,\u0002V{87(\nP~bz%\u0013\\>p1%\u0017@bsz)\fQez1j7Zwq8!\u0002W|s\u0019+\u0007@|s";
      w[8] = "\u000fK:4\u0018^\u0013Q8h\u0002J\u0003Rsy\u0005Y\u0005\u0017.\u007f\u001e_\tW:4/E\u0015T\u000e\u007f\u001e_\tW:";
      w[9] = "u\u0003{\u0005*;i\u0019yY0/y\u001a2H4'\u007f\u001fh\u00059>s_N^+&\u007f\u0003TJ;%[!U";
      w[10] = "{w0]a\u0014gm2\u0001{\u0000wny\u0010\u007f\bqk#]r\u0011}+$\n`\u0015qhy:[\u0014pH6\u001dr\u0006qw";
      w[11] = "Ym#He\u007fEw!\u0014\u007fkUtj\u0005xxS17\u0003c~_q#HDoBk-\bp";
      w[12] = "|!_+q@w.Nd\u0010N|%J>";
      w[13] = "|K~UKg`Q|\tQspR7\u0018U{vWmUP\u007fcU7ŉ";
      w[14] = "\u0015-%\u0003<Y\t7'_&M\u00194lN\"E\u001f16\u0003/\\\u0013q0H H\u001f-l\u007f+B\u001e:0n!B\u000e::Y";
      w[15] = "c<Fp>Ih3W?CQ{4^v";
      w[16] = "\u0014bhkk\u0014\bxj7q\u0000\u0018{!&u\b\u001e~{kx\u0011\u0012>i x\u0015\u000ebjkq\u0014\u001f>G0}$\u0017ub w\u0015";
      w[17] = "\u000eFl/'Q\u0012\\ns=E\u0002_%b9M\u0004Z\u007f/4T\b\u001axd!P\bZl/\u0016K\r[yR0P\u0015]ef";
      w[18] = "2\b\"\u0017eP,\u00008X-P6\n \u001f$Kv+;\u0019'@9\u0007\u0007\u0003;U4\u00001\u0004";
      w[19] = "\u0010mp\u0016A;\fwrJ[/\u001ct9[\\<\u001a1tW^#\u001eqs\u0016V6\u001czgLZ!\u0011l9|Z=\u000f~c[[\u000b\u0007|rHG'\u0010q";
      w[20] = "XJr3\u000b{DPpo\u0011oTS;~\u0015gRVa3\u0018~^\u0016sx\u0018zBJp3\u0011{S\u0016]h\u001dK[]xx\u0017z\u0013k{|\t^XQ{i";
      w[21] = "\u0004L*[`2\u0018V(\u0007z&\bUc\u0016~.\u000eP9[{*\u001bRcƍ";
      w[22] = "O.ev\u0019FS4g*\u0003RC7,;\u0004AErd=\nGU.gv\"uE=v-\u0019Vc3l>\u0002TU.c:\u0007V";
      w[23] = "Rq^K\u0010&{HBQ\u0012za\\RRYkfOT\u0017\u0004m}IXW\u0010&ZXEM\u001efn\u0006";
      w[24] = "\u001cwv\"Dn\u0000mt~^z\u0010n?oZr\u0016ke\"Wk\u001a+wiWo\u0006wt\"^n\u0017+]eEo;puIZ~\u001e`\u007fx";
      w[25] = "\u001f\u0010P?\u0012<\u0003\nRc\b(\u0013\t\u0019r\f \u0015\fC?\u00019\u0019LQt\u0001=\u0005\u0010R?\b<\u0014L{x\u0013=8\u0017ST\f,\u001d\u0007YeD\u0005\u0019\u0011CX\u0014,\u001d";
      w[26] = ",A[:\u0005a2IAug}5T";
      w[27] = "|(c~dRb y1,Rx*av%I8\u0019gz.Nu(az";
      w[28] = "P\u000f\u0015yG8L\u0015\u0017%],\\\u0016\\4Y$Z\u0013\u0006y\\ O\u0011\\˖";
      w[29] = "\u0010^-t\u0014\u001c\u000eV7;s\u001d\u001fM:aU\u001b";
      w[30] = "$Ml\bo\u00048WnTu\u0010(T%Eq\u0018.Q\u007f\bt\u001c;S%Ε";
      w[31] = "9}rXZ[%gp\u0004@O5d;\u0015DG3aaXѷ";
      w[32] = "8_\u0011KzS*RuА@R%T\u0015M;\u001d\"B\u0016";
      w[33] = "\u001b4\u0001}C#Zs\u0012ysv*&\u0002q\tbW7\u0019\u007fIZC0\u000fyK'R+\u00019s";
      w[34] = "<Md\u000fr\frAd]\u001e\u0004oPOJr.kJfXs\u0011\u0002\u0013eH.\u000b`MlGuk";
      w[35] = "t\t\u0013reSp\u000bK3^\u0002&\u0005vf:\u0010&y\u0018m \u0011u\u001d\u0011>:\u0002K";
      w[36] = "<\u0014F\u0017^^,S\u0019\u0005'\u0015:S0\u0013_\u000e>f\u001d\u0013@\u0011:CyN[\u0017nC\u0012\tY\u0007%/\u0012L\u0018\u000e.\u001f\u0002\u000bG\u001cW";
      w[37] = "x\u000b:k\u0015\u0014hLeyl_~L[j\u0017EyQaj\u0010U\u0013[gs\n\u001e\"\nd0\u0013$x\u000b:k\u0015\u0014hLeyl";
      w[38] = "G_C?\"zUR'ȕ\u0018\u007fBA\u001eis8@QU\u0005";
      w[39] = "\u0007 \u0005\u001fDu\u0015-aË~s\u001d6\u001b\u001c@0\u001d8\u0005%G5\u0007~\rN\u00007\u00175a";
      w[40] = "F6z\u0015d\u007fR1~Q\u000b7*2>\u0019q#W#%\u00171\u001bC$3\u00113fR?=Q\u000b";
      w[41] = "\u001e&1R:\f\u00118.U_\u0018\u00107<7o\u001c\u0003;~SfO\u0019(@";
      w[42] = "]u/\u0013\u0002HOxKԿ8MXkrES\nZ{9)";
      w[43] = "\u0016yk!LyK.e*)\u001c<KQKh\u000f;O\u0006|C-Kv?!\u0014#@";
      w[44] = "\u0014\u000ej\u0006\u0011\"\u001c\u0000a\u000fs}\t\u0003t\u0003\u000f{\u000fnm\u000b\u0002y\u0010\u001cb\u0015\u001d~u";
      w[45] = "\u000fM\u0018\u0018-3[W\u0003\u000fQ1\fC\b\u0018-&\u001bw\u0004\u001f-*\u0007C\u0012c>*\u0005J\u0007Z!(XAiXl%\u000b\\\nSls^,";
      w[46] = "KBg^/;\u0015Kh\u0005O8\u000ftx\u0003*4?O|\t5\u0002\u0005Ns\u0003#YMTaW#2\nVq\u001cO";
      w[47] = "+zGfh\u0001$dXa\r\u0013!`pn}\u000fH\"Jz4\u001f#eHj\u007fs";
      w[48] = "\u001e\u0012\u0013%,\u001e\u0015QMw\u0017*udeVZ<t-\u001f**P\u0014S\u0014it\u0002";
      w[49] = "S\"R\u0005q&W \nDJԙlk\u0015\u0001st\u0007,\u0017\u00118\u0018";
      w[50] = "B@u]_\u000e\u0007\u001b{\u0006'#::\u0006q{hB@u]_\u000e\u0007\u001b{\u0006";
      w[51] = "TLs@yTTGs@\u001cBWR\u0012Pl\u001bQ\\\u007fNnMG>)\rrAK]\"\r$\u0014;";
      w[52] = "\u0013xz\tq<\u001bvq\u0000\u0013x\u001f}y\u001b~C\u001c\u0018|Xqo\u0003sq\u0019s9r!b\u001c*n\u0019f`\fa\u0002";
      w[53] = "\\\ryv!\bI[4{PM[L\u0015a?YR]%\u0006iJO\t%m.H_BI=mX\\@*6m\u000e\t0";
      w[54] = "#t=[%\u001f-7&\r\\ӎAg>S0\u0019\u007fo0X9{";
      w[55] = "jE::@\u0017xH^iz\u0012xMef\u001f\u0012o\u00121\u0000C@|\u00198eCW#M^";
      w[56] = "u\u001d \u001a\u0006a`Km\u0017w$r\\\\\u0007\f4eAh\u0016\u00168y y\u0015\u0005%']h\u000e\u000be\u001f\u001b-\u0004\u001d/|\u0010-RH_";
      w[57] = "\r$9\u0017j?Ux4L\u00179J\u000b.\u0018h>1~(\b.4Z9*\u0018eX";
      w[58] = ",C##\u000e\r>NGŶ4\f1H'%OC6^$";
      w[59] = ".1D\u0017YB<< Ēc\u000702\u001a\u0017_\u0015=";
      w[60] = "(Jm[v\u001e.Ug\u0001\u001cc\u0002oN+X%(Jm[v\u001e.Ug\u0001";
      w[61] = ".Z@O\u0015\u0002<W$//\u0007+D\u001d\u0019D@)TVu\u0014\u00039WT\u0016\u001f\u0003o\u0002$";
      w[62] = "Xv^X\u0006jS5\u0000\n=S'\u0007cY\u0002)Yr\u001dRAw\u000b";
      w[63] = "I$\u000ft\u007f2OaWu\u001cȐ-\"\rnfy\u0013a\r`x";
      w[64] = "c70%@af,v5'l%\u0000*1Hi30Mg[tg0& Yd,\\";
      w[65] = "gy[d\u000e\u001f9;\u001fe4Ě\u0002\"\u0011|X\u0001f,Rg\u000ex";
      w[66] = ".\tx~,>&\u0007swNz\"\f{l#\u0000\u007f\u000bbnpdvXx}N93\u0010%~%~1\u0000n\u0012";
      w[67] = "4;\\j{!jy\u0018kAΎQg]):|69\u001fm;";
      w[68] = "i{\u0006$=Q|-K)L\u0014n:m2%\u0017[!W20on,[d)V3{UoLT>(\\$/_>~\tT";
      w[69] = "xyx\u0019Zljt\u001cƕ`;:!|ZP+}~n";
      w[70] = "}I8;7I%\u00155`JA,V\u001e46C.M/,J\u0012z\u0014?%,W!\u001ad]";
      w[71] = "hsk,\u001d6hxk,x&j}O1\u001d#j{q\\\u0019)cmhb\u0011'hd\n";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(J[var4]);
            w[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = J[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               w[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     w[var4] = var13;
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
               var12 = T(868573555491796L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = J[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               w[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(868573555491796L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     w[var4] = var19;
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
               var23 = T(868573555491796L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 'u' && var8 != 'l' && var8 != 'v') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite q(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C38417" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
