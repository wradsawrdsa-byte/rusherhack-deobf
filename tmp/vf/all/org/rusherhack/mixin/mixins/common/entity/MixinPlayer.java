package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1657;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1657.class})
public abstract class MixinPlayer {
   @Inject(
      method = {"blockInteractionRange"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getBlockInteractionRange(CallbackInfoReturnable<Double> var1) {
      var1.setReturnValue(MixinHelper.getBlockReach((Double)var1.getReturnValue()));
   }

   @Inject(
      method = {"entityInteractionRange"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getEntityInteractionRange(CallbackInfoReturnable<Double> var1) {
      var1.setReturnValue(MixinHelper.getEntityReach((Double)var1.getReturnValue()));
   }

   @WrapMethod(
      method = {"travel"}
   )
   private void travel(class_243 var1, Operation<Void> var2) {
      class_1657 var3 = class_1657.class.cast(this);
      if (!var3.equals(class_310.method_1551().field_1724)) {
         var2.call(new Object[]{var1});
      } else {
         class_241 var4 = var3.method_5802();
         class_241 var5 = MixinHelper.onPlayerTravel(var4, false, -1);
         var3.method_36457(var5.field_1343);
         var3.method_36456(var5.field_1342);
         var2.call(new Object[]{var1});
         MixinHelper.onPlayerTravel(var5, false, 1);
         var3.method_36457(var4.field_1343);
         var3.method_36456(var4.field_1342);
      }
   }

   @Inject(
      method = {"isSecondaryUseActive"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void isSecondaryUseActive(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.forcePlaceHook(class_1657.class.cast(this), var1);
   }

   @Inject(
      method = {"isPushedByFluid"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void isPlayerPushedByFluid(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isPlayerPushedByFluid(class_1657.class.cast(this), var1);
   }
}
