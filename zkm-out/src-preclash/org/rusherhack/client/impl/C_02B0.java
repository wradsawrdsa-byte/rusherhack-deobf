package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.core.command.CommandUtils;

public enum C_02B0 {
   JITTER,
   SIDEWAYS,
   CUSTOM,
   SPIN,
   OFF,
   REVERSE;

   private static final long a = 108427286300543L;
   private static final long b;

   private static C_02B0[] Rusherhack$145() {
      int var10000 = (int)b;
      int var10002 = 1;
      C_02B0[] var0 = new C_02B0[var10000];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var0[var10002] = REVERSE;
      var10004 = 5 >> 2;
      var0[5 >> 2] = CUSTOM;
      boolean var4 = true;
      var0[2] = SPIN;
      var4 = true;
      var0[3] = JITTER;
      var4 = true;
      var0[4] = SIDEWAYS;
      var4 = true;
      var0[5] = OFF;
      return var0;
   }

   C_02B0() {
      int var3 = var2;
      C_02B0 var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 88153146769460L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4701931580342764436L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      b = var16;
      String var17 = CommandUtils.$("s\bw\bs\u001ed");
      int var23 = 3 >> 2;
      int var10005 = 1;
      REVERSE = new C_02B0();
      String var18 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("6M&L:U");
      var10005 = 4 ^ 5;
      CUSTOM = new C_02B0();
      String var19 = CommandUtils.$("\u001eq\u0004o");
      boolean var25 = true;
      SPIN = new C_02B0();
      String var20 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("?Q!L0J");
      var25 = true;
      JITTER = new C_02B0();
      String var21 = CommandUtils.$("\u001eh\td\u001a`\u0014r");
      var25 = true;
      SIDEWAYS = new C_02B0();
      String var22 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("W3^");
      var25 = true;
      OFF = new C_02B0();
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
