package org.rusherhack.client.api.events.client;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventUpdate extends Event {
   private static int[] field_0498;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public static void Module_ADEFEA(int[] var0) {
      field_0498 = var0;
   }

   public static int[] ModuleCommand$4() {
      return field_0498;
   }

   static {
      if (ModuleCommand$4() != null) {
         Module_ADEFEA(new int[4]);
      }
   }
}
