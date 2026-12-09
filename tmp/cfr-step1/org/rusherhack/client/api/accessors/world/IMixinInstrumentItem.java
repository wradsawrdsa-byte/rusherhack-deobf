/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_6880
 *  net.minecraft.class_7225$class_7874
 *  net.minecraft.class_7430
 *  net.minecraft.class_7444
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.world;

import java.util.Optional;
import net.minecraft.class_1799;
import net.minecraft.class_6880;
import net.minecraft.class_7225;
import net.minecraft.class_7430;
import net.minecraft.class_7444;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_7430.class})
public interface IMixinInstrumentItem {
    @Invoker(value="getInstrument")
    public Optional<? extends class_6880<class_7444>> invokeGetInstrument(class_1799 var1, class_7225.class_7874 var2);
}

