package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public record Ј() {
   private final ȿ Z;
   private final int ʏ;
   private final double ю;
   private final double Ѡ;

   public Ј(ȿ var1, double var2, double var4, int var6) {
      int var7 = var6;
      Ј var8 = this;
      var8./* $VF: Unable to resugar constructor */<init>();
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
      return ObjectMethods.bootstrap<"equals",Ј,"Z;ю;Ѡ;ʏ",Ј::Z,Ј::ю,Ј::Ѡ,Ј::ʏ>(var1, var2);
   }

   public double Ȇ() {
      return this.Ѡ;
   }

   public int Ɔ() {
      return this.ʏ;
   }
}
