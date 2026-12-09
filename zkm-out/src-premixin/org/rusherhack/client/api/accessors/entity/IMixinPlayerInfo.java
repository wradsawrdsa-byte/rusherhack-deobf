package org.rusherhack.client.api.accessors.entity;

import net.minecraft.world.level.GameType;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(class_640.class)
public interface IMixinPlayerInfo {
   @Invoker("setGameMode")
   void invokeSetGameMode(GameType var1);
}
