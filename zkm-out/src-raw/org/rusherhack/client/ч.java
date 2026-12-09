package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;

public record ч() {
   private final int І;
   private final String ƃ;

   public String Ҡ() {
      return this.ƃ;
   }

   public int Ȭ() {
      return this.І;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ч,"ƃ;І",ч::ƃ,ч::І>(var1, var2);
   }

   public ч(String var1, int var2) {
      int var3 = var2;
      ч var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.ƃ = var1;
      var4.І = var3;
   }
}
