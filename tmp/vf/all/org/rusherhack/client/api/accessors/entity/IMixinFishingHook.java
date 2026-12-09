package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1536;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1536.class})
public interface IMixinFishingHook {
   @Accessor("biting")
   boolean isBiting();
}
