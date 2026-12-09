package org.rusherhack.client.api.events.player;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

public final class EventMove$FallOnBlock extends EventMove {
   private final Block member_0394;

   public Block getBlock() {
      return this.member_0394;
   }

   public EventMove$FallOnBlock(Block var1, Vec3 var2) {
      Vec3 var3 = var2;
      EventMove$FallOnBlock var4 = this;
      this(var3);
      var4.member_0394 = var1;
   }
}
