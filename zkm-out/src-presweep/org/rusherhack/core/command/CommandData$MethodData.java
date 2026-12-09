package org.rusherhack.core.command;

import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class CommandData$MethodData {
   public final List<CommandData$ArgumentData> Rusherhack$86;
   private final Method Ð;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof CommandData$MethodData && java.util.Objects.equals(this.Ð, ((CommandData$MethodData)var2).Ð) && java.util.Objects.equals(this.Rusherhack$86, ((CommandData$MethodData)var2).Rusherhack$86));
   }

   public CommandData$MethodData(Method var1, List<CommandData$ArgumentData> var2) {
      List var3 = var2;
      CommandData$MethodData var4 = this;
      super();
      var4.Ð = var1;
      var4.Rusherhack$86 = var3;
   }

   public Method method() {
      return this.Ð;
   }

   public List<CommandData$ArgumentData> arguments() {
      return this.Rusherhack$86;
   }
}
