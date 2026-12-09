package org.rusherhack.client.impl.render;

import java.awt.image.BufferedImage;
import java.lang.runtime.ObjectMethods;

public final class В {
   private final double Ƿ;
   private final double o;
   private final int ͺ;
   private final int Ƨ;
   private final double Ǚ;
   private final BufferedImage ɾ;

   public boolean Ѳ() {
      String[] var3 = Ț.ѭ();
      if (this.ɾ != null && this.ͺ > 0 && this.Ƨ > 0) {
         int var4 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public double ҙ() {
      return this.Ǚ;
   }

   public BufferedImage Ԇ() {
      return this.ɾ;
   }

   public int Ϸ() {
      return this.Ƨ;
   }

   public double Е() {
      return this.o;
   }

   public double C() {
      return this.Ƿ;
   }

   public int H() {
      return this.ͺ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof В && java.util.Objects.equals(this.ͺ, ((В)var2).ͺ) && java.util.Objects.equals(this.Ƨ, ((В)var2).Ƨ) && java.util.Objects.equals(this.o, ((В)var2).o) && java.util.Objects.equals(this.Ƿ, ((В)var2).Ƿ) && java.util.Objects.equals(this.Ǚ, ((В)var2).Ǚ) && java.util.Objects.equals(this.ɾ, ((В)var2).ɾ));
   }

   public В(int var1, int var2, double var3, double var5, double var7, BufferedImage var9) {
      BufferedImage var10 = var9;
      В var11 = this;
      super();
      var11.ͺ = var1;
      var11.Ƨ = var2;
      var11.o = var3;
      var11.Ƿ = var5;
      var11.Ǚ = var7;
      var11.ɾ = var10;
   }
}
