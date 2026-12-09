package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.bind.BindManagerBase;

public final class Module_03F45A extends ToggleableModule {
   private static final Map e = new HashMap(13);

   public Module_03F45A() {
      int var10001 = 3 >> 1;
      super(
         WindowContentHandlerBase.$("9$\n \t"),
         BindManagerBase.$(
            "(*\u00145[0\u000e1\u0013'\t*\u001a!\u0010b\u0018#\u000b'\bb\u0014,[-\u000f*\u001e0[0\u000e1\u0013'\t*\u001a!\u0010b\u000b.\u001a;\u001e0\b"
         ),
         ModuleCategory.CLIENT
      );
      boolean var10003 = true;
      ToggleableModule.setToggled((var10001 != 0));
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
