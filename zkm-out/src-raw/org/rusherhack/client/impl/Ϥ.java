package org.rusherhack.client.impl;

import java.util.Map.Entry;
import java.util.function.Supplier;
import org.rusherhack.core.setting.BooleanSetting;

public final class Ϥ extends BooleanSetting {
   @Override
   public String getDisplayName() {
      Supplier var10001 = (Supplier)Entry.getValue();
      return (String)Supplier.get();
   }

   public Ϥ(Ң var1, String var2, Boolean var3, Entry var4) {
      Entry var5 = var4;
      Ϥ var6 = this;
      var6.ќ = var5;
      var6./* $VF: Unable to resugar constructor */<init>(var2, var3);
   }
}
