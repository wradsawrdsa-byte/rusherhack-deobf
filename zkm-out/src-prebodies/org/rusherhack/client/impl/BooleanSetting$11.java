package org.rusherhack.client.impl;

import java.util.Map.Entry;
import java.util.function.Supplier;
import org.rusherhack.core.setting.BooleanSetting;

public final class BooleanSetting$11 extends BooleanSetting {
   @Override
   public String getDisplayName() {
      Supplier var10001 = (Supplier)Entry.getValue();
      return (String)Supplier.get();
   }

   public BooleanSetting$11(Module_1AAE58 var1, String var2, Boolean var3, Entry var4) {
      Entry var5 = var4;
      BooleanSetting$11 var6 = this;
      var6.C_045C = var5;
      this(var2, var3);
   }
}
