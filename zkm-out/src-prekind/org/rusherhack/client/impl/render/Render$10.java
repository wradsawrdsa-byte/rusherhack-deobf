package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class Render$10 {
   private final List<Render$3> C_011A;
   private final double C_0150;

   public Render$10(List<Render$3> var1, double var2) {
      List var4 = var1;
      Render$10 var5 = this;
      super();
      var5.C_011A = var4;
      var5.C_0150 = var2;
   }

   public List<Render$3> C_03D9() {
      return this.C_011A;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$10 && java.util.Objects.equals(this.C_011A, ((Render$10)var2).C_011A) && java.util.Objects.equals(this.C_0150, ((Render$10)var2).C_0150));
   }

   public double BooleanSetting$4() {
      return this.C_0150;
   }
}
