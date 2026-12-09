package org.rusherhack.client.impl.events.game.render;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.Camera;
import org.rusherhack.core.event.stage.Stage;

public final class Render$17 extends EventImpl2 {
   private Entity C_01DC;

   public Entity member_0284() {
      return this.C_01DC;
   }

   public Render$17(Camera var1, Entity var2) {
      Entity var10 = var2;
      Render$17 var11 = this;
      this(var1);
      Entity var9 = var10;
      var11.C_01DC = var9;
   }

   public void Module_B25C0B(Entity var1) {
      Entity var9 = var1;
      Render$17 var10 = this;
      Entity var8 = var9;
      var10.C_01DC = var8;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
