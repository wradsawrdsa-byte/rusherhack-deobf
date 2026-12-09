package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.Camera;
import org.rusherhack.core.event.type.Event;

public abstract class EventImpl2 extends Event {
   private final Camera member_03CD;

   public EventImpl2(Camera var1) {
      Camera var2 = var1;
      EventImpl2 var3 = this;
      super();
      var3.member_03CD = var2;
   }

   public Camera Rusherhack$73() {
      return this.member_03CD;
   }
}
