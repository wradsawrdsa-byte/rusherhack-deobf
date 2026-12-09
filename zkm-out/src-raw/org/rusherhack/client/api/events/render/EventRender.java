package org.rusherhack.client.api.events.render;

import org.rusherhack.core.event.type.Event;

public abstract class EventRender extends Event {
   private final float ә;
   private static int[] Ͷ;

   public float getPartialTicks() {
      return this.ә;
   }

   public EventRender(float var1) {
      float var2 = var1;
      EventRender var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.ә = var2;
   }

   public static void ѿ(int[] var0) {
      Ͷ = var0;
   }

   public static int[] Ѿ() {
      return Ͷ;
   }

   static {
      if (Ѿ() != null) {
         ѿ(new int[1]);
      }
   }
}
