/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_355
 *  net.minecraft.class_640
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.gui;

import java.util.Comparator;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_355.class})
public interface IMixinPlayerTabOverlay {
    @Accessor(value="PLAYER_COMPARATOR")
    public static Comparator<class_640> getPlayerComparator() {
        return null;
    }
}

