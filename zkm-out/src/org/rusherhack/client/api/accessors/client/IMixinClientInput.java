package org.rusherhack.client.api.accessors.client;

import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.ClientInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientInput.class)
public interface IMixinClientInput {
   @Accessor("moveVector")
   void setMoveVector(Vec2 var1);
}
