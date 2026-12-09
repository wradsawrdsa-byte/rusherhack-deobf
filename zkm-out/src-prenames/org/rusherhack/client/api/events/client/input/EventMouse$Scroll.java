package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.InputUtils;

public final class EventMouse$Scroll extends EventMouse {
   private final double Ū;
   private final double ǡ;

   public double getScrollDeltaX() {
      return this.Ū;
   }

   public EventMouse$Scroll(double var1, double var3) {
      super(InputUtils.getMouseX(), InputUtils.getMouseY());
      this.Ū = var1;
      this.ǡ = var3;
   }

   public double getScrollDeltaY() {
      return this.ǡ;
   }
}
