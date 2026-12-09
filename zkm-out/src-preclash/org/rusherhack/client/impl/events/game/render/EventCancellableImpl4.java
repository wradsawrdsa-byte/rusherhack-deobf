package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl4 extends EventCancellable {
   private final GuiGraphics TextHudElementImpl7;

   public EventCancellableImpl4(GuiGraphics var1) {
      GuiGraphics var2 = var1;
      EventCancellableImpl4 var3 = this;
      super();
      var3.TextHudElementImpl7 = var2;
   }

   public GuiGraphics Game$4() {
      return this.TextHudElementImpl7;
   }
}
