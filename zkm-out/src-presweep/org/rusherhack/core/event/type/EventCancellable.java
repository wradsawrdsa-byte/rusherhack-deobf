package org.rusherhack.core.event.type;

import org.rusherhack.core.event.stage.Stage;

public class EventCancellable extends Event {
   private boolean Module_5A0BAB;

   public void setCancelled(boolean var1) {
      boolean var9 = var1;
      EventCancellable var10 = this;
      boolean var8 = var9;
      var10.Module_5A0BAB = var8;
   }

   public EventCancellable() {
      Event.Rusherhack$284();
      int var10002 = 2 & 5;
      super();
      boolean var10004 = true;
      int var8 = var10002;
      this.Module_5A0BAB = (var8 != 0);
   }

   public boolean isCancelled() {
      return this.Module_5A0BAB;
   }

   public EventCancellable(Stage var1) {
      Stage var10 = var1;
      EventCancellable var11 = this;
      Event.Rusherhack$284();
      int var10002 = 3 & 4;
      this(var10);
      boolean var10004 = true;
      int var9 = var10002;
      var11.Module_5A0BAB = (var9 != 0);
   }
}
