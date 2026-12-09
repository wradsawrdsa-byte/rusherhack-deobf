package org.rusherhack.core.setting;

import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ListSetting$ListHolder<T> {
   public final AtomicBoolean Գ;
   public final Collection<T> ӊ;

   public ListSetting$ListHolder(AtomicBoolean var1, Collection<T> var2) {
      Collection var3 = var2;
      ListSetting$ListHolder var4 = this;
      super();
      var4.Գ = var1;
      var4.ӊ = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ListSetting$ListHolder && java.util.Objects.equals(this.Գ, ((ListSetting$ListHolder)var2).Գ) && java.util.Objects.equals(this.ӊ, ((ListSetting$ListHolder)var2).ӊ));
   }

   public AtomicBoolean toggled() {
      return this.Գ;
   }

   public Collection<T> list() {
      return this.ӊ;
   }
}
