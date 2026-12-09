package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_1676;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1676.class})
public interface IMixinProjectile {
   @Accessor("owner")
   class_10583<class_1297> getOwner();
}
