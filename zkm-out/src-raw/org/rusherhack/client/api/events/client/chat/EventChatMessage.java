package org.rusherhack.client.api.events.client.chat;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventChatMessage extends EventCancellable {
   private String Ȧ;

   public EventChatMessage(String var1) {
      String var9 = var1;
      EventChatMessage var10 = this;
      var10./* $VF: Unable to resugar constructor */<init>();
      String var8 = var9;
      var10.Ȧ = var8;
   }

   public void setMessage(String var1) {
      String var9 = var1;
      EventChatMessage var10 = this;
      String var8 = var9;
      var10.Ȧ = var8;
   }

   public String getMessage() {
      return this.Ȧ;
   }
}
