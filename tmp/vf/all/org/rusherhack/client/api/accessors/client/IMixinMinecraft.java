package org.rusherhack.client.api.accessors.client;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_542;
import net.minecraft.class_5520;
import net.minecraft.class_7574;
import net.minecraft.class_7853;
import net.minecraft.class_9779.class_9781;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface IMixinMinecraft {
   @Accessor("deltaTracker")
   class_9781 getTimer();

   @Accessor
   int getRightClickDelay();

   @Accessor("rightClickDelay")
   void setRightClickDelay(int var1);

   @Invoker("startUseItem")
   void invokeStartUseItem();

   @Accessor("user")
   @Mutable
   void setUser(class_320 var1);

   @Accessor("playerSocialManager")
   @Mutable
   void setPlayerSocialManager(class_5520 var1);

   @Accessor("profileKeyPairManager")
   @Mutable
   void setProfileKeyPairManager(class_7853 var1);

   @Accessor("reportingContext")
   @Mutable
   void setReportingContext(class_7574 var1);

   @Accessor("userApiService")
   @Mutable
   void setUserApiService(UserApiService var1);

   @Invoker("createUserApiService")
   UserApiService invokeCreateUserApiService(YggdrasilAuthenticationService var1, class_542 var2);
}
