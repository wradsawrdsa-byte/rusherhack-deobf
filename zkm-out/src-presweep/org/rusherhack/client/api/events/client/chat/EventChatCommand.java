package org.rusherhack.client.api.events.client.chat;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventChatCommand extends EventCancellable {
   private String RusherhackImpl3;

   public String getCommand() {
      return this.RusherhackImpl3;
   }

   public void setCommand(String var1) {
      String var9 = var1;
      EventChatCommand var10 = this;
      String var8 = var9;
      var10.RusherhackImpl3 = var8;
   }

   public EventChatCommand(String var1) {
      String var10 = var1;
      EventChatCommand var11 = this;
      EventAddChat.Ԕ();
      super();
      String var9 = var10;
      var11.RusherhackImpl3 = var9;
   }
}
