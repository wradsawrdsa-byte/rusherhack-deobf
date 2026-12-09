package org.rusherhack.client.api.utils.registry;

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
import java.util.Map;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class ItemRegistry {
   public static final HashMap<String[], class_1792[]> WILD_CARDS;
   public static final Map<String, class_1792> ITEMS;
   private static final long a = C_D10D50.a(-4408710476429146165L, -9204387049701847326L, MethodHandles.lookup().lookupClass()).a(266901257750876L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[67];
   private static final String[] f = new String[67];

   public static class_1792[] findItems(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/registry/ItemRegistry.a J
      // 003: ldc2_w 97614953332696
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 251718001941629555
      // 00b: lload 1
      // 00c: invokedynamic ë (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 250850356574218444
      // 01a: lload 1
      // 01b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 5
      // 023: sipush 11868
      // 026: ldc2_w 8008208669886643600
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic k (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 244608619636433453
      // 033: lload 1
      // 034: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 3
      // 03a: ifnull 07b
      // 03d: ldc2_w 250581154982127683
      // 040: lload 1
      // 041: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifeq 08f
      // 049: goto 056
      // 04c: ldc2_w 251708363086478877
      // 04f: lload 1
      // 050: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: sipush 11619
      // 05b: ldc2_w 2275756468450950829
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic k (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 250335485797417495
      // 068: lload 1
      // 069: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: goto 07b
      // 071: ldc2_w 251708363086478877
      // 074: lload 1
      // 075: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: ldc2_w 250997419544870688
      // 07e: lload 1
      // 07f: invokedynamic È (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w 251913210902576852
      // 087: lload 1
      // 088: invokedynamic È (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: astore 5
      // 08f: new java/util/HashSet
      // 092: dup
      // 093: invokespecial java/util/HashSet.<init> ()V
      // 096: astore 4
      // 098: ldc2_w 250668674936721051
      // 09b: lload 1
      // 09c: invokedynamic Q (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w 251131596535185240
      // 0a4: lload 1
      // 0a5: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w 252080120120773838
      // 0ad: lload 1
      // 0ae: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 0
      // 0b4: aload 0
      // 0b5: ldc2_w 252045801919124332
      // 0b8: lload 1
      // 0b9: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 12e
      // 0c1: aload 0
      // 0c2: ldc2_w 251261000348592664
      // 0c5: lload 1
      // 0c6: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: checkcast java/util/Map$Entry
      // 0ce: dup
      // 0cf: astore 6
      // 0d1: ldc2_w 251922228428110256
      // 0d4: lload 1
      // 0d5: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: checkcast java/lang/String
      // 0dd: dup
      // 0de: astore 7
      // 0e0: aload 5
      // 0e2: ldc2_w 251028648180822789
      // 0e5: lload 1
      // 0e6: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 3
      // 0ec: ifnull 154
      // 0ef: aload 3
      // 0f0: ifnull 129
      // 0f3: goto 100
      // 0f6: ldc2_w 251708363086478877
      // 0f9: lload 1
      // 0fa: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ifeq 0b4
      // 103: goto 110
      // 106: ldc2_w 251708363086478877
      // 109: lload 1
      // 10a: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 4
      // 112: aload 6
      // 114: ldc2_w 251448850373667278
      // 117: lload 1
      // 118: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: checkcast net/minecraft/class_1792
      // 120: ldc2_w 249981487256471324
      // 123: lload 1
      // 124: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: pop
      // 12a: aload 3
      // 12b: ifnonnull 0b4
      // 12e: ldc2_w 250741455574737780
      // 131: lload 1
      // 132: invokedynamic Q (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w 250416333493442408
      // 13a: lload 1
      // 13b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w 252080120120773838
      // 143: lload 1
      // 144: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: astore 0
      // 14a: aload 0
      // 14b: ldc2_w 252045801919124332
      // 14e: lload 1
      // 14f: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ifeq 1ef
      // 157: aload 0
      // 158: ldc2_w 251261000348592664
      // 15b: lload 1
      // 15c: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: checkcast java/util/Map$Entry
      // 164: dup
      // 165: astore 6
      // 167: ldc2_w 251922228428110256
      // 16a: lload 1
      // 16b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: checkcast [Ljava/lang/String;
      // 173: dup
      // 174: astore 7
      // 176: arraylength
      // 177: istore 8
      // 179: bipush 2
      // 17a: bipush 5
      // 17b: iand
      // 17c: bipush 1
      // 17d: dup
      // 17e: pop2
      // 17f: dup
      // 180: istore 9
      // 182: iload 8
      // 184: if_icmpge 14a
      // 187: aload 7
      // 189: iload 9
      // 18b: aaload
      // 18c: astore 10
      // 18e: aload 5
      // 190: aload 10
      // 192: ldc2_w 251028648180822789
      // 195: lload 1
      // 196: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 3
      // 19c: ifnull 17f
      // 19f: aload 3
      // 1a0: ifnull 154
      // 1a3: aload 3
      // 1a4: ifnull 1ec
      // 1a7: ifeq 1e7
      // 1aa: goto 1b7
      // 1ad: ldc2_w 251708363086478877
      // 1b0: lload 1
      // 1b1: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: aload 4
      // 1b9: aload 6
      // 1bb: ldc2_w 251448850373667278
      // 1be: lload 1
      // 1bf: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: checkcast [Lnet/minecraft/class_1792;
      // 1c7: ldc2_w 250889317798893913
      // 1ca: lload 1
      // 1cb: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w 250200416851319768
      // 1d3: lload 1
      // 1d4: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: pop
      // 1da: goto 1e7
      // 1dd: ldc2_w 251708363086478877
      // 1e0: lload 1
      // 1e1: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: iinc 9 1
      // 1ea: iload 9
      // 1ec: goto 182
      // 1ef: aload 4
      // 1f1: bipush 3
      // 1f2: bipush 3
      // 1f3: ixor
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: anewarray 127
      // 1fa: bipush 1
      // 1fb: dup
      // 1fc: pop2
      // 1fd: ldc2_w 248509043213274782
      // 200: lload 1
      // 201: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: checkcast [Lnet/minecraft/class_1792;
      // 209: areturn
   }

   public static class_1792[] getItems(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/registry/ItemRegistry.a J
      // 003: ldc2_w 26684518855299
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5630916475340916520
      // 00b: lload 1
      // 00c: invokedynamic ë (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 5629626608382420375
      // 01a: lload 1
      // 01b: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 5
      // 023: sipush 15048
      // 026: ldc2_w 566416252901401692
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic k (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 5638021562750201718
      // 033: lload 1
      // 034: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 5629920340676683032
      // 03c: lload 1
      // 03d: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 3
      // 043: ifnull 096
      // 046: ifeq 082
      // 049: goto 056
      // 04c: ldc2_w 5631047573723280198
      // 04f: lload 1
      // 050: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: sipush 21836
      // 05b: ldc2_w 7684827671177415642
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic k (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 5630095810704904012
      // 068: lload 1
      // 069: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 5629772563243119227
      // 071: lload 1
      // 072: invokedynamic È (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 5631110560134804367
      // 07a: lload 1
      // 07b: invokedynamic È (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 5
      // 082: ldc2_w 5630006786295694272
      // 085: lload 1
      // 086: invokedynamic Q (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 5
      // 08d: ldc2_w 5631458056673049181
      // 090: lload 1
      // 091: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: aload 3
      // 097: ifnull 0bd
      // 09a: ifeq 0e3
      // 09d: goto 0aa
      // 0a0: ldc2_w 5631047573723280198
      // 0a3: lload 1
      // 0a4: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: bipush 4
      // 0ab: bipush 5
      // 0ac: ixor
      // 0ad: dup
      // 0ae: dup
      // 0af: pop2
      // 0b0: goto 0bd
      // 0b3: ldc2_w 5631047573723280198
      // 0b6: lload 1
      // 0b7: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: anewarray 127
      // 0c0: bipush 1
      // 0c1: dup
      // 0c2: pop2
      // 0c3: dup
      // 0c4: bipush 3
      // 0c5: bipush 2
      // 0c6: ishr
      // 0c7: bipush 1
      // 0c8: dup
      // 0c9: pop2
      // 0ca: ldc2_w 5630006786295694272
      // 0cd: lload 1
      // 0ce: invokedynamic Q (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 5
      // 0d5: ldc2_w 5631383777066340743
      // 0d8: lload 1
      // 0d9: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast net/minecraft/class_1792
      // 0e1: aastore
      // 0e2: areturn
      // 0e3: ldc2_w 5629939911238184495
      // 0e6: lload 1
      // 0e7: invokedynamic Q (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 5630318494853585459
      // 0ef: lload 1
      // 0f0: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w 5630855282103337365
      // 0f8: lload 1
      // 0f9: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 4
      // 100: aload 4
      // 102: ldc2_w 5630681309285113399
      // 105: lload 1
      // 106: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifeq 18d
      // 10e: aload 4
      // 110: ldc2_w 5631725011622799171
      // 113: lload 1
      // 114: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: checkcast java/util/Map$Entry
      // 11c: dup
      // 11d: astore 8
      // 11f: ldc2_w 5630697373238899947
      // 122: lload 1
      // 123: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: checkcast [Ljava/lang/String;
      // 12b: dup
      // 12c: astore 6
      // 12e: arraylength
      // 12f: istore 7
      // 131: bipush 2
      // 132: bipush 5
      // 133: iand
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: dup
      // 138: istore 0
      // 139: iload 7
      // 13b: if_icmpge 100
      // 13e: aload 6
      // 140: iload 0
      // 141: aaload
      // 142: astore 9
      // 144: aload 5
      // 146: aload 9
      // 148: ldc2_w 5631508043365137761
      // 14b: lload 1
      // 14c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 3
      // 152: ifnull 137
      // 155: aload 3
      // 156: ifnull 10b
      // 159: aload 3
      // 15a: ifnull 18a
      // 15d: ifeq 186
      // 160: goto 16d
      // 163: ldc2_w 5631047573723280198
      // 166: lload 1
      // 167: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 8
      // 16f: ldc2_w 5631210265126741141
      // 172: lload 1
      // 173: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: checkcast [Lnet/minecraft/class_1792;
      // 17b: areturn
      // 17c: ldc2_w 5631047573723280198
      // 17f: lload 1
      // 180: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/ItemRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: iinc 0 1
      // 189: iload 0
      // 18a: goto 139
      // 18d: bipush 0
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: anewarray 127
      // 194: bipush 1
      // 195: dup
      // 196: pop2
      // 197: areturn
   }

   static {
      long var9 = a ^ 126233551801219L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "1©q¥\u0002½þúÇB\u001f¶\u0012e\u0080!¤¯ÌQdÀ8¥\u0018~çú \u0093\u00ad\u0081¯¾\u009bA\u0097D±|i\u0098²\u008cUÂwùí";
      int var6 = "1©q¥\u0002½þúÇB\u001f¶\u0012e\u0080!¤¯ÌQdÀ8¥\u0018~çú \u0093\u00ad\u0081¯¾\u009bA\u0097D±|i\u0098²\u008cUÂwùí".length();
      char var3 = 24;
      int var14 = -1;

      label37:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new String[4];
                     ITEMS = new HashMap<>();
                     WILD_CARDS = new HashMap<>();

                     Iterator var11;
                     for (Iterator var17 = var11 = b<"È">(b<"Q">(-5250822914813724217L, var9), -5250387858686391061L, var9);
                        b<"È">(var17, -5249974119887722697L, var9);
                        var17 = var11
                     ) {
                        class_1792 var12 = (class_1792)b<"È">(var11, -5249083334458188221L, var9);
                        b<"È">(
                           b<"Q">(-5250731126540567872L, var9),
                           b<"È">(b<"È">(b<"Q">(-5250822914813724217L, var9), var12, -5249465912159393424L, var9), -5249624679119801493L, var9),
                           var12,
                           -5250236401710878449L,
                           var9
                        );
                     }

                     b<"È">(b<"Q">(-5249849653774303748L, var9), (BiConsumer<String[], class_2248[]>)(var0x, var1x) -> {
                        long var2 = a ^ 122800425591827L;
                        String var10000x = b<"ë">(-2831216774355250760L, var2);
                        ArrayList var5x = new ArrayList();
                        String var4x = var10000x;
                        class_2248[] var11x;
                        int var7x = (var11x = var1x).length;
                        int var12x = 2 & 5;
                        boolean var10002x = true;
                        int var10 = var12x;

                        while (true) {
                           if (var12x >= var7x) {
                              HashMap var13 = b<"Q">(-2832228230757353281L, var2);
                              int var10003x = 3 & 4;
                              boolean var10005 = true;
                              class_1792[] var14x = new class_1792[var10003x];
                              var10005 = true;
                              b<"È">(var13, var0x, (class_1792[])b<"È">(var5x, var14x, -2833256630894122644L, var2), -2833150857986053002L, var2);
                              break;
                           }

                           class_2248 var8x = var11x[var10];

                           try {
                              var10++;
                              b<"È">(var5x, b<"È">(var8x, -2832188631879261757L, var2), -2831778101880983361L, var2);
                              if (var4x == null) {
                                 break;
                              }

                              var12x = var10;
                           } catch (class_151 var9x) {
                              throw b<"ë">(var9x, -2831347976320621098L, var2);
                           }
                        }
                     }, -5249003733208103243L, var9);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label37;
                  }

                  var4 = "ÎøØÏ.ù\u0083\u001fNt\u0017°Cö\u0097u³µzÞ\u0016\u0017%u\u009e\u009eòKI0\u0087£ \u0001WËfoô6Ät\u0088\u0001§\u0097Ë\u0095ã>¿µ?\u008c~òM÷Æ\u001btu8¹\u000e";
                  var6 = "ÎøØÏ.ù\u0083\u001fNt\u0017°Cö\u0097u³µzÞ\u0016\u0017%u\u009e\u009eòKI0\u0087£ \u0001WËfoô6Ät\u0088\u0001§\u0097Ë\u0095ã>¿µ?\u008c~òM÷Æ\u001btu8¹\u000e"
                     .length();
                  var3 = ' ';
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
            var10001 = 0;
         }
      }
   }

   public static String getID(class_1792 var0) {
      long var1 = a ^ 96327290200799L;
      return b<"È">(b<"È">(b<"Q">(2197036669765570715L, var1), var0, 2196071909431312428L, var1), 2195983655641881143L, var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20664;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/ItemRegistry", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/utils/registry/ItemRegistry" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 24;
               case 1 -> 28;
               case 2 -> 17;
               case 3 -> 35;
               case 4 -> 3;
               case 5 -> 20;
               case 6 -> 23;
               case 7 -> 39;
               case 8 -> 36;
               case 9 -> 30;
               case 10 -> 55;
               case 11 -> 33;
               case 12 -> 25;
               case 13 -> 53;
               case 14 -> 9;
               case 15 -> 46;
               case 16 -> 29;
               case 17 -> 56;
               case 18 -> 42;
               case 19 -> 54;
               case 20 -> 15;
               case 21 -> 43;
               case 22 -> 13;
               case 23 -> 19;
               case 24 -> 31;
               case 25 -> 26;
               case 26 -> 40;
               case 27 -> 21;
               case 28 -> 44;
               case 29 -> 47;
               case 30 -> 34;
               case 31 -> 4;
               case 32 -> 38;
               case 33 -> 7;
               case 34 -> 6;
               case 35 -> 61;
               case 36 -> 41;
               case 37 -> 10;
               case 38 -> 5;
               case 39 -> 2;
               case 40 -> 51;
               case 41 -> 52;
               case 42 -> 18;
               case 43 -> 62;
               case 44 -> 16;
               case 45 -> 0;
               case 46 -> 32;
               case 47 -> 49;
               case 48 -> 14;
               case 49 -> 48;
               case 50 -> 1;
               case 51 -> 27;
               case 52 -> 63;
               case 53 -> 12;
               case 54 -> 57;
               case 55 -> 50;
               case 56 -> 58;
               case 57 -> 11;
               case 58 -> 8;
               case 59 -> 22;
               case 60 -> 59;
               case 61 -> 60;
               case 62 -> 45;
               default -> 37;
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
      e[0] = "@\n\u007fX17^\u0002e\u0017W#Y\u0003Z\\k";
      e[1] = "-MyD{\u001fXmrKjP9cy@n\nM";
      e[2] = "\u001ag%=g'oG.2vh\u000eI%9r2z";
      e[3] = "\u0004\u000fb9bR\u001a\u0007xv\u0004F\u001d\u0006Y9<";
      e[4] = "k/\u0013\u0017\u000b\u0014u'\tXv\u0004u";
      e[5] = "~n\u0017C'\u0016ua\u0006\fF\u0018~j\u0002V";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "J\u00102\u00070tT\u0018(HS`PU\u0001\bjsY";
      e[8] = "'g\u001f})\u001a9o\u00052J\u000e=";
      e[9] = "ErO\f%-[zUCH7C\u007f\\\u000e\u007f1@}";
      e[10] = "\u001c[u$F\u0013\u0002Sok!\u0012\u0013Hb1\u0007\u0014";
      e[11] = "\rw,A>Z\u0006x=\u000eCB\u0015\u007f4G";
      e[12] = "-I\u0012'-[3A\bhB\\5I\u001d5";
      e[13] = "K&|4\u001c!>\u0006w;\rn_\b|0\t4+";
      e[14] = "\bYtM\u007fk\u0016Qn\u0002\u001dw\u0011L";
      e[15] = int.class;
      f[15] = "java/lang/Integer";
      e[16] = "q\u0002\u007fjV\u001bz\rn%;\u001fz\u0011Zn\t\u0002~\rjn";
      e[17] = "=_kIR'!Ei\u0015H31F\"\u0004L;7CxIA\";\u0003y\u0013I>!\u0003~\u0002G;!Y~\u001e\u000e\u001b&Ha5E5;^x\u0015Y";
      e[18] = "]^\"<\u000e~]^5`\u0002qG\u00155~\u0002d@dg'R";
      e[19] = "L\u0005\u0016;\u0018sP\u001f\u0014g\u0002g@\u001c_v\u0006oF\u0019\u0005;\u000bvJY\u0004a\u0003jPY\u0003p\roP\u0003\u0003lDDO\u0018\u0012~8cD\u001e\u0002a\u0018\u007f";
      e[20] = "\u0003@\u001bD%\t\u001fZ\u0019\u0018?\u001d\u000fYR\t;\u0015\t\\\bD6\f\u0005\u001c\t\u001e>\u0010\u001f\u001c\u0013\b=\u0019\u000fF\u000fD\u0004\u001f\u001e]\u0010\u00065\u001d\u001e";
      e[21] = "\u0006}\u0014r2\u0001\u001ag\u0016.(\u0015\nd]?,\u001d\fa\u0007r!\u0004\u0000!\u00159!\u0000\u001c}\u0016r#\u001b\u0004b\u00122$Z\b}\u0014r\u0010\u0018\bv\u0016.\u0012\u0011\u000fj\u00019.\u0017\f";
      e[22] = "1\u0006GZ7j1\u0006P\u0006;e+MP\u0018;p,<\u0004Mh1";
      e[23] = "RYO?<aRYXc0nH\u0012X}0{Oc\t(g8";
      e[24] = "X]MkL&X]Z7@)B\u0016Z)@<Eg\u000e|\u0013|";
      e[25] = "t\u001cuCszt\u001cb\u001f\u007funWb\u0001\u007f`i&3_*+";
      e[26] = "\rs\u001dn\u000b \rs\n2\u0007/\u00178\n,\u0007:\u0010IXw_{";
      e[27] = "8o\u0003j(BMO\be9\r,A\u0003n=WX";
      e[28] = "\u007f*^{#t\n\nUt2;k\u0004^\u007f6a\u001f";
      e[29] = "\u0016V1:\tE\b^+uAE\u0012T32H^Ru.\u0018H^\u000fB*>U";
      e[30] = void.class;
      f[30] = "java/lang/Void";
      e[31] = "\u0011\u001d\\Hr\rJ\u001f\u0005(g\fc\u001aDAjkH\u0019\u000eZq\u0006K\u001fUC\u001b\tSPLBv\nU\u000bU(";
      e[32] = "\u0016+?ZP:\u001d#d\\(/\u0015.n_D\u001dAj4\u0002\u0011JC7gGOz\u000774\b(%\u0018,cS\u0016%\u0002*`8";
      e[33] = "SIQd}^\u0003RSo@I\u0003Ts\u007f$[\u0003(\u0016s)Y\t\u0018Rsz\u0016n";
      e[34] = "C+y2MsCbi6?!\u0019=h5^,\u0005\u0018y-?q\u001b2k;\u000f5\u001ba$\\\u0003(N *6Uv\u0000;\u0014";
      e[35] = "9\u001eTchM9WDg\u001a\u001bi\u001296\u007f\u001d{\t\tr\u007fN4n\u0002hs\u000bc^Fh D\u0004";
      e[36] = "\u000eBY\u0019\u0015\u0015\u000e\u000bI\u001dgAUNN\u0006<AO2\u000fN\tLN\n\r\t\u0001G3";
      e[37] = "\b\u000etd[JBMz66BAN|kMnWUru[dQHx\u000f\u0006\u0012YXxjLQW\n\u00153T\u001fC\r\u007fe\nQX3";
      e[38] = "l\u001f\t\u0019pO*\u0011\u001fD\u0017T>\u0006\u001b ,W:\t\u0000\u0010hWiFg";
      e[39] = "Ic\nA7bLcJFSu\u0014%=A8{s<\u001aNl}\u000b:\u0010Yh\u001b\u0017o\r\u0011,vM:\u000f\u0013S";
      e[40] = "$d\u007f\u0002QDt\u007f}\tlSty@\u001d\u001d<\"`j\u000f\u000b\ff`9@l";
      e[41] = "\u0004P\u000fe\u0011\u0002B^\u00198v\u001fRB'1\u0006\u0003;\u0005\u0003l\rAQS]\"\u0016\u007f";
      e[42] = "\u001aHCyo\u0006\u0018\u000fKr\u0012_]\u001cWpnY[q\u0012p|\u0007F\fT~jZ!";
      e[43] = "\u0003+^eg \u0011\u007fQ7\u0005\u001d._s\tN\u000b5Wd^?~\u0015r[':~Uu";
      e[44] = "^\u001eC\fu\u0007\tF\u0016SMR5\u001b\u0015C+\u0004S\rCL#;YNR[r]O\u0018]SM";
      e[45] = "\u0018l\u0011\u0007\u001f\u0003\n8\u001eU}?tlM]\u0016\f\u0011&\u000eSDa";
      e[46] = "|#Z5ks|9\\6\u0000(~?D?l\u001a*y\u0014c:M#~E3m(i=Ka\u0000";
      e[47] = "U9=\r%\u000b\u001fz3_H\u0015\u0018n'\u001a2\u000f\u0003k\\\u000f7\u0012Yh1]y\u0016\u000b\u0004l[)\u0005\ba&\u0018'We";
      e[48] = "\u000fPFQN}\u0000\u0000\u0014J5%\u0002MLLY\u0017_\n\u001c\u001a5!T]]\u0017\u000b2\u000f\t\u0014+";
      e[49] = "~:\b\u000f/\u0006wd\u000bU_\u0013\u00130R_4Rvz\u0011Qf?#=\u000eU2Zi~\u0000\u0007_";
      e[50] = "P7<\u001c\u0019\u001bU7|\u001b}\u000f\fw<\u0004&\u000f\u0016\u000b}L\u0013\u0002\u00173\u007f\u000b\u001b\tj";
      e[51] = "7\u000eo\u0003\u0019O<\u00064\u0005a^%\u001a$\b\u001dX#wa\b\u000f\u0006>\n'\u0006\u0019[Y";
      e[52] = "B\u007f\u0003\u001a\u0015;\u0019}Zz\u00151\u0015\u0002Z\u001f\u0015\"\u001e2\u001e\u001fFmy>\u0003J\u0007c\u0013h]\u0004\u001c]";
      e[53] = "\b\u001d=H\u0018F\bT-Lj\u0007H\u0011P\u001d\u000f\u0016J\n`Y\u000fE\u0005mkC\u0003\u0000R]/CPO5V5O\u0015\u0018\u0005\u00125\u001cZ\u007f";
      e[54] = "\u000eL\u0000/&'CL\u0011}\u00171SXjzr1@SZ>rb\u000f4V#'#\u0001^\u0000}i8?";
      e[55] = "j[eKHK1Y<+HA=ocO!\u00131K>\u0017BBiBi+\u001dOa]9AK\u0011/F\u0007";
      e[56] = "Lj\u0012\u0005+]\u0006)\u001cWFD\u001b\u0013\u0014\u0011+B7>\b\u0003F\bA6\u0018\u0003#B\u00028Jn";
      e[57] = "\u0005\u007f7\u001bDrPw5_)xO\u0003k[U\u0011V>:RC|U8aK) L-d\u0011VmL<6 ";
      e[58] = "Myz<\r(\u0007:tn`)\u0010\"t+\u0000M\u0014;gk\f Fuc9`";
      e[59] = ">\u000f:[KStL4\t&]iT'YGPu21RAJ>^ JB_\u000e\u000e9\u0000]\bdXgNF6";
      e[60] = "\u001b,3=DlQo=o)rWx(*RVJm2V\u00194Jz?3SwD(RjK9P/8<\u0015wK\u0011";
      e[61] = "K\u000fw~\u0002\bN^ekf\\JYpj1\u000e\u0012\r+6f\\R\u0005v~\u0016WZ^p";
      e[62] = "}SN}$S*\u000b\u001b\"\u001c.Jwd\u0017\u001cRfWO>%R/GK";
      e[63] = "\u00056\u0010f7|RnE9\u000f\u001f/\u001b3\u0000D\t4\u0013$W5|\u00146\u001b.0|T1";
      e[64] = "P\u001d\u0000CqQV\u0018\b]\u0017\u0011=W\\F|PX\u001d\u001fH.=\rZ\u0000LzXG\u0019\u000e\u001e\u0017";
      e[65] = "T+PYf9\u0019+A\u000bW:\u0002\u001a@M>7e1C\u0007%,\b2E\\<F\u0007*\nE=+\u0004,Q\\W";
      e[66] = "K$c\u000f\u000b7N$#\bo6\fd\u0019]\n'\u000e\u007f)\u0019\ntA\u0018\"\u0003\u00061\u0016(f\u0003U~q#|\u000f\u0010)Ag|\\_N";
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
               var12 = b(367599052791728L, 0L);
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
               var23 = b(367599052791728L, 0L);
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
               var23 = b(367599052791728L, 0L);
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
         if (var8 != 'J' && var8 != 'f' && var8 != 'Q' && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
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
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/registry/ItemRegistry" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
