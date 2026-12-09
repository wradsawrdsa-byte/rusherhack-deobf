package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellable$4 extends EventCancellable {
   private final EditBox member_00CB;
   private final GuiGraphics member_010F;

   public EventCancellable$4(GuiGraphics var1, EditBox var2) {
      EditBox var3 = var2;
      EventCancellable$4 var4 = this;
      super();
      var4.member_010F = var1;
      var4.member_00CB = var3;
   }

   public GuiGraphics CommandImpl18() {
      return this.member_010F;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public EditBox RusherhackImpl42() {
      return this.member_00CB;
   }
}
