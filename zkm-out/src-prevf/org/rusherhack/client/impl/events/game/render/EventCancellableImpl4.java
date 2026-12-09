package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_332;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl4 extends EventCancellable {
   private final class_332 TextHudElementImpl7;

   public EventCancellableImpl4(class_332 var1) {
      class_332 var2 = var1;
      EventCancellableImpl4 var3 = this;
      super();
      var3.TextHudElementImpl7 = var2;
   }

   public class_332 Game$4() {
      return this.TextHudElementImpl7;
   }
}
