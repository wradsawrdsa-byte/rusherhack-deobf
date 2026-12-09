package org.rusherhack.mixin.mixins.common.client.input;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.player.KeyboardInput;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(KeyboardInput.class)
public class MixinKeyboardInput {
   @Shadow
   @Final
   private Options options;

   @WrapMethod(method = "tick")
   private void tick(Operation<Void> var1) {
      KeyMapping var2 = this.options.keyUp;
      KeyMapping var3 = this.options.keyDown;
      KeyMapping var4 = this.options.keyLeft;
      KeyMapping var5 = this.options.keyRight;
      KeyMapping var6 = this.options.keyJump;
      KeyMapping var7 = this.options.keyShift;
      boolean var8 = var2.isDown();
      boolean var9 = var3.isDown();
      boolean var10 = var4.isDown();
      boolean var11 = var5.isDown();
      boolean var12 = var6.isDown();
      boolean var13 = var7.isDown();
      MixinHelper.onInputTick(KeyboardInput.class.cast(this), 0);
      var1.call(new Object[0]);
      if (var2.isDown() != var8) {
         var2.setDown(var8);
      }

      if (var3.isDown() != var9) {
         var3.setDown(var9);
      }

      if (var4.isDown() != var10) {
         var4.setDown(var10);
      }

      if (var5.isDown() != var11) {
         var5.setDown(var11);
      }

      if (var6.isDown() != var12) {
         var6.setDown(var12);
      }

      if (var7.isDown() != var13) {
         var7.setDown(var13);
      }
   }
}
