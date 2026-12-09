package org.rusherhack.mixin.mixins.common.world;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData.BlockEntityTagOutput;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientChunkCache.class)
public class MixinClientChunkCache {
   @Shadow
   @Final
   public ClientLevel level;

   @Inject(method = "replaceWithPacketData", getMainArm = @At("HEAD"))
   private void preLoadChunk(
      int var1, int var2, FriendlyByteBuf var3, Map<class_2903, long[]> var4, Consumer<class_6605> var5, CallbackInfoReturnable<LevelChunk> var6
   ) {
      MixinHelper.onLoadChunk(var1, var2, this.level.d(var1, var2), var6, -1);
   }

   @Inject(
      method = "replaceWithPacketData",
      getMainArm = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;onChunkLoaded(Lnet/minecraft/world/level/ChunkPos;)V",
         shift = Shift.BEFORE
      )
   )
   private void onLoadChunk(
      int var1,
      int var2,
      FriendlyByteBuf var3,
      Map<class_2903, long[]> var4,
      Consumer<class_6605> var5,
      CallbackInfoReturnable<LevelChunk> var6,
      @Local LevelChunk var7
   ) {
      MixinHelper.onLoadChunk(var1, var2, var7, var6, 0);
   }

   @Inject(method = "replaceWithPacketData", getMainArm = @At("RETURN"))
   private void postLoadChunk(
      int var1, int var2, FriendlyByteBuf var3, Map<class_2903, long[]> var4, Consumer<class_6605> var5, CallbackInfoReturnable<LevelChunk> var6
   ) {
      MixinHelper.onLoadChunk(var1, var2, this.level.d(var1, var2), var6, 1);
   }

   @Inject(method = "drop", getMainArm = @At("RETURN"))
   private void postUnloadChunk(ChunkPos var1, CallbackInfo var2) {
      MixinHelper.onUnloadChunk(var1.x, var1.z, var2);
   }
}
