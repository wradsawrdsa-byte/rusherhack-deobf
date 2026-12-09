package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1313;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin({class_1297.class})
public abstract class MixinEntity {
   @Inject(
      method = {"isNoGravity"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void isNoGravity(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isNoGravity(class_1297.class.cast(this), var1);
   }

   @Shadow
   public abstract int method_5628();

   @Inject(
      method = {"turn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onTurn(double var1, double var3, CallbackInfo var5) {
      class_1297 var6 = class_1297.class.cast(this);
      MixinHelper.onTurn(var6, var1, var3, var5);
   }

   @Inject(
      method = {"push(DDD)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onPushed(double var1, double var3, double var5, CallbackInfo var7) {
      MixinHelper.onEntityPushed(class_1297.class.cast(this), var1, var3, var5, var7);
   }

   @ModifyVariable(
      method = {"move"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private class_243 onEntityMove(class_243 var1) {
      return MixinHelper.onEntityMove(class_1297.class.cast(this), var1);
   }

   @Inject(
      method = {"move"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;collide(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void preStep(class_1313 var1, class_243 var2, CallbackInfo var3) {
      MixinHelper.onEntityStep(class_1297.class.cast(this), 0.0, -1);
   }

   @Inject(
      method = {"move"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;setPos(Lnet/minecraft/world/phys/Vec3;)V"
      )}
   )
   private void onStep(class_1313 var1, class_243 var2, CallbackInfo var3, @Local(ordinal = 1) class_243 var4) {
      MixinHelper.onEntityStep(class_1297.class.cast(this), var4.field_1351, 0);
   }

   @Inject(
      method = {"move"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/profiling/ProfilerFiller;pop()V",
         ordinal = 0
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void postStep(class_1313 var1, class_243 var2, CallbackInfo var3) {
      MixinHelper.onEntityStep(class_1297.class.cast(this), 0.0, 1);
   }

   @Inject(
      method = {"move"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/Block;updateEntityMovementAfterFallOn(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;)V"
      )}
   )
   private void updateEntityAfterFallOn(class_1313 var1, class_243 var2, CallbackInfo var3, @Local class_2248 var4) {
      MixinHelper.onEntityFallOnBlock(class_1297.class.cast(this), var4);
   }

   @Inject(
      method = {"getSharedFlag"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void isFallFlying(int var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1 == 7) {
         MixinHelper.isElytraFlying(class_1309.class.cast(this), var2, -1);
      }
   }

   @Inject(
      method = {"getPose"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getEntityPose(CallbackInfoReturnable<class_4050> var1) {
      if (((class_4050)var1.getReturnValue()).equals(class_4050.field_18077)) {
         CallbackInfoReturnable var2 = new CallbackInfoReturnable("dummy", true);
         MixinHelper.isElytraFlying(class_1309.class.cast(this), var2, -1);
         if (var2.getReturnValue() != null && !(Boolean)var2.getReturnValue()) {
            var1.setReturnValue(class_4050.field_18076);
         }
      }
   }

   @Inject(
      method = {"hasPose"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void hasElytraFlyPose(class_4050 var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1 == class_4050.field_18077) {
         MixinHelper.isElytraFlying(class_1309.class.cast(this), var2, -1);
      }
   }
}
