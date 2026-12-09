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
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_2DEEA5 {
   private static int Ŝ;
   private static int Į;
   private static String[] Ď;
   private static final long a = C_D10D50.a(-6150861985405035019L, 3665146911261745738L, MethodHandles.lookup().lookupClass()).a(100250986674813L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[46];
   private static final String[] f = new String[46];

   public static void ɇ() {
      long var0 = a ^ 104322742034395L;
      long var10000 = 5530648784486211784L;
      ƥ();
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = 5530985767377874922L;
      Ŝ = var10001;

      try {
         int var4 = 5 >> 3;
         boolean var8 = true;
         long var7 = 5530965382780550302L;
         Į = var4;
         var10000 = 5534675395687062221L;
         if (Setting.ԉ()) {
            b<"ë">(new String[4], 5530869069057195439L, var0);
         }
      } catch (class_151 var3) {
         long var6 = 5530514267923927862L;
         throw a(var3);
      }
   }

   static {
      long var9 = a ^ 32716967323016L;
      a();
      b<"ë">(null, 8544132499533809660L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "ÿ¿a\u0091A\u009cu\u0098Ü\u0084ëàx(j\u0019\u0010\u0013&FÂÔÉèïI¬0z\u0017µT2";
      int var6 = "ÿ¿a\u0091A\u009cu\u0098Ü\u0084ëàx(j\u0019\u0010\u0013&FÂÔÉèïI¬0z\u0017µT2".length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var17 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var17;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new String[2];
            int var12 = 3 ^ 3;
            boolean var19 = true;
            long var15 = 8543681849854039481L;
            Ŝ = var12;
            int var13 = 2 & 5;
            boolean var20 = true;
            long var16 = 8544081203812222669L;
            Į = var13;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   public static void ϕ() {
      long var0 = a ^ 60237303968168L;
      b<"j">(b<"j">(b<"j">(b<"ë">(-6720448385308257911L, var0), -6720097645346884351L, var0), -6723759327831651422L, var0), null, -6720179159504864838L, var0);
   }

   public static void ȇ(int param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2DEEA5.a J
      // 003: ldc2_w 68291337723593
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5607737147653693914
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_2DEEA5.ƥ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: iload 0
      // 014: iload 1
      // 015: istore 0
      // 016: istore 1
      // 017: iload 1
      // 018: aload 4
      // 01a: ifnonnull 097
      // 01d: bipush 2
      // 01e: bipush 1
      // 01f: dup
      // 020: pop2
      // 021: if_icmpne 063
      // 024: goto 034
      // 027: ldc2_w 5607603384724214308
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: checkcast net/minecraft/class_151
      // 030: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 033: athrow
      // 034: iload 0
      // 035: aload 4
      // 037: ifnonnull 186
      // 03a: goto 04a
      // 03d: ldc2_w 5607603384724214308
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: bipush 3
      // 04b: bipush 1
      // 04c: ishr
      // 04d: dup
      // 04e: dup
      // 04f: pop2
      // 050: if_icmpeq 172
      // 053: goto 063
      // 056: ldc2_w 5607603384724214308
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast net/minecraft/class_151
      // 05f: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 062: athrow
      // 063: ldc2_w 5610679303364509416
      // 066: lload 2
      // 067: invokedynamic ë (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w 5610467119316540000
      // 06f: lload 2
      // 070: invokedynamic j (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w 5610797577213804793
      // 078: lload 2
      // 079: invokedynamic j (Ljava/lang/Object;JJ)Lbaritone/api/process/IBuilderProcess; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w 5607317163107169211
      // 081: lload 2
      // 082: invokedynamic j (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: goto 097
      // 08a: ldc2_w 5607603384724214308
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: aload 4
      // 099: ifnonnull 170
      // 09c: ifeq 114
      // 09f: goto 0af
      // 0a2: ldc2_w 5607603384724214308
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: iload 0
      // 0b0: ldc2_w 5607983516756999564
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getstatic org/rusherhack/client/impl/C_2DEEA5.Į I
      // 0b9: aload 4
      // 0bb: ifnonnull 167
      // 0be: goto 0ce
      // 0c1: ldc2_w 5607603384724214308
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: if_icmpne 114
      // 0d1: goto 0e1
      // 0d4: ldc2_w 5607603384724214308
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: iload 1
      // 0e2: ldc2_w 5607090102470356728
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getstatic org/rusherhack/client/impl/C_2DEEA5.Ŝ I
      // 0eb: aload 4
      // 0ed: ifnonnull 167
      // 0f0: goto 100
      // 0f3: ldc2_w 5607603384724214308
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast net/minecraft/class_151
      // 0fc: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ff: athrow
      // 100: if_icmpne 114
      // 103: goto 113
      // 106: ldc2_w 5607603384724214308
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: return
      // 114: ldc2_w 5610679303364509416
      // 117: lload 2
      // 118: invokedynamic ë (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w 5610467119316540000
      // 120: lload 2
      // 121: invokedynamic j (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w 5607635061373736374
      // 129: lload 2
      // 12a: invokedynamic j (Ljava/lang/Object;JJ)Lbaritone/api/command/manager/ICommandManager; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: iload 1
      // 130: iload 0
      // 131: sipush 11663
      // 134: ldc2_w 9135618232289607223
      // 137: lload 2
      // 138: lxor
      // 139: pop2
      // 13a: pop
      // 13b: ldc "tunnel "
      // 13d: dup_x2
      // 13e: pop
      // 13f: ldc " "
      // 141: swap
      // 142: sipush 2986
      // 145: ldc2_w 9062617236028692499
      // 148: lload 2
      // 149: lxor
      // 14a: pop2
      // 14b: pop
      // 14c: ldc " 100"
      // 14e: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 153: ldc2_w 5607505641996545904
      // 156: lload 2
      // 157: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: iload 1
      // 15d: ldc2_w 5607090102470356728
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: putstatic org/rusherhack/client/impl/C_2DEEA5.Ŝ I
      // 166: iload 0
      // 167: ldc2_w 5607983516756999564
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: putstatic org/rusherhack/client/impl/C_2DEEA5.Į I
      // 170: pop
      // 171: return
      // 172: ldc2_w 5607028481425839959
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: getstatic org/rusherhack/client/impl/C_C80E8A.ˁ Lorg/rusherhack/client/impl/C_3EA4D3;
      // 17b: ldc2_w 5610622398510483739
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: invokeinterface org/rusherhack/client/impl/C_3EA4D3.ʦ ()Z 1
      // 186: aload 4
      // 188: ifnonnull 1a7
      // 18b: ifeq 1e5
      // 18e: goto 19e
      // 191: ldc2_w 5607603384724214308
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast net/minecraft/class_151
      // 19a: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19d: athrow
      // 19e: ldc2_w 5607983516756999564
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: getstatic org/rusherhack/client/impl/C_2DEEA5.Į I
      // 1a7: bipush 3
      // 1a8: bipush 1
      // 1a9: ishr
      // 1aa: dup
      // 1ab: dup
      // 1ac: pop2
      // 1ad: aload 4
      // 1af: ifnonnull 1e2
      // 1b2: if_icmpne 1e5
      // 1b5: goto 1c5
      // 1b8: ldc2_w 5607603384724214308
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: ldc2_w 5607090102470356728
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getstatic org/rusherhack/client/impl/C_2DEEA5.Ŝ I
      // 1ce: bipush 2
      // 1cf: bipush 1
      // 1d0: dup
      // 1d1: pop2
      // 1d2: goto 1e2
      // 1d5: ldc2_w 5607603384724214308
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast net/minecraft/class_151
      // 1de: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e1: athrow
      // 1e2: if_icmpeq 264
      // 1e5: new baritone/api/pathing/goals/GoalStrictDirection
      // 1e8: dup
      // 1e9: ldc2_w 5607446086981378908
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f2: ldc2_w 5607937817092545994
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1fb: ldc2_w 5610887656357889890
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 204: ldc2_w 5607446086981378908
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20d: ldc2_w 5607937817092545994
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 216: ldc2_w 5610504925256433954
      // 219: lload 2
      // 21a: pop2
      // 21b: pop2
      // 21c: invokevirtual net/minecraft/class_1297.method_5735 ()Lnet/minecraft/class_2350;
      // 21f: invokespecial baritone/api/pathing/goals/GoalStrictDirection.<init> (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 222: astore 0
      // 223: ldc2_w 5610679303364509416
      // 226: lload 2
      // 227: invokedynamic ë (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w 5610467119316540000
      // 22f: lload 2
      // 230: invokedynamic j (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w 5607368936398513347
      // 238: lload 2
      // 239: invokedynamic j (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 0
      // 23f: ldc2_w 5607882868505519456
      // 242: lload 2
      // 243: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_2DEEA5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: bipush 2
      // 249: bipush 1
      // 24a: dup
      // 24b: pop2
      // 24c: ldc2_w 5607090102470356728
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: putstatic org/rusherhack/client/impl/C_2DEEA5.Ŝ I
      // 255: bipush 3
      // 256: bipush 5
      // 257: iand
      // 258: dup
      // 259: dup
      // 25a: pop2
      // 25b: ldc2_w 5607983516756999564
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: putstatic org/rusherhack/client/impl/C_2DEEA5.Į I
      // 264: aload 4
      // 266: ifnull 2a0
      // 269: ldc2_w 5610778214622534623
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 272: ifeq 296
      // 275: goto 285
      // 278: ldc2_w 5607603384724214308
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: checkcast net/minecraft/class_151
      // 281: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 284: athrow
      // 285: bipush 0
      // 286: goto 297
      // 289: ldc2_w 5607603384724214308
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: checkcast net/minecraft/class_151
      // 292: invokestatic org/rusherhack/client/impl/C_2DEEA5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 295: athrow
      // 296: bipush 1
      // 297: ldc2_w 5607773042103253354
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 2a0: return
   }

   public static void T(String[] var0) {
      Ď = var0;
   }

   public static String[] ƥ() {
      return Ď;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24162;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2DEEA5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2DEEA5" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 13;
               case 1 -> 29;
               case 2 -> 4;
               case 3 -> 58;
               case 4 -> 20;
               case 5 -> 40;
               case 6 -> 59;
               case 7 -> 0;
               case 8 -> 31;
               case 9 -> 55;
               case 10 -> 25;
               case 11 -> 36;
               case 12 -> 48;
               case 13 -> 23;
               case 14 -> 60;
               case 15 -> 44;
               case 16 -> 28;
               case 17 -> 63;
               case 18 -> 54;
               case 19 -> 38;
               case 20 -> 43;
               case 21 -> 16;
               case 22 -> 18;
               case 23 -> 32;
               case 24 -> 51;
               case 25 -> 35;
               case 26 -> 62;
               case 27 -> 24;
               case 28 -> 39;
               case 29 -> 37;
               case 30 -> 46;
               case 31 -> 61;
               case 32 -> 2;
               case 33 -> 30;
               case 34 -> 34;
               case 35 -> 1;
               case 36 -> 42;
               case 37 -> 7;
               case 38 -> 21;
               case 39 -> 22;
               case 40 -> 12;
               case 41 -> 8;
               case 42 -> 11;
               case 43 -> 47;
               case 44 -> 14;
               case 45 -> 5;
               case 46 -> 9;
               case 47 -> 56;
               case 48 -> 50;
               case 49 -> 19;
               case 50 -> 26;
               case 51 -> 3;
               case 52 -> 33;
               case 53 -> 10;
               case 54 -> 27;
               case 55 -> 45;
               case 56 -> 15;
               case 57 -> 6;
               case 58 -> 49;
               case 59 -> 17;
               case 60 -> 41;
               case 61 -> 57;
               case 62 -> 52;
               default -> 53;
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
      e[0] = ";P\u0010\u001aEz'J\u0012F_n7IYWX}1\f\u0004QC{=L\u0010\u001adj V\u001eZP";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "h[5Rxwd_iZ|q$x&IeleT\"z\\Q";
      e[3] = "Oj'\u0014 \u0013Cn{\u001c$\u0015\u0003B\u0017\u001c&\u0015Yd;\u0018\u0004\u000eB}<\u00191\u000e";
      e[4] = "+<C\u0012t=+<TNx21wTPx'6\u0006\u0000\b/";
      e[5] = "\u007fnA\u0017C+\u007fnVKO$e%VUO1bT\u0007\n\u001dz";
      e[6] = "\u0001o_|h\u0013\rk\u0003tl\u0015MGotn\u0015\u0017aCp";
      e[7] = "JMe!APFI9)EV\u0006\\e'VZ[_9\u0001wJA@s-GoZCt-FL";
      e[8] = "@\u0006;%,s\\\u001c9y6gL\u001frh2oJ\u001a(%7k_\u0018rǸ";
      e[9] = "\r1PcC\u000e\r1G?O\u0001\u0017zG!O\u0014\u0010\u000b\u0016~\u001bW";
      e[10] = "\u00101T\u000e\u007ff\u00101CRsi\nzCLs|\r\u000b\u0013\u0011\"";
      e[11] = "KJ8L>mGNdD:k\u0007[8J)gZXdl\twZ_%H\rmHG\u001aW%aLX9";
      e[12] = ";ooJ#q7k3B'ww~|W?w7i3D8\u007f5}3d8\u007f5";
      e[13] = void.class;
      f[13] = "java/lang/Void";
      e[14] = "Sg\u0000^,\u001eO}\u0002\u00026\n_~I\u00132\u0002Y{\u0013^7\u0006LyIū";
      e[15] = int.class;
      f[15] = "java/lang/Integer";
      e[16] = ".\u0011P\u0013HM\"\u0015\f\u001bLKb\u0013M\u0017QC\"\u0014\f\u0017]L-\u0017G\b\u0012k\u000f\u001fO\u0017]L(=C\u0014]E)\u0002";
      e[17] = "]>^T8e]>I\b4jGuI\u00164\u007f@\u0004\u001bOd";
      e[18] = "Jb\u0000\u0014<\"?B\u000b\u001b-mBZ\u0018\u001c$$*";
      e[19] = "<\u0019&v\u000497\u001679y!$\u0011>p";
      e[20] = "\u0013Rn`\u0010X\u000fHl<\nL\u001fK'-\u000eD\u0019N}`\u0003]\u0015\u000eN\"\rO\u001dLz";
      e[21] = "\u007fx\u001d#\u0007\\cb\u001f\u007f\u001dHsaTn\u0019@ud\u000e#\u001cD`fTψ";
      e[22] = "nU\u0002G~Q\u001bu\tHo\u001efm\u001aOfW\u000e";
      e[23] = "g]\u0004\u0015)PlR\u0015ZH^gY\u0011\u0000";
      e[24] = "\tBf\u001cD5Q\u0019=cյ\\\u0001I|\f\n`SJ>\u0006t";
      e[25] = ";`\u001d+x,}z\u0007$F|om.:!mc}\u001b:F)x|\u0007~%)8|\u000e@";
      e[26] = "\u0010H\u00148U|\u0012K\u001fmngF\u000b\u001e1\u0002U\u0011KCoS\u0002\u0017N\u0018?\u0015|Q\bGmn";
      e[27] = "V\u000fW\u0013\u0018\u0001VRC\u000b`\u0017\u0007\u001ed\u001c\u0001\u001c\u0006\u000fT9\u001a\u001f\u0001\u000fU\u001a`E\b^T^\u0005\u0015\r\u0002Aa";
      e[28] = "ln,|=|l.,u\u0003p;h\u0019wbz?n0Gje7h&kn\u001fjy8\u007f{fj$,g\u0003";
      e[29] = "\u0013yvRrn\\xvG\u001b.N9\tRr1#u+_}(\u001c4/I$U\u0012\u007f/Vt0\u0018=,Y\u001b";
      e[30] = "+PfgMBmV6guʒ\u0016\u0011ns\u001aB*Cm1\u0010<";
      e[31] = "\u0004;\u001c`L)\u00068\u00175w2Rx\u0016i\u001b\u0000\u0002;M3wiZ`\b\u007f\u00187\u00064\u000f\u000e";
      e[32] = "j\u001edE4J?J\"X\u000f\u001e4\u001d<UXIjJd94O?\u001ecG6L4K";
      e[33] = "DL\\kuM\u000bM\\~\u001c\r\u0019\f#ku\u0012=\u0016\u0000Tu\n\u0014p\\av\u0010\tO\u001de`ItAVe\u007f\u0019\u0011K\u0014fpv";
      e[34] = "ak,S%\u0003o~>\u0013U5Pz1S'T*/m\f>ia.=\b:\fkl>\u0007U";
      e[35] = "O\u0014\rxVGA\u0001\u001f8&ċ~\u0002\u000f,\u001dA\u0013\u0017\u0007\u007fM";
      e[36] = "9G\u0013{@\u001c9\u001a\u0007c8\nhV!n]\u0000lL\u0006LQ\u0003lE\u0007s8\u000fbI\thH\u000ejZ\u000e\t";
      e[37] = "|f'\u001ci3rs5\\\u00190Mrb^(:q`bZ{Y&$%\u0015ze4$!F\u0019";
      e[38] = "\u0001(ha_NYs3\u001eƋ'\t#rq\u0011\u001b[ 0{o\u0016\n#nq\n\u001cH a\u001e";
      e[39] = ".U'R1\u0010 @5\u0012AǗ\u001fD:R3Ge\u0011f\r*z";
      e[40] = "\u0013z\u001a\u001c^\u0005\u0013'\u000e\u0004&\u0013Bk(\u0013]\u0000Hr,\tO\u0018wm\u0004\u0005K\u0007T\u0017SR\u0016\u001bF,\u001cS\u0016\u000e/";
      e[41] = "\u0019\u001a#:\bNI\u001f\u007f/7J_1t<VUIx&)HDZDt*\nN$";
      e[42] = "H\u00023\u001bryI\n \u001c\u0013dR\b;\u0005od\"\t4\u001cl0NX*\u0007v\t\u001b\f/\u0017m5I\u000fm\u001d\u0013";
      e[43] = "\u0005k\u0007\u0003J5Sk\u0014Y$;\u0003\nBW\u0018\"S0\u0017\u0003^?";
      e[44] = "K;=+Z\u001dE./k*ģz-?\u007f\u0011\u001b\u001787,A";
      e[45] = "\u0011\u0011\nE|\u0010\u0019\u0005P\b\u001aʨ|\\IUqY\u0002\u001aO\u0005q";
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
               var12 = b(1646267166085463L, 0L);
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
               var23 = b(1646267166085463L, 0L);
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
               var23 = b(1646267166085463L, 0L);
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
         if (var8 != 'l' && var8 != 'r' && var8 != 'e' && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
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
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2DEEA5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
