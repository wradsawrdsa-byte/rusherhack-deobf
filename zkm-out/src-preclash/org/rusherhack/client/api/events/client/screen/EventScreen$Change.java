package org.rusherhack.client.api.events.client.screen;

import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventScreen$Change extends EventCancellable {
   private Screen member_03C7;
   private final Screen Module_AB1B82;

   public EventScreen$Change(Screen var1, Screen var2) {
      Screen var11 = var2;
      EventScreen$Change var12 = this;
      EventScreen.TextHudElementImpl12();
      super();
      var12.Module_AB1B82 = var1;
      Screen var10 = var11;
      var12.member_03C7 = var10;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public Screen getFrom() {
      return this.Module_AB1B82;
   }

   public Screen getTo() {
      return this.member_03C7;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public void setScreen(Screen var1) {
      Screen var9 = var1;
      EventScreen$Change var10 = this;
      Screen var8 = var9;
      var10.member_03C7 = var8;
   }
}
