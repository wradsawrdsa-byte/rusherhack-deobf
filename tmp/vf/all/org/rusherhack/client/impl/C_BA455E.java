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
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.C_39B1C0;
import org.rusherhack.local.LocalAccess;

public final class C_BA455E extends C_39B1C0 {
   private int Ǆ;
   private class_243 S;
   private static String s;
   private static final long a = C_D10D50.a(-4023105994320289468L, -3142802836533162978L, MethodHandles.lookup().lookupClass()).a(150534029326637L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[54];
   private static final String[] i = new String[54];

   public void method_6033(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_BA455E.a J
      // 003: ldc2_w 65356802504802
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5439916154718313784
      // 00b: lload 2
      // 00c: invokedynamic ¥ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: fload 1
      // 015: fstore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -5436208474875642806
      // 01b: lload 2
      // 01c: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 4
      // 023: ifnull 071
      // 026: ifle 065
      // 029: goto 036
      // 02c: ldc2_w -5440019275882353527
      // 02f: lload 2
      // 030: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: fload 0
      // 037: aload 1
      // 038: ldc2_w -5436922771177840297
      // 03b: lload 2
      // 03c: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: fcmpg
      // 042: aload 4
      // 044: ifnull 071
      // 047: goto 054
      // 04a: ldc2_w -5440019275882353527
      // 04d: lload 2
      // 04e: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: ifge 065
      // 057: goto 064
      // 05a: ldc2_w -5440019275882353527
      // 05d: lload 2
      // 05e: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: return
      // 065: fload 0
      // 066: aload 1
      // 067: ldc2_w -5436922771177840297
      // 06a: lload 2
      // 06b: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: fcmpg
      // 071: aload 4
      // 073: ifnull 0b0
      // 076: ifge 0ad
      // 079: goto 086
      // 07c: ldc2_w -5440019275882353527
      // 07f: lload 2
      // 080: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 1
      // 087: sipush 11737
      // 08a: ldc2_w 635835964636741199
      // 08d: lload 2
      // 08e: lxor
      // 08f: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_BA455E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: bipush 1
      // 095: dup
      // 096: pop2
      // 097: ldc2_w -5436208474875642806
      // 09a: lload 2
      // 09b: invokedynamic ù (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: goto 0ad
      // 0a3: ldc2_w -5440019275882353527
      // 0a6: lload 2
      // 0a7: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: fload 0
      // 0ae: fconst_0
      // 0af: fcmpg
      // 0b0: aload 4
      // 0b2: ifnull 190
      // 0b5: ifgt 1f9
      // 0b8: goto 0c5
      // 0bb: ldc2_w -5440019275882353527
      // 0be: lload 2
      // 0bf: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: ldc2_w -5435851214747836844
      // 0c8: lload 2
      // 0c9: invokedynamic u (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: new org/rusherhack/client/impl/events/game/C_C02A9B
      // 0d1: dup
      // 0d2: aload 1
      // 0d3: invokespecial org/rusherhack/client/impl/events/game/C_C02A9B.<init> (Lnet/minecraft/class_1657;)V
      // 0d6: ldc2_w -5439995212462767670
      // 0d9: lload 2
      // 0da: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w -5437328631546104799
      // 0e2: lload 2
      // 0e3: invokedynamic u (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -5437128112964180781
      // 0eb: lload 2
      // 0ec: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_702; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 1
      // 0f2: ldc2_w -5436619815565234955
      // 0f5: lload 2
      // 0f6: invokedynamic u (JJ)Lnet/minecraft/class_2400; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: sipush 32167
      // 0fe: ldc2_w 6172289302782078512
      // 101: lload 2
      // 102: lxor
      // 103: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_BA455E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: ldc2_w -5436366072337004124
      // 10e: lload 2
      // 10f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -5437328631546104799
      // 117: lload 2
      // 118: invokedynamic u (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -5436168893829098205
      // 120: lload 2
      // 121: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 1
      // 127: ldc2_w -5439798925542486429
      // 12a: lload 2
      // 12b: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 1
      // 131: ldc2_w -5436005619962576091
      // 134: lload 2
      // 135: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 1
      // 13b: ldc2_w -5435957134396993736
      // 13e: lload 2
      // 13f: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w -5437466558636979267
      // 147: lload 2
      // 148: invokedynamic u (JJ)Lnet/minecraft/class_3414; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 1
      // 14e: ldc2_w -5437322149022035172
      // 151: lload 2
      // 152: invokedynamic K (Ljava/lang/Object;JJ)Lnet/minecraft/class_3419; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: fconst_1
      // 158: dup
      // 159: bipush 3
      // 15a: bipush 2
      // 15b: ishr
      // 15c: bipush 1
      // 15d: dup
      // 15e: pop2
      // 15f: ldc2_w -5436889949136550313
      // 162: lload 2
      // 163: invokedynamic K (Ljava/lang/Object;DDDLjava/lang/Object;Ljava/lang/Object;FFZJJ)V bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc 8.0
      // 16a: aload 1
      // 16b: dup_x1
      // 16c: dup_x2
      // 16d: fconst_1
      // 16e: invokespecial org/rusherhack/client/C_39B1C0.method_6033 (F)V
      // 171: ldc2_w -5436787811654654185
      // 174: lload 2
      // 175: invokedynamic K (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w -5436558110657538599
      // 17d: lload 2
      // 17e: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: goto 190
      // 186: ldc2_w -5440019275882353527
      // 189: lload 2
      // 18a: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: new net/minecraft/class_1293
      // 193: aload 1
      // 194: dup_x1
      // 195: dup
      // 196: pop2
      // 197: dup
      // 198: ldc2_w -5436425715705953894
      // 19b: lload 2
      // 19c: invokedynamic u (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: sipush 9286
      // 1a4: ldc2_w 6371233307584804819
      // 1a7: lload 2
      // 1a8: lxor
      // 1a9: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_BA455E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: bipush 1
      // 1af: dup
      // 1b0: pop2
      // 1b1: bipush 4
      // 1b2: bipush 5
      // 1b3: ixor
      // 1b4: dup
      // 1b5: dup
      // 1b6: pop2
      // 1b7: invokespecial net/minecraft/class_1293.<init> (Lnet/minecraft/class_6880;II)V
      // 1ba: ldc2_w -5436529990109328538
      // 1bd: lload 2
      // 1be: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: new net/minecraft/class_1293
      // 1c6: aload 1
      // 1c7: dup_x1
      // 1c8: dup
      // 1c9: pop2
      // 1ca: dup
      // 1cb: ldc2_w -5437248237161952637
      // 1ce: lload 2
      // 1cf: invokedynamic u (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: sipush 7136
      // 1d7: ldc2_w 4617605736250804340
      // 1da: lload 2
      // 1db: lxor
      // 1dc: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_BA455E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: bipush 1
      // 1e2: dup
      // 1e3: pop2
      // 1e4: bipush 3
      // 1e5: bipush 1
      // 1e6: ishr
      // 1e7: dup
      // 1e8: dup
      // 1e9: pop2
      // 1ea: invokespecial net/minecraft/class_1293.<init> (Lnet/minecraft/class_6880;II)V
      // 1ed: ldc2_w -5436529990109328538
      // 1f0: lload 2
      // 1f1: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_BA455E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: pop
      // 1f7: pop2
      // 1f8: return
      // 1f9: aload 1
      // 1fa: fload 0
      // 1fb: invokespecial org/rusherhack/client/C_39B1C0.method_6033 (F)V
      // 1fe: return
   }

   public C_BA455E(@Nullable class_1657 var1, String var2) {
      long var3 = a ^ 95422651636360L;
      int var10003 = 3 >> 1;
      super(var1, var2);
      boolean var10005 = true;
      c<"K">(this, (boolean)var10003, -7611065796318855396L, var3);
      c<"ù">(this, c<"K">(this, -7609186052955146837L, var3), -7609549303747299131L, var3);
   }

   public static void ӡ(String var0) {
      s = var0;
   }

   public static String ɖ() {
      return s;
   }

   static {
      long var11 = a ^ 136752396158359L;
      c();
      c<"¥">("ExeKq", 5294873773623572579L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "ý#*ºÑD\u000bC\u00ad8\u008b\u009f\u0092\u008aOÆ";
      int var5 = "ý#*ºÑD\u000bC\u00ad8\u008b\u009f\u0092\u008aOÆ".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = ((long)var10[0] & 255L) << 56
               | ((long)var10[1] & 255L) << 48
               | ((long)var10[2] & 255L) << 40
               | ((long)var10[3] & 255L) << 32
               | ((long)var10[4] & 255L) << 24
               | ((long)var10[5] & 255L) << 16
               | ((long)var10[6] & 255L) << 8
               | (long)var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "dñúÒð\rJ3ÛWÙØôÅ\u001a\u0095";
                  var5 = "dñúÒð\rJ3ÛWÙØôÅ\u001a\u0095".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10000;
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_BA455E", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_BA455E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 20;
               case 2 -> 5;
               case 3 -> 46;
               case 4 -> 59;
               case 5 -> 18;
               case 6 -> 10;
               case 7 -> 43;
               case 8 -> 60;
               case 9 -> 58;
               case 10 -> 52;
               case 11 -> 34;
               case 12 -> 32;
               case 13 -> 57;
               case 14 -> 16;
               case 15 -> 51;
               case 16 -> 41;
               case 17 -> 38;
               case 18 -> 49;
               case 19 -> 23;
               case 20 -> 9;
               case 21 -> 48;
               case 22 -> 36;
               case 23 -> 33;
               case 24 -> 3;
               case 25 -> 44;
               case 26 -> 42;
               case 27 -> 54;
               case 28 -> 14;
               case 29 -> 37;
               case 30 -> 61;
               case 31 -> 12;
               case 32 -> 22;
               case 33 -> 53;
               case 34 -> 4;
               case 35 -> 40;
               case 36 -> 13;
               case 37 -> 17;
               case 38 -> 62;
               case 39 -> 39;
               case 40 -> 7;
               case 41 -> 63;
               case 42 -> 26;
               case 43 -> 11;
               case 44 -> 1;
               case 45 -> 28;
               case 46 -> 0;
               case 47 -> 29;
               case 48 -> 8;
               case 49 -> 45;
               case 50 -> 56;
               case 51 -> 47;
               case 52 -> 30;
               case 53 -> 21;
               case 54 -> 35;
               case 55 -> 2;
               case 56 -> 31;
               case 57 -> 24;
               case 58 -> 19;
               case 59 -> 55;
               case 60 -> 27;
               case 61 -> 50;
               case 62 -> 15;
               default -> 6;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      h[0] = "x04Z2\\d*6\u0006(Ht)}\u0017,@r,'Z)Dg.}Î";
      h[1] = "uH\u0003?J\u0006uH\u0014cF\to\u0003\u0014}F\u001chrE%\u0014";
      h[2] = "Y*7y\r#E05%\u00177U3~4\u0013?S6$y˙";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "\big\u0007Yo\bip[U`\u0012\"pEUu\u0015S%\u001a\f";
      h[6] = double.class;
      i[6] = "java/lang/Double";
      h[7] = "\f0#p5\u0014\f04,9\u001b\u0016{429\u000e\u0011\ndjiI";
      h[8] = "Pc\u001e\u001b=\rPc\tG1\u0002J(\tY1\u0017MYY\u0001a]";
      h[9] = float.class;
      i[9] = "java/lang/Float";
      h[10] = "\na*v^\u0017\na=*R\u0018\u0010*=4R\r\u0017[om\u0002";
      h[11] = "~<{\u001eI2b&yBS&r%2ST5t`yF^)e`YF^)e\fiC";
      h[12] = ":1/)Pj&+-uJ~6(fdMm0m-qGq!m<~Rz{\u0006>bLk";
      h[13] = ":\u0015m/L\u00001\u001a|`1\u0018\"\u001du)";
      h[14] = "p_\u000bY\u001azp_\u001c\u0005\u0016uj\u0014\u001c\u001b\u0016`meHGE";
      h[15] = "1d\u0017\u0000441d\u0000\\8;+/\u0000B8.,^R\u001c`j";
      h[16] = "\truxd_\trb$hP\u00139b:hE\u0014H3e0\u0002";
      h[17] = int.class;
      i[17] = "java/lang/Integer";
      h[18] = "y`{\b-\u000ey`lT!\u0001c+lJ!\u0014dZ=\u0015y_";
      h[19] = "8\bgAVM8\bp\u001dZB\"Cp\u0003ZW%2![\u000b\u0014";
      h[20] = "\u0003|r\u0019%5\u0003|eE):\u00197e[)/\u001eF7\u0005qo";
      h[21] = "OiSm4\u0007OiD18\bU\"D/8\u001dRS\u0016q`Z";
      h[22] = "]fQ\r\u00120]fFQ\u001e?G-FO\u001e*@\\\u0013\u001bGi";
      h[23] = "|p\u007f{\u001ao|ph'\u0016`f;h9\u0016uaJ8dG";
      h[24] = "Q\u0016*{\u0002MQ\u0016='\u000eBK]=9\u000eWL,ma^\u0013";
      h[25] = "V\u007fa(*BJect0VZf(e4^\\cr(9GP#Aj7UXau";
      h[26] = "rdXjx-n~Z6b9~}\u0011'f1xxKjѕ";
      h[27] = "\u0000\u0005Ie\u001cz\u000b\nX*}t\u0000\u0001\\p";
      h[28] = "\bWqhK-\b\u0007*\u0017\u001fTR\u0003,oElQ\u0001;(ukS[2'MhQLu\u0017";
      h[29] = "\u0013\u0011T?SzEZIg2lK\u0010U]\u0002jC\u0011R4OiV\t)f\u0003v\\\u0016\u0010?Ky\u0012k";
      h[30] = "A?\u0017d3VAoL\u001bɓ/\u0015k\u0013%}RC9N$\r";
      h[31] = "\u00027k}k<\u0002g0\u00020(\u001b=7n\u0002\u007f\\fi=Uy\u0004:lbj#\u0001:n\u0002";
      h[32] = "\u0013\u001b\u001d<5nOW\u001e:RoO\u0017\u0019a>]\u0019SD?R`\u001b\u0001\u001a},7D\u0000\u0012\u00068lX\u0005\bfk2L\tymng\u001b\u0019Cco3\u001dkB70z_R\u001b\u007f?4\"";
      h[33] = "G\u0000\u001f\u0010\u0013\"GPDoӄ[\u0013T\u001bQ]&E\u0006FP-`\u0013\bT\u0012\u00149[\u0007\u001ao";
      h[34] = "=7W~<4=g\f\u0001ǎM3a\u00018pw=`U>";
      h[35] = "OA98gBG\u001d+r\u001c\u0010AM&&KG\u001e\u0010}J F]Ir5d\fX_";
      h[36] = "q8D\u0016nUqh\u001fi\u000b,ib\u001f\u0016j\u0017$9\u001a";
      h[37] = "gnE\b\u0004\u0017g>\u001ew_\u0003~d\u0019\u001bmT9?GG:RacB\u0017\u0005\bdc@w";
      h[38] = "MR\u0010hygM\u0002K\u0017\"sTXL{\u0010$\u0013\u0003\u0011.G\"K_\u0017wxxN_\u0015\u0017";
      h[39] = "\u0012\u001b,\"xoJ\u00074;\u0016ՕsA.%tr\u001d\u0017e8,";
      h[40] = " *x+No z#T\u0015{9 $8'(}{yTN|\u007f!\u007f+\u0013+#/C";
      h[41] = "\bIy\u0018|GL\u0003|\u000eL]Y\rd\u0016 o\u0004M4OL\u0004W\u00168\u0011s^R\u0016:qp[SMdN*^SO\u0004M/_\b\u0011;\u0017*_\nq9O5D\fN~\u001as\u00034L\u007f\u001b.^J\u0018tO!8\n\u001b>\u0010pGWLb\u001eL\u0006^KeM3[\t\u0017kqv^\r\u0012|IsATK\u0004J}ZD\f=\u00135U\nq";
      h[42] = "Z\u0007r<\u0010aZW)CKuC\r./y&\u0007RrC\u0010r\u0005\fu<M%Y\u0002Ix\u001fzO\u0010p!Wu\u0001m";
      h[43] = "%RHu,k%\u0002\u0013\nw\u007f<X\u0014fE-{\u0001C;\u0012opX\f0)\"+]s";
      h[44] = "<6\u001c\u001f\u0014\u000f1=\u0001\u001ftY69\u0018O#\u000ennF\u001bt[7$MS\u000bI=d\u0019";
      h[45] = "y\u0018~h\t-yH%\u0017R9`\u0012\"{`j$K\u007f\u0017\r2%\u0011=/\b-|HE";
      h[46] = "Y\u001f;`|ZYO`\u001f'N@\u0015gs\u0015\u001d\u0004D:\u001f/H\u0003\u0017qz;AMK\u0000%$\u001a_\r8 ;C\u0006u";
      h[47] = "\u00151\u000b3!b\u0005f\u0012.Sk\u001ab\u0014<\u00048J5LP=}\u0012`\u001d6\"5Eu";
      h[48] = "]W#H(`\u000b\u0015cYBaSE8D\u00156\u000e\u0019g\u0011B2\fQ \u0010}uY\u0017g";
      h[49] = "%!{T\u001c8c<+]%\u008a\u001ca!UF;$d>\f\u001fC'j%\u001cXz~\"*R%";
      h[50] = "Y\u0001)k@yX\u0016zj~qRl,:\u0005fBP$f\u0017,";
      h[51] = "\u000bM&<\ft\u000b\u001d}CW`\u0012Gz/e0P\u001c!C\u000fv\u0004E{=[}PJ\u001d";
      h[52] = "\bwt\u001c\u0010\u001c\u0018 m\u0001b\u0015\u0007$k\u00135FVx?\u007f\f\u0003\u000f&b\u0019\u0013KX3";
      h[53] = "[X_k\u0007\u001dS\u0004M!|OUT@u+\u0018\u000b\u0000\u001f\u0019MQP\u0003C}\u0011\u001dS\u0005";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = j(1903902243101982L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1903902243101982L, 0L);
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
                     h[var4] = var19;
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
               var23 = j(1903902243101982L, 0L);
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
         if (var8 != 'h' && var8 != 249 && var8 != 'u' && var8 != 202) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 165) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_BA455E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
