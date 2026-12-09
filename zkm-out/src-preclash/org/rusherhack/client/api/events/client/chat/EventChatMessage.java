package org.rusherhack.client.api.events.client.chat;

import org.rusherhack.core.event.type.EventCancellable;

public final class EventChatMessage extends EventCancellable {
   private String member_0226;

   public EventChatMessage(String var1) {
      String var9 = var1;
      EventChatMessage var10 = this;
      super();
      String var8 = var9;
      var10.member_0226 = var8;
   }

   public void setMessage(String var1) {
      String var9 = var1;
      EventChatMessage var10 = this;
      String var8 = var9;
      var10.member_0226 = var8;
   }

   public String getMessage() {
      return this.member_0226;
   }
}
