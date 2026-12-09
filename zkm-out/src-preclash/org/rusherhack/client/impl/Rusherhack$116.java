package org.rusherhack.client.impl;

import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$116 extends Rusherhack$6 {
   public Rusherhack$116(Rusherhack$2 var1, String var2) {
      String var3 = var2;
      Rusherhack$116 var4 = this;
      var4.method_0181 = var1;
      this(var3);
   }

   @Override
   public String Rusherhack$6() {
      Setting[] var3 = Rusherhack$6.member_028B();
      boolean var10003 = true;
      return this.method_0181.member_0278 == -1 ? DispatchException.$("?(\u0001(\u00051\u0004") : String.valueOf(this.method_0181.member_0278);
   }

   private static String keyCodec(byte[] var0) {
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
