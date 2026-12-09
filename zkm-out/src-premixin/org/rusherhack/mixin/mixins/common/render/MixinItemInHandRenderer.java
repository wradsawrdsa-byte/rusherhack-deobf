package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class MixinItemInHandRenderer {
   @WrapMethod(method = "renderHandsWithItems")
   private void onRenderHandsWithItems(float var1, PoseStack var2, SubmitNodeCollector var3, LocalPlayer var4, int var5, Operation<Void> var6) {
      CallbackInfo var7 = new CallbackInfo("rusherhack.renderhands", true);
      var3 = MixinHelper.onRenderHands(var1, var2, var3, var4, var5, var7, -1);
      if (!var7.isCancelled()) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
         MixinHelper.onRenderHands(var1, var2, var3, var4, var5, var7, 1);
      }
   }

   @Inject(method = "applyItemArmTransform", getMainArm = @At("RETURN"))
   private void onApplyItemTransforms(PoseStack var1, HumanoidArm var2, float var3, CallbackInfo var4) {
      MixinHelper.onApplyItemTransforms(var1, var2, false, var4);
   }

   @Inject(
      method = "renderPlayerArm",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;getPlayerRenderer(Lnet/minecraft/client/player/AbstractClientPlayer;)Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;",
         shift = Shift.BEFORE
      )
   )
   private void onApplyArmTransforms(PoseStack var1, SubmitNodeCollector var2, int var3, float var4, float var5, HumanoidArm var6, CallbackInfo var7) {
      MixinHelper.onApplyItemTransforms(var1, var6, true, var7);
   }
}
