package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireworkRocketEntity.class)
public class MixinFireworkRocketEntity {
   @WrapOperation(method = "tick", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isFallFlying()Z"))
   private boolean isFallFlying(LivingEntity var1, Operation<Boolean> var2) {
      return var1.equals(Minecraft.getInstance().player) && MixinHelper.stopFireworkBoost() ? false : (Boolean)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = "tick",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;")
   )
   private Vec3 getPlayerLookAngle(LivingEntity var1, Operation<Vec3> var2) {
      if (!var1.equals(Minecraft.getInstance().player)) {
         return (Vec3)var2.call(new Object[]{var1});
      }

      Vec2 var3 = var1.getRotationVector();
      Vec2 var4 = MixinHelper.onPlayerTravel(var3, false, -1);
      var1.setXRot(var4.x);
      var1.setYRot(var4.y);
      Vec3 var5 = (Vec3)var2.call(new Object[]{var1});
      MixinHelper.onPlayerTravel(var4, false, 1);
      var1.setXRot(var3.x);
      var1.setYRot(var3.y);
      return var5;
   }
}
