package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_897.class})
public class MixinEntityRenderer<T extends class_1297, S extends class_10017> {
   @Inject(
      method = {"submitNameTag"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preSubmitNametag(S var1, class_4587 var2, class_11659 var3, class_12075 var4, CallbackInfo var5) {
      if (var1.field_53337 != null) {
         var1.field_53337 = MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.field_53337, var2, var3, var1.field_61820, var5, -1);
      }
   }

   @Inject(
      method = {"submitNameTag"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void postSubmitNametag(S var1, class_4587 var2, class_11659 var3, class_12075 var4, CallbackInfo var5) {
      if (var1.field_53337 != null) {
         MixinHelper.onRenderEntityNametag(MixinHelper.getCurrentRenderEntity(), var1.field_53337, var2, var3, var1.field_61820, var5, 1);
      }
   }

   @Inject(
      method = {"shouldShowName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void shouldShowName(T var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      MixinHelper.shouldShowEntityNametag(var1, var4);
   }

   @Inject(
      method = {"createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;"},
      at = {@At("RETURN")}
   )
   private void extractRenderState(T var1, float var2, CallbackInfoReturnable<class_10017> var3) {
      MixinHelper.onRenderEntityState(var1, var2, var3);
   }
}
