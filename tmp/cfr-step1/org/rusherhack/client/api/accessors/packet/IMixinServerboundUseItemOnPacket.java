/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_2885
 *  net.minecraft.class_3965
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_1268;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_2885.class})
public interface IMixinServerboundUseItemOnPacket {
    @Accessor(value="blockHit")
    @Mutable
    public void setBlockHit(class_3965 var1);

    @Accessor(value="hand")
    @Mutable
    public void setHand(class_1268 var1);
}

