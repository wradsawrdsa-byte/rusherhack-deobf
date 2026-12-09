package org.rusherhack.core.command;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.dispatch.StringCommandDispatcher;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILogger;

public class CommandManager implements ICommandManager {
   public ICommandDispatcher<?> dispatcher;
   public final ILogger logger;
   private final Map<AbstractCommand, CommandData> TextHudElementImpl3;
   public final CommandProcessor commandProcessor;

   public CommandManager(CommandProcessor var1, ICommandDispatcher<?> var2, ILogger var3) {
      ICommandDispatcher var11 = var2;
      CommandManager var12 = this;
      super();
      var12.TextHudElementImpl3 = new HashMap<>();
      var12.logger = var3;
      if (var11 == null) {
         var11 = new StringCommandDispatcher(var12);
      }

      var12.commandProcessor = var1;
      ICommandDispatcher var10 = var11;
      var12.dispatcher = var10;
   }

   public CommandManager(CommandProcessor var1, ILogger var2) {
      ILogger var3 = var2;
      CommandManager var4 = this;
      this(var1, null, var3);
   }

   public CommandManager(ILogger var1) {
      ILogger var2 = var1;
      CommandManager var3 = this;
      this(new CommandProcessor(), null, var2);
   }

   @Override
   public String getPrefix() {
      return "";
   }

   public CommandProcessor getCommandProcessor() {
      return this.commandProcessor;
   }

   public List<AbstractCommand> getFeatures() {
      CommandManager var3 = this;
      ArrayList var10001 = new ArrayList();
      this(Map.keySet());
      ArrayList var4 = var10001;
      List.sort(Comparator.comparing(INamed::getName));
      return var4;
   }

   public ILogger getLogger() {
      return this.logger;
   }

   public CommandData createCommandData(AbstractCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 5
      // 003: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
      // 006: new org/rusherhack/core/command/CommandData
      // 009: dup
      // 00a: aload 1
      // 00b: invokespecial org/rusherhack/core/command/CommandData.<init> (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 00e: astore 7
      // 010: astore 4
      // 012: new java/util/ArrayList
      // 015: dup
      // 016: invokespecial java/util/ArrayList.<init> ()V
      // 019: astore 8
      // 01b: aload 1
      // 01c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 01f: dup
      // 020: astore 0
      // 021: ifnull 04f
      // 024: aload 8
      // 026: aload 4
      // 028: ifnonnull 051
      // 02b: goto 035
      // 02e: checkcast java/lang/Throwable
      // 031: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 034: athrow
      // 035: aload 0
      // 036: invokestatic java/lang/Class.getDeclaredMethods ()[Ljava/lang/reflect/Method;
      // 039: checkcast [Ljava/lang/Object;
      // 03c: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 03f: checkcast java/util/Collection
      // 042: invokestatic java/util/List.addAll (Ljava/util/Collection;)Z
      // 045: aload 0
      // 046: invokestatic java/lang/Class.getSuperclass ()Ljava/lang/Class;
      // 049: astore 0
      // 04a: pop
      // 04b: aload 0
      // 04c: goto 021
      // 04f: aload 8
      // 051: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 054: astore 8
      // 056: aload 8
      // 058: invokestatic java/util/Iterator.hasNext ()Z
      // 05b: ifeq 363
      // 05e: aload 8
      // 060: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 063: checkcast java/lang/reflect/Method
      // 066: astore 0
      // 067: aload 0
      // 068: ldc org/rusherhack/core/command/annotations/CommandExecutor
      // 06a: checkcast java/lang/Class
      // 06d: invokestatic java/lang/reflect/Method.isAnnotationPresent (Ljava/lang/Class;)Z
      // 070: aload 4
      // 072: ifnonnull 370
      // 075: aload 4
      // 077: ifnonnull 0a9
      // 07a: goto 084
      // 07d: checkcast java/lang/Throwable
      // 080: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 083: athrow
      // 084: ifne 096
      // 087: goto 091
      // 08a: checkcast java/lang/Throwable
      // 08d: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 090: athrow
      // 091: aload 8
      // 093: goto 058
      // 096: aload 0
      // 097: aload 4
      // 099: ifnonnull 0c1
      // 09c: invokestatic java/lang/reflect/Method.isAccessible ()Z
      // 09f: goto 0a9
      // 0a2: checkcast java/lang/Throwable
      // 0a5: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a8: athrow
      // 0a9: ifne 0c0
      // 0ac: aload 0
      // 0ad: bipush 4
      // 0ae: bipush 5
      // 0af: ixor
      // 0b0: dup
      // 0b1: dup
      // 0b2: pop2
      // 0b3: invokestatic java/lang/reflect/Method.setAccessible (Z)V
      // 0b6: goto 0c0
      // 0b9: checkcast java/lang/Throwable
      // 0bc: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: ldc org/rusherhack/core/command/annotations/CommandExecutor
      // 0c3: checkcast java/lang/Class
      // 0c6: invokestatic java/lang/reflect/Method.getAnnotation (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
      // 0c9: checkcast org/rusherhack/core/command/annotations/CommandExecutor
      // 0cc: invokestatic org/rusherhack/core/command/annotations/CommandExecutor.subCommand ()[Ljava/lang/String;
      // 0cf: dup
      // 0d0: astore 6
      // 0d2: arraylength
      // 0d3: aload 4
      // 0d5: ifnonnull 0f6
      // 0d8: ifle 0f5
      // 0db: goto 0e5
      // 0de: checkcast java/lang/Throwable
      // 0e1: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e4: athrow
      // 0e5: bipush 4
      // 0e6: bipush 5
      // 0e7: ixor
      // 0e8: dup
      // 0e9: dup
      // 0ea: pop2
      // 0eb: goto 0f9
      // 0ee: checkcast java/lang/Throwable
      // 0f1: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f4: athrow
      // 0f5: bipush 0
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: pop2
      // 0f9: istore 9
      // 0fb: new java/util/ArrayList
      // 0fe: dup
      // 0ff: invokespecial java/util/ArrayList.<init> ()V
      // 102: astore 10
      // 104: aload 0
      // 105: ldc org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 107: checkcast java/lang/Class
      // 10a: invokestatic java/lang/reflect/Method.isAnnotationPresent (Ljava/lang/Class;)Z
      // 10d: aload 4
      // 10f: ifnonnull 1ee
      // 112: ifeq 1ec
      // 115: goto 11f
      // 118: checkcast java/lang/Throwable
      // 11b: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11e: athrow
      // 11f: aload 0
      // 120: ldc org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 122: checkcast java/lang/Class
      // 125: invokestatic java/lang/reflect/Method.getAnnotation (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
      // 128: checkcast org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 12b: astore 11
      // 12d: bipush 3
      // 12e: bipush 4
      // 12f: iand
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: dup
      // 134: istore 12
      // 136: aload 11
      // 138: invokestatic org/rusherhack/core/command/annotations/CommandExecutor$Argument.value ()[Ljava/lang/String;
      // 13b: arraylength
      // 13c: if_icmpge 1ec
      // 13f: aload 11
      // 141: invokestatic org/rusherhack/core/command/annotations/CommandExecutor$Argument.value ()[Ljava/lang/String;
      // 144: iload 12
      // 146: aaload
      // 147: astore 13
      // 149: aload 0
      // 14a: invokestatic java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 14d: iload 12
      // 14f: aaload
      // 150: astore 14
      // 152: bipush 2
      // 153: bipush 5
      // 154: iand
      // 155: bipush 1
      // 156: dup
      // 157: pop2
      // 158: istore 15
      // 15a: aload 14
      // 15c: ldc java/util/Optional
      // 15e: checkcast java/lang/Class
      // 161: invokestatic java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 164: aload 4
      // 166: ifnonnull 1ee
      // 169: aload 4
      // 16b: ifnonnull 1e9
      // 16e: goto 178
      // 171: checkcast java/lang/Throwable
      // 174: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 177: athrow
      // 178: ifeq 1cf
      // 17b: goto 185
      // 17e: checkcast java/lang/Throwable
      // 181: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 184: athrow
      // 185: aload 0
      // 186: invokestatic java/lang/reflect/Method.getGenericParameterTypes ()[Ljava/lang/reflect/Type;
      // 189: iload 12
      // 18b: aaload
      // 18c: invokestatic java/lang/reflect/Type.getTypeName ()Ljava/lang/String;
      // 18f: ldc "M"
      // 191: checkcast java/lang/String
      // 194: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 197: checkcast java/lang/String
      // 19a: invokestatic java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 19d: bipush 4
      // 19e: bipush 5
      // 19f: ixor
      // 1a0: dup
      // 1a1: dup
      // 1a2: pop2
      // 1a3: aaload
      // 1a4: ldc "O"
      // 1a6: checkcast java/lang/String
      // 1a9: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1ac: checkcast java/lang/String
      // 1af: invokestatic java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 1b2: bipush 3
      // 1b3: bipush 3
      // 1b4: ixor
      // 1b5: bipush 1
      // 1b6: dup
      // 1b7: pop2
      // 1b8: aaload
      // 1b9: invokestatic org/rusherhack/client/impl/db.a (Ljava/lang/String;)Ljava/lang/String;
      // 1bc: checkcast java/lang/String
      // 1bf: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 1c2: dup
      // 1c3: astore 16
      // 1c5: astore 14
      // 1c7: bipush 2
      // 1c8: bipush 3
      // 1c9: ixor
      // 1ca: dup
      // 1cb: dup
      // 1cc: pop2
      // 1cd: istore 15
      // 1cf: aload 10
      // 1d1: new org/rusherhack/core/command/CommandData$ArgumentData
      // 1d4: dup
      // 1d5: iload 12
      // 1d7: aload 13
      // 1d9: aload 14
      // 1db: iinc 12 1
      // 1de: iload 15
      // 1e0: invokespecial org/rusherhack/core/command/CommandData$ArgumentData.<init> (ILjava/lang/String;Ljava/lang/Class;Z)V
      // 1e3: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 1e6: pop
      // 1e7: iload 12
      // 1e9: goto 136
      // 1ec: iload 9
      // 1ee: ifeq 30f
      // 1f1: aload 7
      // 1f3: astore 11
      // 1f5: bipush 3
      // 1f6: bipush 4
      // 1f7: iand
      // 1f8: bipush 1
      // 1f9: dup
      // 1fa: pop2
      // 1fb: dup
      // 1fc: istore 12
      // 1fe: aload 6
      // 200: bipush 2
      // 201: bipush 5
      // 202: iand
      // 203: bipush 1
      // 204: dup
      // 205: pop2
      // 206: aaload
      // 207: ldc_w "Q"
      // 20a: checkcast java/lang/String
      // 20d: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 210: checkcast java/lang/String
      // 213: invokestatic java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 216: arraylength
      // 217: if_icmpge 2f8
      // 21a: aload 6
      // 21c: bipush 5
      // 21d: bipush 3
      // 21e: ishr
      // 21f: bipush 1
      // 220: dup
      // 221: pop2
      // 222: aaload
      // 223: ldc_w "Q"
      // 226: checkcast java/lang/String
      // 229: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 22c: checkcast java/lang/String
      // 22f: invokestatic java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 232: iload 12
      // 234: aaload
      // 235: astore 13
      // 237: aload 11
      // 239: aload 13
      // 23b: checkcast java/lang/String
      // 23e: invokestatic org/rusherhack/core/command/CommandData.findSubCommand (Ljava/lang/String;)Lorg/rusherhack/core/command/CommandData;
      // 241: dup
      // 242: astore 14
      // 244: aload 4
      // 246: ifnonnull 2fa
      // 249: aload 4
      // 24b: ifnonnull 2ee
      // 24e: goto 258
      // 251: checkcast java/lang/Throwable
      // 254: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 257: athrow
      // 258: ifnonnull 2e2
      // 25b: goto 265
      // 25e: checkcast java/lang/Throwable
      // 261: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 264: athrow
      // 265: aload 6
      // 267: arraylength
      // 268: anewarray 223
      // 26b: bipush 1
      // 26c: dup
      // 26d: pop2
      // 26e: astore 15
      // 270: bipush 5
      // 271: bipush 3
      // 272: ishr
      // 273: bipush 1
      // 274: dup
      // 275: pop2
      // 276: dup
      // 277: istore 16
      // 279: aload 6
      // 27b: arraylength
      // 27c: if_icmpge 2b8
      // 27f: aload 15
      // 281: aload 6
      // 283: iload 16
      // 285: dup_x1
      // 286: aaload
      // 287: ldc_w "Q"
      // 28a: checkcast java/lang/String
      // 28d: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 290: checkcast java/lang/String
      // 293: invokestatic java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 296: iload 12
      // 298: aaload
      // 299: iinc 16 1
      // 29c: aastore
      // 29d: iload 16
      // 29f: aload 4
      // 2a1: ifnonnull 2f5
      // 2a4: goto 2ae
      // 2a7: checkcast java/lang/Throwable
      // 2aa: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ad: athrow
      // 2ae: goto 279
      // 2b1: checkcast java/lang/Throwable
      // 2b4: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b7: athrow
      // 2b8: new org/rusherhack/core/command/CommandData
      // 2bb: dup
      // 2bc: aload 1
      // 2bd: aload 13
      // 2bf: aload 15
      // 2c1: invokespecial org/rusherhack/core/command/CommandData.<init> (Lorg/rusherhack/core/command/AbstractCommand;Ljava/lang/String;[Ljava/lang/String;)V
      // 2c4: dup
      // 2c5: astore 16
      // 2c7: aload 11
      // 2c9: dup_x1
      // 2ca: checkcast org/rusherhack/core/command/CommandData
      // 2cd: invokestatic org/rusherhack/core/command/CommandData.setParent (Lorg/rusherhack/core/command/CommandData;)V
      // 2d0: invokestatic org/rusherhack/core/command/CommandData.getSubCommands ()Ljava/util/List;
      // 2d3: aload 16
      // 2d5: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 2d8: aload 16
      // 2da: astore 11
      // 2dc: pop
      // 2dd: aload 4
      // 2df: ifnull 2f0
      // 2e2: aload 14
      // 2e4: goto 2ee
      // 2e7: checkcast java/lang/Throwable
      // 2ea: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ed: athrow
      // 2ee: astore 11
      // 2f0: iinc 12 1
      // 2f3: iload 12
      // 2f5: goto 1fe
      // 2f8: aload 11
      // 2fa: aload 0
      // 2fb: aload 10
      // 2fd: astore 21
      // 2ff: checkcast java/lang/reflect/Method
      // 302: aload 21
      // 304: checkcast java/util/List
      // 307: invokestatic org/rusherhack/core/command/CommandData.addMethod (Ljava/lang/reflect/Method;Ljava/util/List;)V
      // 30a: aload 4
      // 30c: ifnull 056
      // 30f: aload 7
      // 311: aload 0
      // 312: aload 10
      // 314: astore 22
      // 316: checkcast java/lang/reflect/Method
      // 319: aload 22
      // 31b: checkcast java/util/List
      // 31e: invokestatic org/rusherhack/core/command/CommandData.addMethod (Ljava/lang/reflect/Method;Ljava/util/List;)V
      // 321: goto 056
      // 324: astore 6
      // 326: aload 5
      // 328: checkcast org/rusherhack/core/command/CommandManager
      // 32b: getfield org/rusherhack/core/command/CommandManager.logger Lorg/rusherhack/core/logging/ILogger;
      // 32e: aload 1
      // 32f: invokestatic org/rusherhack/core/command/AbstractCommand.getName ()Ljava/lang/String;
      // 332: ldc_w "Failed to register command "
      // 335: swap
      // 336: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 33b: bipush 3
      // 33c: bipush 1
      // 33d: ishr
      // 33e: dup
      // 33f: dup
      // 340: pop2
      // 341: anewarray 4
      // 344: bipush 1
      // 345: dup
      // 346: pop2
      // 347: dup
      // 348: bipush 3
      // 349: bipush 3
      // 34a: ixor
      // 34b: bipush 1
      // 34c: dup
      // 34d: pop2
      // 34e: aload 6
      // 350: aastore
      // 351: astore 23
      // 353: checkcast java/lang/String
      // 356: aload 23
      // 358: checkcast [Ljava/lang/Object;
      // 35b: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 35e: aload 4
      // 360: ifnull 056
      // 363: aload 1
      // 364: invokestatic org/rusherhack/core/command/AbstractCommand.getSubCommands ()Ljava/util/List;
      // 367: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 36a: dup
      // 36b: astore 8
      // 36d: invokestatic java/util/Iterator.hasNext ()Z
      // 370: ifeq 3a5
      // 373: aload 8
      // 375: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 378: checkcast org/rusherhack/core/command/AbstractCommand
      // 37b: astore 0
      // 37c: aload 5
      // 37e: aload 0
      // 37f: checkcast org/rusherhack/core/command/AbstractCommand
      // 382: invokestatic org/rusherhack/core/command/CommandManager.createCommandData (Lorg/rusherhack/core/command/AbstractCommand;)Lorg/rusherhack/core/command/CommandData;
      // 385: aload 4
      // 387: ifnonnull 3a7
      // 38a: astore 6
      // 38c: aload 8
      // 38e: aload 6
      // 390: aload 7
      // 392: dup_x1
      // 393: checkcast org/rusherhack/core/command/CommandData
      // 396: invokestatic org/rusherhack/core/command/CommandData.setParent (Lorg/rusherhack/core/command/CommandData;)V
      // 399: invokestatic org/rusherhack/core/command/CommandData.getSubCommands ()Ljava/util/List;
      // 39c: aload 6
      // 39e: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 3a1: pop
      // 3a2: goto 36d
      // 3a5: aload 7
      // 3a7: areturn
      // try (47 -> 64): 393 java/lang/Throwable
      // try (66 -> 392): 393 java/lang/Throwable
   }

   @Override
   public ICommandDispatcher<?> getDispatcher() {
      return this.dispatcher;
   }

   public void registerFeature(AbstractCommand var1) {
      CommandData var5 = createCommandData(var1);
      Map.put(var1, var5);
   }

   public CommandData getCommandData(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      return (CommandData)Map.get(var2);
   }

   @Override
   public Optional<AbstractCommand> getFeature(String var1) {
      AbstractCommand.Ƶ();
      Set var10002 = Map.keySet();
      Iterator var5 = Set.iterator();
      Set var4 = var10002;

      label43:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         label41:
         while (var10003 != false) {
            var10003 = var5;
            AbstractCommand var9 = (AbstractCommand)Iterator.next();
            String[] var7;
            int var8 = (var7 = AbstractCommand.getAliases()).length;
            String var10005 = 2 & 5;
            boolean var10007 = true;

            while (true) {
               String var10 = var10005;

               while (true) {
                  if (!(var10005 < var8)) {
                     continue label43;
                  }

                  var10005 = var7[var10];
                  boolean var10006 = String.equalsIgnoreCase(var1);
                  if (var4 != null) {
                     break;
                  }

                  if (var4 != null) {
                     continue label41;
                  }

                  if (var4 == null) {
                     if (var10006) {
                        return Optional.of(var9);
                     }

                     var10++;
                  }
               }
            }
         }

         return Optional.empty();
      }
   }

   public CommandData getCommandData(String var1) {
      AbstractCommand.Ƶ();
      Collection var10002 = Map.values();
      Iterator var5 = Collection.iterator();
      Collection var4 = var10002;

      label43:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         label41:
         while (var10003 != false) {
            var10003 = var5;
            CommandData var9 = (CommandData)Iterator.next();
            CommandData.getCommand();
            String[] var7;
            int var8 = (var7 = AbstractCommand.getAliases()).length;
            String var10006 = 2 & 5;
            boolean var10008 = true;

            while (true) {
               String var10 = var10006;

               while (true) {
                  if (!(var10006 < var8)) {
                     continue label43;
                  }

                  var10006 = var7[var10];
                  boolean var10007 = String.equalsIgnoreCase(var1);
                  if (var4 != null) {
                     break;
                  }

                  if (var4 != null) {
                     continue label41;
                  }

                  if (var4 == null) {
                     if (var10007) {
                        return var9;
                     }

                     var10++;
                  }
               }
            }
         }

         return null;
      }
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
}
