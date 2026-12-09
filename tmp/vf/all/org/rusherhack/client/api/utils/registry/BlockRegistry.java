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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2185;
import net.minecraft.class_2190;
import net.minecraft.class_2199;
import net.minecraft.class_2244;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2478;
import net.minecraft.class_2480;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class BlockRegistry {
   public static final HashMap<String[], class_2248[]> WILD_CARDS;
   public static final Map<String, class_2248> BLOCKS;
   private static String ţ;
   private static final long a = C_D10D50.a(6093374070246374952L, 2076182416829697735L, MethodHandles.lookup().lookupClass()).a(44055687874078L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[67];
   private static final String[] f = new String[67];

   public static class_2248[] findBlocks(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/registry/BlockRegistry.a J
      // 003: ldc2_w 5501762499697
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 8488443805378627735
      // 00b: lload 1
      // 00c: invokedynamic Ø (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 8487301786162377209
      // 01a: lload 1
      // 01b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 5
      // 023: sipush 25199
      // 026: ldc2_w 8700550694402222659
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic l (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 8488117270985438095
      // 033: lload 1
      // 034: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 3
      // 03a: ifnull 07b
      // 03d: ldc2_w 8491007998937540837
      // 040: lload 1
      // 041: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifeq 08f
      // 049: goto 056
      // 04c: ldc2_w 8487545395326748213
      // 04f: lload 1
      // 050: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: sipush 7007
      // 05b: ldc2_w 2757118079192634235
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic l (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 8488866909019491763
      // 068: lload 1
      // 069: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: goto 07b
      // 071: ldc2_w 8487545395326748213
      // 074: lload 1
      // 075: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: ldc2_w 8487403936182078151
      // 07e: lload 1
      // 07f: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w 8488586066279714491
      // 087: lload 1
      // 088: invokedynamic í (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: astore 5
      // 08f: new java/util/HashSet
      // 092: dup
      // 093: invokespecial java/util/HashSet.<init> ()V
      // 096: astore 4
      // 098: ldc2_w 8487088649453407980
      // 09b: lload 1
      // 09c: invokedynamic ÿ (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w 8488967760704711694
      // 0a4: lload 1
      // 0a5: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w 8488372531388357885
      // 0ad: lload 1
      // 0ae: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 0
      // 0b4: aload 0
      // 0b5: ldc2_w 8488369529641877778
      // 0b8: lload 1
      // 0b9: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 152
      // 0c1: aload 0
      // 0c2: ldc2_w 8489114674796807603
      // 0c5: lload 1
      // 0c6: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: checkcast java/util/Map$Entry
      // 0ce: dup
      // 0cf: astore 6
      // 0d1: ldc2_w 8489239703030886179
      // 0d4: lload 1
      // 0d5: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: checkcast java/lang/String
      // 0dd: dup
      // 0de: astore 7
      // 0e0: aload 5
      // 0e2: ldc2_w 8487466006376423496
      // 0e5: lload 1
      // 0e6: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 3
      // 0ec: ifnull 178
      // 0ef: aload 3
      // 0f0: ifnull 129
      // 0f3: goto 100
      // 0f6: ldc2_w 8487545395326748213
      // 0f9: lload 1
      // 0fa: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ifeq 0b4
      // 103: goto 110
      // 106: ldc2_w 8487545395326748213
      // 109: lload 1
      // 10a: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 4
      // 112: aload 6
      // 114: ldc2_w 8485291892502872795
      // 117: lload 1
      // 118: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: checkcast net/minecraft/class_2248
      // 120: ldc2_w 8487751917427246962
      // 123: lload 1
      // 124: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: pop
      // 12a: aload 3
      // 12b: ifnonnull 0b4
      // 12e: ldc2_w 8488063578326712644
      // 131: lload 1
      // 132: invokedynamic Ø (JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ifeq 148
      // 13a: bipush 0
      // 13b: goto 149
      // 13e: ldc2_w 8487545395326748213
      // 141: lload 1
      // 142: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: bipush 1
      // 149: ldc2_w 8488208066388828788
      // 14c: lload 1
      // 14d: invokedynamic Ø (ZJJ)V bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w 8488252262666339945
      // 155: lload 1
      // 156: invokedynamic ÿ (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w 8487648893221322649
      // 15e: lload 1
      // 15f: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w 8488372531388357885
      // 167: lload 1
      // 168: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: astore 0
      // 16e: aload 0
      // 16f: ldc2_w 8488369529641877778
      // 172: lload 1
      // 173: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ifeq 213
      // 17b: aload 0
      // 17c: ldc2_w 8489114674796807603
      // 17f: lload 1
      // 180: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: checkcast java/util/Map$Entry
      // 188: dup
      // 189: astore 6
      // 18b: ldc2_w 8489239703030886179
      // 18e: lload 1
      // 18f: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: checkcast [Ljava/lang/String;
      // 197: dup
      // 198: astore 7
      // 19a: arraylength
      // 19b: istore 8
      // 19d: bipush 3
      // 19e: bipush 4
      // 19f: iand
      // 1a0: bipush 1
      // 1a1: dup
      // 1a2: pop2
      // 1a3: dup
      // 1a4: istore 9
      // 1a6: iload 8
      // 1a8: if_icmpge 16e
      // 1ab: aload 7
      // 1ad: iload 9
      // 1af: aaload
      // 1b0: astore 10
      // 1b2: aload 5
      // 1b4: aload 10
      // 1b6: ldc2_w 8487466006376423496
      // 1b9: lload 1
      // 1ba: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: aload 3
      // 1c0: ifnull 1a3
      // 1c3: aload 3
      // 1c4: ifnull 178
      // 1c7: aload 3
      // 1c8: ifnull 210
      // 1cb: ifeq 20b
      // 1ce: goto 1db
      // 1d1: ldc2_w 8487545395326748213
      // 1d4: lload 1
      // 1d5: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: aload 4
      // 1dd: aload 6
      // 1df: ldc2_w 8485291892502872795
      // 1e2: lload 1
      // 1e3: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: checkcast [Lnet/minecraft/class_2248;
      // 1eb: ldc2_w 8487317214709298776
      // 1ee: lload 1
      // 1ef: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w 8487145422831672134
      // 1f7: lload 1
      // 1f8: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: pop
      // 1fe: goto 20b
      // 201: ldc2_w 8487545395326748213
      // 204: lload 1
      // 205: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: iinc 9 1
      // 20e: iload 9
      // 210: goto 1a6
      // 213: aload 4
      // 215: bipush 2
      // 216: bipush 5
      // 217: iand
      // 218: bipush 1
      // 219: dup
      // 21a: pop2
      // 21b: anewarray 129
      // 21e: bipush 1
      // 21f: dup
      // 220: pop2
      // 221: ldc2_w 8485221721249017929
      // 224: lload 1
      // 225: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: checkcast [Lnet/minecraft/class_2248;
      // 22d: areturn
   }

   public static String getID(class_2248 var0) {
      long var1 = a ^ 73750551350662L;
      return b<"í">(b<"í">(b<"ÿ">(5494365447839190409L, var1), var0, 5491582809754398009L, var1), 5492740109759348615L, var1);
   }

   static {
      long var9 = a ^ 131115465008303L;
      a();
      b<"Ø">("zkaVFc", 7283812765971977893L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[34];
      int var5 = 0;
      String var4 = "ù\u0095\u009bnõüê\u009e\u0093kjGëÆ\u0092x \u00ad\u0001\u0098û¥\\\u0005ó`Ø\u001d\r@\u008dç\u0085\u0081\u0087Ìu\u001bC\u009b®£ù39=:ñá\u0010\u008e¾£îí\u0007(Uõe\u009bNë>nl ÍÉ\bSeß¯ÜRÄ«bqTÙ3\u0090#\u000e\b(D\u0010@+\u0002ÁÍ&,\u001a¦\u0010Ù¨\u008eö,>\u009c¦3¿\u009fÝè2¬3 r^\u0095\u0085ª>þy¤\u009dê¯YM\u0017E4½úH\u0083|dÌ³ÀÿÌ=û\u009bã\u0018o\u0010\u0080\u0015\u0094M6\u0093ýi\u0086®\u0006\u008fg®Í\u0015 \u0084^\u0003\u009e\u0015\u0010©C\u0017OzÏ\u0010\u0093\u0080ÆÃ½|.Ã\u0090\u0010ÂÜ¯\u008aåßÊ|þ\u0016O[]\u001fzY ^\u009fÝöU\u0018\u001f\u008db¼c´çØö;Ú\u0018\u00ad¿qr\u009aK Ï\u0090Ñ(\u0014®`\u0010\u0002ªV\t`;¯ö\nj§_g)2Â\u0010OðQ¥\u0083\u0091BYÔ|½.o§Ï¢\u0010RT\u0084c×\u0004þQ\u009c(\u00985Ø\u009d8-\u0010[HÂKÖýèkÍ¥ð;Êhõ\u0017\u0018\u007f\u008djÿßÀ½l1µ\u001d\u0085wN»h\u0006±\u001bÜ~\u009dõü\u0010(\u0017ðB°ìÇË°\u0090®ù!Ø£Ç\u0010|H8Ïoà\u0091$úO\u008cò\u009aë¨N\u0010×\u0018,XbæÓ(¶õâ×\u0012ÿ»*\u0018\"â¦C§\u0013\u008bÄj\u0012û¬\u001bÒ\u008a\u001bË3º\u0015\u009d\u0017óY W\u0085±@ý\u009e\u0093Pgñr\u0092\u008bÊJæ«m\u0090Ä\b-Z§ÓÛv$UØ_± -3Õ\u008b\u007f\u0003µ;²Í§¢CI/\u009aÇzYrg\u0086|®\"\u008e\u008fuíT&Û ØÞëîQ=ü\u000bc¯ôRA\u0007T\u0011\u0017c5Oß)P\u001a\u001dÛ®²é¨\u0019,\u0018Gø\r\u008aôb'\u009f0*uÏç\u0011§7ñ¦\u0095Ü>üÔÊ\u0010\u0084\u0013%D\u0085Þ*ý#L\u000b% 0\u0007í º=S¦¼ç\nC¿\u007f\u0001\u0010\u0094¸\u0099 \r\u009aôÂ\u001b\u0019\u0006+\t²\u008e\f?£\u0094u É\u001dE·\u008cq\u0090ªfÊ&\u0004è\u0083\u000f\u0080qªYñ\u009dúå\u0013½ªXá!\u000e¹\u007f\u0010\u0087ÏÂÍi#ØXå\u0002ª&\u0013³¬I\u0010\u009a\u009e\u008d\u0011ßLØýn\u001d\u001b9\u0016\u0080õþ\u0010b\u000e[@Íc\u000fN\u0088\u0094Ú1\u0084\u0093Ý\b\u0010HæA\u0019{:è\u0092éUa\u0006QÓ\u0088\u0099\u0010 \u007fí\u009eÀe\u009b-,1\u0017\u0006ÅS\u00adw\u0010W\u0090`\u0004ù\u009aÍ\u0015P¦áÀ;I°ë";
      int var6 = "ù\u0095\u009bnõüê\u009e\u0093kjGëÆ\u0092x \u00ad\u0001\u0098û¥\\\u0005ó`Ø\u001d\r@\u008dç\u0085\u0081\u0087Ìu\u001bC\u009b®£ù39=:ñá\u0010\u008e¾£îí\u0007(Uõe\u009bNë>nl ÍÉ\bSeß¯ÜRÄ«bqTÙ3\u0090#\u000e\b(D\u0010@+\u0002ÁÍ&,\u001a¦\u0010Ù¨\u008eö,>\u009c¦3¿\u009fÝè2¬3 r^\u0095\u0085ª>þy¤\u009dê¯YM\u0017E4½úH\u0083|dÌ³ÀÿÌ=û\u009bã\u0018o\u0010\u0080\u0015\u0094M6\u0093ýi\u0086®\u0006\u008fg®Í\u0015 \u0084^\u0003\u009e\u0015\u0010©C\u0017OzÏ\u0010\u0093\u0080ÆÃ½|.Ã\u0090\u0010ÂÜ¯\u008aåßÊ|þ\u0016O[]\u001fzY ^\u009fÝöU\u0018\u001f\u008db¼c´çØö;Ú\u0018\u00ad¿qr\u009aK Ï\u0090Ñ(\u0014®`\u0010\u0002ªV\t`;¯ö\nj§_g)2Â\u0010OðQ¥\u0083\u0091BYÔ|½.o§Ï¢\u0010RT\u0084c×\u0004þQ\u009c(\u00985Ø\u009d8-\u0010[HÂKÖýèkÍ¥ð;Êhõ\u0017\u0018\u007f\u008djÿßÀ½l1µ\u001d\u0085wN»h\u0006±\u001bÜ~\u009dõü\u0010(\u0017ðB°ìÇË°\u0090®ù!Ø£Ç\u0010|H8Ïoà\u0091$úO\u008cò\u009aë¨N\u0010×\u0018,XbæÓ(¶õâ×\u0012ÿ»*\u0018\"â¦C§\u0013\u008bÄj\u0012û¬\u001bÒ\u008a\u001bË3º\u0015\u009d\u0017óY W\u0085±@ý\u009e\u0093Pgñr\u0092\u008bÊJæ«m\u0090Ä\b-Z§ÓÛv$UØ_± -3Õ\u008b\u007f\u0003µ;²Í§¢CI/\u009aÇzYrg\u0086|®\"\u008e\u008fuíT&Û ØÞëîQ=ü\u000bc¯ôRA\u0007T\u0011\u0017c5Oß)P\u001a\u001dÛ®²é¨\u0019,\u0018Gø\r\u008aôb'\u009f0*uÏç\u0011§7ñ¦\u0095Ü>üÔÊ\u0010\u0084\u0013%D\u0085Þ*ý#L\u000b% 0\u0007í º=S¦¼ç\nC¿\u007f\u0001\u0010\u0094¸\u0099 \r\u009aôÂ\u001b\u0019\u0006+\t²\u008e\f?£\u0094u É\u001dE·\u008cq\u0090ªfÊ&\u0004è\u0083\u000f\u0080qªYñ\u009dúå\u0013½ªXá!\u000e¹\u007f\u0010\u0087ÏÂÍi#ØXå\u0002ª&\u0013³¬I\u0010\u009a\u009e\u008d\u0011ßLØýn\u001d\u001b9\u0016\u0080õþ\u0010b\u000e[@Íc\u000fN\u0088\u0094Ú1\u0084\u0093Ý\b\u0010HæA\u0019{:è\u0092éUa\u0006QÓ\u0088\u0099\u0010 \u007fí\u009eÀe\u009b-,1\u0017\u0006ÅS\u00adw\u0010W\u0090`\u0004ù\u009aÍ\u0015P¦áÀ;I°ë"
         .length();
      char var3 = 16;
      int var42 = -1;

      label176:
      while (true) {
         String var43 = var4.substring(++var42, var42 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var43.getBytes("ISO-8859-1"));
            String var80 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var80;
                  if ((var42 += var3) >= var6) {
                     b = var7;
                     c = new String[34];
                     BLOCKS = new HashMap<>();
                     WILD_CARDS = new HashMap<>();
                     ArrayList var11 = new ArrayList();
                     ArrayList var12 = new ArrayList();
                     ArrayList var13 = new ArrayList();
                     ArrayList var14 = new ArrayList();
                     ArrayList var15 = new ArrayList();
                     ArrayList var16 = new ArrayList();
                     ArrayList var17 = new ArrayList();
                     ArrayList var18 = new ArrayList();
                     ArrayList var19 = new ArrayList();
                     ArrayList var20 = new ArrayList();
                     ArrayList var21 = new ArrayList();
                     ArrayList var22 = new ArrayList();
                     ArrayList var23 = new ArrayList();
                     ArrayList var24 = new ArrayList();

                     Iterator var25;
                     for (Iterator var45 = var25 = b<"í">(b<"ÿ">(7284251818253591712L, var9), 7283463764172154430L, var9);
                        b<"í">(var45, 7283109094945444300L, var9);
                        var45 = var25
                     ) {
                        class_2248 var26;
                        class_2248 var46 = var26 = (class_2248)b<"í">(var25, 7282627286057080173L, var9);

                        label188: {
                           try {
                              if (var46 instanceof class_2281) {
                                 var47 = var26;
                                 b<"í">(var18, var26, 7283790808100165944L, var9);
                                 break label188;
                              }
                           } catch (class_151 var40) {
                              throw b<"Ø">(var40, 7284470890674919147L, var9);
                           }

                           try {
                              if (var26 instanceof class_2480) {
                                 var47 = var26;
                                 b<"í">(var19, var26, 7283790808100165944L, var9);
                                 break label188;
                              }
                           } catch (class_151 var39) {
                              throw b<"Ø">(var39, 7284470890674919147L, var9);
                           }

                           try {
                              if (var26 instanceof class_2199) {
                                 var47 = var26;
                                 b<"í">(var20, var26, 7283790808100165944L, var9);
                                 break label188;
                              }
                           } catch (class_151 var38) {
                              throw b<"Ø">(var38, 7284470890674919147L, var9);
                           }

                           try {
                              if (var26 instanceof class_2244) {
                                 var47 = var26;
                                 b<"í">(var21, var26, 7283790808100165944L, var9);
                                 break label188;
                              }
                           } catch (class_151 var37) {
                              throw b<"Ø">(var37, 7284470890674919147L, var9);
                           }

                           try {
                              if (var26 instanceof class_2478) {
                                 var47 = var26;
                                 b<"í">(var22, var26, 7283790808100165944L, var9);
                                 break label188;
                              }
                           } catch (class_151 var36) {
                              throw b<"Ø">(var36, 7284470890674919147L, var9);
                           }

                           try {
                              if (var26 instanceof class_2185) {
                                 var47 = var26;
                                 b<"í">(var23, var26, 7283790808100165944L, var9);
                                 break label188;
                              }
                           } catch (class_151 var35) {
                              throw b<"Ø">(var35, 7284470890674919147L, var9);
                           }

                           try {
                              if (var26 instanceof class_2190) {
                                 b<"í">(var24, var26, 7283790808100165944L, var9);
                              }
                           } catch (class_151 var34) {
                              throw b<"Ø">(var34, 7284470890674919147L, var9);
                           }

                           var47 = var26;
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var47, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(1036, 1756710357728140536L ^ var9), 7283916610876728145L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var15, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var33) {
                           throw b<"Ø">(var33, 7284470890674919147L, var9);
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var26, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(19730, 2050291302896227831L ^ var9), 7282585876541136237L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var11, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var29) {
                           throw b<"Ø">(var29, 7284470890674919147L, var9);
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var26, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(8470, 7613826194216892917L ^ var9), 7283916610876728145L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var12, var26, 7283790808100165944L, var9);
                              b<"í">(var11, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var32) {
                           throw b<"Ø">(var32, 7284470890674919147L, var9);
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var26, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(22451, 7617376631339798336L ^ var9), 7282585876541136237L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var13, var26, 7283790808100165944L, var9);
                              b<"í">(var11, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var28) {
                           throw b<"Ø">(var28, 7284470890674919147L, var9);
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var26, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(27722, 7362571815752463532L ^ var9), 7283916610876728145L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var14, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var31) {
                           throw b<"Ø">(var31, 7284470890674919147L, var9);
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var26, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(32343, 3654466831957092024L ^ var9), 7282585876541136237L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var16, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var27) {
                           throw b<"Ø">(var27, 7284470890674919147L, var9);
                        }

                        try {
                           if (b<"í">(
                              b<"í">(var26, 7283352030339836806L, var9),
                              b<"Ø">(a<"l">(24717, 7137566135954307196L ^ var9), 7283916610876728145L, var9),
                              7282843802217250852L,
                              var9
                           )) {
                              b<"í">(var17, var26, 7283790808100165944L, var9);
                           }
                        } catch (class_151 var30) {
                           throw b<"Ø">(var30, 7284470890674919147L, var9);
                        }

                        b<"í">(
                           b<"ÿ">(7284079917929963058L, var9),
                           b<"í">(b<"í">(b<"ÿ">(7284251818253591712L, var9), var26, 7286596961502774288L, var9), 7283189400562030254L, var9),
                           var26,
                           7283617500812087122L,
                           var9
                        );
                     }

                     HashMap var48 = b<"ÿ">(7282925649231877815L, var9);
                     int var83 = 5 >> 2;
                     String[] var65 = new String[5 >> 2];
                     boolean var84 = true;
                     int var85 = 5 >> 3;
                     int var10005 = 1;
                     var65[var85] = b<"Ø">(a<"l">(18029, 6983612089121267357L ^ var9), 7282585876541136237L, var9);
                     int var86 = 3 ^ 3;
                     var10005 = (boolean)1;
                     class_2248[] var87 = new class_2248[var86];
                     var10005 = (boolean)1;
                     b<"í">(var48, var65, (class_2248[])b<"í">(var11, var87, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var49 = b<"ÿ">(7282925649231877815L, var9);
                     int var88 = 5 >> 2;
                     String[] var66 = new String[5 >> 2];
                     boolean var89 = true;
                     int var90 = 3 >> 2;
                     var10005 = (boolean)1;
                     var66[var90] = b<"Ø">(a<"l">(23871, 5583164432728507858L ^ var9), 7283916610876728145L, var9);
                     int var91 = 3 & 4;
                     var10005 = (boolean)1;
                     class_2248[] var92 = new class_2248[var91];
                     var10005 = (boolean)1;
                     b<"í">(var49, var66, (class_2248[])b<"í">(var12, var92, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var50 = b<"ÿ">(7282925649231877815L, var9);
                     int var93 = 3 & 5;
                     String[] var67 = new String[3 & 5];
                     boolean var94 = true;
                     int var95 = 3 ^ 3;
                     var10005 = (boolean)1;
                     var67[var95] = b<"Ø">(a<"l">(15119, 6085349617021887480L ^ var9), 7282585876541136237L, var9);
                     int var96 = 3 ^ 3;
                     var10005 = (boolean)1;
                     class_2248[] var97 = new class_2248[var96];
                     var10005 = (boolean)1;
                     b<"í">(var50, var67, (class_2248[])b<"í">(var13, var97, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var51 = b<"ÿ">(7282925649231877815L, var9);
                     int var98 = 3 & 5;
                     String[] var68 = new String[3 & 5];
                     boolean var99 = true;
                     int var100 = 3 & 4;
                     var10005 = (boolean)1;
                     var68[var100] = b<"Ø">(a<"l">(14102, 3135104392984309739L ^ var9), 7283916610876728145L, var9);
                     int var101 = 3 ^ 3;
                     var10005 = (boolean)1;
                     class_2248[] var102 = new class_2248[var101];
                     var10005 = (boolean)1;
                     b<"í">(var51, var68, (class_2248[])b<"í">(var14, var102, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var52 = b<"ÿ">(7282925649231877815L, var9);
                     int var103 = 2 ^ 3;
                     String[] var69 = new String[2 ^ 3];
                     boolean var104 = true;
                     int var105 = 3 ^ 3;
                     var10005 = (boolean)1;
                     var69[var105] = b<"Ø">(a<"l">(1014, 605182801676507914L ^ var9), 7282585876541136237L, var9);
                     int var106 = 2 & 5;
                     var10005 = (boolean)1;
                     class_2248[] var107 = new class_2248[var106];
                     var10005 = (boolean)1;
                     b<"í">(var52, var69, (class_2248[])b<"í">(var15, var107, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var53 = b<"ÿ">(7282925649231877815L, var9);
                     int var108 = 5 >> 2;
                     String[] var70 = new String[5 >> 2];
                     boolean var109 = true;
                     int var110 = 3 >> 2;
                     var10005 = (boolean)1;
                     var70[var110] = b<"Ø">(a<"l">(28849, 5298103189501405275L ^ var9), 7283916610876728145L, var9);
                     int var111 = 3 ^ 3;
                     var10005 = (boolean)1;
                     class_2248[] var112 = new class_2248[var111];
                     var10005 = (boolean)1;
                     b<"í">(var53, var70, (class_2248[])b<"í">(var16, var112, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var54 = b<"ÿ">(7282925649231877815L, var9);
                     int var113 = 2 ^ 3;
                     String[] var71 = new String[2 ^ 3];
                     boolean var114 = true;
                     int var115 = 3 >> 2;
                     var10005 = (boolean)1;
                     var71[var115] = b<"Ø">(a<"l">(8219, 4172890161911838967L ^ var9), 7282585876541136237L, var9);
                     int var116 = 5 >> 3;
                     var10005 = (boolean)1;
                     class_2248[] var117 = new class_2248[var116];
                     var10005 = (boolean)1;
                     b<"í">(var54, var71, (class_2248[])b<"í">(var17, var117, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var55 = b<"ÿ">(7282925649231877815L, var9);
                     boolean var118 = true;
                     String[] var72 = new String[4];
                     boolean var119 = true;
                     int var120 = 2 & 5;
                     var10005 = (boolean)1;
                     var72[var120] = b<"Ø">(a<"l">(30258, 9023024090433351376L ^ var9), 7283916610876728145L, var9);
                     var10005 = 5 >> 2;
                     var72[5 >> 2] = b<"Ø">(a<"l">(25523, 1707071067995929427L ^ var9), 7282585876541136237L, var9);
                     int var175 = 1;
                     var72[2] = b<"Ø">(a<"l">(4071, 5429468060424509196L ^ var9), 7283916610876728145L, var9);
                     var175 = (boolean)1;
                     var72[3] = b<"Ø">(a<"l">(17542, 1315287000463891559L ^ var9), 7282585876541136237L, var9);
                     int var121 = 2 & 5;
                     var175 = (boolean)1;
                     class_2248[] var122 = new class_2248[var121];
                     var175 = (boolean)1;
                     b<"í">(var55, var72, (class_2248[])b<"í">(var19, var122, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var56 = b<"ÿ">(7282925649231877815L, var9);
                     int var123 = 5 >> 2;
                     String[] var73 = new String[5 >> 2];
                     boolean var124 = true;
                     int var125 = 5 >> 3;
                     var175 = (boolean)1;
                     var73[var125] = b<"Ø">(a<"l">(5403, 2075082802485431780L ^ var9), 7283916610876728145L, var9);
                     int var126 = 3 & 4;
                     var175 = (boolean)1;
                     class_2248[] var127 = new class_2248[var126];
                     var175 = (boolean)1;
                     b<"í">(var56, var73, (class_2248[])b<"í">(var18, var127, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var57 = b<"ÿ">(7282925649231877815L, var9);
                     int var128 = 5 >> 2;
                     String[] var74 = new String[5 >> 2];
                     boolean var129 = true;
                     int var130 = 3 & 4;
                     var175 = (boolean)1;
                     var74[var130] = b<"Ø">(a<"l">(17673, 4343258890243759591L ^ var9), 7282585876541136237L, var9);
                     int var131 = 3 & 4;
                     var175 = (boolean)1;
                     class_2248[] var132 = new class_2248[var131];
                     var175 = (boolean)1;
                     b<"í">(var57, var74, (class_2248[])b<"í">(var20, var132, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var58 = b<"ÿ">(7282925649231877815L, var9);
                     boolean var133 = true;
                     String[] var75 = new String[2];
                     boolean var134 = true;
                     int var135 = 3 & 4;
                     var175 = (boolean)1;
                     var75[var135] = b<"Ø">(a<"l">(26921, 822348091097280978L ^ var9), 7283916610876728145L, var9);
                     var175 = 4 ^ 5;
                     var75[4 ^ 5] = b<"Ø">(a<"l">(16384, 9106034793597589716L ^ var9), 7282585876541136237L, var9);
                     int var136 = 3 & 4;
                     int var187 = 1;
                     class_2248[] var137 = new class_2248[var136];
                     var187 = (boolean)1;
                     b<"í">(var58, var75, (class_2248[])b<"í">(var21, var137, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var59 = b<"ÿ">(7282925649231877815L, var9);
                     boolean var138 = true;
                     String[] var76 = new String[2];
                     boolean var139 = true;
                     int var140 = 2 & 5;
                     var187 = (boolean)1;
                     var76[var140] = b<"Ø">(a<"l">(24611, 2378374780033792219L ^ var9), 7283916610876728145L, var9);
                     var187 = 2 ^ 3;
                     var76[2 ^ 3] = b<"Ø">(a<"l">(5078, 5009070382615595826L ^ var9), 7282585876541136237L, var9);
                     int var141 = 2 & 5;
                     int var191 = 1;
                     class_2248[] var142 = new class_2248[var141];
                     var191 = (boolean)1;
                     b<"í">(var59, var76, (class_2248[])b<"í">(var22, var142, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var60 = b<"ÿ">(7282925649231877815L, var9);
                     boolean var143 = true;
                     String[] var77 = new String[2];
                     boolean var144 = true;
                     int var145 = 3 & 4;
                     var191 = (boolean)1;
                     var77[var145] = b<"Ø">(a<"l">(9056, 143560047291710358L ^ var9), 7283916610876728145L, var9);
                     var191 = 3 >> 1;
                     var77[3 >> 1] = b<"Ø">(a<"l">(20215, 1912519025223521801L ^ var9), 7282585876541136237L, var9);
                     int var146 = 2 & 5;
                     int var195 = 1;
                     class_2248[] var147 = new class_2248[var146];
                     var195 = (boolean)1;
                     b<"í">(var60, var77, (class_2248[])b<"í">(var23, var147, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     HashMap var61 = b<"ÿ">(7282925649231877815L, var9);
                     boolean var148 = true;
                     String[] var78 = new String[4];
                     boolean var149 = true;
                     int var150 = 3 & 4;
                     var195 = (boolean)1;
                     var78[var150] = b<"Ø">(a<"l">(17726, 4030073424369180103L ^ var9), 7283916610876728145L, var9);
                     var195 = 3 >> 1;
                     var78[3 >> 1] = b<"Ø">(a<"l">(25297, 8224894983726725689L ^ var9), 7282585876541136237L, var9);
                     boolean var199 = true;
                     var78[2] = b<"Ø">(a<"l">(3252, 7128112601081484385L ^ var9), 7283916610876728145L, var9);
                     var199 = true;
                     var78[3] = b<"Ø">(a<"l">(12200, 8302406978229876545L ^ var9), 7282585876541136237L, var9);
                     int var151 = 5 >> 3;
                     var199 = true;
                     class_2248[] var152 = new class_2248[var151];
                     var199 = true;
                     b<"í">(var61, var78, (class_2248[])b<"í">(var24, var152, 7280125684241571880L, var9), 7280314264220135873L, var9);
                     return;
                  }

                  var3 = var4.charAt(var42);
                  break;
               default:
                  var7[var5++] = var80;
                  if ((var42 += var3) < var6) {
                     var3 = var4.charAt(var42);
                     continue label176;
                  }

                  var4 = "\u008et\u0003>iÎ\u009a\u0017\u0011ú\u0097ú\\î\u009c¼\u0010ÞÃ\u0015Z:ÌMo\u007f´\u008eÊÙ\u001d½}";
                  var6 = "\u008et\u0003>iÎ\u009a\u0017\u0011ú\u0097ú\\î\u009c¼\u0010ÞÃ\u0015Z:ÌMo\u007f´\u008eÊÙ\u001d½}".length();
                  var3 = 16;
                  var42 = -1;
            }

            var43 = var4.substring(++var42, var42 + var3);
            var10001 = 0;
         }
      }
   }

   public static class_2248[] getBlocks(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/registry/BlockRegistry.a J
      // 003: ldc2_w 52824133871404
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 2778782135695186890
      // 00b: lload 1
      // 00c: invokedynamic Ø (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 2780340594346189476
      // 01a: lload 1
      // 01b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 5
      // 023: sipush 23692
      // 026: ldc2_w 2462011307143759848
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic l (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 2780670011043520722
      // 033: lload 1
      // 034: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 2777361708510444472
      // 03c: lload 1
      // 03d: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 3
      // 043: ifnull 096
      // 046: ifeq 082
      // 049: goto 056
      // 04c: ldc2_w 2780098222324012392
      // 04f: lload 1
      // 050: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: sipush 13031
      // 05b: ldc2_w 4403474296749156753
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic l (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 2779765994561314542
      // 068: lload 1
      // 069: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 2779958893483645338
      // 071: lload 1
      // 072: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 2778915611240799718
      // 07a: lload 1
      // 07b: invokedynamic í (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 5
      // 082: ldc2_w 2780136192259055025
      // 085: lload 1
      // 086: invokedynamic ÿ (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 5
      // 08d: ldc2_w 2779608790303318702
      // 090: lload 1
      // 091: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: aload 3
      // 097: ifnull 0bd
      // 09a: ifeq 0e3
      // 09d: goto 0aa
      // 0a0: ldc2_w 2780098222324012392
      // 0a3: lload 1
      // 0a4: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: bipush 5
      // 0ab: bipush 2
      // 0ac: ishr
      // 0ad: dup
      // 0ae: dup
      // 0af: pop2
      // 0b0: goto 0bd
      // 0b3: ldc2_w 2780098222324012392
      // 0b6: lload 1
      // 0b7: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: anewarray 129
      // 0c0: bipush 1
      // 0c1: dup
      // 0c2: pop2
      // 0c3: dup
      // 0c4: bipush 2
      // 0c5: bipush 5
      // 0c6: iand
      // 0c7: bipush 1
      // 0c8: dup
      // 0c9: pop2
      // 0ca: ldc2_w 2780136192259055025
      // 0cd: lload 1
      // 0ce: invokedynamic ÿ (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 5
      // 0d5: ldc2_w 2779701891983925504
      // 0d8: lload 1
      // 0d9: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast net/minecraft/class_2248
      // 0e1: aastore
      // 0e2: areturn
      // 0e3: ldc2_w 2779109639814862132
      // 0e6: lload 1
      // 0e7: invokedynamic ÿ (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 2780720676855934148
      // 0ef: lload 1
      // 0f0: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w 2779271636026871712
      // 0f8: lload 1
      // 0f9: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 4
      // 100: aload 4
      // 102: ldc2_w 2779154275407270479
      // 105: lload 1
      // 106: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifeq 18d
      // 10e: aload 4
      // 110: ldc2_w 2779373917355415278
      // 113: lload 1
      // 114: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: checkcast java/util/Map$Entry
      // 11c: dup
      // 11d: astore 8
      // 11f: ldc2_w 2779534075468790910
      // 122: lload 1
      // 123: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: checkcast [Ljava/lang/String;
      // 12b: dup
      // 12c: astore 6
      // 12e: arraylength
      // 12f: istore 7
      // 131: bipush 3
      // 132: bipush 3
      // 133: ixor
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
      // 148: ldc2_w 2779332788151776702
      // 14b: lload 1
      // 14c: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 3
      // 152: ifnull 137
      // 155: aload 3
      // 156: ifnull 10b
      // 159: aload 3
      // 15a: ifnull 18a
      // 15d: ifeq 186
      // 160: goto 16d
      // 163: ldc2_w 2780098222324012392
      // 166: lload 1
      // 167: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 8
      // 16f: ldc2_w 2782350522479776134
      // 172: lload 1
      // 173: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: checkcast [Lnet/minecraft/class_2248;
      // 17b: areturn
      // 17c: ldc2_w 2780098222324012392
      // 17f: lload 1
      // 180: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/BlockRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: iinc 0 1
      // 189: iload 0
      // 18a: goto 139
      // 18d: bipush 0
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: anewarray 129
      // 194: bipush 1
      // 195: dup
      // 196: pop2
      // 197: areturn
   }

   public static void έ(String var0) {
      ţ = var0;
   }

   public static String V() {
      return ţ;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32236;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/BlockRegistry", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/utils/registry/BlockRegistry" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 54;
               case 2 -> 2;
               case 3 -> 14;
               case 4 -> 56;
               case 5 -> 44;
               case 6 -> 61;
               case 7 -> 26;
               case 8 -> 35;
               case 9 -> 55;
               case 10 -> 33;
               case 11 -> 36;
               case 12 -> 58;
               case 13 -> 59;
               case 14 -> 25;
               case 15 -> 32;
               case 16 -> 63;
               case 17 -> 13;
               case 18 -> 1;
               case 19 -> 29;
               case 20 -> 40;
               case 21 -> 3;
               case 22 -> 4;
               case 23 -> 51;
               case 24 -> 60;
               case 25 -> 20;
               case 26 -> 42;
               case 27 -> 38;
               case 28 -> 21;
               case 29 -> 47;
               case 30 -> 5;
               case 31 -> 37;
               case 32 -> 30;
               case 33 -> 62;
               case 34 -> 16;
               case 35 -> 41;
               case 36 -> 49;
               case 37 -> 31;
               case 38 -> 34;
               case 39 -> 46;
               case 40 -> 6;
               case 41 -> 12;
               case 42 -> 53;
               case 43 -> 50;
               case 44 -> 43;
               case 45 -> 10;
               case 46 -> 57;
               case 47 -> 0;
               case 48 -> 8;
               case 49 -> 39;
               case 50 -> 11;
               case 51 -> 23;
               case 52 -> 15;
               case 53 -> 7;
               case 54 -> 19;
               case 55 -> 27;
               case 56 -> 48;
               case 57 -> 17;
               case 58 -> 18;
               case 59 -> 22;
               case 60 -> 45;
               case 61 -> 52;
               case 62 -> 28;
               default -> 9;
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
      e[0] = "\u0006\b\u001fQ^b\u0006\b\b\rRm\u001cC\b\u0013Rx\u001b2\\F\u00019";
      e[1] = "M\u0002r\u0018\fSF\rcWm]M\u0006g\r";
      e[2] = "\u0010YJh\u001dV\u0010Y]4\u0011Y\n\u0012]*\u0011L\rc\f\u007fF\u000f";
      e[3] = "@[;\u001a</@[,F0 Z\u0010,X05]ax\rcu";
      e[4] = "d_U~|_oPD1\u0001G|WMx";
      e[5] = "\u0012 !_C\u001a\f(;\u0010%\u000e\u000b)\u0004[\u0019";
      e[6] = "W )\u0014 q\"\u0000\"\u001b1>C\u000e)\u00105d7";
      e[7] = "_[\u001a5pz*{\u0011:a5Ku\u001a1eo?";
      e[8] = ")9\u000e\b\u007f?71\u0014G\u0019+005\b!";
      e[9] = "p>$F(\u0005n6>\tU\u0015n";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "f4}\u001en\u000bx<gQ\r\u001f|qN\u00114\fu";
      e[12] = "b\u0005l-f<~\u001fnq|(n\u001c%`x h\u0019\u007f-u9dY~w}%~YBwq$X\u0003bog";
      e[13] = "pDs\u0005wTl^qYm@|]:HjSz\u0018gNqUvXs\u0005VDkB}Eb";
      e[14] = "%ajma~9{h1{j)x# \u007fb/}ymr{#=x*=|#}i,d%)|c7vs>=N,}\u007f/ky\u0002p\u007f#|c";
      e[15] = "\u0016\u0007oC\u001av\b\u000fu\fyb\f";
      e[16] = "\rj\b1\u0015M\u0011p\nm\u000fY\u0001sA|\u000bQ\u0007v\u001b1\u0006H\u000b6\u001ak\u000eT\u00116\u001dz\u0000Q\u0011l\u001dfIz\u000ew\ft5]\u0005q\u001ck\u0015A";
      e[17] = "tLd\u0012vzjD~]\u001b`rAw\u0010,fqC";
      e[18] = "D+OfS'Z#U)4&K8Xs\u0012 ";
      e[19] = "\u0012~N\u0015\rg\fvTZb`\n~A\u0007";
      e[20] = "8W0\u001b\u0000HMw;\u0014\u0011\u0007,y0\u001f\u0015]X";
      e[21] = "\fuWe_B\u0012}M*=^\u0015`";
      e[22] = int.class;
      f[22] = "java/lang/Integer";
      e[23] = "\u000f~\u0000\u00049|\u0004q\u0011KTx\u0004m%\u0000fe\u0000q\u0015\u0000";
      e[24] = "\u001d2C\u0018-\\\u001d2TD!S\u0007yTZ!F\u0000\b\u0006\u0003q";
      e[25] = void.class;
      f[25] = "java/lang/Void";
      e[26] = "\u0017BWk\u0000\u0003bb\\d\u0011L\u0003lWo\u0015\u0016w";
      e[27] = "(Po_*s]pdP;<<~o[?fH";
      e[28] = "\u0002^c<\tk\u0002^t`\u0005d\u0018\u0015t~\u0005q\u001fd% P:";
      e[29] = "t5UNTBcwYsX\u001ef-\u0002\u001fjJ\"w_J=\u0003+&\u0002H]\u0001g4eJ[\u0015#'Z\u0016\u0000\u000bvM";
      e[30] = "a\u0013x\u000f\u0019\u0014,Uv\u001ad\u0004:cm\u0005\r\t]Kj\u0016YH#Wf\u001b\u0000x<W~BT\u0006 [s\u001bd";
      e[31] = "S\"-\u0011\u001e$\u0013t<Aoq\u000en\u000b\u0012\u000bc\u000e\u0012%J\u0004yXr'\u0006\u0016\u001e";
      e[32] = "pf)6*|th+aTj~ohe5gbJy}Tq(bs74sdp\u00143jyew\u007ft;`x\t";
      e[33] = "[\u0019=p\u0004\u000b_\u0017?'z\u0019_\n\u0000:K\u001dUM`8\u0007\u000f2\u00061!\u001dMR\u0004}3z";
      e[34] = "g~\"0ER,e q:\u0013W?y2^\u0002/t(jJ?l?|h\u0007G'n$|:";
      e[35] = "`%k\u001cV@d+iK(Po6,WsPuJh_F\u0003c-*BHL\t";
      e[36] = "p\u0007\u0013%9{;VK1\u0004n2AD%\u007fB$ZJ;iH\"G@A?8uX\u00109ti-L-~:{7BF9kb*<";
      e[37] = "OGvMP\u000fZV7\u0012,WIOsr\\\u0000OX4\u0012^L]?";
      e[38] = "/;n5-zdj6!\u0010orl+\u000eq~t\u0000kj.f)x ;vr\u0014?n)l|\u007fx?0q\u0002";
      e[39] = ",e\bS_dl3\u0019\u0003.1q)3T_^ld\u001b^\u0015>n(\t9";
      e[40] = "`X5k?|4_>m\u0006ǽQ\u0002ixzg:E8ag\u00191^hq~piFo9\u0006";
      e[41] = "6>0gGocye27P\u001dF\u0018\u000e|F\u0006N\u000fY\nj?p/0Ht%e";
      e[42] = ";ty:D-.e8e8s9wFhHoP3>}Dm;todY\u0013";
      e[43] = "\u00149,4I{V$\"{#}V-8c_{P@)rZ#V~<c\u001b|*";
      e[44] = "\u00138\u0004X<sF\u007fQ\rLMy?[X(.\u0001t\n\u0000<\u0013";
      e[45] = "\u0005\u0006\u0005;IMY]\u001bn#\u0017Q\u001c\u0003eO%\u0005ZS9\u0019r\u0007[]f\u001e\nL\n\u0005r#";
      e[46] = "f*:@m/-{bTP, {\u007fX*6;~\u0004J7)a*5_\"%%\u0011?\u001fn3`itN6']";
      e[47] = "6T#Yo;mFz\\\nn9Z}Wf\\j\u001d!\u0001;\u000bo\u001d#T7s$L{@\n";
      e[48] = "VMDl\u0000_\u0014S^y{[\rT]o [\u0017(\u0019g\u0015\b\u0001O[z\u001bGk";
      e[49] = "X#\u001e]`\u0018Oa\u0012`hU[!G\u001cnS60V\u00196U\b%GXi)";
      e[50] = "zO-( @7\t#=]E*\u001aB(lG!M\"* UFI| !R-\u000e-9<,";
      e[51] = "N\u0007V%HAJ\tTr6DZ\u0014ko\u0007W@S\u000bmKE'\u0018ZtQ\u0007G\u001a\u0016f6L\u0016\u0003\f$VNZ\u0011k";
      e[52] = "\u001fnpJ6LJ)%\u001fFΉui/J\"\u0011\r\"~\u00126,\u00151+\u0005>EM),MF";
      e[53] = "\u00112i\u001b8y\rk1\u001eSb\u00109W\u0015b`\u001bn7\u0017.r|ji\u001d/u\u0017-8\u00042\u000b";
      e[54] = "\u000eu1=\u0006=Zr:;?\u0383?/m.C&Th<7^X";
      e[55] = "\u0015\u000f!}F\u0018NIr,y\n$Ht-\u001d\u001b\\\u0003%u\t&\u001fHqwD^T\u0019)cy";
      e[56] = "\u001e\u0011S\u0012C\u0007KV\u0006G3-0j|ohg\u001dB\n\u0016M\u001a\u0019L\bA";
      e[57] = ";+\u0001\u0016T vm\u000f\u0003)%k~'\u0002MLml\f\u0007\u0015s7m\u0004Z)s9j\u0012\u0018B4hs\u000ff";
      e[58] = "1Z{2yp4PrrFej]vf\u001172\t-7Fes\u0000/cwr1\f";
      e[59] = "vum\fnb=$5\u0018Sf*\n4\u0017>`\u0006'(\u0005S!vp7U+j'(#h";
      e[60] = "\u0019Q\u000f|b\u001a\u0011J\u0004uY\t\u000evT`%`\u0014O\\&i\u001e\bCQ\u007fY\r\u0012\fKp+\u0011KTN\u001b";
      e[61] = "_E}\u0014N\u000e\u0014\u0014%\u0000s\u0012\t\u0018,\f\u0013v\n\u0019=LHG\u001f\f1\bs";
      e[62] = "\u0003!PP7\u0015Hp\bD\n\u0006_|\u0012]k\u000bC\u001a\u0001\u0004k\u0010GuRZ3\u00038%PLv\u0013Sb\u0001Ukm";
      e[63] = "[F\u001b,\u0018\u0004\u000e\u0001Nyh\r1\u0015\r\u007f\u0003\u001f[\u0000BcPd^\b\u0012y\u0013\u000eKG\u000e*h";
      e[64] = "]\u000b=hH\u0016\u0016Ze|u\u0015\u001aYyp\u000e1\u0007Lc\fNUXT>t\u0005\u0004\u0000@\u00033K\u0016\u001aNht\u001a\u000f\u00070";
      e[65] = "P(t \u001eYLq,%uWZ\u00060$\u001cZ=.77H\u001bC2;:\u0011+\\2#cEU@>.:u";
      e[66] = "\u001d\tD?\u0007E_\u0017^*|T]\u0010'=MGGWG?\u0001U \u001c\u0016&\u001b\u0017@\u001eZ4|\\\u0011\u0007@v\u001c^]\u0015'";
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
               var12 = b(93829482877634L, 0L);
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
               var23 = b(93829482877634L, 0L);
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
               var23 = b(93829482877634L, 0L);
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
         if (var8 != 'j' && var8 != 'i' && var8 != 255 && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 216) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/registry/BlockRegistry" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
