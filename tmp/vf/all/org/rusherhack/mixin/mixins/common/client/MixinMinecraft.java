package org.rusherhack.mixin.mixins.common.client;

import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_636;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public class MixinMinecraft {
   @Unique
   private class_437 toScreen = null;

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void postStartGame(CallbackInfo var1) {
      MixinHelper.postGameStart();
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void shutdown(CallbackInfo var1) {
      MixinHelper.onGameShutdown();
   }

   @Inject(
      method = {"continueAttack"},
      at = {@At("HEAD")}
   )
   private void onContinueAttackHead(boolean var1, CallbackInfo var2) {
      MixinHelper.multiTaskHook(-1, null);
   }

   @Inject(
      method = {"continueAttack"},
      at = {@At("RETURN")}
   )
   private void onContinueAttackReturn(boolean var1, CallbackInfo var2) {
      MixinHelper.multiTaskHook(1, null);
   }

   @Redirect(
      method = {"startUseItem"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isDestroying()Z"
      ),
      require = 0
   )
   private boolean isPlayerDestroying(class_636 var1) {
      return MixinHelper.isPlayerDestroyingBlock(var1);
   }

   @Inject(
      method = {"stop"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void stop(CallbackInfo var1) {
      MixinHelper.onGameStop(var1);
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void preTick(CallbackInfo var1) {
      MixinHelper.onTick(-1);
   }

   @Inject(
      method = {"tick"},
      at = {@At("RETURN")}
   )
   private void postTick(CallbackInfo var1) {
      MixinHelper.onTick(1);
   }

   @Inject(
      method = {"resizeDisplay"},
      at = {@At("RETURN")}
   )
   private void resizeDisplay(CallbackInfo var1) {
      MixinHelper.resizeDisplay();
   }

   @Inject(
      method = {"setLevel"},
      at = {@At("HEAD")}
   )
   private void preWorldLoad(CallbackInfo var1) {
      MixinHelper.loadWorld(true);
   }

   @Inject(
      method = {"setLevel"},
      at = {@At("RETURN")}
   )
   private void postWorldLoad(CallbackInfo var1) {
      MixinHelper.loadWorld(false);
   }

   @Inject(
      method = {"setScreen"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preSetScreen(@Nullable class_437 var1, CallbackInfo var2) {
      this.toScreen = MixinHelper.onSetScreen(var1, var2, -1);
   }

   @ModifyVariable(
      method = {"setScreen"},
      at = @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Minecraft;screen:Lnet/minecraft/client/gui/screens/Screen;",
         ordinal = 0
      ),
      ordinal = 0,
      argsOnly = true
   )
   private class_437 modifyScreen(class_437 var1) {
      class_437 var2 = this.toScreen;
      if (var2 != null) {
         this.toScreen = null;
         return var2;
      } else {
         return var1;
      }
   }
}
