package org.rusherhack.client.api.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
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
import net.minecraft.class_151;
import org.rusherhack.client.impl.yd;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.local.LocalAccess;

public class JsonConfiguration extends Configuration {
   public static final Gson GSON;
   private static int Ȃ;
   private static final long b = yd.a(-4839729199184191865L, -5324633357554604913L, MethodHandles.lookup().lookupClass()).a(8265873449489L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final Object[] v = new Object[65];
   private static final String[] w = new String[65];

   public static JsonConfiguration createConfiguration(String var0, String var1) {
      long var2 = b ^ 17157350294400L;
      String var4 = var1;
      var1 = var0;
      return new JsonConfiguration(
         var1 + "/" + var4,
         new File(
            g<"À">(g<"À">(g<"Ú">(7407417927695376730L, var2), var1, 7407677244921551745L, var2), 7407263997872364606L, var2),
            var4 + b<"a">(28729, 6445535080939533214L ^ var2)
         )
      );
   }

   public JsonConfiguration(String var1, File var2) {
      File var3 = var2;
      JsonConfiguration var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3);
   }

   public JsonConfiguration(File var1) {
      File var2 = var1;
      JsonConfiguration var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(var2);
   }

   public static JsonConfiguration createConfiguration(String var0) {
      long var1 = b ^ 140293788395849L;
      return new JsonConfiguration(
         var0, new File(g<"À">(g<"Ú">(-8357239063794005101L, var1), -8357955925871020297L, var1), var0 + b<"a">(26889, 7845907696152789089L ^ var1))
      );
   }

   public void read(ISerializable<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/config/JsonConfiguration.b J
      // 003: ldc2_w 400743797907
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8204358272728684610
      // 00b: lload 2
      // 00c: invokedynamic p (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 03e
      // 01d: instanceof org/rusherhack/core/serialize/JsonSerializable
      // 020: ifeq 143
      // 023: goto 030
      // 026: ldc2_w 8202941151156365113
      // 029: lload 2
      // 02a: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 0
      // 031: goto 03e
      // 034: ldc2_w 8202941151156365113
      // 037: lload 2
      // 038: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: checkcast org/rusherhack/core/serialize/JsonSerializable
      // 041: astore 5
      // 043: aload 1
      // 044: ldc2_w 8204071513925656793
      // 047: lload 2
      // 048: invokedynamic À (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: dup
      // 04e: astore 7
      // 050: ldc2_w 8205317346406979968
      // 053: lload 2
      // 054: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ifne 074
      // 05c: aload 1
      // 05d: aload 0
      // 05e: ldc2_w 8203966150457089429
      // 061: lload 2
      // 062: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: goto 074
      // 06a: ldc2_w 8202941151156365113
      // 06d: lload 2
      // 06e: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: ldc2_w 8204369992417314296
      // 077: lload 2
      // 078: invokedynamic Ú (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: new java/io/FileReader
      // 080: dup
      // 081: aload 7
      // 083: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 086: ldc2_w 8203717382694698600
      // 089: lload 2
      // 08a: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/stream/JsonReader; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 0
      // 090: aload 5
      // 092: aload 0
      // 093: ldc2_w 8202788449183582086
      // 096: lload 2
      // 097: invokedynamic p (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w 8205557552788174800
      // 09f: lload 2
      // 0a0: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: pop
      // 0a6: aload 0
      // 0a7: aload 4
      // 0a9: ifnonnull 0b0
      // 0ac: ifnull 143
      // 0af: aload 0
      // 0b0: ldc2_w 8203000909418900493
      // 0b3: lload 2
      // 0b4: invokedynamic À (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: return
      // 0ba: astore 6
      // 0bc: aload 0
      // 0bd: aload 4
      // 0bf: ifnonnull 0d3
      // 0c2: ifnull 0f0
      // 0c5: goto 0d2
      // 0c8: ldc2_w 8202941151156365113
      // 0cb: lload 2
      // 0cc: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: ldc2_w 8203000909418900493
      // 0d6: lload 2
      // 0d7: invokedynamic À (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: aload 6
      // 0de: goto 0f2
      // 0e1: astore 5
      // 0e3: aload 6
      // 0e5: aload 5
      // 0e7: ldc2_w 8196936094374819391
      // 0ea: lload 2
      // 0eb: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 6
      // 0f2: athrow
      // 0f3: astore 0
      // 0f4: aload 1
      // 0f5: ldc2_w 8204653736503165767
      // 0f8: lload 2
      // 0f9: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: sipush 30888
      // 101: ldc2_w 6889778654223871007
      // 104: lload 2
      // 105: lxor
      // 106: invokedynamic a (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w 8203420379141035111
      // 10e: lload 2
      // 10f: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: bipush 2
      // 115: bipush 1
      // 116: dup
      // 117: pop2
      // 118: anewarray 164
      // 11b: bipush 1
      // 11c: dup
      // 11d: pop2
      // 11e: dup
      // 11f: bipush 2
      // 120: bipush 5
      // 121: iand
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: aload 7
      // 127: ldc2_w 8203736043156528107
      // 12a: lload 2
      // 12b: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aastore
      // 131: dup
      // 132: bipush 2
      // 133: bipush 3
      // 134: ixor
      // 135: dup
      // 136: dup
      // 137: pop2
      // 138: aload 0
      // 139: aastore
      // 13a: ldc2_w 8204786948598845054
      // 13d: lload 2
      // 13e: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: return
      // try (36 -> 45): 46 java/lang/Throwable
      // try (15 -> 23): 24 java/lang/Throwable
      // try (12 -> 17): 18 java/lang/Throwable
      // try (61 -> 70): 79 java/lang/Throwable
      // try (89 -> 93): 95 java/lang/Throwable
      // try (50 -> 79): 103 java/lang/Exception
      // try (80 -> 84): 85 java/lang/Throwable
      // try (79 -> 95): 103 java/lang/Exception
      // try (95 -> 103): 103 java/lang/Exception
   }

   static {
      _clinit_done: {
      long var9 = b ^ 105116822428039L;
      b();
      g<"p">(0, 4381109624465631373L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[6];
      int var5 = 0;
      String var4 = "\u0089e~l\u0005k¡ÂOW=d\u0019\u0010%öw\u00834\rs\u009aÔäÝ°³pà×\u0017\u008fÅ\rvQe3Ïz\u009a4\u0092Þt\u0095,®°ÐÁ]®¡\u0013xV`é\u0095Ð\u0016\u000bñ@\u0090¶¡Ç&ÇòÕ8£Æ+½<ì\u0014ø<Ü\u009d\u0089\u0088\u0007cpK\u0007Ý\u0018B\u00ad[&}&Lr`z\u0002åã×\u0087Añ²ç\u000fãá¾Âß±Ø\b¢:\u000e{\u0088k\u008a\u0010¸\u008bÂ57¯Âg\u0085ÅßÝki¾T8¿õ>p\u0002î\u001e.ÑÜ\u00adt=9äóT±í,íÙ;:mFmi.¹\u0098^\"° Éò\u009c$7³\u001eo`@@\\ã¶\u0084Æ=9\u000bÚ\u0090";
      int var6 = "\u0089e~l\u0005k¡ÂOW=d\u0019\u0010%öw\u00834\rs\u009aÔäÝ°³pà×\u0017\u008fÅ\rvQe3Ïz\u009a4\u0092Þt\u0095,®°ÐÁ]®¡\u0013xV`é\u0095Ð\u0016\u000bñ@\u0090¶¡Ç&ÇòÕ8£Æ+½<ì\u0014ø<Ü\u009d\u0089\u0088\u0007cpK\u0007Ý\u0018B\u00ad[&}&Lr`z\u0002åã×\u0087Añ²ç\u000fãá¾Âß±Ø\b¢:\u000e{\u0088k\u008a\u0010¸\u008bÂ57¯Âg\u0085ÅßÝki¾T8¿õ>p\u0002î\u001e.ÑÜ\u00adt=9äóT±í,íÙ;:mFmi.¹\u0098^\"° Éò\u009c$7³\u001eo`@@\\ã¶\u0084Æ=9\u000bÚ\u0090".length();
      int var3 = 64;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         int var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     h = var7;
                     i = new String[6];
                     GSON = g<"À">(g<"À">(g<"À">(new GsonBuilder(), 4380144630871400586L, var9), 4380301817132052139L, var9), 4380547191412107482L, var9);
                     break _clinit_done;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "xÎ\u0092´p^\u0093]Ì\u0087\rHL\t\u009dQ@\u0080¼\u0096\u001dg\u007faÔz`Õ4óÕò\u0084U^ÊM¡RKØ\u001a\u0001v\u0007\u0098t±S\u0002#H3Q\u0081X,à\u009eà\u009f\u0083\u0091µùBÿ\u0015B\u0001\u0097R\u008eZ&òqvSÂ^";
                  var6 = "xÎ\u0092´p^\u0093]Ì\u0087\rHL\t\u009dQ@\u0080¼\u0096\u001dg\u007faÔz`Õ4óÕò\u0084U^ÊM¡RKØ\u001a\u0001v\u0007\u0098t±S\u0002#H3Q\u0081X,à\u009eà\u009f\u0083\u0091µùBÿ\u0015B\u0001\u0097R\u008eZ&òqvSÂ^".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
      }
   }

   public void write(ISerializable<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/config/JsonConfiguration.b J
      // 003: ldc2_w 19836438175768
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8840374518860010295
      // 00b: lload 2
      // 00c: invokedynamic p (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: aload 4
      // 019: ifnonnull 03d
      // 01c: instanceof org/rusherhack/core/serialize/JsonSerializable
      // 01f: ifeq 2b1
      // 022: goto 02f
      // 025: ldc2_w -8836728962497178702
      // 028: lload 2
      // 029: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 1
      // 030: goto 03d
      // 033: ldc2_w -8836728962497178702
      // 036: lload 2
      // 037: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: checkcast org/rusherhack/core/serialize/JsonSerializable
      // 040: astore 1
      // 041: aload 5
      // 043: ldc2_w -8840102328517766062
      // 046: lload 2
      // 047: invokedynamic À (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: dup
      // 04d: astore 7
      // 04f: aload 4
      // 051: ifnonnull 09a
      // 054: ldc2_w -8839379760240349941
      // 057: lload 2
      // 058: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifne 08f
      // 060: goto 06d
      // 063: ldc2_w -8836728962497178702
      // 066: lload 2
      // 067: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 7
      // 06f: ldc2_w -8840063933920374684
      // 072: lload 2
      // 073: invokedynamic À (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -8839983340549115253
      // 07b: lload 2
      // 07c: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: pop
      // 082: goto 08f
      // 085: ldc2_w -8836728962497178702
      // 088: lload 2
      // 089: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 5
      // 091: ldc2_w -8838601819158760393
      // 094: lload 2
      // 095: invokedynamic À (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: dup
      // 09b: astore 6
      // 09d: ifnonnull 0dd
      // 0a0: aload 5
      // 0a2: ldc2_w -8838354617169168436
      // 0a5: lload 2
      // 0a6: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 7
      // 0ad: ldc2_w -8839840251225493664
      // 0b0: lload 2
      // 0b1: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: sipush 1915
      // 0b9: ldc2_w 1027015083146716997
      // 0bc: lload 2
      // 0bd: lxor
      // 0be: invokedynamic a (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: swap
      // 0c4: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0c9: ldc2_w -8838464278251243176
      // 0cc: lload 2
      // 0cd: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: return
      // 0d3: ldc2_w -8836728962497178702
      // 0d6: lload 2
      // 0d7: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: ldc2_w -8840331469596364429
      // 0e0: lload 2
      // 0e1: invokedynamic Ú (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: new java/io/FileWriter
      // 0e9: dup
      // 0ea: aload 6
      // 0ec: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 0ef: ldc2_w -8838915773506760903
      // 0f2: lload 2
      // 0f3: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/stream/JsonWriter; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: astore 0
      // 0f9: ldc2_w -8840331469596364429
      // 0fc: lload 2
      // 0fd: invokedynamic Ú (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 1
      // 103: ldc2_w -8840554775412079910
      // 106: lload 2
      // 107: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: checkcast com/google/gson/JsonElement
      // 10f: aload 0
      // 110: ldc2_w -8839679896632537364
      // 113: lload 2
      // 114: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 4
      // 11b: ifnonnull 210
      // 11e: aload 0
      // 11f: ifnull 1c4
      // 122: aload 0
      // 123: ldc2_w -8838531612536314741
      // 126: lload 2
      // 127: invokedynamic À (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: goto 1c4
      // 12f: ldc2_w -8836728962497178702
      // 132: lload 2
      // 133: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: astore 8
      // 13b: aload 0
      // 13c: aload 4
      // 13e: ifnonnull 152
      // 141: ifnull 16f
      // 144: goto 151
      // 147: ldc2_w -8836728962497178702
      // 14a: lload 2
      // 14b: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 0
      // 152: ldc2_w -8838531612536314741
      // 155: lload 2
      // 156: invokedynamic À (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 8
      // 15d: aload 4
      // 15f: ifnull 171
      // 162: astore 1
      // 163: aload 8
      // 165: aload 1
      // 166: ldc2_w -8842167347794869580
      // 169: lload 2
      // 16a: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: aload 8
      // 171: athrow
      // 172: astore 0
      // 173: aload 5
      // 175: ldc2_w -8838354617169168436
      // 178: lload 2
      // 179: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: sipush 25947
      // 181: ldc2_w 3523334250048701798
      // 184: lload 2
      // 185: lxor
      // 186: invokedynamic a (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w -8839592963155812116
      // 18e: lload 2
      // 18f: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: bipush 2
      // 195: bipush 1
      // 196: dup
      // 197: pop2
      // 198: anewarray 164
      // 19b: bipush 1
      // 19c: dup
      // 19d: pop2
      // 19e: dup
      // 19f: bipush 3
      // 1a0: bipush 3
      // 1a1: ixor
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: aload 7
      // 1a7: ldc2_w -8839840251225493664
      // 1aa: lload 2
      // 1ab: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aastore
      // 1b1: dup
      // 1b2: bipush 5
      // 1b3: bipush 2
      // 1b4: ishr
      // 1b5: dup
      // 1b6: dup
      // 1b7: pop2
      // 1b8: aload 0
      // 1b9: aastore
      // 1ba: ldc2_w -8838789165377766667
      // 1bd: lload 2
      // 1be: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: return
      // 1c4: aload 6
      // 1c6: ldc2_w -8838425033256421854
      // 1c9: lload 2
      // 1ca: invokedynamic À (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 7
      // 1d1: ldc2_w -8838425033256421854
      // 1d4: lload 2
      // 1d5: invokedynamic À (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: bipush 2
      // 1db: bipush 1
      // 1dc: dup
      // 1dd: pop2
      // 1de: anewarray 391
      // 1e1: bipush 1
      // 1e2: dup
      // 1e3: pop2
      // 1e4: dup
      // 1e5: bipush 3
      // 1e6: bipush 3
      // 1e7: ixor
      // 1e8: bipush 1
      // 1e9: dup
      // 1ea: pop2
      // 1eb: ldc2_w -8840474538281931191
      // 1ee: lload 2
      // 1ef: invokedynamic Ú (JJ)Ljava/nio/file/StandardCopyOption; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: aastore
      // 1f5: dup
      // 1f6: bipush 2
      // 1f7: bipush 3
      // 1f8: ixor
      // 1f9: dup
      // 1fa: dup
      // 1fb: pop2
      // 1fc: ldc2_w -8839121453030455493
      // 1ff: lload 2
      // 200: invokedynamic Ú (JJ)Ljava/nio/file/StandardCopyOption; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: aastore
      // 206: ldc2_w -8839779420002080941
      // 209: lload 2
      // 20a: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: pop
      // 210: goto 2a5
      // 213: astore 0
      // 214: aload 6
      // 216: ldc2_w -8838425033256421854
      // 219: lload 2
      // 21a: invokedynamic À (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: aload 7
      // 221: ldc2_w -8838425033256421854
      // 224: lload 2
      // 225: invokedynamic À (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: bipush 3
      // 22b: bipush 1
      // 22c: ishr
      // 22d: dup
      // 22e: dup
      // 22f: pop2
      // 230: anewarray 391
      // 233: bipush 1
      // 234: dup
      // 235: pop2
      // 236: dup
      // 237: bipush 3
      // 238: bipush 2
      // 239: ishr
      // 23a: bipush 1
      // 23b: dup
      // 23c: pop2
      // 23d: ldc2_w -8839121453030455493
      // 240: lload 2
      // 241: invokedynamic Ú (JJ)Ljava/nio/file/StandardCopyOption; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: aastore
      // 247: ldc2_w -8839779420002080941
      // 24a: lload 2
      // 24b: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: pop
      // 251: goto 2a5
      // 254: astore 0
      // 255: aload 5
      // 257: ldc2_w -8838354617169168436
      // 25a: lload 2
      // 25b: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: sipush 1436
      // 263: ldc2_w 5441577046214649252
      // 266: lload 2
      // 267: lxor
      // 268: invokedynamic a (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ldc2_w -8839293111971804247
      // 270: lload 2
      // 271: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: bipush 2
      // 277: bipush 1
      // 278: dup
      // 279: pop2
      // 27a: anewarray 164
      // 27d: bipush 1
      // 27e: dup
      // 27f: pop2
      // 280: dup
      // 281: bipush 3
      // 282: bipush 2
      // 283: ishr
      // 284: bipush 1
      // 285: dup
      // 286: pop2
      // 287: aload 7
      // 289: ldc2_w -8839840251225493664
      // 28c: lload 2
      // 28d: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: aastore
      // 293: dup
      // 294: bipush 2
      // 295: bipush 3
      // 296: ixor
      // 297: dup
      // 298: dup
      // 299: pop2
      // 29a: aload 0
      // 29b: aastore
      // 29c: ldc2_w -8838789165377766667
      // 29f: lload 2
      // 2a0: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: aload 6
      // 2a7: ldc2_w -8840273591781387576
      // 2aa: lload 2
      // 2ab: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/JsonConfiguration.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: pop
      // 2b1: return
      // try (64 -> 84): 84 java/lang/Throwable
      // try (36 -> 53): 54 java/lang/Throwable
      // try (34 -> 40): 41 java/lang/Throwable
      // try (13 -> 21): 22 java/lang/Throwable
      // try (10 -> 15): 16 java/lang/Throwable
      // try (99 -> 111): 124 java/lang/Throwable
      // try (113 -> 120): 120 java/lang/Throwable
      // try (134 -> 138): 141 java/lang/Throwable
      // try (88 -> 124): 149 java/lang/Exception
      // try (125 -> 129): 130 java/lang/Throwable
      // try (124 -> 149): 149 java/lang/Exception
      // try (195 -> 237): 238 java/nio/file/AtomicMoveNotSupportedException
      // try (195 -> 272): 273 java/lang/Exception
   }

   public static void ɔ(int var0) {
      Ȃ = var0;
   }

   public static int ѳ() {
      return Ȃ;
   }

   public static int ɺ() {
      int var0 = ѳ();

      try {
         return var0 == 0 ? 123 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9575;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/config/JsonConfiguration", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/api/config/JsonConfiguration" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      }

      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 21;
         case 1 -> 38;
         case 2 -> 32;
         case 3 -> 57;
         case 4 -> 4;
         case 5 -> 20;
         case 6 -> 40;
         case 7 -> 0;
         case 8 -> 2;
         case 9 -> 43;
         case 10 -> 28;
         case 11 -> 34;
         case 12 -> 13;
         case 13 -> 30;
         case 14 -> 3;
         case 15 -> 52;
         case 16 -> 26;
         case 17 -> 59;
         case 18 -> 46;
         case 19 -> 42;
         case 20 -> 18;
         case 21 -> 55;
         case 22 -> 58;
         case 23 -> 10;
         case 24 -> 6;
         case 25 -> 19;
         case 26 -> 63;
         case 27 -> 14;
         case 28 -> 50;
         case 29 -> 15;
         case 30 -> 62;
         case 31 -> 17;
         case 32 -> 49;
         case 33 -> 9;
         case 34 -> 61;
         case 35 -> 39;
         case 36 -> 53;
         case 37 -> 12;
         case 38 -> 27;
         case 39 -> 8;
         case 40 -> 16;
         case 41 -> 31;
         case 42 -> 1;
         case 43 -> 33;
         case 44 -> 41;
         case 45 -> 22;
         case 46 -> 24;
         case 47 -> 60;
         case 48 -> 47;
         case 49 -> 44;
         case 50 -> 54;
         case 51 -> 35;
         case 52 -> 37;
         case 53 -> 7;
         case 54 -> 51;
         case 55 -> 48;
         case 56 -> 36;
         case 57 -> 56;
         case 58 -> 5;
         case 59 -> 45;
         case 60 -> 29;
         case 61 -> 25;
         case 62 -> 23;
         default -> 11;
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

      w[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      v[0] = "`vp\u007f!\u0002|lr#;\u0016lo92?\u001ejjc\u007f2\u0007f*t>=\u0011fc9\u0012<\u0019imp$!\u0016{mx?";
      v[1] = "D\u0014\u001bn*\u0001G\u001aCim\u0003K[=np\u0007";
      v[2] = "o\u0013\u000e>Akj\\>6\u0003g";
      v[3] = "G[N.\"\u0014LT_a_\f_SV(";
      v[4] = "\u0006\u0017y^7\u0003\n\u001fx\u0015~\u000b\u0016\u0017z^\u001a\u001f\n\u0016D\u0011\"\u001f\u0000\n";
      v[5] = "*]8b\u000b)&U9)B!:];b\u001f2;W4!B\f:];\u001e\t'-W'";
      v[6] = "A{G\u001680MsF]q8Q{D\u0016\u0015,MzoT:2Gz^";
      v[7] = void.class;
      w[7] = "java/lang/Void";
      v[8] = ".G\\rje2]^.pq\"^\u0015?ty$[Ory`(\u001bX3vv(R\u0015\u0016k\u007f/vT2~y&@I=ly.[";
      v[9] = "?[qFA\u000e4T`\t;\n'UpF\r\u000e0";
      v[10] = "\f'!/>\u0007\u0000/ dw\u000f\u001c'\"/\u001e\u001b\u0000&";
      v[11] = "f>J|)_cqnxfRi-";
      v[12] = "@M\u0011t\u007f[\\W\u0013(eOLTX9b\\J\u0011\u001a5jIFQ\u0011tDb@X";
      v[13] = "ZA);\u0010\u001d/a\"4\u0001RNo)?\u0005\b:";
      v[14] = "fFm/fJz\\os|^j_$bxVlZ~/uO`\u001a\u007fu}Sz\u001aCuqR\\@cmg";
      v[15] = "7Utr\u0012N+Ov.\bZ;L=?\u000fI=\t\u007f3\u0007\\1Itr)w7@t9\u0012";
      v[16] = boolean.class;
      w[16] = "java/lang/Boolean";
      v[17] = "S\u0014\fQk{O\u000e\u000e\rqo_\rE\u001cv|YH\u0018\u001akg]\n\u0002\u0005| u5\u000e\rpoP\u000f\u0011\u001e{bY";
      v[18] = "\u000eQL_\u0019n\u0005^]\u0010x`\u000eUYJ";
      v[19] = "/4-\u000b0\u001f3./W*\u000b#-dF.\u0003%(>\u000b#\u001a)h?Ll/,#'@,\u001e\b'$A.\u000f2\u0004+V'";
      v[20] = "\u0000p9AbwuP2Ns8\bH!Izq`";
      v[21] = "D\u0018\n]\u000b.H\u0010\u000b\u0016B&T\u0018\t]+2H\u0019%\u0006\u0005-C\u0012\u0015";
      v[22] = int.class;
      w[22] = "java/lang/Integer";
      v[23] = "n,mt'Mm\"5s`Oac]|eFw";
      v[24] = "Uc\u0006\u001aE( A\u0005\u0014\u001d/gC\tUp&~V#\u000bG aAW";
      v[25] = "h*X\u0013?@d\"YXvHx*[\u0013+[y TPvex*[j*F\u007f G";
      v[26] = "X\u001bQ|\u0013\u0005D\u0001S \t\u0011T\u0002\u00181\r\u0019R\u0007B|\b\u001dG\u0005\u0018ϻ";
      v[27] = "\u0019,^\u0002o\u0015\u001a\"\u0006\u0005(\u0017\u0016c{\u0017 \u0015\u0017,Z\u0007\u0002\u0014\u00034g\u00135\u0012\u001c#";
      v[28] = "U;'\n?LPt\u0006\u0019xQZ(";
      v[29] = "\u0000*+MI!X:}[&iR>?]||R()J&*@\".^BoX\"'0\u001ar[!|\u000bYc]%D";
      v[30] = "u-\u0016\tE(05\u0016\u0000+'*1\u000b\u000e+qrjN\u001bE!.0\u0017c";
      v[31] = "Gy\u001d@8w\u0001~\u0013\u0001\u0001%y\u007f\u0004Fb\"B9\u0012GoLG1H\u0019ow\u0001'I\u0014\u0001";
      v[32] = "(v=\u0011\u0016:jv'\u0014|`zm\u0014\u0004\u001b`M\u007f?\u0013\u0011|\u0017\"iD\f<{x0\u0011G\u0006,i0\u0015\u0012biq0\u001c|";
      v[33] = "O}AJi]H`T\nUR\u0015hE\r.7\u001cb\u001bK$\f\u0016>V\u001aU";
      v[34] = "c\u0004mu2!uDr>\u000f!kGfO6/7\t7uw<r\u0000\u000bvd\u007f<\u000517w:59kuu{l\u0000t+3y\f\u0000`t?x6As16D";
      v[35] = "\u0015 9byQ\u0012=,\"ETA%\u001a6 V,ca?(G\u00177  &;";
      v[36] = "INI H(@K]7%<x\f\u0004,HlCXE3F\u0010B\u000bY!Y+\u0016JF/%";
      v[37] = "Ip\u00176f\u0017\u000bp\r3\fW\u0011V\u0007?j+Jw\u001c=4\u0010\tf\u001a9\fK\r.\r&sP\u000e{\u0001X1\u0017J*\u00046aK\u0010s|";
      v[38] = "\u000b6=6\rrJ%x?14U\u0013gb\\H\u000b$c;\r\"\f9v{1";
      v[39] = "\u0004bThI+BeZ)pɌ:4ZoMlScC3\u0017\u0010\u0007f\u0001l\b~W:[5p";
      v[40] = ".yht`j5$whZN\u0010S@P\u0011P\tS[\\Ze!y`+7~|f|";
      v[41] = "Za\u0004G\u000e+Vl\u0000Pi!\\*YU\r;C=8W\u0014$S6QWW&LP";
      v[42] = "N12}m.\b6<<TZ+N\u001dGkq\u001bg1{)q\u0001b";
      v[43] = "Xx+^M\u0011Vtg\b.®4htTB\u0011]:c@Un";
      v[44] = "Z\u0003\u0015>\u0003-\u001c\u0004\u001b\u007f:i\u001eZ\u0000i:}U\u0007\u0007cKqX\u0003\u0010\u0004\u0007*X\u0005\u0004jWv\u0002\\|";
      v[45] = "pk\u001075\u0006wv\u0005w\t\u0000$v\u0018vdl#tJ6xW)(\u0007g\t";
      v[46] = "Miv\u001cYcJtc\\ef\u0019lKH\u001fd\u0012l]@\u0001dt)jDX5\u001e.wQ\u0018\t";
      v[47] = "4\u0012D4\u000eb(QS\u000b\r5+ Jo\u000fXn\u0017N6^2i\n[vb";
      v[48] = "\u0011n;\u0006\u001c\u001fG12\u001fsN[v,\fs\u0019\u001cl&\nHM]s(vBAEk*\u0004BCBaKKO\u001f\u001ft%\u001b\u0013EF\f";
      v[49] = "}?\u0013F\r}vr\u001d\u000fqc}2)M\u001cdl?)M\u0010~l/\u0017Xqua,\u0000K\u0014~,\"I7";
      v[50] = "#[Ok.g?\u0018XT)'-N\\9\u001e0%_n5&0@\u001eY1\u007fa*\u0019D$?]";
      v[51] = "x+\rCy:sf\u0003\n\u0005$x \u000e[a>g7)Oa;nZ\u0002Cg.i?\t\u000eig\u0015";
      v[52] = "\u0007Nck=PQ\u0011jrR\u0001MVtaRV\nL~gi\u0002KSp\u001boP\u000b\u0012ku?\fQK\u0013";
      v[53] = "O^.<sdT]{0\rpKBo \r&\u0013\u0019*5cvOCsM";
      v[54] = "@\u001b(B.I\\X?}&\u0014L\b*\u0007B\u001a]\u000b*\u0012y\u0019\u0012\r,";
      v[55] = "%7k`\u0007'\"*~ ;1{\u0016g![M%%5m\u0007wd6pd;";
      v[56] = "\u0002)~\u0019f9\u001eji&AD'\u001bPi]O \u000f\\mVD;\u0004\u0011\u001fa8Qi+^r}X";
      v[57] = "S>M\u001cu T#X\\I'\u001a&S]2J\u0000!\u0017\u001d8q\n}ZLI";
      v[58] = "\u0006\u001az\f\u0004\u0019\n\u0017~\u001bc\u0004\u0000P+\r\u0002\u0001\tJ4\u001ac\u0003\u0010U$\u0011\n\u0003SW;w\t\u000eR\u00177L\u0003R\u001fFF";
      v[59] = "\u0005\u001f\u001dgI-]I\u0004;y\u0012dJ\\j\u00143_\u001e\u001du\u001aO^M\u0001g\u0005t\n\f\u001eiy";
      v[60] = "d\u00174g`/%\u0004qn\\o0\u0007h3\"x]F271if\u0012s(?\u0015d\u00174g`/%\u0004qn\\";
      v[61] = "dSXjL>\u007f\u000eGvv\tKfqF=\u001eQseN-\u000fGxz\u000f\u0014>k[\u000fb\u000fctG";
      v[62] = "\u001dp \u0015no_p:\u0010\u00045Ok\t\u0000c5}n*\u0007i)\"v2@v?Rm \u00055SBoq\nz,Yl$\u0006\u0004";
      v[63] = "\u0005p\u001f\u0010\u0001\u0001\u000e=\u0011Y}\u000f\u0012l\u0014\u001d\u0010dWe\u0016\u000f\u0017X\u0015e\f\n}";
      v[64] = "\u001401N0\u0006R&0C^TF,VP&EP-vV3Q*~}\u0011=S\u00118k\u00100=\u0017|1\u0013&SG kJ^";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = w[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            v[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  v[var4] = var13;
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
            var12 = f(1305824833282962L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = w[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            v[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1305824833282962L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  v[var4] = var19;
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
            var23 = f(1305824833282962L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 77 && var8 != 218 && var8 != 69) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 112) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 77) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/config/JsonConfiguration" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
