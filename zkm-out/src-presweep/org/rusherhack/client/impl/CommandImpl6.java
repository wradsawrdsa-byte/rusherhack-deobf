package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;

public final class CommandImpl6 extends Command {
   private static final long b = 93994924090178L;
   private static final Map g = new HashMap(13);

   @CommandExecutor
   @CommandExecutor$Argument("value")
   public String Renderer3DImpl(double var1) {
      long var3 = b ^ 100772728234359L;
      String var5 = oeaCommand.ʇ();
      if (Globals.mc.field_1687 != null && Globals.mc.field_1724 != null) {
         class_746.method_36457((float)var1);
         int var10001 = 22610;
         long var10002 = 720924085842740677L ^ var3;
         String var11 = CommandUtils.$("\u001eD9\u00014N8SmQ$U.ImU\"\u0001hR");
         int var10004 = 3 >> 1;
         Object[] var12 = new Object[3 >> 1];
         int var13 = 1;
         var13 = 2 & 5;
         boolean var10006 = true;
         var12[var13] = var1;
         Object[] var10 = var12;
         return String.format(var11, var10);
      } else {
         throw new ValidationException(
            org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
               ",w\u00008\u0018m\u0006lUz\u00108\u001cvX\u007f\u0014u\u00108\u0001wUm\u0006}Ul\u001dq\u00068\u0016w\u0018u\u0014v\u00116"
            )
         );
      }
   }

   public CommandImpl6() {
      super(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("h\u001cl\u0016p"), CommandUtils.$("b%@#F(\u00014N8SmQ$U.I"));
   }

   private static String b(byte[] var0) {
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
