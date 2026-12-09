package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import java.util.List;

public record Ғ() {
   private final List<Ј> Ě;
   private final double Ő;

   public Ғ(List<Ј> var1, double var2) {
      List var4 = var1;
      Ғ var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>();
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
      return ObjectMethods.bootstrap<"equals",Ғ,"Ě;Ő",Ғ::Ě,Ғ::Ő>(var1, var2);
   }

   public double ƾ() {
      return this.Ő;
   }
}
