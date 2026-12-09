package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_1755;
import net.minecraft.class_3611;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1755.class})
public interface IMixinBucketItem {
   @Accessor("content")
   class_3611 getContent();
}
