package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_11659;
import net.minecraft.class_11954;
import net.minecraft.class_12075;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import net.minecraft.class_824;
import net.minecraft.class_11683.class_11792;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_824.class})
public class MixinBlockEntityRenderDispatcher {
   @Inject(
      method = {"tryExtractRenderState"},
      at = {@At("RETURN")}
   )
   private <E extends class_2586, S extends class_11954> void tryExtractRenderState(
      E var1, float var2, @Nullable class_11792 var3, CallbackInfoReturnable<S> var4
   ) {
      if (var4.getReturnValue() != null) {
         MixinHelper.setBlockEntityRenderStateBlockEntity((class_11954)var4.getReturnValue(), var1, var2);
      }
   }

   @WrapMethod(
      method = {"submit"}
   )
   private void onSubmit(class_11954 var1, class_4587 var2, class_11659 var3, class_12075 var4, Operation<Void> var5) {
      class_2586 var6 = MixinHelper.getBlockEntityRenderStateBlockEntity(var1);
      if (var6 == null) {
         var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         EventRenderBlockEntity var7 = MixinHelper.onRenderBlockEntity(var6, var1, var2, var3, -1);
         if (!var7.isCancelled()) {
            EventRenderBlockEntity var8 = MixinHelper.onRenderBlockEntity(var6, var1, var2, var3, 0);
            if (!var8.isCancelled()) {
               var5.call(new Object[]{var1, var2, var8.getNodeCollector() != null ? var8.getNodeCollector() : var3, var4});
               MixinHelper.onRenderBlockEntity(var6, var1, var2, var3, 1);
            }
         }
      }
   }
}
