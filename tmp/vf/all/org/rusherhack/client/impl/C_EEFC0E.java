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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_EEFC0E extends ModuleCommand {
   private static final long d = C_D10D50.a(-7496816743023543306L, 2461945892263072964L, MethodHandles.lookup().lookupClass()).a(221438561677133L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final Object[] p = new Object[62];
   private static final String[] q = new String[62];

   @CommandExecutor(
      subCommand = {"save"}
   )
   @CommandExecutor$Argument({"name"})
   private String ύ(Optional<String> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_EEFC0E.d J
      // 003: ldc2_w 99013587543308
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 3043447717458057578
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: ldc2_w 3042942573057501887
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic java/lang/System.currentTimeMillis ()J
      // 01e: ldc2_w 3042999292918436583
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 027: ldc2_w 3042624816308598662
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 030: checkcast java/lang/String
      // 033: sipush 323
      // 036: ldc2_w 4425357337686482519
      // 039: lload 2
      // 03a: lxor
      // 03b: pop2
      // 03c: pop
      // 03d: ldc ".txt"
      // 03f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 044: astore 1
      // 045: astore 4
      // 047: new java/io/File
      // 04a: dup
      // 04b: ldc2_w 3042813613655504129
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/impl/Module_C25ED6.ə Ljava/io/File;
      // 054: aload 1
      // 055: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 058: astore 0
      // 059: ldc2_w 3042813613655504129
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getstatic org/rusherhack/client/impl/Module_C25ED6.ə Ljava/io/File;
      // 062: ldc2_w 3043773058764056821
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual java/io/File.exists ()Z
      // 06b: aload 4
      // 06d: ifnull 0a5
      // 070: ifne 0a6
      // 073: goto 083
      // 076: ldc2_w 3043206754784117705
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast java/lang/Throwable
      // 07f: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 082: athrow
      // 083: ldc2_w 3042813613655504129
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: getstatic org/rusherhack/client/impl/Module_C25ED6.ə Ljava/io/File;
      // 08c: ldc2_w 3042497344311021131
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual java/io/File.mkdirs ()Z
      // 095: goto 0a5
      // 098: ldc2_w 3043206754784117705
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/Throwable
      // 0a1: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a4: athrow
      // 0a5: pop
      // 0a6: new java/io/FileWriter
      // 0a9: dup
      // 0aa: aload 0
      // 0ab: bipush 3
      // 0ac: bipush 5
      // 0ad: iand
      // 0ae: dup
      // 0af: dup
      // 0b0: pop2
      // 0b1: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
      // 0b4: astore 0
      // 0b5: aload 5
      // 0b7: ldc2_w 3043841183909843814
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: getfield org/rusherhack/client/impl/C_EEFC0E.Ӿ Lorg/rusherhack/client/impl/Module_C25ED6;
      // 0c0: ldc2_w 3043556472792021171
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield org/rusherhack/client/impl/Module_C25ED6.Ό Ljava/util/List;
      // 0c9: ldc2_w 3042460173233797100
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d4: dup
      // 0d5: astore 6
      // 0d7: ldc2_w 3043067252176560343
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e2: ifeq 134
      // 0e5: aload 6
      // 0e7: ldc2_w 3042194630173473448
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0f2: checkcast org/rusherhack/client/impl/C_799EE1
      // 0f5: astore 7
      // 0f7: aload 0
      // 0f8: aload 7
      // 0fa: ldc2_w 3043889883685363701
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/impl/C_799EE1.ԡ ()Ljava/lang/String;
      // 103: ldc2_w 3043305813814601703
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokestatic java/lang/System.lineSeparator ()Ljava/lang/String;
      // 10c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 111: ldc2_w 3041850812904108013
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/String
      // 11a: invokevirtual java/io/Writer.write (Ljava/lang/String;)V
      // 11d: aload 4
      // 11f: ifnull 148
      // 122: aload 6
      // 124: goto 0d7
      // 127: ldc2_w 3043206754784117705
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/Throwable
      // 130: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 133: athrow
      // 134: aload 0
      // 135: dup
      // 136: ldc2_w 3042722686773772383
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual java/io/OutputStreamWriter.flush ()V
      // 13f: ldc2_w 3042590759307821985
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual java/io/OutputStreamWriter.close ()V
      // 148: aload 1
      // 149: sipush 12837
      // 14c: ldc2_w 6468002752336768304
      // 14f: lload 2
      // 150: lxor
      // 151: pop2
      // 152: pop
      // 153: ldc "Saved Breadcrumbs to "
      // 155: swap
      // 156: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 15b: astore 6
      // 15d: aload 0
      // 15e: ldc2_w 3042590759307821985
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokevirtual java/io/OutputStreamWriter.close ()V
      // 167: aload 6
      // 169: areturn
      // 16a: astore 6
      // 16c: aload 0
      // 16d: ldc2_w 3042590759307821985
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: invokevirtual java/io/OutputStreamWriter.close ()V
      // 176: aload 6
      // 178: aload 4
      // 17a: ifnonnull 190
      // 17d: astore 7
      // 17f: aload 6
      // 181: dup
      // 182: aload 7
      // 184: ldc2_w 3044403905855500861
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: checkcast java/lang/Throwable
      // 18d: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 190: athrow
      // 191: astore 0
      // 192: aload 5
      // 194: ldc2_w 3043841183909843814
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield org/rusherhack/client/impl/C_EEFC0E.Ӿ Lorg/rusherhack/client/impl/Module_C25ED6;
      // 19d: ldc2_w 3042288676838884612
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 1a6: sipush 25296
      // 1a9: ldc2_w 5577397406429609414
      // 1ac: lload 2
      // 1ad: lxor
      // 1ae: pop2
      // 1af: pop
      // 1b0: ldc "Failed to save Breadcrumbs"
      // 1b2: ldc2_w 3044211101795946396
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast java/lang/String
      // 1bb: bipush 3
      // 1bc: bipush 1
      // 1bd: ishr
      // 1be: dup
      // 1bf: dup
      // 1c0: pop2
      // 1c1: anewarray 194
      // 1c4: bipush 1
      // 1c5: dup
      // 1c6: pop2
      // 1c7: dup
      // 1c8: bipush 3
      // 1c9: bipush 3
      // 1ca: ixor
      // 1cb: bipush 1
      // 1cc: dup
      // 1cd: pop2
      // 1ce: aload 0
      // 1cf: aastore
      // 1d0: ldc2_w 3042834101394013483
      // 1d3: lload 2
      // 1d4: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_EEFC0E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: sipush 12762
      // 1dc: ldc2_w 4850189170336935623
      // 1df: lload 2
      // 1e0: lxor
      // 1e1: pop2
      // 1e2: pop
      // 1e3: ldc "<enc:63f95ac1>"
      // 1e5: ldc2_w 3043502873770761590
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: checkcast java/lang/String
      // 1ee: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1f1: areturn
   }

   public C_EEFC0E(Module_C25ED6 var1, IModule var2) {
      super(var2);
      this.Ӿ = var1;
   }

   @CommandExecutor(
      subCommand = {"load"}
   )
   @CommandExecutor$Argument({"name"})
   private String Ɩ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_EEFC0E.d J
      // 003: ldc2_w 29064205621144
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 6388426373993589758
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: sipush 11279
      // 018: ldc2_w 8463222672539566469
      // 01b: lload 2
      // 01c: lxor
      // 01d: pop2
      // 01e: pop
      // 01f: ldc ".txt"
      // 021: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 026: astore 1
      // 027: astore 4
      // 029: new java/io/File
      // 02c: dup
      // 02d: ldc2_w 6390184276930381717
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Module_C25ED6.ə Ljava/io/File;
      // 036: aload 1
      // 037: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 03a: dup
      // 03b: astore 7
      // 03d: aload 4
      // 03f: ifnull 083
      // 042: ldc2_w 6388891645334084193
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual java/io/File.exists ()Z
      // 04b: ifne 081
      // 04e: goto 05e
      // 051: ldc2_w 6390577123851661661
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast java/lang/Throwable
      // 05a: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05d: athrow
      // 05e: sipush 30398
      // 061: ldc2_w 4350169592861072177
      // 064: lload 2
      // 065: lxor
      // 066: pop2
      // 067: pop
      // 068: ldc "File does not exist"
      // 06a: ldc2_w 6389329948075195656
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast java/lang/String
      // 073: areturn
      // 074: ldc2_w 6390577123851661661
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast java/lang/Throwable
      // 07d: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 080: athrow
      // 081: aload 7
      // 083: ldc2_w 6388682981751949144
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 08c: ldc2_w 6388475328951089477
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast java/nio/file/Path
      // 095: invokestatic java/nio/file/Files.readAllLines (Ljava/nio/file/Path;)Ljava/util/List;
      // 098: dup
      // 099: astore 7
      // 09b: ldc2_w 6389689821992830328
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0a6: dup
      // 0a7: astore 6
      // 0a9: ldc2_w 6390438449501688387
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b4: ifeq 237
      // 0b7: aload 6
      // 0b9: ldc2_w 6389565017494603836
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c4: checkcast java/lang/String
      // 0c7: aload 4
      // 0c9: ifnull 24b
      // 0cc: goto 0dc
      // 0cf: ldc2_w 6390577123851661661
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast java/lang/Throwable
      // 0d8: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0db: athrow
      // 0dc: ldc_w "\u001c"
      // 0df: ldc2_w 6388622013181521890
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/String
      // 0e8: ldc2_w 6386947804360446821
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/String
      // 0f1: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 0f4: dup
      // 0f5: astore 0
      // 0f6: arraylength
      // 0f7: aload 4
      // 0f9: ifnull 14f
      // 0fc: bipush 4
      // 0fd: bipush 1
      // 0fe: dup
      // 0ff: pop2
      // 100: if_icmpeq 125
      // 103: goto 113
      // 106: ldc2_w 6390577123851661661
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/Throwable
      // 10f: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 112: athrow
      // 113: aload 6
      // 115: goto 0a9
      // 118: ldc2_w 6390577123851661661
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast java/lang/Throwable
      // 121: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 124: athrow
      // 125: aload 0
      // 126: bipush 5
      // 127: bipush 3
      // 128: ishr
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: aaload
      // 12d: sipush 14041
      // 130: ldc2_w 4084179354424040273
      // 133: lload 2
      // 134: lxor
      // 135: pop2
      // 136: pop
      // 137: ldc_w "end"
      // 13a: ldc2_w 6389329948075195656
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast java/lang/String
      // 143: ldc2_w 6389240951319723306
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: checkcast java/lang/CharSequence
      // 14c: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 14f: aload 4
      // 151: ifnull 1a0
      // 154: ifeq 176
      // 157: goto 167
      // 15a: ldc2_w 6390577123851661661
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast java/lang/Throwable
      // 163: invokestatic org/rusherhack/client/impl/C_EEFC0E.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 166: athrow
      // 167: ldc2_w 6389727623435053524
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: getstatic net/minecraft/class_1937.field_25181 Lnet/minecraft/class_5321;
      // 170: astore 8
      // 172: aload 0
      // 173: goto 1be
      // 176: aload 0
      // 177: bipush 3
      // 178: bipush 3
      // 179: ixor
      // 17a: bipush 1
      // 17b: dup
      // 17c: pop2
      // 17d: aaload
      // 17e: sipush 9096
      // 181: ldc2_w 5446388606065724932
      // 184: lload 2
      // 185: lxor
      // 186: pop2
      // 187: pop
      // 188: ldc_w "rChNyT"
      // 18b: ldc2_w 6388622013181521890
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: checkcast java/lang/String
      // 194: ldc2_w 6389240951319723306
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast java/lang/CharSequence
      // 19d: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1a0: ifeq 1b2
      // 1a3: ldc2_w 6390355099237262975
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: getstatic net/minecraft/class_1937.field_25180 Lnet/minecraft/class_5321;
      // 1ac: astore 8
      // 1ae: aload 0
      // 1af: goto 1be
      // 1b2: ldc2_w 6388972615201909740
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getstatic net/minecraft/class_1937.field_25179 Lnet/minecraft/class_5321;
      // 1bb: astore 8
      // 1bd: aload 0
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: dup
      // 1c1: pop2
      // 1c2: aaload
      // 1c3: ldc2_w 6389434696024464355
      // 1c6: lload 2
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast java/lang/String
      // 1cc: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
      // 1cf: dstore 9
      // 1d1: aload 6
      // 1d3: aload 5
      // 1d5: aload 0
      // 1d6: dup
      // 1d7: bipush 2
      // 1d8: bipush 1
      // 1d9: dup
      // 1da: pop2
      // 1db: aaload
      // 1dc: ldc2_w 6389434696024464355
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: checkcast java/lang/String
      // 1e5: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
      // 1e8: dstore 11
      // 1ea: bipush 3
      // 1eb: bipush 1
      // 1ec: dup
      // 1ed: pop2
      // 1ee: aaload
      // 1ef: ldc2_w 6389434696024464355
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: checkcast java/lang/String
      // 1f8: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
      // 1fb: dstore 13
      // 1fd: ldc2_w 6388819019167097330
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: getfield org/rusherhack/client/impl/C_EEFC0E.Ӿ Lorg/rusherhack/client/impl/Module_C25ED6;
      // 206: ldc2_w 6388534324958562855
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: getfield org/rusherhack/client/impl/Module_C25ED6.Ό Ljava/util/List;
      // 20f: new org/rusherhack/client/impl/C_799EE1
      // 212: dup
      // 213: new net/minecraft/class_243
      // 216: aload 8
      // 218: dup_x1
      // 219: dup
      // 21a: pop2
      // 21b: dup
      // 21c: dload 9
      // 21e: dload 11
      // 220: dload 13
      // 222: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 225: invokespecial org/rusherhack/client/impl/C_799EE1.<init> (Lnet/minecraft/class_5321;Lnet/minecraft/class_243;)V
      // 228: ldc2_w 6388723174954874380
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 233: pop
      // 234: goto 0a9
      // 237: aload 1
      // 238: sipush 16146
      // 23b: ldc2_w 8532207138271908511
      // 23e: lload 2
      // 23f: lxor
      // 240: pop2
      // 241: pop
      // 242: ldc_w "Loaded Breadcrumbs from "
      // 245: swap
      // 246: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 24b: areturn
      // 24c: astore 7
      // 24e: aload 5
      // 250: ldc2_w 6388819019167097330
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: getfield org/rusherhack/client/impl/C_EEFC0E.Ӿ Lorg/rusherhack/client/impl/Module_C25ED6;
      // 259: ldc2_w 6389518309493880720
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 262: sipush 24610
      // 265: ldc2_w 7424686975253482921
      // 268: lload 2
      // 269: lxor
      // 26a: pop2
      // 26b: pop
      // 26c: ldc_w "Failed to load Breadcrumbs"
      // 26f: ldc2_w 6389329948075195656
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: checkcast java/lang/String
      // 278: bipush 5
      // 279: bipush 2
      // 27a: ishr
      // 27b: dup
      // 27c: dup
      // 27d: pop2
      // 27e: anewarray 194
      // 281: bipush 1
      // 282: dup
      // 283: pop2
      // 284: dup
      // 285: bipush 3
      // 286: bipush 3
      // 287: ixor
      // 288: bipush 1
      // 289: dup
      // 28a: pop2
      // 28b: aload 7
      // 28d: aastore
      // 28e: ldc2_w 6390063734048985023
      // 291: lload 2
      // 292: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_EEFC0E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: sipush 24562
      // 29a: ldc2_w 8498120857989263996
      // 29d: lload 2
      // 29e: lxor
      // 29f: pop2
      // 2a0: pop
      // 2a1: ldc_w "<enc:46ae1e6b>"
      // 2a4: ldc2_w 6388622013181521890
      // 2a7: lload 2
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast java/lang/String
      // 2ad: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2b0: areturn
   }

   static {
      h();
      long var0 = d ^ 81947823210719L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "\u0085âË\b<I\u0096Í\u0098I²¸þ\u0083\u001148\u009b$¨Qè1yÑ\u0002\u001czf\u008blÄA®¸þpéÕZïäÖ8ð½_ªW\u0085Ôä\u0012·\u0007\u000bË\b\fè\u008bN\u000fç½Ë\u008d\u0016\u0099\u0084Ùù\u00ad\u0010Î7\u009e\u0082ë\u0012\u0097Õo§ì\u0088Y¯LU0º\u0093Ï\u0015\u0011±ª\u0018ÀÑA\u009fgZH\u0017\u0091ðHîvV_U\u001aê\\Ê{Øða¢pù²Ôì>÷.9'\u0014¡\u0018!l\u0010\u0080\u0014\u009f\u0090§©YT2OE,t\u0090\"+0Ú\u0014¶.i\b0aÚéü'÷¶\u0010þÈ\u00813ÕÓ\u0097Ä¥ÎÉ\u008aU\n4n\f2\u0011L:+~h\u0098\u0017Î<ü;S¹Õ8ã\u0017-sêÙtL¼ijá\u0080dÈ\u0088¦7OçÂüN\u0081Ö\u0004'qÁÜÝº¶6\fO \u008b\u008c_rýMgÓ?K\u0010Ü'\u008a3³ýNi(W\u0001Ì¼E\"8íVvs\u0090\u0083\u0012åN\u0011ºP`ÜÇQëé\u008aëo\u0084§ÛµbÕ¯@·ÛL{\u0010ì]xÉv°\rQÌñ¡tÞø.Æ";
      int var8 = "\u0085âË\b<I\u0096Í\u0098I²¸þ\u0083\u001148\u009b$¨Qè1yÑ\u0002\u001czf\u008blÄA®¸þpéÕZïäÖ8ð½_ªW\u0085Ôä\u0012·\u0007\u000bË\b\fè\u008bN\u000fç½Ë\u008d\u0016\u0099\u0084Ùù\u00ad\u0010Î7\u009e\u0082ë\u0012\u0097Õo§ì\u0088Y¯LU0º\u0093Ï\u0015\u0011±ª\u0018ÀÑA\u009fgZH\u0017\u0091ðHîvV_U\u001aê\\Ê{Øða¢pù²Ôì>÷.9'\u0014¡\u0018!l\u0010\u0080\u0014\u009f\u0090§©YT2OE,t\u0090\"+0Ú\u0014¶.i\b0aÚéü'÷¶\u0010þÈ\u00813ÕÓ\u0097Ä¥ÎÉ\u008aU\n4n\f2\u0011L:+~h\u0098\u0017Î<ü;S¹Õ8ã\u0017-sêÙtL¼ijá\u0080dÈ\u0088¦7OçÂüN\u0081Ö\u0004'qÁÜÝº¶6\fO \u008b\u008c_rýMgÓ?K\u0010Ü'\u008a3³ýNi(W\u0001Ì¼E\"8íVvs\u0090\u0083\u0012åN\u0011ºP`ÜÇQëé\u008aëo\u0084§ÛµbÕ¯@·ÛL{\u0010ì]xÉv°\rQÌñ¡tÞø.Æ"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     m = var9;
                     n = new String[11];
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

                  var6 = "çø2¤\u008d\u0005t#\u00842ñH!¹:\u008d\u0013\u0007\\ç\u0096='>'v\u0093\u0013\u0005f\u0082\u008c»\u009d\u0000å¦/\u0086\b8Ìö\u0092Ç8ôØý\fB\u009a<uTÛ®[K¼gÙC©¢à~·²úì~GaT&\u009e#¿éM\u0083-8ù/\u00adg^\u0096\u0096ù\u008fê£<\u0083";
                  var8 = "çø2¤\u008d\u0005t#\u00842ñH!¹:\u008d\u0013\u0007\\ç\u0096='>'v\u0093\u0013\u0005f\u0082\u008c»\u009d\u0000å¦/\u0086\b8Ìö\u0092Ç8ôØý\fB\u009a<uTÛ®[K¼gÙC©¢à~·²úì~GaT&\u009e#¿éM\u0083-8ù/\u00adg^\u0096\u0096ù\u008fê£<\u0083"
                     .length();
                  var5 = '(';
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

   private static String d(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13613;
      if (n[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])o.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_EEFC0E", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = m[var5].getBytes("ISO-8859-1");
         n[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return n[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_EEFC0E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 33;
               case 1 -> 50;
               case 2 -> 14;
               case 3 -> 62;
               case 4 -> 30;
               case 5 -> 41;
               case 6 -> 7;
               case 7 -> 6;
               case 8 -> 28;
               case 9 -> 1;
               case 10 -> 12;
               case 11 -> 21;
               case 12 -> 19;
               case 13 -> 55;
               case 14 -> 20;
               case 15 -> 43;
               case 16 -> 32;
               case 17 -> 48;
               case 18 -> 58;
               case 19 -> 8;
               case 20 -> 59;
               case 21 -> 3;
               case 22 -> 17;
               case 23 -> 53;
               case 24 -> 27;
               case 25 -> 2;
               case 26 -> 39;
               case 27 -> 45;
               case 28 -> 10;
               case 29 -> 31;
               case 30 -> 18;
               case 31 -> 42;
               case 32 -> 56;
               case 33 -> 26;
               case 34 -> 15;
               case 35 -> 23;
               case 36 -> 9;
               case 37 -> 46;
               case 38 -> 25;
               case 39 -> 0;
               case 40 -> 51;
               case 41 -> 36;
               case 42 -> 49;
               case 43 -> 54;
               case 44 -> 63;
               case 45 -> 57;
               case 46 -> 52;
               case 47 -> 61;
               case 48 -> 16;
               case 49 -> 22;
               case 50 -> 47;
               case 51 -> 4;
               case 52 -> 29;
               case 53 -> 24;
               case 54 -> 38;
               case 55 -> 35;
               case 56 -> 13;
               case 57 -> 34;
               case 58 -> 37;
               case 59 -> 40;
               case 60 -> 44;
               case 61 -> 11;
               case 62 -> 5;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      p[0] = "RY(1u/W\u0016\u001897#oJ7$>4";
      p[1] = "~S\u0014@V\u000bu\\\u0005\u000f+\u0013f[\fF";
      p[2] = void.class;
      q[2] = "java/lang/Void";
      p[3] = "\u000f\u0001C\u0007Z\u007f\u0013\u001bA[@k\u0003\u0018\nJDc\u0005\u001dP\u0007Ag\u0010\u001f\n_";
      p[4] = "\u001923>\u0005,\u001c}\u00036G ";
      p[5] = boolean.class;
      q[5] = "java/lang/Boolean";
      p[6] = "aF]!%\u0014}\\_}?\u0000m_\u0014l8\u0013k\u001aV`0\u0006gZ]!\u001e-aS";
      p[7] = "/zeT\r\u0013ZZn[\u001c\\;TeP\u0018\u0006O";
      p[8] = "/2\t|\r=$=\u00183p(6'\u001ap";
      p[9] = long.class;
      q[9] = "java/lang/Long";
      p[10] = "{\u0015( #\u0003e\u001d2oB\u0006e\u001d1/l\u001a";
      p[11] = "a\u001a|\u0015H-j\u0015mZ)#a\u001ei\u0000";
      p[12] = ",\u0017}\u0011$\u00040\r\u007fM>\u0010 \u000e4\\:\u0018&\u000bn\u0011?\u001c3\t4f";
      p[13] = "\fcu-\u0002w\u0012kobev\u0003pb8Cp";
      p[14] = "=\u0014X!l !\u000eZ}v41\r\u0011lr<7\bK!\u007f%;HYj\u007f!'\u0014Z!s:6\u0013Sj0\u0018=\u0002Jc{";
      p[15] = "TyEa|wHcG=fcX`\f,ap^%N ieReEaGNTlE*|";
      p[16] = "4\u0015- aJ(\u000f/|{^8\fdm\u007fV>\t> zR+\u000bd;";
      p[17] = "9O0\u0002JH%U2^P\\5VyOWO3\u0013\"XQQ%\u0013\u001aMLU\u0003I>@K";
      p[18] = "\u0012kDLX\u0001\fc^\u0003:\u001d\u000b~";
      p[19] = "\u0019>J\u0014\u0014|\u0005$HH\u000eh\u0015'\u0003Y\n`\u0013\"Y\u0014\u0007y\u001fbK_\u0007}\u0003>H\u0014\u0005f\u001b!LT\u0002'\u0017>J\u0014/}\u0013!\u007f_\u0000l\u0004)CY\u0003";
      p[20] = "Bx*Ou\u0007Iw;\u0000\u000f\u0003Zv+O9\u0007M";
      p[21] = "\u0018``\u0014E9\u0004zbH_-\u0014y)Y[%\u0012|s\u0014^!\u0007~)ָ";
      p[22] = "QG\bbd\u0016$g\u0003muYY\u007f\u0010j|\u00101";
      p[23] = "%\u0011\u0001\u0002G\u0017&\u001fY\u0005\u0000\u0015*^'\u0002\u001d\u0011";
      p[24] = "\t\u0001$of'\n\u000f|h!%\u0006N\u0014g$,\u0010";
      p[25] = "LP/,\u000f6LP8p\u00039V\u001b8n\u0003,Qjj;Qh";
      p[26] = "\b\u001fmcd\u0000\b\u001fz?h\u000f\u0012Tz!h\u001a\u0015%,~;X";
      p[27] = "\u0010lr,$D\u001bcccI@\u001b\u007fW({]\u001fcg(";
      p[28] = "\u001d\u0016e\u001f>\u0010\u0016\u0019tPT\u0013\u0002\u0015\u007f\u001b";
      p[29] = double.class;
      q[29] = "java/lang/Double";
      p[30] = "L9 0\u001aPO;<1uU\rc>qu\u0017Kxbb\u000b\u0014Idc\r\u001bP\u001eg=7\u0018J\u0013y_";
      p[31] = "\u001fO'~VD\u001dL1\u0002\u0011E\u001f\b&\u0002W\u0001\u0001I$|T\u0003\u001dHK;\rPN\u001ev;\u0010_\u0011t";
      p[32] = "(\u0019)w$\u0000tR!1O\u0014q\u0007824q)\u000f5q)H#S uO";
      p[33] = "\u0019\r(c{{\u001b\u000e>\u001f(d\u001fM)\u001fzc\u0017\u0006.\"z~\u0018YD";
      p[34] = "_\u0004cOhv\u0010\u000f\u007f\u001f\u0002i\u001aydZo\u000eP]e\\a|\u0003J\u007fM\u0002>\tQ}Bpm\u001eKl!";
      p[35] = "\tIJu\f%\u000bJ\\\tZ:\u0015\tF\t\r=\u0007BL4\r \b\u001d&";
      p[36] = "Wp7R{l\f3>Q\u0006h\u000b;0i6g\u00036/\u001bep\u0019'L";
      p[37] = "\u0006\"\\x8IW5QmECZ\"ye*CZ$=k7\u001dG8^~(\u0017\u000e^";
      p[38] = "\u0010\u001e<\u0004\f&\nM}T6+\u0011\u0011%\u0002a\u007fMEqW6$MF=\b_xO\u0005>";
      p[39] = "Y\u001f(2\u0016&\fO.+-.N\u00121!Q(H\u007fzsVtO\u001d!0_w2";
      p[40] = "\u007f\u0006^sz\n$EWp\u0007\b'Fc%w\u0014N\u0006A$>\u000ew\f\u001d1:h";
      p[41] = "\u007f\u0002z\u0002PTeQ;RjY~\rc\u0004=\r\"Y7PjV\"Z{\u000e\u0003\n \u0019x";
      p[42] = "H[h+*L\u001fDo:[\u0019xX *j\u001d\u0004Rn/'p\u0014D2y6\f\u001e\n74[";
      p[43] = "!\u0013\rws#`T\u001ar\r,~H\nV`0vT\u000eqj2\u001f\u0017Yr0'a\u0014[n1H";
      p[44] = "Fgg;=\u001c\u000e~r\"\u0004ȧ|%j ;\u001d\ry!(}";
      p[45] = "\u001f\"\u000fW1C\u001b(\u000f\u000e\u000f\u0016Y5W\u0016\u000fB\u001d0\r\u0003qA\u001f,\fl2\u001aGuB\u001caEBq0Ul\u0014\u0013%\rUq\u001bLO";
      p[46] = "T\u000brd\u001c\u0014\u0015Leab\u0014\u0017Lbs\u0004\u00036W}s'\u001e\u000eRyebA\u0001U#{[O\u0000Tg\u001e";
      p[47] = "V\u001e|T)EU\u001c`UFE\u0006D~\u0004\u0001Uo\u001eh\n}^V\u0010i\u000b9;V\u001e|T)EU\u001c`UF";
      p[48] = "u\u0003f\u001a\u0015\u0013 S`\u0003.\u0013r\u000f\u0005PG\u001fc\u0000w\u0003P\u0005rc>\u0004BCxZ4XWG\u001e";
      p[49] = "\u00121\r'g;Nz\u0005a\f6O\u001b\u0014dlJG*E(p(R/\u0002s\f";
      p[50] = " w\u0003;f=|<\u000b}\r!jd\bxvL!a\u001f=ku+=\n9\r";
      p[51] = "\u0015/od6\u0000B0huGӊ%z/x,\u0005O26m5";
      p[52] = "1usW{S1mp\u0014\u0012E3yg$v[\u001aqm\u0000i?1y3]n]$|t\u0006\u0012T>sqV{\u0001nuhm";
      p[53] = "=@_\u001eX]o\u0012\\\u0001>լWE\u0005\u0011\u0003L)F\u0007\r\u0002#";
      p[54] = "X{\u0004-nHV'P%W\u001c3}\u0007<j_M~\u0005 k0\nzF~8N\txZ\u007fW";
      p[55] = ">mRBN>vtG[wϐ\u0004~MJ\rom+\u001dL\u0014";
      p[56] = "l^:j\u007f\u0018\u007fP1c\u0005K\u0000\u001b5y8\b~\u00187e9g9\u001ct;j\u0019:\u001eh:\u0005";
      p[57] = "\u0002\\[>q,\u0001^G?\u001e9\\\u0004Xj\u007f4@bF8c([\u001eGnwh;Y@o'4\u0002S\u001cz#R";
      p[58] = "q\u0018=89qa\u001fh4X`z\u0018z6\u0014\u007fn\be6X!-\u001d<4&\"/\u0001=[;qx\t0&?%h\u000b\u0001";
      p[59] = "S\u0019xlh\u001dYW}!\u0005\bS\u0005A }\u0019E\u0004a&h\r?\u0005j?4\fC\u000f$:ya\u0006\numo\\\u0006\u0017z2\u0005";
      p[60] = "[\u0011#P>N\u000e\u000ev\u000eWԙ6K&Ij_HH$Uk0";
      p[61] = "De*z\u001ed^6k*$iEj3|s=\u0019>h!$f\u0019=+vM:\u001b~(";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = D(842481336586621L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(842481336586621L, 0L);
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
                     p[var4] = var19;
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
               var23 = D(842481336586621L, 0L);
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
         if (var8 != 'm' && var8 != 'K' && var8 != 'C' && var8 != 255) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_EEFC0E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
