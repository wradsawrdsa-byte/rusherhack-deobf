/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_1309.class})
public interface IMixinLivingEntity {
    @Accessor(value="noJumpDelay")
    public int getNoJumpDelay();

    @Accessor(value="noJumpDelay")
    public void setNoJumpDelay(int var1);

    @Accessor(value="attackStrengthTicker")
    public int getAttackStrengthTicker();

    @Invoker(value="calculateFallDamage")
    public int invokeCalculateFallDamage(double var1, float var3);
}

