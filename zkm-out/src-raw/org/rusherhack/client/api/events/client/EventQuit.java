package org.rusherhack.client.api.events.client;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventQuit extends EventCancellable {
   private final EventQuit$Reason ʎ;

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public EventQuit(EventQuit$Reason var1) {
      EventQuit$Reason var5 = var1;
      EventQuit var6 = this;
      EventUpdate.ɝ();
      var6./* $VF: Unable to resugar constructor */<init>();
      var6.ʎ = var5;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public EventQuit$Reason getReason() {
      return this.ʎ;
   }
}
