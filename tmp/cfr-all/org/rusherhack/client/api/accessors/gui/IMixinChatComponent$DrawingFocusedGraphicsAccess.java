/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets={"net.minecraft.client.gui.components.ChatComponent$DrawingFocusedGraphicsAccess"})
public interface IMixinChatComponent$DrawingFocusedGraphicsAccess {
    @Accessor(value="graphics")
    public class_332 rusherhack$getGraphics();
}

