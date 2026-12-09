package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.InputUtils;

public final class EventMouse$Scroll extends EventMouse {
   private final double member_016A;
   private final double member_01E1;

   public double getScrollDeltaX() {
      return this.member_016A;
   }

   public EventMouse$Scroll(double var1, double var3) {
      super(InputUtils.getMouseX(), InputUtils.getMouseY());
      this.member_016A = var1;
      this.member_01E1 = var3;
   }

   public double getScrollDeltaY() {
      return this.member_01E1;
   }
}
