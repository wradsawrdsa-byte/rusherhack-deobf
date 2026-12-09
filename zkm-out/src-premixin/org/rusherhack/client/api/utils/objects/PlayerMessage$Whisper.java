package org.rusherhack.client.api.utils.objects;

public final class PlayerMessage$Whisper extends PlayerMessage {
   private final String member_04AF;

   public String getRecipient() {
      return this.member_04AF;
   }

   public PlayerMessage$Whisper(String var1, String var2, String var3) {
      String var4 = var3;
      PlayerMessage$Whisper var5 = this;
      this(var1, var4);
      var5.member_04AF = var2;
   }
}
