package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;

public final class Rusherhack$27 {
   public final double member_04CE;
   public final float member_01C4;
   public final double member_048D;
   public final C_0257 Module_B2AB97;

   public double C_0478() {
      return this.member_048D;
   }

   public Rusherhack$27(double var1, double var3, float var5, C_0257 var6) {
      C_0257 var7 = var6;
      Rusherhack$27 var8 = this;
      super();
      var8.member_04CE = var1;
      var8.member_048D = var3;
      var8.member_01C4 = var5;
      var8.Module_B2AB97 = var7;
   }

   public float member_0156() {
      return this.member_01C4;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$27 && java.util.Objects.equals(this.member_04CE, ((Rusherhack$27)var2).member_04CE) && java.util.Objects.equals(this.member_048D, ((Rusherhack$27)var2).member_048D) && java.util.Objects.equals(this.member_01C4, ((Rusherhack$27)var2).member_01C4) && java.util.Objects.equals(this.Module_B2AB97, ((Rusherhack$27)var2).Module_B2AB97));
   }

   public double member_0213() {
      return this.member_04CE;
   }

   public C_0257 method_0244() {
      return this.Module_B2AB97;
   }
}
