package org.rusherhack.client.impl;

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
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class C_6B247F implements IChunkProcessor$Processee {
   private static final long a = C_D10D50.a(5568389906975111635L, 7901507361550740106L, MethodHandles.lookup().lookupClass()).a(186624973740458L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[111];
   private static final String[] f = new String[111];

   private C_6B247F() {
   }

   private Pair<class_2338, class_2338> ȹ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6B247F.a J
      // 003: ldc2_w 111327340959427
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 198923197339503327
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: aload 4
      // 019: ifnull 071
      // 01c: astore 1
      // 01d: ldc2_w 198650351859506809
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 026: ldc2_w 204478465575825519
      // 029: lload 2
      // 02a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 1
      // 030: ldc2_w 199069809707587952
      // 033: lload 2
      // 034: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 198650351859506809
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 042: ldc2_w 204478465575825519
      // 045: lload 2
      // 046: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: aload 1
      // 04c: ldc2_w 200612492297166740
      // 04f: lload 2
      // 050: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w 200683060995483944
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 05e: ifne 070
      // 061: aconst_null
      // 062: areturn
      // 063: ldc2_w 203987234164226209
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 1
      // 071: dup
      // 072: ldc2_w 202039106768439383
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 07b: astore 9
      // 07d: ldc2_w 202209028129209036
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 086: astore 7
      // 088: ldc2_w 198650351859506809
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 091: ldc2_w 204478465575825519
      // 094: lload 2
      // 095: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 9
      // 09c: ldc2_w 199069809707587952
      // 09f: lload 2
      // 0a0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: astore 6
      // 0a7: ldc2_w 198650351859506809
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b0: ldc2_w 204478465575825519
      // 0b3: lload 2
      // 0b4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 7
      // 0bb: ldc2_w 199069809707587952
      // 0be: lload 2
      // 0bf: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: aload 6
      // 0c6: ldc2_w 198650351859506809
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cf: ldc2_w 204478465575825519
      // 0d2: lload 2
      // 0d3: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 9
      // 0da: ldc2_w 200612492297166740
      // 0dd: lload 2
      // 0de: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w 200683060995483944
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 0ec: istore 6
      // 0ee: ldc2_w 198650351859506809
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f7: ldc2_w 204478465575825519
      // 0fa: lload 2
      // 0fb: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: aload 7
      // 102: ldc2_w 200612492297166740
      // 105: lload 2
      // 106: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w 200683060995483944
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 114: istore 8
      // 116: iload 6
      // 118: aload 4
      // 11a: ifnull 16b
      // 11d: ifne 169
      // 120: goto 130
      // 123: ldc2_w 203987234164226209
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: checkcast net/minecraft/class_151
      // 12c: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12f: athrow
      // 130: iload 8
      // 132: aload 4
      // 134: ifnull 16b
      // 137: goto 147
      // 13a: ldc2_w 203987234164226209
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: ifne 169
      // 14a: goto 15a
      // 14d: ldc2_w 203987234164226209
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: aconst_null
      // 15b: areturn
      // 15c: ldc2_w 203987234164226209
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: checkcast net/minecraft/class_151
      // 165: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 168: athrow
      // 169: iload 8
      // 16b: aload 4
      // 16d: ifnull 1c4
      // 170: ifeq 1c3
      // 173: goto 183
      // 176: ldc2_w 203987234164226209
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast net/minecraft/class_151
      // 17f: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 182: athrow
      // 183: iload 6
      // 185: aload 4
      // 187: ifnull 1c4
      // 18a: goto 19a
      // 18d: ldc2_w 203987234164226209
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast net/minecraft/class_151
      // 196: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 199: athrow
      // 19a: ifeq 1c3
      // 19d: goto 1ad
      // 1a0: ldc2_w 203987234164226209
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: bipush 4
      // 1ae: bipush 5
      // 1af: ixor
      // 1b0: dup
      // 1b1: dup
      // 1b2: pop2
      // 1b3: goto 1c7
      // 1b6: ldc2_w 203987234164226209
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast net/minecraft/class_151
      // 1bf: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c2: athrow
      // 1c3: bipush 0
      // 1c4: bipush 1
      // 1c5: dup
      // 1c6: pop2
      // 1c7: istore 0
      // 1c8: iload 0
      // 1c9: aload 4
      // 1cb: ifnull 1ed
      // 1ce: ifeq 1eb
      // 1d1: goto 1e1
      // 1d4: ldc2_w 203987234164226209
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast net/minecraft/class_151
      // 1dd: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e0: athrow
      // 1e1: aload 9
      // 1e3: astore 0
      // 1e4: aload 7
      // 1e6: astore 10
      // 1e8: goto 21e
      // 1eb: iload 6
      // 1ed: ifeq 202
      // 1f0: aload 9
      // 1f2: goto 203
      // 1f5: ldc2_w 203987234164226209
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: checkcast net/minecraft/class_151
      // 1fe: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 201: athrow
      // 202: aload 1
      // 203: astore 0
      // 204: iload 8
      // 206: ifeq 21b
      // 209: aload 7
      // 20b: goto 21c
      // 20e: ldc2_w 203987234164226209
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: checkcast net/minecraft/class_151
      // 217: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21a: athrow
      // 21b: aload 1
      // 21c: astore 10
      // 21e: ldc2_w 198650351859506809
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 227: ldc2_w 204478465575825519
      // 22a: lload 2
      // 22b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: aload 0
      // 231: ldc2_w 202039106768439383
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 23a: ldc2_w 199069809707587952
      // 23d: lload 2
      // 23e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ldc2_w 198650351859506809
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 24c: ldc2_w 204478465575825519
      // 24f: lload 2
      // 250: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: aload 0
      // 256: ldc2_w 202039106768439383
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 25f: ldc2_w 200612492297166740
      // 262: lload 2
      // 263: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w 200683060995483944
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 271: aload 4
      // 273: ifnull 2ee
      // 276: ifne 2f1
      // 279: goto 289
      // 27c: ldc2_w 203987234164226209
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: checkcast net/minecraft/class_151
      // 285: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 288: athrow
      // 289: ldc2_w 198650351859506809
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 292: ldc2_w 204478465575825519
      // 295: lload 2
      // 296: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: aload 10
      // 29d: ldc2_w 202209028129209036
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 2a6: ldc2_w 199069809707587952
      // 2a9: lload 2
      // 2aa: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc2_w 198650351859506809
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b8: ldc2_w 204478465575825519
      // 2bb: lload 2
      // 2bc: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: aload 10
      // 2c3: ldc2_w 202209028129209036
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 2cc: ldc2_w 200612492297166740
      // 2cf: lload 2
      // 2d0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: ldc2_w 200683060995483944
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 2de: goto 2ee
      // 2e1: ldc2_w 203987234164226209
      // 2e4: lload 2
      // 2e5: pop2
      // 2e6: pop2
      // 2e7: checkcast net/minecraft/class_151
      // 2ea: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ed: athrow
      // 2ee: ifeq 300
      // 2f1: aconst_null
      // 2f2: areturn
      // 2f3: ldc2_w 203987234164226209
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: checkcast net/minecraft/class_151
      // 2fc: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ff: athrow
      // 300: new org/rusherhack/core/utils/Pair
      // 303: dup
      // 304: aload 0
      // 305: aload 10
      // 307: invokespecial org/rusherhack/core/utils/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 30a: areturn
   }

   private int ϳ(class_2338 param1, class_2338 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6B247F.a J
      // 003: ldc2_w 7941946943362
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: aload 2
      // 00a: astore 0
      // 00b: astore 2
      // 00c: ldc2_w -5511326355126469730
      // 00f: lload 3
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 015: bipush 3
      // 016: bipush 4
      // 017: iand
      // 018: bipush 1
      // 019: dup
      // 01a: pop2
      // 01b: istore 6
      // 01d: astore 5
      // 01f: ldc2_w -5512162917414981832
      // 022: lload 3
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 028: ldc2_w -5505907359703334610
      // 02b: lload 3
      // 02c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 1
      // 032: ldc2_w -5506093512677844256
      // 035: lload 3
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual net/minecraft/class_2338.method_10095 ()Lnet/minecraft/class_2338;
      // 03b: ldc2_w -5511738992802813903
      // 03e: lload 3
      // 03f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w -5512162917414981832
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -5505907359703334610
      // 050: lload 3
      // 051: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: aload 1
      // 057: ldc2_w -5506093512677844256
      // 05a: lload 3
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual net/minecraft/class_2338.method_10095 ()Lnet/minecraft/class_2338;
      // 060: ldc2_w -5509637893337813291
      // 063: lload 3
      // 064: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -5509702970500753303
      // 06c: lload 3
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 072: aload 5
      // 074: ifnull 15b
      // 077: ifne 108
      // 07a: goto 08a
      // 07d: ldc2_w -5506258341164021280
      // 080: lload 3
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: ldc2_w -5512162917414981832
      // 08d: lload 3
      // 08e: pop2
      // 08f: pop2
      // 090: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 093: ldc2_w -5505907359703334610
      // 096: lload 3
      // 097: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 0
      // 09d: ldc2_w -5506093512677844256
      // 0a0: lload 3
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual net/minecraft/class_2338.method_10095 ()Lnet/minecraft/class_2338;
      // 0a6: ldc2_w -5511738992802813903
      // 0a9: lload 3
      // 0aa: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc2_w -5512162917414981832
      // 0b2: lload 3
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b8: ldc2_w -5505907359703334610
      // 0bb: lload 3
      // 0bc: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 0
      // 0c2: ldc2_w -5506093512677844256
      // 0c5: lload 3
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual net/minecraft/class_2338.method_10095 ()Lnet/minecraft/class_2338;
      // 0cb: ldc2_w -5509637893337813291
      // 0ce: lload 3
      // 0cf: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w -5509702970500753303
      // 0d7: lload 3
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 0dd: aload 5
      // 0df: ifnull 15b
      // 0e2: goto 0f2
      // 0e5: ldc2_w -5506258341164021280
      // 0e8: lload 3
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: ifne 108
      // 0f5: goto 105
      // 0f8: ldc2_w -5506258341164021280
      // 0fb: lload 3
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: iinc 6 1
      // 108: ldc2_w -5512162917414981832
      // 10b: lload 3
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 111: ldc2_w -5505907359703334610
      // 114: lload 3
      // 115: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 1
      // 11b: ldc2_w -5509034996120465255
      // 11e: lload 3
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual net/minecraft/class_2338.method_10078 ()Lnet/minecraft/class_2338;
      // 124: ldc2_w -5511738992802813903
      // 127: lload 3
      // 128: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w -5512162917414981832
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 136: ldc2_w -5505907359703334610
      // 139: lload 3
      // 13a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 1
      // 140: ldc2_w -5509034996120465255
      // 143: lload 3
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual net/minecraft/class_2338.method_10078 ()Lnet/minecraft/class_2338;
      // 149: ldc2_w -5509637893337813291
      // 14c: lload 3
      // 14d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w -5509702970500753303
      // 155: lload 3
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 15b: aload 5
      // 15d: ifnull 244
      // 160: ifne 1f1
      // 163: goto 173
      // 166: ldc2_w -5506258341164021280
      // 169: lload 3
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: ldc2_w -5512162917414981832
      // 176: lload 3
      // 177: pop2
      // 178: pop2
      // 179: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17c: ldc2_w -5505907359703334610
      // 17f: lload 3
      // 180: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 0
      // 186: ldc2_w -5509034996120465255
      // 189: lload 3
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual net/minecraft/class_2338.method_10078 ()Lnet/minecraft/class_2338;
      // 18f: ldc2_w -5511738992802813903
      // 192: lload 3
      // 193: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w -5512162917414981832
      // 19b: lload 3
      // 19c: pop2
      // 19d: pop2
      // 19e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a1: ldc2_w -5505907359703334610
      // 1a4: lload 3
      // 1a5: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 0
      // 1ab: ldc2_w -5509034996120465255
      // 1ae: lload 3
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual net/minecraft/class_2338.method_10078 ()Lnet/minecraft/class_2338;
      // 1b4: ldc2_w -5509637893337813291
      // 1b7: lload 3
      // 1b8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ldc2_w -5509702970500753303
      // 1c0: lload 3
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 1c6: aload 5
      // 1c8: ifnull 244
      // 1cb: goto 1db
      // 1ce: ldc2_w -5506258341164021280
      // 1d1: lload 3
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast net/minecraft/class_151
      // 1d7: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1da: athrow
      // 1db: ifne 1f1
      // 1de: goto 1ee
      // 1e1: ldc2_w -5506258341164021280
      // 1e4: lload 3
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast net/minecraft/class_151
      // 1ea: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ed: athrow
      // 1ee: iinc 6 1
      // 1f1: ldc2_w -5512162917414981832
      // 1f4: lload 3
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fa: ldc2_w -5505907359703334610
      // 1fd: lload 3
      // 1fe: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 1
      // 204: ldc2_w -5508026175503655083
      // 207: lload 3
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual net/minecraft/class_2338.method_10072 ()Lnet/minecraft/class_2338;
      // 20d: ldc2_w -5511738992802813903
      // 210: lload 3
      // 211: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: ldc2_w -5512162917414981832
      // 219: lload 3
      // 21a: pop2
      // 21b: pop2
      // 21c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21f: ldc2_w -5505907359703334610
      // 222: lload 3
      // 223: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: aload 1
      // 229: ldc2_w -5508026175503655083
      // 22c: lload 3
      // 22d: pop2
      // 22e: pop2
      // 22f: invokevirtual net/minecraft/class_2338.method_10072 ()Lnet/minecraft/class_2338;
      // 232: ldc2_w -5509637893337813291
      // 235: lload 3
      // 236: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w -5509702970500753303
      // 23e: lload 3
      // 23f: pop2
      // 240: pop2
      // 241: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 244: aload 5
      // 246: ifnull 32d
      // 249: ifne 2da
      // 24c: goto 25c
      // 24f: ldc2_w -5506258341164021280
      // 252: lload 3
      // 253: pop2
      // 254: pop2
      // 255: checkcast net/minecraft/class_151
      // 258: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25b: athrow
      // 25c: ldc2_w -5512162917414981832
      // 25f: lload 3
      // 260: pop2
      // 261: pop2
      // 262: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 265: ldc2_w -5505907359703334610
      // 268: lload 3
      // 269: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: aload 0
      // 26f: ldc2_w -5508026175503655083
      // 272: lload 3
      // 273: pop2
      // 274: pop2
      // 275: invokevirtual net/minecraft/class_2338.method_10072 ()Lnet/minecraft/class_2338;
      // 278: ldc2_w -5511738992802813903
      // 27b: lload 3
      // 27c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w -5512162917414981832
      // 284: lload 3
      // 285: pop2
      // 286: pop2
      // 287: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28a: ldc2_w -5505907359703334610
      // 28d: lload 3
      // 28e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: aload 0
      // 294: ldc2_w -5508026175503655083
      // 297: lload 3
      // 298: pop2
      // 299: pop2
      // 29a: invokevirtual net/minecraft/class_2338.method_10072 ()Lnet/minecraft/class_2338;
      // 29d: ldc2_w -5509637893337813291
      // 2a0: lload 3
      // 2a1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w -5509702970500753303
      // 2a9: lload 3
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 2af: aload 5
      // 2b1: ifnull 32d
      // 2b4: goto 2c4
      // 2b7: ldc2_w -5506258341164021280
      // 2ba: lload 3
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: checkcast net/minecraft/class_151
      // 2c0: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c3: athrow
      // 2c4: ifne 2da
      // 2c7: goto 2d7
      // 2ca: ldc2_w -5506258341164021280
      // 2cd: lload 3
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: checkcast net/minecraft/class_151
      // 2d3: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d6: athrow
      // 2d7: iinc 6 1
      // 2da: ldc2_w -5512162917414981832
      // 2dd: lload 3
      // 2de: pop2
      // 2df: pop2
      // 2e0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e3: ldc2_w -5505907359703334610
      // 2e6: lload 3
      // 2e7: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: aload 1
      // 2ed: ldc2_w -5509200999426545576
      // 2f0: lload 3
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: invokevirtual net/minecraft/class_2338.method_10067 ()Lnet/minecraft/class_2338;
      // 2f6: ldc2_w -5511738992802813903
      // 2f9: lload 3
      // 2fa: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: ldc2_w -5512162917414981832
      // 302: lload 3
      // 303: pop2
      // 304: pop2
      // 305: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 308: ldc2_w -5505907359703334610
      // 30b: lload 3
      // 30c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: aload 1
      // 312: ldc2_w -5509200999426545576
      // 315: lload 3
      // 316: pop2
      // 317: pop2
      // 318: invokevirtual net/minecraft/class_2338.method_10067 ()Lnet/minecraft/class_2338;
      // 31b: ldc2_w -5509637893337813291
      // 31e: lload 3
      // 31f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: ldc2_w -5509702970500753303
      // 327: lload 3
      // 328: pop2
      // 329: pop2
      // 32a: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 32d: aload 5
      // 32f: ifnull 3c5
      // 332: ifne 3c3
      // 335: goto 345
      // 338: ldc2_w -5506258341164021280
      // 33b: lload 3
      // 33c: pop2
      // 33d: pop2
      // 33e: checkcast net/minecraft/class_151
      // 341: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 344: athrow
      // 345: ldc2_w -5512162917414981832
      // 348: lload 3
      // 349: pop2
      // 34a: pop2
      // 34b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 34e: ldc2_w -5505907359703334610
      // 351: lload 3
      // 352: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: aload 0
      // 358: ldc2_w -5509200999426545576
      // 35b: lload 3
      // 35c: pop2
      // 35d: pop2
      // 35e: invokevirtual net/minecraft/class_2338.method_10067 ()Lnet/minecraft/class_2338;
      // 361: ldc2_w -5511738992802813903
      // 364: lload 3
      // 365: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: ldc2_w -5512162917414981832
      // 36d: lload 3
      // 36e: pop2
      // 36f: pop2
      // 370: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 373: ldc2_w -5505907359703334610
      // 376: lload 3
      // 377: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: aload 0
      // 37d: ldc2_w -5509200999426545576
      // 380: lload 3
      // 381: pop2
      // 382: pop2
      // 383: invokevirtual net/minecraft/class_2338.method_10067 ()Lnet/minecraft/class_2338;
      // 386: ldc2_w -5509637893337813291
      // 389: lload 3
      // 38a: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: ldc2_w -5509702970500753303
      // 392: lload 3
      // 393: pop2
      // 394: pop2
      // 395: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 398: aload 5
      // 39a: ifnull 3c5
      // 39d: goto 3ad
      // 3a0: ldc2_w -5506258341164021280
      // 3a3: lload 3
      // 3a4: pop2
      // 3a5: pop2
      // 3a6: checkcast net/minecraft/class_151
      // 3a9: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ac: athrow
      // 3ad: ifne 3c3
      // 3b0: goto 3c0
      // 3b3: ldc2_w -5506258341164021280
      // 3b6: lload 3
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: checkcast net/minecraft/class_151
      // 3bc: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3bf: athrow
      // 3c0: iinc 6 1
      // 3c3: iload 6
      // 3c5: ireturn
   }

   @Override
   public void process(class_1923 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6B247F.a J
      // 003: ldc2_w 78771785686549
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 5338055818246930953
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w 5338909148153566895
      // 019: lload 3
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w 5332357551189948601
      // 022: lload 3
      // 023: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 1
      // 029: dup
      // 02a: ldc2_w 5332818267355892351
      // 02d: lload 3
      // 02e: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: swap
      // 034: ldc2_w 5332704805112372688
      // 037: lload 3
      // 038: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w 5339421243875639873
      // 040: lload 3
      // 041: invokedynamic X (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: dup
      // 047: astore 2
      // 048: ldc2_w 5341113394209390810
      // 04b: lload 3
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual net/minecraft/class_2818.method_12223 ()Z
      // 051: ifeq 062
      // 054: return
      // 055: ldc2_w 5332991669753344119
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: new java/util/ArrayList
      // 065: dup
      // 066: invokespecial java/util/ArrayList.<init> ()V
      // 069: astore 16
      // 06b: new java/util/ArrayList
      // 06e: dup
      // 06f: invokespecial java/util/ArrayList.<init> ()V
      // 072: astore 7
      // 074: aload 2
      // 075: ldc2_w 5332827202977505042
      // 078: lload 3
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual net/minecraft/class_2791.method_31607 ()I
      // 07e: istore 8
      // 080: bipush 5
      // 081: bipush 3
      // 082: ishr
      // 083: bipush 1
      // 084: dup
      // 085: pop2
      // 086: dup
      // 087: istore 9
      // 089: aload 2
      // 08a: ldc2_w 5339902097192874626
      // 08d: lload 3
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual net/minecraft/class_2791.method_12006 ()[Lnet/minecraft/class_2826;
      // 093: arraylength
      // 094: if_icmpge 675
      // 097: aload 2
      // 098: ldc2_w 5339902097192874626
      // 09b: lload 3
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual net/minecraft/class_2791.method_12006 ()[Lnet/minecraft/class_2826;
      // 0a1: iload 9
      // 0a3: aaload
      // 0a4: dup
      // 0a5: astore 10
      // 0a7: aload 5
      // 0a9: ifnull 690
      // 0ac: aload 5
      // 0ae: ifnull 0d6
      // 0b1: goto 0c1
      // 0b4: ldc2_w 5332991669753344119
      // 0b7: lload 3
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: ifnull 66d
      // 0c4: goto 0d4
      // 0c7: ldc2_w 5332991669753344119
      // 0ca: lload 3
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: aload 10
      // 0d6: ldc2_w 5340511241389525348
      // 0d9: lload 3
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual net/minecraft/class_2826.method_38292 ()Z
      // 0df: aload 5
      // 0e1: ifnull 132
      // 0e4: ifeq 10c
      // 0e7: goto 0f7
      // 0ea: ldc2_w 5332991669753344119
      // 0ed: lload 3
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast net/minecraft/class_151
      // 0f3: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f6: athrow
      // 0f7: aload 5
      // 0f9: ifnonnull 66d
      // 0fc: goto 10c
      // 0ff: ldc2_w 5332991669753344119
      // 102: lload 3
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: iload 8
      // 10e: iload 9
      // 110: sipush 20783
      // 113: ldc2_w 9211915315519033000
      // 116: lload 3
      // 117: lxor
      // 118: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_6B247F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: bipush 1
      // 11e: dup
      // 11f: pop2
      // 120: imul
      // 121: iadd
      // 122: goto 132
      // 125: ldc2_w 5332991669753344119
      // 128: lload 3
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: istore 11
      // 134: bipush 3
      // 135: bipush 4
      // 136: iand
      // 137: bipush 1
      // 138: dup
      // 139: pop2
      // 13a: dup
      // 13b: istore 12
      // 13d: sipush 14901
      // 140: ldc2_w 5136236488160142771
      // 143: lload 3
      // 144: lxor
      // 145: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_6B247F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: if_icmpge 66d
      // 150: bipush 5
      // 151: bipush 3
      // 152: ishr
      // 153: bipush 1
      // 154: dup
      // 155: pop2
      // 156: dup
      // 157: aload 5
      // 159: ifnull 094
      // 15c: istore 13
      // 15e: sipush 14901
      // 161: ldc2_w 5136236488160142771
      // 164: lload 3
      // 165: lxor
      // 166: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_6B247F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: if_icmpge 665
      // 171: new java/util/ArrayList
      // 174: dup
      // 175: invokespecial java/util/ArrayList.<init> ()V
      // 178: astore 14
      // 17a: bipush 2
      // 17b: bipush 5
      // 17c: iand
      // 17d: bipush 1
      // 17e: dup
      // 17f: pop2
      // 180: dup
      // 181: aload 5
      // 183: ifnull 14d
      // 186: istore 15
      // 188: sipush 14901
      // 18b: ldc2_w 5136236488160142771
      // 18e: lload 3
      // 18f: lxor
      // 190: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_6B247F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: bipush 1
      // 196: dup
      // 197: pop2
      // 198: if_icmpge 5ed
      // 19b: new net/minecraft/class_2338
      // 19e: dup
      // 19f: aload 1
      // 1a0: ldc2_w 5332818267355892351
      // 1a3: lload 3
      // 1a4: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: sipush 14901
      // 1ac: ldc2_w 5136236488160142771
      // 1af: lload 3
      // 1b0: lxor
      // 1b1: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_6B247F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: bipush 1
      // 1b7: dup
      // 1b8: pop2
      // 1b9: imul
      // 1ba: iload 12
      // 1bc: iadd
      // 1bd: iload 11
      // 1bf: iload 15
      // 1c1: iadd
      // 1c2: aload 1
      // 1c3: ldc2_w 5332704805112372688
      // 1c6: lload 3
      // 1c7: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: sipush 14901
      // 1cf: ldc2_w 5136236488160142771
      // 1d2: lload 3
      // 1d3: lxor
      // 1d4: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_6B247F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: bipush 1
      // 1da: dup
      // 1db: pop2
      // 1dc: imul
      // 1dd: iload 13
      // 1df: iadd
      // 1e0: invokespecial net/minecraft/class_2338.<init> (III)V
      // 1e3: astore 0
      // 1e4: ldc2_w 5339756800715097740
      // 1e7: lload 3
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 1ed: ldc2_w 5338122079357548470
      // 1f0: lload 3
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: getfield org/rusherhack/client/impl/Module_4CD29A.Ӑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f6: ldc2_w 5334113363616992313
      // 1f9: lload 3
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ff: checkcast java/lang/Boolean
      // 202: ldc2_w 5332431615977403690
      // 205: lload 3
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20b: aload 5
      // 20d: ifnull 5f8
      // 210: aload 5
      // 212: ifnull 289
      // 215: goto 225
      // 218: ldc2_w 5332991669753344119
      // 21b: lload 3
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast net/minecraft/class_151
      // 221: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 224: athrow
      // 225: ifeq 381
      // 228: goto 238
      // 22b: ldc2_w 5332991669753344119
      // 22e: lload 3
      // 22f: pop2
      // 230: pop2
      // 231: checkcast net/minecraft/class_151
      // 234: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 237: athrow
      // 238: ldc2_w 5338909148153566895
      // 23b: lload 3
      // 23c: pop2
      // 23d: pop2
      // 23e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 241: ldc2_w 5332357551189948601
      // 244: lload 3
      // 245: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: aload 0
      // 24b: ldc2_w 5338205970137960870
      // 24e: lload 3
      // 24f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w 5338909148153566895
      // 257: lload 3
      // 258: pop2
      // 259: pop2
      // 25a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25d: ldc2_w 5332357551189948601
      // 260: lload 3
      // 261: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: aload 0
      // 267: ldc2_w 5340870154025801538
      // 26a: lload 3
      // 26b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ldc2_w 5340946770665120254
      // 273: lload 3
      // 274: pop2
      // 275: pop2
      // 276: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 279: goto 289
      // 27c: ldc2_w 5332991669753344119
      // 27f: lload 3
      // 280: pop2
      // 281: pop2
      // 282: checkcast net/minecraft/class_151
      // 285: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 288: athrow
      // 289: aload 5
      // 28b: ifnull 304
      // 28e: ifeq 381
      // 291: goto 2a1
      // 294: ldc2_w 5332991669753344119
      // 297: lload 3
      // 298: pop2
      // 299: pop2
      // 29a: checkcast net/minecraft/class_151
      // 29d: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a0: athrow
      // 2a1: ldc2_w 5338909148153566895
      // 2a4: lload 3
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2aa: ldc2_w 5332357551189948601
      // 2ad: lload 3
      // 2ae: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 0
      // 2b4: ldc2_w 5340120835530866817
      // 2b7: lload 3
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 2bd: ldc2_w 5338205970137960870
      // 2c0: lload 3
      // 2c1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: ldc2_w 5338909148153566895
      // 2c9: lload 3
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cf: ldc2_w 5332357551189948601
      // 2d2: lload 3
      // 2d3: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: aload 0
      // 2d9: ldc2_w 5340120835530866817
      // 2dc: lload 3
      // 2dd: pop2
      // 2de: pop2
      // 2df: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 2e2: ldc2_w 5340870154025801538
      // 2e5: lload 3
      // 2e6: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: ldc2_w 5340946770665120254
      // 2ee: lload 3
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 2f4: goto 304
      // 2f7: ldc2_w 5332991669753344119
      // 2fa: lload 3
      // 2fb: pop2
      // 2fc: pop2
      // 2fd: checkcast net/minecraft/class_151
      // 300: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 303: athrow
      // 304: aload 5
      // 306: ifnull 35d
      // 309: ifeq 381
      // 30c: goto 31c
      // 30f: ldc2_w 5332991669753344119
      // 312: lload 3
      // 313: pop2
      // 314: pop2
      // 315: checkcast net/minecraft/class_151
      // 318: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31b: athrow
      // 31c: aload 6
      // 31e: aload 0
      // 31f: ldc2_w 5340120835530866817
      // 322: lload 3
      // 323: pop2
      // 324: pop2
      // 325: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 328: aload 5
      // 32a: ifnull 384
      // 32d: goto 33d
      // 330: ldc2_w 5332991669753344119
      // 333: lload 3
      // 334: pop2
      // 335: pop2
      // 336: checkcast net/minecraft/class_151
      // 339: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33c: athrow
      // 33d: aload 0
      // 33e: ldc2_w 5339801250819059697
      // 341: lload 3
      // 342: pop2
      // 343: pop2
      // 344: checkcast net/minecraft/class_2338
      // 347: checkcast net/minecraft/class_2338
      // 34a: invokevirtual org/rusherhack/client/impl/C_6B247F.ϳ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)I
      // 34d: goto 35d
      // 350: ldc2_w 5332991669753344119
      // 353: lload 3
      // 354: pop2
      // 355: pop2
      // 356: checkcast net/minecraft/class_151
      // 359: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35c: athrow
      // 35d: bipush 4
      // 35e: bipush 1
      // 35f: dup
      // 360: pop2
      // 361: if_icmpne 381
      // 364: aload 14
      // 366: aload 0
      // 367: ldc2_w 5334086480711264294
      // 36a: lload 3
      // 36b: pop2
      // 36c: pop2
      // 36d: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 370: pop
      // 371: goto 381
      // 374: ldc2_w 5332991669753344119
      // 377: lload 3
      // 378: pop2
      // 379: pop2
      // 37a: checkcast net/minecraft/class_151
      // 37d: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 380: athrow
      // 381: aload 6
      // 383: aload 0
      // 384: ldc2_w 5338010544147931837
      // 387: lload 3
      // 388: pop2
      // 389: pop2
      // 38a: checkcast net/minecraft/class_2338
      // 38d: invokevirtual org/rusherhack/client/impl/C_6B247F.ҧ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 390: dup
      // 391: astore 17
      // 393: aload 5
      // 395: ifnull 3db
      // 398: ifnonnull 3c0
      // 39b: goto 3ab
      // 39e: ldc2_w 5332991669753344119
      // 3a1: lload 3
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: checkcast net/minecraft/class_151
      // 3a7: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3aa: athrow
      // 3ab: aload 5
      // 3ad: ifnonnull 5e5
      // 3b0: goto 3c0
      // 3b3: ldc2_w 5332991669753344119
      // 3b6: lload 3
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: checkcast net/minecraft/class_151
      // 3bc: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3bf: athrow
      // 3c0: aload 17
      // 3c2: ldc2_w 5338257935814292130
      // 3c5: lload 3
      // 3c6: pop2
      // 3c7: pop2
      // 3c8: invokevirtual org/rusherhack/core/utils/Pair.getA ()Ljava/lang/Object;
      // 3cb: goto 3db
      // 3ce: ldc2_w 5332991669753344119
      // 3d1: lload 3
      // 3d2: pop2
      // 3d3: pop2
      // 3d4: checkcast net/minecraft/class_151
      // 3d7: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3da: athrow
      // 3db: checkcast net/minecraft/class_2338
      // 3de: astore 18
      // 3e0: aload 17
      // 3e2: ldc2_w 5339351538870678626
      // 3e5: lload 3
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: invokevirtual org/rusherhack/core/utils/Pair.getB ()Ljava/lang/Object;
      // 3eb: checkcast net/minecraft/class_2338
      // 3ee: astore 19
      // 3f0: aload 18
      // 3f2: ldc2_w 5338706493128747117
      // 3f5: lload 3
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 3fb: aload 19
      // 3fd: ldc2_w 5338706493128747117
      // 400: lload 3
      // 401: pop2
      // 402: pop2
      // 403: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 406: isub
      // 407: ldc2_w 5340817818861095649
      // 40a: lload 3
      // 40b: pop2
      // 40c: pop2
      // 40d: invokestatic java/lang/Math.abs (I)I
      // 410: bipush 5
      // 411: bipush 2
      // 412: ishr
      // 413: dup
      // 414: dup
      // 415: pop2
      // 416: aload 5
      // 418: ifnull 446
      // 41b: if_icmple 444
      // 41e: goto 42e
      // 421: ldc2_w 5332991669753344119
      // 424: lload 3
      // 425: pop2
      // 426: pop2
      // 427: checkcast net/minecraft/class_151
      // 42a: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42d: athrow
      // 42e: bipush 2
      // 42f: bipush 3
      // 430: ixor
      // 431: dup
      // 432: dup
      // 433: pop2
      // 434: goto 448
      // 437: ldc2_w 5332991669753344119
      // 43a: lload 3
      // 43b: pop2
      // 43c: pop2
      // 43d: checkcast net/minecraft/class_151
      // 440: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 443: athrow
      // 444: bipush 0
      // 445: bipush 1
      // 446: dup
      // 447: pop2
      // 448: pop
      // 449: aload 6
      // 44b: aload 18
      // 44d: aload 19
      // 44f: ldc2_w 5339801250819059697
      // 452: lload 3
      // 453: pop2
      // 454: pop2
      // 455: checkcast net/minecraft/class_2338
      // 458: checkcast net/minecraft/class_2338
      // 45b: invokevirtual org/rusherhack/client/impl/C_6B247F.ϳ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)I
      // 45e: bipush 2
      // 45f: bipush 1
      // 460: dup
      // 461: pop2
      // 462: aload 5
      // 464: ifnull 4a8
      // 467: if_icmpeq 48f
      // 46a: goto 47a
      // 46d: ldc2_w 5332991669753344119
      // 470: lload 3
      // 471: pop2
      // 472: pop2
      // 473: checkcast net/minecraft/class_151
      // 476: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 479: athrow
      // 47a: aload 5
      // 47c: ifnonnull 5e5
      // 47f: goto 48f
      // 482: ldc2_w 5332991669753344119
      // 485: lload 3
      // 486: pop2
      // 487: pop2
      // 488: checkcast net/minecraft/class_151
      // 48b: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48e: athrow
      // 48f: bipush 0
      // 490: bipush 1
      // 491: dup
      // 492: pop2
      // 493: pop
      // 494: bipush 2
      // 495: bipush 5
      // 496: iand
      // 497: bipush 1
      // 498: goto 4a8
      // 49b: ldc2_w 5332991669753344119
      // 49e: lload 3
      // 49f: pop2
      // 4a0: pop2
      // 4a1: checkcast net/minecraft/class_151
      // 4a4: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a7: athrow
      // 4a8: dup
      // 4a9: pop2
      // 4aa: istore 20
      // 4ac: aload 19
      // 4ae: bipush 3
      // 4af: bipush 2
      // 4b0: ishr
      // 4b1: bipush 1
      // 4b2: dup
      // 4b3: pop2
      // 4b4: ldc2_w 5332321850705314356
      // 4b7: lload 3
      // 4b8: invokedynamic o (Ljava/lang/Object;ZJJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_6B247F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: dup
      // 4be: astore 21
      // 4c0: arraylength
      // 4c1: istore 22
      // 4c3: bipush 3
      // 4c4: bipush 4
      // 4c5: iand
      // 4c6: bipush 1
      // 4c7: dup
      // 4c8: pop2
      // 4c9: dup
      // 4ca: istore 23
      // 4cc: iload 22
      // 4ce: if_icmpge 5a9
      // 4d1: aload 21
      // 4d3: iload 23
      // 4d5: aaload
      // 4d6: astore 24
      // 4d8: aload 6
      // 4da: aload 24
      // 4dc: ldc2_w 5338010544147931837
      // 4df: lload 3
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast net/minecraft/class_2338
      // 4e5: invokevirtual org/rusherhack/client/impl/C_6B247F.ҧ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 4e8: dup
      // 4e9: astore 24
      // 4eb: aload 5
      // 4ed: ifnull 690
      // 4f0: aload 5
      // 4f2: ifnull 548
      // 4f5: goto 505
      // 4f8: ldc2_w 5332991669753344119
      // 4fb: lload 3
      // 4fc: pop2
      // 4fd: pop2
      // 4fe: checkcast net/minecraft/class_151
      // 501: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 504: athrow
      // 505: ifnonnull 52d
      // 508: goto 518
      // 50b: ldc2_w 5332991669753344119
      // 50e: lload 3
      // 50f: pop2
      // 510: pop2
      // 511: checkcast net/minecraft/class_151
      // 514: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 517: athrow
      // 518: aload 5
      // 51a: ifnonnull 5a1
      // 51d: goto 52d
      // 520: ldc2_w 5332991669753344119
      // 523: lload 3
      // 524: pop2
      // 525: pop2
      // 526: checkcast net/minecraft/class_151
      // 529: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52c: athrow
      // 52d: aload 24
      // 52f: ldc2_w 5338257935814292130
      // 532: lload 3
      // 533: pop2
      // 534: pop2
      // 535: invokevirtual org/rusherhack/core/utils/Pair.getA ()Ljava/lang/Object;
      // 538: goto 548
      // 53b: ldc2_w 5332991669753344119
      // 53e: lload 3
      // 53f: pop2
      // 540: pop2
      // 541: checkcast net/minecraft/class_151
      // 544: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 547: athrow
      // 548: checkcast net/minecraft/class_2338
      // 54b: astore 25
      // 54d: aload 24
      // 54f: ldc2_w 5339351538870678626
      // 552: lload 3
      // 553: pop2
      // 554: pop2
      // 555: invokevirtual org/rusherhack/core/utils/Pair.getB ()Ljava/lang/Object;
      // 558: checkcast net/minecraft/class_2338
      // 55b: astore 24
      // 55d: aload 6
      // 55f: aload 25
      // 561: aload 24
      // 563: ldc2_w 5339801250819059697
      // 566: lload 3
      // 567: pop2
      // 568: pop2
      // 569: checkcast net/minecraft/class_2338
      // 56c: checkcast net/minecraft/class_2338
      // 56f: invokevirtual org/rusherhack/client/impl/C_6B247F.ϳ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)I
      // 572: aload 5
      // 574: ifnull 5a6
      // 577: bipush 2
      // 578: bipush 1
      // 579: dup
      // 57a: pop2
      // 57b: if_icmpne 5a1
      // 57e: goto 58e
      // 581: ldc2_w 5332991669753344119
      // 584: lload 3
      // 585: pop2
      // 586: pop2
      // 587: checkcast net/minecraft/class_151
      // 58a: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58d: athrow
      // 58e: iinc 20 1
      // 591: goto 5a1
      // 594: ldc2_w 5332991669753344119
      // 597: lload 3
      // 598: pop2
      // 599: pop2
      // 59a: checkcast net/minecraft/class_151
      // 59d: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a0: athrow
      // 5a1: iinc 23 1
      // 5a4: iload 23
      // 5a6: goto 4cc
      // 5a9: iload 20
      // 5ab: aload 5
      // 5ad: ifnull 5ea
      // 5b0: bipush 2
      // 5b1: bipush 1
      // 5b2: dup
      // 5b3: pop2
      // 5b4: if_icmplt 5e5
      // 5b7: goto 5c7
      // 5ba: ldc2_w 5332991669753344119
      // 5bd: lload 3
      // 5be: pop2
      // 5bf: pop2
      // 5c0: checkcast net/minecraft/class_151
      // 5c3: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c6: athrow
      // 5c7: aload 16
      // 5c9: aload 19
      // 5cb: ldc2_w 5334086480711264294
      // 5ce: lload 3
      // 5cf: pop2
      // 5d0: pop2
      // 5d1: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 5d4: pop
      // 5d5: goto 5e5
      // 5d8: ldc2_w 5332991669753344119
      // 5db: lload 3
      // 5dc: pop2
      // 5dd: pop2
      // 5de: checkcast net/minecraft/class_151
      // 5e1: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e4: athrow
      // 5e5: iinc 15 2
      // 5e8: iload 15
      // 5ea: goto 188
      // 5ed: aload 14
      // 5ef: ldc2_w 5339696267446453084
      // 5f2: lload 3
      // 5f3: pop2
      // 5f4: pop2
      // 5f5: invokevirtual java/util/ArrayList.size ()I
      // 5f8: aload 5
      // 5fa: ifnull 662
      // 5fd: ldc2_w 5339756800715097740
      // 600: lload 3
      // 601: pop2
      // 602: pop2
      // 603: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 606: ldc2_w 5340412869317090258
      // 609: lload 3
      // 60a: pop2
      // 60b: pop2
      // 60c: getfield org/rusherhack/client/impl/Module_4CD29A.ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 60f: ldc2_w 5334113363616992313
      // 612: lload 3
      // 613: pop2
      // 614: pop2
      // 615: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 618: checkcast java/lang/Integer
      // 61b: ldc2_w 5340053730482248406
      // 61e: lload 3
      // 61f: pop2
      // 620: pop2
      // 621: invokevirtual java/lang/Integer.intValue ()I
      // 624: bipush 2
      // 625: bipush 1
      // 626: dup
      // 627: pop2
      // 628: idiv
      // 629: if_icmplt 65d
      // 62c: goto 63c
      // 62f: ldc2_w 5332991669753344119
      // 632: lload 3
      // 633: pop2
      // 634: pop2
      // 635: checkcast net/minecraft/class_151
      // 638: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63b: athrow
      // 63c: aload 7
      // 63e: aload 14
      // 640: ldc2_w 5341030166568754967
      // 643: lload 3
      // 644: pop2
      // 645: pop2
      // 646: checkcast java/util/Collection
      // 649: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 64c: pop
      // 64d: goto 65d
      // 650: ldc2_w 5332991669753344119
      // 653: lload 3
      // 654: pop2
      // 655: pop2
      // 656: checkcast net/minecraft/class_151
      // 659: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65c: athrow
      // 65d: iinc 13 1
      // 660: iload 13
      // 662: goto 15e
      // 665: iinc 12 1
      // 668: iload 12
      // 66a: goto 13d
      // 66d: iinc 9 1
      // 670: iload 9
      // 672: goto 089
      // 675: ldc2_w 5339756800715097740
      // 678: lload 3
      // 679: pop2
      // 67a: pop2
      // 67b: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 67e: ldc2_w 5339979304260020380
      // 681: lload 3
      // 682: pop2
      // 683: pop2
      // 684: getfield org/rusherhack/client/impl/Module_4CD29A.ÿ Lorg/rusherhack/core/setting/NumberSetting;
      // 687: ldc2_w 5334113363616992313
      // 68a: lload 3
      // 68b: pop2
      // 68c: pop2
      // 68d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 690: checkcast java/lang/Integer
      // 693: ldc2_w 5340053730482248406
      // 696: lload 3
      // 697: pop2
      // 698: pop2
      // 699: invokevirtual java/lang/Integer.intValue ()I
      // 69c: dup
      // 69d: istore 9
      // 69f: bipush 2
      // 6a0: bipush 1
      // 6a1: dup
      // 6a2: pop2
      // 6a3: idiv
      // 6a4: istore 10
      // 6a6: new java/util/ArrayList
      // 6a9: dup
      // 6aa: invokespecial java/util/ArrayList.<init> ()V
      // 6ad: astore 11
      // 6af: aload 16
      // 6b1: ldc2_w 5338356898233905242
      // 6b4: lload 3
      // 6b5: pop2
      // 6b6: pop2
      // 6b7: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 6ba: astore 12
      // 6bc: aload 12
      // 6be: ldc2_w 5339586799814085384
      // 6c1: lload 3
      // 6c2: pop2
      // 6c3: pop2
      // 6c4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6c9: ifeq 85f
      // 6cc: aload 12
      // 6ce: ldc2_w 5339216409406674753
      // 6d1: lload 3
      // 6d2: pop2
      // 6d3: pop2
      // 6d4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6d9: checkcast net/minecraft/class_2338
      // 6dc: astore 13
      // 6de: bipush 3
      // 6df: bipush 3
      // 6e0: ixor
      // 6e1: bipush 1
      // 6e2: dup
      // 6e3: pop2
      // 6e4: istore 14
      // 6e6: aload 16
      // 6e8: ldc2_w 5338356898233905242
      // 6eb: lload 3
      // 6ec: pop2
      // 6ed: pop2
      // 6ee: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 6f1: aload 5
      // 6f3: ifnull 8fc
      // 6f6: astore 15
      // 6f8: aload 15
      // 6fa: ldc2_w 5339586799814085384
      // 6fd: lload 3
      // 6fe: pop2
      // 6ff: pop2
      // 700: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 705: ifeq 82e
      // 708: aload 15
      // 70a: ldc2_w 5339216409406674753
      // 70d: lload 3
      // 70e: pop2
      // 70f: pop2
      // 710: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 715: checkcast net/minecraft/class_2338
      // 718: astore 0
      // 719: aload 13
      // 71b: aload 0
      // 71c: ldc2_w 5334173261849450995
      // 71f: lload 3
      // 720: pop2
      // 721: pop2
      // 722: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 725: aload 5
      // 727: ifnull 830
      // 72a: aload 5
      // 72c: ifnull 772
      // 72f: goto 73f
      // 732: ldc2_w 5332991669753344119
      // 735: lload 3
      // 736: pop2
      // 737: pop2
      // 738: checkcast net/minecraft/class_151
      // 73b: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73e: athrow
      // 73f: ifeq 764
      // 742: goto 752
      // 745: ldc2_w 5332991669753344119
      // 748: lload 3
      // 749: pop2
      // 74a: pop2
      // 74b: checkcast net/minecraft/class_151
      // 74e: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 751: athrow
      // 752: aload 15
      // 754: goto 6fa
      // 757: ldc2_w 5332991669753344119
      // 75a: lload 3
      // 75b: pop2
      // 75c: pop2
      // 75d: checkcast net/minecraft/class_151
      // 760: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 763: athrow
      // 764: aload 11
      // 766: aload 0
      // 767: ldc2_w 5341174071885274567
      // 76a: lload 3
      // 76b: pop2
      // 76c: pop2
      // 76d: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 772: aload 5
      // 774: ifnull 7bb
      // 777: ifeq 79c
      // 77a: goto 78a
      // 77d: ldc2_w 5332991669753344119
      // 780: lload 3
      // 781: pop2
      // 782: pop2
      // 783: checkcast net/minecraft/class_151
      // 786: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 789: athrow
      // 78a: aload 15
      // 78c: goto 6fa
      // 78f: ldc2_w 5332991669753344119
      // 792: lload 3
      // 793: pop2
      // 794: pop2
      // 795: checkcast net/minecraft/class_151
      // 798: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79b: athrow
      // 79c: aload 0
      // 79d: ldc2_w 5338706493128747117
      // 7a0: lload 3
      // 7a1: pop2
      // 7a2: pop2
      // 7a3: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 7a6: aload 13
      // 7a8: ldc2_w 5338706493128747117
      // 7ab: lload 3
      // 7ac: pop2
      // 7ad: pop2
      // 7ae: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 7b1: isub
      // 7b2: ldc2_w 5340817818861095649
      // 7b5: lload 3
      // 7b6: pop2
      // 7b7: pop2
      // 7b8: invokestatic java/lang/Math.abs (I)I
      // 7bb: aload 5
      // 7bd: ifnull 81b
      // 7c0: iload 9
      // 7c2: if_icmple 7e7
      // 7c5: goto 7d5
      // 7c8: ldc2_w 5332991669753344119
      // 7cb: lload 3
      // 7cc: pop2
      // 7cd: pop2
      // 7ce: checkcast net/minecraft/class_151
      // 7d1: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d4: athrow
      // 7d5: aload 15
      // 7d7: goto 6fa
      // 7da: ldc2_w 5332991669753344119
      // 7dd: lload 3
      // 7de: pop2
      // 7df: pop2
      // 7e0: checkcast net/minecraft/class_151
      // 7e3: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e6: athrow
      // 7e7: new net/minecraft/class_2338
      // 7ea: dup
      // 7eb: aload 0
      // 7ec: ldc2_w 5340677584654652452
      // 7ef: lload 3
      // 7f0: pop2
      // 7f1: pop2
      // 7f2: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 7f5: aload 13
      // 7f7: ldc2_w 5338706493128747117
      // 7fa: lload 3
      // 7fb: pop2
      // 7fc: pop2
      // 7fd: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 800: aload 0
      // 801: ldc2_w 5339021527174109214
      // 804: lload 3
      // 805: pop2
      // 806: pop2
      // 807: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 80a: invokespecial net/minecraft/class_2338.<init> (III)V
      // 80d: aload 13
      // 80f: ldc2_w 5339005836049916577
      // 812: lload 3
      // 813: pop2
      // 814: pop2
      // 815: checkcast net/minecraft/class_2382
      // 818: invokevirtual net/minecraft/class_2382.method_19455 (Lnet/minecraft/class_2382;)I
      // 81b: i2d
      // 81c: dup2
      // 81d: dstore 17
      // 81f: iload 9
      // 821: i2d
      // 822: dcmpg
      // 823: ifgt 6f8
      // 826: iinc 14 1
      // 829: aload 5
      // 82b: ifnonnull 6f8
      // 82e: iload 14
      // 830: aload 5
      // 832: ifnull 859
      // 835: iload 9
      // 837: if_icmpge 6bc
      // 83a: goto 84a
      // 83d: ldc2_w 5332991669753344119
      // 840: lload 3
      // 841: pop2
      // 842: pop2
      // 843: checkcast net/minecraft/class_151
      // 846: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 849: athrow
      // 84a: aload 11
      // 84c: aload 13
      // 84e: ldc2_w 5337942039750102232
      // 851: lload 3
      // 852: pop2
      // 853: pop2
      // 854: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 859: pop
      // 85a: aload 5
      // 85c: ifnonnull 6bc
      // 85f: aload 16
      // 861: aload 11
      // 863: ldc2_w 5339454234863029527
      // 866: lload 3
      // 867: pop2
      // 868: pop2
      // 869: checkcast java/util/Collection
      // 86c: invokevirtual java/util/ArrayList.removeAll (Ljava/util/Collection;)Z
      // 86f: aload 16
      // 871: aload 7
      // 873: ldc2_w 5341030166568754967
      // 876: lload 3
      // 877: pop2
      // 878: pop2
      // 879: checkcast java/util/Collection
      // 87c: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 87f: ldc2_w 5339756800715097740
      // 882: lload 3
      // 883: pop2
      // 884: pop2
      // 885: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 888: bipush 5
      // 889: bipush 2
      // 88a: ishr
      // 88b: dup
      // 88c: dup
      // 88d: pop2
      // 88e: ldc2_w 5340224492013331621
      // 891: lload 3
      // 892: pop2
      // 893: pop2
      // 894: putfield org/rusherhack/client/impl/Module_4CD29A.Ը Z
      // 897: pop2
      // 898: ldc2_w 5339756800715097740
      // 89b: lload 3
      // 89c: pop2
      // 89d: pop2
      // 89e: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 8a1: ldc2_w 5333098281329930807
      // 8a4: lload 3
      // 8a5: pop2
      // 8a6: pop2
      // 8a7: getfield org/rusherhack/client/impl/Module_4CD29A.ʨ Ljava/util/List;
      // 8aa: aload 1
      // 8ab: invokedynamic test (Lnet/minecraft/class_1923;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_6B247F.lambda$process$0 (Lnet/minecraft/class_1923;Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 8b0: ldc2_w 5340478689356097790
      // 8b3: lload 3
      // 8b4: pop2
      // 8b5: pop2
      // 8b6: checkcast java/util/function/Predicate
      // 8b9: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 8be: ldc2_w 5339756800715097740
      // 8c1: lload 3
      // 8c2: pop2
      // 8c3: pop2
      // 8c4: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 8c7: ldc2_w 5333098281329930807
      // 8ca: lload 3
      // 8cb: pop2
      // 8cc: pop2
      // 8cd: getfield org/rusherhack/client/impl/Module_4CD29A.ʨ Ljava/util/List;
      // 8d0: aload 16
      // 8d2: ldc2_w 5333329365571657769
      // 8d5: lload 3
      // 8d6: pop2
      // 8d7: pop2
      // 8d8: checkcast java/util/Collection
      // 8db: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 8e0: pop2
      // 8e1: ldc2_w 5339756800715097740
      // 8e4: lload 3
      // 8e5: pop2
      // 8e6: pop2
      // 8e7: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 8ea: ldc2_w 5340618053794264603
      // 8ed: lload 3
      // 8ee: pop2
      // 8ef: pop2
      // 8f0: getfield org/rusherhack/client/impl/Module_4CD29A.ԃ Lorg/rusherhack/core/setting/EnumSetting;
      // 8f3: ldc2_w 5334113363616992313
      // 8f6: lload 3
      // 8f7: pop2
      // 8f8: pop2
      // 8f9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8fc: checkcast org/rusherhack/client/impl/Enum_389E80
      // 8ff: ldc2_w 5332665140642697591
      // 902: lload 3
      // 903: pop2
      // 904: pop2
      // 905: getstatic org/rusherhack/client/impl/Enum_389E80.QUADS Lorg/rusherhack/client/impl/Enum_389E80;
      // 908: ldc2_w 5338559878613357604
      // 90b: lload 3
      // 90c: pop2
      // 90d: pop2
      // 90e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 911: ifeq 9fc
      // 914: new org/rusherhack/client/impl/render/C_1DE792
      // 917: dup
      // 918: invokespecial org/rusherhack/client/impl/render/C_1DE792.<init> ()V
      // 91b: astore 12
      // 91d: aload 16
      // 91f: ldc2_w 5338356898233905242
      // 922: lload 3
      // 923: pop2
      // 924: pop2
      // 925: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 928: dup
      // 929: astore 13
      // 92b: ldc2_w 5339586799814085384
      // 92e: lload 3
      // 92f: pop2
      // 930: pop2
      // 931: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 936: ifeq 9d2
      // 939: aload 13
      // 93b: ldc2_w 5339216409406674753
      // 93e: lload 3
      // 93f: pop2
      // 940: pop2
      // 941: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 946: checkcast net/minecraft/class_2338
      // 949: astore 14
      // 94b: aload 13
      // 94d: dconst_0
      // 94e: aload 12
      // 950: dup_x2
      // 951: dconst_0
      // 952: dup2
      // 953: dup2_x2
      // 954: dconst_1
      // 955: dup2
      // 956: dup2_x2
      // 957: ldc2_w 5340758633512970318
      // 95a: lload 3
      // 95b: pop2
      // 95c: pop2
      // 95d: invokestatic net/minecraft/class_259.method_1081 (DDDDDD)Lnet/minecraft/class_265;
      // 960: ldc2_w 5333241728107725356
      // 963: lload 3
      // 964: pop2
      // 965: pop2
      // 966: invokevirtual net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 969: aload 14
      // 96b: ldc2_w 5338471266157036377
      // 96e: lload 3
      // 96f: pop2
      // 970: pop2
      // 971: checkcast net/minecraft/class_2338
      // 974: invokevirtual net/minecraft/class_238.method_996 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_238;
      // 977: ldc2_w 5333298224108658555
      // 97a: lload 3
      // 97b: pop2
      // 97c: pop2
      // 97d: checkcast net/minecraft/class_238
      // 980: invokevirtual org/rusherhack/client/impl/render/C_1DE792.ȯ (Lnet/minecraft/class_238;)V
      // 983: dconst_0
      // 984: dup2
      // 985: dconst_1
      // 986: dup2
      // 987: dup2_x2
      // 988: ldc2_w 5340758633512970318
      // 98b: lload 3
      // 98c: pop2
      // 98d: pop2
      // 98e: invokestatic net/minecraft/class_259.method_1081 (DDDDDD)Lnet/minecraft/class_265;
      // 991: ldc2_w 5333241728107725356
      // 994: lload 3
      // 995: pop2
      // 996: pop2
      // 997: invokevirtual net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 99a: aload 14
      // 99c: ldc2_w 5340120835530866817
      // 99f: lload 3
      // 9a0: pop2
      // 9a1: pop2
      // 9a2: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 9a5: ldc2_w 5338471266157036377
      // 9a8: lload 3
      // 9a9: pop2
      // 9aa: pop2
      // 9ab: checkcast net/minecraft/class_2338
      // 9ae: invokevirtual net/minecraft/class_238.method_996 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_238;
      // 9b1: ldc2_w 5333298224108658555
      // 9b4: lload 3
      // 9b5: pop2
      // 9b6: pop2
      // 9b7: checkcast net/minecraft/class_238
      // 9ba: invokevirtual org/rusherhack/client/impl/render/C_1DE792.ȯ (Lnet/minecraft/class_238;)V
      // 9bd: aload 5
      // 9bf: ifnull 9fb
      // 9c2: goto 92b
      // 9c5: ldc2_w 5332991669753344119
      // 9c8: lload 3
      // 9c9: pop2
      // 9ca: pop2
      // 9cb: checkcast net/minecraft/class_151
      // 9ce: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d1: athrow
      // 9d2: aload 12
      // 9d4: ldc2_w 5333964679429239779
      // 9d7: lload 3
      // 9d8: pop2
      // 9d9: pop2
      // 9da: invokevirtual org/rusherhack/client/impl/render/C_1DE792.Ҭ ()V
      // 9dd: ldc2_w 5339756800715097740
      // 9e0: lload 3
      // 9e1: pop2
      // 9e2: pop2
      // 9e3: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 9e6: ldc2_w 5338397357566196386
      // 9e9: lload 3
      // 9ea: pop2
      // 9eb: pop2
      // 9ec: getfield org/rusherhack/client/impl/Module_4CD29A.ɒ Ljava/util/HashMap;
      // 9ef: aload 1
      // 9f0: aload 12
      // 9f2: ldc2_w 5339564387623365816
      // 9f5: lload 3
      // 9f6: pop2
      // 9f7: pop2
      // 9f8: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 9fb: pop
      // 9fc: return
   }

   private Pair<class_2338, class_2338> ҧ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6B247F.a J
      // 003: ldc2_w 127274917045435
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5712076044431443801
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 1
      // 019: ldc2_w -5715373210784277794
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: checkcast net/minecraft/class_2338
      // 022: invokevirtual org/rusherhack/client/impl/C_6B247F.ȹ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 025: dup
      // 026: astore 0
      // 027: aload 4
      // 029: ifnull 068
      // 02c: ifnull 04e
      // 02f: goto 03f
      // 032: ldc2_w -5716013717893281063
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 0
      // 040: areturn
      // 041: ldc2_w -5716013717893281063
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 5
      // 050: aload 1
      // 051: ldc2_w -5713414267297908177
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 05a: ldc2_w -5715373210784277794
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_2338
      // 063: invokevirtual org/rusherhack/client/impl/C_6B247F.ȹ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 066: dup
      // 067: astore 0
      // 068: aload 4
      // 06a: ifnull 0a9
      // 06d: ifnull 08f
      // 070: goto 080
      // 073: ldc2_w -5716013717893281063
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: aload 0
      // 081: areturn
      // 082: ldc2_w -5716013717893281063
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: aload 5
      // 091: aload 1
      // 092: ldc2_w -5713253132614498124
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 09b: ldc2_w -5715373210784277794
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_2338
      // 0a4: invokevirtual org/rusherhack/client/impl/C_6B247F.ȹ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 0a7: dup
      // 0a8: astore 0
      // 0a9: aload 4
      // 0ab: ifnull 0ee
      // 0ae: ifnull 0d0
      // 0b1: goto 0c1
      // 0b4: ldc2_w -5716013717893281063
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: areturn
      // 0c3: ldc2_w -5716013717893281063
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast net/minecraft/class_151
      // 0cc: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cf: athrow
      // 0d0: aload 5
      // 0d2: aload 1
      // 0d3: bipush 2
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: pop2
      // 0d7: ldc2_w -5716059814866119375
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual net/minecraft/class_2338.method_10086 (I)Lnet/minecraft/class_2338;
      // 0e0: ldc2_w -5715373210784277794
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_2338
      // 0e9: invokevirtual org/rusherhack/client/impl/C_6B247F.ȹ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 0ec: dup
      // 0ed: astore 0
      // 0ee: aload 4
      // 0f0: ifnull 131
      // 0f3: ifnull 115
      // 0f6: goto 106
      // 0f9: ldc2_w -5716013717893281063
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 0
      // 107: areturn
      // 108: ldc2_w -5716013717893281063
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: aload 5
      // 117: aload 1
      // 118: bipush 2
      // 119: bipush 1
      // 11a: dup
      // 11b: pop2
      // 11c: ldc2_w -5712410627126283299
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: invokevirtual net/minecraft/class_2338.method_10087 (I)Lnet/minecraft/class_2338;
      // 125: ldc2_w -5715373210784277794
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_2338
      // 12e: invokevirtual org/rusherhack/client/impl/C_6B247F.ȹ (Lnet/minecraft/class_2338;)Lorg/rusherhack/core/utils/Pair;
      // 131: areturn
   }

   @Override
   public boolean isActive() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6B247F.a J
      // 03: ldc2_w 2899404698012
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2710551779197693312
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 2707760154738747653
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 1b: aload 3
      // 1c: ifnull 3b
      // 1f: ifnull bd
      // 22: goto 32
      // 25: ldc2_w 2705487639430209534
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: ldc2_w 2707760154738747653
      // 35: lload 1
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 3b: ldc2_w 2710690379512207902
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 44: aload 3
      // 45: ifnull c1
      // 48: ifeq bd
      // 4b: goto 5b
      // 4e: ldc2_w 2705487639430209534
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: ldc2_w 2707760154738747653
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: getstatic org/rusherhack/client/impl/Module_4CD29A.Ǌ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 64: ldc2_w 2705058031008354837
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: getfield org/rusherhack/client/impl/Module_4CD29A.Ȫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6d: ldc2_w 2706618092795945904
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 76: checkcast java/lang/Boolean
      // 79: ldc2_w 2704938560382065315
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 82: aload 3
      // 83: ifnull c1
      // 86: goto 96
      // 89: ldc2_w 2705487639430209534
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast net/minecraft/class_151
      // 92: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95: athrow
      // 96: ifeq bd
      // 99: goto a9
      // 9c: ldc2_w 2705487639430209534
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: checkcast net/minecraft/class_151
      // a5: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a8: athrow
      // a9: bipush 5
      // aa: bipush 2
      // ab: ishr
      // ac: dup
      // ad: dup
      // ae: pop2
      // af: ireturn
      // b0: ldc2_w 2705487639430209534
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/impl/C_6B247F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: bipush 0
      // be: bipush 1
      // bf: dup
      // c0: pop2
      // c1: ireturn
   }

   static {
      a();
      long var0 = a ^ 81480792753276L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "Á\u0013\u0001®Ã®è\u000b\u0089\bÙ~Xl÷K";
      int var7 = "Á\u0013\u0001®Ã®è\u000b\u0089\bÙ~Xl÷K".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)((int)(var10 >>> 56)),
               (byte)((int)(var10 >>> 48)),
               (byte)((int)(var10 >>> 40)),
               (byte)((int)(var10 >>> 32)),
               (byte)((int)(var10 >>> 24)),
               (byte)((int)(var10 >>> 16)),
               (byte)((int)(var10 >>> 8)),
               (byte)((int)var10)
            }
         );
         long var10004 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[2];
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5515;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_6B247F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6B247F" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 53;
               case 1 -> 29;
               case 2 -> 41;
               case 3 -> 24;
               case 4 -> 6;
               case 5 -> 14;
               case 6 -> 17;
               case 7 -> 51;
               case 8 -> 56;
               case 9 -> 7;
               case 10 -> 4;
               case 11 -> 46;
               case 12 -> 32;
               case 13 -> 18;
               case 14 -> 2;
               case 15 -> 39;
               case 16 -> 35;
               case 17 -> 38;
               case 18 -> 27;
               case 19 -> 30;
               case 20 -> 34;
               case 21 -> 19;
               case 22 -> 23;
               case 23 -> 60;
               case 24 -> 28;
               case 25 -> 61;
               case 26 -> 26;
               case 27 -> 16;
               case 28 -> 12;
               case 29 -> 44;
               case 30 -> 36;
               case 31 -> 22;
               case 32 -> 3;
               case 33 -> 45;
               case 34 -> 13;
               case 35 -> 8;
               case 36 -> 15;
               case 37 -> 58;
               case 38 -> 1;
               case 39 -> 5;
               case 40 -> 50;
               case 41 -> 10;
               case 42 -> 9;
               case 43 -> 25;
               case 44 -> 43;
               case 45 -> 11;
               case 46 -> 0;
               case 47 -> 20;
               case 48 -> 59;
               case 49 -> 55;
               case 50 -> 62;
               case 51 -> 49;
               case 52 -> 63;
               case 53 -> 42;
               case 54 -> 48;
               case 55 -> 52;
               case 56 -> 47;
               case 57 -> 40;
               case 58 -> 31;
               case 59 -> 57;
               case 60 -> 21;
               case 61 -> 33;
               case 62 -> 54;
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
      e[0] = "n:7B\u0014yr 5\u001e\u000emb#~\u000f\ned&$B\u000faq$~Ӗ";
      e[1] = "F>@&5\u000bF>Wz9\u0004\\uWd9\u0011[\u0004\u0005=i";
      e[2] = "tYa\u0017A\u0016hCcK[\u0002x@(Z\\\u0011~\u0005u\\G\u0017rEa\u0017`\u0006o_oWT";
      e[3] = "b\u001b\tW}\fi\u0014\u0018\u0018\u001c\u0002b\u001f\u001cB";
      e[4] = "4:Bb)l( @>3x8#\u000b/7p>&Qb2t+$\u000b̼";
      e[5] = "ViOjOw]f^%2oNaWl";
      e[6] = "B@ihj+IOx'\u0006(GMzh*";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "\u001f#h`Rf\u00039j<Hr\u0013:!-Lz\u0015?{`I~\u0000=!Ɵ";
      e[9] = "M[hPC>QAj\fY*AB!\u001d^9G\u0007|\u001bE?KGhPs$MEj\u001f_\u0018G]{\u0017_,";
      e[10] = "\u0018$<(\u001f\b\u0004>>t\u0005\u001c\u0014=ue\u0001\u0014\u00128/(\f\r\u001ex=c\f\t\u0002$>(\u0000\u0012\u0013#7cC)\u00181<j\b\u001c\u0015:>K\u0002\u0019\u0002:>";
      e[11] = "l\u000f6\u0012v\u0001l\u000f!Nz\u000evD!Pz\u001bq5t\u000f#";
      e[12] = "% qZT)% f\u0006X&?kf\u0018X38\u001a7G\nx";
      e[13] = "\u00058\u0016B*F\u00058\u0001\u001e&I\u001fs\u0001\u0000&\\\u0018\u0002PZ\u007f\u001f";
      e[14] = "\u0019:w%dw\u0019:`yhx\u0003q`ghm\u0004\u00000:9";
      e[15] = "%F\n%^x%F\u001dyRw?\r\u001dgRb8|L=\u0006";
      e[16] = "amMm<%amZ10*{&Z/0?|W\bzc~";
      e[17] = ")]\u0019&g#5G\u001bz}7%DPky?#A\n&t&/\u00019dz4'C\r";
      e[18] = "\u0014\u0002\u001e3\u001c\u0004\n\n\u0004|s\u0003\f\u0002\u0011\u001e[\u0002\n";
      e[19] = "Y\\He\u0002[EFJ9\u0018OUE\u0001(\u001cGS@[e\u0019CFB\u00019\u0015@RK]eՑ";
      e[20] = void.class;
      f[20] = "java/lang/Void";
      e[21] = "5XQxel)BS$\u007fx9A\u00185{p?DBx~t*F\u0018Њ";
      e[22] = "Ss\nf=3Ss\u001d:1<I8\u001d$1)NIOqbi";
      e[23] = int.class;
      f[23] = "java/lang/Integer";
      e[24] = "_u)\u0005\fOCo+Y\u0016[Sl`H\u0012SUi:\u0005Հ";
      e[25] = "3|<mA:\u0005Y<mVf\tV&&Vx\tC!W\u0007'[\bi";
      e[26] = "H\te{O!H\tr'C.RBr9C;U3#f\u001a";
      e[27] = "\u001d\u0011\u000482S\u0003\u0019\u001ewPO\u0004\u0004";
      e[28] = "\u0012(drSw\f ~=>m\u0014%wp\tk\u0017'";
      e[29] = "w\u00076}$Bw\u0007!!(MmL!?(Xj=pkx\u0013";
      e[30] = "J:?Kr`J:(\u0017~oPq(\t~zW\u0000y]-?";
      e[31] = "w{/5{\u0007is5z3\u0007sy-=:\u001c3J+11\u001b~{-1";
      e[32] = "\u0000\u00164\u0005\u0019\u000b\u001c\f6Y\u0003\u001f\f\u000f}H\u0004\f\nJ N\u001f\n\u0006\n4\u0005.\u0010\u001a\t\u0000N\u001f\n\u0006\n4";
      e[33] = "7Oc``z+Ua<zn;V*-}}=\u0013w+f{1Sc`\\z5_a<Aj,Im u";
      e[34] = "x}2',dsr#hOift";
      e[35] = "5\n4}\u001f15\n#!\u0013>/A#?\u0013+(0rfK";
      e[36] = double.class;
      f[36] = "java/lang/Double";
      e[37] = "\"{m>aZ>aob{N.b$s|]('\u007fdzC>'Zqz]";
      e[38] = "q-\u001aV2\ro%\u0000\u0019T\u0019h$!Vl";
      e[39] = "{}P\u0002X$euJM?%tnG\u0017\u0019#";
      e[40] = "\u0018n\u001dLXy.K\u001dLO%\"D\u0007\u0007O;\"Q\u0000v\u001eoq\u0014H";
      e[41] = "/\u000eX=~2$\u0001Ir\u001901\nI9\"";
      e[42] = "\u001fQ\u0006{R[\u001fQ\u0011'^T\u0005\u001a\u00119^A\u0002k@f\u0007\u0000";
      e[43] = "_R\u0001e}\"_R\u00169q-E\u0019\u0016'q8BhA{'}";
      e[44] = "\u000b:\u001d`J>\u001e&P./o\f5-*E6\u0003 _u_b^Y\u0010\u007f\u00177P7N,Ag`";
      e[45] = "\n\u001fTs\u000f\u0018\u0018\t\bsoӎf\u0016S0S\u0003X\u001e\u0017.\u0000j";
      e[46] = "!\u001eYto\u0017qD\u0000c\u0014\u0016i[\u000bmo{*LRjm\tuV\u00067\u0014F\u007f\u001eS9z\u0018,H\u0003\t";
      e[47] = "k[4)b\f7Eo![\u001c?V\u000f-?\u000e?*k.k\u0010+X44?MR";
      e[48] = "\\\\h7V\u0001H\u0006~.8%lqH\u00178\u0011UT\u007f\"E\u0005\u000fBf";
      e[49] = "\u000eRLmC<^\b\u0015z85R\u0016\u0017wT\u0007\u0006RO!\u0005P\u000eRLmC<^\b\u0015z8";
      e[50] = "L=p\u000e:s\u001a:wT[#C5pS\f|\u001bh-?4/\\dtS91Y2";
      e[51] = "\u001eF\u0002(\u001f\u0012HA\u0005r~B\u0011N\u0002u)\u001dI\u0013^\u0019\u0011N\u000e\u001f\u0006u\u001cP\u000bI";
      e[52] = "R\u0012z>\u000bD^N:?iVZCbl>\u0001\u0005\u001e9\u0000VHJD\u007fi\fY\u0004\u0016";
      e[53] = "laj!\u0018hjf1'}ȯ\u0003+mq\u0000mo{7(\u0017\u0016>um{Mx`&;+}vop(r\u0010*`s4J";
      e[54] = "KE\u0018{\u0013rK^B\u001dțCE\u000fC`Q/\u0015U\u001aw*:\u001d\u000b\u0013z\u00148\u0018E\u001e\u001d";
      e[55] = "Lq(i<\u000b\u000bzrj^\u001d\u0017&}d7\u0011.(}t3wM.!8n\u0019\u0013}wh^";
      e[56] = "\fmk:JqXqv{{i\bqff\u0017[\\4>>{m\\4by\u0011o\u000509\u0001";
      e[57] = "\u001d[9T\fmA\u001a=Tkȯ#\\|O\u0000p\\\bjSR";
      e[58] = "L\u0014p\u001e{l\\\u0014|\u001cAxA\b^\u0017%\u0011O\te\u0018'|Q\u0007g\u0011A,B\\&C/r\u0011\nvs";
      e[59] = "\u0003/X\u0011\u0003M\u00119\u0004\u0011cȘo*]\u0012\u0007G\u0005(\u0004\u0016\\?\u0002p\u001d\u0017\n\u0001\n4\u0003Dc";
      e[60] = "\u0000\nr+X\u0016PP+<#\u001f\\N)1O-\b\nqf\u001dz^P7jC\u0016SN2<#K\t\t4-O\u001bSP#V";
      e[61] = "~H4ip{,\u00170w\u001cdp[4rpV&\u001ej-#\u0001rE*)|m\u007f[/\u007f\u001c";
      e[62] = "f#:\u001a,e:b>\u001aKʥX{p\u0005&?%kp\t$";
      e[63] = "J\re}dbJ\u0016?\u001b4S\r\u0001lu79\u001e\r}\u001b%-\u001c\u0011oq6!\r\u007f";
      e[64] = "pjK/\b=dl\u0017ln$y/\u001aq\u0002\u0016/c@'TA)<B'^/wo\u0014wn";
      e[65] = "D\u0017?N\u0015 T\u00173L/'H\u0002?]B\u001cKg<AR7T[5LE!%Z7\u001b\u001emK\u0004dMN]";
      e[66] = "om9:HL?7`-3E3)b _wgm8y\b 17|{SL<)y-3";
      e[67] = "bx\u0018KV?>9\u001cK1Ք\\$^^V.%x\\\u0002Z";
      e[68] = "u\u001bTq$~)ZPqCԮK\u001f\u00011r.%ARg\"";
      e[69] = "S\u001awG\bb\u0003@.Psk\u000f^,]\u001fY[\u001at\u0004L\u000eS\u001awG\bb\u0003@.Ps";
      e[70] = "t^s\u001dy:(\u001fw\u001d\u001eӍJ\u0001w\u000f%jt\u000e;\u000fp";
      e[71] = "3&+)|(c|r>\u0007!obp3k\u0013;&(k7D3&+)|(c|r>\u0007";
      e[72] = "`>\u0015\u001b\u0019M2a\u0011\u0005uRn-\u0015\u0000\u0019`:kO]N7>>MVEY`m\u001b\u0006u";
      e[73] = "E\u0012V;~3P\u000e\u001bu\u001bbB\u001d//\u007f\u000bL\u001c\u0014 }fR\u0012\u0016)\u001b6AIW{uh\u0012\u001f\u0007K";
      e[74] = "&TC\t-=f\u0002N\u0003L86\u0013\u001f\u0002 \nb_AZq]4\r\u0001Y,19\u0013\u0004\u000fL29\u0011C\u0005 ?'\u0014\u0015e";
      e[75] = "F5\u0006|7UV5\n~\rC@#\u001dxlN\\E[{=K^7\u0004ai\u0016'x\u000e)<\u0018I&]\u007fl(";
      e[76] = "&\u001da5\u0016#)\u0005rqx:*\u0003\u000fb\u001a-|\u0018co\u0004(*x`o\u0006o \u0014mq\u00039@";
      e[77] = "\u0015WY;DJH\u001aWo*L\u001fVEdF~K\u0012\u0015:*Q\u0016\u0011\u001boTS\u000f[@\u0003RMI\u0014I}PT\u0003O%{N\u0012LF[yWX\u0017*]g\u0011\u0017\u001eT_~[LrRA8\u0014E\fPXrO)\nN\u001e=FW\bWTf*@\u0012G\u001e2W\u0014\u000eZ_\u0003";
      e[78] = "G\u0010g\u001at\u001c\u0013\fz[E\u0004C\fjF)6\u0017I3\u0019E\\AH;\u0011+\u0002\u0012\u001ek!";
      e[79] = "\u0012L%kpQ[Hr,\u0013]N\n|3\u007fo\u0019H&n+8I\f!d)\u0001_\u0012f2\u0013\t\u001bMa/\u007fYA\u0014vTzXNM-).DS\f\u001c";
      e[80] = "J\u001aJV{'\u0010\u000b\u0004\u0004\u0002+\u0018\u0016[[n\u0019EV\n\u0003\u0002!\u0017\u0014\u0007\\n,\t\u0011Q<m,\u000bV[P`2\u000e\u0000;_m.\t\u0006A\r2*\u0017j";
      e[81] = "\u0003O\u001215{\u0001J\\<R*\u0017ZdZh/JEW(75\u001e\u0018.";
      e[82] = " \u001eAu\"Wa\u0005@wM]$\u0018>p'\u0015:\u001dL/=Agd\u0004 }F \u0016[:)\u001bY^Tz.\\+\u0001N.s%";
      e[83] = "ME\u001c3\u00145XYQ}qwKCK=\u001cDBB,!\u001c\u007fM@A?\u0012}D&\u0011,I<\u0016HO\u007f\u001fl&";
      e[84] = "\u000brA\u001d\u001dq[(\u0018\nfxW6\u001a\u0007\nJ\u0003rB_Z\u001d\u000brA\u001d\u001dq[(\u0018\nf";
      e[85] = "CG0S}\u0019\u0013\u001diD\u0006\u0010\u001f\u0003kIj\"KG1\u0010>u\u001d\u001du\u0012f\u0019\u0010\u0003pD\u0006";
      e[86] = "R{C*]@\u0002!\u001a=&I\u000e?\u00180J{Z{@h\u001c,R{C*]@\u0002!\u001a=&";
      e[87] = "xO2o\u0019ybD$4t`o\u000e$\u000bNl2\u001d!y\u0011vf@X";
      e[88] = "\u00110\u00103XkMq\u00143?ü/o\u0014!\u0004;\u0011`X!Q";
      e[89] = "\u000e\f\u0017\r>\n\\S\u0013\u0013R\u0015\u0000\u001f\u0017\u0016>'TYOIlp\u0016X\u000eK8\u0013\t\b\u001a\u0017R";
      e[90] = "YhLi(6\t2\u0015~S?\u0005,\u0017s?\rQhO$oZYhLi(6\t2\u0015~S";
      e[91] = "\u000f\" \u0019\u0001y\u0004$e\u0016ju\u0012!\u0000\u000e\u000ei\u0019]1\u0005\u0014(\u00141<\u001b\u0011~t";
      e[92] = "ZWyWisOK4\u0019\f0PF$'c)O\b)Kn7J^I";
      e[93] = "C\u0015n\u0017;\u0016Y\u001exLV\tP_B\u001e&\u00159\u0019kKgYWG8\u001d7i";
      e[94] = "[\u0003m^qH[\u001878γyUI6E3\u0015\u0005\u0013oRHH\\JpC$\u0018\u0006\u0013g8'\u001b\u001aMmT*\u0005\u001f\u001b\r";
      e[95] = "s\u0007(W\n%/F,WmƇM\u0000+\u0015\u0015\"-\\j\u0011\u0015";
      e[96] = "QT\nE>9SQDHYhEA\u007f.cm\u0018^O\\<wL\u00036";
      e[97] = ";\u0004\u0018>jna\u0015Vl\u0013bi\b\t3\u007fP4OSl\u00136<O\u0014/\u007fff\u0016\u0003T\"==K\n=k9j\fi";
      e[98] = "\t\u000eAoYlUOEo>ɖ7N\u0001h\u0001cE\u000f\u001ai\u0003";
      e[99] = "0\u0016qf)\u0017%\n<(LN'\u0018;\u007f0H!u;'&K6\n!,0\u0010[";
      e[100] = "m>]!z\u0013m%\u0007GӬ\"ct\u0006:8N3._-C[;pV }Y>>[G";
      e[101] = "n\u007f\u001c\rYF~\u007f\u0010\u000fcRcc{Z\t\u000blv\t\u0005\u0013_1\u000fF\u000f[\n?a\u0018\\\rZ\u000f";
      e[102] = "su\u0011~\rJ/4\u0015~jӲMrTe\u0001W2&ByS";
      e[103] = "\u0014-\u001c1@\u0002E)\u0000%yԢ/|]>\u000bUJ;\u001d3\u000bm";
      e[104] = "C\u0003\u0007sw\u0018\u0013Y^d\f\u0011\u001fG\\i`#K\u0003\u0004>3t\u001dYB2l\u0018\u0010GGd\fEJ\u0000Au`\u0015\u0010YV\u000e";
      e[105] = "[\u0018z\u0006dV\u0018Q4V[\u0007\u001fucX4\u0002\tE\u0004\n4^U\u0019jTg\b\u0005)";
      e[106] = "uV?M7{%\ffZLr)\u0012dW @}_8\rq\u00178_\u007f]2+4\u0011cILx&\u00108P u8\u0015n0";
      e[107] = "N;U\rc\u0007Br\u001cG\u0002\u001eOKLC~EF7@\u001f>D";
      e[108] = "9XI\u001db\u0004-\u0002_\u0004\f\u0014-AL\u0002wynV\u0015\u0005u\u000b1LAX\fD;\u0004\u0014Vb\u001ahRDf";
      e[109] = "\u001eZ8kv*\u001c\u0003<0\u000e%\u0012\u001fahb\u0017NR?\u000f?xD\u001ezco\"\u001d\t\u0001n7y\u001b\u001bkln}@c";
      e[110] = "yE\nC0;)\u001fSTK2%\u0001QY'\u0000qE\u000b\u0000wW'\u001fO\u0002+;*\u0001JTK";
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
               var12 = b(234824203255434L, 0L);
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
               var23 = b(234824203255434L, 0L);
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
               var23 = b(234824203255434L, 0L);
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
         if (var8 != 'E' && var8 != 196 && var8 != 'h' && var8 != 'K') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6B247F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
