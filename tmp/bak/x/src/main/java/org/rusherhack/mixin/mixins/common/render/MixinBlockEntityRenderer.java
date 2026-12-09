/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyReturnValue
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.rusherhack.mixin.mixins.common.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.class_827;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={class_827.class})
public interface MixinBlockEntityRenderer {
    @ModifyReturnValue(method={"getViewDistance"}, at={@At(value="RETURN")})
    private int modifyViewDistance(int n) {
        return MixinHelper.getBlockEntityViewDistance(n);
    }

    @ModifyReturnValue(method={"shouldRenderOffScreen"}, at={@At(value="RETURN")})
    private boolean thankYouMojang(boolean bl) {
        return true = null;
    }
}

