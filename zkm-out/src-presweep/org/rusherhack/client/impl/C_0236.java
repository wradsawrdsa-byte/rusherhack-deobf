package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.Timer;

public enum C_0236 {
   DOWN,
   STUTTER,
   UP,
   REVERSE,
   CUSTOM,
   OFF;

   private static final long a = 6094216361646L;
   private static final long b;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 90646780642003L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6480830797239959788L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      b = var16;
      String var17 = Animation.$("!H1I-P");
      int var23 = 3 ^ 3;
      int var10005 = 1;
      CUSTOM = new C_0236();
      String var18 = Timer.$("j\u000fn\u000fj\u0019}");
      var10005 = 2 ^ 3;
      REVERSE = new C_0236();
      String var19 = Animation.$("&R5S");
      boolean var25 = true;
      DOWN = new C_0236();
      String var20 = Timer.$("\u001fh");
      var25 = true;
      UP = new C_0236();
      String var21 = Animation.$("N6H6I'O");
      var25 = true;
      STUTTER = new C_0236();
      String var22 = Timer.$("w\f~");
      var25 = true;
      OFF = new C_0236();
   }

   C_0236() {
      int var3 = var2;
      C_0236 var4 = this;
      this(var1, var3);
   }

   private static C_0236[] ϴ() {
      int var10000 = (int)b;
      int var10002 = 1;
      C_0236[] var0 = new C_0236[var10000];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var0[var10002] = CUSTOM;
      var10004 = 2 ^ 3;
      var0[2 ^ 3] = REVERSE;
      boolean var4 = true;
      var0[2] = DOWN;
      var4 = true;
      var0[3] = UP;
      var4 = true;
      var0[4] = STUTTER;
      var4 = true;
      var0[5] = OFF;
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
