package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_4184;
import org.rusherhack.core.event.type.Event;

public abstract class EventImpl2 extends Event {
   private final class_4184 member_03CD;

   public EventImpl2(class_4184 var1) {
      class_4184 var2 = var1;
      EventImpl2 var3 = this;
      super();
      var3.member_03CD = var2;
   }

   public class_4184 Rusherhack$73() {
      return this.member_03CD;
   }
}
