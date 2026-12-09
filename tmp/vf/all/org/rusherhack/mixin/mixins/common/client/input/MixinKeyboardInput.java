package org.rusherhack.mixin.mixins.common.client.input;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_304;
import net.minecraft.class_315;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_743.class})
public class MixinKeyboardInput {
   @Shadow
   @Final
   private class_315 field_3902;

   @WrapMethod(
      method = {"tick"}
   )
   private void tick(Operation<Void> var1) {
      class_304 var2 = this.field_3902.field_1894;
      class_304 var3 = this.field_3902.field_1881;
      class_304 var4 = this.field_3902.field_1913;
      class_304 var5 = this.field_3902.field_1849;
      class_304 var6 = this.field_3902.field_1903;
      class_304 var7 = this.field_3902.field_1832;
      boolean var8 = var2.method_1434();
      boolean var9 = var3.method_1434();
      boolean var10 = var4.method_1434();
      boolean var11 = var5.method_1434();
      boolean var12 = var6.method_1434();
      boolean var13 = var7.method_1434();
      MixinHelper.onInputTick((class_744)class_743.class.cast(this), 0);
      var1.call(new Object[0]);
      if (var2.method_1434() != var8) {
         var2.method_23481(var8);
      }

      if (var3.method_1434() != var9) {
         var3.method_23481(var9);
      }

      if (var4.method_1434() != var10) {
         var4.method_23481(var10);
      }

      if (var5.method_1434() != var11) {
         var5.method_23481(var11);
      }

      if (var6.method_1434() != var12) {
         var6.method_23481(var12);
      }

      if (var7.method_1434() != var13) {
         var7.method_23481(var13);
      }
   }
}
