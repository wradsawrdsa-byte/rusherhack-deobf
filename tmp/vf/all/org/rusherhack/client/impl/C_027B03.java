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
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.local.LocalAccess;

public final class C_027B03 implements ICommandDispatcher<class_2561> {
   private final CommandManager У;
   public static final class_2583 ф;
   private static final long a = C_D10D50.a(7288393682111023918L, -2771845867997877775L, MethodHandles.lookup().lookupClass()).a(5250366089128L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[103];
   private static final String[] i = new String[103];

   public class_2561 Ů(ICommandSource param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_027B03.a J
      // 003: ldc2_w 56741756953970
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -584341572422965420
      // 00b: lload 3
      // 00c: invokedynamic Ê (JJ)[I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc2_w -584788031600046347
      // 01b: lload 3
      // 01c: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ifeq 04b
      // 024: new org/rusherhack/core/command/exceptions/UnknownCommandException
      // 027: dup
      // 028: sipush 486
      // 02b: ldc2_w 6554076027328449034
      // 02e: lload 3
      // 02f: lxor
      // 030: pop2
      // 031: pop
      // 032: ldc "Empty command"
      // 034: ldc2_w -576967774200983336
      // 037: lload 3
      // 038: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: invokespecial org/rusherhack/core/command/exceptions/UnknownCommandException.<init> (Ljava/lang/String;)V
      // 040: athrow
      // 041: ldc2_w -583219802675211607
      // 044: lload 3
      // 045: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 2
      // 04c: ldc2_w -585451472505361724
      // 04f: lload 3
      // 050: invokedynamic c (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w -582436979411693645
      // 058: lload 3
      // 059: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessor; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 2
      // 05f: ldc2_w -585451472505361724
      // 062: lload 3
      // 063: invokedynamic c (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 0
      // 069: ldc2_w -584893954067838291
      // 06c: lload 3
      // 06d: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: astore 6
      // 074: aload 1
      // 075: aload 6
      // 077: ldc2_w -576758360762538051
      // 07a: lload 3
      // 07b: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -576869333053116587
      // 083: lload 3
      // 084: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifne 0b3
      // 08c: new org/rusherhack/core/command/exceptions/ValidationException
      // 08f: dup
      // 090: sipush 29925
      // 093: ldc2_w 7724756327984119555
      // 096: lload 3
      // 097: lxor
      // 098: pop2
      // 099: pop
      // 09a: ldc "You do not have permission to execute this command"
      // 09c: ldc2_w -576741623379724920
      // 09f: lload 3
      // 0a0: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 0a8: athrow
      // 0a9: ldc2_w -583219802675211607
      // 0ac: lload 3
      // 0ad: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 6
      // 0b5: bipush 3
      // 0b6: bipush 2
      // 0b7: ishr
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: ldc2_w -585379125076480319
      // 0be: lload 3
      // 0bf: invokedynamic b (Ljava/lang/Object;ZJJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink$ProcessedCommand; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: dup
      // 0c5: astore 1
      // 0c6: aload 5
      // 0c8: ifnonnull 101
      // 0cb: ifnonnull 100
      // 0ce: goto 0db
      // 0d1: ldc2_w -583219802675211607
      // 0d4: lload 3
      // 0d5: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: new org/rusherhack/core/command/exceptions/UnknownCommandException
      // 0de: dup
      // 0df: aload 0
      // 0e0: sipush 17288
      // 0e3: ldc2_w 3513766958287685733
      // 0e6: lload 3
      // 0e7: lxor
      // 0e8: pop2
      // 0e9: pop
      // 0ea: ldc "Unknown command: "
      // 0ec: swap
      // 0ed: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0f2: invokespecial org/rusherhack/core/command/exceptions/UnknownCommandException.<init> (Ljava/lang/String;)V
      // 0f5: athrow
      // 0f6: ldc2_w -583219802675211607
      // 0f9: lload 3
      // 0fa: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 1
      // 101: dup
      // 102: dup_x1
      // 103: ldc2_w -585106016169009889
      // 106: lload 3
      // 107: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: astore 1
      // 10d: ldc2_w -582644784706210414
      // 110: lload 3
      // 111: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData$MethodData; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w -582238092252301392
      // 119: lload 3
      // 11a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/reflect/Method; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: astore 0
      // 120: ldc2_w -584540576234387430
      // 123: lload 3
      // 124: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: astore 6
      // 12b: aload 0
      // 12c: ldc2_w -583558587984255071
      // 12f: lload 3
      // 130: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc java/lang/String
      // 137: ldc2_w -578502827141701895
      // 13a: lload 3
      // 13b: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 5
      // 142: ifnonnull 1cd
      // 145: ifeq 1a6
      // 148: goto 155
      // 14b: ldc2_w -583219802675211607
      // 14e: lload 3
      // 14f: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: aload 1
      // 157: ldc2_w -582226957249193930
      // 15a: lload 3
      // 15b: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/AbstractCommand; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 6
      // 162: ldc2_w -577428808450319050
      // 165: lload 3
      // 166: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w -584035860418241134
      // 16e: lload 3
      // 16f: invokedynamic b (Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ldc2_w -576593261167777429
      // 177: lload 3
      // 178: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: checkcast java/lang/String
      // 180: dup
      // 181: astore 7
      // 183: aload 5
      // 185: ifnonnull 19c
      // 188: ifnonnull 19a
      // 18b: goto 198
      // 18e: ldc2_w -583219802675211607
      // 191: lload 3
      // 192: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aconst_null
      // 199: areturn
      // 19a: aload 7
      // 19c: ldc2_w -583719797601697390
      // 19f: lload 3
      // 1a0: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: areturn
      // 1a6: aload 0
      // 1a7: ldc2_w -583558587984255071
      // 1aa: lload 3
      // 1ab: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 5
      // 1b2: ifnonnull 224
      // 1b5: ldc net/minecraft/class_2561
      // 1b7: ldc2_w -578502827141701895
      // 1ba: lload 3
      // 1bb: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: goto 1cd
      // 1c3: ldc2_w -583219802675211607
      // 1c6: lload 3
      // 1c7: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: ifeq 1fc
      // 1d0: aload 0
      // 1d1: aload 1
      // 1d2: ldc2_w -582226957249193930
      // 1d5: lload 3
      // 1d6: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/AbstractCommand; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 6
      // 1dd: ldc2_w -577428808450319050
      // 1e0: lload 3
      // 1e1: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc2_w -584035860418241134
      // 1e9: lload 3
      // 1ea: invokedynamic b (Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w -576593261167777429
      // 1f2: lload 3
      // 1f3: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: checkcast net/minecraft/class_2561
      // 1fb: areturn
      // 1fc: aload 0
      // 1fd: aload 1
      // 1fe: ldc2_w -582226957249193930
      // 201: lload 3
      // 202: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/AbstractCommand; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 6
      // 209: ldc2_w -577428808450319050
      // 20c: lload 3
      // 20d: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w -584035860418241134
      // 215: lload 3
      // 216: invokedynamic b (Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w -576593261167777429
      // 21e: lload 3
      // 21f: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: pop
      // 225: aconst_null
      // 226: areturn
      // 227: astore 7
      // 229: aload 7
      // 22b: ldc2_w -582139220830350052
      // 22e: lload 3
      // 22f: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: dup
      // 235: astore 1
      // 236: aload 5
      // 238: ifnonnull 25c
      // 23b: instanceof org/rusherhack/core/command/exceptions/CommandException
      // 23e: ifeq 260
      // 241: goto 24e
      // 244: ldc2_w -583219802675211607
      // 247: lload 3
      // 248: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: aload 1
      // 24f: goto 25c
      // 252: ldc2_w -583219802675211607
      // 255: lload 3
      // 256: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: checkcast org/rusherhack/core/command/exceptions/CommandException
      // 25f: athrow
      // 260: new org/rusherhack/core/command/exceptions/DispatchException
      // 263: dup
      // 264: sipush 20198
      // 267: ldc2_w 1095384469984609538
      // 26a: lload 3
      // 26b: lxor
      // 26c: pop2
      // 26d: pop
      // 26e: ldc "Failed to dispatch command"
      // 270: ldc2_w -576967774200983336
      // 273: lload 3
      // 274: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: aload 7
      // 27b: invokespecial org/rusherhack/core/command/exceptions/DispatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 27e: athrow
   }

   static {
      long var20 = a ^ 120580535802129L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[15];
      int var16 = 0;
      String var15 = "\u0096^Êqg&³\u0086\u0080\u0011\rO\u0087\rÙclù»¹L\u0015µ\t\u008e*û4\u001c#¹\u0097q.ÈµÖ\u0092\u0094\u0093Ü8¤CXZ)LBúþ\u0098ö\u009dï±8&ñ¶@uî¶+øà+eð\u0016Ê\u009eE»Yº{U\u0097¤û\u007f\u001a;-\r°\u009f}\u0097\u0016\u0098fmñÆ\nvô\u0011µêf\u0098&\u0089#²ëÜ8»`âë\u0083I\u0096Îõ¼dEÔ\u000fSZÞnÆ\u0099º¦\u009d\u0093aÇñ_\u0080\nô\u0017&BqF~\u0096\u008f\u0004a4ä²æåÁÆp\u0097`\u0085É¨\u0012´>[Ü(\u0014¡\u001a_¡\u0097\u0000ë\u0010Ó\u0002|v\u0002l\u00adû+\u001eòñ{§\u000eÐÛ\u0000K®Ñ¸\u008aY\b87#\u0093(á®\u0086ÍàP\u0015§\rÏ`¿¸07Þ\u0007\u000bÃ\u0090 þ\bNÎæ{n\tNOÚt\u009d>×Ø#dè\u0010sVÊ%Á\u0006\u0088¨5\u008fÒ\u0001%X\"\b\u0018\u0085Â7D\fl\u000f\u0080×\u0019X·m=\u001e\u008b\u001aR.\n\u0091\u008c[+\u0010ä\u0016\t©¾¦\u001b\u0084M|\u001eDiQó%\u0018k\u001fÉÿ\u0016D\u009eÂ\u0084(\u0091\u0000=±\u009aS\u0000«= ÎçÌv\u0018\u001cêî\u0017\u0011¾=ü~|+\u0004üúvp\u009a¬\u0099óÚÄ\u0088d0N¦\u0097Ö?§©¾xY\u0017£Ì°ÑóF?iÀÉÚ\u0087\u0004x\u0096§z1\u0095êrÆ³Ì©g\u00980u\u009d\u0083\":A\u0090ûý(<k\u009c´\u0014d\u009bp\u00adr\u0091Ät\u0096¬2Â\u0085³àº´à{x\u0005q7\u0084s\t\u0099Â¥Êiï\u0098,\u00ad ù»\u0015~c=I}è4~0¢\u0004Ë\u0080\u0086)*ð6ÍRf.ØS{ê\u0012f582w½¤\u0005$ô¬\u0091z¸\u0011P\u001bµä\u009cIL\u001c±\u009an|Yùô°æ#ò2\t4Ð\u008fÛg¥8ã\u008f³m\u0088dPQÓ´üÐ\u0097ÌX\u008c";
      int var17 = "\u0096^Êqg&³\u0086\u0080\u0011\rO\u0087\rÙclù»¹L\u0015µ\t\u008e*û4\u001c#¹\u0097q.ÈµÖ\u0092\u0094\u0093Ü8¤CXZ)LBúþ\u0098ö\u009dï±8&ñ¶@uî¶+øà+eð\u0016Ê\u009eE»Yº{U\u0097¤û\u007f\u001a;-\r°\u009f}\u0097\u0016\u0098fmñÆ\nvô\u0011µêf\u0098&\u0089#²ëÜ8»`âë\u0083I\u0096Îõ¼dEÔ\u000fSZÞnÆ\u0099º¦\u009d\u0093aÇñ_\u0080\nô\u0017&BqF~\u0096\u008f\u0004a4ä²æåÁÆp\u0097`\u0085É¨\u0012´>[Ü(\u0014¡\u001a_¡\u0097\u0000ë\u0010Ó\u0002|v\u0002l\u00adû+\u001eòñ{§\u000eÐÛ\u0000K®Ñ¸\u008aY\b87#\u0093(á®\u0086ÍàP\u0015§\rÏ`¿¸07Þ\u0007\u000bÃ\u0090 þ\bNÎæ{n\tNOÚt\u009d>×Ø#dè\u0010sVÊ%Á\u0006\u0088¨5\u008fÒ\u0001%X\"\b\u0018\u0085Â7D\fl\u000f\u0080×\u0019X·m=\u001e\u008b\u001aR.\n\u0091\u008c[+\u0010ä\u0016\t©¾¦\u001b\u0084M|\u001eDiQó%\u0018k\u001fÉÿ\u0016D\u009eÂ\u0084(\u0091\u0000=±\u009aS\u0000«= ÎçÌv\u0018\u001cêî\u0017\u0011¾=ü~|+\u0004üúvp\u009a¬\u0099óÚÄ\u0088d0N¦\u0097Ö?§©¾xY\u0017£Ì°ÑóF?iÀÉÚ\u0087\u0004x\u0096§z1\u0095êrÆ³Ì©g\u00980u\u009d\u0083\":A\u0090ûý(<k\u009c´\u0014d\u009bp\u00adr\u0091Ät\u0096¬2Â\u0085³àº´à{x\u0005q7\u0084s\t\u0099Â¥Êiï\u0098,\u00ad ù»\u0015~c=I}è4~0¢\u0004Ë\u0080\u0086)*ð6ÍRf.ØS{ê\u0012f582w½¤\u0005$ô¬\u0091z¸\u0011P\u001bµä\u009cIL\u001c±\u009an|Yùô°æ#ò2\t4Ð\u008fÛg¥8ã\u008f³m\u0088dPQÓ´üÐ\u0097ÌX\u008c"
         .length();
      char var14 = '8';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var35 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var35;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new String[15];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0011Á&-¬O\u0003V\u0003t¢ÐL¬ÚÅªÕ\u0015{s\u009a7\u0086";
                     int var5 = "\u0011Á&-¬O\u0003V\u0003t¢ÐL¬ÚÅªÕ\u0015{s\u009a7\u0086".length();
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
                        byte var41 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     long var27 = 5440909777710110837L;
                     long var33 = 5442376676000958551L;
                     long var39 = 5441069443286939956L;
                     ф = class_2583.field_24360.method_10977(class_124.field_1061);
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var35;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "'aàIùçKX.à\u0005´\u0082\u0000\u0012\u0015û!\u0017ìXøÒèø\u0010\u0019WvàºZãtV\u0099;\u0091fm w2ºEIÈ\u0093-\u0084\u0096\u009b\u0015\u001a½\u001d\u0003É\u001c.Xw74í\u009f+}Ì\u0014\u0090Ë\u0096ëb9@pit$é»÷\fú\tÊ¸{\u009d\u0093õzAAwíç,l|\u000e\u008f[\u0096\u0011æ\u0097`çO\u0003\u001cö\u009eiJ\u0097\u0012¦oiÂòq§Ú>\u0080~\u0094îªÔ¾³A\u0099H]È\r®s%wk\u0095ÞY\u0015è\u0013ÀÎq³Ø«\u0097\u0012\u0018\u008f_\u0096\u0005\u00ad×]\u0001ü´\u0015 ¬Hf¡\tª\u0087µ±GRÄ\u0002\u0091:ÀæK7\u001aÁ¨\u009d,ä\u0090";
                  var17 = "'aàIùçKX.à\u0005´\u0082\u0000\u0012\u0015û!\u0017ìXøÒèø\u0010\u0019WvàºZãtV\u0099;\u0091fm w2ºEIÈ\u0093-\u0084\u0096\u009b\u0015\u001a½\u001d\u0003É\u001c.Xw74í\u009f+}Ì\u0014\u0090Ë\u0096ëb9@pit$é»÷\fú\tÊ¸{\u009d\u0093õzAAwíç,l|\u000e\u008f[\u0096\u0011æ\u0097`çO\u0003\u001cö\u009eiJ\u0097\u0012¦oiÂòq§Ú>\u0080~\u0094îªÔ¾³A\u0099H]È\r®s%wk\u0095ÞY\u0015è\u0013ÀÎq³Ø«\u0097\u0012\u0018\u008f_\u0096\u0005\u00ad×]\u0001ü´\u0015 ¬Hf¡\tª\u0087µ±GRÄ\u0002\u0091:ÀæK7\u001aÁ¨\u009d,ä\u0090"
                     .length();
                  var14 = '(';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   public class_2561 Ɂ(ICommandSource param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_027B03.a J
      // 003: ldc2_w 104986084726518
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4296314681629256496
      // 00b: lload 3
      // 00c: invokedynamic Ê (JJ)[I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: aload 1
      // 019: aload 2
      // 01a: ldc2_w -4295060213156724340
      // 01d: lload 3
      // 01e: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: areturn
      // 024: astore 1
      // 025: aload 1
      // 026: ldc2_w -4288374785080588511
      // 029: lload 3
      // 02a: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 6
      // 031: ldc2_w -4295200271835096768
      // 034: lload 3
      // 035: invokedynamic c (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -4289237219843473780
      // 03d: lload 3
      // 03e: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: sipush 24895
      // 046: ldc2_w 2377419240701008217
      // 049: lload 3
      // 04a: lxor
      // 04b: pop2
      // 04c: pop
      // 04d: ldc_w " (Type "
      // 050: swap
      // 051: sipush 12449
      // 054: ldc2_w 772853205043464384
      // 057: lload 3
      // 058: lxor
      // 059: pop2
      // 05a: pop
      // 05b: ldc_w "help for a list of commands)"
      // 05e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 063: ldc2_w -4295773173370342890
      // 066: lload 3
      // 067: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: areturn
      // 06d: astore 1
      // 06e: aload 1
      // 06f: ldc2_w -4292106271573161575
      // 072: lload 3
      // 073: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -4295773173370342890
      // 07b: lload 3
      // 07c: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w -4289385892452114287
      // 084: lload 3
      // 085: invokedynamic ö (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ldc2_w -4295821947615617248
      // 08d: lload 3
      // 08e: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: areturn
      // 094: astore 1
      // 095: ldc2_w -4292432421535132188
      // 098: lload 3
      // 099: invokedynamic Ê (JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 1
      // 09f: ldc2_w -4289646980589607161
      // 0a2: lload 3
      // 0a3: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -4295773173370342890
      // 0ab: lload 3
      // 0ac: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w -4289385892452114287
      // 0b4: lload 3
      // 0b5: invokedynamic ö (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w -4295821947615617248
      // 0bd: lload 3
      // 0be: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w -4294376867480131610
      // 0c6: lload 3
      // 0c7: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: astore 9
      // 0ce: aload 1
      // 0cf: ldc2_w -4295636640570490491
      // 0d2: lload 3
      // 0d3: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dup
      // 0d9: astore 7
      // 0db: aload 5
      // 0dd: ifnonnull 0ff
      // 0e0: ifnonnull 0fd
      // 0e3: goto 0f0
      // 0e6: ldc2_w -4295430958361927379
      // 0e9: lload 3
      // 0ea: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 9
      // 0f2: areturn
      // 0f3: ldc2_w -4295430958361927379
      // 0f6: lload 3
      // 0f7: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 7
      // 0ff: dup
      // 100: ldc2_w -4296183787799611587
      // 103: lload 3
      // 104: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: bipush 3
      // 10a: bipush 2
      // 10b: ishr
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: ldc2_w -4295345910560453817
      // 112: lload 3
      // 113: invokedynamic Ê (Ljava/lang/Object;ZJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: astore 8
      // 11a: ldc2_w -4295901575591570642
      // 11d: lload 3
      // 11e: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: dup
      // 124: astore 0
      // 125: aload 5
      // 127: ifnonnull 153
      // 12a: ifnonnull 152
      // 12d: goto 13a
      // 130: ldc2_w -4295430958361927379
      // 133: lload 3
      // 134: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 8
      // 13c: ldc2_w -4289063838266246092
      // 13f: lload 3
      // 140: invokedynamic b (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: goto 177
      // 148: ldc2_w -4295430958361927379
      // 14b: lload 3
      // 14c: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: aload 0
      // 153: ldc2_w -4295531911039538099
      // 156: lload 3
      // 157: invokedynamic b (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 0
      // 15d: ldc2_w -4289527794154743910
      // 160: lload 3
      // 161: invokedynamic b (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w -4296239999471567992
      // 169: lload 3
      // 16a: invokedynamic b (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: iadd
      // 170: bipush 3
      // 171: bipush 1
      // 172: ishr
      // 173: dup
      // 174: dup
      // 175: pop2
      // 176: iadd
      // 177: istore 10
      // 179: aload 9
      // 17b: sipush 26997
      // 17e: ldc2_w 3152481588025463056
      // 181: lload 3
      // 182: lxor
      // 183: pop2
      // 184: pop
      // 185: ldc_w "\\n\\nINPUT: "
      // 188: ldc2_w -4288715007529990644
      // 18b: lload 3
      // 18c: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w -4288831541812725024
      // 194: lload 3
      // 195: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: bipush 3
      // 19b: bipush 4
      // 19c: iand
      // 19d: bipush 1
      // 19e: dup
      // 19f: pop2
      // 1a0: istore 0
      // 1a1: pop
      // 1a2: iload 0
      // 1a3: iload 10
      // 1a5: if_icmpgt 273
      // 1a8: sipush 5407
      // 1ab: ldc2_w 5348634852950994293
      // 1ae: lload 3
      // 1af: lxor
      // 1b0: pop2
      // 1b1: pop
      // 1b2: ldc_w "[missing argument]"
      // 1b5: ldc2_w -4289012078998838436
      // 1b8: lload 3
      // 1b9: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: astore 11
      // 1c0: aload 8
      // 1c2: iload 0
      // 1c3: ldc2_w -4294293872691695182
      // 1c6: lload 3
      // 1c7: invokedynamic b (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: checkcast java/lang/String
      // 1cf: astore 11
      // 1d1: iload 0
      // 1d2: aload 5
      // 1d4: ifnonnull 27d
      // 1d7: goto 1e7
      // 1da: ldc2_w -4295430958361927379
      // 1dd: lload 3
      // 1de: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: astore 12
      // 1e6: iload 0
      // 1e7: iload 10
      // 1e9: if_icmpne 23c
      // 1ec: aload 9
      // 1ee: aload 11
      // 1f0: ldc2_w -4295773173370342890
      // 1f3: lload 3
      // 1f4: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w -4289385892452114287
      // 1fc: lload 3
      // 1fd: invokedynamic ö (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w -4295821947615617248
      // 205: lload 3
      // 206: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w -4294376867480131610
      // 20e: lload 3
      // 20f: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc_w "\u001d"
      // 217: ldc2_w -4288715007529990644
      // 21a: lload 3
      // 21b: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w -4288831541812725024
      // 223: lload 3
      // 224: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: pop
      // 22a: aload 5
      // 22c: ifnull 26c
      // 22f: goto 23c
      // 232: ldc2_w -4295430958361927379
      // 235: lload 3
      // 236: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: athrow
      // 23c: aload 9
      // 23e: aload 11
      // 240: ldc2_w -4288831541812725024
      // 243: lload 3
      // 244: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc_w "a"
      // 24c: ldc2_w -4289012078998838436
      // 24f: lload 3
      // 250: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ldc2_w -4288831541812725024
      // 258: lload 3
      // 259: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: pop
      // 25f: goto 26c
      // 262: ldc2_w -4295430958361927379
      // 265: lload 3
      // 266: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: athrow
      // 26c: iinc 0 1
      // 26f: iload 0
      // 270: goto 1a3
      // 273: aload 1
      // 274: ldc2_w -4289320170420112282
      // 277: lload 3
      // 278: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: ifeq 4b5
      // 280: aload 9
      // 282: sipush 3756
      // 285: ldc2_w 3861527200401815240
      // 288: lload 3
      // 289: lxor
      // 28a: pop2
      // 28b: pop
      // 28c: ldc_w "\\n\\n"
      // 28f: ldc2_w -4288715007529990644
      // 292: lload 3
      // 293: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: ldc2_w -4288831541812725024
      // 29b: lload 3
      // 29c: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: aload 9
      // 2a3: sipush 255
      // 2a6: ldc2_w 6091723229992679576
      // 2a9: lload 3
      // 2aa: lxor
      // 2ab: pop2
      // 2ac: pop
      // 2ad: ldc_w "USAGE:    "
      // 2b0: ldc2_w -4289012078998838436
      // 2b3: lload 3
      // 2b4: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ldc2_w -4288831541812725024
      // 2bc: lload 3
      // 2bd: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: aload 7
      // 2c4: ldc2_w -4288942301322013639
      // 2c7: lload 3
      // 2c8: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: bipush 1
      // 2ce: dup
      // 2cf: pop2
      // 2d0: bipush 1
      // 2d1: dup
      // 2d2: pop2
      // 2d3: bipush 4
      // 2d4: bipush 5
      // 2d5: ixor
      // 2d6: dup
      // 2d7: dup_x1
      // 2d8: dup_x2
      // 2d9: dup
      // 2da: pop2
      // 2db: ldc2_w -4294225368679220770
      // 2de: lload 3
      // 2df: invokedynamic Ê (Ljava/lang/Object;ZZIJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: astore 0
      // 2e5: new java/util/StringJoiner
      // 2e8: dup
      // 2e9: ldc_w "7"
      // 2ec: ldc2_w -4288715007529990644
      // 2ef: lload 3
      // 2f0: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 2f8: astore 11
      // 2fa: pop2
      // 2fb: sipush 32365
      // 2fe: aload 0
      // 2ff: aload 11
      // 301: dup
      // 302: ldc2_w -4295130563091479409
      // 305: lload 3
      // 306: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: pop
      // 30c: invokedynamic accept (Ljava/util/StringJoiner;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;, (Ljava/lang/String;)V ]
      // 311: ldc2_w -4289568487177082392
      // 314: lload 3
      // 315: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ldc2_w 5581685235078891008
      // 31d: lload 3
      // 31e: lxor
      // 31f: pop2
      // 320: pop
      // 321: ldc_w "<enc:3b3d7eb6>"
      // 324: ldc2_w -4289012078998838436
      // 327: lload 3
      // 328: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: ldc2_w -4295773173370342890
      // 330: lload 3
      // 331: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: ldc2_w -4289385892452114287
      // 339: lload 3
      // 33a: invokedynamic ö (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: new net/minecraft/class_2558$class_10609
      // 342: dup
      // 343: aload 11
      // 345: ldc2_w -4294790931853812315
      // 348: lload 3
      // 349: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: sipush 31524
      // 351: ldc2_w 8554070123129996103
      // 354: lload 3
      // 355: lxor
      // 356: pop2
      // 357: pop
      // 358: ldc_w "rusherhack.chat:"
      // 35b: swap
      // 35c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 361: invokespecial net/minecraft/class_2558$class_10609.<init> (Ljava/lang/String;)V
      // 364: ldc2_w -4288641210334322539
      // 367: lload 3
      // 368: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: ldc2_w -4295821947615617248
      // 370: lload 3
      // 371: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: astore 12
      // 378: aload 0
      // 379: ldc2_w -4289063838266246092
      // 37c: lload 3
      // 37d: invokedynamic b (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: sipush 26312
      // 385: ldc2_w 2952677524065361149
      // 388: lload 3
      // 389: lxor
      // 38a: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_027B03.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: bipush 1
      // 390: dup
      // 391: pop2
      // 392: aload 5
      // 394: ifnonnull 3bc
      // 397: if_icmple 3ba
      // 39a: goto 3a7
      // 39d: ldc2_w -4295430958361927379
      // 3a0: lload 3
      // 3a1: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: athrow
      // 3a7: bipush 5
      // 3a8: bipush 2
      // 3a9: ishr
      // 3aa: dup
      // 3ab: dup
      // 3ac: pop2
      // 3ad: goto 3be
      // 3b0: ldc2_w -4295430958361927379
      // 3b3: lload 3
      // 3b4: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: athrow
      // 3ba: bipush 0
      // 3bb: bipush 1
      // 3bc: dup
      // 3bd: pop2
      // 3be: istore 7
      // 3c0: bipush 3
      // 3c1: bipush 2
      // 3c2: ishr
      // 3c3: bipush 1
      // 3c4: dup
      // 3c5: pop2
      // 3c6: dup
      // 3c7: istore 8
      // 3c9: aload 0
      // 3ca: ldc2_w -4289063838266246092
      // 3cd: lload 3
      // 3ce: invokedynamic b (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: sipush 8864
      // 3d6: ldc2_w 8328474822008690839
      // 3d9: lload 3
      // 3da: lxor
      // 3db: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_027B03.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: bipush 1
      // 3e1: dup
      // 3e2: pop2
      // 3e3: ldc2_w -4289154537981480439
      // 3e6: lload 3
      // 3e7: invokedynamic Ê (IIJJ)I bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: if_icmpge 4b5
      // 3ef: aload 0
      // 3f0: iload 8
      // 3f2: ldc2_w -4294293872691695182
      // 3f5: lload 3
      // 3f6: invokedynamic b (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: checkcast java/lang/String
      // 3fe: astore 10
      // 400: iload 8
      // 402: aload 5
      // 404: ifnonnull 448
      // 407: ifeq 446
      // 40a: goto 417
      // 40d: ldc2_w -4295430958361927379
      // 410: lload 3
      // 411: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: athrow
      // 417: aload 9
      // 419: sipush 4646
      // 41c: ldc2_w 7018159969872669261
      // 41f: lload 3
      // 420: lxor
      // 421: pop2
      // 422: pop
      // 423: ldc_w "\\n\\t\\tOR:    "
      // 426: ldc2_w -4288715007529990644
      // 429: lload 3
      // 42a: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: ldc2_w -4288831541812725024
      // 432: lload 3
      // 433: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: pop
      // 439: goto 446
      // 43c: ldc2_w -4295430958361927379
      // 43f: lload 3
      // 440: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: athrow
      // 446: iload 7
      // 448: aload 5
      // 44a: ifnonnull 45f
      // 44d: ifeq 492
      // 450: goto 45d
      // 453: ldc2_w -4295430958361927379
      // 456: lload 3
      // 457: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: athrow
      // 45d: iload 8
      // 45f: sipush 11736
      // 462: ldc2_w 3229725503970727916
      // 465: lload 3
      // 466: lxor
      // 467: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/C_027B03.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: bipush 1
      // 46d: dup
      // 46e: pop2
      // 46f: if_icmpne 492
      // 472: aload 9
      // 474: aload 12
      // 476: ldc2_w -4294376867480131610
      // 479: lload 3
      // 47a: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: pop
      // 480: aload 5
      // 482: ifnull 4ad
      // 485: goto 492
      // 488: ldc2_w -4295430958361927379
      // 48b: lload 3
      // 48c: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: athrow
      // 492: aload 9
      // 494: aload 10
      // 496: ldc2_w -4288831541812725024
      // 499: lload 3
      // 49a: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: pop
      // 4a0: goto 4ad
      // 4a3: ldc2_w -4295430958361927379
      // 4a6: lload 3
      // 4a7: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ac: athrow
      // 4ad: iinc 8 1
      // 4b0: iload 8
      // 4b2: goto 3c9
      // 4b5: aload 9
      // 4b7: areturn
      // 4b8: astore 1
      // 4b9: sipush 23619
      // 4bc: ldc2_w 4266263901988725805
      // 4bf: lload 3
      // 4c0: lxor
      // 4c1: pop2
      // 4c2: pop
      // 4c3: ldc_w "<enc:632a1d4e>"
      // 4c6: ldc2_w -4289012078998838436
      // 4c9: lload 3
      // 4ca: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: bipush 2
      // 4d0: bipush 1
      // 4d1: dup
      // 4d2: pop2
      // 4d3: anewarray 5
      // 4d6: bipush 1
      // 4d7: dup
      // 4d8: pop2
      // 4d9: dup
      // 4da: bipush 2
      // 4db: bipush 5
      // 4dc: iand
      // 4dd: bipush 1
      // 4de: dup
      // 4df: pop2
      // 4e0: aload 2
      // 4e1: aastore
      // 4e2: dup
      // 4e3: bipush 5
      // 4e4: bipush 2
      // 4e5: ishr
      // 4e6: dup
      // 4e7: dup
      // 4e8: pop2
      // 4e9: aload 1
      // 4ea: ldc2_w -4294903403254168009
      // 4ed: lload 3
      // 4ee: invokedynamic b (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: aastore
      // 4f4: ldc2_w -4294574666810367126
      // 4f7: lload 3
      // 4f8: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: astore 9
      // 4ff: aload 6
      // 501: ldc2_w -4295200271835096768
      // 504: lload 3
      // 505: invokedynamic c (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: ldc2_w -4296094058072527629
      // 50d: lload 3
      // 50e: invokedynamic b (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: sipush 28113
      // 516: ldc2_w 8457376436092835261
      // 519: lload 3
      // 51a: lxor
      // 51b: pop2
      // 51c: pop
      // 51d: ldc_w "Error whilst executing {0}"
      // 520: ldc2_w -4288715007529990644
      // 523: lload 3
      // 524: invokedynamic Ê (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: bipush 2
      // 52a: bipush 1
      // 52b: dup
      // 52c: pop2
      // 52d: anewarray 5
      // 530: bipush 1
      // 531: dup
      // 532: pop2
      // 533: dup
      // 534: bipush 3
      // 535: bipush 4
      // 536: iand
      // 537: bipush 1
      // 538: dup
      // 539: pop2
      // 53a: aload 2
      // 53b: aastore
      // 53c: dup
      // 53d: bipush 2
      // 53e: bipush 3
      // 53f: ixor
      // 540: dup
      // 541: dup
      // 542: pop2
      // 543: aload 1
      // 544: aastore
      // 545: ldc2_w -4295953235790919701
      // 548: lload 3
      // 549: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: aload 9
      // 550: ldc2_w -4295773173370342890
      // 553: lload 3
      // 554: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 559: ldc2_w -4289385892452114287
      // 55c: lload 3
      // 55d: invokedynamic ö (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: ldc2_w -4295821947615617248
      // 565: lload 3
      // 566: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_027B03.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56b: areturn
   }

   public C_027B03(CommandManager var1) {
      this.У = var1;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15383;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_027B03", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_027B03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15938;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_027B03", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_027B03" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 31;
               case 1 -> 8;
               case 2 -> 28;
               case 3 -> 4;
               case 4 -> 53;
               case 5 -> 12;
               case 6 -> 7;
               case 7 -> 9;
               case 8 -> 17;
               case 9 -> 62;
               case 10 -> 48;
               case 11 -> 3;
               case 12 -> 42;
               case 13 -> 60;
               case 14 -> 59;
               case 15 -> 57;
               case 16 -> 35;
               case 17 -> 52;
               case 18 -> 47;
               case 19 -> 39;
               case 20 -> 55;
               case 21 -> 20;
               case 22 -> 0;
               case 23 -> 45;
               case 24 -> 54;
               case 25 -> 51;
               case 26 -> 36;
               case 27 -> 29;
               case 28 -> 46;
               case 29 -> 32;
               case 30 -> 61;
               case 31 -> 30;
               case 32 -> 14;
               case 33 -> 38;
               case 34 -> 40;
               case 35 -> 25;
               case 36 -> 49;
               case 37 -> 16;
               case 38 -> 44;
               case 39 -> 63;
               case 40 -> 11;
               case 41 -> 5;
               case 42 -> 6;
               case 43 -> 23;
               case 44 -> 22;
               case 45 -> 56;
               case 46 -> 1;
               case 47 -> 26;
               case 48 -> 15;
               case 49 -> 18;
               case 50 -> 37;
               case 51 -> 24;
               case 52 -> 41;
               case 53 -> 33;
               case 54 -> 21;
               case 55 -> 10;
               case 56 -> 19;
               case 57 -> 58;
               case 58 -> 34;
               case 59 -> 50;
               case 60 -> 43;
               case 61 -> 27;
               case 62 -> 2;
               default -> 13;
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

   private static void a() {
      h[0] = "wq\u0010ms3wq\u00071\u007f<m:\u0007/\u007f)jKVv&i";
      h[1] = "I$E>U\u0013I$RbY\u001cSoR|Y\tT\u001e\u0000\"\f";
      h[2] = "&Htwn*8@n8\u00030 Egu46#G";
      h[3] = "y\u00146\u0017\u0005:\f4=\u0018\u0014um:6\u0013\u0010/\u0019";
      h[4] = "\u0019\u001ff\u0006\fs\u0005\u0005dZ\u0016g\u0015\u0006/K\u0011t\u0013CbG\u0013k\u0017\u0003e\u0006\u000et\u0019\u000ed[\ro\u0018\n/k\u0011k\u001b\foL.t\u0019\u000ed[\ro\u0018\nRA\u0010m";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = " \u007fYm$\n<e[1>\u001e,f\u0010 9\r*#],;\u0012.cZm&\r n[0%\u0016!j\u0010\u00009\u0012\"lP'\u0006\r n[0%\u0016!jm*8\u0014k]L,5\u001a<~['\u0015\u0010\"`_-2";
      h[7] = "-k_\u0001xr1q]]bf!r\u0016Lfn'wL\u0001cj2u\u0016ł";
      h[8] = "eP\tg<{yJ\u000b;&oiI@*!|o\f\r&#ckL\ng\ragO\u000f'*CkL\u000f.+|";
      h[9] = "\u0007D3$=&\fK\"kP&\fV6";
      h[10] = ".yElFS0q_#%G4";
      h[11] = "bmo /~ib~oDjkii5h}f";
      h[12] = "~\u0010u\u00038Tb\nw_\"@r\t<N&Ht\ff\u0003#La\u000e<ӕ";
      h[13] = "iF";
      h[14] = "B7dYEc^-f\u0005_wN.-\u0014[\u007fH+wYVfDkv\u0003^z^kl\u0015]sN1pYgzL<f\u0005~x]0w";
      h[15] = "tg(\u001d/T\u007fh9RRLlo0\u001b";
      h[16] = "1%5\u0001v :*$N*)=(&\u0003,b\u0016!7\b7(";
      h[17] = "?~nk\u0007:4q\u007f$f4?z{~";
      h[18] = "qw3KB\u001d\u0004W8DSReY3OW\b\u0011";
      h[19] = "VQP\u0019\u001a\fJKRE\u0000\u0018ZH\u0019T\u0004\u0010\\MC\u0019\t\tP\rBC\u0001\u0015J\rXU\u0002\u001cZWD\u00198\u0015XZRE%\u001cJPVP\r";
      h[20] = "M\u0010}J\u0005PQ\n\u007f\u0016\u001fDA\t4\u0007\u0018WGLy\u000b\u001aHC\f~J4JO\u000f{\n\u0013aC\u0016{";
      h[21] = "\u0014x2[O}\bb0\u0007Ui\u0018a{\u0016Rz\u001e$6\u001aPe\u001ad1[tK\u0014g8\u0014Sl(e \u0007^m";
      h[22] = ">\u0017\u001awfF>\u0017\r+jI$\\\r5j\\#-\\l=\u001e";
      h[23] = "_v\u0006\u0005tC_v\u0011YxLE=\u0011GxYBLG\u0019,\u001a";
      h[24] = "2\u000bbq\u000fh.\u0011`-\u0015|>\u0012+<\u0012o8Wf0\u0010p<\u0017aq>r0\u0014d1\u0019Y<\rd{0x)\u0011j;9|)\u0018";
      h[25] = "_\r\f|R\u001bT\u0002\u001d3.\u0012S\u0000\u001f~\b\u001eC\t5m\u0019\u0005T\u0018\u0013r\u00122M\u000f\u001fm\b\u001eZ\u0002";
      h[26] = "Uq\ft#=^~\u001d;Y9M\u007f\rto=Z";
      h[27] = "hYC\u0017h5tCAKr!d@\nZu2b\u0005GVw-fE@\u0017j2hHAJi)iL\nzu-jJJ]J2hHAJi/u";
      h[28] = "\"?99\u001fa>%;e\u0005u.&pt\u0002f(c=x\u0000y,#:9,v>9,v\u000e`\u000e\"3z\fz)";
      h[29] = "P\u001ex<e|L\u0004z`\u007fh\\\u00071qx{ZB|}zd^\u0002{<rq\\\tof~fQ\u001f1GybQ\u0003h|TfR\u0001~|sLG\u000fzbc`P\u0002";
      h[30] = "\u0012Ip\b/K\fAjGN\\\u0012Me\u001dr";
      h[31] = "\u001a+V\u0019\u0015\u0013\u00061TE\u000f\u0007\u00162\u001fT\b\u0014\u0010wRX\n\u000b\u00147U\u0019\u0017\u0014\u001a:TD\u0014\u000f\u001b>\u001ft\b\u000b\u00188_S7\u0014\u001a:TD\u0014\u000f\u001b>b^\t\rQ\u0014TC\u000f\t\u0011\tCX\u0004\u0003\u0006*^E";
      h[32] = int.class;
      i[32] = "java/lang/Integer";
      h[33] = "|V+<\u007f\u001e|V<`s\u0011f\u001d<~s\u0004alm''O";
      h[34] = "@'@PB@^/Z\u001f \\Y2";
      h[35] = "\u0007l\u0013H}l\u001bv\u0011\u0014gx\u000buZ\u0005`k\r0\u0017\tbt\tp\u0010HLv\u0005s\u0015\bkL\u001cw\u0018\u0015";
      h[36] = ";\u0010\u0011VS1'\n\u0013\nI%7\tX\u001bN61L\u0015\u0017L)5\f\u0012VD<7\u0007\u0006\fH+:\u0011X;N)9\u0003\u0018\u001cd<7\u0007\u0006\fH+:";
      h[37] = "3 LS0\u00168/]\u001cS\u001b-)";
      h[38] = "\u001b-7w~\u001d\u0005%-86\u001d\u001f/5\u007f?\u0006_\u000f.x#\u001d\u001c)3";
      h[39] = void.class;
      i[39] = "java/lang/Void";
      h[40] = "+\u0016\u0000zrI5\u001e\u001a5\u0010U/\u001c\u0013\u007f\u0014]2\u001f;z,";
      h[41] = "<\u0014o\u0006Z\f \u000emZ@\u00180\r&KG\u000b6HdGO\u001e:\bo\u0006a5<\u0001oMZ";
      h[42] = "nMj\u000f\u0006:rWhS\u001c.bT#B\u001b=d\u0011aN\u0013(hQj\u000f=\u0003nX";
      h[43] = "\"8WL;\bW\u0018\\C*G6\u0016WH.\u001dB";
      h[44] = "-\u0002Gk1;1\u0018E7+/!\u001b\u000e&,<'^C*.##\u001eDk&6!\u0015P1*!,\u0003\u000e\u0013\"\"+\u0014A1*!,5X&&>6\u0019O+";
      h[45] = "6\u0019#\u0001_nC9(\u000eN!\"7#\u0005J{V";
      h[46] = " \u007f:I\bD!*gSeZ.iFE\u001eN*zn(\u000f\r/~gG\nH/+\u0003";
      h[47] = "1\u0010@Mv\r?T\u001a@M\u0014t&\u0003P,\u001ai\u0006\u0012O ;u\b\u001d+s\n7\tCS}Nm\u0004x\u0017w\r>\bGN3\u001a7o";
      h[48] = "h\u000f.A\b}}StZryj\u0010sF\u001eK=S-\u0010I\u001cmT\u007fJ\u0016sh\u0011\u007f\u001frsdQs[\u0013f8\u000bh!";
      h[49] = "\u0016B\u0001,\u0012=_\t\u00078i|'Z_9\u00024H_\u001a9WPM\b\u000b>\r?HM\u000bki";
      h[50] = "\u0017\u001fi\u0003N!U\u0018srV1TA~\u001ede\u0010\u0010$B3:BL)\u0003S7T\\{r\fbXPd\u000fNeB!";
      h[51] = "xkF^\u001bp#iG\u0003#otlXYN\u000ey}CH@0v\"Q]#pn`EWHr((\u0002:Han`\\\u0004G>|u?";
      h[52] = "u\u001d}\u0014:\u0011,\u0011\"\u001fYWr\u001ewf<\u001c,\u0012sY Lk\u001d\u001a";
      h[53] = "\u000eA\u001eTQ\u0015X\u0019Y\u0000(YbB\u0019\u0005C\u0011\rG\\\u0005\u0016u\b\u0010M\u0002L\u001a\rUMW(";
      h[54] = "`w\u00191i\\k ^}\u0002_6fmfgU2|JMkL2\u001aK;<\rcwZ:xM[";
      h[55] = "RB\u001bt g\u0005P\u001aj\u0011xVXEjxzR<I</;\u0007QX=k{?\u0000\u001e~ a\u0000YZi)\u0006";
      h[56] = "l,\u0011DbL |[R\u0003ѬQs\u001eZr],1\u0019@";
      h[57] = "\u000b\fK3\n\u001f\u001d\u000f\\+4\u001e\u0013SP,X=\tUK4o\u0014\u0015HD84YIL\u001c/\u000b\u0000\r[\u0015H";
      h[58] = "c\u000bI\\6\u0016\"\u0002I\u001aS\u00063\u0005l^>\u0007?\t4Nk\u00055\u001d[K.\u0005`y";
      h[59] = "n\u000b\u0003l#'hPIoI>v\\;pydiS\u0004l)#f:^%v%~\u0005Bu1*\u0017_\u000b*72(C[m8[";
      h[60] = "l\u001fQ\n*4z\u001cF\u0012\u0014!y[r\u001co5}HZq~vxLS\u001e{3x\u00197";
      h[61] = "D\u0014vhGE\u001d\u0018)c$\u0016E\u001f\\sO\u0018\"\u001cl|_EX\u0006|&IxX\u000bi\"G\u0006O\u0003}&$";
      h[62] = "\u0019\u0000?&K_\u0003]6~*\u000f\u0011D\f*P\u001b\u0011T\u001d9E\u001d\u0019U2?Q`\u0006H:|X\u0001\u0002\u0001(/*";
      h[63] = "-_lzN\u001aw\u0006<$5[{\u000b|)N%(Wg'QKy\nf;5";
      h[64] = "%\r<eP+c\u0004+8k=p\u001a\"7\u0007\fc\u000f$?\u0006#e\u001bYe[('\u001bf?\u0002xy`";
      h[65] = "-ffEc28:<^\u00196/y;Bu\u0004{=k\u0018#S,kcHg3=f'N\u0019<!8;_x)}b %";
      h[66] = "66WIX8o:\bB;j=;0^\u000b:..\u000fB[}!G[TGw3yT\u000bUbP";
      h[67] = "C5\u0005~Q`C\"\u0000fhiI#\u0015m\u0001zI\u001e\tq\u0014oT\u0001\u0019l\u0014\u0006I\u007fF*PkX~\u0002jh:\u001e=IpWcZ*@\u0017T<\\t\u001f(\rxK}xrX9Z,Gn\b~UE\u001ef\u000ftGxGjP\u007f$";
      h[68] = "=1@q.18t@$J?,DIb6/W5\u0016b{9hlRur^";
      h[69] = ":RO]s])\u001b\\\u0001C_!M^\n8\\\u0010MP\u0002*A7*\b\u0015>_>UI\u001c>\u0019[@\r\u000b(C4EH\u000b}'`G\nW(Kk\u0010M\u001bC";
      h[70] = "fW/\rz\u0002c\u0012/X\u001e\u0003k\u0015&\u000fbmfW/\rz\u0002c\u0012/X\u001e\u0013p\u001d9\u000bu\u00116U~ftU`\u0004'\tq\u0010`QC";
      h[71] = "tt\u0005$a'6s\u001fUr;&.\u0019\u0002&fptMU#d;;\b(ac!";
      h[72] = "~I3=\n68@$`13%A3kW4\u000eM*k15x\u001ak:\\$y^+\u0002";
      h[73] = "F\b\u001bo>\"^D\u001a$_tJDc8$`NWKU5#KSB:0fK\u0006&";
      h[74] = "y#WOA\u0006;$M>Y\u0016:}@RkB~,\u0018\u0001<B,oU\u0003P\u001e>w]>\u0003E6lZCAB,\u001d";
      h[75] = "s_la]7v\u001al49&p\u0003}g~6\u0019\fovK;'\u00030d^Xs_la]7v\u001al49";
      h[76] = "\u00160}R\u001e\u0019\u001dg:\u001eu\u001bL;#\u0019\u0015u\u0011g:S\u0012JH#-ZuI@8}Y\u001b\u000fI/ b";
      h[77] = "@PxDzt\f\u00002R\u001bг}\r;Wc}\u0002L2W%";
      h[78] = "=i\u0013z\u0002jce\bx`-3n\u0012|\u001a:\u0018p\t[\u001d3:\u0017\u0004r\u001c%=)\u000b-\u000e0^|\u0000a\u00124`s_s\u0007W";
      h[79] = "m\u000eFl\u001a\u0007!^\fz{čP\u0003\t=\tZ1T\u001b<\u0017k:V\u001bi\u001f\u0004?\u0013\u001b<{\u0005>V\u001a|\u001b\u00143\u0012\u001c\u0002";
      h[80] = "$d)E \u0004>9 \u001dAT, \bI:V\r1:\\!;$l}^(\u00048<:QA";
      h[81] = "%3\u001e\u001ch\u0018icT\n\tȽ\u0018>QM{EyiCLetrkC\u0019m\u001bw.CL\t\u001avkB\fi\u000b{/Dr";
      h[82] = "\t[\u0003'Y$E\u000bI18!4\u0004H&\u0007%TI_$YH\u000bA]vU(FV_(8";
      h[83] = "/=|UBk/*yM{u2*jQ\u0000v\u00017nA\u001e`.1z<\u00115$&eS\u0014p$s\u0001\u0000Auy*>Y\u0005bpMgM\u001c\u007f+p>ACtH";
      h[84] = "Mz\\\u0003eQX&\u0006\u0018\u001fUOe\u0001\u0004sg\u0018&_R!0\u001d'\u0011\u0012bM_ \u000bcpS\u001fy\u001b\u0002e\u000fEba";
      h[85] = "8($L:))%`JD,;:|F(\u001ej} \u001e|I<~pJ &9;p\u001fD&5{|[%3i!g!";
      h[86] = "H>-@H\\\u0013<,\u001dpMO;\u000eI\f_X!\bU\bO\"y+\u001c\u0016\u0019ZwoF\u001b\"";
      h[87] = "\u0006m%A?\u0002\u0010n2Y\u0001\u0017\u0013)\b]g\u0004\u0013%?::\u0015Ae(V1B\u0006)C";
      h[88] = "G\u0019=r'\n\u0006\u0010=4B\u001a\u0017\u0017\u0004m-\u001a\u0017\u0011@vz\r\u001dU|3<\r@k";
      h[89] = "J\u0015/},+\u001bH.aH9\u0017d3d!4pS5l2(\u001bQs$uE";
      h[90] = ">c[X#\n=5\u0003TS\u00158p\\AS\u0012zfP_<\u0017?f\u0005;-\u00040pVP/Bx7;A=\u0000ziEV5\u0014~\n";
      h[91] = "\u0001/n\u007fjP\nx)3\u0001SW>\u001a2{FW$-\u0002g@@3Q*9W_#n0d^\u0007B";
      h[92] = "\\9\u0017\tbs\u0000+\u000f\u0001_q\u0004>\u0001\u0017\b&]m\\{fu\u0017!X\u0017:g\u000f)";
      h[93] = "\u0013%-^JaZprNvş#q!H\u000fjO*7K\u0015\f";
      h[94] = "c\u001dpo:)gTb<H3x\u001fsP-x&\u0013wo1(a\u001c\u001e";
      h[95] = "'u$R-V,\"c\u001eFUqdP\u0005#_u~w9:@}~tb,\u0002ps\u007f\r)Gp&\u001b";
      h[96] = "P\u0004iU&cU\u0017hVMeR\u00029U!\u0000U\u0007 Vu~\u000e\u0005!\u000bM";
      h[97] = "C<\u0006sEqX;\u0018 | S!;t\u00074W2\u0013\u0019\u0016wR6\u001av\u00132Rc~";
      h[98] = "\u0014*UcgQ\b>\t}\u001cY\u0019=xuaM\u0019AR,!\f\u0015xJ` Gt";
      h[99] = "B\u001d;2`SS\u001c\u007frXQB[Nh=[FAi\u000f:OT]f~$PED\u0005";
      h[100] = "L4AVjd]9\u0005P\u0014aO&\u0019\\xS\u001eaE\u0004/\u0004M9D[neXe\u001e@\u0014";
      h[101] = "7_cpcKqVt-X@fNf(4ibNoO7_;Um,2L:V\u0006";
      h[102] = "\u0004AG0'mEHGvB}TOq/'wPUV\u00108uR^A3%h9RB2x\"CA\u000b!$\u0012";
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
               var12 = b(1266207207072756L, 0L);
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
               var23 = b(1266207207072756L, 0L);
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
               var23 = b(1266207207072756L, 0L);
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
         if (var8 != 'c' && var8 != 163 && var8 != 246 && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_027B03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
