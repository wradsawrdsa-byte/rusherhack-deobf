package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.annotations.CommandExecutor;

public final class ModuleCommand$3 extends ModuleCommand {
   public ModuleCommand$3(Module_653C6C var1, IModule var2) {
      IModule var3 = var2;
      ModuleCommand$3 var4 = this;
      var4.C_03BB = var1;
      this(var3);
   }

   @CommandExecutor(subCommand = "reset")
   private String RusherhackImpl10() {
      String var10000 = ":$\u001b$\u001ca+-\u0001\"\u0003\u0006=\b";
      Module_653C6C var10001 = this.C_03BB;
      Module_653C6C.reset();
      return PlayerMessage.$((String)var10001);
   }

   private static String d(byte[] var0) {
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
