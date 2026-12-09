package org.rusherhack.client.impl;

import java.io.ByteArrayOutputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.DeflaterOutputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_89004C extends ToggleableModule {
   private static final int ΰ = 1;
   private final SecureRandom Ӏ;
   private final BooleanSetting Ƅ;
   private static final String ɞ;
   private static final byte j = 1;
   private static final int Н;
   private final BooleanSetting L;
   private final BooleanSetting Ǩ;
   private static final int ʨ;
   private final StringSetting щ;
   private static final int Ֆ;
   private final NumberSetting<Integer> Σ;
   private final AtomicBoolean ɿ;
   private final BooleanSetting ӱ;
   private static final long a = C_D10D50.a(-3184481753848164403L, 4214432298899118511L, MethodHandles.lookup().lookupClass()).a(10630603236868L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] k = new Object[175];
   private static final String[] l = new String[175];

   private String p(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 62904981927204
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4362330486732444049
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -4373284977871258360
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 021: ldc2_w -4363510131824154252
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: checkcast java/nio/charset/Charset
      // 02a: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 02d: dup
      // 02e: astore 0
      // 02f: ldc2_w -4373501344631324906
      // 032: lload 2
      // 033: invokedynamic c (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: dup
      // 039: astore 5
      // 03b: arraylength
      // 03c: aload 0
      // 03d: arraylength
      // 03e: aload 4
      // 040: ifnonnull 06e
      // 043: if_icmpge 06c
      // 046: goto 056
      // 049: ldc2_w -4377271977986535299
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/lang/Throwable
      // 052: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 055: athrow
      // 056: bipush 3
      // 057: bipush 5
      // 058: iand
      // 059: dup
      // 05a: dup
      // 05b: pop2
      // 05c: goto 070
      // 05f: ldc2_w -4377271977986535299
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/Throwable
      // 068: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06b: athrow
      // 06c: bipush 0
      // 06d: bipush 1
      // 06e: dup
      // 06f: pop2
      // 070: istore 7
      // 072: iload 7
      // 074: ifeq 089
      // 077: aload 5
      // 079: goto 08a
      // 07c: ldc2_w -4377271977986535299
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: checkcast java/lang/Throwable
      // 085: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 088: athrow
      // 089: aload 0
      // 08a: astore 6
      // 08c: sipush 17306
      // 08f: sipush 4339
      // 092: ldc2_w 6582808016415866149
      // 095: lload 2
      // 096: lxor
      // 097: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Module_89004C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: bipush 1
      // 09d: dup
      // 09e: pop2
      // 09f: newarray 8
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: astore 0
      // 0a5: ldc2_w 7296043633668143455
      // 0a8: lload 2
      // 0a9: lxor
      // 0aa: pop2
      // 0ab: pop
      // 0ac: ldc "<enc:16ae647d>"
      // 0ae: aload 1
      // 0af: ldc2_w -4362064198291360418
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield org/rusherhack/client/impl/Module_89004C.Ӏ Ljava/security/SecureRandom;
      // 0b8: aload 0
      // 0b9: ldc2_w -4374693589554335087
      // 0bc: lload 2
      // 0bd: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -4373748169003703008
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/String
      // 0cb: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0ce: ldc2_w -4374050160042266565
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/String
      // 0d7: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 0da: astore 5
      // 0dc: aload 6
      // 0de: aload 5
      // 0e0: dup_x1
      // 0e1: bipush 3
      // 0e2: bipush 1
      // 0e3: ishr
      // 0e4: dup
      // 0e5: dup
      // 0e6: pop2
      // 0e7: aload 1
      // 0e8: ldc2_w -4374821771138996220
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/client/impl/Module_89004C.Փ ()Ljavax/crypto/spec/SecretKeySpec;
      // 0f1: new javax/crypto/spec/GCMParameterSpec
      // 0f4: dup
      // 0f5: sipush 10470
      // 0f8: ldc2_w 9125674420640679230
      // 0fb: lload 2
      // 0fc: lxor
      // 0fd: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Module_89004C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: bipush 1
      // 103: dup
      // 104: pop2
      // 105: aload 0
      // 106: invokespecial javax/crypto/spec/GCMParameterSpec.<init> (I[B)V
      // 109: ldc2_w -4377481187162325240
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/security/spec/AlgorithmParameterSpec
      // 112: checkcast java/security/Key
      // 115: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 118: ldc2_w -4377158068308288145
      // 11b: lload 2
      // 11c: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: astore 5
      // 123: bipush 2
      // 124: bipush 1
      // 125: dup
      // 126: pop2
      // 127: aload 0
      // 128: arraylength
      // 129: iadd
      // 12a: aload 5
      // 12c: arraylength
      // 12d: iadd
      // 12e: ldc2_w -4360468709146900685
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: invokestatic java/nio/ByteBuffer.allocate (I)Ljava/nio/ByteBuffer;
      // 137: astore 6
      // 139: iload 7
      // 13b: aload 6
      // 13d: dup_x1
      // 13e: bipush 3
      // 13f: bipush 5
      // 140: iand
      // 141: dup
      // 142: dup
      // 143: pop2
      // 144: ldc2_w -4363907891803348322
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokevirtual java/nio/ByteBuffer.put (B)Ljava/nio/ByteBuffer;
      // 14d: pop
      // 14e: aload 4
      // 150: ifnonnull 17d
      // 153: ifeq 17c
      // 156: goto 166
      // 159: ldc2_w -4377271977986535299
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast java/lang/Throwable
      // 162: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 165: athrow
      // 166: bipush 5
      // 167: bipush 2
      // 168: ishr
      // 169: dup
      // 16a: dup
      // 16b: pop2
      // 16c: goto 180
      // 16f: ldc2_w -4377271977986535299
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast java/lang/Throwable
      // 178: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17b: athrow
      // 17c: bipush 0
      // 17d: bipush 1
      // 17e: dup
      // 17f: pop2
      // 180: ldc2_w -4363907891803348322
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: invokevirtual java/nio/ByteBuffer.put (B)Ljava/nio/ByteBuffer;
      // 189: aload 6
      // 18b: aload 0
      // 18c: ldc2_w -4363394584618766078
      // 18f: lload 2
      // 190: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: aload 6
      // 197: aload 5
      // 199: ldc2_w -4363394584618766078
      // 19c: lload 2
      // 19d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: pop
      // 1a3: pop2
      // 1a4: ldc2_w -4374575918870599649
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokestatic java/util/Base64.getUrlEncoder ()Ljava/util/Base64$Encoder;
      // 1ad: ldc2_w -4374511843644727243
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual java/util/Base64$Encoder.withoutPadding ()Ljava/util/Base64$Encoder;
      // 1b6: aload 6
      // 1b8: ldc2_w -4362976555887129420
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: invokevirtual java/nio/ByteBuffer.array ()[B
      // 1c1: ldc2_w -4373946905405678746
      // 1c4: lload 2
      // 1c5: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: sipush 19487
      // 1cd: ldc2_w 7506197351668790995
      // 1d0: lload 2
      // 1d1: lxor
      // 1d2: pop2
      // 1d3: pop
      // 1d4: ldc "=RH="
      // 1d6: swap
      // 1d7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1dc: areturn
   }

   private String Ϯ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 133745760047630
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7232678862283999557
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 7230015181256024061
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_89004C.щ Lorg/rusherhack/core/setting/StringSetting;
      // 021: ldc2_w 7231973271272649389
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/String
      // 02d: ldc2_w 7234870949169728989
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/String.isBlank ()Z
      // 036: aload 4
      // 038: ifnonnull 068
      // 03b: ifne 080
      // 03e: goto 04e
      // 041: ldc2_w 7235752714180360023
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 0
      // 04f: ldc2_w 7234870949169728989
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual java/lang/String.isBlank ()Z
      // 058: goto 068
      // 05b: ldc2_w 7235752714180360023
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: checkcast java/lang/Throwable
      // 064: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 067: athrow
      // 068: aload 4
      // 06a: ifnonnull 0bd
      // 06d: ifeq 08f
      // 070: goto 080
      // 073: ldc2_w 7235752714180360023
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/Throwable
      // 07c: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07f: athrow
      // 080: aconst_null
      // 081: areturn
      // 082: ldc2_w 7235752714180360023
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/lang/Throwable
      // 08b: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08e: athrow
      // 08f: aload 1
      // 090: aload 0
      // 091: ldc2_w 7231686306094953162
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast java/lang/String
      // 09a: invokevirtual org/rusherhack/client/impl/Module_89004C.p (Ljava/lang/String;)Ljava/lang/String;
      // 09d: dup
      // 09e: astore 0
      // 09f: aload 4
      // 0a1: ifnonnull 1a4
      // 0a4: ldc2_w 7234564274423403861
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual java/lang/String.length ()I
      // 0ad: goto 0bd
      // 0b0: ldc2_w 7235752714180360023
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/Throwable
      // 0b9: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bc: athrow
      // 0bd: aload 1
      // 0be: ldc2_w 7233085734643075908
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getfield org/rusherhack/client/impl/Module_89004C.Σ Lorg/rusherhack/core/setting/NumberSetting;
      // 0c7: ldc2_w 7231973271272649389
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d0: checkcast java/lang/Integer
      // 0d3: ldc2_w 7231549750390897292
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual java/lang/Integer.intValue ()I
      // 0dc: if_icmple 1a3
      // 0df: aload 1
      // 0e0: ldc2_w 7233408988000781830
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield org/rusherhack/client/impl/Module_89004C.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e9: ldc2_w 7231973271272649389
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f2: checkcast java/lang/Boolean
      // 0f5: ldc2_w 7235397781339377028
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fe: aload 4
      // 100: ifnonnull 140
      // 103: goto 113
      // 106: ldc2_w 7235752714180360023
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/Throwable
      // 10f: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 112: athrow
      // 113: ifeq 1a1
      // 116: goto 126
      // 119: ldc2_w 7235752714180360023
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/Throwable
      // 122: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 125: athrow
      // 126: aload 0
      // 127: ldc2_w 7234564274423403861
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual java/lang/String.length ()I
      // 130: goto 140
      // 133: ldc2_w 7235752714180360023
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: checkcast java/lang/Throwable
      // 13c: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13f: athrow
      // 140: aload 1
      // 141: ldc2_w 7233085734643075908
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: getfield org/rusherhack/client/impl/Module_89004C.Σ Lorg/rusherhack/core/setting/NumberSetting;
      // 14a: ldc2_w 7231973271272649389
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 153: ldc2_w 7232906644982156326
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 15c: sipush 23832
      // 15f: ldc2_w 3440500450009121018
      // 162: lload 2
      // 163: lxor
      // 164: pop2
      // 165: pop
      // 166: ldc_w "Encrypted message is too long for chat: "
      // 169: dup_x2
      // 16a: pop
      // 16b: ldc_w "/"
      // 16e: swap
      // 16f: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 174: ldc2_w 7234619105754270331
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 17d: ldc2_w 7229726697981274280
      // 180: lload 2
      // 181: pop2
      // 182: pop2
      // 183: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 186: ldc2_w 7234977642400698398
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_124
      // 18f: invokevirtual net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 192: ldc2_w 7232762666925558234
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: checkcast net/minecraft/class_2583
      // 19b: checkcast java/lang/String
      // 19e: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;Lnet/minecraft/class_2583;)V
      // 1a1: aconst_null
      // 1a2: areturn
      // 1a3: aload 0
      // 1a4: areturn
      // 1a5: astore 0
      // 1a6: aload 1
      // 1a7: ldc2_w 7235074121000062734
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 1b0: sipush 1499
      // 1b3: ldc2_w 8672114218786510881
      // 1b6: lload 2
      // 1b7: lxor
      // 1b8: pop2
      // 1b9: pop
      // 1ba: ldc_w "Failed to encrypt chat message"
      // 1bd: ldc2_w 7234772923772977674
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast java/lang/String
      // 1c6: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1c9: bipush 2
      // 1ca: bipush 3
      // 1cb: ixor
      // 1cc: dup
      // 1cd: dup
      // 1ce: pop2
      // 1cf: anewarray 344
      // 1d2: bipush 1
      // 1d3: dup
      // 1d4: pop2
      // 1d5: dup
      // 1d6: bipush 5
      // 1d7: bipush 3
      // 1d8: ishr
      // 1d9: bipush 1
      // 1da: dup
      // 1db: pop2
      // 1dc: aload 0
      // 1dd: aastore
      // 1de: ldc2_w 7233552221574257231
      // 1e1: lload 2
      // 1e2: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: aload 1
      // 1e8: ldc2_w 7233408988000781830
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: getfield org/rusherhack/client/impl/Module_89004C.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f1: ldc2_w 7231973271272649389
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fa: checkcast java/lang/Boolean
      // 1fd: ldc2_w 7235397781339377028
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 206: ifeq 25f
      // 209: sipush 26761
      // 20c: ldc2_w 4222013412587681130
      // 20f: lload 2
      // 210: lxor
      // 211: pop2
      // 212: pop
      // 213: ldc_w "Failed to encrypt chat message"
      // 216: ldc2_w 7235651199976557716
      // 219: lload 2
      // 21a: pop2
      // 21b: pop2
      // 21c: checkcast java/lang/String
      // 21f: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 222: ldc2_w 7234619105754270331
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 22b: ldc2_w 7229726697981274280
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 234: ldc2_w 7234977642400698398
      // 237: lload 2
      // 238: pop2
      // 239: pop2
      // 23a: checkcast net/minecraft/class_124
      // 23d: invokevirtual net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 240: ldc2_w 7232762666925558234
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: checkcast net/minecraft/class_2583
      // 249: checkcast java/lang/String
      // 24c: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;Lnet/minecraft/class_2583;)V
      // 24f: goto 25f
      // 252: ldc2_w 7235752714180360023
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: checkcast java/lang/Throwable
      // 25b: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 25e: athrow
      // 25f: aconst_null
      // 260: areturn
   }

   @Subscribe
   private void Ի(EventAddChat param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 84963367016432
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6799986867335738181
      // 00b: lload 2
      // 00c: invokedynamic c (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -6798008583381804157
      // 01b: lload 2
      // 01c: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -6799567108010625197
      // 024: lload 2
      // 025: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -6802829003097257862
      // 030: lload 2
      // 031: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ifne 044
      // 039: return
      // 03a: ldc2_w -6803608474132270423
      // 03d: lload 2
      // 03e: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w -6802123025387169785
      // 048: lload 2
      // 049: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w -6798311515568088107
      // 051: lload 2
      // 052: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w -6797666494848971290
      // 05a: lload 2
      // 05b: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: dup
      // 061: astore 0
      // 062: sipush 19987
      // 065: ldc2_w 6130072478626567700
      // 068: lload 2
      // 069: lxor
      // 06a: invokedynamic x (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -6797800112402918015
      // 072: lload 2
      // 073: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: dup
      // 079: istore 8
      // 07b: bipush -1
      // 07c: bipush 1
      // 07d: dup
      // 07e: pop2
      // 07f: if_icmpne 08d
      // 082: return
      // 083: ldc2_w -6803608474132270423
      // 086: lload 2
      // 087: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: bipush 3
      // 08f: bipush 4
      // 090: iand
      // 091: bipush 1
      // 092: dup
      // 093: pop2
      // 094: ldc2_w -6797371019024661683
      // 097: lload 2
      // 098: invokedynamic c (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerMessage; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: dup
      // 09e: astore 7
      // 0a0: instanceof org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 0a3: aload 4
      // 0a5: ifnonnull 0e5
      // 0a8: ifeq 0e9
      // 0ab: goto 0b8
      // 0ae: ldc2_w -6803608474132270423
      // 0b1: lload 2
      // 0b2: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 5
      // 0ba: ldc2_w -6799176234181254773
      // 0bd: lload 2
      // 0be: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w -6799567108010625197
      // 0c6: lload 2
      // 0c7: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: checkcast java/lang/Boolean
      // 0cf: ldc2_w -6802829003097257862
      // 0d2: lload 2
      // 0d3: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: goto 0e5
      // 0db: ldc2_w -6803608474132270423
      // 0de: lload 2
      // 0df: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: ifne 0e9
      // 0e8: return
      // 0e9: aload 0
      // 0ea: iload 8
      // 0ec: ldc2_w -6803539722617174771
      // 0ef: lload 2
      // 0f0: invokedynamic C (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc_w "F"
      // 0f8: ldc2_w -6802362578286573580
      // 0fb: lload 2
      // 0fc: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: bipush 2
      // 102: bipush 1
      // 103: dup
      // 104: pop2
      // 105: ldc2_w -6802942600821090728
      // 108: lload 2
      // 109: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;IJJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: bipush 3
      // 10f: bipush 3
      // 110: ixor
      // 111: bipush 1
      // 112: dup
      // 113: pop2
      // 114: aaload
      // 115: astore 6
      // 117: aload 5
      // 119: aload 6
      // 11b: ldc2_w -6800423628810075142
      // 11e: lload 2
      // 11f: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: dup
      // 125: astore 6
      // 127: aload 4
      // 129: ifnonnull 14f
      // 12c: ifnonnull 13d
      // 12f: goto 13c
      // 132: ldc2_w -6803608474132270423
      // 135: lload 2
      // 136: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: return
      // 13d: aload 0
      // 13e: bipush 3
      // 13f: bipush 3
      // 140: ixor
      // 141: bipush 1
      // 142: dup
      // 143: pop2
      // 144: iload 8
      // 146: ldc2_w -6800306650358701218
      // 149: lload 2
      // 14a: invokedynamic C (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w -6800454393326585531
      // 152: lload 2
      // 153: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: astore 0
      // 159: aload 4
      // 15b: ifnonnull 1f0
      // 15e: aload 7
      // 160: aload 0
      // 161: sipush 17584
      // 164: ldc2_w 4813857859995819173
      // 167: lload 2
      // 168: lxor
      // 169: invokedynamic x (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ldc2_w -6803805937964381846
      // 171: lload 2
      // 172: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc2_w -6800454393326585531
      // 17a: lload 2
      // 17b: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w -6798507598105876159
      // 183: lload 2
      // 184: invokedynamic þ (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: ldc2_w -6797213012578941199
      // 18c: lload 2
      // 18d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w -6801588843303165483
      // 195: lload 2
      // 196: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 0
      // 19c: aload 6
      // 19e: ldc2_w -6800454393326585531
      // 1a1: lload 2
      // 1a2: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ldc2_w -6801588843303165483
      // 1aa: lload 2
      // 1ab: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: pop2
      // 1b1: instanceof org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 1b4: ifeq 1e5
      // 1b7: goto 1c4
      // 1ba: ldc2_w -6803608474132270423
      // 1bd: lload 2
      // 1be: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 0
      // 1c5: ldc2_w -6803502390528087654
      // 1c8: lload 2
      // 1c9: invokedynamic þ (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ldc2_w -6797213012578941199
      // 1d1: lload 2
      // 1d2: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: pop
      // 1d8: goto 1e5
      // 1db: ldc2_w -6803608474132270423
      // 1de: lload 2
      // 1df: invokedynamic c (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: aload 1
      // 1e6: aload 0
      // 1e7: ldc2_w -6800602091572254797
      // 1ea: lload 2
      // 1eb: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: return
   }

   private String Ӫ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 03: ldc2_w 17852165038718
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6066289883920087349
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6063609921373630349
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_89004C.щ Lorg/rusherhack/core/setting/StringSetting;
      // 21: ldc2_w 6065584293615452893
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/String
      // 2d: aload 4
      // 2f: ifnonnull 6b
      // 32: ldc2_w 6059317678806285741
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/String.isBlank ()Z
      // 3b: ifeq 5d
      // 3e: goto 4e
      // 41: ldc2_w 6060410619498710823
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: aconst_null
      // 4f: areturn
      // 50: ldc2_w 6060410619498710823
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: checkcast java/lang/Throwable
      // 59: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5c: athrow
      // 5d: aload 1
      // 5e: aload 0
      // 5f: ldc2_w 6060122522956671422
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: checkcast java/lang/String
      // 68: invokevirtual org/rusherhack/client/impl/Module_89004C.ʏ (Ljava/lang/String;)Ljava/lang/String;
      // 6b: areturn
      // 6c: pop
      // 6d: aconst_null
      // 6e: areturn
   }

   private static byte[] a(byte[] var0) {
      long var1 = a ^ 97617838480895L;
      byte[] var5 = var0;
      long var10000 = -1464089382696221004L;
      String var11 = Module_A8CD24.i();
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      String var3 = var11;
      DeflaterOutputStream var9 = new DeflaterOutputStream(var4);

      try {
         e<"C">(var9, var5, -1469604012650150311L, var1);
      } catch (Throwable var8) {
         label20: {
            try {
               long var10001 = -1470816163853446609L;
               var9.close();
            } catch (Throwable var7) {
               var12 = var7;
               break label20;
            }

            var12 = var8;
            if (var3 == null) {
               throw var8;
            }
         }

         Throwable var10 = var12;
         long var10003 = -1465891487742388212L;
         var8.addSuppressed(var10);
         throw var8;
      }

      long var10002 = -1470816163853446609L;
      var9.close();
      long var13 = -1472220783823275555L;
      return var4.toByteArray();
   }

   private String ʏ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 59001834082385
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7350137476804119322
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: sipush 19987
      // 01b: ldc2_w 6129993514915500469
      // 01e: lload 2
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc "=RH="
      // 024: ldc2_w 7351607596840280321
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: checkcast java/lang/String
      // 02d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 030: ifne 05e
      // 033: new java/lang/IllegalArgumentException
      // 036: dup
      // 037: sipush 31893
      // 03a: ldc2_w 4589721874377843510
      // 03d: lload 2
      // 03e: lxor
      // 03f: pop2
      // 040: pop
      // 041: ldc_w "Missing prefix"
      // 044: ldc2_w 7364931730758913739
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast java/lang/String
      // 04d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 050: athrow
      // 051: ldc2_w 7365006950025786632
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast java/lang/Throwable
      // 05a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05d: athrow
      // 05e: ldc2_w 7365540562635085352
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokestatic java/util/Base64.getUrlDecoder ()Ljava/util/Base64$Decoder;
      // 067: aload 0
      // 068: sipush 19987
      // 06b: ldc2_w 6129993514915500469
      // 06e: lload 2
      // 06f: lxor
      // 070: pop2
      // 071: pop
      // 072: ldc "=RH="
      // 074: ldc2_w 7365947175037376266
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: invokevirtual java/lang/String.length ()I
      // 07d: ldc2_w 7364933796224238252
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 086: ldc2_w 7351524736193488573
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast java/lang/String
      // 08f: invokevirtual java/util/Base64$Decoder.decode (Ljava/lang/String;)[B
      // 092: dup
      // 093: astore 0
      // 094: aload 4
      // 096: ifnonnull 0e9
      // 099: arraylength
      // 09a: sipush 6685
      // 09d: ldc2_w 3063627347517903537
      // 0a0: lload 2
      // 0a1: lxor
      // 0a2: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Module_89004C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: bipush 1
      // 0a8: dup
      // 0a9: pop2
      // 0aa: if_icmpgt 0e8
      // 0ad: goto 0bd
      // 0b0: ldc2_w 7365006950025786632
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/Throwable
      // 0b9: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bc: athrow
      // 0bd: new java/lang/IllegalArgumentException
      // 0c0: dup
      // 0c1: sipush 14272
      // 0c4: ldc2_w 478965928275699834
      // 0c7: lload 2
      // 0c8: lxor
      // 0c9: pop2
      // 0ca: pop
      // 0cb: ldc_w "Invalid payload"
      // 0ce: ldc2_w 7365742374242369621
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/String
      // 0d7: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0da: athrow
      // 0db: ldc2_w 7365006950025786632
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast java/lang/Throwable
      // 0e4: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: ldc2_w 7363622587542211231
      // 0ec: lload 2
      // 0ed: invokedynamic c (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: dup
      // 0f3: astore 0
      // 0f4: ldc2_w 7351135424432166061
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual java/nio/ByteBuffer.get ()B
      // 0fd: ldc2_w 7350681557666102659
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: invokestatic java/lang/Byte.toUnsignedInt (B)I
      // 106: dup
      // 107: istore 5
      // 109: bipush 2
      // 10a: bipush 3
      // 10b: ixor
      // 10c: dup
      // 10d: dup
      // 10e: pop2
      // 10f: if_icmpeq 13c
      // 112: new java/lang/IllegalArgumentException
      // 115: dup
      // 116: iload 5
      // 118: sipush 5756
      // 11b: ldc2_w 1328461101257476555
      // 11e: lload 2
      // 11f: lxor
      // 120: pop2
      // 121: pop
      // 122: ldc_w "Unsupported version: "
      // 125: swap
      // 126: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 12b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 12e: athrow
      // 12f: ldc2_w 7365006950025786632
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/Throwable
      // 138: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13b: athrow
      // 13c: aload 0
      // 13d: dup
      // 13e: ldc2_w 7351135424432166061
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual java/nio/ByteBuffer.get ()B
      // 147: istore 5
      // 149: sipush 19181
      // 14c: ldc2_w 5297254376564802127
      // 14f: lload 2
      // 150: lxor
      // 151: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Module_89004C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: bipush 1
      // 157: dup
      // 158: pop2
      // 159: newarray 8
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: dup
      // 15f: astore 6
      // 161: ldc2_w 7352093336255471800
      // 164: lload 2
      // 165: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 0
      // 16b: dup
      // 16c: ldc2_w 7353029987445683251
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: invokevirtual java/nio/Buffer.remaining ()I
      // 175: newarray 8
      // 177: bipush 1
      // 178: dup
      // 179: pop2
      // 17a: dup
      // 17b: astore 0
      // 17c: ldc2_w 7352093336255471800
      // 17f: lload 2
      // 180: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: sipush 16093
      // 188: ldc2_w 5708605476101316976
      // 18b: lload 2
      // 18c: lxor
      // 18d: pop2
      // 18e: pop
      // 18f: ldc_w "AES/GCM/NoPadding"
      // 192: ldc2_w 7364931730758913739
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: checkcast java/lang/String
      // 19b: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19e: ldc2_w 7366002307994359118
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast java/lang/String
      // 1a7: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 1aa: astore 7
      // 1ac: aload 0
      // 1ad: aload 7
      // 1af: dup_x1
      // 1b0: bipush 2
      // 1b1: bipush 1
      // 1b2: dup
      // 1b3: pop2
      // 1b4: aload 1
      // 1b5: ldc2_w 7366919601191112049
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: invokevirtual org/rusherhack/client/impl/Module_89004C.Փ ()Ljavax/crypto/spec/SecretKeySpec;
      // 1be: new javax/crypto/spec/GCMParameterSpec
      // 1c1: dup
      // 1c2: sipush 20232
      // 1c5: ldc2_w 8848483808642189218
      // 1c8: lload 2
      // 1c9: lxor
      // 1ca: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Module_89004C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: bipush 1
      // 1d0: dup
      // 1d1: pop2
      // 1d2: aload 6
      // 1d4: invokespecial javax/crypto/spec/GCMParameterSpec.<init> (I[B)V
      // 1d7: ldc2_w 7364824182355221117
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: checkcast java/security/spec/AlgorithmParameterSpec
      // 1e0: checkcast java/security/Key
      // 1e3: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 1e6: ldc2_w 7364574455919114266
      // 1e9: lload 2
      // 1ea: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: astore 0
      // 1f0: pop2
      // 1f1: iload 5
      // 1f3: bipush 2
      // 1f4: bipush 3
      // 1f5: ixor
      // 1f6: dup
      // 1f7: dup
      // 1f8: pop2
      // 1f9: iand
      // 1fa: ifeq 217
      // 1fd: aload 0
      // 1fe: ldc2_w 7364757634295618146
      // 201: lload 2
      // 202: invokedynamic c (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: goto 218
      // 20a: ldc2_w 7365006950025786632
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast java/lang/Throwable
      // 213: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 216: athrow
      // 217: aload 0
      // 218: astore 5
      // 21a: new java/lang/String
      // 21d: dup
      // 21e: aload 5
      // 220: ldc2_w 7366750879378626685
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 229: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 22c: areturn
   }

   @Subscribe
   private void ȷ(EventChatCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 124948344242853
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8427548943923157486
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 8413778575208857489
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_89004C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 8427969212525011462
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 8413361774841699631
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 07e
      // 03b: ifeq 0bd
      // 03e: goto 04e
      // 041: ldc2_w 8413153764174850044
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 5
      // 050: ldc2_w 8426593175203411166
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_89004C.Ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 059: ldc2_w 8427969212525011462
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 062: checkcast java/lang/Boolean
      // 065: ldc2_w 8413361774841699631
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06e: goto 07e
      // 071: ldc2_w 8413153764174850044
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/Throwable
      // 07a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07d: athrow
      // 07e: aload 4
      // 080: ifnonnull 0ba
      // 083: ifeq 0bd
      // 086: goto 096
      // 089: ldc2_w 8413153764174850044
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/Throwable
      // 092: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 095: athrow
      // 096: aload 5
      // 098: ldc2_w 8415528776912077229
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield org/rusherhack/client/impl/Module_89004C.ɿ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 0a1: ldc2_w 8428152244137820421
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 0aa: goto 0ba
      // 0ad: ldc2_w 8413153764174850044
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/Throwable
      // 0b6: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b9: athrow
      // 0ba: ifeq 0be
      // 0bd: return
      // 0be: aload 1
      // 0bf: ldc2_w 8430321839229940809
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatCommand.getCommand ()Ljava/lang/String;
      // 0c8: ldc2_w 8416756192293450873
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0d1: dup
      // 0d2: astore 7
      // 0d4: ldc_w "Z"
      // 0d7: ldc2_w 8413069805645683775
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast java/lang/String
      // 0e0: pop
      // 0e1: ldc_w " "
      // 0e4: ldc2_w 8428422163110610121
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast java/lang/String
      // 0ed: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 0f0: dup
      // 0f1: astore 9
      // 0f3: aload 4
      // 0f5: ifnonnull 11c
      // 0f8: arraylength
      // 0f9: ifne 11a
      // 0fc: goto 10c
      // 0ff: ldc2_w 8413153764174850044
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast java/lang/Throwable
      // 108: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10b: athrow
      // 10c: return
      // 10d: ldc2_w 8413153764174850044
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: checkcast java/lang/Throwable
      // 116: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 119: athrow
      // 11a: aload 9
      // 11c: bipush 2
      // 11d: bipush 5
      // 11e: iand
      // 11f: bipush 1
      // 120: dup
      // 121: pop2
      // 122: aaload
      // 123: ldc2_w 8416872312373273680
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 12c: astore 0
      // 12d: ldc2_w 8427367322364615590
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: getstatic org/rusherhack/client/api/utils/ChatUtils.MESSAGE_COMMANDS Ljava/util/HashSet;
      // 136: aload 0
      // 137: ldc2_w 8430476081004999978
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 140: aload 4
      // 142: ifnonnull 16c
      // 145: ifne 159
      // 148: goto 158
      // 14b: ldc2_w 8413153764174850044
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: checkcast java/lang/Throwable
      // 154: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 157: athrow
      // 158: return
      // 159: ldc2_w 8430389899361861018
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: getstatic org/rusherhack/client/api/utils/ChatUtils.REPLY_COMMANDS Ljava/util/HashSet;
      // 162: aload 0
      // 163: ldc2_w 8430476081004999978
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 16c: istore 0
      // 16d: aload 9
      // 16f: arraylength
      // 170: iload 0
      // 171: aload 4
      // 173: ifnonnull 19e
      // 176: ifeq 19d
      // 179: goto 189
      // 17c: ldc2_w 8413153764174850044
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast java/lang/Throwable
      // 185: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 188: athrow
      // 189: bipush 2
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: goto 1a1
      // 190: ldc2_w 8413153764174850044
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: checkcast java/lang/Throwable
      // 199: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 19c: athrow
      // 19d: bipush 3
      // 19e: bipush 1
      // 19f: dup
      // 1a0: pop2
      // 1a1: if_icmpge 1a5
      // 1a4: return
      // 1a5: bipush 0
      // 1a6: bipush 1
      // 1a7: dup
      // 1a8: pop2
      // 1a9: istore 8
      // 1ab: bipush 5
      // 1ac: bipush 3
      // 1ad: ishr
      // 1ae: bipush 1
      // 1af: dup
      // 1b0: pop2
      // 1b1: dup
      // 1b2: istore 6
      // 1b4: iload 0
      // 1b5: ifeq 1e3
      // 1b8: bipush 5
      // 1b9: bipush 2
      // 1ba: ishr
      // 1bb: dup
      // 1bc: dup
      // 1bd: pop2
      // 1be: aload 4
      // 1c0: ifnonnull 1e4
      // 1c3: goto 1d3
      // 1c6: ldc2_w 8413153764174850044
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/Throwable
      // 1cf: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d2: athrow
      // 1d3: goto 1e7
      // 1d6: ldc2_w 8413153764174850044
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/Throwable
      // 1df: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e2: athrow
      // 1e3: bipush 2
      // 1e4: bipush 1
      // 1e5: dup
      // 1e6: pop2
      // 1e7: if_icmpge 20c
      // 1ea: iload 8
      // 1ec: aload 9
      // 1ee: iload 6
      // 1f0: aaload
      // 1f1: ldc2_w 8416486526427661822
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: invokevirtual java/lang/String.length ()I
      // 1fa: bipush 3
      // 1fb: bipush 5
      // 1fc: iand
      // 1fd: dup
      // 1fe: dup
      // 1ff: pop2
      // 200: iinc 6 1
      // 203: iadd
      // 204: iadd
      // 205: istore 8
      // 207: iload 6
      // 209: goto 1b4
      // 20c: aload 5
      // 20e: aload 7
      // 210: iload 8
      // 212: ldc2_w 8413221420821581912
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 21b: ldc2_w 8430618223055325204
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: checkcast java/lang/String
      // 224: invokevirtual org/rusherhack/client/impl/Module_89004C.Ϯ (Ljava/lang/String;)Ljava/lang/String;
      // 227: dup
      // 228: astore 6
      // 22a: aload 4
      // 22c: ifnonnull 28a
      // 22f: ifnonnull 260
      // 232: goto 242
      // 235: ldc2_w 8413153764174850044
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast java/lang/Throwable
      // 23e: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 241: athrow
      // 242: aload 1
      // 243: bipush 3
      // 244: bipush 5
      // 245: iand
      // 246: dup
      // 247: dup
      // 248: pop2
      // 249: ldc2_w 8427838091446158253
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 252: return
      // 253: ldc2_w 8413153764174850044
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: checkcast java/lang/Throwable
      // 25c: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 25f: athrow
      // 260: aload 1
      // 261: bipush 5
      // 262: bipush 2
      // 263: ishr
      // 264: dup
      // 265: dup
      // 266: pop2
      // 267: ldc2_w 8427838091446158253
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 270: aload 7
      // 272: bipush 3
      // 273: bipush 4
      // 274: iand
      // 275: bipush 1
      // 276: dup
      // 277: pop2
      // 278: iload 8
      // 27a: ldc2_w 8427723385253361163
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 283: aload 6
      // 285: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 28a: dup
      // 28b: astore 1
      // 28c: ldc2_w 8416486526427661822
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: invokevirtual java/lang/String.length ()I
      // 295: aload 4
      // 297: ifnonnull 2fd
      // 29a: aload 5
      // 29c: ldc2_w 8415570880770382831
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: getfield org/rusherhack/client/impl/Module_89004C.Σ Lorg/rusherhack/core/setting/NumberSetting;
      // 2a5: ldc2_w 8427969212525011462
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2ae: checkcast java/lang/Integer
      // 2b1: ldc2_w 8426419797640948263
      // 2b4: lload 2
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: invokevirtual java/lang/Integer.intValue ()I
      // 2ba: if_icmple 392
      // 2bd: goto 2cd
      // 2c0: ldc2_w 8413153764174850044
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: checkcast java/lang/Throwable
      // 2c9: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2cc: athrow
      // 2cd: aload 5
      // 2cf: ldc2_w 8415313598461482669
      // 2d2: lload 2
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: getfield org/rusherhack/client/impl/Module_89004C.ӱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2d8: ldc2_w 8427969212525011462
      // 2db: lload 2
      // 2dc: pop2
      // 2dd: pop2
      // 2de: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e1: checkcast java/lang/Boolean
      // 2e4: ldc2_w 8413361774841699631
      // 2e7: lload 2
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2ed: goto 2fd
      // 2f0: ldc2_w 8413153764174850044
      // 2f3: lload 2
      // 2f4: pop2
      // 2f5: pop2
      // 2f6: checkcast java/lang/Throwable
      // 2f9: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2fc: athrow
      // 2fd: aload 4
      // 2ff: ifnonnull 32f
      // 302: ifeq 391
      // 305: goto 315
      // 308: ldc2_w 8413153764174850044
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast java/lang/Throwable
      // 311: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 314: athrow
      // 315: aload 1
      // 316: ldc2_w 8416486526427661822
      // 319: lload 2
      // 31a: pop2
      // 31b: pop2
      // 31c: invokevirtual java/lang/String.length ()I
      // 31f: goto 32f
      // 322: ldc2_w 8413153764174850044
      // 325: lload 2
      // 326: pop2
      // 327: pop2
      // 328: checkcast java/lang/Throwable
      // 32b: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32e: athrow
      // 32f: aload 5
      // 331: ldc2_w 8415570880770382831
      // 334: lload 2
      // 335: pop2
      // 336: pop2
      // 337: getfield org/rusherhack/client/impl/Module_89004C.Σ Lorg/rusherhack/core/setting/NumberSetting;
      // 33a: ldc2_w 8427969212525011462
      // 33d: lload 2
      // 33e: pop2
      // 33f: pop2
      // 340: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 343: ldc2_w 8415954754480462989
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 34c: sipush 17838
      // 34f: ldc2_w 1811721966860077281
      // 352: lload 2
      // 353: lxor
      // 354: pop2
      // 355: pop
      // 356: ldc_w "Encrypted command is too long for chat: "
      // 359: dup_x2
      // 35a: pop
      // 35b: ldc_w "/"
      // 35e: swap
      // 35f: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 364: ldc2_w 8416541304071445200
      // 367: lload 2
      // 368: pop2
      // 369: pop2
      // 36a: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 36d: ldc2_w 8430226299024111619
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 376: ldc2_w 8416319312000172213
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: checkcast net/minecraft/class_124
      // 37f: invokevirtual net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 382: ldc2_w 8427615154772253041
      // 385: lload 2
      // 386: pop2
      // 387: pop2
      // 388: checkcast net/minecraft/class_2583
      // 38b: checkcast java/lang/String
      // 38e: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;Lnet/minecraft/class_2583;)V
      // 391: return
      // 392: aload 5
      // 394: dup
      // 395: ldc2_w 8415528776912077229
      // 398: lload 2
      // 399: pop2
      // 39a: pop2
      // 39b: getfield org/rusherhack/client/impl/Module_89004C.ɿ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 39e: bipush 3
      // 39f: bipush 1
      // 3a0: ishr
      // 3a1: dup
      // 3a2: dup
      // 3a3: pop2
      // 3a4: ldc2_w 8414068861281167346
      // 3a7: lload 2
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 3ad: ldc2_w 8429667143612624766
      // 3b0: lload 2
      // 3b1: pop2
      // 3b2: pop2
      // 3b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3b6: ldc2_w 8426767607845096924
      // 3b9: lload 2
      // 3ba: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: ldc2_w 8429985075556997462
      // 3c2: lload 2
      // 3c3: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: aload 1
      // 3c9: ldc2_w 8427106130928604671
      // 3cc: lload 2
      // 3cd: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: ldc2_w 8415528776912077229
      // 3d5: lload 2
      // 3d6: pop2
      // 3d7: pop2
      // 3d8: getfield org/rusherhack/client/impl/Module_89004C.ɿ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 3db: bipush 3
      // 3dc: bipush 4
      // 3dd: iand
      // 3de: bipush 1
      // 3df: dup
      // 3e0: pop2
      // 3e1: ldc2_w 8414068861281167346
      // 3e4: lload 2
      // 3e5: pop2
      // 3e6: pop2
      // 3e7: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 3ea: return
   }

   @Override
   public String getMetadata() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 50871834826266
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 2327222988149771601
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w 2340993221046692654
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getfield org/rusherhack/client/impl/Module_89004C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: ldc2_w 2326521246205032121
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 025: checkcast java/lang/Boolean
      // 028: ldc2_w 2341058245411621264
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031: aload 3
      // 032: ifnonnull 0d1
      // 035: ifeq 0b2
      // 038: goto 048
      // 03b: ldc2_w 2341547593553261379
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/Throwable
      // 044: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 047: athrow
      // 048: aload 0
      // 049: ldc2_w 2324697672467028585
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: getfield org/rusherhack/client/impl/Module_89004C.L Lorg/rusherhack/core/setting/BooleanSetting;
      // 052: ldc2_w 2326521246205032121
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast java/lang/Boolean
      // 05e: ldc2_w 2341058245411621264
      // 061: lload 1
      // 062: pop2
      // 063: pop2
      // 064: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 067: aload 3
      // 068: ifnonnull 0d1
      // 06b: goto 07b
      // 06e: ldc2_w 2341547593553261379
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/Throwable
      // 077: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07a: athrow
      // 07b: ifeq 0b2
      // 07e: goto 08e
      // 081: ldc2_w 2341547593553261379
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/Throwable
      // 08a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08d: athrow
      // 08e: sipush 3685
      // 091: ldc2_w 8301838205016217479
      // 094: lload 1
      // 095: lxor
      // 096: pop2
      // 097: pop
      // 098: ldc_w "Encrypt, Decrypt"
      // 09b: ldc2_w 2338287690672899614
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/lang/String
      // 0a4: areturn
      // 0a5: ldc2_w 2341547593553261379
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/Throwable
      // 0ae: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: ldc2_w 2340993221046692654
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield org/rusherhack/client/impl/Module_89004C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0bc: ldc2_w 2326521246205032121
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c5: checkcast java/lang/Boolean
      // 0c8: ldc2_w 2341058245411621264
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d1: ifeq 0f8
      // 0d4: sipush 4551
      // 0d7: ldc2_w 6663826806267545635
      // 0da: lload 1
      // 0db: lxor
      // 0dc: pop2
      // 0dd: pop
      // 0de: ldc_w "Encrypt"
      // 0e1: ldc2_w 2341420519994886272
      // 0e4: lload 1
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast java/lang/String
      // 0ea: areturn
      // 0eb: ldc2_w 2341547593553261379
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast java/lang/Throwable
      // 0f4: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f7: athrow
      // 0f8: sipush 26616
      // 0fb: ldc2_w 983239219444481561
      // 0fe: lload 1
      // 0ff: lxor
      // 100: pop2
      // 101: pop
      // 102: ldc_w "Decrypt"
      // 105: ldc2_w 2338287690672899614
      // 108: lload 1
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast java/lang/String
      // 10e: areturn
   }

   private boolean Ô(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 003: ldc2_w 58827507756412
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1958484463027320375
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: sipush 19987
      // 01b: ldc2_w 6129993611285359768
      // 01e: lload 2
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc "=RH="
      // 024: ldc2_w 1957702448291585068
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: checkcast java/lang/String
      // 02d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 030: aload 4
      // 032: ifnonnull 127
      // 035: ifne 113
      // 038: goto 048
      // 03b: ldc2_w 1952524727394142245
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/Throwable
      // 044: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 047: athrow
      // 048: aload 0
      // 049: ldc_w "["
      // 04c: ldc2_w 1952449298533463014
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/String
      // 055: ldc2_w 1957702448291585068
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/String
      // 05e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 061: aload 4
      // 063: ifnonnull 127
      // 066: goto 076
      // 069: ldc2_w 1952524727394142245
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast java/lang/Throwable
      // 072: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 075: athrow
      // 076: ifne 113
      // 079: goto 089
      // 07c: ldc2_w 1952524727394142245
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: checkcast java/lang/Throwable
      // 085: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 088: athrow
      // 089: aload 0
      // 08a: ldc_w "E"
      // 08d: ldc2_w 1951571018173463928
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/String
      // 096: pop
      // 097: ldc_w "#"
      // 09a: ldc2_w 1957702448291585068
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/String
      // 0a3: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0a6: aload 4
      // 0a8: ifnonnull 127
      // 0ab: goto 0bb
      // 0ae: ldc2_w 1952524727394142245
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/Throwable
      // 0b7: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ba: athrow
      // 0bb: ifne 113
      // 0be: goto 0ce
      // 0c1: ldc2_w 1952524727394142245
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast java/lang/Throwable
      // 0ca: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cd: athrow
      // 0ce: aload 0
      // 0cf: ldc_w "T"
      // 0d2: ldc2_w 1952449298533463014
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast java/lang/String
      // 0db: pop
      // 0dc: ldc_w "."
      // 0df: ldc2_w 1957702448291585068
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/String
      // 0e8: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0eb: aload 4
      // 0ed: ifnonnull 12c
      // 0f0: goto 100
      // 0f3: ldc2_w 1952524727394142245
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/Throwable
      // 0fc: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ff: athrow
      // 100: ifeq 128
      // 103: goto 113
      // 106: ldc2_w 1952524727394142245
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/Throwable
      // 10f: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 112: athrow
      // 113: bipush 1
      // 114: dup
      // 115: dup
      // 116: pop2
      // 117: goto 127
      // 11a: ldc2_w 1952524727394142245
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast java/lang/Throwable
      // 123: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 126: athrow
      // 127: ireturn
      // 128: bipush 0
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: ireturn
   }

   @Subscribe
   private void ի(EventChatMessage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 03: ldc2_w 8849608242569
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8946168994844381502
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: ldc2_w -8939708316851877699
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_89004C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w -8945748684640447190
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w -8940144048100349437
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnonnull 72
      // 3b: ifeq 75
      // 3e: goto 4e
      // 41: ldc2_w -8940208855971000112
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: aload 5
      // 50: ldc2_w -8942583729172121983
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: getfield org/rusherhack/client/impl/Module_89004C.ɿ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 59: ldc2_w -8945637184626297303
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 62: goto 72
      // 65: ldc2_w -8940208855971000112
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/Throwable
      // 6e: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 71: athrow
      // 72: ifeq 76
      // 75: return
      // 76: aload 1
      // 77: ldc2_w -8942674935240097283
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 80: astore 0
      // 81: aload 5
      // 83: aload 0
      // 84: aload 4
      // 86: ifnonnull b9
      // 89: ldc2_w -8945962222488894970
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast java/lang/String
      // 92: invokevirtual org/rusherhack/client/impl/Module_89004C.Ô (Ljava/lang/String;)Z
      // 95: ifeq b6
      // 98: goto a8
      // 9b: ldc2_w -8940208855971000112
      // 9e: lload 2
      // 9f: pop2
      // a0: pop2
      // a1: checkcast java/lang/Throwable
      // a4: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a7: athrow
      // a8: return
      // a9: ldc2_w -8940208855971000112
      // ac: lload 2
      // ad: pop2
      // ae: pop2
      // af: checkcast java/lang/Throwable
      // b2: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b5: athrow
      // b6: aload 5
      // b8: aload 0
      // b9: ldc2_w -8947549421818069192
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/String
      // c2: invokevirtual org/rusherhack/client/impl/Module_89004C.Ϯ (Ljava/lang/String;)Ljava/lang/String;
      // c5: dup
      // c6: astore 0
      // c7: aload 1
      // c8: swap
      // c9: aload 4
      // cb: ifnonnull e2
      // ce: ifnull ef
      // d1: goto e1
      // d4: ldc2_w -8940208855971000112
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: checkcast java/lang/Throwable
      // dd: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // e0: athrow
      // e1: aload 0
      // e2: ldc2_w -8943508618696294666
      // e5: lload 2
      // e6: pop2
      // e7: pop2
      // e8: checkcast java/lang/String
      // eb: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.setMessage (Ljava/lang/String;)V
      // ee: return
      // ef: bipush 1
      // f0: dup
      // f1: dup
      // f2: pop2
      // f3: ldc2_w -8945895190283258751
      // f6: lload 2
      // f7: pop2
      // f8: pop2
      // f9: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // fc: return
   }

   private static byte[] e(byte[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_89004C.a J
      // 03: ldc2_w 90604286996605
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -8778491105106072778
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 14: new java/io/ByteArrayOutputStream
      // 17: dup
      // 18: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 1b: astore 4
      // 1d: astore 3
      // 1e: new java/util/zip/InflaterInputStream
      // 21: dup
      // 22: new java/io/ByteArrayInputStream
      // 25: dup
      // 26: aload 6
      // 28: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 2b: invokespecial java/util/zip/InflaterInputStream.<init> (Ljava/io/InputStream;)V
      // 2e: astore 5
      // 30: sipush 12428
      // 33: ldc2_w 5476588266581874703
      // 36: lload 1
      // 37: lxor
      // 38: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Module_89004C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: bipush 1
      // 3e: dup
      // 3f: pop2
      // 40: newarray 8
      // 42: bipush 1
      // 43: dup
      // 44: pop2
      // 45: astore 0
      // 46: aload 5
      // 48: aload 0
      // 49: ldc2_w -8783463640627150566
      // 4c: lload 1
      // 4d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: dup
      // 53: istore 7
      // 55: bipush -1
      // 56: bipush 1
      // 57: dup
      // 58: pop2
      // 59: if_icmpeq 94
      // 5c: aload 4
      // 5e: aload 0
      // 5f: bipush 3
      // 60: bipush 3
      // 61: ixor
      // 62: bipush 1
      // 63: dup
      // 64: pop2
      // 65: iload 7
      // 67: ldc2_w -8777677500478353012
      // 6a: lload 1
      // 6b: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=org/rusherhack/client/impl/Module_89004C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: aload 3
      // 71: ifnonnull 9f
      // 74: goto 84
      // 77: ldc2_w -8783808167321922268
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast java/lang/Throwable
      // 80: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 83: athrow
      // 84: goto 46
      // 87: ldc2_w -8783808167321922268
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/lang/Throwable
      // 90: invokestatic org/rusherhack/client/impl/Module_89004C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 93: athrow
      // 94: aload 5
      // 96: ldc2_w -8786471853804569970
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual java/util/zip/InflaterInputStream.close ()V
      // 9f: aload 4
      // a1: goto c8
      // a4: astore 0
      // a5: aload 5
      // a7: ldc2_w -8786471853804569970
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: invokevirtual java/util/zip/InflaterInputStream.close ()V
      // b0: aload 0
      // b1: aload 3
      // b2: ifnull c7
      // b5: astore 7
      // b7: aload 0
      // b8: dup
      // b9: aload 7
      // bb: ldc2_w -8779184893573073522
      // be: lload 1
      // bf: pop2
      // c0: pop2
      // c1: checkcast java/lang/Throwable
      // c4: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // c7: athrow
      // c8: ldc2_w -8785515375316609953
      // cb: lload 1
      // cc: pop2
      // cd: pop2
      // ce: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // d1: areturn
   }

   public Module_89004C() {
      long var1 = a ^ 134541629030521L;
      int var10009 = 12136;
      long var10010 = 5272625410883707112L ^ var1;
      short var52 = 23931;
      long var10011 = 3099832803311325949L ^ var1;
      var10011 = 8514186334910701235L;
      super("RusherCrypt", "Encrypt your chat messages so that they can only be viewed by users with the key", ModuleCategory.CHAT);
      short var66 = 21951;
      long var10012 = 5825309155093060156L ^ var1;
      var10012 = 8507317691992723581L;
      String var67 = "Key";
      short var77 = 5514;
      long var10013 = 6029140636491667987L ^ var1;
      this.щ = new StringSetting(var67, "rusherhack");
      short var53 = 18753;
      var10011 = 2280751873524270798L ^ var1;
      var10011 = 8511013396814913251L;
      String var54 = "Encrypt";
      int var70 = 2 ^ 3;
      int var82 = 2 ^ 3;
      var10012 = 8508355843113549666L;
      this.Ƅ = new BooleanSetting(var54, Boolean.valueOf((boolean)var70));
      var10009 = (short)7606;
      var10010 = 1053890859996238396L ^ var1;
      var10010 = 8507317691992723581L;
      String var41 = "Decrypt";
      int var57 = 4 ^ 5;
      int var79 = 4 ^ 5;
      var10011 = 8508355843113549666L;
      this.L = new BooleanSetting(var41, Boolean.valueOf((boolean)var57));
      int var10008 = 12640;
      long var42 = 5951765891764846333L ^ var1;
      long var43 = 8511013396814913251L;
      String var31 = "Private Messages";
      var10009 = (short)6164;
      var10010 = 5290325871189317518L ^ var1;
      var10010 = 8507317691992723581L;
      String var45 = "Encrypt and decrypt private messages";
      int var60 = 2 ^ 3;
      int var80 = 2 ^ 3;
      var10011 = 8508355843113549666L;
      this.Ǩ = new BooleanSetting(var31, var45, Boolean.valueOf((boolean)var60));
      short var10007 = 25417;
      long var32 = 6047111438328900805L ^ var1;
      long var33 = 8511013396814913251L;
      String var25 = "Notice";
      var10008 = (short)521;
      long var46 = 6120220594837638551L ^ var1;
      long var47 = 8507317691992723581L;
      String var35 = "Show a local warning when encrypted text is too long";
      var10009 = 3 & 5;
      int var73 = 3 & 5;
      var10010 = 8508355843113549666L;
      this.ӱ = new BooleanSetting(var25, var35, Boolean.valueOf((boolean)var10009));
      short var10006 = 13192;
      long var26 = 2141844841846668288L ^ var1;
      long var27 = 8511013396814913251L;
      String var24 = "Max Length";
      var10007 = 15066;
      long var36 = 2245992894729090369L ^ var1;
      long var37 = 8507317691992723581L;
      String var29 = "Maximum encrypted chat length to send";
      var10008 = d<"t">(23362, 5906311628932033L ^ var1);
      boolean var62 = true;
      long var49 = 8514695226439965890L;
      Integer var39 = var10008;
      var10009 = d<"t">(27848, 4318022399102874696L ^ var1);
      boolean var74 = true;
      var10010 = 8514695226439965890L;
      Integer var51 = var10009;
      int var64 = d<"t">(23362, 5906311628932033L ^ var1);
      boolean var81 = true;
      var10011 = 8514695226439965890L;
      this.Σ = new NumberSetting<>(var24, var29, var39, var51, var64);
      int var10005 = 3 >> 2;
      boolean var30 = true;
      this.ɿ = new AtomicBoolean((boolean)var10005);
      this.Ӏ = new SecureRandom();
      long var10001 = 8511720796349054285L;
      BooleanSetting var10000 = this.Ƅ;
      int var10003 = 1;
      Setting[] var3 = new Setting[3];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var12 = 1;
      long var13 = 8515548397373486594L;
      var3[var10003] = this.Ǩ;
      var10003 = 3 >> 1;
      var12 = 3 >> 1;
      long var15 = 8508769601589515377L;
      var3[var10003] = this.ӱ;
      int var16 = 1;
      long var17 = 8509013689873832243L;
      var3[2] = this.Σ;
      e<"C">(var10000, var3, 8511660066993817922L, var1);
      int var8 = 1;
      Setting[] var4 = new Setting[3];
      var8 = (boolean)1;
      var8 = 3 ^ 3;
      var16 = (boolean)1;
      long var19 = 8512136968282787210L;
      var4[var8] = this.щ;
      var8 = 5 >> 2;
      var16 = 5 >> 2;
      long var21 = 8511720796349054285L;
      var4[var8] = this.Ƅ;
      boolean var22 = true;
      long var23 = 8512269688614833162L;
      var4[2] = this.L;
      e<"C">(this, var4, 8509186873536383547L, var1);
   }

   private SecretKeySpec Փ() {
      long var1 = a ^ 65870531558054L;
      short var10000 = 5607;
      long var10001 = 205404551352787132L ^ var1;
      var10001 = -8300325530385995102L;
      var10001 = -8301474218493815855L;
      MessageDigest var5 = MessageDigest.getInstance("SHA-256");
      long var10002 = -8287064437730003115L;
      var10002 = -8289610605540304379L;
      String var8 = (String)this.щ.getValue();
      var10002 = -8300984426023210358L;
      long var10003 = -8290088451253606666L;
      byte[] var4 = e<"C">(var5, var8.getBytes(StandardCharsets.UTF_8), -8290255285896373990L, var1);
      short var11 = 19903;
      long var10004 = 2593176274972735728L ^ var1;
      var10004 = -8303951469101603780L;
      return new SecretKeySpec(var4, WindowContentHandlerBase.$("AES"));
   }

   static {
      b();
      long var11 = a ^ 78171642481221L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[30];
      int var18 = 0;
      String var17 = "WL§D*Fgº°N\r½ê÷Ó\u0097 Ù\u0010l\u0088ø¿\u0002\\Ìª¢k´}\u0005\u0000\u009ey\u009bÍf\u0098û$\u001f'!\u009cÆÈl\u0015 Z×\u009c\u009cB~_Û«ÍÁ\"[Âµ±\u009eãQ~)·\u0012°ùÀ2\u007f\u0088õ7å\u0010aNý\rÑd/V-X<ªDuOÞ8M@D\u008eLÌ\u0085\u001cs\u0089Ó+3õ¥Í\u0092 æpÝ\u0085®\u0004À©YT\u008a¤Ö]|GY~\u0092÷\u009a\u007f°Ü\rRô\u0000-(#{\u009d\u0005\u008f¥Ôè\u0010mSßï\u008b\u007f\u001b/~þ\t%¾J¶u\u0010\u0006b\u007f5Û\u0081ñ\u001f\u0017+°¡Ë\u007f-4\u0010çi\u0016E5á`ý\u0014x\u000e¿ögw<(uMð)\u0088'ÎÀô¸\b\rhÞÿ§dãÊ)\u0012\u0019<é\u008aì\u0019\u009f¶Bº\\ÍD\u008cÜòVÃ~\u0018ÑÔ\u00adwa\u0092ªQ\u0006\u0016Á\u0085^àÙU=rEqÁKÇ\u0099\u0010û\u009fO¤ã\u0080JÇ§/æ\u0003Ä\u0004\u0002Ï\u0010öSc\u009e45{Ú\u0096Q©\u009a\u0098P\u0005+(ï3I:E\u009eû\u001bgM{Í\u0087é|ÜO\u00ad¶zÂ\u007fÎHM±+\u0007t\u001a\fW\u0089Èà.(\u0007kZ\u0010\u001d\u0088téÃÉ\u009aÏG+ð\u007fdø\u009aW\u00108ù\u00adÏNF\u0093\u0004Ö\u008ee\u0002\tYò\u0017\u0088\u0017\u0011ü»æ\u0004åik\u0081J=ª\u0097/á`þyÞ\u0095\u0006\u009b\u0084QÛàuíYØ!Ý\rò\u001eÛvÊ\b\u008a12\u00ad»0\u0010\u007ff\u00ad¡9èñÂúãZ[¤È\u0098£±7ÄHV,o\u0081$Å*d\u0081Õß\u0004ë¥Uà\u001b(\u0004\u0002üF\u0099Å»\u0099¥\u009aAw \u001eèAÜñ¼\u00855`\u0093.¼\fÙÀ¹DéÄ2Z\u00024\u001fJþ\u0082 [®ÞÅê¶ÄaÚt\u0018\u0018§(aÔ\u0083Ê[È¶\u0086¿K£¥\ní|dJó\u0086\u0013Ü(ÇM/K\u0010s¢\u001bo÷Q¥\u009e¤(Öß]n²¡×²Âº]à¼Åd9Z- MNÑ\u0085T¸@zxa\u0081\u0090ðd¥\u00920\u001bÄ\t\u0091\u0093\u0017\u0097qú\u000e¢±dCuîÊ×.«U}\u0005\u0012Ù;\u001aBÊE;^xà¼Ð|_ÒAv~l\u0085(\u0081l§®Ç\u0091f«ò@I\u00882kFµ\u0093\u008b\u0005\u0086öoâ\u009eh\u001fàÑkûg`#È\u0007â\u00171q\u008e|\u0083Db\u0084 ¨ÈÐ\u0093\u0015\u0089R\u000bpÖõµªsç\u009c,óþèp!Zõ¯#$\u001e(`£]@\u007f\u009c¥\u008e^\u001a-\u0004±\u0019÷E&\u0093nJ\u001d\u0085\u000b\f\u0092¥'û\u0096\u0011ïßs\u0018\u0016ðª\u009cÊ® \u0007\u0089ê\u0010ßò\u007f¹Mè8\u008f÷ê\u009eâ\u0084\u000euµ\t}ú?\u0086\u0015ÄXÜð@\u0083(\u0012\rùcL:Oö*±8\u0098ß2Ì5ôØ]\u0011ZûÃ\u009b\u0084è\u0089\u0001§\u0006\u0093Ü÷yä\u001d\u00066æÙ`â\u0097ëqfQ\u009a3¥\u001etàù¿¤úÝ4î-<|â`c\u007fWgØu\u0097oÛäL*\u0089\u0003\u0014óR\u0081\u001døÞjÄèêø\u0019Cxå{Þ\u0012(µ&\u0091\u008b»HKØé\u0012¼¶\t\u0000\u000b\u0014É1\u0085]\u0081¶ß=\u0015C\u0018\u009dc¤+h=·ªºÁ.\u0010D¶õ¿¤¼qÄ\u008bþ\u001d\u000f\u0002^¬Õ\u0010S2¡7\u0017 @u¶#\u009a\u009e\u0080®Ö½PÝÏYÀ\u001b`p}\u0083\u0017nûÛ¹m==z\u009bñ\u0014\u009b\u00062\u0099\"\u0003\u0082.\u0003Z7P6$ÿYMdÚ\u008ek*Q]ù£^P\u009f\u0080åÒÞÎs.\fbá$Ë\u008b²Ò\u0013na_ ±î\"ß\u0019(ÕÎ\u0006â\u0018ù9IMç\u0019\t\u0001\fx\u00046ªG·üÏ ÐÒo÷ã\u0086";
      int var19 = "WL§D*Fgº°N\r½ê÷Ó\u0097 Ù\u0010l\u0088ø¿\u0002\\Ìª¢k´}\u0005\u0000\u009ey\u009bÍf\u0098û$\u001f'!\u009cÆÈl\u0015 Z×\u009c\u009cB~_Û«ÍÁ\"[Âµ±\u009eãQ~)·\u0012°ùÀ2\u007f\u0088õ7å\u0010aNý\rÑd/V-X<ªDuOÞ8M@D\u008eLÌ\u0085\u001cs\u0089Ó+3õ¥Í\u0092 æpÝ\u0085®\u0004À©YT\u008a¤Ö]|GY~\u0092÷\u009a\u007f°Ü\rRô\u0000-(#{\u009d\u0005\u008f¥Ôè\u0010mSßï\u008b\u007f\u001b/~þ\t%¾J¶u\u0010\u0006b\u007f5Û\u0081ñ\u001f\u0017+°¡Ë\u007f-4\u0010çi\u0016E5á`ý\u0014x\u000e¿ögw<(uMð)\u0088'ÎÀô¸\b\rhÞÿ§dãÊ)\u0012\u0019<é\u008aì\u0019\u009f¶Bº\\ÍD\u008cÜòVÃ~\u0018ÑÔ\u00adwa\u0092ªQ\u0006\u0016Á\u0085^àÙU=rEqÁKÇ\u0099\u0010û\u009fO¤ã\u0080JÇ§/æ\u0003Ä\u0004\u0002Ï\u0010öSc\u009e45{Ú\u0096Q©\u009a\u0098P\u0005+(ï3I:E\u009eû\u001bgM{Í\u0087é|ÜO\u00ad¶zÂ\u007fÎHM±+\u0007t\u001a\fW\u0089Èà.(\u0007kZ\u0010\u001d\u0088téÃÉ\u009aÏG+ð\u007fdø\u009aW\u00108ù\u00adÏNF\u0093\u0004Ö\u008ee\u0002\tYò\u0017\u0088\u0017\u0011ü»æ\u0004åik\u0081J=ª\u0097/á`þyÞ\u0095\u0006\u009b\u0084QÛàuíYØ!Ý\rò\u001eÛvÊ\b\u008a12\u00ad»0\u0010\u007ff\u00ad¡9èñÂúãZ[¤È\u0098£±7ÄHV,o\u0081$Å*d\u0081Õß\u0004ë¥Uà\u001b(\u0004\u0002üF\u0099Å»\u0099¥\u009aAw \u001eèAÜñ¼\u00855`\u0093.¼\fÙÀ¹DéÄ2Z\u00024\u001fJþ\u0082 [®ÞÅê¶ÄaÚt\u0018\u0018§(aÔ\u0083Ê[È¶\u0086¿K£¥\ní|dJó\u0086\u0013Ü(ÇM/K\u0010s¢\u001bo÷Q¥\u009e¤(Öß]n²¡×²Âº]à¼Åd9Z- MNÑ\u0085T¸@zxa\u0081\u0090ðd¥\u00920\u001bÄ\t\u0091\u0093\u0017\u0097qú\u000e¢±dCuîÊ×.«U}\u0005\u0012Ù;\u001aBÊE;^xà¼Ð|_ÒAv~l\u0085(\u0081l§®Ç\u0091f«ò@I\u00882kFµ\u0093\u008b\u0005\u0086öoâ\u009eh\u001fàÑkûg`#È\u0007â\u00171q\u008e|\u0083Db\u0084 ¨ÈÐ\u0093\u0015\u0089R\u000bpÖõµªsç\u009c,óþèp!Zõ¯#$\u001e(`£]@\u007f\u009c¥\u008e^\u001a-\u0004±\u0019÷E&\u0093nJ\u001d\u0085\u000b\f\u0092¥'û\u0096\u0011ïßs\u0018\u0016ðª\u009cÊ® \u0007\u0089ê\u0010ßò\u007f¹Mè8\u008f÷ê\u009eâ\u0084\u000euµ\t}ú?\u0086\u0015ÄXÜð@\u0083(\u0012\rùcL:Oö*±8\u0098ß2Ì5ôØ]\u0011ZûÃ\u009b\u0084è\u0089\u0001§\u0006\u0093Ü÷yä\u001d\u00066æÙ`â\u0097ëqfQ\u009a3¥\u001etàù¿¤úÝ4î-<|â`c\u007fWgØu\u0097oÛäL*\u0089\u0003\u0014óR\u0081\u001døÞjÄèêø\u0019Cxå{Þ\u0012(µ&\u0091\u008b»HKØé\u0012¼¶\t\u0000\u000b\u0014É1\u0085]\u0081¶ß=\u0015C\u0018\u009dc¤+h=·ªºÁ.\u0010D¶õ¿¤¼qÄ\u008bþ\u001d\u000f\u0002^¬Õ\u0010S2¡7\u0017 @u¶#\u009a\u009e\u0080®Ö½PÝÏYÀ\u001b`p}\u0083\u0017nûÛ¹m==z\u009bñ\u0014\u009b\u00062\u0099\"\u0003\u0082.\u0003Z7P6$ÿYMdÚ\u008ek*Q]ù£^P\u009f\u0080åÒÞÎs.\fbá$Ë\u008b²Ò\u0013na_ ±î\"ß\u0019(ÕÎ\u0006â\u0018ù9IMç\u0019\t\u0001\fx\u00046ªG·üÏ ÐÒo÷ã\u0086"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var38 = g(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var38;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[30];
                     short var27 = 7715;
                     long var33 = 6795416555136523158L ^ var11;
                     ɞ = "=RH=";
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[11];
                     int var3 = 0;
                     String var4 = "BIVX»º\u000fì\u0092L\u001càù§\u0014\"Þß\u009bå¹Î¤\u0017vH\u009cÛP)2 biÚ®A\u001aôæÃ\u0083ë%öïÙÅSx§P|ì\u0007\u0091\u000eÜ\u0011\u0006|áÕ\u001ee\u0088£\u009fA£\u0086Ì";
                     int var5 = "BIVX»º\u000fì\u0092L\u001càù§\u0014\"Þß\u009bå¹Î¤\u0017vH\u009cÛP)2 biÚ®A\u001aôæÃ\u0083ë%öïÙÅSx§P|ì\u0007\u0091\u000eÜ\u0011\u0006|áÕ\u001ee\u0088£\u009fA£\u0086Ì"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var29 = var6;
                        var10001 = var3++;
                        long var42 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var29[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[11];
                                    Н = d<"t">(9230, var11 ^ 1639987450766685882L);
                                    ʨ = d<"t">(5644, var11 ^ 5353359593598076081L);
                                    Ֆ = d<"t">(17705, var11 ^ 8912401431436203923L);
                                    return;
                                 }
                                 break;
                              default:
                                 var29[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "-Bº\u0013\u009d§æ\u0084¦\bÏh\u000f·\"0";
                                 var5 = "-Bº\u0013\u009d§æ\u0084¦\bÏh\u000f·\"0".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var29 = var6;
                           var10001 = var3++;
                           var42 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var38;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "À\u0087ñÙUj\u001eé¬\u0092jþ·-é\"\"ìdvò%\u008d\u009b\u001f2n]cÍ?\u009eOR\u0083x\u008f#\u0014õ\u0002'©!0ºÆõÃ-Õ\u0081t¶8Á\u001cä\u008cª\u0092©D\u0010ã\u008cT8\u009c×\u0003edl\u0084´\u0004Sv«8«\u0087uò#a\u0090ÓÑ\u008aT¾¶\u0092^\u0014\u009eËÞ¬\u0099»\u0002®×hPðA\u0013¼û\u0001mWÏ\u009d\u001aReû¹º*\u0011F~\\Wr\u0082õ\u0096/\u0097x";
                  var19 = "À\u0087ñÙUj\u001eé¬\u0092jþ·-é\"\"ìdvò%\u008d\u009b\u001f2n]cÍ?\u009eOR\u0083x\u008f#\u0014õ\u0002'©!0ºÆõÃ-Õ\u0081t¶8Á\u001cä\u008cª\u0092©D\u0010ã\u008cT8\u009c×\u0003edl\u0084´\u0004Sv«8«\u0087uò#a\u0090ÓÑ\u008aT¾¶\u0092^\u0014\u009eËÞ¬\u0099»\u0002®×hPðA\u0013¼û\u0001mWÏ\u009d\u001aReû¹º*\u0011F~\\Wr\u0082õ\u0096/\u0097x"
                     .length();
                  var16 = 'P';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String g(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14722;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_89004C", var10);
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
         c[var5] = g(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_89004C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28297;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_89004C", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_89004C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 33;
               case 2 -> 34;
               case 3 -> 32;
               case 4 -> 62;
               case 5 -> 8;
               case 6 -> 15;
               case 7 -> 29;
               case 8 -> 22;
               case 9 -> 9;
               case 10 -> 37;
               case 11 -> 7;
               case 12 -> 12;
               case 13 -> 30;
               case 14 -> 52;
               case 15 -> 11;
               case 16 -> 58;
               case 17 -> 48;
               case 18 -> 38;
               case 19 -> 17;
               case 20 -> 57;
               case 21 -> 28;
               case 22 -> 39;
               case 23 -> 53;
               case 24 -> 13;
               case 25 -> 6;
               case 26 -> 55;
               case 27 -> 0;
               case 28 -> 21;
               case 29 -> 36;
               case 30 -> 27;
               case 31 -> 61;
               case 32 -> 20;
               case 33 -> 18;
               case 34 -> 5;
               case 35 -> 46;
               case 36 -> 24;
               case 37 -> 43;
               case 38 -> 40;
               case 39 -> 1;
               case 40 -> 25;
               case 41 -> 31;
               case 42 -> 60;
               case 43 -> 19;
               case 44 -> 56;
               case 45 -> 63;
               case 46 -> 26;
               case 47 -> 50;
               case 48 -> 45;
               case 49 -> 54;
               case 50 -> 14;
               case 51 -> 2;
               case 52 -> 42;
               case 53 -> 3;
               case 54 -> 23;
               case 55 -> 47;
               case 56 -> 59;
               case 57 -> 49;
               case 58 -> 41;
               case 59 -> 44;
               case 60 -> 4;
               case 61 -> 51;
               case 62 -> 16;
               default -> 35;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "=$`fl{>*8E;a2\u0007ca$p%";
      k[1] = "\u000fe";
      k[2] = "\u001a[\u000f\u001dof\u0006A\rAur\u0016BFPqz\u0010G\u001c\u001dt~\u0005EFԊ";
      k[3] = "\n\b";
      k[4] = "t\u0001";
      k[5] = "\ng8/I=\u0016}:sS)\u0006~qbW!\u0000{+/R%\u0015yqȨ";
      k[6] = "4=5<+O?2$sVW,5-:";
      k[7] = "5F:\u0006K;6Hb\u0004\r4-T)\u0013K\u0006+F\"\u0003\u0004';d$\u0006\u0017&:S?";
      k[8] = "\u001f\u001awQoz\u001c\u0014/S)u\u0007\bdDoW\u001d\u001asC$`";
      k[9] = "B->*b\r\\%$e\u000e\u0019[)~\u007fh<M/'/)\n";
      k[10] = "\u0006\u007f";
      k[11] = "9WWXyS2XF\u0017\u0015F'S";
      k[12] = byte.class;
      l[12] = "java/lang/Byte";
      k[13] = int.class;
      l[13] = "java/lang/Integer";
      k[14] = "}%\bf:&c-\u0012)V2d!H3";
      k[15] = "u\u001a";
      k[16] = "WN\u0013[mq^]\u001cJa0\u0013\\\u0015_vqnJ\u0006Hp+vJ\u001cie:^";
      k[17] = "\u001fAUY\u0002\u0012\u0016RZH\u000eS[cJH\u0012Y\u0007";
      k[18] = boolean.class;
      l[18] = "java/lang/Boolean";
      k[19] = "\u0019{\u001a\u001dEp\u0016y\u0019\u000e\u0002w\n4'\u0019\u0012";
      k[20] = "Y;q\u000fj_V9r\u001c-XJtt\u001e!O\u001d\u001bk\t+^Z.o\u0003\u0014MA;j\u000b0IA\tw\u000b'";
      k[21] = void.class;
      l[21] = "java/lang/Void";
      k[22] = "nG'4\u0005/r]%h\u001f;b^ny\u001b3d[44\u0016*h\u001b5sY-h[$u\u0000tV\\.~\u0018-BZ.n\u00124u}!t\u00136dG\u0002{\u0004?";
      k[23] = "\u0018\u0003\u0005P|b\u0013\f\u0014\u001f\u0006f\u0000\r\u0004P0b\u0017";
      k[24] = ",B?)K/0X=uQ; [vdU3&^,)X**\u001e>bX.6B=)Z5.]9i]t\"B?)i6\"I=uk?%U*bW9&";
      k[25] = "<_";
      k[26] = "H~";
      k[27] = "xZz\u001a&]d@xF<ItC3W;Zr\u0006nQ \\~Fz\u001a\u0007Mc\\tZ3";
      k[28] = "!7\u0013@=\"*8\u0002\u000f\\,!3\u0006U";
      k[29] = "'zng\u00025(xmtE245Uc_5,|}BE!(hl";
      k[30] = "*'";
      k[31] = " >";
      k[32] = "R[";
      k[33] = "|; |\n=`!\" \u0010)p\"i1\u0017:vg47\f<z' |+<a )5+-g=.<\u001f";
      k[34] = "\u000boS`S2\u0004mPs\u00145\u0018 vd\u001e4\u0013kw`\u0013%\u000ec";
      k[35] = "T\u0003Du\u000b$J\u000b^:g0M\u0007\u0004 \u0001\u0014P\u0001]p@#";
      k[36] = "Ze";
      k[37] = "aM";
      k[38] = "4\u0007";
      k[39] = "\u001bu";
      k[40] = "\u0014'";
      k[41] = "+^";
      k[42] = "j\u0005jK\u001cmj\u0005}\u0017\u0010bpN}\t\u0010ww?,PI7";
      k[43] = "G]q\u0010OUG]fLCZ]\u0016fRCOZg4\f\u0016";
      k[44] = "\u0013f\u001eJ2j\u000f|\u001c\u0016(~\u001f\u007fW\u0007/m\u0019:\u0015\u000b'x\u0015z\u001eJ\tS\u0013s";
      k[45] = " ]O\u00117uU}D\u001e&:4sO\u0015\"`@";
      k[46] = "7pr,\u007f\u0015+jppe\u0001;i;aa\t=la,l\u00101,`vd\f+,Vjl\u0014\rv|n~";
      k[47] = "[Y\t\\\u0012\u0019GC\u000b\u0000\b\rW@@\u0011\f\u0005QE\u001a\\\u0001\u001c]\u0005\b\u0017\u0001\u0018AY\u000b\\\r\u0003P^\u0002\u0017N![O\u001b\u001e\u0005";
      k[48] = "D\u0012~}sDX\b|!iPH\u000b70nCNNu<fVB\u000e~}H}D\u0007~6s";
      k[49] = "--|(;T17~t!@!45e&S'qhc=U+1|(\u0007T/=~t\u001aD6+rh.";
      k[50] = "y`.\u0007\u0017`ro?Hpbgd?\u0003K";
      k[51] = "\u0002\"o*+%\t-~eG&\u0007/|*k";
      k[52] = "/F\u001dGSB3\\\u001f\u001bIV#_T\nNE%\u001a\t\fUC)Z\u001dGcX/X\u001f\bOd%@\u000e\u0000OP";
      k[53] = "b2\u0012\u0004\rP|:\bKYLx} \u0000EIi'\u0001\u0017lP|#\u0011\u0011pQz6\u0005\b";
      k[54] = "\u0002\u0005";
      k[55] = "7uLJ{^2:xR!R\u001cfHJ,x(`J^!d)f_J8";
      k[56] = "\u001d_";
      k[57] = "^7\u0014PQ\u0011@?\u000e\u001f\u001c\u000bZ5\u0017C\r\u0001Z\"LP\u000b\u000bY?\u0001\u001f>\u0010[;\u000bR=\u000b[:\u0007P\u0011";
      k[58] = "8\u0002in\u001c|M\"ba\r30:qf\u0004zX";
      k[59] = "a\u0011\u0018\u0012\u001d#a\u0011\u000fN\u0011,{Z\u000fP\u00119|+_\r@";
      k[60] = "XNx\u001e7\u0005XNoB;\nB\u0005o\\;\u001fEt;\u0004l";
      k[61] = "bpm\u00032m~jo_(yni$N/jh,o[%vy,~T0}#G|H.lNcdN%tachA%";
      k[62] = "fcBj^0xkX%8$\u007fjgn\u0004";
      k[63] = "'iJS*b;sH\u000f0v+p\u0003\u001e4~-uYS9g!5H\u000b=y<h\u0003\u001e4~-uYS;\u007f)o\u00038.r&on\u00159c\u000bt@\u00109y,";
      k[64] = "d60\t\u001f\nd6'U\u0013\u0005~}'K\u0013\u0010y\fr\u0014F";
      k[65] = "Z\u001fQ/)\u001bF\u0005Ss3\u000fV\u0006\u0018b7\u0007P\u0003B/:\u001e\\Cqm4\fT\u0001E";
      k[66] = "G/\u001b\u0004(XY'\u0001K|D]`$\u000b`AL:\b\u0017OC];\u00196r_H/\u0000";
      k[67] = "wX";
      k[68] = "XT";
      k[69] = "'cx\u001c<z;yz@&n+z1Q\"f-\u007fk\u001c/\u007f!?zD+a<b1Q\"f-\u007fk\u001c-g)e1w8j&e\\Z/{\u0005tlA/h-";
      k[70] = "<1\u0003G-f<1\u0014\u001b!i&z\u0014\u0005!|!\u000bB[u?";
      k[71] = "\u0016*\u0019W5H\n0\u001b\u000b/\\\u001a3P\u001a+T\u001c6\nW&M\u0010v\u001b\u000f\"S\r+P\u001a+T\u001c6\nW$U\u0018,P<1X\u0017,?\u001d#~\u00119\n";
      k[72] = "cN\u0019WA6cN\u000e\u000bM9y\u0005\u000e\u0015M,~t_L\u001an";
      k[73] = "PW9<A3%w23P|Xo!4Y50";
      k[74] = "3PB\n%L/J@V?X?I\u000bG;P9LQ\n6I5\fPP>U/\fJF=\\?VV\n\u0007U=[@V\u001a\\/QDC2";
      k[75] = "H22[\u0000\u007fT(0\u0007\u001akD+{\u0016\u001ecB.![\u0013zNn3\u0010\u0013~R20[\u001feC59\u0010\\GH$ \u0019\u0017IF40\u0012\u001dx^";
      k[76] = "v\u001dw5Zb_$k/X>E0{,\u0013/B#}iN)Y%q)Zb~4l3T\"Jj";
      k[77] = "!Z\u0006nBG\bc\u001at@\u001b\u0012w\nw\u000b\n\u0015d\f2V\f\u000eb\u0000rBG)s\u001dhL\u0007\u001d-";
      k[78] = "W.=<az\u0001d$oy\u0003\u0015x#\u0000ogVefm=d_r_mygVzbdc<\u0000\u0015";
      k[79] = "]8[v\u001cq\r)Y\u0011Zb\n #(Ot\u001a#\u0012mCv\u00015#/E`\u0004aJ\u007fTbc";
      k[80] = "nufX=^i\u007fk[TFccOK>tbshW2@t\u000f-V6Np6h[h@~\u000fyK0\u0017`2pQkA\u000f";
      k[81] = "mbZbrQ#nZ;\u0015^\u007fyw=z^\u007f\u007f3*s@ldC3$\b,\u0005";
      k[82] = "*|Vt!\u0018zoZq@\u0014.jm2$7.}W$-\u0001C(Nu\u007fB;hL%*{";
      k[83] = "b'\u0006Q\u0004*4'\\\u0010aƝ[s\u0006[\u0018o#4L\f\u0000.";
      k[84] = "nn7'qY{tbv@\u000f{qj#)\u0003B\u007fj3-ewr6>y\b%q?)@";
      k[85] = "ZR\u0002\u001e*\r\u0006U\u0003H[M\u001eQ\\Y[\n\u0001\n\u0006T`V\u0006\u000bP%j[\u0006\u000bSU`]XZ=\u001c5\u000b\u001f_\u0001\u001f7\u0006\bL=";
      k[86] = "\u000f\u0012&=\u0012v\rFq&K\tL\u0016w6r0\\\u0017g!CuP\u0015|7r8[\u001b 4\u00022]EqZ";
      k[87] = "dj-95<2jwxPʀ];r=kvfgu<=\u0007a`*9!<=g+oP";
      k[88] = "\nI8!\u0017g\u001fH~5g<\u0007\u0018zKV0\u0001Gh;\\6_\u0016\u0006'\u001e;\u0013Ez7\u0003<\u001cyku\u001d'\u0004\u0013j!\u0016=a\u0014{/_2\\\u001dat\t]";
      k[89] = "\u001aCPu\u0018I\u000f\u000b\u00176)\u001ct\u0007\f3\u0012AO[\u000b2D0H\\T7X\u000b\u0014[Ua)";
      k[90] = "z\u0014\fxVF&\u0013\r.'\u0006;\u0019H?]\u001c \u001c3rJ\u001dx\u001dCxLC)s\u000f$\u0018F7HS#\u0019\u0010F";
      k[91] = "\u0018h ]{(Nhz\u001c\u001ez!j#\u001daj\u001ec\u007f\ra\u0013N>c\u0019g,Gbs\u0019\u001e";
      k[92] = "'H\u007f0J\u001d2I9$:K+6 <SCLA+6C\\}\u0004'4XJLA+6C\\}\u0004'4XJL";
      k[93] = "rJj$\u000e\t\u007fGrza\u0017nHqx6@7\u001a+\u0014\u001c\u0016p\u0015zd\u0011\u001bhK";
      k[94] = "n8I^JLjl\u0018HN*({\u0016NL*nk\u001bKZ\u001b+g\u0019PL*:|\u0013\nN\u00173fH\\!";
      k[95] = "{\u0019e6\f\u0019-\u0019?wiOBM7a\u0010Ys\b;c\u000bOBM7a\u0010Ys\b;c\u000bOB";
      k[96] = "U\t!J:,\u0003\t{\u000b_~l]s\u001d&l]\u0018\u007f\u001f=zl]s\u001d&l]\u0018\u007f\u001f=zl";
      k[97] = ".'=F]\u007fu\"1OVCx& `Q*k\u0000;NI$q&:W1zz$%N\f(h,'G1";
      k[98] = "*Qgvj\u001e?K2'[\\1M#r\u001cLXB:'+\u001b5\u00109.<\"*Qgvj\u001e?K2'[";
      k[99] = "O#Vp\u00178\u0002z\u0005,r\t.Pl ri\u0016r^l\u00113\u000e$G";
      k[100] = "I\u000fh\"\u0003\u0014\u0015\bitrS\u000f\t2\u0019NHJS&\"\u0012OK\u0005W";
      k[101] = "Rc\tht \u00027M$q[\u0010d\t\u0010% \u0010`\u001a8Hg\f6N$s;\u000b7\u0018U%&\u000f1\u001ah,<Tgu";
      k[102] = "2\u0018f3\bTl\u000fa+U0n\u001ef!\u000e\\\\J\"qT\n\u000bJw.\u0010U6\u0018e&\u0012\\\u000bJq=\u001bQo\u0014f:\u0003\f\u000b";
      k[103] = "x\u0000\u000fH\ri$\u0007\u000e\u001e|.##W\f\u0011(\u000f\u000eK\u001e|n#X\u000b\u0002G2$Y]s";
      k[104] = "s\u001d\u0016$5 /\u001a\u0017rD\u007f\"\u001cFc$\u001b~\u0017I!*kt\u0011\u0017pD";
      k[105] = "]b[_:{Hc\u001dKJ.[.$S1=_4\u000eXJ}Qm^Dq!Vl\b5!q\b8\u0015\u000f4pN,e";
      k[106] = "ni}\u0015\u0016\u001fbbcP|\u0011ooz\u0003\u0011 n_a\u0015\u001d\u001af\u0004$\u0005\u0010\u0005r5a\t\u0012\u001ed\u0004!\bCGx?}\u000fB\u0011\t";
      k[107] = "fY\u001bV9aaS\u000fMPe{\u000f\u000fB\u00071&YU\u0016Pw!\u0012\u0013G:p+\u0006\b";
      k[108] = "]BTa=!\u0001EU7L{\u001ao\u000f3*yaN\u000fb<#\f\u001c\fk+\u001a";
      k[109] = "h3\u0012@>Dn-\u001d\u0019NT\u0007w\u001b\u001du\t<+\u001c\u001c#x;,C\u0019?Cg+BON";
      k[110] = "5\bA</*2\u0002U'F%$OQ#*\u0017p\u000b\u0000{y@4\\Nt)09QV*F<rCI-,;xWRD";
      k[111] = "\u0004<\u000e6\u0006z\u0000h_ \u0002\u001cVaW!\u0000\u001cPxTb\u0002!Yb\u000f4m";
      k[112] = "<U1(V\n`R0~'OiVs~`_\u0000Q4m\u001dJp@r.C1<U1(V\n`R0~'";
      k[113] = "Bty\u000eSF\u0012gu\u000b2JFbBHVhMux^__+yrRHOHuyL\r%";
      k[114] = "DFtYhLHMj\u001c\u0002PBWtD\u007fS{BxOcIL+sNbUIH\u007fE|\u0010#";
      k[115] = "4\u0016+FarpH/\u001feJqK\u0000\fb'DV0\u0014oJ4F&\u0004e{qJ$\u001fsJ";
      k[116] = "z<\u000eB\u00038!9\u0002K\b\u00048=\u0013d\u000fm?\u001b\bJ\u0017c%=\tSo=.?\u0016JRo<7\u0014Coi>4W@R`$o\u0001/";
      k[117] = "\t\u0000#\u001d<\u0018_\u0000y\\YΈ0\u001cy_&\\^]gB`";
      k[118] = "#\u0016:*s\u0001q\u00042(z<\u007f\u0016)3qPMGno)\u0004\u001aG2l-M!\u001b5m{<#\u0010)!wX}\u0007.9*<";
      k[119] = "\u0012\u001f\\~$k\\\u0013\\'Cq\u0000\u0017T=?f\u0017#X:?j\u000b\u0017NFzk\u000f\u0019J\u007f?fQ\u0017DF.v\t@Z{'lR\u00165";
      k[120] = "!TaAd!q\u0000%\raZwSa95!cWr\u0011Xf\u007f\u0001&\rc:x\u0000p|";
      k[121] = "E0|\u0005^Z\u00130&D;Ҙ|d|\u000fB\u001f\u0004#6XZ^";
      k[122] = "\u0007y\u001fw\bFQyE6mȊ>-\u001c.Q\u0018G{V7\u0002\u0000";
      k[123] = "K[\u0018\\\bG\t\u001b\u0005\\f@L_\u001a\u001af\u0011Q\u001aF\u0011]MV\u001b\u0010`\u0018UZO\u001d_\u001aWXY}\r\u001bI\u000eJ@\u0004\u0001\u0012X%";
      k[124] = "\u0000<Blu\u0017\u0013rQf\u0014\u0004\u000e~lao\u0017\ndFj\u0014W\u0004=\u0016v/\u000b\u0003<@\u0007wU\fiL{d\u001b\u001fc-";
      k[125] = "q$\u000fh\f\u001bspXsUd#)Pt\u0001d%0S7\u0003Y,*\bal";
      k[126] = "]w;$z \u000bwae\u001fՀdp3`nr\u0018qncu\u001b";
      k[127] = "\u0005\u001ca\u001e\u0002k\\D!\u0013>t\u000e\n$3On\u000e\u0001X@T~\u001a\u0001i\u0005X|\u0001\u0017X\u0014Cv[\u0015e\u001dY-\rz";
      k[128] = "F-Q+TG\u0002sUrP\u007f\u0000mQlF\u007fF}\\iPN\u0003q^rF\u007fNzP.E\u000fD|\u000e\u007f+N\u0012w\u000e~[D\u0014)_\u0010F\u0002\u001b/_-O\u0018@y0";
      k[129] = "\u00078\r7\u001bLQ8Wv~\u000f>iR3E\u0006\u00055U2\u0013w\u00022\n7\u000fL^5\u000ba~";
      k[130] = "\u001azWC?7F}V\u0015Nw^y\t\u0004N0A\"S\tulF#\u0005xwb\u001bd\u0002Dt`\u0016s\u0011x";
      k[131] = "8\u001dRF\\~n\u001d\b\u00079ҍ\u0001\u0016\fD^yxOT\u0004S";
      k[132] = "5EA$x\\{BL2AK-GZ0\u0006[D\u0012J=\u007f[4\u0018Lc.55EA$x\\{BL2A";
      k[133] = "G-~\u001epL@'s\u001d\u0019RK+R\u0019}@KWoJg\u0007]'~\f$Y&";
      k[134] = "Qz\u0014y^k\u00070\r*F\u0012\u0007,\nEPvP1O(\u0002uY&v";
      k[135] = "\u001bx)s|\u0002Ej.,\u000e\u001bCWv6o\bBg|\fh\u001b$:\u007f1|YOv)4eg\u0015gps`\u0017\u001fa.\"\u000e";
      k[136] = "\u000ft<u\u001e\rSs=#oMNyx2\u0015WU|\u0003\u007f\u0002V\r}su\u0004\b\\\u00132#\u000f\b]c8%QY3/dqTG\bscp\u00026";
      k[137] = "54\u001aJsac4@\u000b\u0016Ҹ\feEN-+79BO{Z0>\u001dJgal9\u001c\u001c\u0016";
      k[138] = "6}n\t\u0013K`}4Hv¬\u000f,1\rM\u00014p6\f\u001bpdtnBO\u001d6wgUv";
      k[139] = "\u0010?]\t\u0018\u001fDkB\u001d\u0000pRlL&\r\u0016BlT\t\t\u001c)jTU\u0014ID8W\\\u0003pD|TU\u000bMMf\u000f\u0003d";
      k[140] = "Z3*3?Z\nl,<.&(\u001c\u0007^O\u001f\f8\u007fr3OS>pc";
      k[141] = "6<, 1;wlf%K\u001b\u0004[\r\u000b\u0004\u0013\u001eK\u0011\u0007\u000e\u0017\u000fL\rBra+g)>-2$~f";
      k[142] = "\u0014?vSA\u0013Uo<V;\u000e\u0011bjM;J\f<7@\u0000\u0016\u000b=a1GM\u001b{e[@G\u000f`\f\\F\u0012Sl1U\\I\u0005\u0003";
      k[143] = "LXB\\`W\u0005CI\u0004__w\u001d\u0015YdOLA\u0012X2>";
      k[144] = "KWZxl,\u001bFX\u001f-8\t7\u001bu9<\u000e\u0006^y;'\u00187\u001c\u007f-\"L^Ln/E";
      k[145] = "VW\u0010\rKA\u000f\u001b\u000f\r\f*\n\n\u0015\u000bSF8[TT\u000f\u0012o[\u000eT\u000f[T\u0007\tUY*\u0002\u001a\rS[\u0017\u000b\u0000V\u00054";
      k[146] = "[^\u000bM\u000ecVS\u0013\u0013a}G\\\u0010\u00116*\u001e\u000fL}\u001c|Y\u0001\u001b\r\u0011qA_";
      k[147] = "p}5eGe l7\u0002\u0011a2\u001dth\u0012u5,1d\u0010n#\u001dsb\u0006kwt#s\u0004\f";
      k[148] = "\u0013q\u001c!)WOv\u001dwX\u0017S\u007fYf#3NjC\u001ad\u000b\u0010-R!8\f\u0011{#q<T_/N#?]H\u0016";
      k[149] = "vLP\u0017'G\u007f\u0010@\u0017^\u0011u\u001bp\u0015&\u0000c\u001aP\u00133\u0014\u0019\u0018\u0010\u0013!\u0001&\u0011L\u0003!xt\nOP1E}\u0010\u0014\u0006^";
      k[150] = "Bo\u0018S7(\u0012~\u001a4g;\u0006f\u001147+\u0010v\u001b\u0005r'\u0012m\r4";
      k[151] = "L\u0017!\u0002\u000b|\u001e\u0005)\u0000\u0002A\u001a\u00172 \u0012;\u0014\u001c!{R&JA?@\u000e!K\u0017N";
      k[152] = "\u0017Y\u0002m!fAYX,Dƽ.\r\u0002g=#VJH0%b";
      k[153] = "\u0004Ce'7jTRg@v~F#-/rq\u0004Haywh:\u001d}8i:SMl:\u000e";
      k[154] = "wAp''\u00002Fi<3k \u001d}=.<wC*eBRs\r(\"-P-\u0001((";
      k[155] = "~\u0015pda\u001d>\u0017 1X\t-\u0000*75e|\fr`)^ \u000bs6X\\*\u00074 i\u0019&\u0005/6X";
      k[156] = "S<9vM3@r*|,#Qm;fPO\th:dW~Ld8\u007fAO\th:dW~Ld8\u007fAO";
      k[157] = "K\u007f\"+\u001a5\u001bn LL1\t\u001fj#_.Kt&uZ7u";
      k[158] = "!,90;#}+8fJwp7Lz6ufK;o&}a(awpd\u001drlg3c,7`e(u\u001d";
      k[159] = "\u0018\u0005-[\u000b\fV\u0002 M2\u0004\u000f\u001f\u0015KV\u0018\u0004czOR[\u0007\u0013pI\f\ni";
      k[160] = "\fR7L5\u0011\\C5+v\u0015W[.Mm\u001e]2~FlF\\Bt@2\u00172";
      k[161] = "z\b$}t\t%[+d;u(P fb\u0014%LFy1\u000byL6hwH'7-~3\u0005zZ\u007f}:\u0012C";
      k[162] = "7\u000b\u007fnEEc\u000fc(N>v\fu.I>2\u00020nU\u0005n\u000518$Uj]\u007flI\u0007iThU\u001dP~^n.ITb\u0018eU";
      k[163] = "7yfq $ay<0EϹ\u000e(9u~n5t>t(\u001f2saq4$nt`'E";
      k[164] = "(%p_+\u000bv2wGvot#pM-\u0003Ft3\u0013{U\u00113cRz\u0000a>nJ$o(%p_+\u000bv2wGvo";
      k[165] = "\u00197Hi\u0007c\u0014:P7h}\u00055S5?*\\f\u000eY\u0015|\u001bhX)\u0018q\u00036";
      k[166] = "z\u0016\u001f!\u0012v;FU$hIHr!\u0012?XBo \n._^*\\|\ntzV\u0003/\u0005m5";
      k[167] = "\u0001\u001b\u0017\"\u0000d\u0006T\u0017i\u001c\u0006WI\u001b\u0018\u001ec]M\u0001?y:_\u001b\\\"BfX\u001a\nS";
      k[168] = "\u0003r`}'\u001d\u0001,l}-rT.|!0%\u0001~-y\\K\n6w:7\u0012F)w}";
      k[169] = "{;jZ=i-;0\u001bXГB0h\b&n!<7[ ";
      k[170] = "\u001dwORxGMfM5(JGp\\\\=C#&ZU\u007f@S,\\\u000b..\u001dwORxGMfM5";
      k[171] = "]*`V(a\u000b*:\u0017M\u001ed~`\\4$\u001c9*\u000b,e";
      k[172] = "~e`V2U\"ba\u0000C\u000f$n2\u001d\u0004\u0000B>8Rx\u001fyb?S.nso?S-\u001eyia\u0002C";
      k[173] = "pye\rRhq7`^\u0013\u0010,#\u0004\u0004\u0013p7-oA\u0014i,9";
      k[174] = "yG/6JAtJ7h%TiT0aIf9\u0013a\u0006\u0019V;\u0013!=EQ:EP:B\u000e?YkfE\u000fi(";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(2039276745985881L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(2039276745985881L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(2039276745985881L, 0L);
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
         if (var8 != 255 && var8 != 212 && var8 != 254 && var8 != 231) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_89004C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
