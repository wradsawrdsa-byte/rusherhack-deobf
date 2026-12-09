package org.rusherhack.core.setting;

import java.lang.runtime.ObjectMethods;

public final class Setting$ValueHolder {
   private final Setting<?> Ҏ;
   private final Object ѣ;

   public Setting<?> setting() {
      return this.Ҏ;
   }

   public Object value() {
      return this.ѣ;
   }

   public Setting$ValueHolder(Setting<?> var1, Object var2) {
      Object var3 = var2;
      var2 = this;
      super();
      var2.Ҏ = var1;
      var2.ѣ = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Setting$ValueHolder && java.util.Objects.equals(this.Ҏ, ((Setting$ValueHolder)var2).Ҏ) && java.util.Objects.equals(this.ѣ, ((Setting$ValueHolder)var2).ѣ));
   }
}
