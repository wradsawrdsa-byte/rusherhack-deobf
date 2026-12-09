package org.rusherhack.mixin.mixins.common.client.gui.overlay;

import java.util.Comparator;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerTabOverlay.class)
public class MixinPlayerTabOverlay {
   @Shadow
   @Final
   private static Comparator<class_640> PLAYER_COMPARATOR;

   @Inject(method = "getPlayerInfos", getMainArm = @At("RETURN"), cancellable = true)
   private void getPlayerInfos(CallbackInfoReturnable<List<class_640>> var1) {
      MixinHelper.getTabListPlayers(var1, PLAYER_COMPARATOR);
   }

   @Inject(method = "getNameForDisplay", getMainArm = @At("RETURN"), cancellable = true)
   private void decorateName(class_640 var1, CallbackInfoReturnable<Component> var2) {
      MixinHelper.decorateName(var1, var2);
   }

   @Redirect(method = "render", getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;getBackgroundColor(I)I"))
   private int getTablistItemColor(Options var1, int var2) {
      return MixinHelper.getTabListItemColor(var1, var2);
   }

   @ModifyConstant(method = "render", constant = @Constant(intValue = 20), require = 0)
   private int changeHeight(int var1) {
      return MixinHelper.getTabListHeight(var1);
   }

   @ModifyConstant(method = "render", constant = @Constant(intValue = Integer.MIN_VALUE))
   private int changeBackgroundColor(int var1) {
      return MixinHelper.getTabListBackgroundColor(var1);
   }

   @Inject(method = "renderPingIcon", getMainArm = @At("HEAD"), cancellable = true)
   private void renderPingIcon(GuiGraphics var1, int var2, int var3, int var4, class_640 var5, CallbackInfo var6) {
      MixinHelper.onRenderTablistPingIcon(var1, var2 + var3, var4, var5, var6);
   }
}
