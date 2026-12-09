package org.rusherhack.client.api.events.world;

import net.minecraft.class_1923;
import net.minecraft.class_2818;
import org.rusherhack.core.event.stage.Stage;

public final class EventChunk$Load extends EventChunk {
   private final class_2818 r;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public class_2818 getChunk() {
      return this.r;
   }

   public EventChunk$Load(class_1923 var1, class_2818 var2) {
      class_2818 var6 = var2;
      EventChunk$Load var7 = this;
      EventEntity.Ж();
      var7./* $VF: Unable to resugar constructor */<init>(var1);
      var7.r = var6;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }
}
