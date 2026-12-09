package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.class_1657;
import net.minecraft.class_1799;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   targets = {"net.minecraft.world.inventory.ArmorSlot"}
)
public class MixinArmorSlot {
   @Inject(
      method = {"getMaxStackSize"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getMaxStackSize(CallbackInfoReturnable<Integer> var1) {
      MixinHelper.getMaxInventoryArmorSlotStackSize(var1);
   }

   @Inject(
      method = {"mayPlace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void mayPlace(class_1799 var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.mayInteractWithInventoryArmorSlot(var2);
   }

   @Inject(
      method = {"mayPickup"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void mayPickup(class_1657 var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.mayInteractWithInventoryArmorSlot(var2);
   }
}
