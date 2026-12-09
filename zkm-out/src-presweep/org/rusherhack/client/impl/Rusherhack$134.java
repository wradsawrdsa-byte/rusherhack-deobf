package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;

public final class Rusherhack$134 extends C_0478 {
   @SerializedName("SandboxId")
   private final String â;
   @SerializedName("UserTokens")
   private final String[] Ȧ;

   public Rusherhack$134(String var1) {
      String var2 = var1;
      Rusherhack$134 var3 = this;
      int var10001 = 5 >> 2;
      super();
      int var10003 = 1;
      String[] var4 = new String[var10001];
      var10003 = true;
      var10003 = 5 >> 3;
      boolean var10005 = true;
      var4[var10003] = var2;
      var3.Ȧ = var4;
      var3.â = "RETAIL";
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
