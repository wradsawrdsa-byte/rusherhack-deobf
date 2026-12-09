package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.panel.PanelHandlerBase;

public final class C_0466 extends C_00F0 {
   public C_0466(Ѷ var1, PanelHandlerBase var2, String var3) {
      String var4 = var3;
      C_0466 var5 = this;
      var5.Game$4 = var1;
      this(var2, var4);
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      int var7 = Ҋ.Rusherhack$13();
      if (this.Game$4.Render$18.C_02B3 == this && super.isHovered(var1, var3)) {
         int var8 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }
}
