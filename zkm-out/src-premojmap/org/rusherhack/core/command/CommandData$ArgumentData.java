package org.rusherhack.core.command;

import java.lang.runtime.ObjectMethods;

public final class CommandData$ArgumentData {
   private final Class<?> Rusherhack$128;
   private final String member_03E6;
   private final int field_01EE;
   private final boolean member_0391;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof CommandData$ArgumentData && java.util.Objects.equals(this.field_01EE, ((CommandData$ArgumentData)var2).field_01EE) && java.util.Objects.equals(this.member_03E6, ((CommandData$ArgumentData)var2).member_03E6) && java.util.Objects.equals(this.Rusherhack$128, ((CommandData$ArgumentData)var2).Rusherhack$128) && java.util.Objects.equals(this.member_0391, ((CommandData$ArgumentData)var2).member_0391));
   }

   public Class<?> type() {
      return this.Rusherhack$128;
   }

   public int index() {
      return this.field_01EE;
   }

   public CommandData$ArgumentData(int var1, String var2, Class<?> var3, boolean var4) {
      boolean var5 = var4;
      CommandData$ArgumentData var6 = this;
      super();
      var6.field_01EE = var1;
      var6.member_03E6 = var2;
      var6.Rusherhack$128 = var3;
      var6.member_0391 = var5;
   }

   public boolean optional() {
      return this.member_0391;
   }

   public String name() {
      return this.member_03E6;
   }
}
