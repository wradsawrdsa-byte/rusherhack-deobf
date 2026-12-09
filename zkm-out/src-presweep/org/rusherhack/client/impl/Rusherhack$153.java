package org.rusherhack.client.impl;

import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$153 extends Rusherhack$6 {
   public Rusherhack$153(Rusherhack$2 var1, String var2) {
      String var3 = var2;
      Rusherhack$153 var4 = this;
      this(var3);
   }

   @Override
   public String Rusherhack$6() {
      Setting[] var3 = Rusherhack$6.ʋ();
      return Globals.mc.field_1724 == null ? BlockReference.$(";9\u00059\u0001 \u0000") : String.valueOf((int)class_746.method_6032());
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
