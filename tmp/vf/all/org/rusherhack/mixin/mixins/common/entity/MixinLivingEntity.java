package org.rusherhack.mixin.mixins.common.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_241;
import net.minecraft.class_310;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(
   value = {class_1309.class},
   priority = 999
)
public class MixinLivingEntity {
   @Unique
   private class_1799 rh_useItem;

   @Inject(
      method = {"getCurrentSwingDuration"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getSwingSpeed(CallbackInfoReturnable<Integer> var1) {
      MixinHelper.getSwingSpeed(class_1309.class.cast(this), var1);
   }

   @Inject(
      method = {"completeUsingItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;",
         shift = Shift.BEFORE
      )}
   )
   private void onCompleteUsingItemPre(CallbackInfo var1) {
      class_1309 var2 = class_1309.class.cast(this);
      this.rh_useItem = var2.method_6030();
      MixinHelper.onCompleteUsingItem(var2, this.rh_useItem, -1);
   }

   @Inject(
      method = {"completeUsingItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;finishUsingItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/item/ItemStack;",
         shift = Shift.AFTER
      )}
   )
   private void onCompleteUsingItemOn(CallbackInfo var1) {
      MixinHelper.onCompleteUsingItem(class_1309.class.cast(this), this.rh_useItem, 0);
   }

   @Inject(
      method = {"completeUsingItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;stopUsingItem()V",
         shift = Shift.AFTER
      )}
   )
   private void onCompleteUsingItemPost(CallbackInfo var1) {
      MixinHelper.onCompleteUsingItem(class_1309.class.cast(this), this.rh_useItem, 1);
   }

   @Inject(
      method = {"isFallFlying"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void isFallFlying(CallbackInfoReturnable<Boolean> var1) {
      MixinHelper.isElytraFlying(class_1309.class.cast(this), var1, 0);
   }

   @WrapMethod(
      method = {"jumpFromGround"}
   )
   private void onJumpFromGround(Operation<Void> var1) {
      class_1309 var2 = class_1309.class.cast(this);
      if (!var2.equals(class_310.method_1551().field_1724)) {
         var1.call(new Object[0]);
      } else {
         class_241 var3 = var2.method_5802();
         class_241 var4 = MixinHelper.onPlayerTravel(var3, true, -1);
         var2.method_36457(var4.field_1343);
         var2.method_36456(var4.field_1342);
         var1.call(new Object[0]);
         MixinHelper.onPlayerTravel(var4, true, 1);
         var2.method_36457(var3.field_1343);
         var2.method_36456(var3.field_1342);
      }
   }

   @Inject(
      method = {"spawnItemParticles"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void spawnItemParticles(class_1799 var1, int var2, CallbackInfo var3) {
      MixinHelper.spawnItemParticles(var1, var3);
   }

   @ModifyArgs(
      method = {"checkAutoSpinAttack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/phys/Vec3;scale(D)Lnet/minecraft/world/phys/Vec3;"
      ),
      require = 0
   )
   private void modifyTridentCollision(Args var1) {
      MixinHelper.modifyTridentCollision(var1, class_1309.class.cast(this));
   }

   @Inject(
      method = {"maxUpStep"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onMaxUpStep(CallbackInfoReturnable<Float> var1) {
      MixinHelper.getEntityStepHeight((class_1297)class_1309.class.cast(this), var1);
   }
}
