package org.rusherhack.mixin.mixins.common.render;

import net.minecraft.class_11954;
import net.minecraft.class_2338;
import org.rusherhack.mixin.duck.ExtBlockEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_11954.class})
public class MixinBlockEntityRenderState implements ExtBlockEntityRenderState {
   @Unique
   private class_2338 rusherhack$blockEntityPos = class_2338.field_10980;
   @Unique
   private float rusherhack$partialTick = 0.0F;

   @Override
   public class_2338 rusherhack$getBlockEntityPos() {
      return this.rusherhack$blockEntityPos;
   }

   @Override
   public void rusherhack$setBlockEntityPos(class_2338 var1) {
      this.rusherhack$blockEntityPos = var1;
   }

   @Override
   public float rusherhack$getPartialTick() {
      return this.rusherhack$partialTick;
   }

   @Override
   public void rusherhack$setPartialTick(float var1) {
      this.rusherhack$partialTick = var1;
   }
}
