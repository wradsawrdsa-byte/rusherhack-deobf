package org.rusherhack.core.setting;

import org.rusherhack.core.command.AbstractCommand;

public class Setting$SettingCommand<T extends Setting<?>> extends AbstractCommand {
   public final T setting;

   @Override
   public boolean isHidden() {
      int var10002 = 2 ^ 3;
      return true ^ true;
   }

   public Setting$SettingCommand(AbstractCommand var1, T var2) {
      Setting var3 = var2;
      Setting$SettingCommand var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3.getFullName().toLowerCase(), var3.getDescription());
      var4.setting = (T)var3;
   }

   public T getSetting() {
      return this.setting;
   }
}
