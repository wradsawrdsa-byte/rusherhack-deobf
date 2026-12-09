package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;

public final class ċ {
   public final String Ө;
   public final String Ӱ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ċ && java.util.Objects.equals(this.Ӱ, ((ċ)var2).Ӱ) && java.util.Objects.equals(this.Ө, ((ċ)var2).Ө));
   }

   public ċ(String var1, String var2) {
      String var3 = var2;
      ċ var4 = this;
      super();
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
