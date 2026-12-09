package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1735;
import net.minecraft.class_1887;
import net.minecraft.class_1914;
import net.minecraft.class_2371;
import net.minecraft.class_3850;
import net.minecraft.class_4185;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_C1821F extends ToggleableModule {
   private final BooleanSetting ќ;
   private class_3850 Ŧ;
   private int ş;
   private final NumberSetting<Float> У;
   private class_4185 Ƅ;
   private final BooleanSetting ȑ;
   public final C_AE0E59 Ѓ;
   private final EnumSetting<Enum_D62B59> щ;
   public static Module_C1821F ǣ;
   private final Int2ObjectMap<C_8C171B> ġ;
   private final BooleanSetting ĳ;
   private final Timer Č;
   private String ɭ;
   private final BooleanSetting ȼ;
   private final NumberSetting<Integer> g;
   private static final long a = C_D10D50.a(-8581392554395001322L, 1408228194716313340L, MethodHandles.lookup().lookupClass()).a(64309964895293L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] i;
   private static final Map j;
   private static final long k;
   private static final Object[] l = new Object[256];
   private static final String[] m = new String[256];

   @Subscribe
   public void І(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C1821F.a J
      // 003: ldc2_w 81808298467773
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6599018815860979700
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 6598946141663982404
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_C1821F.Ƅ Lnet/minecraft/class_4185;
      // 021: iload 4
      // 023: ifeq 19f
      // 026: ifnull 18b
      // 029: goto 039
      // 02c: ldc2_w 6602180353212305225
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: ldc2_w 6598270233981403760
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 042: ldc2_w 6599547499136647028
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 04b: dup
      // 04c: astore 0
      // 04d: instanceof net/minecraft/class_492
      // 050: iload 4
      // 052: ifeq 1ab
      // 055: ifeq 18b
      // 058: goto 068
      // 05b: ldc2_w 6602180353212305225
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: aload 0
      // 069: checkcast net/minecraft/class_492
      // 06c: astore 1
      // 06d: bipush -1
      // 06e: bipush 1
      // 06f: dup
      // 070: pop2
      // 071: istore 0
      // 072: aload 1
      // 073: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 076: ldc2_w 6596976078415823153
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getTradeOfferButtons ()[Lnet/minecraft/class_492$class_493; 1
      // 081: dup
      // 082: astore 9
      // 084: arraylength
      // 085: istore 7
      // 087: bipush 5
      // 088: bipush 3
      // 089: ishr
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: dup
      // 08e: istore 8
      // 090: iload 7
      // 092: if_icmpge 0fc
      // 095: aload 9
      // 097: iload 8
      // 099: aaload
      // 09a: dup
      // 09b: astore 6
      // 09d: ldc2_w 6608161222194507657
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual net/minecraft/class_339.method_25370 ()Z
      // 0a6: iload 4
      // 0a8: ifeq 1ab
      // 0ab: iload 4
      // 0ad: ifeq 0f9
      // 0b0: goto 0c0
      // 0b3: ldc2_w 6602180353212305225
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: ifeq 0f4
      // 0c3: goto 0d3
      // 0c6: ldc2_w 6602180353212305225
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast net/minecraft/class_151
      // 0cf: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d2: athrow
      // 0d3: aload 6
      // 0d5: ldc2_w 6597959741042515455
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual net/minecraft/class_492$class_493.method_20228 ()I
      // 0de: aload 1
      // 0df: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 0e2: ldc2_w 6601962501293560451
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getScrollOff ()I 1
      // 0ed: iadd
      // 0ee: istore 0
      // 0ef: aload 5
      // 0f1: goto 0fe
      // 0f4: iinc 8 1
      // 0f7: iload 8
      // 0f9: goto 090
      // 0fc: aload 5
      // 0fe: ldc2_w 6598946141663982404
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: getfield org/rusherhack/client/impl/Module_C1821F.Ƅ Lnet/minecraft/class_4185;
      // 107: iload 0
      // 108: iload 4
      // 10a: ifeq 17f
      // 10d: iflt 17e
      // 110: goto 120
      // 113: ldc2_w 6602180353212305225
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: checkcast net/minecraft/class_151
      // 11c: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11f: athrow
      // 120: aload 1
      // 121: ldc2_w 6600824627837949059
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual net/minecraft/class_465.method_17577 ()Lnet/minecraft/class_1703;
      // 12a: checkcast net/minecraft/class_1728
      // 12d: ldc2_w 6601190273029953095
      // 130: lload 2
      // 131: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_1916; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 6600163530079341573
      // 139: lload 2
      // 13a: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: iload 0
      // 140: iload 4
      // 142: ifeq 180
      // 145: goto 155
      // 148: ldc2_w 6602180353212305225
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: if_icmple 17e
      // 158: goto 168
      // 15b: ldc2_w 6602180353212305225
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: bipush 4
      // 169: bipush 5
      // 16a: ixor
      // 16b: dup
      // 16c: dup
      // 16d: pop2
      // 16e: goto 182
      // 171: ldc2_w 6602180353212305225
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast net/minecraft/class_151
      // 17a: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17d: athrow
      // 17e: bipush 0
      // 17f: bipush 1
      // 180: dup
      // 181: pop2
      // 182: ldc2_w 6595428827174341240
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: putfield net/minecraft/class_339.field_22763 Z
      // 18b: aload 5
      // 18d: ldc2_w 6595485758217613168
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getfield org/rusherhack/client/impl/Module_C1821F.ĳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 196: ldc2_w 6593879549646034321
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19f: checkcast java/lang/Boolean
      // 1a2: ldc2_w 6607835689693303069
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ab: ifeq 846
      // 1ae: ldc2_w 6598270233981403760
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b7: ldc2_w 6599547499136647028
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 1c0: iload 4
      // 1c2: ifeq 858
      // 1c5: goto 1d5
      // 1c8: ldc2_w 6602180353212305225
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast net/minecraft/class_151
      // 1d1: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d4: athrow
      // 1d5: ifnonnull 846
      // 1d8: goto 1e8
      // 1db: ldc2_w 6602180353212305225
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast net/minecraft/class_151
      // 1e4: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e7: athrow
      // 1e8: new it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap
      // 1eb: dup
      // 1ec: invokespecial it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.<init> ()V
      // 1ef: astore 1
      // 1f0: aload 5
      // 1f2: iload 4
      // 1f4: ifeq 237
      // 1f7: ldc2_w 6607203772954514393
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: getfield org/rusherhack/client/impl/Module_C1821F.щ Lorg/rusherhack/core/setting/EnumSetting;
      // 200: ldc2_w 6593879549646034321
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 209: ldc2_w 6598633178567297782
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: getstatic org/rusherhack/client/impl/Enum_D62B59.WHITELIST Lorg/rusherhack/client/impl/Enum_D62B59;
      // 212: if_acmpne 2a8
      // 215: goto 225
      // 218: ldc2_w 6602180353212305225
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast net/minecraft/class_151
      // 221: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 224: athrow
      // 225: aload 5
      // 227: goto 237
      // 22a: ldc2_w 6602180353212305225
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast net/minecraft/class_151
      // 233: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 236: athrow
      // 237: ldc2_w 6599309691982451074
      // 23a: lload 2
      // 23b: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_AE0E59; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: ldc2_w 6598714142995630622
      // 243: lload 2
      // 244: invokedynamic i (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w 6599809046572593057
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: invokeinterface java/util/List.isEmpty ()Z 1
      // 254: iload 4
      // 256: ifeq 2a6
      // 259: ifeq 2a8
      // 25c: goto 26c
      // 25f: ldc2_w 6602180353212305225
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: checkcast net/minecraft/class_151
      // 268: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26b: athrow
      // 26c: aload 1
      // 26d: ldc2_w 6601043464009468128
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: getstatic org/rusherhack/client/impl/Enum_CC9DDA.EMPTY_WHITELIST Lorg/rusherhack/client/impl/Enum_CC9DDA;
      // 276: bipush 4
      // 277: bipush 5
      // 278: ixor
      // 279: dup
      // 27a: dup
      // 27b: pop2
      // 27c: ldc2_w 6595652532692231213
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntFunction.put (Ljava/lang/Object;I)I 3
      // 287: aload 5
      // 289: aload 1
      // 28a: ldc2_w 6594162743260662739
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap
      // 293: invokevirtual org/rusherhack/client/impl/Module_C1821F.ό (Lit/unimi/dsi/fastutil/objects/Object2IntMap;)V
      // 296: goto 2a6
      // 299: ldc2_w 6602180353212305225
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: checkcast net/minecraft/class_151
      // 2a2: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a5: athrow
      // 2a6: pop
      // 2a7: return
      // 2a8: aconst_null
      // 2a9: astore 0
      // 2aa: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_C1821F.lambda$onUpdate$0 (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 2af: ldc2_w 6601593832085483303
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: checkcast java/util/function/Predicate
      // 2b8: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities (Ljava/util/function/Predicate;)Ljava/util/List;
      // 2bb: ldc2_w 6593742526999847473
      // 2be: lload 2
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2c6: dup
      // 2c7: astore 9
      // 2c9: ldc2_w 6596051149427304041
      // 2cc: lload 2
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d4: ifeq 693
      // 2d7: aload 9
      // 2d9: ldc2_w 6596575111130513878
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2e4: goto 2f4
      // 2e7: ldc2_w 6602180353212305225
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: checkcast net/minecraft/class_151
      // 2f0: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f3: athrow
      // 2f4: checkcast net/minecraft/class_1297
      // 2f7: dup
      // 2f8: astore 7
      // 2fa: checkcast net/minecraft/class_1646
      // 2fd: dup
      // 2fe: astore 8
      // 300: ldc2_w 6596719642733308799
      // 303: lload 2
      // 304: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3850; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: astore 6
      // 30b: iload 4
      // 30d: ifeq 846
      // 310: aload 5
      // 312: ldc2_w 6594482153785417798
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: getfield org/rusherhack/client/impl/Module_C1821F.ġ Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 31b: aload 8
      // 31d: ldc2_w 6593644323439968131
      // 320: lload 2
      // 321: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: iload 4
      // 328: ifeq 36f
      // 32b: ldc2_w 6598438813611767777
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.containsKey (I)Z 2
      // 336: ifeq 474
      // 339: goto 349
      // 33c: ldc2_w 6602180353212305225
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: checkcast net/minecraft/class_151
      // 345: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 348: athrow
      // 349: aload 5
      // 34b: ldc2_w 6594482153785417798
      // 34e: lload 2
      // 34f: pop2
      // 350: pop2
      // 351: getfield org/rusherhack/client/impl/Module_C1821F.ġ Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 354: aload 8
      // 356: ldc2_w 6593644323439968131
      // 359: lload 2
      // 35a: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: goto 36f
      // 362: ldc2_w 6602180353212305225
      // 365: lload 2
      // 366: pop2
      // 367: pop2
      // 368: checkcast net/minecraft/class_151
      // 36b: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36e: athrow
      // 36f: ldc2_w 6599225119643094595
      // 372: lload 2
      // 373: pop2
      // 374: pop2
      // 375: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.get (I)Ljava/lang/Object; 2
      // 37a: checkcast org/rusherhack/client/impl/C_8C171B
      // 37d: astore 10
      // 37f: ldc2_w 6599173245094608385
      // 382: lload 2
      // 383: pop2
      // 384: pop2
      // 385: invokestatic java/lang/System.currentTimeMillis ()J
      // 388: aload 10
      // 38a: ldc2_w 6608633369336765078
      // 38d: lload 2
      // 38e: pop2
      // 38f: pop2
      // 390: getfield org/rusherhack/client/impl/C_8C171B.Ԧ J
      // 393: lsub
      // 394: getstatic org/rusherhack/client/impl/Module_C1821F.k J
      // 397: lcmp
      // 398: ifgt 452
      // 39b: aload 10
      // 39d: ldc2_w 6608725332937987460
      // 3a0: lload 2
      // 3a1: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_3850; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: dup
      // 3a7: astore 11
      // 3a9: iload 4
      // 3ab: ifeq 473
      // 3ae: ldc2_w 6597123127507584015
      // 3b1: lload 2
      // 3b2: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: aload 6
      // 3b9: ldc2_w 6597123127507584015
      // 3bc: lload 2
      // 3bd: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: if_icmpne 452
      // 3c5: goto 3d5
      // 3c8: ldc2_w 6602180353212305225
      // 3cb: lload 2
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: checkcast net/minecraft/class_151
      // 3d1: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d4: athrow
      // 3d5: aload 11
      // 3d7: ldc2_w 6607067039217877241
      // 3da: lload 2
      // 3db: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: iload 4
      // 3e2: ifeq 473
      // 3e5: goto 3f5
      // 3e8: ldc2_w 6602180353212305225
      // 3eb: lload 2
      // 3ec: pop2
      // 3ed: pop2
      // 3ee: checkcast net/minecraft/class_151
      // 3f1: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f4: athrow
      // 3f5: aload 6
      // 3f7: ldc2_w 6607067039217877241
      // 3fa: lload 2
      // 3fb: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 405: ifeq 452
      // 408: goto 418
      // 40b: ldc2_w 6602180353212305225
      // 40e: lload 2
      // 40f: pop2
      // 410: pop2
      // 411: checkcast net/minecraft/class_151
      // 414: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 417: athrow
      // 418: ldc2_w 6608029661726455838
      // 41b: lload 2
      // 41c: pop2
      // 41d: pop2
      // 41e: getstatic org/rusherhack/client/impl/Enum_CC9DDA.ALREADY_CHECKED Lorg/rusherhack/client/impl/Enum_CC9DDA;
      // 421: astore 12
      // 423: aload 9
      // 425: aload 12
      // 427: aload 1
      // 428: dup_x1
      // 429: aload 12
      // 42b: bipush 3
      // 42c: bipush 3
      // 42d: ixor
      // 42e: bipush 1
      // 42f: dup
      // 430: pop2
      // 431: ldc2_w 6595082564261875206
      // 434: lload 2
      // 435: pop2
      // 436: pop2
      // 437: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I 3
      // 43c: bipush 5
      // 43d: bipush 2
      // 43e: ishr
      // 43f: dup
      // 440: dup
      // 441: pop2
      // 442: iadd
      // 443: ldc2_w 6595652532692231213
      // 446: lload 2
      // 447: pop2
      // 448: pop2
      // 449: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntFunction.put (Ljava/lang/Object;I)I 3
      // 44e: pop
      // 44f: goto 2c9
      // 452: aload 5
      // 454: ldc2_w 6594482153785417798
      // 457: lload 2
      // 458: pop2
      // 459: pop2
      // 45a: getfield org/rusherhack/client/impl/Module_C1821F.ġ Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 45d: aload 8
      // 45f: ldc2_w 6593644323439968131
      // 462: lload 2
      // 463: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: ldc2_w 6596448138415194317
      // 46b: lload 2
      // 46c: pop2
      // 46d: pop2
      // 46e: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.remove (I)Ljava/lang/Object; 2
      // 473: pop
      // 474: aload 6
      // 476: ldc2_w 6607067039217877241
      // 479: lload 2
      // 47a: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: ldc2_w 6601903593766169988
      // 482: lload 2
      // 483: pop2
      // 484: pop2
      // 485: getstatic net/minecraft/class_3852.field_17051 Lnet/minecraft/class_5321;
      // 488: if_acmpne 4c5
      // 48b: ldc2_w 6598215452535625154
      // 48e: lload 2
      // 48f: pop2
      // 490: pop2
      // 491: getstatic org/rusherhack/client/impl/Enum_CC9DDA.NO_PROFESSION Lorg/rusherhack/client/impl/Enum_CC9DDA;
      // 494: astore 10
      // 496: aload 9
      // 498: aload 10
      // 49a: aload 1
      // 49b: dup_x1
      // 49c: aload 10
      // 49e: bipush 2
      // 49f: bipush 5
      // 4a0: iand
      // 4a1: bipush 1
      // 4a2: dup
      // 4a3: pop2
      // 4a4: ldc2_w 6595082564261875206
      // 4a7: lload 2
      // 4a8: pop2
      // 4a9: pop2
      // 4aa: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I 3
      // 4af: bipush 3
      // 4b0: bipush 1
      // 4b1: ishr
      // 4b2: dup
      // 4b3: dup
      // 4b4: pop2
      // 4b5: iadd
      // 4b6: ldc2_w 6595652532692231213
      // 4b9: lload 2
      // 4ba: pop2
      // 4bb: pop2
      // 4bc: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntFunction.put (Ljava/lang/Object;I)I 3
      // 4c1: pop
      // 4c2: goto 2c9
      // 4c5: aload 7
      // 4c7: iload 4
      // 4c9: ifeq 562
      // 4cc: ldc2_w 6598809449209675087
      // 4cf: lload 2
      // 4d0: invokedynamic q (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: aload 5
      // 4d7: ldc2_w 6601753919247858752
      // 4da: lload 2
      // 4db: pop2
      // 4dc: pop2
      // 4dd: getfield org/rusherhack/client/impl/Module_C1821F.У Lorg/rusherhack/core/setting/NumberSetting;
      // 4e0: ldc2_w 6593879549646034321
      // 4e3: lload 2
      // 4e4: pop2
      // 4e5: pop2
      // 4e6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4e9: checkcast java/lang/Float
      // 4ec: ldc2_w 6600701043222502359
      // 4ef: lload 2
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: invokevirtual java/lang/Float.floatValue ()F
      // 4f5: fcmpl
      // 4f6: ifle 543
      // 4f9: goto 509
      // 4fc: ldc2_w 6602180353212305225
      // 4ff: lload 2
      // 500: pop2
      // 501: pop2
      // 502: checkcast net/minecraft/class_151
      // 505: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 508: athrow
      // 509: ldc2_w 6594279164797945140
      // 50c: lload 2
      // 50d: pop2
      // 50e: pop2
      // 50f: getstatic org/rusherhack/client/impl/Enum_CC9DDA.OUT_OF_RANGE Lorg/rusherhack/client/impl/Enum_CC9DDA;
      // 512: astore 10
      // 514: aload 9
      // 516: aload 10
      // 518: aload 1
      // 519: dup_x1
      // 51a: aload 10
      // 51c: bipush 5
      // 51d: bipush 3
      // 51e: ishr
      // 51f: bipush 1
      // 520: dup
      // 521: pop2
      // 522: ldc2_w 6595082564261875206
      // 525: lload 2
      // 526: pop2
      // 527: pop2
      // 528: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I 3
      // 52d: bipush 5
      // 52e: bipush 2
      // 52f: ishr
      // 530: dup
      // 531: dup
      // 532: pop2
      // 533: iadd
      // 534: ldc2_w 6595652532692231213
      // 537: lload 2
      // 538: pop2
      // 539: pop2
      // 53a: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntFunction.put (Ljava/lang/Object;I)I 3
      // 53f: pop
      // 540: goto 2c9
      // 543: ldc2_w 6597195171345267972
      // 546: lload 2
      // 547: invokedynamic é (JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: aload 6
      // 54e: ldc2_w 6607067039217877241
      // 551: lload 2
      // 552: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: ldc2_w 6600394790193961199
      // 55a: lload 2
      // 55b: pop2
      // 55c: pop2
      // 55d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 562: checkcast it/unimi/dsi/fastutil/ints/Int2ObjectMap
      // 565: dup
      // 566: astore 10
      // 568: iload 4
      // 56a: ifeq 582
      // 56d: ifnull 590
      // 570: goto 580
      // 573: ldc2_w 6602180353212305225
      // 576: lload 2
      // 577: pop2
      // 578: pop2
      // 579: checkcast net/minecraft/class_151
      // 57c: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57f: athrow
      // 580: aload 10
      // 582: ldc2_w 6600952578654728488
      // 585: lload 2
      // 586: pop2
      // 587: pop2
      // 588: invokeinterface java/util/Map.isEmpty ()Z 1
      // 58d: ifeq 5ca
      // 590: ldc2_w 6600174640357778843
      // 593: lload 2
      // 594: pop2
      // 595: pop2
      // 596: getstatic org/rusherhack/client/impl/Enum_CC9DDA.EMPTY_TRADE_MAP Lorg/rusherhack/client/impl/Enum_CC9DDA;
      // 599: astore 11
      // 59b: aload 9
      // 59d: aload 11
      // 59f: aload 1
      // 5a0: dup_x1
      // 5a1: aload 11
      // 5a3: bipush 3
      // 5a4: bipush 2
      // 5a5: ishr
      // 5a6: bipush 1
      // 5a7: dup
      // 5a8: pop2
      // 5a9: ldc2_w 6595082564261875206
      // 5ac: lload 2
      // 5ad: pop2
      // 5ae: pop2
      // 5af: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I 3
      // 5b4: bipush 3
      // 5b5: bipush 1
      // 5b6: ishr
      // 5b7: dup
      // 5b8: dup
      // 5b9: pop2
      // 5ba: iadd
      // 5bb: ldc2_w 6595652532692231213
      // 5be: lload 2
      // 5bf: pop2
      // 5c0: pop2
      // 5c1: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntFunction.put (Ljava/lang/Object;I)I 3
      // 5c6: pop
      // 5c7: goto 2c9
      // 5ca: new java/util/ArrayList
      // 5cd: dup
      // 5ce: invokespecial java/util/ArrayList.<init> ()V
      // 5d1: astore 11
      // 5d3: bipush 3
      // 5d4: bipush 2
      // 5d5: ishr
      // 5d6: bipush 1
      // 5d7: dup
      // 5d8: pop2
      // 5d9: dup
      // 5da: istore 12
      // 5dc: aload 6
      // 5de: ldc2_w 6597123127507584015
      // 5e1: lload 2
      // 5e2: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: if_icmpge 642
      // 5ea: aload 10
      // 5ec: iload 12
      // 5ee: bipush 2
      // 5ef: bipush 3
      // 5f0: ixor
      // 5f1: dup
      // 5f2: dup
      // 5f3: pop2
      // 5f4: iadd
      // 5f5: ldc2_w 6599225119643094595
      // 5f8: lload 2
      // 5f9: pop2
      // 5fa: pop2
      // 5fb: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.get (I)Ljava/lang/Object; 2
      // 600: checkcast [Lnet/minecraft/class_3853$class_1652;
      // 603: dup
      // 604: astore 13
      // 606: iload 4
      // 608: ifeq 2f4
      // 60b: ifnull 63a
      // 60e: aload 11
      // 610: aload 13
      // 612: ldc2_w 6601277328882459260
      // 615: lload 2
      // 616: invokedynamic q (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: ldc2_w 6593353397347073141
      // 61e: lload 2
      // 61f: pop2
      // 620: pop2
      // 621: checkcast java/util/Collection
      // 624: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 629: pop
      // 62a: goto 63a
      // 62d: ldc2_w 6602180353212305225
      // 630: lload 2
      // 631: pop2
      // 632: pop2
      // 633: checkcast net/minecraft/class_151
      // 636: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 639: athrow
      // 63a: iinc 12 1
      // 63d: iload 12
      // 63f: goto 5dc
      // 642: aload 11
      // 644: ldc2_w 6599809046572593057
      // 647: lload 2
      // 648: pop2
      // 649: pop2
      // 64a: invokeinterface java/util/List.isEmpty ()Z 1
      // 64f: ifeq 68c
      // 652: ldc2_w 6607681829034088498
      // 655: lload 2
      // 656: pop2
      // 657: pop2
      // 658: getstatic org/rusherhack/client/impl/Enum_CC9DDA.EMPTY_TRADE_LIST Lorg/rusherhack/client/impl/Enum_CC9DDA;
      // 65b: astore 12
      // 65d: aload 9
      // 65f: aload 12
      // 661: aload 1
      // 662: dup_x1
      // 663: aload 12
      // 665: bipush 5
      // 666: bipush 3
      // 667: ishr
      // 668: bipush 1
      // 669: dup
      // 66a: pop2
      // 66b: ldc2_w 6595082564261875206
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I 3
      // 676: bipush 3
      // 677: bipush 5
      // 678: iand
      // 679: dup
      // 67a: dup
      // 67b: pop2
      // 67c: iadd
      // 67d: ldc2_w 6595652532692231213
      // 680: lload 2
      // 681: pop2
      // 682: pop2
      // 683: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntFunction.put (Ljava/lang/Object;I)I 3
      // 688: pop
      // 689: goto 2c9
      // 68c: aload 8
      // 68e: dup
      // 68f: astore 0
      // 690: goto 694
      // 693: aload 0
      // 694: ifnull 7df
      // 697: aload 5
      // 699: ldc2_w 6594570151904937993
      // 69c: lload 2
      // 69d: pop2
      // 69e: pop2
      // 69f: getfield org/rusherhack/client/impl/Module_C1821F.ќ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6a2: ldc2_w 6593879549646034321
      // 6a5: lload 2
      // 6a6: pop2
      // 6a7: pop2
      // 6a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6ab: checkcast java/lang/Boolean
      // 6ae: ldc2_w 6607835689693303069
      // 6b1: lload 2
      // 6b2: pop2
      // 6b3: pop2
      // 6b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6b7: iload 4
      // 6b9: ifeq 762
      // 6bc: goto 6cc
      // 6bf: ldc2_w 6602180353212305225
      // 6c2: lload 2
      // 6c3: pop2
      // 6c4: pop2
      // 6c5: checkcast net/minecraft/class_151
      // 6c8: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6cb: athrow
      // 6cc: ifeq 72e
      // 6cf: goto 6df
      // 6d2: ldc2_w 6602180353212305225
      // 6d5: lload 2
      // 6d6: pop2
      // 6d7: pop2
      // 6d8: checkcast net/minecraft/class_151
      // 6db: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6de: athrow
      // 6df: ldc2_w 6595873551331303245
      // 6e2: lload 2
      // 6e3: pop2
      // 6e4: pop2
      // 6e5: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 6e8: aload 0
      // 6e9: ldc2_w 6596208662931960948
      // 6ec: lload 2
      // 6ed: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f2: ldc2_w 6595873551331303245
      // 6f5: lload 2
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 6fb: aload 0
      // 6fc: ldc2_w 6601397210032112861
      // 6ff: lload 2
      // 700: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 705: iload 4
      // 707: ifeq 762
      // 70a: goto 71a
      // 70d: ldc2_w 6602180353212305225
      // 710: lload 2
      // 711: pop2
      // 712: pop2
      // 713: checkcast net/minecraft/class_151
      // 716: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 719: athrow
      // 71a: ifne 72e
      // 71d: goto 72d
      // 720: ldc2_w 6602180353212305225
      // 723: lload 2
      // 724: pop2
      // 725: pop2
      // 726: checkcast net/minecraft/class_151
      // 729: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 72c: athrow
      // 72d: return
      // 72e: aload 5
      // 730: dup
      // 731: ldc2_w 6596284217825451533
      // 734: lload 2
      // 735: pop2
      // 736: pop2
      // 737: getfield org/rusherhack/client/impl/Module_C1821F.Č Lorg/rusherhack/core/utils/Timer;
      // 73a: swap
      // 73b: ldc2_w 6596425311004384207
      // 73e: lload 2
      // 73f: pop2
      // 740: pop2
      // 741: getfield org/rusherhack/client/impl/Module_C1821F.g Lorg/rusherhack/core/setting/NumberSetting;
      // 744: ldc2_w 6593879549646034321
      // 747: lload 2
      // 748: pop2
      // 749: pop2
      // 74a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 74d: checkcast java/lang/Integer
      // 750: ldc2_w 6600240217151655124
      // 753: lload 2
      // 754: pop2
      // 755: pop2
      // 756: invokevirtual java/lang/Integer.intValue ()I
      // 759: ldc2_w 6607195224785074075
      // 75c: lload 2
      // 75d: pop2
      // 75e: pop2
      // 75f: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 762: iload 4
      // 764: ifeq 7d9
      // 767: ifeq 846
      // 76a: goto 77a
      // 76d: ldc2_w 6602180353212305225
      // 770: lload 2
      // 771: pop2
      // 772: pop2
      // 773: checkcast net/minecraft/class_151
      // 776: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 779: athrow
      // 77a: aload 0
      // 77b: ldc2_w 6607042058352543938
      // 77e: lload 2
      // 77f: pop2
      // 780: pop2
      // 781: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 784: ldc2_w 6607288493770497780
      // 787: lload 2
      // 788: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78d: aload 0
      // 78e: aload 5
      // 790: dup_x1
      // 791: dup_x2
      // 792: aload 0
      // 793: ldc2_w 6593644323439968131
      // 796: lload 2
      // 797: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: ldc2_w 6594041941443005352
      // 79f: lload 2
      // 7a0: pop2
      // 7a1: pop2
      // 7a2: putfield org/rusherhack/client/impl/Module_C1821F.ş I
      // 7a5: ldc2_w 6596719642733308799
      // 7a8: lload 2
      // 7a9: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3850; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ae: ldc2_w 6594867854281959868
      // 7b1: lload 2
      // 7b2: invokedynamic u (Ljava/lang/Object;Lnet/minecraft/class_3850;JJ)V bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b7: ldc2_w 6596284217825451533
      // 7ba: lload 2
      // 7bb: pop2
      // 7bc: pop2
      // 7bd: getfield org/rusherhack/client/impl/Module_C1821F.Č Lorg/rusherhack/core/utils/Timer;
      // 7c0: ldc2_w 6595289866393649050
      // 7c3: lload 2
      // 7c4: pop2
      // 7c5: pop2
      // 7c6: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 7c9: goto 7d9
      // 7cc: ldc2_w 6602180353212305225
      // 7cf: lload 2
      // 7d0: pop2
      // 7d1: pop2
      // 7d2: checkcast net/minecraft/class_151
      // 7d5: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d8: athrow
      // 7d9: pop
      // 7da: iload 4
      // 7dc: ifne 846
      // 7df: aload 5
      // 7e1: iload 4
      // 7e3: ifeq 839
      // 7e6: goto 7f6
      // 7e9: ldc2_w 6602180353212305225
      // 7ec: lload 2
      // 7ed: pop2
      // 7ee: pop2
      // 7ef: checkcast net/minecraft/class_151
      // 7f2: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f5: athrow
      // 7f6: ldc2_w 6601468243399210404
      // 7f9: lload 2
      // 7fa: pop2
      // 7fb: pop2
      // 7fc: getfield org/rusherhack/client/impl/Module_C1821F.ȼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7ff: ldc2_w 6593879549646034321
      // 802: lload 2
      // 803: pop2
      // 804: pop2
      // 805: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 808: checkcast java/lang/Boolean
      // 80b: ldc2_w 6607835689693303069
      // 80e: lload 2
      // 80f: pop2
      // 810: pop2
      // 811: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 814: ifeq 846
      // 817: goto 827
      // 81a: ldc2_w 6602180353212305225
      // 81d: lload 2
      // 81e: pop2
      // 81f: pop2
      // 820: checkcast net/minecraft/class_151
      // 823: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 826: athrow
      // 827: aload 5
      // 829: goto 839
      // 82c: ldc2_w 6602180353212305225
      // 82f: lload 2
      // 830: pop2
      // 831: pop2
      // 832: checkcast net/minecraft/class_151
      // 835: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 838: athrow
      // 839: aload 1
      // 83a: ldc2_w 6594162743260662739
      // 83d: lload 2
      // 83e: pop2
      // 83f: pop2
      // 840: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap
      // 843: invokevirtual org/rusherhack/client/impl/Module_C1821F.ό (Lit/unimi/dsi/fastutil/objects/Object2IntMap;)V
      // 846: ldc2_w 6598270233981403760
      // 849: lload 2
      // 84a: pop2
      // 84b: pop2
      // 84c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 84f: ldc2_w 6599547499136647028
      // 852: lload 2
      // 853: pop2
      // 854: pop2
      // 855: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 858: dup
      // 859: astore 0
      // 85a: iload 4
      // 85c: ifeq 886
      // 85f: instanceof net/minecraft/class_492
      // 862: ifeq d87
      // 865: goto 875
      // 868: ldc2_w 6602180353212305225
      // 86b: lload 2
      // 86c: pop2
      // 86d: pop2
      // 86e: checkcast net/minecraft/class_151
      // 871: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 874: athrow
      // 875: aload 0
      // 876: goto 886
      // 879: ldc2_w 6602180353212305225
      // 87c: lload 2
      // 87d: pop2
      // 87e: pop2
      // 87f: checkcast net/minecraft/class_151
      // 882: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 885: athrow
      // 886: checkcast net/minecraft/class_492
      // 889: dup
      // 88a: astore 1
      // 88b: ldc2_w 6600824627837949059
      // 88e: lload 2
      // 88f: pop2
      // 890: pop2
      // 891: invokevirtual net/minecraft/class_465.method_17577 ()Lnet/minecraft/class_1703;
      // 894: checkcast net/minecraft/class_1728
      // 897: astore 0
      // 898: aconst_null
      // 899: astore 9
      // 89b: bipush -1
      // 89c: bipush 1
      // 89d: dup
      // 89e: pop2
      // 89f: istore 7
      // 8a1: aload 0
      // 8a2: ldc2_w 6601190273029953095
      // 8a5: lload 2
      // 8a6: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_1916; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ab: ldc2_w 6597877706220357742
      // 8ae: lload 2
      // 8af: invokedynamic i (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b4: astore 8
      // 8b6: aload 8
      // 8b8: ldc2_w 6596051149427304041
      // 8bb: lload 2
      // 8bc: pop2
      // 8bd: pop2
      // 8be: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 8c3: ifeq a46
      // 8c6: aload 8
      // 8c8: ldc2_w 6596575111130513878
      // 8cb: lload 2
      // 8cc: pop2
      // 8cd: pop2
      // 8ce: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8d3: checkcast net/minecraft/class_1914
      // 8d6: dup
      // 8d7: astore 6
      // 8d9: ldc2_w 6600731581694820813
      // 8dc: lload 2
      // 8dd: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e2: iload 4
      // 8e4: ifeq a7a
      // 8e7: iload 4
      // 8e9: ifeq 93a
      // 8ec: goto 8fc
      // 8ef: ldc2_w 6602180353212305225
      // 8f2: lload 2
      // 8f3: pop2
      // 8f4: pop2
      // 8f5: checkcast net/minecraft/class_151
      // 8f8: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8fb: athrow
      // 8fc: ifne 8b6
      // 8ff: goto 90f
      // 902: ldc2_w 6602180353212305225
      // 905: lload 2
      // 906: pop2
      // 907: pop2
      // 908: checkcast net/minecraft/class_151
      // 90b: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90e: athrow
      // 90f: aload 5
      // 911: aload 6
      // 913: aload 0
      // 914: ldc2_w 6599357309988983035
      // 917: lload 2
      // 918: pop2
      // 919: pop2
      // 91a: getfield net/minecraft/class_1703.field_7761 Lnet/minecraft/class_2371;
      // 91d: bipush 3
      // 91e: bipush 1
      // 91f: dup
      // 920: pop2
      // 921: sipush 31864
      // 924: ldc2_w 2282856920845110052
      // 927: lload 2
      // 928: lxor
      // 929: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_C1821F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92e: bipush 1
      // 92f: dup
      // 930: pop2
      // 931: ldc2_w 6593514487451485926
      // 934: lload 2
      // 935: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)Z bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93a: iload 4
      // 93c: ifeq 984
      // 93f: ifne 964
      // 942: goto 952
      // 945: ldc2_w 6602180353212305225
      // 948: lload 2
      // 949: pop2
      // 94a: pop2
      // 94b: checkcast net/minecraft/class_151
      // 94e: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 951: athrow
      // 952: aload 8
      // 954: goto 8b8
      // 957: ldc2_w 6602180353212305225
      // 95a: lload 2
      // 95b: pop2
      // 95c: pop2
      // 95d: checkcast net/minecraft/class_151
      // 960: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 963: athrow
      // 964: aload 5
      // 966: ldc2_w 6607203772954514393
      // 969: lload 2
      // 96a: pop2
      // 96b: pop2
      // 96c: getfield org/rusherhack/client/impl/Module_C1821F.щ Lorg/rusherhack/core/setting/EnumSetting;
      // 96f: ldc2_w 6593879549646034321
      // 972: lload 2
      // 973: pop2
      // 974: pop2
      // 975: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 978: checkcast org/rusherhack/client/impl/Enum_D62B59
      // 97b: ldc2_w 6599051057453839689
      // 97e: lload 2
      // 97f: pop2
      // 980: pop2
      // 981: invokevirtual java/lang/Enum.ordinal ()I
      // 984: lookupswitch 166 2 0 28 1 58
      // 9a0: aload 6
      // 9a2: bipush 0
      // 9a3: ifne 9ae
      // 9a6: dup
      // 9a7: astore 9
      // 9a9: iload 4
      // 9ab: ifne a2c
      // 9ae: goto 9a2
      // 9b1: ldc2_w 6602180353212305225
      // 9b4: lload 2
      // 9b5: pop2
      // 9b6: pop2
      // 9b7: checkcast net/minecraft/class_151
      // 9ba: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9bd: athrow
      // 9be: aload 5
      // 9c0: ldc2_w 6599309691982451074
      // 9c3: lload 2
      // 9c4: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_AE0E59; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c9: ldc2_w 6598714142995630622
      // 9cc: lload 2
      // 9cd: invokedynamic i (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d2: ldc2_w 6593742526999847473
      // 9d5: lload 2
      // 9d6: pop2
      // 9d7: pop2
      // 9d8: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 9dd: astore 10
      // 9df: aload 10
      // 9e1: ldc2_w 6596051149427304041
      // 9e4: lload 2
      // 9e5: pop2
      // 9e6: pop2
      // 9e7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 9ec: ifeq a2a
      // 9ef: aload 10
      // 9f1: ldc2_w 6596575111130513878
      // 9f4: lload 2
      // 9f5: pop2
      // 9f6: pop2
      // 9f7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 9fc: checkcast org/rusherhack/client/impl/C_6CC4C4
      // 9ff: dup
      // a00: astore 11
      // a02: aload 6
      // a04: ldc2_w 6608086081999393657
      // a07: lload 2
      // a08: pop2
      // a09: pop2
      // a0a: invokevirtual org/rusherhack/client/impl/C_6CC4C4.equals (Ljava/lang/Object;)Z
      // a0d: ifeq 9df
      // a10: aload 6
      // a12: dup
      // a13: astore 9
      // a15: aload 11
      // a17: ldc2_w 6601568873402985042
      // a1a: lload 2
      // a1b: pop2
      // a1c: pop2
      // a1d: getfield org/rusherhack/client/impl/C_6CC4C4.Ѐ I
      // a20: istore 7
      // a22: iload 4
      // a24: ifeq 9fc
      // a27: goto a2c
      // a2a: aload 9
      // a2c: ifnull 8b6
      // a2f: aload 5
      // a31: iload 4
      // a33: ifeq a48
      // a36: goto a48
      // a39: ldc2_w 6602180353212305225
      // a3c: lload 2
      // a3d: pop2
      // a3e: pop2
      // a3f: checkcast net/minecraft/class_151
      // a42: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a45: athrow
      // a46: aload 5
      // a48: ldc2_w 6596284217825451533
      // a4b: lload 2
      // a4c: pop2
      // a4d: pop2
      // a4e: getfield org/rusherhack/client/impl/Module_C1821F.Č Lorg/rusherhack/core/utils/Timer;
      // a51: aload 5
      // a53: ldc2_w 6596425311004384207
      // a56: lload 2
      // a57: pop2
      // a58: pop2
      // a59: getfield org/rusherhack/client/impl/Module_C1821F.g Lorg/rusherhack/core/setting/NumberSetting;
      // a5c: ldc2_w 6593879549646034321
      // a5f: lload 2
      // a60: pop2
      // a61: pop2
      // a62: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a65: checkcast java/lang/Integer
      // a68: ldc2_w 6600240217151655124
      // a6b: lload 2
      // a6c: pop2
      // a6d: pop2
      // a6e: invokevirtual java/lang/Integer.intValue ()I
      // a71: ldc2_w 6607195224785074075
      // a74: lload 2
      // a75: pop2
      // a76: pop2
      // a77: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // a7a: ifne a7e
      // a7d: return
      // a7e: aload 9
      // a80: ifnull c9f
      // a83: aload 1
      // a84: aload 0
      // a85: ldc2_w 6601190273029953095
      // a88: lload 2
      // a89: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_1916; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8e: aload 9
      // a90: ldc2_w 6595121093501743482
      // a93: lload 2
      // a94: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a99: istore 8
      // a9b: bipush 2
      // a9c: bipush 3
      // a9d: ixor
      // a9e: dup
      // a9f: dup
      // aa0: pop2
      // aa1: istore 6
      // aa3: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // aa6: ldc2_w 6596976078415823153
      // aa9: lload 2
      // aaa: pop2
      // aab: pop2
      // aac: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getTradeOfferButtons ()[Lnet/minecraft/class_492$class_493; 1
      // ab1: dup
      // ab2: astore 10
      // ab4: arraylength
      // ab5: istore 11
      // ab7: bipush 5
      // ab8: bipush 3
      // ab9: ishr
      // aba: bipush 1
      // abb: dup
      // abc: pop2
      // abd: dup
      // abe: istore 12
      // ac0: iload 11
      // ac2: if_icmpge b13
      // ac5: aload 10
      // ac7: iload 12
      // ac9: aaload
      // aca: dup
      // acb: astore 13
      // acd: ldc2_w 6608161222194507657
      // ad0: lload 2
      // ad1: pop2
      // ad2: pop2
      // ad3: invokevirtual net/minecraft/class_339.method_25370 ()Z
      // ad6: iload 4
      // ad8: ifeq b37
      // adb: iload 4
      // add: ifeq b10
      // ae0: goto af0
      // ae3: ldc2_w 6602180353212305225
      // ae6: lload 2
      // ae7: pop2
      // ae8: pop2
      // ae9: checkcast net/minecraft/class_151
      // aec: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aef: athrow
      // af0: ifeq b0b
      // af3: goto b03
      // af6: ldc2_w 6602180353212305225
      // af9: lload 2
      // afa: pop2
      // afb: pop2
      // afc: checkcast net/minecraft/class_151
      // aff: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b02: athrow
      // b03: bipush 3
      // b04: bipush 3
      // b05: ixor
      // b06: bipush 1
      // b07: dup
      // b08: pop2
      // b09: istore 6
      // b0b: iinc 12 1
      // b0e: iload 12
      // b10: goto ac0
      // b13: aload 1
      // b14: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // b17: iload 4
      // b19: ifeq b7a
      // b1c: ldc2_w 6598523763895395025
      // b1f: lload 2
      // b20: pop2
      // b21: pop2
      // b22: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I 1
      // b27: goto b37
      // b2a: ldc2_w 6602180353212305225
      // b2d: lload 2
      // b2e: pop2
      // b2f: pop2
      // b30: checkcast net/minecraft/class_151
      // b33: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b36: athrow
      // b37: iload 8
      // b39: if_icmpne b66
      // b3c: iload 6
      // b3e: iload 4
      // b40: ifeq c17
      // b43: goto b53
      // b46: ldc2_w 6602180353212305225
      // b49: lload 2
      // b4a: pop2
      // b4b: pop2
      // b4c: checkcast net/minecraft/class_151
      // b4f: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b52: athrow
      // b53: ifeq bf3
      // b56: goto b66
      // b59: ldc2_w 6602180353212305225
      // b5c: lload 2
      // b5d: pop2
      // b5e: pop2
      // b5f: checkcast net/minecraft/class_151
      // b62: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b65: athrow
      // b66: aload 1
      // b67: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // b6a: goto b7a
      // b6d: ldc2_w 6602180353212305225
      // b70: lload 2
      // b71: pop2
      // b72: pop2
      // b73: checkcast net/minecraft/class_151
      // b76: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b79: athrow
      // b7a: iload 8
      // b7c: ldc2_w 6595190561817782428
      // b7f: lload 2
      // b80: pop2
      // b81: pop2
      // b82: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.setShopItem (I)V 2
      // b87: aload 0
      // b88: aload 1
      // b89: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // b8c: ldc2_w 6598523763895395025
      // b8f: lload 2
      // b90: pop2
      // b91: pop2
      // b92: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I 1
      // b97: ldc2_w 6599676491599125962
      // b9a: lload 2
      // b9b: pop2
      // b9c: pop2
      // b9d: invokevirtual net/minecraft/class_1728.method_7650 (I)V
      // ba0: aload 0
      // ba1: aload 1
      // ba2: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // ba5: ldc2_w 6598523763895395025
      // ba8: lload 2
      // ba9: pop2
      // baa: pop2
      // bab: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I 1
      // bb0: ldc2_w 6596854361981448770
      // bb3: lload 2
      // bb4: pop2
      // bb5: pop2
      // bb6: invokevirtual net/minecraft/class_1728.method_20215 (I)V
      // bb9: ldc2_w 6598270233981403760
      // bbc: lload 2
      // bbd: pop2
      // bbe: pop2
      // bbf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // bc2: ldc2_w 6600532904329776413
      // bc5: lload 2
      // bc6: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bcb: ldc2_w 6598894159196455227
      // bce: lload 2
      // bcf: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd4: new net/minecraft/class_2863
      // bd7: dup
      // bd8: aload 1
      // bd9: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // bdc: ldc2_w 6598523763895395025
      // bdf: lload 2
      // be0: pop2
      // be1: pop2
      // be2: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I 1
      // be7: invokespecial net/minecraft/class_2863.<init> (I)V
      // bea: ldc2_w 6602218651593261335
      // bed: lload 2
      // bee: invokedynamic i (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf3: ldc2_w 6598270233981403760
      // bf6: lload 2
      // bf7: pop2
      // bf8: pop2
      // bf9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // bfc: ldc2_w 6600532904329776413
      // bff: lload 2
      // c00: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c05: ldc2_w 6597390186734790566
      // c08: lload 2
      // c09: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0e: ldc2_w 6594226515754685809
      // c11: lload 2
      // c12: pop2
      // c13: pop2
      // c14: invokevirtual net/minecraft/class_1661.method_7376 ()I
      // c17: bipush -1
      // c18: bipush 1
      // c19: dup
      // c1a: pop2
      // c1b: iload 4
      // c1d: ifeq c81
      // c20: if_icmpeq c58
      // c23: goto c33
      // c26: ldc2_w 6602180353212305225
      // c29: lload 2
      // c2a: pop2
      // c2b: pop2
      // c2c: checkcast net/minecraft/class_151
      // c2f: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c32: athrow
      // c33: bipush 2
      // c34: bipush 1
      // c35: dup
      // c36: pop2
      // c37: bipush 5
      // c38: bipush 2
      // c39: ishr
      // c3a: dup
      // c3b: dup
      // c3c: pop2
      // c3d: ldc2_w 6593304924168633916
      // c40: lload 2
      // c41: pop2
      // c42: pop2
      // c43: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // c46: aload 5
      // c48: goto c8c
      // c4b: ldc2_w 6602180353212305225
      // c4e: lload 2
      // c4f: pop2
      // c50: pop2
      // c51: checkcast net/minecraft/class_151
      // c54: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c57: athrow
      // c58: bipush 2
      // c59: bipush 1
      // c5a: dup
      // c5b: pop2
      // c5c: bipush 3
      // c5d: bipush 2
      // c5e: ishr
      // c5f: bipush 1
      // c60: dup
      // c61: pop2
      // c62: ldc2_w 6593304924168633916
      // c65: lload 2
      // c66: pop2
      // c67: pop2
      // c68: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // c6b: sipush 18326
      // c6e: ldc2_w 3853134473925259470
      // c71: lload 2
      // c72: lxor
      // c73: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_C1821F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c78: bipush 1
      // c79: dup
      // c7a: pop2
      // c7b: bipush 2
      // c7c: bipush 5
      // c7d: iand
      // c7e: bipush 1
      // c7f: dup
      // c80: pop2
      // c81: ldc2_w 6593304924168633916
      // c84: lload 2
      // c85: pop2
      // c86: pop2
      // c87: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // c8a: aload 5
      // c8c: ldc2_w 6596284217825451533
      // c8f: lload 2
      // c90: pop2
      // c91: pop2
      // c92: getfield org/rusherhack/client/impl/Module_C1821F.Č Lorg/rusherhack/core/utils/Timer;
      // c95: ldc2_w 6595289866393649050
      // c98: lload 2
      // c99: pop2
      // c9a: pop2
      // c9b: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // c9e: return
      // c9f: aload 0
      // ca0: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantMenu
      // ca3: ldc2_w 6596714358561406541
      // ca6: lload 2
      // ca7: pop2
      // ca8: pop2
      // ca9: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinMerchantMenu.getTrader ()Lnet/minecraft/class_1915; 1
      // cae: dup
      // caf: astore 6
      // cb1: iload 4
      // cb3: ifeq cde
      // cb6: instanceof net/minecraft/class_1646
      // cb9: ifeq d24
      // cbc: goto ccc
      // cbf: ldc2_w 6602180353212305225
      // cc2: lload 2
      // cc3: pop2
      // cc4: pop2
      // cc5: checkcast net/minecraft/class_151
      // cc8: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ccb: athrow
      // ccc: aload 6
      // cce: goto cde
      // cd1: ldc2_w 6602180353212305225
      // cd4: lload 2
      // cd5: pop2
      // cd6: pop2
      // cd7: checkcast net/minecraft/class_151
      // cda: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cdd: athrow
      // cde: checkcast net/minecraft/class_1646
      // ce1: astore 8
      // ce3: aload 5
      // ce5: dup
      // ce6: ldc2_w 6594482153785417798
      // ce9: lload 2
      // cea: pop2
      // ceb: pop2
      // cec: getfield org/rusherhack/client/impl/Module_C1821F.ġ Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // cef: aload 8
      // cf1: ldc2_w 6593644323439968131
      // cf4: lload 2
      // cf5: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfa: new org/rusherhack/client/impl/C_8C171B
      // cfd: dup
      // cfe: ldc2_w 6599173245094608385
      // d01: lload 2
      // d02: pop2
      // d03: pop2
      // d04: invokestatic java/lang/System.currentTimeMillis ()J
      // d07: aload 8
      // d09: ldc2_w 6596719642733308799
      // d0c: lload 2
      // d0d: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3850; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d12: invokespecial org/rusherhack/client/impl/C_8C171B.<init> (JLnet/minecraft/class_3850;)V
      // d15: ldc2_w 6595012400366585463
      // d18: lload 2
      // d19: pop2
      // d1a: pop2
      // d1b: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.put (ILjava/lang/Object;)Ljava/lang/Object; 3
      // d20: pop
      // d21: goto d30
      // d24: aload 5
      // d26: dup
      // d27: ldc2_w 6601808879520082286
      // d2a: lload 2
      // d2b: pop2
      // d2c: pop2
      // d2d: invokevirtual org/rusherhack/client/impl/Module_C1821F.ѹ ()V
      // d30: ldc2_w 6593555741169561715
      // d33: lload 2
      // d34: pop2
      // d35: pop2
      // d36: getfield org/rusherhack/client/impl/Module_C1821F.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // d39: ldc2_w 6593879549646034321
      // d3c: lload 2
      // d3d: pop2
      // d3e: pop2
      // d3f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // d42: checkcast java/lang/Boolean
      // d45: ldc2_w 6607835689693303069
      // d48: lload 2
      // d49: pop2
      // d4a: pop2
      // d4b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // d4e: ifeq d87
      // d51: ldc2_w 6598270233981403760
      // d54: lload 2
      // d55: pop2
      // d56: pop2
      // d57: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // d5a: ldc2_w 6600532904329776413
      // d5d: lload 2
      // d5e: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d63: ldc2_w 6594403560786164809
      // d66: lload 2
      // d67: invokedynamic i (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C1821F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6c: aload 5
      // d6e: ldc2_w 6602044439774900489
      // d71: lload 2
      // d72: pop2
      // d73: pop2
      // d74: invokevirtual org/rusherhack/client/impl/Module_C1821F.B ()V
      // d77: goto d87
      // d7a: ldc2_w 6602180353212305225
      // d7d: lload 2
      // d7e: pop2
      // d7f: pop2
      // d80: checkcast net/minecraft/class_151
      // d83: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d86: athrow
      // d87: return
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 97658672150889L;
      long var10002 = -4372893932868077422L;
      var10002 = -4367967460679003862L;
      this.ġ.clear();
      long var10001 = -4374333589500220963L;
      this.B();
   }

   private void ό(Object2IntMap<Enum_CC9DDA> var1) {
      long var2 = a ^ 39424112340806L;
      long var10000 = -7678488428984213768L;
      int var4 = C_95FCAA.ǘ();
      Module_C1821F var13 = this;

      try {
         long var20 = -7681370920401552545L;
         var20 = -7676030148139115670L;
         Boolean var15 = (Boolean)var13.ȼ.getValue();
         var20 = -7689660859589156890L;
         if (!var15) {
            return;
         }
      } catch (class_151 var9) {
         long var10001 = -7681802096438443598L;
         throw a(var9);
      }

      int var10002 = 19603;
      long var10003 = 4079389921595728720L ^ var2;
      var10003 = -7674243024857359580L;
      StringJoiner var5 = new StringJoiner(C_78E698.ġ("y'"));
      long var23 = -7677392983318531058L;
      ObjectSet var16 = var1.object2IntEntrySet();
      var23 = -7682217350759135894L;
      ObjectIterator var11;
      ObjectIterator var17 = var11 = var16.iterator();

      while (true) {
         var23 = -7677924679548655470L;
         if (!var17.hasNext()) {
            var18 = var5;
            break;
         }

         var23 = -7678400276705194195L;
         Entry var6 = (Entry)var11.next();

         try {
            long var34 = -7677485881594762312L;
            Enum_CC9DDA var28 = (Enum_CC9DDA)var6.getKey();
            long var35 = -7677641075501076776L;
            String var29 = var28.name();
            long var36 = -7677296723285928492L;
            String var30 = StringUtils.toTitleCase(var29);
            var10003 = -7689855716075666481L;
            var10002 = var6.getIntValue();
            short var44 = 16465;
            long var10004 = 5123326084846006171L ^ var2;
            String var31 = var30 + ": " + var10002;
            long var38 = -7679954571087650915L;
            var18 = var5.add(var31);
            if (var4 != 0) {
               break;
            }

            var17 = var11;
         } catch (class_151 var8) {
            var23 = -7681802096438443598L;
            throw a(var8);
         }
      }

      var23 = -7676935225630687417L;
      String var12;
      String var19 = var12 = String.valueOf(var18);

      try {
         long var39 = -7689593382000436007L;
         long var40 = -7674636112973901989L;
         if (!var19.equals(var13.ɭ)) {
            var10003 = -7680279475377288446L;
            ChatUtils.print(var12);
            long var41 = -7689593382000436007L;
            var13.ɭ = var12;
         }
      } catch (class_151 var7) {
         var23 = -7681802096438443598L;
         throw a(var7);
      }
   }

   private void ѹ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_C1821F.a J
      // 03: ldc2_w 29234219701615
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8018162533159732006
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 44
      // 17: ldc2_w 8021173463612587898
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/Module_C1821F.ş I
      // 20: iflt af
      // 23: goto 33
      // 26: ldc2_w 8020340276081884059
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w 8020340276081884059
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: ldc2_w 8023160188016549230
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_C1821F.Ŧ Lnet/minecraft/class_3850;
      // 4d: iload 3
      // 4e: ifeq ae
      // 51: ifnull af
      // 54: goto 64
      // 57: ldc2_w 8020340276081884059
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: aload 0
      // 65: dup
      // 66: ldc2_w 8022633207694251156
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: getfield org/rusherhack/client/impl/Module_C1821F.ġ Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 6f: swap
      // 70: ldc2_w 8021173463612587898
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: getfield org/rusherhack/client/impl/Module_C1821F.ş I
      // 79: new org/rusherhack/client/impl/C_8C171B
      // 7c: dup
      // 7d: ldc2_w 8018283017002158803
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokestatic java/lang/System.currentTimeMillis ()J
      // 86: aload 0
      // 87: ldc2_w 8023160188016549230
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: getfield org/rusherhack/client/impl/Module_C1821F.Ŧ Lnet/minecraft/class_3850;
      // 90: invokespecial org/rusherhack/client/impl/C_8C171B.<init> (JLnet/minecraft/class_3850;)V
      // 93: ldc2_w 8022142560916189861
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.put (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 9e: goto ae
      // a1: ldc2_w 8020340276081884059
      // a4: lload 1
      // a5: pop2
      // a6: pop2
      // a7: checkcast net/minecraft/class_151
      // aa: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ad: athrow
      // ae: pop
      // af: return
   }

   @Subscribe
   private void Ľ(EventScreen$BuildButtons param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C1821F.a J
      // 003: ldc2_w 13439340965258
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6322113343303719988
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 6315535817451700078
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen.getScreen ()Lnet/minecraft/class_437;
      // 021: dup
      // 022: astore 5
      // 024: iload 4
      // 026: ifne 051
      // 029: instanceof net/minecraft/class_492
      // 02c: ifeq 059
      // 02f: goto 03f
      // 032: ldc2_w 6316560518811042686
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w 6316560518811042686
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_492
      // 054: dup
      // 055: astore 0
      // 056: goto 05a
      // 059: return
      // 05a: ldc2_w 6315640336270728637
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getfield net/minecraft/class_437.field_22789 I
      // 063: aload 0
      // 064: checkcast org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen
      // 067: ldc2_w 6321212441580314245
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageWidth ()I 1
      // 072: isub
      // 073: bipush 2
      // 074: bipush 1
      // 075: dup
      // 076: pop2
      // 077: idiv
      // 078: istore 5
      // 07a: sipush 8880
      // 07d: aload 0
      // 07e: ldc2_w 6319272196674037438
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: getfield net/minecraft/class_437.field_22790 I
      // 087: aload 0
      // 088: checkcast org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen
      // 08b: ldc2_w 6314316546900035316
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageHeight ()I 1
      // 096: isub
      // 097: bipush 2
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: idiv
      // 09c: istore 6
      // 09e: ldc2_w 5881808755583782832
      // 0a1: lload 2
      // 0a2: lxor
      // 0a3: pop2
      // 0a4: pop
      // 0a5: ldc_w "<enc:28f20b2a>"
      // 0a8: ldc2_w 6315812308719318217
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast java/lang/String
      // 0b1: invokestatic org/rusherhack/core/command/exceptions/CommandException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0b4: ldc2_w 6322409732062607521
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast java/lang/String
      // 0bd: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0c0: aload 1
      // 0c1: dup_x1
      // 0c2: aload 0
      // 0c3: invokedynamic onPress (Lorg/rusherhack/client/impl/Module_C1821F;Lnet/minecraft/class_492;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, org/rusherhack/client/impl/Module_C1821F.lambda$onGuiButtonInit$1 (Lnet/minecraft/class_492;Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 0c8: ldc2_w 6305959210110692899
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_4185$class_4241
      // 0d1: checkcast net/minecraft/class_2561
      // 0d4: invokestatic net/minecraft/class_4185.method_46430 (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 0d7: sipush 16602
      // 0da: ldc2_w 7324636256114178992
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_C1821F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: bipush 1
      // 0e5: dup
      // 0e6: pop2
      // 0e7: sipush 10344
      // 0ea: ldc2_w 546583402419917569
      // 0ed: lload 2
      // 0ee: lxor
      // 0ef: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_C1821F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: ldc2_w 6317551523863213776
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual net/minecraft/class_4185$class_7840.method_46437 (II)Lnet/minecraft/class_4185$class_7840;
      // 100: iload 5
      // 102: bipush 5
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: iadd
      // 107: iload 6
      // 109: aload 0
      // 10a: checkcast org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen
      // 10d: ldc2_w 6314316546900035316
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinAbstractContainerScreen.getImageHeight ()I 1
      // 118: iadd
      // 119: ldc2_w 6306330678000293456
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual net/minecraft/class_4185$class_7840.method_46433 (II)Lnet/minecraft/class_4185$class_7840;
      // 122: ldc2_w 6320441823331572511
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 12b: ldc2_w 6315010760097791859
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: putfield org/rusherhack/client/impl/Module_C1821F.Ƅ Lnet/minecraft/class_4185;
      // 134: aload 0
      // 135: aload 1
      // 136: ldc2_w 6315010760097791859
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: getfield org/rusherhack/client/impl/Module_C1821F.Ƅ Lnet/minecraft/class_4185;
      // 13f: bipush 2
      // 140: bipush 5
      // 141: iand
      // 142: bipush 1
      // 143: dup
      // 144: pop2
      // 145: ldc2_w 6318811743748097615
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: putfield net/minecraft/class_339.field_22763 Z
      // 14e: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 151: aload 1
      // 152: ldc2_w 6315010760097791859
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: getfield org/rusherhack/client/impl/Module_C1821F.Ƅ Lnet/minecraft/class_4185;
      // 15b: ldc2_w 6317390239195913145
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_364
      // 164: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 169: pop
      // 16a: return
   }

   public Module_C1821F() {
      long var1 = a ^ 79899261592214L;
      int var10016 = 8957;
      long var10017 = 207983441315987691L ^ var1;
      short var64 = 13534;
      long var10018 = 382305523249026755L ^ var1;
      String var65 = C_78E698.ġ("F s:j4s<d4k9~us'f1b&'\"n!ouq<k9f2b't");
      var10018 = 6388758289258999791L;
      super("AutoTrader", var65, ModuleCategory.MISC);
      short var76 = 28728;
      long var10019 = 6114547090011935273L ^ var1;
      var10019 = 6393424024948390869L;
      String var77 = "w}^w";
      var10019 = 6392876334285539805L;
      this.щ = new EnumSetting<>(var77, Enum_D62B59.WHITELIST);
      short var66 = 8112;
      var10018 = 7346984954601717160L ^ var1;
      var10018 = 6390598874028267252L;
      String var67 = C_78E698.ġ("<enc:71ebd1d9>");
      int var80 = 5 >> 2;
      int var10020 = 5 >> 2;
      var10019 = 6384752359749418293L;
      this.ĳ = new BooleanSetting(var67, Boolean.valueOf((boolean)var80));
      var10016 = (short)28002;
      var10017 = 1697244352524472176L ^ var1;
      var10017 = 6393424024948390869L;
      String var56 = "@[|]w";
      var10018 = 6389582320671134380L;
      Float var70 = 3.0F;
      var10019 = 6389582320671134380L;
      Float var82 = 0.1F;
      long var89 = 6389582320671134380L;
      this.У = new NumberSetting<>(var56, var70, var82, 6.0F);
      int var10015 = 1950;
      long var57 = 7358381573333034377L ^ var1;
      long var58 = 6390598874028267252L;
      String var47 = C_78E698.ġ("<enc:49f82f95>");
      var10016 = 5 >> 2;
      int var83 = 5 >> 2;
      var10017 = 6384752359749418293L;
      this.ќ = new BooleanSetting(var47, Boolean.valueOf((boolean)var10016));
      int var10014 = 31667;
      long var48 = 4752099312454523308L ^ var1;
      long var49 = 6393424024948390869L;
      var10015 = 2 ^ 3;
      int var72 = 2 ^ 3;
      long var60 = 6384752359749418293L;
      this.ȑ = new BooleanSetting("AutoClose", Boolean.valueOf((boolean)var10015));
      int var10013 = 10238;
      long var42 = 3328785731773826528L ^ var1;
      long var43 = 6390598874028267252L;
      String var35 = C_78E698.ġ("C0k4~");
      var10014 = 4 ^ 5;
      var10016 = 4 ^ 5;
      long var51 = 6388619480433918222L;
      Integer var45 = var10014;
      var10015 = 3 ^ 3;
      boolean var73 = true;
      long var62 = 6388619480433918222L;
      Integer var53 = var10015;
      var10016 = d<"o">(1171, 8336874602105614561L ^ var1);
      boolean var84 = true;
      var10017 = 6388619480433918222L;
      this.g = new NumberSetting<>(var35, var45, var53, var10016);
      short var10012 = 5169;
      long var36 = 4854415409228428842L ^ var1;
      long var37 = 6393424024948390869L;
      String var32 = "V_pOu";
      var10013 = 3 & 4;
      boolean var54 = true;
      long var46 = 6384752359749418293L;
      BooleanSetting var10010 = new BooleanSetting(var32, Boolean.valueOf((boolean)var10013));
      int var10011 = 4 ^ 5;
      var10013 = 4 ^ 5;
      long var33 = 6390913315585018862L;
      this.ȼ = var10010.setHidden((boolean)var10011);
      var10012 = 10908;
      long var40 = 1273364185227495561L ^ var1;
      long var41 = 6390598874028267252L;
      this.Ѓ = new C_AE0E59(this, C_78E698.ġ("\"o<s0k<t!)?t:i"));
      this.ġ = new Int2ObjectOpenHashMap();
      this.Č = new Timer();
      long var10006 = 6384266982136975625L;
      this.ɭ = "";
      int var10005 = 1;
      long var10004 = 6388845319810435203L;
      this.ş = -1;
      long var10002 = 6391226860795410451L;
      ǣ = this;
      long var10001 = 6389725615401888859L;
      BooleanSetting var10000 = this.ĳ;
      int var10003 = 1;
      Setting[] var5 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      var10005 = (boolean)1;
      long var19 = 6392058108935716715L;
      var5[var10003] = this.У;
      var10003 = 5 >> 2;
      var10005 = 5 >> 2;
      long var21 = 6390498266143460130L;
      var5[var10003] = this.ќ;
      e<"i">(var10000, var5, 6385573413946755831L, var1);
      int var11 = 1;
      Setting[] var6 = new Setting[5];
      var11 = (boolean)1;
      var11 = 5 >> 3;
      int var22 = 1;
      long var23 = 6384558490066096370L;
      var6[var11] = this.щ;
      var11 = 2 ^ 3;
      var22 = 2 ^ 3;
      long var25 = 6389725615401888859L;
      var6[var11] = this.ĳ;
      boolean var26 = true;
      long var27 = 6388926506074977112L;
      var6[2] = this.ȑ;
      var26 = true;
      long var29 = 6386164828440156388L;
      var6[3] = this.g;
      var26 = true;
      long var31 = 6392334833269339791L;
      var6[4] = this.ȼ;
      e<"i">(this, var6, 6386673519041327345L, var1);
      long var3 = 6387750436571766836L;
      var10001 = 6386424178226089263L;
      C_75C6FC var4 = C_D4316F.π.ʬ();
      long var15 = 6394680457021297321L;
      long var16 = 6394680457021297321L;
      long var17 = 6393951891137886008L;
      var4.registerConfig(this.Ѓ, this.Ѓ);
   }

   @Subscribe
   private void ȧ(EventLoadWorld var1) {
      long var2 = a ^ 123153389158074L;
      long var10002 = -4286453833458319551L;
      var10002 = -4273084348913789191L;
      this.ġ.clear();
      long var10001 = -4280647158837629426L;
      this.B();
   }

   private void B() {
      long var1 = a ^ 135508795567859L;
      boolean var10005 = true;
      long var10004 = 1498730471682639078L;
      this.ş = -1;
      long var10002 = 1498462853568407282L;
      this.Ŧ = null;
   }

   public ModuleCommand ҝ() {
      return new C_D24A03(this, this);
   }

   private boolean ë(class_1914 param1, class_2371<class_1735> param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C1821F.a J
      // 003: ldc2_w 22714449726436
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: astore 10
      // 00c: ldc2_w -5634792129975296595
      // 00f: lload 5
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 016: bipush 3
      // 017: bipush 3
      // 018: ixor
      // 019: bipush 1
      // 01a: dup
      // 01b: pop2
      // 01c: istore 8
      // 01e: bipush 3
      // 01f: bipush 2
      // 020: ishr
      // 021: bipush 1
      // 022: dup
      // 023: pop2
      // 024: istore 9
      // 026: istore 7
      // 028: iload 3
      // 029: dup
      // 02a: istore 3
      // 02b: iload 4
      // 02d: if_icmpge 202
      // 030: aload 2
      // 031: iload 3
      // 032: ldc2_w -5626934511637162401
      // 035: lload 5
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual net/minecraft/class_2371.get (I)Ljava/lang/Object;
      // 03c: checkcast net/minecraft/class_1735
      // 03f: ldc2_w -5631239261022732222
      // 042: lload 5
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 049: dup
      // 04a: astore 0
      // 04b: ldc2_w -5630508984814428613
      // 04e: lload 5
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 055: iload 7
      // 057: ifeq 206
      // 05a: iload 7
      // 05c: ifeq 0c7
      // 05f: goto 070
      // 062: ldc2_w -5636546567093836528
      // 065: lload 5
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: ifeq 09a
      // 073: goto 084
      // 076: ldc2_w -5636546567093836528
      // 079: lload 5
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: iload 7
      // 086: ifne 1fb
      // 089: goto 09a
      // 08c: ldc2_w -5636546567093836528
      // 08f: lload 5
      // 091: pop2
      // 092: pop2
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 1
      // 09c: ldc2_w -5636760042828125602
      // 09f: lload 5
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual net/minecraft/class_1914.method_19272 ()Lnet/minecraft/class_1799;
      // 0a6: ldc2_w -5638225558453206469
      // 0a9: lload 5
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_1799
      // 0b0: checkcast net/minecraft/class_1799
      // 0b3: invokestatic net/minecraft/class_1799.method_31577 (Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z
      // 0b6: goto 0c7
      // 0b9: ldc2_w -5636546567093836528
      // 0bc: lload 5
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: iload 7
      // 0c9: ifeq 10c
      // 0cc: ifeq 0f0
      // 0cf: goto 0e0
      // 0d2: ldc2_w -5636546567093836528
      // 0d5: lload 5
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: iload 8
      // 0e2: aload 0
      // 0e3: ldc2_w -5633790185274939475
      // 0e6: lload 5
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 0ed: iadd
      // 0ee: istore 8
      // 0f0: aload 0
      // 0f1: aload 1
      // 0f2: ldc2_w -5630728327923044921
      // 0f5: lload 5
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual net/minecraft/class_1914.method_8247 ()Lnet/minecraft/class_1799;
      // 0fc: ldc2_w -5638225558453206469
      // 0ff: lload 5
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_1799
      // 106: checkcast net/minecraft/class_1799
      // 109: invokestatic net/minecraft/class_1799.method_31577 (Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z
      // 10c: iload 7
      // 10e: ifeq 137
      // 111: ifeq 135
      // 114: goto 125
      // 117: ldc2_w -5636546567093836528
      // 11a: lload 5
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: iload 9
      // 127: aload 0
      // 128: ldc2_w -5633790185274939475
      // 12b: lload 5
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 132: iadd
      // 133: istore 9
      // 135: iload 8
      // 137: iload 7
      // 139: ifeq 1ff
      // 13c: aload 1
      // 13d: ldc2_w -5636760042828125602
      // 140: lload 5
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual net/minecraft/class_1914.method_19272 ()Lnet/minecraft/class_1799;
      // 147: ldc2_w -5633790185274939475
      // 14a: lload 5
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 151: if_icmplt 1fb
      // 154: goto 165
      // 157: ldc2_w -5636546567093836528
      // 15a: lload 5
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: aload 1
      // 166: ldc2_w -5630728327923044921
      // 169: lload 5
      // 16b: pop2
      // 16c: pop2
      // 16d: invokevirtual net/minecraft/class_1914.method_8247 ()Lnet/minecraft/class_1799;
      // 170: ldc2_w -5630508984814428613
      // 173: lload 5
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 17a: iload 7
      // 17c: ifeq 1fa
      // 17f: goto 190
      // 182: ldc2_w -5636546567093836528
      // 185: lload 5
      // 187: pop2
      // 188: pop2
      // 189: checkcast net/minecraft/class_151
      // 18c: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18f: athrow
      // 190: ifne 1e5
      // 193: goto 1a4
      // 196: ldc2_w -5636546567093836528
      // 199: lload 5
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: iload 9
      // 1a6: iload 7
      // 1a8: ifeq 1ff
      // 1ab: goto 1bc
      // 1ae: ldc2_w -5636546567093836528
      // 1b1: lload 5
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: aload 1
      // 1bd: ldc2_w -5630728327923044921
      // 1c0: lload 5
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: invokevirtual net/minecraft/class_1914.method_8247 ()Lnet/minecraft/class_1799;
      // 1c7: ldc2_w -5633790185274939475
      // 1ca: lload 5
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 1d1: if_icmplt 1fb
      // 1d4: goto 1e5
      // 1d7: ldc2_w -5636546567093836528
      // 1da: lload 5
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: bipush 1
      // 1e6: dup
      // 1e7: dup
      // 1e8: pop2
      // 1e9: goto 1fa
      // 1ec: ldc2_w -5636546567093836528
      // 1ef: lload 5
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast net/minecraft/class_151
      // 1f6: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f9: athrow
      // 1fa: ireturn
      // 1fb: iinc 3 1
      // 1fe: iload 3
      // 1ff: goto 02b
      // 202: bipush 0
      // 203: bipush 1
      // 204: dup
      // 205: pop2
      // 206: ireturn
   }

   private static Object2IntOpenHashMap<class_5321<class_1887>> Զ(class_9304 var0) {
      long var1 = a ^ 3436076459710L;
      long var10000 = 6671843021758083319L;
      int var9 = C_95FCAA.Ӆ();
      Object2IntOpenHashMap var4 = new Object2IntOpenHashMap();
      int var3 = var9;
      long var10001 = 6668890715840353878L;
      Set var10 = var0.method_57539();
      var10001 = 6668548354232013825L;
      Iterator var5;
      Iterator var11 = var5 = var10.iterator();

      while (true) {
         var10001 = 6668327834503078250L;
         if (!var11.hasNext()) {
            var12 = var4;
            break;
         }

         var10001 = 6667851216213640917L;
         Entry var8 = (Entry)var5.next();

         try {
            var12 = var4;
            if (var3 == 0) {
               break;
            }

            long var10002 = 6668766444548547136L;
            class_6880 var17 = (class_6880)var8.getKey();
            var10002 = 6671351869591630102L;
            Optional var18 = var17.method_40230();
            var10002 = 6679199151611932997L;
            class_5321 var19 = (class_5321)var18.get();
            long var10003 = 6678842658982873655L;
            int var22 = var8.getIntValue();
            var10003 = 6671149958087115324L;
            var4.put(var19, var22);
            var11 = var5;
         } catch (class_151 var7) {
            var10001 = 6673456457222211658L;
            throw a(var7);
         }
      }

      return var12;
   }

   static {
      b();
      long var16 = a ^ 133360550020486L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[15];
      int var23 = 0;
      String var22 = "\u0084Ò\u0090z¹3\u008aï½dØÑë%\u00ad8\u0014x1%aÏ\u0085Éï\u009f+ÂÒ¢½\u0002\u0010H³\u000b\u00044\u0013wÓX\u0083Ï\u0017öì¾ç8¡ð\u009fq0á¦\u0002V?MSE\u001eù3\u009d°9<¡Û\b¡Î\u007f\u000fÃ\u0005iò\u007fø×¬I½È_É°âµ9±\u001e\u00043Y=qªX\"#3 ¨¹Òt=Ú]ÔÍ\u000e»×\u0090w:3Ë\u0090ÆIÃ$£\u008d\u008c¥]\u001b'§ª.\u0010^d9´×LO.³\u000b\tg\u0085·$Ã\u0010\u0019U\u0089G%ð7bDPì\u0015/Ï!;8J{u\nº\båw±\u000bk<o»z\u008fûÐjW¥\u009b\u008aåj/NpÊ7FI\f\u00ad\u0011IP\u0019§<ðÍé«M¼µ\r0På\u0088ü-\u0084ñ\u0010¾\u008aæ\"zzk\u0012²ÞÖ\tg5ÿ\u0098\u0010k8d\u0086a\u0084\u008fizé8ä:\u0080\u000f\u0095 ørÓ\u001f²Û©ºàÝWÎðñþÔÞ\t«\u001dØr~ñíÊ\b;Æ±\u0091¼ \u001bs\u0093DëÕQ\u001a7@\u008cØ\u0096\u0095DR\u0011#ªj\u0000»\to¼\u0088¼\u0080ª\u009fèÀ8p=¼\u0081xÏü\u0019\u0000\u00ad\\!ø¢V\u009cºúc¡àî{\u0093H\u0004Lÿ±`\u007f{M©Ê\u0080,\u00ad\u0088\u0001VPîm:cK\u0094\u0089½ê<Ïì\u0019\t\u0010BH \u0006\u0003_@\u008a H½Þpu>c";
      int var24 = "\u0084Ò\u0090z¹3\u008aï½dØÑë%\u00ad8\u0014x1%aÏ\u0085Éï\u009f+ÂÒ¢½\u0002\u0010H³\u000b\u00044\u0013wÓX\u0083Ï\u0017öì¾ç8¡ð\u009fq0á¦\u0002V?MSE\u001eù3\u009d°9<¡Û\b¡Î\u007f\u000fÃ\u0005iò\u007fø×¬I½È_É°âµ9±\u001e\u00043Y=qªX\"#3 ¨¹Òt=Ú]ÔÍ\u000e»×\u0090w:3Ë\u0090ÆIÃ$£\u008d\u008c¥]\u001b'§ª.\u0010^d9´×LO.³\u000b\tg\u0085·$Ã\u0010\u0019U\u0089G%ð7bDPì\u0015/Ï!;8J{u\nº\båw±\u000bk<o»z\u008fûÐjW¥\u009b\u008aåj/NpÊ7FI\f\u00ad\u0011IP\u0019§<ðÍé«M¼µ\r0På\u0088ü-\u0084ñ\u0010¾\u008aæ\"zzk\u0012²ÞÖ\tg5ÿ\u0098\u0010k8d\u0086a\u0084\u008fizé8ä:\u0080\u000f\u0095 ørÓ\u001f²Û©ºàÝWÎðñþÔÞ\t«\u001dØr~ñíÊ\b;Æ±\u0091¼ \u001bs\u0093DëÕQ\u001a7@\u008cØ\u0096\u0095DR\u0011#ªj\u0000»\to¼\u0088¼\u0080ª\u009fèÀ8p=¼\u0081xÏü\u0019\u0000\u00ad\\!ø¢V\u009cºúc¡àî{\u0093H\u0004Lÿ±`\u007f{M©Ê\u0080,\u00ad\u0088\u0001VPîm:cK\u0094\u0089½ê<Ïì\u0019\t\u0010BH \u0006\u0003_@\u008a H½Þpu>c"
         .length();
      char var21 = ' ';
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
                     c = new String[15];
                     j = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[6];
                     int var8 = 0;
                     String var9 = "Ñà\u0016¸øN¬ÓÜ\u0092Wm\u0086ìéIñÇ©ê»ÿ\u0084æ{K\u0088Ô\u0087ß_\u0014";
                     int var10 = "Ñà\u0016¸øN¬ÓÜ\u0092Wm\u0086ìéIñÇ©ê»ÿ\u0084æ{K\u0088Ô\u0087ß_\u0014".length();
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
                                    i = new Integer[6];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -7746426992342707972L;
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
                                    k = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "&\u0011TëÙ-.\u0004óXÀ;ùÅô'";
                                 var10 = "&\u0011TëÙ-.\u0004óXÀ;ùÅô'".length();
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

                  var22 = "\u0019µ\u00009\u0096ÓA;¤\ni\u0019ê\u008bYý }Z\u0004.G¢P®g\u001b \u0019?\u00048\fä HAÖè\u0001_më!}\u0000ò#\u0006";
                  var24 = "\u0019µ\u00009\u0096ÓA;¤\ni\u0019ê\u008bYý }Z\u0004.G¢P®g\u001b \u0019?\u00048\fä HAÖè\u0001_më!}\u0000ò#\u0006".length();
                  var21 = 16;
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31378;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C1821F", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C1821F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27890;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C1821F", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C1821F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 7;
               case 2 -> 46;
               case 3 -> 35;
               case 4 -> 39;
               case 5 -> 6;
               case 6 -> 24;
               case 7 -> 32;
               case 8 -> 56;
               case 9 -> 8;
               case 10 -> 59;
               case 11 -> 48;
               case 12 -> 62;
               case 13 -> 57;
               case 14 -> 40;
               case 15 -> 58;
               case 16 -> 61;
               case 17 -> 4;
               case 18 -> 22;
               case 19 -> 42;
               case 20 -> 43;
               case 21 -> 36;
               case 22 -> 53;
               case 23 -> 2;
               case 24 -> 11;
               case 25 -> 21;
               case 26 -> 47;
               case 27 -> 28;
               case 28 -> 20;
               case 29 -> 60;
               case 30 -> 51;
               case 31 -> 0;
               case 32 -> 44;
               case 33 -> 45;
               case 34 -> 37;
               case 35 -> 50;
               case 36 -> 31;
               case 37 -> 52;
               case 38 -> 5;
               case 39 -> 17;
               case 40 -> 12;
               case 41 -> 3;
               case 42 -> 25;
               case 43 -> 41;
               case 44 -> 30;
               case 45 -> 19;
               case 46 -> 63;
               case 47 -> 27;
               case 48 -> 54;
               case 49 -> 26;
               case 50 -> 10;
               case 51 -> 15;
               case 52 -> 23;
               case 53 -> 9;
               case 54 -> 33;
               case 55 -> 1;
               case 56 -> 18;
               case 57 -> 29;
               case 58 -> 38;
               case 59 -> 13;
               case 60 -> 49;
               case 61 -> 55;
               case 62 -> 14;
               default -> 34;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      l[0] = "Z3\u0015YhBF)\u0017\u0005rVV*\\\u0014v^P/\u0006YsZE-\\̋";
      l[1] = int.class;
      m[1] = "java/lang/Integer";
      l[2] = "\u00017.\"7y\u000179~;v\u001b|9`;c\u001c\rk;c)";
      l[3] = boolean.class;
      m[3] = "java/lang/Boolean";
      l[4] = "\u000fcgvyc\u000fcp*ul\u0015(p4uy\u0012Y!k#;";
      l[5] = "@J\u0003]\u000eZKE\u0012\u0012oT@N\u0016H";
      l[6] = "U`5Ts@U`\"\b\u007fOO+\"\u0016\u007fZHZpC/\u001d";
      l[7] = "[3\u001c;Y\u0017[3\u000bgU\u0018Ax\u000byU\rF\tY\"\u0007K";
      l[8] = "J<~:98V&|f#,F%7w'$@ m:\" U\"7¡";
      l[9] = "g;\u0000)\u000e*g;\u0017u\u0002%}p\u0017k\u00020z\u0001E2R";
      l[10] = "hx\\~\u0005\u001etb^\"\u001f\nda\u00153\u001b\u0002bdO~\u0016\u001bn$Z3\u0014\u000etyT\"\u0004E`\u007fR~>&nrR>:\u000euiS1\u0019\u001fTiI5\u0012\u0005";
      l[11] = "w\u0018\u0010\u0010\u0017lA=\u0010\u0010\u00000M2\n[\u0000.M'\r*W{\u001ep\u001d\u0019\u00021_\u000bJLPy";
      l[12] = "N8\rp\u0006<N8\u001a,\n3Ts\u001a2\n&S\u0002MgY";
      l[13] = "1kA\\y+1kV\u0000u$+ V\u001eu1,Q\u0004E$q";
      l[14] = "\u000b\u001eS\u0003N.\u0017\u0004Q_T:\u0007\u0007\u001aNP2\u0001\u0002@\u0003]+\rBRH]/\u0011\u001eQ\u0003Q4\u0000\u0019XH\u0012\u0016\u000b\bAAY";
      l[15] = "ejw&8\tnefiE\u0011}bo ";
      l[16] = "#\u0012NQ?1#\u0012Y\r3>9YY\u00133+>(\u000bFcn";
      l[17] = "gl7\u0001\u0004\u0016gl ]\b\u0019}' C\b\fzVw\u0016[[je\"\\\u001a =0p";
      l[18] = "H)oU^GT3m\tDSD0&\u0018@[B5|UE_W7&ǿ";
      l[19] = "\"x4\u007f=G>b6#'S.a}2#[(d'\u007f&_=f}°";
      l[20] = void.class;
      m[20] = "java/lang/Void";
      l[21] = "I\\0\"\u0014/UF2~\u000e;EEyo\t(C\u00009c\u00123@G4m\u00123I@yB\t.OH>o\u0007.OA9X\u001f*C";
      l[22] = "*\u001ao0)T*\u001axl%[0Qxr%N7 \"-t\t";
      l[23] = "uk\u0006|w|qv\u0006mj|2yIzm`hvD'vwvzK}j;S}Blza.VF}Veyq`hj}Q~X";
      l[24] = "7\"UT#{7\"B\b/t-iB\u0016/a*\u0018\u0010Mw ";
      l[25] = "\u007fcb+V\u007f\u007fcuwZpe(uiZebY'2\t.";
      l[26] = "N\u0019\u0016\u0018&sP\u0011\fWDoW\f";
      l[27] = "\u0019t~\u0015\u0011R\u0005n|I\u000bF\u0015m7X\u000fN\u0013hm\u0015\nJ\u0006j7ʻ";
      l[28] = "i(t7\u0013:u2vk\t.e1=z\r&c4g7\b\"v6=ť";
      l[29] = "a\u001b\u007f\tQ~\u0014;t\u0006@1u5\u007f\rDk\u0001";
      l[30] = "H\u001b\t\u0004stT\u0001\u000bXi`D\u0002@InsBG\rEllF\u0007\n\u0004dyD\f\u001e^hnI\u001a@inlJ\b\u0000NDyD\f\u001e^hnI";
      l[31] = "wW @SakM\"\u001cIu{Ni\rM}}K3@@dq\u000b!\u000b@`mW\"@B{uH&\u0000E:UJ#\u001bMq[J*\u0003@z|";
      l[32] = "%=&P\u000e\u00129'$\f\u0014\u0006)$o\u001d\u0013\u0015/a2\u001b\b\u0013#!&P>\b%#$\u001f\u00124/;5\u0017\u0012\u0000";
      l[33] = "j}BNG\u001cvg@\u0012]\bfd\u000b\u0003Z\u001b`!V\u0005A\u001dlaBNf\fq{L\u000eR";
      l[34] = "H,>c:3L1>r'3\u000f>qe /U1|8;8K=sb'tn:zs7.r=d";
      l[35] = "'\\\u0002T3\u0016#A\u0002E.\u0016`NMR)\n:A@\u000f2\u001d$MOU.Q\u0001JFD>\u000b\u0007\\IS<\u000b!Z";
      l[36] = "I*\u0006\"N?W\"\u001cm)>F9\u00117\u000f8";
      l[37] = "'\u0005(&&r#\u0018(7;r`\u0017g <n:\u0018j}'y$\u0014e';5\u0001\u0013l6+o|8h'\u0005z>";
      l[38] = "`I\u00010H\u001adT\u0001!U\u001a'[N6R\u0006}TCkI\u0011cXL1U]F_E E\u0007;tA1k\u0012y\u0019j+R\u0001p";
      l[39] = "W\u001aY-\u007f*\\\u0015Hb\u0013)R\u0017J-?";
      l[40] = "\u001e\t0`L\\\u0002\u00132<VH\u0012\u0010y-Q[\u0014U\":WE\u0002U\u0004:L@\u001f\u001c\u0002:WE\u0002";
      l[41] = "\u001b\u001e\u007f'NG\u0007\u0004}{TS\u0017\u00076jP[\u0011\u0002l']B\u001dBm}U^\u0007B[a]F!\u0018qeO";
      l[42] = "9\u0018n,wC'\u0010tc\nB!\u0010v*\u0013Y:\u0017}?";
      l[43] = "hjSc#SceB,NWcyvg|JgeFg";
      l[44] = "4%\u0001szr(?\u0003/`f8<H>dn>9\u0012saj+;Hǯ";
      l[45] = "`Q\tNc\b`Q\u001e\u0012o\u0007z\u001a\u001e\fo\u0012}kIQ6T";
      l[46] = "\u0000,n}5m\u0000,y!9b\u001agy?9w\u001d\u0016(fn5";
      l[47] = ":d\u0003+5$:d\u0014w9+ /\u0014i9>'^C4`xpb\u001bd+>\u000b5E1i";
      l[48] = "?\u000e~\u001bW\u0019?\u000eiG[\u0016%EiY[\u0003\"4>\u0004\u0002Eu\bfTI\u0003\u000e\\2\u0001\n";
      l[49] = "\u0000w\u007f*\u001aH\u001cm}v\u0000\\\fn6g\u0004T\nkl*\tM\u0006+}r\rS\u001bv6g\u0004T\nkl*\u001b^\u001d`}jFx\u0019`vp;^\u001d`}j";
      l[50] = "&\\`(1\u0010&\\wt=\u001f<\u0017wj=\n;f 5k";
      l[51] = "\u0010>u]\u0013w\u0010>b\u0001\u001fx\nub\u001f\u001fm\r\u00044AK.";
      l[52] = "Jjn,i\u0003Vplps\u0017Fs'aw\u001f@v},z\u0006L6hax\u0013VkfphXBm`,R;L``lZ\u0014Vl{cx\u0002fwgvz\u001fK}{Qx\u0004@}g";
      l[53] = "c^@\u0011\u0016\u001c\u007fDBM\f\boG\t\\\b\u0000iBS\u0011\u0005\u0019e\u0002F\\\u0007\f\u007f_HM\u0017GkYN\u0011-$eTNQ7\n~IBQ";
      l[54] = "c(2htTc(%4x[yc%*xN~\u0012up-";
      l[55] = "A\u0012-\u0010\u0004bE\u000f-\u0001\u0019b\u0006\u0000b\u0016\u001e~\\\u000foK\u0003e\\\u0015-,\u0004\u007f\u001a)a\u000f\u000fh\\+b\u0015";
      l[56] = ";A\rX1\\'[\u000f\u0004+H7XD\u0015,[1\u001d\u0019\u00137]=]\rX\r\\9Q\u000f\u0004\u0010L G\u0003\u0018$";
      l[57] = "7T*\t\u0005|<[;Fm|2T(";
      l[58] = float.class;
      m[58] = "java/lang/Float";
      l[59] = "7_&wKC\u001ef:mI\u001f\u0004r*n\u0002\u000e\u0003a,+_\b\u0018g kKC?v=qE\u0003\u000b(";
      l[60] = "[- )\u000b\u0018P\"1fl\u001aE)1-W";
      l[61] = "W/#z!\u0013K5!&;\u0007[6j7<\u0014]s71'\u0012Q3#z\u0016\bM0\u00171'\u0012Q3#";
      l[62] = "\u00061?F\u001bK\u001a+=\u001a\u0001_\n(v\u000b\u0005W\f-,F\bN\u0000m>\r\bJ\u001c1=F\u0004Q\r64\rGs\u0006'-\u0004\f}\b7=\u000f\u0006L\u0010";
      l[63] = "\u0017V\u0002i\u001aU\u000bL\u00005\u0000A\u001bOK$\u0004I\u001dJ\u0011i\u0001M\bHK!";
      l[64] = "46\u001a}L\u0016(,\u0018!V\u00028/S0R\n>*\t}ѡ";
      l[65] = "\f=e|C5\u0010'g Y!\u0000$,1])\u0006!v|X-\u0013#,©";
      l[66] = "}\u001c.s\u0014yT%2i\u0016%N1\"j]4I\"$/\u00002R$(o\u0014yu55u\u001a9Ak";
      l[67] = "lvnc7\fpll?-\u0018`o'.)\u0010fj}c$\tj*j\"+\u001fjc'\u000e*\u0017emn87\u0018wmf#";
      l[68] = "\u0011\u001e\u0010\u001dm:\r\u0004\u0012Aw.\u001d\u0007YPp=\u001bB\u0004Vm&\u001f\u0000\u001eIza7?\u0012Av.\u0012\u0005\rR}#\u001b";
      l[69] = "YF h[?GN:'::GN9g\u0014&";
      l[70] = "n0o!x\u0016p8un\u0005\u0006p";
      l[71] = "K\u0007\u0012\u001e\u0007fK\u0007\u0005B\u000biQL\u0005\\\u000b|V=P\bR?";
      l[72] = "lh8jvrlh/6z}v#/(zhqR\u007f|.+";
      l[73] = "Jm@\u0017aCAbQX\u001cVSxS\u001b";
      l[74] = long.class;
      m[74] = "java/lang/Long";
      l[75] = "\n\u0003s<;<\u0016\u0019q`!(\u0006\u001a:q% \u0000\u001f`< $\u0015\u001d:Į";
      l[76] = "aA\u0011];\"aA\u0006\u00017-{\n\u0006\u001f78|{TEb}";
      l[77] = "X6:=<~D,8a&jT/sp\"bR*)=/{^j(g'gDj\u0014}8nY02a7^C-1`";
      l[78] = "{KAy\u001b@eC[6vZ}FR{A\\~D";
      l[79] = "`[=!FG`[*}JHz\u0010*cJ]}a\u007f<\u001f";
      l[80] = "YEg91\u0007YEpe=\bC\u000ep{=\u001dD\u007f!\"eX";
      l[81] = "-.$0 w-.3l,x7e3r,m0\u0014c&x,";
      l[82] = "\r\\O \u000b<\r\\X|\u00073\u0017\u0017Xb\u0007&\u0010f\u000e=Td";
      l[83] = "2W7G7U.M5\u001b-A>N~\n*R8\u000b%\u001d,L.\u000b\u0004\u0000(E/";
      l[84] = "\u001731f\u0004&\u000b)3:\u001e2\u001b*x+\u001a:\u001d/\"f¼";
      l[85] = "fAlo \u001ffA{3,\u0010|\n{-,\u0005{{)stA";
      l[86] = "Nb\b\u0017)!Nb\u001fK%.T)\u001fU%;SXM\u000brp";
      l[87] = "w\u0004m\fdbk\u001eoP~v{\u001d$Az~}\u0018~\fwgqX\u007fV\u007f{kX]Md{|#~Kzd";
      l[88] = "uZ\u0012k\u001d\u0017kR\b$U\u0017qX\u0010c\\\f1k\u0016oW\u000b|Z\u0010o";
      l[89] = "|Jy6\u0001<bBcyn;dJv$";
      l[90] = ".\u0016L\"I\u0012[6G-X]:8L&\\\u0007N";
      l[91] = "B\u0006IQ\u0010E^\u001cK\r\nQN\u001f\u0000\u001c\u000eYH\u001aZQ\u0003@DZ]\u0006\u0011DH\u0019\u000060_Y\u0015Z\u0016\r^`\u0015@\u001e\u0005U_";
      l[92] = "\u0013+\u001co\u001a|\u0013+\u000b3\u0016s\t`\u000b-\u0016f\u000e\u0011_uA";
      l[93] = "iHY\u0016BxiHNJNws\u0003NTNbtr\u001c\u000e\u0019 ";
      l[94] = "()1\u0016,S()&J \\2b&T I5\u0013v\u0000t\t";
      l[95] = "_s\u0012|(\u0006A{\b3K\u0012E";
      l[96] = "\u001e\u001bw\u0005%x\u0002\u0001uY?l\u0012\u0002>H;d\u0014\u0007d\u00056}\u0018GqH4h\u0002\u001a\u007fY$#\u0016\u001cy\u0005\u001e@\u0018\u0011yE\u001ah\u0003\nxJ9y<\f~^";
      l[97] = "\u0004\"gh+\u0018\u0004\"p4'\u0017\u001eip*'\u0002\u0019\u0018\"\u007fwD";
      l[98] = "\f7\f\u001aYh\f7\u001bFUg\u0016|\u001bXUr\u0011\rK\u0005\u0004";
      l[99] = "[)a9a\u000bG3ce{\u001fW0(t\u007f\u0017Q5r9r\u000e]uTb`\u0016Q)Nvp\u0015u\u000bO";
      l[100] = "{\u000esu4\ng\u0014q).\u001ew\u0017:8*\u0016q\u0012`uЀ";
      l[101] = "\\/T|\"{@5V 8oP6\u001d1<gV3G|1~Zst>?lR1@";
      l[102] = "\u000e1c\u00116#Y #\u0006+\u0018ԙ^c\u0001/%\t'f\b/r\r";
      l[103] = "tnl-j'#\u007f,:w\u001cǰ\u0001l>< .1(+3,/";
      l[104] = "CWH\u001a*\u0007Y\u001e\u0013\u0010\u0014\nJJwV~8KZPJr\f]&\u0015B$\u000eFZ\u0010A/\u000eA&AEu\\M\u001bMRh\u0012&";
      l[105] = "\u001f(D\u0002\u0006f\u0018)\u0019\u0005f7\u001b95^\u001d \u0012,\by\u000f=\u001bE\u0010O\u00002I/\u0003\u0004\u0016bv";
      l[106] = "\u0017\u0000S6FU\u0015U\nf}Ҳ*\u0000N6G\u001fJ\u0014Yn@'";
      l[107] = "`'\fV\u0014|$dRS\u0005\u00122y^Z\u001f\u00124sR\f\u000e/8dOBe";
      l[108] = "\u0013A\u0010h(i\u0017N\u001elC~\u0000^\u0000b/LQ\u001c\\>{\u001b\u0012\u001d\u001ed9&\u0001]ZiCkQXQ>=`\fBX\u00053t\u001fX\u0012~*f\u0003X`";
      l[109] = "f\u0006%0Mzv\u0019#o+L_'\u0001HgTL6\fL`FV1L|Pl*\u001b3lOju";
      l[110] = "xj<\u0002e=okj\r\u00044m{9\u0019\u007fY(<`\u001f;8)x-\u0014\u0004c+e=\u0007?<km`}";
      l[111] = "Z0|p\u0005P\tf80oH\\w''\u0003z\u000b6|\u007fW-\u000b4$-\u0015\u0016Tt,po";
      l[112] = "y\u007f;\u000f7\u0018i`=PQ*A\\\u000eo\u0006;^M\u001es\u0006#E_\u000e>,\u001cm54A<\u0003kj";
      l[113] = "T\u0000+j\u00141D\u0007sgy8@\u001aQb\u0005\tD\u0002miyn\u0012\f|z\u00066A\u001ev\u0004";
      l[114] = "y\u0018F\u001e\u000b=qN[\u001c`gd\u0019@\u0012\tk]\u0017@\u0002\r\r9AG\u0012\u001a6f\u0001OO`";
      l[115] = "ZYtA'QCKhAUOGJf\\9}\u0016\b:\u0000n*\u0013\tlW+UKZ~]U\u0013\u0015\\jE*KFN`;%EXLt@<WDL\u0006";
      l[116] = "\u000f{\nl\u000bqM \u0007mJIY}\u001c\\\u0007s\u0006r_=\u00067Ky`";
      l[117] = "gs ~e*e&y.^ȽZ~6x4g0m}nd";
      l[118] = "yO[\u000enY|\u0012P\u001e_D-S\n\u00053v}\u001fT_`!.UZ\u00045\u0011 O\u000b\u000f_";
      l[119] = "[9Wr;\u0007L{_u\\3o^yB\\\u0010\bmT\u007f%\u0007JeS";
      l[120] = "<:B\u000b\u0017$x/M\u0007\u0016\u0014n0\u0016O#/8mJ7Mx~;\u0002N\u0012w9l\n7";
      l[121] = "\u001a\t\u000f4w\u0010BUY<s\u007f_\r\\-h'J\u0017L#\u007f\u007f\u001aS]\"m\u0000B\u0000O(\u0013E\u001c\u000fZ4(\u001a\\\u0007\u0007N";
      l[122] = "!q\u0006\u0006bM#$_VYѾ\u001c,^\n?\u0005x-X\u0004dX";
      l[123] = "\u000fASd+\u0013VVK|`,ѥ$\u000ekk\\\u000eHX37\u0010F$\u000ek\"Q\u000eXGr:JK$\r28AL\u001fRr0\u001c6";
      l[124] = "B\u001cv;~;JJk9\u0015uQ\u001ei7Re8@+9xq\u0003\u001fk1%\u000bB\u001cv;~;JJk9\u0015";
      l[125] = "kXH]h\u001b)LG\u001c\u0014\u0011=M6Z+\u0014<OI\u0002x\u000661\nY$\u001coP\u000b\u001di\u0017P";
      l[126] = "g\u0011\u001cvd>e\u0004L$Xka\u001e\rr9f}xM!hb9\u0019Le%i\u0006BNx5z=\u001d\u000eph\u0000";
      l[127] = "D{06-\u0010\rb(-hl\u0013|$/y;@-q{\u0015U\u001bd4si\u001c\u0002|/6";
      l[128] = "/T\u0015G|@f\u0016\u0016\u0013\u0012]<\t\u0012\u0016n\u0000\u0017\r\u00030tF,\u001a$\u0010n:0\u0011D\u000f/\u0002)\u0010F\u0019\u0012";
      l[129] = "c0\u0012z\u001c\u0006s7Jwq\u000fw*jy\u0000`&l\u0019vN\u0001'(T}q";
      l[130] = "\nTO$\u001bX\u001b\u001c\u00023j\u0015\u0017y\\=\u000e\u0004;LF,j\u0000\u0000CW~\u0000\u0013KU\u0007A\u0003\u0019\u0016O\u0002+\u0010R\u0000\u001f=";
      l[131] = ">Vj\u001c\u0016a0L;\u0017|4=P:\u001d\u0010\u0006m\u0013gAMQiG%D\u001242]1F\u0019Q";
      l[132] = "F@$1\b\\\u000eD(j\u001eg\u0010\u0015=\u0010\t\u000e\u0010\u0015\u001e0\u0000\u001b\u001fxxn\u0006\u000b\u0001\u0007 =\u0014\u0001\u007f";
      l[133] = "Pn8+6!C%.{\t%^d;(uKPn8+6!C%.{\tr@n7?b6Tl1$\t\"Ix4~c1\u0002ndA";
      l[134] = ".\"\u00031\u001cmfbWnJ\fr4\u0013j\u001c`@bV7G<\u0017`\u00132\u0006j-6\u0015x\u0001l\u0017";
      l[135] = "\u0012c\u001c|<xSh\u0015>=\u0016ϣSI4;n@=\b?2,A";
      l[136] = "^\u0014jP6\u0001\u001dD%\u0005\u0006\u0010\fT\u000b\u0012o\u0013\fo9\u0006k\u0005+U+\u0014a\u0019\u001a(h\u000ee\u0018\u0006J9\u0006<Ga";
      l[137] = "\u001b>\u0016{es\bu\u0000+Zg\u001b*\r|\u001dwrrJ!8&\u0013s\u000el3\u0019\u001b>\u0016{es\bu\u0000+Z";
      l[138] = "\u0002/\u0003RqCF:\f^psP%W\u0016EH\u0006x\bn+LQ.L\u0011s\u001fC$2";
      l[139] = "Oq6O*\u0017\u00114\"\u0018p)\u0018l?D'~O2j\u001et)Oq/Q&J\u0018=(^7";
      l[140] = "{2?\u0000v>(,7ZuS-\"\"96:.\"$eu-) &\u00011:+=0e";
      l[141] = "yQN0Ex?T\u0010bT\u0015%SUkAy\u0017\u0001\u00130\u001f\u0015yS\u00187E%=F\u0017;D\u0015";
      l[142] = "v\u001a-sBtj]ms.-{\u001b7.B\u001f,_mp\u0013H/X=%P7w\u000b//.%x\u0006h\"\u0013)o\u001b&I";
      l[143] = "03mLqsf?*IJ*a-5\u0013&\u0018<khLJvl`9E2s1k)t";
      l[144] = "z1LSnGxd\u0015\u0003UZGl\u0011\\8L(jPX:G";
      l[145] = "8o$\t[(|,z\fJF{8~\u000bT+\u0001l$\u0006F8~4w\u0014LF=o+\u000e\u0015'<+f\u0005*";
      l[146] = "-$/\u0018s%o!t\u0007\u000f\"8jbd3~ex!\u00052:(s\u001e";
      l[147] = "h,\\X|Ai:\u0015$ǖ+6jFHxTn9TB\u0006";
      l[148] = "\u0007fjBpuFmc\u0000q\u001bʚV?\u000b*+\u0000'<E}eYV";
      l[149] = "\f}%C3t\th3\u0001pMH\u007f&Q= o`6Q=,RaJ\u0001'}E?&W\u007f!\twJU/,\nlwY81D\u0007";
      l[150] = "s\u0017\u007fFj\nqB&\u0016QżNJ|\u001e+\u001c!\u0012 H#\u0018";
      l[151] = "KE\n\u0003&\u001aX\u0005N\u000e\\BY\u0006\u0014\u00050p\bAH]d']\n\u0012\bcMNA\u0004X\\UX\b\u0017\u000f,W\bGHb";
      l[152] = "\f?\"^~\r\u000b>\u007fY\u001eI\b=~\u0018b^\u001f\tr\u001fbR\u0003=dc'ZU?\u007f\u001f\"Y^?xcs]\u0004mt^\u007fJ\u0019#\u001f";
      l[153] = "$\u0001K\u0012#BqCO\f5'r\u0013Q89[t\u0002L\u00058bt\u0018D\r3]\u001dGW\r%U$BB\u001bg\u0016\u001d";
      l[154] = "\u00133\nr\u0010(\u0016n\u0001b!5G/[yM\u0007\u0015b\u0007!!i\u00159W`^1F+]\u001e";
      l[155] = "*\u0015ZY.Lh\u0010\u0001FRM;P-H\"QR\u0011TF?WiN\u0014Nb-";
      l[156] = "\fS\u0004xgpWI\u0010zl\u0015TD\u0016<`iRB{>7$ID\u001a|2\u007fV8";
      l[157] = "\u000f\n;c3*FH87](\u000bIQeg`\u0014\n0d#-\u001f5hf7<\bJ05%6v\fn31.\tT=!;P";
      l[158] = "\u0018\u000eXA,n\u001a[\u0001\u0011\u0017Ԣ%\u0004D\u0011qv\u0015\n^@z\u001cJ\u0003GGr{F\fBS\u0017";
      l[159] = "ilN\u001b8\u001cysHD^\u0005}rJ*7\u0013r}\u0018@$Xd-'";
      l[160] = "X2l(.H\u0000n: *'\u001b:/?6'\f95m!\u001a\u0000.(#J";
      l[161] = "\\Uj@0k\u0015Tb\u0013p\u0015\u001b\u0007kWlR\u000bn6\u0016b/[R6U{q\nn6\u0011d\u007fT\u0010\u007f\u0010l,\u0014n";
      l[162] = "j+\u001c\u0003gBn$\u0012\u0007\f^u%\b\u0002[\n.wRU\f\n++\u0001\u00147Uk#\\";
      l[163] = "0BW\u007f\u007f82\u0017\u000e/Dű\rC\u000ev9;tDVc6";
      l[164] = "\u0014RC$tLP\u0011\u001d!e\"U\u0015\u0000A<\u001dG\u0004\u0002>dNU\u000e|}?\u0012OW\u001d|{_Dh@{5@\u0012\tA?xK-";
      l[165] = "6D\u001e+sa\u007f\u0006\u001d\u007f\u001dt\"\u00073kQv!\u0012\tua\u001bsADs\"zr\u0005\tx\u001d\"p\u0011\u0018obz#\u0003\u0012\u0011$$%\u0017\nn|w7\u001dt";
      l[166] = "DPl\u0010\nPW\u0012.\u00104UH\u00001\u000bsZ.PfKV\u000bOQ\"\u0006]4\u0017S6\u0017JKO\u0000$\u001d4";
      l[167] = "[E9*x{\u0018\u0015v\u007fH~\t\u0005_r/}%\u0005iwH<[\u0013hl7d\b\u0001b\u0012%k\u0005Fo/)|\u0018\b\u0004";
      l[168] = ";\u0013W\u0005\u0005Z>N\\\u00154Go\u000f\u0006\u000eXu=BXQ4\u0018=\u0010\u000b\u0013\u000fG}\u0018Vi";
      l[169] = "iM5P(\u0018z\u0006#\u0000\u0017\u001fy@:^lr<\u0007cX(\u0013=C.S\u0017H?^>@,\u0017\u007fVc:";
      l[170] = "\u001b\n1\f\u0003%\u0019_h\\8Ĺ&W:]\u00044\u0016\u0013/R\b5";
      l[171] = ";W*\u0000`w{\ft\u0005]\u007fj\\wT\n+1\u000e\"\u0000](4[\u007fF\"pgIu";
      l[172] = "AO\u0004czE\t\u000fP<,$\u001dY\u00148zH/\u000bSd#$\u0015Z\tgv\u0019\u0019M\u0014)\u001d";
      l[173] = "j\u0001Ql\bWhT\b<3ČW\\\r3VT9\u0018NmSE";
      l[174] = "\"WUv\u0017Y \u0002\f&,ѿ\u001fV\f\u007fQZfQTj^";
      l[175] = "1cF{|\u0018j#Ct\u0005ŀSwMooV9d\u0006y?i:n[c:\u0003)%M3\u0005";
      l[176] = "p \u0002,)\fru[|\u0012κM=[&(\u00107t\u0019%|~ *\u0005syC,=\u0018=\u0012";
      l[177] = "8X9\u0006unn^s\u0001sTdI}\u001bt8V\u001b:D-T8\u001bk\u0017m+`Hy\u001d\u0013";
      l[178] = ";\u0012/\u001bz\u0005+\r)D\u001c=\u001b5\u0011mR-\u001c \u0000eQz;\u0012/\u001bz\u0005+\r)D";
      l[179] = "h\u0016j(_ckP*/L\t/Bw?ON?+*}He/Tr.ZoQ\u0012.;Ht;\u0011h{OgQ";
      l[180] = "\u001fTNTC{\u0005\u001d\u0015^}p\u0017Yt\f\u0019b\u0017%\u0016_M}ED\u0017\u001b\u0000vz";
      l[181] = "7.zc?!c!k~ OKPHWBv1xla,\">iq~";
      l[182] = "Wf7\r@ U3n]{ąj;n\u0007\u0017,\u0015c=\u0015\u001d";
      l[183] = "wcg\u000f-#!o \n\u0016z&}?PzH{;c\b\u0016&+03\u0006n#v;#7";
      l[184] = ":OVW.X8\u001a\u000f\u0007\u0015ȳ\u0007N\u000f^h[~IWKg";
      l[185] = "\u000eQG\u0015GuHT\u0019GV\u0018RS\\NCt`\u0003\u001e\u0014\u0014\u0018\u000e\u0001JBZgVRXH$";
      l[186] = "(\u0010ca\u000b\\*\u0005337\u00035\u0014teK\u00053yv2\u0006\u001e5\u001847]\u0001I";
      l[187] = "\u0017\u001a?,\u0005\u001e\u000e\b#,w\u0000\n\t-1\u001b2[KqmNe\u0019\u0016=;\u001c\u0017\u001d\u00193?w";
      l[188] = "\u001c[\u001d\u00150mJ\u0001\\\u0002%\u0003N_\r\u0014(XA\\\u0010\u007fr<OW\u0012\u0000*o]]lEt`HAW\u001a4h\u0015;\u0001\u0011*<N\u0006\r\u00067r%";
      l[189] = "K'y\u001a\u000fpI2)H3'F\"]\u0013WN\u0013/s\u001aL#\u0014,}\u0013LN\u0010qw\u001aIuO1\u007fG3";
      l[190] = "!JjZ#@zS\"VXLqV;\r4~#\u0014dUX\u0010|\u001b7[ \u0015!\u0010'j";
      l[191] = "\\\u001e)l.V^Kp<\u0015ÇaF-4-\u001f]\u0010!s($Z\u001312iA\u0018\u0007>s\u0015\u001d^\u0010#rjE\r\u0002)\f,\u001b\u000b\u00161stH\u0019\u001cO6*G\f\u0000tijOQz";
      l[192] = "t\b*3|Zv]scGbI\u0001\"2xCt\r5/6(";
      l[193] = "l\u001fwk?I:\u00130n\u0004\u0010=\u0001/4h\"iLul>ui\u001d~?5\rl@u/\u0004";
      l[194] = "\u001crDI9=\u001e'\u001d\u0019\u0002&!(XJh*FsGM9O\u001flACg(DsF\u0012\u0002";
      l[195] = "UqeI`v\u0000bgK7\u000f\t~!Ikc;.g\u0016<0l*?M=v\tx7Jf2l~3H3dQr$U}\u000f";
      l[196] = "\u001a\u0007\u001fW\u001c5\u0018RF\u0007'Ѭ'ZBXJ>H\\\u0003\\H5";
      l[197] = "FDolz_D\u00116<Aќ{Mgm~FFApp0-";
      l[198] = ">\u0001\rAY\u0016x_PB\r\u007fi\u0003\u0004K\\(>]Q\u0012\t\u007f>\u0006\u0000HS\u00188\u000e\u0011\u001f]";
      l[199] = "d\u0012o\u0003I}'B Vyl6R\tP\u0003d?J\u0015U\u0017\u0003b\u00118W\u0007|:B*]y";
      l[200] = "\u0018ySrw\t\u001a,\n\"Lɏ%x\n{1\n\\\u007fRn>";
      l[201] = "\u0013Pw\u000eO,\u0004Q!\u0001.р\u007f\u0005$\u001bB6\u0000]w\tH";
      l[202] = "0J\u0010\u0016=\u0002u]\u001d\u00188gf@\u0000>>\u001bhQ\u001d\u001e#g0U@\u0011b\u001flFC\u00124ghD\u0011\u001edYjQALX";
      l[203] = "h9*u\u0010.o8wrpkl2{\u000e\u0017l`:v#\u0019l`3qH\u001e-h>p1\to`9\u0017!\u0000vkk}2K`;Tz&\u0011/jiv1\fa\u0001";
      l[204] = "K`T\u0010gdW'\u0014\u0010\u000b=FaNMg\u000f\u0012\"\u0012\u0011;XA!\u001eA5<Rc\\A\u000b";
      l[205] = "J\u0013H|-Y\u0016\u0014\u0006 m5\u001a\u0010r%.IsRO4<K\u0018\u0016[6:Ps\n_)8\tM\bJyj5";
      l[206] = ":.&91ffh)y>\u0018bqibluJ{{_b~ozmle|nHvi`u\u007f\u0017.<s&\u007ffri1$l\u0017.<s&\u007ffri1$l\u0017";
      l[207] = "\".\"\u0017[d';4U\u0018]z/\t\u000bN>z2\"%U]\"2}\u001c\u00111tj!PY]!k.\u0001Sf~+&\\)";
      l[208] = "+j\t@eV2x\u0015@\u0017H6y\u001b]{zg;G\u0001(-b:\u0011ViR:i\u0003\\\u0017\u0014do\u0017DhL7}\u001d:gB)\u007f\tA~P5\u007f{";
      l[209] = " \u0010g_8\u0015dS9Z){xQ\u0015_1\u0007h*b\u0005*\u0016c\u0011=E\"K\u0019";
      l[210] = "pwn\u001eM;`hhA+\tHT[~|\u001bMM[bo\u0005VP\u0007RP-<jxBO+c";
      l[211] = "\u0012\u000er!^\u0015\u0001L0!`\u001e\u0015NBs_\u001b\u0014L=+\f\t\u001e2~pP\u0013GS\u007f4\u001d\u0018x";
      l[212] = "\u0014|xa\u000fK\u0013$mn~I\u001c?Q}\u0012^\u001c%\u0011&AQ\u001c9*y\u0001YACt#\u0017O\u0000:s{\u0002@q";
      l[213] = "*UNNG\u0000cTF\u001d\u0007~}\nLM\n z\nVIvG/\r\u0011\u001aJGl\u0014OKv";
      l[214] = "r.`mF\u0017$\"'h}N#082\u0011|~veh}\u0011q/5/FN1'hU";
      l[215] = "$\u0019^{$qdB\u0000~\u0019ry\u0003\u0007$u@-@Z|&\u0017%G\u0002~`pk\u0004\u0001x\u0019";
      l[216] = "\u0015rzC \u0013\u0017'#\u0013\u001bƊ(+xE{ZZ)-\u001c+";
      l[217] = "-\u001f;!2zzS<.#\u0019{\u000e:Pc#$\u0001y1bgi\nFle)v\\'m!d}c";
      l[218] = "SF^b[8V\u001bUrj%\u0007Z\u000fi\u0006\u0017Q\u001fR1U@SF^b[8V\u001bUrjy\n\u0017\u0003?\u0012|W\u001c\u0013\u000eP\u007f\tK\u00155\u000f?\u0001\u0016o";
      l[219] = "y\u0018\u000fb\u0013\u0013&\u001b\u0016,\u0001s.\u0006\u00038\u0012$yXT`~J;\u000bU;\u001f\u0002{_\nm";
      l[220] = "\b(\u0010?=\u0016\u0011)\u0012)\u0000O\u0012?Q$|I\u0014RL-~Q\u001flF)eQn";
      l[221] = "\u000f\tYv\u001dJ\u001cK\u001bv#U\u0004G\u0004\u001d\u001a\u0011\u000fY\u0017bBB\u001dSi";
      l[222] = "bj\u00013\u000fnru\u0007li\\ZI4S>MEX$O>TVIh\u007f\u0012x.w\u0017o\r~q";
      l[223] = "\u001atXxU\u000f\u00192\u0018\u007fFeB/]LA\u0001^$!+\u0017\u000fO7^sD\u001dEI";
      l[224] = "{z\fmlHyo\\?P\u0017a^\u0004x,\u0007\u001a)^c=\f!v\u001ek`v";
      l[225] = ":\u0014dSB-k\u001cf\u0015|ӞQ\u0001vB\u0003p5\u0016w\u0014\f\u0011<\u0003{\u0011\u0017,0\u0014f_|";
      l[226] = "6_jD\u0011t~[f\u001f\u0007O`\nse\u0010&`\nOI\u0014 o\u001b\u000f\u001dJ%c\u0019pE\u00197ig";
      l[227] = "hP$*Q`d_!>4\u007fzE]p\u000e7e\u0006<qJzn9ds^kyF< La\u0007\u0000b&XyxX14R\u0007";
      l[228] = "O['%,E\u0010T`r$<\u0013Z ):P!\u000bdsf\u0004v\u000e7#m\fNLl.lMv";
      l[229] = "\u001b\u0004DfhwD\u0007](z\u0017L\u001aH<i@\u001bD\u0018e\u0005f^\u0010^a:zN\u0018O";
      l[230] = "xg*Y\\2o%\"^;\nP\u0014\u00043Uv\u007f0$JB4w7";
      l[231] = "j_ym\u001acv\u00189mv:g^c0\u001a\b5\u001c>ovf5Ho)\t>fZeW\u001b1k\u001dhj\u0017&vS\u0003";
      l[232] = "(w,p}#l4rulM~ o\u00155r{!mjm!i+\u0013)6}srr(r0xM";
      l[233] = "p]8\u007fYyr\ba/bЀMR'a\u001f5q\u0003/cY";
      l[234] = "<=\u0002]u{ zB]\u0019)=-\u001c\u000bNxc~Ag\".\"~\u0004\u0002`:-?";
      l[235] = "\u0006\fQbk \u0003QZrZ=R\u0010\u0000i6\u000f\u0000]X?Z7O\u0000\u001f\u007f;a@R\u0001\u000e";
      l[236] = "Dcp\u0013\u0019>F6)C\"ǀyyu\u0003O'\u000b}z\rK";
      l[237] = "V\u0014\u001b=FUW\u0002RAӱ?\bR\u0001-B@P\u0001\u0013'<";
      l[238] = "if-`O#m&l'S@7,xxQ)4V-&],.)uuO&P";
      l[239] = "\u0005p\u001eYz\u0013X\u007fZEcpWc^Yp\u0016@BEFp5]z@Bfp\u0005pZ\u001e#\t\u0000yZI'p";
      l[240] = "\n+o&\u0019K\u000ek.a\u0005(l[\u0017\u0003,lr@\n_X\u0018\nb.<\\XK%2";
      l[241] = "v\u0016\u0015\u0013fxy\u0016\u000e\u0019\u000fɃ\u0014I\u001a\u000fb!*K\u000f_0\u001d";
      l[242] = "k]iV\u007f\u001f-U{\u0007.$Ǽ-+[!TjA}\u0003}\u0018\"-+\u0001r\u001el\u0011+Bk@=-";
      l[243] = "Z!O\u0010\u00107\u0012a\u001bOFV\r;NO\u001b\u0001Xk\u001f\u0017wo\u0001bCG\u000e:\u0012`A\u0010";
      l[244] = "iC#\u0000-U{Sq^\u0010ZuRGVjXuH\u001cLl^c\u0017#P|Vr.";
      l[245] = "i+<\u001b:_-hb\u001e+1;ve\u0002\"P6j@\u0013:1i.i\u00125N1}{\u0018K\u000born\u0004pT/z3~";
      l[246] = "QKx%k)\u0012\u001b7p[8\u0003\u000b\u001e}<//\u000b(x[nQ\u001d)c$6\u0002\u000f#\u001d";
      l[247] = "\u001eY\b\">r^\u0002V'\u0003zORUvT.\u0014\u0000\u0001+\u0003-\u0011U]d|uBGW";
      l[248] = "|\u00033cyHt\u0000nh\u0016\r\u0018P|g|\u001erC7q,!qIjk)Kb\u0002|;\u0016";
      l[249] = "\b#2UfH\u0010:\"\u0014\u0001S\t24R\u0001B\u000358\u0011kQH#h.lE\u0012l9\u0013`R\u000f\"R";
      l[250] = "(\u0019zum#8\u0006|*\u000b\u001a\u00125K\u001eL\u0012\u00189H\u0005L\u001aU\u001fh-::*\u000fw+e";
      l[251] = "\u0014\u0011)nU$\u0017\u001flxRYH\u000b\u0012=R8\u0013\rrbQ!]\u001f";
      l[252] = "ZUxYdM\u001c]eE\rXJA\u001fAsLL_\"Pb^\u0017-cEjUOQ%MwI&";
      l[253] = "\u001c]\u0011\u001a$@\u000f\u001fS\u001a\u001aE\n\f[\u0018fC\faYO+X\n\u0000\u001bJpGv";
      l[254] = "&/`\u0013\u000fDuy$Se\\ h;D\tnw,a\u0019U9t+1O\u001bF,x#Ee";
      l[255] = "+\u000b\fA\bb(E[\u000fQ\u0013hWR\u0010Mo\u007f@v\u0016P}sU=H_j,]FK\tu#\u0004=H\\k)DV\u001bUl\u007fU=\u001cXr-Q\u0000\u0010Ooc:";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = D(412550772436594L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(412550772436594L, 0L);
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
                     l[var4] = var19;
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
               var23 = D(412550772436594L, 0L);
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
         if (var8 != 213 && var8 != 'u' && var8 != 233 && var8 != 'L') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C1821F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
