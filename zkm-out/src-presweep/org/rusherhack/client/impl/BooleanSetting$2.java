package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public abstract class BooleanSetting$2 extends BooleanSetting {
   public BooleanSetting$2(String var1) {
      String var2 = var1;
      BooleanSetting$2 var3 = this;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      this(var2, Boolean.valueOf((var10002 != 0)));
   }

   public void Ȩ(Setting<?>... var1) {
      Setting[] var2 = var1;
      Setting.addSubSettings(var2);
   }

   public abstract void URLConnection(int var1, int var2, RenderContext var3, IRenderer2D var4);
}
