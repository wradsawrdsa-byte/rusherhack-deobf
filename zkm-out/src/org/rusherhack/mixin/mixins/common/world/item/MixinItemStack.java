package org.rusherhack.mixin.mixins.common.world.item;

import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item.TooltipContext;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class MixinItemStack {
   @Inject(method = "getTooltipLines", getMainArm = @At("RETURN"), cancellable = true)
   private void getItemTooltipLines(class_9635 var1, @Nullable Player var2, TooltipFlag var3, CallbackInfoReturnable<List<Component>> var4) {
      MixinHelper.getItemTooltip(ItemStack.class.cast(this), var4);
   }
}
