package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_8705;
import net.minecraft.class_8706;
import net.minecraft.class_9145;
import net.minecraft.class_9152;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_9152.class})
public class MixinCommonPacketTypes {
   @Inject(
      method = {"createClientbound"},
      at = {@At("RETURN")}
   )
   private static <T extends class_2596<class_8705>> void createClientbound(String var0, CallbackInfoReturnable<class_9145<T>> var1) {
      class_9145 var2 = (class_9145)var1.getReturnValue();
      MixinHelper.onRegisterPacket(class_2598.field_11942, var2);
   }

   @Inject(
      method = {"createServerbound"},
      at = {@At("RETURN")}
   )
   private static <T extends class_2596<class_8706>> void createServerbound(String var0, CallbackInfoReturnable<class_9145<T>> var1) {
      class_9145 var2 = (class_9145)var1.getReturnValue();
      MixinHelper.onRegisterPacket(class_2598.field_11941, var2);
   }
}
