package org.rusherhack.core.command.processing;

import java.lang.runtime.ObjectMethods;
import java.util.Map;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;

public record CommandProcessingSink$ProcessedCommand() {
   private final CommandData$MethodData Ձ;
   private final Map<CommandData$ArgumentData, Object> n;
   private final CommandData ɉ;

   public Map<CommandData$ArgumentData, Object> parsedArguments() {
      return this.n;
   }

   public CommandData commandData() {
      return this.ɉ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",CommandProcessingSink$ProcessedCommand,"ɉ;Ձ;n",CommandProcessingSink$ProcessedCommand::ɉ,CommandProcessingSink$ProcessedCommand::Ձ,CommandProcessingSink$ProcessedCommand::n>(
         var1, var2
      );
   }

   public CommandProcessingSink$ProcessedCommand(CommandData var1, CommandData$MethodData var2, Map<CommandData$ArgumentData, Object> var3) {
      Map var4 = var3;
      CommandProcessingSink$ProcessedCommand var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>();
      var5.ɉ = var1;
      var5.Ձ = var2;
      var5.n = var4;
   }

   public CommandData$MethodData methodData() {
      return this.Ձ;
   }
}
