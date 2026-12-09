package org.rusherhack.client.impl.render;

import java.awt.image.BufferedImage;
import java.lang.runtime.ObjectMethods;

public final class Render$6 {
   private final double Render$13;
   private final double o;
   private final int RusherhackImpl3;
   private final int member_01A7;
   private final double member_01D9;
   private final BufferedImage Render;

   public boolean member_0472() {
      String[] var3 = C_021A.Module_5F6448();
      if (this.Render != null && this.RusherhackImpl3 > 0 && this.member_01A7 > 0) {
         int var4 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public double Rusherhack$91() {
      return this.member_01D9;
   }

   public BufferedImage member_0506() {
      return this.Render;
   }

   public int member_03F7() {
      return this.member_01A7;
   }

   public double member_0415() {
      return this.o;
   }

   public double C() {
      return this.Render$13;
   }

   public int H() {
      return this.RusherhackImpl3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$6 && java.util.Objects.equals(this.RusherhackImpl3, ((Render$6)var2).RusherhackImpl3) && java.util.Objects.equals(this.member_01A7, ((Render$6)var2).member_01A7) && java.util.Objects.equals(this.o, ((Render$6)var2).o) && java.util.Objects.equals(this.Render$13, ((Render$6)var2).Render$13) && java.util.Objects.equals(this.member_01D9, ((Render$6)var2).member_01D9) && java.util.Objects.equals(this.Render, ((Render$6)var2).Render));
   }

   public Render$6(int var1, int var2, double var3, double var5, double var7, BufferedImage var9) {
      BufferedImage var10 = var9;
      Render$6 var11 = this;
      super();
      var11.RusherhackImpl3 = var1;
      var11.member_01A7 = var2;
      var11.o = var3;
      var11.Render$13 = var5;
      var11.member_01D9 = var7;
      var11.Render = var10;
   }
}
