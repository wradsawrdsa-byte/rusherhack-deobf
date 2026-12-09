package org.rusherhack.mixin.mixins.common.client.gui.component;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5481;
import net.minecraft.class_9848;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
   targets = {"net.minecraft.client.gui.components.ChatComponent$1"}
)
public abstract class MixinChatComponentLineConsumer {
   @Shadow
   @Final
   class_12233 field_63870;

   @WrapMethod(
      method = {"accept"}
   )
   private void onRenderChatLine(class_7590 var1, int var2, float var3, Operation<Void> var4) {
      class_332 var5 = MixinHelper.unwrapChatGraphics(this.field_63870);
      if (var5 != null) {
         var5.method_51448().pushMatrix();
      }

      var4.call(new Object[]{var1, var2, var3});
      if (var5 != null) {
         var5.method_51448().popMatrix();
      }
   }

   @WrapOperation(
      method = {"accept(Lnet/minecraft/client/GuiMessage$Line;IF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;handleMessage(IFLnet/minecraft/util/FormattedCharSequence;)Z"
      )}
   )
   private boolean shouldDrawString(class_12233 var1, int var2, float var3, class_5481 var4, Operation<Boolean> var5, class_7590 var6) {
      class_332 var7 = MixinHelper.unwrapChatGraphics(var1);
      if (var7 == null) {
         return (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         class_327 var8 = MixinHelper.getChatFont(class_310.method_1551().field_1772);
         int var9 = class_9848.method_71346(var3, -1);
         return !MixinHelper.shouldRenderString(var1, var7, var8, var4, 0, var2, var9, var6) ? false : (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
      }
   }
}
