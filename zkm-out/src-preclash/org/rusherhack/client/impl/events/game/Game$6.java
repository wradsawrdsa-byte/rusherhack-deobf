package org.rusherhack.client.impl.events.game;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.rusherhack.core.event.stage.Stage;

public final class Game$6 extends EventCancellableImpl19 {
   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public Game$6(BlockPos var1, Direction var2) {
      Direction var3 = var2;
      Game$6 var4 = this;
      this(var1, var3);
   }
}
