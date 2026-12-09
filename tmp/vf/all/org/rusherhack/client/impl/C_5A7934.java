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
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10090;
import net.minecraft.class_1043;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_9334;
import net.minecraft.class_10093.class_331;
import org.rusherhack.client.C_A49CA6;
import org.rusherhack.local.LocalAccess;

public final class C_5A7934 extends C_A49CA6 {
   private final class_1799 Ĵ;
   private static final WeakHashMap<String, Long> ȱ;
   private boolean ʯ;
   private static final class_10090 ϣ;
   private long ŋ;
   private static final long a = C_D10D50.a(4220480202977200058L, 5914071297851178948L, MethodHandles.lookup().lookupClass()).a(158735850187307L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] n = new Object[172];
   private static final String[] o = new String[172];

   public void Œ(class_331 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A7934.a J
      // 003: ldc2_w 86682526744474
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4932401397671608302
      // 00b: lload 2
      // 00c: invokedynamic n (JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: iload 4
      // 01a: ifne 059
      // 01d: ldc2_w -4922354218786468043
      // 020: lload 2
      // 021: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifnull 057
      // 029: goto 036
      // 02c: ldc2_w -4931790905420740407
      // 02f: lload 2
      // 030: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 5
      // 038: ldc2_w -4922354218786468043
      // 03b: lload 2
      // 03c: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -4933304099533965290
      // 044: lload 2
      // 045: invokedynamic K (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: goto 057
      // 04d: ldc2_w -4931790905420740407
      // 050: lload 2
      // 051: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 5
      // 059: bipush 3
      // 05a: bipush 3
      // 05b: ixor
      // 05c: aload 5
      // 05e: dup_x1
      // 05f: aload 5
      // 061: aconst_null
      // 062: dup_x1
      // 063: ldc2_w -4920780324448951918
      // 066: lload 2
      // 067: invokedynamic g (Ljava/lang/Object;Lnet/minecraft/class_2960;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -4922354218786468043
      // 06f: lload 2
      // 070: invokedynamic g (Ljava/lang/Object;Lnet/minecraft/class_1043;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: dup_x1
      // 079: ldc2_w -4918087450993397904
      // 07c: lload 2
      // 07d: invokedynamic g (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -4918924968649762906
      // 085: lload 2
      // 086: invokedynamic g (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: iload 4
      // 08d: ifne 0d6
      // 090: aload 1
      // 091: ifnonnull 0ac
      // 094: goto 0a1
      // 097: ldc2_w -4931790905420740407
      // 09a: lload 2
      // 09b: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: return
      // 0a2: ldc2_w -4931790905420740407
      // 0a5: lload 2
      // 0a6: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 5
      // 0ae: aload 5
      // 0b0: sipush 19448
      // 0b3: ldc2_w 8480191432961840523
      // 0b6: lload 2
      // 0b7: lxor
      // 0b8: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: dup_x1
      // 0be: bipush 1
      // 0bf: dup
      // 0c0: pop2
      // 0c1: ldc2_w -4918924968649762906
      // 0c4: lload 2
      // 0c5: invokedynamic g (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: bipush 1
      // 0cb: dup
      // 0cc: pop2
      // 0cd: ldc2_w -4918087450993397904
      // 0d0: lload 2
      // 0d1: invokedynamic g (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w -4931959094272285126
      // 0d9: lload 2
      // 0da: invokedynamic y (JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: dup
      // 0e0: bipush 3
      // 0e1: bipush 5
      // 0e2: iand
      // 0e3: dup
      // 0e4: dup
      // 0e5: pop2
      // 0e6: iadd
      // 0e7: ldc2_w -4931959094272285126
      // 0ea: lload 2
      // 0eb: invokedynamic C (IJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: sipush 24034
      // 0f3: ldc2_w 6135860131285747989
      // 0f6: lload 2
      // 0f7: lxor
      // 0f8: pop2
      // 0f9: pop
      // 0fa: ldc "rusherhack-dynamic-texture/"
      // 0fc: swap
      // 0fd: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 102: astore 0
      // 103: bipush 3
      // 104: bipush 3
      // 105: ixor
      // 106: sipush 32109
      // 109: ldc2_w 311352348535089566
      // 10c: lload 2
      // 10d: lxor
      // 10e: pop2
      // 10f: pop
      // 110: ldc "rusherhack"
      // 112: aload 5
      // 114: dup_x1
      // 115: new net/minecraft/class_1043
      // 118: aload 5
      // 11a: dup
      // 11b: pop2
      // 11c: dup
      // 11d: aload 0
      // 11e: aload 5
      // 120: dup
      // 121: ldc2_w -4918924968649762906
      // 124: lload 2
      // 125: invokedynamic A (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: swap
      // 12b: ldc2_w -4918087450993397904
      // 12e: lload 2
      // 12f: invokedynamic A (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: bipush 3
      // 135: bipush 5
      // 136: iand
      // 137: dup
      // 138: dup
      // 139: pop2
      // 13a: invokespecial net/minecraft/class_1043.<init> (Ljava/lang/String;IIZ)V
      // 13d: ldc2_w -4922354218786468043
      // 140: lload 2
      // 141: invokedynamic g (Ljava/lang/Object;Lnet/minecraft/class_1043;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 0
      // 147: ldc2_w -4935616553690046980
      // 14a: lload 2
      // 14b: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -4920780324448951918
      // 153: lload 2
      // 154: invokedynamic g (Ljava/lang/Object;Lnet/minecraft/class_2960;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w -4918010601400603681
      // 15c: lload 2
      // 15d: invokedynamic y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w -4935537215614478513
      // 165: lload 2
      // 166: invokedynamic K (Ljava/lang/Object;JJ)Lnet/minecraft/class_1060; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 5
      // 16d: dup
      // 16e: ldc2_w -4920780324448951918
      // 171: lload 2
      // 172: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: swap
      // 178: ldc2_w -4922354218786468043
      // 17b: lload 2
      // 17c: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w -4935745836377252355
      // 184: lload 2
      // 185: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: dup
      // 18e: istore 0
      // 18f: sipush 13243
      // 192: ldc2_w 2026433871927225801
      // 195: lload 2
      // 196: lxor
      // 197: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: bipush 1
      // 19d: dup
      // 19e: pop2
      // 19f: if_icmpge 244
      // 1a2: iload 4
      // 1a4: ifne 269
      // 1a7: goto 1b4
      // 1aa: ldc2_w -4931790905420740407
      // 1ad: lload 2
      // 1ae: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: bipush 2
      // 1b5: bipush 5
      // 1b6: iand
      // 1b7: bipush 1
      // 1b8: dup
      // 1b9: pop2
      // 1ba: dup
      // 1bb: istore 6
      // 1bd: sipush 13243
      // 1c0: ldc2_w 2026433871927225801
      // 1c3: lload 2
      // 1c4: lxor
      // 1c5: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: bipush 1
      // 1cb: dup
      // 1cc: pop2
      // 1cd: if_icmpge 23d
      // 1d0: iload 6
      // 1d2: iload 0
      // 1d3: sipush 13243
      // 1d6: ldc2_w 2026433871927225801
      // 1d9: lload 2
      // 1da: lxor
      // 1db: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: bipush 1
      // 1e1: dup
      // 1e2: pop2
      // 1e3: imul
      // 1e4: iadd
      // 1e5: istore 7
      // 1e7: aload 5
      // 1e9: ldc2_w -4922354218786468043
      // 1ec: lload 2
      // 1ed: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: ldc2_w -4920476169509273100
      // 1f5: lload 2
      // 1f6: invokedynamic K (Ljava/lang/Object;JJ)Lnet/minecraft/class_1011; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: iload 6
      // 1fd: iload 0
      // 1fe: aload 1
      // 1ff: ldc2_w -4935498973934442318
      // 202: lload 2
      // 203: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_22; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ldc2_w -4921906646467379835
      // 20b: lload 2
      // 20c: invokedynamic A (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: iload 7
      // 213: iinc 6 1
      // 216: baload
      // 217: ldc2_w -4921178985774403810
      // 21a: lload 2
      // 21b: invokedynamic n (IJJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w -4931886565729042540
      // 223: lload 2
      // 224: invokedynamic K (Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: iload 6
      // 22b: iload 4
      // 22d: ifne 241
      // 230: goto 1bd
      // 233: ldc2_w -4931790905420740407
      // 236: lload 2
      // 237: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: athrow
      // 23d: iinc 0 1
      // 240: iload 0
      // 241: goto 18f
      // 244: aload 5
      // 246: bipush 5
      // 247: bipush 2
      // 248: ishr
      // 249: aload 5
      // 24b: ldc2_w -4922354218786468043
      // 24e: lload 2
      // 24f: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w -4932928438847306483
      // 257: lload 2
      // 258: invokedynamic K (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: bipush 1
      // 25e: dup
      // 25f: pop2
      // 260: ldc2_w -4922089005404468596
      // 263: lload 2
      // 264: invokedynamic g (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: return
   }

   private File ç() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A7934.a J
      // 003: ldc2_w 54482634510778
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -3049807397192094158
      // 00e: lload 1
      // 00f: invokedynamic n (JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w -3057175785330059971
      // 017: lload 1
      // 018: invokedynamic y (JJ)Lorg/rusherhack/client/impl/C_A3BEC9; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w -3050204446799108574
      // 020: lload 1
      // 021: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc "H"
      // 028: ldc2_w -3056483175893587926
      // 02b: lload 1
      // 02c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc ")"
      // 033: ldc2_w -3049716792849715952
      // 036: lload 1
      // 037: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w -3049900284181282036
      // 03f: lload 1
      // 040: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 4
      // 047: istore 3
      // 048: new java/io/File
      // 04b: dup
      // 04c: ldc2_w -3057273652303549699
      // 04f: lload 1
      // 050: invokedynamic y (JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 4
      // 057: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 05a: dup
      // 05b: astore 4
      // 05d: ldc2_w -3057407158100251834
      // 060: lload 1
      // 061: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: iload 3
      // 067: ifne 092
      // 06a: ifne 093
      // 06d: goto 07a
      // 070: ldc2_w -3049291993403332887
      // 073: lload 1
      // 074: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 4
      // 07c: ldc2_w -3050577768964345961
      // 07f: lload 1
      // 080: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: goto 092
      // 088: ldc2_w -3049291993403332887
      // 08b: lload 1
      // 08c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: pop
      // 093: aload 5
      // 095: ldc2_w -3050116522050477632
      // 098: lload 1
      // 099: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -3052706617506939571
      // 0a1: lload 1
      // 0a2: invokedynamic K (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w -3057078517424282886
      // 0aa: lload 1
      // 0ab: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc_w "*"
      // 0b3: ldc_w ""
      // 0b6: ldc2_w -3049900284181282036
      // 0b9: lload 1
      // 0ba: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc_w "N"
      // 0c2: ldc2_w -3056483175893587926
      // 0c5: lload 1
      // 0c6: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc_w ""
      // 0ce: ldc2_w -3049900284181282036
      // 0d1: lload 1
      // 0d2: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc "H"
      // 0d9: ldc2_w -3049716792849715952
      // 0dc: lload 1
      // 0dd: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc_w ""
      // 0e5: ldc2_w -3049900284181282036
      // 0e8: lload 1
      // 0e9: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc "H"
      // 0f0: ldc2_w -3056483175893587926
      // 0f3: lload 1
      // 0f4: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc_w ""
      // 0fc: ldc2_w -3049900284181282036
      // 0ff: lload 1
      // 100: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc_w "T"
      // 108: ldc2_w -3049716792849715952
      // 10b: lload 1
      // 10c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc_w ""
      // 114: ldc2_w -3049900284181282036
      // 117: lload 1
      // 118: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc_w "]"
      // 120: ldc2_w -3056483175893587926
      // 123: lload 1
      // 124: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc_w ""
      // 12c: ldc2_w -3049900284181282036
      // 12f: lload 1
      // 130: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc_w "*"
      // 138: ldc2_w -3049716792849715952
      // 13b: lload 1
      // 13c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc_w ""
      // 144: ldc2_w -3049900284181282036
      // 147: lload 1
      // 148: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc_w "\u000e"
      // 150: ldc2_w -3056483175893587926
      // 153: lload 1
      // 154: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc_w ""
      // 15c: ldc2_w -3049900284181282036
      // 15f: lload 1
      // 160: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc_w "I"
      // 168: ldc2_w -3049716792849715952
      // 16b: lload 1
      // 16c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc_w ""
      // 174: ldc2_w -3049900284181282036
      // 177: lload 1
      // 178: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ldc_w "\\"
      // 180: ldc2_w -3056483175893587926
      // 183: lload 1
      // 184: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: ldc_w ""
      // 18c: ldc2_w -3049900284181282036
      // 18f: lload 1
      // 190: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: sipush 14348
      // 198: ldc2_w 7809064758444573406
      // 19b: lload 1
      // 19c: lxor
      // 19d: pop2
      // 19e: pop
      // 19f: ldc_w "[^\\\\p{L}\\\\p{M}\\\\p{N}\\\\p{P}\\\\p{Z}\\\\p{Cf}\\\\p{Cs}\\\\s]"
      // 1a2: ldc2_w -3049716792849715952
      // 1a5: lload 1
      // 1a6: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc_w ""
      // 1ae: ldc2_w -3052768455057754594
      // 1b1: lload 1
      // 1b2: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ldc2_w -3052416986631529085
      // 1ba: lload 1
      // 1bb: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w -3052350449290893825
      // 1c3: lload 1
      // 1c4: invokedynamic y (JJ)Ljava/nio/charset/Charset; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w -3053314560793467072
      // 1cc: lload 1
      // 1cd: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: astore 0
      // 1d3: new java/io/File
      // 1d6: dup
      // 1d7: aload 4
      // 1d9: aload 0
      // 1da: sipush 23523
      // 1dd: ldc2_w 5824285890996609331
      // 1e0: lload 1
      // 1e1: lxor
      // 1e2: pop2
      // 1e3: pop
      // 1e4: ldc_w ".png"
      // 1e7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1ec: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 1ef: astore 6
      // 1f1: aload 0
      // 1f2: iload 3
      // 1f3: ifne 27a
      // 1f6: ldc2_w -3049690497081734021
      // 1f9: lload 1
      // 1fa: invokedynamic K (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: sipush 3279
      // 202: ldc2_w 3996065393176083614
      // 205: lload 1
      // 206: lxor
      // 207: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: bipush 1
      // 20d: dup
      // 20e: pop2
      // 20f: if_icmpgt 264
      // 212: goto 21f
      // 215: ldc2_w -3049291993403332887
      // 218: lload 1
      // 219: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: athrow
      // 21f: aload 6
      // 221: iload 3
      // 222: ifne 35f
      // 225: goto 232
      // 228: ldc2_w -3049291993403332887
      // 22b: lload 1
      // 22c: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: ldc2_w -3050926056798201784
      // 235: lload 1
      // 236: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w -3049690497081734021
      // 23e: lload 1
      // 23f: invokedynamic K (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: sipush 15162
      // 247: ldc2_w 8953297234493623146
      // 24a: lload 1
      // 24b: lxor
      // 24c: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: bipush 1
      // 252: dup
      // 253: pop2
      // 254: if_icmple 35d
      // 257: goto 264
      // 25a: ldc2_w -3049291993403332887
      // 25d: lload 1
      // 25e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: sipush 31257
      // 267: ldc2_w 8043365464531665101
      // 26a: lload 1
      // 26b: lxor
      // 26c: pop2
      // 26d: pop
      // 26e: ldc_w "?rG"
      // 271: ldc2_w -3056483175893587926
      // 274: lload 1
      // 275: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w -3051121292944297801
      // 27d: lload 1
      // 27e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/security/MessageDigest; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: dup
      // 284: pop
      // 285: dup
      // 286: aload 0
      // 287: ldc2_w -3049076039359123356
      // 28a: lload 1
      // 28b: invokedynamic K (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: ldc2_w -3055991251917050247
      // 293: lload 1
      // 294: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: new java/lang/StringBuilder
      // 29c: dup
      // 29d: invokespecial java/lang/StringBuilder.<init> ()V
      // 2a0: astore 0
      // 2a1: ldc2_w -3049271937844910846
      // 2a4: lload 1
      // 2a5: invokedynamic K (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: dup
      // 2ab: astore 7
      // 2ad: arraylength
      // 2ae: istore 8
      // 2b0: bipush 3
      // 2b1: bipush 4
      // 2b2: iand
      // 2b3: bipush 1
      // 2b4: dup
      // 2b5: pop2
      // 2b6: dup
      // 2b7: istore 9
      // 2b9: iload 8
      // 2bb: if_icmpge 324
      // 2be: aload 0
      // 2bf: aload 7
      // 2c1: iload 9
      // 2c3: baload
      // 2c4: istore 10
      // 2c6: sipush 21246
      // 2c9: ldc2_w 6254058677220714536
      // 2cc: lload 1
      // 2cd: lxor
      // 2ce: pop2
      // 2cf: pop
      // 2d0: ldc_w "%02x"
      // 2d3: ldc2_w -3049716792849715952
      // 2d6: lload 1
      // 2d7: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: bipush 4
      // 2dd: bipush 5
      // 2de: ixor
      // 2df: dup
      // 2e0: dup
      // 2e1: pop2
      // 2e2: anewarray 341
      // 2e5: bipush 1
      // 2e6: dup
      // 2e7: pop2
      // 2e8: dup
      // 2e9: bipush 3
      // 2ea: bipush 4
      // 2eb: iand
      // 2ec: bipush 1
      // 2ed: dup
      // 2ee: pop2
      // 2ef: iload 10
      // 2f1: ldc2_w -3051528313576836313
      // 2f4: lload 1
      // 2f5: invokedynamic n (BJJ)Ljava/lang/Byte; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: iinc 9 1
      // 2fd: aastore
      // 2fe: ldc2_w -3049606796847507122
      // 301: lload 1
      // 302: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: ldc2_w -3050710133421294285
      // 30a: lload 1
      // 30b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: pop
      // 311: iload 3
      // 312: ifne 359
      // 315: iload 9
      // 317: goto 2b9
      // 31a: ldc2_w -3049291993403332887
      // 31d: lload 1
      // 31e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: athrow
      // 324: new java/io/File
      // 327: dup
      // 328: aload 4
      // 32a: aload 0
      // 32b: ldc2_w -3054482582564292590
      // 32e: lload 1
      // 32f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: sipush 13614
      // 337: ldc2_w 4367761320212516850
      // 33a: lload 1
      // 33b: lxor
      // 33c: pop2
      // 33d: pop
      // 33e: ldc_w "hash_"
      // 341: swap
      // 342: sipush 18883
      // 345: ldc2_w 1125994062321955614
      // 348: lload 1
      // 349: lxor
      // 34a: pop2
      // 34b: pop
      // 34c: ldc_w ".png"
      // 34f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 354: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 357: astore 6
      // 359: aload 6
      // 35b: areturn
      // 35c: pop
      // 35d: aload 6
      // 35f: areturn
   }

   static {
      b();
      long var11 = a ^ 119838137640943L;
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
      String var17 = "`\u001e;Ø¡Ð1\u0094«'X\u009e +\u0019\u000fNÄ\u008e\u0001ø\u00ad\u0006ï9\u0012ª#Uñ×\u001eº\u0089,W\u0013\u0002ð©\u0010o?TsNâ©\u001e1vYÇÊ¯|ò8©£L\u001a\u0000:\u007fÝ\u0010õîì&ª¥NzûkÐË\u000b1åÆ\u0015´ZÿT\u000eçþAÛX`\u0096\u007f!Þ(\u0086àì'\u000b¼¨È©òÈ^á\u008a\u0010Ëõ\u0017\u0002#éúÙFs¼®Iø\u00adÇ8¾\u000eBús/øl¯0\u0083\u0094\u0013L\u001c\u0081¢Q0¥y\u0003âÑ\u0003{¥\u0091P\boÐs_<òÉqÛ|\u000eÇh|#iz\u008bJðÒ\u0002/]\u0092}\u0010\u009dÿð°Ù\u00819\u009cb]\u0099(\u0091>j\u0080 P\u007f¦Âáe\u0084\u009e¼Ya¼ÝpÂ÷\u0016\u0000C$û\u0090\u009c\u000e\u0019x\b\u0090á\u0089\u0016øHÐ\\ËtDãË«¤¯\u000b8\u0082ÊÒÁÜ\u008f]<T|?á¬\u0001\n\u008a\u0095\u0006\r\u009bgx\u001aOXY\u0098ÙQKµ\u0015\u0091\u000f\u009aÃî9øÃà\rJj÷\u0082\\\u009fW9»ø\u001a\u0005\u0091r#xv\u0085";
      int var19 = "`\u001e;Ø¡Ð1\u0094«'X\u009e +\u0019\u000fNÄ\u008e\u0001ø\u00ad\u0006ï9\u0012ª#Uñ×\u001eº\u0089,W\u0013\u0002ð©\u0010o?TsNâ©\u001e1vYÇÊ¯|ò8©£L\u001a\u0000:\u007fÝ\u0010õîì&ª¥NzûkÐË\u000b1åÆ\u0015´ZÿT\u000eçþAÛX`\u0096\u007f!Þ(\u0086àì'\u000b¼¨È©òÈ^á\u008a\u0010Ëõ\u0017\u0002#éúÙFs¼®Iø\u00adÇ8¾\u000eBús/øl¯0\u0083\u0094\u0013L\u001c\u0081¢Q0¥y\u0003âÑ\u0003{¥\u0091P\boÐs_<òÉqÛ|\u000eÇh|#iz\u008bJðÒ\u0002/]\u0092}\u0010\u009dÿð°Ù\u00819\u009cb]\u0099(\u0091>j\u0080 P\u007f¦Âáe\u0084\u009e¼Ya¼ÝpÂ÷\u0016\u0000C$û\u0090\u009c\u000e\u0019x\b\u0090á\u0089\u0016øHÐ\\ËtDãË«¤¯\u000b8\u0082ÊÒÁÜ\u008f]<T|?á¬\u0001\n\u008a\u0095\u0006\r\u009bgx\u001aOXY\u0098ÙQKµ\u0015\u0091\u000f\u009aÃî9øÃà\rJj÷\u0082\\\u009fW9»ø\u001a\u0005\u0091r#xv\u0085"
         .length();
      char var16 = '(';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     f = var20;
                     g = new String[10];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "(ÌL.\u009e±Ò\u0000d},\u0087!Ùåé";
                     int var5 = "(ÌL.\u009e±Ò\u0000d},\u0087!Ùåé".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    i = var6;
                                    j = new Integer[4];
                                    ȱ = new WeakHashMap<>();
                                    ϣ = new class_10090();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\nzG#\u00954\u0097ñÙÙYÐ ¿\u009d²";
                                 var5 = "\nzG#\u00954\u0097ñÙÙYÐ ¿\u009d²".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "¦ë·Ä½\u0088Nè&Âb*Vxú7\u0010þ&\u0096ÄêOkÀ×ÚáOÀ\u009c<Z";
                  var19 = "¦ë·Ä½\u0088Nè&Âb*Vxú7\u0010þ&\u0096ÄêOkÀ×ÚáOÀ\u009c<Z".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private boolean ӵ() {
      long var1 = a ^ 44542194333392L;
      long var10001 = -954246208801896790L;
      var10001 = -952476851756516369L;
      long var10002 = -951784784592737698L;
      return this.Ĵ.method_57826(class_9334.field_49631);
   }

   public boolean Λ(boolean var1) {
      long var2 = a ^ 80615077206843L;
      boolean var5 = var1;
      C_5A7934 var6 = this;

      try {
         long var10002 = 2245051792782724497L;
         if (var6.Ʀ(var5) != null) {
            int var8 = 2 ^ 3;
            return (boolean)(2 ^ 3);
         }
      } catch (class_151 var4) {
         long var10001 = 2247232214479252584L;
         throw a((Throwable)var4);
      }

      boolean var7 = true;
      return false;
   }

   public class_1043 Ʀ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A7934.a J
      // 003: ldc2_w 84723453131695
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -4645311411415101318
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 014: aload 5
      // 016: ldc2_w -4630065807003366443
      // 019: lload 2
      // 01a: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w -4644701387948789782
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 028: ldc2_w -4647169187707172697
      // 02b: lload 2
      // 02c: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -4631578973824679430
      // 034: lload 2
      // 035: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_22; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 7
      // 03c: aconst_null
      // 03d: astore 8
      // 03f: istore 4
      // 041: aload 7
      // 043: iload 4
      // 045: ifeq 088
      // 048: ifnull 121
      // 04b: goto 05b
      // 04e: ldc2_w -4630894944221917956
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: checkcast java/lang/Throwable
      // 057: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05a: athrow
      // 05b: aload 5
      // 05d: ldc2_w -4630065807003366443
      // 060: lload 2
      // 061: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w -4647381549098930516
      // 069: lload 2
      // 06a: invokedynamic y (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -4629715556331967248
      // 072: lload 2
      // 073: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: goto 088
      // 07b: ldc2_w -4630894944221917956
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/Throwable
      // 084: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 087: athrow
      // 088: checkcast net/minecraft/class_9209
      // 08b: ldc2_w -4633376703927131689
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual net/minecraft/class_9209.comp_2315 ()I
      // 094: istore 7
      // 096: ldc2_w -4644701387948789782
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09f: ldc2_w -4631239487836580350
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual net/minecraft/class_310.method_61963 ()Lnet/minecraft/class_10093;
      // 0a8: checkcast org/rusherhack/client/api/accessors/render/IMixinMapTextureManager
      // 0ab: dup
      // 0ac: astore 0
      // 0ad: ldc2_w -4645788321462523934
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokeinterface org/rusherhack/client/api/accessors/render/IMixinMapTextureManager.getMaps ()Lit/unimi/dsi/fastutil/ints/Int2ObjectMap; 1
      // 0b8: dup
      // 0b9: astore 6
      // 0bb: iload 7
      // 0bd: iload 4
      // 0bf: ifeq 0f4
      // 0c2: ldc2_w -4645036105089674970
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.containsKey (I)Z 2
      // 0cd: ifeq 121
      // 0d0: goto 0e0
      // 0d3: ldc2_w -4630894944221917956
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast java/lang/Throwable
      // 0dc: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0df: athrow
      // 0e0: aload 6
      // 0e2: iload 7
      // 0e4: goto 0f4
      // 0e7: ldc2_w -4630894944221917956
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast java/lang/Throwable
      // 0f0: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f3: athrow
      // 0f4: ldc2_w -4645390091296144186
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.get (I)Ljava/lang/Object; 2
      // 0ff: checkcast net/minecraft/class_10093$class_331
      // 102: astore 8
      // 104: iload 1
      // 105: ifne 121
      // 108: aload 8
      // 10a: ldc2_w -4645822675565954974
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: getfield net/minecraft/class_10093$class_331.field_2048 Lnet/minecraft/class_1043;
      // 113: areturn
      // 114: ldc2_w -4630894944221917956
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/Throwable
      // 11d: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 120: athrow
      // 121: aload 8
      // 123: ifnull 181
      // 126: aload 5
      // 128: iload 4
      // 12a: ifeq 183
      // 12d: goto 13d
      // 130: ldc2_w -4630894944221917956
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast java/lang/Throwable
      // 139: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13c: athrow
      // 13d: ldc2_w -4646525175298797895
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: getfield org/rusherhack/client/impl/C_5A7934.ʯ Z
      // 146: ifne 181
      // 149: goto 159
      // 14c: ldc2_w -4630894944221917956
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast java/lang/Throwable
      // 155: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 158: athrow
      // 159: aload 5
      // 15b: dup
      // 15c: aload 8
      // 15e: ldc2_w -4645604458930549972
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: checkcast net/minecraft/class_10093$class_331
      // 167: invokevirtual org/rusherhack/client/impl/C_5A7934.Œ (Lnet/minecraft/class_10093$class_331;)V
      // 16a: ldc2_w -4646224759809160448
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: getfield org/rusherhack/client/C_A49CA6.ѕ Lnet/minecraft/class_1043;
      // 173: areturn
      // 174: ldc2_w -4630894944221917956
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: checkcast java/lang/Throwable
      // 17d: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 180: athrow
      // 181: aload 5
      // 183: iload 4
      // 185: ifeq 1bf
      // 188: ldc2_w -4646224759809160448
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: getfield org/rusherhack/client/C_A49CA6.ѕ Lnet/minecraft/class_1043;
      // 191: ifnull 1bd
      // 194: goto 1a4
      // 197: ldc2_w -4630894944221917956
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast java/lang/Throwable
      // 1a0: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a3: athrow
      // 1a4: aload 5
      // 1a6: ldc2_w -4646224759809160448
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: getfield org/rusherhack/client/C_A49CA6.ѕ Lnet/minecraft/class_1043;
      // 1af: areturn
      // 1b0: ldc2_w -4630894944221917956
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast java/lang/Throwable
      // 1b9: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1bc: athrow
      // 1bd: aload 5
      // 1bf: ldc2_w -4646881074516058049
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: invokevirtual org/rusherhack/client/impl/C_5A7934.ӵ ()Z
      // 1c8: iload 4
      // 1ca: ifeq 22e
      // 1cd: ifeq 367
      // 1d0: goto 1e0
      // 1d3: ldc2_w -4630894944221917956
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast java/lang/Throwable
      // 1dc: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1df: athrow
      // 1e0: aload 5
      // 1e2: iload 4
      // 1e4: ifeq 233
      // 1e7: goto 1f7
      // 1ea: ldc2_w -4630894944221917956
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: checkcast java/lang/Throwable
      // 1f3: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f6: athrow
      // 1f7: ldc2_w -4646964518502333248
      // 1fa: lload 2
      // 1fb: invokedynamic A (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc2_w -4647131678551123729
      // 203: lload 2
      // 204: invokedynamic A (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ldc2_w -4647507857678706793
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 212: checkcast java/lang/Boolean
      // 215: ldc2_w -4633109922435223536
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 21e: goto 22e
      // 221: ldc2_w -4630894944221917956
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: checkcast java/lang/Throwable
      // 22a: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 22d: athrow
      // 22e: ifeq 367
      // 231: aload 5
      // 233: ldc2_w -4631340775979558514
      // 236: lload 2
      // 237: pop2
      // 238: pop2
      // 239: invokevirtual org/rusherhack/client/impl/C_5A7934.ç ()Ljava/io/File;
      // 23c: dup
      // 23d: astore 7
      // 23f: iload 4
      // 241: ifeq 262
      // 244: ldc2_w -4646425223683194541
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual java/io/File.exists ()Z
      // 24d: ifeq 367
      // 250: goto 260
      // 253: ldc2_w -4630894944221917956
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: checkcast java/lang/Throwable
      // 25c: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 25f: athrow
      // 260: aload 7
      // 262: ldc2_w -4632382033827008509
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 26b: bipush 3
      // 26c: bipush 3
      // 26d: ixor
      // 26e: bipush 1
      // 26f: dup
      // 270: pop2
      // 271: anewarray 699
      // 274: bipush 1
      // 275: dup
      // 276: pop2
      // 277: ldc2_w -4633330085318302248
      // 27a: lload 2
      // 27b: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w -4632471688206311043
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: checkcast java/io/InputStream
      // 289: invokestatic net/minecraft/class_1011.method_4309 (Ljava/io/InputStream;)Lnet/minecraft/class_1011;
      // 28c: astore 0
      // 28d: aload 5
      // 28f: dup
      // 290: aload 0
      // 291: ldc2_w -4631745154412897242
      // 294: lload 2
      // 295: pop2
      // 296: pop2
      // 297: checkcast net/minecraft/class_1011
      // 29a: invokevirtual org/rusherhack/client/C_A49CA6.ƪ (Lnet/minecraft/class_1011;)V
      // 29d: ldc2_w -4646224759809160448
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getfield org/rusherhack/client/C_A49CA6.ѕ Lnet/minecraft/class_1043;
      // 2a6: astore 6
      // 2a8: aload 0
      // 2a9: iload 4
      // 2ab: ifeq 2c2
      // 2ae: ifnull 2cb
      // 2b1: goto 2c1
      // 2b4: ldc2_w -4630894944221917956
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: checkcast java/lang/Throwable
      // 2bd: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2c0: athrow
      // 2c1: aload 0
      // 2c2: ldc2_w -4646298335582201822
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: invokevirtual net/minecraft/class_1011.close ()V
      // 2cb: aload 6
      // 2cd: areturn
      // 2ce: astore 6
      // 2d0: aload 0
      // 2d1: iload 4
      // 2d3: ifeq 2ea
      // 2d6: ifnull 30a
      // 2d9: goto 2e9
      // 2dc: ldc2_w -4630894944221917956
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: checkcast java/lang/Throwable
      // 2e5: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2e8: athrow
      // 2e9: aload 0
      // 2ea: ldc2_w -4646298335582201822
      // 2ed: lload 2
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: invokevirtual net/minecraft/class_1011.close ()V
      // 2f3: aload 6
      // 2f5: iload 4
      // 2f7: ifne 30c
      // 2fa: astore 1
      // 2fb: aload 6
      // 2fd: aload 1
      // 2fe: ldc2_w -4646067780273308294
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: checkcast java/lang/Throwable
      // 307: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 30a: aload 6
      // 30c: athrow
      // 30d: astore 0
      // 30e: aload 5
      // 310: ldc2_w -4646964518502333248
      // 313: lload 2
      // 314: invokedynamic A (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_1A2A56; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ldc2_w -4633264347859697302
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 322: sipush 4731
      // 325: ldc2_w 2666097329126015679
      // 328: lload 2
      // 329: lxor
      // 32a: pop2
      // 32b: pop
      // 32c: ldc_w "Failed to read map file {0}"
      // 32f: ldc2_w -4631874979717822715
      // 332: lload 2
      // 333: pop2
      // 334: pop2
      // 335: checkcast java/lang/String
      // 338: bipush 2
      // 339: bipush 1
      // 33a: dup
      // 33b: pop2
      // 33c: anewarray 341
      // 33f: bipush 1
      // 340: dup
      // 341: pop2
      // 342: dup
      // 343: bipush 3
      // 344: bipush 4
      // 345: iand
      // 346: bipush 1
      // 347: dup
      // 348: pop2
      // 349: aload 7
      // 34b: ldc2_w -4647652092604737325
      // 34e: lload 2
      // 34f: pop2
      // 350: pop2
      // 351: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 354: aastore
      // 355: dup
      // 356: bipush 3
      // 357: bipush 5
      // 358: iand
      // 359: dup
      // 35a: dup
      // 35b: pop2
      // 35c: aload 0
      // 35d: aastore
      // 35e: ldc2_w -4632860533741548027
      // 361: lload 2
      // 362: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: aconst_null
      // 368: areturn
   }

   public void ɫ(class_332 param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A7934.a J
      // 003: ldc2_w 70678387162099
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -4619116992279165829
      // 00c: lload 6
      // 00e: invokedynamic n (JJ)I bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: iload 8
      // 01c: ifne 048
      // 01f: ldc2_w -4623502392872950290
      // 022: lload 6
      // 024: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ifne 046
      // 02c: goto 03a
      // 02f: ldc2_w -4618497684641477472
      // 032: lload 6
      // 034: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: return
      // 03b: ldc2_w -4618497684641477472
      // 03e: lload 6
      // 040: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 10
      // 048: ldc2_w -4619920347685532791
      // 04b: lload 6
      // 04d: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w -4623303507997921354
      // 055: lload 6
      // 057: invokedynamic y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w -4621258946665395973
      // 05f: lload 6
      // 061: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w -4619182281280978522
      // 069: lload 6
      // 06b: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_22; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: astore 9
      // 072: aload 1
      // 073: ldc2_w -4623561001175402749
      // 076: lload 6
      // 078: invokedynamic K (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 0
      // 07e: iload 8
      // 080: ifne 144
      // 083: aload 9
      // 085: ifnull 145
      // 088: goto 096
      // 08b: ldc2_w -4618497684641477472
      // 08e: lload 6
      // 090: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: ldc2_w -4622325720353371752
      // 09a: lload 6
      // 09c: invokedynamic K (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 0
      // 0a2: dload 2
      // 0a3: d2f
      // 0a4: dload 4
      // 0a6: d2f
      // 0a7: ldc2_w -4622489087470090514
      // 0aa: lload 6
      // 0ac: invokedynamic K (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: pop2
      // 0b2: ldc2_w -4623303507997921354
      // 0b5: lload 6
      // 0b7: invokedynamic y (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -4619864835639435047
      // 0bf: lload 6
      // 0c1: invokedynamic K (Ljava/lang/Object;JJ)Lnet/minecraft/class_330; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: aload 10
      // 0c8: ldc2_w -4619920347685532791
      // 0cb: lload 6
      // 0cd: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w -4621499861106430224
      // 0d5: lload 6
      // 0d7: invokedynamic y (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w -4619567879430296404
      // 0df: lload 6
      // 0e1: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: checkcast net/minecraft/class_9209
      // 0e9: aload 9
      // 0eb: ldc2_w -4619790899023621554
      // 0ee: lload 6
      // 0f0: invokedynamic y (JJ)Lnet/minecraft/class_10090; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w -4621955569493944705
      // 0f8: lload 6
      // 0fa: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 0
      // 100: aload 1
      // 101: ldc2_w -4619790899023621554
      // 104: lload 6
      // 106: invokedynamic y (JJ)Lnet/minecraft/class_10090; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w -4623240224119294424
      // 10e: lload 6
      // 110: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w -4619285115090783869
      // 118: lload 6
      // 11a: invokedynamic K (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 10
      // 121: ldc2_w -4623835849100931646
      // 124: lload 6
      // 126: invokedynamic n (JJ)J bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w -4620929849539532225
      // 12e: lload 6
      // 130: invokedynamic g (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: pop
      // 136: goto 144
      // 139: ldc2_w -4618497684641477472
      // 13c: lload 6
      // 13e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: return
      // 145: aload 10
      // 147: bipush 3
      // 148: bipush 1
      // 149: ishr
      // 14a: dup
      // 14b: dup
      // 14c: pop2
      // 14d: ldc2_w -4620675985165406887
      // 150: lload 6
      // 152: invokedynamic K (Ljava/lang/Object;ZJJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ifnonnull 166
      // 15a: return
      // 15b: ldc2_w -4618497684641477472
      // 15e: lload 6
      // 160: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: aload 0
      // 167: ldc2_w -4622325720353371752
      // 16a: lload 6
      // 16c: invokedynamic K (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 0
      // 172: dload 2
      // 173: d2f
      // 174: dload 4
      // 176: d2f
      // 177: ldc2_w -4622489087470090514
      // 17a: lload 6
      // 17c: invokedynamic K (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 0
      // 182: aload 1
      // 183: ldc2_w -4620526420153556844
      // 186: lload 6
      // 188: invokedynamic y (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 10
      // 18f: ldc2_w -4621348082581155210
      // 192: lload 6
      // 194: invokedynamic K (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: bipush 2
      // 19a: bipush 5
      // 19b: iand
      // 19c: bipush 1
      // 19d: dup
      // 19e: pop2
      // 19f: bipush 3
      // 1a0: bipush 4
      // 1a1: iand
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: fconst_0
      // 1a6: dup
      // 1a7: bipush 1
      // 1a8: dup
      // 1a9: pop2
      // 1aa: bipush 1
      // 1ab: dup
      // 1ac: pop2
      // 1ad: sipush 13243
      // 1b0: ldc2_w 2026435393403267488
      // 1b3: lload 6
      // 1b5: lxor
      // 1b6: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: bipush 1
      // 1bc: dup
      // 1bd: pop2
      // 1be: sipush 13243
      // 1c1: ldc2_w 2026435393403267488
      // 1c4: lload 6
      // 1c6: lxor
      // 1c7: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_5A7934.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: dup_x1
      // 1cd: dup_x2
      // 1ce: bipush 1
      // 1cf: dup
      // 1d0: pop2
      // 1d1: ldc2_w -4618900836764880316
      // 1d4: lload 6
      // 1d6: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ldc2_w -4619285115090783869
      // 1de: lload 6
      // 1e0: invokedynamic K (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 10
      // 1e7: ldc2_w -4623835849100931646
      // 1ea: lload 6
      // 1ec: invokedynamic n (JJ)J bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w -4620929849539532225
      // 1f4: lload 6
      // 1f6: invokedynamic g (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: pop
      // 1fc: pop2
      // 1fd: return
   }

   public boolean ќ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A7934.a J
      // 003: ldc2_w 40260574455302
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7066426285692492174
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 7073963108774828393
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_5A7934.Ƅ Lorg/rusherhack/client/impl/Module_1A2A56;
      // 020: ldc2_w 7073883772748301638
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: getfield org/rusherhack/client/impl/Module_1A2A56.å Lorg/rusherhack/core/setting/BooleanSetting;
      // 029: ldc2_w 7073419615050107454
      // 02c: lload 1
      // 02d: pop2
      // 02e: pop2
      // 02f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 032: checkcast java/lang/Boolean
      // 035: ldc2_w 7069114853671562681
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03e: iload 3
      // 03f: ifne 074
      // 042: ifne 069
      // 045: goto 055
      // 048: ldc2_w 7066895511771337045
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast java/lang/Throwable
      // 051: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 054: athrow
      // 055: bipush 5
      // 056: bipush 3
      // 057: ishr
      // 058: bipush 1
      // 059: dup
      // 05a: pop2
      // 05b: ireturn
      // 05c: ldc2_w 7066895511771337045
      // 05f: lload 1
      // 060: pop2
      // 061: pop2
      // 062: checkcast java/lang/Throwable
      // 065: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 068: athrow
      // 069: aload 5
      // 06b: ldc2_w 7071603334674020379
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual org/rusherhack/client/impl/C_5A7934.í ()Z
      // 074: iload 3
      // 075: ifne 0e8
      // 078: ifeq 0d4
      // 07b: goto 08b
      // 07e: ldc2_w 7066895511771337045
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/Throwable
      // 087: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08a: athrow
      // 08b: aload 5
      // 08d: iload 3
      // 08e: ifne 0eb
      // 091: goto 0a1
      // 094: ldc2_w 7066895511771337045
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/Throwable
      // 09d: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a0: athrow
      // 0a1: ldc2_w 7068358100751685244
      // 0a4: lload 1
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getfield org/rusherhack/client/impl/C_5A7934.Ĵ Lnet/minecraft/class_1799;
      // 0aa: ldc2_w 7070109659185785657
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getstatic net/minecraft/class_9334.field_49631 Lnet/minecraft/class_9331;
      // 0b3: ldc2_w 7069693572155243144
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_9331
      // 0bc: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 0c1: ifne 0e9
      // 0c4: goto 0d4
      // 0c7: ldc2_w 7066895511771337045
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast java/lang/Throwable
      // 0d0: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d3: athrow
      // 0d4: bipush 0
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: goto 0e8
      // 0db: ldc2_w 7066895511771337045
      // 0de: lload 1
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast java/lang/Throwable
      // 0e4: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e7: athrow
      // 0e8: ireturn
      // 0e9: aload 5
      // 0eb: bipush 4
      // 0ec: bipush 5
      // 0ed: ixor
      // 0ee: dup
      // 0ef: dup
      // 0f0: pop2
      // 0f1: ldc2_w 7067673360869388460
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual org/rusherhack/client/impl/C_5A7934.Ʀ (Z)Lnet/minecraft/class_1043;
      // 0fa: dup
      // 0fb: astore 4
      // 0fd: ifnonnull 114
      // 100: bipush 3
      // 101: bipush 3
      // 102: ixor
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: ireturn
      // 107: ldc2_w 7066895511771337045
      // 10a: lload 1
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast java/lang/Throwable
      // 110: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 113: athrow
      // 114: aload 5
      // 116: iload 3
      // 117: ifne 14c
      // 11a: ldc2_w 7074399012241609488
      // 11d: lload 1
      // 11e: pop2
      // 11f: pop2
      // 120: getfield org/rusherhack/client/impl/C_5A7934.ʯ Z
      // 123: ifne 14a
      // 126: goto 136
      // 129: ldc2_w 7066895511771337045
      // 12c: lload 1
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/Throwable
      // 132: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 135: athrow
      // 136: bipush 3
      // 137: bipush 3
      // 138: ixor
      // 139: bipush 1
      // 13a: dup
      // 13b: pop2
      // 13c: ireturn
      // 13d: ldc2_w 7066895511771337045
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: checkcast java/lang/Throwable
      // 146: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 149: athrow
      // 14a: aload 5
      // 14c: ldc2_w 7067068699141342247
      // 14f: lload 1
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual org/rusherhack/client/impl/C_5A7934.ç ()Ljava/io/File;
      // 155: astore 0
      // 156: ldc2_w 7070311165015274400
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: getstatic org/rusherhack/client/impl/C_5A7934.ȱ Ljava/util/WeakHashMap;
      // 15f: aload 0
      // 160: ldc2_w 7073273304045274490
      // 163: lload 1
      // 164: pop2
      // 165: pop2
      // 166: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 169: lconst_0
      // 16a: ldc2_w 7068138231830995589
      // 16d: lload 1
      // 16e: pop2
      // 16f: pop2
      // 170: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 173: ldc2_w 7067407925352142384
      // 176: lload 1
      // 177: pop2
      // 178: pop2
      // 179: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 17e: checkcast java/lang/Long
      // 181: ldc2_w 7073483036233767943
      // 184: lload 1
      // 185: pop2
      // 186: pop2
      // 187: invokevirtual java/lang/Long.longValue ()J
      // 18a: ldc2_w 7071127636240142391
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: invokestatic java/lang/System.currentTimeMillis ()J
      // 193: ldc2_w 7067476088952689862
      // 196: lload 1
      // 197: pop2
      // 198: pop2
      // 199: getstatic java/util/concurrent/TimeUnit.MINUTES Ljava/util/concurrent/TimeUnit;
      // 19c: lconst_1
      // 19d: ldc2_w 7073803450635354694
      // 1a0: lload 1
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 1a6: lsub
      // 1a7: lcmp
      // 1a8: iload 3
      // 1a9: ifne 21e
      // 1ac: iflt 1d3
      // 1af: goto 1bf
      // 1b2: ldc2_w 7066895511771337045
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast java/lang/Throwable
      // 1bb: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1be: athrow
      // 1bf: bipush 2
      // 1c0: bipush 5
      // 1c1: iand
      // 1c2: bipush 1
      // 1c3: dup
      // 1c4: pop2
      // 1c5: ireturn
      // 1c6: ldc2_w 7066895511771337045
      // 1c9: lload 1
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/Throwable
      // 1cf: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d2: athrow
      // 1d3: aload 4
      // 1d5: ldc2_w 7073640668767967336
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokevirtual net/minecraft/class_1043.method_4525 ()Lnet/minecraft/class_1011;
      // 1de: aload 0
      // 1df: ldc2_w 7074334519824075616
      // 1e2: lload 1
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast java/io/File
      // 1e8: invokevirtual net/minecraft/class_1011.method_4325 (Ljava/io/File;)V
      // 1eb: ldc2_w 7070311165015274400
      // 1ee: lload 1
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: getstatic org/rusherhack/client/impl/C_5A7934.ȱ Ljava/util/WeakHashMap;
      // 1f4: aload 0
      // 1f5: ldc2_w 7073273304045274490
      // 1f8: lload 1
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 1fe: ldc2_w 7071127636240142391
      // 201: lload 1
      // 202: pop2
      // 203: pop2
      // 204: invokestatic java/lang/System.currentTimeMillis ()J
      // 207: ldc2_w 7068138231830995589
      // 20a: lload 1
      // 20b: pop2
      // 20c: pop2
      // 20d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 210: ldc2_w 7069567878859053274
      // 213: lload 1
      // 214: pop2
      // 215: pop2
      // 216: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 219: pop
      // 21a: bipush 1
      // 21b: dup
      // 21c: dup
      // 21d: pop2
      // 21e: ireturn
      // 21f: astore 4
      // 221: aload 5
      // 223: ldc2_w 7073963108774828393
      // 226: lload 1
      // 227: pop2
      // 228: pop2
      // 229: getfield org/rusherhack/client/impl/C_5A7934.Ƅ Lorg/rusherhack/client/impl/Module_1A2A56;
      // 22c: ldc2_w 7069031887917391043
      // 22f: lload 1
      // 230: pop2
      // 231: pop2
      // 232: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 235: aload 5
      // 237: ldc2_w 7068358100751685244
      // 23a: lload 1
      // 23b: pop2
      // 23c: pop2
      // 23d: getfield org/rusherhack/client/impl/C_5A7934.Ĵ Lnet/minecraft/class_1799;
      // 240: ldc2_w 7070245220640426737
      // 243: lload 1
      // 244: pop2
      // 245: pop2
      // 246: invokevirtual net/minecraft/class_1799.method_7964 ()Lnet/minecraft/class_2561;
      // 249: ldc2_w 7074880522322449734
      // 24c: lload 1
      // 24d: pop2
      // 24e: pop2
      // 24f: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 254: sipush 11339
      // 257: ldc2_w 4388133675766636834
      // 25a: lload 1
      // 25b: lxor
      // 25c: pop2
      // 25d: pop
      // 25e: ldc_w "Unable to save map: "
      // 261: swap
      // 262: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 267: bipush 3
      // 268: bipush 5
      // 269: iand
      // 26a: dup
      // 26b: dup
      // 26c: pop2
      // 26d: anewarray 341
      // 270: bipush 1
      // 271: dup
      // 272: pop2
      // 273: dup
      // 274: bipush 2
      // 275: bipush 5
      // 276: iand
      // 277: bipush 1
      // 278: dup
      // 279: pop2
      // 27a: aload 4
      // 27c: aastore
      // 27d: ldc2_w 7069996587782919084
      // 280: lload 1
      // 281: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_5A7934.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: bipush 2
      // 287: bipush 5
      // 288: iand
      // 289: bipush 1
      // 28a: dup
      // 28b: pop2
      // 28c: ireturn
   }

   public C_5A7934(Module_1A2A56 var1, class_1799 var2) {
      long var3 = a ^ 37220491967450L;
      int var10003 = 3 ^ 3;
      this.Ƅ = var1;
      super();
      long var10005 = -646130307953173L;
      var10005 = System.currentTimeMillis();
      long var10006 = -2734095378863594L;
      this.ŋ = var10005;
      boolean var8 = true;
      long var10004 = -4128474851209524L;
      this.ʯ = (boolean)var10003;
      this.Ĵ = var2;
   }

   public boolean í() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5A7934.a J
      // 03: ldc2_w 134896760100134
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3373016447077471570
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -3371080575421668004
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_5A7934.Ĵ Lnet/minecraft/class_1799;
      // 1c: iload 3
      // 1d: ifne 4d
      // 20: ifnull 8d
      // 23: goto 33
      // 26: ldc2_w -3372362504798444939
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/Throwable
      // 2f: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -3371080575421668004
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_5A7934.Ĵ Lnet/minecraft/class_1799;
      // 3d: goto 4d
      // 40: ldc2_w -3372362504798444939
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast java/lang/Throwable
      // 49: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c: athrow
      // 4d: ldc2_w -3369928542325320348
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: getstatic net/minecraft/class_1802.field_8204 Lnet/minecraft/class_1792;
      // 56: ldc2_w -3386369853910052468
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_1792
      // 5f: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 62: iload 3
      // 63: ifne 91
      // 66: ifeq 8d
      // 69: goto 79
      // 6c: ldc2_w -3372362504798444939
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast java/lang/Throwable
      // 75: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 78: athrow
      // 79: bipush 5
      // 7a: bipush 2
      // 7b: ishr
      // 7c: dup
      // 7d: dup
      // 7e: pop2
      // 7f: ireturn
      // 80: ldc2_w -3372362504798444939
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: checkcast java/lang/Throwable
      // 89: invokestatic org/rusherhack/client/impl/C_5A7934.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8c: athrow
      // 8d: bipush 0
      // 8e: bipush 1
      // 8f: dup
      // 90: pop2
      // 91: ireturn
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12128;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_5A7934", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A7934" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9702;
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_5A7934", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A7934" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 52;
               case 1 -> 16;
               case 2 -> 38;
               case 3 -> 32;
               case 4 -> 10;
               case 5 -> 8;
               case 6 -> 23;
               case 7 -> 60;
               case 8 -> 33;
               case 9 -> 56;
               case 10 -> 50;
               case 11 -> 22;
               case 12 -> 25;
               case 13 -> 63;
               case 14 -> 54;
               case 15 -> 1;
               case 16 -> 30;
               case 17 -> 26;
               case 18 -> 13;
               case 19 -> 44;
               case 20 -> 12;
               case 21 -> 51;
               case 22 -> 15;
               case 23 -> 18;
               case 24 -> 4;
               case 25 -> 3;
               case 26 -> 47;
               case 27 -> 29;
               case 28 -> 37;
               case 29 -> 27;
               case 30 -> 49;
               case 31 -> 46;
               case 32 -> 7;
               case 33 -> 42;
               case 34 -> 35;
               case 35 -> 40;
               case 36 -> 9;
               case 37 -> 59;
               case 38 -> 17;
               case 39 -> 2;
               case 40 -> 55;
               case 41 -> 36;
               case 42 -> 14;
               case 43 -> 58;
               case 44 -> 20;
               case 45 -> 6;
               case 46 -> 28;
               case 47 -> 61;
               case 48 -> 53;
               case 49 -> 43;
               case 50 -> 48;
               case 51 -> 31;
               case 52 -> 24;
               case 53 -> 39;
               case 54 -> 57;
               case 55 -> 0;
               case 56 -> 5;
               case 57 -> 19;
               case 58 -> 21;
               case 59 -> 45;
               case 60 -> 41;
               case 61 -> 34;
               case 62 -> 11;
               default -> 62;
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

   private static void b() {
      n[0] = "]w%?gnX8\u00157%b";
      n[1] = "\u0014\fAn\u0012\u0006\u001f\u0003P!o\u001e\f\u0004Yh";
      n[2] = "\u0006#X!a\f\u001a9Z}{\u0018\n:\u0011l|\u000b\f\u007fLjg\r\u0000?X!@\u001c\u001d%Vat";
      n[3] = "\\sFq+^W|W>JP\\wSd";
      n[4] = "npoIBBrjm\u0015XVbi&\u0004\\^dl|IQGh,n\u0002QCtpmI]Xewd\u0002\u001eznf}\u000bU";
      n[5] = "e\u0004\tI;9y\u001e\u000b\u0015!-i\u001d@\u0004&>oX\u0002\b.+c\u0018\tI\u0000\u0000e\u0011\t\u0002;";
      n[6] = "\u0002\u0016\u0016h\t\u001a\u001e\f\u00144\u0013\u000e\u000e\u000f_%\u0017\u0006\b\n\u0005h\u0012\u0002\u001d\b_̺";
      n[7] = int.class;
      o[7] = "java/lang/Integer";
      n[8] = "1\"8\u001e\u001fA-8:B\u0005U=;qS\u0001];>+\u001e\u0004Y.<qӝ";
      n[9] = "H$2M\r;T>0\u0011\u0017/D={\u0000\u0010<Bx&\u0006\u000b:N82M=!H:0\u0002\u0011\u001dB\"!\n\u0011)";
      n[10] = "\u0000u.yu\u000f\u000bz?6\u0019\f\u0005x=y5";
      n[11] = boolean.class;
      o[11] = "java/lang/Boolean";
      n[12] = "\u0013\u0016\u0019-q\u0002\r\u001e\u0003b<\u0018\u0017\u0014\u001a>-\u0012\u0017\u0003A\u00186\u001a\u001c\"\u0001%+";
      n[13] = long.class;
      o[13] = "java/lang/Long";
      n[14] = "|&{okP`<y3qDp?2\"uLv:hopHc82ƻ";
      n[15] = "\u0019\u000es\u0018~s\u0005\u0014qDdg\u0015\u0017:Uct\u0013RxYka\u001f\u0012s\u0018EJ\u0019\u001b";
      n[16] = "O%QZ?\\:\u0005ZU.\u0013[\u000bQ^*I/";
      n[17] = void.class;
      o[17] = "java/lang/Void";
      n[18] = "C\u0013`Q_\u000f]\u001bz\u001e&\u001fH\u0019^Q\u0002\u0012d\u0013f";
      n[19] = "J!Y\u0003?\u0016A.HL]\u0015N'";
      n[20] = "-\u0019\"xHC-\u00195$DL7R5:DY0#ga\u001c\u0013";
      n[21] = "@o/b'`@o8>+oZ$8 +z]Ub\u007fy8";
      n[22] = "##c\u0015\"t##tI.{9htW.n>\u0019&\u000b{.";
      n[23] = "=P;M#?=P,\u0011/0'\u001b,\u000f/% j~S\u007fg";
      n[24] = "\u0007`|T4v\fom\u001bIc\u001euoX";
      n[25] = "\u0005T}SH>\u000e[l\u001c2:\u001dZ|S\u0004>\n";
      n[26] = "i&xJl'i&o\u0016`(smo\b`=t\u001c5W2z";
      n[27] = "<9\f|4:<9\u001b 85&r\u001b>8 !\u0003Jgob";
      n[28] = "\"\u0014f\u0018*Z\"\u0014qD&U8_qZ&@?.#\u0006w\n\u007fUqZ&@?.!\u0005v";
      n[29] = ",i\u00153cP0s\u0017oyD p\\~}L&u\u00063pU*5\u0013~r@0h\u001dob\u000b1~\u001cytWmR?tiL-V\u0013mE@;o\u0007oth\"u\u0013ztW";
      n[30] = "soA\u0011G*wrA\u0000Z*4}\u000e\u0017]6nr\u0003J@-nhA-G7(T\r\u000eL nV\u000e\u0014";
      n[31] = "\tLH?F`\tL_cJo\u0013\u0007_}Jz\u0014v\u0005#\u001b0";
      n[32] = "\u0011HS\u0016\u0003q\u0012F\u000b\u0011Ds\u001e\u0007c\u001eAz\b";
      n[33] = "np\u001f\u0012\u0015lm~G\u0015Rna?9\u0012Oj";
      n[34] = "t\f0\fE\u000b\u0001.3\u0002\u001d\fF,?C|\u001aJ.\u0015\u001dG\u0003@.a";
      n[35] = "\u0017{R\bH\u0018\u00124m\u0007\u0016\u0004\tIP\u001b\u0003\u0010\u0010";
      n[36] = "cN'<1\u0019cN0`=\u0016y\u00050~=\u0003~tb*lF";
      n[37] = "\u0011'\u0014\u0012\u0019Y\u0011'\u0003N\u0015V\u000bl\u0003P\u0015C\f\u001dQ\u0005G\u0007";
      n[38] = "Q \u0015\u0002\u0011\fQ \u0002^\u001d\u0003Kk\u0002@\u001d\u0016L\u001aS\u001e";
      n[39] = "t==\u007f\u0011\u0015t=*#\u001d\u001anv*=\u001d\u000fi\u0007z`L";
      n[40] = "on74-Gon h!Hu% v!]rTu)x";
      n[41] = "o\\Vd\tRo\\A8\u0005]u\u0017A&\u0005Hrf\u0013zT\u00022";
      n[42] = "UN^f!xIT\\:;lYW\u0017+?d_RMfɈ";
      n[43] = "\u001cb6g\u0019f\u0000x4;\u0003r\u0010{\u007f*\u0007z\u0016~%g\nc\u001a>7,\ng\u0006b4g\b|\u001e}0'\u000f=\u0012b6g\"g\u0016}\u0003,\rv\u0001u?*\u000e";
      n[44] = "\u0000#zQBn\u001c9x\rXz\f:3\u001c\\r\n?iQQk\u0006\u007fZ\u0013_y\u000e=n";
      n[45] = "+\u0000|\u00057T+\u0000kY;[1KkG;N6:;\u0018j";
      n[46] = "[a\u0005N77Y\u007fL-<,Fz\u001aS%jR@\u0016\u0001>3";
      n[47] = ")fY\u001b b)fNG,m3-NY,x4\\\u001c\u0005}2w";
      n[48] = "sP\u0014Y':sP\u0003\u0005+5i\u001b\u0003\u001b+ njQG}j$";
      n[49] = "g!\u0017@b5n/\u0014\t!8h/\u0000\u000b<>*>\u0013\u001ej6m \u001f@]?j*\u001f\u001c_3t+\u0016\u0007a?";
      n[50] = "\u0007uKRR>\u0007u\\\u000e^1\u001d>\\\u0010^$\u001aO\rE\tg";
      n[51] = "B47te\u001aB4 (i\u0015X\u007f 6i\u0000_\u000epi:";
      n[52] = float.class;
      o[52] = "java/lang/Float";
      n[53] = "3\u0017:LO\u001a1\ts/D\u0001.\f%Q]G:";
      n[54] = "\u0017/";
      n[55] = "\u0004\"\n\u0017JL\u0004\"\u001dKFC\u001ei\u001dUFV\u0019\u0018M\u000f\u0015\u0015";
      n[56] = "R\u0011YR\u001dbR\u0011N\u000e\u0011mHZN\u0010\u0011xO+\u001cLF;";
      n[57] = "X\u0000[hN\u0013X\u0000L4B\u001cBKL*B\tE:\u001ev\u0017N";
      n[58] = "-N\u001a\rJ!1T\u0018QP5!WS@T='R\t\rY$+\u0012\bWQ81\u00124W]9\u0017H\u0014OK";
      n[59] = "Fzm\u0001BQMu|N.DX~";
      n[60] = byte.class;
      o[60] = "java/lang/Byte";
      n[61] = "rQ\u0004U(%y^\u0015\u001aE!yB!Qw<}^\u0011Q";
      n[62] = "\u0001\b\u0014dDi\u001d\u0012\u00168^}\r\u0011])Zu\u000b\u0014\u0007d_q\u001e\u0016]ɵ";
      n[63] = "~i{0#\u0006q|#\u0004_$Qfn>i\rf";
      n[64] = ";\u0007\u0017>/\f8\tO<i\u0003#\u0015\u0004+/!9\u0007\u0013,d\u0016";
      n[65] = "\u007f\u0006";
      n[66] = "*X\r$z\u0018%Z\u000e7=\u001f9\u00176 '\u0018!^\u001e\u0001=\f%J\u000f";
      n[67] = ":\u000e";
      n[68] = "-p";
      n[69] = "\u0014=\nq\u001a\u000e\u001f2\u001b>g\u0016\f5\u0012wv\u0017\u00170\u0018uF";
      n[70] = "!7PY\u001b!\"9\b[].9%CL\u001b\u001c?7H\\T=/\u0015NYG<.\"U";
      n[71] = "6.\u0007\u0006\t@C\u000e\f\t\u0018\u000f\"\u0000\u0007\u0002\u001cUV";
      n[72] = "C1{k@+C1l7L$Yzl)L1^\u000b>}\u001dp";
      n[73] = "\f)\flZ{\f)\u001b0Vt\u0016b\u001b.Va\u0011\u0013Iu\u000e ";
      n[74] = "OnkYM0Ilx@\u0010L\u0018bgO\u001b\u001bF92\u0017wu\u00188mW\u001b!\u0012:pQ";
      n[75] = "\u000b\u001bT{m7V\u001eRc\u0015;\b\u0001VS/kVY.9|1W\t\u0010:/2Rd";
      n[76] = "tNi[H0|\u0005,\\t.|\u0000Q\u0007\f5m$l\u001b\u0019!t\u007fvPE!q\u0011p\u000eI(\u0011\u0018(\u000fE%,\u001fp\u0018LHv\u001bq\u0010\u001e3k\u0016q\ft";
      n[77] = "\u001a=$\u001d/\u007f\u00109c\u0007F|L/^\u001f)|L)\u001aD\u007f}X0*@!-OS";
      n[78] = "js\u0002\u0019K\u001d6 Q\u0000Pg-'\t\u001bO =NT[^\u0004kt\fVMW=NT[M\u0018:4\b\b\u001e\u0001!N";
      n[79] = "^?l\t|TP#t\u0002\u0017R\u00065h\u0003~^?;h\u0013z8Q80\u0016*\\\u00116sV\u0017";
      n[80] = "^\u0005lV|TG\u0003v[L\fAEvP >\u0012\u0001(\nqiQ\u0005kZp\u0018N^(71UQT*F.\u000e\u00129d\u000b6\b\u001c\u0004}\r,\u0005,";
      n[81] = "\u0017B\u001c6\u0014[]\u001b\u0002-%C\u0000\u0002\u00005IqTC[k%\u001fVCPjBZ\u0016\u0004\n8%";
      n[82] = "Ve]BooX`^\u0012\u0010\u007fUsX\u0010G+\f\"\u0002|ik\u000fd@\u0000-zPz";
      n[83] = "M7,:nw\u001f4\u007fdPmM6#]-.Y!y,2u\u001aL|1-{B(,%j/CL/\"=q\u001e6yf3~$";
      n[84] = "\u0001HvK)l]\u0018hG8TU\u0011zG(98\n-])hI\u0015v\u001eDm\b\u0019,\u001f.=\t\u0017nQD)\u0004\n|\u001c56_I\u0011";
      n[85] = "'bt&2Ov}{ X^1{\u0012sd\u001bv`{,(Es\u0007(ue\u001c+nw9;\u0019L=.tbA%bb*g&";
      n[86] = "\u0006`\b2\u0019*C OhKMZ6IbF!hg\u000b;\u001fMMgOc\u0011pTaUn!t\u0004&G>L5\u00024Wc!'@6V8[q\u00048Y\u0002";
      n[87] = "fK!Bu\u001boHx]\u001a\u000ffUzDv=6\u0016*\u0019$jfO|G'\u00056PjB\u001aZa\u0015b\u001e~\u001aoV\"#";
      n[88] = "\u0004Gcx\u0016.\u0011Yq>.+\u0006_i&B\u0019W\u00181p.)\u000fBx+U4\u0002BdAA*\u0001\u001a1!T4\u0013\\\t";
      n[89] = "=j_\u0007a<mt\bwqf_mO\u0017\rg65Z\u0017cah9Sw";
      n[90] = "B%</;.\u001a&w5&@&\u0015I\u0012f@Byixi*\u0012xg:'";
      n[91] = "4K`u?H+\u0010#\u0018\u007fC(\u0012\u001de?D$Klzd\u0007I";
      n[92] = "'m\u0013I\u0012s86P$To\"5\u0007OCK>5nY\u0012\u007f7m\u001fFI<Z,RYC>+3\t\u001a.\u007ff,\u0003\u0018_`=on";
      n[93] = "^`WsL|@jOlpp^hHy'\"\u000e;\u0017,psYcH(\u001f#FuM";
      n[94] = "_\u0003'FQ]TOyP)Ȗn\u001azOFE\u0007Ke@@";
      n[95] = "Wvk}\u007fF^u2b\u0010RWh0{|`\u0005%n \u0010VDv2llO[o!\u001c";
      n[96] = "0+\u000e\u0010\u001d=/pM}E!+x\u000f\u001d!q$vK\u0010\u001frwuN}";
      n[97] = "ni:G#\u0016(gpEHP\u0013$7_%@b;l\u001cH\u0001/$f\u001e9\u001etg\u000b";
      n[98] = "\u000edJf&\u001a\u00144M|HǕr7@mqO\u0012\"^\u007f7w\u0018'Idr\rNcGkH";
      n[99] = "6\u001dN\u0000-\u0002)F\rm\u007f\u00141DZ\u0011\u0011\u000ew\\^Q`\u0011,\u001f3T}\u000e\"GW\u0004iIvF3\u0010-\u000e&\u001dB\u000fvMK";
      n[100] = "jY\u001871\u0010,\u0005\u001e6\u000b\u0016r\u001b0fw\u0014t\u0013up1\u0003-Y\u000b6m\u0005,c";
      n[101] = "8\u001b.U9X:\u000bs\bWP-\rv^;bpI.\u0000WX\"JwV&Q!\u0013h9/N|\u0010g\u0004=\u0004\u007f\u001e\u0016@-\u000e:\rj\u0004<Q$q";
      n[102] = "7\u001c\u0007PY\u0013hK\u0006Aaơ\u000bH\n^Y\u001c5KY]\\q";
      n[103] = "=p\u0014R!X\"+W?gD8(\u0000Tp)yr\u0000\u000f#\u001906UAw)yr\u0000\u000f#\u001906UAw)=p\u0014R!X\"+W?";
      n[104] = "G2\u001a`2^L~DvJÃvzLc:@K*R4J";
      n[105] = "3\u0012\u0017[\f.8\u0013\f\u0000vv,\u0010\t[\u001aD{QS\rN\u00130\f\u0006R\u001ah#\t\u0017\u0007va}\u0016\b\fKx{\f\u0005<Kz T\u0004\u0002H)#Qi\u0001\u001fry\u0001W\u0002Lq|lP\u0004\u0018(q\u0015XM\u0015r<lP\u0004\u0018(q\u0015XM\u0015r<lTU\u0017+,RW\u0006\u0014.AQ\u0000]N~\u007fRS^K\u0013|\u0005\b\u0004\u001b-\u007fV\u000b\u0001v.(\rQQH-{\u000eT<\u001cl,\u000fSFJ(\"\u0000i";
      n[106] = "thd\\ti>1zGEqc(x_)C0m)\u0006~\u0014rm$D +m?vWE";
      n[107] = "\nJW\u000b\"e\u0015\u0011\u0014fqy\u000b<[\u001asowO@\nyl\f\u001a\u0016Yy{w";
      n[108] = "&\u0013OUUB<CHO;ΌZ\u0012HU\u0003Bd\u0011\u001bV\u0006";
      n[109] = "\u0001\u0012\f[e&\u0014\f\u001e\u001d]#\u0003\n\u0006\u00051\u0011POW^dFS\u001f\u0007Z0xPL\u0004_]{\u0007\u0017^\u000fcxT\u0014[b`/\u000fN\u000b\\c|\fKf\b\"+\rL\u001c^f%\u0002v";
      n[110] = "x9& Km><d5\b\u0007-1w1J{Air0V\u007f:<$cVhA";
      n[111] = "B\u0013icXdI_7u \u007fs\u00014m\\v\u0019\u0018,hO\u0016\u0013\u00040p@|\n\u001c5c ";
      n[112] = "l/_`T^gc\u0001v,Ƃ]m\r3T\u00119-\u0003p\u0014,3\"VkPJ'l\u0015r,";
      n[113] = "y\u0005\u0011>\u0001\u001fmKR'}\u0012s\u001d[7}\u0013h\u0017C`\u0007E,\u0019LZ";
      n[114] = "If6 y6W32.\u0012\"Xb;,Eq\u0007?o{\u0012=Y`1,i.\\qd";
      n[115] = "x4c?\u001ej\u007f';e\u0018U('{kF9A\"?{Mi0=d8 l*?:8\u001fk9g`> ";
      n[116] = "\u0006UC00BWJL6ZD\u0000Lb%\u0016F\u0003YX;&+W\f\u0018e=B\b@F`Z\u0011Q\r\u001f83N\u001dS\u001a_`\u0017P\nB6?[\u000e\u000f%";
      n[117] = "3Hj7n6uM(\"-\\eL(\nr'vH2 y\\w\u001d)&(-hFjK-54].!k0vHmK";
      n[118] = ">K\u007f<\u0005vnU(L\u0006&xly7\u000e/yY~\u0014\u00007d%np\u0014&8Tq+WK";
      n[119] = "3\u001b\u000bN\"\u0015~ML\u0015HoB:j.\u0005q\u0003LPNt@<\u0001\u0006\t/";
      n[120] = "M\u0002\u0004x\u0002c\nW\t~\u0011\u001e\u001bP\u001bL\u0003d\nP\u001dV6\u001e\t\u0001\u001azRo\u0016ZY\u0017";
      n[121] = "3\u0010C;_\u0010`\u001cI)o\u00046\u0014\u000e5(\u0014_A\u0018eW\u0015`\u0002\u001f3\u0000z3\u0010C;_\u0010`\u001cI)o";
      n[122] = "o}tz07d1*lHŹ^b..)*/k-w6";
      n[123] = "+P\u0002k0\u0005a\t\u001cp\u0001\u001d<\u0010\u001ehm/oUO1<x/\n\u0011r|\u001e5T\u001c7\u0001";
      n[124] = "\u001e.8,;X\u0015bf:Cρ/#g3sJP0f1=";
      n[125] = "\r\u001fm0!F]\u0001:@(\u0018[\u0010{;MK]My})\u000bS\u000e9@";
      n[126] = "\u00029\\1.\u001b\u0016w\u001f(R\u0018\u0001:\r2>*P{WiR\u0017\u0013+\u000eo(AW%\u0001U";
      n[127] = "HH$d`HAK}{\u000f\\HV\u007fbcn\u0018\u001a!439HLya2V\u0018Sod\u000f\u0003\u0019\u0017%bf\\UI \u0005";
      n[128] = "(Z\n\fZVxD]|Y\u0006nr\u000f\u0019[ko\b\u001b\u0011\n\u001apSX|";
      n[129] = "V<WWo\u0013\u001e>NZcrC\u0000T\f#\u001fSqKW`r\u0012<T]b\u0003\rg\u00170";
      n[130] = "4,JC9Zm%\u0014\u0010AW`>%A%E`BA\u0014|\u0002j+\u001eX\"\u0007\r";
      n[131] = "\u000f\u001e5KRb\u0015N2Q<ѳsPgP]?NIaJP";
      n[132] = "7\",Y,h)(4F\u0010d7*3SG6gyk\u0001\u0010g0!3\u0002\u007f7/76";
      n[133] = "\rj+0q\u0013Y:q?wvQ=5?s\u001ackyc$N4m >,\u001b\nns=)v\t9(gyH\nj+b\u0014";
      n[134] = "YV\u0016\u0000?mC\u0006\u0011\u001aQа%\u0018D\u001b00\u0018\u0001B\u0001=\u0000";
      n[135] = "\u001fJ\\\u0006v\u001dU\u0013B\u001dG\u000e\u0004\u001bD\u000e\u0010Y[F\u001fb<\u000bU\tC\u000e|]\n\u0015";
      n[136] = "\u001ff\t\u0013KNSy\u001d\u00150Ü\"*\u000bVI@\u001c%\u000bPW";
      n[137] = "f\bAx_{+^\u0006#581*\u001c Q%-oL/\b|9P\u000f(^+V^\u0016y\r+i\u001d\u0011/ZD";
      n[138] = "5\f\u00024K_>@\\\"3ơ\u0004CH0\u000bV{\u000fW$\r";
      n[139] = "+<\u0004e\u007f\u0015 pZs\u0007Қ\u001a~V6\u007fZ~>Xu?g";
      n[140] = "\u001ar*7dV\u0011>t!\u001cŧ+1ye$K\u0014r~3s";
      n[141] = "'W<}U\u001dt[6oe\u0013,Qc@\f\u00136Z\f/\u000eJsX3l\t\u001c$7";
      n[142] = ":hU:\u0011Z|m\u0017/R0~y\u0007/\u0017]\u00038\u0001*\fHxmWy\f_\u0003k\u0014+\b\ny=P%\u00070";
      n[143] = "Y\u0014TJ0_MZ\u0017SL\\Z\u0017\u0005I n\u000bV_\u0013LVS\u0001\\\u0016,CM\u0013\u001a.";
      n[144] = "\u001d\u0010h*\"s\u0016\\6<Zʦ,R:y\"<H\u00124:b";
      n[145] = "\u00045/a\u0004#\u0011+='<&\u0006-%?P\u0014Wj\u007fe<y\u0005=54\u0001)\u001bjE2C.\bk?d\u0007 \u0007Q";
      n[146] = ";\u000fZ\u0003\u000bPk\u0011\rs\n\u001d`\u001aJ\bg]k]NN\u0003\u001de\u001e\u000es";
      n[147] = "{N#,s\u007f?_|2\u000fmcY|:X:8\u000e\u0018oeoeLc:3<e[";
      n[148] = "##a= +6=s{\u0018 ( pi\u0018!3*h>bww$g\u0004";
      n[149] = "&\n\u0007\u001d(`<Z\u0000\u0007FѐZX\u0016M\"q<LX\u000e;";
      n[150] = "KI\u001a?\n.\r\u0015\u001c>0,N\u001a\u0011|T9H\u001ew>\b>\u000fC\u000e6A3U\u000ew>\b>\u000fC\u000e6A3U\u000ew>\b*T\u0002\u000bf\toX\u001dw";
      n[151] = "I\f\u001c.\u001a%P\u0014\u0019=z&E\u0005&/\u00027S\u0004\u0006)\u0017#)\t\u00183\u0006/C\u0010\u00006\u0015OC\u0016\u00101@5\u0015R\u001e>z";
      n[152] = "g\u0001\u0018l\nF!]\u001em0@e@\u0015\u0011YDbZ\u0005TO\u0002u\u0003O*\t^s\u0002u";
      n[153] = "\u000f3\\\u0017\u001a7\u0016,E\u0004j$\u00031e\t\u0010*\b\">\bV6\u0003qO\u0017\run";
      n[154] = "\u0007{od\u0012n\t~l4m~\u0004mj6:*]<>Z\u0003oTdr<\u0017!\u0017}";
      n[155] = "\u00179\u0010\u0007j@\u0014&JC\u0015H\u0019>i\u0015m\\t!W\u0004mZ\u0019-RMp'";
      n[156] = "4`Yv.Px\u007fMpUΫ\t(\\\"%C4xBu";
      n[157] = "{V\u001an;\u0014p\u001aDxCļJFY`}\u00194H\\c-f [Oby\u001cv\u001fAmC";
      n[158] = "=U6|J\u0001'\u000b;97\u0002.O9f[0}\tc:\u000fg'L#~O\u0000zI%f7\u001e9\b#}KZ(W=\u0001H\u00003\u00039~[\u00011MYkH\n \t#=\f\u0004/3";
      n[159] = "\u0007`4~\u0012\b@59x\u0001uѕ_n.\u001d\u001aR\"){\u0010\u001cA";
      n[160] = "\u0012Zs\u0016,\u0016\u001bY*\tC\u0002\u0012D(\u0010/0D\u0001uH\u007fgFVs\u0010?\u000b\u0012\\q\r9gORt\u000f~\u0003\u000f\\7OC";
      n[161] = "xat2=]td=/@_vf\fw)Q#w2tzR&\u001a6v}\n|si:#\u000f\u001b";
      n[162] = "\u0005*-<i>Z},-Qґ9~ 2i1\u0007}s1l\\";
      n[163] = "`bI(;\u00186u\u00165YHrbS%?_SyL%\u001cBk|H3Y\u0012d%\u0011'fQcsFH";
      n[164] = "BgT\u001e\r0Et\fD\u000b\u000f\u0007ko[In\u001dc4Z\u000fr\u00160EET1{";
      n[165] = "\b 7\u0011-C\u0012p0\u000bCȍt!0\u0011{CJ\"c\u0012~";
      n[166] = "\fbUF4\u000f\u0000g\u001c[I\t\b\u007fQW(\u0004\u0014Z@OI_\u0006x\u0015Sw\\U{\u0010>y\bSa\u0010Z9\u0006\u0010!-";
      n[167] = "gc([!tlb3\u0000[,xa6[7\u001e($j\u0000kIj';\u0004a7,{=\u0005[";
      n[168] = "{7f\u0006\u0005)p{8\u0010}¾Ju4U\u0005f.5:\u0016E[";
      n[169] = "`M3f\u001b\\z\u001d4|uɡ\u001cL4fM\\\"OgeH";
      n[170] = "\u000f\\\u0001bOS\u0002U\t:uJ\u00199\u0016d\tKCD\\=\u0017P";
      n[171] = "d|\r],*o}\u0016\u0006Vr{~\u0013]:@):C\u0007i\u0017ie\u0003\n6hzd\u0001DV}io\u0010\u0000,+-a\u001f:";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      } else {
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
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(214801996406119L, 0L);
            }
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
      } else {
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
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(214801996406119L, 0L);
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
               var23 = f(214801996406119L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'g' && var8 != 'y' && var8 != 'C') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_5A7934" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
