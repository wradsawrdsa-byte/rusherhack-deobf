package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;

public final class z extends ListView<ListItemContent$5> {
   public final String[] member_0256;

   public z(ResizeableWindow$2 var1, String var2, Window var3, List var4) {
      z var10 = this;
      ResizeableWindow$2.member_0414();
      this(var2, var3, var4);
      ListSetting var8 = (ListSetting)RusherhackImpl41.field_0551();
      var8.member_0256 = ListSetting.getElementAttributes(null);
      String[] var9 = var10.member_0256;
      int var11 = var10.member_0256.length;
      z var7 = var10;
      z var10002 = 3 >> 2;
      int var10004 = 1;
      z var12 = var10002;

      do {
         if (!(var10002 < var11)) {
            var10004 = 2 & 5;
            boolean var10006 = true;
            ListView.sortByColumn((ListView$Column)List.get(var10004));
            ListView.setDeleteCallback(ListItemContent$5::onDoubleClick);
            break;
         }

         String var13 = var9[var12];
         var12++;
         var10002 = var10;
         ListView.addColumn(var13);
      } while (var7 != false);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
