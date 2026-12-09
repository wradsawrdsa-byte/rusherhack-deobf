package org.rusherhack.mixin.mixins.common.world;

import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevelData.class)
public class MixinClientLevelData {
   @Inject(method = "getDayTime", getMainArm = @At("RETURN"), cancellable = true)
   private void getDayTime(CallbackInfoReturnable<Long> var1) {
      MixinHelper.getDayTime(var1);
   }
}
