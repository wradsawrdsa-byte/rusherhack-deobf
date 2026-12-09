package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_156;
import net.minecraft.class_156.class_158;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;

public final class namemcCommand extends Command {
   private static int Ũ;
   private static final Map g = new HashMap(13);

   public namemcCommand() {
      BlockListSetting$4();
      super(
         DrawMode.$("jfibid"),
         CommandProcessingSink.$(
            ">9\u0014'\u0002i\u00049Q(Q'\u0010$\u0014$\u0012i\u0006 \u001f-\u001e>Q>\u0018=\u0019i\u0005!\u0014i\u0001;\u001e?\u0018-\u0014-Q'\u0010$\u0014"
         )
      );
      int var10004 = 1;
      String[] var10002 = new String[4];
      var10004 = true;
      var10004 = 3 >> 2;
      int var10006 = 1;
      var10002[var10004] = DrawMode.$("jfib");
      var10006 = 2 ^ 3;
      var10002[2 ^ 3] = CommandProcessingSink.$("\u001f$\u0012");
      boolean var7 = true;
      var10002[2] = DrawMode.$("iejat");
      var7 = true;
      var10002[3] = CommandProcessingSink.$("&\u001d-\u001f(\u001c,\u0002");
      AbstractCommand.addAliases(var10002);
      namemcCommand var3 = this;
      if (var3 == false) {
         Setting.Ǭ(false);
      }
   }

   @CommandExecutor
   @CommandExecutor$Argument("player")
   public String Ɓ(PlayerReference var1) {
      class_156.method_668();
      class_158.method_670("https://namemc.com/profile/" + PlayerReference.name());
      return DrawMode.$("Kwaiac$evhstau");
   }

   public static void NamedImpl2(int var0) {
      Ũ = var0;
   }

   public static int М() {
      return Ũ;
   }

   public static int BlockListSetting$4() {
      int var0 = М();
      return var0 == 0 ? 118 : 0;
   }

   static {
      NamedImpl2(0);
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
