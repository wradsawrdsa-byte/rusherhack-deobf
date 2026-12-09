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
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class C_94A121 extends ListHudElement {
   private final ColorSetting ձ;
   private final ColorSetting փ;
   private final EnumSetting<Enum_A41BDB> Ǿ;
   private final BooleanSetting Ռ;
   private static final long e = C_D10D50.a(5164258893301375516L, 310863713321252728L, MethodHandles.lookup().lookupClass()).a(171262979870978L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[78];
   private static final String[] u = new String[78];

   @Override
   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_94A121.e J
      // 003: ldc2_w 96052785452688
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: aload 5
      // 00d: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement.tick ()V
      // 010: ldc2_w 66968019500405842
      // 013: lload 1
      // 014: pop2
      // 015: pop2
      // 016: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 019: new java/util/ArrayList
      // 01c: dup
      // 01d: invokespecial java/util/ArrayList.<init> ()V
      // 020: astore 4
      // 022: istore 3
      // 023: ldc2_w 69033626658000938
      // 026: lload 1
      // 027: pop2
      // 028: pop2
      // 029: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 02c: ldc2_w 65907949652796958
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 035: ldc2_w 67086325737513050
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 03e: ldc2_w 69482948531082087
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectMap.entrySet ()Lit/unimi/dsi/fastutil/objects/ObjectSet; 1
      // 049: ldc2_w 67219737931967962
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: invokeinterface it/unimi/dsi/fastutil/objects/ObjectSet.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 054: astore 0
      // 055: aload 0
      // 056: ldc2_w 66393991624127112
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 061: ifeq 0f8
      // 064: aload 0
      // 065: ldc2_w 66761151318885380
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 070: checkcast java/util/Map$Entry
      // 073: dup
      // 074: astore 6
      // 076: ldc2_w 66651920109550018
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 081: checkcast org/rusherhack/core/bind/IBindable
      // 084: dup
      // 085: astore 7
      // 087: instanceof org/rusherhack/client/api/feature/module/ToggleableModule
      // 08a: iload 3
      // 08b: ifeq 11b
      // 08e: ifeq 055
      // 091: goto 0a1
      // 094: ldc2_w 67515308779815256
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/MatchException
      // 09d: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a0: athrow
      // 0a1: aload 7
      // 0a3: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 0a6: astore 8
      // 0a8: aload 5
      // 0aa: aload 8
      // 0ac: ldc2_w 69776145219958773
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 0b5: invokevirtual org/rusherhack/client/impl/C_94A121.ϙ (Lorg/rusherhack/client/api/feature/module/ToggleableModule;)Z
      // 0b8: iload 3
      // 0b9: ifeq 061
      // 0bc: iload 3
      // 0bd: ifeq 0f3
      // 0c0: ifne 0e4
      // 0c3: goto 0d3
      // 0c6: ldc2_w 67515308779815256
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/MatchException
      // 0cf: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: goto 056
      // 0d7: ldc2_w 67515308779815256
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast java/lang/MatchException
      // 0e0: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e3: athrow
      // 0e4: aload 4
      // 0e6: aload 8
      // 0e8: ldc2_w 65459179234031330
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f3: pop
      // 0f4: aload 0
      // 0f5: goto 056
      // 0f8: aload 5
      // 0fa: ldc2_w 68812343129522354
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getMembers ()Ljava/util/List;
      // 103: ldc2_w 66610993239462524
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 10e: astore 0
      // 10f: aload 0
      // 110: ldc2_w 66393991624127112
      // 113: lload 1
      // 114: pop2
      // 115: pop2
      // 116: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 11b: ifeq 182
      // 11e: aload 0
      // 11f: ldc2_w 66761151318885380
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 12a: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 12d: dup
      // 12e: astore 6
      // 130: iload 3
      // 131: ifeq 160
      // 134: instanceof org/rusherhack/client/impl/C_85DAD7
      // 137: iload 3
      // 138: ifeq 19c
      // 13b: goto 14b
      // 13e: ldc2_w 67515308779815256
      // 141: lload 1
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/MatchException
      // 147: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14a: athrow
      // 14b: ifeq 10f
      // 14e: goto 15e
      // 151: ldc2_w 67515308779815256
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: checkcast java/lang/MatchException
      // 15a: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15d: athrow
      // 15e: aload 6
      // 160: checkcast org/rusherhack/client/impl/C_85DAD7
      // 163: astore 7
      // 165: aload 4
      // 167: aload 7
      // 169: ldc2_w 66999152559669659
      // 16c: lload 1
      // 16d: pop2
      // 16e: pop2
      // 16f: getfield org/rusherhack/client/impl/C_85DAD7.μ Lorg/rusherhack/client/api/feature/module/ToggleableModule;
      // 172: ldc2_w 68965678885305493
      // 175: lload 1
      // 176: pop2
      // 177: pop2
      // 178: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 17d: pop
      // 17e: iload 3
      // 17f: ifne 10f
      // 182: aload 4
      // 184: ldc2_w 66610993239462524
      // 187: lload 1
      // 188: pop2
      // 189: pop2
      // 18a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 18f: dup
      // 190: astore 0
      // 191: ldc2_w 66393991624127112
      // 194: lload 1
      // 195: pop2
      // 196: pop2
      // 197: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 19c: ifeq 1d2
      // 19f: aload 0
      // 1a0: ldc2_w 66761151318885380
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1ab: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 1ae: astore 6
      // 1b0: aload 0
      // 1b1: new org/rusherhack/client/impl/C_85DAD7
      // 1b4: aload 5
      // 1b6: dup
      // 1b7: pop2
      // 1b8: dup
      // 1b9: aload 5
      // 1bb: dup_x2
      // 1bc: aload 5
      // 1be: aload 6
      // 1c0: invokespecial org/rusherhack/client/impl/C_85DAD7.<init> (Lorg/rusherhack/client/impl/C_94A121;Lorg/rusherhack/client/api/feature/hud/ListHudElement;Lorg/rusherhack/client/api/feature/module/ToggleableModule;)V
      // 1c3: ldc2_w 65755299094652551
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 1cc: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.add (Lorg/rusherhack/client/api/feature/hud/ListHudElement$ListItem;)V
      // 1cf: goto 191
      // 1d2: return
   }

   public C_94A121() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_94A121.e J
      // 003: ldc2_w 9141030396588
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5417350950390816658
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 011: bipush 4
      // 012: aload 0
      // 013: dup
      // 014: dup_x2
      // 015: sipush 4267
      // 018: ldc2_w 762210662507825083
      // 01b: lload 1
      // 01c: lxor
      // 01d: pop2
      // 01e: pop
      // 01f: ldc "Lists all of the registered keybinds"
      // 021: aload 0
      // 022: dup
      // 023: dup2
      // 024: sipush 2402
      // 027: ldc2_w 5747947294153924209
      // 02a: lload 1
      // 02b: lxor
      // 02c: pop2
      // 02d: pop
      // 02e: ldc "BindList"
      // 030: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement.<init> (Ljava/lang/String;)V
      // 033: new org/rusherhack/client/api/setting/ColorSetting
      // 036: aload 0
      // 037: dup_x2
      // 038: dup
      // 039: pop2
      // 03a: dup
      // 03b: sipush 17487
      // 03e: ldc2_w 4193954146612876126
      // 041: lload 1
      // 042: lxor
      // 043: pop2
      // 044: pop
      // 045: ldc "Enabled"
      // 047: ldc2_w -5417821492099720842
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/lang/String
      // 050: ldc2_w -5416108186588750081
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: getstatic java/awt/Color.GREEN Ljava/awt/Color;
      // 059: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 05c: putfield org/rusherhack/client/impl/C_94A121.ձ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 05f: new org/rusherhack/client/api/setting/ColorSetting
      // 062: aload 0
      // 063: dup
      // 064: pop2
      // 065: dup
      // 066: sipush 1535
      // 069: ldc2_w 9220621512567935722
      // 06c: lload 1
      // 06d: lxor
      // 06e: pop2
      // 06f: pop
      // 070: ldc "Disabled"
      // 072: ldc2_w -5420008395083798984
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/String
      // 07b: ldc2_w -5415980560561810074
      // 07e: lload 1
      // 07f: pop2
      // 080: pop2
      // 081: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 084: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 087: putfield org/rusherhack/client/impl/C_94A121.փ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 08a: new org/rusherhack/core/setting/BooleanSetting
      // 08d: aload 0
      // 08e: dup
      // 08f: pop2
      // 090: dup
      // 091: sipush 7403
      // 094: ldc2_w 1461996258654768121
      // 097: lload 1
      // 098: lxor
      // 099: pop2
      // 09a: pop
      // 09b: ldc "ShowHidden"
      // 09d: ldc2_w -5417821492099720842
      // 0a0: lload 1
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast java/lang/String
      // 0a6: bipush 4
      // 0a7: bipush 5
      // 0a8: ixor
      // 0a9: dup
      // 0aa: dup
      // 0ab: pop2
      // 0ac: ldc2_w -5419141765734813205
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0b8: putfield org/rusherhack/client/impl/C_94A121.Ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0bb: new org/rusherhack/core/setting/EnumSetting
      // 0be: aload 0
      // 0bf: dup
      // 0c0: pop2
      // 0c1: dup
      // 0c2: sipush 30424
      // 0c5: ldc2_w 6267452224493134284
      // 0c8: lload 1
      // 0c9: lxor
      // 0ca: pop2
      // 0cb: pop
      // 0cc: ldc "Filter"
      // 0ce: ldc2_w -5420008395083798984
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/String
      // 0d7: ldc2_w -5417268269841509187
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getstatic org/rusherhack/client/impl/Enum_A41BDB.NONE Lorg/rusherhack/client/impl/Enum_A41BDB;
      // 0e0: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 0e3: putfield org/rusherhack/client/impl/C_94A121.Ǿ Lorg/rusherhack/core/setting/EnumSetting;
      // 0e6: ldc2_w -5417821492099720842
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast java/lang/String
      // 0ef: invokestatic org/rusherhack/core/bind/BindManagerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0f2: ldc2_w -5419231835823307147
      // 0f5: lload 1
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/String
      // 0fb: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setDescription (Ljava/lang/String;)V
      // 0fe: ldc2_w -5416563522260760671
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: getfield org/rusherhack/client/api/feature/hud/ListHudElement.color Lorg/rusherhack/client/api/setting/ColorSetting;
      // 107: bipush 2
      // 108: bipush 3
      // 109: ixor
      // 10a: dup
      // 10b: dup
      // 10c: pop2
      // 10d: ldc2_w -5416766967824586552
      // 110: lload 1
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setHidden (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 116: aload 0
      // 117: ldc2_w -5415644780431476258
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: getfield org/rusherhack/client/api/feature/hud/ListHudElement.colorMode Lorg/rusherhack/core/setting/EnumSetting;
      // 120: bipush 5
      // 121: bipush 2
      // 122: ishr
      // 123: dup
      // 124: dup
      // 125: pop2
      // 126: ldc2_w -5415916672311278798
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual org/rusherhack/core/setting/EnumSetting.setHidden (Z)Lorg/rusherhack/core/setting/EnumSetting;
      // 12f: pop2
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: anewarray 287
      // 136: bipush 1
      // 137: dup
      // 138: pop2
      // 139: dup
      // 13a: bipush 3
      // 13b: bipush 3
      // 13c: ixor
      // 13d: bipush 1
      // 13e: dup
      // 13f: pop2
      // 140: aload 0
      // 141: ldc2_w -5416597595322060583
      // 144: lload 1
      // 145: pop2
      // 146: pop2
      // 147: getfield org/rusherhack/client/impl/C_94A121.ձ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 14a: aastore
      // 14b: dup
      // 14c: bipush 4
      // 14d: bipush 5
      // 14e: ixor
      // 14f: dup
      // 150: dup
      // 151: pop2
      // 152: aload 0
      // 153: ldc2_w -5416284711357676134
      // 156: lload 1
      // 157: pop2
      // 158: pop2
      // 159: getfield org/rusherhack/client/impl/C_94A121.փ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 15c: aastore
      // 15d: dup
      // 15e: bipush 2
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: aload 0
      // 163: ldc2_w -5416660028746823846
      // 166: lload 1
      // 167: pop2
      // 168: pop2
      // 169: getfield org/rusherhack/client/impl/C_94A121.Ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 16c: aastore
      // 16d: dup
      // 16e: bipush 3
      // 16f: bipush 1
      // 170: dup
      // 171: pop2
      // 172: aload 0
      // 173: ldc2_w -5419390444235992865
      // 176: lload 1
      // 177: pop2
      // 178: pop2
      // 179: getfield org/rusherhack/client/impl/C_94A121.Ǿ Lorg/rusherhack/core/setting/EnumSetting;
      // 17c: aastore
      // 17d: ldc2_w -5415823080286884648
      // 180: lload 1
      // 181: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_94A121.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: istore 3
      // 187: iload 3
      // 188: ifne 1c2
      // 18b: ldc2_w -5416419196363702433
      // 18e: lload 1
      // 18f: pop2
      // 190: pop2
      // 191: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 194: ifeq 1b8
      // 197: goto 1a7
      // 19a: ldc2_w -5416840943543356060
      // 19d: lload 1
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast java/lang/MatchException
      // 1a3: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a6: athrow
      // 1a7: bipush 0
      // 1a8: goto 1b9
      // 1ab: ldc2_w -5416840943543356060
      // 1ae: lload 1
      // 1af: pop2
      // 1b0: pop2
      // 1b1: checkcast java/lang/MatchException
      // 1b4: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b7: athrow
      // 1b8: bipush 1
      // 1b9: ldc2_w -5415770480383867273
      // 1bc: lload 1
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 1c2: return
   }

   private boolean ϙ(ToggleableModule param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_94A121.e J
      // 003: ldc2_w 42114565644428
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5264384944092562772
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -5266435026220559608
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/feature/module/Module.getCategory ()Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 021: ldc2_w -5263097021152305109
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 02a: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 02d: iload 4
      // 02f: ifne 078
      // 032: ifeq 059
      // 035: goto 045
      // 038: ldc2_w -5263672493764675772
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast java/lang/MatchException
      // 041: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 044: athrow
      // 045: bipush 3
      // 046: bipush 2
      // 047: ishr
      // 048: bipush 1
      // 049: dup
      // 04a: pop2
      // 04b: ireturn
      // 04c: ldc2_w -5263672493764675772
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/MatchException
      // 055: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 058: athrow
      // 059: aload 0
      // 05a: iload 4
      // 05c: ifne 0fd
      // 05f: ldc2_w -5265900897522051667
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual org/rusherhack/client/api/feature/module/Module.isDrawn ()Z
      // 068: goto 078
      // 06b: ldc2_w -5263672493764675772
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: checkcast java/lang/MatchException
      // 074: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 077: athrow
      // 078: ifne 0d6
      // 07b: aload 1
      // 07c: ldc2_w -5263574939992455814
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: getfield org/rusherhack/client/impl/C_94A121.Ռ Lorg/rusherhack/core/setting/BooleanSetting;
      // 085: ldc2_w -5263927033011026757
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08e: checkcast java/lang/Boolean
      // 091: iload 4
      // 093: ifne 0fd
      // 096: goto 0a6
      // 099: ldc2_w -5263672493764675772
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast java/lang/MatchException
      // 0a2: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a5: athrow
      // 0a6: ldc2_w -5264636167952573404
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0af: ifne 0d6
      // 0b2: goto 0c2
      // 0b5: ldc2_w -5263672493764675772
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/MatchException
      // 0be: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c1: athrow
      // 0c2: bipush 3
      // 0c3: bipush 3
      // 0c4: ixor
      // 0c5: bipush 1
      // 0c6: dup
      // 0c7: pop2
      // 0c8: ireturn
      // 0c9: ldc2_w -5263672493764675772
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/MatchException
      // 0d2: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d5: athrow
      // 0d6: ldc2_w -5266624798685895114
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0df: ldc2_w -5262922358292983806
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 0e8: ldc2_w -5264101335140182458
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 0f1: aload 0
      // 0f2: ldc2_w -5266339974259717880
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0fd: checkcast org/rusherhack/core/bind/key/IKey
      // 100: dup
      // 101: astore 5
      // 103: iload 4
      // 105: ifne 11d
      // 108: ifnull 138
      // 10b: goto 11b
      // 10e: ldc2_w -5263672493764675772
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: checkcast java/lang/MatchException
      // 117: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11a: athrow
      // 11b: aload 5
      // 11d: instanceof org/rusherhack/core/bind/key/NullKey
      // 120: iload 4
      // 122: ifne 169
      // 125: ifeq 14a
      // 128: goto 138
      // 12b: ldc2_w -5263672493764675772
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/MatchException
      // 134: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: bipush 0
      // 139: bipush 1
      // 13a: dup
      // 13b: pop2
      // 13c: ireturn
      // 13d: ldc2_w -5263672493764675772
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: checkcast java/lang/MatchException
      // 146: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 149: athrow
      // 14a: aload 1
      // 14b: ldc2_w -5266296726883544321
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: getfield org/rusherhack/client/impl/C_94A121.Ǿ Lorg/rusherhack/core/setting/EnumSetting;
      // 154: ldc2_w -5263927033011026757
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15d: checkcast org/rusherhack/client/impl/Enum_A41BDB
      // 160: ldc2_w -5266486396091980575
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: invokevirtual java/lang/Enum.ordinal ()I
      // 169: tableswitch 27 0 2 123 50 64
      // 184: new java/lang/MatchException
      // 187: dup
      // 188: aconst_null
      // 189: dup
      // 18a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 18d: athrow
      // 18e: ldc2_w -5263672493764675772
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: checkcast java/lang/MatchException
      // 197: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 19a: athrow
      // 19b: aload 0
      // 19c: ldc2_w -5266115428956748110
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 1a5: ireturn
      // 1a6: goto 1e5
      // 1a9: aload 0
      // 1aa: ldc2_w -5266115428956748110
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 1b3: iload 4
      // 1b5: ifne 1e3
      // 1b8: ifne 1df
      // 1bb: goto 1cb
      // 1be: ldc2_w -5263672493764675772
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast java/lang/MatchException
      // 1c7: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ca: athrow
      // 1cb: bipush 3
      // 1cc: bipush 1
      // 1cd: ishr
      // 1ce: dup
      // 1cf: dup
      // 1d0: pop2
      // 1d1: ireturn
      // 1d2: ldc2_w -5263672493764675772
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast java/lang/MatchException
      // 1db: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1de: athrow
      // 1df: bipush 0
      // 1e0: bipush 1
      // 1e1: dup
      // 1e2: pop2
      // 1e3: ireturn
      // 1e4: bipush 1
      // 1e5: bipush 0
      // 1e6: ifne 1a6
      // 1e9: dup
      // 1ea: dup
      // 1eb: pop2
      // 1ec: ireturn
      // 1ed: ldc2_w -5263672493764675772
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast java/lang/MatchException
      // 1f6: invokestatic org/rusherhack/client/impl/C_94A121.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f9: athrow
   }

   static {
      l();
      long var0 = e ^ 7422122812365L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "u\u0091Õ)ê¯Ûá\u0001à\u009aÖT\u0012¶P@Rª.\u008aÅÚ\u008cvI\u0016\u0014öïÔÀ\tC\u0019ìj\u0083W#\u0016ZÒìÓ©Î\fe\u0085D;¤×ýç\u0012\u008c\u00adÖo\u001b²wT\u0019%\u000fE\u0010¶Õm\u0006¶Ý:\fÞt\u0084\u0018=}ØJ[\u0093#%GÒub\f\u007fci7Å¾£?\u008e°¾ \u009f/«jýR¿qe\u0018ÔZ¤d\u0005@\u0011^þ\fÊ}\u008c\u001a\u0098¡\u001eª+S£(";
      int var8 = "u\u0091Õ)ê¯Ûá\u0001à\u009aÖT\u0012¶P@Rª.\u008aÅÚ\u008cvI\u0016\u0014öïÔÀ\tC\u0019ìj\u0083W#\u0016ZÒìÓ©Î\fe\u0085D;¤×ýç\u0012\u008c\u00adÖo\u001b²wT\u0019%\u000fE\u0010¶Õm\u0006¶Ý:\fÞt\u0084\u0018=}ØJ[\u0093#%GÒub\f\u007fci7Å¾£?\u008e°¾ \u009f/«jýR¿qe\u0018ÔZ¤d\u0005@\u0011^þ\fÊ}\u008c\u001a\u0098¡\u001eª+S£("
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "¹È$½C>OÊ\u0000$tVÀL\u0096}Ù%ô\"®¹\u0018m\u0010Áîð»W\u000e\u00ad5Í\u001c ñ\u0014\u008e±I";
                  var8 = "¹È$½C>OÊ\u0000$tVÀL\u0096}Ù%ô\"®¹\u0018m\u0010Áîð»W\u000e\u00ad5Í\u001c ñ\u0014\u008e±I".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25546;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_94A121", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_94A121" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 24;
               case 2 -> 7;
               case 3 -> 2;
               case 4 -> 15;
               case 5 -> 5;
               case 6 -> 43;
               case 7 -> 8;
               case 8 -> 30;
               case 9 -> 45;
               case 10 -> 12;
               case 11 -> 39;
               case 12 -> 31;
               case 13 -> 60;
               case 14 -> 49;
               case 15 -> 35;
               case 16 -> 62;
               case 17 -> 38;
               case 18 -> 42;
               case 19 -> 27;
               case 20 -> 22;
               case 21 -> 21;
               case 22 -> 18;
               case 23 -> 37;
               case 24 -> 56;
               case 25 -> 59;
               case 26 -> 41;
               case 27 -> 63;
               case 28 -> 10;
               case 29 -> 58;
               case 30 -> 34;
               case 31 -> 32;
               case 32 -> 11;
               case 33 -> 20;
               case 34 -> 3;
               case 35 -> 14;
               case 36 -> 0;
               case 37 -> 29;
               case 38 -> 23;
               case 39 -> 13;
               case 40 -> 33;
               case 41 -> 55;
               case 42 -> 54;
               case 43 -> 6;
               case 44 -> 1;
               case 45 -> 40;
               case 46 -> 51;
               case 47 -> 53;
               case 48 -> 50;
               case 49 -> 17;
               case 50 -> 19;
               case 51 -> 28;
               case 52 -> 48;
               case 53 -> 26;
               case 54 -> 61;
               case 55 -> 46;
               case 56 -> 57;
               case 57 -> 44;
               case 58 -> 25;
               case 59 -> 47;
               case 60 -> 52;
               case 61 -> 36;
               case 62 -> 9;
               default -> 16;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "M\u000f_n)PQ\u0015]23DA\u0016\u0016#7LG\u0013Ln:UKS^%:QW\u000f]n3PFSt)(Qj\b\\\u00057@O\u0018V4";
      q[1] = "Nbt@*5Rxv\u001c0!B{=\r4)D~g@90H>u\u000b94Tbv@05E>_\u0007+4iew+4%Lu}\u001a|\fHcg',%L";
      q[2] = void.class;
      u[2] = "java/lang/Void";
      q[3] = "\u007f\u001b\u001d\u0002\u007fcc\u0001\u001f^ews\u0002TOa\u007fu\u0007\u000e\u0002d{`\u0005TӜ";
      q[4] = "_-G\u000f\u0010DT\"V@sIA/Y+FKP<E\u0007QF";
      q[5] = "n\u0017FIq\u0017r\rD\u0015k\u0003b\u000e\u000f\u0004o\u000bd\u000bUIj\u000fq\t\u000fњ";
      q[6] = "J\nbb]1V\u0010`>G%F\u0013+/C-@\u0016qbN4LVc)N0P\n`bB+A\ri)\u0001\u0010J\u001fb J%G\u0014`\u0001@ P\u0014`";
      q[7] = "\u000f&\u001cA/L\u0011.\u0006\u000eMP\u00163";
      q[8] = "x\u0010\u0007zW[s\u001f\u001656Ux\u0014\u0012o";
      q[9] = boolean.class;
      u[9] = "java/lang/Boolean";
      q[10] = "\u0013Sr~\u007fL\u000fIp\"eX\u001fJ;3bK\u0019\u000fw9c]Rc|>it\u001dOt7hK>@f5";
      q[11] = "\u007fTj9Q>{Ij(L>8F%?K\"bI(bP5|E'8LyYB.)\\#$o&&Z4bm%<";
      q[12] = "2\u0013o/\"g6\u000eo>?gu\u0001 )8{/\u000e-t#l1\u0002\".? \u0014\u0005+?/z\b\u00025";
      q[13] = "\u0001=Fvvt\u0005 FgktF/\tplh\u001c \u0004-w\u007f\u0002,\u000bwk3'+\u0002f{i!=\rqyi\u0007;";
      q[14] = "%i\u000e\u0015Zg;a\u0014Z=f*z\u0019\u0000\u001b`";
      q[15] = "MD\u0001w\u001exQ^\u0003+\u0004lA]H:\u0000dGX\u0012w\u0005`RZHŗ";
      q[16] = "RqN\u0007`|LyTH\u0003hH4}\b:{A";
      q[17] = "M_`\u0006A:QEbZ[.AF)K_&GCs\u0006Ѭ";
      q[18] = "\\>1*\u0015e@$3v\u000fqP'xg\u000byV\"\"*\u000e}C xĄ";
      q[19] = ")H\u0018\bHm5R\u001aTRy%QQEVq#T\u000b\b[h/\u0014\u0019C[l3H\u001a\bWw\"O\u0013C\u0014U)^\nJ_['N\u001aAUj?";
      q[20] = "\u0007AEeuA\u001b[G9oU\u000bX\f(hF\r\u001dQ.s@\u0001]EeE[\u0007_G*ig\rGV\"iS";
      q[21] = "\u0016\u0015\u0001\u00059G\n\u000f\u0003Y#S\u001a\fHH$@\u001cI\u0015N?F\u0010\t\u0001\u0005\u0018W\r\u0013\u000fE,";
      q[22] = "\u000e\u000bmsvr\u0012\u0011o/lf\u0002\u0012$>hn\u0004\u0017~sew\bWl8es\u0014\u000bosih\u0005\ff8*J\u000e\u001d\u007f1a";
      q[23] = "1B\u0002\rWF:M\u0013B;E4O\u0011\r\u0017";
      q[24] = "\u00171RnO*\u000b+P2U>\u001b(\u001b#R-\u001dmF%I+\u0011-Rnx1\r.f%I+\u0011-R";
      q[25] = "{\u0019`Pq\tg\u0003b\fk\u001dw\u0000)\u001do\u0015q\u0005sPj\u0011d\u0007)Ι";
      q[26] = int.class;
      u[26] = "java/lang/Integer";
      q[27] = "\u00184.\nLb\u0004.,VVv\u0014-gGR~\u0012(=\n_g\u001eh:AJc\u001e(.\n}x\u001b);w[c\u0003/'C";
      q[28] = "lQqOJ\u0010pKs\u0013P\u0004`H8\u0002T\ffMbOY\u0015j\rp\u0004Y\u0011vQsOP\u0010g\r^\u0014\\ oF{\u0004V\u0011";
      q[29] = ">,{\u000b*\u00135#jDW\u000b&$c\r";
      q[30] = "\u0006C\f\u0010\u0004Z\u001aY\u000eL\u001eN\nZE]\u0019]\f\u001f\r[\u0017[\u001cC\u000e\u0010?i\fP\u001fK\u0004J*^\u0005X\u001fH\u001cC\n\\\u001aJ";
      q[31] = "UcNvC\u0013|ZRlAOfNBo\n^a]D*WXz[HjC\u0013]JUpMSi\u0014";
      q[32] = "W|\u001e<O_JiF\u001e\u000eRRo";
      q[33] = "ghDP\u000e;{rF\f\u0014/kq\r\u001d\u0013<m4F\b\u0019 |4P\u000b\u001e=khJ\u001c\u0019`[oA\r\u001f<axF\f>/{\u007f";
      q[34] = "E;)\u000fO9V*q]%{I=TSIlI'\u0014\fXcV*oJOz\u0019AuH\u0018=NxfY@o$";
      q[35] = "%*;\u000f\u0016\\`!mBzO\u001f{=\u0014FG{=fN\u0018&$zmB\u001bBb!7\u001cz";
      q[36] = "e\u0012@\\B\u000e$A\u0000RrψY\u0014HS\u001b\u00072TAU\u0015";
      q[37] = "{\n`iL\u0013.J6v.E)L\u001amHF\u001e]?mUV>AP3H\u001b&\u0000j<GF 0";
      q[38] = "4\f\u0018)l\u000b0YC`V]7O'p2O73G#+I3SFp$[Z";
      q[39] = "\u000bnLk,\u0010^t\u0003lHJG{\u0007z4LA\u0016L#qLFn\u0004,qU;";
      q[40] = "R8F2/TW`S2EIVtD\u0002{\u0015F\u007fQbzFIm8";
      q[41] = "lp\u001a&\tW=8I%uȤ\u0006tZ&\u0007_}2M?H4";
      q[42] = "je\u001dStE{m@V\u0005}MRj+eJ0lVUtBmi";
      q[43] = "}B\u0001S\u0001j,\nRP}ԟ\u0017FAS\u000fbl\u0000VJ@\t";
      q[44] = "JIQD!b\u0015LYDA1B\u0010EF(={\u001eEV,[\u001b\nBY* ]\u001d[\u0016A";
      q[45] = "\u0000P*\u0015*#U\u0010|\nH6?\t!\u0014s*G\u0001tAy\u001a\\Q~KxbT\u0004+AH";
      q[46] = "q|\u000eM\u0001\f0}M@x\u000f0{\r@\u0004\t6\u0016\u001e\u0015\u0006^&m\u001bM\u0013^L";
      q[47] = "rs\u000fe/M'\"SdJ\u0012ufs9;}& M/#\u001d'sB=J";
      q[48] = "\u001eIK2R\u0016\u001a\u001c\u0010{hǋpHWa\u001aD\u000b\u000e@xU/I\u0017\u001b`\u0014CK\u001cW>h";
      q[49] = "IL)\u0015\u001c=\u0012Nn\u001d}:@\u001d1\u000b\u0001-W)=\f\u0001!K\u001d+p\u0019\"\u0012K9\tL\"\u0017\u0017PI\u001cqO\u000e<K\u0017=\u0011r";
      q[50] = "}s\u0019\u00031D\"y\u001fye\u001e{uY<i\u0015r\u0012L\u000bcHg)@\u001e5\u0019";
      q[51] = "ETWB9\u0015@\fBBS\u000eE\u0013o\u001f#\u0012,VT\u0011!\u0005W\u0010C\bnn";
      q[52] = "/8\"Q_2uhvJ\"ҷDn<_Z?!4x\u0003\u001b^";
      q[53] = "er-mue}~irJUZ\u000f\u001bMJ\u007f09045g<}/";
      q[54] = ">e4\u0011\u001cU2pb@d\u0015<k\u0019A\b\u0002<qY\u001e\u0019\r#|\"X\u000e\u0014l\u00176R\t_),:G_\u000eQ";
      q[55] = "hN%\u0015\u001eTpBa\n!q@2^\u0016\u0011PkA!\u000e\u001d\u0014t";
      q[56] = "\b\u0007v\u000eUbM\f C9֓2\f0B\u0004r\u000b\u001f!\u001aV";
      q[57] = "q[L)Cou\u000e\u0017`y\u0557\u001fZPz\u000b=d\u001cGcDV";
      q[58] = "w!>)\u000fy(+8SY(y@=9Tti<y=Bz\u0015yebR8y{n.\fD";
      q[59] = "`!FP\u0015F3b\\\tucH\u001br/)(`!FP\u0015F3b\\\t";
      q[60] = "{[-M?'>P{\u0000SԤAPk\u0001n7xCzY<";
      q[61] = "\u0012@frL0WK0? Ԏ(G1<F6ENa`Z";
      q[62] = "xy=D>\u00029x~IG\t)\u007fD\u001e}\u001d>z$\u001f.\u0012,\u0013z]$\u0012.h<J=]E";
      q[63] = "/ \u0015\u0003b\\p*\u0013y6\u0006)&Uy<\u001bp|E@/\n(.";
      q[64] = "KZ\u001ez\u0013\u0010\u0014_\u0016zsWM\u0000\u0013x4G$Z\u0013v\u0001B_\u001c\u0004oN)KZ\u001ez\u0013\u0010\u0014_\u0016zs";
      q[65] = "P\u0011-\u0003JAY\u001f$\u001e/\u0003_\u001f\u000e\u0017T\u0013H\u0002:\u0006N\u001fTc!AKC\u0002\u001b)\u0014\u001eI2Z#KM\u0004^X(\u0007\u0013x";
      q[66] = "]o[?)EAbZ#\u0018IHJ\u001b/gN38\u001c%jCH~\u000b<%(";
      q[67] = "1+,+:pt zfVϛ\u000b}i$?q`=`\"1\n5<s(=qs+jgV";
      q[68] = "c~(\u000fM\u0017&u~B!ƛY{f\u0013\u0010\u0015bwsEA";
      q[69] = "c4\fgUSl;Qae\u00061.=;_\u0014';]:\f\u001b5R\u0003?\u0018\u001252\u0002l\u0017\u0000\\";
      q[70] = "d.\u000470O$'\u00029KE#\u000b\u001d1$@5;z`6G*<\u0001&!^eW";
      q[71] = "p\u0013#)M|\u007f\u001c~/}+)\th:&+3u\"3L>+Nw)\u00039O";
      q[72] = "\u0011Z<8<-P[\u007f5E5AU\"\"(O\u0012\n8',/\u0013Y75EqQS77>7FJx\\";
      q[73] = "\u0011)\u00120z_KyF+\u0007ϻz\u007fJ<nN\u0016%\u001ahu";
      q[74] = "iu\u00180\u001a.ux\u0019,+,j`i W.h{X8+/|e\u001b)E|?\u007fBI";
      q[75] = "Gj.gj\u007fVbsb\u001bf]wuyre'z*.tj\u001c`t~|\u0001";
      q[76] = "w'+h`1~/8d\u0005o\u0011.z~>si&/+4Crv%!5;z#p+\u0005";
      q[77] = "n\u0016\u001cI\u007f(1\u001c\u001a3/xp2KV*xv\f&\u000e*lh\u000eDO+/ew";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(617414468209750L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(617414468209750L, 0L);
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
                     q[var4] = var19;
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
               var23 = T(617414468209750L, 0L);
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
         if (var8 != 216 && var8 != 205 && var8 != 165 && var8 != 'b') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 248) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_94A121" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
