package org.rusherhack.client.api.feature.window;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.setting.Setting;

public abstract class PopupWindow extends Window {
   public WindowView rootView;
   public final List<WindowContent> content;

   @Override
   public WindowView getRootView() {
      return this.rootView;
   }

   @Override
   public void onClose() {
      RusherHackAPI.getWindowManager();
      IWindowManager.closePopup(this);
   }

   public PopupWindow(String var1, Window var2, double var3, double var5) {
      Setting[] var9 = Window.ʧ();
      Window var15 = var2;
      var2 = this;
      double var10002;
      double var10003;
      if (var15 != null) {
         var10002 = var15.getX() + var15.getWidth() / 2.0;
         var10003 = var3;
      } else {
         var10002 = Globals.mc.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0F;
         var10003 = var3;
      }

      var10002 -= var10003 / 2.0;
      double var10004;
      if (var15 != null) {
         var10003 = var15.getY() + var15.getHeight() / 2.0;
         var10004 = var5;
      } else {
         var10003 = Globals.mc.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0F;
         var10004 = var5;
      }

      this(var1, var10002, var10003 - var10004 / 2.0, var3, var5);
      var2.content = new ArrayList<>();
      SimpleView var10001 = new SimpleView(var2, var2.content);
      SimpleView.setAlignment(SimpleView$Alignment.CENTER);
      SimpleView var14 = var10001;
      ((PopupWindow)var10001).rootView = var14;
   }

   public void addContent(WindowContent var1) {
      WindowContent var2 = var1;
      List.add(var2);
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }
}
