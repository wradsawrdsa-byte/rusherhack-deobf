package org.rusherhack.client.api.events.client.input;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventMouse extends EventCancellable {
   private final double б;
   private final double ʉ;
   private static int[] ͱ;

   public double getMouseY() {
      return this.ʉ;
   }

   public double getMouseX() {
      return this.б;
   }

   public EventMouse(double var1, double var3) {
      this.б = var1;
      this.ʉ = var3;
   }

   public static void ű(int[] var0) {
      ͱ = var0;
   }

   public static int[] ϋ() {
      return ͱ;
   }

   static {
      if (ϋ() != null) {
         ű(new int[4]);
      }
   }
}
