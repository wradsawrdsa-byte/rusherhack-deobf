package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Version;

public final class drawnCommand extends Command {
   private static final Map g = new HashMap(13);

   public drawnCommand() {
      super(
         Version.$("\t\n\f\u000f\u0003"),
         Animation.$("6r\u0005z\u000exBk\u000bn\u000b\u007f\u000bq\u000bi\u001b=\r{B|Bp\ry\u0017q\u0007=\u000bsBi\nxB[\u0007|\u0016h\u0010x.t\u0011i")
      );
   }

   @CommandExecutor
   @CommandExecutor$Argument("module")
   public String C_04EB(Module var1) {
      String var4 = Rusherhack$130.ɖ();
      Module var5 = var1;
      int var10002;
      if (!Module.isDrawn()) {
         var10002 = 3 >> 1;
         int var10004 = 3 >> 1;
      } else {
         var10002 = 0;
         boolean var6 = true;
      }

      Module.setDrawn((var10002 != 0));
      Module.getName();
      int var10005;
      if (!Module.isDrawn()) {
         var10005 = 4 ^ 5;
         int var10007 = 4 ^ 5;
      } else {
         var10005 = 0;
         boolean var7 = true;
      }

      return "Set visibility of " + var5 + " to " + var10005;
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
