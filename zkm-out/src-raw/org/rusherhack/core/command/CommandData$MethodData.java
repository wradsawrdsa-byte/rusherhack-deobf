package org.rusherhack.core.command;

import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public record CommandData$MethodData() {
   public final List<CommandData$ArgumentData> Ͽ;
   private final Method Ð;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",CommandData$MethodData,"Ð;Ͽ",CommandData$MethodData::Ð,CommandData$MethodData::Ͽ>(var1, var2);
   }

   public CommandData$MethodData(Method var1, List<CommandData$ArgumentData> var2) {
      List var3 = var2;
      CommandData$MethodData var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ð = var1;
      var4.Ͽ = var3;
   }

   public Method method() {
      return this.Ð;
   }

   public List<CommandData$ArgumentData> arguments() {
      return this.Ͽ;
   }
}
