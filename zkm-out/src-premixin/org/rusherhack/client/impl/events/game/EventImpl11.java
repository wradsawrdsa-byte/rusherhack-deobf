package org.rusherhack.client.impl.events.game;

import net.minecraft.world.level.block.Block;
import org.rusherhack.core.event.type.Event;

public final class EventImpl11 extends Event {
   private float member_056E;
   private final Block member_041F;

   public EventImpl11(Block var1, float var2) {
      float var10 = var2;
      EventImpl11 var11 = this;
      super();
      var11.member_041F = var1;
      float var9 = var10;
      var11.member_056E = var9;
   }

   public void C_0121(float var1) {
      float var9 = var1;
      EventImpl11 var10 = this;
      float var8 = var9;
      var10.member_056E = var8;
   }

   public Block Module_B413A4() {
      return this.member_041F;
   }

   public float ResizeableWindowImpl7() {
      return this.member_056E;
   }
}
