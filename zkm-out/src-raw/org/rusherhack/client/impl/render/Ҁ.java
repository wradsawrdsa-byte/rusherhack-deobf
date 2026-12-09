package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public record Ҁ() {
   private final ȿ Ż;
   private final double Ҩ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",Ҁ,"Ż;Ҩ",Ҁ::Ż,Ҁ::Ҩ>(var1, var2);
   }

   public Ҁ(ȿ var1, double var2) {
      ȿ var4 = var1;
      Ҁ var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>();
      var5.Ż = var4;
      var5.Ҩ = var2;
   }

   public double ʄ() {
      return this.Ҩ;
   }

   public ȿ У() {
      return this.Ż;
   }
}
