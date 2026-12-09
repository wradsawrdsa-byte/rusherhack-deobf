package org.rusherhack.client.impl;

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
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import org.rusherhack.local.LocalAccess;

public final class C_531B31 {
   private final class_2371<class_1799> ɞ;
   private static final long a = C_D10D50.a(-4654936639217331986L, -3082337075952066138L, MethodHandles.lookup().lookupClass()).a(226392078426671L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[98];
   private static final String[] g = new String[98];

   private File Ԥ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_531B31.a J
      // 03: ldc2_w 109031989868803
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1305948055534677376
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w -1305588354201886182
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e: ldc2_w -1305406775381545134
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 27: iload 3
      // 28: ifeq 78
      // 2b: ifnonnull 66
      // 2e: goto 3e
      // 31: ldc2_w -1305150695702561426
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast java/lang/Throwable
      // 3a: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3d: athrow
      // 3e: sipush 10800
      // 41: ldc2_w 7006892434281911630
      // 44: lload 1
      // 45: lxor
      // 46: pop2
      // 47: pop
      // 48: ldc "9+$%&':.+;/0"
      // 4a: ldc2_w -1297723338372154964
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast java/lang/String
      // 53: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 56: goto 81
      // 59: ldc2_w -1305150695702561426
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast java/lang/Throwable
      // 62: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 65: athrow
      // 66: ldc2_w -1305588354201886182
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6f: ldc2_w -1305406775381545134
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 78: ldc2_w -1298901938154335107
      // 7b: lload 1
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield net/minecraft/class_642.field_3761 Ljava/lang/String;
      // 81: ldc "'"
      // 83: ldc2_w -1298947957258505414
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: checkcast java/lang/String
      // 8c: ldc "\u001d"
      // 8e: ldc2_w -1297723338372154964
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: checkcast java/lang/String
      // 97: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 9a: ldc2_w -1305287465535724830
      // 9d: lload 1
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast java/lang/CharSequence
      // a3: checkcast java/lang/CharSequence
      // a6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // a9: astore 0
      // aa: new java/io/File
      // ad: dup
      // ae: ldc2_w -1305051651788103360
      // b1: lload 1
      // b2: pop2
      // b3: pop2
      // b4: getstatic org/rusherhack/client/impl/Module_1A2A56.Ȳ Ljava/io/File;
      // b7: aload 0
      // b8: ldc2_w -1305588354201886182
      // bb: lload 1
      // bc: pop2
      // bd: pop2
      // be: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c1: ldc2_w -1304757765849626916
      // c4: lload 1
      // c5: pop2
      // c6: pop2
      // c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // ca: ldc2_w -1304386436198404988
      // cd: lload 1
      // ce: pop2
      // cf: pop2
      // d0: invokevirtual net/minecraft/class_1297.method_5667 ()Ljava/util/UUID;
      // d3: ldc2_w -1304011678162226382
      // d6: lload 1
      // d7: pop2
      // d8: pop2
      // d9: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // dc: sipush 11657
      // df: ldc2_w 3149528013240292083
      // e2: lload 1
      // e3: lxor
      // e4: pop2
      // e5: pop
      // e6: ldc "__"
      // e8: swap
      // e9: sipush 13684
      // ec: ldc2_w 3528478087865289231
      // ef: lload 1
      // f0: lxor
      // f1: pop2
      // f2: pop
      // f3: ldc ".json"
      // f5: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // fa: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // fd: areturn
   }

   public class_2371<class_1799> п() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_531B31.a J
      // 003: ldc2_w 20522020795338
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -1789232317515053647
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 014: aload 4
      // 016: ldc2_w -1789548036078062385
      // 019: lload 1
      // 01a: pop2
      // 01b: pop2
      // 01c: getfield org/rusherhack/client/impl/C_531B31.ɞ Lnet/minecraft/class_2371;
      // 01f: ldc2_w -1789048880505339354
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual net/minecraft/class_2371.clear ()V
      // 028: istore 3
      // 029: ldc2_w -1789917188163049261
      // 02c: lload 1
      // 02d: pop2
      // 02e: pop2
      // 02f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 032: iload 3
      // 033: ifne 06b
      // 036: ldc2_w -1788526936035832811
      // 039: lload 1
      // 03a: pop2
      // 03b: pop2
      // 03c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03f: ifnull 077
      // 042: goto 052
      // 045: ldc2_w -1789514716703393881
      // 048: lload 1
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast java/lang/Throwable
      // 04e: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 051: athrow
      // 052: ldc2_w -1789917188163049261
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05b: goto 06b
      // 05e: ldc2_w -1789514716703393881
      // 061: lload 1
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/Throwable
      // 067: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06a: athrow
      // 06b: ldc2_w -1787194998867908056
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 074: ifnonnull 086
      // 077: aconst_null
      // 078: areturn
      // 079: ldc2_w -1789514716703393881
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast java/lang/Throwable
      // 082: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 085: athrow
      // 086: aload 4
      // 088: ldc2_w -1790448299219096545
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual org/rusherhack/client/impl/C_531B31.Ԥ ()Ljava/io/File;
      // 091: dup
      // 092: astore 0
      // 093: ldc2_w -1787779349712494911
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual java/io/File.exists ()Z
      // 09c: ifne 0ae
      // 09f: aconst_null
      // 0a0: areturn
      // 0a1: ldc2_w -1789514716703393881
      // 0a4: lload 1
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast java/lang/Throwable
      // 0aa: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ad: athrow
      // 0ae: ldc2_w -1787284954794781253
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 0b7: new java/io/FileReader
      // 0ba: dup
      // 0bb: aload 0
      // 0bc: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 0bf: ldc2_w -1786667029727211729
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/io/Reader
      // 0c8: invokevirtual com/google/gson/Gson.newJsonReader (Ljava/io/Reader;)Lcom/google/gson/stream/JsonReader;
      // 0cb: astore 0
      // 0cc: ldc2_w -1787284954794781253
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 0d5: aload 0
      // 0d6: ldc com/google/gson/JsonObject
      // 0d8: ldc2_w -1788292757884392981
      // 0db: lload 1
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast java/lang/reflect/Type
      // 0e1: checkcast com/google/gson/stream/JsonReader
      // 0e4: invokevirtual com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 0e7: checkcast com/google/gson/JsonObject
      // 0ea: astore 7
      // 0ec: bipush 2
      // 0ed: bipush 5
      // 0ee: iand
      // 0ef: bipush 1
      // 0f0: dup
      // 0f1: pop2
      // 0f2: dup
      // 0f3: istore 6
      // 0f5: aload 4
      // 0f7: ldc2_w -1789548036078062385
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/C_531B31.ɞ Lnet/minecraft/class_2371;
      // 100: ldc2_w -1787351800232303326
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual net/minecraft/class_2371.size ()I
      // 109: if_icmpge 2ab
      // 10c: aload 7
      // 10e: iload 6
      // 110: ldc2_w -1786602851965925807
      // 113: lload 1
      // 114: pop2
      // 115: pop2
      // 116: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 119: ldc2_w -1789698098852316882
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/String
      // 122: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 125: dup
      // 126: astore 5
      // 128: iload 3
      // 129: ifne 190
      // 12c: ifnonnull 153
      // 12f: goto 13f
      // 132: ldc2_w -1789514716703393881
      // 135: lload 1
      // 136: pop2
      // 137: pop2
      // 138: checkcast java/lang/Throwable
      // 13b: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13e: athrow
      // 13f: iload 3
      // 140: ifeq 2a3
      // 143: goto 153
      // 146: ldc2_w -1789514716703393881
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast java/lang/Throwable
      // 14f: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 152: athrow
      // 153: aload 5
      // 155: ldc2_w -1786839374158332590
      // 158: lload 1
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 15e: sipush 19031
      // 161: ldc2_w 6926248821544042467
      // 164: lload 1
      // 165: lxor
      // 166: pop2
      // 167: pop
      // 168: ldc_w "nbt"
      // 16b: ldc2_w -1787854058394535437
      // 16e: lload 1
      // 16f: pop2
      // 170: pop2
      // 171: checkcast java/lang/String
      // 174: ldc2_w -1789698098852316882
      // 177: lload 1
      // 178: pop2
      // 179: pop2
      // 17a: checkcast java/lang/String
      // 17d: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 180: goto 190
      // 183: ldc2_w -1789514716703393881
      // 186: lload 1
      // 187: pop2
      // 188: pop2
      // 189: checkcast java/lang/Throwable
      // 18c: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18f: athrow
      // 190: ldc2_w -1788227166581004723
      // 193: lload 1
      // 194: pop2
      // 195: pop2
      // 196: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 199: dup
      // 19a: astore 5
      // 19c: iload 3
      // 19d: ifne 1e8
      // 1a0: sipush 21797
      // 1a3: ldc2_w 6296158817913610389
      // 1a6: lload 1
      // 1a7: lxor
      // 1a8: pop2
      // 1a9: pop
      // 1aa: ldc_w "$7&."
      // 1ad: ldc2_w -1786522793650424987
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast java/lang/String
      // 1b6: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 1b9: ldc2_w -1790039041878835092
      // 1bc: lload 1
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1c2: ifeq 1e6
      // 1c5: goto 1d5
      // 1c8: ldc2_w -1789514716703393881
      // 1cb: lload 1
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/lang/Throwable
      // 1d1: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d4: athrow
      // 1d5: aconst_null
      // 1d6: goto 1f4
      // 1d9: ldc2_w -1789514716703393881
      // 1dc: lload 1
      // 1dd: pop2
      // 1de: pop2
      // 1df: checkcast java/lang/Throwable
      // 1e2: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e5: athrow
      // 1e6: aload 5
      // 1e8: ldc2_w -1788790694425905398
      // 1eb: lload 1
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: checkcast java/lang/String
      // 1f1: invokestatic net/minecraft/class_2512.method_32260 (Ljava/lang/String;)Lnet/minecraft/class_2487;
      // 1f4: astore 8
      // 1f6: aload 8
      // 1f8: ifnonnull 20f
      // 1fb: iload 3
      // 1fc: ifeq 2a3
      // 1ff: goto 20f
      // 202: ldc2_w -1789514716703393881
      // 205: lload 1
      // 206: pop2
      // 207: pop2
      // 208: checkcast java/lang/Throwable
      // 20b: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 20e: athrow
      // 20f: ldc2_w -1786981446598465880
      // 212: lload 1
      // 213: pop2
      // 214: pop2
      // 215: getstatic net/minecraft/class_1799.field_24671 Lcom/mojang/serialization/Codec;
      // 218: ldc2_w -1789917188163049261
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 221: ldc2_w -1787194998867908056
      // 224: lload 1
      // 225: pop2
      // 226: pop2
      // 227: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 22a: ldc2_w -1787152608252536541
      // 22d: lload 1
      // 22e: pop2
      // 22f: pop2
      // 230: invokevirtual net/minecraft/class_1937.method_30349 ()Lnet/minecraft/class_5455;
      // 233: ldc2_w -1787524357532447215
      // 236: lload 1
      // 237: pop2
      // 238: pop2
      // 239: getstatic net/minecraft/class_2509.field_11560 Lnet/minecraft/class_2509;
      // 23c: ldc2_w -1790326218890486920
      // 23f: lload 1
      // 240: pop2
      // 241: pop2
      // 242: checkcast com/mojang/serialization/DynamicOps
      // 245: invokeinterface net/minecraft/class_7225$class_7874.method_57093 (Lcom/mojang/serialization/DynamicOps;)Lnet/minecraft/class_6903; 2
      // 24a: aload 8
      // 24c: ldc2_w -1788101360812395467
      // 24f: lload 1
      // 250: pop2
      // 251: pop2
      // 252: checkcast com/mojang/serialization/DynamicOps
      // 255: invokeinterface com/mojang/serialization/Decoder.parse (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult; 3
      // 25a: dup
      // 25b: astore 5
      // 25d: instanceof com/mojang/serialization/DataResult$Success
      // 260: iload 3
      // 261: ifne 2a8
      // 264: ifeq 2a3
      // 267: goto 277
      // 26a: ldc2_w -1789514716703393881
      // 26d: lload 1
      // 26e: pop2
      // 26f: pop2
      // 270: checkcast java/lang/Throwable
      // 273: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 276: athrow
      // 277: aload 5
      // 279: checkcast com/mojang/serialization/DataResult$Success
      // 27c: astore 5
      // 27e: aload 4
      // 280: ldc2_w -1789548036078062385
      // 283: lload 1
      // 284: pop2
      // 285: pop2
      // 286: getfield org/rusherhack/client/impl/C_531B31.ɞ Lnet/minecraft/class_2371;
      // 289: iload 6
      // 28b: aload 5
      // 28d: ldc2_w -1789163120972479960
      // 290: lload 1
      // 291: pop2
      // 292: pop2
      // 293: invokevirtual com/mojang/serialization/DataResult$Success.value ()Ljava/lang/Object;
      // 296: checkcast net/minecraft/class_1799
      // 299: ldc2_w -1788947138214975898
      // 29c: lload 1
      // 29d: pop2
      // 29e: pop2
      // 29f: invokevirtual net/minecraft/class_2371.set (ILjava/lang/Object;)Ljava/lang/Object;
      // 2a2: pop
      // 2a3: iinc 6 1
      // 2a6: iload 6
      // 2a8: goto 0f5
      // 2ab: aload 4
      // 2ad: ldc2_w -1789548036078062385
      // 2b0: lload 1
      // 2b1: pop2
      // 2b2: pop2
      // 2b3: getfield org/rusherhack/client/impl/C_531B31.ɞ Lnet/minecraft/class_2371;
      // 2b6: astore 6
      // 2b8: aload 0
      // 2b9: iload 3
      // 2ba: ifne 2d1
      // 2bd: ifnull 2da
      // 2c0: goto 2d0
      // 2c3: ldc2_w -1789514716703393881
      // 2c6: lload 1
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: checkcast java/lang/Throwable
      // 2cc: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2cf: athrow
      // 2d0: aload 0
      // 2d1: ldc2_w -1788442701276521216
      // 2d4: lload 1
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: invokevirtual com/google/gson/stream/JsonReader.close ()V
      // 2da: aload 6
      // 2dc: areturn
      // 2dd: astore 7
      // 2df: aload 0
      // 2e0: iload 3
      // 2e1: ifne 2f8
      // 2e4: ifnull 319
      // 2e7: goto 2f7
      // 2ea: ldc2_w -1789514716703393881
      // 2ed: lload 1
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: checkcast java/lang/Throwable
      // 2f3: invokestatic org/rusherhack/client/impl/C_531B31.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f6: athrow
      // 2f7: aload 0
      // 2f8: ldc2_w -1788442701276521216
      // 2fb: lload 1
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: invokevirtual com/google/gson/stream/JsonReader.close ()V
      // 301: aload 7
      // 303: iload 3
      // 304: ifeq 31b
      // 307: astore 6
      // 309: aload 7
      // 30b: aload 6
      // 30d: ldc2_w -1788060911800331437
      // 310: lload 1
      // 311: pop2
      // 312: pop2
      // 313: checkcast java/lang/Throwable
      // 316: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 319: aload 7
      // 31b: athrow
      // 31c: astore 0
      // 31d: aload 4
      // 31f: ldc2_w -1787431275944139005
      // 322: lload 1
      // 323: pop2
      // 324: pop2
      // 325: getfield org/rusherhack/client/impl/C_531B31.л Lorg/rusherhack/client/impl/Module_1A2A56;
      // 328: ldc2_w -1786932761518153494
      // 32b: lload 1
      // 32c: pop2
      // 32d: pop2
      // 32e: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 331: sipush 30013
      // 334: ldc2_w 5133752859230142600
      // 337: lload 1
      // 338: lxor
      // 339: pop2
      // 33a: pop
      // 33b: ldc_w "Failed to read enderchest cache"
      // 33e: ldc2_w -1787854058394535437
      // 341: lload 1
      // 342: pop2
      // 343: pop2
      // 344: checkcast java/lang/String
      // 347: bipush 3
      // 348: bipush 1
      // 349: ishr
      // 34a: dup
      // 34b: dup
      // 34c: pop2
      // 34d: anewarray 4
      // 350: bipush 1
      // 351: dup
      // 352: pop2
      // 353: dup
      // 354: bipush 3
      // 355: bipush 3
      // 356: ixor
      // 357: bipush 1
      // 358: dup
      // 359: pop2
      // 35a: aload 0
      // 35b: aastore
      // 35c: ldc2_w -1787477073175007103
      // 35f: lload 1
      // 360: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: aconst_null
      // 366: areturn
   }

   private C_531B31(Module_1A2A56 var1) {
      long var2 = a ^ 31930096648960L;
      int var10001 = (int)e;
      this.л = var1;
      super();
      boolean var10003 = true;
      long var10002 = 1722374816013911281L;
      long var6 = 1728830815736898399L;
      this.ɞ = class_2371.method_10213(var10001, class_1799.field_8037);
   }

   public class_2371<class_1799> ǿ() {
      long var1 = a ^ 43494808081856L;
      long var10001 = 4692762554735661765L;
      return this.ɞ;
   }

   public void Ơ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_531B31.a J
      // 003: ldc2_w 27832606665706
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4680553561162146415
      // 00b: lload 1
      // 00c: invokedynamic Å (JJ)I bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: astore 6
      // 015: ldc2_w -4681240889634541325
      // 018: lload 1
      // 019: invokedynamic E (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: iload 3
      // 01f: ifne 051
      // 022: ldc2_w -4679825227277036491
      // 025: lload 1
      // 026: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ifnull 05d
      // 02e: goto 03b
      // 031: ldc2_w -4680834155415654521
      // 034: lload 1
      // 035: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: ldc2_w -4681240889634541325
      // 03e: lload 1
      // 03f: invokedynamic E (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: goto 051
      // 047: ldc2_w -4680834155415654521
      // 04a: lload 1
      // 04b: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: ldc2_w -4678518301641412088
      // 054: lload 1
      // 055: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ifnonnull 068
      // 05d: return
      // 05e: ldc2_w -4680834155415654521
      // 061: lload 1
      // 062: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: new com/google/gson/JsonObject
      // 06b: dup
      // 06c: invokespecial com/google/gson/JsonObject.<init> ()V
      // 06f: astore 7
      // 071: bipush 5
      // 072: bipush 3
      // 073: ishr
      // 074: bipush 1
      // 075: dup
      // 076: pop2
      // 077: dup
      // 078: istore 5
      // 07a: aload 6
      // 07c: ldc2_w -4680871204801614609
      // 07f: lload 1
      // 080: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -4678669385544499966
      // 088: lload 1
      // 089: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: if_icmpge 1eb
      // 091: aload 6
      // 093: iload 3
      // 094: ifne 1ed
      // 097: goto 0a4
      // 09a: ldc2_w -4680834155415654521
      // 09d: lload 1
      // 09e: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: ldc2_w -4680871204801614609
      // 0a7: lload 1
      // 0a8: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: iload 5
      // 0af: ldc2_w -4678975897281337276
      // 0b2: lload 1
      // 0b3: invokedynamic ë (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: checkcast net/minecraft/class_1799
      // 0bb: dup
      // 0bc: astore 0
      // 0bd: ldc2_w -4681444277668776774
      // 0c0: lload 1
      // 0c1: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ifeq 0da
      // 0c9: iload 3
      // 0ca: ifeq 1e3
      // 0cd: goto 0da
      // 0d0: ldc2_w -4680834155415654521
      // 0d3: lload 1
      // 0d4: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: new com/google/gson/JsonObject
      // 0dd: dup
      // 0de: invokespecial com/google/gson/JsonObject.<init> ()V
      // 0e1: dup
      // 0e2: astore 4
      // 0e4: sipush 6563
      // 0e7: ldc2_w 7651048322123740213
      // 0ea: lload 1
      // 0eb: lxor
      // 0ec: pop2
      // 0ed: pop
      // 0ee: ldc_w "item"
      // 0f1: ldc2_w -4679152263497293357
      // 0f4: lload 1
      // 0f5: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 0
      // 0fb: ldc2_w -4680754084608880673
      // 0fe: lload 1
      // 0ff: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w -4679951246588001411
      // 107: lload 1
      // 108: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w -4679465773246130019
      // 110: lload 1
      // 111: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w -4678300832470876536
      // 119: lload 1
      // 11a: invokedynamic E (JJ)Lcom/mojang/serialization/Codec; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w -4681240889634541325
      // 122: lload 1
      // 123: invokedynamic E (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w -4678518301641412088
      // 12b: lload 1
      // 12c: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w -4678455161137299197
      // 134: lload 1
      // 135: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_5455; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w -4678822287967005135
      // 13d: lload 1
      // 13e: invokedynamic E (JJ)Lnet/minecraft/class_2509; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w -4681649934194801832
      // 146: lload 1
      // 147: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_6903; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 0
      // 14d: ldc2_w -4678394345044988705
      // 150: lload 1
      // 151: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/serialization/DataResult; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: dup
      // 157: astore 8
      // 159: instanceof com/mojang/serialization/DataResult$Success
      // 15c: iload 3
      // 15d: ifne 1e8
      // 160: ifeq 1e3
      // 163: goto 170
      // 166: ldc2_w -4680834155415654521
      // 169: lload 1
      // 16a: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: aload 8
      // 172: checkcast com/mojang/serialization/DataResult$Success
      // 175: ldc2_w -4680482028824258040
      // 178: lload 1
      // 179: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: dup
      // 17f: astore 10
      // 181: instanceof net/minecraft/class_2487
      // 184: iload 3
      // 185: ifne 1e8
      // 188: ifeq 1e3
      // 18b: goto 198
      // 18e: ldc2_w -4680834155415654521
      // 191: lload 1
      // 192: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 10
      // 19a: checkcast net/minecraft/class_2487
      // 19d: astore 9
      // 19f: aload 7
      // 1a1: iload 5
      // 1a3: aload 4
      // 1a5: sipush 29009
      // 1a8: ldc2_w 2504125131286404288
      // 1ab: lload 1
      // 1ac: lxor
      // 1ad: pop2
      // 1ae: pop
      // 1af: ldc_w ",(6"
      // 1b2: ldc2_w -4677844705164940475
      // 1b5: lload 1
      // 1b6: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: aload 9
      // 1bd: ldc2_w -4679277649982699600
      // 1c0: lload 1
      // 1c1: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ldc2_w -4679465773246130019
      // 1c9: lload 1
      // 1ca: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc2_w -4677905384319525263
      // 1d2: lload 1
      // 1d3: invokedynamic Å (IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: aload 4
      // 1da: ldc2_w -4678897668607992895
      // 1dd: lload 1
      // 1de: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: iinc 5 1
      // 1e6: iload 5
      // 1e8: goto 07a
      // 1eb: aload 6
      // 1ed: ldc2_w -4681765348394421185
      // 1f0: lload 1
      // 1f1: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: dup
      // 1f7: astore 5
      // 1f9: ldc2_w -4681387575224993970
      // 1fc: lload 1
      // 1fd: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w -4678604254692323941
      // 205: lload 1
      // 206: invokedynamic E (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: new java/io/FileWriter
      // 20e: dup
      // 20f: aload 5
      // 211: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 214: ldc2_w -4680998377366352626
      // 217: lload 1
      // 218: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/stream/JsonWriter; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: astore 0
      // 21e: pop
      // 21f: ldc2_w -4678604254692323941
      // 222: lload 1
      // 223: invokedynamic E (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: aload 7
      // 22a: aload 0
      // 22b: ldc2_w -4679906763037015660
      // 22e: lload 1
      // 22f: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: aload 0
      // 235: iload 3
      // 236: ifne 23d
      // 239: ifnull 280
      // 23c: aload 0
      // 23d: ldc2_w -4681133192459664648
      // 240: lload 1
      // 241: invokedynamic ë (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: return
      // 247: astore 4
      // 249: aload 0
      // 24a: iload 3
      // 24b: ifne 25f
      // 24e: ifnull 27d
      // 251: goto 25e
      // 254: ldc2_w -4680834155415654521
      // 257: lload 1
      // 258: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: athrow
      // 25e: aload 0
      // 25f: ldc2_w -4681133192459664648
      // 262: lload 1
      // 263: invokedynamic ë (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: aload 4
      // 26a: iload 3
      // 26b: ifeq 27f
      // 26e: astore 8
      // 270: aload 4
      // 272: aload 8
      // 274: ldc2_w -4679376449252029581
      // 277: lload 1
      // 278: invokedynamic ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_531B31.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: aload 4
      // 27f: athrow
      // 280: return
   }

   static {
      a();
      long var5 = a ^ 94446841721873L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[8];
      int var12 = 0;
      String var11 = "+:[m¦ý`¦HFèb¥\u009e\u007fU\u0010¯ã\u0082\u008bnÌsoiO)\u00829\u0014@\u001d\u0010ö\u000eìÿ*â('°FSCH²ÞN\u0010·æÃ¤¡±ïµÕ\u009e©<_°ù^ 8J\u0017ÕÇÔ[ùÂØõ=3\u009a\u009eh\u0014\u0089\u0006A5\u009dÀ®µeF 9\u009a\u0002i\u0010\u001fãåX\u008aÚ+Ý½\u0002\u007f*IìÀu";
      int var13 = "+:[m¦ý`¦HFèb¥\u009e\u007fU\u0010¯ã\u0082\u008bnÌsoiO)\u00829\u0014@\u001d\u0010ö\u000eìÿ*â('°FSCH²ÞN\u0010·æÃ¤¡±ïµÕ\u009e©<_°ù^ 8J\u0017ÕÇÔ[ùÂØõ=3\u009a\u009eh\u0014\u0089\u0006A5\u009dÀ®µeF 9\u009a\u0002i\u0010\u001fãåX\u008aÚ+Ý½\u0002\u007f*IìÀu"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[8];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 5962069151572329122L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "|\u0084ÒU¥\u001a!\u0014Ì(2í\\å\u0092^\u0086\u0097E\u0019à§¶ö\u0012M ³ê¹+\u0004ºsÑT+Ç\u0004uÜKë²^Ú|&ý\u0014º\u0085\"\u0012BØ\u0010\u0017Lac\u0095âO\fË\u0088\u0083Yvýuq";
                  var13 = "|\u0084ÒU¥\u001a!\u0014Ì(2í\\å\u0092^\u0086\u0097E\u0019à§¶ö\u0012M ³ê¹+\u0004ºsÑT+Ç\u0004uÜKë²^Ú|&ý\u0014º\u0085\"\u0012BØ\u0010\u0017Lac\u0095âO\fË\u0088\u0083Yvýuq"
                     .length();
                  var10 = '8';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4748;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_531B31", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_531B31" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 29;
               case 2 -> 40;
               case 3 -> 45;
               case 4 -> 16;
               case 5 -> 17;
               case 6 -> 54;
               case 7 -> 48;
               case 8 -> 7;
               case 9 -> 52;
               case 10 -> 20;
               case 11 -> 12;
               case 12 -> 38;
               case 13 -> 57;
               case 14 -> 6;
               case 15 -> 33;
               case 16 -> 13;
               case 17 -> 26;
               case 18 -> 28;
               case 19 -> 11;
               case 20 -> 34;
               case 21 -> 5;
               case 22 -> 18;
               case 23 -> 37;
               case 24 -> 19;
               case 25 -> 46;
               case 26 -> 56;
               case 27 -> 36;
               case 28 -> 14;
               case 29 -> 25;
               case 30 -> 63;
               case 31 -> 62;
               case 32 -> 43;
               case 33 -> 61;
               case 34 -> 50;
               case 35 -> 49;
               case 36 -> 0;
               case 37 -> 32;
               case 38 -> 8;
               case 39 -> 31;
               case 40 -> 39;
               case 41 -> 4;
               case 42 -> 60;
               case 43 -> 23;
               case 44 -> 35;
               case 45 -> 58;
               case 46 -> 42;
               case 47 -> 27;
               case 48 -> 59;
               case 49 -> 10;
               case 50 -> 9;
               case 51 -> 3;
               case 52 -> 55;
               case 53 -> 15;
               case 54 -> 44;
               case 55 -> 30;
               case 56 -> 51;
               case 57 -> 21;
               case 58 -> 41;
               case 59 -> 53;
               case 60 -> 1;
               case 61 -> 2;
               case 62 -> 24;
               default -> 22;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "T \u0014}4(X(\u00156} D \u0017} 3E*\u0018>}\rD \u0017\u00016&S*\u000b";
      f[1] = void.class;
      g[1] = "java/lang/Void";
      f[2] = "m\u0016!\u00045wa\u001e O|\u007f}\u0016\"\u0004\u0015ka\u0017";
      f[3] = "^sOd\tb[<k`FoQ`";
      f[4] = "Lno4O\u0010Ga~{\u0013\u0019@c|6\u0015Rrvi0";
      f[5] = "\tZt\u0016\u0014\f\u0002UeYu\u0002\t^a\u0003";
      f[6] = "{\t\u001aYj\u001aw\u0001\u001b\u0012#\u0012k\t\u0019YG\u0006w\b2\u001bh\u0018}\b\u0003";
      f[7] = "Q_y4W\u007fZPh{*gIWa2";
      f[8] = int.class;
      g[8] = "java/lang/Integer";
      f[9] = "Ms//Y\u001dQi-sC\tAjfbG\u0001Go</B\u0005RmfΉ";
      f[10] = "\t_F5\u0000x\t_Qi\fw\u0013\u0014Qw\fb\u0014e\u0001*]";
      f[11] = "+|dh~\u0018+|s4r\u001717s*r\u00026F'r%";
      f[12] = "$\u0005\u001fVV;$\u0005\b\nZ4>N\b\u0014Z!9?YK\fc";
      f[13] = "I5)JgNI5>\u0016kAS~>\bkTT\u000flS3\u001e";
      f[14] = "$\u0001w\"I -\u000ftk\n<\"\u001csmH&=\u000fneK!i-uhA,";
      f[15] = "K\u00053P{}K\u0005$\fwrQN$\u0012wgV?uK'&";
      f[16] = "2Q7pGJ2Q ,KE(\u001a 2KP/kqj\u0012\u0014";
      f[17] = "n\u001c)e$\"r\u0006+9>6b\u0005`(:>d\u0000:e7'h@(.7#t\u001c+e;8e\u001b\".x\u001an\n;'3";
      f[18] = "\u000e\nx\u0006\u0001\u0013\u0012\u0010zZ\u001b\u0007\u0002\u00131K\u001c\u0014\u0004VsG\u0014\u0001\b\u0016x\u0006:*\u000e\u001fxM\u0001";
      f[19] = "%pQM{{9jS\u0011ao)i\u0018\u0000eg/lBM`c:n\u0018̟";
      f[20] = "/RY\u001a5?#ZXQ|7?RZ\u001a\u0018##S{V85/I";
      f[21] = "L\"\u001a\u0010CbP8\u0018LYv@;S]]~F>\t\u0010PgJ~\u001eQ_qJ7StBxM\u0013\u0012PW~D%\u000f_E~L>";
      f[22] = "bn[VARbnL\nM]x%L\u0014MH\u007fT\u0019K\u0014";
      f[23] = "xK\u0007}\u0011=xK\u0010!\u001d2b\u0000\u0010?\u001d'eqFgIa";
      f[24] = "*uj>eI#{iw&U,hnqdO3{sygHg^fdit,ir||\u0002\u001aodsmU:";
      f[25] = "\u000fuv\u0010X\r\u000fuaLT\u0002\u0015>aRT\u0017\u0012O0\u000b\u0005]";
      f[26] = "mF#aO/q\\!=U;a_j,Q3gZ0aT7rXjγ";
      f[27] = "\u0005!\u007f:Y \u000e.nu#$\u001d/~:\u0015 \n";
      f[28] = "Sto8]OOnmdG[_m&u@HY(dyH]Uho8fvSa";
      f[29] = "4Q>)99Aq5&(v \u007f>-,,T";
      f[30] = "3\u0005X\u0004\u001b[/\u001fZX\u0001O?\u001c\u0011I\u0005G9\u0019K\u0004\u0000C,\u001b\u0011Ӈ";
      f[31] = "q\bTx\u0007im\u0012V$\u001d}}\u0011\u001d5\u001an{TR8\u001cq\u007f\u000eZ9\u001b2_\u0014Z;\u0014hw\u0015]";
      f[32] = "afUc0Bd)ekrN";
      f[33] = boolean.class;
      g[33] = "java/lang/Boolean";
      f[34] = ",\u0010}!\u001d(%\u001e~h^4*\ryn\u001c.5\u001edf\u001f)a;ia\u0011*&\u001c_\u007f\u0003";
      f[35] = " Iq\u0000bQ)GrI!M&TuOcW9GhG`Pmb}Znl&UiB{";
      f[36] = "j{\"0W}va lMifbk}Ia`g10Dxl'\u0002rJjde6";
      f[37] = "\t\u0006+\u000er \t\u0006<R~/\u0013M<L~:\u0014<i\u0019/z";
      f[38] = "s[F\u001dE=s[QAI2i\u0010Q_I'na\u0003\u0004\u0011f";
      f[39] = "p>!gV:|6 ,\u001f2`>\"gB!a4-$\u001f\u001f`>\"\u001eC<g4>";
      f[40] = "H\u0007N\"\u0005\u0011MHo1B\fG\u0014";
      f[41] = " \u00145\u0011Cl \u0014\"MOc:_\"SOv=.w\u000b\u001c";
      f[42] = "\u001a\u007f\u001fb\u0010;\u0004w\u0005-k\u001b9Z";
      f[43] = "x>6)KUs1'f&Qs-\u0013-\u0014Lw1#-";
      f[44] = ":G\u0010=W@d\u0007\u001e<=\u001bgE\u001dkQ)3\u0001G5\u0006~7BMh\u0003\u001bo\u0002\u0011u=EwH\u00064E\u0005p_\f\f\r\u0000g\b\u00172S@i\t}";
      f[45] = "RP87S\u0013ZLo}6\u0010\u0006L\u0013>Q\u00101^8)[\fk\t<<IGRO1*Nv\u000fV(&Z\u0018\u0001K:E";
      f[46] = "\u001c\u000fTe\u001a\"K\u000b\u001e-*8HV\u00192m(!\u000f\u001foNxDW_3SF\u001c\u000fTe\u001a\"K\u000b\u001e-*";
      f[47] = "\u0003W\u0013P>DETRV\u0002L=\t\u001f\u001e8\u0004Y^\u001bTp4\u0000\t\u0012\u00142PW\rX\\\u0002";
      f[48] = "\"!/>xD5zsq\u001bI-u)lv\u007f7w4|\u001bB,d,yiM+wv\u0000 Y:evx`^-oNgvGug#o \u001c+\u001e";
      f[49] = "AO7\u00042+\u0002D(SM?\u0011@6\u000e\u001akL\u0013m[M8OLl\u0001-/\u0014\u0010#";
      f[50] = "qJ\u001f:;)i]\u001eo[~vMkg4~vK/k;-fCI?`!\"1";
      f[51] = "c\u0017(\fn'8\u0005\"\u001e\u001602\u0012\u0011\u0017T$8\b\u001f\u0006t24\u0012X\u0001x`:\u0004#Wv/;n";
      f[52] = "\u0018\u000e\u0000P\u001a'FN\u000eQpbI\u0002\u0000aMb\u0018\u0014S\u0004\u0015\"D\tm";
      f[53] = "\u001b;;\u0013X{M`a\u0003%\u000b.D\u001cq\u001c'\u001cq?\u0014\u0014;K;";
      f[54] = "b2*2DXcd 3x\u000b<44//\\cioC\u0016\u0000/;</\u0004]0f";
      f[55] = "p\u001cFs-\rbAY.A\u0004s\u0005Tv-6%A\u000f-paqEJa$X{\u001a_kA";
      f[56] = "\r)oI{][' H\u0011O\f+P\u0011,\u0016Zw4F(\\\u0012GlUaF\u0018?7GkT`?0M|HZw2E\u0011";
      f[57] = "\u0004\u0014(jRz\u001b\u0002{g8j\u0005\t'go=]Y}38d\u0014\u000f\"aF{\u0002\\/";
      f[58] = ".c%9wx3r51\rc%z/C0!|:y'g%6rI `~tg(;gc \u00001#lq\":y!d\u001c";
      f[59] = "o\b>\u001c\r\u0013p\u001ei[cМ\u000e\u00013A\u000fS1\b!\u001b\u000f";
      f[60] = "U?\u000fX>.Qc\bQN8HjTP\u0019m\u00169\t<sk\u0019=\u0000X$oSu";
      f[61] = "1\u001c4\u001avoiNb\u0000\u0007:T\u001c8Q=&0K<\u001bu\u0016i\u001c5[7r>\u0018\u007f\u0013\u0007";
      f[62] = "!U!@E1 \u000b \u001c?'4[1]DJ\"\u0000-_\u0003s!]6\\?";
      f[63] = "qEO>`\u0019/\u0005A?\nH,G\"2q\u0017%\u0005Gj1K8;\u0019r{\\yCYulVA";
      f[64] = "\u0015 \\~{?C.\u0013\u007f\u0011-\u0014\";av<\u00154\u001fj\u0011yE~Y+u.A4\u0011\u001b,yHtS\u007f{}\u0002<ccq%\u0015 Y+s-x";
      f[65] = "9K-Cr\u0015.\u0010q\f\u0011\r9\u000e7\u0010\u0011\u00137\u000e.\u0004c\u001c0\u001dt}*\b!\u000ft\u0005j\u000f6\u0005L\u001a|\u0016n\r!\u0012*M0t";
      f[66] = "8]\u00166ORa\u0000\t&$Q6\n.'\\@ \u000b\u000e!ITZ\u0004N9HS0]\u0013&X8\"\u0006\u00147J\u0002j\u0004\u001cZ";
      f[67] = "+B8\n\u001dW \u0011r\u0014g@,\u0004i\n\u000brzB3R^%+\u00157UYH#@5Vg\u0018|H3]\u0003Ox\u0002{m";
      f[68] = "\u0005)J\u0004#t\u000b4Xg$~\u00067^g7z\u0000!]]\u007fx\bL";
      f[69] = "H0%F=`\u001f4o\u000e\rz\u001cih\u0011Jju6h\rv<\rvo\u001a|\u0004H0%F=`\u001f4o\u000e\r";
      f[70] = ";3|\u0007\u0010Y3/+MuRx7p7\u000e[dPq\u0010\f_n>\u007f\r\u001e<9=)\u0007LF|km\u0018u\u0007\u007f!nM\rGx6du";
      f[71] = "T~d+;K\u000fln9C\\\u0005{]0\u0018O\u0012fr$C\u000eU7.{'YQ}fK";
      f[72] = "^yr\u000b\u001a9\u001drm\\e-\u000evs\u00012sW (mT!\n}h\u0017\u0017*\u0015*";
      f[73] = "D\u0000};7q[\u0018t ^4Z\"h9?.Ry)~nr\r\u001d~z$:=";
      f[74] = "?`\u000fN&47|X\u0004C-aA\u001d[%Q:z\u0016\\;)ah\u001cNC+;yX\f'8\u007ff\u0019<;1gn\b\u0006s3o\u0003";
      f[75] = "g`G8/Zf6M9\u0013\t9fY%D^g1\u0001I,\u0000'h\f-*Yim";
      f[76] = "0yNKtSn9@J\u001e\u0006djJ\u0000\u001e\u0015`fN\u0014$]bn#";
      f[77] = "x\u0004?]\u0017z&D1\\}?%\u0006RQ\u0006t,D7\tF(1zi\u0011\f?p\u0002)\u0016\u001b5HA/\u001d\u0006|0\u0001(\n\fD";
      f[78] = "\u00182\u001a\u0014f#\u001ekT\u0011W\"J)\u0005\u0010;\u0010\u001ak[HW;J,\u000b\u0019% ]e\u0019w";
      f[79] = "-\u0005M[\u001b\u0004&V\u0007Ea\u0013*C\u001c[\r!|\u0005F\u0002Yvz\u0002L\u0006Q\u0012-\u0006\u0006Na\u001c*\u0001D\u0002\f\u0014\u007f\u0003G<";
      f[80] = "u0\u0019(A!tf\u0013)}y''\u0003>\u0011Ksf^i}`rd\u0007)\u0005d.c\u000eY";
      f[81] = "\u007fKdRmipC|R\u000fƈ\u0013\u001c}\u0006kfvD=ZvX";
      f[82] = "C\"{\r\u001c\u0015R<a\t'\nE6eX'OQ#c\r_\u000fV4i5";
      f[83] = "\u0019\u000bU[0\u0012N\u000f\u001f\u0013\u0000\fIN\u0001\bk\u001b$K\f\u0005jJ@_\u0002Z:vY_\u0001\u000b<\u0012MQ^[\u0000K\u0019\u0006_Qd\u001c\u001dL\u0017a";
      f[84] = "$aT+\u0011t;w\u0003l\u007fȞE<LxN\"{b\fvO";
      f[85] = "\u00107vN\u0005n\u000f!!\tk;q8+\u0013\u00079\u001bav\f\u0017R\u0013as\u001c\u00008J<l\fk";
      f[86] = "JGqmPt\tLn:/k\u0016YtlCYD\u0014,:/w\u0002Llb\u0016h\u001aEw\u000b";
      f[87] = "\u000e)A`~\u0010\u0007;\u001b`\u0002ȕj'MgcU\u0011&\u0013f?";
      f[88] = "XBN)\u000b`WJV)iҜ4\u0015W}\roQM\u0017!\u0010Q";
      f[89] = "`I>[o/s\r!\u001a_ ~\u0013?\b_3z\u0015)\u000be{x\u001dD";
      f[90] = "(' Z~\u0002~)o[\u0014\u0016(5\u001f\u0002)I\u007fy{U-\u00037I#Fd\u0019=1xTn\u000bE";
      f[91] = "sC\u0004\u0013V\u0005{_SY3\u0006'_/\u001aT\u0006\u0015Z\f\u001d^\u001aJ[W\u0018\r\u000b!\u0018\n\u001a]`0\u001d\u0017_\u0003\u0004#Y\b\u001e3";
      f[92] = "\\<\u0005\u0002\u001f\u0004\u001f7\u001aU`\u001b\u0000\"\u0000\u0003\f)Ro^\\`\u0018W9\u001eXY\u001b\n\"\u001dd";
      f[93] = "|*\u0015\u007f\u0005K}t\u0014#\u007f[c(\u0017b\u0012vt:0\u007f\u001b]\u0019#Dy\u0001\f  \u0019b\u00020";
      f[94] = "YoH\r\u001f@\u000ek\u0002E/I\u001d/\u0011ST$_/\tL\u0017\\\u001f(\u001eF/B^5\u0006\u000b\u0016A\u0003.\u00057";
      f[95] = "\u0002f7Dn\\\u0010(!\u0005\u0014\u0004\u0011ZgVn\u0010Fgf\u0000d\u0011";
      f[96] = "aJz~l ~\\-9\u0002\u0530\u0000Bs+cf{C-*?\u001c";
      f[97] = "\u0004\u001d\u0015F\u000b\u0004\u000eB\u0000LnX\u0006]\u000bQ\u0002jV\u001eS\u0007U=\rF\u0011T\u0017O\u0002A\u0002\u000enDS_\u0017\b\u001fYVC\u00146";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(392038542046222L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(392038542046222L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(392038542046222L, 0L);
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
         if (var8 != 'B' && var8 != 216 && var8 != 'E' && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_531B31" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
