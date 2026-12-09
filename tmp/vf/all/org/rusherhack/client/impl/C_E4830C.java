package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_E4830C extends JsonConfiguration implements JsonSerializable {
   private final HashMap<String, JsonSerializable> Ϩ;
   private static final long c = C_D10D50.a(-4658139932086250367L, 8628329333729316061L, MethodHandles.lookup().lookupClass()).a(100824236047989L);
   private static final String[] d;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final long m;
   private static final Object[] n = new Object[61];
   private static final String[] o = new String[61];

   public HashMap<String, JsonSerializable> ʸ() {
      long var1 = c ^ 65264413673173L;
      return d<"Á">(this, -5462330798340680464L, var1);
   }

   public boolean Ё(IReferenceable var1) {
      long var2 = c ^ 104146993033560L;
      boolean var4 = d<"h">(266062930170316297L, var2);
      IReferenceable var7 = var1;

      label28: {
         try {
            boolean var9 = var7 instanceof JsonSerializable;
            if (var4) {
               return var9;
            }

            if (var9) {
               break label28;
            }
         } catch (class_151 var6) {
            throw d<"h">(var6, 266640818096943004L, var2);
         }

         boolean var10002 = true;
         return false;
      }

      JsonSerializable var5 = (JsonSerializable)var1;
      d<"m">(d<"Á">(this, 269234076405064573L, var2), d<"m">(var1, 265737746230851259L, var2), var5, 267229096059219301L, var2);
      int var10 = 5 >> 2;
      return (boolean)(5 >> 2);
   }

   public boolean Ī(IReferenceable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E4830C.c J
      // 03: ldc2_w 26066411297465
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6318383550986410984
      // 0b: lload 2
      // 0c: invokedynamic h (JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/core/serialize/JsonSerializable
      // 1b: iload 4
      // 1d: ifeq 47
      // 20: ifeq 43
      // 23: goto 30
      // 26: ldc2_w -6317981396453292931
      // 29: lload 2
      // 2a: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: checkcast org/rusherhack/core/serialize/JsonSerializable
      // 34: pop
      // 35: aload 1
      // 36: goto 48
      // 39: ldc2_w -6317981396453292931
      // 3c: lload 2
      // 3d: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: bipush 0
      // 44: bipush 1
      // 45: dup
      // 46: pop2
      // 47: ireturn
      // 48: ldc2_w -6314666824174384996
      // 4b: lload 2
      // 4c: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w -6318165311024980646
      // 55: lload 2
      // 56: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w -6316628043244327633
      // 5e: lload 2
      // 5f: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 4
      // 66: ifeq ae
      // 69: ifne 8a
      // 6c: goto 79
      // 6f: ldc2_w -6317981396453292931
      // 72: lload 2
      // 73: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: bipush 3
      // 7a: bipush 2
      // 7b: ishr
      // 7c: bipush 1
      // 7d: dup
      // 7e: pop2
      // 7f: ireturn
      // 80: ldc2_w -6317981396453292931
      // 83: lload 2
      // 84: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 1
      // 8b: ldc2_w -6314666824174384996
      // 8e: lload 2
      // 8f: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: aload 0
      // 95: ldc2_w -6318165311024980646
      // 98: lload 2
      // 99: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ldc2_w -6316329345880822367
      // a1: lload 2
      // a2: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: pop
      // a8: bipush 2
      // a9: bipush 3
      // aa: ixor
      // ab: dup
      // ac: dup
      // ad: pop2
      // ae: ireturn
   }

   public C_E4830C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E4830C.c J
      // 03: ldc2_w 137620121713365
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4018304598312596092
      // 0b: lload 1
      // 0c: invokedynamic h (JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic org/rusherhack/client/impl/C_E4830C.m J
      // 14: l2i
      // 15: aload 0
      // 16: dup
      // 17: dup_x2
      // 18: sipush 6119
      // 1b: ldc2_w 2897852422170443554
      // 1e: lload 1
      // 1f: lxor
      // 20: invokedynamic o (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 28: invokestatic org/rusherhack/client/api/RusherHackAPI.getConfigPath ()Ljava/nio/file/Path;
      // 2b: sipush 15850
      // 2e: ldc2_w 1671667207882954028
      // 31: lload 1
      // 32: lxor
      // 33: invokedynamic o (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 3b: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 40: invokeinterface java/nio/file/Path.toFile ()Ljava/io/File; 1
      // 45: invokespecial org/rusherhack/client/api/config/JsonConfiguration.<init> (Ljava/lang/String;Ljava/io/File;)V
      // 48: new java/util/HashMap
      // 4b: aload 0
      // 4c: dup
      // 4d: pop2
      // 4e: dup
      // 4f: invokespecial java/util/HashMap.<init> ()V
      // 52: putfield org/rusherhack/client/impl/C_E4830C.Ϩ Ljava/util/HashMap;
      // 55: bipush 1
      // 56: dup
      // 57: pop2
      // 58: ldc2_w -4019097134908080115
      // 5b: lload 1
      // 5c: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: istore 3
      // 62: ldc2_w -4018403282471110528
      // 65: lload 1
      // 66: invokedynamic h (JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ifne 97
      // 6e: iload 3
      // 6f: ifeq 8d
      // 72: goto 7f
      // 75: ldc2_w -4017650689450154991
      // 78: lload 1
      // 79: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: bipush 0
      // 80: goto 8e
      // 83: ldc2_w -4017650689450154991
      // 86: lload 1
      // 87: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: bipush 1
      // 8e: ldc2_w -4018684116300820401
      // 91: lload 1
      // 92: invokedynamic h (ZJJ)V bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: return
   }

   public boolean Ի(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E4830C.c J
      // 003: ldc2_w 99964448474322
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3907781427890271107
      // 00b: lload 2
      // 00c: invokedynamic h (JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: instanceof com/google/gson/JsonArray
      // 01a: iload 4
      // 01c: ifne 03d
      // 01f: ifeq 039
      // 022: goto 02f
      // 025: ldc2_w 3907233570376030742
      // 028: lload 2
      // 029: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 1
      // 030: checkcast com/google/gson/JsonArray
      // 033: astore 0
      // 034: aload 5
      // 036: goto 03e
      // 039: bipush 0
      // 03a: bipush 1
      // 03b: dup
      // 03c: pop2
      // 03d: ireturn
      // 03e: ldc2_w 3906457770428913399
      // 041: lload 2
      // 042: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 3907435044184983541
      // 04a: lload 2
      // 04b: invokedynamic m (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 0
      // 051: ldc2_w 3907040777195620626
      // 054: lload 2
      // 055: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 1
      // 05b: aload 1
      // 05c: ldc2_w 3907589310225287632
      // 05f: lload 2
      // 060: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ifeq 24a
      // 068: aload 1
      // 069: ldc2_w 3907134618394566253
      // 06c: lload 2
      // 06d: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: checkcast com/google/gson/JsonElement
      // 075: dup
      // 076: astore 0
      // 077: iload 4
      // 079: ifne 083
      // 07c: instanceof com/google/gson/JsonObject
      // 07f: ifeq 05b
      // 082: aload 0
      // 083: checkcast com/google/gson/JsonObject
      // 086: ldc2_w 3906932632588521567
      // 089: lload 2
      // 08a: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc2_w 3907833318008141232
      // 092: lload 2
      // 093: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: astore 0
      // 099: aload 0
      // 09a: ldc2_w 3907589310225287632
      // 09d: lload 2
      // 09e: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ifeq 05b
      // 0a6: aload 0
      // 0a7: ldc2_w 3907134618394566253
      // 0aa: lload 2
      // 0ab: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: checkcast java/util/Map$Entry
      // 0b3: dup
      // 0b4: astore 7
      // 0b6: ldc2_w 3907647312141243840
      // 0b9: lload 2
      // 0ba: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: checkcast java/lang/String
      // 0c2: astore 6
      // 0c4: ldc2_w 3908829156841304391
      // 0c7: lload 2
      // 0c8: invokedynamic Þ (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w 3906759434292686488
      // 0d0: lload 2
      // 0d1: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_9A59AA; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 6
      // 0d8: ldc2_w 3906637778545548208
      // 0db: lload 2
      // 0dc: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/interfaces/IReferenceable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: dup
      // 0e2: astore 8
      // 0e4: iload 4
      // 0e6: ifne 072
      // 0e9: iload 4
      // 0eb: ifne 072
      // 0ee: iload 4
      // 0f0: ifne 153
      // 0f3: ifnonnull 151
      // 0f6: goto 103
      // 0f9: ldc2_w 3907233570376030742
      // 0fc: lload 2
      // 0fd: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 5
      // 105: ldc2_w 3908376759288034610
      // 108: lload 2
      // 109: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: sipush 31881
      // 111: ldc2_w 1384594351617960522
      // 114: lload 2
      // 115: lxor
      // 116: invokedynamic o (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 3906824445101538701
      // 11e: lload 2
      // 11f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: bipush 3
      // 125: bipush 5
      // 126: iand
      // 127: dup
      // 128: dup
      // 129: pop2
      // 12a: anewarray 196
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: dup
      // 131: bipush 5
      // 132: bipush 3
      // 133: ishr
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: aload 6
      // 139: aastore
      // 13a: ldc2_w 3907901585387910527
      // 13d: lload 2
      // 13e: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: aload 0
      // 144: goto 09a
      // 147: ldc2_w 3907233570376030742
      // 14a: lload 2
      // 14b: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 8
      // 153: iload 4
      // 155: ifne 17a
      // 158: instanceof org/rusherhack/core/serialize/JsonSerializable
      // 15b: ifeq 183
      // 15e: goto 16b
      // 161: ldc2_w 3907233570376030742
      // 164: lload 2
      // 165: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: aload 8
      // 16d: goto 17a
      // 170: ldc2_w 3907233570376030742
      // 173: lload 2
      // 174: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: checkcast org/rusherhack/core/serialize/JsonSerializable
      // 17d: dup
      // 17e: astore 9
      // 180: goto 1c7
      // 183: aload 5
      // 185: ldc2_w 3908376759288034610
      // 188: lload 2
      // 189: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: sipush 24202
      // 191: ldc2_w 6560255062831286349
      // 194: lload 2
      // 195: lxor
      // 196: invokedynamic o (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w 3908705642930985046
      // 19e: lload 2
      // 19f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: bipush 3
      // 1a5: bipush 1
      // 1a6: ishr
      // 1a7: dup
      // 1a8: dup
      // 1a9: pop2
      // 1aa: anewarray 196
      // 1ad: bipush 1
      // 1ae: dup
      // 1af: pop2
      // 1b0: dup
      // 1b1: bipush 3
      // 1b2: bipush 2
      // 1b3: ishr
      // 1b4: bipush 1
      // 1b5: dup
      // 1b6: pop2
      // 1b7: aload 6
      // 1b9: aastore
      // 1ba: ldc2_w 3907901585387910527
      // 1bd: lload 2
      // 1be: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 0
      // 1c4: goto 09a
      // 1c7: aload 7
      // 1c9: ldc2_w 3906701108847861414
      // 1cc: lload 2
      // 1cd: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: checkcast com/google/gson/JsonElement
      // 1d5: ldc2_w 3908282923784171910
      // 1d8: lload 2
      // 1d9: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: pop
      // 1df: aload 5
      // 1e1: ldc2_w 3906457770428913399
      // 1e4: lload 2
      // 1e5: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: aload 6
      // 1ec: aload 9
      // 1ee: ldc2_w 3908956389350119663
      // 1f1: lload 2
      // 1f2: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: pop
      // 1f8: goto 099
      // 1fb: astore 7
      // 1fd: aload 5
      // 1ff: ldc2_w 3908376759288034610
      // 202: lload 2
      // 203: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: sipush 31347
      // 20b: ldc2_w 6302004649961221299
      // 20e: lload 2
      // 20f: lxor
      // 210: invokedynamic o (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: ldc2_w 3906824445101538701
      // 218: lload 2
      // 219: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: bipush 2
      // 21f: bipush 1
      // 220: dup
      // 221: pop2
      // 222: anewarray 196
      // 225: bipush 1
      // 226: dup
      // 227: pop2
      // 228: dup
      // 229: bipush 2
      // 22a: bipush 5
      // 22b: iand
      // 22c: bipush 1
      // 22d: dup
      // 22e: pop2
      // 22f: aload 6
      // 231: aastore
      // 232: dup
      // 233: bipush 3
      // 234: bipush 1
      // 235: ishr
      // 236: dup
      // 237: dup
      // 238: pop2
      // 239: aload 7
      // 23b: aastore
      // 23c: ldc2_w 3908008049370104631
      // 23f: lload 2
      // 240: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E4830C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: iload 4
      // 247: ifeq 099
      // 24a: bipush 1
      // 24b: dup
      // 24c: dup
      // 24d: pop2
      // 24e: ireturn
   }

   public JsonElement ȍ() {
      long var1 = c ^ 83493285118846L;
      JsonArray var3 = new JsonArray();
      Iterator var4;
      Iterator var10000 = var4 = d<"m">(d<"m">(d<"Á">(this, -1037350050259136165L, var1), -1040254214512998489L, var1), -1038228458562948580L, var1);

      while (d<"m">(var10000, -1038472500696101252L, var1)) {
         Entry var7 = (Entry)d<"m">(var4, -1038924993571661375L, var1);
         JsonObject var6;
         d<"m">(
            var6 = new JsonObject(),
            (String)d<"m">(var7, -1038412299844939156L, var1),
            (JsonElement)d<"m">((JsonSerializable)d<"m">(var7, -1037108910866523894L, var1), -1038866039309260497L, var1),
            -1038741837163639591L,
            var1
         );
         var10000 = var4;
         d<"m">(var3, var6, -1039117701404158235L, var1);
      }

      return var3;
   }

   static {
      c();
      long var5 = c ^ 140723373084523L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[5];
      int var12 = 0;
      String var11 = "þ9lÔ\u001bò\u009aÚY2`\u0011Ê\u0018LS\f¸\u0000\n\u0082\u008f\u0092\u00994\u0086\t{Ú\u00ad\u0099\u001e\u0085ª°á`¸d\u009br'\bòôj>W\u0018F÷¢=\u009eàdèÕßÓ6¹\r3ÒX§\u0000OàÙQÖ \u009d3á¢ßæ^æï7\u0003±¿a+}\u001a\u000e\u0089e®\u001e\u0016\u000bèí\u0016¶Ì\n=\u0014";
      int var13 = "þ9lÔ\u001bò\u009aÚY2`\u0011Ê\u0018LS\f¸\u0000\n\u0082\u008f\u0092\u00994\u0086\t{Ú\u00ad\u0099\u001e\u0085ª°á`¸d\u009br'\bòôj>W\u0018F÷¢=\u009eàdèÕßÓ6¹\r3ÒX§\u0000OàÙQÖ \u009d3á¢ßæ^æï7\u0003±¿a+}\u001a\u000e\u0089e®\u001e\u0016\u000bèí\u0016¶Ì\n=\u0014"
         .length();
      char var10 = '0';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = c(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     d = var14;
                     k = new String[5];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 5876916106809422159L;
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
                     m = var30;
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

                  var11 = "4>\u0004Ö\u0094î1\u008cwi\u00adUê,e\u000bh\u0016\u0099!\u009fõþá\u009aÈþïÕ¾A<\u0090q¿×\u0082IU|9Æ\u0089\u0015\u0084\u0099ì£*áï´Ñ\n°ªX=±\u000eÐ\u009ai´W§ª\u001aý½\f\u00ad\u0007ì+u<s\u001b\u0086\\o9Jÿ\u0019Ï\u0091\u0001°ßWR</G>êëD\u008e\u0004öÆ¬KÔ_\u0086¾ßÞG\býe.z\" u.^(qìa\u0085Õ\u009cÖ¾\bîU$È\fgþe\n\u0097\u0088u";
                  var13 = "4>\u0004Ö\u0094î1\u008cwi\u00adUê,e\u000bh\u0016\u0099!\u009fõþá\u009aÈþïÕ¾A<\u0090q¿×\u0082IU|9Æ\u0089\u0015\u0084\u0099ì£*áï´Ñ\n°ªX=±\u000eÐ\u009ai´W§ª\u001aý½\f\u00ad\u0007ì+u<s\u001b\u0086\\o9Jÿ\u0019Ï\u0091\u0001°ßWR</G>êëD\u008e\u0004öÆ¬KÔ_\u0086¾ßÞG\býe.z\" u.^(qìa\u0085Õ\u009cÖ¾\bîU$È\fgþe\n\u0097\u0088u"
                     .length();
                  var10 = '8';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static Throwable b(Throwable var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8435;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E4830C", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         k[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E4830C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 61;
               case 2 -> 17;
               case 3 -> 60;
               case 4 -> 15;
               case 5 -> 22;
               case 6 -> 5;
               case 7 -> 37;
               case 8 -> 3;
               case 9 -> 18;
               case 10 -> 12;
               case 11 -> 45;
               case 12 -> 13;
               case 13 -> 33;
               case 14 -> 20;
               case 15 -> 59;
               case 16 -> 39;
               case 17 -> 24;
               case 18 -> 58;
               case 19 -> 47;
               case 20 -> 38;
               case 21 -> 44;
               case 22 -> 53;
               case 23 -> 51;
               case 24 -> 62;
               case 25 -> 42;
               case 26 -> 48;
               case 27 -> 40;
               case 28 -> 0;
               case 29 -> 19;
               case 30 -> 9;
               case 31 -> 32;
               case 32 -> 56;
               case 33 -> 21;
               case 34 -> 63;
               case 35 -> 29;
               case 36 -> 36;
               case 37 -> 55;
               case 38 -> 25;
               case 39 -> 30;
               case 40 -> 35;
               case 41 -> 57;
               case 42 -> 6;
               case 43 -> 31;
               case 44 -> 52;
               case 45 -> 7;
               case 46 -> 1;
               case 47 -> 4;
               case 48 -> 11;
               case 49 -> 23;
               case 50 -> 34;
               case 51 -> 27;
               case 52 -> 2;
               case 53 -> 14;
               case 54 -> 41;
               case 55 -> 28;
               case 56 -> 49;
               case 57 -> 54;
               case 58 -> 16;
               case 59 -> 43;
               case 60 -> 50;
               case 61 -> 46;
               case 62 -> 8;
               default -> 26;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      n[0] = "6\u001c\u001b{vW*\u0006\u0019'lC:\u0005R6hK<\u0000\b{mO)\u0002Rȉ";
      n[1] = "w\u00000s<\r{\b18u\u0005g\u00003s\u0011\u0011{\u0001\u00181>\u000fq\u0001)";
      n[2] = boolean.class;
      o[2] = "java/lang/Boolean";
      n[3] = "{7j!*\u0010g-h}0\u0004w.#l7\u0017qk~j,\u0011}+j!\u000b\u0000`1da?";
      n[4] = "6\u001e\u0015~y#=\u0011\u00041\u0003'.\u0010\u0014~5#9";
      n[5] = "cu\u0005\u0019\u001ey\u007fo\u0007E\u0004molLT\u0000eii\u0016\u0019\u0005a|kLÌ";
      n[6] = void.class;
      o[6] = "java/lang/Void";
      n[7] = "\u0002\u0004t\u001f80\u001e\u001evC\"$\u000e\u001d=R&,\b\u0018g\u001f+5\u0004Xp^$#\u0004\u0011=r%+\u000b\u001ftD8$\u0019\u001f|_";
      n[8] = int.class;
      o[8] = "java/lang/Integer";
      n[9] = "x,\u0018FJtf$\u0002\t,`a%#F\u0014";
      n[10] = "6g7$\u0018~=h&kyp6c\"1";
      n[11] = "Gp7t9R[j5(#FKi~9$UM,94?BZd19.T\u0006K\u0002?-BZg>9.FJn5";
      n[12] = "!:B\u0012g\u000b*5S]\u001a\u001392Z\u0014";
      n[13] = "0T6#?a.\\,l\\u*\u0011\u0005,ef#";
      n[14] = "5\u001cKIc\u0007)\u0006I\u0015y\u00139\u0005\u0002\u0004}\u001b?\u0000XIx\u001f*\u0002\u0002ɻ";
      n[15] = "^y?5eUBc=i\u007fAR`vxxRT%4tpGXe?5^l^l";
      n[16] = "E\u001aN\u0007\u0019\u00130:E\b\b\\Q4N\u0003\f\u0006%";
      n[17] = "GgF&C|[}DzYhK~\u000fk]`M{U&XdXy\u000fzTgLpS&Ĩ";
      n[18] = "H}K$\u000fxTgIx\u0015lDd\u0002i\u0011dBaX$Т";
      n[19] = "d\u007f\u0006\u0010\u0015Cxe\u0004L\u000fWhfO]\bDn#\rQ\u0000Qbc\u0006\u0010.zdj\u0006[\u0015";
      n[20] = "#\u0010\u0012:\u000bv/\u0018\u0013qB~3\u0010\u0011:&j/\u00110v\u0006|#\u000b";
      n[21] = "9=\u0005Auv'5\u001f\u000e\bf'";
      n[22] = "gW-\u0016G@{M/J]TkNd[ZGm\u000b9]G\\iI#BP\u001bAv/J\\TdL0YWYm";
      n[23] = "S\u0011:u#\"M\u0019 :D#\\\u0002-`b%";
      n[24] = "}&KO\u0018>q.J\u0004Q6m&HO5\"q'g\u0013\r0g";
      n[25] = "|\u0017|>N'\t7w1_hh9|:[2\u001c";
      n[26] = "R\n=\u000fb\u000fN\u0010?Sx\u001b^\u0013tB\u007f\bXV?Wu\u0014IV)Tr\t^\n3CuTn\r8Rs\bT\u001a?SR\u001bN\u001d";
      n[27] = "`u@^NRekQ8ς81tV\\F\u0001dpSA";
      n[28] = "\bm\u0006@\"qVc\u001fHFtT{3K\"fT\u0007ROyjR8WEy`9";
      n[29] = "h\"j)I(a:k&#74%VtLcgfk+]d+YftX8:82=\u001e\"Y";
      n[30] = "t\u0004W3\u0002wd\u0007\u0013.hӫ\u001f\u000b\u0002sV1\"T\u0013t\u001a\u000e/TVvW3pEQ:h";
      n[31] = "\"R~3`\u001ey\u001a(m\u0000śI\u00139nm\u001d9\u001a!obw";
      n[32] = "\bT[\"\u001c.\u0003\u0019Ll!5\u000bI7.\u0019?\\_GmM;g\u0019UiH\"\n\u0019^0P\\";
      n[33] = "b|\u0002a_%>y\u001e%19ij\u0015(j9s\u0016\u0002<V(u\u007f\u0012?Ho\u000f";
      n[34] = "\tYP\u000e\\N\nZS\b9P\u000b\u0012Am\u0006[Y\u0013VR\u0003QY\u0019=";
      n[35] = "JG,3`\u0003A\n;}]\u0010Y[:*!\u0016_6/x0\u0012@N,{3\u0014%";
      n[36] = "[\u0013@+#w^\rQM%\u001d\u000fWA.rvK^\u0001-O&\f\u001eSp$b\u0005^PM";
      n[37] = " .>U?>\"/2\u0017\u000fz#7b\u0000k`< \u0003Vb>?&<Sh>5M";
      n[38] = "\u0017=\u0002`3pB9\u0007}W\"M-\r~WuK{\rz:u@\"\u0015\u0004";
      n[39] = "@BdX*n\u001cGx\u001cDvAD\tP+$\u0013\u00174\u000f:#_(uX'$WX6\f#\u001f\u0011J2\t:r\u0011Ak\u0011D";
      n[40] = ">Zk\tSW;DzoԌ=-\u001exTEMnJ|o\u0006S3\u001fg\u0013^\r#T\u001b";
      n[41] = "D\u001dJ$/2\u0010T\f>L<\u0019Qk)\">\u000e@W/!\u0010\u0019\\1t#hJ\u0012\f+2o\u0006-";
      n[42] = "\u001b\u000ez_cZE\u0000cW\u0007_G\u0018RPv0\u0015\t.Ll\u000f\u0010\u0003.F\u0007";
      n[43] = "w;/;0Nt8,=UVq{\u00045%J\u00189,:lJdar*'6";
      n[44] = "\u0015;Ur\t\u0015\u00058K5s\u001d\u00043Hg\u000f\u001b\u0002^]5\u001e\u001f\u001d&^6\u001d\u0019x";
      n[45] = "\"'>Qj\u001af}-S\nѥ\u0019~;_3^e&eOx\"";
      n[46] = "Oi<?\u0017\u001a\u000b3/=wát091N^\bhg!\u0005\"";
      n[47] = "\u001cY7i z\u001e\u001apxXn\u001cZi\u0003h~N\u001e0>7oIR\u000fc'r\u0012Eqaau\u0011 3acx\u000bM3j:`u";
      n[48] = ";XA?:\u0014n\\D\"^@cY]*\u0005@y%J>9Q\u007fLZ='\u0016\u0005";
      n[49] = "~&\u0012N@.|eU_8(m%M^8uxd\u0014\u001b\u0005*icX$X:t8OZZ|s;*\u0018Z~~!G\u0018Q'f_";
      n[50] = ";}\u000e\u000b\u001b\u001a\u007frJ\u0015 έ\u0001+]\n\u0019\n}s\u0003\u001aRv";
      n[51] = "G8Lz\f~\u0012<Igh=\u0014 M`\u0005GF(\u0015o\u0003xC\"\u0015ehx\u0014z[uW}\u001ezQ\u001e";
      n[52] = "+^\u0001|A\u0014r^\u000fkx\u0000q\f\u000bv\u0002dz\u0003\u000ey\t\u0001dZ\u001fz";
      n[53] = "\u00140)6P8\u00161%t`k\u0017(yp\u0001n\u001e2fg`8\u0017lea_=\u001dlo\nYi\u0018jhv\u00017\b!\u0014";
      n[54] = ">dO~eez>\\|\u0005ƅ\u0005=Jp<!ye\u0014`w]9f\u001f{{09mFc\u0005";
      n[55] = "v\u00048O\rz#\u0000=Ri(/\u001f\"B\b%3:3Zi|%F/@Vy/F%+P-*@\"W\bs:\u000b^";
      n[56] = "\u0005\\%B5V\\\\+U\fB_\b,}vG_\u001b!Y}&\u0006_0T1X]\\\"\u0019";
      n[57] = "\r}jo\u0001L\bc{\tɨ&\u001e9y2\u0017V]m}\t";
      n[58] = "\u0010uEU2\"K=\u0013\u000bR\u0383{n\t\b3+\u00125A^m";
      n[59] = "tne\u0010%-s4`\u0012Y\u007f\u0015osUgl(0bR+S%0'Pfnz! \u001cY";
      n[60] = "*La\n'|\u007fHd\u0017C=iM\u0007Q.zeZ8T$zo18\u0003|4\u007f\u000e=\t|>\u0014\u000ejQ2.+\u000b`Q8E";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = j(751038532607512L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(751038532607512L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     n[var4] = var19;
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
               var23 = j(751038532607512L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 'q' && var8 != 222 && var8 != 198) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E4830C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
