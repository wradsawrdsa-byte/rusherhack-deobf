package org.rusherhack.core.command.dispatch;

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
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class StringCommandDispatcher implements ICommandDispatcher<String> {
   public final CommandManager commandManager;
   private static String ʤ;
   private static final long a = C_D10D50.a(-8007465273670619326L, 1473922062784261185L, MethodHandles.lookup().lookupClass()).a(204220870412964L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[86];
   private static final String[] f = new String[86];

   public String dispatch(ICommandSource param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/dispatch/StringCommandDispatcher.a J
      // 003: ldc2_w 114700828945121
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -9075166991343041546
      // 00b: lload 3
      // 00c: invokedynamic B (JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc2_w -9076207646407001894
      // 01b: lload 3
      // 01c: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ifeq 04b
      // 024: new org/rusherhack/core/command/exceptions/UnknownCommandException
      // 027: dup
      // 028: sipush 13664
      // 02b: ldc2_w 1328176305366266823
      // 02e: lload 3
      // 02f: lxor
      // 030: pop2
      // 031: pop
      // 032: ldc "Empty command"
      // 034: ldc2_w -9076975327160617407
      // 037: lload 3
      // 038: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: invokespecial org/rusherhack/core/command/exceptions/UnknownCommandException.<init> (Ljava/lang/String;)V
      // 040: athrow
      // 041: ldc2_w -9072880898804152886
      // 044: lload 3
      // 045: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 2
      // 04c: ldc2_w -9076395326891628083
      // 04f: lload 3
      // 050: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w -9074461243023423002
      // 058: lload 3
      // 059: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessor; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 2
      // 05f: ldc2_w -9076395326891628083
      // 062: lload 3
      // 063: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 0
      // 069: ldc2_w -9076082640069318995
      // 06c: lload 3
      // 06d: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: astore 6
      // 074: aload 1
      // 075: aload 6
      // 077: ldc2_w -9075252789005002344
      // 07a: lload 3
      // 07b: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -9075037361520183277
      // 083: lload 3
      // 084: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifne 0b3
      // 08c: new org/rusherhack/core/command/exceptions/ValidationException
      // 08f: dup
      // 090: sipush 3430
      // 093: ldc2_w 3540789627737459658
      // 096: lload 3
      // 097: lxor
      // 098: pop2
      // 099: pop
      // 09a: ldc "<enc:2a4ff62>"
      // 09c: ldc2_w -9073400934408262448
      // 09f: lload 3
      // 0a0: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 0a8: athrow
      // 0a9: ldc2_w -9072880898804152886
      // 0ac: lload 3
      // 0ad: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 6
      // 0b5: bipush 3
      // 0b6: bipush 3
      // 0b7: ixor
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: ldc2_w -9075968203330666721
      // 0be: lload 3
      // 0bf: invokedynamic p (Ljava/lang/Object;ZJJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink$ProcessedCommand; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: dup
      // 0c5: astore 1
      // 0c6: aload 5
      // 0c8: ifnonnull 101
      // 0cb: ifnonnull 100
      // 0ce: goto 0db
      // 0d1: ldc2_w -9072880898804152886
      // 0d4: lload 3
      // 0d5: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: new org/rusherhack/core/command/exceptions/UnknownCommandException
      // 0de: dup
      // 0df: aload 0
      // 0e0: sipush 17310
      // 0e3: ldc2_w 5699089923548775728
      // 0e6: lload 3
      // 0e7: lxor
      // 0e8: pop2
      // 0e9: pop
      // 0ea: ldc "Unknown command: "
      // 0ec: swap
      // 0ed: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0f2: invokespecial org/rusherhack/core/command/exceptions/UnknownCommandException.<init> (Ljava/lang/String;)V
      // 0f5: athrow
      // 0f6: ldc2_w -9072880898804152886
      // 0f9: lload 3
      // 0fa: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 1
      // 101: dup
      // 102: dup_x1
      // 103: ldc2_w -9076135591399074404
      // 106: lload 3
      // 107: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: astore 1
      // 10d: ldc2_w -9074373521739389081
      // 110: lload 3
      // 111: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData$MethodData; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w -9074717120337605919
      // 119: lload 3
      // 11a: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/reflect/Method; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: astore 0
      // 120: ldc2_w -9076723269222286076
      // 123: lload 3
      // 124: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: astore 6
      // 12b: aload 0
      // 12c: ldc2_w -9073451128215577150
      // 12f: lload 3
      // 130: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 5
      // 137: ifnonnull 1a9
      // 13a: ldc java/lang/String
      // 13c: ldc2_w -9075333069072126400
      // 13f: lload 3
      // 140: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ifeq 181
      // 148: goto 155
      // 14b: ldc2_w -9072880898804152886
      // 14e: lload 3
      // 14f: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: aload 1
      // 157: ldc2_w -9074608698498024447
      // 15a: lload 3
      // 15b: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/AbstractCommand; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 6
      // 162: ldc2_w -9076611203300577563
      // 165: lload 3
      // 166: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w -9072969094351996535
      // 16e: lload 3
      // 16f: invokedynamic p (Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ldc2_w -9075430713942579382
      // 177: lload 3
      // 178: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: checkcast java/lang/String
      // 180: areturn
      // 181: aload 0
      // 182: aload 1
      // 183: ldc2_w -9074608698498024447
      // 186: lload 3
      // 187: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/AbstractCommand; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: aload 6
      // 18e: ldc2_w -9076611203300577563
      // 191: lload 3
      // 192: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w -9072969094351996535
      // 19a: lload 3
      // 19b: invokedynamic p (Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w -9075430713942579382
      // 1a3: lload 3
      // 1a4: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: pop
      // 1aa: aconst_null
      // 1ab: aload 5
      // 1ad: ifnull 1d4
      // 1b0: ldc2_w -9076471212772739820
      // 1b3: lload 3
      // 1b4: invokedynamic B (JJ)Z bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ifeq 1ca
      // 1bc: bipush 0
      // 1bd: goto 1cb
      // 1c0: ldc2_w -9072880898804152886
      // 1c3: lload 3
      // 1c4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: bipush 1
      // 1cb: ldc2_w -9074783652282820154
      // 1ce: lload 3
      // 1cf: invokedynamic B (ZJJ)V bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: areturn
      // 1d5: astore 1
      // 1d6: aload 1
      // 1d7: ldc2_w -9074538877833163199
      // 1da: lload 3
      // 1db: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: dup
      // 1e1: astore 0
      // 1e2: aload 5
      // 1e4: ifnonnull 208
      // 1e7: instanceof org/rusherhack/core/command/exceptions/CommandException
      // 1ea: ifeq 20c
      // 1ed: goto 1fa
      // 1f0: ldc2_w -9072880898804152886
      // 1f3: lload 3
      // 1f4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: aload 0
      // 1fb: goto 208
      // 1fe: ldc2_w -9072880898804152886
      // 201: lload 3
      // 202: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: athrow
      // 208: checkcast org/rusherhack/core/command/exceptions/CommandException
      // 20b: athrow
      // 20c: new org/rusherhack/core/command/exceptions/DispatchException
      // 20f: dup
      // 210: sipush 5740
      // 213: ldc2_w 1799482428637237449
      // 216: lload 3
      // 217: lxor
      // 218: pop2
      // 219: pop
      // 21a: ldc "Failed to dispatch command"
      // 21c: ldc2_w -9076975327160617407
      // 21f: lload 3
      // 220: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: aload 1
      // 226: invokespecial org/rusherhack/core/command/exceptions/DispatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 229: athrow
   }

   public String execute(ICommandSource param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/dispatch/StringCommandDispatcher.a J
      // 003: ldc2_w 70383601338262
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -1190727221803635071
      // 00b: lload 3
      // 00c: invokedynamic B (JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: astore 9
      // 016: aload 9
      // 018: aload 1
      // 019: aload 2
      // 01a: ldc2_w -1191106551717872449
      // 01d: lload 3
      // 01e: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: areturn
      // 024: astore 1
      // 025: aload 1
      // 026: ldc2_w -1190598021132799426
      // 029: lload 3
      // 02a: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 9
      // 031: ldc2_w -1189791585588509510
      // 034: lload 3
      // 035: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -1191049044840020697
      // 03d: lload 3
      // 03e: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: sipush 25259
      // 046: ldc2_w 3864618382988953969
      // 049: lload 3
      // 04a: lxor
      // 04b: pop2
      // 04c: pop
      // 04d: ldc " (Type "
      // 04f: swap
      // 050: sipush 7966
      // 053: ldc2_w 5462196842457216198
      // 056: lload 3
      // 057: lxor
      // 058: pop2
      // 059: pop
      // 05a: ldc "help for a list of commands)"
      // 05c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 061: areturn
      // 062: astore 1
      // 063: aload 1
      // 064: ldc2_w -1195850003726279459
      // 067: lload 3
      // 068: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: areturn
      // 06e: astore 1
      // 06f: new java/lang/StringBuilder
      // 072: dup
      // 073: aload 1
      // 074: ldc2_w -1189114887753376006
      // 077: lload 3
      // 078: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 080: astore 6
      // 082: aload 1
      // 083: ldc2_w -1197182762726384651
      // 086: lload 3
      // 087: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: dup
      // 08d: astore 7
      // 08f: aload 5
      // 091: ifnonnull 0bc
      // 094: ifnonnull 0ba
      // 097: goto 0a4
      // 09a: ldc2_w -1197519112981550915
      // 09d: lload 3
      // 09e: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 6
      // 0a6: ldc2_w -1197856222223198502
      // 0a9: lload 3
      // 0aa: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: areturn
      // 0b0: ldc2_w -1197519112981550915
      // 0b3: lload 3
      // 0b4: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 7
      // 0bc: dup
      // 0bd: ldc2_w -1197706281326003091
      // 0c0: lload 3
      // 0c1: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: bipush 2
      // 0c7: bipush 5
      // 0c8: iand
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: ldc2_w -1197067961786845078
      // 0cf: lload 3
      // 0d0: invokedynamic B (Ljava/lang/Object;ZJJ)Ljava/util/List; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: astore 8
      // 0d7: ldc2_w -1197421333313900514
      // 0da: lload 3
      // 0db: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: dup
      // 0e1: astore 0
      // 0e2: aload 5
      // 0e4: ifnonnull 110
      // 0e7: ifnonnull 10f
      // 0ea: goto 0f7
      // 0ed: ldc2_w -1197519112981550915
      // 0f0: lload 3
      // 0f1: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 8
      // 0f9: ldc2_w -1190788945390321358
      // 0fc: lload 3
      // 0fd: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: goto 134
      // 105: ldc2_w -1197519112981550915
      // 108: lload 3
      // 109: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: ldc2_w -1197037350319942813
      // 113: lload 3
      // 114: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: ldc2_w -1189008378152539955
      // 11d: lload 3
      // 11e: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -1197955395035405411
      // 126: lload 3
      // 127: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: iadd
      // 12d: bipush 3
      // 12e: bipush 5
      // 12f: iand
      // 130: dup
      // 131: dup
      // 132: pop2
      // 133: iadd
      // 134: istore 10
      // 136: aload 6
      // 138: sipush 6916
      // 13b: ldc2_w 1204713884335059152
      // 13e: lload 3
      // 13f: lxor
      // 140: pop2
      // 141: pop
      // 142: ldc_w "\\n\\nINPUT: "
      // 145: ldc2_w -1189175312575931594
      // 148: lload 3
      // 149: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w -1197747886741363985
      // 151: lload 3
      // 152: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: bipush 3
      // 158: bipush 4
      // 159: iand
      // 15a: bipush 1
      // 15b: dup
      // 15c: pop2
      // 15d: istore 0
      // 15e: pop
      // 15f: iload 0
      // 160: iload 10
      // 162: if_icmpgt 23e
      // 165: sipush 1123
      // 168: ldc2_w 6658364021573791670
      // 16b: lload 3
      // 16c: lxor
      // 16d: pop2
      // 16e: pop
      // 16f: ldc_w "<enc:68e5b609>"
      // 172: ldc2_w -1196860467914374745
      // 175: lload 3
      // 176: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: astore 11
      // 17d: aload 8
      // 17f: iload 0
      // 180: ldc2_w -1189701487560686628
      // 183: lload 3
      // 184: invokedynamic p (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: checkcast java/lang/String
      // 18c: astore 11
      // 18e: iload 0
      // 18f: aload 5
      // 191: ifnonnull 248
      // 194: goto 1a4
      // 197: ldc2_w -1197519112981550915
      // 19a: lload 3
      // 19b: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: astore 12
      // 1a3: iload 0
      // 1a4: iload 10
      // 1a6: if_icmpne 207
      // 1a9: aload 6
      // 1ab: sipush 9291
      // 1ae: ldc2_w 1997493964075175836
      // 1b1: lload 3
      // 1b2: lxor
      // 1b3: pop2
      // 1b4: pop
      // 1b5: ldc_w "QwOwQ"
      // 1b8: ldc2_w -1189175312575931594
      // 1bb: lload 3
      // 1bc: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w -1197747886741363985
      // 1c4: lload 3
      // 1c5: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: aload 11
      // 1cc: ldc2_w -1197747886741363985
      // 1cf: lload 3
      // 1d0: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: sipush 26838
      // 1d8: ldc2_w 2885716903469990663
      // 1db: lload 3
      // 1dc: lxor
      // 1dd: pop2
      // 1de: pop
      // 1df: ldc_w "w{k{w"
      // 1e2: ldc2_w -1196860467914374745
      // 1e5: lload 3
      // 1e6: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ldc2_w -1197747886741363985
      // 1ee: lload 3
      // 1ef: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: pop
      // 1f5: aload 5
      // 1f7: ifnull 237
      // 1fa: goto 207
      // 1fd: ldc2_w -1197519112981550915
      // 200: lload 3
      // 201: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: aload 6
      // 209: aload 11
      // 20b: ldc2_w -1197747886741363985
      // 20e: lload 3
      // 20f: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc_w "Q"
      // 217: ldc2_w -1189175312575931594
      // 21a: lload 3
      // 21b: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w -1197747886741363985
      // 223: lload 3
      // 224: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: pop
      // 22a: goto 237
      // 22d: ldc2_w -1197519112981550915
      // 230: lload 3
      // 231: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: iinc 0 1
      // 23a: iload 0
      // 23b: goto 160
      // 23e: aload 1
      // 23f: ldc2_w -1191134147422213670
      // 242: lload 3
      // 243: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: ifeq 343
      // 24b: aload 6
      // 24d: sipush 6413
      // 250: ldc2_w 2022292727250694865
      // 253: lload 3
      // 254: lxor
      // 255: pop2
      // 256: pop
      // 257: ldc_w "M]"
      // 25a: ldc2_w -1196860467914374745
      // 25d: lload 3
      // 25e: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc2_w -1197747886741363985
      // 266: lload 3
      // 267: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: aload 6
      // 26e: sipush 32248
      // 271: ldc2_w 3431853154348193319
      // 274: lload 3
      // 275: lxor
      // 276: pop2
      // 277: pop
      // 278: ldc_w "USAGE:    "
      // 27b: ldc2_w -1189175312575931594
      // 27e: lload 3
      // 27f: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w -1197747886741363985
      // 287: lload 3
      // 288: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: aload 7
      // 28f: ldc2_w -1190900863239998225
      // 292: lload 3
      // 293: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: bipush 1
      // 299: dup
      // 29a: pop2
      // 29b: bipush 3
      // 29c: bipush 5
      // 29d: iand
      // 29e: dup
      // 29f: dup_x1
      // 2a0: dup
      // 2a1: pop2
      // 2a2: ldc2_w -1189345018536779855
      // 2a5: lload 3
      // 2a6: invokedynamic B (Ljava/lang/Object;ZZJJ)Ljava/util/List; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: astore 0
      // 2ac: bipush 3
      // 2ad: bipush 2
      // 2ae: ishr
      // 2af: bipush 1
      // 2b0: dup
      // 2b1: pop2
      // 2b2: istore 11
      // 2b4: pop2
      // 2b5: iload 11
      // 2b7: aload 0
      // 2b8: ldc2_w -1190788945390321358
      // 2bb: lload 3
      // 2bc: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: if_icmpge 343
      // 2c4: aload 0
      // 2c5: iload 11
      // 2c7: ldc2_w -1189701487560686628
      // 2ca: lload 3
      // 2cb: invokedynamic p (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: checkcast java/lang/String
      // 2d3: aload 5
      // 2d5: ifnonnull 34e
      // 2d8: goto 2e5
      // 2db: ldc2_w -1197519112981550915
      // 2de: lload 3
      // 2df: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: astore 12
      // 2e7: iload 11
      // 2e9: aload 5
      // 2eb: ifnonnull 340
      // 2ee: ifeq 32d
      // 2f1: goto 2fe
      // 2f4: ldc2_w -1197519112981550915
      // 2f7: lload 3
      // 2f8: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: athrow
      // 2fe: aload 6
      // 300: sipush 21555
      // 303: ldc2_w 3758405631792414688
      // 306: lload 3
      // 307: lxor
      // 308: pop2
      // 309: pop
      // 30a: ldc_w "<enc:36011924>"
      // 30d: ldc2_w -1196860467914374745
      // 310: lload 3
      // 311: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: ldc2_w -1197747886741363985
      // 319: lload 3
      // 31a: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: pop
      // 320: goto 32d
      // 323: ldc2_w -1197519112981550915
      // 326: lload 3
      // 327: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: athrow
      // 32d: aload 6
      // 32f: iinc 11 1
      // 332: aload 12
      // 334: ldc2_w -1197747886741363985
      // 337: lload 3
      // 338: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: pop
      // 33e: iload 11
      // 340: goto 2b7
      // 343: aload 6
      // 345: ldc2_w -1197856222223198502
      // 348: lload 3
      // 349: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: areturn
      // 34f: astore 1
      // 350: sipush 15129
      // 353: ldc2_w 5543275378782277839
      // 356: lload 3
      // 357: lxor
      // 358: pop2
      // 359: pop
      // 35a: ldc_w "<enc:5ff1aece>"
      // 35d: ldc2_w -1189175312575931594
      // 360: lload 3
      // 361: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: bipush 2
      // 367: bipush 1
      // 368: dup
      // 369: pop2
      // 36a: anewarray 5
      // 36d: bipush 1
      // 36e: dup
      // 36f: pop2
      // 370: dup
      // 371: bipush 3
      // 372: bipush 2
      // 373: ishr
      // 374: bipush 1
      // 375: dup
      // 376: pop2
      // 377: aload 2
      // 378: aastore
      // 379: dup
      // 37a: bipush 3
      // 37b: bipush 1
      // 37c: ishr
      // 37d: dup
      // 37e: dup
      // 37f: pop2
      // 380: aload 1
      // 381: ldc2_w -1189807952833255021
      // 384: lload 3
      // 385: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: aastore
      // 38b: ldc2_w -1189631024464938445
      // 38e: lload 3
      // 38f: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: astore 6
      // 396: aload 9
      // 398: ldc2_w -1189791585588509510
      // 39b: lload 3
      // 39c: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandManager; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: ldc2_w -1197187519482541685
      // 3a4: lload 3
      // 3a5: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: sipush 30876
      // 3ad: ldc2_w 4520417718970110786
      // 3b0: lload 3
      // 3b1: lxor
      // 3b2: pop2
      // 3b3: pop
      // 3b4: ldc_w "<enc:1a611ec7>"
      // 3b7: ldc2_w -1196860467914374745
      // 3ba: lload 3
      // 3bb: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: bipush 2
      // 3c1: bipush 1
      // 3c2: dup
      // 3c3: pop2
      // 3c4: anewarray 5
      // 3c7: bipush 1
      // 3c8: dup
      // 3c9: pop2
      // 3ca: dup
      // 3cb: bipush 3
      // 3cc: bipush 4
      // 3cd: iand
      // 3ce: bipush 1
      // 3cf: dup
      // 3d0: pop2
      // 3d1: aload 2
      // 3d2: aastore
      // 3d3: dup
      // 3d4: bipush 3
      // 3d5: bipush 5
      // 3d6: iand
      // 3d7: dup
      // 3d8: dup
      // 3d9: pop2
      // 3da: aload 1
      // 3db: aastore
      // 3dc: ldc2_w -1197613009463198589
      // 3df: lload 3
      // 3e0: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/dispatch/StringCommandDispatcher.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: aload 6
      // 3e7: areturn
   }

   public StringCommandDispatcher(CommandManager var1) {
      long var2 = a ^ 57045370039990L;
      long var8 = -4154047271189903455L;
      ӡ();
      super();
      this.commandManager = var1;

      try {
         var8 = -4152337761278235378L;
         if (Setting.ԉ()) {
            long var10 = -4160645409467223760L;
            Ĭ("tTGq5b");
         }
      } catch (IndexOutOfBoundsException var5) {
         long var10001 = -4160766040299257443L;
         throw a(var5);
      }
   }

   public static void Ĭ(String var0) {
      ʤ = var0;
   }

   public static String ӡ() {
      return ʤ;
   }

   static {
      long var9 = a ^ 111160728304099L;
      a();
      long var10001 = -7991850898871163291L;
      Ĭ((String)null);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "iÔ]Ñ\u0093ÀËÄÚî\u008fLãeIh'¹âo§©é\u0097\u0010^¹\u0095¦H\u0006õ8\u0012l\u0085gåðUKñ²\u001b\u0090\ràï *ÎèH\u0015Ð%ê\u0097rõñÓÅÊ¢\u0013¥BZ\u0094õ\u0098BÃTdó\u009c\u0017§7\u0018\u008eihGÇþ_è¾\"ÜV\u0081\u0090:A\u0019è6¤Ï&Î¿\u0010X¦\u001bûî\rN\u0097úº\u001f:Æ\u0090\u0012Z\u0090®\bÕÛR\u0010T\u0086\u0015\u000b²äºÁpðs\u00900ÚZNV\u008f»Â\u0089A\u0013t\u0091O©×1a¬*\u009a\u0011fØ\u0014/\u0092\u009a\u008e\u009d\u0094)\u0016oEÏNW\u0010·¿±}xd#i\u0085¥\u0083 I·ví\u009cêZNeå`äD\u007f¥jA)6\\qÎ?ò¿ÒÛÎ\u0081\n\u001e{þÀó¦â\u0093\u008a\u00ad»\u000eÔ\u0091®¿yU½\u0010W\u000býþ\u000f,\u0098¿ã¡lµ§¾¦bô\rK\u008f\u009cê.¡\u0095\u0010/\u000fþc?\u0004hOÆMQ¢ÎC£µ\u0018\n\u0097=\u0083§\u0001E9Fóð6\fEuÆßzTK\u0095ý\u009cÆ(Yue5\u0004ó|L\u0004\u0003\u0007QWÄ¤æ\u0088\u009e1X\u0092¼ëÖ}/»¾\u0089¹;\u000fóîùQ¹\u0003s\u0081\u0010\u009f £b&\b@¨Êv¥Ñ\u009bÂzéh9\n4¸\u0087\n\u009d\u0084g\bR*½£Cý4öÎaã\u0089}|ÈW¯5\u009aªÜ)¡?{XK\u0017âAø<Gf(\u0001õÜ]¦\u001c`¢*Ä\u0093\u007f\u0084?ê\u0096}!.ú&Å,\u009e\u0001\u0014é\u0088YræMÝ\u000bµ\u000bÖã(ÈðÏ¶¦\"Ð\u0098ù@º&ÔL\u009c<\u001a1\u0091H8h('G.\u0006°£6\u0004@ØD>\u0006|z]¾\u007f*°\u0017tý\u0081\u0089ÐÐ,]Ð\u008a¿ôN½\f\u0004Y sù5ëÛ½\u000ek!©}BfÛn(¤¦rPÏUÅýku/f\"\u0012ËÒ=yVÏY#\u0015&\u0006\u0096æ3\tuÍÅÜ,Ë§b\u0093\u0014\u00850ðÉá\u0085²éZ§\u0098Ðçä\u001a¯\u008a$~\u0013Û´ìOÒ\nf½\u0081\u008bd\u001cØ¼\u0012\u001e³\u008a\\\u0013ü\u0093¤¨ºi\u001ao\u0016\u001c";
      int var6 = "iÔ]Ñ\u0093ÀËÄÚî\u008fLãeIh'¹âo§©é\u0097\u0010^¹\u0095¦H\u0006õ8\u0012l\u0085gåðUKñ²\u001b\u0090\ràï *ÎèH\u0015Ð%ê\u0097rõñÓÅÊ¢\u0013¥BZ\u0094õ\u0098BÃTdó\u009c\u0017§7\u0018\u008eihGÇþ_è¾\"ÜV\u0081\u0090:A\u0019è6¤Ï&Î¿\u0010X¦\u001bûî\rN\u0097úº\u001f:Æ\u0090\u0012Z\u0090®\bÕÛR\u0010T\u0086\u0015\u000b²äºÁpðs\u00900ÚZNV\u008f»Â\u0089A\u0013t\u0091O©×1a¬*\u009a\u0011fØ\u0014/\u0092\u009a\u008e\u009d\u0094)\u0016oEÏNW\u0010·¿±}xd#i\u0085¥\u0083 I·ví\u009cêZNeå`äD\u007f¥jA)6\\qÎ?ò¿ÒÛÎ\u0081\n\u001e{þÀó¦â\u0093\u008a\u00ad»\u000eÔ\u0091®¿yU½\u0010W\u000býþ\u000f,\u0098¿ã¡lµ§¾¦bô\rK\u008f\u009cê.¡\u0095\u0010/\u000fþc?\u0004hOÆMQ¢ÎC£µ\u0018\n\u0097=\u0083§\u0001E9Fóð6\fEuÆßzTK\u0095ý\u009cÆ(Yue5\u0004ó|L\u0004\u0003\u0007QWÄ¤æ\u0088\u009e1X\u0092¼ëÖ}/»¾\u0089¹;\u000fóîùQ¹\u0003s\u0081\u0010\u009f £b&\b@¨Êv¥Ñ\u009bÂzéh9\n4¸\u0087\n\u009d\u0084g\bR*½£Cý4öÎaã\u0089}|ÈW¯5\u009aªÜ)¡?{XK\u0017âAø<Gf(\u0001õÜ]¦\u001c`¢*Ä\u0093\u007f\u0084?ê\u0096}!.ú&Å,\u009e\u0001\u0014é\u0088YræMÝ\u000bµ\u000bÖã(ÈðÏ¶¦\"Ð\u0098ù@º&ÔL\u009c<\u001a1\u0091H8h('G.\u0006°£6\u0004@ØD>\u0006|z]¾\u007f*°\u0017tý\u0081\u0089ÐÐ,]Ð\u008a¿ôN½\f\u0004Y sù5ëÛ½\u000ek!©}BfÛn(¤¦rPÏUÅýku/f\"\u0012ËÒ=yVÏY#\u0015&\u0006\u0096æ3\tuÍÅÜ,Ë§b\u0093\u0014\u00850ðÉá\u0085²éZ§\u0098Ðçä\u001a¯\u008a$~\u0013Û´ìOÒ\nf½\u0081\u008bd\u001cØ¼\u0012\u001e³\u008a\\\u0013ü\u0093¤¨ºi\u001ao\u0016\u001c"
         .length();
      char var3 = '0';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[15];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "Dw%Ï3m¤2ð\u0015\u000fr\u0097ïùæCwè\u0098\u009fý\u0088a\u0011èXjåo\u0092`\u0010\u0095ÿ¹ZÜ©'B\nR\u0085»¦Bñ\"";
                  var6 = "Dw%Ï3m¤2ð\u0015\u000fr\u0097ïùæCwè\u0098\u009fý\u0088a\u0011èXjåo\u0092`\u0010\u0095ÿ¹ZÜ©'B\nR\u0085»¦Bñ\"".length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17569;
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
            throw new RuntimeException("org/rusherhack/core/command/dispatch/StringCommandDispatcher", var10);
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
         throw new RuntimeException("org/rusherhack/core/command/dispatch/StringCommandDispatcher" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 55;
               case 1 -> 26;
               case 2 -> 11;
               case 3 -> 45;
               case 4 -> 51;
               case 5 -> 42;
               case 6 -> 22;
               case 7 -> 18;
               case 8 -> 12;
               case 9 -> 44;
               case 10 -> 23;
               case 11 -> 6;
               case 12 -> 3;
               case 13 -> 21;
               case 14 -> 48;
               case 15 -> 1;
               case 16 -> 59;
               case 17 -> 47;
               case 18 -> 56;
               case 19 -> 52;
               case 20 -> 30;
               case 21 -> 14;
               case 22 -> 37;
               case 23 -> 9;
               case 24 -> 53;
               case 25 -> 29;
               case 26 -> 57;
               case 27 -> 39;
               case 28 -> 15;
               case 29 -> 16;
               case 30 -> 34;
               case 31 -> 54;
               case 32 -> 8;
               case 33 -> 32;
               case 34 -> 35;
               case 35 -> 2;
               case 36 -> 20;
               case 37 -> 17;
               case 38 -> 63;
               case 39 -> 43;
               case 40 -> 10;
               case 41 -> 28;
               case 42 -> 49;
               case 43 -> 13;
               case 44 -> 27;
               case 45 -> 62;
               case 46 -> 38;
               case 47 -> 0;
               case 48 -> 36;
               case 49 -> 46;
               case 50 -> 61;
               case 51 -> 25;
               case 52 -> 50;
               case 53 -> 5;
               case 54 -> 19;
               case 55 -> 33;
               case 56 -> 7;
               case 57 -> 58;
               case 58 -> 24;
               case 59 -> 31;
               case 60 -> 40;
               case 61 -> 4;
               case 62 -> 41;
               default -> 60;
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
      e[0] = "S\u0001(k\u0017)O\u001b*7\r=_\u0018a&\n.Y]< \u0011(U\u001d(k69H\u0007&+\u0002";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "F\u0011W\u001fS\tZ\u000bUCI\u001dJ\b\u001eRN\u000eLMS^L\u0011H\rT\u001fE\u0015Z\u0013QEB\u0014\u00070DCH\u0012N _\\L\u001dG\u0007tXR\fH\u0017SYD\u000e";
      e[3] = "%\u001b.\u0013A\r.\u0014?\\*\u0019,\u001f(\u0006\u0006\u000e!";
      e[4] = "#8\u00128/T(7\u0003wRL;0\n>";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "2>oE8\u0011.$m\u0019\"\u0005>'&\b%\u00168bk\u0004'\t<\"lE\u0003'2!e\n$\u0000\u000e#}\u0019)\u0001";
      e[7] = "tndm=\u0004htf1'\u0010xw-  \u0003~2`,\"\u001czrgm*\txys7&\u001euo-\u0016!\u001aust-\f\u001evqb-+4c\u007ff3;\u0018tr";
      e[8] = "j\"^!tQv8\\}nEf;\u0017liV`~Z`kId>]!vVj3\\|uMk7\u0017LiIh1WkVVj3\\|uMk7jfhO!\u001d\\{nKa\u0000K`eAv#V}";
      e[9] = int.class;
      f[9] = "java/lang/Integer";
      e[10] = "2;\t+x\u000b,3\u0013d\u001a\u0017+.";
      e[11] = "u^\u0001W'liD\u0003\u000b=xyGH\u001a:k\u007f\u0002\u0005\u00168t{B\u0002W\u0016vwA\u0007\u00171LnE\n\n";
      e[12] = "m\u00069R\u007fVq\u001c;\u000eeBa\u001fp\u001fbQgZ=\u0013`Nc\u001a:R}Qm\u0017;\u000f~Jl\u0013p?bNo\u00150\u0018]Qm\u0017;\u000f~Jl\u0013\r\u0015cH";
      e[13] = "|\u0004t'L\u0002`\u001ev{V\u0016p\u001d=jQ\u0005vXpfS\u001ar\u0018w'}\u0018~\u001brgZ3r\u0002r";
      e[14] = "\n.\u0006Pf4\u00164\u0004\f| \u00067O\u001dx(\u00002\u0015P},\u00150O¿";
      e[15] = "\\&WI}\u0005@<U\u0015g\u0011P?\u001e\u0004`\u0002VzS\bb\u001dR:TIj\bP1@\u0013f\u001f]'\u001e$`\u001d^5^\u0003J\bP1@\u0013f\u001f]";
      e[16] = "\u0016Qz0[\u0012\nKxlA\u0006\u001aH3}F\u0015\u001c\r~qD\n\u0018My0j\b\u0014N|pM*\u0018M|yL\u0015";
      e[17] = "T+M,[BJ#Wc9^P!^)=VM\"v,\u0005";
      e[18] = "k\u0007[I\u0004'w\u001dY\u0015\u001e3g\u001e\u0012\u0004\u0019 a[P\b\u00115m\u001b[I?\u001ek\u0012[\u0002\u0004";
      e[19] = ",\u0018QQD20\u0002S\r^& \u0001\u0018\u001cY5&DZ\u0010Q *\u0004QQ\u007f\u000b,\r";
      e[20] = "Hw'%A\u0014=W,*P[\\Y'!T\u0001(";
      e[21] = "&V'm^0-Y6\"#(>^?k2)%[5i\u0002";
      e[22] = ".*c~n\u0007%%r1\u000f\t..vk";
      e[23] = ";nVpqE'tT,kQ7w\u001f=lB12R1n]5rUpfH7yA*j_:o\u001f\bb\\=xP*j_:YI=f@ u^0";
      e[24] = "Y#3\u0014(K,\u00038\u001b9\u0004M\r3\u0010=^9";
      e[25] = "#\u0016\u0002\u007f3\b(\u0019\u00130I\f;\u0018\u0003\u007f\u007f\b,";
      e[26] = "\u001d[D\u001b8\u0012\u0003S^TU\b\u001bVW\u0019b\u000e\u0018T";
      e[27] = "Ts\u0005Dl\n!S\u000eK}E@]\u0005@y\u001f4";
      e[28] = "<Z:$\u0004c @8x\u001ew0Csi\u0019d6\u0006>e\u001b{2F9$\u0006d<K8y\u0005\u007f=OsI\u0019{>I3n&d<K8y\u0005\u007f=O\u000ec\u0018}wx/e\u0015s [8n5y>E<d\u0012";
      e[29] = "\u0000!Pj2\u0001\u000b.A%_\u0001\u000b3U";
      e[30] = "X`\u0006evEFh\u001c*\u0015QB";
      e[31] = "\u0016&\u007fqH/\u001d)n>\u0014&\u001a+ls\u0012m1\"}x\t'";
      e[32] = "$^4\u001b45Q~?\u0014%z0p4\u001f! D";
      e[33] = "\u001du$WZz\u0001o&\u000b@n\u0011lm\u001aG}\u0017) \u0016Eb\u0013i'Wk`\u001fj\"\u0017LK\u0013s\"]ej\u0006o,\u001dln\u0006f";
      e[34] = "\r_O\u001fm0\u0006P^P\u00119\u0001R\\\u001d75\u0011[v\u000e&.\u0006JP\u0011-\u0019\u001f]\\\u000e75\bP";
      e[35] = "6\u001c\u0010p\u000b\"*\u0006\u0012,\u00116:\u0005Y=\u0016%<@\u00141\u0014:8\u0000\u0013p\t%6\r\u0012-\n>7\tY\u001d\u0016:4\u000f\u0019:)%6\r\u0012-\n8+";
      e[36] = "RNT%dWNTVy~C^W\u001dhyPX\u0012Pd{O\\RW%W@NHAjuV~S^fwLY";
      e[37] = "\u000b\fK $D\u0006\u000fU=\u001bA[Lo3`U__G^!TL@V1}C]N*";
      e[38] = "(># (U*>m1LY0\u001c''-W-<68!v129\\/S4)81-Sz8\\#rI;67'/EK";
      e[39] = "Y\u000e\u0014\u001d#8\u0003\fQGN#[\u0017I@#BS\f\u0010^qyMV^SN'\rSD\u001e\u007f+\u0005\nS# '\u0003\u0014\u0011\u0018>}M\u0019.";
      e[40] = "\u0018\u0005gB1y^\u0005-ZS3F\u0014q%m!I\u0002|\u001a)-\u001f\u001f\u001c";
      e[41] = "jQ@Z*OeLFJ\u001a\u00107]qS\u007f\u001a3GVxs\u00033!\u000bQc\u0018aO\u0004ZcFZ";
      e[42] = "r&c\u00143\u0015-rtQA\u001a'.kF(\u0018#J;O8\u0003u$4D8]N54[1\u0007%1iWA";
      e[43] = "K\u001cy3p\u000bC\u0015\u007f,AәrE}-1L\u001d\u0019j<?0";
      e[44] = "3Nh],\t;GnB\u001d^kVnPaYj-*Ut\fx\\u\u0001cI\n\u0017lCmNeK{Rc20WlIa]l@}G\u001d";
      e[45] = "\u0000\u0001Hx\u0011.\u000f\u0007\u0019`uj\t\u001aT}\u0019I\u0013\u001cOe.`\u000f\u0001@iunW\fYz\u001ej\n\u0000)";
      e[46] = "\u0018%\u001el#SQ7F\u0002ǻ*^v\fr|AZ+\u0000\u0002$OC+A{t@Fs}";
      e[47] = "h\u0010r9T@l\u0003s&8Wo\rT1UVc\u0001\fqBBr\rc-US|q";
      e[48] = "\u0014U\u0006);J\u001bSW1_\u001a\u0010U\"%$\u000e\u0014F\nHe\u000f\u0007Y\u001b'9\u0018\u0016Wg";
      e[49] = "97$&~\u001b6*\"6N\u0007\t}$2>Wf!3#0+3=$82Do*56N";
      e[50] = "\u0010HM`cNP\tI+\u000fQ@E+ruE@U:a`CHT\u0015gt>FP\u001dyf_RD\rj\u000f";
      e[51] = "Yug\re)\u0010g?c\u0558P\u001f&u\u0013:;\u001b{yc";
      e[52] = "\u0006\u001b(^\\ \u001d\u001c.W71\u000b@<QLO\u0003F.CO>^\u0019xQ7";
      e[53] = "~U?\u001b+||\u0005x]A;t\u00159N-\ng\u0000?F,%a\u0014BG~*\u007f\u0004-\\y,vo";
      e[54] = "c`{4z\u0001*r#ZΝx%3i*%\u0013!neZ";
      e[55] = "\u0001d+YNjL`~N'wS}/ONdS@3S[qN_#N[\u0018\u000f~;R\u001cv\u0000u;\f'g\u0000j2VLc]fBJ\u0019iNx)NDe>$!N@z\u000fb!\u0004X\u0018";
      e[56] = "\bn}&-$Nn7>OzZq\u0006\u007f&{Sm9;*-N\rh$qh\b6v~?e7";
      e[57] = "j_&E&\"bV Z\u0017r4Y=Hqu\u0016U>Hxt)<2@ik?D6Sht";
      e[58] = "\u0015ceSCGItt]?ITTz[CY/f!ROKDb|^?";
      e[59] = "\u0001!?(}x]6.&\u0001y\\! 1}\u0017\u0001!?(}x]6.&\u0001r\u000ba/e0~\u000388X;mA+97gzP%E";
      e[60] = "\u001c\u0016\u001eGl\u000e\u001c\u0003\u0012T\u0015\r\u0001\u0018\u0017Wn\u000e0\u0018\u0019_|\u0013\u0017\u007f\u0016[k\u0007\u0017\u0007\u0012Hj\u0018{E\u0006@e\t\u0014\u0019\u0011QkuK\u000f\u0006T%ED\u0012\u0000D\u0015";
      e[61] = "a\u0014ZM}?cD\u001d\u000b\u0017keKB\u001cqlNG[\u001c\u00171gW@Ny>lW\u001eu";
      e[62] = "y\\|@P@'[vWo]t_I]\u0014IpLa0UHcSp_\t_r]\f";
      e[63] = "14b\u0003Y:>)d\u0013id`\"y\u0016\t\n~zi\u001d\naz'em\n0||rR\b`;:\u0018";
      e[64] = "\u0013\u0004p\t/\u001bSEtBC\u0004C\t\u0004\u001b8\u0006b\u00186\u000e#k\u0010\u001c \u0016#TT\u0010v\u000bC";
      e[65] = "\u0004\u0006\u000e@\u0018\u001eI\u0002[Wq\u0014A\u001e\fA\n\u0017r\u0003\bQ\u0014\u0001]\u0005\u001c,K\u0016A\t\u001bC\u0017\u0001P\u0007gSO\u001dK\u001a\fW\u0012\u0011;F\u0004W\u0016\u000e\n\u0000\u0004\u001d\u000el";
      e[66] = "\u0013\u001f,e</\u001fD.>Xҹz\u0018l~(3\u0015D{o&O@Xlt$ \u001cO}zX";
      e[67] = "Jjt\u001b~P\u0010h1A\u0013ECq\u0014HoWTk\u0012TkG.n%ZoNCl%\u0014~*";
      e[68] = "a\u0017\u0003\t,Xi\u001e\u0005\u0016\u001d\u000e(\u0019\u0016\u0010a\u000eXH\u0011\u0004#\u0011)\u0017E\u0013fcb\u000e\u0007\u001da\f>\u0019\u0016\u0013\u001dY\"\u000e\r\u0011r\u00055\u001f\u0003m";
      e[69] = "\u0006M\u0007[iv\u000eD\u0001DXũ?\u0014\u0003E(1PH\u0014T&M\u0004K\u001b\\d4TD\u001e\u0004X";
      e[70] = "YfN1*TV`\u001f)N\u0004]fd7(\u0017]jSP~\u001bJt\u001f`q\u0006Ld/";
      e[71] = "_\u0000f8-\u0004[\u0013g'A\u0013X\u001d\\-.\u0013X\u001b\u0018&yFQ\u001a'z0\u0006\fa";
      e[72] = "kr`R\u0012\u00016-6@j\fmYuW\u0003\u0001\nu?\u0017\u0000M;y7N\u0017p";
      e[73] = "7+]vh\u0011d.Hq\u0010\u0004!>Qf\u0010S!>F`\u007f\u000f6/H\u001cuYa.\u000b-yQ896'u\u000b8xOwz\u000e`D";
      e[74] = "\u0017u$\n\tX\u0018h\"\u001a9\u0007Jy\u0015\u0019C\u0012Jc\")_\u0014]t^YHV\\i.\u0019\tR\u0017\u0005";
      e[75] = "Af\u0006TX\u0013Io\u0000KiAx?\u001aW\u0005C\u00069\bA\u0019(Bg\u001f\\\u0002VDu\t@i";
      e[76] = "D\u001db\u0010;\u0012P\u0005cTA\u000bN8d\u0013 \u0011Fc\"\u0013;\u0007U\f~\u0004*\t)";
      e[77] = "^$&&\u0000_J065iET?%DWW[)({\u0013[\r4H";
      e[78] = "\u0002+,p!)\r6*`\u0011v_'\u001dyt|[=:EmcS=9\u001e+cH+*qwtY%V";
      e[79] = "}z5Seuib4\u0017\u001fyh|\"Ls\u0010*~5Zc\u007fvi$T\u001f}n~6Pziv\u007fr*";
      e[80] = "\\PL99}QJOyZ~^Fv*!jZU^G`kIJO(<|XD3";
      e[81] = "pzvX0_v!\"_^G{f)X2\"r}s\u00013X(\u007f6[^";
      e[82] = "|PnV8\fy_dL\u0006\\v\u0012\u001fD{Hvn4RvC$\u001cjU|T\u001b";
      e[83] = "\u001cjN1F\u0018\u0013aNo}\u0019@s|1\u0018\u0013Di[V\u0005\u0012\u0011rZ=\u001bH\u001dn7";
      e[84] = "R3}cx\u0004Pc:%\u0012^\\u`<~wXui[t[\u000enn&r\u0000Zi\u0000";
      e[85] = "Uz)\u0017:YQi(\bVNRg\u001c\u00023DV};=,FTv,\u001e1[?|>\u0007+XD|+\u000b8!";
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
               var12 = b(1585999686296949L, 0L);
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
               var23 = b(1585999686296949L, 0L);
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
               var23 = b(1585999686296949L, 0L);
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
         if (var8 != 'H' && var8 != 'Q' && var8 != 206 && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("org/rusherhack/core/command/dispatch/StringCommandDispatcher" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
