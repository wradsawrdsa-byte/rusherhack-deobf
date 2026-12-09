package org.rusherhack.core.setting;

import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ListSetting$ListHolder<T> {
   public final AtomicBoolean field_0533;
   public final Collection<T> member_04CA;

   public ListSetting$ListHolder(AtomicBoolean var1, Collection<T> var2) {
      Collection var3 = var2;
      ListSetting$ListHolder var4 = this;
      super();
      var4.field_0533 = var1;
      var4.member_04CA = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ListSetting$ListHolder && java.util.Objects.equals(this.field_0533, ((ListSetting$ListHolder)var2).field_0533) && java.util.Objects.equals(this.member_04CA, ((ListSetting$ListHolder)var2).member_04CA));
   }

   public AtomicBoolean toggled() {
      return this.field_0533;
   }

   public Collection<T> list() {
      return this.member_04CA;
   }
}
