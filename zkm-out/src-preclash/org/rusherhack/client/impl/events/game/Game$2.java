package org.rusherhack.client.impl.events.game;

import net.minecraft.world.entity.LivingEntity;
import org.rusherhack.core.event.stage.Stage;

public final class Game$2 extends EventImpl5 {
   public Game$2(LivingEntity var1, float var2) {
      float var3 = var2;
      Game$2 var4 = this;
      this(var1, var3);
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.ON;
   }

   public void Rusherhack$155(float var1) {
      float var9 = var1;
      Game$2 var10 = this;
      float var8 = var9;
      var10.field_039B = var8;
   }
}
