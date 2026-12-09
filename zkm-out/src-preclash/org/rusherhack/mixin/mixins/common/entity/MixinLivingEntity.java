package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = LivingEntity.class, priority = 999)
public class MixinLivingEntity {
   @Unique
   private ItemStack rh_useItem;

   @Inject(method = "getCurrentSwingDuration", getMainArm = @At("RETURN"), cancellable = true)
   private void getSwingSpeed(CallbackInfoReturnable<Integer> var1) {
      MixinHelper.getSwingSpeed(LivingEntity.class.cast(this), var1);
   }

   @Inject(
      method = "completeUsingItem",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;",
         shift = Shift.BEFORE
      )
   )
   private void onCompleteUsingItemPre(CallbackInfo var1) {
      LivingEntity var2 = LivingEntity.class.cast(this);
      this.rh_useItem = var2.getUseItem();
      MixinHelper.onCompleteUsingItem(var2, this.rh_useItem, -1);
   }

   @Inject(
      method = "completeUsingItem",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;",
         shift = Shift.AFTER
      )
   )
   private void onCompleteUsingItemOn(CallbackInfo var1) {
      MixinHelper.onCompleteUsingItem(LivingEntity.class.cast(this), this.rh_useItem, 0);
   }

   @Inject(method = "completeUsingItem", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;stopUsingItem()V", shift = Shift.AFTER))
   private void onCompleteUsingItemPost(CallbackInfo var1) {
      MixinHelper.onCompleteUsingItem(LivingEntity.class.cast(this), this.rh_useItem, 1);
   }

   @Inject(method = "isFallFlying", getMainArm = @At("RETURN"), cancellable = true)
   private void isFallFlying(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isElytraFlying(LivingEntity.class.cast(this), var1, 0);
   }

   @WrapMethod(method = "jumpFromGround")
   private void onJumpFromGround(Operation<Void> var1) {
      LivingEntity var2 = LivingEntity.class.cast(this);
      if (!var2.equals(Minecraft.getInstance().player)) {
         var1.call(new Object[0]);
      } else {
         Vec2 var3 = var2.getRotationVector();
         Vec2 var4 = MixinHelper.onPlayerTravel(var3, true, -1);
         var2.setXRot(var4.x);
         var2.setYRot(var4.y);
         var1.call(new Object[0]);
         MixinHelper.onPlayerTravel(var4, true, 1);
         var2.setXRot(var3.x);
         var2.setYRot(var3.y);
      }
   }

   @Inject(method = "spawnItemParticles", getMainArm = @At("HEAD"), cancellable = true)
   private void spawnItemParticles(ItemStack var1, int var2, CallbackInfo var3) {
      MixinHelper.spawnItemParticles(var1, var3);
   }

   @ModifyArgs(
      method = "checkAutoSpinAttack",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;scale(D)Lnet/minecraft/world/phys/Vec3;"),
      require = 0
   )
   private void modifyTridentCollision(Args var1) {
      MixinHelper.modifyTridentCollision(var1, LivingEntity.class.cast(this));
   }

   @Inject(method = "maxUpStep", getMainArm = @At("RETURN"), cancellable = true)
   private void onMaxUpStep(CallbackInfoReturnable<Float> var1) {
      MixinHelper.getEntityStepHeight(LivingEntity.class.cast(this), var1);
   }
}
