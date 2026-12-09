/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10583
 *  net.minecraft.class_1297
 *  net.minecraft.class_1676
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_1676;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1676.class})
public interface IMixinProjectile {
    @Accessor(value="owner")
    public class_10583<class_1297> getOwner();
}

