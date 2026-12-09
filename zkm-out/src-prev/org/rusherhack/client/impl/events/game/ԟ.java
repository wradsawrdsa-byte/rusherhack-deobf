package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.rusherhack.core.command.argument.StringCapture;

public final class ԟ extends ì {
   private final class_2680 ʙ;
   private final class_1750 Ο;

   public class_1750 Ǽ() {
      return this.Ο;
   }

   @Override
   public void setCancelled(boolean var1) {
      throw new UnsupportedOperationException(StringCapture.$("\u0001 ;o6*;o&\"?#*\"*!;*+"));
   }

   public ԟ(class_1750 var1, class_2680 var2) {
      class_1750 var6 = var1;
      ԟ var7 = this;
      ì.j();
      this(var6.method_8037(), var6.method_8038());
      var7.Ο = var6;
      var7.ʙ = var2;
   }

   public class_2680 ո() {
      return this.ʙ;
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
