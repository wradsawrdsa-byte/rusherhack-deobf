package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
public class MixinEntityRenderState implements ExtEntityRenderState {
   @Unique
   private int rusherhack$entityId = -1;
   @Unique
   private float rusherhack$partialTick = 0.0F;
   @Unique
   private boolean rusherhack$shouldRenderModel = true;

   @Override
   public int rusherhack$getEntityId() {
      return this.rusherhack$entityId;
   }

   @Override
   public void rusherhack$setEntityId(int var1) {
      this.rusherhack$entityId = var1;
   }

   @Override
   public float rusherhack$getPartialTick() {
      return this.rusherhack$partialTick;
   }

   @Override
   public void rusherhack$setPartialTick(float var1) {
      this.rusherhack$partialTick = var1;
   }

   @Override
   public boolean rusherhack$shouldRenderModel() {
      return this.rusherhack$shouldRenderModel;
   }

   @Override
   public void rusherhack$setShouldRenderModel(boolean var1) {
      this.rusherhack$shouldRenderModel = var1;
   }
}
