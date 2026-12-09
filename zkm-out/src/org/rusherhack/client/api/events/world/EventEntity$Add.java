package org.rusherhack.client.api.events.world;

import net.minecraft.world.entity.Entity;
import org.rusherhack.core.event.stage.Stage;

public final class EventEntity$Add extends EventEntity {
   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public EventEntity$Add(Entity var1) {
      Entity var2 = var1;
      EventEntity$Add var3 = this;
      this(var2);
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }
}
