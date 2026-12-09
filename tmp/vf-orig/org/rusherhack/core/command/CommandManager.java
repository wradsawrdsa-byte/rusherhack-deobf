package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.yd;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.dispatch.StringCommandDispatcher;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.local.LocalAccess;

public class CommandManager implements ICommandManager {
   public ICommandDispatcher<?> dispatcher;
   public final ILogger logger;
   private final Map<AbstractCommand, CommandData> Ͳ;
   public final CommandProcessor commandProcessor;
   private static final long b = yd.a(-5986809080580200105L, -1343626924883686348L, MethodHandles.lookup().lookupClass()).a(77798558663122L);
   private static final String c;
   private static final Object[] g = new Object[91];
   private static final String[] h = new String[91];

   public CommandManager(CommandProcessor var1, ICommandDispatcher<?> var2, ILogger var3) {
      long var4 = b ^ 74582558228946L;
      Object var6 = var2;
      CommandManager var7 = this;
      var7./* $VF: Unable to resugar constructor */<init>();
      var7.Ͳ = new HashMap<>();
      var7.logger = var3;
      if (var6 == null) {
         var6 = new StringCommandDispatcher(var7);
      }

      var7.commandProcessor = var1;
      b<"y">(var7, (ICommandDispatcher)var6, -520184656683473099L, var4);
   }

   public CommandManager(CommandProcessor var1, ILogger var2) {
      ILogger var3 = var2;
      CommandManager var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, null, var3);
   }

   public CommandManager(ILogger var1) {
      ILogger var2 = var1;
      CommandManager var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(new CommandProcessor(), null, var2);
   }

   public String getPrefix() {
      return "";
   }

   public CommandProcessor getCommandProcessor() {
      long var1 = b ^ 93277802642952L;
      return b<"µ">(this, -8718395966121786916L, var1);
   }

   public List<AbstractCommand> getFeatures() {
      long var1 = b ^ 43581674664254L;
      CommandManager var3 = this;
      ArrayList var4;
      b<"ò">(
         var4 = new ArrayList(b<"ò">(b<"µ">(var3, -8633870420302452519L, var1), -8631806476562967437L, var1)),
         b<"C">(INamed::getName, -8633745721800052845L, var1),
         -8634222003107185501L,
         var1
      );
      return var4;
   }

   public ILogger getLogger() {
      long var1 = b ^ 130070587152552L;
      return b<"µ">(this, -6798402285024840946L, var1);
   }

   public CommandData createCommandData(AbstractCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/CommandManager.b J
      // 003: ldc2_w 70885851400988
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 3609254659212059490
      // 00e: lload 2
      // 00f: invokedynamic C (JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new org/rusherhack/core/command/CommandData
      // 017: dup
      // 018: aload 1
      // 019: invokespecial org/rusherhack/core/command/CommandData.<init> (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 01c: astore 7
      // 01e: astore 4
      // 020: new java/util/ArrayList
      // 023: dup
      // 024: invokespecial java/util/ArrayList.<init> ()V
      // 027: astore 8
      // 029: aload 1
      // 02a: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 02d: dup
      // 02e: astore 0
      // 02f: ifnull 072
      // 032: aload 8
      // 034: aload 4
      // 036: ifnonnull 074
      // 039: goto 046
      // 03c: ldc2_w 3606759280736393715
      // 03f: lload 2
      // 040: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 0
      // 047: ldc2_w 3607975300846107215
      // 04a: lload 2
      // 04b: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/reflect/Method; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 3609428517780387590
      // 053: lload 2
      // 054: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w 3608165822010669694
      // 05c: lload 2
      // 05d: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: aload 0
      // 063: ldc2_w 3605356527837629181
      // 066: lload 2
      // 067: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: astore 0
      // 06d: pop
      // 06e: aload 0
      // 06f: goto 02f
      // 072: aload 8
      // 074: ldc2_w 3608066721193264192
      // 077: lload 2
      // 078: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 8
      // 07f: aload 8
      // 081: ldc2_w 3605985388817811837
      // 084: lload 2
      // 085: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ifeq 43c
      // 08d: aload 8
      // 08f: ldc2_w 3605575393911891064
      // 092: lload 2
      // 093: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: checkcast java/lang/reflect/Method
      // 09b: astore 0
      // 09c: aload 0
      // 09d: ldc org/rusherhack/core/command/annotations/CommandExecutor
      // 09f: ldc2_w 3608371365431496086
      // 0a2: lload 2
      // 0a3: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 4
      // 0aa: ifnonnull 45b
      // 0ad: aload 4
      // 0af: ifnonnull 0f0
      // 0b2: goto 0bf
      // 0b5: ldc2_w 3606759280736393715
      // 0b8: lload 2
      // 0b9: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ifne 0d4
      // 0c2: goto 0cf
      // 0c5: ldc2_w 3606759280736393715
      // 0c8: lload 2
      // 0c9: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 8
      // 0d1: goto 081
      // 0d4: aload 0
      // 0d5: aload 4
      // 0d7: ifnonnull 111
      // 0da: ldc2_w 3605174333919050188
      // 0dd: lload 2
      // 0de: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: goto 0f0
      // 0e6: ldc2_w 3606759280736393715
      // 0e9: lload 2
      // 0ea: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: ifne 110
      // 0f3: aload 0
      // 0f4: bipush 4
      // 0f5: bipush 5
      // 0f6: ixor
      // 0f7: dup
      // 0f8: dup
      // 0f9: pop2
      // 0fa: ldc2_w 3609007834562542014
      // 0fd: lload 2
      // 0fe: invokedynamic ò (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: goto 110
      // 106: ldc2_w 3606759280736393715
      // 109: lload 2
      // 10a: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 0
      // 111: ldc org/rusherhack/core/command/annotations/CommandExecutor
      // 113: ldc2_w 3608724226926362012
      // 116: lload 2
      // 117: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/annotation/Annotation; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: checkcast org/rusherhack/core/command/annotations/CommandExecutor
      // 11f: ldc2_w 3606544853031493177
      // 122: lload 2
      // 123: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: dup
      // 129: astore 6
      // 12b: arraylength
      // 12c: aload 4
      // 12e: ifnonnull 155
      // 131: ifle 154
      // 134: goto 141
      // 137: ldc2_w 3606759280736393715
      // 13a: lload 2
      // 13b: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: bipush 4
      // 142: bipush 5
      // 143: ixor
      // 144: dup
      // 145: dup
      // 146: pop2
      // 147: goto 158
      // 14a: ldc2_w 3606759280736393715
      // 14d: lload 2
      // 14e: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: bipush 0
      // 155: bipush 1
      // 156: dup
      // 157: pop2
      // 158: istore 9
      // 15a: new java/util/ArrayList
      // 15d: dup
      // 15e: invokespecial java/util/ArrayList.<init> ()V
      // 161: astore 10
      // 163: aload 0
      // 164: ldc_w org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 167: ldc2_w 3608371365431496086
      // 16a: lload 2
      // 16b: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 4
      // 172: ifnonnull 297
      // 175: ifeq 295
      // 178: goto 185
      // 17b: ldc2_w 3606759280736393715
      // 17e: lload 2
      // 17f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 0
      // 186: ldc_w org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 189: ldc2_w 3608724226926362012
      // 18c: lload 2
      // 18d: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/annotation/Annotation; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: checkcast org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 195: astore 11
      // 197: bipush 3
      // 198: bipush 4
      // 199: iand
      // 19a: bipush 1
      // 19b: dup
      // 19c: pop2
      // 19d: dup
      // 19e: istore 12
      // 1a0: aload 11
      // 1a2: ldc2_w 3605890769830108670
      // 1a5: lload 2
      // 1a6: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: arraylength
      // 1ac: if_icmpge 295
      // 1af: aload 11
      // 1b1: ldc2_w 3605890769830108670
      // 1b4: lload 2
      // 1b5: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iload 12
      // 1bc: aaload
      // 1bd: astore 13
      // 1bf: aload 0
      // 1c0: ldc2_w 3606655290118168800
      // 1c3: lload 2
      // 1c4: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/Class; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: iload 12
      // 1cb: aaload
      // 1cc: astore 14
      // 1ce: bipush 2
      // 1cf: bipush 5
      // 1d0: iand
      // 1d1: bipush 1
      // 1d2: dup
      // 1d3: pop2
      // 1d4: istore 15
      // 1d6: aload 14
      // 1d8: ldc_w java/util/Optional
      // 1db: ldc2_w 3608307559050824516
      // 1de: lload 2
      // 1df: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 4
      // 1e6: ifnonnull 297
      // 1e9: aload 4
      // 1eb: ifnonnull 292
      // 1ee: goto 1fb
      // 1f1: ldc2_w 3606759280736393715
      // 1f4: lload 2
      // 1f5: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: athrow
      // 1fb: ifeq 272
      // 1fe: goto 20b
      // 201: ldc2_w 3606759280736393715
      // 204: lload 2
      // 205: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 0
      // 20c: ldc2_w 3606336665132006716
      // 20f: lload 2
      // 210: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/reflect/Type; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: iload 12
      // 217: aaload
      // 218: ldc2_w 3605415042383181468
      // 21b: lload 2
      // 21c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc_w "M"
      // 224: ldc2_w 3608566544337461139
      // 227: lload 2
      // 228: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: ldc2_w 3607636903371600838
      // 230: lload 2
      // 231: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: bipush 4
      // 237: bipush 5
      // 238: ixor
      // 239: dup
      // 23a: dup
      // 23b: pop2
      // 23c: aaload
      // 23d: ldc_w "O"
      // 240: ldc2_w 3609382179142701353
      // 243: lload 2
      // 244: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w 3607636903371600838
      // 24c: lload 2
      // 24d: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: bipush 3
      // 253: bipush 3
      // 254: ixor
      // 255: bipush 1
      // 256: dup
      // 257: pop2
      // 258: aaload
      // 259: invokestatic org/rusherhack/client/impl/db.a (Ljava/lang/String;)Ljava/lang/String;
      // 25c: ldc2_w 3607310237638179203
      // 25f: lload 2
      // 260: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: dup
      // 266: astore 16
      // 268: astore 14
      // 26a: bipush 2
      // 26b: bipush 3
      // 26c: ixor
      // 26d: dup
      // 26e: dup
      // 26f: pop2
      // 270: istore 15
      // 272: aload 10
      // 274: new org/rusherhack/core/command/CommandData$ArgumentData
      // 277: dup
      // 278: iload 12
      // 27a: aload 13
      // 27c: aload 14
      // 27e: iinc 12 1
      // 281: iload 15
      // 283: invokespecial org/rusherhack/core/command/CommandData$ArgumentData.<init> (ILjava/lang/String;Ljava/lang/Class;Z)V
      // 286: ldc2_w 3605793214149760842
      // 289: lload 2
      // 28a: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: pop
      // 290: iload 12
      // 292: goto 1a0
      // 295: iload 9
      // 297: ifeq 3e7
      // 29a: aload 7
      // 29c: astore 11
      // 29e: bipush 3
      // 29f: bipush 4
      // 2a0: iand
      // 2a1: bipush 1
      // 2a2: dup
      // 2a3: pop2
      // 2a4: dup
      // 2a5: istore 12
      // 2a7: aload 6
      // 2a9: bipush 2
      // 2aa: bipush 5
      // 2ab: iand
      // 2ac: bipush 1
      // 2ad: dup
      // 2ae: pop2
      // 2af: aaload
      // 2b0: ldc_w "Q"
      // 2b3: ldc2_w 3608566544337461139
      // 2b6: lload 2
      // 2b7: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ldc2_w 3607636903371600838
      // 2bf: lload 2
      // 2c0: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: arraylength
      // 2c6: if_icmpge 3d4
      // 2c9: aload 6
      // 2cb: bipush 5
      // 2cc: bipush 3
      // 2cd: ishr
      // 2ce: bipush 1
      // 2cf: dup
      // 2d0: pop2
      // 2d1: aaload
      // 2d2: ldc_w "Q"
      // 2d5: ldc2_w 3609382179142701353
      // 2d8: lload 2
      // 2d9: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: ldc2_w 3607636903371600838
      // 2e1: lload 2
      // 2e2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: iload 12
      // 2e9: aaload
      // 2ea: astore 13
      // 2ec: aload 11
      // 2ee: aload 13
      // 2f0: ldc2_w 3608809095487210621
      // 2f3: lload 2
      // 2f4: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: dup
      // 2fa: astore 14
      // 2fc: aload 4
      // 2fe: ifnonnull 3d6
      // 301: aload 4
      // 303: ifnonnull 3ca
      // 306: goto 313
      // 309: ldc2_w 3606759280736393715
      // 30c: lload 2
      // 30d: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: athrow
      // 313: ifnonnull 3bb
      // 316: goto 323
      // 319: ldc2_w 3606759280736393715
      // 31c: lload 2
      // 31d: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: athrow
      // 323: aload 6
      // 325: arraylength
      // 326: anewarray 274
      // 329: bipush 1
      // 32a: dup
      // 32b: pop2
      // 32c: astore 15
      // 32e: bipush 5
      // 32f: bipush 3
      // 330: ishr
      // 331: bipush 1
      // 332: dup
      // 333: pop2
      // 334: dup
      // 335: istore 16
      // 337: aload 6
      // 339: arraylength
      // 33a: if_icmpge 382
      // 33d: aload 15
      // 33f: aload 6
      // 341: iload 16
      // 343: dup_x1
      // 344: aaload
      // 345: ldc_w "Q"
      // 348: ldc2_w 3608566544337461139
      // 34b: lload 2
      // 34c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: ldc2_w 3607636903371600838
      // 354: lload 2
      // 355: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: iload 12
      // 35c: aaload
      // 35d: iinc 16 1
      // 360: aastore
      // 361: iload 16
      // 363: aload 4
      // 365: ifnonnull 3d1
      // 368: goto 375
      // 36b: ldc2_w 3606759280736393715
      // 36e: lload 2
      // 36f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: athrow
      // 375: goto 337
      // 378: ldc2_w 3606759280736393715
      // 37b: lload 2
      // 37c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: athrow
      // 382: new org/rusherhack/core/command/CommandData
      // 385: dup
      // 386: aload 1
      // 387: aload 13
      // 389: aload 15
      // 38b: invokespecial org/rusherhack/core/command/CommandData.<init> (Lorg/rusherhack/core/command/AbstractCommand;Ljava/lang/String;[Ljava/lang/String;)V
      // 38e: dup
      // 38f: astore 16
      // 391: aload 11
      // 393: dup_x1
      // 394: ldc2_w 3609517141668747441
      // 397: lload 2
      // 398: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc2_w 3605244420155466804
      // 3a0: lload 2
      // 3a1: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: aload 16
      // 3a8: ldc2_w 3605793214149760842
      // 3ab: lload 2
      // 3ac: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: aload 16
      // 3b3: astore 11
      // 3b5: pop
      // 3b6: aload 4
      // 3b8: ifnull 3cc
      // 3bb: aload 14
      // 3bd: goto 3ca
      // 3c0: ldc2_w 3606759280736393715
      // 3c3: lload 2
      // 3c4: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: athrow
      // 3ca: astore 11
      // 3cc: iinc 12 1
      // 3cf: iload 12
      // 3d1: goto 2a7
      // 3d4: aload 11
      // 3d6: aload 0
      // 3d7: aload 10
      // 3d9: ldc2_w 3609293455003348776
      // 3dc: lload 2
      // 3dd: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: aload 4
      // 3e4: ifnull 07f
      // 3e7: aload 7
      // 3e9: aload 0
      // 3ea: aload 10
      // 3ec: ldc2_w 3609293455003348776
      // 3ef: lload 2
      // 3f0: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: goto 07f
      // 3f8: astore 6
      // 3fa: aload 5
      // 3fc: ldc2_w 3608244288489087162
      // 3ff: lload 2
      // 400: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: aload 1
      // 406: ldc2_w 3605730989930238439
      // 409: lload 2
      // 40a: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: getstatic org/rusherhack/core/command/CommandManager.c Ljava/lang/String;
      // 412: swap
      // 413: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 418: bipush 3
      // 419: bipush 1
      // 41a: ishr
      // 41b: dup
      // 41c: dup
      // 41d: pop2
      // 41e: anewarray 4
      // 421: bipush 1
      // 422: dup
      // 423: pop2
      // 424: dup
      // 425: bipush 3
      // 426: bipush 3
      // 427: ixor
      // 428: bipush 1
      // 429: dup
      // 42a: pop2
      // 42b: aload 6
      // 42d: aastore
      // 42e: ldc2_w 3606171175442395108
      // 431: lload 2
      // 432: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: aload 4
      // 439: ifnull 07f
      // 43c: aload 1
      // 43d: ldc2_w 3608666454906241988
      // 440: lload 2
      // 441: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: ldc2_w 3608066721193264192
      // 449: lload 2
      // 44a: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: dup
      // 450: astore 8
      // 452: ldc2_w 3605985388817811837
      // 455: lload 2
      // 456: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: ifeq 4a8
      // 45e: aload 8
      // 460: ldc2_w 3605575393911891064
      // 463: lload 2
      // 464: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: checkcast org/rusherhack/core/command/AbstractCommand
      // 46c: astore 0
      // 46d: aload 5
      // 46f: aload 0
      // 470: ldc2_w 3606706755285829348
      // 473: lload 2
      // 474: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: aload 4
      // 47b: ifnonnull 4aa
      // 47e: astore 6
      // 480: aload 8
      // 482: aload 6
      // 484: aload 7
      // 486: dup_x1
      // 487: ldc2_w 3609517141668747441
      // 48a: lload 2
      // 48b: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: ldc2_w 3605244420155466804
      // 493: lload 2
      // 494: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: aload 6
      // 49b: ldc2_w 3605793214149760842
      // 49e: lload 2
      // 49f: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: pop
      // 4a5: goto 452
      // 4a8: aload 7
      // 4aa: areturn
      // try (73 -> 81): 82 java/lang/Throwable
      // try (66 -> 75): 76 java/lang/Throwable
      // try (23 -> 27): 28 java/lang/Throwable
      // try (66 -> 86): 462 java/lang/Throwable
      // try (434 -> 438): 439 java/lang/Throwable
      // try (383 -> 408): 408 java/lang/Throwable
      // try (380 -> 402): 403 java/lang/Throwable
      // try (352 -> 360): 361 java/lang/Throwable
      // try (350 -> 354): 355 java/lang/Throwable
      // try (217 -> 225): 226 java/lang/Throwable
      // try (210 -> 219): 220 java/lang/Throwable
      // try (155 -> 163): 164 java/lang/Throwable
      // try (129 -> 142): 142 java/lang/Throwable
      // try (126 -> 130): 131 java/lang/Throwable
      // try (99 -> 110): 111 java/lang/Throwable
      // try (88 -> 94): 95 java/lang/Throwable
      // try (88 -> 461): 462 java/lang/Throwable
   }

   public ICommandDispatcher<?> getDispatcher() {
      long var1 = b ^ 109433476575588L;
      return b<"µ">(this, 5220180621054793603L, var1);
   }

   public void registerFeature(AbstractCommand var1) {
      long var2 = b ^ 108667723300036L;
      CommandManager var4 = this;
      CommandData var5 = b<"ò">(var4, var1, -8802925378786692804L, var2);
      b<"ò">(b<"µ">(var4, -8803391654042426077L, var2), var1, var5, -8803480378911188604L, var2);
   }

   public CommandData getCommandData(AbstractCommand var1) {
      long var2 = b ^ 70753396392648L;
      AbstractCommand var4 = var1;
      CommandManager var5 = this;
      return (CommandData)b<"ò">(b<"µ">(var5, 4312253141223283503L, var2), var4, 4306082794318631814L, var2);
   }

   public Optional<AbstractCommand> getFeature(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/CommandManager.b J
      // 03: ldc2_w 95257085257830
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -7967796657233952744
      // 0e: lload 2
      // 0f: invokedynamic C (JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 6
      // 16: ldc2_w -7965137551032274559
      // 19: lload 2
      // 1a: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ldc2_w -7967473847542067925
      // 22: lload 2
      // 23: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w -7966460781243900362
      // 2b: lload 2
      // 2c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: astore 5
      // 33: astore 4
      // 35: aload 5
      // 37: ldc2_w -7966552998283793913
      // 3a: lload 2
      // 3b: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifeq c7
      // 43: aload 5
      // 45: ldc2_w -7965876612350261502
      // 48: lload 2
      // 49: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: checkcast org/rusherhack/core/command/AbstractCommand
      // 51: dup
      // 52: astore 9
      // 54: ldc2_w -7967019780724195611
      // 57: lload 2
      // 58: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: dup
      // 5e: astore 7
      // 60: arraylength
      // 61: istore 8
      // 63: bipush 2
      // 64: bipush 5
      // 65: iand
      // 66: bipush 1
      // 67: dup
      // 68: pop2
      // 69: dup
      // 6a: istore 0
      // 6b: iload 8
      // 6d: if_icmpge 35
      // 70: aload 7
      // 72: iload 0
      // 73: aaload
      // 74: aload 1
      // 75: ldc2_w -7965891241335329938
      // 78: lload 2
      // 79: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: aload 4
      // 80: ifnonnull 69
      // 83: goto 90
      // 86: ldc2_w -7964652575064163703
      // 89: lload 2
      // 8a: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 4
      // 92: ifnonnull 40
      // 95: aload 4
      // 97: ifnonnull c4
      // 9a: ifeq c0
      // 9d: goto aa
      // a0: ldc2_w -7964652575064163703
      // a3: lload 2
      // a4: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 9
      // ac: ldc2_w -7966989152066455546
      // af: lload 2
      // b0: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: areturn
      // b6: ldc2_w -7964652575064163703
      // b9: lload 2
      // ba: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: iinc 0 1
      // c3: iload 0
      // c4: goto 6b
      // c7: ldc2_w -7968959737872450302
      // ca: lload 2
      // cb: invokedynamic C (JJ)Ljava/util/Optional; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: areturn
      // try (48 -> 59): 60 net/minecraft/class_151
      // try (66 -> 69): 70 net/minecraft/class_151
      // try (68 -> 79): 79 net/minecraft/class_151
   }

   public CommandData getCommandData(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/CommandManager.b J
      // 03: ldc2_w 49610600914232
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -6615004331093347002
      // 0e: lload 2
      // 0f: invokedynamic C (JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 6
      // 16: ldc2_w -6617936138724408097
      // 19: lload 2
      // 1a: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ldc2_w -6615740467446428839
      // 22: lload 2
      // 23: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w -6616691770945473015
      // 2b: lload 2
      // 2c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: astore 5
      // 33: astore 4
      // 35: aload 5
      // 37: ldc2_w -6615957187355435175
      // 3a: lload 2
      // 3b: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ifeq c7
      // 43: aload 5
      // 45: ldc2_w -6616352103688211876
      // 48: lload 2
      // 49: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: checkcast org/rusherhack/core/command/CommandData
      // 51: dup
      // 52: astore 9
      // 54: ldc2_w -6617873842281167215
      // 57: lload 2
      // 58: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/AbstractCommand; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w -6615490965511058501
      // 60: lload 2
      // 61: invokedynamic ò (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: dup
      // 67: astore 7
      // 69: arraylength
      // 6a: istore 8
      // 6c: bipush 2
      // 6d: bipush 5
      // 6e: iand
      // 6f: bipush 1
      // 70: dup
      // 71: pop2
      // 72: dup
      // 73: istore 0
      // 74: iload 8
      // 76: if_icmpge 35
      // 79: aload 7
      // 7b: iload 0
      // 7c: aaload
      // 7d: aload 1
      // 7e: ldc2_w -6616628278481658320
      // 81: lload 2
      // 82: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: aload 4
      // 89: ifnonnull 72
      // 8c: goto 99
      // 8f: ldc2_w -6617576678881079337
      // 92: lload 2
      // 93: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 4
      // 9b: ifnonnull 40
      // 9e: aload 4
      // a0: ifnonnull c4
      // a3: ifeq c0
      // a6: goto b3
      // a9: ldc2_w -6617576678881079337
      // ac: lload 2
      // ad: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 9
      // b5: areturn
      // b6: ldc2_w -6617576678881079337
      // b9: lload 2
      // ba: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: iinc 0 1
      // c3: iload 0
      // c4: goto 74
      // c7: aconst_null
      // c8: areturn
      // try (51 -> 62): 63 net/minecraft/class_151
      // try (69 -> 72): 73 net/minecraft/class_151
      // try (71 -> 79): 79 net/minecraft/class_151
   }

   static {
      a();
      long var0 = b ^ 139545267603698L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u001f{v&!À9Ý§å1£f\u008e×\u0081Ø 9x÷ÓY|9\u0084\u0002\u0090H=p\u0017".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      int var10001 = -1;
      c = var5;
   }

   private static Throwable a(Throwable var0) {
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 56;
         case 2 -> 2;
         case 3 -> 54;
         case 4 -> 38;
         case 5 -> 5;
         case 6 -> 40;
         case 7 -> 46;
         case 8 -> 41;
         case 9 -> 43;
         case 10 -> 4;
         case 11 -> 11;
         case 12 -> 10;
         case 13 -> 61;
         case 14 -> 44;
         case 15 -> 1;
         case 16 -> 18;
         case 17 -> 34;
         case 18 -> 59;
         case 19 -> 32;
         case 20 -> 26;
         case 21 -> 57;
         case 22 -> 12;
         case 23 -> 22;
         case 24 -> 17;
         case 25 -> 6;
         case 26 -> 50;
         case 27 -> 0;
         case 28 -> 63;
         case 29 -> 27;
         case 30 -> 60;
         case 31 -> 23;
         case 32 -> 19;
         case 33 -> 48;
         case 34 -> 14;
         case 35 -> 47;
         case 36 -> 21;
         case 37 -> 13;
         case 38 -> 28;
         case 39 -> 7;
         case 40 -> 25;
         case 41 -> 49;
         case 42 -> 15;
         case 43 -> 53;
         case 44 -> 35;
         case 45 -> 51;
         case 46 -> 39;
         case 47 -> 30;
         case 48 -> 33;
         case 49 -> 58;
         case 50 -> 52;
         case 51 -> 20;
         case 52 -> 29;
         case 53 -> 9;
         case 54 -> 8;
         case 55 -> 31;
         case 56 -> 36;
         case 57 -> 42;
         case 58 -> 16;
         case 59 -> 62;
         case 60 -> 3;
         case 61 -> 24;
         case 62 -> 37;
         default -> 55;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "\u001c`\u001e+wG\u0000z\u001cwmS\u0010yWfj@\u0016<\u001ajh_\u0012|\u001d+F]\u001e\u007f\u0018ka\u007f\u0012|\u0018b`@";
      g[1] = "\t)&\u0003\u0003*\u00153$_\u0019>\u00050oN\u001e-\u0003u\"B\u001c2\u00075%\u0003\u00156\u0015+ Y\u00127H\u0012\u0002B\u001c2\u00075%i\u0018,\u0016:5N\u0019:\u0014";
      g[2] = "%\u0010/\n9[;\u00185EZO?";
      g[3] = "%\u0003x1\u001ca;\u000bb~q{#\u000ek3F} \f";
      g[4] = "+4V'No7.T{T{'-\u001fjSh!hRfQw%(U'}x72Ch_n\u0007)\\d]t ";
      g[5] = ",>Rm$(Y\u001eYb5g$\u0006Je<.L";
      g[6] = "1i#Z(O:f2\u0015UW)a;\\";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = "}Wt>n\rc_nq\t\frDc+/\n";
      g[9] = "\f\u000b\u0004h\u000e\u000b\u0007\u0004\u0015'o\u0005\f\u000f\u0011}";
      g[10] = ")4h[T\u0016\";y\u0014.\u00121:i[\u0018\u0016&";
      g[11] = "&[E\u0012<4S{N\u001d-{.c]\u001a$2F";
      g[12] = "H\u0007Li/vT\u001dN55bD\u001e\u0005$2qB[H(0nF\u001bOi\u001elJ\u0018J)9GF\u0001J";
      g[13] = "]\u0007+;g<A\u001d)g}(Q\u001ebvz;W[/zx$S\u001b(;e;]\u0016)ff \\\u0012bVz$_\u0014\"qE;]\u0016)ff&@";
      g[14] = "\u000bV:\u0004,\f\u0015^ KQ\u001c\u0015";
      g[15] = "\u001d\"ot\u0016\u0017\u0003*u;{\r\u001a3xgY\u0016\u00181";
      g[16] = ",B\"\u0000%q2J8Omq(@ \bdjhe!\u000fhp/L:";
      g[17] = "\t2'2tj\u0017:=}\u0016v\u0010'";
      g[18] = void.class;
      h[18] = "java/lang/Void";
      g[19] = "KW?\u001c\u0006aU_%SgdU_&\u0013Ix";
      g[20] = "*.F\u0003g^_\u000eM\fv\u0011\"\u0016^\u000b\u007fXJ";
      g[21] = "jeS8AYv\u007fQd[Mf|\u001au\\^`9XyTKlyS8z`jpSsA";
      g[22] = "U5_\u0007,u^:NHAu^'Z";
      g[23] = "2\u0005p\u001d)!9\naRu(>\bc\u001fsc\u0015\u0001r\u0014h)";
      g[24] = "_y\"A\nfTv3\u000eVoSt1CP$aa$E";
      g[25] = "nH\u0010W5\u0006\u001bh\u001bX$IGa\u001cZ&\u0004A*7S7\u000fZ`A";
      g[26] = ")\rARZj5\u0017C\u000e@~%\u0014\b\u001fGm#QE\u0013Er'\u0011BRXm)\u001cC\u000f[v(\u0018\b?Gr+\u001eH\u0018xm)\u001cC\u000f[v(\u0018u\u0015Ft";
      g[27] = "k\u0017\u0016vX)w\r\u0014*B=g\u000e_;E.aK\u001d7M;m\u000b\u0016vc\u0010k\u0002";
      g[28] = "\u0004 \u001e\"1\\q\u0000\u0015- \u0013\u0010\u000e\u001e&$Id";
      g[29] = "/y#\u0006\u0002p3c!Z\u0018d#`jK\u001fw%%'G\u001dh!e \u0006\u0011k.d0I\u0004l/e7\u00063j-f%F\u0014@8n']\u0004j2/\u0005Z\u0017p-n*\\";
      g[30] = "\u0003EH\u001aUxveC\u0015D7\u000b}P\u0012M~c";
      g[31] = ")+3(\u0016 \"$\"gY\"-%1(L%,$k\bV\",>$=Q#-";
      g[32] = "\u0001,\u0017H|9\u001d6\u0015\u0014f-\r5^\u0005b%\u000b0\u0004Ho<\u0007p\u0005\u000f ;\u00070\u0014\tyb\r1\u001e\u0012k4\u001ap3\t`8\u000b&\u0004'm8\u00071\u001e";
      g[33] = "\bW.p&<\u0016_4?I;\u0010W!b";
      g[34] = "(5VF2\u0003]\u0015]I#L<\u001bVB'\u0016H";
      g[35] = "\u00179t\u000e:C\u000b#vR W\u001b =C'D\u001depO%[\u0019%w\u000e)X\u0016$gA<_\u0017%`\u000e\u000bY\u0015&rN,s\u0000.pU<Y\n";
      g[36] = "1MC#G\u001fDmH,VP9u[+_\u0019Q";
      g[37] = "Z\fmir\u0018/,ffcWB,f{wB";
      g[38] = "/U~\u000e [Zuu\u00011\u0014\u0006|r\u00033Y\u00007@\u0016&_O";
      g[39] = "7ls!\u0014%{7%>l3s7y,lt48i(\u00018onvP\u0014rf0u`\u0017,28\u0018";
      g[40] = ">0QP^P1jQ`\u0004\t08D\u001a`\u0003!m\u0019\u001f\rS2kH";
      g[41] = "@S\u0016;\u0000kMZ\u0015`;wU+\u0017'ZyH\u000b\u00068VXT\u0005\t\\U'T\u0005W!X.W^la\u0003dL^WmT.\u001fb";
      g[42] = "\u001c\u001d\u0018z*\r\u0019\u000b\u0001?P\u0001\b>\u0019d7\u001c\u001a\u000b\u001ee68\t\u001a\u0004o6\u001cs\u0019Nx7[\u000e\u0014G{l`NO\r`l[B\u0018G3P";
      g[43] = "udU@U\u0018z>Up\u0004KhM@\u0019\u0017[nnVp\u0000Id<K\u001e\u0016^lr-";
      g[44] = "tGn6TXyNmmoJw\nX<\u0004As\fy=*Hf\u0016s=\u0014%z\bl,\u0001\u0015%\u000ewoo";
      g[45] = "h2y8]F~%qv;I\u007f0snGOy]4dWX3-k\u007f\u0001D\u0003";
      g[46] = "\rW*iC-\u0013\u000fu|2&\u0004Mfj2'\u0003\u0005hjT9[Z}\u001b";
      g[47] = "*\u0019#\u00147V<\u000e+ZQQ-\u001a\u001aO58{\u0018h\u0013=F=\u0007.QQ\u0005y\u00041\u0017j\t.Nb+";
      g[48] = "Rkca\u001c\r\bu,$`\u0006\u0003|2D\u001d\u0002)};z\t\u000e\u000e\u001ab \u000b\u0019\u001aw.{]\u0006b*/\"\u001e\u0014\u0007p1m[h";
      g[49] = "<_\u000bak\u0015iH\u0000c[\u001dkS3;:\u001b}B\u0001_#HkL\u0017o \u0016?Dz";
      g[50] = "e\u001bR\u000eM){C\r\u001b<(gy\\\u0005CqmI\u0005\u001dZ%\t\u0015\u0000LN>o\u000bX\u0013[O";
      g[51] = "h:,'\u0012\u0015m,5bh\u0003j,\u00024\u0003\u0015|+*5\f\u0015\u0007ms-\nD<a$gYxkm -\u0005\u0019\u007f6%1h";
      g[52] = "U]4\u001fJ#HP*\u0000-p4\u0002j\n\\$YN1\\C\\\b\u0001>\u0010U1DZh\u000f-";
      g[53] = "\u0013\u000b\u0016?>$IQC<O;C\u000b\u0000;4E\u0010\u0001Fn#;V\u001e\u0000,O";
      g[54] = "Qm)s\bE\u0004z\"q8M\u0006a\u00030Ri\fx=$^N\u0010\u001d3\"H\u001d\rs%5@Sk";
      g[55] = "8\u0013W5\b\u0005=\u0005Npr\u0007:\u0005y+\u0014\u000f+\u0010L,\u0015\u000eW\u0017\u00017\u0015S*\u001a\b4Nh3\u0018P'\u0019\u0016l\u001d\u000epr";
      g[56] = "rZQ*qqh\tW>\u0015#\u0017\f\u0004(dwz@_~{\u000f+\u000fP2mbgT\u0006-\u0015";
      g[57] = "0\u0004\fr\u0018d1PB6{i-{\\w\u0007\u00001\u0004\u0007<\u001ba<OV1{k9O\u0002j\u0015}.GL\f";
      g[58] = "\u0013Oi\u0006T\u001eIQ&C(\u0000NB\f\u0011R\u0016EBTHYF]B1\u0012G\t\u0018>8EC\tN_,\u001eF\u0015#";
      g[59] = "\u0013\\n\u0002YYI\u0006;\u0001([GI^\u0006T8\u001bGzP\u0015C\u0011[}\u0002(";
      g[60] = "~{\u0017\u000eT\u0010q!\u0017>\u0001Izy\u0006X\u0006ve{\u0004S\u0011Uxfo\u000f\f@fa\u001e\u0001\u000fI\"";
      g[61] = "7_Dn@]m\u0005\u0011m1ScG/9HC0_\u001f`PZd;\u0011~N\u0002j\u000bHfWV\u000e";
      g[62] = "p9Ow#\u001b%.Du\u0013ǁJ1\u0004$p\u0011z2Zpx|";
      g[63] = "c\u000eEBCC9\u0010\n\u0007?O?\u0013=QCF4\u0013xSUA+\u0005\u0015VCXn\u007f\u0013SO\u00195\u0011\u0005DGWS\u0013EWMK2\u0007\u001eRQ&";
      g[64] = "vWc\u00144/i\u0012w\bU>{\u0011O\u0000-<P\u0004v\u001cUm)\u0006b\t8!rP}q";
      g[65] = "A<IMK1\rg\u001fR31\u0004~KXH\u001d\u0012eEF^\u0017\u0014xO<\u000fc\u0016rZQC8@m\"\u0001\u000b.\u001f?\u0019\r\\dL\u0003";
      g[66] = "D=\\@%*\u001b&\n\\\u0015<\u0014.L0+#\u0006`T\u0000r;\u001f40";
      g[67] = "8Hx/\u0000o7\u0012x\u001fR0\"WicU14U\u0000&\u000fa7\u0016;mA34";
      g[68] = "\u001dDB\b\u001bB\u0018R[MaN\tgN\u001b\fT\tOO\u0014\f/O\u0016W\u0012]\u0014CA\u001dAa";
      g[69] = "2dN\u0001bzhz\u0001D\u001epoi(\u0002tTep\u0016\u0016xsy\u0015\u0018\u0010n d{\u000e\u0007fn\u0002";
      g[70] = "mK}Xy[+T;\u001a\u0015D+H<\tiB-%{\u0003yUgU$\u0018/IW";
      g[71] = "-@VPj9 IU\u000bQ+.\rwJ))9\u001aH^*?C\u001f\u001dM6\u007f>\u0012\u0014NmD";
      g[72] = "nN\\^T\"1U\nBd2:VvC\u0014.S\u0010\b\\\u0006nh\u001c_\u0016UR";
      g[73] = "j_{\u000e=L`C|\\\u0000V'M~\\|P! 9VlGkPfM:[[";
      g[74] = "_b>IF\u0006\u0003|t\u001b%\nD`)\\%[\u0001q?^H\u0017Z' &B\\\u0004*.GO\u0017U'NJ\u0018\fLw/^C\tP\u001a";
      g[75] = "M\u0011\fmIT\u0017KYn8M\t\tg:AJJ\u0011WcYS\u001euY}G\u000b\u0010E\u0000e^_tK\u001e{\u0006QD\u0012\u0006bR5";
      g[76] = "\u001b}m\r'9Njf\u000f\u00171LqZZr3!1#Xf&L}x\u000ey^";
      g[77] = "Xx\u007fdW$Now*1#_{\u000feH5\rs?<P,Y\u00172cC(\u000f,>4\t{3";
      g[78] = "r-\u001ct8(o1\u0019dY/x.\u0018bY)+'\u0006bi*us\u000e\u000f";
      g[79] = "\f2:.5\t\u0003h:\u001eqZ\u000249bfM#8+bvM\u0000Uxnz\t]2-yq\u000bm9\u007fuyZ\f-$pe7";
      g[80] = "5Qps2vl\tys_l/\nP~:r;\u0006w\u0019'-?\u0003v)$sk\u000b\u001b";
      g[81] = "W\u001801y:R\u000e)t\u00038U\u000e\u000f y>]\u001f+$y\u000bI\n:2\u0003/F\u001c;;xmX\u000e:I";
      g[82] = "#>\u0018PfR,d\u0018`3\u0016/0\u001c\r\u0013\u000b'<\t\u00064 +%\t`b\u001c3gP\u00077\u000b8e`P)Q<%\u0005\n7\u001eyY";
      g[83] = "\u001c?'pbQ\u0013e'@5oB3!85\t\u0016e0:\\P\u0016&'):\u0004@7%@";
      g[84] = "uJ\u0007\u0016\tVz\u0010\u0007&͍h-I\u0014OF\tw\u0013AL";
      g[85] = "RP\fT-\u0003WF\u0015\u0011W\u0001PF$A1\u0003G[\u0000t>\u0014T_\u0006P:\u0014aK\u0013A,nD@\u000bO&QXZ\u0016\u0015W";
      g[86] = "P\u0014*<YdC\u00065,;o^\u001c=;Ae_\u0016E8\nmZ\u0007|hR{@y,?Tj[\u0019?-Kz9";
      g[87] = "Zw\u0014xPf\u0000i[=,l\u0007zbaIf\u0003`E\u0006\u0016s\u001b8\u0019aCd\u0010:)";
      g[88] = "Fn\u00194IpI4\u0019\u0004\u0018#[B\u0006a\u0012'Ae9~\u0010%Jr\u001ac\rN\u0016o\u000f}\n?\u0018l\u00069w";
      g[89] = "?_C\f@;)HKB&.3JO3O8;^QS\\*$N3_\u001b>&]RK@;:0";
      g[90] = "q\u0010%)T\u001f|\u0019&ro\fx[\u0019'\n\u000f\u001f\u001d`%\u001e\u001arQ;s\u0001bq\u0010%)T\u001f|\u0019&ro";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      }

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

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = var13;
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
            var12 = b(685230595919975L, 0L);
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
      }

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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = h[var4];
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
            g[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(685230595919975L, 0L);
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
                  g[var4] = var19;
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
            var23 = b(685230595919975L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 121 && var8 != 219 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 67) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 121) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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
         throw new RuntimeException("org/rusherhack/core/command/CommandManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
