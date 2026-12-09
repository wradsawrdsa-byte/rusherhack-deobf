/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_186
 *  net.minecraft.class_5341
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot.predicates;

import java.util.List;
import net.minecraft.class_186;
import net.minecraft.class_5341;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_186.class})
public interface IMixinCompositeLootItemCondition {
    @Accessor(value="terms")
    public List<class_5341> getTerms();
}

