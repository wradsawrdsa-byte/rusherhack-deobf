package org.rusherhack.client.impl;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Success;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_2487;
import net.minecraft.class_2509;
import net.minecraft.class_2512;
import net.minecraft.class_310;
import net.minecraft.class_5455;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_6903;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.animation.Animation;

public final class Rusherhack$54 {
   public final class_2371<class_1799> ResizeableWindowImpl4;
   private static final long a = 55849665991925L;
   private static final Map d = new HashMap(13);
   private static final long e;

   private File Module_E56D34() {
      int var3 = RusherhackImpl33.Ӆ();
      class_642 var10001 = class_310.method_1558();
      if (var3 != 0) {
         if (var10001 == null) {
            RusherhackImpl31.p("9+$%&':.+;/0");
         } else {
            class_310.method_1558();
         }
      }

      String var10002 = Animation.$("'");
      String var9 = RusherhackImpl31.p("\u001d");
      String var10 = String.replace(var10002, var9);
      File var10003 = new File();
      this((File)var10, Globals.mc.field_1724 + "__" + class_746.method_5667() + ".json");
      return var10003;
   }

   public class_2371<class_1799> C_043F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 4
      // 003: invokestatic org/rusherhack/client/impl/RusherhackImpl33.RusherhackImpl10 ()I
      // 006: aload 4
      // 008: checkcast org/rusherhack/client/impl/Rusherhack$54
      // 00b: getfield org/rusherhack/client/impl/Rusherhack$54.ResizeableWindowImpl4 Lnet/minecraft/class_2371;
      // 00e: invokestatic net/minecraft/class_2371.clear ()V
      // 011: istore 3
      // 012: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 015: iload 3
      // 016: ifne 039
      // 019: checkcast net/minecraft/class_310
      // 01c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 01f: ifnull 042
      // 022: goto 02c
      // 025: checkcast java/lang/Throwable
      // 028: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02b: athrow
      // 02c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02f: goto 039
      // 032: checkcast java/lang/Throwable
      // 035: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 038: athrow
      // 039: checkcast net/minecraft/class_310
      // 03c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 03f: ifnonnull 04b
      // 042: aconst_null
      // 043: areturn
      // 044: checkcast java/lang/Throwable
      // 047: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04a: athrow
      // 04b: aload 4
      // 04d: invokestatic org/rusherhack/client/impl/Rusherhack$54.Module_E56D34 ()Ljava/io/File;
      // 050: dup
      // 051: astore 0
      // 052: invokestatic java/io/File.exists ()Z
      // 055: ifne 061
      // 058: aconst_null
      // 059: areturn
      // 05a: checkcast java/lang/Throwable
      // 05d: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 060: athrow
      // 061: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 064: new java/io/FileReader
      // 067: dup
      // 068: aload 0
      // 069: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 06c: checkcast java/io/Reader
      // 06f: invokestatic com/google/gson/Gson.newJsonReader (Ljava/io/Reader;)Lcom/google/gson/stream/JsonReader;
      // 072: astore 0
      // 073: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 076: aload 0
      // 077: ldc com/google/gson/JsonObject
      // 079: astore 13
      // 07b: checkcast com/google/gson/stream/JsonReader
      // 07e: aload 13
      // 080: checkcast java/lang/reflect/Type
      // 083: invokestatic com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 086: checkcast com/google/gson/JsonObject
      // 089: astore 7
      // 08b: bipush 2
      // 08c: bipush 5
      // 08d: iand
      // 08e: bipush 1
      // 08f: dup
      // 090: pop2
      // 091: dup
      // 092: istore 6
      // 094: aload 4
      // 096: checkcast org/rusherhack/client/impl/Rusherhack$54
      // 099: getfield org/rusherhack/client/impl/Rusherhack$54.ResizeableWindowImpl4 Lnet/minecraft/class_2371;
      // 09c: invokestatic net/minecraft/class_2371.size ()I
      // 09f: if_icmpge 198
      // 0a2: aload 7
      // 0a4: iload 6
      // 0a6: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 0a9: checkcast java/lang/String
      // 0ac: invokestatic com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0af: dup
      // 0b0: astore 5
      // 0b2: iload 3
      // 0b3: ifne 0ee
      // 0b6: ifnonnull 0d1
      // 0b9: goto 0c3
      // 0bc: checkcast java/lang/Throwable
      // 0bf: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c2: athrow
      // 0c3: iload 3
      // 0c4: ifeq 190
      // 0c7: goto 0d1
      // 0ca: checkcast java/lang/Throwable
      // 0cd: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d0: athrow
      // 0d1: aload 5
      // 0d3: invokestatic com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 0d6: ldc "s\u0000i"
      // 0d8: checkcast java/lang/String
      // 0db: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0de: checkcast java/lang/String
      // 0e1: invokestatic com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0e4: goto 0ee
      // 0e7: checkcast java/lang/Throwable
      // 0ea: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ed: athrow
      // 0ee: invokestatic com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 0f1: dup
      // 0f2: astore 5
      // 0f4: iload 3
      // 0f5: ifne 11d
      // 0f8: ldc "$7&."
      // 0fa: checkcast java/lang/String
      // 0fd: invokestatic org/rusherhack/client/impl/RusherhackImpl31.p (Ljava/lang/String;)Ljava/lang/String;
      // 100: invokestatic java/lang/String.equals (Ljava/lang/Object;)Z
      // 103: ifeq 11b
      // 106: goto 110
      // 109: checkcast java/lang/Throwable
      // 10c: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10f: athrow
      // 110: aconst_null
      // 111: goto 123
      // 114: checkcast java/lang/Throwable
      // 117: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11a: athrow
      // 11b: aload 5
      // 11d: checkcast java/lang/String
      // 120: invokestatic net/minecraft/class_2512.method_32260 (Ljava/lang/String;)Lnet/minecraft/class_2487;
      // 123: astore 8
      // 125: aload 8
      // 127: ifnonnull 138
      // 12a: iload 3
      // 12b: ifeq 190
      // 12e: goto 138
      // 131: checkcast java/lang/Throwable
      // 134: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 137: athrow
      // 138: getstatic net/minecraft/class_1799.field_24671 Lcom/mojang/serialization/Codec;
      // 13b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13e: checkcast net/minecraft/class_310
      // 141: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 144: invokestatic net/minecraft/class_638.method_30349 ()Lnet/minecraft/class_5455;
      // 147: getstatic net/minecraft/class_2509.field_11560 Lnet/minecraft/class_2509;
      // 14a: checkcast com/mojang/serialization/DynamicOps
      // 14d: invokestatic net/minecraft/class_5455.method_57093 (Lcom/mojang/serialization/DynamicOps;)Lnet/minecraft/class_6903;
      // 150: aload 8
      // 152: astore 14
      // 154: checkcast com/mojang/serialization/DynamicOps
      // 157: aload 14
      // 159: invokestatic com/mojang/serialization/Codec.parse (Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;
      // 15c: dup
      // 15d: astore 5
      // 15f: instanceof com/mojang/serialization/DataResult$Success
      // 162: iload 3
      // 163: ifne 195
      // 166: ifeq 190
      // 169: goto 173
      // 16c: checkcast java/lang/Throwable
      // 16f: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 172: athrow
      // 173: aload 5
      // 175: checkcast com/mojang/serialization/DataResult$Success
      // 178: astore 5
      // 17a: aload 4
      // 17c: checkcast org/rusherhack/client/impl/Rusherhack$54
      // 17f: getfield org/rusherhack/client/impl/Rusherhack$54.ResizeableWindowImpl4 Lnet/minecraft/class_2371;
      // 182: iload 6
      // 184: aload 5
      // 186: invokestatic com/mojang/serialization/DataResult$Success.value ()Ljava/lang/Object;
      // 189: checkcast net/minecraft/class_1799
      // 18c: invokestatic net/minecraft/class_2371.set (ILjava/lang/Object;)Ljava/lang/Object;
      // 18f: pop
      // 190: iinc 6 1
      // 193: iload 6
      // 195: goto 094
      // 198: aload 4
      // 19a: checkcast org/rusherhack/client/impl/Rusherhack$54
      // 19d: getfield org/rusherhack/client/impl/Rusherhack$54.ResizeableWindowImpl4 Lnet/minecraft/class_2371;
      // 1a0: astore 6
      // 1a2: aload 0
      // 1a3: iload 3
      // 1a4: ifne 1b5
      // 1a7: ifnull 1b8
      // 1aa: goto 1b4
      // 1ad: checkcast java/lang/Throwable
      // 1b0: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b3: athrow
      // 1b4: aload 0
      // 1b5: invokestatic com/google/gson/stream/JsonReader.close ()V
      // 1b8: aload 6
      // 1ba: areturn
      // 1bb: astore 7
      // 1bd: aload 0
      // 1be: iload 3
      // 1bf: ifne 1d0
      // 1c2: ifnull 1e5
      // 1c5: goto 1cf
      // 1c8: checkcast java/lang/Throwable
      // 1cb: invokestatic org/rusherhack/client/impl/Rusherhack$54.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ce: athrow
      // 1cf: aload 0
      // 1d0: invokestatic com/google/gson/stream/JsonReader.close ()V
      // 1d3: aload 7
      // 1d5: iload 3
      // 1d6: ifeq 1e7
      // 1d9: astore 6
      // 1db: aload 7
      // 1dd: aload 6
      // 1df: checkcast java/lang/Throwable
      // 1e2: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1e5: aload 7
      // 1e7: athrow
      // 1e8: astore 0
      // 1e9: aload 4
      // 1eb: checkcast org/rusherhack/client/impl/Rusherhack$54
      // 1ee: getfield org/rusherhack/client/impl/Rusherhack$54.л Lorg/rusherhack/client/impl/Module_1A2A56;
      // 1f1: invokestatic org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 1f4: ldc_w "[\u0003t\u000ex\u0006=\u0016rBo\u0007|\u0006=\u0007s\u0006x\u0010~\nx\u0011iB~\u0003~\nx"
      // 1f7: checkcast java/lang/String
      // 1fa: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1fd: bipush 3
      // 1fe: bipush 1
      // 1ff: ishr
      // 200: dup
      // 201: dup
      // 202: pop2
      // 203: anewarray 4
      // 206: bipush 1
      // 207: dup
      // 208: pop2
      // 209: dup
      // 20a: bipush 3
      // 20b: bipush 3
      // 20c: ixor
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: aload 0
      // 211: aastore
      // 212: astore 15
      // 214: checkcast java/lang/String
      // 217: aload 15
      // 219: checkcast [Ljava/lang/Object;
      // 21c: invokestatic org/rusherhack/core/logging/ILog.warn (Ljava/lang/String;[Ljava/lang/Object;)V
      // 21f: aconst_null
      // 220: areturn
      // try (50 -> 177): 189 java/lang/Throwable
      // try (198 -> 200): 203 java/lang/Throwable
      // try (42 -> 187): 210 java/lang/Throwable
      // try (189 -> 210): 210 java/lang/Throwable
   }

   public Rusherhack$54(Module_1A2A56 var1) {
      Module_1A2A56 var2 = var1;
      Rusherhack$54 var3 = this;
      int var10001 = (int)e;
      var3.л = var2;
      super();
      boolean var10003 = true;
      var3.ResizeableWindowImpl4 = class_2371.method_10213(var10001, class_1799.field_8037);
   }

   public class_2371<class_1799> Render$4() {
      return this.ResizeableWindowImpl4;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void C_01A0() {
      int var3 = RusherhackImpl33.RusherhackImpl10();
      Rusherhack$54 var6 = this;
      class_310 var10000 = Globals.mc;
      if (var3 == 0) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         var10000 = Globals.mc;
      }

      if (var10000.field_1687 != null) {
         JsonObject var7 = new JsonObject();
         int var27 = 5 >> 3;
         boolean var10002 = true;
         int var5 = var27;

         while (true) {
            if (!(var6.ResizeableWindowImpl4 < class_2371.size())) {
               break;
            }

            if (var3 != 0) {
               break;
            }

            class_1799 var23 = (class_1799)class_2371.get(var5);
            if (!class_1799.method_7960() || var3 != 0) {
               JsonObject var4 = new JsonObject();
               Animation.$("\u000bi\u0007p");
               class_1792 var10006 = class_1799.method_7909();
               String var15 = class_1792.toString();
               JsonObject.addProperty((String)var10006, var15);
               class_638.method_30349();
               class_6903 var10009 = class_5455.method_57093(class_2509.field_11560);
               class_1799 var16 = var23;
               DataResult var8;
               boolean var29 = (var8 = Codec.encodeStart(var10009, var16)) instanceof Success;
               if (var3 != 0) {
                  continue;
               }

               if (var29) {
                  Object var10;
                  boolean var10010 = (var10 = Success.value()) instanceof class_2487;
                  if (var3 != 0) {
                     continue;
                  }

                  if (var10010) {
                     class_2487 var9 = (class_2487)var10;
                     String var10013 = RusherhackImpl31.p(",(6");
                     String var17 = class_2512.method_32271(var9);
                     JsonObject.addProperty(var10013, var17);
                     String var10012 = String.valueOf((int)var4);
                     JsonObject var18 = var4;
                     JsonObject.add(var10012, (JsonElement)var18);
                  }
               }
            }

            var5++;
         }

         File var25 = Module_E56D34();
         File.createNewFile();
         JsonWriter var24 = Gson.newJsonWriter(new FileWriter(var25));

         try {
            JsonWriter var19 = var24;
            Gson.toJson((JsonElement)var7, var19);
         } catch (Throwable var22) {
            label106: {
               var28 = var24;
               if (var3 == 0) {
                  if (var24 == null) {
                     throw var22;
                  }

                  try {
                     var28 = var24;
                  } catch (Throwable var21) {
                     var28 = var21;
                     break label106;
                  }
               }

               try {
                  JsonWriter.close();
               } catch (Throwable var20) {
                  var28 = var20;
                  break label106;
               }

               if (var3 == 0) {
                  throw var22;
               }
            }

            Object var26 = var28;
            Throwable.addSuppressed((Throwable)var26);
            throw var22;
         }

         if (var3 != 0 || var24 != null) {
            JsonWriter.close();
         }
      }
   }

   static {
      long var5 = a ^ 94446841721873L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5962069151572329122L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      e = var7;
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
