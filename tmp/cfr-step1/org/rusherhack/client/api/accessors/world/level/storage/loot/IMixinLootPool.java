/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_5341
 *  net.minecraft.class_55
 *  net.minecraft.class_79
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot;

import java.util.List;
import net.minecraft.class_5341;
import net.minecraft.class_55;
import net.minecraft.class_79;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_55.class})
public interface IMixinLootPool {
    @Accessor(value="entries")
    public List<class_79> getEntries();

    @Accessor(value="conditions")
    public List<class_5341> getConditions();
}

