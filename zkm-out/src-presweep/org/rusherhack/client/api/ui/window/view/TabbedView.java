package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;

public final class TabbedView extends SimpleView {
   private WindowView C_050D;

   public void setActiveTabView(WindowView var1) {
      WindowView var9 = var1;
      var1 = this;
      WindowView var8 = var9;
      var1.C_050D = var8;
   }

   public double getTabViewHeight() {
      WindowView.getHeight();
      return this - getPersistentContentHeight();
   }

   public double getPersistentContentHeight() {
      boolean var3 = WindowView.Rusherhack$155();
      TabbedView var6 = this;
      Object var4 = var6.topPadding;
      getContent();
      Iterator var8 = List.iterator();

      Iterator var10003;
      while (true) {
         if (!Iterator.hasNext()) {
            var10003 = (Iterator)var4;
            break;
         }

         var10003 = var8;
         WindowContent var7 = (WindowContent)Iterator.next();
         Object var10005 = var7 + (WindowContent.getHeight() + var6.contentPadding);
         if (!var3) {
            break;
         }

         var4 = var10005;
      }

      return (double)var10003;
   }

   public TabbedView(String var1, Window var2, List<WindowContent> var3) {
      List var11 = var3;
      TabbedView var12 = this;
      this(var1, var2, var11);
      Object var10 = null;
      var12.C_050D = (WindowView)var10;
   }

   public List<WindowView> getTabs() {
      TabbedView var5 = this;
      WindowView.Ť();
      ArrayList var4 = new ArrayList();
      List var10001 = var5.contentList;
      Iterator var7 = List.iterator();
      List var3 = var10001;

      while (Iterator.hasNext()) {
         WindowContent var6;
         boolean var10003 = (var6 = (WindowContent)Iterator.next()) instanceof WindowView;
         if (var3 == false) {
            if (!var10003) {
               continue;
            }

            List.add((WindowView)var6);
         }

         if (var3 != false) {
            break;
         }
      }

      return var4;
   }

   public WindowView getActiveTabView() {
      return this.C_050D;
   }

   @Override
   public double getLeftOffset() {
      return super.getLeftOffset();
   }

   public TabbedView(Window var1, List<WindowContent> var2) {
      List var10 = var2;
      TabbedView var11 = this;
      this(var1, var10);
      Object var9 = null;
      var11.C_050D = (WindowView)var9;
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      super.renderViewContent(var1, var3);
   }

   @Override
   public List<WindowContent> getContent() {
      boolean var10000 = WindowView.Ť();
      ArrayList var4 = new ArrayList();
      boolean var3 = var10000;
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         WindowContent var6;
         if (!var3 && !((var6 = (WindowContent)Iterator.next()) instanceof WindowView)) {
            List.add(var6);
         }
      }

      return var4;
   }

   @Override
   public double getTopOffset() {
      return getTabViewHeight();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
