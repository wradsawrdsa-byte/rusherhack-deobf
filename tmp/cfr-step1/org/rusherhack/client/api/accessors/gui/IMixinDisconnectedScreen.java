/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_419
 *  net.minecraft.class_437
 *  net.minecraft.class_9812
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_9812;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_419.class})
public interface IMixinDisconnectedScreen {
    @Accessor(value="parent")
    public class_437 getParent();

    @Accessor(value="details")
    public class_9812 getDetails();
}

