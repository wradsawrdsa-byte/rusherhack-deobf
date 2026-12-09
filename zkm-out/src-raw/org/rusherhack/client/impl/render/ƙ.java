package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public record ƙ() {
   private final int ȭ;
   private final int Б;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ƙ,"Б;ȭ",ƙ::Б,ƙ::ȭ>(var1, var2);
   }

   public ƙ(int var1, int var2) {
      int var3 = var2;
      ƙ var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Б = var1;
      var4.ȭ = var3;
   }

   public int ʅ() {
      return this.ȭ;
   }

   public int ԇ() {
      return this.Б;
   }
}
