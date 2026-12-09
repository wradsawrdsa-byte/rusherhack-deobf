package org.rusherhack.client.api.events.client;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventUpdate extends Event {
   private static int[] Ҙ;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public static void ձ(int[] var0) {
      Ҙ = var0;
   }

   public static int[] ɝ() {
      return Ҙ;
   }

   static {
      if (ɝ() != null) {
         ձ(new int[4]);
      }
   }
}
