/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Pseudo
 */
package org.rusherhack.mixin.mixins.common.compatibility.sodium;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets={"net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer"}, remap=false)
public class MixinSodiumWorldRenderer {
}

