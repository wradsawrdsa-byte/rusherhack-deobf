package org.rusherhack.mixin.mixins.common.client.gui.overlay;

import java.util.Comparator;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_315;
import net.minecraft.class_332;
import net.minecraft.class_355;
import net.minecraft.class_640;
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

@Mixin({class_355.class})
public class MixinPlayerTabOverlay {
   @Shadow
   @Final
   private static Comparator<class_640> field_2156;

   @Inject(
      method = {"getPlayerInfos"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getPlayerInfos(CallbackInfoReturnable<List<class_640>> var1) {
      MixinHelper.getTabListPlayers(var1, field_2156);
   }

   @Inject(
      method = {"getNameForDisplay"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void decorateName(class_640 var1, CallbackInfoReturnable<class_2561> var2) {
      MixinHelper.decorateName(var1, var2);
   }

   @Redirect(
      method = {"render"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Options;getBackgroundColor(I)I"
      )
   )
   private int getTablistItemColor(class_315 var1, int var2) {
      return MixinHelper.getTabListItemColor(var1, var2);
   }

   @ModifyConstant(
      method = {"render"},
      constant = {@Constant(
         intValue = 20
      )},
      require = 0
   )
   private int changeHeight(int var1) {
      return MixinHelper.getTabListHeight(var1);
   }

   @ModifyConstant(
      method = {"render"},
      constant = {@Constant(
         intValue = Integer.MIN_VALUE
      )}
   )
   private int changeBackgroundColor(int var1) {
      return MixinHelper.getTabListBackgroundColor(var1);
   }

   @Inject(
      method = {"renderPingIcon"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderPingIcon(class_332 var1, int var2, int var3, int var4, class_640 var5, CallbackInfo var6) {
      MixinHelper.onRenderTablistPingIcon(var1, var2 + var3, var4, var5, var6);
   }
}
