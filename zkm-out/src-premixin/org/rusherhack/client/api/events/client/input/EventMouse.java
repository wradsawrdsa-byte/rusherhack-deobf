package org.rusherhack.client.api.events.client.input;

import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventMouse extends EventCancellable {
   private final double member_0431;
   private final double C_0289;
   private static int[] member_0371;

   public double getMouseY() {
      return this.C_0289;
   }

   public double getMouseX() {
      return this.member_0431;
   }

   public EventMouse(double var1, double var3) {
      this.member_0431 = var1;
      this.C_0289 = var3;
   }

   public static void C_0171(int[] var0) {
      member_0371 = var0;
   }

   public static int[] Renderer3DImpl() {
      return member_0371;
   }

   static {
      if (Renderer3DImpl() != null) {
         C_0171(new int[4]);
      }
   }
}
