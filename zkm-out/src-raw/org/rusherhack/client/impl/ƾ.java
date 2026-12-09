package org.rusherhack.client.impl;

import baritone.api.Settings.Setting;
import org.rusherhack.core.setting.BooleanSetting;

public final class ƾ extends BooleanSetting {
   @Override
   public Object getValue() {
      return Ħ();
   }

   @Override
   public Object getDefaultValue() {
      return ӻ();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      Ț((Boolean)var2);
   }

   public Boolean ӻ() {
      return (Boolean)this.ŷ.defaultValue;
   }

   public Boolean Ħ() {
      return (Boolean)this.ŷ.value;
   }

   public ƾ(ț var1, String var2, Boolean var3, Setting var4) {
      Setting var5 = var4;
      ƾ var6 = this;
      var6.ŷ = var5;
      var6./* $VF: Unable to resugar constructor */<init>(var2, var3);
   }

   public void Ț(Boolean var1) {
      Boolean var9 = var1;
      ƾ var10 = this;
      Boolean var8 = var9;
      var10.ŷ.value = var8;
   }
}
