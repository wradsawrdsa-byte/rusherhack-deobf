package org.rusherhack.client.impl;

import net.minecraft.class_1702;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$67 extends Rusherhack$6 {
   @Override
   public String Rusherhack$6() {
      Setting[] var3 = Rusherhack$6.ʋ();
      if (Globals.mc.field_1724 == null) {
         return Scrollbar.$("i W S9R");
      }

      class_746.method_7344();
      return String.valueOf(class_1702.method_7589());
   }

   public Rusherhack$67(Rusherhack$2 var1, String var2) {
      String var3 = var2;
      Rusherhack$67 var4 = this;
      this(var3);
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
