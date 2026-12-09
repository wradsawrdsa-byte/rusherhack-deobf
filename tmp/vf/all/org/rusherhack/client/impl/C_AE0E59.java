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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class C_AE0E59 extends ʀ<C_6CC4C4> {
   private static final long c = C_D10D50.a(1765327993639533626L, 8334284225816319170L, MethodHandles.lookup().lookupClass()).a(160472676855673L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] r;
   private static final Map s;
   private static final Object[] z = new Object[61];
   private static final String[] A = new String[61];

   public void Ӡ(C_6CC4C4 var1) {
      long var2 = c ^ 134423226954790L;
      i<"Ø">(i<"Ø">(this, 8196597804187908116L, var2), var1, 8197171763850042668L, var2);
      i<"Ø">(i<"r">(i<"D">(8199616830847683978L, var2), 8197550827793445641L, var2), 8198086189073967575L, var2);
   }

   public void č() {
      long var1 = c ^ 43548689754574L;
      i<"Ø">(i<"Ø">(this, -6041447387585436164L, var1), -6039806386838694251L, var1);
      i<"Ø">(i<"r">(i<"D">(-6043063469247147934L, var1), -6040504878075629855L, var1), -6040120747960699841L, var1);
   }

   public C_AE0E59(Module_C1821F var1, String var2) {
      long var3 = c ^ 80789902851316L;
      String var10001 = d<"c">(23673, 849818291356873266L ^ var3);
      this.ȁ = var1;
      super(StringUtils.$(var10001), var2);
   }

   public C_6CC4C4 չ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_AE0E59.c J
      // 003: ldc2_w 93288507523046
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 8792265219754397428
      // 00f: lload 2
      // 010: invokedynamic $ (JJ)I bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 0
      // 016: ldc2_w 8792343487426036735
      // 019: lload 2
      // 01a: invokedynamic Ø (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: astore 0
      // 020: ldc2_w 8792100469468042811
      // 023: lload 2
      // 024: invokedynamic D (JJ)Lnet/minecraft/class_7922; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 0
      // 02a: sipush 20317
      // 02d: ldc2_w 8099172677004386828
      // 030: lload 2
      // 031: lxor
      // 032: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w 8793200971888647532
      // 03a: lload 2
      // 03b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w 8791107631618304430
      // 043: lload 2
      // 044: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc2_w 8792463172792935543
      // 04c: lload 2
      // 04d: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w 8791584189226904165
      // 055: lload 2
      // 056: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 8791418049434119802
      // 05e: lload 2
      // 05f: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w 8793100669722048714
      // 067: lload 2
      // 068: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: checkcast net/minecraft/class_6880$class_6883
      // 070: ldc2_w 8791890008360357325
      // 073: lload 2
      // 074: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: checkcast net/minecraft/class_1792
      // 07c: astore 11
      // 07e: aload 0
      // 07f: sipush 24507
      // 082: ldc2_w 4904385955346674412
      // 085: lload 2
      // 086: lxor
      // 087: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w 8791985318774445468
      // 08f: lload 2
      // 090: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w 8791107631618304430
      // 098: lload 2
      // 099: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w 8791481073597837454
      // 0a1: lload 2
      // 0a2: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: istore 10
      // 0a9: ldc2_w 8792100469468042811
      // 0ac: lload 2
      // 0ad: invokedynamic D (JJ)Lnet/minecraft/class_7922; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 0
      // 0b3: sipush 32403
      // 0b6: ldc2_w 4801169510476207046
      // 0b9: lload 2
      // 0ba: lxor
      // 0bb: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w 8793200971888647532
      // 0c3: lload 2
      // 0c4: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w 8791107631618304430
      // 0cc: lload 2
      // 0cd: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w 8792463172792935543
      // 0d5: lload 2
      // 0d6: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ldc2_w 8791584189226904165
      // 0de: lload 2
      // 0df: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w 8791418049434119802
      // 0e7: lload 2
      // 0e8: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w 8793100669722048714
      // 0f0: lload 2
      // 0f1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: checkcast net/minecraft/class_6880$class_6883
      // 0f9: ldc2_w 8791890008360357325
      // 0fc: lload 2
      // 0fd: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: checkcast net/minecraft/class_1792
      // 105: astore 7
      // 107: aload 0
      // 108: sipush 31218
      // 10b: ldc2_w 4227484722502751396
      // 10e: lload 2
      // 10f: lxor
      // 110: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w 8791985318774445468
      // 118: lload 2
      // 119: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w 8791107631618304430
      // 121: lload 2
      // 122: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: ldc2_w 8791481073597837454
      // 12a: lload 2
      // 12b: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: istore 8
      // 132: ldc2_w 8792100469468042811
      // 135: lload 2
      // 136: invokedynamic D (JJ)Lnet/minecraft/class_7922; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 0
      // 13c: sipush 22124
      // 13f: ldc2_w 5765989160628255550
      // 142: lload 2
      // 143: lxor
      // 144: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w 8793200971888647532
      // 14c: lload 2
      // 14d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w 8791107631618304430
      // 155: lload 2
      // 156: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w 8792463172792935543
      // 15e: lload 2
      // 15f: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w 8791584189226904165
      // 167: lload 2
      // 168: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 8791418049434119802
      // 170: lload 2
      // 171: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w 8793100669722048714
      // 179: lload 2
      // 17a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: checkcast net/minecraft/class_6880$class_6883
      // 182: ldc2_w 8791890008360357325
      // 185: lload 2
      // 186: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: checkcast net/minecraft/class_1792
      // 18e: astore 9
      // 190: sipush 14233
      // 193: ldc2_w 7102006072466705780
      // 196: lload 2
      // 197: lxor
      // 198: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/C_AE0E59.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: bipush 1
      // 19e: dup
      // 19f: pop2
      // 1a0: pop
      // 1a1: istore 4
      // 1a3: new it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap
      // 1a6: dup
      // 1a7: invokespecial it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.<init> ()V
      // 1aa: astore 6
      // 1ac: aload 0
      // 1ad: sipush 13304
      // 1b0: ldc2_w 1511789332593385132
      // 1b3: lload 2
      // 1b4: lxor
      // 1b5: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w 8791985318774445468
      // 1bd: lload 2
      // 1be: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ldc2_w 8791107631618304430
      // 1c6: lload 2
      // 1c7: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: dup
      // 1cd: astore 0
      // 1ce: iload 4
      // 1d0: ifne 1f4
      // 1d3: instanceof com/google/gson/JsonArray
      // 1d6: ifeq 311
      // 1d9: goto 1e6
      // 1dc: ldc2_w 8791183705999494615
      // 1df: lload 2
      // 1e0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: aload 0
      // 1e7: goto 1f4
      // 1ea: ldc2_w 8791183705999494615
      // 1ed: lload 2
      // 1ee: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: checkcast com/google/gson/JsonArray
      // 1f7: ldc2_w 8792163519490653389
      // 1fa: lload 2
      // 1fb: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: astore 0
      // 201: aload 0
      // 202: ldc2_w 8793237896731565218
      // 205: lload 2
      // 206: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ifeq 311
      // 20e: aload 0
      // 20f: ldc2_w 8792644283218436612
      // 212: lload 2
      // 213: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: checkcast com/google/gson/JsonElement
      // 21b: dup
      // 21c: astore 5
      // 21e: iload 4
      // 220: ifne 238
      // 223: instanceof com/google/gson/JsonObject
      // 226: ifeq 201
      // 229: goto 236
      // 22c: ldc2_w 8791183705999494615
      // 22f: lload 2
      // 230: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: aload 5
      // 238: checkcast com/google/gson/JsonObject
      // 23b: astore 5
      // 23d: aload 5
      // 23f: dup
      // 240: sipush 12049
      // 243: ldc2_w 7371239514764182089
      // 246: lload 2
      // 247: lxor
      // 248: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w 8793200971888647532
      // 250: lload 2
      // 251: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: ldc2_w 8791107631618304430
      // 259: lload 2
      // 25a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ldc2_w 8792463172792935543
      // 262: lload 2
      // 263: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w 8791584189226904165
      // 26b: lload 2
      // 26c: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: astore 5
      // 273: sipush 12425
      // 276: ldc2_w 3611875456403086809
      // 279: lload 2
      // 27a: lxor
      // 27b: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w 8791985318774445468
      // 283: lload 2
      // 284: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: ldc2_w 8791107631618304430
      // 28c: lload 2
      // 28d: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: ldc2_w 8791481073597837454
      // 295: lload 2
      // 296: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: istore 12
      // 29d: aload 6
      // 29f: ldc2_w 8791269484261212323
      // 2a2: lload 2
      // 2a3: invokedynamic D (JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: aload 5
      // 2aa: ldc2_w 8791333346208612058
      // 2ad: lload 2
      // 2ae: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: iload 12
      // 2b5: ldc2_w 8793022354514005667
      // 2b8: lload 2
      // 2b9: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: pop
      // 2bf: goto 201
      // 2c2: astore 5
      // 2c4: aload 1
      // 2c5: ldc2_w 8792825201465585633
      // 2c8: lload 2
      // 2c9: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C1821F; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc2_w 8792705804245307521
      // 2d1: lload 2
      // 2d2: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: sipush 13300
      // 2da: ldc2_w 2961960584937709223
      // 2dd: lload 2
      // 2de: lxor
      // 2df: invokedynamic c (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ldc2_w 8793200971888647532
      // 2e7: lload 2
      // 2e8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: bipush 5
      // 2ee: bipush 2
      // 2ef: ishr
      // 2f0: dup
      // 2f1: dup
      // 2f2: pop2
      // 2f3: anewarray 255
      // 2f6: bipush 1
      // 2f7: dup
      // 2f8: pop2
      // 2f9: dup
      // 2fa: bipush 3
      // 2fb: bipush 4
      // 2fc: iand
      // 2fd: bipush 1
      // 2fe: dup
      // 2ff: pop2
      // 300: aload 5
      // 302: aastore
      // 303: ldc2_w 8792925880058139457
      // 306: lload 2
      // 307: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_AE0E59.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: iload 4
      // 30e: ifeq 201
      // 311: new org/rusherhack/client/impl/C_6CC4C4
      // 314: dup
      // 315: aload 11
      // 317: iload 10
      // 319: aload 7
      // 31b: iload 8
      // 31d: aload 9
      // 31f: aload 6
      // 321: sipush 7213
      // 324: ldc2_w 4223244356884899521
      // 327: lload 2
      // 328: lxor
      // 329: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/C_AE0E59.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: bipush 1
      // 32f: dup
      // 330: pop2
      // 331: invokespecial org/rusherhack/client/impl/C_6CC4C4.<init> (Lnet/minecraft/class_1792;ILnet/minecraft/class_1792;ILnet/minecraft/class_1792;Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;I)V
      // 334: areturn
   }

   public void Ӈ(C_6CC4C4 var1) {
      long var2 = c ^ 119581420231223L;
      super.ý(var1);
      i<"Ø">(i<"r">(i<"D">(6907381169099088795L, var2), 6904752189251804440L, var2), 6905255693686147014L, var2);
   }

   static {
      d();
      long var11 = c ^ 83117563681734L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "p_Á¦;0\u0087OÈ|«\u0016\u00857¸ùÑ*°Ý¥»7\u0097\u0010UÐ\u009ed3GÊ1\u0011Áë\u0099VZ\u000fo8|_sS\u008bûºO\u0091äïUkåb¯O»±\u0000\rù\u000b\u00809ãæÈ5Þ}¬½,~G.0\u0019nPx«\u009cxf\u001eÕ£³\u0012Þ\b\nñÀ\u0010|\bb]j3X\u0080åL\u009eÕÓ\")Ý\u0018Ï\u00154ÎÍ<r5à\u0006ç\u00adùB\u0098\u009e±·)é\u009d\u0001\t°\u0018Õæ\r\u0084ÅÄÎp\u0097?W\u0091¢Ö+ùR\u0082Ø\u0099p\u0012W~(ê×Ã\u0091Ò\u009a\u001f_\\ýÕ\u0095N\u0007«Á\u0018ÕV\u009d»¥få\u009eõ\u0086Î\u0000ªï~«ïtÏ¤!4ì()y=XÓäYç¯\u0081\u0095\u0081\u0097XþN\u0003¹hTh\u001es\n\u0087!ÍÉ\u0012º£â\u0090Ánp\u0015uðß";
      int var19 = "p_Á¦;0\u0087OÈ|«\u0016\u00857¸ùÑ*°Ý¥»7\u0097\u0010UÐ\u009ed3GÊ1\u0011Áë\u0099VZ\u000fo8|_sS\u008bûºO\u0091äïUkåb¯O»±\u0000\rù\u000b\u00809ãæÈ5Þ}¬½,~G.0\u0019nPx«\u009cxf\u001eÕ£³\u0012Þ\b\nñÀ\u0010|\bb]j3X\u0080åL\u009eÕÓ\")Ý\u0018Ï\u00154ÎÍ<r5à\u0006ç\u00adùB\u0098\u009e±·)é\u009d\u0001\t°\u0018Õæ\r\u0084ÅÄÎp\u0097?W\u0091¢Ö+ùR\u0082Ø\u0099p\u0012W~(ê×Ã\u0091Ò\u009a\u001f_\\ýÕ\u0095N\u0007«Á\u0018ÕV\u009d»¥få\u009eõ\u0086Î\u0000ªï~«ïtÏ¤!4ì()y=XÓäYç¯\u0081\u0095\u0081\u0097XþN\u0003¹hTh\u001es\n\u0087!ÍÉ\u0012º£â\u0090Ánp\u0015uðß"
         .length();
      char var16 = 24;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = d(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     n = var20;
                     o = new String[10];
                     s = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "ÑÈ\u001b®-F5\b\u000fwà\u000bµ;ßV";
                     int var5 = "ÑÈ\u001b®-F5\b\u000fwà\u000bµ;ßV".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     q = var6;
                     r = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "`âÝÐ&·k\u009edøD\u008e\u0016\u009ad \u0092¬!¾1\u0016 \u0010Eñ\u0091\u009bò÷\u009fm\u0010è)ã\u0085\t\u007fßÉ\u0089È1Ôô\u009fÕÃ";
                  var19 = "`âÝÐ&·k\u009edøD\u008e\u0016\u009ad \u0092¬!¾1\u0016 \u0010Eñ\u0091\u009bò÷\u009fm\u0010è)ã\u0085\t\u007fßÉ\u0089È1Ôô\u009fÕÃ"
                     .length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static Exception b(Exception var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22364;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_AE0E59", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_AE0E59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16609;
      if (r[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = q[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])s.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_AE0E59", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         r[var3] = var15;
      }

      return r[var3];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_AE0E59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (A[var4] != null) {
         return var4;
      } else {
         Object var5 = z[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 20;
               case 2 -> 23;
               case 3 -> 38;
               case 4 -> 56;
               case 5 -> 25;
               case 6 -> 34;
               case 7 -> 6;
               case 8 -> 0;
               case 9 -> 37;
               case 10 -> 7;
               case 11 -> 17;
               case 12 -> 16;
               case 13 -> 52;
               case 14 -> 44;
               case 15 -> 1;
               case 16 -> 22;
               case 17 -> 32;
               case 18 -> 35;
               case 19 -> 41;
               case 20 -> 54;
               case 21 -> 2;
               case 22 -> 31;
               case 23 -> 47;
               case 24 -> 11;
               case 25 -> 27;
               case 26 -> 50;
               case 27 -> 10;
               case 28 -> 46;
               case 29 -> 59;
               case 30 -> 36;
               case 31 -> 48;
               case 32 -> 24;
               case 33 -> 29;
               case 34 -> 9;
               case 35 -> 61;
               case 36 -> 12;
               case 37 -> 33;
               case 38 -> 62;
               case 39 -> 8;
               case 40 -> 5;
               case 41 -> 26;
               case 42 -> 21;
               case 43 -> 51;
               case 44 -> 45;
               case 45 -> 4;
               case 46 -> 28;
               case 47 -> 30;
               case 48 -> 63;
               case 49 -> 40;
               case 50 -> 53;
               case 51 -> 3;
               case 52 -> 49;
               case 53 -> 19;
               case 54 -> 13;
               case 55 -> 60;
               case 56 -> 55;
               case 57 -> 57;
               case 58 -> 18;
               case 59 -> 14;
               case 60 -> 42;
               case 61 -> 58;
               case 62 -> 15;
               default -> 43;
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

            A[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      z[0] = "zftR<sf|v\u000e&gv\u007f=\u001f\"opzgR'kex=Ǹ";
      z[1] = "60TI&\u0005**V\u0015<\u0011:)\u001d\u00048\u0019<,GI=\u001d).\u001d\u0086";
      z[2] = void.class;
      A[2] = "java/lang/Void";
      z[3] = "M<2\u001c'6Q&0@=\"A%{Q9*G !\u001c<.R\"{\u0087";
      z[4] = "WE\u00004[OSX\u0000%FO\u0010WO2ASJXBo\\HJB\u0000\b[R\f~L+PEJ|O1";
      z[5] = "u5,}`\u0006i/.!z\u0012y,e0~\u001a\u007f)?}{\u001ej+e˓";
      z[6] = "\u0005qE)\u0000\u007f\u001by_fbc\u001cd";
      z[7] = "1\u0016\u001e?K::\u0019\u000fp*41\u0012\u000b*";
      z[8] = boolean.class;
      A[8] = "java/lang/Boolean";
      z[9] = ">8%:/a\"\"'f5u2!lw2f4d.{:s8$%:\u0014X>-";
      z[10] = "^b'y?ZUm66BBFj?\u007f";
      z[11] = "\u00060HO=\u0000s\u0010C@,O\u0012\u001eHK(\u0015f";
      z[12] = "\n/\u001a\u000f[A\u0006'\u001bD\u0012I\u001a/\u0019\u000fv]\u0006.2MYC\f.\u0003";
      z[13] = "(>GAr\u0010(>P\u001d~\u001f2uP\u0003~\n5\u0004\u0006\\-H";
      z[14] = "6h@\f\u001bZ6hWP\u0017U,#WN\u0017@+R\u0006\u001b@\u0003";
      z[15] = "\u0018gx\u0007\u0015k\u0018go[\u0019d\u0002,oE\u0019q\u0005];\u0010J0";
      z[16] = "C \u0014Ib\u0014](\u000e\u0006\u0003\u0011](\rF-\r";
      z[17] = int.class;
      A[17] = "java/lang/Integer";
      z[18] = "2\r\"uQ),\u00058:6(=\u001e5`\u0010.";
      z[19] = ":I\u0000sF\u0019&S\u0002/\\\r6PI>X\u00050U\u0013sU\u001c<\u0015\u00018U\u0018 I\u0002sY\u00031N\u000b8\u001a!:_\u00121Q";
      z[20] = "S$V\u0005t!O>TYn5_=\u001fHi&Yx]Da3U8V\u0005O\u0018S1VNt";
      z[21] = "}ldqecqde:,kmlgqH\u007fqmH-pmg";
      z[22] = "\u0002\u0012R\u0012~\u000e\u001e\bPNd\u001a\u000e\u000b\u001b_`\u0012\b\u000eA\u0012e\u0016\u001d\f\u001b̀";
      z[23] = "+^T\u0001\u001as'VUJS{;^W\u00017o'_vM\u0017y+E";
      z[24] = "\u0002z}\u001f43\tulP_'\u000b~{\ns0\u0006";
      z[25] = "\u0013)[m_A\u0013)L1SN\tbL/S[\u000e\u0013\u0018z\u0000\u001c";
      z[26] = "a0I\u0014\u0000\u0017e-I\u0005\u001d\u0017&\"\u0006\u0012\u001a\u000b|-\u000bO\u0001\u001cb!\u0004\u0015\u001dPG&\r\u0004\r\n:\r\t\u0015!\u000em*/\u0000\u001d\u0016E%\u0017";
      z[27] = "e$,JgZe$;\u0016kU\u007fo;\bk@x\u001en\\2\u0003/\"4\u0005y@Tw`\\9";
      z[28] = "2x\u0011'|e.b\u0013{fq>aXjab8$\u0003}g|.$%}|y3m#}g|.";
      z[29] = "\u001f9':\u001b\u0010\u0003#%f\u0001\u0004\u0013 nw\u0006\u0017\u0015e#{\u0004\b\u0011%$:\b\u0017\u0017>-q\u0007\u0011^\u00184f\u0000\u000b\u0017\b!d\u001d\u0010\u0002.";
      z[30] = "pcc\u000f<\u0000pctS0\u000fj(tM0\u001amY \u0018cZ";
      z[31] = "/dEi[4eo\u0005:6Ǯ\u00157\u0017b\u0006h$}\u001c\"U";
      z[32] = "\u0016\u0012\u0017Ocd\u001a\u0014\u0007V\u001f2K\r\"VD!\\\u0010\rB\u001fb\u0016O\rH`'KK\u0000-";
      z[33] = "\u0012\u0019V$GzY\u0007L2-lL\nO8->N\u0003TsOjUV\u001eB";
      z[34] = "1i|\u0014)\u0019cr2\u0012\u0010\u001f7}p+-D!}7J(\u0015g`\f";
      z[35] = "S\u001f\t[W.Y\u001dN\u0005(0R]sYG0R[7SJgU\u0010\u0007\\\u0010`G!";
      z[36] = "k\u000f;\\1b<\u0000j\u001cQez\u0007}I-c|jlD!;?\n>_o=\u0006";
      z[37] = "U\u001dTG#.^\u0003\u0016FBƂ;\nP\u0018?7D\fVB{R";
      z[38] = "\bBiI\u0013W\u0004DyPo\u0001U]\\P-\u0015_GRA\r\u0003S]\u0015D\u0005\u0014\b\\*QW\u0016X!";
      z[39] = "\u0012Y&k\u00059H_7\u0006ӶSM\u0003\"hRiHF:<9j\u0012[77[>\t\u000e}\u0006";
      z[40] = "3\u0005U\u007f\u000fVbMZ3jW/I(|WT\"\u000eIy\u0006\u0012?5B=ZR7JD;\u0000\u0016R_Tq\u0017J-YR+S/";
      z[41] = "\\*\u001f\u001f\fNDjW\u0005r[[j%SOOF-DV\u001e\t[\u0016";
      z[42] = "x\r\u00109R0\"\u0014\u0003>9`\u001bRKk_)d\u0017\u0016oRL$]E3\\3a\u0000A>9";
      z[43] = "Vr@o%\u001e\u0004i\u000ei\u001c\u001eTmv=l\u0002=+Bkp\u0007S)T<,~";
      z[44] = "qO'R7=1I}JFj)X+IF8+Q0\u0002$l0\u0004z3";
      z[45] = "\"O\u00070H_xI\u0016]ɽ5~@_m\u0019\u00044K\u001f>";
      z[46] = "hmg\u001aOL0a`\u001b2Q,}n\u001a2\u0003f9o\u0005MF;=b`\rGfdu\u001eL\u00047|\tYTX$6k\rO\rn\u0007";
      z[47] = "bd.-H\n8b?@ԅ`4a1\"\bY8g!;tY8e#+N\\}}w@";
      z[48] = "gZ\u001a\u0000j1=Q\rR\n=;G\u0017\nf\u000fl\nNR;XgZ\u001a\u0000j1=Q\rR\n1=T\u001d\tqf/\u0002\u001dm;9;V\u0017\u0004a2,\u0004w";
      z[49] = "\u0002\u0001\"q>9\u0017Fyq\u00015\u0006\u0007|vm\u0007RC&+:P\u0002\u0010s{e+U\u0002%{\u0001:WAmo{\"\u0017\tw\u0011";
      z[50] = "\u001b\u0005!IdO\u0017\u00031P\u0018\u0019F\u001a\u0014PY\u0010Wf7W(\u000bN\u00191QrO+";
      z[51] = "X0\u0001&\u00143\u000f\"W&p-\\'\u000e+\u001c\u001f\ba^vAH\u000ekP*\u00157K6T'p!Z4\u0004(\u000bvHb\u0004L";
      z[52] = "BW\u001bj\u0015G\u0010@H;oɻy\u0010\u00033\u000eTEP\u0005i\u0016%";
      z[53] = "f\u000eIt\u0019_s\\K$d\u000fd\u00183{T^o\u0001L>\tZbd\u0003'\u0018\u0002u]\u000f!\b\u001b\t";
      z[54] = "W\u0015VRvO\r\u0013G? %QMI]/\u0015\u0000\r\fEJE\u000f\u000fWZz\u0014OJO?";
      z[55] = "\u0007DQOZ\u000f\u001b\u0001D\u00046\u0011\u0006QE\u0012aC^\u0006\u001fC6N\u0006QL\u001e_\u0014\rF\u001e";
      z[56] = "pX@.(\u001acLC)VLvDT\u001fm\u001b !\u0011u-W*@\u0014$kJ\u0011";
      z[57] = "hFV{iz1JO8U+\n\u001a\u0016y3bu_K}>\u00075\u0015\u0018!0xpH\u001c,U";
      z[58] = "^\u0018\n$\u0018\u0005\u0014\u0013JwuĝdKOd\u0013^\u0019\u0000Q~\u0005";
      z[59] = "z}10&I}5skBNxbog\u0015\u001c 64;BIc1k4+\\$jk";
      z[60] = "\u0003s$ M\bCu~8<NRl&?Q4\u00024:1\u0007U\u0007e|,<\tM2-8R\u000b[eqA";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = z[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(A[var4]);
            z[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = A[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               z[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     z[var4] = var13;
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
               var12 = n(524171574939794L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = A[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               z[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(524171574939794L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     z[var4] = var19;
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
               var23 = n(524171574939794L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 214 && var8 != 'D' && var8 != 213) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_AE0E59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
