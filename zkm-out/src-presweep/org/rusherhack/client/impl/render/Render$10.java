package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class Render$10 {
   private final List<Render$3> Ě;
   private final double Ő;

   public Render$10(List<Render$3> var1, double var2) {
      List var4 = var1;
      Render$10 var5 = this;
      super();
      var5.Ě = var4;
      var5.Ő = var2;
   }

   public List<Render$3> ϙ() {
      return this.Ě;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$10 && java.util.Objects.equals(this.Ě, ((Render$10)var2).Ě) && java.util.Objects.equals(this.Ő, ((Render$10)var2).Ő));
   }

   public double BooleanSetting$4() {
      return this.Ő;
   }
}
