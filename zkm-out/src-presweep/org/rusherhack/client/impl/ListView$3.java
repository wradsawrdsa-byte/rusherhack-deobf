package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.exceptions.DispatchException;

public final class ListView$3 extends ListView<ListItemContent$6> {
   private static final Map h = new HashMap(13);

   public ListView$3(ResizeableWindowImpl var1, String var2, List var3) {
      List var4 = var3;
      ListView$3 var5 = this;
      this(var2, var5.Ǯ = var1, var4);
      ListView$Column var10003 = ListView.addColumn(DispatchException.$("\b\u000b+\u000f"));
      ListView.addColumn(BindManagerBase.$("7#\b6[\u0017\b'\u001f"));
      ListView.setDeleteCallback(var1x -> {
         ListItemContent$6 var2x = var1x;
         org.rusherhack.client.RusherhackImpl49.Module_4E234A();
         RusherhackImpl10.namemcCommand(var2x.A);
         ResizeableWindowImpl.ColorSetting$10();
      });
      WindowContent.setContextMenu(List.of(new ContextAction(DispatchException.$("$#\u001d"), () -> {
         RusherHackAPI.getWindowManager();
         PopupWindow$3 var10001 = new PopupWindow$3();
         int var10004;
         if (this.contentList == this.Ǯ.RusherhackImpl32) {
            var10004 = 4 ^ 5;
            int var10006 = 4 ^ 5;
         } else {
            var10004 = 0;
            boolean var1x = true;
         }

         this(this.Ǯ, (var10004 != 0));
         IWindowManager.popupWindow(var10001);
      })));
   }

   private static String b(byte[] var0) {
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
