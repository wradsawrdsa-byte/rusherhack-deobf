package org.rusherhack.client.api.events.render;

import org.rusherhack.core.event.type.Event;

public abstract class EventRender extends Event {
   private final float Module_E99F29;
   private static int[] Ͷ;

   public float getPartialTicks() {
      return this.Module_E99F29;
   }

   public EventRender(float var1) {
      float var2 = var1;
      EventRender var3 = this;
      super();
      var3.Module_E99F29 = var2;
   }

   public static void ѿ(int[] var0) {
      Ͷ = var0;
   }

   public static int[] Module_F870FC() {
      return Ͷ;
   }

   static {
      if (Module_F870FC() != null) {
         ѿ(new int[1]);
      }
   }
}
