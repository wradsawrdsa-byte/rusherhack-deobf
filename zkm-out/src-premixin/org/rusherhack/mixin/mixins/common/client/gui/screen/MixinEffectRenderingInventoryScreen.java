package org.rusherhack.mixin.mixins.common.client.gui.screen;

import java.util.Collection;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EffectsInInventory.class)
public class MixinEffectRenderingInventoryScreen {
   @Inject(method = "renderEffects", getMainArm = @At("HEAD"), cancellable = true)
   private void onRenderInventoryEffects(GuiGraphics var1, Collection<MobEffectInstance> var2, int var3, int var4, int var5, int var6, int var7, CallbackInfo var8) {
      MixinHelper.onRenderOverlay(var8, 8);
   }
}
