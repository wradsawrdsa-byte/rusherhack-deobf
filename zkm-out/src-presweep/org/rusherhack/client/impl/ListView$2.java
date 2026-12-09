package org.rusherhack.client.impl;

import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;

public final class ListView$2 extends ListView<Җ> {
   public ListView$2(ResizeableWindow$2 var1, String var2, Window var3, List var4) {
      ListView$2 var6 = this;
      this(var2, var3, var4);
      ListSetting var10002 = (ListSetting)RusherhackImpl41.Ց();
      String[] var10003 = ListSetting.getElementAttributes(null);
      int var10004 = 3 & 4;
      boolean var10006 = true;
      ListView$Column var5 = ListView.addColumn(var10003[var10004]);
      ListView.sortByColumn(var5);
   }
}
