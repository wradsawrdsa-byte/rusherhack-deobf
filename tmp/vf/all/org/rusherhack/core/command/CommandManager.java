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
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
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
   private static final long b = C_D10D50.a(-5986809080580200105L, -1343626924883686348L, MethodHandles.lookup().lookupClass()).a(77798558663122L);
   private static final String c;
   private static final Object[] g = new Object[91];
   private static final String[] h = new String[91];

   public CommandManager(CommandProcessor var1, ICommandDispatcher<?> var2, ILogger var3) {
      long var4 = b ^ 74582558228946L;
      Object var6 = var2;
      super();
      this.Ͳ = new HashMap<>();
      this.logger = var3;
      if (var2 == null) {
         var6 = new StringCommandDispatcher(this);
      }

      this.commandProcessor = var1;
      long var10002 = -520184656683473099L;
      this.dispatcher = (ICommandDispatcher<?>)var6;
   }

   public CommandManager(CommandProcessor var1, ILogger var2) {
      this(var1, null, var2);
   }

   public CommandManager(ILogger var1) {
      this(new CommandProcessor(), null, var1);
   }

   @Override
   public String getPrefix() {
      return "";
   }

   public CommandProcessor getCommandProcessor() {
      long var1 = b ^ 93277802642952L;
      long var10001 = -8718395966121786916L;
      return this.commandProcessor;
   }

   public List<AbstractCommand> getFeatures() {
      long var1 = b ^ 43581674664254L;
      long var10003 = -8633870420302452519L;
      var10003 = -8631806476562967437L;
      ArrayList var4;
      ArrayList var10000 = var4 = new ArrayList<>(this.Ͳ.keySet());
      Function var10001 = INamed::getName;
      long var10002 = -8633745721800052845L;
      Comparator var5 = Comparator.comparing(var10001);
      var10002 = -8634222003107185501L;
      var10000.sort(var5);
      return var4;
   }

   public ILogger getLogger() {
      long var1 = b ^ 130070587152552L;
      long var10001 = -6798402285024840946L;
      return this.logger;
   }

   public CommandData createCommandData(AbstractCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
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
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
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
      // 02f: ifnull 07a
      // 032: aload 8
      // 034: aload 4
      // 036: ifnonnull 07c
      // 039: goto 049
      // 03c: ldc2_w 3606759280736393715
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: checkcast java/lang/Throwable
      // 045: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 048: athrow
      // 049: aload 0
      // 04a: ldc2_w 3607975300846107215
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: invokevirtual java/lang/Class.getDeclaredMethods ()[Ljava/lang/reflect/Method;
      // 053: ldc2_w 3609428517780387590
      // 056: lload 2
      // 057: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w 3608165822010669694
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: checkcast java/util/Collection
      // 065: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 06a: aload 0
      // 06b: ldc2_w 3605356527837629181
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual java/lang/Class.getSuperclass ()Ljava/lang/Class;
      // 074: astore 0
      // 075: pop
      // 076: aload 0
      // 077: goto 02f
      // 07a: aload 8
      // 07c: ldc2_w 3608066721193264192
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 087: astore 8
      // 089: aload 8
      // 08b: ldc2_w 3605985388817811837
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 096: ifeq 4c2
      // 099: aload 8
      // 09b: ldc2_w 3605575393911891064
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a6: checkcast java/lang/reflect/Method
      // 0a9: astore 0
      // 0aa: aload 0
      // 0ab: ldc org/rusherhack/core/command/annotations/CommandExecutor
      // 0ad: ldc2_w 3608371365431496086
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/Class
      // 0b6: invokevirtual java/lang/reflect/AccessibleObject.isAnnotationPresent (Ljava/lang/Class;)Z
      // 0b9: aload 4
      // 0bb: ifnonnull 4e5
      // 0be: aload 4
      // 0c0: ifnonnull 10a
      // 0c3: goto 0d3
      // 0c6: ldc2_w 3606759280736393715
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/Throwable
      // 0cf: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d2: athrow
      // 0d3: ifne 0eb
      // 0d6: goto 0e6
      // 0d9: ldc2_w 3606759280736393715
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast java/lang/Throwable
      // 0e2: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e5: athrow
      // 0e6: aload 8
      // 0e8: goto 08b
      // 0eb: aload 0
      // 0ec: aload 4
      // 0ee: ifnonnull 12e
      // 0f1: ldc2_w 3605174333919050188
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual java/lang/reflect/AccessibleObject.isAccessible ()Z
      // 0fa: goto 10a
      // 0fd: ldc2_w 3606759280736393715
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/Throwable
      // 106: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 109: athrow
      // 10a: ifne 12d
      // 10d: aload 0
      // 10e: bipush 4
      // 10f: bipush 5
      // 110: ixor
      // 111: dup
      // 112: dup
      // 113: pop2
      // 114: ldc2_w 3609007834562542014
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 11d: goto 12d
      // 120: ldc2_w 3606759280736393715
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: checkcast java/lang/Throwable
      // 129: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12c: athrow
      // 12d: aload 0
      // 12e: ldc org/rusherhack/core/command/annotations/CommandExecutor
      // 130: ldc2_w 3608724226926362012
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast java/lang/Class
      // 139: invokevirtual java/lang/reflect/Method.getAnnotation (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
      // 13c: checkcast org/rusherhack/core/command/annotations/CommandExecutor
      // 13f: ldc2_w 3606544853031493177
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: invokeinterface org/rusherhack/core/command/annotations/CommandExecutor.subCommand ()[Ljava/lang/String; 1
      // 14a: dup
      // 14b: astore 6
      // 14d: arraylength
      // 14e: aload 4
      // 150: ifnonnull 17d
      // 153: ifle 17c
      // 156: goto 166
      // 159: ldc2_w 3606759280736393715
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast java/lang/Throwable
      // 162: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 165: athrow
      // 166: bipush 4
      // 167: bipush 5
      // 168: ixor
      // 169: dup
      // 16a: dup
      // 16b: pop2
      // 16c: goto 180
      // 16f: ldc2_w 3606759280736393715
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast java/lang/Throwable
      // 178: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17b: athrow
      // 17c: bipush 0
      // 17d: bipush 1
      // 17e: dup
      // 17f: pop2
      // 180: istore 9
      // 182: new java/util/ArrayList
      // 185: dup
      // 186: invokespecial java/util/ArrayList.<init> ()V
      // 189: astore 10
      // 18b: aload 0
      // 18c: ldc_w org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 18f: ldc2_w 3608371365431496086
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: checkcast java/lang/Class
      // 198: invokevirtual java/lang/reflect/AccessibleObject.isAnnotationPresent (Ljava/lang/Class;)Z
      // 19b: aload 4
      // 19d: ifnonnull 2e8
      // 1a0: ifeq 2e6
      // 1a3: goto 1b3
      // 1a6: ldc2_w 3606759280736393715
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast java/lang/Throwable
      // 1af: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b2: athrow
      // 1b3: aload 0
      // 1b4: ldc_w org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 1b7: ldc2_w 3608724226926362012
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast java/lang/Class
      // 1c0: invokevirtual java/lang/reflect/Method.getAnnotation (Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
      // 1c3: checkcast org/rusherhack/core/command/annotations/CommandExecutor$Argument
      // 1c6: astore 11
      // 1c8: bipush 3
      // 1c9: bipush 4
      // 1ca: iand
      // 1cb: bipush 1
      // 1cc: dup
      // 1cd: pop2
      // 1ce: dup
      // 1cf: istore 12
      // 1d1: aload 11
      // 1d3: ldc2_w 3605890769830108670
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokeinterface org/rusherhack/core/command/annotations/CommandExecutor$Argument.value ()[Ljava/lang/String; 1
      // 1de: arraylength
      // 1df: if_icmpge 2e6
      // 1e2: aload 11
      // 1e4: ldc2_w 3605890769830108670
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokeinterface org/rusherhack/core/command/annotations/CommandExecutor$Argument.value ()[Ljava/lang/String; 1
      // 1ef: iload 12
      // 1f1: aaload
      // 1f2: astore 13
      // 1f4: aload 0
      // 1f5: ldc2_w 3606655290118168800
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 1fe: iload 12
      // 200: aaload
      // 201: astore 14
      // 203: bipush 2
      // 204: bipush 5
      // 205: iand
      // 206: bipush 1
      // 207: dup
      // 208: pop2
      // 209: istore 15
      // 20b: aload 14
      // 20d: ldc_w java/util/Optional
      // 210: ldc2_w 3608307559050824516
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: checkcast java/lang/Class
      // 219: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 21c: aload 4
      // 21e: ifnonnull 2e8
      // 221: aload 4
      // 223: ifnonnull 2e3
      // 226: goto 236
      // 229: ldc2_w 3606759280736393715
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: checkcast java/lang/Throwable
      // 232: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 235: athrow
      // 236: ifeq 2c1
      // 239: goto 249
      // 23c: ldc2_w 3606759280736393715
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: checkcast java/lang/Throwable
      // 245: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 248: athrow
      // 249: aload 0
      // 24a: ldc2_w 3606336665132006716
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual java/lang/reflect/Method.getGenericParameterTypes ()[Ljava/lang/reflect/Type;
      // 253: iload 12
      // 255: aaload
      // 256: ldc2_w 3605415042383181468
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokeinterface java/lang/reflect/Type.getTypeName ()Ljava/lang/String; 1
      // 261: ldc_w "M"
      // 264: ldc2_w 3608566544337461139
      // 267: lload 2
      // 268: pop2
      // 269: pop2
      // 26a: checkcast java/lang/String
      // 26d: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 270: ldc2_w 3607636903371600838
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: checkcast java/lang/String
      // 279: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 27c: bipush 4
      // 27d: bipush 5
      // 27e: ixor
      // 27f: dup
      // 280: dup
      // 281: pop2
      // 282: aaload
      // 283: ldc_w "O"
      // 286: ldc2_w 3609382179142701353
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: checkcast java/lang/String
      // 28f: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 292: ldc2_w 3607636903371600838
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: checkcast java/lang/String
      // 29b: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 29e: bipush 3
      // 29f: bipush 3
      // 2a0: ixor
      // 2a1: bipush 1
      // 2a2: dup
      // 2a3: pop2
      // 2a4: aaload
      // 2a5: invokestatic org/rusherhack/client/impl/C_82420B.a (Ljava/lang/String;)Ljava/lang/String;
      // 2a8: ldc2_w 3607310237638179203
      // 2ab: lload 2
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: checkcast java/lang/String
      // 2b1: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 2b4: dup
      // 2b5: astore 16
      // 2b7: astore 14
      // 2b9: bipush 2
      // 2ba: bipush 3
      // 2bb: ixor
      // 2bc: dup
      // 2bd: dup
      // 2be: pop2
      // 2bf: istore 15
      // 2c1: aload 10
      // 2c3: new org/rusherhack/core/command/CommandData$ArgumentData
      // 2c6: dup
      // 2c7: iload 12
      // 2c9: aload 13
      // 2cb: aload 14
      // 2cd: iinc 12 1
      // 2d0: iload 15
      // 2d2: invokespecial org/rusherhack/core/command/CommandData$ArgumentData.<init> (ILjava/lang/String;Ljava/lang/Class;Z)V
      // 2d5: ldc2_w 3605793214149760842
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2e0: pop
      // 2e1: iload 12
      // 2e3: goto 1d1
      // 2e6: iload 9
      // 2e8: ifeq 467
      // 2eb: aload 7
      // 2ed: astore 11
      // 2ef: bipush 3
      // 2f0: bipush 4
      // 2f1: iand
      // 2f2: bipush 1
      // 2f3: dup
      // 2f4: pop2
      // 2f5: dup
      // 2f6: istore 12
      // 2f8: aload 6
      // 2fa: bipush 2
      // 2fb: bipush 5
      // 2fc: iand
      // 2fd: bipush 1
      // 2fe: dup
      // 2ff: pop2
      // 300: aaload
      // 301: ldc_w "Q"
      // 304: ldc2_w 3608566544337461139
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: checkcast java/lang/String
      // 30d: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 310: ldc2_w 3607636903371600838
      // 313: lload 2
      // 314: pop2
      // 315: pop2
      // 316: checkcast java/lang/String
      // 319: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 31c: arraylength
      // 31d: if_icmpge 44e
      // 320: aload 6
      // 322: bipush 5
      // 323: bipush 3
      // 324: ishr
      // 325: bipush 1
      // 326: dup
      // 327: pop2
      // 328: aaload
      // 329: ldc_w "Q"
      // 32c: ldc2_w 3609382179142701353
      // 32f: lload 2
      // 330: pop2
      // 331: pop2
      // 332: checkcast java/lang/String
      // 335: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 338: ldc2_w 3607636903371600838
      // 33b: lload 2
      // 33c: pop2
      // 33d: pop2
      // 33e: checkcast java/lang/String
      // 341: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 344: iload 12
      // 346: aaload
      // 347: astore 13
      // 349: aload 11
      // 34b: aload 13
      // 34d: ldc2_w 3608809095487210621
      // 350: lload 2
      // 351: pop2
      // 352: pop2
      // 353: checkcast java/lang/String
      // 356: invokevirtual org/rusherhack/core/command/CommandData.findSubCommand (Ljava/lang/String;)Lorg/rusherhack/core/command/CommandData;
      // 359: dup
      // 35a: astore 14
      // 35c: aload 4
      // 35e: ifnonnull 450
      // 361: aload 4
      // 363: ifnonnull 444
      // 366: goto 376
      // 369: ldc2_w 3606759280736393715
      // 36c: lload 2
      // 36d: pop2
      // 36e: pop2
      // 36f: checkcast java/lang/Throwable
      // 372: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 375: athrow
      // 376: ifnonnull 432
      // 379: goto 389
      // 37c: ldc2_w 3606759280736393715
      // 37f: lload 2
      // 380: pop2
      // 381: pop2
      // 382: checkcast java/lang/Throwable
      // 385: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 388: athrow
      // 389: aload 6
      // 38b: arraylength
      // 38c: anewarray 301
      // 38f: bipush 1
      // 390: dup
      // 391: pop2
      // 392: astore 15
      // 394: bipush 5
      // 395: bipush 3
      // 396: ishr
      // 397: bipush 1
      // 398: dup
      // 399: pop2
      // 39a: dup
      // 39b: istore 16
      // 39d: aload 6
      // 39f: arraylength
      // 3a0: if_icmpge 3f4
      // 3a3: aload 15
      // 3a5: aload 6
      // 3a7: iload 16
      // 3a9: dup_x1
      // 3aa: aaload
      // 3ab: ldc_w "Q"
      // 3ae: ldc2_w 3608566544337461139
      // 3b1: lload 2
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: checkcast java/lang/String
      // 3b7: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 3ba: ldc2_w 3607636903371600838
      // 3bd: lload 2
      // 3be: pop2
      // 3bf: pop2
      // 3c0: checkcast java/lang/String
      // 3c3: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 3c6: iload 12
      // 3c8: aaload
      // 3c9: iinc 16 1
      // 3cc: aastore
      // 3cd: iload 16
      // 3cf: aload 4
      // 3d1: ifnonnull 44b
      // 3d4: goto 3e4
      // 3d7: ldc2_w 3606759280736393715
      // 3da: lload 2
      // 3db: pop2
      // 3dc: pop2
      // 3dd: checkcast java/lang/Throwable
      // 3e0: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3e3: athrow
      // 3e4: goto 39d
      // 3e7: ldc2_w 3606759280736393715
      // 3ea: lload 2
      // 3eb: pop2
      // 3ec: pop2
      // 3ed: checkcast java/lang/Throwable
      // 3f0: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3f3: athrow
      // 3f4: new org/rusherhack/core/command/CommandData
      // 3f7: dup
      // 3f8: aload 1
      // 3f9: aload 13
      // 3fb: aload 15
      // 3fd: invokespecial org/rusherhack/core/command/CommandData.<init> (Lorg/rusherhack/core/command/AbstractCommand;Ljava/lang/String;[Ljava/lang/String;)V
      // 400: dup
      // 401: astore 16
      // 403: aload 11
      // 405: dup_x1
      // 406: ldc2_w 3609517141668747441
      // 409: lload 2
      // 40a: pop2
      // 40b: pop2
      // 40c: checkcast org/rusherhack/core/command/CommandData
      // 40f: invokevirtual org/rusherhack/core/command/CommandData.setParent (Lorg/rusherhack/core/command/CommandData;)V
      // 412: ldc2_w 3605244420155466804
      // 415: lload 2
      // 416: pop2
      // 417: pop2
      // 418: invokevirtual org/rusherhack/core/command/CommandData.getSubCommands ()Ljava/util/List;
      // 41b: aload 16
      // 41d: ldc2_w 3605793214149760842
      // 420: lload 2
      // 421: pop2
      // 422: pop2
      // 423: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 428: aload 16
      // 42a: astore 11
      // 42c: pop
      // 42d: aload 4
      // 42f: ifnull 446
      // 432: aload 14
      // 434: goto 444
      // 437: ldc2_w 3606759280736393715
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: checkcast java/lang/Throwable
      // 440: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 443: athrow
      // 444: astore 11
      // 446: iinc 12 1
      // 449: iload 12
      // 44b: goto 2f8
      // 44e: aload 11
      // 450: aload 0
      // 451: aload 10
      // 453: ldc2_w 3609293455003348776
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: checkcast java/util/List
      // 45c: checkcast java/lang/reflect/Method
      // 45f: invokevirtual org/rusherhack/core/command/CommandData.addMethod (Ljava/lang/reflect/Method;Ljava/util/List;)V
      // 462: aload 4
      // 464: ifnull 089
      // 467: aload 7
      // 469: aload 0
      // 46a: aload 10
      // 46c: ldc2_w 3609293455003348776
      // 46f: lload 2
      // 470: pop2
      // 471: pop2
      // 472: checkcast java/util/List
      // 475: checkcast java/lang/reflect/Method
      // 478: invokevirtual org/rusherhack/core/command/CommandData.addMethod (Ljava/lang/reflect/Method;Ljava/util/List;)V
      // 47b: goto 089
      // 47e: astore 6
      // 480: aload 5
      // 482: ldc2_w 3608244288489087162
      // 485: lload 2
      // 486: pop2
      // 487: pop2
      // 488: getfield org/rusherhack/core/command/CommandManager.logger Lorg/rusherhack/core/logging/ILogger;
      // 48b: aload 1
      // 48c: ldc2_w 3605730989930238439
      // 48f: lload 2
      // 490: pop2
      // 491: pop2
      // 492: invokevirtual org/rusherhack/core/command/AbstractCommand.getName ()Ljava/lang/String;
      // 495: getstatic org/rusherhack/core/command/CommandManager.c Ljava/lang/String;
      // 498: swap
      // 499: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 49e: bipush 3
      // 49f: bipush 1
      // 4a0: ishr
      // 4a1: dup
      // 4a2: dup
      // 4a3: pop2
      // 4a4: anewarray 4
      // 4a7: bipush 1
      // 4a8: dup
      // 4a9: pop2
      // 4aa: dup
      // 4ab: bipush 3
      // 4ac: bipush 3
      // 4ad: ixor
      // 4ae: bipush 1
      // 4af: dup
      // 4b0: pop2
      // 4b1: aload 6
      // 4b3: aastore
      // 4b4: ldc2_w 3606171175442395108
      // 4b7: lload 2
      // 4b8: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandManager.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: aload 4
      // 4bf: ifnull 089
      // 4c2: aload 1
      // 4c3: ldc2_w 3608666454906241988
      // 4c6: lload 2
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: invokevirtual org/rusherhack/core/command/AbstractCommand.getSubCommands ()Ljava/util/List;
      // 4cc: ldc2_w 3608066721193264192
      // 4cf: lload 2
      // 4d0: pop2
      // 4d1: pop2
      // 4d2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4d7: dup
      // 4d8: astore 8
      // 4da: ldc2_w 3605985388817811837
      // 4dd: lload 2
      // 4de: pop2
      // 4df: pop2
      // 4e0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4e5: ifeq 53c
      // 4e8: aload 8
      // 4ea: ldc2_w 3605575393911891064
      // 4ed: lload 2
      // 4ee: pop2
      // 4ef: pop2
      // 4f0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4f5: checkcast org/rusherhack/core/command/AbstractCommand
      // 4f8: astore 0
      // 4f9: aload 5
      // 4fb: aload 0
      // 4fc: ldc2_w 3606706755285829348
      // 4ff: lload 2
      // 500: pop2
      // 501: pop2
      // 502: checkcast org/rusherhack/core/command/AbstractCommand
      // 505: invokevirtual org/rusherhack/core/command/CommandManager.createCommandData (Lorg/rusherhack/core/command/AbstractCommand;)Lorg/rusherhack/core/command/CommandData;
      // 508: aload 4
      // 50a: ifnonnull 53e
      // 50d: astore 6
      // 50f: aload 8
      // 511: aload 6
      // 513: aload 7
      // 515: dup_x1
      // 516: ldc2_w 3609517141668747441
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: checkcast org/rusherhack/core/command/CommandData
      // 51f: invokevirtual org/rusherhack/core/command/CommandData.setParent (Lorg/rusherhack/core/command/CommandData;)V
      // 522: ldc2_w 3605244420155466804
      // 525: lload 2
      // 526: pop2
      // 527: pop2
      // 528: invokevirtual org/rusherhack/core/command/CommandData.getSubCommands ()Ljava/util/List;
      // 52b: aload 6
      // 52d: ldc2_w 3605793214149760842
      // 530: lload 2
      // 531: pop2
      // 532: pop2
      // 533: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 538: pop
      // 539: goto 4da
      // 53c: aload 7
      // 53e: areturn
   }

   @Override
   public ICommandDispatcher<?> getDispatcher() {
      long var1 = b ^ 109433476575588L;
      long var10001 = 5220180621054793603L;
      return this.dispatcher;
   }

   public void registerFeature(AbstractCommand var1) {
      long var2 = b ^ 108667723300036L;
      long var10003 = -8802925378786692804L;
      CommandData var5 = this.createCommandData(var1);
      long var10001 = -8803391654042426077L;
      var10003 = -8803480378911188604L;
      this.Ͳ.put(var1, var5);
   }

   public CommandData getCommandData(AbstractCommand var1) {
      long var2 = b ^ 70753396392648L;
      long var10001 = 4312253141223283503L;
      long var10002 = 4306082794318631814L;
      return this.Ͳ.get(var1);
   }

   @Override
   public Optional<AbstractCommand> getFeature(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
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
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
      // 14: aload 6
      // 16: ldc2_w -7965137551032274559
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/core/command/CommandManager.Ͳ Ljava/util/Map;
      // 1f: ldc2_w -7967473847542067925
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 2a: ldc2_w -7966460781243900362
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 35: astore 5
      // 37: astore 4
      // 39: aload 5
      // 3b: ldc2_w -7966552998283793913
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 46: ifeq db
      // 49: aload 5
      // 4b: ldc2_w -7965876612350261502
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 56: checkcast org/rusherhack/core/command/AbstractCommand
      // 59: dup
      // 5a: astore 9
      // 5c: ldc2_w -7967019780724195611
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual org/rusherhack/core/command/AbstractCommand.getAliases ()[Ljava/lang/String;
      // 65: dup
      // 66: astore 7
      // 68: arraylength
      // 69: istore 8
      // 6b: bipush 2
      // 6c: bipush 5
      // 6d: iand
      // 6e: bipush 1
      // 6f: dup
      // 70: pop2
      // 71: dup
      // 72: istore 0
      // 73: iload 8
      // 75: if_icmpge 39
      // 78: aload 7
      // 7a: iload 0
      // 7b: aaload
      // 7c: aload 1
      // 7d: ldc2_w -7965891241335329938
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: checkcast java/lang/String
      // 86: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 89: aload 4
      // 8b: ifnonnull 71
      // 8e: goto 9e
      // 91: ldc2_w -7964652575064163703
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast java/lang/Throwable
      // 9a: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9d: athrow
      // 9e: aload 4
      // a0: ifnonnull 46
      // a3: aload 4
      // a5: ifnonnull d8
      // a8: ifeq d4
      // ab: goto bb
      // ae: ldc2_w -7964652575064163703
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: checkcast java/lang/Throwable
      // b7: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // ba: athrow
      // bb: aload 9
      // bd: ldc2_w -7966989152066455546
      // c0: lload 2
      // c1: pop2
      // c2: pop2
      // c3: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // c6: areturn
      // c7: ldc2_w -7964652575064163703
      // ca: lload 2
      // cb: pop2
      // cc: pop2
      // cd: checkcast java/lang/Throwable
      // d0: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // d3: athrow
      // d4: iinc 0 1
      // d7: iload 0
      // d8: goto 73
      // db: ldc2_w -7968959737872450302
      // de: lload 2
      // df: pop2
      // e0: pop2
      // e1: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // e4: areturn
   }

   public CommandData getCommandData(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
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
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
      // 14: aload 6
      // 16: ldc2_w -6617936138724408097
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/core/command/CommandManager.Ͳ Ljava/util/Map;
      // 1f: ldc2_w -6615740467446428839
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 2a: ldc2_w -6616691770945473015
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 35: astore 5
      // 37: astore 4
      // 39: aload 5
      // 3b: ldc2_w -6615957187355435175
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 46: ifeq db
      // 49: aload 5
      // 4b: ldc2_w -6616352103688211876
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 56: checkcast org/rusherhack/core/command/CommandData
      // 59: dup
      // 5a: astore 9
      // 5c: ldc2_w -6617873842281167215
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual org/rusherhack/core/command/CommandData.getCommand ()Lorg/rusherhack/core/command/AbstractCommand;
      // 65: ldc2_w -6615490965511058501
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual org/rusherhack/core/command/AbstractCommand.getAliases ()[Ljava/lang/String;
      // 6e: dup
      // 6f: astore 7
      // 71: arraylength
      // 72: istore 8
      // 74: bipush 2
      // 75: bipush 5
      // 76: iand
      // 77: bipush 1
      // 78: dup
      // 79: pop2
      // 7a: dup
      // 7b: istore 0
      // 7c: iload 8
      // 7e: if_icmpge 39
      // 81: aload 7
      // 83: iload 0
      // 84: aaload
      // 85: aload 1
      // 86: ldc2_w -6616628278481658320
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 92: aload 4
      // 94: ifnonnull 7a
      // 97: goto a7
      // 9a: ldc2_w -6617576678881079337
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast java/lang/Throwable
      // a3: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a6: athrow
      // a7: aload 4
      // a9: ifnonnull 46
      // ac: aload 4
      // ae: ifnonnull d8
      // b1: ifeq d4
      // b4: goto c4
      // b7: ldc2_w -6617576678881079337
      // ba: lload 2
      // bb: pop2
      // bc: pop2
      // bd: checkcast java/lang/Throwable
      // c0: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // c3: athrow
      // c4: aload 9
      // c6: areturn
      // c7: ldc2_w -6617576678881079337
      // ca: lload 2
      // cb: pop2
      // cc: pop2
      // cd: checkcast java/lang/Throwable
      // d0: invokestatic org/rusherhack/core/command/CommandManager.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // d3: athrow
      // d4: iinc 0 1
      // d7: iload 0
      // d8: goto 7c
      // db: aconst_null
      // dc: areturn
   }

   static {
      a();
      long var0 = b ^ 139545267603698L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u001f{v&!À9Ý§å1£f\u008e×\u0081Ø 9x÷ÓY|9\u0084\u0002\u0090H=p\u0017".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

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
      }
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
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
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 'y' && var8 != 219 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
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
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("org/rusherhack/core/command/CommandManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
