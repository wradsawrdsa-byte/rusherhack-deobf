/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1731
 *  net.minecraft.class_8566
 *  net.minecraft.class_9884
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_1731;
import net.minecraft.class_8566;
import net.minecraft.class_9884;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_9884.class})
public interface IMixinAbstractCraftingMenu {
    @Accessor(value="craftSlots")
    public class_8566 getCraftSlots();

    @Accessor(value="resultSlots")
    public class_1731 getResultSlots();
}

