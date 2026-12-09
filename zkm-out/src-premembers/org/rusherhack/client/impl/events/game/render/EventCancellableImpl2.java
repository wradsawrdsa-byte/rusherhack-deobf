package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1735;
import net.minecraft.class_332;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl2 extends EventCancellable {
   private final class_332 GlobalsImpl14;
   private final class_1735 RusherhackImpl4;

   public class_1735 GlobalsImpl5() {
      return this.RusherhackImpl4;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public class_332 Module_B2AB97() {
      return this.GlobalsImpl14;
   }

   public EventCancellableImpl2(class_332 var1, class_1735 var2) {
      class_1735 var3 = var2;
      EventCancellableImpl2 var4 = this;
      super();
      var4.GlobalsImpl14 = var1;
      var4.RusherhackImpl4 = var3;
   }
}
