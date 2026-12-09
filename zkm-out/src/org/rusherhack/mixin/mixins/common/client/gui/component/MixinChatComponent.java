package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.util.ARGB;
import net.minecraft.client.GuiMessage.Line;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(ChatComponent.class)
public class MixinChatComponent {
   @ModifyConstant(method = "addMessageToDisplayQueue", constant = @Constant(intValue = 100), require = 0)
   private int modifyLineLimitSize1(int var1) {
      return MixinHelper.getChatLineLimit(var1);
   }

   @ModifyConstant(method = "addMessageToQueue", constant = @Constant(intValue = 100), require = 0)
   private int modifyLineLimitSize2(int var1) {
      return MixinHelper.getChatLineLimit(var1);
   }

   @ModifyConstant(method = "addRecentChat", constant = @Constant(intValue = 100), require = 0)
   private int modifyLineLimitSize3(int var1) {
      return MixinHelper.getChatLineLimit(var1);
   }

   @Inject(method = "clearMessages", getMainArm = @At("HEAD"), cancellable = true, locals = LocalCapture.CAPTURE_FAILSOFT)
   private void onClearMessages(boolean var1, CallbackInfo var2) {
      MixinHelper.onClearChatMessages(var2, var1);
   }

   @WrapMethod(method = "render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V")
   private void onRenderChat(GuiGraphics var1, Font var2, int var3, int var4, int var5, boolean var6, boolean var7, Operation<Void> var8) {
      CallbackInfo var9 = new CallbackInfo("", true);
      MixinHelper.onRenderChat(var1, var3, var4, var5, -1, var9);
      if (!var9.isCancelled()) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
         MixinHelper.onRenderChat(var1, var3, var4, var5, 1, var9);
      }
   }

   @ModifyVariable(method = "render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;IIIZZ)V", getMainArm = @At("HEAD"), argsOnly = true)
   private Font modifyChatFont(Font var1) {
      return MixinHelper.getChatFont(var1);
   }

   @ModifyVariable(
      method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
      getMainArm = @At("HEAD"),
      argsOnly = true
   )
   private Component preAddMessage(Component var1) {
      return MixinHelper.onAddMessage(var1);
   }

   @Inject(
      method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;logChatMessage(Lnet/minecraft/client/GuiMessage;)V",
         shift = Shift.BEFORE,
         ordinal = 0
      ),
      cancellable = true
   )
   private void preAddMessage2(Component var1, MessageSignature var2, GuiMessageTag var3, CallbackInfo var4) {
      if (var1 == null) {
         var4.cancel();
      }
   }

   @Inject(method = "lambda$render$1", getMainArm = @At("HEAD"), cancellable = true, require = 0)
   private static void shouldRenderChatBackground(
      int var0, int var1, class_12233 var2, int var3, float var4, class_7590 var5, int var6, float var7, CallbackInfo var8
   ) {
      GuiGraphics var9 = MixinHelper.unwrapChatGraphics(var2);
      if (var9 != null) {
         int var10 = var0 - var6 * var1;
         int var11 = var10 - var1;
         int var12 = ARGB.c(var7 * var4);
         var9.pose().pushMatrix();

         try {
            Object[] var13 = MixinHelper.shouldRenderChatBackground(var5, var9, -4, var11, var3 + 8, var10, var12);
            if ((Boolean)var13[0]) {
               int[] var14 = (int[])var13[1];
               var2.fill(var14[0], var14[1], var14[2], var14[3], (Integer)var13[2]);
            }
         } finally {
            var9.pose().popMatrix();
         }

         var8.cancel();
      }
   }
}
