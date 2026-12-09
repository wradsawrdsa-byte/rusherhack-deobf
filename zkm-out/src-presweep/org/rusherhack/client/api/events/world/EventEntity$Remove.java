package org.rusherhack.client.api.events.world;

import net.minecraft.class_1297;
import net.minecraft.class_1297.class_5529;
import org.rusherhack.core.event.stage.Stage;

public final class EventEntity$Remove extends EventEntity {
   private final class_5529 GoalBlock;

   public class_5529 getReason() {
      return this.GoalBlock;
   }

   public EventEntity$Remove(class_1297 var1, class_5529 var2) {
      class_5529 var6 = var2;
      EventEntity$Remove var7 = this;
      EventEntity.Ж();
      this(var1);
      var7.GoalBlock = var6;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }
}
