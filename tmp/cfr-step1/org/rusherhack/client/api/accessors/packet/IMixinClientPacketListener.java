/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_634
 *  net.minecraft.class_640
 *  net.minecraft.class_7610$class_7612
 *  net.minecraft.class_7637
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.packet;

import java.util.Map;
import java.util.UUID;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_7610;
import net.minecraft.class_7637;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_634.class})
public interface IMixinClientPacketListener {
    @Accessor(value="lastSeenMessages")
    public class_7637 getLastSeenMessages();

    @Accessor(value="signedMessageEncoder")
    public class_7610.class_7612 getSignedMessageEncoder();

    @Accessor(value="playerInfoMap")
    public Map<UUID, class_640> getPlayerInfoMap();
}

