package org.rusherhack.client.impl;

import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.setting.Setting;

public final class ɫ extends ъ {
   private ð ȍ;

   @Override
   public void ц() {
      label21: {
         ɫ var5 = this;
         Ѩ.l();
         ð var10002 = var5.ȍ;
         PanelBase.setVisible(PanelBase.isHidden());
         ð var3 = var10002;
         org.rusherhack.client.џ.Է();
         PanelHandlerBase var4;
         PanelHandlerBase var10004 = var4 = Ҡ.getClickGuiHandler();
         if (var3 != null) {
            if (!(var10004 instanceof Î)) {
               break label21;
            }

            var10004 = var4;
         }

         Î var8 = (Î)var10004;
         PanelHandlerBase.moveElementToTop(var5.ȍ);
      }

      int var10010 = 4 ^ 5;
      ð.ǆ(true ^ true);
      class_310.method_22683();
      float var9 = class_1041.method_4506() / 1080.0F;
      class_310.method_22683();
      double var6 = class_1041.method_4489() / (2.0F * var9);
      ElementBase.setX(var6 / 2.0);
      ElementBase.setY(20.0);
      if (Setting.ԉ()) {
         Ѩ.ơ(new int[4]);
      }
   }

   @Override
   public String ɤ() {
      return PanelBase.getDisplayName();
   }

   public ɫ(ʎ var1, ð var2) {
      ð var11 = var2;
      ɫ var12 = this;
      this(var1);
      Object var9 = null;
      var12.ȍ = (ð)var9;
      ð var10 = var11;
      var12.ȍ = var10;
   }

   @Override
   public boolean ϕ() {
      int[] var3 = Ѩ.l();
      if (!PanelBase.isHidden()) {
         int var4 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
