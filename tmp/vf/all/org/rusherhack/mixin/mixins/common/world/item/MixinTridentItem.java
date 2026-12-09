package org.rusherhack.mixin.mixins.common.world.item;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1835.class})
public class MixinTridentItem {
   @Unique
   private boolean rusherhack$oldInWater;

   @Inject(
      method = {"use"},
      at = {@At("HEAD")}
   )
   private void preUseTrident(class_1937 var1, class_1657 var2, class_1268 var3, CallbackInfoReturnable<class_1269> var4) {
      if (var2 == class_310.method_1551().field_1724) {
         this.rusherhack$oldInWater = var2.method_5799();
         if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity var5 = (IMixinEntity)var2;
            var5.setTouchingWater(true);
         }
      }
   }

   @Inject(
      method = {"use"},
      at = {@At("RETURN")}
   )
   private void postUseTrident(class_1937 var1, class_1657 var2, class_1268 var3, CallbackInfoReturnable<class_1269> var4) {
      if (var2 == class_310.method_1551().field_1724) {
         IMixinEntity var5 = (IMixinEntity)var2;
         var5.setTouchingWater(this.rusherhack$oldInWater);
      }
   }

   @Inject(
      method = {"releaseUsing"},
      at = {@At("HEAD")}
   )
   private void preReleaseUsingTrident(class_1799 var1, class_1937 var2, class_1309 var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == class_310.method_1551().field_1724) {
         this.rusherhack$oldInWater = var3.method_5799();
         if (MixinHelper.shouldTridentBoost()) {
            IMixinEntity var6 = (IMixinEntity)var3;
            var6.setTouchingWater(true);
         }
      }
   }

   @Inject(
      method = {"releaseUsing"},
      at = {@At("RETURN")}
   )
   private void postReleaseUsingTrident(class_1799 var1, class_1937 var2, class_1309 var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == class_310.method_1551().field_1724) {
         IMixinEntity var6 = (IMixinEntity)var3;
         var6.setTouchingWater(this.rusherhack$oldInWater);
      }
   }

   @ModifyVariable(
      method = {"releaseUsing"},
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true
   )
   private int modifyTimeCharged(int var1) {
      return MixinHelper.shouldInstantTrident() ? 0 : var1;
   }
}
