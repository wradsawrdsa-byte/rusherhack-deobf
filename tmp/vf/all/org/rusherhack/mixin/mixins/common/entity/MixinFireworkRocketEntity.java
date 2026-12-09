package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1671.class})
public class MixinFireworkRocketEntity {
   @WrapOperation(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;isFallFlying()Z"
      )}
   )
   private boolean isFallFlying(class_1309 var1, Operation<Boolean> var2) {
      return var1.equals(class_310.method_1551().field_1724) && MixinHelper.stopFireworkBoost() ? false : (Boolean)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;"
      )}
   )
   private class_243 getPlayerLookAngle(class_1309 var1, Operation<class_243> var2) {
      if (!var1.equals(class_310.method_1551().field_1724)) {
         return (class_243)var2.call(new Object[]{var1});
      } else {
         class_241 var3 = var1.method_5802();
         class_241 var4 = MixinHelper.onPlayerTravel(var3, false, -1);
         var1.method_36457(var4.field_1343);
         var1.method_36456(var4.field_1342);
         class_243 var5 = (class_243)var2.call(new Object[]{var1});
         MixinHelper.onPlayerTravel(var4, false, 1);
         var1.method_36457(var3.field_1343);
         var1.method_36456(var3.field_1342);
         return var5;
      }
   }
}
