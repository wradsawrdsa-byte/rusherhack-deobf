package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.utils.Version;

public final class C_0239 extends Ǔ {
   private static final Map d = new HashMap(13);

   public C_0239(String var1) {
      String var2 = var1;
      C_0239 var3 = this;
      this(Version.$("\u0010\u0019\f\u001dBBW\f\r\u0019\u0010C\u0000\u000f\u0017\u0015\u0014\u0004\u000e\bV\u000e\u0017\u0000"), RusherhackImpl38.U("lHr"), new Rusherhack$92(var2));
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
