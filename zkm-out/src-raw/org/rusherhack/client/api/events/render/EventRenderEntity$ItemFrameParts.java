package org.rusherhack.client.api.events.render;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity$ItemFrameParts extends EventCancellable {
   private final EventRenderEntity$ItemFrameParts$Part Ɲ;

   public EventRenderEntity$ItemFrameParts(EventRenderEntity$ItemFrameParts$Part var1) {
      EventRenderEntity$ItemFrameParts$Part var2 = var1;
      EventRenderEntity$ItemFrameParts var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.Ɲ = var2;
   }

   public EventRenderEntity$ItemFrameParts$Part getPart() {
      return this.Ɲ;
   }
}
