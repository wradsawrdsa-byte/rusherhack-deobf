package org.rusherhack.client.impl;

import java.util.HashMap;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.setting.Setting;

public final class ɔ extends ð {
   @Override
   public void render(RenderContext var1, double var2, double var4) {
      ɔ var9 = this;
      Ҋ.ж();
      HashMap var10001 = var9.ž.ơ;
      ð var10 = (ð)HashMap.get(ModuleCategory.CLIENT);
      HashMap var8 = var10001;
      if (var8 == false) {
         Boolean var10002 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue() && (var8 != false || !PanelBase.isHidden())) {
            ElementBase.setX(ElementBase.getX());
            ElementBase.getY();
            ElementBase.setY(var10 + ð.getHeight() + 3.0);
         }

         var9.render(var1, var2, var4);
      }
   }

   public ɔ(Î var1, Î var2) {
      Î var3 = var2;
      ɔ var4 = this;
      var4.ž = var1;
      this(var3, Animation.$("'e\u0016x\u0010s\u0003q"));
   }

   private static class_151 e(class_151 var0) {
      return var0;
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
