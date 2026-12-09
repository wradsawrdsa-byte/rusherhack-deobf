package org.rusherhack.client.api.events.client;

import org.rusherhack.core.event.type.Event;

public final class EventTimerSpeed extends Event {
   private boolean EventCancellableImpl4;
   private float ÿ;

   public float getSpeed() {
      return this.ÿ;
   }

   public boolean shouldOverrideTimer() {
      return this.EventCancellableImpl4;
   }

   public void setOverrideTimer(boolean var1) {
      boolean var9 = var1;
      EventTimerSpeed var10 = this;
      boolean var8 = var9;
      var10.EventCancellableImpl4 = var8;
   }

   public void setSpeed(float var1) {
      float var9 = var1;
      EventTimerSpeed var10 = this;
      float var8 = var9;
      var10.ÿ = var8;
   }

   public EventTimerSpeed(float var1) {
      float var11 = var1;
      EventTimerSpeed var12 = this;
      EventUpdate.ModuleCommand$4();
      int var10004 = 3 ^ 3;
      super();
      boolean var10006 = true;
      int var9 = var10004;
      var12.EventCancellableImpl4 = (var9 != 0);
      float var10 = var11;
      var12.ÿ = var10;
   }
}
