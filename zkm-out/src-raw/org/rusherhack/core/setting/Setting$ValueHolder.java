package org.rusherhack.core.setting;

import java.lang.runtime.ObjectMethods;

public record Setting$ValueHolder() {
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
      var2./* $VF: Unable to resugar constructor */<init>();
      var2.Ҏ = var1;
      var2.ѣ = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",Setting$ValueHolder,"Ҏ;ѣ",Setting$ValueHolder::Ҏ,Setting$ValueHolder::ѣ>(var1, var2);
   }
}
