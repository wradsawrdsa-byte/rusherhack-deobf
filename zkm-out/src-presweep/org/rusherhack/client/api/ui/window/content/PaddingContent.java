package org.rusherhack.client.api.ui.window.content;

import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.WindowView;

public final class PaddingContent extends WindowContent {
   private final double Module_406737;
   private final double ҷ;

   @Override
   public double getWidth() {
      return this.Module_406737;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   @Override
   public double getHeight() {
      return this.ҷ;
   }

   public PaddingContent(Window var1, double var2, double var4) {
      Window var6 = var1;
      PaddingContent var7 = this;
      this(var6);
      var7.Module_406737 = var2;
      var7.ҷ = var4;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }
}
