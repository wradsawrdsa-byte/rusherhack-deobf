package org.rusherhack.client.api.config;

import java.io.File;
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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.local.LocalAccess;

public final class TextConfiguration extends Configuration {
   private boolean ǯ;
   private static final long b = C_D10D50.a(353341856362915863L, 2610368607158092471L, MethodHandles.lookup().lookupClass()).a(187238522153972L);
   private static final String[] c;
   private static final String[] d;
   private static final Map h = new HashMap(13);
   private static final Object[] i = new Object[55];
   private static final String[] j = new String[55];

   public TextConfiguration allowNewLines() {
      long var1 = b ^ 74045538238290L;
      int var10004 = 4 ^ 5;
      c<"s">(this, (boolean)(4 ^ 5), 1687625197087499516L, var1);
      return this;
   }

   @Override
   public void write(ISerializable<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/config/TextConfiguration.b J
      // 003: ldc2_w 133873157762415
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8839739551952921052
      // 00b: lload 2
      // 00c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: aload 4
      // 019: ifnonnull 03d
      // 01c: instanceof org/rusherhack/core/serialize/TextSerializable
      // 01f: ifeq 27b
      // 022: goto 02f
      // 025: ldc2_w -8839822177540813901
      // 028: lload 2
      // 029: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 1
      // 030: goto 03d
      // 033: ldc2_w -8839822177540813901
      // 036: lload 2
      // 037: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: checkcast org/rusherhack/core/serialize/TextSerializable
      // 040: astore 1
      // 041: aload 5
      // 043: ldc2_w -8839556576965221513
      // 046: lload 2
      // 047: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: dup
      // 04d: astore 7
      // 04f: aload 4
      // 051: ifnonnull 09a
      // 054: ldc2_w -8840268622979600073
      // 057: lload 2
      // 058: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifne 08f
      // 060: goto 06d
      // 063: ldc2_w -8839822177540813901
      // 066: lload 2
      // 067: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 7
      // 06f: ldc2_w -8839695769980153947
      // 072: lload 2
      // 073: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -8837132139294171299
      // 07b: lload 2
      // 07c: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: pop
      // 082: goto 08f
      // 085: ldc2_w -8839822177540813901
      // 088: lload 2
      // 089: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 5
      // 091: ldc2_w -8840514563589743235
      // 094: lload 2
      // 095: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: dup
      // 09b: astore 6
      // 09d: ifnonnull 0dd
      // 0a0: aload 5
      // 0a2: ldc2_w -8840186551696584607
      // 0a5: lload 2
      // 0a6: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 7
      // 0ad: ldc2_w -8836987838565293255
      // 0b0: lload 2
      // 0b1: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: sipush 9333
      // 0b9: ldc2_w 8408977807754839934
      // 0bc: lload 2
      // 0bd: lxor
      // 0be: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: swap
      // 0c4: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0c9: ldc2_w -8840300236319121686
      // 0cc: lload 2
      // 0cd: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: return
      // 0d3: ldc2_w -8839822177540813901
      // 0d6: lload 2
      // 0d7: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: new java/io/FileWriter
      // 0e0: dup
      // 0e1: aload 6
      // 0e3: bipush 3
      // 0e4: bipush 2
      // 0e5: ishr
      // 0e6: bipush 1
      // 0e7: dup
      // 0e8: pop2
      // 0e9: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
      // 0ec: astore 0
      // 0ed: aload 0
      // 0ee: aload 1
      // 0ef: ldc2_w -8840001096767726319
      // 0f2: lload 2
      // 0f3: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: checkcast java/lang/String
      // 0fb: ldc2_w -8837095753639940613
      // 0fe: lload 2
      // 0ff: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 0
      // 105: ldc2_w -8836758517418929713
      // 108: lload 2
      // 109: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 0
      // 10f: ldc2_w -8836819566654886396
      // 112: lload 2
      // 113: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: goto 18e
      // 11b: astore 1
      // 11c: aload 0
      // 11d: ldc2_w -8836819566654886396
      // 120: lload 2
      // 121: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 1
      // 127: aload 4
      // 129: ifnull 13b
      // 12c: astore 8
      // 12e: aload 1
      // 12f: dup
      // 130: aload 8
      // 132: ldc2_w -8838469798285540040
      // 135: lload 2
      // 136: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: astore 0
      // 13d: aload 5
      // 13f: ldc2_w -8840186551696584607
      // 142: lload 2
      // 143: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: sipush 6079
      // 14b: ldc2_w 7297667634459440311
      // 14e: lload 2
      // 14f: lxor
      // 150: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w -8838328588439068528
      // 158: lload 2
      // 159: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: bipush 2
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: anewarray 141
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: dup
      // 169: bipush 3
      // 16a: bipush 3
      // 16b: ixor
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: aload 7
      // 171: ldc2_w -8836987838565293255
      // 174: lload 2
      // 175: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aastore
      // 17b: dup
      // 17c: bipush 4
      // 17d: bipush 5
      // 17e: ixor
      // 17f: dup
      // 180: dup
      // 181: pop2
      // 182: aload 0
      // 183: aastore
      // 184: ldc2_w -8840471262884075098
      // 187: lload 2
      // 188: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: return
      // 18e: aload 6
      // 190: ldc2_w -8840394834600682453
      // 193: lload 2
      // 194: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: aload 7
      // 19b: ldc2_w -8840394834600682453
      // 19e: lload 2
      // 19f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: bipush 2
      // 1a5: bipush 1
      // 1a6: dup
      // 1a7: pop2
      // 1a8: anewarray 159
      // 1ab: bipush 1
      // 1ac: dup
      // 1ad: pop2
      // 1ae: dup
      // 1af: bipush 3
      // 1b0: bipush 4
      // 1b1: iand
      // 1b2: bipush 1
      // 1b3: dup
      // 1b4: pop2
      // 1b5: ldc2_w -8836677340719890744
      // 1b8: lload 2
      // 1b9: invokedynamic É (JJ)Ljava/nio/file/StandardCopyOption; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: aastore
      // 1bf: dup
      // 1c0: bipush 4
      // 1c1: bipush 5
      // 1c2: ixor
      // 1c3: dup
      // 1c4: dup
      // 1c5: pop2
      // 1c6: ldc2_w -8838851276973056818
      // 1c9: lload 2
      // 1ca: invokedynamic É (JJ)Ljava/nio/file/StandardCopyOption; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aastore
      // 1d0: ldc2_w -8836928437840476801
      // 1d3: lload 2
      // 1d4: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: pop
      // 1da: goto 26f
      // 1dd: astore 0
      // 1de: aload 6
      // 1e0: ldc2_w -8840394834600682453
      // 1e3: lload 2
      // 1e4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: aload 7
      // 1eb: ldc2_w -8840394834600682453
      // 1ee: lload 2
      // 1ef: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: bipush 5
      // 1f5: bipush 2
      // 1f6: ishr
      // 1f7: dup
      // 1f8: dup
      // 1f9: pop2
      // 1fa: anewarray 159
      // 1fd: bipush 1
      // 1fe: dup
      // 1ff: pop2
      // 200: dup
      // 201: bipush 3
      // 202: bipush 2
      // 203: ishr
      // 204: bipush 1
      // 205: dup
      // 206: pop2
      // 207: ldc2_w -8838851276973056818
      // 20a: lload 2
      // 20b: invokedynamic É (JJ)Ljava/nio/file/StandardCopyOption; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aastore
      // 211: ldc2_w -8836928437840476801
      // 214: lload 2
      // 215: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: pop
      // 21b: goto 26f
      // 21e: astore 0
      // 21f: aload 5
      // 221: ldc2_w -8840186551696584607
      // 224: lload 2
      // 225: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: sipush 3469
      // 22d: ldc2_w 2296636363103923847
      // 230: lload 2
      // 231: lxor
      // 232: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ldc2_w -8838548796727037702
      // 23a: lload 2
      // 23b: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: bipush 2
      // 241: bipush 1
      // 242: dup
      // 243: pop2
      // 244: anewarray 141
      // 247: bipush 1
      // 248: dup
      // 249: pop2
      // 24a: dup
      // 24b: bipush 3
      // 24c: bipush 4
      // 24d: iand
      // 24e: bipush 1
      // 24f: dup
      // 250: pop2
      // 251: aload 7
      // 253: ldc2_w -8836987838565293255
      // 256: lload 2
      // 257: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: aastore
      // 25d: dup
      // 25e: bipush 4
      // 25f: bipush 5
      // 260: ixor
      // 261: dup
      // 262: dup
      // 263: pop2
      // 264: aload 0
      // 265: aastore
      // 266: ldc2_w -8840471262884075098
      // 269: lload 2
      // 26a: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 6
      // 271: ldc2_w -8839600895695561336
      // 274: lload 2
      // 275: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: pop
      // 27b: return
   }

   public TextConfiguration(String var1, File var2) {
      long var3 = b ^ 73463827953229L;
      int var10001 = 5 >> 3;
      super(var1, var2);
      boolean var10003 = true;
      c<"s">(this, (boolean)var10001, -7028808794239357469L, var3);
   }

   public static TextConfiguration createConfiguration(String var0) {
      long var1 = b ^ 59506210388203L;
      return new TextConfiguration(
         var0, new File(c<"Ú">(c<"É">(-3398636633927981315L, var1), -3398467125088065534L, var1), var0 + b<"s">(16503, 6983259700315354878L ^ var1))
      );
   }

   public TextConfiguration(File var1) {
      long var2 = b ^ 106380659015262L;
      int var10001 = 5 >> 3;
      super(var1);
      boolean var10003 = true;
      c<"s">(this, (boolean)var10001, -2997280017290697232L, var2);
   }

   @Override
   public void read(ISerializable<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/config/TextConfiguration.b J
      // 003: ldc2_w 118292256365028
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8203867341911026351
      // 00b: lload 2
      // 00c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 03e
      // 01d: instanceof org/rusherhack/core/serialize/TextSerializable
      // 020: ifeq 11b
      // 023: goto 030
      // 026: ldc2_w 8203789163521621816
      // 029: lload 2
      // 02a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 0
      // 031: goto 03e
      // 034: ldc2_w 8203789163521621816
      // 037: lload 2
      // 038: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: checkcast org/rusherhack/core/serialize/TextSerializable
      // 041: astore 5
      // 043: aload 1
      // 044: ldc2_w 8203452369433647100
      // 047: lload 2
      // 048: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: dup
      // 04e: astore 6
      // 050: ldc2_w 8203901358297580988
      // 053: lload 2
      // 054: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ifne 074
      // 05c: aload 1
      // 05d: aload 0
      // 05e: ldc2_w 8204853918830684232
      // 061: lload 2
      // 062: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: goto 074
      // 06a: ldc2_w 8203789163521621816
      // 06d: lload 2
      // 06e: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: new java/io/FileInputStream
      // 077: dup
      // 078: aload 6
      // 07a: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 07d: astore 0
      // 07e: aload 5
      // 080: aload 0
      // 081: aload 1
      // 082: ldc2_w 8204871201740112458
      // 085: lload 2
      // 086: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w 8202791762336424223
      // 08e: lload 2
      // 08f: invokedynamic Ý (Ljava/lang/Object;ZJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w 8204048614929199575
      // 097: lload 2
      // 098: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: pop
      // 09e: aload 0
      // 09f: ldc2_w 8203518762951638958
      // 0a2: lload 2
      // 0a3: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: return
      // 0a9: astore 5
      // 0ab: aload 0
      // 0ac: ldc2_w 8203518762951638958
      // 0af: lload 2
      // 0b0: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 5
      // 0b7: goto 0ca
      // 0ba: astore 7
      // 0bc: aload 5
      // 0be: dup
      // 0bf: aload 7
      // 0c1: ldc2_w 8204539120157258163
      // 0c4: lload 2
      // 0c5: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: astore 0
      // 0cc: aload 1
      // 0cd: ldc2_w 8203952671117829354
      // 0d0: lload 2
      // 0d1: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: sipush 16772
      // 0d9: ldc2_w 1599636574988260870
      // 0dc: lload 2
      // 0dd: lxor
      // 0de: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w 8204679659695117339
      // 0e6: lload 2
      // 0e7: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: bipush 2
      // 0ed: bipush 1
      // 0ee: dup
      // 0ef: pop2
      // 0f0: anewarray 141
      // 0f3: bipush 1
      // 0f4: dup
      // 0f5: pop2
      // 0f6: dup
      // 0f7: bipush 3
      // 0f8: bipush 3
      // 0f9: ixor
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: aload 6
      // 0ff: ldc2_w 8203205799660918706
      // 102: lload 2
      // 103: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aastore
      // 109: dup
      // 10a: bipush 5
      // 10b: bipush 2
      // 10c: ishr
      // 10d: dup
      // 10e: dup
      // 10f: pop2
      // 110: aload 0
      // 111: aastore
      // 112: ldc2_w 8204226387055615277
      // 115: lload 2
      // 116: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/TextConfiguration.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: return
   }

   public static TextConfiguration createConfiguration(String var0, String var1) {
      long var2 = b ^ 39844406642064L;
      return new TextConfiguration(
         var0 + "/" + var1,
         new File(
            c<"Ú">(c<"Ú">(c<"É">(-5931645471877784698L, var2), var0, -5933066157311355605L, var2), -5932038929095846535L, var2),
            var1 + b<"s">(19697, 1293163058565252866L ^ var2)
         )
      );
   }

   static {
      b();
      long var0 = b ^ 49504640685774L;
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
      String var6 = "¤Ç;j:\u001eD\"E\t\u008eÛ[S\u000f\u001b)2.3\u009b\u0003¼d`ìt\u0005\u0086\u009f\u0087$Å\u0089Z®\u009b\u0081f}\u001cEVáSÝ^öÞKÊ3SûOàu\t\u001c°\u0095\u0006\u0096\u007fwT3¦±\u007f6Qk\u0099¨*\u00066Ûª@\u0093Ð\u0006FN)~|9ÁË\u001fÖ÷\u0092\u001d´\u00adci7m\u001a\u008cånð±N=\u001d\u0013jü\u007f\u0093Óý\u000eþz\u009f·sQÆÍ[ëu\n»\u009e²Æí$D\tK\u0091Q~\u00818üE\u0007Y½9Ã[\u0096\u0012¸[\"µ©¥25`:¦VËúÌ`NÜ\u0084dPdÌÄù0±eéãþA{lú\u000f2\u0091\u0090\fÄ>?\u0011)a@\u000e\u0010\u0085Ûþâû«i\u0013>Ï)Þí|\n\u009c\u0094\u0095üÆWgûíR\u00ad\u0010DSÃêñTë\u0085.EÎ\u008a¤ò5\u0088;Ê_å¿h\u0002\u0015Ú-\u009d½e\u007fÂ\u00013\u0084ü";
      int var8 = "¤Ç;j:\u001eD\"E\t\u008eÛ[S\u000f\u001b)2.3\u009b\u0003¼d`ìt\u0005\u0086\u009f\u0087$Å\u0089Z®\u009b\u0081f}\u001cEVáSÝ^öÞKÊ3SûOàu\t\u001c°\u0095\u0006\u0096\u007fwT3¦±\u007f6Qk\u0099¨*\u00066Ûª@\u0093Ð\u0006FN)~|9ÁË\u001fÖ÷\u0092\u001d´\u00adci7m\u001a\u008cånð±N=\u001d\u0013jü\u007f\u0093Óý\u000eþz\u009f·sQÆÍ[ëu\n»\u009e²Æí$D\tK\u0091Q~\u00818üE\u0007Y½9Ã[\u0096\u0012¸[\"µ©¥25`:¦VËúÌ`NÜ\u0084dPdÌÄù0±eéãþA{lú\u000f2\u0091\u0090\fÄ>?\u0011)a@\u000e\u0010\u0085Ûþâû«i\u0013>Ï)Þí|\n\u009c\u0094\u0095üÆWgûíR\u00ad\u0010DSÃêñTë\u0085.EÎ\u008a¤ò5\u0088;Ê_å¿h\u0002\u0015Ú-\u009d½e\u007fÂ\u00013\u0084ü"
         .length();
      char var5 = 'P';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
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

                  var6 = " wÜ\u000fi(A\u0092ÛòÖ\u0012U\u0090=S\u0010\u009ag\tb\u0015[û\u0007Ï\u0091Ë¥\u0080%HÄ";
                  var8 = " wÜ\u000fi(A\u0092ÛòÖ\u0012U\u0090=S\u0010\u009ag\tb\u0015[û\u0007Ï\u0091Ë¥\u0080%HÄ".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26195;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/config/TextConfiguration", var10);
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
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/api/config/TextConfiguration" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 3;
               case 2 -> 5;
               case 3 -> 21;
               case 4 -> 58;
               case 5 -> 30;
               case 6 -> 1;
               case 7 -> 23;
               case 8 -> 7;
               case 9 -> 37;
               case 10 -> 27;
               case 11 -> 4;
               case 12 -> 46;
               case 13 -> 31;
               case 14 -> 24;
               case 15 -> 48;
               case 16 -> 10;
               case 17 -> 12;
               case 18 -> 39;
               case 19 -> 28;
               case 20 -> 47;
               case 21 -> 11;
               case 22 -> 34;
               case 23 -> 13;
               case 24 -> 63;
               case 25 -> 16;
               case 26 -> 33;
               case 27 -> 32;
               case 28 -> 40;
               case 29 -> 6;
               case 30 -> 43;
               case 31 -> 36;
               case 32 -> 62;
               case 33 -> 53;
               case 34 -> 60;
               case 35 -> 35;
               case 36 -> 51;
               case 37 -> 44;
               case 38 -> 56;
               case 39 -> 17;
               case 40 -> 45;
               case 41 -> 25;
               case 42 -> 14;
               case 43 -> 55;
               case 44 -> 29;
               case 45 -> 18;
               case 46 -> 38;
               case 47 -> 42;
               case 48 -> 19;
               case 49 -> 59;
               case 50 -> 22;
               case 51 -> 57;
               case 52 -> 0;
               case 53 -> 8;
               case 54 -> 61;
               case 55 -> 52;
               case 56 -> 2;
               case 57 -> 54;
               case 58 -> 41;
               case 59 -> 20;
               case 60 -> 49;
               case 61 -> 26;
               case 62 -> 9;
               default -> 50;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      i[0] = "g:NA\u000eDbu~ILHZ)QTE_";
      i[1] = "F(#\u0011G\u000fM'2^:\u0017^ ;\u0017";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = "eaA\u0000@.y{C\\Z:ix\bM^2o}R\u0000S+c=EA\\=ct\bm]5lzA[@:~zI@";
      i[4] = "D2(%\u0007~A}\u0018-Er";
      i[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      i[6] = "qp60\u001anmj4l\u0000z}i\u007f}\u0007i{,=q\u000f|wl60!Wqe";
      i[7] = "\u001e\u0007Pg\u0019Ek'[h\b\n\n)Pc\fP~";
      i[8] = "5\u0001M~\u0002\b6\u000f\u0015yE\n:N}v@\u0003,";
      i[9] = ";M4e6c8Clbqa4\u0002\u0012ele";
      i[10] = "9\u0005J\u0006\u001e\u001aL'I\bF\u001d\u000b%EI+\u0014\u00120o\u0017\u001c\u0012\r'\u001b";
      i[11] = "M0\u0004I8^Q*\u0006\u0015\"JA)M\u0004%YGl\u000f\b-LK,\u0004I\u0003gM%\u0004\u00028";
      i[12] = "=!ye\u001cp>/!b[r2n\\pSp3!}`qq'9@tFw8.";
      i[13] = "Vv\b\r\r#Jl\nQ\u00177ZoA@\u0010$\\*\u001cF\r?Xh\u0006Y\u001axpW\nQ\u00167Um\u0015B\u001d:\\";
      i[14] = "PSi\b\u0010\u000b[\\xGq\u0005PW|\u001d";
      i[15] = "GCG<V\b[YE`L\u001cKZ\u000eqH\u0014M_T<E\rA\u001fU{\n8DTMwJ\t`PNvH\u0018ZsAaA";
      i[16] = "AOz6.\"4oq9?mIwb>6$!";
      i[17] = "F]Fa'7ZGD==#JD\u000f,9+LAUa42@\u0001B ;$@H\u000f\u001b0:]lN!3+NZS.!+FA";
      i[18] = "\u0012:^\u0019gx\u00195OV\u001d|\n4_\u0019+x\u001d";
      i[19] = "y\t)`J\u0011e\u0013+<P\u0005u\u0010`-W\u0016sU-!U\tw\u0015*`]\u001cu\u001e>:Q\u000bx\b`\rW\t{\u001a *}\u001cu\u001e>:Q\u000bx";
      i[20] = "\u0018M3E\u0006Y\u0004W1\u0019\u001cM\u0014Tz\b\u0018E\u0012Q E\u0015\\\u001e\u00112\u000e\u0015X\u0002M1E\u0017C\u001aR5\u0005\u0010\u0002\u0016M3E$@\u0016F1\u0019&I\u0011Z&\u000e\u001aO\u0012";
      i[21] = "Q\u001d#2YqM\u0007!nCe]\u0004j\u007fDv[A1hBhMA\rS~pW\u00037";
      i[22] = "S'&\u0016HtVh\u0019\u0019\u0016hM\u0015$\u0005\u0003|T";
      i[23] = "*D=\u0002n@/\u000b\r\n,L\tK;\u00164z4W.\u0002-";
      i[24] = "o\"QvUth8\u0005FDqc8\u0005F\u00020z<P _3`{h\u007f_bhxW=_zhD";
      i[25] = "\u0011='\t\u007f;Oq+I\u00042H#/K\u007fW\u0010+qM:=\u001b\u007f5M\u0004";
      i[26] = "Y\u0004Gl \u0002\u0002@HbA\u0003\u0003\u0001T\t\u007f\u0000\u001c\u001b\u0002e0\u000f\u001f\u001397'\u001e\u0000DUx(\u001d\b\u007f\u00063\u007f\u0000Y\u0018H5\u007fXdA_q%]\b\u000ePr-f";
      i[27] = "{U&9A-%\u0019*y:.,[\th_,A\u001etyBy'Cwc\u0005A";
      i[28] = "Hl\u0001>'>OvU\u000e\"%BqU\u000ep%L`\u000412%T`8";
      i[29] = "\u0000qa9\u001d\u0011Ws}c~W\t\u0016m|\u001fM\u0001M\u007foAI\u00103wvEUnvu9\u0002\u0015\u0004}!}\u0002+Wvi~FM\nus9~";
      i[30] = "<u\f`'<gi\u0010|L\u001ePC2P\u0007\u0000IC)\\Lg}\u007f\u0006z'<ac\u001a";
      i[31] = "SP+p\b-TJ\u007f@\b6CMr@_6W\\.\u007f\u001d6O\\\u0012";
      i[32] = "\u0007Sz[aYH\\ySZI^{c[75\u0003Gk\u0007!Y]\u000bgGZ";
      i[33] = "2]|XS#2T(\u0016.2nCtOJ(qT\u0015\u0017R3rY+T\u0017/e9";
      i[34] = "C\u0007XF\u0015~OMDNw\u008f*\u001dGYO0K\u0007WJ\u0016O";
      i[35] = "dF~U\u0002VdJ|]oR\u000f@g@\u0011[>\u0017>H\u0001;dMxG\u000f\n3\u0014pWo";
      i[36] = "#2L3^*}~@s%*t$HwHF\"$\u001aw\u001b,)p^w%";
      i[37] = "a=gly\u0010?qk,\u0002\u001363V=x\u0011=3@5f\u0011[u|=:\u00077+01z|";
      i[38] = ",NJQ\u001a:3\u0010\r\u0016a/'\u0012O\u0006a}'\u001c^W^?'\u0004^k";
      i[39] = "Q4>q!FS20 LB\u0006%\u0011/(@kc-'tV\u0007=a+4-";
      i[40] = "~F]vAn)V\u0005d3;8^\u0003q3oy\\\u001c3U2zF[\u000b\u000eo%_\u001a;^k!\u0018d2W?(\u0018[pW'($";
      i[41] = "gkjNudemd\u001f\u0018d'kb\ruS0cs?yk0\u00061\u0003q7&joO}w]";
      i[42] = "N\u001b\u000eZ`#\u0019\u000bVH\u0012v\b\u0003P]\u0012\"I\u0001O\u001ft\u007fJ\u001b\b'+\u007f\u001b\u0013\u000b\u0018i\u007f\u0003\u00137";
      i[43] = ")!f\u001f\u0006Pwmj_}@t\u000bf[\u001d<-5wCFPb:tK}";
      i[44] = ";\u00046 LY9\u00028q!Vf\u00068r[2>\u0011l'JJpV;n";
      i[45] = "QaP\u001d?5\u000f-\\]D4\u001brBY?YPw\u0006Yz3[#BYD";
      i[46] = "\n^AB\\\u0013\bXO\u001313wun<~/|rz0z$wiq}\u000f\u001eHW\u001b\u0011@\u0011K_";
      i[47] = "8H\u00173:78AC}G1dW\u00137&4mM\f GluV\u000f-y/0J\u0018M|96P@'wmrP~";
      i[48] = "\u001f}}fJp\u001fq\u007fn'b\u000eq~g',\u0010y|wM,\u0019-2\n\u001ey\u001dz>5\\y\u0005z\u0002";
      i[49] = "i<+5Kj2 7) [\u0014\u0015\u0014\rkL\u000e\u0000\u0000\u0005{]\u0018\u000b\u001fD\u0010p\"<;/Kl> ";
      i[50] = "a@\u0005_S\u0019.O\u0006Wh\u000f2]\u001a_\u0016\u0018_\u001fFC\u0010M9BEYWua@\u0005_S\u0019.O\u0006Wh";
      i[51] = "f*?|V\u0002f&=t;ƈ\r|$/GQgwpkG";
      i[52] = "3/YJ:\rdvQZZU4%{I\"D\"$[O7PX\"FM$\\iu\u001fE4<a-I^f\u0003#-Q^Z";
      i[53] = "<cI\t;GhmVIB[Pk\u0016H:O66\u0015R}wiiUHz\u00114jO\u000fB";
      i[54] = "6Xr-Y\\!Gil&\t[\u00000,^\u001d=]36\u0019%b\u0002s,\u001eC?\u0001ik&";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = f(998042679999779L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(998042679999779L, 0L);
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
                     i[var4] = var19;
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
               var23 = f(998042679999779L, 0L);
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
         if (var8 != 249 && var8 != 's' && var8 != 201 && var8 != 'w') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("org/rusherhack/client/api/config/TextConfiguration" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
