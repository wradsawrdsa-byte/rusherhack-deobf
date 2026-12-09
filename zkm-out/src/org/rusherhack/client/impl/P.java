package org.rusherhack.client.impl;

import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.ClientInput;

public final class gatherChunkSourceStats extends ClientInput {
   @Override
   public void tick() {
      class_10185 var7 = class_10185.EMPTY;
      this.keyPresses = var7;
      Vec2 var8 = Vec2.ZERO;
      this.moveVector = var8;
      super.tick();
   }
}
