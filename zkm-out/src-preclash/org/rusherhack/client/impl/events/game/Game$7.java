package org.rusherhack.client.impl.events.game;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.rusherhack.core.event.stage.Stage;

public final class Game$7 extends EventCancellableImpl19 {
   public Game$7(BlockPos var1, Direction var2) {
      Direction var3 = var2;
      Game$7 var4 = this;
      this(var1, var3);
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
