package org.rusherhack.client.api.ui.window.content.component;

import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public class ParagraphComponent extends TextComponent {
   public double heightCache;
   public int color;
   public double lineSpacing;
   public WindowView parent;

   public void setLineSpacing(double var1) {
      double var9 = var1;
      this.lineSpacing = var9;
   }

   public void setColor(int var1) {
      int var9 = var1;
      ParagraphComponent var10 = this;
      int var8 = var9;
      var10.color = var8;
   }

   @Override
   public double getHeight() {
      return this.heightCache;
   }

   public ParagraphComponent(Window var1, String var2) {
      String var3 = var2;
      ParagraphComponent var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3, 1.0);
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      WindowView var23 = var5;
      ParagraphComponent var24 = this;
      WindowView var12 = var23;
      var24.parent = var12;
      WindowContent.getFontRenderer();
      String var10004 = TextComponent.getText();
      Object var10005 = var24.x;
      double var10006 = var24.y;
      double var10007 = (double)var24.color;
      double var10009 = getWidth();
      double var13 = var24.lineSpacing;
      double var15 = var10009;
      ParagraphComponent var16 = var24;
      double var18 = var10007;
      double var20 = var10006;
      double var21 = IFontRenderer.drawWrappedText((String)var10005, var20, var18, (int)var16, var15, var13);
      ((ParagraphComponent)var10004).heightCache = var21;
   }

   @Override
   public double getWidth() {
      int[] var3 = TextComponent.æ();
      if (var3 == null) {
         if (this.parent != null) {
            return WindowView.getViewWidth();
         }

         WindowContent.getWindow();
         Window.getRootView();
      }

      return WindowView.getViewWidth();
   }

   public void updateHeight() {
      WindowContent.getFontRenderer();
      TextComponent.getText();
      double var7 = getWidth();
      IFontRenderer.splitString((String)this, var7);
      double var10006 = List.size();
      double var8 = WindowContent.getFontRenderer() * IFontRenderer.getFontHeight() * this.lineSpacing;
      this.heightCache = var8;
   }

   public ParagraphComponent(Window var1, String var2, double var3) {
      String var18 = var2;
      ParagraphComponent var19 = this;
      var19./* $VF: Unable to resugar constructor */<init>(var1, var18);
      double var11 = 1.0;
      var19.lineSpacing = var11;
      double var13 = 9.0;
      var19.heightCache = var13;
      boolean var10005 = true;
      int var15 = -1;
      var19.color = var15;
      double var16 = var3;
      var19.lineSpacing = var16;
   }

   public ParagraphComponent(Window var1) {
      Window var13 = var1;
      ParagraphComponent var14 = this;
      var14./* $VF: Unable to resugar constructor */<init>(var13);
      double var8 = 1.0;
      var14.lineSpacing = var8;
      double var10 = 9.0;
      var14.heightCache = var10;
      boolean var10003 = true;
      int var12 = -1;
      var14.color = var12;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
