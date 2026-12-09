/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10017
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package org.rusherhack.mixin.mixins.common.render.entity;

import net.minecraft.class_10017;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={class_10017.class})
public class MixinEntityRenderState
implements ExtEntityRenderState {
    @Unique
    private int rusherhack$entityId = -1;
    @Unique
    private float rusherhack$partialTick = 0.0f;
    @Unique
    private boolean rusherhack$shouldRenderModel = true;

    @Override
    public int rusherhack$getEntityId() {
        return this.rusherhack$entityId;
    }

    @Override
    public void rusherhack$setEntityId(int n) {
        this.rusherhack$entityId = n;
    }

    @Override
    public float rusherhack$getPartialTick() {
        return this.rusherhack$partialTick;
    }

    @Override
    public void rusherhack$setPartialTick(float f) {
        this.rusherhack$partialTick = f;
    }

    @Override
    public boolean rusherhack$shouldRenderModel() {
        return this.rusherhack$shouldRenderModel;
    }

    @Override
    public void rusherhack$setShouldRenderModel(boolean bl) {
        this.rusherhack$shouldRenderModel = bl;
    }
}

