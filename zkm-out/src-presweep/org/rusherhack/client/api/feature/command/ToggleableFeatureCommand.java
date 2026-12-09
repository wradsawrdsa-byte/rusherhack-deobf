package org.rusherhack.client.api.feature.command;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IToggleable;

public class ToggleableFeatureCommand extends FeatureCommand {
   private static final Map l = new HashMap(13);

   @CommandExecutor
   private String C_0299() {
      String var3 = Command.Ӌ();
      IFeatureConfigurable var6;
      if ((var6 = FeatureCommand.getFeature()) instanceof IToggleable) {
         IToggleable var5 = (IToggleable)var6;
         IToggleable.toggle();
         INamed.getName();
         return "Toggled " + var5 + " to " + IToggleable.isToggled();
      } else {
         return "Feature " + INamed.getName() + " is not toggleable";
      }
   }

   public ToggleableFeatureCommand(IFeatureConfigurable var1) {
      IFeatureConfigurable var2 = var1;
      ToggleableFeatureCommand var3 = this;
      this(var2);
   }

   private static String c(byte[] var0) {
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
