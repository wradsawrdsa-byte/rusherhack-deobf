package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public final class Render$3 {
   private final Render$29 Z;
   private final int C_028F;
   private final double field_044E;
   private final double field_0460;

   public Render$3(Render$29 var1, double var2, double var4, int var6) {
      int var7 = var6;
      Render$3 var8 = this;
      super();
      var8.Z = var1;
      var8.field_044E = var2;
      var8.field_0460 = var4;
      var8.C_028F = var7;
   }

   public double member_03E0() {
      return this.field_044E;
   }

   public Render$29 PopupWindow$5() {
      return this.Z;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$3 && java.util.Objects.equals(this.Z, ((Render$3)var2).Z) && java.util.Objects.equals(this.field_044E, ((Render$3)var2).field_044E) && java.util.Objects.equals(this.field_0460, ((Render$3)var2).field_0460) && java.util.Objects.equals(this.C_028F, ((Render$3)var2).C_028F));
   }

   public double member_0206() {
      return this.field_0460;
   }

   public int EventCancellableImpl16() {
      return this.C_028F;
   }
}
