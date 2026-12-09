package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;

public final class Ӎ extends Ǔ {
   private static final Map d = new HashMap(13);

   public Ӎ(String var1) {
      String var2 = var1;
      Ӎ var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(Ω.U("To\u001c0\t~Vv\brOqC|T~@kUzTiO|Cl\b|Ir\t"), Έ.p("\b\u001d\u0016"), new ǯ(var2));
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
