package org.rusherhack.client.api.ui;

public abstract class ScaledElementBase extends ElementBase {
   public double getScaledHeight() {
      ElementBase.getHeight();
      return this * getScale();
   }

   public double getScaledWidth() {
      ElementBase.getWidth();
      return this * getScale();
   }

   public double getScale() {
      return 1.0;
   }
}
