package org.rusherhack.client.api.accessors.client;

import net.minecraft.class_241;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_744.class})
public interface IMixinClientInput {
   @Accessor("moveVector")
   void setMoveVector(class_241 var1);
}
