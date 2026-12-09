package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;

public final class shutdownCommand extends Command {
   private static final Map g = new HashMap(13);

   @CommandExecutor
   public String RusherhackImpl39() {
      class_310.method_1592();
      return BindManagerBase.$("\u0011\u000f-\u000b2\u0012,\u001c");
   }

   public shutdownCommand() {
      super(DrawMode.$("woqs`hsi"), BindManagerBase.$("(6\u00142[6\u0013'[!\u0017+\u001e,\u000f"));
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 2 & 5;
      int var10005 = 1;
      var10001[var10003] = DrawMode.$("wskw");
      var10005 = 4 ^ 5;
      var10001[4 ^ 5] = BindManagerBase.$("\u001e,\u001f");
      boolean var4 = true;
      var10001[2] = DrawMode.$("a\u007fms");
      AbstractCommand.addAliases(var10001);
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
