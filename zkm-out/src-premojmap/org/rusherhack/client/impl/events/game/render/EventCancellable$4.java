package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_332;
import net.minecraft.class_342;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellable$4 extends EventCancellable {
   private final class_342 member_00CB;
   private final class_332 member_010F;

   public EventCancellable$4(class_332 var1, class_342 var2) {
      class_342 var3 = var2;
      EventCancellable$4 var4 = this;
      super();
      var4.member_010F = var1;
      var4.member_00CB = var3;
   }

   public class_332 CommandImpl18() {
      return this.member_010F;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public class_342 RusherhackImpl42() {
      return this.member_00CB;
   }
}
