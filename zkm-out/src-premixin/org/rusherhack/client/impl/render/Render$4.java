package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class Render$4 {
   private final double member_0502;
   private final double ListHudElement$ListItem$4;
   private final double Rusherhack$137;
   private final double member_01B7;
   private final List<Render$18> ModuleCommand$4;
   private final double member_03AE;

   public double Rusherhack$109() {
      return this.member_0502;
   }

   public double Rusherhack$135() {
      return this.member_03AE;
   }

   public List<Render$18> Rusherhack$129() {
      return this.ModuleCommand$4;
   }

   public double member_03D1() {
      return this.ListHudElement$ListItem$4;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$4 && java.util.Objects.equals(this.ModuleCommand$4, ((Render$4)var2).ModuleCommand$4) && java.util.Objects.equals(this.ListHudElement$ListItem$4, ((Render$4)var2).ListHudElement$ListItem$4) && java.util.Objects.equals(this.member_0502, ((Render$4)var2).member_0502) && java.util.Objects.equals(this.Rusherhack$137, ((Render$4)var2).Rusherhack$137) && java.util.Objects.equals(this.member_01B7, ((Render$4)var2).member_01B7) && java.util.Objects.equals(this.member_03AE, ((Render$4)var2).member_03AE));
   }

   public Render$4(List<Render$18> var1, double var2, double var4, double var6, double var8, double var10) {
      List var12 = var1;
      Render$4 var13 = this;
      super();
      var13.ModuleCommand$4 = var12;
      var13.ListHudElement$ListItem$4 = var2;
      var13.member_0502 = var4;
      var13.Rusherhack$137 = var6;
      var13.member_01B7 = var8;
      var13.member_03AE = var10;
   }

   public double member_010A() {
      return this.member_01B7;
   }

   public double TextHudElementImpl9() {
      return this.Rusherhack$137;
   }
}
