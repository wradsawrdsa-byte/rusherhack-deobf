package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.argument.StringCapture;

public final class ʩ extends ModuleCommand {
   @Override
   public boolean isHidden() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @CommandExecutor(subCommand = "reload")
   public String Ϫ() {
      String var10000 = "\u001d*# .+*+o<?.\"\"*=o)&#*";
      ȩ var10002 = this.ͻ;
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      ȩ.ɮ((var10003 != 0));
      var10002 = ((ʩ)var10002).ͻ;
      ȩ.Γ();
      return StringCapture.$((String)var10002);
   }

   public ʩ(ȩ var1, IModule var2) {
      IModule var3 = var2;
      ʩ var4 = this;
      var4.ͻ = var1;
      this(var3);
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
