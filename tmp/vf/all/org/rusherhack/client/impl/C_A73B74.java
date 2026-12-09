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
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.local.LocalAccess;

public final class C_A73B74 implements IArg<Setting$ValueHolder> {
   private static final long a = C_D10D50.a(7167926783822405808L, 5616147927788822510L, MethodHandles.lookup().lookupClass()).a(247713602026180L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[71];
   private static final String[] i = new String[71];

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A73B74.a J
      // 003: ldc2_w 87248637447613
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: astore 7
      // 00c: ldc2_w -6827008030663147
      // 00f: lload 4
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 016: new java/util/ArrayList
      // 019: dup
      // 01a: invokespecial java/util/ArrayList.<init> ()V
      // 01d: astore 2
      // 01e: istore 6
      // 020: aload 7
      // 022: aload 1
      // 023: ldc2_w -7260251603829134
      // 026: lload 4
      // 028: pop2
      // 029: pop2
      // 02a: checkcast org/rusherhack/core/command/processing/CommandProcessingSink
      // 02d: invokevirtual org/rusherhack/client/impl/C_A73B74.Л (Lorg/rusherhack/core/command/processing/CommandProcessingSink;)Lorg/rusherhack/core/setting/Setting;
      // 030: dup
      // 031: astore 1
      // 032: iload 6
      // 034: ifeq 05c
      // 037: ifnonnull 05b
      // 03a: goto 04b
      // 03d: ldc2_w -6935379918383467
      // 040: lload 4
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: aload 2
      // 04c: areturn
      // 04d: ldc2_w -6935379918383467
      // 050: lload 4
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: aload 1
      // 05c: instanceof org/rusherhack/core/setting/BooleanSetting
      // 05f: iload 6
      // 061: ifeq 0db
      // 064: ifeq 0d7
      // 067: goto 078
      // 06a: ldc2_w -6935379918383467
      // 06d: lload 4
      // 06f: pop2
      // 070: pop2
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: aload 2
      // 079: sipush 30015
      // 07c: ldc2_w 5461563818449736933
      // 07f: lload 4
      // 081: lxor
      // 082: pop2
      // 083: pop
      // 084: ldc "3%22"
      // 086: ldc2_w -8169929106993168
      // 089: lload 4
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/String
      // 090: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 093: ldc2_w -7386907566100974
      // 096: lload 4
      // 098: pop2
      // 099: pop2
      // 09a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 09f: aload 2
      // 0a0: dup_x1
      // 0a1: sipush 23633
      // 0a4: ldc2_w 4898932664504565134
      // 0a7: lload 4
      // 0a9: lxor
      // 0aa: pop2
      // 0ab: pop
      // 0ac: ldc "E9O+F"
      // 0ae: ldc2_w -1997730661640768
      // 0b1: lload 4
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast java/lang/String
      // 0b8: pop
      // 0b9: ldc "false"
      // 0bb: ldc2_w -7386907566100974
      // 0be: lload 4
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0c7: pop2
      // 0c8: areturn
      // 0c9: ldc2_w -6935379918383467
      // 0cc: lload 4
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 1
      // 0d8: instanceof org/rusherhack/core/setting/EnumSetting
      // 0db: iload 6
      // 0dd: ifeq 1ae
      // 0e0: ifeq 1aa
      // 0e3: goto 0f4
      // 0e6: ldc2_w -6935379918383467
      // 0e9: lload 4
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: aload 1
      // 0f5: checkcast org/rusherhack/core/setting/EnumSetting
      // 0f8: ldc2_w -8743026940764675
      // 0fb: lload 4
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 102: checkcast java/lang/Enum
      // 105: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 108: ldc2_w -7101601158492465
      // 10b: lload 4
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
      // 112: checkcast [Ljava/lang/Enum;
      // 115: dup
      // 116: astore 0
      // 117: arraylength
      // 118: istore 8
      // 11a: bipush 5
      // 11b: bipush 3
      // 11c: ishr
      // 11d: bipush 1
      // 11e: dup
      // 11f: pop2
      // 120: dup
      // 121: istore 9
      // 123: iload 8
      // 125: if_icmpge 2fa
      // 128: aload 0
      // 129: iload 9
      // 12b: aaload
      // 12c: ldc2_w -2045318419195952
      // 12f: lload 4
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 136: ldc2_w -2159856251190704
      // 139: lload 4
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast java/lang/String
      // 140: invokestatic org/rusherhack/core/utils/StringUtils.toTitleCase (Ljava/lang/String;)Ljava/lang/String;
      // 143: dup
      // 144: astore 10
      // 146: ldc2_w -7172416631378030
      // 149: lload 4
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 150: aload 3
      // 151: ldc2_w -7172416631378030
      // 154: lload 4
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 15b: ldc2_w -2217272163832068
      // 15e: lload 4
      // 160: pop2
      // 161: pop2
      // 162: checkcast java/lang/CharSequence
      // 165: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 168: iload 6
      // 16a: ifeq 1a7
      // 16d: ifeq 1a2
      // 170: goto 181
      // 173: ldc2_w -6935379918383467
      // 176: lload 4
      // 178: pop2
      // 179: pop2
      // 17a: checkcast net/minecraft/class_151
      // 17d: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 180: athrow
      // 181: aload 2
      // 182: aload 10
      // 184: ldc2_w -7386907566100974
      // 187: lload 4
      // 189: pop2
      // 18a: pop2
      // 18b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 190: pop
      // 191: goto 1a2
      // 194: ldc2_w -6935379918383467
      // 197: lload 4
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast net/minecraft/class_151
      // 19e: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a1: athrow
      // 1a2: iinc 9 1
      // 1a5: iload 9
      // 1a7: goto 123
      // 1aa: aload 1
      // 1ab: instanceof org/rusherhack/core/setting/StringSetting
      // 1ae: iload 6
      // 1b0: ifeq 255
      // 1b3: ifeq 251
      // 1b6: goto 1c7
      // 1b9: ldc2_w -6935379918383467
      // 1bc: lload 4
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast net/minecraft/class_151
      // 1c3: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c6: athrow
      // 1c7: aload 1
      // 1c8: checkcast org/rusherhack/core/setting/StringSetting
      // 1cb: ldc2_w -1905717082877595
      // 1ce: lload 4
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: invokevirtual org/rusherhack/core/setting/StringSetting.getOptions ()Ljava/util/LinkedHashSet;
      // 1d5: ldc2_w -8606739026342308
      // 1d8: lload 4
      // 1da: pop2
      // 1db: pop2
      // 1dc: invokevirtual java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 1df: astore 0
      // 1e0: aload 0
      // 1e1: ldc2_w -8120316676168860
      // 1e4: lload 4
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1ed: ifeq 2fa
      // 1f0: aload 0
      // 1f1: ldc2_w -8531491279760582
      // 1f4: lload 4
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1fd: checkcast java/lang/String
      // 200: dup
      // 201: astore 8
      // 203: ldc2_w -7172416631378030
      // 206: lload 4
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 20d: aload 3
      // 20e: ldc2_w -7172416631378030
      // 211: lload 4
      // 213: pop2
      // 214: pop2
      // 215: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 218: ldc2_w -2217272163832068
      // 21b: lload 4
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast java/lang/CharSequence
      // 222: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 225: iload 6
      // 227: ifeq 24d
      // 22a: ifeq 1e0
      // 22d: goto 23e
      // 230: ldc2_w -6935379918383467
      // 233: lload 4
      // 235: pop2
      // 236: pop2
      // 237: checkcast net/minecraft/class_151
      // 23a: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23d: athrow
      // 23e: aload 2
      // 23f: aload 8
      // 241: ldc2_w -7386907566100974
      // 244: lload 4
      // 246: pop2
      // 247: pop2
      // 248: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 24d: pop
      // 24e: goto 1e0
      // 251: aload 1
      // 252: instanceof org/rusherhack/client/api/setting/ColorSetting
      // 255: ifeq 2fa
      // 258: ldc2_w -7691251064967574
      // 25b: lload 4
      // 25d: pop2
      // 25e: pop2
      // 25f: getstatic org/rusherhack/core/utils/ColorUtils.COLOR_MAP Ljava/util/HashMap;
      // 262: ldc2_w -7995790001450308
      // 265: lload 4
      // 267: pop2
      // 268: pop2
      // 269: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 26c: ldc2_w -7933889598198976
      // 26f: lload 4
      // 271: pop2
      // 272: pop2
      // 273: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 278: astore 0
      // 279: aload 0
      // 27a: ldc2_w -8120316676168860
      // 27d: lload 4
      // 27f: pop2
      // 280: pop2
      // 281: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 286: ifeq 2fa
      // 289: aload 0
      // 28a: ldc2_w -8531491279760582
      // 28d: lload 4
      // 28f: pop2
      // 290: pop2
      // 291: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 296: checkcast [Ljava/lang/String;
      // 299: dup
      // 29a: astore 8
      // 29c: bipush 2
      // 29d: bipush 5
      // 29e: iand
      // 29f: bipush 1
      // 2a0: dup
      // 2a1: pop2
      // 2a2: aaload
      // 2a3: ldc2_w -7172416631378030
      // 2a6: lload 4
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 2ad: aload 3
      // 2ae: ldc2_w -7172416631378030
      // 2b1: lload 4
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 2b8: ldc2_w -2217272163832068
      // 2bb: lload 4
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast java/lang/CharSequence
      // 2c2: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 2c5: iload 6
      // 2c7: ifeq 2f4
      // 2ca: ifeq 279
      // 2cd: goto 2de
      // 2d0: ldc2_w -6935379918383467
      // 2d3: lload 4
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast net/minecraft/class_151
      // 2da: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2dd: athrow
      // 2de: aload 2
      // 2df: aload 8
      // 2e1: bipush 3
      // 2e2: bipush 4
      // 2e3: iand
      // 2e4: bipush 1
      // 2e5: dup
      // 2e6: pop2
      // 2e7: aaload
      // 2e8: ldc2_w -7386907566100974
      // 2eb: lload 4
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2f4: pop
      // 2f5: iload 6
      // 2f7: ifne 279
      // 2fa: aload 2
      // 2fb: areturn
   }

   public Setting$ValueHolder ȑ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A73B74.a J
      // 003: ldc2_w 23103265098028
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -327340312415246942
      // 00f: lload 3
      // 010: invokedynamic T (JJ)Z bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 1
      // 016: aload 0
      // 017: ldc2_w -326670883209970973
      // 01a: lload 3
      // 01b: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: astore 0
      // 021: aconst_null
      // 022: astore 6
      // 024: istore 5
      // 026: aload 0
      // 027: ifnonnull 051
      // 02a: new org/rusherhack/core/command/exceptions/ArgumentException
      // 02d: dup
      // 02e: sipush 25054
      // 031: ldc2_w 1687745575103988881
      // 034: lload 3
      // 035: lxor
      // 036: pop2
      // 037: pop
      // 038: ldc "<enc:a0b8f79>"
      // 03a: ldc2_w -327738959291561119
      // 03d: lload 3
      // 03e: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 046: athrow
      // 047: ldc2_w -327067231203159548
      // 04a: lload 3
      // 04b: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aload 2
      // 052: ldc2_w -326901856511398684
      // 055: lload 3
      // 056: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: iload 5
      // 05d: ifne 1a4
      // 060: ifeq 18e
      // 063: goto 070
      // 066: ldc2_w -327067231203159548
      // 069: lload 3
      // 06a: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 0
      // 071: instanceof org/rusherhack/core/setting/BooleanSetting
      // 074: iload 5
      // 076: ifne 103
      // 079: goto 086
      // 07c: ldc2_w -327067231203159548
      // 07f: lload 3
      // 080: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: ifeq 0ed
      // 089: goto 096
      // 08c: ldc2_w -327067231203159548
      // 08f: lload 3
      // 090: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: checkcast org/rusherhack/core/setting/BooleanSetting
      // 09a: dup
      // 09b: astore 8
      // 09d: ldc2_w -328294267480106644
      // 0a0: lload 3
      // 0a1: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: checkcast java/lang/Boolean
      // 0a9: ldc2_w -327797990475373099
      // 0ac: lload 3
      // 0ad: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: iload 5
      // 0b4: ifne 0db
      // 0b7: ifne 0da
      // 0ba: goto 0c7
      // 0bd: ldc2_w -327067231203159548
      // 0c0: lload 3
      // 0c1: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: bipush 4
      // 0c8: bipush 5
      // 0c9: ixor
      // 0ca: dup
      // 0cb: dup
      // 0cc: pop2
      // 0cd: goto 0de
      // 0d0: ldc2_w -327067231203159548
      // 0d3: lload 3
      // 0d4: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: bipush 0
      // 0db: bipush 1
      // 0dc: dup
      // 0dd: pop2
      // 0de: ldc2_w -327387007123364132
      // 0e1: lload 3
      // 0e2: invokedynamic T (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: dup
      // 0e8: astore 6
      // 0ea: goto 33f
      // 0ed: aload 0
      // 0ee: iload 5
      // 0f0: ifne 107
      // 0f3: instanceof org/rusherhack/core/setting/EnumSetting
      // 0f6: goto 103
      // 0f9: ldc2_w -327067231203159548
      // 0fc: lload 3
      // 0fd: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: ifeq 170
      // 106: aload 0
      // 107: checkcast org/rusherhack/core/setting/EnumSetting
      // 10a: dup
      // 10b: astore 7
      // 10d: ldc2_w -328294267480106644
      // 110: lload 3
      // 111: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: checkcast java/lang/Enum
      // 119: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 11c: ldc2_w -326617107322205602
      // 11f: lload 3
      // 120: invokedynamic c (Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: checkcast [Ljava/lang/Enum;
      // 128: astore 9
      // 12a: aload 7
      // 12c: ldc2_w -328294267480106644
      // 12f: lload 3
      // 130: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: checkcast java/lang/Enum
      // 138: ldc2_w -327274228122926508
      // 13b: lload 3
      // 13c: invokedynamic c (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: bipush 3
      // 142: bipush 1
      // 143: ishr
      // 144: dup
      // 145: dup
      // 146: pop2
      // 147: iadd
      // 148: dup
      // 149: istore 10
      // 14b: aload 9
      // 14d: arraylength
      // 14e: bipush 4
      // 14f: bipush 5
      // 150: ixor
      // 151: dup
      // 152: dup
      // 153: pop2
      // 154: isub
      // 155: if_icmple 166
      // 158: aload 9
      // 15a: bipush 5
      // 15b: bipush 3
      // 15c: ishr
      // 15d: bipush 1
      // 15e: dup
      // 15f: pop2
      // 160: aaload
      // 161: astore 6
      // 163: goto 33d
      // 166: aload 9
      // 168: iload 10
      // 16a: aaload
      // 16b: astore 6
      // 16d: goto 33d
      // 170: new org/rusherhack/core/command/exceptions/ArgumentException
      // 173: dup
      // 174: sipush 11453
      // 177: ldc2_w 6674634923207117297
      // 17a: lload 3
      // 17b: lxor
      // 17c: pop2
      // 17d: pop
      // 17e: ldc_w "No setting value was provided"
      // 181: ldc2_w -330524971700039343
      // 184: lload 3
      // 185: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 18d: athrow
      // 18e: aload 0
      // 18f: iload 5
      // 191: ifne 1a8
      // 194: instanceof org/rusherhack/core/setting/EnumSetting
      // 197: goto 1a4
      // 19a: ldc2_w -327067231203159548
      // 19d: lload 3
      // 19e: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: ifeq 306
      // 1a7: aload 0
      // 1a8: checkcast org/rusherhack/core/setting/EnumSetting
      // 1ab: astore 7
      // 1ad: aload 2
      // 1ae: ldc_w "{"
      // 1b1: ldc2_w -327738959291561119
      // 1b4: lload 3
      // 1b5: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iload 5
      // 1bc: ifne 1f2
      // 1bf: ldc2_w -330656964680881555
      // 1c2: lload 3
      // 1c3: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ifeq 306
      // 1cb: goto 1d8
      // 1ce: ldc2_w -327067231203159548
      // 1d1: lload 3
      // 1d2: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: aload 2
      // 1d9: ldc_w "\u000f"
      // 1dc: ldc2_w -330524971700039343
      // 1df: lload 3
      // 1e0: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: goto 1f2
      // 1e8: ldc2_w -327067231203159548
      // 1eb: lload 3
      // 1ec: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: ldc2_w -328404157002966946
      // 1f5: lload 3
      // 1f6: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: astore 8
      // 1fd: bipush 3
      // 1fe: bipush 3
      // 1ff: ixor
      // 200: bipush 1
      // 201: dup
      // 202: pop2
      // 203: istore 9
      // 205: bipush 2
      // 206: bipush 5
      // 207: iand
      // 208: bipush 1
      // 209: dup
      // 20a: pop2
      // 20b: dup
      // 20c: istore 10
      // 20e: aload 8
      // 210: arraylength
      // 211: if_icmpge 2bf
      // 214: aload 7
      // 216: ldc2_w -328294267480106644
      // 219: lload 3
      // 21a: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: checkcast java/lang/Enum
      // 222: ldc2_w -330485079383354559
      // 225: lload 3
      // 226: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: aload 8
      // 22d: iload 10
      // 22f: aaload
      // 230: ldc2_w -328554314503131529
      // 233: lload 3
      // 234: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: iload 5
      // 23b: ifne 2c1
      // 23e: goto 24b
      // 241: ldc2_w -327067231203159548
      // 244: lload 3
      // 245: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: iload 5
      // 24d: ifne 2b4
      // 250: goto 25d
      // 253: ldc2_w -327067231203159548
      // 256: lload 3
      // 257: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: athrow
      // 25d: ifne 2a8
      // 260: goto 26d
      // 263: ldc2_w -327067231203159548
      // 266: lload 3
      // 267: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: aload 7
      // 26f: ldc2_w -328253851307793267
      // 272: lload 3
      // 273: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: aload 8
      // 27a: iload 10
      // 27c: aaload
      // 27d: ldc2_w -328554314503131529
      // 280: lload 3
      // 281: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: iload 5
      // 288: ifne 2bc
      // 28b: goto 298
      // 28e: ldc2_w -327067231203159548
      // 291: lload 3
      // 292: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: athrow
      // 298: ifeq 2b7
      // 29b: goto 2a8
      // 29e: ldc2_w -327067231203159548
      // 2a1: lload 3
      // 2a2: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: athrow
      // 2a8: iload 10
      // 2aa: bipush 3
      // 2ab: bipush 5
      // 2ac: iand
      // 2ad: dup
      // 2ae: dup
      // 2af: pop2
      // 2b0: iadd
      // 2b1: dup
      // 2b2: istore 9
      // 2b4: goto 2c1
      // 2b7: iinc 10 1
      // 2ba: iload 10
      // 2bc: goto 20e
      // 2bf: iload 9
      // 2c1: aload 8
      // 2c3: arraylength
      // 2c4: iload 5
      // 2c6: ifne 2ea
      // 2c9: if_icmplt 2ee
      // 2cc: goto 2d9
      // 2cf: ldc2_w -327067231203159548
      // 2d2: lload 3
      // 2d3: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: athrow
      // 2d9: bipush 5
      // 2da: bipush 3
      // 2db: ishr
      // 2dc: bipush 1
      // 2dd: goto 2ea
      // 2e0: ldc2_w -327067231203159548
      // 2e3: lload 3
      // 2e4: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: athrow
      // 2ea: dup
      // 2eb: pop2
      // 2ec: istore 9
      // 2ee: aload 7
      // 2f0: aload 8
      // 2f2: iload 9
      // 2f4: aaload
      // 2f5: bipush 5
      // 2f6: bipush 3
      // 2f7: ishr
      // 2f8: bipush 1
      // 2f9: dup
      // 2fa: pop2
      // 2fb: ldc2_w -330824088794174624
      // 2fe: lload 3
      // 2ff: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Ljava/lang/Enum; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: astore 6
      // 306: aload 6
      // 308: iload 5
      // 30a: ifne 33b
      // 30d: ifnonnull 33d
      // 310: goto 31d
      // 313: ldc2_w -327067231203159548
      // 316: lload 3
      // 317: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: athrow
      // 31d: aload 0
      // 31e: aload 2
      // 31f: bipush 3
      // 320: bipush 2
      // 321: ishr
      // 322: bipush 1
      // 323: dup
      // 324: pop2
      // 325: ldc2_w -326958605042102668
      // 328: lload 3
      // 329: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: goto 33b
      // 331: ldc2_w -327067231203159548
      // 334: lload 3
      // 335: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: athrow
      // 33b: astore 6
      // 33d: aload 6
      // 33f: ifnull 357
      // 342: new org/rusherhack/core/setting/Setting$ValueHolder
      // 345: dup
      // 346: aload 0
      // 347: aload 6
      // 349: invokespecial org/rusherhack/core/setting/Setting$ValueHolder.<init> (Lorg/rusherhack/core/setting/Setting;Ljava/lang/Object;)V
      // 34c: areturn
      // 34d: ldc2_w -327067231203159548
      // 350: lload 3
      // 351: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: athrow
      // 357: new org/rusherhack/core/command/exceptions/ArgumentException
      // 35a: dup
      // 35b: aload 0
      // 35c: ldc2_w -326728355716388503
      // 35f: lload 3
      // 360: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A73B74.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: aload 2
      // 366: sipush 10953
      // 369: ldc2_w 7064321748564430723
      // 36c: lload 3
      // 36d: lxor
      // 36e: pop2
      // 36f: pop
      // 370: ldc_w "Failed to set "
      // 373: dup_x2
      // 374: pop
      // 375: sipush 2428
      // 378: ldc2_w 2561614136596065329
      // 37b: lload 3
      // 37c: lxor
      // 37d: pop2
      // 37e: pop
      // 37f: ldc_w " to "
      // 382: swap
      // 383: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 388: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 38b: athrow
   }

   private Setting<?> Л(CommandProcessingSink param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A73B74.a J
      // 03: ldc2_w 70122007751482
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: aconst_null
      // 0c: astore 7
      // 0e: ldc2_w -2782997778427397998
      // 11: lload 2
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 17: aload 1
      // 18: ldc2_w -2782610425699123149
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink.getCurrentEntry ()Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor;
      // 21: ldc2_w -2782229604369895578
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getParsedArguments ()Ljava/util/LinkedHashMap;
      // 2a: ldc2_w -2781428282184174355
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/util/LinkedHashMap.values ()Ljava/util/Collection;
      // 33: ldc2_w -2781589409166454884
      // 36: lload 2
      // 37: pop2
      // 38: pop2
      // 39: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 3e: astore 0
      // 3f: istore 4
      // 41: aload 0
      // 42: ldc2_w -2782004103950400029
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4d: ifeq 86
      // 50: aload 0
      // 51: ldc2_w -2781324356971940419
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5c: dup
      // 5d: astore 5
      // 5f: iload 4
      // 61: ifeq 7c
      // 64: instanceof org/rusherhack/core/setting/Setting
      // 67: ifeq 41
      // 6a: goto 7a
      // 6d: ldc2_w -2783175282234544110
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: aload 5
      // 7c: checkcast org/rusherhack/core/setting/Setting
      // 7f: astore 7
      // 81: iload 4
      // 83: ifne 41
      // 86: aload 1
      // 87: ldc2_w -2781772348654891546
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink.getCommandData ()Lorg/rusherhack/core/command/CommandData;
      // 90: ldc2_w -2774764022493345514
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual org/rusherhack/core/command/CommandData.getCommand ()Lorg/rusherhack/core/command/AbstractCommand;
      // 99: dup
      // 9a: astore 5
      // 9c: iload 4
      // 9e: ifeq c9
      // a1: instanceof org/rusherhack/core/setting/Setting$SettingCommand
      // a4: ifeq d8
      // a7: goto b7
      // aa: ldc2_w -2783175282234544110
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: checkcast net/minecraft/class_151
      // b3: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b6: athrow
      // b7: aload 5
      // b9: goto c9
      // bc: ldc2_w -2783175282234544110
      // bf: lload 2
      // c0: pop2
      // c1: pop2
      // c2: checkcast net/minecraft/class_151
      // c5: invokestatic org/rusherhack/client/impl/C_A73B74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c8: athrow
      // c9: checkcast org/rusherhack/core/setting/Setting$SettingCommand
      // cc: dup
      // cd: astore 0
      // ce: ldc2_w -2782069724906364460
      // d1: lload 2
      // d2: pop2
      // d3: pop2
      // d4: invokevirtual org/rusherhack/core/setting/Setting$SettingCommand.getSetting ()Lorg/rusherhack/core/setting/Setting;
      // d7: areturn
      // d8: aload 7
      // da: areturn
   }

   static {
      b();
      long var0 = a ^ 61525314967459L;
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
      String var6 = "]pwügôdë\u0001\u001d¼7Êä\u0007Û(-OH¼Þ±x²\u008cvíð¡Ý\u001d\u0086Rã÷ÖJ$\u0004*)Iâjifö\u0014K¹%C\u0006ãËs8 \u009d¥Z\u00ad\u009e\u0017,`RË¬\"ËÉªùËl\u001eW7äÖu'Ì\u008b¬\u0082\u0084pL#ÊéÆ\u0015èb=ÉÚBÕjeZuñ¡$Kù\u008d\u0094\u0010xÿ1É³\u0013ø«µW\u0014D#Påq";
      int var8 = "]pwügôdë\u0001\u001d¼7Êä\u0007Û(-OH¼Þ±x²\u008cvíð¡Ý\u001d\u0086Rã÷ÖJ$\u0004*)Iâjifö\u0014K¹%C\u0006ãËs8 \u009d¥Z\u00ad\u009e\u0017,`RË¬\"ËÉªùËl\u001eW7äÖu'Ì\u008b¬\u0082\u0084pL#ÊéÆ\u0015èb=ÉÚBÕjeZuñ¡$Kù\u008d\u0094\u0010xÿ1É³\u0013ø«µW\u0014D#Påq"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[6];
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

                  var6 = "\\¨7\u0081\u0014\u0005\u0098uv1½\u008b_Ò/\"·F«\u009b\u001b\u0003\u009bÒ\u0010®%<\u008c\u0004ÏËV_^¿\u0007AÄµí";
                  var8 = "\\¨7\u0081\u0014\u0005\u0098uv1½\u008b_Ò/\"·F«\u009b\u001b\u0003\u009bÒ\u0010®%<\u008c\u0004ÏËV_^¿\u0007AÄµí".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7735;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A73B74", var10);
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
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A73B74" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 33;
               case 1 -> 49;
               case 2 -> 50;
               case 3 -> 35;
               case 4 -> 1;
               case 5 -> 6;
               case 6 -> 26;
               case 7 -> 58;
               case 8 -> 7;
               case 9 -> 30;
               case 10 -> 40;
               case 11 -> 54;
               case 12 -> 25;
               case 13 -> 22;
               case 14 -> 28;
               case 15 -> 41;
               case 16 -> 47;
               case 17 -> 11;
               case 18 -> 32;
               case 19 -> 9;
               case 20 -> 5;
               case 21 -> 0;
               case 22 -> 45;
               case 23 -> 55;
               case 24 -> 27;
               case 25 -> 34;
               case 26 -> 56;
               case 27 -> 20;
               case 28 -> 43;
               case 29 -> 63;
               case 30 -> 60;
               case 31 -> 15;
               case 32 -> 44;
               case 33 -> 23;
               case 34 -> 31;
               case 35 -> 21;
               case 36 -> 52;
               case 37 -> 3;
               case 38 -> 48;
               case 39 -> 42;
               case 40 -> 39;
               case 41 -> 12;
               case 42 -> 2;
               case 43 -> 10;
               case 44 -> 46;
               case 45 -> 57;
               case 46 -> 59;
               case 47 -> 19;
               case 48 -> 37;
               case 49 -> 16;
               case 50 -> 29;
               case 51 -> 38;
               case 52 -> 8;
               case 53 -> 17;
               case 54 -> 14;
               case 55 -> 4;
               case 56 -> 36;
               case 57 -> 18;
               case 58 -> 51;
               case 59 -> 13;
               case 60 -> 24;
               case 61 -> 53;
               case 62 -> 61;
               default -> 62;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "\u0003e52\u0014E\bj$}i]\u001bm-4";
      h[1] = "\u0019)\u0003\u0010Rhl\t\b\u001fC'\u0011\u0011\u001b\u0018Jny";
      h[2] = "x\u0011H(~ed\u000bJtdqt\b\u0001ecbrM\\cxd~\rH(_uc\u0017Fhk";
      h[3] = ")+5h>k\"$$'_e)/ }";
      h[4] = "DN\u001fL8\u0007XT\u001d\u0010\"\u0013HWV\u0001%\u0000N\u0012\u000b\u0007>\u0006BR\u001fL\u000f\u001c^Q+\u0007>\u0006BR\u001f";
      h[5] = "TNkfZ\r_Az)6\u000eQCxf\u001a";
      h[6] = boolean.class;
      i[6] = "java/lang/Boolean";
      h[7] = "vX\u001b\u0013\u001e\u000ejB\u0019O\u0004\u001azAR^\u0000\u0012|D\b\u0013\u0005\u0016iFRƨ";
      h[8] = "C+)\u0012\u0018~_1+N\u0002jO2`_\u0005yIw-S\u0007fM7*\u0012\u001ayC:+O\u0019bB>`\u007f\u0005fA8 X:yC:+O\u0019bB>\u001dU\u0004`";
      h[9] = "G\u0005\u000eUK\u001bL\n\u001f\u001a&\u001bL\u0017\u000b";
      h[10] = "0W;#luEw0,}:$y;'y`P";
      h[11] = "\u007f^\u0004F?\u000e\u007f^\u0013\u001a3\u0001e\u0015\u0013\u00043\u0014bdA]c";
      h[12] = "w\ra_~pk\u0017c\u0003dd{\u0014(\u0012`l}\u0011r_ehh\u0013(°";
      h[13] = "MCW\u0017 \u0017FLFXM\u0013FPr\u0013\u007f\u000eBLB\u0013";
      h[14] = "F\u000ff\u0012&MZ\u0015dN<YJ\u0016/_;JLSoS QO\u0014b] QF\u0013/H-HLSOS QO\u0014b] QF\u0013";
      h[15] = "\u00180- Tq\u0013?<o?s\u0007<";
      h[16] = "7\r\u000b\r^=+\u0017\tQD);\u0014B@@!=\u0011\u0018\rE%(\u0013B҇";
      h[17] = int.class;
      i[17] = "java/lang/Integer";
      h[18] = "G\u0011fqg$[\u000bd-}0K\b/<z#MMb0x<I\reqe#G\u0000d,f8F\u0004/\u001cz<E\u0002o;E#G\u0000d,f8F\u0004R6{:\f.d+}>L3s0v4[\u0010n-";
      h[19] = "cMB\u0016mr}EXY\u000fngGQ\u0013\u000bfzDy\u00163";
      h[20] = "V\bh\u001cE\rH\u0000rS(\u0017P\u0005{\u001e\u001f\u0011S\u0007";
      h[21] = "%X\u0002Wm\u0011;P\u0018\u0018\n\u0010*K\u0015B,\u0016";
      h[22] = "Jc\u0015\u0018.\u0006Vy\u0017D4\u0012Fz\\U3\u0001@?\u0011Y1\u001eD\u007f\u0016\u0018\u001f\u001cH|\u0013X87De\u0013";
      h[23] = "cO\u0016#\u0001m\u007fU\u0014\u007f\u001byoV_n\u001cji\u0013\u0002h\u0007leS\u0016# }xI\u0018c\u0014<_X\u0005y\u001avk~\u001e`\u001eybY";
      h[24] = "CH@\u000ec!_RBRy5OQ\tC~&I\u0014DO|9MTC\u000eP6_NUAr oUJMp:H";
      h[25] = "Y,x\u00000FE6z\\*RU51M-ASpjZ+_Ep\\A.\\D\u000bkG.@";
      h[26] = "\u0002\n\u000fe'n\u001c\u0002\u0015*Az\u001b\u00034ey";
      h[27] = "a]\u0002\u0017TB\u007fU\u0018X6^xH";
      h[28] = "}\u0015f0Pnc\u001d|\u007f2ry\u001fu56zd\u001cC4\n";
      h[29] = "?/f\u000b?\u000f#5dW%\u001b36/F\"\b5stQ$\u0016#sRQ?\u0013>:TQ$\u0016#";
      h[30] = "\u001c\u001fm\u00180J\u0002\u0017wWMZ\u0002";
      h[31] = "u&\u001b\u0002I8i<\u0019^S,y?ROT?\u007fz\u000fIO9s:\u001b\u0002h9h=\u0012Kh(n \u0015B\\";
      h[32] = "FlGoS[ZvE3IOJu\u000e\"N\\L0S$UZ@pGorK]jI/F\n\u007f\u007fL4DfFrD$S";
      h[33] = "\n\u001fVry\u0004[D79k\u0010W\u00027~r\u0015\u0006\u0014G/)tF\u001cI-a\u0017\b\u0007\u000eB";
      h[34] = "t\r#\u0013t\u001e.V|\u0006\u0012\f \u0016F\u0004v\u001e j\"\rm\u00072\u0001\u007f\fiRM";
      h[35] = "\tG\u0018\u0015u\u0005\tCLA\nP_Q>\u001bqGVD\u0003$c[O@rFk^\u0002G\u0002\u00170?";
      h[36] = "*Fd\u000e3+3\u0018|GJz4N}\u00176|2#j\u000e.&rDm\u000e3$H";
      h[37] = "Wff)5J_lv-D\u0005Rar ?{V:?px\u001e\u0007ic D";
      h[38] = "KWN\u001bi\u0017\u001a\f/Fz\u001a\u001eRTjl\u0001\u0010LB`j\u001c\u001a6\u0013JbW\u001dFB\u0011\u0003[\u0019N\u0015W\u007fY\u0016U\u0010+";
      h[39] = "\n0;tg!\r0&v] \n0#Ig&\u0018$ \":'\u001cq_";
      h[40] = "agSAf\t#%UV\u001b\u00142'}A~\u001e6=Zjr\u00076[X\u0017a@c`T[{\u0001_";
      h[41] = "fcPoqM,|\u0006?\u0018\u001d:x\u000enq\u0011\u0003v\u000e~uwaq\u00129d\u000bc~\t<\u0018";
      h[42] = "}'=\u000f+|*/7UUӫMa$Tew=0\u007f5i|,m/E8'M";
      h[43] = "l\b:B\u0011\u0006=[f\u0012-\u0002}Zp\u0016Q\u0004{7g\u000fI^;P`\u000fT\\\u0001";
      h[44] = "jz`u0c?phyHmhgAd4~d}u\tqe>e|t+>ap\u001a";
      h[45] = "q59P+\u0003v5$R\u0011\u0004u>\u001b\u0000a\u0018\u001cy3\u0015+\u0018`{<\u000e.d";
      h[46] = "#\u001c\u0019\u0013wp5\u0010_\f\u001e|;\u001c\u001a\u0018bz=q\r\u0001z }\u0016\n\u0001g\"G";
      h[47] = "6dS\u0018{.;zP\u001b\u0015|:wi\u001ai\u001f3kK\u0015|r%g\r\n\u0015";
      h[48] = "\u001dpQ0YS\b$\u00199)ēw'\u0006$\u0013K\u000b%\t?\u00167";
      h[49] = "f\u001ev\"\u0006->\bi-kqu\u001cn;\u0002r\u000f\u001b4e\u001bgdA`>S\u0016";
      h[50] = "\u0002ctDYs\u0015=6Oaa\u0003'UT\u001bu\u00037DG\u000es\u000b6kA\u001a\u000e\u00028dY\u0010?\n2t]a";
      h[51] = "?p1\u0019\u001a0>t(Mv\u001e\u0018J\u0016)!\u0010\u0016VQ\u0012\u001440``\u001f\n73";
      h[52] = ":[\u00024l9x\u0019\u0004#\u0011$i\u001b,.k1i\u0001\u001b\u001ew7~\u0016g?)2}_\u001a(wpvg";
      h[53] = "9*>\u001f$Ttta\u0000\u001cɲ\u0004tb\u001e{\u0016v6 \u0018lk8+?Kv\u001bip^\u001ew\u001a?q9\u0001c\u000bnJ";
      h[54] = "#j\u00153c\u0007~i\u00164\u0011\u0011-<w5q\u0007%/\u001chp\u0003pPKaiB=,InrGA";
      h[55] = "\u0000o\r9K&Jp[i\"bRwJ8er;/Y-\u0018`G-V6\u001d\u001c\u0000o\r9K&Jp[i\"";
      h[56] = "s2UFo\u0018)i\nS\t\n')(Ql\bJi\u000fY9\u000f:8T8";
      h[57] = "e@W9fZ(\u001e\b&^ѶX\u001e\u000b89\u0018*\\I>.eaG\f#8\u0018;\u001cS6^";
      h[58] = "wy\u001aY\tP }\f\bhB$j*Q\u0015H\u0002q\u0001L\u0014D/j\u001c7WH\"g\u001f]V\u0015'|g";
      h[59] = "\t\u0019?;\u000f?XB^w\u0002\u000bR\u00073q.&N\u0015^7\u0004.\u0005\u0012.f_O";
      h[60] = "`Y@\"\tS-\u0007\u001f=1\u0005]\t\u001b9_\u0010;ZJ\u007fNlm\u0002_(M\n>S\u001991";
      h[61] = "H\u0014?A]#\u0012O`T;&\u0018\t\u007fRe7\u0015\u000ei?\u0007?\u0010CnOVdqOjG\u0001\"\rMe\\\u0004^K\u0013{[D5\u0016\u0012\u007f\u000e;";
      h[62] = "\u0015$HnOcD\u007f)?^^L=U/%/G=\u0013\"Y-H&\u0016^";
      h[63] = "V$o?C\u0019Cp'63\u0090<s8+\t\u0001@q70\f}";
      h[64] = "\u0000Lnd#y\tJzxZ{\u0004qt\u007f>j(DnnZ;\u0002L%i*jY-)b;7\t]x9Z";
      h[65] = "TI}a\u0015\u0011\u0005\u0012\u001c:\u0018\u0007\u0014A}7\u0004aY\u0011v5\u000e\u0001\nFxo\u007f]\u0006P&-\u0003_\tK#Q";
      h[66] = "_\u0014X\u0002\u0007a\u0015[\u0000X=-nX[\u0002\rk\u001e\t\u0000c\u0001`\u000fTP\u0013P;n";
      h[67] = "l\u001e*|Z\u00144\b5s7Il\u0015>\u0003\u000bNd@9sZ\u0015\u0005";
      h[68] = "K`\u001aY+KG,\u0000\u0018\u0017\u001fH-+\u0005r\u0015L7\fbx\tUm\u0011[kKYk`";
      h[69] = "SfX(0a^%I3UjZdc-)dP~_U7`Th]e.>L!$";
      h[70] = "h\u007fB\u0013\u0007[h{\u0016Gx\u0019:oS\u0011&\b7hE|D\u00002%B\f\u0015[S)F\u0004B\u001d/+I\u001fGa:{Q\u0003\u0015ZbmN\fx";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(253634103660825L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(253634103660825L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = f(253634103660825L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'i' && var8 != 'p' && var8 != 'K' && var8 != 197) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A73B74" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
