package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_634;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.utils.Version;

public final class disconnectCommand extends Command {
   private static final Map g = new HashMap(13);

   @CommandExecutor
   public String Ǚ() {
      int var3 = namemcCommand.BlockListSetting$4();
      if (Globals.mc.field_1687 != null && Globals.mc.field_1724 != null) {
         class_634.method_48296();
         class_2535.method_10747(class_2561.method_43470(InputBuilder.$("o[AZ\\LFAUJ_t\u0014m]ZWFZGQJ@\tAY[G\u0014[QXALG]\u0014_]H\u0014J[DYHZM")));
         return null;
      } else {
         throw new ValidationException(
            Version.$(
               "!\u0002\rM\u0015\u0018\u000b\u0019X\u000f\u001dM\u0011\u0003U\n\u0019\u0000\u001dM\f\u0002X\u0018\u000b\bX\u0019\u0010\u0004\u000bM\u001b\u0002\u0015\u0000\u0019\u0003\u001cC"
            )
         );
      }
   }

   public disconnectCommand() {
      namemcCommand.М();
      super(
         InputBuilder.$("P@GJ[GZLW]"),
         Version.$(
            ")\u0011\u001e\u001b\u0002\u0016\u0003\u001d\u000e\fM\u001e\u001f\u0017\u0000X\u0014\u0017\u0018\nM\u001b\u0018\n\u001f\u001d\u0003\fM\u001f\f\u0015\bX\u001e\u001d\u001e\u000b\u0004\u0017\u0003"
         )
      );
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = true;
      var10004 = 3 ^ 3;
      int var10006 = 1;
      var10002[var10004] = InputBuilder.$("PJ");
      var10006 = 4 ^ 5;
      var10002[4 ^ 5] = Version.$("\t\u0018\u0011\u0019");
      boolean var4 = true;
      var10002[2] = InputBuilder.$("EQHBL");
      AbstractCommand.addAliases(var10002);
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
