/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1887
 *  net.minecraft.class_6880
 *  net.minecraft.class_94
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.world.level.storage.loot.functions;

import net.minecraft.class_1887;
import net.minecraft.class_6880;
import net.minecraft.class_94;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_94.class})
public interface IMixinApplyBonusCount {
    @Accessor(value="enchantment")
    public class_6880<class_1887> getEnchantment();
}

