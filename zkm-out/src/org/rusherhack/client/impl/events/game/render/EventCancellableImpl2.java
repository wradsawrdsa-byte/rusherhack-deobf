package org.rusherhack.client.impl.events.game.render;

import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl2 extends EventCancellable {
   private final GuiGraphics GlobalsImpl14;
   private final Slot RusherhackImpl4;

   public Slot GlobalsImpl5() {
      return this.RusherhackImpl4;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public GuiGraphics Module_B2AB97() {
      return this.GlobalsImpl14;
   }

   public EventCancellableImpl2(GuiGraphics var1, Slot var2) {
      Slot var3 = var2;
      EventCancellableImpl2 var4 = this;
      super();
      var4.GlobalsImpl14 = var1;
      var4.RusherhackImpl4 = var3;
   }
}
