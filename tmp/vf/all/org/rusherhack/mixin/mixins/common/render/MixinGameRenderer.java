package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_765;
import net.minecraft.class_9779;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public class MixinGameRenderer {
   @Shadow
   @Final
   private class_310 field_4015;
   @Shadow
   @Final
   private class_4184 field_18765;
   @Shadow
   @Final
   private class_765 field_4028;

   @Inject(
      method = {"pick(F)V"},
      at = {@At("RETURN")}
   )
   private void updateHitResult(float var1, CallbackInfo var2) {
      MixinHelper.onUpdateHitResult(var1);
   }

   @Redirect(
      method = {"pick(F)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getCameraEntity()Lnet/minecraft/world/entity/Entity;"
      ),
      require = 0
   )
   private class_1297 getCameraEntity(class_310 var1) {
      return MixinHelper.getCameraEntityForPick(var1);
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;",
         ordinal = 3,
         shift = Shift.BEFORE
      )}
   )
   private void onPreRender2D(class_9779 var1, boolean var2, CallbackInfo var3, @Local class_332 var4) {
      MixinHelper.onRender2D(var4, var1.method_60637(false), -1);
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
         shift = Shift.BEFORE
      )}
   )
   private void onPostRender2D(class_9779 var1, boolean var2, CallbackInfo var3, @Local class_332 var4) {
      MixinHelper.onRender2D(var4, var1.method_60637(false), 1);
   }

   @WrapOperation(
      method = {"updateCamera"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;ZZF)V"
      )}
   )
   private void onCameraSetup(class_4184 var1, class_1937 var2, class_1297 var3, boolean var4, boolean var5, float var6, Operation<Void> var7) {
      MixinHelper.onCameraSetup(this.field_18765, this.field_4015.method_1560(), -1);
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      MixinHelper.onCameraSetup(this.field_18765, this.field_4015.method_1560(), 1);
   }

   @Inject(
      method = {"getFov"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getFov(class_4184 var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      MixinHelper.getCameraFov(var1, var2, var3, var4);
   }

   @Inject(
      method = {"bobHurt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bobHurt(class_4587 var1, float var2, CallbackInfo var3) {
      MixinHelper.onViewTransform(var3, 2);
   }

   @Inject(
      method = {"bobView"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bobView(class_4587 var1, float var2, CallbackInfo var3) {
      MixinHelper.onViewTransform(var3, 1);
   }

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V",
         shift = Shift.BEFORE
      )}
   )
   private void postRender3D(class_9779 var1, boolean var2, CallbackInfo var3) {
      MixinHelper.onRender3D(new class_4587(), var1.method_60637(false), 1);
   }

   @WrapMethod(
      method = {"renderLevel"}
   )
   private void onRenderLevel(class_9779 var1, Operation<Void> var2) {
      MixinHelper.onRenderLevel(var1, this.field_4028, var2);
   }
}
