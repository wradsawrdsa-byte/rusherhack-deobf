package org.rusherhack.client.api.events.render;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.rusherhack.core.event.type.Event;

public final class EventRenderEntity$State extends Event {
   public final EntityRenderState renderState;
   public final float partialTicks;
   public final Entity entity;

   public EntityRenderState getRenderState() {
      return this.renderState;
   }

   public float getPartialTicks() {
      return this.partialTicks;
   }

   public EventRenderEntity$State(Entity var1, EntityRenderState var2, float var3) {
      float var4 = var3;
      EventRenderEntity$State var5 = this;
      super();
      var5.entity = var1;
      var5.renderState = var2;
      var5.partialTicks = var4;
   }

   public Entity getEntity() {
      return this.entity;
   }
}
