/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10185
 *  net.minecraft.class_1268
 *  net.minecraft.class_241
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_746.class})
public interface IMixinLocalPlayer {
    @Accessor(value="xLast")
    public double getLastX();

    @Accessor(value="yLast")
    public double getLastY();

    @Accessor(value="zLast")
    public double getLastZ();

    @Accessor(value="lastOnGround")
    public boolean wasLastOnGround();

    @Accessor(value="jumpRidingScale")
    public void setJumpRidingScale(float var1);

    @Accessor(value="usingItemHand")
    public class_1268 getUsingItemHand();

    @Accessor(value="lastSentInput")
    public void setLastSentInput(class_10185 var1);

    @Invoker(value="sendPosition")
    public void invokeSendPosition();

    @Invoker(value="canStartSprinting")
    public boolean invokeCanStartSprinting();

    @Invoker(value="modifyInput")
    public class_241 rh_invokeModifyInput(class_241 var1);
}

