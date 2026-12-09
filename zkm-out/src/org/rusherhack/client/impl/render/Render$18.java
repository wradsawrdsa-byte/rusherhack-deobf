package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public final class Render$18 {
   private final Render$29 member_017B;
   private final double C_04A8;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$18 && java.util.Objects.equals(this.member_017B, ((Render$18)var2).member_017B) && java.util.Objects.equals(this.C_04A8, ((Render$18)var2).C_04A8));
   }

   public Render$18(Render$29 var1, double var2) {
      Render$29 var4 = var1;
      Render$18 var5 = this;
      super();
      var5.member_017B = var4;
      var5.C_04A8 = var2;
   }

   public double member_0284() {
      return this.C_04A8;
   }

   public Render$29 member_0423() {
      return this.member_017B;
   }
}
