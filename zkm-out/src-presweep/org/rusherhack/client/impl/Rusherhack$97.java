package org.rusherhack.client.impl;

import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$97 extends RusherhackImpl36 {
   private C_00F0 C_020D;

   @Override
   public void Module_CC334E() {
      label21: {
         Rusherhack$97 var5 = this;
         Ѩ.l();
         C_00F0 var10002 = var5.C_020D;
         PanelBase.setVisible(PanelBase.isHidden());
         C_00F0 var3 = var10002;
         org.rusherhack.client.RusherhackImpl49.Է();
         PanelHandlerBase var4;
         PanelHandlerBase var10004 = var4 = C_04A0.getClickGuiHandler();
         if (var3 != null) {
            if (!(var10004 instanceof RusherhackImpl32)) {
               break label21;
            }

            var10004 = var4;
         }

         RusherhackImpl32 var8 = (RusherhackImpl32)var10004;
         PanelHandlerBase.moveElementToTop(var5.C_020D);
      }

      int var10010 = 4 ^ 5;
      C_00F0.Module_C30314(true ^ true);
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
   public String GlobalsImpl15() {
      return PanelBase.getDisplayName();
   }

   public Rusherhack$97(RusherhackImpl55 var1, C_00F0 var2) {
      C_00F0 var11 = var2;
      Rusherhack$97 var12 = this;
      this(var1);
      Object var9 = null;
      var12.C_020D = (C_00F0)var9;
      C_00F0 var10 = var11;
      var12.C_020D = var10;
   }

   @Override
   public boolean Rusherhack() {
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
