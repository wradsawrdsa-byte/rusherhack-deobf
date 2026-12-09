package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.class_1923;
import net.minecraft.class_2540;
import net.minecraft.class_2818;
import net.minecraft.class_631;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_6603.class_6605;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_631.class})
public class MixinClientChunkCache {
   @Shadow
   @Final
   class_638 field_16525;

   @Inject(
      method = {"replaceWithPacketData"},
      at = {@At("HEAD")}
   )
   private void preLoadChunk(
      int var1, int var2, class_2540 var3, Map<class_2903, long[]> var4, Consumer<class_6605> var5, CallbackInfoReturnable<class_2818> var6
   ) {
      MixinHelper.onLoadChunk(var1, var2, this.field_16525.method_8497(var1, var2), var6, -1);
   }

   @Inject(
      method = {"replaceWithPacketData"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;onChunkLoaded(Lnet/minecraft/world/level/ChunkPos;)V",
         shift = Shift.BEFORE
      )}
   )
   private void onLoadChunk(
      int var1,
      int var2,
      class_2540 var3,
      Map<class_2903, long[]> var4,
      Consumer<class_6605> var5,
      CallbackInfoReturnable<class_2818> var6,
      @Local class_2818 var7
   ) {
      MixinHelper.onLoadChunk(var1, var2, var7, var6, 0);
   }

   @Inject(
      method = {"replaceWithPacketData"},
      at = {@At("RETURN")}
   )
   private void postLoadChunk(
      int var1, int var2, class_2540 var3, Map<class_2903, long[]> var4, Consumer<class_6605> var5, CallbackInfoReturnable<class_2818> var6
   ) {
      MixinHelper.onLoadChunk(var1, var2, this.field_16525.method_8497(var1, var2), var6, 1);
   }

   @Inject(
      method = {"drop"},
      at = {@At("RETURN")}
   )
   private void postUnloadChunk(class_1923 var1, CallbackInfo var2) {
      MixinHelper.onUnloadChunk(var1.field_9181, var1.field_9180, var2);
   }
}
