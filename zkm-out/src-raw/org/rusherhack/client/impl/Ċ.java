package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;

public record ċ() {
   public final String Ө;
   public final String Ӱ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ċ,"Ӱ;Ө",ċ::Ӱ,ċ::Ө>(var1, var2);
   }

   public ċ(String var1, String var2) {
      String var3 = var2;
      ċ var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ӱ = var1;
      var4.Ө = var3;
   }

   public String Ȩ() {
      return this.Ө;
   }

   public String ƞ() {
      return this.Ӱ;
   }
}
