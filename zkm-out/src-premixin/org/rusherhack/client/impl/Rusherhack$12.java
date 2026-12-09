package org.rusherhack.client.impl;

import net.minecraft.network.chat.Component;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$12 extends Rusherhack$6 {
   @Override
   public String Rusherhack$6() {
      Setting[] var3 = Rusherhack$6.member_028B();
      if (Globals.mc.player == null) {
         return PlayerInput.$("h\u001bV\u001bR\u0002S");
      }

      LocalPlayer.getName();
      return Component.getString();
   }

   public Rusherhack$12(Rusherhack$2 var1, String var2) {
      String var3 = var2;
      Rusherhack$12 var4 = this;
      this(var3);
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
