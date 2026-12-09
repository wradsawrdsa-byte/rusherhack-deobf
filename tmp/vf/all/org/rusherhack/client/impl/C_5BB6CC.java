package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_5BB6CC {
   private final HashSet<C_86EDD6> ј;
   private final HashSet<C_86EDD6> б;
   private static final File ʐ;
   private final HashSet<C_86EDD6> ǰ;
   public static final boolean Ԥ;
   private final HashMap<IPlugin, C_86EDD6> H;
   private static final long a = C_D10D50.a(-2788768709290949207L, -2886102193629264979L, MethodHandles.lookup().lookupClass()).a(142445980280620L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[132];
   private static final String[] f = new String[132];

   public static C_86EDD6 ʕ(JsonObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5BB6CC.a J
      // 003: ldc2_w 36630139289614
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 1236830240178782273
      // 00b: lload 1
      // 00c: invokedynamic ¥ (JJ)I bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: dup
      // 018: sipush 10958
      // 01b: ldc2_w 8313086082549721020
      // 01e: lload 1
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc "Plugin-Class"
      // 024: ldc2_w 1237080514163598919
      // 027: lload 1
      // 028: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ldc2_w 1232938023500742184
      // 030: lload 1
      // 031: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ldc2_w 1236443695877961859
      // 039: lload 1
      // 03a: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 0
      // 040: new org/rusherhack/client/impl/C_86EDD6
      // 043: dup
      // 044: aload 0
      // 045: invokespecial org/rusherhack/client/impl/C_86EDD6.<init> (Ljava/lang/String;)V
      // 048: astore 0
      // 049: sipush 129
      // 04c: ldc2_w 8429104694190968290
      // 04f: lload 1
      // 050: lxor
      // 051: pop2
      // 052: pop
      // 053: ldc "Jfib"
      // 055: ldc2_w 1236567683834232514
      // 058: lload 1
      // 059: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w 1232886548483829965
      // 061: lload 1
      // 062: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: iload 3
      // 068: ifeq 0db
      // 06b: ifeq 0bb
      // 06e: goto 07b
      // 071: ldc2_w 1234796329810758704
      // 074: lload 1
      // 075: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 0
      // 07c: aload 4
      // 07e: sipush 169
      // 081: ldc2_w 7769827157986250214
      // 084: lload 1
      // 085: lxor
      // 086: pop2
      // 087: pop
      // 088: ldc "zHYL"
      // 08a: ldc2_w 1237080514163598919
      // 08d: lload 1
      // 08e: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w 1232938023500742184
      // 096: lload 1
      // 097: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w 1236443695877961859
      // 09f: lload 1
      // 0a0: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w 1239200013079629582
      // 0a8: lload 1
      // 0a9: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0bb
      // 0b1: ldc2_w 1234796329810758704
      // 0b4: lload 1
      // 0b5: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 4
      // 0bd: sipush 19155
      // 0c0: ldc2_w 2845440625466558389
      // 0c3: lload 1
      // 0c4: lxor
      // 0c5: pop2
      // 0c6: pop
      // 0c7: ldc "Qauwnki"
      // 0c9: ldc2_w 1236567683834232514
      // 0cc: lload 1
      // 0cd: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w 1232886548483829965
      // 0d5: lload 1
      // 0d6: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iload 3
      // 0dc: ifeq 14f
      // 0df: ifeq 12f
      // 0e2: goto 0ef
      // 0e5: ldc2_w 1234796329810758704
      // 0e8: lload 1
      // 0e9: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 0
      // 0f0: aload 4
      // 0f2: sipush 27583
      // 0f5: ldc2_w 3890464732091147983
      // 0f8: lload 1
      // 0f9: lxor
      // 0fa: pop2
      // 0fb: pop
      // 0fc: ldc "Version"
      // 0fe: ldc2_w 1237080514163598919
      // 101: lload 1
      // 102: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w 1232938023500742184
      // 10a: lload 1
      // 10b: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w 1236443695877961859
      // 113: lload 1
      // 114: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w 1239096406884253300
      // 11c: lload 1
      // 11d: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: goto 12f
      // 125: ldc2_w 1234796329810758704
      // 128: lload 1
      // 129: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: aload 4
      // 131: sipush 27667
      // 134: ldc2_w 8774890786531172722
      // 137: lload 1
      // 138: lxor
      // 139: pop2
      // 13a: pop
      // 13b: ldc "Catgumwpnki"
      // 13d: ldc2_w 1236567683834232514
      // 140: lload 1
      // 141: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: ldc2_w 1232886548483829965
      // 149: lload 1
      // 14a: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: iload 3
      // 150: ifeq 1c3
      // 153: ifeq 1a3
      // 156: goto 163
      // 159: ldc2_w 1234796329810758704
      // 15c: lload 1
      // 15d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 0
      // 164: aload 4
      // 166: sipush 7766
      // 169: ldc2_w 5617694577186968369
      // 16c: lload 1
      // 16d: lxor
      // 16e: pop2
      // 16f: pop
      // 170: ldc "mQZW[]Y@@[G"
      // 172: ldc2_w 1237080514163598919
      // 175: lload 1
      // 176: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w 1232938023500742184
      // 17e: lload 1
      // 17f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w 1236443695877961859
      // 187: lload 1
      // 188: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ldc2_w 1235891837955619525
      // 190: lload 1
      // 191: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 1a3
      // 199: ldc2_w 1234796329810758704
      // 19c: lload 1
      // 19d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: aload 4
      // 1a5: sipush 21509
      // 1a8: ldc2_w 5717577245778041193
      // 1ab: lload 1
      // 1ac: lxor
      // 1ad: pop2
      // 1ae: pop
      // 1af: ldc "RVK"
      // 1b1: ldc2_w 1236567683834232514
      // 1b4: lload 1
      // 1b5: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w 1232886548483829965
      // 1bd: lload 1
      // 1be: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: iload 3
      // 1c4: ifeq 237
      // 1c7: ifeq 217
      // 1ca: goto 1d7
      // 1cd: ldc2_w 1234796329810758704
      // 1d0: lload 1
      // 1d1: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: aload 0
      // 1d8: aload 4
      // 1da: sipush 13916
      // 1dd: ldc2_w 3515319087325952811
      // 1e0: lload 1
      // 1e1: lxor
      // 1e2: pop2
      // 1e3: pop
      // 1e4: ldc "|fe"
      // 1e6: ldc2_w 1237080514163598919
      // 1e9: lload 1
      // 1ea: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w 1232938023500742184
      // 1f2: lload 1
      // 1f3: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w 1236443695877961859
      // 1fb: lload 1
      // 1fc: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w 1236263287654959892
      // 204: lload 1
      // 205: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: goto 217
      // 20d: ldc2_w 1234796329810758704
      // 210: lload 1
      // 211: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: aload 4
      // 219: sipush 9758
      // 21c: ldc2_w 8675155728494963565
      // 21f: lload 1
      // 220: lxor
      // 221: pop2
      // 222: pop
      // 223: ldc "Fqslhvt"
      // 225: ldc2_w 1236567683834232514
      // 228: lload 1
      // 229: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w 1232886548483829965
      // 231: lload 1
      // 232: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: iload 3
      // 238: ifeq 2b9
      // 23b: ifeq 299
      // 23e: goto 24b
      // 241: ldc2_w 1234796329810758704
      // 244: lload 1
      // 245: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 0
      // 24c: ldc2_w 1237493091322017939
      // 24f: lload 1
      // 250: invokedynamic k (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: aload 4
      // 257: sipush 21678
      // 25a: ldc2_w 8320451280210909644
      // 25d: lload 1
      // 25e: lxor
      // 25f: pop2
      // 260: pop
      // 261: ldc "hA]\\FFZ"
      // 263: ldc2_w 1237080514163598919
      // 266: lload 1
      // 267: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: ldc2_w 1238462795210894989
      // 26f: lload 1
      // 270: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc [Ljava/lang/String;
      // 277: ldc2_w 1235789425066219965
      // 27a: lload 1
      // 27b: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: checkcast [Ljava/lang/String;
      // 283: ldc2_w 1234289211898351111
      // 286: lload 1
      // 287: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: goto 299
      // 28f: ldc2_w 1234796329810758704
      // 292: lload 1
      // 293: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: athrow
      // 299: aload 4
      // 29b: sipush 1017
      // 29e: ldc2_w 8977255383426764435
      // 2a1: lload 1
      // 2a2: lxor
      // 2a3: pop2
      // 2a4: pop
      // 2a5: ldc "Injbgueap*Rbvtmhjt"
      // 2a7: ldc2_w 1236567683834232514
      // 2aa: lload 1
      // 2ab: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ldc2_w 1232886548483829965
      // 2b3: lload 1
      // 2b4: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: iload 3
      // 2ba: ifeq 33b
      // 2bd: ifeq 31b
      // 2c0: goto 2cd
      // 2c3: ldc2_w 1234796329810758704
      // 2c6: lload 1
      // 2c7: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: athrow
      // 2cd: aload 0
      // 2ce: ldc2_w 1237493091322017939
      // 2d1: lload 1
      // 2d2: invokedynamic k (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: aload 4
      // 2d9: sipush 28635
      // 2dc: ldc2_w 5295096807501750935
      // 2df: lload 1
      // 2e0: lxor
      // 2e1: pop2
      // 2e2: pop
      // 2e3: ldc "Minecraft-Versions"
      // 2e5: ldc2_w 1237080514163598919
      // 2e8: lload 1
      // 2e9: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: ldc2_w 1238462795210894989
      // 2f1: lload 1
      // 2f2: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ldc [Ljava/lang/String;
      // 2f9: ldc2_w 1235789425066219965
      // 2fc: lload 1
      // 2fd: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: checkcast [Ljava/lang/String;
      // 305: ldc2_w 1233067289572598422
      // 308: lload 1
      // 309: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: goto 31b
      // 311: ldc2_w 1234796329810758704
      // 314: lload 1
      // 315: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: athrow
      // 31b: aload 4
      // 31d: sipush 21977
      // 320: ldc2_w 2650997433871358125
      // 323: lload 1
      // 324: lxor
      // 325: pop2
      // 326: pop
      // 327: ldc "Mixin-Configs"
      // 329: ldc2_w 1236567683834232514
      // 32c: lload 1
      // 32d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: ldc2_w 1232886548483829965
      // 335: lload 1
      // 336: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: iload 3
      // 33c: ifeq 3bd
      // 33f: ifeq 39d
      // 342: goto 34f
      // 345: ldc2_w 1234796329810758704
      // 348: lload 1
      // 349: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: athrow
      // 34f: aload 0
      // 350: ldc2_w 1237493091322017939
      // 353: lload 1
      // 354: invokedynamic k (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: aload 4
      // 35b: sipush 835
      // 35e: ldc2_w 55790727466356277
      // 361: lload 1
      // 362: lxor
      // 363: pop2
      // 364: pop
      // 365: ldc "Mixin-Configs"
      // 367: ldc2_w 1237080514163598919
      // 36a: lload 1
      // 36b: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: ldc2_w 1238462795210894989
      // 373: lload 1
      // 374: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: ldc [Ljava/lang/String;
      // 37b: ldc2_w 1235789425066219965
      // 37e: lload 1
      // 37f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: checkcast [Ljava/lang/String;
      // 387: ldc2_w 1235831472126685821
      // 38a: lload 1
      // 38b: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: goto 39d
      // 393: ldc2_w 1234796329810758704
      // 396: lload 1
      // 397: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: athrow
      // 39d: aload 4
      // 39f: sipush 2975
      // 3a2: ldc2_w 8936074908909799142
      // 3a5: lload 1
      // 3a6: lxor
      // 3a7: pop2
      // 3a8: pop
      // 3a9: ldc "Fgdatw*Sn`bjbvt"
      // 3ab: ldc2_w 1236567683834232514
      // 3ae: lload 1
      // 3af: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: ldc2_w 1232886548483829965
      // 3b7: lload 1
      // 3b8: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: ifeq 40e
      // 3c0: aload 0
      // 3c1: ldc2_w 1237493091322017939
      // 3c4: lload 1
      // 3c5: invokedynamic k (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: aload 4
      // 3cc: sipush 32262
      // 3cf: ldc2_w 5407604352472675196
      // 3d2: lload 1
      // 3d3: lxor
      // 3d4: pop2
      // 3d5: pop
      // 3d6: ldc "Access-Wideners"
      // 3d8: ldc2_w 1237080514163598919
      // 3db: lload 1
      // 3dc: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: ldc2_w 1238462795210894989
      // 3e4: lload 1
      // 3e5: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: ldc [Ljava/lang/String;
      // 3ec: ldc2_w 1235789425066219965
      // 3ef: lload 1
      // 3f0: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: checkcast [Ljava/lang/String;
      // 3f8: ldc2_w 1233090978607714971
      // 3fb: lload 1
      // 3fc: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: goto 40e
      // 404: ldc2_w 1234796329810758704
      // 407: lload 1
      // 408: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: athrow
      // 40e: aload 0
      // 40f: areturn
   }

   public Collection<C_86EDD6> Ř() {
      long var1 = a ^ 77299864098027L;
      return b<"h">(this, 416674068617850786L, var1);
   }

   public Collection<C_86EDD6> Տ() {
      long var1 = a ^ 4901984363159L;
      return b<"h">(this, -5496876360537594783L, var1);
   }

   public Collection<C_86EDD6> ƣ() {
      long var1 = a ^ 8175270821028L;
      return b<"h">(this, 3285688352594953775L, var1);
   }

   public HashMap<IPlugin, C_86EDD6> Ņ() {
      long var1 = a ^ 2765799825992L;
      return b<"h">(this, -905246101428278605L, var1);
   }

   private boolean ʥ(File var1) {
      long var2 = a ^ 26281852073795L;
      String var10000 = b<"Ù">(var1, 2774211709870147937L, var2);
      short var10001 = 14235;
      long var10002 = 3037393200017280426L ^ var2;
      return b<"Ù">(var10000, b<"¥">("*meu", 2766368464186542479L, var2), 2773920689970743015L, var2);
   }

   @Subscribe
   public void Ո(EventRusherHack$Unload param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5BB6CC.a J
      // 03: ldc2_w 52033665988113
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6396254252790860030
      // 0b: lload 2
      // 0c: invokedynamic ¥ (JJ)I bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -6397707798114320662
      // 1b: lload 2
      // 1c: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w -6398955250413015296
      // 24: lload 2
      // 25: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w -6397019091346746708
      // 2d: lload 2
      // 2e: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: dup
      // 34: astore 0
      // 35: ldc2_w -6396587256055894707
      // 38: lload 2
      // 39: invokedynamic Ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ifeq 77
      // 41: aload 0
      // 42: ldc2_w -6396450422237688433
      // 45: lload 2
      // 46: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: checkcast org/rusherhack/client/api/plugin/IPlugin
      // 4e: ldc2_w -6395137448685451760
      // 51: lload 2
      // 52: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: iload 4
      // 59: ifne 9d
      // 5c: goto 69
      // 5f: ldc2_w -6395693405278684625
      // 62: lload 2
      // 63: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: goto 35
      // 6d: ldc2_w -6395693405278684625
      // 70: lload 2
      // 71: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 1
      // 78: dup
      // 79: ldc2_w -6397707798114320662
      // 7c: lload 2
      // 7d: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w -6398770595966026248
      // 85: lload 2
      // 86: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ldc2_w -6398986401739125416
      // 8e: lload 2
      // 8f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashSet; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ldc2_w -6395754369738359136
      // 97: lload 2
      // 98: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: return
   }

   public static C_86EDD6 Ы(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5BB6CC.a J
      // 003: ldc2_w 114033068598027
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 3616210636468020036
      // 00e: lload 1
      // 00f: invokedynamic ¥ (JJ)I bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new java/util/zip/ZipFile
      // 017: dup
      // 018: aload 6
      // 01a: invokespecial java/util/zip/ZipFile.<init> (Ljava/io/File;)V
      // 01d: astore 7
      // 01f: istore 3
      // 020: aload 7
      // 022: sipush 21673
      // 025: ldc2_w 355428651570461405
      // 028: lload 1
      // 029: lxor
      // 02a: pop2
      // 02b: pop
      // 02c: ldc_w "rusherhack-plugin.json"
      // 02f: ldc2_w 3616312206338835778
      // 032: lload 1
      // 033: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w 3614976602621443856
      // 03b: lload 1
      // 03c: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/zip/ZipEntry; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: dup
      // 042: astore 5
      // 044: ifnonnull 06f
      // 047: new java/lang/Exception
      // 04a: dup
      // 04b: sipush 11306
      // 04e: ldc2_w 5139433141431108178
      // 051: lload 1
      // 052: lxor
      // 053: pop2
      // 054: pop
      // 055: ldc_w "Whrcnj'ibpf`fpf$iks$akrjc"
      // 058: ldc2_w 3615384616305794503
      // 05b: lload 1
      // 05c: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: invokespecial java/lang/Exception.<init> (Ljava/lang/String;)V
      // 064: athrow
      // 065: ldc2_w 3614040151776866101
      // 068: lload 1
      // 069: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 7
      // 071: aload 5
      // 073: ldc2_w 3615308834721450482
      // 076: lload 1
      // 077: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: astore 0
      // 07d: new com/google/gson/stream/JsonReader
      // 080: dup
      // 081: new java/io/InputStreamReader
      // 084: dup
      // 085: aload 0
      // 086: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
      // 089: invokespecial com/google/gson/stream/JsonReader.<init> (Ljava/io/Reader;)V
      // 08c: astore 4
      // 08e: ldc2_w 3614476860966345622
      // 091: lload 1
      // 092: invokedynamic k (JJ)Lcom/google/gson/Gson; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 4
      // 099: ldc com/google/gson/JsonObject
      // 09b: ldc2_w 3616148353520026544
      // 09e: lload 1
      // 09f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: checkcast com/google/gson/JsonObject
      // 0a7: dup
      // 0a8: astore 8
      // 0aa: ldc2_w 3617712937709716180
      // 0ad: lload 1
      // 0ae: invokedynamic ¥ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_86EDD6; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 9
      // 0b5: iload 3
      // 0b6: ifeq 0ec
      // 0b9: aload 0
      // 0ba: ifnull 0e1
      // 0bd: goto 0ca
      // 0c0: ldc2_w 3614040151776866101
      // 0c3: lload 1
      // 0c4: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: ldc2_w 3615126697663389218
      // 0ce: lload 1
      // 0cf: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: goto 0e1
      // 0d7: ldc2_w 3614040151776866101
      // 0da: lload 1
      // 0db: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 7
      // 0e3: ldc2_w 3612195859401812020
      // 0e6: lload 1
      // 0e7: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 9
      // 0ee: areturn
      // 0ef: astore 4
      // 0f1: aload 0
      // 0f2: iload 3
      // 0f3: ifeq 107
      // 0f6: ifnull 124
      // 0f9: goto 106
      // 0fc: ldc2_w 3614040151776866101
      // 0ff: lload 1
      // 100: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 0
      // 107: ldc2_w 3615126697663389218
      // 10a: lload 1
      // 10b: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 4
      // 112: goto 126
      // 115: astore 8
      // 117: aload 4
      // 119: aload 8
      // 11b: ldc2_w 3615687482452603887
      // 11e: lload 1
      // 11f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 4
      // 126: athrow
      // 127: astore 5
      // 129: aload 7
      // 12b: ldc2_w 3612195859401812020
      // 12e: lload 1
      // 12f: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: aload 5
      // 136: iload 3
      // 137: ifne 148
      // 13a: astore 0
      // 13b: aload 5
      // 13d: dup
      // 13e: aload 0
      // 13f: ldc2_w 3615687482452603887
      // 142: lload 1
      // 143: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
   }

   static {
      long var9 = a ^ 44043258463553L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[35];
      int var5 = 0;
      String var4 = "6\u0001h\u0015ÅÎÃÛu\u0013\u001a($\u0014¹Y0ñ%ã¶2Äç3Q\u0091\u009d\u001fÕ\u009cFë\u0094ÞHu\u0093ãÃ\u008bA=È\u0080u~R1=2B\u009cDI\u0098\u0005\u0090\u007f\u0099o(p\u0082Æ\u0010C\u008f8\u0098L(A\u0016\u0006\u00ad±ÛõDú\t û³P\u000bRÛa\u0019·\u0012¯ø³°¥!>V\u0095pD-³Wù¾áG\br¯Ý(\u0083\u000fZ\\4\u0017Y?ÎmÔ¿°3Ñ\u0097@~Dz\u0084x@ôWÈ\u0096\u0080ÛÐÈ~\u0004{\u009bmO: \u008e0\u0084ëH\u0003ûðpq\u001eVÔo\u007f«OëÈº-\u000fq«\u0005Í62ñ\u009dµP\u0007ØÎ-ØKÔ\u0010©ê\u001c\u00ad\u0086\u000bwY\u0099i\u0010M@Ñ#\u001emÅ\u0018\u001d6\u0007¶bJ1º0|g7ÅPéxªlj\u009b[4£5\u0080|ëDäl¼º¨²\u008b]û\u000e\u000fyPÑm\u0084\u008dA}îde¨\u0000Á`\u0086Ä®\u0010x»\u00053c\u009e\u0097ÔV\u0088\u009a^\u008d\u0012ùj \u0089\u0084Y1cE»\"¿Y±´\n\u0089ºu\u0093¢Å:\u0015|M\u008e=,Ô\u0007çÈ\u0006\u0080H¢\u00066Êæÿ(ÀQµ\u001dDÏ>\u0011xqÿÌL#\u0018Ô°\u009ax\u0088\u0001\u0090¦\u0005\u0095¶A\u0011\u009d)þÇ´¡ºÝ\u0089pè§f\u009bâhgß\u0086ü<è\u0018\u007f£Wø\u0081GÏï%N'/T\u0018(®öïd\u0088\u0094xÎÜN8\u009dÇú\u0086o*\u0011Eÿ\u0098¶\u007f\u0097=b±Aa\t.Ju\f(ôG<\fÁ\u0010/\r|î\rß\u00007\u009dÕÇº¹TØ¢\u0010Ã\u008f\rJS| ?h\u0099©Ú\u0099\u009a\u00adC8û¾\u009fgL\u0003'\bkËoîbo\u0099¹Rk\u00111\u0097·Ý\u00adE\u0006Ëî>vYà\u0096\u0006¼öJ\u009f'¦\u0099ôÌ\u0098yeò\u0003eó\u0011¬Ý\u0091\u0012§ ÀÈ\u0013Ý\u009d7xµ\u0010Í§öS\u0087\u0016\u0089[éõn\u0096<èO\u0001b5+ù\b\u008b¥(«[ÿãy\\\u0083\tx\u009d\u001b\u0003Ä!fTj»V\u0086\u0016Ñ\u0087kHhõíáÙ)ó ·ãù$_õ\u000b\u0010[ ÝnQ%éf4ã\u0012|~\u0012×&\u0010QâpÁå\u0096oj\u009aeUpp\u00125\u008b8ìóÊä?K×¶\u009fj\u0000\u0011\"\u0003R\u009e\u000e¦½\u0000\u0088-N ¼»CÃ¨ÏFpÖ¦õ4ëºfBº·£¸\u0015\u0000\u007f6Üº\u0087\u001c\u0001\u0097J8\u0018!\u000f\u009c\u0098Xt\u008aÚ@È9\u0015Ñ³'\u0002+S\u0017\u0087Ø#S[\u0010\u001cÍd¹å6\\ûþ;\u0082õS%\u0098\u001f\u0010\u009f§í@eê-\u0099S-\u009d&\u0098VÝ\u0094 \u0094«¨\"Àeð\u001b \u0086Û\f\týLýw3pú÷n\u0080o»þÇ{¿Ø\u0014\u008c\u0018ÜH\u007f\u0085*bÏ*ß«Ë×Î7V¥´v±\u0089ÀãYO\u0010\u008e\u0082+\u007f\u0000\u0094I,Ë½&¸\u0013\u0097 ¶ \u009e\u0001\u001d¾\u0004_\u0083iîÚ\u00adºD3rÊâ©y4\u0014Ýµ¦P¢F%\b(§\b\u0010ðFÂX\u008b\u001cy\u0080¨ÄªÕ4®Ê¿ ¦h\u0010®S¥m¿k\bü\u001c`ë\u0091\u0097\u001b\u001b¬Ù\u008cÄÁS<\u0095°\u0012\u009f%\u0004\u0084\u0010uÞÓ¸\u007f.j ªòGÕq>Ø`\u0010kò\u009fMÝ@xà\u0082Û²O¦§\u0003¤0ÎÁ\u0015Ä\nd>ÎHÙd?@| Æ!G Ú\u0096¸\u0013ÌÓÁÚÔhó\u009a'8\u0000SÇ\tìª¾Ü&\u0018®Q\"iõ0j=\\å¼F\u0082\u0000(Oiß\u0099ÌaæÙsX\"aG½#´q>s\\[Þ(ó+\u009d\u000b_\u0082Ë/HÖ4ÝqÆ¯¼";
      int var6 = "6\u0001h\u0015ÅÎÃÛu\u0013\u001a($\u0014¹Y0ñ%ã¶2Äç3Q\u0091\u009d\u001fÕ\u009cFë\u0094ÞHu\u0093ãÃ\u008bA=È\u0080u~R1=2B\u009cDI\u0098\u0005\u0090\u007f\u0099o(p\u0082Æ\u0010C\u008f8\u0098L(A\u0016\u0006\u00ad±ÛõDú\t û³P\u000bRÛa\u0019·\u0012¯ø³°¥!>V\u0095pD-³Wù¾áG\br¯Ý(\u0083\u000fZ\\4\u0017Y?ÎmÔ¿°3Ñ\u0097@~Dz\u0084x@ôWÈ\u0096\u0080ÛÐÈ~\u0004{\u009bmO: \u008e0\u0084ëH\u0003ûðpq\u001eVÔo\u007f«OëÈº-\u000fq«\u0005Í62ñ\u009dµP\u0007ØÎ-ØKÔ\u0010©ê\u001c\u00ad\u0086\u000bwY\u0099i\u0010M@Ñ#\u001emÅ\u0018\u001d6\u0007¶bJ1º0|g7ÅPéxªlj\u009b[4£5\u0080|ëDäl¼º¨²\u008b]û\u000e\u000fyPÑm\u0084\u008dA}îde¨\u0000Á`\u0086Ä®\u0010x»\u00053c\u009e\u0097ÔV\u0088\u009a^\u008d\u0012ùj \u0089\u0084Y1cE»\"¿Y±´\n\u0089ºu\u0093¢Å:\u0015|M\u008e=,Ô\u0007çÈ\u0006\u0080H¢\u00066Êæÿ(ÀQµ\u001dDÏ>\u0011xqÿÌL#\u0018Ô°\u009ax\u0088\u0001\u0090¦\u0005\u0095¶A\u0011\u009d)þÇ´¡ºÝ\u0089pè§f\u009bâhgß\u0086ü<è\u0018\u007f£Wø\u0081GÏï%N'/T\u0018(®öïd\u0088\u0094xÎÜN8\u009dÇú\u0086o*\u0011Eÿ\u0098¶\u007f\u0097=b±Aa\t.Ju\f(ôG<\fÁ\u0010/\r|î\rß\u00007\u009dÕÇº¹TØ¢\u0010Ã\u008f\rJS| ?h\u0099©Ú\u0099\u009a\u00adC8û¾\u009fgL\u0003'\bkËoîbo\u0099¹Rk\u00111\u0097·Ý\u00adE\u0006Ëî>vYà\u0096\u0006¼öJ\u009f'¦\u0099ôÌ\u0098yeò\u0003eó\u0011¬Ý\u0091\u0012§ ÀÈ\u0013Ý\u009d7xµ\u0010Í§öS\u0087\u0016\u0089[éõn\u0096<èO\u0001b5+ù\b\u008b¥(«[ÿãy\\\u0083\tx\u009d\u001b\u0003Ä!fTj»V\u0086\u0016Ñ\u0087kHhõíáÙ)ó ·ãù$_õ\u000b\u0010[ ÝnQ%éf4ã\u0012|~\u0012×&\u0010QâpÁå\u0096oj\u009aeUpp\u00125\u008b8ìóÊä?K×¶\u009fj\u0000\u0011\"\u0003R\u009e\u000e¦½\u0000\u0088-N ¼»CÃ¨ÏFpÖ¦õ4ëºfBº·£¸\u0015\u0000\u007f6Üº\u0087\u001c\u0001\u0097J8\u0018!\u000f\u009c\u0098Xt\u008aÚ@È9\u0015Ñ³'\u0002+S\u0017\u0087Ø#S[\u0010\u001cÍd¹å6\\ûþ;\u0082õS%\u0098\u001f\u0010\u009f§í@eê-\u0099S-\u009d&\u0098VÝ\u0094 \u0094«¨\"Àeð\u001b \u0086Û\f\týLýw3pú÷n\u0080o»þÇ{¿Ø\u0014\u008c\u0018ÜH\u007f\u0085*bÏ*ß«Ë×Î7V¥´v±\u0089ÀãYO\u0010\u008e\u0082+\u007f\u0000\u0094I,Ë½&¸\u0013\u0097 ¶ \u009e\u0001\u001d¾\u0004_\u0083iîÚ\u00adºD3rÊâ©y4\u0014Ýµ¦P¢F%\b(§\b\u0010ðFÂX\u008b\u001cy\u0080¨ÄªÕ4®Ê¿ ¦h\u0010®S¥m¿k\bü\u001c`ë\u0091\u0097\u001b\u001b¬Ù\u008cÄÁS<\u0095°\u0012\u009f%\u0004\u0084\u0010uÞÓ¸\u007f.j ªòGÕq>Ø`\u0010kò\u009fMÝ@xà\u0082Û²O¦§\u0003¤0ÎÁ\u0015Ä\nd>ÎHÙd?@| Æ!G Ú\u0096¸\u0013ÌÓÁÚÔhó\u009a'8\u0000SÇ\tìª¾Ü&\u0018®Q\"iõ0j=\\å¼F\u0082\u0000(Oiß\u0099ÌaæÙsX\"aG½#´q>s\\[Þ(ó+\u009d\u000b_\u0082Ë/HÖ4ÝqÆ¯¼"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         short var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var25 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var25;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[35];
                     short var15 = 2615;
                     long var21 = 7671300684256494103L ^ var9;
                     String var16 = b<"¥">("rusherhack.enablePlugins", 6081538942408139528L, var9);
                     var10001 = 14745;
                     long var28 = 7846348749926953400L ^ var9;
                     String var17 = b<"¥">(var16, b<"¥">("aekwb", 6081586416311925645L, var9), 6083616515277111788L, var9);
                     var10001 = 9159;
                     long var29 = 8418104766748650464L ^ var9;
                     Ԥ = b<"Ù">(var17, b<"¥">("@[AL", 6081538942408139528L, var9), 6083296539176979965L, var9);
                     File var30 = b<"k">(6082720207705134057L, var9);
                     short var31 = 14440;
                     long var10004 = 3891760111506255960L ^ var9;
                     ʐ = new File(var30, b<"¥">("whrcnjt", 6081586416311925645L, var9));
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var25;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "\u009b\u0015\u009d§[\u0087í\u0017.è\u0095\u009e\u001bñ¶B(\u0015¡f\u008c\u0088zàNÌoiì4°ê\u000e\u008a¿°¼A\u0019`9^Ôµ\u0099°oÀ\tÅzAõ\u0014yêÄ";
                  var6 = "\u009b\u0015\u009d§[\u0087í\u0017.è\u0095\u009e\u001bñ¶B(\u0015¡f\u008c\u0088zàNÌoiì4°ê\u000e\u008a¿°¼A\u0019`9^Ôµ\u0099°oÀ\tÅzAõ\u0014yêÄ"
                     .length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public void ε() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5BB6CC.a J
      // 003: ldc2_w 95746867508480
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7216012112309990735
      // 00b: lload 1
      // 00c: invokedynamic ¥ (JJ)I bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w 7218748772050751616
      // 018: lload 1
      // 019: invokedynamic k (JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w 7215100357381056165
      // 021: lload 1
      // 022: invokedynamic Ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: iload 3
      // 028: ifeq 045
      // 02b: ifne 03c
      // 02e: goto 03b
      // 031: ldc2_w 7218310312114911550
      // 034: lload 1
      // 035: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: return
      // 03c: ldc2_w 7216179975878205547
      // 03f: lload 1
      // 040: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ifne 049
      // 048: return
      // 049: new java/util/HashMap
      // 04c: dup
      // 04d: invokespecial java/util/HashMap.<init> ()V
      // 050: astore 9
      // 052: ldc2_w 7218238511844426181
      // 055: lload 1
      // 056: invokedynamic ¥ (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: dup
      // 05c: astore 11
      // 05e: iload 3
      // 05f: ifeq 074
      // 062: ifnull 086
      // 065: goto 072
      // 068: ldc2_w 7218310312114911550
      // 06b: lload 1
      // 06c: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 11
      // 074: aload 4
      // 076: aload 9
      // 078: invokedynamic accept (Lorg/rusherhack/client/impl/C_5BB6CC;Ljava/util/HashMap;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, org/rusherhack/client/impl/C_5BB6CC.lambda$load$0 (Ljava/util/HashMap;Lorg/rusherhack/client/C_02735C;Ljava/lang/ClassLoader;)V, (Lorg/rusherhack/client/C_02735C;Ljava/lang/ClassLoader;)V ]
      // 07d: ldc2_w 7217922834675084907
      // 080: lload 1
      // 081: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w 7218748772050751616
      // 089: lload 1
      // 08a: invokedynamic k (JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc2_w 7215504357267906580
      // 092: lload 1
      // 093: invokedynamic Ù (Ljava/lang/Object;JJ)[Ljava/io/File; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: dup
      // 099: astore 11
      // 09b: arraylength
      // 09c: istore 12
      // 09e: bipush 5
      // 09f: bipush 3
      // 0a0: ishr
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: dup
      // 0a5: istore 7
      // 0a7: iload 12
      // 0a9: if_icmpge 50c
      // 0ac: aload 11
      // 0ae: iload 7
      // 0b0: aaload
      // 0b1: astore 8
      // 0b3: iload 3
      // 0b4: ifeq 51e
      // 0b7: aload 4
      // 0b9: aload 8
      // 0bb: ldc2_w 7215012111904279096
      // 0be: lload 1
      // 0bf: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifne 0e5
      // 0c7: goto 0d4
      // 0ca: ldc2_w 7218310312114911550
      // 0cd: lload 1
      // 0ce: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: iload 3
      // 0d5: ifne 504
      // 0d8: goto 0e5
      // 0db: ldc2_w 7218310312114911550
      // 0de: lload 1
      // 0df: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 8
      // 0e7: ldc2_w 7219022646029536039
      // 0ea: lload 1
      // 0eb: invokedynamic ¥ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_86EDD6; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: astore 0
      // 0f1: aload 0
      // 0f2: goto 18f
      // 0f5: astore 10
      // 0f7: new org/rusherhack/client/impl/C_86EDD6
      // 0fa: dup
      // 0fb: ldc_w ""
      // 0fe: invokespecial org/rusherhack/client/impl/C_86EDD6.<init> (Ljava/lang/String;)V
      // 101: astore 5
      // 103: aload 4
      // 105: aload 5
      // 107: aload 8
      // 109: ldc2_w 7222852591895989026
      // 10c: lload 1
      // 10d: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w 7222915757916764672
      // 115: lload 1
      // 116: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 7215685256284933705
      // 11e: lload 1
      // 11f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashSet; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 5
      // 126: ldc2_w 7214815133308400926
      // 129: lload 1
      // 12a: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 4
      // 131: ldc2_w 7223013345074728843
      // 134: lload 1
      // 135: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashSet; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 5
      // 13c: ldc2_w 7214815133308400926
      // 13f: lload 1
      // 140: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: pop2
      // 146: ldc2_w 7217845164057383064
      // 149: lload 1
      // 14a: invokedynamic k (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 8
      // 151: ldc2_w 7222852591895989026
      // 154: lload 1
      // 155: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: sipush 4886
      // 15d: ldc2_w 7185493751566527334
      // 160: lload 1
      // 161: lxor
      // 162: pop2
      // 163: pop
      // 164: ldc_w "Failed to load plugin "
      // 167: swap
      // 168: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 16d: bipush 2
      // 16e: bipush 3
      // 16f: ixor
      // 170: dup
      // 171: dup
      // 172: pop2
      // 173: anewarray 4
      // 176: bipush 1
      // 177: dup
      // 178: pop2
      // 179: dup
      // 17a: bipush 3
      // 17b: bipush 2
      // 17c: ishr
      // 17d: bipush 1
      // 17e: dup
      // 17f: pop2
      // 180: aload 10
      // 182: aastore
      // 183: ldc2_w 7218930306419164495
      // 186: lload 1
      // 187: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: goto 504
      // 18f: ldc2_w 7218648699564368817
      // 192: lload 1
      // 193: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: iload 3
      // 199: ifeq 1d4
      // 19c: ifnull 1d7
      // 19f: goto 1ac
      // 1a2: ldc2_w 7218310312114911550
      // 1a5: lload 1
      // 1a6: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: iload 3
      // 1ae: ifeq 233
      // 1b1: goto 1be
      // 1b4: ldc2_w 7218310312114911550
      // 1b7: lload 1
      // 1b8: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: ldc2_w 7219223620199635159
      // 1c1: lload 1
      // 1c2: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: goto 1d4
      // 1ca: ldc2_w 7218310312114911550
      // 1cd: lload 1
      // 1ce: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: ifnonnull 225
      // 1d7: ldc2_w 7217845164057383064
      // 1da: lload 1
      // 1db: invokedynamic k (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: aload 8
      // 1e2: ldc2_w 7222852591895989026
      // 1e5: lload 1
      // 1e6: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: sipush 14082
      // 1ee: ldc2_w 4628435120712535874
      // 1f1: lload 1
      // 1f2: lxor
      // 1f3: pop2
      // 1f4: pop
      // 1f5: ldc_w "Failed to load plugin "
      // 1f8: swap
      // 1f9: sipush 2940
      // 1fc: ldc2_w 8854404823718064921
      // 1ff: lload 1
      // 200: lxor
      // 201: pop2
      // 202: pop
      // 203: ldc_w ": Missing metadata"
      // 206: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 20b: ldc2_w 7218830384738714932
      // 20e: lload 1
      // 20f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: iload 3
      // 215: ifne 504
      // 218: goto 225
      // 21b: ldc2_w 7218310312114911550
      // 21e: lload 1
      // 21f: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: aload 0
      // 226: goto 233
      // 229: ldc2_w 7218310312114911550
      // 22c: lload 1
      // 22d: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: ldc2_w 7217316128874712701
      // 236: lload 1
      // 237: invokedynamic Ù (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: iload 3
      // 23d: ifeq 267
      // 240: ifnull 28f
      // 243: goto 250
      // 246: ldc2_w 7218310312114911550
      // 249: lload 1
      // 24a: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: aload 0
      // 251: ldc2_w 7217316128874712701
      // 254: lload 1
      // 255: invokedynamic Ù (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: goto 267
      // 25d: ldc2_w 7218310312114911550
      // 260: lload 1
      // 261: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: athrow
      // 267: arraylength
      // 268: iload 3
      // 269: ifeq 290
      // 26c: ifle 28f
      // 26f: goto 27c
      // 272: ldc2_w 7218310312114911550
      // 275: lload 1
      // 276: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: bipush 5
      // 27d: bipush 2
      // 27e: ishr
      // 27f: dup
      // 280: dup
      // 281: pop2
      // 282: goto 293
      // 285: ldc2_w 7218310312114911550
      // 288: lload 1
      // 289: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: bipush 0
      // 290: bipush 1
      // 291: dup
      // 292: pop2
      // 293: istore 10
      // 295: aload 0
      // 296: ldc2_w 7215854682488187064
      // 299: lload 1
      // 29a: invokedynamic Ù (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: iload 3
      // 2a0: ifeq 2ca
      // 2a3: ifnull 2f2
      // 2a6: goto 2b3
      // 2a9: ldc2_w 7218310312114911550
      // 2ac: lload 1
      // 2ad: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: athrow
      // 2b3: aload 0
      // 2b4: ldc2_w 7215854682488187064
      // 2b7: lload 1
      // 2b8: invokedynamic Ù (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: goto 2ca
      // 2c0: ldc2_w 7218310312114911550
      // 2c3: lload 1
      // 2c4: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: athrow
      // 2ca: arraylength
      // 2cb: iload 3
      // 2cc: ifeq 2f3
      // 2cf: ifle 2f2
      // 2d2: goto 2df
      // 2d5: ldc2_w 7218310312114911550
      // 2d8: lload 1
      // 2d9: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: bipush 2
      // 2e0: bipush 3
      // 2e1: ixor
      // 2e2: dup
      // 2e3: dup
      // 2e4: pop2
      // 2e5: goto 2f6
      // 2e8: ldc2_w 7218310312114911550
      // 2eb: lload 1
      // 2ec: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: athrow
      // 2f2: bipush 0
      // 2f3: bipush 1
      // 2f4: dup
      // 2f5: pop2
      // 2f6: istore 5
      // 2f8: iload 10
      // 2fa: iload 3
      // 2fb: ifeq 509
      // 2fe: ifne 504
      // 301: goto 30e
      // 304: ldc2_w 7218310312114911550
      // 307: lload 1
      // 308: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: iload 5
      // 310: iload 3
      // 311: ifeq 35f
      // 314: goto 321
      // 317: ldc2_w 7218310312114911550
      // 31a: lload 1
      // 31b: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: ifeq 342
      // 324: goto 331
      // 327: ldc2_w 7218310312114911550
      // 32a: lload 1
      // 32b: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: athrow
      // 331: iload 3
      // 332: ifne 504
      // 335: goto 342
      // 338: ldc2_w 7218310312114911550
      // 33b: lload 1
      // 33c: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: athrow
      // 342: aload 4
      // 344: ldc2_w 7215685256284933705
      // 347: lload 1
      // 348: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashSet; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: aload 0
      // 34e: ldc2_w 7214815133308400926
      // 351: lload 1
      // 352: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: bipush 2
      // 358: bipush 5
      // 359: iand
      // 35a: bipush 1
      // 35b: dup
      // 35c: pop2
      // 35d: istore 10
      // 35f: aload 0
      // 360: ldc2_w 7219146203955034698
      // 363: lload 1
      // 364: invokedynamic Ù (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: astore 5
      // 36b: pop
      // 36c: aload 5
      // 36e: arraylength
      // 36f: istore 6
      // 371: bipush 3
      // 372: bipush 2
      // 373: ishr
      // 374: bipush 1
      // 375: dup
      // 376: pop2
      // 377: dup
      // 378: istore 13
      // 37a: iload 6
      // 37c: if_icmpge 3e5
      // 37f: aload 5
      // 381: iload 13
      // 383: aaload
      // 384: ldc2_w 7215182207860357285
      // 387: lload 1
      // 388: invokedynamic ¥ (JJ)Lnet/minecraft/class_6489; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: ldc2_w 7217563062954641028
      // 390: lload 1
      // 391: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc2_w 7216410439738216868
      // 399: lload 1
      // 39a: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: iload 3
      // 3a0: ifeq 3e7
      // 3a3: goto 3b0
      // 3a6: ldc2_w 7218310312114911550
      // 3a9: lload 1
      // 3aa: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: athrow
      // 3b0: iload 3
      // 3b1: ifeq 3e2
      // 3b4: goto 3c1
      // 3b7: ldc2_w 7218310312114911550
      // 3ba: lload 1
      // 3bb: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: athrow
      // 3c1: ifeq 3dd
      // 3c4: goto 3d1
      // 3c7: ldc2_w 7218310312114911550
      // 3ca: lload 1
      // 3cb: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: athrow
      // 3d1: bipush 3
      // 3d2: bipush 1
      // 3d3: ishr
      // 3d4: dup
      // 3d5: dup
      // 3d6: pop2
      // 3d7: dup
      // 3d8: istore 10
      // 3da: goto 3e7
      // 3dd: iinc 13 1
      // 3e0: iload 13
      // 3e2: goto 37a
      // 3e5: iload 10
      // 3e7: ifne 44d
      // 3ea: aload 4
      // 3ec: ldc2_w 7223013345074728843
      // 3ef: lload 1
      // 3f0: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashSet; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: aload 0
      // 3f6: ldc2_w 7214815133308400926
      // 3f9: lload 1
      // 3fa: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: pop
      // 400: ldc2_w 7217845164057383064
      // 403: lload 1
      // 404: invokedynamic k (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: aload 0
      // 40a: ldc2_w 7219223620199635159
      // 40d: lload 1
      // 40e: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: sipush 15549
      // 416: ldc2_w 6067394920013317318
      // 419: lload 1
      // 41a: lxor
      // 41b: pop2
      // 41c: pop
      // 41d: ldc_w "Plugin "
      // 420: swap
      // 421: sipush 3097
      // 424: ldc2_w 6498500657225397363
      // 427: lload 1
      // 428: lxor
      // 429: pop2
      // 42a: pop
      // 42b: ldc_w " does not support this version of Minecraft."
      // 42e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 433: ldc2_w 7223207503012172496
      // 436: lload 1
      // 437: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43c: iload 3
      // 43d: ifne 504
      // 440: goto 44d
      // 443: ldc2_w 7218310312114911550
      // 446: lload 1
      // 447: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: athrow
      // 44d: new org/rusherhack/client/impl/C_EEDB4F
      // 450: dup
      // 451: aload 8
      // 453: invokespecial org/rusherhack/client/impl/C_EEDB4F.<init> (Ljava/io/File;)V
      // 456: astore 5
      // 458: aload 5
      // 45a: aload 0
      // 45b: ldc2_w 7222939931295541595
      // 45e: lload 1
      // 45f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/plugin/IPlugin; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: astore 6
      // 466: aload 9
      // 468: aload 6
      // 46a: aload 0
      // 46b: ldc2_w 7216989082497965135
      // 46e: lload 1
      // 46f: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: pop
      // 475: aload 5
      // 477: ldc2_w 7217408283375903658
      // 47a: lload 1
      // 47b: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: goto 504
      // 483: astore 6
      // 485: aload 5
      // 487: ldc2_w 7217408283375903658
      // 48a: lload 1
      // 48b: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: aload 6
      // 492: iload 3
      // 493: ifne 4a6
      // 496: astore 13
      // 498: aload 6
      // 49a: dup
      // 49b: aload 13
      // 49d: ldc2_w 7216649213393020388
      // 4a0: lload 1
      // 4a1: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: athrow
      // 4a7: astore 5
      // 4a9: aload 4
      // 4ab: ldc2_w 7223013345074728843
      // 4ae: lload 1
      // 4af: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/HashSet; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: aload 0
      // 4b5: ldc2_w 7214815133308400926
      // 4b8: lload 1
      // 4b9: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: pop
      // 4bf: ldc2_w 7217845164057383064
      // 4c2: lload 1
      // 4c3: invokedynamic k (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: aload 0
      // 4c9: ldc2_w 7219223620199635159
      // 4cc: lload 1
      // 4cd: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: sipush 26949
      // 4d5: ldc2_w 467552018621403438
      // 4d8: lload 1
      // 4d9: lxor
      // 4da: pop2
      // 4db: pop
      // 4dc: ldc_w "Error loading plugin "
      // 4df: swap
      // 4e0: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4e5: bipush 4
      // 4e6: bipush 5
      // 4e7: ixor
      // 4e8: dup
      // 4e9: dup
      // 4ea: pop2
      // 4eb: anewarray 4
      // 4ee: bipush 1
      // 4ef: dup
      // 4f0: pop2
      // 4f1: dup
      // 4f2: bipush 3
      // 4f3: bipush 2
      // 4f4: ishr
      // 4f5: bipush 1
      // 4f6: dup
      // 4f7: pop2
      // 4f8: aload 5
      // 4fa: aastore
      // 4fb: ldc2_w 7218930306419164495
      // 4fe: lload 1
      // 4ff: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 504: iinc 7 1
      // 507: iload 7
      // 509: goto 0a7
      // 50c: aload 9
      // 50e: aload 4
      // 510: invokedynamic accept (Lorg/rusherhack/client/impl/C_5BB6CC;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, org/rusherhack/client/impl/C_5BB6CC.lambda$load$1 (Lorg/rusherhack/client/api/plugin/IPlugin;Lorg/rusherhack/client/impl/C_86EDD6;)V, (Lorg/rusherhack/client/api/plugin/IPlugin;Lorg/rusherhack/client/impl/C_86EDD6;)V ]
      // 515: ldc2_w 7217922834675084907
      // 518: lload 1
      // 519: invokedynamic Ù (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5BB6CC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: return
   }

   public C_5BB6CC() {
      long var1 = a ^ 299708487566L;
      super();
      this.H = new HashMap<>();
      this.ј = new HashSet<>();
      this.ǰ = new HashSet<>();
      this.б = new HashSet<>();
      if (b<"k">(5092254124813304549L, var1)) {
         b<"Ù">(b<"k">(5093008106809416430L, var1), this, 5094239052035675487L, var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7250;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_5BB6CC", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5BB6CC" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 63;
               case 1 -> 10;
               case 2 -> 5;
               case 3 -> 1;
               case 4 -> 4;
               case 5 -> 36;
               case 6 -> 30;
               case 7 -> 42;
               case 8 -> 55;
               case 9 -> 7;
               case 10 -> 62;
               case 11 -> 49;
               case 12 -> 44;
               case 13 -> 32;
               case 14 -> 8;
               case 15 -> 19;
               case 16 -> 16;
               case 17 -> 28;
               case 18 -> 53;
               case 19 -> 51;
               case 20 -> 50;
               case 21 -> 22;
               case 22 -> 26;
               case 23 -> 11;
               case 24 -> 60;
               case 25 -> 47;
               case 26 -> 0;
               case 27 -> 17;
               case 28 -> 45;
               case 29 -> 21;
               case 30 -> 34;
               case 31 -> 14;
               case 32 -> 35;
               case 33 -> 13;
               case 34 -> 24;
               case 35 -> 31;
               case 36 -> 52;
               case 37 -> 41;
               case 38 -> 23;
               case 39 -> 18;
               case 40 -> 12;
               case 41 -> 27;
               case 42 -> 54;
               case 43 -> 25;
               case 44 -> 15;
               case 45 -> 38;
               case 46 -> 56;
               case 47 -> 33;
               case 48 -> 39;
               case 49 -> 43;
               case 50 -> 57;
               case 51 -> 58;
               case 52 -> 3;
               case 53 -> 40;
               case 54 -> 9;
               case 55 -> 61;
               case 56 -> 59;
               case 57 -> 48;
               case 58 -> 37;
               case 59 -> 6;
               case 60 -> 46;
               case 61 -> 20;
               case 62 -> 2;
               default -> 29;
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
      e[0] = "S\u001e0I~eM\u0016*\u0006\u0018qJ\u0017\u0015M$";
      e[1] = "\u0016O\u0017\u000f\u0006T\u001d@\u0006@gZ\u0016K\u0002\u001a";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "mDZA\r\u0017q^X\u001d\u0017\u0003a]\u0013\f\u0010\u0010g\u0018Q\u0000\u0018\u0005kXZA6.mQ";
      e[4] = "`GS,3'kHBcN?xOK*";
      e[5] = "n_F\u0004e7\u001b\u007fM\u000btxzqF\u0000p\"\u000e";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "X\r\u001b\r\f[D\u0017\u0019Q\u0016OT\u0014R@\u0012GR\u0011\b\r\u0017CG\u0013RΫ";
      e[8] = "d !]7)x:#\u0001-=h9h\u0010)5n<2],1{>hȓ";
      e[9] = ".D\u0011qy;2^\u0013-c/\"]X<g'$X\u0002qj>(\u0018\u0003+b\"2\u0018?1{;5t\u00036g*$D";
      e[10] = "u\u0005U\u0006\u001bvi\u001fWZ\u0001by\u001c\u001cK\u0006q\u007fY^G\u000eds\u0019U\u0006%l}\u0010WZ";
      e[11] = "E*\u0011_IYN%\u0000\u0010$]N94[\u0016@J%\u0004[";
      e[12] = "{@\u00067jZ\u000e`\r8{\u0015cd\r$O^Qy\t8\u007f^\u001b";
      e[13] = "G,*\bDJ[6(T^^K5cEZVM09\bѩ";
      e[14] = "e\u001cJg\u0017jn\u0013[(mn}\u0012Kg[jj";
      e[15] = "\u0012}\u0016\u001e\u0005=g]\u001d\u0011\u0014r\u001aE\u000e\u0016\u001d;r";
      e[16] = "@_Vr\u001d^\\ET.\u0007JLF\u001f?\u0003BJCEr\u000e[F\u0003A0\u001aLFC\u001f\u0015?GZJX2";
      e[17] = "\u0013{=6\u000b#\u000fa?j\u00117\u001fbt{\u0015?\u0019g.6\u0018&\u0015'(}\u00172\u0019{t\\\u000b7\u000bD5|\u001c";
      e[18] = "\u000e';Zs|\u0010/!\u0015\u0015h\u0017.\u0000Z-";
      e[19] = "l-y^Akr%c\u0011&jc>nK\u0000l";
      e[20] = int.class;
      f[20] = "java/lang/Integer";
      e[21] = "\u000bk?p)\"\u0015c%?T2\u0015";
      e[22] = "_q{mH\u0015*QpbYZWIceP\u0013?";
      e[23] = "R\t\u0002\t|\u0007^\u0001\u0003B5\u000fB\t\u0001\tQ\u001b^\b Eq\rR\u0012";
      e[24] = "w-n+`v{%o`)~g-m+Mj{,Bwuxm";
      e[25] = "\n&\u0010\u000b\u001c4\u0016<\u0012W\u0006 \u0006?YF\u0002(\u0000:\u0003\u000b\u000f1\fz\u0014J\u0000'\f3Yo\u001d.\u000b\u0017\u0018K\b(\u0002!\u0005D\u001a(\n:";
      e[26] = "U'r \u0011OY/skXGE'q 1SY&";
      e[27] = "O\u00109\u0010dqC\u00188[-y_\u0010:\u0010ImC\u0011\u0004LjsE\u000b=Hf";
      e[28] = "(SXuy\u0005]sSzhJ k@}a\u0003H";
      e[29] = "!0\u001b\\P\u0012-8\u001a\u0017\u0019\u001a10\u0018\\}\u000e-13\u001eR\u0010'1\u0002";
      e[30] = "lCe#azgLtl\fzgQ`";
      e[31] = "1\u000f\u0019p16D/\u0012\u007f y97\u0001x)0Q";
      e[32] = "/.G4}\u0006Z\u000eL;lI'\u0016_<e\u0000O";
      e[33] = "hd\u0010fCgm+ n\u0001k";
      e[34] = "$Jx\u007f~[8Pz#dO(S12`G.Vk\u007feC;T1ĩ";
      e[35] = "#v\b{il=~\u00124!l't\ns(wgU\u0017Y(w:b\u0013\u007f5";
      e[36] = "\u000e0OfPf{\u0015J)`n9\u0019\u001e";
      e[37] = "3Mq\u0014QYFmz\u001b@\u0016;ui\u001cI_S";
      e[38] = "\"\\a.FtW|j!W;*dy&^rB";
      e[39] = "(\tHv 9(\t_*,62B_4,#53\nlui";
      e[40] = "*^\u0001\u001bI$_~\n\u0014Xk\"f\u0019\u0013Q\"J";
      e[41] = "eS*dd\u001byI(8~\u000fiJc)z\u0007oO9dQ";
      e[42] = "B\"y]PuB\"n\u0001\\zXin\u001f\\o_\u0018<F\b";
      e[43] = "i) T' u3\"\b=4e0i\u00199<c53T̨";
      e[44] = ">\u0001\r\ted5\u000e\u001cF\bd5\u0013\b$$i0\u0005\t";
      e[45] = "zU\u0001Qy\u0007\u000fu\n^hHbu\nC|]";
      e[46] = "LkJed\fGd[*8\u0005@fYg>NeeRw>\u0012SiHk8";
      e[47] = "o\u001f[:qq\u001a?P5`>{1[>dd\u000f";
      e[48] = "\u0013\u0018k\u0016r]\u001f\u0010j];U\u0003\u0018h\u0016fF\u0002\u0012gU;x\u0003\u0018hjpS\u0014\u0012t";
      e[49] = "z^9U\u0015.qQ(\u001aI'vS*WOlDF?Q";
      e[50] = "g66V}rby\tY#ny\u00044E6z`";
      e[51] = "e`i/3i{hs`gu\u007f/E'mZfmz";
      e[52] = "R\f\u001e;z:L\u0004\u0004t.&HC23$\nV\u0019\u001a#";
      e[53] = "V\"_g\"3]-N(_&O7Lk";
      e[54] = "\u0005\u0014\u001c:\u0017\u0019\u0019\u000e\u001ef\r\r\t\rUw\n\u001e\u000fH\u001eb\u0000\u0002\u001eH>b\u0000\u0002\u001e$\u000eg";
      e[55] = "E7o\rUvG.<Z2˓x&9\u0004I'\u0017p4\u0003\tNE)o\u0005K*\u0019,5\u00072";
      e[56] = "^Io<+(\u0002L5>Rɳc\u00129`8(\u0003V* ,L_\u0019i7c(\nQ?>R";
      e[57] = "/u\bH\bDg \u0011NB&m1\u0003\b\u0011\\w&\u0004s\u000bEr0\r\u0003\u0000\u0017kLUC@L'(\u0000\u000b\u0016E\u0016";
      e[58] = "-\t \u0007\\Oq\fz\u0005%ϡ\u0010Rv[OOp\u0016e\u001b[+,Y&\f\u0014Oy\u0011p\u0005%";
      e[59] = "a{m//mli~}TijjE/1k\u0007-i{>bgiz;*\u0006";
      e[60] = "k,U\u00049\bi5\u0006S^ЉV;\u0004\u001f<U/*\u0015\u0004";
      e[61] = "]CVM\u0003FCO@\u0011mķ:CO\u0011\fE^\u001fJK\u000e<P\u0004FO\u000f]\\\u0017\u0011\u0013m";
      e[62] = "\u001e5|P~2D$y\tD6H.z0\u007f#\u001c>xP;0\\*\u001c\ftsKexY<%BT";
      e[63] = "Ro\u0004h\u007f\u0000\u0016|D|\u001b\r\u000fiB]z\u001c\t\u0005\u0002h&\n\reF{f\u001ei<E<z[\u0016hPg `";
      e[64] = "1GT\u001bK!$\u001d\n\u001c%09\u0016S\u001f%gmAPTA2%\u0017Ye";
      e[65] = "I\u0001(~sx\u0010\u001d}?KXr*V\u000e*|C\u001fqg!sL\u0004";
      e[66] = "\u001d\u0011+q#C\u0011\u0002|-AE\u0011/%z-\"K[xypF\u001e\u0013.pA";
      e[67] = " #\u0018g8\n-1\u000b5C\u0005'5\n@\"\u0005+5vv*\u0005*(HurX/N";
      e[68] = "P!b\u001fz\fR81H\u001dѤm63\u0004\u007fQ\u0014'\"\u001f";
      e[69] = "G\u001e]/2\u0015RD\u0003(\\\fFSh< oF]\n6=PPF\f4\\";
      e[70] = "`bH\u0006v\u0014<g\u0012\u0004\u000fΙ]y\u0018^w\u00127iE\u001a2p";
      e[71] = "$D0/\u007fFh\u0000+0\u001bգ\u0015Ah6 Ww\t=/&\u001d";
      e[72] = "\u0012\u0003.rs\u0001\u0010\u001a}%\u0014ǁ/\u0014\u007fiv\\V\u0005nr";
      e[73] = "^\u001cF<|jO\r]^p\u007f[qE=}oS\u0001Nod\u0013\u000e\r\n?\"lZ\u0018Qe\u0019";
      e[74] = "\u001exM\u0006%H\u001ca\u001eQB˝#`\u001c\u0001+\u000bHm\u000e\u0012yp\u001azO\u000ey\u000fNo\u0014TB";
      e[75] = "\u001eD;>R\u0007\u001c\u0010v?\"\u000e\b\u0012=0\"Y\\O,lF\f\u0014\u0019%]";
      e[76] = "\u0017-bHF\u007f\u0017ft]9b\u0006+sVUPRi-\u000e\u0002\u0007\u0011hcK\u0001:\u0014m#S9";
      e[77] = "z\u000e\u001eT\u0007ew\u001c\r\u0006|cl\u0002\u000bA\u0007\u000e%\u001fN\\Gqq\n\u0015\u0006|";
      e[78] = "\u0010\u0006Y11!\b\u001f\u0007;\nv\u000f\u001bw'vc\u0013g\u0001+7s\u0006\u0007E8wgb^\u0002'm~\u0002\u0003C=2&b";
      e[79] = "\u0013\u0001\u000eJ\u001dIE\f\t\ntI\u0011\u0017'J6]\u001b\r'K\u000eO\rkU[IL\u0018\u000b\u0011H\tX|\u000bU\u0001\u0014@\u000eQ\u001e\b\u0006&";
      e[80] = "?Vz)\f\u001dcS +uյ\u0002\r,u\u001f\u001dbI?5\u000by>\u0006|\"D\u001dkN*+u";
      e[81] = "+Tm$\u0019%>\u001553!q\"\u0010F,Jz&\u0016g-jy)\u0017v;\\u3\u000bpA_.5\u0015vxPpw\r\n?^w3\u0011;=\u001fr!l";
      e[82] = "Mw\u0012\u007f@F\u0013p\u00024<GAw'tgTVj\b`<\u0013F6\u0004k\\WUv\u0010\u000f";
      e[83] = "\u001c\t\u000bDgX]\u001cTF]IA\u001fl\u0000%XW\u001eL\u00060L-BMAd\u001aU\u0003X\u001ef \u0011C\r\u0017lDD\u000b[\u001e]";
      e[84] = "Y\u0006\u0005(_fBA_{=p2\u0004\b-W8R@\u001bmC\\\tU_zY<MF\u001fn=";
      e[85] = "WID\u0007n\u0001OP\u001a\rUVHTf\u0011-DYs[\r8P@(\u001eO3^BHC\u000e)\u0001\u001a(UF(ZUJW\u0012e[%";
      e[86] = "\u0007{\u0006\r3\u0010\u0012!X\n]\u0012\u0016;h\u0002>\u000e\u0017#\u0018\tl\u0017k6\u000b\u0017!\u000e\u001b=Y\u000e]\u001b\b#\u0014\u0017-\u0010Z:h";
      e[87] = "^aU\by\u001c\\x\u0006_\u001edcsU\u000f`J\u0019f\u000fQg";
      e[88] = ")kF\u0015\u0000 un\u001c\u0017yн\u0014g\bE\u001e?~qA\t\u0012D";
      e[89] = "oO\u001b\u007fX6d@\u0014d91tC\u0014OB8h$\u0001mRd4JLrF:\u000eU\u001fv^17U\u00177C_\u007fG\u0015q]/t\u0015\f\r";
      e[90] = "L9\"2\u0001\u0004\ba1`?\\V47\u0012[QJ&[bU\u0005[9;&FEO]?aX]\tf* \u0000J1";
      e[91] = "\u0016q?[],Sv?W=f(5(\tW.Hq;ICJ\u0013d\u007f^Y*Ww?J=";
      e[92] = " 9*F\"Gz(/\u001f\u0018]y6-&#V\"2.FgEb&J\u001a(\u0006ui.O`P|X";
      e[93] = "k-~{\u0003\ri4-,dԙVj>,\u0005\u000e)>+w_";
      e[94] = "?|D\u0015.\u0005{o\u0004\u0001J\b}k\u0010\u001b1$kp\u001e\u0005'.mm\u0014\u007fq\u000f9|\u001d\u001f5\u001cyhyF6[e-\u0006\u0012#\u0000?\u0016";
      e[95] = "cZshD='I3| ??Q(\u0002\u001f\"6\u0001/dO1?]N2_17J/3@0:0uh\u001d7<P1{]#X";
      e[96] = "u\u00191gyAiQ<qCLt\u0010,\u001c2I}\u001c4l9\u001bd`";
      e[97] = "%\u0013C\\\u0007==\n\u001dV<n3\u0015[A<9gHJ\u001dXl/\u001eC,";
      e[98] = ")\u0005Q\u000b<zeAJ\u0014XԵ\u0018\u0006Q\u00138#c\\@\u0016a";
      e[99] = ":5lv\u0016\u0004f06toϿ\u00079\"&\b\u001bm/kj\u0004`";
      e[100] = "S\u0010#F\u0007\u001d\u001fT8YcʖbJ/P\n\u0005\tG=CX";
      e[101] = "\u0015G>F\u00196\u0000\u001d`Aw\"\u001e\u0001\u001dQ\u001c,y\u001c?\u0006\t>\u0006Jh\u0006KLEKjRF(\u0010\u0003<[w";
      e[102] = "2#.V-}0b+DP*!#\u0006L+0%:,GP<q=zQ>,5a(*!/( #Z*}1\\";
      e[103] = "\u0006Kk\u0012 \u000f\u001a\u0003f\u0004\u001a\u0004\u0003IL\u0004j\u0018j\u000bvW{_\u0015_c\f!d";
      e[104] = "X\u0002\\:EgN\u0019Z8$9I\u0010\u001f4X?O}\t$E#\u000f\u0016\u0015lH55";
      e[105] = "F?+F6.M0$]W)]3$v, AT\"N.(I?\"_j!'0yS2\u007f\u001c%8\u000b%GV7%H37]e<4";
      e[106] = "\u0014\u001b7&\u007feH\u001em$\u0006Ԓ)\u0000g~~cC\u0010::;\u0001\u0015K1-7e@\u0003g$\u0006";
      e[107] = "%e^+X'y`\u0004)!Ǉ\u0018>\bwK'xz\u001b7_C$5X \u0010'q}\u000e)!";
      e[108] = "?3^F>\u0013!?H\u001aP\u0002<i\\KPUh4M\u00174\u0000 bD&";
      e[109] = "lyy\u001cPp0|#\u001e)ЍQb)DQv;rt\u0000\u0014\u0014";
      e[110] = "Ty\u0000u\u001c(Q|@m$~I#\bX\u0018-\u0014{p4N(D\"\u0010p]hPF";
      e[111] = "<6_(9\\\";\u001dw\u0007<@z\u0006%f\u001f$&\u0003\u007fdf";
      e[112] = "M)\u0012\u001d#&\u00178\u0017D\u00190\b2\u0015\u0007\u0019f\u0018u\u0018\u0019y\"\u000b5\f}%mH\"C\u0019p%\u001e+r";
      e[113] = "\b\u0017I|U3\n\u000e\u001a+2ʓ5\u000f\u0018{[p^\u0002\nh\t";
      e[114] = "E#\u0001o\u0018UN|Eh\"\u0000\u0005>\u001eq\"V\u0015y\u0013oB\u0012\u00069\u0007\u000bRP\u001ey\u0002eB\u0014B+y7\u0012W\u0015u\u001dbZ\u0001\u001cD";
      e[115] = "6E/NUY:Vx\u00127_:b HPQ0?z\u001c\rRm[/T[[\\";
      e[116] = "Y\u0011(;FX\u0005\u0014r9?\u007fd\nxcG^\u000e\u001a%'\u0002<XA.0\u000eX\r\tx9?";
      e[117] = "1W\u001b\u0000<:3NHW[С\fOJ\u00072ygBX\u0014`\u00021I\u001b\b\"fmLA\n[";
      e[118] = "\u0002\u001cU\\!P^\u0019\u000f^XŁ?G\u0003\u00002P_\u0003\u0010@&4";
      e[119] = "L\u0019zssR\u0010\u001c q\nӌq\u0002*+rT\u001b\u0012wo76";
      e[120] = "NVh\u0002\u001ed\u000e[m\u000b/ё5Kn\u000bQ5O^4UV[";
      e[121] = "H\u0017X\u0012\u0014\n\u0001W\u0001\u001d\u001ax\u001eC\u001f;\u000e\u001f\tC\u0019\u001f\u0005xJD^\t\u0010\u0018\u000eW\u001e\u001dtC\u001b\u0013\t\u0007\u0014\u0007\bS\u001dcO\u0012LD\u0007\u0003\u000b\u0001\fPc";
      e[122] = "wPNKy\u0015fAU)w\bsTF) \\$W\rMu\u0014r^<";
      e[123] = "V w\u001f}TT9$H\u001a\u0005ko1J#V\u0013.$\u0015!lZ$wO \u0014\u001b1(M\u001a";
      e[124] = "0sjSBat`*G&lrd>]]\u0001zz3EBqq(*9\u001f}5xlFKhn\"W";
      e[125] = "\u0004XY\u0018L\u001dX]\u0003\u001a5Ǩ9C\t@M\u001bSST\u0004\by";
      e[126] = "^_\bZ\u0006\u0007\u0002ZRX\u007fȐc\u0004^\u0006\u0015\u0007\u0003@MF\u0001c";
      e[127] = "}eKwUd!`\u0011u,ī@>\u001d+Fd z\u000ekR\u0000";
      e[128] = "I[-\u0011m]\u001fV*Q\u0004ROJMQn\u000fLU-\u0015}OX1t\u0016:S\u001dN \u0003a\t&";
      e[129] = "ETjcP\u0000\u0013Ym#9\u0000GBCc{\u0014MXRbX\nKBkfTo\u0011T7r]\u000fUGwf9\u000eVBzdWPQR1\u0018";
      e[130] = "4Ql:>~hT68Gǯ\tJ<b?xcZa&z\u001a5\u0001j1v~`I<8G";
      e[131] = "O\u00010*&\u001b\u0013\u0004j(_Ⱦr\u001a`r'\u001d\u0018\n=6b\u007fNQ6!n\u001b\u001b\u0019`(_";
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
               var12 = b(97532522930514L, 0L);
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
               var23 = b(97532522930514L, 0L);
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
               var23 = b(97532522930514L, 0L);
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
         if (var8 != 'h' && var8 != 253 && var8 != 'k' && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 165) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5BB6CC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
