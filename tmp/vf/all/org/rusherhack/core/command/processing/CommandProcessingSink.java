package org.rusherhack.core.command.processing;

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
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSink implements Consumer<String> {
   public StringBuilder inputBuffer;
   public final StringJoiner commandString;
   public LinkedHashMap<CommandData, HashSet<CommandProcessingSink$MethodProcessor>> candidates;
   public final CommandProcessor commandProcessor;
   public CommandData commandData;
   private CommandProcessingSink$MethodProcessor Ĝ;
   public final CommandManager commandManager;
   public ArrayList<String> arguments;
   private static Setting[] ϊ;
   private static final long a = C_D10D50.a(2880916095916496199L, 6450050615226587673L, MethodHandles.lookup().lookupClass()).a(108566695727510L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[80];
   private static final String[] f = new String[80];

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/processing/CommandProcessingSink.a J
      // 03: ldc2_w 28979821617163
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 3
      // 0f: ishl
      // 10: bipush 2
      // 11: ixor
      // 12: bipush 2
      // 13: bipush 5
      // 14: ixor
      // 15: bipush 4
      // 16: ishl
      // 17: bipush 2
      // 18: bipush 3
      // 19: ixor
      // 1a: ixor
      // 1b: bipush 4
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 2
      // 1f: dup
      // 20: ishl
      // 21: bipush 3
      // 22: bipush 5
      // 23: iand
      // 24: ixor
      // 25: ixor
      // 26: aload 5
      // 28: checkcast java/lang/String
      // 2b: dup
      // 2c: astore 5
      // 2e: ldc2_w -3582485096124202654
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokevirtual java/lang/String.length ()I
      // 37: dup
      // 38: newarray 5
      // 3a: bipush 1
      // 3b: dup
      // 3c: pop2
      // 3d: swap
      // 3e: bipush 4
      // 3f: bipush 5
      // 40: ixor
      // 41: isub
      // 42: dup_x2
      // 43: istore 0
      // 44: astore 3
      // 45: istore 6
      // 47: dup_x2
      // 48: pop
      // 49: istore 4
      // 4b: pop
      // 4c: iflt a0
      // 4f: aload 3
      // 50: aload 5
      // 52: iload 0
      // 53: dup_x1
      // 54: ldc2_w -3580939653537493683
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual java/lang/String.charAt (I)C
      // 5d: iinc 0 -1
      // 60: iload 4
      // 62: ixor
      // 63: i2c
      // 64: castore
      // 65: iload 0
      // 66: iflt a0
      // 69: goto 79
      // 6c: ldc2_w -3578330148433232893
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast java/lang/Exception
      // 75: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 78: athrow
      // 79: aload 3
      // 7a: aload 5
      // 7c: iload 0
      // 7d: iinc 0 -1
      // 80: dup_x1
      // 81: ldc2_w -3580939653537493683
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/lang/String.charAt (I)C
      // 8a: iload 6
      // 8c: ixor
      // 8d: i2c
      // 8e: castore
      // 8f: iload 0
      // 90: goto 4c
      // 93: ldc2_w -3578330148433232893
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/Exception
      // 9c: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 9f: athrow
      // a0: new java/lang/String
      // a3: dup
      // a4: aload 3
      // a5: invokespecial java/lang/String.<init> ([C)V
      // a8: areturn
   }

   public void accept(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/processing/CommandProcessingSink.a J
      // 003: ldc2_w 117857437370637
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6390901776818290482
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.ճ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: dup
      // 019: ldc2_w -6389851204798301021
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandString Ljava/util/StringJoiner;
      // 022: aload 1
      // 023: ldc2_w -6390370711316270079
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast java/lang/CharSequence
      // 02c: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 02f: pop
      // 030: aload 4
      // 032: ifnonnull 0a9
      // 035: ldc2_w -6390734531175985098
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: getfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 03e: ldc2_w -6389537042798372836
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: invokeinterface java/lang/CharSequence.isEmpty ()Z 1
      // 049: ifne 08f
      // 04c: goto 05c
      // 04f: ldc2_w -6390248486010776315
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: checkcast java/lang/Exception
      // 058: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05b: athrow
      // 05c: aload 5
      // 05e: ldc2_w -6390734531175985098
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: getfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 067: ldc "\u001d"
      // 069: ldc2_w -6392237551507912888
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast java/lang/String
      // 072: ldc2_w -6390083011885791733
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/String
      // 07b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07e: pop
      // 07f: goto 08f
      // 082: ldc2_w -6390248486010776315
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/lang/Exception
      // 08b: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08e: athrow
      // 08f: aload 5
      // 091: dup
      // 092: ldc2_w -6390734531175985098
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: getfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 09b: aload 1
      // 09c: ldc2_w -6390083011885791733
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/String
      // 0a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a8: pop
      // 0a9: aload 4
      // 0ab: ifnonnull 107
      // 0ae: ldc2_w -6390840445092973333
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandData Lorg/rusherhack/core/command/CommandData;
      // 0b7: ifnonnull 105
      // 0ba: goto 0ca
      // 0bd: ldc2_w -6390248486010776315
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast java/lang/Exception
      // 0c6: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c9: athrow
      // 0ca: aload 5
      // 0cc: dup
      // 0cd: ldc2_w -6391683176747204824
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandManager Lorg/rusherhack/core/command/CommandManager;
      // 0d6: swap
      // 0d7: ldc2_w -6390734531175985098
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 0e0: ldc2_w -6389931426281897328
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e9: ldc2_w -6390515643429573586
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast java/lang/String
      // 0f2: invokevirtual org/rusherhack/core/command/CommandManager.getCommandData (Ljava/lang/String;)Lorg/rusherhack/core/command/CommandData;
      // 0f5: goto 130
      // 0f8: ldc2_w -6390248486010776315
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast java/lang/Exception
      // 101: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 104: athrow
      // 105: aload 5
      // 107: dup
      // 108: ldc2_w -6390840445092973333
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandData Lorg/rusherhack/core/command/CommandData;
      // 111: swap
      // 112: ldc2_w -6390734531175985098
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: getfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 11b: ldc2_w -6389931426281897328
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 124: ldc2_w -6392322478065975153
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: checkcast java/lang/String
      // 12d: invokevirtual org/rusherhack/core/command/CommandData.findSubCommand (Ljava/lang/String;)Lorg/rusherhack/core/command/CommandData;
      // 130: astore 0
      // 131: aload 5
      // 133: ldc2_w -6390840445092973333
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandData Lorg/rusherhack/core/command/CommandData;
      // 13c: astore 7
      // 13e: aload 0
      // 13f: aload 4
      // 141: ifnonnull 26d
      // 144: ifnull 26b
      // 147: goto 157
      // 14a: ldc2_w -6390248486010776315
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast java/lang/Exception
      // 153: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 156: athrow
      // 157: new java/lang/StringBuilder
      // 15a: aload 5
      // 15c: dup_x1
      // 15d: dup_x2
      // 15e: dup
      // 15f: pop2
      // 160: dup
      // 161: invokespecial java/lang/StringBuilder.<init> ()V
      // 164: ldc2_w -6390734531175985098
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: putfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 16d: ldc2_w -6390840445092973333
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandData Lorg/rusherhack/core/command/CommandData;
      // 176: aload 4
      // 178: ifnonnull 1ec
      // 17b: goto 18b
      // 17e: ldc2_w -6390248486010776315
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: checkcast java/lang/Exception
      // 187: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 18a: athrow
      // 18b: ifnonnull 1c2
      // 18e: goto 19e
      // 191: ldc2_w -6390248486010776315
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast java/lang/Exception
      // 19a: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 19d: athrow
      // 19e: aload 5
      // 1a0: ldc2_w -6391500736019571833
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getfield org/rusherhack/core/command/processing/CommandProcessingSink.arguments Ljava/util/ArrayList;
      // 1a9: ldc2_w -6391994875307539167
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual java/util/ArrayList.clear ()V
      // 1b2: goto 1c2
      // 1b5: ldc2_w -6390248486010776315
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast java/lang/Exception
      // 1be: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c1: athrow
      // 1c2: aload 5
      // 1c4: dup
      // 1c5: aload 0
      // 1c6: ldc2_w -6390840445092973333
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: putfield org/rusherhack/core/command/processing/CommandProcessingSink.commandData Lorg/rusherhack/core/command/CommandData;
      // 1cf: ldc2_w -6390431899044331708
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: getfield org/rusherhack/core/command/processing/CommandProcessingSink.candidates Ljava/util/LinkedHashMap;
      // 1d8: new java/util/LinkedHashSet
      // 1db: aload 0
      // 1dc: dup_x1
      // 1dd: dup
      // 1de: pop2
      // 1df: dup
      // 1e0: invokespecial java/util/LinkedHashSet.<init> ()V
      // 1e3: ldc2_w -6391626010349117126
      // 1e6: lload 2
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1ec: aload 0
      // 1ed: ldc2_w -6391051721862036663
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokevirtual org/rusherhack/core/command/CommandData.getMethods ()Ljava/util/List;
      // 1f6: ldc2_w -6392542393769657016
      // 1f9: lload 2
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 201: astore 6
      // 203: pop
      // 204: aload 6
      // 206: ldc2_w -6389641039468029906
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 211: ifeq 26b
      // 214: aload 6
      // 216: ldc2_w -6391310359300149718
      // 219: lload 2
      // 21a: pop2
      // 21b: pop2
      // 21c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 221: checkcast org/rusherhack/core/command/CommandData$MethodData
      // 224: astore 8
      // 226: aload 5
      // 228: ldc2_w -6390431899044331708
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: getfield org/rusherhack/core/command/processing/CommandProcessingSink.candidates Ljava/util/LinkedHashMap;
      // 231: aload 0
      // 232: ldc2_w -6392464804334327144
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 23b: checkcast java/util/HashSet
      // 23e: new org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor
      // 241: dup
      // 242: aload 5
      // 244: aload 0
      // 245: aload 8
      // 247: invokespecial org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.<init> (Lorg/rusherhack/core/command/processing/CommandProcessingSink;Lorg/rusherhack/core/command/CommandData;Lorg/rusherhack/core/command/CommandData$MethodData;)V
      // 24a: ldc2_w -6392640524382519414
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 253: pop
      // 254: aload 4
      // 256: ifnonnull 296
      // 259: aload 6
      // 25b: goto 206
      // 25e: ldc2_w -6390248486010776315
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast java/lang/Exception
      // 267: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 26a: athrow
      // 26b: aload 7
      // 26d: ifnull 296
      // 270: aload 5
      // 272: ldc2_w -6391500736019571833
      // 275: lload 2
      // 276: pop2
      // 277: pop2
      // 278: getfield org/rusherhack/core/command/processing/CommandProcessingSink.arguments Ljava/util/ArrayList;
      // 27b: aload 1
      // 27c: ldc2_w -6391921753522320637
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 285: pop
      // 286: goto 296
      // 289: ldc2_w -6390248486010776315
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: checkcast java/lang/Exception
      // 292: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 295: athrow
      // 296: return
   }

   public CommandData getCommandData() {
      long var1 = a ^ 37086662454048L;
      long var10001 = -8835386322568898874L;
      return this.commandData;
   }

   public String getCommandString() {
      long var1 = a ^ 56588312342785L;
      long var10001 = -6962872438101900113L;
      var10001 = -6969831511464011324L;
      return this.commandString.toString();
   }

   public CommandProcessingSink$MethodProcessor getCurrentEntry() {
      long var1 = a ^ 59351868665682L;
      long var10001 = -9146663688142473719L;
      return this.Ĝ;
   }

   public List<String> getArguments() {
      long var1 = a ^ 113550534651429L;
      long var10001 = -4583292747995169617L;
      return this.arguments;
   }

   public CommandProcessingSink$ProcessedCommand finish(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/processing/CommandProcessingSink.a J
      // 003: ldc2_w 27774303769073
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9201565163456010290
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.ճ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 9201801868361755671
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/core/command/processing/CommandProcessingSink.commandData Lorg/rusherhack/core/command/CommandData;
      // 021: ifnonnull 060
      // 024: new org/rusherhack/core/command/exceptions/UnknownCommandException
      // 027: dup
      // 028: aload 5
      // 02a: ldc2_w 9201978563301738698
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getfield org/rusherhack/core/command/processing/CommandProcessingSink.inputBuffer Ljava/lang/StringBuilder;
      // 033: ldc2_w 9200314502685268588
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 03c: sipush 10097
      // 03f: ldc2_w 7822006709460131152
      // 042: lload 2
      // 043: lxor
      // 044: pop2
      // 045: pop
      // 046: ldc_w "Unknown command: "
      // 049: swap
      // 04a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 04f: invokespecial org/rusherhack/core/command/exceptions/UnknownCommandException.<init> (Ljava/lang/String;)V
      // 052: athrow
      // 053: ldc2_w 9200067516455144953
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/Exception
      // 05c: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05f: athrow
      // 060: aconst_null
      // 061: astore 9
      // 063: bipush 2
      // 064: bipush 5
      // 065: iand
      // 066: bipush 1
      // 067: dup
      // 068: pop2
      // 069: istore 10
      // 06b: aload 5
      // 06d: ldc2_w 9199959559686449080
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: getfield org/rusherhack/core/command/processing/CommandProcessingSink.candidates Ljava/util/LinkedHashMap;
      // 076: ldc2_w 9200832672589746922
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual java/util/LinkedHashMap.keySet ()Ljava/util/Set;
      // 07f: ldc2_w 9200677631018034473
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 08a: astore 7
      // 08c: aload 7
      // 08e: ldc2_w 9200604614791184594
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 099: ifeq 351
      // 09c: aload 7
      // 09e: ldc2_w 9201403129475708630
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a9: checkcast org/rusherhack/core/command/CommandData
      // 0ac: astore 8
      // 0ae: aload 5
      // 0b0: ldc2_w 9199959559686449080
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getfield org/rusherhack/core/command/processing/CommandProcessingSink.candidates Ljava/util/LinkedHashMap;
      // 0b9: aload 8
      // 0bb: ldc2_w 9202284861795463780
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual java/util/LinkedHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c4: checkcast java/util/HashSet
      // 0c7: ldc2_w 9201277293280312647
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 0d0: astore 8
      // 0d2: aload 8
      // 0d4: ldc2_w 9200604614791184594
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0df: ifeq 08c
      // 0e2: aload 8
      // 0e4: ldc2_w 9201403129475708630
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ef: checkcast org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor
      // 0f2: astore 0
      // 0f3: aload 5
      // 0f5: dup
      // 0f6: aload 0
      // 0f7: ldc2_w 9201884755417843882
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: putfield org/rusherhack/core/command/processing/CommandProcessingSink.Ĝ Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor;
      // 100: ldc2_w 9201031626234332027
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: getfield org/rusherhack/core/command/processing/CommandProcessingSink.arguments Ljava/util/ArrayList;
      // 109: aload 0
      // 10a: ldc2_w 9200083022738093749
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: getfield org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.ʪ I
      // 113: aload 5
      // 115: ldc2_w 9201031626234332027
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getfield org/rusherhack/core/command/processing/CommandProcessingSink.arguments Ljava/util/ArrayList;
      // 11e: ldc2_w 9201125210251019864
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual java/util/ArrayList.size ()I
      // 127: ldc2_w 9201239239107227450
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual java/util/ArrayList.subList (II)Ljava/util/List;
      // 130: bipush 2
      // 131: bipush 5
      // 132: iand
      // 133: bipush 1
      // 134: dup
      // 135: pop2
      // 136: anewarray 52
      // 139: bipush 1
      // 13a: dup
      // 13b: pop2
      // 13c: ldc2_w 9201188271010717282
      // 13f: lload 2
      // 140: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/core/command/processing/CommandProcessingSink.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: checkcast [Ljava/lang/String;
      // 148: astore 6
      // 14a: bipush 3
      // 14b: bipush 5
      // 14c: iand
      // 14d: dup
      // 14e: dup
      // 14f: pop2
      // 150: istore 11
      // 152: aload 0
      // 153: aload 6
      // 155: ldc2_w 9201642208182437359
      // 158: lload 2
      // 159: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/processing/CommandProcessingSink.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: aload 0
      // 15f: aload 4
      // 161: ifnonnull 0a9
      // 164: aload 4
      // 166: ifnonnull 360
      // 169: goto 206
      // 16c: ldc2_w 9200067516455144953
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: checkcast java/lang/Exception
      // 175: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 178: athrow
      // 179: astore 6
      // 17b: aload 6
      // 17d: instanceof org/rusherhack/core/command/exceptions/BadSyntaxException
      // 180: aload 4
      // 182: ifnonnull 1d5
      // 185: ifeq 205
      // 188: goto 198
      // 18b: ldc2_w 9200067516455144953
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: checkcast java/lang/Exception
      // 194: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 197: athrow
      // 198: aload 6
      // 19a: ldc2_w 9202224934265536849
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 1a3: sipush 16538
      // 1a6: ldc2_w 7893252728736135866
      // 1a9: lload 2
      // 1aa: lxor
      // 1ab: pop2
      // 1ac: pop
      // 1ad: ldc_w "few"
      // 1b0: ldc2_w 9202764843722409403
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast java/lang/String
      // 1b9: ldc2_w 9200285157017972964
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast java/lang/CharSequence
      // 1c2: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1c5: goto 1d5
      // 1c8: ldc2_w 9200067516455144953
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/lang/Exception
      // 1d1: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d4: athrow
      // 1d5: aload 4
      // 1d7: ifnonnull 203
      // 1da: ifeq 205
      // 1dd: goto 1ed
      // 1e0: ldc2_w 9200067516455144953
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/Exception
      // 1e9: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ec: athrow
      // 1ed: bipush 3
      // 1ee: bipush 4
      // 1ef: iand
      // 1f0: bipush 1
      // 1f1: dup
      // 1f2: pop2
      // 1f3: goto 203
      // 1f6: ldc2_w 9200067516455144953
      // 1f9: lload 2
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: checkcast java/lang/Exception
      // 1ff: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 202: athrow
      // 203: istore 11
      // 205: aload 0
      // 206: ldc2_w 9202025890926441982
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getParsedArguments ()Ljava/util/LinkedHashMap;
      // 20f: ldc2_w 9200484463010506883
      // 212: lload 2
      // 213: pop2
      // 214: pop2
      // 215: invokevirtual java/util/HashMap.size ()I
      // 218: aload 0
      // 219: ldc2_w 9200371623160323241
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getMethodData ()Lorg/rusherhack/core/command/CommandData$MethodData;
      // 222: ldc2_w 9202488372206534639
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: invokevirtual org/rusherhack/core/command/CommandData$MethodData.arguments ()Ljava/util/List;
      // 22b: ldc2_w 9202687958068831938
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokeinterface java/util/List.size ()I 1
      // 236: aload 4
      // 238: ifnonnull 266
      // 23b: if_icmpne 264
      // 23e: goto 24e
      // 241: ldc2_w 9200067516455144953
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: checkcast java/lang/Exception
      // 24a: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24d: athrow
      // 24e: bipush 3
      // 24f: bipush 5
      // 250: iand
      // 251: dup
      // 252: dup
      // 253: pop2
      // 254: goto 268
      // 257: ldc2_w 9200067516455144953
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast java/lang/Exception
      // 260: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 263: athrow
      // 264: bipush 0
      // 265: bipush 1
      // 266: dup
      // 267: pop2
      // 268: istore 6
      // 26a: aload 9
      // 26c: aload 0
      // 26d: ldc2_w 9200083022738093749
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: getfield org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.ʪ I
      // 276: aload 0
      // 277: ldc2_w 9202025890926441982
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getParsedArguments ()Ljava/util/LinkedHashMap;
      // 280: ldc2_w 9200484463010506883
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: invokevirtual java/util/HashMap.size ()I
      // 289: iadd
      // 28a: istore 12
      // 28c: ifnull 345
      // 28f: iload 11
      // 291: aload 4
      // 293: ifnonnull 2e4
      // 296: goto 2a6
      // 299: ldc2_w 9200067516455144953
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: checkcast java/lang/Exception
      // 2a2: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a5: athrow
      // 2a6: ifne 2e2
      // 2a9: goto 2b9
      // 2ac: ldc2_w 9200067516455144953
      // 2af: lload 2
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: checkcast java/lang/Exception
      // 2b5: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2b8: athrow
      // 2b9: iload 1
      // 2ba: aload 4
      // 2bc: ifnonnull 311
      // 2bf: goto 2cf
      // 2c2: ldc2_w 9200067516455144953
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast java/lang/Exception
      // 2cb: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2ce: athrow
      // 2cf: ifeq 30f
      // 2d2: goto 2e2
      // 2d5: ldc2_w 9200067516455144953
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: checkcast java/lang/Exception
      // 2de: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2e1: athrow
      // 2e2: iload 12
      // 2e4: aload 4
      // 2e6: ifnonnull 33d
      // 2e9: iload 10
      // 2eb: if_icmplt 32b
      // 2ee: goto 2fe
      // 2f1: ldc2_w 9200067516455144953
      // 2f4: lload 2
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: checkcast java/lang/Exception
      // 2fa: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2fd: athrow
      // 2fe: aload 0
      // 2ff: goto 346
      // 302: ldc2_w 9200067516455144953
      // 305: lload 2
      // 306: pop2
      // 307: pop2
      // 308: checkcast java/lang/Exception
      // 30b: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 30e: athrow
      // 30f: iload 12
      // 311: aload 4
      // 313: ifnonnull 33d
      // 316: iload 10
      // 318: if_icmpgt 345
      // 31b: goto 32b
      // 31e: ldc2_w 9200067516455144953
      // 321: lload 2
      // 322: pop2
      // 323: pop2
      // 324: checkcast java/lang/Exception
      // 327: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 32a: athrow
      // 32b: iload 6
      // 32d: goto 33d
      // 330: ldc2_w 9200067516455144953
      // 333: lload 2
      // 334: pop2
      // 335: pop2
      // 336: checkcast java/lang/Exception
      // 339: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 33c: athrow
      // 33d: aload 4
      // 33f: ifnonnull 0df
      // 342: ifeq 0d2
      // 345: aload 0
      // 346: astore 9
      // 348: iload 12
      // 34a: istore 10
      // 34c: aload 4
      // 34e: ifnull 0d2
      // 351: aload 5
      // 353: aload 9
      // 355: ldc2_w 9201884755417843882
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: putfield org/rusherhack/core/command/processing/CommandProcessingSink.Ĝ Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor;
      // 35e: aload 9
      // 360: aload 4
      // 362: ifnonnull 3a7
      // 365: ifnonnull 3a5
      // 368: goto 378
      // 36b: ldc2_w 9200067516455144953
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: checkcast java/lang/Exception
      // 374: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 377: athrow
      // 378: new org/rusherhack/core/command/exceptions/BadSyntaxException
      // 37b: dup
      // 37c: sipush 19620
      // 37f: ldc2_w 785128283333998214
      // 382: lload 2
      // 383: lxor
      // 384: pop2
      // 385: pop
      // 386: ldc_w "Invalid syntax"
      // 389: ldc2_w 9202621650112585652
      // 38c: lload 2
      // 38d: pop2
      // 38e: pop2
      // 38f: checkcast java/lang/String
      // 392: aload 5
      // 394: invokespecial org/rusherhack/core/command/exceptions/BadSyntaxException.<init> (Ljava/lang/String;Lorg/rusherhack/core/command/processing/CommandProcessingSink;)V
      // 397: athrow
      // 398: ldc2_w 9200067516455144953
      // 39b: lload 2
      // 39c: pop2
      // 39d: pop2
      // 39e: checkcast java/lang/Exception
      // 3a1: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3a4: athrow
      // 3a5: aload 9
      // 3a7: aload 4
      // 3a9: ifnonnull 3e3
      // 3ac: ldc2_w 9199845678615933269
      // 3af: lload 2
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: getfield org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.Õ Lorg/rusherhack/core/command/exceptions/CommandException;
      // 3b5: ifnull 3e1
      // 3b8: goto 3c8
      // 3bb: ldc2_w 9200067516455144953
      // 3be: lload 2
      // 3bf: pop2
      // 3c0: pop2
      // 3c1: checkcast java/lang/Exception
      // 3c4: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3c7: athrow
      // 3c8: aload 9
      // 3ca: ldc2_w 9199845678615933269
      // 3cd: lload 2
      // 3ce: pop2
      // 3cf: pop2
      // 3d0: getfield org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.Õ Lorg/rusherhack/core/command/exceptions/CommandException;
      // 3d3: athrow
      // 3d4: ldc2_w 9200067516455144953
      // 3d7: lload 2
      // 3d8: pop2
      // 3d9: pop2
      // 3da: checkcast java/lang/Exception
      // 3dd: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3e0: athrow
      // 3e1: aload 9
      // 3e3: ldc2_w 9202967895946897703
      // 3e6: lload 2
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.processed ()Lorg/rusherhack/core/command/processing/CommandProcessingSink$ProcessedCommand;
      // 3ec: areturn
   }

   public CommandProcessingSink(CommandManager var1, CommandProcessor var2) {
      long var3 = a ^ 108731739020233L;
      long var9 = -753511377392692726L;
      ճ();
      super();
      long var10010 = -753467085948525009L;
      this.commandData = null;
      long var10012 = -752467844953043069L;
      this.commandString = new StringJoiner("a");
      StringBuilder var10008 = new StringBuilder();
      long var10009 = -753362168464768270L;
      this.inputBuffer = var10008;
      ArrayList var10007 = new ArrayList();
      long var12 = -754113083223733949L;
      this.arguments = var10007;
      LinkedHashMap var10006 = new LinkedHashMap();
      long var11 = -750788460503274112L;
      this.candidates = var10006;
      this.commandManager = var1;
      this.commandProcessor = var2;

      try {
         var9 = -753173429147517048L;
         if (Setting.ԉ()) {
            b<"ë">(new Setting[2], -756435549420417219L, var3);
         }
      } catch (class_151 var6) {
         long var10001 = -750606836460697663L;
         throw a((Exception)var6);
      }
   }

   public static void з(Setting[] var0) {
      ϊ = var0;
   }

   public static Setting[] ճ() {
      return ϊ;
   }

   static {
      long var9 = a ^ 78605500586171L;
      a();
      b<"ë">(null, 8571120272827944015L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "&Òèbó\u0093Ú\fó\u00049*\u0018\u0019Á\u0092(\u0081Æ\u0094I\u001a\u008c\"\u001c\u001a!Ù\u00063P±7övÕö?\u0015\u009dgéÇ&Y^W\u0095\u0080¡âkËMßà/ 0\u000b÷\"ØL*\u00168a6%\u0081\n1ÂZzðÔ\u0083Ï\t\"ùIÐ)\u0014\u00ad\u009b\u0012";
      int var6 = "&Òèbó\u0093Ú\fó\u00049*\u0018\u0019Á\u0092(\u0081Æ\u0094I\u001a\u008c\"\u001c\u001a!Ù\u00063P±7övÕö?\u0015\u009dgéÇ&Y^W\u0095\u0080¡âkËMßà/ 0\u000b÷\"ØL*\u00168a6%\u0081\n1ÂZzðÔ\u0083Ï\t\"ùIÐ)\u0014\u00ad\u009b\u0012"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new String[3];
            return;
         }

         var3 = var4.charAt(var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1439;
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
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink", var10);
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
         throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 46;
               case 1 -> 17;
               case 2 -> 61;
               case 3 -> 52;
               case 4 -> 58;
               case 5 -> 53;
               case 6 -> 4;
               case 7 -> 19;
               case 8 -> 34;
               case 9 -> 5;
               case 10 -> 26;
               case 11 -> 54;
               case 12 -> 2;
               case 13 -> 49;
               case 14 -> 63;
               case 15 -> 48;
               case 16 -> 37;
               case 17 -> 28;
               case 18 -> 41;
               case 19 -> 14;
               case 20 -> 31;
               case 21 -> 16;
               case 22 -> 24;
               case 23 -> 10;
               case 24 -> 60;
               case 25 -> 51;
               case 26 -> 32;
               case 27 -> 27;
               case 28 -> 33;
               case 29 -> 45;
               case 30 -> 15;
               case 31 -> 39;
               case 32 -> 7;
               case 33 -> 30;
               case 34 -> 40;
               case 35 -> 11;
               case 36 -> 1;
               case 37 -> 29;
               case 38 -> 35;
               case 39 -> 38;
               case 40 -> 57;
               case 41 -> 20;
               case 42 -> 18;
               case 43 -> 23;
               case 44 -> 0;
               case 45 -> 55;
               case 46 -> 22;
               case 47 -> 3;
               case 48 -> 8;
               case 49 -> 47;
               case 50 -> 9;
               case 51 -> 25;
               case 52 -> 13;
               case 53 -> 36;
               case 54 -> 43;
               case 55 -> 42;
               case 56 -> 56;
               case 57 -> 50;
               case 58 -> 44;
               case 59 -> 62;
               case 60 -> 12;
               case 61 -> 6;
               case 62 -> 21;
               default -> 59;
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
      e[0] = "92i\u001bH\n%(kGR\u001e5+ VU\r3nmZW\u00127.j\u001bJ\r9#kFI\u00168' vU\u0012;!`Qj\r9#kFI\u00168']\\T\u0014";
      e[1] = "\u0013\u00018\n\u007fn\u000f\u001b:Vez\u001f\u0018qGbi\u0019]<K`v\u001d\u001d;\nNt\u0011\u001e>Ji_\u001d\u0007>";
      e[2] = "y)c\u0001aFe3a]{Ru0*L|Asug@~^w5`\u0001cAy8a\\`Zx<*l|^{:jKCAy8a\\`Zx<WF}X2\u0016a[{\\r\u000bv@pVe(k]";
      e[3] = "\u001d\u007fhse9\u0001ej/\u007f-\u0011f!>x>\u0017#l2z!\u0013cksg>\u001dnj.d%\u001cj!\u001ex!\u001fla9G>\u001dnj.d%\u001cj\\4y'V]}2t)\u0001~j9T#\u001f`n3s";
      e[4] = "?\u0005i0\u00037#\u001fkl\u0019#3\u001c }\u001d+5\u0019z0\u001029Y{j\u0018.#Ya|\u001b'3\u0003}0!.1\u000ekl8, \u0002z";
      e[5] = "\u0011Qc\u0003\u00046\u001a^rLy.\tY{\u0005";
      e[6] = "V\u0015`*\u0019\u0001H\u001dzev\u0006N\u0015o\u0007^\u0007H";
      e[7] = int.class;
      f[7] = "java/lang/Integer";
      e[8] = "\u001fcx!lM\u0001kbn\u000eQ\u0006v";
      e[9] = "/i:NCU1a \u0001%A6`\u001fJ\u0019";
      e[10] = "^NUy\u0005\u007f@FO6b~Q]BlDx";
      e[11] = "\u0003\u000b\u0002N@\u0016\u001f\u0011\u0000\u0012Z\u0002\u000f\u0012K\u0003^\n\t\u0017\u0011NS\u0013\u0005W\u0010\u0014[\u000f\u001fW\n\u0002X\u0006\u000f\r\u0016Nb\u000f\r\u0000\u0000\u0012\u007f\u0006\u001f\n\u0004\u0007W";
      e[12] = "PR1Z\u0002\f[] \u0015c\u0002PV$O";
      e[13] = "\u000b'Z5c\\\u0015/@z\u0001@\u000f-I0\u0005H\u0012.a5=";
      e[14] = boolean.class;
      f[14] = "java/lang/Boolean";
      e[15] = "\bk\u0015]\u0010\u0002\u0016c\u000f\u0012m\u0012\u0016";
      e[16] = "\u000e>F\t\u001f%\u0012$DU\u00051\u0002'\u000fD\u0002\"\u0004bBH\u0000=\u0000\"E\t.?\f!@I\t\u0014\u00008@\u0003 5\u0015$NC)1\u0015-";
      e[17] = "/@;*cv$O*e\u001en7H#,\u000fo,M).?";
      e[18] = "\"P$\u00106N)_5_]Z+T\"\u0005qM&";
      e[19] = "X6r\u001fR;S9cP??S%W\u001b\r\"W9g\u001b";
      e[20] = ")\\o\u000e9z5FmR#n%E&C$}#\u0000kO&b'@l\u000e.w%KxT\"`(]&c$b+OfD\u000ew%KxT\"`(";
      e[21] = ")pi0\u007fS\u0000Iu*}\u000f\u001a]e)6\u001e\u001dNclk\u0018\u0006Ho,\u007fS!Yr6q\u0013\u0015\u0007";
      e[22] = "]K\u0004C\u0000|(k\u000fL\u00113Us\u001cK\u0018z=";
      e[23] = void.class;
      f[23] = "java/lang/Void";
      e[24] = "s\u001c`\u0005b_\u0006<k\ns\u0010g2`\u0001wJ\u0013";
      e[25] = "\u0006c]ptEsCV\u007fe\n\u0012M]taPf";
      e[26] = char.class;
      f[26] = "java/lang/Character";
      e[27] = "!v\rg#z?~\u0017(^{9~\u0015aG`\"y\u001et";
      e[28] = "%*\u000fe\u0018\u0002\f\u0013\u0013\u007f\u001a^\u0016\u0007\u0003|QO\u0011\u0014\u00059\fI\n\u0012\ty\u0018\u0002-\u0003\u0014c\u0016B\u0019]";
      e[29] = "\b**\u0018NO\u00140(DT[\u00043cUSH\u0002v>SHN\u000e6*\u0018o_\u0013,$X[";
      e[30] = "\u000f\u0013?B\n.\u0013\t=\u001e\u0010:\u0003\nv\u000f\u0017)\u0005O;\u0003\u00156\u0001\u000f<B;4\r\f9\u0002\u001c\u0016\u0001\u000f9\u000b\u001d)";
      e[31] = "\u0006v2*rsUseRѱ\u0003\u000f1n\"sh\fy5(NlP/7h~x\u0012)~R";
      e[32] = "0rB\u0003Acva\u0006\\\"s`wz\u000bD$m~\u000b\n\u001fd3\u001bKD\u001dgkqK[\u001dg\f";
      e[33] = "\u0012T$WC7TG`\b %JPu\u0015 !\u0013['U\u00105Q]no";
      e[34] = "Ho\u000fA.5\u001ae\u0014D\u0011t\u000bp\u0006\u0010jw\u001c{mGqfIj\u0016\u001a{j\u0010\u0017";
      e[35] = "cn\u0003yPV$t\u001byj\u00078y\u0013P\u0016ler\u0006#\u0001\u0001\"`\u001b$j\r;aRpV\r;uR\u0019";
      e[36] = "71>R\u0006\u001b.k4\\c\u001d2\u0001\"\u0016\u0002\u0007:Ze\u0012\t\u0001o`\"\b\u0011\u0001U";
      e[37] = "_O+Qm:\\J'N\fkdNhEl}^\tr]lG_\u000b|O6}\u0018\u0011dO\f";
      e[38] = ";\u0011ay+\u0002;\u0019b \u0016\u001ag\u00072\u001d+\u0003iO4pl\u0011tH_";
      e[39] = "\u001e~NN[wQaFV>b!:\bA^t\u001b}\u0012Y^N\u001a\u007f\u001cK\u0004t]e\u0004K>";
      e[40] = "MHR\u0010(j\u0016Y[\u001b\u0011>\u0011Y0Pwo\u001d@AQ,/C%\u0000\u0006/0\u0019T\u0001]on|";
      e[41] = "cz\u0011@25cr\u0012\u0019\u000f7\"sUMs1$\u001e\u0010Hq+ nOI49^";
      e[42] = "\u000bgY\f4=\nk\u000f3* \u0013jnN.\n\u0012cPZ\"-u=KY${OzQA$A\u000bgY\f4=\nk\u000f3";
      e[43] = "\u0007<-I;A\u001dk/\\\\E\u0017mi]1J\u0011y\u0014\u00058\u0012\t?w\u00050\u0011P\u0002";
      e[44] = "\u0000\u0005zeW<R\u000fa`hjT\u0001@0\u0012~T\u0011Q#\u0007x\\\u0010~%\u0013\u0005\b\u0010z)Q>S\u0001s\"h";
      e[45] = "~?zFL\u001e&\"t\u0005qս\u001dw`\u000b\f\u001bww\u007f\u000b\f|";
      e[46] = "A\u0004\"kV)FKac8)\u0013YY7^~\u001eP(6\u0005>@5hx\u0007=\u0018_hg\u0007=\u007f";
      e[47] = "\u0012P-,\u00004AIz%`>\u0014^\u00018\u001b*\u0010M)U[/\u0013B~o\u001c5\u000bBD";
      e[48] = "tT4DO~'Qc<\u001aet\u0006r@s5a\u0001j\u0006Ir{\u0019j<\u001c3yP0\f\bq\u007f\u0019\n";
      e[49] = "m\"|u,a>'+\r{vcx+k|]oa+\rnpj\"2qo|<";
      e[50] = "\u0005Dm\u0015WrVA:mſ\u0002W\u00031QT;\u0005\t*T";
      e[51] = "\u0003\u000e\u0011\u0012w2P\u000bFj*$\u0010LS 6,\u0006\\Uj!?\u0013]B\u0004;)\nX";
      e[52] = "/\u000b@Mq?.\u0007\u0016rn.-/A\u000ea$=\u0011,Oe}5WOOm~lj";
      e[53] = "4\u0001c\u0011M:s\u001b{\u0011wdb\u0019f\r\u0017\u00002\u001dfK\u001cmu\u000f{Lw";
      e[54] = "(^TZ\",{[\u0003\"ե\\!\u0019\bR#7\"QSX\u001e";
      e[55] = "+<\u00017\u007f\u0015y6\u001a2@Th#\bf;W\u0012*\u000501J\u007f?Srq,}y\u00050z\u001ci;\u0003y@";
      e[56] = "S\u000fM\u00023KS\u0007N[\u000eT\t\"\t\u001cgYn\u000b\u0014\nj\u0019\u0016\f\u0019\u0016e(\u000e\f\u001f\u0002?P\t\u0001\u0003\r\u000e";
      e[57] = "3\u0011\u0013By\u0007u\u0002W\u001d\u001a\u0005r\u0012o\u001ba\u0002\u000fEI\u0015 \u0015b\u0002[\b'~2\u001aD@q\u0013u\bYG\u001aCkFOGyCcE\u0016z";
      e[58] = "\u0018'yi\u0017\u0005\u001fh:ay\rZ{xl\u0005\u000b\\\u0016=i\u0007\u0011XfbhB\u0003&";
      e[59] = ";B~`\u0018=dC;rf+i^|\u001dV+:OelWpz\u0011\u0000";
      e[60] = "\u0018\bofj{C\u0019fmS8T\u0019\r&5~H\u0000|'n>\u0016e=pm!L\u0014<+-\u007f)Uk(2%XT0hl@";
      e[61] = " F\u0007h\u0015$sCP\u0010B3.\u001cPvE\u0011\"\u001fP\u007fD.K\u001dVoPe*\u0017D~X";
      e[62] = "-0N{o^~5\u0019\u0003:T)r\u0015n5R=\u000fLjk\u0016%v\ny/I";
      e[63] = "O\u001a\nc\r+\t\tN<n)\u0012\u0001_[S0\u001cIY6\u0014\"\u0001N2";
      e[64] = "\u000e$\u001a\u0002IVQ%_\u00107FX3\"\u0012GZ1y\u001b@JA[y\u0004@J&";
      e[65] = "\u007f\u00179c\u0011a'\u001eva.nj\u0002|tRhlo9qPrh\u001ffp\u0015`\u0016";
      e[66] = "nt_9>ZtbF<SU\u007fDA-/E\u00048[j.Sn8Dj.4";
      e[67] = "|f\t\u0018`\u007f'w\u0000\u0013Y' z0\u0005%D$sT\u0016f*|z\u001b\u0014Y";
      e[68] = "\u0011X2',7\u000bN+\"A%\u001c~51 ?\u0014%r5+9A\u001f5/39{";
      e[69] = "Q+\u001f\u001e\u001cJ\u0003!\u0004\u001b#\u001c\u0005/8O_\u0013\u000f?1K_\u001ah9C\u001bR\u0014\u0005#\u0014\u0019Gs";
      e[70] = "F\"\u000b\u001a7'\u001d3\u0002\u0011\u000eg\u0016=\u0004j3~\u0018u\u0002\u0007tl\u0005ri";
      e[71] = "\u0006->\u00001VU(ixfA\bwi\u001ea}\u0011ha\u001eb&\u000fy`Fh\\\u0016#jH";
      e[72] = "lqcf\u001et?t4\u001eK\u0004l<4gBa?%cn\"ou'$~G<lp-\u001e";
      e[73] = "`\u0002z\u001bhf2\ba\u001eW˽YGzHm44\u0000hUj";
      e[74] = "s\u0016\u0018\u0012\u007fFi\u0000\u0001\u0017\u0012Aa\u0013\u000e\u0018~(\"\u0015\t\u001e(\u0012e\u000f\u0011\u001e\u0012Bd\u0010\u000f\u0013|Xr\t\n~";
      e[75] = "VzJ\u0004F\u0003\u0011`R\u0004|R\nb\\\r\u001d_\u0016\u0004L\u001f\u0019^\u0004=B\u000e\u0015Zm5_[\u0001^\u00075@[\u00019";
      e[76] = "1\u007f\u0001\u001e<5;m\u0010\u0016\r;8l5\u0000h1<v\u0012+d(<\u0010E\u0019g4o*\u0002\u0003\u007f4Un\u001f\u000b2$)o\u0013]\r";
      e[77] = "C\u0017>\u00058m\u0011\u001d%\u0000\u0007\u0089z\u0002bGel\u001b\u00038S9";
      e[78] = "7{\u000f0rI.!\u0005>\u0017Z9|oblV2yVl}Z6\u0010\rew\r0j\u0014?}\u0003U";
      e[79] = "nHTD\u001ey=M\u0003<I`c\u001b\u000bPKuh\fj\rOkuNQV^b~";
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
               var12 = b(877875936075763L, 0L);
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
               var23 = b(877875936075763L, 0L);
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
               var23 = b(877875936075763L, 0L);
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
         if (var8 != 193 && var8 != 'r' && var8 != 246 && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
