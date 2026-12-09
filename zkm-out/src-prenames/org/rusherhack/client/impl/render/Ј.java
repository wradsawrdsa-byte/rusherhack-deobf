package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public final class Ј {
   private final ȿ Z;
   private final int ʏ;
   private final double ю;
   private final double Ѡ;

   public Ј(ȿ var1, double var2, double var4, int var6) {
      int var7 = var6;
      Ј var8 = this;
      super();
      var8.Z = var1;
      var8.ю = var2;
      var8.Ѡ = var4;
      var8.ʏ = var7;
   }

   public double Ϡ() {
      return this.ю;
   }

   public ȿ ҋ() {
      return this.Z;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ј && java.util.Objects.equals(this.Z, ((Ј)var2).Z) && java.util.Objects.equals(this.ю, ((Ј)var2).ю) && java.util.Objects.equals(this.Ѡ, ((Ј)var2).Ѡ) && java.util.Objects.equals(this.ʏ, ((Ј)var2).ʏ));
   }

   public double Ȇ() {
      return this.Ѡ;
   }

   public int Ɔ() {
      return this.ʏ;
   }
}
