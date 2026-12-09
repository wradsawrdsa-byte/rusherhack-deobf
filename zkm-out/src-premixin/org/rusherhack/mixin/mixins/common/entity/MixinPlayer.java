package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class MixinPlayer {
   @Inject(method = "blockInteractionRange", getMainArm = @At("RETURN"), cancellable = true)
   private void getBlockInteractionRange(CallbackInfoReturnable<Double> var1) {
      var1.setReturnValue(MixinHelper.getBlockReach((Double)var1.getReturnValue()));
   }

   @Inject(method = "entityInteractionRange", getMainArm = @At("RETURN"), cancellable = true)
   private void getEntityInteractionRange(CallbackInfoReturnable<Double> var1) {
      var1.setReturnValue(MixinHelper.getEntityReach((Double)var1.getReturnValue()));
   }

   @WrapMethod(method = "travel")
   private void travel(Vec3 var1, Operation<Void> var2) {
      Player var3 = Player.class.cast(this);
      if (!var3.equals(Minecraft.getInstance().player)) {
         var2.call(new Object[]{var1});
      } else {
         Vec2 var4 = var3.getRotationVector();
         Vec2 var5 = MixinHelper.onPlayerTravel(var4, false, -1);
         var3.setXRot(var5.x);
         var3.setYRot(var5.y);
         var2.call(new Object[]{var1});
         MixinHelper.onPlayerTravel(var5, false, 1);
         var3.setXRot(var4.x);
         var3.setYRot(var4.y);
      }
   }

   @Inject(method = "isSecondaryUseActive", getMainArm = @At("RETURN"), cancellable = true)
   private void isSecondaryUseActive(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.forcePlaceHook(Player.class.cast(this), var1);
   }

   @Inject(method = "isPushedByFluid", getMainArm = @At("HEAD"), cancellable = true)
   private void isPlayerPushedByFluid(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isPlayerPushedByFluid(Player.class.cast(this), var1);
   }
}
