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
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_8131F5 extends ToggleableModule {
   private final BooleanSetting Ɖ;
   private final BooleanSetting X;
   private final BooleanSetting ŀ;
   private final EnumSetting<Enum_6239D1> C;
   private final BooleanSetting Ԉ;
   private final NumberSetting<Long> Ӯ;
   private final TextConfiguration ѽ;
   private final TextConfiguration Ī;
   private final BooleanSetting Ĉ;
   private final HashMap<String, Integer> ş;
   private final TextConfiguration ҕ;
   private final StringSetting փ;
   private final BooleanSetting ʷ;
   private final C_4D076D Ö;
   private final C_4D076D ѡ;
   private final NumberSetting<Integer> Ϭ;
   private final NumberSetting<Integer> ũ;
   private final BooleanSetting Ɔ;
   private final BooleanSetting ô;
   private final C_4D076D є;
   private final BooleanSetting ŭ;
   private static final long a = C_D10D50.a(-1850790046862077247L, 18528094640717343L, MethodHandles.lookup().lookupClass()).a(219892774059049L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long[] j;
   private static final Long[] k;
   private static final Map l;
   private static final Object[] m = new Object[200];
   private static final String[] n = new String[200];

   private void ω(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8131F5.a J
      // 003: ldc2_w 90132656175529
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -79260326167122664
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 4
      // 019: ifnonnull 100
      // 01c: iload 0
      // 01d: ifeq 0a0
      // 020: goto 030
      // 023: ldc2_w -72470861351644231
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast java/lang/Exception
      // 02c: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02f: athrow
      // 030: aload 1
      // 031: dup
      // 032: ldc2_w -83313321639454555
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: getfield org/rusherhack/client/impl/Module_8131F5.ҕ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 03b: aload 1
      // 03c: dup_x2
      // 03d: ldc2_w -76912218412268128
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: getfield org/rusherhack/client/impl/Module_8131F5.ѡ Lorg/rusherhack/client/impl/C_4D076D;
      // 046: ldc2_w -79209284081868972
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast org/rusherhack/core/serialize/ISerializable
      // 04f: invokevirtual org/rusherhack/client/api/config/TextConfiguration.write (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 052: ldc2_w -85453060054079998
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: getfield org/rusherhack/client/impl/Module_8131F5.Ī Lorg/rusherhack/client/api/config/TextConfiguration;
      // 05b: aload 1
      // 05c: ldc2_w -83598598467419864
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getfield org/rusherhack/client/impl/Module_8131F5.Ö Lorg/rusherhack/client/impl/C_4D076D;
      // 065: ldc2_w -79209284081868972
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast org/rusherhack/core/serialize/ISerializable
      // 06e: invokevirtual org/rusherhack/client/api/config/TextConfiguration.write (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 071: ldc2_w -80357657254248498
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: getfield org/rusherhack/client/impl/Module_8131F5.ѽ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 07a: aload 1
      // 07b: ldc2_w -72090073228608211
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: getfield org/rusherhack/client/impl/Module_8131F5.є Lorg/rusherhack/client/impl/C_4D076D;
      // 084: ldc2_w -79209284081868972
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast org/rusherhack/core/serialize/ISerializable
      // 08d: invokevirtual org/rusherhack/client/api/config/TextConfiguration.write (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 090: goto 0a0
      // 093: ldc2_w -72470861351644231
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast java/lang/Exception
      // 09c: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09f: athrow
      // 0a0: aload 1
      // 0a1: dup
      // 0a2: ldc2_w -83313321639454555
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield org/rusherhack/client/impl/Module_8131F5.ҕ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0ab: aload 1
      // 0ac: dup_x1
      // 0ad: ldc2_w -76912218412268128
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield org/rusherhack/client/impl/Module_8131F5.ѡ Lorg/rusherhack/client/impl/C_4D076D;
      // 0b6: ldc2_w -77408313336670005
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast org/rusherhack/core/serialize/ISerializable
      // 0bf: invokevirtual org/rusherhack/client/api/config/TextConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 0c2: ldc2_w -85453060054079998
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/Module_8131F5.Ī Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0cb: aload 1
      // 0cc: ldc2_w -83598598467419864
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getfield org/rusherhack/client/impl/Module_8131F5.Ö Lorg/rusherhack/client/impl/C_4D076D;
      // 0d5: ldc2_w -77408313336670005
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast org/rusherhack/core/serialize/ISerializable
      // 0de: invokevirtual org/rusherhack/client/api/config/TextConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 0e1: ldc2_w -80357657254248498
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: getfield org/rusherhack/client/impl/Module_8131F5.ѽ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0ea: aload 1
      // 0eb: ldc2_w -72090073228608211
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getfield org/rusherhack/client/impl/Module_8131F5.є Lorg/rusherhack/client/impl/C_4D076D;
      // 0f4: ldc2_w -77408313336670005
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast org/rusherhack/core/serialize/ISerializable
      // 0fd: invokevirtual org/rusherhack/client/api/config/TextConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 100: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 31175664133902L;
      long var10001 = 2338117646962049235L;
      var10001 = 2338491518315292472L;
      return this.C.getDisplayValue();
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 22309361091613L;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      long var10002 = -4364572213645344099L;
      this.ω((boolean)var10001);
   }

   @Subscribe
   private void Ɩ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8131F5.a J
      // 003: ldc2_w 40045064583265
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4670764199064130352
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -4674102075428174631
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 5
      // 023: instanceof net/minecraft/class_7439
      // 026: aload 4
      // 028: ifnonnull 061
      // 02b: ifeq 051
      // 02e: goto 03b
      // 031: ldc2_w -4668265028552699279
      // 034: lload 2
      // 035: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 5
      // 03d: checkcast net/minecraft/class_7439
      // 040: dup
      // 041: astore 0
      // 042: ldc2_w -4671459886601332189
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual net/minecraft/class_7439.comp_763 ()Lnet/minecraft/class_2561;
      // 04b: dup
      // 04c: astore 8
      // 04e: goto 0e2
      // 051: aload 1
      // 052: ldc2_w -4674102075428174631
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 05b: dup
      // 05c: astore 5
      // 05e: instanceof net/minecraft/class_7438
      // 061: aload 4
      // 063: ifnonnull 0ca
      // 066: ifeq 0a8
      // 069: goto 076
      // 06c: ldc2_w -4668265028552699279
      // 06f: lload 2
      // 070: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 5
      // 078: checkcast net/minecraft/class_7438
      // 07b: dup
      // 07c: astore 7
      // 07e: ldc2_w -4670503593780398058
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual net/minecraft/class_7438.comp_1103 ()Lnet/minecraft/class_2561;
      // 087: dup
      // 088: astore 5
      // 08a: aload 4
      // 08c: ifnonnull 0a2
      // 08f: ifnonnull 0a0
      // 092: goto 09f
      // 095: ldc2_w -4668265028552699279
      // 098: lload 2
      // 099: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: return
      // 0a0: aload 5
      // 0a2: dup
      // 0a3: astore 8
      // 0a5: goto 0e2
      // 0a8: aload 1
      // 0a9: ldc2_w -4674102075428174631
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0b2: dup
      // 0b3: astore 5
      // 0b5: aload 4
      // 0b7: ifnonnull 0cf
      // 0ba: instanceof net/minecraft/class_7827
      // 0bd: goto 0ca
      // 0c0: ldc2_w -4668265028552699279
      // 0c3: lload 2
      // 0c4: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: ifeq 0e1
      // 0cd: aload 5
      // 0cf: checkcast net/minecraft/class_7827
      // 0d2: ldc2_w -4676247383180210073
      // 0d5: lload 2
      // 0d6: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: dup
      // 0dc: astore 8
      // 0de: goto 0e2
      // 0e1: return
      // 0e2: ldc2_w -4671597561881420872
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0ed: ldc2_w -4674178709092282574
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast java/lang/String
      // 0f6: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 0f9: bipush 2
      // 0fa: bipush 3
      // 0fb: ixor
      // 0fc: dup
      // 0fd: dup
      // 0fe: pop2
      // 0ff: ldc2_w -4672315860426461150
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast java/lang/String
      // 108: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.parse (Ljava/lang/String;Z)Lorg/rusherhack/client/api/utils/objects/PlayerMessage;
      // 10b: dup
      // 10c: astore 0
      // 10d: aload 4
      // 10f: ifnonnull 133
      // 112: instanceof org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 115: ifeq 1a0
      // 118: goto 125
      // 11b: ldc2_w -4668265028552699279
      // 11e: lload 2
      // 11f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: aload 0
      // 126: goto 133
      // 129: ldc2_w -4668265028552699279
      // 12c: lload 2
      // 12d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: checkcast org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 136: astore 7
      // 138: aload 6
      // 13a: aload 7
      // 13c: ldc2_w -4673574687497955817
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 145: aload 7
      // 147: ldc2_w -4673027108608620633
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper.getRecipient ()Ljava/lang/String;
      // 150: aload 7
      // 152: ldc2_w -4674610053671679529
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getMessage ()Ljava/lang/String;
      // 15b: astore 13
      // 15d: astore 14
      // 15f: astore 15
      // 161: sipush 28251
      // 164: ldc2_w 4156569196426986588
      // 167: lload 2
      // 168: lxor
      // 169: pop2
      // 16a: pop
      // 16b: ldc_w "whisper: "
      // 16e: aload 15
      // 170: sipush 3754
      // 173: ldc2_w 1517004065274356906
      // 176: lload 2
      // 177: lxor
      // 178: pop2
      // 179: pop
      // 17a: ldc_w " -> "
      // 17d: aload 14
      // 17f: sipush 774
      // 182: ldc2_w 5930020783577622812
      // 185: lload 2
      // 186: lxor
      // 187: pop2
      // 188: pop
      // 189: ldc_w ": "
      // 18c: aload 13
      // 18e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 193: ldc2_w -4678964039542965262
      // 196: lload 2
      // 197: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: aload 0
      // 19d: goto 1e2
      // 1a0: aload 6
      // 1a2: aload 0
      // 1a3: ldc2_w -4673574687497955817
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 1ac: aload 0
      // 1ad: ldc2_w -4674610053671679529
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getMessage ()Ljava/lang/String;
      // 1b6: sipush 31149
      // 1b9: ldc2_w 4858698019061994414
      // 1bc: lload 2
      // 1bd: lxor
      // 1be: pop2
      // 1bf: pop
      // 1c0: ldc_w "message: "
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: sipush 16385
      // 1c8: ldc2_w 524260365292612100
      // 1cb: lload 2
      // 1cc: lxor
      // 1cd: pop2
      // 1ce: pop
      // 1cf: ldc_w ": "
      // 1d2: swap
      // 1d3: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 1d8: ldc2_w -4678964039542965262
      // 1db: lload 2
      // 1dc: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: aload 0
      // 1e2: ldc2_w -4674610053671679529
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getMessage ()Ljava/lang/String;
      // 1eb: astore 7
      // 1ed: aload 0
      // 1ee: aload 4
      // 1f0: ifnonnull 242
      // 1f3: instanceof org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 1f6: ifeq 241
      // 1f9: goto 206
      // 1fc: ldc2_w -4668265028552699279
      // 1ff: lload 2
      // 200: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: aload 6
      // 208: ldc2_w -4676148849445359016
      // 20b: lload 2
      // 20c: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w -4673804964125329185
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 21a: checkcast java/lang/Boolean
      // 21d: ldc2_w -4678460970307118416
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 226: ifne 241
      // 229: goto 236
      // 22c: ldc2_w -4668265028552699279
      // 22f: lload 2
      // 230: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: return
      // 237: ldc2_w -4668265028552699279
      // 23a: lload 2
      // 23b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: athrow
      // 241: aload 0
      // 242: ldc2_w -4673574687497955817
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: invokevirtual org/rusherhack/client/api/utils/objects/PlayerMessage.getSender ()Ljava/lang/String;
      // 24b: dup
      // 24c: astore 5
      // 24e: aload 4
      // 250: ifnonnull 265
      // 253: ifnull 3f4
      // 256: goto 263
      // 259: ldc2_w -4668265028552699279
      // 25c: lload 2
      // 25d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: aload 5
      // 265: ldc2_w -4668451119064009003
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26e: ldc2_w -4671401034866497990
      // 271: lload 2
      // 272: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: ldc2_w -4676090048783232290
      // 27a: lload 2
      // 27b: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w -4671597561881420872
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 28b: ldc2_w -4671831608486232197
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: checkcast java/lang/String
      // 294: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 297: aload 4
      // 299: ifnonnull 30f
      // 29c: ifeq 2ef
      // 29f: goto 2ac
      // 2a2: ldc2_w -4668265028552699279
      // 2a5: lload 2
      // 2a6: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: athrow
      // 2ac: aload 6
      // 2ae: ldc2_w -4678779996262579602
      // 2b1: lload 2
      // 2b2: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: ldc2_w -4673804964125329185
      // 2ba: lload 2
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c0: checkcast java/lang/Boolean
      // 2c3: ldc2_w -4678460970307118416
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2cc: aload 4
      // 2ce: ifnonnull 30f
      // 2d1: goto 2de
      // 2d4: ldc2_w -4668265028552699279
      // 2d7: lload 2
      // 2d8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: athrow
      // 2de: ifne 2ef
      // 2e1: goto 2ee
      // 2e4: ldc2_w -4668265028552699279
      // 2e7: lload 2
      // 2e8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: return
      // 2ef: aload 6
      // 2f1: ldc2_w -4673302279637359274
      // 2f4: lload 2
      // 2f5: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ldc2_w -4673804964125329185
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 303: checkcast java/lang/Boolean
      // 306: ldc2_w -4678460970307118416
      // 309: lload 2
      // 30a: pop2
      // 30b: pop2
      // 30c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 30f: aload 4
      // 311: ifnonnull 3f8
      // 314: ifeq 3f4
      // 317: goto 324
      // 31a: ldc2_w -4668265028552699279
      // 31d: lload 2
      // 31e: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: athrow
      // 324: aload 6
      // 326: aload 4
      // 328: ifnonnull 39c
      // 32b: goto 338
      // 32e: ldc2_w -4668265028552699279
      // 331: lload 2
      // 332: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: ldc2_w -4670316274561662135
      // 33b: lload 2
      // 33c: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: ldc2_w -4673804964125329185
      // 344: lload 2
      // 345: pop2
      // 346: pop2
      // 347: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 34a: checkcast java/lang/Boolean
      // 34d: ldc2_w -4678460970307118416
      // 350: lload 2
      // 351: pop2
      // 352: pop2
      // 353: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 356: ifeq 39a
      // 359: goto 366
      // 35c: ldc2_w -4668265028552699279
      // 35f: lload 2
      // 360: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: athrow
      // 366: ldc2_w -4672658183197708214
      // 369: lload 2
      // 36a: pop2
      // 36b: pop2
      // 36c: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 36f: aload 5
      // 371: ldc2_w -4668359093069531656
      // 374: lload 2
      // 375: pop2
      // 376: pop2
      // 377: checkcast java/lang/String
      // 37a: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 37f: ifeq 39a
      // 382: goto 38f
      // 385: ldc2_w -4668265028552699279
      // 388: lload 2
      // 389: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: athrow
      // 38f: return
      // 390: ldc2_w -4668265028552699279
      // 393: lload 2
      // 394: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: athrow
      // 39a: aload 6
      // 39c: ldc2_w -4672848359587117976
      // 39f: lload 2
      // 3a0: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_4D076D; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: ldc2_w -4672107555740029603
      // 3a8: lload 2
      // 3a9: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: ldc2_w -4674314655952160824
      // 3b1: lload 2
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3b9: astore 8
      // 3bb: aload 8
      // 3bd: ldc2_w -4676518493587115049
      // 3c0: lload 2
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3c8: ifeq 3f4
      // 3cb: aload 8
      // 3cd: ldc2_w -4675864419629757345
      // 3d0: lload 2
      // 3d1: pop2
      // 3d2: pop2
      // 3d3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3d8: checkcast java/lang/String
      // 3db: astore 0
      // 3dc: aload 5
      // 3de: aload 0
      // 3df: ldc2_w -4671831608486232197
      // 3e2: lload 2
      // 3e3: pop2
      // 3e4: pop2
      // 3e5: checkcast java/lang/String
      // 3e8: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 3eb: ifeq 3bb
      // 3ee: aload 4
      // 3f0: ifnonnull 3dc
      // 3f3: return
      // 3f4: bipush 0
      // 3f5: bipush 1
      // 3f6: dup
      // 3f7: pop2
      // 3f8: istore 8
      // 3fa: aload 5
      // 3fc: aload 4
      // 3fe: ifnonnull 432
      // 401: ifnull 587
      // 404: goto 411
      // 407: ldc2_w -4668265028552699279
      // 40a: lload 2
      // 40b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: athrow
      // 411: aload 6
      // 413: ldc2_w -4676597717576866720
      // 416: lload 2
      // 417: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41c: ldc2_w -4673804964125329185
      // 41f: lload 2
      // 420: pop2
      // 421: pop2
      // 422: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 425: goto 432
      // 428: ldc2_w -4668265028552699279
      // 42b: lload 2
      // 42c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: athrow
      // 432: checkcast java/lang/Boolean
      // 435: ldc2_w -4678460970307118416
      // 438: lload 2
      // 439: pop2
      // 43a: pop2
      // 43b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 43e: aload 4
      // 440: ifnonnull 589
      // 443: ifeq 587
      // 446: goto 453
      // 449: ldc2_w -4668265028552699279
      // 44c: lload 2
      // 44d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: athrow
      // 453: aload 6
      // 455: dup
      // 456: ldc2_w -4675265541798099237
      // 459: lload 2
      // 45a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45f: swap
      // 460: ldc2_w -4675265541798099237
      // 463: lload 2
      // 464: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: aload 5
      // 46b: dup_x1
      // 46c: bipush 3
      // 46d: bipush 4
      // 46e: iand
      // 46f: bipush 1
      // 470: dup
      // 471: pop2
      // 472: ldc2_w -4673508417420962133
      // 475: lload 2
      // 476: pop2
      // 477: pop2
      // 478: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47b: ldc2_w -4673078931506970992
      // 47e: lload 2
      // 47f: pop2
      // 480: pop2
      // 481: invokevirtual java/util/HashMap.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 484: checkcast java/lang/Integer
      // 487: ldc2_w -4671733401038629057
      // 48a: lload 2
      // 48b: pop2
      // 48c: pop2
      // 48d: invokevirtual java/lang/Integer.intValue ()I
      // 490: bipush 3
      // 491: bipush 5
      // 492: iand
      // 493: dup
      // 494: dup
      // 495: pop2
      // 496: iadd
      // 497: ldc2_w -4673508417420962133
      // 49a: lload 2
      // 49b: pop2
      // 49c: pop2
      // 49d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a0: ldc2_w -4675307094720246941
      // 4a3: lload 2
      // 4a4: pop2
      // 4a5: pop2
      // 4a6: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 4a9: pop
      // 4aa: aload 6
      // 4ac: ldc2_w -4675265541798099237
      // 4af: lload 2
      // 4b0: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: aload 5
      // 4b7: ldc2_w -4670650585479276751
      // 4ba: lload 2
      // 4bb: pop2
      // 4bc: pop2
      // 4bd: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 4c0: checkcast java/lang/Integer
      // 4c3: ldc2_w -4671733401038629057
      // 4c6: lload 2
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: invokevirtual java/lang/Integer.intValue ()I
      // 4cc: dup
      // 4cd: istore 0
      // 4ce: aload 6
      // 4d0: ldc2_w -4671204710620830708
      // 4d3: lload 2
      // 4d4: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: ldc2_w -4673804964125329185
      // 4dc: lload 2
      // 4dd: pop2
      // 4de: pop2
      // 4df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4e2: checkcast java/lang/Integer
      // 4e5: ldc2_w -4671733401038629057
      // 4e8: lload 2
      // 4e9: pop2
      // 4ea: pop2
      // 4eb: invokevirtual java/lang/Integer.intValue ()I
      // 4ee: aload 4
      // 4f0: ifnonnull 538
      // 4f3: if_icmple 53c
      // 4f6: goto 503
      // 4f9: ldc2_w -4668265028552699279
      // 4fc: lload 2
      // 4fd: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: athrow
      // 503: bipush 2
      // 504: bipush 3
      // 505: ixor
      // 506: aload 6
      // 508: sipush 18810
      // 50b: ldc2_w 5732923128469070660
      // 50e: lload 2
      // 50f: lxor
      // 510: pop2
      // 511: pop
      // 512: ldc_w "message failed frequency check"
      // 515: ldc2_w -4671885809207820337
      // 518: lload 2
      // 519: pop2
      // 51a: pop2
      // 51b: checkcast java/lang/String
      // 51e: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 521: ldc2_w -4678964039542965262
      // 524: lload 2
      // 525: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: bipush 1
      // 52b: goto 538
      // 52e: ldc2_w -4668265028552699279
      // 531: lload 2
      // 532: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 537: athrow
      // 538: dup
      // 539: pop2
      // 53a: istore 8
      // 53c: ldc2_w -4675773035144696413
      // 53f: lload 2
      // 540: pop2
      // 541: pop2
      // 542: getstatic org/rusherhack/client/Ŕ.Ŷ Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 545: aload 6
      // 547: aload 5
      // 549: invokedynamic run (Lorg/rusherhack/client/impl/Module_8131F5;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_8131F5.lambda$onChatReceive$2 (Ljava/lang/String;)V, ()V ]
      // 54e: aload 6
      // 550: ldc2_w -4672397309960731465
      // 553: lload 2
      // 554: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 559: ldc2_w -4673804964125329185
      // 55c: lload 2
      // 55d: pop2
      // 55e: pop2
      // 55f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 562: checkcast java/lang/Long
      // 565: ldc2_w -4670267789762358066
      // 568: lload 2
      // 569: pop2
      // 56a: pop2
      // 56b: invokevirtual java/lang/Long.longValue ()J
      // 56e: ldc2_w -4676039405409332095
      // 571: lload 2
      // 572: pop2
      // 573: pop2
      // 574: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 577: ldc2_w -4673824277539290750
      // 57a: lload 2
      // 57b: pop2
      // 57c: pop2
      // 57d: checkcast java/util/concurrent/TimeUnit
      // 580: checkcast java/lang/Runnable
      // 583: invokevirtual java/util/concurrent/ScheduledThreadPoolExecutor.schedule (Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;
      // 586: pop
      // 587: iload 8
      // 589: aload 4
      // 58b: ifnonnull 5cb
      // 58e: ifne 83b
      // 591: goto 59e
      // 594: ldc2_w -4668265028552699279
      // 597: lload 2
      // 598: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: athrow
      // 59e: aload 6
      // 5a0: ldc2_w -4678915594554295910
      // 5a3: lload 2
      // 5a4: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a9: ldc2_w -4673804964125329185
      // 5ac: lload 2
      // 5ad: pop2
      // 5ae: pop2
      // 5af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5b2: checkcast java/lang/Boolean
      // 5b5: ldc2_w -4678460970307118416
      // 5b8: lload 2
      // 5b9: pop2
      // 5ba: pop2
      // 5bb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5be: goto 5cb
      // 5c1: ldc2_w -4668265028552699279
      // 5c4: lload 2
      // 5c5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: athrow
      // 5cb: aload 4
      // 5cd: ifnonnull 61f
      // 5d0: ifeq 83b
      // 5d3: goto 5e0
      // 5d6: ldc2_w -4668265028552699279
      // 5d9: lload 2
      // 5da: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5df: athrow
      // 5e0: aload 6
      // 5e2: aload 4
      // 5e4: ifnonnull 624
      // 5e7: goto 5f4
      // 5ea: ldc2_w -4668265028552699279
      // 5ed: lload 2
      // 5ee: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: athrow
      // 5f4: ldc2_w -4678218855375604329
      // 5f7: lload 2
      // 5f8: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fd: ldc2_w -4673804964125329185
      // 600: lload 2
      // 601: pop2
      // 602: pop2
      // 603: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 606: checkcast java/lang/Boolean
      // 609: ldc2_w -4678460970307118416
      // 60c: lload 2
      // 60d: pop2
      // 60e: pop2
      // 60f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 612: goto 61f
      // 615: ldc2_w -4668265028552699279
      // 618: lload 2
      // 619: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61e: athrow
      // 61f: ifeq 70f
      // 622: aload 6
      // 624: ldc2_w -4675147533628194592
      // 627: lload 2
      // 628: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_4D076D; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: ldc2_w -4672107555740029603
      // 630: lload 2
      // 631: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 636: ldc2_w -4671290985860633200
      // 639: lload 2
      // 63a: pop2
      // 63b: pop2
      // 63c: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 641: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, java/lang/String.toLowerCase ()Ljava/lang/String;, (Ljava/lang/String;)Ljava/lang/String; ]
      // 646: ldc2_w -4672801572272769936
      // 649: lload 2
      // 64a: pop2
      // 64b: pop2
      // 64c: checkcast java/util/function/Function
      // 64f: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 654: ldc2_w -4674461807793767138
      // 657: lload 2
      // 658: pop2
      // 659: pop2
      // 65a: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 65f: astore 0
      // 660: aload 7
      // 662: ldc_w "g"
      // 665: ldc2_w -4675441503710742179
      // 668: lload 2
      // 669: pop2
      // 66a: pop2
      // 66b: checkcast java/lang/String
      // 66e: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 671: ldc2_w -4673184501227709533
      // 674: lload 2
      // 675: pop2
      // 676: pop2
      // 677: checkcast java/lang/String
      // 67a: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 67d: dup
      // 67e: astore 9
      // 680: arraylength
      // 681: istore 10
      // 683: bipush 5
      // 684: bipush 3
      // 685: ishr
      // 686: bipush 1
      // 687: dup
      // 688: pop2
      // 689: dup
      // 68a: istore 11
      // 68c: iload 10
      // 68e: if_icmpge 70f
      // 691: aload 9
      // 693: iload 11
      // 695: aaload
      // 696: astore 12
      // 698: aload 0
      // 699: aload 12
      // 69b: ldc2_w -4674778130774338662
      // 69e: lload 2
      // 69f: pop2
      // 6a0: pop2
      // 6a1: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 6a4: ldc2_w -4675166237646513415
      // 6a7: lload 2
      // 6a8: pop2
      // 6a9: pop2
      // 6aa: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 6af: aload 4
      // 6b1: ifnonnull 72f
      // 6b4: ifne 6d6
      // 6b7: goto 6c4
      // 6ba: ldc2_w -4668265028552699279
      // 6bd: lload 2
      // 6be: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c3: athrow
      // 6c4: aload 4
      // 6c6: ifnull 707
      // 6c9: goto 6d6
      // 6cc: ldc2_w -4668265028552699279
      // 6cf: lload 2
      // 6d0: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d5: athrow
      // 6d6: aload 6
      // 6d8: bipush 3
      // 6d9: bipush 5
      // 6da: iand
      // 6db: aload 6
      // 6dd: sipush 31253
      // 6e0: ldc2_w 5183716481629622314
      // 6e3: lload 2
      // 6e4: lxor
      // 6e5: pop2
      // 6e6: pop
      // 6e7: ldc_w "message failed word blacklist check"
      // 6ea: ldc2_w -4671885809207820337
      // 6ed: lload 2
      // 6ee: pop2
      // 6ef: pop2
      // 6f0: checkcast java/lang/String
      // 6f3: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 6f6: ldc2_w -4678964039542965262
      // 6f9: lload 2
      // 6fa: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ff: bipush 1
      // 700: dup
      // 701: pop2
      // 702: istore 8
      // 704: goto 711
      // 707: iinc 11 1
      // 70a: iload 11
      // 70c: goto 68c
      // 70f: aload 6
      // 711: ldc2_w -4678338577117826371
      // 714: lload 2
      // 715: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71a: ldc2_w -4673804964125329185
      // 71d: lload 2
      // 71e: pop2
      // 71f: pop2
      // 720: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 723: checkcast java/lang/Boolean
      // 726: ldc2_w -4678460970307118416
      // 729: lload 2
      // 72a: pop2
      // 72b: pop2
      // 72c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 72f: ifeq 83b
      // 732: aload 6
      // 734: ldc2_w -4668095466958930715
      // 737: lload 2
      // 738: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_4D076D; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73d: ldc2_w -4672107555740029603
      // 740: lload 2
      // 741: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 746: ldc2_w -4674314655952160824
      // 749: lload 2
      // 74a: pop2
      // 74b: pop2
      // 74c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 751: astore 0
      // 752: aload 0
      // 753: ldc2_w -4676518493587115049
      // 756: lload 2
      // 757: pop2
      // 758: pop2
      // 759: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 75e: ifeq 83b
      // 761: aload 0
      // 762: ldc2_w -4675864419629757345
      // 765: lload 2
      // 766: pop2
      // 767: pop2
      // 768: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 76d: checkcast java/lang/String
      // 770: astore 9
      // 772: aload 9
      // 774: ldc2_w -4672021907998933250
      // 777: lload 2
      // 778: pop2
      // 779: pop2
      // 77a: checkcast java/lang/String
      // 77d: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 780: astore 10
      // 782: aload 10
      // 784: goto 7ec
      // 787: astore 11
      // 789: aload 6
      // 78b: aload 9
      // 78d: sipush 18924
      // 790: ldc2_w 2511315121179468773
      // 793: lload 2
      // 794: lxor
      // 795: pop2
      // 796: pop
      // 797: ldc_w "invalid regex pattern: "
      // 79a: swap
      // 79b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 7a0: ldc2_w -4678964039542965262
      // 7a3: lload 2
      // 7a4: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a9: aload 6
      // 7ab: ldc2_w -4674892743609511705
      // 7ae: lload 2
      // 7af: pop2
      // 7b0: pop2
      // 7b1: getfield org/rusherhack/client/api/feature/module/Module.logger Lorg/rusherhack/core/logging/ILogger;
      // 7b4: aload 9
      // 7b6: sipush 22067
      // 7b9: ldc2_w 682366445730937903
      // 7bc: lload 2
      // 7bd: lxor
      // 7be: pop2
      // 7bf: pop
      // 7c0: ldc_w "Invalid regex pattern: "
      // 7c3: swap
      // 7c4: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 7c9: bipush 3
      // 7ca: bipush 1
      // 7cb: ishr
      // 7cc: dup
      // 7cd: dup
      // 7ce: pop2
      // 7cf: anewarray 232
      // 7d2: bipush 1
      // 7d3: dup
      // 7d4: pop2
      // 7d5: dup
      // 7d6: bipush 3
      // 7d7: bipush 2
      // 7d8: ishr
      // 7d9: bipush 1
      // 7da: dup
      // 7db: pop2
      // 7dc: aload 11
      // 7de: aastore
      // 7df: ldc2_w -4676720113672504293
      // 7e2: lload 2
      // 7e3: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: aload 0
      // 7e9: goto 753
      // 7ec: aload 7
      // 7ee: ldc2_w -4672734996832082301
      // 7f1: lload 2
      // 7f2: pop2
      // 7f3: pop2
      // 7f4: checkcast java/lang/CharSequence
      // 7f7: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 7fa: ldc2_w -4676839501648794074
      // 7fd: lload 2
      // 7fe: pop2
      // 7ff: pop2
      // 800: invokevirtual java/util/regex/Matcher.find ()Z
      // 803: ifeq 752
      // 806: bipush 3
      // 807: bipush 1
      // 808: ishr
      // 809: aload 6
      // 80b: sipush 31838
      // 80e: ldc2_w 2342289917330462275
      // 811: lload 2
      // 812: lxor
      // 813: pop2
      // 814: pop
      // 815: ldc_w "%\";4) -g.&!+-#h5- -?h%$&+,$.;3h$ \"+,"
      // 818: ldc2_w -4675441503710742179
      // 81b: lload 2
      // 81c: pop2
      // 81d: pop2
      // 81e: checkcast java/lang/String
      // 821: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 824: ldc2_w -4678964039542965262
      // 827: lload 2
      // 828: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82d: bipush 1
      // 82e: dup
      // 82f: pop2
      // 830: dup
      // 831: istore 8
      // 833: aload 4
      // 835: ifnonnull 75e
      // 838: goto 83d
      // 83b: iload 8
      // 83d: ifeq 933
      // 840: aload 6
      // 842: ldc2_w -4675420662712148036
      // 845: lload 2
      // 846: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84b: ldc2_w -4673804964125329185
      // 84e: lload 2
      // 84f: pop2
      // 850: pop2
      // 851: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 854: checkcast org/rusherhack/client/impl/Enum_6239D1
      // 857: ldc2_w -4676473018889557901
      // 85a: lload 2
      // 85b: pop2
      // 85c: pop2
      // 85d: getstatic org/rusherhack/client/impl/ո.IGNORE Lorg/rusherhack/client/impl/ո;
      // 860: ldc2_w -4670948764751674609
      // 863: lload 2
      // 864: pop2
      // 865: pop2
      // 866: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 869: ifeq 923
      // 86c: goto 879
      // 86f: ldc2_w -4668265028552699279
      // 872: lload 2
      // 873: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 878: athrow
      // 879: aload 5
      // 87b: aload 4
      // 87d: ifnonnull 8fc
      // 880: goto 88d
      // 883: ldc2_w -4668265028552699279
      // 886: lload 2
      // 887: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88c: athrow
      // 88d: ifnull 923
      // 890: goto 89d
      // 893: ldc2_w -4668265028552699279
      // 896: lload 2
      // 897: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89c: athrow
      // 89d: sipush 15369
      // 8a0: ldc2_w 330118742289045010
      // 8a3: lload 2
      // 8a4: lxor
      // 8a5: pop2
      // 8a6: pop
      // 8a7: ldc_w "%s %s"
      // 8aa: ldc2_w -4671885809207820337
      // 8ad: lload 2
      // 8ae: pop2
      // 8af: pop2
      // 8b0: checkcast java/lang/String
      // 8b3: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 8b6: bipush 2
      // 8b7: bipush 1
      // 8b8: dup
      // 8b9: pop2
      // 8ba: anewarray 232
      // 8bd: bipush 1
      // 8be: dup
      // 8bf: pop2
      // 8c0: dup
      // 8c1: bipush 2
      // 8c2: bipush 5
      // 8c3: iand
      // 8c4: bipush 1
      // 8c5: dup
      // 8c6: pop2
      // 8c7: aload 6
      // 8c9: ldc2_w -4672473489613871143
      // 8cc: lload 2
      // 8cd: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d2: ldc2_w -4673804964125329185
      // 8d5: lload 2
      // 8d6: pop2
      // 8d7: pop2
      // 8d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8db: aastore
      // 8dc: dup
      // 8dd: bipush 3
      // 8de: bipush 5
      // 8df: iand
      // 8e0: dup
      // 8e1: dup
      // 8e2: pop2
      // 8e3: aload 5
      // 8e5: aastore
      // 8e6: ldc2_w -4675574104073458370
      // 8e9: lload 2
      // 8ea: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ef: goto 8fc
      // 8f2: ldc2_w -4668265028552699279
      // 8f5: lload 2
      // 8f6: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fb: athrow
      // 8fc: astore 0
      // 8fd: ldc2_w -4668451119064009003
      // 900: lload 2
      // 901: pop2
      // 902: pop2
      // 903: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 906: ldc2_w -4671401034866497990
      // 909: lload 2
      // 90a: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90f: ldc2_w -4668022797724712534
      // 912: lload 2
      // 913: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 918: aload 0
      // 919: ldc2_w -4670837499938912876
      // 91c: lload 2
      // 91d: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 922: return
      // 923: aload 1
      // 924: bipush 4
      // 925: bipush 5
      // 926: ixor
      // 927: dup
      // 928: dup
      // 929: pop2
      // 92a: ldc2_w -4674688264324476006
      // 92d: lload 2
      // 92e: pop2
      // 92f: pop2
      // 930: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 933: return
   }

   @Subscribe
   private void ō(EventAddChat param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8131F5.a J
      // 003: ldc2_w 132567426338933
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2937965097371712316
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -2952234394429653119
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_8131F5.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -2938858380814954293
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -2952504887938452828
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 047
      // 039: return
      // 03a: ldc2_w -2944613863619904923
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/lang/Exception
      // 043: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 046: athrow
      // 047: aload 1
      // 048: ldc2_w -2952971768708028138
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/api/events/client/chat/EventAddChat.getChatComponent ()Lnet/minecraft/class_2561;
      // 051: dup
      // 052: astore 14
      // 054: ldc2_w -2936494022296308820
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 05f: ldc2_w -2951116745413477490
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 068: ldc2_w -2939258734714673370
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/String
      // 071: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 074: astore 13
      // 076: ldc2_w -2944781811619176767
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07f: ldc2_w -2944426131312754502
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 088: ldc2_w -2940533627366657530
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual net/minecraft/class_329.method_1743 ()Lnet/minecraft/class_338;
      // 091: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent
      // 094: dup
      // 095: astore 7
      // 097: ldc2_w -2952015763862930920
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinChatComponent.getAllMessages ()Ljava/util/List; 1
      // 0a2: astore 8
      // 0a4: bipush 3
      // 0a5: bipush 3
      // 0a6: ixor
      // 0a7: bipush 1
      // 0a8: dup
      // 0a9: pop2
      // 0aa: dup
      // 0ab: istore 9
      // 0ad: aload 8
      // 0af: ldc2_w -2939080922691385151
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokeinterface java/util/List.size ()I 1
      // 0ba: if_icmpge 452
      // 0bd: iload 9
      // 0bf: aload 5
      // 0c1: ldc2_w -2938604094741423753
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getfield org/rusherhack/client/impl/Module_8131F5.ũ Lorg/rusherhack/core/setting/NumberSetting;
      // 0ca: ldc2_w -2938858380814954293
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d3: checkcast java/lang/Integer
      // 0d6: ldc2_w -2936637489231577301
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual java/lang/Integer.intValue ()I
      // 0df: if_icmpge 452
      // 0e2: goto 0f2
      // 0e5: ldc2_w -2944613863619904923
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast java/lang/Exception
      // 0ee: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f1: athrow
      // 0f2: aload 8
      // 0f4: iload 9
      // 0f6: ldc2_w -2938221262470082984
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 101: checkcast net/minecraft/class_303
      // 104: ldc2_w -2953100168287682371
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual net/minecraft/class_303.comp_893 ()Lnet/minecraft/class_2561;
      // 10d: dup
      // 10e: ldc2_w -2939500059355656274
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: invokeinterface net/minecraft/class_2561.method_10855 ()Ljava/util/List; 1
      // 119: astore 10
      // 11b: ldc2_w -2936494022296308820
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 126: ldc2_w -2951116745413477490
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 12f: ldc2_w -2939258734714673370
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/String
      // 138: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 13b: astore 11
      // 13d: bipush 5
      // 13e: bipush 2
      // 13f: ishr
      // 140: dup
      // 141: dup
      // 142: pop2
      // 143: istore 12
      // 145: aload 10
      // 147: aload 4
      // 149: ifnonnull 19a
      // 14c: ldc2_w -2937118843519930900
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: invokeinterface java/util/List.isEmpty ()Z 1
      // 157: ifne 2f0
      // 15a: goto 16a
      // 15d: ldc2_w -2944613863619904923
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: checkcast java/lang/Exception
      // 166: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 169: athrow
      // 16a: aload 10
      // 16c: dup
      // 16d: ldc2_w -2939080922691385151
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: invokeinterface java/util/List.size ()I 1
      // 178: bipush 3
      // 179: bipush 5
      // 17a: iand
      // 17b: dup
      // 17c: dup
      // 17d: pop2
      // 17e: isub
      // 17f: ldc2_w -2938221262470082984
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 18a: goto 19a
      // 18d: ldc2_w -2944613863619904923
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/lang/Exception
      // 196: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 199: athrow
      // 19a: checkcast net/minecraft/class_2561
      // 19d: dup
      // 19e: astore 6
      // 1a0: ldc2_w -2936494022296308820
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1ab: ldc2_w -2951116745413477490
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 1b4: ldc2_w -2939258734714673370
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: checkcast java/lang/String
      // 1bd: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 1c0: dup
      // 1c1: astore 0
      // 1c2: aload 4
      // 1c4: ifnonnull 1db
      // 1c7: ifnull 2f0
      // 1ca: goto 1da
      // 1cd: ldc2_w -2944613863619904923
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast java/lang/Exception
      // 1d6: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d9: athrow
      // 1da: aload 0
      // 1db: sipush 25754
      // 1de: ldc2_w 522487179956283065
      // 1e1: lload 2
      // 1e2: lxor
      // 1e3: pop2
      // 1e4: pop
      // 1e5: ldc_w " [x"
      // 1e8: ldc2_w -2951790408957324983
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: checkcast java/lang/String
      // 1f1: ldc2_w -2938540308192585258
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast java/lang/String
      // 1fa: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 1fd: aload 4
      // 1ff: ifnonnull 23e
      // 202: ifeq 2f0
      // 205: goto 215
      // 208: ldc2_w -2944613863619904923
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast java/lang/Exception
      // 211: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 214: athrow
      // 215: aload 0
      // 216: ldc_w "3"
      // 219: ldc2_w -2936773148739577893
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast java/lang/String
      // 222: ldc2_w -2952593452200306908
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: checkcast java/lang/String
      // 22b: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 22e: goto 23e
      // 231: ldc2_w -2944613863619904923
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: checkcast java/lang/Exception
      // 23a: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 23d: athrow
      // 23e: aload 4
      // 240: ifnonnull 289
      // 243: ifeq 2f0
      // 246: goto 256
      // 249: ldc2_w -2944613863619904923
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast java/lang/Exception
      // 252: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 255: athrow
      // 256: aload 0
      // 257: bipush 3
      // 258: bipush 1
      // 259: dup
      // 25a: pop2
      // 25b: aload 0
      // 25c: ldc2_w -2951392814629993133
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: invokevirtual java/lang/String.length ()I
      // 265: bipush 3
      // 266: bipush 5
      // 267: iand
      // 268: dup
      // 269: dup
      // 26a: pop2
      // 26b: isub
      // 26c: ldc2_w -2939303812211673578
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 275: ldc2_w -2952923561928716721
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast java/lang/String
      // 27e: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 281: istore 12
      // 283: bipush 5
      // 284: bipush 3
      // 285: ishr
      // 286: bipush 1
      // 287: dup
      // 288: pop2
      // 289: aload 11
      // 28b: dup_x1
      // 28c: ldc2_w -2951392814629993133
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: invokevirtual java/lang/String.length ()I
      // 295: aload 0
      // 296: ldc2_w -2951392814629993133
      // 299: lload 2
      // 29a: pop2
      // 29b: pop2
      // 29c: invokevirtual java/lang/String.length ()I
      // 29f: isub
      // 2a0: ldc2_w -2939303812211673578
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 2a9: astore 11
      // 2ab: aload 11
      // 2ad: goto 2f2
      // 2b0: astore 15
      // 2b2: aload 5
      // 2b4: ldc2_w -2951215467909809933
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: getfield org/rusherhack/client/api/feature/module/Module.logger Lorg/rusherhack/core/logging/ILogger;
      // 2bd: aload 0
      // 2be: sipush 29357
      // 2c1: ldc2_w 8465701576276570293
      // 2c4: lload 2
      // 2c5: lxor
      // 2c6: pop2
      // 2c7: pop
      // 2c8: ldc_w "Failed to parse counter: "
      // 2cb: swap
      // 2cc: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 2d1: bipush 3
      // 2d2: bipush 1
      // 2d3: ishr
      // 2d4: dup
      // 2d5: dup
      // 2d6: pop2
      // 2d7: anewarray 232
      // 2da: bipush 1
      // 2db: dup
      // 2dc: pop2
      // 2dd: dup
      // 2de: bipush 3
      // 2df: bipush 4
      // 2e0: iand
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: aload 15
      // 2e6: aastore
      // 2e7: ldc2_w -2950791036028169201
      // 2ea: lload 2
      // 2eb: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: aload 11
      // 2f2: aload 13
      // 2f4: ldc2_w -2936895484628953233
      // 2f7: lload 2
      // 2f8: pop2
      // 2f9: pop2
      // 2fa: checkcast java/lang/String
      // 2fd: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 300: ifne 318
      // 303: aload 4
      // 305: ifnull 44a
      // 308: goto 318
      // 30b: ldc2_w -2944613863619904923
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: checkcast java/lang/Exception
      // 314: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 317: athrow
      // 318: iinc 12 1
      // 31b: aload 14
      // 31d: ldc2_w -2938704148027078908
      // 320: lload 2
      // 321: pop2
      // 322: pop2
      // 323: invokeinterface net/minecraft/class_2561.method_10851 ()Lnet/minecraft/class_7417; 1
      // 328: ldc2_w -2937009100408394261
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: checkcast net/minecraft/class_7417
      // 331: invokestatic net/minecraft/class_5250.method_43477 (Lnet/minecraft/class_7417;)Lnet/minecraft/class_5250;
      // 334: dup
      // 335: astore 6
      // 337: aload 14
      // 339: ldc2_w -2949878853130253788
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: invokeinterface net/minecraft/class_2561.method_10866 ()Lnet/minecraft/class_2583; 1
      // 344: ldc2_w -2950959181540105633
      // 347: lload 2
      // 348: pop2
      // 349: pop2
      // 34a: checkcast net/minecraft/class_2583
      // 34d: invokevirtual net/minecraft/class_5250.method_10862 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 350: aload 14
      // 352: ldc2_w -2939500059355656274
      // 355: lload 2
      // 356: pop2
      // 357: pop2
      // 358: invokeinterface net/minecraft/class_2561.method_10855 ()Ljava/util/List; 1
      // 35d: ldc2_w -2939404233044926500
      // 360: lload 2
      // 361: pop2
      // 362: pop2
      // 363: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 368: astore 0
      // 369: pop
      // 36a: aload 0
      // 36b: ldc2_w -2950429710788355133
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 376: ifeq 3b1
      // 379: aload 0
      // 37a: ldc2_w -2949960079235423157
      // 37d: lload 2
      // 37e: pop2
      // 37f: pop2
      // 380: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 385: checkcast net/minecraft/class_2561
      // 388: astore 15
      // 38a: aload 4
      // 38c: ifnonnull 449
      // 38f: aload 0
      // 390: aload 6
      // 392: aload 15
      // 394: ldc2_w -2951013469642458503
      // 397: lload 2
      // 398: pop2
      // 399: pop2
      // 39a: checkcast net/minecraft/class_2561
      // 39d: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 3a0: pop
      // 3a1: goto 36b
      // 3a4: ldc2_w -2944613863619904923
      // 3a7: lload 2
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: checkcast java/lang/Exception
      // 3ad: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3b0: athrow
      // 3b1: aload 6
      // 3b3: sipush 14860
      // 3b6: ldc2_w 7898268565821995036
      // 3b9: lload 2
      // 3ba: lxor
      // 3bb: pop2
      // 3bc: pop
      // 3bd: ldc_w " %s[x%s]"
      // 3c0: ldc2_w -2951790408957324983
      // 3c3: lload 2
      // 3c4: pop2
      // 3c5: pop2
      // 3c6: checkcast java/lang/String
      // 3c9: bipush 2
      // 3ca: bipush 1
      // 3cb: dup
      // 3cc: pop2
      // 3cd: anewarray 232
      // 3d0: bipush 1
      // 3d1: dup
      // 3d2: pop2
      // 3d3: dup
      // 3d4: bipush 3
      // 3d5: bipush 3
      // 3d6: ixor
      // 3d7: bipush 1
      // 3d8: dup
      // 3d9: pop2
      // 3da: ldc2_w -2952659743502838196
      // 3dd: lload 2
      // 3de: pop2
      // 3df: pop2
      // 3e0: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 3e3: aastore
      // 3e4: dup
      // 3e5: bipush 5
      // 3e6: bipush 2
      // 3e7: ishr
      // 3e8: dup
      // 3e9: dup
      // 3ea: pop2
      // 3eb: iload 12
      // 3ed: ldc2_w -2940850412903645505
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f6: aastore
      // 3f7: ldc2_w -2951728138751720150
      // 3fa: lload 2
      // 3fb: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: ldc2_w -2940669237288407099
      // 403: lload 2
      // 404: pop2
      // 405: pop2
      // 406: checkcast java/lang/String
      // 409: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 40c: aload 8
      // 40e: iload 9
      // 410: aload 1
      // 411: aload 6
      // 413: ldc2_w -2950324392048972344
      // 416: lload 2
      // 417: pop2
      // 418: pop2
      // 419: checkcast net/minecraft/class_2561
      // 41c: invokevirtual org/rusherhack/client/api/events/client/chat/EventAddChat.setChatComponent (Lnet/minecraft/class_2561;)V
      // 41f: ldc2_w -2938890080249209864
      // 422: lload 2
      // 423: pop2
      // 424: pop2
      // 425: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 42a: pop2
      // 42b: aload 7
      // 42d: dup
      // 42e: ldc2_w -2936623288400475614
      // 431: lload 2
      // 432: pop2
      // 433: pop2
      // 434: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 437: pop
      // 438: invokedynamic run (Lorg/rusherhack/client/api/accessors/gui/IMixinChatComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/api/accessors/gui/IMixinChatComponent.invokeRefreshTrimmedMessage ()V, ()V ]
      // 43d: ldc2_w -2944480684911000153
      // 440: lload 2
      // 441: pop2
      // 442: pop2
      // 443: checkcast java/lang/Runnable
      // 446: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 449: return
      // 44a: iinc 9 1
      // 44d: iload 9
      // 44f: goto 0ad
      // 452: return
   }

   private void ň(String var1) {
      long var2 = a ^ 111101651540475L;
      String var5 = var1;
      Module_8131F5 var6 = this;

      try {
         long var8 = -7022269597882457100L;
         var8 = -7009555653186676411L;
         Boolean var7 = (Boolean)var6.ŀ.getValue();
         var8 = -7023216384973685974L;
         if (var7) {
            var8 = -7013101547623099389L;
            ChatUtils.print(var5);
         }
      } catch (NumberFormatException var4) {
         long var10001 = -7013022914725481493L;
         throw a(var4);
      }
   }

   public Module_8131F5() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8131F5.a J
      // 003: ldc2_w 79589884106777
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: dup
      // 00a: dup_x1
      // 00b: sipush 9848
      // 00e: ldc2_w 414792123323624458
      // 011: lload 1
      // 012: lxor
      // 013: pop2
      // 014: pop
      // 015: ldc_w "AntiSpam"
      // 018: sipush 19551
      // 01b: ldc2_w 73384027913963059
      // 01e: lload 1
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc_w "Remove spam from chat"
      // 025: ldc2_w -2353403999445386569
      // 028: lload 1
      // 029: pop2
      // 02a: pop2
      // 02b: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 02e: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 031: new org/rusherhack/core/setting/EnumSetting
      // 034: aload 0
      // 035: dup_x2
      // 036: dup
      // 037: pop2
      // 038: dup
      // 039: sipush 11934
      // 03c: ldc2_w 6214177796352779483
      // 03f: lload 1
      // 040: lxor
      // 041: pop2
      // 042: pop
      // 043: ldc_w "Mode"
      // 046: ldc2_w -2349451083175192283
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast java/lang/String
      // 04f: ldc2_w -2350960078156437302
      // 052: lload 1
      // 053: pop2
      // 054: pop2
      // 055: getstatic org/rusherhack/client/impl/Enum_6239D1.HIDE Lorg/rusherhack/client/impl/Enum_6239D1;
      // 058: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 05b: putfield org/rusherhack/client/impl/Module_8131F5.C Lorg/rusherhack/core/setting/EnumSetting;
      // 05e: new org/rusherhack/core/setting/BooleanSetting
      // 061: aload 0
      // 062: dup
      // 063: pop2
      // 064: dup
      // 065: sipush 9865
      // 068: ldc2_w 2356835461958184191
      // 06b: lload 1
      // 06c: lxor
      // 06d: pop2
      // 06e: pop
      // 06f: ldc_w "Debug"
      // 072: ldc2_w -2354735462127050825
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/String
      // 07b: bipush 3
      // 07c: bipush 2
      // 07d: ishr
      // 07e: bipush 1
      // 07f: dup
      // 080: pop2
      // 081: ldc2_w -2348814257635830915
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 08d: bipush 4
      // 08e: bipush 5
      // 08f: ixor
      // 090: dup
      // 091: dup
      // 092: pop2
      // 093: ldc2_w -2354087882140028808
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/core/setting/BooleanSetting.setHidden (Z)Lorg/rusherhack/core/setting/BooleanSetting;
      // 09c: putfield org/rusherhack/client/impl/Module_8131F5.ŀ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09f: new org/rusherhack/core/setting/StringSetting
      // 0a2: aload 0
      // 0a3: dup
      // 0a4: pop2
      // 0a5: dup
      // 0a6: sipush 30258
      // 0a9: ldc2_w 7736853831324073078
      // 0ac: lload 1
      // 0ad: lxor
      // 0ae: pop2
      // 0af: pop
      // 0b0: ldc_w "Command"
      // 0b3: ldc2_w -2349451083175192283
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast java/lang/String
      // 0bc: sipush 14257
      // 0bf: ldc2_w 6355717228907675074
      // 0c2: lload 1
      // 0c3: lxor
      // 0c4: pop2
      // 0c5: pop
      // 0c6: ldc_w "ignore"
      // 0c9: ldc2_w -2354735462127050825
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/String
      // 0d2: invokespecial org/rusherhack/core/setting/StringSetting.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 0d5: aload 0
      // 0d6: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_8131F5;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_8131F5.lambda$new$0 ()Z, ()Z ]
      // 0db: ldc2_w -2347842612673449220
      // 0de: lload 1
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast java/util/function/BooleanSupplier
      // 0e4: invokevirtual org/rusherhack/core/setting/StringSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/StringSetting;
      // 0e7: putfield org/rusherhack/client/impl/Module_8131F5.փ Lorg/rusherhack/core/setting/StringSetting;
      // 0ea: sipush 22949
      // 0ed: ldc2_w 8288613503328375775
      // 0f0: lload 1
      // 0f1: lxor
      // 0f2: pop2
      // 0f3: pop
      // 0f4: ldc_w "szf}adsy"
      // 0f7: aload 0
      // 0f8: dup_x1
      // 0f9: dup_x2
      // 0fa: sipush 22318
      // 0fd: ldc2_w 2512052493742267728
      // 100: lload 1
      // 101: lxor
      // 102: pop2
      // 103: pop
      // 104: ldc_w "szf}adsy"
      // 107: dup
      // 108: aload 0
      // 109: dup
      // 10a: dup_x2
      // 10b: aload 0
      // 10c: dup
      // 10d: dup_x1
      // 10e: dup2
      // 10f: dup2
      // 110: dup2
      // 111: dup2
      // 112: new org/rusherhack/core/setting/BooleanSetting
      // 115: aload 0
      // 116: dup_x1
      // 117: dup
      // 118: pop2
      // 119: dup
      // 11a: sipush 25873
      // 11d: ldc2_w 1532465007508647798
      // 120: lload 1
      // 121: lxor
      // 122: pop2
      // 123: pop
      // 124: ldc_w "Exclusions"
      // 127: ldc2_w -2349451083175192283
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/String
      // 130: bipush 3
      // 131: bipush 5
      // 132: iand
      // 133: dup
      // 134: dup
      // 135: pop2
      // 136: ldc2_w -2348814257635830915
      // 139: lload 1
      // 13a: pop2
      // 13b: pop2
      // 13c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 142: putfield org/rusherhack/client/impl/Module_8131F5.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 145: new org/rusherhack/core/setting/BooleanSetting
      // 148: aload 0
      // 149: dup_x2
      // 14a: dup
      // 14b: pop2
      // 14c: dup
      // 14d: sipush 639
      // 150: ldc2_w 6700959626311796797
      // 153: lload 1
      // 154: lxor
      // 155: pop2
      // 156: pop
      // 157: ldc_w "Friends"
      // 15a: ldc2_w -2354735462127050825
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast java/lang/String
      // 163: bipush 3
      // 164: bipush 5
      // 165: iand
      // 166: dup
      // 167: dup
      // 168: pop2
      // 169: ldc2_w -2348814257635830915
      // 16c: lload 1
      // 16d: pop2
      // 16e: pop2
      // 16f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 172: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 175: putfield org/rusherhack/client/impl/Module_8131F5.ʷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 178: new org/rusherhack/core/setting/BooleanSetting
      // 17b: aload 0
      // 17c: dup
      // 17d: pop2
      // 17e: dup
      // 17f: sipush 23541
      // 182: ldc2_w 4739058548794053018
      // 185: lload 1
      // 186: lxor
      // 187: pop2
      // 188: pop
      // 189: ldc_w "Whispers"
      // 18c: ldc2_w -2349451083175192283
      // 18f: lload 1
      // 190: pop2
      // 191: pop2
      // 192: checkcast java/lang/String
      // 195: bipush 4
      // 196: bipush 5
      // 197: ixor
      // 198: dup
      // 199: dup
      // 19a: pop2
      // 19b: ldc2_w -2348814257635830915
      // 19e: lload 1
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1a7: putfield org/rusherhack/client/impl/Module_8131F5.Ɔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1aa: new org/rusherhack/core/setting/BooleanSetting
      // 1ad: aload 0
      // 1ae: dup
      // 1af: pop2
      // 1b0: dup
      // 1b1: sipush 26067
      // 1b4: ldc2_w 5832051234640424867
      // 1b7: lload 1
      // 1b8: lxor
      // 1b9: pop2
      // 1ba: pop
      // 1bb: ldc_w "Combine"
      // 1be: ldc2_w -2354735462127050825
      // 1c1: lload 1
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast java/lang/String
      // 1c7: bipush 4
      // 1c8: bipush 5
      // 1c9: ixor
      // 1ca: dup
      // 1cb: dup
      // 1cc: pop2
      // 1cd: ldc2_w -2348814257635830915
      // 1d0: lload 1
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d6: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1d9: putfield org/rusherhack/client/impl/Module_8131F5.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1dc: new org/rusherhack/core/setting/NumberSetting
      // 1df: aload 0
      // 1e0: dup
      // 1e1: pop2
      // 1e2: dup
      // 1e3: sipush 28391
      // 1e6: ldc2_w 2933090804831478921
      // 1e9: lload 1
      // 1ea: lxor
      // 1eb: pop2
      // 1ec: pop
      // 1ed: ldc_w "Depth"
      // 1f0: ldc2_w -2349451083175192283
      // 1f3: lload 1
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: checkcast java/lang/String
      // 1f9: sipush 16480
      // 1fc: ldc2_w 4838413529821706864
      // 1ff: lload 1
      // 200: lxor
      // 201: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_8131F5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: bipush 1
      // 207: dup
      // 208: pop2
      // 209: ldc2_w -2351951225587550509
      // 20c: lload 1
      // 20d: pop2
      // 20e: pop2
      // 20f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 212: bipush 5
      // 213: bipush 2
      // 214: ishr
      // 215: dup
      // 216: dup
      // 217: pop2
      // 218: ldc2_w -2351951225587550509
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 221: sipush 4190
      // 224: ldc2_w 906075176496605770
      // 227: lload 1
      // 228: lxor
      // 229: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_8131F5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: bipush 1
      // 22f: dup
      // 230: pop2
      // 231: ldc2_w -2351951225587550509
      // 234: lload 1
      // 235: pop2
      // 236: pop2
      // 237: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23a: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 23d: putfield org/rusherhack/client/impl/Module_8131F5.ũ Lorg/rusherhack/core/setting/NumberSetting;
      // 240: new org/rusherhack/core/setting/BooleanSetting
      // 243: aload 0
      // 244: dup
      // 245: pop2
      // 246: dup
      // 247: sipush 5404
      // 24a: ldc2_w 6991333145478209393
      // 24d: lload 1
      // 24e: lxor
      // 24f: pop2
      // 250: pop
      // 251: ldc_w "Frequency"
      // 254: ldc2_w -2354735462127050825
      // 257: lload 1
      // 258: pop2
      // 259: pop2
      // 25a: checkcast java/lang/String
      // 25d: bipush 3
      // 25e: bipush 2
      // 25f: ishr
      // 260: bipush 1
      // 261: dup
      // 262: pop2
      // 263: ldc2_w -2348814257635830915
      // 266: lload 1
      // 267: pop2
      // 268: pop2
      // 269: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 26c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 26f: putfield org/rusherhack/client/impl/Module_8131F5.ô Lorg/rusherhack/core/setting/BooleanSetting;
      // 272: new org/rusherhack/core/setting/NumberSetting
      // 275: aload 0
      // 276: dup
      // 277: pop2
      // 278: dup
      // 279: sipush 21154
      // 27c: ldc2_w 5597797493735774423
      // 27f: lload 1
      // 280: lxor
      // 281: pop2
      // 282: pop
      // 283: ldc_w "Messages"
      // 286: ldc2_w -2349451083175192283
      // 289: lload 1
      // 28a: pop2
      // 28b: pop2
      // 28c: checkcast java/lang/String
      // 28f: bipush 5
      // 290: bipush 1
      // 291: dup
      // 292: pop2
      // 293: ldc2_w -2351951225587550509
      // 296: lload 1
      // 297: pop2
      // 298: pop2
      // 299: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29c: bipush 3
      // 29d: bipush 1
      // 29e: ishr
      // 29f: dup
      // 2a0: dup
      // 2a1: pop2
      // 2a2: ldc2_w -2351951225587550509
      // 2a5: lload 1
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ab: sipush 29946
      // 2ae: ldc2_w 5868607528435437288
      // 2b1: lload 1
      // 2b2: lxor
      // 2b3: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_8131F5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: bipush 1
      // 2b9: dup
      // 2ba: pop2
      // 2bb: ldc2_w -2351951225587550509
      // 2be: lload 1
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c4: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 2c7: putfield org/rusherhack/client/impl/Module_8131F5.Ϭ Lorg/rusherhack/core/setting/NumberSetting;
      // 2ca: new org/rusherhack/core/setting/NumberSetting
      // 2cd: aload 0
      // 2ce: dup
      // 2cf: pop2
      // 2d0: dup
      // 2d1: sipush 8295
      // 2d4: ldc2_w 4885619946910820879
      // 2d7: lload 1
      // 2d8: lxor
      // 2d9: pop2
      // 2da: pop
      // 2db: ldc_w "Time"
      // 2de: ldc2_w -2354735462127050825
      // 2e1: lload 1
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: checkcast java/lang/String
      // 2e7: sipush 8994
      // 2ea: ldc2_w 1694847459856202950
      // 2ed: lload 1
      // 2ee: lxor
      // 2ef: invokedynamic u (IJ)J bsm=org/rusherhack/client/impl/Module_8131F5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ldc2_w -2351406289867425518
      // 2f7: lload 1
      // 2f8: pop2
      // 2f9: pop2
      // 2fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2fd: lconst_1
      // 2fe: ldc2_w -2351406289867425518
      // 301: lload 1
      // 302: pop2
      // 303: pop2
      // 304: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 307: sipush 18557
      // 30a: ldc2_w 7779573116055738264
      // 30d: lload 1
      // 30e: lxor
      // 30f: invokedynamic u (IJ)J bsm=org/rusherhack/client/impl/Module_8131F5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: ldc2_w -2351406289867425518
      // 317: lload 1
      // 318: pop2
      // 319: pop2
      // 31a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31d: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 320: putfield org/rusherhack/client/impl/Module_8131F5.Ӯ Lorg/rusherhack/core/setting/NumberSetting;
      // 323: new org/rusherhack/core/setting/BooleanSetting
      // 326: aload 0
      // 327: dup
      // 328: pop2
      // 329: dup
      // 32a: sipush 7591
      // 32d: ldc2_w 8088386807160674278
      // 330: lload 1
      // 331: lxor
      // 332: pop2
      // 333: pop
      // 334: ldc_w "Blacklist"
      // 337: ldc2_w -2349451083175192283
      // 33a: lload 1
      // 33b: pop2
      // 33c: pop2
      // 33d: checkcast java/lang/String
      // 340: bipush 2
      // 341: bipush 5
      // 342: iand
      // 343: bipush 1
      // 344: dup
      // 345: pop2
      // 346: ldc2_w -2348814257635830915
      // 349: lload 1
      // 34a: pop2
      // 34b: pop2
      // 34c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 34f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 352: putfield org/rusherhack/client/impl/Module_8131F5.Ĉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 355: new org/rusherhack/core/setting/BooleanSetting
      // 358: aload 0
      // 359: dup
      // 35a: pop2
      // 35b: dup
      // 35c: sipush 27562
      // 35f: ldc2_w 1793355446401491392
      // 362: lload 1
      // 363: lxor
      // 364: pop2
      // 365: pop
      // 366: ldc_w "Words"
      // 369: ldc2_w -2354735462127050825
      // 36c: lload 1
      // 36d: pop2
      // 36e: pop2
      // 36f: checkcast java/lang/String
      // 372: bipush 4
      // 373: bipush 5
      // 374: ixor
      // 375: dup
      // 376: dup
      // 377: pop2
      // 378: ldc2_w -2348814257635830915
      // 37b: lload 1
      // 37c: pop2
      // 37d: pop2
      // 37e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 381: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 384: putfield org/rusherhack/client/impl/Module_8131F5.X Lorg/rusherhack/core/setting/BooleanSetting;
      // 387: new org/rusherhack/core/setting/BooleanSetting
      // 38a: aload 0
      // 38b: dup
      // 38c: pop2
      // 38d: dup
      // 38e: sipush 23193
      // 391: ldc2_w 7659833276882768127
      // 394: lload 1
      // 395: lxor
      // 396: pop2
      // 397: pop
      // 398: ldc_w "Regex"
      // 39b: ldc2_w -2349451083175192283
      // 39e: lload 1
      // 39f: pop2
      // 3a0: pop2
      // 3a1: checkcast java/lang/String
      // 3a4: bipush 5
      // 3a5: bipush 2
      // 3a6: ishr
      // 3a7: dup
      // 3a8: dup
      // 3a9: pop2
      // 3aa: ldc2_w -2348814257635830915
      // 3ad: lload 1
      // 3ae: pop2
      // 3af: pop2
      // 3b0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3b3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 3b6: putfield org/rusherhack/client/impl/Module_8131F5.ŭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3b9: new java/util/HashMap
      // 3bc: aload 0
      // 3bd: dup
      // 3be: pop2
      // 3bf: dup
      // 3c0: invokespecial java/util/HashMap.<init> ()V
      // 3c3: putfield org/rusherhack/client/impl/Module_8131F5.ş Ljava/util/HashMap;
      // 3c6: new org/rusherhack/client/impl/C_4D076D
      // 3c9: aload 0
      // 3ca: dup
      // 3cb: pop2
      // 3cc: dup
      // 3cd: invokespecial org/rusherhack/client/impl/C_4D076D.<init> ()V
      // 3d0: putfield org/rusherhack/client/impl/Module_8131F5.ѡ Lorg/rusherhack/client/impl/C_4D076D;
      // 3d3: new org/rusherhack/client/impl/C_4D076D
      // 3d6: aload 0
      // 3d7: dup
      // 3d8: pop2
      // 3d9: dup
      // 3da: invokespecial org/rusherhack/client/impl/C_4D076D.<init> ()V
      // 3dd: putfield org/rusherhack/client/impl/Module_8131F5.Ö Lorg/rusherhack/client/impl/C_4D076D;
      // 3e0: new org/rusherhack/client/impl/C_4D076D
      // 3e3: aload 0
      // 3e4: dup
      // 3e5: pop2
      // 3e6: dup
      // 3e7: invokespecial org/rusherhack/client/impl/C_4D076D.<init> ()V
      // 3ea: putfield org/rusherhack/client/impl/Module_8131F5.є Lorg/rusherhack/client/impl/C_4D076D;
      // 3ed: ldc2_w -2354735462127050825
      // 3f0: lload 1
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: checkcast java/lang/String
      // 3f6: sipush 12794
      // 3f9: ldc2_w 3860405308158360461
      // 3fc: lload 1
      // 3fd: lxor
      // 3fe: pop2
      // 3ff: pop
      // 400: ldc_w "-?++=4!(&4"
      // 403: ldc2_w -2349451083175192283
      // 406: lload 1
      // 407: pop2
      // 408: pop2
      // 409: checkcast java/lang/String
      // 40c: ldc2_w -2352389984222801039
      // 40f: lload 1
      // 410: pop2
      // 411: pop2
      // 412: checkcast java/lang/String
      // 415: checkcast java/lang/String
      // 418: invokestatic org/rusherhack/client/api/config/TextConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/TextConfiguration;
      // 41b: ldc2_w -2350890989985644120
      // 41e: lload 1
      // 41f: pop2
      // 420: pop2
      // 421: invokevirtual org/rusherhack/client/api/config/TextConfiguration.allowNewLines ()Lorg/rusherhack/client/api/config/TextConfiguration;
      // 424: putfield org/rusherhack/client/impl/Module_8131F5.ҕ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 427: ldc2_w -2354735462127050825
      // 42a: lload 1
      // 42b: pop2
      // 42c: pop2
      // 42d: checkcast java/lang/String
      // 430: sipush 23886
      // 433: ldc2_w 7933359036181993230
      // 436: lload 1
      // 437: lxor
      // 438: pop2
      // 439: pop
      // 43a: ldc_w "0'5,%$&+,$.;3"
      // 43d: ldc2_w -2349451083175192283
      // 440: lload 1
      // 441: pop2
      // 442: pop2
      // 443: checkcast java/lang/String
      // 446: ldc2_w -2352389984222801039
      // 449: lload 1
      // 44a: pop2
      // 44b: pop2
      // 44c: checkcast java/lang/String
      // 44f: checkcast java/lang/String
      // 452: invokestatic org/rusherhack/client/api/config/TextConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/TextConfiguration;
      // 455: ldc2_w -2350890989985644120
      // 458: lload 1
      // 459: pop2
      // 45a: pop2
      // 45b: invokevirtual org/rusherhack/client/api/config/TextConfiguration.allowNewLines ()Lorg/rusherhack/client/api/config/TextConfiguration;
      // 45e: putfield org/rusherhack/client/impl/Module_8131F5.Ī Lorg/rusherhack/client/api/config/TextConfiguration;
      // 461: ldc2_w -2354735462127050825
      // 464: lload 1
      // 465: pop2
      // 466: pop2
      // 467: checkcast java/lang/String
      // 46a: sipush 8623
      // 46d: ldc2_w 2466584080226724844
      // 470: lload 1
      // 471: lxor
      // 472: pop2
      // 473: pop
      // 474: ldc_w ":\"/\"0%$&+,$.;3"
      // 477: ldc2_w -2349451083175192283
      // 47a: lload 1
      // 47b: pop2
      // 47c: pop2
      // 47d: checkcast java/lang/String
      // 480: ldc2_w -2352389984222801039
      // 483: lload 1
      // 484: pop2
      // 485: pop2
      // 486: checkcast java/lang/String
      // 489: checkcast java/lang/String
      // 48c: invokestatic org/rusherhack/client/api/config/TextConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/TextConfiguration;
      // 48f: ldc2_w -2350890989985644120
      // 492: lload 1
      // 493: pop2
      // 494: pop2
      // 495: invokevirtual org/rusherhack/client/api/config/TextConfiguration.allowNewLines ()Lorg/rusherhack/client/api/config/TextConfiguration;
      // 498: putfield org/rusherhack/client/impl/Module_8131F5.ѽ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 49b: ldc2_w -2351595476913142482
      // 49e: lload 1
      // 49f: pop2
      // 4a0: pop2
      // 4a1: getfield org/rusherhack/client/impl/Module_8131F5.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4a4: bipush 5
      // 4a5: bipush 2
      // 4a6: ishr
      // 4a7: dup
      // 4a8: dup
      // 4a9: pop2
      // 4aa: anewarray 147
      // 4ad: bipush 1
      // 4ae: dup
      // 4af: pop2
      // 4b0: dup
      // 4b1: bipush 3
      // 4b2: bipush 2
      // 4b3: ishr
      // 4b4: bipush 1
      // 4b5: dup
      // 4b6: pop2
      // 4b7: aload 0
      // 4b8: ldc2_w -2353174652704349391
      // 4bb: lload 1
      // 4bc: pop2
      // 4bd: pop2
      // 4be: getfield org/rusherhack/client/impl/Module_8131F5.ʷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4c1: aastore
      // 4c2: ldc2_w -2347746970466839964
      // 4c5: lload 1
      // 4c6: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: aload 0
      // 4cc: ldc2_w -2350580840008661992
      // 4cf: lload 1
      // 4d0: pop2
      // 4d1: pop2
      // 4d2: getfield org/rusherhack/client/impl/Module_8131F5.ô Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d5: bipush 2
      // 4d6: bipush 1
      // 4d7: dup
      // 4d8: pop2
      // 4d9: anewarray 147
      // 4dc: bipush 1
      // 4dd: dup
      // 4de: pop2
      // 4df: dup
      // 4e0: bipush 3
      // 4e1: bipush 2
      // 4e2: ishr
      // 4e3: bipush 1
      // 4e4: dup
      // 4e5: pop2
      // 4e6: aload 0
      // 4e7: ldc2_w -2354010303617039244
      // 4ea: lload 1
      // 4eb: pop2
      // 4ec: pop2
      // 4ed: getfield org/rusherhack/client/impl/Module_8131F5.Ϭ Lorg/rusherhack/core/setting/NumberSetting;
      // 4f0: aastore
      // 4f1: dup
      // 4f2: bipush 5
      // 4f3: bipush 2
      // 4f4: ishr
      // 4f5: dup
      // 4f6: dup
      // 4f7: pop2
      // 4f8: aload 0
      // 4f9: ldc2_w -2355343642592238385
      // 4fc: lload 1
      // 4fd: pop2
      // 4fe: pop2
      // 4ff: getfield org/rusherhack/client/impl/Module_8131F5.Ӯ Lorg/rusherhack/core/setting/NumberSetting;
      // 502: aastore
      // 503: ldc2_w -2347746970466839964
      // 506: lload 1
      // 507: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: aload 0
      // 50d: ldc2_w -2348263233945445918
      // 510: lload 1
      // 511: pop2
      // 512: pop2
      // 513: getfield org/rusherhack/client/impl/Module_8131F5.Ĉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 516: bipush 2
      // 517: bipush 1
      // 518: dup
      // 519: pop2
      // 51a: anewarray 147
      // 51d: bipush 1
      // 51e: dup
      // 51f: pop2
      // 520: dup
      // 521: bipush 3
      // 522: bipush 2
      // 523: ishr
      // 524: bipush 1
      // 525: dup
      // 526: pop2
      // 527: aload 0
      // 528: ldc2_w -2347557698707319313
      // 52b: lload 1
      // 52c: pop2
      // 52d: pop2
      // 52e: getfield org/rusherhack/client/impl/Module_8131F5.X Lorg/rusherhack/core/setting/BooleanSetting;
      // 531: aastore
      // 532: dup
      // 533: bipush 3
      // 534: bipush 1
      // 535: ishr
      // 536: dup
      // 537: dup
      // 538: pop2
      // 539: aload 0
      // 53a: ldc2_w -2347677431185354043
      // 53d: lload 1
      // 53e: pop2
      // 53f: pop2
      // 540: getfield org/rusherhack/client/impl/Module_8131F5.ŭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 543: aastore
      // 544: ldc2_w -2347746970466839964
      // 547: lload 1
      // 548: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: ldc2_w -2353569800682746712
      // 550: lload 1
      // 551: pop2
      // 552: pop2
      // 553: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 556: aload 0
      // 557: ldc2_w -2347573295613052947
      // 55a: lload 1
      // 55b: pop2
      // 55c: pop2
      // 55d: getfield org/rusherhack/client/impl/Module_8131F5.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 560: bipush 3
      // 561: bipush 1
      // 562: ishr
      // 563: dup
      // 564: dup
      // 565: pop2
      // 566: anewarray 147
      // 569: bipush 1
      // 56a: dup
      // 56b: pop2
      // 56c: dup
      // 56d: bipush 2
      // 56e: bipush 5
      // 56f: iand
      // 570: bipush 1
      // 571: dup
      // 572: pop2
      // 573: aload 0
      // 574: ldc2_w -2352062259952103141
      // 577: lload 1
      // 578: pop2
      // 579: pop2
      // 57a: getfield org/rusherhack/client/impl/Module_8131F5.ũ Lorg/rusherhack/core/setting/NumberSetting;
      // 57d: aastore
      // 57e: ldc2_w -2347746970466839964
      // 581: lload 1
      // 582: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 587: astore 3
      // 588: aload 0
      // 589: sipush 29675
      // 58c: ldc2_w 7508153910397225464
      // 58f: lload 1
      // 590: lxor
      // 591: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_8131F5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: bipush 1
      // 597: dup
      // 598: pop2
      // 599: anewarray 147
      // 59c: bipush 1
      // 59d: dup
      // 59e: pop2
      // 59f: dup
      // 5a0: bipush 3
      // 5a1: bipush 2
      // 5a2: ishr
      // 5a3: bipush 1
      // 5a4: dup
      // 5a5: pop2
      // 5a6: aload 0
      // 5a7: ldc2_w -2349192745515925564
      // 5aa: lload 1
      // 5ab: pop2
      // 5ac: pop2
      // 5ad: getfield org/rusherhack/client/impl/Module_8131F5.C Lorg/rusherhack/core/setting/EnumSetting;
      // 5b0: aastore
      // 5b1: dup
      // 5b2: bipush 2
      // 5b3: bipush 3
      // 5b4: ixor
      // 5b5: dup
      // 5b6: dup
      // 5b7: pop2
      // 5b8: aload 0
      // 5b9: ldc2_w -2348118781579189738
      // 5bc: lload 1
      // 5bd: pop2
      // 5be: pop2
      // 5bf: getfield org/rusherhack/client/impl/Module_8131F5.ŀ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5c2: aastore
      // 5c3: dup
      // 5c4: bipush 2
      // 5c5: bipush 1
      // 5c6: dup
      // 5c7: pop2
      // 5c8: aload 0
      // 5c9: ldc2_w -2355270366005377119
      // 5cc: lload 1
      // 5cd: pop2
      // 5ce: pop2
      // 5cf: getfield org/rusherhack/client/impl/Module_8131F5.փ Lorg/rusherhack/core/setting/StringSetting;
      // 5d2: aastore
      // 5d3: dup
      // 5d4: bipush 3
      // 5d5: bipush 1
      // 5d6: dup
      // 5d7: pop2
      // 5d8: aload 0
      // 5d9: ldc2_w -2351595476913142482
      // 5dc: lload 1
      // 5dd: pop2
      // 5de: pop2
      // 5df: getfield org/rusherhack/client/impl/Module_8131F5.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5e2: aastore
      // 5e3: dup
      // 5e4: bipush 4
      // 5e5: bipush 1
      // 5e6: dup
      // 5e7: pop2
      // 5e8: aload 0
      // 5e9: ldc2_w -2350149561950318048
      // 5ec: lload 1
      // 5ed: pop2
      // 5ee: pop2
      // 5ef: getfield org/rusherhack/client/impl/Module_8131F5.Ɔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5f2: aastore
      // 5f3: dup
      // 5f4: bipush 5
      // 5f5: bipush 1
      // 5f6: dup
      // 5f7: pop2
      // 5f8: aload 0
      // 5f9: ldc2_w -2347573295613052947
      // 5fc: lload 1
      // 5fd: pop2
      // 5fe: pop2
      // 5ff: getfield org/rusherhack/client/impl/Module_8131F5.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 602: aastore
      // 603: dup
      // 604: sipush 24450
      // 607: ldc2_w 6909457274060924311
      // 60a: lload 1
      // 60b: lxor
      // 60c: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_8131F5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: bipush 1
      // 612: dup
      // 613: pop2
      // 614: aload 0
      // 615: ldc2_w -2350580840008661992
      // 618: lload 1
      // 619: pop2
      // 61a: pop2
      // 61b: getfield org/rusherhack/client/impl/Module_8131F5.ô Lorg/rusherhack/core/setting/BooleanSetting;
      // 61e: aastore
      // 61f: dup
      // 620: sipush 23612
      // 623: ldc2_w 7032613716293379629
      // 626: lload 1
      // 627: lxor
      // 628: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_8131F5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: bipush 1
      // 62e: dup
      // 62f: pop2
      // 630: aload 0
      // 631: ldc2_w -2348263233945445918
      // 634: lload 1
      // 635: pop2
      // 636: pop2
      // 637: getfield org/rusherhack/client/impl/Module_8131F5.Ĉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 63a: aastore
      // 63b: ldc2_w -2350467635308973774
      // 63e: lload 1
      // 63f: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 644: aload 0
      // 645: ldc2_w -2351203198266022896
      // 648: lload 1
      // 649: pop2
      // 64a: pop2
      // 64b: getfield org/rusherhack/client/impl/Module_8131F5.ѡ Lorg/rusherhack/client/impl/C_4D076D;
      // 64e: ldc2_w -2347313565384372038
      // 651: lload 1
      // 652: pop2
      // 653: pop2
      // 654: getfield org/rusherhack/client/impl/C_4D076D.յ Ljava/util/List;
      // 657: bipush 4
      // 658: bipush 1
      // 659: dup
      // 65a: pop2
      // 65b: anewarray 77
      // 65e: bipush 1
      // 65f: dup
      // 660: pop2
      // 661: dup
      // 662: bipush 3
      // 663: bipush 3
      // 664: ixor
      // 665: bipush 1
      // 666: dup
      // 667: pop2
      // 668: sipush 6448
      // 66b: ldc2_w 5769619679737516880
      // 66e: lload 1
      // 66f: lxor
      // 670: pop2
      // 671: pop
      // 672: ldc_w "John200410"
      // 675: ldc2_w -2354735462127050825
      // 678: lload 1
      // 679: pop2
      // 67a: pop2
      // 67b: checkcast java/lang/String
      // 67e: aastore
      // 67f: dup
      // 680: bipush 3
      // 681: bipush 1
      // 682: ishr
      // 683: dup
      // 684: dup
      // 685: pop2
      // 686: sipush 13288
      // 689: ldc2_w 6604584227470326153
      // 68c: lload 1
      // 68d: lxor
      // 68e: pop2
      // 68f: pop
      // 690: ldc_w "RusherB0T"
      // 693: ldc2_w -2349451083175192283
      // 696: lload 1
      // 697: pop2
      // 698: pop2
      // 699: checkcast java/lang/String
      // 69c: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 69f: aastore
      // 6a0: dup
      // 6a1: bipush 2
      // 6a2: bipush 1
      // 6a3: dup
      // 6a4: pop2
      // 6a5: sipush 8022
      // 6a8: ldc2_w 7769127750962746685
      // 6ab: lload 1
      // 6ac: lxor
      // 6ad: pop2
      // 6ae: pop
      // 6af: ldc_w "LolRiTTeRBot"
      // 6b2: ldc2_w -2354735462127050825
      // 6b5: lload 1
      // 6b6: pop2
      // 6b7: pop2
      // 6b8: checkcast java/lang/String
      // 6bb: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 6be: aastore
      // 6bf: dup
      // 6c0: bipush 3
      // 6c1: bipush 1
      // 6c2: dup
      // 6c3: pop2
      // 6c4: sipush 28044
      // 6c7: ldc2_w 302098842036266981
      // 6ca: lload 1
      // 6cb: lxor
      // 6cc: pop2
      // 6cd: pop
      // 6ce: ldc_w "20v"
      // 6d1: ldc2_w -2349451083175192283
      // 6d4: lload 1
      // 6d5: pop2
      // 6d6: pop2
      // 6d7: checkcast java/lang/String
      // 6da: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 6dd: aastore
      // 6de: ldc2_w -2353741867261974831
      // 6e1: lload 1
      // 6e2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_8131F5.m (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: ldc2_w -2352573032102256008
      // 6ea: lload 1
      // 6eb: pop2
      // 6ec: pop2
      // 6ed: checkcast java/util/Collection
      // 6f0: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 6f5: pop
      // 6f6: aload 0
      // 6f7: dup
      // 6f8: ldc2_w -2348597094183438059
      // 6fb: lload 1
      // 6fc: pop2
      // 6fd: pop2
      // 6fe: getfield org/rusherhack/client/impl/Module_8131F5.ҕ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 701: ldc2_w -2355229193791369600
      // 704: lload 1
      // 705: pop2
      // 706: pop2
      // 707: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 70a: ldc2_w -2353627596235962865
      // 70d: lload 1
      // 70e: pop2
      // 70f: pop2
      // 710: invokevirtual java/io/File.exists ()Z
      // 713: aload 3
      // 714: ifnonnull 7c4
      // 717: ifeq 7b0
      // 71a: goto 72a
      // 71d: ldc2_w -2355785327443922423
      // 720: lload 1
      // 721: pop2
      // 722: pop2
      // 723: checkcast java/lang/Exception
      // 726: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 729: athrow
      // 72a: aload 0
      // 72b: ldc2_w -2350754218086725710
      // 72e: lload 1
      // 72f: pop2
      // 730: pop2
      // 731: getfield org/rusherhack/client/impl/Module_8131F5.Ī Lorg/rusherhack/client/api/config/TextConfiguration;
      // 734: ldc2_w -2355229193791369600
      // 737: lload 1
      // 738: pop2
      // 739: pop2
      // 73a: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 73d: ldc2_w -2353627596235962865
      // 740: lload 1
      // 741: pop2
      // 742: pop2
      // 743: invokevirtual java/io/File.exists ()Z
      // 746: aload 3
      // 747: ifnonnull 7c4
      // 74a: goto 75a
      // 74d: ldc2_w -2355785327443922423
      // 750: lload 1
      // 751: pop2
      // 752: pop2
      // 753: checkcast java/lang/Exception
      // 756: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 759: athrow
      // 75a: ifeq 7b0
      // 75d: goto 76d
      // 760: ldc2_w -2355785327443922423
      // 763: lload 1
      // 764: pop2
      // 765: pop2
      // 766: checkcast java/lang/Exception
      // 769: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 76c: athrow
      // 76d: aload 0
      // 76e: ldc2_w -2354649533078462850
      // 771: lload 1
      // 772: pop2
      // 773: pop2
      // 774: getfield org/rusherhack/client/impl/Module_8131F5.ѽ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 777: ldc2_w -2355229193791369600
      // 77a: lload 1
      // 77b: pop2
      // 77c: pop2
      // 77d: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 780: ldc2_w -2353627596235962865
      // 783: lload 1
      // 784: pop2
      // 785: pop2
      // 786: invokevirtual java/io/File.exists ()Z
      // 789: aload 3
      // 78a: ifnonnull 7c8
      // 78d: goto 79d
      // 790: ldc2_w -2355785327443922423
      // 793: lload 1
      // 794: pop2
      // 795: pop2
      // 796: checkcast java/lang/Exception
      // 799: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 79c: athrow
      // 79d: ifne 7c7
      // 7a0: goto 7b0
      // 7a3: ldc2_w -2355785327443922423
      // 7a6: lload 1
      // 7a7: pop2
      // 7a8: pop2
      // 7a9: checkcast java/lang/Exception
      // 7ac: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7af: athrow
      // 7b0: bipush 1
      // 7b1: dup
      // 7b2: dup
      // 7b3: pop2
      // 7b4: goto 7c4
      // 7b7: ldc2_w -2355785327443922423
      // 7ba: lload 1
      // 7bb: pop2
      // 7bc: pop2
      // 7bd: checkcast java/lang/Exception
      // 7c0: invokestatic org/rusherhack/client/impl/Module_8131F5.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7c3: athrow
      // 7c4: goto 7cb
      // 7c7: bipush 0
      // 7c8: bipush 1
      // 7c9: dup
      // 7ca: pop2
      // 7cb: ldc2_w -2348151553037230439
      // 7ce: lload 1
      // 7cf: pop2
      // 7d0: pop2
      // 7d1: invokevirtual org/rusherhack/client/impl/Module_8131F5.ω (Z)V
      // 7d4: return
   }

   static {
      b();
      long var22 = a ^ 68320478378144L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)((int)(var22 << var25 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[41];
      int var29 = 0;
      String var28 = "[×\u0092$2\u0095Î»¦\\<\u0015\u0081\u000b'A\u0010Üèõ¹zj\u0004\u0010ãYì;ç`\u001eH4ÄO¥\u007f7\u0013z@Àç\u00156%ä²O\u001a\u0014\u0017\u0017í\u008e«-\u001c\u0004ªZ\u007f«^ï¡ª§D\u00121\u000b\u001dÁ¼CyA\u0087_âÂ\u0087¾s\u0085d®¼¢\u008f¸\u0002Ú-ãèt$®áô6¿\u0018(íOi1(\r ZFOÕ\u0001ýòLØ\u009dÜD\u0089à\u0007}¯äu(pà!µ\u0005ð\u0088q?§\u0092òF\u0010ä\u0013u\u008d ÞIç+ñ\fD84ô¯\u0010Vâ2éº^îà3\u0015xt\u0018\u0006^\u0095 êg2\u0093\u009eM\u008chúB\u0096Ï6µfý/£õ>\u00886K,+?éÇN\u009f_Þ\u0018÷\u009dÄ\u0015l\u0017²y\u008a2uçÔ±\u0088Ù2\u0095\u0012âùw8Ä\u0018\u0093 \u0090wçz³\u0005#\u0007¹¹\u009bReª)·Hº\u0000z\u0095E\u0010õ|\u0084\u0081\u008fò¨=m2°\u0014\u0084\u009dÎ\u0007 \u0086IiL \u0012®Q®ÌÑ\u00064ÛÂÕÆ\u0081e ?UCMíÑx@¾4ÙÜ(á\f\u00954þý \u0082Ð\fÔ]\u0013\u0093\u000b\u0018ÿñÓ\fné\u001d\u0087ç¹\u0084øc\u008dF\u009fß\u00172îï'L× \u001d\u009f\u001d\u0081~w~ìgp5<\u0003s¯\u0082\u0003\u0014\u0095 ²\u0086â\u0084\u0099\u001eÜ\u0014ü+\u008eu\u0010PGA|Ü\u0099\u0000/S\u0088\u001cO£8<\u0083\u0010\u0017/GM\u0012ø3ð]Î*ÆÞä\u00adK\u0010Ô÷ÐÚÆ~ß\u001aùøþ\u000fät]¢ 2!\u0098p\u008aI³ÉËMR\u0015\u0019ù±\r\u0081=Z\u0090x#üL«\u0081 19ê\rµ\u0010su§\u0099ÅOõx\u000e¯Ïþ¹«Øm 7¿2JÜ\u008eÝ©`,5®Æe½dpdr\u0092¦® \u0016ï>ÄA\u0089\"·l0·fF¨\u0084÷E\u00ad\fai±¯Òå\u007f\u0015GA\u009a!½¤Éù\fi¥éacQ+³×®BÜ`×\u0012\u009f3\u0085bzÇ£\u0010p(5¼òý|/ó©\u0015uï\u0094Sé\u0018µ`Y.\u001b\u0081ûo1L\u00107Bµ»\u0086.R°Uîè\u0080m(¤Þ¿²Ô_x¼%å¾l\u008dâ÷üÊ\u0094\t±\u001a{Ps\u0015Ëå4¹ód\u0099\u0007g§æí~\u0003ò\u0010¹\u0085n2åEb¡\"é¿@g\u008c\u008d\u00ad\u0018!\u008bf\u0000z)nL\u0018\u0093-\\L\u0082\u0010SA\u0090ótl%\fÙ 7ÓAÙ\b¡ \u0007\u001fÌ84\u0016\u0015Ä\u0086\u0099Ò\u009e«¨Ð&\u0080È\u009d\u0005O\u008eè7\u0019\u0010`¡5Á¡-Abþ\u0081¬:h\u001dÖÍ\u0018Æm?4,\u009dÒ\tùå\u0014¿\f\u0010Gq\u000fÜ¢U\u0080\u001f¶ì\u0018\u0015U=\u0014\u001ab÷Ê±\u0019!¬Ê\u0012[\u009dÙÇä\u0016Oþ(\u007f L\u0093gt?\u000f\u008e\bo)f\u001dh«Ì\u000bwyq\u0007$ËdÒPß\"\u009cvh\u0080Î(\u0099\ràÍ+À}p]ø\u0086m±\u0006Ògô\u0006D\u008fv\u001b¨p0C\t[5/Tðþ}Éë\"|ÅU\u0010o\u009fÀ\nã\u0006Æh\u0091Ù\u0088´ê '¸@\u0004`\u0081Øîjí¬\u001e¾j)\u008b\u00174QÄËógçÆÚ\b\u008clÄÒ%v\u0016\u009fT\u0012\u008a\u009an\\\u0090\u0007ÐïQRo5]xKòÒ]ðª)jÛ) £°]\u008e\u009b8ì\u0010Ò\"µ'\u009bT\u00807Å\u0087\u0080oètÅ¿6tY\u0095l%*/WÑ,N\u0005Ô\u0084ô`o\u0001÷\"qúØR\u008cÓäØíÁ\u0004p³\u0081\u0088\u0098\u001a\u0010ûYY;ðOÃô\u0086Y\u0086\u00adÄ\u000b\u0002\u0002\u0010Ö½{P.Á3ð\u0001H6ñjqÁ\u009b \u0084\u0012íeúÅ\u0019å\u0011W\u0000Ú.G\u0004É¯\b\u0015\u0006ö\u009c¹\u0005F\u009ak\u0096jbÙG Ý\u0091ÐTè\u0083àz\u0081\u0019´ýú{xä\u009f\u008a\u0017îEô]\u009e'`Q3ñÇ\u0098® \u008f\u0013E3l½fÑæ\rÔªÖ\u0080Gf7\n\u008a£z`\u0084\u00822Ø\u0082ï\u0099°x\u0006";
      int var30 = "[×\u0092$2\u0095Î»¦\\<\u0015\u0081\u000b'A\u0010Üèõ¹zj\u0004\u0010ãYì;ç`\u001eH4ÄO¥\u007f7\u0013z@Àç\u00156%ä²O\u001a\u0014\u0017\u0017í\u008e«-\u001c\u0004ªZ\u007f«^ï¡ª§D\u00121\u000b\u001dÁ¼CyA\u0087_âÂ\u0087¾s\u0085d®¼¢\u008f¸\u0002Ú-ãèt$®áô6¿\u0018(íOi1(\r ZFOÕ\u0001ýòLØ\u009dÜD\u0089à\u0007}¯äu(pà!µ\u0005ð\u0088q?§\u0092òF\u0010ä\u0013u\u008d ÞIç+ñ\fD84ô¯\u0010Vâ2éº^îà3\u0015xt\u0018\u0006^\u0095 êg2\u0093\u009eM\u008chúB\u0096Ï6µfý/£õ>\u00886K,+?éÇN\u009f_Þ\u0018÷\u009dÄ\u0015l\u0017²y\u008a2uçÔ±\u0088Ù2\u0095\u0012âùw8Ä\u0018\u0093 \u0090wçz³\u0005#\u0007¹¹\u009bReª)·Hº\u0000z\u0095E\u0010õ|\u0084\u0081\u008fò¨=m2°\u0014\u0084\u009dÎ\u0007 \u0086IiL \u0012®Q®ÌÑ\u00064ÛÂÕÆ\u0081e ?UCMíÑx@¾4ÙÜ(á\f\u00954þý \u0082Ð\fÔ]\u0013\u0093\u000b\u0018ÿñÓ\fné\u001d\u0087ç¹\u0084øc\u008dF\u009fß\u00172îï'L× \u001d\u009f\u001d\u0081~w~ìgp5<\u0003s¯\u0082\u0003\u0014\u0095 ²\u0086â\u0084\u0099\u001eÜ\u0014ü+\u008eu\u0010PGA|Ü\u0099\u0000/S\u0088\u001cO£8<\u0083\u0010\u0017/GM\u0012ø3ð]Î*ÆÞä\u00adK\u0010Ô÷ÐÚÆ~ß\u001aùøþ\u000fät]¢ 2!\u0098p\u008aI³ÉËMR\u0015\u0019ù±\r\u0081=Z\u0090x#üL«\u0081 19ê\rµ\u0010su§\u0099ÅOõx\u000e¯Ïþ¹«Øm 7¿2JÜ\u008eÝ©`,5®Æe½dpdr\u0092¦® \u0016ï>ÄA\u0089\"·l0·fF¨\u0084÷E\u00ad\fai±¯Òå\u007f\u0015GA\u009a!½¤Éù\fi¥éacQ+³×®BÜ`×\u0012\u009f3\u0085bzÇ£\u0010p(5¼òý|/ó©\u0015uï\u0094Sé\u0018µ`Y.\u001b\u0081ûo1L\u00107Bµ»\u0086.R°Uîè\u0080m(¤Þ¿²Ô_x¼%å¾l\u008dâ÷üÊ\u0094\t±\u001a{Ps\u0015Ëå4¹ód\u0099\u0007g§æí~\u0003ò\u0010¹\u0085n2åEb¡\"é¿@g\u008c\u008d\u00ad\u0018!\u008bf\u0000z)nL\u0018\u0093-\\L\u0082\u0010SA\u0090ótl%\fÙ 7ÓAÙ\b¡ \u0007\u001fÌ84\u0016\u0015Ä\u0086\u0099Ò\u009e«¨Ð&\u0080È\u009d\u0005O\u008eè7\u0019\u0010`¡5Á¡-Abþ\u0081¬:h\u001dÖÍ\u0018Æm?4,\u009dÒ\tùå\u0014¿\f\u0010Gq\u000fÜ¢U\u0080\u001f¶ì\u0018\u0015U=\u0014\u001ab÷Ê±\u0019!¬Ê\u0012[\u009dÙÇä\u0016Oþ(\u007f L\u0093gt?\u000f\u008e\bo)f\u001dh«Ì\u000bwyq\u0007$ËdÒPß\"\u009cvh\u0080Î(\u0099\ràÍ+À}p]ø\u0086m±\u0006Ògô\u0006D\u008fv\u001b¨p0C\t[5/Tðþ}Éë\"|ÅU\u0010o\u009fÀ\nã\u0006Æh\u0091Ù\u0088´ê '¸@\u0004`\u0081Øîjí¬\u001e¾j)\u008b\u00174QÄËógçÆÚ\b\u008clÄÒ%v\u0016\u009fT\u0012\u008a\u009an\\\u0090\u0007ÐïQRo5]xKòÒ]ðª)jÛ) £°]\u008e\u009b8ì\u0010Ò\"µ'\u009bT\u00807Å\u0087\u0080oètÅ¿6tY\u0095l%*/WÑ,N\u0005Ô\u0084ô`o\u0001÷\"qúØR\u008cÓäØíÁ\u0004p³\u0081\u0088\u0098\u001a\u0010ûYY;ðOÃô\u0086Y\u0086\u00adÄ\u000b\u0002\u0002\u0010Ö½{P.Á3ð\u0001H6ñjqÁ\u009b \u0084\u0012íeúÅ\u0019å\u0011W\u0000Ú.G\u0004É¯\b\u0015\u0006ö\u009c¹\u0005F\u009ak\u0096jbÙG Ý\u0091ÐTè\u0083àz\u0081\u0019´ýú{xä\u009f\u008a\u0017îEô]\u009e'`Q3ñÇ\u0098® \u008f\u0013E3l½fÑæ\rÔªÖ\u0080Gf7\n\u008a£z`\u0084\u00822Ø\u0082ï\u0099°x\u0006"
         .length();
      char var27 = 24;
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     b = var31;
                     c = new String[41];
                     i = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)((int)(var22 << var12 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[6];
                     int var14 = 0;
                     String var15 = "õ\u0000\u008cÜ\u000fñAÕ»¾\u009e×1ÆìL(\u008bC\u0087Ã\u009eRy\u009fwí\u009dº\\:\u0082";
                     int var16 = "õ\u0000\u008cÜ\u000fñAÕ»¾\u009e×1ÆìL(\u008bC\u0087Ã\u009eRy\u009fwí\u009dº\\:\u0082".length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = ((long)var18[0] & 255L) << 56
                           | ((long)var18[1] & 255L) << 48
                           | ((long)var18[2] & 255L) << 40
                           | ((long)var18[3] & 255L) << 32
                           | ((long)var18[4] & 255L) << 24
                           | ((long)var18[5] & 255L) << 16
                           | ((long)var18[6] & 255L) << 8
                           | (long)var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)((int)(var19 >>> 56)),
                                 (byte)((int)(var19 >>> 48)),
                                 (byte)((int)(var19 >>> 40)),
                                 (byte)((int)(var19 >>> 32)),
                                 (byte)((int)(var19 >>> 24)),
                                 (byte)((int)(var19 >>> 16)),
                                 (byte)((int)(var19 >>> 8)),
                                 (byte)((int)var19)
                              }
                           );
                           long var62 = ((long)var21[0] & 255L) << 56
                              | ((long)var21[1] & 255L) << 48
                              | ((long)var21[2] & 255L) << 40
                              | ((long)var21[3] & 255L) << 32
                              | ((long)var21[4] & 255L) << 24
                              | ((long)var21[5] & 255L) << 16
                              | ((long)var21[6] & 255L) << 8
                              | (long)var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    f = var17;
                                    g = new Integer[6];
                                    l = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var22 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "<\u0012©\u0096¬SVe\u00034\u0013ß9k\u000eU";
                                    int var5 = "<\u0012©\u0096¬SVe\u00034\u0013ß9k\u000eU".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = ((long)var10[0] & 255L) << 56
                                          | ((long)var10[1] & 255L) << 48
                                          | ((long)var10[2] & 255L) << 40
                                          | ((long)var10[3] & 255L) << 32
                                          | ((long)var10[4] & 255L) << 24
                                          | ((long)var10[5] & 255L) << 16
                                          | ((long)var10[6] & 255L) << 8
                                          | (long)var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    j = var6;
                                    k = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "¡¸$;ÆÁî&cé6¶\u000b}¡ÿ";
                                 var16 = "¡¸$;ÆÁî&cé6¶\u000b}¡ÿ".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = ((long)var18[0] & 255L) << 56
                              | ((long)var18[1] & 255L) << 48
                              | ((long)var18[2] & 255L) << 40
                              | ((long)var18[3] & 255L) << 32
                              | ((long)var18[4] & 255L) << 24
                              | ((long)var18[5] & 255L) << 16
                              | ((long)var18[6] & 255L) << 8
                              | (long)var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "ã-ú&AÝÃ\u001aüB[F.\r,PÉ~A\u000fú\u00066Ö\u00adÜÛ{Æ,¼²\u0010¹Â\u009fê\u0087&!\u0003F8ig¦²H!";
                  var30 = "ã-ú&AÝÃ\u001aüB[F.\r,PÉ~A\u000fú\u00066Ö\u00adÜÛ{Æ,¼²\u0010¹Â\u009fê\u0087&!\u0003F8ig¦²H!".length();
                  var27 = ' ';
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21784;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25967;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16539;
      if (k[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         k[var3] = var15;
      }

      return k[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 56;
               case 2 -> 31;
               case 3 -> 19;
               case 4 -> 4;
               case 5 -> 18;
               case 6 -> 40;
               case 7 -> 55;
               case 8 -> 41;
               case 9 -> 62;
               case 10 -> 38;
               case 11 -> 9;
               case 12 -> 37;
               case 13 -> 8;
               case 14 -> 54;
               case 15 -> 35;
               case 16 -> 57;
               case 17 -> 7;
               case 18 -> 14;
               case 19 -> 46;
               case 20 -> 60;
               case 21 -> 0;
               case 22 -> 42;
               case 23 -> 21;
               case 24 -> 2;
               case 25 -> 51;
               case 26 -> 47;
               case 27 -> 34;
               case 28 -> 3;
               case 29 -> 29;
               case 30 -> 58;
               case 31 -> 48;
               case 32 -> 59;
               case 33 -> 26;
               case 34 -> 11;
               case 35 -> 43;
               case 36 -> 27;
               case 37 -> 24;
               case 38 -> 49;
               case 39 -> 12;
               case 40 -> 13;
               case 41 -> 15;
               case 42 -> 53;
               case 43 -> 17;
               case 44 -> 16;
               case 45 -> 36;
               case 46 -> 45;
               case 47 -> 20;
               case 48 -> 23;
               case 49 -> 1;
               case 50 -> 6;
               case 51 -> 52;
               case 52 -> 63;
               case 53 -> 61;
               case 54 -> 25;
               case 55 -> 44;
               case 56 -> 39;
               case 57 -> 50;
               case 58 -> 22;
               case 59 -> 30;
               case 60 -> 33;
               case 61 -> 10;
               case 62 -> 5;
               default -> 32;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      m[0] = "\u00005\u0007\u0013P\r\u000b:\u0016\\7\u000f\u001e1\u0016\u0017\f";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "\u001e\u0015J\u007fhW\u0015\u001a[0\u000bZ\u0000\u001c";
      m[3] = "\u001alW\u0010zJ\u0006vUL`^\u0016u\u001e]gM\u00100C[|K\u001cpW\u0010MQ\u0000sc[|K\u001cpW";
      m[4] = "\u0002f\u007f\u000bhN\tinD\u0015V\u001ang\r";
      m[5] = "\u0019\bQ;l\u0015\u0005\u0012Sgv\u0001\u0015\u0011\u0018vr\t\u0013\u0014B;w\r\u0006\u0016\u0018ƣ";
      m[6] = "x\u0002\u0014\u0014DId\u0018\u0016H^]t\u001b]YYNr^\u0000_BH~\u001e\u0014\u0014eYc\u0004\u001aTQ";
      m[7] = "w\u0004c|\u0017@|\u000br3vNw\u0000vi";
      m[8] = "\u0017|O/_o\u000bfMsE{\u001be\u0006bAs\u001d`\\/Dw\bb\u0006չ";
      m[9] = boolean.class;
      n[9] = "java/lang/Boolean";
      m[10] = "e|Om\t\u0010yfM1\u0013\u0004ie\u0006 \u0017\fo`\\m\u0012\bzb\u0006ˡ";
      m[11] = "\u0011b\u0017d<7\u000fj\r+^+\bw";
      m[12] = "1fK$U\u0006-|IxO\u0012=\u007f\u0002iH\u0001;:_oS\u00077zK$e\u001c1xIkI ;`XcI\u0014";
      m[13] = "QnFB\u0003\u000fxWZX\u0001SbCJ[JBePL\u001e\u0017D~V@^\u0003\u000fYG]D\rOm\u0019";
      m[14] = void.class;
      n[14] = "java/lang/Void";
      m[15] = "\rs*8\u007fd\u0011i(dep\u0001jcubc\u0007/>sye\u000bo*8Cd\u000fc(d^t\u0016u$xj";
      m[16] = "c\u000bl\u001f\u0002\u0013\u007f\u0011nC\u0018\u0007o\u0012%R\u001c\u000fi\u0017\u007f\u001f\u0011\u0016eWmT\u0011\u0012y\u000bn\u001f\u0013\ta\u0014j_\u0014Hm\u000bl\u001f2\nc\u001a`c\u0015\u0000i\u000bn_\u0013\u0003";
      m[17] = "FZ\u0016ZmpZ@\u0014\u0006wdJC_\u0017slLF\u0005Z~u@\u0006\u0012\u001bqc@O_ z}]k\u001e\u001aylN]\u0003\u0015klFF";
      m[18] = "\u001a'( g,\u0006=*|}8\u0016>amz+\u0010{<ka-\u001c;( F-\u0007<!iF<\u0001!&`r";
      m[19] = "W\u000eP-\u000e=I\u0006JbF=S\fR%O&\u0013-I#L-\\\u0001u9P8Q\u0006C>";
      m[20] = "E>\u0004N)WY$\u0006\u00123CI'M\u00037KO\"\u0017N:RCb\u0005\u0005:V_>\u0006N6MN9\u000f\u0005uoE(\u0016\f>";
      m[21] = "\u00062<1-3/\u000b +/o5\u001f0(d~2\f6m9x)\n:--3\u000e\u001b'7#s:E";
      m[22] = "-7\u0000Qx~3?\u001a\u001e\u0015d+:\u0013S\"b(8";
      m[23] = "tIJNa\u001bhSH\u0012{\u000fxP\u0003\u0003\u007f\u0007~UYNr\u001er\u0015K\u0005r\u001anIHN~\u0001\u007fNA\u0005=#t_X\fv-zOH\u0007|\u001cb";
      m[24] = "~u1q%Pbo3-?Drlx<;Lti\"q6Ux)509Cx`x\u001c8Kwn1*%Den91";
      m[25] = "\u0000.Cv\u0001}\u0005as~Cq";
      m[26] = "\u0007Xt\u0011\u0002Y\fWe^nZ\u0002Ug\u0011B";
      m[27] = "\u001c'M<<]\u0000=O`&I\u0010>\u0004q\"A\u0016;^<'E\u00039\u0004Ȼ";
      m[28] = "f\u001b*\bpJx\u00130G\u001fM~\u001b%\u001a";
      m[29] = "\u00125\u0000\u000bjug\u0015\u000b\u0004{:\u0006\u001b\u0000\u000f\u007f`r";
      m[30] = "\b.\bnny\u0003!\u0019!\fz\f(";
      m[31] = long.class;
      n[31] = "java/lang/Long";
      m[32] = "'A=Slx,N,\u001c\u0007l.E;F+{#";
      m[33] = "z?Vb=Mf%T>'Yv&\u001f/ JpcT:*VacB9-Kv?X.*\u0016F8S?,J|/T>\rYf(";
      m[34] = ") ^~7;5:\\\"-/%9\u00173)'#<M~$>/|X3&+5!V\"6`!'P~\f\u0003/*P>\u0006&'&z?(>)<\\>1";
      m[35] = "1\u0014\u0014O$z/\u001c\u000e\u0000Em1\u0010\u0001Zy";
      m[36] = "#a\"tVr#a5(Z}9*56Zh>[ch\u000e+";
      m[37] = "Zs3kN\"Zs$7B-@8$)B8GIup\u0015z";
      m[38] = "^.\u0000RO`^.\u0017\u000eCoDe\u0017\u0010CzC\u0014CH\u0013>";
      m[39] = "6tN\u001a#)6tYF/&,?YX/3+N\b\u0001vs";
      m[40] = "3\f\u0000u?A-\u0004\u001a:X@<\u001f\u0017`~F";
      m[41] = "?\u0019`\u0007\u0018\u001f?\u0019w[\u0014\u0010%RwE\u0014\u0005\"#%\u001bA";
      m[42] = "c\u0005\u0006B2z\u007f\u001f\u0004\u001e(no\u001cO\u000f,fi\u0019\u0015B!\u007feY\u0004\u001a%ax\u0004O\u000f,fi\u0019\u0015B#gm\u0003O)6jb\u0003 \b$Ld\u0016\u0015";
      m[43] = "#\u001b\t\u0007mg?\u0001\u000b[ws/\u0002@Js{)\u0007\u001a\u0007~b%G\u001b]v~?G-A~f\u0019\u001d\u0007El";
      m[44] = "\u001c\\\u000bl1\u001f\u001c\\\u001c0=\u0010\u0006\u0017\u001c.=\u0005\u0001fLro";
      m[45] = "3\u0012L:\u00044/\bNf\u001e ?\u000b\u0005w\u001939NG{\u0011&5\u000eL:?\r3\u0007";
      m[46] = "m-DsR6\u0018\rO|Cyy\u0003DwG#\r";
      m[47] = "\n+0\u0004\\G\n+'XPH\u0010`'FP]\u0017\u0011w\u001b\u0001";
      m[48] = "/k+\u0012\u000f+/k<N\u0003$5 <P\u000312Ql\u000e[";
      m[49] = "\u0019\u001a\u001bwXF\u0005\u0000\u0019+BR\u0015\u0003R:EA\u0013F\u00106MT\u001f\u0006\u001bwc\u007f\u0019\u000f\u001b<X";
      m[50] = ";/H\u0002w\u0000'5J^m\u001476\u0001Oi\u001c13[\u0002d\u0005=s}Yv\u001d1/gMf\u001e\u0015\rf";
      m[51] = "sR\u0017\u001607x]\u0006YL.w]\u0000\u0015r>";
      m[52] = "\u007fsyP|l\nSr_m#k]yTiy\u001f";
      m[53] = ")\u007f'o\u0003?5e%3\u0019+%fn\"\u001d##c4o\u0010:/#\u0007-\u001e('a3";
      m[54] = "VmUGn\u0015VmB\u001bb\u001aL&B\u0005b\u000fKW\u0012Z;";
      m[55] = "\u0002\u0012X&X\u0001w2S)IN\n*@.@\u0007b";
      m[56] = "9\u0003\u0011i\u0018\u000b'\u000b\u000b&~\u001f \n*iF";
      m[57] = "\u0010\u0000Nti:\f\u001aL(s.\u001c\u0019\u00079w&\u001a\u001c]tz?\u0016\\\\.r#\f\\F8q*\u001c\u0006ZtK#\u001e\u000bL(V*\f\u0001H=~";
      m[58] = "\u0014M.H\u00179\nE4\u0007Z#\u0010O-[K)\u0010XvzZ$\u001bH-E\\(*D*LX(.C7E|4\u001bO-]V>";
      m[59] = "KN4l\u000bvUF.#FlOL7\u007fWfO[lYLnDz,dQ";
      m[60] = "\u0013LBHiU\rDX\u0007$O\u0017NA[5E\u0017Y\u001az$H\u001cIAE\"D?X@\\5E";
      m[61] = "jROKb^vHM\u0017xJfK\u0006\u0006|B`N\\Kq[l\u000eM\u0013uEqS\u0006\u000bu_rOZ\u000e>nsEF\u0011@JfKM\u0011";
      m[62] = "oN\u001b\u000b7]oN\fW;Ru\u0005\fI;Grt]\u0010c\u0002";
      m[63] = "=\u001b\u001d\u007f\u0006\u001f!\u0001\u001f#\u001c\u000b1\u0002T2\u001b\u00187G\u001f'\u0011\u0004&G\u000e(\u0004\u000f|,\f4\u001a\u001e\u0011\b\u00142\u0011\u0006>\b\u0018=\u0011";
      m[64] = "o\u0006e\u0010\u0017/q\u000e\u007f_J.w\u0002r\u001c\u0017\tq\u0015v\u0010T";
      m[65] = "\u0002>-WU\u0019\u0002>:\u000bY\u0016\u0018u:\u0015Y\u0003\u001f\u0004nM\u000bH";
      m[66] = "[J`-\u001ef[Jwq\u0012iA\u0001wo\u0012|Fp\"0G";
      m[67] = "Qug\u0012j0QupNf?K>pPf*LO$\b4`";
      m[68] = "\u000e*'o\u0000\u0003\u00120%3\u001a\u0017\u00023n\"\u001e\u001f\u000464oĦ";
      m[69] = "t-\u007f3j5t-hof:nfhqf/i\u0017<)1";
      m[70] = "\\F\u001b8n`\\F\fdboF\r\fzbzA|X.1>";
      m[71] = "\u001d\u000e$1 G\u0003\u0006>~|W\u0010\n*~^S\u0003\u001b7\"`";
      m[72] = "q\u0017D'\u0002vo\u001f^h^f|\u0013Jhabo\u0015Z#^";
      m[73] = "\u0012lT\u0016F\u0000\u0019cEY+\u0004\u0019\u007fq\u0012\u0019\u0019\u001dcA\u0012";
      m[74] = "1\u001b@\u001f\\?-\u0001BCF+=\u0002\tRB#;\u0007S\u001fO:7GTH]>;\u0004\tx|/2\bSXA$\u0013\bIPI/,";
      m[75] = "dIZe\u0016rxSX9\ffhP\u0013(\bnnUIe\u0005wb\u0015H?\rkx\u0015R)\u000ebhONe4kjBX9)bxH\\,\u0001#\\ST8\u0014by";
      m[76] = ".\u0001o\n  0\tuEh *\u0003m\u0002a;j&l\u0005m!-\u000fw";
      m[77] = "'`\u001ec9\u001e9h\u0004,q\u001e#b\u001ckx\u0005cC\u0001Db\u0005.u\u0001my";
      m[78] = "-\u001ddX_h1\u0007f\u0004E|!\u0004-\u0015Bo'Ap\u0013_t#\u0003j\fH3\u000b<f\u0004D|.\u0006y\u0017Oq'";
      m[79] = "\u0016~ $\u0015l\u0010\u007fuw{լ)}d&\u0016}\u0017rb!\u0000";
      m[80] = "\t6\u001axDfVfM'}Ź2f\u000e$\u001b Ll\u0014!\u0006";
      m[81] = "<{\u0016bx-y&A2\u0012zlrs~xHmbTbt|{\u001eExh,|tSn+k\u0000/Xecwzr\u0018c,\u0013";
      m[82] = "lM28Y\u00113\u001deg`;W\u001d&d\u0006W)\u0017<a\u001b";
      m[83] = "w7\u001b\u0006z~(gLYCԄLg\u000fZ%82m\u0015_8";
      m[84] = "n6W2\u0013w(;Lil~2'^\u0007\ro4K\u001f%\u001ey+/Y(\u0005\"TuBb\u000e)5:N(\u001c\u0013";
      m[85] = ":2m\fdH*06_\\W ?c\u0002\u000b\u0000yb?n'Y+0?\u001f7[pc";
      m[86] = "w,k\u0013q\u0007`}\"\u0012O\u001cq1L\u00114\u0006v,v\u00113\u0016\u001c!p\u0015$\u0019puo\u00145gw,k\u0013q\u0007`}\"\u0012O";
      m[87] = "7\u0001z;*9*\u001a~8\u0017i1\u0005d-~e\b\u000bd=z\u0003h\u0005:\"-b'\tp0\u0017";
      m[88] = "d&V\u0005[\b;v\u0001ZbŲ_vBY\u0004N!|X\\\u0019";
      m[89] = "o3\u0001\tv$6kcL|5/f\"RiOnv\u0011^j+({\n\u0005\u00152:z\u0006J(u+ac";
      m[90] = "\u00191L&|NFa\u001byEż\"aXz#\b\\kB\u007f>";
      m[91] = ";L\u0005\u00143\u0017d\u001cRK\nά\u0000\u0012\u000bHhWa]\u0007\u0002zm1\\\n\u0003n\u0017l\u001c\fL\n";
      m[92] = "7\u001bPmz8$\nP-\u0004h-\u0006\u0017\u000742qc\u0017 j8-\u0011\u00151<gJ";
      m[93] = "gi02\u001b:89gm\"ӝ\\c')\u0018y04%3P";
      m[94] = "=\u0002O\u00164c$\u0013E\u0019O7,\u0017o\u0018&$\n\fA\u0000(>,\rXx7(/PC\n59y\u000f$";
      m[95] = ".*i(S<qz>wjĆ\u0015p}<\u00009q6p'[F$:f?\u000e<yz`pj";
      m[96] = "\u00140LfZk\t+Heg/\u001c7Kp ?umQ'\u0005k\u0014\"]m\u0017Q\u00140LfZk\t+Heg";
      m[97] = "\u0017g;\u001a\u0004K\u0001lh[8]\u001d88HB9\u000b69E\tT\u001c8,\u001b";
      m[98] = "{b+\u0006z-=qn\nE0n\u007fq\u0002)\u0002:;!X\u007fU{s\u007f^\"'yb)\u0001E-b9rZ=kq|~e";
      m[99] = "q(\u0014\u001a5j7%\u000fAJr,\u0011\u0001\u000f't\u0000<\u001d\u001dJ46'\f\u000f.r;<Wp";
      m[100] = "8\u0013s\u0010\nVgC$O3Ż\u0003J \u000bQAy\t%\u0019TI";
      m[101] = "\u0000P\fi-J\u000fV\u000b\u007fA\u001fXN\u0011m \u0012D(Qu|\u000e\u000fI\u0013`+\u0011?\u0016\n>#N^Y\u0006t1t";
      m[102] = "\r=6\u0002U>Rma]l\u009a6bcX\u000f*Kdb\r\\";
      m[103] = "yc.R\u0007`?n5\tx`.x3D\u0018\u0004>p-]\u00069ya68";
      m[104] = "\u0013Ef3\u001anUH}hedNBq0\u0019\n\u0013Ef3\u001anUH}he3\u0011Xw8\u0006hH\u0007$+e0TJ~&\u0001vYQ%Y";
      m[105] = "w<\u0001$>]v/Z Q\u0003\u0011kA<;Pu-L'`/+,N$.Km!U\u007fQ";
      m[106] = "\u0010_\u0016v\u0007BO\u000fA)>s+\u0005Bl@BB\u0003@\u007fQ";
      m[107] = "o\u000f\b-$O,\n\u001a(,5.H\tOuDkOE.7Q<Pus8\b,\u0005\u00141-_35I>tOfT\u000b+#PV";
      m[108] = "FP_34d\u001dRSo^`L\u0017k5:JL\u0010Y81bZk\u001d)?bMU\u0012/8t!";
      m[109] = "\u001eG%0r~\u001c_ 6e\u001eř-sv|nMSt'bz\u0018";
      m[110] = "\u0019A,\u000b?\u000bZD>\u000e7qK\u001c4\u0011/\rM:?1(\u001c[\u00167\u0015RMQF+Y3\u000fD\u00114ik\u0011A\u0006aT2\u001aR\u0012hin\u0000\u001d\u0001a\b,\u0015J\u001eQ";
      m[111] = "O\u0007H\u0013\u0010EI\u0005[\u0002jC\u0018Fx\f\u0011T\u0011SE3\u0003H\bW4W\u0017^\u001fEP\u0011\u001aED:";
      m[112] = "P\u0016q_\u0007\u0005\b\f`U\f;\f\u0010`\u0005ZW>@ Z\u0002;\u0011\rr^ZI\u0013\u001c$\u0001=";
      m[113] = "\u000eSi%8\u0019X\b!|hwl\"R\u0004\u001e;lo \u007f(\u0011W\u0001v$`H\u0007";
      m[114] = "\u0018sd)jx\u001ab2v\ro\r\u007fjua]Y;:,3\n\u001a3wchg\u000fb4/\r";
      m[115] = "TmKV]\u0015_{HA<HBw\b:\u0000_\u0012}D[BJEbt";
      m[116] = "\u0007OK]\u0002d\u001e^ARy$\u0016ZkS\u0010#0AEK\u001e9\u0016@\\3\u0001/\u0015\u001dGA\u0003>CB \u0002\t9\nBZ_I?E&";
      m[117] = "\u001e\u0018\"M\u0014rF\u00164K{tN\tS\b\u0015`B\u0007nO\u0004{'\u0004=\u0004\u001eo\u001aC,\u001f{lI\b6\u000bF+X\u0013S";
      m[118] = "G^\u0007(Z\nF_EqY;\u0015U[3n\u0002F\u0003\u0001KAK\u0010\tY9CZFV>";
      m[119] = "cr;UBJ<\"l\n{ƾX\"/\t\u001d\f&(5\f\u0000";
      m[120] = "' $8tK1+wyHC'\u007f)|4T0K%{4X,\u007f3\u0007%B0/4m3TshH68_;t2kxYt\u0010";
      m[121] = "v[2(M_)\u000bewtÙM\u000b&t\u0012\u00193\u0001<q\u000f";
      m[122] = "\u001eZx\u0005`s\u0015L{\u0012\u0001(\fK\u0001\u0004q4e\u000e Scr\u0004A,\u0019qH";
      m[123] = "cQ\u0005cK1&[Amr\t\u0012,>V?HcQ\u0005cK1&[Am";
      m[124] = "NXz#Hg\u0011\b-|qĿuRm8K$\u0019\u0005o\"\u0003";
      m[125] = "`60o\u0019`&%uc&}u+jkJO!o:2\u001c\u0018bgw}Cuw641&`ymi3^&j(e\f";
      m[126] = "Va\u0004d''\u0012o\u000e2s\u001d\u0001m\u00013\u001e#\b6\u0005e\u007fl\u0004|\u0017_";
      m[127] = "=GF\u0018\u0012r=\u001a\u0018Bxc9^\u001aRx4>V\u0017W\u001cr3ML(A6#G\u001cK\u001ao|\u0014\u000f(I~%U\u0019R\u0014>#\u001a}";
      m[128] = "jT.-N!\"[#3BD6Q0;\u0013))8u=\t>=St9\u001c%,8u=\u0010\u007fj\u000213\u001a)>8";
      m[129] = "\\\u0013\u00000P \\PV.lt@\u001dk#\brQ\u0000V()rK\b^#\u0016\u001b\u0014\u000fIqQk_\u000eHw\b\u001b";
      m[130] = "\u001c*iE3xK(s\r\n}\u00120s\u0000Ly\t\u0010u\u0019gov>j\u00020-\u001aih\u0018x\u0014";
      m[131] = "\r)\txioH#MvPVr^8\u0017n-O}Ln+'\u000bs";
      m[132] = "\u0018xCN7y\u001ao\u0010Ob\tNz\u0007t7b@o\u001aC<u!-\u0006\\0vEk\u000bGk\t";
      m[133] = "x<T\u007fu\u0000p}_gD\u001buaMv\u0003\u000b\u001caQ{6\bld\\y*ex<T\u007fu\u0000p}_gD";
      m[134] = "\u001e)`gT,Ay78mп%v5=\u000e8Xp4h]";
      m[135] = "Z\u0004\u0002j!\u0017\u001fY\u000e,d~\u0006]\u0017\u0012$\u001e\t\rT/o\u0017\u001eDP\u0012$N\u000eLS{a\u0013\u0002\n\u0016\u0012";
      m[136] = "F6\u00128)G\u0019fEg\u0010Ƽ}f\u0006dv\u0001\u0003l\u001cak";
      m[137] = "(TlVs\u0005?U1J\u001f\u000f5T<Cs=a\u0017`\u001f\u001fSaK!H`\u000e<\u0016g^\u001f";
      m[138] = "vW\u0006_o\u001f0Z\u001d\u0004\u0010\u00004N\u0015I\u0010A1X\u001eJt\u0007<CE5)A-\u0010\u0019\ttC!V\t5";
      m[139] = "^>Os\u001b`\u001d;]v\u0013\u001a\biNV\fV\nj[l\u0012fg8C,\f*\u0006zV{\u0013\u001a[u\u000fkF{\u0019`Xtv&\u00169H!\u0017d\u0003nW\u0011";
      m[140] = "b%t4,h)uw?$R4ss\u001ey47suE./)tp!h\"2/\u000f";
      m[141] = "J\u0012{A'F\u0013J\u0019\u0002-I\fG^\u0012DP\u001f[|\u0002y\u0017\u000e@\u0019G|OLIr\u001e$-";
      m[142] = "\u001f P3\u0000\rH\"J{9\u001b\u00187A\t\u0000\u0000\u001bgV9E\u0013\t?L\t\b\u0011\u0013/IsUQ\u0015`-";
      m[143] = "\u0002gex}_Dt tBB\u0017z?|.p@9a*y'@{-q=C\u0006v6*B_\u001b<<$:\u0019\by0\u001b";
      m[144] = "Z9F>]1]hX*\bO\u0018nE#[2\u0007h%<L&\u0006<O/\n%\u0007\u0005A/W=\u000euD\"U!c<\u0019>Q/\rjBv\b\u007fc<\u00183[5\bw\u001f-S,c";
      m[145] = "K*V7mn\u000ew\u0001g\u0007?\u001a36?c-\u001aOT':*G.\u00162m5w";
      m[146] = "\u007f0D\u001a9\" `\u0013E\u0000ĹD9SC`\"-6@\u000ez";
      m[147] = ">K%:\u0001\u001f<Zsef\b+G+f\n:\u007f\u0003{<_m?E x\u0016\u0012vC40f";
      m[148] = "/k\b&H\t m\u000f0$Lqa\u0004KYYav\u0017v\u001eHz\u0013";
      m[149] = "m\u0015M*xV3RV>;<;FQ\u001c,W7FQD|\u0003mQRu.W(Y\u0016D";
      m[150] = "bqM\u0004mmmwJ\u0012\u0001)0lK\u0017lS g]\f\u007fngvFi=\"`s\u001c\b\u007f77l,";
      m[151] = "\u0007ewRj5Pgm\u001aS2\u0017vc\u0014>\u0012\n}d\t<$\u0017rv\t4?m!w\u001a9&\tgz\u0001bYWfx\u0002,=\u0011kcYS3\u0013f0Q?d\u0011|xh";
      m[152] = "\u0014\u0005w8{#R\blc\u0004<S\u0012~.~&H\u0017\u0005/j6K\u00068h{-.\u0005k#a9\u0013Bz8\u0004}S\no-`;^\u00114R";
      m[153] = "\u00016FX:*\u000e0ANVuB#]\\*sDN\\_ix_uWIjo>";
      m[154] = "\u007f\u000b;s+jp\r<eG=,\u001f\u0013z#T.\u000b$&~31\u000f:uGj'I8$&%+\u0003*\u001e";
      m[155] = " =\u0000AOj\"gK\u00161}!{\u0010P\u007fa'd\u0018TMg;nq\u0012Lt7~\u0015TAol\u0001KUCl\"e\rXX7]";
      m[156] = "\f4>j\r\u0013Nk6?\u0005pNi{LU\u0016^iccQ\u001c5:`=^JTulwLp\u0004tavX\nY4g9<";
      m[157] = "&\u001e%&\u000e\u0013mN&-\u0006)pH\"\u0012[RdL1:6\u0013bW4(RUoLoW";
      m[158] = "q\u0019o\u000eIHs\b9Q._d\u0015aRBm0Q1\b\u0013:6\u0011`XB\u00049\u0017gN.";
      m[159] = "MR\u0000(i\u0013\b\u000f\fn,z\b\u0005)1.\u0006t]\u001518\u0016JR\u00136.z";
      m[160] = "\u0019\rSi=}MQ^qg\u0005K[\u000b`U<\u0019\u0004U\u0018zuN\u0007\tjxd\u0018Xn";
      m[161] = "\u000ffGmz/\u0002o\u0005d@\u0006 Kg\u0001/)\u001cn\u0001c\" ^g";
      m[162] = ";9|rVOdi+-oʊ\u0000ih.\t\t~cr+\u0014";
      m[163] = "t(CMk)|iHUZ(wwHw3(m|'M;,b|WH6.~\u0011";
      m[164] = "?+9\u0016\r&cuf\fgv]!*\u001a\rh9g'\u0001V\u0017";
      m[165] = "yKC\u0000SPiCI\u0010,\u0007iKQ\u0013Wj'M\u0010\r\u0016\u000bhAZ\u001f,";
      m[166] = "?IKn!X|LYk)\"i\u001eJ\fpS;\t\u0006m2Fl\u001660=\u001f|CWr(Hcs";
      m[167] = "4\u007f\"8\u000frc}8p6a$`#o6'?ofy\u0006b,}>c6/.g.fLrnaa\u0002";
      m[168] = "]\u0006(<JqR\u0000/*& \u000f\u0002I,H>\u0007\u0000tkY%bB8l\\\u007f\u0003\u0000-;CO";
      m[169] = "hB#\u0006g\u0017-Hg\b^\u0003/\u00046\r%nj\bb\u0013n\u000f(\u001d5\f^P1C=S?\u001f=\t/i";
      m[170] = "z\u0014g8\b\u0012$\u0004|yn@c,m3\u0012)!Pl+\u000fJz\t3x\u001c)'\u0010m%\u0002\u0017(\u0016j3n";
      m[171] = "rF;==\u0012$\u00136.jt.Bw41\u0018\u001c\u00136kmLK\u0015v&<\u000b/S{=gtz_m%2\u000e'\u001fkjV";
      m[172] = "]:_:\u0003oR<X,o*\u001e8S>\nQ[rS/S8\u001e/_i\u0016Q";
      m[173] = ",D\u0015Lm.jI\u000e\u0017\u00121jP\u001dZi\u0015wE\u0007&(7dS\u0018Bn:\u007f\bg\u0018upt\u0003\u0006Wy:f9";
      m[174] = "2\u0010U1/\u0001m@\u0002n\u0016Ο\t\u0019Bhv\u0001`\u0016Q%l";
      m[175] = "5TQ|t\u001f?NTaH\u001ahU+{$\rhOk$/[g\u0013\nk#\u0011u)[gr\u00079WQ}w\u001a\u0005";
      m[176] = "PJL\bIfR[\u001aW.{EFyOTuNU\"\tSfBEFO^}\u0019:";
      m[177] = "7VDs0\u0010!\u0016^h\t\n=_Fos\u001d\u0016A]Ht\u00144&\u0007\u007f4\n`GEjc\u0015P\u001aJ3s@1X_dlp";
      m[178] = "\u0006\u001a_\u000frGO\b\u0000\u0001|\u007fT\u0017\u0003\tB@\u0001Kf\te\u0011\u0004\u0017\u0014\u000btG[p";
      m[179] = "cV|H\u007fAxJ'G\u0013@}CrFD\u0017#\u0014***Eq\u0014,\u0014r_`\u001e'";
      m[180] = "0E{H}pfA\u007fWC6ZBf\\)e>\u0004kGr\u001a`\u0005iD<~&\br\u001fC";
      m[181] = "+&\u007f[\u0005\u0002m+d\u0000z\u000bh&dU\u0001'~=jK\u0017-x `1@\u001bc1rU\u0006\u0016xj\r\u000f\u001d\\sal@\u0011\u0016a[";
      m[182] = "_M\n\u001c+K\u0006\u0015h@.\\:\u001c\f\\% \u0019\u001b\u0019D6\u001d^\n\u0002!";
      m[183] = "\u001c\u0011'\rU\u0011CApRlО'\u001b0\u0016VRKL2\f\u001e";
      m[184] = "4\u0004\u0014\u001fYq;\u0002\u0013\t5.p1\u0010\nI>\u000bB\u0012HWuj\r\u001e\u0002EO";
      m[185] = "/v\u0001:\u0010Y)wTi~Ɋ\u0010uE8\u0013H.zC?\u0005$";
      m[186] = "\\v\u001fjZ\b\u0014y\u0012tVm\u000e}\u0018o\u0006\t\b\u001aGj\u0015\u0007\u001a~\u0001g\u000e\\e#\u0011u\u001aP\u0000k\u001ex\u0004\\e";
      m[187] = "fg98y! t|4F<szc<*\u000e\"=?dyYgxh\"6&.~|jF!\u007f<`d>glyl[";
      m[188] = "g*2V\u001c(8ze\t%י\\!:IFl<6k\u0000G";
      m[189] = "D\u001fMkFB\u001bO\u001a4\u007fӞ\u007f\u0016Z2\u001fB\u0016\u0019I\u007f\u0005";
      m[190] = "HJ.YSX\u0003\u001a-R[b\t\u0018/S\u0006bK\f'B\u0014\u0006\r\u0001<\u0019k\\\u0016K7\u0012\n\u0013\u001a\u0001%(RY\n\u0000m\u0012\u0019\t\t\u000be(";
      m[191] = "\"rz-0l:sx#\u000b8/4K0o:B(d8d(x8l2tW";
      m[192] = "\u0011e2Stm\nyi\\\u0018l\u000fp<]O;Q%e1h~^o4^\u007f\u007f\u0003s";
      m[193] = "M\u0001aR$,MB7L\u0018lW\u0013=@esQs\"Wqr\u0005\u00191\u0011rs<B JisF\u001f`L&\u0017";
      m[194] = "\u000fR`9mEP\u00027fTѣ4\r5c7QI\u000b46d";
      m[195] = "<;}kT d!la_\u001ek1}5\u0002I>a,mn'l`y:\bq9mjm";
      m[196] = "`x\u0010ezqb\"[2\u0004eg%\u0007p\u0004'`6\u000bs`am-P\f5m{5\u0005vh-}za";
      m[197] = "VkN\u0005\\G\u0003?G\u0016\u0000,\n9#\u0007\u0015F\r>L\u001c\t\u001d\u0002";
      m[198] = ">ws\u00110\u0017uvr\u0017igfbETl\nau\u000b\u0014p\u0015mfoR}\u000e6\u00195I7\u0005=xzE}\u0017\u0007";
      m[199] = "H\tp}\u00196\u0017Y'\" %s\fviK=\u001eXpe\u0018L\u0016\u0006kpQ!B\u0000g# ";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = D(502608672907186L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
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
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(502608672907186L, 0L);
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
                     m[var4] = var19;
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
               var23 = D(502608672907186L, 0L);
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
         if (var8 != 220 && var8 != 206 && var8 != 254 && var8 != 241) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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

   private static CallSite m(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_8131F5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
