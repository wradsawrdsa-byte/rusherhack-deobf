package org.rusherhack.mixin.mixins.common.entity;

import net.minecraft.class_10255;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10255.class})
public class MixinAbstractBoat {
   @Inject(
      method = {"setInput"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void setInput(boolean var1, boolean var2, boolean var3, boolean var4, CallbackInfo var5) {
      MixinHelper.setBoatInput(class_10255.class.cast(this), var3, var4, var5);
   }
}
