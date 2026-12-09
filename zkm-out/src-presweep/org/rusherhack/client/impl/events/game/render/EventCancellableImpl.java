package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl extends EventCancellable {
   private final float Ӕ;
   private final class_4587 Є;
   private class_11659 Р;

   public void EventCancellable$2(class_11659 var1) {
      class_11659 var9 = var1;
      EventCancellableImpl var10 = this;
      class_11659 var8 = var9;
      var10.Р = var8;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_11659 Õ() {
      return this.Р;
   }

   public class_4587 Rusherhack$130() {
      return this.Є;
   }

   public float Ǵ() {
      return this.Ӕ;
   }

   public EventCancellableImpl(class_4587 var1, float var2, class_11659 var3) {
      class_11659 var11 = var3;
      EventCancellableImpl var12 = this;
      super();
      var12.Є = var1;
      var12.Ӕ = var2;
      class_11659 var10 = var11;
      var12.Р = var10;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
