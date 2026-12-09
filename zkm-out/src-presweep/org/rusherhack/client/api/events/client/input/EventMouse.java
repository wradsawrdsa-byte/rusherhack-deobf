package org.rusherhack.client.api.events.client.input;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventMouse extends EventCancellable {
   private final double б;
   private final double C_0289;
   private static int[] ͱ;

   public double getMouseY() {
      return this.C_0289;
   }

   public double getMouseX() {
      return this.б;
   }

   public EventMouse(double var1, double var3) {
      this.б = var1;
      this.C_0289 = var3;
   }

   public static void ű(int[] var0) {
      ͱ = var0;
   }

   public static int[] Renderer3DImpl() {
      return ͱ;
   }

   static {
      if (Renderer3DImpl() != null) {
         ű(new int[4]);
      }
   }
}
