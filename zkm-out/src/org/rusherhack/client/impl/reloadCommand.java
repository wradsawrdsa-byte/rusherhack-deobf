package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.CommandException;

public final class reloadCommand extends Command {
   private static final Map g = new HashMap(13);

   public reloadCommand() {
      super(WindowViewHandlerBase.$("k\fu\u0006x\r"), CommandException.$("hwV}[vI2hgIz_`rsYy"));
   }

   @CommandExecutor
   private void member_0580() {
      String var3 = Rusherhack$130.member_0256();
      if (var3 != null) {
         if (Globals.mc.screen instanceof GlobalsImpl8) {
            Screen.onClose();
         }

         RusherHackAPI.schedule(org.rusherhack.client.RusherhackImpl49::RenderImpl8);
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
