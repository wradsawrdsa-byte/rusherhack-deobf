/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_2338
 *  net.minecraft.class_3965
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_7204
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.client;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_636.class})
public interface IMixinMultiPlayerGameMode {
    @Accessor(value="connection")
    public class_634 getConnection();

    @Accessor(value="destroyBlockPos")
    public class_2338 getDestroyBlockPos();

    @Accessor(value="destroyProgress")
    public float getDestroyProgress();

    @Accessor(value="destroyProgress")
    public void setDestroyProgress(float var1);

    @Accessor(value="destroyDelay")
    public int getDestroyDelay();

    @Accessor(value="destroyDelay")
    public void setDestroyDelay(int var1);

    @Accessor(value="isDestroying")
    public void setIsDestroying(boolean var1);

    @Invoker(value="startPrediction")
    public void invokeStartPrediction(class_638 var1, class_7204 var2);

    @Invoker(value="ensureHasSentCarriedItem")
    public void invokeEnsureHasSentCarriedItem();

    @Invoker(value="performUseItemOn")
    public class_1269 invokePerformUseItemOn(class_746 var1, class_1268 var2, class_3965 var3);
}

