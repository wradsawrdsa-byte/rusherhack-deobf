package org.rusherhack.client.api.events.render;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity$ItemFrameParts extends EventCancellable {
   private final EventRenderEntity$ItemFrameParts$Part field_019D;

   public EventRenderEntity$ItemFrameParts(EventRenderEntity$ItemFrameParts$Part var1) {
      EventRenderEntity$ItemFrameParts$Part var2 = var1;
      EventRenderEntity$ItemFrameParts var3 = this;
      super();
      var3.field_019D = var2;
   }

   public EventRenderEntity$ItemFrameParts$Part getPart() {
      return this.field_019D;
   }
}
