package org.rusherhack.client.api.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.serialize.ISerializable;

public class JsonConfiguration extends Configuration {
   public static final Gson GSON = GsonBuilder.create();
   private static int Ȃ;
   private static final Map j = new HashMap(13);

   public static JsonConfiguration createConfiguration(String var0, String var1) {
      String var2 = var1;
      var1 = var0;
      new JsonConfiguration();
      String var10002 = var1 + "/" + var2;
      Path var10005 = Configuration.CONFIG_DIRECTORY;
      this(Path.toFile(), var2 + ".json");
      Object var10003;
      new File((String)var10003, var10005);
      return var10002;
   }

   public JsonConfiguration(String var1, File var2) {
      File var3 = var2;
      JsonConfiguration var4 = this;
      this(var1, var3);
   }

   public JsonConfiguration(File var1) {
      File var2 = var1;
      JsonConfiguration var3 = this;
      this(var2);
   }

   public static JsonConfiguration createConfiguration(String var0) {
      JsonConfiguration var10001 = new JsonConfiguration();
      File var10003 = new File();
      this(Path.toFile(), var0 + ".json");
      this(var10003, var10003);
      return var10001;
   }

   @Override
   public void read(ISerializable<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.È ()[Ljava/lang/String;
      // 03: astore 4
      // 05: aload 0
      // 06: aload 1
      // 07: astore 0
      // 08: astore 1
      // 09: aload 0
      // 0a: aload 4
      // 0c: ifnonnull 2a
      // 0f: instanceof org/rusherhack/core/serialize/JsonSerializable
      // 12: ifeq e6
      // 15: goto 1f
      // 18: checkcast java/lang/Throwable
      // 1b: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e: athrow
      // 1f: aload 0
      // 20: goto 2a
      // 23: checkcast java/lang/Throwable
      // 26: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 29: athrow
      // 2a: checkcast org/rusherhack/core/serialize/JsonSerializable
      // 2d: astore 5
      // 2f: aload 1
      // 30: invokestatic org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 33: dup
      // 34: astore 7
      // 36: invokestatic java/io/File.exists ()Z
      // 39: ifne 4e
      // 3c: aload 1
      // 3d: aload 0
      // 3e: checkcast org/rusherhack/core/serialize/ISerializable
      // 41: invokestatic org/rusherhack/client/api/config/JsonConfiguration.write (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 44: goto 4e
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 51: new java/io/FileReader
      // 54: dup
      // 55: aload 7
      // 57: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 5a: checkcast java/io/Reader
      // 5d: invokestatic com/google/gson/Gson.newJsonReader (Ljava/io/Reader;)Lcom/google/gson/stream/JsonReader;
      // 60: astore 0
      // 61: aload 5
      // 63: aload 0
      // 64: checkcast com/google/gson/stream/JsonReader
      // 67: invokestatic com/google/gson/JsonParser.parseReader (Lcom/google/gson/stream/JsonReader;)Lcom/google/gson/JsonElement;
      // 6a: invokestatic org/rusherhack/core/serialize/ISerializable.deserialize (Ljava/lang/Object;)Z
      // 6d: pop
      // 6e: aload 0
      // 6f: aload 4
      // 71: ifnonnull 78
      // 74: ifnull e6
      // 77: aload 0
      // 78: invokestatic com/google/gson/stream/JsonReader.close ()V
      // 7b: return
      // 7c: astore 6
      // 7e: aload 0
      // 7f: aload 4
      // 81: ifnonnull 92
      // 84: ifnull a6
      // 87: goto 91
      // 8a: checkcast java/lang/Throwable
      // 8d: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 90: athrow
      // 91: aload 0
      // 92: invokestatic com/google/gson/stream/JsonReader.close ()V
      // 95: aload 6
      // 97: goto a8
      // 9a: astore 5
      // 9c: aload 6
      // 9e: aload 5
      // a0: checkcast java/lang/Throwable
      // a3: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // a6: aload 6
      // a8: athrow
      // a9: astore 0
      // aa: aload 1
      // ab: checkcast org/rusherhack/client/api/config/Configuration
      // ae: getfield org/rusherhack/client/api/config/Configuration.logger Lorg/rusherhack/core/logging/ILogger;
      // b1: ldc "4W\u001bZ\u0017RRB\u001d\u0016\u0000S\u0013RRU\u001dX\u0014_\u0015\u0016\u0014_\u001eSH\u0016\t\u0006\u000f"
      // b3: checkcast java/lang/String
      // b6: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // b9: bipush 2
      // ba: bipush 1
      // bb: dup
      // bc: pop2
      // bd: anewarray 138
      // c0: bipush 1
      // c1: dup
      // c2: pop2
      // c3: dup
      // c4: bipush 2
      // c5: bipush 5
      // c6: iand
      // c7: bipush 1
      // c8: dup
      // c9: pop2
      // ca: aload 7
      // cc: invokestatic java/io/File.getName ()Ljava/lang/String;
      // cf: aastore
      // d0: dup
      // d1: bipush 2
      // d2: bipush 3
      // d3: ixor
      // d4: dup
      // d5: dup
      // d6: pop2
      // d7: aload 0
      // d8: aastore
      // d9: astore 12
      // db: checkcast java/lang/String
      // de: aload 12
      // e0: checkcast [Ljava/lang/Object;
      // e3: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // e6: return
      // try (44 -> 50): 57 java/lang/Throwable
      // try (66 -> 68): 70 java/lang/Throwable
      // try (36 -> 57): 77 java/lang/Exception
      // try (57 -> 70): 77 java/lang/Exception
      // try (70 -> 77): 77 java/lang/Exception
   }

   static {
      C_0254(0);
      new GsonBuilder();
      GsonBuilder.setPrettyPrinting();
      GsonBuilder.serializeNulls();
   }

   @Override
   public void write(ISerializable<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.È ()[Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 1
      // 009: aload 4
      // 00b: ifnonnull 029
      // 00e: instanceof org/rusherhack/core/serialize/JsonSerializable
      // 011: ifeq 1f9
      // 014: goto 01e
      // 017: checkcast java/lang/Throwable
      // 01a: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01d: athrow
      // 01e: aload 1
      // 01f: goto 029
      // 022: checkcast java/lang/Throwable
      // 025: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 028: athrow
      // 029: checkcast org/rusherhack/core/serialize/JsonSerializable
      // 02c: astore 1
      // 02d: aload 5
      // 02f: invokestatic org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 032: dup
      // 033: astore 7
      // 035: aload 4
      // 037: ifnonnull 062
      // 03a: invokestatic java/io/File.exists ()Z
      // 03d: ifne 05d
      // 040: goto 04a
      // 043: checkcast java/lang/Throwable
      // 046: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 049: athrow
      // 04a: aload 7
      // 04c: invokestatic java/io/File.getParentFile ()Ljava/io/File;
      // 04f: invokestatic java/io/File.mkdirs ()Z
      // 052: pop
      // 053: goto 05d
      // 056: checkcast java/lang/Throwable
      // 059: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05c: athrow
      // 05d: aload 5
      // 05f: invokestatic org/rusherhack/client/api/config/Configuration.createTempFile ()Ljava/io/File;
      // 062: dup
      // 063: astore 6
      // 065: ifnonnull 08b
      // 068: aload 5
      // 06a: checkcast org/rusherhack/client/api/config/Configuration
      // 06d: getfield org/rusherhack/client/api/config/Configuration.logger Lorg/rusherhack/core/logging/ILogger;
      // 070: aload 7
      // 072: invokestatic java/io/File.getName ()Ljava/lang/String;
      // 075: ldc "Could not create temp file for "
      // 077: swap
      // 078: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 07d: checkcast java/lang/String
      // 080: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V
      // 083: return
      // 084: checkcast java/lang/Throwable
      // 087: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08a: athrow
      // 08b: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 08e: new java/io/FileWriter
      // 091: dup
      // 092: aload 6
      // 094: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 097: checkcast java/io/Writer
      // 09a: invokestatic com/google/gson/Gson.newJsonWriter (Ljava/io/Writer;)Lcom/google/gson/stream/JsonWriter;
      // 09d: astore 0
      // 09e: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 0a1: aload 1
      // 0a2: invokestatic org/rusherhack/core/serialize/ISerializable.serialize ()Ljava/lang/Object;
      // 0a5: checkcast com/google/gson/JsonElement
      // 0a8: aload 0
      // 0a9: astore 13
      // 0ab: checkcast com/google/gson/JsonElement
      // 0ae: aload 13
      // 0b0: checkcast com/google/gson/stream/JsonWriter
      // 0b3: invokestatic com/google/gson/Gson.toJson (Lcom/google/gson/JsonElement;Lcom/google/gson/stream/JsonWriter;)V
      // 0b6: aload 4
      // 0b8: ifnonnull 178
      // 0bb: aload 0
      // 0bc: ifnull 139
      // 0bf: aload 0
      // 0c0: invokestatic com/google/gson/stream/JsonWriter.close ()V
      // 0c3: goto 139
      // 0c6: checkcast java/lang/Throwable
      // 0c9: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cc: athrow
      // 0cd: astore 8
      // 0cf: aload 0
      // 0d0: aload 4
      // 0d2: ifnonnull 0e3
      // 0d5: ifnull 0f7
      // 0d8: goto 0e2
      // 0db: checkcast java/lang/Throwable
      // 0de: invokestatic org/rusherhack/client/api/config/JsonConfiguration.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: invokestatic com/google/gson/stream/JsonWriter.close ()V
      // 0e6: aload 8
      // 0e8: aload 4
      // 0ea: ifnull 0f9
      // 0ed: astore 1
      // 0ee: aload 8
      // 0f0: aload 1
      // 0f1: checkcast java/lang/Throwable
      // 0f4: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0f7: aload 8
      // 0f9: athrow
      // 0fa: astore 0
      // 0fb: aload 5
      // 0fd: checkcast org/rusherhack/client/api/config/Configuration
      // 100: getfield org/rusherhack/client/api/config/Configuration.logger Lorg/rusherhack/core/logging/ILogger;
      // 103: ldc "4W\u001bZ\u0017RRB\u001d\u0016\u0005D\u001bB\u0017\u0016\u0006S\u001fFRU\u001dX\u0014_\u0015\u0016\u0014_\u001eSH\u0016\t\u0006\u000f"
      // 105: checkcast java/lang/String
      // 108: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 10b: bipush 2
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: anewarray 138
      // 112: bipush 1
      // 113: dup
      // 114: pop2
      // 115: dup
      // 116: bipush 3
      // 117: bipush 3
      // 118: ixor
      // 119: bipush 1
      // 11a: dup
      // 11b: pop2
      // 11c: aload 7
      // 11e: invokestatic java/io/File.getName ()Ljava/lang/String;
      // 121: aastore
      // 122: dup
      // 123: bipush 5
      // 124: bipush 2
      // 125: ishr
      // 126: dup
      // 127: dup
      // 128: pop2
      // 129: aload 0
      // 12a: aastore
      // 12b: astore 14
      // 12d: checkcast java/lang/String
      // 130: aload 14
      // 132: checkcast [Ljava/lang/Object;
      // 135: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 138: return
      // 139: aload 6
      // 13b: invokestatic java/io/File.toPath ()Ljava/nio/file/Path;
      // 13e: aload 7
      // 140: invokestatic java/io/File.toPath ()Ljava/nio/file/Path;
      // 143: bipush 2
      // 144: bipush 1
      // 145: dup
      // 146: pop2
      // 147: anewarray 222
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: dup
      // 14e: bipush 3
      // 14f: bipush 3
      // 150: ixor
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE Ljava/nio/file/StandardCopyOption;
      // 157: aastore
      // 158: dup
      // 159: bipush 2
      // 15a: bipush 3
      // 15b: ixor
      // 15c: dup
      // 15d: dup
      // 15e: pop2
      // 15f: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 162: aastore
      // 163: astore 15
      // 165: astore 16
      // 167: checkcast java/nio/file/Path
      // 16a: aload 16
      // 16c: checkcast java/nio/file/Path
      // 16f: aload 15
      // 171: checkcast [Ljava/nio/file/CopyOption;
      // 174: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 177: pop
      // 178: goto 1f3
      // 17b: astore 0
      // 17c: aload 6
      // 17e: invokestatic java/io/File.toPath ()Ljava/nio/file/Path;
      // 181: aload 7
      // 183: invokestatic java/io/File.toPath ()Ljava/nio/file/Path;
      // 186: bipush 3
      // 187: bipush 1
      // 188: ishr
      // 189: dup
      // 18a: dup
      // 18b: pop2
      // 18c: anewarray 222
      // 18f: bipush 1
      // 190: dup
      // 191: pop2
      // 192: dup
      // 193: bipush 3
      // 194: bipush 2
      // 195: ishr
      // 196: bipush 1
      // 197: dup
      // 198: pop2
      // 199: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 19c: aastore
      // 19d: astore 17
      // 19f: astore 18
      // 1a1: checkcast java/nio/file/Path
      // 1a4: aload 18
      // 1a6: checkcast java/nio/file/Path
      // 1a9: aload 17
      // 1ab: checkcast [Ljava/nio/file/CopyOption;
      // 1ae: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 1b1: pop
      // 1b2: goto 1f3
      // 1b5: astore 0
      // 1b6: aload 5
      // 1b8: checkcast org/rusherhack/client/api/config/Configuration
      // 1bb: getfield org/rusherhack/client/api/config/Configuration.logger Lorg/rusherhack/core/logging/ILogger;
      // 1be: ldc "YGvJzB?Rp\u0006hTvRz\u0006|Iq@vA?@vJz\u001c?]/["
      // 1c0: checkcast java/lang/String
      // 1c3: invokestatic org/rusherhack/client/impl/RusherhackImpl38.U (Ljava/lang/String;)Ljava/lang/String;
      // 1c6: bipush 2
      // 1c7: bipush 1
      // 1c8: dup
      // 1c9: pop2
      // 1ca: anewarray 138
      // 1cd: bipush 1
      // 1ce: dup
      // 1cf: pop2
      // 1d0: dup
      // 1d1: bipush 3
      // 1d2: bipush 2
      // 1d3: ishr
      // 1d4: bipush 1
      // 1d5: dup
      // 1d6: pop2
      // 1d7: aload 7
      // 1d9: invokestatic java/io/File.getName ()Ljava/lang/String;
      // 1dc: aastore
      // 1dd: dup
      // 1de: bipush 2
      // 1df: bipush 3
      // 1e0: ixor
      // 1e1: dup
      // 1e2: dup
      // 1e3: pop2
      // 1e4: aload 0
      // 1e5: aastore
      // 1e6: astore 19
      // 1e8: checkcast java/lang/String
      // 1eb: aload 19
      // 1ed: checkcast [Ljava/lang/Object;
      // 1f0: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 1f3: aload 6
      // 1f5: invokestatic java/io/File.delete ()Z
      // 1f8: pop
      // 1f9: return
      // try (67 -> 77): 87 java/lang/Throwable
      // try (96 -> 98): 101 java/lang/Throwable
      // try (59 -> 87): 108 java/lang/Exception
      // try (87 -> 108): 108 java/lang/Exception
      // try (148 -> 187): 188 java/nio/file/AtomicMoveNotSupportedException
      // try (148 -> 221): 222 java/lang/Exception
   }

   public static void C_0254(int var0) {
      Ȃ = var0;
   }

   public static int C_0473() {
      return Ȃ;
   }

   public static int C_027A() {
      int var0 = C_0473();
      return var0 == 0 ? 123 : 0;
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
