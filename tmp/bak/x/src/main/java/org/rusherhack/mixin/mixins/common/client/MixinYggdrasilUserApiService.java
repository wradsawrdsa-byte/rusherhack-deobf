/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.ImmutableSet$Builder
 *  com.mojang.authlib.minecraft.UserApiService$UserFlag
 *  com.mojang.authlib.minecraft.UserApiService$UserProperties
 *  com.mojang.authlib.yggdrasil.YggdrasilUserApiService
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.mixin.mixins.common.client;

import com.google.common.collect.ImmutableSet;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilUserApiService;
import java.util.Map;
import java.util.Set;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={YggdrasilUserApiService.class})
public class MixinYggdrasilUserApiService {
    @Inject(method={"fetchProperties"}, at={@At(value="RETURN")}, cancellable=true)
    private static void onFetchProperties(CallbackInfoReturnable<UserApiService.UserProperties> callbackInfoReturnable) {
        ImmutableSet.Builder builder = ImmutableSet.builder();
        builder.addAll((Iterable)((UserApiService.UserProperties)callbackInfoReturnable.getReturnValue()).flags());
        builder.add((Object[])new UserApiService.UserFlag[]{UserApiService.UserFlag.CHAT_ALLOWED, UserApiService.UserFlag.REALMS_ALLOWED, UserApiService.UserFlag.SERVERS_ALLOWED});
        callbackInfoReturnable.setReturnValue((Object)new UserApiService.UserProperties((Set)builder.build(), Map.of()));
    }
}

