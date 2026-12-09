/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList$Builder
 *  net.minecraft.class_117
 *  net.minecraft.class_52$class_53
 *  net.minecraft.class_55
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot;

import com.google.common.collect.ImmutableList;
import net.minecraft.class_117;
import net.minecraft.class_52;
import net.minecraft.class_55;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_52.class_53.class})
public interface IMixinLootTable$Builder {
    @Accessor(value="pools")
    public ImmutableList.Builder<class_55> getPools();

    @Accessor(value="functions")
    public ImmutableList.Builder<class_117> getFunctions();
}

