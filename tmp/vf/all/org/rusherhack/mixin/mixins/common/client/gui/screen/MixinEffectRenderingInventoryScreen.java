package org.rusherhack.mixin.mixins.common.client.gui.screen;

import java.util.Collection;
import net.minecraft.class_1293;
import net.minecraft.class_332;
import net.minecraft.class_485;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_485.class})
public class MixinEffectRenderingInventoryScreen {
   @Inject(
      method = {"renderEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderInventoryEffects(class_332 var1, Collection<class_1293> var2, int var3, int var4, int var5, int var6, int var7, CallbackInfo var8) {
      MixinHelper.onRenderOverlay(var8, 8);
   }
}
