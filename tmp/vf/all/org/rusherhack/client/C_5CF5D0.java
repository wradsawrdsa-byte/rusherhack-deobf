package org.rusherhack.client;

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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2583;
import net.minecraft.class_5224;
import net.minecraft.class_5251;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_5CF5D0 implements class_5224 {
   public final List<C_4948A1> Ř;
   private final int Ɋ;
   private StringBuilder ҏ;
   private class_5251 А;
   private final StringBuilder Ԅ;
   private static final long a = C_D10D50.a(1924440447461220678L, 3813504067882539897L, MethodHandles.lookup().lookupClass()).a(25737611226630L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[36];
   private static final String[] f = new String[36];

   public C_5CF5D0(int var1) {
      long var2 = a ^ 64778757933466L;
      long var8 = 7869007689462003774L;
      C_A49CA6.ȉ();
      super();
      this.Ř = new ArrayList<>();
      long var10007 = 7871059585674466111L;
      this.А = null;
      StringBuilder var10005 = new StringBuilder();
      long var10006 = 7870195877663599308L;
      this.ҏ = var10005;
      this.Ԅ = new StringBuilder();
      this.Ɋ = var1;

      try {
         var8 = 7870406274891228161L;
         if (!Setting.ϓ()) {
            b<"Ý">(new int[1], 7870475619895710666L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = 7868945234297723732L;
         throw a(var5);
      }
   }

   public String ճ() {
      long var1 = a ^ 134794447436726L;
      long var10001 = 6851557808920931684L;
      var10001 = 6851289429566539315L;
      return this.Ԅ.toString();
   }

   public List<C_4948A1> Ћ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_5CF5D0.a J
      // 03: ldc2_w 27396387803918
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -603351724876455254
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull b9
      // 17: ldc2_w -599911741122645928
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 20: ldc2_w -603281188991398677
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokeinterface java/lang/CharSequence.isEmpty ()Z 1
      // 2b: ifne b8
      // 2e: goto 3e
      // 31: ldc2_w -603418582512303680
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: aload 0
      // 3f: ldc2_w -599236386443875214
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/C_5CF5D0.Ř Ljava/util/List;
      // 48: new org/rusherhack/client/C_4948A1
      // 4b: dup
      // 4c: aload 0
      // 4d: ldc2_w -599911741122645928
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: getfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 56: ldc2_w -599883522640089461
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5f: aload 0
      // 60: ldc2_w -599052429008123477
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: getfield org/rusherhack/client/C_5CF5D0.А Lnet/minecraft/class_5251;
      // 69: ifnonnull 96
      // 6c: goto 7c
      // 6f: ldc2_w -603418582512303680
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: checkcast net/minecraft/class_151
      // 78: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b: athrow
      // 7c: aload 0
      // 7d: ldc2_w -599332072988448356
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: getfield org/rusherhack/client/C_5CF5D0.Ɋ I
      // 86: goto a9
      // 89: ldc2_w -603418582512303680
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast net/minecraft/class_151
      // 92: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95: athrow
      // 96: aload 0
      // 97: ldc2_w -599052429008123477
      // 9a: lload 1
      // 9b: pop2
      // 9c: pop2
      // 9d: getfield org/rusherhack/client/C_5CF5D0.А Lnet/minecraft/class_5251;
      // a0: ldc2_w -599172101680881492
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: invokevirtual net/minecraft/class_5251.method_27716 ()I
      // a9: invokespecial org/rusherhack/client/C_4948A1.<init> (Ljava/lang/String;I)V
      // ac: ldc2_w -599792343253582940
      // af: lload 1
      // b0: pop2
      // b1: pop2
      // b2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // b7: pop
      // b8: aload 0
      // b9: ldc2_w -599236386443875214
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: getfield org/rusherhack/client/C_5CF5D0.Ř Ljava/util/List;
      // c2: areturn
   }

   public boolean accept(int param1, class_2583 param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_5CF5D0.a J
      // 003: ldc2_w 11027505425418
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 2
      // 00b: astore 0
      // 00c: astore 2
      // 00d: ldc2_w 5234418758489152942
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 017: iload 3
      // 018: i2c
      // 019: istore 1
      // 01a: astore 6
      // 01c: aload 0
      // 01d: ldc2_w 5236241270769532998
      // 020: lload 4
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual net/minecraft/class_2583.method_10973 ()Lnet/minecraft/class_5251;
      // 027: dup
      // 028: astore 0
      // 029: aload 2
      // 02a: ldc2_w 5236470377141466799
      // 02d: lload 4
      // 02f: pop2
      // 030: pop2
      // 031: getfield org/rusherhack/client/C_5CF5D0.А Lnet/minecraft/class_5251;
      // 034: if_acmpeq 11d
      // 037: aload 2
      // 038: aload 6
      // 03a: ifnull 112
      // 03d: goto 04e
      // 040: ldc2_w 5234356024143625924
      // 043: lload 4
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: ldc2_w 5235643053400772444
      // 051: lload 4
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 058: ldc2_w 5234489095451030511
      // 05b: lload 4
      // 05d: pop2
      // 05e: pop2
      // 05f: invokeinterface java/lang/CharSequence.isEmpty ()Z 1
      // 064: ifne 111
      // 067: goto 078
      // 06a: ldc2_w 5234356024143625924
      // 06d: lload 4
      // 06f: pop2
      // 070: pop2
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: aload 2
      // 079: ldc2_w 5236286977384092534
      // 07c: lload 4
      // 07e: pop2
      // 07f: pop2
      // 080: getfield org/rusherhack/client/C_5CF5D0.Ř Ljava/util/List;
      // 083: new org/rusherhack/client/C_4948A1
      // 086: dup
      // 087: aload 2
      // 088: ldc2_w 5235643053400772444
      // 08b: lload 4
      // 08d: pop2
      // 08e: pop2
      // 08f: getfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 092: ldc2_w 5235676392587317647
      // 095: lload 4
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 09c: aload 2
      // 09d: ldc2_w 5236470377141466799
      // 0a0: lload 4
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield org/rusherhack/client/C_5CF5D0.А Lnet/minecraft/class_5251;
      // 0a7: ifnonnull 0d7
      // 0aa: goto 0bb
      // 0ad: ldc2_w 5234356024143625924
      // 0b0: lload 4
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 2
      // 0bc: ldc2_w 5236186953056769688
      // 0bf: lload 4
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getfield org/rusherhack/client/C_5CF5D0.Ɋ I
      // 0c6: goto 0ec
      // 0c9: ldc2_w 5234356024143625924
      // 0cc: lload 4
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 2
      // 0d8: ldc2_w 5236470377141466799
      // 0db: lload 4
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield org/rusherhack/client/C_5CF5D0.А Lnet/minecraft/class_5251;
      // 0e2: ldc2_w 5236352422175121320
      // 0e5: lload 4
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual net/minecraft/class_5251.method_27716 ()I
      // 0ec: invokespecial org/rusherhack/client/C_4948A1.<init> (Ljava/lang/String;I)V
      // 0ef: ldc2_w 5235732429580485792
      // 0f2: lload 4
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fb: new java/lang/StringBuilder
      // 0fe: aload 2
      // 0ff: dup_x1
      // 100: dup
      // 101: pop2
      // 102: dup
      // 103: invokespecial java/lang/StringBuilder.<init> ()V
      // 106: ldc2_w 5235643053400772444
      // 109: lload 4
      // 10b: pop2
      // 10c: pop2
      // 10d: putfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 110: pop
      // 111: aload 2
      // 112: aload 0
      // 113: ldc2_w 5236470377141466799
      // 116: lload 4
      // 118: pop2
      // 119: pop2
      // 11a: putfield org/rusherhack/client/C_5CF5D0.А Lnet/minecraft/class_5251;
      // 11d: iload 3
      // 11e: aload 6
      // 120: ifnull 1fd
      // 123: lookupswitch 167 2 9 39 13 162
      // 13c: ldc2_w 5234356024143625924
      // 13f: lload 4
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: aload 2
      // 14b: bipush 0
      // 14c: ifne 14b
      // 14f: ldc2_w 5235643053400772444
      // 152: lload 4
      // 154: pop2
      // 155: pop2
      // 156: getfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 159: sipush 166
      // 15c: ldc2_w 733439874739732411
      // 15f: lload 4
      // 161: lxor
      // 162: pop2
      // 163: pop
      // 164: ldc "MXM"
      // 166: ldc2_w 5236066054556228177
      // 169: lload 4
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast java/lang/String
      // 170: ldc2_w 5236118738262179151
      // 173: lload 4
      // 175: pop2
      // 176: pop2
      // 177: checkcast java/lang/String
      // 17a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17d: aload 2
      // 17e: ldc2_w 5235978934116039384
      // 181: lload 4
      // 183: pop2
      // 184: pop2
      // 185: getfield org/rusherhack/client/C_5CF5D0.Ԅ Ljava/lang/StringBuilder;
      // 188: sipush 31201
      // 18b: ldc2_w 6647561773072320253
      // 18e: lload 4
      // 190: lxor
      // 191: pop2
      // 192: pop
      // 193: ldc "   "
      // 195: ldc2_w 5234586700758693530
      // 198: lload 4
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast java/lang/String
      // 19f: pop
      // 1a0: ldc "   "
      // 1a2: ldc2_w 5236118738262179151
      // 1a5: lload 4
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast java/lang/String
      // 1ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1af: pop2
      // 1b0: bipush 2
      // 1b1: bipush 3
      // 1b2: ixor
      // 1b3: dup
      // 1b4: dup
      // 1b5: pop2
      // 1b6: ireturn
      // 1b7: ldc2_w 5234356024143625924
      // 1ba: lload 4
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/C_5CF5D0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: bipush 1
      // 1c6: dup
      // 1c7: dup
      // 1c8: pop2
      // 1c9: ireturn
      // 1ca: aload 2
      // 1cb: ldc2_w 5235643053400772444
      // 1ce: lload 4
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: getfield org/rusherhack/client/C_5CF5D0.ҏ Ljava/lang/StringBuilder;
      // 1d5: iload 1
      // 1d6: ldc2_w 5236503049659435280
      // 1d9: lload 4
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 1e0: aload 2
      // 1e1: ldc2_w 5235978934116039384
      // 1e4: lload 4
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: getfield org/rusherhack/client/C_5CF5D0.Ԅ Ljava/lang/StringBuilder;
      // 1eb: iload 1
      // 1ec: ldc2_w 5236503049659435280
      // 1ef: lload 4
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 1f6: pop2
      // 1f7: bipush 2
      // 1f8: bipush 3
      // 1f9: ixor
      // 1fa: dup
      // 1fb: dup
      // 1fc: pop2
      // 1fd: ireturn
   }

   static {
      a();
      long var0 = a ^ 22957353860355L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "é\u000ffæ\u0091%iL\u007f2!³2ª¢\u0089\u0010\u0018\fS¦[\u0083\u0001®zLG\u001b Pð½";
      int var8 = "é\u000ffæ\u0091%iL\u007f2!³2ª¢\u0089\u0010\u0018\fS¦[\u0083\u0001®zLG\u001b Pð½".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14257;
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
            throw new RuntimeException("org/rusherhack/client/C_5CF5D0", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_5CF5D0" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 18;
               case 1 -> 31;
               case 2 -> 52;
               case 3 -> 34;
               case 4 -> 41;
               case 5 -> 25;
               case 6 -> 3;
               case 7 -> 63;
               case 8 -> 45;
               case 9 -> 15;
               case 10 -> 28;
               case 11 -> 54;
               case 12 -> 59;
               case 13 -> 60;
               case 14 -> 50;
               case 15 -> 23;
               case 16 -> 1;
               case 17 -> 49;
               case 18 -> 40;
               case 19 -> 29;
               case 20 -> 56;
               case 21 -> 58;
               case 22 -> 51;
               case 23 -> 11;
               case 24 -> 46;
               case 25 -> 47;
               case 26 -> 0;
               case 27 -> 55;
               case 28 -> 6;
               case 29 -> 43;
               case 30 -> 62;
               case 31 -> 37;
               case 32 -> 48;
               case 33 -> 24;
               case 34 -> 33;
               case 35 -> 30;
               case 36 -> 20;
               case 37 -> 32;
               case 38 -> 38;
               case 39 -> 35;
               case 40 -> 9;
               case 41 -> 61;
               case 42 -> 14;
               case 43 -> 26;
               case 44 -> 27;
               case 45 -> 39;
               case 46 -> 53;
               case 47 -> 10;
               case 48 -> 19;
               case 49 -> 44;
               case 50 -> 2;
               case 51 -> 12;
               case 52 -> 17;
               case 53 -> 57;
               case 54 -> 42;
               case 55 -> 16;
               case 56 -> 8;
               case 57 -> 7;
               case 58 -> 4;
               case 59 -> 36;
               case 60 -> 5;
               case 61 -> 21;
               case 62 -> 13;
               default -> 22;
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
      e[0] = "LgNRN/P}L\u000eT;@~\u0007\u001fP3F{]Rȫ";
      e[1] = "#&z]l$()k\u0012\u0011<;.b[\u0000= +hY0";
      e[2] = "h;SJ\u0003{t!Q\u0016\u0019od\"\u001a\u0007\u001e|bgG\u0001\u0005zn'SJ\"ks=]\n\u0016";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "N4\u0000\u0018\u0005jR.\u0002D\u001f~B-IU\u001bvD(\u0013\u0018ɬ";
      e[5] = "\u001ak";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "rm7@b\u0014rm \u001cn\u001bh& \u0002n\u000eoWv\\:L";
      e[8] = "z\u00152^?{z\u0015%\u00023t`^%\u001c3ag/wEc";
      e[9] = "\u0015D";
      e[10] = "\fW\u0015\u0003\u0013F\u0007X\u0004Ln^\u0014_\r\u0005";
      e[11] = "vuf$D}h}|k&ao`";
      e[12] = "\u0002-Y\u0014\u0006'\t\"H[g)\u0002)L\u0001";
      e[13] = "\u0012\u001cVtF\"\u000e\u0006T(\\6\u001e\u0005\u001f9[%\u0018@D.];\u000e@g?F$\u0014\u0001_";
      e[14] = int.class;
      f[14] = "java/lang/Integer";
      e[15] = "$:(fnO$:?:b@>q?$bU9\u0000n};\u0015";
      e[16] = char.class;
      f[16] = "java/lang/Character";
      e[17] = "w\u00003_<Pk\u001a1\u0003&D{\u0019z\u0012\"L}\u001c _/Uq\\!\u0005'Ik\\;\u0013$@{\u0006'_\u001dFj\u001d8\u001d,Dj";
      e[18] = "*K\u0010v2^{\u0018SMӕ3,MW<kQ.\u001b\u0019v";
      e[19] = ">tM\u0017\u0013y<\"\u0003]*g`\u0017O\u001cK}hL\f^HpcwJ\t\u0013f\u0007";
      e[20] = ">\f_\u0016\u0014;l\u0015GDl9m\u00126D\u0017-?B[\u0004\u0005hq~\f\u0011\u00066j\u0017\f\u0015\u0001a\u0001";
      e[21] = "\u0016G\u0013Ef\u0005J\u0010\u001e\u001f\\ά/\u0010\u0015O:\u001cF\u0010\u0011Hmw";
      e[22] = "E74\u0013\t\u0002\u001bp=\u0000{ӳ~7!@D\u0018\u001c64A\u0016dBjiF\u001a\tDf'\u0010{";
      e[23] = "Iwu\"\b\u0015\u0018$6\u0019դxOq2hQ\u001aM'|\"";
      e[24] = "@a:;\u001a=\u0000nj={oqa?9\u0010'J'hb\u0006CNfe0\u001fx\b1>&{";
      e[25] = "\u0018b:LZ\t\u001a4t\u0006c\u0002Y\")[\u000fk\u001eb&V\u0007PX5}@cR\u0019$5\u0004\u0001POj\u007f=";
      e[26] = "mZ\u0003wFC<\t@Lɤ.;]\u0001p\u001dQiU\u0003-";
      e[27] = "Lo\u0000T\u00001\u0014(GRo-Ho^Q\u0003\u001f\u001c+\u000f\tTH\u0018x\\ZP(\u0018}W\u0007o";
      e[28] = "@c\u0013rM-\u00110PIŽ@@/C+U+\u00126[y";
      e[29] = "2N<lJ;2K71u>bY>g\u0019\f5\u001aa9K[f\u001ce<N$4\u0014gau";
      e[30] = "\"q\u0002\u0001\u0006\u0010s\"A:Ѿ} $YVY\u001d !R\u000b";
      e[31] = "</P\u001dFZ>y\u001eW\u007fQ}oC\n\u00138ovO\u001c\u0016Vj-\u0010\u0007\u007f\u0001=i_U\u001d\u0003k'\u0015l";
      e[32] = "z\f\u00046^W+_G\rW:x@D6\u000e\u0002,_Vp>\u00077K\u0006=\u0006S(Y@\r";
      e[33] = "\u0004\u001cOa\u0006:Z[Frtɝ?\u001cZ2K ]\u001dO3\u0019\\";
      e[34] = "h\u000etS\\PjX:\u0019eS*{oZ\u0019CQ\foH\u0003Y8\fkOT2";
      e[35] = "\u000eS\u001c\f]L\u001d_\u0011\u0011g\re\u0005\u0019\b\fE^CNS\u001a!Z\u0002C\u0001\u0003\u001a\u001cU\u0018\u0017g";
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
               var12 = b(893834983304961L, 0L);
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
               var23 = b(893834983304961L, 0L);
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
               var23 = b(893834983304961L, 0L);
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
         if (var8 != 'G' && var8 != 'D' && var8 != 'C' && var8 != 'N') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("org/rusherhack/client/C_5CF5D0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
