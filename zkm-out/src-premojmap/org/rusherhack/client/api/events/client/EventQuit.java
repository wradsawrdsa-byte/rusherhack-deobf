package org.rusherhack.client.api.events.client;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventQuit extends EventCancellable {
   private final EventQuit$Reason RusherhackImpl55;

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public EventQuit(EventQuit$Reason var1) {
      EventQuit$Reason var5 = var1;
      EventQuit var6 = this;
      EventUpdate.ModuleCommand$4();
      super();
      var6.RusherhackImpl55 = var5;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public EventQuit$Reason getReason() {
      return this.RusherhackImpl55;
   }
}
