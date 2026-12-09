package org.rusherhack.mixin.mixins.common.render.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import net.minecraft.class_898;
import org.rusherhack.mixin.MixinHelper;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public class MixinEntityRenderDispatcher<E extends class_1297, S extends class_10017> {
   @Inject(
      method = {"extractEntity"},
      at = {@At("RETURN")}
   )
   private void extractEntity(E var1, float var2, CallbackInfoReturnable<class_10017> var3) {
      MixinHelper.setEntityRenderStateEntity((class_10017)var3.getReturnValue(), var1, var2);
   }

   @Inject(
      method = {"submit"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preSubmit(class_10017 var1, class_12075 var2, double var3, double var5, double var7, class_4587 var9, class_11659 var10, CallbackInfo var11) {
      class_1297 var12 = MixinHelper.getEntityRenderStateEntity(var1);
      if (var12 != null) {
         boolean var13 = MixinHelper.onRenderEntity(var12, var1, var3, var5, var7, var9, var10, var11, -1);
         if (var1 instanceof ExtEntityRenderState var14) {
            var14.rusherhack$setShouldRenderModel(var13);
         }
      }
   }

   @Inject(
      method = {"submit"},
      at = {@At("RETURN")}
   )
   private void postSubmit(class_10017 var1, class_12075 var2, double var3, double var5, double var7, class_4587 var9, class_11659 var10, CallbackInfo var11) {
      class_1297 var12 = MixinHelper.getEntityRenderStateEntity(var1);
      if (var12 != null) {
         MixinHelper.onRenderEntity(var12, var1, var3, var5, var7, var9, var10, var11, 1);
      }
   }

   @WrapOperation(
      method = {"submit"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;submit(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V"
      )}
   )
   private void submit(class_897<?, ?> var1, class_10017 var2, class_4587 var3, class_11659 var4, class_12075 var5, Operation<Void> var6) {
      class_1297 var7 = MixinHelper.getEntityRenderStateEntity(var2);
      if (var7 == null) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         class_11659 var8 = MixinHelper.onRenderEntityMain(var7, var2, var3, var4);
         if (var2 instanceof ExtEntityRenderState var9 && !var9.rusherhack$shouldRenderModel()) {
            return;
         }

         var6.call(new Object[]{var1, var2, var3, var8, var5});
      }
   }
}
