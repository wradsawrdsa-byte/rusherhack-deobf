/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_243
 *  net.minecraft.class_4048
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_4048;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_1297.class})
public interface IMixinEntity {
    @Accessor(value="onGround")
    public void setOnGround(boolean var1);

    @Accessor
    public class_4048 getDimensions();

    @Accessor
    public class_243 getStuckSpeedMultiplier();

    @Accessor(value="stuckSpeedMultiplier")
    public void setStuckSpeedMultiplier(class_243 var1);

    @Accessor(value="wasTouchingWater")
    public void setTouchingWater(boolean var1);

    @Invoker(value="collide")
    public class_243 callCollide(class_243 var1);

    @Invoker(value="getSharedFlag")
    public boolean invokeGetSharedFlag(int var1);

    @Invoker(value="setSharedFlag")
    public void invokeSetSharedFlag(int var1, boolean var2);

    @Invoker(value="calculateViewVector")
    public class_243 invokeCalculateViewVector(float var1, float var2);

    @Invoker(value="canAddPassenger")
    public boolean invokeCanAddPassenger(class_1297 var1);
}

