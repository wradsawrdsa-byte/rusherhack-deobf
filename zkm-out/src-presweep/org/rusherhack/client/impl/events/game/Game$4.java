package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import org.rusherhack.core.utils.Timer;

public final class Game$4 extends EventCancellableImpl19 {
   @Override
   public void setCancelled(boolean var1) {
      throw new UnsupportedOperationException(Timer.$("v%LjA/LjQ'H&]']$L/\\"));
   }

   public Game$4(class_2338 var1) {
      class_2338 var2 = var1;
      Game$4 var3 = this;
      this(var2, null);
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
