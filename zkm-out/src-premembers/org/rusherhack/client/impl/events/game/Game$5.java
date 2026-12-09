package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.rusherhack.core.command.argument.StringCapture;

public final class Game$5 extends EventCancellableImpl19 {
   private final class_2680 C_0299;
   private final class_1750 Render$20;

   public class_1750 EventCancellableImpl20() {
      return this.Render$20;
   }

   @Override
   public void setCancelled(boolean var1) {
      throw new UnsupportedOperationException(StringCapture.$("\u0001 ;o6*;o&\"?#*\"*!;*+"));
   }

   public Game$5(class_1750 var1, class_2680 var2) {
      class_1750 var6 = var1;
      Game$5 var7 = this;
      EventCancellableImpl19.j();
      this(var6.method_8037(), var6.method_8038());
      var7.Render$20 = var6;
      var7.C_0299 = var2;
   }

   public class_2680 C_0578() {
      return this.C_0299;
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
