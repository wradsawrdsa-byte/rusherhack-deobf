package org.rusherhack.client.impl.events.game;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl10 extends EventCancellable {
   private final C_02B3 member_053C;

   public EventCancellableImpl10(C_02B3 var1) {
      C_02B3 var2 = var1;
      EventCancellableImpl10 var3 = this;
      super();
      var3.member_053C = var2;
   }

   public C_02B3 ListItemContent$3() {
      return this.member_053C;
   }
}
