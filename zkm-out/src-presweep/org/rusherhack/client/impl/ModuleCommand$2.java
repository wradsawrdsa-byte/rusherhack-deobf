package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class ModuleCommand$2 extends ModuleCommand {
   private static final Map o = new HashMap(13);

   @CommandExecutor(subCommand = {"coordinates", "coords", "position"})
   @CommandExecutor$Argument({"x", "y", "z"})
   public String C_0201(double var1, double var3, double var5) {
      return EnumSetting$2(var1, var5);
   }

   @CommandExecutor(subCommand = {"coordinates", "coords", "position"})
   @CommandExecutor$Argument({"x", "z"})
   public String EnumSetting$2(double var1, double var3) {
      double var15;
      double var10000 = var15 = var1;
      this.Ԣ.Module_F69270 = var15;
      double var17 = var3;
      this.Ԣ.a = var17;
      double var7 = var3;
      double var9 = var10000;
      return "Coordinates set to " + var9 + ", " + var7;
   }

   public ModuleCommand$2(Module_20654F var1, IModule var2) {
      IModule var3 = var2;
      ModuleCommand$2 var4 = this;
      var4.Ԣ = var1;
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
