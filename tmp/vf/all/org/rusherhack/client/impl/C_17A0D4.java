package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_17A0D4 implements JsonSerializable, IBindable, INamed {
   private final List<String> Ā;
   private String ʍ;
   private static final long a = C_D10D50.a(7108768804439165381L, 3780611187704828403L, MethodHandles.lookup().lookupClass()).a(214178001291226L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[63];
   private static final String[] f = new String[63];

   public C_17A0D4() {
      long var1 = a ^ 119058296964923L;
      short var10000 = 7441;
      long var10001 = 5776860538319509279L ^ var1;
      super();
      long var10003 = 6390066489130071523L;
      this.ʍ = "unnamed";
      this.Ā = new ArrayList<>();
   }

   @Override
   public String getBindReference() {
      long var1 = a ^ 64411424405302L;
      long var10001 = -1683425689277823506L;
      short var3 = 22404;
      long var10002 = 7574035529319443844L ^ var1;
      return "macro_" + this.ʍ;
   }

   public boolean ĺ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_17A0D4.a J
      // 003: ldc2_w 57040222349886
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3867691686764215973
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_A4B63F.ռ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnull 04e
      // 01d: ldc2_w 3867894247071780533
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 026: ifne 04d
      // 029: goto 039
      // 02c: ldc2_w 3866061822193973937
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 5
      // 03a: bipush 3
      // 03b: ishr
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: ireturn
      // 040: ldc2_w 3866061822193973937
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 0
      // 04e: ldc2_w 3866863044505265252
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 057: dup
      // 058: astore 0
      // 059: sipush 7400
      // 05c: ldc2_w 1435285466581072865
      // 05f: lload 2
      // 060: lxor
      // 061: pop2
      // 062: pop
      // 063: ldc "6T5P"
      // 065: ldc2_w 3866614639564601320
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast java/lang/String
      // 06e: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 071: ldc2_w 3868195601856096108
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/String
      // 07a: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 07d: aload 4
      // 07f: ifnull 103
      // 082: ifne 0a9
      // 085: goto 095
      // 088: ldc2_w 3866061822193973937
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: bipush 3
      // 096: bipush 3
      // 097: ixor
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: ireturn
      // 09c: ldc2_w 3866061822193973937
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: aload 1
      // 0aa: aload 0
      // 0ab: sipush 1594
      // 0ae: ldc2_w 6191878218255491385
      // 0b1: lload 2
      // 0b2: lxor
      // 0b3: pop2
      // 0b4: pop
      // 0b5: ldc "name"
      // 0b7: ldc2_w 3866397262513671031
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast java/lang/String
      // 0c0: ldc2_w 3867981995334600472
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/String
      // 0c9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0cc: ldc2_w 3866241720847857480
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 0d5: ldc2_w 3867268497607678182
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: putfield org/rusherhack/client/impl/C_17A0D4.ʍ Ljava/lang/String;
      // 0de: aload 0
      // 0df: sipush 15628
      // 0e2: ldc2_w 4714272775894358528
      // 0e5: lload 2
      // 0e6: lxor
      // 0e7: pop2
      // 0e8: pop
      // 0e9: ldc ";Z5X9[<F"
      // 0eb: ldc2_w 3866614639564601320
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast java/lang/String
      // 0f4: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 0f7: ldc2_w 3868195601856096108
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast java/lang/String
      // 100: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 103: aload 4
      // 105: ifnull 16e
      // 108: ifeq 16a
      // 10b: goto 11b
      // 10e: ldc2_w 3866061822193973937
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: aload 0
      // 11c: sipush 3902
      // 11f: ldc2_w 4892893507856361521
      // 122: lload 2
      // 123: lxor
      // 124: pop2
      // 125: pop
      // 126: ldc "commands"
      // 128: ldc2_w 3866397262513671031
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast java/lang/String
      // 131: ldc2_w 3867981995334600472
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/String
      // 13a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 13d: ldc2_w 3868143267832408332
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 146: aload 1
      // 147: invokedynamic accept (Lorg/rusherhack/client/impl/C_17A0D4;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_17A0D4.lambda$deserialize$0 (Lcom/google/gson/JsonElement;)V, (Lcom/google/gson/JsonElement;)V ]
      // 14c: ldc2_w 3868301071422741569
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast java/util/function/Consumer
      // 155: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // 15a: goto 16a
      // 15d: ldc2_w 3866061822193973937
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: bipush 1
      // 16b: dup
      // 16c: dup
      // 16d: pop2
      // 16e: ireturn
   }

   public List<String> ҿ() {
      long var1 = a ^ 36818476227657L;
      long var10001 = -8946338089151707537L;
      return this.Ā;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 99925615675105L;
      long var10001 = 6445817873856574521L;
      var10001 = 6444655419721032272L;
      return this.ʍ.hashCode();
   }

   @Override
   public String getName() {
      long var1 = a ^ 24568848073399L;
      long var10001 = -7124015603321376657L;
      return this.ʍ;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_17A0D4.a J
      // 03: ldc2_w 63814456157415
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8896233181016141948
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A4B63F.ռ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/client/impl/C_17A0D4
      // 1b: aload 4
      // 1d: ifnull 65
      // 20: ifeq 61
      // 23: goto 33
      // 26: ldc2_w 8898562382899410024
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/client/impl/C_17A0D4
      // 37: ldc2_w 8895249026165478975
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: getfield org/rusherhack/client/impl/C_17A0D4.ʍ Ljava/lang/String;
      // 40: aload 1
      // 41: ldc2_w 8895249026165478975
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: getfield org/rusherhack/client/impl/C_17A0D4.ʍ Ljava/lang/String;
      // 4a: ldc2_w 8896585897163559793
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 53: ireturn
      // 54: ldc2_w 8898562382899410024
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_17A0D4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: bipush 0
      // 62: bipush 1
      // 63: dup
      // 64: pop2
      // 65: ireturn
   }

   public JsonElement Ō() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_17A0D4.a J
      // 03: ldc2_w 87063181684161
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: new com/google/gson/JsonObject
      // 0e: dup
      // 0f: invokespecial com/google/gson/JsonObject.<init> ()V
      // 12: dup
      // 13: astore 4
      // 15: sipush 1930
      // 18: ldc2_w 2612721404220991352
      // 1b: lload 1
      // 1c: lxor
      // 1d: pop2
      // 1e: pop
      // 1f: ldc "6T5P"
      // 21: ldc2_w -5595857463293890537
      // 24: lload 1
      // 25: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 5
      // 2c: ldc2_w -5596794581401051367
      // 2f: lload 1
      // 30: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ldc2_w -5597293487011629794
      // 38: lload 1
      // 39: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w -5596934376282949286
      // 41: lload 1
      // 42: invokedynamic Ý (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: new com/google/gson/JsonArray
      // 4a: dup
      // 4b: invokespecial com/google/gson/JsonArray.<init> ()V
      // 4e: astore 0
      // 4f: aload 5
      // 51: ldc2_w -5597878976306022425
      // 54: lload 1
      // 55: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: aload 0
      // 5b: dup
      // 5c: ldc2_w -5595708796405241959
      // 5f: lload 1
      // 60: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: pop
      // 66: invokedynamic accept (Lcom/google/gson/JsonArray;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, com/google/gson/JsonArray.add (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 6b: ldc2_w -5596661100896107378
      // 6e: lload 1
      // 6f: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: astore 3
      // 75: aload 4
      // 77: dup
      // 78: sipush 28870
      // 7b: ldc2_w 8748805102012141619
      // 7e: lload 1
      // 7f: lxor
      // 80: pop2
      // 81: pop
      // 82: ldc "commands"
      // 84: ldc2_w -5595917025800156024
      // 87: lload 1
      // 88: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: aload 0
      // 8e: ldc2_w -5596560508356060369
      // 91: lload 1
      // 92: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: aload 3
      // 98: ifnonnull cc
      // 9b: ldc2_w -5597001155642452471
      // 9e: lload 1
      // 9f: invokedynamic Ý (JJ)Z bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ifeq c2
      // a7: goto b4
      // aa: ldc2_w -5595583516505621170
      // ad: lload 1
      // ae: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: bipush 0
      // b5: goto c3
      // b8: ldc2_w -5595583516505621170
      // bb: lload 1
      // bc: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: bipush 1
      // c3: ldc2_w -5596766110119440460
      // c6: lload 1
      // c7: invokedynamic Ý (ZJJ)V bsm=org/rusherhack/client/impl/C_17A0D4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: areturn
   }

   @Override
   public void onKeybindEvent() {
      long var1 = a ^ 120934253167954L;
      C_17A0D4 var3 = this;

      try {
         Iterator var6 = b<"Û">(b<"Ø">(var3, 6540199078470426484L, var1), 6541057314819876926L, var1);

         while (b<"Û">(var6, 6541414206205610883L, var1)) {
            String var4 = (String)b<"Û">(var6, 6540742111220138848L, var1);
            b<"Û">(
               b<"Û">(b<"u">(6540285646061809396L, var1), 6540591171239574326L, var1),
               var4,
               b<"Û">((Boolean)b<"Û">(b<"u">(6542524537288364673L, var1), 6540399493572177784L, var1), 6541175007476337758L, var1),
               6540690586047648331L,
               var1
            );
         }
      } catch (Exception var5) {
         Logger var10000 = b<"u">(6541040667179871106L, var1);
         short var10001 = 18910;
         long var10002 = 8566741725656826300L ^ var1;
         String var7 = b<"Ý">("<enc:3495b709>", 6540536842198046852L, var1);
         int var10004 = 1;
         Object[] var8 = new Object[2];
         var10004 = (boolean)1;
         var10004 = 2 & 5;
         int var10006 = 1;
         var8[var10004] = b<"Ø">(this, 6541216951081219978L, var1);
         var10006 = 5 >> 2;
         var8[5 >> 2] = var5;
         b<"Û">(var10000, var7, var8, 6539284799086410122L, var1);
      }
   }

   public void б(String var1) {
      long var2 = a ^ 78444938602541L;
      long var10002 = -596664769458136331L;
      this.ʍ = var1;
   }

   static {
      a();
      long var0 = a ^ 105533868866024L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "÷k`\u0018æ\u008c'´¥®'Û:vh5 W\u008eº\u000f3O¤Ùw\u001bá\u009bj×ù[\u009fBØ ôÑk\u0013Þ3¯\u0080\\ ?å\u0010^E\u0019,\u0099«s%E+Õb`õ4\u009a\u0010®¡\tJ3«Ì\u0016R\u008b÷\u0014\\ö\u001a| ÒÚa`¬Ê\u0094O>\u001c/èàdìgLù6ÇK¸\u000fc.®\u009b\"\u008c3\u0019|@xyÐÈaW\u0011\u0083\u000ba²çÖª0»ìÚõ\u001eß @·R¡\u0087n\u001ag\u0005µy'ÞîL/sO~WÄk\u000f®\u0085.Ê=+Ñ×Òß£\u0091?¨ý(\u009cüÀ\u0010\u0088~ïÇÖN\u0019z\u0015Ü\u008aýòyÓ}";
      int var8 = "÷k`\u0018æ\u008c'´¥®'Û:vh5 W\u008eº\u000f3O¤Ùw\u001bá\u009bj×ù[\u009fBØ ôÑk\u0013Þ3¯\u0080\\ ?å\u0010^E\u0019,\u0099«s%E+Õb`õ4\u009a\u0010®¡\tJ3«Ì\u0016R\u008b÷\u0014\\ö\u001a| ÒÚa`¬Ê\u0094O>\u001c/èàdìgLù6ÇK¸\u000fc.®\u009b\"\u008c3\u0019|@xyÐÈaW\u0011\u0083\u000ba²çÖª0»ìÚõ\u001eß @·R¡\u0087n\u001ag\u0005µy'ÞîL/sO~WÄk\u000f®\u0085.Ê=+Ñ×Òß£\u0091?¨ý(\u009cüÀ\u0010\u0088~ïÇÖN\u0019z\u0015Ü\u008aýòyÓ}"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[9];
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

                  var6 = "ä\"Ä\u0099V\u009c\u0084!ãAê°°éaÝ¿Û\u0080¥\u000eH\u0000à\u0010X~»ØcÏm]±4Ë\u0013à\u0096bK";
                  var8 = "ä\"Ä\u0099V\u009c\u0084!ãAê°°éaÝ¿Û\u0080¥\u000eH\u0000à\u0010X~»ØcÏm]±4Ë\u0013à\u0096bK".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21163;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_17A0D4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_17A0D4" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 3;
               case 1 -> 18;
               case 2 -> 4;
               case 3 -> 36;
               case 4 -> 43;
               case 5 -> 35;
               case 6 -> 41;
               case 7 -> 40;
               case 8 -> 14;
               case 9 -> 8;
               case 10 -> 31;
               case 11 -> 62;
               case 12 -> 6;
               case 13 -> 25;
               case 14 -> 61;
               case 15 -> 39;
               case 16 -> 32;
               case 17 -> 37;
               case 18 -> 50;
               case 19 -> 28;
               case 20 -> 16;
               case 21 -> 54;
               case 22 -> 13;
               case 23 -> 47;
               case 24 -> 34;
               case 25 -> 21;
               case 26 -> 15;
               case 27 -> 10;
               case 28 -> 60;
               case 29 -> 56;
               case 30 -> 45;
               case 31 -> 46;
               case 32 -> 27;
               case 33 -> 0;
               case 34 -> 52;
               case 35 -> 63;
               case 36 -> 33;
               case 37 -> 38;
               case 38 -> 17;
               case 39 -> 9;
               case 40 -> 48;
               case 41 -> 55;
               case 42 -> 49;
               case 43 -> 23;
               case 44 -> 44;
               case 45 -> 5;
               case 46 -> 57;
               case 47 -> 22;
               case 48 -> 30;
               case 49 -> 2;
               case 50 -> 42;
               case 51 -> 59;
               case 52 -> 12;
               case 53 -> 20;
               case 54 -> 51;
               case 55 -> 7;
               case 56 -> 53;
               case 57 -> 29;
               case 58 -> 58;
               case 59 -> 11;
               case 60 -> 26;
               case 61 -> 19;
               case 62 -> 1;
               default -> 24;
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
      e[0] = "\u0006\"c\"P\u0016\u001a8a~J\u0002\n;*oM\u0011\f~wiV\u0017\u0000>c\"q\u0006\u001d$mbE";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "\u0006ff\fe\u001e\u001a|dP\u007f\n\n\u007f/A{\u0002\fzu\f~\u0006\u0019x/Ǚ";
      e[3] = "j\u0015e&Inj\u0015rzEap^rdEtw/ =\u0015";
      e[4] = "/\u000f]]<G1\u0007G\u0012]P/\u000bHHa";
      e[5] = "w\u000b#\\)\u0018|\u00042\u0013H\u0016w\u000f6I";
      e[6] = "\fYc3I^\u0010CaoSJ\u0000@*~WB\u0006Ep3Z[\n\u0005qiRG\u0010\u0005Mi^F6_mqH";
      e[7] = "co8]<`h`)\u0012Ax{g [";
      e[8] = "#*0\u0011-#?02M77/3y\\3?)6#\u00116;<4yΖ";
      e[9] = "\u00126\u0010jxb;\u000f\fpz>!\u001b\u001cs1/&\b\u001a6l)=\u000e\u0016vxb\u001a\u001f\u000blv\".A";
      e[10] = "}\u001c\u0013rd4a\u0006\u0011.~ q\u0005Z?z(w\u0000\u0000r\u007f,b\u0002Z.s/v\u000b\u0006rԷ";
      e[11] = "\u0017zXH'\u0010\u001brY\u0003n\u0018\u0007z[H\n\f\u001b{z\u0004*\u001a\u0017a";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "2\u001b$\\YP>\u0013%\u0017\u0010X\"\u001b'\\tL>\u001a\f\u001e[R4\u001a=";
      e[14] = "N=,\u0011awP56^\u0003kW(";
      e[15] = "\u0012\u000bD\u0017Ik\f\u0003^X\u0001k\u0016\tF\u001f\bpV)]\u0018\u0014k\u0015\u000f@";
      e[16] = int.class;
      f[16] = "java/lang/Integer";
      e[17] = "\\cc\u001fs~@yaCijPz*RnyV?h^flZ\u007fc\u001fHG\\v";
      e[18] = "\u0012U-\u0015~*gu&\u001aoe\u0006{-\u0011k?r";
      e[19] = "^R\u00051}PBH\u0007mgDRKL|cLTN\u00161fHALLӠ";
      e[20] = "\"}\u000bLGQ>g\t\u0010]E.dB\u0001ZV(!\u001f\u0007AP$a\u000bLwK\"c\t\u0003[w({\u0018\u000b[C";
      e[21] = "dU\"^|_xO \u0002fKhLk\u0013bCnI1^ё";
      e[22] = "w\b:pK|k\u00128,Qh{\u0011s=U`}\u0014)pPdh\u0016sҦ";
      e[23] = "o\u0002%kA\u0002q\n?$&\u0003`\u00112~\u0000\u0005";
      e[24] = "w\u0012\u0000EpUk\b\u0002\u0019jA{\u000bI\bnI}\u000e\u0013EcPqN\u0002\u001dgNl\u0013I\u0002lT}\u0012\t\nn\u000e]\u0016\u0002\u0005vcw\r\n\nlD";
      e[25] = "_[6M\u0019%CA4\u0011\u00031SB\u007f\u0000\u0004\"U\u0007=\f\f7YG6M'?WN4\u0011";
      e[26] = "0\u0018]1\u001ab;\u0017L~va5\u0015N1Z";
      e[27] = "{@dd>JwHe/wBk@gd\u0013VwAH8+Da";
      e[28] = "\u0003[\u007f,\r\f@Itur\f:\u0003%!\u0010\u000fTY$)\re\u0000Ytr\u0018\u000bZX|or";
      e[29] = "Z\u0013uWHuQ\u0018q\u0015uj\f\u00066O\u000f}'\u0018-h\bt\u0005\u007fpQ\bk\u0007\u00015I\u0005naD4S\u000ev\u001f\u0001,^\u000b\u0010";
      e[30] = " rG$:\u0000n2\u001c~\\P|7ho\u0007Ck*G{\\\u0002}2[ylMv'@\u0014";
      e[31] = "u\u0015\u0016;\u0016AvJ\u00046{њ\u0019\u001e\u0000qFF)\u0013WhD";
      e[32] = "`7V\u0004.C10\u0019X^\u0014\\jEB$Ul%NW?8a;PA3\b.0EZ^";
      e[33] = "S\u0006\u001d:\r3\r\u001dOBYb\u001e<M&KbbY[?Mi\u001c\u001cC2H\u000f";
      e[34] = "K\fyfm/T\rk)\u0007º&\u001cntk0FO}h|N";
      e[35] = "(K|L\u000bVdRiXyǑ\u0016\u0006bZ\u0003P&IiO\u0018=+WwY\u0014\rd\\bBy";
      e[36] = "b|[o\u0015\u00113%\u001br%H`3^\u0017\u001eQp8Di[I}=\"";
      e[37] = "k\bS\r\u0019\r8\u001bO\u001agǑ\u0005L_\u0018\u001d\u00005\u0003T\r\u0006m<\u001a\u0002\u0007\u0018\u001fw\u0003^\u0010g\u0002`\u0003S\f\u001b\u0013a\u001b\fa";
      e[38] = "tB*Un.7P!\f\u0011ăM\u0011)\u000f!!r_iT{G";
      e[39] = "bF)\u0011a\u0007,\u0006rK\u0007W>\u0003\u0006ZEC4\u0019\bKeU8\u0003O\u001eb\\*\r2\u0010zJ3\u007f";
      e[40] = "\u000feT\u00126)\u0010dF]\\դb{Y\u0005,3\u0018f][%";
      e[41] = "\\j3K`MRr%R\u0012Y\u000fcW\u000f~I\u0019bg@u\\\u0002\u000ff\u000bt\u0000\u00050(K/Zc?&Wo\r\r0o\u000e(0";
      e[42] = "E{8Ht\u000fN+sP\u001f\u001eC,m_v\u0012z\"mOrt\u001d 8T`\u0006V9dC\u001f";
      e[43] = "09\u0015\u000fhP!c\u0011CQ\u000f%?QX-\t#RD\u000e(\u0016im\u0015Wh\u000bY";
      e[44] = ">tK\u0000\r\u001a`o\u0019xǒ&6{C\u001eIT}b\u001f\t6\u0016~u\u000fEX\u00197,Hx";
      e[45] = "V/H;MG\u0015=Cb2ʫop\u001e~HC_?\u0015kS";
      e[46] = "-srrD\u001e|*2otA+7Mg\u0004]Bu`;\u0012^0>yg\u0005!";
      e[47] = "@\u007fA~\u000b(Q%E22xNn2)Yv)~F/JrDv\u0002'L\u0016\u0019e\u001a=\u000fx\u0016,Cz2";
      e[48] = "\u00102<H\u0005pN)n0ԿL\u0018=4VA>S$hA>";
      e[49] = "*`O!]C3&Ku9T;#\u001469\u0004- \t!\tK&5\u0012LU\u0000}9\u000f5W]?3s|H\\<d\u001ds\u0001\u0005{Y";
      e[50] = "\\(S'x\u0011MrWkAFY/m\">RN%\u0013g&_KCTrpIJ1\u001fk,^5";
      e[51] = "1g,\u001c\u001dT6+-\\pԛ\f(2_\u0001_|v'X\u000bo";
      e[52] = "a9gO\u001fmo!qVmy20[L\nh3&\u007fGm-2%y[]b90b6P|'&n\u0006\u001fw2=\u0003\u0006\u001cu#am\tU,d\\";
      e[53] = "\u00190\u000b+\u0010;Z\"\u0000roŠ c\bq_4\u001f-H*\u0005R\u00199\u0000q\u0010 R \\fo";
      e[54] = "N}|v,V\u0000=',J\b\u0004\u0006a!,.\u0015&w-6iF/+ 5\u001b\r6w7J";
      e[55] = "E\u0015\u0002JHpK\r\u0014S:b\u0017\ff\u000eVt\u0000\u001dVA]a\u001bpW\n\\=\u001cO\u0019J\u0007gz";
      e[56] = "=\u0003N\b(=r\b[\u0013E`y\u0012^\u0016>\r;\u0010J\t#s~\bG\fE4k^Q\r7\u007fr\u0002Fr";
      e[57] = "P~i=D*\u001e>2g\"z\f;Fv`n\u0006!FwX|\u0010Gnt\u001f(\u0006\"w}B{a";
      e[58] = "kP\"\u0005nNeH4\u001c\u001cS=NFApJ.Xv\u000e{_55\u007f\u0017-U+G4\u000eqBT";
      e[59] = "\u0003\u0004\bi=\r\u001a\rU:Z\u0006\u0005\u0007x=1\bb\u0017\f;\"\f\u000f\u001fH3$hR\fP)g\u0006]E\tnZ";
      e[60] = "v\u0019k\u0001tQ5\u000b`X\u000bİO\u0012:\u00035\u0001q\u0003`\u0007y";
      e[61] = "\u007f\u0001\u0002$\u0004\"0\n\u0017?ir+\u0016\u001b\u0015\u000e~/m\u00112\u0017/9\u0011\u001a<\u0014hB";
      e[62] = "`\tZ\u0004%~\u007f\bHKOϗ\r\u001aJ\u0018=ul\u0005K\nr";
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
               var12 = b(397368706140931L, 0L);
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
               var23 = b(397368706140931L, 0L);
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
               var23 = b(397368706140931L, 0L);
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
         if (var8 != 216 && var8 != 231 && var8 != 'u' && var8 != 'N') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_17A0D4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
