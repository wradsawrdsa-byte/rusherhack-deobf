package org.rusherhack.mixin.mixins.common.client.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.DeltaTracker;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class MixinGui {
   @Shadow
   @Final
   private DebugScreenOverlay debugOverlay;

   @Inject(
      method = "render",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderBossOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
         shift = Shift.BEFORE
      )
   )
   private void onRenderHud(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      MixinHelper.onRender2D(var1, var2.getGameTimeDeltaPartialTick(false), 0);
   }

   @Inject(method = "renderTextureOverlay", getMainArm = @At("HEAD"), cancellable = true)
   private void onRenderTextureOverlay(GuiGraphics var1, Identifier var2, float var3, CallbackInfo var4) {
      MixinHelper.onRenderOverlay(var4, 0);
   }

   @Inject(method = "renderPortalOverlay", getMainArm = @At("HEAD"), cancellable = true)
   private void onRenderPortalOverlay(GuiGraphics var1, float var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 1);
   }

   @Inject(method = "renderEffects", getMainArm = @At("HEAD"), cancellable = true)
   private void onRenderPotionEffects(GuiGraphics var1, DeltaTracker var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 3);
   }

   @Inject(method = "displayScoreboardSidebar", getMainArm = @At("HEAD"), cancellable = true)
   private void onRenderScoreboardSidebar(CallbackInfo var1) {
      MixinHelper.onRenderOverlay(var1, 4);
   }

   @Inject(method = "renderCrosshair", getMainArm = @At("HEAD"), cancellable = true)
   private void onRenderCrosshair(CallbackInfo var1) {
      MixinHelper.onRenderOverlay(var1, 5);
   }

   @Inject(
      method = "renderSlot",
      getMainArm = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getPopTime()I", shift = Shift.BEFORE),
      cancellable = true
   )
   private void onRenderHotbarSlotItemPre(GuiGraphics var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7, CallbackInfo var8) {
      MixinHelper.onRenderHotbarItem(var1, var2, var3, var4.getGameTimeDeltaTicks(), var6, var8, -1);
   }

   @Inject(
      method = "renderSlot",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void onRenderHotbarSlotItemPost(GuiGraphics var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7, CallbackInfo var8) {
      MixinHelper.onRenderHotbarItem(var1, var2, var3, var4.getGameTimeDeltaTicks(), var6, var8, 1);
   }

   @WrapOperation(
      method = "renderChat",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V"
      )
   )
   private void onRenderChat(ChatComponent var1, GuiGraphics var2, Font var3, int var4, int var5, int var6, boolean var7, boolean var8, Operation<Void> var9) {
      var9.call(new Object[]{var1, var2, MixinHelper.getChatFont(var3), var4, var5, var6, var7, var8});
   }
}
