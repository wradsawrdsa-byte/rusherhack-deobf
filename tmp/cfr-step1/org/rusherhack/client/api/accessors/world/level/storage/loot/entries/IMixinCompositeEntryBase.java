/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_69
 *  net.minecraft.class_79
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot.entries;

import java.util.List;
import net.minecraft.class_69;
import net.minecraft.class_79;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_69.class})
public interface IMixinCompositeEntryBase {
    @Accessor(value="children")
    public List<class_79> getChildren();
}

