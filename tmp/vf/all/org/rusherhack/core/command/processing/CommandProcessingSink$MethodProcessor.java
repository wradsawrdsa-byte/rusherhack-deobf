package org.rusherhack.core.command.processing;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSink$MethodProcessor {
   private final CommandData$MethodData ӓ;
   private final int ʪ;
   private final CommandData Ư;
   private final LinkedHashMap<CommandData$ArgumentData, Object> ϰ;
   private CommandException Õ;
   private static final long a = C_D10D50.a(8195360836136637313L, -6152189005124828910L, MethodHandles.lookup().lookupClass()).a(217433460651194L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[59];
   private static final String[] f = new String[59];

   public void process(String... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.a J
      // 003: ldc2_w 24870748827118
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1353151524578915160
      // 00b: lload 2
      // 00c: invokedynamic Þ (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: bipush 3
      // 019: bipush 3
      // 01a: ixor
      // 01b: aload 6
      // 01d: ldc2_w 1351282738346240184
      // 020: lload 2
      // 021: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w 1352460779959670861
      // 029: lload 2
      // 02a: invokedynamic O (Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: bipush 1
      // 030: dup
      // 031: pop2
      // 032: istore 12
      // 034: ldc2_w 1355228598071336869
      // 037: lload 2
      // 038: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData$MethodData; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w 1351840981892930140
      // 040: lload 2
      // 041: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w 1352128881112723249
      // 049: lload 2
      // 04a: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: astore 0
      // 050: aload 0
      // 051: ldc2_w 1351907846699480352
      // 054: lload 2
      // 055: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ifeq 096
      // 05d: aload 0
      // 05e: ldc2_w 1351081931878776606
      // 061: lload 2
      // 062: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: checkcast org/rusherhack/core/command/CommandData$ArgumentData
      // 06a: dup
      // 06b: astore 7
      // 06d: ldc2_w 1351608510211446220
      // 070: lload 2
      // 071: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 4
      // 078: ifnonnull 09a
      // 07b: aload 4
      // 07d: ifnonnull 05a
      // 080: goto 08d
      // 083: ldc2_w 1352594098392445906
      // 086: lload 2
      // 087: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ifne 050
      // 090: iinc 12 1
      // 093: goto 050
      // 096: bipush 0
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: istore 0
      // 09b: aload 6
      // 09d: ldc2_w 1355228598071336869
      // 0a0: lload 2
      // 0a1: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData$MethodData; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w 1351840981892930140
      // 0a9: lload 2
      // 0aa: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc2_w 1352128881112723249
      // 0b2: lload 2
      // 0b3: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: dup
      // 0b9: astore 7
      // 0bb: ldc2_w 1351907846699480352
      // 0be: lload 2
      // 0bf: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifeq 34e
      // 0c7: aload 7
      // 0c9: ldc2_w 1351081931878776606
      // 0cc: lload 2
      // 0cd: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: checkcast org/rusherhack/core/command/CommandData$ArgumentData
      // 0d5: dup
      // 0d6: astore 8
      // 0d8: dup
      // 0d9: ldc2_w 1352268135108342642
      // 0dc: lload 2
      // 0dd: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: astore 9
      // 0e4: ldc2_w 1351608510211446220
      // 0e7: lload 2
      // 0e8: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: istore 10
      // 0ef: aconst_null
      // 0f0: astore 11
      // 0f2: aload 4
      // 0f4: ifnonnull 3fd
      // 0f7: aload 6
      // 0f9: ldc2_w 1352164417535178159
      // 0fc: lload 2
      // 0fd: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w 1352325613932404006
      // 105: lload 2
      // 106: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessor; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aload 9
      // 10d: ldc2_w 1352525300794798040
      // 110: lload 2
      // 111: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/argument/parser/IArg; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: dup
      // 117: astore 5
      // 119: aload 4
      // 11b: ifnonnull 17f
      // 11e: ifnonnull 17d
      // 121: goto 12e
      // 124: ldc2_w 1352594098392445906
      // 127: lload 2
      // 128: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: new org/rusherhack/core/command/exceptions/UnknownArgumentTypeException
      // 131: dup
      // 132: sipush 17024
      // 135: ldc2_w 989890523333129667
      // 138: lload 2
      // 139: lxor
      // 13a: pop2
      // 13b: pop
      // 13c: ldc "Unknown argument type: \"%s\""
      // 13e: ldc2_w 1355039871059151285
      // 141: lload 2
      // 142: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: bipush 3
      // 148: bipush 1
      // 149: ishr
      // 14a: dup
      // 14b: dup
      // 14c: pop2
      // 14d: anewarray 4
      // 150: bipush 1
      // 151: dup
      // 152: pop2
      // 153: dup
      // 154: bipush 3
      // 155: bipush 3
      // 156: ixor
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: aload 9
      // 15c: ldc2_w 1351772513204042168
      // 15f: lload 2
      // 160: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aastore
      // 166: ldc2_w 1353077168723727655
      // 169: lload 2
      // 16a: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: invokespecial org/rusherhack/core/command/exceptions/UnknownArgumentTypeException.<init> (Ljava/lang/String;)V
      // 172: athrow
      // 173: ldc2_w 1352594098392445906
      // 176: lload 2
      // 177: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: aload 5
      // 17f: ldc2_w 1351693857801170646
      // 182: lload 2
      // 183: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: aload 4
      // 18a: ifnonnull 19e
      // 18d: ifeq 1e9
      // 190: goto 19d
      // 193: ldc2_w 1352594098392445906
      // 196: lload 2
      // 197: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: iload 0
      // 19e: aload 1
      // 19f: arraylength
      // 1a0: if_icmpge 1e9
      // 1a3: ldc "b"
      // 1a5: ldc2_w 1351368597640874352
      // 1a8: lload 2
      // 1a9: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: iload 0
      // 1af: aload 1
      // 1b0: dup_x1
      // 1b1: arraylength
      // 1b2: ldc2_w 1351542911634334710
      // 1b5: lload 2
      // 1b6: invokedynamic Þ (Ljava/lang/Object;IIJJ)[Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: checkcast [Ljava/lang/CharSequence;
      // 1be: ldc2_w 1351182809704302451
      // 1c1: lload 2
      // 1c2: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: astore 9
      // 1c9: aload 5
      // 1cb: aload 6
      // 1cd: ldc2_w 1352164417535178159
      // 1d0: lload 2
      // 1d1: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: aload 9
      // 1d8: ldc2_w 1352057270467445729
      // 1db: lload 2
      // 1dc: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: astore 11
      // 1e3: aload 1
      // 1e4: arraylength
      // 1e5: istore 0
      // 1e6: goto 313
      // 1e9: aload 1
      // 1ea: iload 0
      // 1eb: aaload
      // 1ec: astore 9
      // 1ee: aload 5
      // 1f0: aload 6
      // 1f2: ldc2_w 1352164417535178159
      // 1f5: lload 2
      // 1f6: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: aload 9
      // 1fd: ldc2_w 1352057270467445729
      // 200: lload 2
      // 201: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: astore 11
      // 208: iinc 0 1
      // 20b: goto 313
      // 20e: astore 5
      // 210: iload 10
      // 212: aload 4
      // 214: ifnonnull 28a
      // 217: ifeq 266
      // 21a: goto 227
      // 21d: ldc2_w 1352594098392445906
      // 220: lload 2
      // 221: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aload 5
      // 229: instanceof org/rusherhack/core/command/exceptions/ArgumentException
      // 22c: aload 4
      // 22e: ifnonnull 24f
      // 231: goto 23e
      // 234: ldc2_w 1352594098392445906
      // 237: lload 2
      // 238: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: ifeq 313
      // 241: goto 24e
      // 244: ldc2_w 1352594098392445906
      // 247: lload 2
      // 248: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: iload 0
      // 24f: aload 4
      // 251: ifnonnull 28a
      // 254: iload 12
      // 256: if_icmplt 313
      // 259: goto 266
      // 25c: ldc2_w 1352594098392445906
      // 25f: lload 2
      // 260: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: aload 5
      // 268: aload 4
      // 26a: ifnonnull 312
      // 26d: goto 27a
      // 270: ldc2_w 1352594098392445906
      // 273: lload 2
      // 274: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: instanceof java/lang/IndexOutOfBoundsException
      // 27d: goto 28a
      // 280: ldc2_w 1352594098392445906
      // 283: lload 2
      // 284: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: ifeq 310
      // 28d: new org/rusherhack/core/command/exceptions/BadSyntaxException
      // 290: dup
      // 291: sipush 10766
      // 294: ldc2_w 2822974354729573711
      // 297: lload 2
      // 298: lxor
      // 299: pop2
      // 29a: pop
      // 29b: ldc "Too few arguments (%s, expected %s)"
      // 29d: ldc2_w 1355039871059151285
      // 2a0: lload 2
      // 2a1: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: bipush 2
      // 2a7: bipush 1
      // 2a8: dup
      // 2a9: pop2
      // 2aa: anewarray 4
      // 2ad: bipush 1
      // 2ae: dup
      // 2af: pop2
      // 2b0: dup
      // 2b1: bipush 3
      // 2b2: bipush 4
      // 2b3: iand
      // 2b4: bipush 1
      // 2b5: dup
      // 2b6: pop2
      // 2b7: aload 1
      // 2b8: arraylength
      // 2b9: aload 6
      // 2bb: ldc2_w 1352746846568483061
      // 2be: lload 2
      // 2bf: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: iadd
      // 2c5: ldc2_w 1351473182420589955
      // 2c8: lload 2
      // 2c9: invokedynamic Þ (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: aastore
      // 2cf: dup
      // 2d0: bipush 2
      // 2d1: bipush 3
      // 2d2: ixor
      // 2d3: dup
      // 2d4: dup
      // 2d5: pop2
      // 2d6: iload 12
      // 2d8: aload 6
      // 2da: ldc2_w 1352746846568483061
      // 2dd: lload 2
      // 2de: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: iadd
      // 2e4: ldc2_w 1351473182420589955
      // 2e7: lload 2
      // 2e8: invokedynamic Þ (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: aastore
      // 2ee: ldc2_w 1353077168723727655
      // 2f1: lload 2
      // 2f2: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: aload 6
      // 2f9: ldc2_w 1352164417535178159
      // 2fc: lload 2
      // 2fd: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: invokespecial org/rusherhack/core/command/exceptions/BadSyntaxException.<init> (Ljava/lang/String;Lorg/rusherhack/core/command/processing/CommandProcessingSink;)V
      // 305: athrow
      // 306: ldc2_w 1352594098392445906
      // 309: lload 2
      // 30a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: athrow
      // 310: aload 5
      // 312: athrow
      // 313: aload 6
      // 315: ldc2_w 1351282738346240184
      // 318: lload 2
      // 319: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: aload 8
      // 320: iload 10
      // 322: ifeq 33d
      // 325: aload 11
      // 327: ldc2_w 1353279417590749346
      // 32a: lload 2
      // 32b: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: goto 33f
      // 333: ldc2_w 1352594098392445906
      // 336: lload 2
      // 337: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: athrow
      // 33d: aload 11
      // 33f: ldc2_w 1351292503008842969
      // 342: lload 2
      // 343: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: pop
      // 349: aload 7
      // 34b: goto 0bb
      // 34e: iload 0
      // 34f: aload 1
      // 350: arraylength
      // 351: if_icmpge 3fd
      // 354: new org/rusherhack/core/command/exceptions/BadSyntaxException
      // 357: dup
      // 358: sipush 20134
      // 35b: ldc2_w 7638547233350089190
      // 35e: lload 2
      // 35f: lxor
      // 360: pop2
      // 361: pop
      // 362: ldc "<enc:7dca6126>"
      // 364: ldc2_w 1351368597640874352
      // 367: lload 2
      // 368: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: bipush 2
      // 36e: bipush 1
      // 36f: dup
      // 370: pop2
      // 371: anewarray 4
      // 374: bipush 1
      // 375: dup
      // 376: pop2
      // 377: dup
      // 378: bipush 3
      // 379: bipush 3
      // 37a: ixor
      // 37b: bipush 1
      // 37c: dup
      // 37d: pop2
      // 37e: aload 1
      // 37f: arraylength
      // 380: aload 6
      // 382: ldc2_w 1352746846568483061
      // 385: lload 2
      // 386: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: iadd
      // 38c: ldc2_w 1351473182420589955
      // 38f: lload 2
      // 390: invokedynamic Þ (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: aastore
      // 396: dup
      // 397: bipush 5
      // 398: bipush 2
      // 399: ishr
      // 39a: dup
      // 39b: dup
      // 39c: pop2
      // 39d: iload 12
      // 39f: aload 6
      // 3a1: ldc2_w 1352746846568483061
      // 3a4: lload 2
      // 3a5: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: iadd
      // 3ab: ldc2_w 1351473182420589955
      // 3ae: lload 2
      // 3af: invokedynamic Þ (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: aastore
      // 3b5: ldc2_w 1353077168723727655
      // 3b8: lload 2
      // 3b9: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: aload 6
      // 3c0: ldc2_w 1352164417535178159
      // 3c3: lload 2
      // 3c4: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: invokespecial org/rusherhack/core/command/exceptions/BadSyntaxException.<init> (Ljava/lang/String;Lorg/rusherhack/core/command/processing/CommandProcessingSink;)V
      // 3cc: athrow
      // 3cd: ldc2_w 1352594098392445906
      // 3d0: lload 2
      // 3d1: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: athrow
      // 3d7: astore 12
      // 3d9: aload 6
      // 3db: aload 12
      // 3dd: dup_x1
      // 3de: dup_x2
      // 3df: ldc2_w 1352386588999057738
      // 3e2: lload 2
      // 3e3: invokedynamic f (Ljava/lang/Object;Lorg/rusherhack/core/command/exceptions/CommandException;JJ)V bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: aload 6
      // 3ea: ldc2_w 1352164417535178159
      // 3ed: lload 2
      // 3ee: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc2_w 1351961035631776498
      // 3f6: lload 2
      // 3f7: invokedynamic O (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: athrow
      // 3fd: return
   }

   public CommandProcessingSink$MethodProcessor(CommandProcessingSink var1, CommandData var2, CommandData$MethodData var3) {
      long var4 = a ^ 21420392316850L;
      long var10000 = -4567958709104008956L;
      Setting[] var6 = CommandProcessingSink.ճ();
      CommandData var13 = var2;
      int var10001 = 5 >> 3;
      this.this$0 = var1;
      super();
      this.ϰ = new LinkedHashMap<>();
      long var10008 = -4568724207844502762L;
      this.Õ = null;
      this.Ư = var2;
      this.ӓ = var3;
      boolean var10003 = true;
      int var10 = var10001;
      CommandData var9 = var2;

      while (true) {
         label21: {
            try {
               long var15 = -4568464174218610841L;
               if (var13.getParent() != null) {
                  if (var6 != null) {
                     break;
                  }
                  break label21;
               }
            } catch (IndexOutOfBoundsException var7) {
               long var14 = -4568509504739516018L;
               throw a(var7);
            }

            this.ʪ = var10;
            break;
         }

         long var16 = -4568464174218610841L;
         var13 = var9.getParent();
         var10++;
         var9 = var13;
      }
   }

   public LinkedHashMap<CommandData$ArgumentData, Object> getParsedArguments() {
      long var1 = a ^ 48899301097443L;
      long var10001 = -9165526067226592587L;
      return this.ϰ;
   }

   public CommandProcessingSink$ProcessedCommand processed() {
      long var1 = a ^ 43215259510094L;
      long var10004 = 1904724854120461650L;
      var10004 = 1904614627789575941L;
      long var10005 = 1900670426391617560L;
      return new CommandProcessingSink$ProcessedCommand(this.Ư, this.ӓ, this.ϰ);
   }

   public int getBaseDepth() {
      long var1 = a ^ 2419044864231L;
      long var10001 = 8056087317294085628L;
      return this.ʪ;
   }

   public CommandException getError() {
      long var1 = a ^ 71311489956579L;
      long var10001 = -4194555312219728313L;
      return this.Õ;
   }

   public CommandData$MethodData getMethodData() {
      long var1 = a ^ 21266594591518L;
      long var10001 = -3729340083731906219L;
      return this.ӓ;
   }

   public CommandData getCommandData() {
      long var1 = a ^ 46690466553582L;
      long var10001 = 7047847625049526002L;
      return this.Ư;
   }

   static {
      a();
      long var0 = a ^ 83148461055848L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "ûRå[1.Cõ:\u009eZ¨=¬\u001e{¥þ0¨n\u009aÎu¡9\u0090\u007fë\u0012ë\u009cÄ¥\u0014\u0005p\nÐ«j¬Þ\u0089ò\u008d¢{\u00992N\u0014r¡u\u008bHA\u0007k|þ\u0084Ñ\u009b\u008a°ô¥\u0085\u000e\u007f\u0095xc\u009dæQJ\u0017yÞör\fT}³\u0010xa5´ÑWê{ËBa\tò\"\u0094íK¢Î\u001b\u0012ÓÎj ÜI¨èuAï-E\u0018R\bêX\u00178iÓíÇ#¯\u0014\u0010XD.\u0010l8\u0000»}Ñ8P\u0018\u008bE(øâÝ£\u001d\u0087ÉØøÏÆ»Ï\u0084\u0006WÅ\u0094%û\u008f>ý%ñ³\u007fÚþ_t\u0006";
      int var8 = "ûRå[1.Cõ:\u009eZ¨=¬\u001e{¥þ0¨n\u009aÎu¡9\u0090\u007fë\u0012ë\u009cÄ¥\u0014\u0005p\nÐ«j¬Þ\u0089ò\u008d¢{\u00992N\u0014r¡u\u008bHA\u0007k|þ\u0084Ñ\u009b\u008a°ô¥\u0085\u000e\u007f\u0095xc\u009dæQJ\u0017yÞör\fT}³\u0010xa5´ÑWê{ËBa\tò\"\u0094íK¢Î\u001b\u0012ÓÎj ÜI¨èuAï-E\u0018R\bêX\u00178iÓíÇ#¯\u0014\u0010XD.\u0010l8\u0000»}Ñ8P\u0018\u008bE(øâÝ£\u001d\u0087ÉØøÏÆ»Ï\u0084\u0006WÅ\u0094%û\u008f>ý%ñ³\u007fÚþ_t\u0006"
         .length();
      char var5 = '8';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9608;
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
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor", var10);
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
         throw new RuntimeException(
            "org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor" + " : " + var1 + " : " + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 27;
               case 2 -> 39;
               case 3 -> 34;
               case 4 -> 61;
               case 5 -> 37;
               case 6 -> 30;
               case 7 -> 42;
               case 8 -> 44;
               case 9 -> 26;
               case 10 -> 62;
               case 11 -> 5;
               case 12 -> 28;
               case 13 -> 31;
               case 14 -> 56;
               case 15 -> 6;
               case 16 -> 46;
               case 17 -> 23;
               case 18 -> 48;
               case 19 -> 38;
               case 20 -> 10;
               case 21 -> 22;
               case 22 -> 43;
               case 23 -> 32;
               case 24 -> 59;
               case 25 -> 15;
               case 26 -> 47;
               case 27 -> 36;
               case 28 -> 9;
               case 29 -> 57;
               case 30 -> 51;
               case 31 -> 14;
               case 32 -> 60;
               case 33 -> 8;
               case 34 -> 45;
               case 35 -> 0;
               case 36 -> 3;
               case 37 -> 35;
               case 38 -> 54;
               case 39 -> 24;
               case 40 -> 19;
               case 41 -> 52;
               case 42 -> 63;
               case 43 -> 1;
               case 44 -> 50;
               case 45 -> 21;
               case 46 -> 33;
               case 47 -> 55;
               case 48 -> 13;
               case 49 -> 18;
               case 50 -> 7;
               case 51 -> 49;
               case 52 -> 16;
               case 53 -> 58;
               case 54 -> 25;
               case 55 -> 40;
               case 56 -> 53;
               case 57 -> 20;
               case 58 -> 41;
               case 59 -> 29;
               case 60 -> 2;
               case 61 -> 11;
               case 62 -> 17;
               default -> 12;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = ":C\u0011\u007fS`&Y\u0013#It6ZX2Ng0\u001f\u0015>Lx4_\u0012\u007fQg:R\u0013\"R|;VX\u0012Nx8P\u00185qg:R\u0013\"R|;V%8O~q|\u0013%Iz1a\u0004>Bp&B\u0019#";
      e[1] = "\u0000C\fp\u001f`\u001cY\u000e,\u0005t\fZE=\u0002g\n\u001f\b1\u0000x\u000e_\u000fp.z\u0002\\\n0\tQ\u000eE\n";
      e[2] = "r/\u0019El^n5\u001b\u0019vJ~6P\bqYxs\u001d\u0004sF|3\u001aE]Dp0\u001f\u0005zo|)\u001fOSNi5\u0011\u000fZJi<";
      e[3] = "O^\u0006G\u001d>SD\u0004\u001b\u0007*CGO\n\u00009E\u0002\u0002\u0006\u0002&AB\u0005G\n3CI\u0011\u001d\u0006$N_O*\u0000&MM\u000f\r*3CI\u0011\u001d\u0006$N";
      e[4] = int.class;
      f[4] = "java/lang/Integer";
      e[5] = ",~0(V\u00100d2tL\u0004 gyeK\u0017&\"4iI\b\"b3(T\u0017,o2uW\f-kyEK\b.m9bt\u0017,o2uW\f-k\u0004oJ\u000e";
      e[6] = "K8\u001e}\u001b\"b\u0001\u0002g\u0019~x\u0015\u0012dRo\u007f\u0006\u0014!\u000fid\u0000\u0018a\u001b\"C\u0011\u0005{\u0015bwO";
      e[7] = "7kZ/p1<dK`\u001b%>o\\:723";
      e[8] = "\u001drh\u0010oD\u0003zr_\rX\u0019x{\u0015\tP\u0004{S\u00101";
      e[9] = "\u0019\u001eH\u001d\\n\u0005\u0004JAFz\u0015\u0007\u0001PAi\u0013BZGGw\u0005B\u007fRGi";
      e[10] = "h(a\u001cr\"c'pS\u000f:p y\u001a";
      e[11] = "[\u0015=x mP\u001a,7GoE\u0011,||";
      e[12] = "&\n%h,5:\u0010'46!*\u0013l%2),\u00166h7-9\u0014lώ";
      e[13] = "i|1;-Zuf3g7Neexv0]c 5z2Bg`2;\u001c@kc7{;kgz71\u001e]a{;p1[Bo\"t";
      e[14] = boolean.class;
      f[14] = "java/lang/Boolean";
      e[15] = "\u0015J\u0017eB\u0016\u000bB\r*-\u0011\rJ\u0018w";
      e[16] = "?Fo'BfJfd(S)+ho#Ws_";
      e[17] = ")^R\"x\u001d\\~Y-iR=pR&m\bI";
      e[18] = "dZxr$+oUi=I/oI]v{2kUmv";
      e[19] = "\u001eP\u001c\r9xkp\u0017\u0002(7\u0006t\u0017\u001e\u001c|4i\u0013\u0002,|~";
      e[20] = "1R6\r\u0002\u001e/Z,Be\u001f>A!\u0018C\u0019";
      e[21] = "4/3^'*? \"\u0011F$4+&K";
      e[22] = "h>]}.2t$_!4&d'\u0014035bbY<1*f\"^}=5`9W623)<[!/\"ubs\u0012. ";
      e[23] = void.class;
      f[23] = "java/lang/Void";
      e[24] = "\u000f\u001c6b\u0003R\u0011\u0014,-aN\u0016\t";
      e[25] = "}\u0002XMd]v\rI\u0002\t]v\u0010]";
      e[26] = "\u001f{e\u001f,\u0018\u0003agC6\f\u0013b,R1\u001f\u0015'a^3\u0000\u0011gf\u001f.\u001f\u001fjgB-\u0004\u001en,r1\u0000\u001dhlU\u000e\u001f\u001fjgB-\u0002\u0002";
      e[27] = "d\"cp\u001fi\u0011\u0002h\u007f\u000e&p\fct\n|\u0004";
      e[28] = "\u0007$A9\u00011\u0019,[v`4\u0019,X6N(";
      e[29] = "\u001bq3pN\u0007\u001av(r%W%0,qH\u0000To$:Z{\u001a`8g^\nEhsu%";
      e[30] = "abS{.@|k\u0002EǤ 9o\u0014\";L;4Tu";
      e[31] = "\u0012x\u0010^\u0017,\u000fqA`ҡLJ8R\u001d\u0004%\u001d6S\u000f";
      e[32] = "/|A\n6Buw\u0005\u0007\u000bYv#\u0006\u0007LI\u001f}\n\bq\u001f\u007fxK\u00147'/|A\n6Buw\u0005\u0007\u000b";
      e[33] = "\u007f\u0002\u00153@K4\u0012Z< ZOCK(MY>\u001cCc_\"p\u0013_>[S/\u001b\u0014, ";
      e[34] = "Y\u0016C,:0V\u001c\flZ&\u0010\u0003\u0012r<(\f\u007fBkg\"\t\u0003\fed$h";
      e[35] = "t`\"\u0003`[q#uQXNzc=t6\u007ft}#^XDlatLe\u0019a%53bT\u007fatSg\u0015c'L\t)Gg#,\fh[!\u001b-B\"\u001db&pOf\\\u001d";
      e[36] = "\u0006\fF_VMY\u0004\rM-^^\u0002[2A\u0005^\u001b\u0002\f\u0016\u0001R\u0018=^V@\u0000RR@O\f@c\u0002]VQB\u0012]U\u001dC9";
      e[37] = "`DXtQxgE\u0000t(raE\u001c\tEh5\n\u0006wD+5\u0005`";
      e[38] = ")T2i\u001fOk\u0015={q\riW]n\rL+M#oNL$+0\u007fHJrU1<HE\u0014F!:N\u0013jGb:Au";
      e[39] = "\u001b<\tO>0\u00065XqΫPGr^\u001b=j\u00053Q\t";
      e[40] = "\u001d\u0019\u0007343JY\r7\fz\u001a\u001dGf\f>H\u0015^;1~\b\u001f_\u000b3m\b\nGzleC\u0018<fp;L\u0001Bg3;Cg";
      e[41] = "HE)N08J\u001a!PZ~\u001f\u0002\u000eT<y\u001f\u000e93f>\u0000\u001cu\u000e&~\n\u001dE\\>>\u0017\u0004,^;g\u001b~";
      e[42] = "G'\u001aRH-Z.KlY-Gm\u000eT%q\u001dd@\\\u00181]nA";
      e[43] = "D3\t\u0011Z&[=\u0001\u0016j6X`\u0002\u0002\u00160^\r\u0014\u001aR*]a\u0013\u001b\n*$";
      e[44] = "}}\u001aZG?bw\u001d^9+po?K\\)\u001d,\u0016YT?ls\u001e\u0012FD";
      e[45] = "Ds`5b@\u00133j1Z\u001aCu'p \u001cp`>d;\u0017Kk4\rk\u000f\u0017n:q%\u0001\u0014h[";
      e[46] = "EXlI=\u0002BY4ID\u000e@R\u0012Y4\u0012)\u0018*\t'\u000fUV$\n!n";
      e[47] = "y\u0018O\u007f!:.\u0016Nm_::\u0006Hg25<\u00125ba\":YD}o*=i";
      e[48] = "tP\b0[\u007fiYY\u000e_\u001f)\u0011QiO!v\u001b@t6#e\u0000Ww\b|o\u0011J\u000e";
      e[49] = "@}t7;UFt{jD\u0004LfP +\u0016Dw\u007f&\u001c\u0002[at D\u000bOya$?\u0014E~eZ*\u0015\u001a\"!k}U\u0010&\u0019";
      e[50] = "o\u0013V$QTr\u001a\u0007\u001aʞ44S\f`\u0004T1\u0012\u0010&";
      e[51] = "ai P6-c2`\u0007N.5)\u0007^4,>)_\u000er>?-3\f)~hU";
      e[52] = "Ma#5Ex\r!)4u.\u0016?4>\u0013)) 6<\u0018>\n=+W\u0014\"\u001c7.i\u0012+\u0013j";
      e[53] = "^7\u001f7piQ=Pw\u0010d\u001e&B\u000epv\f&Quo|\u000b\"/";
      e[54] = "D$-\u0011kN\u0006e\"\u0003\u0005\u001f\u001d6+\u0001\u0005\u001b\u001d`'\u0001l\u0019\u00189+{";
      e[55] = "\u001e\u0011\u007f\u0006p\u0019\u0003\u0018.8ÀyE\u001b+EwDGD#[";
      e[56] = "NN\u001d3\u0005>\u000e\u000e\u001725ոrIP0Jn\u0013\u0018Wm\t\u0003";
      e[57] = "V6V0/B\t>\u001d\"T]\u000e#H4(3V6V0/B\t>\u001d\"TR\u0018#\u0015\"i\u000f\u0015gT]k\\\u00124V,4TY&-";
      e[58] = "2\u0000t,\u0005P.\u0002rfjV>(r:\u000eX:\nb^\u0007MiQi \u0006\u000ei^\u000f<\u0004J\"\u0001n \u0006Lhn";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(1503746625720284L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1503746625720284L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(1503746625720284L, 0L);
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
         if (var8 != 239 && var8 != 'f' && var8 != 'b' && var8 != 'v') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            "org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor" + " : " + var1 + " : " + var2.toString(), var5
         );
      }
   }
}
