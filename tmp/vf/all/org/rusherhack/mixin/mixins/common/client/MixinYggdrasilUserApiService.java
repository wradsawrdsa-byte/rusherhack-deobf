package org.rusherhack.mixin.mixins.common.client;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;
import com.mojang.authlib.minecraft.UserApiService.UserFlag;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.YggdrasilUserApiService;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({YggdrasilUserApiService.class})
public class MixinYggdrasilUserApiService {
   @Inject(
      method = {"fetchProperties"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void onFetchProperties(CallbackInfoReturnable<UserProperties> var0) {
      Builder var1 = ImmutableSet.builder();
      var1.addAll(((UserProperties)var0.getReturnValue()).flags());
      var1.add(new UserFlag[]{UserFlag.CHAT_ALLOWED, UserFlag.REALMS_ALLOWED, UserFlag.SERVERS_ALLOWED});
      var0.setReturnValue(new UserProperties(var1.build(), Map.of()));
   }
}
