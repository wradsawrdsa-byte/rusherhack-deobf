package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.core.command.exceptions.CommandException;

public final class PopupWindowImpl extends PopupWindow {
   private static final Map j = new HashMap(13);

   public PopupWindowImpl() {
      super(CommandException.$("j]jGj3"), null, 150.0, 50.0);
      SimpleView var10001 = (SimpleView)PopupWindow.getRootView();
      SimpleView.setTopPadding(20.0);
      PopupWindow.addContent(new TextComponent(this, org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0001p\u001ckUq\u00068\u00148\u0005w\u0005m\u00059")));
   }

   private static String d(byte[] var0) {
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
