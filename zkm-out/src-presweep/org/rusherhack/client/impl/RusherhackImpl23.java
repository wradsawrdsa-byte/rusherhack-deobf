package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.exceptions.CommandException;

public final class RusherhackImpl23 extends C_0515 {
   private static final Map m = new HashMap(13);

   public RusherhackImpl23(PanelBase<?> var1, Module var2) {
      int var5 = BindSetting$2.ʲ();
      Module var6 = var2;
      RusherhackImpl23 var8 = this;
      Module var9 = var6;
      this(var1, var6);
      if (var5 == 0) {
         if (!(var6 instanceof ToggleableModule)) {
            return;
         }

         var9 = var6;
      }

      ToggleableModule var7 = (ToggleableModule)var9;
      PanelItemBase.addSubItem(
         new RusherhackImpl53(
            var1,
            var8,
            new BindSetting$2(
               var8,
               CommandException.$("x{Tv"),
               BindManagerBase.$("0'\u0002 \u0012,\u001fb\u000f-[6\u0014%\u001c.\u001eb\u000f*\u00121[/\u0014&\u000e.\u001e"),
               NullKey.INSTANCE,
               var7
            )
         )
      );
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
