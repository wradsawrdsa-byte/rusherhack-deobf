/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.UserApiService
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 *  net.minecraft.class_542
 *  net.minecraft.class_5520
 *  net.minecraft.class_7574
 *  net.minecraft.class_7853
 *  net.minecraft.class_9779$class_9781
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package org.rusherhack.client.api.accessors.client;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_542;
import net.minecraft.class_5520;
import net.minecraft.class_7574;
import net.minecraft.class_7853;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_310.class})
public interface IMixinMinecraft {
    @Accessor(value="deltaTracker")
    public class_9779.class_9781 getTimer();

    @Accessor
    public int getRightClickDelay();

    @Accessor(value="rightClickDelay")
    public void setRightClickDelay(int var1);

    @Invoker(value="startUseItem")
    public void invokeStartUseItem();

    @Accessor(value="user")
    @Mutable
    public void setUser(class_320 var1);

    @Accessor(value="playerSocialManager")
    @Mutable
    public void setPlayerSocialManager(class_5520 var1);

    @Accessor(value="profileKeyPairManager")
    @Mutable
    public void setProfileKeyPairManager(class_7853 var1);

    @Accessor(value="reportingContext")
    @Mutable
    public void setReportingContext(class_7574 var1);

    @Accessor(value="userApiService")
    @Mutable
    public void setUserApiService(UserApiService var1);

    @Invoker(value="createUserApiService")
    public UserApiService invokeCreateUserApiService(YggdrasilAuthenticationService var1, class_542 var2);
}

