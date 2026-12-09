/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_5520
 *  net.minecraft.class_640
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.mixin.mixins.common.client;

import java.util.Map;
import java.util.UUID;
import net.minecraft.class_5520;
import net.minecraft.class_640;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={class_5520.class})
public class MixinPlayerSocialManager {
    @Shadow
    @Final
    private Map<String, UUID> field_26927;

    @Inject(method={"addPlayer"}, at={@At(value="TAIL")})
    private void onAddPlayer(class_640 class_6402, CallbackInfo callbackInfo) {
        MixinHelper.onSocialManagerAddPlayer(class_6402);
    }

    @Inject(method={"removePlayer"}, at={@At(value="HEAD")})
    private void onRemovePlayer(UUID uUID, CallbackInfo callbackInfo) {
        String string = null;
        for (Map.Entry<String, UUID> entry : this.field_26927.entrySet()) {
            if (!entry.getValue().equals(uUID)) continue;
            string = entry.getKey();
            break;
        }
        MixinHelper.onSocialManagerRemovePlayer(uUID, string);
    }
}

