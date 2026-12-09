/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1671
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1309;
import net.minecraft.class_1671;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1671.class})
public interface IMixinFireworkRocketEntity {
    @Accessor(value="attachedToEntity")
    public class_1309 getAttachedEntity();

    @Accessor(value="life")
    public int getLife();

    @Accessor(value="lifetime")
    public int getLifeTime();
}

