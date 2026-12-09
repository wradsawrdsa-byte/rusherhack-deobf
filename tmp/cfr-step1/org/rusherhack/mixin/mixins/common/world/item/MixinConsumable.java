/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.v2.WrapWithCondition
 *  net.minecraft.class_10124
 *  net.minecraft.class_1309
 *  net.minecraft.class_1799
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.rusherhack.mixin.mixins.common.world.item;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.class_10124;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={class_10124.class})
public class MixinConsumable {
    @WrapWithCondition(method={"emitParticlesAndSounds"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/LivingEntity;spawnItemParticles(Lnet/minecraft/world/item/ItemStack;I)V")})
    private boolean hasConsumeParticles(class_1309 class_13092, class_1799 class_17992, int n) {
        return MixinHelper.shouldAddEatEffect();
    }
}

