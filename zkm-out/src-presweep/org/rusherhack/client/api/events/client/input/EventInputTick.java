package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventInputTick extends Event {
   private final PlayerInput$Builder ShortListHudElementImpl5;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public EventInputTick(PlayerInput$Builder var1) {
      PlayerInput$Builder var2 = var1;
      EventInputTick var3 = this;
      super();
      var3.ShortListHudElementImpl5 = var2;
   }

   public PlayerInput$Builder getInput() {
      return this.ShortListHudElementImpl5;
   }
}
