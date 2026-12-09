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
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Scroll;
import org.rusherhack.client.impl.events.game.render.C_F6DCC9;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_57D73D {
   private boolean ә;
   public static boolean ҧ;
   private static final long a = C_D10D50.a(-6713471282517350665L, 8105209453849927906L, MethodHandles.lookup().lookupClass()).a(221378922671511L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[52];
   private static final String[] f = new String[52];

   static {
      long var11 = a ^ 140595267281635L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "+ë¡U¯KÅÊ(ºB÷ò:'\u0015";
      int var5 = "+ë¡U¯KÅÊ(ºB÷ò:'\u0015".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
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
         byte var17 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new Integer[2];
      int var13 = 3 >> 2;
      boolean var16 = true;
      long var15 = -1872488356922786345L;
      ҧ = (boolean)var13;
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void Ħ(EventKeyboard param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_57D73D.a J
      // 003: ldc2_w 25041692675479
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 681608268050851563
      // 00f: lload 2
      // 010: invokedynamic ð (JJ)[I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: ldc2_w 680098376120813589
      // 018: lload 2
      // 019: invokedynamic U (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w 681191731354963586
      // 021: lload 2
      // 022: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: astore 5
      // 029: astore 4
      // 02b: aload 0
      // 02c: ldc2_w 681673813908553924
      // 02f: lload 2
      // 030: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 4
      // 037: ifnonnull 062
      // 03a: ifne 04b
      // 03d: goto 04a
      // 040: ldc2_w 682221140152497370
      // 043: lload 2
      // 044: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: return
      // 04b: aload 5
      // 04d: aload 4
      // 04f: ifnonnull 07d
      // 052: instanceof net/minecraft/class_408
      // 055: goto 062
      // 058: ldc2_w 682221140152497370
      // 05b: lload 2
      // 05c: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: ifeq 0d8
      // 065: aload 5
      // 067: ldc2_w 683270266256723503
      // 06a: lload 2
      // 06b: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_364; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: goto 07d
      // 073: ldc2_w 682221140152497370
      // 076: lload 2
      // 077: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: dup
      // 07e: astore 7
      // 080: aload 4
      // 082: ifnonnull 0a7
      // 085: instanceof net/minecraft/class_342
      // 088: ifeq 0d8
      // 08b: goto 098
      // 08e: ldc2_w 682221140152497370
      // 091: lload 2
      // 092: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 7
      // 09a: goto 0a7
      // 09d: ldc2_w 682221140152497370
      // 0a0: lload 2
      // 0a1: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: checkcast net/minecraft/class_342
      // 0aa: astore 6
      // 0ac: aload 5
      // 0ae: ldc2_w 683270266256723503
      // 0b1: lload 2
      // 0b2: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_364; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: checkcast net/minecraft/class_342
      // 0ba: ldc2_w 681487631613258336
      // 0bd: lload 2
      // 0be: invokedynamic j (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 4
      // 0c5: ifnonnull 10f
      // 0c8: ifne 0f3
      // 0cb: goto 0d8
      // 0ce: ldc2_w 682221140152497370
      // 0d1: lload 2
      // 0d2: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 1
      // 0d9: bipush 5
      // 0da: bipush 3
      // 0db: ishr
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: ldc2_w 682894595661949425
      // 0e2: lload 2
      // 0e3: invokedynamic m (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: return
      // 0e9: ldc2_w 682221140152497370
      // 0ec: lload 2
      // 0ed: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: ldc2_w 681441779169837973
      // 0f7: lload 2
      // 0f8: invokedynamic j (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w 682945340180244173
      // 100: lload 2
      // 101: invokedynamic U (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w 682034084163361776
      // 109: lload 2
      // 10a: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 4
      // 111: ifnonnull 234
      // 114: ifeq 218
      // 117: goto 124
      // 11a: ldc2_w 682221140152497370
      // 11d: lload 2
      // 11e: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 1
      // 125: ldc2_w 682894595661949425
      // 128: lload 2
      // 129: invokedynamic Ó (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 4
      // 130: ifnonnull 1fa
      // 133: goto 140
      // 136: ldc2_w 682221140152497370
      // 139: lload 2
      // 13a: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: ifne 1c7
      // 143: goto 150
      // 146: ldc2_w 682221140152497370
      // 149: lload 2
      // 14a: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 0
      // 151: ldc2_w 681322338477555201
      // 154: lload 2
      // 155: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: sipush 2421
      // 15d: ldc2_w 3167779381780204643
      // 160: lload 2
      // 161: lxor
      // 162: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_57D73D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: bipush 1
      // 168: dup
      // 169: pop2
      // 16a: aload 4
      // 16c: ifnonnull 1b3
      // 16f: goto 17c
      // 172: ldc2_w 682221140152497370
      // 175: lload 2
      // 176: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: if_icmpeq 1b6
      // 17f: goto 18c
      // 182: ldc2_w 682221140152497370
      // 185: lload 2
      // 186: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: aload 0
      // 18d: ldc2_w 681322338477555201
      // 190: lload 2
      // 191: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: sipush 31617
      // 199: ldc2_w 639103499104042646
      // 19c: lload 2
      // 19d: lxor
      // 19e: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_57D73D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: bipush 1
      // 1a4: dup
      // 1a5: pop2
      // 1a6: goto 1b3
      // 1a9: ldc2_w 682221140152497370
      // 1ac: lload 2
      // 1ad: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: if_icmpne 1b7
      // 1b6: return
      // 1b7: aload 1
      // 1b8: bipush 3
      // 1b9: bipush 1
      // 1ba: ishr
      // 1bb: dup
      // 1bc: dup
      // 1bd: pop2
      // 1be: ldc2_w 682894595661949425
      // 1c1: lload 2
      // 1c2: invokedynamic m (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: aload 1
      // 1c8: ldc2_w 680288537401223830
      // 1cb: lload 2
      // 1cc: invokedynamic Ó (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_DBFDE9; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 6
      // 1d3: aload 0
      // 1d4: ldc2_w 681322338477555201
      // 1d7: lload 2
      // 1d8: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 0
      // 1de: ldc2_w 680189430286876468
      // 1e1: lload 2
      // 1e2: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: aload 0
      // 1e8: ldc2_w 683042094596909889
      // 1eb: lload 2
      // 1ec: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w 681838724323611555
      // 1f4: lload 2
      // 1f5: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;IIIJJ)Z bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ifeq 265
      // 1fd: aload 0
      // 1fe: bipush 3
      // 1ff: bipush 5
      // 200: iand
      // 201: dup
      // 202: dup
      // 203: pop2
      // 204: ldc2_w 683385380576454484
      // 207: lload 2
      // 208: invokedynamic j (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: return
      // 20e: ldc2_w 682221140152497370
      // 211: lload 2
      // 212: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: athrow
      // 218: aload 0
      // 219: ldc2_w 681441779169837973
      // 21c: lload 2
      // 21d: invokedynamic j (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: ldc2_w 680149482551601272
      // 225: lload 2
      // 226: invokedynamic U (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w 682034084163361776
      // 22e: lload 2
      // 22f: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: aload 4
      // 236: ifnonnull 25c
      // 239: ifeq 265
      // 23c: goto 249
      // 23f: ldc2_w 682221140152497370
      // 242: lload 2
      // 243: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: bipush 3
      // 24a: bipush 3
      // 24b: ixor
      // 24c: bipush 1
      // 24d: dup
      // 24e: pop2
      // 24f: goto 25c
      // 252: ldc2_w 682221140152497370
      // 255: lload 2
      // 256: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: ldc2_w 682291881875018403
      // 25f: lload 2
      // 260: invokedynamic Ë (ZJJ)V bsm=org/rusherhack/client/impl/C_57D73D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: return
   }

   public C_57D73D(C_DBFDE9 var1) {
      long var2 = a ^ 90890709396746L;
      int var10001 = 2 & 5;
      this.Ϗ = var1;
      super();
      boolean var10003 = true;
      long var10002 = 3019493572999563628L;
      this.ә = (boolean)var10001;
   }

   @Subscribe
   private void Ƽ(C_F6DCC9 var1) {
      long var2 = a ^ 30420583231944L;
      b<"j">(
         b<"Ó">(this, -779171394667866423L, var2),
         b<"j">(var1, -781089987413437928L, var2),
         b<"j">(var1, -780827262908475521L, var2),
         -780412176456381594L,
         var2
      );
   }

   @Subscribe
   private void ѭ(EventMouse$Scroll param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_57D73D.a J
      // 03: ldc2_w 96496684291570
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7993662706604867954
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: ldc2_w -7992357874801782672
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w -7993514128746735897
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 28: dup
      // 29: astore 0
      // 2a: aload 4
      // 2c: ifnonnull 5f
      // 2f: instanceof net/minecraft/class_408
      // 32: ifeq c1
      // 35: goto 45
      // 38: ldc2_w -7993047635744674625
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w -7989887481422735798
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual net/minecraft/class_362.method_25399 ()Lnet/minecraft/class_364;
      // 4f: goto 5f
      // 52: ldc2_w -7993047635744674625
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: dup
      // 60: astore 6
      // 62: instanceof net/minecraft/class_342
      // 65: aload 4
      // 67: ifnonnull a9
      // 6a: ifeq c1
      // 6d: goto 7d
      // 70: ldc2_w -7993047635744674625
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: aload 6
      // 7f: checkcast net/minecraft/class_342
      // 82: pop
      // 83: aload 0
      // 84: ldc2_w -7989887481422735798
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: invokevirtual net/minecraft/class_362.method_25399 ()Lnet/minecraft/class_364;
      // 8d: checkcast net/minecraft/class_342
      // 90: ldc2_w -7993783343310835195
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual net/minecraft/class_342.method_20315 ()Z
      // 99: goto a9
      // 9c: ldc2_w -7993047635744674625
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: checkcast net/minecraft/class_151
      // a5: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a8: athrow
      // a9: aload 4
      // ab: ifnonnull f4
      // ae: ifne c2
      // b1: goto c1
      // b4: ldc2_w -7993047635744674625
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_151
      // bd: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c0: athrow
      // c1: return
      // c2: aload 5
      // c4: ldc2_w -7992306217610022157
      // c7: lload 2
      // c8: pop2
      // c9: pop2
      // ca: getfield org/rusherhack/client/impl/C_57D73D.Ϗ Lorg/rusherhack/client/impl/C_DBFDE9;
      // cd: aload 1
      // ce: ldc2_w -7989828915787987197
      // d1: lload 2
      // d2: pop2
      // d3: pop2
      // d4: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse.getMouseX ()D
      // d7: aload 1
      // d8: ldc2_w -7989667428353571407
      // db: lload 2
      // dc: pop2
      // dd: pop2
      // de: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse.getMouseY ()D
      // e1: aload 1
      // e2: ldc2_w -7993885289685966270
      // e5: lload 2
      // e6: pop2
      // e7: pop2
      // e8: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Scroll.getScrollDeltaY ()D
      // eb: ldc2_w -7992808622675674035
      // ee: lload 2
      // ef: pop2
      // f0: pop2
      // f1: invokevirtual org/rusherhack/client/impl/C_DBFDE9.mouseScrolled (DDD)Z
      // f4: pop
      // f5: return
   }

   @Subscribe
   private void S(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_57D73D.a J
      // 003: ldc2_w 28114762874313
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8731213367674771125
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 8731985486358657099
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 8730820594957745884
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 029: dup
      // 02a: astore 5
      // 02c: aload 4
      // 02e: ifnonnull 062
      // 031: instanceof net/minecraft/class_408
      // 034: ifeq 0c5
      // 037: goto 047
      // 03a: ldc2_w 8730707078673024132
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: aload 5
      // 049: ldc2_w 8729517560440553073
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual net/minecraft/class_362.method_25399 ()Lnet/minecraft/class_364;
      // 052: goto 062
      // 055: ldc2_w 8730707078673024132
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: dup
      // 063: astore 6
      // 065: instanceof net/minecraft/class_342
      // 068: aload 4
      // 06a: ifnonnull 0ad
      // 06d: ifeq 0c5
      // 070: goto 080
      // 073: ldc2_w 8730707078673024132
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: aload 6
      // 082: checkcast net/minecraft/class_342
      // 085: pop
      // 086: aload 5
      // 088: ldc2_w 8729517560440553073
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual net/minecraft/class_362.method_25399 ()Lnet/minecraft/class_364;
      // 091: checkcast net/minecraft/class_342
      // 094: ldc2_w 8731123105246157374
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual net/minecraft/class_342.method_20315 ()Z
      // 09d: goto 0ad
      // 0a0: ldc2_w 8730707078673024132
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: aload 4
      // 0af: ifnonnull 0d0
      // 0b2: ifne 0c6
      // 0b5: goto 0c5
      // 0b8: ldc2_w 8730707078673024132
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: return
      // 0c6: aload 0
      // 0c7: ldc2_w 8730224695173176060
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 0d0: aload 4
      // 0d2: ifnonnull 12f
      // 0d5: bipush 5
      // 0d6: bipush 2
      // 0d7: ishr
      // 0d8: dup
      // 0d9: dup
      // 0da: pop2
      // 0db: if_icmpne 130
      // 0de: goto 0ee
      // 0e1: ldc2_w 8730707078673024132
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: aload 1
      // 0ef: ldc2_w 8732147099024988872
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield org/rusherhack/client/impl/C_57D73D.Ϗ Lorg/rusherhack/client/impl/C_DBFDE9;
      // 0f8: aload 0
      // 0f9: ldc2_w 8729421644695793464
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse.getMouseX ()D
      // 102: aload 0
      // 103: ldc2_w 8729578738642644362
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse.getMouseY ()D
      // 10c: aload 0
      // 10d: ldc2_w 8729367538871480448
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // 116: ldc2_w 8730621060018039971
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual org/rusherhack/client/impl/C_DBFDE9.mouseClicked (DDI)Z
      // 11f: goto 12f
      // 122: ldc2_w 8730707078673024132
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/C_57D73D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: pop
      // 130: return
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19563;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_57D73D", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_57D73D" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 27;
               case 1 -> 21;
               case 2 -> 48;
               case 3 -> 49;
               case 4 -> 15;
               case 5 -> 61;
               case 6 -> 62;
               case 7 -> 31;
               case 8 -> 19;
               case 9 -> 2;
               case 10 -> 23;
               case 11 -> 39;
               case 12 -> 4;
               case 13 -> 36;
               case 14 -> 8;
               case 15 -> 55;
               case 16 -> 10;
               case 17 -> 17;
               case 18 -> 40;
               case 19 -> 32;
               case 20 -> 57;
               case 21 -> 44;
               case 22 -> 7;
               case 23 -> 12;
               case 24 -> 59;
               case 25 -> 37;
               case 26 -> 29;
               case 27 -> 47;
               case 28 -> 45;
               case 29 -> 43;
               case 30 -> 5;
               case 31 -> 52;
               case 32 -> 24;
               case 33 -> 35;
               case 34 -> 3;
               case 35 -> 6;
               case 36 -> 60;
               case 37 -> 34;
               case 38 -> 33;
               case 39 -> 50;
               case 40 -> 56;
               case 41 -> 42;
               case 42 -> 30;
               case 43 -> 20;
               case 44 -> 0;
               case 45 -> 9;
               case 46 -> 13;
               case 47 -> 54;
               case 48 -> 28;
               case 49 -> 46;
               case 50 -> 18;
               case 51 -> 51;
               case 52 -> 58;
               case 53 -> 26;
               case 54 -> 41;
               case 55 -> 11;
               case 56 -> 25;
               case 57 -> 1;
               case 58 -> 38;
               case 59 -> 16;
               case 60 -> 53;
               case 61 -> 22;
               case 62 -> 14;
               default -> 63;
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
      e[0] = "\f\u0019\t#nP\f\u0019\u001e\u007fb_\u0016R\u001eabJ\u0011#N91";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "k\rl;O\rw\u0017ngU\u0019g\u0014%vQ\u0011a\u0011\u007f;\\\bmQncX\u0016p\f%vQ\u0011a\u0011\u007f;T\u0016t\n\u007f;x\u000ea\u0011\u007fXR\rw\u001a/F^\nk\u0013g";
      e[3] = double.class;
      f[3] = "java/lang/Double";
      e[4] = "s\u007f/\u0006p4oe-Zj \u007fffKn(yc<\u0006k,lafӐ";
      e[5] = "\u000e=";
      e[6] = "r:`\u0019GFn bE]R~#)TYZx&s\u0019\\^m$)Ъ";
      e[7] = "s<\u0007\u00065\u001do&\u0005Z/\t\u007f%NK+\u0001y \u0014\u0006&\u0018u`\u0005^\"\u0006h=NK+\u0001y \u0014\u0006.\u0006l;\u0014\u0006\u0002\u001ey \u0014e(\u001do+";
      e[8] = ",9*q\u0002X,9=-\u000eW6r=3\u000eB1\u0003jlX";
      e[9] = "Zy\u001aF\u00002Zy\r\u001a\f=@2\r\u0004\f(GC]^Y";
      e[10] = "/1\u0006v\u001323+\u0004*\t&#(O;\r.%-\u0015v\b*0/O՜";
      e[11] = "\u001fOKc{\u0000\u001fO\\?w\u000f\u0005\u0004\\!w\u001a\u0002u\u000ex'";
      e[12] = ".,91sR.,.m\u007f]4g.s\u007fH3\u0016~..";
      e[13] = ";N\u001dXE~'T\u001f\u0004_j7WT\u0015[b1R\u000eXV{=\u0012=\u001aXi5P\t";
      e[14] = "`\u0014\u0015\u0014u=|\u000e\u0017Ho)l\r\\Yk!j\b\u0006\u0014f8fH\u0017Lb&{\u0015\\Yk!j\b\u0006\u0014n&\u007f\u0013\u0006\u0014B>j\b\u0006qb1m\t\u0013Hc";
      e[15] = "=u(\u001fFy!o*C\\m1laR[~7)*GQb&)<EUk7)\u001cEUk7";
      e[16] = int.class;
      f[16] = "java/lang/Integer";
      e[17] = "X 4Q\u0016\rS/%\u001ew\u0003X$!D";
      e[18] = "/hh\t !3rjU:5#q!D=&%4jQ7:44{^\"1n_yB< \u0003{aD78,{mK7";
      e[19] = void.class;
      f[19] = "java/lang/Void";
      e[20] = "\u0014i+\t\u0000@\bs)U\u001aT\u0018pbD\u001e\\\u001eu8\t\u001bX\u000bwbB\u0004P\u0015o?\t\u0015T\u0016~bU\u0017[\u001f~>\tβ";
      e[21] = "\u0000\u0002\u000beT\u0015\u0000\u0002\u001c9X\u001a\u001aI\u001c'X\u000f\u001d8Lx\u000b";
      e[22] = "j\u0018?-\\\u0019v\u0002=qF\rf\u0001v`B\u0005`\u0004,-O\u001clD=uK\u0002q\u0019v`B\u0005`\u0004,-G\u0002u\u001f,-k\u001a`\u0004,NA\u0019v\u000f|HK\u0015";
      e[23] = "cWo\u0017B%sO5]=+`JE\u0007A%jP\f\u0006D\"d\\=]S$26";
      e[24] = "w,\nMu!,g\u0011H\u000bҖHm\u0007\u001cd7uuH\u001e";
      e[25] = "q\u000e<:Z0$\u0011:0<VB:\u0003bE1)\u0011=7Z7#";
      e[26] = "0\u000b^myqx\u001d\u001cb\u001all\n&hvbo\u0017\u000eua\u0003k\u000f\u0005fp20\u0018\u00030\u001a";
      e[27] = "07\u00046\u0012\u001d /^|m\u00133*-0\u0011\u000090g'\u0014\u001a7<V|\u0003\u001caV";
      e[28] = "\u0013Q]G\n0A\u0013\u001a\u000fg:C\u0013 \u001a\u001a.C?eG\u000b?O\u0005]\u001c\r2Po";
      e[29] = "^5|j\u0006\n\u001c<>df^\u000e2ci\nlYs8?W;](f5\nUX<nif";
      e[30] = "Q3pEch\u0003q7\r\u000eb\u0001q\r\u0018sv\u0001\\HEbg\rgp\u001edj\u0012\r";
      e[31] = "U\u0005<\u0007<BBGnTSTTCJQ5DT[eU?/B@hW#\u0012Z\u000fj8?HH\u0002<X#EV\u0001\u0001";
      e[32] = "\u0017Jl8\u0000.\u0017Sj2`1F@t?7f\u0018\u0010-S]$XIpb\u001f-\u001aG";
      e[33] = ";\u000f]z\u0005@;]\u0011.xž\u0007\n\u0010tHTb\u0005E*\u001b1n\u0014B/\u001dJh\u0002T\u0011\u0014VvY\u0012q\b[hZ/";
      e[34] = "\u0006\u0004Cr\u0005\u0007N\u0012\u0001}f\u001aZ\u0005=}\u0017u]\u0000\u0018y\fD\u0006\u0017\u001e/f";
      e[35] = "L\u0010+ \tL\u0004\u0006i/jQ\u0010\u0011M>\u0003Q\u0010m\u007f;U\u000f\u001bS*$S\u0005}";
      e[36] = "U\u0010K\u0011e-S\u0006]/e;@\u0000ACWl\u0004[\u001f\u0012\u0000-C\tI_=5\f\u000b&";
      e[37] = "7s;\r\u000b2q{-Yi1ci\u0018^\u00139jq\u000fX\r\"gDC\u000f\u00054o\u007f{T\u00039p\u0015";
      e[38] = "\u0006o{\n,hErn\u0013^ŕ<(t^<d_uzPa\u0006";
      e[39] = "m\u0015\u000e\u00175y%\u0003L\u0018Vd1\u0014z\u001e*j;\u000e3\u001f/m5\u0002\u0002D8kch";
      e[40] = "cqg:L&1)8 \"χ\u000e'c4\u0012zk(6jA\u001f";
      e[41] = "u\"=\"[!upqv&ĕI ?$\u001852&)2&:0/&#\u0017a')pIL)/ %x\u0017>)vO#_6 #~xH0vI46O?9t,yMP";
      e[42] = ":BK\u000f39:\u0010\u0007[N-aTB\t\u0015#|N]\u0000#$\u0006\u0013U\u000e/\">HS\u00030H<ES\u0005$pgC^\u001aNrjCX\u000ev)lNGd57oFIY-xm)";
      e[43] = "sPz?p\u001f!\b%%\u001eϛ\u001e\u000119 Ce\u0007'/\u001e";
      e[44] = "\u001al\u007f``COsyj\u0006\u0010\nh)5}}\u0018/{1g\u001cNj0m\u0006\u0006\f|/!;\u001eC~@";
      e[45] = "zV5x\u00071z\u0004y,z%!@<~1$'V$~\u0016@|Q-r\u0010x'W mzz*W&yB!,Z9\u0013\u00109 T-\"K.&\u0002Gh\u0005))MzpJ+F";
      e[46] = "\u001c5P\u0001.mG~K\u0004Pb#?\u001c@3nHr\u001e[2\u000b\u00131[Z5`^3@[P";
      e[47] = " 8#.\u007f_{s8+\u0001Җ\u001fy.\u007fnI\"aa}";
      e[48] = "\f!E]6OA/_@ZTVJ\u0005^&Z];\u0005G P";
      e[49] = "/\fvOUKz\u0013pE3-\u0001.\u0015~Z\fyD/@\u000f\u0013\u007fN";
      e[50] = ",J;%]hd\\y*>upK],W|VPj*>pdQo-\u000f+sW9G";
      e[51] = "4\u0005\u001a\u00160\u0007oN\u0001\u0013NΦ\u000b\u0003\u0003\\%\u001cz\u0003Q\u0010q";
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
               var12 = b(1224634916528104L, 0L);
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
               var23 = b(1224634916528104L, 0L);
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
               var23 = b(1224634916528104L, 0L);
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
         if (var8 != 211 && var8 != 'm' && var8 != 'U' && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 240) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_57D73D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
