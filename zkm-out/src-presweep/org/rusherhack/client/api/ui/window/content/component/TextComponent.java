package org.rusherhack.client.api.ui.window.content.component;

import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public class TextComponent extends WindowContent {
   public String text;
   private static int[] Rusherhack$55;

   public TextComponent(Window var1, String var2) {
      String var3 = var2;
      TextComponent var4 = this;
      int var10003 = 2 & 5;
      boolean var10005 = true;
      this(var1, var3, (var10003 != 0));
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      TextComponent var17 = this;
      WindowContent.getFontRenderer();
      String var10003 = getText();
      boolean var10008 = true;
      int var12 = -1;
      double var14 = var17.y;
      double var16 = var17.x;
      IFontRenderer.drawString(var10003, var16, var14, var12);
   }

   @Override
   public double getHeight() {
      WindowContent.getFontRenderer();
      return IFontRenderer.getFontHeight();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public void setText(String var1) {
      String var9 = var1;
      TextComponent var10 = this;
      String var8 = var9;
      var10.text = var8;
   }

   @Override
   public double getWidth() {
      WindowContent.getFontRenderer();
      return IFontRenderer.getStringWidth(getText());
   }

   public String getText() {
      return this.text;
   }

   public TextComponent(Window var1, String var2, boolean var3) {
      String var12 = var2;
      TextComponent var13 = this;
      this(var1);
      String var10 = "";
      var13.text = var10;
      String var11 = var12;
      var13.text = var11;
   }

   public TextComponent(Window var1) {
      Window var9 = var1;
      TextComponent var10 = this;
      this(var9);
      String var8 = "";
      var10.text = var8;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public static void ӛ(int[] var0) {
      Rusherhack$55 = var0;
   }

   public static int[] æ() {
      return Rusherhack$55;
   }

   static {
      if (æ() != null) {
         ӛ(new int[1]);
      }
   }
}
