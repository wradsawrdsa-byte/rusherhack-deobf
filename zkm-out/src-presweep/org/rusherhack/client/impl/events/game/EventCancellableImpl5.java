package org.rusherhack.client.impl.events.game;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl5 extends EventCancellable {
   private boolean C_0543;

   public void ʦ(boolean var1) {
      boolean var9 = var1;
      EventCancellableImpl5 var10 = this;
      boolean var8 = var9;
      var10.C_0543 = var8;
   }

   public EventCancellableImpl5(boolean var1) {
      boolean var9 = var1;
      EventCancellableImpl5 var10 = this;
      super();
      boolean var8 = var9;
      var10.C_0543 = var8;
   }

   public boolean m() {
      return this.C_0543;
   }
}
