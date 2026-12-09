package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.ui.ElementBase;

public enum C_01B2 {
   OUT_OF_RANGE,
   EMPTY_WHITELIST,
   NO_PROFESSION,
   EMPTY_TRADE_LIST,
   ALREADY_CHECKED,
   EMPTY_TRADE_MAP;

   private static final long a = 95348748034680L;
   private static final long b;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 139495084684244L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4405164404273943378L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      b = var16;
      String var17 = EnchantReference.$("\u0003}\u0010t\u0003u\u001bn\u0001y\u0007r\tt\u0006");
      int var23 = 3 ^ 3;
      int var10005 = 1;
      ALREADY_CHECKED = new C_01B2();
      String var18 = ElementBase.$("Z\nK\u0015F\nR\u0000G\u0016]\nZ");
      var10005 = 5 >> 2;
      NO_PROFESSION = new C_01B2();
      String var19 = EnchantReference.$("~\u0017e\u001d~\u0004n\u0010p\fv\u0007");
      boolean var25 = true;
      OUT_OF_RANGE = new C_01B2();
      String var20 = ElementBase.$("Q\bD\u0011M\u001a@\u0017U\u0001Q\u001aY\u0004D");
      var25 = true;
      EMPTY_TRADE_MAP = new C_01B2();
      String var21 = EnchantReference.$("t\u000fa\u0016h\u001de\u0010p\u0006t\u001d}\u000bb\u0016");
      var25 = true;
      EMPTY_TRADE_LIST = new C_01B2();
      String var22 = ElementBase.$("Q\bD\u0011M\u001aC\r]\u0011Q\t]\u0016@");
      var25 = true;
      EMPTY_WHITELIST = new C_01B2();
   }

   private static C_01B2[] GlobalsImpl15() {
      int var10000 = (int)b;
      int var10002 = 1;
      C_01B2[] var0 = new C_01B2[var10000];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var0[var10002] = ALREADY_CHECKED;
      var10004 = 3 & 5;
      var0[3 & 5] = NO_PROFESSION;
      boolean var4 = true;
      var0[2] = OUT_OF_RANGE;
      var4 = true;
      var0[3] = EMPTY_TRADE_MAP;
      var4 = true;
      var0[4] = EMPTY_TRADE_LIST;
      var4 = true;
      var0[5] = EMPTY_WHITELIST;
      return var0;
   }

   C_01B2() {
      int var3 = var2;
      C_01B2 var4 = this;
      this(var1, var3);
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
