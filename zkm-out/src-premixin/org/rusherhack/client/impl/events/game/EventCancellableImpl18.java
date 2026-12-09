package org.rusherhack.client.impl.events.game;

import net.minecraft.world.entity.Entity;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl18 extends EventCancellable {
   private final double member_0106;
   private final double RusherhackImpl9;
   private final Entity EventImpl10;
   private static int[] member_01F1;

   public Entity member_04AD() {
      return this.EventImpl10;
   }

   public double EventCancellableImpl10() {
      return this.RusherhackImpl9;
   }

   public double member_0520() {
      return this.member_0106;
   }

   public EventCancellableImpl18(Entity var1, double var2, double var4) {
      Entity var9 = var1;
      EventCancellableImpl18 var10 = this;
      ModuleCommand$4();
      super();
      var10.EventImpl10 = var9;
      var10.RusherhackImpl9 = var2;
      var10.member_0106 = var4;
   }

   public static void X(int[] var0) {
      member_01F1 = var0;
   }

   public static int[] ModuleCommand$4() {
      return member_01F1;
   }

   static {
      if (ModuleCommand$4() != null) {
         X(new int[4]);
      }
   }
}
