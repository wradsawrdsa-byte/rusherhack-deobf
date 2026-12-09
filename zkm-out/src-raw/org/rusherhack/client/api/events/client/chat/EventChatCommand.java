package org.rusherhack.client.api.events.client.chat;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventChatCommand extends EventCancellable {
   private String ͺ;

   public String getCommand() {
      return this.ͺ;
   }

   public void setCommand(String var1) {
      String var9 = var1;
      EventChatCommand var10 = this;
      String var8 = var9;
      var10.ͺ = var8;
   }

   public EventChatCommand(String var1) {
      String var10 = var1;
      EventChatCommand var11 = this;
      EventAddChat.Ԕ();
      var11./* $VF: Unable to resugar constructor */<init>();
      String var9 = var10;
      var11.ͺ = var9;
   }
}
