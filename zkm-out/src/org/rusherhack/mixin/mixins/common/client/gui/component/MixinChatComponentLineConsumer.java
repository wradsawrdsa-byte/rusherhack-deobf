package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.ARGB;
import net.minecraft.client.GuiMessage.Line;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.client.gui.components.ChatComponent$1")
public abstract class MixinChatComponentLineConsumer {
   @Shadow
   @Final
   public class_12233 val$graphics;

   @WrapMethod(method = "accept")
   private void onRenderChatLine(class_7590 var1, int var2, float var3, Operation<Void> var4) {
      GuiGraphics var5 = MixinHelper.unwrapChatGraphics(this.val$graphics);
      if (var5 != null) {
         var5.pose().pushMatrix();
      }

      var4.call(new Object[]{var1, var2, var3});
      if (var5 != null) {
         var5.pose().popMatrix();
      }
   }

   @WrapOperation(
      method = "accept(Lnet/minecraft/client/GuiMessage$Line;IF)V",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;handleMessage(IFLnet/minecraft/util/FormattedCharSequence;)Z"
      )
   )
   private boolean shouldDrawString(class_12233 var1, int var2, float var3, FormattedCharSequence var4, Operation<Boolean> var5, class_7590 var6) {
      GuiGraphics var7 = MixinHelper.unwrapChatGraphics(var1);
      if (var7 == null) {
         return (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
      }

      Font var8 = MixinHelper.getChatFont(Minecraft.getInstance().font);
      int var9 = ARGB.color(var3, -1);
      return !MixinHelper.shouldRenderString(var1, var7, var8, var4, 0, var2, var9, var6) ? false : (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
   }
}
