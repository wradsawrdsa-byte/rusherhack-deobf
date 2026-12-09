/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_303
 *  net.minecraft.class_303$class_7590
 *  net.minecraft.class_338
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.gui;

import java.util.List;
import net.minecraft.class_303;
import net.minecraft.class_338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_338.class})
public interface IMixinChatComponent {
    @Accessor(value="trimmedMessages")
    public List<class_303.class_7590> getTrimmedMessages();

    @Accessor(value="allMessages")
    public List<class_303> getAllMessages();

    @Accessor(value="chatScrollbarPos")
    public int getChatScrollbarPos();

    @Invoker(value="refreshTrimmedMessages")
    public void invokeRefreshTrimmedMessage();
}

