package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;

public record ž() {
   public final double ӎ;
   public final float Ǆ;
   public final double ҍ;
   public final ɗ φ;

   public double Ѹ() {
      return this.ҍ;
   }

   public ž(double var1, double var3, float var5, ɗ var6) {
      ɗ var7 = var6;
      ž var8 = this;
      var8./* $VF: Unable to resugar constructor */<init>();
      var8.ӎ = var1;
      var8.ҍ = var3;
      var8.Ǆ = var5;
      var8.φ = var7;
   }

   public float Ŗ() {
      return this.Ǆ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ž,"ӎ;ҍ;Ǆ;φ",ž::ӎ,ž::ҍ,ž::Ǆ,ž::φ>(var1, var2);
   }

   public double ȓ() {
      return this.ӎ;
   }

   public ɗ Ʉ() {
      return this.φ;
   }
}
