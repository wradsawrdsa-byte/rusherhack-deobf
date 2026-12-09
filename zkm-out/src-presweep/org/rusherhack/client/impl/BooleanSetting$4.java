package org.rusherhack.client.impl;

import baritone.api.Settings.Setting;
import org.rusherhack.core.setting.BooleanSetting;

public final class BooleanSetting$4 extends BooleanSetting {
   @Override
   public Object getValue() {
      return Ħ();
   }

   @Override
   public Object getDefaultValue() {
      return CommandImpl9();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      C_021A((Boolean)var2);
   }

   public Boolean CommandImpl9() {
      return (Boolean)this.CommandImpl12.defaultValue;
   }

   public Boolean Ħ() {
      return (Boolean)this.CommandImpl12.value;
   }

   public BooleanSetting$4(Module_D75BB4 var1, String var2, Boolean var3, Setting var4) {
      Setting var5 = var4;
      BooleanSetting$4 var6 = this;
      var6.CommandImpl12 = var5;
      this(var2, var3);
   }

   public void C_021A(Boolean var1) {
      Boolean var9 = var1;
      BooleanSetting$4 var10 = this;
      Boolean var8 = var9;
      var10.CommandImpl12.value = var8;
   }
}
