package org.rusherhack.core.command;

import java.lang.runtime.ObjectMethods;

public final class CommandData$ArgumentData {
   private final Class<?> Խ;
   private final String Ϧ;
   private final int Ǯ;
   private final boolean Α;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof CommandData$ArgumentData && java.util.Objects.equals(this.Ǯ, ((CommandData$ArgumentData)var2).Ǯ) && java.util.Objects.equals(this.Ϧ, ((CommandData$ArgumentData)var2).Ϧ) && java.util.Objects.equals(this.Խ, ((CommandData$ArgumentData)var2).Խ) && java.util.Objects.equals(this.Α, ((CommandData$ArgumentData)var2).Α));
   }

   public Class<?> type() {
      return this.Խ;
   }

   public int index() {
      return this.Ǯ;
   }

   public CommandData$ArgumentData(int var1, String var2, Class<?> var3, boolean var4) {
      boolean var5 = var4;
      CommandData$ArgumentData var6 = this;
      super();
      var6.Ǯ = var1;
      var6.Ϧ = var2;
      var6.Խ = var3;
      var6.Α = var5;
   }

   public boolean optional() {
      return this.Α;
   }

   public String name() {
      return this.Ϧ;
   }
}
