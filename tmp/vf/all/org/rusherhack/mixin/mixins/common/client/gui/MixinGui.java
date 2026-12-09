package org.rusherhack.mixin.mixins.common.client.gui;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_340;
import net.minecraft.class_9779;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public class MixinGui {
   @Shadow
   @Final
   private class_340 field_2026;

   @Inject(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;renderBossOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
         shift = Shift.BEFORE
      )}
   )
   private void onRenderHud(class_332 var1, class_9779 var2, CallbackInfo var3) {
      MixinHelper.onRender2D(var1, var2.method_60637(false), 0);
   }

   @Inject(
      method = {"renderTextureOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderTextureOverlay(class_332 var1, class_2960 var2, float var3, CallbackInfo var4) {
      MixinHelper.onRenderOverlay(var4, 0);
   }

   @Inject(
      method = {"renderPortalOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderPortalOverlay(class_332 var1, float var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 1);
   }

   @Inject(
      method = {"renderEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderPotionEffects(class_332 var1, class_9779 var2, CallbackInfo var3) {
      MixinHelper.onRenderOverlay(var3, 3);
   }

   @Inject(
      method = {"displayScoreboardSidebar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderScoreboardSidebar(CallbackInfo var1) {
      MixinHelper.onRenderOverlay(var1, 4);
   }

   @Inject(
      method = {"renderCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderCrosshair(CallbackInfo var1) {
      MixinHelper.onRenderOverlay(var1, 5);
   }

   @Inject(
      method = {"renderSlot"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;getPopTime()I",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void onRenderHotbarSlotItemPre(class_332 var1, int var2, int var3, class_9779 var4, class_1657 var5, class_1799 var6, int var7, CallbackInfo var8) {
      MixinHelper.onRenderHotbarItem(var1, var2, var3, var4.method_60636(), var6, var8, -1);
   }

   @Inject(
      method = {"renderSlot"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V",
         shift = Shift.AFTER
      )},
      cancellable = true
   )
   private void onRenderHotbarSlotItemPost(class_332 var1, int var2, int var3, class_9779 var4, class_1657 var5, class_1799 var6, int var7, CallbackInfo var8) {
      MixinHelper.onRenderHotbarItem(var1, var2, var3, var4.method_60636(), var6, var8, 1);
   }

   @WrapOperation(
      method = {"renderChat"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V"
      )}
   )
   private void onRenderChat(class_338 var1, class_332 var2, class_327 var3, int var4, int var5, int var6, boolean var7, boolean var8, Operation<Void> var9) {
      var9.call(new Object[]{var1, var2, MixinHelper.getChatFont(var3), var4, var5, var6, var7, var8});
   }
}
