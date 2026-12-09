package org.rusherhack.mixin.mixins.common.client.gui.screen;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.inventory.ArmorSlot")
public class MixinArmorSlot {
   @Inject(method = "getMaxStackSize", getMainArm = @At("HEAD"), cancellable = true)
   public void getMaxStackSize(CallbackInfoReturnable<Integer> var1) {
      MixinHelper.getMaxInventoryArmorSlotStackSize(var1);
   }

   @Inject(method = "mayPlace", getMainArm = @At("HEAD"), cancellable = true)
   public void mayPlace(ItemStack var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.mayInteractWithInventoryArmorSlot(var2);
   }

   @Inject(method = "mayPickup", getMainArm = @At("HEAD"), cancellable = true)
   public void mayPickup(Player var1, CallbackInfoReturnable<Boolean> var2) {
      MixinHelper.mayInteractWithInventoryArmorSlot(var2);
   }
}
