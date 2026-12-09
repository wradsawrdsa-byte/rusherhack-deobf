package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public class MixinAvatarRenderer {
   @Inject(
      method = {"submitNameTag"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preSubmitNametag(class_10055 var1, class_4587 var2, class_11659 var3, class_12075 var4, CallbackInfo var5) {
      if (var1.field_53337 != null) {
         var1.field_53337 = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.field_53337, var2, var3, var1.field_61820, var5, -1);
      }
   }

   @Inject(
      method = {"submitNameTag"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postSubmitNametag(class_10055 var1, class_4587 var2, class_11659 var3, class_12075 var4, CallbackInfo var5) {
      if (var1.field_53337 != null) {
         MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.field_53337, var2, var3, var1.field_61820, var5, 1);
      }
   }

   @Redirect(
      method = {"extractFlightData"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/phys/Vec3;horizontalDistanceSqr()D"
      )
   )
   private double getSpin(class_243 var1) {
      return MixinHelper.shouldCancelElytraSpin() ? 0.0 : var1.method_37268();
   }
}
