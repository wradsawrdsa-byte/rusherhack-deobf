package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.command.manager.ICommandManager;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.ValidationException;

public final class o extends Command {
   private static final Map g = new HashMap(13);

   @CommandExecutor
   @CommandExecutor$Argument("command")
   public void Ԣ(StringCapture var1) {
      String var4 = Rusherhack$130.ɖ();
      if (Globals.mc.field_1687 != null && Globals.mc.field_1724 != null) {
         BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
         IBaritone.getCommandManager();
         ICommandManager.execute(StringCapture.string());
      } else {
         throw new ValidationException(RenderContext.$("\u001ce0*(\u007f6~eh *,dhm$g *1ee\u007f6oe~-c6*&e(g$d!$"));
      }
   }

   public o() {
      int var10001 = 2 ^ 3;
      super(RusherhackImpl31.p("(#8+>-$'"), RenderContext.$("\u0006e(g$d!*2x$z5o7*#e7*'k7c1e+o"));
      int var10003 = 1;
      String[] var1 = new String[var10001];
      var10003 = true;
      var10003 = 3 ^ 3;
      boolean var10005 = true;
      var1[var10003] = RusherhackImpl31.p(" ");
      AbstractCommand.addAliases(var1);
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
