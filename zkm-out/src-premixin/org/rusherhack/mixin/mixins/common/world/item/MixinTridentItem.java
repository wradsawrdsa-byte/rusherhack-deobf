package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TridentItem.class)
public class MixinTridentItem {
   @Unique
   private boolean rusherhack$oldInWater;

   @Inject(method = "use", getMainArm = @At("HEAD"))
   private void preUseTrident(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (var2 == Minecraft.getInstance().player) {
         this.rusherhack$oldInWater = var2.isInWater();
         if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity var5 = (IMixinEntity)var2;
            var5.setTouchingWater(true);
         }
      }
   }

   @Inject(method = "use", getMainArm = @At("RETURN"))
   private void postUseTrident(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (var2 == Minecraft.getInstance().player) {
         IMixinEntity var5 = (IMixinEntity)var2;
         var5.setTouchingWater(this.rusherhack$oldInWater);
      }
   }

   @Inject(method = "releaseUsing", getMainArm = @At("HEAD"))
   private void preReleaseUsingTrident(ItemStack var1, Level var2, LivingEntity var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == Minecraft.getInstance().player) {
         this.rusherhack$oldInWater = var3.isInWater();
         if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity var6 = (IMixinEntity)var3;
            var6.setTouchingWater(true);
         }
      }
   }

   @Inject(method = "releaseUsing", getMainArm = @At("RETURN"))
   private void postReleaseUsingTrident(ItemStack var1, Level var2, LivingEntity var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == Minecraft.getInstance().player) {
         IMixinEntity var6 = (IMixinEntity)var3;
         var6.setTouchingWater(this.rusherhack$oldInWater);
      }
   }

   @ModifyVariable(method = "releaseUsing", getMainArm = @At("HEAD"), ordinal = 0, argsOnly = true)
   private int modifyTimeCharged(int var1) {
      return MixinHelper.shouldInstantTrident() ? 0 : var1;
   }
}
