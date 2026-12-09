package org.rusherhack.core.setting;

import java.lang.runtime.ObjectMethods;

public final class Setting$ValueHolder {
   private final Setting<?> C_048E;
   private final Object C_0463;

   public Setting<?> setting() {
      return this.C_048E;
   }

   public Object value() {
      return this.C_0463;
   }

   public Setting$ValueHolder(Setting<?> var1, Object var2) {
      Object var3 = var2;
      var2 = this;
      super();
      var2.C_048E = var1;
      var2.C_0463 = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Setting$ValueHolder && java.util.Objects.equals(this.C_048E, ((Setting$ValueHolder)var2).C_048E) && java.util.Objects.equals(this.C_0463, ((Setting$ValueHolder)var2).C_0463));
   }
}
