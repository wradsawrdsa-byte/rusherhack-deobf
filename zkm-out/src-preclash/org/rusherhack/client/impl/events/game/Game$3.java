package org.rusherhack.client.impl.events.game;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.core.event.stage.Stage;

public final class Game$3 extends EventCancellableImpl19 {
   private final int n;
   private final BlockState member_01FE;

   public int Module_A373A4() {
      return this.n;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public Game$3(BlockPos var1, BlockState var2, int var3) {
      int var4 = var3;
      Game$3 var5 = this;
      this(var1, null);
      var5.member_01FE = var2;
      var5.n = var4;
   }

   public BlockState member_01B1() {
      return this.member_01FE;
   }
}
