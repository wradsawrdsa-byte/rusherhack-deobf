package org.rusherhack.client.api.utils.objects;

public final class PlayerMessage$Whisper extends PlayerMessage {
   private final String ү;

   public String getRecipient() {
      return this.ү;
   }

   public PlayerMessage$Whisper(String var1, String var2, String var3) {
      String var4 = var3;
      PlayerMessage$Whisper var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var1, var4);
      var5.ү = var2;
   }
}
