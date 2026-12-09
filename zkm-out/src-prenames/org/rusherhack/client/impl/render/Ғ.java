package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class Ғ {
   private final List<Ј> Ě;
   private final double Ő;

   public Ғ(List<Ј> var1, double var2) {
      List var4 = var1;
      Ғ var5 = this;
      super();
      var5.Ě = var4;
      var5.Ő = var2;
   }

   public List<Ј> ϙ() {
      return this.Ě;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ғ && java.util.Objects.equals(this.Ě, ((Ғ)var2).Ě) && java.util.Objects.equals(this.Ő, ((Ғ)var2).Ő));
   }

   public double ƾ() {
      return this.Ő;
   }
}
