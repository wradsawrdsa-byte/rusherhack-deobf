package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;

public final class C_F36D70 extends ModuleCommand {
   public C_F36D70(Module_704912 var1, IModule var2) {
      super(var2);
   }

   @Override
   public boolean isHidden() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }
}
