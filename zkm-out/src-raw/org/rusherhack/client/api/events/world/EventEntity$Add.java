package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import org.rusherhack.core.event.stage.Stage;

public final class EventEntity$Add extends EventEntity {
   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public EventEntity$Add(class_1297 var1) {
      class_1297 var2 = var1;
      EventEntity$Add var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(var2);
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }
}
