package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.impl.C_00B3D6;
import org.rusherhack.client.impl.C_0954A2;
import org.rusherhack.client.impl.C_188B1C;
import org.rusherhack.client.impl.C_2EDE41;
import org.rusherhack.client.impl.C_338860;
import org.rusherhack.client.impl.C_5BB6CC;
import org.rusherhack.client.impl.C_6C712C;
import org.rusherhack.client.impl.C_74E8E5;
import org.rusherhack.client.impl.C_75C6FC;
import org.rusherhack.client.impl.C_7B66BF;
import org.rusherhack.client.impl.C_89894F;
import org.rusherhack.client.impl.C_95D639;
import org.rusherhack.client.impl.C_9A59AA;
import org.rusherhack.client.impl.C_A4B63F;
import org.rusherhack.client.impl.C_B4FC8B;
import org.rusherhack.client.impl.C_C0940A;
import org.rusherhack.client.impl.C_D0D219;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;
import oshi.SystemInfo;

public final class C_D4316F {
   public static final long ӣ;
   private final C_7B66BF Ą;
   private static final File Ù;
   private final C_0954A2 Ϭ;
   private final C_5BB6CC Ξ;
   public static final boolean Ք;
   private final C_9A59AA ɖ;
   private final C_188B1C Ѻ;
   private final C_B639B7 Ě;
   private final JsonConfiguration У;
   public static final SystemInfo ą;
   private final C_B4FC8B Р;
   private final C_2EDE41 ý;
   private final C_6C712C ո;
   public static C_D4316F π;
   private final C_463632 Ȗ;
   private final C_75C6FC ǿ;
   private final C_00B3D6 ϼ;
   public static final boolean ծ;
   private final C_D0D219 ҟ;
   public static final EventBus Վ;
   public static final boolean Ƴ;
   private final C_C0940A Ī;
   public static final File ˠ;
   private final C_89894F γ;
   private final C_A4B63F ԛ;
   private final C_338860 ք;
   private final C_74E8E5 w;
   private final C_95D639 Ï;
   public static final Path Č;
   public static final Logger Ԥ;
   private static final C_A0C98F č;
   private static String[] ѷ;
   private static final long a;
   private static final String[] b;
   private static final String[] c;
   private static final Map d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h;
   private static final String[] i;

   public static void Ѫ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_D4316F.a J
      // 03: ldc2_w 76619937971308
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 8545140061873046718
      // 0b: lload 0
      // 0c: invokedynamic ª (JJ)[I bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w 8550885410034542873
      // 15: lload 0
      // 16: invokedynamic ¢ (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 2
      // 1c: ifnonnull 71
      // 1f: ifnull 58
      // 22: goto 2f
      // 25: ldc2_w 8551858537246197852
      // 28: lload 0
      // 29: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: ldc2_w 8550885410034542873
      // 32: lload 0
      // 33: invokedynamic ¢ (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w 8547968831188354824
      // 3b: lload 0
      // 3c: invokedynamic t (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aconst_null
      // 42: ldc2_w 8550885410034542873
      // 45: lload 0
      // 46: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: goto 58
      // 4e: ldc2_w 8551858537246197852
      // 51: lload 0
      // 52: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: new org/rusherhack/client/C_D4316F
      // 5b: dup
      // 5c: invokespecial org/rusherhack/client/C_D4316F.<init> ()V
      // 5f: ldc2_w 8550885410034542873
      // 62: lload 0
      // 63: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: ldc2_w 8550885410034542873
      // 6b: lload 0
      // 6c: invokedynamic ¢ (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w 8550270024058116751
      // 74: lload 0
      // 75: invokedynamic t (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: return
   }

   public C_74E8E5 Ǿ() {
      long var1 = a ^ 11372136522211L;
      return c<"é">(this, 7719433056278022304L, var1);
   }

   public C_5BB6CC ҁ() {
      long var1 = a ^ 13423147722444L;
      return c<"é">(this, -6050032972363892778L, var1);
   }

   public C_9A59AA Ĥ() {
      long var1 = a ^ 115856067297820L;
      return c<"é">(this, -8585453751240958903L, var1);
   }

   public C_C0940A Ū() {
      long var1 = a ^ 31245790352300L;
      return c<"é">(this, 1829492604126966791L, var1);
   }

   public C_B639B7 İ() {
      long var1 = a ^ 16938718212980L;
      return c<"é">(this, 4160432107760402568L, var1);
   }

   public C_2EDE41 ӡ() {
      long var1 = a ^ 112380220793913L;
      return c<"é">(this, -1242473374639956232L, var1);
   }

   public C_0954A2 Ֆ() {
      long var1 = a ^ 66959598488550L;
      return c<"é">(this, 82442659819063618L, var1);
   }

   public C_6C712C ü() {
      long var1 = a ^ 112742866925366L;
      return c<"é">(this, -4770047307026323191L, var1);
   }

   public C_A4B63F ѐ() {
      long var1 = a ^ 133879807964916L;
      return c<"é">(this, 8951362391464006402L, var1);
   }

   public C_89894F А() {
      long var1 = a ^ 124081074258628L;
      return c<"é">(this, -4019862881123166677L, var1);
   }

   private C_D4316F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_D4316F.a J
      // 003: ldc2_w 784329842919
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: aload 5
      // 00d: dup
      // 00e: invokespecial java/lang/Object.<init> ()V
      // 011: new org/rusherhack/client/C_B639B7
      // 014: aload 5
      // 016: dup_x2
      // 017: dup
      // 018: pop2
      // 019: dup
      // 01a: invokespecial org/rusherhack/client/C_B639B7.<init> ()V
      // 01d: putfield org/rusherhack/client/C_D4316F.Ě Lorg/rusherhack/client/C_B639B7;
      // 020: new org/rusherhack/client/api/config/JsonConfiguration
      // 023: aload 5
      // 025: dup
      // 026: pop2
      // 027: dup
      // 028: ldc2_w -6189107038401774245
      // 02b: lload 1
      // 02c: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: invokespecial org/rusherhack/client/api/config/JsonConfiguration.<init> (Ljava/io/File;)V
      // 034: putfield org/rusherhack/client/C_D4316F.У Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 037: ldc2_w -6188743560834328523
      // 03a: lload 1
      // 03b: invokedynamic ª (JJ)[I bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w -6188559737514641558
      // 043: lload 1
      // 044: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc2_w -6188182559204695844
      // 04c: lload 1
      // 04d: invokedynamic ¢ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: sipush 15841
      // 055: ldc2_w 5075555298731152301
      // 058: lload 1
      // 059: lxor
      // 05a: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: swap
      // 060: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 065: ldc2_w -6187171978645614073
      // 068: lload 1
      // 069: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 3
      // 06f: ldc2_w -6188940166500570551
      // 072: lload 1
      // 073: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 3
      // 079: ifnonnull 150
      // 07c: ldc2_w -6186150411165490049
      // 07f: lload 1
      // 080: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ifne 147
      // 088: goto 095
      // 08b: ldc2_w -6186526288364219177
      // 08e: lload 1
      // 08f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ldc2_w -6188940166500570551
      // 098: lload 1
      // 099: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -6183526725316107936
      // 0a1: lload 1
      // 0a2: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ifeq 0ff
      // 0aa: goto 0b7
      // 0ad: ldc2_w -6186526288364219177
      // 0b0: lload 1
      // 0b1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ldc2_w -6188559737514641558
      // 0ba: lload 1
      // 0bb: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w -6188940166500570551
      // 0c3: lload 1
      // 0c4: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w -6189600454655671806
      // 0cc: lload 1
      // 0cd: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: sipush 13765
      // 0d5: ldc2_w 2952681721244998548
      // 0d8: lload 1
      // 0d9: lxor
      // 0da: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: swap
      // 0e0: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0e5: ldc2_w -6188911353487743541
      // 0e8: lload 1
      // 0e9: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 3
      // 0ef: ifnull 330
      // 0f2: goto 0ff
      // 0f5: ldc2_w -6186526288364219177
      // 0f8: lload 1
      // 0f9: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: ldc2_w -6188559737514641558
      // 102: lload 1
      // 103: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w -6188940166500570551
      // 10b: lload 1
      // 10c: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w -6189600454655671806
      // 114: lload 1
      // 115: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: sipush 16525
      // 11d: ldc2_w 5904091215628906205
      // 120: lload 1
      // 121: lxor
      // 122: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: swap
      // 128: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 12d: ldc2_w -6188253158127333002
      // 130: lload 1
      // 131: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 3
      // 137: ifnull 330
      // 13a: goto 147
      // 13d: ldc2_w -6186526288364219177
      // 140: lload 1
      // 141: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: ldc2_w -6188940166500570551
      // 14a: lload 1
      // 14b: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -6185015319954572467
      // 153: lload 1
      // 154: invokedynamic t (Ljava/lang/Object;JJ)[Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: dup
      // 15a: astore 4
      // 15c: arraylength
      // 15d: aload 3
      // 15e: ifnonnull 63a
      // 161: ifle 330
      // 164: goto 171
      // 167: ldc2_w -6186526288364219177
      // 16a: lload 1
      // 16b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: ldc2_w -6189107038401774245
      // 174: lload 1
      // 175: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w -6186150411165490049
      // 17d: lload 1
      // 17e: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aload 3
      // 184: ifnonnull 63a
      // 187: goto 194
      // 18a: ldc2_w -6186526288364219177
      // 18d: lload 1
      // 18e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: ifne 330
      // 197: goto 1a4
      // 19a: ldc2_w -6186526288364219177
      // 19d: lload 1
      // 19e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: new java/io/File
      // 1a7: dup
      // 1a8: ldc2_w -6188940166500570551
      // 1ab: lload 1
      // 1ac: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: sipush 26209
      // 1b4: ldc2_w 5684914934367717409
      // 1b7: lload 1
      // 1b8: lxor
      // 1b9: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w -6185190588234553756
      // 1c1: lload 1
      // 1c2: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 1ca: dup
      // 1cb: astore 0
      // 1cc: ldc2_w -6186150411165490049
      // 1cf: lload 1
      // 1d0: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: aload 3
      // 1d6: ifnonnull 200
      // 1d9: ifne 270
      // 1dc: goto 1e9
      // 1df: ldc2_w -6186526288364219177
      // 1e2: lload 1
      // 1e3: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: aload 0
      // 1ea: ldc2_w -6183526725316107936
      // 1ed: lload 1
      // 1ee: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: goto 200
      // 1f6: ldc2_w -6186526288364219177
      // 1f9: lload 1
      // 1fa: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: ifeq 241
      // 203: ldc2_w -6188559737514641558
      // 206: lload 1
      // 207: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: aload 0
      // 20d: ldc2_w -6189600454655671806
      // 210: lload 1
      // 211: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: sipush 27959
      // 219: ldc2_w 8888041361537565557
      // 21c: lload 1
      // 21d: lxor
      // 21e: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: swap
      // 224: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 229: ldc2_w -6188911353487743541
      // 22c: lload 1
      // 22d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 4
      // 234: goto 272
      // 237: ldc2_w -6186526288364219177
      // 23a: lload 1
      // 23b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: athrow
      // 241: ldc2_w -6188559737514641558
      // 244: lload 1
      // 245: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: aload 0
      // 24b: ldc2_w -6189600454655671806
      // 24e: lload 1
      // 24f: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: sipush 7010
      // 257: ldc2_w 4760065864056730927
      // 25a: lload 1
      // 25b: lxor
      // 25c: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: swap
      // 262: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 267: ldc2_w -6188253158127333002
      // 26a: lload 1
      // 26b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 4
      // 272: astore 6
      // 274: aload 6
      // 276: arraylength
      // 277: istore 7
      // 279: bipush 3
      // 27a: bipush 2
      // 27b: ishr
      // 27c: bipush 1
      // 27d: dup
      // 27e: pop2
      // 27f: dup
      // 280: istore 8
      // 282: iload 7
      // 284: if_icmpge 2c5
      // 287: aload 6
      // 289: iload 8
      // 28b: aaload
      // 28c: astore 9
      // 28e: new java/io/File
      // 291: aload 9
      // 293: dup_x1
      // 294: dup
      // 295: pop2
      // 296: dup
      // 297: aload 0
      // 298: aload 9
      // 29a: iinc 8 1
      // 29d: ldc2_w -6185316315978127182
      // 2a0: lload 1
      // 2a1: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 2a9: ldc2_w -6187327189757575902
      // 2ac: lload 1
      // 2ad: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: iload 8
      // 2b4: aload 3
      // 2b5: ifnonnull 63a
      // 2b8: goto 282
      // 2bb: ldc2_w -6186526288364219177
      // 2be: lload 1
      // 2bf: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: ldc2_w -6188559737514641558
      // 2c8: lload 1
      // 2c9: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: sipush 29257
      // 2d1: ldc2_w 2997438670551718915
      // 2d4: lload 1
      // 2d5: lxor
      // 2d6: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ldc2_w -6187928788327003118
      // 2de: lload 1
      // 2df: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ldc2_w -6187171978645614073
      // 2e7: lload 1
      // 2e8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: goto 330
      // 2f0: astore 4
      // 2f2: ldc2_w -6188559737514641558
      // 2f5: lload 1
      // 2f6: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: sipush 30699
      // 2fe: ldc2_w 22625582714493344
      // 301: lload 1
      // 302: lxor
      // 303: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: ldc2_w -6185190588234553756
      // 30b: lload 1
      // 30c: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: bipush 2
      // 312: bipush 3
      // 313: ixor
      // 314: dup
      // 315: dup
      // 316: pop2
      // 317: anewarray 4
      // 31a: bipush 1
      // 31b: dup
      // 31c: pop2
      // 31d: dup
      // 31e: bipush 5
      // 31f: bipush 3
      // 320: ishr
      // 321: bipush 1
      // 322: dup
      // 323: pop2
      // 324: aload 4
      // 326: aastore
      // 327: ldc2_w -6189877334555388514
      // 32a: lload 1
      // 32b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: invokestatic org/rusherhack/local/LocalResources.install ()V
      // 333: ldc2_w -6187305255100777472
      // 336: lload 1
      // 337: invokedynamic ª (JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: ldc2_w -6186984194715501774
      // 33f: lload 1
      // 340: invokedynamic ª (JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: ldc2_w -6185655381902145388
      // 348: lload 1
      // 349: invokedynamic ¢ (JJ)Lorg/rusherhack/client/C_A0C98F; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: aload 5
      // 350: ldc2_w -6191293760677158788
      // 353: lload 1
      // 354: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 5
      // 35b: dup
      // 35c: dup_x1
      // 35d: dup2
      // 35e: dup2
      // 35f: dup2
      // 360: dup2
      // 361: dup2
      // 362: dup2
      // 363: dup2
      // 364: dup2
      // 365: dup2
      // 366: dup2
      // 367: dup2
      // 368: dup2
      // 369: dup2
      // 36a: dup2
      // 36b: dup2
      // 36c: dup2
      // 36d: dup2
      // 36e: dup2
      // 36f: ldc2_w -6185385955118974409
      // 372: lload 1
      // 373: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: aload 5
      // 37a: dup_x2
      // 37b: ldc2_w -6183480613433257189
      // 37e: lload 1
      // 37f: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/C_B639B7; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ldc2_w -6184757039903473263
      // 387: lload 1
      // 388: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: new org/rusherhack/client/impl/C_9A59AA
      // 390: aload 5
      // 392: dup
      // 393: pop2
      // 394: dup
      // 395: invokespecial org/rusherhack/client/impl/C_9A59AA.<init> ()V
      // 398: putfield org/rusherhack/client/C_D4316F.ɖ Lorg/rusherhack/client/impl/C_9A59AA;
      // 39b: ldc2_w -6187490826798418542
      // 39e: lload 1
      // 39f: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: ldc2_w -6184643072771468834
      // 3a7: lload 1
      // 3a8: invokedynamic ª (JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: new org/rusherhack/client/impl/C_75C6FC
      // 3b0: aload 5
      // 3b2: dup
      // 3b3: pop2
      // 3b4: dup
      // 3b5: invokespecial org/rusherhack/client/impl/C_75C6FC.<init> ()V
      // 3b8: putfield org/rusherhack/client/C_D4316F.ǿ Lorg/rusherhack/client/impl/C_75C6FC;
      // 3bb: ldc2_w -6187490826798418542
      // 3be: lload 1
      // 3bf: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: new org/rusherhack/client/impl/C_95D639
      // 3c7: aload 5
      // 3c9: dup
      // 3ca: pop2
      // 3cb: dup
      // 3cc: invokespecial org/rusherhack/client/impl/C_95D639.<init> ()V
      // 3cf: putfield org/rusherhack/client/C_D4316F.Ï Lorg/rusherhack/client/impl/C_95D639;
      // 3d2: ldc2_w -6187490826798418542
      // 3d5: lload 1
      // 3d6: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: new org/rusherhack/client/impl/C_2EDE41
      // 3de: aload 5
      // 3e0: dup
      // 3e1: pop2
      // 3e2: dup
      // 3e3: invokespecial org/rusherhack/client/impl/C_2EDE41.<init> ()V
      // 3e6: putfield org/rusherhack/client/C_D4316F.ý Lorg/rusherhack/client/impl/C_2EDE41;
      // 3e9: ldc2_w -6187490826798418542
      // 3ec: lload 1
      // 3ed: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: new org/rusherhack/client/C_463632
      // 3f5: aload 5
      // 3f7: dup
      // 3f8: pop2
      // 3f9: dup
      // 3fa: invokespecial org/rusherhack/client/C_463632.<init> ()V
      // 3fd: putfield org/rusherhack/client/C_D4316F.Ȗ Lorg/rusherhack/client/C_463632;
      // 400: ldc2_w -6187490826798418542
      // 403: lload 1
      // 404: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: new org/rusherhack/client/impl/C_0954A2
      // 40c: aload 5
      // 40e: dup
      // 40f: pop2
      // 410: dup
      // 411: invokespecial org/rusherhack/client/impl/C_0954A2.<init> ()V
      // 414: putfield org/rusherhack/client/C_D4316F.Ϭ Lorg/rusherhack/client/impl/C_0954A2;
      // 417: ldc2_w -6187490826798418542
      // 41a: lload 1
      // 41b: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: new org/rusherhack/client/impl/C_89894F
      // 423: aload 5
      // 425: dup
      // 426: pop2
      // 427: dup
      // 428: invokespecial org/rusherhack/client/impl/C_89894F.<init> ()V
      // 42b: putfield org/rusherhack/client/C_D4316F.γ Lorg/rusherhack/client/impl/C_89894F;
      // 42e: ldc2_w -6187490826798418542
      // 431: lload 1
      // 432: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: new org/rusherhack/client/impl/C_C0940A
      // 43a: aload 5
      // 43c: dup
      // 43d: pop2
      // 43e: dup
      // 43f: aload 5
      // 441: ldc2_w -6183480613433257189
      // 444: lload 1
      // 445: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/C_B639B7; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: ldc2_w -6188135066156203706
      // 44d: lload 1
      // 44e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: invokespecial org/rusherhack/client/impl/C_C0940A.<init> (Ljava/lang/String;)V
      // 456: putfield org/rusherhack/client/C_D4316F.Ī Lorg/rusherhack/client/impl/C_C0940A;
      // 459: ldc2_w -6187490826798418542
      // 45c: lload 1
      // 45d: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: new org/rusherhack/client/impl/C_B4FC8B
      // 465: aload 5
      // 467: dup
      // 468: pop2
      // 469: dup
      // 46a: invokespecial org/rusherhack/client/impl/C_B4FC8B.<init> ()V
      // 46d: putfield org/rusherhack/client/C_D4316F.Р Lorg/rusherhack/client/impl/C_B4FC8B;
      // 470: ldc2_w -6187490826798418542
      // 473: lload 1
      // 474: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: new org/rusherhack/client/impl/C_7B66BF
      // 47c: aload 5
      // 47e: dup
      // 47f: pop2
      // 480: dup
      // 481: invokespecial org/rusherhack/client/impl/C_7B66BF.<init> ()V
      // 484: putfield org/rusherhack/client/C_D4316F.Ą Lorg/rusherhack/client/impl/C_7B66BF;
      // 487: ldc2_w -6187490826798418542
      // 48a: lload 1
      // 48b: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: new org/rusherhack/client/impl/C_6C712C
      // 493: aload 5
      // 495: dup
      // 496: pop2
      // 497: dup
      // 498: invokespecial org/rusherhack/client/impl/C_6C712C.<init> ()V
      // 49b: putfield org/rusherhack/client/C_D4316F.ո Lorg/rusherhack/client/impl/C_6C712C;
      // 49e: ldc2_w -6187490826798418542
      // 4a1: lload 1
      // 4a2: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a7: new org/rusherhack/client/impl/C_D0D219
      // 4aa: aload 5
      // 4ac: dup
      // 4ad: pop2
      // 4ae: dup
      // 4af: invokespecial org/rusherhack/client/impl/C_D0D219.<init> ()V
      // 4b2: putfield org/rusherhack/client/C_D4316F.ҟ Lorg/rusherhack/client/impl/C_D0D219;
      // 4b5: ldc2_w -6187490826798418542
      // 4b8: lload 1
      // 4b9: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: new org/rusherhack/client/impl/C_188B1C
      // 4c1: aload 5
      // 4c3: dup
      // 4c4: pop2
      // 4c5: dup
      // 4c6: invokespecial org/rusherhack/client/impl/C_188B1C.<init> ()V
      // 4c9: putfield org/rusherhack/client/C_D4316F.Ѻ Lorg/rusherhack/client/impl/C_188B1C;
      // 4cc: ldc2_w -6187490826798418542
      // 4cf: lload 1
      // 4d0: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: new org/rusherhack/client/impl/C_74E8E5
      // 4d8: aload 5
      // 4da: dup
      // 4db: pop2
      // 4dc: dup
      // 4dd: invokespecial org/rusherhack/client/impl/C_74E8E5.<init> ()V
      // 4e0: putfield org/rusherhack/client/C_D4316F.w Lorg/rusherhack/client/impl/C_74E8E5;
      // 4e3: ldc2_w -6187490826798418542
      // 4e6: lload 1
      // 4e7: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: new org/rusherhack/client/impl/C_A4B63F
      // 4ef: aload 5
      // 4f1: dup
      // 4f2: pop2
      // 4f3: dup
      // 4f4: invokespecial org/rusherhack/client/impl/C_A4B63F.<init> ()V
      // 4f7: putfield org/rusherhack/client/C_D4316F.ԛ Lorg/rusherhack/client/impl/C_A4B63F;
      // 4fa: ldc2_w -6187490826798418542
      // 4fd: lload 1
      // 4fe: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: new org/rusherhack/client/impl/C_338860
      // 506: aload 5
      // 508: dup
      // 509: pop2
      // 50a: dup
      // 50b: invokespecial org/rusherhack/client/impl/C_338860.<init> ()V
      // 50e: putfield org/rusherhack/client/C_D4316F.ք Lorg/rusherhack/client/impl/C_338860;
      // 511: ldc2_w -6187490826798418542
      // 514: lload 1
      // 515: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51a: new org/rusherhack/client/impl/C_00B3D6
      // 51d: aload 5
      // 51f: dup
      // 520: pop2
      // 521: dup
      // 522: invokespecial org/rusherhack/client/impl/C_00B3D6.<init> ()V
      // 525: putfield org/rusherhack/client/C_D4316F.ϼ Lorg/rusherhack/client/impl/C_00B3D6;
      // 528: ldc2_w -6187490826798418542
      // 52b: lload 1
      // 52c: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 531: new org/rusherhack/client/impl/C_5BB6CC
      // 534: aload 5
      // 536: dup
      // 537: pop2
      // 538: dup
      // 539: invokespecial org/rusherhack/client/impl/C_5BB6CC.<init> ()V
      // 53c: putfield org/rusherhack/client/C_D4316F.Ξ Lorg/rusherhack/client/impl/C_5BB6CC;
      // 53f: ldc2_w -6187490826798418542
      // 542: lload 1
      // 543: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: ldc2_w -6185385955118974409
      // 54b: lload 1
      // 54c: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: sipush 1561
      // 554: ldc2_w 3460550285251322593
      // 557: lload 1
      // 558: lxor
      // 559: invokedynamic o (IJ)I bsm=org/rusherhack/client/C_D4316F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55e: bipush 1
      // 55f: dup
      // 560: pop2
      // 561: ldc2_w -6183849476122386797
      // 564: lload 1
      // 565: invokedynamic t (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: ldc2_w -6189838513030477303
      // 56d: lload 1
      // 56e: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: aload 5
      // 575: dup
      // 576: ldc2_w -6185385955118974409
      // 579: lload 1
      // 57a: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57f: swap
      // 580: ldc2_w -6183480613433257189
      // 583: lload 1
      // 584: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/C_B639B7; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: ldc2_w -6190405941945788719
      // 58c: lload 1
      // 58d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: ldc2_w -6189838513030477303
      // 595: lload 1
      // 596: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: aload 5
      // 59d: ldc2_w -6185385955118974409
      // 5a0: lload 1
      // 5a1: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a6: ldc2_w -6186668795430956318
      // 5a9: lload 1
      // 5aa: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: ldc2_w -6186340175885728955
      // 5b2: lload 1
      // 5b3: invokedynamic ¢ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: ldc2_w -6188813158946083637
      // 5bb: lload 1
      // 5bc: invokedynamic ¢ (JJ)Lorg/rusherhack/client/impl/C_A3BEC9; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c1: ldc2_w -6183775574971824615
      // 5c4: lload 1
      // 5c5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: ldc2_w -6186340175885728955
      // 5cd: lload 1
      // 5ce: invokedynamic ¢ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d3: ldc2_w -6186810263535856993
      // 5d6: lload 1
      // 5d7: invokedynamic ¢ (JJ)Lorg/rusherhack/client/C_05A203; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: ldc2_w -6183775574971824615
      // 5df: lload 1
      // 5e0: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e5: ldc2_w -6186340175885728955
      // 5e8: lload 1
      // 5e9: invokedynamic ¢ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ee: ldc_w org/rusherhack/client/api/utils/PlayerUtils
      // 5f1: ldc2_w -6183775574971824615
      // 5f4: lload 1
      // 5f5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: ldc2_w -6186340175885728955
      // 5fd: lload 1
      // 5fe: invokedynamic ¢ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: ldc_w org/rusherhack/client/impl/render/C_C0A43F
      // 606: ldc2_w -6183775574971824615
      // 609: lload 1
      // 60a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: new org/rusherhack/client/impl/render/C_B3684F
      // 612: dup
      // 613: invokespecial org/rusherhack/client/impl/render/C_B3684F.<init> ()V
      // 616: ldc2_w -6186894175887660855
      // 619: lload 1
      // 61a: invokedynamic Æ (Lorg/rusherhack/client/impl/render/C_B3684F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61f: pop
      // 620: aload 3
      // 621: ifnonnull 679
      // 624: ldc2_w -6189534129663677145
      // 627: lload 1
      // 628: invokedynamic ¢ (JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: goto 63a
      // 630: ldc2_w -6186526288364219177
      // 633: lload 1
      // 634: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 639: athrow
      // 63a: ifeq 665
      // 63d: ldc2_w -6186340175885728955
      // 640: lload 1
      // 641: invokedynamic ¢ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 646: ldc2_w -6188385726458941695
      // 649: lload 1
      // 64a: invokedynamic ¢ (JJ)Lorg/rusherhack/client/impl/C_3EA4D3; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: ldc2_w -6183775574971824615
      // 652: lload 1
      // 653: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 658: goto 665
      // 65b: ldc2_w -6186526288364219177
      // 65e: lload 1
      // 65f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 664: athrow
      // 665: aload 5
      // 667: ldc2_w -6187106328627285507
      // 66a: lload 1
      // 66b: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5BB6CC; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 670: ldc2_w -6185755763619269158
      // 673: lload 1
      // 674: invokedynamic t (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 679: return
   }

   public C_D0D219 Ü() {
      long var1 = a ^ 140019632832210L;
      return c<"é">(this, -858409240994482912L, var1);
   }

   public C_00B3D6 ę() {
      long var1 = a ^ 76399428113442L;
      return c<"é">(this, 2227925531046936776L, var1);
   }

   public C_463632 ȴ() {
      long var1 = a ^ 11531804648394L;
      return c<"é">(this, -6253260109120294917L, var1);
   }

   public C_188B1C Ӗ() {
      long var1 = a ^ 45496449584223L;
      return c<"é">(this, 5091305817801089097L, var1);
   }

   static {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc2_w -1149428680793910364
      // 003: ldc2_w -8757801487616674830
      // 006: invokestatic java/lang/invoke/MethodHandles.lookup ()Ljava/lang/invoke/MethodHandles$Lookup;
      // 009: invokevirtual java/lang/invoke/MethodHandles$Lookup.lookupClass ()Ljava/lang/Class;
      // 00c: invokestatic org/rusherhack/client/impl/C_D10D50.a (JJLjava/lang/Object;)Lorg/rusherhack/client/impl/C_0DED99;
      // 00f: ldc2_w 205354628128000
      // 012: invokeinterface org/rusherhack/client/impl/C_0DED99.a (J)J 3
      // 017: putstatic org/rusherhack/client/C_D4316F.a J
      // 01a: getstatic org/rusherhack/client/C_D4316F.a J
      // 01d: ldc2_w 111769858871118
      // 020: lxor
      // 021: lstore 20
      // 023: sipush 169
      // 026: anewarray 4
      // 029: putstatic org/rusherhack/client/C_D4316F.h [Ljava/lang/Object;
      // 02c: sipush 169
      // 02f: anewarray 616
      // 032: putstatic org/rusherhack/client/C_D4316F.i [Ljava/lang/String;
      // 035: invokestatic org/rusherhack/client/C_D4316F.b ()V
      // 038: bipush 3
      // 039: anewarray 616
      // 03c: new java/util/HashMap
      // 03f: dup
      // 040: bipush 13
      // 042: invokespecial java/util/HashMap.<init> (I)V
      // 045: putstatic org/rusherhack/client/C_D4316F.d Ljava/util/Map;
      // 048: ldc2_w 410606382550692737
      // 04b: lload 20
      // 04d: invokedynamic ª (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc_w "DES/CBC/PKCS5Padding"
      // 055: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 058: dup
      // 059: astore 11
      // 05b: bipush 2
      // 05c: ldc_w "DES"
      // 05f: invokestatic javax/crypto/SecretKeyFactory.getInstance (Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;
      // 062: bipush 8
      // 064: newarray 8
      // 066: dup
      // 067: bipush 0
      // 068: lload 20
      // 06a: bipush 56
      // 06c: lushr
      // 06d: l2i
      // 06e: i2b
      // 06f: bastore
      // 070: bipush 1
      // 071: istore 12
      // 073: iload 12
      // 075: bipush 8
      // 077: if_icmpge 091
      // 07a: dup
      // 07b: iload 12
      // 07d: lload 20
      // 07f: iload 12
      // 081: bipush 8
      // 083: imul
      // 084: lshl
      // 085: bipush 56
      // 087: lushr
      // 088: l2i
      // 089: i2b
      // 08a: bastore
      // 08b: iinc 12 1
      // 08e: goto 073
      // 091: new javax/crypto/spec/DESKeySpec
      // 094: dup_x1
      // 095: swap
      // 096: invokespecial javax/crypto/spec/DESKeySpec.<init> ([B)V
      // 099: invokevirtual javax/crypto/SecretKeyFactory.generateSecret (Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;
      // 09c: new javax/crypto/spec/IvParameterSpec
      // 09f: dup
      // 0a0: bipush 8
      // 0a2: newarray 8
      // 0a4: invokespecial javax/crypto/spec/IvParameterSpec.<init> ([B)V
      // 0a7: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 0aa: bipush 23
      // 0ac: anewarray 616
      // 0af: astore 18
      // 0b1: bipush 0
      // 0b2: istore 16
      // 0b4: ldc_w "\u0015\u009ePBó\u009cÛ ^;ÀÝ¾\u0016\u009aøZ\u00138\rò\u001dàvE\u001b\u0084mµ\u008d¡£\u008eä½\u0013\u0088©ïÕ@\u0000zm\u009eJ¾é\u0099\u0005K\u0005&Ídó1Ô> «j\r\u0092½\u0089hóÑÞA\u0087ë\u0093\u0004Ô\u001bÿÛ×À\u0094vª\u0004Co\u0099\u008d\u0096õX¯\u0017>\u0003þ\n\u0012¬Df´\u0010ã\u0018;û¦ÓÏqä»ÓQ\u0014kU}ë9\b2Uý\u0099x'¿\u0010X¶°5'\u008bíÂiéæ\u00ad\u001e\u0081X\u0093 \u0097õ:\u0019²HÆå¹\u0083xø\f\u0080\u001b¬Ì\u009dÐJ\rEý÷â\u000b+ÂD\f(ê(ínþZ\u0096\u0005cf&Ù\u0080\u009eëUvY]\u0092b\"8\u0082lÎ\f\u0095u=·o\u0017\t\u0006\u000e\u0095¿\u0019Í\u001fÄ \b\u0005y\u0081\u000f\u009c\u0088\nzv\u001d\u0093ó<\u0014\u001dË:goÝZþ\u0016a`´\u0087øtó&\u0010vRÍâe9\"yÿ·mv-ÿZ±PI\u000e\u008eÕ7=\u0096Ê\u008eÛIèuö\u008bGe¹X\u0092 Î0wµÉÊÆ¹p2(ÕÎÃ+ýÆã\u0010ÑEÇ>â6(%\u001c½\b\u0018Âo«ð\u009a7\u0017&\u009cE?1ÒÀ¶ns\u009eW\u00167WÏ.vhÜcP,miN\u008cf9\u0081_û\u0099\u0016¶,w\u0099éX\u009eS\u001e\u00808§\u001dù\u0090\u009a¨ô\u008dÇI°:¹¶SÕxòº\f\u0087â´àx\u0088:ËÞÆd¯òÿÒÙõ\u0007&\u0005¬zØ\u0084\u0093\u009fÅE(\u0013\u0082xÚÿF¯f\u0018òÝW\u009c,;4¸h\bØ7@.=÷{Oø°1eÂ\u008d *þô#ßÅª\u0087\u0015Ï\u0099\u008e\u0005^¯\u0095~sioF\u0003ü'\u00013ó\u0001@\n+Ï\u0018\u0018KcË¡|`ÜºgÓs³¶$Z±»\u0018G¢×àV8\u0081O :u8ø\u0006¼\u000f;\\ï3ö\u0084´ÄV°vM\u000b\u007fáh<62Ð\u008aS\u0090ËæôÇ¬ùI¤Ü4^n\u0094 ©\fgg;\u0017Ý\u0014\u0096@4\u0093\u0006$N¢Gý\u0088ðãË¦Ëè\u0086\u0005\u0096xV~&ñÈÉ\u0097+øVö+n\u0017\u008aÛÔÎ\u000eÿE\u0007IÇIê\u008d\"ï\u0092h\u0016~uQL\u009cuþ1¡Ñï\u0004©8O\u0083Òã\u0019\u0016Ç\u00adà\"\u0014_Î¨\u0017o\u009b^6IVbÝÍ/\u0002Ø)Ár²UïóM\u0014\u0090^\u0092}Î\u001cÀ¥\u001e»v¾\u0011\u0013eÝ\n\u009c5ç@é¡\t\u00005A_\u0005\u008d\u001f\u0083ð3\u009e[\u000fµ?ëjÓ\u009fÎ\u0086Gp?\u0002\u0080\u000b\u0014ü\u0013ÆõX\u0086hê\u0093©\u000e]2uKØÙs5[\u001cýY\u007f\u000fnÍ\u008a\nTÇ\u0011¬(å¥ÁÁGC\u008a\u008e)§è5\bØ¯I\u0095c\u0017/\u0010Y\u008dF;Íÿ1\u001aªyBÃ\u0095Ô#Y['.8\u0014\u009c\u0014Ä¶»\u008604¯\u009f=R..Ç\u009fPýë\u0083Z%\u0010xêÐ5¹9\u0013eÒWrø_ß0k\u0086ôK\nk×;\u000f\u0001Ù3¹Ã s\u001a8paXW\u008ei/(\u0014d,Å\u0013iË¬´\u001e(\u000bÐ\u0094´\\µHâ*\u0086\u0099\u000bÈ.(;Vñ\u0001ò´\u008dë\u0004ô¯÷\u000f\u0097³\u008aÚ+1#c\u0098 \u009dA:\u0094k\u0094.\u000f¾]ÜÌ½Sÿ*Ä³çÀNaß\u00ad§¬&\u009c\u0005±\u009bÁ"
      // 0b7: dup
      // 0b8: astore 15
      // 0ba: invokevirtual java/lang/String.length ()I
      // 0bd: istore 17
      // 0bf: bipush 40
      // 0c1: istore 14
      // 0c3: bipush -1
      // 0c4: istore 13
      // 0c6: iinc 13 1
      // 0c9: aload 15
      // 0cb: iload 13
      // 0cd: dup
      // 0ce: iload 14
      // 0d0: iadd
      // 0d1: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0d4: bipush -1
      // 0d5: goto 152
      // 0d8: aload 18
      // 0da: swap
      // 0db: iload 16
      // 0dd: iinc 16 1
      // 0e0: swap
      // 0e1: aastore
      // 0e2: iload 13
      // 0e4: iload 14
      // 0e6: iadd
      // 0e7: dup
      // 0e8: istore 13
      // 0ea: iload 17
      // 0ec: if_icmpge 0fb
      // 0ef: aload 15
      // 0f1: iload 13
      // 0f3: invokevirtual java/lang/String.charAt (I)C
      // 0f6: istore 14
      // 0f8: goto 0c6
      // 0fb: ldc_w "[.à\r\u008d\u001a\u0081\u0080g\u0083r\u0013\u0095\b\u0085M\u000bh\u000bLA\u0010\u0099\u0084rØ\f\fõ\u0013»-hioôµ\u008fó¼Ä7¸°§wl\u008eõ\u0018eSQÛ\u0099\u009fÌ°y\u009cñ\u008dZ\u009fJüäA9lc\u0010\u0086¯È\u0086¿J¦4w\u001b{ýð§\u009dwÙÇ¢Y¿ù\n\u0084\u0013ãË@.´:\r§º{ý\u0099×É¾µ\u0006*ª9ÒæOAb:\u0017\u0000Ð¢rs!0µw\u0019IÁ\u0010"
      // 0fe: dup
      // 0ff: astore 15
      // 101: invokevirtual java/lang/String.length ()I
      // 104: istore 17
      // 106: bipush 32
      // 108: istore 14
      // 10a: bipush -1
      // 10b: istore 13
      // 10d: iinc 13 1
      // 110: aload 15
      // 112: iload 13
      // 114: dup
      // 115: iload 14
      // 117: iadd
      // 118: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 11b: bipush 0
      // 11c: goto 152
      // 11f: aload 18
      // 121: swap
      // 122: iload 16
      // 124: iinc 16 1
      // 127: swap
      // 128: aastore
      // 129: iload 13
      // 12b: iload 14
      // 12d: iadd
      // 12e: dup
      // 12f: istore 13
      // 131: iload 17
      // 133: if_icmpge 142
      // 136: aload 15
      // 138: iload 13
      // 13a: invokevirtual java/lang/String.charAt (I)C
      // 13d: istore 14
      // 13f: goto 10d
      // 142: aload 18
      // 144: putstatic org/rusherhack/client/C_D4316F.b [Ljava/lang/String;
      // 147: bipush 23
      // 149: anewarray 616
      // 14c: putstatic org/rusherhack/client/C_D4316F.c [Ljava/lang/String;
      // 14f: goto 17c
      // 152: swap
      // 153: ldc_w "ISO-8859-1"
      // 156: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 159: aload 11
      // 15b: swap
      // 15c: invokevirtual javax/crypto/Cipher.doFinal ([B)[B
      // 15f: astore 19
      // 161: aload 19
      // 163: invokestatic org/rusherhack/client/C_D4316F.a ([B)Ljava/lang/String;
      // 166: invokevirtual java/lang/String.intern ()Ljava/lang/String;
      // 169: swap
      // 16a: tableswitch -146 0 0 -75
      // 17c: new java/util/HashMap
      // 17f: dup
      // 180: bipush 13
      // 182: invokespecial java/util/HashMap.<init> (I)V
      // 185: putstatic org/rusherhack/client/C_D4316F.g Ljava/util/Map;
      // 188: ldc_w "DES/CBC/NoPadding"
      // 18b: invokestatic javax/crypto/Cipher.getInstance (Ljava/lang/String;)Ljavax/crypto/Cipher;
      // 18e: dup
      // 18f: astore 0
      // 190: bipush 2
      // 191: ldc_w "DES"
      // 194: invokestatic javax/crypto/SecretKeyFactory.getInstance (Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;
      // 197: bipush 8
      // 199: newarray 8
      // 19b: dup
      // 19c: bipush 0
      // 19d: lload 20
      // 19f: bipush 56
      // 1a1: lushr
      // 1a2: l2i
      // 1a3: i2b
      // 1a4: bastore
      // 1a5: bipush 1
      // 1a6: istore 1
      // 1a7: iload 1
      // 1a8: bipush 8
      // 1aa: if_icmpge 1c2
      // 1ad: dup
      // 1ae: iload 1
      // 1af: lload 20
      // 1b1: iload 1
      // 1b2: bipush 8
      // 1b4: imul
      // 1b5: lshl
      // 1b6: bipush 56
      // 1b8: lushr
      // 1b9: l2i
      // 1ba: i2b
      // 1bb: bastore
      // 1bc: iinc 1 1
      // 1bf: goto 1a7
      // 1c2: new javax/crypto/spec/DESKeySpec
      // 1c5: dup_x1
      // 1c6: swap
      // 1c7: invokespecial javax/crypto/spec/DESKeySpec.<init> ([B)V
      // 1ca: invokevirtual javax/crypto/SecretKeyFactory.generateSecret (Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;
      // 1cd: new javax/crypto/spec/IvParameterSpec
      // 1d0: dup
      // 1d1: bipush 8
      // 1d3: newarray 8
      // 1d5: invokespecial javax/crypto/spec/IvParameterSpec.<init> ([B)V
      // 1d8: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
      // 1db: bipush 2
      // 1dc: newarray 11
      // 1de: astore 6
      // 1e0: bipush 0
      // 1e1: istore 3
      // 1e2: ldc_w "}¨ÿ\u0086À\u009e[·¥K\u0087öõû,y"
      // 1e5: dup
      // 1e6: astore 4
      // 1e8: invokevirtual java/lang/String.length ()I
      // 1eb: istore 5
      // 1ed: bipush 0
      // 1ee: istore 2
      // 1ef: aload 4
      // 1f1: iload 2
      // 1f2: iinc 2 8
      // 1f5: iload 2
      // 1f6: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 1f9: ldc_w "ISO-8859-1"
      // 1fc: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 1ff: astore 7
      // 201: aload 6
      // 203: iload 3
      // 204: iinc 3 1
      // 207: aload 7
      // 209: bipush 0
      // 20a: baload
      // 20b: i2l
      // 20c: ldc2_w 255
      // 20f: land
      // 210: bipush 56
      // 212: lshl
      // 213: aload 7
      // 215: bipush 1
      // 216: baload
      // 217: i2l
      // 218: ldc2_w 255
      // 21b: land
      // 21c: bipush 48
      // 21e: lshl
      // 21f: lor
      // 220: aload 7
      // 222: bipush 2
      // 223: baload
      // 224: i2l
      // 225: ldc2_w 255
      // 228: land
      // 229: bipush 40
      // 22b: lshl
      // 22c: lor
      // 22d: aload 7
      // 22f: bipush 3
      // 230: baload
      // 231: i2l
      // 232: ldc2_w 255
      // 235: land
      // 236: bipush 32
      // 238: lshl
      // 239: lor
      // 23a: aload 7
      // 23c: bipush 4
      // 23d: baload
      // 23e: i2l
      // 23f: ldc2_w 255
      // 242: land
      // 243: bipush 24
      // 245: lshl
      // 246: lor
      // 247: aload 7
      // 249: bipush 5
      // 24a: baload
      // 24b: i2l
      // 24c: ldc2_w 255
      // 24f: land
      // 250: bipush 16
      // 252: lshl
      // 253: lor
      // 254: aload 7
      // 256: bipush 6
      // 258: baload
      // 259: i2l
      // 25a: ldc2_w 255
      // 25d: land
      // 25e: bipush 8
      // 260: lshl
      // 261: lor
      // 262: aload 7
      // 264: bipush 7
      // 266: baload
      // 267: i2l
      // 268: ldc2_w 255
      // 26b: land
      // 26c: lor
      // 26d: bipush -1
      // 26e: goto 287
      // 271: lastore
      // 272: iload 2
      // 273: iload 5
      // 275: if_icmplt 1ef
      // 278: aload 6
      // 27a: putstatic org/rusherhack/client/C_D4316F.e [J
      // 27d: bipush 2
      // 27e: anewarray 715
      // 281: putstatic org/rusherhack/client/C_D4316F.f [Ljava/lang/Integer;
      // 284: goto 351
      // 287: dup_x2
      // 288: pop
      // 289: lstore 8
      // 28b: bipush 8
      // 28d: newarray 8
      // 28f: dup
      // 290: bipush 0
      // 291: lload 8
      // 293: bipush 56
      // 295: lushr
      // 296: l2i
      // 297: i2b
      // 298: bastore
      // 299: dup
      // 29a: bipush 1
      // 29b: lload 8
      // 29d: bipush 48
      // 29f: lushr
      // 2a0: l2i
      // 2a1: i2b
      // 2a2: bastore
      // 2a3: dup
      // 2a4: bipush 2
      // 2a5: lload 8
      // 2a7: bipush 40
      // 2a9: lushr
      // 2aa: l2i
      // 2ab: i2b
      // 2ac: bastore
      // 2ad: dup
      // 2ae: bipush 3
      // 2af: lload 8
      // 2b1: bipush 32
      // 2b3: lushr
      // 2b4: l2i
      // 2b5: i2b
      // 2b6: bastore
      // 2b7: dup
      // 2b8: bipush 4
      // 2b9: lload 8
      // 2bb: bipush 24
      // 2bd: lushr
      // 2be: l2i
      // 2bf: i2b
      // 2c0: bastore
      // 2c1: dup
      // 2c2: bipush 5
      // 2c3: lload 8
      // 2c5: bipush 16
      // 2c7: lushr
      // 2c8: l2i
      // 2c9: i2b
      // 2ca: bastore
      // 2cb: dup
      // 2cc: bipush 6
      // 2ce: lload 8
      // 2d0: bipush 8
      // 2d2: lushr
      // 2d3: l2i
      // 2d4: i2b
      // 2d5: bastore
      // 2d6: dup
      // 2d7: bipush 7
      // 2d9: lload 8
      // 2db: l2i
      // 2dc: i2b
      // 2dd: bastore
      // 2de: aload 0
      // 2df: swap
      // 2e0: invokevirtual javax/crypto/Cipher.doFinal ([B)[B
      // 2e3: astore 10
      // 2e5: aload 10
      // 2e7: bipush 0
      // 2e8: baload
      // 2e9: i2l
      // 2ea: ldc2_w 255
      // 2ed: land
      // 2ee: bipush 56
      // 2f0: lshl
      // 2f1: aload 10
      // 2f3: bipush 1
      // 2f4: baload
      // 2f5: i2l
      // 2f6: ldc2_w 255
      // 2f9: land
      // 2fa: bipush 48
      // 2fc: lshl
      // 2fd: lor
      // 2fe: aload 10
      // 300: bipush 2
      // 301: baload
      // 302: i2l
      // 303: ldc2_w 255
      // 306: land
      // 307: bipush 40
      // 309: lshl
      // 30a: lor
      // 30b: aload 10
      // 30d: bipush 3
      // 30e: baload
      // 30f: i2l
      // 310: ldc2_w 255
      // 313: land
      // 314: bipush 32
      // 316: lshl
      // 317: lor
      // 318: aload 10
      // 31a: bipush 4
      // 31b: baload
      // 31c: i2l
      // 31d: ldc2_w 255
      // 320: land
      // 321: bipush 24
      // 323: lshl
      // 324: lor
      // 325: aload 10
      // 327: bipush 5
      // 328: baload
      // 329: i2l
      // 32a: ldc2_w 255
      // 32d: land
      // 32e: bipush 16
      // 330: lshl
      // 331: lor
      // 332: aload 10
      // 334: bipush 6
      // 336: baload
      // 337: i2l
      // 338: ldc2_w 255
      // 33b: land
      // 33c: bipush 8
      // 33e: lshl
      // 33f: lor
      // 340: aload 10
      // 342: bipush 7
      // 344: baload
      // 345: i2l
      // 346: ldc2_w 255
      // 349: land
      // 34a: lor
      // 34b: dup2_x1
      // 34c: pop2
      // 34d: pop
      // 34e: goto 271
      // 351: aconst_null
      // 352: ldc2_w 398842284730128955
      // 355: lload 20
      // 357: invokedynamic Æ (Lorg/rusherhack/client/C_D4316F;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: ldc2_w 410040619015441337
      // 35f: lload 20
      // 361: invokedynamic ª (JJ)J bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: putstatic org/rusherhack/client/C_D4316F.ӣ J
      // 369: new java/io/File
      // 36c: dup
      // 36d: sipush 16222
      // 370: ldc2_w 6469618751754567333
      // 373: lload 20
      // 375: lxor
      // 376: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: ldc2_w 396506982036474317
      // 37e: lload 20
      // 380: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: sipush 18996
      // 388: ldc2_w 5844638043424361429
      // 38b: lload 20
      // 38d: lxor
      // 38e: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: ldc2_w 410132460462198041
      // 396: lload 20
      // 398: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 3a0: putstatic org/rusherhack/client/C_D4316F.ˠ Ljava/io/File;
      // 3a3: sipush 1981
      // 3a6: ldc2_w 2432340599865656917
      // 3a9: lload 20
      // 3ab: lxor
      // 3ac: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: ldc2_w 400754982498461603
      // 3b4: lload 20
      // 3b6: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: ifne 413
      // 3be: sipush 25844
      // 3c1: ldc2_w 4065940429589259538
      // 3c4: lload 20
      // 3c6: lxor
      // 3c7: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: ldc2_w 398967263389328315
      // 3cf: lload 20
      // 3d1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: ldc2_w 410343751978738364
      // 3d9: lload 20
      // 3db: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: sipush 25142
      // 3e3: ldc2_w 948027341559473110
      // 3e6: lload 20
      // 3e8: lxor
      // 3e9: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: ldc2_w 396506982036474317
      // 3f1: lload 20
      // 3f3: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: ldc2_w 410945450422882434
      // 3fb: lload 20
      // 3fd: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: ifeq 425
      // 405: goto 413
      // 408: ldc2_w 399815480373738366
      // 40b: lload 20
      // 40d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: athrow
      // 413: bipush 1
      // 414: dup
      // 415: dup
      // 416: pop2
      // 417: goto 429
      // 41a: ldc2_w 399815480373738366
      // 41d: lload 20
      // 41f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: athrow
      // 425: bipush 0
      // 426: bipush 1
      // 427: dup
      // 428: pop2
      // 429: putstatic org/rusherhack/client/C_D4316F.ծ Z
      // 42c: new org/rusherhack/core/event/EventBus
      // 42f: dup
      // 430: invokespecial org/rusherhack/core/event/EventBus.<init> ()V
      // 433: putstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 436: new java/io/File
      // 439: dup
      // 43a: ldc2_w 411255438984185312
      // 43d: lload 20
      // 43f: invokedynamic ¢ (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: sipush 16333
      // 447: ldc2_w 1770428495985081888
      // 44a: lload 20
      // 44c: lxor
      // 44d: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: ldc2_w 398967263389328315
      // 455: lload 20
      // 457: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 45f: ldc2_w 400354743494114376
      // 462: lload 20
      // 464: invokedynamic t (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: putstatic org/rusherhack/client/C_D4316F.Č Ljava/nio/file/Path;
      // 46c: new org/rusherhack/client/C_EF7C2F
      // 46f: dup
      // 470: sipush 19082
      // 473: ldc2_w 46066914258619238
      // 476: lload 20
      // 478: lxor
      // 479: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47e: ldc2_w 396506982036474317
      // 481: lload 20
      // 483: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: aconst_null
      // 489: ldc2_w 398105212462550286
      // 48c: lload 20
      // 48e: invokedynamic ¢ (JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 493: invokespecial org/rusherhack/client/C_EF7C2F.<init> (Ljava/lang/String;Lorg/rusherhack/core/logging/ILogger;Ljava/nio/file/Path;)V
      // 496: putstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 499: new org/rusherhack/client/C_A0C98F
      // 49c: dup
      // 49d: invokespecial org/rusherhack/client/C_A0C98F.<init> ()V
      // 4a0: putstatic org/rusherhack/client/C_D4316F.č Lorg/rusherhack/client/C_A0C98F;
      // 4a3: new oshi/SystemInfo
      // 4a6: dup
      // 4a7: invokespecial oshi/SystemInfo.<init> ()V
      // 4aa: putstatic org/rusherhack/client/C_D4316F.ą Loshi/SystemInfo;
      // 4ad: ldc_w org/rusherhack/client/api/RusherHackAPI
      // 4b0: ldc_w "İ"
      // 4b3: ldc2_w 411227298197314691
      // 4b6: lload 20
      // 4b8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/reflect/Field; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: astore 22
      // 4bf: bipush 3
      // 4c0: bipush 2
      // 4c1: ishr
      // 4c2: aload 22
      // 4c4: dup_x1
      // 4c5: aconst_null
      // 4c6: aload 22
      // 4c8: bipush 2
      // 4c9: bipush 3
      // 4ca: ixor
      // 4cb: dup
      // 4cc: dup
      // 4cd: pop2
      // 4ce: ldc2_w 410200583958242904
      // 4d1: lload 20
      // 4d3: invokedynamic t (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: ldc2_w 396675370900973373
      // 4db: lload 20
      // 4dd: invokedynamic ¢ (JJ)Lorg/rusherhack/client/C_A0C98F; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: ldc2_w 396607758751933045
      // 4e5: lload 20
      // 4e7: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: bipush 1
      // 4ed: dup
      // 4ee: pop2
      // 4ef: ldc2_w 410200583958242904
      // 4f2: lload 20
      // 4f4: invokedynamic t (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: goto 540
      // 4fc: astore 22
      // 4fe: ldc2_w 411152086376913091
      // 501: lload 20
      // 503: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: sipush 5840
      // 50b: ldc2_w 6889863223005239095
      // 50e: lload 20
      // 510: lxor
      // 511: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: ldc2_w 398967263389328315
      // 519: lload 20
      // 51b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: bipush 5
      // 521: bipush 2
      // 522: ishr
      // 523: dup
      // 524: dup
      // 525: pop2
      // 526: anewarray 4
      // 529: bipush 1
      // 52a: dup
      // 52b: pop2
      // 52c: dup
      // 52d: bipush 3
      // 52e: bipush 3
      // 52f: ixor
      // 530: bipush 1
      // 531: dup
      // 532: pop2
      // 533: aload 22
      // 535: aastore
      // 536: ldc2_w 399694982899145384
      // 539: lload 20
      // 53b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: sipush 17124
      // 543: ldc2_w 5542756332591022878
      // 546: lload 20
      // 548: lxor
      // 549: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: ldc2_w 396506982036474317
      // 551: lload 20
      // 553: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: invokestatic org/rusherhack/client/impl/C_82420B.a (Ljava/lang/String;)Ljava/lang/String;
      // 55b: ldc2_w 413762030163123211
      // 55e: lload 20
      // 560: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 565: dup
      // 566: astore 23
      // 568: ifnull 587
      // 56b: bipush 3
      // 56c: bipush 5
      // 56d: iand
      // 56e: dup
      // 56f: dup
      // 570: pop2
      // 571: istore 22
      // 573: new org/rusherhack/client/impl/C_48EEDA
      // 576: dup
      // 577: invokespecial org/rusherhack/client/impl/C_48EEDA.<init> ()V
      // 57a: ldc2_w 411809890233647272
      // 57d: lload 20
      // 57f: invokedynamic Æ (Lorg/rusherhack/client/impl/C_3EA4D3;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: goto 59a
      // 587: bipush 0
      // 588: bipush 1
      // 589: dup
      // 58a: pop2
      // 58b: istore 22
      // 58d: goto 59a
      // 590: astore 23
      // 592: bipush 3
      // 593: bipush 3
      // 594: ixor
      // 595: bipush 1
      // 596: dup
      // 597: pop2
      // 598: istore 22
      // 59a: iload 22
      // 59c: putstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 59f: sipush 3964
      // 5a2: ldc2_w 8438102528857460352
      // 5a5: lload 20
      // 5a7: lxor
      // 5a8: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ad: ldc2_w 398967263389328315
      // 5b0: lload 20
      // 5b2: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: invokestatic org/rusherhack/client/impl/C_82420B.a (Ljava/lang/String;)Ljava/lang/String;
      // 5ba: ldc2_w 413762030163123211
      // 5bd: lload 20
      // 5bf: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: dup
      // 5c5: pop
      // 5c6: ifnull 5d4
      // 5c9: bipush 3
      // 5ca: bipush 1
      // 5cb: ishr
      // 5cc: dup
      // 5cd: dup
      // 5ce: pop2
      // 5cf: istore 23
      // 5d1: goto 5e6
      // 5d4: bipush 0
      // 5d5: bipush 1
      // 5d6: dup
      // 5d7: pop2
      // 5d8: istore 23
      // 5da: goto 5e6
      // 5dd: pop
      // 5de: bipush 5
      // 5df: bipush 3
      // 5e0: ishr
      // 5e1: bipush 1
      // 5e2: dup
      // 5e3: pop2
      // 5e4: istore 23
      // 5e6: iload 23
      // 5e8: putstatic org/rusherhack/client/C_D4316F.Ք Z
      // 5eb: new java/io/File
      // 5ee: dup
      // 5ef: sipush 19822
      // 5f2: ldc2_w 2854819045098196112
      // 5f5: lload 20
      // 5f7: lxor
      // 5f8: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fd: sipush 13288
      // 600: ldc2_w 5257193356400554502
      // 603: lload 20
      // 605: lxor
      // 606: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60b: ldc2_w 396506982036474317
      // 60e: lload 20
      // 610: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 615: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 618: putstatic org/rusherhack/client/C_D4316F.Ù Ljava/io/File;
      // 61b: return
   }

   public void a() {
      long var1 = a ^ 55946968591176L;
      c<"t">(
         c<"¢">(7028577736194607338L, var1), new EventQuit(c<"¢">(7027021670350176723L, var1)), c<"¢">(7030088291290418137L, var1), 7039552676571796054L, var1
      );
      c<"ª">(7039716457302201242L, var1);
      c<"t">(c<"¢">(7028577736194607338L, var1), new EventRusherHack$Unload(), c<"¢">(7028168625234672962L, var1), 7039552676571796054L, var1);

      try {
         c<"t">(c<"é">(this, 7040943703108256166L, var1), 7041967415075130797L, var1);
         c<"t">(c<"¢">(7028577736194607338L, var1), new EventRusherHack$Unload(), c<"¢">(7030088291290418137L, var1), 7039552676571796054L, var1);
         c<"t">(c<"¢">(7028577736194607338L, var1), 7042125523517832219L, var1);
         c<"t">(c<"¢">(7039939726004223173L, var1), c<"ª">(a<"g">(15720, 7277903720917407873L ^ var1), 7029905549371688893L, var1), 7029430214657579432L, var1);
         if (!c<"ª">(7027950470780631489L, var1)) {
            c<"ª">(new int[3], 7027834260448879622L, var1);
         }
      } catch (class_151 var4) {
         throw c<"ª">(var4, 7028493162665254776L, var1);
      }
   }

   public C_95D639 Ɣ() {
      long var1 = a ^ 62479092992872L;
      return c<"é">(this, -4490534141395931887L, var1);
   }

   public C_338860 ȟ() {
      long var1 = a ^ 30316749838446L;
      return c<"é">(this, -3272884778898541428L, var1);
   }

   public C_B4FC8B Է() {
      long var1 = a ^ 101555493748665L;
      return c<"é">(this, 3838932759540632674L, var1);
   }

   public C_75C6FC ʬ() {
      long var1 = a ^ 105814145228511L;
      return c<"é">(this, -3161203541352958927L, var1);
   }

   public void Ć() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_D4316F.a J
      // 003: ldc2_w 56152276911486
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -3493418842333326605
      // 00e: lload 1
      // 00f: invokedynamic ¢ (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w -3493074667522931387
      // 017: lload 1
      // 018: invokedynamic ¢ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: sipush 9011
      // 020: ldc2_w 695514024345544956
      // 023: lload 1
      // 024: lxor
      // 025: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: swap
      // 02b: sipush 10321
      // 02e: ldc2_w 2973050965917377419
      // 031: lload 1
      // 032: lxor
      // 033: invokedynamic g (IJ)Ljava/lang/String; bsm=org/rusherhack/client/C_D4316F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 03d: ldc2_w -3478031828552206434
      // 040: lload 1
      // 041: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w -3477755529480247588
      // 049: lload 1
      // 04a: invokedynamic ¢ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: new org/rusherhack/client/api/events/internal/EventRusherHack$PostInit
      // 052: dup
      // 053: invokespecial org/rusherhack/client/api/events/internal/EventRusherHack$PostInit.<init> ()V
      // 056: ldc2_w -3479255773575077144
      // 059: lload 1
      // 05a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w -3493639776185303636
      // 062: lload 1
      // 063: invokedynamic ª (JJ)[I bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w -3491060599220181697
      // 06b: lload 1
      // 06c: invokedynamic ¢ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w -3494162180827908138
      // 074: lload 1
      // 075: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w -3477162106660180741
      // 07d: lload 1
      // 07e: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: astore 4
      // 085: astore 3
      // 086: aload 5
      // 088: ldc2_w -3478802606402899954
      // 08b: lload 1
      // 08c: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C0940A; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc_w org/rusherhack/client/impl/Module_653C6C
      // 094: ldc2_w -3478632124732999619
      // 097: lload 1
      // 098: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/feature/IFeature; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 0a0: astore 0
      // 0a1: aload 5
      // 0a3: ldc2_w -3480269445201598229
      // 0a6: lload 1
      // 0a7: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_2EDE41; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w -3481076814980806228
      // 0af: lload 1
      // 0b0: invokedynamic t (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/objects/Object2ObjectMap; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 0
      // 0b6: ldc2_w -3491294652428138018
      // 0b9: lload 1
      // 0ba: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: dup
      // 0c0: astore 6
      // 0c2: aload 3
      // 0c3: ifnonnull 0e8
      // 0c6: instanceof org/rusherhack/client/api/bind/key/GLFWKey
      // 0c9: ifeq 189
      // 0cc: goto 0d9
      // 0cf: ldc2_w -3477842444323114674
      // 0d2: lload 1
      // 0d3: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 6
      // 0db: goto 0e8
      // 0de: ldc2_w -3477842444323114674
      // 0e1: lload 1
      // 0e2: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: checkcast org/rusherhack/client/api/bind/key/GLFWKey
      // 0eb: dup
      // 0ec: astore 0
      // 0ed: instanceof org/rusherhack/client/api/bind/key/KeyboardKey
      // 0f0: aload 3
      // 0f1: ifnonnull 11b
      // 0f4: ifeq 189
      // 0f7: goto 104
      // 0fa: ldc2_w -3477842444323114674
      // 0fd: lload 1
      // 0fe: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 0
      // 105: ldc2_w -3492766575614424195
      // 108: lload 1
      // 109: invokedynamic t (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: goto 11b
      // 111: ldc2_w -3477842444323114674
      // 114: lload 1
      // 115: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 3
      // 11c: ifnonnull 172
      // 11f: sipush 1388
      // 122: ldc2_w 6742077468339094540
      // 125: lload 1
      // 126: lxor
      // 127: invokedynamic o (IJ)I bsm=org/rusherhack/client/C_D4316F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: bipush 1
      // 12d: dup
      // 12e: pop2
      // 12f: if_icmpne 189
      // 132: goto 13f
      // 135: ldc2_w -3477842444323114674
      // 138: lload 1
      // 139: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: aload 4
      // 141: aload 3
      // 142: ifnonnull 177
      // 145: goto 152
      // 148: ldc2_w -3477842444323114674
      // 14b: lload 1
      // 14c: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: ldc2_w -3494110002981145326
      // 156: lload 1
      // 157: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ldc2_w -3478567774516503427
      // 15f: lload 1
      // 160: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: goto 172
      // 168: ldc2_w -3477842444323114674
      // 16b: lload 1
      // 16c: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: ifeq 189
      // 175: aload 4
      // 177: ldc2_w -3476827733634787610
      // 17a: lload 1
      // 17b: invokedynamic ¢ (JJ)Lnet/minecraft/class_3675$class_306; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w -3477541971846452909
      // 183: lload 1
      // 184: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: ldc2_w -3491060599220181697
      // 18c: lload 1
      // 18d: invokedynamic ¢ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w -3494162180827908138
      // 195: lload 1
      // 196: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w -3494555613579913259
      // 19e: lload 1
      // 19f: invokedynamic ¢ (JJ)Lnet/minecraft/class_1157; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w -3490906364272082619
      // 1a7: lload 1
      // 1a8: invokedynamic e (Ljava/lang/Object;Lnet/minecraft/class_1157;JJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: aload 3
      // 1ae: ifnull 1e2
      // 1b1: ldc2_w -3477260204245018633
      // 1b4: lload 1
      // 1b5: invokedynamic ª (JJ)Z bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ifeq 1d8
      // 1bd: goto 1ca
      // 1c0: ldc2_w -3477842444323114674
      // 1c3: lload 1
      // 1c4: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: bipush 0
      // 1cb: goto 1d9
      // 1ce: ldc2_w -3477842444323114674
      // 1d1: lload 1
      // 1d2: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: bipush 1
      // 1d9: ldc2_w -3480402773249683523
      // 1dc: lload 1
      // 1dd: invokedynamic ª (ZJJ)V bsm=org/rusherhack/client/C_D4316F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: return
   }

   public static void ȹ(String[] var0) {
      ѷ = var0;
   }

   public static String[] χ() {
      return ѷ;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17534;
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
            throw new RuntimeException("org/rusherhack/client/C_D4316F", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_D4316F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3781;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/C_D4316F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_D4316F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 43;
               case 1 -> 40;
               case 2 -> 37;
               case 3 -> 6;
               case 4 -> 47;
               case 5 -> 42;
               case 6 -> 26;
               case 7 -> 9;
               case 8 -> 12;
               case 9 -> 22;
               case 10 -> 20;
               case 11 -> 8;
               case 12 -> 57;
               case 13 -> 61;
               case 14 -> 38;
               case 15 -> 44;
               case 16 -> 63;
               case 17 -> 36;
               case 18 -> 48;
               case 19 -> 14;
               case 20 -> 23;
               case 21 -> 1;
               case 22 -> 45;
               case 23 -> 2;
               case 24 -> 25;
               case 25 -> 59;
               case 26 -> 35;
               case 27 -> 10;
               case 28 -> 56;
               case 29 -> 27;
               case 30 -> 16;
               case 31 -> 34;
               case 32 -> 32;
               case 33 -> 24;
               case 34 -> 53;
               case 35 -> 7;
               case 36 -> 50;
               case 37 -> 54;
               case 38 -> 3;
               case 39 -> 13;
               case 40 -> 19;
               case 41 -> 58;
               case 42 -> 4;
               case 43 -> 33;
               case 44 -> 60;
               case 45 -> 62;
               case 46 -> 0;
               case 47 -> 39;
               case 48 -> 46;
               case 49 -> 41;
               case 50 -> 49;
               case 51 -> 55;
               case 52 -> 29;
               case 53 -> 15;
               case 54 -> 11;
               case 55 -> 5;
               case 56 -> 28;
               case 57 -> 52;
               case 58 -> 21;
               case 59 -> 17;
               case 60 -> 31;
               case 61 -> 51;
               case 62 -> 30;
               default -> 18;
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
      h[0] = "\u0010^ZN#\u0011\fDX\u00129\u0005\u001cG\u0013\u0003=\r\u001aBINЎ";
      h[1] = void.class;
      i[1] = "java/lang/Void";
      h[2] = "\u000eS\tv`|\u0012I\u000b*zh\u0002J@;~`\u0004O\u001avϖ";
      h[3] = "\u007fy";
      h[4] = "\u0000\u000e&w\u000e\u0015\u000b\u000178e\u0001\t\n bI\u0016\u0004";
      h[5] = "L0B)x\nP*@ub\u001e@)\u000bdf\u0016F,Q)c\u0012S.\u000bț";
      h[6] = "Uv>/$\u0002Il<s>\u0016Yowb:\u001e_j-/?\u001aJhwǰ";
      h[7] = "\u007f1l|z\u0010c+n `\u0004s(%1d\fu-\u007f|ı";
      h[8] = "l\u0006I\u001b\\#p\u001cKGF7`\u001f\u0000VB?f\u001aZ\u001bG;s\u0018\u0000š";
      h[9] = "@A^Q\u001ew\\[\\\r\u0004cLX\u0017\u001c\u0000kJ]MQ\u0005o__\u0017˔";
      h[10] = "!2x8dB=(zd~V-+1uyE+nz`sY:nZ`sY:\u0002je";
      h[11] = "+\u0017F`\u0000\u00157\rD<\u001a\u0001'\u000e\u000f-\u001d\u0012!KD8\u0017\u000e0KU7\u0002\u0005j W+\u001c\u0014";
      h[12] = "Bi\"<[@^s `ATNpkqFGH5 dL[Y56fHRH5\u0016fHRH";
      h[13] = "\f%YKfU\u0010?[\u0017|A\u0000<\u0010\u0006xI\u00069JK}M\u0013;\u0010\u009e";
      h[14] = "YW\u001d@uDEM\u001f\u001coPUNT\rhCS\u000b\t\u000bsE_K\u001d@TTBQ\u0013\u0000`";
      h[15] = boolean.class;
      i[15] = "java/lang/Boolean";
      h[16] = "R\u0016:\u0005_\u0012N\f8YE\u0006^\u000fsHB\u0015XJ1DJ\u0000T\n:\u0005a\bZ\u00038Y";
      h[17] = "C\u001fB\u0011\u001euH\u0010S^cm[\u0017Z\u0017";
      h[18] = "pR";
      h[19] = "X\u0007M0\u001a]D\u001dOl\u0000IT\u001e\u0004}\u0004AR\u001b^0\tX^[Oh\rFC\u0006\u0004}\u0004AR\u001b^0-^R\u001b^O\u001dACQx{\t[X\u001b";
      h[20] = "m[NOa\u0006qAL\u0013{\u0012aB\u0007\u0002\u007f\u001agG]Oz\u001erE\u0007ȁ";
      h[21] = "_T-8\u000e\u0016CN/d\u0014\u0002SMdu\u0010\nUH>8\u0015\u000e@JdĖ";
      h[22] = "'\u0010\u001clZ\u001f$\u001eDk\u001d\u001d(_:l\u0000\u0019";
      h[23] = "EhQSirNg@\u001c\u0014g\\}B_";
      h[24] = long.class;
      i[24] = "java/lang/Long";
      h[25] = "L:Vj5QG5G%iX@7Eho\u0013`2Eg\u007f";
      h[26] = "]T\u0013W\"IAN\u0011\u000b8]QMZ\u001a<UWH\u0000W1L[\b\u0001\r9PA\b\u001b\u001b:YQR\u0007W\u0000PS_\u0011\u000b\u0019RBS\u0000";
      h[27] = "Do\u0018~\u001dTA (v_X";
      h[28] = "\u000fz$\u00019o\u0004u5NXa\u000f~1\u0014";
      h[29] = "0FJD;j,\\H\u0018!~<_\u0003\t%v:ZYD\u000e";
      h[30] = "'k8BT\f,d)\r9\f,y=";
      h[31] = ")bto.S\\B\u007f`?\u001c!Zlg6UI";
      h[32] = "\u001emEl(<\u0015bT#E8\u0015~`hw%\u0011bPh";
      h[33] = "Y0\u0002;\u0006TE*\u0000g\u001c@U)Kv\u001bSSl\tz\u0013F_,\u0002;=mY%";
      h[34] = "&kODC\nSKDKRE2EO@V\u001fF";
      h[35] = "EJ]M\u001aUYP_\u0011\u0000AIS\u0014\u0000\u0004IOVNM\u0001MZT\u0014Φ";
      h[36] = "Xc\u001dy\u001f\u0012Dy\u001f%\u0005\u0006TzT4\u0001\u000eR\u007f\u000ey\u0004\nG}TƤ";
      h[37] = "G\\\u007f%S\u0005G\\hy_\n]\u0017hg_\u001fZf8;\n";
      h[38] = "\u0011qIyZ\u0019\u0011q^%V\u0016\u000b:^;V\u0003\fK\u000ea\u0000E[wQ6D\u0003 '\ra";
      h[39] = "RW\u0011WX\u0002RW\u0006\u000bT\rH\u001c\u0006\u0015T\u0018OmTH\u0000\\";
      h[40] = "RN,\u0000^\u0017NT.\\D\u0003^WeMC\u0010X\u0012)GB\u0006\u0013~\"@H/\\R*II\u0010\u007f]8K";
      h[41] = "\u001e\u000eS5\u001a\u0004\u001a\u0013S$\u0007\u0004Y\u001c\u001c3\u0000\u0018\u0003\u0013\u0011n\u001b\u000f\u001d\u001f\u001e4\u0007C8\u0018\u0017%\u0017\u0019E5\u001f*\u0011\u000e\u00037\u001c0";
      h[42] = "b5Z\u0012|\u0010b5MNp\u001fx~MPp\n\u007f\u000f\u001d\r$";
      h[43] = "+z-y\u001aQ7`/%\u0000E'cd4\u0004M!f>y\tT-&(>\u0006@jc/.Fc\bN\u001d\u001c\r]";
      h[44] = "zso\u00130nzsxO<a`8xQ<tgI*\fd7,";
      h[45] = "8o\u0007\\\"%8o\u0010\u0000.*\"$\u0010\u001e.?%U@C\u007f";
      h[46] = "/$;wH\u0018/$,+D\u00175o,5D\u00022\u001e|o\u0012D";
      h[47] = "e\u001c\u0007\u001ao\u007fy\u0006\u0005Fuki\u0005NWqco\u0000\u0014\u001aф";
      h[48] = "vtcN\u0011$jna\u0012\u000b0zm*\u0003\u000f8|hpN\n<ij*ˡ";
      h[49] = "WUA\u001d0CKOCA*W[L\bP-D]\t@V#BMUC\u001d\u000bp]FRF0S";
      h[50] = "'_>r\u0003q;E<.\u0019e+Fw?\u001dm-C-r\u0010t!\u0003\u001e0\u001ef)A*";
      h[51] = int.class;
      i[51] = "java/lang/Integer";
      h[52] = "V\u001d\u0007ylWJ\u0007\u0005%vCZ\u0004N4rK\\\u0001\u0014ywOI\u0003Nǫ";
      h[53] = "V\t\u001bT\u0002iJ\u0013\u0019\b\u0018}Z\u0010R\u0019\u001cu\\\u0015\bT\u0019qI\u0017RӚ";
      h[54] = "&je\u0010\u007f+:pgLe?*s,]a7,vv\u0010d39t,ӆ";
      h[55] = "|\u001e\u0000C$,`\u0004\u0002\u001f>8p\u0007I\u000e:0v\u0002\u0013C?4c\u0000Iǅ";
      h[56] = "=\u000b\u0012\u0011vm!\u0011\u0010Mly1\u0012[\\hq7\u0017\u0001\u0011mu\"\u0015[ǧ";
      h[57] = "}S#@0maI!\u001c*yqJj\r.qwO0@ʦ";
      h[58] = "\t6Zv\u0005\u0010\u0015,X*\u001f\u0004\u0005/\u0013;\u001b\f\u0003*Iv\u001e\b\u0016(\u0013ϱ";
      h[59] = "|3ZPI\n`)X\fS\u001ep*\u0013\u001dW\u0016v/IPZ\u000fzo^\u0011U\u0019z&\u0013=T\u0011u(Z\u000bI\u001eg(R\u0010";
      h[60] = "NW`\u001cT-RMb@N9BN)QJ1DKs\u001cO5QI)@C6E@u\u001cɋ";
      h[61] = "A\u0013r\u001cSr]\tp@IfM\n;QMnK\u000fa\u001cHj^\r;@DiJ\u0004g\u001cƍ";
      h[62] = ",wT\u001ce\f0mV@\u007f\u0018 n\u001dQ{\u0010&kG\u001cv\t*+P]y\u001f*b\u001dxd\u0016-F\\\\q\u0010$pASc\u0010,k";
      h[63] = "%%S\u0004F\u0017)-RO\u000f\u001b)'SEOV/%\u0010lH\u0014#9";
      h[64] = "\u0013\f@\u0010wR\u000f\u0016BLmF\u001f\u0015\t]jU\u0019PT[wN\u001d\u0012ND`\t5-BLlF\u0010\u0017]_gK\u0019";
      h[65] = "\u0001\u001bJ\u000e5\t\u001d\u0001HR/\u001d\r\u0002\u0003C+\u0015\u000b\u0007Y\u000e.\u0011\u001e\u0005\u0003ȟ";
      h[66] = "e\"vX\u0018\u0010y8t\u0004\u0002\u0004i;?\u0015\u0006\fo>eX\u000b\u0015c~w\u0013\u000b\u0011\u007f\"tX\u0007\nn%}\u0013D(e4d\u001a\u000f&k$t\u0011\u0005\u0017s";
      h[67] = "6)]\u0006!\u001fC\fXI\u0011\u0017\u0001\u0000\f";
      h[68] = "R/\u0000)\u0016\u0011N5\u0002u\f\u0005^6Id\b\rX3\u0013)ɶ";
      h[69] = "\u0013H\tc%\u0001fh\u0002l4N\u0007f\tg0\u0014s";
      h[70] = "MSd['FQIf\u0007=RAJ-\u00169ZGOw[Ž";
      h[71] = "\u0018c\u0018e\u0006\u0004\u0004y\u001a9\u001c\u0010\u0014zQ(\u0018\u0018\u0012\u007f\u000be\u001d\u001c\u0007}Qլ";
      h[72] = "Sz\u0015ZtWO`\u0017\u0006nC_c\\\u0017jKYf\u0006ZoOLd\\Ճ";
      h[73] = ">/\r\u001e\u0012\u001f5q\u0000nŨea9\u001eS\r\u001f29\u0000\u0001";
      h[74] = "Y\u001fDE\u0004TRAI5Ũ.QE\rX\u0019U\u0011\u001c\rE\u0001";
      h[75] = "z\u0011PJev~XS\u001c\u000f#x\u000fS\ttFr\u0019P\u00116*f_NN\u000f";
      h[76] = "\u00144s|@X\u001fj~\fϊ\"\u00197;=EYE;|v";
      h[77] = ")\u0001\u0007Uq\",\u001b\u0007\u0013\u0017aq\u001fJj(g)_\u000b\u000bfen\u001e6\u0014f$d\u0001\u000e\u000ept\u0016";
      h[78] = "-\u0014\u001d.tU(\u000e\u001dh\u0012\u0015o\u001bWzh\u000fx\u001c,si_o\u000b^rqT-qR`/\u001cwIHv\u007fn";
      h[79] = "m<V#c!.>\u001996\u0011/l\u001a\u001e;x8Y\u001c;;k5}\u0017Z.n5{\\&fc1{f$-,&d^>;|T";
      h[80] = "\u0014C\u001c\u0010.n\u0010\n\u001fFD1\u0018M8@!3u[\u000eD}n\u0015\r\u001c[.^";
      h[81] = "\u0018@\u007fM\b\u001a\u0013\u001er=ѝ`\u0010\u0019k\u0000\u001c\u0001P\u0018i\u0005G";
      h[82] = "1\n Y\u000f\baL8\u001d\u007f\u001cP_\"JF\u00000\t0U\u00150:E?\u001eOPlW M\u007f";
      h[83] = "3\u0004ah\u001aO3\u0004({s\u0010$\u0006\u001bu\u0015\u0013\u0013\u0017>u\b\u00033\u000bQo\u0003\rs\u00150o\u0001\u0004tz";
      h[84] = "%IouN\u000e#Xk+\"O(G\u0011+Y\u00058Ac*A\u000ez;s2\u0013I?Ir*\u0018\u000bEE`tPQ}_v$\"";
      h[85] = "G7s;WwLi~KĬ\r\u0015:hrSuH+o0";
      h[86] = "!?jn;ds!*<Eӗ\u00186hfx q=x)z^f,*% f|:zW";
      h[87] = "q{r3K&z%\u007fCė\\0a:r\n%1om:";
      h[88] = ";\u001b|8|\u001a{\u001a~='{xIqi\u0016B2G~f-\u0004cN`y\u0016\u0005s\u0019j`.\u001feI\u0018";
      h[89] = "S\u0005\\D\u0017NX[Q4\u00004\u001c\u0012\u0011F\f\f\u0006\u0004A4";
      h[90] = ")*hbP\t79/04z\f\u0000\u001e\tmh\u0004\u0019S2[\u000ey!o,HI+";
      h[91] = "\u0002\u000eOw\u001d7AX\u001ct\u0013VZ\u0001\u0011z\u001b?_\u0006\u0002k1?G\n\u001fa\u00007V\u001cpx\u000bkI\u0002Hb\u001d;;";
      h[92] = "\u0001-4%~R\u0005d7s\u0014\u0006\u0001$*Ru\u0006\r$V%}\u0006\u0003/(`h\u0006\t-V";
      h[93] = "!{\u0012=\u001c\u0010!m\u0012?mƒ\u0010o\r\"\u000fO|{K<PvnwJ2\bNta\u001a@";
      h[94] = "aBm[Awj\u001c`+Ԭ\ri\u0018q\u001aFi-EfVA";
      h[95] = "\\cD}ajW=I\rӶ\u0010\u0000~\u000bh}`\u0003i[n\u001f";
      h[96] = "PCX$z\"\f\u0014J&\u001bf_\u0004FGqi[G\u0010''{D\u0014 ~p\"IAK\"abNO 9j$D\u001b\u0018#|t6";
      h[97] = "$!7]\u0005\u0012/\u007f:-\u0012h..8P\u0015\u0015/x%H{S|8:C\u0006R*%\"-";
      h[98] = "}fZC\u001f%v8W3΅_rfVK\n%29FK";
      h[99] = "\u0012\u001b9#C)\u0019E4SջS\u001c\u0018xl[h\u0019\u0002x*";
      h[100] = "\u0016v\bg4]\fw\u0006vL\u0003\u00021\u0006{ 1Vq\\&L\u001f\u0013 \tg7\r\u0013\"_\u001c2\u0017R?\u0003$(\u0001\u0002M";
      h[101] = "dWqQ_acVqU\u000b\u0010Ԧ=x[_pmL\u007fZ_t9";
      h[102] = "oT\u0018\u0015Q\u000bd\n\u0015ePqg_S\u0005N@a^R\u001bK";
      h[103] = "Zf.S\u0016,Pol\fh<\u0006d0\u0000\u0004\r\ff9\b\u0007FR=g\u0010Wv\u0011?(\n\u0002F\u0002z5\u000bQ*\u0016<+Th";
      h[104] = "Vv5]^$V`5_/Ιgb*BM{\u000bvl\\\u0012B";
      h[105] = " Go'$\u0017$\u000elqN[&mdb.'/En#/]|EpqN";
      h[106] = "C\u001a/\u001f\u001f,@CiG$ϡ._aGV9\u0016Ew\u0017$";
      h[107] = "X*E,rMVyB%\u001bJE*\\0L\u001e\u001aw\u0004a\u001b]\u001f)C$ G\u001e'R";
      h[108] = "Z\u000f2{\u0016\"^F1-|\u007fK\u001c+>\u0007\u0012R\u00072 E~FA,\u007f|";
      h[109] = "\u001e5MhpEN5I+\u001dchQ\u001ft\u007f\\C0Ot{\u001f";
      h[110] = "\\D! )G\u0013Db!\u0012LBH|pE\u001b\u001d\u001f##\u0012[_HwgiI_J!";
      h[111] = ",z&S#fzh9\u0000\u0013g=G.\u0012owFc1\bq?*ww\u0016.\u0006";
      h[112] = "c\u0011\u001f'j\u0014hO\u0012WÓnkM\thi\u00045\u0011S3(";
      h[113] = "ZR\u0002H\n\u0010Q\f\u000f8ȪjPW\u000fF\u000b\u0013\r]OB";
      h[114] = "bFc)\nUi\u0018nYĖ/#\\+hKV\"R| t";
      h[115] = "cNa@Wch\u0010l0ϡ\u0019cNa@Wch\u0010l";
      h[116] = "L&\u007f\u0011t\u001cM((YKȣ<99O$\u0018Ge*\u001e7eMk9\u0018%\u0006\u00074?\u001cK";
      h[117] = "#/\u0000j_>q1@8!˨\u001a'\r>\u00184zq\u001f!K\u0004p=\u0010j\u0011d&/\u000f9!";
      h[118] = "k\u0002OW}f;\u0002K\u0014\u0010_\u001c=q/ c9\u001e@Npc=]";
      h[119] = "\u0003x\u0010\u0015x\t\u0019y\u001e\u0004\u0000W\u0017?\u001e\tleC\u007fGQ\u0000O\u00018\u0013\brLB,\u0011niH\u0018!G\u0002}\u000e\u0006~~";
      h[120] = ";\"*4xkp3)z.\u0001ʖI*{)sgq0my\u0001";
      h[121] = "Z\u0019(b$\nQG%\u0012ӍpR\u00137~<\u001e\n\u0018b~j";
      h[122] = " \u0013>2Uv+M3Bĥ\fo\u0004s0N4u\u0012#B";
      h[123] = "xp\u0007\u0011\u000b\u001a12_\u001e\u0015aЖN\u0004\u001eHP85M\\\u0010_&";
      h[124] = "5p\u001b\u0013X\u0000h~\u0016\u0012W9αN\u0006Z\u0015Kiv\u001cLE9";
      h[125] = " :\u0012nU+'e\boX\u0016|m\u0006|%wkhA{\u0015s\"k\u0017\u0011Dd{3\u0012!@-xexoT+ko@uB{\u0019";
      h[126] = "\u0010ly\u0012\\A\u001b2tbδ;L16\u0007\u0019KOhp_";
      h[127] = "V2T%\u001c\u001d_!^0mFZ3\\Z\u0007WQd\u000b:QEN7;$\u001c\u001aN8\u0003>\nJ<";
      h[128] = "\u0012<w65]\u0019bzFׇ'\u001aag</H\u001d:wx0";
      h[129] = "70n^ He..\f^ɢ\u000e9lVc\fg2|\u0019ar";
      h[130] = "\rA56\nk\u0006\u001f8F\u0558\u0011VH*9\u0005+_[ ,";
      h[131] = "B;0_a\n\u001e(aL\u001c\u001eL9\u0013]w\u0015H?2\\R\u0010L!30v\u0001L|oP \u0013S/_Pn\u000f\u001d)eV\u007f\u000bCE";
      h[132] = ":Uoc'71\u000bb\u0013ʱMjA}*3}n\b~|";
      h[133] = "rqC!f>y/NQըDz-\b)|>$~^m|";
      h[134] = "-\u0016Y}aW(\u001d\t!wgѿ'\f)b\u0002{\u0017\t\"2^m";
      h[135] = "$\rM<\u0015q-\u001eG)d'#\b_,d!>\u000f\u001bs\u0004w,\u0010HC\u001a:s\u0010G{\u0000,#b";
      h[136] = "L\\xTrM\f\u0005xIj6Ё`+I|\u000fE\u0000}[c\\";
      h[137] = "2L[F};2[EP\u000f\u00adMZZY6k-\fHFe";
      h[138] = "]%~\u0007PWV{swќ-U{4\u001e@G\u0013?l\u0011^";
      h[139] = "\u0013.\u0000\u000f#b\u0018p\r\u007f¨\u0018O3O\u001a?hL$\u001f\u001c";
      h[140] = "yp:\u0007\u001d`\u007f+;Cm˖\u001eji\b\u0003'#{y\u0004\u0003";
      h[141] = "j\u0015%W%yn\u001b.\u0019Fy{\u001b\u0014E7]q\u000b:(4iw\u001dmT|ds\u001dW";
      h[142] = ",r\u0017z\u0016v%a\u001dog!<g\u001f\u007fg&6pA5\u0007p$o\u0012\u0005\u0019={o\u001d=\u0003++\u001d";
      h[143] = "QC\u0005\u00026\u0006TY\u0005DPE\t]H=oCQ\u001d\t\\!A\u0016\\4\r4_\u0016KU]4[U&JLmO\u000b\u001ePZ==";
      h[144] = "<ipSBZ77}#ǋ <iy\u0019BJ6`;F";
      h[145] = "elZK2L9;HIS\u001ay+ERS\u001ds<\u001b\u00183Ka#H(j\u001c8.\u001dC6\rx)\u0013(-\u0006>#G\u00107\u0010nQ";
      h[146] = "\\\\IMN\u0007ZILP!\fGTCAv_\u0018\u0004\u001c-[\u0007HYHH]\u0012MD";
      h[147] = "Wrl;\u0001\u000eI7kff\u001cE0}i\u0000\u000bd+bi#\u0016\\.f\u007ff\u0017\u0000.e:\u0003H\\1`\u0004";
      h[148] = "Bu~b\b\u0012\\0y?o\u0004@1M'\b\u0013@7i,o\u0001] ,m\u000fWO?\u007f]\u0005\u001b@t%=S\t_'\u00157\u001f\u0006\u0014}ua\r\u0019GM";
      h[149] = "\u001f_duT\u0007\u0019N`+8F\u0012QS\"SP\u0004V{#\\P\u007fD`+Z\u0004\u0013P&5\u0005=\u0001\\';]\u0005\u001bJwI";
      h[150] = "Oa;;\u0019\fD?6KяvG>\"p\u0001\n\u0006:25\u0000";
      h[151] = "^~1qPh@;6,7~\\:\u00024Pi\\<&?7{A+c~W-S40N]a\\\u007fj.\u000bsC,Z";
      h[152] = "\fo&K$w\ba-\u0005Gd\u0017^9E\nf\u001d{(4:c\u000bp2F9 \u001frT";
      h[153] = ";|^\u0000%<)0XGE)$/CQ\u0012~{s\u001f=9*82NT7y?;";
      h[154] = "\u0003Z\u001b.X\u0014\b\u0004\u0016^÷nSN\tgL^W\u0007\n1";
      h[155] = "zS0G5\u001eq\r=7ɺd/I?W{\u001d3W:VK\u001a:\b2Rs\u0000,X@";
      h[156] = "1eWC\u0014\u001c:;Z3ǑfiyEQS\n}?[\u000e";
      h[157] = "x5UO\"\u0017||V\u0019HHt;~\u001c3@}:K\u001b\u0010Ne'7\u001c8J wWJ*UsG";
      h[158] = "\u0000\rf]|\u001a\u000bSk-Ȝ`\f\u000b.\u0015|\\O\u0015kW";
      h[159] = "0\"\u001d\u00104\u0010f0\u0002C\u0004\u001b=4\f@e\u0016!R\u0015DhIb0\u0001K9\u0015Z;\nKfI6/LU9p";
      h[160] = "9G\u001dd\u0001=9E\u0014cn3/Ko<\u0015m?M\u001d=\rf}7\r%_!8E\f=TcB";
      h[161] = "8sV.<S2z\u0014qBB`kB\u0014<H4gJ,&^d\u0015";
      h[162] = "\u0010[jojg\u001b\u0005g\u001fί\u001d\u001cY\u007fb\u007f~G^zf";
      h[163] = "aY3|rYdC3:\u0014\t:Qk9\u0014\u001c/\u0001p&,\u00069Q\u0002";
      h[164] = ";P\u0010~\u001bCp]\n}#\u001c!/\u000f:ZD*T\u001dv\\\u0003";
      h[165] = "\u0015v\u000ev\u0000oHg\t4zƗv,\u0003?\ni\f']2zi\u0007 \u0017*Bs\u0011pe";
      h[166] = "&)@\u001e{?(zG\u0017\u00128;)Y\u0002Eoj{\u0000nh34$R\u000bn&19";
      h[167] = "d7l\u000e`r8$=\u001d\u001dg`3E\bxd\u0007#s\f$9gua\u0013w\td7l\u000e`r8$=\u001d\u001d";
      h[168] = "8IGP\u001542@\u0005\u000fk$d@_\u0011\u00173sdY\f\u0005?f/\u0007W['6\u001fDU\u0014=c/\u0007Z\b8j\u0014A\u000b\u0001&u/@\u001bV,l\u0017Z\r\u0006^";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(2009402527388047L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(2009402527388047L, 0L);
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
               var23 = b(2009402527388047L, 0L);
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
         if (var8 != 233 && var8 != 'e' && var8 != 162 && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 170) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_D4316F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
