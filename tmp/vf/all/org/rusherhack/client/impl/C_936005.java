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
import org.rusherhack.client.api.Globals;
import org.rusherhack.local.LocalAccess;

public final class C_936005 implements Globals {
   private static int Ǚ;
   private static boolean F;
   private static final long a = C_D10D50.a(7342790337207213313L, -7395288920274895053L, MethodHandles.lookup().lookupClass()).a(59986627881627L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[40];
   private static final String[] f = new String[40];

   public static void σ() {
      long var0 = a ^ 62855639592631L;
      boolean var10002 = true;
      long var10001 = -7378763787545766630L;
      Ǚ = -1;
   }

   static {
      long var11 = a ^ 139433343096948L;
      b();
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
      String var4 = "\u008e\u0006\u0007¸Á\u009f+àw\u0016\u0096l7}\r\u009e";
      int var5 = "\u008e\u0006\u0007¸Á\u009f+àw\u0016\u0096l7}\r\u009e".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var20 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var24 = -1;

         while (true) {
            long var8 = var20;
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
            long var26 = ((long)var10[0] & 255L) << 56
               | ((long)var10[1] & 255L) << 48
               | ((long)var10[2] & 255L) << 40
               | ((long)var10[3] & 255L) << 32
               | ((long)var10[4] & 255L) << 24
               | ((long)var10[5] & 255L) << 16
               | ((long)var10[6] & 255L) << 8
               | (long)var10[7] & 255L;
            switch (var24) {
               case 0:
                  var14[var10001] = var26;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[4];
                     boolean var22 = true;
                     long var18 = -1199617114443160615L;
                     Ǚ = -1;
                     int var15 = 5 >> 3;
                     boolean var23 = true;
                     long var19 = -1200980116758482366L;
                     F = (boolean)var15;
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var26;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "ü/\u0000\u0004M[0\u007f\u000eeÇEh)\u000b×";
                  var5 = "ü/\u0000\u0004M[0\u007f\u000eeÇEh)\u000b×".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var20 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var24 = 0;
         }
      }
   }

   public static void Ȧ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_936005.a J
      // 003: ldc2_w 19074203189909
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w 8483320892423682021
      // 00b: lload 0
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_2EA83D.Ǒ ()Ljava/lang/String;
      // 011: astore 2
      // 012: ldc2_w 8482008435181947244
      // 015: lload 0
      // 016: invokedynamic d (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ldc2_w 8482234262616964185
      // 01e: lload 0
      // 01f: invokedynamic º (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: dup
      // 025: astore 3
      // 026: dup
      // 027: ldc2_w 8481501618225659135
      // 02a: lload 0
      // 02b: invokedynamic º (Ljava/lang/Object;JJ)Lbaritone/api/behavior/IPathingBehavior; bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 8482121511011509599
      // 033: lload 0
      // 034: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 4
      // 03b: ldc2_w 8483168515639961956
      // 03e: lload 0
      // 03f: invokedynamic º (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w 8483523789094196282
      // 047: lload 0
      // 048: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 2
      // 04e: ifnonnull 12a
      // 051: ifeq 116
      // 054: goto 064
      // 057: ldc2_w 8481660272585431090
      // 05a: lload 0
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: aload 4
      // 066: ldc2_w 8483424834327037779
      // 069: lload 0
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual java/util/Optional.isEmpty ()Z
      // 06f: aload 2
      // 070: ifnonnull 0c1
      // 073: goto 083
      // 076: ldc2_w 8481660272585431090
      // 079: lload 0
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: ifne 0f8
      // 086: goto 096
      // 089: ldc2_w 8481660272585431090
      // 08c: lload 0
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 4
      // 098: ldc2_w 8481611343178586289
      // 09b: lload 0
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0a1: checkcast java/lang/Double
      // 0a4: ldc2_w 8483609478352767423
      // 0a7: lload 0
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual java/lang/Double.doubleValue ()D
      // 0ad: ldc2_w 100.0
      // 0b0: dcmpg
      // 0b1: goto 0c1
      // 0b4: ldc2_w 8481660272585431090
      // 0b7: lload 0
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: aload 2
      // 0c2: ifnonnull 0e1
      // 0c5: iflt 0f8
      // 0c8: goto 0d8
      // 0cb: ldc2_w 8481660272585431090
      // 0ce: lload 0
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: ldc2_w 8481454005417158819
      // 0db: lload 0
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getstatic org/rusherhack/client/impl/C_936005.F Z
      // 0e1: aload 2
      // 0e2: ifnonnull 109
      // 0e5: ifeq 0f9
      // 0e8: goto 0f8
      // 0eb: ldc2_w 8481660272585431090
      // 0ee: lload 0
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: return
      // 0f9: ldc2_w 8483503096114936120
      // 0fc: lload 0
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 102: bipush 4
      // 103: bipush 5
      // 104: ixor
      // 105: dup
      // 106: dup
      // 107: pop2
      // 108: iadd
      // 109: ldc2_w 8483503096114936120
      // 10c: lload 0
      // 10d: pop2
      // 10e: pop2
      // 10f: putstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 112: aload 2
      // 113: ifnull 133
      // 116: bipush 0
      // 117: bipush 1
      // 118: dup
      // 119: pop2
      // 11a: goto 12a
      // 11d: ldc2_w 8481660272585431090
      // 120: lload 0
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: ldc2_w 8481454005417158819
      // 12d: lload 0
      // 12e: pop2
      // 12f: pop2
      // 130: putstatic org/rusherhack/client/impl/C_936005.F Z
      // 133: ldc2_w 8483503096114936120
      // 136: lload 0
      // 137: pop2
      // 138: pop2
      // 139: getstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 13c: aload 2
      // 13d: ifnonnull 422
      // 140: tableswitch 668 0 3 45 203 357 514
      // 160: ldc2_w 8481660272585431090
      // 163: lload 0
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: ldc2_w 8483106363314142346
      // 170: lload 0
      // 171: pop2
      // 172: pop2
      // 173: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 176: bipush 0
      // 177: ifne 33f
      // 17a: ldc2_w 8481822805533016886
      // 17d: lload 0
      // 17e: pop2
      // 17f: pop2
      // 180: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 183: ldc2_w 8483243009886767661
      // 186: lload 0
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 18c: ldc2_w 8481946104210485022
      // 18f: lload 0
      // 190: pop2
      // 191: pop2
      // 192: getfield net/minecraft/class_1923.field_9181 I
      // 195: sipush 479
      // 198: ldc2_w 3911074011584966107
      // 19b: lload 0
      // 19c: lxor
      // 19d: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: imul
      // 1a6: sipush 15750
      // 1a9: ldc2_w 2677217876443468160
      // 1ac: lload 0
      // 1ad: lxor
      // 1ae: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: bipush 1
      // 1b4: dup
      // 1b5: pop2
      // 1b6: iadd
      // 1b7: istore 4
      // 1b9: ldc2_w 8483106363314142346
      // 1bc: lload 0
      // 1bd: pop2
      // 1be: pop2
      // 1bf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c2: ldc2_w 8481822805533016886
      // 1c5: lload 0
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1cb: ldc2_w 8483243009886767661
      // 1ce: lload 0
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 1d4: ldc2_w 8481886109825684728
      // 1d7: lload 0
      // 1d8: pop2
      // 1d9: pop2
      // 1da: getfield net/minecraft/class_1923.field_9180 I
      // 1dd: bipush 3
      // 1de: bipush 5
      // 1df: iand
      // 1e0: dup
      // 1e1: dup
      // 1e2: pop2
      // 1e3: isub
      // 1e4: sipush 9016
      // 1e7: ldc2_w 3683811713683164991
      // 1ea: lload 0
      // 1eb: lxor
      // 1ec: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: bipush 1
      // 1f2: dup
      // 1f3: pop2
      // 1f4: imul
      // 1f5: sipush 12128
      // 1f8: ldc2_w 8602891324141863781
      // 1fb: lload 0
      // 1fc: lxor
      // 1fd: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: bipush 1
      // 203: dup
      // 204: pop2
      // 205: iadd
      // 206: istore 5
      // 208: goto 46c
      // 20b: ldc2_w 8483106363314142346
      // 20e: lload 0
      // 20f: pop2
      // 210: pop2
      // 211: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 214: ldc2_w 8481822805533016886
      // 217: lload 0
      // 218: pop2
      // 219: pop2
      // 21a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 21d: ldc2_w 8483243009886767661
      // 220: lload 0
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 226: ldc2_w 8481946104210485022
      // 229: lload 0
      // 22a: pop2
      // 22b: pop2
      // 22c: getfield net/minecraft/class_1923.field_9181 I
      // 22f: bipush 5
      // 230: bipush 2
      // 231: ishr
      // 232: dup
      // 233: dup
      // 234: pop2
      // 235: iadd
      // 236: sipush 9016
      // 239: ldc2_w 3683811713683164991
      // 23c: lload 0
      // 23d: lxor
      // 23e: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: bipush 1
      // 244: dup
      // 245: pop2
      // 246: imul
      // 247: sipush 12128
      // 24a: ldc2_w 8602891324141863781
      // 24d: lload 0
      // 24e: lxor
      // 24f: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: bipush 1
      // 255: dup
      // 256: pop2
      // 257: iadd
      // 258: istore 4
      // 25a: ldc2_w 8483106363314142346
      // 25d: lload 0
      // 25e: pop2
      // 25f: pop2
      // 260: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 263: ldc2_w 8481822805533016886
      // 266: lload 0
      // 267: pop2
      // 268: pop2
      // 269: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 26c: ldc2_w 8483243009886767661
      // 26f: lload 0
      // 270: pop2
      // 271: pop2
      // 272: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 275: ldc2_w 8481886109825684728
      // 278: lload 0
      // 279: pop2
      // 27a: pop2
      // 27b: getfield net/minecraft/class_1923.field_9180 I
      // 27e: sipush 9016
      // 281: ldc2_w 3683811713683164991
      // 284: lload 0
      // 285: lxor
      // 286: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: bipush 1
      // 28c: dup
      // 28d: pop2
      // 28e: imul
      // 28f: sipush 12128
      // 292: ldc2_w 8602891324141863781
      // 295: lload 0
      // 296: lxor
      // 297: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: bipush 1
      // 29d: dup
      // 29e: pop2
      // 29f: iadd
      // 2a0: istore 5
      // 2a2: goto 46c
      // 2a5: ldc2_w 8483106363314142346
      // 2a8: lload 0
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ae: ldc2_w 8481822805533016886
      // 2b1: lload 0
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b7: ldc2_w 8483243009886767661
      // 2ba: lload 0
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 2c0: ldc2_w 8481946104210485022
      // 2c3: lload 0
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: getfield net/minecraft/class_1923.field_9181 I
      // 2c9: sipush 9016
      // 2cc: ldc2_w 3683811713683164991
      // 2cf: lload 0
      // 2d0: lxor
      // 2d1: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: bipush 1
      // 2d7: dup
      // 2d8: pop2
      // 2d9: imul
      // 2da: sipush 12128
      // 2dd: ldc2_w 8602891324141863781
      // 2e0: lload 0
      // 2e1: lxor
      // 2e2: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: bipush 1
      // 2e8: dup
      // 2e9: pop2
      // 2ea: iadd
      // 2eb: istore 4
      // 2ed: ldc2_w 8483106363314142346
      // 2f0: lload 0
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f6: ldc2_w 8481822805533016886
      // 2f9: lload 0
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ff: ldc2_w 8483243009886767661
      // 302: lload 0
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 308: ldc2_w 8481886109825684728
      // 30b: lload 0
      // 30c: pop2
      // 30d: pop2
      // 30e: getfield net/minecraft/class_1923.field_9180 I
      // 311: bipush 3
      // 312: bipush 1
      // 313: ishr
      // 314: dup
      // 315: dup
      // 316: pop2
      // 317: iadd
      // 318: sipush 9016
      // 31b: ldc2_w 3683811713683164991
      // 31e: lload 0
      // 31f: lxor
      // 320: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: bipush 1
      // 326: dup
      // 327: pop2
      // 328: imul
      // 329: sipush 12128
      // 32c: ldc2_w 8602891324141863781
      // 32f: lload 0
      // 330: lxor
      // 331: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: bipush 1
      // 337: dup
      // 338: pop2
      // 339: iadd
      // 33a: istore 5
      // 33c: goto 46c
      // 33f: goto 176
      // 342: ldc2_w 8483106363314142346
      // 345: lload 0
      // 346: pop2
      // 347: pop2
      // 348: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 34b: ldc2_w 8481822805533016886
      // 34e: lload 0
      // 34f: pop2
      // 350: pop2
      // 351: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 354: ldc2_w 8483243009886767661
      // 357: lload 0
      // 358: pop2
      // 359: pop2
      // 35a: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 35d: ldc2_w 8481946104210485022
      // 360: lload 0
      // 361: pop2
      // 362: pop2
      // 363: getfield net/minecraft/class_1923.field_9181 I
      // 366: bipush 5
      // 367: bipush 2
      // 368: ishr
      // 369: dup
      // 36a: dup
      // 36b: pop2
      // 36c: isub
      // 36d: sipush 9016
      // 370: ldc2_w 3683811713683164991
      // 373: lload 0
      // 374: lxor
      // 375: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: bipush 1
      // 37b: dup
      // 37c: pop2
      // 37d: imul
      // 37e: sipush 12128
      // 381: ldc2_w 8602891324141863781
      // 384: lload 0
      // 385: lxor
      // 386: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: bipush 1
      // 38c: dup
      // 38d: pop2
      // 38e: iadd
      // 38f: istore 4
      // 391: ldc2_w 8483106363314142346
      // 394: lload 0
      // 395: pop2
      // 396: pop2
      // 397: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 39a: ldc2_w 8481822805533016886
      // 39d: lload 0
      // 39e: pop2
      // 39f: pop2
      // 3a0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3a3: ldc2_w 8483243009886767661
      // 3a6: lload 0
      // 3a7: pop2
      // 3a8: pop2
      // 3a9: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 3ac: ldc2_w 8481886109825684728
      // 3af: lload 0
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: getfield net/minecraft/class_1923.field_9180 I
      // 3b5: sipush 9016
      // 3b8: ldc2_w 3683811713683164991
      // 3bb: lload 0
      // 3bc: lxor
      // 3bd: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: bipush 1
      // 3c3: dup
      // 3c4: pop2
      // 3c5: imul
      // 3c6: sipush 12128
      // 3c9: ldc2_w 8602891324141863781
      // 3cc: lload 0
      // 3cd: lxor
      // 3ce: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: bipush 1
      // 3d4: dup
      // 3d5: pop2
      // 3d6: iadd
      // 3d7: istore 5
      // 3d9: goto 46c
      // 3dc: ldc2_w 8483106363314142346
      // 3df: lload 0
      // 3e0: pop2
      // 3e1: pop2
      // 3e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e5: ldc2_w 8481822805533016886
      // 3e8: lload 0
      // 3e9: pop2
      // 3ea: pop2
      // 3eb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3ee: ldc2_w 8483243009886767661
      // 3f1: lload 0
      // 3f2: pop2
      // 3f3: pop2
      // 3f4: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 3f7: ldc2_w 8481946104210485022
      // 3fa: lload 0
      // 3fb: pop2
      // 3fc: pop2
      // 3fd: getfield net/minecraft/class_1923.field_9181 I
      // 400: sipush 9016
      // 403: ldc2_w 3683811713683164991
      // 406: lload 0
      // 407: lxor
      // 408: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: bipush 1
      // 40e: dup
      // 40f: pop2
      // 410: imul
      // 411: sipush 12128
      // 414: ldc2_w 8602891324141863781
      // 417: lload 0
      // 418: lxor
      // 419: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: bipush 1
      // 41f: dup
      // 420: pop2
      // 421: iadd
      // 422: istore 4
      // 424: ldc2_w 8483106363314142346
      // 427: lload 0
      // 428: pop2
      // 429: pop2
      // 42a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 42d: ldc2_w 8481822805533016886
      // 430: lload 0
      // 431: pop2
      // 432: pop2
      // 433: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 436: ldc2_w 8483243009886767661
      // 439: lload 0
      // 43a: pop2
      // 43b: pop2
      // 43c: invokevirtual net/minecraft/class_1297.method_31476 ()Lnet/minecraft/class_1923;
      // 43f: ldc2_w 8481886109825684728
      // 442: lload 0
      // 443: pop2
      // 444: pop2
      // 445: getfield net/minecraft/class_1923.field_9180 I
      // 448: sipush 9016
      // 44b: ldc2_w 3683811713683164991
      // 44e: lload 0
      // 44f: lxor
      // 450: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: bipush 1
      // 456: dup
      // 457: pop2
      // 458: imul
      // 459: sipush 12128
      // 45c: ldc2_w 8602891324141863781
      // 45f: lload 0
      // 460: lxor
      // 461: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/C_936005.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: bipush 1
      // 467: dup
      // 468: pop2
      // 469: iadd
      // 46a: istore 5
      // 46c: new baritone/api/pathing/goals/GoalXZ
      // 46f: dup
      // 470: iload 4
      // 472: iload 5
      // 474: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 477: astore 4
      // 479: aload 3
      // 47a: ldc2_w 8483168515639961956
      // 47d: lload 0
      // 47e: invokedynamic º (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 483: aload 4
      // 485: ldc2_w 8481736323654932342
      // 488: lload 0
      // 489: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_936005.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: ldc2_w 8483503096114936120
      // 491: lload 0
      // 492: pop2
      // 493: pop2
      // 494: getstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 497: bipush 3
      // 498: bipush 1
      // 499: ishr
      // 49a: dup
      // 49b: dup
      // 49c: pop2
      // 49d: iadd
      // 49e: ldc2_w 8483503096114936120
      // 4a1: lload 0
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: putstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 4a7: ldc2_w 8483503096114936120
      // 4aa: lload 0
      // 4ab: pop2
      // 4ac: pop2
      // 4ad: getstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 4b0: bipush 3
      // 4b1: bipush 1
      // 4b2: dup
      // 4b3: pop2
      // 4b4: aload 2
      // 4b5: ifnonnull 4df
      // 4b8: if_icmple 4ea
      // 4bb: goto 4cb
      // 4be: ldc2_w 8481660272585431090
      // 4c1: lload 0
      // 4c2: pop2
      // 4c3: pop2
      // 4c4: checkcast net/minecraft/class_151
      // 4c7: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4ca: athrow
      // 4cb: bipush 3
      // 4cc: bipush 4
      // 4cd: iand
      // 4ce: bipush 1
      // 4cf: goto 4df
      // 4d2: ldc2_w 8481660272585431090
      // 4d5: lload 0
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: checkcast net/minecraft/class_151
      // 4db: invokestatic org/rusherhack/client/impl/C_936005.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4de: athrow
      // 4df: dup
      // 4e0: pop2
      // 4e1: ldc2_w 8483503096114936120
      // 4e4: lload 0
      // 4e5: pop2
      // 4e6: pop2
      // 4e7: putstatic org/rusherhack/client/impl/C_936005.Ǚ I
      // 4ea: return
   }

   public static void Ѐ() {
      long var0 = a ^ 107412247591171L;
      boolean var10002 = true;
      long var10001 = -3590206766893448530L;
      Ǚ = -1;
      boolean var10000 = b<"º">(
         b<"º">(b<"º">(b<"d">(-3593778689228885254L, var0), -3593727404970227761L, var0), -3590437385991040270L, var0), -3589941638659657812L, var0
      );
      var10001 = -3593206667275955403L;
      F = var10000;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22966;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_936005", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_936005" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
               case 1 -> 12;
               case 2 -> 44;
               case 3 -> 23;
               case 4 -> 39;
               case 5 -> 55;
               case 6 -> 2;
               case 7 -> 42;
               case 8 -> 54;
               case 9 -> 10;
               case 10 -> 7;
               case 11 -> 53;
               case 12 -> 5;
               case 13 -> 34;
               case 14 -> 13;
               case 15 -> 52;
               case 16 -> 15;
               case 17 -> 63;
               case 18 -> 6;
               case 19 -> 48;
               case 20 -> 27;
               case 21 -> 35;
               case 22 -> 59;
               case 23 -> 36;
               case 24 -> 31;
               case 25 -> 45;
               case 26 -> 60;
               case 27 -> 49;
               case 28 -> 56;
               case 29 -> 19;
               case 30 -> 14;
               case 31 -> 28;
               case 32 -> 37;
               case 33 -> 20;
               case 34 -> 32;
               case 35 -> 43;
               case 36 -> 62;
               case 37 -> 16;
               case 38 -> 1;
               case 39 -> 25;
               case 40 -> 26;
               case 41 -> 61;
               case 42 -> 47;
               case 43 -> 30;
               case 44 -> 50;
               case 45 -> 18;
               case 46 -> 9;
               case 47 -> 41;
               case 48 -> 40;
               case 49 -> 17;
               case 50 -> 24;
               case 51 -> 38;
               case 52 -> 21;
               case 53 -> 46;
               case 54 -> 51;
               case 55 -> 11;
               case 56 -> 8;
               case 57 -> 22;
               case 58 -> 0;
               case 59 -> 4;
               case 60 -> 57;
               case 61 -> 29;
               case 62 -> 33;
               default -> 58;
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

   private static void b() {
      e[0] = "\u001e\t|\bs9\u0002\u0013~Ti-\u0012\u00105Em%\u0014\u0015o\bh!\u0001\u00175ń";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = ":,ad`n6(=ldhv\u000fr\u007f}u7#vLDH";
      e[3] = "1B\u001fg,'=FCo(!}j/o*!'L\u0003k\b:<U\u0004j=:";
      e[4] = "\u0015\u001d90\u001aN\u0019\u0019e8\u001eHY5\t8\u001cH\u0003\u0013%<";
      e[5] = "_Ea*6&SA=\"2 \u0013Fv+#?TKam\u000b\u0019\\P{*,.\u007fA{\"4 RV";
      e[6] = "H<&\u001aI\u0015V4<U(\u0010V4?\u0015\u0006\f";
      e[7] = "QN\u00108\u0014.QN\u0007d\u0018!K\u0005\u0007z\u00184LtW'I";
      e[8] = "7a\u000f\u0006\u0017\u00137a\u0018Z\u001b\u001c-*\u0018D\u001b\t*[L\u001cL";
      e[9] = "\bhCZ\u0012J\u0004l\u001fR\u0016LDyC\\\u0005@\u0019z\u001fz%P\u0019}^^!J\u000beaA\tF\u000fzB";
      e[10] = "^\u0004j\u0013n\u001fR\u00006\u001bj\u0019\u0012\u0015y\u000er\u0019R\u00026\u001du\u0011P\u00166=u\u0011P";
      e[11] = void.class;
      f[11] = "java/lang/Void";
      e[12] = "CtGlt\u001dCtP0x\u0012Y?P.x\u0007^N\u0002{+G";
      e[13] = boolean.class;
      f[13] = "java/lang/Boolean";
      e[14] = "[\u0017PyUm[\u0017G%YbA\\G;YwF-\u0015b\t";
      e[15] = "W/\b;9L\\ \u0019tXBW+\u001d.";
      e[16] = "z>@\u000eMCq1QA'@e=Z\n";
      e[17] = double.class;
      f[17] = "java/lang/Double";
      e[18] = "3z;=)\u001e/`9a3\n?crp7\u00029f(=:\u001b5&\u001b\u007f4\t=d/";
      e[19] = ".vI&u\n2lKzo\u001e\"o\u0000kk\u0016$jZ&n\u00121h\u0000Ј";
      e[20] = "&\u000fl&\u0006&-\u0000}i{>>\u0007t ";
      e[21] = "\u001aY/\"b+SOw'R'N\\I 56BL| RrH\u0011r&?2\u0013B\u007fZ";
      e[22] = ">n\u007fYu=~5,T\t?iy\u0016@h5m\u007f?p`*ey)\\dP?4!B7inw-_\t";
      e[23] = "d(J\tm='>HS\u0001 >$\u0010O[1:&\u0012R`:0\u000e\u0015ol3:\"\u0015H\u0001`a.\u0002Ox=2?J4";
      e[24] = "a\u001d:q\bHlD1hh\u001e=\u0010:c?IcGb\u000fU\u000fc\u001fe4V\fbM";
      e[25] = "H#^,mmM#@>\u0001z\u001b8s5he?\"P\nh}\u0016D\u00031=;\u001a/S6x8v{L6={\t|\f3y\u0001";
      e[26] = "\u0015[j^pFHZt\u0011\u000e\u0018DJi\rYG\u001c\u00174a7INJm[0\fT]";
      e[27] = "AhTj\u007f*\u001ciJ%\u0001t\u0010yW9V+H$\u000bU8%\u001aySo?`\u0000n";
      e[28] = "\tmS\u0011^\u0013X._\f`E_ d\u0000\u001cJS:S#\rJ[\"]\u000e\u001a*\t;\u0005T\fKJ-\u0007\u000e`";
      e[29] = "u~_FIe{l\u000fy8\\/1V\u001a\u000f1\u007fp\r@";
      e[30] = "\"cCU\nR,q\u0013j\\kx`B\u0007V\u00025u\u000b\u00165Z;\"\u001f\t\\\u0017.k\u000ej";
      e[31] = "z%\u007f~J\u0010'vn61\u0006+g\u001ee\u000b\u001b#*!?\u0001\u000f;\u001b";
      e[32] = ":v}<#74d-\u0003Ǎ\u000eh8'n|4o}=y";
      e[33] = "3\u000b\u0014aZUnX\u0005)!Mtx\u0010h]]\u000f\u0004K(BUbT\ns\u0018,";
      e[34] = "jqVmU-9,\u001d32*g2M5_\u0018i+Z<2-n7\u001d;\u0003v?/@Q";
      e[35] = "m#\u0019G\u007f\u0005h#\u0007U\u0013\b(\r\u0010Er\u0017>DJ\u0007+\n*)\u001aFpPS";
      e[36] = "WQ\u001e\r\u0000e\u0006\u0012\u0012\u0010>3\u0001\u001c:\bE \u000b\u0005>\u0012W84\u001a\u0016\u001eS'\u0017`O\u0012\\\"\u0000\fJ\u0012B0l";
      e[37] = "\r#GVg\u0007Xo_X\u0004^\r^\u0005\\`E\u0006f\b\u0005k\\";
      e[38] = "\u0015\f\u000b%\n\u0001I\u000eBxlǧy\u000e\u001cu\u0006\u0005F\u001c\u0013kT>";
      e[39] = "|YJ\u000ejK\u007fZK\\Q\u0015,Z\u0015\u000b='z\u001fISopqZ\u0012S/@,[\f\u001cQ";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1125592934459610L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1125592934459610L, 0L);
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
               var23 = f(1125592934459610L, 0L);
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
         if (var8 != 'R' && var8 != 'S' && var8 != 'k' && var8 != 206) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_936005" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
