package org.rusherhack.core.event.type;

import org.rusherhack.core.event.stage.Stage;

public class EventCancellable extends Event {
   private boolean ȼ;

   public void setCancelled(boolean var1) {
      boolean var9 = var1;
      EventCancellable var10 = this;
      boolean var8 = var9;
      var10.ȼ = var8;
   }

   public EventCancellable() {
      Event.Ɂ();
      int var10002 = 2 & 5;
      super();
      boolean var10004 = true;
      int var8 = var10002;
      this.ȼ = (var8 != 0);
   }

   public boolean isCancelled() {
      return this.ȼ;
   }

   public EventCancellable(Stage var1) {
      Stage var10 = var1;
      EventCancellable var11 = this;
      Event.Ɂ();
      int var10002 = 3 & 4;
      var11./* $VF: Unable to resugar constructor */<init>(var10);
      boolean var10004 = true;
      int var9 = var10002;
      var11.ȼ = (var9 != 0);
   }
}
