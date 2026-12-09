package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Pose;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(Entity.class)
public abstract class MixinEntity {
   @Inject(method = "isNoGravity", getMainArm = @At("HEAD"), cancellable = true)
   private void isNoGravity(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isNoGravity(Entity.class.cast(this), var1);
   }

   @Shadow
   public abstract int getId();

   @Inject(method = "turn", getMainArm = @At("HEAD"), cancellable = true)
   private void onTurn(double var1, double var3, CallbackInfo var5) {
      Entity var6 = Entity.class.cast(this);
      MixinHelper.onTurn(var6, var1, var3, var5);
   }

   @Inject(method = "push(DDD)V", getMainArm = @At("HEAD"), cancellable = true)
   private void onPushed(double var1, double var3, double var5, CallbackInfo var7) {
      MixinHelper.onEntityPushed(Entity.class.cast(this), var1, var3, var5, var7);
   }

   @ModifyVariable(method = "move", getMainArm = @At("HEAD"), argsOnly = true)
   private Vec3 onEntityMove(Vec3 var1) {
      return MixinHelper.onEntityMove(Entity.class.cast(this), var1);
   }

   @Inject(
      method = "move",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;collide(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;"),
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void preStep(MoverType var1, Vec3 var2, CallbackInfo var3) {
      MixinHelper.onEntityStep(Entity.class.cast(this), 0.0, -1);
   }

   @Inject(method = "move", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;setPos(Lnet/minecraft/world/phys/Vec3;)V"))
   private void onStep(MoverType var1, Vec3 var2, CallbackInfo var3, @Local(ordinal = 1) Vec3 var4) {
      MixinHelper.onEntityStep(Entity.class.cast(this), var4.y, 0);
   }

   @Inject(
      method = "move",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V", ordinal = 0),
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void postStep(MoverType var1, Vec3 var2, CallbackInfo var3) {
      MixinHelper.onEntityStep(Entity.class.cast(this), 0.0, 1);
   }

   @Inject(
      method = "move",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/Block;updateEntityMovementAfterFallOn(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;)V"
      )
   )
   private void updateEntityAfterFallOn(MoverType var1, Vec3 var2, CallbackInfo var3, @Local Block var4) {
      MixinHelper.onEntityFallOnBlock(Entity.class.cast(this), var4);
   }

   @Inject(method = "getSharedFlag", getMainArm = @At("HEAD"), cancellable = true)
   private void isFallFlying(int var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1 == 7) {
         MixinHelper.isElytraFlying(LivingEntity.class.cast(this), var2, -1);
      }
   }

   @Inject(method = "getPose", getMainArm = @At("RETURN"), cancellable = true)
   private void getEntityPose(CallbackInfoReturnable<Pose> var1) {
      if (((Pose)var1.getReturnValue()).equals(Pose.FALL_FLYING)) {
         CallbackInfoReturnable var2 = new CallbackInfoReturnable("dummy", true);
         MixinHelper.isElytraFlying(LivingEntity.class.cast(this), var2, -1);
         if (var2.getReturnValue() != null && !(Boolean)var2.getReturnValue()) {
            var1.setReturnValue(Pose.STANDING);
         }
      }
   }

   @Inject(method = "hasPose", getMainArm = @At("RETURN"), cancellable = true)
   private void hasElytraFlyPose(Pose var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1 == Pose.FALL_FLYING) {
         MixinHelper.isElytraFlying(LivingEntity.class.cast(this), var2, -1);
      }
   }
}
