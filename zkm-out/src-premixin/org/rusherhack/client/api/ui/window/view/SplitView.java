package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.core.setting.Setting;

public final class SplitView extends WindowView {
   private static final int Module_0FEF57 = 1;
   private WindowView field_0493;
   private WindowView Rusherhack$67;
   private final double member_02B2;
   private WindowView member_0405;

   public SplitView(String var1, Window var2, WindowView var3, WindowView var4, double var5, WindowView var7) {
      boolean var10 = WindowView.member_0164();
      WindowView var18 = var7;
      var7 = this;
      SplitView var10001 = var7;
      this(var1, var2, new ArrayList<>());
      WindowView var15 = var3;
      var7.field_0493 = var15;
      WindowView var16 = var4;
      var7.Rusherhack$67 = var16;
      var7.member_02B2 = var5;
      WindowView var17 = var18;
      var7.member_0405 = var17;
      WindowView.add(var7.field_0493);
      if (!var10) {
         if (var7.Rusherhack$67 != null) {
            WindowView.add(var7.Rusherhack$67);
         }

         var10001 = var7;
      }

      WindowView.add(var10001.member_0405);
   }

   public SplitView(String var1, Window var2, WindowView var3, WindowView var4) {
      WindowView var5 = var4;
      var4 = this;
      this(var1, var2, var3, null, 0.0, var5);
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      boolean var7 = WindowView.member_0164();
      double var8 = (WindowView.getViewWidth() - this.member_02B2) / 2.0 - 2.0;
      double var10 = WindowContent.getY() + 1.0;
      double var12 = WindowView.getViewHeight() - 2.0;
      WindowContent.setX(WindowContent.getX() + 1.0);
      WindowContent.setY(var10);
      WindowView.setViewWidth(var8);
      WindowView.setViewHeight(var12);
      WindowView.getHandler();
      WindowHandlerBase.getViewHandler();
      double var18 = var3;
      double var20 = var1;
      WindowViewHandlerBase.handleRenderViewContent(this.field_0493, var20, var18);
      if (!var7 && this.Rusherhack$67 != null) {
         WindowContent.setX(WindowContent.getX() + 1.0 + var8 + 1.0);
         WindowContent.setY(var10);
         WindowView.setViewWidth(this.member_02B2);
         WindowView.setViewHeight(var12);
         WindowView.getHandler();
         WindowHandlerBase.getViewHandler();
         double var21 = var3;
         double var23 = var1;
         WindowViewHandlerBase.handleRenderViewContent(this.Rusherhack$67, var23, var21);
      }

      WindowContent.getX();
      WindowContent.setX(this + WindowView.getViewWidth() - 1.0 - var8);
      WindowContent.setY(var10);
      WindowView.setViewWidth(var8);
      WindowView.setViewHeight(var12);
      WindowView.getHandler();
      WindowHandlerBase.getViewHandler();
      double var24 = var3;
      double var26 = var1;
      WindowViewHandlerBase.handleRenderViewContent(this.member_0405, var26, var24);
      if (var7) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }
   }

   public SplitView(Window var1, WindowView var2, WindowView var3) {
      WindowView var4 = var3;
      var3 = this;
      this("unnamed", var1, var2, var4);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
