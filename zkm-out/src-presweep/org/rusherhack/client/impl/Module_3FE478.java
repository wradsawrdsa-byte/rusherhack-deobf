package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerInput;

public final class Module_3FE478 extends ToggleableModule {
   public static Module_3FE478 Ѝ;
   private static final Map e = new HashMap(13);

   public Module_3FE478() {
      int var10002 = 5 >> 3;
      super(
         org.rusherhack.client.impl.render.RenderImpl3.Ǥ("e7G,T4r-\\"),
         PlayerInput.$(
            "|\u0019Q\u001aJ\u0006\u001d\fR\u0000\u001d\u0001RUR\u0005X\u001b\u001d\u0012H\u001cNUQ\u001cV\u0010\u001d\u0016U\u0014IUJ\u001dT\u0019XUT\u001b\u001d\u0014\u001d\u0005R\u0007I\u0014Q"
         ),
         ModuleCategory.MISC
      );
      boolean var10004 = true;
      Module.setDrawn((var10002 != 0));
      Ѝ = this;
   }

   private static String a(byte[] var0) {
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
