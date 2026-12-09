package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_640;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_742.class})
public interface IMixinAbstractClientPlayer {
   @Accessor("playerInfo")
   void setPlayerInfo(class_640 var1);

   @Invoker("getPlayerInfo")
   class_640 invokeGetPlayerInfo();
}
