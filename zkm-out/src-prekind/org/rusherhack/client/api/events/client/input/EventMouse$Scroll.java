package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.InputUtils;

public final class EventMouse$Scroll extends EventMouse {
   private final double C_016A;
   private final double C_01E1;

   public double getScrollDeltaX() {
      return this.C_016A;
   }

   public EventMouse$Scroll(double var1, double var3) {
      super(InputUtils.getMouseX(), InputUtils.getMouseY());
      this.C_016A = var1;
      this.C_01E1 = var3;
   }

   public double getScrollDeltaY() {
      return this.C_01E1;
   }
}
