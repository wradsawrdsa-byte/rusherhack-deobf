package org.rusherhack.core.command.processing;

import java.lang.runtime.ObjectMethods;
import java.util.Map;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;

public final class CommandProcessingSink$ProcessedCommand {
   private final CommandData$MethodData member_0541;
   private final Map<CommandData$ArgumentData, Object> n;
   private final CommandData Module_10B7E8;

   public Map<CommandData$ArgumentData, Object> parsedArguments() {
      return this.n;
   }

   public CommandData commandData() {
      return this.Module_10B7E8;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof CommandProcessingSink$ProcessedCommand && java.util.Objects.equals(this.Module_10B7E8, ((CommandProcessingSink$ProcessedCommand)var2).Module_10B7E8) && java.util.Objects.equals(this.member_0541, ((CommandProcessingSink$ProcessedCommand)var2).member_0541) && java.util.Objects.equals(this.n, ((CommandProcessingSink$ProcessedCommand)var2).n));
   }

   public CommandProcessingSink$ProcessedCommand(CommandData var1, CommandData$MethodData var2, Map<CommandData$ArgumentData, Object> var3) {
      Map var4 = var3;
      CommandProcessingSink$ProcessedCommand var5 = this;
      super();
      var5.Module_10B7E8 = var1;
      var5.member_0541 = var2;
      var5.n = var4;
   }

   public CommandData$MethodData methodData() {
      return this.member_0541;
   }
}
